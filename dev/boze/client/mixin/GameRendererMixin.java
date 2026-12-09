/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.Boze;
import dev.boze.client.dj_;
import dev.boze.client.gS;
import dev.boze.client.gT;
import dev.boze.client.mixininterfaces.IWorldRenderer;
import dev.boze.client.ms_;
import dev.boze.client.n6;
import dev.boze.client.nF;
import dev.boze.client.nJ;
import dev.boze.client.nN;
import dev.boze.client.ob_;
import dev.boze.client.p5;
import dev.boze.client.qM;
import dev.boze.client.qU;
import dev.boze.client.qX;
import dev.boze.client.qb_;
import dev.boze.client.qf_;
import dev.boze.client.qh_;
import dev.boze.client.qj_;
import dev.boze.client.qk_;
import dev.boze.client.r1;
import dev.boze.client.tV;
import dev.boze.client.uq_;
import dev.boze.client.wA;
import dev.boze.client.wl;
import dev.boze.client.wn;
import dev.boze.client.wo;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.ClientAvatarState;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.render.pip.PictureInPictureRenderer;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.ProjectionMatrixBuffer;
import net.minecraft.client.renderer.RenderBuffers;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.client.renderer.state.GameRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.scores.DisplaySlot;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={GameRenderer.class}, priority=1500)
public abstract class GameRendererMixin {
    @Shadow
    @Final
    private Minecraft minecraft;
    @Shadow
    @Final
    private Camera mainCamera;
    @Shadow
    @Final
    private RenderBuffers renderBuffers;
    @Shadow
    @Final
    public ItemInHandRenderer itemInHandRenderer;
    @Shadow
    @Final
    private GuiRenderer guiRenderer;
    @Shadow
    @Final
    private FogRenderer fogRenderer;
    @Unique
    private qk_ renderer;
    @Unique
    private PoseStack matrices = new PoseStack();
    @Unique
    private FeatureRenderDispatcher handChamsRenderDispatcher;
    private static final long a = 76632846051879L;

    @Shadow
    public abstract void resetData();

    @Shadow
    public abstract void bobHurt(CameraRenderState var1, PoseStack var2);

    @Shadow
    public abstract void bobView(CameraRenderState var1, PoseStack var2);

    @Shadow
    public abstract GameRenderState gameRenderState();

