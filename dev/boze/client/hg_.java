package dev.boze.client;

import dev.boze.api.addon.AddonModule;
import dev.boze.api.utility.input.Bind;
import java.util.Objects;

public class hg_ extends hf_ {
   public final AddonModule h;

   public hg_(iD var1, String var2, double var3, double var5, double var7, double var9, AddonModule var11) {
      this.h = var11;
      Objects.requireNonNull(var1);
      super(var2, var3, var5, var7, var9);
   }

   @Override
   public void c(Object[] var1) {
      tl_ var2 = (tl_)var1[0];
      long var3 = (Long)var1[1];

      AddonModule var10000;
      Bind var10001;
      Bind var10002;
      boolean var10003;
      label17: {
         try {
            var10000 = this.h;
            var10001 = new Bind();
            var10002 = var10001;
            if (!var2.c(new Object[0])) {
               var10003 = true;
               break label17;
            }
         } catch (MatchException var5) {
            throw var5;
         }

         var10003 = false;
      }

      // pseudo: // pseudo: var10002./* $VF: Unable to resugar constructor */<init>(var10003, var2.a(new Object[0]));
      var10000.setBind(var10001);
   }

   @Override
   public tl_ a(Object[] var1) {
      long var2 = (Long)var1[0];

      tl_ var10000;
      tl_ var10001;
      boolean var10002;
      label17: {
         try {
            var10000 = new tl_();
            var10001 = var10000;
            if (!this.h.getBind().isButton()) {
               var10002 = true;
               break label17;
            }
         } catch (MatchException var4) {
            throw var4;
         }

         var10002 = false;
      }

      // pseudo: // pseudo: var10001./* $VF: Unable to resugar constructor */<init>(var10002, this.h.getBind().getBind());
      return var10000;
   }
}
