package io.netty.handler.codec.socksx.v5;

import io.netty.util.internal.ObjectUtil;

public final class Socks5PrivateAuthStatus implements Comparable<Socks5PrivateAuthStatus> {
   public static final Socks5PrivateAuthStatus SUCCESS = new Socks5PrivateAuthStatus(0, "SUCCESS");
   public static final Socks5PrivateAuthStatus FAILURE = new Socks5PrivateAuthStatus(255, "FAILURE");
   private final byte byteValue;
   private final String name;
   private String text;

   public static Socks5PrivateAuthStatus valueOf(byte var0) {
      switch (var0) {
         case -1:
            return FAILURE;
         case 0:
            return SUCCESS;
         default:
            return new Socks5PrivateAuthStatus(var0);
      }
   }

   private Socks5PrivateAuthStatus(int byteValue) {
      this(byteValue, "UNKNOWN");
   }

   public Socks5PrivateAuthStatus(int byteValue, String name) {
      this.name = ObjectUtil.checkNotNull(name, "name");
      this.byteValue = (byte)byteValue;
   }

   public byte byteValue() {
      return this.byteValue;
   }

   public boolean isSuccess() {
      return this.byteValue == 0;
   }

   @Override
   public int hashCode() {
      return this.byteValue;
   }

   @Override
   public boolean equals(Object obj) {
      return !(obj instanceof Socks5PrivateAuthStatus) ? false : this.byteValue == ((Socks5PrivateAuthStatus)obj).byteValue;
   }

   public int compareTo(Socks5PrivateAuthStatus o) {
      return this.byteValue - o.byteValue;
   }

   @Override
   public String toString() {
      String text = this.text;
      if (text == null) {
         this.text = text = this.name + 40 + (this.byteValue & 0xFF) + 41;
      }

      return text;
   }
}
