package dev.boze.client;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;

public abstract class pq_ implements MinecraftAccess {
   public final nz_ a;
   private static final long Y = 36397065222478L;

   public pq_(nz_ var1) {
      this.a = var1;
   }

   public void a(Object[] var1) {
      // pseudo: var1[0];
   }

   public void b(Object[] var1) {
      // pseudo: var1[0];
   }

   public boolean a(Object[] var1) {
      gc_ var4 = (gc_)var1[0];
      // pseudo: var1[1];
      return false;
   }

   public void c(Object[] var1) {
      // pseudo: var1[0];
      gr_ var4 = (gr_)var1[1];
   }

   public void d(Object[] var1) {
      // pseudo: var1[0];
      PrePlayerTickEvent var4 = (PrePlayerTickEvent)var1[1];
   }

   public void e(Object[] var1) {
      PostPlayerTickEvent var2 = (PostPlayerTickEvent)var1[0];
   }

   public boolean b(Object[] var1) {
      gf_ var4 = (gf_)var1[0];
      // pseudo: var1[1];
      return false;
   }

   public void f(Object[] var1) {
      // pseudo: var1[0];
      gf_ var2 = (gf_)var1[1];
   }

   public void g(Object[] var1) {
      // pseudo: var1[0];
      fW var2 = (fW)var1[1];
   }

   public boolean c(Object[] var1) {
      return false;
   }

   public void h(Object[] var1) {
      // pseudo: var1[0];
   }

   public void i(Object[] var1) {
      fV var2 = (fV)var1[0];
      // pseudo: var1[1];
   }

   public void j(Object[] var1) {
      // pseudo: var1[0];
      RotationEvent var4 = (RotationEvent)var1[1];
   }

   public boolean d(Object[] var1) {
      // pseudo: var1[0];
      return false;
   }

   public void k(Object[] var1) {
      // pseudo: var1[0];
      TravelEvent var2 = (TravelEvent)var1[1];
   }

   public void l(Object[] var1) {
      gF var2 = (gF)var1[0];
      // pseudo: var1[1];
   }

   public void m(Object[] var1) {
      f0 var2 = (f0)var1[0];
      // pseudo: var1[1];
   }

   public void n(Object[] var1) {
      hb_ var2 = (hb_)var1[0];
      // pseudo: var1[1];
   }

   public void o(Object[] var1) {
      gE var4 = (gE)var1[0];
      // pseudo: var1[1];
   }

   public void p(Object[] var1) {
      gH var2 = (gH)var1[0];
      // pseudo: var1[1];
   }

   public boolean e(Object[] var1) {
      long var3 = (Long)var1[0];
      AABB var2 = (AABB)var1[1];
      var3 = Y ^ var3;

      try {
         if (l.level == null) {
            return false;
         }
      } catch (MatchException var5) {
         throw var5;
      }

      return BlockPos.betweenClosedStream(var2).anyMatch(var0 -> l.level.getBlockState(var0).is(Blocks.COBWEB));
   }

   static {
      long var0 = Y ^ 7887497838581L;
      long var10000 = 159737260098662225L;
      if (b() == 0) {
         long var10001 = 269786099956216663L;
         b(41);
      }
   }
}
