package dev.boze.client;

public class dD {
   public static final dD CALC_STARTED = new dD();
   public static final dD CALC_FINISHED_NOW_EXECUTING = new dD();
   public static final dD CALC_FAILED = new dD();
   public static final dD NEXT_SEGMENT_CALC_STARTED = new dD();
   public static final dD NEXT_SEGMENT_CALC_FINISHED = new dD();
   public static final dD CONTINUING_ONTO_PLANNED_NEXT = new dD();
   public static final dD SPLICING_ONTO_NEXT_EARLY = new dD();
   public static final dD AT_GOAL = new dD();
   public static final dD PATH_FINISHED_NEXT_STILL_CALCULATING = new dD();
   public static final dD NEXT_CALC_FAILED = new dD();
   public static final dD DISCARD_NEXT = new dD();
   public static final dD CANCELED = new dD();
   public static final dD OTHER = new dD();
   private static final long b = 134023894220428L;

   private static dD[] a(Object[] var0) {
      // pseudo: var0[0];
      return new dD[]{
         CALC_STARTED,
         CALC_FINISHED_NOW_EXECUTING,
         CALC_FAILED,
         NEXT_SEGMENT_CALC_STARTED,
         NEXT_SEGMENT_CALC_FINISHED,
         CONTINUING_ONTO_PLANNED_NEXT,
         SPLICING_ONTO_NEXT_EARLY,
         AT_GOAL,
         PATH_FINISHED_NEXT_STILL_CALCULATING,
         NEXT_CALC_FAILED,
         DISCARD_NEXT,
         CANCELED,
         OTHER
      };
   }

   static {
      long var20 = b ^ 2896339041576L;
      long var22 = var20 ^ 84298373435765L;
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
