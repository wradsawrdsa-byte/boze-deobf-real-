package io.netty.handler.codec.socks;

public enum SocksCmdType {
   CONNECT((byte)1),
   BIND((byte)2),
   UDP((byte)3),
   UNKNOWN((byte)-1);

   private final byte b;

   SocksCmdType(byte b) {
      this.b = b;
   }

   @Deprecated
   public static SocksCmdType fromByte(byte var0) {
      return valueOf(var0);
   }

   public static SocksCmdType valueOf(byte b) {
      for (SocksCmdType code : values()) {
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
