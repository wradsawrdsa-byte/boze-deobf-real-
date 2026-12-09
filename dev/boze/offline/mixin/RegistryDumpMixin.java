package dev.boze.offline.mixin;

import java.io.File;
import java.io.FileWriter;
import java.lang.reflect.Field;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class RegistryDumpMixin {
   private static volatile boolean boze$dumped = false;

   @Inject(method = "tick", at = @At("HEAD"))
   private void boze$dumpRegistry(CallbackInfo var1) {
      if (!boze$dumped) {
         try {
            Class var2 = Class.forName("dev.boze.api.client.ModuleManager");
            Field var3 = var2.getDeclaredField("b");
            var3.setAccessible(true);
            if (!(var3.get(null) instanceof Object[] var5)) {
               return;
            }

            if (var5.length == 0) {
               return;
            }

            boze$dumped = true;
            ArrayList var6 = new ArrayList();

            for (Object var10 : var5) {
               if (var10 != null) {
                  String var11 = boze$name(var10);
                  var6.add(var11 + "\t" + var10.getClass().getName());
               }
            }

            File var15 = new File(Minecraft.getInstance().gameDirectory, "module-map.tsv");

            try (FileWriter var16 = new FileWriter(var15)) {
               for (String var18 : var6) {
                  var16.write(var18);
                  var16.write(10);
               }
            }

            System.out.println("[boze-offline] dumped " + var6.size() + " module names -> " + var15);
         } catch (Throwable var14) {
         }
      }
   }

   private static String boze$name(Object var0) {
      try {
         Field var1 = var0.getClass().getField("c");
         Object var2 = var1.get(var0);
         if (var2 instanceof String) {
            return (String)var2;
         }
      } catch (Throwable var3) {
      }

      return "?";
   }
}
