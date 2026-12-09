/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import dev.boze.client.a__;
import dev.boze.client.bA;
import dev.boze.client.bz_;
import dev.boze.client.dR;
import dev.boze.client.dv_;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.gH;
import dev.boze.client.gv_;
import dev.boze.client.gx_;
import dev.boze.client.ha_;
import dev.boze.client.hc_;
import dev.boze.client.kd_;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.o1;
import dev.boze.client.o3;
import dev.boze.client.o9;
import dev.boze.client.p9;
import dev.boze.client.r1;
import dev.boze.client.r2;
import dev.boze.client.s_;
import dev.boze.client.tr_;
import dev.boze.client.un_;
import dev.boze.client.uq_;
import dev.boze.client.vA;
import dev.boze.client.vD;
import dev.boze.client.vG;
import dev.boze.client.vt_;
import dev.boze.client.vv_;
import dev.boze.client.vx_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.PositionMoveRotation;
import net.minecraft.world.entity.projectile.hurtingprojectile.windcharge.WindCharge;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class o4
implements MinecraftAccess {
    private final o1 a;
    private static final vx_ b;
    private final o9 c = new o9();
    private final o3 d = new o3();
    private final Set e = new HashSet();
    private vG f;
    private Vec3 g;
    private int h = 1;
    private int i;
    private ClientLevel j;
    private boolean k;
    private final Set m = new HashSet();
    private final Set n = new HashSet();
    private bA o;
    private int p;
    private int q = -1;
    private vx_ r;
    private vx_ s;
    private String t;
    private String u;
    private int v;
    private int w;
    private int x;
    private int y;
    private int z;
    private int A = -1;
    private Vec3 B;
    private long C;
    private double D = -1.0;
    private int E = -1;
    private double F = -1.0;
    private int G = -1;
    private double H;
    private double I;
    private int J = -1;
    private int K = -1;
    private vA L;
    private Vec3 M;
    private Vec3 N;
    private int O;
    private int P;
    private int Q;
    private int R;
    private int S = -1;
    private Vec3 T;
    private Vec3 U;
    private Vec3 V;
    private Vec3 W;
    private Vec3 X;
    private Vec3 Y;
    private vx_ Z;
    private List aa;
    private int ab = -1;
    private int ac = -1;
    private boolean ad;
    private int ae = -1;
    private int af;
    private Vec3 ag;
    private volatile Vec3 ah;
    private volatile int ai = -1;
    private double aj;
    private boolean ak;
    private boolean al;
    private vA am;
    private int an;
    private Vec3 ao;
    private Vec3 ap;
    private int aq = -1;
    private int ar;
    private int as;
    private int at = -1;
    private Vec3 au;
    private Vec3 av;
    private vx_ aw;
    private Vec3 ax;
    private int ay = -1;
    private List az;
    private int aA = -1;
    private int aB = -1;
    private double aC;
    private int aD;
    private Vec3 aE;
    private Vec3 aF;
    private Vec3 aG;
    private int aH = -1;
    private static final long bb;
    private static final Map eb;

    public o4(o1 o12) {
        this.a = o12;
    }

    public static double a(Object[] objectArray) {
        double d;
        block15: {
            long l = (Long)objectArray[0];
            long l10 = (l = bb ^ l) ^ 0x3BEDA803D7A0L;
            Vec3 vec3 = new Vec3(0.0, 1.5, 0.0);
            double d9 = 0.0;
            double d10 = 1.0;
            while (d10 <= 32.0) {
                double d11;
                double d12;
                block19: {
                    int n;
                    block16: {
                        int n10 = Math.min(0, Math.max(0, (int)Math.ceil(d10) + 0));
                        int n11 = Math.min(n10 - 1, Math.min(0, Math.max(4, (int)Math.ceil(d10 / 3.0))));
                        d = 0.0;
                        if (l <= 0L) break block15;
                        double d13 = d;
                        int n12 = 0;
                        block8: while (true) {
                            int n13 = n12;
                            int n14 = n11;
                            block9: while (n13 <= n14) {
                                n = 1;
                                if (l < 0L) break block16;
                                int n15 = n;
                                do {
                                    block18: {
                                        block17: {
                                            if (n15 > n10) break;
                                            n13 = n15;
                                            n14 = n12;
                                            if (l <= 0L) continue block9;
                                            if (n13 > n14) break block17;
                                            break block18;
                                        }
                                        Object[] objectArray2 = new Object[4];
                                        objectArray2[3] = n15;
                                        objectArray2[2] = l10;
                                        objectArray2[1] = vec3;
                                        objectArray2[0] = Vec3.ZERO;
                                        double d14 = ((Vec3)((Object)StringDecryptor.a("r", (Object)objectArray2, (long)3679355650861274316L, (long)l))).y;
                                        Object[] objectArray3 = new Object[4];
                                        objectArray3[3] = n15 - 1;
                                        objectArray3[2] = l10;
                                        objectArray3[1] = vec3;
                                        objectArray3[0] = Vec3.ZERO;
                                        double d15 = ((Vec3)((Object)StringDecryptor.a("r", (Object)objectArray3, (long)3679355650861274316L, (long)l))).y;
                                        double d16 = 1.5 * (double)(n15 - n12);
                                        double d17 = 1.5 * (double)(n15 - 1 - n12);
                                        if (l <= 0L) continue;
                                        if (!(d17 < d15) || !(d16 >= d14)) break block18;
                                        d13 = Math.max(d13, d14);
                                        if (l >= 0L) break;
                                    }
                                    ++n15;
                                } while (l >= 0L);
                                ++n12;
                                if (l > 0L) continue block8;
                            }
                            break;
                        }
                        d12 = d13;
                        d11 = d10;
                        if (l <= 0L) break block19;
                        double d18 = d12 - d11;
                        n = d18 == 0.0 ? 0 : (d18 > 0.0 ? 1 : -1);
                    }
                    if (n >= 0) {
                        d9 = d10;
                    }
                    d12 = d10;
                    d11 = 0.5;
                }
                d10 = d12 + d11;
                if (l >= 0L) continue;
            }
            d = d9 + 1.62 + -0.1;
        }
        return d;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method
    // removed duplicate method

    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = bb ^ l;
        boolean bl = this.o != null;
        return bl;
    }

    public boolean c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = bb ^ l;
        boolean bl = this.o == bA.Watch;
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = bb ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)6772191051994240405L, (long)l);
        vA vA2 = this.L;
        if (callSite == false) {
            try {
                if (vA2 != null) return true;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            vA2 = this.am;
        }
        if (vA2 != null) return true;
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method
    // removed duplicate method

    public boolean e(Object[] objectArray) {
        return this.k;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean f(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        long l16;
        long l17;
        long l18;
        block5: {
            l18 = (Long)objectArray[0];
            long l19 = l18 = bb ^ l18;
            long l20 = l19 ^ 0x34820A278F6BL;
            long l21 = l19 ^ 0x7B09938CEF1FL;
            l17 = l19 ^ 0x6C1310C7DA73L;
            l16 = l19 ^ 0x473C05FE3E0L;
            l15 = l19 ^ 0x57DEF6B0E644L;
            l14 = l19 ^ 0x4DAF1FB56A4CL;
            l13 = l19 ^ 0xD02D166BFCCL;
            l12 = l19 ^ 0x2199872B1EEL;
            l11 = l19 ^ 0x3462A7B7F012L;
            l10 = l19 ^ 0x1D9D7468BE6EL;
            l = l19 ^ 0x441B8DA6820CL;
            CallSite callSite = StringDecryptor.a("r", (long)2730531566789160330L, (long)l18);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l20;
            StringDecryptor.a("\u00fd", (Object)this.d, (Object)objectArray2, (long)2823688594754532163L, (long)l18);
            this.e.clear();
            this.f = null;
            CallSite callSite2 = callSite;
            this.g = null;
            this.h = 1;
            this.i = 0;
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l21;
            boolean bl = r1.a(objectArray3);
            if (callSite2 != false) return bl;
            if (bl) break block5;
            return false;
        }
        this.o = bA.Pearl;
        this.j = o4.l.level;
        this.k = false;
        this.p = 0;
        this.q = o4.l.player.getInventory().getSelectedSlot();
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l10;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l16;
        this.r = new vx_(kd_.x.d(objectArray4), kd_.x.c(objectArray5));
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = null;
        objectArray6[0] = l15;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)2377141301926458880L, (long)l18);
        this.t = null;
        this.u = null;
        this.v = 0;
        this.w = 0;
        this.x = 0;
        this.y = 0;
        this.z = 0;
        this.A = -1;
        this.B = null;
        this.C = System.nanoTime();
        this.D = -1.0;
        this.E = -1;
        this.F = -1.0;
        this.G = -1;
        this.H = 0.0;
        this.I = 0.0;
        this.J = -1;
        this.K = -1;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)2676258029016986654L, (long)l18);
        this.L = null;
        this.O = 1;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.T = null;
        this.U = null;
        this.V = null;
        this.S = -1;
        this.W = null;
        this.X = null;
        this.Y = null;
        this.Z = null;
        this.aa = null;
        this.ab = -1;
        this.ac = -1;
        this.ad = false;
        this.aq = -1;
        this.ae = -1;
        this.af = 0;
        this.ag = null;
        this.ah = null;
        this.ai = -1;
        this.aj = 0.0;
        this.ak = false;
        this.al = false;
        this.am = null;
        this.ar = 0;
        this.as = 0;
        this.at = -1;
        this.au = null;
        this.av = null;
        this.aw = null;
        this.ax = null;
        this.ay = -1;
        this.az = null;
        this.aA = -1;
        this.aB = -1;
        this.aC = 0.0;
        this.aD = -1;
        this.aE = null;
        this.aF = null;
        this.aG = null;
        this.aH = -1;
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = o4.l.player.onGround();
        objectArray8[0] = o4.l.player.position();
        StringDecryptor.a("\u00fd", (Object)this.c, (Object)objectArray8, (long)2628148676253592269L, (long)l18);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l14;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray9, (long)2748539913918052456L, (long)l18);
        Object[] objectArray10 = new Object[8];
        objectArray10[0] = StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)2858653729973102291L, (long)l18);
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l17;
        objectArray10[1] = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray11, (long)2743635050990712621L, (long)l18);
        objectArray10[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)2702173466153820467L, (long)l18);
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l12;
        objectArray10[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray12, (long)2778070815100526682L, (long)l18);
        objectArray10[4] = 4.0;
        objectArray10[5] = (boolean)StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)2599940812941919013L, (long)l18);
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l11;
        objectArray10[6] = hc_.b(objectArray13);
        objectArray10[7] = p9.a;
        Object[] objectArray14 = new Object[3];
        objectArray14[2] = objectArray10;
        objectArray14[1] = "start: mode %s, ray %s, window %.1f to %.1f, offset %.1f, extrapolate %s, mouse count %.3f deg, frame %.1f ms";
        objectArray14[0] = l13;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray14, (long)2685010756057253815L, (long)l18);
        return true;
    }
    // removed duplicate method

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
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void g(Object[] objectArray) {
        block23: {
            Packet packet;
            CallSite callSite;
            fV fV2;
            long l;
            block24: {
                block22: {
                    l = (Long)objectArray[0];
                    fV2 = (fV)objectArray[1];
                    l = bb ^ l;
                    callSite = StringDecryptor.a("r", (long)-6878139277698209563L, (long)l);
                    o4 o42 = this;
                    if (callSite == false) {
                        try {
                            if (o42.o == null) break block22;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        o42 = this;
                    }
                    if (l >= 0L && callSite == false) {
                        try {
                            if (o42.ad) break block22;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        o42 = this;
                    }
                    if (o42.W != null) break block24;
                }
                return;
            }
            Packet packet2 = packet = fV2.c;
            if (callSite == false) {
                try {
                    if (!(packet2 instanceof ClientboundPlayerPositionPacket)) break block23;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                packet2 = packet;
            }
            ClientboundPlayerPositionPacket clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet2;
            this.ah = ((PositionMoveRotation)((Object)StringDecryptor.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-6858284423756894849L, (long)l))).position();
            this.ai = (int)StringDecryptor.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-6676313728878759020L, (long)l);
        }
    }

    public void h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        fW fW2 = (fW)objectArray[1];
        long l10 = (l = bb ^ l) ^ 0x31A2E10CB4C2L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = fW2.c;
        objectArray2[0] = l10;
        StringDecryptor.a("\u00fd", (Object)this.c, (Object)objectArray2, (long)5926528019454180629L, (long)l);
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
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object[] v15 = new Object[0];
        Object[] v16 = new Object[0];
        Object[] v17 = new Object[0];
        Object[] v18 = new Object[0];
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object[] v22 = new Object[0];
        Object[] v23 = new Object[0];
        Object[] v24 = new Object[0];
        Object[] v25 = new Object[0];
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object[] v30 = new Object[0];
        Object[] v31 = new Object[0];
        Object[] v32 = new Object[0];
        Object[] v33 = new Object[0];
        Object[] v34 = new Object[0];
        Object[] v35 = new Object[0];
        Object[] v36 = new Object[0];
        Object v37 = null;
        Object v38 = null;
        Object[] v39 = new Object[0];
        Object v4 = null;
        Object[] v40 = new Object[0];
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
        Object v52 = null;
        Object v53 = null;
        Object v54 = null;
        Object v55 = null;
        Object v56 = null;
        Object[] v57 = new Object[0];
        Object[] v58 = new Object[0];
        Object[] v59 = new Object[0];
        Object v6 = null;
        Object[] v60 = new Object[0];
        Object v7 = null;
        Object v8 = null;
        long var11_7 = 0L;
        long var13_8 = 0L;
        long var15_9 = 0L;
        long var17_10 = 0L;
        long var19_11 = 0L;
        Object var21_12 = null;
        Object var22_15 = null;
        Object var23_13 = null;
        Object var23_14 = null;
        Object var24_16 = null;
        Object var24_17 = null;
        Object var25_18 = null;
        Object var26_19 = null;
        Object var27_20 = null;
        Object var28_21 = null;
        Object var2_3 = null;
        long var3_2 = 0L;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block87: {
            block91: {
                block90: {
                    block88: {
                        block81: {
                            block89: {
                                block84: {
                                    block83: {
                                        block82: {
                                            var3_2 = (Long)var1_1[0];
                                            var2_3 = (gv_)var1_1[1];
                                            v0 = var3_2 = o4.bb ^ var3_2;
                                            var5_4 = v0 ^ 64504289841493L;
                                            var7_5 = v0 ^ 94379719566784L;
                                            var9_6 = v0 ^ 32792637400033L;
                                            var11_7 = v0 ^ 139294245520499L;
                                            var13_8 = v0 ^ 108740332053971L;
                                            var15_9 = v0 ^ 7225498148180L;
                                            var17_10 = v0 ^ 3480132084210L;
                                            var19_11 = v0 ^ 74229561699894L;
                                            var21_12 = StringDecryptor.a("r", (long)-298708899415280716L, (long)var3_2);
                                            v1 = this.o;
                                            if (var21_12 == false) {
                                                try {
                                                    if (v1 == null) return;
                                                }
                                                catch (RuntimeException v2) {
                                                    throw v2;
                                                }
                                                catch (RuntimeException v3) {
                                                    throw v3;
                                                }
                                                v1 = this.o;
                                            }
                                            if (v1 == bA.Pearl) {
                                                return;
                                            }
                                            var23_13 = var2_3.b;
                                            v4 = var23_13 instanceof ThrownEnderpearl;
                                            if (var21_12 != false) break block88;
                                            if (v4 == 0) break block81;
                                            var22_15 = (ThrownEnderpearl)var23_13;
                                            v4 = this.ab;
                                            v5 /* !! */  = var21_12;
                                            if (var3_2 < 0L) { /* pseudo: GOTO lbl38 */ }
                                            if (v5 /* !! */  != false) break block88;
                                            try {
                                                v5 /* !! */  = (CallSite)-1;
lbl38:
                                                // 2 sources

                                                if (v4 != v5 /* !! */ ) break block81;
                                            }
                                            catch (RuntimeException v6) {
                                                throw v6;
                                            }
                                            catch (RuntimeException v7) {
                                                throw v7;
                                            }
                                            v8 = this;
                                            if (var3_2 < 0L) break block82;
                                            if (v8.W == null) break block81;
                                            v8 = this;
                                        }
                                        if (v8.m.contains(var22_15.getId()) != false) return;
                                        try {
                                            v11 = var22_15;
                                            if (var3_2 <= 0L) break block83;
                                        }
                                        catch (RuntimeException v12) {
                                            throw v12;
                                        }
                                        catch (RuntimeException v13) {
                                            throw v13;
                                        }
                                        if (v11.getOwner() != o4.l.player) return;
                                        v11 = var22_15;
                                    }
                                    if (v11.position().distanceToSqr(this.W) > 4.0) {
                                        return;
                                    }
                                    this.ab = var22_15.getId();
                                    this.ac = this.p;
                                    if (StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-462194816129976083L, (long)var3_2) == bz_.Elevator) {
                                        return;
                                    }
                                    var23_14 = Math.max(0, var22_15.tickCount);
                                    v15 = new Object[3];
                                    v15[2] = var23_14;
                                    v15[1] = var11_7;
                                    v15[0] = var22_15.getDeltaMovement();
                                    var24_16 = StringDecryptor.a("r", (Object)v15, (long)-356069472779087808L, (long)var3_2);
                                    v16 = new Object[4];
                                    v16[3] = var23_14;
                                    v16[2] = var15_9;
                                    v16[1] = var24_16;
                                    v16[0] = Vec3.ZERO;
                                    var25_18 = var22_15.position().subtract((Vec3)StringDecryptor.a("r", (Object)v16, (long)-433595676422939080L, (long)var3_2));
                                    var26_19 = var24_16.subtract(this.Y);
                                    var27_20 = StringDecryptor.a("r", (Object)new Object[]{var26_19}, (long)-494376783940308527L, (long)var3_2);
                                    v17 = new Object[]{};
                                    v17[0] = this.p - this.R;
                                    v17[1] = var27_20;
                                    v17[2] = var26_19.length();
                                    v17[3] = (double)StringDecryptor.a("\u00fd", (Object)var27_20, (Object)this.Z, (long)-317478942338005112L, (long)var3_2);
                                    v17[4] = this.Z;
                                    v17[5] = var25_18.distanceTo(this.W);
                                    v18 = new Object[3];
                                    v18[2] = v17;
                                    v18[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.i>";
                                    v18[0] = var17_10;
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)v18, (long)-325071548693440119L, (long)var3_2);
                                    try {
                                        if (this.am == null) break block84;
                                    }
                                    catch (RuntimeException v19) {
                                        throw v19;
                                    }
                                    catch (RuntimeException v20) {
                                        throw v20;
                                    }
                                    v21 = StringDecryptor.a("\u00fd", (Object)this.am, (long)-358700119217328337L, (long)var3_2);
                                    break block89;
                                }
                                v21 = StringDecryptor.a("\u00fd", (Object)this.L, (long)-358700119217328337L, (long)var3_2);
                            }
                            var28_21 = v21;
                            v22 = new Object[]{};
                            v22[0] = this.ab;
                            v22[1] = var23_14;
                            v22[2] = this.p - this.R;
                            v22[3] = var24_16;
                            v22[4] = (int)var28_21;
                            v23 = new Object[4];
                            v23[3] = (int)var28_21;
                            v23[2] = var15_9;
                            v23[1] = var24_16;
                            v23[0] = var25_18;
                            v24 = new Object[4];
                            v24[3] = (int)var28_21;
                            v24[2] = var15_9;
                            v24[1] = this.X;
                            v24[0] = this.W;
                            v22[5] = StringDecryptor.a("r", (Object)v23, (long)-433595676422939080L, (long)var3_2).distanceTo((Vec3)StringDecryptor.a("r", (Object)v24, (long)-433595676422939080L, (long)var3_2));
                            v25 = new Object[3];
                            v25[2] = v22;
                            v25[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.i>";
                            v25[0] = var17_10;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)v25, (long)-325071548693440119L, (long)var3_2);
                            v26 = this;
                            v27 = var21_12;
                            if (var3_2 >= 0L) {
                                if (v27 == false) {
                                    block85: {
                                        try {
                                            if (StringDecryptor.a("\u00fd", (Object)v26.a, (Object)new Object[0], (long)-420287991536263909L, (long)var3_2) == false) break block85;
                                        }
                                        catch (RuntimeException v28) {
                                            throw v28;
                                        }
                                        catch (RuntimeException v29) {
                                            throw v29;
                                        }
                                        v30 = new Object[2];
                                        v31 = new Object[4];
                                        v31[3] = (int)var28_21;
                                        v31[2] = var15_9;
                                        v31[1] = var24_16;
                                        v31[0] = var25_18;
                                        v32 = new Object[4];
                                        v32[3] = (int)var28_21;
                                        v32[2] = var15_9;
                                        v32[1] = this.X;
                                        v32[0] = this.W;
                                        v30[0] = StringDecryptor.a("r", (Object)v31, (long)-433595676422939080L, (long)var3_2).distanceTo((Vec3)StringDecryptor.a("r", (Object)v32, (long)-433595676422939080L, (long)var3_2));
                                        v30[1] = (int)var28_21;
                                        v33 = new Object[3];
                                        v33[2] = v30;
                                        v33[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.i>";
                                        v33[0] = var17_10;
                                        StringDecryptor.a("\u00fd", (Object)this, (Object)v33, (long)-325071548693440119L, (long)var3_2);
                                        v34 = new Object[1];
                                        v34[0] = var7_5;
                                        StringDecryptor.a("\u00fd", (Object)this, (Object)v34, (long)-321576105463508554L, (long)var3_2);
                                        return;
                                    }
                                    this.X = var24_16;
                                    this.W = var25_18;
                                    this.ak = true;
                                    this.al = true;
                                    v35 = new Object[1];
                                    v35[0] = var19_11;
                                    v36 = new Object[4];
                                    v36[3] = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)v35, (long)-399151382188832858L, (long)var3_2);
                                    v36[2] = var9_6;
                                    v36[1] = this.X;
                                    v36[0] = this.W;
                                    this.aa = StringDecryptor.a("r", (Object)v36, (long)-89845037401025935L, (long)var3_2);
                                    v26 = this;
                                }
                                v27 = var21_12;
                            }
                            if (v27 == false) {
                                block86: {
                                    try {
                                        if (v26.o != bA.Wind) break block86;
                                    }
                                    catch (RuntimeException v37) {
                                        throw v37;
                                    }
                                    catch (RuntimeException v38) {
                                        throw v38;
                                    }
                                    v39 = new Object[1];
                                    v39[0] = var5_4;
                                    StringDecryptor.a("\u00fd", (Object)this.d, (Object)v39, (long)-499389417861567107L, (long)var3_2);
                                    this.i = this.p;
                                    v40 = new Object[1];
                                    v40[0] = var13_8;
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)v40, (long)-447850187891589234L, (long)var3_2);
                                }
                                v26 = this;
                            }
                            v41 = new Object[1];
                            v41[0] = var7_5;
                            StringDecryptor.a("\u00fd", (Object)v26, (Object)v41, (long)-321576105463508554L, (long)var3_2);
                            return;
                        }
                        var23_13 = var2_3.b;
                        v4 = var23_13 instanceof WindCharge;
                    }
                    if (v4 == 0) return;
                    var22_15 = (WindCharge)var23_13;
                    v42 = this.at;
                    v43 = var21_12;
                    if (var3_2 <= 0L) break block90;
                    if (v43 == false) {
                        try {
                            if (v42 < 0) return;
                        }
                        catch (RuntimeException v44) {
                            throw v44;
                        }
                        catch (RuntimeException v45) {
                            throw v45;
                        }
                        v42 = this.aA;
                    }
                    if (var3_2 <= 0L) break block91;
                    v43 = var21_12;
                }
                if (v43 == false) {
                    try {
                        if (v42 != -1) return;
                    }
                    catch (RuntimeException v46) {
                        throw v46;
                    }
                    catch (RuntimeException v47) {
                        throw v47;
                    }
                    v42 = (int)this.n.contains(var22_15.getId());
                }
            }
            if (v42 != 0) return;
            try {
                v48 = var22_15;
                if (var3_2 < 0L || var21_12 != false) break block87;
            }
            catch (RuntimeException v49) {
                throw v49;
            }
            catch (RuntimeException v50) {
                throw v50;
            }
            if (v48.getOwner() != o4.l.player) return;
            v48 = var22_15;
        }
        v52 = v48.position();
        if (var3_2 > 0L) {
            v53 = this.au;
            if (var21_12 == false) {
                try {
                    if (v52.distanceToSqr(v53) > 4.0) {
                        return;
                    }
                }
                catch (RuntimeException v54) {
                    throw v54;
                }
                catch (RuntimeException v55) {
                    throw v55;
                }
                this.aA = var22_15.getId();
                this.aB = this.p;
                this.aF = var22_15.getDeltaMovement();
                this.aE = var22_15.position().subtract(this.aF.scale(var22_15.tickCount));
                v56 = var22_15.getDeltaMovement();
                v53 = this.av;
            }
            v52 = v56.subtract(v53);
        }
        var23_13 = v52;
        var24_17 = StringDecryptor.a("r", (Object)new Object[]{var23_13}, (long)-494376783940308527L, (long)var3_2);
        v57 = new Object[]{};
        v57[0] = this.p - this.at;
        v57[1] = var24_17;
        v57[2] = var23_13.length();
        v57[3] = (double)StringDecryptor.a("\u00fd", (Object)var24_17, (Object)this.aw, (long)-317478942338005112L, (long)var3_2);
        v57[4] = this.aw;
        v57[5] = var22_15.position().distanceTo(this.au);
        v58 = new Object[3];
        v58[2] = v57;
        v58[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.i>";
        v58[0] = var17_10;
        StringDecryptor.a("\u00fd", (Object)this, (Object)v58, (long)-325071548693440119L, (long)var3_2);
        v59 = new Object[3];
        v59[2] = new Object[]{this.aA, var22_15.tickCount, this.aF, this.aD};
        v59[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.i>";
        v59[0] = var17_10;
        StringDecryptor.a("\u00fd", (Object)this, (Object)v59, (long)-325071548693440119L, (long)var3_2);
        v60 = new Object[1];
        v60[0] = var7_5;
        StringDecryptor.a("\u00fd", (Object)this, (Object)v60, (long)-321576105463508554L, (long)var3_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void j(Object[] objectArray) {
        Object object;
        Object[] objectArray2;
        long l;
        long l10;
        block38: {
            int n;
            block36: {
                Object object2;
                block37: {
                    block32: {
                        int n10;
                        CallSite callSite;
                        long l11;
                        long l12;
                        gx_ gx_2;
                        block33: {
                            int n11;
                            int n12;
                            block34: {
                                block35: {
                                    block30: {
                                        Entity entity;
                                        block31: {
                                            gx_2 = (gx_)objectArray[0];
                                            l10 = (Long)objectArray[1];
                                            long l13 = l10 = bb ^ l10;
                                            l12 = l13 ^ 0x64FBC1D78E63L;
                                            l = l13 ^ 0x1485684DFD80L;
                                            l11 = l13 ^ 0x31CA6F971996L;
                                            callSite = StringDecryptor.a("r", (long)7469451401532157894L, (long)l10);
                                            o4 o42 = this;
                                            if (callSite == false) {
                                                try {
                                                    if (o42.o == null) break block30;
                                                }
                                                catch (RuntimeException runtimeException) {
                                                    throw runtimeException;
                                                }
                                                catch (RuntimeException runtimeException) {
                                                    throw runtimeException;
                                                }
                                                o42 = this;
                                            }
                                            int n13 = o42.ad;
                                            Object object3 = callSite;
                                            if (l10 > 0L) {
                                                if (object3 == false) {
                                                    try {
                                                        if (n13 != 0) break block30;
                                                    }
                                                    catch (RuntimeException runtimeException) {
                                                        throw runtimeException;
                                                    }
                                                    catch (RuntimeException runtimeException) {
                                                        throw runtimeException;
                                                    }
                                                    n13 = this.ab;
                                                }
                                                object3 = -1;
                                            }
                                            if (n13 == object3) break block30;
                                            try {
                                                entity = gx_2.b;
                                                if (l10 < 0L || callSite != false) break block31;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                throw runtimeException;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                throw runtimeException;
                                            }
                                            if (entity == null) break block30;
                                            entity = gx_2.b;
                                        }
                                        n10 = entity.getId();
                                        if (l10 <= 0L) break block33;
                                        n12 = this.ab;
                                        if (callSite != false) break block34;
                                        if (n10 == n12) break block35;
                                    }
                                    return;
                                }
                                this.ae = this.p;
                                ++this.af;
                                this.ag = gx_2.b.position();
                                n11 = this.p;
                                n12 = this.R;
                            }
                            n10 = n11 - n12;
                        }
                        int n14 = n10;
                        objectArray2 = new Object[]{};
                        objectArray2[0] = n14;
                        objectArray2[1] = this.af;
                        objectArray2[2] = gx_2.c;
                        objectArray2[3] = gx_2.d;
                        objectArray2[4] = gx_2.b.tickCount;
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = this.ag;
                        objectArray3[0] = l12;
                        objectArray2[5] = StringDecryptor.a("r", (Object)objectArray3, (long)7245379893341970950L, (long)l10);
                        Object[] objectArray4 = new Object[3];
                        objectArray4[2] = n14;
                        objectArray4[1] = this.ag;
                        objectArray4[0] = l11;
                        objectArray2[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)7344717283788269405L, (long)l10);
                        n = this.at;
                        object2 = callSite;
                        if (l10 < 0L) break block36;
                        if (object2 != false) break block37;
                        try {
                            if (n >= 0) break block32;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        object = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.j>";
                        break block38;
                    }
                    n = this.at;
                }
                object2 = 23754;
            }
            object = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.j>" + n;
        }
        objectArray2[0] = object;
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = objectArray2;
        objectArray5[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.j>";
        objectArray5[0] = l;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)7426165894986728955L, (long)l10);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void k(Object[] objectArray) {
        block47: {
            Minecraft minecraft;
            int n;
            block46: {
                int n10;
                int n11;
                block45: {
                    CallSite callSite;
                    block42: {
                        int n12;
                        long l;
                        long l10;
                        long l11;
                        int n13;
                        int n14;
                        int n15;
                        long l12;
                        block43: {
                            block44: {
                                block39: {
                                    l12 = (Long)objectArray[0];
                                    long l13 = l12 = bb ^ l12;
                                    long l14 = l13 ^ 0x474F5CB849F0L;
                                    n15 = (int)(l14 >>> 32);
                                    n14 = (int)(l14 << 32 >>> 48);
                                    n13 = (int)(l14 << 48 >>> 48);
                                    l11 = l13 ^ 0x4D095CC70F82L;
                                    l10 = l13 ^ 0x4E1C8E3CF48BL;
                                    l = l13 ^ 0x7A69257B7F9DL;
                                    long l15 = l13 ^ 0x56EFFA8B6BCL;
                                    callSite = StringDecryptor.a("r", (long)-6079695098961206322L, (long)l12);
                                    bA bA2 = this.o;
                                    if (callSite == false) {
                                        if (bA2 == null) {
                                            return;
                                        }
                                        bA2 = this.o;
                                    }
                                    if (bA2 == bA.Watch) {
                                        Object[] objectArray2 = new Object[1];
                                        objectArray2[0] = l15;
                                        StringDecryptor.a("\u00fd", (Object)this.a, (Object)objectArray2, (long)-6169748426735430955L, (long)l12);
                                        return;
                                    }
                                    o4 o42 = this;
                                    if (callSite == false) {
                                        try {
                                            if (o42.s == null) break block39;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw runtimeException;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw runtimeException;
                                        }
                                        o42 = this;
                                    }
                                    n12 = o42.ad;
                                    if (callSite != false) break block43;
                                    if (n12 == 0) break block44;
                                }
                                return;
                            }
                            Object[] objectArray3 = new Object[4];
                            objectArray3[3] = (int)((char)n13);
                            objectArray3[2] = n14;
                            objectArray3[1] = n15;
                            objectArray3[0] = itemStack -> {
                                boolean bl;
                                long l = bb ^ 0x265A41802960L;
                                try {
                                    bl = itemStack.getItem() == Items.WIND_CHARGE;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw new RuntimeException(runtimeException);
                                }
                                return bl;
                            };
                            n12 = tr_.c(objectArray3);
                        }
                        if ((n = n12) == -1) {
                            o4 o43;
                            block40: {
                                block41: {
                                    try {
                                        o43 = this;
                                        if (callSite != false) break block40;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw runtimeException;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw runtimeException;
                                    }
                                    if (o43.o == bA.Pearl) break block41;
                                    Object[] objectArray4 = new Object[2];
                                    objectArray4[1] = "wind waiting: no wind charges in the hotbar";
                                    objectArray4[0] = l;
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-6123316479583748291L, (long)l12);
                                    return;
                                }
                                Object[] objectArray5 = new Object[2];
                                objectArray5[1] = "No wind charges found";
                                objectArray5[0] = l10;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-6290157226905746032L, (long)l12);
                                o43 = this;
                            }
                            Object[] objectArray6 = new Object[1];
                            objectArray6[0] = l11;
                            StringDecryptor.a("\u00fd", (Object)o43, (Object)objectArray6, (long)-6078335165263390003L, (long)l12);
                            return;
                        }
                        if (this.o != bA.Pearl) break block42;
                        Object[] objectArray7 = new Object[4];
                        objectArray7[3] = (int)((char)n13);
                        objectArray7[2] = n14;
                        objectArray7[1] = n15;
                        objectArray7[0] = itemStack -> {
                            boolean bl;
                            long l = bb ^ 0x1E337E1D00F2L;
                            try {
                                bl = itemStack.getItem() == Items.ENDER_PEARL;
                            }
                            catch (RuntimeException runtimeException) {
                                throw new RuntimeException(runtimeException);
                            }
                            return bl;
                        };
                        n11 = n = tr_.c(objectArray7);
                        n10 = -1;
                        if (callSite == false) {
                            try {
                                if (n11 != n10) break block42;
                            }
                            catch (RuntimeException runtimeException) {
                                throw runtimeException;
                            }
                            catch (RuntimeException runtimeException) {
                                throw runtimeException;
                            }
                            Object[] objectArray8 = new Object[2];
                            objectArray8[1] = "No pearls found";
                            objectArray8[0] = l10;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)-6290157226905746032L, (long)l12);
                            Object[] objectArray9 = new Object[1];
                            objectArray9[0] = l11;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray9, (long)-6078335165263390003L, (long)l12);
                            return;
                        }
                        break block45;
                    }
                    minecraft = l;
                    if (callSite != false) break block46;
                    n11 = minecraft.player.getInventory().getSelectedSlot();
                    n10 = n;
                }
                if (n11 == n10) break block47;
                minecraft = l;
            }
            ((KeyBindingAccessor)((Object)minecraft.options.keyHotbarSlots[n])).setClickCount(1);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void l(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        long l12;
        gH gH2;
        block37: {
            gH2 = (gH)objectArray[0];
            l12 = (Long)objectArray[1];
            long l13 = l12 = bb ^ l12;
            long l14 = l13 ^ 0x369E4B6570AEL;
            l11 = l13 ^ 0x748135B05488L;
            long l15 = l13 ^ 0x3F6A900B1040L;
            long l16 = l13 ^ 0x5EB8B7600FA7L;
            l10 = l13 ^ 0x78A1197BDBC3L;
            l = l13 ^ 0x658192C1E985L;
            long l17 = l13 ^ 0x4ED48D86BB2EL;
            CallSite callSite = StringDecryptor.a("r", (long)-5019958420101598661L, (long)l12);
            if (this.o == null) return;
            try {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l14;
                if (!r1.a(objectArray2)) return;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            if (o4.l.level != this.j) {
                return;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l15;
            objectArray3[0] = false;
            if (StringDecryptor.a("r", (Object)objectArray3, (long)-4908395859019487643L, (long)l12) != false) {
                Object[] objectArray4 = new Object[4];
                objectArray4[3] = "an item was in use, so no click could go out";
                objectArray4[2] = () -> {
                    long l = bb ^ 0x4D32C97DE42BL;
                    long l10 = l ^ 0x40F51A6DAB31L;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    return "run paused: " + this.e(objectArray);
                };
                objectArray4[1] = "run paused: an item is in use";
                objectArray4[0] = l16;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-4995655589398440759L, (long)l12);
                return;
            }
            try {
                if (gH2.b != a__.Vanilla) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            if (gH2.f(new Object[0])) {
                Object[] objectArray5 = new Object[3];
                objectArray5[2] = l17;
                objectArray5[1] = "another module took the use click";
                objectArray5[0] = "run paused: another module already took this tick's click";
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-5166768094954709805L, (long)l12);
                return;
            }
            try {
                if (o4.l.gui.screen() == null) break block37;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            try {
                if (o4.l.gui.screen() instanceof wo) break block37;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            Object[] objectArray6 = new Object[4];
            objectArray6[3] = "a screen was open";
            objectArray6[2] = () -> "run paused: " + o4.l.gui.screen().getClass().getSimpleName() + " is open, vanilla input is suppressed";
            objectArray6[1] = "run paused: a screen is open";
            objectArray6[0] = l16;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)-4995655589398440759L, (long)l12);
            return;
        }
        switch (this.o.ordinal()) {
            case 0: {
                Object[] objectArray7 = new Object[2];
                objectArray7[1] = l11;
                objectArray7[0] = gH2;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)-5109410782717876539L, (long)l12);
                return;
            }
            case 1: {
                Object[] objectArray8 = new Object[2];
                objectArray8[1] = l;
                objectArray8[0] = gH2;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)-5159714583284033806L, (long)l12);
                return;
            }
            case 2: {
                Object[] objectArray9 = new Object[2];
                objectArray9[1] = l10;
                objectArray9[0] = gH2;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray9, (long)-5105498241543049885L, (long)l12);
                return;
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void m(Object[] objectArray) {
        CallSite callSite;
        CallSite callSite2;
        long l;
        long l10;
        long l11;
        block106: {
            CallSite callSite3;
            Vec3 vec3;
            Vec3 vec32;
            long l12;
            long l13;
            long l14;
            long l15;
            long l16;
            long l17;
            long l18;
            gH gH2;
            block105: {
                long l19;
                long l20;
                long l21;
                long l22;
                block103: {
                    block104: {
                        long l23;
                        long l24;
                        block102: {
                            Object object;
                            block108: {
                                block99: {
                                    block101: {
                                        long l25;
                                        block100: {
                                            long l26;
                                            long l27;
                                            long l28;
                                            long l29;
                                            block98: {
                                                o4 o42;
                                                long l30;
                                                long l31;
                                                long l32;
                                                long l33;
                                                block96: {
                                                    Object object2;
                                                    o4 o43;
                                                    block107: {
                                                        block97: {
                                                            gH2 = (gH)objectArray[0];
                                                            l11 = (Long)objectArray[1];
                                                            long l34 = l11 = bb ^ l11;
                                                            l25 = l34 ^ 0x688A3F748760L;
                                                            l33 = l34 ^ 0x2CA36F9AD489L;
                                                            l29 = l34 ^ 0x70EA7AA66F2EL;
                                                            l18 = l34 ^ 0x8539AF271A1L;
                                                            l24 = l34 ^ 0x6F91C02E7BDEL;
                                                            l28 = l34 ^ 0x66848F327BA2L;
                                                            l17 = l34 ^ 0x7A9D3474496L;
                                                            l32 = l34 ^ 0x33D1D400AA26L;
                                                            l16 = l34 ^ 0x20869AE64840L;
                                                            l15 = l34 ^ 0x293764873A44L;
                                                            l14 = l34 ^ 0x7766AFAFF793L;
                                                            l31 = l34 ^ 0x344807276EFEL;
                                                            l22 = l34 ^ 0x2705F8C84378L;
                                                            l21 = l34 ^ 0x14F269DC81F9L;
                                                            l10 = l34 ^ 0x5D3C1939D7L;
                                                            l30 = l34 ^ 0x84F9537923BL;
                                                            l27 = l34 ^ 0x29670726CD06L;
                                                            l13 = l34 ^ 0x3343E1F02C08L;
                                                            l = l34 ^ 0x699FC6267580L;
                                                            l26 = l34 ^ 0x68ECD832FF58L;
                                                            l12 = l34 ^ 0x67DE422FEED3L;
                                                            l23 = l34 ^ 0x7C340658B504L;
                                                            l20 = l34 ^ 0x7C2337511B13L;
                                                            l19 = l34 ^ 0x13A2C8597A46L;
                                                            CallSite callSite4 = StringDecryptor.a("r", (long)-1348696625312248196L, (long)l11);
                                                            try {
                                                                if (this.p <= 100) break block96;
                                                            }
                                                            catch (RuntimeException runtimeException) {
                                                                throw runtimeException;
                                                            }
                                                            catch (RuntimeException runtimeException) {
                                                                throw runtimeException;
                                                            }
                                                            o43 = this;
                                                            String string = this.u;
                                                            if (string != null) break block97;
                                                            object2 = "Could not throw the pearl";
                                                            break block107;
                                                        }
                                                        object2 = "Could not throw the pearl: " + this.u;
                                                    }
                                                    Object[] objectArray2 = new Object[2];
                                                    objectArray2[1] = object2;
                                                    objectArray2[0] = l21;
                                                    StringDecryptor.a("\u00fd", (Object)o43, (Object)objectArray2, (long)-1337276591776991167L, (long)l11);
                                                    return;
                                                }
                                                if (StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-1303898783513006945L, (long)l11) == bz_.Elevator) {
                                                    Object[] objectArray3 = new Object[2];
                                                    objectArray3[1] = gH2;
                                                    objectArray3[0] = l30;
                                                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-1284158468381996588L, (long)l11);
                                                    return;
                                                }
                                                vec32 = o4.l.player.getEyePosition();
                                                Object[] objectArray4 = new Object[1];
                                                objectArray4[0] = l33;
                                                callSite2 = StringDecryptor.a("\u00fd", (Object)this.c, (Object)objectArray4, (long)-1179491071087780832L, (long)l11);
                                                Object[] objectArray5 = new Object[3];
                                                objectArray5[2] = l32;
                                                objectArray5[1] = callSite2;
                                                objectArray5[0] = vec32;
                                                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-1307450593736032894L, (long)l11);
                                                try {
                                                    if (this.L == null) break block98;
                                                }
                                                catch (RuntimeException runtimeException) {
                                                    throw runtimeException;
                                                }
                                                catch (RuntimeException runtimeException) {
                                                    throw runtimeException;
                                                }
                                                double d = vec32.distanceToSqr(this.M) - 0.0025000000000000005;
                                                double d9 = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                                                if (d9 > 0) break block98;
                                                if (((Vec3)((Object)callSite2)).distanceToSqr(this.N) > 1.0E-4) break block98;
                                                try {
                                                    o42 = this;
                                                }
                                                catch (RuntimeException runtimeException) {
                                                    throw runtimeException;
                                                }
                                                catch (RuntimeException runtimeException) {
                                                    throw runtimeException;
                                                }
                                                Object[] objectArray6 = new Object[2];
                                                objectArray6[1] = l31;
                                                objectArray6[0] = vec32;
                                                if (StringDecryptor.a("\u00fd", (Object)o42, (Object)objectArray6, (long)-1294658317717486348L, (long)l11) == false) break block108;
                                            }
                                            this.L = null;
                                            Object[] objectArray7 = new Object[2];
                                            objectArray7[1] = null;
                                            objectArray7[0] = l13;
                                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)-1535399859446825908L, (long)l11);
                                            Object[] objectArray8 = new Object[1];
                                            objectArray8[0] = l28;
                                            Object[] objectArray9 = new Object[10];
                                            objectArray9[9] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)-1386593895119148522L, (long)l11);
                                            objectArray9[8] = 1;
                                            objectArray9[7] = callSite2;
                                            objectArray9[6] = vec32;
                                            objectArray9[5] = 0;
                                            objectArray9[4] = null;
                                            objectArray9[3] = null;
                                            objectArray9[2] = callSite2;
                                            objectArray9[1] = vec32.add(0.0, -0.1, 0.0);
                                            objectArray9[0] = l26;
                                            object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray9, (long)-1191579223629915706L, (long)l11);
                                            Object[] objectArray10 = new Object[3];
                                            objectArray10[2] = true;
                                            objectArray10[1] = object;
                                            objectArray10[0] = l29;
                                            callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray10, (long)-1298485954327465076L, (long)l11);
                                            if (callSite == null) {
                                                return;
                                            }
                                            this.L = StringDecryptor.a("\u00fd", (Object)callSite, (long)-1166357401400421783L, (long)l11);
                                            this.O = (int)StringDecryptor.a("\u00fd", (Object)callSite, (long)-1268457136781072272L, (long)l11);
                                            this.M = vec32;
                                            this.N = callSite2;
                                            Object[] objectArray11 = new Object[2];
                                            objectArray11[1] = vec32;
                                            objectArray11[0] = l27;
                                            this.V = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray11, (long)-1308283501513158904L, (long)l11);
                                            try {
                                                if (this.L != null) break block99;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                throw runtimeException;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                throw runtimeException;
                                            }
                                            CallSite callSite5 = StringDecryptor.a("\u00fd", (Object)callSite, (long)-1222943834041294205L, (long)l11);
                                            if (callSite5 == false) break block100;
                                            Object[] objectArray12 = new Object[2];
                                            objectArray12[1] = "Terrain is in the way of the catch";
                                            objectArray12[0] = l21;
                                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray12, (long)-1337276591776991167L, (long)l11);
                                            return;
                                        }
                                        if (++this.P < 10) return;
                                        try {
                                            if (StringDecryptor.a("\u00fd", (Object)callSite, (long)-1268204680207666710L, (long)l11) == null) break block101;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw runtimeException;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw runtimeException;
                                        }
                                        Object[] objectArray13 = new Object[2];
                                        objectArray13[1] = l25;
                                        objectArray13[0] = (double)StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)callSite, (long)-1268204680207666710L, (long)l11), (long)-1272230211562938424L, (long)l11);
                                        Object[] objectArray14 = new Object[2];
                                        objectArray14[1] = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray13, (long)-1209036637381894993L, (long)l11);
                                        objectArray14[0] = l21;
                                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray14, (long)-1337276591776991167L, (long)l11);
                                        return;
                                    }
                                    Object[] objectArray15 = new Object[2];
                                    objectArray15[1] = "No catch possible for this crosshair";
                                    objectArray15[0] = l21;
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray15, (long)-1337276591776991167L, (long)l11);
                                    return;
                                }
                                this.P = 0;
                                this.Q = 0;
                                this.A = this.p;
                                Object[] objectArray16 = new Object[3];
                                objectArray16[2] = new Object[]{StringDecryptor.a("\u00fd", (Object)this.L, (long)-1418302171751107772L, (long)l11), StringDecryptor.a("\u00fd", (Object)this.L, (long)-1402872027384772804L, (long)l11), (double)StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)this.L, (long)-1418302171751107772L, (long)l11), (Object)StringDecryptor.a("\u00fd", (Object)this.L, (long)-1402872027384772804L, (long)l11), (long)-1158977477005421574L, (long)l11), this.O, (int)StringDecryptor.a("\u00fd", (Object)this.L, (long)-1400279376196052134L, (long)l11), (int)StringDecryptor.a("\u00fd", (Object)this.L, (long)-1191256450710226083L, (long)l11), (double)StringDecryptor.a("\u00fd", (Object)this.L, (long)-1272230211562938424L, (long)l11), (double)StringDecryptor.a("\u00fd", (Object)this.L, (long)-1314577688609884394L, (long)l11), (double)StringDecryptor.a("\u00fd", (Object)this.L, (long)-1221223838591231886L, (long)l11), (double)(StringDecryptor.a("\u00fd", (Object)this.L, (long)-1331716575326700235L, (long)l11) * 100.0)};
                                objectArray16[1] = "pearl plan: throw at %s, then wind at %s (turn %.1f deg, lead %dt, wind in %dt), catch t=%d at %.1fb (off %.2f, clearance %.2f, %.0f%%)";
                                objectArray16[0] = l;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray16, (long)-1220625498138898949L, (long)l11);
                            }
                            Object[] objectArray17 = new Object[2];
                            objectArray17[1] = StringDecryptor.a("\u00fd", (Object)this.L, (long)-1418302171751107772L, (long)l11);
                            objectArray17[0] = l13;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray17, (long)-1535399859446825908L, (long)l11);
                            object = o4.l.player.getMainHandItem();
                            if (((ItemStack)object).getItem() == Items.ENDER_PEARL) {
                                boolean bl;
                                try {
                                    bl = o4.l.player.getCooldowns().isOnCooldown((ItemStack)object);
                                }
                                catch (RuntimeException runtimeException) {
                                    throw runtimeException;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw runtimeException;
                                }
                                if (!bl) break block102;
                            }
                            Object[] objectArray18 = new Object[3];
                            objectArray18[2] = l12;
                            objectArray18[1] = "the hotbar or the pearl cooldown is not ready";
                            objectArray18[0] = "pearl waiting: hotbar selection or cooldown";
                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray18, (long)-1317625322374543058L, (long)l11);
                            return;
                        }
                        if (this.J < 0) {
                            this.J = this.p;
                        }
                        callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-1154720880521613009L, (long)l11);
                        Object[] objectArray19 = new Object[2];
                        objectArray19[1] = l24;
                        objectArray19[0] = StringDecryptor.a("\u00fd", (Object)this.s, (long)-1395906855169141118L, (long)l11);
                        try {
                            if (((ha_)((Object)StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-1393493795989102430L, (long)l11))).a(objectArray19)) break block103;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        o4 o44 = this;
                        if (++o44.Q % 10 != 0) break block104;
                        Object[] objectArray20 = new Object[5];
                        objectArray20[0] = callSite;
                        objectArray20[1] = ((ha_)((Object)StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-1393493795989102430L, (long)l11))).c(new Object[]{StringDecryptor.a("\u00fd", (Object)this.s, (long)-1395906855169141118L, (long)l11)});
                        objectArray20[2] = this.s;
                        Object[] objectArray21 = new Object[1];
                        objectArray21[0] = l23;
                        objectArray20[3] = ((ha_)((Object)StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-1393493795989102430L, (long)l11))).b(objectArray21);
                        objectArray20[4] = this.Q;
                        Object[] objectArray22 = new Object[3];
                        objectArray22[2] = objectArray20;
                        objectArray22[1] = "body %s is %.3f deg from aim %s (tolerance %.3f) after %d ticks, planning again from here";
                        objectArray22[0] = l;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray22, (long)-1220625498138898949L, (long)l11);
                        this.L = null;
                        Object[] objectArray23 = new Object[2];
                        objectArray23[1] = null;
                        objectArray23[0] = l13;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray23, (long)-1535399859446825908L, (long)l11);
                        this.i = this.p;
                        return;
                    }
                    Object[] objectArray24 = new Object[3];
                    objectArray24[2] = l12;
                    objectArray24[1] = "the aim never reached the planned angle";
                    objectArray24[0] = "pearl waiting: body turning toward held plan";
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray24, (long)-1317625322374543058L, (long)l11);
                    return;
                }
                this.Q = 0;
                if (this.K < 0) {
                    this.K = this.p;
                }
                Object[] objectArray25 = new Object[1];
                objectArray25[0] = l22;
                String string = s_.a(objectArray25);
                if (string != null) {
                    Object[] objectArray26 = new Object[3];
                    objectArray26[2] = l12;
                    objectArray26[1] = "something else is taking the use click";
                    objectArray26[0] = "pearl click held: " + string;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray26, (long)-1317625322374543058L, (long)l11);
                    return;
                }
                vec3 = vec32.add(0.0, -0.1, 0.0);
                Object[] objectArray27 = new Object[3];
                objectArray27[2] = callSite2;
                objectArray27[1] = l20;
                objectArray27[0] = callSite;
                callSite3 = StringDecryptor.a("r", (Object)objectArray27, (long)-1394277102407152836L, (long)l11);
                Object[] objectArray28 = new Object[4];
                objectArray28[3] = (int)StringDecryptor.a("\u00fd", (Object)this.L, (long)-1191256450710226083L, (long)l11);
                objectArray28[2] = l14;
                objectArray28[1] = callSite3;
                objectArray28[0] = vec3;
                Object[] objectArray29 = new Object[2];
                objectArray29[1] = l19;
                objectArray29[0] = StringDecryptor.a("r", (Object)objectArray28, (long)-1534983242832263677L, (long)l11);
                try {
                    if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray29, (long)-1197390919842046149L, (long)l11) == false) break block105;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                Object[] objectArray30 = new Object[2];
                objectArray30[1] = "Terrain is in the way of the catch";
                objectArray30[0] = l21;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray30, (long)-1337276591776991167L, (long)l11);
                return;
            }
            Object[] objectArray31 = new Object[4];
            objectArray31[3] = (int)StringDecryptor.a("\u00fd", (Object)this.L, (long)-1191256450710226083L, (long)l11);
            objectArray31[2] = l17;
            objectArray31[1] = callSite3;
            objectArray31[0] = vec3;
            if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray31, (long)-1369765027327986589L, (long)l11) != false) {
                Object[] objectArray32 = new Object[3];
                objectArray32[2] = l12;
                objectArray32[1] = "an older wind charge is in the path";
                objectArray32[0] = "pearl click held: an older wind charge crosses the path";
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray32, (long)-1317625322374543058L, (long)l11);
                return;
            }
            Object[] objectArray33 = new Object[1];
            objectArray33[0] = l16;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray33, (long)-1193560680891351470L, (long)l11);
            ((KeyBindingAccessor)((Object)o4.l.options.keyUse)).setClickCount(1);
            gH2.a(new Object[0]);
            this.R = this.p;
            this.T = vec32;
            this.U = o4.l.player.position();
            this.W = vec3;
            this.X = callSite3;
            this.Y = callSite2;
            this.Z = callSite;
            Object[] objectArray34 = new Object[1];
            objectArray34[0] = l15;
            Object[] objectArray35 = new Object[4];
            objectArray35[3] = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray34, (long)-1294917541673020460L, (long)l11);
            objectArray35[2] = l14;
            objectArray35[1] = callSite3;
            objectArray35[0] = vec3;
            this.aa = StringDecryptor.a("r", (Object)objectArray35, (long)-1534983242832263677L, (long)l11);
            Object[] objectArray36 = new Object[2];
            objectArray36[1] = StringDecryptor.a("\u00fd", (Object)this.L, (long)-1402872027384772804L, (long)l11);
            objectArray36[0] = l13;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray36, (long)-1535399859446825908L, (long)l11);
            this.am = null;
            this.i = this.p;
            this.as = 0;
            this.o = bA.Wind;
            try {
                if (this.o != bA.Wind) break block106;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            Object[] objectArray37 = new Object[1];
            objectArray37[0] = l18;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray37, (long)-1316599109342319620L, (long)l11);
        }
        Object[] objectArray38 = new Object[6];
        objectArray38[0] = callSite;
        objectArray38[1] = StringDecryptor.a("\u00fd", (Object)this.L, (long)-1418302171751107772L, (long)l11);
        objectArray38[2] = this.p;
        Object[] objectArray39 = new Object[2];
        objectArray39[1] = l10;
        objectArray39[0] = o4.l.hitResult;
        objectArray38[3] = s_.b(objectArray39);
        objectArray38[4] = callSite2;
        objectArray38[5] = o4.l.player.getKnownMovement();
        Object[] objectArray40 = new Object[3];
        objectArray40[2] = objectArray38;
        objectArray40[1] = "pearl thrown at %s (plan %s) on tick %d, crosshair %s, inherited %s (client known %s)";
        objectArray40[0] = l;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray40, (long)-1220625498138898949L, (long)l11);
        Object[] objectArray41 = new Object[3];
        objectArray41[2] = new Object[]{(double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-1427627845601460756L, (long)l11), this.p, this.E, this.D, this.G, this.F, this.J, this.K, this.p, this.w, this.x, this.y, this.H, this.I};
        objectArray41[1] = "pearl timeline: thrown %.1f ms / %d ticks after start. first pearl search submitted tick %d (%.1f ms), first plan tick %d (%.1f ms), pearl in hand and off cooldown tick %d, aim settled tick %d, click tick %d. pearl searches: %d submitted, %d cancelled, %d delivered, %.1f ms solving in total, %.1f ms queued in total";
        objectArray41[0] = l;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray41, (long)-1220625498138898949L, (long)l11);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private vv_ a(Object[] var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object[] v11 = new Object[0];
        Object[] v12 = new Object[0];
        Object v13 = null;
        String v14 = null;
        Object[] v15 = new Object[0];
        Object[] v16 = new Object[0];
        Object[] v17 = new Object[0];
        Object[] v18 = new Object[0];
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
        String v28 = null;
        Object v29 = null;
        Object[] v3 = new Object[0];
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        String v33 = null;
        Object[] v34 = new Object[0];
        Object[] v35 = new Object[0];
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object v49 = null;
        Object v5 = null;
        Object v50 = null;
        Object v51 = null;
        Object v52 = null;
        Object v53 = null;
        Object v54 = null;
        Object v55 = null;
        Object[] v57 = new Object[0];
        Object v58 = null;
        Object v59 = null;
        Object v6 = null;
        Object v60 = null;
        Object[] v62 = new Object[0];
        Object[] v63 = new Object[0];
        Object[] v64 = new Object[0];
        Object v65 = null;
        Object v66 = null;
        Object v67 = null;
        Object v68 = null;
        Object v69 = null;
        Object v7 = null;
        Object v70 = null;
        Object[] v73 = new Object[0];
        Object v74 = null;
        String v75 = null;
        Object[] v76 = new Object[0];
        Object[] v77 = new Object[0];
        Object v78 = null;
        Object v79 = null;
        Object v8 = null;
        Object v80 = null;
        Object v81 = null;
        long v82 = 0L;
        Object v83 = null;
        Object[] v84 = new Object[0];
        Object v85 = null;
        Object v86 = null;
        Object v87 = null;
        Object v88 = null;
        Object v89 = null;
        Object v9 = null;
        Object v90 = null;
        Object v91 = null;
        Object[] v92 = new Object[0];
        long var10_7 = 0L;
        long var12_8 = 0L;
        long var14_9 = 0L;
        long var16_10 = 0L;
        long var18_11 = 0L;
        long var20_12 = 0L;
        long var22_13 = 0L;
        long var24_14 = 0L;
        long var26_15 = 0L;
        long var28_16 = 0L;
        Object var2_3 = null;
        Object var30_18 = null;
        Object var31_17 = null;
        Object var32_19 = null;
        Object var33_20 = null;
        Object var34_21 = null;
        Object var34_22 = null;
        Object var34_23 = null;
        Object var35_24 = null;
        long var3_2 = 0L;
        Object var5_4 = null;
        long var6_5 = 0L;
        long var8_6 = 0L;
        block146: {
            block188: {
                block155: {
                    block156: {
                        block153: {
                            block154: {
                                block152: {
                                    block150: {
                                        block151: {
                                            block148: {
                                                block149: {
                                                    block147: {
                                                        block185: {
                                                            block187: {
                                                                block186: {
                                                                    block144: {
                                                                        block145: {
                                                                            block140: {
                                                                                block141: {
                                                                                    block142: {
                                                                                        block143: {
                                                                                            block138: {
                                                                                                block160: {
                                                                                                    block161: {
                                                                                                        block162: {
                                                                                                            block184: {
                                                                                                                block183: {
                                                                                                                    block181: {
                                                                                                                        block182: {
                                                                                                                            block180: {
                                                                                                                                block179: {
                                                                                                                                    block177: {
                                                                                                                                        block178: {
                                                                                                                                            block175: {
                                                                                                                                                block176: {
                                                                                                                                                    block173: {
                                                                                                                                                        block174: {
                                                                                                                                                            block171: {
                                                                                                                                                                block172: {
                                                                                                                                                                    block169: {
                                                                                                                                                                        block170: {
                                                                                                                                                                            block167: {
                                                                                                                                                                                block168: {
                                                                                                                                                                                    block165: {
                                                                                                                                                                                        block166: {
                                                                                                                                                                                            block163: {
                                                                                                                                                                                                block164: {
                                                                                                                                                                                                    block159: {
                                                                                                                                                                                                        block158: {
                                                                                                                                                                                                            block157: {
                                                                                                                                                                                                                var3_2 = (Long)var1_1[0];
                                                                                                                                                                                                                var2_3 = (vD)var1_1[1];
                                                                                                                                                                                                                var5_4 = ((Boolean)var1_1[2]).booleanValue();
                                                                                                                                                                                                                v0 = var3_2 = o4.bb ^ var3_2;
                                                                                                                                                                                                                var6_5 = v0 ^ 137982767541116L;
                                                                                                                                                                                                                var8_6 = v0 ^ 85145663326846L;
                                                                                                                                                                                                                var10_7 = v0 ^ 19457833464449L;
                                                                                                                                                                                                                var12_8 = v0 ^ 4756815400539L;
                                                                                                                                                                                                                var14_9 = v0 ^ 75858896821211L;
                                                                                                                                                                                                                var16_10 = v0 ^ 57728370436152L;
                                                                                                                                                                                                                var18_11 = v0 ^ 93660575174183L;
                                                                                                                                                                                                                var20_12 = v0 ^ 29668225364941L;
                                                                                                                                                                                                                var22_13 = v0 ^ 6486390237826L;
                                                                                                                                                                                                                var24_14 = v0 ^ 61360777712177L;
                                                                                                                                                                                                                var26_15 = v0 ^ 76473378377987L;
                                                                                                                                                                                                                var28_16 = v0 ^ 137064018140345L;
                                                                                                                                                                                                                v1 = new Object[1];
                                                                                                                                                                                                                v1[0] = var22_13;
                                                                                                                                                                                                                var31_17 = StringDecryptor.a("\u00fd", (Object)this, (Object)v1, (long)-9194661639121382122L, (long)var3_2);
                                                                                                                                                                                                                var30_18 = StringDecryptor.a("r", (long)-9001751238466756569L, (long)var3_2);
                                                                                                                                                                                                                v2 = this;
                                                                                                                                                                                                                if (var30_18 == false) break block157;
                                                                                                                                                                                                                if (v2.g != null && !(this.g.distanceToSqr(o4.l.player.getEyePosition()) > 9.0)) break block158;
                                                                                                                                                                                                                v2 = this;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            v3 = new Object[1];
                                                                                                                                                                                                            v3[0] = var12_8;
                                                                                                                                                                                                            StringDecryptor.a("\u00fd", (Object)v2, (Object)v3, (long)-9064743837197476737L, (long)var3_2);
                                                                                                                                                                                                        }
                                                                                                                                                                                                        v4 = var32_19 = StringDecryptor.a("\u00fd", (Object)this.d, (Object)new Object[0], (long)-8966690467177186871L, (long)var3_2);
                                                                                                                                                                                                        if (var30_18 == false) break block159;
                                                                                                                                                                                                        if (v4 == null) break block160;
                                                                                                                                                                                                        v4 = var32_19;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    var33_20 = StringDecryptor.a("\u00fd", (Object)v4, (long)-8998524425624286882L, (long)var3_2);
                                                                                                                                                                                                    var34_21 = Math.max(0, this.p - StringDecryptor.a("\u00fd", (Object)var32_19, (long)-9080919694695691842L, (long)var3_2));
                                                                                                                                                                                                    v5 = var35_24 = var5_4 != 0 ? StringDecryptor.a("\u00fd", (Object)var33_20, (long)-9050877209752601298L, (long)var3_2) : StringDecryptor.a("\u00fd", (Object)var33_20, (long)-9050877209752601298L, (long)var3_2).add(StringDecryptor.a("\u00fd", (Object)var33_20, (long)-8998930510922035055L, (long)var3_2).scale(var34_21));
                                                                                                                                                                                                    if (var3_2 <= 0L || var30_18 == false) break block161;
                                                                                                                                                                                                    if (StringDecryptor.a("\u00fd", (Object)var32_19, (long)-8971772926421332414L, (long)var3_2) != var5_4) break block162;
                                                                                                                                                                                                    cfr_temp_0 = var35_24.distanceToSqr((Vec3)StringDecryptor.a("\u00fd", (Object)var2_3, (long)-9050877209752601298L, (long)var3_2)) - 0.0025000000000000005;
                                                                                                                                                                                                    v6 /* !! */  = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                                                                                                                                                                    v7 = var30_18;
                                                                                                                                                                                                    if (var3_2 < 0L) break block163;
                                                                                                                                                                                                    if (v7 == false) break block164;
                                                                                                                                                                                                    if (v6 /* !! */  > 0) break block162;
                                                                                                                                                                                                    cfr_temp_1 = StringDecryptor.a("\u00fd", (Object)var33_20, (long)-8998930510922035055L, (long)var3_2).distanceToSqr((Vec3)StringDecryptor.a("\u00fd", (Object)var2_3, (long)-8998930510922035055L, (long)var3_2)) - 1.0E-4;
                                                                                                                                                                                                    v6 /* !! */  = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                                                                                                                                                                                }
                                                                                                                                                                                                v7 = var30_18;
                                                                                                                                                                                            }
                                                                                                                                                                                            if (var3_2 <= 0L) break block165;
                                                                                                                                                                                            if (v7 == false) break block166;
                                                                                                                                                                                            if (v6 /* !! */  > 0) break block162;
                                                                                                                                                                                            v6 /* !! */  = (double)Objects.equals(StringDecryptor.a("\u00fd", (Object)var33_20, (long)-9016395420510027222L, (long)var3_2), StringDecryptor.a("\u00fd", (Object)var2_3, (long)-9016395420510027222L, (long)var3_2));
                                                                                                                                                                                        }
                                                                                                                                                                                        v7 = var30_18;
                                                                                                                                                                                    }
                                                                                                                                                                                    if (var3_2 <= 0L) break block167;
                                                                                                                                                                                    if (v7 == false) break block168;
                                                                                                                                                                                    if (v6 /* !! */  == false) break block162;
                                                                                                                                                                                    v6 /* !! */  = (double)Objects.equals(StringDecryptor.a("\u00fd", (Object)var33_20, (long)-9137044866404921010L, (long)var3_2), StringDecryptor.a("\u00fd", (Object)var2_3, (long)-9137044866404921010L, (long)var3_2));
                                                                                                                                                                                }
                                                                                                                                                                                v7 = var30_18;
                                                                                                                                                                            }
                                                                                                                                                                            if (var3_2 <= 0L) break block169;
                                                                                                                                                                            if (v7 == false) break block170;
                                                                                                                                                                            if (v6 /* !! */  == false) break block162;
                                                                                                                                                                            cfr_temp_2 = StringDecryptor.a("\u00fd", (Object)var33_20, (long)-8942788233451020200L, (long)var3_2).distanceToSqr((Vec3)StringDecryptor.a("\u00fd", (Object)var2_3, (long)-8942788233451020200L, (long)var3_2)) - 0.0025000000000000005;
                                                                                                                                                                            v6 /* !! */  = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                                                                                                                                                        }
                                                                                                                                                                        v7 = var30_18;
                                                                                                                                                                    }
                                                                                                                                                                    if (var3_2 <= 0L) break block171;
                                                                                                                                                                    if (v7 == false) break block172;
                                                                                                                                                                    if (v6 /* !! */  > 0) break block162;
                                                                                                                                                                    cfr_temp_3 = StringDecryptor.a("\u00fd", (Object)var33_20, (long)-9053966980173709345L, (long)var3_2).distanceToSqr((Vec3)StringDecryptor.a("\u00fd", (Object)var2_3, (long)-9053966980173709345L, (long)var3_2)) - 0.0025000000000000005;
                                                                                                                                                                    v6 /* !! */  = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1);
                                                                                                                                                                }
                                                                                                                                                                v7 = var30_18;
                                                                                                                                                            }
                                                                                                                                                            if (var3_2 < 0L) break block173;
                                                                                                                                                            if (v7 == false) break block174;
                                                                                                                                                            if (v6 /* !! */  > 0) break block162;
                                                                                                                                                            cfr_temp_4 = StringDecryptor.a("\u00fd", (Object)var33_20, (long)-9039578954939192921L, (long)var3_2) - StringDecryptor.a("\u00fd", (Object)var2_3, (long)-9039578954939192921L, (long)var3_2);
                                                                                                                                                            v6 /* !! */  = cfr_temp_4 == 0 ? 0 : (cfr_temp_4 > 0 ? 1 : -1);
                                                                                                                                                        }
                                                                                                                                                        v7 = var30_18;
                                                                                                                                                    }
                                                                                                                                                    if (var3_2 < 0L) break block175;
                                                                                                                                                    if (v7 == false) break block176;
                                                                                                                                                    if (v6 /* !! */  != false) break block162;
                                                                                                                                                    cfr_temp_5 = StringDecryptor.a("\u00fd", (Object)var33_20, (long)-8864769451580290568L, (long)var3_2) - StringDecryptor.a("\u00fd", (Object)var2_3, (long)-8864769451580290568L, (long)var3_2);
                                                                                                                                                    v6 /* !! */  = cfr_temp_5 == 0 ? 0 : (cfr_temp_5 > 0 ? 1 : -1);
                                                                                                                                                }
                                                                                                                                                v7 = var30_18;
                                                                                                                                            }
                                                                                                                                            if (var3_2 < 0L) break block177;
                                                                                                                                            if (v7 == false) break block178;
                                                                                                                                            if (v6 /* !! */  != false) break block162;
                                                                                                                                            cfr_temp_6 = StringDecryptor.a("\u00fd", (Object)var33_20, (long)-8975945584783957568L, (long)var3_2) - StringDecryptor.a("\u00fd", (Object)var2_3, (long)-8975945584783957568L, (long)var3_2);
                                                                                                                                            v6 /* !! */  = cfr_temp_6 == 0 ? 0 : (cfr_temp_6 > 0 ? 1 : -1);
                                                                                                                                        }
                                                                                                                                        v7 = var30_18;
                                                                                                                                    }
                                                                                                                                    if (v7 == false) break block179;
                                                                                                                                    if (v6 /* !! */  != false) break block162;
                                                                                                                                    v8 = var32_19;
                                                                                                                                    if (var3_2 <= 0L) break block180;
                                                                                                                                    v6 /* !! */  = (double)StringDecryptor.a("\u00fd", (Object)v8, (long)-9212799899090214366L, (long)var3_2).equals(var31_17);
                                                                                                                                }
                                                                                                                                if (v6 /* !! */  == false) break block162;
                                                                                                                                v8 = var32_19;
                                                                                                                            }
                                                                                                                            if (StringDecryptor.a("\u00fd", (Object)v8, (long)-9118668465439188669L, (long)var3_2) != this.f) break block162;
                                                                                                                            v9 /* !! */  = var5_4;
                                                                                                                            if (var3_2 <= 0L) break block181;
                                                                                                                            if (v9 /* !! */ ) break block182;
                                                                                                                            v9 /* !! */  = StringDecryptor.a("\u00fd", (Object)var33_20, (long)-9102804287355068006L, (long)var3_2) + var34_21;
                                                                                                                            v10 = var30_18;
                                                                                                                            if (var3_2 < 0L) break block183;
                                                                                                                            if (v10 == false) break block181;
                                                                                                                            if (v9 /* !! */  != StringDecryptor.a("\u00fd", (Object)var2_3, (long)-9102804287355068006L, (long)var3_2)) break block162;
                                                                                                                        }
                                                                                                                        v9 /* !! */  = (cfr_temp_7 = StringDecryptor.a("\u00fd", (Object)var33_20, (long)-9119003204624244776L, (long)var3_2) - StringDecryptor.a("\u00fd", (Object)var2_3, (long)-9119003204624244776L, (long)var3_2)) == 0 ? 0 : (cfr_temp_7 > 0 ? 1 : -1);
                                                                                                                    }
                                                                                                                    if (var3_2 < 0L) break block184;
                                                                                                                    v10 = var30_18;
                                                                                                                }
                                                                                                                if (v10 == false) break block184;
                                                                                                                if (v9 /* !! */ ) break block162;
                                                                                                                v11 = new Object[1];
                                                                                                                v11[0] = var18_11;
                                                                                                                cfr_temp_8 = StringDecryptor.a("\u00fd", (Object)var32_19, (long)-9064152007091456591L, (long)var3_2) - StringDecryptor.a("\u00fd", (Object)this.a, (Object)v11, (long)-9144025484528846432L, (long)var3_2);
                                                                                                                v9 /* !! */  = cfr_temp_8 == 0 ? 0 : (cfr_temp_8 > 0 ? 1 : -1);
                                                                                                            }
                                                                                                            if (!v9 /* !! */ ) break block160;
                                                                                                        }
                                                                                                        ++this.x;
                                                                                                    }
                                                                                                    v12 = new Object[]{};
                                                                                                    v13 = var5_4;
                                                                                                    if (var3_2 <= 0L) { /* pseudo: GOTO lbl152 */ }
                                                                                                    if (v13 != 0) {
                                                                                                        v14 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
                                                                                                    } else {
                                                                                                        v13 = 32572;
lbl152:
                                                                                                        // 2 sources

                                                                                                        v14 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
                                                                                                    }
                                                                                                    v12[0] = v14;
                                                                                                    v12[1] = var34_21;
                                                                                                    v12[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9049102294372019273L, (long)var3_2);
                                                                                                    v12[3] = this.x;
                                                                                                    v12[4] = this.w;
                                                                                                    v15 = new Object[7];
                                                                                                    v15[6] = var35_24;
                                                                                                    v15[5] = var34_21;
                                                                                                    v15[4] = var10_7;
                                                                                                    v15[3] = (boolean)var5_4;
                                                                                                    v15[2] = var31_17;
                                                                                                    v15[1] = var2_3;
                                                                                                    v15[0] = var32_19;
                                                                                                    v12[5] = StringDecryptor.a("\u00fd", (Object)this, (Object)v15, (long)-8944435697681507983L, (long)var3_2);
                                                                                                    v16 = new Object[3];
                                                                                                    v16[2] = v12;
                                                                                                    v16[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
                                                                                                    v16[0] = var14_9;
                                                                                                    StringDecryptor.a("\u00fd", (Object)this, (Object)v16, (long)-9127570548889820256L, (long)var3_2);
                                                                                                    v17 = new Object[1];
                                                                                                    v17[0] = var6_5;
                                                                                                    StringDecryptor.a("\u00fd", (Object)this.d, (Object)v17, (long)-8991286931718023340L, (long)var3_2);
                                                                                                    this.i = this.p;
                                                                                                }
                                                                                                try {
                                                                                                    v18 = new Object[1];
                                                                                                    v18[0] = var8_6;
                                                                                                    var33_20 = StringDecryptor.a("\u00fd", (Object)this.d, (Object)v18, (long)-9213489381505424151L, (long)var3_2);
                                                                                                }
                                                                                                catch (RuntimeException var34_22) {
                                                                                                    v19 = new Object[3];
                                                                                                    v19[2] = new Object[]{var34_22.toString()};
                                                                                                    v19[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
                                                                                                    v19[0] = var14_9;
                                                                                                    StringDecryptor.a("\u00fd", (Object)this, (Object)v19, (long)-9127570548889820256L, (long)var3_2);
                                                                                                    this.i = this.p + 1;
                                                                                                    return null;
                                                                                                }
                                                                                                if (var3_2 < 0L || var33_20 == null) break block185;
                                                                                                try {
                                                                                                    if (var3_2 < 0L || var5_4) break block138;
                                                                                                }
                                                                                                catch (RuntimeException v20) {
                                                                                                    throw v20;
                                                                                                }
                                                                                                catch (RuntimeException v21) {
                                                                                                    throw v21;
                                                                                                }
                                                                                                this.h = Math.max(1, this.p - StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)var33_20, (long)-9066441847879092657L, (long)var3_2), (long)-9080919694695691842L, (long)var3_2));
                                                                                            }
                                                                                            v22 = this;
                                                                                            v23 /* !! */  = var30_18;
                                                                                            if (var3_2 >= 0L) {
                                                                                                if (v23 /* !! */  != false) {
                                                                                                    block139: {
                                                                                                        try {
                                                                                                            ++v22.y;
                                                                                                            if (StringDecryptor.a("\u00fd", (Object)var33_20, (long)-9112073431152706510L, (long)var3_2) == null) break block139;
                                                                                                        }
                                                                                                        catch (RuntimeException v24) {
                                                                                                            throw v24;
                                                                                                        }
                                                                                                        catch (RuntimeException v25) {
                                                                                                            throw v25;
                                                                                                        }
                                                                                                        ++this.z;
                                                                                                    }
                                                                                                    v22 = this;
                                                                                                }
                                                                                                v23 /* !! */  = (CallSite)8507;
                                                                                            }
                                                                                            v26 = new Object[]{};
                                                                                            v27 = var5_4;
                                                                                            if (var3_2 < 0L) { /* pseudo: GOTO lbl229 */ }
                                                                                            if (v27) {
                                                                                                v28 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
                                                                                            } else {
                                                                                                v27 = 25285;
lbl229:
                                                                                                // 2 sources

                                                                                                v28 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
                                                                                            }
                                                                                            v26[0] = v28;
                                                                                            v26[1] = (double)StringDecryptor.a("\u00fd", (Object)var33_20, (long)-9125015192176859710L, (long)var3_2);
                                                                                            v26[2] = this.p - StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)var33_20, (long)-9066441847879092657L, (long)var3_2), (long)-9080919694695691842L, (long)var3_2);
                                                                                            v26[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9049102294372019273L, (long)var3_2);
                                                                                            v26[4] = (int)StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)var33_20, (long)-9066441847879092657L, (long)var3_2), (long)-8998524425624286882L, (long)var3_2), (long)-9102804287355068006L, (long)var3_2);
                                                                                            v29 = v26;
                                                                                            v30 = v26;
                                                                                            v31 = 5;
                                                                                            v32 /* !! */  = StringDecryptor.a("\u00fd", (Object)var33_20, (long)-9205738525072980437L, (long)var3_2);
                                                                                            if (var3_2 < 0L) { /* pseudo: GOTO lbl248 */ }
                                                                                            v29[v31] = (int)v32 /* !! */ ;
                                                                                            v29 = v30;
                                                                                            v30 = v30;
                                                                                            v31 = 0;
                                                                                            if (StringDecryptor.a("\u00fd", (Object)var33_20, (long)-9112073431152706510L, (long)var3_2) == null) {
                                                                                                v33 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
                                                                                            } else {
                                                                                                v32 /* !! */  = (CallSite)17497;
lbl248:
                                                                                                // 2 sources

                                                                                                v33 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
                                                                                            }
                                                                                            v29[v31] = v33;
                                                                                            v30[0] = this.w;
                                                                                            v30[0] = this.x;
                                                                                            v30[0] = this.y;
                                                                                            v30[0] = this.z;
                                                                                            v34 = new Object[3];
                                                                                            v34[2] = v30;
                                                                                            v34[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
                                                                                            v34[0] = var14_9;
                                                                                            StringDecryptor.a("\u00fd", (Object)v22, (Object)v34, (long)-9127570548889820256L, (long)var3_2);
                                                                                            v35 = new Object[3];
                                                                                            v35[2] = var24_14;
                                                                                            v35[1] = var33_20;
                                                                                            v35[0] = (boolean)var5_4;
                                                                                            StringDecryptor.a("\u00fd", (Object)this, (Object)v35, (long)-8999221249763165121L, (long)var3_2);
                                                                                            v36 /* !! */  = var30_18;
                                                                                            if (var3_2 < 0L) { /* pseudo: GOTO lbl272 */ }
                                                                                            if (v36 /* !! */  == false) break block186;
                                                                                            try {
                                                                                                v36 /* !! */  = (CallSite)var5_4;
lbl272:
                                                                                                // 2 sources

                                                                                                if (v36 /* !! */  == false) break block140;
                                                                                            }
                                                                                            catch (RuntimeException v37) {
                                                                                                throw v37;
                                                                                            }
                                                                                            catch (RuntimeException v38) {
                                                                                                throw v38;
                                                                                            }
                                                                                            this.H += StringDecryptor.a("\u00fd", (Object)var33_20, (long)-9125015192176859710L, (long)var3_2);
                                                                                            v39 = var33_20;
                                                                                            v40 = var30_18;
                                                                                            if (var3_2 <= 0L) break block141;
                                                                                            if (v40 == false) break block142;
                                                                                            if (StringDecryptor.a("\u00fd", (Object)v39, (long)-9097024866303616227L, (long)var3_2) == null) break block143;
                                                                                            this.I += StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)var33_20, (long)-9097024866303616227L, (long)var3_2), (long)-9003123741430565288L, (long)var3_2);
                                                                                        }
                                                                                        v39 = var33_20;
                                                                                    }
                                                                                    v40 = var30_18;
                                                                                }
                                                                                if (v40 == false) break block187;
                                                                                try {
                                                                                    if (StringDecryptor.a("\u00fd", (Object)v39, (long)-9112073431152706510L, (long)var3_2) == null) break block140;
                                                                                }
                                                                                catch (RuntimeException v43) {
                                                                                    throw v43;
                                                                                }
                                                                                catch (RuntimeException v44) {
                                                                                    throw v44;
                                                                                }
                                                                                v45 = this;
                                                                                v46 /* !! */  = (int)var30_18;
                                                                                if (var3_2 < 0L) break block144;
                                                                                if (v46 /* !! */  == 0) break block145;
                                                                                if (v45.G >= 0) break block140;
                                                                                this.G = this.p;
                                                                                this.F = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9049102294372019273L, (long)var3_2);
                                                                            }
                                                                            v45 = this;
                                                                        }
                                                                        v46 /* !! */  = this.p + 1;
                                                                    }
                                                                    v45.i = v46 /* !! */ ;
                                                                }
                                                                v39 = var33_20;
                                                            }
                                                            return v39;
                                                        }
                                                        v49 = this;
                                                        if (var30_18 != false) {
                                                            try {
                                                                if (StringDecryptor.a("\u00fd", (Object)v49.d, (Object)new Object[0], (long)-8966690467177186871L, (long)var3_2) != null) break block146;
                                                            }
                                                            catch (RuntimeException v50) {
                                                                throw v50;
                                                            }
                                                            catch (RuntimeException v51) {
                                                                throw v51;
                                                            }
                                                            v49 = this;
                                                        }
                                                        if (v49.p < this.i) break block146;
                                                        var34_23 = null;
                                                        v52 = var5_4;
                                                        if (var30_18 == false) break block149;
                                                        try {
                                                            if (!v52) break block147;
                                                        }
                                                        catch (RuntimeException v53) {
                                                            throw v53;
                                                        }
                                                        catch (RuntimeException v54) {
                                                            throw v54;
                                                        }
                                                        v52 = this.P;
                                                        v55 /* !! */  = var30_18;
                                                        if (var3_2 <= 0L) break block148;
                                                        if (v55 /* !! */  == false) break block149;
                                                        if (v52 < 0) break block147;
                                                        v57 = new Object[10];
                                                        v57[9] = 64.0;
                                                        v57[8] = 1;
                                                        v57[7] = StringDecryptor.a("\u00fd", (Object)var2_3, (long)-8998930510922035055L, (long)var3_2);
                                                        v57[6] = StringDecryptor.a("\u00fd", (Object)var2_3, (long)-9050877209752601298L, (long)var3_2);
                                                        v57[5] = 0;
                                                        v57[4] = null;
                                                        v57[3] = null;
                                                        v57[2] = StringDecryptor.a("\u00fd", (Object)var2_3, (long)-9217724620792700434L, (long)var3_2);
                                                        v57[1] = StringDecryptor.a("\u00fd", (Object)var2_3, (long)-8942788233451020200L, (long)var3_2);
                                                        v57[0] = var26_15;
                                                        var34_23 = StringDecryptor.a("\u00fd", (Object)this, (Object)v57, (long)-9138502504278722659L, (long)var3_2);
                                                        break block150;
                                                    }
                                                    v52 = var5_4;
                                                }
                                                v55 /* !! */  = var30_18;
                                            }
                                            if (var3_2 > 0L) {
                                                if (v55 /* !! */  != false) {
                                                    try {
                                                        if (v52) break block150;
                                                    }
                                                    catch (RuntimeException v58) {
                                                        throw v58;
                                                    }
                                                    catch (RuntimeException v59) {
                                                        throw v59;
                                                    }
                                                    v60 = this;
                                                    if (var30_18 == false) break block151;
                                                    v52 = v60.as;
                                                }
                                                v55 /* !! */  = (CallSite)false;
                                            }
                                            if (v52 < v55 /* !! */ ) break block150;
                                            v60 = this;
                                        }
                                        v62 = new Object[11];
                                        v62[10] = 64.0;
                                        v62[9] = 0.25;
                                        v62[8] = (int)StringDecryptor.a("\u00fd", (Object)var2_3, (long)-9135933852901868284L, (long)var3_2);
                                        v62[7] = StringDecryptor.a("\u00fd", (Object)var2_3, (long)-8998930510922035055L, (long)var3_2);
                                        v62[6] = var28_16;
                                        v62[5] = StringDecryptor.a("\u00fd", (Object)var2_3, (long)-9050877209752601298L, (long)var3_2);
                                        v62[4] = (int)StringDecryptor.a("\u00fd", (Object)var2_3, (long)-9102804287355068006L, (long)var3_2);
                                        v62[3] = StringDecryptor.a("\u00fd", (Object)var2_3, (long)-9137044866404921010L, (long)var3_2);
                                        v62[2] = StringDecryptor.a("\u00fd", (Object)var2_3, (long)-9016395420510027222L, (long)var3_2);
                                        v62[1] = StringDecryptor.a("\u00fd", (Object)var2_3, (long)-9217724620792700434L, (long)var3_2);
                                        v62[0] = StringDecryptor.a("\u00fd", (Object)var2_3, (long)-8942788233451020200L, (long)var3_2);
                                        var34_23 = StringDecryptor.a("\u00fd", (Object)v60, (Object)v62, (long)-9143916046809692227L, (long)var3_2);
                                    }
                                    v63 = new Object[1];
                                    v63[0] = var18_11;
                                    v64 = new Object[2];
                                    v64[1] = var20_12;
                                    v64[0] = new vt_(var2_3, (vD)var34_23, (boolean)var5_4, this.p, (double)StringDecryptor.a("\u00fd", (Object)this.a, (Object)v63, (long)-9144025484528846432L, (long)var3_2), p9.a, this.h, this.s, (List)var31_17, this.f, (boolean)StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-9114672015763763747L, (long)var3_2));
                                    StringDecryptor.a("\u00fd", (Object)this.d, (Object)v64, (long)-9052235996990859038L, (long)var3_2);
                                    v65 = this;
                                    v66 /* !! */  = var30_18;
                                    if (var3_2 < 0L) { /* pseudo: GOTO lbl436 */ }
                                    if (v66 /* !! */  == false) break block154;
                                    try {
                                        v65 = v65;
                                        v66 /* !! */  = (CallSite)(v65.w + 1);
lbl436:
                                        // 2 sources

                                        v65.w = (int)v66 /* !! */ ;
                                        if (!var5_4) break block152;
                                    }
                                    catch (RuntimeException v67) {
                                        throw v67;
                                    }
                                    catch (RuntimeException v68) {
                                        throw v68;
                                    }
                                    v69 = this;
                                    v70 /* !! */  = (int)var30_18;
                                    if (var3_2 < 0L) break block153;
                                    if (v70 /* !! */  == 0) break block154;
                                    if (v69.E >= 0) break block152;
                                    this.E = this.p;
                                    this.D = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9049102294372019273L, (long)var3_2);
                                }
                                v69 = this;
                            }
                            v70 /* !! */  = 21674;
                        }
                        v73 = new Object[]{};
                        v74 = var5_4;
                        if (var3_2 <= 0L) { /* pseudo: GOTO lbl470 */ }
                        if (v74) {
                            v75 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
                        } else {
                            v74 = 25285;
lbl470:
                            // 2 sources

                            v75 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
                        }
                        v73[0] = v75;
                        v73[1] = this.w;
                        v73[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9049102294372019273L, (long)var3_2);
                        v73[3] = (int)StringDecryptor.a("\u00fd", (Object)var2_3, (long)-9063687940088440999L, (long)var3_2);
                        v73[4] = (int)StringDecryptor.a("\u00fd", (Object)var2_3, (long)-9047119356319934641L, (long)var3_2);
                        v76 = new Object[2];
                        v76[1] = StringDecryptor.a("\u00fd", (Object)var2_3, (long)-9050877209752601298L, (long)var3_2);
                        v76[0] = var16_10;
                        v73[5] = StringDecryptor.a("r", (Object)v76, (long)-9018578258489047971L, (long)var3_2);
                        v77 = new Object[2];
                        v77[1] = StringDecryptor.a("\u00fd", (Object)var2_3, (long)-8998930510922035055L, (long)var3_2);
                        v77[0] = var16_10;
                        v73[0] = StringDecryptor.a("r", (Object)v77, (long)-9018578258489047971L, (long)var3_2);
                        v78 = v73;
                        v79 = v73;
                        v80 = 0;
                        v81 = var2_3;
                        v82 = -9053966980173709345L;
                        v83 = var3_2;
                        if (var3_2 < 0L) { /* pseudo: GOTO lbl512 */ }
                        v84 = new Object[2];
                        v84[1] = StringDecryptor.a("\u00fd", (Object)v81, (long)v82, (long)v83);
                        v84[0] = var16_10;
                        v85 = StringDecryptor.a("r", (Object)v84, (long)-9018578258489047971L, (long)var3_2);
                        if (var30_18 == false) break block188;
                        try {
                            v78[v80] = v85;
                            v79[0] = (double)StringDecryptor.a("\u00fd", (Object)var2_3, (long)-9039578954939192921L, (long)var3_2);
                            v79[0] = (double)StringDecryptor.a("\u00fd", (Object)var2_3, (long)-8864769451580290568L, (long)var3_2);
                            v78 = v79;
                            v79 = v79;
                            v80 = 0;
                            v81 = var2_3;
                            v82 = -9135933852901868284L;
                            v83 = var3_2;
lbl512:
                            // 2 sources

                            v78[v80] = (int)StringDecryptor.a("\u00fd", (Object)v81, (long)v82, (long)v83);
                            v86 = v79;
                            v87 = v79;
                            v88 = 0;
                            v89 = var31_17.size();
                            if (var3_2 < 0L) break block155;
                            v86[v88] = v89;
                            v86 = v87;
                            v87 = v87;
                            v88 = 0;
                            if (var34_23 != null) break block156;
                        }
                        catch (RuntimeException v90) {
                            throw v90;
                        }
                        catch (RuntimeException v91) {
                            throw v91;
                        }
                        v85 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
                        break block188;
                    }
                    v89 = 12861;
                }
                v85 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
            }
            v86[v88] = v85;
            v92 = new Object[3];
            v92[2] = v87;
            v92[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
            v92[0] = var14_9;
            StringDecryptor.a("\u00fd", (Object)v69, (Object)v92, (long)-9127570548889820256L, (long)var3_2);
        }
        return null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String b(Object[] objectArray) {
        StringBuilder stringBuilder;
        block140: {
            Object object;
            StringBuilder stringBuilder2;
            long l;
            block139: {
                CallSite callSite;
                block128: {
                    CallSite callSite2;
                    long l10;
                    block138: {
                        long l11;
                        vt_ vt_2;
                        block125: {
                            block126: {
                                vt_ vt_3;
                                CallSite callSite3;
                                int n;
                                int n10;
                                vD vD2;
                                block137: {
                                    Object object2;
                                    block136: {
                                        List list;
                                        block123: {
                                            CallSite callSite4;
                                            block134: {
                                                block135: {
                                                    CallSite callSite5;
                                                    block122: {
                                                        block121: {
                                                            long l12;
                                                            block131: {
                                                                block132: {
                                                                    double d;
                                                                    block113: {
                                                                        String string;
                                                                        Object[] objectArray2;
                                                                        String string2;
                                                                        Locale locale;
                                                                        StringBuilder stringBuilder3;
                                                                        block133: {
                                                                            block114: {
                                                                                int n11;
                                                                                block115: {
                                                                                    Vec3 vec3;
                                                                                    block129: {
                                                                                        double d9;
                                                                                        block110: {
                                                                                            String string3;
                                                                                            StringBuilder stringBuilder4;
                                                                                            block130: {
                                                                                                block111: {
                                                                                                    int n12;
                                                                                                    block112: {
                                                                                                        vt_2 = (vt_)objectArray[0];
                                                                                                        vD2 = (vD)objectArray[1];
                                                                                                        list = (List)objectArray[2];
                                                                                                        n10 = ((Boolean)objectArray[3]).booleanValue();
                                                                                                        l = (Long)objectArray[4];
                                                                                                        n = (Integer)objectArray[5];
                                                                                                        vec3 = (Vec3)objectArray[6];
                                                                                                        long l13 = l = bb ^ l;
                                                                                                        l10 = l13 ^ 0x1700E1B9EE37L;
                                                                                                        l12 = l13 ^ 0x78B9745A1BCCL;
                                                                                                        l11 = l13 ^ 0x191696097DD3L;
                                                                                                        callSite3 = StringDecryptor.a("\u00fd", (Object)vt_2, (long)-1086883120123970902L, (long)l);
                                                                                                        stringBuilder2 = new StringBuilder();
                                                                                                        callSite = StringDecryptor.a("r", (long)-1087875733623614509L, (long)l);
                                                                                                        object2 = StringDecryptor.a("\u00fd", (Object)vt_2, (long)-1114200865684980298L, (long)l);
                                                                                                        if (callSite == false) break block129;
                                                                                                        try {
                                                                                                            if (object2 == n10) break block110;
                                                                                                        }
                                                                                                        catch (RuntimeException runtimeException) {
                                                                                                            throw runtimeException;
                                                                                                        }
                                                                                                        catch (RuntimeException runtimeException) {
                                                                                                            throw runtimeException;
                                                                                                        }
                                                                                                        stringBuilder4 = stringBuilder2;
                                                                                                        n12 = n10;
                                                                                                        if (l <= 0L) break block111;
                                                                                                        if (n12 == 0) break block112;
                                                                                                        string3 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                                                                                                        break block130;
                                                                                                    }
                                                                                                    n12 = 25285;
                                                                                                }
                                                                                                string3 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                                                                                            }
                                                                                            Object[] objectArray3 = new Object[3];
                                                                                            objectArray3[2] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>" + string3;
                                                                                            objectArray3[1] = stringBuilder4;
                                                                                            objectArray3[0] = l10;
                                                                                            StringDecryptor.a("r", (Object)objectArray3, (long)-939036426766686554L, (long)l);
                                                                                        }
                                                                                        object2 = (d9 = vec3.distanceToSqr((Vec3)((Object)StringDecryptor.a("\u00fd", (Object)vD2, (long)-1040156588421345574L, (long)l))) - 0.0025000000000000005) == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
                                                                                    }
                                                                                    callSite4 = callSite;
                                                                                    if (l < 0L) break block131;
                                                                                    if (callSite4 == false) break block132;
                                                                                    try {
                                                                                        if (object2 <= 0) break block113;
                                                                                    }
                                                                                    catch (RuntimeException runtimeException) {
                                                                                        throw runtimeException;
                                                                                    }
                                                                                    catch (RuntimeException runtimeException) {
                                                                                        throw runtimeException;
                                                                                    }
                                                                                    stringBuilder3 = stringBuilder2;
                                                                                    locale = Locale.ROOT;
                                                                                    string2 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                                                                                    Object[] objectArray4 = new Object[3];
                                                                                    objectArray4[0] = vec3.distanceTo((Vec3)((Object)StringDecryptor.a("\u00fd", (Object)vD2, (long)-1040156588421345574L, (long)l)));
                                                                                    Object[] objectArray5 = objectArray4;
                                                                                    objectArray2 = objectArray4;
                                                                                    int n13 = 1;
                                                                                    n11 = n10;
                                                                                    if (l < 0L) break block114;
                                                                                    if (n11 == 0) break block115;
                                                                                    string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                                                                                    break block133;
                                                                                }
                                                                                n11 = 30919;
                                                                            }
                                                                            string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                                                                        }
                                                                        objectArray5[n13] = string;
                                                                        objectArray2[2] = Math.sqrt(0.0025000000000000005);
                                                                        Object[] objectArray6 = new Object[3];
                                                                        objectArray6[2] = String.format(locale, string2, objectArray2);
                                                                        objectArray6[1] = stringBuilder3;
                                                                        objectArray6[0] = l10;
                                                                        StringDecryptor.a("r", (Object)objectArray6, (long)-939036426766686554L, (long)l);
                                                                    }
                                                                    object2 = (d = ((Vec3)((Object)StringDecryptor.a("\u00fd", (Object)callSite3, (long)-1087289072503217307L, (long)l))).distanceToSqr((Vec3)((Object)StringDecryptor.a("\u00fd", (Object)vD2, (long)-1087289072503217307L, (long)l))) - 1.0E-4) == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                                                                }
                                                                callSite4 = callSite;
                                                            }
                                                            if (l > 0L) {
                                                                if (callSite4 != false) {
                                                                    block116: {
                                                                        try {
                                                                            if (object2 <= 0) break block116;
                                                                        }
                                                                        catch (RuntimeException runtimeException) {
                                                                            throw runtimeException;
                                                                        }
                                                                        catch (RuntimeException runtimeException) {
                                                                            throw runtimeException;
                                                                        }
                                                                        Object[] objectArray7 = new Object[3];
                                                                        objectArray7[0] = ((Vec3)((Object)StringDecryptor.a("\u00fd", (Object)callSite3, (long)-1087289072503217307L, (long)l))).distanceTo((Vec3)((Object)StringDecryptor.a("\u00fd", (Object)vD2, (long)-1087289072503217307L, (long)l)));
                                                                        Object[] objectArray8 = new Object[2];
                                                                        objectArray8[1] = StringDecryptor.a("\u00fd", (Object)vD2, (long)-1087289072503217307L, (long)l);
                                                                        objectArray8[0] = l12;
                                                                        objectArray7[1] = StringDecryptor.a("r", (Object)objectArray8, (long)-1070767221440350295L, (long)l);
                                                                        objectArray7[2] = Math.sqrt(1.0E-4);
                                                                        Object[] objectArray9 = new Object[3];
                                                                        objectArray9[2] = String.format(Locale.ROOT, "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>", objectArray7);
                                                                        objectArray9[1] = stringBuilder2;
                                                                        objectArray9[0] = l10;
                                                                        StringDecryptor.a("r", (Object)objectArray9, (long)-939036426766686554L, (long)l);
                                                                    }
                                                                    object2 = Objects.equals(StringDecryptor.a("\u00fd", (Object)callSite3, (long)-1068733980895612450L, (long)l), StringDecryptor.a("\u00fd", (Object)vD2, (long)-1068733980895612450L, (long)l));
                                                                }
                                                                callSite4 = callSite;
                                                            }
                                                            if (l >= 0L) {
                                                                if (callSite4 != false) {
                                                                    block117: {
                                                                        try {
                                                                            if (object2 != false) break block117;
                                                                        }
                                                                        catch (RuntimeException runtimeException) {
                                                                            throw runtimeException;
                                                                        }
                                                                        catch (RuntimeException runtimeException) {
                                                                            throw runtimeException;
                                                                        }
                                                                        Object[] objectArray10 = new Object[3];
                                                                        objectArray10[2] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                                                                        objectArray10[1] = stringBuilder2;
                                                                        objectArray10[0] = l10;
                                                                        StringDecryptor.a("r", (Object)objectArray10, (long)-939036426766686554L, (long)l);
                                                                    }
                                                                    object2 = Objects.equals(StringDecryptor.a("\u00fd", (Object)callSite3, (long)-952794844018138438L, (long)l), StringDecryptor.a("\u00fd", (Object)vD2, (long)-952794844018138438L, (long)l));
                                                                }
                                                                callSite4 = callSite;
                                                            }
                                                            if (l > 0L) {
                                                                if (callSite4 != false) {
                                                                    double d;
                                                                    block118: {
                                                                        try {
                                                                            if (object2 != false) break block118;
                                                                        }
                                                                        catch (RuntimeException runtimeException) {
                                                                            throw runtimeException;
                                                                        }
                                                                        catch (RuntimeException runtimeException) {
                                                                            throw runtimeException;
                                                                        }
                                                                        Object[] objectArray11 = new Object[3];
                                                                        objectArray11[2] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                                                                        objectArray11[1] = stringBuilder2;
                                                                        objectArray11[0] = l10;
                                                                        StringDecryptor.a("r", (Object)objectArray11, (long)-939036426766686554L, (long)l);
                                                                    }
                                                                    object2 = (d = ((Vec3)((Object)StringDecryptor.a("\u00fd", (Object)callSite3, (long)-1148249395951397972L, (long)l))).distanceToSqr((Vec3)((Object)StringDecryptor.a("\u00fd", (Object)vD2, (long)-1148249395951397972L, (long)l))) - 0.0025000000000000005) == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                                                                }
                                                                callSite4 = callSite;
                                                            }
                                                            if (l >= 0L) {
                                                                if (callSite4 != false) {
                                                                    double d;
                                                                    block119: {
                                                                        try {
                                                                            if (object2 <= 0) break block119;
                                                                        }
                                                                        catch (RuntimeException runtimeException) {
                                                                            throw runtimeException;
                                                                        }
                                                                        catch (RuntimeException runtimeException) {
                                                                            throw runtimeException;
                                                                        }
                                                                        Object[] objectArray12 = new Object[3];
                                                                        objectArray12[2] = String.format(Locale.ROOT, "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>", ((Vec3)((Object)StringDecryptor.a("\u00fd", (Object)callSite3, (long)-1148249395951397972L, (long)l))).distanceTo((Vec3)((Object)StringDecryptor.a("\u00fd", (Object)vD2, (long)-1148249395951397972L, (long)l))));
                                                                        objectArray12[1] = stringBuilder2;
                                                                        objectArray12[0] = l10;
                                                                        StringDecryptor.a("r", (Object)objectArray12, (long)-939036426766686554L, (long)l);
                                                                    }
                                                                    object2 = (d = ((Vec3)((Object)StringDecryptor.a("\u00fd", (Object)callSite3, (long)-1032004663358501845L, (long)l))).distanceToSqr((Vec3)((Object)StringDecryptor.a("\u00fd", (Object)vD2, (long)-1032004663358501845L, (long)l))) - 0.0025000000000000005) == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                                                                }
                                                                callSite4 = callSite;
                                                            }
                                                            if (l >= 0L) {
                                                                if (callSite4 != false) {
                                                                    CallSite callSite6;
                                                                    block120: {
                                                                        try {
                                                                            if (object2 <= 0) break block120;
                                                                        }
                                                                        catch (RuntimeException runtimeException) {
                                                                            throw runtimeException;
                                                                        }
                                                                        catch (RuntimeException runtimeException) {
                                                                            throw runtimeException;
                                                                        }
                                                                        Object[] objectArray13 = new Object[3];
                                                                        objectArray13[0] = ((Vec3)((Object)StringDecryptor.a("\u00fd", (Object)callSite3, (long)-1032004663358501845L, (long)l))).distanceTo((Vec3)((Object)StringDecryptor.a("\u00fd", (Object)vD2, (long)-1032004663358501845L, (long)l)));
                                                                        Object[] objectArray14 = new Object[2];
                                                                        objectArray14[1] = StringDecryptor.a("\u00fd", (Object)vD2, (long)-1032004663358501845L, (long)l);
                                                                        objectArray14[0] = l12;
                                                                        objectArray13[1] = StringDecryptor.a("r", (Object)objectArray14, (long)-1070767221440350295L, (long)l);
                                                                        objectArray13[2] = Math.sqrt(0.0025000000000000005);
                                                                        Object[] objectArray15 = new Object[3];
                                                                        objectArray15[2] = String.format(Locale.ROOT, "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>", objectArray13);
                                                                        objectArray15[1] = stringBuilder2;
                                                                        objectArray15[0] = l10;
                                                                        StringDecryptor.a("r", (Object)objectArray15, (long)-939036426766686554L, (long)l);
                                                                    }
                                                                    object2 = (callSite6 = StringDecryptor.a("\u00fd", (Object)callSite3, (long)-1046881390242964909L, (long)l) - StringDecryptor.a("\u00fd", (Object)vD2, (long)-1046881390242964909L, (long)l)) == 0 ? 0 : (callSite6 > 0 ? 1 : -1);
                                                                }
                                                                callSite4 = callSite;
                                                            }
                                                            if (l > 0L) {
                                                                if (callSite4 != false) {
                                                                    try {
                                                                        if (object2 != false) break block121;
                                                                    }
                                                                    catch (RuntimeException runtimeException) {
                                                                        throw runtimeException;
                                                                    }
                                                                    catch (RuntimeException runtimeException) {
                                                                        throw runtimeException;
                                                                    }
                                                                    reference cfr_temp_5 = StringDecryptor.a("\u00fd", (Object)callSite3, (long)-644490701474891252L, (long)l) - StringDecryptor.a("\u00fd", (Object)vD2, (long)-644490701474891252L, (long)l);
                                                                    object2 = cfr_temp_5 == 0 ? 0 : (cfr_temp_5 > 0 ? 1 : -1);
                                                                }
                                                                callSite4 = callSite;
                                                            }
                                                            if (l < 0L) break block134;
                                                            if (callSite4 != false) {
                                                                try {
                                                                    if (object2 == false) break block122;
                                                                }
                                                                catch (RuntimeException runtimeException) {
                                                                    throw runtimeException;
                                                                }
                                                                catch (RuntimeException runtimeException) {
                                                                    throw runtimeException;
                                                                }
                                                            }
                                                            break block135;
                                                        }
                                                        Object[] objectArray16 = new Object[3];
                                                        objectArray16[2] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                                                        objectArray16[1] = stringBuilder2;
                                                        objectArray16[0] = l10;
                                                        StringDecryptor.a("r", (Object)objectArray16, (long)-939036426766686554L, (long)l);
                                                    }
                                                    object2 = (callSite5 = StringDecryptor.a("\u00fd", (Object)callSite3, (long)-1109216786916699596L, (long)l) - StringDecryptor.a("\u00fd", (Object)vD2, (long)-1109216786916699596L, (long)l)) == 0 ? 0 : (callSite5 > 0 ? 1 : -1);
                                                }
                                                if (l <= 0L) break block136;
                                                callSite4 = callSite;
                                            }
                                            if (callSite4 == false) break block136;
                                            try {
                                                if (object2 == false) break block123;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                throw runtimeException;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                throw runtimeException;
                                            }
                                            Object[] objectArray17 = new Object[3];
                                            objectArray17[2] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                                            objectArray17[1] = stringBuilder2;
                                            objectArray17[0] = l10;
                                            StringDecryptor.a("r", (Object)objectArray17, (long)-939036426766686554L, (long)l);
                                        }
                                        vt_3 = vt_2;
                                        if (l <= 0L || callSite == false) break block137;
                                        object2 = StringDecryptor.a("\u00fd", (Object)vt_3, (long)-877705548426882602L, (long)l).equals(list);
                                    }
                                    if (object2 == false) {
                                        Object[] objectArray18 = new Object[3];
                                        objectArray18[2] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                                        objectArray18[1] = stringBuilder2;
                                        objectArray18[0] = l10;
                                        StringDecryptor.a("r", (Object)objectArray18, (long)-939036426766686554L, (long)l);
                                    }
                                    vt_3 = vt_2;
                                }
                                if (StringDecryptor.a("\u00fd", (Object)vt_3, (long)-970605509593158985L, (long)l) != this.f) {
                                    Object[] objectArray19 = new Object[3];
                                    objectArray19[2] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                                    objectArray19[1] = stringBuilder2;
                                    objectArray19[0] = l10;
                                    StringDecryptor.a("r", (Object)objectArray19, (long)-939036426766686554L, (long)l);
                                }
                                object = n10;
                                if (callSite != false) {
                                    CallSite callSite7;
                                    block124: {
                                        try {
                                            if (object != 0) break block124;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw runtimeException;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw runtimeException;
                                        }
                                        object = StringDecryptor.a("\u00fd", (Object)callSite3, (long)-984006268537204114L, (long)l) + n;
                                        callSite2 = callSite;
                                        if (l < 0L) break block125;
                                        if (callSite2 == false) break block126;
                                        if (object == StringDecryptor.a("\u00fd", (Object)vD2, (long)-984006268537204114L, (long)l)) break block124;
                                        Object[] objectArray20 = new Object[3];
                                        objectArray20[2] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                                        objectArray20[1] = stringBuilder2;
                                        objectArray20[0] = l10;
                                        StringDecryptor.a("r", (Object)objectArray20, (long)-939036426766686554L, (long)l);
                                    }
                                    object = (callSite7 = StringDecryptor.a("\u00fd", (Object)callSite3, (long)-970940373123699668L, (long)l) - StringDecryptor.a("\u00fd", (Object)vD2, (long)-970940373123699668L, (long)l)) == 0 ? 0 : (callSite7 > 0 ? 1 : -1);
                                }
                            }
                            callSite2 = callSite;
                        }
                        if (l <= 0L) break block138;
                        if (callSite2 != false) {
                            block127: {
                                try {
                                    if (object == 0) break block127;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw runtimeException;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw runtimeException;
                                }
                                Object[] objectArray21 = new Object[3];
                                objectArray21[2] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                                objectArray21[1] = stringBuilder2;
                                objectArray21[0] = l10;
                                StringDecryptor.a("r", (Object)objectArray21, (long)-939036426766686554L, (long)l);
                            }
                            Object[] objectArray22 = new Object[1];
                            objectArray22[0] = l11;
                            reference cfr_temp_8 = StringDecryptor.a("\u00fd", (Object)vt_2, (long)-1026286354126731707L, (long)l) - StringDecryptor.a("\u00fd", (Object)this.a, (Object)objectArray22, (long)-941910391593596332L, (long)l);
                            object = cfr_temp_8 == 0 ? 0 : (cfr_temp_8 > 0 ? 1 : -1);
                        }
                        if (l < 0L) break block139;
                        callSite2 = callSite;
                    }
                    if (callSite2 == false) break block139;
                    try {
                        if (object == 0) break block128;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    Object[] objectArray23 = new Object[3];
                    objectArray23[2] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                    objectArray23[1] = stringBuilder2;
                    objectArray23[0] = l10;
                    StringDecryptor.a("r", (Object)objectArray23, (long)-939036426766686554L, (long)l);
                }
                stringBuilder = stringBuilder2;
                if (callSite == false) break block140;
                object = stringBuilder.isEmpty();
            }
            if (l <= 0L) return "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
            if (object != 0) {
                return "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
            }
            stringBuilder = stringBuilder2;
        }
        String string = stringBuilder.toString();
        return string;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void n(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringBuilder stringBuilder = (StringBuilder)objectArray[1];
        String string = (String)objectArray[2];
        l = bb ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)2280330231887182993L, (long)l);
        StringBuilder stringBuilder2 = stringBuilder;
        if (callSite != false) {
            block6: {
                try {
                    if (stringBuilder2.isEmpty()) break block6;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                stringBuilder.append("<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.n>");
            }
            stringBuilder2 = stringBuilder.append(string);
        }
    }

    private static String c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        Vec3 vec3 = (Vec3)objectArray[1];
        return String.format(Locale.ROOT, "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.c>", vec3.x, vec3.y, vec3.z);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void o(Object[] objectArray) {
        String string;
        Object[] objectArray2;
        int n;
        long l;
        long l10;
        block41: {
            double d;
            Object[] objectArray3;
            double d9;
            ItemStack itemStack2;
            CallSite callSite;
            long l11;
            long l12;
            long l13;
            Vec3 vec3;
            Vec3 vec32;
            block40: {
                o4 o42;
                block39: {
                    block31: {
                        Object object;
                        block38: {
                            vx_ vx_2;
                            block37: {
                                block30: {
                                    Object object2;
                                    block36: {
                                        o4 o43;
                                        block35: {
                                            block29: {
                                                double d10;
                                                block34: {
                                                    Vec3 vec33;
                                                    block33: {
                                                        block28: {
                                                            vec32 = (Vec3)objectArray[0];
                                                            vec3 = (Vec3)objectArray[1];
                                                            l10 = (Long)objectArray[2];
                                                            long l14 = l10 = bb ^ l10;
                                                            long l15 = l14 ^ 0x13F2B02FA6ABL;
                                                            int n10 = (int)(l15 >>> 32);
                                                            int n11 = (int)(l15 << 32 >>> 48);
                                                            int n12 = (int)(l15 << 48 >>> 48);
                                                            l13 = l14 ^ 0x473D293F6655L;
                                                            l12 = l14 ^ 0x77BB41A5AD30L;
                                                            l = l14 ^ 0x7C5E83FDED3L;
                                                            l11 = l14 ^ 0x126E28411E57L;
                                                            callSite = StringDecryptor.a("r", (long)4970779064545315989L, (long)l10);
                                                            if (StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)4938879978429466837L, (long)l10) == false) {
                                                                return;
                                                            }
                                                            itemStack2 = o4.l.player.getMainHandItem();
                                                            Object[] objectArray4 = new Object[4];
                                                            objectArray4[3] = (int)((char)n12);
                                                            objectArray4[2] = n11;
                                                            objectArray4[1] = n10;
                                                            objectArray4[0] = itemStack -> {
                                                                boolean bl;
                                                                long l = bb ^ 0x2A4459FA949AL;
                                                                try {
                                                                    bl = itemStack.getItem() == Items.ENDER_PEARL;
                                                                }
                                                                catch (RuntimeException runtimeException) {
                                                                    throw new RuntimeException(runtimeException);
                                                                }
                                                                return bl;
                                                            };
                                                            n = tr_.c(objectArray4);
                                                            vec33 = this.B;
                                                            if (callSite != false) break block33;
                                                            try {
                                                                if (vec33 != null) break block28;
                                                            }
                                                            catch (RuntimeException runtimeException) {
                                                                throw runtimeException;
                                                            }
                                                            catch (RuntimeException runtimeException) {
                                                                throw runtimeException;
                                                            }
                                                            d10 = 0.0;
                                                            break block34;
                                                        }
                                                        vec33 = vec32;
                                                    }
                                                    d10 = vec33.distanceTo(this.B);
                                                }
                                                d9 = d10;
                                                this.B = vec32;
                                                objectArray3 = new Object[19];
                                                objectArray3[0] = this.p;
                                                objectArray3[1] = 100;
                                                o43 = this;
                                                if (callSite != false) break block35;
                                                try {
                                                    if (o43.L != null) break block29;
                                                }
                                                catch (RuntimeException runtimeException) {
                                                    throw runtimeException;
                                                }
                                                catch (RuntimeException runtimeException) {
                                                    throw runtimeException;
                                                }
                                                object2 = "none";
                                                break block36;
                                            }
                                            o43 = this;
                                        }
                                        object2 = "held " + (o43.p - this.A) + "t";
                                    }
                                    objectArray3[2] = object2;
                                    vx_2 = this.s;
                                    if (callSite != false) break block37;
                                    try {
                                        if (vx_2 != null) break block30;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw runtimeException;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw runtimeException;
                                    }
                                    object = "none";
                                    break block38;
                                }
                                vx_2 = this.s;
                            }
                            object = StringDecryptor.a("\u00fd", (Object)vx_2, (long)4987592249288767154L, (long)l10);
                        }
                        objectArray3[3] = object;
                        o42 = this;
                        if (callSite != false) break block39;
                        try {
                            if (o42.s != null) break block31;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        d = 0.0;
                        break block40;
                    }
                    o42 = this;
                }
                d = ((ha_)((Object)StringDecryptor.a("\u00fd", (Object)o42.a, (Object)new Object[0], (long)5186526763345398769L, (long)l10))).c(new Object[]{StringDecryptor.a("\u00fd", (Object)this.s, (long)5184716596173995473L, (long)l10)});
            }
            objectArray3[4] = d;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l11;
            objectArray3[5] = ((ha_)((Object)StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)5186526763345398769L, (long)l10))).b(objectArray5);
            objectArray3[6] = this.Q;
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = vec32;
            objectArray6[0] = l12;
            objectArray3[7] = StringDecryptor.a("r", (Object)objectArray6, (long)5179088859003470165L, (long)l10);
            objectArray3[8] = d9;
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = vec3;
            objectArray7[0] = l12;
            objectArray3[9] = StringDecryptor.a("r", (Object)objectArray7, (long)5179088859003470165L, (long)l10);
            Object[] objectArray8 = new Object[2];
            objectArray8[1] = vec32;
            objectArray8[0] = l13;
            Object[] objectArray9 = new Object[2];
            objectArray9[1] = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)5083267983335515227L, (long)l10);
            objectArray9[0] = l12;
            objectArray3[10] = StringDecryptor.a("r", (Object)objectArray9, (long)5179088859003470165L, (long)l10);
            Object[] objectArray10 = objectArray3;
            objectArray2 = objectArray3;
            int n13 = 11;
            string = itemStack2.getItem().toString();
            if (callSite == false) {
                block32: {
                    try {
                        objectArray10[n13] = string;
                        objectArray10 = objectArray2;
                        objectArray2 = objectArray2;
                        n13 = 12;
                        if (!o4.l.player.getCooldowns().isOnCooldown(itemStack2)) break block32;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    string = " (on cooldown)";
                    break block41;
                }
                string = "";
            }
        }
        objectArray10[n13] = string;
        objectArray2[13] = n;
        objectArray2[14] = o4.l.player.getInventory().getSelectedSlot();
        objectArray2[15] = this.w;
        objectArray2[16] = this.x;
        objectArray2[17] = this.y;
        objectArray2[18] = this.z;
        Object[] objectArray11 = new Object[3];
        objectArray11[2] = objectArray2;
        objectArray11[1] = "pearl t=%d/%d: plan %s, aim %s (%.3f deg off, tolerance %.3f, settle %d), eye %s step %.3fb, known movement %s, window %s, hand %s%s, pearl slot %d (selected %d), searches %d/%d/%d/%d sub/cancel/deliver/solve";
        objectArray11[0] = l;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray11, (long)4925840446564607656L, (long)l10);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void p(Object[] objectArray) {
        String string;
        Object[] objectArray2;
        long l;
        long l10;
        block40: {
            Entity entity;
            block39: {
                block31: {
                    Object object;
                    Object[] objectArray3;
                    double d;
                    CallSite callSite;
                    long l11;
                    vx_ vx_2;
                    boolean bl;
                    Vec3 vec3;
                    Vec3 vec32;
                    block38: {
                        vx_ vx_3;
                        block37: {
                            block30: {
                                Object object2;
                                block36: {
                                    Object object3;
                                    block34: {
                                        vA vA2;
                                        block35: {
                                            block29: {
                                                double d9;
                                                int n;
                                                block33: {
                                                    Vec3 vec33;
                                                    block32: {
                                                        block28: {
                                                            vec32 = (Vec3)objectArray[0];
                                                            vec3 = (Vec3)objectArray[1];
                                                            n = (Integer)objectArray[2];
                                                            l10 = (Long)objectArray[3];
                                                            bl = (Boolean)objectArray[4];
                                                            vx_2 = (vx_)objectArray[5];
                                                            long l12 = l10 = bb ^ l10;
                                                            l11 = l12 ^ 0x235713B77792L;
                                                            l = l12 ^ 0x5329BA2D0471L;
                                                            callSite = StringDecryptor.a("r", (long)-7153601703764967539L, (long)l10);
                                                            o4 o42 = this;
                                                            if (callSite != false) {
                                                                try {
                                                                    if (StringDecryptor.a("\u00fd", (Object)o42.a, (Object)new Object[0], (long)-7050321719373786505L, (long)l10) == false) {
                                                                        return;
                                                                    }
                                                                }
                                                                catch (RuntimeException runtimeException) {
                                                                    throw runtimeException;
                                                                }
                                                                catch (RuntimeException runtimeException) {
                                                                    throw runtimeException;
                                                                }
                                                                o42 = this;
                                                            }
                                                            vec33 = o42.B;
                                                            if (callSite == false) break block32;
                                                            try {
                                                                if (vec33 != null) break block28;
                                                            }
                                                            catch (RuntimeException runtimeException) {
                                                                throw runtimeException;
                                                            }
                                                            catch (RuntimeException runtimeException) {
                                                                throw runtimeException;
                                                            }
                                                            d9 = 0.0;
                                                            break block33;
                                                        }
                                                        vec33 = vec32;
                                                    }
                                                    d9 = vec33.distanceTo(this.B);
                                                }
                                                d = d9;
                                                this.B = vec32;
                                                Object[] objectArray4 = new Object[]{};
                                                objectArray4[0] = this.p;
                                                Object[] objectArray5 = objectArray4;
                                                objectArray3 = objectArray4;
                                                int n10 = 1;
                                                object3 = n;
                                                if (l10 < 0L) break block34;
                                                objectArray5[n10] = object3;
                                                objectArray5 = objectArray3;
                                                objectArray3 = objectArray3;
                                                n10 = 2;
                                                vA2 = this.am;
                                                if (callSite == false) break block35;
                                                try {
                                                    if (vA2 != null) break block29;
                                                }
                                                catch (RuntimeException runtimeException) {
                                                    throw runtimeException;
                                                }
                                                catch (RuntimeException runtimeException) {
                                                    throw runtimeException;
                                                }
                                                object2 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.p>";
                                                break block36;
                                            }
                                            vA2 = this.am;
                                        }
                                        object3 = StringDecryptor.a("\u00fd", (Object)vA2, (long)-7106662731615556949L, (long)l10) - (this.p - this.an);
                                    }
                                    object2 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.p>" + object3 + "t";
                                }
                                objectArray5[n10] = object2;
                                vx_3 = this.s;
                                if (callSite == false) break block37;
                                try {
                                    if (vx_3 != null) break block30;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw runtimeException;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw runtimeException;
                                }
                                object = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.p>";
                                break block38;
                            }
                            vx_3 = this.s;
                        }
                        object = StringDecryptor.a("\u00fd", (Object)vx_3, (long)-6947602500362179568L, (long)l10);
                    }
                    objectArray3[3] = object;
                    objectArray3[4] = vx_2;
                    Object[] objectArray6 = new Object[2];
                    objectArray6[1] = vec32;
                    objectArray6[0] = l11;
                    objectArray3[5] = StringDecryptor.a("r", (Object)objectArray6, (long)-7098371147740800009L, (long)l10);
                    objectArray3[0] = d;
                    Object[] objectArray7 = new Object[2];
                    objectArray7[1] = vec3;
                    objectArray7[0] = l11;
                    objectArray3[0] = StringDecryptor.a("r", (Object)objectArray7, (long)-7098371147740800009L, (long)l10);
                    objectArray3[0] = bl;
                    Object[] objectArray8 = objectArray3;
                    objectArray2 = objectArray3;
                    int n = 0;
                    entity = o4.l.player;
                    if (l10 < 0L || callSite == false) break block39;
                    try {
                        objectArray8[n] = entity.getInventory().getSelectedSlot();
                        objectArray8 = objectArray2;
                        objectArray2 = objectArray2;
                        n = 0;
                        if (this.ab != -1) break block31;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.p>";
                    break block40;
                }
                entity = o4.l.level.getEntity(this.ab);
            }
            string = entity == null ? "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.p>" : "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.p>";
        }
        objectArray8[n] = string;
        objectArray2[0] = this.w;
        objectArray2[0] = this.x;
        objectArray2[0] = this.y;
        objectArray2[0] = this.z;
        Object[] objectArray9 = new Object[3];
        objectArray9[2] = objectArray2;
        objectArray9[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.p>";
        objectArray9[0] = l;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray9, (long)-6990064746436297718L, (long)l10);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void q(Object[] objectArray) {
        Object object;
        Object[] objectArray2;
        long l;
        long l10;
        block25: {
            Object object2;
            String string;
            block23: {
                block24: {
                    block17: {
                        Object object3;
                        CallSite callSite;
                        block22: {
                            int n;
                            block20: {
                                Object object4;
                                block21: {
                                    block16: {
                                        Object object5;
                                        block19: {
                                            o4 o42;
                                            block18: {
                                                block15: {
                                                    l10 = (Long)objectArray[0];
                                                    long l11 = l10 = bb ^ l10;
                                                    long l12 = l11 ^ 0x157592458679L;
                                                    l = l11 ^ 0x2E35FC109416L;
                                                    callSite = StringDecryptor.a("r", (long)927231601506004970L, (long)l10);
                                                    objectArray2 = new Object[]{};
                                                    objectArray2[0] = this.p;
                                                    Object[] objectArray3 = new Object[1];
                                                    objectArray3[0] = l12;
                                                    objectArray2[1] = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)996719029322728996L, (long)l10);
                                                    objectArray2[2] = this.w;
                                                    objectArray2[3] = this.x;
                                                    objectArray2[4] = this.y;
                                                    objectArray2[5] = this.z;
                                                    o42 = this;
                                                    if (callSite == false) break block18;
                                                    try {
                                                        if (o42.W != null) break block15;
                                                    }
                                                    catch (RuntimeException runtimeException) {
                                                        throw runtimeException;
                                                    }
                                                    catch (RuntimeException runtimeException) {
                                                        throw runtimeException;
                                                    }
                                                    object5 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.q>";
                                                    break block19;
                                                }
                                                o42 = this;
                                            }
                                            object5 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.q>" + o42.R;
                                        }
                                        objectArray2[0] = object5;
                                        n = this.at;
                                        object4 = callSite;
                                        if (l10 < 0L) break block20;
                                        if (object4 == false) break block21;
                                        try {
                                            if (n >= 0) break block16;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw runtimeException;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw runtimeException;
                                        }
                                        object3 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.q>";
                                        break block22;
                                    }
                                    n = this.at;
                                }
                                object4 = 11392;
                            }
                            object3 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.q>" + n;
                        }
                        objectArray2[0] = object3;
                        string = this.t;
                        object2 = callSite;
                        if (l10 <= 0L) break block23;
                        if (object2 == false) break block24;
                        try {
                            if (string != null) break block17;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        object = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.q>";
                        break block25;
                    }
                    string = this.t;
                }
                object2 = this.v;
            }
            object = "\"" + string + "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.q>" + (int)object2 + "t";
        }
        objectArray2[0] = object;
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = objectArray2;
        objectArray4[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.q>";
        objectArray4[0] = l;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)1051925012049783917L, (long)l10);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void r(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        long l16;
        long l17;
        gH gH2;
        long l18;
        block17: {
            block16: {
                l18 = (Long)objectArray[0];
                gH2 = (gH)objectArray[1];
                long l19 = l18 = bb ^ l18;
                l17 = l19 ^ 0x22A2C08164DDL;
                l16 = l19 ^ 0x72C197E6D036L;
                l15 = l19 ^ 0x796700B447C7L;
                long l20 = l19 ^ 0x66878EDEBF46L;
                l14 = l19 ^ 0x3C5BA908E6CEL;
                l13 = l19 ^ 0x7F17E609634BL;
                l12 = l19 ^ 0x321A2D017D9DL;
                l11 = l19 ^ 0x29E7587F885DL;
                l10 = l19 ^ 0x7542F5C8DB0EL;
                l = l19 ^ 0x7CF30BA9A90AL;
                CallSite callSite = StringDecryptor.a("r", (long)9000156501823403144L, (long)l18);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = new vx_(o4.l.player.getYRot(), -90.0);
                objectArray2[0] = l20;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)8790881552282300162L, (long)l18);
                CallSite callSite2 = callSite;
                ItemStack itemStack = o4.l.player.getMainHandItem();
                if (callSite2 != false) return;
                try {
                    if (itemStack.getItem() != Items.ENDER_PEARL) break block16;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                boolean bl = o4.l.player.getCooldowns().isOnCooldown(itemStack);
                if (!bl) break block17;
            }
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = l12;
            objectArray3[1] = "the hotbar or the pearl cooldown is not ready";
            objectArray3[0] = "pearl waiting: hotbar selection or cooldown";
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)9149219892357028448L, (long)l18);
            return;
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l13;
        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)9180131950326422560L, (long)l18) == false) {
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = l12;
            objectArray5[1] = "the aim never reached straight up";
            objectArray5[0] = "pearl waiting: body turning up";
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)9149219892357028448L, (long)l18);
            return;
        }
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l16;
        String string = s_.a(objectArray6);
        if (string != null) {
            Object[] objectArray7 = new Object[3];
            objectArray7[2] = l12;
            objectArray7[1] = "something else is taking the use click";
            objectArray7[0] = "pearl click held: " + string;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)9149219892357028448L, (long)l18);
            return;
        }
        Vec3 vec3 = o4.l.player.getEyePosition();
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l15;
        CallSite callSite = StringDecryptor.a("\u00fd", (Object)this.c, (Object)objectArray8, (long)9002641619379277678L, (long)l18);
        CallSite callSite3 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)8986878898136867425L, (long)l18);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l10;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray9, (long)8944653699049221404L, (long)l18);
        ((KeyBindingAccessor)((Object)o4.l.options.keyUse)).setClickCount(1);
        gH2.a(new Object[0]);
        this.R = this.p;
        this.T = vec3;
        this.U = o4.l.player.position();
        this.W = vec3.add(0.0, -0.1, 0.0);
        Object[] objectArray10 = new Object[3];
        objectArray10[2] = callSite;
        objectArray10[1] = l11;
        objectArray10[0] = callSite3;
        this.X = StringDecryptor.a("r", (Object)objectArray10, (long)9216860285533493362L, (long)l18);
        this.Y = callSite;
        this.Z = callSite3;
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l;
        Object[] objectArray12 = new Object[4];
        objectArray12[3] = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray11, (long)9027978508986925210L, (long)l18);
        objectArray12[2] = l17;
        objectArray12[1] = this.X;
        objectArray12[0] = this.W;
        this.aa = StringDecryptor.a("r", (Object)objectArray12, (long)8790165675246146893L, (long)l18);
        this.S = (int)StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)8982365807440398947L, (long)l18);
        this.o = bA.Wind;
        Object[] objectArray13 = new Object[3];
        objectArray13[2] = new Object[]{callSite3, this.p, this.S};
        objectArray13[1] = "elevator: pearl thrown at %s on tick %d, charge in %dt";
        objectArray13[0] = l14;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray13, (long)8953475295349513909L, (long)l18);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void s(Object[] objectArray) {
        Object object;
        long l;
        long l10;
        block24: {
            block23: {
                long l11;
                long l12;
                long l13;
                long l14;
                long l15;
                gH gH2;
                block22: {
                    long l16;
                    block21: {
                        gH2 = (gH)objectArray[0];
                        l10 = (Long)objectArray[1];
                        long l17 = l10 = bb ^ l10;
                        l15 = l17 ^ 0x597656AECF61L;
                        l14 = l17 ^ 0x3EFD4993B78CL;
                        l13 = l17 ^ 0x2ABB50ABD8FCL;
                        l12 = l17 ^ 0x7067777D8174L;
                        l16 = l17 ^ 0x332B387C04F1L;
                        l = l17 ^ 0x71818E4D1AEL;
                        l11 = l17 ^ 0x397E2BBDBCB4L;
                        CallSite callSite = StringDecryptor.a("r", (long)1971651516140770098L, (long)l10);
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = new vx_(o4.l.player.getYRot(), -90.0);
                        objectArray2[0] = l13;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)2181202434509457592L, (long)l10);
                        CallSite callSite2 = callSite;
                        o4 o42 = this;
                        if (callSite2 == false) {
                            try {
                                if (o42.S <= 0) break block21;
                            }
                            catch (RuntimeException runtimeException) {
                                throw runtimeException;
                            }
                            catch (RuntimeException runtimeException) {
                                throw runtimeException;
                            }
                            o42 = this;
                        }
                        --o42.S;
                        return;
                    }
                    if (o4.l.player.getMainHandItem().getItem() != Items.WIND_CHARGE) {
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = "wind waiting: hotbar selection";
                        objectArray3[0] = l15;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)2015852339386699713L, (long)l10);
                        return;
                    }
                    try {
                        Object[] objectArray4 = new Object[1];
                        objectArray4[0] = l16;
                        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)1791356650920016794L, (long)l10) != false) break block22;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = "wind waiting: body turning up";
                    objectArray5[0] = l15;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)2015852339386699713L, (long)l10);
                    return;
                }
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l14;
                String string = s_.a(objectArray6);
                if (string != null) {
                    Object[] objectArray7 = new Object[2];
                    objectArray7[1] = "wind click held: " + string;
                    objectArray7[0] = l15;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)2015852339386699713L, (long)l10);
                    return;
                }
                Object[] objectArray8 = new Object[1];
                objectArray8[0] = l11;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)1989332209856875174L, (long)l10);
                ((KeyBindingAccessor)((Object)o4.l.options.keyUse)).setClickCount(1);
                gH2.a(new Object[0]);
                Object[] objectArray9 = new Object[3];
                objectArray9[2] = new Object[]{this.p, this.p - this.R};
                objectArray9[1] = "elevator: charge thrown on tick %d, %d ticks after the pearl";
                objectArray9[0] = l12;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray9, (long)2016326664740305167L, (long)l10);
                Object[] objectArray10 = new Object[2];
                objectArray10[1] = null;
                objectArray10[0] = l13;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray10, (long)2181202434509457592L, (long)l10);
                this.S = -1;
                try {
                    if (StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)1872891617639485665L, (long)l10) == false) break block23;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                object = StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)1857024888230146273L, (long)l10);
                break block24;
            }
            object = -1;
        }
        this.aH = object;
        this.o = bA.Watch;
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l;
        StringDecryptor.a("\u00fd", (Object)this.a, (Object)objectArray11, (long)1934657461285308796L, (long)l10);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(Object[] objectArray) {
        float f;
        CallSite callSite;
        block9: {
            block8: {
                long l = (Long)objectArray[0];
                l = bb ^ l;
                callSite = StringDecryptor.a("r", (long)2222764165398484662L, (long)l);
                hc_ hc_2 = kd_.x.O;
                if (callSite == false) {
                    try {
                        if (hc_2 == null) break block8;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    hc_2 = kd_.x.O;
                }
                f = hc_2.b(new Object[0]);
                break block9;
            }
            f = o4.l.player.getXRot();
        }
        float f5 = f;
        float f10 = f5 - -89.5f;
        float f11 = f10 == 0.0f ? 0 : (f10 < 0.0f ? -1 : 1);
        if (callSite != false) return (boolean)f11;
        if (f11 <= 0) {
            f11 = 1.0f;
            return (boolean)f11;
        }
        f11 = 0.0f;
        return (boolean)f11;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void t(Object[] objectArray) {
        block7: {
            long l = (Long)objectArray[0];
            long l10 = l = bb ^ l;
            long l11 = l10 ^ 0x797B0F71A45DL;
            long l12 = l10 ^ 0xCCDE785982L;
            long l13 = l10 ^ 0x25321A4D1FFAL;
            long l14 = l10 ^ 0x335CEFD90B76L;
            long l15 = l10 ^ 0x3D34B8D98F8CL;
            CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-6969502351772913550L, (long)l);
            CallSite callSite2 = StringDecryptor.a("r", (long)-6954408042395937006L, (long)l);
            Object object = callSite;
            if (callSite2 == false) {
                try {
                    if (object < 0) break block7;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                object = this.ad;
            }
            if (object == false) {
                Vec3 vec3 = o4.l.player.getEyePosition();
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l11;
                CallSite callSite3 = StringDecryptor.a("\u00fd", (Object)this.c, (Object)objectArray2, (long)-6956426695897633548L, (long)l);
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l12;
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l14;
                Object[] objectArray5 = new Object[10];
                objectArray5[9] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-7199705584955172158L, (long)l);
                objectArray5[8] = this.h;
                objectArray5[7] = callSite3;
                objectArray5[6] = vec3;
                objectArray5[5] = (int)callSite;
                objectArray5[4] = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-7010388770035735893L, (long)l);
                objectArray5[3] = this.X;
                objectArray5[2] = this.Y;
                objectArray5[1] = this.W;
                objectArray5[0] = l15;
                CallSite callSite4 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-6943709662132377326L, (long)l);
                Object[] objectArray6 = new Object[3];
                objectArray6[2] = false;
                objectArray6[1] = callSite4;
                objectArray6[0] = l13;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)-7120599758169619624L, (long)l);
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
    private void u(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        String v11 = null;
        Object[] v12 = new Object[0];
        Object[] v13 = new Object[0];
        Object[] v14 = new Object[0];
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object[] v19 = new Object[0];
        Object v2 = null;
        Object[] v20 = new Object[0];
        Object[] v21 = new Object[0];
        Object v22 = null;
        Object v23 = null;
        Object[] v24 = new Object[0];
        Object[] v25 = new Object[0];
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object[] v3 = new Object[0];
        Object[] v30 = new Object[0];
        Object[] v31 = new Object[0];
        Object[] v32 = new Object[0];
        Object[] v33 = new Object[0];
        Object[] v34 = new Object[0];
        Object[] v35 = new Object[0];
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        Object[] v43 = new Object[0];
        Object[] v44 = new Object[0];
        Object[] v45 = new Object[0];
        Object[] v46 = new Object[0];
        Object[] v47 = new Object[0];
        Object v48 = null;
        Object v49 = null;
        Object v5 = null;
        Object v50 = null;
        Object[] v51 = new Object[0];
        Object[] v52 = new Object[0];
        Object[] v53 = new Object[0];
        Object[] v54 = new Object[0];
        Object[] v55 = new Object[0];
        Object[] v56 = new Object[0];
        Object[] v57 = new Object[0];
        Object[] v58 = new Object[0];
        Object[] v59 = new Object[0];
        Object[] v6 = new Object[0];
        Object[] v60 = new Object[0];
        Object[] v61 = new Object[0];
        Object[] v62 = new Object[0];
        Object[] v63 = new Object[0];
        Object[] v64 = new Object[0];
        Object[] v65 = new Object[0];
        Object[] v66 = new Object[0];
        Object v67 = null;
        Object v68 = null;
        Object[] v69 = new Object[0];
        Object[] v7 = new Object[0];
        Object[] v70 = new Object[0];
        Object[] v71 = new Object[0];
        Object[] v72 = new Object[0];
        Object[] v73 = new Object[0];
        Object v74 = null;
        Object v75 = null;
        Object v76 = null;
        Object v77 = null;
        Object v78 = null;
        Object v79 = null;
        Object[] v8 = new Object[0];
        Object v80 = null;
        Object v81 = null;
        Object v82 = null;
        Object v84 = null;
        Object[] v85 = new Object[0];
        Object[] v86 = new Object[0];
        Object v87 = null;
        Object v88 = null;
        Object v89 = null;
        Object v9 = null;
        long var11_7 = 0L;
        long var13_8 = 0L;
        long var15_9 = 0L;
        long var17_10 = 0L;
        long var19_11 = 0L;
        long var21_12 = 0L;
        long var23_13 = 0L;
        long var25_14 = 0L;
        long var27_15 = 0L;
        long var29_16 = 0L;
        long var2_3 = 0L;
        long var31_17 = 0L;
        long var33_18 = 0L;
        long var35_19 = 0L;
        long var37_20 = 0L;
        long var39_21 = 0L;
        long var41_22 = 0L;
        long var43_23 = 0L;
        long var45_24 = 0L;
        long var47_25 = 0L;
        long var49_26 = 0L;
        Object var4_2 = null;
        long var51_27 = 0L;
        Object var53_39 = null;
        Object var55_40 = null;
        Object var56_41 = null;
        Object var57_42 = null;
        Object var58_43 = null;
        Object var59_44 = null;
        long var5_4 = 0L;
        Object var60_45 = null;
        Object var61_46 = null;
        Object var62_47 = null;
        Object var63_28 = null;
        Object var64_29 = null;
        Object var65_30 = null;
        Object var65_31 = null;
        Object var66_32 = null;
        Object var67_33 = null;
        Object var68_34 = null;
        Object var69_35 = null;
        Object var70_36 = null;
        Object var70_37 = null;
        Object var71_38 = null;
        String var72_48 = null;
        Object var72_49 = null;
        Object var73_50 = null;
        Object var74_51 = null;
        Object var75_52 = null;
        Object var76_53 = null;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block129: {
            block123: {
                block128: {
                    block121: {
                        block120: {
                            block126: {
                                block117: {
                                    block127: {
                                        block119: {
                                            block118: {
                                                block116: {
                                                    block114: {
                                                        block124: {
                                                            block125: {
                                                                block113: {
                                                                    block112: {
                                                                        block111: {
                                                                            var4_2 = (gH)var1_1[0];
                                                                            var2_3 = (Long)var1_1[1];
                                                                            v0 = var2_3 = o4.bb ^ var2_3;
                                                                            var5_4 = v0 ^ 52106140977393L;
                                                                            var7_5 = v0 ^ 45087896684487L;
                                                                            var9_6 = v0 ^ 67773659834756L;
                                                                            var11_7 = v0 ^ 107661372150307L;
                                                                            var13_8 = v0 ^ 89671409632920L;
                                                                            var15_9 = v0 ^ 97625168783391L;
                                                                            var17_10 = v0 ^ 35759751444077L;
                                                                            var19_11 = v0 ^ 131409494918831L;
                                                                            var21_12 = v0 ^ 15370245680456L;
                                                                            var23_13 = v0 ^ 17454995511383L;
                                                                            var25_14 = v0 ^ 54452628747597L;
                                                                            var27_15 = v0 ^ 40993857917939L;
                                                                            var29_16 = v0 ^ 74853124314203L;
                                                                            var31_17 = v0 ^ 59396708761205L;
                                                                            var33_18 = v0 ^ 6540407684340L;
                                                                            var35_19 = v0 ^ 19093736948954L;
                                                                            var37_20 = v0 ^ 62017722871819L;
                                                                            var39_21 = v0 ^ 132625928276109L;
                                                                            var41_22 = v0 ^ 37672341049605L;
                                                                            var43_23 = v0 ^ 93956372383884L;
                                                                            var45_24 = v0 ^ 130004925271433L;
                                                                            var47_25 = v0 ^ 134056654357077L;
                                                                            var49_26 = v0 ^ 119999509341726L;
                                                                            var51_27 = v0 ^ 2896672900939L;
                                                                            var63_28 = StringDecryptor.a("r", (long)5955375416930998987L, (long)var2_3);
                                                                            try {
                                                                                if (StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)5830630955900277138L, (long)var2_3) != bz_.Elevator) break block111;
                                                                            }
                                                                            catch (RuntimeException v1) {
                                                                                throw v1;
                                                                            }
                                                                            catch (RuntimeException v2) {
                                                                                throw v2;
                                                                            }
                                                                            v3 = new Object[2];
                                                                            v3[1] = var43_23;
                                                                            v3[0] = var4_2;
                                                                            StringDecryptor.a("\u00fd", (Object)this, (Object)v3, (long)5997567861415873688L, (long)var2_3);
                                                                            return;
                                                                        }
                                                                        var64_29 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)5953229093805342123L, (long)var2_3);
                                                                        try {
                                                                            if (!this.ad) break block112;
                                                                        }
                                                                        catch (RuntimeException v4) {
                                                                            throw v4;
                                                                        }
                                                                        catch (RuntimeException v5) {
                                                                            throw v5;
                                                                        }
                                                                        v6 = new Object[3];
                                                                        v6[2] = new Object[]{(int)var64_29};
                                                                        v6[1] = "pearl spent before the wind was thrown, on pearl tick %d";
                                                                        v6[0] = var39_21;
                                                                        StringDecryptor.a("\u00fd", (Object)this, (Object)v6, (long)5909398443630276854L, (long)var2_3);
                                                                        v7 = new Object[1];
                                                                        v7[0] = var5_4;
                                                                        StringDecryptor.a("\u00fd", (Object)this, (Object)v7, (long)5947247644341149180L, (long)var2_3);
                                                                        return;
                                                                    }
                                                                    v8 = new Object[2];
                                                                    v8[1] = var15_9;
                                                                    v8[0] = (int)var64_29;
                                                                    if (StringDecryptor.a("\u00fd", (Object)this, (Object)v8, (long)5927294641468741149L, (long)var2_3) != false || var64_29 <= 20) break block124;
                                                                    try {
                                                                        if (StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)5830630955900277138L, (long)var2_3) != bz_.Crosshair) break block113;
                                                                    }
                                                                    catch (RuntimeException v9) {
                                                                        throw v9;
                                                                    }
                                                                    catch (RuntimeException v10) {
                                                                        throw v10;
                                                                    }
                                                                    v11 = "Range";
                                                                    break block125;
                                                                }
                                                                v11 = "Height";
                                                            }
                                                            var65_30 = v11;
                                                            v12 = new Object[2];
                                                            v12[1] = String.format(Locale.ROOT, "Pearl will not pass through the %s window again", new Object[]{var65_30});
                                                            v12[0] = var33_18;
                                                            StringDecryptor.a("\u00fd", (Object)this, (Object)v12, (long)5799540136016233804L, (long)var2_3);
                                                            return;
                                                        }
                                                        var65_31 = o4.l.player.getEyePosition();
                                                        v13 = new Object[1];
                                                        v13[0] = var9_6;
                                                        var66_32 = StringDecryptor.a("\u00fd", (Object)this.c, (Object)v13, (long)5957288269017309485L, (long)var2_3);
                                                        var67_33 = o4.l.player.getMainHandItem();
                                                        var68_34 = var67_33.getItem() == Items.WIND_CHARGE;
                                                        var69_35 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)5977554864211348514L, (long)var2_3);
                                                        v14 = new Object[6];
                                                        v14[5] = var69_35;
                                                        v14[4] = var68_34;
                                                        v14[3] = var45_24;
                                                        v14[2] = (int)var64_29;
                                                        v14[1] = var66_32;
                                                        v14[0] = var65_31;
                                                        StringDecryptor.a("\u00fd", (Object)this, (Object)v14, (long)5844315216352941968L, (long)var2_3);
                                                        try {
                                                            if (!this.al) break block114;
                                                        }
                                                        catch (RuntimeException v15) {
                                                            throw v15;
                                                        }
                                                        catch (RuntimeException v16) {
                                                            throw v16;
                                                        }
                                                        this.al = false;
                                                        v17 = this.am;
                                                        if (v17 != null) {
                                                            block115: {
                                                                var70_36 = StringDecryptor.a("\u00fd", (Object)this.am, (long)5880615153094288983L, (long)var2_3) - (this.p - this.an);
                                                                v19 = new Object[1];
                                                                v19[0] = var19_11;
                                                                v20 = new Object[10];
                                                                v20[9] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v19, (long)5894302832181581595L, (long)var2_3);
                                                                v20[8] = 0;
                                                                v20[7] = var66_32;
                                                                v20[6] = var65_31.add(var66_32.scale(Math.max(0, (int)var70_36)));
                                                                v20[5] = (int)(var64_29 + Math.max(0, (int)var70_36));
                                                                v20[4] = null;
                                                                v20[3] = this.X;
                                                                v20[2] = this.Y;
                                                                v20[1] = this.W;
                                                                v20[0] = var47_25;
                                                                var71_38 = StringDecryptor.a("\u00fd", (Object)this, (Object)v20, (long)5943546455242056907L, (long)var2_3);
                                                                if (var70_36 >= 0) {
                                                                    try {
                                                                        v21 = new Object[3];
                                                                        v21[2] = StringDecryptor.a("\u00fd", (Object)this.am, (long)5875770700905036337L, (long)var2_3);
                                                                        v21[1] = var7_5;
                                                                        v21[0] = var71_38;
                                                                        if (StringDecryptor.a("r", (Object)v21, (long)6035757720100887199L, (long)var2_3) != null) break block115;
                                                                    }
                                                                    catch (RuntimeException v22) {
                                                                        throw v22;
                                                                    }
                                                                    catch (RuntimeException v23) {
                                                                        throw v23;
                                                                    }
                                                                }
                                                                v24 = new Object[3];
                                                                v24[2] = new Object[0];
                                                                v24[1] = "observed pearl launch invalidated the held wind plan; planning with actual launch";
                                                                v24[0] = var39_21;
                                                                StringDecryptor.a("\u00fd", (Object)this, (Object)v24, (long)5909398443630276854L, (long)var2_3);
                                                                this.am = null;
                                                                break block114;
                                                            }
                                                            v25 = new Object[3];
                                                            v25[2] = new Object[0];
                                                            v25[1] = "observed pearl launch still intersects the held wind plan; keeping its aim and throw tick";
                                                            v25[0] = var39_21;
                                                            StringDecryptor.a("\u00fd", (Object)this, (Object)v25, (long)5909398443630276854L, (long)var2_3);
                                                        }
                                                    }
                                                    if (this.am == null) break block116;
                                                    try {
                                                        cfr_temp_0 = var65_31.distanceToSqr(this.ao.add(this.ap.scale(this.p - this.an))) - 0.0025000000000000005;
                                                        v26 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                    }
                                                    catch (RuntimeException v27) {
                                                        throw v27;
                                                    }
                                                    catch (RuntimeException v28) {
                                                        throw v28;
                                                    }
                                                    if (v26 > 0) break block116;
                                                    if (var66_32.distanceToSqr(this.ap) > 1.0E-4) break block116;
                                                    v30 = new Object[2];
                                                    v30[1] = var27_15;
                                                    v30[0] = var65_31;
                                                    if (StringDecryptor.a("\u00fd", (Object)this, (Object)v30, (long)5982295561917725177L, (long)var2_3) == false) break block126;
                                                }
                                                this.am = null;
                                                v31 = new Object[1];
                                                v31[0] = var29_16;
                                                v32 = new Object[1];
                                                v32[0] = var19_11;
                                                var53_39 = StringDecryptor.a("\u00fd", (Object)this, (Object)v32, (long)5894302832181581595L, (long)var2_3);
                                                var55_40 = Math.max(this.h, var68_34 != false ? 0 : 1);
                                                var56_41 = var66_32;
                                                var57_42 = var65_31;
                                                var58_43 = var64_29;
                                                var59_44 = StringDecryptor.a("\u00fd", (Object)this, (Object)v31, (long)6012125554939735922L, (long)var2_3);
                                                var60_45 = this.X;
                                                var61_46 = this.Y;
                                                var62_47 = this.W;
                                                v33 = new Object[10];
                                                v33[9] = (double)var53_39;
                                                v33[8] = var55_40;
                                                v33[7] = var56_41;
                                                v33[6] = var57_42;
                                                v33[5] = (int)var58_43;
                                                v33[4] = var59_44;
                                                v33[3] = var60_45;
                                                v33[2] = var61_46;
                                                v33[1] = var62_47;
                                                v33[0] = var47_25;
                                                var70_37 = StringDecryptor.a("\u00fd", (Object)this, (Object)v33, (long)5943546455242056907L, (long)var2_3);
                                                v34 = new Object[3];
                                                v34[2] = false;
                                                v34[1] = var70_37;
                                                v34[0] = var11_7;
                                                var71_38 = StringDecryptor.a("\u00fd", (Object)this, (Object)v34, (long)5834352740453289601L, (long)var2_3);
                                                if (var71_38 == null) {
                                                    return;
                                                }
                                                this.am = StringDecryptor.a("\u00fd", (Object)var71_38, (long)5971022273250914148L, (long)var2_3);
                                                this.ar = (int)StringDecryptor.a("\u00fd", (Object)var71_38, (long)6010222979234616701L, (long)var2_3);
                                                this.an = (int)StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)var71_38, (long)5871492482077877529L, (long)var2_3), (long)5957184543556262632L, (long)var2_3);
                                                this.ao = StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)var71_38, (long)5871492482077877529L, (long)var2_3), (long)5785135229772749320L, (long)var2_3), (long)5851001927164931704L, (long)var2_3);
                                                this.ap = var66_32;
                                                v35 = new Object[2];
                                                v35[1] = var65_31;
                                                v35[0] = var37_20;
                                                this.V = StringDecryptor.a("\u00fd", (Object)this, (Object)v35, (long)5824590378719539717L, (long)var2_3);
                                                try {
                                                    if (this.am != null) break block117;
                                                }
                                                catch (RuntimeException v36) {
                                                    throw v36;
                                                }
                                                catch (RuntimeException v37) {
                                                    throw v37;
                                                }
                                                v38 = this;
                                                v39 = v38;
                                                v40 = v38.as + 1;
                                                v39.as = v40;
                                                if (StringDecryptor.a("\u00fd", (Object)var71_38, (long)6011038386839244007L, (long)var2_3) == null) break block118;
                                                v43 = new Object[4];
                                                v43[0] = (double)StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)var71_38, (long)6011038386839244007L, (long)var2_3), (long)6004758851209192133L, (long)var2_3);
                                                v43[1] = (int)StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)var71_38, (long)6011038386839244007L, (long)var2_3), (long)5943308474086032976L, (long)var2_3);
                                                v43[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)5963181448275220082L, (long)var2_3);
                                                v44 = new Object[1];
                                                v44[0] = var19_11;
                                                v43[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v44, (long)5894302832181581595L, (long)var2_3);
                                                v45 = new Object[3];
                                                v45[2] = v43;
                                                v45[1] = "wind diagnostic: best catch ignoring timing is %.1f blocks at t=%d, window is %.1f to %.1f";
                                                v45[0] = var39_21;
                                                StringDecryptor.a("\u00fd", (Object)this, (Object)v45, (long)5909398443630276854L, (long)var2_3);
                                            }
                                            v46 = new Object[2];
                                            v46[1] = var15_9;
                                            v46[0] = (int)var64_29;
                                            if (StringDecryptor.a("\u00fd", (Object)this, (Object)v46, (long)5927294641468741149L, (long)var2_3) != false) {
                                                v47 = new Object[2];
                                                v47[1] = "no intercept yet, still tracking the pearl";
                                                v47[0] = var13_8;
                                                StringDecryptor.a("\u00fd", (Object)this, (Object)v47, (long)5908925011164563000L, (long)var2_3);
                                                return;
                                            }
                                            try {
                                                if (StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)5830630955900277138L, (long)var2_3) != bz_.Crosshair) break block119;
                                            }
                                            catch (RuntimeException v48) {
                                                throw v48;
                                            }
                                            catch (RuntimeException v49) {
                                                throw v49;
                                            }
                                            v50 = "Range";
                                            break block127;
                                        }
                                        v50 = var72_48 = "Height";
                                    }
                                    v51 = new Object[2];
                                    v51[1] = StringDecryptor.a("\u00fd", (Object)var71_38, (long)6011038386839244007L, (long)var2_3) == null ? String.format(Locale.ROOT, "Pearl will not pass through the %s window again", new Object[]{var72_48}) : String.format(Locale.ROOT, "Pearl is past the %s window; it could still be caught at %.0f blocks", new Object[]{var72_48, (double)StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)var71_38, (long)6011038386839244007L, (long)var2_3), (long)6004758851209192133L, (long)var2_3)});
                                    v51[0] = var33_18;
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)v51, (long)5799540136016233804L, (long)var2_3);
                                    return;
                                }
                                this.as = 0;
                                v52 = new Object[3];
                                v52[2] = new Object[]{(int)var64_29, StringDecryptor.a("\u00fd", (Object)this.am, (long)5875770700905036337L, (long)var2_3), (int)(StringDecryptor.a("\u00fd", (Object)this.am, (long)5880615153094288983L, (long)var2_3) - (this.p - this.an)), (double)StringDecryptor.a("\u00fd", (Object)var69_35, (Object)StringDecryptor.a("\u00fd", (Object)this.am, (long)5875770700905036337L, (long)var2_3), (long)5973863417807138551L, (long)var2_3), this.ar, (int)StringDecryptor.a("\u00fd", (Object)this.am, (long)5943308474086032976L, (long)var2_3), (double)StringDecryptor.a("\u00fd", (Object)this.am, (long)6004758851209192133L, (long)var2_3), (double)StringDecryptor.a("\u00fd", (Object)this.am, (long)5822239035018529307L, (long)var2_3), (double)StringDecryptor.a("\u00fd", (Object)this.am, (long)5908800103115023743L, (long)var2_3), (double)(StringDecryptor.a("\u00fd", (Object)this.am, (long)5803411299452272696L, (long)var2_3) * 100.0)};
                                v52[1] = "wind plan: pearl tick %d, throw %s in %dt (turn %.1f deg, lead %dt), catch t=%d at %.1fb (off %.2f, clearance %.2f, %.0f%%)";
                                v52[0] = var39_21;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)v52, (long)5909398443630276854L, (long)var2_3);
                            }
                            v53 = new Object[2];
                            v53[1] = StringDecryptor.a("\u00fd", (Object)this.am, (long)5875770700905036337L, (long)var2_3);
                            v53[0] = var41_22;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)v53, (long)6321990609658511681L, (long)var2_3);
                            var70_36 = StringDecryptor.a("\u00fd", (Object)this.am, (long)5880615153094288983L, (long)var2_3) - (this.p - this.an);
                            if (var70_36 > 0) {
                                return;
                            }
                            if (var70_36 < 0) {
                                v54 = new Object[3];
                                v54[2] = new Object[]{(int)(-var70_36)};
                                v54[1] = "throw tick missed by %d, planning again";
                                v54[0] = var39_21;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)v54, (long)5909398443630276854L, (long)var2_3);
                                this.am = null;
                                return;
                            }
                            if (!var68_34) {
                                v55 = new Object[3];
                                v55[2] = new Object[0];
                                v55[1] = "wind not in hand on the throw tick, planning again";
                                v55[0] = var39_21;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)v55, (long)5909398443630276854L, (long)var2_3);
                                this.am = null;
                                return;
                            }
                            if (o4.l.player.getCooldowns().isOnCooldown(var67_33)) {
                                v56 = new Object[3];
                                v56[2] = new Object[0];
                                v56[1] = "wind on cooldown on the throw tick, planning again";
                                v56[0] = var39_21;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)v56, (long)5909398443630276854L, (long)var2_3);
                                this.am = null;
                                return;
                            }
                            v57 = new Object[1];
                            v57[0] = var31_17;
                            var71_38 = s_.a(v57);
                            if (var71_38 != null) {
                                v58 = new Object[3];
                                v58[2] = new Object[]{var71_38};
                                v58[1] = "wind click held: %s, planning again";
                                v58[0] = var39_21;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)v58, (long)5909398443630276854L, (long)var2_3);
                                this.am = null;
                                return;
                            }
                            v59 = new Object[1];
                            v59[0] = var29_16;
                            v60 = new Object[1];
                            v60[0] = var19_11;
                            v61 = new Object[10];
                            v61[9] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v60, (long)5894302832181581595L, (long)var2_3);
                            v61[8] = 0;
                            v61[7] = var66_32;
                            v61[6] = var65_31;
                            v61[5] = (int)var64_29;
                            v61[4] = StringDecryptor.a("\u00fd", (Object)this, (Object)v59, (long)6012125554939735922L, (long)var2_3);
                            v61[3] = this.X;
                            v61[2] = this.Y;
                            v61[1] = this.W;
                            v61[0] = var47_25;
                            var72_49 = StringDecryptor.a("\u00fd", (Object)this, (Object)v61, (long)5943546455242056907L, (long)var2_3);
                            v62 = new Object[3];
                            v62[2] = var69_35;
                            v62[1] = var7_5;
                            v62[0] = var72_49;
                            var73_50 = StringDecryptor.a("r", (Object)v62, (long)6035757720100887199L, (long)var2_3);
                            if (var73_50 == null) {
                                v63 = new Object[3];
                                v63[2] = new Object[]{var69_35};
                                v63[1] = "body %s does not make the catch, planning again";
                                v63[0] = var39_21;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)v63, (long)5909398443630276854L, (long)var2_3);
                                this.am = null;
                                return;
                            }
                            v64 = new Object[3];
                            v64[2] = var66_32;
                            v64[1] = var49_26;
                            v64[0] = var69_35;
                            var74_51 = StringDecryptor.a("r", (Object)v64, (long)5884965960518874673L, (long)var2_3);
                            v65 = new Object[4];
                            v65[3] = var17_10;
                            v65[2] = (int)(StringDecryptor.a("\u00fd", (Object)var73_50, (long)5819849257516491109L, (long)var2_3) - var64_29 - true);
                            v65[1] = var74_51;
                            v65[0] = var65_31;
                            var75_52 = StringDecryptor.a("r", (Object)v65, (long)5849178946373190992L, (long)var2_3);
                            try {
                                v66 = new Object[2];
                                v66[1] = var51_27;
                                v66[0] = var75_52;
                                if (StringDecryptor.a("\u00fd", (Object)this, (Object)v66, (long)5939986558852063798L, (long)var2_3) == false) break block120;
                            }
                            catch (RuntimeException v67) {
                                throw v67;
                            }
                            catch (RuntimeException v68) {
                                throw v68;
                            }
                            v69 = new Object[3];
                            v69[2] = new Object[0];
                            v69[1] = "wind path blocked by terrain, planning again";
                            v69[0] = var39_21;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)v69, (long)5909398443630276854L, (long)var2_3);
                            this.am = null;
                            return;
                        }
                        v70 = new Object[1];
                        v70[0] = var25_14;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)v70, (long)5936465463057400671L, (long)var2_3);
                        ((KeyBindingAccessor)o4.l.options.keyUse).setClickCount(1);
                        var4_2.a(new Object[0]);
                        this.at = this.p;
                        this.aD = (int)var64_29;
                        this.aG = var74_51;
                        this.au = var65_31;
                        this.av = var66_32;
                        this.aw = var69_35;
                        this.ax = StringDecryptor.a("\u00fd", (Object)var73_50, (long)5931142649823129114L, (long)var2_3);
                        this.ay = (int)StringDecryptor.a("\u00fd", (Object)var73_50, (long)5819849257516491109L, (long)var2_3);
                        this.az = var75_52;
                        var76_53 = StringDecryptor.a("\u00fd", (Object)this.am, (long)5803411299452272696L, (long)var2_3);
                        v71 = new Object[9];
                        v71[0] = var69_35;
                        v71[1] = (int)var64_29;
                        v71[2] = this.p - this.R;
                        v71[3] = (int)StringDecryptor.a("\u00fd", (Object)var73_50, (long)5819849257516491109L, (long)var2_3);
                        v72 = new Object[2];
                        v72[1] = var21_12;
                        v72[0] = StringDecryptor.a("\u00fd", (Object)var73_50, (long)5931142649823129114L, (long)var2_3);
                        v71[4] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v72, (long)5792104230890931591L, (long)var2_3);
                        v73 = new Object[2];
                        v73[1] = var35_19;
                        v73[0] = o4.l.hitResult;
                        try {
                            v71[5] = s_.b(v73);
                            v71[6] = (double)(var76_53 * 100.0);
                            v74 = v71;
                            v75 = v71;
                            v76 = 7;
                            if (!this.ak) break block121;
                        }
                        catch (RuntimeException v77) {
                            throw v77;
                        }
                        catch (RuntimeException v78) {
                            throw v78;
                        }
                        v79 = "observed";
                        break block128;
                    }
                    v79 = v74[v76] = "nominal";
                }
                if (this.ab >= 0) {
                    try {
                        v80 = o4.l.level.getEntity(this.ab);
                    }
                    catch (RuntimeException v81) {
                        throw v81;
                    }
                    catch (RuntimeException v82) {
                        throw v82;
                    }
                    if (v80 == null) { /* pseudo: break block122 */ }
                    v84 = o4.l.level.getEntity((int)this.ab).tickCount;
                } else {
                    v84 = -1;
                }
                v75[8] = v84;
                v85 = new Object[3];
                v85[2] = v75;
                v85[1] = "wind thrown at %s on pearl tick %d (%d ticks after the pearl), catch t=%d at %.1fb, crosshair %s, sampled reliability %.0f%%, pearl launch %s, client entity age %d";
                v85[0] = var39_21;
                StringDecryptor.a("\u00fd", (Object)this, (Object)v85, (long)5909398443630276854L, (long)var2_3);
                v86 = new Object[2];
                v86[1] = null;
                v86[0] = var41_22;
                StringDecryptor.a("\u00fd", (Object)this, (Object)v86, (long)6321990609658511681L, (long)var2_3);
                try {
                    if (StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)5765964289279990040L, (long)var2_3) == false) break block123;
                }
                catch (RuntimeException v87) {
                    throw v87;
                }
                catch (RuntimeException v88) {
                    throw v88;
                }
                v89 /* !! */  = (int)StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)5781622139395127576L, (long)var2_3);
                break block129;
            }
            v89 /* !! */  = -1;
        }
        this.aH = v89 /* !! */ ;
        this.o = bA.Watch;
        v90 = new Object[1];
        v90[0] = var23_13;
        StringDecryptor.a("\u00fd", (Object)this.a, (Object)v90, (long)5989858207681609861L, (long)var2_3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void v(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v16 = null;
        Object v19 = null;
        Object[] v2 = new Object[0];
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object[] v3 = new Object[0];
        Object v30 = null;
        Object v31 = null;
        Object v33 = null;
        Object v34 = null;
        Object[] v35 = new Object[0];
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v42 = null;
        Object v43 = null;
        Object v46 = null;
        Object v49 = null;
        Object v5 = null;
        Object[] v51 = new Object[0];
        Object[] v52 = new Object[0];
        Object[] v53 = new Object[0];
        Object v54 = null;
        Object v55 = null;
        Object v56 = null;
        Object v58 = null;
        Object v6 = null;
        Object v61 = null;
        Object[] v64 = new Object[0];
        Object[] v65 = new Object[0];
        Object[] v66 = new Object[0];
        Object v67 = null;
        Object v68 = null;
        Object v69 = null;
        Object v7 = null;
        Object v72 = null;
        Object v73 = null;
        Object[] v74 = new Object[0];
        Object v75 = null;
        Object v76 = null;
        Object v77 = null;
        Object v78 = null;
        Object v79 = null;
        Object v80 = null;
        Object v81 = null;
        Object[] v83 = new Object[0];
        Object[] v84 = new Object[0];
        Object[] v85 = new Object[0];
        Object v86 = null;
        String v87 = null;
        Object[] v88 = new Object[0];
        Object v89 = null;
        Object v90 = null;
        Object v91 = null;
        Object v92 = null;
        Object v93 = null;
        Object v94 = null;
        String v95 = null;
        Object v96 = null;
        String v97 = null;
        Object[] v98 = new Object[0];
        Object[] v99 = new Object[0];
        long var11_7 = 0L;
        long var13_8 = 0L;
        long var15_9 = 0L;
        long var17_10 = 0L;
        long var19_11 = 0L;
        long var21_12 = 0L;
        long var23_13 = 0L;
        long var25_14 = 0L;
        Object var27_15 = null;
        Object var28_18 = null;
        Object var28_19 = null;
        Object var29_16 = null;
        Object var29_17 = null;
        Object var2_2 = null;
        long var3_3 = 0L;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block194: {
            block195: {
                block207: {
                    block208: {
                        block196: {
                            block197: {
                                block206: {
                                    block205: {
                                        block204: {
                                            block203: {
                                                block202: {
                                                    block191: {
                                                        block192: {
                                                            block193: {
                                                                block190: {
                                                                    block188: {
                                                                        block201: {
                                                                            block189: {
                                                                                block184: {
                                                                                    block186: {
                                                                                        block187: {
                                                                                            block200: {
                                                                                                block199: {
                                                                                                    block180: {
                                                                                                        block179: {
                                                                                                            block177: {
                                                                                                                block178: {
                                                                                                                    block198: {
                                                                                                                        block173: {
                                                                                                                            block174: {
                                                                                                                                block175: {
                                                                                                                                    block176: {
                                                                                                                                        var2_2 = (gH)var1_1[0];
                                                                                                                                        var3_3 = (Long)var1_1[1];
                                                                                                                                        v0 = var3_3 = o4.bb ^ var3_3;
                                                                                                                                        var5_4 = v0 ^ 55265017477815L;
                                                                                                                                        var7_5 = v0 ^ 101426486102636L;
                                                                                                                                        var9_6 = v0 ^ 136127688393921L;
                                                                                                                                        var11_7 = v0 ^ 76874180696665L;
                                                                                                                                        var13_8 = v0 ^ 111874954623691L;
                                                                                                                                        var15_9 = v0 ^ 69697877549891L;
                                                                                                                                        var17_10 = v0 ^ 53594218288562L;
                                                                                                                                        var19_11 = v0 ^ 10830706588366L;
                                                                                                                                        var21_12 = v0 ^ 18529054269198L;
                                                                                                                                        var23_13 = v0 ^ 78857076345754L;
                                                                                                                                        var25_14 = v0 ^ 28926629455845L;
                                                                                                                                        v1 = StringDecryptor.a("r", (long)6981603355747297421L, (long)var3_3);
                                                                                                                                        v2 = new Object[2];
                                                                                                                                        v2[1] = var17_10;
                                                                                                                                        v2[0] = var2_2;
                                                                                                                                        StringDecryptor.a("\u00fd", (Object)this.a, (Object)v2, (long)6977896501641621650L, (long)var3_3);
                                                                                                                                        var27_15 = v1;
                                                                                                                                        v3 = new Object[1];
                                                                                                                                        v3[0] = var23_13;
                                                                                                                                        v4 /* !! */  = StringDecryptor.a("\u00fd", (Object)this.a, (Object)v3, (long)6994285756917121846L, (long)var3_3);
                                                                                                                                        if (var27_15 != false) break block178;
                                                                                                                                        try {
                                                                                                                                            if (v4 /* !! */  != false) break block173;
                                                                                                                                        }
                                                                                                                                        catch (RuntimeException v5) {
                                                                                                                                            throw v5;
                                                                                                                                        }
                                                                                                                                        catch (RuntimeException v6) {
                                                                                                                                            throw v6;
                                                                                                                                        }
                                                                                                                                        v4 /* !! */  = (CallSite)this.aH;
                                                                                                                                        v7 = var27_15;
                                                                                                                                        if (var3_3 <= 0L) break block174;
                                                                                                                                        if (v7 != false) break block175;
                                                                                                                                        if (var3_3 < 0L) break block175;
                                                                                                                                        if (v4 /* !! */  <= 0) break block176;
                                                                                                                                        v10 = this;
                                                                                                                                        if (var3_3 < 0L) break block198;
                                                                                                                                        --v10.aH;
                                                                                                                                        break block173;
                                                                                                                                    }
                                                                                                                                    v4 /* !! */  = (CallSite)this.aH;
                                                                                                                                }
                                                                                                                                v7 = var27_15;
                                                                                                                            }
                                                                                                                            if (v7 != false) break block178;
                                                                                                                            try {
                                                                                                                                if (v4 /* !! */  != false) break block173;
                                                                                                                            }
                                                                                                                            catch (RuntimeException v11) {
                                                                                                                                throw v11;
                                                                                                                            }
                                                                                                                            catch (RuntimeException v12) {
                                                                                                                                throw v12;
                                                                                                                            }
                                                                                                                            this.aH = -1;
                                                                                                                            v13 = this.q;
                                                                                                                            if (v13 < 0) break block173;
                                                                                                                            v16 = this.q;
                                                                                                                            if (v16 > 0) break block173;
                                                                                                                            v4 /* !! */  = (CallSite)o4.l.player.getInventory().getSelectedSlot();
                                                                                                                            v19 = var27_15;
                                                                                                                            if (var3_3 <= 0L) break block177;
                                                                                                                            if (v19 != false) break block178;
                                                                                                                            if (v4 /* !! */  == this.q) break block173;
                                                                                                                            ((KeyBindingAccessor)o4.l.options.keyHotbarSlots[this.q]).setClickCount(1);
                                                                                                                        }
                                                                                                                        v10 = this;
                                                                                                                    }
                                                                                                                    v4 /* !! */  = (CallSite)v10.ab;
                                                                                                                }
                                                                                                                v19 = var27_15;
                                                                                                            }
                                                                                                            if (v19 != false) break block199;
                                                                                                            try {
                                                                                                                if (v4 /* !! */  < 0) break block179;
                                                                                                            }
                                                                                                            catch (RuntimeException v22) {
                                                                                                                throw v22;
                                                                                                            }
                                                                                                            catch (RuntimeException v23) {
                                                                                                                throw v23;
                                                                                                            }
                                                                                                            v24 = this;
                                                                                                            if (var27_15 != false) break block180;
                                                                                                            if (v24.aa == null || !((var29_16 = o4.l.level.getEntity(this.ab)) instanceof ThrownEnderpearl)) break block179;
                                                                                                            var28_18 = (ThrownEnderpearl)var29_16;
                                                                                                            v4 /* !! */  = (CallSite)var28_18.tickCount;
                                                                                                            v26 = var27_15;
                                                                                                            if (var3_3 < 0L) break block200;
                                                                                                            if (v26 != false) break block199;
                                                                                                            try {
                                                                                                                if (v4 /* !! */  >= this.aa.size()) break block179;
                                                                                                            }
                                                                                                            catch (RuntimeException v27) {
                                                                                                                throw v27;
                                                                                                            }
                                                                                                            catch (RuntimeException v28) {
                                                                                                                throw v28;
                                                                                                            }
                                                                                                            this.aj = Math.max(this.aj, var28_18.position().distanceTo((Vec3)this.aa.get(var28_18.tickCount)));
                                                                                                        }
                                                                                                        v24 = this;
                                                                                                    }
                                                                                                    v4 /* !! */  = (CallSite)v24.aA;
                                                                                                }
                                                                                                v26 = var27_15;
                                                                                            }
                                                                                            if (v26 == false) {
                                                                                                block182: {
                                                                                                    block181: {
                                                                                                        try {
                                                                                                            if (v4 /* !! */  < 0) break block181;
                                                                                                        }
                                                                                                        catch (RuntimeException v29) {
                                                                                                            throw v29;
                                                                                                        }
                                                                                                        catch (RuntimeException v30) {
                                                                                                            throw v30;
                                                                                                        }
                                                                                                        v31 = this;
                                                                                                        if (var27_15 != false) break block182;
                                                                                                        if (v31.az != null && (var29_16 = o4.l.level.getEntity(this.aA)) instanceof WindCharge) {
                                                                                                            var28_18 = (WindCharge)var29_16;
                                                                                                            try {
                                                                                                                if (var28_18.tickCount >= this.az.size()) break block181;
                                                                                                            }
                                                                                                            catch (RuntimeException v33) {
                                                                                                                throw v33;
                                                                                                            }
                                                                                                            catch (RuntimeException v34) {
                                                                                                                throw v34;
                                                                                                            }
                                                                                                            this.aC = Math.max(this.aC, var28_18.position().distanceTo((Vec3)this.az.get(var28_18.tickCount)));
                                                                                                        }
                                                                                                    }
                                                                                                    v31 = this;
                                                                                                }
                                                                                                v4 /* !! */  = (CallSite)(v31.p - this.R);
                                                                                            }
                                                                                            var28_19 /* !! */  = v4 /* !! */ ;
                                                                                            v35 = new Object[2];
                                                                                            v35[1] = (int)var28_19 /* !! */ ;
                                                                                            v35[0] = var25_14;
                                                                                            StringDecryptor.a("\u00fd", (Object)this, (Object)v35, (long)7069120168176381411L, (long)var3_3);
                                                                                            v36 = this;
                                                                                            if (var27_15 == false) {
                                                                                                block183: {
                                                                                                    block185: {
                                                                                                        try {
                                                                                                            if (v36.k) break block183;
                                                                                                        }
                                                                                                        catch (RuntimeException v37) {
                                                                                                            throw v37;
                                                                                                        }
                                                                                                        catch (RuntimeException v38) {
                                                                                                            throw v38;
                                                                                                        }
                                                                                                        v39 = this;
                                                                                                        if (v39.ad) break block183;
                                                                                                        v42 = StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)7110219363112657876L, (long)var3_3);
                                                                                                        v43 = bz_.Elevator;
                                                                                                        if (var3_3 <= 0L) break block184;
                                                                                                        if (v42 == v43) break block183;
                                                                                                        v46 /* !! */  = var28_19 /* !! */ ;
                                                                                                        if (var3_3 <= 0L) break block185;
                                                                                                        if (v46 /* !! */  <= false) break block183;
                                                                                                        v36 = this;
                                                                                                        v49 = var27_15;
                                                                                                        if (var3_3 <= 0L) break block186;
                                                                                                        if (v49 != false) break block187;
                                                                                                        v51 = new Object[2];
                                                                                                        v51[1] = var11_7;
                                                                                                        v51[0] = (int)var28_19 /* !! */ ;
                                                                                                        v46 /* !! */  = StringDecryptor.a("\u00fd", (Object)v36, (Object)v51, (long)6919752459001275483L, (long)var3_3);
                                                                                                    }
                                                                                                    if (v46 /* !! */  == false) {
                                                                                                        v52 = new Object[3];
                                                                                                        v52[2] = new Object[]{(int)var28_19 /* !! */ };
                                                                                                        v52[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.v>";
                                                                                                        v52[0] = var13_8;
                                                                                                        StringDecryptor.a("\u00fd", (Object)this, (Object)v52, (long)6936805337864209072L, (long)var3_3);
                                                                                                        v53 = new Object[1];
                                                                                                        v53[0] = var5_4;
                                                                                                        StringDecryptor.a("\u00fd", (Object)this, (Object)v53, (long)6975727387325607866L, (long)var3_3);
                                                                                                        return;
                                                                                                    }
                                                                                                }
                                                                                                v36 = this;
                                                                                            }
                                                                                        }
                                                                                        v49 = var27_15;
                                                                                    }
                                                                                    if (v49 != false) break block201;
                                                                                    v42 = StringDecryptor.a("\u00fd", (Object)v36.a, (Object)new Object[0], (long)7110219363112657876L, (long)var3_3);
                                                                                    v43 = bz_.Elevator;
                                                                                }
                                                                                if (v42 != v43) {
                                                                                    try {
                                                                                        v54 = this.k;
                                                                                        if (var27_15 != false) break block188;
                                                                                    }
                                                                                    catch (RuntimeException v55) {
                                                                                        throw v55;
                                                                                    }
                                                                                    catch (RuntimeException v56) {
                                                                                        throw v56;
                                                                                    }
                                                                                    if (v54 != 0) break block189;
                                                                                    v58 = this.ad;
                                                                                    if (v58) break block189;
                                                                                    v54 = (int)var28_19 /* !! */ ;
                                                                                    v61 = var27_15;
                                                                                    if (var3_3 < 0L) break block190;
                                                                                    if (v61 != false) break block188;
                                                                                    if (v54 <= this.ay + 3) break block189;
                                                                                    v64 = new Object[3];
                                                                                    v64[2] = new Object[0];
                                                                                    v64[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.v>";
                                                                                    v64[0] = var13_8;
                                                                                    StringDecryptor.a("\u00fd", (Object)this, (Object)v64, (long)6936805337864209072L, (long)var3_3);
                                                                                    v65 = new Object[1];
                                                                                    v65[0] = var7_5;
                                                                                    StringDecryptor.a("\u00fd", (Object)this.d, (Object)v65, (long)7073089503709181508L, (long)var3_3);
                                                                                    this.am = null;
                                                                                    v66 = new Object[2];
                                                                                    v66[1] = null;
                                                                                    v66[0] = var15_9;
                                                                                    StringDecryptor.a("\u00fd", (Object)this, (Object)v66, (long)7348227344566792967L, (long)var3_3);
                                                                                    this.i = this.p;
                                                                                    this.aA = -1;
                                                                                    this.aB = -1;
                                                                                    this.at = -1;
                                                                                    this.aE = null;
                                                                                    this.aF = null;
                                                                                    this.aG = null;
                                                                                    this.aH = -1;
                                                                                    this.o = bA.Wind;
                                                                                    return;
                                                                                }
                                                                            }
                                                                            v36 = this;
                                                                        }
                                                                        v54 = v36.k;
                                                                    }
                                                                    v61 = var27_15;
                                                                }
                                                                if (v61 != false) break block202;
                                                                try {
                                                                    if (v54 != 0) break block191;
                                                                }
                                                                catch (RuntimeException v67) {
                                                                    throw v67;
                                                                }
                                                                catch (RuntimeException v68) {
                                                                    throw v68;
                                                                }
                                                                v54 = this.ad;
                                                                v69 = var27_15;
                                                                if (var3_3 <= 0L) break block192;
                                                                if (v69 != false) break block193;
                                                                if (v54 != 0) {
                                                                }
                                                                // pseudo: GOTO lbl_1000
                                                                v54 = this.p - this.aq;
                                                            }
                                                            v69 = var27_15;
                                                        }
                                                        if (var3_3 <= 0L) break block203;
                                                        if (v69 != false) break block202;
                                                        try {
                                                            if (v54 >= 3) {
                                                            }
                                                            // pseudo: GOTO lbl_1000
                                                        }
                                                        catch (RuntimeException v72) {
                                                            throw v72;
                                                        }
                                                        catch (RuntimeException v73) {
                                                            throw v73;
                                                        }
                                                    }
                                                    v74 = new Object[1];
                                                    v74[0] = var19_11;
                                                    v54 = (int)StringDecryptor.a("\u00fd", (Object)this.a, (Object)v74, (long)6995594762488430188L, (long)var3_3);
                                                }
                                                v69 = var27_15;
                                            }
                                            if (v69 == false) {
                                                // pseudo: if (v54 != 0) goto lbl_1000
lbl_1000:
                                                // 1 sources

                                                {
                                                    v54 = 1;
                                                    // pseudo: GOTO lbl375
                                                }
                                            }
                                            break block204;
lbl_1000:
                                            // 3 sources

                                            {
                                                v54 = 0;
                                            }
                                        }
                                        v75 = var29_17 = v54;
                                        v76 = var27_15;
                                        if (var3_3 < 0L) break block205;
                                        if (v76 == false) {
                                            try {
                                                if (v75 == 0) break block194;
                                            }
                                            catch (RuntimeException v77) {
                                                throw v77;
                                            }
                                            catch (RuntimeException v78) {
                                                throw v78;
                                            }
                                            v75 = this.aH;
                                        }
                                        if (var3_3 < 0L) break block206;
                                        v76 = var27_15;
                                    }
                                    if (v76 == false) {
                                        try {
                                            if (v75 >= 0) break block194;
                                        }
                                        catch (RuntimeException v79) {
                                            throw v79;
                                        }
                                        catch (RuntimeException v80) {
                                            throw v80;
                                        }
                                        v81 = this;
                                        if (var27_15 != false) break block195;
                                        v75 = v81.at;
                                    }
                                }
                                if (v75 < 0) break block207;
                                try {
                                    v83 = new Object[2];
                                    v84 = new Object[2];
                                    v84[1] = var21_12;
                                    v84[0] = o4.l.player.position();
                                    v83[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v84, (long)7072812216171411393L, (long)var3_3);
                                    v83[1] = o4.l.player.position().distanceTo(this.ax);
                                    v85 = new Object[3];
                                    v85[2] = v83;
                                    v85[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.v>";
                                    v85[0] = var13_8;
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)v85, (long)6936805337864209072L, (long)var3_3);
                                    v86 = this;
                                    v87 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.v>";
                                    v88 = new Object[]{};
                                    v89 = v88;
                                    v90 = v88;
                                    v91 = 0;
                                    v92 = this.ad;
                                    if (var3_3 < 0L) break block196;
                                    if (v92 == 0) break block197;
                                }
                                catch (RuntimeException v93) {
                                    throw v93;
                                }
                                catch (RuntimeException v94) {
                                    throw v94;
                                }
                                v95 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.v>";
                                break block208;
                            }
                            v92 = 23548;
                        }
                        v95 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.v>";
                    }
                    v89[v91] = v95;
                    v90[1] = this.ac;
                    v96 = this.aA;
                    if (var3_3 <= 0L) { /* pseudo: GOTO lbl451 */ }
                    if (v96 >= 0) {
                        v97 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.v>";
                    } else {
                        v96 = 29569;
lbl451:
                        // 2 sources

                        v97 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.v>";
                    }
                    v90[2] = v97;
                    v90[3] = this.aB;
                    v90[4] = this.aj;
                    v90[5] = this.aC;
                    v98 = new Object[3];
                    v98[2] = v90;
                    v98[1] = v87;
                    v98[0] = var13_8;
                    StringDecryptor.a("\u00fd", (Object)v86, (Object)v98, (long)6936805337864209072L, (long)var3_3);
                }
                v81 = this;
            }
            v99 = new Object[1];
            v99[0] = var9_6;
            StringDecryptor.a("\u00fd", (Object)v81, (Object)v99, (long)6982370083661156750L, (long)var3_3);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void w(Object[] objectArray) {
        Object object;
        Object[] objectArray2;
        long l;
        long l10;
        block58: {
            long l11;
            long l12;
            Object[] objectArray3;
            o4 o42;
            block56: {
                long l13;
                block57: {
                    block46: {
                        Object object2;
                        Object[] objectArray4;
                        Vec3 vec3;
                        CallSite callSite;
                        long l14;
                        long l15;
                        int n;
                        block55: {
                            Object object3;
                            Vec3 vec32;
                            block54: {
                                block45: {
                                    Object object4;
                                    block53: {
                                        Object object5;
                                        block51: {
                                            Entity entity;
                                            block52: {
                                                Entity entity2;
                                                block44: {
                                                    int n10;
                                                    Object[] objectArray5;
                                                    block50: {
                                                        Entity entity3;
                                                        block49: {
                                                            Entity entity4;
                                                            block48: {
                                                                block42: {
                                                                    Vec3 vec33;
                                                                    block47: {
                                                                        block41: {
                                                                            l10 = (Long)objectArray[0];
                                                                            n = (Integer)objectArray[1];
                                                                            long l16 = l10 = bb ^ l10;
                                                                            l15 = l16 ^ 0x22E515BBCC9L;
                                                                            l14 = l16 ^ 0x5205B817AFB8L;
                                                                            l = l16 ^ 0x227B118DDC5BL;
                                                                            l13 = l16 ^ 0x571EDAD2B99EL;
                                                                            callSite = StringDecryptor.a("r", (long)4941359687046358951L, (long)l10);
                                                                            Object object6 = StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)5044674327583246941L, (long)l10);
                                                                            if (callSite != false) {
                                                                                if (object6 == false) {
                                                                                    return;
                                                                                }
                                                                                object6 = this.ab;
                                                                            }
                                                                            entity3 = object6 == -1 ? null : o4.l.level.getEntity(this.ab);
                                                                            Entity entity5 = entity2 = this.aA == -1 ? null : o4.l.level.getEntity(this.aA);
                                                                            if (this.aa != null) {
                                                                                try {
                                                                                    if (n < this.aa.size()) break block41;
                                                                                }
                                                                                catch (RuntimeException runtimeException) {
                                                                                    throw runtimeException;
                                                                                }
                                                                                catch (RuntimeException runtimeException) {
                                                                                    throw runtimeException;
                                                                                }
                                                                            }
                                                                            vec33 = null;
                                                                            break block47;
                                                                        }
                                                                        vec33 = (Vec3)this.aa.get(n);
                                                                    }
                                                                    vec3 = vec33;
                                                                    Object[] objectArray6 = new Object[]{};
                                                                    objectArray6[0] = this.p;
                                                                    objectArray6[1] = n;
                                                                    objectArray5 = objectArray6;
                                                                    objectArray4 = objectArray6;
                                                                    n10 = 2;
                                                                    entity4 = entity3;
                                                                    if (callSite == false) break block48;
                                                                    try {
                                                                        if (entity4 != null) break block42;
                                                                    }
                                                                    catch (RuntimeException runtimeException) {
                                                                        throw runtimeException;
                                                                    }
                                                                    catch (RuntimeException runtimeException) {
                                                                        throw runtimeException;
                                                                    }
                                                                    object5 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.w>";
                                                                    break block49;
                                                                }
                                                                entity4 = entity3;
                                                            }
                                                            Object[] objectArray7 = new Object[2];
                                                            objectArray7[1] = entity4.position();
                                                            objectArray7[0] = l14;
                                                            object5 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.w>" + (String)((Object)StringDecryptor.a("r", (Object)objectArray7, (long)4996730997977891805L, (long)l10));
                                                        }
                                                        if (l10 >= 0L) {
                                                            block43: {
                                                                objectArray5[n10] = object5;
                                                                objectArray5 = objectArray4;
                                                                objectArray4 = objectArray4;
                                                                n10 = 3;
                                                                if (entity3 != null) {
                                                                    try {
                                                                        if (vec3 != null) break block43;
                                                                    }
                                                                    catch (RuntimeException runtimeException) {
                                                                        throw runtimeException;
                                                                    }
                                                                    catch (RuntimeException runtimeException) {
                                                                        throw runtimeException;
                                                                    }
                                                                }
                                                                object5 = "";
                                                                break block50;
                                                            }
                                                            object5 = String.format(Locale.ROOT, "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.w>", entity3.position().distanceTo(vec3));
                                                        }
                                                    }
                                                    if (l10 < 0L) break block51;
                                                    objectArray5[n10] = object5;
                                                    objectArray5 = objectArray4;
                                                    objectArray4 = objectArray4;
                                                    n10 = 4;
                                                    entity = entity2;
                                                    if (callSite == false) break block52;
                                                    try {
                                                        if (entity != null) break block44;
                                                    }
                                                    catch (RuntimeException runtimeException) {
                                                        throw runtimeException;
                                                    }
                                                    catch (RuntimeException runtimeException) {
                                                        throw runtimeException;
                                                    }
                                                    object4 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.w>";
                                                    break block53;
                                                }
                                                entity = entity2;
                                            }
                                            Object[] objectArray8 = new Object[2];
                                            objectArray8[1] = entity.position();
                                            objectArray8[0] = l14;
                                            object5 = StringDecryptor.a("r", (Object)objectArray8, (long)4996730997977891805L, (long)l10);
                                        }
                                        object4 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.w>" + (String)object5;
                                    }
                                    objectArray5[n10] = object4;
                                    vec32 = vec3;
                                    if (callSite == false) break block54;
                                    try {
                                        if (vec32 != null) break block45;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw runtimeException;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw runtimeException;
                                    }
                                    object3 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.w>";
                                    break block55;
                                }
                                vec32 = vec3;
                            }
                            Object[] objectArray9 = new Object[2];
                            objectArray9[1] = vec32;
                            objectArray9[0] = l14;
                            object3 = objectArray4[5] = StringDecryptor.a("r", (Object)objectArray9, (long)4996730997977891805L, (long)l10);
                        }
                        if (vec3 == null) {
                            object2 = Double.NaN;
                        } else {
                            Object[] objectArray10 = new Object[2];
                            objectArray10[1] = l13;
                            objectArray10[0] = vec3;
                            object2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray10, (long)4951684667273154897L, (long)l10);
                        }
                        objectArray4[0] = object2;
                        Object[] objectArray11 = new Object[2];
                        objectArray11[1] = l15;
                        objectArray11[0] = n;
                        objectArray4[0] = (boolean)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray11, (long)5086712382324474571L, (long)l10);
                        Object[] objectArray12 = new Object[2];
                        objectArray12[1] = o4.l.player.position();
                        objectArray12[0] = l14;
                        objectArray4[0] = StringDecryptor.a("r", (Object)objectArray12, (long)4996730997977891805L, (long)l10);
                        Object[] objectArray13 = objectArray4;
                        objectArray2 = objectArray4;
                        int n11 = 0;
                        o42 = this;
                        Object[] objectArray14 = new Object[2];
                        objectArray14[1] = l13;
                        objectArray3 = objectArray14;
                        objectArray14[0] = o4.l.player.position();
                        l12 = 4951684667273154897L;
                        l11 = l10;
                        if (l10 < 0L) break block56;
                        objectArray13[n11] = (double)StringDecryptor.a("\u00fd", (Object)o42, (Object)objectArray3, (long)l12, (long)l11);
                        objectArray2[0] = this.ay;
                        objectArray13 = objectArray2;
                        objectArray2 = objectArray2;
                        n11 = 0;
                        o42 = this;
                        if (callSite == false) break block57;
                        try {
                            if (o42.ax != null) break block46;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        object = Double.NaN;
                        break block58;
                    }
                    o42 = this;
                }
                Object[] objectArray15 = new Object[2];
                objectArray15[1] = l13;
                objectArray3 = objectArray15;
                objectArray15[0] = this.ax;
                l12 = 4951684667273154897L;
                l11 = l10;
            }
            object = StringDecryptor.a("\u00fd", (Object)o42, (Object)objectArray3, (long)l12, (long)l11);
        }
        objectArray13[n11] = (double)object;
        Object[] objectArray16 = new Object[3];
        objectArray16[2] = objectArray2;
        objectArray16[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.w>";
        objectArray16[0] = l;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray16, (long)5103770760792384544L, (long)l10);
    }

    private int b(Object[] objectArray) {
        return this.p - this.R;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private vx_ a(Object[] objectArray) {
        o4 o42;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                l = bb ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)-4221140519453661601L, (long)l);
                o42 = this;
                if (callSite == false) break block5;
                if (!o42.ak) break block6;
                return null;
            }
            o42 = this;
        }
        vx_ vx_2 = o42.Z;
        return vx_2;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void x(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object[] v11 = new Object[0];
        Object[] v12 = new Object[0];
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object[] v18 = new Object[0];
        Object[] v19 = new Object[0];
        Object v2 = null;
        Object[] v20 = new Object[0];
        Object[] v3 = new Object[0];
        Object[] v4 = new Object[0];
        Object[] v5 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        String v8 = null;
        Object[] v9 = new Object[0];
        long var10_6 = 0L;
        Object var12_7 = null;
        Object var13_8 = null;
        Object var14_9 = null;
        Object var15_11 = null;
        Object var16_10 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block23: {
            block21: {
                block22: {
                    block20: {
                        var2_2 = (Long)var1_1[0];
                        v0 = var2_2 = o4.bb ^ var2_2;
                        var4_3 = v0 ^ 47129620892586L;
                        var6_4 = v0 ^ 12609214006599L;
                        var8_5 = v0 ^ 138615856799874L;
                        var10_6 = v0 ^ 83422980180611L;
                        var12_7 = StringDecryptor.a("r", (long)6741630775220797115L, (long)var2_2);
                        try {
                            if (!this.ak) break block20;
                        }
                        catch (RuntimeException v1) {
                            throw v1;
                        }
                        catch (RuntimeException v2) {
                            throw v2;
                        }
                        if (this.aF != null) break block22;
                    }
                    return;
                }
                v3 = new Object[1];
                v3[0] = var10_6;
                v4 = new Object[7];
                v4[6] = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)v3, (long)6827709593174860563L, (long)var2_2);
                v4[5] = this.aD;
                v4[4] = this.aG;
                v4[3] = this.au;
                v4[2] = this.X;
                v4[1] = var4_3;
                v4[0] = this.W;
                var13_8 = StringDecryptor.a("r", (Object)v4, (long)6683710228809390393L, (long)var2_2);
                v5 = new Object[1];
                try {
                    if (var13_8 != null) break block21;
                }
                catch (RuntimeException v6) {
                    throw v6;
                }
                catch (RuntimeException v7) {
                    throw v7;
                }
                v8 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.x>";
                break block23;
            }
            v8 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.x>" + (int)StringDecryptor.a("\u00fd", (Object)var13_8, (long)6705351837336759471L, (long)var2_2);
        }
        v5[0] = v8;
        v9 = new Object[3];
        v9[2] = v5;
        v9[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.x>";
        v9[0] = var6_4;
        StringDecryptor.a("\u00fd", (Object)this, (Object)v9, (long)6901790049423801660L, (long)var2_2);
        var14_9 = -1;
        while (true) {
            block24: {
                if (var14_9 > 1) {
                    return;
                }
                var15_11 = this.aD + var14_9;
                if (var15_11 < 0) break block24;
                v10 = new Object[1];
                v10[0] = var10_6;
                v11 = new Object[7];
                v11[6] = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)v10, (long)6827709593174860563L, (long)var2_2);
                v11[5] = var15_11;
                v11[4] = this.aF;
                v11[3] = this.aE;
                v11[2] = this.X;
                v11[1] = var4_3;
                v11[0] = this.W;
                var16_10 = StringDecryptor.a("r", (Object)v11, (long)6683710228809390393L, (long)var2_2);
                v12 = new Object[3];
                v12[0] = var15_11;
                v13 = v12;
                v14 = v12;
                v15 = 1;
                v16 = var14_9;
                if (var2_2 < 0L) { /* pseudo: GOTO lbl87 */ }
                v13[v15] = v16;
                v13 = v14;
                v14 = v14;
                v15 = 2;
                if (var16_10 == null) {
                    v16 = 24304;
lbl87:
                    // 2 sources

                    v17 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.x>";
                } else {
                    v18 = new Object[2];
                    v18[0] = (int)StringDecryptor.a("\u00fd", (Object)var16_10, (long)6705351837336759471L, (long)var2_2);
                    v19 = new Object[2];
                    v19[1] = var8_5;
                    v19[0] = StringDecryptor.a("\u00fd", (Object)var16_10, (long)6883142043813503952L, (long)var2_2);
                    v18[1] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v19, (long)6749703921945905229L, (long)var2_2);
                    v17 = String.format(Locale.ROOT, "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.x>", v18);
                }
                v13[v15] = v17;
                v20 = new Object[3];
                v20[2] = v14;
                v20[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.x>";
                v20[0] = var6_4;
                StringDecryptor.a("\u00fd", (Object)this, (Object)v20, (long)6901790049423801660L, (long)var2_2);
            }
            ++var14_9;
        }
    }

    private vD a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        Vec3 vec32 = (Vec3)objectArray[2];
        Vec3 vec33 = (Vec3)objectArray[3];
        vx_ vx_2 = (vx_)objectArray[4];
        int n = (Integer)objectArray[5];
        Vec3 vec34 = (Vec3)objectArray[6];
        Vec3 vec35 = (Vec3)objectArray[7];
        int n10 = (Integer)objectArray[8];
        double d = (Double)objectArray[9];
        long l10 = (l = bb ^ l) ^ 0x64AE16884CCFL;
        Object[] objectArray2 = new Object[11];
        objectArray2[10] = d;
        objectArray2[9] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)1288413812856100178L, (long)l);
        objectArray2[8] = n10;
        objectArray2[7] = vec35;
        objectArray2[6] = l10;
        objectArray2[5] = vec34;
        objectArray2[4] = n;
        objectArray2[3] = vx_2;
        objectArray2[2] = vec33;
        objectArray2[1] = vec32;
        objectArray2[0] = vec3;
        return StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)1255467232956159947L, (long)l);
    }

    private vD b(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        Vec3 vec32 = (Vec3)objectArray[1];
        Vec3 vec33 = (Vec3)objectArray[2];
        vx_ vx_2 = (vx_)objectArray[3];
        int n = (Integer)objectArray[4];
        Vec3 vec34 = (Vec3)objectArray[5];
        long l = (Long)objectArray[6];
        Vec3 vec35 = (Vec3)objectArray[7];
        int n10 = (Integer)objectArray[8];
        double d = (Double)objectArray[9];
        double d9 = (Double)objectArray[10];
        long l10 = l = bb ^ l;
        long l11 = l10 ^ 0x74712684146L;
        long l12 = l10 ^ 0x4CCC93DA3A8L;
        long l13 = l10 ^ 0x2525C99C7E91L;
        long l14 = l10 ^ 0x648C63451032L;
        long l15 = l10 ^ 0x2C6272816EB8L;
        long l16 = l10 ^ 0x5CBD7E4D89C9L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = vec34;
        objectArray2[0] = l13;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l12;
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = d9;
        objectArray4[1] = vec34;
        objectArray4[0] = l14;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l11;
        objectArray5[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)6853412901871972956L, (long)l);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l16;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l15;
        return new vD(vec3, vec32, vec33, vx_2, n, vec34, vec35, (Vec3)((Object)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)6795658422440656031L, (long)l)), (vx_)((Object)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)6901820670194667254L, (long)l)), Math.max((int)StringDecryptor.a("r", (Object)objectArray5, (long)6859309296675749188L, (long)l), n + 40), d, d9, 4.0, 64, n10, hc_.b(objectArray6), (vx_)((Object)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)6660427169651671736L, (long)l)), (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)6902292381362410140L, (long)l));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean h(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v11 = null;
        Object[] v12 = new Object[0];
        Object v13 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v2 = null;
        Object v3 = null;
        Object[] v4 = new Object[0];
        Object[] v5 = new Object[0];
        Object[] v6 = new Object[0];
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var11_7 = 0L;
        Object var13_8 = null;
        Object var14_9 = null;
        Object var15_10 = null;
        Object var16_11 = null;
        Object var17_12 = null;
        Object var18_13 = null;
        Object var19_14 = null;
        Object var21_15 = null;
        Object var23_16 = null;
        long var2_3 = 0L;
        Object var4_2 = null;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        var4_2 = (Integer)var1_1[0];
        var2_3 = (Long)var1_1[1];
        v0 = var2_3 = o4.bb ^ var2_3;
        var5_4 = v0 ^ 31677454615640L;
        var7_5 = v0 ^ 134509025155057L;
        var9_6 = v0 ^ 67235495270753L;
        var11_7 = v0 ^ 126194525368261L;
        var13_8 = StringDecryptor.a("r", (long)-301816893732506719L, (long)var2_3);
        v1 = this;
        if (var13_8 == false) {
            try {
                if (v1.aa == null) {
                    return true;
                }
            }
            catch (RuntimeException v2) {
                throw v2;
            }
            catch (RuntimeException v3) {
                throw v3;
            }
            v1 = this;
        }
        v4 = new Object[2];
        v4[1] = o4.l.player.getEyePosition();
        v4[0] = var9_6;
        var14_9 = StringDecryptor.a("\u00fd", (Object)v1, (Object)v4, (long)-450606978148541585L, (long)var2_3);
        v5 = new Object[1];
        v5[0] = var5_4;
        v6 = new Object[2];
        v6[1] = StringDecryptor.a("\u00fd", (Object)this, (Object)v5, (long)-560652701240301306L, (long)var2_3);
        v6[0] = var7_5;
        var15_10 = StringDecryptor.a("r", (Object)v6, (long)-379892211456916254L, (long)var2_3);
        var16_11 = Math.max(1, var4_2);
        do {
            block34: {
                block31: {
                    block32: {
                        block33: {
                            if (var16_11 >= this.aa.size()) return false;
                            var17_12 = ((Vec3)this.aa.get(var16_11 - 1)).subtract((Vec3)var14_9);
                            var18_13 = ((Vec3)this.aa.get(var16_11)).subtract((Vec3)var14_9);
                            var19_14 = var17_12.dot((Vec3)var15_10);
                            var21_15 = var18_13.dot((Vec3)var15_10);
                            v7 = var13_8;
                            if (var2_3 <= 0L) { /* pseudo: GOTO lbl50 */ }
                            if (v7 != false) break block34;
                            try {
                                cfr_temp_0 = Math.max(var19_14, var21_15) - StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-312018657972814056L, (long)var2_3);
                                v7 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
lbl50:
                                // 2 sources

                                if (var13_8 != false) return (boolean)v7;
                            }
                            catch (RuntimeException v8) {
                                throw v8;
                            }
                            catch (RuntimeException v9) {
                                throw v9;
                            }
                            if (v7 < 0) break block31;
                            v11 = Math.min(var19_14, var21_15);
                            if (var2_3 < 0L) break block32;
                            v12 = new Object[1];
                            v12[0] = var11_7;
                            v13 = StringDecryptor.a("\u00fd", (Object)this, (Object)v12, (long)-529524303509864847L, (long)var2_3);
                            if (!(v11 > v13)) break block33;
                            break block31;
                        }
                        v11 = Math.min(var17_12.subtract(var15_10.scale(var19_14)).length(), var18_13.subtract(var15_10.scale(var21_15)).length());
                    }
                    var23_16 = v11;
                    v16 = var13_8;
                    if (var2_3 < 0L) continue;
                    if (v16 == false) {
                        try {
                            if (var23_16 <= 4.75) {
                                return true;
                            }
                        }
                        catch (RuntimeException v17) {
                            throw v17;
                        }
                        catch (RuntimeException v18) {
                            throw v18;
                        }
                    }
                    break block34;
                }
                ++var16_11;
            }
            v16 = var13_8;
        } while (v16 == false);
        return false;
    }

    private double d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        double d = (Double)objectArray[2];
        long l10 = l = bb ^ l;
        long l11 = l10 ^ 0x3DCB5061B2EFL;
        long l12 = l10 ^ 0x5B51F9A66146L;
        long l13 = l10 ^ 0x1C2250C06FD6L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = vec3;
        objectArray2[0] = l13;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)5660752407579778993L, (long)l);
        objectArray4[0] = l12;
        return ((Vec3)((Object)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)5694870255368367576L, (long)l))).add(((Vec3)((Object)StringDecryptor.a("r", (Object)objectArray4, (long)5480171629292286549L, (long)l))).scale(d)).distanceTo(vec3);
    }

    private int c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = bb ^ l;
        long l11 = l10 ^ 0x7FB9424CC9E0L;
        long l12 = l10 ^ 0x1C7233619894L;
        long l13 = l10 ^ 0x123811AC4093L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l13;
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-2886630827399278297L, (long)l);
        objectArray3[1] = o4.l.player.getEyePosition();
        objectArray3[0] = l12;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l11;
        objectArray4[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-2901920940972770566L, (long)l);
        return (int)StringDecryptor.a("r", (Object)objectArray4, (long)-2911768986280462878L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private vx_ b(Object[] objectArray) {
        vx_ vx_2;
        block6: {
            long l = (Long)objectArray[0];
            l = bb ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-287629401244246218L, (long)l);
            o4 o42 = this;
            if (callSite != false) {
                try {
                    if (StringDecryptor.a("\u00fd", (Object)o42.a, (Object)new Object[0], (long)-239310960572318251L, (long)l) != bz_.Crosshair) break block6;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                o42 = this;
            }
            vx_2 = o42.r;
            return vx_2;
        }
        vx_2 = b;
        return vx_2;
    }

    /*
     * Exception decompiling
     */
    private Vec3 a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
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
    private boolean i(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = bb ^ l) ^ 0x40A4FA18A28DL;
        CallSite callSite = StringDecryptor.a("r", (long)-9213302018481076147L, (long)l);
        Vec3 vec32 = this.V;
        if (callSite == false) {
            try {
                if (vec32 == null) return 0 != 0;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            vec32 = this.V;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = vec3;
        objectArray2[0] = l10;
        double d = vec32.distanceToSqr((Vec3)((Object)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-9055785755523964797L, (long)l))) - 0.0025000000000000005;
        int n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        if (callSite != false) return n != 0;
        if (n <= 0) return 0 != 0;
        return 1 != 0;
    }

    private double e(Object[] objectArray) {
        return 0.25;
    }

    private double f(Object[] objectArray) {
        Object object;
        block3: {
            long l;
            long l10;
            block2: {
                l10 = (Long)objectArray[0];
                long l11 = l10 = bb ^ l10;
                long l12 = l11 ^ 0x258A0B4D4BD4L;
                l = l11 ^ 0x314EF85EA524L;
                if (StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-7552354083876645304L, (long)l10) != bz_.Crosshair) break block2;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l12;
                object = Math.min(64.0, (double)(StringDecryptor.a("\u00fd", (Object)this.a, (Object)objectArray2, (long)-7501319672750571531L, (long)l10) + 16.0));
                break block3;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l;
            object = StringDecryptor.a("r", (Object)objectArray3, (long)-7687346872896307091L, (long)l10);
        }
        return (double)object;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private double g(Object[] objectArray) {
        o1 o12;
        long l;
        long l10;
        block5: {
            block6: {
                l10 = (Long)objectArray[0];
                l = (l10 = bb ^ l10) ^ 0x632E3844ED59L;
                CallSite callSite = StringDecryptor.a("r", (long)3535899909789848102L, (long)l10);
                o12 = this.a;
                if (callSite == false) break block5;
                if (StringDecryptor.a("\u00fd", (Object)o12, (Object)new Object[0], (long)3584270870241505477L, (long)l10) != bz_.Elevator) break block6;
                return 0.0;
            }
            o12 = this.a;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        Object object = StringDecryptor.a("\u00fd", (Object)o12, (Object)objectArray2, (long)3560292474314611064L, (long)l10);
        return object;
    }

    private static int d(Object[] objectArray) {
        double d = (Double)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return Math.min(0, Math.max(0, (int)Math.ceil(d) + 0));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean j(Object[] objectArray) {
        CallSite callSite;
        List list = (List)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = bb ^ l) ^ 0x27B6F4660EB3L;
        int n = 1;
        CallSite callSite2 = StringDecryptor.a("r", (long)-7603420076733188785L, (long)l);
        do {
            if (n >= list.size()) return false;
            BlockHitResult blockHitResult = o4.l.level.clip(new ClipContext((Vec3)list.get(n - 1), (Vec3)list.get(n), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, o4.l.player));
            callSite = callSite2;
            if (l <= 0L) continue;
            if (callSite != false) {
                block13: {
                    try {
                        if (blockHitResult.getType() != HitResult.Type.BLOCK) break block13;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    boolean bl = this.e.add(blockHitResult.getBlockPos().immutable());
                    if (callSite2 == false) return bl;
                    if (!bl) return true;
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = new Object[]{blockHitResult.getBlockPos(), n};
                    objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.j>";
                    objectArray2[0] = l10;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-7765268183616457016L, (long)l);
                    return true;
                }
                ++n;
            }
            callSite = callSite2;
        } while (callSite != false);
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void y(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            long l10 = l = bb ^ l;
            long l11 = l10 ^ 0x7C37F56BB14AL;
            long l12 = l10 ^ 0x1AAD5CAC62E3L;
            long l13 = l10 ^ 0x5DDEF5CA6C73L;
            long l14 = l10 ^ 0x1D2634CAD4F5L;
            long l15 = l10 ^ 0x123D7DDEDAD7L;
            long l16 = l10 ^ 0x5D8E966B9B31L;
            long l17 = System.nanoTime();
            Vec3 vec3 = o4.l.player.getEyePosition();
            CallSite callSite = StringDecryptor.a("r", (long)5493550596442189577L, (long)l);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = vec3;
            objectArray2[0] = l13;
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l11;
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)5560337702591716372L, (long)l);
            objectArray4[0] = l12;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l15;
            Vec3 vec32 = ((Vec3)((Object)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)5525212710404451965L, (long)l))).add(((Vec3)((Object)StringDecryptor.a("r", (Object)objectArray4, (long)5739902542266626544L, (long)l))).scale((double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)5599276756048415587L, (long)l)));
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l16;
            CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)5724906231446172321L, (long)l);
            double d = Math.min(24.0, 0.03 * (double)callSite2 * (double)callSite2 / 8.0);
            this.f = StringDecryptor.a("r", (Object)o4.l.level, (Object)new AABB(vec3, vec32).inflate(7.0, d + 3.0, 7.0), (long)5614470582630362012L, (long)l);
            this.g = vec3;
            o4 o42 = this;
            if (callSite != false) {
                try {
                    if (o42.f == null) break block6;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                o42 = this;
            }
            Object[] objectArray7 = new Object[]{};
            objectArray7[0] = (int)StringDecryptor.a("\u00fd", (Object)this.f, (long)5508277474883667766L, (long)l);
            objectArray7[1] = (int)StringDecryptor.a("\u00fd", (Object)this.f, (long)5634480743495481928L, (long)l);
            objectArray7[2] = (int)StringDecryptor.a("\u00fd", (Object)this.f, (long)5606189659990741320L, (long)l);
            objectArray7[3] = (int)StringDecryptor.a("\u00fd", (Object)this.f, (long)5701989946675790091L, (long)l);
            objectArray7[4] = (int)StringDecryptor.a("\u00fd", (Object)this.f, (long)5531948753119384788L, (long)l);
            objectArray7[5] = (int)StringDecryptor.a("\u00fd", (Object)this.f, (long)5669097426985767587L, (long)l);
            objectArray7[0] = (double)(System.nanoTime() - l17) / 1000000.0;
            objectArray7[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)5567989212656655513L, (long)l);
            Object[] objectArray8 = new Object[3];
            objectArray8[2] = objectArray7;
            objectArray8[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.y>";
            objectArray8[0] = l14;
            StringDecryptor.a("\u00fd", (Object)o42, (Object)objectArray8, (long)5654835762806992014L, (long)l);
        }
    }

    /*
     * Exception decompiling
     */
    private List a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[UNCONDITIONALDOLOOP]], but top level block is 1[WHILELOOP]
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
    private boolean k(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        Vec3 vec32 = (Vec3)objectArray[1];
        long l = (Long)objectArray[2];
        int n = (Integer)objectArray[3];
        long l10 = (l = bb ^ l) ^ 0x31E1EA22F1EDL;
        Iterator<Entity> iterator = o4.l.level.entitiesForRendering().iterator();
        CallSite callSite = StringDecryptor.a("r", (long)-6175572804345535963L, (long)l);
        do {
            Entity entity;
            if (!iterator.hasNext()) return false;
            Entity entity2 = entity = iterator.next();
            if (callSite == false) {
                boolean bl;
                try {
                    bl = entity2 instanceof WindCharge;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                if (!bl) continue;
                entity2 = entity;
            }
            WindCharge windCharge = (WindCharge)entity2;
            Object object = windCharge.isAlive();
            CallSite callSite2 = callSite;
            if (l >= 0L) {
                if (callSite2 == false) {
                    try {
                        if (!object) continue;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    Object[] objectArray2 = new Object[6];
                    objectArray2[5] = n;
                    objectArray2[4] = l10;
                    objectArray2[3] = windCharge.getDeltaMovement();
                    objectArray2[2] = windCharge.position();
                    objectArray2[1] = vec32;
                    objectArray2[0] = vec3;
                    object = StringDecryptor.a("r", (Object)objectArray2, (long)-6158055091172321713L, (long)l);
                }
                callSite2 = callSite;
            }
            if (callSite2 != false) return object;
            if (!object) continue;
            return true;
        } while (callSite == false);
        return false;
    }

    private double h(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l = bb ^ l;
        long l11 = l10 ^ 0x49FFF0E7010FL;
        long l12 = l10 ^ 0x2F655920D2A6L;
        long l13 = l10 ^ 0x6816F046DC36L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = o4.l.player.getEyePosition();
        objectArray2[0] = l13;
        CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-222846372264681928L, (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-184792281101079471L, (long)l);
        objectArray4[0] = l12;
        return vec3.subtract((Vec3)((Object)callSite)).dot((Vec3)((Object)StringDecryptor.a("r", (Object)objectArray4, (long)-5331276724354635L, (long)l)));
    }

    private vx_ c(Object[] objectArray) {
        return new vx_(o4.l.player.getYRot(), o4.l.player.getXRot());
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void z(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object[] v15 = new Object[0];
        Object v16 = null;
        Object v17 = null;
        Object[] v18 = new Object[0];
        Object[] v2 = new Object[0];
        Object[] v3 = new Object[0];
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v9 = null;
        long var10_6 = 0L;
        Object var12_7 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block31: {
            block30: {
                block29: {
                    var2_2 = (Long)var1_1[0];
                    v0 = var2_2 = o4.bb ^ var2_2;
                    var4_3 = v0 ^ 57138769162670L;
                    var6_4 = v0 ^ 22016726400771L;
                    var8_5 = v0 ^ 88696789309569L;
                    var10_6 = v0 ^ 112223767625996L;
                    v1 = StringDecryptor.a("r", (long)6566754631544410959L, (long)var2_2);
                    v2 = new Object[1];
                    v2[0] = var4_3;
                    StringDecryptor.a("\u00fd", (Object)this.d, (Object)v2, (long)6479209427449941382L, (long)var2_2);
                    var12_7 = v1;
                    this.k = true;
                    v3 = new Object[2];
                    v3[1] = null;
                    v3[0] = var8_5;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)v3, (long)6789257934192904389L, (long)var2_2);
                    try {
                        if (StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)6449333958999019676L, (long)var2_2) == false) break block29;
                    }
                    catch (RuntimeException v4) {
                        throw v4;
                    }
                    catch (RuntimeException v5) {
                        throw v5;
                    }
                    v6 = this.q;
                    if (v6 < 0) break block29;
                    v9 /* !! */  = this.q;
                    if (var2_2 < 0L) break block30;
                    if (v9 /* !! */  > 0) break block29;
                    this.o = bA.Watch;
                    this.aH = (int)StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)6464917660331225244L, (long)var2_2);
                    return;
                }
                try {
                    v12 = this;
                }
                catch (RuntimeException v13) {
                    throw v13;
                }
                catch (RuntimeException v14) {
                    throw v14;
                }
                v15 = new Object[1];
                v15[0] = var10_6;
                v9 /* !! */  = (int)StringDecryptor.a("\u00fd", (Object)v12.a, (Object)v15, (long)6545761708627035566L, (long)var2_2);
            }
            if (var2_2 < 0L) { /* pseudo: GOTO lbl70 */ }
            if (v9 /* !! */  == 0) break block31;
            try {
                this.o = bA.Watch;
                v9 /* !! */  = (int)var12_7;
lbl70:
                // 2 sources

                if (v9 /* !! */  == 0) return;
            }
            catch (RuntimeException v16) {
                throw v16;
            }
            catch (RuntimeException v17) {
                throw v17;
            }
        }
        v18 = new Object[1];
        v18[0] = var6_4;
        StringDecryptor.a("\u00fd", (Object)this, (Object)v18, (long)6567430576768625228L, (long)var2_2);
    }

    private String d(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = bb ^ l) ^ 0x53854A5FFDB7L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        if (d > StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)7698025272995425283L, (long)l)) {
            return "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.d>";
        }
        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.d>";
    }

    private void A(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l10 = l = bb ^ l;
        long l11 = l10 ^ 0x771ADCB23570L;
        long l12 = l10 ^ 0x3D82DF77300FL;
        long l13 = l10 ^ 0x20E655E3F50CL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = string;
        objectArray2[0] = l12;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)7795920940669763860L, (long)l);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = new Object[]{string};
        objectArray3[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.A>";
        objectArray3[0] = l13;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)8035335335042878839L, (long)l);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l11;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)8001073823318253693L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String e(Object[] objectArray) {
        int n;
        long l;
        block13: {
            block11: {
                String string;
                String string2;
                block14: {
                    block12: {
                        l = (Long)objectArray[0];
                        l = bb ^ l;
                        CallSite callSite = StringDecryptor.a("r", (long)5330539562943316375L, (long)l);
                        n = o4.l.player.isUsingItem();
                        if (callSite != false) break block13;
                        try {
                            if (n == 0) break block11;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        string2 = String.valueOf(o4.l.player.getUseItem().getItem());
                        if (o4.l.player.getUsedItemHand() != InteractionHand.MAIN_HAND) break block12;
                        string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.e>";
                        break block14;
                    }
                    string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.e>";
                }
                int n10 = o4.l.player.getTicksUsingItem();
                String string3 = string;
                String string4 = string2;
                return "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.e>" + string4 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.e>" + string3 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.e>" + n10 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.e>";
            }
            n = o4.l.gameMode.isDestroying();
        }
        if (l <= 0L) {
            return "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.e>";
        }
        if (n != 0) {
            return "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.e>";
        }
        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.e>";
    }

    private void B(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l10 = (l = bb ^ l) ^ 0x123D589059D6L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = new un_((String)((Object)StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)6888344965184621755L, (long)l), (long)6896840236092394966L, (long)l)), string, dv_.WARNING, dR.Yellow);
        uq_.a(objectArray2);
    }

    private void C(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l10 = (l = bb ^ l) ^ 0x7ADB5FC3D433L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l10;
        objectArray2[1] = null;
        objectArray2[0] = string;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-2929934858549300274L, (long)l);
    }

    private void D(Object[] objectArray) {
        String string = (String)objectArray[0];
        String string2 = (String)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = (l = bb ^ l) ^ 0x4DE7C0FFB5FCL;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = string2;
        // pseudo: objectArray2[2] = (Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$note$0(java.lang.String ), ()Ljava/lang/String;)((String)string);
        objectArray2[1] = string;
        objectArray2[0] = l10;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)67781502354173586L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void E(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        Supplier supplier = (Supplier)objectArray[2];
        String string2 = (String)objectArray[3];
        long l10 = (l = bb ^ l) ^ 0x43A644F62EAFL;
        this.u = string2;
        CallSite callSite = StringDecryptor.a("r", (long)-5303167055226301101L, (long)l);
        Object object = string.equals(this.t);
        if (callSite != false) {
            block18: {
                block19: {
                    try {
                        if (!object) break block18;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    ++this.v;
                    int n = this.v % 0;
                    if (n != 0) break block19;
                    o4 o42 = this;
                    if (StringDecryptor.a("\u00fd", (Object)o42.a, (Object)new Object[0], (long)-5407088879534982999L, (long)l) != false) {
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = new Object[]{supplier.get(), this.v};
                        objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.E>";
                        objectArray2[0] = l10;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5467266962474805548L, (long)l);
                    }
                }
                return;
            }
            this.t = string;
            this.v = 1;
            object = StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-5407088879534982999L, (long)l);
        }
        if (object) {
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = new Object[]{supplier.get()};
            objectArray3[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.E>";
            objectArray3[0] = l10;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-5467266962474805548L, (long)l);
        }
    }

    private double i(Object[] objectArray) {
        return (double)(System.nanoTime() - this.C) / 1000000.0;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void F(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object[] v11 = new Object[0];
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object[] v15 = new Object[0];
        Object[] v16 = new Object[0];
        Object[] v17 = new Object[0];
        Object[] v18 = new Object[0];
        Object[] v19 = new Object[0];
        Object v2 = null;
        Object[] v20 = new Object[0];
        Object v3 = null;
        String v4 = null;
        Object[] v5 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_8 = null;
        Object var11_7 = null;
        Object var12_9 = null;
        long var2_4 = 0L;
        Object var4_3 = null;
        Object var5_2 = null;
        long var6_5 = 0L;
        long var8_6 = 0L;
        block24: {
            block23: {
                block21: {
                    var5_2 = ((Boolean)var1_1[0]).booleanValue();
                    var4_3 = (vv_)var1_1[1];
                    var2_4 = (Long)var1_1[2];
                    v0 = var2_4 = o4.bb ^ var2_4;
                    var6_5 = v0 ^ 51381094041759L;
                    var8_6 = v0 ^ 62137277818343L;
                    var11_7 = StringDecryptor.a("\u00fd", (Object)var4_3, (long)5946029485753174105L, (long)var2_4);
                    var10_8 = StringDecryptor.a("r", (long)5960488027528108761L, (long)var2_4);
                    if (StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)5964529878454230681L, (long)var2_4) == false) return;
                    try {
                        if (var11_7 == null) {
                            return;
                        }
                    }
                    catch (RuntimeException v1) {
                        throw v1;
                    }
                    catch (RuntimeException v2) {
                        throw v2;
                    }
                    v3 = var5_2;
                    if (var2_4 <= 0L) { /* pseudo: GOTO lbl26 */ }
                    if (v3 != 0) {
                        v4 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.F>";
                    } else {
                        v3 = 25285;
lbl26:
                        // 2 sources

                        v4 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.F>";
                    }
                    var12_9 = v4;
                    v5 = new Object[3];
                    v5[0] = var12_9;
                    v5[1] = (double)StringDecryptor.a("\u00fd", (Object)var11_7, (long)5785455282249786652L, (long)var2_4);
                    v6 = StringDecryptor.a("\u00fd", (Object)var11_7, (long)5789926148954217669L, (long)var2_4);
                    if (var10_8 != false) break block23;
                    try {
                        if (v6 != null) break block21;
                    }
                    catch (RuntimeException v7) {
                        throw v7;
                    }
                    catch (RuntimeException v8) {
                        throw v8;
                    }
                    v9 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.F>";
                    break block24;
                }
                v6 = StringDecryptor.a("\u00fd", (Object)var11_7, (long)5789926148954217669L, (long)var2_4);
            }
            v10 = new Object[1];
            v10[0] = var8_6;
            v9 = StringDecryptor.a("\u00fd", (Object)v6, (Object)v10, (long)5846601775431779132L, (long)var2_4);
        }
        v5[2] = v9;
        v11 = new Object[3];
        v11[2] = v5;
        v11[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.F>";
        v11[0] = var6_5;
        StringDecryptor.a("\u00fd", (Object)this, (Object)v11, (long)5913279874521903332L, (long)var2_4);
        v12 = StringDecryptor.a("\u00fd", (Object)var11_7, (long)5779717793821482335L, (long)var2_4);
        if (var2_4 > 0L && var10_8 == false) {
            block22: {
                try {
                    if (v12 == null) break block22;
                }
                catch (RuntimeException v13) {
                    throw v13;
                }
                catch (RuntimeException v14) {
                    throw v14;
                }
                v15 = new Object[3];
                v15[0] = var12_9;
                v15[1] = (double)StringDecryptor.a("\u00fd", (Object)var11_7, (long)5801876089061551566L, (long)var2_4);
                v16 = new Object[1];
                v16[0] = var8_6;
                v15[2] = StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)var11_7, (long)5779717793821482335L, (long)var2_4), (Object)v16, (long)5846601775431779132L, (long)var2_4);
                v17 = new Object[3];
                v17[2] = v15;
                v17[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.F>";
                v17[0] = var6_5;
                StringDecryptor.a("\u00fd", (Object)this, (Object)v17, (long)5913279874521903332L, (long)var2_4);
            }
            v12 = StringDecryptor.a("\u00fd", (Object)var11_7, (long)5941812910217356842L, (long)var2_4);
        }
        if (v12 == null) return;
        v18 = new Object[3];
        v18[0] = var12_9;
        v18[1] = (double)StringDecryptor.a("\u00fd", (Object)var11_7, (long)5792098048147802520L, (long)var2_4);
        v19 = new Object[1];
        v19[0] = var8_6;
        v18[2] = StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)var11_7, (long)5941812910217356842L, (long)var2_4), (Object)v19, (long)5846601775431779132L, (long)var2_4);
        v20 = new Object[3];
        v20[2] = v18;
        v20[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.F>";
        v20[0] = var6_5;
        StringDecryptor.a("\u00fd", (Object)this, (Object)v20, (long)5913279874521903332L, (long)var2_4);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void G(Object[] objectArray) {
        Object[] objectArray2;
        String string;
        long l;
        block5: {
            l = (Long)objectArray[0];
            string = (String)objectArray[1];
            objectArray2 = (Object[])objectArray[2];
            l = bb ^ l;
            if (StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-7265371203253758093L, (long)l) == false) return;
            if (o4.l.player != null) break block5;
            return;
        }
        String string2 = String.format(Locale.ROOT, string, objectArray2);
        int n = o4.l.player.tickCount;
        String string3 = ((Module)((Object)StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-7306162014626592328L, (long)l))).c;
        System.out.println("[" + string3 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.G>" + n + "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.G>" + string2);
    }

    static {
        bb = 102855777780085L;
        eb = new HashMap(13);
        b = new vx_(0.0, -90.0);
    }

    private static String a(byte[] byArray) {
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

