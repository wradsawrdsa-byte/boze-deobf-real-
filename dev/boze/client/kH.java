/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.kt_;
import java.lang.invoke.CallSite;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;

public class kH
extends kt_ {
    public static final kH Q;
    private final DecimalFormat R;
    private static final long S;
    private static final Map W;

    public kH() {
        long l = S ^ 0x164C16FB0DDEL;
        long l10 = l ^ 0x1CC820C33032L;
        long l11 = l10 >>> 16;
        int n = (int)(l10 << 48 >>> 48);
        super(l11, "Yaw", "Shows your current yaw", (char)n);
        this.R = new DecimalFormat("#.#");
    }

    @Override
    public String d(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kH.d>";
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String e(Object[] objectArray) {
        Object object;
        block12: {
            float f;
            block13: {
                float f5;
                block9: {
                    float f10;
                    block10: {
                        float f11;
                        long l;
                        block11: {
                            l = (Long)objectArray[0];
                            f = kH.l.player.getYRot() % 360.0f;
                            CallSite callSite = StringDecryptor.a("r", (long)7837117928830858950L, (long)l);
                            float f12 = f - 180.0f;
                            f10 = f12 == 0.0f ? 0 : (f12 > 0.0f ? 1 : -1);
                            if (l < 0L || callSite == null) break block10;
                            if (f10 <= 0) break block11;
                            f -= 360.0f;
                            object = callSite;
                            if (l < 0L) break block12;
                            if (object != null) break block13;
                        }
                        try {
                            f5 = f;
                            if (l < 0L) break block9;
                            f11 = -180.0f;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        float f13 = f5 - f11;
                        f10 = f13 == 0.0f ? 0 : (f13 < 0.0f ? -1 : 1);
                    }
                    if (f10 >= 0) break block13;
                    f5 = f + 360.0f;
                }
                f = f5;
            }
            object = this.R.format(f);
        }
        return object;
    }

    static {
        S = 12999948440869L;
        W = new HashMap(13);
        Q = new kH();
    }

    private static String d(byte[] byArray) {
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

