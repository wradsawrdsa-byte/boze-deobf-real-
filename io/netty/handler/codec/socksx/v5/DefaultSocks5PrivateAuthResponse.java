package io.netty.handler.codec.socksx.v5;

import io.netty.handler.codec.DecoderResult;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;

public final class DefaultSocks5PrivateAuthResponse extends AbstractSocks5Message implements Socks5PrivateAuthResponse {
   private final Socks5PrivateAuthStatus status;

   public DefaultSocks5PrivateAuthResponse(Socks5PrivateAuthStatus authStatus) {
      this.status = ObjectUtil.checkNotNull(authStatus, "authStatus");
   }

   @Override
   public Socks5PrivateAuthStatus status() {
      return this.status;
   }

   @Override
   public String toString() {
      StringBuilder buf = new StringBuilder(StringUtil.simpleClassName(this));
      DecoderResult decoderResult = this.decoderResult();
      if (!decoderResult.isSuccess()) {
         buf.append("(decoderResult: ");
         buf.append(decoderResult);
         buf.append(", status: ");
         buf.append(this.status);
         buf.append(')');
      } else {
         buf.append("(status: ");
         buf.append(this.status);
         buf.append(')');
      }

      return buf.toString();
   }
}
