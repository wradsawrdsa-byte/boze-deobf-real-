/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.DoubleOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.ds_;
import dev.boze.client.j3;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class p4
implements j3 {
    public final ModeOption a;
    public final DoubleOption b;
    public final DoubleOption c;
    public final DoubleOption d;
    public final DoubleOption e;
    private final Option[] f;
    private static final long g = 3097973805186L;
    private static final Map j = new HashMap(13);

    public p4() {
        long l = g ^ 0x60280B73D868L;
        long l10 = l ^ 0x64FBDFD1D965L;
        this.a = new ModeOption("Scaling", ds_.Const, "Scaling Mode\n - Dist: Scale based on distance\n - Const: Constant scale\n");
        this.b = new DoubleOption("Factor", 1.0, 0.1, 2.0, 0.05, "Scale factor", () -> {
            boolean bl;
            long l = g ^ 0x770F024DE539L;
            try {
                bl = this.a.a() == ds_.Dist;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.a, l10);
        this.c = new DoubleOption("Min", 0.03, 0.01, 0.1, 0.01, "Min scale", () -> {
            boolean bl;
            long l = g ^ 0xE4EA11F05E1L;
            try {
                bl = this.a.a() == ds_.Dist;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.a, l10);
        this.d = new DoubleOption("Max", 0.25, 0.1, 1.0, 0.01, "Max scale", () -> {
            boolean bl;
            long l = g ^ 0x134DC4BF7D34L;
            try {
                bl = this.a.a() == ds_.Dist;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.a, l10);
        this.e = new DoubleOption("Scale", 1.0, 0.1, 2.0, 0.05, "Scale factor", () -> {
            boolean bl;
            long l = g ^ 0x4ADB8C74BC59L;
            try {
                bl = this.a.a() == ds_.Const;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.a, l10);
        this.f = new Option[]{this.a, this.b, this.c, this.d, this.e};
    }

    @Override
    public Option[] a(Object[] objectArray) {
        return this.f;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    public double b(Object[] objectArray) {
        return this.c.a(new Object[0]);
    }

    public double c(Object[] objectArray) {
        return this.d.a(new Object[0]);
    }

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

