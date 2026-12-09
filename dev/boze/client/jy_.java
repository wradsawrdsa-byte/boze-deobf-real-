/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.internal.interfaces.IColors;
import dev.boze.api.render.ClientColor;
import dev.boze.client.ModuleRegistry;
import dev.boze.client.StringDecryptor;
import dev.boze.client.eg_;
import dev.boze.client.k5;
import dev.boze.client.qq_;
import dev.boze.client.qr_;
import dev.boze.client.qs_;
import dev.boze.client.qt_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class jy_
implements IColors {
    private static final AtomicInteger a;
    private static final long b;
    private static final Map e;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public ClientColor getColor(String string) {
        String string2;
        long l;
        block9: {
            long l10 = b ^ 0x55215DEA82AFL;
            l = l10 ^ 0x2C25E01A8B65L;
            String[] stringArray = ModuleRegistry.b();
            try {
                string2 = string;
                if (stringArray == null) break block9;
                if (string2 == null) return null;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw jy_.a((IllegalArgumentException)illegalArgumentException);
            }
            string2 = string;
        }
        try {
            if (string2.isEmpty()) {
                return null;
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw jy_.a((IllegalArgumentException)illegalArgumentException);
        }
        HashMap hashMap = k5.x.y;
        synchronized (hashMap) {
            qq_ qq_2 = (qq_)k5.x.y.get(string);
            if (qq_2 == null) {
                return null;
            }
            return new eg_(string, qq_2, l);
        }
    }

    @Override
    public ClientColor staticColor(String string, int n, int n10, int n11) {
        long l = b ^ 0x10D9F042ED3EL;
        long l10 = l ^ 0x317619391150L;
        try {
            if (string == null) {
                throw new IllegalArgumentException("Static color name cannot be null");
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw jy_.a((IllegalArgumentException)illegalArgumentException);
        }
        qt_ qt_2 = new qt_(n, n10, n11);
        Object[] objectArray = new Object[3];
        objectArray[2] = qt_2;
        objectArray[1] = string;
        objectArray[0] = l10;
        return this.a(objectArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public ClientColor changingColor(String string, boolean bl, boolean bl2, float f, int[] nArray) {
        int[] nArray2;
        String[] stringArray;
        long l;
        long l10;
        block9: {
            long l11;
            long l12 = l11 = b ^ 0x17988D9D3030L;
            l10 = l12 ^ 0x363764E6CC5EL;
            l = l12 ^ 0x7E4BD8E202BAL;
            stringArray = ModuleRegistry.b();
            try {
                if (string == null) {
                    throw new IllegalArgumentException("Changing color name cannot be null");
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw jy_.a((IllegalArgumentException)illegalArgumentException);
            }
            try {
                nArray2 = nArray;
                if (stringArray == null) break block9;
                if (nArray2 == null) throw new IllegalArgumentException("Changing colors require at least two entries");
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw jy_.a((IllegalArgumentException)illegalArgumentException);
            }
            nArray2 = nArray;
        }
        try {
            if (nArray2.length < 2) {
                throw new IllegalArgumentException("Changing colors require at least two entries");
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw jy_.a((IllegalArgumentException)illegalArgumentException);
        }
        qr_ qr_2 = new qr_();
        qr_2.e = bl;
        qr_2.f = bl2;
        qr_2.g = f;
        for (int n : nArray) {
            qr_2.d.add(new qt_(l, n));
            if (stringArray != null) continue;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = qr_2;
        objectArray[1] = string;
        objectArray[0] = l10;
        return this.a(objectArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public ClientColor gradientColor(String string, boolean bl, boolean bl2, float f, float f5, float f10, int[] nArray) {
        int[] nArray2;
        String[] stringArray;
        long l;
        long l10;
        long l11;
        long l12;
        block9: {
            long l13;
            long l14 = l13 = b ^ 0x6817D1B93984L;
            l12 = l14 ^ 0x3CA68E308473L;
            l11 = l14 ^ 0x6E6556A25026L;
            l10 = l14 ^ 0x49B838C2C5EAL;
            l = l14 ^ 0x1C484C60B0EL;
            stringArray = ModuleRegistry.b();
            try {
                if (string == null) {
                    throw new IllegalArgumentException("Gradient color name cannot be null");
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw jy_.a((IllegalArgumentException)illegalArgumentException);
            }
            try {
                nArray2 = nArray;
                if (stringArray == null) break block9;
                if (nArray2 == null) throw new IllegalArgumentException("Gradient colors require at least two entries");
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw jy_.a((IllegalArgumentException)illegalArgumentException);
            }
            nArray2 = nArray;
        }
        try {
            if (nArray2.length < 2) {
                throw new IllegalArgumentException("Gradient colors require at least two entries");
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw jy_.a((IllegalArgumentException)illegalArgumentException);
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l12;
        objectArray[0] = string;
        String string2 = this.a(objectArray);
        qs_ qs_2 = new qs_(string2);
        qs_2.g = bl;
        qs_2.h = bl2;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l11;
        objectArray2[0] = Float.valueOf(f);
        qs_2.i = this.a(objectArray2);
        qs_2.k = f5;
        qs_2.l = f10;
        for (int n : nArray) {
            qs_2.e.add(new qt_(l, n));
            if (stringArray != null) continue;
        }
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = qs_2;
        objectArray3[1] = string2;
        objectArray3[0] = l10;
        return this.a(objectArray3);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public ClientColor registerColor(String string, ClientColor clientColor) {
        long l;
        long l10;
        block13: {
            String string2;
            block12: {
                long l11;
                long l12 = l11 = b ^ 0xD25E0DA6260L;
                l10 = l12 ^ 0x4CED3D7EF7DBL;
                l = l12 ^ 0x74215D2A6BAAL;
                String[] stringArray = ModuleRegistry.b();
                try {
                    string2 = string;
                    if (stringArray == null) break block12;
                    if (string2 == null) throw new IllegalArgumentException("Color registration requires a name and color");
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw jy_.a((IllegalArgumentException)illegalArgumentException);
                }
                string2 = string;
            }
            if (string2.isEmpty()) throw new IllegalArgumentException("Color registration requires a name and color");
            {
                if (true) { // pseudo catch (IllegalArgumentException illegalArgumentException)
                    throw jy_.a((IllegalArgumentException)illegalArgumentException);
                }
            }
            try {
                if (clientColor != null) break block13;
                throw new IllegalArgumentException("Color registration requires a name and color");
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw jy_.a((IllegalArgumentException)illegalArgumentException);
            }
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = clientColor;
        qq_ qq_2 = this.a(objectArray);
        try {
            if (qq_2 == null) {
                throw new IllegalArgumentException("Supplied color must unwrap to a BaseColor");
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw jy_.a((IllegalArgumentException)illegalArgumentException);
        }
        HashMap hashMap = k5.x.y;
        synchronized (hashMap) {
            k5.x.y.put(string, qq_2);
            return new eg_(string, qq_2, l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private ClientColor a(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        String v7 = null;
        String var2_3 = null;
        Object var3_4 = null;
        long var4_2 = 0L;
        long var6_5 = 0L;
        Object var8_6 = null;
        Object var9_7 = null;
        block19: {
            var4_2 = (Long)var1_1[0];
            var2_3 = (String)var1_1[1];
            var3_4 = (qq_)var1_1[2];
            var6_5 = (var4_2 = jy_.b ^ var4_2) ^ 40255419197968L;
            var8_6 = StringDecryptor.a("r", (long)-522008049388380841L, (long)var4_2);
            try {
                v0 = var2_3;
                if (var8_6 == null) break block19;
            }
            catch (IllegalArgumentException v1) {
                try {
                    throw StringDecryptor.a("r", (Object)v1, (long)-500769408285839194L, (long)var4_2);
                }
                catch (IllegalArgumentException v2) {
                    try {
                        throw StringDecryptor.a("r", (Object)v2, (long)-500769408285839194L, (long)var4_2);
                    }
                    catch (IllegalArgumentException v3) {
                        try {
                            throw StringDecryptor.a("r", (Object)v3, (long)-500769408285839194L, (long)var4_2);
                        }
                        catch (IllegalArgumentException v4) {
                            try {
                                throw StringDecryptor.a("r", (Object)v4, (long)-500769408285839194L, (long)var4_2);
                            }
                            catch (IllegalArgumentException v5) {
                                try {
                                    throw StringDecryptor.a("r", (Object)v5, (long)-500769408285839194L, (long)var4_2);
                                }
                                catch (IllegalArgumentException v6) {
                                    throw StringDecryptor.a("r", (Object)v6, (long)-500769408285839194L, (long)var4_2);
                                }
                            }
                        }
                    }
                }
            }
            {
                if (v0 == null) { /* pseudo: GOTO lbl34 */ }
                if (var2_3.isEmpty()) { /* pseudo: GOTO lbl34 */ }
            }
            v7 = "_default";
            if (v7.equals(var2_3)) {
lbl34:
                // 3 sources

                v0 = "_default";
            } else {
                v0 = var2_3;
            }
        }
        var9_7 = v0;
        return new eg_(var9_7, var3_4, var6_5);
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
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        b = 136579515277236L;
        e = new HashMap(13);
        a = new AtomicInteger();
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

