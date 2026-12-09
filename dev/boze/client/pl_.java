package dev.boze.client;

import net.minecraft.network.protocol.game.ClientboundMoveVehiclePacket;

public abstract class pl_ implements MinecraftAccess {
   public final ny_ a;

   public pl_(ny_ var1) {
      this.a = var1;
   }

   public abstract void a(Object[] var1);

   public abstract void b(Object[] var1);

   public abstract void c(Object[] var1);

   public abstract void d(Object[] var1);

   public void e(Object[] var1) {
      gg_ var4 = (gg_)var1[0];
      // pseudo: var1[1];
   }

   public void f(Object[] var1) {
      // pseudo: var1[0];
      gr_ var4 = (gr_)var1[1];
   }

   public boolean a(Object[] var1) {
      // pseudo: var1[0];
      return false;
   }

   public boolean b(Object[] var1) {
      return false;
   }

   public boolean c(Object[] var1) {
      ClientboundMoveVehiclePacket var4 = (ClientboundMoveVehiclePacket)var1[0];
      // pseudo: var1[1];
      return false;
   }

   public void g(Object[] var1) {
      gT var2 = (gT)var1[0];
   }
}
