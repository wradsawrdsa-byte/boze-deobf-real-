package dev.boze.client.mixin;

import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LocalPlayer.class)
public interface ClientPlayerEntityAccessor {
   @Accessor("autoJumpEnabled")
   void setAutoJumpEnabled(boolean var1);

   @Accessor("lastHorizontalCollision")
   boolean getLastHorizontalCollision();

   @Accessor("lastOnGround")
   void setLastOnGround(boolean var1);

   @Accessor("lastOnGround")
   boolean getLastOnGround();

   @Accessor("xLast")
   void setLastXClient(double var1);

   @Accessor("xLast")
   double getLastXClient();

   @Accessor("yLast")
   void setLastYClient(double var1);

   @Accessor("yLast")
   double getLastYClient();

   @Accessor("zLast")
   void setLastZClient(double var1);

   @Accessor("zLast")
   double getLastZClient();

   @Accessor("yRotLast")
   void setLastYawClient(float var1);

   @Accessor("yRotLast")
   float getLastYawClient();

   @Accessor("xRotLast")
   void setLastPitchClient(float var1);

   @Accessor("xRotLast")
   float getLastPitchClient();

   @Accessor("positionReminder")
   void setTicksSinceLastPositionPacketSent(int var1);

   @Accessor("positionReminder")
   int getTicksSinceLastPositionPacketSent();

   @Accessor("wasSprinting")
   boolean getLastSprinting();

   @Accessor("wasSprinting")
   void setLastSprinting(boolean var1);
}
