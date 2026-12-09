package dev.boze.client;

import com.mojang.blaze3d.vertex.VertexConsumer;

public class vU implements VertexConsumer {
   private final VertexConsumer a;
   private final int b;

   public vU(VertexConsumer var1, int var2) {
      this.a = var1;
      this.b = var2;
   }

   @Override
   public VertexConsumer addVertex(float var1, float var2, float var3) {
      this.a.addVertex(var1, var2, var3);
      return this;
   }

   @Override
   public VertexConsumer setColor(int var1, int var2, int var3, int var4) {
      this.a.setColor(this.b);
      return this;
   }

   @Override
   public VertexConsumer setColor(int var1) {
      this.a.setColor(this.b);
      return this;
   }

   @Override
   public VertexConsumer setUv(float var1, float var2) {
      this.a.setUv(var1, var2);
      return this;
   }

   @Override
   public VertexConsumer setUv1(int var1, int var2) {
      this.a.setUv1(var1, var2);
      return this;
   }

   @Override
   public VertexConsumer setUv2(int var1, int var2) {
      this.a.setUv2(var1, var2);
      return this;
   }

   @Override
   public VertexConsumer setNormal(float var1, float var2, float var3) {
      this.a.setNormal(var1, var2, var3);
      return this;
   }

   @Override
   public VertexConsumer setLineWidth(float var1) {
      this.a.setLineWidth(var1);
      return this;
   }
}
