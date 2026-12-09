/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jspecify.annotations.Nullable
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.boze.client.Boze;
import dev.boze.client.ElytraFly;
import dev.boze.client.PostPlayerTickEvent;
import dev.boze.client.PrePlayerTickEvent;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationManager;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.a__;
import dev.boze.client.cH;
import dev.boze.client.gH;
import dev.boze.client.gb_;
import dev.boze.client.gc_;
import dev.boze.client.ge_;
import dev.boze.client.gf_;
import dev.boze.client.gh_;
import dev.boze.client.jT;
import dev.boze.client.lM;
import dev.boze.client.lZ;
import dev.boze.client.lc_;
import dev.boze.client.lg_;
import dev.boze.client.mF;
import dev.boze.client.mY;
import dev.boze.client.ma_;
import dev.boze.client.mb_;
import dev.boze.client.mc_;
import dev.boze.client.mg_;
import dev.boze.client.mh_;
import dev.boze.client.mixin.AbstractClientPlayerEntityMixin;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixininterfaces.IClientPlayerEntity;
import dev.boze.client.mixininterfaces.IEndCrystalEntity;
import dev.boze.client.mv_;
import dev.boze.client.nJ;
import dev.boze.client.nR;
import dev.boze.client.ne_;
import dev.boze.client.nl_;
import dev.boze.client.nv_;
import dev.boze.client.nz_;
import dev.boze.client.r1;
import dev.boze.client.r2;
import dev.boze.client.sD;
import dev.boze.client.sP;
import dev.boze.client.t9;
import dev.boze.client.tB;
import dev.boze.client.uE;
import dev.boze.client.uf_;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.AttackRange;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={LocalPlayer.class}, priority=999)
public abstract class ClientPlayerEntityMixin
extends AbstractClientPlayerEntityMixin
implements IClientPlayerEntity {
    @Shadow
    @Final
    public ClientPacketListener connection;
    @Shadow
    private boolean crouching;
    @Shadow
    private boolean wasSprinting;
    @Shadow
    private int positionReminder;
    @Shadow
    private float xRotLast;
    @Shadow
    private float yRotLast;
    @Shadow
    private double zLast;
    @Shadow
    private double yLast;
    @Shadow
    private double xLast;
    @Shadow
    private boolean lastOnGround;
    @Shadow
    private boolean autoJumpEnabled;
    @Shadow
    @Final
    public Minecraft minecraft;
    @Shadow
    public float yBob;
    @Shadow
    public float yBobO;
    @Shadow
    public float xBob;
    @Shadow
    public float xBobO;
    @Shadow
    public ClientInput input;
    @Shadow
    private boolean lastHorizontalCollision;
    private float lastSpoofedYaw;
    private float lastSpoofedPitch;
    private long lastSpoofedTime;
    private static final long b = 86186281024204L;
    private static final Map h = new HashMap(13);

    @Shadow
    public abstract float getViewXRot(float var1);

    @Shadow
    public abstract boolean isControlledCamera();

    @Shadow
    public abstract boolean isUsingItem();

    @Shadow
    public abstract boolean isShiftKeyDown();

    @Shadow
    public abstract void updateAutoJump(float var1, float var2);

    @Shadow
    public abstract float getViewYRot(float var1);

    @Shadow
    private static HitResult filterHitResult(HitResult hitResult, Vec3 vec3, double d) {
        return null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Unique
    public void sendMovementPackets(double d, double d9, double d10, float f, float f5, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        block51: {
            boolean bl5;
            boolean bl6;
            block59: {
                block61: {
                    block60: {
                        block58: {
                            block57: {
                                block63: {
                                    boolean bl7;
                                    block56: {
                                        block55: {
                                            boolean bl8;
                                            double d11;
                                            double d12;
                                            block62: {
                                                block54: {
                                                    block53: {
                                                        block52: {
                                                            long l;
                                                            long l10;
                                                            block50: {
                                                                ServerboundPlayerCommandPacket.Action action;
                                                                long l11;
                                                                long l12 = l11 = b ^ 0x7409072ED0C7L;
                                                                l10 = l12 ^ 0x38C77A5952DBL;
                                                                l = l12 ^ 0x60BBD6E90C0AL;
                                                                try {
                                                                    if (bl2 == this.wasSprinting) break block50;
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
                                                                    action = bl2 ? ServerboundPlayerCommandPacket.Action.START_SPRINTING : ServerboundPlayerCommandPacket.Action.STOP_SPRINTING;
                                                                }
                                                                this.connection.send(new ServerboundPlayerCommandPacket((AbstractClientPlayer)((Object)this), action));
                                                                this.wasSprinting = bl2;
                                                            }
                                                            try {
                                                                Object[] objectArray = new Object[1];
                                                                objectArray[0] = l10;
                                                                sP.a(objectArray);
                                                                if (!this.isControlledCamera()) break block51;
                                                            }
                                                            catch (MatchException matchException) {
                                                                try {
                                                                    throw new RuntimeException(matchException);
                                                                }
                                                                catch (MatchException matchException3) {
                                                                    try {
                                                                        throw new RuntimeException(matchException3);
                                                                    }
                                                                    catch (MatchException matchException4) {
                                                                        throw new RuntimeException(matchException4);
                                                                    }
                                                                }
                                                            }
                                                            {
                                                                Object[] objectArray = new Object[1];
                                                                objectArray[0] = l;
                                                                if (lc_.x.b(objectArray) || bl4) break block52;
                                                            }
                                                            if (lg_.x.F.a().booleanValue()) {
                                                                f += (float)(Math.sin((double)System.currentTimeMillis() / 1000.0) * 0.1);
                                                                f5 += (float)(Math.sin((double)System.currentTimeMillis() / 2000.0) * 0.1);
                                                            }
                                                            f5 = Math.clamp(f5, -90.0f, 90.0f);
                                                            if (lg_.x.E.a().booleanValue()) {
                                                                double d13 = Math.pow(this.minecraft.options.sensitivity().get() * 0.6 + 0.2, 3.0) * 1.2;
                                                                f = (float)((double)f - (double)(f - ((ClientPlayerEntityAccessor)((Object)this.minecraft.player)).getLastYawClient()) % d13);
                                                                f5 = (float)((double)f5 - (double)(f5 - ((ClientPlayerEntityAccessor)((Object)this.minecraft.player)).getLastPitchClient()) % d13);
                                                            }
                                                            f5 = Math.clamp(f5, -90.0f, 90.0f);
                                                        }
                                                        double d14 = d - this.xLast;
                                                        double d15 = d9 - this.yLast;
                                                        double d16 = d10 - this.zLast;
                                                        d12 = f - this.yRotLast;
                                                        d11 = f5 - this.xRotLast;
                                                        try {
                                                            ++this.positionReminder;
                                                            if (d14 * d14 + d15 * d15 + d16 * d16 > Mth.square(2.0E-4)) break block53;
                                                        }
                                                        catch (MatchException matchException) {
                                                            try {
                                                                throw new RuntimeException(matchException);
                                                            }
                                                            catch (MatchException matchException5) {
                                                                throw new RuntimeException(matchException5);
                                                            }
                                                        }
                                                        {
                                                            if (this.positionReminder < 20) break block54;
                                                        }
                                                    }
                                                    bl8 = true;
                                                    break block62;
                                                }
                                                bl8 = false;
                                            }
                                            bl6 = bl8;
                                            try {
                                                if (d12 != 0.0) break block55;
                                            }
                                            catch (MatchException matchException) {
                                                try {
                                                    throw new RuntimeException(matchException);
                                                }
                                                catch (MatchException matchException6) {
                                                    throw new RuntimeException(matchException6);
                                                }
                                            }
                                            {
                                                if (d11 == 0.0) break block56;
                                            }
                                        }
                                        bl7 = true;
                                        break block63;
                                    }
                                    bl7 = bl5 = false;
                                }
                                if (this.isPassenger()) {
                                    Vec3 vec3 = this.getDeltaMovement();
                                    this.connection.send(new ServerboundMovePlayerPacket.PosRot(vec3.x, -999.0, vec3.z, f, f5, bl, this.horizontalCollision));
                                    bl6 = false;
                                } else {
                                    try {
                                        if (!bl6) break block57;
                                    }
                                    catch (MatchException matchException) {
                                        try {
                                            throw new RuntimeException(matchException);
                                        }
                                        catch (MatchException matchException7) {
                                            try {
                                                throw new RuntimeException(matchException7);
                                            }
                                            catch (MatchException matchException8) {
                                                throw new RuntimeException(matchException8);
                                            }
                                        }
                                    }
                                    {
                                        if (!bl5 && !bl4) break block57;
                                    }
                                    this.connection.send(new ServerboundMovePlayerPacket.PosRot(d, d9, d10, f, f5, bl, this.horizontalCollision));
                                }
                                break block59;
                            }
                            try {
                                if (!bl6) break block58;
                                this.connection.send(new ServerboundMovePlayerPacket.Pos(d, d9, d10, bl, this.horizontalCollision));
                                break block59;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                        }
                        try {
                            if (!bl5) break block60;
                            this.connection.send(new ServerboundMovePlayerPacket.Rot(f, f5, bl, this.horizontalCollision));
                            break block59;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                    }
                    try {
                        if (this.lastOnGround != bl) break block61;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException9) {
                            throw new RuntimeException(matchException9);
                        }
                    }
                    {
                        if (this.lastHorizontalCollision == this.horizontalCollision) break block59;
                    }
                }
                this.connection.send(new ServerboundMovePlayerPacket.StatusOnly(bl, this.horizontalCollision));
            }
            try {
                if (bl6) {
                    this.xLast = d;
                    this.yLast = d9;
                    this.zLast = d10;
                    this.positionReminder = 0;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (bl5) {
                    this.yRotLast = f;
                    this.xRotLast = f5;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            this.lastOnGround = bl;
            this.lastHorizontalCollision = this.horizontalCollision;
            this.autoJumpEnabled = this.minecraft.options.autoJump().get();
        }
    }

    @Override
    public void sendMovementPackets(double d, double d9, double d10, float f, float f5, boolean bl) {
        this.sendMovementPackets(d, d9, d10, f, f5, bl, this.isSprinting(), this.isShiftKeyDown(), false);
    }

    @Override
    public void sendMovementPackets(double d, double d9, double d10, float f, float f5) {
        this.sendMovementPackets(d, d9, d10, f, f5, this.onGround());
    }

    @Override
    public void sendMovementPackets(double d, double d9, double d10) {
        this.sendMovementPackets(d, d9, d10, this.getYRot(), this.getXRot(), this.onGround());
    }

    @Override
    public void sendMovementPackets(float f, float f5, boolean bl) {
        this.sendMovementPackets(this.getX(), this.getY(), this.getZ(), f, f5, bl);
    }

    @Override
    public void sendMovementPackets(float f, float f5) {
        this.sendMovementPackets(this.getX(), this.getY(), this.getZ(), f, f5, this.onGround());
    }

    @Override
    public void sendMovementPackets(double d, double d9, double d10, boolean bl) {
        this.sendMovementPackets(d, d9, d10, this.getYRot(), this.getXRot(), bl);
    }

    @Override
    public void sendMovementPackets(boolean bl) {
        this.sendMovementPackets(this.getX(), this.getY(), this.getZ(), this.getYRot(), this.getXRot(), bl);
    }

    @Override
    public void boze_tick() {
        this.tick();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"sendPosition"}, at={@At(value="HEAD")}, cancellable=true)
    private void onSendMovementPackets(CallbackInfo var1_1) {
        long v0 = 0L;
        long v1 = 0L;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object[] v15 = new Object[0];
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object[] v20 = new Object[0];
        boolean v21 = false;
        Object[] v22 = new Object[0];
        Object v23 = null;
        Object v24 = null;
        Object[] v25 = new Object[0];
        Object[] v26 = new Object[0];
        Object[] v27 = new Object[0];
        Object v28 = null;
        Object[] v29 = new Object[0];
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object[] v34 = new Object[0];
        Object[] v35 = new Object[0];
        Object[] v36 = new Object[0];
        Object[] v37 = new Object[0];
        Object[] v38 = new Object[0];
        Object[] v39 = new Object[0];
        Object[] v4 = new Object[0];
        Object v40 = null;
        Object[] v41 = new Object[0];
        Object v42 = null;
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        Object v48 = null;
        Object v49 = null;
        Object v5 = null;
        Object v50 = null;
        Object v51 = null;
        Object v52 = null;
        Object v53 = null;
        Object v54 = null;
        Object v55 = null;
        Object v56 = null;
        Object v57 = null;
        Object[] v58 = new Object[0];
        Object v59 = null;
        Object v6 = null;
        Object[] v60 = new Object[0];
        Object[] v61 = new Object[0];
        Object v62 = null;
        Object[] v63 = new Object[0];
        Object[] v64 = new Object[0];
        Object[] v65 = new Object[0];
        Object v66 = null;
        Object[] v67 = new Object[0];
        Object v68 = null;
        Object v69 = null;
        boolean v7 = false;
        Object v70 = null;
        Object v71 = null;
        Object v72 = null;
        Object v73 = null;
        Object v74 = null;
        Object v75 = null;
        Object v76 = null;
        Object v77 = null;
        Object v78 = null;
        Object v79 = null;
        Object v8 = null;
        Object[] v80 = new Object[0];
        Object v81 = null;
        Object v82 = null;
        Object v83 = null;
        Object v84 = null;
        Object v85 = null;
        Object v86 = null;
        Object v87 = null;
        Object v88 = null;
        Object v89 = null;
        Object v9 = null;
        Object v90 = null;
        Object v91 = null;
        Object v92 = null;
        Object[] v93 = new Object[0];
        Object[] v94 = new Object[0];
        Object var10_6 = null;
        Object var12_7 = null;
        long var13_8 = 0L;
        long var15_9 = 0L;
        long var17_10 = 0L;
        long var19_11 = 0L;
        Object var21_12 = null;
        Object var21_13 = null;
        Object var22_14 = null;
        Object var22_15 = null;
        Object var23_25 = null;
        Object var24_16 = null;
        Object var24_17 = null;
        Object var24_18 = null;
        Object var25_26 = null;
        Object var25_27 = null;
        Object var26_19 = null;
        Object var26_20 = null;
        Object var26_21 = null;
        Object var27_28 = null;
        Object var27_29 = null;
        Object var28_22 = null;
        Object var28_23 = null;
        Object var28_24 = null;
        Object var29_30 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block152: {
            block151: {
                block145: {
                    block154: {
                        block156: {
                            block150: {
                                block148: {
                                    block155: {
                                        block149: {
                                            block147: {
                                                block146: {
                                                    block144: {
                                                        block143: {
                                                            block153: {
                                                                block142: {
                                                                    block141: {
                                                                        v0 = var2_2 = ClientPlayerEntityMixin.b ^ 95987944807894L;
                                                                        var4_3 = v0 ^ 105116430461665L;
                                                                        var6_4 = v0 ^ 70076747560624L;
                                                                        var8_5 = v0 ^ 51455508143868L;
                                                                        v1 = v0 ^ 88054344320659L;
                                                                        var10_6 = v1 >>> 8;
                                                                        var12_7 = (int)(v1 << 56 >>> 56);
                                                                        var13_8 = v0 ^ 75866196661715L;
                                                                        var15_9 = v0 ^ 80268872042188L;
                                                                        var17_10 = v0 ^ 66029401659361L;
                                                                        var19_11 = v0 ^ 74759251263771L;
                                                                        try {
                                                                            if (this != this.minecraft.player) {
                                                                                return;
                                                                            }
                                                                        }
                                                                        catch (MatchException v2) {
                                                                            throw new RuntimeException(v2);
                                                                        }
                                                                        try {
                                                                            if (r2.s) {
                                                                                var1_1.cancel();
                                                                                return;
                                                                            }
                                                                        }
                                                                        catch (MatchException v3) {
                                                                            throw new RuntimeException(v3);
                                                                        }
                                                                        sD.a(new Object[0]);
                                                                        if (!ne_.x.m(new Object[0])) break block143;
                                                                        v4 = new Object[3];
                                                                        v4[2] = Float.valueOf(this.getXRot());
                                                                        v4[1] = Float.valueOf(this.getYRot());
                                                                        v4[0] = RotationMode.NCP;
                                                                        var21_12 = RotationEvent.a(v4);
                                                                        var21_12.b(new Object[]{true});
                                                                        Boze.d.post(var21_12);
                                                                        var22_14 = this.getX() - this.xLast;
                                                                        var24_16 = this.getY() - this.yLast;
                                                                        var26_19 = this.getZ() - this.zLast;
                                                                        try {
                                                                            if (var22_14 * var22_14 + var24_16 * var24_16 + var26_19 * var26_19 > Mth.square(2.0E-4)) break block141;
                                                                        }
                                                                        catch (MatchException v5) {
                                                                            try {
                                                                                throw new RuntimeException(v5);
                                                                            }
                                                                            catch (MatchException v6) {
                                                                                throw new RuntimeException(v6);
                                                                            }
                                                                        }
                                                                        {
                                                                            if (this.positionReminder < 20) break block142;
                                                                        }
                                                                    }
                                                                    v7 = true;
                                                                    break block153;
                                                                }
                                                                v7 = false;
                                                            }
                                                            var28_22 = v7;
                                                            try {
                                                                if (!var28_22) break block143;
                                                            }
                                                            catch (MatchException v8) {
                                                                try {
                                                                    throw new RuntimeException(v8);
                                                                }
                                                                catch (MatchException v9) {
                                                                    try {
                                                                        throw new RuntimeException(v9);
                                                                    }
                                                                    catch (MatchException v10) {
                                                                        throw new RuntimeException(v10);
                                                                    }
                                                                }
                                                            }
                                                            {
                                                                if (var22_14 == 0.0 || var26_19 == 0.0) break block143;
                                                            }
                                                            this.sendMovementPackets(this.getX(), this.getY(), this.getZ(), this.getYRot(), 420.0f + (float)Math.random(), this.onGround(), this.isSprinting(), this.isShiftKeyDown(), true);
                                                            var1_1.cancel();
                                                            return;
                                                        }
                                                        try {
                                                            uE.a(new Object[0]);
                                                            if (!nl_.x.m(new Object[0])) break block144;
                                                        }
                                                        catch (MatchException v11) {
                                                            try {
                                                                throw new RuntimeException(v11);
                                                            }
                                                            catch (MatchException v12) {
                                                                try {
                                                                    throw new RuntimeException(v12);
                                                                }
                                                                catch (MatchException v13) {
                                                                    try {
                                                                        throw new RuntimeException(v13);
                                                                    }
                                                                    catch (MatchException v14) {
                                                                        throw new RuntimeException(v14);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        {
                                                            v15 = new Object[1];
                                                            v15[0] = var4_3;
                                                        }
                                                        if (nl_.x.a(v15) == cH.GrimV2Old && this.isUsingItem() && this.getUseItem().getItem() != Items.BOW) {
                                                            this.connection.send(new ServerboundSetCarriedItemPacket(this.getInventory().getSelectedSlot() % 8 + 1));
                                                            this.connection.send(new ServerboundSetCarriedItemPacket(this.getInventory().getSelectedSlot()));
                                                        }
                                                    }
                                                    try {
                                                        r2.a = this.getInventory().getSelectedSlot();
                                                        if (nl_.x.m(new Object[0])) {
                                                        }
                                                        // pseudo: GOTO lbl_1000
                                                    }
                                                    catch (MatchException v16) {
                                                        try {
                                                            throw new RuntimeException(v16);
                                                        }
                                                        catch (MatchException v17) {
                                                            try {
                                                                throw new RuntimeException(v17);
                                                            }
                                                            catch (MatchException v18) {
                                                                try {
                                                                    throw new RuntimeException(v18);
                                                                }
                                                                catch (MatchException v19) {
                                                                    throw new RuntimeException(v19);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    {
                                                        v20 = new Object[1];
                                                        v20[0] = var4_3;
                                                    }
                                                    if (nl_.x.a(v20) == cH.GrimV2Old && this.isUsingItem() && this.getUseItem().getItem() != Items.BOW) {
                                                        v21 = true;
                                                    } else lbl_1000:
                                                    // 2 sources

                                                    {
                                                        v21 = false;
                                                    }
                                                    var21_13 = v21;
                                                    var22_15 = RotationManager.a.a(new Object[0]);
                                                    v22 = new Object[1];
                                                    v22[0] = var6_4;
                                                    var23_25 = StringDecryptor.a("\u00fd", (Object)lg_.x, (Object)v22, (long)7070198353351634677L, (long)var2_2);
                                                    try {
                                                        if (!var22_15 && !var21_13) break block145;
                                                    }
                                                    catch (MatchException v23) {
                                                        throw new RuntimeException(v23);
                                                    }
                                                    var1_1.cancel();
                                                    var24_17 = null;
                                                    try {
                                                        if (!var21_13 || this.minecraft.hitResult instanceof BlockHitResult) break block146;
                                                    }
                                                    catch (MatchException v24) {
                                                        throw new RuntimeException(v24);
                                                    }
                                                    var24_17 = new BlockHitResult(new Vec3(this.getX() + 0.5, this.getY(), this.getZ() + 0.5), Direction.UP, BlockPos.containing(this.position()).below(), false);
                                                }
                                                v25 = new Object[1];
                                                v25[0] = var8_5;
                                                v26 = new Object[1];
                                                v26[0] = var17_10;
                                                v27 = new Object[10];
                                                v27[9] = this.isShiftKeyDown();
                                                v27[8] = (int)((byte)var12_7);
                                                v27[7] = this.isSprinting();
                                                v27[6] = this.onGround();
                                                v27[5] = Float.valueOf(RotationManager.a.b(v26));
                                                v27[4] = Float.valueOf(RotationManager.a.a(v25));
                                                v27[3] = this.getZ();
                                                v27[2] = var10_6;
                                                v27[1] = this.getY();
                                                v27[0] = this.getX();
                                                var25_26 = gf_.a(v27);
                                                try {
                                                    var25_26.b(new Object[]{RotationManager.a.a(new Object[0])});
                                                    Boze.d.post(var25_26);
                                                    if (var25_26.m) {
                                                        return;
                                                    }
                                                }
                                                catch (MatchException v28) {
                                                    throw new RuntimeException(v28);
                                                }
                                                v29 = new Object[3];
                                                v29[2] = Float.valueOf(var25_26.h);
                                                v29[1] = Float.valueOf(var25_26.g);
                                                v29[0] = RotationMode.NCP;
                                                var26_20 = RotationEvent.a(v29);
                                                try {
                                                    var26_20.b(new Object[]{RotationManager.a.a(new Object[0])});
                                                    Boze.d.post(var26_20);
                                                    if (!var22_15) break block147;
                                                }
                                                catch (MatchException v30) {
                                                    try {
                                                        throw new RuntimeException(v30);
                                                    }
                                                    catch (MatchException v31) {
                                                        try {
                                                            throw new RuntimeException(v31);
                                                        }
                                                        catch (MatchException v32) {
                                                            try {
                                                                throw new RuntimeException(v32);
                                                            }
                                                            catch (MatchException v33) {
                                                                throw new RuntimeException(v33);
                                                            }
                                                        }
                                                    }
                                                }
                                                if (var23_25 == false || this.getX() == this.xLast && this.getY() == this.yLast && this.getZ() == this.zLast) break block147;
                                                v34 = new Object[1];
                                                v34[0] = var8_5;
                                                v35 = new Object[1];
                                                v35[0] = var17_10;
                                                this.connection.send(new ServerboundMovePlayerPacket.PosRot(this.xLast, this.yLast, this.zLast, RotationManager.a.a(v34), RotationManager.a.b(v35), this.lastOnGround, this.lastHorizontalCollision));
                                                r2.g = this.yRotLast;
                                                r2.h = this.xRotLast;
                                                v36 = new Object[5];
                                                v36[4] = var22_15;
                                                v36[3] = this.getLookAngle();
                                                v36[2] = Float.valueOf(var25_26.h);
                                                v36[1] = Float.valueOf(var25_26.g);
                                                v36[0] = a__.Sequential;
                                                var27_28 = gH.a(v36);
                                                Boze.d.post(var27_28);
                                                this.sendMovementPackets(this.getX(), this.getY(), this.getZ(), this.getYRot(), this.getXRot(), this.onGround(), this.isSprinting(), this.isShiftKeyDown(), true);
                                                v37 = new Object[1];
                                                v37[0] = var8_5;
                                                this.yRotLast = RotationManager.a.a(v37);
                                                v38 = new Object[1];
                                                v38[0] = var17_10;
                                                this.xRotLast = RotationManager.a.b(v38);
                                                break block154;
                                            }
                                            try {
                                                r2.g = this.yRotLast;
                                                r2.h = this.xRotLast;
                                                if (!var22_15) break block148;
                                                v39 = new Object[1];
                                                v39[0] = var13_8;
                                                if (StringDecryptor.a("\u00fd", (Object)lg_.x, (Object)v39, (long)7006832494514656664L, (long)var2_2) == false) break block148;
                                            }
                                            catch (MatchException v40) {
                                                throw new RuntimeException(v40);
                                            }
                                            v41 = new Object[5];
                                            v41[4] = var22_15;
                                            v41[3] = this.getLookAngle();
                                            v41[2] = Float.valueOf(var25_26.h);
                                            v41[1] = Float.valueOf(var25_26.g);
                                            v41[0] = a__.Sequential;
                                            var27_28 = gH.a(v41);
                                            try {
                                                Boze.d.post(var27_28);
                                                v42 = this;
                                                v43 = this.getX();
                                                v44 = this.getY();
                                                v45 = this.getZ();
                                                v46 = var26_20.e;
                                                if (!var21_13) break block149;
                                            }
                                            catch (MatchException v47) {
                                                try {
                                                    throw new RuntimeException(v47);
                                                }
                                                catch (MatchException v48) {
                                                    throw new RuntimeException(v48);
                                                }
                                            }
                                            {
                                                if (var24_17 != null) break block149;
                                            }
                                            v49 = 90.0f;
                                            break block155;
                                        }
                                        v49 = var26_20.f;
                                    }
                                    v42.sendMovementPackets(v43, v44, v45, v46, v49, this.onGround(), this.isSprinting(), this.isShiftKeyDown(), false);
                                    break block154;
                                }
                                try {
                                    v50 = this;
                                    v51 = this.getX();
                                    v52 = this.getY();
                                    v53 = this.getZ();
                                    v54 = var26_20.e;
                                    if (!var21_13) break block150;
                                }
                                catch (MatchException v55) {
                                    try {
                                        throw new RuntimeException(v55);
                                    }
                                    catch (MatchException v56) {
                                        throw new RuntimeException(v56);
                                    }
                                }
                                {
                                    if (var24_17 != null) break block150;
                                }
                                v57 = 90.0f;
                                break block156;
                            }
                            v57 = var26_20.f;
                        }
                        v50.sendMovementPackets(v51, v52, v53, v54, v57, this.onGround(), this.isSprinting(), this.isShiftKeyDown(), false);
                        v58 = new Object[5];
                        v58[4] = var22_15;
                        v58[3] = this.getLookAngle();
                        v58[2] = Float.valueOf(var25_26.h);
                        v58[1] = Float.valueOf(var25_26.g);
                        v58[0] = a__.Sequential;
                        var27_28 = gH.a(v58);
                        Boze.d.post(var27_28);
                    }
                    try {
                        lc_.M.a(new Object[0]);
                        if (this.getInventory().getSelectedSlot() != r2.a) {
                            this.getInventory().setSelectedSlot(r2.a);
                        }
                    }
                    catch (MatchException v59) {
                        throw new RuntimeException(v59);
                    }
                    if (var21_13) {
                        var28_23 = this.minecraft.hitResult;
                        if (var28_23 instanceof BlockHitResult) {
                            var24_17 = var27_28 = (BlockHitResult)var28_23;
                        } else if (var24_17 == null) {
                            var24_17 = new BlockHitResult(new Vec3(this.getX() + 0.5, this.getY(), this.getZ() + 0.5), Direction.UP, BlockPos.containing(this.position()).below(), false);
                        }
                        v60 = new Object[3];
                        v60[2] = var24_17;
                        v60[1] = InteractionHand.MAIN_HAND;
                        v60[0] = var15_9;
                        uf_.a(v60);
                    }
                    return;
                }
                r2.g = this.yRotLast;
                r2.h = this.xRotLast;
                v61 = new Object[10];
                v61[9] = this.isShiftKeyDown();
                v61[8] = (int)((byte)var12_7);
                v61[7] = this.isSprinting();
                v61[6] = this.onGround();
                v61[5] = Float.valueOf(this.getXRot());
                v61[4] = Float.valueOf(this.getYRot());
                v61[3] = this.getZ();
                v61[2] = var10_6;
                v61[1] = this.getY();
                v61[0] = this.getX();
                var24_18 = Boze.d.post(gf_.a(v61));
                try {
                    if (var24_18.m) {
                        var1_1.cancel();
                        return;
                    }
                }
                catch (MatchException v62) {
                    throw new RuntimeException(v62);
                }
                v63 = new Object[1];
                v63[0] = var8_5;
                v64 = new Object[1];
                v64[0] = var17_10;
                v65 = new Object[3];
                v65[2] = Float.valueOf(RotationManager.a.b(v64));
                v65[1] = Float.valueOf(RotationManager.a.a(v63));
                v65[0] = RotationMode.NCP;
                var25_27 = RotationEvent.a(v65);
                try {
                    Boze.d.post(var25_27);
                    nv_.P = true;
                    if (var25_27.a(new Object[0])) {
                        var1_1.cancel();
                        this.sendMovementPackets(var24_18.d, var24_18.e, var24_18.f, var25_27.e, var25_27.f, var24_18.i, var24_18.j, var24_18.k, var25_27.g);
                        this.lastSpoofedYaw = var25_27.e;
                        this.lastSpoofedPitch = var25_27.f;
                        this.lastSpoofedTime = System.currentTimeMillis();
                        lc_.M.a(new Object[0]);
                    }
                }
                catch (MatchException v66) {
                    throw new RuntimeException(v66);
                }
                v67 = new Object[5];
                v67[4] = false;
                v67[3] = this.getLookAngle();
                v67[2] = Float.valueOf(var24_18.h);
                v67[1] = Float.valueOf(var24_18.g);
                v67[0] = a__.Sequential;
                var26_21 = gH.a(v67);
                Boze.d.post(var26_21);
                while (!var24_18.l.isEmpty()) {
                    var27_29 = (jT)var24_18.l.poll();
                    try {
                        if (var27_29.a) {
                            var1_1.cancel();
                            this.sendMovementPackets(var24_18.d, var24_18.e, var24_18.f, var27_29.c, var27_29.d, var24_18.i, var24_18.j, var24_18.k, var27_29.b);
                            this.lastSpoofedYaw = var27_29.c;
                            this.lastSpoofedPitch = var27_29.d;
                            this.lastSpoofedTime = System.currentTimeMillis();
                            lc_.M.a(new Object[0]);
                        }
                    }
                    catch (MatchException v68) {
                        throw new RuntimeException(v68);
                    }
                    try {
                        if (var27_29.e == null) continue;
                        var27_29.e.run();
                    }
                    catch (MatchException v69) {
                        throw new RuntimeException(v69);
                    }
                }
                try {
                    if (var1_1.isCancelled()) break block151;
                }
                catch (MatchException v70) {
                    try {
                        throw new RuntimeException(v70);
                    }
                    catch (MatchException v71) {
                        try {
                            throw new RuntimeException(v71);
                        }
                        catch (MatchException v72) {
                            try {
                                throw new RuntimeException(v72);
                            }
                            catch (MatchException v73) {
                                try {
                                    throw new RuntimeException(v73);
                                }
                                catch (MatchException v74) {
                                    try {
                                        throw new RuntimeException(v74);
                                    }
                                    catch (MatchException v75) {
                                        try {
                                            throw new RuntimeException(v75);
                                        }
                                        catch (MatchException v76) {
                                            try {
                                                throw new RuntimeException(v76);
                                            }
                                            catch (MatchException v77) {
                                                try {
                                                    throw new RuntimeException(v77);
                                                }
                                                catch (MatchException v78) {
                                                    try {
                                                        throw new RuntimeException(v78);
                                                    }
                                                    catch (MatchException v79) {
                                                        throw new RuntimeException(v79);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                {
                    v80 = new Object[1];
                    v80[0] = var19_11;
                }
                if (!(lc_.x.b(v80) || System.currentTimeMillis() - this.lastSpoofedTime >= (long)(lg_.x.G.a(new Object[0]) * 50) && var24_18.e == this.getY() && var24_18.d == this.getX() && var24_18.f == this.getZ() && var24_18.i == this.onGround() && var24_18.j == this.isSprinting() && var24_18.k == this.isShiftKeyDown())) {
                    var1_1.cancel();
                    try {
                        nv_.P = System.currentTimeMillis() - this.lastSpoofedTime < 370L;
                        v81 = this;
                        v82 = var24_18.d;
                        v83 = var24_18.e;
                        v84 = var24_18.f;
                        v85 = System.currentTimeMillis() - this.lastSpoofedTime < 370L ? this.lastSpoofedYaw : var24_18.g;
                    }
                    catch (MatchException v86) {
                        throw new RuntimeException(v86);
                    }
                    try {
                        v87 = System.currentTimeMillis() - this.lastSpoofedTime < 370L ? this.lastSpoofedPitch : var24_18.h;
                    }
                    catch (MatchException v88) {
                        throw new RuntimeException(v88);
                    }
                    v81.sendMovementPackets(v82, v83, v84, v85, v87, var24_18.i, var24_18.j, var24_18.k, false);
                    lc_.M.a(new Object[0]);
                }
            }
            try {
                nv_.P = false;
                if (this.getInventory().getSelectedSlot() != r2.a) {
                    this.getInventory().setSelectedSlot(r2.a);
                }
            }
            catch (MatchException v89) {
                throw new RuntimeException(v89);
            }
            try {
                if (!nl_.x.m(new Object[0])) break block152;
            }
            catch (MatchException v90) {
                try {
                    throw new RuntimeException(v90);
                }
                catch (MatchException v91) {
                    try {
                        throw new RuntimeException(v91);
                    }
                    catch (MatchException v92) {
                        throw new RuntimeException(v92);
                    }
                }
            }
            {
                v93 = new Object[1];
                v93[0] = var4_3;
            }
            if (nl_.x.a(v93) == cH.GrimV2Old && this.isUsingItem() && this.getUseItem().getItem() != Items.BOW) {
                var27_29 = new BlockHitResult(new Vec3(this.getX() + 0.5, this.getY(), this.getZ() + 0.5), Direction.UP, BlockPos.containing(this.position()).below(), false);
                var29_30 = this.minecraft.hitResult;
                if (var29_30 instanceof BlockHitResult) {
                    var28_24 = (BlockHitResult)var29_30;
                    var27_29 = var28_24;
                }
                v94 = new Object[3];
                v94[2] = var27_29;
                v94[1] = InteractionHand.MAIN_HAND;
                v94[0] = var15_9;
                uf_.a(v94);
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @WrapOperation(method={"sendIsSprintingIfNeeded"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/player/LocalPlayer;isSprinting()Z")})
    private boolean sendSprintingPacket$isSprinting(LocalPlayer localPlayer, Operation operation) {
        long l = b ^ 0x7BF2BB47D884L;
        try {
            if (!mg_.x.m(new Object[0])) return (Boolean)operation.call(localPlayer);
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        if (!mg_.x.y.a().booleanValue()) return (Boolean)operation.call(localPlayer);
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @ModifyExpressionValue(method={"handlePortalTransitionEffect"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/Gui;screen()Lnet/minecraft/client/gui/screens/Screen;")})
    private Screen tickNausea$currentScreen(Screen screen) {
        long l = b ^ 0x5BB642963378L;
        try {
            if (!nl_.x.m(new Object[0])) return screen;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        if (!nl_.x.M.a().booleanValue()) return screen;
        return null;
    }

    @Inject(method={"aiStep"}, at={@At(value="HEAD")})
    private void onPlayerTickPre(CallbackInfo callbackInfo) {
        if (this != this.minecraft.player) {
            return;
        }
        Boze.d.post(PrePlayerTickEvent.a(new Object[]{Minecraft.getInstance().player}));
    }

    @Inject(method={"aiStep"}, at={@At(value="TAIL")})
    private void onPlayerTickPost(CallbackInfo callbackInfo) {
        if (this != this.minecraft.player) {
            return;
        }
        Boze.d.post(PostPlayerTickEvent.a(new Object[]{Minecraft.getInstance().player}));
    }

    @Inject(method={"tick"}, at={@At(value="TAIL")})
    private void tick$TAIL(CallbackInfo callbackInfo) {
        long l = b ^ 0x45428BF2AB0BL;
        long l10 = l ^ 0x588276611710L;
        try {
            if (this != this.minecraft.player) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        StringDecryptor.a("\u00fd", (Object)nR.x, (Object)objectArray, (long)-7660386014799059334L, (long)l);
        ma_.x.a(new Object[0]);
    }

    @Inject(method={"move"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/player/AbstractClientPlayer;move(Lnet/minecraft/world/entity/MoverType;Lnet/minecraft/world/phys/Vec3;)V")}, cancellable=true)
    public void onMove(MoverType moverType, Vec3 vec3, CallbackInfo callbackInfo) {
        long l = b ^ 0x501551D29E12L;
        long l10 = l ^ 0x7A2A9AF23E5DL;
        try {
            if (this != this.minecraft.player) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        callbackInfo.cancel();
        Object[] objectArray = new Object[3];
        objectArray[2] = vec3;
        objectArray[1] = moverType;
        objectArray[0] = l10;
        gc_ gc_2 = Boze.d.post(gc_.a(objectArray));
        if (!gc_2.a(new Object[0])) {
            double d = this.getX();
            double d9 = this.getZ();
            super.move(gc_2.d, gc_2.e);
            float f = (float)(this.getX() - d);
            float f5 = (float)(this.getZ() - d9);
            this.updateAutoJump(f, f5);
            this.addWalkedDistance(Mth.length(f, f5) * 0.6f);
        }
    }

    @Redirect(method={"swing"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/player/AbstractClientPlayer;swing(Lnet/minecraft/world/InteractionHand;)V"))
    private void onSwingHand(AbstractClientPlayer abstractClientPlayer, InteractionHand interactionHand) {
        long l = b ^ 0x2A3356E332F4L;
        try {
            if (this != this.minecraft.player) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (!mY.x.m(new Object[0])) {
                abstractClientPlayer.swing(interactionHand, false);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Redirect(method={"handlePortalTransitionEffect"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/gui/Gui;screen()Lnet/minecraft/client/gui/screens/Screen;"))
    private Screen getScreenUpdateNausea(Gui gui) {
        long l = b ^ 0x776F8B4A9401L;
        try {
            if (this != Minecraft.getInstance().player) {
                return gui.screen();
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (!mv_.x.m(new Object[0])) return gui.screen();
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                try {
                    throw new RuntimeException(matchException2);
                }
                catch (MatchException matchException3) {
                    throw new RuntimeException(matchException3);
                }
            }
        }
        {
            if (!mv_.x.b()) return gui.screen();
            if (mv_.x.H.a() == false) return gui.screen();
            return null;
        }
    }

    @Inject(method={"aiStep"}, at={@At(value="HEAD")})
    private void onTickMovementPre(CallbackInfo callbackInfo) {
        long l;
        long l10 = l = b ^ 0x26AD06E4022BL;
        long l11 = l10 ^ 0x12738A565C53L;
        long l12 = l10 ^ 0x6EEBF99E3CCEL;
        long l13 = l10 ^ 0x2F29C939E56AL;
        long l14 = l10 ^ 0x58F8BDACAC0BL;
        long l15 = l10 ^ 0x43F38F574B6EL;
        long l16 = l10 ^ 0xA59FA631B75L;
        try {
            if (this != this.minecraft.player) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l14;
        ElytraFly.x.b(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        nz_.x.b(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l16;
        mh_.x.z(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l15;
        lM.x.J(objectArray4);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l11;
        mc_.x.y(objectArray5);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l13;
        mb_.x.G(objectArray6);
        gb_ gb_2 = Boze.d.post(gb_.a(new Object[0]));
        try {
            if (gb_2.a(new Object[0])) {
                r2.d = true;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Inject(method={"aiStep"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/Minecraft;getTutorial()Lnet/minecraft/client/tutorial/Tutorial;")})
    private void onTickMovementMid(CallbackInfo callbackInfo) {
        long l;
        long l10 = l = b ^ 0x7A439283387FL;
        long l11 = l10 ^ 0x1CBF7387078CL;
        long l12 = l10 ^ 0x3A548DD73806L;
        try {
            if (this != this.minecraft.player) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        ElytraFly.x.a(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        mh_.x.A(objectArray2);
    }

    @Inject(method={"aiStep"}, at={@At(value="TAIL")})
    private void onTickMovementPost(CallbackInfo callbackInfo) {
        if (this != this.minecraft.player) {
            return;
        }
        r2.d = false;
    }

    @Inject(method={"isUsingItem"}, at={@At(value="HEAD")}, cancellable=true)
    private void onIsUsingItem(CallbackInfoReturnable callbackInfoReturnable) {
        if (this != this.minecraft.player) {
            return;
        }
        if (r2.d) {
            callbackInfoReturnable.setReturnValue(false);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"isMovingSlowly"}, at={@At(value="HEAD")}, cancellable=true)
    private void onShouldSlowDown(CallbackInfoReturnable callbackInfoReturnable) {
        block16: {
            long l = b ^ 0x78E40A9D93FL;
            try {
                if (this != this.minecraft.player) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (!nl_.x.m(new Object[0])) return;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    try {
                        throw new RuntimeException(matchException2);
                    }
                    catch (MatchException matchException3) {
                        throw new RuntimeException(matchException3);
                    }
                }
            }
            {
                if (!nl_.x.N.a().booleanValue() || !this.isShiftKeyDown()) break block16;
            }
            callbackInfoReturnable.setReturnValue(false);
        }
        try {
            if (nl_.x.O.a() == false) return;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException4) {
                throw new RuntimeException(matchException4);
            }
        }
        {
            if (!this.isVisuallyCrawling()) return;
        }
        callbackInfoReturnable.setReturnValue(false);
    }

    @Inject(method={"moveTowardsClosestSpace"}, at={@At(value="HEAD")}, cancellable=true)
    private void onPushOutOfBlocks(double d, double d9, CallbackInfo callbackInfo) {
        if (this != this.minecraft.player) {
            return;
        }
        ge_ ge_2 = Boze.d.post(ge_.a(new Object[]{false}));
        if (ge_2.a(new Object[0])) {
            callbackInfo.cancel();
        }
    }

    @Inject(method={"drop(Z)Z"}, at={@At(value="HEAD")})
    private void dropSelectedItem$HEAD(boolean bl, CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l10 = l = b ^ 0x69E8B7F3DBDEL;
        long l11 = l10 ^ 0xAEAE3E5170L;
        long l12 = l10 ^ 0x3DF33518CA2CL;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l11;
            if (tB.a(objectArray) != null) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l11;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l12;
                objectArray3[0] = tB.a(objectArray2);
                tB.i(objectArray3);
                ((ClientPlayerInteractionManagerAccessor)((Object)this.minecraft.gameMode)).callEnsureHasSentCarriedItem();
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @WrapOperation(method={"raycastHitResult(FLnet/minecraft/world/entity/Entity;)Lnet/minecraft/world/phys/HitResult;"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/item/component/AttackRange;getClosesetHit(Lnet/minecraft/world/entity/Entity;FLjava/util/function/Predicate;)Lnet/minecraft/world/phys/HitResult;")})
    private HitResult getCrosshairTarget$getHitResult(AttackRange attackRange, Entity entity, float f, Predicate predicate, Operation operation) {
        long l;
        block19: {
            long l10;
            long l11 = l10 = b ^ 0x80376606D74L;
            long l12 = l11 ^ 0x571F771A86F5L;
            l = l11 ^ 0x1A8BEEEC60A7L;
            try {
                if (!nJ.x.m(new Object[0])) break block19;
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
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                if (!nJ.x.b(objectArray)) break block19;
                return null;
            }
        }
        gh_ gh_2 = Boze.d.post(gh_.a(new Object[0]));
        try {
            if (gh_2.a(new Object[0])) {
                return null;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        HitResult hitResult = (HitResult)operation.call(attackRange, entity, Float.valueOf(f), predicate);
        if (!(hitResult instanceof EntityHitResult)) return hitResult;
        EntityHitResult entityHitResult = (EntityHitResult)hitResult;
        try {
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = entityHitResult.getEntity();
            if (mF.x.b(objectArray)) {
                return null;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (!lZ.x.m(new Object[0])) return hitResult;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException3) {
                try {
                    throw new RuntimeException(matchException3);
                }
                catch (MatchException matchException4) {
                    throw new RuntimeException(matchException4);
                }
            }
        }
        {
            if (!(entityHitResult.getEntity() instanceof EndCrystal)) return hitResult;
            if (System.currentTimeMillis() - ((IEndCrystalEntity)((Object)entityHitResult.getEntity())).getLastAttackTime() >= 1000L) return hitResult;
            return null;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @WrapOperation(method={"pick(Lnet/minecraft/world/entity/Entity;DDF)Lnet/minecraft/world/phys/HitResult;"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/projectile/ProjectileUtil;getEntityHitResult(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;D)Lnet/minecraft/world/phys/EntityHitResult;")})
    private static @Nullable EntityHitResult getCrosshairTarget$raycast(Entity entity, Vec3 vec3, Vec3 vec32, AABB aABB, Predicate predicate, double d, Operation operation) {
        long l = b ^ 0x3B613C0D17BCL;
        long l10 = l ^ 0x29E9A4811A6FL;
        EntityHitResult entityHitResult = (EntityHitResult)operation.call(entity, vec3, vec32, aABB, predicate, d);
        try {
            if (entityHitResult == null) {
                return null;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = entityHitResult.getEntity();
            if (mF.x.b(objectArray)) {
                return null;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (!lZ.x.m(new Object[0])) return entityHitResult;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                try {
                    throw new RuntimeException(matchException2);
                }
                catch (MatchException matchException3) {
                    throw new RuntimeException(matchException3);
                }
            }
        }
        {
            if (!(entityHitResult.getEntity() instanceof EndCrystal)) return entityHitResult;
            if (System.currentTimeMillis() - ((IEndCrystalEntity)((Object)entityHitResult.getEntity())).getLastAttackTime() >= 1000L) return entityHitResult;
            return null;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"pick(Lnet/minecraft/world/entity/Entity;DDF)Lnet/minecraft/world/phys/HitResult;"}, at={@At(value="HEAD")}, cancellable=true)
    private static void getCrosshairTarget$HEAD(Entity entity2, double d, double d9, float f, CallbackInfoReturnable callbackInfoReturnable) {
        gh_ gh_2;
        block28: {
            BlockHitResult blockHitResult;
            Vec3 vec3;
            block30: {
                long l;
                long l10;
                long l11;
                block29: {
                    long l12;
                    long l13 = l12 = b ^ 0x4B42DB64585EL;
                    long l14 = l13 ^ 0x596D1540AE8AL;
                    long l15 = l13 ^ 0x145EDA1EB3DFL;
                    l11 = l13 ^ 0x6A9C752277E1L;
                    l10 = l13 ^ 0x44428A44EA5FL;
                    l = l13 ^ 0x59CA43E8558DL;
                    try {
                        if (!nJ.x.m(new Object[0])) break block28;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException2) {
                            try {
                                throw new RuntimeException(matchException2);
                            }
                            catch (MatchException matchException3) {
                                throw new RuntimeException(matchException3);
                            }
                        }
                    }
                    {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l15;
                        if (!nJ.x.b(objectArray)) break block28;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l14;
                        if (r1.a(objectArray2)) break block29;
                        return;
                    }
                }
                double d10 = Math.max(d, d9);
                double d11 = Mth.square(d10);
                vec3 = nJ.x.a(new Object[]{Float.valueOf(f)});
                Object[] objectArray = new Object[2];
                objectArray[1] = Float.valueOf(f);
                objectArray[0] = l11;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = Float.valueOf(f);
                objectArray3[0] = l10;
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = Float.valueOf(nJ.x.b(objectArray3));
                objectArray4[0] = Float.valueOf(nJ.x.a(objectArray));
                Vec3 vec32 = t9.a(objectArray4);
                Vec3 vec33 = vec3.add(vec32.x * d10, vec32.y * d10, vec32.z * d10);
                blockHitResult = Minecraft.getInstance().level.clip(new ClipContext(vec3, vec33, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, Minecraft.getInstance().player));
                double d12 = blockHitResult.getLocation().distanceToSqr(vec3);
                if (((HitResult)blockHitResult).getType() != HitResult.Type.MISS) {
                    d11 = d12;
                    d10 = Math.sqrt(d11);
                }
                float f5 = 1.0f;
                AABB aABB = nJ.x.a(new Object[0]).expandTowards(vec32.scale(d10)).inflate(1.0, 1.0, 1.0);
                gh_ gh_3 = Boze.d.post(gh_.a(new Object[0]));
                if (!gh_3.a(new Object[0])) {
                    EntityHitResult entityHitResult = ProjectileUtil.getEntityHitResult(entity2, vec3, vec33, aABB, entity -> !entity.isSpectator() && entity.isPickable(), d11);
                    try {
                        if (entityHitResult == null) break block30;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException4) {
                            try {
                                throw new RuntimeException(matchException4);
                            }
                            catch (MatchException matchException5) {
                                try {
                                    throw new RuntimeException(matchException5);
                                }
                                catch (MatchException matchException6) {
                                    try {
                                        throw new RuntimeException(matchException6);
                                    }
                                    catch (MatchException matchException7) {
                                        try {
                                            throw new RuntimeException(matchException7);
                                        }
                                        catch (MatchException matchException8) {
                                            throw new RuntimeException(matchException8);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    {
                        if (!(entityHitResult.getLocation().distanceToSqr(vec3) < d12)) break block30;
                        Object[] objectArray5 = new Object[2];
                        objectArray5[1] = l;
                        objectArray5[0] = entityHitResult.getEntity();
                        if (mF.x.b(objectArray5)) break block30;
                    }
                    if (!lZ.x.m(new Object[0]) || !(entityHitResult.getEntity() instanceof EndCrystal) || System.currentTimeMillis() - ((IEndCrystalEntity)((Object)entityHitResult.getEntity())).getLastAttackTime() >= 1000L) {
                        callbackInfoReturnable.setReturnValue(ClientPlayerEntityMixin.filterHitResult(entityHitResult, vec3, d9));
                    }
                }
            }
            callbackInfoReturnable.setReturnValue(ClientPlayerEntityMixin.filterHitResult(blockHitResult, vec3, d));
            return;
        }
        if (!(gh_2 = Boze.d.post(gh_.a(new Object[0]))).a(new Object[0])) return;
        double d13 = Math.max(d, d9);
        Vec3 vec3 = entity2.getEyePosition(f);
        HitResult hitResult = entity2.pick(d13, f, false);
        callbackInfoReturnable.setReturnValue(ClientPlayerEntityMixin.filterHitResult(hitResult, vec3, d));
    }
}

