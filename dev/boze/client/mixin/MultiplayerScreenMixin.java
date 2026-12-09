package dev.boze.client.mixin;

import dev.boze.client.h__;
import dev.boze.client.lc_;
import dev.boze.client.wo;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.loader.impl.FabricLoaderImpl;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Button.Builder;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(JoinMultiplayerScreen.class)
public abstract class MultiplayerScreenMixin extends ScreenMixin {
   @Unique
   private Button accountsButton;
   private static final long a = 10122209602707L;
   private static final Map h = new HashMap(13);

   @Inject(method = "init", at = @At("TAIL"))
   public void onInit(CallbackInfo var1) {
      long var2 = a ^ 111074227352380L;
      if (lc_.x.E.a()) {
         boolean var4 = FabricLoaderImpl.INSTANCE.isModLoaded("viafabricplus");

         Builder var6;
         MultiplayerScreenMixin var10000;
         int var10002;
         int var10003;
         label19: {
            try {
               var10000 = this;
               long var10004 = 6575570457516247596L;
               var6 = new Builder(Component.literal("Accounts"), var1x -> {
                  wo.j.a = h__.AltManager;
                  if (wo.j.k) {
                     wo.j.k = false;
                  }

                  this.minecraft.gui.setScreen(wo.j);
               });
               var10002 = this.width;
               if (var4) {
                  var10003 = 212;
                  break label19;
               }
            } catch (MatchException var5) {
               long var10001 = 6352719932836305409L;
               throw a(var5);
            }

            var10003 = 106;
         }

         var10000.accountsButton = var6.pos(var10002 - var10003, 6).size(100, 20).build();
         this.addRenderableWidget(this.accountsButton);
      }
   }

   @Inject(method = "repositionElements", at = @At("TAIL"))
   private void refreshWidgetPositions$TAIL(CallbackInfo var1) {
      long var2 = a ^ 8166102750747L;

      try {
         if (this.accountsButton == null) {
            return;
         }
      } catch (MatchException var6) {
         long var10001 = 9011148111027535654L;
         throw a(var6);
      }

      boolean var4 = FabricLoaderImpl.INSTANCE.isModLoaded("viafabricplus");

      int var8;
      Button var10000;
      int var10002;
      label22: {
         try {
            var10000 = this.accountsButton;
            var8 = this.width;
            if (var4) {
               var10002 = 212;
               break label22;
            }
         } catch (MatchException var5) {
            long var7 = 9011148111027535654L;
            throw a(var5);
         }

         var10002 = 106;
      }

      var10000.setPosition(var8 - var10002, 6);
   }
}
