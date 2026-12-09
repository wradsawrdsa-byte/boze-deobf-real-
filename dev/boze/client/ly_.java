/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.api.utility.WorldHelper;
import dev.boze.client.BooleanOption;
import dev.boze.client.Boze;
import dev.boze.client.DoubleOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.R;
import dev.boze.client.RotationEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.d2;
import dev.boze.client.d3;
import dev.boze.client.dZ;
import dev.boze.client.f4;
import dev.boze.client.fV;
import dev.boze.client.fY;
import dev.boze.client.gE;
import dev.boze.client.gH;
import dev.boze.client.gJ;
import dev.boze.client.gO;
import dev.boze.client.hb_;
import dev.boze.client.hc_;
import dev.boze.client.hd_;
import dev.boze.client.jX;
import dev.boze.client.kd_;
import dev.boze.client.lD;
import dev.boze.client.lc_;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.r1;
import dev.boze.client.rP;
import dev.boze.client.s_;
import dev.boze.client.st_;
import dev.boze.client.tE;
import dev.boze.client.tr_;
import dev.boze.client.ty_;
import dev.boze.client.uA;
import dev.boze.client.uC;
import dev.boze.client.uE;
import dev.boze.client.v__;
import dev.boze.client.va_;
import dev.boze.client.vd_;
import dev.boze.client.wo;
import dev.boze.client.ww;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ly_
extends Module {
    public static final ly_ x;
    private final uA y;
    private final uC z;
    private final BooleanOption A;
    private final BooleanOption B;
    private final DoubleOption C;
    private final DoubleOption D;
    private final ModeOption E;
    private final rP F;
    private final BooleanOption G;
    private final BooleanOption H;
    private final BooleanOption I;
    private final BooleanOption J;
    private final BooleanOption K;
    private final tE L;
    private HitResult[] M;
    private BlockHitResult N;
    private hc_ O;
    private final Timer P;
    private final Timer Q;
    private int R;
    private static final long S;
    private static final Map V;

    private ly_() {
        long l;
        long l10 = l = S ^ 0x14ABB3B70ADDL;
        long l11 = l10 ^ 0x7507F1FCAE59L;
        long l12 = l10 ^ 0x758DA5165AE6L;
        long l13 = l10 ^ 0x3742D3CF7549L;
        super("HoleFill", "Automatically fills holes around you", ModuleCategory.Combat, l13);
        this.y = new uA();
        this.z = new uC();
        this.A = new BooleanOption("Double", true, "Fill double holes");
        this.B = new BooleanOption("Proximity", false, "Only fill holes when a target is nearby");
        this.C = new DoubleOption("Horizontal", 4.0, 0.5, 8.0, 0.5, "Horizontal proximity radius", l12, this.B);
        this.D = new DoubleOption("Vertical", 2.0, 0.5, 8.0, 0.5, "Vertical proximity radius", l12, this.B);
        this.E = new ModeOption("Block", dev.boze.client.R.Obsidian, "Type of block to use");
        this.F = new rP("AutoDisable", "Auto disable settings");
        this.G = new BooleanOption("OnJump", false, l11, "Disable when you jump", (Option)this.F);
        this.H = new BooleanOption("OnStep", false, l11, "Disable when you step", (Option)this.F);
        this.I = new BooleanOption("OnTP", false, l11, "Disable when you teleport/chorus", (Option)this.F);
        this.J = new BooleanOption("OnDeath", true, l11, "Disable when you die", (Option)this.F);
        this.K = new BooleanOption("WhenDone", false, l11, "Disable when done filling", (Option)this.F);
        this.L = new tE(this, 70);
        this.M = null;
        this.N = null;
        this.P = new Timer();
        this.Q = new Timer();
        this.R = 0;
        Boze.d.subscribe(this.y);
        this.p = true;
        this.j(new Object[]{this.y.a(new Object[0])});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object[] v14 = new Object[0];
        Object[] v15 = new Object[0];
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object[] v19 = new Object[0];
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object[] v26 = new Object[0];
        Object v27 = null;
        Object v28 = null;
        Object[] v29 = new Object[0];
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object[] v38 = new Object[0];
        Object[] v39 = new Object[0];
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object[] v42 = new Object[0];
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object[] v48 = new Object[0];
        Object[] v7 = new Object[0];
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        long var20_11 = 0L;
        Object var22_12 = null;
        Object var23_13 = null;
        Object var24_14 = null;
        Object var25_15 = null;
        Object var26_16 = null;
        Object var27_17 = null;
        Object var28_18 = null;
        Object var28_19 = null;
        Object var29_20 = null;
        Object var29_21 = null;
        long var2_2 = 0L;
        Object var31_22 = null;
        Object var34_24 = null;
        Object var35_25 = null;
        Object var36_26 = null;
        Object var38_27 = null;
        Object var40_28 = null;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block95: {
            block92: {
                block93: {
                    block91: {
                        block90: {
                            block98: {
                                block96: {
                                    block97: {
                                        block88: {
                                            block89: {
                                                var2_2 = (Long)var1_1[0];
                                                v0 = var2_2 = ly_.S ^ var2_2;
                                                var4_3 = v0 ^ 56132545686032L;
                                                var6_4 = v0 ^ 129257976471152L;
                                                var8_5 = v0 ^ 140402320312195L;
                                                var10_6 = v0 ^ 25546986549288L;
                                                var12_7 = v0 ^ 114608753439645L;
                                                var14_8 = v0 ^ 123214772647695L;
                                                var16_9 = v0 ^ 21439559719762L;
                                                var18_10 = v0 ^ 1212079285743L;
                                                var20_11 = v0 ^ 107539764422376L;
                                                var22_12 = StringDecryptor.a("r", (long)3321874560355992649L, (long)var2_2);
                                                v1 = this.G.a();
                                                if (var22_12 == null) {
                                                    block87: {
                                                        try {
                                                            if (!v1) break block87;
                                                        }
                                                        catch (MatchException v2) {
                                                            throw v2;
                                                        }
                                                        catch (MatchException v3) {
                                                            throw v3;
                                                        }
                                                        v1 = ly_.l.player.input.keyPresses.jump();
                                                        v4 = var22_12;
                                                        if (var2_2 < 0L) break block88;
                                                        if (v4 != null) break block89;
                                                        if (!v1) break block87;
                                                        v7 = new Object[1];
                                                        v7[0] = var4_3;
                                                        StringDecryptor.a("\u00fd", (Object)this, (Object)v7, (long)3359704022376922394L, (long)var2_2);
                                                        return false;
                                                    }
                                                    v1 = this.z.c.a();
                                                }
                                            }
                                            v4 = var22_12;
                                        }
                                        if (var2_2 <= 0L) break block96;
                                        if (v4 != null) break block97;
                                        try {
                                            if (v1) {
                                            }
                                            // pseudo: GOTO lbl_1000
                                        }
                                        catch (MatchException v8) {
                                            throw v8;
                                        }
                                        catch (MatchException v9) {
                                            throw v9;
                                        }
                                        v1 = this.z.a();
                                    }
                                    v4 = var22_12;
                                }
                                if (v4 == null) {
                                    // pseudo: if (!v1) goto lbl_1000
                                    // 1 sources

                                    {
                                        v1 = true;
                                        // pseudo: GOTO lbl67
                                    }
                                }
                                break block98;
                                // 2 sources

                                {
                                    v1 = false;
                                }
                            }
                            v10 = new Object[2];
                            v10[1] = var8_5;
                            v10[0] = v1;
                            v11 /* !! */  = StringDecryptor.a("r", (Object)v10, (long)3180279262506889638L, (long)var2_2);
                            if (var22_12 == null) {
                                try {
                                    if (v11 /* !! */  != false) {
                                        return false;
                                    }
                                }
                                catch (MatchException v12) {
                                    throw v12;
                                }
                                catch (MatchException v13) {
                                    throw v13;
                                }
                                v14 = new Object[1];
                                v14[0] = var6_4;
                                v15 = new Object[3];
                                v15[2] = this.z.a(v14);
                                v15[1] = StringDecryptor.a("\u00fd", (Object)((R)this.E.a()), (Object)new Object[0], (long)3270032304928560379L, (long)var2_2);
                                v15[0] = var18_10;
                                v11 /* !! */  = (CallSite)tr_.h(v15);
                            }
                            v16 /* !! */  = var23_13 = v11 /* !! */ ;
                            if (var22_12 != null) return (boolean)v16 /* !! */ ;
                            try {
                                if (v16 /* !! */  != -1) break block90;
                            }
                            catch (MatchException v17) {
                                throw v17;
                            }
                            catch (MatchException v18) {
                                throw v18;
                            }
                            v16 /* !! */  = (CallSite)false;
                            return (boolean)v16 /* !! */ ;
                        }
                        v19 = new Object[1];
                        v19[0] = var16_9;
                        var24_14 = StringDecryptor.a("\u00fd", (Object)this, (Object)v19, (long)3311613458571743337L, (long)var2_2);
                        v20 = var24_14.isEmpty();
                        v21 = var22_12;
                        if (var2_2 > 0L) {
                            if (v21 == null) {
                                try {
                                    if (!v20) break block91;
                                }
                                catch (MatchException v22) {
                                    throw v22;
                                }
                                catch (MatchException v23) {
                                    throw v23;
                                }
                                v20 = this.K.a();
                            }
                            v21 = var22_12;
                        }
                        if (v21 != null) return v20;
                        try {
                            if (v20 == false) return false;
                        }
                        catch (MatchException v24) {
                            throw v24;
                        }
                        catch (MatchException v25) {
                            throw v25;
                        }
                        v26 = new Object[1];
                        v26[0] = var4_3;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)v26, (long)3359704022376922394L, (long)var2_2);
                        return false;
                    }
                    var25_15 = new ArrayList<HitResult>();
                    var26_16 = var24_14.iterator();
                    while (var26_16.hasNext()) {
                        block99: {
                            block94: {
                                var27_17 = (BlockPos)var26_16.next();
                                v27 /* !! */  = this.B.a();
                                v28 = var22_12;
                                if (var2_2 <= 0L || var2_2 < 0L) break block92;
                                if (v28 != null) break block93;
                                if (!v27 /* !! */ ) break block99;
                                var28_18 = false;
                                var29_20 = this.C.a(new Object[0]);
                                var31_22 = this.D.a(new Object[0]);
                                for (Player var34_24 : ly_.l.level.players()) {
                                    block102: {
                                        block103: {
                                            block100: {
                                                block101: {
                                                    v29 = new Object[2];
                                                    v29[1] = var20_11;
                                                    v29[0] = var34_24;
                                                    v27 /* !! */  = StringDecryptor.a("\u00fd", (Object)this, (Object)v29, (long)3353280124562718349L, (long)var2_2);
                                                    v28 = var22_12;
                                                    if (var2_2 < 0L) break block92;
                                                    if (v28 != null) break block94;
                                                    if (!v27 /* !! */  && var2_2 >= 0L) continue;
                                                    var35_25 = var34_24.blockPosition();
                                                    var36_26 = Math.abs(var35_25.getX() - var27_17.getX());
                                                    var38_27 = Math.abs(var35_25.getZ() - var27_17.getZ());
                                                    var40_28 = Math.abs(var35_25.getY() - var27_17.getY());
                                                    v30 = var36_26 == var29_20 ? 0 : (var36_26 < var29_20 ? -1 : 1);
                                                    v31 = var22_12;
                                                    if (var2_2 < 0L) break block100;
                                                    if (v31 != null) break block101;
                                                    try {
                                                        if (v30 <= 0) {
                                                        }
                                                        // pseudo: GOTO lbl_1000
                                                    }
                                                    catch (MatchException v32) {
                                                        throw v32;
                                                    }
                                                    catch (MatchException v33) {
                                                        throw v33;
                                                    }
                                                    v30 = var38_27 == var29_20 ? 0 : (var38_27 < var29_20 ? -1 : 1);
                                                }
                                                v31 = var22_12;
                                            }
                                            if (var2_2 <= 0L) break block102;
                                            if (v31 != null) break block103;
                                            try {
                                                if (v30 <= 0) {
                                                }
                                                // pseudo: GOTO lbl_1000
                                            }
                                            catch (MatchException v34) {
                                                throw v34;
                                            }
                                            catch (MatchException v35) {
                                                throw v35;
                                            }
                                            v30 = var40_28 == var31_22 ? 0 : (var40_28 < var31_22 ? -1 : 1);
                                        }
                                        v31 = var22_12;
                                    }
                                    if (v31 != null) { /* pseudo: GOTO lbl193 */ }
                                    if (v30 <= 0) {
                                        v30 = (double)true;
lbl193:
                                        // 2 sources

                                        var28_18 = v30;
                                        v36 = var22_12;
                                        if (var2_2 >= 0L) {
                                            if (v36 == null) break;
                                        }
                                    } else lbl_1000:
                                    // 4 sources

                                    {
                                        v36 = var22_12;
                                    }
                                    if (v36 == null) continue;
                                }
                                v37 = var28_18;
                            }
                            if (!v37) continue;
                        }
                        var28_19 = new HashSet<BlockPos>();
                        v38 = new Object[4];
                        v38[3] = d3.NotCrystals;
                        v38[2] = var27_17;
                        v38[1] = var28_19;
                        v38[0] = var14_8;
                        if (!uE.a(v38)) continue;
                        v39 = new Object[3];
                        v39[2] = var27_17;
                        v39[1] = var28_19;
                        v39[0] = var12_7;
                        var29_21 = this.z.a(v39);
                        if (var2_2 > 0L) {
                            try {
                                if (var29_21 == null) continue;
                            }
                            catch (MatchException v40) {
                                throw v40;
                            }
                            catch (MatchException v41) {
                                throw v41;
                            }
                            var25_15.add(var29_21);
                            var28_19.add(var27_17);
                        }
                        if (var2_2 <= 0L) break;
                        v42 = new Object[1];
                        v42[0] = var10_6;
                        if (var25_15.size() < this.z.a(v42)) continue;
                    }
                    v27 /* !! */  = var25_15.isEmpty();
                }
                v28 = var22_12;
            }
            if (v28 != null) return v27 /* !! */ ;
            try {
                if (!v27 /* !! */ ) break block95;
            }
            catch (MatchException v43) {
                throw v43;
            }
            catch (MatchException v44) {
                throw v44;
            }
            v45 = this.K.a();
            if (v45 == false) return false;
            v48 = new Object[1];
            v48[0] = var4_3;
            StringDecryptor.a("\u00fd", (Object)this, (Object)v48, (long)3359704022376922394L, (long)var2_2);
            return false;
        }
        this.M = var25_15.toArray(new HitResult[0]);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        hc_ hc_2;
        long l;
        block34: {
            block33: {
                block31: {
                    ly_ ly_2;
                    block32: {
                        long l10 = (Long)objectArray[0];
                        long l11 = l10 = S ^ l10;
                        long l12 = l11 ^ 0x4C6F38116BCBL;
                        l = l11 ^ 0x43CFCF6F5F1DL;
                        CallSite callSite = StringDecryptor.a("r", (long)-321247537593855526L, (long)l10);
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = this.z.h;
                        objectArray2[1] = this.z.g;
                        objectArray2[0] = this.z.e;
                        st_.a.a(objectArray2);
                        CallSite callSite2 = callSite;
                        ly_ ly_3 = this;
                        if (callSite2 == null) {
                            block29: {
                                try {
                                    Object[] objectArray3 = new Object[1];
                                    objectArray3[0] = l12;
                                    if (StringDecryptor.a("\u00fd", (Object)ly_3, (Object)objectArray3, (long)-394980652079093265L, (long)l10) != false) break block29;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                this.O = null;
                                return false;
                            }
                            ly_3 = this;
                        }
                        if (callSite2 == null) {
                            block30: {
                                try {
                                    if (ly_3.M == null) break block30;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                int n = this.M.length;
                                if (n == 0) break block30;
                                ly_2 = this;
                                if (l10 <= 0L) break block31;
                                if (ly_2.M[0] instanceof BlockHitResult) break block32;
                            }
                            ly_3 = this;
                        }
                        ly_3.O = null;
                        return false;
                    }
                    ly_2 = this;
                }
                ly_2.N = (BlockHitResult)this.M[0];
                try {
                    if (kd_.x.O != null) break block33;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                hc_2 = new hc_(ly_.l.player);
                break block34;
            }
            hc_2 = kd_.x.O;
        }
        hc_ hc_3 = hc_2;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = this.N.getLocation();
        objectArray4[0] = ly_.l.player.getEyePosition();
        hc_ hc_4 = hd_.a(objectArray4);
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = this.z.f.a();
        objectArray5[1] = l;
        objectArray5[0] = hc_4;
        this.O = hc_3.e(objectArray5);
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x288D2387FEB3L;
        long l12 = l10 ^ 0x6DC56EF633CEL;
        long l13 = l10 ^ 0x670AA43A382FL;
        CallSite callSite = StringDecryptor.a("r", (long)-379796809992056598L, (long)l);
        if (callSite == null) {
            block6: {
                try {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l12;
                    if (r1.a(objectArray2)) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l11;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-431489584630601287L, (long)l);
                return;
            }
            this.M = null;
            this.z.g.e(new Object[0]);
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l13;
            this.z.c(objectArray4);
        }
    }

    @Override
    public void l() {
        long l;
        long l10 = l = S ^ 0x20AF17B3BFD8L;
        long l11 = l10 ^ 0x2203EF32C679L;
        long l12 = l10 ^ 0x65DB81FF0AB3L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l12;
        objectArray[0] = this;
        ty_.a(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        this.z.c(objectArray2);
    }

    @EventHandler
    public void a(gO gO2) {
        long l = S ^ 0x4C2ADF23865L;
        long l10 = l ^ 0x49E9D2CE8758L;
        int[] nArray = v__.b();
        boolean bl = this.H.a();
        if (bl) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            this.m(objectArray);
        }
    }

    @EventHandler
    public void a(fY fY2) {
        long l = S ^ 0x22206A273D8BL;
        long l10 = l ^ 0x6F0B151B82B6L;
        int[] nArray = v__.b();
        boolean bl = fY2.d instanceof DeathScreen;
        if (bl) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            this.m(objectArray);
        }
    }

    @EventHandler
    public void a(fV fV2) {
        long l = S ^ 0x65A9D381A4D7L;
        long l10 = l ^ 0x2882ACBD1BEAL;
        Packet packet = fV2.c;
        int[] nArray = v__.b();
        Packet packet2 = packet;
        ClientboundPlayerPositionPacket clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet2;
        int n = this.I.a().booleanValue();
        if (n > 0) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            this.m(objectArray);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gE gE2) {
        boolean bl;
        long l;
        long l10 = l = S ^ 0x74A7FB19118DL;
        long l11 = l10 ^ 0x33C4F6067F7BL;
        long l12 = l10 ^ 0x31D36D55A4E6L;
        long l13 = l10 ^ 0x3F595A45F9B0L;
        long l14 = l10 ^ 0x3736304E086FL;
        int[] nArray = v__.b();
        try {
            if (this.z.a()) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (this.O == null) {
            Object[] objectArray = new Object[2];
            objectArray[1] = l12;
            objectArray[0] = this;
            ty_.a(objectArray);
            this.P.a(new Object[0]);
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l11;
        objectArray[0] = ((R)this.E.a()).a(new Object[0]);
        int n = tr_.i(objectArray);
        try {
            if (n == -1) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        int n10 = ly_.l.player.getInventory().getSelectedSlot();
        if (n10 == n) {
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = n;
            objectArray2[2] = l14;
            objectArray2[1] = 70;
            objectArray2[0] = this;
            ty_.a(objectArray2);
            return;
        }
        try {
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = this.z.i.d(new Object[0]) * 50.0;
            objectArray3[0] = l13;
            bl = this.P.a(objectArray3);
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!bl) return;
        ly_ ly_2 = this;
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = n;
        objectArray4[2] = l14;
        objectArray4[1] = 70;
        objectArray4[0] = ly_2;
        if (!ty_.a(objectArray4)) return;
        this.P.a(new Object[0]);
        this.z.i.e(new Object[0]);
    }

    @EventHandler(priority=78)
    public void a(hb_ hb_2) {
        boolean bl;
        long l;
        int n;
        block10: {
            block9: {
                long l10 = S ^ 0x5C6ABEF80B33L;
                long l11 = l10 ^ 0x26069332EC5FL;
                n = (int)(l11 >>> 32);
                l = l11 << 32 >>> 32;
                int[] nArray = v__.b();
                uC uC2 = this.z;
                if (uC2.d.a() == dZ.Mouse) break block9;
                bl = hb_2.a(new Object[0]);
                break block10;
            }
            return;
        }
        if (!bl) {
            return;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = n;
        objectArray[0] = hc_2 -> {
            long l;
            long l10 = l = S ^ 0x582B01DF14D3L;
            long l11 = l10 ^ 0x6E2F5A2CBBE0L;
            long l12 = l10 ^ 0x54AF388F4CC4L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l11;
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = true;
            objectArray2[2] = hc_2;
            objectArray2[1] = l12;
            objectArray2[0] = lD.b(objectArray);
            BlockHitResult blockHitResult = va_.b(objectArray2);
            int[] nArray = v__.b();
            BlockHitResult blockHitResult2 = blockHitResult;
            boolean bl = blockHitResult2.getDirection() == this.N.getDirection();
            return bl;
        };
        hb_2.a(new Object[]{this.O.c(objectArray)});
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=78)
    public void a(f4 f42) {
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        block44: {
            block43: {
                ly_ ly_2;
                block39: {
                    block42: {
                        block38: {
                            long l16 = l15 = S ^ 0x24019EC6391L;
                            long l17 = l16 ^ 0xA232BA111D1L;
                            l14 = l16 ^ 0x77BA16086A92L;
                            l13 = l16 ^ 0x72BB3EED80EL;
                            l12 = l16 ^ 0x30093EB39D77L;
                            l11 = l16 ^ 0x3444421FCCA2L;
                            l10 = l16 ^ 0xEC420BC3B86L;
                            l = l16 ^ 0x374B1E4C8A5AL;
                            int[] nArray = v__.b();
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l17;
                            try {
                                if (!r1.a(objectArray)) break block38;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (!f42.a(new Object[0])) break block42;
                        }
                        return;
                    }
                    try {
                        if (ly_.l.gui.screen() == null) break block39;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (!(ly_.l.gui.screen() instanceof wo)) {
                        return;
                    }
                }
                if (this.z.a()) break block43;
                try {
                    ly_2 = this;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (ly_2.z.d.a() != dZ.Normal) break block44;
            }
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-2712000230632176373L, (long)l15) == false) {
            return;
        }
        hc_ hc_2 = new hc_(ly_.l.player);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l14;
        hc_ hc_3 = this.O.b(objectArray2);
        hc_ hc_4 = hc_3.h(new Object[]{hc_2});
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = hc_4;
        objectArray3[0] = l13;
        Pair[] pairArray = hc_.a(objectArray3);
        Pair pair = pairArray[0];
        Pair[] pairArray2 = pairArray;
        int n = pairArray2.length;
        int n10 = 0;
        while (true) {
            block41: {
                BlockHitResult blockHitResult;
                Pair pair2;
                block40: {
                    if (n10 >= n) {
                        f42.d += ((Double)pair.getFirst()).doubleValue();
                        f42.e += ((Double)pair.getSecond()).doubleValue();
                        f42.b(new Object[]{true});
                        return;
                    }
                    pair2 = pairArray2[n10];
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l11;
                    Object[] objectArray5 = new Object[3];
                    objectArray5[2] = pair2;
                    objectArray5[1] = hc_2;
                    objectArray5[0] = l;
                    Object[] objectArray6 = new Object[4];
                    objectArray6[3] = true;
                    objectArray6[2] = hc_.l(objectArray5);
                    objectArray6[1] = l10;
                    objectArray6[0] = lD.b(objectArray4);
                    blockHitResult = va_.b(objectArray6);
                    try {
                        if (blockHitResult.getType() != HitResult.Type.MISS) break block40;
                        break block41;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                }
                if (blockHitResult.getBlockPos() == this.N.getBlockPos() && blockHitResult.getDirection() == this.N.getDirection()) {
                    pair = pair2;
                }
            }
            ++n10;
        }
    }

    @EventHandler(priority=78)
    public void a(RotationEvent rotationEvent) {
        long l = S ^ 0x38EFCD05FE87L;
        long l10 = l ^ 0x55330AEF6075L;
        int[] nArray = v__.b();
        boolean bl = this.z.b();
        if (bl) {
            HitResult hitResult = this.M[0];
            Vec3 vec3 = hitResult.getLocation();
            Object[] objectArray = new Object[2];
            objectArray[1] = vec3;
            objectArray[0] = l10;
            rotationEvent.c(objectArray);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=76)
    public void a(gH var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object[] v13 = new Object[0];
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object[] v19 = new Object[0];
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object[] v22 = new Object[0];
        Object[] v23 = new Object[0];
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v29 = null;
        boolean v3 = false;
        Object[] v31 = new Object[0];
        Object[] v32 = new Object[0];
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object[] v36 = new Object[0];
        Object[] v37 = new Object[0];
        Object[] v38 = new Object[0];
        Object v39 = null;
        Object[] v4 = new Object[0];
        Object v40 = null;
        Object v41 = null;
        Object[] v43 = new Object[0];
        Object v45 = null;
        Object[] v47 = new Object[0];
        Object[] v49 = new Object[0];
        Object v5 = null;
        Object[] v50 = new Object[0];
        Object v51 = null;
        Object v52 = null;
        Object v53 = null;
        Object[] v54 = new Object[0];
        Object[] v55 = new Object[0];
        Object[] v56 = new Object[0];
        Object[] v57 = new Object[0];
        Object[] v58 = new Object[0];
        Object[] v59 = new Object[0];
        Object v6 = null;
        Object v60 = null;
        Object v61 = null;
        Object v62 = null;
        boolean v63 = false;
        Object[] v64 = new Object[0];
        Object v65 = null;
        Object v66 = null;
        Object v67 = null;
        Object v68 = null;
        Object v69 = null;
        Object[] v7 = new Object[0];
        Object[] v70 = new Object[0];
        Object[] v71 = new Object[0];
        Object[] v72 = new Object[0];
        Object[] v73 = new Object[0];
        Object v74 = null;
        Object v75 = null;
        Object[] v76 = new Object[0];
        Object[] v8 = new Object[0];
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        long var20_11 = 0L;
        long var22_12 = 0L;
        long var24_13 = 0L;
        long var26_14 = 0L;
        long var28_15 = 0L;
        long var2_2 = 0L;
        long var30_16 = 0L;
        long var32_17 = 0L;
        long var34_18 = 0L;
        long var36_19 = 0L;
        long var38_20 = 0L;
        long var40_21 = 0L;
        long var42_22 = 0L;
        long var44_23 = 0L;
        Object var46_31 = null;
        Object var47_32 = null;
        boolean var48_33 = false;
        Object var49_34 = null;
        long var4_3 = 0L;
        Object var50_24 = null;
        Object var51_25 = null;
        Object var51_26 = null;
        Object var52_27 = null;
        Object var52_28 = null;
        Object var53_29 = null;
        Object var53_30 = null;
        Object var54_35 = null;
        Object var55_36 = null;
        Object var56_37 = null;
        Object var57_38 = null;
        Object var58_39 = null;
        Object var59_40 = null;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block129: {
            block136: {
                block135: {
                    block138: {
                        block134: {
                            block133: {
                                block132: {
                                    block131: {
                                        block130: {
                                            v0 = var2_2 = ly_.S ^ 28475575117379L;
                                            var4_3 = v0 ^ 53901899759099L;
                                            var6_4 = v0 ^ 103933671721141L;
                                            var8_5 = v0 ^ 41155240429702L;
                                            var10_6 = v0 ^ 24681908767121L;
                                            var12_7 = v0 ^ 30000414416866L;
                                            var14_8 = v0 ^ 28455487371213L;
                                            var16_9 = v0 ^ 51894963354257L;
                                            var18_10 = v0 ^ 52646223907184L;
                                            var20_11 = v0 ^ 55025702735136L;
                                            var22_12 = v0 ^ 90277491953278L;
                                            var24_13 = v0 ^ 49119182192160L;
                                            var26_14 = v0 ^ 131732893959435L;
                                            var28_15 = v0 ^ 20121183661342L;
                                            var30_16 = v0 ^ 26878268749037L;
                                            var32_17 = v0 ^ 44151938138787L;
                                            var34_18 = v0 ^ 66635688385146L;
                                            var36_19 = v0 ^ 44044049434419L;
                                            var38_20 = v0 ^ 89944992275481L;
                                            var40_21 = v0 ^ 113085789148801L;
                                            var42_22 = v0 ^ 118819257324304L;
                                            var44_23 = v0 ^ 23509675441748L;
                                            var50_24 = v__.b();
                                            try {
                                                if (this.z.c.a().booleanValue()) {
                                                }
                                                // pseudo: GOTO lbl_1000
                                            }
                                            catch (MatchException v1) {
                                                throw v1;
                                            }
                                            catch (MatchException v2) {
                                                throw v2;
                                            }
                                            if (this.z.a()) {
                                                v3 = true;
                                            } else lbl_1000:
                                            // 2 sources

                                            {
                                                v3 = false;
                                            }
                                            v4 = new Object[2];
                                            v4[1] = var30_16;
                                            v4[0] = v3;
                                            try {
                                                if (lc_.a(v4) != false) return;
                                            }
                                            catch (MatchException v5) {
                                                throw v5;
                                            }
                                            catch (MatchException v6) {
                                                throw v6;
                                            }
                                            v7 = new Object[1];
                                            v7[0] = var26_14;
                                            v8 = new Object[3];
                                            v8[2] = this.z.d(new Object[0]);
                                            v8[1] = this.z.a((Object[])v7).type;
                                            v8[0] = var36_19;
                                            if (var1_1.b(v8)) {
                                                return;
                                            }
                                            try {
                                                if (this.M == null) {
                                                    return;
                                                }
                                            }
                                            catch (MatchException v9) {
                                                throw v9;
                                            }
                                            catch (MatchException v10) {
                                                throw v10;
                                            }
                                            try {
                                                if (!this.z.b()) break block129;
                                            }
                                            catch (MatchException v11) {
                                                throw v11;
                                            }
                                            catch (MatchException v12) {
                                                throw v12;
                                            }
                                            v13 = new Object[1];
                                            v13[0] = var20_11;
                                            this.z.a(v13);
                                            try {
                                                if (this.N == null) break block130;
                                            }
                                            catch (MatchException v14) {
                                                throw v14;
                                            }
                                            catch (MatchException v15) {
                                                throw v15;
                                            }
                                            v16 = this;
                                            if (v16.O != null) break block131;
                                        }
                                        try {
                                            v19 = new Object[1];
                                            v19[0] = var14_8;
                                            if (this.z.e(v19) != false) return;
                                        }
                                        catch (MatchException v20) {
                                            throw v20;
                                        }
                                        catch (MatchException v21) {
                                            throw v21;
                                        }
                                        v22 = new Object[1];
                                        v22[0] = var12_7;
                                        this.z.c(v22);
                                        return;
                                    }
                                    v23 = new Object[2];
                                    v23[1] = var6_4;
                                    v23[0] = ((R)this.E.a()).a(new Object[0]);
                                    var51_25 = tr_.i(v23);
                                    try {
                                        if (var51_25 == -1) break block132;
                                    }
                                    catch (MatchException v24) {
                                        throw v24;
                                    }
                                    catch (MatchException v25) {
                                        throw v25;
                                    }
                                    v26 = ly_.l.player.getInventory().getSelectedSlot();
                                    if (v26 == var51_25) break block133;
                                }
                                v29 = this;
                                v31 = new Object[1];
                                v31[0] = var14_8;
                                if (!v29.z.e(v31)) {
                                    v32 = new Object[1];
                                    v32[0] = var12_7;
                                    this.z.c(v32);
                                }
                                this.M = null;
                                this.N = null;
                                this.Q.a(new Object[0]);
                                return;
                            }
                            try {
                                if (kd_.x.O != null) break block134;
                            }
                            catch (MatchException v33) {
                                throw v33;
                            }
                            catch (MatchException v34) {
                                throw v34;
                            }
                            v35 = new hc_(ly_.l.player);
                            break block138;
                        }
                        v35 = kd_.x.O;
                    }
                    var52_27 = v35;
                    v36 = new Object[1];
                    v36[0] = var18_10;
                    v37 = new Object[4];
                    v37[3] = true;
                    v37[2] = var52_27;
                    v37[1] = var44_23;
                    v37[0] = lD.b(v36);
                    var53_29 = va_.b(v37);
                    v38 = new Object[3];
                    v38[2] = var24_13;
                    v38[1] = var53_29;
                    v38[0] = this.N;
                    try {
                        if (!jX.a(v38)) break block135;
                    }
                    catch (MatchException v39) {
                        throw v39;
                    }
                    catch (MatchException v40) {
                        throw v40;
                    }
                    v41 = this;
                    v43 = new Object[2];
                    v43[1] = this.z.j.d(new Object[0]) * 50.0;
                    v43[0] = var22_12;
                    if (!v41.Q.a(v43)) break block136;
                    v45 = this;
                    v47 = new Object[2];
                    v47[1] = var8_5;
                    v47[0] = this.N;
                    if (!v45.z.c(v47)) break block136;
                    ((KeyBindingAccessor)ly_.l.options.keyUse).setClickCount(1);
                    v49 = new Object[1];
                    v49[0] = var16_9;
                    this.z.b(v49);
                    this.Q.a(new Object[0]);
                    this.z.j.e(new Object[0]);
                    v50 = new Object[2];
                    v50[1] = this.N;
                    v50[0] = var38_20;
                    this.y.a(v50);
                    break block136;
                }
                try {
                    v51 = this;
                }
                catch (MatchException v52) {
                    throw v52;
                }
                catch (MatchException v53) {
                    throw v53;
                }
                v54 = new Object[1];
                v54[0] = var14_8;
                if (!v51.z.e(v54)) {
                    v55 = new Object[1];
                    v55[0] = var12_7;
                    this.z.c(v55);
                }
                this.Q.a(new Object[0]);
            }
            this.M = null;
            this.N = null;
            return;
        }
        v56 = new Object[2];
        v56[1] = true;
        v56[0] = var10_6;
        var51_26 = vd_.a.a(v56);
        for (var52_28 = 0; var52_28 < this.M.length; ++var52_28) {
            block137: {
                var53_30 = this.M[var52_28];
                if (var53_30.getType() != HitResult.Type.BLOCK) continue;
                v57 = new Object[1];
                v57[0] = var28_15;
                v58 = new Object[3];
                v58[2] = this.z.a(v57);
                v58[1] = ((R)this.E.a()).a(new Object[0]);
                v58[0] = var40_21;
                var54_35 = tr_.h(v58);
                if (var54_35 == -1) {
                    this.M = null;
                    break;
                }
                var55_36 = (BlockHitResult)var53_30;
                v59 = new Object[1];
                v59[0] = var28_15;
                v60 = this.z.a(v59);
                try {
                    if (this.z.v.a().booleanValue()) {
                    }
                    // pseudo: GOTO lbl_1000
                }
                catch (MatchException v61) {
                    throw v61;
                }
                catch (MatchException v62) {
                    throw v62;
                }
                if (this.z.v.e(new Object[0])) {
                    v63 = true;
                } else lbl_1000:
                // 2 sources

                {
                    v63 = false;
                }
                v64 = new Object[4];
                v64[3] = v63;
                v64[2] = var54_35;
                v64[1] = var34_18;
                v64[0] = v60;
                try {
                    if (this.L.b(v64)) break block137;
                }
                catch (MatchException v65) {
                    throw v65;
                }
                catch (MatchException v66) {
                    throw v66;
                }
                this.M = null;
                break;
            }
            if (var52_28 > 0) {
                try {
                    v67 = this;
                }
                catch (MatchException v68) {
                    throw v68;
                }
                catch (MatchException v69) {
                    throw v69;
                }
                v70 = new Object[2];
                v70[1] = var53_30.getLocation();
                v70[0] = var32_17;
                if (!v67.z.b(v70)) {
                    v71 = new Object[1];
                    v71[0] = var4_3;
                    this.L.a(v71);
                    this.M = null;
                    return;
                }
            }
            if (!(var57_38 = ly_.l.level.getBlockState(var56_37 = var55_36.getBlockPos()).isAir())) {
                var56_37 = var56_37.relative(var55_36.getDirection());
            }
            var58_39 = var51_26.containsKey(var56_37) != false && var56_37.equals(((ClientPlayerInteractionManagerAccessor)ly_.l.gameMode).getDestroyBlockPos()) == false;
            var59_40 = new AABB(var56_37);
            // pseudo: if (!ly_.l.level.getEntitiesOfClass(EndCrystal.class, var59_40, (Predicate<EndCrystal>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onInteract$0(net.minecraft.world.entity.boss.enderdragon.EndCrystal ), (Lnet/minecraft/world/entity/boss/enderdragon/EndCrystal;)Z)()).isEmpty()) {
                var58_39 = true;
            }
            var46_31 = var54_35 == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
            var47_32 = var55_36;
            var48_33 = false;
            var49_34 = this.z.w.a();
            v72 = new Object[7];
            v72[6] = var46_31;
            v72[5] = var47_32;
            v72[4] = var48_33;
            v72[3] = var49_34;
            v72[2] = var42_22;
            v72[1] = d2.Packet;
            v72[0] = this;
            var1_1.e(v72);
            v73 = new Object[2];
            v73[1] = var55_36;
            v73[0] = var38_20;
            this.y.a(v73);
            this.R = this.z.b(new Object[0]);
            try {
                if (!var58_39) continue;
            }
            catch (MatchException v74) {
                throw v74;
            }
            catch (MatchException v75) {
                throw v75;
            }
            uE.a.remove(var56_37);
        v76 = new Object[1];
        v76[0] = var4_3;
        this.L.a(v76);
        this.M = null;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    }
    private List c(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v2816341 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object var10_9 = null;
        Object var11_10 = null;
        Object var12_11 = null;
        Object var13_12 = null;
        long var2_2 = 0L;
        Object var4_5 = null;
        Object var5_3 = null;
        Object var6_4 = null;
        Object var7_6 = null;
        Object var8_7 = null;
        Object var9_8 = null;
        var2_2 = (Long)var1_1[0];
        var2_2 = ly_.S ^ var2_2;
        var5_3 = new ArrayList<BlockPos>();
        var6_4 = ly_.l.player.blockPosition();
        var4_5 = StringDecryptor.a("r", (long)-3813444966152543933L, (long)var2_2);
        var7_6 = (int)Math.ceil(this.z.o.a(new Object[0]) + 1.0);
        var8_7 = 3;
        var9_8 = ly_.l.player.getBoundingBox();
        var10_9 = var6_4.getX() - var7_6;
        while (var10_9 < var6_4.getX() + var7_6) {
            block22: {
                v0 = var6_4;
                if (var4_5 != null) return (List)v0;
                for (var11_10 = (v2816341).getY() - var8_7; var11_10 < var6_4.getY() + var8_7; ++var11_10) {
                    v1 = var12_11 = var6_4.getZ() - var7_6;
                    while (var12_11 < var6_4.getZ() + var7_6) {
                        block23: {
                            block24: {
                                block21: {
                                    block19: {
                                        block20: {
                                            var13_12 = new BlockPos(var10_9, var11_10, var12_11);
                                            v2 = var4_5;
                                            if (var2_2 <= 0L) break block23;
                                            if (v2 != null) break block24;
                                            v1 = (int)var9_8.intersects(var13_12.getX(), var13_12.getY(), var13_12.getZ(), var13_12.getX() + 1, var13_12.getY() + 1, var13_12.getZ() + 1);
                                            if (var2_2 < 0L) continue;
                                            if (var2_2 < 0L) { /* pseudo: GOTO lbl27 */ }
                                            if (v1 != 0) break block21;
                                            try {
                                                v3 = WorldHelper.isHole(var13_12, this.A.a());
lbl27:
                                                // 2 sources

                                                v4 = var4_5;
                                                if (var2_2 < 0L) break block19;
                                                if (v4 != null) break block20;
                                            }
                                            catch (MatchException v5) {
                                                throw v5;
                                            }
                                            catch (MatchException v6) {
                                                throw v6;
                                            }
                                            if (!v3) break block21;
                                            v3 = ly_.l.level.getBlockState(var13_12).getFluidState().isEmpty();
                                        }
                                        v4 = var4_5;
                                    }
                                    if (v4 == null && (v3 || var2_2 <= 0L)) {
                                        v3 = var5_3.add(var13_12);
                                    }
                                }
                                ++var12_11;
                            }
                            v2 = var4_5;
                        }
                        if (v2 == null) continue;
                    }
                    v0 = var4_5;
                    if (var2_2 > 0L) {
                        if (v0 == null) continue;
                    }
                    break block22;
                }
                ++var10_9;
                v0 = var4_5;
                if (var2_2 <= 0L) return (List)v0;
            }
            if (v0 == null) continue;
        }
        // pseudo: v0 = var5_3.stream().sorted(Comparator.comparing((Function<BlockPos, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$getHoleBlocks$0(net.minecraft.core.BlockPos ), (Lnet/minecraft/core/BlockPos;)Ljava/lang/Double;)()));
        if (var2_2 < 0L) return (List)v0;
        v0 = v0.collect(Collectors.toList());
        return (List)v0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    @EventHandler
    public void a(gJ gJ2) {
        long l = S ^ 0x152DB48F0F13L;
        long l10 = l ^ 0x5806CBB3B02EL;
        int[] nArray = v__.b();
        ly_ ly_2 = this;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        ly_2.m(objectArray);
    }

    private static /* synthetic */ Double lambda$getHoleBlocks$0(BlockPos blockPos) {
        return ly_.l.player.getEyePosition().distanceTo(new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5));
    }

    private static /* synthetic */ boolean lambda$onInteract$0(EndCrystal endCrystal) {
        return true;
    }

    static {
        S = 92557396917848L;
        V = new HashMap(13);
        x = new ly_();
    }

    private static String b(byte[] byArray) {
        int n = 0;
        int n10 = byArray.length;
        char[] cArray = new char[n10];
        for (int i = 0; i < n10; ++i) {
            char c;
            int n11 = 0xFF & byArray[i];
            if (n11 < 192) {
                cArray[n++] = (char)n11;
                continue;
            }
            if (n11 < 224) {
                c = (char)((char)(n11 & 0x1F) << 6);
                n11 = byArray[++i];
                c = (char)(c | (char)(n11 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n10 - 2) continue;
            c = (char)((char)(n11 & 0xF) << 12);
            n11 = byArray[++i];
            c = (char)(c | (char)(n11 & 0x3F) << 6);
            n11 = byArray[++i];
            c = (char)(c | (char)(n11 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

