package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import dev.boze.api.BozeInstance;
import dev.boze.api.addon.AddonModule;
import dev.boze.api.client.module.BaseModule;
import dev.boze.api.client.module.BaseModule$BaseModuleArgument;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class e0 extends ek_ {
   private static final long f = 97134766408630L;
   private static final Map i = new HashMap(13);

   public e0() {
      super("notify", "Notify", "Enable and disable notifications for modules", new String[0]);
   }

   @Override
   public void c(Object[] var1) {
      // pseudo: var1[0];
      LiteralArgumentBuilder var2 = (LiteralArgumentBuilder)var1[1];
      var2.then(
         ((RequiredArgumentBuilder)((RequiredArgumentBuilder)a(
                     new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e0.c>", BaseModule$BaseModuleArgument.module()}
                  )
                  .executes(var0 -> {
                     long var1x = f ^ 36620246119033L;
                     long var10000 = -5345939332597513306L;
                     int var6 = eU.a();
                     BaseModule var4 = BaseModule$BaseModuleArgument.getModule(var0, "module");
                     int var3 = var6;

                     boolean var8;
                     label22: {
                        label21: {
                           try {
                              var7 = var4;
                              var8 = var4.shouldNotify();
                              if (var3 == 0) {
                                 break label22;
                              }

                              if (!var8) {
                                 break label21;
                              }
                           } catch (MatchException var5) {
                              long var10001 = -5438711837457885337L;
                              throw a(var5);
                           }

                           var8 = false;
                           break label22;
                        }

                        var8 = true;
                     }

                     var7.setNotify(var8);
                     return 1;
                  }))
               .then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e0.c>"}).executes(var0 -> {
                  BaseModule var3 = BaseModule$BaseModuleArgument.getModule(var0, "module");
                  var3.setNotify(true);
                  return 1;
               })))
            .then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e0.c>"}).executes(var0 -> {
               BaseModule var3 = BaseModule$BaseModuleArgument.getModule(var0, "module");
               var3.setNotify(false);
               return 1;
            }))
      );
      var2.then(
         ((LiteralArgumentBuilder)a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e0.c>"})
               .then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e0.c>"}).executes(var0 -> {
                  long var1x = f ^ 93153164167263L;
                  long var10000 = -3465206041476793984L;
                  int var8 = eU.a();
                  Iterator var4 = BozeInstance.INSTANCE.getModules().iterator();
                  int var3 = var8;

                  while (true) {
                     if (var4.hasNext()) {
                        AddonModule var5 = (AddonModule)var4.next();

                        try {
                           var5.setNotify(true);
                           if (var3 != 0) {
                              continue;
                           }
                           break;
                        } catch (MatchException var6) {
                           long var10 = -3556817240565469887L;
                           throw a(var6);
                        }
                     }

                     var9 = new Object[0];
                     long var10001 = -3531874660468466790L;
                     break;
                  }

                  for (Module var7 : Boze.a(var9).a) {
                     Object[] var10003 = new Object[]{true};
                     long var10002 = -3512131256041899713L;
                     var7.p(var10003);
                     if (var3 == 0) {
                        break;
                     }
                  }

                  return 1;
               })))
            .then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e0.c>"}).executes(var0 -> {
               long var1x = f ^ 14148423958283L;
               long var10000 = -523186045631148332L;
               int var8 = eU.a();
               Iterator var4 = BozeInstance.INSTANCE.getModules().iterator();
               int var3 = var8;

               while (true) {
                  if (var4.hasNext()) {
                     AddonModule var5 = (AddonModule)var4.next();

                     try {
                        var5.setNotify(false);
                        if (var3 != 0) {
                           continue;
                        }
                        break;
                     } catch (MatchException var6) {
                        long var10 = -434599604880270827L;
                        throw a(var6);
                     }
                  }

                  var9 = new Object[0];
                  long var10001 = -457085865532265266L;
                  break;
               }

               for (Module var7 : Boze.a(var9).a) {
                  Object[] var10003 = new Object[]{false};
                  long var10002 = -570198630769013141L;
                  var7.p(var10003);
                  if (var3 == 0) {
                     break;
                  }
               }

               return 1;
            }))
      );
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
