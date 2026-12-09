/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.option.ToggleOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dh_;
import dev.boze.client.hS;
import dev.boze.client.hU;
import dev.boze.client.i8;
import dev.boze.client.jS;
import dev.boze.client.nL;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class h3
extends hU
implements MinecraftAccess {
    private final ToggleOption m;
    private double n = 0.0;
    public boolean o = false;
    private static final Map r = new HashMap(13);

    public h3(ToggleOption toggleOption, hS hS2, double d, double d9, double d10, double d11) {
        super(toggleOption, hS2, d, d9, d10, d11);
        this.m = toggleOption;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        var4_3 = (GuiGraphicsExtractor)var1_1[1];
        var6_4 = (Integer)var1_1[2];
        var5_5 = (Integer)var1_1[3];
        var7_6 = ((Float)var1_1[4]).floatValue();
        v0 = var2_2;
        var8_7 = v0 ^ 132655825148184L;
        var10_8 = v0 ^ 51440875879944L;
        var12_9 = v0 ^ 113486771621336L;
        var14_10 = v0 ^ 8426778396674L;
        var16_11 = v0 ^ 3676398007381L;
        var18_12 = v0 ^ 44554883869218L;
        var20_13 = v0 ^ 44896458790559L;
        var22_14 = v0 ^ 114192525337358L;
        var24_15 = v0 ^ 0L;
        var26_16 = v0 ^ 84668865612813L;
        v1 = StringDecryptor.a("r", (long)1645763996055601478L, (long)var2_2);
        v2 = new Object[1];
        v2[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)var2_2);
        this.g = h3.a(v2);
        v3 = new Object[5];
        v3[4] = Float.valueOf(var7_6);
        v3[3] = var5_5;
        v3[2] = var6_4;
        v3[1] = var4_3;
        v3[0] = var24_15;
        super.a(v3);
        var35_17 = v1;
        this.j = StringDecryptor.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)var2_2);
        v4 = new Object[6];
        v4[5] = this.j;
        v4[4] = this.g;
        v4[3] = this.f;
        v4[2] = this.e;
        v4[1] = var14_10;
        v4[0] = this.d;
        qj_.g(v4);
        v5 = new Object[1];
        v5[0] = var20_13;
        v6 = new Object[1];
        v6[0] = var20_13;
        v7 = new Object[1];
        v7[0] = var8_7;
        v8 = new Object[5];
        v8[4] = var22_14;
        v8[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var2_2);
        v8[2] = this.e + this.g / 2.0 - q6.a(v6).h(v7) / 2.0;
        v8[1] = this.d + 6.0 * h3.a;
        v8[0] = this.b;
        q6.a(v5).j(v8);
        this.n = 0.0;
        v9 = new Object[2];
        v9[1] = this.m;
        v9[0] = var16_11;
        if (jS.a(v9)) {
            var36_18 = this.g / 9.0;
            var38_19 = this.d + this.f - h3.a * 6.0 - var36_18;
            if (this.o) {
                v10 = new Object[8];
                v10[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var2_2);
                v10[6] = var12_9;
                v10[5] = var36_18 / 2.0;
                v10[4] = 15;
                v10[3] = var36_18 * 5.0;
                v10[2] = var36_18;
                v10[1] = this.e + var36_18 * 2.0;
                v10[0] = var38_19;
                qj_.n(v10);
            } else {
                v11 = new Object[5];
                v11[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var2_2);
                v11[3] = var36_18;
                v11[2] = this.e + var36_18 * 2.0;
                v11[1] = var38_19;
                v11[0] = var26_16;
                qj_.p(v11);
                v12 = new Object[5];
                v12[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var2_2);
                v12[3] = var36_18;
                v12[2] = this.e + var36_18 * 4.0;
                v12[1] = var38_19;
                v12[0] = var26_16;
                qj_.p(v12);
                v13 = new Object[5];
                v13[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var2_2);
                v13[3] = var36_18;
                v13[2] = this.e + var36_18 * 6.0;
                v13[1] = var38_19;
                v13[0] = var26_16;
                qj_.p(v13);
            }
            this.n = h3.a * 6.0 + var36_18 / 2.0;
        }
        switch (i8.a[((dh_)nL.x.a0.a()).ordinal()]) {
            case 1: {
                try {
                    v14 = this.d + this.f - 6.0 * h3.a - this.n - this.g * 1.2;
                    v15 = this.e + this.g * 0.2;
                    v16 = this.g * 1.2;
                    v17 = this.g * 0.6;
                    v18 = 15;
                    v19 = this.g * 0.8;
                    if (this.m.getValue().booleanValue()) {
                    }
                    // pseudo: GOTO lbl148
                }
                catch (MatchException v20) {
                    throw v20;
                }
                catch (MatchException v21) {
                    throw v21;
                }
                v22 = StringDecryptor.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)var2_2);
                // pseudo: GOTO lbl150
