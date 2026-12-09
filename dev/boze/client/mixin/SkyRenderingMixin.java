/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.n9;
import dev.boze.client.qD;
import dev.boze.client.qE;
import dev.boze.client.qQ;
import dev.boze.client.qR;
import dev.boze.client.qS;
import dev.boze.client.qU;
import dev.boze.client.qg_;
import dev.boze.client.qi_;
import dev.boze.client.qq_;
import dev.boze.client.qs_;
import dev.boze.client.qt_;
import dev.boze.client.qv_;
import dev.boze.client.vZ;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.SkyRenderer;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={SkyRenderer.class})
public abstract class SkyRenderingMixin {
    @Shadow
    @Final
    private GpuBuffer starBuffer;
    @Shadow
    private int starIndexCount;
    @Shadow
    @Final
    private RenderSystem.AutoStorageIndexBuffer quadIndices;
    private static final long a = 133598498202866L;

    @Inject(method={"renderSkyDisc"}, at={@At(value="HEAD")}, cancellable=true)
    private void boze$renderTopSky(int n, CallbackInfo callbackInfo) {
        if (SkyRenderingMixin.boze$renderCustomSky(n9.x.Q.a(new Object[0]))) {
            callbackInfo.cancel();
        }
    }

    @Inject(method={"renderEndSky"}, at={@At(value="HEAD")}, cancellable=true)
    private void boze$renderEndSky(CallbackInfo callbackInfo) {
        if (SkyRenderingMixin.boze$renderCustomSky(n9.x.R.a(new Object[0]))) {
            callbackInfo.cancel();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean boze$renderCustomSky(qv_ qv_2) {
        float f;
        float f5;
        Minecraft minecraft;
        float f10;
        qt_ qt_2;
        long l;
        long l10;
        block8: {
            long l11;
            long l12;
            long l13;
            long l14;
            block7: {
                long l15;
                long l16 = l15 = a ^ 0x13F6C3E67B51L;
                l10 = l16 ^ 0x5103FAAA49C6L;
                l14 = l16 ^ 0x54AF97FAE388L;
                l13 = l16 ^ 0x644CA32046C9L;
                l12 = l16 ^ 0xE9D7707491EL;
                l = l16 ^ 0x26882E9DBB12L;
                l11 = l16 ^ 0x39067EBA4858L;
                try {
                    if (!n9.x.m(new Object[0])) return false;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        throw new RuntimeException(matchException2);
                    }
                }
                if (n9.x.P.a().booleanValue()) break block7;
                return false;
            }
            qq_ qq_2 = qv_2.b;
            Object[] objectArray = new Object[1];
            objectArray[0] = l14;
            qt_2 = qq_2.a(objectArray);
            f10 = qv_2.c;
            minecraft = Minecraft.getInstance();
            f5 = minecraft.getWindow().getWidth();
            f = minecraft.getWindow().getHeight();
            try {
                if (!(qq_2 instanceof qs_)) break block8;
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = l;
                objectArray2[2] = qD.a;
                objectArray2[1] = qg_.v;
                objectArray2[0] = minecraft.gameRenderer.mainRenderTarget();
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = qE.d.writeUniform(new vZ(f5, f));
                objectArray3[0] = "SizeUBO";
                Object[] objectArray4 = new Object[4];
                objectArray4[3] = Float.valueOf(f10);
                objectArray4[2] = Float.valueOf(qt_2.c(new Object[0]));
                objectArray4[1] = Float.valueOf(qt_2.b(new Object[0]));
                objectArray4[0] = Float.valueOf(qt_2.a(new Object[0]));
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = qR.a(objectArray4);
                objectArray5[0] = "SkyUBO";
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l13;
                Object[] objectArray7 = new Object[1];
                objectArray7[0] = l12;
                Object[] objectArray8 = new Object[4];
                objectArray8[3] = qU.a(objectArray7);
                objectArray8[2] = l11;
                objectArray8[1] = qU.a(objectArray6);
                objectArray8[0] = "u_Gradient";
                Object[] objectArray9 = new Object[1];
                objectArray9[0] = l10;
                qi_.d(objectArray2).e(objectArray3).e(objectArray5).f(objectArray8).a(objectArray9);
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        Object[] objectArray = new Object[4];
        objectArray[3] = l;
        objectArray[2] = qD.a;
        objectArray[1] = qg_.u;
        objectArray[0] = minecraft.gameRenderer.mainRenderTarget();
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = qE.d.writeUniform(new vZ(f5, f));
        objectArray10[0] = "SizeUBO";
        Object[] objectArray11 = new Object[4];
        objectArray11[3] = Float.valueOf(f10);
        objectArray11[2] = Float.valueOf((float)qt_2.f / 255.0f);
        objectArray11[1] = Float.valueOf((float)qt_2.e / 255.0f);
        objectArray11[0] = Float.valueOf((float)qt_2.d / 255.0f);
        Object[] objectArray12 = new Object[2];
        objectArray12[1] = qR.a(objectArray11);
        objectArray12[0] = "SkyUBO";
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l10;
        qi_.d(objectArray).e(objectArray10).e(objectArray12).a(objectArray13);
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Inject(method={"renderStars"}, at={@At(value="HEAD")}, cancellable=true)
    private void boze$renderStars(float f, PoseStack poseStack, CallbackInfo callbackInfo) {
        n9 n92;
        long l;
        long l10;
        long l11;
        block9: {
            long l12;
            long l13 = l12 = a ^ 0x77703FF146F3L;
            l11 = l13 ^ 0x356B9C3942E7L;
            l10 = l13 ^ 0x1E4B9F7696B8L;
            l = l13 ^ 0x30296BEDDE2AL;
            n92 = n9.x;
            try {
                if (!n92.m(new Object[0])) return;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (n92.S.a().booleanValue()) break block9;
            return;
        }
        qv_ qv_2 = n92.V.a(new Object[0]);
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        qt_ qt_2 = qv_2.b.a(objectArray);
        Vector4f vector4f = new Vector4f(f * ((float)qt_2.d / 255.0f), f * ((float)qt_2.e / 255.0f), f * ((float)qt_2.f / 255.0f), f * qv_2.c);
        Minecraft minecraft = Minecraft.getInstance();
        Matrix4fStack matrix4fStack = RenderSystem.getModelViewStack();
        matrix4fStack.pushMatrix();
        matrix4fStack.mul(poseStack.last().pose());
        this.boze$drawStars(minecraft.gameRenderer.mainRenderTarget().getColorTextureView(), minecraft.gameRenderer.mainRenderTarget().getDepthTextureView(), vector4f);
        int n = n92.U.a(new Object[0]);
        if (n > 0) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l11;
            objectArray2[0] = n;
            RenderTarget renderTarget = qS.a.a(objectArray2);
            try {
                if (renderTarget != null) {
                    this.boze$drawStars(renderTarget.getColorTextureView(), renderTarget.getDepthTextureView(), vector4f);
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l10;
                    qS.a.a(objectArray3);
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        matrix4fStack.popMatrix();
        callbackInfo.cancel();
    }

    @Unique
    private void boze$drawStars(GpuTextureView gpuTextureView, GpuTextureView gpuTextureView2, Vector4f vector4f) {
        int n;
        GpuBuffer gpuBuffer;
        long l = a ^ 0x97A6E0AECDEL;
        long l10 = l ^ 0x4E66599E2166L;
        Matrix4fStack matrix4fStack = RenderSystem.getModelViewStack();
        float f = n9.x.T.a(new Object[0]).floatValue();
        if (Math.abs(f - 1.0f) < 1.0E-4f) {
            gpuBuffer = this.starBuffer;
            n = this.starIndexCount;
        } else {
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = Float.valueOf(f);
            gpuBuffer = qQ.a.a(objectArray);
            n = qQ.a.a(new Object[0]);
        }
        GpuBuffer gpuBuffer2 = this.quadIndices.getBuffer(n);
        GpuBufferSlice gpuBufferSlice = RenderSystem.getDynamicUniforms().writeTransform(matrix4fStack, vector4f, new Vector3f(), new Matrix4f());
        try (RenderPass renderPass = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Stars", gpuTextureView, Optional.empty(), gpuTextureView2, OptionalDouble.empty());){
            renderPass.setPipeline(RenderPipelines.STARS);
            RenderSystem.bindDefaultUniforms(renderPass);
            renderPass.setUniform("DynamicTransforms", gpuBufferSlice);
            renderPass.setVertexBuffer(0, gpuBuffer.slice());
            renderPass.setIndexBuffer(gpuBuffer2, this.quadIndices.type());
            renderPass.drawIndexed(n, 1, 0, 0, 0);
        }
    }
}

