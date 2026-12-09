package dev.boze.client;

import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.Font.DisplayMode;
import net.minecraft.client.gui.Font.GlyphVisitor;
import net.minecraft.client.gui.font.TextRenderable;
import org.joml.Matrix4f;

public class q8 implements GlyphVisitor {
   public final Matrix4f a;
   public final qd_ b;
   private static final long c = 17724031316696L;
   private static final long d;

   public q8(q7 var1, Matrix4f var2, qd_ var3) {
      this.a = var2;
      this.b = var3;
      Objects.requireNonNull(var1);
      super();
   }

   @Override
   public void acceptRenderable(TextRenderable var1) {
      long var2 = c ^ 43535871107714L;
      long var4 = var2 ^ 41576630988688L;
      var1.render(this.a, this.b.a(new Object[]{var4, var1.renderType(DisplayMode.NORMAL)}), (int)d, false);
   }

   static {
      long var0 = c ^ 63813377159533L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -8697946007941675485L;
      int var6 = (int)var2.doFinal(new byte[]{(byte)(var4 >>> 56), (byte)(var4 >>> 48), (byte)(var4 >>> 40), (byte)(var4 >>> 32), (byte)(var4 >>> 24), (byte)(var4 >>> 16), (byte)(var4 >>> 8), (byte)var4});
      long var7 = (((Object[])var6)[0] & 255L) << 56 | (((Object[])var6)[1] & 255L) << 48 | (((Object[])var6)[2] & 255L) << 40 | (((Object[])var6)[3] & 255L) << 32 | (((Object[])var6)[4] & 255L) << 24 | (((Object[])var6)[5] & 255L) << 16 | (((Object[])var6)[6] & 255L) << 8 | ((Object[])var6)[7] & 255L;
      int var10001 = -1;
      d = var7;
   }
}
