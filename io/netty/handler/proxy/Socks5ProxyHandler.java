package io.netty.handler.proxy;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.socksx.v5.DefaultSocks5CommandRequest;
import io.netty.handler.codec.socksx.v5.DefaultSocks5InitialRequest;
import io.netty.handler.codec.socksx.v5.DefaultSocks5PasswordAuthRequest;
import io.netty.handler.codec.socksx.v5.DefaultSocks5PrivateAuthRequest;
import io.netty.handler.codec.socksx.v5.Socks5AddressType;
import io.netty.handler.codec.socksx.v5.Socks5AuthMethod;
import io.netty.handler.codec.socksx.v5.Socks5ClientEncoder;
import io.netty.handler.codec.socksx.v5.Socks5CommandResponse;
import io.netty.handler.codec.socksx.v5.Socks5CommandResponseDecoder;
import io.netty.handler.codec.socksx.v5.Socks5CommandStatus;
import io.netty.handler.codec.socksx.v5.Socks5CommandType;
import io.netty.handler.codec.socksx.v5.Socks5InitialRequest;
import io.netty.handler.codec.socksx.v5.Socks5InitialResponse;
import io.netty.handler.codec.socksx.v5.Socks5InitialResponseDecoder;
import io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponse;
import io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponseDecoder;
import io.netty.handler.codec.socksx.v5.Socks5PasswordAuthStatus;
import io.netty.handler.codec.socksx.v5.Socks5PrivateAuthResponse;
import io.netty.handler.codec.socksx.v5.Socks5PrivateAuthResponseDecoder;
import io.netty.handler.codec.socksx.v5.Socks5PrivateAuthStatus;
import io.netty.util.NetUtil;
import io.netty.util.internal.StringUtil;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Arrays;
import java.util.Collections;

public final class Socks5ProxyHandler extends ProxyHandler {
   private static final String PROTOCOL = "socks5";
   private static final String AUTH_PASSWORD = "password";
   private static final String AUTH_PRIVATE = "private";
   private static final byte NO_PRIVATE_AUTH_METHOD = Socks5AuthMethod.NO_AUTH.byteValue();
   private static final Socks5InitialRequest INIT_REQUEST_NO_AUTH = new DefaultSocks5InitialRequest(Collections.singletonList(Socks5AuthMethod.NO_AUTH));
   private static final Socks5InitialRequest INIT_REQUEST_PASSWORD = new DefaultSocks5InitialRequest(
      Arrays.asList(Socks5AuthMethod.NO_AUTH, Socks5AuthMethod.PASSWORD)
   );
   private final String username;
   private final String password;
   private final byte privateAuthMethod;
   private final byte[] privateToken;
   private final Socks5ClientEncoder clientEncoder;
   private String decoderName;
   private String encoderName;

   public Socks5ProxyHandler(SocketAddress proxyAddress) {
      this(proxyAddress, null, null);
   }

   public Socks5ProxyHandler(SocketAddress proxyAddress, String username, String password) {
      super(proxyAddress);
      if (username != null && username.isEmpty()) {
         username = null;
      }

      if (password != null && password.isEmpty()) {
         password = null;
      }

      this.username = username;
      this.password = password;
      this.privateToken = null;
      this.privateAuthMethod = NO_PRIVATE_AUTH_METHOD;
      this.clientEncoder = Socks5ClientEncoder.DEFAULT;
   }

   public Socks5ProxyHandler(SocketAddress proxyAddress, byte privateAuthMethod, byte[] privateToken, Socks5ClientEncoder customEncoder) {
      super(proxyAddress);
      if (!Socks5AuthMethod.isPrivateMethod(privateAuthMethod)) {
         throw new IllegalArgumentException("privateAuthMethod: " + (privateAuthMethod & 0xFF) + " (expected: 0x80-0xFE)");
      }

      this.username = this.password = null;
      this.privateToken = privateToken;
      this.privateAuthMethod = privateAuthMethod;
      this.clientEncoder = customEncoder != null ? customEncoder : Socks5ClientEncoder.DEFAULT;
   }

   @Override
   public String protocol() {
      return "socks5";
   }

   @Override
   public String authScheme() {
      Socks5AuthMethod authMethod = this.socksAuthMethod();
      if (Socks5AuthMethod.isPrivateMethod(authMethod.byteValue())) {
         return "private";
      } else {
         return authMethod == Socks5AuthMethod.PASSWORD ? "password" : "none";
      }
   }

   public String username() {
      return this.username;
   }

   public String password() {
      return this.password;
   }

   @Override
   public void addCodec(ChannelHandlerContext ctx) throws Exception {
      ChannelPipeline p = ctx.pipeline();
      String name = ctx.name();
      Socks5InitialResponseDecoder decoder = new Socks5InitialResponseDecoder();
      p.addBefore(name, null, decoder);
      this.decoderName = p.context(decoder).name();
      this.encoderName = this.decoderName + ".encoder";
      p.addBefore(name, this.encoderName, this.clientEncoder);
   }

   @Override
   public void removeEncoder(ChannelHandlerContext ctx) throws Exception {
      ctx.pipeline().remove(this.encoderName);
   }

