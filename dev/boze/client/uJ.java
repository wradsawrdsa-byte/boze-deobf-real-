package dev.boze.client;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class uJ {
   private static final long a = 105993664336179L;
   private static final long b;

   public static void a(Object[] var0) {
      long var1 = (Long)var0[0];
      InputStream var3 = (InputStream)var0[1];
      File var4 = (File)var0[2];
      var1 = a ^ var1;
      long var5 = var1 ^ 44662338896954L;
      long var7 = var1 ^ 111021687811060L;

      try {
         FileOutputStream var9 = new FileOutputStream(var4);
         b(new Object[]{var3, var5, var9});
         var3.close();
         var9.close();
      } catch (IOException var10) {
         sK.a(new Object[]{var10, var7});
      }
   }

   public static void b(Object[] var0) {
      InputStream var2 = (InputStream)var0[0];
      long var3 = (Long)var0[1];
      OutputStream var1 = (OutputStream)var0[2];
      var3 = a ^ var3;
      long var5 = var3 ^ 48383078039293L;
      Module[] var10000 = StringDecryptor.a("r", -1508495003013789432L, var3);
      byte[] var8 = new byte[(int)b];
      Module[] var7 = var10000;

      int var9;
      try {
         while ((var9 = var2.read(var8)) != -1) {
            try {
               var1.write(var8, 0, var9);
               if (var7 == null) {
                  continue;
               }
               break;
            } catch (IOException var11) {
               throw StringDecryptor.a("r", var11, -1669461129689990196L, var3);
            }
         }
      } catch (IOException var12) {
         sK.a(new Object[]{var12, var5});
      }
   }

   static {
      long var0 = a ^ 106668385840352L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -8459839026516429375L;
      int var6 = (int)var2.doFinal(new byte[]{(byte)(var4 >>> 56), (byte)(var4 >>> 48), (byte)(var4 >>> 40), (byte)(var4 >>> 32), (byte)(var4 >>> 24), (byte)(var4 >>> 16), (byte)(var4 >>> 8), (byte)var4});
      long var7 = (((Object[])var6)[0] & 255L) << 56 | (((Object[])var6)[1] & 255L) << 48 | (((Object[])var6)[2] & 255L) << 40 | (((Object[])var6)[3] & 255L) << 32 | (((Object[])var6)[4] & 255L) << 24 | (((Object[])var6)[5] & 255L) << 16 | (((Object[])var6)[6] & 255L) << 8 | ((Object[])var6)[7] & 255L;
      int var10001 = -1;
      b = var7;
   }
}
