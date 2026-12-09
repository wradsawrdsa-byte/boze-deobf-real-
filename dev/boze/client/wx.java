package dev.boze.client;

import java.util.Objects;
import java.util.UUID;
import net.minecraft.world.entity.player.Player;

public class wx extends ww {
   private final UUID c;
   private final long d;
   private final double e;
   public final nP f;
   private static final long g = 40288922972632L;

   public wx(final nP param1, long a, Player nullx) {
      a = g ^ a;
      long var10001 = a ^ 80881913062334L;
      int var5 = (int)((a ^ 80881913062334L) >>> 32);
      int var6 = (int)((a ^ 80881913062334L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      Objects.requireNonNull(var1);
      this.f = var1;
      super(var5, nullx, var6, nullx.getName().toString() + "'s Logout Spot", 20.0F, (char)var7, false);
      this.c = nullx.getUUID();
      this.d = System.currentTimeMillis();
      this.e = nullx.getY();
      this.a(new Object[]{nullx});
      this.swinging = nullx.swinging;
      int var10000 = StringDecryptor.a("r", 7268635228698079044L, a);
      this.attackAnim = nullx.attackAnim;
      int var8 = var10000;

      try {
         this.swingTime = nullx.swingTime;
         this.setShiftKeyDown(nullx.isShiftKeyDown());
         this.setSprinting(nullx.isSprinting());
         if (StringDecryptor.a("r", 7377002099933756904L, a)) {
            StringDecryptor.a("r", ++var8, 7305806287336262510L, a);
         }
      } catch (MatchException var9) {
         throw var9;
      }
   }

   public void d(Object[] var1) {
      qk_ var3 = (qk_)var1[0];
      qv_ var6 = (qv_)var1[1];
      float var2 = (Float)var1[2];
      long var4 = (Long)var1[3];
      var4 = g ^ var4;
      long var7 = var4 ^ 126016295285713L;
      long var9 = var4 ^ 123092992019374L;

      qk_ var10000;
      float var10001;
      wx var10002;
      qv_ var10003;
      boolean var10004;
      dx_ var10005;
      label17: {
         try {
            this.yOld = this.getY();
            var10000 = var3;
            var10001 = var2;
            var10002 = this;
            var10003 = var6;
            var10004 = this.f.A.a();
            if (nP.x.D.a(new Object[]{var9})) {
               var10005 = dx_.Triangles;
               break label17;
            }
         } catch (MatchException var11) {
            throw var11;
         }

         var10005 = dx_.Full;
      }

      Object[] var10008 = new Object[]{null, null, null, null, null, var10005, var7};
      var10008[4] = var10004;
      var10008[3] = var10003;
      var10008[2] = var10002;
      var10008[1] = var10001;
      var10008[0] = var10000;
      qy_.a(var10008);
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
