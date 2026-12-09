package dev.boze.client;

import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;

public class gi_ extends Event {
   private static final gi_ c = new gi_();
   public BlockEntityRenderState d;

   public static gi_ a(Object[] var0) {
      BlockEntityRenderState var1 = (BlockEntityRenderState)var0[0];
      c.d = var1;
      c.b(new Object[]{false});
      return c;
   }
}
