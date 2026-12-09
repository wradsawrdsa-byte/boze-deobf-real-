/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.DoubleOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.bu_;
import dev.boze.client.f7;
import dev.boze.client.gF;
import dev.boze.client.nL;
import dev.boze.client.rE;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public class ma_
extends Module {
    public static final ma_ x;
    private final ModeOption y;
    private final DoubleOption z;
    private final rE A;
    private final IntOption B;
    private int C;
    private int D;
    private double E;
    private static final long F;
    private static final Map I;

    private ma_() {
        long l = F ^ 0x6FC5762EAC83L;
        long l10 = l ^ 0x601E66C6EF54L;
        super("WTap", "Automatically W/S-taps", ModuleCategory.Legit, l10);
        this.y = new ModeOption("Mode", bu_.W, "Button to tap");
        this.z = new DoubleOption("Chance", 1.0, 0.01, 1.0, 0.01, "Chance to tap");
        this.A = new rE("Delay", new int[]{0, 2}, 0, 20, 1, "Tick delay before tapping");
        this.B = new IntOption("Duration", 1, 1, 10, 1, "Duration of the tap");
        this.C = 0;
        this.D = 0;
        this.E = Math.random();
    }

    public void a(Object[] objectArray) {
        this.C = 0;
        this.D = 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(f7 var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        boolean v5 = false;
        Object v6 = null;
        boolean v7 = false;
        Object v8 = null;
        Object v9 = null;
        Object var10_9 = null;
        Object var11_10 = null;
        long var2_2 = 0L;
        Object var4_4 = null;
        Object var5_5 = null;
        Object var6_3 = null;
        Object var7_6 = null;
        Object var8_7 = null;
        Object var9_8 = null;
        block28: {
            block26: {
                block27: {
                    block25: {
                        var2_2 = ma_.F ^ 7457828076022L;
                        var6_3 = var1_1.c;
                        var4_4 = nL.l();
                        try {
                            v0 = var6_3;
                        }
                        catch (MatchException v1) {
                            try {
                                throw new RuntimeException(v1);
                            }
                            catch (MatchException v2) {
                                throw new RuntimeException(v2);
                            }
                        }
                        {
                            if (v0 instanceof LivingEntity == false) return;
                        }
                        var5_5 = (LivingEntity)var6_3;
                        try {
                        }
                        catch (MatchException v3) {
                            throw new RuntimeException(v3);
                        }
                        var6_3 = ma_.l.player.position();
                        var7_6 = new Vec3(ma_.l.player.xo, ma_.l.player.yo, ma_.l.player.zo);
                        var8_7 = var5_5.position();
                        var9_8 = new Vec3(var5_5.xo, var5_5.yo, var5_5.zo);
                        try {
                            if (!(var8_7.subtract(var7_6).length() > var8_7.subtract((Vec3)var6_3).length())) break block25;
                        }
                        catch (MatchException v4) {
                            throw new RuntimeException(v4);
                        }
                        v5 = true;
                        break block27;
                    }
                    v5 = false;
                }
                var10_9 = v5;
                try {
                    if (!(var6_3.subtract(var9_8).length() > var6_3.subtract(var8_7).length())) break block26;
                }
                catch (MatchException v6) {
                    throw new RuntimeException(v6);
                }
                v7 = true;
                break block28;
            }
            v7 = false;
        }
        var11_10 = v7;
        try {
            if (var10_9) {
            }
            // pseudo: GOTO lbl95
        }
        catch (MatchException v8) {
            throw new RuntimeException(v8);
        }
        try {
            try {
                if (!var11_10) { /* pseudo: GOTO lbl95 */ }
            }
            catch (MatchException v9) {
                throw new RuntimeException(v9);
            }
        }
        catch (MatchException v10) {
            try {
                throw new RuntimeException(v10);
            }
            catch (MatchException v11) {
                throw new RuntimeException(v11);
            }
        }
        {
            cfr_temp_0 = this.E - this.z.a(new Object[0]);
            v12 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
        }
        try {
            if (v12 > 0) return;
            this.C = this.B.a(new Object[0]);
            v13 = this;
        }
        catch (MatchException v14) {
            throw new RuntimeException(v14);
        }
        try {
            v13.D = this.A.g(new Object[0]);
            return;
lbl95:
            // 2 sources

            this.E = Math.random();
            return;
        }
        catch (MatchException v15) {
            throw new RuntimeException(v15);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=3500)
    public void a(gF gF2) {
        block13: {
            long l;
            block12: {
                int n;
                block11: {
                    int n10;
                    long l10 = F ^ 0x195F7E09240L;
                    l = l10 ^ 0x56826A5D6AA0L;
                    int n11 = nL.l();
                    try {
                        n10 = this.D--;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException2) {
                            throw new RuntimeException(matchException2);
                        }
                    }
                    {
                        if (n10 <= 0) break block11;
                        return;
                    }
                }
                try {
                    n = this.C;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                if (n <= 0) return;
                try {
                    if (this.y.a() != bu_.W) break block12;
                    gF2.a(new Object[0]);
                    break block13;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException3) {
                        throw new RuntimeException(matchException3);
                    }
                }
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            gF2.b(objectArray);
        }
        --this.C;
    }

    static {
        F = 132062767186459L;
        I = new HashMap(13);
        x = new ma_();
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

