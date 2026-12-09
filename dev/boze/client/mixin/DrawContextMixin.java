package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReceiver;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.boze.client.oc_;
import dev.boze.client.p1;
import dev.boze.client.p2;
import dev.boze.client.qe_;
import dev.boze.client.qt_;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiGraphicsExtractor.class)
public abstract class DrawContextMixin {
   private static final long a = 60323827417078L;
   private static final Map d = new HashMap(13);

   @Inject(
      method = "setTooltipForNextFrame(Lnet/minecraft/client/gui/Font;Ljava/util/List;Ljava/util/Optional;IILnet/minecraft/resources/Identifier;)V",
      at = @At(value = "INVOKE", target = "Ljava/util/Optional;ifPresent(Ljava/util/function/Consumer;)V", shift = Shift.BEFORE)
   )
   private void drawTooltip$getComponent(
      Font var1, List var2, Optional var3, int var4, int var5, @Nullable Identifier var6, CallbackInfo var7, @Local(name = "components") List var8
   ) {
      long var9 = a ^ 139705887834402L;
      if (var3.isPresent() && var3.get() instanceof p1 var11) {
         Object[] var10002 = new Object[0];
         long var10003 = -4930867740985845463L;
         var8.add(var11.a(var10002));
         if (var11 instanceof p2 var13) {
            oc_.z = var13.b;
         }
      }
   }

   @ModifyReceiver(
      method = "setTooltipForNextFrame(Lnet/minecraft/client/gui/Font;Ljava/util/List;Ljava/util/Optional;IILnet/minecraft/resources/Identifier;)V",
      at = @At(value = "INVOKE", target = "Ljava/util/Optional;ifPresent(Ljava/util/function/Consumer;)V")
   )
   private Optional drawTooltip$modifyIsPresent(Optional var1, Consumer var2) {
      return var1.isPresent() && var1.get() instanceof p1 ? Optional.empty() : var1;
   }

   @Inject(method = "itemBar", at = @At("HEAD"), cancellable = true)
   private void drawItemBar$HEAD(ItemStack var1, int var2, int var3, CallbackInfo var4) {
      if (qe_.a) {
         var4.cancel();
      }
   }

   @WrapOperation(
      method = "tooltip",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/inventory/tooltip/TooltipRenderUtil;extractTooltipBackground(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIILnet/minecraft/resources/Identifier;)V"
      )
   )
   private void drawTooltipImmediately$renderBackground(
      GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, @Nullable Identifier var6, Operation var7
   ) {
      long var8 = a ^ 67022210201180L;
      long var10 = var8 ^ 14242945640745L;
      long var12 = var8 ^ 119640873811389L;
      long var14 = var8 ^ 72048073809222L;
      long var16 = var8 ^ 103605409239707L;
      var7.call(var1, var2, var3, var4, var5, var6);
      int var18 = oc_.z;
      oc_.z = -1;
      if (var18 != -1) {
         Object[] var10003 = new Object[]{null, var18};
         var10003[0] = var14;
         int var19 = qt_.b(var10003);
         var10003 = new Object[]{null, var16};
         var10003[0] = var18;
         int var20 = qt_.c(var10003);
         var10003 = new Object[]{null, var10};
         var10003[0] = var18;
         int var21 = qt_.d(var10003);
         Object[] var10006 = new Object[]{null, null, null, null, var12};
         var10006[3] = 180;
         var10006[2] = var21;
         var10006[1] = var20;
         var10006[0] = var19;
         int var22 = qt_.e(var10006);
         var1.fill(var2 - 3, var3 - 3, var2 + var4 + 3, var3 + var5 + 3, var22);
      }
   }
}
