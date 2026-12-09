package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.boze.client.ld_;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.multiplayer.ServerSelectionList.OnlineServerEntry;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(OnlineServerEntry.class)
public abstract class MultiplayerServerListWidgetServerEntryMixin {
   private static final long a = 92750168512301L;
   private static final long b;
   private static final long c;

   @Shadow
   public abstract ServerData getServerData();

   @WrapOperation(
      method = "extractContent",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;text(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;III)V"
      )
   )
   private void onRenderPlayerCount(GuiGraphicsExtractor var1, Font var2, Component var3, int var4, int var5, int var6, Operation var7) {
      long var8 = a ^ 79243546623667L;
      ld_ var10000 = ld_.x;
      Object[] var10001 = new Object[0];
      long var10002 = -5836109399679662436L;
      if (var10000.m(var10001)) {
         String var10 = this.getServerData().ip;
         if (var10 != null) {
            long var11 = ld_.x.y.getOrDefault(var10, 0L);
            String var13 = String.format("%dh", var11 / c);
            var1.text(var2, var13, var4 - var2.width(var13) - 3, var5, var6);
         }
      }

      var10001 = new Object[(int)b];
      var10001[0] = var1;
      var10001[1] = var2;
      var10001[2] = var3;
      var10001[3] = var4;
      var10001[4] = var5;
      var10001[5] = var6;
      var7.call(var10001);
   }

   static {
      long var5 = a ^ 22722880283932L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var9 = -8160774718902081250L;
      int var11 = (int)var7.doFinal(new byte[]{(byte)(var9 >>> 56), (byte)(var9 >>> 48), (byte)(var9 >>> 40), (byte)(var9 >>> 32), (byte)(var9 >>> 24), (byte)(var9 >>> 16), (byte)(var9 >>> 8), (byte)var9});
      long var14 = (((Object[])var11)[0] & 255L) << 56 | (((Object[])var11)[1] & 255L) << 48 | (((Object[])var11)[2] & 255L) << 40 | (((Object[])var11)[3] & 255L) << 32 | (((Object[])var11)[4] & 255L) << 24 | (((Object[])var11)[5] & 255L) << 16 | (((Object[])var11)[6] & 255L) << 8 | ((Object[])var11)[7] & 255L;
      int var10001 = -1;
      b = var14;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -8522512670380235508L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var16 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      var10001 = -1;
      c = var16;
   }
}
