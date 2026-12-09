package dev.boze.client;

import net.minecraft.world.inventory.ContainerInput;

public class tt_ implements MinecraftAccess {
   public static final tu_ a = new tu_();

   public static tu_ a(Object[] var0) {
      a.a = ContainerInput.PICKUP;
      a.b = true;
      return a;
   }

   public static tu_ b(Object[] var0) {
      a.a = ContainerInput.SWAP;
      a.b = true;
      return a;
   }

   public static tu_ c(Object[] var0) {
      a.a = ContainerInput.PICKUP;
      return a;
   }

   public static tu_ d(Object[] var0) {
      a.a = ContainerInput.QUICK_MOVE;
      return a;
   }

   public static tu_ e(Object[] var0) {
      a.a = ContainerInput.THROW;
      a.e = 1;
      return a;
   }
}
