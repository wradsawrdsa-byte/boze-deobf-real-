package dev.boze.client;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class qx_ {
   public static final qv_ a;
   public static final qv_ b;
   public static final qv_ c;
   public static final qv_ d;
   public static final qv_ e;
   public static final qv_ f;
   public static final qv_ g;
   public static final qv_ h;
   public static final qv_ i;
   public static final qv_ j;
   public static final qv_ k;
   public static final qv_ l;
   public static final qv_ m;
   public static final qv_ n;
   public static final qv_ o;
   public static final qv_ p;
   public static final qv_ q;
   public static final qv_ r;
   public static final qv_ s;
   public static final qv_ t;
   public static final qv_ u;
   public static final qv_ v;
   public static final qv_ w;
   public static final qv_ x;
   public static final qv_ y;
   public static final qv_ z;
   public static final qv_ A;
   public static final qv_ B;
   public static final qv_ C;
   public static final qv_ D;
   public static final qv_ E;
   public static final qv_ F;
   public static final qv_ G;
   public static final qv_ H;
   public static final qv_ I;
   public static final qv_ J;
   public static final qv_ K;
   public static final qv_ L;
   public static final qv_ M;
   public static final qv_ N;
   public static final qv_ O;
   public static final qv_ P;
   public static final qv_ Q;
   public static final qv_ R;
   public static final qv_ S;
   public static final qv_ T;

   static {
      _clinit_done: {
      long var11 = 139068454847255L ^ 58668542729547L;
      long var13 = var11 ^ 104195914806114L;
      long var15 = var11 ^ 11580313330995L;
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[42];
      int var4 = 0;
      String var5 = "9æ#I¤÷bêG\u00864öðü\u001bP·³$Ò»/?Úèm\u009cû\u0093\u0084-\u0013ÚhÆ\u0095$N¬±1Öê®t6À3MáF\u0007\u009e®\u0019\u0090D{P TçÉ¹U¨[>×Ë¥\u001cå\u0090V¢S\t®\u0012\u000f0c2¶\u008dXp6`ä¾\u0012Èga\u009eßÛôÁi^ôÇ±\u0004DàM\u008d=\u0089\bdMÙ9/ü0\u001axØ6w1tóÌÝ\u0018+Ïú7[¯O nþ$r\u0018\u001aÌØ©\u0094ù\u0004íN[·d\u0012&û\u001eIÇ®\u0088è\"Þ\\\u000bF\n\u001a%\u0017z»\u0005\u0006uûò\"9!|P+\u0019\u0086\u000e\b`ÏÄk[Ö|2)FÀ\u0096[Ù\\\u001cN7ï\u0098õ%w\u008e\u0004ßÜÃMuØt3ä\u0094q×\u0015Ð5++t\u008e:\u001a6þ¶«\rzì\u0097ùXÿªR¬\u0016)«\u000f\u0003\u0090\u0082A¶U\u0015\u000f3Ð\u009f$\u000fo\u0086FÔ¤^ 6\u001e?ã{\u0019þ û£ªîÈk!,\u0001\u009f\u009c4u;l\u0088\u0005=\u008cÎÜ\u0084Ü\u001dýµ¾\u0018t\u009flÁáfX«";
      int var6 = "9æ#I¤÷bêG\u00864öðü\u001bP·³$Ò»/?Úèm\u009cû\u0093\u0084-\u0013ÚhÆ\u0095$N¬±1Öê®t6À3MáF\u0007\u009e®\u0019\u0090D{P TçÉ¹U¨[>×Ë¥\u001cå\u0090V¢S\t®\u0012\u000f0c2¶\u008dXp6`ä¾\u0012Èga\u009eßÛôÁi^ôÇ±\u0004DàM\u008d=\u0089\bdMÙ9/ü0\u001axØ6w1tóÌÝ\u0018+Ïú7[¯O nþ$r\u0018\u001aÌØ©\u0094ù\u0004íN[·d\u0012&û\u001eIÇ®\u0088è\"Þ\\\u000bF\n\u001a%\u0017z»\u0005\u0006uûò\"9!|P+\u0019\u0086\u000e\b`ÏÄk[Ö|2)FÀ\u0096[Ù\\\u001cN7ï\u0098õ%w\u008e\u0004ßÜÃMuØt3ä\u0094q×\u0015Ð5++t\u008e:\u001a6þ¶«\rzì\u0097ùXÿªR¬\u0016)«\u000f\u0003\u0090\u0082A¶U\u0015\u000f3Ð\u009f$\u000fo\u0086FÔ¤^ 6\u001e?ã{\u0019þ û£ªîÈk!,\u0001\u009f\u009c4u;l\u0088\u0005=\u008cÎÜ\u0084Ü\u001dýµ¾\u0018t\u009flÁáfX«".length();
      int var3 = 0;

      label24:
      while (true) {
         int var10001 = var3;
         var3 += 8;
         int var7 = (int)var5.substring(var10001, var3).getBytes("ISO-8859-1");
         long[] var19 = var0;
         var10001 = var4++;
         long var22 = (((Object[])var7)[0] & 255L) << 56 | (((Object[])var7)[1] & 255L) << 48 | (((Object[])var7)[2] & 255L) << 40 | (((Object[])var7)[3] & 255L) << 32 | (((Object[])var7)[4] & 255L) << 24 | (((Object[])var7)[5] & 255L) << 16 | (((Object[])var7)[6] & 255L) << 8 | ((Object[])var7)[7] & 255L;
         int var24 = -1;

         while (true) {
            long var8 = var22;
            int var10 = (int)var1.doFinal(new byte[]{(byte)(var8 >>> 56), (byte)(var8 >>> 48), (byte)(var8 >>> 40), (byte)(var8 >>> 32), (byte)(var8 >>> 24), (byte)(var8 >>> 16), (byte)(var8 >>> 8), (byte)var8});
            long var26 = (((Object[])var10)[0] & 255L) << 56 | (((Object[])var10)[1] & 255L) << 48 | (((Object[])var10)[2] & 255L) << 40 | (((Object[])var10)[3] & 255L) << 32 | (((Object[])var10)[4] & 255L) << 24 | (((Object[])var10)[5] & 255L) << 16 | (((Object[])var10)[6] & 255L) << 8 | ((Object[])var10)[7] & 255L;
            switch (var24) {
               case 0:
                  var19[var10001] = var26;
                  if (var3 >= var6) {
                     a = new qv_(new qt_((int)var0[10], (int)var0[6], (int)var0[6]), 1.0F, var15, 1.0F);
                     b = new qv_(new qt_((int)var0[17], (int)var0[27], (int)var0[27]), 1.0F, var15, 1.0F);
                     c = new qv_(new qt_((int)var0[22], (int)var0[30], (int)var0[30]), 1.0F, var15, 1.0F);
                     d = new qv_(new qt_((int)var0[24], (int)var0[23], (int)var0[23]), 1.0F, var15, 1.0F);
                     e = new qv_(new qt_((int)var0[6], (int)var0[6], 0), 1.0F, var15, 1.0F);
                     f = new qv_(new qt_((int)var0[6], 0, 0), 1.0F, var15, 1.0F);
                     g = new qv_(new qt_(0, (int)var0[6], 0), 1.0F, var15, 1.0F);
                     h = new qv_(new qt_(0, 0, (int)var0[6]), 1.0F, var15, 1.0F);
                     i = new qv_(new qt_((int)var0[12], (int)var0[7], (int)var0[8]), 0.1F, var15, 1.0F);
                     j = new qv_(new qt_((int)var0[25], (int)var0[41], (int)var0[28]), 1.0F, var15, 1.0F);
                     k = new qv_(new qr_(), 0.1F, var15, 1.0F);
                     l = new qv_(new qt_((int)var0[6], 0, 0), 0.1F, var15, 1.0F);
                     m = new qv_(new qt_((int)var0[6], (int)var0[6], 0), 0.1F, var15, 1.0F);
                     n = new qv_(new qt_(0, (int)var0[6], 0), 0.1F, var15, 1.0F);
                     o = new qv_(new qt_(0, 0, (int)var0[6]), 0.1F, var15, 1.0F);
                     p = new qv_(new qt_((int)var0[6], (int)var0[6], (int)var0[6]), 0.0F, var15, 1.0F);
                     q = new qv_(new qt_((int)var0[20], (int)var0[29], (int)var0[29]), 0.7F, var15, 0.0F);
                     r = new qv_(new qt_((int)var0[15], (int)var0[18], (int)var0[33]), 0.1F, var15, 1.0F);
                     s = new qv_(new qt_((int)var0[35], (int)var0[26], (int)var0[26]), 0.1F, var15, 1.0F);
                     t = new qv_(new qt_((int)var0[26], (int)var0[35], (int)var0[35]), 0.1F, var15, 1.0F);
                     u = new qv_(new qt_((int)var0[35], (int)var0[26], (int)var0[35]), 0.1F, var15, 1.0F);
                     v = new qv_(new qt_((int)var0[26], (int)var0[35], (int)var0[26]), 0.1F, var15, 1.0F);
                     w = new qv_(new qt_((int)var0[9], (int)var0[35], (int)var0[26]), 1.0F, var15, 1.0F);
                     x = new qv_(new qt_((int)var0[35], (int)var0[26], (int)var0[26]), 1.0F, var15, 1.0F);
                     y = new qv_(new qt_((int)var0[26], (int)var0[35], (int)var0[35]), 1.0F, var15, 1.0F);
                     z = new qv_(new qt_((int)var0[35], (int)var0[26], (int)var0[35]), 1.0F, var15, 1.0F);
                     A = new qv_(new qt_((int)var0[26], (int)var0[35], (int)var0[26]), 1.0F, var15, 1.0F);
                     B = new qv_(new qt_(var13, (int)var0[4]), 0.1F, var15, 1.0F);
                     C = new qv_(new qt_(var13, (int)var0[36]), 0.1F, var15, 1.0F);
                     D = new qv_(new qt_(var13, (int)var0[32]), 0.1F, var15, 1.0F);
                     E = new qv_(new qt_(var13, (int)var0[16]), 0.1F, var15, 1.0F);
                     F = new qv_(new qt_(var13, (int)var0[13]), 0.1F, var15, 1.0F);
                     G = new qv_(new qt_(var13, (int)var0[21]), 0.1F, var15, 1.0F);
                     H = new qv_(new qt_((int)var0[34], (int)var0[39], (int)var0[39]), 0.78F, var15, 0.0F);
                     I = new qv_(new qt_((int)var0[0], (int)var0[38], (int)var0[38]), 0.88F, var15, 0.0F);
                     J = new qv_(new qt_((int)var0[3], (int)var0[5], (int)var0[5]), 0.94F, var15, 0.0F);
                     K = new qv_(new qt_(0, 0, 0), 0.0F, var15, 0.0F);
                     L = new qv_(new qt_((int)var0[19], (int)var0[31], (int)var0[31]), 0.78F, var15, 0.0F);
                     M = new qv_(new qt_((int)var0[31], (int)var0[31], (int)var0[31]), 1.0F, var15, 0.0F);
                     N = new qv_(new qt_((int)var0[37], (int)var0[2], (int)var0[2]), 1.0F, var15, 1.0F);
                     O = new qv_(new qt_((int)var0[40], (int)var0[11], (int)var0[11]), 1.0F, var15, 1.0F);
                     P = new qv_(new qt_((int)var0[27], (int)var0[27], (int)var0[27]), 0.6F, var15, 1.0F);
                     Q = new qv_(new qt_((int)var0[14], (int)var0[1], (int)var0[6]), 1.0F, var15, 1.0F);
                     R = new qv_(new qt_(0, (int)var0[6], 0), 0.5F, var15, 1.0F);
                     S = new qv_(new qt_((int)var0[6], (int)var0[6], 0), 1.0F, var15, 1.0F);
                     T = new qv_(new qt_((int)var0[6], (int)var0[6], 0), 0.5F, var15, 1.0F);
                     qr_ var17 = (qr_)k.b;
                     var17.d.add(new qt_((int)var0[6], 0, 0));
                     var17.d.add(new qt_(0, (int)var0[6], 0));
                     var17.e = true;
                     break _clinit_done;
                  }
                  break;
               default:
                  var19[var10001] = var26;
                  if (var3 < var6) {
                     continue label24;
                  }

                  var5 = "þFÑöAs!\u0091½\u0091\u0099\u008f\u0007æ\u0087á";
                  var6 = "þFÑöAs!\u0091½\u0091\u0099\u008f\u0007æ\u0087á".length();
                  var3 = 0;
            }

            var10001 = var3;
            var3 += 8;
            var7 = (int)var5.substring(var10001, var3).getBytes("ISO-8859-1");
            var19 = var0;
            var10001 = var4++;
            var22 = (((Object[])var7)[0] & 255L) << 56 | (((Object[])var7)[1] & 255L) << 48 | (((Object[])var7)[2] & 255L) << 40 | (((Object[])var7)[3] & 255L) << 32 | (((Object[])var7)[4] & 255L) << 24 | (((Object[])var7)[5] & 255L) << 16 | (((Object[])var7)[6] & 255L) << 8 | ((Object[])var7)[7] & 255L;
            var24 = 0;
         }
      }
      }
   }
}
