package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import org.lwjgl.glfw.GLFW;

public class fq_ extends ek_ {
   private static final long f = 137414793293061L;
   private static final Map i = new HashMap(13);

   public fq_() {
      super("sharealt", "ShareAlt", "Copy a share string for a Microsoft account to clipboard", new String[0]);
   }

   @Override
   public void c(Object[] var1) {
      // pseudo: var1[0];
      LiteralArgumentBuilder var2 = (LiteralArgumentBuilder)var1[1];
      var2.then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fq_.c>", fE.a(new Object[0])}).executes(var1x -> {
         long var2x = f ^ 72789575746553L;
         long var4 = var2x ^ 100140184890634L;
         long var6 = var2x ^ 99536878923224L;
         long var8 = var2x ^ 13283838190448L;
         r5 var10 = fE.a(new Object[]{var1x, "alt"});
         String var11 = var10.a(new Object[]{var8}).toString();
         String var12 = Base64.getEncoder().encodeToString(var11.getBytes(StandardCharsets.UTF_8));
         GLFW.glfwSetClipboardString(l.getWindow().handle(), var12);
         this.d(new Object[]{"Copied a share string for (highlight)%s(default) to clipboard.", new Object[]{var10.a()}, var6});
         this.e(new Object[]{"This string grants full access to the account. Only share it with people you trust.", new Object[0], var4});
         return 1;
      }));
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
