/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dc_;
import dev.boze.client.dd_;
import dev.boze.client.de_;
import dev.boze.client.dv_;
import dev.boze.client.h7;
import dev.boze.client.hS;
import dev.boze.client.i_;
import dev.boze.client.nL;
import dev.boze.client.od_;
import dev.boze.client.p8;
import dev.boze.client.q6;
import dev.boze.client.qc_;
import dev.boze.client.qj_;
import dev.boze.client.ql_;
import dev.boze.client.qt_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.s2;
import dev.boze.client.t2;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class h5
extends hS
implements MinecraftAccess {
    public final ModuleCategory i;
    private final double j;
    private final double k;
    private final ArrayList m;
    private boolean n;
    private h7 o;
    private double p;
    private long q;
    private double r;
    private double s;
    private final double t;
    private final double u;
    private static final long v = 96826155941605L;
    private static final Map y = new HashMap(13);

    public h5(ModuleCategory moduleCategory, hS hS2, double d, double d9, double d10, double d11, double d12, long l, double d13) {
        long l10 = (l = v ^ l) ^ 0x16EE76E63B92L;
        CallSite callSite = StringDecryptor.a("r", (long)-3322630367966902669L, (long)l);
        Object[] objectArray = new Object[1];
        objectArray[0] = (double)nL.c(new Object[0]);
        super(moduleCategory.name(), hS2, moduleCategory.locked ? d : d10, moduleCategory.locked ? d9 : d11, d12, h5.a(objectArray));
        this.m = new ArrayList();
        this.n = false;
        this.o = null;
        this.i = moduleCategory;
        this.t = d;
        this.u = d9;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-3179204741711575805L, (long)l);
        this.j = h5.a(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = (double)(StringDecryptor.a("r", (Object)new Object[0], (long)-3179204741711575805L, (long)l) + 2);
        this.k = h5.a(objectArray3);
        this.r = d13;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-3179204741711575805L, (long)l);
        double d14 = h5.a(objectArray4);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-3433666481250270523L, (long)l);
        d14 += h5.a(objectArray5);
        for (Module module : ((od_)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)-3307484211549845633L, (long)l))).a) {
            if (module.g == moduleCategory) {
                h7 h72 = new h7(module, (hS)this, d10 + (double)StringDecryptor.a("r", (Object)new Object[0], (long)-3206744090372132967L, (long)l) * a, d14, d12 - (double)StringDecryptor.a("r", (Object)new Object[0], (long)-3206744090372132967L, (long)l) * a * 2.0, l10);
                this.m.add(h72);
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-3433666481250270523L, (long)l);
                d14 += h72.g + h5.a(objectArray6);
            }
            if (callSite != null) continue;
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        boolean bl;
        long l;
        long l10;
        long l11;
        long l12;
        block282: {
            double d;
            double d9;
            double d10;
            block283: {
                block261: {
                    block259: {
                        long l13;
                        block279: {
                            double d11;
                            long l14;
                            long l15;
                            long l16;
                            block280: {
                                long l17;
                                block281: {
                                    long l18;
                                    block260: {
                                        block278: {
                                            double d12;
                                            long l19;
                                            long l20;
                                            long l21;
                                            block258: {
                                                long l22;
                                                long l23;
                                                int n;
                                                int n10;
                                                block257: {
                                                    CallSite callSite;
                                                    double d13;
                                                    long l24;
                                                    block256: {
                                                        long l25;
                                                        long l26;
                                                        block255: {
                                                            double d14;
                                                            long l27;
                                                            block253: {
                                                                block270: {
                                                                    int n11;
                                                                    double d15;
                                                                    double d16;
                                                                    double d17;
                                                                    double d18;
                                                                    qj_ qj_2;
                                                                    block277: {
                                                                        block276: {
                                                                            block254: {
                                                                                block273: {
                                                                                    int n12;
                                                                                    double d19;
                                                                                    double d20;
                                                                                    double d21;
                                                                                    double d22;
                                                                                    block275: {
                                                                                        block274: {
                                                                                            block252: {
                                                                                                block250: {
                                                                                                    int n13;
                                                                                                    double d23;
                                                                                                    double d24;
                                                                                                    double d25;
                                                                                                    double d26;
                                                                                                    block272: {
                                                                                                        block271: {
                                                                                                            block251: {
                                                                                                                block249: {
                                                                                                                    long l28;
                                                                                                                    block267: {
                                                                                                                        hS hS2;
                                                                                                                        double d27;
                                                                                                                        long l29;
                                                                                                                        long l30;
                                                                                                                        float f;
                                                                                                                        GuiGraphicsExtractor guiGraphicsExtractor;
                                                                                                                        block265: {
                                                                                                                            Iterator iterator;
                                                                                                                            block266: {
                                                                                                                                block247: {
                                                                                                                                    block244: {
                                                                                                                                        double d28;
                                                                                                                                        double d29;
                                                                                                                                        block264: {
                                                                                                                                            block245: {
                                                                                                                                                block263: {
                                                                                                                                                    block243: {
                                                                                                                                                        block242: {
                                                                                                                                                            double d30;
                                                                                                                                                            block262: {
                                                                                                                                                                block241: {
                                                                                                                                                                    block240: {
                                                                                                                                                                        l13 = (Long)objectArray[0];
                                                                                                                                                                        guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                                                                                                                                                                        n10 = (Integer)objectArray[2];
                                                                                                                                                                        n = (Integer)objectArray[3];
                                                                                                                                                                        f = ((Float)objectArray[4]).floatValue();
                                                                                                                                                                        long l31 = l13;
                                                                                                                                                                        l26 = l31 ^ 0x78A65755D918L;
                                                                                                                                                                        l27 = l31 ^ 0x89CE1D354C3L;
                                                                                                                                                                        l30 = l31 ^ 0x2645D32A1586L;
                                                                                                                                                                        l29 = l31 ^ 0L;
                                                                                                                                                                        l12 = l31 ^ 0x191EF23AC0DCL;
                                                                                                                                                                        l28 = l31 ^ 0x1115EA8D80F4L;
                                                                                                                                                                        l23 = l31 ^ 0x628A06C3C0B3L;
                                                                                                                                                                        l11 = l31 ^ 0x369141A5F9E5L;
                                                                                                                                                                        l17 = l31 ^ 0x95C9E6480A0L;
                                                                                                                                                                        l10 = l31 ^ 0x60D8FB84C0FAL;
                                                                                                                                                                        l18 = l31 ^ 0x673732B58DD8L;
                                                                                                                                                                        l16 = l31 ^ 0x7AA03220802L;
                                                                                                                                                                        l22 = l31 ^ 0x6BF0D72E5C25L;
                                                                                                                                                                        l15 = l31 ^ 0x4CCA88C2AC12L;
                                                                                                                                                                        l24 = l31 ^ 0x2E058EC17720L;
                                                                                                                                                                        l21 = l31 ^ 0x65940391D5FFL;
                                                                                                                                                                        l = l31 ^ 0x28D5457A569FL;
                                                                                                                                                                        l20 = l31 ^ 0x1402E6DD3A36L;
                                                                                                                                                                        l25 = l31 ^ 0x67DB84E8A30EL;
                                                                                                                                                                        l14 = l31 ^ 0x5B56D9B529E2L;
                                                                                                                                                                        l19 = l31 ^ 0xFAE3E5EFDD0L;
                                                                                                                                                                        CallSite callSite2 = StringDecryptor.a("r", (long)1645763996055601478L, (long)l13);
                                                                                                                                                                        if (!this.i.extended) {
                                                                                                                                                                        }
                                                                                                                                                                        break block240;
                                                                                                                                                                        try {
                                                                                                                                                                            if (System.currentTimeMillis() - this.q >= (long)nL.x.aZ.a(new Object[0]).intValue()) break block241;
                                                                                                                                                                        }
                                                                                                                                                                        catch (MatchException matchException) {
                                                                                                                                                                            throw matchException;
                                                                                                                                                                        }
                                                                                                                                                                        catch (MatchException matchException) {
                                                                                                                                                                            throw matchException;
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    d30 = this.k;
                                                                                                                                                                    break block262;
                                                                                                                                                                }
                                                                                                                                                                d30 = this.j;
                                                                                                                                                            }
                                                                                                                                                            d11 = d30;
                                                                                                                                                            if (!this.i.locked) break block242;
                                                                                                                                                            this.d = this.t;
                                                                                                                                                            this.e = this.u;
                                                                                                                                                            break block242;
                                                                                                                                                            if (true) { // pseudo catch (MatchException matchException)
                                                                                                                                                                throw matchException;
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        if (this.d + this.f > (double)h5.l.getWindow().getGuiScaledWidth()) {
                                                                                                                                                            this.d = (double)h5.l.getWindow().getGuiScaledWidth() - this.f;
                                                                                                                                                        } else if (this.d < 0.0) {
                                                                                                                                                            this.d = 0.0;
                                                                                                                                                        }
                                                                                                                                                        if (this.e + d11 > (double)h5.l.getWindow().getGuiScaledHeight()) {
                                                                                                                                                            this.e = (double)h5.l.getWindow().getGuiScaledHeight() - d11;
                                                                                                                                                        } else {
                                                                                                                                                            h5 h52;
                                                                                                                                                            try {
                                                                                                                                                                h52 = this;
                                                                                                                                                            }
                                                                                                                                                            catch (MatchException matchException) {
                                                                                                                                                                throw matchException;
                                                                                                                                                            }
                                                                                                                                                            catch (MatchException matchException) {
                                                                                                                                                                throw matchException;
                                                                                                                                                            }
                                                                                                                                                            if (h52.e < 0.0) {
                                                                                                                                                                this.e = 0.0;
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        this.i.x = this.d;
                                                                                                                                                        this.i.y = this.e;
                                                                                                                                                        this.i.scrollOffset = this.r;
                                                                                                                                                        this.p = 0.0;
                                                                                                                                                        if (nL.x.aV.a() != de_.Absolute) break block243;
                                                                                                                                                        Object[] objectArray2 = new Object[1];
                                                                                                                                                        objectArray2[0] = (double)nL.x.aW.a(new Object[0]).intValue();
                                                                                                                                                        this.p = h5.a(objectArray2);
                                                                                                                                                        break block263;
                                                                                                                                                        if (true) { // pseudo catch (MatchException matchException)
                                                                                                                                                            throw matchException;
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    if (nL.x.aV.a() == de_.Relative) {
                                                                                                                                                        this.p = (double)h5.l.getWindow().getGuiScaledHeight() * nL.x.aX.a(new Object[0]);
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                if (System.currentTimeMillis() - this.q < (long)nL.x.aZ.a(new Object[0]).intValue()) {
                                                                                                                                                }
                                                                                                                                                break block244;
                                                                                                                                                h5 h53 = this;
                                                                                                                                                h5 h54 = h53;
                                                                                                                                                d29 = h53.p;
                                                                                                                                                if (!this.i.extended) break block245;
                                                                                                                                                d28 = 0.0;
                                                                                                                                                break block264;
                                                                                                                                                if (true) { // pseudo catch (MatchException matchException)
                                                                                                                                                    throw matchException;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            d28 = 1.0;
                                                                                                                                        }
                                                                                                                                        Object[] objectArray3 = new Object[3];
                                                                                                                                        objectArray3[2] = (double)(System.currentTimeMillis() - this.q) / (double)nL.x.aZ.a(new Object[0]).intValue();
                                                                                                                                        objectArray3[1] = this.i.extended ? 1.0 : 0.0;
                                                                                                                                        objectArray3[0] = d28;
                                                                                                                                        h54.p = d29 * t2.a(objectArray3);
                                                                                                                                    }
                                                                                                                                    Object[] objectArray4 = new Object[4];
                                                                                                                                    objectArray4[3] = this.p;
                                                                                                                                    objectArray4[2] = this.f;
                                                                                                                                    objectArray4[1] = this.e + d11;
                                                                                                                                    objectArray4[0] = this.d;
                                                                                                                                    ql_.a(objectArray4);
                                                                                                                                    qj_.c(new Object[0]);
                                                                                                                                    Object[] objectArray5 = new Object[1];
                                                                                                                                    objectArray5[0] = l;
                                                                                                                                    Object[] objectArray6 = new Object[2];
                                                                                                                                    objectArray6[1] = l28;
                                                                                                                                    objectArray6[0] = a * 0.5;
                                                                                                                                    q6.a(objectArray5).k(objectArray6);
                                                                                                                                    Object[] objectArray7 = new Object[2];
                                                                                                                                    objectArray7[1] = l23;
                                                                                                                                    objectArray7[0] = a * 0.4;
                                                                                                                                    qc_.b(objectArray7);
                                                                                                                                    this.s = 0.0;
                                                                                                                                    this.o = null;
                                                                                                                                    if (!this.i.extended) {
                                                                                                                                        try {
                                                                                                                                            if (System.currentTimeMillis() - this.q >= (long)nL.x.aZ.a(new Object[0]).intValue()) break block247;
                                                                                                                                        }
                                                                                                                                        catch (MatchException matchException) {
                                                                                                                                            throw matchException;
                                                                                                                                        }
                                                                                                                                        catch (MatchException matchException) {
                                                                                                                                            throw matchException;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    d27 = d11;
                                                                                                                                    d14 = d11 + this.p;
                                                                                                                                    d13 = d11 - this.r;
                                                                                                                                    if (!nL.x.aT.a().booleanValue()) break block265;
                                                                                                                                    iterator = this.m.iterator();
                                                                                                                                    break block266;
                                                                                                                                }
                                                                                                                                this.g = d11;
                                                                                                                                break block267;
                                                                                                                            }
                                                                                                                            while (iterator.hasNext()) {
                                                                                                                                hS2 = (hS)iterator.next();
                                                                                                                                Object[] objectArray8 = new Object[2];
                                                                                                                                objectArray8[1] = hS2;
                                                                                                                                objectArray8[0] = l30;
                                                                                                                                if (wo.j.a(objectArray8) || !(hS2 instanceof h7)) continue;
                                                                                                                                h7 h72 = (h7)hS2;
                                                                                                                                if (!h72.i.o) continue;
                                                                                                                                this.o = h72;
                                                                                                                                break;
                                                                                                                            }
                                                                                                                        }
                                                                                                                        if (StringDecryptor.a("r", (Object)new Object[0], (long)1687832182250554864L, (long)l13) > 0) {
                                                                                                                            Object[] objectArray9 = new Object[1];
                                                                                                                            objectArray9[0] = (double)(StringDecryptor.a("r", (Object)new Object[0], (long)1687832182250554864L, (long)l13) * 2);
                                                                                                                            double d31 = h5.a(objectArray9);
                                                                                                                            Object[] objectArray10 = new Object[6];
                                                                                                                            objectArray10[5] = StringDecryptor.a("r", (Object)new Object[0], (long)1454866648319780234L, (long)l13);
                                                                                                                            objectArray10[4] = d31;
                                                                                                                            objectArray10[3] = this.f - (double)(StringDecryptor.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)l13) * 2) * a;
                                                                                                                            objectArray10[2] = this.e + d13;
                                                                                                                            objectArray10[1] = l16;
                                                                                                                            objectArray10[0] = this.d + (double)StringDecryptor.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)l13) * a;
                                                                                                                            qj_.g(objectArray10);
                                                                                                                            d13 += d31;
                                                                                                                            this.s += d31;
                                                                                                                        }
                                                                                                                        for (int i = 0; i < this.m.size(); ++i) {
                                                                                                                            block269: {
                                                                                                                                float f5;
                                                                                                                                block248: {
                                                                                                                                    block268: {
                                                                                                                                        hS2 = (hS)this.m.get(i);
                                                                                                                                        h7 h73 = this.o;
                                                                                                                                        if (h73 != null && hS2 != this.o) {
                                                                                                                                            continue;
                                                                                                                                        }
                                                                                                                                        break block268;
                                                                                                                                        if (true) { // pseudo catch (MatchException matchException)
                                                                                                                                            throw matchException;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    Object[] objectArray11 = new Object[2];
                                                                                                                                    objectArray11[1] = hS2;
                                                                                                                                    objectArray11[0] = l30;
                                                                                                                                    if (wo.j.a(objectArray11)) continue;
                                                                                                                                    hS2.d = this.d + (double)StringDecryptor.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)l13) * a;
                                                                                                                                    hS2.e = this.e + d13;
                                                                                                                                    if (!(d13 + hS2.g >= d27) && !(d13 <= d14)) break block269;
                                                                                                                                    f5 = p8.b;
                                                                                                                                    if (wo.i) {
                                                                                                                                        Object[] objectArray12 = new Object[7];
                                                                                                                                        objectArray12[6] = hS2.g;
                                                                                                                                        objectArray12[5] = hS2.f;
                                                                                                                                        objectArray12[4] = l22;
                                                                                                                                        objectArray12[3] = hS2.e;
                                                                                                                                        objectArray12[2] = hS2.d;
                                                                                                                                        objectArray12[1] = (double)n;
                                                                                                                                        objectArray12[0] = (double)n10;
                                                                                                                                        if (h5.f(objectArray12)) break block248;
                                                                                                                                        p8.b *= 1.0f - nL.x.aJ.a(new Object[0]).floatValue();
                                                                                                                                        break block248;
                                                                                                                                        if (true) { // pseudo catch (MatchException matchException)
                                                                                                                                            throw matchException;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                Object[] objectArray13 = new Object[5];
                                                                                                                                objectArray13[4] = Float.valueOf(f);
                                                                                                                                objectArray13[3] = n;
                                                                                                                                objectArray13[2] = n10;
                                                                                                                                objectArray13[1] = guiGraphicsExtractor;
                                                                                                                                objectArray13[0] = l29;
                                                                                                                                hS2.a(objectArray13);
                                                                                                                                p8.b = f5;
                                                                                                                            }
                                                                                                                            d13 += hS2.g;
                                                                                                                            this.s += hS2.g;
                                                                                                                            if (StringDecryptor.a("r", (Object)new Object[0], (long)1687832182250554864L, (long)l13) <= 0) continue;
                                                                                                                            Object[] objectArray14 = new Object[1];
                                                                                                                            objectArray14[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1687832182250554864L, (long)l13);
                                                                                                                            double d32 = h5.a(objectArray14);
                                                                                                                            Object[] objectArray15 = new Object[6];
                                                                                                                            objectArray15[5] = StringDecryptor.a("r", (Object)new Object[0], (long)1454866648319780234L, (long)l13);
                                                                                                                            objectArray15[4] = d32;
                                                                                                                            objectArray15[3] = this.f - (double)(StringDecryptor.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)l13) * 2) * a;
                                                                                                                            objectArray15[2] = this.e + d13;
                                                                                                                            objectArray15[1] = l16;
                                                                                                                            objectArray15[0] = this.d + (double)StringDecryptor.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)l13) * a;
                                                                                                                            qj_.g(objectArray15);
                                                                                                                            d13 += d32;
                                                                                                                            this.s += d32;
                                                                                                                        }
                                                                                                                        if (StringDecryptor.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)l13) > 0) {
                                                                                                                            Object[] objectArray16 = new Object[6];
                                                                                                                            objectArray16[5] = StringDecryptor.a("r", (Object)new Object[0], (long)1454866648319780234L, (long)l13);
                                                                                                                            objectArray16[4] = this.s;
                                                                                                                            objectArray16[3] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)l13) * a;
                                                                                                                            objectArray16[2] = this.e + d11;
                                                                                                                            objectArray16[1] = l16;
                                                                                                                            objectArray16[0] = this.d;
                                                                                                                            qj_.g(objectArray16);
                                                                                                                            Object[] objectArray17 = new Object[6];
                                                                                                                            objectArray17[5] = StringDecryptor.a("r", (Object)new Object[0], (long)1454866648319780234L, (long)l13);
                                                                                                                            objectArray17[4] = this.s;
                                                                                                                            objectArray17[3] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)l13) * a;
                                                                                                                            objectArray17[2] = this.e + d11;
                                                                                                                            objectArray17[1] = l16;
                                                                                                                            objectArray17[0] = this.d + this.f - (double)StringDecryptor.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)l13) * a;
                                                                                                                            qj_.g(objectArray17);
                                                                                                                        }
                                                                                                                        this.g = d13;
                                                                                                                    }
                                                                                                                    Object[] objectArray18 = new Object[1];
                                                                                                                    objectArray18[0] = l10;
                                                                                                                    qj_.d(objectArray18);
                                                                                                                    Object[] objectArray19 = new Object[1];
                                                                                                                    objectArray19[0] = l;
                                                                                                                    Object[] objectArray20 = new Object[1];
                                                                                                                    objectArray20[0] = l12;
                                                                                                                    q6.a(objectArray19).n(objectArray20);
                                                                                                                    Object[] objectArray21 = new Object[1];
                                                                                                                    objectArray21[0] = l11;
                                                                                                                    qc_.d(objectArray21);
                                                                                                                    ql_.b(new Object[0]);
                                                                                                                    qj_.c(new Object[0]);
                                                                                                                    Object[] objectArray22 = new Object[1];
                                                                                                                    objectArray22[0] = l;
                                                                                                                    Object[] objectArray23 = new Object[2];
                                                                                                                    objectArray23[1] = l28;
                                                                                                                    objectArray23[0] = a * 0.5;
                                                                                                                    q6.a(objectArray22).k(objectArray23);
                                                                                                                    if (StringDecryptor.a("r", (Object)new Object[0], (long)1497725738235551792L, (long)l13) == false) break block249;
                                                                                                                    Object[] objectArray24 = new Object[1];
                                                                                                                    objectArray24[0] = l15;
                                                                                                                    Object[] objectArray25 = new Object[7];
                                                                                                                    objectArray25[6] = l14;
                                                                                                                    objectArray25[5] = Float.valueOf(1.0f);
                                                                                                                    objectArray25[4] = qx_.a.b.a(objectArray24);
                                                                                                                    objectArray25[3] = Math.min(this.s, this.p);
                                                                                                                    objectArray25[2] = this.f;
                                                                                                                    objectArray25[1] = this.e + d11;
                                                                                                                    objectArray25[0] = this.d;
                                                                                                                    wo.j.b.r(objectArray25);
                                                                                                                    break block249;
                                                                                                                    if (true) { // pseudo catch (MatchException matchException)
                                                                                                                        throw matchException;
                                                                                                                    }
                                                                                                                }
                                                                                                                if (s2.a) {
                                                                                                                    Object[] objectArray26 = new Object[1];
                                                                                                                    objectArray26[0] = l15;
                                                                                                                    qt_ qt_2 = ((qv_)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)l13))).b.a(objectArray26);
                                                                                                                    boolean bl2 = p8.a;
                                                                                                                    int n14 = qt_2.f;
                                                                                                                    int n15 = qt_2.e;
                                                                                                                    int n16 = qt_2.d;
                                                                                                                    System.out.println("[CategoryElement.Header] Gui.accentColor: r=" + n16 + " g=" + n15 + " b=" + n14 + " | SPECIAL_ENCODE=" + bl2);
                                                                                                                }
                                                                                                                if (StringDecryptor.a("r", (Object)new Object[0], (long)1662621187200841189L, (long)l13) == false) break block270;
                                                                                                                if (StringDecryptor.a("r", (Object)new Object[0], (long)1650853829204482408L, (long)l13) != false) {
                                                                                                                }
                                                                                                                break block250;
                                                                                                                d26 = this.d;
                                                                                                                d25 = this.e;
                                                                                                                d24 = this.f;
                                                                                                                d23 = d11;
                                                                                                                boolean bl3 = this.i.extended;
                                                                                                                if (!bl3) {
                                                                                                                }
                                                                                                                break block251;
                                                                                                                long l32 = System.currentTimeMillis() - this.q - (long)nL.x.aZ.a(new Object[0]).intValue();
                                                                                                                long l33 = l32 == 0L ? 0 : (l32 < 0L ? -1 : 1);
                                                                                                                if (l33 >= 0) break block271;
                                                                                                                break block251;
                                                                                                                if (true) { // pseudo catch (MatchException matchException)
                                                                                                                    throw matchException;
                                                                                                                }
                                                                                                            }
                                                                                                            n13 = 3;
                                                                                                            break block272;
                                                                                                        }
                                                                                                        n13 = 15;
                                                                                                    }
                                                                                                    Object[] objectArray27 = new Object[8];
                                                                                                    objectArray27[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1635307021450677897L, (long)l13);
                                                                                                    objectArray27[6] = l18;
                                                                                                    objectArray27[5] = a * 6.0;
                                                                                                    objectArray27[4] = n13;
                                                                                                    objectArray27[3] = d23;
                                                                                                    objectArray27[2] = d24;
                                                                                                    objectArray27[1] = d25;
                                                                                                    objectArray27[0] = d26;
                                                                                                    qj_.n(objectArray27);
                                                                                                    break block273;
                                                                                                }
                                                                                                d22 = this.d;
                                                                                                d21 = this.e;
                                                                                                d20 = this.f;
                                                                                                d19 = d11;
                                                                                                boolean bl4 = this.i.extended;
                                                                                                if (!bl4) {
                                                                                                }
                                                                                                break block252;
                                                                                                long l34 = System.currentTimeMillis() - this.q - (long)nL.x.aZ.a(new Object[0]).intValue();
                                                                                                long l35 = l34 == 0L ? 0 : (l34 < 0L ? -1 : 1);
                                                                                                if (l35 >= 0) break block274;
                                                                                                break block252;
                                                                                                if (true) { // pseudo catch (MatchException matchException)
                                                                                                    throw matchException;
                                                                                                }
                                                                                            }
                                                                                            n12 = 3;
                                                                                            break block275;
                                                                                        }
                                                                                        n12 = 15;
                                                                                    }
                                                                                    Object[] objectArray28 = new Object[8];
                                                                                    objectArray28[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)l13);
                                                                                    objectArray28[6] = l18;
                                                                                    objectArray28[5] = a * 6.0;
                                                                                    objectArray28[4] = n12;
                                                                                    objectArray28[3] = d19;
                                                                                    objectArray28[2] = d20;
                                                                                    objectArray28[1] = d21;
                                                                                    objectArray28[0] = d22;
                                                                                    qj_.n(objectArray28);
                                                                                }
                                                                                if (StringDecryptor.a("r", (Object)new Object[0], (long)1497725738235551792L, (long)l13) != false) {
                                                                                }
                                                                                break block253;
                                                                                qj_2 = wo.j.b;
                                                                                d18 = this.d;
                                                                                d17 = this.e;
                                                                                d16 = this.f;
                                                                                d15 = d11;
                                                                                boolean bl5 = this.i.extended;
                                                                                if (!bl5) {
                                                                                }
                                                                                break block254;
                                                                                long l36 = System.currentTimeMillis() - this.q - (long)nL.x.aZ.a(new Object[0]).intValue();
                                                                                long l37 = l36 == 0L ? 0 : (l36 < 0L ? -1 : 1);
                                                                                if (l37 >= 0) break block276;
                                                                                break block254;
                                                                                if (true) { // pseudo catch (MatchException matchException)
                                                                                    throw matchException;
                                                                                }
                                                                            }
                                                                            n11 = 3;
                                                                            break block277;
                                                                        }
                                                                        n11 = 15;
                                                                    }
                                                                    Object[] objectArray29 = new Object[1];
                                                                    objectArray29[0] = l15;
                                                                    float f = 1.0f;
                                                                    qt_ qt_3 = qx_.a.b.a(objectArray29);
                                                                    double d33 = a * 6.0;
                                                                    int n17 = n11;
                                                                    double d34 = d15;
                                                                    double d35 = d16;
                                                                    Object[] objectArray30 = new Object[9];
                                                                    objectArray30[8] = Float.valueOf(f);
                                                                    objectArray30[7] = qt_3;
                                                                    objectArray30[6] = d33;
                                                                    objectArray30[5] = n17;
                                                                    objectArray30[4] = d34;
                                                                    objectArray30[3] = d35;
                                                                    objectArray30[2] = l17;
                                                                    objectArray30[1] = d17;
                                                                    objectArray30[0] = d18;
                                                                    qj_2.o(objectArray30);
                                                                    break block253;
                                                                }
                                                                if (StringDecryptor.a("r", (Object)new Object[0], (long)1650853829204482408L, (long)l13) != false) {
                                                                    Object[] objectArray31 = new Object[6];
                                                                    objectArray31[5] = StringDecryptor.a("r", (Object)new Object[0], (long)1635307021450677897L, (long)l13);
                                                                    objectArray31[4] = d11;
                                                                    objectArray31[3] = this.f;
                                                                    objectArray31[2] = this.e;
                                                                    objectArray31[1] = l16;
                                                                    objectArray31[0] = this.d;
                                                                    qj_.g(objectArray31);
                                                                } else {
                                                                    Object[] objectArray32 = new Object[6];
                                                                    objectArray32[5] = StringDecryptor.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)l13);
                                                                    objectArray32[4] = d11;
                                                                    objectArray32[3] = this.f;
                                                                    objectArray32[2] = this.e;
                                                                    objectArray32[1] = l16;
                                                                    objectArray32[0] = this.d;
                                                                    qj_.g(objectArray32);
                                                                }
                                                                if (StringDecryptor.a("r", (Object)new Object[0], (long)1497725738235551792L, (long)l13) == false) break block253;
                                                                Object[] objectArray33 = new Object[1];
                                                                objectArray33[0] = l15;
                                                                Object[] objectArray34 = new Object[7];
                                                                objectArray34[6] = l14;
                                                                objectArray34[5] = Float.valueOf(1.0f);
                                                                objectArray34[4] = qx_.a.b.a(objectArray33);
                                                                objectArray34[3] = d11;
                                                                objectArray34[2] = this.f;
                                                                objectArray34[1] = this.e;
                                                                objectArray34[0] = this.d;
                                                                wo.j.b.r(objectArray34);
                                                                break block253;
                                                                if (true) { // pseudo catch (MatchException matchException)
                                                                    throw matchException;
                                                                }
                                                            }
                                                            bl = false;
                                                            Object[] objectArray35 = new Object[3];
                                                            objectArray35[2] = this.b;
                                                            objectArray35[1] = StringDecryptor.a("r", (Object)new Object[0], (long)1545586740756483692L, (long)l13);
                                                            objectArray35[0] = l27;
                                                            callSite = StringDecryptor.a("r", (Object)objectArray35, (long)1547069444871277489L, (long)l13);
                                                            d14 = 0.0;
                                                            if (StringDecryptor.a("r", (Object)new Object[0], (long)1456667122276205985L, (long)l13) != dd_.Text && this.i.icon != null) {
                                                                Object[] objectArray36 = new Object[2];
                                                                objectArray36[1] = l23;
                                                                objectArray36[0] = a * 0.4;
                                                                qc_.b(objectArray36);
                                                                bl = true;
                                                                Object[] objectArray37 = new Object[1];
                                                                objectArray37[0] = l19;
                                                                d14 += a * 6.0 + this.i.icon.a(objectArray37);
                                                            }
                                                            if (!bl || StringDecryptor.a("r", (Object)new Object[0], (long)1456667122276205985L, (long)l13) != dd_.Icon) {
                                                                Object[] objectArray38 = new Object[1];
                                                                objectArray38[0] = l;
                                                                Object[] objectArray39 = new Object[2];
                                                                objectArray39[1] = callSite;
                                                                objectArray39[0] = l24;
                                                                d14 += q6.a(objectArray38).f(objectArray39);
                                                            }
                                                            switch (i_.a[((Enum)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)1707982520808326151L, (long)l13))).ordinal()]) {
                                                                default: {
                                                                    throw new MatchException(null, null);
                                                                }
                                                                case 1: {
                                                                    double d36 = this.d + a * 6.0;
                                                                    break;
                                                                }
                                                                case 2: {
                                                                    double d36 = this.d + this.f / 2.0 - d14 / 2.0;
                                                                    break;
                                                                }
                                                                case 3: {
                                                                    double d36 = d13 = this.d + this.f - a * 6.0 - d14;
                                                                }
                                                            }
                                                            if (StringDecryptor.a("r", (Object)new Object[0], (long)1707982520808326151L, (long)l13) == dc_.Right) {
                                                                if (StringDecryptor.a("r", (Object)new Object[0], (long)1456667122276205985L, (long)l13) == dd_.Icon) {
                                                                }
                                                                break block255;
                                                            }
                                                            boolean bl6 = bl;
                                                            if (bl6) {
                                                                Object[] objectArray40 = new Object[1];
                                                                objectArray40[0] = l20;
                                                                Object[] objectArray41 = new Object[4];
                                                                objectArray41[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1498378853227240816L, (long)l13);
                                                                objectArray41[2] = l21;
                                                                objectArray41[1] = this.e + d11 / 2.0 - this.i.icon.b(objectArray40) / 2.0;
                                                                objectArray41[0] = d13;
                                                                this.i.icon.a(objectArray41);
                                                                Object[] objectArray42 = new Object[1];
                                                                objectArray42[0] = l19;
                                                                d13 += this.i.icon.a(objectArray42) + a * 6.0;
                                                            }
                                                            break block255;
                                                            if (true) { // pseudo catch (MatchException matchException)
                                                                throw matchException;
                                                            }
                                                        }
                                                        if (bl) {
                                                            if (StringDecryptor.a("r", (Object)new Object[0], (long)1456667122276205985L, (long)l13) == dd_.Icon) break block256;
                                                        }
                                                        Object[] objectArray43 = new Object[1];
                                                        objectArray43[0] = l;
                                                        Object[] objectArray44 = new Object[1];
                                                        objectArray44[0] = l;
                                                        Object[] objectArray45 = new Object[1];
                                                        objectArray45[0] = l26;
                                                        Object[] objectArray46 = new Object[5];
                                                        objectArray46[4] = l25;
                                                        objectArray46[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1498378853227240816L, (long)l13);
                                                        objectArray46[2] = this.e + d11 / 2.0 - q6.a(objectArray44).h(objectArray45) / 2.0;
                                                        objectArray46[1] = d13;
                                                        objectArray46[0] = callSite;
                                                        q6.a(objectArray43).j(objectArray46);
                                                        break block256;
                                                        if (true) { // pseudo catch (MatchException matchException)
                                                            throw matchException;
                                                        }
                                                    }
                                                    if (StringDecryptor.a("r", (Object)new Object[0], (long)1707982520808326151L, (long)l13) != dc_.Right) break block257;
                                                    if (StringDecryptor.a("r", (Object)new Object[0], (long)1456667122276205985L, (long)l13) == dd_.Both) {
                                                    }
                                                    break block257;
                                                    boolean bl7 = bl;
                                                    if (bl7) {
                                                        Object[] objectArray47 = new Object[1];
                                                        objectArray47[0] = l;
                                                        Object[] objectArray48 = new Object[2];
                                                        objectArray48[1] = callSite;
                                                        objectArray48[0] = l24;
                                                        d13 += q6.a(objectArray47).f(objectArray48) + a * 6.0;
                                                        Object[] objectArray49 = new Object[1];
                                                        objectArray49[0] = l20;
                                                        Object[] objectArray50 = new Object[4];
                                                        objectArray50[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1498378853227240816L, (long)l13);
                                                        objectArray50[2] = l21;
                                                        objectArray50[1] = this.e + d11 / 2.0 - this.i.icon.b(objectArray49) / 2.0;
                                                        objectArray50[0] = d13;
                                                        this.i.icon.a(objectArray50);
                                                    }
                                                    break block257;
                                                    if (true) { // pseudo catch (MatchException matchException)
                                                        throw matchException;
                                                    }
                                                }
                                                Object[] objectArray51 = new Object[7];
                                                objectArray51[6] = d11;
                                                objectArray51[5] = this.f;
                                                objectArray51[4] = l22;
                                                objectArray51[3] = this.e;
                                                objectArray51[2] = this.d;
                                                objectArray51[1] = (double)n;
                                                objectArray51[0] = (double)n10;
                                                if (!h5.f(objectArray51)) break block278;
                                                if (bl) break block258;
                                                Object[] objectArray52 = new Object[2];
                                                objectArray52[1] = l23;
                                                objectArray52[0] = a * 0.4;
                                                qc_.b(objectArray52);
                                                break block258;
                                                if (true) { // pseudo catch (MatchException matchException)
                                                    throw matchException;
                                                }
                                            }
                                            if (StringDecryptor.a("r", (Object)new Object[0], (long)1707982520808326151L, (long)l13) == dc_.Right) {
                                                d12 = this.d + a * 6.0;
                                            } else {
                                                Object[] objectArray53 = new Object[1];
                                                objectArray53[0] = l19;
                                                d12 = this.d + this.f - a * 6.0 - dv_.LOCK.a(objectArray53);
                                            }
                                            double d37 = d12;
                                            Object[] objectArray54 = new Object[1];
                                            objectArray54[0] = l20;
                                            double d38 = this.e + d11 / 2.0 - dv_.LOCK.b(objectArray54) / 2.0;
                                            Object[] objectArray55 = new Object[4];
                                            objectArray55[3] = this.i.locked ? StringDecryptor.a("r", (Object)new Object[0], (long)1498378853227240816L, (long)l13) : StringDecryptor.a("r", (Object)new Object[0], (long)1532256883927107019L, (long)l13);
                                            objectArray55[2] = l21;
                                            objectArray55[1] = d38;
                                            objectArray55[0] = d37;
                                            dv_.LOCK.a(objectArray55);
                                            bl = true;
                                        }
                                        if (!this.i.extended) {
                                            long l38 = System.currentTimeMillis() - this.q - (long)nL.x.aZ.a(new Object[0]).intValue();
                                            long l39 = l38 == 0L ? 0 : (l38 < 0L ? -1 : 1);
                                            try {
                                                if (l39 >= 0) break block259;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                        }
                                        if (!((double)StringDecryptor.a("r", (Object)new Object[0], (long)1679008070273453662L, (long)l13) > 0.0)) break block279;
                                        if (StringDecryptor.a("r", (Object)new Object[0], (long)1662621187200841189L, (long)l13) == false) break block280;
                                        if (StringDecryptor.a("r", (Object)new Object[0], (long)1452784178374492699L, (long)l13) == false) break block260;
                                        Object[] objectArray56 = new Object[1];
                                        objectArray56[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1679008070273453662L, (long)l13);
                                        Object[] objectArray57 = new Object[8];
                                        objectArray57[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1533420126317610937L, (long)l13);
                                        objectArray57[6] = l18;
                                        objectArray57[5] = a * 6.0;
                                        objectArray57[4] = 12;
                                        objectArray57[3] = h5.a(objectArray56);
                                        objectArray57[2] = this.f;
                                        objectArray57[1] = this.e + d11 + Math.min(this.s, this.p);
                                        objectArray57[0] = this.d;
                                        qj_.n(objectArray57);
                                        break block281;
                                        if (true) { // pseudo catch (MatchException matchException)
                                            throw matchException;
                                        }
                                    }
                                    Object[] objectArray58 = new Object[1];
                                    objectArray58[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1679008070273453662L, (long)l13);
                                    Object[] objectArray59 = new Object[8];
                                    objectArray59[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)l13);
                                    objectArray59[6] = l18;
                                    objectArray59[5] = a * 6.0;
                                    objectArray59[4] = 12;
                                    objectArray59[3] = h5.a(objectArray58);
                                    objectArray59[2] = this.f;
                                    objectArray59[1] = this.e + d11 + Math.min(this.s, this.p);
                                    objectArray59[0] = this.d;
                                    qj_.n(objectArray59);
                                }
                                if (StringDecryptor.a("r", (Object)new Object[0], (long)1497725738235551792L, (long)l13) != false) {
                                    Object[] objectArray60 = new Object[1];
                                    objectArray60[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1679008070273453662L, (long)l13);
                                    Object[] objectArray61 = new Object[1];
                                    objectArray61[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1679008070273453662L, (long)l13);
                                    Object[] objectArray62 = new Object[1];
                                    objectArray62[0] = l15;
                                    Object[] objectArray63 = new Object[9];
                                    objectArray63[8] = Float.valueOf(1.0f);
                                    objectArray63[7] = qx_.a.b.a(objectArray62);
                                    objectArray63[6] = h5.a(objectArray61);
                                    objectArray63[5] = 12;
                                    objectArray63[4] = h5.a(objectArray60);
                                    objectArray63[3] = this.f;
                                    objectArray63[2] = l17;
                                    objectArray63[1] = this.e + d11 + Math.min(this.s, this.p);
                                    objectArray63[0] = this.d;
                                    wo.j.b.o(objectArray63);
                                }
                                break block279;
                            }
                            if (StringDecryptor.a("r", (Object)new Object[0], (long)1452784178374492699L, (long)l13) != false) {
                                Object[] objectArray64 = new Object[1];
                                objectArray64[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1679008070273453662L, (long)l13);
                                Object[] objectArray65 = new Object[6];
                                objectArray65[5] = StringDecryptor.a("r", (Object)new Object[0], (long)1533420126317610937L, (long)l13);
                                objectArray65[4] = h5.a(objectArray64);
                                objectArray65[3] = this.f;
                                objectArray65[2] = this.e + d11 + Math.min(this.s, this.p);
                                objectArray65[1] = l16;
                                objectArray65[0] = this.d;
                                qj_.g(objectArray65);
                            } else {
                                Object[] objectArray66 = new Object[1];
                                objectArray66[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1679008070273453662L, (long)l13);
                                Object[] objectArray67 = new Object[6];
                                objectArray67[5] = StringDecryptor.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)l13);
                                objectArray67[4] = h5.a(objectArray66);
                                objectArray67[3] = this.f;
                                objectArray67[2] = this.e + d11 + Math.min(this.s, this.p);
                                objectArray67[1] = l16;
                                objectArray67[0] = this.d;
                                qj_.g(objectArray67);
                            }
                            if (StringDecryptor.a("r", (Object)new Object[0], (long)1497725738235551792L, (long)l13) != false) {
                                Object[] objectArray68 = new Object[1];
                                objectArray68[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1679008070273453662L, (long)l13);
                                Object[] objectArray69 = new Object[1];
                                objectArray69[0] = l15;
                                Object[] objectArray70 = new Object[7];
                                objectArray70[6] = l14;
                                objectArray70[5] = Float.valueOf(1.0f);
                                objectArray70[4] = qx_.a.b.a(objectArray69);
                                objectArray70[3] = h5.a(objectArray68);
                                objectArray70[2] = this.f;
                                objectArray70[1] = this.e + d11 + Math.min(this.s, this.p);
                                objectArray70[0] = this.d;
                                wo.j.b.r(objectArray70);
                            }
                        }
                        Object[] objectArray71 = new Object[1];
                        objectArray71[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1679008070273453662L, (long)l13);
                        this.g += h5.a(objectArray71);
                    }
                    if (!(this.r > this.s - this.p)) break block282;
                    h5 h55 = this;
                    d10 = this.r;
                    d9 = 0.0;
                    double d39 = this.s - this.p;
                    double d40 = 0.0;
                    try {
                        if (!(d39 > d40)) break block261;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    d = this.s - this.p;
                    break block283;
                }
                d = 0.0;
            }
            h55.r = Mth.clamp(d10, d9, d);
        }
        Object[] objectArray72 = new Object[1];
        objectArray72[0] = l10;
        qj_.d(objectArray72);
        if (bl) {
            Object[] objectArray73 = new Object[1];
            objectArray73[0] = l11;
            qc_.d(objectArray73);
        }
        Object[] objectArray74 = new Object[1];
        objectArray74[0] = l;
        Object[] objectArray75 = new Object[1];
        objectArray75[0] = l12;
        q6.a(objectArray74).n(objectArray75);
    }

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
    @Override
    public void b(Object[] objectArray) {
        h5 h52;
        CallSite callSite;
        long l;
        long l10;
        int n;
        double d;
        double d9;
        block12: {
            block13: {
                d9 = (Double)objectArray[0];
                d = (Double)objectArray[1];
                long l11 = (Long)objectArray[2];
                n = (Integer)objectArray[3];
                long l12 = l11;
                l10 = l12 ^ 0xC5E3959DEEDL;
                l = l12 ^ 0L;
                this.n = false;
                callSite = StringDecryptor.a("r", (long)-2468597421543372243L, (long)l11);
                h52 = this;
                if (callSite == null) break block12;
                if (h52.i.extended) break block13;
                return;
            }
            h52 = this;
        }
        for (hS hS2 : h52.m) {
            block14: {
                if (callSite == null) break block14;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = hS2;
                objectArray2[0] = l10;
                if (wo.j.a(objectArray2)) {
                    continue;
                }
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = n;
                objectArray3[2] = l;
                objectArray3[1] = d;
                objectArray3[0] = d9;
                hS2.b(objectArray3);
            }
            if (callSite != null) continue;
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean c(Object[] objectArray) {
        double d;
        CallSite callSite;
        long l;
        long l10;
        double d9;
        double d10;
        double d11;
        block30: {
            block28: {
                d11 = (Double)objectArray[0];
                d10 = (Double)objectArray[1];
                d9 = (Double)objectArray[2];
                long l11 = (Long)objectArray[3];
                long l12 = l11;
                l10 = l12 ^ 0x942F81CA6CBL;
                l = l12 ^ 0L;
                callSite = StringDecryptor.a("r", (long)-1425231980257641560L, (long)l11);
                h5 h52 = this;
                if (callSite != null) {
                    block27: {
                        try {
                            if (h52.i.extended) break block27;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (System.currentTimeMillis() - this.q >= (long)nL.x.aZ.a(new Object[0]).intValue()) break block28;
                    }
                    h52 = this;
                }
                d = h52.k;
                break block30;
            }
            d = this.j;
        }
        double d12 = d;
        boolean bl = this.i.extended;
        if (callSite != null) {
            block29: {
                try {
                    if (!bl) break block29;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[7];
                objectArray2[6] = this.p;
                objectArray2[5] = this.f;
                objectArray2[4] = l10;
                objectArray2[3] = this.e + d12;
                objectArray2[2] = this.d;
                objectArray2[1] = d10;
                objectArray2[0] = d11;
                boolean bl2 = h5.f(objectArray2);
                if (!bl2) break block29;
                double d13 = this.s - this.p;
                double d14 = d13 == 0.0 ? 0 : (d13 > 0.0 ? 1 : -1);
                if (d14 <= 0) break block29;
                this.r += d9 * (double)(-nL.x.aY.a(new Object[0]).intValue());
                this.r = Mth.clamp(this.r, 0.0, this.s - this.p);
                return true;
            }
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = l;
            objectArray3[2] = d9;
            objectArray3[1] = d10;
            objectArray3[0] = d11;
            bl = super.c(objectArray3);
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean d(Object[] objectArray) {
        long l;
        int n;
        int n10;
        int n11;
        block32: {
            long l10;
            block33: {
                long l11 = (Long)objectArray[0];
                n11 = (Integer)objectArray[1];
                n10 = (Integer)objectArray[2];
                n = (Integer)objectArray[3];
                long l12 = l11;
                l10 = l12 ^ 0x30E1B127DF36L;
                l = l12 ^ 0L;
                CallSite callSite = StringDecryptor.a("r", (long)-2565086930743571466L, (long)l11);
                try {
                    if (!this.i.extended) break block32;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                boolean bl = nL.x.aU.a();
                if (bl && n11 == 256) {
                    h5 h52;
                    try {
                        h52 = this;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (h52.o == null) break block33;
                    this.o.i.o = false;
                    this.o = null;
                    return true;
                }
            }
            for (hS hS2 : this.m) {
                block34: {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = hS2;
                    objectArray2[0] = l10;
                    if (wo.j.a(objectArray2)) continue;
                    try {
                        if (this.o == null) break block34;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    hS hS3 = hS2;
                    if (hS3 != this.o) {
                        continue;
                    }
                }
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = n;
                objectArray3[2] = n10;
                objectArray3[1] = n11;
                objectArray3[0] = l;
                if (!hS2.d(objectArray3)) continue;
                return true;
            }
        }
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = n;
        objectArray4[2] = n10;
        objectArray4[1] = n11;
        objectArray4[0] = l;
        return super.d(objectArray4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean e(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n10 = (Integer)objectArray[2];
        int n11 = (Integer)objectArray[3];
        long l10 = l;
        long l11 = l10 ^ 0x4E6837481604L;
        long l12 = l10 ^ 0L;
        CallSite callSite = StringDecryptor.a("r", (long)1537000223768281796L, (long)l);
        if (this.i.extended) {
            for (hS hS2 : this.m) {
                block17: {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = hS2;
                    objectArray2[0] = l11;
                    if (wo.j.a(objectArray2)) continue;
                    try {
                        if (this.o == null) break block17;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    hS hS3 = hS2;
                    if (hS3 != this.o) {
                        continue;
                    }
                }
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = n11;
                objectArray3[2] = n10;
                objectArray3[1] = l12;
                objectArray3[0] = n;
                if (!hS2.e(objectArray3)) continue;
                return true;
            }
        }
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = n11;
        objectArray4[2] = n10;
        objectArray4[1] = l12;
        objectArray4[0] = n;
        return super.e(objectArray4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean g(Object[] objectArray) {
        block28: {
            h7 h72;
            long l;
            long l10;
            double d;
            double d9;
            block27: {
                d9 = (Double)objectArray[0];
                d = (Double)objectArray[1];
                long l11 = (Long)objectArray[2];
                long l12 = l11 = v ^ l11;
                l10 = l12 ^ 0x1C3BAC1B97E7L;
                l = l12 ^ 0x518EA81FDE44L;
                CallSite callSite = StringDecryptor.a("r", (long)-7730472891200568537L, (long)l11);
                try {
                    if (this.i.extended) break block27;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                long l13 = System.currentTimeMillis() - this.q - (long)nL.x.aZ.a(new Object[0]).intValue();
                long l14 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
                if (l14 >= 0) break block28;
            }
            if (nL.x.aT.a().booleanValue()) {
                for (hS hS2 : this.m) {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = hS2;
                    objectArray2[0] = l10;
                    if (wo.j.a(objectArray2) || !(hS2 instanceof h7)) continue;
                    h72 = (h7)hS2;
                    if (!h72.i.o) continue;
                    this.o = h72;
                    break;
                }
            }
            for (hS hS2 : this.m) {
                if (this.o != null && hS2 != this.o) continue;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = hS2;
                objectArray3[0] = l10;
                if (wo.j.a(objectArray3)) continue;
                if (hS2 instanceof h7) {
                    h72 = (h7)hS2;
                    if (!h72.i.o) continue;
                }
                Object[] objectArray4 = new Object[7];
                objectArray4[6] = hS2.g;
                objectArray4[5] = hS2.f;
                objectArray4[4] = l;
                objectArray4[3] = hS2.e;
                objectArray4[2] = hS2.d;
                objectArray4[1] = d;
                objectArray4[0] = d9;
                if (!h5.f(objectArray4)) continue;
                return true;
            }
        }
        return false;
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

