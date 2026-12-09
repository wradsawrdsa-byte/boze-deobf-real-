package dev.boze.client;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.world.item.ItemStack;

public class p2 implements ClientTooltipComponent, p1, MinecraftAccess {
   private final ItemStack[] a;
   public int b = -1;
   private static final long d = 58778201944137L;
   private static final Map g = new HashMap(13);

   public p2(ItemStack[] var1) {
      this.a = var1;
   }

   @Override
   public ClientTooltipComponent a(Object[] var1) {
      return this;
   }

   @Override
   public int getHeight(Font var1) {
      return (int)(54.0 * oc_.x.H.a(new Object[0])) + 7;
   }

   @Override
   public int getWidth(Font var1) {
      return (int)(162.0 * oc_.x.H.a(new Object[0])) + 7;
   }

   @Override
   public void extractImage(Font var1, int var2, int var3, int var4, int var5, GuiGraphicsExtractor var6) {
      long var7 = d ^ 74521120586286L;
      int var10 = 0;
      long var10000 = 5753448638937350053L;
      Module[] var18 = b();
      int var11 = 0;
      PoseStack var12 = new PoseStack();
      ItemStack[] var13 = this.a;
      Module[] var9 = var18;
      int var14 = var13.length;
      int var15 = 0;

      while (var15 < var14) {
         ItemStack var16 = var13[var15];

         label28: {
            label27: {
               try {
                  var12.pushPose();
                  var12.scale(oc_.x.H.a(new Object[0]).floatValue(), oc_.x.H.a(new Object[0]).floatValue(), 1.0F);
                  var6.item(
                     var16,
                     (int)((var2 + 4) / oc_.x.H.a(new Object[0]).floatValue() + var11 * 18),
                     (int)((var3 + 3.5) / oc_.x.H.a(new Object[0]).floatValue() + var10 * 18)
                  );
                  var6.itemDecorations(
                     l.font,
                     var16,
                     (int)((var2 + 4) / oc_.x.H.a(new Object[0]).floatValue() + var11 * 18),
                     (int)((var3 + 3.5) / oc_.x.H.a(new Object[0]).floatValue() + var10 * 18),
                     null
                  );
                  var12.popPose();
                  var11++;
                  if (var9 != null) {
                     break label28;
                  }

                  if (var11 < 9) {
                     break label27;
                  }
               } catch (MatchException var17) {
                  long var10001 = 5536606508829231568L;
                  throw a(var17);
               }

               var10++;
               var11 = 0;
            }

            var15++;
         }

         if (var9 != null) {
            break;
         }
      }
   }

   static {
      long var11 = d ^ 133992338411928L;
      long var10001 = 2694506214226933615L;
      b(null);
   }
}
