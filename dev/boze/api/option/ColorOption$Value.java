package dev.boze.api.option;

import dev.boze.api.render.ClientColor;

public class ColorOption$Value {
   public final String name;
   public final ClientColor color;
   public float fillOpacity;
   public float outlineOpacity;
   public final boolean singleOpacity;
   private static final long a = 55213962779705L;

   public ColorOption$Value(String var1, ClientColor var2, float var3) {
      this(var1, var2, var3, var3, true);
   }

   public ColorOption$Value(String var1, ClientColor var2, float var3, float var4) {
      this(var1, var2, var3, var4, false);
   }

   public ColorOption$Value(String var1, ClientColor var2, float var3, float var4, boolean var5) {
      this.name = var1;
      this.color = var2;
      this.fillOpacity = var3;
      this.outlineOpacity = var4;
      this.singleOpacity = var5;
   }

   public ColorOption$Value copy() {
      long var1 = a ^ 23351335423621L;

      ColorOption$Value var4;
      ColorOption$Value var10000;
      String var10002;
      ClientColor var10003;
      label17: {
         try {
            var10000 = new ColorOption$Value();
            var4 = var10000;
            var10002 = this.name;
            if (this.color != null) {
               var10003 = this.color.copy();
               break label17;
            }
         } catch (MatchException var3) {
            long var10001 = -2987727065441354253L;
            throw a(var3);
         }

         var10003 = null;
      }

      // pseudo: // pseudo: var4./* $VF: Unable to resugar constructor */<init>(var10002, var10003, this.fillOpacity, this.outlineOpacity, this.singleOpacity);
      return var10000;
   }
}
