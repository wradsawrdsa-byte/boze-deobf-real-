package dev.boze.client.mixin;

import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.boze.client.n9;
import dev.boze.client.qt_;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.renderer.entity.LightningBoltRenderer;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LightningBoltRenderer.class)
public class LightningEntityRendererMixin {
   private static final long a = 8287178728320L;
   private static final Map d = new HashMap(13);

   @Inject(method = "quad", at = @At("HEAD"), cancellable = true)
   private static void onDrawBranch(
      Matrix4fc var0,
      VertexConsumer var1,
      float var2,
      float var3,
      int var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      boolean var12,
      boolean var13,
      boolean var14,
      boolean var15,
      CallbackInfo var16
   ) {
      long var17 = a ^ 105841081060638L;
      long var19 = var17 ^ 97934000100021L;

      try {
         n9 var10000 = n9.x;
         Object[] var35 = new Object[0];
         long var10002 = 2882729202727911836L;
         if (!var10000.m(var35) || !n9.x.W.a()) {
            return;
         }
      } catch (MatchException var30) {
         long var10001 = 2940188800056333055L;
         throw a(var30);
      }

      qt_ var21 = n9.x.X.a(new Object[0]).b.a(new Object[]{var19});

      VertexConsumer var31;
      Matrix4fc var37;
      float var48;
      float var10003;
      label108: {
         try {
            var31 = var1;
            var37 = var0;
            var48 = var2;
            if (var12) {
               var10003 = var11;
               break label108;
            }
         } catch (MatchException var29) {
            long var36 = 2940188800056333055L;
            throw a(var29);
         }

         var10003 = -var11;
      }

      float var10004;
      float var10005;
      label101: {
         try {
            var48 += var10003;
            var10003 = var4 * 16;
            var10004 = var3;
            if (var13) {
               var10005 = var11;
               break label101;
            }
         } catch (MatchException var28) {
            long var38 = 2940188800056333055L;
            throw a(var28);
         }

         var10005 = -var11;
      }

      label94: {
         try {
            var31.addVertex(var37, var48, var10003, var10004 + var10005)
               .setColor(var21.d / 255.0F, var21.e / 255.0F, var21.f / 255.0F, n9.x.X.a(new Object[0]).c / 255.0F);
            var31 = var1;
            var37 = var0;
            var48 = var5;
            if (var12) {
               var10003 = var10;
               break label94;
            }
         } catch (MatchException var27) {
            long var39 = 2940188800056333055L;
            throw a(var27);
         }

         var10003 = -var10;
      }

      label87: {
         try {
            var48 += var10003;
            var10003 = (var4 + 1) * 16;
            var10004 = var6;
            if (var13) {
               var10005 = var10;
               break label87;
            }
         } catch (MatchException var26) {
            long var41 = 2940188800056333055L;
            throw a(var26);
         }

         var10005 = -var10;
      }

      label80: {
         try {
            var31.addVertex(var37, var48, var10003, var10004 + var10005)
               .setColor(var21.d / 255.0F, var21.e / 255.0F, var21.f / 255.0F, n9.x.X.a(new Object[0]).c / 255.0F);
            var31 = var1;
            var37 = var0;
            var48 = var5;
            if (var14) {
               var10003 = var10;
               break label80;
            }
         } catch (MatchException var25) {
            long var42 = 2940188800056333055L;
            throw a(var25);
         }

         var10003 = -var10;
      }

      label73: {
         try {
            var48 += var10003;
            var10003 = (var4 + 1) * 16;
            var10004 = var6;
            if (var15) {
               var10005 = var10;
               break label73;
            }
         } catch (MatchException var24) {
            long var44 = 2940188800056333055L;
            throw a(var24);
         }

         var10005 = -var10;
      }

      label66: {
         try {
            var31.addVertex(var37, var48, var10003, var10004 + var10005)
               .setColor(var21.d / 255.0F, var21.e / 255.0F, var21.f / 255.0F, n9.x.X.a(new Object[0]).c / 255.0F);
            var31 = var1;
            var37 = var0;
            var48 = var2;
            if (var14) {
               var10003 = var11;
               break label66;
            }
         } catch (MatchException var23) {
            long var45 = 2940188800056333055L;
            throw a(var23);
         }

         var10003 = -var11;
      }

      label59: {
         try {
            var48 += var10003;
            var10003 = var4 * 16;
            var10004 = var3;
            if (var15) {
               var10005 = var11;
               break label59;
            }
         } catch (MatchException var22) {
            long var47 = 2940188800056333055L;
            throw a(var22);
         }

         var10005 = -var11;
      }

      var31.addVertex(var37, var48, var10003, var10004 + var10005)
         .setColor(var21.d / 255.0F, var21.e / 255.0F, var21.f / 255.0F, n9.x.X.a(new Object[0]).c / 255.0F);
      var16.cancel();
   }
}
