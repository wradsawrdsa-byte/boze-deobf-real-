package dev.boze.client;

import com.mojang.blaze3d.ProjectionType;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.renderer.Projection;
import net.minecraft.client.renderer.ProjectionMatrixBuffer;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class qh_ implements MinecraftAccess {
   public static boolean a = false;
   private static final ProjectionMatrixBuffer b;
   private static final Projection c = new Projection();
   public static final Matrix4f d = new Matrix4f();
   public static Vec3 e;
   private static final long f = 101527191609295L;

   public static void a(Object[] var0) {
      float var1 = l.getWindow().getWidth() / l.getWindow().getGuiScale();
      float var2 = l.getWindow().getHeight() / l.getWindow().getGuiScale();
      c.setupOrtho(-10.0F, 100.0F, var1, var2, true);
      RenderSystem.setProjectionMatrix(b.getBuffer(c), ProjectionType.PERSPECTIVE);
      d.set(c.getMatrix(new Matrix4f()));
   }

   public static void b(Object[] var0) {
      long var2 = (Long)var0[0];
      Matrix4f var4 = (Matrix4f)var0[1];
      Matrix4f var1 = (Matrix4f)var0[2];
      var2 = f ^ var2;
      d.set(var4);
      Matrix4f var5 = new Matrix4f(var4).invert();
      Matrix4f var6 = new Matrix4f(var1).invert();

      float var10000;
      label17: {
         try {
            if (RenderSystem.getDevice().getDeviceInfo().isZZeroToOne()) {
               var10000 = 0.5F;
               break label17;
            }
         } catch (MatchException var10) {
            throw var10;
         }

         var10000 = 0.0F;
      }

      float var7 = var10000;
      Vector4f var8 = new Vector4f(0.0F, 0.0F, var7, 1.0F).mul(var5).mul(var6);
      var8.div(var8.w);
      Vec3 var9 = l.gameRenderer.mainCamera().position();
      e = new Vec3(var9.x + var8.x, var9.y + var8.y, var9.z + var8.z);
   }

   static {
      String var0 = "Boze Projection Matrix";
      b = new ProjectionMatrixBuffer(var0);
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
