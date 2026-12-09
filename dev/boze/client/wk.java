package dev.boze.client;

import java.util.AbstractList;
import java.util.List;
import java.util.Objects;
import java.util.RandomAccess;
import net.minecraft.client.resources.model.geometry.BakedQuad;

public final class wk extends AbstractList implements RandomAccess {
   private final List a;
   public final wz b;
   private static final long c = 118855999127229L;

   public wk(wz var1, List var2) {
      Objects.requireNonNull(var1);
      this.b = var1;
      super();
      this.a = var2;
   }

   public BakedQuad a(Object[] var1) {
      int var2 = (Integer)var1[0];
      long var3 = (Long)var1[1];
      var3 = c ^ var3;
      long var5 = var3 ^ 140506869741048L;
      return this.b.a(new Object[]{(BakedQuad)this.a.get(var2), var5});
   }

   @Override
   public int size() {
      return this.a.size();
   }

   @Override
   public Object get(int param1) {
      long var2 = c ^ 13702685460249L;
      long var4 = var2 ^ 64687874490006L;
      Object[] var10004 = new Object[]{null, var4};
      var10004[0] = var1;
      return this.a(var10004);
   }
}
