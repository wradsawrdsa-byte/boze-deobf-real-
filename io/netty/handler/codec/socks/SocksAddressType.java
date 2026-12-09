package io.netty.handler.codec.socks;

public enum SocksAddressType {
   IPv4((byte)1),
   DOMAIN((byte)3),
   IPv6((byte)4),
   UNKNOWN((byte)-1);

   private final byte b;

   SocksAddressType(byte b) {
      this.b = b;
   }

   @Deprecated
   public static SocksAddressType fromByte(byte var0) {
      return valueOf(var0);
   }

   public static SocksAddressType valueOf(byte b) {
      for (SocksAddressType code : values()) {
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
