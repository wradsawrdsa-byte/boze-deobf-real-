/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.addon.AddonModule;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dc_;
import dev.boze.client.de_;
import dev.boze.client.dv_;
import dev.boze.client.hS;
import dev.boze.client.hT;
import dev.boze.client.i9;
import dev.boze.client.jp_;
import dev.boze.client.nL;
import dev.boze.client.p8;
import dev.boze.client.q6;
import dev.boze.client.qc_;
import dev.boze.client.qj_;
import dev.boze.client.ql_;
import dev.boze.client.qt_;
import dev.boze.client.qx_;
import dev.boze.client.t2;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class h4
extends hS
implements MinecraftAccess {
    private final double i;
    private final double j;
    private final ArrayList k;
    private boolean m;
    private hT n;
    private double o;
    private long p;
    private double q;
    private double r;
    private final double s;
    private final double t;
    private final jp_ u;
    private static final long v = 127309122313774L;
    private static final Map y = new HashMap(13);

    public h4(String string, long l, List list, jp_ jp_2, hS hS2, double d, double d9, double d10, double d11, double d12, double d13) {
        long l10 = (l = v ^ l) ^ 0xD942239767BL;
        CallSite callSite = StringDecryptor.a("r", (long)-1673429781857796266L, (long)l);
        Object[] objectArray = new Object[1];
        objectArray[0] = (double)nL.c(new Object[0]);
        super(string, hS2, jp_2.c ? d : d10, jp_2.c ? d9 : d11, d12, h4.a(objectArray));
        this.k = new ArrayList();
        this.m = false;
        this.n = null;
        this.u = jp_2;
        this.s = d;
        this.t = d9;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-1529993435427275738L, (long)l);
        this.i = h4.a(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = (double)(StringDecryptor.a("r", (Object)new Object[0], (long)-1529993435427275738L, (long)l) + 2);
        this.j = h4.a(objectArray3);
        this.q = d13;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-1529993435427275738L, (long)l);
        double d14 = h4.a(objectArray4);
        for (AddonModule addonModule : list) {
            hT hT2 = new hT(addonModule, (hS)this, d10 + (double)StringDecryptor.a("r", (Object)new Object[0], (long)-1559874881042049348L, (long)l) * a, l10, d14, d12 - (double)StringDecryptor.a("r", (Object)new Object[0], (long)-1559874881042049348L, (long)l) * a * 2.0);
            this.k.add(hT2);
            d14 += hT2.g;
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
        long l13;
        block218: {
            block239: {
                double d;
                long l14;
                long l15;
                long l16;
                block240: {
                    long l17;
                    block241: {
                        long l18;
                        block219: {
                            block215: {
                                double d9;
                                double d10;
                                long l19;
                                long l20;
                                block238: {
                                    long l21;
                                    block216: {
                                        long l22;
                                        long l23;
                                        long l24;
                                        long l25;
                                        long l26;
                                        long l27;
                                        int n;
                                        int n10;
                                        block235: {
                                            block229: {
                                                int n11;
                                                double d11;
                                                double d12;
                                                double d13;
                                                double d14;
                                                qj_ qj_2;
                                                block237: {
                                                    block236: {
                                                        block214: {
                                                            block232: {
                                                                int n12;
                                                                double d15;
                                                                double d16;
                                                                double d17;
                                                                double d18;
                                                                block234: {
                                                                    block233: {
                                                                        block213: {
                                                                            block211: {
                                                                                int n13;
                                                                                double d19;
                                                                                double d20;
                                                                                double d21;
                                                                                double d22;
                                                                                block231: {
                                                                                    block230: {
                                                                                        block212: {
                                                                                            block210: {
                                                                                                long l28;
                                                                                                block225: {
                                                                                                    hS hS2;
                                                                                                    double d23;
                                                                                                    double d24;
                                                                                                    long l29;
                                                                                                    long l30;
                                                                                                    float f;
                                                                                                    GuiGraphicsExtractor guiGraphicsExtractor;
                                                                                                    block223: {
                                                                                                        Iterator iterator;
                                                                                                        block224: {
                                                                                                            block208: {
                                                                                                                block205: {
                                                                                                                    double d25;
                                                                                                                    double d26;
                                                                                                                    block222: {
                                                                                                                        block206: {
                                                                                                                            block221: {
                                                                                                                                block204: {
                                                                                                                                    block203: {
                                                                                                                                        double d27;
                                                                                                                                        block220: {
                                                                                                                                            block202: {
                                                                                                                                                block201: {
                                                                                                                                                    l13 = (Long)objectArray[0];
                                                                                                                                                    guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                                                                                                                                                    n10 = (Integer)objectArray[2];
                                                                                                                                                    n = (Integer)objectArray[3];
                                                                                                                                                    f = ((Float)objectArray[4]).floatValue();
                                                                                                                                                    long l31 = l13;
                                                                                                                                                    l27 = l31 ^ 0x78A65755D918L;
                                                                                                                                                    l26 = l31 ^ 0x89CE1D354C3L;
                                                                                                                                                    l30 = l31 ^ 0x2645D32A1586L;
                                                                                                                                                    l29 = l31 ^ 0L;
                                                                                                                                                    l12 = l31 ^ 0x191EF23AC0DCL;
                                                                                                                                                    l28 = l31 ^ 0x1115EA8D80F4L;
                                                                                                                                                    l25 = l31 ^ 0x628A06C3C0B3L;
                                                                                                                                                    l11 = l31 ^ 0x369141A5F9E5L;
                                                                                                                                                    l17 = l31 ^ 0x95C9E6480A0L;
                                                                                                                                                    l10 = l31 ^ 0x60D8FB84C0FAL;
                                                                                                                                                    l18 = l31 ^ 0x673732B58DD8L;
                                                                                                                                                    l16 = l31 ^ 0x7AA03220802L;
                                                                                                                                                    l24 = l31 ^ 0x6BF0D72E5C25L;
                                                                                                                                                    l15 = l31 ^ 0x4CCA88C2AC12L;
                                                                                                                                                    l23 = l31 ^ 0x2E058EC17720L;
                                                                                                                                                    l20 = l31 ^ 0x65940391D5FFL;
                                                                                                                                                    l = l31 ^ 0x28D5457A569FL;
                                                                                                                                                    l22 = l31 ^ 0x67DB84E8A30EL;
                                                                                                                                                    l19 = l31 ^ 0x1402E6DD3A36L;
                                                                                                                                                    l14 = l31 ^ 0x5B56D9B529E2L;
                                                                                                                                                    l21 = l31 ^ 0xFAE3E5EFDD0L;
                                                                                                                                                    CallSite callSite = StringDecryptor.a("r", (long)1645763996055601478L, (long)l13);
                                                                                                                                                    if (!this.u.e) {
                                                                                                                                                    }
                                                                                                                                                    break block201;
                                                                                                                                                    try {
                                                                                                                                                        if (System.currentTimeMillis() - this.p >= (long)nL.x.aZ.a(new Object[0]).intValue()) break block202;
                                                                                                                                                    }
                                                                                                                                                    catch (MatchException matchException) {
                                                                                                                                                        throw matchException;
                                                                                                                                                    }
                                                                                                                                                    catch (MatchException matchException) {
                                                                                                                                                        throw matchException;
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                d27 = this.j;
                                                                                                                                                break block220;
                                                                                                                                            }
                                                                                                                                            d27 = this.i;
                                                                                                                                        }
                                                                                                                                        d = d27;
                                                                                                                                        if (!this.u.c) break block203;
                                                                                                                                        this.d = this.s;
                                                                                                                                        this.e = this.t;
                                                                                                                                        break block203;
                                                                                                                                        if (true) { // pseudo catch (MatchException matchException)
                                                                                                                                            throw matchException;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    if (this.d + this.f > (double)h4.l.getWindow().getGuiScaledWidth()) {
                                                                                                                                        this.d = (double)h4.l.getWindow().getGuiScaledWidth() - this.f;
                                                                                                                                    } else if (this.d < 0.0) {
                                                                                                                                        this.d = 0.0;
                                                                                                                                    }
                                                                                                                                    if (this.e + d > (double)h4.l.getWindow().getGuiScaledHeight()) {
                                                                                                                                        this.e = (double)h4.l.getWindow().getGuiScaledHeight() - d;
                                                                                                                                    } else {
                                                                                                                                        h4 h42;
                                                                                                                                        try {
                                                                                                                                            h42 = this;
                                                                                                                                        }
                                                                                                                                        catch (MatchException matchException) {
                                                                                                                                            throw matchException;
                                                                                                                                        }
                                                                                                                                        catch (MatchException matchException) {
                                                                                                                                            throw matchException;
                                                                                                                                        }
                                                                                                                                        if (h42.e < 0.0) {
                                                                                                                                            this.e = 0.0;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    this.u.a = this.d;
                                                                                                                                    this.u.b = this.e;
                                                                                                                                    this.u.d = this.q;
                                                                                                                                    this.o = 0.0;
                                                                                                                                    if (nL.x.aV.a() != de_.Absolute) break block204;
                                                                                                                                    Object[] objectArray2 = new Object[1];
                                                                                                                                    objectArray2[0] = (double)nL.x.aW.a(new Object[0]).intValue();
                                                                                                                                    this.o = h4.a(objectArray2);
                                                                                                                                    break block221;
                                                                                                                                    if (true) { // pseudo catch (MatchException matchException)
                                                                                                                                        throw matchException;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                if (nL.x.aV.a() == de_.Relative) {
                                                                                                                                    this.o = (double)h4.l.getWindow().getGuiScaledHeight() * nL.x.aX.a(new Object[0]);
                                                                                                                                }
                                                                                                                            }
                                                                                                                            if (System.currentTimeMillis() - this.p < (long)nL.x.aZ.a(new Object[0]).intValue()) {
                                                                                                                            }
                                                                                                                            break block205;
                                                                                                                            h4 h43 = this;
                                                                                                                            h4 h44 = h43;
                                                                                                                            d26 = h43.o;
                                                                                                                            if (!this.u.e) break block206;
                                                                                                                            d25 = 0.0;
                                                                                                                            break block222;
                                                                                                                            if (true) { // pseudo catch (MatchException matchException)
                                                                                                                                throw matchException;
                                                                                                                            }
                                                                                                                        }
                                                                                                                        d25 = 1.0;
                                                                                                                    }
                                                                                                                    Object[] objectArray3 = new Object[3];
                                                                                                                    objectArray3[2] = (double)(System.currentTimeMillis() - this.p) / (double)nL.x.aZ.a(new Object[0]).intValue();
                                                                                                                    objectArray3[1] = this.u.e ? 1.0 : 0.0;
                                                                                                                    objectArray3[0] = d25;
                                                                                                                    h44.o = d26 * t2.a(objectArray3);
                                                                                                                }
                                                                                                                Object[] objectArray4 = new Object[4];
                                                                                                                objectArray4[3] = this.o + a * 2.0;
                                                                                                                objectArray4[2] = this.f;
                                                                                                                objectArray4[1] = this.e + d - a;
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
                                                                                                                objectArray7[1] = l25;
                                                                                                                objectArray7[0] = a * 0.4;
                                                                                                                qc_.b(objectArray7);
                                                                                                                this.r = 0.0;
                                                                                                                this.n = null;
                                                                                                                if (!this.u.e) {
                                                                                                                    try {
                                                                                                                        if (System.currentTimeMillis() - this.p >= (long)nL.x.aZ.a(new Object[0]).intValue()) break block208;
                                                                                                                    }
                                                                                                                    catch (MatchException matchException) {
                                                                                                                        throw matchException;
                                                                                                                    }
                                                                                                                    catch (MatchException matchException) {
                                                                                                                        throw matchException;
                                                                                                                    }
                                                                                                                }
                                                                                                                d24 = d;
                                                                                                                d23 = d + this.o;
                                                                                                                d10 = d - this.q;
                                                                                                                if (!nL.x.aT.a().booleanValue()) break block223;
                                                                                                                iterator = this.k.iterator();
                                                                                                                break block224;
                                                                                                            }
                                                                                                            this.g = d;
                                                                                                            break block225;
                                                                                                        }
                                                                                                        while (iterator.hasNext()) {
                                                                                                            hT hT2;
                                                                                                            block226: {
                                                                                                                hS2 = (hS)iterator.next();
                                                                                                                boolean bl2 = hS2 instanceof hT;
                                                                                                                if (!bl2) continue;
                                                                                                                hT2 = (hT)hS2;
                                                                                                                if (!hT2.o) continue;
                                                                                                                break block226;
                                                                                                                if (true) { // pseudo catch (MatchException matchException)
                                                                                                                    throw matchException;
                                                                                                                }
                                                                                                            }
                                                                                                            this.n = hT2;
                                                                                                            break;
                                                                                                        }
                                                                                                    }
                                                                                                    if (StringDecryptor.a("r", (Object)new Object[0], (long)1687832182250554864L, (long)l13) > 0) {
                                                                                                        Object[] objectArray8 = new Object[1];
                                                                                                        objectArray8[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1687832182250554864L, (long)l13);
                                                                                                        double d28 = h4.a(objectArray8);
                                                                                                        Object[] objectArray9 = new Object[6];
                                                                                                        objectArray9[5] = StringDecryptor.a("r", (Object)new Object[0], (long)1454866648319780234L, (long)l13);
                                                                                                        objectArray9[4] = d28;
                                                                                                        objectArray9[3] = this.f - (double)(StringDecryptor.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)l13) * 2) * a;
                                                                                                        objectArray9[2] = this.e + d10;
                                                                                                        objectArray9[1] = l16;
                                                                                                        objectArray9[0] = this.d + (double)StringDecryptor.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)l13) * a;
                                                                                                        qj_.g(objectArray9);
                                                                                                        d10 += d28;
                                                                                                        this.r += d28;
                                                                                                    }
                                                                                                    for (int i = 0; i < this.k.size(); ++i) {
                                                                                                        block228: {
                                                                                                            float f5;
                                                                                                            block209: {
                                                                                                                block227: {
                                                                                                                    hS2 = (hS)this.k.get(i);
                                                                                                                    hT hT3 = this.n;
                                                                                                                    if (hT3 != null && hS2 != this.n) {
                                                                                                                        continue;
                                                                                                                    }
                                                                                                                    break block227;
                                                                                                                    if (true) { // pseudo catch (MatchException matchException)
                                                                                                                        throw matchException;
                                                                                                                    }
                                                                                                                }
                                                                                                                Object[] objectArray10 = new Object[2];
                                                                                                                objectArray10[1] = hS2;
                                                                                                                objectArray10[0] = l30;
                                                                                                                if (wo.j.a(objectArray10)) continue;
                                                                                                                hS2.d = this.d + (double)StringDecryptor.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)l13) * a;
                                                                                                                hS2.e = this.e + d10;
                                                                                                                if (!(d10 + hS2.g >= d24) && !(d10 <= d23)) break block228;
                                                                                                                f5 = p8.b;
                                                                                                                if (wo.i) {
                                                                                                                    Object[] objectArray11 = new Object[7];
                                                                                                                    objectArray11[6] = hS2.g;
                                                                                                                    objectArray11[5] = hS2.f;
                                                                                                                    objectArray11[4] = l24;
                                                                                                                    objectArray11[3] = hS2.e;
                                                                                                                    objectArray11[2] = hS2.d;
                                                                                                                    objectArray11[1] = (double)n;
                                                                                                                    objectArray11[0] = (double)n10;
                                                                                                                    if (h4.f(objectArray11)) break block209;
                                                                                                                    p8.b *= 1.0f - nL.x.aJ.a(new Object[0]).floatValue();
                                                                                                                    break block209;
                                                                                                                    if (true) { // pseudo catch (MatchException matchException)
                                                                                                                        throw matchException;
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            Object[] objectArray12 = new Object[5];
                                                                                                            objectArray12[4] = Float.valueOf(f);
                                                                                                            objectArray12[3] = n;
                                                                                                            objectArray12[2] = n10;
                                                                                                            objectArray12[1] = guiGraphicsExtractor;
                                                                                                            objectArray12[0] = l29;
                                                                                                            hS2.a(objectArray12);
                                                                                                            p8.b = f5;
                                                                                                        }
                                                                                                        d10 += hS2.g;
                                                                                                        this.r += hS2.g;
                                                                                                        if (StringDecryptor.a("r", (Object)new Object[0], (long)1687832182250554864L, (long)l13) <= 0) continue;
                                                                                                        Object[] objectArray13 = new Object[1];
                                                                                                        objectArray13[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1687832182250554864L, (long)l13);
                                                                                                        double d29 = h4.a(objectArray13);
                                                                                                        Object[] objectArray14 = new Object[6];
                                                                                                        objectArray14[5] = StringDecryptor.a("r", (Object)new Object[0], (long)1454866648319780234L, (long)l13);
                                                                                                        objectArray14[4] = d29;
                                                                                                        objectArray14[3] = this.f - (double)(StringDecryptor.a("r", (Object)new Object[0], (long)1687832182250554864L, (long)l13) * 2) * a;
                                                                                                        objectArray14[2] = this.e + d10;
                                                                                                        objectArray14[1] = l16;
                                                                                                        objectArray14[0] = this.d + (double)StringDecryptor.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)l13) * a;
                                                                                                        qj_.g(objectArray14);
                                                                                                        d10 += d29;
                                                                                                        this.r += d29;
                                                                                                    }
                                                                                                    if (StringDecryptor.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)l13) > 0) {
                                                                                                        Object[] objectArray15 = new Object[6];
                                                                                                        objectArray15[5] = StringDecryptor.a("r", (Object)new Object[0], (long)1454866648319780234L, (long)l13);
                                                                                                        objectArray15[4] = this.r;
                                                                                                        objectArray15[3] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)l13) * a;
                                                                                                        objectArray15[2] = this.e + d;
                                                                                                        objectArray15[1] = l16;
                                                                                                        objectArray15[0] = this.d;
                                                                                                        qj_.g(objectArray15);
                                                                                                        Object[] objectArray16 = new Object[6];
                                                                                                        objectArray16[5] = StringDecryptor.a("r", (Object)new Object[0], (long)1454866648319780234L, (long)l13);
                                                                                                        objectArray16[4] = this.r;
                                                                                                        objectArray16[3] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)l13) * a;
                                                                                                        objectArray16[2] = this.e + d;
                                                                                                        objectArray16[1] = l16;
                                                                                                        objectArray16[0] = this.d + this.f - (double)StringDecryptor.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)l13) * a;
                                                                                                        qj_.g(objectArray16);
                                                                                                    }
                                                                                                    this.g = d10;
                                                                                                }
                                                                                                Object[] objectArray17 = new Object[1];
                                                                                                objectArray17[0] = l10;
                                                                                                qj_.d(objectArray17);
                                                                                                Object[] objectArray18 = new Object[1];
                                                                                                objectArray18[0] = l;
                                                                                                Object[] objectArray19 = new Object[1];
                                                                                                objectArray19[0] = l12;
                                                                                                q6.a(objectArray18).n(objectArray19);
                                                                                                Object[] objectArray20 = new Object[1];
                                                                                                objectArray20[0] = l11;
                                                                                                qc_.d(objectArray20);
                                                                                                ql_.b(new Object[0]);
                                                                                                qj_.c(new Object[0]);
                                                                                                Object[] objectArray21 = new Object[1];
                                                                                                objectArray21[0] = l;
                                                                                                Object[] objectArray22 = new Object[2];
                                                                                                objectArray22[1] = l28;
                                                                                                objectArray22[0] = a * 0.5;
                                                                                                q6.a(objectArray21).k(objectArray22);
                                                                                                if (StringDecryptor.a("r", (Object)new Object[0], (long)1497725738235551792L, (long)l13) == false) break block210;
                                                                                                Object[] objectArray23 = new Object[1];
                                                                                                objectArray23[0] = l15;
                                                                                                Object[] objectArray24 = new Object[7];
                                                                                                objectArray24[6] = l14;
                                                                                                objectArray24[5] = Float.valueOf(1.0f);
                                                                                                objectArray24[4] = qx_.a.b.a(objectArray23);
                                                                                                objectArray24[3] = Math.min(this.r, this.o);
                                                                                                objectArray24[2] = this.f;
                                                                                                objectArray24[1] = this.e + d;
                                                                                                objectArray24[0] = this.d;
                                                                                                wo.j.b.r(objectArray24);
                                                                                                break block210;
                                                                                                if (true) { // pseudo catch (MatchException matchException)
                                                                                                    throw matchException;
                                                                                                }
                                                                                            }
                                                                                            if (StringDecryptor.a("r", (Object)new Object[0], (long)1662621187200841189L, (long)l13) == false) break block229;
                                                                                            if (StringDecryptor.a("r", (Object)new Object[0], (long)1650853829204482408L, (long)l13) != false) {
                                                                                            }
                                                                                            break block211;
                                                                                            d22 = this.d;
                                                                                            d21 = this.e;
                                                                                            d20 = this.f;
                                                                                            d19 = d;
                                                                                            boolean bl3 = this.u.e;
                                                                                            if (!bl3) {
                                                                                            }
                                                                                            break block212;
                                                                                            long l32 = System.currentTimeMillis() - this.p - (long)nL.x.aZ.a(new Object[0]).intValue();
                                                                                            long l33 = l32 == 0L ? 0 : (l32 < 0L ? -1 : 1);
                                                                                            if (l33 >= 0) break block230;
                                                                                            break block212;
                                                                                            if (true) { // pseudo catch (MatchException matchException)
                                                                                                throw matchException;
                                                                                            }
                                                                                        }
                                                                                        n13 = 3;
                                                                                        break block231;
                                                                                    }
                                                                                    n13 = 15;
                                                                                }
                                                                                Object[] objectArray25 = new Object[8];
                                                                                objectArray25[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1635307021450677897L, (long)l13);
                                                                                objectArray25[6] = l18;
                                                                                objectArray25[5] = a * 6.0;
                                                                                objectArray25[4] = n13;
                                                                                objectArray25[3] = d19;
                                                                                objectArray25[2] = d20;
                                                                                objectArray25[1] = d21;
                                                                                objectArray25[0] = d22;
                                                                                qj_.n(objectArray25);
                                                                                break block232;
                                                                            }
                                                                            d18 = this.d;
                                                                            d17 = this.e;
                                                                            d16 = this.f;
                                                                            d15 = d;
                                                                            boolean bl4 = this.u.e;
                                                                            if (!bl4) {
                                                                            }
                                                                            break block213;
                                                                            long l34 = System.currentTimeMillis() - this.p - (long)nL.x.aZ.a(new Object[0]).intValue();
                                                                            long l35 = l34 == 0L ? 0 : (l34 < 0L ? -1 : 1);
                                                                            if (l35 >= 0) break block233;
                                                                            break block213;
                                                                            if (true) { // pseudo catch (MatchException matchException)
                                                                                throw matchException;
                                                                            }
                                                                        }
                                                                        n12 = 3;
                                                                        break block234;
                                                                    }
                                                                    n12 = 15;
                                                                }
                                                                Object[] objectArray26 = new Object[8];
                                                                objectArray26[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)l13);
                                                                objectArray26[6] = l18;
                                                                objectArray26[5] = a * 6.0;
                                                                objectArray26[4] = n12;
                                                                objectArray26[3] = d15;
                                                                objectArray26[2] = d16;
                                                                objectArray26[1] = d17;
                                                                objectArray26[0] = d18;
                                                                qj_.n(objectArray26);
                                                            }
                                                            if (StringDecryptor.a("r", (Object)new Object[0], (long)1497725738235551792L, (long)l13) == false) break block235;
                                                            qj_2 = wo.j.b;
                                                            d14 = this.d;
                                                            d13 = this.e;
                                                            d12 = this.f;
                                                            d11 = d;
                                                            boolean bl5 = this.u.e;
                                                            if (!bl5) {
                                                            }
                                                            break block214;
                                                            long l36 = System.currentTimeMillis() - this.p - (long)nL.x.aZ.a(new Object[0]).intValue();
                                                            long l37 = l36 == 0L ? 0 : (l36 < 0L ? -1 : 1);
                                                            if (l37 >= 0) break block236;
                                                            break block214;
                                                            if (true) { // pseudo catch (MatchException matchException)
                                                                throw matchException;
                                                            }
                                                        }
                                                        n11 = 3;
                                                        break block237;
                                                    }
                                                    n11 = 15;
                                                }
                                                Object[] objectArray27 = new Object[1];
                                                objectArray27[0] = l15;
                                                float f = 1.0f;
                                                qt_ qt_2 = qx_.a.b.a(objectArray27);
                                                double d30 = a * 6.0;
                                                int n14 = n11;
                                                double d31 = d11;
                                                double d32 = d12;
                                                Object[] objectArray28 = new Object[9];
                                                objectArray28[8] = Float.valueOf(f);
                                                objectArray28[7] = qt_2;
                                                objectArray28[6] = d30;
                                                objectArray28[5] = n14;
                                                objectArray28[4] = d31;
                                                objectArray28[3] = d32;
                                                objectArray28[2] = l17;
                                                objectArray28[1] = d13;
                                                objectArray28[0] = d14;
                                                qj_2.o(objectArray28);
                                                break block235;
                                            }
                                            if (StringDecryptor.a("r", (Object)new Object[0], (long)1650853829204482408L, (long)l13) != false) {
                                                Object[] objectArray29 = new Object[6];
                                                objectArray29[5] = StringDecryptor.a("r", (Object)new Object[0], (long)1635307021450677897L, (long)l13);
                                                objectArray29[4] = d;
                                                objectArray29[3] = this.f;
                                                objectArray29[2] = this.e;
                                                objectArray29[1] = l16;
                                                objectArray29[0] = this.d;
                                                qj_.g(objectArray29);
                                            } else {
                                                Object[] objectArray30 = new Object[6];
                                                objectArray30[5] = StringDecryptor.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)l13);
                                                objectArray30[4] = d;
                                                objectArray30[3] = this.f;
                                                objectArray30[2] = this.e;
                                                objectArray30[1] = l16;
                                                objectArray30[0] = this.d;
                                                qj_.g(objectArray30);
                                            }
                                            if (StringDecryptor.a("r", (Object)new Object[0], (long)1497725738235551792L, (long)l13) != false) {
                                                Object[] objectArray31 = new Object[1];
                                                objectArray31[0] = l15;
                                                Object[] objectArray32 = new Object[7];
                                                objectArray32[6] = l14;
                                                objectArray32[5] = Float.valueOf(1.0f);
                                                objectArray32[4] = qx_.a.b.a(objectArray31);
                                                objectArray32[3] = d;
                                                objectArray32[2] = this.f;
                                                objectArray32[1] = this.e;
                                                objectArray32[0] = this.d;
                                                wo.j.b.r(objectArray32);
                                            }
                                        }
                                        Object[] objectArray33 = new Object[3];
                                        objectArray33[2] = this.b;
                                        objectArray33[1] = StringDecryptor.a("r", (Object)new Object[0], (long)1545586740756483692L, (long)l13);
                                        objectArray33[0] = l26;
                                        CallSite callSite = StringDecryptor.a("r", (Object)objectArray33, (long)1547069444871277489L, (long)l13);
                                        double d33 = switch (i9.a[((Enum)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)1707982520808326151L, (long)l13))).ordinal()]) {
                                            default -> throw new MatchException(null, null);
                                            case 1 -> this.d + a * 6.0;
                                            case 2 -> {
                                                Object[] v99 = new Object[1];
                                                v99[0] = l;
                                                Object[] v100 = new Object[2];
                                                v100[1] = callSite;
                                                v100[0] = l23;
                                                yield this.d + this.f / 2.0 - q6.a(v99).f(v100) / 2.0;
                                            }
                                            case 3 -> {
                                                Object[] v101 = new Object[1];
                                                v101[0] = l;
                                                Object[] v102 = new Object[2];
                                                v102[1] = callSite;
                                                v102[0] = l23;
                                                yield this.d + this.f - a * 6.0 - q6.a(v101).f(v102);
                                            }
                                        };
                                        Object[] objectArray34 = new Object[1];
                                        objectArray34[0] = l;
                                        Object[] objectArray35 = new Object[1];
                                        objectArray35[0] = l;
                                        Object[] objectArray36 = new Object[1];
                                        objectArray36[0] = l27;
                                        Object[] objectArray37 = new Object[5];
                                        objectArray37[4] = l22;
                                        objectArray37[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1498378853227240816L, (long)l13);
                                        objectArray37[2] = this.e + d / 2.0 - q6.a(objectArray35).h(objectArray36) / 2.0;
                                        objectArray37[1] = d33;
                                        objectArray37[0] = callSite;
                                        q6.a(objectArray34).j(objectArray37);
                                        bl = false;
                                        Object[] objectArray38 = new Object[7];
                                        objectArray38[6] = d;
                                        objectArray38[5] = this.f;
                                        objectArray38[4] = l24;
                                        objectArray38[3] = this.e;
                                        objectArray38[2] = this.d;
                                        objectArray38[1] = (double)n;
                                        objectArray38[0] = (double)n10;
                                        if (h4.f(objectArray38)) {
                                        }
                                        break block215;
                                        double d34 = a * 0.4;
                                        Object[] objectArray39 = new Object[2];
                                        objectArray39[1] = l25;
                                        objectArray39[0] = d34;
                                        qc_.b(objectArray39);
                                        if (StringDecryptor.a("r", (Object)new Object[0], (long)1707982520808326151L, (long)l13) != dc_.Right) break block216;
                                        d9 = this.d + a * 6.0;
                                        break block238;
                                        if (true) { // pseudo catch (MatchException matchException)
                                            throw matchException;
                                        }
                                    }
                                    Object[] objectArray40 = new Object[1];
                                    objectArray40[0] = l21;
                                    d9 = this.d + this.f - a * 6.0 - dv_.LOCK.a(objectArray40);
                                }
                                d10 = d9;
                                Object[] objectArray41 = new Object[1];
                                objectArray41[0] = l19;
                                double d35 = this.e + d / 2.0 - dv_.LOCK.b(objectArray41) / 2.0;
                                Object[] objectArray42 = new Object[4];
                                objectArray42[3] = this.u.c ? StringDecryptor.a("r", (Object)new Object[0], (long)1498378853227240816L, (long)l13) : StringDecryptor.a("r", (Object)new Object[0], (long)1532256883927107019L, (long)l13);
                                objectArray42[2] = l20;
                                objectArray42[1] = d35;
                                objectArray42[0] = d10;
                                dv_.LOCK.a(objectArray42);
                                bl = true;
                            }
                            if (!this.u.e) {
                                long l38 = System.currentTimeMillis() - this.p - (long)nL.x.aZ.a(new Object[0]).intValue();
                                long l39 = l38 == 0L ? 0 : (l38 < 0L ? -1 : 1);
                                try {
                                    if (l39 >= 0) break block218;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                            }
                            if (!((double)StringDecryptor.a("r", (Object)new Object[0], (long)1679008070273453662L, (long)l13) > 0.0)) break block239;
                            if (StringDecryptor.a("r", (Object)new Object[0], (long)1662621187200841189L, (long)l13) == false) break block240;
                            if (StringDecryptor.a("r", (Object)new Object[0], (long)1452784178374492699L, (long)l13) == false) break block219;
                            Object[] objectArray43 = new Object[1];
                            objectArray43[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1679008070273453662L, (long)l13);
                            Object[] objectArray44 = new Object[8];
                            objectArray44[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1533420126317610937L, (long)l13);
                            objectArray44[6] = l18;
                            objectArray44[5] = a * 6.0;
                            objectArray44[4] = 12;
                            objectArray44[3] = h4.a(objectArray43);
                            objectArray44[2] = this.f;
                            objectArray44[1] = this.e + d + Math.min(this.r, this.o);
                            objectArray44[0] = this.d;
                            qj_.n(objectArray44);
                            break block241;
                            if (true) { // pseudo catch (MatchException matchException)
                                throw matchException;
                            }
                        }
                        Object[] objectArray45 = new Object[1];
                        objectArray45[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1679008070273453662L, (long)l13);
                        Object[] objectArray46 = new Object[8];
                        objectArray46[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)l13);
                        objectArray46[6] = l18;
                        objectArray46[5] = a * 6.0;
                        objectArray46[4] = 12;
                        objectArray46[3] = h4.a(objectArray45);
                        objectArray46[2] = this.f;
                        objectArray46[1] = this.e + d + Math.min(this.r, this.o);
                        objectArray46[0] = this.d;
                        qj_.n(objectArray46);
                    }
                    if (StringDecryptor.a("r", (Object)new Object[0], (long)1497725738235551792L, (long)l13) != false) {
                        Object[] objectArray47 = new Object[1];
                        objectArray47[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1679008070273453662L, (long)l13);
                        Object[] objectArray48 = new Object[1];
                        objectArray48[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1679008070273453662L, (long)l13);
                        Object[] objectArray49 = new Object[1];
                        objectArray49[0] = l15;
                        Object[] objectArray50 = new Object[9];
                        objectArray50[8] = Float.valueOf(1.0f);
                        objectArray50[7] = qx_.a.b.a(objectArray49);
                        objectArray50[6] = h4.a(objectArray48);
                        objectArray50[5] = 12;
                        objectArray50[4] = h4.a(objectArray47);
                        objectArray50[3] = this.f;
                        objectArray50[2] = l17;
                        objectArray50[1] = this.e + d + Math.min(this.r, this.o);
                        objectArray50[0] = this.d;
                        wo.j.b.o(objectArray50);
                    }
                    break block239;
                }
                if (StringDecryptor.a("r", (Object)new Object[0], (long)1452784178374492699L, (long)l13) != false) {
                    Object[] objectArray51 = new Object[1];
                    objectArray51[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1679008070273453662L, (long)l13);
                    Object[] objectArray52 = new Object[6];
                    objectArray52[5] = StringDecryptor.a("r", (Object)new Object[0], (long)1533420126317610937L, (long)l13);
                    objectArray52[4] = h4.a(objectArray51);
                    objectArray52[3] = this.f;
                    objectArray52[2] = this.e + d + Math.min(this.r, this.o);
                    objectArray52[1] = l16;
                    objectArray52[0] = this.d;
                    qj_.g(objectArray52);
                } else {
                    Object[] objectArray53 = new Object[1];
                    objectArray53[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1679008070273453662L, (long)l13);
                    Object[] objectArray54 = new Object[6];
                    objectArray54[5] = StringDecryptor.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)l13);
                    objectArray54[4] = h4.a(objectArray53);
                    objectArray54[3] = this.f;
                    objectArray54[2] = this.e + d + Math.min(this.r, this.o);
                    objectArray54[1] = l16;
                    objectArray54[0] = this.d;
                    qj_.g(objectArray54);
                }
                if (StringDecryptor.a("r", (Object)new Object[0], (long)1497725738235551792L, (long)l13) != false) {
                    Object[] objectArray55 = new Object[1];
                    objectArray55[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1679008070273453662L, (long)l13);
                    Object[] objectArray56 = new Object[1];
                    objectArray56[0] = l15;
                    Object[] objectArray57 = new Object[7];
                    objectArray57[6] = l14;
                    objectArray57[5] = Float.valueOf(1.0f);
                    objectArray57[4] = qx_.a.b.a(objectArray56);
                    objectArray57[3] = h4.a(objectArray55);
                    objectArray57[2] = this.f;
                    objectArray57[1] = this.e + d + Math.min(this.r, this.o);
                    objectArray57[0] = this.d;
                    wo.j.b.r(objectArray57);
                }
            }
            Object[] objectArray58 = new Object[1];
            objectArray58[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1679008070273453662L, (long)l13);
            this.g += h4.a(objectArray58);
        }
        Object[] objectArray59 = new Object[1];
        objectArray59[0] = l10;
        qj_.d(objectArray59);
        if (bl) {
            Object[] objectArray60 = new Object[1];
            objectArray60[0] = l11;
            qc_.d(objectArray60);
        }
        Object[] objectArray61 = new Object[1];
        objectArray61[0] = l;
        Object[] objectArray62 = new Object[1];
        objectArray62[0] = l12;
        q6.a(objectArray61).n(objectArray62);
        if (this.r <= this.o & this.q != 0.0) {
            this.q = 0.0;
        }
        if (StringDecryptor.a("r", (long)1457546802150100914L, (long)l13) == false) return;
        StringDecryptor.a("r", (Object)new int[4], (long)1594880773982747268L, (long)l13);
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
        h4 h42;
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
                this.m = false;
                callSite = StringDecryptor.a("r", (long)-2468597421543372243L, (long)l11);
                h42 = this;
                if (callSite == null) break block12;
                if (h42.u.e) break block13;
                return;
            }
            h42 = this;
        }
        for (hS hS2 : h42.k) {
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
                h4 h42 = this;
                if (callSite != null) {
                    block27: {
                        try {
                            if (h42.u.e) break block27;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (System.currentTimeMillis() - this.p >= (long)nL.x.aZ.a(new Object[0]).intValue()) break block28;
                    }
                    h42 = this;
                }
                d = h42.j;
                break block30;
            }
            d = this.i;
        }
        double d12 = d;
        boolean bl = this.u.e;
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
                objectArray2[6] = this.o;
                objectArray2[5] = this.f;
                objectArray2[4] = l10;
                objectArray2[3] = this.e + d12;
                objectArray2[2] = this.d;
                objectArray2[1] = d10;
                objectArray2[0] = d11;
                boolean bl2 = h4.f(objectArray2);
                if (!bl2) break block29;
                double d13 = this.r - this.o;
                double d14 = d13 == 0.0 ? 0 : (d13 > 0.0 ? 1 : -1);
                if (d14 <= 0) break block29;
                this.q += d9 * (double)(-nL.x.aY.a(new Object[0]).intValue());
                this.q = Mth.clamp(this.q, 0.0, this.r - this.o);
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
                    if (!this.u.e) break block32;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                boolean bl = nL.x.aU.a();
                if (bl && n11 == 256) {
                    h4 h42;
                    try {
                        h42 = this;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (h42.n == null) break block33;
                    this.n.o = false;
                    this.n = null;
                    return true;
                }
            }
            for (hS hS2 : this.k) {
                block34: {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = hS2;
                    objectArray2[0] = l10;
                    if (wo.j.a(objectArray2)) continue;
                    try {
                        if (this.n == null) break block34;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    hS hS3 = hS2;
                    if (hS3 != this.n) {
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
        if (this.u.e) {
            for (hS hS2 : this.k) {
                block17: {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = hS2;
                    objectArray2[0] = l11;
                    if (wo.j.a(objectArray2)) continue;
                    try {
                        if (this.n == null) break block17;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    hS hS3 = hS2;
                    if (hS3 != this.n) {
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
        block30: {
            hT hT2;
            long l;
            long l10;
            double d;
            double d9;
            block29: {
                long l11 = (Long)objectArray[0];
                d9 = (Double)objectArray[1];
                d = (Double)objectArray[2];
                long l12 = l11 = v ^ l11;
                l10 = l12 ^ 0x714696133876L;
                l = l12 ^ 0x3CF3921771D5L;
                CallSite callSite = StringDecryptor.a("r", (long)4262299301297564854L, (long)l11);
                try {
                    if (this.u.e) break block29;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                long l13 = System.currentTimeMillis() - this.p - (long)nL.x.aZ.a(new Object[0]).intValue();
                long l14 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
                if (l14 >= 0) break block30;
            }
            if (nL.x.aT.a().booleanValue()) {
                for (hS hS2 : this.k) {
                    boolean bl;
                    try {
                        bl = hS2 instanceof hT;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (!bl) continue;
                    hT2 = (hT)hS2;
                    if (!hT2.o) continue;
                    this.n = hT2;
                    break;
                }
            }
            for (hS hS2 : this.k) {
                if (this.n != null && hS2 != this.n) continue;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = hS2;
                objectArray2[0] = l10;
                if (wo.j.a(objectArray2)) continue;
                if (hS2 instanceof hT) {
                    hT2 = (hT)hS2;
                    if (!hT2.o) continue;
                }
                Object[] objectArray3 = new Object[7];
                objectArray3[6] = hS2.g;
                objectArray3[5] = hS2.f;
                objectArray3[4] = l;
                objectArray3[3] = hS2.e;
                objectArray3[2] = hS2.d;
                objectArray3[1] = d;
                objectArray3[0] = d9;
                if (!h4.f(objectArray3)) continue;
                return true;
            }
        }
        return false;
    }
}