    @Inject(method={"bobHurt"}, at={@At(value="HEAD")}, cancellable=true)
    private void onTiltViewWhenHurt(CameraRenderState cameraRenderState, PoseStack poseStack, CallbackInfo callbackInfo) {
        long l = a ^ 0x174B1E9C9187L;
        long l10 = l ^ 0x7DA5F43BEBB5L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (ob_.M(objectArray)) {
                callbackInfo.cancel();
            }
        }
        catch (MatchException matchException) {
            throw GameRendererMixin.a((Throwable)matchException);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"displayItemActivation"}, at={@At(value="HEAD")}, cancellable=true)
    private void onShowFloatingItem(ItemStack itemStack, CallbackInfo callbackInfo) {
        long l = a ^ 0x43DAE0B96F30L;
        long l10 = l ^ 0x64AC6558CB24L;
        try {
            if (itemStack.getItem() != Items.TOTEM_OF_UNDYING) return;
        }
        catch (MatchException matchException) {
            try {
                throw GameRendererMixin.a((Throwable)matchException);
            }
            catch (MatchException matchException2) {
                throw GameRendererMixin.a((Throwable)matchException2);
            }
        }
        {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (!ob_.P(objectArray)) return;
        }
        callbackInfo.cancel();
    }

    @WrapOperation(method={"renderLevel"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/ProjectionMatrixBuffer;getBuffer(Lorg/joml/Matrix4f;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;", ordinal=0)})
    private GpuBufferSlice onGetBasicProjectionMatrix(ProjectionMatrixBuffer projectionMatrixBuffer, Matrix4f matrix4f, Operation operation) {
        long l = a ^ 0x304A85A837CBL;
        long l10 = l ^ 0x71FD5F2D7139L;
        CameraRenderState cameraRenderState = this.gameRenderState().levelRenderState.cameraRenderState;
        Object[] objectArray = new Object[2];
        objectArray[0] = projectionMatrixBuffer;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = l10;
        objectArray2[2] = Float.valueOf(cameraRenderState.depthFar);
        objectArray2[1] = cameraRenderState.projectionMatrix;
        objectArray2[0] = matrix4f;
        objectArray[1] = n6.x.a(objectArray2);
        return (GpuBufferSlice)operation.call(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"renderLevel"}, at={@At(value="INVOKE_STRING", target="Lnet/minecraft/util/profiling/ProfilerFiller;popPush(Ljava/lang/String;)V", args={"ldc=hand"})})
    private void renderLevel$hand(DeltaTracker deltaTracker, CallbackInfo callbackInfo, @Local(name={"modelViewMatrix"}) Matrix4fc matrix4fc, @Local(name={"worldPartialTicks"}) float f, @Local(name={"bobStack"}) PoseStack poseStack) {
        long l;
        long l10 = l = a ^ 0x409829F352FL;
        long l11 = l10 ^ 0x6EFFF66B3F37L;
        long l12 = l10 ^ 0x1DF6FB80D310L;
        long l13 = l10 ^ 0x394ED2C98159L;
        long l14 = l10 ^ 0x4AD9ABB041D7L;
        long l15 = l10 ^ 0x31D615616EA5L;
        long l16 = l10 ^ 0x1543CF6EC783L;
        long l17 = l10 ^ 0x7F96CDEE996L;
        long l18 = l10 ^ 0x7609F6F2865FL;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            if (!r1.a(objectArray)) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw GameRendererMixin.a((Throwable)matchException);
        }
        try {
            if (!RenderSystem.isOnRenderThread()) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw GameRendererMixin.a((Throwable)matchException);
        }
        Matrix4f matrix4f = new Matrix4f(matrix4fc);
        try {
            qh_.a = true;
            if (this.renderer == null) {
                this.renderer = new qk_(false, l15, true);
            }
        }
        catch (MatchException matchException) {
            throw GameRendererMixin.a((Throwable)matchException);
        }
        try {
            if (this.matrices == null) {
                this.matrices = new PoseStack();
            }
        }
        catch (MatchException matchException) {
            throw GameRendererMixin.a((Throwable)matchException);
        }
        Object[] objectArray = new Object[8];
        objectArray[7] = this.mainCamera.position().z;
        objectArray[6] = this.mainCamera.position().y;
        objectArray[5] = this.mainCamera.position().x;
        objectArray[4] = Float.valueOf(f);
        objectArray[3] = this.renderer;
        objectArray[2] = this.mainCamera;
        objectArray[1] = l17;
        objectArray[0] = poseStack;
        gT gT2 = gT.a(objectArray);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = matrix4f;
        objectArray2[1] = n6.x.b(new Object[0]);
        objectArray2[0] = l18;
        qh_.b(objectArray2);
        tV.a(new Object[]{matrix4f});
        RenderSystem.getModelViewStack().pushMatrix().mul(matrix4f);
        CameraRenderState cameraRenderState = this.gameRenderState().levelRenderState.cameraRenderState;
        try {
            this.matrices.pushPose();
            this.bobHurt(cameraRenderState, this.matrices);
            if (this.minecraft.options.bobView().get().booleanValue()) {
                this.bobView(cameraRenderState, this.matrices);
            }
        }
        catch (MatchException matchException) {
            throw GameRendererMixin.a((Throwable)matchException);
        }
        RenderSystem.getModelViewStack().mul(this.matrices.last().pose().invert());
        this.matrices.popPose();
        qX.c(new Object[0]);
        Boze.d.post(gT2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l16;
        objectArray3[0] = poseStack;
        this.renderer.c(objectArray3);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = poseStack;
        objectArray4[0] = l11;
        qX.d(objectArray4);
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = l14;
        objectArray5[1] = qM.a.a;
        objectArray5[0] = poseStack;
        qM.a.f.d(objectArray5);
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = l14;
        objectArray6[1] = qM.b.a;
        objectArray6[0] = poseStack;
        qM.b.f.d(objectArray6);
        RenderSystem.getModelViewStack().popMatrix();
        qh_.a = false;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l13;
        qM.d(objectArray7);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Inject(method={"renderLevel"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/GameRenderer;renderItemInHand(Lnet/minecraft/client/renderer/state/level/CameraRenderState;FLorg/joml/Matrix4fc;)V", shift=At.Shift.AFTER)})
    private void renderLevel$afterRenderHand(DeltaTracker var1_1, CallbackInfo var2_2, @Local(name={"modelViewMatrix"}) Matrix4fc var3_3, @Local(name={"worldPartialTicks"}) float var4_4) {
        block46: {
            block47: {
                block48: {
                    block45: {
                        v0 = var5_5 = GameRendererMixin.a ^ 116951192813101L;
                        var7_6 = v0 ^ 17999184119919L;
                        var9_7 = v0 ^ 98750938175861L;
                        var11_8 = v0 ^ 127142496196626L;
                        if (qM.p) break block45;
                        {
                            if (true) { // pseudo catch (Throwable v1)
                                throw GameRendererMixin.a((Throwable)v1);
                            }
                        }
                        try {
                            if (qM.q) break block45;
                            return;
                        }
                        catch (Throwable v2) {
                            throw GameRendererMixin.a((Throwable)v2);
                        }
                    }
                    try {
                        v3 = new Object[1];
                        v3[0] = var11_8;
                        if (!r1.a(v3)) {
                            return;
                        }
                    }
                    catch (Throwable v4) {
                        throw GameRendererMixin.a((Throwable)v4);
                    }
                    try {
                        if (!RenderSystem.isOnRenderThread()) {
                            return;
                        }
                    }
                    catch (Throwable v5) {
                        throw GameRendererMixin.a((Throwable)v5);
                    }
                    try {
                        if (nJ.x.m(new Object[0])) {
                            return;
                        }
                    }
                    catch (Throwable v6) {
                        throw GameRendererMixin.a((Throwable)v6);
                    }
                    var13_9 = new Matrix4f(var3_3);
                    try {
                        if (!this.minecraft.options.getCameraType().isFirstPerson()) {
                            return;
                        }
                    }
                    catch (Throwable v7) {
                        throw GameRendererMixin.a((Throwable)v7);
                    }
                    var15_10 = this.minecraft.getCameraEntity();
                    if (var15_10 instanceof LivingEntity) {
                        var14_11 = (LivingEntity)var15_10;
                        try {
                            if (var14_11.isSleeping()) {
                                return;
                            }
                        }
                        catch (Throwable v8) {
                            throw GameRendererMixin.a((Throwable)v8);
                        }
                    }
                    try {
                        if (this.minecraft.gui.hud.isHidden()) {
                            return;
                        }
                    }
                    catch (Throwable v9) {
                        throw GameRendererMixin.a((Throwable)v9);
                    }
                    try {
                        if (this.minecraft.gameMode.getPlayerMode() == GameType.SPECTATOR) {
                            return;
                        }
                    }
                    catch (Throwable v10) {
                        throw GameRendererMixin.a((Throwable)v10);
                    }
                    try {
                        v11 = qM.q != false ? qM.d : qM.c;
                    }
                    catch (Throwable v12) {
                        throw GameRendererMixin.a((Throwable)v12);
                    }
                    var14_11 = v11;
                    try {
                        if (this.handChamsRenderDispatcher == null) {
                            v13 = new Object[1];
                            v13[0] = var7_6;
                            this.handChamsRenderDispatcher = new FeatureRenderDispatcher(p5.a(v13), Minecraft.getInstance().getModelManager(), Minecraft.getInstance().getAtlasManager(), Minecraft.getInstance().font, Minecraft.getInstance().gameRenderer.gameRenderState());
                        }
                    }
                    catch (Throwable v14) {
                        throw GameRendererMixin.a((Throwable)v14);
                    }
                    var15_10 = new PoseStack();
                    var15_10.pushPose();
                    var15_10.mulPose(var13_9.invert(new Matrix4f()));
                    var16_12 = RenderSystem.getModelViewStack();
                    var16_12.pushMatrix().mul(var13_9);
                    var17_13 = this.gameRenderState().levelRenderState.cameraRenderState;
                    this.bobHurt(var17_13, (PoseStack)var15_10);
                    if (!this.minecraft.options.bobView().get().booleanValue()) break block46;
                    {
                        if (true) { // pseudo catch (Throwable v15)
                            throw GameRendererMixin.a((Throwable)v15);
                        }
                    }
                    try {
                        if (!nN.x.m(new Object[0])) break block47;
                        if (nN.x.M.a() == dj_.Off) break block47;
                    }
                    catch (Throwable v16) {
                        throw GameRendererMixin.a((Throwable)v16);
                    }
                    var18_14 /* !! */  = (dj_)nN.x.M.a();
                    try {
                        if (var18_14 /* !! */  != dj_.On) break block48;
                        this.boze$verticalOnlyBob((PoseStack)var15_10, var4_4);
                        break block46;
                    }
                    catch (Throwable v17) {
                        throw GameRendererMixin.a((Throwable)v17);
                    }
                }
                try {
                    if (var18_14 /* !! */  != dj_.Stay) { /* pseudo: GOTO lbl149 */ }
                    this.boze$stayBob((PoseStack)var15_10, var4_4);
                }
                catch (Throwable v18) {
                    throw GameRendererMixin.a((Throwable)v18);
                }
            }
            this.bobView(var17_13, (PoseStack)var15_10);
        }
        ((IWorldRenderer)this.minecraft.levelRenderer).boze$setEntityFramebuffer(var14_11.a);
        var18_14 /* !! */  = nF.x.ad.a((Object[])new Object[0]).b;
        wA.a.b(new Object[]{var18_14 /* !! */ });
        wA.a.c(new Object[]{Float.valueOf(0.0f)});
        qM.m = true;
        var19_15 = this.minecraft.getEntityRenderDispatcher().getPackedLightCoords(this.minecraft.player, var4_4);
        this.itemInHandRenderer.submitHandsWithItems(var4_4, (PoseStack)var15_10, wA.a, this.minecraft.player, var19_15);
        var20_16 = this.handChamsRenderDispatcher.prepareFrame(wA.a);
        try {
            var20_16.executeOutline();
        }
        finally {
            if (var20_16 != null) {
                var20_16.close();
            }
        }
        qM.m = false;
        ((IWorldRenderer)this.minecraft.levelRenderer).boze$restoreEntityFramebuffer();
        var16_12.popMatrix();
        var15_10.popPose();
        v19 = new Object[1];
        v19[0] = var9_7;
        qM.e(v19);
    }

    @Redirect(method={"renderLevel"}, at=@At(value="INVOKE", target="Lnet/minecraft/util/Mth;lerp(FFF)F", ordinal=0), require=0)
    private float onLerp(float f, float f5, float f10) {
        long l = a ^ 0x74427BDC97BL;
        long l10 = l ^ 0x1670B76A518DL;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (ob_.z(objectArray)) {
                return 0.0f;
            }
        }
        catch (MatchException matchException) {
            throw GameRendererMixin.a((Throwable)matchException);
        }
        return Mth.lerp(f, f5, f10);
    }

    @Inject(method={"renderLevel"}, at={@At(value="TAIL")})
    public void onRenderWorldTail(CallbackInfo callbackInfo) {
    }

    @ModifyArg(method={"<init>"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/gui/render/GuiRenderer;<init>(Lnet/minecraft/client/renderer/state/gui/GuiRenderState;Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher;Ljava/util/List;)V"))
    private List meteor$addSpecialRenderers(List arrayList) {
        arrayList = new ArrayList<wl>(arrayList);
        arrayList.add(new wl(this.minecraft.getAtlasManager()));
        return List.of(arrayList.toArray(new PictureInPictureRenderer[0]));
    }

    @Inject(method={"renderItemInHand"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderHand(CameraRenderState cameraRenderState, float f, Matrix4fc matrix4fc, CallbackInfo callbackInfo) {
        long l = a ^ 0x767D549A177L;
        long l10 = l ^ 0x4C2F37B710ACL;
        try {
            if (nJ.x.m(new Object[0])) {
                callbackInfo.cancel();
            }
        }
        catch (MatchException matchException) {
            throw GameRendererMixin.a((Throwable)matchException);
        }
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (nF.x.f(objectArray)) {
                callbackInfo.cancel();
            }
        }
        catch (MatchException matchException) {
            throw GameRendererMixin.a((Throwable)matchException);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @WrapOperation(method={"renderItemInHand"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/GameRenderer;bobView(Lnet/minecraft/client/renderer/state/level/CameraRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;)V")})
    private void renderHand$bobView(GameRenderer gameRenderer, CameraRenderState cameraRenderState, PoseStack poseStack, Operation operation, @Local(argsOnly=true) float f) {
        block6: {
            dj_ dj_2;
            block7: {
                long l = a ^ 0x7D7E875108FBL;
                try {
                    if (!nN.x.m(new Object[0]) || nN.x.M.a() == dj_.Off) break block6;
                }
                catch (MatchException matchException) {
                    throw GameRendererMixin.a((Throwable)matchException);
                }
                dj_2 = (dj_)nN.x.M.a();
                try {
                    if (dj_2 != dj_.On) break block7;
                    this.boze$verticalOnlyBob(poseStack, f);
                    return;
                }
                catch (MatchException matchException) {
                    throw GameRendererMixin.a((Throwable)matchException);
                }
            }
            try {
                if (dj_2 != dj_.Stay) return;
                this.boze$stayBob(poseStack, f);
                return;
            }
            catch (MatchException matchException) {
                throw GameRendererMixin.a((Throwable)matchException);
            }
        }
        operation.call(gameRenderer, cameraRenderState, poseStack);
    }

    @Unique
    private void boze$verticalOnlyBob(PoseStack poseStack, float f) {
        Object object = this.minecraft.getCameraEntity();
        if (object instanceof AbstractClientPlayer) {
            AbstractClientPlayer abstractClientPlayer = (AbstractClientPlayer)object;
            object = abstractClientPlayer.avatarState();
            float f5 = ((ClientAvatarState)object).getBackwardsInterpolatedWalkDistance(f);
            float f10 = ((ClientAvatarState)object).getInterpolatedBob(f);
            poseStack.translate(0.0f, -Math.abs(Mth.cos(f5 * (float)Math.PI) * f10), 0.0f);
        }
    }

    @Unique
    private void boze$stayBob(PoseStack poseStack, float f) {
        Object object = this.minecraft.getCameraEntity();
        if (object instanceof AbstractClientPlayer) {
            AbstractClientPlayer abstractClientPlayer = (AbstractClientPlayer)object;
            object = abstractClientPlayer.avatarState();
            float f5 = ((ClientAvatarState)object).getInterpolatedBob(f);
            poseStack.translate(0.0f, -f5 * 0.5f, 0.0f);
        }
    }

    @Inject(method={"render"}, at={@At(value="HEAD")})
    private void render$initNametagItems(DeltaTracker deltaTracker, boolean bl, CallbackInfo callbackInfo) {
        long l;
        long l10 = l = a ^ 0x514097B8ACE8L;
        long l11 = l10 ^ 0x35B9DEE487BEL;
        long l12 = l10 ^ 0x5888616DA21BL;
        Object[] objectArray = new Object[3];
        objectArray[2] = this.renderBuffers;
        objectArray[1] = this.minecraft;
        objectArray[0] = l12;
        qf_.a(objectArray);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l11;
        objectArray2[0] = this.minecraft;
        qf_.b(objectArray2);
    }

    @Inject(method={"render"}, at={@At(value="HEAD")})
    private void render$updateGradientFb(DeltaTracker deltaTracker, boolean bl, CallbackInfo callbackInfo) {
        long l = a ^ 0x69CCE9B42998L;
        long l10 = l ^ 0x2B063296DA8DL;
        try {
            if (!qj_.k) {
                qj_.a(new Object[0]);
            }
        }
        catch (MatchException matchException) {
            throw GameRendererMixin.a((Throwable)matchException);
        }
        qh_.a(new Object[0]);
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        qU.b(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"render"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/render/GuiRenderer;render()V")})
    private void render$flushNametagItems(DeltaTracker deltaTracker, boolean bl, CallbackInfo callbackInfo) {
        long l;
        block8: {
            long l10;
            block9: {
                long l11;
                long l12 = l11 = a ^ 0x63B6E6F1FFA2L;
                l = l12 ^ 0x15FEA3797767L;
                l10 = l12 ^ 0x1C7336970112L;
                try {
                    if (this.minecraft.level == null) break block8;
                }
                catch (MatchException matchException) {
                    try {
                        throw GameRendererMixin.a((Throwable)matchException);
                    }
                    catch (MatchException matchException2) {
                        try {
                            throw GameRendererMixin.a((Throwable)matchException2);
                        }
                        catch (MatchException matchException3) {
                            throw GameRendererMixin.a((Throwable)matchException3);
                        }
                    }
                }
                {
                    if (this.minecraft.gui.overlay() != null) break block8;
                    if (qj_.k) break block9;
                }
                qj_.a(new Object[0]);
            }
            int n = (int)this.minecraft.mouseHandler.getScaledXPos(this.minecraft.getWindow());
            int n10 = (int)this.minecraft.mouseHandler.getScaledYPos(this.minecraft.getWindow());
            GuiGraphicsExtractor guiGraphicsExtractor = new GuiGraphicsExtractor(this.minecraft, this.gameRenderState().guiRenderState, n, n10);
            qh_.a(new Object[0]);
            guiGraphicsExtractor.nextStratum();
            Object[] objectArray = new Object[5];
            objectArray[4] = Float.valueOf(deltaTracker.getGameTimeDeltaPartialTick(true));
            objectArray[3] = l10;
            objectArray[2] = guiGraphicsExtractor.guiHeight();
            objectArray[1] = guiGraphicsExtractor.guiWidth();
            objectArray[0] = guiGraphicsExtractor;
            Boze.d.post(gS.a(objectArray));
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = this.fogRenderer.getBuffer(FogRenderer.FogMode.NONE);
        objectArray[0] = l;
        qf_.c(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"render"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/render/GuiRenderer;render()V", shift=At.Shift.AFTER)})
    private void render$render(DeltaTracker deltaTracker, boolean bl, CallbackInfo callbackInfo) {
        long l;
        long l10;
        block37: {
            GuiGraphicsExtractor guiGraphicsExtractor;
            long l11;
            block36: {
                long l12;
                long l13 = l12 = a ^ 0x6175E645131BL;
                l11 = l13 ^ 0x4086C0F60CBAL;
                long l14 = l13 ^ 0x12A77DD7F56CL;
                l10 = l13 ^ 0x6D0048E6887CL;
                l = l13 ^ 0x2F4F70BB22DBL;
                int n = (int)this.minecraft.mouseHandler.getScaledXPos(this.minecraft.getWindow());
                int n10 = (int)this.minecraft.mouseHandler.getScaledYPos(this.minecraft.getWindow());
                guiGraphicsExtractor = new GuiGraphicsExtractor(this.minecraft, this.gameRenderState().guiRenderState, n, n10);
                try {
                    if (!bl) break block36;
                }
                catch (MatchException matchException) {
                    try {
                        throw GameRendererMixin.a((Throwable)matchException);
                    }
                    catch (MatchException matchException2) {
                        try {
                            throw GameRendererMixin.a((Throwable)matchException2);
                        }
                        catch (MatchException matchException3) {
                            try {
                                throw GameRendererMixin.a((Throwable)matchException3);
                            }
                            catch (MatchException matchException4) {
                                try {
                                    throw GameRendererMixin.a((Throwable)matchException4);
                                }
                                catch (MatchException matchException5) {
                                    throw GameRendererMixin.a((Throwable)matchException5);
                                }
                            }
                        }
                    }
                }
                if (this.minecraft.level != null && this.minecraft.isGameLoadFinished() && this.minecraft.gui.overlay() == null) {
                    if (!qj_.k) {
                        qj_.a(new Object[0]);
                    }
                    qh_.a(new Object[0]);
                    guiGraphicsExtractor.nextStratum();
                    Object[] objectArray = new Object[2];
                    objectArray[1] = guiGraphicsExtractor;
                    objectArray[0] = l14;
                    qb_.a(objectArray);
                    guiGraphicsExtractor.nextStratum();
                    qh_.a(new Object[0]);
                    this.boze$extractTabListOverlay(guiGraphicsExtractor);
                    this.boze$extractChatOverlay(guiGraphicsExtractor, n, n10, deltaTracker.getGameTimeDeltaPartialTick(false));
                    this.guiRenderer.render();
                }
            }
            try {
                if (!bl) break block37;
            }
            catch (MatchException matchException) {
                try {
                    throw GameRendererMixin.a((Throwable)matchException);
                }
                catch (MatchException matchException6) {
                    try {
                        throw GameRendererMixin.a((Throwable)matchException6);
                    }
                    catch (MatchException matchException7) {
                        try {
                            throw GameRendererMixin.a((Throwable)matchException7);
                        }
                        catch (MatchException matchException8) {
                            try {
                                throw GameRendererMixin.a((Throwable)matchException8);
                            }
                            catch (MatchException matchException9) {
                                throw GameRendererMixin.a((Throwable)matchException9);
                            }
                        }
                    }
                }
            }
            if (this.minecraft.level != null && this.minecraft.isGameLoadFinished() && this.minecraft.gui.overlay() == null) {
                if (!qj_.k) {
                    qj_.a(new Object[0]);
                }
                qh_.a(new Object[0]);
                guiGraphicsExtractor.nextStratum();
                Object[] objectArray = new Object[1];
                objectArray[0] = l11;
                uq_.c(objectArray);
            }
        }
        try {
            if (this.minecraft.gui.screen() instanceof wo) {
                Object[] objectArray = new Object[2];
                objectArray[1] = l;
                objectArray[0] = Float.valueOf(deltaTracker.getGameTimeDeltaPartialTick(false));
                wo.j.h(objectArray);
            }
        }
        catch (MatchException matchException) {
            throw GameRendererMixin.a((Throwable)matchException);
        }
        Screen screen = this.minecraft.gui.screen();
        if (screen instanceof wn) {
            wn wn2 = (wn)screen;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = Float.valueOf(deltaTracker.getGameTimeDeltaPartialTick(false));
            wn2.a(objectArray);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Unique
    private void boze$extractTabListOverlay(GuiGraphicsExtractor var1_1) {
        block26: {
            var2_2 = GameRendererMixin.a ^ 128518440314150L;
            try {
                if (this.minecraft.player == null) return;
            }
            catch (MatchException v0) {
                try {
                    throw GameRendererMixin.a((Throwable)v0);
                }
                catch (MatchException v1) {
                    try {
                        throw GameRendererMixin.a((Throwable)v1);
                    }
                    catch (MatchException v2) {
                        throw GameRendererMixin.a((Throwable)v2);
                    }
                }
            }
            {
                if (this.minecraft.level == null) return;
                if (!this.minecraft.gui.hud.isHidden()) break block26;
                return;
            }
        }
        var4_3 = this.minecraft.level.getScoreboard();
        var5_4 = var4_3.getDisplayObjective(DisplaySlot.LIST);
        try {
            if (this.minecraft.options.keyPlayerList.isDown()) {
            }
            // pseudo: GOTO lbl_1000
        }
        catch (MatchException v3) {
            try {
                throw GameRendererMixin.a((Throwable)v3);
            }
            catch (MatchException v4) {
                try {
                    throw GameRendererMixin.a((Throwable)v4);
                }
                catch (MatchException v5) {
                    try {
                        throw GameRendererMixin.a((Throwable)v5);
                    }
                    catch (MatchException v6) {
                        throw GameRendererMixin.a((Throwable)v6);
                    }
                }
            }
        }
        if (!this.minecraft.isLocalServer() || this.minecraft.player.connection.getListedOnlinePlayers().size() > 1 || var5_4 != null) {
            v7 = true;
        } else lbl_1000:
        // 2 sources

        {
            v7 = false;
        }
        var6_5 = v7;
        try {
            if (!var6_5) {
                return;
            }
        }
        catch (MatchException v8) {
            throw GameRendererMixin.a((Throwable)v8);
        }
        var1_1.nextStratum();
        this.minecraft.gui.hud.getTabList().setVisible(true);
        var7_6 = var1_1.guiWidth();
        if (ms_.x.m(new Object[0])) {
            var7_6 = (int)((float)var7_6 / ms_.x.A.a(new Object[0]).floatValue());
        }
        this.minecraft.gui.hud.getTabList().extractRenderState(var1_1, var7_6, var4_3, var5_4);
    }

    @Unique
    private void boze$extractChatOverlay(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n10, float f) {
        if (this.minecraft.player == null) {
            return;
        }
        Screen screen = this.minecraft.gui.screen();
        if (screen instanceof ChatScreen) {
            ChatScreen chatScreen = (ChatScreen)screen;
            guiGraphicsExtractor.nextStratum();
            chatScreen.extractRenderState(guiGraphicsExtractor, n, n10, f);
            guiGraphicsExtractor.extractDeferredElements(n, n10, f);
        } else if (!this.minecraft.gui.hud.isHidden() && !this.minecraft.gui.hud.getChat().isChatFocused()) {
            guiGraphicsExtractor.nextStratum();
            this.minecraft.gui.hud.getChat().extractRenderState(guiGraphicsExtractor, this.minecraft.gui.hud.getFont(), this.minecraft.gui.hud.getGuiTicks(), n, n10, ChatComponent.DisplayMode.BACKGROUND, false);
        }
    }
}

