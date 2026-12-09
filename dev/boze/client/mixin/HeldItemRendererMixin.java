/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.boze.client.n5;
import dev.boze.client.nK;
import dev.boze.client.nN;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.joml.Quaternionfc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(value={ItemInHandRenderer.class})
public class HeldItemRendererMixin {
    @Shadow
    @Final
    private Minecraft minecraft;
    @Shadow
    private ItemStack mainHandItem;
    @Shadow
    private ItemStack offHandItem;
    @Unique
    private InteractionHand boze$currentHand = InteractionHand.MAIN_HAND;
    @Unique
    private float boze$currentTickProgress = 0.0f;
    private static final long a = 103452771585922L;
    private static final Map d = new HashMap(13);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"applyItemArmAttackTransform"}, at={@At(value="HEAD")}, cancellable=true)
    private void onApplySwingOffset(PoseStack poseStack, HumanoidArm humanoidArm, float f, CallbackInfo callbackInfo) {
        block13: {
            int n;
            block15: {
                float f5;
                block14: {
                    long l = a ^ 0x18CE3AB5F9E0L;
                    try {
                        if (!nN.x.m(new Object[0])) break block13;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException2) {
                            throw new RuntimeException(matchException2);
                        }
                    }
                    {
                        callbackInfo.cancel();
                        n = humanoidArm == HumanoidArm.RIGHT ? 1 : -1;
                    }
                    f5 = Mth.sin(f * f * (float)Math.PI);
                    try {
                        if (!nN.x.K.a().booleanValue()) break block14;
                        poseStack.mulPose(Axis.YP.rotationDegrees((float)n * 45.0f));
                        break block15;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                }
                poseStack.mulPose(Axis.YP.rotationDegrees((float)n * (45.0f + f5 * -20.0f)));
            }
            float f10 = Mth.sin(Mth.sqrt(f) * (float)Math.PI);
            try {
                if (!nN.x.L.a().booleanValue()) {
                    poseStack.mulPose(Axis.ZP.rotationDegrees((float)n * f10 * -20.0f));
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (!nN.x.J.a().booleanValue()) {
                    poseStack.mulPose(Axis.XP.rotationDegrees(f10 * -80.0f));
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            poseStack.mulPose(Axis.YP.rotationDegrees((float)n * -45.0f));
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Redirect(method={"submitHandsWithItems(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/player/LocalPlayer;I)V"}, at=@At(value="INVOKE", target="Lcom/mojang/blaze3d/vertex/PoseStack;mulPose(Lorg/joml/Quaternionfc;)V", ordinal=0))
    private void onItemSwayY(PoseStack poseStack, Quaternionfc quaternionfc) {
        block5: {
            long l = a ^ 0x5A47361E82BCL;
            try {
                if (!nN.x.m(new Object[0])) break block5;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (!nN.x.I.a().booleanValue()) break block5;
            return;
        }
        poseStack.mulPose(quaternionfc);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Redirect(method={"submitHandsWithItems(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/player/LocalPlayer;I)V"}, at=@At(value="INVOKE", target="Lcom/mojang/blaze3d/vertex/PoseStack;mulPose(Lorg/joml/Quaternionfc;)V", ordinal=1))
    private void onItemSwayX(PoseStack poseStack, Quaternionfc quaternionfc) {
        block5: {
            long l = a ^ 0x3DFFB30CF421L;
            try {
                if (!nN.x.m(new Object[0])) break block5;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (!nN.x.H.a().booleanValue()) break block5;
            return;
        }
        poseStack.mulPose(quaternionfc);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @ModifyArgs(method={"submitHandsWithItems(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/player/LocalPlayer;I)V"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/renderer/ItemInHandRenderer;submitArmWithItem(Lnet/minecraft/client/player/AbstractClientPlayer;FFLnet/minecraft/world/InteractionHand;FLnet/minecraft/world/item/ItemStack;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"))
    private void modifyRenderItem(Args args) {
        block10: {
            long l = a ^ 0xB19329F382DL;
            try {
                if (!nK.x.m(new Object[0])) break block10;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            {
                if (!nK.x.B.a().booleanValue()) break block10;
            }
            args.set(9, LightCoordsUtil.pack(15, 15));
        }
        try {
            if (!nN.x.m(new Object[0])) return;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException3) {
                throw new RuntimeException(matchException3);
            }
        }
        {
            if (nN.x.G.a() == false) return;
        }
        args.set(6, Float.valueOf(0.0f));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"tick"}, at={@At(value="TAIL")})
    private void onUpdateHeldItems(CallbackInfo callbackInfo) {
        long l = a ^ 0x3AF5395DA580L;
        try {
            if (!nN.x.m(new Object[0])) return;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        {
            if (nN.x.G.a() == false) return;
        }
        this.mainHandItem = this.minecraft.player.getMainHandItem();
        this.offHandItem = this.minecraft.player.getOffhandItem();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Redirect(method={"submitArmWithItem"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/player/AbstractClientPlayer;getMainArm()Lnet/minecraft/world/entity/HumanoidArm;"))
    private HumanoidArm onGetMainArm(AbstractClientPlayer abstractClientPlayer) {
        long l = a ^ 0x1C290497BA90L;
        try {
            if (!nN.x.m(new Object[0])) return abstractClientPlayer.getMainArm();
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        if (!nN.x.y.a().booleanValue()) return abstractClientPlayer.getMainArm();
        return abstractClientPlayer.getMainArm().getOpposite();
    }

    @Inject(method={"submitArmWithItem"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/ItemInHandRenderer;renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V")})
    private void onBeforeRenderItemModel(AbstractClientPlayer abstractClientPlayer, float f, float f5, InteractionHand interactionHand, float f10, ItemStack itemStack, float f11, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int n, CallbackInfo callbackInfo) {
        long l = a ^ 0x45BA65420403L;
        try {
            if (!n5.x.m(new Object[0])) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        this.applyViewModelSpin(poseStack, interactionHand, f);
    }

    @Inject(method={"renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"}, at={@At(value="HEAD")})
    private void onRenderItemHead(LivingEntity livingEntity, ItemStack itemStack, ItemDisplayContext itemDisplayContext, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int n, CallbackInfo callbackInfo) {
        long l = a ^ 0x720B18EA82E2L;
        try {
            if (!n5.x.m(new Object[0])) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        poseStack.pushPose();
        this.applyViewModelScale(poseStack, this.boze$currentHand);
    }

    @Inject(method={"renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"}, at={@At(value="RETURN")})
    private void onRenderItemReturn(LivingEntity livingEntity, ItemStack itemStack, ItemDisplayContext itemDisplayContext, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int n, CallbackInfo callbackInfo) {
        long l = a ^ 0x7555193CFF2DL;
        try {
            if (!n5.x.m(new Object[0])) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        poseStack.popPose();
    }

    @Inject(method={"renderPlayerArm"}, at={@At(value="INVOKE", target="Lcom/mojang/blaze3d/vertex/PoseStack;translate(FFF)V", ordinal=0, shift=At.Shift.AFTER)})
    private void onAfterArmPosition(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int n, float f, float f5, HumanoidArm humanoidArm, CallbackInfo callbackInfo) {
        long l = a ^ 0x5C8361D6809BL;
        try {
            if (!n5.x.m(new Object[0])) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        this.applyViewModelScale(poseStack, this.boze$currentHand);
        this.applyViewModelSpin(poseStack, this.boze$currentHand, this.boze$currentTickProgress);
    }

    @Unique
    private void applyViewModelScale(PoseStack poseStack, InteractionHand interactionHand) {
        if (n5.x.y.a().booleanValue()) {
            poseStack.scale(n5.x.P.a(new Object[0]).floatValue(), n5.x.Q.a(new Object[0]).floatValue(), n5.x.R.a(new Object[0]).floatValue());
        } else if (interactionHand == InteractionHand.MAIN_HAND && n5.x.S.a().booleanValue()) {
            poseStack.scale(n5.x.ai.a(new Object[0]).floatValue(), n5.x.aj.a(new Object[0]).floatValue(), n5.x.ak.a(new Object[0]).floatValue());
        } else if (interactionHand == InteractionHand.OFF_HAND && n5.x.al.a().booleanValue()) {
            poseStack.scale(n5.x.aB.a(new Object[0]).floatValue(), n5.x.aC.a(new Object[0]).floatValue(), n5.x.aD.a(new Object[0]).floatValue());
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Unique
    private void applyViewModelSpin(PoseStack poseStack, InteractionHand interactionHand, float f) {
        long l;
        block32: {
            long l10 = a ^ 0x6AB32C4BBD11L;
            l = l10 ^ 0x267BA27C232L;
            if (n5.x.y.a().booleanValue()) {
                float f5;
                float f10;
                float f11;
                block31: {
                    Object[] objectArray = new Object[4];
                    objectArray[3] = Float.valueOf(f);
                    objectArray[2] = l;
                    objectArray[1] = 0;
                    objectArray[0] = 0;
                    f11 = n5.x.J.a(new Object[0]).floatValue() + n5.x.b(objectArray);
                    Object[] objectArray2 = new Object[4];
                    objectArray2[3] = Float.valueOf(f);
                    objectArray2[2] = l;
                    objectArray2[1] = 1;
                    objectArray2[0] = 0;
                    f10 = n5.x.K.a(new Object[0]).floatValue() + n5.x.b(objectArray2);
                    Object[] objectArray3 = new Object[4];
                    objectArray3[3] = Float.valueOf(f);
                    objectArray3[2] = l;
                    objectArray3[1] = 2;
                    objectArray3[0] = 0;
                    f5 = n5.x.L.a(new Object[0]).floatValue() + n5.x.b(objectArray3);
                    try {
                        if (!n5.x.z.a().booleanValue() || interactionHand != InteractionHand.OFF_HAND) break block31;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    f10 = -f10;
                    f5 = -f5;
                }
                try {
                    if (f10 != 0.0f) {
                        poseStack.mulPose(Axis.YP.rotationDegrees(f10));
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    if (f11 != 0.0f) {
                        poseStack.mulPose(Axis.XP.rotationDegrees(f11));
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    if (f5 == 0.0f) return;
                    poseStack.mulPose(Axis.ZP.rotationDegrees(f5));
                    return;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            try {
                if (interactionHand != InteractionHand.MAIN_HAND || !n5.x.S.a().booleanValue()) break block32;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            Object[] objectArray = new Object[4];
            objectArray[3] = Float.valueOf(f);
            objectArray[2] = l;
            objectArray[1] = 0;
            objectArray[0] = 1;
            float f12 = n5.x.ac.a(new Object[0]).floatValue() + n5.x.b(objectArray);
            Object[] objectArray4 = new Object[4];
            objectArray4[3] = Float.valueOf(f);
            objectArray4[2] = l;
            objectArray4[1] = 1;
            objectArray4[0] = 1;
            float f13 = n5.x.ad.a(new Object[0]).floatValue() + n5.x.b(objectArray4);
            Object[] objectArray5 = new Object[4];
            objectArray5[3] = Float.valueOf(f);
            objectArray5[2] = l;
            objectArray5[1] = 2;
            objectArray5[0] = 1;
            float f14 = n5.x.ae.a(new Object[0]).floatValue() + n5.x.b(objectArray5);
            try {
                if (f13 != 0.0f) {
                    poseStack.mulPose(Axis.YP.rotationDegrees(f13));
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (f12 != 0.0f) {
                    poseStack.mulPose(Axis.XP.rotationDegrees(f12));
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (f14 == 0.0f) return;
                poseStack.mulPose(Axis.ZP.rotationDegrees(f14));
                return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        try {
            if (interactionHand != InteractionHand.OFF_HAND || !n5.x.al.a().booleanValue()) return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[4];
        objectArray[3] = Float.valueOf(f);
        objectArray[2] = l;
        objectArray[1] = 0;
        objectArray[0] = 2;
        float f15 = n5.x.av.a(new Object[0]).floatValue() + n5.x.b(objectArray);
        Object[] objectArray6 = new Object[4];
        objectArray6[3] = Float.valueOf(f);
        objectArray6[2] = l;
        objectArray6[1] = 1;
        objectArray6[0] = 2;
        float f16 = n5.x.aw.a(new Object[0]).floatValue() + n5.x.b(objectArray6);
        Object[] objectArray7 = new Object[4];
        objectArray7[3] = Float.valueOf(f);
        objectArray7[2] = l;
        objectArray7[1] = 2;
        objectArray7[0] = 2;
        float f17 = n5.x.ax.a(new Object[0]).floatValue() + n5.x.b(objectArray7);
        try {
            if (f16 != 0.0f) {
                poseStack.mulPose(Axis.YP.rotationDegrees(f16));
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (f15 != 0.0f) {
                poseStack.mulPose(Axis.XP.rotationDegrees(f15));
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (f17 == 0.0f) return;
            poseStack.mulPose(Axis.ZP.rotationDegrees(f17));
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Redirect(method={"submitArmWithItem"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/player/AbstractClientPlayer;isAutoSpinAttack()Z"))
    private boolean noTridentSpin(AbstractClientPlayer abstractClientPlayer) {
        long l = a ^ 0x6097525CA290L;
        try {
            if (!nN.x.m(new Object[0])) return abstractClientPlayer.isAutoSpinAttack();
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        if (!nN.x.F.a().booleanValue()) return abstractClientPlayer.isAutoSpinAttack();
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"submitArmWithItem"}, at={@At(value="HEAD")})
    private void onRenderFirstPersonItemPre(AbstractClientPlayer abstractClientPlayer, float f, float f5, InteractionHand interactionHand, float f10, ItemStack itemStack, float f11, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int n, CallbackInfo callbackInfo) {
        long l;
        block16: {
            block14: {
                float f12;
                block15: {
                    long l10 = a ^ 0x4BD333EB0CBAL;
                    l = l10 ^ 0x33A174B70750L;
                    try {
                        this.boze$currentHand = interactionHand;
                        this.boze$currentTickProgress = f;
                        if (!n5.x.m(new Object[0])) return;
                        poseStack.pushPose();
                        if (!n5.x.y.a().booleanValue()) break block14;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    f12 = n5.x.A.a(new Object[0]).floatValue();
                    try {
                        if (!n5.x.z.a().booleanValue() || interactionHand != InteractionHand.OFF_HAND) break block15;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    f12 = -f12;
                }
                poseStack.translate(f12, n5.x.B.a(new Object[0]).floatValue(), n5.x.C.a(new Object[0]).floatValue());
                Object[] objectArray = new Object[4];
                objectArray[3] = l;
                objectArray[2] = Float.valueOf(f);
                objectArray[1] = 1;
                objectArray[0] = 0;
                poseStack.mulPose(Axis.YP.rotationDegrees(n5.x.E.a(new Object[0]).floatValue() + n5.x.a(objectArray)));
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = l;
                objectArray2[2] = Float.valueOf(f);
                objectArray2[1] = 0;
                objectArray2[0] = 0;
                poseStack.mulPose(Axis.XP.rotationDegrees(n5.x.D.a(new Object[0]).floatValue() + n5.x.a(objectArray2)));
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = l;
                objectArray3[2] = Float.valueOf(f);
                objectArray3[1] = 2;
                objectArray3[0] = 0;
                poseStack.mulPose(Axis.ZP.rotationDegrees(n5.x.F.a(new Object[0]).floatValue() + n5.x.a(objectArray3)));
                return;
            }
            try {
                if (interactionHand != InteractionHand.MAIN_HAND) break block16;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            {
                if (!n5.x.S.a().booleanValue()) break block16;
            }
            poseStack.translate(n5.x.T.a(new Object[0]).floatValue(), n5.x.U.a(new Object[0]).floatValue(), n5.x.V.a(new Object[0]).floatValue());
            Object[] objectArray = new Object[4];
            objectArray[3] = l;
            objectArray[2] = Float.valueOf(f);
            objectArray[1] = 1;
            objectArray[0] = 1;
            poseStack.mulPose(Axis.YP.rotationDegrees(n5.x.X.a(new Object[0]).floatValue() + n5.x.a(objectArray)));
            Object[] objectArray4 = new Object[4];
            objectArray4[3] = l;
            objectArray4[2] = Float.valueOf(f);
            objectArray4[1] = 0;
            objectArray4[0] = 1;
            poseStack.mulPose(Axis.XP.rotationDegrees(n5.x.W.a(new Object[0]).floatValue() + n5.x.a(objectArray4)));
            Object[] objectArray5 = new Object[4];
            objectArray5[3] = l;
            objectArray5[2] = Float.valueOf(f);
            objectArray5[1] = 2;
            objectArray5[0] = 1;
            poseStack.mulPose(Axis.ZP.rotationDegrees(n5.x.Y.a(new Object[0]).floatValue() + n5.x.a(objectArray5)));
            return;
        }
        try {
            if (interactionHand != InteractionHand.OFF_HAND) return;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException3) {
                throw new RuntimeException(matchException3);
            }
        }
        {
            if (n5.x.al.a() == false) return;
        }
        poseStack.translate(n5.x.am.a(new Object[0]).floatValue(), n5.x.an.a(new Object[0]).floatValue(), n5.x.ao.a(new Object[0]).floatValue());
        Object[] objectArray = new Object[4];
        objectArray[3] = l;
        objectArray[2] = Float.valueOf(f);
        objectArray[1] = 1;
        objectArray[0] = 2;
        poseStack.mulPose(Axis.YP.rotationDegrees(n5.x.aq.a(new Object[0]).floatValue() + n5.x.a(objectArray)));
        Object[] objectArray6 = new Object[4];
        objectArray6[3] = l;
        objectArray6[2] = Float.valueOf(f);
        objectArray6[1] = 0;
        objectArray6[0] = 2;
        poseStack.mulPose(Axis.XP.rotationDegrees(n5.x.ap.a(new Object[0]).floatValue() + n5.x.a(objectArray6)));
        Object[] objectArray7 = new Object[4];
        objectArray7[3] = l;
        objectArray7[2] = Float.valueOf(f);
        objectArray7[1] = 2;
        objectArray7[0] = 2;
        poseStack.mulPose(Axis.ZP.rotationDegrees(n5.x.ar.a(new Object[0]).floatValue() + n5.x.a(objectArray7)));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Redirect(method={"submitArmWithItem"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/player/AbstractClientPlayer;isUsingItem()Z", ordinal=0))
    private boolean noItemAnimsCrossbow(AbstractClientPlayer abstractClientPlayer) {
        long l = a ^ 0x12363D22ED9L;
        try {
            if (!nN.x.m(new Object[0])) return abstractClientPlayer.isUsingItem();
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        if (!nN.x.E.a().booleanValue()) return abstractClientPlayer.isUsingItem();
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Redirect(method={"submitArmWithItem"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/player/AbstractClientPlayer;isUsingItem()Z", ordinal=1))
    private boolean noItemAnimsGeneral(AbstractClientPlayer abstractClientPlayer) {
        long l = a ^ 0x7A8CB6744872L;
        try {
            if (!nN.x.m(new Object[0])) return abstractClientPlayer.isUsingItem();
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        if (!nN.x.E.a().booleanValue()) return abstractClientPlayer.isUsingItem();
        return false;
    }

    @Inject(method={"applyEatTransform"}, at={@At(value="HEAD")}, cancellable=true)
    private void onApplyEatOrDrinkTransformation(PoseStack poseStack, float f, HumanoidArm humanoidArm, ItemStack itemStack, Player player, CallbackInfo callbackInfo) {
        block6: {
            int n;
            float f5;
            long l = a ^ 0x27030F10D838L;
            try {
                if (!nN.x.m(new Object[0]) || !nN.x.A.a().booleanValue()) break block6;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            callbackInfo.cancel();
            float f10 = (float)this.minecraft.player.getUseItemRemainingTicks() - f + 1.0f;
            float f11 = f10 / (float)itemStack.getUseDuration(player);
            if (f11 < 0.8f) {
                f5 = Mth.abs(Mth.cos(f10 / (float)nN.x.B.a(new Object[0]).intValue() * (float)Math.PI) * nN.x.C.a(new Object[0]).floatValue());
                if (nN.x.D.a().booleanValue()) {
                    f5 *= -1.0f;
                }
                poseStack.translate(0.0f, f5, 0.0f);
            }
            f5 = 1.0f - (float)Math.pow(f11, 27.0);
            try {
                n = humanoidArm == HumanoidArm.RIGHT ? 1 : -1;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            int n10 = n;
            poseStack.translate(f5 * 0.6f * (float)n10, f5 * -0.5f, f5 * 0.0f);
            poseStack.mulPose(Axis.YP.rotationDegrees((float)n10 * f5 * 90.0f));
            poseStack.mulPose(Axis.XP.rotationDegrees(f5 * 10.0f));
            poseStack.mulPose(Axis.ZP.rotationDegrees((float)n10 * f5 * 30.0f));
        }
    }

    @Inject(method={"submitArmWithItem"}, at={@At(value="RETURN")})
    private void onRenderFirstPersonItemPost(AbstractClientPlayer abstractClientPlayer, float f, float f5, InteractionHand interactionHand, float f10, ItemStack itemStack, float f11, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int n, CallbackInfo callbackInfo) {
        long l = a ^ 0x2645A2820522L;
        try {
            if (n5.x.m(new Object[0])) {
                poseStack.popPose();
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }
}

