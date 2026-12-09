package dev.boze.client.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.Boze;
import dev.boze.client.c__;
import dev.boze.client.gm_;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ScreenEffectRenderer.class)
public class InGameOverlayRendererMixin {
   @Inject(method = "submitFire", at = @At("HEAD"), cancellable = true)
   private static void renderFireOverlay$HEAD(PoseStack var0, SubmitNodeCollector var1, TextureAtlasSprite var2, CallbackInfo var3) {
      gm_ var4 = Boze.d.post(gm_.a(new Object[]{c__.Fire}));
      if (var4.a(new Object[0])) {
         var3.cancel();
      }
   }

   @Inject(method = "submitWater", at = @At("HEAD"), cancellable = true)
   private static void renderUnderwaterOverlay$HEAD(Minecraft var0, PoseStack var1, SubmitNodeCollector var2, CallbackInfo var3) {
      gm_ var4 = Boze.d.post(gm_.a(new Object[]{c__.Liquid}));
      if (var4.a(new Object[0])) {
         var3.cancel();
      }
   }

   @Inject(method = "submitBlockSprite", at = @At("HEAD"), cancellable = true)
   private static void renderInWallOverlay$HEAD(TextureAtlasSprite var0, PoseStack var1, SubmitNodeCollector var2, int var3, CallbackInfo var4) {
      gm_ var5 = Boze.d.post(gm_.a(new Object[]{c__.Wall}));
      if (var5.a(new Object[0])) {
         var4.cancel();
      }
   }
}
