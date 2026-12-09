/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.resource.GraphicsResourceAllocator;
import com.mojang.blaze3d.resource.ResourceHandle;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.Boze;
import dev.boze.client.c8;
import dev.boze.client.gP;
import dev.boze.client.mixininterfaces.IEntityRenderState;
import dev.boze.client.mixininterfaces.IWorldRenderer;
import dev.boze.client.nB;
import dev.boze.client.nF;
import dev.boze.client.p5;
import dev.boze.client.q7;
import dev.boze.client.qD;
import dev.boze.client.qE;
import dev.boze.client.qM;
import dev.boze.client.qU;
import dev.boze.client.qg_;
import dev.boze.client.qh_;
import dev.boze.client.qi_;
import dev.boze.client.qs_;
import dev.boze.client.vZ;
import dev.boze.client.wA;
import it.unimi.dsi.fastutil.Stack;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.lang.invoke.LambdaMetafactory;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LevelTargetBundle;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.BlockOutlineRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4fc;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={LevelRenderer.class})
public abstract class WorldRendererMixin
implements IWorldRenderer {
    @Shadow
    @Final
    private LevelTargetBundle targets;
    @Shadow
    @Final
    private EntityRenderDispatcher entityRenderDispatcher;
    @Unique
    private FeatureRenderDispatcher renderDispatcher;
    @Unique
    private RenderTarget normalChamsFramebuffer;
    @Unique
    private SubmitNodeStorage normalChamsQueue;
    @Unique
    private FeatureRenderDispatcher normalChamsDispatcher;
    @Unique
    private boolean normalChamsHasContent;
    @Unique
    private Stack framebufferHandles;
    private static final long a = 18765588613547L;

    @Inject(method={"render"}, at={@At(value="HEAD")})
    private void render$HEAD(GraphicsResourceAllocator graphicsResourceAllocator, DeltaTracker deltaTracker, boolean bl, CameraRenderState cameraRenderState, Matrix4fc matrix4fc, GpuBufferSlice gpuBufferSlice, Vector4f vector4f, boolean bl2, CallbackInfo callbackInfo) {
        long l = a ^ 0x2BCBEB58906DL;
        long l10 = l ^ 0x710FAA1F1D5DL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        qM.b(objectArray);
    }

    @Inject(method={"render"}, at={@At(value="RETURN")})
    private void render$RETURN(GraphicsResourceAllocator graphicsResourceAllocator, DeltaTracker deltaTracker, boolean bl, CameraRenderState cameraRenderState, Matrix4fc matrix4fc, GpuBufferSlice gpuBufferSlice, Vector4f vector4f, boolean bl2, CallbackInfo callbackInfo) {
        long l;
        long l10 = l = a ^ 0x33A99069992CL;
        long l11 = l10 ^ 0x19CC4E1CC6E2L;
        long l12 = l10 ^ 0x46A588C62501L;
        long l13 = l10 ^ 0x71C9CA0CC77CL;
        try {
            if (!RenderSystem.isOnRenderThread()) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw WorldRendererMixin.a((Throwable)matchException);
        }
        try {
            Boze.d.post(gP.a(new Object[]{Float.valueOf(deltaTracker.getGameTimeDeltaPartialTick(true))}));
            if (this.normalChamsHasContent) {
                this.normalChamsHasContent = false;
                qh_.a = true;
                Object[] objectArray = new Object[5];
                objectArray[4] = qD.a;
                objectArray[3] = qg_.I;
                objectArray[2] = null;
                objectArray[1] = l12;
                objectArray[0] = Minecraft.getInstance().gameRenderer.mainRenderTarget().getColorTextureView();
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = qE.d.writeUniform(new vZ(Minecraft.getInstance().getWindow().getWidth(), Minecraft.getInstance().getWindow().getHeight()));
                objectArray2[0] = "SizeUBO";
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
                objectArray3[2] = l13;
                objectArray3[1] = this.normalChamsFramebuffer.getColorTextureView();
                objectArray3[0] = "u_Texture";
                Object[] objectArray4 = new Object[4];
                objectArray4[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
                objectArray4[2] = l13;
                objectArray4[1] = this.normalChamsFramebuffer.getDepthTextureView();
                objectArray4[0] = "u_Depth";
                Object[] objectArray5 = new Object[4];
                objectArray5[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
                objectArray5[2] = l13;
                objectArray5[1] = Minecraft.getInstance().gameRenderer.mainRenderTarget().getDepthTextureView();
                objectArray5[0] = "u_WorldDepth";
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l11;
                qi_.c(objectArray).e(objectArray2).f(objectArray3).f(objectArray4).f(objectArray5).a(objectArray6);
                qh_.a = false;
            }
        }
        catch (MatchException matchException) {
            throw WorldRendererMixin.a((Throwable)matchException);
        }
    }

    @Inject(method={"submitHitOutline"}, at={@At(value="HEAD")}, cancellable=true)
    private void onDrawBlockOutline(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, RenderType renderType, BlockOutlineRenderState blockOutlineRenderState, int n, float f, boolean bl, CallbackInfo callbackInfo) {
        long l = a ^ 0x3D926ECEB30BL;
        try {
            if (nB.x.m(new Object[0])) {
                callbackInfo.cancel();
            }
        }
        catch (MatchException matchException) {
            throw WorldRendererMixin.a((Throwable)matchException);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"submitEntities"}, at={@At(value="TAIL")})
    private void onPushEntityRenders(PoseStack poseStack, LevelRenderState levelRenderState, SubmitNodeCollector submitNodeCollector, CallbackInfo callbackInfo) {
        block67: {
            boolean bl;
            EntityRenderer<?, EntityRenderState> entityRenderer;
            Object object;
            Entity entity;
            boolean bl2;
            Vec3 vec3;
            long l;
            long l10;
            block68: {
                block63: {
                    Object object2;
                    Vec3 vec32;
                    long l11;
                    long l12;
                    long l13;
                    block64: {
                        long l14;
                        long l15 = l14 = a ^ 0x4324E4F4E264L;
                        l10 = l15 ^ 0x6D84B9EFF7AAL;
                        l13 = l15 ^ 0x32DEB89EC9D3L;
                        long l16 = l15 ^ 0x22FF4026A0ADL;
                        l12 = l15 ^ 0x2DF1510F00B6L;
                        l11 = l15 ^ 0x59690E0DACF9L;
                        l = l15 ^ 0x32A2728D6CD1L;
                        try {
                            if (this.renderDispatcher == null) {
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l10;
                                this.renderDispatcher = new FeatureRenderDispatcher(p5.a(objectArray), Minecraft.getInstance().getModelManager(), Minecraft.getInstance().getAtlasManager(), Minecraft.getInstance().font, Minecraft.getInstance().gameRenderer.gameRenderState());
                            }
                        }
                        catch (Throwable throwable) {
                            throw WorldRendererMixin.a((Throwable)throwable);
                        }
                        try {
                            if (!nF.x.m(new Object[0])) {
                                return;
                            }
                        }
                        catch (Throwable throwable) {
                            throw WorldRendererMixin.a((Throwable)throwable);
                        }
                        vec3 = levelRenderState.cameraRenderState.pos;
                        try {
                            if (nF.x.z.a() == c8.Normal) break block63;
                            qM.m = true;
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l16;
                            if (!nF.x.b(objectArray)) break block64;
                        }
                        catch (Throwable throwable) {
                            throw WorldRendererMixin.a((Throwable)throwable);
                        }
                        this.boze$setEntityFramebuffer(qM.b.a);
                        bl2 = true;
                        for (EntityRenderState entityRenderState : levelRenderState.entityRenderStates) {
                            entity = ((IEntityRenderState)((Object)entityRenderState)).boze$getEntity();
                            try {
                                if (entity == null) {
                                    continue;
                                }
                            }
                            catch (Throwable throwable) {
                                throw WorldRendererMixin.a((Throwable)throwable);
                            }
                            try {
                                Object[] objectArray = new Object[2];
                                objectArray[1] = entity;
                                objectArray[0] = l;
                                if (!nF.x.i(objectArray)) {
                                    continue;
                                }
                            }
                            catch (Throwable throwable) {
                                throw WorldRendererMixin.a((Throwable)throwable);
                            }
                            Object[] objectArray = new Object[2];
                            objectArray[1] = entity;
                            objectArray[0] = l13;
                            object = nF.x.a(objectArray);
                            if (object == null) continue;
                            try {
                                if (!(object instanceof qs_)) {
                                    continue;
                                }
                            }
                            catch (Throwable throwable) {
                                throw WorldRendererMixin.a((Throwable)throwable);
                            }
                            wA.a.b(new Object[]{object});
                            wA.a.c(new Object[]{Float.valueOf(0.0f)});
                            entityRenderer = this.entityRenderDispatcher.getRenderer(entityRenderState);
                            vec32 = entityRenderer.getRenderOffset(entityRenderState);
                            poseStack.pushPose();
                            poseStack.translate(entityRenderState.x - vec3.x + vec32.x, entityRenderState.y - vec3.y + vec32.y, entityRenderState.z - vec3.z + vec32.z);
                            entityRenderer.submit(entityRenderState, poseStack, wA.a, levelRenderState.cameraRenderState);
                            poseStack.popPose();
                            bl2 = false;
                        }
                        if (!bl2) {
                            object2 = this.renderDispatcher.prepareFrame(wA.a);
                            try {
                                ((FeatureRenderDispatcher.PreparedFrame)object2).executeOutline();
                            }
                            finally {
                                if (object2 != null) {
                                    ((FeatureRenderDispatcher.PreparedFrame)object2).close();
                                }
                            }
                        }
                        this.boze$restoreEntityFramebuffer();
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l12;
                    if (nF.x.a(objectArray)) {
                        this.boze$setEntityFramebuffer(qM.a.a);
                        bl2 = true;
                        for (EntityRenderState entityRenderState : levelRenderState.entityRenderStates) {
                            entity = ((IEntityRenderState)((Object)entityRenderState)).boze$getEntity();
                            try {
                                if (entity == null) {
                                    continue;
                                }
                            }
                            catch (Throwable throwable) {
                                throw WorldRendererMixin.a((Throwable)throwable);
                            }
                            try {
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = entity;
                                objectArray2[0] = l;
                                if (!nF.x.i(objectArray2)) {
                                    continue;
                                }
                            }
                            catch (Throwable throwable) {
                                throw WorldRendererMixin.a((Throwable)throwable);
                            }
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = entity;
                            objectArray3[0] = l13;
                            object = nF.x.a(objectArray3);
                            if (object == null) continue;
                            try {
                                if (object instanceof qs_) {
                                    continue;
                                }
                            }
                            catch (Throwable throwable) {
                                throw WorldRendererMixin.a((Throwable)throwable);
                            }
                            wA.a.b(new Object[]{object});
                            Object[] objectArray4 = new Object[2];
                            objectArray4[1] = entity;
                            objectArray4[0] = l11;
                            wA.a.c(new Object[]{Float.valueOf(nF.x.c(objectArray4))});
                            entityRenderer = this.entityRenderDispatcher.getRenderer(entityRenderState);
                            vec32 = entityRenderer.getRenderOffset(entityRenderState);
                            poseStack.pushPose();
                            poseStack.translate(entityRenderState.x - vec3.x + vec32.x, entityRenderState.y - vec3.y + vec32.y, entityRenderState.z - vec3.z + vec32.z);
                            entityRenderer.submit(entityRenderState, poseStack, wA.a, levelRenderState.cameraRenderState);
                            poseStack.popPose();
                            bl2 = false;
                        }
                        if (!bl2) {
                            object2 = this.renderDispatcher.prepareFrame(wA.a);
                            try {
                                ((FeatureRenderDispatcher.PreparedFrame)object2).executeOutline();
                            }
                            finally {
                                if (object2 != null) {
                                    ((FeatureRenderDispatcher.PreparedFrame)object2).close();
                                }
                            }
                        }
                        this.boze$restoreEntityFramebuffer();
                    }
                    qM.m = false;
                }
                try {
                    if (nF.x.z.a() == c8.Shader) break block67;
                }
                catch (Throwable throwable) {
                    try {
                        throw WorldRendererMixin.a((Throwable)throwable);
                    }
                    catch (Throwable throwable2) {
                        throw WorldRendererMixin.a((Throwable)throwable2);
                    }
                }
                {
                    if (this.normalChamsFramebuffer != null) break block68;
                }
                this.normalChamsFramebuffer = new TextureTarget("Normal Chams", Minecraft.getInstance().getWindow().getWidth(), Minecraft.getInstance().getWindow().getHeight(), true, GpuFormat.RGBA8_UNORM);
            }
            try {
                if (this.normalChamsDispatcher == null) {
                    this.normalChamsQueue = new SubmitNodeStorage();
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    this.normalChamsDispatcher = new FeatureRenderDispatcher(p5.a(objectArray), Minecraft.getInstance().getModelManager(), Minecraft.getInstance().getAtlasManager(), Minecraft.getInstance().font, Minecraft.getInstance().gameRenderer.gameRenderState());
                }
            }
            catch (Throwable throwable) {
                throw WorldRendererMixin.a((Throwable)throwable);
            }
            RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Normal Chams Clear", this.normalChamsFramebuffer.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f)), this.normalChamsFramebuffer.getDepthTextureView(), OptionalDouble.of(0.0)).close();
            qM.m = true;
            nF.y = true;
            RenderSystem.outputColorTextureOverride = this.normalChamsFramebuffer.getColorTextureView();
            RenderSystem.outputDepthTextureOverride = this.normalChamsFramebuffer.getDepthTextureView();
            bl2 = true;
            for (EntityRenderState entityRenderState : levelRenderState.entityRenderStates) {
                entity = ((IEntityRenderState)((Object)entityRenderState)).boze$getEntity();
                try {
                    if (entity == null) {
                        continue;
                    }
                }
                catch (Throwable throwable) {
                    throw WorldRendererMixin.a((Throwable)throwable);
                }
                try {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = entity;
                    objectArray[0] = l;
                    if (!nF.x.i(objectArray)) {
                        continue;
                    }
                }
                catch (Throwable throwable) {
                    throw WorldRendererMixin.a((Throwable)throwable);
                }
                object = this.entityRenderDispatcher.getRenderer(entityRenderState);
                entityRenderer = ((EntityRenderer)object).getRenderOffset(entityRenderState);
                poseStack.pushPose();
                poseStack.translate(entityRenderState.x - vec3.x + ((Vec3)((Object)entityRenderer)).x, entityRenderState.y - vec3.y + ((Vec3)((Object)entityRenderer)).y, entityRenderState.z - vec3.z + ((Vec3)((Object)entityRenderer)).z);
                ((EntityRenderer)object).submit(entityRenderState, poseStack, this.normalChamsQueue, levelRenderState.cameraRenderState);
                poseStack.popPose();
                bl2 = false;
            }
            try {
                if (!bl2) {
                    this.normalChamsDispatcher.renderAllFeatures(this.normalChamsQueue);
                }
            }
            catch (Throwable throwable) {
                throw WorldRendererMixin.a((Throwable)throwable);
            }
            try {
                RenderSystem.outputColorTextureOverride = null;
                RenderSystem.outputDepthTextureOverride = null;
                nF.y = false;
                qM.m = false;
                WorldRendererMixin worldRendererMixin = this;
                bl = !bl2;
            }
            catch (Throwable throwable) {
                throw WorldRendererMixin.a((Throwable)throwable);
            }
            worldRendererMixin.normalChamsHasContent = bl;
        }
    }

    @Inject(method={"lambda$addMainPass$0"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;executeOutline()V", shift=At.Shift.AFTER)})
    private void method_62214$draw(CallbackInfo callbackInfo) {
        long l = a ^ 0x11EAE9812767L;
        long l10 = l ^ 0x4C4276C99AA2L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        qM.c(objectArray);
    }

    @Inject(method={"resize"}, at={@At(value="HEAD")})
    private void onResized(int n, int n10, CallbackInfo callbackInfo) {
        long l;
        long l10 = l = a ^ 0x332A965038CCL;
        long l11 = l10 ^ 0x2E631E119126L;
        long l12 = l10 ^ 0x76F527888067L;
        long l13 = l10 ^ 0x254297DC7074L;
        try {
            Object[] objectArray = new Object[3];
            objectArray[2] = n10;
            objectArray[1] = l13;
            objectArray[0] = n;
            qU.f(objectArray);
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = n10;
            objectArray2[1] = l11;
            objectArray2[0] = n;
            q7.w(objectArray2);
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = n10;
            objectArray3[1] = n;
            objectArray3[0] = l12;
            qM.f(objectArray3);
            if (this.normalChamsFramebuffer != null) {
                this.normalChamsFramebuffer.resize(n, n10);
            }
        }
        catch (MatchException matchException) {
            throw WorldRendererMixin.a((Throwable)matchException);
        }
    }

    @Inject(method={"<init>"}, at={@At(value="TAIL")})
    private void init$IWorldRenderer(CallbackInfo callbackInfo) {
        this.framebufferHandles = new ObjectArrayList();
    }

    @Override
    public void boze$setEntityFramebuffer(RenderTarget renderTarget) {
        this.framebufferHandles.push(this.targets.entityOutline);
        // pseudo: this.targets.entityOutline = (ResourceHandle<RenderTarget>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$boze$setEntityFramebuffer$0(com.mojang.blaze3d.pipeline.RenderTarget ), ()Lcom/mojang/blaze3d/pipeline/RenderTarget;)((RenderTarget)renderTarget);
    }

    @Override
    public void boze$restoreEntityFramebuffer() {
        this.targets.entityOutline = (ResourceHandle)this.framebufferHandles.pop();
    }
}

