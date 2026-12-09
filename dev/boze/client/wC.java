package dev.boze.client;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.platform.TextureUtil;
import com.mojang.blaze3d.textures.FilterMode;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import net.minecraft.resources.Identifier;
import org.lwjgl.BufferUtils;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

public class wC extends wB implements MinecraftAccess {
   private boolean a;
   private static final long d = 79228118328209L;
   private static final Map g = new HashMap(13);

   public wC(short var1, String var2, char var3, int var4) {
      long var5 = ((long)var1 << 48 | (long)var3 << 48 >>> 16 | (long)var4 << 32 >>> 32) ^ d;
      long var7 = var5 ^ 83449174845900L;
      long var9 = var5 ^ 72921706237673L;
      long var11 = var5 ^ 15959699659106L;
      long var13 = var5 ^ 70381203550893L;
      StringDecryptor.a("r", 125770073631187306L, var5);
      super(8, 8, GpuFormat.RGBA8_UNORM, FilterMode.NEAREST, var11, FilterMode.NEAREST);

      BufferedImage var16;
      try {
         InputStream var17 = uc_.a(new Object[]{var7, var2}).a(new Object[]{var9});

         try {
            if (var17 == null) {
               return;
            }

            var16 = ImageIO.read(var17);
         } catch (Throwable var30) {
            try {
               if (var17 == null) {
                  throw var30;
               }
            } catch (Throwable var27) {
               throw StringDecryptor.a("r", var27, 91256995082817366L, var5);
            }

            try {
               var17.close();
            } catch (Throwable var23) {
               var30.addSuppressed(var23);
            }

            throw var30;
         }

         var17.close();
      } catch (IOException var31) {
         return;
      }

      try {
         if (var16 == null) {
            return;
         }
      } catch (Throwable var29) {
         throw StringDecryptor.a("r", var29, 91256995082817366L, var5);
      }

      byte[] var32 = new byte[256];
      int var10000 = 10043;
      int[] var18 = new int[4];
      long var10001 = 3008453049657724176L ^ var5;
      int var19 = 0;

      for (int var20 = 8; var20 < 16; var20++) {
         for (int var21 = 8; var21 < 16; var21++) {
            var16.getData().getPixel(var20, var21, var18);
            int var22 = 0;

            while (var22 < 4) {
               try {
                  var32[var19] = (byte)var18[var22];
                  var19++;
                  var22++;
               } catch (Throwable var26) {
                  throw StringDecryptor.a("r", var26, 91256995082817366L, var5);
               }
            }
         }
      }

      var19 = 0;

      for (int var34 = 40; var34 < 48; var34++) {
         for (int var35 = 8; var35 < 16; var35++) {
            var16.getData().getPixel(var34, var35, var18);
            var10000 = var18[3];

            label138: {
               try {
                  if (var10000 == 0) {
                     break label138;
                  }
               } catch (Throwable var28) {
                  throw StringDecryptor.a("r", var28, 91256995082817366L, var5);
               }

               int var36 = 0;

               while (var36 < 4) {
                  try {
                     var32[var19] = (byte)var18[var36];
                     var19++;
                     var36++;
                  } catch (Throwable var24) {
                     throw StringDecryptor.a("r", var24, 91256995082817366L, var5);
                  }
               }
               continue;
            }

            try {
               var19 += 4;
            } catch (Throwable var25) {
               throw StringDecryptor.a("r", var25, 91256995082817366L, var5);
            }
         }
      }

      this.a(new Object[]{var13, BufferUtils.createByteBuffer(var32.length).put(var32)});
      this.a = true;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public wC() {
      long var1 = d ^ 28688429748822L;
      long var3 = var1 ^ 20919289704358L;
      long var5 = var1 ^ 102837225555049L;
      int var10000 = StringDecryptor.a("r", 8609420903665047470L, var1);
      super(8, 8, GpuFormat.RGBA8_UNORM, FilterMode.NEAREST, var3, FilterMode.NEAREST);
      int var7 = var10000;

      try {
         InputStream var8 = l.getResourceManager().getResource(Identifier.fromNamespaceAndPath("boze", "textures/steve.png")).get().open();

         try {
            ByteBuffer var9 = TextureUtil.readResource(var8);
            var9.rewind();
            MemoryStack var10 = MemoryStack.stackPush();

            try {
               IntBuffer var11 = var10.mallocInt(1);
               IntBuffer var12 = var10.mallocInt(1);
               IntBuffer var13 = var10.mallocInt(1);
               ByteBuffer var14 = STBImage.stbi_load_from_memory(var9, var11, var12, var13, 4);
               this.a(new Object[]{var5, var14});
               STBImage.stbi_image_free(var14);
            } catch (Throwable var21) {
               label74: {
                  try {
                     var27 = var10;
                     if (var7 != 0) {
                        break label74;
                     }

                     if (var10 == null) {
                        throw var21;
                     }
                  } catch (Throwable var20) {
                     long var29 = 8610926767198189970L;
                     throw a(var20);
                  }

                  try {
                     var27 = var10;
                  } catch (Throwable var19) {
                     var21.addSuppressed(var19);
                     throw var21;
                  }
               }

               try {
                  var27.close();
               } catch (Throwable var16) {
                  var21.addSuppressed(var16);
               }

               throw var21;
            }

            if (var7 == 0) {
               try {
                  if (var10 != null) {
                     var10.close();
                  }
               } catch (Throwable var23) {
                  long var30 = 8610926767198189970L;
                  throw a(var23);
               }

               MemoryUtil.memFree(var9);
            }
         } catch (Throwable var24) {
            label63: {
               try {
                  var26 = var8;
                  if (var7 != 0) {
                     break label63;
                  }

                  if (var8 == null) {
                     throw var24;
                  }
               } catch (Throwable var18) {
                  long var10001 = 8610926767198189970L;
                  throw a(var18);
               }

               try {
                  var26 = var8;
               } catch (Throwable var17) {
                  var24.addSuppressed(var17);
                  throw var24;
               }
            }

            try {
               var26.close();
            } catch (Throwable var15) {
               var24.addSuppressed(var15);
            }

            throw var24;
         }

         label86: {
            try {
               var28 = var8;
               if (var7 != 0) {
                  break label86;
               }

               if (var8 == null) {
                  return;
               }
            } catch (Throwable var22) {
               long var31 = 8610926767198189970L;
               throw a(var22);
            }

            var28 = var8;
         }

         var28.close();
      } catch (IOException var25) {
      }
   }

   public boolean a(Object[] var1) {
      return this.a;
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
