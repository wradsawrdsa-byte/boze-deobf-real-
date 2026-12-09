package dev.boze.client;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

// $VF: synthetic class
public class pb_ {
   public static final int[] a;

   static {
      long var11 = 111758995978596L ^ 2187356019615L;
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[2];
      int var4 = 0;
      String var5 = "btw»\u0085eFÕ\u0089?¼ò\u008d\u0014\u008fç";
      int var6 = "btw»\u0085eFÕ\u0089?¼ò\u008d\u0014\u008fç".length();
      int var3 = 0;

      do {
         int var10001 = var3;
         var3 += 8;
         int var7 = (int)var5.substring(var10001, var3).getBytes("ISO-8859-1");
         var10001 = var4++;
         long var8 = (((Object[])var7)[0] & 255L) << 56 | (((Object[])var7)[1] & 255L) << 48 | (((Object[])var7)[2] & 255L) << 40 | (((Object[])var7)[3] & 255L) << 32 | (((Object[])var7)[4] & 255L) << 24 | (((Object[])var7)[5] & 255L) << 16 | (((Object[])var7)[6] & 255L) << 8 | ((Object[])var7)[7] & 255L;
         int var10 = (int)var1.doFinal(new byte[]{(byte)(var8 >>> 56), (byte)(var8 >>> 48), (byte)(var8 >>> 40), (byte)(var8 >>> 32), (byte)(var8 >>> 24), (byte)(var8 >>> 16), (byte)(var8 >>> 8), (byte)var8});
         long var10004 = (((Object[])var10)[0] & 255L) << 56 | (((Object[])var10)[1] & 255L) << 48 | (((Object[])var10)[2] & 255L) << 40 | (((Object[])var10)[3] & 255L) << 32 | (((Object[])var10)[4] & 255L) << 24 | (((Object[])var10)[5] & 255L) << 16 | (((Object[])var10)[6] & 255L) << 8 | ((Object[])var10)[7] & 255L;
         int var22 = -1;
         var0[var10001] = var10004;
      } while (var3 < var6);

      a = new int[dD.values().length];

      try {
         a[dD.CALC_FAILED.ordinal()] = 1;
      } catch (NoSuchFieldError var20) {
      }

      try {
         a[dD.CALC_FINISHED_NOW_EXECUTING.ordinal()] = 2;
      } catch (NoSuchFieldError var19) {
      }

      try {
         a[dD.CONTINUING_ONTO_PLANNED_NEXT.ordinal()] = 3;
      } catch (NoSuchFieldError var18) {
      }

      try {
         a[dD.SPLICING_ONTO_NEXT_EARLY.ordinal()] = 4;
      } catch (NoSuchFieldError var17) {
      }

      try {
         a[dD.NEXT_SEGMENT_CALC_FINISHED.ordinal()] = 5;
      } catch (NoSuchFieldError var16) {
      }

      try {
         a[dD.AT_GOAL.ordinal()] = (int)var0[0];
      } catch (NoSuchFieldError var15) {
      }

      try {
         a[dD.CANCELED.ordinal()] = (int)var0[1];
      } catch (NoSuchFieldError var14) {
      }
   }
}
