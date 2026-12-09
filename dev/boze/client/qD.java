package dev.boze.client;

import com.mojang.blaze3d.PrimitiveTopology;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class qD {
   public static p8 a;
   private static final long b = 49102185654994L;
   private static final long c;

   public static void a(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = b ^ var1;
      long var3 = var1 ^ 31998735916554L;
      long var5 = var1 ^ 12906615193864L;
      long var7 = var1 ^ 19583802322410L;
      long var9 = var1 ^ 24008571665157L;
      long var11 = var1 ^ 37126795787348L;
      a = new p8(p7.f, PrimitiveTopology.TRIANGLES, 4, (int)c);
      a.d(new Object[]{var7});
      a.g(new Object[]{var3});
      p8 var10000 = a;
      p8 var10001 = a;
      Object[] var10006 = new Object[]{null, null, -1.0};
      var10006[1] = var11;
      var10006[0] = -1.0;
      int var14 = var10001.b(var10006).a(new Object[0]);
      p8 var10002 = a;
      Object[] var10007 = new Object[]{null, null, 1.0};
      var10007[1] = var11;
      var10007[0] = -1.0;
      int var10003 = var10002.b(var10007).a(new Object[0]);
      p8 var10004 = a;
      Object[] var10009 = new Object[]{null, null, 1.0};
      var10009[1] = var11;
      var10009[0] = 1.0;
      int var15 = var10004.b(var10009).a(new Object[0]);
      p8 var10005 = a;
      Object[] var10010 = new Object[]{null, null, -1.0};
      var10010[1] = var11;
      var10010[0] = 1.0;
      var10007 = new Object[]{null, null, null, null, var10005.b(var10010).a(new Object[0])};
      var10007[3] = var15;
      var10007[2] = var10003;
      var10007[1] = var5;
      var10007[0] = var14;
      var10000.b(var10007);
      a.e(new Object[]{var9});
   }

   static {
      long var0 = b ^ 14761645786623L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 4805285230633107567L;
      int var6 = (int)var2.doFinal(new byte[]{(byte)(var4 >>> 56), (byte)(var4 >>> 48), (byte)(var4 >>> 40), (byte)(var4 >>> 32), (byte)(var4 >>> 24), (byte)(var4 >>> 16), (byte)(var4 >>> 8), (byte)var4});
      long var7 = (((Object[])var6)[0] & 255L) << 56 | (((Object[])var6)[1] & 255L) << 48 | (((Object[])var6)[2] & 255L) << 40 | (((Object[])var6)[3] & 255L) << 32 | (((Object[])var6)[4] & 255L) << 24 | (((Object[])var6)[5] & 255L) << 16 | (((Object[])var6)[6] & 255L) << 8 | ((Object[])var6)[7] & 255L;
      int var10001 = -1;
      c = var7;
   }
}
