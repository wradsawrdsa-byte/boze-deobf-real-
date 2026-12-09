package dev.boze.client;

import java.util.Objects;
import java.util.UUID;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class pK {
   public final Vec3 a;
   public final double b;
   public final double c;
   public final UUID d;
   public final String e;
   public final float f;
   public wx g;
   private static final long h = 30015107334372L;

   public pK(int var1, int var2, nP var3, byte var4, Player var5) {
      long var6 = ((long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var4 << 56 >>> 56) ^ h;
      long var8 = var6 ^ 103989573703756L;
      Objects.requireNonNull(var3);
      super();
      this.a = var5.position();
      this.b = var5.getBbWidth();
      this.c = var5.getBbHeight();
      this.d = var5.getUUID();
      this.e = var5.getScoreboardName();
      this.f = var5.getHealth() + var5.getAbsorptionAmount();
      this.g = new wx(var3, var8, var5);
   }
}
