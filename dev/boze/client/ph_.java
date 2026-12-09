package dev.boze.client;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.core.Direction;

// $VF: synthetic class
public class ph_ {
   public static final int[] a;

   static {
      long var7 = 122958413464301L ^ 120484918869370L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var7 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var7 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 7257685247530721954L;
      int var6 = (int)var2.doFinal(new byte[]{(byte)(var4 >>> 56), (byte)(var4 >>> 48), (byte)(var4 >>> 40), (byte)(var4 >>> 32), (byte)(var4 >>> 24), (byte)(var4 >>> 16), (byte)(var4 >>> 8), (byte)var4});
      long var16 = (((Object[])var6)[0] & 255L) << 56 | (((Object[])var6)[1] & 255L) << 48 | (((Object[])var6)[2] & 255L) << 40 | (((Object[])var6)[3] & 255L) << 32 | (((Object[])var6)[4] & 255L) << 24 | (((Object[])var6)[5] & 255L) << 16 | (((Object[])var6)[6] & 255L) << 8 | ((Object[])var6)[7] & 255L;
      int var10001 = -1;
      long var0 = var16;
      a = new int[Direction.values().length];

      try {
         a[Direction.DOWN.ordinal()] = 1;
      } catch (NoSuchFieldError var15) {
      }

      try {
         a[Direction.UP.ordinal()] = 2;
      } catch (NoSuchFieldError var14) {
      }

      try {
         a[Direction.NORTH.ordinal()] = 3;
      } catch (NoSuchFieldError var13) {
      }

      try {
         a[Direction.SOUTH.ordinal()] = 4;
      } catch (NoSuchFieldError var12) {
      }

      try {
         a[Direction.EAST.ordinal()] = 5;
      } catch (NoSuchFieldError var11) {
      }

      try {
         a[Direction.WEST.ordinal()] = (int)var0;
      } catch (NoSuchFieldError var10) {
      }
   }
}
