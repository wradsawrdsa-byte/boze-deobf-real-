package dev.boze.client;

import dev.boze.api.internal.interfaces.ICapes;
import dev.boze.api.utility.cape.CapeSource;
import java.util.ArrayList;
import java.util.Iterator;

public class jx_ implements ICapes {
   public final ArrayList a = new ArrayList();
   private static final long b = 121554629350021L;

   @Override
   public void addSource(CapeSource var1) {
      this.a.add(var1);
   }

   @Override
   public void removeSource(CapeSource var1) {
      this.a.remove(var1);
   }

   @Override
   public String[] getSources() {
      long var1 = b ^ 65676654393688L;
      String[] var4 = new String[this.a.size() + 1];
      var4[0] = "Boze Capes Server";
      long var10000 = 8030482082424883940L;
      String[] var9 = ModuleRegistry.b();
      int var5 = 1;
      String[] var3 = var9;
      Iterator var6 = this.a.iterator();

      while (true) {
         if (!var6.hasNext()) {
            var10 = var4;
            break;
         }

         CapeSource var7 = (CapeSource)var6.next();

         try {
            var10 = var4;
            if (var3 == null) {
               break;
            }

            var4[var5] = var7.name;
            var5++;
         } catch (MatchException var8) {
            long var10001 = 7886613641071988653L;
            throw a(var8);
         }
      }

      return var10;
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
