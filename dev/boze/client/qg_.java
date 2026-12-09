package dev.boze.client;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.BindGroupLayout;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.ColorTargetState;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.Minecraft;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import org.apache.commons.io.IOUtils;

public final class qg_ {
   public static final RenderPipeline a;
   public static final RenderPipeline b;
   public static final RenderPipeline c;
   public static final RenderPipeline d;
   public static final RenderPipeline e;
   public static final RenderPipeline f;
   public static final RenderPipeline g;
   public static final RenderPipeline h;
   public static final RenderPipeline i;
   public static final RenderPipeline j;
   public static final RenderPipeline k;
   public static final RenderPipeline l;
   public static final RenderPipeline m;
   public static final RenderPipeline n;
   public static final RenderPipeline o;
   public static final RenderPipeline p;
   public static final RenderPipeline q;
   public static final RenderPipeline r;
   public static final RenderPipeline s;
   public static final RenderPipeline t;
   public static final RenderPipeline u;
   public static final RenderPipeline v;
   public static final RenderPipeline w;
   public static final RenderPipeline x;
   public static final RenderPipeline y;
   public static final RenderPipeline z;
   public static final RenderPipeline A;
   public static final RenderPipeline B;
   public static final RenderPipeline C;
   public static final RenderPipeline D;
   public static final RenderPipeline E;
   public static final RenderPipeline F;
   public static final RenderPipeline G;
   public static final RenderPipeline H;
   public static final RenderPipeline I;
   public static final RenderPipeline J;
   public static final RenderPipeline K;
   public static final RenderPipeline L;
   public static final RenderPipeline M;
   private static final long N = 127998102720650L;

   public static void a(Object[] var0) {
   }

   public static void b(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = N ^ var1;
      a(new Object[0]);
      String var10000 = StringDecryptor.a("r", -6956892761053634491L, var1);
      GpuDevice var4 = RenderSystem.getDevice();
      String var3 = var10000;
      ResourceManager var5 = Minecraft.getInstance().getResourceManager();
      Field[] var6 = qg_.class.getDeclaredFields();
      int var7 = var6.length;
      int var8 = 0;

      while (var8 < var7) {
         Field var9 = var6[var8];

         label32: {
            label31: {
               try {
                  if (var3 != null) {
                     break label32;
                  }

                  if (!RenderPipeline.class.isAssignableFrom(var9.getType())) {
                     break label31;
                  }
               } catch (IllegalAccessException var13) {
                  throw StringDecryptor.a("r", var13, -6941059202919105409L, var1);
               }

               try {
                  RenderPipeline var10 = (RenderPipeline)var9.get(null);
                  ResourceManager var11 = var5;
                  var4.precompilePipeline(var10, (var1x, var2) -> {
                     long var3x = N ^ 75872575267066L;
                     qj_.b();
                     Resource var6x = var11.getResource(var1x).get();

                     try {
                        InputStream var7x = var6x.open();

                        String var8x;
                        try {
                           var8x = IOUtils.toString(var7x, StandardCharsets.UTF_8);
                        } catch (Throwable var12x) {
                           try {
                              if (var7x == null) {
                                 throw var12x;
                              }
                           } catch (Throwable var11x) {
                              throw StringDecryptor.a("r", var11x, 8463447670852032167L, var3x);
                           }

                           try {
                              var7x.close();
                           } catch (Throwable var10x) {
                              var12x.addSuppressed(var10x);
                           }

                           throw var12x;
                        }

                        try {
                           if (var7x == null) {
                              return var8x;
                           }
                        } catch (Throwable var13x) {
                           throw StringDecryptor.a("r", var13x, 8463447670852032167L, var3x);
                        }

                        var7x.close();
                        return var8x;
                     } catch (IOException var14x) {
                        throw new RuntimeException(var14x);
                     }
                  });
               } catch (IllegalAccessException var12) {
                  throw new RuntimeException(var12);
               }
            }

            var8++;
         }

         if (var3 != null) {
            break;
         }
      }
   }

