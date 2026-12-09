package dev.boze.client;

public class dv_ {
   public static final dv_ CATEGORY_CLIENT = new dv_("0");
   public static final dv_ CATEGORY_COMBAT = new dv_("1");
   public static final dv_ CATEGORY_LEGIT = new dv_("2");
   public static final dv_ CATEGORY_MISC = new dv_("3");
   public static final dv_ CATEGORY_MOVEMENT = new dv_("4");
   public static final dv_ CATEGORY_RENDER = new dv_("5");
   public static final dv_ VISIBLE_OFF = new dv_("6");
   public static final dv_ TOGGLE_ON = new dv_("7");
   public static final dv_ TOGGLE_OFF = new dv_("8");
   public static final dv_ PRIORITY = new dv_(":");
   public static final dv_ WARNING = new dv_(";");
   public static final dv_ VIEW_LIST = new dv_("A");
   public static final dv_ POWER = new dv_("B");
   public static final dv_ TUNE = new dv_("C");
   public static final dv_ EXPAND_MORE = new dv_("D");
   public static final dv_ EXPAND_LESS = new dv_("E");
   public static final dv_ ADD = new dv_("F");
   public static final dv_ PLAYERS_ADD = new dv_("G");
   public static final dv_ PLAYERS_REMOVE = new dv_("H");
   public static final dv_ PLAYERS = new dv_("I");
   public static final dv_ SAVE = new dv_("J");
   public static final dv_ DELETE = new dv_("K");
   public static final dv_ EDIT = new dv_("L");
   public static final dv_ SHARE = new dv_("M");
   public static final dv_ SYNC = new dv_("N");
   public static final dv_ LOCK = new dv_("O");
   public static final dv_ POPUP = new dv_("P");
   public static final dv_ DUPLICATE = new dv_("Q");
   private final String a;
   private static final dv_[] b;
   private static final long c = 74706211455695L;

   dv_(String var3) {
      this.a = var3;
   }

   public void a(Object[] var1) {
      double var2 = (Double)var1[0];
      double var4 = (Double)var1[1];
      long var6 = (Long)var1[2];
      qv_ var8 = (qv_)var1[3];
      var6 = c ^ var6;
      long var9 = var6 ^ 72285948687422L;
      q1 var10000 = qc_.a;
      String var10001 = this.a;
      Object[] var10007 = new Object[]{null, null, null, var8, var9};
      var10007[2] = var4;
      var10007[1] = var2;
      var10007[0] = var10001;
      var10000.j(var10007);
   }

   public void b(Object[] var1) {
      double var2 = (Double)var1[0];
      long var4 = (Long)var1[1];
      double var6 = (Double)var1[2];
      qv_ var8 = (qv_)var1[3];
      boolean var9 = (Boolean)var1[4];
      var4 = c ^ var4;
      long var10 = var4 ^ 123727797917764L;
      q1 var10000 = qc_.a;
      String var10002 = this.a;
      Object[] var10008 = new Object[]{null, null, null, null, var8, var9};
      var10008[3] = var6;
      var10008[2] = var2;
      var10008[1] = var10002;
      var10008[0] = var10;
      var10000.i(var10008);
   }

   public double a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = c ^ var2;
      long var4 = var2 ^ 108140124031039L;
      String var10002 = this.a;
      return qc_.a.f(new Object[]{var4, var10002});
   }

   public double b(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = c ^ var2;
      long var4 = var2 ^ 52043540242913L;
      return qc_.a.h(new Object[]{var4});
   }

   private static dv_[] a(Object[] var0) {
      // pseudo: var0[0];
      return new dv_[]{
         CATEGORY_CLIENT,
         CATEGORY_COMBAT,
         CATEGORY_LEGIT,
         CATEGORY_MISC,
         CATEGORY_MOVEMENT,
         CATEGORY_RENDER,
         VISIBLE_OFF,
         TOGGLE_ON,
         TOGGLE_OFF,
         PRIORITY,
         WARNING,
         VIEW_LIST,
         POWER,
         TUNE,
         EXPAND_MORE,
         EXPAND_LESS,
         ADD,
         PLAYERS_ADD,
         PLAYERS_REMOVE,
         PLAYERS,
         SAVE,
         DELETE,
         EDIT,
         SHARE,
         SYNC,
         LOCK,
         POPUP,
         DUPLICATE
      };
   }

   static {
      long var20 = c ^ 28084814265352L;
      long var22 = var20 ^ 19031034943455L;
      b = a(new Object[]{var22});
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
