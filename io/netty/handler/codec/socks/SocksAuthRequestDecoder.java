package io.netty.handler.codec.socks;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ReplayingDecoder;
import io.netty.util.CharsetUtil;
import java.util.List;

public class SocksAuthRequestDecoder extends ReplayingDecoder<SocksAuthRequestDecoder.State> {
   private String username;

   public SocksAuthRequestDecoder() {
      super(SocksAuthRequestDecoder.State.CHECK_PROTOCOL_VERSION);
   }

   @Override
   public void decode(ChannelHandlerContext ctx, ByteBuf byteBuf, List<Object> out) throws Exception {
      switch ((SocksAuthRequestDecoder.State)this.state()) {
         case CHECK_PROTOCOL_VERSION:
            if (byteBuf.readByte() != SocksSubnegotiationVersion.AUTH_PASSWORD.byteValue()) {
               out.add(SocksCommonUtils.UNKNOWN_SOCKS_REQUEST);
               break;
            } else {
               this.checkpoint(SocksAuthRequestDecoder.State.READ_USERNAME);
            }
         case READ_USERNAME: {
            int fieldLength = byteBuf.readByte();
            this.username = byteBuf.readString(fieldLength, CharsetUtil.US_ASCII);
            this.checkpoint(SocksAuthRequestDecoder.State.READ_PASSWORD);
         }
         case READ_PASSWORD: {
            int fieldLength = byteBuf.readByte();
            String password = byteBuf.readString(fieldLength, CharsetUtil.US_ASCII);
            out.add(new SocksAuthRequest(this.username, password));
            break;
         }
         default:
            throw new Error("Unexpected request decoder state: " + this.state());
      }

      ctx.pipeline().remove(this);
   }

   public enum State {
      CHECK_PROTOCOL_VERSION,
      READ_USERNAME,
      READ_PASSWORD;
   }
}
