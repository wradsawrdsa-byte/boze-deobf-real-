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
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.bb_;
import dev.boze.client.bc_;
import dev.boze.client.bd_;
import dev.boze.client.dK;
import dev.boze.client.dx_;
import dev.boze.client.f4;
import dev.boze.client.fV;
import dev.boze.client.fY;
import dev.boze.client.gT;
import dev.boze.client.hc_;
import dev.boze.client.hd_;
import dev.boze.client.j_;
import dev.boze.client.lc_;
import dev.boze.client.nL;
import dev.boze.client.qX;
import dev.boze.client.qs_;
import dev.boze.client.qx_;
import dev.boze.client.r1;
import dev.boze.client.rH;
import dev.boze.client.rt_;
import dev.boze.client.rv_;
import dev.boze.client.s_;
import dev.boze.client.t3;
import dev.boze.client.uX;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lP
extends Module
implements j_ {
    public static final lP x;
    public final BooleanOption y;
    public final rt_ z;
    private final FloatOption A;
    private final qX B;
    private final rH C;
    private final ModeOption D;
    private final BooleanOption E;
    private final BooleanOption F;
    private final BooleanOption G;
    private final ModeOption H;
    private final IntOption I;
    private final ModeOption J;
    private final DoubleOption K;
    private final DoubleOption L;
    private final BooleanOption M;
    private final DoubleOption N;
    private final rv_ O;
    private final rv_ P;
    private final BooleanOption Q;
    private final BooleanOption R;
    private final IntOption S;
    private final ModeOption T;
    private final BooleanOption U;
    private final DoubleOption V;
    private final BooleanOption W;
    private final BooleanOption X;
    private final uX Y;
    private Entity Z;
    private final Comparator aa;
    private final Timer ab;
    private final Timer ac;
    private final Timer ad;
    private static final long bb;
    private static final Map fb;

    public lP() {
        long l;
        long l10 = l = bb ^ 0x2D3D64D9E820L;
        long l11 = l10 ^ 0x5ACF3C2BC1BBL;
        long l12 = l10 ^ 0x38CFA50E9ED3L;
        int n = (int)(l12 >>> 32);
        int n10 = (int)(l12 << 32 >>> 48);
        int n11 = (int)(l12 << 48 >>> 48);
        long l13 = l10 ^ 0x1A8FD8ECB627L;
        long l14 = l10 ^ 0x5840AE359988L;
        super("AimAssist", "Assists your aim", ModuleCategory.Legit, l14);
        this.y = new BooleanOption("Render", true, "Render target");
        this.z = new rt_(l11, "Color", qx_.l, "Color for target", (Option)this.y);
        this.A = new FloatOption("Fade", 0.0f, -1.0f, 1.0f, n, 0.05f, "Fade out render\nPositive for upwards\nNegative for downwards\n", (short)n10, this.y, n11);
        this.B = new qX();
        this.C = new rH("Gun", "Gun item");
        this.D = new ModeOption("AimPoint", bb_.Angle, "Aim point to use");
        this.E = new BooleanOption("UseGhostRot", true, "Use ghost rotation algorithm\nThis will use the PointScale, Tracking, and Noise options from GhostRotations, but Min/Max Speed from here");
        this.F = new BooleanOption("StopOverTarget", false, "Stop assisting when looking at target\nNote: If you are using AimAssist as an AimBot (high speed), having this on will make it look unnatural");
        this.G = new BooleanOption("OnlyWeapon", false, "Only assist when holding weapon");
        this.H = new ModeOption("OnlyWhen", dK.Clicking, "When to activate\n - Off: Always active\n - Clicking: Active for a period after clicking\n - Holding: Only active while holding");
        this.I = new IntOption("Ticks", 5, 1, 40, 1, "Ticks to assist for after clicking", () -> {
            long l = bb ^ 0x6457B2605BD7L;
            boolean bl = this.H.a() == dK.Clicking;
            return bl;
        });
        this.J = new ModeOption("GunMode", bc_.Off, "Aim assist for gun mini-games\n - Off: Disable gun mode\n - LeftClick: Enable gun mode, assume left click for OnlyWhen\n - RightClick: Enable gun mode, assume right click for OnlyWhen\nSet item for OnlyWeapon: .set aimassist gun <item name>\n");
        this.K = new DoubleOption("Range", 3.0, 1.0, 7.0, 0.1, "Range to target within", () -> {
            long l = bb ^ 0x6F74AEC84A03L;
            boolean bl = this.J.a() == bc_.Off;
            return bl;
        });
        this.L = new DoubleOption("GunRange", 100.0, 1.0, 300.0, 1.0, "Range to target within", () -> {
            long l = bb ^ 0x43C972A5F6B3L;
            boolean bl = this.J.a() != bc_.Off;
            return bl;
        });
        this.M = new BooleanOption("ThroughWalls", false, "Target through walls");
        this.N = new DoubleOption("BoxScale", 0.95, 0.1, 1.0, 0.01, "Scale of the box to target within\nLower value = smaller effective hitbox to aim at\n");
        this.O = new rv_("Speed", new double[]{1.0, 2.0}, 0.1, 20.0, 0.1, "Aim assist speed");
        this.P = new rv_("Delta", new double[]{0.0, 5.0}, 0.0, 10.0, 0.1, "Mouse delta change per poll limits\nWon't assist if delta below min\nWill limit assists to max\nMin: 0 is recommended to avoid fast jitters\n");
        this.Q = new BooleanOption("DontResist", false, "Don't resist mouse movement in opposite directions");
        this.R = new BooleanOption("Vertical", true, "Assist vertical rotation\nThis may increase your chance of getting flagged");
        this.S = new IntOption("FOV", 180, 1, 180, 1, "Maximum FOV to target within");
        this.T = new ModeOption("Priority", bd_.Distance, "The priority to target enemies with");
        this.U = new BooleanOption("Sticky", false, "Stick to the same target when possible");
        this.V = new DoubleOption("Timeout", 0.0, 0.0, 10.0, 0.1, "Seconds to keep the sticky target after it leaves Range before switching\n0.0 = drop it as soon as it leaves range\nRange only: a target that dies or leaves visual range is dropped immediately\n", l13, this.U);
        this.W = new BooleanOption("DisableOnDeath", true, "Disable when you die");
        this.X = new BooleanOption("DisableOnTP", true, "Disable when you get teleported");
        this.Y = new uX();
        this.aa = Comparator.comparing(entity -> {
            long l = bb ^ 0x319FF120CF50L;
            long l10 = l ^ 0x3C45EBC5D5C3L;
            int n = nL.m();
            int n10 = this.U.a().booleanValue();
            if (n != 0) {
                block21: {
                    try {
                        if (n10 == 0) break block21;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (entity == this.Z) {
                        return 0.0;
                    }
                }
                n10 = ((bd_)this.T.a()).ordinal();
            }
            switch (n10) {
                case 0: {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l10;
                    objectArray[0] = entity.getBoundingBox().inflate(entity.getPickRadius());
                    return lP.l.player.getEyePosition().distanceToSqr(t3.b(objectArray));
                }
                case 2: {
                    Entity entity2 = entity;
                    if (n == 0) return ((LivingEntity)entity2).getHealth();
                    try {
                        if (!(entity2 instanceof LivingEntity)) return 0.0;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    entity2 = entity;
                    return ((LivingEntity)entity2).getHealth();
                }
                case 1: {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l10;
                    objectArray[0] = entity.getBoundingBox();
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = t3.b(objectArray);
                    objectArray2[0] = lP.l.player.getEyePosition();
                    return hd_.a(objectArray2).c(new Object[]{StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)8914838597534297928L, (long)l)});
                }
            }
            return 0.0;
        });
        this.ab = new Timer();
        this.ac = new Timer();
        this.ad = new Timer();
        this.B.b(new Object[]{this.y});
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = bb ^ l) ^ 0x3EAA7E87459EL;
        CallSite callSite = StringDecryptor.a("r", (long)1635129351792878753L, (long)l);
        int n = this.U.a().booleanValue();
        if (callSite != false) {
            try {
                if (n == 0) return 0 != 0;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            double d = this.V.a(new Object[0]) - 0.0;
            n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        CallSite callSite2 = callSite;
        if (l >= 0L) {
            if (callSite2 != false) {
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
                objectArray2[1] = this.V.a(new Object[0]) * 1000.0;
                objectArray2[0] = l10;
                n = this.ad.a(objectArray2) ? 1 : 0;
            }
            callSite2 = callSite;
        }
        if (callSite2 == false) return n != 0;
        if (n != 0) return 0 != 0;
        return 1 != 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=44)
    public void a(f4 f42) {
        CallSite callSite;
        block122: {
            Pair pair;
            long l;
            long l10;
            block120: {
                double d;
                block119: {
                    Object object;
                    Object object2;
                    hc_ hc_2;
                    long l11;
                    long l12;
                    long l13;
                    long l14;
                    long l15;
                    long l16;
                    long l17;
                    block117: {
                        long l18;
                        block115: {
                            long l19;
                            block116: {
                                boolean bl;
                                block114: {
                                    long l20;
                                    block112: {
                                        long l21 = l17 = bb ^ 0x37BF22B7836EL;
                                        l16 = l21 ^ 0x4633A572AB6L;
                                        long l22 = l21 ^ 0x6948BA6EFF12L;
                                        l18 = l21 ^ 0x770943481513L;
                                        l15 = l21 ^ 0x50094BED3F17L;
                                        l14 = l21 ^ 0x448352D092F1L;
                                        l13 = l21 ^ 0x14D187C78451L;
                                        l12 = l21 ^ 0x6440222136CDL;
                                        l10 = l21 ^ 0x65C00B85B2BCL;
                                        l = l21 ^ 0x5BBA2BB6C993L;
                                        l19 = l21 ^ 0x2AD5297F656FL;
                                        l20 = l21 ^ 0xC4A534A157FL;
                                        l11 = l21 ^ 0x54208F836499L;
                                        int n = nL.m();
                                        Object[] objectArray = new Object[1];
                                        objectArray[0] = l22;
                                        try {
                                            if (!r1.a(objectArray)) return;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        if (f42.a(new Object[0])) {
                                            return;
                                        }
                                        try {
                                            if (lP.l.gui.screen() == null) break block112;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        if (!(lP.l.gui.screen() instanceof wo)) {
                                            return;
                                        }
                                    }
                                    if (this.G.a().booleanValue()) {
                                        block113: {
                                            try {
                                                if (this.J.a() == bc_.Off) break block113;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            Object[] objectArray = new Object[1];
                                            objectArray[0] = l20;
                                            if (lP.l.player.getMainHandItem().getItem() != this.C.b(objectArray)) {
                                                return;
                                            }
                                            break block114;
                                        }
                                        try {
                                            if (lP.l.player.getMainHandItem().is(ItemTags.SWORDS)) break block114;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        if (!(lP.l.player.getMainHandItem().getItem() instanceof AxeItem || lP.l.player.getMainHandItem().getItem() instanceof TridentItem || lP.l.player.getMainHandItem().getItem() instanceof MaceItem)) {
                                            return;
                                        }
                                    }
                                }
                                try {
                                    if (this.H.a() == dK.Off) break block115;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                boolean bl2 = bl = this.J.a() == bc_.RightClick ? lP.l.options.keyUse.isDown() : lP.l.options.keyAttack.isDown();
                                if (this.H.a() == dK.Holding) {
                                    try {
                                        if (!bl) {
                                            return;
                                        }
                                        break block115;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                }
                                try {
                                    if (!bl) break block116;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                this.ab.a(new Object[0]);
                            }
                            Object[] objectArray = new Object[2];
                            objectArray[1] = (double)(this.I.a(new Object[0]) * 50);
                            objectArray[0] = l19;
                            if (this.ab.a(objectArray)) {
                                return;
                            }
                        }
                        hc_2 = new hc_(lP.l.player);
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l18;
                        callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)3965457901274555743L, (long)l17);
                        if (callSite == null) {
                            return;
                        }
                        if (this.F.a().booleanValue()) {
                            object2 = lP.l.hitResult;
                            try {
                                if (!(object2 instanceof EntityHitResult)) break block117;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            object = (EntityHitResult)object2;
                            try {
                                if (((EntityHitResult)object).getEntity() == callSite) {
                                    return;
                                }
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                        }
                    }
                    object = ((Entity)((Object)callSite)).getBoundingBox().inflate(((Entity)((Object)callSite)).getPickRadius()).deflate(1.0 - this.N.a(new Object[0]));
                    Object[] objectArray = new Object[4];
                    objectArray[3] = l15;
                    objectArray[2] = hc_2;
                    objectArray[1] = callSite;
                    objectArray[0] = object;
                    object2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)3987628302504318424L, (long)l17);
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = object2;
                    objectArray2[0] = lP.l.player.getEyePosition();
                    hc_ hc_3 = hd_.a(objectArray2);
                    try {
                        Object[] objectArray3 = new Object[]{hc_2};
                        if ((double)hc_3.c(objectArray3) > (double)this.S.a(new Object[0]).intValue() * 1.417) {
                            return;
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray4 = new Object[3];
                    objectArray4[2] = this.O.a();
                    objectArray4[1] = l14;
                    objectArray4[0] = hc_3;
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l13;
                    hc_ hc_4 = hc_2.e(objectArray4).b(objectArray5);
                    hc_ hc_5 = hc_4.h(new Object[]{hc_2});
                    Object[] objectArray6 = new Object[2];
                    objectArray6[1] = hc_5;
                    objectArray6[0] = l12;
                    Pair[] pairArray = hc_.a(objectArray6);
                    pair = pairArray[0];
                    for (Pair pair2 : pairArray) {
                        Double d9;
                        block123: {
                            block118: {
                                Enum enum_;
                                try {
                                    enum_ = this.J.a();
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (enum_ == bc_.Off) break block118;
                                d9 = this.L.a(new Object[0]);
                                break block123;
                            }
                            d9 = this.K.a(new Object[0]);
                        }
                        Object[] objectArray7 = new Object[3];
                        objectArray7[2] = pair2;
                        objectArray7[1] = hc_2;
                        objectArray7[0] = l11;
                        Object[] objectArray8 = new Object[4];
                        objectArray8[3] = (boolean)this.M.a();
                        objectArray8[2] = l16;
                        objectArray8[1] = hc_.l(objectArray7);
                        objectArray8[0] = (double)d9;
                        if (s_.a(objectArray8) == null) continue;
                        pair = pair2;
                        break;
                    }
                    Object[] objectArray9 = new Object[1];
                    objectArray9[0] = l10;
                    Object[] objectArray10 = new Object[1];
                    objectArray10[0] = l10;
                    d = Mth.clamp((Double)pair.getFirst(), -this.P.c(objectArray9) * 10.0, this.P.c(objectArray10) * 10.0);
                    try {
                        if (!this.Q.a().booleanValue()) break block119;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    double d10 = f42.d * d - 0.0;
                    double d11 = d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
                    if (d11 < 0) break block120;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                if (Math.abs(d) >= this.P.b(objectArray) * 10.0) {
                    f42.d += d;
                    f42.b(new Object[]{true});
                }
            }
            if (this.R.a().booleanValue()) {
                double d;
                block121: {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    Object[] objectArray11 = new Object[1];
                    objectArray11[0] = l10;
                    d = Mth.clamp((Double)pair.getSecond(), -this.P.c(objectArray) * 10.0, this.P.c(objectArray11) * 10.0);
                    try {
                        if (!this.Q.a().booleanValue()) break block121;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    double d12 = f42.e * d - 0.0;
                    double d13 = d12 == 0.0 ? 0 : (d12 > 0.0 ? 1 : -1);
                    if (d13 < 0) break block122;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                if (Math.abs(d) >= this.P.b(objectArray) * 10.0) {
                    f42.e += d;
                    f42.b(new Object[]{true});
                }
            }
        }
        this.Z = callSite;
        this.ac.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x460BEEF122CEL;
        CallSite callSite = StringDecryptor.a("r", (long)-5957126528088582914L, (long)l);
        Object object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-5915870765862255493L, (long)l);
        if (callSite == false) {
            try {
                if (object == false) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            object = this.y.a();
        }
        if (callSite == false) {
            try {
                if (object == false) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            lP lP2 = this;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            object = lP2.B.a(objectArray2);
        }
        if (object == false) return false;
        lP lP3 = this;
        if (callSite == false) {
            try {
                if (lP3.Z == null) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            lP3 = this;
        }
        boolean bl = lP3.z.a((Object[])new Object[0]).b instanceof qs_;
        if (callSite != false) return bl;
        if (bl) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x4905FFD882D5L;
        CallSite callSite = StringDecryptor.a("r", (long)958993982456657125L, (long)l);
        Object object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)1008126749063521376L, (long)l);
        if (callSite == false) {
            try {
                if (object == false) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            object = this.y.a();
        }
        if (callSite == false) {
            try {
                if (object == false) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            lP lP2 = this;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            object = lP2.B.a(objectArray2);
        }
        if (object == false) return false;
        lP lP3 = this;
        if (callSite == false) {
            try {
                if (lP3.Z == null) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            lP3 = this;
        }
        boolean bl = lP3.z.a((Object[])new Object[0]).b instanceof qs_;
        if (callSite != false) return bl;
        if (!bl) return false;
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gT gT2) {
        block19: {
            long l;
            long l10 = l = bb ^ 0x15A1B68DEE5EL;
            long l11 = l10 ^ 0x4B70D595F5D2L;
            long l12 = l10 ^ 0x8CBBD45085FL;
            int n = nL.l();
            lP lP2 = this;
            if (n == 0) {
                try {
                    if (!lP2.y.a().booleanValue()) break block19;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                lP2 = this;
            }
            if (n == 0) {
                try {
                    if (lP2.Z == null) break block19;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                lP2 = this;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = 2500.0;
            objectArray[0] = l12;
            if (!lP2.ac.a(objectArray)) {
                AABB aABB;
                double d = Mth.lerp((double)gT2.e, this.Z.xOld, this.Z.getX()) - this.Z.getX();
                double d9 = Mth.lerp((double)gT2.e, this.Z.yOld, this.Z.getY()) - this.Z.getY();
                double d10 = Mth.lerp((double)gT2.e, this.Z.zOld, this.Z.getZ()) - this.Z.getZ();
                AABB aABB2 = aABB = this.Z.getBoundingBox();
                if (n == 0) {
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
                Object[] objectArray2 = new Object[7];
                objectArray2[6] = 0;
                objectArray2[5] = Float.valueOf(this.A.a(new Object[0]).floatValue());
                objectArray2[4] = dx_.Full;
                objectArray2[3] = this.z.a(new Object[0]);
                objectArray2[2] = l11;
                objectArray2[1] = aABB3;
                objectArray2[0] = gT2;
                this.B.k(objectArray2);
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
    public void a(fY fY2) {
        block10: {
            long l = bb ^ 0x5C136955063L;
            long l10 = l ^ 0x1E7EE33DE162L;
            int n = nL.m();
            boolean bl = fY2.d instanceof DeathScreen;
            if (n != 0) {
                try {
                    if (!bl) break block10;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                lP lP2 = this;
                bl = lP2.W.a();
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                this.m(objectArray);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fV fV2) {
        long l;
        long l10 = l = bb ^ 0x69A4799E2CE8L;
        long l11 = l10 ^ 0x721BAC369DE9L;
        long l12 = l10 ^ 0x3753E1475094L;
        Packet packet = fV2.c;
        int n = nL.l();
        Packet packet2 = packet;
        if (n == 0) {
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
        int n10 = this.X.a().booleanValue();
        if (n == 0) {
            try {
                if (n10 == 0) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            n10 = r1.a(objectArray) ? 1 : 0;
        }
        if (n == 0) {
            try {
                if (n10 == 0) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            n10 = clientboundPlayerPositionPacket.relatives().contains((Object)Relative.X) ? 1 : 0;
        }
        if (n == 0) {
            try {
                if (n10 == 0) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            double d = lP.l.player.position().distanceTo(clientboundPlayerPositionPacket.change().position()) - lc_.x.I.a(new Object[0]);
            n10 = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        if (n10 <= 0) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        this.m(objectArray);
    }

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

    // removed duplicate method

    static {
        bb = 3000443056228L;
        fb = new HashMap(13);
        x = new lP();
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

