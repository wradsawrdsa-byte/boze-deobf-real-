package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import dev.boze.client.lS;
import java.nio.file.Path;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.server.packs.DownloadQueue;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(DownloadQueue.class)
public abstract class MixinDownloader {
   @Shadow
   @Final
   private Path cacheDir;
   private static final long a = 40004128922979L;

   @ModifyExpressionValue(
      method = "lambda$runDownload$0",
      at = @At(value = "INVOKE", target = "Ljava/nio/file/Path;resolve(Ljava/lang/String;)Ljava/nio/file/Path;")
   )
   private Path method_55485$HEAD(Path var1, @Local(argsOnly = true) UUID var2) {
      long var3 = a ^ 68894295688037L;

      try {
         lS var10000 = lS.x;
         Object[] var8 = new Object[0];
         long var10002 = 6384415352319471876L;
         if (!var10000.m(var8) || Minecraft.getInstance().isLocalServer()) {
            return var1;
         }
      } catch (RuntimeException var7) {
         long var10001 = 6430946724965173640L;
         throw a(var7);
      }

      UUID var5 = Minecraft.getInstance().getUser().getProfileId();

      try {
         if (var5 == null) {
            throw new RuntimeException("Intentional crash - AntiTrack failed to patch");
         }
      } catch (RuntimeException var6) {
         long var9 = 6430946724965173640L;
         throw a(var6);
      }

      return this.cacheDir.resolve(var5.toString()).resolve(var2.toString());
   }
}
