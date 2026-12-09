package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.level.block.Block;

public class e1 extends ek_ {
   private static final long f = 99740390688851L;
   private static final Map i = new HashMap(13);

   public e1() {
      super("nuker", "Nuker", "Manage Nuker filter blocks", new String[0]);
   }

   @Override
   public void c(Object[] var1) {
      // pseudo: var1[0];
      LiteralArgumentBuilder var2 = (LiteralArgumentBuilder)var1[1];
      var2.then(
         a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e1.c>"})
            .then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e1.c>", rc_.a(new Object[0])}).executes(var1x -> {
               long var2x = f ^ 63952235841290L;
               long var4 = var2x ^ 24043945547934L;
               long var6 = var2x ^ 5301393919101L;
               long var8 = var2x ^ 95553654819839L;

               try {
                  Block var10 = rc_.b(new Object[]{var1x, "block"});
                  MutableComponent var10001 = var10.getName();
                  long var10002 = 5526519374408861441L;
                  this.d(new Object[]{"Added " + var10001.getString(), new Object[0], var6});
                  rq_ var10000 = mJ.x.ae;
                  var10001 = var10.getName();
                  var10002 = 5526519374408861441L;
                  var10000.h(new Object[]{var10001.getString(), var8});
                  mJ.x.ae.a();
                  return 1;
               } catch (Exception var11) {
                  ChatUtility.h(new Object[]{"Block not found!", var4, new Object[0]});
                  return 0;
               }
            }))
      );
      var2.then(
         a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e1.c>"})
            .then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e1.c>", rd_.a(new Object[]{mJ.x.ae})}).executes(var1x -> {
               long var2x = f ^ 112907235623597L;
               long var4 = var2x ^ 97066702555610L;
               long var6 = var2x ^ 100381870562816L;

               try {
                  Block var8 = rd_.b(new Object[]{var1x, "block"});
                  MutableComponent var10001 = var8.getName();
                  long var10002 = -8568810167639702874L;
                  this.d(new Object[]{"Removed " + var10001.getString(), new Object[0], var4});
                  rq_ var10000 = mJ.x.ae;
                  var10001 = var8.getName();
                  var10002 = -8568810167639702874L;
                  var10000.i(new Object[]{var10001.getString()});
                  mJ.x.ae.a();
                  return 1;
               } catch (Exception var9) {
                  this.f(new Object[]{"Block not found!", new Object[0], var6});
                  return 0;
               }
            }))
      );
      var2.then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e1.c>"}).executes(var1x -> {
         long var2x = f ^ 57975718530337L;
         long var4 = var2x ^ 11282340415062L;
         long var6 = var2x ^ 124021527275971L;
         this.d(new Object[]{"Blocks: " + mJ.x.ae.a(new Object[0]).size(), new Object[0], var4});
         ChatUtility.l(new Object[]{mJ.x.ae.a(new Object[0]).stream().map(var0 -> {
            long var1xx = f ^ 119677055399495L;
            MutableComponent var10000 = var0.getName();
            long var10001 = 9079101703519172172L;
            return var10000.getString();
         }).toList(), var6});
         return 1;
      }));
      var2.then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e1.c>"}).executes(var1x -> {
         long var2x = f ^ 51002088213788L;
         long var4 = var2x ^ 18255769405035L;
         this.d(new Object[]{"Clearing all blocks...", new Object[0], var4});
         mJ.x.ae.b(new Object[0]);
         return 1;
      }));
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
