package dev.boze.client;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class tf_ {
   private final Vec3 a;
   private final float b;
   private final float c;
   private final float d;

   public tf_(Player var1) {
      this.a = var1.position();
      this.b = var1.getYRot();
      this.c = var1.getXRot();
      this.d = var1.getYHeadRot();
   }

   public tf_(Vec3 var1, float var2, float var3, float var4) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var4;
   }

   public Vec3 a(Object[] var1) {
      return this.a;
   }

   public float a(Object[] var1) {
      return this.b;
   }

   public float b(Object[] var1) {
      return this.c;
   }

   public float c(Object[] var1) {
      return this.d;
   }
}
