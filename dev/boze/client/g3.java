/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.at_;
import dev.boze.client.au_;
import dev.boze.client.av_;
import dev.boze.client.aw_;
import dev.boze.client.ax_;
import dev.boze.client.ay_;
import dev.boze.client.dE;
import dev.boze.client.d__;
import dev.boze.client.dx_;
import dev.boze.client.e__;
import dev.boze.client.fV;
import dev.boze.client.fY;
import dev.boze.client.g2;
import dev.boze.client.g5;
import dev.boze.client.gH;
import dev.boze.client.gT;
import dev.boze.client.hb_;
import dev.boze.client.hc_;
import dev.boze.client.hd_;
import dev.boze.client.kd_;
import dev.boze.client.lJ;
import dev.boze.client.lc_;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.qX;
import dev.boze.client.qs_;
import dev.boze.client.qx_;
import dev.boze.client.r1;
import dev.boze.client.rE;
import dev.boze.client.rP;
import dev.boze.client.rt_;
import dev.boze.client.rv_;
import dev.boze.client.rx_;
import dev.boze.client.s6;
import dev.boze.client.s_;
import dev.boze.client.tg_;
import dev.boze.client.ty_;
import dev.boze.client.uU;
import dev.boze.client.wE;
import dev.boze.client.ww;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.PositionMoveRotation;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.entity.animal.equine.Llama;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.creaking.Creaking;
import net.minecraft.world.entity.monster.zombie.ZombifiedPiglin;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ShulkerBullet;
import net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class g3
extends g2 {
    private final lJ a;
    private final g5 c;
    private final tg_ d;
    public final BooleanOption e;
    public final rt_ f;
    public final FloatOption g;
    public final qX h;
    private final DoubleOption i;
    private final rv_ j;
    private final DoubleOption k;
    private final rv_ m;
    private final ModeOption n;
    private final BooleanOption o;
    private final BooleanOption p;
    private final BooleanOption q;
    private final BooleanOption r;
    private final ModeOption s;
    private final rv_ t;
    private final ModeOption u;
    private final IntOption v;
    private final ModeOption w;
    private final IntOption x;
    private final BooleanOption y;
    private final DoubleOption z;
    private final BooleanOption A;
    private final BooleanOption B;
    private final DoubleOption C;
    private final ModeOption D;
    private final IntOption E;
    private final rE F;
    private final BooleanOption G;
    private final FloatOption H;
    private final BooleanOption I;
    private final BooleanOption J;
    private final rv_ K;
    private final ModeOption L;
    private final ModeOption M;
    private final BooleanOption N;
    private final DoubleOption O;
    private final ModeOption P;
    private final BooleanOption Q;
    private final BooleanOption R;
    private final BooleanOption S;
    private final rP T;
    private final BooleanOption U;
    private final BooleanOption V;
    private final BooleanOption W;
    private final BooleanOption X;
    private final BooleanOption Y;
    private final BooleanOption Z;
    private final BooleanOption aa;
    private final BooleanOption ab;
    private final BooleanOption ac;
    private final rx_ ad;
    private CopyOnWriteArrayList ae;
    private Entity af;
    private final Timer ag;
    private final Timer ah;
    private Entity ai;
    private final Timer aj;
    private int ak;
    private final Timer al;
    private final Timer am;
    private long an;
    private long ao;
    private boolean ap;
    private final Comparator aq;
    private boolean ar;
    private static final long cb = 53788791415648L;
    private static final Map gb;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] objectArray) {
        g3 g32;
        CallSite callSite;
        block26: {
            CallSite callSite2;
            block24: {
                long l;
                block25: {
                    l = (Long)objectArray[0];
                    long l10 = (l = cb ^ l) ^ 0x4D51507E87CEL;
                    callSite = StringDecryptor.a("r", (long)603171275349791482L, (long)l);
                    Object object = StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)641360231190110587L, (long)l);
                    if (callSite == null) {
                        try {
                            if (object == false) return false;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        object = this.e.a();
                    }
                    if (callSite == null) {
                        try {
                            if (object == false) return false;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        g32 = this;
                        callSite2 = callSite;
                        if (l < 0L) break block24;
                        if (callSite2 != null) break block25;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l10;
                        object = g32.h.a(objectArray2);
                    }
                    if (object == false) return false;
                    g32 = this;
                }
                if (l <= 0L) break block26;
                callSite2 = callSite;
            }
            if (callSite2 == null) {
                try {
                    if (g32.af == null) return false;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                g32 = this;
            }
        }
        boolean bl = g32.f.a((Object[])new Object[0]).b instanceof qs_;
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
    public boolean c(Object[] objectArray) {
        g3 g32;
        CallSite callSite;
        block26: {
            CallSite callSite2;
            block24: {
                long l;
                block25: {
                    l = (Long)objectArray[0];
                    long l10 = (l = cb ^ l) ^ 0x2136915740B6L;
                    callSite = StringDecryptor.a("r", (long)-3519974929500449406L, (long)l);
                    Object object = StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-3486069937249720829L, (long)l);
                    if (callSite == null) {
                        try {
                            if (object == false) return false;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        object = this.e.a();
                    }
                    if (callSite == null) {
                        try {
                            if (object == false) return false;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        g32 = this;
                        callSite2 = callSite;
                        if (l <= 0L) break block24;
                        if (callSite2 != null) break block25;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l10;
                        object = g32.h.a(objectArray2);
                    }
                    if (object == false) return false;
                    g32 = this;
                }
                if (l <= 0L) break block26;
                callSite2 = callSite;
            }
            if (callSite2 == null) {
                try {
                    if (g32.af == null) return false;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                g32 = this;
            }
        }
        boolean bl = g32.f.a((Object[])new Object[0]).b instanceof qs_;
        if (callSite != null) return bl;
        if (!bl) return false;
        return true;
    }

    private double a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = cb ^ l) ^ 0x446F0264F8A5L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return (double)(StringDecryptor.a("r", (Object)objectArray2, (long)6113279022055342712L, (long)l) - this.j.d(new Object[0]));
    }

    // removed duplicate method

    public g3(lJ lJ2, long l) {
        long l10 = l = cb ^ l;
        long l11 = l10 ^ 0x92533363E36L;
        int n = (int)(l11 >>> 32);
        long l12 = l11 << 32 >>> 32;
        long l13 = l10 ^ 0x2DE545DB5804L;
        long l14 = l10 ^ 0x72BF854EB7D4L;
        long l15 = l10 ^ 0x6C5A26F6508L;
        long l16 = l10 ^ 0x444EB3B21C67L;
        long l17 = l10 ^ 0x1DDBF8FF9518L;
        long l18 = l10 ^ 0x4FE5DCFE076CL;
        int n10 = (int)(l18 >>> 32);
        int n11 = (int)(l18 << 32 >>> 48);
        int n12 = (int)(l18 << 48 >>> 48);
        long l19 = l10 ^ 0x6D2FF5F6DB27L;
        long l20 = l10 ^ 0x6DA5A11C2F98L;
        long l21 = l10 ^ 0x5958CEC8ECC2L;
        this.d = new tg_();
        this.e = new BooleanOption("Render", true, "Render target");
        this.f = new rt_(l13, "Color", qx_.l, "Color for target", (Option)this.e);
        this.g = new FloatOption("Fade", 0.0f, -1.0f, 1.0f, n10, 0.05f, "Fade out render\nPositive for upwards\nNegative for downwards\n", (short)n11, this.e, n12);
        this.h = new qX();
        this.i = new DoubleOption("AimRange", 3.0, 1.0, 7.0, 0.1, "Range to aim at targets within\nDoes not affect attack reach\n");
        this.j = new rv_("ReachVariation", new double[]{0.0, 0.0}, 0.0, 1.0, 0.01, "Reach variation amount");
        this.k = new DoubleOption("PauseChance", 0.0, 0.0, 1.0, 0.01, "Chance to pause after attacking (0.0 = never, 1.0 = always)\n");
        this.m = new rv_("PauseLength", new double[]{0.1, 0.3}, 0.0, 1.0, 0.01, "Length of pause after attacking (seconds)");
        this.n = new ModeOption("Weapon", ay_.Any, "Weapon type to use\nSword, Axe, Mace, or any of the 3\n");
        this.o = new BooleanOption("WeaponOnly", false, "Only attack when holding a weapon");
        this.p = new BooleanOption("Swap", false, "Auto swap to a weapon slot in the hotbar while targeting\nUses the Weapon setting above to pick which slot\n");
        this.q = new BooleanOption("SwapBack", false, l19, "Swap back to the original slot when there's no target within AimRange\nDisable to stay on the weapon after the fight ends\n", (Option)this.p);
        this.r = new BooleanOption("OnlyWhenHolding", false, "Only attack when holding left click");
        this.s = new ModeOption("AwaitCrits", dE.Off, "Only attack when you can crit\n - Off: Don't wait for crits\n - Normal: Wait for crits when in air\n - Force: Always wait for crits\n - Auto: Automatically jump to crit\n");
        this.t = new rv_("AimSpeed", new double[]{2.0, 4.0}, 0.1, 10.0, 0.1, "Aim speed");
        this.u = new ModeOption("Reference", aw_.Client, "The frame of reference for rotation-related calculations");
        this.v = new IntOption("FOV", 180, 1, 180, 1, "The maximum FOV to target players within");
        this.w = new ModeOption("AimPoint", at_.Clamped, "Aim point to use");
        this.x = new IntOption("Resolution", 3, 2, 8, 1, "Resolution of ray casting checks\nHigher = better, but more CPU usage\n", () -> {
            boolean bl;
            long l = cb ^ 0x53C8E475706EL;
            try {
                bl = this.w.a() == at_.Angle;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.y = new BooleanOption("RayCast", true, "Check if current target can be seen");
        this.z = new DoubleOption("BoxScale", 0.95, 0.1, 1.0, 0.01, "Scale of the box to target within\nLower value = smaller effective hitbox to aim at\n");
        this.A = new BooleanOption("Walls", false, "Whether to track through walls or not");
        this.B = new BooleanOption("AlwaysHit", false, "(Blatant) Always hit the target");
        this.C = new DoubleOption("MissChance", 0.0, 0.0, 100.0, 0.1, "Artificial miss chance (%)\nApplies when target out of reach/aim\n");
        this.D = new ModeOption("Clicking", e__.Normal, "The clicking method to use");
        this.E = new IntOption("JumpTicks", 4, 0, 10, 1, "Jump N ticks before cooldown is ready", () -> {
            Enum enum_;
            block7: {
                long l = cb ^ 0x15474DD203A3L;
                Module[] moduleArray = g3.a();
                try {
                    enum_ = this.s.a();
                    if (moduleArray != null) break block7;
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
                    if (enum_ != dE.Auto) return false;
                }
                enum_ = this.D.a();
            }
            try {
                if (enum_ != e__.Vanilla) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, this.D, l14);
        ModeOption modeOption = this.D;
        String string = "The CPS to click at\nA small range may risk detection due to cps consistency\n";
        int n13 = 1;
        int n14 = 20;
        int n15 = 1;
        int[] nArray = new int[]{8, 12};
        String string2 = "CPS";
        this.F = new rE(n, string2, l12, nArray, n15, n14, n13, string, (Option)modeOption);
        this.G = new BooleanOption("Limit", false, l19, "Limit clicks, strictly\nMakes high CPS harder to detect\n", (Option)this.D);
        this.H = new FloatOption("CooldownOffset", 0.0f, -2.5f, 2.5f, 0.05f, "The offset for vanilla clicking", () -> {
            boolean bl;
            long l = cb ^ 0x4515F4FE3EE6L;
            try {
                bl = this.D.a() == e__.Vanilla;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, l16, this.D);
        this.I = new BooleanOption("ModelDelay", false, l19, "Model attack delays based on human response times", (Option)this.D);
        this.J = new BooleanOption("MissSwing", false, l19, "Swing at the air if target missed", (Option)this.D);
        this.K = new rv_("ReactionTime", new double[]{0.0, 1.0}, 0.0, 10.0, 0.01, "Reaction time in ticks for target changes\nSet to 0.0 - 0.0 to disable\n");
        this.L = new ModeOption("Targeting", ax_.Single, "The targeting method to use");
        this.M = new ModeOption("Priority", av_.Distance, "The priority to target enemies with", l17, (Option)this.L);
        this.N = new BooleanOption("Sticky", false, l19, "Stick to the same target when possible", (Option)this.L);
        this.O = new DoubleOption("Timeout", 0.0, 0.0, 10.0, 0.1, "Seconds to keep the sticky target after it leaves AimRange before switching\n0.0 = drop it as soon as it leaves range\nRange only: a target that dies or leaves visual range is dropped immediately\n", l20, this.N);
        this.P = new ModeOption("AntiBlock", au_.Off, "Anti block");
        this.Q = new BooleanOption("AttackBlocking", true, l19, "Attack players that are blocking", (Option)this.P);
        this.R = new BooleanOption("DisableOnDeath", true, "Disable when you die");
        this.S = new BooleanOption("DisableOnTP", true, "Disable when you get teleported");
        this.T = new rP("Targets", "Entities to target");
        this.U = new BooleanOption("Custom", false, l19, "Manually pick target entities by type instead of the group toggles\n'.set ghostaura entities add <entity>' - Add an entity\n'.set ghostaura entities del <entity>' - Remove an entity\n'.set ghostaura entities list' - List entities\n'.set ghostaura entities clear' - Clear entities\n", (Option)this.T);
        this.V = new BooleanOption("Players", true, "Target players", l21, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = cb ^ 0x39ABFB576BDBL;
                    Module[] moduleArray = g3.a();
                    try {
                        bl = this.U.a();
                        if (moduleArray != null) break block2;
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
        }, this.T);
        this.W = new BooleanOption("Friends", false, "Target friends", l21, () -> {
            boolean bl;
            long l = cb ^ 0x67D01CD619CDL;
            long l10 = l ^ 0x32A284DB3762L;
            Module[] moduleArray = g3.a();
            try {
                bl = this.U.a();
                if (moduleArray != null) return bl;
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
                if (!bl) return true;
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (!this.h(objectArray)) return false;
            }
            return true;
        }, this.T);
        this.X = new BooleanOption("Villagers", false, "Target villagers", l21, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = cb ^ 0x2B0034F41404L;
                    Module[] moduleArray = g3.a();
                    try {
                        bl = this.U.a();
                        if (moduleArray != null) break block2;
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
        }, this.T);
        this.Y = new BooleanOption("Animals", false, "Target animals", l21, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = cb ^ 0x3A0C80D26CD4L;
                    Module[] moduleArray = g3.a();
                    try {
                        bl = this.U.a();
                        if (moduleArray != null) break block2;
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
        }, this.T);
        this.Z = new BooleanOption("Monsters", false, "Target monsters", l21, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = cb ^ 0x4B489905E32FL;
                    Module[] moduleArray = g3.a();
                    try {
                        bl = this.U.a();
                        if (moduleArray != null) break block2;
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
        }, this.T);
        this.aa = new BooleanOption("Neutrals", false, "Attack neutral mobs regardless of aggression state\nWhen off, only attacks neutral mobs that are aggroed\nApplies to pigmen, endermen, iron golems, and wolves\nRequires the corresponding target option (Animals/Monsters) to be enabled\n", l21, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = cb ^ 0x56F7770AD8D6L;
                    Module[] moduleArray = g3.a();
                    try {
                        bl = this.U.a();
                        if (moduleArray != null) break block2;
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
        }, this.T);
        this.ab = new BooleanOption("Fireballs", false, "Target Ghast fireballs", l21, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = cb ^ 0x23085573A265L;
                    Module[] moduleArray = g3.a();
                    try {
                        bl = this.U.a();
                        if (moduleArray != null) break block2;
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
        }, this.T);
        this.ac = new BooleanOption("Bullets", false, "Target Shulker bullets", l21, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = cb ^ 0x4285A53E5890L;
                    Module[] moduleArray = g3.a();
                    try {
                        bl = this.U.a();
                        if (moduleArray != null) break block2;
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
        }, this.T);
        this.ad = new rx_("Entities", "Entities to target").a(new Object[]{g3::a});
        this.ae = new CopyOnWriteArrayList();
        this.af = null;
        this.ag = new Timer();
        this.ah = new Timer();
        this.ai = null;
        this.aj = new Timer();
        this.ak = -1;
        this.al = new Timer();
        this.am = new Timer();
        this.an = 0L;
        this.ao = 0L;
        this.ap = true;
        this.aq = Comparator.comparing(var1_1 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [14[CATCHBLOCK], 15[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
             *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
             *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
             *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
             *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
             *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
             *     at org.benf.cfr.reader.Main.main(Main.java:54)
             */
            throw new IllegalStateException("Decompilation failed");
        });
        this.ar = false;
        this.a = lJ2;
        this.c = new g5(this.D, this.F, this.G, this.H, l15);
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
    private boolean d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = cb ^ l) ^ 0x59DBE98F5CECL;
        CallSite callSite = StringDecryptor.a("r", (long)913904723464787466L, (long)l);
        int n = this.N.a().booleanValue();
        if (callSite == null) {
            try {
                if (n == 0) return 0 != 0;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            double d = this.O.a(new Object[0]) - 0.0;
            n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        CallSite callSite2 = callSite;
        if (l > 0L) {
            if (callSite2 == null) {
                try {
                    if (n <= 0) return 0 != 0;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = this.O.a(new Object[0]) * 1000.0;
                objectArray2[0] = l10;
                n = this.ah.a(objectArray2) ? 1 : 0;
            }
            callSite2 = callSite;
        }
        if (callSite2 != null) return n != 0;
        if (n != 0) return 0 != 0;
        return 1 != 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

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
    private void e(Object[] objectArray) {
        long l;
        block56: {
            long l10;
            long l11;
            long l12;
            boolean bl;
            long l13;
            block55: {
                l13 = (Long)objectArray[0];
                bl = (Boolean)objectArray[1];
                long l14 = l13 = cb ^ l13;
                l12 = l14 ^ 0x519A0B03EC1AL;
                l11 = l14 ^ 0x3730954A8F11L;
                l = l14 ^ 0x1C8DAF022B31L;
                l10 = l14 ^ 0x1A68F21987B8L;
                CallSite callSite = StringDecryptor.a("r", (long)2748775072724860033L, (long)l13);
                try {
                    if (this.p.a().booleanValue()) break block55;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                int n = this.ak;
                if (n == -1) return;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l12;
                if (r1.a(objectArray2)) {
                    Minecraft minecraft;
                    try {
                        minecraft = g3.l;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (minecraft.player.getInventory().getSelectedSlot() != this.ak) {
                        ((KeyBindingAccessor)((Object)g3.l.options.keyHotbarSlots[this.ak])).setClickCount(1);
                    }
                }
                this.ak = -1;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l;
                objectArray3[0] = this.a;
                ty_.a(objectArray3);
                return;
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l12;
            if (!r1.a(objectArray4)) {
                return;
            }
            if (bl) {
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l11;
                CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)2846826561780910382L, (long)l13);
                if (callSite == -1) {
                    return;
                }
                if (this.ak == -1) {
                    this.ak = g3.l.player.getInventory().getSelectedSlot();
                }
                Object[] objectArray6 = new Object[4];
                objectArray6[3] = (int)callSite;
                objectArray6[2] = l10;
                objectArray6[1] = 23;
                objectArray6[0] = this.a;
                ty_.a(objectArray6);
                return;
            }
            if (!this.q.a().booleanValue()) {
                return;
            }
            try {
                if (this.ak == -1) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            int n = g3.l.player.getInventory().getSelectedSlot();
            if (n != this.ak) {
                g3 g32;
                try {
                    g32 = this;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (g32.ak >= 0) {
                    g3 g33;
                    try {
                        g33 = this;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (g33.ak > 8) break block56;
                    ((KeyBindingAccessor)((Object)g3.l.options.keyHotbarSlots[this.ak])).setClickCount(1);
                }
            }
        }
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = l;
        objectArray7[0] = this.a;
        ty_.a(objectArray7);
        this.ak = -1;
    }

    @Override
    // removed duplicate method

    /*
     * Exception decompiling
     */
    public void f(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [81[CATCHBLOCK], 80[CATCHBLOCK]], but top level block is 5[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        fY fY2 = (fY)objectArray[1];
        long l10 = (l = cb ^ l) ^ 0x1ACE256DCABFL;
        CallSite callSite = StringDecryptor.a("r", (long)-3552628355744639978L, (long)l);
        Object object = fY2.d instanceof DeathScreen;
        if (callSite == null) {
            try {
                if (!object) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            object = this.R.a();
        }
        if (callSite != null) return;
        try {
            if (!object) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = false;
        object = StringDecryptor.a("\u00fd", (Object)this.a, (Object)objectArray2, (long)-3667281489037754497L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        fV fV2 = (fV)objectArray[1];
        long l10 = l = cb ^ l;
        long l11 = l10 ^ 0x69FFF1CE48D9L;
        long l12 = l10 ^ 0x39A3EA4A86EBL;
        Packet packet = fV2.c;
        CallSite callSite = StringDecryptor.a("r", (long)-9014337041361856446L, (long)l);
        Packet packet2 = packet;
        if (callSite == null) {
            try {
                if (!(packet2 instanceof ClientboundPlayerPositionPacket)) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            packet2 = packet;
        }
        ClientboundPlayerPositionPacket clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet2;
        Object object = this.S.a().booleanValue();
        CallSite callSite2 = callSite;
        if (l > 0L) {
            if (callSite2 == null) {
                try {
                    if (object == 0) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l11;
                object = r1.a(objectArray2);
            }
            callSite2 = callSite;
        }
        if (l > 0L) {
            if (callSite2 == null) {
                try {
                    if (object == 0) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = StringDecryptor.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-9174419479569560270L, (long)l).contains((Object)Relative.X);
            }
            callSite2 = callSite;
        }
        if (l > 0L) {
            if (callSite2 == null) {
                try {
                    if (object == 0) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                double d = g3.l.player.position().distanceTo(((PositionMoveRotation)((Object)StringDecryptor.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-9044543704388005930L, (long)l))).position()) - lc_.x.I.a(new Object[0]);
                object = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
            }
            callSite2 = callSite;
        }
        if (callSite2 != null) return;
        try {
            if (object <= 0) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l12;
        objectArray3[0] = false;
        object = StringDecryptor.a("\u00fd", (Object)this.a, (Object)objectArray3, (long)-9129058644956105941L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void i(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object[] v11 = new Object[0];
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object[] v21 = new Object[0];
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object[] v26 = new Object[0];
        Object v29 = null;
        Object v3 = null;
        Object v32 = null;
        Object[] v35 = new Object[0];
        Object v36 = null;
        Object v38 = null;
        Object v39 = null;
        Object[] v4 = new Object[0];
        Object v40 = null;
        Object v41 = null;
        Object[] v43 = new Object[0];
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        Object[] v48 = new Object[0];
        Object v49 = null;
        Object v5 = null;
        Object v50 = null;
        Object v51 = null;
        Object[] v52 = new Object[0];
        Object[] v53 = new Object[0];
        Object v54 = null;
        Object v55 = null;
        Object v56 = null;
        Object v57 = null;
        Object[] v58 = new Object[0];
        Object v59 = null;
        Object v60 = null;
        Object v61 = null;
        Object v63 = null;
        Object v64 = null;
        Object v65 = null;
        Object v66 = null;
        Object v7 = null;
        Object v8 = null;
        long var11_7 = 0L;
        long var13_8 = 0L;
        long var15_9 = 0L;
        Object var17_10 = null;
        Object var18_11 = null;
        boolean var19_14 = false;
        Object var20_15 = null;
        Object var21_16 = null;
        Object var22_13 = null;
        Object var23_12 = null;
        Object var2_3 = null;
        long var3_2 = 0L;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block157: {
            block149: {
                block151: {
                    block152: {
                        block155: {
                            block141: {
                                block139: {
                                    block140: {
                                        block154: {
                                            block153: {
                                                block138: {
                                                    block137: {
                                                        block135: {
                                                            block136: {
                                                                var3_2 = (Long)var1_1[0];
                                                                var2_3 = (gH)var1_1[1];
                                                                v0 = var3_2 = g3.cb ^ var3_2;
                                                                var5_4 = v0 ^ 46339077490887L;
                                                                var7_5 = v0 ^ 130388813285305L;
                                                                var9_6 = v0 ^ 55273061072737L;
                                                                var11_7 = v0 ^ 37436333400255L;
                                                                var13_8 = v0 ^ 58724697109004L;
                                                                var15_9 = v0 ^ 5030403409694L;
                                                                var17_10 = StringDecryptor.a("r", (long)-2928313058276389384L, (long)var3_2);
                                                                if (g3.l.gui.screen() != null) {
                                                                    return;
                                                                }
                                                                v1 /* !! */  = this.o.a();
                                                                if (var17_10 == null) {
                                                                    block134: {
                                                                        try {
                                                                            if (!v1 /* !! */ ) break block134;
                                                                        }
                                                                        catch (MatchException v2) {
                                                                            throw v2;
                                                                        }
                                                                        catch (MatchException v3) {
                                                                            throw v3;
                                                                        }
                                                                        v4 = new Object[2];
                                                                        v4[1] = g3.l.player.getMainHandItem().getItem();
                                                                        v4[0] = var13_8;
                                                                        v1 /* !! */  = StringDecryptor.a("\u00fd", (Object)this, (Object)v4, (long)-2895047083078952849L, (long)var3_2);
                                                                        v5 = var17_10;
                                                                        if (var3_2 <= 0L) break block135;
                                                                        if (v5 != null) break block136;
                                                                        if (!v1 /* !! */ ) {
                                                                            return;
                                                                        }
                                                                    }
                                                                    v1 /* !! */  = this.r.a();
                                                                }
                                                            }
                                                            v5 = var17_10;
                                                        }
                                                        if (v5 != null) break block138;
                                                        try {
                                                            if (!v1 /* !! */ ) break block137;
                                                        }
                                                        catch (MatchException v7) {
                                                            throw v7;
                                                        }
                                                        catch (MatchException v8) {
                                                            throw v8;
                                                        }
                                                        v1 /* !! */  = g3.l.options.keyAttack.isDown();
                                                        if (var3_2 < 0L || var17_10 != null) break block138;
                                                        if (!v1 /* !! */ ) {
                                                            return;
                                                        }
                                                    }
                                                    v10 = this;
                                                    if (var17_10 != null) break block153;
                                                    v1 /* !! */  = v10.ap;
                                                }
                                                if (!v1 /* !! */ ) break block154;
                                                v11 = new Object[1];
                                                v11[0] = var9_6;
                                                this.c.a(v11);
                                                v10 = this;
                                            }
                                            v10.ap = false;
                                        }
                                        var18_11 = new ArrayList<E>();
                                        if (var3_2 <= 0L) { /* pseudo: GOTO lbl82 */ }
                                        v12 = this;
                                        if (var17_10 != null) { /* pseudo: GOTO lbl277 */ }
                                        try {
                                            var23_12 = var18_11;
                                            var22_13 = this;
                                            // pseudo: v12.ae.stream().filter((Predicate<Pair>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onInteract$0(com.mojang.datafixers.util.Pair ), (Lcom/mojang/datafixers/util/Pair;)Z)((g3)this)).forEach((Consumer<Pair>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, lambda$onInteract$1(java.util.ArrayList com.mojang.datafixers.util.Pair ), (Lcom/mojang/datafixers/util/Pair;)V)((g3)var22_13, var23_12));
lbl82:
                                            // 2 sources

                                            if (!var2_3.f(new Object[0])) {
                                            }
                                            // pseudo: GOTO lbl276
                                        }
                                        catch (MatchException v13) {
                                            throw v13;
                                        }
                                        catch (MatchException v14) {
                                            throw v14;
                                        }
                                        v15 = g3.l.player.isUsingItem();
                                        v16 = var17_10;
                                        if (var3_2 < 0L) break block139;
                                        if (v16 != null) break block140;
                                        if (!v15) {
                                        }
                                        // pseudo: GOTO lbl276
                                        v15 = ((dE)this.s.a()).a(new Object[0]);
                                    }
                                    v16 = var17_10;
                                }
                                if (v16 == null) {
                                    if (v15) {
                                        return;
                                    }
                                    v15 = var19_14 = false;
                                }
                                if (var17_10 != null) break block155;
                                try {
                                    if (var18_11.isEmpty()) break block141;
                                }
                                catch (MatchException v19) {
                                    throw v19;
                                }
                                catch (MatchException v20) {
                                    throw v20;
                                }
                                this.am.a(new Object[0]);
                                this.ao = (long)(this.K.e(new Object[0]) * 50.0);
                                v21 = new Object[2];
                                v21[1] = (double)this.an;
                                v21[0] = var15_9;
                                v22 /* !! */  = this.al.a(v21);
                                v23 = var17_10;
                                if (var3_2 < 0L) { /* pseudo: GOTO lbl142 */ }
                                if (v23 == null) {
                                }
                                // pseudo: GOTO lbl141
                            }
                            this.al.a(new Object[0]);
                        }
lbl137:
                        // 2 sources

                        while (true) {
                            this.an = (long)(this.K.e(new Object[0]) * 50.0);
lbl139:
                            // 3 sources

                            while (true) {
                                block145: {
                                    block156: {
                                        block146: {
                                            block147: {
                                                block144: {
                                                    block143: {
                                                        v22 /* !! */  = var19_14;
lbl141:
                                                        // 2 sources

                                                        v23 = var17_10;
lbl142:
                                                        // 2 sources

                                                        if (v23 == null) {
                                                            block142: {
                                                                try {
                                                                    if (v22 /* !! */ ) break block142;
                                                                }
                                                                catch (MatchException v24) {
                                                                    throw v24;
                                                                }
                                                                catch (MatchException v25) {
                                                                    throw v25;
                                                                }
                                                                v26 = new Object[2];
                                                                v26[1] = 1500.0;
                                                                v26[0] = var15_9;
                                                                v22 /* !! */  = this.ag.a(v26);
                                                                if (var17_10 != null) break block143;
                                                                if (v22 /* !! */ ) break block142;
                                                                cfr_temp_0 = this.C.a(new Object[0]) - 0.0;
                                                                v29 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                                if (v29 <= 0) break block142;
                                                                cfr_temp_1 = Math.random() * 100.0 - this.C.a(new Object[0]);
                                                                v32 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                                                                if (v32 >= 0) break block142;
                                                                v35 = new Object[4];
                                                                v35[3] = var2_3;
                                                                v35[2] = this.c;
                                                                v35[1] = var7_5;
                                                                v35[0] = g3.l.options.keyAttack;
                                                                v22 /* !! */  = StringDecryptor.a("\u00fd", (Object)this, (Object)v35, (long)-2919168976751312128L, (long)var3_2);
                                                                v36 = var17_10;
                                                                if (var3_2 < 0L) break block144;
                                                                if (v36 != null) break block143;
                                                                if (v22 /* !! */ ) {
                                                                    var19_14 = true;
                                                                }
                                                            }
                                                            v22 /* !! */  = var19_14;
                                                        }
                                                    }
                                                    v36 = var17_10;
                                                }
                                                if (v36 == null) {
                                                    try {
                                                        if (v22 /* !! */ ) break block145;
                                                    }
                                                    catch (MatchException v38) {
                                                        throw v38;
                                                    }
                                                    catch (MatchException v39) {
                                                        throw v39;
                                                    }
                                                    v40 = this;
                                                    v41 = var17_10;
                                                    if (var3_2 < 0L) break block146;
                                                    if (v41 != null) break block147;
                                                    v22 /* !! */  = v40.J.a();
                                                }
                                                if (!v22 /* !! */ ) break block145;
                                                v40 = this;
                                            }
                                            v43 = new Object[1];
                                            v41 = v43;
                                            v43[0] = var11_7;
                                        }
                                        v44 = StringDecryptor.a("\u00fd", (Object)v40, (Object)v41, (long)-2891635765313851986L, (long)var3_2);
                                        v45 = kd_.x.O;
                                        if (var17_10 == null) {
                                            block148: {
                                                try {
                                                    if (v45 == null) break block148;
                                                }
                                                catch (MatchException v46) {
                                                    throw v46;
                                                }
                                                catch (MatchException v47) {
                                                    throw v47;
                                                }
                                                v45 = kd_.x.O;
                                                break block156;
                                            }
                                            v45 = new hc_(g3.l.player);
                                        }
                                    }
                                    v48 = new Object[4];
                                    v48[3] = false;
                                    v48[2] = var5_4;
                                    v48[1] = v45;
                                    v48[0] = (double)v44;
                                    var20_15 = s_.a(v48);
                                    v49 /* !! */  = var20_15 instanceof wE;
                                    if (var17_10 == null) {
                                        try {
                                            if (!v49 /* !! */ ) break block145;
                                        }
                                        catch (MatchException v50) {
                                            throw v50;
                                        }
                                        catch (MatchException v51) {
                                            throw v51;
                                        }
                                        v52 = new Object[4];
                                        v52[3] = var2_3;
                                        v52[2] = this.c;
                                        v52[1] = var7_5;
                                        v52[0] = g3.l.options.keyAttack;
                                        v49 /* !! */  = StringDecryptor.a("\u00fd", (Object)this, (Object)v52, (long)-2919168976751312128L, (long)var3_2);
                                    }
                                }
                                if (var17_10 == null) return;
lbl276:
                                // 3 sources

                                v12 = this;
lbl277:
                                // 2 sources

                                v53 = new Object[1];
                                v53[0] = var9_6;
                                v12.c.a(v53);
                                return;
                            }
                            break;
                        }
                        if (!v22 /* !! */ ) { /* pseudo: GOTO lbl139 */ }
                        var20_15 = var18_11.iterator();
                        try {
                            if (var20_15.hasNext()) {
                            }
                            break block149;
                        }
                        catch (MatchException v54) {
                            throw v54;
                        }
                        catch (MatchException v55) {
                            throw v55;
                        }
                        catch (MatchException v56) {
                            throw v56;
                        }
                        var21_16 = (Pair)var20_15.next();
                        v57 = this;
                        if (var3_2 >= 0L) {
                            v58 = new Object[4];
                            v58[3] = var2_3;
                            v58[2] = this.c;
                            v58[1] = var7_5;
                            v58[0] = g3.l.options.keyAttack;
                            if (StringDecryptor.a("\u00fd", (Object)v57, (Object)v58, (long)-2919168976751312128L, (long)var3_2) == false) return;
                            var19_14 = true;
                            v57 = this;
                        }
                        v59 /* !! */  = var17_10;
                        if (var3_2 > 0L) {
                            if (v59 /* !! */  == null) {
                                block150: {
                                    try {
                                        if (v57.ai == null) break block150;
                                    }
                                    catch (MatchException v60) {
                                        throw v60;
                                    }
                                    catch (MatchException v61) {
                                        throw v61;
                                    }
                                    if (var3_2 <= 0L) break block151;
                                    if (var21_16.getFirst() != this.ai) break block152;
                                }
                                v57 = this;
                            }
                            v59 /* !! */  = var21_16.getFirst();
                        }
                        v57.af = (Entity)v59 /* !! */ ;
                    }
                    this.ag.a(new Object[0]);
                    this.j.e(new Object[0]);
                }
                v63 = Math.random();
                if (var3_2 > 0L) {
                    try {
                        if (!(v63 < this.k.a(new Object[0]))) break block149;
                    }
                    catch (MatchException v64) {
                        throw v64;
                    }
                    catch (MatchException v65) {
                        throw v65;
                    }
                    this.aj.a(new Object[0]);
                    v63 = this.m.e(new Object[0]);
                }
                v66 = var17_10;
                if (var3_2 >= 0L) {
                    if (v66 != null) {
                        return;
                    } else {
                        // pseudo: GOTO lbl348
                    }
                }
                break block157;
            }
            // pseudo: while (var3_2 < 0L)
lbl350:
            // 1 sources

            v66 = var17_10;
        }
        if (v66 != null) { /* pseudo: break */ }
        // pseudo: while (true)
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void j(Object[] objectArray) {
        block19: {
            long l = (Long)objectArray[0];
            gT gT2 = (gT)objectArray[1];
            long l10 = l = cb ^ l;
            long l11 = l10 ^ 0x549D14CA32B7L;
            long l12 = l10 ^ 0x17267C1ACF3AL;
            CallSite callSite = StringDecryptor.a("r", (long)-6955640864114866724L, (long)l);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = 2500.0;
            objectArray2[0] = l12;
            if (!this.ag.a(objectArray2)) {
                g3 g32;
                block20: {
                    try {
                        if (kd_.x.O == null) break block19;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    g32 = this;
                    if (callSite != null) break block20;
                    if (g32.af == null) break block19;
                    g32 = this;
                }
                if (g32.e.a().booleanValue()) {
                    AABB aABB;
                    double d = Mth.lerp((double)gT2.e, this.af.xOld, this.af.getX()) - this.af.getX();
                    double d9 = Mth.lerp((double)gT2.e, this.af.yOld, this.af.getY()) - this.af.getY();
                    double d10 = Mth.lerp((double)gT2.e, this.af.zOld, this.af.getZ()) - this.af.getZ();
                    AABB aABB2 = aABB = this.af.getBoundingBox();
                    if (callSite == null) {
                        try {
                            if (aABB2 == null) break block19;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        aABB2 = new AABB(d + aABB.minX, d9 + aABB.minY, d10 + aABB.minZ, d + aABB.maxX, d9 + aABB.maxY, d10 + aABB.maxZ);
                    }
                    AABB aABB3 = aABB2;
                    Object[] objectArray3 = new Object[7];
                    objectArray3[6] = 0;
                    objectArray3[5] = Float.valueOf(this.g.a(new Object[0]).floatValue());
                    objectArray3[4] = dx_.Full;
                    objectArray3[3] = this.f.a(new Object[0]);
                    objectArray3[2] = l11;
                    objectArray3[1] = aABB3;
                    objectArray3[0] = gT2;
                    this.h.k(objectArray3);
                }
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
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
    private static boolean a(EntityType entityType) {
        boolean bl;
        EntityType<Entity> entityType2;
        EntityType entityType3;
        Module[] moduleArray;
        long l;
        long l10;
        block28: {
            block27: {
                block26: {
                    long l11;
                    long l12 = l11 = cb ^ 0x65FEAEF32AB2L;
                    l10 = l12 ^ 0x7D065DF0CBFBL;
                    l = l12 ^ 0xB1F30E304CCL;
                    moduleArray = g3.a();
                    try {
                        entityType3 = entityType;
                        entityType2 = EntityTypes.PLAYER;
                        if (moduleArray != null) break block26;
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
                        if (entityType3 == entityType2) return true;
                    }
                    entityType3 = entityType;
                    entityType2 = EntityTypes.VILLAGER;
                }
                try {
                    if (moduleArray != null) break block27;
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
                    if (entityType3 == entityType2) return true;
                }
                entityType3 = entityType;
                entityType2 = EntityTypes.FIREBALL;
            }
            try {
                if (moduleArray != null) break block28;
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
                if (entityType3 == entityType2) return true;
                entityType3 = entityType;
            }
            entityType2 = EntityTypes.SHULKER_BULLET;
        }
        if (entityType3 == entityType2) return true;
        try {
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = entityType;
            bl = uU.c(objectArray);
            if (moduleArray != null) return bl;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException6) {
                try {
                    throw new RuntimeException(matchException6);
                }
                catch (MatchException matchException7) {
                    throw new RuntimeException(matchException7);
                }
            }
        }
        {
            if (bl) return true;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = entityType;
            if (!uU.d(objectArray)) return false;
        }
        return true;
    }

    // removed duplicate method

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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$onInteract$1(ArrayList var1_1, Pair var2_2) {
        block37: {
            block36: {
                block34: {
                    block35: {
                        block33: {
                            v0 = var3_3 = g3.cb ^ 9944085416884L;
                            var5_4 = v0 ^ 9373310316904L;
                            var7_5 = v0 ^ 752152910096L;
                            var10_6 = (Entity)var2_2.getFirst();
                            var9_7 = g3.a();
                            var11_8 = (Vec3)var2_2.getSecond();
                            var12_9 = var11_8.distanceToSqr(g3.l.player.getEyePosition());
                            try {
                                v1 = this.y.a();
                            }
                            catch (MatchException v2) {
                                try {
                                    throw new RuntimeException(v2);
                                }
                                catch (MatchException v3) {
                                    throw new RuntimeException(v3);
                                }
                            }
                            {
                                if (v1) { /* pseudo: GOTO lbl_1000 */ }
                            }
                            v4 = this.A.a();
                            try {
                                try {
                                    if (!v4) { /* pseudo: GOTO lbl122 */ }
                                }
                                catch (MatchException v5) {
                                    throw new RuntimeException(v5);
                                }
                            }
                            catch (MatchException v6) {
                                try {
                                    throw new RuntimeException(v6);
                                }
                                catch (MatchException v7) {
                                    throw new RuntimeException(v7);
                                }
                            }
lbl_1000:
                            // 2 sources

                            {
                                if (kd_.x.O != null) break block33;
                                return;
                            }
                        }
                        try {
                            v8 = new Object[1];
                            v8[0] = var7_5;
                            v9 = this.a(v8);
                            v10 = this;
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
                            if (v10.L.a() != ax_.Single) break block34;
                        }
                        v13 = this;
                        try {
                            if (!v13.I.a().booleanValue()) break block35;
                            v14 = new hc_(((ClientPlayerEntityAccessor)g3.l.player).getLastYawClient(), ((ClientPlayerEntityAccessor)g3.l.player).getLastPitchClient());
                            break block36;
                        }
                        catch (MatchException v15) {
                            throw new RuntimeException(v15);
                        }
                    }
                    v14 = kd_.x.O;
                    break block36;
                }
                v16 = new Object[2];
                v16[1] = var11_8;
                v16[0] = g3.l.player.getEyePosition();
                v14 = hd_.a(v16);
            }
            v17 = new Object[4];
            v17[3] = false;
            v17[2] = var5_4;
            v17[1] = v14;
            v17[0] = v9;
            var14_10 = s_.a(v17);
            try {
                if (var14_10 == null) return;
            }
            catch (MatchException v18) {
                throw new RuntimeException(v18);
            }
            try {
                try {
                    if (var14_10 instanceof EntityHitResult == false) return;
                }
                catch (MatchException v19) {
                    throw new RuntimeException(v19);
                }
                v20 = var14_10;
            }
            catch (MatchException v21) {
                throw new RuntimeException(v21);
            }
            try {
                if (((EntityHitResult)v20).getEntity() == null) {
                    return;
                }
            }
            catch (MatchException v22) {
                throw new RuntimeException(v22);
            }
            var10_6 = ((EntityHitResult)var14_10).getEntity();
            try {
                break block37;
lbl122:
                // 1 sources

                v23 = new Object[1];
                v23[0] = var7_5;
                v24 = new Object[1];
                v24[0] = var7_5;
                cfr_temp_0 = var12_9 - this.a(v23) * this.a(v24);
                v25 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
            }
            catch (MatchException v26) {
                throw new RuntimeException(v26);
            }
            try {
                if (v25 > 0) {
                    return;
                }
            }
            catch (MatchException v27) {
                throw new RuntimeException(v27);
            }
        }
        var1_1.add(Pair.of(var10_6, var11_8));
    }

    private /* synthetic */ boolean lambda$onInteract$0(Pair pair) {
        long l = cb ^ 0x73CBD1ABF1E8L;
        long l10 = l ^ 0x22848E9F4085L;
        Object[] objectArray = new Object[2];
        objectArray[1] = (Entity)pair.getFirst();
        objectArray[0] = l10;
        return this.g(objectArray);
    }

    private /* synthetic */ Boolean lambda$onRotate$5(hc_ hc_2) {
        long l = cb ^ 0x67602740E18DL;
        long l10 = l ^ 0x66ED0A39DB51L;
        Object[] objectArray = new Object[4];
        objectArray[3] = (boolean)this.A.a();
        objectArray[2] = l10;
        objectArray[1] = hc_2;
        objectArray[0] = this.b(new Object[0]);
        return s_.a(objectArray) instanceof EntityHitResult;
    }

    private /* synthetic */ Boolean lambda$onRotate$4(Pair pair) {
        double d;
        block2: {
            block3: {
                long l = cb ^ 0x21F8E17AC136L;
                long l10 = l ^ 0x285CB7199392L;
                Module[] moduleArray = g3.a();
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l10;
                    double d9 = g3.l.player.getEyePosition().distanceToSqr((Vec3)pair.getSecond()) - this.a(objectArray) * this.a(objectArray2);
                    d = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
                    if (moduleArray != null) break block2;
                    if (d <= 0) break block3;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                d = 1.0;
                break block2;
            }
            d = 0.0;
        }
        return (boolean)d;
    }

    private /* synthetic */ Boolean lambda$onRotate$3(Pair pair) {
        boolean bl;
        long l = cb ^ 0x658F9E6FCAC9L;
        try {
            bl = pair.getFirst() != this.ai;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    private /* synthetic */ Boolean lambda$onRotate$2(Pair pair) {
        boolean bl;
        block2: {
            block3: {
                long l = cb ^ 0xA6558949A30L;
                long l10 = l ^ 0x5B2A07A02B5DL;
                Module[] moduleArray = g3.a();
                try {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = (Entity)pair.getFirst();
                    objectArray[0] = l10;
                    bl = this.g(objectArray);
                    if (moduleArray != null) break block2;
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
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ Boolean lambda$onRotate$1(Pair pair) {
        boolean bl;
        block5: {
            long l = cb ^ 0x55E428146F7BL;
            Module[] moduleArray = g3.a();
            try {
                bl = pair.getFirst() instanceof LivingEntity;
                if (moduleArray != null) return bl;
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
                if (!bl) break block5;
            }
            bl = ((LivingEntity)pair.getFirst()).isDeadOrDying();
            return bl;
        }
        bl = true;
        return bl;
    }

    private static /* synthetic */ boolean lambda$onRotate$0(Entity entity, Pair pair) {
        boolean bl;
        long l = cb ^ 0x7CF5A2D8F976L;
        try {
            bl = pair.getFirst() == entity;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    static {
        long l = cb ^ 0x6B989D779E74L;
        gb = new HashMap(13);
        g3.b(null);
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

