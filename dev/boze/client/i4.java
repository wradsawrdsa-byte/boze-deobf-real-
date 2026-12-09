/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.hA;
import dev.boze.client.hB;
import dev.boze.client.hC;
import dev.boze.client.hD;
import dev.boze.client.hE;
import dev.boze.client.hF;
import dev.boze.client.hG;
import dev.boze.client.hS;
import dev.boze.client.he_;
import dev.boze.client.hi_;
import dev.boze.client.hm_;
import dev.boze.client.hn_;
import dev.boze.client.ho_;
import dev.boze.client.hp_;
import dev.boze.client.hz_;
import dev.boze.client.iK;
import dev.boze.client.iw_;
import dev.boze.client.jf_;
import dev.boze.client.k5;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.qt_;
import dev.boze.client.qx_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class i4
extends iw_ {
    private final ArrayList g;
    private final iw_ h;
    private hF i;
    private hz_ j;
    private hB k;
    private hB m;
    private hB n;
    private hi_ o;
    private hi_ p;
    private hi_ q;
    private hi_ r;
    private static final long s = 39014545512787L;
    private static final Map v = new HashMap(13);

    public i4(String string, qt_ qt_2, iw_ iw_2, jf_ jf_2, long l) {
        long l10 = (l = s ^ l) ^ 0x1AD9DF457239L;
        super("Edit " + string, 218.0 * hS.a, 104.0 * hS.a, true);
        this.g = new ArrayList();
        this.h = iw_2;
        this.i = new hG(this, "SB", this.b + 6.0 * hS.a, this.c + 6.0 * hS.a, 100.0 * hS.a, 46.0 * hS.a, qt_2);
        this.g.add(this.i);
        this.j = new hA(this, "Hue", this.b + 6.0 * hS.a, this.c + 54.0 * hS.a, 100.0 * hS.a, l10, 18.0 * hS.a, qt_2);
        this.g.add(this.j);
        this.k = new hC(this, "Red", this.b + 112.0 * hS.a, this.c + 6.0 * hS.a, 100.0 * hS.a, 18.0 * hS.a, qt_2);
        this.g.add(this.k);
        this.m = new hD(this, "Green", this.b + 112.0 * hS.a, this.c + 30.0 * hS.a, 100.0 * hS.a, 18.0 * hS.a, qt_2);
        this.g.add(this.m);
        this.n = new hE(this, "Blue", this.b + 112.0 * hS.a, this.c + 54.0 * hS.a, 100.0 * hS.a, 18.0 * hS.a, qt_2);
        this.g.add(this.n);
        double d = 35.0 * hS.a;
        double d9 = 20.0 * hS.a;
        double d10 = d * 4.0 + 18.0 * hS.a;
        double d11 = this.b + (this.d - d10) / 2.0;
        double d12 = this.c + this.e - 26.0 * hS.a;
        this.o = new hm_(this, "Copy", d11, d12, d, d9, qt_2);
        this.g.add(this.o);
        this.p = new hn_(this, "Paste", d11 + d + 6.0 * hS.a, d12, d, d9, qt_2);
        this.g.add(this.p);
        this.q = new ho_(this, "Cancel", d11 + d * 2.0 + 12.0 * hS.a, d12, d, d9);
        this.g.add(this.q);
        this.r = new hp_(this, "Save", d11 + d * 3.0 + 18.0 * hS.a, d12, d, d9, jf_2, qt_2);
        this.g.add(this.r);
    }

    @Override
    public void b(Object[] objectArray) {
        block2: {
            hF hF2;
            block3: {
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
                CallSite callSite2 = callSite;
                try {
                    hF2 = this.i;
                    if (callSite2 != false) break block2;
                    if (hF2 != null) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw StringDecryptor.a("r", (Object)numberFormatException, (long)-8497377178841455514L, (long)l);
                }
                return;
            }
            this.i.c = this.b + 6.0 * hS.a;
            hF2 = this.i;
        }
        hF2.d = this.c + 6.0 * hS.a;
        this.j.c = this.b + 6.0 * hS.a;
        this.j.d = this.c + 54.0 * hS.a;
        this.k.c = this.b + 112.0 * hS.a;
        this.k.d = this.c + 6.0 * hS.a;
        this.m.c = this.b + 112.0 * hS.a;
        this.m.d = this.c + 30.0 * hS.a;
        this.n.c = this.b + 112.0 * hS.a;
        this.n.d = this.c + 54.0 * hS.a;
        double d = 35.0 * hS.a;
        double d10 = d * 4.0 + 18.0 * hS.a;
        double d11 = this.b + (this.d - d10) / 2.0;
        double d12 = this.c + this.e - 26.0 * hS.a;
        this.o.c = d11;
        this.o.d = d12;
        this.p.c = d11 + d + 6.0 * hS.a;
        this.p.d = d12;
        this.q.c = d11 + d * 2.0 + 12.0 * hS.a;
        this.q.d = d12;
        this.r.c = d11 + d * 3.0 + 18.0 * hS.a;
        this.r.d = d12;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static qt_ a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = s ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-7839892132012604604L, (long)l);
        try {
            int n;
            block10: {
                block8: {
                    block9: {
                        try {
                            n = string.startsWith("#");
                            if (callSite != false) break block8;
                            if (n == 0) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw StringDecryptor.a("r", (Object)numberFormatException, (long)-7870794876353381200L, (long)l);
                        }
                        string = string.substring(1);
                    }
                    n = string.length();
                }
                if (callSite != false) break block10;
                {
                    if (true) { // pseudo catch (NumberFormatException numberFormatException)
                        throw StringDecryptor.a("r", (Object)numberFormatException, (long)-7870794876353381200L, (long)l);
                    }
                }
                try {
                    if (n != 6) return null;
                    n = Integer.parseInt(string.substring(0, 2), 16);
                }
                catch (NumberFormatException numberFormatException) {
                    throw StringDecryptor.a("r", (Object)numberFormatException, (long)-7870794876353381200L, (long)l);
                }
            }
            int n10 = n;
            int n11 = Integer.parseInt(string.substring(2, 4), 16);
            int n12 = Integer.parseInt(string.substring(4, 6), 16);
            return new qt_(n10, n11, n12);
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        return null;
    }

    public i4(char c, String string, int n, short s, qt_ qt_3, iw_ iw_2) {
        long l = ((long)c << 48 | (long)n << 32 >>> 16 | (long)s << 48 >>> 48) ^ i4.s;
        long l10 = l ^ 0x455690AE105AL;
        String string2 = string;
        iw_ iw_3 = iw_2;
        this(string, qt_3, iw_2, qt_2 -> {
            block6: {
                iw_ iw_3;
                block5: {
                    long l = s ^ 0x51CC50424824L;
                    boolean bl = iK.c();
                    try {
                        iw_3 = iw_3;
                        if (!bl) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        try {
                            throw i4.a((NumberFormatException)numberFormatException);
                        }
                        catch (NumberFormatException numberFormatException2) {
                            throw i4.a((NumberFormatException)numberFormatException2);
                        }
                    }
                    {
                        if (!(iw_3 instanceof iK)) break block6;
                    }
                    iw_3 = iw_3;
                }
                iK iK2 = (iK)iw_3;
                qt_ qt_3 = qt_2;
                String string2 = string2;
                iK2.g(new Object[]{() -> {
                    HashMap hashMap = k5.x.y;
                    synchronized (hashMap) {
                        k5.x.y.put(string2, qt_3);
                    }
                }});
            }
        }, l10);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    @Override
    // removed duplicate method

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

