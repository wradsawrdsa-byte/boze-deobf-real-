package dev.boze.client;

import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class wE extends HitResult {
   public static final wE a = new wE();

   private wE() {
      super(new Vec3(0.0, 0.0, 0.0));
   }

   @Override
   public Type getType() {
      return Type.MISS;
   }
}
