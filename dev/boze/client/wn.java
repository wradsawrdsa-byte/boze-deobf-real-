/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import dev.boze.client.du_;
import dev.boze.client.k3;
import dev.boze.client.of_;
import dev.boze.client.p_;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.qt_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class wn
extends Screen
implements MinecraftAccess {
    private static final qv_ a;
    private qv_ b = null;
    private double c;
    private double d;
    private double e;
    private double f;
    public double g;
    public double h;
    private static final long i;
    private static final Map m;

    public wn() {
        super(Component.literal("Break Reminder"));
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n10, float f) {
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void extractRenderState(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n10, float f) {
        block12: {
            boolean bl;
            block14: {
                block13: {
                    String[] stringArray;
                    block10: {
                        long l;
                        block11: {
                            long l10 = i ^ 0x87ADD0DF64EL;
                            l = l10 ^ 0x3794AB8C442AL;
                            this.g = n;
                            stringArray = ModeOption.a();
                            try {
                                this.h = n10;
                                p_.a(new Object[]{du_.GUI});
                                if (stringArray == null) break block10;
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
                                if (p_.a(new Object[0])) break block11;
                            }
                            p_.a(new Object[]{du_.WORLD});
                            return;
                        }
                        Object[] objectArray = new Object[4];
                        objectArray[3] = n10;
                        objectArray[2] = l;
                        objectArray[1] = n;
                        objectArray[0] = guiGraphicsExtractor;
                        this.b(objectArray);
                    }
                    try {
                        if (stringArray != null) break block12;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException3) {
                            throw new RuntimeException(matchException3);
                        }
                    }
                    {
                        if (!Module.u()) break block13;
                    }
                    bl = false;
                    break block14;
                }
                bl = true;
            }
            Module.r((boolean)bl);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        long l = (Long)objectArray[1];
        long l10 = (l = i ^ l) ^ 0x7629A1B30324L;
        CallSite callSite = StringDecryptor.a("r", (long)2319005814892967011L, (long)l);
        p_.a(new Object[]{du_.GUI});
        CallSite callSite2 = callSite;
        if (callSite2 != null) {
            block6: {
                try {
                    if (!p_.a(new Object[0])) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                p_.a(new Object[]{du_.WORLD});
                return;
            }
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = (int)this.h;
            objectArray2[2] = l10;
            objectArray2[1] = (int)this.g;
            objectArray2[0] = null;
            this.b(objectArray2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object[] v11 = new Object[0];
        Object[] v12 = new Object[0];
        Object[] v13 = new Object[0];
        Object[] v14 = new Object[0];
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object[] v28 = new Object[0];
        Object[] v29 = new Object[0];
        Object v3 = null;
        Object[] v30 = new Object[0];
        Object[] v31 = new Object[0];
        Object[] v32 = new Object[0];
        Object[] v33 = new Object[0];
        Object[] v34 = new Object[0];
        Object[] v35 = new Object[0];
        Object[] v4 = new Object[0];
        Object[] v5 = new Object[0];
        Object[] v6 = new Object[0];
        Object[] v7 = new Object[0];
        Object[] v8 = new Object[0];
        Object[] v9 = new Object[0];
        long var11_8 = 0L;
        long var13_9 = 0L;
        long var15_10 = 0L;
        long var17_11 = 0L;
        long var19_12 = 0L;
        long var21_13 = 0L;
        long var23_14 = 0L;
        long var25_15 = 0L;
        long var27_16 = 0L;
        Object var29_17 = null;
        long var2_4 = 0L;
        Object var30_18 = null;
        Object var32_19 = null;
        Object var34_20 = null;
        Object var36_21 = null;
        Object var37_22 = null;
        Object var38_23 = null;
        Object var39_24 = null;
        Object var40_25 = null;
        Object var41_26 = null;
        Object var42_27 = null;
        Object var44_28 = null;
        Object var46_29 = null;
        Object var48_30 = null;
        Object var4_5 = null;
        Object var50_31 = null;
        Object var52_32 = null;
        Object var54_33 = null;
        Object var56_34 = null;
        Object var58_35 = null;
        Object var5_2 = null;
        Object var60_36 = null;
        Object var62_37 = null;
        Object var64_38 = null;
        Object var66_39 = null;
        Object var68_40 = null;
        Object var6_3 = null;
        Object var70_41 = null;
        Object var72_42 = null;
        Object var74_43 = null;
        Object var76_44 = null;
        Object var77_45 = null;
        Object var78_46 = null;
        long var7_6 = 0L;
        Object var80_47 = null;
        Object var82_48 = null;
        Object var84_49 = null;
        Object var86_50 = null;
        Object var88_51 = null;
        Object var90_52 = null;
        Object var92_53 = null;
        long var9_7 = 0L;
        block47: {
            block46: {
                block45: {
                    block44: {
                        var5_2 = (GuiGraphicsExtractor)var1_1[0];
                        var6_3 = (Integer)var1_1[1];
                        var2_4 = (Long)var1_1[2];
                        var4_5 = (Integer)var1_1[3];
                        v0 = var2_4 = wn.i ^ var2_4;
                        var7_6 = v0 ^ 58661435964229L;
                        var9_7 = v0 ^ 23790637660236L;
                        var11_8 = v0 ^ 49634837553831L;
                        var13_9 = v0 ^ 47052640563077L;
                        var15_10 = v0 ^ 109925252060541L;
                        var17_11 = v0 ^ 81735282502239L;
                        var19_12 = v0 ^ 36424320493949L;
                        var21_13 = v0 ^ 31923543946423L;
                        var23_14 = v0 ^ 111227776988354L;
                        var25_15 = v0 ^ 102158277354153L;
                        var27_16 = v0 ^ 35835936521793L;
                        var29_17 = StringDecryptor.a("r", (long)-5422693564864978701L, (long)var2_4);
                        v1 = qj_.k;
                        if (var29_17 != null) {
                            block41: {
                                try {
                                    if (v1 != 0) break block41;
                                }
                                catch (MatchException v2) {
                                    throw v2;
                                }
                                catch (MatchException v3) {
                                    throw v3;
                                }
                                qj_.a(new Object[0]);
                            }
                            v1 = wn.l.getWindow().getGuiScaledWidth();
                        }
                        var30_18 = v1;
                        var32_19 = wn.l.getWindow().getGuiScaledHeight();
                        v4 = new Object[1];
                        v4[0] = var21_13;
                        var34_20 = StringDecryptor.a("r", (Object)v4, (long)-5464856608769350754L, (long)var2_4);
                        var36_21 = StringDecryptor.a("r", (Object)new Object[0], (long)-5649779709352280292L, (long)var2_4);
                        var37_22 = StringDecryptor.a("r", (Object)new Object[0], (long)-5301312362967382057L, (long)var2_4);
                        var38_23 = StringDecryptor.a("r", (Object)new Object[0], (long)-5294847907716808115L, (long)var2_4);
                        var39_24 = StringDecryptor.a("r", (Object)new Object[0], (long)-5298757777959931815L, (long)var2_4);
                        var40_25 = StringDecryptor.a("r", (Object)new Object[0], (long)-5290038115240919251L, (long)var2_4);
                        qj_.c(new Object[0]);
                        v5 = new Object[1];
                        v5[0] = var23_14;
                        var41_26 = q6.a(v5);
                        v6 = new Object[2];
                        v6[1] = var25_15;
                        v6[0] = (double)var34_20;
                        var41_26.k(v6);
                        v7 = new Object[2];
                        v7[1] = "Break Reminder";
                        v7[0] = var15_10;
                        var42_27 = var41_26.f(v7);
                        v8 = new Object[2];
                        v8[1] = "Why not take a break?";
                        v8[0] = var15_10;
                        var44_28 = var41_26.f(v8);
                        v9 = new Object[2];
                        v9[1] = "You can pause the game by pressing ESC.";
                        v9[0] = var15_10;
                        var46_29 = var41_26.f(v9);
                        v10 = new Object[1];
                        v10[0] = var7_6;
                        var48_30 = var41_26.h(v10);
                        var50_31 = Math.max(var42_27, Math.max(var44_28, var46_29));
                        var52_32 = 24.0 * var34_20;
                        var54_33 = 20.0 * var34_20;
                        var56_34 = var50_31 + var52_32 * 2.0 + var54_33;
                        var58_35 = var48_30 + 12.0 * var34_20;
                        var60_36 = var48_30 * 4.0 + 16.0 * var34_20;
                        var62_37 = var58_35 + var60_36;
                        var64_38 = 5.0 * var34_20;
                        var66_39 = (var30_18 - var56_34) / 2.0;
                        var68_40 = (var32_19 - var62_37) / 2.0;
                        v11 = new Object[6];
                        v11[5] = wn.a;
                        v11[4] = var32_19;
                        v11[3] = var30_18;
                        v11[2] = 0.0;
                        v11[1] = var17_11;
                        v11[0] = 0.0;
                        qj_.g(v11);
                        v12 = new Object[8];
                        v12[7] = var37_22;
                        v12[6] = var13_9;
                        v12[5] = var64_38;
                        v12[4] = 15;
                        v12[3] = var62_37;
                        v12[2] = var56_34;
                        v12[1] = var68_40;
                        v12[0] = var66_39;
                        qj_.n(v12);
                        v13 = new Object[8];
                        v13[7] = var36_21;
                        v13[6] = var13_9;
                        v13[5] = var64_38;
                        v13[4] = 3;
                        v13[3] = var58_35;
                        v13[2] = var56_34;
                        v13[1] = var68_40;
                        v13[0] = var66_39;
                        qj_.n(v13);
                        var70_41 = var66_39 + (var56_34 - var42_27) / 2.0;
                        var72_42 = var68_40 + (var58_35 - var48_30) / 2.0;
                        v14 = new Object[6];
                        v14[5] = (boolean)StringDecryptor.a("r", (Object)new Object[0], (long)-5253965136612898043L, (long)var2_4);
                        v14[4] = var40_25;
                        v14[3] = var72_42;
                        v14[2] = var70_41;
                        v14[1] = "Break Reminder";
                        v14[0] = var27_16;
                        var41_26.i(v14);
                        this.f = this.e = var48_30 + 2.0 * var34_20;
                        var74_43 = (var58_35 - this.f) / 2.0;
                        this.c = var66_39 + var56_34 - this.e - var74_43;
                        this.d = var68_40 + var74_43;
                        cfr_temp_0 = (double)var6_3 - this.c;
                        v15 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                        if (var29_17 == null) break block44;
                        try {
                            if (v15 >= 0) {
                            }
                            // pseudo: GOTO lbl_1000
                        }
                        catch (MatchException v16) {
                            throw v16;
                        }
                        catch (MatchException v17) {
                            throw v17;
                        }
                        cfr_temp_1 = (double)var6_3 - (this.c + this.e);
                        v15 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                    }
                    if (var29_17 == null) break block45;
                    try {
                        if (v15 <= 0) {
                        }
                        // pseudo: GOTO lbl_1000
                    }
                    catch (MatchException v18) {
                        throw v18;
                    }
                    catch (MatchException v19) {
                        throw v19;
                    }
                    cfr_temp_2 = (double)var4_5 - this.d;
                    v15 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                }
                if (var29_17 == null) break block46;
                try {
                    if (v15 >= 0) {
                    }
                    // pseudo: GOTO lbl_1000
                }
                catch (MatchException v20) {
                    throw v20;
                }
                catch (MatchException v21) {
                    throw v21;
                }
                cfr_temp_3 = (double)var4_5 - (this.d + this.f);
                v15 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
            }
            if (var29_17 != null) {
                // pseudo: if (v15 > 0) goto lbl_1000
lbl_1000:
                // 1 sources

                {
                    v15 = (double)true;
                    // pseudo: GOTO lbl190
                }
            }
            break block47;
lbl_1000:
            // 4 sources

            {
                v15 = (double)false;
            }
        }
        v22 = var76_44 = v15;
        if (var29_17 != null) {
            block42: {
                block43: {
                    try {
                        if (v22 == false) break block42;
                    }
                    catch (MatchException v23) {
                        throw v23;
                    }
                    catch (MatchException v24) {
                        throw v24;
                    }
                    v25 = this;
                    if (v25.b != null) break block43;
                    v28 = new Object[2];
                    v28[1] = var9_7;
                    v28[0] = 0.3;
                    this.b = var36_21.c(v28);
                }
                v29 = new Object[8];
                v29[7] = this.b;
                v29[6] = var13_9;
                v29[5] = this.e / 2.0;
                v29[4] = 15;
                v29[3] = this.f;
                v29[2] = this.e;
                v29[1] = this.d;
                v29[0] = this.c;
                qj_.n(v29);
            }
            v22 = var76_44;
        }
        var77_45 = v22 != false ? qx_.a : var40_25;
        v30 = new Object[2];
        v30[1] = "x";
        v30[0] = var15_10;
        var78_46 = var41_26.f(v30);
        var80_47 = this.c + (this.e - var78_46) / 2.0;
        var82_48 = this.d + (this.f - var48_30) / 2.0;
        v31 = new Object[6];
        v31[5] = false;
        v31[4] = var77_45;
        v31[3] = var82_48;
        v31[2] = var80_47;
        v31[1] = "x";
        v31[0] = var27_16;
        var41_26.i(v31);
        var84_49 = var68_40 + var58_35;
        var86_50 = var66_39 + (var56_34 - var44_28) / 2.0;
        var88_51 = var84_49 + var60_36 * 0.32 - var48_30 / 2.0;
        v32 = new Object[6];
        v32[5] = (boolean)StringDecryptor.a("r", (Object)new Object[0], (long)-5253965136612898043L, (long)var2_4);
        v32[4] = var38_23;
        v32[3] = var88_51;
        v32[2] = var86_50;
        v32[1] = "Why not take a break?";
        v32[0] = var27_16;
        var41_26.i(v32);
        var90_52 = var66_39 + (var56_34 - var46_29) / 2.0;
        var92_53 = var84_49 + var60_36 * 0.62 - var48_30 / 2.0;
        v33 = new Object[6];
        v33[5] = (boolean)StringDecryptor.a("r", (Object)new Object[0], (long)-5253965136612898043L, (long)var2_4);
        v33[4] = var39_24;
        v33[3] = var92_53;
        v33[2] = var90_52;
        v33[1] = "You can pause the game by pressing ESC.";
        v33[0] = var27_16;
        var41_26.i(v33);
        v34 = new Object[1];
        v34[0] = var11_8;
        qj_.d(v34);
        v35 = new Object[2];
        v35[1] = var19_12;
        v35[0] = var5_2;
        var41_26.o(v35);
        p_.a(new Object[]{du_.WORLD});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean mouseClicked(MouseButtonEvent var1_1, boolean var2_2) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        Object var10_7 = null;
        long var3_3 = 0L;
        long var5_4 = 0L;
        Object var7_6 = null;
        Object var8_5 = null;
        block28: {
            block29: {
                var3_3 = wn.i ^ 140139001103046L;
                var5_4 = var3_3 ^ 113248422062135L;
                var8_5 = var1_1.x();
                var7_6 = ModeOption.a();
                var10_7 = var1_1.y();
                try {
                    cfr_temp_0 = var8_5 - this.c;
                    v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                    if (var7_6 == null) break block28;
                }
                catch (MatchException v1) {
                    try {
                        throw new RuntimeException(v1);
                    }
                    catch (MatchException v2) {
                        try {
                            throw new RuntimeException(v2);
                        }
                        catch (MatchException v3) {
                            try {
                                throw new RuntimeException(v3);
                            }
                            catch (MatchException v4) {
                                try {
                                    throw new RuntimeException(v4);
                                }
                                catch (MatchException v5) {
                                    try {
                                        throw new RuntimeException(v5);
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
                                }
                            }
                        }
                    }
                }
                {
                    if (v0 < 0) break block29;
                    cfr_temp_1 = var8_5 - (this.c + this.e);
                    // pseudo: if ((cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1)) > 0) goto lbl65
                }
lbl_1000:
                // 1 sources

                {
                    cfr_temp_2 = var10_7 - this.d;
                    if ((cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1)) >= 0) {
                        cfr_temp_3 = var10_7 - (this.d + this.f);
                        if ((cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1)) <= 0) {
                            v9 = new Object[1];
                            v9[0] = var5_4;
                            this.c(v9);
                            return true;
                        }
                    }
                }
            }
            v0 = (double)super.mouseClicked(var1_1, var2_2);
        }
        try {
            if (Module.u() != false) return (boolean)v0;
            ModeOption.b((String[])new String[5]);
            return (boolean)v0;
        }
        catch (MatchException v10) {
            throw new RuntimeException(v10);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean keyPressed(KeyEvent keyEvent) {
        boolean bl;
        block5: {
            block6: {
                long l = i ^ 0x1A2F4B3CE012L;
                String[] stringArray = ModeOption.a();
                try {
                    bl = keyEvent.isEscape();
                    if (stringArray == null) break block5;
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
                    if (!bl) break block6;
                }
                k3.x.a(new Object[0]);
                of_.a.a(new Object[0]);
                wn.l.gui.setScreen(new PauseScreen(true));
                return true;
            }
            bl = super.keyPressed(keyEvent);
        }
        return bl;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }

    private void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = i ^ l;
        StringDecryptor.a("\u00fd", (Object)k3.x, (Object)new Object[0], (long)-5909662000673389809L, (long)l);
        StringDecryptor.a("\u00fd", (Object)of_.a, (Object)new Object[0], (long)-5803227573415293112L, (long)l);
        wn.l.gui.setScreen(null);
    }

    static {
        i = 14602102151092L;
        long l = i ^ 0x1943AEA25E79L;
        long l10 = l ^ 0x55AC8FB772A2L;
        m = new HashMap(13);
        a = new qv_(new qt_(0, 0, 0), 0.5f, l10, 0.0f);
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

