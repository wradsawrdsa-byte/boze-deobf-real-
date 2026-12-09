/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.c9;
import dev.boze.client.di_;
import dev.boze.client.gS;
import dev.boze.client.qj_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

public class nG
extends Module {
    public static final nG x;
    private final BooleanOption y;
    private final rt_ z;
    private final DoubleOption A;
    private final DoubleOption B;
    private final BooleanOption C;
    private final ModeOption D;
    private final DoubleOption E;
    private final DoubleOption F;
    private final DoubleOption G;
    private final BooleanOption H;
    private final rt_ I;
    private final rt_ J;
    private static final long K;
    private static final Map N;

    private nG() {
        long l;
        long l10 = l = K ^ 0x68266B2E1306L;
        long l11 = l10 ^ 0x19CF06A145B5L;
        long l12 = l10 ^ 0x29F1BB8588A9L;
        long l13 = l10 ^ 0x5905B68CC696L;
        long l14 = l10 ^ 0x598FE2663229L;
        long l15 = l10 ^ 0x1B4094BF1D86L;
        super("Crosshair", "Draws a custom crosshair on your screen", ModuleCategory.Render, l15);
        this.y = new BooleanOption("Rounded", false, "Rounded crosshair");
        this.z = new rt_("Color", qx_.a, "The color of the crosshair");
        this.A = new DoubleOption("Length", 5.0, 1.0, 50.0, 0.1, "The length of the crosshair");
        this.B = new DoubleOption("Width", 1.0, 1.0, 15.0, 0.1, "The width of the crosshair");
        this.C = new BooleanOption("Cooldown", true, "Draw attack cooldown bar near crosshair");
        this.D = new ModeOption("Position", c9.Below, "Position of the cooldown bar relative to crosshair", l12, (Option)this.C);
        this.E = new DoubleOption("Gap", 4.0, 0.0, 20.0, 0.5, "Gap between crosshair and cooldown bar", l14, this.C);
        this.F = new DoubleOption("BarWidth", 9.0, 4.0, 30.0, 0.5, "Half-width of the cooldown bar (total width = 2x)", l14, this.C);
        this.G = new DoubleOption("BarHeight", 2.0, 1.0, 10.0, 0.5, "Height of the cooldown bar", l14, this.C);
        this.H = new BooleanOption("BarRounded", false, l13, "Rounded corners on the cooldown bar", (Option)this.C);
        this.I = new rt_(l11, "Background", qx_.c, "Color of the empty part of the cooldown bar", (Option)this.C);
        this.J = new rt_(l11, "Foreground", qx_.a, "Color of the filled part of the cooldown bar", (Option)this.C);
        this.z.o = true;
        this.I.o = true;
        this.J.o = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gS var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object[] v11 = new Object[0];
        Object[] v12 = new Object[0];
        Object[] v13 = new Object[0];
        Object[] v14 = new Object[0];
        Object[] v15 = new Object[0];
        Object[] v16 = new Object[0];
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object[] v22 = new Object[0];
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object[] v27 = new Object[0];
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object[] v30 = new Object[0];
        Object[] v31 = new Object[0];
        Object v32 = null;
        Object[] v33 = new Object[0];
        Object v4 = null;
        Object[] v5 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        Object var10_6 = null;
        double var11_7 = 0.0;
        double var13_8 = 0.0;
        Object var15_9 = null;
        Object var16_10 = null;
        Object var18_11 = null;
        Object var20_12 = null;
        Object var22_13 = null;
        Object var24_14 = null;
        Object var26_15 = null;
        Object var28_16 = null;
        long var2_2 = 0L;
        Object var30_17 = null;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block42: {
            block43: {
                block44: {
                    block41: {
                        v0 = var2_2 = nG.K ^ 53253450769995L;
                        var4_3 = v0 ^ 41799971453380L;
                        var6_4 = v0 ^ 37295772300518L;
                        var8_5 = v0 ^ 71977894539580L;
                        var10_6 = di_.c();
                        try {
                            v1 = nG.l.gui.hud.isHidden();
                        }
                        catch (MatchException v2) {
                            try {
                                throw new RuntimeException(v2);
                            }
                            catch (MatchException v3) {
                                throw new RuntimeException(v3);
                            }
                        }
                        {
                            if (v1 != false) return;
                        }
                        try {
                            if (!nG.l.options.getCameraType().isFirstPerson()) {
                                return;
                            }
                        }
                        catch (MatchException v4) {
                            throw new RuntimeException(v4);
                        }
                        var11_7 = (double)nG.l.getWindow().getGuiScaledWidth() / 2.0;
                        var13_8 = (double)nG.l.getWindow().getGuiScaledHeight() / 2.0;
                        try {
                            qj_.c(new Object[0]);
                            v5 = new Object[6];
                            v5[5] = this.z.a(new Object[0]);
                            v5[4] = (double)this.B.a(new Object[0]);
                            v5[3] = (double)this.B.a(new Object[0]);
                            v5[2] = var13_8 - this.B.a(new Object[0]) / 2.0;
                            v5[1] = var8_5;
                            v5[0] = var11_7 - this.B.a(new Object[0]) / 2.0;
                            qj_.g(v5);
                        }
                        catch (MatchException v6) {
                            try {
                                throw new RuntimeException(v6);
                            }
                            catch (MatchException v7) {
                                try {
                                    throw new RuntimeException(v7);
                                }
                                catch (MatchException v8) {
                                    throw new RuntimeException(v8);
                                }
                            }
                        }
                        {
                            if (!this.y.a().booleanValue()) break block41;
                        }
                        v9 = new Object[8];
                        v9[7] = this.z.a(new Object[0]);
                        v9[6] = var6_4;
                        v9[5] = this.B.a(new Object[0]) / 2.0;
                        v9[4] = 9;
                        v9[3] = (double)this.B.a(new Object[0]);
                        v9[2] = (double)this.A.a(new Object[0]);
                        v9[1] = var13_8 - this.B.a(new Object[0]) / 2.0;
                        v9[0] = var11_7 - this.B.a(new Object[0]) / 2.0 - this.A.a(new Object[0]);
                        qj_.n(v9);
                        v10 = new Object[8];
                        v10[7] = this.z.a(new Object[0]);
                        v10[6] = var6_4;
                        v10[5] = this.B.a(new Object[0]) / 2.0;
                        v10[4] = 6;
                        v10[3] = (double)this.B.a(new Object[0]);
                        v10[2] = (double)this.A.a(new Object[0]);
                        v10[1] = var13_8 - this.B.a(new Object[0]) / 2.0;
                        v10[0] = var11_7 + this.B.a(new Object[0]) / 2.0;
                        qj_.n(v10);
                        v11 = new Object[8];
                        v11[7] = this.z.a(new Object[0]);
                        v11[6] = var6_4;
                        v11[5] = this.B.a(new Object[0]) / 2.0;
                        v11[4] = 3;
                        v11[3] = (double)this.A.a(new Object[0]);
                        v11[2] = (double)this.B.a(new Object[0]);
                        v11[1] = var13_8 - this.B.a(new Object[0]) / 2.0 - this.A.a(new Object[0]);
                        v11[0] = var11_7 - this.B.a(new Object[0]) / 2.0;
                        qj_.n(v11);
                        v12 = new Object[8];
                        v12[7] = this.z.a(new Object[0]);
                        v12[6] = var6_4;
                        v12[5] = this.B.a(new Object[0]) / 2.0;
                        v12[4] = 12;
                        v12[3] = (double)this.A.a(new Object[0]);
                        v12[2] = (double)this.B.a(new Object[0]);
                        v12[1] = var13_8 + this.B.a(new Object[0]) / 2.0;
                        v12[0] = var11_7 - this.B.a(new Object[0]) / 2.0;
                        qj_.n(v12);
                        break block44;
                    }
                    v13 = new Object[6];
                    v13[5] = this.z.a(new Object[0]);
                    v13[4] = (double)this.B.a(new Object[0]);
                    v13[3] = (double)this.A.a(new Object[0]);
                    v13[2] = var13_8 - this.B.a(new Object[0]) / 2.0;
                    v13[1] = var8_5;
                    v13[0] = var11_7 - this.B.a(new Object[0]) / 2.0 - this.A.a(new Object[0]);
                    qj_.g(v13);
                    v14 = new Object[6];
                    v14[5] = this.z.a(new Object[0]);
                    v14[4] = (double)this.B.a(new Object[0]);
                    v14[3] = (double)this.A.a(new Object[0]);
                    v14[2] = var13_8 - this.B.a(new Object[0]) / 2.0;
                    v14[1] = var8_5;
                    v14[0] = var11_7 + this.B.a(new Object[0]) / 2.0;
                    qj_.g(v14);
                    v15 = new Object[6];
                    v15[5] = this.z.a(new Object[0]);
                    v15[4] = (double)this.A.a(new Object[0]);
                    v15[3] = (double)this.B.a(new Object[0]);
                    v15[2] = var13_8 - this.B.a(new Object[0]) / 2.0 - this.A.a(new Object[0]);
                    v15[1] = var8_5;
                    v15[0] = var11_7 - this.B.a(new Object[0]) / 2.0;
                    qj_.g(v15);
                    v16 = new Object[6];
                    v16[5] = this.z.a(new Object[0]);
                    v16[4] = (double)this.A.a(new Object[0]);
                    v16[3] = (double)this.B.a(new Object[0]);
                    v16[2] = var13_8 + this.B.a(new Object[0]) / 2.0;
                    v16[1] = var8_5;
                    v16[0] = var11_7 - this.B.a(new Object[0]) / 2.0;
                    qj_.g(v16);
                }
                try {
                    if (!this.C.a().booleanValue()) break block42;
                }
                catch (MatchException v17) {
                    try {
                        throw new RuntimeException(v17);
                    }
                    catch (MatchException v18) {
                        try {
                            throw new RuntimeException(v18);
                        }
                        catch (MatchException v19) {
                            throw new RuntimeException(v19);
                        }
                    }
                }
                {
                    if (nG.l.player == null) break block42;
                }
                var15_9 = nG.l.player.getAttackStrengthScale(0.0f);
                try {
                    if (!(var15_9 < 1.0f)) break block42;
                }
                catch (MatchException v20) {
                    throw new RuntimeException(v20);
                }
                var16_10 = this.F.a(new Object[0]);
                var18_11 = this.G.a(new Object[0]);
                var20_12 = this.E.a(new Object[0]);
                var22_13 = this.D.a() == c9.Above ? var13_8 - this.B.a(new Object[0]) / 2.0 - this.A.a(new Object[0]) - var20_12 - var18_11 : var13_8 + this.B.a(new Object[0]) / 2.0 + this.A.a(new Object[0]) + var20_12;
                var24_14 = var11_7 - var16_10;
                var26_15 = var16_10 * 2.0;
                var28_16 = var26_15 * (double)var15_9;
                try {
                    if (this.H.a().booleanValue()) {
                    }
                    // pseudo: GOTO lbl_1000
                }
                catch (MatchException v21) {
                    throw new RuntimeException(v21);
                }
                var30_17 = var18_11 / 2.0;
                try {
                    v22 = new Object[8];
                    v22[7] = this.I.a(new Object[0]);
                    v22[6] = var6_4;
                    v22[5] = var30_17;
                    v22[4] = 15;
                    v22[3] = var18_11;
                    v22[2] = var26_15;
                    v22[1] = var22_13;
                    v22[0] = var24_14;
                    qj_.n(v22);
                    v23 = var28_16;
                    v24 = 0.0;
                }
                catch (MatchException v25) {
                    try {
                        throw new RuntimeException(v25);
                    }
                    catch (MatchException v26) {
                        throw new RuntimeException(v26);
                    }
                }
                {
                    if (!(v23 > v24)) break block43;
                }
                v27 = new Object[8];
                v27[7] = this.J.a(new Object[0]);
                v27[6] = var6_4;
                v27[5] = var30_17;
                v27[4] = 15;
                v27[3] = var18_11;
                v27[2] = var28_16;
                v27[1] = var22_13;
                v27[0] = var24_14;
                qj_.n(v27);
            }
            try {
                break block42;
            }
            catch (MatchException v28) {
                try {
                    throw new RuntimeException(v28);
                }
                catch (MatchException v29) {
                    throw new RuntimeException(v29);
                }
            }
lbl_1000:
            // 1 sources

            {
                v30 = new Object[6];
                v30[5] = this.I.a(new Object[0]);
                v30[4] = var18_11;
                v30[3] = var26_15;
                v30[2] = var22_13;
                v30[1] = var8_5;
                v30[0] = var24_14;
                qj_.g(v30);
            }
            try {
                if (var28_16 > 0.0) {
                    v31 = new Object[6];
                    v31[5] = this.J.a(new Object[0]);
                    v31[4] = var18_11;
                    v31[3] = var28_16;
                    v31[2] = var22_13;
                    v31[1] = var8_5;
                    v31[0] = var24_14;
                    qj_.g(v31);
                }
            }
            catch (MatchException v32) {
                throw new RuntimeException(v32);
            }
        }
        v33 = new Object[1];
        v33[0] = var4_3;
        qj_.d(v33);
    }

    static {
        K = 5092441509708L;
        N = new HashMap(13);
        x = new nG();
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

