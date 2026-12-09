package dev.boze.client;

import net.minecraft.world.phys.Vec3;

public interface o1 {
   Module a(Object[] var1);

   ha_ a(Object[] var1);

   bz_ a(Object[] var1);

   default Vec3 b(Object[] var1) {
      return null;
   }

   double a(Object[] var1);

   double b(Object[] var1);

   default boolean g(Object[] var1) {
      return false;
   }

   default boolean h(Object[] var1) {
      return false;
   }

   default int a(Object[] var1) {
      return 0;
   }

   default int b(Object[] var1) {
      return 1;
   }

   default boolean i(Object[] var1) {
      return false;
   }

   default void d(Object[] var1) {
      // pseudo: var1[0];
   }

   default void e(Object[] var1) {
      // pseudo: var1[0];
   }

   default void f(Object[] var1) {
      gH var2 = (gH)var1[0];
      // pseudo: var1[1];
   }

   default boolean j(Object[] var1) {
      // pseudo: var1[0];
      return false;
   }

   default boolean k(Object[] var1) {
      // pseudo: var1[0];
      return false;
   }

   void g(Object[] var1);
}
