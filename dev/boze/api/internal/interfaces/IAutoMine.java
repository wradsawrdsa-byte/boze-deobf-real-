package dev.boze.api.internal.interfaces;

import java.util.function.BiPredicate;
import net.minecraft.core.BlockPos;

public interface IAutoMine {
   boolean addTask(BlockPos var1, boolean var2, double var3);

   boolean addActiveTask(BlockPos var1, boolean var2, double var3);

   boolean addToQueue(BlockPos var1, boolean var2, double var3);

   boolean canAddTask();

   int getActiveTaskCount();

   int getQueueSize();

   void setCanBreak(BiPredicate var1);

   void resetCanBreak();
}
