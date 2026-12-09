/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.dA;
import dev.boze.client.hS;
import dev.boze.client.he_;
import dev.boze.client.hj_;
import dev.boze.client.hk_;
import dev.boze.client.hl_;
import dev.boze.client.iP;
import dev.boze.client.iw_;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.qt_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class iz_
extends iw_ {
    private final ArrayList g;
    private final String h;
    private final double i;
    private final double j;
    private static final long k = 103956405384213L;
    private static final Map o = new HashMap(13);

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public iz_(long l, iw_ iw_2, String string) {
        long l10 = (l = k ^ l) ^ 0x575605B94C9CL;
        super(l10, "Add Color", 0.0, 0.0);
        this.g = new ArrayList();
        this.h = string;
        double d = 20.0 * hS.a;
        double d9 = 6.0 * hS.a;
        this.j = d;
        CallSite callSite = StringDecryptor.a("r", (long)-4120317981344291823L, (long)l);
        this.i = d9;
        int n = 1;
        int n10 = iw_2 instanceof iP;
        if (callSite != false) {
            if (n10 != 0) {
                rt_ rt_2 = ((iP)iw_2).a(new Object[0]);
                n = rt_2.a(new Object[0]) == dA.ALL ? 1 : 0;
            }
            n10 = n;
        }
        if (callSite != false) {
            n10 = n10 != 0 ? 3 : 2;
        }
        int n11 = n10;
        int n12 = n11 + 1;
        this.e = d9 * (double)n12 + d + d * (double)n11;
        this.d = 100.0 * hS.a;
        this.b = (double)iz_.l.getWindow().getGuiScaledWidth() * 0.5 - this.d * 0.5;
        this.c = (double)iz_.l.getWindow().getGuiScaledHeight() * 0.5 - this.e * 0.5;
        double d10 = this.d - d9 * 2.0;
        double d11 = this.c + d9 + d;
        this.g.add(new hj_(this, "Static", this.b + d9, d11, d10, d, string, iw_2));
        this.g.add(new hk_(this, "Changing", this.b + d9, d11 + d + d9, d10, d, string, iw_2));
        int n13 = n;
        if (callSite == false) return;
        try {
            if (n13 == 0) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        n13 = this.g.add(new hl_(this, "Gradient", this.b + d9, d11 + (d + d9) * 2.0, d10, d, string, iw_2)) ? 1 : 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l10;
        long l11;
        long l12;
        float f;
        int n;
        int n10;
        GuiGraphicsExtractor guiGraphicsExtractor;
        block14: {
            long l13;
            long l14;
            long l15;
            block12: {
                double d;
                int n11;
                double d9;
                double d10;
                double d11;
                double d12;
                qj_ qj_2;
                long l16;
                long l17;
                block15: {
                    block13: {
                        guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
                        n10 = (Integer)objectArray[1];
                        n = (Integer)objectArray[2];
                        l15 = (Long)objectArray[3];
                        f = ((Float)objectArray[4]).floatValue();
                        long l18 = l15;
                        l17 = l18 ^ 0x3EC8A7D10952L;
                        l12 = l18 ^ 0x574CC2314908L;
                        long l19 = l18 ^ 0x50A30B00042AL;
                        l16 = l18 ^ 0x7B5EB17725E0L;
                        l14 = l18 ^ 0x1991B774FED2L;
                        l11 = l18 ^ 0x2E8ACB8F492EL;
                        l10 = l18 ^ 0x1F417CCFDF6DL;
                        l13 = l18 ^ 0x504FBD5D2AFCL;
                        long l20 = l18 ^ 0x2681D3380906L;
                        l = l18 ^ 0x6A7F28B5B60L;
                        CallSite callSite2 = StringDecryptor.a("r", (long)-7138452083972944744L, (long)l15);
                        qj_.c(new Object[0]);
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l10;
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = l20;
                        objectArray3[0] = hS.a * 0.5;
                        q6.a(objectArray2).k(objectArray3);
                        callSite = callSite2;
                        Object[] objectArray4 = new Object[8];
                        objectArray4[7] = StringDecryptor.a("r", (Object)new Object[0], (long)-7078939438845498248L, (long)l15);
                        objectArray4[6] = l19;
                        objectArray4[5] = StringDecryptor.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l15) != false ? hS.a * 6.0 : 0.0;
                        objectArray4[4] = 15;
                        objectArray4[3] = this.e;
                        objectArray4[2] = this.d;
                        objectArray4[1] = this.c;
                        objectArray4[0] = this.b;
                        qj_.n(objectArray4);
                        if (callSite != false) break block14;
                        try {
                            if (StringDecryptor.a("r", (Object)new Object[0], (long)-7117154109831452222L, (long)l15) == false) break block12;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        qj_2 = wo.j.b;
                        d12 = this.b;
                        d11 = this.c;
                        d10 = this.d;
                        d9 = this.e;
                        n11 = 15;
                        if (StringDecryptor.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l15) == false) break block13;
                        d = hS.a * 6.0;
                        break block15;
                    }
                    d = 0.0;
                }
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l16;
                float f5 = 1.0f;
                qt_ qt_2 = qx_.a.b.a(objectArray5);
                double d13 = d;
                int n12 = n11;
                double d14 = d9;
                double d15 = d10;
                Object[] objectArray6 = new Object[9];
                objectArray6[8] = Float.valueOf(f5);
                objectArray6[7] = qt_2;
                objectArray6[6] = d13;
                objectArray6[5] = n12;
                objectArray6[4] = d14;
                objectArray6[3] = d15;
                objectArray6[2] = l17;
                objectArray6[1] = d11;
                objectArray6[0] = d12;
                qj_2.o(objectArray6);
            }
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l10;
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = l10;
            Object[] objectArray9 = new Object[2];
            objectArray9[1] = this.a;
            objectArray9[0] = l14;
            Object[] objectArray10 = new Object[5];
            objectArray10[4] = l13;
            objectArray10[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l15);
            objectArray10[2] = this.c + hS.a * 6.0;
            objectArray10[1] = this.b + this.d * 0.5 - q6.a(objectArray8).f(objectArray9) * 0.5;
            objectArray10[0] = this.a;
            q6.a(objectArray7).j(objectArray10);
        }
        for (he_ he_2 : this.g) {
            Object[] objectArray11 = new Object[5];
            objectArray11[4] = Float.valueOf(f);
            objectArray11[3] = n;
            objectArray11[2] = n10;
            objectArray11[1] = guiGraphicsExtractor;
            objectArray11[0] = l;
            he_2.a(objectArray11);
            if (callSite != false) return;
        }
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l12;
        qj_.d(objectArray12);
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l10;
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l11;
        q6.a(objectArray13).n(objectArray14);
    }

    // removed duplicate method

    @Override
    public void b(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        double d9 = (Double)objectArray[2];
        long l10 = l ^ 0L;
        CallSite callSite = StringDecryptor.a("r", (long)-8366269615510430830L, (long)l);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = d9;
        objectArray2[1] = l10;
        objectArray2[0] = d;
        super.b(objectArray2);
        double d10 = this.d - this.i * 2.0;
        CallSite callSite2 = callSite;
        double d11 = this.c + this.i + this.j;
        for (int i = 0; i < this.g.size(); ++i) {
            he_ he_2 = (he_)this.g.get(i);
            he_2.c = this.b + this.i;
            he_2.d = d11 + (this.j + this.i) * (double)i;
            he_2.e = d10;
            he_2.f = this.j;
            if (callSite2 == false) continue;
        }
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

