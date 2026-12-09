/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.DoubleOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.f7;
import dev.boze.client.gE;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.nL;
import dev.boze.client.r1;
import dev.boze.client.rE;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

public class lT
extends Module {
    public static final lT x;
    private final rE y;
    private final DoubleOption z;
    private final rE A;
    private int B;
    private long C;
    private static final long D;
    private static final Map G;

    public lT() {
        long l = D ^ 0x58CF460320DDL;
        long l10 = l ^ 0x6450EB11D77BL;
        super("AutoBlock", "Automatically right clicks after attacking an entity\nFor 1.8 sword blocking (via ViaVersion/etc.) - NOT 1.9+ shield blocking\n", ModuleCategory.Legit, l10);
        this.y = new rE("Delay", new int[]{0, 2}, 0, 20, 1, "Tick delay between attacking an entity and the right click");
        this.z = new DoubleOption("Chance", 1.0, 0.0, 1.0, 0.01, "Probability to right click after attacking");
        this.A = new rE("MaxCPS", new int[]{6, 10}, 1, 20, 1, "Max right clicks per second, caps the rate even if Chance is 1.0");
        this.B = -1;
        this.C = 0L;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.B = -1;
        this.C = 0L;
    }

    @Override
    public void l() {
        this.B = -1;
    }

    /*
     * Unable to fully structure code
     */
    @EventHandler
    public void a(f7 var1_1) {
        long v0 = 0L;
        long v1 = 0L;
        Object[] v2 = new Object[0];
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object[] v7 = new Object[0];
        Object v8 = null;
        Object v9 = null;
        Object var10_8 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        Object var5_4 = null;
        Object var6_5 = null;
        long var7_6 = 0L;
        Object var9_7 = null;
        block16: {
            block15: {
                block14: {
                    block13: {
                        v0 = var2_2 = lT.D ^ 57690506206412L;
                        v1 = v0 ^ 83541884008978L;
                        var4_3 = (int)(v1 >>> 48);
                        var5_4 = (int)(v1 << 16 >>> 48);
                        var6_5 = (int)(v1 << 32 >>> 32);
                        var7_6 = v0 ^ 38954833733310L;
                        var9_7 = nL.m();
                        try {
                            v2 = new Object[1];
                            v2[0] = var7_6;
                            if (r1.a(v2)) break block13;
                        }
                        catch (MatchException v3) {
                            throw new RuntimeException(v3);
                        }
                        return;
                    }
                    try {
                        if (!var1_1.a(new Object[0])) break block14;
                    }
                    catch (MatchException v4) {
                        throw new RuntimeException(v4);
                    }
                    return;
                }
                try {
                    if (!(Math.random() > this.z.a(new Object[0]))) break block15;
                }
                catch (MatchException v5) {
                    throw new RuntimeException(v5);
                }
                return;
            }
            var10_8 = this.y.g(new Object[0]);
            try {
                try {
                    if (var10_8 <= 0) {
                    }
                    // pseudo: GOTO lbl66
                }
                catch (MatchException v6) {
                    throw new RuntimeException(v6);
                }
                v7 = new Object[3];
                v7[2] = var6_5;
                v7[1] = (int)((char)var5_4);
                v7[0] = (int)((char)var4_3);
                this.a(v7);
            }
            catch (MatchException v8) {
                throw new RuntimeException(v8);
            }
            try {
                break block16;
lbl66:
                // 1 sources

                this.B = var10_8;
            }
            catch (MatchException v9) {
                throw new RuntimeException(v9);
            }
        }
    }

    @EventHandler
    public void a(gE gE2) {
        int n;
        int n10;
        int n11;
        int n12;
        block9: {
            block10: {
                int n13;
                block7: {
                    block8: {
                        long l;
                        long l10 = l = D ^ 0x7AD718C2AD51L;
                        long l11 = l10 ^ 0x5541AB24B8FL;
                        n12 = (int)(l11 >>> 48);
                        n11 = (int)(l11 << 16 >>> 48);
                        n10 = (int)(l11 << 32 >>> 32);
                        long l12 = l10 ^ 0x6DC2E7E55723L;
                        n13 = nL.l();
                        try {
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l12;
                            n = r1.a(objectArray);
                            if (n13 != 0) break block7;
                            if (n != 0) break block8;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        return;
                    }
                    n = this.B;
                }
                try {
                    if (n13 != 0) break block9;
                    if (n >= 0) break block10;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                return;
            }
            try {
                n = --this.B;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        if (n < 0) {
            Object[] objectArray = new Object[3];
            objectArray[2] = n10;
            objectArray[1] = (int)((char)n11);
            objectArray[0] = (int)((char)n12);
            this.a(objectArray);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n10 = (Integer)objectArray[1];
        int n11 = (Integer)objectArray[2];
        long l = ((long)n << 48 | (long)n10 << 48 >>> 16 | (long)n11 << 32 >>> 32) ^ D;
        long l10 = System.currentTimeMillis();
        double d = Math.max(1.0, (double)this.A.f(new Object[0]));
        double d9 = 1000.0 / d;
        CallSite callSite = StringDecryptor.a("r", (long)-2237434987927561895L, (long)l);
        double d10 = (double)(l10 - this.C) - d9;
        double d11 = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
        if (callSite == false) {
            block6: {
                try {
                    if (d11 >= 0) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.B = -1;
                return;
            }
            ((KeyBindingAccessor)((Object)lT.l.options.keyUse)).setClickCount(1);
            this.C = l10;
            d11 = this.A.g(new Object[0]);
        }
        this.B = -1;
    }

    static {
        D = 82845618484842L;
        G = new HashMap(13);
        x = new lT();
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