   @Override
   public void removeDecoder(ChannelHandlerContext ctx) throws Exception {
      ChannelPipeline p = ctx.pipeline();
      if (p.context(this.decoderName) != null) {
         p.remove(this.decoderName);
      }
   }

   @Override
   public Object newInitialMessage(ChannelHandlerContext ctx) throws Exception {
      Socks5AuthMethod authMethod = this.socksAuthMethod();
      if (authMethod == Socks5AuthMethod.PASSWORD) {
         return INIT_REQUEST_PASSWORD;
      } else {
         return Socks5AuthMethod.isPrivateMethod(authMethod.byteValue())
            ? new DefaultSocks5InitialRequest(Arrays.asList(Socks5AuthMethod.NO_AUTH, authMethod))
            : INIT_REQUEST_NO_AUTH;
      }
   }

   @Override
   public boolean handleResponse(ChannelHandlerContext ctx, Object response) throws Exception {
      if (response instanceof Socks5InitialResponse) {
         Socks5InitialResponse res = (Socks5InitialResponse)response;
         Socks5AuthMethod authMethod = this.socksAuthMethod();
         Socks5AuthMethod resAuthMethod = res.authMethod();
         if (resAuthMethod != Socks5AuthMethod.NO_AUTH && resAuthMethod != authMethod && !Socks5AuthMethod.isPrivateMethod(resAuthMethod.byteValue())) {
            throw new ProxyConnectException(this.exceptionMessage("unexpected authMethod: " + res.authMethod()));
         }

         if (resAuthMethod == Socks5AuthMethod.NO_AUTH) {
            this.sendConnectCommand(ctx);
         } else if (resAuthMethod == Socks5AuthMethod.PASSWORD) {
            ctx.pipeline().replace(this.decoderName, this.decoderName, new Socks5PasswordAuthResponseDecoder());
            this.sendToProxyServer(new DefaultSocks5PasswordAuthRequest(this.username != null ? this.username : "", this.password != null ? this.password : ""));
         } else {
            if (!Socks5AuthMethod.isPrivateMethod(resAuthMethod.byteValue())) {
               throw new Error("Unexpected authMethod: " + resAuthMethod);
            }

            ctx.pipeline().replace(this.decoderName, this.decoderName, new Socks5PrivateAuthResponseDecoder());
            this.sendToProxyServer(new DefaultSocks5PrivateAuthRequest(this.privateToken));
         }

         return false;
      } else if (response instanceof Socks5PasswordAuthResponse) {
         Socks5PasswordAuthResponse res = (Socks5PasswordAuthResponse)response;
         if (res.status() != Socks5PasswordAuthStatus.SUCCESS) {
            throw new ProxyConnectException(this.exceptionMessage("authStatus: " + res.status()));
         }

         this.sendConnectCommand(ctx);
         return false;
      } else if (response instanceof Socks5PrivateAuthResponse) {
         Socks5PrivateAuthResponse res = (Socks5PrivateAuthResponse)response;
         if (res.status() != Socks5PrivateAuthStatus.SUCCESS) {
            throw new ProxyConnectException(this.exceptionMessage("privateAuthStatus: " + res.status()));
         }

         this.sendConnectCommand(ctx);
         return false;
      } else {
         Socks5CommandResponse res = (Socks5CommandResponse)response;
         if (res.status() != Socks5CommandStatus.SUCCESS) {
            throw new ProxyConnectException(this.exceptionMessage("status: " + res.status()));
         } else {
            return true;
         }
      }
   }

   private Socks5AuthMethod socksAuthMethod() {
      Socks5AuthMethod authMethod;
      if (this.privateToken != null && this.privateToken.length > 0) {
         authMethod = new Socks5AuthMethod(this.privateAuthMethod & 255, "PRIVATE_" + (this.privateAuthMethod & 0xFF));
      } else if (this.username == null && this.password == null) {
         authMethod = Socks5AuthMethod.NO_AUTH;
      } else {
         authMethod = Socks5AuthMethod.PASSWORD;
      }

      return authMethod;
   }

   private void sendConnectCommand(ChannelHandlerContext ctx) throws Exception {
      InetSocketAddress raddr = this.destinationAddress();
      Socks5AddressType addrType;
      String rhost;
      if (raddr.isUnresolved()) {
         addrType = Socks5AddressType.DOMAIN;
         rhost = raddr.getHostString();
      } else {
         rhost = raddr.getAddress().getHostAddress();
         if (NetUtil.isValidIpV4Address(rhost)) {
            addrType = Socks5AddressType.IPv4;
         } else {
            if (!NetUtil.isValidIpV6Address(rhost)) {
               throw new ProxyConnectException(this.exceptionMessage("unknown address type: " + StringUtil.simpleClassName(rhost)));
            }

            addrType = Socks5AddressType.IPv6;
         }
      }

      ctx.pipeline().replace(this.decoderName, this.decoderName, new Socks5CommandResponseDecoder());
      this.sendToProxyServer(new DefaultSocks5CommandRequest(Socks5CommandType.CONNECT, addrType, rhost, raddr.getPort()));
   }
}
