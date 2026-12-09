package dev.boze.offline.mixin;

import dev.boze.client.uI;
import dev.boze.offline.FontFallback;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Optional;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ReloadableResourceManager;
import net.minecraft.server.packs.resources.Resource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ReloadableResourceManager.class)
public class ResourceFallbackMixin {
   @Inject(method = "getResource", at = @At("HEAD"), cancellable = true)
   private void boze$fallback(Identifier var1, CallbackInfoReturnable<Optional<Resource>> var2) {
      if (var1 != null && "boze".equals(var1.getNamespace())) {
         String var3 = var1.getPath();

         try {
            ClassLoader var4 = Minecraft.class.getClassLoader();
            InputStream var5 = var4.getResourceAsStream("assets/boze/" + var3);
            if (var5 != null) {
               var5.close();
               return;
            }
         } catch (Throwable var7) {
         }

         System.out.println("[boze-offline] substituting missing asset: assets/boze/" + var3);
         int var8 = (int)substitute(var3);
         uI var10003 = new uI();
         byte[] var6 = (byte[])var8;
         var2.setReturnValue(Optional.of(new Resource(var10003, () -> new ByteArrayInputStream(var6))));
      }
   }

   private static byte[] substitute(String var0) {
      String var1 = var0.toLowerCase();
      if (var1.endsWith(".ttf") || var1.endsWith(".otf")) {
         return FontFallback.TTF;
      } else {
         return !var1.endsWith(".vert") && !var1.endsWith(".frag") && !var1.endsWith(".glsl") && !var1.contains("/shaders/")
            ? onePixelPng()
            : ("// boze-offline placeholder for " + var0 + "\n").getBytes();
      }
   }

   private static byte[] onePixelPng() {
      try {
         BufferedImage var0 = new BufferedImage(1, 1, 2);
         ByteArrayOutputStream var1 = new ByteArrayOutputStream();
         ImageIO.write(var0, "png", var1);
         return var1.toByteArray();
      } catch (Throwable var2) {
         return new byte[0];
      }
   }
}
