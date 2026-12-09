/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.BooleanOption;
import dev.boze.client.Boze;
import dev.boze.client.C;
import dev.boze.client.D;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.RotationEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.d1;
import dev.boze.client.d2;
import dev.boze.client.d3;
import dev.boze.client.dS;
import dev.boze.client.dT;
import dev.boze.client.dV;
import dev.boze.client.dX;
import dev.boze.client.dZ;
import dev.boze.client.f4;
import dev.boze.client.fV;
import dev.boze.client.fY;
import dev.boze.client.gE;
import dev.boze.client.gH;
import dev.boze.client.gJ;
import dev.boze.client.gO;
import dev.boze.client.gv_;
import dev.boze.client.hb_;
import dev.boze.client.hc_;
import dev.boze.client.hd_;
import dev.boze.client.jX;
import dev.boze.client.kd_;
import dev.boze.client.lD;
import dev.boze.client.lO;
import dev.boze.client.lc_;
import dev.boze.client.md_;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.mixininterfaces.IBlockHitResult;
import dev.boze.client.nP;
import dev.boze.client.pK;
import dev.boze.client.r1;
import dev.boze.client.rP;
import dev.boze.client.st_;
import dev.boze.client.tE;
import dev.boze.client.tr_;
import dev.boze.client.ty_;
import dev.boze.client.uA;
import dev.boze.client.uD;
import dev.boze.client.uE;
import dev.boze.client.uX;
import dev.boze.client.uy_;
import dev.boze.client.uz_;
import dev.boze.client.v__;
import dev.boze.client.va_;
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
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lk_
extends Module {
    public static lk_ x;
    private final uA y;
    private final uD z;
    private final BooleanOption A;
    private final ModeOption B;
    private final BooleanOption C;
    private final ModeOption D;
    private final BooleanOption E;
    private final BooleanOption F;
    private final rP G;
    private final BooleanOption H;
    private final BooleanOption I;
    private final BooleanOption J;
    private final BooleanOption K;
    private final BooleanOption L;
    private final uX M;
    private final BooleanOption N;
    private final BooleanOption O;
    private final tE P;
    private HitResult[] Q;
    private BlockHitResult R;
    private hc_ S;
    private final Timer T;
    private final Timer U;
    private int V;
    private final ArrayList W;
    private final ArrayList X;
    private Entity Y;
    private pK Z;
    private int aa;
    private static final long ab;
    private static final Map db;

    private lk_() {
        long l;
        long l10 = l = ab ^ 0x7F25D9CCCE4FL;
        long l11 = l10 ^ 0x7440C724F75AL;
        long l12 = l10 ^ 0x3605E5172C4AL;
        super("AutoTrap", "Traps enemies with Obsidian\nIf no Obsidian, will use Ender Chests or other blast proof blocks\n", ModuleCategory.Combat, l12);
        this.y = new uA();
        this.z = new uD();
        this.A = new BooleanOption("FeetOnly", false, "Only trap feet", () -> {
            long l = ab ^ 0x2335E7210B71L;
            int[] nArray = v__.b();
            boolean bl = this.z.b();
            return bl;
        });
        this.B = new ModeOption("Feet", dev.boze.client.C.Normal, "Feet handling (works with AirPlace)\n - Normal: Place normally at feet\n - Exclude: Don't play at feet\n - Only: Only place at feet\n", () -> {
            long l = ab ^ 0x546B7E5AE12AL;
            int[] nArray = v__.b();
            boolean bl = this.z.b();
            return bl;
        });
        this.C = new BooleanOption("CoverHead", false, "Cover head with obsidian\nVelocity workaround for 2b2t\n", () -> {
            long l = ab ^ 0x781EA0F6CCEEL;
            int[] nArray = v__.b();
            boolean bl = this.z.b();
            return bl;
        });
        this.D = new ModeOption("Head", dev.boze.client.D.Cover, "Head mode\n - Open: Leave head open\n - Cover: Cover head with obsidian\n - Only: Only place head block(s)\nOnly is only recommended together with AirPlace\n", () -> {
            long l = ab ^ 0x74E3201CA370L;
            int[] nArray = v__.b();
            boolean bl = this.z.b();
            return bl;
        });
        this.E = new BooleanOption("DoubleHead", false, "Place 2 blocks above head instead of 1", () -> {
            boolean bl;
            block22: {
                block21: {
                    long l = ab ^ 0xFEE33C21063L;
                    int[] nArray = v__.b();
                    boolean bl2 = this.z.b();
                    if (!bl2) {
                        if (this.D.a() == dev.boze.client.D.Open) break block21;
                        bl = true;
                        break block22;
                    }
                }
                bl = false;
            }
            return bl;
        });
        this.F = new BooleanOption("NoFeetReplace", false, "Don't replace blocks around feet\nOnly applies to blocks placed after option's enabled\n");
        this.G = new rP("AutoDisable", "Auto disable settings");
        this.H = new BooleanOption("OnJump", false, l11, "Disable when you jump", (Option)this.G);
        this.I = new BooleanOption("OnStep", false, l11, "Disable when you step", (Option)this.G);
        this.J = new BooleanOption("OnTP", false, l11, "Disable when you teleport/chorus", (Option)this.G);
        this.K = new BooleanOption("OnDeath", true, l11, "Disable when you die", (Option)this.G);
        this.L = new BooleanOption("WhenDone", false, l11, "Disable when done auto trapping", (Option)this.G);
        this.M = new uX().a(new Object[0]);
        this.N = new BooleanOption("LogoutSpots", false, l11, "Trap logout spots when no live targets\nRequires LogoutSpots to be enabled\n", (Option)this.M.c);
        this.O = new BooleanOption("Crawl", false, l11, "Place obsidian at head level inside logout spot\nForces player to crawl on relog\n", (Option)this.N);
        this.P = new tE(this, 75);
        this.Q = null;
        this.R = null;
        this.T = new Timer();
        this.U = new Timer();
        this.V = 0;
        this.W = new ArrayList();
        this.X = new ArrayList();
        this.Y = null;
        this.Z = null;
        this.aa = 0;
        Boze.d.subscribe(this.y);
        this.p = true;
        this.j(new Object[]{this.y.k});
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String b(Object[] objectArray) {
        lk_ lk_2;
        long l;
        block12: {
            block13: {
                CallSite callSite;
                block10: {
                    block11: {
                        long l10 = (Long)objectArray[0];
                        l = l10 ^ 0L;
                        callSite = StringDecryptor.a("r", (long)-5069386805042572299L, (long)l10);
                        lk_2 = this;
                        if (callSite != null) break block10;
                        if (lk_2.Y == null) break block11;
                        return StringDecryptor.a("\u00fd", (Object)this.Y.getName(), (long)-5157826982340674212L, (long)l10);
                    }
                    lk_2 = this;
                }
                if (callSite != null) break block12;
                if (lk_2.Z == null) break block13;
                return this.Z.e + " (logout)";
            }
            lk_2 = this;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        return super.b(objectArray2);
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
            this.Q = null;
            this.z.g.e(new Object[0]);
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l13;
            this.z.c(objectArray4);
            this.Y = null;
            this.Z = null;
            this.aa = 0;
        }
    }

    @Override
    public void l() {
        long l;
        long l10 = l = ab ^ 0x4A664B102249L;
        long l11 = l10 ^ 0x2203EF32C679L;
        long l12 = l10 ^ 0x65DB81FF0AB3L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l12;
        objectArray[0] = this;
        ty_.a(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        this.z.c(objectArray2);
        this.W.clear();
        this.X.clear();
    }

    @EventHandler
    public void a(gO gO2) {
        long l = ab ^ 0x794F63A6BA95L;
        long l10 = l ^ 0x5EAD40399839L;
        int[] nArray = v__.b();
        boolean bl = this.I.a();
        if (bl) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            this.m(objectArray);
        }
    }

    @EventHandler
    public void a(fY fY2) {
        long l = ab ^ 0x4B111A466370L;
        long l10 = l ^ 0x6CF339D941DCL;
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
        long l = ab ^ 0x39C34ABC655CL;
        long l10 = l ^ 0x1E21692347F0L;
        Packet packet = fV2.c;
        int[] nArray = v__.b();
        Packet packet2 = packet;
        ClientboundPlayerPositionPacket clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet2;
        int n = this.J.a().booleanValue();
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
        long l10 = l = ab ^ 0x7F5CA54A5A77L;
        long l11 = l10 ^ 0x52F6F4F6A910L;
        long l12 = l10 ^ 0x36A79A6731BDL;
        long l13 = l10 ^ 0x50E16FA5728DL;
        long l14 = l10 ^ 0x5E6B58B52FDBL;
        long l15 = l10 ^ 0x560432BEDE04L;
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
        if (this.S == null) {
            Object[] objectArray = new Object[2];
            objectArray[1] = l13;
            objectArray[0] = this;
            ty_.a(objectArray);
            this.T.a(new Object[0]);
            return;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = this.z.M;
        objectArray[1] = l12;
        objectArray[0] = (dV)this.z.L.a();
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l11;
        objectArray2[0] = uy_.a(objectArray);
        int n = tr_.i(objectArray2);
        try {
            if (n == -1) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        int n10 = lk_.l.player.getInventory().getSelectedSlot();
        if (n10 == n) {
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = n;
            objectArray3[2] = l15;
            objectArray3[1] = 75;
            objectArray3[0] = this;
            ty_.a(objectArray3);
            return;
        }
        try {
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = this.z.i.d(new Object[0]) * 50.0;
            objectArray4[0] = l14;
            bl = this.T.a(objectArray4);
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!bl) return;
        lk_ lk_2 = this;
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = n;
        objectArray5[2] = l15;
        objectArray5[1] = 75;
        objectArray5[0] = lk_2;
        if (!ty_.a(objectArray5)) return;
        this.T.a(new Object[0]);
        this.z.i.e(new Object[0]);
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
        Object[] v16 = new Object[0];
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object[] v20 = new Object[0];
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v42 = null;
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object[] v47 = new Object[0];
        Object[] v48 = new Object[0];
        Object v49 = null;
        Object v50 = null;
        Object v51 = null;
        Object v52 = null;
        Object v53 = null;
        Object[] v56 = new Object[0];
        Object[] v57 = new Object[0];
        Object v58 = null;
        Object v59 = null;
        Object v60 = null;
        Object v61 = null;
        Object v62 = null;
        Object v64 = null;
        Object v65 = null;
        Object[] v66 = new Object[0];
        Object v67 = null;
        Object v68 = null;
        Object[] v69 = new Object[0];
        Object[] v7 = new Object[0];
        Object v70 = null;
        Object v71 = null;
        Object v72 = null;
        Object v73 = null;
        Object v74 = null;
        Object v75 = null;
        Object v76 = null;
        Object[] v77 = new Object[0];
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        long var20_11 = 0L;
        long var22_12 = 0L;
        long var24_13 = 0L;
        Object var26_14 = null;
        Object var27_15 = null;
        Object var28_16 = null;
        Object var29_17 = null;
        long var2_2 = 0L;
        Object var30_18 = null;
        Object var31_22 = null;
        Object var32_19 = null;
        Object var33_23 = null;
        Object var35_24 = null;
        Object var36_25 = null;
        Object var37_26 = null;
        Object var38_27 = null;
        Object var39_28 = null;
        Object var41_30 = null;
        Object var42_31 = null;
        Object var43_20 = null;
        Object var44_21 = null;
        Object var45_32 = null;
        Object var46_33 = null;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block172: {
            block173: {
                block191: {
                    block192: {
                        block170: {
                            block188: {
                                block189: {
                                    block171: {
                                        block184: {
                                            block187: {
                                                block167: {
                                                    block168: {
                                                        block166: {
                                                            block165: {
                                                                block181: {
                                                                    block182: {
                                                                        block160: {
                                                                            block186: {
                                                                                block163: {
                                                                                    block185: {
                                                                                        block161: {
                                                                                            block162: {
                                                                                                block183: {
                                                                                                    block156: {
                                                                                                        block157: {
                                                                                                            block180: {
                                                                                                                block155: {
                                                                                                                    block179: {
                                                                                                                        block177: {
                                                                                                                            block178: {
                                                                                                                                block153: {
                                                                                                                                    block154: {
                                                                                                                                        var2_2 = (Long)var1_1[0];
                                                                                                                                        v0 = var2_2 = lk_.ab ^ var2_2;
                                                                                                                                        var4_3 = v0 ^ 6930262059689L;
                                                                                                                                        var6_4 = v0 ^ 71261098696393L;
                                                                                                                                        var8_5 = v0 ^ 82399045175098L;
                                                                                                                                        var10_6 = v0 ^ 114712393851855L;
                                                                                                                                        var12_7 = v0 ^ 2674098731759L;
                                                                                                                                        var14_8 = v0 ^ 102789803258660L;
                                                                                                                                        var16_9 = v0 ^ 39131330373859L;
                                                                                                                                        var18_10 = v0 ^ 36317869372044L;
                                                                                                                                        var20_11 = v0 ^ 76213649274806L;
                                                                                                                                        var22_12 = v0 ^ 57564476925270L;
                                                                                                                                        var24_13 = v0 ^ 80252554761455L;
                                                                                                                                        var26_14 = StringDecryptor.a("r", (long)-1251826900728167184L, (long)var2_2);
                                                                                                                                        v1 = this.H.a();
                                                                                                                                        if (var26_14 == null) {
                                                                                                                                            block152: {
                                                                                                                                                try {
                                                                                                                                                    if (!v1) break block152;
                                                                                                                                                }
                                                                                                                                                catch (MatchException v2) {
                                                                                                                                                    throw v2;
                                                                                                                                                }
                                                                                                                                                catch (MatchException v3) {
                                                                                                                                                    throw v3;
                                                                                                                                                }
                                                                                                                                                v1 = lk_.l.player.input.keyPresses.jump();
                                                                                                                                                v4 = var26_14;
                                                                                                                                                if (var2_2 < 0L) break block153;
                                                                                                                                                if (v4 != null) break block154;
                                                                                                                                                if (!v1) break block152;
                                                                                                                                                v7 = new Object[1];
                                                                                                                                                v7[0] = var4_3;
                                                                                                                                                StringDecryptor.a("\u00fd", (Object)this, (Object)v7, (long)-1289959948225675869L, (long)var2_2);
                                                                                                                                                return false;
                                                                                                                                            }
                                                                                                                                            v1 = this.z.c.a();
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    v4 = var26_14;
                                                                                                                                }
                                                                                                                                if (var2_2 < 0L) break block177;
                                                                                                                                if (v4 != null) break block178;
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
                                                                                                                            v4 = var26_14;
                                                                                                                        }
                                                                                                                        if (v4 == null) {
                                                                                                                            // pseudo: if (!v1) goto lbl_1000
                                                                                                                            // 1 sources

                                                                                                                            {
                                                                                                                                v1 = true;
                                                                                                                                // pseudo: GOTO lbl69
                                                                                                                            }
                                                                                                                        }
                                                                                                                        break block179;
                                                                                                                        // 2 sources

                                                                                                                        {
                                                                                                                            v1 = false;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    v10 = new Object[2];
                                                                                                                    v10[1] = var8_5;
                                                                                                                    v10[0] = v1;
                                                                                                                    v11 /* !! */  = StringDecryptor.a("r", (Object)v10, (long)-1397335916049108705L, (long)var2_2);
                                                                                                                    if (var26_14 == null) {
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
                                                                                                                        v14 = new Object[3];
                                                                                                                        v14[2] = this.z.M;
                                                                                                                        v14[1] = var10_6;
                                                                                                                        v14[0] = (dV)this.z.L.a();
                                                                                                                        v15 = new Object[1];
                                                                                                                        v15[0] = var6_4;
                                                                                                                        v16 = new Object[3];
                                                                                                                        v16[2] = this.z.a(v15);
                                                                                                                        v16[1] = uy_.a(v14);
                                                                                                                        v16[0] = var22_12;
                                                                                                                        v11 /* !! */  = (CallSite)tr_.h(v16);
                                                                                                                    }
                                                                                                                    v17 /* !! */  = var27_15 = v11 /* !! */ ;
                                                                                                                    if (var26_14 != null) return (boolean)v17 /* !! */ ;
                                                                                                                    try {
                                                                                                                        if (v17 /* !! */  != -1) break block155;
                                                                                                                    }
                                                                                                                    catch (MatchException v18) {
                                                                                                                        throw v18;
                                                                                                                    }
                                                                                                                    catch (MatchException v19) {
                                                                                                                        throw v19;
                                                                                                                    }
                                                                                                                    v17 /* !! */  = (CallSite)false;
                                                                                                                    return (boolean)v17 /* !! */ ;
                                                                                                                }
                                                                                                                v20 = new Object[1];
                                                                                                                v20[0] = var24_13;
                                                                                                                var28_16 = StringDecryptor.a("\u00fd", (Object)this, (Object)v20, (long)-1224920242354193460L, (long)var2_2);
                                                                                                                this.Y = null;
                                                                                                                this.Z = null;
                                                                                                                v21 = this.F.a();
                                                                                                                v22 = var26_14;
                                                                                                                if (var2_2 < 0L) break block156;
                                                                                                                if (v22 != null) break block157;
                                                                                                                if (!v21) break block180;
                                                                                                                for (Object var30_18 : this.W) {
                                                                                                                    block158: {
                                                                                                                        block159: {
                                                                                                                            v21 = this.X.contains(var30_18);
                                                                                                                            v22 = var26_14;
                                                                                                                            if (var2_2 <= 0L) break block156;
                                                                                                                            if (var2_2 < 0L) { /* pseudo: GOTO lbl130 */ }
                                                                                                                            if (v22 != null) break block157;
                                                                                                                            try {
                                                                                                                                v23 = var26_14;
lbl130:
                                                                                                                                // 2 sources

                                                                                                                                if (var2_2 <= 0L) break block158;
                                                                                                                                if (v23 != null) break block159;
                                                                                                                            }
                                                                                                                            catch (MatchException v24) {
                                                                                                                                throw v24;
                                                                                                                            }
                                                                                                                            catch (MatchException v25) {
                                                                                                                                throw v25;
                                                                                                                            }
                                                                                                                            if (v21 && var2_2 > 0L) continue;
                                                                                                                            v26 = lk_.l.level.getBlockState((BlockPos)var30_18).isAir();
                                                                                                                        }
                                                                                                                        v23 = var26_14;
                                                                                                                    }
                                                                                                                    if (v23 != null) continue;
                                                                                                                    try {
                                                                                                                        if (v26) continue;
                                                                                                                    }
                                                                                                                    catch (MatchException v27) {
                                                                                                                        throw v27;
                                                                                                                    }
                                                                                                                    catch (MatchException v28) {
                                                                                                                        throw v28;
                                                                                                                    }
                                                                                                                    v26 = this.X.add(var30_18);
                                                                                                                }
                                                                                                            }
                                                                                                            v21 = this.z.b();
                                                                                                        }
                                                                                                        v22 = var26_14;
                                                                                                    }
                                                                                                    if (var2_2 < 0L) break block181;
                                                                                                    if (v22 != null) break block182;
                                                                                                    try {
                                                                                                        if (!v21) break block160;
                                                                                                    }
                                                                                                    catch (MatchException v29) {
                                                                                                        throw v29;
                                                                                                    }
                                                                                                    catch (MatchException v30) {
                                                                                                        throw v30;
                                                                                                    }
                                                                                                    v31 = this.A.a();
                                                                                                    v32 = var26_14;
                                                                                                    if (var2_2 <= 0L) break block161;
                                                                                                    if (v32 != null) break block162;
                                                                                                    if (!v31) break block183;
                                                                                                    var29_17 /* !! */  = dS.Flat;
                                                                                                    break block184;
                                                                                                }
                                                                                                v31 = this.C.a();
                                                                                            }
                                                                                            if (var2_2 <= 0L) break block185;
                                                                                            v32 = var26_14;
                                                                                        }
                                                                                        if (v32 == null) {
                                                                                            try {
                                                                                                if (!v31) break block163;
                                                                                            }
                                                                                            catch (MatchException v34) {
                                                                                                throw v34;
                                                                                            }
                                                                                            catch (MatchException v35) {
                                                                                                throw v35;
                                                                                            }
                                                                                            v31 = this.E.a();
                                                                                        }
                                                                                    }
                                                                                    var29_17 /* !! */  = v31 != false ? dS.DoubleTop : dS.Top;
                                                                                    v36 = var26_14;
                                                                                    if (var2_2 < 0L) break block186;
                                                                                    if (v36 == null) break block184;
                                                                                }
                                                                                var29_17 /* !! */  = dS.Tall;
                                                                                v36 = var26_14;
                                                                            }
                                                                            if (v36 == null) break block184;
                                                                        }
                                                                        v21 = this.z.c();
                                                                    }
                                                                    v22 = var26_14;
                                                                }
                                                                if (v22 == null) {
                                                                    block164: {
                                                                        try {
                                                                            if (!v21) break block164;
                                                                        }
                                                                        catch (MatchException v37) {
                                                                            throw v37;
                                                                        }
                                                                        catch (MatchException v38) {
                                                                            throw v38;
                                                                        }
                                                                        v39 = this.B.a();
                                                                        if (v39 == dev.boze.client.C.Only) {
                                                                        }
                                                                        break block165;
                                                                    }
                                                                    v21 = this.A.a();
                                                                }
                                                                if (!v21) break block165;
                                                                var29_17 /* !! */  = dS.Flat;
                                                                break block184;
                                                            }
                                                            var29_17 /* !! */  = ((D)this.D.a()).a;
                                                            try {
                                                                if (!this.E.a().booleanValue()) break block166;
                                                            }
                                                            catch (MatchException v42) {
                                                                throw v42;
                                                            }
                                                            catch (MatchException v43) {
                                                                throw v43;
                                                            }
                                                            v44 = this;
                                                            v45 = var26_14;
                                                            if (var2_2 <= 0L) break block167;
                                                            if (v45 != null) break block168;
                                                            if (v44.D.a() != dev.boze.client.D.Cover) break block166;
                                                            var29_17 /* !! */  = dS.DoubleTop;
                                                            break block184;
                                                        }
                                                        v44 = this;
                                                    }
                                                    v45 = var26_14;
                                                }
                                                if (v45 != null) break block187;
                                                if (!v44.E.a().booleanValue()) break block184;
                                                v44 = this;
                                            }
                                            if (v44.D.a() == dev.boze.client.D.Only) {
                                                var29_17 /* !! */  = dS.DoubleHead;
                                            }
                                        }
                                        var30_18 = var28_16.iterator();
                                        while (var30_18.hasNext()) {
                                            var31_22 = (LivingEntity)var30_18.next();
                                            v47 = new Object[2];
                                            v47[1] = var31_22;
                                            v47[0] = var16_9;
                                            var32_19 = uD.b(v47);
                                            var44_21 = var31_22;
                                            var43_20 = this;
                                            v48 = new Object[5];
                                            // pseudo: v48[4] = (Predicate<BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$calculate$0(net.minecraft.world.entity.LivingEntity net.minecraft.core.BlockPos ), (Lnet/minecraft/core/BlockPos;)Z)((lk_)var43_20, (LivingEntity)var44_21);
                                            v48[3] = var29_17 /* !! */ ;
                                            v48[2] = var18_10;
                                            v48[1] = var32_19;
                                            v48[0] = this.z;
                                            this.Q = uz_.b(v48);
                                            this.Y = var31_22;
                                            if (this.Q.length <= 0 || var2_2 < 0L) continue;
                                        }
                                        v49 = this;
                                        v50 = var26_14;
                                        if (var2_2 < 0L) break block188;
                                        if (var2_2 > 0L) {
                                            if (v50 == null) {
                                                block169: {
                                                    try {
                                                        if (v49.Q == null) break block169;
                                                    }
                                                    catch (MatchException v51) {
                                                        throw v51;
                                                    }
                                                    catch (MatchException v52) {
                                                        throw v52;
                                                    }
                                                    v53 = this.Q;
                                                    if (var2_2 < 0L) break block170;
                                                    if (v53.length != 0) break block171;
                                                }
                                                v49 = this;
                                            }
                                            v50 = var26_14;
                                        }
                                        if (var2_2 < 0L) break block188;
                                        if (v50 != null) break block189;
                                        if (!v49.N.a().booleanValue()) break block171;
                                        v56 = new Object[1];
                                        v56[0] = var12_7;
                                        var30_18 = StringDecryptor.a("\u00fd", (Object)this, (Object)v56, (long)-1181161995647312675L, (long)var2_2);
                                        var31_22 = var30_18.iterator();
                                        while (var31_22.hasNext()) {
                                            block190: {
                                                block174: {
                                                    block175: {
                                                        block176: {
                                                            var32_19 = (pK)var31_22.next();
                                                            var33_23 = var32_19.b / 2.0;
                                                            var35_24 = new AABB(var32_19.a.x - var33_23, var32_19.a.y, var32_19.a.z - var33_23, var32_19.a.x + var33_23, var32_19.a.y + var32_19.c, var32_19.a.z + var33_23);
                                                            var46_33 = var32_19;
                                                            var45_32 = this;
                                                            v57 = new Object[5];
                                                            // pseudo: v57[4] = (Predicate<BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$calculate$1(dev.boze.client.pK net.minecraft.core.BlockPos ), (Lnet/minecraft/core/BlockPos;)Z)((lk_)var45_32, (pK)var46_33);
                                                            v57[3] = var29_17 /* !! */ ;
                                                            v57[2] = var18_10;
                                                            v57[1] = var35_24;
                                                            v57[0] = this.z;
                                                            this.Q = uz_.b(v57);
                                                            this.Z = var32_19;
                                                            v58 = this.Q.length;
                                                            v59 = var26_14;
                                                            if (var2_2 < 0L) break block172;
                                                            if (v59 != null) break block173;
                                                            try {
                                                                if (v58 != 0) break block174;
                                                            }
                                                            catch (MatchException v60) {
                                                                throw v60;
                                                            }
                                                            catch (MatchException v61) {
                                                                throw v61;
                                                            }
                                                            v62 = this.O.a();
                                                            if (!v62) break block174;
                                                            var36_25 = (int)Math.floor(var32_19.a.y);
                                                            var37_26 = (int)Math.floor(var32_19.a.y + var32_19.c - 0.001);
                                                            v64 = var37_26 - var36_25;
                                                            v65 = 1;
                                                            if (var2_2 > 0L) {
                                                                v64 = v64 + v65;
                                                                v65 = 2;
                                                            }
                                                            if (v64 != v65) break block174;
                                                            var38_27 = new HashSet<BlockPos>();
                                                            var38_27.add(BlockPos.containing(var35_24.minX, var37_26, var35_24.minZ));
                                                            var38_27.add(BlockPos.containing(var35_24.maxX, var37_26, var35_24.minZ));
                                                            var38_27.add(BlockPos.containing(var35_24.minX, var37_26, var35_24.maxZ));
                                                            var38_27.add(BlockPos.containing(var35_24.maxX, var37_26, var35_24.maxZ));
                                                            var39_28 = new ArrayList<HitResult>();
                                                            for (BlockPos var41_30 : var38_27) {
                                                                v66 = new Object[4];
                                                                v66[3] = d3.NotCrystals;
                                                                v66[2] = var41_30;
                                                                v66[1] = null;
                                                                v66[0] = var20_11;
                                                                v67 = (int)uE.a(v66);
                                                                v68 = var26_14;
                                                                if (var2_2 < 0L || var2_2 <= 0L) break block175;
                                                                if (v68 == null) {
                                                                    if (v67 == 0 && var2_2 > 0L) continue;
                                                                    v69 = new Object[3];
                                                                    v69[2] = var41_30;
                                                                    v69[1] = null;
                                                                    v69[0] = var14_8;
                                                                    var42_31 = this.z.a(v69);
                                                                    if (var2_2 <= 0L || var42_31 == null) continue;
                                                                    var39_28.add(var42_31);
                                                                    continue;
                                                                }
                                                                break block176;
                                                            }
                                                            v67 = (int)var39_28.isEmpty();
                                                        }
                                                        v68 = var26_14;
                                                    }
                                                    if (v68 != null) break block190;
                                                    try {
                                                        if (v67 != 0) break block174;
                                                    }
                                                    catch (MatchException v70) {
                                                        throw v70;
                                                    }
                                                    catch (MatchException v71) {
                                                        throw v71;
                                                    }
                                                    this.Q = var39_28.toArray(new HitResult[0]);
                                                }
                                                v67 = this.Q.length;
                                            }
                                            if (v67 <= 0) continue;
                                        }
                                    }
                                    if (var2_2 < 0L) return (boolean)0;
                                    v49 = this;
                                }
                                v50 = var26_14;
                            }
                            if (v50 != null) break block191;
                            v53 = v49.Q;
                        }
                        if (var2_2 <= 0L) { /* pseudo: GOTO lbl420 */ }
                        if (v53 == null) break block192;
                        try {
                            v53 = this.Q;
lbl420:
                            // 2 sources

                            v72 = v53.length;
                        }
                        catch (MatchException v73) {
                            throw v73;
                        }
                        catch (MatchException v74) {
                            throw v74;
                        }
                        if (v72 != 0) return true;
                    }
                    v49 = this;
                }
                v58 = v49.L.a().booleanValue();
            }
            v59 = var26_14;
        }
        if (v59 != null) return (boolean)v58;
        try {
            if (v58 == 0) return (boolean)0;
        }
        catch (MatchException v75) {
            throw v75;
        }
        catch (MatchException v76) {
            throw v76;
        }
        v77 = new Object[1];
        v77[0] = var4_3;
        StringDecryptor.a("\u00fd", (Object)this, (Object)v77, (long)-1289959948225675869L, (long)var2_2);
        return (boolean)0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    @EventHandler(priority=76)
    public void a(hb_ hb_2) {
        boolean bl;
        long l;
        int n;
        block10: {
            block9: {
                long l10 = ab ^ 0xCB840D172BBL;
                long l11 = l10 ^ 0x1C1D31B80846L;
                n = (int)(l11 >>> 32);
                l = l11 << 32 >>> 32;
                int[] nArray = v__.b();
                uD uD2 = this.z;
                if (uD2.d.a() == dZ.Mouse) break block9;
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
            long l10 = l = ab ^ 0x21BA3E2AEE16L;
            long l11 = l10 ^ 0x7D77397ADCB4L;
            long l12 = l10 ^ 0x47F75BD92B90L;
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
            boolean bl = blockHitResult2.getDirection() == this.R.getDirection();
            return bl;
        };
        hb_2.a(new Object[]{this.S.c(objectArray)});
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=76)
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
                lk_ lk_2;
                block39: {
                    block42: {
                        block38: {
                            long l16 = l15 = ab ^ 0x4E87E7385238L;
                            l14 = l16 ^ 0x3D96F5AEBE79L;
                            long l17 = l16 ^ 0x2C2D89D6BDE9L;
                            l13 = l16 ^ 0x51B4B47FC6AAL;
                            l12 = l16 ^ 0x212511997436L;
                            l11 = l16 ^ 0x124AE068609AL;
                            l10 = l16 ^ 0x28CA82CB97BEL;
                            l = l16 ^ 0x1145BC3B2662L;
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
                        if (lk_.l.gui.screen() == null) break block39;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (!(lk_.l.gui.screen() instanceof wo)) {
                        return;
                    }
                }
                if (this.z.a()) break block43;
                try {
                    lk_2 = this;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (lk_2.z.d.a() != dZ.Normal) break block44;
            }
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l14;
        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)8475724978422210704L, (long)l15) == false) {
            return;
        }
        hc_ hc_2 = new hc_(lk_.l.player);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l13;
        hc_ hc_3 = this.S.b(objectArray2);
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
                if (blockHitResult.getBlockPos() == this.R.getBlockPos() && blockHitResult.getDirection() == this.R.getDirection()) {
                    pair = pair2;
                }
            }
            ++n10;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=76)
    public void a(RotationEvent rotationEvent) {
        block27: {
            long l;
            long l10 = l = ab ^ 0x465CA347068AL;
            long l11 = l10 ^ 0x42BF77373853L;
            long l12 = l10 ^ 0x534711D00387L;
            long l13 = l10 ^ 0x4CDC17793C58L;
            long l14 = l10 ^ 0x57A7AC80A4F5L;
            long l15 = l10 ^ 0x2F18FA82B2EEL;
            long l16 = l10 ^ 0x79EF6E2CC6A1L;
            long l17 = l10 ^ 0x59147D76ED46L;
            long l18 = l10 ^ 0x4149380E05E9L;
            int[] nArray = v__.b();
            if (this.z.b()) {
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            this.z.e(objectArray);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l11;
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = this.z.d(new Object[0]);
            objectArray3[1] = l14;
            objectArray3[0] = this.z.a((Object[])objectArray2).interactMode;
            if (rotationEvent.b(objectArray3)) {
                return;
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l13;
            if (StringDecryptor.a("r", (Object)objectArray4, (long)2442287361742895798L, (long)l) != false) {
                return;
            }
            if (this.V > 0) {
                --this.V;
                return;
            }
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l17;
            if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)2568524475414685384L, (long)l) == false) {
                return;
            }
            if (!this.z.d(new Object[0])) break block27;
            for (int i = 0; i < this.Q.length; ++i) {
                boolean bl;
                Vec3 vec3;
                block25: {
                    boolean bl2;
                    block29: {
                        block26: {
                            BlockPos blockPos;
                            block28: {
                                HitResult hitResult = this.Q[i];
                                vec3 = hitResult.getLocation();
                                bl = false;
                                if (!(hitResult instanceof BlockHitResult)) break block25;
                                BlockHitResult blockHitResult = (BlockHitResult)hitResult;
                                blockPos = blockHitResult.getBlockPos();
                                Vec3 vec32 = ((IBlockHitResult)((Object)blockHitResult)).boze$getAttack();
                                if (vec32 == null) break block28;
                                AABB aABB = lO.S.makeBoundingBox(vec32);
                                if (aABB.contains(lk_.l.player.getEyePosition())) continue;
                                vec3 = vec32;
                                bl = true;
                                break block25;
                            }
                            try {
                                if (!lk_.l.level.getBlockState(blockPos).isAir()) break block25;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray6 = new Object[1];
                            objectArray6[0] = l11;
                            if (this.z.a(objectArray6) != d1.Grim) break block26;
                            bl2 = true;
                            break block29;
                        }
                        bl2 = false;
                    }
                    Object[] objectArray7 = new Object[2];
                    objectArray7[1] = bl2;
                    objectArray7[0] = l16;
                    if (StringDecryptor.a("r", (Object)objectArray7, (long)2510306841413273676L, (long)l) != false) continue;
                }
                Object[] objectArray8 = new Object[2];
                objectArray8[1] = vec3;
                objectArray8[0] = l18;
                rotationEvent.c(objectArray8);
                this.aa = i;
                Object[] objectArray9 = new Object[3];
                objectArray9[2] = bl;
                objectArray9[1] = rotationEvent;
                objectArray9[0] = l15;
                this.z.d(objectArray9);
                return;
            }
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
        Object v100 = null;
        Object v101 = null;
        Object v102 = null;
        Object v103 = null;
        boolean v104 = false;
        Object[] v105 = new Object[0];
        Object[] v106 = new Object[0];
        Object[] v107 = new Object[0];
        Object v108 = null;
        Object v109 = null;
        Object v11 = null;
        Object[] v110 = new Object[0];
        Object v12 = null;
        Object[] v13 = new Object[0];
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v18 = null;
        Object v2 = null;
        Object[] v21 = new Object[0];
        Object v22 = null;
        Object v23 = null;
        Object[] v24 = new Object[0];
        Object[] v25 = new Object[0];
        Object[] v26 = new Object[0];
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        boolean v3 = false;
        Object v32 = null;
        Object[] v34 = new Object[0];
        Object[] v35 = new Object[0];
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object[] v39 = new Object[0];
        Object[] v4 = new Object[0];
        Object[] v40 = new Object[0];
        Object[] v41 = new Object[0];
        Object v42 = null;
        Object v43 = null;
        Object v44 = null;
        Object[] v46 = new Object[0];
        Object v48 = null;
        Object v5 = null;
        Object[] v50 = new Object[0];
        Object[] v51 = new Object[0];
        Object[] v52 = new Object[0];
        Object[] v53 = new Object[0];
        Object v54 = null;
        Object v55 = null;
        Object v56 = null;
        Object[] v57 = new Object[0];
        Object[] v58 = new Object[0];
        Object[] v59 = new Object[0];
        Object v6 = null;
        Object[] v60 = new Object[0];
        Object[] v61 = new Object[0];
        Object[] v62 = new Object[0];
        Object[] v63 = new Object[0];
        Object v64 = null;
        Object v65 = null;
        Object v66 = null;
        boolean v67 = false;
        Object[] v68 = new Object[0];
        Object v69 = null;
        Object[] v7 = new Object[0];
        Object v70 = null;
        Object v71 = null;
        Object v72 = null;
        Object v73 = null;
        Object[] v75 = new Object[0];
        boolean v77 = false;
        Object[] v78 = new Object[0];
        Object v79 = null;
        Object[] v8 = new Object[0];
        Object v80 = null;
        Object[] v81 = new Object[0];
        Object v82 = null;
        Object v84 = null;
        Object v85 = null;
        Object[] v86 = new Object[0];
        Object v87 = null;
        Object v9 = null;
        Object[] v90 = new Object[0];
        Object v91 = null;
        Object v92 = null;
        Object v93 = null;
        Object v94 = null;
        boolean v96 = false;
        Object[] v97 = new Object[0];
        Object v98 = null;
        Object v99 = null;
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
        long var50_26 = 0L;
        long var52_27 = 0L;
        long var54_28 = 0L;
        Object var56_45 = null;
        Object var57_46 = null;
        Object var58_47 = null;
        Object var59_48 = null;
        Object var60_29 = null;
        Object var61_30 = null;
        Object var61_31 = null;
        Object var62_32 = null;
        Object var62_33 = null;
        Object var63_34 = null;
        Object var63_35 = null;
        Object var64_36 = null;
        Object var64_37 = null;
        Object var65_38 = null;
        Object var66_39 = null;
        boolean var67_40 = false;
        Object var67_41 = null;
        Object var68_42 = null;
        Object var68_43 = null;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block191: {
            block184: {
                block183: {
                    block192: {
                        block182: {
                            block181: {
                                block180: {
                                    block179: {
                                        block178: {
                                            block177: {
                                                v0 = var2_2 = lk_.ab ^ 132521784090741L;
                                                var4_3 = v0 ^ 93653647315730L;
                                                var6_4 = v0 ^ 51426638730017L;
                                                var8_5 = v0 ^ 20112505793642L;
                                                var10_6 = v0 ^ 54409164803007L;
                                                var12_7 = v0 ^ 40240575095094L;
                                                var14_8 = v0 ^ 98616142386649L;
                                                var16_9 = v0 ^ 42915088033159L;
                                                var18_10 = v0 ^ 136773060370092L;
                                                var20_11 = v0 ^ 35303742134565L;
                                                var22_12 = v0 ^ 41532227983241L;
                                                var24_13 = v0 ^ 28481370273465L;
                                                var26_14 = v0 ^ 21825217965898L;
                                                var28_15 = v0 ^ 60685027181021L;
                                                var30_16 = v0 ^ 39192853732500L;
                                                var32_17 = v0 ^ 99396056532926L;
                                                var34_18 = v0 ^ 114053969348791L;
                                                var36_19 = v0 ^ 33854076118515L;
                                                var38_20 = v0 ^ 64516891240028L;
                                                var40_21 = v0 ^ 18565096752197L;
                                                var42_22 = v0 ^ 22493065183184L;
                                                var44_23 = v0 ^ 39900892992215L;
                                                var46_24 = v0 ^ 84499121503215L;
                                                var48_25 = v0 ^ 63360070784647L;
                                                var50_26 = v0 ^ 39086037588228L;
                                                var52_27 = v0 ^ 78292635246686L;
                                                var54_28 = v0 ^ 120337865805094L;
                                                var60_29 = v__.b();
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
                                                v4[1] = var26_14;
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
                                                v7[0] = var18_10;
                                                v8 = new Object[3];
                                                v8[2] = this.z.d(new Object[0]);
                                                v8[1] = this.z.a((Object[])v7).type;
                                                v8[0] = var30_16;
                                                if (var1_1.b(v8)) {
                                                    return;
                                                }
                                                try {
                                                    if (this.Q == null) {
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
                                                    if (!this.z.h(new Object[0])) break block177;
                                                }
                                                catch (MatchException v11) {
                                                    throw v11;
                                                }
                                                catch (MatchException v12) {
                                                    throw v12;
                                                }
                                                this.Q = null;
                                                this.aa = 0;
                                                return;
                                            }
                                            if (!this.z.b()) break block191;
                                            try {
                                                v13 = new Object[1];
                                                v13[0] = var48_25;
                                                this.z.a(v13);
                                                v14 = this;
                                            }
                                            catch (MatchException v15) {
                                                throw v15;
                                            }
                                            catch (MatchException v16) {
                                                throw v16;
                                            }
                                            if (v14.R == null) break block178;
                                            v18 = this;
                                            if (v18.S != null) break block179;
                                        }
                                        try {
                                            v21 = new Object[1];
                                            v21[0] = var8_5;
                                            if (this.z.e(v21) != false) return;
                                        }
                                        catch (MatchException v22) {
                                            throw v22;
                                        }
                                        catch (MatchException v23) {
                                            throw v23;
                                        }
                                        v24 = new Object[1];
                                        v24[0] = var40_21;
                                        this.z.c(v24);
                                        return;
                                    }
                                    v25 = new Object[3];
                                    v25[2] = this.z.M;
                                    v25[1] = var10_6;
                                    v25[0] = (dV)this.z.L.a();
                                    v26 = new Object[2];
                                    v26[1] = var4_3;
                                    v26[0] = uy_.a(v25);
                                    var61_30 = tr_.i(v26);
                                    try {
                                        if (var61_30 == -1) break block180;
                                    }
                                    catch (MatchException v27) {
                                        throw v27;
                                    }
                                    catch (MatchException v28) {
                                        throw v28;
                                    }
                                    v29 = lk_.l.player.getInventory().getSelectedSlot();
                                    if (v29 == var61_30) break block181;
                                }
                                v32 = this;
                                v34 = new Object[1];
                                v34[0] = var8_5;
                                if (!v32.z.e(v34)) {
                                    v35 = new Object[1];
                                    v35[0] = var40_21;
                                    this.z.c(v35);
                                }
                                this.Q = null;
                                this.R = null;
                                this.U.a(new Object[0]);
                                return;
                            }
                            try {
                                if (kd_.x.O != null) break block182;
                            }
                            catch (MatchException v36) {
                                throw v36;
                            }
                            catch (MatchException v37) {
                                throw v37;
                            }
                            v38 = new hc_(lk_.l.player);
                            break block192;
                        }
                        v38 = kd_.x.O;
                    }
                    var62_32 = v38;
                    v39 = new Object[1];
                    v39[0] = var44_23;
                    v40 = new Object[4];
                    v40[3] = true;
                    v40[2] = var62_32;
                    v40[1] = var36_19;
                    v40[0] = lD.b(v39);
                    var63_34 = va_.b(v40);
                    v41 = new Object[3];
                    v41[2] = var16_9;
                    v41[1] = var63_34;
                    v41[0] = this.R;
                    try {
                        if (!jX.a(v41)) break block183;
                    }
                    catch (MatchException v42) {
                        throw v42;
                    }
                    catch (MatchException v43) {
                        throw v43;
                    }
                    v44 = this;
                    v46 = new Object[2];
                    v46[1] = this.z.j.d(new Object[0]) * 50.0;
                    v46[0] = var14_8;
                    if (!v44.U.a(v46)) break block184;
                    v48 = this;
                    v50 = new Object[2];
                    v50[1] = var6_4;
                    v50[0] = this.R;
                    if (v48.z.c(v50)) {
                        ((KeyBindingAccessor)lk_.l.options.keyUse).setClickCount(1);
                        v51 = new Object[1];
                        v51[0] = var12_7;
                        this.z.b(v51);
                        this.U.a(new Object[0]);
                        this.z.j.e(new Object[0]);
                        var64_36 = this.R.getBlockPos();
                        if (!lk_.l.level.getBlockState(var64_36).isAir()) {
                            var64_36 = var64_36.relative(this.R.getDirection());
                        }
                        v52 = new Object[2];
                        v52[1] = var20_11;
                        v52[0] = var64_36;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)v52, (long)-8771861268882312914L, (long)var2_2);
                        v53 = new Object[2];
                        v53[1] = this.R;
                        v53[0] = var32_17;
                        this.y.a(v53);
                    }
                    break block184;
                }
                try {
                    v54 = this;
                }
                catch (MatchException v55) {
                    throw v55;
                }
                catch (MatchException v56) {
                    throw v56;
                }
                v57 = new Object[1];
                v57[0] = var8_5;
                if (!v54.z.e(v57)) {
                    v58 = new Object[1];
                    v58[0] = var40_21;
                    this.z.c(v58);
                }
                this.U.a(new Object[0]);
            }
            this.Q = null;
            this.R = null;
            return;
        }
        for (var61_31 = 0; var61_31 < this.Q.length; ++var61_31) {
            block196: {
                block197: {
                    block190: {
                        block194: {
                            block195: {
                                block189: {
                                    block188: {
                                        block193: {
                                            block186: {
                                                var62_33 = this.Q[var61_31];
                                                if (var62_33.getType() != HitResult.Type.BLOCK) continue;
                                                v59 = new Object[3];
                                                v59[2] = this.z.M;
                                                v59[1] = var10_6;
                                                v59[0] = (dV)this.z.L.a();
                                                v60 = new Object[1];
                                                v60[0] = var24_13;
                                                v61 = new Object[3];
                                                v61[2] = this.z.a(v60);
                                                v61[1] = uy_.a(v59);
                                                v61[0] = var54_28;
                                                var63_35 = tr_.h(v61);
                                                if (var63_35 == -1) break;
                                                var64_37 = (BlockHitResult)var62_33;
                                                var65_38 = var64_37.getBlockPos();
                                                var66_39 = lk_.l.level.getBlockState(var65_38).isAir();
                                                if (!var66_39) {
                                                    var65_38 = var65_38.relative(var64_37.getDirection());
                                                }
                                                v62 = new Object[4];
                                                v62[3] = lk_.l.player;
                                                v62[2] = var65_38;
                                                v62[1] = var22_12;
                                                v62[0] = var64_37.getBlockPos();
                                                if (this.z.i(v62)) continue;
                                                v63 = new Object[1];
                                                v63[0] = var24_13;
                                                v64 = this.z.a(v63);
                                                try {
                                                    if (this.z.v.a().booleanValue()) {
                                                    }
                                                    // pseudo: GOTO lbl_1000
                                                }
                                                catch (MatchException v65) {
                                                    throw v65;
                                                }
                                                catch (MatchException v66) {
                                                    throw v66;
                                                }
                                                if (this.z.v.e(new Object[0])) {
                                                    v67 = true;
                                                } else lbl_1000:
                                                // 2 sources

                                                {
                                                    v67 = false;
                                                }
                                                v68 = new Object[4];
                                                v68[3] = v67;
                                                v68[2] = var63_35;
                                                v68[1] = var28_15;
                                                v68[0] = v64;
                                                try {
                                                    if (!this.P.b(v68)) {
                                                        break;
                                                    }
                                                }
                                                catch (MatchException v69) {
                                                    throw v69;
                                                }
                                                catch (MatchException v70) {
                                                    throw v70;
                                                }
                                                if (!this.z.d(new Object[0])) break block188;
                                                try {
                                                    v71 = var66_39;
                                                }
                                                catch (MatchException v72) {
                                                    throw v72;
                                                }
                                                catch (MatchException v73) {
                                                    throw v73;
                                                }
                                                if (!v71) { /* pseudo: break block185 */ }
                                                v75 = new Object[1];
                                                v75[0] = var18_10;
                                                if (this.z.a(v75) != d1.Grim) break block186;
                                                v77 = true;
                                                break block193;
                                            }
                                            v77 = false;
                                        }
                                        v78 = new Object[2];
                                        v78[1] = v77;
                                        v78[0] = var52_27;
                                        if (StringDecryptor.a("r", (Object)v78, (long)-8923504300161667405L, (long)var2_2) == false) {
                                            try {
                                                if (var61_31 <= this.aa) { /* pseudo: break block187 */ }
                                            }
                                            catch (MatchException v79) {
                                                throw v79;
                                            }
                                            catch (MatchException v80) {
                                                throw v80;
                                            }
                                            v81 = new Object[2];
                                            v81[1] = var64_37.getLocation();
                                            v81[0] = var50_26;
                                            v82 = this.z.b(v81);
                                            if (!v82) {
                                                break;
                                            }
                                        } else {
                                            if (var61_31 != this.aa && (var67_41 = ((IBlockHitResult)var64_37).boze$getAttack()) != null) {
                                                var68_43 = lO.S.makeBoundingBox(var67_41);
                                                try {
                                                    if (var68_43.contains(lk_.l.player.getEyePosition())) break block188;
                                                }
                                                catch (MatchException v84) {
                                                    throw v84;
                                                }
                                                catch (MatchException v85) {
                                                    throw v85;
                                                }
                                                v86 = new Object[2];
                                                v86[1] = var67_41;
                                                v86[0] = var50_26;
                                                v87 = this.z.b(v86);
                                                if (!v87) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    var67_40 = false;
                                    v90 = new Object[3];
                                    v90[2] = var64_37;
                                    v90[1] = var42_22;
                                    v90[0] = this.z;
                                    var68_42 = uz_.b(v90);
                                    if (var68_42 && this.z.F.a() == dX.On) {
                                        var67_40 = true;
                                    }
                                    // pseudo: if (!lk_.l.level.getEntitiesOfClass(EndCrystal.class, var69_44 = new AABB(var65_38), (Predicate<EndCrystal>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onInteract$0(net.minecraft.world.entity.boss.enderdragon.EndCrystal ), (Lnet/minecraft/world/entity/boss/enderdragon/EndCrystal;)Z)()).isEmpty()) {
                                        var67_40 = true;
                                    }
                                    if (!lk_.l.level.getBlockState(var64_37.getBlockPos()).isAir()) break block194;
                                    try {
                                        v91 = var64_37;
                                        v92 = var63_35;
                                    }
                                    catch (MatchException v93) {
                                        throw v93;
                                    }
                                    catch (MatchException v94) {
                                        throw v94;
                                    }
                                    if (v92 != -2) break block189;
                                    v96 = true;
                                    break block195;
                                }
                                v96 = false;
                            }
                            v97 = new Object[3];
                            v97[2] = var46_24;
                            v97[1] = v96;
                            v97[0] = v91;
                            md_.a(v97);
                            break block196;
                        }
                        try {
                            v98 = var1_1;
                            v99 = this;
                            v100 = d2.Packet;
                            v101 = this.z.w.a();
                            if (this.z.D.a() == dT.Off) break block190;
                        }
                        catch (MatchException v102) {
                            throw v102;
                        }
                        catch (MatchException v103) {
                            throw v103;
                        }
                        v104 = true;
                        break block197;
                    }
                    v104 = false;
                }
                var56_45 = var63_35 == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
                var57_46 = var64_37;
                var58_47 = v104;
                var59_48 = v101;
                v105 = new Object[7];
                v105[6] = var56_45;
                v105[5] = var57_46;
                v105[4] = var58_47;
                v105[3] = var59_48;
                v105[2] = var34_18;
                v105[1] = v100;
                v105[0] = v99;
                v98.e(v105);
            }
            uE.a.put(var65_38, System.currentTimeMillis());
            v106 = new Object[2];
            v106[1] = var20_11;
            v106[0] = var65_38;
            StringDecryptor.a("\u00fd", (Object)this, (Object)v106, (long)-8771861268882312914L, (long)var2_2);
            v107 = new Object[2];
            v107[1] = var64_37;
            v107[0] = var32_17;
            this.y.a(v107);
            this.V = this.z.b(new Object[0]);
            try {
                if (!var67_40) continue;
            }
            catch (MatchException v108) {
                throw v108;
            }
            catch (MatchException v109) {
                throw v109;
            }
            uE.a.remove(var65_38);
        v110 = new Object[1];
        v110[0] = var38_20;
        this.P.a(v110);
        this.Q = null;
        this.aa = 0;

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    }
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List c(Object[] objectArray) {
        Object object;
        block16: {
            long l = (Long)objectArray[0];
            long l10 = (l = ab ^ l) ^ 0x156A4C96F650L;
            ArrayList arrayList = new ArrayList();
            Iterator<Entity> iterator = lk_.l.level.entitiesForRendering().iterator();
            CallSite callSite = StringDecryptor.a("r", (long)1839412631144051670L, (long)l);
            while (iterator.hasNext()) {
                CallSite callSite2;
                int n;
                Entity entity;
                block17: {
                    block18: {
                        entity = iterator.next();
                        object = entity;
                        if (l <= 0L || callSite != null) break block16;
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
                        if (n == 0 && l >= 0L) continue;
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = entity;
                        objectArray2[0] = l10;
                        n = this.M.b(objectArray2) ? 1 : 0;
                    }
                    callSite2 = callSite;
                }
                if (l >= 0L) {
                    if (callSite2 == null) {
                        if (n == 0 && l > 0L) continue;
                        double d = entity.getEyePosition().distanceTo(lk_.l.player.getEyePosition()) - (this.z.o.a(new Object[0]) + 2.5);
                        n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                    }
                    callSite2 = callSite;
                }
                if (l > 0L) {
                    if (callSite2 == null) {
                        if (n > 0 && l >= 0L) continue;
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
                if (callSite2 != null || n <= 0 && l > 0L) continue;
                n = arrayList.add((LivingEntity)entity) ? 1 : 0;
            }
            object = arrayList.stream().sorted(Comparator.comparing(livingEntity -> Float.valueOf(livingEntity.distanceTo(lk_.l.player)))).collect(Collectors.toList());
        }
        return (List)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List d(Object[] objectArray) {
        Object object;
        block15: {
            long l = (Long)objectArray[0];
            long l10 = (l = ab ^ l) ^ 0x741ABF30B251L;
            CallSite callSite = StringDecryptor.a("r", (long)-5222307939758006826L, (long)l);
            if (!this.N.a().booleanValue()) {
                return new ArrayList();
            }
            ArrayList arrayList = new ArrayList();
            Iterator iterator = ((CopyOnWriteArrayList)((Object)StringDecryptor.a("\u00fd", (Object)nP.x, (Object)new Object[0], (long)-5342919250626421324L, (long)l))).iterator();
            while (iterator.hasNext()) {
                CallSite callSite2;
                Object object2;
                pK pK3;
                block17: {
                    block18: {
                        double d;
                        block16: {
                            boolean bl;
                            pK3 = (pK)iterator.next();
                            object = this.M.a(new Object[0]).a();
                            if (l <= 0L || callSite != null) break block15;
                            try {
                                bl = (Boolean)object;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (bl) break block16;
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = l10;
                            objectArray2[0] = pK3.e;
                            object2 = StringDecryptor.a("r", (Object)objectArray2, (long)-5691973455038822006L, (long)l);
                            callSite2 = callSite;
                            if (l < 0L) break block17;
                            if (callSite2 != null) break block18;
                            if (object2 != false && l > 0L) continue;
                        }
                        object2 = (d = pK3.a.distanceTo(lk_.l.player.getEyePosition()) - (this.z.o.a(new Object[0]) + 2.5)) == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                    }
                    callSite2 = callSite;
                }
                if (callSite2 != null || object2 > 0 && l >= 0L) continue;
                object2 = arrayList.add(pK3);
            }
            object = arrayList.stream().sorted(Comparator.comparing(pK2 -> pK2.a.distanceTo(lk_.l.player.position()))).collect(Collectors.toList());
        }
        return object;
    }

    @EventHandler
    public void a(gJ gJ2) {
        long l = ab ^ 0xD33B665AC22L;
        long l10 = l ^ 0x2AD195FA8E8EL;
        int[] nArray = v__.b();
        lk_ lk_2 = this;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        lk_2.m(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gv_ gv_2) {
        long l = ab ^ 0x60CCC884607DL;
        if (this.Z == null) return;
        try {
            if (!gv_2.b.getUUID().equals(this.Z.d)) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        this.Z = null;
        this.Q = null;
    }

    private static /* synthetic */ boolean lambda$onInteract$0(EndCrystal endCrystal) {
        return true;
    }

    private /* synthetic */ boolean lambda$calculate$1(pK pK2, BlockPos blockPos) {
        long l = ab ^ 0x2C11A5C32722L;
        int[] nArray = v__.b();
        boolean bl = blockPos.getY();
        return bl;
    }

    private /* synthetic */ boolean lambda$calculate$0(LivingEntity livingEntity, BlockPos blockPos) {
        long l = ab ^ 0x32B6F6EDCDCL;
        int[] nArray = v__.b();
        boolean bl = blockPos.getY();
        return bl;
    }

    static {
        ab = 69163710161865L;
        db = new HashMap(13);
        x = new lk_();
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

