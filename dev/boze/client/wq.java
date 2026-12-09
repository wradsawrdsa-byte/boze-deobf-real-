package dev.boze.client;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;

public class wq extends ClientPacketListener implements MinecraftAccess {
   private wq() {
      super(null, null, null);
   }

   @Override
   public void send(Packet var1) {
   }

   @Override
   public boolean hasClientLoaded() {
      return true;
   }

   @Override
   public GameProfile getLocalGameProfile() {
      return l.getGameProfile();
   }

   @Override
   public FeatureFlagSet enabledFeatures() {
      return FeatureFlags.DEFAULT_FLAGS;
   }

   public static wq a(Object[] var0) {
      // pseudo: var0[0];

      try {
         return (wq)um_.a(new Object[0]).allocateInstance(wq.class);
      } catch (Exception var4) {
         throw new RuntimeException("Error creating dummy class", var4);
      }
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
