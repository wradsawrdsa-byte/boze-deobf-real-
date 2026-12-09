/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Boze;
import dev.boze.client.ChatUtility;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.a__;
import dev.boze.client.ad_;
import dev.boze.client.ae_;
import dev.boze.client.af_;
import dev.boze.client.ag_;
import dev.boze.client.ah_;
import dev.boze.client.ai_;
import dev.boze.client.d2;
import dev.boze.client.d3;
import dev.boze.client.dN;
import dev.boze.client.gH;
import dev.boze.client.lO;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.og_;
import dev.boze.client.r1;
import dev.boze.client.sC;
import dev.boze.client.s_;
import dev.boze.client.sv_;
import dev.boze.client.t6;
import dev.boze.client.tB;
import dev.boze.client.tE;
import dev.boze.client.t_;
import dev.boze.client.tr_;
import dev.boze.client.u1;
import dev.boze.client.uC;
import dev.boze.client.uD;
import dev.boze.client.uE;
import dev.boze.client.uf_;
import dev.boze.client.uy_;
import dev.boze.client.uz_;
import dev.boze.client.v__;
import dev.boze.client.vd_;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lC
extends Module {
    public static final lC x;
    public static boolean y;
    private final ModeOption z;
    private final ModeOption A;
    private final ModeOption B;
    private final ModeOption C;
    private final ModeOption D;
    private final ModeOption E;
    private final BooleanOption F;
    private final ModeOption G;
    private final BooleanOption H;
    private final BooleanOption I;
    private final ModeOption J;
    private final BooleanOption K;
    private final BooleanOption L;
    private final boolean M = false;
    private final boolean N = true;
    private final double O = 4.5;
    private final double P = 4.5;
    private final tE Q;
    private boolean R;
    public final Timer S;
    private final Timer T;
    private HitResult U;
    private float[] V;
    private static final long W;
    private static final Map Z;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void a(Object[] objectArray) {
        String string;
        block5: {
            string = (String)objectArray[0];
            long l = (Long)objectArray[1];
            l = W ^ l;
            if (!y) return;
            if (lC.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/lC.a>" + lC.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lC.a>" + string);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    public lC() {
        long l = W ^ 0x15D4578CAE88L;
        long l10 = l ^ 0x29BB7B5E6A0CL;
        super("PearlPhase", "Automatically pearl phases", ModuleCategory.Combat, l10);
        this.z = new ModeOption("Mode", RotationMode.Grim, "Interaction mode to use\n - NCP: For cc, 6b6t, etc.\n - Grim: For 2b2t, grim cc, etc.\n");
        this.A = new ModeOption("When", ai_.Always, "When to pearl\n - Always: Always pearl\n - Forward: Only pearl when moving forward\n - Omni: Pearl when moving in any direction\n");
        this.B = new ModeOption("Await", ad_.Off, "Await horizontal collision/input to phase\n - Off: Don't wait, phase or disable instantly\n - Once: Wait once, disable after phasing\n - Repeat: Wait, stay enabled after phasing\nPlaceBlock won't work if Await is Off\n");
        this.C = new ModeOption("Swap", dN.Silent, "Auto swap mode");
        this.D = new ModeOption("OnlyMining", af_.Off, "Only phase into blocks being mined\nUseful for countering Surround mine-outs\n - Off: Don't check if block being mined\n - On: Always check if block being mined\n - OnlySurround: Only check when Surround is on\n - OSPlus: OnlySurrounded, but more:\nOSPlus overwrites When to Always for mining phases\nSo you can use When -> Omni and use WASD to normal phase\n", () -> {
            boolean bl;
            long l = W ^ 0x15EE5D90D61DL;
            try {
                bl = this.B.a() != ad_.Off;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.E = new ModeOption("PlaceBlock", ag_.On, "Place a block before throwing the pearl\n - Off: Won't place a block, even if no blocks found\n - On: Will place a block if no blocks in any direction found\n - Always: Will always place a block in best direction if missing\n", () -> {
            boolean bl;
            lC lC2;
            long l = W ^ 0x74E7966867CDL;
            long l10 = l ^ 0x4768F10AB686L;
            int[] nArray = v__.b();
            try {
                lC2 = this;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = lC2.a(objectArray);
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.F = new BooleanOption("Sequential", true, "Sequence pearl throw after block place", () -> {
            boolean bl;
            block10: {
                lC lC2;
                Enum enum_;
                long l = W ^ 0x2E9F768CE162L;
                long l10 = l ^ 0x1D1011EE3029L;
                int[] nArray = v__.b();
                try {
                    enum_ = this.E.a();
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
                try {
                    if (enum_ == ad_.Off) break block10;
                    lC2 = this;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    bl = lC2.a(objectArray);
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            bl = false;
            return bl;
        });
        this.G = new ModeOption("Priority", ah_.Yaw, "Priority for selecting phase direction\n - Yaw: Closest direction to line*\n - FOV: Closest direction in FOV\n - Distance: Closest direction by distance\n*line from player block center through player center\n");
        this.H = new BooleanOption("Corners", true, "Consider corner blocks");
        this.I = new BooleanOption("AvoidEntities", true, "Avoid directions with entities in the way\nUseful for avoiding crystals\n");
        this.J = new ModeOption("InBlocks", ae_.Off, "Allow phasing while already in a block\n - Off: Don't allow phasing when in blocks\n - Crawl: Allow phasing when in blocks while crawling\n - Any: Allow phasing when in blocks regardless of crawling\n - Protocol: Don't allow phasing when in blocks or while crawling\nCrawl works on 2b2t - lets you phase through multiple blocks\nProtocol is for 1.20 and below\n");
        this.K = new BooleanOption("SkipCheck", false, "Don't check if block being pearled to is solid\nIf enabled, will only check block underneath\nThis is useful for countering self trap being mined out\n");
        this.L = new BooleanOption("FeetPhase", true, "Phase straight down into a non-air block sharing your own feet block(s)\nFor thin blocks like glass panes that sit inside your bounding box without colliding\nWhen your BB can still move but a feet cell isn't air, pearl into it instead of a wall\n");
        this.M = false;
        this.N = true;
        this.O = 4.5;
        this.P = 4.5;
        this.Q = new tE(this, 400);
        this.S = new Timer();
        this.T = new Timer();
        this.U = null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block6: {
            boolean bl;
            long l;
            block7: {
                block5: {
                    l = (Long)objectArray[0];
                    long l10 = l ^ 0x2D151220132DL;
                    this.R = false;
                    CallSite callSite = StringDecryptor.a("r", (long)-379796809992056598L, (long)l);
                    this.U = null;
                    this.V = null;
                    String string = String.valueOf(this.J.a());
                    String string2 = String.valueOf(this.G.a());
                    String string3 = String.valueOf(this.E.a());
                    String string4 = String.valueOf(this.B.a());
                    String string5 = String.valueOf(this.A.a());
                    String string6 = String.valueOf(this.z.a());
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l10;
                    objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lC.k>" + string6 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lC.k>" + string5 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lC.k>" + string4 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lC.k>" + string3 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lC.k>" + string2 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lC.k>" + string;
                    StringDecryptor.a("r", (Object)objectArray2, (long)-336880023509106656L, (long)l);
                    Boze.d.unsubscribe(og_.class);
                    CallSite callSite2 = callSite;
                    if (callSite2 == null) break block6;
                    try {
                        if (StringDecryptor.a("r", (long)-300196900348878755L, (long)l) == false) break block5;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = false;
                    break block7;
                }
                bl = true;
            }
            StringDecryptor.a("r", (boolean)bl, (long)-357260760015832693L, (long)l);
        }
    }

    public boolean b(Object[] objectArray) {
        boolean bl;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                long l10 = (l = W ^ l) ^ 0x6FA3FEDB729EL;
                CallSite callSite = StringDecryptor.a("r", (long)2420668492905974727L, (long)l);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = 1000.0;
                objectArray2[0] = l10;
                bl = this.S.a(objectArray2);
                if (callSite != null) break block2;
                if (bl) break block3;
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=400)
    public void a(RotationEvent var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object[] v10 = new Object[0];
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object[] v14 = new Object[0];
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object[] v18 = new Object[0];
        Object[] v19 = new Object[0];
        Object v2 = null;
        Object[] v20 = new Object[0];
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object[] v24 = new Object[0];
        Object[] v25 = new Object[0];
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object[] v29 = new Object[0];
        Object[] v3 = new Object[0];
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
        Object[] v40 = new Object[0];
        Object v41 = null;
        Object v42 = null;
        Object[] v43 = new Object[0];
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        String v48 = null;
        Object[] v49 = new Object[0];
        Object[] v5 = new Object[0];
        Object v50 = null;
        Object v51 = null;
        Object v52 = null;
        Object[] v53 = new Object[0];
        Object[] v54 = new Object[0];
        Object[] v55 = new Object[0];
        Object v56 = null;
        Object v57 = null;
        Object[] v58 = new Object[0];
        Object[] v59 = new Object[0];
        Object v6 = null;
        Object[] v60 = new Object[0];
        Object[] v7 = new Object[0];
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
        Object var38_20 = null;
        Object var39_21 = null;
        Object var40_22 = null;
        Object var41_23 = null;
        Object var42_27 = null;
        Object var42_28 = null;
        Object var43_29 = null;
        Object var44_24 = null;
        Object var45_25 = null;
        Object var46_26 = null;
        Object var47_30 = null;
        Object var48_31 = null;
        Object var49_32 = null;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block80: {
            block77: {
                block78: {
                    block81: {
                        block79: {
                            block76: {
                                block75: {
                                    v0 = var2_2 = lC.W ^ 28350171197782L;
                                    var4_3 = v0 ^ 24093337170110L;
                                    var6_4 = v0 ^ 82901365699963L;
                                    var8_5 = v0 ^ 112182093491461L;
                                    var10_6 = v0 ^ 137975122671016L;
                                    var12_7 = v0 ^ 81186803939385L;
                                    var14_8 = v0 ^ 25970212376849L;
                                    var16_9 = v0 ^ 77376949091685L;
                                    var18_10 = v0 ^ 86851953350885L;
                                    var20_11 = v0 ^ 85418914898555L;
                                    var22_12 = v0 ^ 118275927315636L;
                                    var24_13 = v0 ^ 82074048335758L;
                                    var26_14 = v0 ^ 12256946505421L;
                                    var28_15 = v0 ^ 33734986738697L;
                                    var30_16 = v0 ^ 46487358726173L;
                                    var32_17 = v0 ^ 9314555603044L;
                                    var34_18 = v0 ^ 133533478173316L;
                                    var36_19 = v0 ^ 108682115035767L;
                                    var38_20 = v__.b();
                                    try {
                                        v1 = new Object[3];
                                        v1[2] = true;
                                        v1[1] = var10_6;
                                        v1[0] = (RotationMode)this.z.a();
                                        if (var1_1.b(v1)) {
                                            return;
                                        }
                                    }
                                    catch (MatchException v2) {
                                        throw new RuntimeException(v2);
                                    }
                                    v3 = new Object[2];
                                    v3[1] = 350.0;
                                    v3[0] = var20_11;
                                    try {
                                        try {
                                            if (this.T.a(v3)) break block75;
                                        }
                                        catch (MatchException v4) {
                                            throw new RuntimeException(v4);
                                        }
                                        v5 = new Object[2];
                                        v5[1] = var18_10;
                                        v5[0] = "On cooldown (" + this.T.b(new Object[0]) + " of 350ms)";
                                        lC.a(v5);
                                        return;
                                    }
                                    catch (MatchException v6) {
                                        throw new RuntimeException(v6);
                                    }
                                }
                                v7 = new Object[1];
                                v7[0] = var8_5;
                                try {
                                    if (StringDecryptor.a("r", (Object)v7, (long)3511001972334423019L, (long)var2_2) != false) {
                                        v8 = new Object[2];
                                        v8[1] = var18_10;
                                        v8[0] = "Paused - hit the anticheat rotation limit";
                                        lC.a(v8);
                                        return;
                                    }
                                }
                                catch (MatchException v9) {
                                    throw new RuntimeException(v9);
                                }
                                v10 = new Object[1];
                                v10[0] = var4_3;
                                var39_21 = this.b(v10);
                                try {
                                    if (var39_21 != null) break block76;
                                }
                                catch (MatchException v11) {
                                    try {
                                        throw new RuntimeException(v11);
                                    }
                                    catch (MatchException v12) {
                                        throw new RuntimeException(v12);
                                    }
                                }
                                {
                                    v13 = this.B.a() == ad_.Off ? "disabling" : "waiting";
                                }
                                try {
                                    v14 = new Object[2];
                                    v14[1] = var18_10;
                                    v14[0] = "No block to phase into, " + v13;
                                    lC.a(v14);
                                    v15 = this;
                                }
                                catch (MatchException v16) {
                                    try {
                                        throw new RuntimeException(v16);
                                    }
                                    catch (MatchException v17) {
                                        throw new RuntimeException(v17);
                                    }
                                }
                                {
                                    if (v15.B.a() != ad_.Off) return;
                                }
                                v18 = new Object[1];
                                v18[0] = var6_4;
                                this.m(v18);
                                return;
                            }
                            v19 = new Object[1];
                            v19[0] = var36_19;
                            var40_22 = this.d(v19);
                            v20 = new Object[2];
                            v20[1] = var39_21;
                            v20[0] = var28_15;
                            var41_23 = this.c(v20);
                            try {
                                if (!var40_22) {
                                }
                                // pseudo: GOTO lbl_1000
                            }
                            catch (MatchException v21) {
                                throw new RuntimeException(v21);
                            }
                            try {
                                if (!var41_23) break block77;
                            }
                            catch (MatchException v22) {
                                try {
                                    throw new RuntimeException(v22);
                                }
                                catch (MatchException v23) {
                                    throw new RuntimeException(v23);
                                }
                            }
lbl_1000:
                            // 2 sources

                            {
                                v24 = new Object[2];
                                v24[1] = var39_21;
                                v24[0] = var26_14;
                                var44_24 = var41_23 != false ? " - target no longer solid" : " - currently blocked";
                                var45_25 = lC.a(v24);
                                var46_26 = var39_21.toShortString();
                            }
                            try {
                                v25 = new Object[2];
                                v25[1] = var18_10;
                                v25[0] = "Can't phase into " + var46_26 + " (" + var45_25 + ") right now" + var44_24;
                                lC.a(v25);
                                v26 = this;
                            }
                            catch (MatchException v27) {
                                try {
                                    throw new RuntimeException(v27);
                                }
                                catch (MatchException v28) {
                                    throw new RuntimeException(v28);
                                }
                            }
                            {
                                if (v26.B.a() != ad_.Off) { /* pseudo: GOTO lbl_1000 */ }
                            }
                            try {
                                v29 = new Object[1];
                                v29[0] = var6_4;
                                this.m(v29);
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
                                            try {
                                                throw new RuntimeException(v33);
                                            }
                                            catch (MatchException v34) {
                                                try {
                                                    throw new RuntimeException(v34);
                                                }
                                                catch (MatchException v35) {
                                                    try {
                                                        throw new RuntimeException(v35);
                                                    }
                                                    catch (MatchException v36) {
                                                        try {
                                                            throw new RuntimeException(v36);
                                                        }
                                                        catch (MatchException v37) {
                                                            throw new RuntimeException(v37);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
lbl_1000:
                            // 1 sources

                            {
                                if (var40_22) break block78;
                                if (this.E.a() == ag_.Off) break block78;
                            }
                            v38 = new Object[1];
                            v38[0] = var30_16;
                            if (this.a(v38)) break block78;
                            v39 = new Object[3];
                            v39[2] = (dN)this.C.a();
                            v39[1] = uy_.d;
                            v39[0] = var34_18;
                            if (tr_.h(v39) == -1) break block78;
                            v40 = new Object[4];
                            v40[3] = d3.All;
                            v40[2] = var39_21;
                            v40[1] = null;
                            v40[0] = var32_17;
                            try {
                                if (!uE.a(v40)) break block78;
                            }
                            catch (MatchException v41) {
                                try {
                                    throw new RuntimeException(v41);
                                }
                                catch (MatchException v42) {
                                    throw new RuntimeException(v42);
                                }
                            }
                            {
                                var42_27 /* !! */  = this.z.a() == RotationMode.NCP ? sC.a : sv_.a;
                            }
                            try {
                                v43 = new Object[8];
                                v43[7] = 4.5;
                                v43[6] = 4.5;
                                v43[5] = true;
                                v43[4] = var12_7;
                                v43[3] = false;
                                v43[2] = var42_27 /* !! */ ;
                                v43[1] = var39_21;
                                v43[0] = null;
                                this.U = uC.b(v43);
                                v44 = var39_21.toShortString();
                                v45 = this.U;
                            }
                            catch (MatchException v46) {
                                try {
                                    throw new RuntimeException(v46);
                                }
                                catch (MatchException v47) {
                                    throw new RuntimeException(v47);
                                }
                            }
                            {
                                if (v45 == null) break block79;
                            }
                            v48 = " (against " + ((BlockHitResult)this.U).getBlockPos().toShortString() + ", side " + String.valueOf(((BlockHitResult)this.U).getDirection()) + ")";
                            break block81;
                        }
                        v48 = " - no spot found";
                    }
                    try {
                        v49 = new Object[2];
                        v49[1] = var18_10;
                        v49[0] = "Placing a block at " + v44 + " first" + (String)v48;
                        lC.a(v49);
                        v50 = this;
                    }
                    catch (MatchException v51) {
                        try {
                            throw new RuntimeException(v51);
                        }
                        catch (MatchException v52) {
                            throw new RuntimeException(v52);
                        }
                    }
                    {
                        if (v50.U == null) break block78;
                    }
                    v53 = new Object[2];
                    v53[1] = this.U.getLocation();
                    v53[0] = var22_12;
                    var1_1.c(v53);
                }
                this.R = false;
                return;
            }
            this.S.a(new Object[0]);
            v54 = new Object[2];
            v54[1] = var39_21;
            v54[0] = var24_13;
            this.V = this.a(v54);
            v55 = new Object[2];
            v55[1] = var39_21;
            v55[0] = var16_9;
            var42_28 = StringDecryptor.a("\u00fd", (Object)this, (Object)v55, (long)3577256018135158116L, (long)var2_2);
            try {
                try {
                    if (var42_28 == null) break block80;
                }
                catch (MatchException v56) {
                    throw new RuntimeException(v56);
                }
                if (this.R) break block80;
            }
            catch (MatchException v57) {
                throw new RuntimeException(v57);
            }
            v58 = new Object[2];
            v58[1] = var14_8;
            v58[0] = var42_28.position();
            var43_29 = t6.a(v58);
            v59 = new Object[2];
            v59[1] = var18_10;
            v59[0] = "Item frame in the way at " + var42_28.blockPosition().toShortString() + ", aiming at it to clear";
            lC.a(v59);
            var1_1.e = var43_29[0];
            var1_1.f = var43_29[1];
            var1_1.b(new Object[]{true});
            return;
        }
        var47_30 = String.format("%.1f", new Object[]{Float.valueOf(this.V[1])});
        var48_31 = String.format("%.1f", new Object[]{Float.valueOf(this.V[0])});
        var49_32 = var39_21.toShortString();
        v60 = new Object[2];
        v60[1] = var18_10;
        v60[0] = "Aiming at " + var49_32 + " to phase (yaw " + var48_31 + ", pitch " + var47_30 + ")";
        lC.a(v60);
        var1_1.e = this.V[0];
        var1_1.f = this.V[1];
        var1_1.b(new Object[]{true});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=400)
    public void a(gH var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object[] v11 = new Object[0];
        Object v12 = null;
        Object[] v13 = new Object[0];
        Object v14 = null;
        Object[] v15 = new Object[0];
        Object v16 = null;
        Object[] v17 = new Object[0];
        Object v18 = null;
        Object[] v19 = new Object[0];
        Object v2 = null;
        Object v20 = null;
        Object[] v21 = new Object[0];
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object[] v28 = new Object[0];
        Object[] v29 = new Object[0];
        Object[] v3 = new Object[0];
        Object[] v30 = new Object[0];
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object[] v34 = new Object[0];
        Object[] v35 = new Object[0];
        Object[] v36 = new Object[0];
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        String v41 = null;
        Object[] v42 = new Object[0];
        Object[] v43 = new Object[0];
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object[] v47 = new Object[0];
        Object[] v48 = new Object[0];
        Object v49 = null;
        Object v5 = null;
        Object[] v50 = new Object[0];
        Object[] v51 = new Object[0];
        Object[] v52 = new Object[0];
        Object v53 = null;
        Object v54 = null;
        Object v55 = null;
        Object v56 = null;
        Object[] v57 = new Object[0];
        Object[] v58 = new Object[0];
        Object v59 = null;
        Object v6 = null;
        Object v60 = null;
        Object v61 = null;
        Object v62 = null;
        Object[] v63 = new Object[0];
        Object[] v64 = new Object[0];
        Object v65 = null;
        Object v66 = null;
        Object[] v67 = new Object[0];
        Object v68 = null;
        Object[] v69 = new Object[0];
        Object[] v7 = new Object[0];
        Object[] v70 = new Object[0];
        Object[] v71 = new Object[0];
        Object[] v72 = new Object[0];
        Object v73 = null;
        Object[] v74 = new Object[0];
        Object v75 = null;
        Object v76 = null;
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
        long var26_14 = 0L;
        long var28_15 = 0L;
        long var2_2 = 0L;
        long var30_16 = 0L;
        long var32_17 = 0L;
        long var34_18 = 0L;
        long var36_19 = 0L;
        long var38_20 = 0L;
        Object var40_21 = null;
        Object var41_22 = null;
        Object var42_23 = null;
        Object var42_24 = null;
        Object var43_25 = null;
        Object var43_26 = null;
        Object var44_27 = null;
        Object var44_28 = null;
        Object var45_33 = null;
        Object var46_34 = null;
        Object var47_35 = null;
        Object var48_29 = null;
        Object var49_30 = null;
        long var4_3 = 0L;
        Object var50_31 = null;
        Object var51_32 = null;
        Object var52_36 = null;
        Object var53_37 = null;
        Object var54_38 = null;
        Object var55_39 = null;
        Object var56_40 = null;
        Object var57_41 = null;
        Object var58_42 = null;
        Object var59_43 = null;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block90: {
            block88: {
                block89: {
                    block87: {
                        block86: {
                            block85: {
                                block84: {
                                    block82: {
                                        block91: {
                                            block83: {
                                                block81: {
                                                    block76: {
                                                        block80: {
                                                            block79: {
                                                                block78: {
                                                                    block77: {
                                                                        block75: {
                                                                            v0 = var2_2 = lC.W ^ 76316504970274L;
                                                                            var4_3 = v0 ^ 89559847999374L;
                                                                            var6_4 = v0 ^ 80580851324362L;
                                                                            var8_5 = v0 ^ 26138663276559L;
                                                                            var10_6 = v0 ^ 125401797866634L;
                                                                            var12_7 = v0 ^ 97670548493142L;
                                                                            var14_8 = v0 ^ 29685242730513L;
                                                                            var16_9 = v0 ^ 20194132671889L;
                                                                            var18_10 = v0 ^ 18600629349562L;
                                                                            var20_11 = v0 ^ 18761488598799L;
                                                                            var22_12 = v0 ^ 96232252384185L;
                                                                            var24_13 = v0 ^ 72630349580669L;
                                                                            var26_14 = v0 ^ 95591088028838L;
                                                                            var28_15 = v0 ^ 135798583543469L;
                                                                            var30_16 = v0 ^ 120350281936411L;
                                                                            var32_17 = v0 ^ 41586897543152L;
                                                                            var34_18 = v0 ^ 18521280750653L;
                                                                            var36_19 = v0 ^ 68687752419075L;
                                                                            var38_20 = v0 ^ 22788559829588L;
                                                                            var40_21 = v__.b();
                                                                            try {
                                                                                v1 = new Object[2];
                                                                                v1[1] = var4_3;
                                                                                v1[0] = a__.Sequential;
                                                                                if (var1_1.a(v1)) {
                                                                                    return;
                                                                                }
                                                                            }
                                                                            catch (MatchException v2) {
                                                                                throw new RuntimeException(v2);
                                                                            }
                                                                            v3 = new Object[1];
                                                                            v3[0] = var6_4;
                                                                            var41_22 = this.b(v3);
                                                                            try {
                                                                                if (var41_22 != null) break block75;
                                                                            }
                                                                            catch (MatchException v4) {
                                                                                try {
                                                                                    throw new RuntimeException(v4);
                                                                                }
                                                                                catch (MatchException v5) {
                                                                                    throw new RuntimeException(v5);
                                                                                }
                                                                            }
                                                                            {
                                                                                v6 = this.B.a() == ad_.Off ? "disabling" : "waiting";
                                                                            }
                                                                            try {
                                                                                v7 = new Object[2];
                                                                                v7[1] = var16_9;
                                                                                v7[0] = "No block to phase into, " + v6;
                                                                                lC.a(v7);
                                                                                v8 = this;
                                                                            }
                                                                            catch (MatchException v9) {
                                                                                try {
                                                                                    throw new RuntimeException(v9);
                                                                                }
                                                                                catch (MatchException v10) {
                                                                                    throw new RuntimeException(v10);
                                                                                }
                                                                            }
                                                                            {
                                                                                if (v8.B.a() != ad_.Off) return;
                                                                            }
                                                                            v11 = new Object[1];
                                                                            v11[0] = var8_5;
                                                                            this.m(v11);
                                                                            return;
                                                                        }
                                                                        try {
                                                                            if (this.U == null) break block76;
                                                                        }
                                                                        catch (MatchException v12) {
                                                                            throw new RuntimeException(v12);
                                                                        }
                                                                        v13 = new Object[3];
                                                                        v13[2] = (dN)this.C.a();
                                                                        v13[1] = uy_.d;
                                                                        v13[0] = var32_17;
                                                                        var42_23 = tr_.h(v13);
                                                                        try {
                                                                            try {
                                                                                if (var42_23 != -1) break block77;
                                                                            }
                                                                            catch (MatchException v14) {
                                                                                throw new RuntimeException(v14);
                                                                            }
                                                                            v15 = new Object[2];
                                                                            v15[1] = var16_9;
                                                                            v15[0] = "Wanted to place a block first but none in inventory";
                                                                            lC.a(v15);
                                                                            this.U = null;
                                                                            return;
                                                                        }
                                                                        catch (MatchException v16) {
                                                                            throw new RuntimeException(v16);
                                                                        }
                                                                    }
                                                                    var43_25 = (BlockHitResult)this.U;
                                                                    var44_27 = var43_25.getBlockPos().relative(var43_25.getDirection());
                                                                    try {
                                                                        try {
                                                                            v17 = new Object[3];
                                                                            v17[2] = var42_23;
                                                                            v17[1] = var30_16;
                                                                            v17[0] = (dN)this.C.a();
                                                                            if (this.Q.a(v17)) break block78;
                                                                        }
                                                                        catch (MatchException v18) {
                                                                            throw new RuntimeException(v18);
                                                                        }
                                                                        v19 = new Object[2];
                                                                        v19[1] = var16_9;
                                                                        v19[0] = "Couldn't switch to the block to place (slot " + var42_23 + ")";
                                                                        lC.a(v19);
                                                                        this.U = null;
                                                                        return;
                                                                    }
                                                                    catch (MatchException v20) {
                                                                        throw new RuntimeException(v20);
                                                                    }
                                                                }
                                                                var48_29 = var42_23;
                                                                var49_30 = String.valueOf(var43_25.getDirection());
                                                                var50_31 = var43_25.getBlockPos().toShortString();
                                                                var51_32 = var44_27.toShortString();
                                                                v21 = new Object[2];
                                                                v21[1] = var16_9;
                                                                v21[0] = "Placing a block at " + var51_32 + " (against " + var50_31 + ", side " + var49_30 + ", slot " + var48_29 + ")";
                                                                lC.a(v21);
                                                                try {
                                                                    v22 = var1_1;
                                                                    v23 = this;
                                                                    v24 = d2.Packet;
                                                                    v25 = var43_25;
                                                                    if (var42_23 != -2) break block79;
                                                                    v26 = InteractionHand.OFF_HAND;
                                                                    break block80;
                                                                }
                                                                catch (MatchException v27) {
                                                                    throw new RuntimeException(v27);
                                                                }
                                                            }
                                                            v26 = InteractionHand.MAIN_HAND;
                                                        }
                                                        v28 = new Object[5];
                                                        v28[4] = v26;
                                                        v28[3] = var34_18;
                                                        v28[2] = v25;
                                                        v28[1] = v24;
                                                        v28[0] = v23;
                                                        v22.d(v28);
                                                        uE.a.put(var44_27, System.currentTimeMillis());
                                                        this.U = null;
                                                        v29 = new Object[1];
                                                        v29[0] = var10_6;
                                                        this.Q.a(v29);
                                                        return;
                                                    }
                                                    try {
                                                        v30 = new Object[2];
                                                        v30[1] = 350.0;
                                                        v30[0] = var20_11;
                                                        v31 = this.T.a(v30);
                                                    }
                                                    catch (MatchException v32) {
                                                        try {
                                                            throw new RuntimeException(v32);
                                                        }
                                                        catch (MatchException v33) {
                                                            throw new RuntimeException(v33);
                                                        }
                                                    }
                                                    {
                                                        if (v31) break block81;
                                                    }
                                                    v34 = new Object[2];
                                                    v34[1] = var16_9;
                                                    v34[0] = "On cooldown (" + this.T.b(new Object[0]) + " of 350ms)";
                                                    lC.a(v34);
                                                    return;
                                                }
                                                v35 = new Object[1];
                                                v35[0] = var36_19;
                                                var42_24 = this.d(v35);
                                                v36 = new Object[2];
                                                v36[1] = var41_22;
                                                v36[0] = var24_13;
                                                var43_26 = this.c(v36);
                                                try {
                                                    if (!var42_24) {
                                                    }
                                                    // pseudo: GOTO lbl_1000
                                                }
                                                catch (MatchException v37) {
                                                    throw new RuntimeException(v37);
                                                }
                                                try {
                                                    if (!var43_26) break block82;
                                                }
                                                catch (MatchException v38) {
                                                    try {
                                                        throw new RuntimeException(v38);
                                                    }
                                                    catch (MatchException v39) {
                                                        throw new RuntimeException(v39);
                                                    }
                                                }
lbl_1000:
                                                // 2 sources

                                                {
                                                    v40 = var41_22.toShortString();
                                                    if (!var43_26) break block83;
                                                }
                                                v41 = " - target no longer solid";
                                                break block91;
                                            }
                                            v41 = " - currently blocked";
                                        }
                                        v42 = new Object[2];
                                        v42[1] = var16_9;
                                        v42[0] = "Can't phase into " + v40 + " right now" + v41;
                                        lC.a(v42);
                                        return;
                                    }
                                    v43 = new Object[2];
                                    v43[1] = var41_22;
                                    v43[0] = var14_8;
                                    var44_28 = StringDecryptor.a("\u00fd", (Object)this, (Object)v43, (long)6111573557682792464L, (long)var2_2);
                                    try {
                                        if (var44_28 == null) break block84;
                                    }
                                    catch (MatchException v44) {
                                        try {
                                            throw new RuntimeException(v44);
                                        }
                                        catch (MatchException v45) {
                                            try {
                                                throw new RuntimeException(v45);
                                            }
                                            catch (MatchException v46) {
                                                throw new RuntimeException(v46);
                                            }
                                        }
                                    }
                                    {
                                        if (this.R) break block84;
                                    }
                                    v47 = new Object[2];
                                    v47[1] = var16_9;
                                    v47[0] = "Item frame in the way at " + var44_28.blockPosition().toShortString() + ", hitting it to clear";
                                    lC.a(v47);
                                    lC.l.player.connection.send(new ServerboundAttackPacket(var44_28.getId()));
                                    lC.l.player.swing(InteractionHand.MAIN_HAND);
                                    this.R = true;
                                }
                                v48 = new Object[3];
                                v48[2] = var26_14;
                                v48[1] = (dN)this.C.a();
                                // pseudo: v48[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onInteract$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
                                var45_33 = tr_.b(v48);
                                try {
                                    try {
                                        if (var45_33 != -1) break block85;
                                    }
                                    catch (MatchException v49) {
                                        throw new RuntimeException(v49);
                                    }
                                    v50 = new Object[2];
                                    v50[1] = var16_9;
                                    v50[0] = "No pearls in inventory, disabling";
                                    lC.a(v50);
                                    v51 = new Object[3];
                                    v51[2] = new Object[0];
                                    v51[1] = var28_15;
                                    v51[0] = "No pearls found";
                                    ChatUtility.h(v51);
                                    v52 = new Object[1];
                                    v52[0] = var8_5;
                                    this.m(v52);
                                    return;
                                }
                                catch (MatchException v53) {
                                    throw new RuntimeException(v53);
                                }
                            }
                            try {
                                v54 = this;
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
                                if (v54.V != null) break block86;
                            }
                            v57 = new Object[2];
                            v57[1] = var16_9;
                            v57[0] = "Aim isn't ready yet, waiting";
                            lC.a(v57);
                            return;
                        }
                        try {
                            if (!this.R) break block87;
                            v58 = new Object[2];
                            v58[1] = var16_9;
                            v58[0] = "Throwing pearl (yaw " + String.format("%.1f", new Object[]{Float.valueOf(this.V[0])}) + ", pitch " + String.format("%.1f", new Object[]{Float.valueOf(this.V[1])}) + ")";
                            lC.a(v58);
                            lC.l.player.connection.send(new ServerboundMovePlayerPacket.PosRot(((ClientPlayerEntityAccessor)lC.l.player).getLastXClient(), ((ClientPlayerEntityAccessor)lC.l.player).getLastYClient(), ((ClientPlayerEntityAccessor)lC.l.player).getLastZClient(), this.V[0], this.V[1], ((ClientPlayerEntityAccessor)lC.l.player).getLastOnGround(), ((ClientPlayerEntityAccessor)lC.l.player).getLastHorizontalCollision()));
                            break block88;
                        }
                        catch (MatchException v59) {
                            throw new RuntimeException(v59);
                        }
                    }
                    var46_34 = ((ClientPlayerEntityAccessor)lC.l.player).getLastPitchClient();
                    var47_35 = ((ClientPlayerEntityAccessor)lC.l.player).getLastYawClient();
                    try {
                        try {
                            if (var46_34 < this.V[1] - 2.0f) break block89;
                        }
                        catch (MatchException v60) {
                            throw new RuntimeException(v60);
                        }
                    }
                    catch (MatchException v61) {
                        try {
                            throw new RuntimeException(v61);
                        }
                        catch (MatchException v62) {
                            throw new RuntimeException(v62);
                        }
                    }
                    {
                        if (!(Math.abs(var47_35 - this.V[0]) > 5.0f)) break block88;
                    }
                }
                var52_36 = String.format("%.1f", new Object[]{Float.valueOf(this.V[1])});
                var53_37 = String.format("%.1f", new Object[]{Float.valueOf(this.V[0])});
                var54_38 = String.format("%.1f", new Object[]{Float.valueOf(var46_34)});
                var55_39 = String.format("%.1f", new Object[]{Float.valueOf(var47_35)});
                v63 = new Object[2];
                v63[1] = var16_9;
                v63[0] = "Waiting for my aim to line up (now yaw " + var55_39 + " pitch " + var54_38 + ", need yaw " + var53_37 + " pitch " + var52_36 + ")";
                lC.a(v63);
                return;
            }
            try {
                v64 = new Object[5];
                v64[4] = var45_33;
                v64[3] = var18_10;
                v64[2] = (dN)this.C.a();
                v64[1] = 400;
                v64[0] = this;
                v65 = tB.f(v64);
            }
            catch (MatchException v66) {
                throw new RuntimeException(v66);
            }
            try {
                if (!v65) {
                    v67 = new Object[2];
                    v67[1] = var16_9;
                    v67[0] = "Couldn't switch to pearls (slot " + var45_33 + ")";
                    lC.a(v67);
                    return;
                }
            }
            catch (MatchException v68) {
                throw new RuntimeException(v68);
            }
            v69 = new Object[2];
            v69[1] = var41_22;
            v69[0] = var22_12;
            var56_40 = String.format("%.1f", new Object[]{Float.valueOf(this.V[1])});
            var57_41 = String.format("%.1f", new Object[]{Float.valueOf(this.V[0])});
            var58_42 = lC.a(v69);
            var59_43 = var41_22.toShortString();
            v70 = new Object[2];
            v70[1] = var16_9;
            v70[0] = "Throwing pearl at " + var59_43 + " (" + var58_42 + "), aim yaw " + var57_41 + " pitch " + var56_40;
            lC.a(v70);
            Boze.d.subscribe(og_.class);
            v71 = new Object[2];
            v71[1] = var12_7;
            v71[0] = InteractionHand.MAIN_HAND;
            uf_.a(v71);
            lC.l.player.swing(InteractionHand.MAIN_HAND);
            v72 = new Object[2];
            v72[1] = var38_20;
            v72[0] = this;
            tB.i(v72);
            try {
                try {
                    if (this.B.a() == ad_.Repeat) break block90;
                }
                catch (MatchException v73) {
                    throw new RuntimeException(v73);
                }
                v74 = new Object[1];
                v74[0] = var8_5;
                this.m(v74);
                return;
            }
            catch (MatchException v75) {
                try {
                    throw new RuntimeException(v75);
                }
                catch (MatchException v76) {
                    throw new RuntimeException(v76);
                }
            }
        }
        this.R = false;
        this.T.a(new Object[0]);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        CallSite callSite;
        BlockPos blockPos;
        block17: {
            long l = (Long)objectArray[0];
            blockPos = (BlockPos)objectArray[1];
            l = W ^ l;
            callSite = StringDecryptor.a("r", (long)-7479486953476017565L, (long)l);
            boolean bl = this.K.a();
            if (callSite == null) {
                try {
                    if (bl) {
                        return false;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = this.F.a();
            }
            CallSite callSite2 = callSite;
            if (l >= 0L) {
                if (callSite2 == null) {
                    try {
                        if (!bl) break block17;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = uE.a.containsKey(blockPos);
                }
                callSite2 = callSite;
            }
            if (callSite2 != null) return bl;
            if (bl) {
                return false;
            }
        }
        BlockState blockState = lC.l.level.getBlockState(blockPos);
        boolean bl = blockState.blocksMotion();
        if (callSite != null) return bl;
        if (bl) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        boolean bl;
        long l;
        long l10;
        long l11;
        long l12;
        block63: {
            block62: {
                CallSite callSite;
                block61: {
                    block64: {
                        block60: {
                            ae_ ae_2;
                            Enum enum_;
                            l12 = (Long)objectArray[0];
                            long l13 = l12 = W ^ l12;
                            long l14 = l13 ^ 0x275D4FB0CF39L;
                            l11 = l13 ^ 0x678D3366EFDAL;
                            l10 = l13 ^ 0xCC7933CCB5L;
                            long l15 = l13 ^ 0x57AD0C159DD8L;
                            l = l13 ^ 0x3E0030F5728AL;
                            CallSite callSite2 = StringDecryptor.a("r", (long)454294326271159325L, (long)l12);
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l14;
                            boolean bl2 = r1.a(objectArray2);
                            if (callSite2 != null) return bl2;
                            if (!bl2) {
                                return true;
                            }
                            AABB aABB = lC.l.player.getLocalBoundsForPose(lC.l.player.getPose()).move(lC.l.player.position());
                            boolean bl3 = !lC.l.level.noCollision(aABB);
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l15;
                            callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)433873183028692141L, (long)l12);
                            if (!bl3) break block61;
                            try {
                                enum_ = this.J.a();
                                ae_2 = ae_.Off;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (enum_ == ae_2) break block60;
                            if (this.J.a() != ae_.Protocol) break block64;
                        }
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = l11;
                        objectArray4[0] = "Can't phase - already inside a block";
                        StringDecryptor.a("r", (Object)objectArray4, (long)550675003118877911L, (long)l12);
                        return true;
                    }
                    if (this.J.a() == ae_.Crawl) {
                        CallSite callSite3;
                        try {
                            callSite3 = callSite;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (callSite3 != false) break block61;
                        Object[] objectArray5 = new Object[2];
                        objectArray5[1] = l11;
                        objectArray5[0] = "Can't phase - inside a block and not crawling";
                        StringDecryptor.a("r", (Object)objectArray5, (long)550675003118877911L, (long)l12);
                        return true;
                    }
                }
                if (this.J.a() == ae_.Protocol) {
                    CallSite callSite4;
                    try {
                        callSite4 = callSite;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (callSite4 == false) break block62;
                    Object[] objectArray6 = new Object[2];
                    objectArray6[1] = l11;
                    objectArray6[0] = "Can't phase - crawling (Protocol mode)";
                    StringDecryptor.a("r", (Object)objectArray6, (long)550675003118877911L, (long)l12);
                    return true;
                }
            }
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l;
            try {
                if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)381524333118756123L, (long)l12) != ai_.Forward) break block63;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            boolean bl4 = lC.l.options.keyUp.isDown();
            boolean bl5 = !bl4;
            try {
                if (!bl5) return bl5;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray8 = new Object[2];
            objectArray8[1] = l11;
            objectArray8[0] = "Can't phase - not holding forward";
            StringDecryptor.a("r", (Object)objectArray8, (long)550675003118877911L, (long)l12);
            return bl5;
        }
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l;
        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray9, (long)381524333118756123L, (long)l12) != ai_.Omni) return false;
        try {
            Object[] objectArray10 = new Object[1];
            objectArray10[0] = l10;
            bl = s_.m(objectArray10);
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        boolean bl6 = !bl;
        try {
            if (!bl6) return bl6;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = l11;
        objectArray11[0] = "Can't phase - not moving";
        StringDecryptor.a("r", (Object)objectArray11, (long)550675003118877911L, (long)l12);
        return bl6;
    }

    private boolean e(Object[] objectArray) {
        double d;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                l = W ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)-6999185027097250675L, (long)l);
                double d9 = Math.floor(lC.l.player.getEyeY()) - Math.floor(lC.l.player.getY());
                d = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
                if (callSite != null) break block2;
                if (d != false) break block3;
                d = 1.0;
                break block2;
            }
            d = 0.0;
        }
        return (boolean)d;
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private static /* synthetic */ boolean lambda$onInteract$0(ItemStack itemStack) {
        boolean bl;
        long l = W ^ 0x3F9E3628AD6DL;
        try {
            bl = itemStack.getItem() == Items.ENDER_PEARL;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    static {
        W = 83187047400776L;
        Z = new HashMap(13);
        x = new lC();
        y = false;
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

