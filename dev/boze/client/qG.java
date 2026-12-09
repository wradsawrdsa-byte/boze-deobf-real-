package dev.boze.client;

import com.mojang.blaze3d.pipeline.RenderPipeline;

public class qG extends qF {
   private static final long j = 98751835105192L;

   public qG(RenderPipeline var1, long var2) {
      var2 = j ^ var2;
      long var4 = var2 ^ 130661874175626L;
      super(var4, var1);
   }

   @Override
   public boolean a(Object[] var1) {
      // pseudo: var1[0];
      return qM.p;
   }
}
