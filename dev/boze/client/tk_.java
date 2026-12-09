package dev.boze.client;

import dev.boze.client.mixin.KeyBindingAccessor;
import net.minecraft.client.KeyMapping;

public class tk_ {
   public static int a(Object[] var0) {
      KeyMapping var1 = (KeyMapping)var0[0];
      return ((KeyBindingAccessor)var1).getKey().getValue();
   }
}
