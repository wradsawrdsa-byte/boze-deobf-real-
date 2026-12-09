/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.BooleanOption;
import dev.boze.client.Boze;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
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
import dev.boze.client.md_;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.r1;
import dev.boze.client.rP;
import dev.boze.client.s7;
import dev.boze.client.s_;
import dev.boze.client.st_;
import dev.boze.client.tE;
import dev.boze.client.tr_;
import dev.boze.client.ty_;
import dev.boze.client.uA;
import dev.boze.client.uC;
import dev.boze.client.uE;
import dev.boze.client.uX;
import dev.boze.client.uy_;
import dev.boze.client.v__;
import dev.boze.client.va_;
import dev.boze.client.vd_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ll_
extends Module {
    public static final ll_ x;
    private final uA y;
    private final uC z;
    private final BooleanOption A;
    private final BooleanOption B;
    private final rP C;
    private final BooleanOption D;
    private final BooleanOption E;
    private final BooleanOption F;
    private final BooleanOption G;
    private final BooleanOption H;
    private final uX I;
    private final tE J;
    private HitResult[] K;
    private BlockHitResult L;
    private hc_ M;
    private final Timer N;
    private final Timer O;
    private int P;
    private Entity Q;
    private static final long R;
    private static final Map U;

    private ll_() {
        long l;
        long l10 = l = R ^ 0x2C60C0021F82L;
        long l11 = l10 ^ 0x56F3A6AD5880L;
        long l12 = l10 ^ 0x14B6849E8390L;
        super("AutoWeb", "Automatically places webs inside enemies", ModuleCategory.Combat, l12);
        this.y = new uA();
        this.z = new uC();
        this.A = new BooleanOption("Predictive", false, "Only web when target leaving hole");
        this.B = new BooleanOption("Double", false, "Double (tall) web");
        this.C = new rP("AutoDisable", "Auto disable settings");
        this.D = new BooleanOption("OnJump", false, l11, "Disable when you jump", (Option)this.C);
        this.E = new BooleanOption("OnStep", false, l11, "Disable when you step", (Option)this.C);
        this.F = new BooleanOption("OnTP", false, l11, "Disable when you teleport/chorus", (Option)this.C);
        this.G = new BooleanOption("OnDeath", true, l11, "Disable when you die", (Option)this.C);
        this.H = new BooleanOption("WhenDone", false, l11, "Disable when done webbing", (Option)this.C);
        this.I = new uX().a(new Object[0]);
        this.J = new tE(this, 76);
        this.K = null;
        this.L = null;
        this.N = new Timer();
        this.O = new Timer();
        this.P = 0;
        this.Q = null;
        Boze.d.subscribe(this.y);
        this.p = true;
        this.j(new Object[]{this.y.k});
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
        Object[] v26 = new Object[0];
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object[] v30 = new Object[0];
        Object v31 = null;
        Object v32 = null;
        Object[] v33 = new Object[0];
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object[] v37 = new Object[0];
        Object[] v39 = new Object[0];
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object v42 = null;
        Object v43 = null;
        Object[] v45 = new Object[0];
        Object[] v46 = new Object[0];
        Object v47 = null;
        Object v48 = null;
        Object v49 = null;
        Object v50 = null;
        Object v51 = null;
        Object[] v54 = new Object[0];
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
        Object var29_19 = null;
        long var2_2 = 0L;
        Object var30_20 = null;
        Object var31_21 = null;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block112: {
            block106: {
                block107: {
                    block105: {
                        block115: {
                            block113: {
                                block114: {
                                    block103: {
                                        block104: {
                                            var2_2 = (Long)var1_1[0];
                                            v0 = var2_2 = ll_.R ^ var2_2;
                                            var4_3 = v0 ^ 121362160303434L;
                                            var6_4 = v0 ^ 74711445509815L;
                                            var8_5 = v0 ^ 44953338349866L;
                                            var10_6 = v0 ^ 38329402495193L;
                                            var12_7 = v0 ^ 34560443781681L;
                                            var14_8 = v0 ^ 81714622293874L;
                                            var16_9 = v0 ^ 58625667065031L;
                                            var18_10 = v0 ^ 50017457348693L;
                                            var20_11 = v0 ^ 101668344050357L;
                                            var22_12 = StringDecryptor.a("r", (long)4126412428448305939L, (long)var2_2);
                                            v1 = this.D.a();
                                            if (var22_12 == null) {
                                                block102: {
                                                    try {
                                                        if (!v1) break block102;
                                                    }
                                                    catch (MatchException v2) {
                                                        throw v2;
                                                    }
                                                    catch (MatchException v3) {
                                                        throw v3;
                                                    }
                                                    v1 = ll_.l.player.input.keyPresses.jump();
                                                    v4 = var22_12;
                                                    if (var2_2 < 0L) break block103;
                                                    if (v4 != null) break block104;
                                                    if (!v1) break block102;
                                                    v7 = new Object[1];
                                                    v7[0] = var4_3;
                                                    StringDecryptor.a("\u00fd", (Object)this, (Object)v7, (long)4177735646921370176L, (long)var2_2);
                                                    return false;
                                                }
                                                v1 = this.z.c.a();
                                            }
                                        }
                                        v4 = var22_12;
                                    }
                                    if (var2_2 <= 0L) break block113;
                                    if (v4 != null) break block114;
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
                            break block115;
                            // 2 sources

                            {
                                v1 = false;
                            }
                        }
                        v10 = new Object[2];
                        v10[1] = var10_6;
                        v10[0] = v1;
                        v11 /* !! */  = StringDecryptor.a("r", (Object)v10, (long)4285388685777938172L, (long)var2_2);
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
                            v14[0] = var8_5;
                            v15 = new Object[3];
                            v15[2] = this.z.a(v14);
                            v15[1] = uy_.b;
                            v15[0] = var20_11;
                            v11 /* !! */  = (CallSite)tr_.h(v15);
                        }
                        v16 /* !! */  = var23_13 = v11 /* !! */ ;
                        if (var22_12 != null) return (boolean)v16 /* !! */ ;
                        try {
                            if (v16 /* !! */  != -1) break block105;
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
                    v19[0] = var12_7;
                    var24_14 = StringDecryptor.a("\u00fd", (Object)this, (Object)v19, (long)4149816103524686872L, (long)var2_2);
                    this.Q = null;
                    var25_15 = new ArrayList<Object>();
                    var26_16 = var24_14.iterator();
                    while (var26_16.hasNext()) {
                        block111: {
                            block110: {
                                block116: {
                                    block108: {
                                        block109: {
                                            var27_17 = (LivingEntity)var26_16.next();
                                            var28_18 = BlockPos.containing(var27_17.position());
                                            v20 = this.A.a();
                                            v21 = var22_12;
                                            if (var2_2 <= 0L) break block106;
                                            if (v21 != null) break block107;
                                            try {
                                                v22 = var22_12;
                                                if (var2_2 < 0L) break block108;
                                                if (v22 != null) break block109;
                                            }
                                            catch (MatchException v23) {
                                                throw v23;
                                            }
                                            catch (MatchException v24) {
                                                throw v24;
                                            }
                                            if (!v20) break block110;
                                            v26 = new Object[3];
                                            v26[2] = var27_17;
                                            v26[1] = true;
                                            v26[0] = var6_4;
                                            v27 = (double)s_.b(v26);
                                        }
                                        if (var2_2 < 0L) break block116;
                                        v22 = var22_12;
                                    }
                                    if (v22 == null) {
                                        try {
                                            if (v27 == false) {
                                                continue;
                                            }
                                        }
                                        catch (MatchException v28) {
                                            throw v28;
                                        }
                                        catch (MatchException v29) {
                                            throw v29;
                                        }
                                        cfr_temp_0 = var27_17.yo - var27_17.getY();
                                        v27 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                    }
                                }
                                if (v27 >= 0) continue;
                            }
                            var29_19 = new HashSet<Object>();
                            v30 = new Object[4];
                            v30[3] = d3.Off;
                            v30[2] = var28_18;
                            v30[1] = var29_19;
                            v30[0] = var18_10;
                            try {
                                if (!uE.a(v30)) break block111;
                            }
                            catch (MatchException v31) {
                                throw v31;
                            }
                            catch (MatchException v32) {
                                throw v32;
                            }
                            v33 = new Object[3];
                            v33[2] = var28_18;
                            v33[1] = var29_19;
                            v33[0] = var16_9;
                            var30_20 = this.z.a(v33);
                            if (var2_2 <= 0L) { /* pseudo: GOTO lbl182 */ }
                            if (var30_20 == null) break block111;
                            try {
                                var25_15.add(var30_20);
                                var29_19.add(var28_18);
lbl182:
                                // 2 sources

                                v34 = var25_15.size();
                            }
                            catch (MatchException v35) {
                                throw v35;
                            }
                            catch (MatchException v36) {
                                throw v36;
                            }
                            v37 = new Object[1];
                            v37[0] = var14_8;
                            if (v34 >= this.z.a(v37)) {
                                break;
                            }
                        }
                        if (!this.B.a().booleanValue()) continue;
                        var30_20 = var28_18.above();
                        v39 = new Object[4];
                        v39[3] = d3.Off;
                        v39[2] = var30_20;
                        v39[1] = var29_19;
                        v39[0] = var18_10;
                        v40 = uE.a(v39);
                        if (var2_2 > 0L) {
                            try {
                                if (!v40) continue;
                            }
                            catch (MatchException v41) {
                                throw v41;
                            }
                            catch (MatchException v42) {
                                throw v42;
                            }
                            v43 = this.z;
                            v40 = v43.b();
                        }
                        if (v40) {
                            va_.a = ClipContext.Block.OUTLINE;
                        }
                        v45 = new Object[3];
                        v45[2] = var30_20;
                        v45[1] = var29_19;
                        v45[0] = var16_9;
                        var31_21 = this.z.a(v45);
                        if (var2_2 > 0L && this.z.b()) {
                            va_.a = ClipContext.Block.COLLIDER;
                        }
                        if (var2_2 < 0L) { /* pseudo: GOTO lbl238 */ }
                        if (var31_21 == null) continue;
                        try {
                            var25_15.add(var31_21);
                            var29_19.add(var30_20);
// label lbl238
                            // 2 sources

                            v46 = new Object[1];
                            v46[0] = var14_8;
                            if (var25_15.size() < this.z.a(v46)) continue;
                            break;
                        }
                        catch (MatchException v47) {
                            throw v47;
                        }
                        catch (MatchException v48) {
                            throw v48;
                        }
                    }
                    v20 = var25_15.isEmpty();
                }
                v21 = var22_12;
            }
            if (v21 != null) return v20;
            try {
                if (!v20) break block112;
            }
            catch (MatchException v49) {
                throw v49;
            }
            catch (MatchException v50) {
                throw v50;
            }
            v51 = this.H.a();
            if (v51 == false) return false;
            v54 = new Object[1];
            v54[0] = var4_3;
            StringDecryptor.a("\u00fd", (Object)this, (Object)v54, (long)4177735646921370176L, (long)var2_2);
            return false;
        }
        this.K = var25_15.toArray(new HitResult[0]);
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
                    ll_ ll_2;
                    block32: {
                        long l10 = (Long)objectArray[0];
                        long l11 = l10 = R ^ l10;
                        long l12 = l11 ^ 0x190508E3BA8BL;
                        l = l11 ^ 0x50F76F7F7A81L;
                        CallSite callSite = StringDecryptor.a("r", (long)-2443589646950599610L, (long)l10);
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = this.z.h;
                        objectArray2[1] = this.z.g;
                        objectArray2[0] = this.z.e;
                        st_.a.a(objectArray2);
                        CallSite callSite2 = callSite;
                        ll_ ll_3 = this;
                        if (callSite2 == null) {
                            block29: {
                                try {
                                    Object[] objectArray3 = new Object[1];
                                    objectArray3[0] = l12;
                                    if (StringDecryptor.a("\u00fd", (Object)ll_3, (Object)objectArray3, (long)-2333204248442947288L, (long)l10) != false) break block29;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                this.M = null;
                                return false;
                            }
                            ll_3 = this;
                        }
                        if (callSite2 == null) {
                            block30: {
                                try {
                                    if (ll_3.K == null) break block30;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                int n = this.K.length;
                                if (n == 0) break block30;
                                ll_2 = this;
                                if (l10 < 0L) break block31;
                                if (ll_2.K[0] instanceof BlockHitResult) break block32;
                            }
                            ll_3 = this;
                        }
                        ll_3.M = null;
                        return false;
                    }
                    ll_2 = this;
                }
                ll_2.L = (BlockHitResult)this.K[0];
                try {
                    if (kd_.x.O != null) break block33;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                hc_2 = new hc_(ll_.l.player);
                break block34;
            }
            hc_2 = kd_.x.O;
        }
        hc_ hc_3 = hc_2;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = this.L.getLocation();
        objectArray4[0] = ll_.l.player.getEyePosition();
        hc_ hc_4 = hd_.a(objectArray4);
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = this.z.f.a();
        objectArray5[1] = l;
        objectArray5[0] = hc_4;
        this.M = hc_3.e(objectArray5);
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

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
            this.K = null;
            this.z.g.e(new Object[0]);
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l13;
            this.z.c(objectArray4);
            this.Q = null;
        }
    }

    @Override
    public void l() {
        long l;
        long l10 = l = R ^ 0x3B9033575C5EL;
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
        long l = R ^ 0x7A3C8F5AB61L;
        long l10 = l ^ 0x51B7932DF7DAL;
        int[] nArray = v__.b();
        boolean bl = this.E.a();
        if (bl) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            this.m(objectArray);
        }
    }

    @EventHandler
    public void a(fY fY2) {
        long l = R ^ 0x2EA018D98CCBL;
        long l10 = l ^ 0x78B44301D070L;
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
        long l = R ^ 0x35E88B245A22L;
        long l10 = l ^ 0x63FCD0FC0699L;
        Packet packet = fV2.c;
        int[] nArray = v__.b();
        Packet packet2 = packet;
        ClientboundPlayerPositionPacket clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet2;
        int n = this.F.a().booleanValue();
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
        long l10 = l = R ^ 0x67D203C4EE4CL;
        long l11 = l10 ^ 0x3B8E2A3F633CL;
        long l12 = l10 ^ 0x3999B16CB8A1L;
        long l13 = l10 ^ 0x3713867CE5F7L;
        long l14 = l10 ^ 0x3F7CEC771428L;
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
        if (this.M == null) {
            Object[] objectArray = new Object[2];
            objectArray[1] = l12;
            objectArray[0] = this;
            ty_.a(objectArray);
            this.N.a(new Object[0]);
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l11;
        objectArray[0] = uy_.b;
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
        int n10 = ll_.l.player.getInventory().getSelectedSlot();
        if (n10 == n) {
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = n;
            objectArray2[2] = l14;
            objectArray2[1] = 76;
            objectArray2[0] = this;
            ty_.a(objectArray2);
            return;
        }
        try {
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = this.z.i.d(new Object[0]) * 50.0;
            objectArray3[0] = l13;
            bl = this.N.a(objectArray3);
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!bl) return;
        ll_ ll_2 = this;
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = n;
        objectArray4[2] = l14;
        objectArray4[1] = 76;
        objectArray4[0] = ll_2;
        if (!ty_.a(objectArray4)) return;
        this.N.a(new Object[0]);
        this.z.i.e(new Object[0]);
    }

    @EventHandler(priority=78)
    public void a(hb_ hb_2) {
        boolean bl;
        long l;
        int n;
        block10: {
            block9: {
                long l10 = R ^ 0x515FEE58A95AL;
                long l11 = l10 ^ 0x300CE776ADB0L;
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
            long l10 = l = R ^ 0x30AF6900740EL;
            long l11 = l10 ^ 0x1D94161738BBL;
            long l12 = l10 ^ 0x271474B4CF9FL;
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
            boolean bl = blockHitResult2.getDirection() == this.L.getDirection();
            return bl;
        };
        hb_2.a(new Object[]{this.M.c(objectArray)});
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
                ll_ ll_2;
                block39: {
                    block42: {
                        block38: {
                            long l16 = l15 = R ^ 0x6F28AAB1D250L;
                            l14 = l16 ^ 0x4E592DFE092AL;
                            long l17 = l16 ^ 0x7C74BC184396L;
                            l13 = l16 ^ 0x1ED81B138D5L;
                            l12 = l16 ^ 0x717C24578A49L;
                            l11 = l16 ^ 0x4213D5A69EE5L;
                            l10 = l16 ^ 0x7893B70569C1L;
                            l = l16 ^ 0x411C89F5D81DL;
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
                        if (ll_.l.gui.screen() == null) break block39;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (!(ll_.l.gui.screen() instanceof wo)) {
                        return;
                    }
                }
                if (this.z.a()) break block43;
                try {
                    ll_2 = this;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (ll_2.z.d.a() != dZ.Normal) break block44;
            }
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l14;
        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-8564231283258119388L, (long)l15) == false) {
            return;
        }
        hc_ hc_2 = new hc_(ll_.l.player);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l13;
        hc_ hc_3 = this.M.b(objectArray2);
        hc_ hc_4 = hc_3.h(new Object[]{hc_2});
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = hc_4;
        objectArray3[0] = l12;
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
                if (blockHitResult.getBlockPos() == this.L.getBlockPos() && blockHitResult.getDirection() == this.L.getDirection()) {
                    pair = pair2;
                }
            }
            ++n10;
        }
    }

    @EventHandler(priority=78)
    public void a(RotationEvent rotationEvent) {
        long l = R ^ 0x59F01C8A76A0L;
        long l10 = l ^ 0x2F13FF840BD4L;
        int[] nArray = v__.b();
        boolean bl = this.z.b();
        if (bl) {
            HitResult hitResult = this.K[0];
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
        Object[] v101 = new Object[0];
        Object[] v102 = new Object[0];
        Object[] v103 = new Object[0];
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
        Object[] v67 = new Object[0];
        Object v68 = null;
        Object v69 = null;
        Object[] v7 = new Object[0];
        Object v70 = null;
        Object[] v72 = new Object[0];
        Object v73 = null;
        Object v74 = null;
        Object v75 = null;
        Object v76 = null;
        boolean v78 = false;
        Object[] v79 = new Object[0];
        Object[] v8 = new Object[0];
        Object v80 = null;
        Object v81 = null;
        Object v82 = null;
        Object v83 = null;
        boolean v84 = false;
        Object v85 = null;
        Object v86 = null;
        Object v87 = null;
        Object v88 = null;
        Object[] v89 = new Object[0];
        Object v9 = null;
        Object[] v90 = new Object[0];
        Object v91 = null;
        Object v92 = null;
        Object v93 = null;
        Object v94 = null;
        Object v95 = null;
        Object v96 = null;
        Object v97 = null;
        Object v98 = null;
        Object[] v99 = new Object[0];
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
        long var46_24 = 0L;
        long var48_25 = 0L;
        long var4_3 = 0L;
        Object var50_33 = null;
        Object var51_34 = null;
        Object var52_35 = null;
        Object var53_36 = null;
        Object var54_26 = null;
        Object var55_27 = null;
        Object var55_28 = null;
        Object var56_29 = null;
        Object var56_30 = null;
        Object var57_31 = null;
        Object var57_32 = null;
        Object var58_37 = null;
        Object var58_38 = null;
        Object var59_39 = null;
        Object var60_40 = null;
        Object var61_41 = null;
        Object var62_42 = null;
        Object var63_43 = null;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block157: {
            block164: {
                block163: {
                    block170: {
                        block162: {
                            block161: {
                                block160: {
                                    block159: {
                                        block158: {
                                            v0 = var2_2 = ll_.R ^ 93144550927621L;
                                            var4_3 = v0 ^ 113705973339451L;
                                            var6_4 = v0 ^ 9804573925493L;
                                            var8_5 = v0 ^ 126452641865798L;
                                            var10_6 = v0 ^ 70499939361105L;
                                            var12_7 = v0 ^ 84822311270178L;
                                            var14_8 = v0 ^ 87468896902925L;
                                            var16_9 = v0 ^ 133446838719057L;
                                            var18_10 = v0 ^ 133649060700592L;
                                            var20_11 = v0 ^ 18821659936904L;
                                            var22_12 = v0 ^ 110396040488416L;
                                            var24_13 = v0 ^ 4910798530238L;
                                            var26_14 = v0 ^ 134966341523168L;
                                            var28_15 = v0 ^ 65987886424059L;
                                            var30_16 = v0 ^ 36985236991435L;
                                            var32_17 = v0 ^ 74908183889374L;
                                            var34_18 = v0 ^ 85891462274093L;
                                            var36_19 = v0 ^ 138864130189923L;
                                            var38_20 = v0 ^ 117608740893370L;
                                            var40_21 = v0 ^ 138963438006259L;
                                            var42_22 = v0 ^ 8391508391129L;
                                            var44_23 = v0 ^ 53557872737857L;
                                            var46_24 = v0 ^ 64308479278032L;
                                            var48_25 = v0 ^ 73727314908820L;
                                            var54_26 = v__.b();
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
                                            v4[1] = var34_18;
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
                                            v7[0] = var30_16;
                                            v8 = new Object[3];
                                            v8[2] = this.z.d(new Object[0]);
                                            v8[1] = this.z.a((Object[])v7).type;
                                            v8[0] = var40_21;
                                            if (var1_1.b(v8)) {
                                                return;
                                            }
                                            try {
                                                if (this.K == null) {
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
                                                if (!this.z.b()) break block157;
                                            }
                                            catch (MatchException v11) {
                                                throw v11;
                                            }
                                            catch (MatchException v12) {
                                                throw v12;
                                            }
                                            v13 = new Object[1];
                                            v13[0] = var22_12;
                                            this.z.a(v13);
                                            try {
                                                if (this.L == null) break block158;
                                            }
                                            catch (MatchException v14) {
                                                throw v14;
                                            }
                                            catch (MatchException v15) {
                                                throw v15;
                                            }
                                            v16 = this;
                                            if (v16.M != null) break block159;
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
                                    v23[0] = uy_.b;
                                    var55_27 = tr_.i(v23);
                                    try {
                                        if (var55_27 == -1) break block160;
                                    }
                                    catch (MatchException v24) {
                                        throw v24;
                                    }
                                    catch (MatchException v25) {
                                        throw v25;
                                    }
                                    v26 = ll_.l.player.getInventory().getSelectedSlot();
                                    if (v26 == var55_27) break block161;
                                }
                                v29 = this;
                                v31 = new Object[1];
                                v31[0] = var14_8;
                                if (!v29.z.e(v31)) {
                                    v32 = new Object[1];
                                    v32[0] = var12_7;
                                    this.z.c(v32);
                                }
                                this.K = null;
                                this.L = null;
                                this.O.a(new Object[0]);
                                return;
                            }
                            try {
                                if (kd_.x.O != null) break block162;
                            }
                            catch (MatchException v33) {
                                throw v33;
                            }
                            catch (MatchException v34) {
                                throw v34;
                            }
                            v35 = new hc_(ll_.l.player);
                            break block170;
                        }
                        v35 = kd_.x.O;
                    }
                    var56_29 = v35;
                    v36 = new Object[1];
                    v36[0] = var18_10;
                    v37 = new Object[4];
                    v37[3] = true;
                    v37[2] = var56_29;
                    v37[1] = var48_25;
                    v37[0] = lD.b(v36);
                    var57_31 = va_.b(v37);
                    v38 = new Object[3];
                    v38[2] = var26_14;
                    v38[1] = var57_31;
                    v38[0] = this.L;
                    try {
                        if (!jX.a(v38)) break block163;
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
                    v43[0] = var24_13;
                    if (!v41.O.a(v43)) break block164;
                    v45 = this;
                    v47 = new Object[2];
                    v47[1] = var8_5;
                    v47[0] = this.L;
                    if (!v45.z.c(v47)) break block164;
                    ((KeyBindingAccessor)ll_.l.options.keyUse).setClickCount(1);
                    v49 = new Object[1];
                    v49[0] = var16_9;
                    this.z.b(v49);
                    this.O.a(new Object[0]);
                    this.z.j.e(new Object[0]);
                    v50 = new Object[2];
                    v50[1] = this.L;
                    v50[0] = var42_22;
                    this.y.a(v50);
                    break block164;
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
                this.O.a(new Object[0]);
            }
            this.K = null;
            this.L = null;
            return;
        }
        v56 = new Object[2];
        v56[1] = true;
        v56[0] = var10_6;
        var55_28 = vd_.a.a(v56);
        for (var56_30 = 0; var56_30 < this.K.length; ++var56_30) {
            block169: {
                block171: {
                    block174: {
                        block175: {
                            block168: {
                                block172: {
                                    block173: {
                                        block167: {
                                            block166: {
                                                block165: {
                                                    var57_32 = this.K[var56_30];
                                                    if (var57_32.getType() != HitResult.Type.BLOCK) break block171;
                                                    v57 = new Object[1];
                                                    v57[0] = var32_17;
                                                    v58 = new Object[3];
                                                    v58[2] = this.z.a(v57);
                                                    v58[1] = uy_.b;
                                                    v58[0] = var44_23;
                                                    var58_37 = tr_.h(v58);
                                                    if (var58_37 == -1) {
                                                        this.K = null;
                                                        break;
                                                    }
                                                    var59_39 = (BlockHitResult)var57_32;
                                                    var60_40 = var59_39.getBlockPos();
                                                    var61_41 = ll_.l.level.getBlockState(var60_40).isAir();
                                                    if (!var61_41) {
                                                        var60_40 = var60_40.relative(var59_39.getDirection());
                                                    }
                                                    v59 = new Object[1];
                                                    v59[0] = var32_17;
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
                                                    v64[2] = var58_37;
                                                    v64[1] = var38_20;
                                                    v64[0] = v60;
                                                    try {
                                                        if (this.J.b(v64)) break block165;
                                                    }
                                                    catch (MatchException v65) {
                                                        throw v65;
                                                    }
                                                    catch (MatchException v66) {
                                                        throw v66;
                                                    }
                                                    this.K = null;
                                                    break;
                                                }
                                                var62_42 = var55_28.containsKey(var60_40) != false && var60_40.equals(((ClientPlayerInteractionManagerAccessor)ll_.l.gameMode).getDestroyBlockPos()) == false;
                                                var63_43 = new AABB(var60_40);
                                                // pseudo: if (!ll_.l.level.getEntitiesOfClass(EndCrystal.class, var63_43, (Predicate<EndCrystal>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onInteract$0(net.minecraft.world.entity.boss.enderdragon.EndCrystal ), (Lnet/minecraft/world/entity/boss/enderdragon/EndCrystal;)Z)()).isEmpty()) {
                                                    var62_42 = true;
                                                }
                                                if (var56_30 > 0) {
                                                    try {
                                                        v67 = new Object[2];
                                                        v67[1] = var57_32.getLocation();
                                                        v67[0] = var36_19;
                                                        v68 = this.z.b(v67);
                                                    }
                                                    catch (MatchException v69) {
                                                        throw v69;
                                                    }
                                                    catch (MatchException v70) {
                                                        throw v70;
                                                    }
                                                    if (v68) break block166;
                                                    v72 = new Object[1];
                                                    v72[0] = var4_3;
                                                    this.J.a(v72);
                                                    this.K = null;
                                                    return;
                                                }
                                            }
                                            if (!ll_.l.level.getBlockState(var59_39.getBlockPos()).isAir()) break block172;
                                            try {
                                                v73 = var59_39;
                                                v74 = var58_37;
                                            }
                                            catch (MatchException v75) {
                                                throw v75;
                                            }
                                            catch (MatchException v76) {
                                                throw v76;
                                            }
                                            if (v74 != -2) break block167;
                                            v78 = true;
                                            break block173;
                                        }
                                        v78 = false;
                                    }
                                    v79 = new Object[3];
                                    v79[2] = var20_11;
                                    v79[1] = v78;
                                    v79[0] = v73;
                                    md_.a(v79);
                                    break block174;
                                }
                                try {
                                    v80 = var1_1;
                                    v81 = this;
                                    v82 = d2.Packet;
                                    v83 = this.z.w.a();
                                    v84 = false;
                                    v85 = var59_39;
                                    if (var58_37 != -2) break block168;
                                }
                                catch (MatchException v86) {
                                    throw v86;
                                }
                                catch (MatchException v87) {
                                    throw v87;
                                }
                                v88 = InteractionHand.OFF_HAND;
                                break block175;
                            }
                            v88 = InteractionHand.MAIN_HAND;
                        }
                        var50_33 = v88;
                        var51_34 = v85;
                        var52_35 = v84;
                        var53_36 = v83;
                        v89 = new Object[7];
                        v89[6] = var50_33;
                        v89[5] = var51_34;
                        v89[4] = var52_35;
                        v89[3] = var53_36;
                        v89[2] = var46_24;
                        v89[1] = v82;
                        v89[0] = v81;
                        v80.e(v89);
                    }
                    uE.a.put(var60_40, System.currentTimeMillis());
                    v90 = new Object[2];
                    v90[1] = var59_39;
                    v90[0] = var42_22;
                    this.y.a(v90);
                    try {
                        this.P = this.z.b(new Object[0]);
                        if (!var62_42) continue;
                    }
                    catch (MatchException v91) {
                        throw v91;
                    }
                    catch (MatchException v92) {
                        throw v92;
                    }
                    uE.a.remove(var60_40);
                    continue;
                }
                try {
                    v93 = var57_32;
                }
                catch (MatchException v94) {
                    throw v94;
                }
                catch (MatchException v95) {
                    throw v95;
                }
                if (v93.getType() != HitResult.Type.ENTITY) continue;
                var58_38 = ((EntityHitResult)var57_32).getEntity();
                if (var56_30 > 0) {
                    try {
                        v96 = this;
                    }
                    catch (MatchException v97) {
                        throw v97;
                    }
                    catch (MatchException v98) {
                        throw v98;
                    }
                    v99 = new Object[2];
                    v99[1] = var57_32.getLocation();
                    v99[0] = var36_19;
                    if (v96.z.b(v99)) break block169;
                    v101 = new Object[1];
                    v101[0] = var4_3;
                    this.J.a(v101);
                    this.K = null;
                    return;
                }
            }
            ll_.l.player.connection.send(new ServerboundAttackPacket(var58_38.getId()));
            ll_.l.player.swing(InteractionHand.MAIN_HAND);
            v102 = new Object[2];
            v102[1] = var58_38.position();
            v102[0] = var28_15;
            s7.b(v102);
        v103 = new Object[1];
        v103[0] = var4_3;
        this.J.a(v103);
        this.K = null;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    }
    private List c(Object[] objectArray) {
        Object object;
        block16: {
            long l = (Long)objectArray[0];
            long l10 = (l = R ^ l) ^ 0x5B228896197AL;
            ArrayList arrayList = new ArrayList();
            Iterator<Entity> iterator = ll_.l.level.entitiesForRendering().iterator();
            CallSite callSite = StringDecryptor.a("r", (long)-671979441471759108L, (long)l);
            while (iterator.hasNext()) {
                CallSite callSite2;
                int n;
                Entity entity;
                block17: {
                    block18: {
                        entity = iterator.next();
                        object = entity;
                        if (l < 0L || callSite != null) break block16;
                        try {
                            n = object instanceof LivingEntity;
                            callSite2 = callSite;
                            if (l < 0L) break block17;
                            if (callSite2 != null) break block18;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (n == 0 && l > 0L) continue;
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = entity;
                        objectArray2[0] = l10;
                        n = this.I.b(objectArray2) ? 1 : 0;
                    }
                    callSite2 = callSite;
                }
                if (l > 0L) {
                    if (callSite2 == null) {
                        if (n == 0 && l >= 0L) continue;
                        double d = entity.getEyePosition().distanceTo(ll_.l.player.getEyePosition()) - (this.z.o.a(new Object[0]) + 2.5);
                        n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                    }
                    callSite2 = callSite;
                }
                if (l >= 0L) {
                    if (callSite2 == null) {
                        if (n > 0 && l > 0L) continue;
                        n = ((LivingEntity)entity).isDeadOrDying() ? 1 : 0;
                    }
                    callSite2 = callSite;
                }
                if (l >= 0L) {
                    if (callSite2 == null) {
                        if (n != 0 && l >= 0L) continue;
                        float f = ((LivingEntity)entity).getHealth() + ((LivingEntity)entity).getAbsorptionAmount() - 0.0f;
                        n = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
                    }
                    callSite2 = callSite;
                }
                if (callSite2 != null || n <= 0 && l >= 0L) continue;
                n = arrayList.add((LivingEntity)entity) ? 1 : 0;
            }
            object = arrayList.stream().sorted(Comparator.comparing(livingEntity -> Float.valueOf(livingEntity.distanceTo(ll_.l.player)))).collect(Collectors.toList());
        }
        return (List)object;
    }

    @EventHandler
    public void a(gJ gJ2) {
        long l = R ^ 0x761459BE28A0L;
        long l10 = l ^ 0x20000266741BL;
        int[] nArray = v__.b();
        ll_ ll_2 = this;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        ll_2.m(objectArray);
    }

    private static /* synthetic */ boolean lambda$onInteract$0(EndCrystal endCrystal) {
        return true;
    }

    static {
        R = 86934804717022L;
        U = new HashMap(13);
        x = new ll_();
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

