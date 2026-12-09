package io.netty.handler.codec.socks;

public enum SocksAuthStatus {
   SUCCESS((byte)0),
   FAILURE((byte)-1);

   private final byte b;

   SocksAuthStatus(byte b) {
      this.b = b;
   }

   @Deprecated
   public static SocksAuthStatus fromByte(byte var0) {
      return valueOf(var0);
   }

   public static SocksAuthStatus valueOf(byte b) {
      for (SocksAuthStatus code : values()) {
         if (code.b == b) {
            return code;
         }
      }

      return FAILURE;
   }

   public byte byteValue() {
      return this.b;
   }
}
