package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.level.block.Block;

public class fk_ extends ek_ {
   private static final long f = 55121544315784L;
   private static final Map i = new HashMap(13);

   public fk_() {
      super("scaffold", "Scaffold", "Manage Scaffold filter blocks", new String[0]);
   }

   @Override
   public void c(Object[] var1) {
      // pseudo: var1[0];
      LiteralArgumentBuilder var2 = (LiteralArgumentBuilder)var1[1];
      var2.then(
         a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fk_.c>"})
            .then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fk_.c>", rc_.a(new Object[0])}).executes(var1x -> {
               long var2x = f ^ 111847046953646L;
               long var4 = var2x ^ 38320394874593L;
               long var6 = var2x ^ 56995572939266L;
               long var8 = var2x ^ 107631124708736L;

               try {
                  Block var10 = rc_.b(new Object[]{var1x, "block"});
                  MutableComponent var10001 = var10.getName();
                  long var10002 = 4237063797164421502L;
                  this.d(new Object[]{"Added " + var10001.getString(), new Object[0], var6});
                  rq_ var10000 = mT.x.L;
                  var10001 = var10.getName();
                  var10002 = 4237063797164421502L;
                  var10000.h(new Object[]{var10001.getString(), var8});
                  mT.x.L.a();
                  return 1;
               } catch (Exception var11) {
                  ChatUtility.h(new Object[]{"Block not found!", var4, new Object[0]});
                  return 0;
               }
            }))
      );
      var2.then(
         a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fk_.c>"})
            .then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fk_.c>", rd_.a(new Object[]{mT.x.L})}).executes(var1x -> {
               long var2x = f ^ 54260416612448L;
               long var4 = var2x ^ 113482829383884L;
               long var6 = var2x ^ 110181553020694L;

               try {
                  Block var8 = rd_.b(new Object[]{var1x, "block"});
                  MutableComponent var10001 = var8.getName();
                  long var10002 = 577384286504354736L;
                  this.d(new Object[]{"Removed " + var10001.getString(), new Object[0], var4});
                  rq_ var10000 = mT.x.L;
                  var10001 = var8.getName();
                  var10002 = 577384286504354736L;
                  var10000.i(new Object[]{var10001.getString()});
                  mT.x.L.a();
                  return 1;
               } catch (Exception var9) {
                  this.f(new Object[]{"Block not found!", new Object[0], var6});
                  return 0;
               }
            }))
      );
      var2.then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fk_.c>"}).executes(var1x -> {
         long var2x = f ^ 101014245950162L;
         long var4 = var2x ^ 15049789735550L;
         long var6 = var2x ^ 131111689154027L;
         this.d(new Object[]{"Blocks: " + mT.x.L.a(new Object[0]).size(), new Object[0], var4});
         ChatUtility.l(new Object[]{mT.x.L.a(new Object[0]).stream().map(var0 -> {
            long var1xx = f ^ 46193145504709L;
            MutableComponent var10000 = var0.getName();
            long var10001 = -2042843498484275179L;
            return var10000.getString();
         }).toList(), var6});
         return 1;
      }));
      var2.then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fk_.c>"}).executes(var1x -> {
         long var2x = f ^ 16043787244426L;
         long var4 = var2x ^ 97823372415782L;
         this.d(new Object[]{"Clearing all blocks...", new Object[0], var4});
         mT.x.L.b(new Object[0]);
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
