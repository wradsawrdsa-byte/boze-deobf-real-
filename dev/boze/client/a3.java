package dev.boze.client;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class a3 {
   public static final a3 Equip;
   public static final a3 Rise;
   public static final a3 Acquire;
   public static final a3 Dive;
   public static final a3 Attack;
   public static final a3 SwapOn;
   private static final a3[] a;
   private static final long c = 93165875089506L;
   private static final long d;

   private static a3[] a(Object[] var0) {
      // pseudo: var0[0];
      a3[] var10000 = new a3[(int)d];
      var10000[0] = Equip;
      var10000[1] = Rise;
      var10000[2] = Acquire;
      var10000[3] = Dive;
      var10000[4] = Attack;
      var10000[5] = SwapOn;
      return var10000;
   }

   static {
      long var14 = c ^ 28182944509677L;
      long var16 = var14 ^ 124751218824073L;
      long var10000 = -4979382712708581599L;
      if (b() != null) {
         String[] var18 = new String[1];
         long var10001 = -4970485116695984512L;
         b(var18);
      }

      Cipher var0;
      Cipher var19 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var19.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 5191061544426421366L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var22 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var20 = -1;
      d = var22;
      Equip = new a3();
      Rise = new a3();
      Acquire = new a3();
      Dive = new a3();
      Attack = new a3();
      SwapOn = new a3();
      Object[] var23 = new Object[]{var16};
      long var21 = -4935610509825490245L;
      a = a(var23);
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
