package dev.boze.api.internal.interfaces;

import dev.boze.api.utility.interaction.SwapType;
import java.util.function.Predicate;

public interface IInventory {
   int find(Predicate var1);

   int findInHotbar(Predicate var1);

   boolean swapToSlot(int var1, SwapType var2);

   void swapBack();
}
