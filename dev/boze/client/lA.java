/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.S;
import dev.boze.client.StringDecryptor;
import dev.boze.client.T;
import dev.boze.client.U;
import dev.boze.client.dN;
import dev.boze.client.fW;
import dev.boze.client.gF;
import dev.boze.client.mixin.PlayerMoveC2SPacketAccessor;
import dev.boze.client.r1;
import dev.boze.client.rP;
import dev.boze.client.tB;
import dev.boze.client.tr_;
import dev.boze.client.v__;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.MaceItem;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lA
extends Module {
    public static final lA x;
    private final IntOption y;
    private final IntOption z;
    private final BooleanOption A;
    private final BooleanOption B;
    private final ModeOption C;
    private final ModeOption D;
    private final ModeOption E;
    private final rP F;
    private final DoubleOption G;
    private final IntOption H;
    private final ModeOption I;
    private final DoubleOption J;
    private final DoubleOption K;
    private final rP L;
    private final DoubleOption M;
    private final DoubleOption N;
    private final IntOption O;
    private final DoubleOption P;
    private final DoubleOption Q;
    private final DoubleOption R;
    private final DoubleOption S;
    private final DoubleOption T;
    private final DoubleOption U;
    private final DoubleOption V;
    private final DoubleOption W;
    private final DoubleOption X;
    private final DoubleOption Y;
    private boolean Z;
    private boolean aa;
    private boolean ab;
    private double ac;
    private static final long bb;
    private static final Map fb;

    private lA() {
        long l;
        long l10 = l = bb ^ 0x56AD688928EDL;
        long l11 = l10 ^ 0x34732D9A9DD7L;
        long l12 = l10 ^ 0x7707C91918BBL;
        long l13 = l10 ^ 0x440D74792757L;
        long l14 = l10 ^ 0x6C202A008F8L;
        long l15 = l10 ^ 0x2DF0DA5E09F5L;
        int n = (int)(l15 >>> 32);
        int n10 = (int)(l15 << 32 >>> 48);
        int n11 = (int)(l15 << 48 >>> 48);
        super("MaceDTap", "Spoof fall distance to boost mace damage on attacks", ModuleCategory.Combat, l14);
        this.y = new IntOption("HitAmount", 1, 0, 10, 1, "How many extra hits to send per attack\nHigh values are not recommended\n");
        this.z = new IntOption("NoGroundPackets", 4, 1, 10, 1, "How many not-on-ground packets to send before each position spoof");
        this.A = new BooleanOption("PaperClip", false, "Use PaperClip-style padding for position packets\nEnable on Paper servers that limit movement to 10 blocks per tick\n");
        this.B = new BooleanOption("DisableWhenBlocked", true, "Don't send extra attacks if target is blocking or invulnerable");
        this.C = new ModeOption("Swap", dN.Silent, "Swap mode\n - Normal: Regular hotbar swap\n - Silent: Silent swap via packet\n - Alt: Alt swap via inventory click\n");
        this.D = new ModeOption("AntiPop", dev.boze.client.S.Off, "Prevent totem pop after dtap by spoofing ground\n - Off: No protection\n - Await: Spoof ground until you jump manually\n - Auto: Automatically jump after dtap then stop\nAntiHunger -> Ground can be used as an alternative\n");
        this.E = new ModeOption("HeightMode", dev.boze.client.T.Auto, "How hit heights are determined\n - Auto: First hit + auto strictly-increasing follow-ups (recommended)\n - Manual: Configure each hit height by hand\nEach hit must deal strictly more damage than the previous one to\nbeat the target's 500ms damage tick. Only the damage difference (delta)\nof a follow-up hit is applied, which is what kills through a totem pop.\n");
        this.F = new rP("AutoHits", "Automatic strictly-increasing hits", () -> {
            boolean bl;
            long l = bb ^ 0x752981C5D827L;
            try {
                bl = this.E.a() == dev.boze.client.T.Auto;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.G = new DoubleOption("BaseHeight", 23.0, 1.0, 1000.0, 1.0, "Fall height for the first hit (pops the totem)\nHeights above 22 only work on Paper/Spigot\n", l13, this.F);
        this.H = new IntOption(n, (short)n10, "Hits", 2, (char)n11, 1, 12, 1, "How many strictly-increasing hits to send in the burst", this.F);
        this.I = new ModeOption("StepMode", dev.boze.client.U.Blocks, "Unit for the increase applied to each follow-up hit\n - Blocks: Add a fixed fall height per hit\n - Damage: Add a fixed amount of smash damage per hit (curve-aware)\nAbove 8 blocks of fall, +1 block equals +1 smash damage, so the two\nmodes match there. Damage mode also stays correct for low base heights.\n", l11, (Option)this.F);
        this.J = new DoubleOption("HeightStep", 17.0, 1.0, 500.0, 1.0, "Fall height (blocks) added per follow-up hit", () -> {
            boolean bl;
            Enum enum_;
            long l = bb ^ 0x43140089407CL;
            int[] nArray = v__.b();
            try {
                enum_ = this.E.a();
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
                bl = enum_ == dev.boze.client.U.Blocks;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.F, l12);
        this.K = new DoubleOption("DamageStep", 17.0, 1.0, 500.0, 1.0, "Smash damage added per follow-up hit (the lethal delta after a totem pop)", () -> {
            boolean bl;
            Enum enum_;
            long l = bb ^ 0x7E82CA454365L;
            int[] nArray = v__.b();
            try {
                enum_ = this.E.a();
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
                bl = enum_ == dev.boze.client.U.Damage;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.F, l12);
        this.L = new rP("ManualHits", "Configure hit heights by hand", () -> {
            boolean bl;
            long l = bb ^ 0x41378050FB00L;
            try {
                bl = this.E.a() == dev.boze.client.T.Manual;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.M = new DoubleOption("Hit1", 23.0, 1.0, 1000.0, 1.0, "Height of hit 1", l13, this.L);
        this.N = new DoubleOption("Hit2", 40.0, 1.0, 1000.0, 1.0, "Height of hit 2", l13, this.L);
        this.O = new IntOption(n, (short)n10, "ExtraHits", 0, (char)n11, 0, 10, 1, "Number of extra configurable hit heights", this.L);
        this.P = new DoubleOption("Hit3", 75.0, 1.0, 1000.0, 1.0, "Height of hit 3", () -> {
            boolean bl;
            long l = bb ^ 0x5EE78F5428CDL;
            int[] nArray = v__.b();
            try {
                bl = this.O.a(new Object[0]).intValue();
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            return bl;
        }, this.L, l12);
        this.Q = new DoubleOption("Hit4", 90.0, 1.0, 1000.0, 1.0, "Height of hit 4", () -> {
            boolean bl;
            long l = bb ^ 0x12429019AB0DL;
            int[] nArray = v__.b();
            try {
                bl = this.O.a(new Object[0]).intValue();
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            return bl;
        }, this.L, l12);
        this.R = new DoubleOption("Hit5", 105.0, 1.0, 1000.0, 1.0, "Height of hit 5", () -> {
            boolean bl;
            long l = bb ^ 0x1629C68CBE59L;
            int[] nArray = v__.b();
            try {
                bl = this.O.a(new Object[0]).intValue();
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            return bl;
        }, this.L, l12);
        this.S = new DoubleOption("Hit6", 120.0, 1.0, 1000.0, 1.0, "Height of hit 6", () -> {
            boolean bl;
            long l = bb ^ 0x5CA57FED7918L;
            int[] nArray = v__.b();
            try {
                bl = this.O.a(new Object[0]).intValue();
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            return bl;
        }, this.L, l12);
        this.T = new DoubleOption("Hit7", 135.0, 1.0, 1000.0, 1.0, "Height of hit 7", () -> {
            boolean bl;
            long l = bb ^ 0x269F622094A7L;
            int[] nArray = v__.b();
            try {
                bl = this.O.a(new Object[0]).intValue();
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            return bl;
        }, this.L, l12);
        this.U = new DoubleOption("Hit8", 150.0, 1.0, 1000.0, 1.0, "Height of hit 8", () -> {
            boolean bl;
            long l = bb ^ 0xFBBA49FFAF6L;
            int[] nArray = v__.b();
            try {
                bl = this.O.a(new Object[0]).intValue();
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            return bl;
        }, this.L, l12);
        this.V = new DoubleOption("Hit9", 165.0, 1.0, 1000.0, 1.0, "Height of hit 9", () -> {
            boolean bl;
            long l = bb ^ 0x14642597BE0FL;
            int[] nArray = v__.b();
            try {
                bl = this.O.a(new Object[0]).intValue();
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            return bl;
        }, this.L, l12);
        this.W = new DoubleOption("Hit10", 180.0, 1.0, 1000.0, 1.0, "Height of hit 10", () -> {
            boolean bl;
            long l = bb ^ 0x5FAE5D920D71L;
            int[] nArray = v__.b();
            try {
                bl = this.O.a(new Object[0]).intValue();
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            return bl;
        }, this.L, l12);
        this.X = new DoubleOption("Hit11", 195.0, 1.0, 1000.0, 1.0, "Height of hit 11", () -> {
            boolean bl;
            long l = bb ^ 0xC0660196A9BL;
            int[] nArray = v__.b();
            try {
                bl = this.O.a(new Object[0]).intValue();
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            return bl;
        }, this.L, l12);
        this.Y = new DoubleOption("Hit12", 210.0, 1.0, 1000.0, 1.0, "Height of hit 12", () -> {
            boolean bl;
            long l = bb ^ 0xB30E573C766L;
            int[] nArray = v__.b();
            try {
                bl = this.O.a(new Object[0]).intValue();
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            return bl;
        }, this.L, l12);
        this.Z = false;
        this.aa = false;
        this.ab = false;
        this.ac = Double.NaN;
    }

    @Override
    public void l() {
        this.aa = false;
        this.ab = false;
        this.ac = Double.NaN;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fW var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object[] v2 = new Object[0];
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object[] v29 = new Object[0];
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object[] v33 = new Object[0];
        Object[] v34 = new Object[0];
        Object[] v35 = new Object[0];
        Object v36 = null;
        Object[] v37 = new Object[0];
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        Object var16_9 = null;
        Object var17_12 = null;
        Object var18_10 = null;
        Object var18_11 = null;
        Object var19_13 = null;
        Object var19_14 = null;
        Object var20_15 = null;
        Object var21_16 = null;
        Object var22_17 = null;
        Object var23_18 = null;
        double var24_19 = 0.0;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block80: {
            block79: {
                block76: {
                    v0 = var2_2 = lA.bb ^ 50172498509327L;
                    var4_3 = v0 ^ 91546504076236L;
                    var6_4 = v0 ^ 94852371928014L;
                    var8_5 = v0 ^ 50997967508113L;
                    var10_6 = v0 ^ 22144562258438L;
                    var12_7 = v0 ^ 36234080987776L;
                    var14_8 = v0 ^ 18076529636584L;
                    var16_9 = v__.b();
                    try {
                        if (this.Z) {
                            return;
                        }
                    }
                    catch (MatchException v1) {
                        throw new RuntimeException(v1);
                    }
                    v2 = new Object[1];
                    v2[0] = var6_4;
                    try {
                        if (!r1.a(v2)) {
                            return;
                        }
                    }
                    catch (MatchException v3) {
                        throw new RuntimeException(v3);
                    }
                    if (this.aa) {
                        block78: {
                            block77: {
                                var18_10 = var1_1.c;
                                try {
                                    if (!(var18_10 instanceof ServerboundMovePlayerPacket)) break block76;
                                }
                                catch (MatchException v4) {
                                    throw new RuntimeException(v4);
                                }
                                var17_12 = (ServerboundMovePlayerPacket)var18_10;
                                try {
                                    v5 = var17_12.isOnGround();
                                }
                                catch (MatchException v6) {
                                    try {
                                        throw new RuntimeException(v6);
                                    }
                                    catch (MatchException v7) {
                                        throw new RuntimeException(v7);
                                    }
                                }
                                {
                                    if (!v5) break block77;
                                }
                                ((PlayerMoveC2SPacketAccessor)var17_12).setOnGround(false);
                            }
                            try {
                                if (!var17_12.hasPosition()) break block76;
                            }
                            catch (MatchException v8) {
                                throw new RuntimeException(v8);
                            }
                            var18_11 = var17_12.getY(0.0);
                            try {
                                v9 = this;
                            }
                            catch (MatchException v10) {
                                try {
                                    throw new RuntimeException(v10);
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
                            }
                            {
                                if (!v9.ab) break block78;
                                // pseudo: if (Double.isNaN((double)this.ac) || !(var18_11 > this.ac)) goto lbl99
                            }
lbl_1000:
                            // 1 sources

                            {
                                this.aa = false;
                                this.ab = false;
                            }
                        }
                        this.ac = var18_11;
                    }
                }
                var18_10 = var1_1.c;
                try {
                    v15 = var18_10 instanceof ServerboundAttackPacket;
                }
                catch (MatchException v16) {
                    throw new RuntimeException(v16);
                }
                if (v15 == false) return;
                var17_12 = (ServerboundAttackPacket)var18_10;
                try {
                    v17 = lA.l.level;
                }
                catch (MatchException v18) {
                    try {
                        throw new RuntimeException(v18);
                    }
                    catch (MatchException v19) {
                        throw new RuntimeException(v19);
                    }
                }
                {
                    if (v17 == null) return;
                }
                var19_13 = lA.l.level.getEntity(var17_12.entityId());
                try {
                    v20 = var19_13;
                }
                catch (MatchException v21) {
                    try {
                        throw new RuntimeException(v21);
                    }
                    catch (MatchException v22) {
                        throw new RuntimeException(v22);
                    }
                }
                {
                    if (v20 instanceof LivingEntity == false) return;
                }
                var18_10 = (LivingEntity)var19_13;
                try {
                    if (lA.l.player.isFallFlying()) {
                        return;
                    }
                }
                catch (MatchException v23) {
                    throw new RuntimeException(v23);
                }
                try {
                    try {
                        if (!this.B.a().booleanValue()) break block79;
                    }
                    catch (MatchException v24) {
                        throw new RuntimeException(v24);
                    }
                }
                catch (MatchException v25) {
                    try {
                        throw new RuntimeException(v25);
                    }
                    catch (MatchException v26) {
                        try {
                            throw new RuntimeException(v26);
                        }
                        catch (MatchException v27) {
                            throw new RuntimeException(v27);
                        }
                    }
                }
                {
                    if (var18_10.isBlocking() != false) return;
                }
                try {
                    if (var18_10.isInvulnerable()) {
                        return;
                    }
                }
                catch (MatchException v28) {
                    throw new RuntimeException(v28);
                }
            }
            v29 = new Object[1];
            v29[0] = var12_7;
            var19_14 = this.a(v29);
            try {
                v30 = var19_14;
            }
            catch (MatchException v31) {
                try {
                    throw new RuntimeException(v31);
                }
                catch (MatchException v32) {
                    throw new RuntimeException(v32);
                }
            }
            {
                if (v30 != -1) break block80;
                return;
            }
        }
        this.Z = true;
        v33 = new Object[5];
        v33[4] = var19_14;
        v33[3] = var10_6;
        v33[2] = (dN)this.C.a();
        v33[1] = 50;
        v33[0] = this;
        var20_15 = tB.f(v33);
        v34 = new Object[1];
        v34[0] = var4_3;
        var21_16 = this.c(v34);
        for (var22_17 = 0; var22_17 < this.y.a(new Object[0]); ++var22_17) {
            var23_18 = var21_16.iterator();
            while (var23_18.hasNext()) {
                var24_19 = (Double)var23_18.next();
                try {
                    v35 = new Object[3];
                    v35[2] = var24_19;
                    v35[1] = var18_10;
                    v35[0] = var8_5;
                    this.a(v35);
                }
                catch (MatchException v36) {
                    throw new RuntimeException(v36);
                }
            }
        }
        try {
            if (var20_15) {
                v37 = new Object[2];
                v37[1] = var14_8;
                v37[0] = this;
                tB.i(v37);
            }
        }
        catch (MatchException v38) {
            throw new RuntimeException(v38);
        }
        this.Z = false;
        try {
            v39 = this;
        }
        catch (MatchException v40) {
            try {
                throw new RuntimeException(v40);
            }
            catch (MatchException v41) {
                throw new RuntimeException(v41);
            }
        }
        {
            if (v39.D.a() == dev.boze.client.S.Off) return;
        }
        this.aa = true;
        this.ab = false;
        this.ac = lA.l.player.getY();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gF var1_1) {
        Object v0 = null;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_4 = null;
        var2_2 = lA.bb ^ 23968652784826L;
        var4_3 = var2_2 ^ 121124974549371L;
        var6_4 = v__.b();
        try {
            if (!this.aa) {
                return;
            }
        }
        catch (MatchException v0) {
            throw new RuntimeException(v0);
        }
        v1 = new Object[1];
        v1[0] = var4_3;
        try {
            if (!r1.a(v1)) {
                return;
            }
        }
        catch (MatchException v2) {
            throw new RuntimeException(v2);
        }
        if (!lA.l.player.onGround()) {
            return;
        }
        try {
            v3 = this.D.a();
            v4 = dev.boze.client.S.Await;
        }
        catch (MatchException v5) {
            try {
                throw new RuntimeException(v5);
            }
            catch (MatchException v6) {
                try {
                    throw new RuntimeException(v6);
                }
                catch (MatchException v7) {
                    try {
                        throw new RuntimeException(v7);
                    }
                    catch (MatchException v8) {
                        try {
                            throw new RuntimeException(v8);
                        }
                        catch (MatchException v9) {
                            throw new RuntimeException(v9);
                        }
                    }
                }
            }
        }
        {
            if (v3 != v4) { /* pseudo: GOTO lbl_1000 */ }
            if (var1_1.f == false) return;
        }
        this.ab = true;
        return;
lbl_1000:
        // 1 sources

        {
            v10 = this.D.a();
        }
        try {
            if (v10 != dev.boze.client.S.Auto) return;
            var1_1.f = true;
            v11 = this;
        }
        catch (MatchException v12) {
            throw new RuntimeException(v12);
        }
        v11.ab = true;
    }

    private void a(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            LivingEntity livingEntity = (LivingEntity)objectArray[1];
            double d = (Double)objectArray[2];
            long l10 = (l = bb ^ l) ^ 0x1C3468155E0DL;
            int n = 0;
            CallSite callSite = StringDecryptor.a("r", (long)-6200750145547566174L, (long)l);
            block2: while (n < this.z.a(new Object[0])) {
                lA.l.player.connection.send(new ServerboundMovePlayerPacket.StatusOnly(false, lA.l.player.horizontalCollision));
                ++n;
                do {
                    CallSite callSite2 = callSite;
                    if (l >= 0L) {
                        if (callSite2 != null) break block6;
                        callSite2 = callSite;
                    }
                    if (callSite2 == null) continue block2;
                } while (l < 0L);
                break;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l10;
            objectArray2[0] = d;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-6244274055152882451L, (long)l);
            lA.l.player.connection.send(new ServerboundAttackPacket(livingEntity.getId()));
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] objectArray) {
        block15: {
            int n;
            int n10;
            boolean bl;
            double d;
            double d9;
            CallSite callSite;
            double d10;
            long l;
            double d11;
            block16: {
                CallSite callSite2;
                block13: {
                    block14: {
                        d11 = (Double)objectArray[0];
                        l = (Long)objectArray[1];
                        l = bb ^ l;
                        d10 = lA.l.player.getX();
                        callSite = StringDecryptor.a("r", (long)1596166545470930038L, (long)l);
                        d9 = lA.l.player.getY();
                        d = lA.l.player.getZ();
                        bl = this.A.a();
                        if (callSite != null) break block16;
                        if (bl) {
                            n10 = Math.max(0, (int)Math.ceil(d11 / 10.0) - 1);
                            for (n = 0; n < n10; ++n) {
                                lA.l.player.connection.send(new ServerboundMovePlayerPacket.StatusOnly(true, lA.l.player.horizontalCollision));
                                callSite2 = callSite;
                                if (l <= 0L) break block13;
                                if (callSite2 == null) {
                                    continue;
                                }
                                break block14;
                            }
                        }
                        lA.l.player.connection.send(new ServerboundMovePlayerPacket.Pos(d10, d9 + d11, d, false, lA.l.player.horizontalCollision));
                    }
                    callSite2 = callSite;
                }
                if (callSite2 != null) break block15;
                bl = this.A.a();
            }
            if (bl) {
                n10 = Math.max(0, (int)Math.ceil(d11 / 10.0) - 1);
                n = 0;
                block5: while (n < n10) {
                    lA.l.player.connection.send(new ServerboundMovePlayerPacket.StatusOnly(true, lA.l.player.horizontalCollision));
                    ++n;
                    do {
                        CallSite callSite3 = callSite;
                        if (l >= 0L) {
                            if (callSite3 != null) break block15;
                            callSite3 = callSite;
                        }
                        if (callSite3 == null) continue block5;
                    } while (l < 0L);
                }
            }
            lA.l.player.connection.send(new ServerboundMovePlayerPacket.Pos(d10, d9, d, false, lA.l.player.horizontalCollision));
        }
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List c(Object[] objectArray) {
        long l;
        block9: {
            l = (Long)objectArray[0];
            long l10 = (l = bb ^ l) ^ 0x3B1A1B2F7024L;
            CallSite callSite = StringDecryptor.a("r", (long)6967068328511163135L, (long)l);
            lA lA2 = this;
            if (callSite == null) {
                try {
                    if (lA2.E.a() != dev.boze.client.T.Auto) break block9;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                lA2 = this;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            return StringDecryptor.a("\u00fd", (Object)lA2, (Object)objectArray2, (long)6920836756120613251L, (long)l);
        }
        ArrayList<Double> arrayList = new ArrayList<Double>();
        arrayList.add(this.M.a(new Object[0]));
        arrayList.add(this.N.a(new Object[0]));
        int n = Math.min(this.O.a(new Object[0]), 0);
        DoubleOption[] doubleOptionArray = new DoubleOption[]{};
        doubleOptionArray[0] = this.P;
        doubleOptionArray[1] = this.Q;
        doubleOptionArray[2] = this.R;
        doubleOptionArray[3] = this.S;
        doubleOptionArray[4] = this.T;
        doubleOptionArray[5] = this.U;
        doubleOptionArray[0] = this.V;
        doubleOptionArray[0] = this.W;
        doubleOptionArray[0] = this.X;
        doubleOptionArray[0] = this.Y;
        DoubleOption[] doubleOptionArray2 = doubleOptionArray;
        int n10 = 0;
        while (n10 < n) {
            if (l <= 0L) continue;
            arrayList.add(doubleOptionArray2[n10].a(new Object[0]));
            ++n10;
        }
        return arrayList;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List d(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object[] v2 = new Object[0];
        Object[] v3 = new Object[0];
        Object v4 = null;
        Object v5 = null;
        Object var10_7 = null;
        Object var12_8 = null;
        Object var13_10 = null;
        Object var13_9 = null;
        Object var15_11 = null;
        Object var15_12 = null;
        Object var17_13 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_6 = null;
        Object var9_5 = null;
        block13: {
            var2_2 = (Long)var1_1[0];
            v0 = var2_2 = lA.bb ^ var2_2;
            var4_3 = v0 ^ 38280236282925L;
            var6_4 = v0 ^ 96943627631881L;
            var9_5 = new ArrayList<Double>();
            var8_6 = StringDecryptor.a("r", (long)-1057533332847994110L, (long)var2_2);
            var10_7 = this.G.a(new Object[0]);
            var12_8 = Math.max(1, this.H.a(new Object[0]));
            v1 = this;
            if (var8_6 != null) { /* pseudo: GOTO lbl41 */ }
            if (v1.I.a() == dev.boze.client.U.Damage) {
                v2 = new Object[2];
                v2[1] = var4_3;
                v2[0] = var10_7;
                var13_9 = StringDecryptor.a("r", (Object)v2, (long)-1048567788591163095L, (long)var2_2);
                var15_11 = this.K.a(new Object[0]);
                var17_13 = 0;
                block4: while (var17_13 < var12_8) {
                    v3 = new Object[2];
                    v3[1] = var6_4;
                    v3[0] = (double)(var13_9 + (double)var17_13 * var15_11);
                    var9_5.add((double)StringDecryptor.a("r", (Object)v3, (long)-1080452233971803394L, (long)var2_2));
                    ++var17_13;
                    do {
                        v4 = var8_6;
                        if (var2_2 > 0L) {
                            if (v4 != null) break block13;
                            v4 = var8_6;
                        }
                        if (v4 == null) continue block4;
                    } while (var2_2 <= 0L);
                    break;
                }
            } else {
                v1 = this;
lbl41:
                // 2 sources

                var13_10 = v1.J.a(new Object[0]);
                var15_12 = 0;
                block6: while (var15_12 < var12_8) {
                    do {
                        if (var2_2 > 0L) {
                            v5 = var9_5;
                            if (var8_6 != null) return v5;
                            v5.add(var10_7 + (double)var15_12 * var13_10);
                            ++var15_12;
                        }
                        if (var8_6 == null) continue block6;
                    } while (var2_2 < 0L);
                }
            }
        }
        v5 = var9_5;
        return v5;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    static {
        bb = 43603457139161L;
        fb = new HashMap(13);
        x = new lA();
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

