package dev.boze.client;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public abstract class g2 implements MinecraftAccess {
   private static final long bb = 12865085177496L;

   public abstract d__ a(Object[] var1);

   public boolean a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = bb ^ var2;
      long var4 = var2 ^ 27399587449631L;
      int var6 = StringDecryptor.a("r", 6618898224683965413L, var2);

      boolean var10000;
      label25: {
         try {
            if (this.a(new Object[]{var4}) == d__.Ghost) {
               var10000 = true;
               break label25;
            }
         } catch (MatchException var8) {
            throw var8;
         }

         var10000 = false;
      }

      try {
         if (StringDecryptor.a("r", 6512814694936904170L, var2)) {
            StringDecryptor.a("r", ++var6, 6503008715040550175L, var2);
         }

         return var10000;
      } catch (MatchException var7) {
         throw var7;
      }
   }

   public List a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = bb ^ var2;
      long var4 = var2 ^ 21749797054299L;
      StringDecryptor.a("r", 8282735440415519436L, var2);
      ArrayList var7 = new ArrayList();

      for (Field var11 : this.getClass().getDeclaredFields()) {
         try {
            label73: {
               try {
                  if (Option.class.isAssignableFrom(var11.getType())) {
                     break label73;
                  }
               } catch (Exception var22) {
                  throw var22;
               }

               boolean var10000;
               try {
                  var10000 = j3.class.isAssignableFrom(var11.getType());
               } catch (Exception var19) {
                  throw var19;
               }

               try {
                  if (!var10000) {
                     continue;
                  }

                  var11.setAccessible(true);
                  var26 = var11.get(this);
               } catch (Exception var21) {
                  throw var21;
               }

               j3 var12 = (j3)var26;
               Option[] var13 = var12.a(new Object[0]);
               int var14 = var13.length;
               int var15 = 0;

               while (var15 < var14) {
                  Option var16 = var13[var15];

                  try {
                     var16.g(new Object[]{this, true});
                     var7.add(var16);
                     var15++;
                  } catch (Exception var18) {
                     throw var18;
                  }
               }
               continue;
            }

            var11.setAccessible(true);
            Option var25;
            Option var27 = var25 = (Option)var11.get(this);

            try {
               var25.g(new Object[]{this, true});
               var7.add(var25);
            } catch (Exception var20) {
               try {
                  throw var27;
               } catch (Exception var17) {
                  throw var17;
               }
            }
         } catch (Exception var23) {
            sK.a(new Object[]{var23, var4});
            Boze.a.error("Unable to register a setting for a module, this can lead to instability and crashes");
         }
      }

      return var7;
   }

   static {
      long var3 = bb ^ 87975145498900L;
      long var10000 = 1248944711503228111L;
      if (b() == 0) {
         long var10001 = 1428326316511700210L;
         b(1);
      }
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