   static {
      long var9 = N ^ 61383793071871L;
      long var11 = var9 ^ 100195434024096L;
      a = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/standard/rgba_3d"})).withVertexBinding(0, DefaultVertexFormat.POSITION_COLOR).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/standard/position_color.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/standard/position_rgba.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
      b = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/standard/gradient_3d"})).withVertexBinding(0, DefaultVertexFormat.POSITION_COLOR).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/standard/position_gradient.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/standard/position_gradient.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
      c = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/standard/rgba_3d_nocull"})).withVertexBinding(0, DefaultVertexFormat.POSITION_COLOR).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/standard/position_color.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/standard/position_rgba.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(false).build();
      d = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/standard/gradient_3d_nocull"})).withVertexBinding(0, DefaultVertexFormat.POSITION_COLOR).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/standard/position_gradient.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/standard/position_gradient.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(false).build();
      e = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/standard/rgba_2d"})).withVertexBinding(0, p7.g).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/standard/position_color.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/standard/position_rgba.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
      f = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/standard/rgba_2d_lines"})).withVertexBinding(0, p7.g).withPrimitiveTopology(PrimitiveTopology.DEBUG_LINES).withBindGroupLayout(BindGroupLayout.builder().withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/standard/position_color.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/standard/position_rgba.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
      g = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/standard/hsba_2d"})).withVertexBinding(0, p7.g).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/standard/position_color.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/standard/position_hsba.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
      h = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/standard/hsba_2d_lines"})).withVertexBinding(0, p7.g).withPrimitiveTopology(PrimitiveTopology.DEBUG_LINES).withBindGroupLayout(BindGroupLayout.builder().withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/standard/position_color.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/standard/position_hsba.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
      i = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/standard/gradient_2d"})).withVertexBinding(0, p7.g).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/standard/position_gradient.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/standard/position_gradient.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
      j = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/standard/position_texture_2d"})).withVertexBinding(0, p7.h).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/standard/position_texture_color.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/standard/position_texture_color.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
      k = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/standard/hsba_2d_lines"})).withVertexBinding(0, p7.g).withPrimitiveTopology(PrimitiveTopology.DEBUG_LINES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/standard/position_gradient.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/standard/position_gradient.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
      l = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/standard/rgba_2d_circle"})).withVertexBinding(0, p7.i).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/standard/position_rgba_circle.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/standard/position_rgba_circle.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
      m = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/standard/hsba_2d_circle"})).withVertexBinding(0, p7.i).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/standard/position_hsba_circle.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/standard/position_hsba_circle.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
      n = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/standard/gradient_2d_circle"})).withVertexBinding(0, p7.i).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/standard/position_gradient_circle.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/standard/position_gradient_circle.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
      o = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/standard/text_color_2d"})).withVertexBinding(0, p7.h).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/standard/text.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/standard/text_color.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
      p = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/standard/text_gradient_2d"})).withVertexBinding(0, p7.h).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_FontTexture").withSampler("u_Texture").withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/standard/text_gradient.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/standard/text_gradient.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
      q = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/standard/text_vanilla_2d"})).withVertexBinding(0, p7.h).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/standard/text_vanilla.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/standard/text_vanilla.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
      r = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/framebuffer/esp_color"})).withVertexBinding(0, p7.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("EspUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/framebuffer/framebuffer.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/framebuffer/esp_color.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(false).build();
      s = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/framebuffer/esp_gradient"})).withVertexBinding(0, p7.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withSampler("u_Gradient").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("EspUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/framebuffer/framebuffer.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/framebuffer/esp_gradient.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(false).build();
      t = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/framebuffer/esp_image"})).withVertexBinding(0, p7.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withSampler("u_Image").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("EspImageUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/framebuffer/framebuffer.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/framebuffer/esp_image.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(false).build();
      u = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/framebuffer/sky_color"})).withVertexBinding(0, p7.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("SkyUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/framebuffer/framebuffer.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/framebuffer/sky_color.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(false).build();
      v = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/framebuffer/sky_gradient"})).withVertexBinding(0, p7.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Gradient").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("SkyUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/framebuffer/framebuffer.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/framebuffer/sky_gradient.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(false).build();
      w = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/framebuffer/esp_glint"})).withVertexBinding(0, p7.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Mask").withSampler("u_GlintTexture").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("GlintUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/framebuffer/framebuffer.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/framebuffer/esp_glint.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.GLINT)).withCull(false).build();
      x = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/framebuffer/gui_color"})).withVertexBinding(0, p7.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("GuiUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/framebuffer/framebuffer.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/framebuffer/gui_color.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(false).build();
      y = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/framebuffer/gui_gradient"})).withVertexBinding(0, p7.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withSampler("u_Gradient").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("GuiUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/framebuffer/framebuffer.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/framebuffer/gui_gradient.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(false).build();
      z = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/framebuffer/gui_color_filled"})).withVertexBinding(0, p7.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("GuiUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/framebuffer/framebuffer.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/framebuffer/gui_color_filled.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(false).build();
      A = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/framebuffer/gui_gradient_filled"})).withVertexBinding(0, p7.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withSampler("u_Gradient").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("GuiUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/framebuffer/framebuffer.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/framebuffer/gui_gradient_filled.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(false).build();
      B = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/framebuffer/text_gradient"})).withVertexBinding(0, p7.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withSampler("u_Gradient").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/framebuffer/framebuffer.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/framebuffer/text_gradient.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(false).build();
      C = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/framebuffer/downsample"})).withVertexBinding(0, p7.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("DualFilterUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/framebuffer/framebuffer_nooffset.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/framebuffer/downsample.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.ADDITIVE)).withCull(false).build();
      D = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/framebuffer/upsample"})).withVertexBinding(0, p7.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("DualFilterUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/framebuffer/framebuffer_nooffset.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/framebuffer/upsample.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.ADDITIVE)).withCull(false).build();
      E = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/framebuffer/blit"})).withVertexBinding(0, p7.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/framebuffer/framebuffer.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/framebuffer/blit.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.ADDITIVE)).withCull(false).build();
      F = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/framebuffer/blit_mask"})).withVertexBinding(0, p7.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withSampler("u_Mask").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/framebuffer/framebuffer.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/framebuffer/blit_mask.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.ADDITIVE)).withCull(false).build();
      G = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/framebuffer/blit_mask_inverse"})).withVertexBinding(0, p7.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withSampler("u_Mask").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/framebuffer/framebuffer.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/framebuffer/blit_mask_inverse.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.ADDITIVE)).withCull(false).build();
      H = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/framebuffer/blit_mask_soft_inverse"})).withVertexBinding(0, p7.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withSampler("u_Mask").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/framebuffer/framebuffer.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/framebuffer/blit_mask_soft_inverse.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.ADDITIVE)).withCull(false).build();
      I = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/framebuffer/blit_depth_masked"})).withVertexBinding(0, p7.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withSampler("u_Depth").withSampler("u_WorldDepth").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/framebuffer/framebuffer.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/framebuffer/blit_depth_masked.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)).withCull(false).build();
      J = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/framebuffer/blit_copy_premultiplied"})).withVertexBinding(0, p7.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/framebuffer/framebuffer.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/framebuffer/blit_copy.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)).withCull(false).build();
      K = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/framebuffer/blit_bloom"})).withVertexBinding(0, p7.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("BloomUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/framebuffer/framebuffer.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/framebuffer/blit_bloom.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.ADDITIVE)).withCull(false).build();
      L = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/framebuffer/blit_bloom_keep"})).withVertexBinding(0, p7.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withSampler("u_Mask").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("BloomUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/framebuffer/framebuffer.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/framebuffer/blit_bloom_keep.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.ADDITIVE)).withCull(false).build();
      M = new Builder().withLocation(uH.a(new Object[]{var11, "pipeline/framebuffer/motion_blur"})).withVertexBinding(0, p7.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withSampler("u_Previous").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("MotionBlurUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(uH.a(new Object[]{var11, "shaders/framebuffer/framebuffer.vert"})).withFragmentShader(uH.a(new Object[]{var11, "shaders/framebuffer/motion_blur.frag"})).withColorTargetState(new ColorTargetState(BlendFunction.ADDITIVE)).withCull(false).build();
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
