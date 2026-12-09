/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dv_;
import dev.boze.client.hS;
import dev.boze.client.kb_;
import dev.boze.client.q6;
import dev.boze.client.qc_;
import dev.boze.client.qj_;
import dev.boze.client.th_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.lwjgl.glfw.GLFW;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class h8
extends hS
implements MinecraftAccess {
    public String i = "";
    private boolean j = false;
    public boolean k = true;
    private double m;
    private double n;
    private double o;
    private double p;
    private static final Map s = new HashMap(13);

    public h8(String string, hS hS2, double d, double d9, double d10, double d11) {
        super(string, hS2, d, d9, d10, d11);
    }

    public boolean g(Object[] objectArray) {
        return this.j;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        long l16;
        long l17;
        long l18;
        int n;
        int n10;
        GuiGraphicsExtractor guiGraphicsExtractor;
        long l19;
        block15: {
            CallSite callSite;
            double d;
            double d9;
            dv_ dv_2;
            long l20;
            long l21;
            long l22;
            block16: {
                block14: {
                    l19 = (Long)objectArray[0];
                    guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                    n10 = (Integer)objectArray[2];
                    n = (Integer)objectArray[3];
                    float f = ((Float)objectArray[4]).floatValue();
                    long l23 = l19;
                    l18 = l23 ^ 0x78A65755D918L;
                    l22 = l23 ^ 0x162A829FA522L;
                    long l24 = l23 ^ 0x1115EA8D80F4L;
                    long l25 = l23 ^ 0x628A06C3C0B3L;
                    l17 = l23 ^ 0x369141A5F9E5L;
                    l16 = l23 ^ 0x60D8FB84C0FAL;
                    l15 = l23 ^ 0x673732B58DD8L;
                    l14 = l23 ^ 0x6BF0D72E5C25L;
                    l21 = l23 ^ 0x65940391D5FFL;
                    l13 = l23 ^ 0x7AA03220802L;
                    l12 = l23 ^ 0x2E058EC17720L;
                    l11 = l23 ^ 0x6CDCCBF78B20L;
                    l10 = l23 ^ 0x28D5457A569FL;
                    l = l23 ^ 0x67DB84E8A30EL;
                    l20 = l23 ^ 0xFAE3E5EFDD0L;
                    CallSite callSite2 = StringDecryptor.a("r", (long)1645763996055601478L, (long)l19);
                    if (!this.j) {
                        return;
                    }
                    qj_.c(new Object[0]);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l10;
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l24;
                    objectArray3[0] = a * 0.5;
                    q6.a(objectArray2).k(objectArray3);
                    Object[] objectArray4 = new Object[7];
                    objectArray4[6] = this.g;
                    objectArray4[5] = this.f;
                    objectArray4[4] = l14;
                    objectArray4[3] = this.e;
                    objectArray4[2] = this.d;
                    objectArray4[1] = (double)n;
                    objectArray4[0] = (double)n10;
                    if (!h8.f(objectArray4)) break block15;
                    try {
                        Object[] objectArray5 = new Object[2];
                        objectArray5[1] = l25;
                        objectArray5[0] = a * 0.5;
                        qc_.b(objectArray5);
                        dv_2 = dv_.LOCK;
                        Object[] objectArray6 = new Object[1];
                        objectArray6[0] = l20;
                        d9 = this.m = this.d + this.f - dv_.LOCK.a(objectArray6) - a * 6.0;
                        Object[] objectArray7 = new Object[1];
                        objectArray7[0] = l22;
                        d = this.n = this.e + this.g * 0.5 - qc_.a(objectArray7) * 0.5;
                        if (!kb_.d) break block14;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    callSite = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l19);
                    break block16;
                }
                callSite = StringDecryptor.a("r", (Object)new Object[0], (long)1453055346187997700L, (long)l19);
            }
            Object[] objectArray8 = new Object[4];
            objectArray8[3] = callSite;
            objectArray8[2] = l21;
            objectArray8[1] = d;
            objectArray8[0] = d9;
            dv_2.a(objectArray8);
            Object[] objectArray9 = new Object[1];
            objectArray9[0] = l20;
            this.o = dv_.LOCK.a(objectArray9);
            Object[] objectArray10 = new Object[1];
            objectArray10[0] = l22;
            this.p = qc_.a(objectArray10);
        }
        if (StringDecryptor.a("r", (Object)new Object[0], (long)1662621187200841189L, (long)l19) != false) {
            Object[] objectArray11 = new Object[8];
            objectArray11[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1528678256491428829L, (long)l19);
            objectArray11[6] = l15;
            objectArray11[5] = this.g * 0.5;
            objectArray11[4] = 15;
            objectArray11[3] = this.g;
            objectArray11[2] = this.f;
            objectArray11[1] = this.e;
            objectArray11[0] = this.d;
            qj_.n(objectArray11);
        } else {
            Object[] objectArray12 = new Object[6];
            objectArray12[5] = StringDecryptor.a("r", (Object)new Object[0], (long)1528678256491428829L, (long)l19);
            objectArray12[4] = this.g;
            objectArray12[3] = this.f;
            objectArray12[2] = this.e;
            objectArray12[1] = l13;
            objectArray12[0] = this.d;
            qj_.g(objectArray12);
        }
        String string = this.i + (System.currentTimeMillis() % 1000L > 500L ? "_" : "");
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l10;
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l10;
        Object[] objectArray15 = new Object[2];
        objectArray15[1] = this.i;
        objectArray15[0] = l12;
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l10;
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l18;
        Object[] objectArray18 = new Object[5];
        objectArray18[4] = l;
        objectArray18[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l19);
        objectArray18[2] = this.e + this.g * 0.5 - q6.a(objectArray16).h(objectArray17) * 0.5;
        objectArray18[1] = this.d + this.f * 0.5 - q6.a(objectArray14).f(objectArray15) * 0.5;
        objectArray18[0] = string;
        q6.a(objectArray13).j(objectArray18);
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l16;
        qj_.d(objectArray19);
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l10;
        Object[] objectArray21 = new Object[2];
        objectArray21[1] = l11;
        objectArray21[0] = guiGraphicsExtractor;
        q6.a(objectArray20).o(objectArray21);
        Object[] objectArray22 = new Object[7];
        objectArray22[6] = this.g;
        objectArray22[5] = this.f;
        objectArray22[4] = l14;
        objectArray22[3] = this.e;
        objectArray22[2] = this.d;
        objectArray22[1] = (double)n;
        objectArray22[0] = (double)n10;
        if (!h8.f(objectArray22)) return;
        Object[] objectArray23 = new Object[1];
        objectArray23[0] = l17;
        qc_.d(objectArray23);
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        int n = (Integer)objectArray[2];
        double d10 = (Double)objectArray[3];
        double d11 = (Double)objectArray[4];
        long l = (Long)objectArray[5];
        long l10 = l;
        long l11 = l10 ^ 0x23217172003DL;
        long l12 = l10 ^ 0L;
        CallSite callSite = StringDecryptor.a("r", (long)5390427718009085278L, (long)l);
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = this.g;
        objectArray2[5] = this.f;
        objectArray2[4] = l11;
        objectArray2[3] = this.e;
        objectArray2[2] = this.d;
        objectArray2[1] = d9;
        objectArray2[0] = d;
        boolean bl = h8.f(objectArray2);
        if (callSite != null) {
            block18: {
                try {
                    if (!bl) break block18;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                boolean bl2 = kb_.d;
                if (bl2) break block18;
                int n10 = n;
                if (n10 != 0) break block18;
                this.d += d10;
                this.e += d11;
                kb_.e = this.d;
                kb_.f = this.e;
                return true;
            }
            Object[] objectArray3 = new Object[6];
            objectArray3[5] = l12;
            objectArray3[4] = d11;
            objectArray3[3] = d10;
            objectArray3[2] = n;
            objectArray3[1] = d9;
            objectArray3[0] = d;
            bl = super.b(objectArray3);
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean d(Object[] var1_1) {
        Object v0 = null;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v16 = null;
        Object v19 = null;
        Object[] v2 = new Object[0];
        Object v22 = null;
        Object[] v26 = new Object[0];
        Object[] v28 = new Object[0];
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object v34 = null;
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v41 = null;
        Object v42 = null;
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object[] v48 = new Object[0];
        Object v49 = null;
        boolean v5 = false;
        Object[] v52 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var11_8 = 0L;
        long var13_9 = 0L;
        Object var15_10 = null;
        Object var16_11 = null;
        Object var17_12 = null;
        Object var2_4 = null;
        Object var3_3 = null;
        Object var4_5 = null;
        long var5_2 = 0L;
        long var7_6 = 0L;
        long var9_7 = 0L;
        block121: {
            block119: {
                block118: {
                    block116: {
                        block120: {
                            block115: {
                                var5_2 = (Long)var1_1[0];
                                var3_3 = (Integer)var1_1[1];
                                var2_4 = (Integer)var1_1[2];
                                var4_5 = (Integer)var1_1[3];
                                v0 = var5_2;
                                var7_6 = v0 ^ 118303559203952L;
                                var9_7 = v0 ^ 88135219653350L;
                                var11_8 = v0 ^ 0L;
                                var13_9 = v0 ^ 37976092028117L;
                                var15_10 = StringDecryptor.a("r", (long)-2565086930743571466L, (long)var5_2);
                                v1 = new Object[1];
                                v1[0] = var9_7;
                                if (wo.j.a(v1) != null) {
                                    v2 = new Object[4];
                                    v2[3] = var4_5;
                                    v2[2] = var2_4;
                                    v2[1] = var3_3;
                                    v2[0] = var11_8;
                                    return super.d(v2);
                                }
                                try {
                                    if (var3_3 == 70) {
                                    }
                                    // pseudo: GOTO lbl_1000
                                }
                                catch (MatchException v3) {
                                    throw v3;
                                }
                                catch (MatchException v4) {
                                    throw v4;
                                }
                                if ((var4_5 & 10) != 0) {
                                    v5 = true;
                                } else {
                                // 2 sources

                                {
                                    v5 = false;
                                }
                                var16_11 = v5;
                                try {
                                    if (var3_3 == 257) break block115;
                                }
                                catch (MatchException v6) {
                                    throw v6;
                                }
                                catch (MatchException v7) {
                                    throw v7;
                                }
                                if (!var16_11) break block120;
                            }
                            try {
                                v8 = this;
                                v9 = this.j;
                            }
                            catch (MatchException v10) {
                                throw v10;
                            }
                            catch (MatchException v11) {
                                throw v11;
                            }
                            v8.j = v9 == false;
                            this.i = "";
                            return true;
                        }
                        if (!this.j) {
                            block117: {
                                try {
                                    v12 = StringDecryptor.a("r", (Object)new Object[0], (long)-2335647977166259286L, (long)var5_2);
                                }
                                catch (MatchException v13) {
                                    throw v13;
                                }
                                catch (MatchException v14) {
                                    throw v14;
                                }
                                if (v12 == false) break block116;
                                v16 = var3_3;
                                if (v16 == 256) break block116;
                                v19 = var3_3;
                                if (v19 == 261) break block116;
                                v22 = this;
                                if (!v22.k) break block117;
                                this.k = false;
                                v26 = new Object[3];
                                v26[2] = var3_3;
                                v26[1] = true;
                                v26[0] = var13_9;
                                if (StringDecryptor.a("r", (Object)new Object[0], (long)-2468213498768721078L, (long)var5_2).b(v26)) {
                                    return true;
                                }
                            }
                            this.j = true;
                            this.i = "";
                        }
                    }
                    if (!this.j) {
                        v28 = new Object[4];
                        v28[3] = var4_5;
                        v28[2] = var2_4;
                        v28[1] = var3_3;
                        v28[0] = var11_8;
                        return super.d(v28);
                    }
                    try {
                        v29 = var3_3;
                        v30 = 259;
                    }
                    catch (MatchException v31) {
                        throw v31;
                    }
                    catch (MatchException v32) {
                        throw v32;
                    }
                    if (v29 != v30) break block118;
                    v34 = this.i.isEmpty();
                    if (v34 != false) return true;
                    this.i = this.i.substring(0, this.i.length() - 1);
                    return true;
                }
                if (var3_3 == 256) {
                    try {
                        this.j = false;
                        v37 = StringDecryptor.a("r", (Object)new Object[0], (long)-2539825379900750861L, (long)var5_2);
                    }
                    catch (MatchException v38) {
                        throw v38;
                    }
                    catch (MatchException v39) {
                        throw v39;
                    }
                    if (v37 != false) return true;
                    return false;
                }
                if (var3_3 == 261) {
                    this.i = "";
                    return true;
                }
                try {
                    v41 = var3_3;
                }
                catch (MatchException v42) {
                    throw v42;
                }
                catch (MatchException v43) {
                    throw v43;
                }
                var17_12 = GLFW.glfwGetKeyName((int)v41, (int)var2_4);
                if (var17_12 == null) return true;
                try {
                    v44 = var17_12.length();
                }
                catch (MatchException v45) {
                    throw v45;
                }
                catch (MatchException v46) {
                    throw v46;
                }
                if (v44 != 1) return true;
                v48 = new Object[2];
                v48[1] = var7_6;
                v48[0] = 340;
                v49 = th_.a(v48);
                if (v49) break block119;
                v52 = new Object[2];
                v52[1] = var7_6;
                v52[0] = 344;
                if (!th_.a(v52)) break block121;
            }
            var17_12 = var17_12.toUpperCase();
        }
        this.i = this.i + var17_12;
        return true;
    }
}

}
