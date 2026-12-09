package dev.boze.client.mixin;

import dev.boze.client.n9;
import net.minecraft.client.particle.TotemParticle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(TotemParticle.class)
public class TotemParticleMixin {
   private static final long a = 100747744227386L;

   @Redirect(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/particle/TotemParticle;setColor(FFF)V", ordinal = 0))
   private void setColorYellow(TotemParticle var1, float var2, float var3, float var4) {
      long var5 = a ^ 118715846894037L;

      label18: {
         try {
            n9 var10000 = n9.x;
            Object[] var8 = new Object[0];
            long var10002 = -7534287444681703699L;
            if (!var10000.m(var8) || !n9.x.ak.a()) {
               break label18;
            }
         } catch (MatchException var7) {
            long var10001 = -7775328445687404241L;
            throw a(var7);
         }

         var2 = n9.x.al.a(new Object[0]) * (1.0F - n9.x.am.a(new Object[0])) + n9.x.ax.nextFloat() * (n9.x.am.a(new Object[0]) * n9.x.al.a(new Object[0]));
         var3 = n9.x.an.a(new Object[0]) * (1.0F - n9.x.ao.a(new Object[0])) + n9.x.ax.nextFloat() * (n9.x.ao.a(new Object[0]) * n9.x.an.a(new Object[0]));
         var4 = n9.x.ap.a(new Object[0]) * (1.0F - n9.x.aq.a(new Object[0])) + n9.x.ax.nextFloat() * (n9.x.aq.a(new Object[0]) * n9.x.ap.a(new Object[0]));
      }

      var1.setColor(var2, var3, var4);
   }

   @Redirect(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/particle/TotemParticle;setColor(FFF)V", ordinal = 1))
   private void setColorGreen(TotemParticle var1, float var2, float var3, float var4) {
      long var5 = a ^ 3377396439281L;

      label18: {
         try {
            n9 var10000 = n9.x;
            Object[] var8 = new Object[0];
            long var10002 = 7950187695155595209L;
            if (!var10000.m(var8) || !n9.x.ak.a()) {
               break label18;
            }
         } catch (MatchException var7) {
            long var10001 = 7871187223975956491L;
            throw a(var7);
         }

         var2 = n9.x.ar.a(new Object[0]) * (1.0F - n9.x.as.a(new Object[0])) + n9.x.ax.nextFloat() * (n9.x.as.a(new Object[0]) * n9.x.ar.a(new Object[0]));
         var3 = n9.x.at.a(new Object[0]) * (1.0F - n9.x.au.a(new Object[0])) + n9.x.ax.nextFloat() * (n9.x.au.a(new Object[0]) * n9.x.at.a(new Object[0]));
         var4 = n9.x.av.a(new Object[0]) * (1.0F - n9.x.aw.a(new Object[0])) + n9.x.ax.nextFloat() * (n9.x.aw.a(new Object[0]) * n9.x.av.a(new Object[0]));
      }

      var1.setColor(var2, var3, var4);
   }
}
