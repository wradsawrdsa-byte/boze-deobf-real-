package dev.boze.client;

import java.io.File;
import java.io.FileInputStream;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.nbt.CompoundTag;

public class rD extends Option {
   private String n;
   private final String o;
   private static final long p = 74580682702799L;
   private static final Map s = new HashMap(13);

   public rD(String var1, String var2, String var3) {
      super(var1, var3);
      this.n = var2;
      this.o = var2;
   }

   public FileInputStream a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = p ^ var2;
      boolean var10000 = StringDecryptor.a("r", 5352835267505516721L, var2);
      File var5 = new File(sQ.b, this.b(new Object[0]) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/rD.a>");
      boolean var4 = var10000;

      label54: {
         label53: {
            try {
               var10000 = var5.exists();
               if (!var4) {
                  break label54;
               }

               if (var10000) {
                  break label53;
               }
            } catch (Exception var10) {
               throw var10;
            }

            var5 = new File(sQ.b, this.b(new Object[0]) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/rD.a>");
         }

         var10000 = var5.exists();
      }

      label45: {
         label44: {
            try {
               if (var2 <= 0L || !var4) {
                  break label45;
               }

               if (var10000) {
                  break label44;
               }
            } catch (Exception var9) {
               throw var9;
            }

            var5 = new File(sQ.b, this.b(new Object[0]) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/rD.a>");
         }

         var10000 = var5.exists();
      }

      try {
         if (!var10000) {
            this.d(new Object[]{""});
            return null;
         }
      } catch (Exception var8) {
         throw var8;
      }

      try {
         return new FileInputStream(var5);
      } catch (Exception var7) {
         this.d(new Object[]{""});
         return null;
      }
   }

   public String b(Object[] var1) {
      return this.n;
   }

   public String c(Object[] var1) {
      return this.n = this.o;
   }

   public String d(Object[] var1) {
      String var2 = (String)var1[0];
      return this.n = var2;
   }

   @Override
   public CompoundTag a(Object[] var1) {
      CompoundTag var4 = (CompoundTag)var1[0];
      // pseudo: var1[1];
      var4.putString("Value", this.n);
      return var4;
   }

   public String e(Object[] var1) {
      // pseudo: var1[0];
      CompoundTag var2 = (CompoundTag)var1[1];
      this.n = var2.getStringOr("Value", this.n);
      return this.n;
   }

   @Override
   public Object c(Object[] param1) {
      CompoundTag var2 = (CompoundTag)var1[0];
      long var3 = (Long)var1[1];
      long var5 = var3 ^ 18864384527033L;
      return this.e(new Object[]{var5, var2});
   }

   @Override
   public Object b(Object[] var1) {
      // pseudo: var1[0];
      return this.c(new Object[0]);
   }

   @Override
   public Object a(Object[] var1) {
      // pseudo: var1[0];
      return this.b(new Object[0]);
   }

   private static String b(byte[] var0) {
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
