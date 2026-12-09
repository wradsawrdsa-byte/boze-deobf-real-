package dev.boze.client;

import com.mojang.blaze3d.platform.Lighting.Entry;
import com.mojang.blaze3d.vertex.PoseStack;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.render.pip.PictureInPictureRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BannerRenderer;
import net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.sprite.SpriteGetter;

public class wl extends PictureInPictureRenderer implements MinecraftAccess {
   private final SpriteGetter a;
   private static final long b = 49933986374461L;
   private static final long d;

   public wl(SpriteGetter var1) {
      this.a = var1;
   }

   @Override
   public Class getRenderStateClass() {
      return vT.class;
   }

   public void a(Object[] var1) {
      vT var6 = (vT)var1[0];
      PoseStack var5 = (PoseStack)var1[1];
      SubmitNodeCollector var4 = (SubmitNodeCollector)var1[2];
      long var2 = (Long)var1[3];
      var2 = b ^ var2;
      l.gameRenderer.lighting().setupFor(Entry.ITEMS_FLAT);
      var5.translate(0.0F, 0.25F, 0.0F);
      BannerRenderer.submitPatterns(
         this.a,
         var5,
         var4,
         (int)d,
         OverlayTexture.NO_OVERLAY,
         StringDecryptor.a("ý", var6, 6178881645135969339L, var2),
         0.0F,
         true,
         StringDecryptor.a("ý", var6, 6164797309080231077L, var2),
         StringDecryptor.a("ý", var6, 6132548697671316078L, var2),
         null
      );
   }

   @Override
   public String getTextureLabel() {
      return "banner-tooltip";
   }

   @Override
   public void renderToTexture(PictureInPictureRenderState param1, PoseStack nullx, SubmitNodeCollector nullxx) {
      long var4 = b ^ 13631065135199L;
      long var6 = var4 ^ 90172860582396L;
      Object[] var10006 = new Object[]{(vT)var1, nullx, nullxx, var6};
      long var10002 = -4886053718856378631L;
      this.a(var10006);
   }

   static {
      long var5 = b ^ 79332492654748L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 1253980817182027685L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var7 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      d = var7;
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
