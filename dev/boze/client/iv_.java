/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.h9;
import dev.boze.client.hS;
import dev.boze.client.jd_;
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
public class iv_
extends h9
implements MinecraftAccess {
    private final BooleanOption m;
    private double n = 0.0;
    private static final Map q = new HashMap(13);

    public iv_(BooleanOption booleanOption, hS hS2, double d, double d9, double d10, double d11) {
        super(booleanOption, hS2, d, d9, d10, d11);
        this.m = booleanOption;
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
        block47: {
            var6_2 = (Long)var1_1[0];
            var5_3 = (GuiGraphicsExtractor)var1_1[1];
            var4_4 = (Integer)var1_1[2];
            var3_5 = (Integer)var1_1[3];
            var2_6 = ((Float)var1_1[4]).floatValue();
            v0 = var6_2;
            var8_7 = v0 ^ 132655825148184L;
            var10_8 = v0 ^ 0L;
            var12_9 = v0 ^ 51440875879944L;
            var14_10 = v0 ^ 113486771621336L;
            var16_11 = v0 ^ 8426778396674L;
            var18_12 = v0 ^ 36967721219244L;
            var20_13 = v0 ^ 44554883869218L;
            var22_14 = v0 ^ 62828401087593L;
            var24_15 = v0 ^ 44896458790559L;
            var26_16 = v0 ^ 114192525337358L;
            var28_17 = v0 ^ 84668865612813L;
            var37_18 = StringDecryptor.a("r", (long)1645763996055601478L, (long)var6_2);
            try {
                v1 = new Object[1];
                v1[0] = var22_14;
                if (!this.m.d(v1)) break block47;
            }
            catch (MatchException v2) {
                throw v2;
            }
            catch (MatchException v3) {
                throw v3;
            }
            v4 = new Object[1];
            v4[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)var6_2);
            this.g = iv_.a(v4);
            v5 = new Object[5];
            v5[4] = Float.valueOf(var2_6);
            v5[3] = var3_5;
            v5[2] = var4_4;
            v5[1] = var5_3;
            v5[0] = var10_8;
            super.a(v5);
            this.j = StringDecryptor.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)var6_2);
            v6 = new Object[6];
            v6[5] = this.j;
            v6[4] = this.g;
            v6[3] = this.f;
            v6[2] = this.e;
            v6[1] = var16_11;
            v6[0] = this.d;
            qj_.g(v6);
            v7 = new Object[1];
            v7[0] = var24_15;
            v8 = new Object[1];
            v8[0] = var24_15;
            v9 = new Object[1];
            v9[0] = var8_7;
            v10 = new Object[5];
            v10[4] = var26_16;
            v10[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var6_2);
            v10[2] = this.e + this.g / 2.0 - q6.a(v8).h(v9) / 2.0;
            v10[1] = this.d + 6.0 * iv_.a;
            v10[0] = this.b;
            q6.a(v7).j(v10);
            this.n = 0.0;
            v11 = new Object[1];
            v11[0] = var18_12;
            v12 = this.m.b(v11);
            if (v12) {
                var38_19 = this.g / 9.0;
                var40_20 = this.d + this.f - iv_.a * 6.0 - var38_19;
                if (this.m.c(new Object[0])) {
                    v14 = new Object[8];
                    v14[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var6_2);
                    v14[6] = var14_10;
                    v14[5] = var38_19 / 2.0;
                    v14[4] = 15;
                    v14[3] = var38_19 * 5.0;
                    v14[2] = var38_19;
                    v14[1] = this.e + var38_19 * 2.0;
                    v14[0] = var40_20;
                    qj_.n(v14);
                } else {
                    v15 = new Object[5];
                    v15[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var6_2);
                    v15[3] = var38_19;
                    v15[2] = this.e + var38_19 * 2.0;
                    v15[1] = var40_20;
                    v15[0] = var28_17;
                    qj_.p(v15);
                    v16 = new Object[5];
                    v16[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var6_2);
                    v16[3] = var38_19;
                    v16[2] = this.e + var38_19 * 4.0;
                    v16[1] = var40_20;
                    v16[0] = var28_17;
                    qj_.p(v16);
                    v17 = new Object[5];
                    v17[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var6_2);
                    v17[3] = var38_19;
                    v17[2] = this.e + var38_19 * 6.0;
                    v17[1] = var40_20;
                    v17[0] = var28_17;
                    qj_.p(v17);
                }
                this.n = iv_.a * 6.0 + var38_19 / 2.0;
            }
            switch (jd_.a[StringDecryptor.a("r", (Object)new Object[0], (long)1586963431716384852L, (long)var6_2).ordinal()]) {
                case 1: {
                    try {
                        v18 = this.d + this.f - 6.0 * iv_.a - this.n - this.g * 1.2;
                        v19 = this.e + this.g * 0.2;
                        v20 = this.g * 1.2;
                        v21 = this.g * 0.6;
                        v22 = 15;
                        v23 = this.g * 0.8;
                        if (this.m.a().booleanValue()) {
                        }
                        // pseudo: GOTO lbl161
                    }
                    catch (MatchException v24) {
                        throw v24;
                    }
                    catch (MatchException v25) {
                        throw v25;
                    }
                    v26 = StringDecryptor.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)var6_2);
                    // pseudo: GOTO lbl163
