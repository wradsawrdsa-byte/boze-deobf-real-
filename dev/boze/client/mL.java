package dev.boze.client;

import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

public class mL extends Module {
   public static final mL x = new mL();
   public final rO y;
   public final rO z;
   private static final long A = 18385761792348L;
   private static final Map D = new HashMap(13);

   private mL() {
      long var1 = A ^ 740839030055L;
      long var3 = var1 ^ 114159878753719L;
      super(
         "PacketCanceller",
         "Cancel specific packets\nUse '.packetcanceller add <incoming/outgoing> <packet>' to add packets\nUse '.packetcanceller del <incoming/outgoing> <packet>' to remove packets\nUse '.packetcanceller list <incoming/outgoing>' to list all packets\nUse '.packetcanceller clear <incoming/outgoing>' to clear all packets\n",
         ModuleCategory.Misc,
         var3
      );
      this.y = new rO("Incoming", "Packets to cancel when received", dB.INCOMING);
      this.z = new rO("Outgoing", "Packets to cancel when sent", dB.OUTGOING);
   }

   @EventHandler
   private void a(fV var1) {
      long var2 = A ^ 6780725162866L;

      try {
         if (this.y.b(new Object[0]).contains(var1.c.getClass())) {
            var1.a(new Object[0]);
         }
      } catch (MatchException var4) {
         long var10001 = 463554608535619874L;
         throw a(var4);
      }
   }

   @EventHandler
   private void a(fW var1) {
      long var2 = A ^ 23239844617750L;

      try {
         if (this.z.b(new Object[0]).contains(var1.c.getClass())) {
            var1.a(new Object[0]);
         }
      } catch (MatchException var4) {
         long var10001 = 3101559015618569286L;
         throw a(var4);
      }
   }

   private static String b(byte[] var0) {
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
