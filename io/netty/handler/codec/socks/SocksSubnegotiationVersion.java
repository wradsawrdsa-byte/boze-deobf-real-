package io.netty.handler.codec.socks;

public enum SocksSubnegotiationVersion {
   AUTH_PASSWORD((byte)1),
   UNKNOWN((byte)-1);

   private final byte b;

   SocksSubnegotiationVersion(byte b) {
      this.b = b;
   }

   @Deprecated
   public static SocksSubnegotiationVersion fromByte(byte var0) {
      return valueOf(var0);
   }

   public static SocksSubnegotiationVersion valueOf(byte b) {
      for (SocksSubnegotiationVersion code : values()) {
         if (code.b == b) {
            return code;
         }
      }

      return UNKNOWN;
   }

   public byte byteValue() {
      return this.b;
   }
}
