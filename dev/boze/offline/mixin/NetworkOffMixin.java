package dev.boze.offline.mixin;

import dev.boze.client.sQ;
import net.minecraft.nbt.CompoundTag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(sQ.class)
public class NetworkOffMixin {
   @Inject(method = "e()V", at = @At("HEAD"), cancellable = true)
   private static void boze$offDiscordLinked(CallbackInfo var0) {
      var0.cancel();
   }

   @Inject(method = "f([Ljava/lang/Object;)V", at = @At("HEAD"), cancellable = true)
   private static void boze$offUploadHelper(Object[] var0, CallbackInfo var1) {
      var1.cancel();
   }

   @Inject(method = "a([Ljava/lang/Object;)Ljava/lang/String;", at = @At("HEAD"), cancellable = true)
   private static void boze$offUpload(Object[] var0, CallbackInfoReturnable<String> var1) {
      var1.setReturnValue(null);
   }

   @Inject(method = "b([Ljava/lang/Object;)Lnet/minecraft/nbt/CompoundTag;", at = @At("HEAD"), cancellable = true)
   private static void boze$offDownload(Object[] var0, CallbackInfoReturnable<CompoundTag> var1) {
      var1.setReturnValue(null);
   }

   @Inject(method = "a([Ljava/lang/Object;)[Ljava/lang/String;", at = @At("HEAD"), cancellable = true)
   private static void boze$offList(Object[] var0, CallbackInfoReturnable<String[]> var1) {
      var1.setReturnValue(new String[0]);
   }
}
