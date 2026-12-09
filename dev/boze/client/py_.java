/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.ChatUtility;
import dev.boze.client.PrePlayerTickEvent;
import dev.boze.client.RotationEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.cX;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.gf_;
import dev.boze.client.gr_;
import dev.boze.client.lj_;
import dev.boze.client.mixin.EntityAccessor;
import dev.boze.client.nz_;
import dev.boze.client.pq_;
import dev.boze.client.r1;
import dev.boze.client.sH;
import dev.boze.client.th_;
import dev.boze.client.tt_;
import dev.boze.client.uZ;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ClientboundPingPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class py_
extends pq_ {
    private double c;
    private boolean d;
    private boolean e;
    private int f;
    private boolean g;
    private boolean h;
    private final LinkedList i;
    private final LinkedList j;
    private final Timer k;
    private long m;
    private boolean n;
    private long o;
    private long p;
    private long q;
    private long r;
    private double s;
    private double t;
    private boolean u;
    private String v;
    private boolean w;
    private boolean x;
    private long y;
    private long z;
    private long A;
    private int B;
    private boolean C;
    private boolean D;
    private boolean E;
    private long F;
    private long G;
    private long H;
    private boolean I;
    private boolean J;
    private Vec3 K;
    private float L;
    private Vec3 M;
    private float N;
    private float O;
    private static final long P = 61838933142636L;
    private static final Map S = new HashMap(13);

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public py_(short s, int n, char c, nz_ nz_2) {
        block6: {
            boolean bl2;
            long l;
            block7: {
                block5: {
                    l = ((long)s << 48 | (long)n << 32 >>> 16 | (long)c << 48 >>> 48) ^ P;
                    super(nz_2);
                    this.c = 0.0;
                    this.d = false;
                    this.e = false;
                    this.f = 0;
                    this.g = false;
                    this.h = false;
                    CallSite callSite = StringDecryptor.a("r", (long)1174008583862992372L, (long)l);
                    this.i = new LinkedList();
                    this.j = new LinkedList();
                    this.k = new Timer();
                    this.m = 0L;
                    this.n = false;
                    this.o = 0L;
                    this.p = 0L;
                    this.q = 0L;
                    this.r = 0L;
                    this.s = 0.0;
                    this.t = 0.0;
                    this.u = false;
                    this.v = "-";
                    this.w = false;
                    this.x = false;
                    this.y = 0L;
                    this.z = 0L;
                    this.A = 0L;
                    this.B = 0;
                    this.C = false;
                    this.D = false;
                    this.E = false;
                    this.F = 0L;
                    this.G = 0L;
                    this.H = 0L;
                    this.I = false;
                    this.J = false;
                    this.K = null;
                    this.L = 0.0f;
                    this.M = null;
                    nz_ nz_3 = nz_2;
                    py_ py_2 = this;
                    nz_2.ao.f(new Object[]{bl -> {
                        boolean bl2;
                        block13: {
                            int n;
                            long l;
                            block12: {
                                long l10 = P ^ 0x4187AD91920L;
                                l = l10 ^ 0x606885F37954L;
                                n = pq_.b();
                                try {
                                    bl2 = bl;
                                    if (n == 0) break block12;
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
                                    if (bl2) return;
                                }
                                bl2 = nz_3.m(new Object[0]);
                            }
                            try {
                                if (n == 0) break block13;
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
                                if (!bl2) return;
                            }
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l;
                            bl2 = r1.a(objectArray);
                        }
                        try {
                            if (!bl2) return;
                            this.O = this.N = py_.l.player.getYRot();
                            return;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                    }});
                    if (callSite == false) break block6;
                    try {
                        if (StringDecryptor.a("r", (long)1357859392261769552L, (long)l) == false) break block5;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl2 = false;
                    break block7;
                }
                bl2 = true;
            }
            StringDecryptor.a("r", (boolean)bl2, (long)1299192102586486918L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean f(Object[] objectArray) {
        Object object;
        long l;
        long l10;
        block33: {
            CallSite callSite;
            long l11;
            block31: {
                CallSite callSite2;
                block32: {
                    block34: {
                        Object object2;
                        block30: {
                            l10 = (Long)objectArray[0];
                            long l12 = l10 = P ^ l10;
                            long l13 = l12 ^ 0x416CC81BCF54L;
                            long l14 = l12 ^ 0x1E61863E4BABL;
                            l = l12 ^ 0x64B6131B82DFL;
                            long l15 = l12 ^ 0x403393F3E774L;
                            l11 = l12 ^ 0x694A1DAC10E4L;
                            callSite2 = StringDecryptor.a("r", (long)-8989215454744105383L, (long)l10);
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l13;
                            object2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-9119140918033173911L, (long)l10);
                            if (callSite2 == false) return (boolean)object2;
                            try {
                                if (object2 == false) break block30;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l14;
                            boolean bl = r1.a(objectArray3);
                            if (!bl) break block30;
                            Object[] objectArray4 = new Object[1];
                            objectArray4[0] = l15;
                            object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-9186153306588349938L, (long)l10);
                            callSite = callSite2;
                            if (l10 < 0L) break block31;
                            if (callSite == false) break block32;
                            if (object != false) break block34;
                        }
                        object2 = false;
                        return (boolean)object2;
                    }
                    object = this.e;
                }
                callSite = callSite2;
            }
            if (callSite == false) return (boolean)object;
            try {
                if (object == false) break block33;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l11;
            CallSite callSite3 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-9097574200972648475L, (long)l10);
            if (callSite3 == false) {
                return true;
            }
        }
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l;
        object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)-8976631096226548992L, (long)l10);
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = P ^ l) ^ 0x7616672F6E47L;
        CallSite callSite = StringDecryptor.a("r", (long)4518196428397974285L, (long)l);
        boolean bl = this.I;
        if (callSite != false) return bl;
        try {
            if (bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = 1500.0;
        objectArray2[0] = l10;
        boolean bl2 = this.k.a(objectArray2);
        if (!bl2) return true;
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = P ^ l) ^ 0x163DEB0CC916L;
        CallSite callSite = StringDecryptor.a("r", (long)-2154258779298443356L, (long)l);
        nz_ nz_2 = this.a;
        if (callSite == false) {
            try {
                if (StringDecryptor.a("\u00fd", (Object)nz_2, (Object)new Object[0], (long)-2155853847780406391L, (long)l) == false) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            nz_2 = this.a;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        if (StringDecryptor.a("\u00fd", (Object)nz_2, (Object)objectArray2, (long)-2278273744327887318L, (long)l) != cX.Recast) return false;
        return true;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] var1_1) {
        Object[] v0 = new Object[0];
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_4 = null;
        block16: {
            var2_2 = (Long)var1_1[0];
            var4_3 = var2_2 ^ 75284731569243L;
            var6_4 = StringDecryptor.a("r", (long)7985632306763776876L, (long)var2_2);
            if (var6_4 == false) {
                try {
                    v0 = new Object[1];
                    v0[0] = var4_3;
                    if (!r1.a(v0)) {
                        return;
                    }
                }
                catch (MatchException v1) {
                    throw v1;
                }
                catch (MatchException v2) {
                    throw v2;
                }
                this.c = py_.l.player.getY();
                this.d = py_.l.player.onGround();
                this.e = false;
                this.f = 0;
                this.g = false;
                this.h = false;
                this.i.clear();
                this.j.clear();
                this.O = this.N = py_.l.player.getYRot();
                this.I = false;
                this.J = false;
                this.K = py_.l.player.position();
                this.L = py_.l.player.getYRot();
            }
            v3 = this.a.au.a();
            if (var2_2 < 0L || var6_4 != false) break block16;
            try {
                if (v3) {
                }
                // pseudo: GOTO lbl_1000
            }
            catch (MatchException v4) {
                throw v4;
            }
            catch (MatchException v5) {
                throw v5;
            }
            v3 = this.a.at.a();
        }
        if (v3) {
            v6 = StringDecryptor.a("r", (Object)new Object[]{Float.valueOf(py_.l.player.getYRot())}, (long)8023038985162769239L, (long)var2_2);
        } else lbl_1000:
        // 2 sources

        {
            v6 = null;
        }
        this.M = v6;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        boolean bl;
        long l;
        block32: {
            CallSite callSite;
            long l10;
            block31: {
                CallSite callSite2;
                long l11;
                long l12;
                block28: {
                    block29: {
                        l12 = (Long)objectArray[0];
                        long l13 = l12;
                        long l14 = l13 ^ 0xEC0F58DC6CBL;
                        l11 = l13 ^ 0x639773DD9F7L;
                        long l15 = l13 ^ 0x31D4A5CFCDEBL;
                        l = l13 ^ 0x44539C7C65AFL;
                        long l16 = l13 ^ 0x284A8A118259L;
                        long l17 = l13 ^ 0x2A37B5D359C0L;
                        l10 = l13 ^ 0x755307B32417L;
                        callSite2 = StringDecryptor.a("r", (long)532233901123873500L, (long)l12);
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l15;
                        bl = r1.a(objectArray2);
                        if (callSite2 == false) {
                            block27: {
                                try {
                                    if (!bl) break block27;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                Object[] objectArray3 = new Object[1];
                                objectArray3[0] = l17;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)394466137763254935L, (long)l12);
                                Object[] objectArray4 = new Object[2];
                                objectArray4[1] = false;
                                objectArray4[0] = l16;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)467259741399471875L, (long)l12);
                                bl = this.a.ao.a();
                                callSite = callSite2;
                                if (l12 < 0L) break block28;
                                if (callSite != false) break block29;
                                if (bl) break block27;
                                Object[] objectArray5 = new Object[2];
                                objectArray5[1] = Float.valueOf(1.0f);
                                objectArray5[0] = l14;
                                py_.l.player.setYRot((float)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)352711726459198674L, (long)l12));
                            }
                            this.e = false;
                            this.f = 0;
                            this.g = false;
                            this.I = false;
                            this.J = false;
                            bl = this.a.z.a();
                        }
                    }
                    callSite = callSite2;
                }
                if (l12 <= 0L) break block31;
                if (callSite == false) {
                    block30: {
                        try {
                            if (!bl) break block30;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray6 = new Object[2];
                        objectArray6[1] = this.a;
                        objectArray6[0] = l11;
                        uZ.b(objectArray6);
                    }
                    bl = sH.a();
                }
                if (l12 < 0L) break block32;
                callSite = callSite2;
            }
            if (callSite == false) {
                try {
                    if (!bl) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray7 = new Object[1];
                objectArray7[0] = l10;
                bl = sH.c(objectArray7);
            }
        }
        if (!bl) return;
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l;
        sH.c(objectArray8);
    }

    private boolean i(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return ((EntityAccessor)((Object)py_.l.player)).callGetSharedFlag(0);
    }

    private boolean j(Object[] objectArray) {
        boolean bl;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                l = P ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)4443541188478341140L, (long)l);
                bl = this.f;
                if (callSite != false) break block2;
                if (bl <= false) break block3;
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
    public boolean k(Object[] objectArray) {
        CallSite callSite;
        block31: {
            long l;
            long l10;
            long l11;
            block32: {
                Object object;
                block30: {
                    l11 = (Long)objectArray[0];
                    long l12 = l11 = P ^ l11;
                    long l13 = l12 ^ 0x1C0C1DE4D59DL;
                    long l14 = l12 ^ 0x430153C15162L;
                    l10 = l12 ^ 0x39D6C6E49816L;
                    long l15 = l12 ^ 0x1D53460CFDBDL;
                    l = l12 ^ 0x342AC8530A2DL;
                    CallSite callSite2 = StringDecryptor.a("r", (long)-7211479904223349163L, (long)l11);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l13;
                    object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-7225162731675440992L, (long)l11);
                    if (callSite2 != false) return (boolean)object;
                    try {
                        if (object == false) break block30;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l14;
                    boolean bl = r1.a(objectArray3);
                    if (!bl) break block30;
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l15;
                    CallSite callSite3 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-7328087372862955321L, (long)l11);
                    if (callSite3 != false) break block32;
                }
                object = false;
                return (boolean)object;
            }
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l10;
            callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-7375272259003356727L, (long)l11);
            try {
                if (!this.e) break block31;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l;
            CallSite callSite4 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)-7244126759824964308L, (long)l11);
            if (callSite4 == false) {
                return true;
            }
        }
        this.e = callSite;
        return (boolean)callSite;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean l(Object[] objectArray) {
        Object object;
        block15: {
            long l = (Long)objectArray[0];
            long l10 = l = P ^ l;
            long l11 = l10 ^ 0x52BB044929BBL;
            long l12 = l10 ^ 0xDB64A6CAD44L;
            long l13 = l10 ^ 0x768AE609504AL;
            CallSite callSite = StringDecryptor.a("r", (long)7479884742981831283L, (long)l);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l11;
            object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)7466227599756612742L, (long)l);
            if (callSite == false) {
                try {
                    if (object == false) break block15;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l12;
                object = r1.a(objectArray3);
            }
            CallSite callSite2 = callSite;
            if (l > 0L) {
                if (callSite2 == false) {
                    try {
                        if (object == false) break block15;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l13;
                    object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)7459961680424685583L, (long)l);
                }
                callSite2 = callSite;
            }
            if (callSite2 != false) return (boolean)object;
            if (object != false) {
                object = true;
                return (boolean)object;
            }
        }
        object = false;
        return (boolean)object;
    }

    public boolean m(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = P ^ l) ^ 0x38A707020201L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return (boolean)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-3750462486352690042L, (long)l);
    }

    public boolean n(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = P ^ l) ^ 0x6489113FCB2CL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return (boolean)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)206868797862759851L, (long)l);
    }

    private boolean o(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = P ^ l;
        boolean bl = py_.l.player.getItemBySlot(EquipmentSlot.CHEST).getItem() == Items.ELYTRA;
        return bl;
    }

    private boolean p(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = P ^ l) ^ 0x3EB0039BF83BL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-2662870975872890748L, (long)l);
        return (boolean)callSite;
    }

    private boolean q(Object[] objectArray) {
        String string = (String)objectArray[0];
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean r(Object[] objectArray) {
        Object object;
        block37: {
            CallSite callSite;
            block35: {
                block36: {
                    long l;
                    block33: {
                        block34: {
                            block31: {
                                long l10;
                                block32: {
                                    block29: {
                                        long l11;
                                        block30: {
                                            block27: {
                                                block28: {
                                                    l = (Long)objectArray[0];
                                                    long l12 = l = P ^ l;
                                                    long l13 = l12 ^ 0x6E6511AAC312L;
                                                    l11 = l12 ^ 0x31685F8F47EDL;
                                                    l10 = l12 ^ 0x4A54F3EABAE3L;
                                                    callSite = StringDecryptor.a("r", (long)-8258230259457449766L, (long)l);
                                                    Object[] objectArray2 = new Object[1];
                                                    objectArray2[0] = l13;
                                                    object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-8271878109090398673L, (long)l);
                                                    if (callSite != false) break block27;
                                                    if (object != false) break block28;
                                                    return (boolean)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{"inactive"}, (long)-8143663217051552765L, (long)l);
                                                }
                                                object = this.a.aq.a();
                                            }
                                            if (callSite != false) break block29;
                                            if (object != false) break block30;
                                            return (boolean)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{"bypassOff"}, (long)-8143663217051552765L, (long)l);
                                        }
                                        Object[] objectArray3 = new Object[1];
                                        objectArray3[0] = l11;
                                        object = r1.a(objectArray3);
                                    }
                                    if (callSite != false) break block31;
                                    if (object != false) break block32;
                                    return (boolean)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{"nullCheck"}, (long)-8143663217051552765L, (long)l);
                                }
                                Object[] objectArray4 = new Object[1];
                                objectArray4[0] = l10;
                                object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-8273632302179894618L, (long)l);
                            }
                            if (callSite != false) break block33;
                            if (object != false) break block34;
                            return (boolean)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{"notGliding"}, (long)-8143663217051552765L, (long)l);
                        }
                        object = this.d;
                    }
                    if (callSite != false) break block35;
                    if (object != false) break block36;
                    return (boolean)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{"noFloor"}, (long)-8143663217051552765L, (long)l);
                }
                double d = Math.abs(py_.l.player.getY() - this.c) - 0.163;
                object = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
            }
            if (callSite != false) return (boolean)object;
            if (object >= 0) break block37;
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void c(Object[] objectArray) {
        int n;
        py_ py_2;
        long l;
        block68: {
            block69: {
                Object object;
                CallSite callSite;
                long l10;
                block70: {
                    long l11;
                    block67: {
                        CallSite callSite2;
                        block65: {
                            block66: {
                                l = (Long)objectArray[0];
                                gr_ gr_2 = (gr_)objectArray[1];
                                long l12 = l;
                                long l13 = l12 ^ 0x7D5322DC627AL;
                                long l14 = l12 ^ 0x66F8EB99F74L;
                                l11 = l12 ^ 0x64CD0D022DC8L;
                                l10 = l12 ^ 0x784B7F9AB0EL;
                                long l15 = l12 ^ 0x3ECEB1CDF807L;
                                long l16 = l12 ^ 0x23013711CEA5L;
                                long l17 = l12 ^ 0x15D2CD561E20L;
                                callSite = StringDecryptor.a("r", (long)-6272507754217536179L, (long)l);
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l13;
                                object = r1.a(objectArray2);
                                if (callSite == false) {
                                    if (object == 0) {
                                        return;
                                    }
                                    Object[] objectArray3 = new Object[1];
                                    objectArray3[0] = l16;
                                    object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-6244987390400179233L, (long)l);
                                }
                                CallSite callSite3 = callSite;
                                if (l > 0L) {
                                    if (callSite3 == false) {
                                        block61: {
                                            try {
                                                if (object != 0) break block61;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            Object[] objectArray4 = new Object[1];
                                            objectArray4[0] = l17;
                                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-6149721739499552275L, (long)l);
                                            return;
                                        }
                                        object = this.f;
                                    }
                                    callSite3 = callSite;
                                }
                                if (l > 0L) {
                                    if (callSite3 == false) {
                                        block62: {
                                            try {
                                                if (object <= 0) break block62;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            --this.f;
                                            return;
                                        }
                                        object = this.I;
                                    }
                                    callSite3 = callSite;
                                }
                                if (l >= 0L) {
                                    if (callSite3 == false) {
                                        block63: {
                                            try {
                                                if (object == 0) break block63;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            Object[] objectArray5 = new Object[2];
                                            objectArray5[1] = false;
                                            objectArray5[0] = l11;
                                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-6202223296391972718L, (long)l);
                                            return;
                                        }
                                        Object[] objectArray6 = new Object[2];
                                        objectArray6[1] = 1500.0;
                                        objectArray6[0] = l15;
                                        object = this.k.a(objectArray6);
                                    }
                                    callSite3 = callSite;
                                }
                                if (l > 0L) {
                                    if (callSite3 == false) {
                                        if (object == 0) {
                                            return;
                                        }
                                        Object[] objectArray7 = new Object[1];
                                        objectArray7[0] = l14;
                                        object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)-6288877229576446159L, (long)l);
                                    }
                                    callSite3 = callSite;
                                }
                                if (callSite3 == false) {
                                    block64: {
                                        try {
                                            if (object == 0) break block64;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        object = py_.l.player.onGround();
                                        callSite2 = callSite;
                                        if (l <= 0L) break block65;
                                        if (callSite2 != false) break block66;
                                        if (object == 0) break block64;
                                        this.K = py_.l.player.position();
                                        this.L = py_.l.player.getYRot();
                                    }
                                    Object[] objectArray8 = new Object[1];
                                    objectArray8[0] = l14;
                                    object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)-6288877229576446159L, (long)l);
                                }
                            }
                            if (l <= 0L) break block70;
                            callSite2 = callSite;
                        }
                        if (callSite2 != false) break block70;
                        try {
                            if (object != 0) break block67;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
    // removed duplicate method
                        if (!py_.l.player.onGround()) return;
                        this.c = py_.l.player.getY();
                        this.d = true;
                        return;
                    }
                    Object[] objectArray9 = new Object[2];
                    objectArray9[1] = true;
                    objectArray9[0] = l11;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray9, (long)-6202223296391972718L, (long)l);
                    py_2 = this;
                    if (callSite != false) break block69;
                    object = py_2.a.ap.a();
                }
                if (object == 0) {
                    try {
                        py_2 = this;
                        n = callSite;
                        if (l <= 0L) break block68;
                        if (n != 0) break block69;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray10 = new Object[1];
                    objectArray10[0] = l10;
                    if (StringDecryptor.a("\u00fd", (Object)py_2, (Object)objectArray10, (long)-6143478723085411631L, (long)l) != false) {
                        return;
                    }
                }
                py_2 = this;
            }
            n = false;
        }
        StringDecryptor.a("\u00fd", (Object)py_2, (Object)new Object[n], (long)-6241739404536566890L, (long)l);
    }

    private void q(Object[] objectArray) {
        long l = (Long)objectArray[0];
        boolean bl = (Boolean)objectArray[1];
        long l10 = (l = P ^ l) ^ 0x108F3ABEBB92L;
        this.h = bl;
        py_.l.options.keyJump.setDown(bl);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = bl;
        objectArray2[1] = py_.l.options.keyJump;
        objectArray2[0] = l10;
        th_.c(objectArray2);
    }

    private void r(Object[] objectArray) {
        py_.l.player.startFallFlying();
        this.e = true;
        py_.l.player.connection.send(new ServerboundPlayerCommandPacket(py_.l.player, ServerboundPlayerCommandPacket.Action.START_FALL_FLYING));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean d(Object[] objectArray) {
        Object object;
        block36: {
            block33: {
                CallSite callSite;
                block34: {
                    CallSite callSite2;
                    block35: {
                        CallSite callSite3;
                        long l;
                        long l10;
                        block31: {
                            block32: {
                                long l11;
                                block37: {
                                    Object object2;
                                    block30: {
                                        l10 = (Long)objectArray[0];
                                        long l12 = l10;
                                        long l13 = l12 ^ 0x229D047D2649L;
                                        long l14 = l12 ^ 0x7D904A58A2B6L;
                                        l11 = l12 ^ 0x5BCC33C24571L;
                                        long l15 = l12 ^ 0x23C25F950E69L;
                                        l = l12 ^ 0xABBD1CAF9F9L;
                                        callSite2 = StringDecryptor.a("r", (long)7511885075428918657L, (long)l10);
                                        Object[] objectArray2 = new Object[1];
                                        objectArray2[0] = l13;
                                        object2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)7525284456635161460L, (long)l10);
                                        if (callSite2 != false) return (boolean)object2;
                                        try {
                                            if (object2 == false) break block30;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        Object[] objectArray3 = new Object[1];
                                        objectArray3[0] = l14;
                                        boolean bl = r1.a(objectArray3);
                                        if (!bl) break block30;
                                        Object[] objectArray4 = new Object[1];
                                        objectArray4[0] = l15;
                                        object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)7609211782974116627L, (long)l10);
                                        callSite3 = callSite2;
                                        if (l10 <= 0L) break block31;
                                        if (callSite3 != false) break block32;
                                        if (object != false) break block37;
                                    }
                                    object2 = false;
                                    return (boolean)object2;
                                }
                                Object[] objectArray5 = new Object[1];
                                objectArray5[0] = l11;
                                object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)7513119505700503375L, (long)l10);
                            }
                            callSite3 = callSite2;
                        }
                        if (callSite3 != false) return (boolean)object;
                        { // pseudo: try
                            if (object != false) break block33;
                        }
    // removed duplicate method
    // removed duplicate method
                        Object[] objectArray6 = new Object[1];
                        objectArray6[0] = l;
                        object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)7540028010412553976L, (long)l10);
                        callSite = callSite2;
                        if (l10 < 0L) break block34;
                        if (callSite != false) break block35;
                        if (object == false) break block36;
                        object = this.g;
                    }
                    callSite = callSite2;
                }
                if (callSite != false) return (boolean)object;
                if (object == false) break block36;
            }
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void j(Object[] var1_1) {
        Object v0 = null;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object[] v11 = new Object[0];
        Object v12 = null;
        Object v15 = null;
        Object v2 = null;
        Object[] v3 = new Object[0];
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object[] v7 = new Object[0];
        Object[] v8 = new Object[0];
        Object v9 = null;
        long var11_7 = 0L;
        long var13_8 = 0L;
        Object var15_9 = null;
        Object var16_10 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block47: {
            block42: {
                block43: {
                    block44: {
                        block45: {
                            block46: {
                                block41: {
                                    var2_2 = (Long)var1_1[0];
                                    var4_3 = (RotationEvent)var1_1[1];
                                    v0 = var2_2;
                                    var5_4 = v0 ^ 121295619672769L;
                                    var7_5 = v0 ^ 54271617224254L;
                                    var9_6 = v0 ^ 81779198440240L;
                                    var11_7 = v0 ^ 122106150576865L;
                                    var13_8 = v0 ^ 77479127881073L;
                                    var15_9 = StringDecryptor.a("r", (long)-8742952430619087924L, (long)var2_2);
                                    v1 = new Object[1];
                                    v1[0] = var5_4;
                                    v2 /* !! */  = StringDecryptor.a("\u00fd", (Object)this, (Object)v1, (long)-8870012519370049540L, (long)var2_2);
                                    if (var15_9 != false) {
                                        if (v2 /* !! */  == false) {
                                            return;
                                        }
                                        v3 = new Object[1];
                                        v3[0] = var7_5;
                                        v2 /* !! */  = (CallSite)r1.a(v3);
                                    }
                                    v4 = var15_9;
                                    if (var2_2 > 0L) {
                                        if (v4 != false) {
                                            try {
                                                if (v2 /* !! */  == false) break block41;
                                            }
                                            catch (MatchException v5) {
                                                throw v5;
                                            }
                                            catch (MatchException v6) {
                                                throw v6;
                                            }
                                            v7 = new Object[1];
                                            v7[0] = var11_7;
                                            v2 /* !! */  = StringDecryptor.a("\u00fd", (Object)this, (Object)v7, (long)-8858275896095899749L, (long)var2_2);
                                        }
                                        v4 = var15_9;
                                    }
                                    if (var2_2 <= 0L) break block44;
                                    if (v4 == false) break block45;
                                    if (v2 /* !! */  != false) break block46;
                                }
                                return;
                            }
                            v8 = new Object[1];
                            v8[0] = var9_6;
                            v2 /* !! */  = StringDecryptor.a("\u00fd", (Object)this, (Object)v8, (long)-8863885103875050635L, (long)var2_2);
                        }
                        v4 = var15_9;
                    }
                    if (v4 == false) break block47;
                    try {
                        if (v2 /* !! */  == false) {
                        }
                        // pseudo: GOTO lbl_1000
                    }
                    catch (MatchException v9) {
                        throw v9;
                    }
                    catch (MatchException v10) {
                        throw v10;
                    }
                    v11 = new Object[1];
                    v11[0] = var13_8;
                    v2 /* !! */  = StringDecryptor.a("\u00fd", (Object)this, (Object)v11, (long)-8922823511843710352L, (long)var2_2);
                    v12 = var15_9;
                    if (var2_2 < 0L) break block42;
                    if (v12 == false) break block43;
                    if (v2 /* !! */  != false) {
                    }
                    // pseudo: GOTO lbl_1000
                    v2 /* !! */  = (CallSite)this.g;
                }
                v12 = var15_9;
            }
            if (v12 != false) {
                // pseudo: if (v2 /* !! */  == false) goto lbl_1000
            }
            break block47;
            // 2 sources

            {
                v2 /* !! */  = (CallSite)true;
                // pseudo: GOTO lbl87
            }
            // 2 sources

            {
                v2 /* !! */  = (CallSite)false;
            }
        }
        v15 /* !! */  = var16_10 /* !! */  = v2 /* !! */ ;
        if (var2_2 >= 0L && var15_9 != false) {
            if (v15 /* !! */  == false) {
                return;
            }
            var4_3.b(new Object[]{true});
            if (var2_2 >= 0L) {
                var4_3.f = (float)this.a.an.a(new Object[0]).doubleValue();
            }
            v15 /* !! */  = (CallSite)this.a.ao.a();
        }
        if (v15 /* !! */  != false) {
            var4_3.e = py_.l.player.getYRot();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void s(Object[] objectArray) {
        py_ py_2;
        double d;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                d = (Double)objectArray[1];
                double d9 = (Double)objectArray[2];
                l = P ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)8057414633629794927L, (long)l);
                py_2 = this;
                if (callSite != false) break block5;
                if (!py_2.a.ao.a().booleanValue()) break block6;
                return;
            }
            this.N = this.O;
            py_2 = this;
        }
        py_2.O = (float)((double)py_2.O + d);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public float a(Object[] objectArray) {
        float f;
        boolean bl;
        float f5;
        block10: {
            long l;
            block11: {
                l = (Long)objectArray[0];
                f5 = ((Float)objectArray[1]).floatValue();
                l = P ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)7909984596140343419L, (long)l);
                bl = this.a.ao.a();
                if (callSite != false) break block10;
                if (!bl) break block11;
                return py_.l.player.getYRot();
            }
            f = f5;
            if (l < 0L) return f;
            float f10 = f - 1.0f;
            bl = f10 == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1);
        }
        if (!bl) {
            return this.O;
        }
        f = Mth.lerp(f5, this.N, this.O);
        return f;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean s(Object[] objectArray) {
        Object object;
        block22: {
            long l = (Long)objectArray[0];
            long l10 = l = P ^ l;
            long l11 = l10 ^ 0x155684068E48L;
            long l12 = l10 ^ 0x4A5BCA230AB7L;
            long l13 = l10 ^ 0x31676646F7B9L;
            CallSite callSite = StringDecryptor.a("r", (long)-4457525614968311995L, (long)l);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l11;
            object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-4580695612244462731L, (long)l);
            if (callSite != false) {
                try {
                    if (object == false) break block22;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = this.a.ao.a();
            }
            CallSite callSite2 = callSite;
            if (l >= 0L) {
                if (callSite2 != false) {
                    try {
                        if (object != false) break block22;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l12;
                    object = r1.a(objectArray3);
                }
                callSite2 = callSite;
            }
            if (l >= 0L) {
                if (callSite2 != false) {
                    try {
                        if (object == false) break block22;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l13;
                    object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-4578933275628472324L, (long)l);
                }
                callSite2 = callSite;
            }
            if (callSite2 == false) return (boolean)object;
            if (object != false) {
                object = true;
                return (boolean)object;
            }
        }
        object = false;
        return (boolean)object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void g(Object[] objectArray) {
        block18: {
            long l;
            long l10;
            block20: {
                fW fW2;
                block19: {
                    Object object;
                    block16: {
                        long l11;
                        block17: {
                            block15: {
                                l10 = (Long)objectArray[0];
                                fW2 = (fW)objectArray[1];
                                long l12 = l10;
                                long l13 = l12 ^ 0x6DD45635B9ADL;
                                long l14 = l12 ^ 0x32D918103D52L;
                                l11 = l12 ^ 0x3D0144048284L;
                                l = l12 ^ 0x293A080CA979L;
                                CallSite callSite = StringDecryptor.a("r", (long)-736680954727704416L, (long)l10);
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l13;
                                object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-609286539246484336L, (long)l10);
                                if (callSite != false) {
                                    try {
                                        if (object == false) break block15;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    Object[] objectArray3 = new Object[1];
                                    objectArray3[0] = l14;
                                    object = r1.a(objectArray3);
                                }
                                if (l10 < 0L || callSite == false) break block16;
                                if (object != false) break block17;
                            }
                            return;
                        }
                        if (l10 <= 0L) break block18;
                        Object[] objectArray4 = new Object[1];
                        objectArray4[0] = l11;
                        object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-585849633987342086L, (long)l10);
                    }
                    if (l10 <= 0L) break block19;
                    if (object == false) break block20;
                    object = this.i.add(fW2.c);
                }
                fW2.a(new Object[0]);
                return;
            }
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-738467393359879634L, (long)l10);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void i(Object[] objectArray) {
        block23: {
            fV fV2 = (fV)objectArray[0];
            long l = (Long)objectArray[1];
            long l10 = l;
            long l11 = l10 ^ 0x1F539947B080L;
            long l12 = l10 ^ 0x405ED762347FL;
            long l13 = l10 ^ 0x3B627B07C971L;
            long l14 = l10 ^ 0x4F868B768BA9L;
            long l15 = l10 ^ 0x5BBDC77EA054L;
            CallSite callSite = StringDecryptor.a("r", (long)-221879157605609075L, (long)l);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l11;
            Object object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-97368793374044739L, (long)l);
            if (callSite != false) {
                if (object == false) {
                    return;
                }
                object = fV2.c instanceof ClientboundPingPacket;
            }
            if (callSite != false) {
                block22: {
                    try {
                        if (object == false) break block22;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l14;
                    CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-75481080574617129L, (long)l);
                    if (callSite2 == false) break block22;
                    this.j.add(fV2.c);
                    fV2.a(new Object[0]);
                    return;
                }
                object = fV2.c instanceof ClientboundPlayerPositionPacket;
            }
            if (callSite != false) {
                try {
                    if (object == false) break block23;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l12;
                object = r1.a(objectArray4);
            }
            if (object != false) {
                ClientboundPlayerPositionPacket clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)fV2.c;
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l13;
                this.g = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-91102822502512332L, (long)l);
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l15;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)-221488548448998653L, (long)l);
                this.f = 5;
                this.e = false;
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void t(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = P ^ l;
        long l11 = l10 ^ 0x49223FF09F84L;
        long l12 = l10 ^ 0x4B5F0032441DL;
        long l13 = l10 ^ 0x2A6B850B1942L;
        CallSite callSite = StringDecryptor.a("r", (long)1775169177424115140L, (long)l);
        py_ py_2 = this;
        if (callSite != false) {
            long l14;
            long l15;
            Object[] objectArray2;
            py_ py_3;
            block20: {
                block21: {
                    block19: {
                        { // pseudo: try
                            if (py_2.e) break block19;
                        }
    // removed duplicate method
    // removed duplicate method
                        py_3 = this;
                        Object[] objectArray3 = new Object[1];
                        objectArray2 = objectArray3;
                        objectArray3[0] = l13;
                        l15 = 1797454437306886301L;
                        l14 = l;
                        if (l <= 0L) break block20;
                        if (StringDecryptor.a("\u00fd", (Object)py_3, (Object)objectArray2, (long)l15, (long)l14) != false) break block19;
                        if (l <= 0L) return;
                        py_3 = this;
                        if (l <= 0L) break block21;
                        if (!py_3.h) {
                            return;
                        }
                    }
                    py_.l.player.stopFallFlying();
                    this.e = false;
                    py_3 = this;
                }
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = false;
                objectArray2 = objectArray4;
                objectArray4[0] = l11;
                l15 = 1990990342200347358L;
                l14 = l;
            }
            StringDecryptor.a("\u00fd", (Object)py_3, (Object)objectArray2, (long)l15, (long)l14);
            py_2 = this;
        }
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l12;
        StringDecryptor.a("\u00fd", (Object)py_2, (Object)objectArray5, (long)1775559221793623882L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void u(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = P ^ l;
        long l11 = l10 ^ 0x45099B4490F7L;
        long l12 = l10 ^ 0x3879CAA1A9E2L;
        long l13 = l10 ^ 0x10CE3676865CL;
        CallSite callSite = StringDecryptor.a("r", (long)-766216870347548613L, (long)l);
        py_.l.player.stopFallFlying();
        CallSite callSite2 = callSite;
        py_ py_2 = this;
        if (callSite2 != false) {
            block6: {
                try {
                    if (!py_2.a.as.a().booleanValue()) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l12;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-766880142814453067L, (long)l);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l11;
                objectArray3[0] = EquipmentSlot.CHEST.getIndex();
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = EquipmentSlot.CHEST.getIndex();
                objectArray4[0] = l13;
                tt_.a(new Object[0]).d(objectArray3).e(objectArray4);
            }
            py_2 = this;
        }
        py_2.e = false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        PrePlayerTickEvent prePlayerTickEvent = (PrePlayerTickEvent)objectArray[1];
        long l10 = l;
        long l11 = l10 ^ 0xBCC4AE355CCL;
        long l12 = l10 ^ 0x632CD634C52FL;
        long l13 = l10 ^ 0x54C104C6D133L;
        long l14 = l10 ^ 0x2FFDA8A32C3DL;
        long l15 = l10 ^ 0x171F8B87E941L;
        long l16 = l10 ^ 0xA93110B7DECL;
        CallSite callSite = StringDecryptor.a("r", (long)1848638085030360257L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        Object object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)2011427910105147633L, (long)l);
        if (callSite != false) {
            try {
                if (object == false) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            object = this.a.z.a();
        }
        if (callSite != false) {
            if (object == false) {
                return;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l13;
            object = r1.a(objectArray3);
        }
        if (callSite != false) {
            try {
                if (object == false) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l16;
            object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)1881502561504977046L, (long)l);
        }
        if (callSite != false) {
            if (object == false) {
                return;
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = this.a;
            objectArray5[0] = l12;
            uZ.b(objectArray5);
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l14;
            object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)2013182601410849912L, (long)l);
        }
        if (object == false) {
            return;
        }
        double d = py_.l.player.getDeltaMovement().x() * (double)this.a.A.a(new Object[0]).intValue();
        double d9 = py_.l.player.getDeltaMovement().z() * (double)this.a.A.a(new Object[0]).intValue();
        if (py_.l.level.getChunkSource().hasChunk((int)((py_.l.player.getX() + d) / 16.0), (int)((py_.l.player.getZ() + d9) / 16.0))) return;
        Object[] objectArray7 = new Object[4];
        objectArray7[3] = l15;
        objectArray7[2] = (double)0.1f;
        objectArray7[1] = 50;
        objectArray7[0] = this.a;
        uZ.a(objectArray7);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        block97: {
            boolean bl;
            long l16;
            long l17;
            long l18;
            block95: {
                block96: {
                    long l19;
                    block100: {
                        Object object;
                        block94: {
                            gf_ gf_2 = (gf_)objectArray[0];
                            l15 = (Long)objectArray[1];
                            long l20 = l15;
                            l18 = l20 ^ 0x5E10B1479AABL;
                            l14 = l20 ^ 0x3CB232FC2817L;
                            l17 = l20 ^ 0x2552109464DAL;
                            l13 = l20 ^ 0x3CE66D1A21ADL;
                            long l21 = l20 ^ 0x7A215307E35AL;
                            long l22 = l20 ^ 0x252C1D2267A5L;
                            l12 = l20 ^ 0x1A5BA24EFB31L;
                            l11 = l20 ^ 0x3E8B383BF600L;
                            long l23 = l20 ^ 0x7B7E08EFCB7AL;
                            l19 = l20 ^ 0x61ABBF5E8E59L;
                            l10 = l20 ^ 0x42C0465D4F7FL;
                            l = l20 ^ 0x757006A6A997L;
                            l16 = l20 ^ 0x41588966DB81L;
                            CallSite callSite = StringDecryptor.a("r", (long)-5968172130200387438L, (long)l15);
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l21;
                            object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5945746652571951513L, (long)l15);
                            if (callSite != false) return (boolean)object;
                            try {
                                if (object == false) break block94;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l22;
                            boolean bl2 = r1.a(objectArray3);
                            if (!bl2) break block94;
                            Object[] objectArray4 = new Object[1];
                            objectArray4[0] = l23;
                            CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-6013992765550406144L, (long)l15);
                            if (callSite2 != false) break block100;
                        }
                        object = false;
                        return (boolean)object;
                    }
                    if (py_.l.player.onGround()) {
                        this.c = py_.l.player.getY();
                        this.d = true;
                    }
                    bl = sH.a();
                    try {
                        if (!this.I) break block95;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    boolean bl3 = bl;
                    if (!bl3) break block96;
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l19;
                    boolean bl4 = sH.c(objectArray5);
                    if (bl4) return true;
                }
                this.I = false;
                this.k.a(new Object[0]);
                if (!bl) return true;
                Object[] objectArray6 = new Object[4];
                objectArray6[3] = new Object[0];
                objectArray6[2] = "Baritone finished walking";
                objectArray6[1] = StringDecryptor.a("\u00fd", (Object)this.a, (long)-6001490227419578666L, (long)l15);
                objectArray6[0] = l10;
                ChatUtility.d(objectArray6);
                return true;
            }
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l18;
            if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)-5952013756778964242L, (long)l15) == false) {
                return true;
            }
            if (this.a.at.a().booleanValue()) {
                block98: {
                    boolean bl5;
                    try {
                        bl5 = bl;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (!bl5) break block97;
                    py_ py_2 = this;
                    if (py_2.K == null) break block97;
                    Object[] objectArray8 = new Object[1];
                    objectArray8[0] = l12;
                    CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)-5943135150886811598L, (long)l15);
                    if (callSite != false) break block98;
                    Object[] objectArray9 = new Object[4];
                    objectArray9[3] = l17;
                    objectArray9[2] = 10.0;
                    objectArray9[1] = Float.valueOf(this.L);
                    objectArray9[0] = this.K;
                    CallSite callSite3 = StringDecryptor.a("r", (Object)objectArray9, (long)-5767043341957338805L, (long)l15);
                    if (callSite3 == false) break block97;
                }
                Object[] objectArray10 = new Object[1];
                objectArray10[0] = l16;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray10, (long)-5945426397662566704L, (long)l15);
                return true;
            }
        }
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l12;
        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray11, (long)-5943135150886811598L, (long)l15) != false) {
            block99: {
                boolean bl;
                try {
                    bl = this.J;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (bl) break block99;
                Object[] objectArray12 = new Object[4];
                objectArray12[3] = new Object[0];
                objectArray12[2] = "Stuck, stopping e-fly";
                objectArray12[1] = StringDecryptor.a("\u00fd", (Object)this.a, (long)-6001490227419578666L, (long)l15);
                objectArray12[0] = l10;
                ChatUtility.d(objectArray12);
                this.J = true;
            }
            Object[] objectArray13 = new Object[1];
            objectArray13[0] = l11;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray13, (long)-5942432022314329939L, (long)l15);
            this.k.a(new Object[0]);
            Object[] objectArray14 = new Object[2];
            objectArray14[1] = false;
            objectArray14[0] = l14;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray14, (long)-6038730362126238387L, (long)l15);
            return true;
        }
        this.J = false;
        if (this.a.ar.a() == false) return true;
        ItemStack itemStack = py_.l.player.getItemBySlot(EquipmentSlot.CHEST);
        try {
            if (itemStack.getDamageValue() <= 10) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray15 = new Object[1];
        objectArray15[0] = l13;
        CallSite callSite = StringDecryptor.a("\u00fd", (Object)lj_.x, (Object)objectArray15, (long)-5879507502835991288L, (long)l15);
        if (callSite == -1) return true;
        if (StringDecryptor.a("\u00fd", (Object)lj_.x, (Object)new Object[0], (long)-5971038338663021377L, (long)l15) == false) {
            // empty if block
        }
        Object[] objectArray16 = new Object[2];
        objectArray16[1] = l;
        objectArray16[0] = true;
        StringDecryptor.a("\u00fd", (Object)lj_.x, (Object)objectArray16, (long)-5975108119817678552L, (long)l15);
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void v(Object[] objectArray) {
        int n;
        int n10;
        int n11;
        long l;
        block18: {
            block17: {
                Vec3 vec3;
                long l10 = (Long)objectArray[0];
                long l11 = l10 = P ^ l10;
                long l12 = l11 ^ 0x45D7443E5FFAL;
                long l13 = l11 ^ 0x47EE4EF981EDL;
                long l14 = l11 ^ 0x5C3766561337L;
                long l15 = l11 ^ 0x3BA5309F3892L;
                long l16 = l11 ^ 0x79755CCC9965L;
                l = l11 ^ 0x1CC82F8080C0L;
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = new Object[0];
                objectArray2[2] = "Using baritone to walk around obstructions";
                objectArray2[1] = StringDecryptor.a("\u00fd", (Object)this.a, (long)-2640493623804753605L, (long)l10);
                objectArray2[0] = l15;
                ChatUtility.d(objectArray2);
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l13;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-2709683828597838016L, (long)l10);
                CallSite callSite = StringDecryptor.a("r", (long)-2820196733360212550L, (long)l10);
                this.k.a(new Object[0]);
                CallSite callSite2 = callSite;
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = false;
                objectArray4[0] = l12;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-2603247849540220256L, (long)l10);
                this.I = true;
                double d = 5.0;
                double d9 = 0.0;
                if (this.M != null) {
                    vec3 = py_.l.player.position().add(this.M.scale(d));
                    n11 = (int)Math.floor(vec3.x);
                    n10 = (int)Math.floor(vec3.z);
                } else {
                    float f = (float)Math.toRadians(Mth.wrapDegrees(this.L));
                    n11 = (int)Math.floor(this.K.x - (double)Mth.sin(f) * d);
                    n10 = (int)Math.floor(this.K.z + (double)Mth.cos(f) * d);
                    d9 = Math.sqrt(Math.pow(py_.l.player.getX() - this.K.x, 2.0) + Math.pow(py_.l.player.getZ() - this.K.z, 2.0));
                    d += d9;
                }
                while (true) {
                    Object[] objectArray5 = new Object[4];
                    objectArray5[3] = l14;
                    objectArray5[2] = 10.0;
                    objectArray5[1] = Float.valueOf(this.L);
                    objectArray5[0] = new Vec3(n11, this.K.y, n10);
                    if (StringDecryptor.a("r", (Object)objectArray5, (long)-2874948270309007706L, (long)l10) == false || !(d < 50.0 + d9)) break;
                    d += 5.0;
                    if (this.M != null) {
                        vec3 = py_.l.player.position().add(this.M.scale(d));
                        n11 = (int)Math.floor(vec3.x);
                        n10 = (int)Math.floor(vec3.z);
                        continue;
                    }
                    float f = (float)Math.toRadians(Mth.wrapDegrees(this.L));
                    n11 = (int)Math.floor(this.K.x - (double)Mth.sin(f) * d);
                    n10 = (int)Math.floor(this.K.z + (double)Mth.cos(f) * d);
                }
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l16;
                if (sH.j(objectArray6)) {
                    Object[] objectArray7 = new Object[4];
                    objectArray7[3] = new Object[0];
                    objectArray7[2] = "Walking to censored which is " + (int)d + " blocks further";
                    objectArray7[1] = StringDecryptor.a("\u00fd", (Object)this.a, (long)-2640493623804753605L, (long)l10);
                    objectArray7[0] = l15;
                    ChatUtility.d(objectArray7);
                } else {
                    int n12 = (int)d;
                    int n13 = n10;
                    int n14 = n11;
                    Object[] objectArray8 = new Object[4];
                    objectArray8[3] = new Object[0];
                    objectArray8[2] = "Walking to " + n14 + ", " + n13 + " which is " + n12 + " blocks further";
                    objectArray8[1] = StringDecryptor.a("\u00fd", (Object)this.a, (long)-2640493623804753605L, (long)l10);
                    objectArray8[0] = l15;
                    ChatUtility.d(objectArray8);
                }
                try {
                    if (!this.a.av.a().booleanValue()) break block17;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                n = this.a.aw.a(new Object[0]);
                break block18;
            }
            n = (int)this.K.y;
        }
        int n15 = n;
        this.K = new Vec3(n11, this.K.y, n10);
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = new BlockPos(n11, n15, n10);
        objectArray9[0] = l;
        sH.f(objectArray9);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean t(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = P ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-545783276289075958L, (long)l);
        LocalPlayer localPlayer = py_.l.player;
        if (callSite != false) {
            try {
                if (!localPlayer.horizontalCollision) {
                    return false;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            localPlayer = py_.l.player;
        }
        BlockPos blockPos = BlockPos.containing(localPlayer.position());
        Direction direction = Direction.fromYRot(Math.round(py_.l.player.getYRot() / 90.0f) * 0);
        BlockPos blockPos2 = blockPos.relative(direction);
        boolean bl = py_.l.level.getBlockState(blockPos2).isAir();
        if (callSite == false) return bl;
        try {
            if (!bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        boolean bl2 = py_.l.level.getBlockState(blockPos2.above()).isAir();
        if (!bl2) return true;
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean u(Object[] objectArray) {
        Object object;
        block40: {
            Vec3 vec3 = (Vec3)objectArray[0];
            float f = ((Float)objectArray[1]).floatValue();
            double d = (Double)objectArray[2];
            long l = (Long)objectArray[3];
            long l10 = (l = P ^ l) ^ 0x4C717623C8C8L;
            CallSite callSite = StringDecryptor.a("r", (long)7460144655140276961L, (long)l);
            Vec3 vec32 = vec3;
            if (callSite != false) {
                try {
                    if (vec32 == null) {
                        return false;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                vec32 = ((Vec3)((Object)StringDecryptor.a("r", (Object)new Object[]{Float.valueOf(f)}, (long)7214752625546283039L, (long)l))).scale(d);
            }
            Vec3 vec33 = vec32;
            Vec3 vec34 = ((Vec3)((Object)StringDecryptor.a("r", (Object)new Object[]{Float.valueOf(f + 90.0f)}, (long)7214752625546283039L, (long)l))).scale((double)py_.l.player.getBbWidth() * 0.499);
            Vec3 vec35 = ((Vec3)((Object)StringDecryptor.a("r", (Object)new Object[]{Float.valueOf(f - 90.0f)}, (long)7214752625546283039L, (long)l))).scale((double)py_.l.player.getBbWidth() * 0.499);
            Vec3 vec36 = vec3.add(0.0, 2.0, 0.0);
            Vec3 vec37 = vec3.add(vec34);
            Vec3 vec38 = vec36.add(vec34);
            Vec3 vec39 = vec3.add(vec35);
            Vec3 vec310 = vec36.add(vec35);
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = vec3.add(vec33);
            objectArray2[1] = l10;
            objectArray2[0] = vec3;
            object = StringDecryptor.a("r", (Object)objectArray2, (long)7448323174766049057L, (long)l);
            if (callSite == false) return (boolean)object;
            try {
                if (object != false) break block40;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = vec36.add(vec33);
            objectArray3[1] = l10;
            objectArray3[0] = vec36;
            CallSite callSite2 = StringDecryptor.a("r", (Object)objectArray3, (long)7448323174766049057L, (long)l);
            if (callSite2 != false) break block40;
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = vec37.add(vec33);
            objectArray4[1] = l10;
            objectArray4[0] = vec37;
            CallSite callSite3 = StringDecryptor.a("r", (Object)objectArray4, (long)7448323174766049057L, (long)l);
            if (callSite3 != false) break block40;
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = vec38.add(vec33);
            objectArray5[1] = l10;
            objectArray5[0] = vec38;
            CallSite callSite4 = StringDecryptor.a("r", (Object)objectArray5, (long)7448323174766049057L, (long)l);
            if (callSite4 != false) break block40;
            Object[] objectArray6 = new Object[3];
            objectArray6[2] = vec39.add(vec33);
            objectArray6[1] = l10;
            objectArray6[0] = vec39;
            CallSite callSite5 = StringDecryptor.a("r", (Object)objectArray6, (long)7448323174766049057L, (long)l);
            if (callSite5 != false) break block40;
            Object[] objectArray7 = new Object[3];
            objectArray7[2] = vec310.add(vec33);
            objectArray7[1] = l10;
            objectArray7[0] = vec310;
            CallSite callSite6 = StringDecryptor.a("r", (Object)objectArray7, (long)7448323174766049057L, (long)l);
            if (callSite6 == false) {
                object = false;
                return (boolean)object;
            }
        }
        object = true;
        return (boolean)object;
    }

    private static boolean v(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        long l = (Long)objectArray[1];
        Vec3 vec32 = (Vec3)objectArray[2];
        l = P ^ l;
        boolean bl = py_.l.level.clip(new ClipContext(vec3, vec32, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, py_.l.player)).getType() != HitResult.Type.MISS;
        return bl;
    }

    private static Vec3 a(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        float f5 = -f * ((float)Math.PI / 180);
        return new Vec3(Mth.sin(f5), 0.0, Mth.cos(f5));
    }

    private void w(Object[] objectArray) {
        block7: {
            long l = (Long)objectArray[0];
            l = P ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-1093291051302462027L, (long)l);
            block2: while (!this.i.isEmpty()) {
                StringDecryptor.a("\u00fd", (Object)py_.l.player.connection.getConnection(), (Object)((Packet)this.i.poll()), null, (long)-1100358721909090164L, (long)l);
                do {
                    CallSite callSite2 = callSite;
                    if (l >= 0L) {
                        if (callSite2 == false) break block7;
                        callSite2 = callSite;
                    }
                    if (callSite2 != false) continue block2;
                } while (l < 0L);
                break;
            }
            while (!this.j.isEmpty()) {
                StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{(Packet)this.j.poll()}, (long)-880632830853378766L, (long)l);
                if (callSite != false) continue;
            }
        }
    }

    private void x(Object[] objectArray) {
        Packet packet = (Packet)objectArray[0];
        Packet packet2 = packet;
        l.execute(() -> {
            block5: {
                long l = P ^ 0x52ABD942C19BL;
                long l10 = l ^ 0x36DB2668A1EFL;
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    if (!r1.a(objectArray)) return;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        throw new RuntimeException(matchException2);
                    }
                }
                if (py_.l.player.connection != null) break block5;
                return;
            }
            packet2.handle(py_.l.player.connection);
        });
    }

    private static /* synthetic */ String lambda$dbgCaller$0(Stream stream) {
        return stream.skip(2L).limit(4L).map(stackFrame -> {
            String string = stackFrame.getClassName();
            return string.substring(string.lastIndexOf(46) + 1) + "." + stackFrame.getMethodName();
        }).collect(Collectors.joining("<-"));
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

