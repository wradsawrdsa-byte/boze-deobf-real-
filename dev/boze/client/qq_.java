package dev.boze.client;

import dev.boze.api.render.ClientColorBinding;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

public abstract class qq_ implements j8 {
   private final CopyOnWriteArraySet a = new CopyOnWriteArraySet();
   private static String b;
   private static final long m = 28158021196495L;

   public void a(Object[] var1) {
      ClientColorBinding var2 = (ClientColorBinding)var1[0];
      synchronized (this.a) {
         this.a.add(var2);
      }
   }

   public void b(Object[] var1) {
      // pseudo: var1[0];
      ClientColorBinding var4 = (ClientColorBinding)var1[1];
      synchronized (this.a) {
         this.a.remove(var4);
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void c(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = m ^ var2;
      String var10000 = StringDecryptor.a("r", 6127604336610257447L, var2);
      CopyOnWriteArraySet var5 = this.a;
      synchronized (this.a){} // $VF: monitorenter 
      String var4 = var10000;

      try {
         Iterator var6 = this.a.iterator();

         while (true) {
            if (var6.hasNext()) {
               ClientColorBinding var7 = (ClientColorBinding)var6.next();

               try {
                  var7.onClientColorDeleted();
                  if (var4 != null) {
                     continue;
                  }
                  break;
               } catch (MatchException var11) {
                  throw var11;
               }
            }

            // $VF: monitorexit
            break;
         }
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = m ^ var2;
      String var10000 = StringDecryptor.a("r", 4901188839331085098L, var2);
      CopyOnWriteArraySet var5 = this.a;
      synchronized (this.a){} // $VF: monitorenter 
      String var4 = var10000;

      try {
         label40: {
            label39: {
               try {
                  var12 = this.a.isEmpty();
                  if (var4 == null) {
                     break label40;
                  }

                  if (!var12) {
                     break label39;
                  }
               } catch (MatchException var9) {
                  throw var9;
               }

               var12 = false;
               break label40;
            }

            var12 = true;
         }

         // $VF: monitorexit
         return var12;
      } finally {
         // $VF: monitorexit
      }
   }

   public int a(Object[] var1) {
      synchronized (this.a) {
         return this.a.size();
      }
   }

   public abstract qt_ a(Object[] var1);

   public abstract qq_ a(Object[] var1);

   public abstract qq_ b(Object[] var1);

   public static void b(String var0) {
      b = var0;
   }

   public static String b() {
      return b;
   }

   static {
      long var0 = m ^ 80681517709000L;
      long var10000 = 3033689315601896759L;
      if (b() == null) {
         long var10001 = 2888962989146942113L;
         b("EERuX");
      }
   }
}