lbl148:
                // 1 sources

                v22 = StringDecryptor.a("r", (Object)new Object[0], (long)1452381910723177108L, (long)var2_2);
lbl150:
                // 2 sources

                v23 = new Object[8];
                v23[7] = v22;
                v23[6] = var12_9;
                v23[5] = v19;
                v23[4] = v18;
                v23[3] = v17;
                v23[2] = v16;
                v23[1] = v15;
                v23[0] = v14;
                qj_.n(v23);
                v24 = new Object[1];
                v24[0] = var18_12;
                qj_.b(v24);
                try {
                    if (this.m.getValue().booleanValue()) {
                    }
                    // pseudo: GOTO lbl180
                }
                catch (MatchException v25) {
                    throw v25;
                }
                catch (MatchException v26) {
                    throw v26;
                }
                v27 = this.g * 0.5;
                // pseudo: GOTO lbl182
lbl180:
                // 1 sources

                v27 = this.g * 1.1;
lbl182:
                // 2 sources

                v28 = new Object[5];
                v28[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var2_2);
                v28[3] = this.g * 0.4;
                v28[2] = this.e + this.g * 0.3;
                v28[1] = this.d + this.f - 6.0 * h3.a - this.n - v27;
                v28[0] = var26_16;
                qj_.p(v28);
                return;
            }
            case 2: {
                try {
                    v29 = new Object[5];
                    v29[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1425202703806834796L, (long)var2_2);
                    v29[3] = this.g * 0.6;
                    v29[2] = this.e + this.g * 0.2;
                    v29[1] = this.d + this.f - 6.0 * h3.a - this.n - this.g * 0.6;
                    v29[0] = var26_16;
                    qj_.p(v29);
                    v30 = this;
                }
                catch (MatchException v31) {
                    throw v31;
                }
                catch (MatchException v32) {
                    throw v32;
                }
                if (v30.m.getValue() == false) return;
                v34 = new Object[1];
                v34[0] = var18_12;
                qj_.b(v34);
                v35 = new Object[5];
                v35[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var2_2);
                v35[3] = this.g * 0.3;
                v35[2] = this.e + this.g * 0.35;
                v35[1] = this.d + this.f - 6.0 * h3.a - this.n - this.g * 0.45;
                v35[0] = var26_16;
                qj_.p(v35);
                return;
            }
            case 3: {
                try {
                    v36 = this.d + this.f - 6.0 * h3.a - this.n - this.g * 0.3;
                    v37 = this.e + this.g * 0.5;
                    v38 = this.d + this.f - 6.0 * h3.a - this.n - this.g * 0.15;
                    v39 = this.e + this.g * 0.8;
                    if (!this.m.getValue().booleanValue()) {
                    }
                    // pseudo: GOTO lbl251
                }
                catch (MatchException v40) {
                    throw v40;
                }
                catch (MatchException v41) {
                    throw v41;
                }
                v42 = StringDecryptor.a("r", (Object)new Object[0], (long)1425202703806834796L, (long)var2_2);
                // pseudo: GOTO lbl252
lbl251:
                // 1 sources

                v42 = StringDecryptor.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)var2_2);
lbl252:
                // 2 sources

                var28_20 = v42;
                var29_21 = v39;
                var31_22 = v38;
                var33_23 = v37;
                v43 = new Object[6];
                v43[5] = var28_20;
                v43[4] = var29_21;
                v43[3] = var31_22;
                v43[2] = var33_23;
                v43[1] = var10_8;
                v43[0] = v36;
                qj_.l(v43);
                var28_20 = this.m.getValue() == false ? StringDecryptor.a("r", (Object)new Object[0], (long)1425202703806834796L, (long)var2_2) : StringDecryptor.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)var2_2);
                var29_21 = this.e + this.g * 0.2;
                var31_22 = this.d + this.f - 6.0 * h3.a - this.n;
                var33_23 = this.e + this.g * 0.8;
                v44 = new Object[6];
                v44[5] = var28_20;
                v44[4] = var29_21;
                v44[3] = var31_22;
                v44[2] = var33_23;
                v44[1] = var10_8;
                v44[0] = this.d + this.f - 6.0 * h3.a - this.n - this.g * 0.15;
                qj_.l(v44);
                return;
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method
}

