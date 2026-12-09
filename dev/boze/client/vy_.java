package dev.boze.client;

import java.util.List;
import net.minecraft.world.phys.Vec3;

public class vy_ {
   private final vx_ ap;
   private final vx_ aq;
   private final int ar;
   private final int as;
   private final int at;
   private final int au;
   private final Vec3 av;
   private final Vec3 a;
   private final double aw;
   private final double ax;
   private final double ay;
   private final double az;
   private final List b;
   private final Vec3 aA;
   private final Vec3 c;
   private final vD aB;
   private final double aC;
   private final double aD;

   public vy_(
      vx_ var1,
      vx_ var2,
      int var3,
      int var4,
      int var5,
      int var6,
      Vec3 var7,
      Vec3 var8,
      double var9,
      double var11,
      double var13,
      double var15,
      List var17,
      Vec3 var18,
      Vec3 var19,
      vD var20,
      double var21,
      double var23
   ) {
      this.ap = var1;
      this.aq = var2;
      this.ar = var3;
      this.as = var4;
      this.at = var5;
      this.au = var6;
      this.av = var7;
      this.a = var8;
      this.aw = var9;
      this.ax = var11;
      this.ay = var13;
      this.az = var15;
      this.b = var17;
      this.aA = var18;
      this.c = var19;
      this.aB = var20;
      this.aC = var21;
      this.aD = var23;
   }

   public vy_ a(double var1, double var3) {
      return new vy_(
         this.ap,
         this.aq,
         this.ar,
         this.as,
         this.at,
         this.au,
         this.av,
         this.a,
         this.aw,
         this.ax,
         this.ay,
         this.az,
         this.b,
         this.aA,
         this.c,
         this.aB,
         var1,
         var3
      );
   }
}
