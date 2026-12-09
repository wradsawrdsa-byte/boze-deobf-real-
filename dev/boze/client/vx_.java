/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.hc_;
import java.util.Locale;
import net.minecraft.util.Mth;

public record vx_(double an, double ao) {
    private static final long a = 22102719727841L;

    public vx_ {
        d = Mth.wrapDegrees(d);
        d9 = Mth.clamp(d9, -90.0, 90.0);
    }

    public hc_ a() {
        return new hc_((float)this.an, (float)this.ao);
    }

    public double a(vx_ vx_2) {
        double d = Mth.wrapDegrees(vx_2.an - this.an);
        double d9 = vx_2.ao - this.ao;
        return Math.sqrt(d * d + d9 * d9);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public vx_ a(vx_ vx_2, double d) {
        vx_ vx_3;
        block8: {
            block9: {
                long l = a ^ 0x4BA26ADF10C7L;
                boolean bl = vx_.c();
                try {
                    if (d <= 0.0) return this;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        try {
                            throw new RuntimeException(matchException2);
                        }
                        catch (MatchException matchException3) {
                            throw new RuntimeException(matchException3);
                        }
                    }
                }
                {
                    vx_3 = vx_2;
                    if (bl) break block8;
                    if (vx_3 != null) break block9;
                    return this;
                }
            }
            vx_3 = this;
        }
        double d9 = Mth.wrapDegrees(vx_3.an - vx_2.an);
        double d10 = this.ao - vx_2.ao;
        float f = (float)vx_2.an + (float)((double)Math.round(d9 / d) * d);
        float f5 = (float)vx_2.ao + (float)((double)Math.round(d10 / d) * d);
        return new vx_(f, f5);
    }

    @Override
    public String toString() {
        return String.format(Locale.ROOT, "%.2f/%.2f", this.an, this.ao);
    }

    static {
        long l = a ^ 0x195EE7B7F5D9L;
        if (!vx_.b()) {
            vx_.b((boolean)true);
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

