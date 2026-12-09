package dev.boze.client;

import dev.boze.api.internal.interfaces.IAutoCrystal;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;

public class ju_ implements IAutoCrystal {
   private static final long a = 40547949417591L;

   @Override
   public BlockPos getPos() {
      long var1 = a ^ 74734605721445L;
      long var3 = var1 ^ 17605101506539L;
      oA var10000 = lK.x.ah;
      Object[] var10003 = new Object[]{var3};
      long var10002 = 5715954990152864839L;
      return var10000.a(var10003);
   }

   @Override
   public LivingEntity getTarget() {
      long var1 = a ^ 95501117280368L;
      return StringDecryptor.a("ý", lK.x.ah, new Object[0], -4515226405167429257L, var1);
   }

   @Override
   public double getDamage() {
      long var1 = a ^ 19958391460928L;
      oA var10000 = lK.x.ah;
      Object[] var10001 = new Object[0];
      long var10002 = 4961497326902098456L;
      return var10000.a(var10001);
   }

   @Override
   public float getCPS() {
      long var1 = a ^ 139105352491549L;
      long var3 = var1 ^ 107472909333583L;
      oA var10000 = lK.x.ah;
      Object[] var10003 = new Object[]{var3};
      long var10002 = 3603939825639015375L;
      return var10000.a(var10003);
   }

   @Override
   public float getMainCycleMs() {
      long var1 = a ^ 99940175485086L;
      long var3 = var1 ^ 128600107193401L;
      long var5 = var1 ^ 138579949044070L;
      oA var10000 = lK.x.ah;
      Object[] var10003 = new Object[]{var3};
      long var10002 = -8568461435652376598L;
      float var7 = var10000.b(var10003);
      oA var10001 = lK.x.ah;
      Object[] var10004 = new Object[]{var5};
      long var8 = -8617956865738216565L;
      return var7 + var10001.c(var10004);
   }

   @Override
   public float getAttackCycleMs() {
      long var1 = a ^ 2107821554769L;
      Object[] var10000 = new Object[0];
      long var10001 = 7868750967033067605L;
      return (float)Boze.a(var10000).c.a;
   }
}
