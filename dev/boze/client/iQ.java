/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.dv_;
import dev.boze.client.i4;
import dev.boze.client.iK;
import dev.boze.client.iN;
import dev.boze.client.iU;
import dev.boze.client.i__;
import dev.boze.client.iz_;
import dev.boze.client.jg_;
import dev.boze.client.jh_;
import dev.boze.client.jj_;
import dev.boze.client.k5;
import dev.boze.client.qq_;
import dev.boze.client.qr_;
import dev.boze.client.qs_;
import dev.boze.client.qt_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class iQ
extends iK {
    private final HashMap r;
    private static final long s = 113041025357135L;

    public iQ(String string, HashMap hashMap, long l) {
        long l10 = (l = s ^ l) ^ 0x6D20D6D7C370L;
        super(l10, string, i__.TextAddClose, 0.125, 0.4);
        this.r = hashMap;
    }

    private List a(Object[] objectArray) {
        return this.r.keySet().stream().sorted().collect(Collectors.toList());
    }

    // removed duplicate method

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
        long l11 = l10 ^ 0x13A882999587L;
        long l12 = l10 ^ 0x1E43821EE14L;
        long l13 = l10 ^ 0x3E6046D45C80L;
        long l14 = l10 ^ 0x5A5F8A4B74C2L;
        String string = (String)this.a(new Object[0]).get(n);
        qq_ qq_2 = (qq_)this.r.get(string);
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = false;
        objectArray2[4] = d11;
        objectArray2[3] = l14;
        objectArray2[2] = d10;
        objectArray2[1] = d9;
        objectArray2[0] = d;
        jg_.c(objectArray2);
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = l13;
        objectArray3[3] = qq_2;
        objectArray3[2] = d11;
        objectArray3[1] = d9;
        objectArray3[0] = d;
        jg_.a(objectArray3);
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = l11;
        objectArray4[3] = d11;
        objectArray4[2] = d9;
        objectArray4[1] = d;
        objectArray4[0] = string + " [" + qq_2.a(new Object[0]) + "]";
        jg_.b(objectArray4);
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = d11;
        objectArray5[0] = d9;
        double d12 = jj_.d(objectArray5);
        Object[] objectArray6 = new Object[5];
        objectArray6[4] = l12;
        objectArray6[3] = new dv_[]{dv_.DELETE, dv_.DUPLICATE, dv_.EDIT};
        objectArray6[2] = d12;
        objectArray6[1] = d10;
        objectArray6[0] = d;
        jh_.b(objectArray6);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] objectArray) {
        qq_ qq_2;
        String string;
        long l;
        long l10;
        long l11;
        block40: {
            int n = (Integer)objectArray[0];
            long l12 = (Long)objectArray[1];
            ((Integer)objectArray[2]).intValue();
            double d = (Double)objectArray[3];
            double d9 = (Double)objectArray[4];
            double d10 = (Double)objectArray[5];
            double d11 = (Double)objectArray[6];
            double d12 = (Double)objectArray[7];
            double d13 = (Double)objectArray[8];
            long l13 = l12;
            long l14 = l13 ^ 0x56240BE577C1L;
            long l15 = l13 ^ 0x4C66FC6336A7L;
            int n10 = (int)(l15 >>> 48);
            int n11 = (int)(l15 << 16 >>> 32);
            int n12 = (int)(l15 << 48 >>> 48);
            long l16 = l13 ^ 0x303752F3F2D1L;
            l11 = l13 ^ 0x1EA249E0B7C5L;
            long l17 = l13 ^ 0x5A8F45B47FD3L;
            l10 = l13 ^ 0x1B20C27CB5E2L;
            l = l13 ^ 0x314C6E5AA63FL;
            long l18 = l13 ^ 0x30CF5D87117CL;
            long l19 = l13 ^ 0x4D5D576057BFL;
            string = (String)this.a(new Object[0]).get(n);
            CallSite callSite = StringDecryptor.a("r", (long)-923516956716620968L, (long)l12);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = d11;
            objectArray2[0] = d9;
            double d14 = jj_.d(objectArray2);
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = 0;
            objectArray3[2] = d10;
            objectArray3[1] = d;
            objectArray3[0] = l16;
            Object[] objectArray4 = new Object[5];
            objectArray4[4] = d14;
            objectArray4[3] = jj_.c(objectArray3);
            objectArray4[2] = d13;
            objectArray4[1] = l19;
            objectArray4[0] = d12;
            if (jj_.b(objectArray4)) {
                qq_ qq_3 = (qq_)this.r.get(string);
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l17;
                qq_3.c(objectArray5);
                HashMap hashMap = k5.x.y;
                synchronized (hashMap) {
                    k5.x.y.remove(string);
                    return true;
                }
            }
            Object[] objectArray6 = new Object[4];
            objectArray6[3] = 1;
            objectArray6[2] = d10;
            objectArray6[1] = d;
            objectArray6[0] = l16;
            Object[] objectArray7 = new Object[5];
            objectArray7[4] = d14;
            objectArray7[3] = jj_.c(objectArray6);
            objectArray7[2] = d13;
            objectArray7[1] = l19;
            objectArray7[0] = d12;
            if (jj_.b(objectArray7)) {
                HashMap hashMap;
                Object object = this.p;
                if (this.p.isEmpty()) {
                    object = string + "_";
                    hashMap = k5.x.y;
                    synchronized (hashMap) {
                        while (k5.x.y.containsKey(object)) {
                            object = (String)object + "_";
                        }
                    }
                }
                hashMap = k5.x.y;
                synchronized (hashMap) {
                    if (!k5.x.y.containsKey(object)) {
                        qq_ qq_4;
                        qq_ qq_5 = (qq_)this.r.get(string);
                        if (qq_5 instanceof qt_) {
                            qq_4 = ((qt_)qq_5).c(new Object[0]);
                        } else if (qq_5 instanceof qr_) {
                            Object[] objectArray8 = new Object[1];
                            objectArray8[0] = l14;
                            qq_4 = ((qr_)qq_5).b(objectArray8);
                        } else {
                            if (!(qq_5 instanceof qs_)) {
                                this.p = "";
                                return true;
                            }
                            Object[] objectArray9 = new Object[2];
                            objectArray9[1] = object;
                            objectArray9[0] = l18;
                            qq_4 = ((qs_)qq_5).b(objectArray9);
                        }
                        k5.x.y.put(object, qq_4);
                        jj_.a(new Object[0]);
                    }
                }
                this.p = "";
                return true;
            }
            Object[] objectArray10 = new Object[4];
            objectArray10[3] = 2;
            objectArray10[2] = d10;
            objectArray10[1] = d;
            objectArray10[0] = l16;
            Object[] objectArray11 = new Object[5];
            objectArray11[4] = d14;
            objectArray11[3] = jj_.c(objectArray10);
            objectArray11[2] = d13;
            objectArray11[1] = l19;
            objectArray11[0] = d12;
            if (!jj_.b(objectArray11)) return false;
            qq_2 = (qq_)this.r.get(string);
            try {
                if (!(qq_2 instanceof qt_)) break block40;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray12 = new Object[3];
            objectArray12[2] = new i4((char)n10, string, n11, (short)n12, (qt_)qq_2, this);
            objectArray12[1] = this;
            objectArray12[0] = l10;
            wo.j.b(objectArray12);
            return true;
        }
        if (qq_2 instanceof qr_) {
            Object[] objectArray13 = new Object[3];
            objectArray13[2] = new iN(l, string, (qr_)qq_2, this);
            objectArray13[1] = this;
            objectArray13[0] = l10;
            wo.j.b(objectArray13);
            return true;
        }
        if (!(qq_2 instanceof qs_)) return true;
        Object[] objectArray14 = new Object[3];
        objectArray14[2] = new iU(string, (qs_)qq_2, l11, this);
        objectArray14[1] = this;
        objectArray14[0] = l10;
        wo.j.b(objectArray14);
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void r(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x7D7B490779B0L;
        long l12 = l10 ^ 0xE1440488D7DL;
        HashMap hashMap = k5.x.y;
        synchronized (hashMap) {
            CallSite callSite = StringDecryptor.a("r", (long)4574923172870156042L, (long)l);
            if (callSite != false) return;
            if (this.p.isEmpty()) return;
            if (k5.x.y.containsKey(this.p)) return;
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = new iz_(l12, this, this.p);
            objectArray2[1] = this;
            objectArray2[0] = l11;
            wo.j.b(objectArray2);
            this.p = "";
            return;
        }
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

