package dev.boze.client;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.stream.Stream;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class ss_ {
   public static BlockHitResult a(Object[] var0) {
      ArrayList var1 = (ArrayList)var0[0];
      Vec3 var2 = s8.a(new Object[0]);
      Stream var10000 = var1.stream();
      Vec3 var3 = var2;
      return var10000.min(Comparator.comparingDouble(var1x -> var1x.getLocation().distanceTo(var3))).orElse(null);
   }
}
