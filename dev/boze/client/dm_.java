package dev.boze.client;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class dm_ {
   public static final dm_ MAIN_HAND;
   public static final dm_ HELMET;
   public static final dm_ CHESTPLATE;
   public static final dm_ LEGGINGS;
   public static final dm_ BOOTS;
   public static final dm_ OFF_HAND;
   private static final dm_[] a;
   private static final long b = 78957570613062L;
   private static final long c;

   private static dm_[] a(Object[] var0) {
      // pseudo: var0[0];
      dm_[] var10000 = new dm_[(int)c];
      var10000[0] = MAIN_HAND;
      var10000[1] = HELMET;
      var10000[2] = CHESTPLATE;
      var10000[3] = LEGGINGS;
      var10000[4] = BOOTS;
      var10000[5] = OFF_HAND;
      return var10000;
   }

   static {
      long var14 = b ^ 26396194928773L;
      long var16 = var14 ^ 125416008545710L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 4625308771737194303L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var19 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      c = var19;
      MAIN_HAND = new dm_();
      HELMET = new dm_();
      CHESTPLATE = new dm_();
      LEGGINGS = new dm_();
      BOOTS = new dm_();
      OFF_HAND = new dm_();
      Object[] var20 = new Object[]{var16};
      long var18 = -6640590250067249829L;
      a = a(var20);
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
