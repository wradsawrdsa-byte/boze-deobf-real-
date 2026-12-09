package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.HashMap;
import java.util.Map;

public class e3 extends ek_ {
   private static final long f = 106651291020046L;
   private static final Map i = new HashMap(13);

   public e3() {
      super("packetcanceller", "PacketCanceller", "Manage cancelled packets", new String[0]);
   }

   @Override
   public void c(Object[] var1) {
      long var2 = (Long)var1[0];
      LiteralArgumentBuilder var4 = (LiteralArgumentBuilder)var1[1];
      var4.then(
         a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"})
            .then(
               a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"})
                  .then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>", rl_.a(new Object[]{dB.INCOMING})}).executes(var1x -> {
                     long var2x = f ^ 131253169343282L;
                     long var4x = var2x ^ 108726238263291L;
                     long var6x = var2x ^ 127469087220504L;
                     long var8x = var2x ^ 98355603660594L;

                     try {
                        String var10 = rl_.b(new Object[]{var1x, "packet"});
                        this.d(new Object[]{"Added " + var10, new Object[0], var6x});
                        mL.x.y.h(new Object[]{var8x, var10});
                        mL.x.y.h(new Object[0]);
                        return 1;
                     } catch (Exception var11) {
                        ChatUtility.h(new Object[]{"Packet not found!", var4x, new Object[0]});
                        return 0;
                     }
                  }))
            )
      );
      int var10000 = StringDecryptor.a("r", 4598035099493132157L, var2);
      var4.then(
         a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"})
            .then(
               a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"})
                  .then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>", rl_.a(new Object[]{dB.OUTGOING})}).executes(var1x -> {
                     long var2x = f ^ 22084584465119L;
                     long var4x = var2x ^ 1825252580886L;
                     long var6x = var2x ^ 18298723814133L;
                     long var8x = var2x ^ 64038089684703L;

                     try {
                        String var10 = rl_.b(new Object[]{var1x, "packet"});
                        this.d(new Object[]{"Added " + var10, new Object[0], var6x});
                        mL.x.z.h(new Object[]{var8x, var10});
                        mL.x.z.h(new Object[0]);
                        return 1;
                     } catch (Exception var11) {
                        ChatUtility.h(new Object[]{"Packet not found!", var4x, new Object[0]});
                        return 0;
                     }
                  }))
            )
      );
      var4.then(
         a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"})
            .then(
               a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"})
                  .then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>", rl_.a(new Object[]{dB.INCOMING})}).executes(var1x -> {
                     long var2x = f ^ 5901876283151L;
                     long var4x = var2x ^ 2127419961125L;
                     long var6x = var2x ^ 3215721740543L;

                     try {
                        String var8x = rl_.b(new Object[]{var1x, "packet"});
                        this.d(new Object[]{"Removed " + var8x, new Object[0], var4x});
                        mL.x.y.i(new Object[]{var8x});
                        mL.x.y.h(new Object[0]);
                        return 1;
                     } catch (Exception var9) {
                        this.f(new Object[]{"Packet not found!", new Object[0], var6x});
                        return 0;
                     }
                  }))
            )
      );
      int var5 = var10000;

      try {
         var4.then(
            a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"})
               .then(
                  a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"})
                     .then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>", rl_.a(new Object[]{dB.OUTGOING})}).executes(var1x -> {
                        long var2x = f ^ 4127605478643L;
                        long var4x = var2x ^ 8179753975001L;
                        long var6x = var2x ^ 4894597294851L;

                        try {
                           String var8x = rl_.b(new Object[]{var1x, "packet"});
                           this.d(new Object[]{"Removed " + var8x, new Object[0], var4x});
                           mL.x.z.i(new Object[]{var8x});
                           mL.x.z.h(new Object[0]);
                           return 1;
                        } catch (Exception var9) {
                           this.f(new Object[]{"Packet not found!", new Object[0], var6x});
                           return 0;
                        }
                     }))
               )
         );
         var4.then(
            a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"})
               .then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"}).executes(var1x -> {
                  long var2x = f ^ 105229741534153L;
                  long var4x = var2x ^ 100080295871459L;
                  long var6x = var2x ^ 36881396624502L;
                  this.d(new Object[]{"Incoming Packets: " + mL.x.y.b(new Object[0]).size(), new Object[0], var4x});
                  ChatUtility.l(new Object[]{mL.x.y.a(new Object[0]), var6x});
                  return 1;
               }))
         );
         var4.then(
            a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"})
               .then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"}).executes(var1x -> {
                  long var2x = f ^ 15696722692411L;
                  long var4x = var2x ^ 12059642536209L;
                  long var6x = var2x ^ 123665098395268L;
                  this.d(new Object[]{"Outgoing Packets: " + mL.x.z.b(new Object[0]).size(), new Object[0], var4x});
                  ChatUtility.l(new Object[]{mL.x.z.a(new Object[0]), var6x});
                  return 1;
               }))
         );
         var4.then(
            a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"})
               .then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"}).executes(var1x -> {
                  long var2x = f ^ 79022632826408L;
                  long var4x = var2x ^ 74146517376514L;
                  this.d(new Object[]{"Clearing all incoming packets...", new Object[0], var4x});
                  mL.x.y.c(new Object[0]);
                  return 1;
               }))
         );
         var4.then(
            a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"})
               .then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"}).executes(var1x -> {
                  long var2x = f ^ 107796247917962L;
                  long var4x = var2x ^ 112954187029920L;
                  this.d(new Object[]{"Clearing all outgoing packets...", new Object[0], var4x});
                  mL.x.z.c(new Object[0]);
                  return 1;
               }))
         );
         var10000 = StringDecryptor.a("r", 4406043981406070445L, var2);
         if (var2 >= 0L) {
            if (var10000 == 0) {
               return;
            }

            var10000 = ++var5;
         }

         StringDecryptor.a("r", var10000, 4452171211606950445L, var2);
      } catch (MatchException var6) {
         throw var6;
      }
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
