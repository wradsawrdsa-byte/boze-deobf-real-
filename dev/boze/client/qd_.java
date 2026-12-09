package dev.boze.client;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexSorting;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.StagedVertexBuffer;
import net.minecraft.client.renderer.StagedVertexBuffer.Draw;
import net.minecraft.client.renderer.StagedVertexBuffer.ExecuteInfo;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.client.renderer.rendertype.RenderType;

public class qd_ implements AutoCloseable {
   private final StagedVertexBuffer a;
   private final List b = new ArrayList();
   private final List c = new ArrayList();
   private final List d = new ArrayList();
   private static final long e = 60189558545309L;

   public qd_(String var1, int var2) {
      this.a = new StagedVertexBuffer(qd_::lambda$new$0, var2);
   }

   public VertexConsumer a(Object[] var1) {
      long var3 = (Long)var1[0];
      RenderType var2 = (RenderType)var1[1];
      var3 = e ^ var3;
      String var10000 = StringDecryptor.a("r", 7028818132708531898L, var3);
      int var6 = this.d.indexOf(var2);
      String var5 = var10000;

      label32: {
         try {
            if (var5 != null) {
               break label32;
            }

            if (var6 != -1) {
               return this.a.getVertexBuilder((Draw)this.b.get(var6));
            }
         } catch (MatchException var8) {
            throw var8;
         }

         var6 = this.d.size();
         this.d.add(var2);
         this.c.add(var2.prepare());
      }

      StagedVertexBuffer var10001;
      VertexFormat var10002;
      PrimitiveTopology var10003;
      VertexSorting var10004;
      label24: {
         try {
            var10 = this.b;
            var10001 = this.a;
            var10002 = var2.format();
            var10003 = var2.primitiveTopology();
            if (var2.sortOnUpload()) {
               var10004 = RenderSystem.getProjectionType().vertexSorting();
               break label24;
            }
         } catch (MatchException var7) {
            throw var7;
         }

         var10004 = null;
      }

      var10.add(var10001.appendDraw(var10002, var10003, var10004));
      return this.a.getVertexBuilder((Draw)this.b.get(var6));
   }

   public void a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = e ^ var2;
      String var4 = StringDecryptor.a("r", -4369313598265279380L, var2);

      List var10000;
      label46: {
         label50: {
            try {
               var10000 = this.b;
               if (var4 != null) {
                  break label46;
               }

               if (this.b.isEmpty()) {
                  break label50;
               }
            } catch (MatchException var9) {
               throw var9;
            }

            this.a.upload();

            for (int var5 = 0; var5 < this.b.size(); var5++) {
               ExecuteInfo var6 = this.a.getExecuteInfo((Draw)this.b.get(var5));

               try {
                  try {
                     if (var6 == null) {
                        continue;
                     }
                  } catch (MatchException var7) {
                     throw var7;
                  }

                  ((PreparedRenderType)this.c.get(var5)).drawFromBuffer(var6);
               } catch (MatchException var8) {
                  throw var8;
               }
            }
         }

         this.b.clear();
         this.c.clear();
         var10000 = this.d;
      }

      var10000.clear();
      this.a.endDraw();
   }

   public void b(Object[] var1) {
      this.a.endFrame();
   }

   @Override
   public void close() {
      this.a.close();
   }
}
