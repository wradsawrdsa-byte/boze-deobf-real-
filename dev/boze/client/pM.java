/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.gT;
import dev.boze.client.n2;
import dev.boze.client.qk_;
import dev.boze.client.qq_;
import dev.boze.client.qr_;
import dev.boze.client.qt_;
import dev.boze.client.qv_;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import net.minecraft.util.Mth;
import org.joml.Vector3d;

public class pM {
    public final List a;
    private final List b;
    public int c;
    public final n2 d;
    private static final long e = 79763216592909L;

    public pM(n2 n22) {
        n2 n23 = n22;
        Objects.requireNonNull(n23);
        this.d = n23;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = -1;
    }

    public void a(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            l = e ^ l;
            Iterator iterator = this.a.iterator();
            CallSite callSite = StringDecryptor.a("r", (long)-1357194279189748047L, (long)l);
            block2: while (iterator.hasNext()) {
                Vector3d vector3d = (Vector3d)iterator.next();
                this.d.F.a(new Object[]{vector3d});
                do {
                    CallSite callSite2 = callSite;
                    if (l >= 0L) {
                        if (callSite2 == false) break block6;
                        callSite2 = callSite;
                    }
                    if (callSite2 != false) continue block2;
                } while (l <= 0L);
                break;
            }
            this.a.clear();
            this.b.clear();
            this.c = -1;
        }
    }

    private void b(Object[] objectArray) {
        Vector3d vector3d = (Vector3d)objectArray[0];
        this.a.add(vector3d);
        this.b.add(System.currentTimeMillis());
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        int n;
        gT gT2 = (gT)objectArray[0];
        qv_ qv_2 = (qv_)objectArray[1];
        boolean bl = (Boolean)objectArray[2];
        long l = (Long)objectArray[3];
        long l10 = l = e ^ l;
        long l11 = l10 ^ 0x1FC4AA77A402L;
        long l12 = l10 ^ 0x47E5B3FA0249L;
        long l13 = l10 ^ 0x52357729EA13L;
        long l14 = l10 ^ 0x4F80E7B9E7EBL;
        long l15 = l10 ^ 0x73CA3FF8ED4BL;
        CallSite callSite = StringDecryptor.a("r", (long)3769700636011096076L, (long)l);
        int n10 = this.a.size();
        if (callSite == false) {
            if (n10 == 0) {
                return;
            }
            n10 = n = 1;
        }
        while (n < this.a.size()) {
            CallSite callSite2;
            block55: {
                block56: {
                    block48: {
                        float f;
                        float f5;
                        block53: {
                            block54: {
                                block52: {
                                    block47: {
                                        block43: {
                                            int n11;
                                            block49: {
                                                Object object;
                                                int n12;
                                                block50: {
                                                    block51: {
                                                        block42: {
                                                            float f10;
                                                            block44: {
                                                                float f11;
                                                                float f12;
                                                                block45: {
                                                                    block46: {
                                                                        f5 = 0.0f;
                                                                        f = 0.0f;
                                                                        n11 = this.c;
                                                                        if (l <= 0L) break block49;
                                                                        n12 = -1;
                                                                        if (callSite != false) break block50;
                                                                        try {
                                                                            if (n11 == n12) break block42;
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw matchException;
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw matchException;
                                                                        }
                                                                        int n13 = this.b.size();
                                                                        if (n13 <= n) break block43;
                                                                        f10 = (float)(System.currentTimeMillis() - (Long)this.b.get(n - 1)) / (this.d.B.a(new Object[0]).floatValue() * 1000.0f);
                                                                        if (l <= 0L) break block44;
                                                                        f12 = 1.0f;
                                                                        if (l <= 0L) break block45;
                                                                        if (!(f10 > f12)) break block46;
                                                                        this.a.remove(n - 1);
                                                                        this.b.remove(n - 1);
                                                                        break block48;
                                                                    }
                                                                    f5 = Mth.clamp((float)(System.currentTimeMillis() - (Long)this.b.get(n - 1)) / (this.d.B.a(new Object[0]).floatValue() * 1000.0f), 0.0f, 1.0f);
                                                                    f11 = System.currentTimeMillis() - (Long)this.b.get(n);
                                                                    f12 = this.d.B.a(new Object[0]).floatValue() * 1000.0f;
                                                                }
                                                                f10 = Mth.clamp((float)(f11 / f12), 0.0f, 1.0f);
                                                            }
                                                            f = f10;
                                                            object = callSite;
                                                            if (l <= 0L) break block51;
                                                            if (object == 0) break block43;
                                                        }
                                                        object = n;
                                                    }
                                                    n12 = 1;
                                                }
                                                f5 = (float)(object - n12) / (float)this.a.size();
                                                n11 = n;
                                            }
                                            f = (float)n11 / (float)this.a.size();
                                        }
                                        if (!bl) break block52;
                                        qq_ qq_2 = qv_2.b;
                                        callSite2 = callSite;
                                        if (l < 0L) break block53;
                                        if (callSite2 != false) break block54;
                                        if (!(qq_2 instanceof qr_)) break block52;
                                        qr_ qr_2 = (qr_)qq_2;
                                        float f13 = f5 * qr_2.g * 2.5f % 1.0f;
                                        float f14 = f * qr_2.g * 2.5f % 1.0f;
                                        Object[] objectArray2 = new Object[2];
                                        objectArray2[1] = l15;
                                        objectArray2[0] = Float.valueOf(f13);
                                        qt_ qt_2 = qr_2.b(objectArray2);
                                        Object[] objectArray3 = new Object[2];
                                        objectArray3[1] = l15;
                                        objectArray3[0] = Float.valueOf(f14);
                                        qt_ qt_3 = qr_2.b(objectArray3);
                                        Object[] objectArray4 = new Object[1];
                                        objectArray4[0] = l12;
                                        this.d.H.a(objectArray4);
                                        Object[] objectArray5 = new Object[1];
                                        objectArray5[0] = l13;
                                        this.d.H.b.h(objectArray5);
                                        qk_ qk_2 = this.d.H;
                                        Object[] objectArray6 = new Object[12];
                                        objectArray6[11] = Float.valueOf(qv_2.c);
                                        objectArray6[10] = Float.valueOf(qv_2.c);
                                        objectArray6[9] = qt_3;
                                        objectArray6[8] = qt_2;
                                        objectArray6[7] = ((Vector3d)this.a.get((int)n)).z;
                                        objectArray6[6] = ((Vector3d)this.a.get((int)n)).y;
                                        objectArray6[5] = ((Vector3d)this.a.get((int)n)).x;
                                        objectArray6[4] = l14;
                                        objectArray6[3] = ((Vector3d)this.a.get((int)(n - 1))).z;
                                        objectArray6[2] = ((Vector3d)this.a.get((int)(n - 1))).y;
                                        objectArray6[1] = ((Vector3d)this.a.get((int)(n - 1))).x;
                                        Object[] objectArray7 = objectArray6;
                                        objectArray6[0] = this.d.H.b;
                                        if (l > 0L) {
                                            qk_2.w(objectArray7);
                                            qk_2 = this.d.I;
                                            if (callSite == false) {
                                                try {
                                                    if (qk_2 == null) break block47;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                Object[] objectArray8 = new Object[1];
                                                objectArray8[0] = l12;
                                                this.d.I.a(objectArray8);
                                                Object[] objectArray9 = new Object[1];
                                                objectArray9[0] = l13;
                                                this.d.I.b.h(objectArray9);
                                                qk_2 = this.d.I;
                                            }
                                            Object[] objectArray10 = new Object[12];
                                            objectArray10[11] = Float.valueOf(qv_2.c);
                                            objectArray10[10] = Float.valueOf(qv_2.c);
                                            objectArray10[9] = qt_3;
                                            objectArray10[8] = qt_2;
                                            objectArray10[7] = ((Vector3d)this.a.get((int)n)).z;
                                            objectArray10[6] = ((Vector3d)this.a.get((int)n)).y;
                                            objectArray10[5] = ((Vector3d)this.a.get((int)n)).x;
                                            objectArray10[4] = l14;
                                            objectArray10[3] = ((Vector3d)this.a.get((int)(n - 1))).z;
                                            objectArray10[2] = ((Vector3d)this.a.get((int)(n - 1))).y;
                                            objectArray10[1] = ((Vector3d)this.a.get((int)(n - 1))).x;
                                            objectArray7 = objectArray10;
                                            objectArray10[0] = this.d.I.b;
                                        }
                                        qk_2.w(objectArray7);
                                    }
                                    if (l <= 0L) break block54;
                                    if (callSite == false) break block48;
                                }
                                Object[] objectArray11 = new Object[10];
                                objectArray11[9] = Float.valueOf(1.0f - f);
                                objectArray11[8] = Float.valueOf(1.0f - f5);
                                objectArray11[7] = qv_2.b;
                                objectArray11[6] = ((Vector3d)this.a.get((int)n)).z;
                                objectArray11[5] = l11;
                                objectArray11[4] = ((Vector3d)this.a.get((int)n)).y;
                                objectArray11[3] = ((Vector3d)this.a.get((int)n)).x;
                                objectArray11[2] = ((Vector3d)this.a.get((int)(n - 1))).z;
                                objectArray11[1] = ((Vector3d)this.a.get((int)(n - 1))).y;
                                objectArray11[0] = ((Vector3d)this.a.get((int)(n - 1))).x;
                                this.d.H.p(objectArray11);
                            }
                            callSite2 = callSite;
                        }
                        if (l < 0L) break block55;
                        if (callSite2 != false) break block56;
                        try {
                            if (this.d.I == null) break block48;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray12 = new Object[10];
                        objectArray12[9] = Float.valueOf(1.0f - f);
                        objectArray12[8] = Float.valueOf(1.0f - f5);
                        objectArray12[7] = qv_2.b;
                        objectArray12[6] = ((Vector3d)this.a.get((int)n)).z;
                        objectArray12[5] = l11;
                        objectArray12[4] = ((Vector3d)this.a.get((int)n)).y;
                        objectArray12[3] = ((Vector3d)this.a.get((int)n)).x;
                        objectArray12[2] = ((Vector3d)this.a.get((int)(n - 1))).z;
                        objectArray12[1] = ((Vector3d)this.a.get((int)(n - 1))).y;
                        objectArray12[0] = ((Vector3d)this.a.get((int)(n - 1))).x;
                        this.d.I.p(objectArray12);
                    }
                    ++n;
                }
                callSite2 = callSite;
            }
            if (callSite2 == false) continue;
        }
    }
}

