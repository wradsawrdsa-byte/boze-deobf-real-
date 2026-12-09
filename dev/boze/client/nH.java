/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.c_;
import dev.boze.client.di_;
import dev.boze.client.dx_;
import dev.boze.client.gR;
import dev.boze.client.gS;
import dev.boze.client.gT;
import dev.boze.client.j_;
import dev.boze.client.nJ;
import dev.boze.client.qX;
import dev.boze.client.qj_;
import dev.boze.client.qq_;
import dev.boze.client.qs_;
import dev.boze.client.qt_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.qy_;
import dev.boze.client.qz_;
import dev.boze.client.rt_;
import dev.boze.client.rx_;
import dev.boze.client.t2;
import dev.boze.client.tV;
import dev.boze.client.uU;
import dev.boze.client.uW;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.EyeOfEnder;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.entity.vehicle.VehicleEntity;
import net.minecraft.world.phys.AABB;
import org.joml.Vector3d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class nH
extends Module
implements j_ {
    public static final nH x;
    private final ModeOption y;
    private final BooleanOption z;
    private final IntOption A;
    private final FloatOption B;
    private final FloatOption C;
    private final qX D;
    private final BooleanOption E;
    private final FloatOption F;
    private final FloatOption G;
    private final BooleanOption H;
    private final FloatOption I;
    private final BooleanOption J;
    private final BooleanOption K;
    private final BooleanOption L;
    private final BooleanOption M;
    private final BooleanOption N;
    private final BooleanOption O;
    private final BooleanOption P;
    private final BooleanOption Q;
    private final BooleanOption R;
    private final BooleanOption S;
    private final BooleanOption T;
    private final BooleanOption U;
    private final BooleanOption V;
    private final BooleanOption W;
    private final BooleanOption X;
    private final rx_ Y;
    private final rt_ Z;
    private final rt_ aa;
    private final rt_ ab;
    private final rt_ ac;
    private final rt_ ad;
    private final rt_ ae;
    private final rt_ af;
    private final rt_ ag;
    private final rt_ ah;
    private final rt_ ai;
    private final rt_ aj;
    private final rt_ ak;
    private boolean al;
    private boolean am;
    private final qt_ an;
    private final Vector3d ao;
    private final Vector3d ap;
    private final Vector3d aq;
    private int ar;
    private static final long bb;
    private static final Map fb;

    public nH() {
        long l;
        long l10 = l = bb ^ 0x6D7E1A3C5F1AL;
        long l11 = l10 ^ 0x13134BCFBDDBL;
        int n = (int)(l11 >>> 32);
        int n10 = (int)(l11 << 32 >>> 48);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x739C40F4BA80L;
        super("ESP", "Draws boxes around entities", ModuleCategory.Render, l12);
        this.y = new ModeOption("Mode", c_.Complex, "Mode for drawing boxes");
        this.z = new BooleanOption("HideOuterLayer", false, "Hide outer skin layer for players", () -> {
            long l = bb ^ 0x5F23E89EB3D6L;
            boolean bl = this.y.a() == c_.Complex;
            return bl;
        });
        this.A = new IntOption("Range", 250, 10, 500, 10, "Maximum render distance");
        this.B = new FloatOption("Animate", 0.1f, 0.0f, 1.0f, 0.01f, "Opacity animation range (0 = no animation, 1 = animate entire range)\nRange has to be lower than render distance for this to function\n");
        this.C = new FloatOption("Fade", 0.0f, -1.0f, 1.0f, 0.05f, "Fade out render\nPositive for upwards\nNegative for downwards\n", () -> {
            long l = bb ^ 0x2EBA4D697C10L;
            boolean bl = this.y.a() == c_.Simple;
            return bl;
        });
        this.D = new qX();
        this.E = new BooleanOption("Glint", false, "Render enchantment glint overlay on entities", () -> {
            long l = bb ^ 0x720D803F2AEEL;
            long l10 = l ^ 0x22E7E778870FL;
            int n = di_.b();
            nH nH2 = this;
            if (n == 0) {
                try {
                    if (nH2.y.a() != c_.Complex) return false;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                nH2 = this;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            boolean bl = nH2.D.a(objectArray);
            if (n != 0) return bl;
            if (!bl) return false;
            return true;
        });
        this.F = new FloatOption("Scale", 0.25f, 0.01f, 1.0f, n, 0.01f, "Glint texture tiling scale", (short)n10, this.E, n11);
        this.G = new FloatOption("Speed", 1.0f, 0.1f, 5.0f, n, 0.1f, "Glint scroll speed multiplier", (short)n10, this.E, n11);
        this.H = new BooleanOption("Pulse", false, "Brighten/darken entity color when damaged\nOnly works on static/changing colors\nWon't apply to entities with gradient colors\n");
        this.I = new FloatOption("Intensity", 0.5f, -1.0f, 1.0f, n, 0.05f, "Positive brightens toward white, negative darkens toward black", (short)n10, this.H, n11);
        this.J = new BooleanOption("Custom", false, "Manually pick which entities to box by type instead of the group toggles\n'.set esp entities add <entity>' - Add an entity\n'.set esp entities del <entity>' - Remove an entity\n'.set esp entities list' - List entities\n'.set esp entities clear' - Clear entities\n");
        this.K = new BooleanOption("Players", true, "Apply ESP to players", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x468D13DAA450L;
                    int n = di_.b();
                    bl = this.J.a();
                    if (n != 0) break block2;
                    if (bl) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.L = new BooleanOption("Self", false, "Apply ESP to yourself", () -> {
            long l = bb ^ 0x5366BC3EAABDL;
            long l10 = l ^ 0x7FECBAF1D587L;
            int n = di_.b();
            boolean bl = this.J.a();
            if (n != 0) return bl;
            try {
                if (!bl) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-8467278507820546574L, (long)l);
            if (callSite != false) return true;
            return false;
        });
        this.M = new BooleanOption("Friends", true, "Apply ESP to friends", () -> {
            long l = bb ^ 0x736B8A5A9AC0L;
            long l10 = l ^ 0x5FE18C95E5FAL;
            int n = di_.c();
            boolean bl = this.J.a();
            if (n == 0) return bl;
            try {
                if (!bl) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-5043170655631395441L, (long)l);
            if (callSite != false) return true;
            return false;
        });
        this.N = new BooleanOption("Targets", true, "Apply ESP to targets", () -> {
            long l = bb ^ 0x381BB88EB634L;
            long l10 = l ^ 0x1491BE41C90EL;
            int n = di_.c();
            boolean bl = this.J.a();
            if (n == 0) return bl;
            try {
                if (!bl) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-7568505392293045893L, (long)l);
            if (callSite != false) return true;
            return false;
        });
        this.O = new BooleanOption("Animals", false, "Apply ESP to animals", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x5A9216C9133BL;
                    int n = di_.b();
                    bl = this.J.a();
                    if (n != 0) break block2;
                    if (bl) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.P = new BooleanOption("Monsters", false, "Apply ESP to monsters", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x7B475EC6876DL;
                    int n = di_.b();
                    bl = this.J.a();
                    if (n != 0) break block2;
                    if (bl) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.Q = new BooleanOption("Crystals", false, "Apply ESP to crystals", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x41410ACDB1C6L;
                    int n = di_.b();
                    bl = this.J.a();
                    if (n != 0) break block2;
                    if (bl) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.R = new BooleanOption("Items", false, "Apply ESP to items", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x6259CC733E57L;
                    int n = di_.c();
                    bl = this.J.a();
                    if (n == 0) break block2;
                    if (bl) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.S = new BooleanOption("Vehicles", false, "Apply ESP to vehicles", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x3094620DA474L;
                    int n = di_.b();
                    bl = this.J.a();
                    if (n != 0) break block2;
                    if (bl) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.T = new BooleanOption("ArmorStands", false, "Apply ESP to armor stands", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x5DB1CDCDDADL;
                    int n = di_.c();
                    bl = this.J.a();
                    if (n == 0) break block2;
                    if (bl) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.U = new BooleanOption("ItemFrames", false, "Apply ESP to item frames", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x54E1B951BB9AL;
                    int n = di_.b();
                    bl = this.J.a();
                    if (n != 0) break block2;
                    if (bl) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.V = new BooleanOption("Pearls", false, "Apply ESP to pearls", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x3EA9088EC893L;
                    int n = di_.b();
                    bl = this.J.a();
                    if (n != 0) break block2;
                    if (bl) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.W = new BooleanOption("EndEyes", false, "Apply ESP to EndEyes", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x8ADB800EE66L;
                    int n = di_.b();
                    bl = this.J.a();
                    if (n != 0) break block2;
                    if (bl) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.X = new BooleanOption("Invisibles", true, "Apply ESP to invisible entities");
        this.Y = new rx_("Entities", "Entities to box").a(new Object[]{nH::a});
        this.Z = new rt_("Player", qx_.r, "Color for player boxes", this.K::a);
        this.aa = new rt_("Friend", qx_.s, "Color for friend boxes", this.M::a);
        this.ab = new rt_("Target", qx_.t, "Color for target boxes", this.N::a);
        this.ac = new rt_("Animal", qx_.u, "Color for animal boxes", this.O::a);
        this.ad = new rt_("Monster", qx_.t, "Color for monster boxes", this.P::a);
        this.ae = new rt_("Crystal", qx_.v, "Color for crystal boxes", this.Q::a);
        this.af = new rt_("Item", qx_.i, "Color for item boxes", this.R::a);
        this.ag = new rt_("Vehicle", qx_.i, "Color for vehicle boxes", this.S::a);
        this.ah = new rt_("ArmorStand", qx_.i, "Color for armor stand boxes", this.T::a);
        this.ai = new rt_("ItemFrame", qx_.i, "Color for item frame boxes", this.U::a);
        this.aj = new rt_("Pearl", qx_.i, "Color for pearl boxes", this.V::a);
        this.ak = new rt_("EndEye", qx_.i, "Color for EndEye boxes", this.W::a);
        this.an = new qt_(255, 255, 255);
        this.ao = new Vector3d();
        this.ap = new Vector3d();
        this.aq = new Vector3d();
        this.D.a(new Object[]{() -> {
            long l = bb ^ 0x7773C1AC395CL;
            boolean bl = this.y.a() != c_.Flat;
            return bl;
        }});
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private qq_ a(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        qq_ qq_2 = (qq_)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = (l = bb ^ l) ^ 0x147D49C86123L;
        CallSite callSite = StringDecryptor.a("r", (long)-2805280301132577459L, (long)l);
        try {
            if (this.H.a() == false) return qq_2;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (qq_2 instanceof qs_) {
            return qq_2;
        }
        if (!(entity instanceof LivingEntity)) return qq_2;
        LivingEntity livingEntity = (LivingEntity)entity;
        try {
            if (livingEntity.hurtTime <= 0) {
                return qq_2;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        float f = (float)livingEntity.hurtTime / 10.0f * this.I.a(new Object[0]).floatValue();
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        qt_ qt_2 = qq_2.a(objectArray2);
        if (f >= 0.0f) {
            this.an.d = (int)((float)qt_2.d + (float)(255 - qt_2.d) * f);
            this.an.e = (int)((float)qt_2.e + (float)(255 - qt_2.e) * f);
            this.an.f = (int)((float)qt_2.f + (float)(255 - qt_2.f) * f);
            return this.an;
        }
        this.an.d = Math.max(0, (int)((float)qt_2.d * (1.0f + f)));
        this.an.e = Math.max(0, (int)((float)qt_2.e * (1.0f + f)));
        this.an.f = Math.max(0, (int)((float)qt_2.f * (1.0f + f)));
        return this.an;
    }

    @Override
    public String b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return Integer.toString(this.ar);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gT gT2) {
        boolean bl;
        long l;
        long l10 = l = bb ^ 0x28B00BF34C5EL;
        long l11 = l10 ^ 0x7EFC19E2BC3L;
        long l12 = l10 ^ 0x10A895B722BFL;
        long l13 = l10 ^ 0x5A3907702D47L;
        long l14 = l10 ^ 0xBC8AAFE34E4L;
        long l15 = l10 ^ 0x1F95769896F9L;
        int n = di_.b();
        if (this.y.a() == c_.Flat) {
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        boolean bl2 = bl = this.D.b(objectArray) && this.y.a() == c_.Complex;
        if (bl) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l15;
            this.D.f(objectArray2);
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l13;
            qz_.b(new Object[]{qX.a(objectArray3)});
        }
        this.ar = 0;
        try {
            for (Entity entity : nH.l.level.entitiesForRendering()) {
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = l11;
                objectArray4[0] = entity;
                if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)8027638389195667555L, (long)l) == false) continue;
                Object[] objectArray5 = new Object[4];
                objectArray5[3] = entity;
                objectArray5[2] = Float.valueOf(gT2.e);
                objectArray5[1] = l14;
                objectArray5[0] = gT2;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)8035733878739769889L, (long)l);
                ++this.ar;
            }
            if (!bl) return;
        }
        catch (Throwable throwable) {
            if (!bl) throw throwable;
            qz_.b(new Object[]{null});
            throw throwable;
        }
        qz_.b(new Object[]{null});
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(gS gS2) {
        long l;
        long l10;
        int n;
        int n10;
        int n11;
        long l11;
        long l12;
        block14: {
            long l13 = l12 = bb ^ 0x67B1AB62FFB8L;
            l11 = l13 ^ 0x48EE610F9825L;
            long l14 = l13 ^ 0x1B23D094B4E8L;
            n11 = (int)(l14 >>> 32);
            n10 = (int)(l14 << 32 >>> 48);
            n = (int)(l14 << 48 >>> 48);
            l10 = l13 ^ 0x1C5E574C0B2DL;
            l = l13 ^ 0x717314F05533L;
            int n12 = di_.b();
            nH nH2 = this;
            if (nH2.y.a() == c_.Flat) break block14;
            return;
        }
        qj_.c(new Object[0]);
        this.ar = 0;
        for (Entity entity : nH.l.level.entitiesForRendering()) {
            nH nH3 = this;
            Entity entity2 = entity;
            Object[] objectArray = new Object[2];
            objectArray[1] = l11;
            objectArray[0] = entity2;
            if (StringDecryptor.a("\u00fd", (Object)nH3, (Object)objectArray, (long)-2557576657869583483L, (long)l12) == false) {
                continue;
            }
            Entity entity3 = entity;
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = (int)((short)n);
            objectArray2[2] = entity3;
            objectArray2[1] = (int)((char)n10);
            objectArray2[0] = n11;
            CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-2538076440652738680L, (long)l12);
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = callSite;
            objectArray3[2] = entity;
            objectArray3[1] = l;
            objectArray3[0] = gS2;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-2353171872708267329L, (long)l12);
            ++this.ar;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        qj_.d(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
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
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        double d10 = (Double)objectArray[3];
        Vector3d vector3d = (Vector3d)objectArray[4];
        Vector3d vector3d2 = (Vector3d)objectArray[5];
        long l10 = (l = bb ^ l) ^ 0x1EFBFE1EE387L;
        CallSite callSite = StringDecryptor.a("r", (long)-7771333816201459590L, (long)l);
        this.aq.set(d, d9, d10);
        CallSite callSite2 = callSite;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = 1.0;
        objectArray2[1] = this.aq;
        objectArray2[0] = l10;
        int n = tV.b(objectArray2);
        if (callSite2 == false) {
            try {
                if (n == 0) {
                    return true;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            double d11 = this.aq.x - vector3d.x;
            n = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
        }
        CallSite callSite3 = callSite2;
        if (l > 0L) {
            if (callSite3 == false) {
                double d12;
                block47: {
                    try {
                        if (n >= 0) break block47;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    vector3d.x = this.aq.x;
                }
                n = (d12 = this.aq.y - vector3d.y) == 0.0 ? 0 : (d12 < 0.0 ? -1 : 1);
            }
            callSite3 = callSite2;
        }
        if (l > 0L) {
            if (callSite3 == false) {
                double d13;
                block48: {
                    try {
                        if (n >= 0) break block48;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    vector3d.y = this.aq.y;
                }
                n = (d13 = this.aq.z - vector3d.z) == 0.0 ? 0 : (d13 < 0.0 ? -1 : 1);
            }
            callSite3 = callSite2;
        }
        if (l > 0L) {
            if (callSite3 == false) {
                double d14;
                block49: {
                    try {
                        if (n >= 0) break block49;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    vector3d.z = this.aq.z;
                }
                n = (d14 = this.aq.x - vector3d2.x) == 0.0 ? 0 : (d14 > 0.0 ? 1 : -1);
            }
            callSite3 = callSite2;
        }
        if (l > 0L) {
            if (callSite3 == false) {
                double d15;
                block50: {
                    try {
                        if (n <= 0) break block50;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    vector3d2.x = this.aq.x;
                }
                n = (d15 = this.aq.y - vector3d2.y) == 0.0 ? 0 : (d15 > 0.0 ? 1 : -1);
            }
            callSite3 = callSite2;
        }
        if (l > 0L) {
            if (callSite3 == false) {
                double d16;
                block51: {
                    try {
                        if (n <= 0) break block51;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    vector3d2.y = this.aq.y;
                }
                n = (d16 = this.aq.z - vector3d2.z) == 0.0 ? 0 : (d16 > 0.0 ? 1 : -1);
            }
            callSite3 = callSite2;
        }
        if (callSite3 != false) return n != 0;
        try {
            if (n <= 0) return 0 != 0;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        vector3d2.z = this.aq.z;
        return 0 != 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean a(EntityType entityType) {
        long l;
        long l10 = l = bb ^ 0x270B0319CAADL;
        long l11 = l10 ^ 0x663D55A72CD2L;
        long l12 = l10 ^ 0x102438B4E3E5L;
        int n = di_.c();
        EntityType entityType2 = entityType;
        EntityType<Entity> entityType3 = EntityTypes.PLAYER;
        if (n != 0) {
            try {
                if (entityType2 == entityType3) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            entityType2 = entityType;
            entityType3 = EntityTypes.END_CRYSTAL;
        }
        if (n != 0) {
            try {
                if (entityType2 == entityType3) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            entityType2 = entityType;
            entityType3 = EntityTypes.ITEM;
        }
        if (n != 0) {
            try {
                if (entityType2 == entityType3) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            entityType2 = entityType;
            entityType3 = EntityTypes.ARMOR_STAND;
        }
        if (n != 0) {
            try {
                if (entityType2 == entityType3) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            entityType2 = entityType;
            entityType3 = EntityTypes.ITEM_FRAME;
        }
        if (n != 0) {
            try {
                if (entityType2 == entityType3) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            entityType2 = entityType;
            entityType3 = EntityTypes.GLOW_ITEM_FRAME;
        }
        if (n != 0) {
            try {
                if (entityType2 == entityType3) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            entityType2 = entityType;
            entityType3 = EntityTypes.ENDER_PEARL;
        }
        if (n != 0) {
            try {
                if (entityType2 == entityType3) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            entityType2 = entityType;
            entityType3 = EntityTypes.EYE_OF_ENDER;
        }
        if (entityType2 == entityType3) return true;
        boolean bl = uU.e(new Object[]{entityType});
        if (n == 0) return bl;
        try {
            if (bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        boolean bl2 = uU.f(new Object[]{entityType});
        if (bl2) return true;
        Object[] objectArray = new Object[2];
        objectArray[1] = l12;
        objectArray[0] = entityType;
        boolean bl3 = uU.c(objectArray);
        if (bl3) return true;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l11;
        objectArray2[0] = entityType;
        boolean bl4 = uU.d(objectArray2);
        if (bl4) return true;
        return false;
    }

    private boolean d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = bb ^ l) ^ 0x7663A4FF03A4L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = EntityTypes.PLAYER;
        return this.Y.i(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean e(Object[] objectArray) {
        CallSite callSite;
        double d;
        CallSite callSite2;
        long l;
        long l10;
        long l11;
        Entity entity;
        block212: {
            block211: {
                block207: {
                    CallSite callSite3;
                    long l12;
                    long l13;
                    long l14;
                    block202: {
                        block203: {
                            entity = (Entity)objectArray[0];
                            l11 = (Long)objectArray[1];
                            long l15 = l11 = bb ^ l11;
                            l14 = l15 ^ 0xA27E31DE562L;
                            l10 = l15 ^ 0x3D7670E4B3AAL;
                            l13 = l15 ^ 0x34B8C16B4F7EL;
                            l = l15 ^ 0x544A2A1877A1L;
                            l12 = l15 ^ 0x75B6685D1B03L;
                            double d9 = entity.getEyePosition().distanceTo(nH.l.player.getEyePosition());
                            callSite2 = StringDecryptor.a("r", (long)7171034180336828376L, (long)l11);
                            double d10 = d9 - (double)this.A.a(new Object[0]).intValue();
                            d = d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
                            if (callSite2 == false) {
                                try {
                                    if (d > 0) {
                                        return false;
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                d = (double)this.X.a().booleanValue();
                            }
                            if (callSite2 == false) {
                                block201: {
                                    try {
                                        if (d != false) break block201;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    d = (double)entity.isInvisible();
                                    callSite3 = callSite2;
                                    if (l11 < 0L) break block202;
                                    if (callSite3 != false) break block203;
                                    if (d != false) {
                                        return false;
                                    }
                                }
                                d = (double)this.J.a().booleanValue();
                            }
                        }
                        callSite3 = callSite2;
                    }
                    if (l11 >= 0L) {
                        if (callSite3 == false) {
                            block204: {
                                try {
                                    if (d == false) break block204;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                boolean bl = entity instanceof Player;
                                if (callSite2 != false) return bl;
                                if (!bl) {
                                    Object[] objectArray2 = new Object[2];
                                    objectArray2[1] = l12;
                                    objectArray2[0] = entity.getType();
                                    bl = this.Y.i(objectArray2);
                                    return bl;
                                }
                                Player player = (Player)entity;
                                if (l11 >= 0L && entity == nH.l.player) {
                                    CallSite callSite4;
                                    Object object;
                                    block205: {
                                        block206: {
                                            try {
                                                object = this.L.a();
                                                callSite4 = callSite2;
                                                if (l11 <= 0L) break block205;
                                                if (callSite4 != false) break block206;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            if (!object) return false;
                                            Object[] objectArray3 = new Object[2];
                                            objectArray3[1] = l12;
                                            objectArray3[0] = EntityTypes.PLAYER;
                                            object = this.Y.i(objectArray3);
                                        }
                                        callSite4 = callSite2;
                                    }
                                    if (l11 > 0L) {
                                        if (callSite4 == false) {
                                            try {
                                                if (!object) return false;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            object = StringDecryptor.a("\u00fd", (Object)nJ.x, (Object)new Object[0], (long)6990372199181928607L, (long)l11);
                                        }
                                        callSite4 = callSite2;
                                    }
                                    if (callSite4 != false) return object;
                                    try {
                                        if (object) return true;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    boolean bl2 = nH.l.options.getCameraType().isFirstPerson();
                                    if (bl2) return false;
                                    return true;
                                }
                                Object[] objectArray4 = new Object[2];
                                objectArray4[1] = l14;
                                objectArray4[0] = player;
                                Object object = StringDecryptor.a("r", (Object)objectArray4, (long)7138355649441630975L, (long)l11);
                                CallSite callSite5 = callSite2;
                                if (l11 >= 0L) {
                                    if (callSite5 == false) {
                                        try {
                                            if (object != false) {
                                                return false;
                                            }
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        Object[] objectArray5 = new Object[2];
                                        objectArray5[1] = l12;
                                        objectArray5[0] = EntityTypes.PLAYER;
                                        object = this.Y.i(objectArray5);
                                    }
                                    callSite5 = callSite2;
                                }
                                if (l11 > 0L) {
                                    if (callSite5 == false) {
                                        try {
                                            if (object == false) {
                                                return false;
                                            }
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        Object[] objectArray6 = new Object[2];
                                        objectArray6[1] = l13;
                                        objectArray6[0] = entity;
                                        object = StringDecryptor.a("r", (Object)objectArray6, (long)7149654240898291613L, (long)l11);
                                    }
                                    callSite5 = callSite2;
                                }
                                if (l11 > 0L) {
                                    if (callSite5 == false) {
                                        try {
                                            if (object != false) {
                                                return this.M.a();
                                            }
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        object = uW.a(new Object[]{entity});
                                    }
                                    callSite5 = callSite2;
                                }
                                if (callSite5 != false) return (boolean)object;
                                try {
                                    if (object != false) {
                                        return this.N.a();
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                object = true;
                                return (boolean)object;
                            }
                            d = (double)(entity instanceof Player);
                        }
                        callSite3 = callSite2;
                    }
                    if (callSite3 != false) break block211;
                    if (d == false) break block207;
                    Player player = (Player)entity;
                    d = (double)this.K.a().booleanValue();
                    callSite = callSite2;
                    if (l11 < 0L) break block212;
                    if (callSite == false) {
                        block208: {
                            CallSite callSite6;
                            Object object;
                            block209: {
                                block210: {
                                    try {
                                        if (d == false) break block207;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    if (l11 <= 0L || entity != nH.l.player) break block208;
                                    object = this.L.a();
                                    callSite6 = callSite2;
                                    if (l11 <= 0L) break block209;
                                    if (callSite6 != false) break block210;
                                    if (!object) return false;
                                    object = StringDecryptor.a("\u00fd", (Object)nJ.x, (Object)new Object[0], (long)6990372199181928607L, (long)l11);
                                }
                                callSite6 = callSite2;
                            }
                            if (callSite6 != false) return object;
                            try {
                                if (object) return true;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            object = nH.l.options.getCameraType().isFirstPerson();
                            if (callSite2 != false) return object;
                            if (object) return false;
                            return true;
                        }
                        Object[] objectArray7 = new Object[2];
                        objectArray7[1] = l14;
                        objectArray7[0] = player;
                        Object object = StringDecryptor.a("r", (Object)objectArray7, (long)7138355649441630975L, (long)l11);
                        CallSite callSite7 = callSite2;
                        if (l11 >= 0L) {
                            if (callSite7 == false) {
                                try {
                                    if (object != false) {
                                        return false;
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                Object[] objectArray8 = new Object[2];
                                objectArray8[1] = l13;
                                objectArray8[0] = entity;
                                object = StringDecryptor.a("r", (Object)objectArray8, (long)7149654240898291613L, (long)l11);
                            }
                            callSite7 = callSite2;
                        }
                        if (l11 > 0L) {
                            if (callSite7 == false) {
                                try {
                                    if (object != false) {
                                        return this.M.a();
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                object = uW.a(new Object[]{entity});
                            }
                            callSite7 = callSite2;
                        }
                        if (callSite7 != false) return (boolean)object;
                        try {
                            if (object != false) {
                                return this.N.a();
                            }
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        object = true;
                        return (boolean)object;
                    }
                    break block211;
                }
                d = (double)(entity instanceof EndCrystal);
            }
            callSite = callSite2;
        }
        if (l11 >= 0L) {
            if (callSite == false) {
                try {
                    if (d != false) {
                        return this.Q.a();
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                d = (double)(entity instanceof ItemEntity);
            }
            callSite = callSite2;
        }
        if (l11 > 0L) {
            if (callSite == false) {
                try {
                    if (d != false) {
                        return this.R.a();
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                d = (double)(entity instanceof VehicleEntity);
            }
            callSite = callSite2;
        }
        if (l11 >= 0L) {
            if (callSite == false) {
                try {
                    if (d != false) {
                        return this.S.a();
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                d = (double)(entity instanceof ArmorStand);
            }
            callSite = callSite2;
        }
        if (l11 > 0L) {
            if (callSite == false) {
                try {
                    if (d != false) {
                        return this.T.a();
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                d = (double)(entity instanceof ItemFrame);
            }
            callSite = callSite2;
        }
        if (l11 >= 0L) {
            if (callSite == false) {
                try {
                    if (d != false) {
                        return this.U.a();
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                d = (double)(entity instanceof ThrownEnderpearl);
            }
            callSite = callSite2;
        }
        if (l11 >= 0L) {
            if (callSite == false) {
                try {
                    if (d != false) {
                        return this.V.a();
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                d = (double)(entity instanceof EyeOfEnder);
            }
            callSite = callSite2;
        }
        if (l11 >= 0L) {
            if (callSite == false) {
                try {
                    if (d != false) {
                        return this.W.a();
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray9 = new Object[2];
                objectArray9[1] = l;
                objectArray9[0] = entity;
                d = (double)uU.a(objectArray9);
            }
            callSite = callSite2;
        }
        if (l11 > 0L) {
            if (callSite == false) {
                try {
                    if (d != false) {
                        return this.O.a();
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray10 = new Object[2];
                objectArray10[1] = l10;
                objectArray10[0] = entity;
                d = (double)uU.b(objectArray10);
            }
            callSite = callSite2;
        }
        if (callSite != false) return (boolean)d;
        try {
            if (d != false) {
                return this.P.a();
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        d = 0.0;
        return (boolean)d;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    @EventHandler
    private void a(gR gR2) {
        long l;
        long l10 = l = bb ^ 0x7421CAF53C4EL;
        long l11 = l10 ^ 0x5B7E00985BD3L;
        long l12 = l10 ^ 0x8B3B103771EL;
        int n = (int)(l12 >>> 32);
        int n10 = (int)(l12 << 32 >>> 48);
        int n11 = (int)(l12 << 48 >>> 48);
        this.al = false;
        this.am = false;
        int n12 = di_.c();
        Iterator<Entity> iterator = nH.l.level.entitiesForRendering().iterator();
        while (iterator.hasNext()) {
            Entity entity = iterator.next();
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = l11;
                objectArray[0] = entity;
                if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)2267485467711473779L, (long)l) == false) {
                    continue;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Entity entity2 = entity;
            Object[] objectArray = new Object[4];
            objectArray[3] = (int)((short)n11);
            objectArray[2] = entity2;
            objectArray[1] = (int)((char)n10);
            objectArray[0] = n;
            CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)2247546339255438462L, (long)l);
            if (((qv_)((Object)callSite)).b instanceof qs_) {
                this.am = true;
            } else {
                this.al = true;
            }
            try {
                if (!this.al) continue;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (this.am) return;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean f(Object[] objectArray) {
        nH nH2;
        CallSite callSite;
        long l;
        block20: {
            CallSite callSite2;
            block18: {
                long l10;
                block19: {
                    l10 = (Long)objectArray[0];
                    l = (l10 = bb ^ l10) ^ 0x70D49DC73E4DL;
                    callSite = StringDecryptor.a("r", (long)-5672840667585332515L, (long)l10);
                    Object object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-5663931570896004872L, (long)l10);
                    if (callSite != false) {
                        try {
                            if (object == false) return false;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        nH2 = this;
                        callSite2 = callSite;
                        if (l10 <= 0L) break block18;
                        if (callSite2 == false) break block19;
                        object = nH2.E.a();
                    }
                    if (object == false) return false;
                    nH2 = this;
                }
                if (l10 <= 0L) break block20;
                callSite2 = callSite;
            }
            if (callSite2 != false) {
                try {
                    if (nH2.y.a() != c_.Complex) return false;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                nH2 = this;
            }
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        boolean bl = nH2.D.a(objectArray2);
        if (callSite == false) return bl;
        if (!bl) return false;
        return true;
    }

    // removed duplicate method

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

    static {
        bb = 115607776470102L;
        fb = new HashMap(13);
        x = new nH();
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

