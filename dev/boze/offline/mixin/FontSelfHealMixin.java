package dev.boze.offline.mixin;

import dev.boze.client.q1;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(q1.class)
public class FontSelfHealMixin {
   @Inject(method = "<init>(SILjava/io/File;I)V", at = @At("HEAD"))
   private static void boze$ensureFont(short var0, int var1, File var2, int var3, CallbackInfo var4) {
      if (var2 != null) {
         try {
            if (var2.exists() && var2.length() > 0L) {
               return;
            }

            InputStream var5 = FontSelfHealMixin.class.getResourceAsStream("/assets/boze/fonts/lexend.ttf");

            try {
               if (var5 == null) {
                  return;
               }

               File var6 = var2.getParentFile();
               if (var6 != null) {
                  var6.mkdirs();
               }

               try (FileOutputStream var7 = new FileOutputStream(var2)) {
                  var7.write(var5.readAllBytes());
               }

               System.out.println("[boze-offline] restored font from jar -> " + var2);
            } catch (Throwable var13) {
               if (var5 != null) {
                  try {
                     var5.close();
                  } catch (Throwable var10) {
                     var13.addSuppressed(var10);
                  }
               }

               throw var13;
            }

            var5.close();
         } catch (Throwable var14) {
         }
      }
   }
}
