/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.dv_;
import dev.boze.client.hH;
import dev.boze.client.hN;
import dev.boze.client.hO;
import dev.boze.client.hS;
import dev.boze.client.hq_;
import dev.boze.client.hw_;
import dev.boze.client.hx_;
import dev.boze.client.hy_;
import dev.boze.client.i4;
import dev.boze.client.iK;
import dev.boze.client.i__;
import dev.boze.client.iw_;
import dev.boze.client.jg_;
import dev.boze.client.jh_;
import dev.boze.client.jj_;
import dev.boze.client.k5;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.qs_;
import dev.boze.client.qt_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class iU
extends iK {
    public final qs_ r;
    private final hq_ s;
    private final hq_ t;
    private final hq_ u;
    private final hH v;
    private final hH w;
    private final String x;
    private final iw_ y;
    private static final long A = 32117724019408L;
    private static final Map H = new HashMap(13);

    public iU(String string, qs_ qs_2, long l, iw_ iw_2) {
        long l10 = (l = A ^ l) ^ 0x1F0303C8B7A0L;
        int n = (int)(l10 >>> 48);
        long l11 = l10 << 16 >>> 16;
        super((char)n, "Edit " + string, i__.AddClose, 0.125, 0.4, 4, l11);
        this.r = qs_2;
        this.x = string;
        this.y = iw_2;
        this.s = new hw_(this, "Angle", 0.0, 0.0, 0.0, 0.0, qs_2);
        this.t = new hx_(this, "Scale", 0.0, 0.0, 0.0, 0.0, qs_2);
        this.u = new hy_(this, "Motion", 0.0, 0.0, 0.0, 0.0, qs_2);
        this.v = new hN(this, "HSB", 0.0, 0.0, 0.0, 0.0, qs_2);
        this.w = new hO(this, "Mirror", 0.0, 0.0, 0.0, 0.0, qs_2);
    }

    @Override
    public void a(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        int n = (Integer)objectArray[1];
        int n10 = (Integer)objectArray[2];
        long l = (Long)objectArray[3];
        float f = ((Float)objectArray[4]).floatValue();
        long l10 = l ^ 0L;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = Float.valueOf(f);
        objectArray2[3] = l10;
        objectArray2[2] = n10;
        objectArray2[1] = n;
        objectArray2[0] = guiGraphicsExtractor;
        super.a(objectArray2);
    }

    @Override
    public void j(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x1C6224A18E3CL;
        long l12 = l10 ^ 0x3F34141DAFCL;
        long l13 = l10 ^ 0x4AC1FD352004L;
        long l14 = l10 ^ 0x4C11368E01BBL;
        long l15 = l10 ^ 0x31FF71CF42AL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l14;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = "Add Color";
        objectArray3[0] = l13;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l14;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = "Save";
        objectArray5[0] = l13;
        double d = Math.max(q6.a(objectArray2).f(objectArray3), q6.a(objectArray4).f(objectArray5)) + hS.a * 6.0;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l14;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l11;
        double d9 = q6.a(objectArray6).h(objectArray7) + hS.a * 6.0;
        double d10 = this.c + this.e - d9 - hS.a * 6.0;
        double d11 = hS.a * 6.0;
        double d12 = d * 2.0 + d11;
        double d13 = this.b + (this.d - d12) / 2.0;
        double d14 = d13;
        double d15 = d10;
        double d16 = d;
        double d17 = d9;
        int n = 15;
        double d18 = StringDecryptor.a("r", (Object)new Object[0], (long)4627085698171708097L, (long)l) != false ? hS.a * 6.0 : 0.0;
        Object[] objectArray8 = new Object[8];
        objectArray8[7] = StringDecryptor.a("r", (Object)new Object[0], (long)4761026094717250809L, (long)l);
        objectArray8[6] = l12;
        objectArray8[5] = d18;
        objectArray8[4] = n;
        objectArray8[3] = d17;
        objectArray8[2] = d16;
        objectArray8[1] = d15;
        objectArray8[0] = d14;
        qj_.n(objectArray8);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l14;
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l14;
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = "Add Color";
        objectArray11[0] = l13;
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l14;
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l11;
        Object[] objectArray14 = new Object[5];
        objectArray14[4] = l15;
        objectArray14[3] = StringDecryptor.a("r", (Object)new Object[0], (long)4899286209370339124L, (long)l);
        objectArray14[2] = d10 + d9 * 0.5 - q6.a(objectArray12).h(objectArray13) * 0.5;
        objectArray14[1] = d13 + d * 0.5 - q6.a(objectArray10).f(objectArray11) * 0.5;
        objectArray14[0] = "Add Color";
        q6.a(objectArray9).j(objectArray14);
        double d19 = d13 + d + d11;
        double d20 = d19;
        double d21 = d10;
        double d22 = d;
        double d23 = d9;
        int n10 = 15;
        double d24 = StringDecryptor.a("r", (Object)new Object[0], (long)4627085698171708097L, (long)l) != false ? hS.a * 6.0 : 0.0;
        Object[] objectArray15 = new Object[8];
        objectArray15[7] = StringDecryptor.a("r", (Object)new Object[0], (long)4761026094717250809L, (long)l);
        objectArray15[6] = l12;
        objectArray15[5] = d24;
        objectArray15[4] = n10;
        objectArray15[3] = d23;
        objectArray15[2] = d22;
        objectArray15[1] = d21;
        objectArray15[0] = d20;
        qj_.n(objectArray15);
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l14;
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l14;
        Object[] objectArray18 = new Object[2];
        objectArray18[1] = "Save";
        objectArray18[0] = l13;
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l14;
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l11;
        Object[] objectArray21 = new Object[5];
        objectArray21[4] = l15;
        objectArray21[3] = StringDecryptor.a("r", (Object)new Object[0], (long)4899286209370339124L, (long)l);
        objectArray21[2] = d10 + d9 * 0.5 - q6.a(objectArray19).h(objectArray20) * 0.5;
        objectArray21[1] = d19 + d * 0.5 - q6.a(objectArray17).f(objectArray18) * 0.5;
        objectArray21[0] = "Save";
        q6.a(objectArray16).j(objectArray21);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = l;
        long l11 = l10 ^ 0x4DE65F0EF8D8L;
        long l12 = l10 ^ 0x2F7D71633523L;
        long l13 = l10 ^ 0x1191DA4FC6DL;
        long l14 = l10 ^ 0x46AE1EC7210L;
        long l15 = l10 ^ 0x1B45869A56E0L;
        long l16 = l10 ^ 0x7512120445DEL;
        long l17 = l10 ^ 0x3501877DB85CL;
        long l18 = l10 ^ 0x1D954D21775FL;
        long l19 = l10 ^ 0x521774F0904DL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l18;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = "Add Color";
        objectArray3[0] = l15;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l18;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = "Save";
        objectArray5[0] = l15;
        double d10 = Math.max(q6.a(objectArray2).f(objectArray3), q6.a(objectArray4).f(objectArray5)) + hS.a * 6.0;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l18;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l11;
        double d11 = q6.a(objectArray6).h(objectArray7) + hS.a * 6.0;
        double d12 = this.c + this.e - d11 - hS.a * 6.0;
        double d13 = hS.a * 6.0;
        double d14 = d10 * 2.0 + d13;
        double d15 = this.b + (this.d - d14) / 2.0;
        CallSite callSite = StringDecryptor.a("r", (long)3809233238129108138L, (long)l);
        Object[] objectArray8 = new Object[7];
        objectArray8[6] = d11;
        objectArray8[5] = d10;
        objectArray8[4] = l13;
        objectArray8[3] = d12;
        objectArray8[2] = d15;
        objectArray8[1] = d9;
        objectArray8[0] = d;
        if (iU.e(objectArray8)) {
            iU.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
            qt_ qt_3 = new qt_(148, 123, 211);
            Object[] objectArray9 = new Object[3];
            objectArray9[2] = new i4("New Color", qt_3, this, qt_2 -> this.r.e.add(qt_2), l17);
            objectArray9[1] = this;
            objectArray9[0] = l14;
            wo.j.b(objectArray9);
            return;
        }
        double d16 = d15 + d10 + d13;
        Object[] objectArray10 = new Object[7];
        objectArray10[6] = d11;
        objectArray10[5] = d10;
        objectArray10[4] = l13;
        objectArray10[3] = d12;
        objectArray10[2] = d16;
        objectArray10[1] = d9;
        objectArray10[0] = d;
        if (iU.e(objectArray10)) {
            iU.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
            HashMap hashMap = k5.x.y;
            synchronized (hashMap) {
                k5.x.y.put(this.x, this.r);
            }
            Object[] objectArray11 = new Object[1];
            objectArray11[0] = l16;
            wo.j.c(objectArray11);
            return;
        }
        double d17 = hS.a * 24.0;
        double d18 = this.c + hS.a * 36.0;
        double d19 = this.d - hS.a * 24.0;
        double d20 = this.b + hS.a * 12.0;
        int n = 0;
        while (n < this.r.e.size()) {
            Object[] objectArray12 = new Object[2];
            objectArray12[1] = d17;
            objectArray12[0] = d18;
            double d21 = jj_.d(objectArray12);
            int n10 = 0;
            if (this.r.e.size() > 2) {
                ++n10;
            }
            ++n10;
            ++n10;
            if (n < this.r.e.size() - 1) {
                boolean bl;
                try {
                    int n11 = n10++;
                    Object[] objectArray13 = new Object[4];
                    objectArray13[3] = n11;
                    objectArray13[2] = d19;
                    objectArray13[1] = d20;
                    objectArray13[0] = l12;
                    Object[] objectArray14 = new Object[5];
                    objectArray14[4] = d21;
                    objectArray14[3] = jj_.c(objectArray13);
                    objectArray14[2] = d9;
                    objectArray14[1] = l19;
                    objectArray14[0] = d;
                    bl = jj_.b(objectArray14);
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (bl) {
                    jj_.a(new Object[0]);
                    qt_ qt_4 = (qt_)this.r.e.get(n);
                    this.r.e.set(n, (qt_)this.r.e.get(n + 1));
                    this.r.e.set(n + 1, qt_4);
                    return;
                }
            }
            if (n > 0) {
                Object[] objectArray15 = new Object[4];
                objectArray15[3] = n10;
                objectArray15[2] = d19;
                objectArray15[1] = d20;
                objectArray15[0] = l12;
                double d22 = d21;
                double d23 = jj_.c(objectArray15);
                double d24 = d9;
                Object[] objectArray16 = new Object[5];
                objectArray16[4] = d22;
                objectArray16[3] = d23;
                objectArray16[2] = d24;
                objectArray16[1] = l19;
                objectArray16[0] = d;
                if (jj_.b(objectArray16)) {
                    jj_.a(new Object[0]);
                    qt_ qt_5 = (qt_)this.r.e.get(n);
                    this.r.e.set(n, (qt_)this.r.e.get(n - 1));
                    this.r.e.set(n - 1, qt_5);
                    return;
                }
            }
            d18 += d17 + hS.a * 6.0;
            ++n;
        }
        return;
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void p(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        int n = (Integer)objectArray[1];
        double d = (Double)objectArray[2];
        double d9 = (Double)objectArray[3];
        long l = (Long)objectArray[4];
        double d10 = (Double)objectArray[5];
        double d11 = (Double)objectArray[6];
        long l10 = l;
        long l11 = l10 ^ 0x24C72DC84E86L;
        long l12 = l10 ^ 0x13A882999587L;
        long l13 = l10 ^ 0x39969019D25AL;
        long l14 = l10 ^ 0x3E6046D45C80L;
        long l15 = l10 ^ 0x5A5F8A4B74C2L;
        CallSite callSite = StringDecryptor.a("r", (long)5745628388178275708L, (long)l);
        qt_ qt_2 = (qt_)this.r.e.get(n);
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = false;
        objectArray2[4] = d11;
        objectArray2[3] = l15;
        objectArray2[2] = d10;
        objectArray2[1] = d9;
        objectArray2[0] = d;
        jg_.c(objectArray2);
        CallSite callSite2 = callSite;
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = l14;
        objectArray3[3] = qt_2;
        objectArray3[2] = d11;
        objectArray3[1] = d9;
        objectArray3[0] = d;
        jg_.a(objectArray3);
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = l12;
        objectArray4[3] = d11;
        objectArray4[2] = d9;
        objectArray4[1] = d;
        objectArray4[0] = String.format("#%02X%02X%02X", qt_2.d, qt_2.e, qt_2.f);
        jg_.b(objectArray4);
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = d11;
        objectArray5[0] = d9;
        double d12 = jj_.d(objectArray5);
        int n10 = 0;
        int n11 = this.r.e.size();
        int n12 = 2;
        if (callSite2 != false) {
            block10: {
                try {
                    if (n11 <= n12) break block10;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                int n13 = n10++;
                Object[] objectArray6 = new Object[4];
                objectArray6[3] = n13;
                objectArray6[2] = d10;
                objectArray6[1] = d;
                objectArray6[0] = l11;
                Object[] objectArray7 = new Object[4];
                objectArray7[3] = l13;
                objectArray7[2] = d12;
                objectArray7[1] = jj_.c(objectArray6);
                objectArray7[0] = dv_.DELETE;
                jh_.a(objectArray7);
            }
            int n14 = n10++;
            Object[] objectArray8 = new Object[4];
            objectArray8[3] = n14;
            objectArray8[2] = d10;
            objectArray8[1] = d;
            objectArray8[0] = l11;
            Object[] objectArray9 = new Object[4];
            objectArray9[3] = l13;
            objectArray9[2] = d12;
            objectArray9[1] = jj_.c(objectArray8);
            objectArray9[0] = dv_.DUPLICATE;
            jh_.a(objectArray9);
            int n15 = n10++;
            Object[] objectArray10 = new Object[4];
            objectArray10[3] = n15;
            objectArray10[2] = d10;
            objectArray10[1] = d;
            objectArray10[0] = l11;
            Object[] objectArray11 = new Object[4];
            objectArray11[3] = l13;
            objectArray11[2] = d12;
            objectArray11[1] = jj_.c(objectArray10);
            objectArray11[0] = dv_.EDIT;
            jh_.a(objectArray11);
            n11 = n;
            n12 = this.r.e.size() - 1;
        }
        if (n11 < n12) {
            int n16 = n10++;
            Object[] objectArray12 = new Object[4];
            objectArray12[3] = n16;
            objectArray12[2] = d10;
            objectArray12[1] = d;
            objectArray12[0] = l11;
            Object[] objectArray13 = new Object[4];
            objectArray13[3] = l13;
            objectArray13[2] = d12;
            objectArray13[1] = jj_.c(objectArray12);
            objectArray13[0] = dv_.EXPAND_MORE;
            jh_.a(objectArray13);
        }
        if (n <= 0) return;
        Object[] objectArray14 = new Object[4];
        objectArray14[3] = n10;
        objectArray14[2] = d10;
        objectArray14[1] = d;
        objectArray14[0] = l11;
        Object[] objectArray15 = new Object[4];
        objectArray15[3] = l13;
        objectArray15[2] = d12;
        objectArray15[1] = jj_.c(objectArray14);
        objectArray15[0] = dv_.EXPAND_LESS;
        jh_.a(objectArray15);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        ((Integer)objectArray[2]).intValue();
        double d = (Double)objectArray[3];
        double d9 = (Double)objectArray[4];
        double d10 = (Double)objectArray[5];
        double d11 = (Double)objectArray[6];
        double d12 = (Double)objectArray[7];
        double d13 = (Double)objectArray[8];
        long l10 = l;
        long l11 = l10 ^ 0x303752F3F2D1L;
        long l12 = l10 ^ 0x1B20C27CB5E2L;
        long l13 = l10 ^ 0x2A4BA4ED7FAEL;
        long l14 = l10 ^ 0x4D5D576057BFL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = d11;
        objectArray2[0] = d9;
        double d14 = jj_.d(objectArray2);
        CallSite callSite = StringDecryptor.a("r", (long)-923516956716620968L, (long)l);
        int n10 = 0;
        int n11 = this.r.e.size();
        if (callSite == false) {
            block42: {
                try {
                    if (n11 <= 2) break block42;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                int n12 = n10++;
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = n12;
                objectArray3[2] = d10;
                objectArray3[1] = d;
                objectArray3[0] = l11;
                Object[] objectArray4 = new Object[5];
                objectArray4[4] = d14;
                objectArray4[3] = jj_.c(objectArray3);
                objectArray4[2] = d13;
                objectArray4[1] = l14;
                objectArray4[0] = d12;
                boolean bl = jj_.b(objectArray4);
                if (!bl) break block42;
                jj_.a(new Object[0]);
                this.r.e.remove(n);
                return true;
            }
            int n13 = n10++;
            Object[] objectArray5 = new Object[4];
            objectArray5[3] = n13;
            objectArray5[2] = d10;
            objectArray5[1] = d;
            objectArray5[0] = l11;
            Object[] objectArray6 = new Object[5];
            objectArray6[4] = d14;
            objectArray6[3] = jj_.c(objectArray5);
            objectArray6[2] = d13;
            objectArray6[1] = l14;
            objectArray6[0] = d12;
            n11 = jj_.b(objectArray6) ? 1 : 0;
        }
        if (callSite == false) {
            block43: {
                try {
                    if (n11 == 0) break block43;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                jj_.a(new Object[0]);
                this.r.e.add(n + 1, ((qt_)this.r.e.get(n)).c(new Object[0]));
                return true;
            }
            int n14 = n10++;
            Object[] objectArray7 = new Object[4];
            objectArray7[3] = n14;
            objectArray7[2] = d10;
            objectArray7[1] = d;
            objectArray7[0] = l11;
            Object[] objectArray8 = new Object[5];
            objectArray8[4] = d14;
            objectArray8[3] = jj_.c(objectArray7);
            objectArray8[2] = d13;
            objectArray8[1] = l14;
            objectArray8[0] = d12;
            n11 = jj_.b(objectArray8) ? 1 : 0;
        }
        if (callSite == false) {
            block44: {
                try {
                    if (n11 == 0) break block44;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                jj_.a(new Object[0]);
                int n15 = n;
                iU iU2 = this;
                Object[] objectArray9 = new Object[3];
                objectArray9[2] = new i4("Color " + (n + 1), (qt_)this.r.e.get(n), this, qt_2 -> this.r.e.set(n15, qt_2), l13);
                objectArray9[1] = this;
                objectArray9[0] = l12;
                wo.j.b(objectArray9);
                return true;
            }
            n11 = n;
        }
        if (callSite == false) {
            block45: {
                try {
                    if (n11 >= this.r.e.size() - 1) break block45;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                int n16 = n10++;
                Object[] objectArray10 = new Object[4];
                objectArray10[3] = n16;
                objectArray10[2] = d10;
                objectArray10[1] = d;
                objectArray10[0] = l11;
                Object[] objectArray11 = new Object[5];
                objectArray11[4] = d14;
                objectArray11[3] = jj_.c(objectArray10);
                objectArray11[2] = d13;
                objectArray11[1] = l14;
                objectArray11[0] = d12;
                boolean bl = jj_.b(objectArray11);
                if (bl) {
                    jj_.a(new Object[0]);
                    qt_ qt_3 = (qt_)this.r.e.get(n);
                    this.r.e.set(n, (qt_)this.r.e.get(n + 1));
                    this.r.e.set(n + 1, qt_3);
                    return true;
                }
            }
            n11 = n;
        }
        if (callSite != false) return n11 != 0;
        try {
            if (n11 <= 0) return 0 != 0;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray12 = new Object[4];
        objectArray12[3] = n10;
        objectArray12[2] = d10;
        objectArray12[1] = d;
        objectArray12[0] = l11;
        Object[] objectArray13 = new Object[5];
        objectArray13[4] = d14;
        objectArray13[3] = jj_.c(objectArray12);
        objectArray13[2] = d13;
        objectArray13[1] = l14;
        objectArray13[0] = d12;
        boolean bl = jj_.b(objectArray13);
        if (!bl) return 0 != 0;
        jj_.a(new Object[0]);
        qt_ qt_4 = (qt_)this.r.e.get(n);
        this.r.e.set(n, (qt_)this.r.e.get(n - 1));
        this.r.e.set(n - 1, qt_4);
        return true;
    }

    @Override
    public void s(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        double d = (Double)objectArray[1];
        double d9 = (Double)objectArray[2];
        long l = (Long)objectArray[3];
        long l10 = l;
        long l11 = l10 ^ 0x204376C3A1A2L;
        long l12 = l10 ^ 0x204376C3A1A2L;
        this.s.c = this.b + hS.a * 12.0;
        this.s.d = d;
        this.s.e = this.d - hS.a * 24.0;
        this.s.f = d9;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = Float.valueOf(0.0f);
        objectArray2[3] = 0;
        objectArray2[2] = 0;
        objectArray2[1] = guiGraphicsExtractor;
        objectArray2[0] = l12;
        this.s.a(objectArray2);
        this.t.c = this.b + hS.a * 12.0;
        this.t.d = d + (d9 + hS.a * 6.0);
        this.t.e = this.d - hS.a * 24.0;
        this.t.f = d9;
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = Float.valueOf(0.0f);
        objectArray3[3] = 0;
        objectArray3[2] = 0;
        objectArray3[1] = guiGraphicsExtractor;
        objectArray3[0] = l12;
        this.t.a(objectArray3);
        this.u.c = this.b + hS.a * 12.0;
        this.u.d = d + (d9 + hS.a * 6.0) * 2.0;
        this.u.e = this.d - hS.a * 24.0;
        this.u.f = d9;
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = Float.valueOf(0.0f);
        objectArray4[3] = 0;
        objectArray4[2] = 0;
        objectArray4[1] = guiGraphicsExtractor;
        objectArray4[0] = l12;
        this.u.a(objectArray4);
        double d10 = d + (d9 + hS.a * 6.0) * 3.0;
        this.v.c = this.b + hS.a * 12.0;
        this.v.d = d10;
        this.v.e = (this.d - hS.a * 24.0) / 2.0;
        this.v.f = d9;
        Object[] objectArray5 = new Object[5];
        objectArray5[4] = Float.valueOf(0.0f);
        objectArray5[3] = 0;
        objectArray5[2] = 0;
        objectArray5[1] = guiGraphicsExtractor;
        objectArray5[0] = l11;
        this.v.a(objectArray5);
        this.w.c = this.b + hS.a * 12.0 + (this.d - hS.a * 24.0) / 2.0;
        this.w.d = d10;
        this.w.e = (this.d - hS.a * 24.0) / 2.0;
        this.w.f = d9;
        Object[] objectArray6 = new Object[5];
        objectArray6[4] = Float.valueOf(0.0f);
        objectArray6[3] = 0;
        objectArray6[2] = 0;
        objectArray6[1] = guiGraphicsExtractor;
        objectArray6[0] = l11;
        this.w.a(objectArray6);
    }

    @Override
    public void r(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x7D7B490779B0L;
        long l12 = l10 ^ 0x4C102F96B3FCL;
        jj_.a(new Object[0]);
        qt_ qt_2 = new qt_(148, 123, 211);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = new i4("New Color", qt_2, this, this.r.e::add, l12);
        objectArray2[1] = this;
        objectArray2[0] = l11;
        wo.j.b(objectArray2);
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
    @Override
    public boolean b(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        int n = (Integer)objectArray[2];
        double d10 = (Double)objectArray[3];
        long l = (Long)objectArray[4];
        double d11 = (Double)objectArray[5];
        long l10 = l;
        long l11 = l10 ^ 0x3739B19293C8L;
        long l12 = l10 ^ 0L;
        CallSite callSite = StringDecryptor.a("r", (long)3915358005368645153L, (long)l);
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = d11;
        objectArray2[4] = d10;
        objectArray2[3] = n;
        objectArray2[2] = d9;
        objectArray2[1] = d;
        objectArray2[0] = l11;
        boolean bl = this.s.b(objectArray2);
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
        Object[] objectArray3 = new Object[6];
        objectArray3[5] = d11;
        objectArray3[4] = d10;
        objectArray3[3] = n;
        objectArray3[2] = d9;
        objectArray3[1] = d;
        objectArray3[0] = l11;
        boolean bl2 = this.t.b(objectArray3);
        if (bl2) return true;
        Object[] objectArray4 = new Object[6];
        objectArray4[5] = d11;
        objectArray4[4] = d10;
        objectArray4[3] = n;
        objectArray4[2] = d9;
        objectArray4[1] = d;
        objectArray4[0] = l11;
        boolean bl3 = this.u.b(objectArray4);
        if (bl3) return true;
        Object[] objectArray5 = new Object[6];
        objectArray5[5] = d11;
        objectArray5[4] = l12;
        objectArray5[3] = d10;
        objectArray5[2] = n;
        objectArray5[1] = d9;
        objectArray5[0] = d;
        return super.b(objectArray5);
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

