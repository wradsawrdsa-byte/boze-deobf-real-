package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.HashMap;
import java.util.Map;
import org.lwjgl.glfw.GLFW;

public class eB extends ek_ {
   private static final long f = 36026831353957L;
   private static final Map i = new HashMap(13);

   public eB() {
      super("copy", "Copy", "Copy player position and rotation (to clipboard)", new String[0]);
   }

   @Override
   public void c(Object[] var1) {
      // pseudo: var1[0];
      LiteralArgumentBuilder var4 = (LiteralArgumentBuilder)var1[1];
      var4.then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eB.c>"}).executes(var1x -> {
         long var2 = f ^ 64601576889204L;
         long var4x = var2 ^ 138864262324277L;
         String var6 = Math.round(l.player.getX()) + " " + Math.round(l.player.getY()) + " " + Math.round(l.player.getZ());
         GLFW.glfwSetClipboardString(l.getWindow().handle(), var6);
         this.d(new Object[]{"Copied position: " + var6, new Object[0], var4x});
         return 1;
      }));
      var4.then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eB.c>"}).executes(var1x -> {
         long var2 = f ^ 103875196100203L;
         long var4x = var2 ^ 29634018665770L;
         String var6 = Math.round(l.player.getYRot()) + " " + Math.round(l.player.getXRot());
         GLFW.glfwSetClipboardString(l.getWindow().handle(), var6);
         this.d(new Object[]{"Copied rotation: " + var6, new Object[0], var4x});
         return 1;
      }));
      var4.then(
         a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eB.c>"})
            .executes(
               var1x -> {
                  long var2 = f ^ 92961047251586L;
                  long var4x = var2 ^ 17621432857027L;
                  String var6 = Math.round(l.player.getX())
                     + " "
                     + Math.round(l.player.getY())
                     + " "
                     + Math.round(l.player.getZ())
                     + " "
                     + Math.round(l.player.getYRot())
                     + " "
                     + Math.round(l.player.getXRot());
                  GLFW.glfwSetClipboardString(l.getWindow().handle(), var6);
                  this.d(new Object[]{"Copied position and rotation: " + var6, new Object[0], var4x});
                  return 1;
               }
            )
      );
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
