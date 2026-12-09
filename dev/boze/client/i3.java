/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.dI;
import dev.boze.client.hS;
import dev.boze.client.iZ;
import dev.boze.client.iw_;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.qx_;
import dev.boze.client.rS;
import dev.boze.client.th_;
import dev.boze.client.uG;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Map;
import java.util.function.IntConsumer;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;
import org.lwjgl.glfw.GLFW;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class i3
extends iw_ {
    private static final String[] g;
    private final rS h;
    private final uG i;
    private final boolean j;
    private final String[] k;
    private int m;
    private boolean n;
    private static final long o;
    private static final Map r;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public i3(uG uG2, long l, short s, rS rS2, boolean bl) {
        String string;
        block28: {
            uG uG3;
            block24: {
                block25: {
                    String string2;
                    CallSite callSite;
                    long l10;
                    block27: {
                        uG uG4;
                        block22: {
                            block23: {
                                String string3;
                                block26: {
                                    block21: {
                                        int n;
                                        block20: {
                                            String string4;
                                            block19: {
                                                l10 = (l << 16 | (long)s << 48 >>> 48) ^ o;
                                                long l11 = l10 ^ 0x65E2BEBF291BL;
                                                callSite = StringDecryptor.a("r", (long)-6677006371305045610L, (long)l10);
                                                double d = 0.3;
                                                double d9 = 0.26;
                                                String string5 = bl ? "Add Proxy" : "Edit Proxy";
                                                super(l11, string5, d9, d);
                                                this.k = new String[4];
                                                this.m = -1;
                                                this.n = false;
                                                this.i = uG2;
                                                this.h = rS2;
                                                this.j = bl;
                                                uG uG5 = uG2;
                                                if (callSite != false) {
                                                    block18: {
                                                        try {
                                                            if (uG5.a != null) break block18;
                                                            string4 = "";
                                                            break block19;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw StringDecryptor.a("r", (Object)numberFormatException, (long)-6765673688153081105L, (long)l10);
                                                        }
                                                    }
                                                    uG5 = uG2;
                                                }
                                                string4 = uG5.a;
                                            }
                                            try {
                                                this.k[0] = string4;
                                                String[] stringArray = this.k;
                                                int n10 = 1;
                                                n = uG2.b;
                                                if (callSite == false) break block20;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                try {
                                                    throw StringDecryptor.a("r", (Object)numberFormatException, (long)-6765673688153081105L, (long)l10);
                                                }
                                                catch (NumberFormatException numberFormatException2) {
                                                    throw StringDecryptor.a("r", (Object)numberFormatException2, (long)-6765673688153081105L, (long)l10);
                                                }
                                            }
                                            {
                                                if (n <= 0) break block21;
                                            }
                                            n = uG2.b;
                                        }
                                        string3 = Integer.toString(n);
                                        break block26;
                                    }
                                    string3 = "";
                                }
                                try {
                                    stringArray[n10] = string3;
                                    String[] stringArray = this.k;
                                    int n = 2;
                                    uG4 = uG2;
                                    if (callSite == false) break block22;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    try {
                                        throw StringDecryptor.a("r", (Object)numberFormatException, (long)-6765673688153081105L, (long)l10);
                                    }
                                    catch (NumberFormatException numberFormatException3) {
                                        throw StringDecryptor.a("r", (Object)numberFormatException3, (long)-6765673688153081105L, (long)l10);
                                    }
                                }
                                {
                                    if (uG4.d != null) break block23;
                                }
                                string2 = "";
                                break block27;
                            }
                            uG4 = uG2;
                        }
                        string2 = uG4.d;
                    }
                    try {
                        stringArray[n] = string2;
                        String[] stringArray = this.k;
                        int n = 3;
                        uG3 = uG2;
                        if (callSite == false) break block24;
                    }
                    catch (NumberFormatException numberFormatException) {
                        try {
                            throw StringDecryptor.a("r", (Object)numberFormatException, (long)-6765673688153081105L, (long)l10);
                        }
                        catch (NumberFormatException numberFormatException4) {
                            throw StringDecryptor.a("r", (Object)numberFormatException4, (long)-6765673688153081105L, (long)l10);
                        }
                    }
                    {
                        if (uG3.e != null) break block25;
                    }
                    string = "";
                    break block28;
                }
                uG3 = uG2;
            }
            string = uG3.e;
        }
        stringArray[n] = string;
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
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object[] v100 = new Object[0];
        Object[] v101 = new Object[0];
        Object[] v102 = new Object[0];
        Object[] v103 = new Object[0];
        Object[] v104 = new Object[0];
        Object[] v105 = new Object[0];
        Object[] v106 = new Object[0];
        Object[] v107 = new Object[0];
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object[] v17 = new Object[0];
        Object v18 = null;
        Object v19 = null;
        Object[] v2 = new Object[0];
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object[] v29 = new Object[0];
        Object[] v3 = new Object[0];
        Object[] v30 = new Object[0];
        Object[] v31 = new Object[0];
        Object[] v32 = new Object[0];
        Object[] v33 = new Object[0];
        Object[] v34 = new Object[0];
        Object v35 = null;
        boolean v36 = false;
        Object[] v37 = new Object[0];
        Object[] v38 = new Object[0];
        Object[] v39 = new Object[0];
        Object[] v4 = new Object[0];
        Object v40 = null;
        Object v41 = null;
        Object v42 = null;
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        Object[] v48 = new Object[0];
        Object v49 = null;
        Object[] v5 = new Object[0];
        Object v50 = null;
        Object v51 = null;
        Object v52 = null;
        Object v53 = null;
        Object v54 = null;
        String v55 = null;
        Object v56 = null;
        Object v57 = null;
        Object v58 = null;
        Object v59 = null;
        Object v6 = null;
        Object v60 = null;
        Object v61 = null;
        Object v62 = null;
        Object v63 = null;
        Object v64 = null;
        String v65 = null;
        Object v66 = null;
        Object[] v67 = new Object[0];
        Object[] v68 = new Object[0];
        Object[] v69 = new Object[0];
        Object v7 = null;
        Object[] v70 = new Object[0];
        Object v71 = null;
        Object[] v72 = new Object[0];
        Object v73 = null;
        String v74 = null;
        Object v75 = null;
        Object[] v76 = new Object[0];
        Object[] v77 = new Object[0];
        Object[] v78 = new Object[0];
        Object[] v79 = new Object[0];
        Object v8 = null;
        Object[] v80 = new Object[0];
        Object v81 = null;
        Object v82 = null;
        Object v83 = null;
        Object v84 = null;
        Object v85 = null;
        Object v86 = null;
        Object v87 = null;
        Object[] v88 = new Object[0];
        Object v89 = null;
        Object[] v9 = new Object[0];
        Object v90 = null;
        Object v91 = null;
        Object v92 = null;
        Object v93 = null;
        Object v94 = null;
        Object v95 = null;
        Object[] v96 = new Object[0];
        Object[] v97 = new Object[0];
        Object[] v98 = new Object[0];
        Object[] v99 = new Object[0];
        long var10_8 = 0L;
        long var12_9 = 0L;
        long var14_10 = 0L;
        long var16_11 = 0L;
        long var18_12 = 0L;
        long var20_13 = 0L;
        long var22_14 = 0L;
        long var24_15 = 0L;
        long var26_16 = 0L;
        long var28_17 = 0L;
        Object var2_2 = null;
        Object var30_20 = null;
        Object var31_21 = null;
        Object var32_22 = null;
        Object var34_23 = null;
        Object var35_24 = null;
        Object var37_25 = null;
        Object var39_18 = null;
        Object var3_3 = null;
        Object var40_19 = null;
        Object var42_26 = null;
        Object var43_27 = null;
        Object var43_28 = null;
        Object var44_29 = null;
        Object var44_30 = null;
        Object var45_31 = null;
        Object var46_40 = null;
        Object var47_32 = null;
        Object var48_41 = null;
        Object var49_33 = null;
        long var4_5 = 0L;
        Object var50_42 = null;
        Object var51_34 = null;
        Object var53_35 = null;
        Object var54_36 = null;
        Object var55_37 = null;
        Object var57_38 = null;
        Object var59_39 = null;
        Object var6_4 = null;
        Object var7_6 = null;
        long var8_7 = 0L;
        block68: {
            block67: {
                block66: {
                    block65: {
                        block69: {
                            block59: {
                                block58: {
                                    block57: {
                                        var2_2 = (GuiGraphicsExtractor)var1_1[0];
                                        var3_3 = (Integer)var1_1[1];
                                        var6_4 = (Integer)var1_1[2];
                                        var4_5 = (Long)var1_1[3];
                                        var7_6 = ((Float)var1_1[4]).floatValue();
                                        v0 = var4_5;
                                        var8_7 = v0 ^ 87078027153642L;
                                        var10_8 = v0 ^ 69031529875794L;
                                        var12_9 = v0 ^ 95987187140872L;
                                        var14_10 = v0 ^ 4179746247775L;
                                        var16_11 = v0 ^ 88661194441770L;
                                        var18_12 = v0 ^ 135646634517984L;
                                        var20_13 = v0 ^ 28113638850258L;
                                        var22_14 = v0 ^ 51173655529774L;
                                        var24_15 = v0 ^ 34366127333229L;
                                        var26_16 = v0 ^ 88303409638140L;
                                        var28_17 = v0 ^ 42339036301574L;
                                        qj_.c(new Object[0]);
                                        v1 = StringDecryptor.a("r", (long)-7193484465685790997L, (long)var4_5);
                                        v2 = new Object[1];
                                        v2[0] = var24_15;
                                        v3 = new Object[2];
                                        v3[1] = var28_17;
                                        v3[0] = hS.a * 0.6;
                                        q6.a(v2).k(v3);
                                        var39_18 = v1;
                                        v4 = new Object[1];
                                        v4[0] = var24_15;
                                        v5 = new Object[1];
                                        v5[0] = var8_7;
                                        var40_19 = q6.a(v4).h(v5);
                                        try {
                                            v6 = this;
                                        }
                                        catch (NumberFormatException v7) {
                                            try {
                                                throw StringDecryptor.a("r", (Object)v7, (long)-7104878897577359982L, (long)var4_5);
                                            }
                                            catch (NumberFormatException v8) {
                                                throw StringDecryptor.a("r", (Object)v8, (long)-7104878897577359982L, (long)var4_5);
                                            }
                                        }
                                        {
                                            if (v6.n) break block57;
                                        }
                                        v9 = new Object[1];
                                        v9[0] = var40_19;
                                        this.e = this.c(v9);
                                        this.c = (double)i3.l.getWindow().getGuiScaledHeight() * 0.5 - this.e * 0.5;
                                        this.n = true;
                                    }
                                    try {
                                        v10 = this.b;
                                        v11 = this.c;
                                        v12 = this.d;
                                        v13 = this.e;
                                        v14 = 15;
                                        v15 = StringDecryptor.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)var4_5) != false ? hS.a * 6.0 : 0.0;
                                    }
                                    catch (NumberFormatException v16) {
                                        throw StringDecryptor.a("r", (Object)v16, (long)-7104878897577359982L, (long)var4_5);
                                    }
                                    try {
                                        v17 = new Object[8];
                                        v17[7] = StringDecryptor.a("r", (Object)new Object[0], (long)-7078939438845498248L, (long)var4_5);
                                        v17[6] = var16_11;
                                        v17[5] = v15;
                                        v17[4] = v14;
                                        v17[3] = v13;
                                        v17[2] = v12;
                                        v17[1] = v11;
                                        v17[0] = v10;
                                        qj_.n(v17);
                                        v18 = StringDecryptor.a("r", (Object)new Object[0], (long)-7117154109831452222L, (long)var4_5);
                                    }
                                    catch (NumberFormatException v19) {
                                        try {
                                            throw StringDecryptor.a("r", (Object)v19, (long)-7104878897577359982L, (long)var4_5);
                                        }
                                        catch (NumberFormatException v20) {
                                            try {
                                                throw StringDecryptor.a("r", (Object)v20, (long)-7104878897577359982L, (long)var4_5);
                                            }
                                            catch (NumberFormatException v21) {
                                                throw StringDecryptor.a("r", (Object)v21, (long)-7104878897577359982L, (long)var4_5);
                                            }
                                        }
                                    }
                                    {
                                        if (v18 == false) break block58;
                                        v22 = wo.j.b;
                                        v23 = this.b;
                                        v24 = this.c;
                                        v25 = this.d;
                                        v26 = this.e;
                                        v27 = 15;
                                        v28 = StringDecryptor.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)var4_5) != false ? hS.a * 6.0 : 0.0;
                                    }
                                    v29 = new Object[1];
                                    v29[0] = var18_12;
                                    var30_20 = 1.0f;
                                    var31_21 = qx_.a.b.a(v29);
                                    var32_22 = v28;
                                    var34_23 = v27;
                                    var35_24 = v26;
                                    var37_25 = v25;
                                    v30 = new Object[9];
                                    v30[8] = Float.valueOf(var30_20);
                                    v30[7] = var31_21;
                                    v30[6] = var32_22;
                                    v30[5] = var34_23;
                                    v30[4] = var35_24;
                                    v30[3] = var37_25;
                                    v30[2] = var10_8;
                                    v30[1] = v24;
                                    v30[0] = v23;
                                    v22.o(v30);
                                }
                                v31 = new Object[1];
                                v31[0] = var24_15;
                                v32 = new Object[1];
                                v32[0] = var24_15;
                                v33 = new Object[2];
                                v33[1] = this.a;
                                v33[0] = var20_13;
                                v34 = new Object[5];
                                v34[4] = var26_16;
                                v34[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var4_5);
                                v34[2] = this.c + hS.a * 6.0;
                                v34[1] = this.b + this.d * 0.5 - q6.a(v32).f(v33) * 0.5;
                                v34[0] = this.a;
                                q6.a(v31).j(v34);
                                try {
                                    if (System.currentTimeMillis() % 1500L >= 750L) break block59;
                                }
                                catch (NumberFormatException v35) {
                                    throw StringDecryptor.a("r", (Object)v35, (long)-7104878897577359982L, (long)var4_5);
                                }
                                v36 = true;
                                break block69;
                            }
                            v36 = false;
                        }
                        var42_26 = v36;
                        for (var43_27 = 0; var43_27 < 4; ++var43_27) {
                            block64: {
                                block63: {
                                    block62: {
                                        block61: {
                                            block60: {
                                                v37 = new Object[2];
                                                v37[1] = var40_19;
                                                v37[0] = var43_27;
                                                var44_29 = this.a(v37);
                                                var45_31 = var44_29[0];
                                                var47_32 = var44_29[1];
                                                var49_33 = var44_29[2];
                                                var51_34 = var44_29[3];
                                                try {
                                                    v38 = new Object[1];
                                                    v38[0] = var24_15;
                                                    v39 = new Object[5];
                                                    v39[4] = var26_16;
                                                    v39[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var4_5);
                                                    v39[2] = var47_32 + var51_34 * 0.5 - var40_19 * 0.5;
                                                    v39[1] = this.b + hS.a * 8.0;
                                                    v39[0] = i3.g[var43_27];
                                                    q6.a(v38).j(v39);
                                                }
                                                catch (NumberFormatException v40) {
                                                    try {
                                                        throw StringDecryptor.a("r", (Object)v40, (long)-7104878897577359982L, (long)var4_5);
                                                    }
                                                    catch (NumberFormatException v41) {
                                                        throw StringDecryptor.a("r", (Object)v41, (long)-7104878897577359982L, (long)var4_5);
                                                    }
                                                }
                                                {
                                                    v42 = var45_31;
                                                    v43 = var47_32;
                                                    v44 = var49_33;
                                                    v45 = var51_34;
                                                    v46 = 15;
                                                    v47 = StringDecryptor.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)var4_5) != false ? hS.a * 4.0 : 0.0;
                                                }
                                                try {
                                                    v48 = new Object[8];
                                                    v48[7] = StringDecryptor.a("r", (Object)new Object[0], (long)-6934048175616649124L, (long)var4_5);
                                                    v48[6] = var16_11;
                                                    v48[5] = v47;
                                                    v48[4] = v46;
                                                    v48[3] = v45;
                                                    v48[2] = v44;
                                                    v48[1] = v43;
                                                    v48[0] = v42;
                                                    qj_.n(v48);
                                                    v49 = var43_27 == 3 ? "*".repeat(this.k[var43_27].length()) : this.k[var43_27];
                                                }
                                                catch (NumberFormatException v50) {
                                                    throw StringDecryptor.a("r", (Object)v50, (long)-7104878897577359982L, (long)var4_5);
                                                }
                                                var53_35 = v49;
                                                try {
                                                    v51 = var53_35;
                                                    v52 = var43_27;
                                                }
                                                catch (NumberFormatException v53) {
                                                    try {
                                                        throw StringDecryptor.a("r", (Object)v53, (long)-7104878897577359982L, (long)var4_5);
                                                    }
                                                    catch (NumberFormatException v54) {
                                                        throw StringDecryptor.a("r", (Object)v54, (long)-7104878897577359982L, (long)var4_5);
                                                    }
                                                }
                                                {
                                                    if (v52 != this.m) break block60;
                                                }
                                                try {
                                                    if (!var42_26) break block60;
                                                    v55 = "|";
                                                    break block61;
                                                }
                                                catch (NumberFormatException v56) {
                                                    throw StringDecryptor.a("r", (Object)v56, (long)-7104878897577359982L, (long)var4_5);
                                                }
                                            }
                                            v55 = "";
                                        }
                                        var54_36 = v51 + v55;
                                        var55_37 = var45_31 + hS.a * 4.0;
                                        var57_38 = var47_32 + var51_34 * 0.5 - var40_19 * 0.5;
                                        try {
                                            if (this.k[var43_27].isEmpty()) {
                                            }
                                            // pseudo: GOTO lbl294
                                        }
                                        catch (NumberFormatException v57) {
                                            throw StringDecryptor.a("r", (Object)v57, (long)-7104878897577359982L, (long)var4_5);
                                        }
                                        try {
                                            v58 = this.m;
                                        }
                                        catch (NumberFormatException v59) {
                                            try {
                                                throw StringDecryptor.a("r", (Object)v59, (long)-7104878897577359982L, (long)var4_5);
                                            }
                                            catch (NumberFormatException v60) {
                                                throw StringDecryptor.a("r", (Object)v60, (long)-7104878897577359982L, (long)var4_5);
                                            }
                                        }
                                        {
                                            if (var43_27 == v58) { /* pseudo: GOTO lbl294 */ }
                                        }
                                        try {
                                            try {
                                                if (var43_27 != 2) {
                                                }
                                                // pseudo: GOTO lbl270
                                            }
                                            catch (NumberFormatException v61) {
                                                throw StringDecryptor.a("r", (Object)v61, (long)-7104878897577359982L, (long)var4_5);
                                            }
                                            v62 = var43_27;
                                            v63 = 3;
                                        }
                                        catch (NumberFormatException v64) {
                                            throw StringDecryptor.a("r", (Object)v64, (long)-7104878897577359982L, (long)var4_5);
                                        }
                                        try {
                                            if (v62 != v63) break block62;
lbl270:
                                            // 2 sources

                                            v65 = "optional";
                                            break block63;
                                        }
                                        catch (NumberFormatException v66) {
                                            throw StringDecryptor.a("r", (Object)v66, (long)-7104878897577359982L, (long)var4_5);
                                        }
                                    }
                                    v65 = "required";
                                }
                                var59_39 = v65;
                                try {
                                    v67 = new Object[1];
                                    v67[0] = var24_15;
                                    v68 = new Object[5];
                                    v68[4] = var26_16;
                                    v68[3] = qx_.L;
                                    v68[2] = var57_38;
                                    v68[1] = var55_37;
                                    v68[0] = var59_39;
                                    q6.a(v67).j(v68);
                                    break block64;
lbl294:
                                    // 2 sources

                                    v69 = new Object[1];
                                    v69[0] = var24_15;
                                    v70 = new Object[5];
                                    v70[4] = var26_16;
                                    v70[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var4_5);
                                    v70[2] = var57_38;
                                    v70[1] = var55_37;
                                    v70[0] = var54_36;
                                    q6.a(v69).j(v70);
                                }
                                catch (NumberFormatException v71) {
                                    throw StringDecryptor.a("r", (Object)v71, (long)-7104878897577359982L, (long)var4_5);
                                }
                            }
                            try {
                                v72 = new Object[7];
                                v72[6] = var51_34;
                                v72[5] = var49_33;
                                v72[4] = var14_10;
                                v72[3] = var47_32;
                                v72[2] = var45_31;
                                v72[1] = (double)var6_4;
                                v72[0] = (double)var3_3;
                                if (!i3.e(v72)) continue;
                                wo.j.o = dI.IBeam;
                                continue;
                            }
                            catch (NumberFormatException v73) {
                                throw StringDecryptor.a("r", (Object)v73, (long)-7104878897577359982L, (long)var4_5);
                            }
                        }
                        try {
                            if (!this.j) break block65;
                            v74 = "Add";
                            break block66;
                        }
                        catch (NumberFormatException v75) {
                            throw StringDecryptor.a("r", (Object)v75, (long)-7104878897577359982L, (long)var4_5);
                        }
                    }
                    v74 = "Save";
                }
                var43_28 = v74;
                var44_30 = var40_19 + hS.a * 6.0;
                v76 = new Object[1];
                v76[0] = var40_19;
                var46_40 = this.b(v76);
                v77 = new Object[1];
                v77[0] = var24_15;
                v78 = new Object[2];
                v78[1] = "Cancel";
                v78[0] = var20_13;
                var48_41 = q6.a(v77).f(v78) + hS.a * 6.0;
                v79 = new Object[1];
                v79[0] = var24_15;
                v80 = new Object[2];
                v80[1] = var43_28;
                v80[0] = var20_13;
                var50_42 = q6.a(v79).f(v80) + hS.a * 6.0;
                try {
                    v81 = this.b + this.d * 0.25 - var48_41 * 0.5;
                    v82 = var46_40;
                    v83 = var48_41;
                    v84 = var44_30;
                    v85 = 15;
                    v86 = StringDecryptor.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)var4_5) != false ? hS.a * 6.0 : 0.0;
                }
                catch (NumberFormatException v87) {
                    throw StringDecryptor.a("r", (Object)v87, (long)-7104878897577359982L, (long)var4_5);
                }
                try {
                    v88 = new Object[8];
                    v88[7] = StringDecryptor.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)var4_5);
                    v88[6] = var16_11;
                    v88[5] = v86;
                    v88[4] = v85;
                    v88[3] = v84;
                    v88[2] = v83;
                    v88[1] = v82;
                    v88[0] = v81;
                    qj_.n(v88);
                    v89 = this.b + this.d * 0.75 - var50_42 * 0.5;
                    v90 = var46_40;
                    v91 = var50_42;
                    v92 = var44_30;
                    v93 = 15;
                    if (StringDecryptor.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)var4_5) == false) break block67;
                    v94 = hS.a * 6.0;
                    break block68;
                }
                catch (NumberFormatException v95) {
                    throw StringDecryptor.a("r", (Object)v95, (long)-7104878897577359982L, (long)var4_5);
                }
            }
            v94 = 0.0;
        }
        v96 = new Object[8];
        v96[7] = StringDecryptor.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)var4_5);
        v96[6] = var16_11;
        v96[5] = v94;
        v96[4] = v93;
        v96[3] = v92;
        v96[2] = v91;
        v96[1] = v90;
        v96[0] = v89;
        qj_.n(v96);
        v97 = new Object[1];
        v97[0] = var24_15;
        v98 = new Object[1];
        v98[0] = var24_15;
        v99 = new Object[2];
        v99[1] = "Cancel";
        v99[0] = var20_13;
        v100 = new Object[5];
        v100[4] = var26_16;
        v100[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var4_5);
        v100[2] = var46_40 + var44_30 * 0.5 - var40_19 * 0.5;
        v100[1] = this.b + this.d * 0.25 - q6.a(v98).f(v99) * 0.5;
        v100[0] = "Cancel";
        q6.a(v97).j(v100);
        v101 = new Object[1];
        v101[0] = var24_15;
        v102 = new Object[1];
        v102[0] = var24_15;
        v103 = new Object[2];
        v103[1] = var43_28;
        v103[0] = var20_13;
        v104 = new Object[5];
        v104[4] = var26_16;
        v104[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var4_5);
        v104[2] = var46_40 + var44_30 * 0.5 - var40_19 * 0.5;
        v104[1] = this.b + this.d * 0.75 - q6.a(v102).f(v103) * 0.5;
        v104[0] = var43_28;
        q6.a(v101).j(v104);
        v105 = new Object[1];
        v105[0] = var12_9;
        qj_.d(v105);
        v106 = new Object[1];
        v106[0] = var24_15;
        v107 = new Object[1];
        v107[0] = var22_14;
        q6.a(v106).n(v107);
    }
    // removed duplicate method

    // removed duplicate method

    private double b(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = d + hS.a * 4.0;
        double d10 = hS.a * 4.0;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = d;
        return this.a(objectArray2) + 4.0 * d9 + 3.0 * d10 + hS.a * 8.0;
    }

    private double c(Object[] objectArray) {
        double d = (Double)objectArray[0];
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = d;
        return this.b(objectArray2) - this.c + (d + hS.a * 6.0) + hS.a * 8.0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean d(Object[] var1_1) {
        Object v0 = null;
        Object[] v1 = new Object[0];
        Object[] v2 = new Object[0];
        Object[] v3 = new Object[0];
        Object[] v4 = new Object[0];
        long var11_8 = 0L;
        Object var13_9 = null;
        Object var14_10 = null;
        Object var14_11 = null;
        long var2_2 = 0L;
        Object var4_4 = null;
        Object var5_3 = null;
        Object var6_5 = null;
        long var7_6 = 0L;
        long var9_7 = 0L;
        block25: {
            block26: {
                var2_2 = (Long)var1_1[0];
                var5_3 = (Integer)var1_1[1];
                var4_4 = (Integer)var1_1[2];
                var6_5 = (Integer)var1_1[3];
                v0 = var2_2;
                var7_6 = v0 ^ 103140485781379L;
                var9_7 = v0 ^ 0L;
                var11_8 = v0 ^ 99610349451117L;
                var13_9 = StringDecryptor.a("r", (long)-5432875402791823782L, (long)var2_2);
                if (this.m < 0) {
                    v1 = new Object[4];
                    v1[3] = var6_5;
                    v1[2] = var4_4;
                    v1[1] = var5_3;
                    v1[0] = var9_7;
                    return super.d(v1);
                }
                if (var5_3 == 259) {
                    if (!this.k[this.m].isEmpty()) {
                        this.k[this.m] = this.k[this.m].substring(0, this.k[this.m].length() - 1);
                    }
                    break block25;
                }
                if (var5_3 != 257) { /* pseudo: GOTO lbl_1000 */ }
                v2 = new Object[1];
                v2[0] = var11_8;
                this.f(v2);
                break block25;
lbl_1000:
                // 1 sources

                {
                    if (var5_3 != 258) break block26;
                }
                this.m = (this.m + 1) % 4;
                break block25;
            }
            try {
                if (var5_3 != 86) break block25;
                v3 = new Object[2];
                v3[1] = var7_6;
                v3[0] = 341;
                if (th_.a(v3) && (var14_10 = GLFW.glfwGetClipboardString((long)i3.l.getWindow().handle())) != null && !var14_10.isEmpty()) {
                    // pseudo: var14_10.replace("\n", "").replace("\r", "").chars().forEach((IntConsumer)LambdaMetafactory.metafactory(null, null, null, (I)V, lambda$keyPressed$0(int ), (I)V)((i3)this));
                }
            }
            catch (Exception var14_11) {
                // empty catch block
            }
        }
        v4 = new Object[4];
        v4[3] = var6_5;
        v4[2] = var4_4;
        v4[1] = var5_3;
        v4[0] = var9_7;
        return super.d(v4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void f(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object[] v13 = new Object[0];
        Object[] v14 = new Object[0];
        Object[] v15 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        Object var12_8 = null;
        Object var13_7 = null;
        Object var14_9 = null;
        Object var15_10 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block26: {
            block25: {
                var2_2 = (Long)var1_1[0];
                v0 = var2_2 = i3.o ^ var2_2;
                var4_3 = v0 ^ 109652809972638L;
                var6_4 = v0 ^ 17367814215746L;
                var8_5 = v0 ^ 12676508500198L;
                var10_6 = v0 ^ 77119029009801L;
                var13_7 = this.k[0].trim();
                var12_8 = StringDecryptor.a("r", (long)-8538848344384345153L, (long)var2_2);
                try {
                    v1 = var13_7.isEmpty();
                    if (var12_8 != false) {
                        if (v1 != 0) {
                            return;
                        }
                    }
                    // pseudo: GOTO lbl22
                }
                catch (NumberFormatException v2) {
                    throw StringDecryptor.a("r", (Object)v2, (long)-8632812112089739066L, (long)var2_2);
                }
                try {
                    v1 = Integer.parseInt(this.k[1].trim());
lbl22:
                    // 2 sources

                    var14_9 = v1;
                }
                catch (NumberFormatException var15_10) {
                    return;
                }
                try {
                    v3 = var14_9;
                    v4 = 1;
                    if (var12_8 == false) break block25;
                }
                catch (NumberFormatException v5) {
                    try {
                        throw StringDecryptor.a("r", (Object)v5, (long)-8632812112089739066L, (long)var2_2);
                    }
                    catch (NumberFormatException v6) {
                        try {
                            throw StringDecryptor.a("r", (Object)v6, (long)-8632812112089739066L, (long)var2_2);
                        }
                        catch (NumberFormatException v7) {
                            throw StringDecryptor.a("r", (Object)v7, (long)-8632812112089739066L, (long)var2_2);
                        }
                    }
                }
                {
                    if (v3 < v4) return;
                    v3 = var14_9;
                }
                v4 = 65535;
            }
            if (v3 > v4) {
                return;
            }
            try {
                this.i.a = var13_7;
                this.i.b = var14_9;
                this.i.d = this.k[2].trim();
                this.i.e = this.k[3];
                if (var12_8 == false) return;
                v8 = this.j;
            }
            catch (NumberFormatException v9) {
                throw StringDecryptor.a("r", (Object)v9, (long)-8632812112089739066L, (long)var2_2);
            }
            try {
                if (!v8) break block26;
            }
            catch (NumberFormatException v10) {
                try {
                    throw StringDecryptor.a("r", (Object)v10, (long)-8632812112089739066L, (long)var2_2);
                }
                catch (NumberFormatException v11) {
                    try {
                        throw StringDecryptor.a("r", (Object)v11, (long)-8632812112089739066L, (long)var2_2);
                    }
                    catch (NumberFormatException v12) {
                        throw StringDecryptor.a("r", (Object)v12, (long)-8632812112089739066L, (long)var2_2);
                    }
                }
            }
            {
                v13 = new Object[2];
                v13[1] = this.i;
                v13[0] = var6_4;
                if (StringDecryptor.a("r", (Object)new Object[0], (long)-8511476156798119666L, (long)var2_2).a(v13)) break block26;
                return;
            }
        }
        v14 = new Object[2];
        v14[1] = var8_5;
        v14[0] = this.i;
        StringDecryptor.a("r", (Object)new Object[0], (long)-8511476156798119666L, (long)var2_2).d(v14);
        i3.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
        v15 = new Object[2];
        v15[1] = var10_6;
        v15[0] = new iZ(this.h, var4_3);
        wo.j.a(v15);
    }

    private /* synthetic */ void lambda$keyPressed$0(int n) {
        long l = o ^ 0x71BE328AB091L;
        long l10 = l ^ 0x175C5E99C71CL;
        Object[] objectArray = new Object[2];
        objectArray[1] = (int)((char)n);
        objectArray[0] = l10;
        this.d(objectArray);
    }

    static {
        o = 66695185402504L;
        r = new HashMap(13);
        g = new String[]{"Address", "Port", "Username", "Password"};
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

