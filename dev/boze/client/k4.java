package dev.boze.client;

import java.util.HashMap;
import java.util.Map;

public class k4 extends Module {
   public static final k4 x = new k4();
   public final rX y;
   private static final long z = 27198074236562L;
   private static final Map C = new HashMap(13);

   public k4() {
      long var1 = z ^ 8864707065625L;
      long var3 = var1 ^ 1960557207222L;
      long var5 = var1 ^ 113748459214919L;
      super("Chat", "Holds the client command prefix", ModuleCategory.Client, var5);
      this.y = new rX("Prefix", ".", "Prefix for client commands");
      Object[] var10004 = new Object[]{null, true};
      var10004[0] = var3;
      long var10002 = -7137895006201132511L;
      this.o(var10004);
   }

   public static String c(Object[] var0) {
      return x.y.b(new Object[0]);
   }

   @Override
   public boolean q() {
      return false;
   }

   @Override
   public boolean n(Object[] var1) {
      // pseudo: var1[0];
      // pseudo: var1[1];
      return false;
   }

   @Override
   public boolean o(Object[] var1) {
      long var3 = (Long)var1[0];
      // pseudo: var1[1];
      long var5 = var3 ^ 0L;
      Object[] var10004 = new Object[]{null, true};
      var10004[0] = var5;
      return super.o(var10004);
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
