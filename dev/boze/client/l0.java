/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.FloatOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.a__;
import dev.boze.client.dJ;
import dev.boze.client.e__;
import dev.boze.client.f0;
import dev.boze.client.f1;
import dev.boze.client.f4;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.fY;
import dev.boze.client.g5;
import dev.boze.client.gE;
import dev.boze.client.gH;
import dev.boze.client.lc_;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.nL;
import dev.boze.client.r1;
import dev.boze.client.rE;
import dev.boze.client.rI;
import dev.boze.client.rv_;
import dev.boze.client.sL;
import dev.boze.client.s_;
import dev.boze.client.tg_;
import dev.boze.client.tl_;
import dev.boze.client.uX;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class l0
extends Module {
    public static final l0 x;
    private final FloatOption y;
    private final BooleanOption z;
    private final BooleanOption A;
    private final BooleanOption B;
    private final BooleanOption C;
    private final BooleanOption D;
    private final ModeOption E;
    private final rE F;
    private final BooleanOption G;
    private final FloatOption H;
    private final rE I;
    private final rv_ J;
    private final BooleanOption K;
    private final BooleanOption L;
    private final ModeOption M;
    private final rE N;
    private final BooleanOption O;
    private final FloatOption P;
    private final rE Q;
    private final rv_ R;
    private rI S;
    private final BooleanOption T;
    private final DoubleOption U;
    private final BooleanOption V;
    private final DoubleOption W;
    private final DoubleOption X;
    private final BooleanOption Y;
    private final BooleanOption Z;
    private final uX aa;
    private float ab;
    private final g5 ac;
    private final g5 ad;
    private final tg_ ae;
    private boolean af;
    private Timer ag;
    private long ah;
    private long ai;
    private Timer aj;
    private long ak;
    private Timer al;
    private long am;
    private Timer an;
    private Timer ao;
    private long ap;
    private final ConcurrentHashMap aq;
    private boolean ar;
    private static final long bb;
    private static final Map fb;

    public l0() {
        long l;
        long l10 = l = bb ^ 0x74FEB6126A3EL;
        long l11 = l10 ^ 0x1B1141E89420L;
        int n = (int)(l11 >>> 32);
        long l12 = l11 << 32 >>> 32;
        long l13 = l10 ^ 0x282F739BAD0EL;
        long l14 = l10 ^ 0x14F1D0B1CF1EL;
        long l15 = l10 ^ 0xFEF8A213F0EL;
        long l16 = l10 ^ 0x567AC16CB671L;
        long l17 = l10 ^ 0x7F1B87287131L;
        long l18 = l10 ^ 0x3D5EA51BAA21L;
        super("CrystalTrigger", "Automatically left-and-right clicks for crystal pvp", ModuleCategory.Legit, l18);
        this.y = new FloatOption("Jitter", 0.0f, 0.0f, 2.0f, 0.01f, "Mouse jitter amount");
        this.z = new BooleanOption("AutoSwap", true, "Automatically swap");
        this.A = new BooleanOption("CrystalOnly", false, "Only break/place when holding a crystal", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x1D977809ED36L;
                    int n = nL.m();
                    try {
                        bl = this.z.a();
                        if (n == 0) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.B = new BooleanOption("Break", true, "Break crystals (left click on crystals)");
        this.C = new BooleanOption("OnlyOwn", false, l17, "Only break crystals that you placed", (Option)this.B);
        this.D = new BooleanOption("OnlyWhenHolding", false, l17, "Only break when holding right click", (Option)this.B);
        this.E = new ModeOption("BreakClicking", e__.Normal, "Break (left) click mode", l15, (Option)this.B);
        BooleanOption booleanOption = this.B;
        String string = "Left clicks per second";
        int n10 = 1;
        int n11 = 20;
        int n12 = 1;
        int[] nArray = new int[]{6, 10};
        String string2 = "CPS";
        this.F = new rE(n, string2, l12, nArray, n12, n11, n10, string, (Option)booleanOption);
        this.G = new BooleanOption("Limit", false, l17, "Limit clicks, strictly\nMakes high CPS harder to detect\n", (Option)this.B);
        this.H = new FloatOption("CooldownOffset", 0.0f, -2.5f, 2.5f, 0.05f, "The offset for vanilla clicking", () -> {
            boolean bl;
            long l = bb ^ 0x7C23FA7170AFL;
            try {
                bl = this.E.a() == e__.Vanilla;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, l16, this.B);
        booleanOption = this.B;
        string = "Delay after swapping to break";
        n10 = 1;
        n11 = 20;
        n12 = 0;
        nArray = new int[]{4, 6};
        string2 = "SwapDelay";
        this.I = new rE(n, string2, l12, nArray, n12, n11, n10, string, (Option)booleanOption);
        this.J = new rv_("ReactionTime", new double[]{1.0, 3.0}, 0.0, l13, 10.0, 0.01, "Reaction time in ticks for break target changes", this.B);
        this.K = new BooleanOption("Place", true, "Place crystals (right click on obsidian)");
        this.L = new BooleanOption("OnlyWhenHolding", false, l17, "Only place when holding right click", (Option)this.K);
        this.M = new ModeOption("PlaceClicking", e__.Normal, "Place (right) click mode", l15, (Option)this.K);
        booleanOption = this.K;
        string = "Right clicks per second";
        n10 = 1;
        n11 = 20;
        n12 = 1;
        nArray = new int[]{4, 8};
        string2 = "CPS";
        this.N = new rE(n, string2, l12, nArray, n12, n11, n10, string, (Option)booleanOption);
        this.O = new BooleanOption("Limit", false, l17, "Limit clicks, strictly\nMakes high CPS harder to detect\n", (Option)this.K);
        this.P = new FloatOption("CooldownOffset", 0.0f, -2.5f, 2.5f, 0.05f, "The offset for vanilla clicking", () -> {
            boolean bl;
            long l = bb ^ 0xC294D6241BBL;
            try {
                bl = this.M.a() == e__.Vanilla;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, l16, this.K);
        booleanOption = this.K;
        string = "Delay after swapping to place";
        n10 = 1;
        n11 = 20;
        n12 = 0;
        nArray = new int[]{2, 5};
        string2 = "SwapDelay";
        this.Q = new rE(n, string2, l12, nArray, n12, n11, n10, string, (Option)booleanOption);
        this.R = new rv_("ReactionTime", new double[]{1.0, 3.0}, 0.0, l13, 10.0, 0.01, "Reaction time in ticks for place target changes", this.K);
        this.S = new rI("Obsidian", tl_.a(new Object[0]), "Place obsidian");
        this.T = new BooleanOption("AntiSuicide", true, "Don't break/place crystals if you'll die");
        this.U = new DoubleOption("MaxSelfDmg", 20.0, 0.0, 36.0, 0.01, "Max self damage to break/place");
        this.V = new BooleanOption("Targeting", false, "Do targeting");
        this.W = new DoubleOption("BreakMinDmg", 2.0, 0.0, 20.0, 0.01, "Min damage to break crystals", this.V::a);
        this.X = new DoubleOption("PlaceMinDmg", 4.0, 0.0, 20.0, 0.01, "Min damage to place crystals", this.V::a);
        this.Y = new BooleanOption("DisableOnDeath", true, "Disable when you die");
        this.Z = new BooleanOption("DisableOnTP", true, "Disable when you get teleported");
        this.aa = new uX();
        this.ab = 0.0f;
        this.ac = new g5(this.E, this.F, this.G, this.H, l14);
        this.ad = new g5(this.M, this.N, this.O, this.P, l14);
        this.ae = new tg_();
        this.af = false;
        this.ag = new Timer();
        this.ah = 0L;
        this.ai = 0L;
        this.aj = new Timer();
        this.ak = 0L;
        this.al = new Timer();
        this.am = 0L;
        this.an = new Timer();
        this.ao = new Timer();
        this.ap = 0L;
        this.aq = new ConcurrentHashMap();
        this.ar = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fW fW2) {
        Object object;
        Packet packet;
        int n;
        block10: {
            long l = bb ^ 0x4D164DF71CAL;
            n = nL.m();
            if (this.C.a() == false) return;
            Packet packet2 = fW2.c;
            try {
                packet = packet2;
                if (n == 0) break block10;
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
                if (!(packet instanceof ServerboundUseItemOnPacket)) return;
            }
            packet = packet2;
        }
        ServerboundUseItemOnPacket serverboundUseItemOnPacket = (ServerboundUseItemOnPacket)packet;
        try {
            object = l0.l.player.getItemInHand(serverboundUseItemOnPacket.getHand()).getItem();
            if (n == 0) return;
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
            if (object != Items.END_CRYSTAL) return;
        }
        object = this.aq.put(serverboundUseItemOnPacket.getHitResult().getBlockPos(), System.currentTimeMillis());
    }

    @EventHandler
    public void a(RotationEvent rotationEvent) {
        block5: {
            boolean bl;
            block6: {
                long l = bb ^ 0x14BE12249E48L;
                int n = nL.m();
                try {
                    if (rotationEvent.a(new Object[0]) == RotationMode.Grim) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    bl = this.C.a();
                    if (n == 0) break block5;
                    if (bl) break block6;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                return;
            }
            bl = this.aq.entrySet().removeIf(entry -> {
                long l;
                block2: {
                    block3: {
                        long l10 = bb ^ 0x8CC2CD56BCBL;
                        int n = nL.l();
                        try {
                            long l11 = System.currentTimeMillis() - (Long)entry.getValue() - 10000L;
                            l = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                            if (n != 0) break block2;
                            if (l <= 0) break block3;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        l = 1;
                        break block2;
                    }
                    l = 0;
                }
                return (boolean)l;
            });
        }
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.ab = 0.0f;
        this.ar = true;
        this.af = false;
        this.ah = (long)this.I.g(new Object[0]) * 0L;
        this.ai = (long)this.Q.g(new Object[0]) * 0L;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(f0 f02) {
        block14: {
            l0 l02;
            int n;
            block13: {
                long l = bb ^ 0x405DC5E1978L;
                int n10 = nL.l();
                try {
                    if (f02.g != dJ.Press) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    n = this.S.a(new Object[0]).c(new Object[0]);
                    if (n10 != 0) break block13;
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
                    if (n == 0) break block14;
                    n = this.S.a(new Object[0]).a(new Object[0]);
                }
            }
            try {
                if (n != f02.d) break block14;
                this.af = true;
                l02 = this;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            l02.ao.a(new Object[0]);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(f1 f12) {
        block14: {
            l0 l02;
            int n;
            block13: {
                long l = bb ^ 0x3DBFE5CCE2E8L;
                int n10 = nL.m();
                try {
                    if (f12.f != dJ.Press) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    n = this.S.a(new Object[0]).c(new Object[0]);
                    if (n10 == 0) break block13;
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
                    if (n != 0) break block14;
                    n = this.S.a(new Object[0]).a(new Object[0]);
                }
            }
            try {
                if (n != f12.d) break block14;
                this.af = true;
                l02 = this;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            l02.ao.a(new Object[0]);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=51)
    public void a(f4 f42) {
        block13: {
            float f;
            int n;
            block12: {
                long l = bb ^ 0x243A2FB7150CL;
                n = nL.l();
                try {
                    float f5 = this.ab - 0.0f;
                    f = f5 == 0.0f ? 0 : (f5 > 0.0f ? 1 : -1);
                    if (n != 0) break block12;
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
                    if (f <= 0) break block13;
                }
                f = (float)f42.a(new Object[0]);
            }
            if (f == false) {
                double d;
                double d9;
                block16: {
                    double d10;
                    double d11;
                    double d12;
                    block14: {
                        block15: {
                            d9 = (double)(this.ab * this.y.a(new Object[0]).floatValue()) * Math.random();
                            d = (double)(this.ab * this.y.a(new Object[0]).floatValue()) * Math.random();
                            try {
                                double d13 = Math.random() - 0.5;
                                d12 = d13 == 0.0 ? 0 : (d13 > 0.0 ? 1 : -1);
                                if (n != 0) break block14;
                                if (d12 <= 0) break block15;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            d9 *= -1.0;
                        }
                        try {
                            double d14 = Math.random() - 0.5;
                            d12 = d14 == 0.0 ? 0 : (d14 > 0.0 ? 1 : -1);
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                    }
                    try {
                        if (d12 <= 0) break block16;
                        d11 = d;
                        d10 = -1.0;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    d = d11 * d10;
                }
                f42.d += d9;
                f42.e += d;
                f42.b(new Object[]{true});
                this.ab = 0.0f;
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
    @EventHandler
    public void a(gE var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object[] v12 = new Object[0];
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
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
        Object var7_5 = null;
        Object var8_7 = null;
        Object var8_8 = null;
        Object var9_6 = null;
        block40: {
            block39: {
                var2_2 = l0.bb ^ 28593975959700L;
                var4_3 = var2_2 ^ 20769730059471L;
                var6_4 = nL.l();
                try {
                    if (!this.z.a().booleanValue()) {
                        return;
                    }
                }
                catch (MatchException v0) {
                    throw new RuntimeException(v0);
                }
                var7_5 = null;
                try {
                    if (!this.af) break block39;
                }
                catch (MatchException v1) {
                    throw new RuntimeException(v1);
                }
                var7_5 = Items.OBSIDIAN;
                break block40;
            }
            try {
                if (this.K.a() == false) return;
            }
            catch (MatchException v2) {
                try {
                    throw new RuntimeException(v2);
                }
                catch (MatchException v3) {
                    try {
                        throw new RuntimeException(v3);
                    }
                    catch (MatchException v4) {
                        throw new RuntimeException(v4);
                    }
                }
            }
            {
                if (l0.l.hitResult == null) return;
            }
            var9_6 = l0.l.hitResult;
            try {
                v5 = var9_6;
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
                if (v5 instanceof BlockHitResult == false) return;
            }
            var8_7 = (BlockHitResult)var9_6;
            try {
                v8 = l0.l.level.getBlockState(var8_7.getBlockPos()).getBlock();
                v9 = Blocks.OBSIDIAN;
            }
            catch (MatchException v10) {
                try {
                    throw new RuntimeException(v10);
                }
                catch (MatchException v11) {
                    throw new RuntimeException(v11);
                }
            }
            {
                if (v8 == v9) { /* pseudo: GOTO lbl76 */ }
            }
            try {
                if (l0.l.level.getBlockState(var8_7.getBlockPos()).getBlock() != Blocks.BEDROCK) return;
lbl76:
                // 2 sources

                v12 = new Object[2];
                v12[1] = var8_7.getBlockPos();
                v12[0] = var4_3;
                if (this.e(v12) == false) return;
            }
            catch (MatchException v13) {
                throw new RuntimeException(v13);
            }
            var7_5 = Items.END_CRYSTAL;
        }
        try {
            v14 = l0.l.player.getMainHandItem().getItem();
            v15 = var7_5;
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
            if (v14 == v15) return;
        }
        if (l0.l.player.getOffhandItem().getItem() == var7_5) {
            return;
        }
        var8_8 = 0;
        while (var8_8 < 9) {
            try {
                v18 = l0.l;
            }
            catch (MatchException v19) {
                try {
                    throw new RuntimeException(v19);
                }
                catch (MatchException v20) {
                    throw new RuntimeException(v20);
                }
            }
            {
                if (v18.player.getInventory().getItem(var8_8).getItem() != var7_5) { /* pseudo: GOTO lbl127 */ }
            }
            try {
                ((KeyBindingAccessor)l0.l.options.keyHotbarSlots[var8_8]).setClickCount(1);
                this.ag.a(new Object[0]);
                this.ah = (long)this.I.g(new Object[0]) * 50L;
                this.ai = (long)this.Q.g(new Object[0]) * 50L;
                return;
lbl127:
                // 1 sources

                ++var8_8;
            }
            catch (MatchException v21) {
                throw new RuntimeException(v21);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gH gH2) {
        boolean bl;
        long l;
        block109: {
            boolean bl2;
            boolean bl3;
            boolean bl4;
            block111: {
                block108: {
                    boolean bl5;
                    boolean bl6;
                    boolean bl7;
                    boolean bl8;
                    long l10;
                    long l11;
                    block110: {
                        block107: {
                            boolean bl9;
                            boolean bl10;
                            boolean bl11;
                            long l12;
                            block106: {
                                block103: {
                                    l0 l02;
                                    long l13;
                                    block105: {
                                        block104: {
                                            block102: {
                                                boolean bl12;
                                                Screen screen;
                                                long l14;
                                                block101: {
                                                    boolean bl13;
                                                    long l15;
                                                    long l16 = l15 = bb ^ 0xA7286FB5AE3L;
                                                    long l17 = l16 ^ 0x6BA12DE61DD4L;
                                                    l12 = l16 ^ 0x3815B660FFF4L;
                                                    l = l16 ^ 0x5917CF993DCAL;
                                                    l11 = l16 ^ 0x4693D68F68D5L;
                                                    l14 = l16 ^ 0x1D132C95352AL;
                                                    l13 = l16 ^ 0x6C5AF6BEED75L;
                                                    l10 = l16 ^ 0x2BC554D60D55L;
                                                    int n = nL.l();
                                                    try {
                                                        Object[] objectArray = new Object[2];
                                                        objectArray[1] = l17;
                                                        objectArray[0] = a__.Vanilla;
                                                        if (gH2.a(objectArray)) {
                                                            return;
                                                        }
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw new RuntimeException(matchException);
                                                    }
                                                    try {
                                                        bl13 = this.ar;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw new RuntimeException(matchException);
                                                    }
                                                    try {
                                                        if (!bl13) break block101;
                                                        Object[] objectArray = new Object[1];
                                                        objectArray[0] = l14;
                                                        this.ac.a(objectArray);
                                                        Object[] objectArray2 = new Object[1];
                                                        objectArray2[0] = l14;
                                                        this.ad.a(objectArray2);
                                                        l0 l03 = this;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw new RuntimeException(matchException);
                                                    }
                                                    l03.ar = false;
                                                }
                                                try {
                                                    screen = l0.l.gui.screen();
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
                                                    if (screen == null) break block102;
                                                }
                                                try {
                                                    bl12 = l0.l.gui.screen() instanceof wo;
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
                                                    if (bl12) break block102;
                                                }
                                                Object[] objectArray = new Object[1];
                                                objectArray[0] = l14;
                                                this.ac.a(objectArray);
                                                Object[] objectArray3 = new Object[1];
                                                objectArray3[0] = l14;
                                                this.ad.a(objectArray3);
                                                return;
                                            }
                                            try {
                                                try {
                                                    if (!this.af) break block103;
                                                }
                                                catch (MatchException matchException) {
                                                    throw new RuntimeException(matchException);
                                                }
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
                                                        throw new RuntimeException(matchException5);
                                                    }
                                                }
                                            }
                                            {
                                                l0 l04 = this;
                                                Object[] objectArray = new Object[2];
                                                objectArray[1] = 1000.0;
                                                objectArray[0] = l10;
                                                if (!l04.ao.a(objectArray)) break block104;
                                            }
                                            this.af = false;
                                            break block103;
                                        }
                                        HitResult hitResult = l0.l.hitResult;
                                        try {
                                            if (!(hitResult instanceof BlockHitResult)) break block105;
                                        }
                                        catch (MatchException matchException) {
                                            throw new RuntimeException(matchException);
                                        }
                                        BlockHitResult blockHitResult = (BlockHitResult)hitResult;
                                        try {
                                            try {
                                                if (l0.l.level.getBlockState(blockHitResult.getBlockPos()).getBlock() != Blocks.OBSIDIAN) break block105;
                                            }
                                            catch (MatchException matchException) {
                                                throw new RuntimeException(matchException);
                                            }
                                            this.af = false;
                                            return;
                                        }
                                        catch (MatchException matchException) {
                                            throw new RuntimeException(matchException);
                                        }
                                    }
                                    Object[] objectArray = new Object[2];
                                    objectArray[1] = (double)this.ai;
                                    objectArray[0] = l10;
                                    try {
                                        if (!this.ag.a(objectArray)) {
                                            return;
                                        }
                                    }
                                    catch (MatchException matchException) {
                                        throw new RuntimeException(matchException);
                                    }
                                    try {
                                        try {
                                            if (l0.l.player.isUsingItem()) return;
                                        }
                                        catch (MatchException matchException) {
                                            throw new RuntimeException(matchException);
                                        }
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
                                        l02 = this;
                                    }
                                    Object[] objectArray4 = new Object[1];
                                    objectArray4[0] = l13;
                                    try {
                                        if (!l02.c(objectArray4)) return;
                                        Object[] objectArray5 = new Object[5];
                                        objectArray5[4] = false;
                                        objectArray5[3] = gH2;
                                        objectArray5[2] = l;
                                        objectArray5[1] = this.ad;
                                        objectArray5[0] = l0.l.options.keyUse;
                                        this.a(objectArray5);
                                        this.an.a(new Object[0]);
                                        l0 l05 = this;
                                    }
                                    catch (MatchException matchException) {
                                        throw new RuntimeException(matchException);
                                    }
                                    l05.ap = (long)(Math.random() * 250.0 + 250.0);
                                    return;
                                }
                                try {
                                    try {
                                        if (this.z.a().booleanValue()) break block106;
                                    }
                                    catch (MatchException matchException) {
                                        throw new RuntimeException(matchException);
                                    }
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
                                            try {
                                                throw new RuntimeException(matchException8);
                                            }
                                            catch (MatchException matchException9) {
                                                try {
                                                    throw new RuntimeException(matchException9);
                                                }
                                                catch (MatchException matchException10) {
                                                    throw new RuntimeException(matchException10);
                                                }
                                            }
                                        }
                                    }
                                }
                                {
                                    boolean bl14 = this.A.a();
                                    if (!bl14) break block106;
                                }
                                if (l0.l.player.getMainHandItem().getItem() != Items.END_CRYSTAL) {
                                    if (l0.l.player.getOffhandItem().getItem() != Items.END_CRYSTAL) {
                                        return;
                                    }
                                }
                            }
                            try {
                                try {
                                    if (!this.B.a().booleanValue()) break block107;
                                }
                                catch (MatchException matchException) {
                                    throw new RuntimeException(matchException);
                                }
                                Object[] objectArray = new Object[2];
                                objectArray[1] = (double)this.ah;
                                objectArray[0] = l10;
                                bl11 = this.ag.a(objectArray);
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            try {
                                try {
                                    if (!bl11) break block107;
                                }
                                catch (MatchException matchException) {
                                    throw new RuntimeException(matchException);
                                }
                                bl10 = l0.l.gameMode.isDestroying();
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            try {
                                try {
                                    if (bl10) break block107;
                                }
                                catch (MatchException matchException) {
                                    throw new RuntimeException(matchException);
                                }
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l12;
                                bl9 = this.a(objectArray);
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            try {
                                if (!bl9) break block107;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            bl8 = true;
                            break block110;
                        }
                        bl8 = false;
                    }
                    bl4 = bl8;
                    try {
                        bl7 = this.K.a();
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException11) {
                            throw new RuntimeException(matchException11);
                        }
                    }
                    {
                        if (!bl7) break block108;
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = (double)this.ai;
                    objectArray[0] = l10;
                    boolean bl15 = this.ag.a(objectArray);
                    try {
                        try {
                            if (!bl15) break block108;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        bl6 = l0.l.player.isUsingItem();
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        try {
                            if (bl6) break block108;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        Object[] objectArray6 = new Object[1];
                        objectArray6[0] = l11;
                        bl5 = this.b(objectArray6);
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        if (!bl5) break block108;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl3 = true;
                    break block111;
                }
                bl3 = false;
            }
            bl = bl3;
            try {
                bl2 = bl4;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException12) {
                    try {
                        throw new RuntimeException(matchException12);
                    }
                    catch (MatchException matchException13) {
                        throw new RuntimeException(matchException13);
                    }
                }
            }
            {
                if (!bl2) break block109;
            }
            Object[] objectArray = new Object[5];
            objectArray[4] = (boolean)this.D.a();
            objectArray[3] = gH2;
            objectArray[2] = l;
            objectArray[1] = this.ac;
            objectArray[0] = l0.l.options.keyAttack;
            this.a(objectArray);
            return;
        }
        try {
            if (!bl) return;
            Object[] objectArray = new Object[5];
            objectArray[4] = (boolean)this.L.a();
            objectArray[3] = gH2;
            objectArray[2] = l;
            objectArray[1] = this.ad;
            objectArray[0] = l0.l.options.keyUse;
            this.a(objectArray);
            return;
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
    @EventHandler
    public void a(fY fY2) {
        block10: {
            boolean bl;
            long l;
            block9: {
                long l10 = bb ^ 0x85A0A1C792EL;
                l = l10 ^ 0x2F3806517998L;
                int n = nL.l();
                try {
                    bl = fY2.d instanceof DeathScreen;
                    if (n != 0) break block9;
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
                    if (!bl) break block10;
                    bl = this.Y.a();
                }
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                this.m(objectArray);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fV fV2) {
        int n;
        long l;
        block25: {
            ClientboundPlayerPositionPacket clientboundPlayerPositionPacket;
            int n10;
            block24: {
                block23: {
                    Packet packet;
                    long l10;
                    block22: {
                        long l11;
                        long l12 = l11 = bb ^ 0x144483CD211EL;
                        l = l12 ^ 0x33268F8021A8L;
                        l10 = l12 ^ 0x766EC2F1ECD5L;
                        Packet packet2 = fV2.c;
                        n10 = nL.m();
                        try {
                            packet = packet2;
                            if (n10 == 0) break block22;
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
                            if (!(packet instanceof ClientboundPlayerPositionPacket)) return;
                        }
                        packet = packet2;
                    }
                    clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet;
                    try {
                        n = this.Z.a().booleanValue();
                        if (n10 == 0) break block23;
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
                        if (n == 0) return;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    n = r1.a(objectArray) ? 1 : 0;
                }
                try {
                    if (n10 == 0) break block24;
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
                    if (n == 0) return;
                }
                n = clientboundPlayerPositionPacket.relatives().contains((Object)Relative.X) ? 1 : 0;
            }
            try {
                if (n10 == 0) break block25;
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
                if (n == 0) return;
            }
            double d = l0.l.player.position().distanceTo(clientboundPlayerPositionPacket.change().position()) - lc_.x.I.a(new Object[0]);
            n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        try {
            if (n <= 0) return;
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            this.m(objectArray);
            return;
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
    private boolean a(Object[] objectArray) {
        block22: {
            EntityHitResult entityHitResult;
            Object object;
            long l = (Long)objectArray[0];
            long l10 = l = bb ^ l;
            long l11 = l10 ^ 0x2DB7A304F372L;
            long l12 = l10 ^ 0x6BE7B359C18FL;
            CallSite callSite = StringDecryptor.a("r", (long)-6684954420097623408L, (long)l);
            if (callSite != false) return false;
            if (l0.l.hitResult != null && (object = l0.l.hitResult) instanceof EntityHitResult && (entityHitResult = (EntityHitResult)object).getEntity() != null && (object = entityHitResult.getEntity()) instanceof EndCrystal) {
                boolean bl;
                block23: {
                    EndCrystal endCrystal = (EndCrystal)object;
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l12;
                    objectArray2[1] = false;
                    objectArray2[0] = endCrystal.position();
                    try {
                        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-6773558689409754350L, (long)l) == false) break block22;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = this.C.a();
                    if (l < 0L) return bl;
                    if (!bl) break block23;
                    boolean bl2 = this.aq.containsKey(endCrystal.blockPosition().below());
                    if (!bl2) break block22;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = (double)this.ak;
                objectArray3[0] = l11;
                bl = this.aj.a(objectArray3);
                return bl;
            }
        }
        this.aj.a(new Object[0]);
        this.ak = (long)(this.J.e(new Object[0]) * 50.0);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        block38: {
            CallSite callSite;
            BlockHitResult blockHitResult;
            long l;
            long l10;
            long l11;
            block39: {
                Minecraft minecraft;
                CallSite callSite2;
                block37: {
                    l11 = (Long)objectArray[0];
                    long l12 = l11 = bb ^ l11;
                    l10 = l12 ^ 0x5331C3EB6453L;
                    l = l12 ^ 0x7A6448604FBEL;
                    callSite2 = StringDecryptor.a("r", (long)3998150699631363436L, (long)l11);
                    minecraft = l0.l;
                    if (callSite2 != false) {
                        block36: {
                            try {
                                if (minecraft.player.getMainHandItem().getItem() == Items.END_CRYSTAL) break block36;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            minecraft = l0.l;
                            if (l11 <= 0L) break block37;
                            if (minecraft.player.getOffhandItem().getItem() != Items.END_CRYSTAL) {
                                return false;
                            }
                        }
                        minecraft = l0.l;
                    }
                }
                HitResult hitResult = minecraft.hitResult;
                if (callSite2 != false) {
                    try {
                        if (hitResult == null) break block38;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    hitResult = l0.l.hitResult;
                }
                HitResult hitResult2 = hitResult;
                boolean bl = hitResult2 instanceof BlockHitResult;
                if (callSite2 == false) return bl;
                if (!bl) break block38;
                blockHitResult = (BlockHitResult)hitResult2;
                Block block = l0.l.level.getBlockState(blockHitResult.getBlockPos()).getBlock();
                Block block2 = Blocks.OBSIDIAN;
                if (l11 > 0L) {
                    try {
                        if (block == block2) break block39;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    block = l0.l.level.getBlockState(blockHitResult.getBlockPos()).getBlock();
                    block2 = Blocks.BEDROCK;
                }
                if (block != block2) break block38;
            }
            try {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = blockHitResult.getBlockPos();
                objectArray2[0] = l;
                callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)4011439819248987147L, (long)l11);
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (callSite == false) break block38;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = (double)this.am;
            objectArray3[0] = l10;
            return this.al.a(objectArray3);
        }
        this.al.a(new Object[0]);
        this.am = (long)(this.R.e(new Object[0]) * 50.0);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        long l;
        block29: {
            HitResult hitResult;
            long l10;
            block28: {
                long l11 = (Long)objectArray[0];
                long l12 = l11 = bb ^ l11;
                l10 = l12 ^ 0x4F646BA76778L;
                l = l12 ^ 0x79F8E3DAE1F3L;
                CallSite callSite = StringDecryptor.a("r", (long)-5639895344398907375L, (long)l11);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = (double)this.ap;
                objectArray2[0] = l;
                boolean bl = this.an.a(objectArray2);
                if (callSite != false) return bl;
                if (!bl) {
                    return false;
                }
                try {
                    if (l0.l.player.getMainHandItem().getItem() == Items.OBSIDIAN) break block28;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Minecraft minecraft = l0.l;
                if (minecraft.player.getOffhandItem().getItem() != Items.OBSIDIAN) {
                    return false;
                }
            }
            if (!((hitResult = l0.l.hitResult) instanceof BlockHitResult)) {
                this.al.a(new Object[0]);
                this.am = (long)(this.R.e(new Object[0]) * 50.0);
                return false;
            }
            BlockHitResult blockHitResult = (BlockHitResult)hitResult;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = blockHitResult.getBlockPos();
            objectArray3[0] = l10;
            try {
                if (!s_.e(objectArray3)) break block29;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            boolean bl = l0.l.player.isShiftKeyDown();
            if (!bl) {
                return false;
            }
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = (double)this.am;
        objectArray4[0] = l;
        return this.al.a(objectArray4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        double d;
        CallSite callSite;
        int n;
        CallSite callSite2;
        long l;
        long l10;
        long l11;
        boolean bl;
        Vec3 vec3;
        block27: {
            block28: {
                vec3 = (Vec3)objectArray[0];
                bl = (Boolean)objectArray[1];
                l11 = (Long)objectArray[2];
                long l12 = l11 = bb ^ l11;
                l10 = l12 ^ 0x4D5A65757FBL;
                l = l12 ^ 0x1480F993A3DCL;
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = vec3;
                objectArray2[1] = l10;
                objectArray2[0] = l0.l.player;
                double d9 = sL.c(objectArray2);
                callSite2 = StringDecryptor.a("r", (long)6917920343185527313L, (long)l11);
                n = this.T.a().booleanValue();
                if (callSite2 != false) {
                    double d10;
                    block26: {
                        try {
                            if (n == 0) break block26;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        double d11 = d9 + 2.0 - (double)(l0.l.player.getHealth() + l0.l.player.getAbsorptionAmount());
                        n = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
                        callSite = callSite2;
                        if (l11 <= 0L) break block27;
                        if (callSite == false) break block28;
                        if (n > 0) {
                            return false;
                        }
                    }
                    n = (d10 = d9 - this.U.a(new Object[0])) == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
                }
            }
            callSite = callSite2;
        }
        if (l11 > 0L) {
            if (callSite != false) {
                try {
                    if (n > 0) {
                        return false;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                n = this.V.a().booleanValue() ? 1 : 0;
            }
            callSite = callSite2;
        }
        if (callSite == false) return n != 0;
        if (n == 0) {
            return 1 != 0;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = vec3;
        CallSite callSite3 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)6967353407231174022L, (long)l11);
        Iterator iterator = callSite3.iterator();
        do {
            if (!iterator.hasNext()) return false;
            LivingEntity livingEntity = (LivingEntity)iterator.next();
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = vec3;
            objectArray4[1] = l10;
            objectArray4[0] = livingEntity;
            double d12 = (double)sL.c(objectArray4) - (bl ? this.X.a(new Object[0]) : this.W.a(new Object[0]));
            d = d12 == 0.0 ? 0 : (d12 > 0.0 ? 1 : -1);
            if (callSite2 == false) return (boolean)d;
        } while (d <= 0);
        d = 1.0;
        return (boolean)d;
    }

    private boolean e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        long l10 = (l = bb ^ l) ^ 0x5162DA6418C3L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l10;
        objectArray2[1] = true;
        objectArray2[0] = new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 1.0, (double)blockPos.getZ() + 0.5);
        return (boolean)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)8697373129875735134L, (long)l);
    }

    /*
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

    // removed duplicate method

    static {
        bb = 68613204738515L;
        fb = new HashMap(13);
        x = new l0();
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

