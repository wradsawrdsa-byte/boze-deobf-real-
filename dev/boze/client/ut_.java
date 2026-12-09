package dev.boze.client;

import java.util.Comparator;
import java.util.PriorityQueue;

public class ut_ {
   private final PriorityQueue a = new PriorityQueue<>(Comparator.comparing(var0 -> var0.b));

   public boolean a(Object[] var1) {
      return this.a.isEmpty();
   }

   public boolean b(Object[] var1) {
      wD var3 = (wD)var1[0];
      float var2 = (Float)var1[1];
      return this.a.add(new uu_(var3, var2));
   }

   public wD a(Object[] var1) {
      return ((uu_)this.a.poll()).a;
   }
}
