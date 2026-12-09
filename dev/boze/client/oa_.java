/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.f2;
import dev.boze.client.gQ;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

public class oa_
extends Module {
    public static final oa_ x;
    private final FloatOption y;
    private final BooleanOption z;
    private final FloatOption A;
    private float B;
    private double C;
    private static final long D;
    private static final Map G;

    public oa_() {
        long l;
        long l10 = l = D ^ 0x1CE0750657BBL;
        long l11 = l10 ^ 0x24E02CB84EF2L;
        int n = (int)(l11 >>> 32);
        int n10 = (int)(l11 << 32 >>> 48);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x446F278349A9L;
        super("Zoom", "Zooms in", ModuleCategory.Render, l12);
        this.y = new FloatOption("Zoom", 6.0f, 1.0f, 20.0f, 0.1f, "How much to zoom");
        this.z = new BooleanOption("ScrollZoom", true, "Zoom by scrolling");
        this.A = new FloatOption("Sensitivity", 1.0f, 0.1f, 10.0f, n, 0.1f, "Scroll sensitivity", (short)n10, this.z, n11);
        this.B = this.y.a(new Object[0]).floatValue();
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        this.C = oa_.l.options.sensitivity().get();
        this.B = this.y.a(new Object[0]).floatValue();
        oa_.l.options.sensitivity().set(this.C / Math.max((double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-351131460978754405L, (long)l) * 0.5, 1.0));
    }

    @Override
    public void l() {
        oa_.l.options.sensitivity().set(this.C);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(f2 f22) {
        block12: {
            block13: {
                long l = D ^ 0x7277CB423D67L;
                int n = di_.c();
                try {
                    if (!this.z.a().booleanValue()) break block12;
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
                            try {
                                throw new RuntimeException(matchException3);
                            }
                            catch (MatchException matchException4) {
                                throw new RuntimeException(matchException4);
                            }
                        }
                    }
                }
                {
                    if (oa_.l.gui.screen() != null) break block12;
                    this.B += (float)f22.d * 0.25f * (this.A.a(new Object[0]).floatValue() * this.B);
                    if (n == 0) break block13;
                }
                if (this.B < 1.0f) {
                    this.B = 1.0f;
                }
                oa_.l.options.sensitivity().set(this.C / Math.max((double)this.a(new Object[0]) * 0.5, 1.0));
            }
            f22.a(new Object[0]);
        }
    }

    @EventHandler
    public void a(gQ gQ2) {
        long l = D ^ 0x797BC9D98083L;
        gQ2.b /= this.a(new Object[0]);
    }

    public float a(Object[] objectArray) {
        return this.B;
    }

    static {
        D = 51986288271326L;
        G = new HashMap(13);
        x = new oa_();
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