lbl161:
                    // 1 sources

                    v26 = StringDecryptor.a("r", (Object)new Object[0], (long)1452381910723177108L, (long)var6_2);
lbl163:
                    // 2 sources

                    v27 = new Object[8];
                    v27[7] = v26;
                    v27[6] = var14_10;
                    v27[5] = v23;
                    v27[4] = v22;
                    v27[3] = v21;
                    v27[2] = v20;
                    v27[1] = v19;
                    v27[0] = v18;
                    qj_.n(v27);
                    v28 = new Object[1];
                    v28[0] = var20_13;
                    qj_.b(v28);
                    try {
                        if (this.m.a().booleanValue()) {
                        }
                        // pseudo: GOTO lbl193
                    }
                    catch (MatchException v29) {
                        throw v29;
                    }
                    catch (MatchException v30) {
                        throw v30;
                    }
                    v31 = this.g * 0.5;
                    // pseudo: GOTO lbl195
lbl193:
                    // 1 sources

                    v31 = this.g * 1.1;
lbl195:
                    // 2 sources

                    v32 = new Object[5];
                    v32[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var6_2);
                    v32[3] = this.g * 0.4;
                    v32[2] = this.e + this.g * 0.3;
                    v32[1] = this.d + this.f - 6.0 * iv_.a - this.n - v31;
                    v32[0] = var28_17;
                    qj_.p(v32);
                    return;
                }
                case 2: {
                    try {
                        v33 = new Object[5];
                        v33[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1425202703806834796L, (long)var6_2);
                        v33[3] = this.g * 0.6;
                        v33[2] = this.e + this.g * 0.2;
                        v33[1] = this.d + this.f - 6.0 * iv_.a - this.n - this.g * 0.6;
                        v33[0] = var28_17;
                        qj_.p(v33);
                        v34 = this;
                    }
                    catch (MatchException v35) {
                        throw v35;
                    }
                    catch (MatchException v36) {
                        throw v36;
                    }
                    if (v34.m.a() == false) return;
                    v38 = new Object[1];
                    v38[0] = var20_13;
                    qj_.b(v38);
                    v39 = new Object[5];
                    v39[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var6_2);
                    v39[3] = this.g * 0.3;
                    v39[2] = this.e + this.g * 0.35;
                    v39[1] = this.d + this.f - 6.0 * iv_.a - this.n - this.g * 0.45;
                    v39[0] = var28_17;
                    qj_.p(v39);
                    return;
                }
                case 3: {
                    try {
                        v40 = this.d + this.f - 6.0 * iv_.a - this.n - this.g * 0.3;
                        v41 = this.e + this.g * 0.5;
                        v42 = this.d + this.f - 6.0 * iv_.a - this.n - this.g * 0.15;
                        v43 = this.e + this.g * 0.8;
                        if (!this.m.a().booleanValue()) {
                        }
                        // pseudo: GOTO lbl264
                    }
                    catch (MatchException v44) {
                        throw v44;
                    }
                    catch (MatchException v45) {
                        throw v45;
                    }
                    v46 = StringDecryptor.a("r", (Object)new Object[0], (long)1425202703806834796L, (long)var6_2);
                    // pseudo: GOTO lbl265
lbl264:
                    // 1 sources

                    v46 = StringDecryptor.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)var6_2);
lbl265:
                    // 2 sources

                    var30_21 = v46;
                    var31_22 = v43;
                    var33_23 = v42;
                    var35_24 = v41;
                    v47 = new Object[6];
                    v47[5] = var30_21;
                    v47[4] = var31_22;
                    v47[3] = var33_23;
                    v47[2] = var35_24;
                    v47[1] = var12_9;
                    v47[0] = v40;
                    qj_.l(v47);
                    var30_21 = this.m.a() == false ? StringDecryptor.a("r", (Object)new Object[0], (long)1425202703806834796L, (long)var6_2) : StringDecryptor.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)var6_2);
                    var31_22 = this.e + this.g * 0.2;
                    var33_23 = this.d + this.f - 6.0 * iv_.a - this.n;
                    var35_24 = this.e + this.g * 0.8;
                    v48 = new Object[6];
                    v48[5] = var30_21;
                    v48[4] = var31_22;
                    v48[3] = var33_23;
                    v48[2] = var35_24;
                    v48[1] = var12_9;
                    v48[0] = this.d + this.f - 6.0 * iv_.a - this.n - this.g * 0.15;
                    qj_.l(v48);
                    return;
                }
            }
            return;
        }
        this.g = 0.0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method
}

