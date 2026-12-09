package dev.boze.client;

import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.model.object.banner.BannerFlagModel;
import net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import org.jetbrains.annotations.Nullable;

public class vT implements PictureInPictureRenderState {
   private final BannerFlagModel bw;
   private final DyeColor bx;
   private final BannerPatternLayers by;
   private final int x0;
   private final int y0;
   private final int x1;
   private final int y1;
   @Nullable
   private final ScreenRectangle scissorArea;
   @Nullable
   private final ScreenRectangle bounds;
   private final float scale;

   public vT(BannerFlagModel var1, DyeColor var2, BannerPatternLayers var3, int var4, int var5, int var6, int var7, @Nullable ScreenRectangle var8, float var9) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, PictureInPictureRenderState.getBounds(var4, var5, var6, var7, var8), var9);
   }

   public vT(
      BannerFlagModel flag,
      DyeColor baseColor,
      BannerPatternLayers resultBannerPatterns,
      int x0,
      int y0,
      int x1,
      int y1,
      @Nullable ScreenRectangle scissorArea,
      @Nullable ScreenRectangle bounds,
      float scale
   ) {
      this.bw = flag;
      this.bx = baseColor;
      this.by = resultBannerPatterns;
      this.x0 = x0x;
      this.y0 = y0x;
      this.x1 = x1x;
      this.y1 = y1x;
      this.scissorArea = scissorAreax;
      this.bounds = boundsx;
      this.scale = scalex;
   }
}
