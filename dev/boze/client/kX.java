/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.ba_;
import dev.boze.client.kf_;
import dev.boze.client.nM;
import dev.boze.client.oe_;
import dev.boze.client.q6;
import dev.boze.client.qb_;
import dev.boze.client.qj_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import dev.boze.client.uW;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.PlayerFaceExtractor;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.ReadOnlyScoreInfo;
import net.minecraft.world.scores.ScoreHolder;
import net.minecraft.world.scores.Scoreboard;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class kX
extends kf_
implements oe_ {
    public static final kX K;
    private final IntOption L;
    private final ModeOption M;
    private final BooleanOption N;
    private final rt_ O;
    private final BooleanOption P;
    private final rt_ Q;
    private final rt_ R;
    private final rt_ S;
    private final rt_ T;
    private double U;
    private double V;
    private static final long W;
    private static final Map Z;

    public kX() {
        long l;
        long l10 = l = W ^ 0x6C00AF24D5DEL;
        long l11 = l10 ^ 0x3D704D87FFBCL;
        int n = (int)(l11 >>> 48);
        int n10 = (int)(l11 << 16 >>> 32);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x5F0E31D68FEL;
        long l13 = l10 ^ 0x5DB89ECE1A1FL;
        long l14 = l10 ^ 0x453A5330EBDDL;
        super((short)n, n10, n11, "Target", "Shows the target", 150.0, 50.0);
        this.L = new IntOption("Range", 30, 3, 250, 1, "Max range to show target");
        this.M = new ModeOption("Health", ba_.Bar, "Health display mode");
        this.N = new BooleanOption("Custom", false, "Use custom theme settings");
        this.O = new rt_(l12, "Name", qx_.a, "Name color", (Option)this.N);
        this.P = new BooleanOption("Shadow", false, l14, "Text shadow", (Option)this.N);
        this.Q = new rt_("Health", qx_.g, "Health color");
        this.R = new rt_("HealthBar", qx_.R, "Health bar background color");
        this.S = new rt_("Absorption", qx_.S, "Absorption color");
        this.T = new rt_("AbsorptionBar", qx_.T, "Absorption bar background color");
        Object[] objectArray = new Object[2];
        objectArray[1] = l13;
        objectArray[0] = 0.5;
        this.x.c(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] var1_1) {
        Object v0 = null;
        Object[] v1 = new Object[0];
        Object[] v10 = new Object[0];
        Object[] v100 = new Object[0];
        Object[] v11 = new Object[0];
        Object[] v12 = new Object[0];
        Object[] v13 = new Object[0];
        Object[] v14 = new Object[0];
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object[] v19 = new Object[0];
        Object v2 = null;
        Object[] v20 = new Object[0];
        Object[] v21 = new Object[0];
        Object[] v22 = new Object[0];
        Object[] v23 = new Object[0];
        Object[] v24 = new Object[0];
        Object[] v25 = new Object[0];
        Object[] v26 = new Object[0];
        Object[] v27 = new Object[0];
        Object[] v28 = new Object[0];
        Object[] v29 = new Object[0];
        Object v3 = null;
        Object[] v30 = new Object[0];
        Object[] v31 = new Object[0];
        Object[] v32 = new Object[0];
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object v37 = null;
        Object v4 = null;
        Object[] v40 = new Object[0];
        Object[] v41 = new Object[0];
        Object[] v42 = new Object[0];
        Object[] v43 = new Object[0];
        Object v44 = null;
        Object v45 = null;
        Object[] v46 = new Object[0];
        Object[] v47 = new Object[0];
        Object[] v48 = new Object[0];
        Object[] v49 = new Object[0];
        Object[] v50 = new Object[0];
        Object v51 = null;
        Object v52 = null;
        Object[] v53 = new Object[0];
        Object v54 = null;
        Object[] v55 = new Object[0];
        Object v56 = null;
        Object v57 = null;
        Object v58 = null;
        Object v59 = null;
        Object v6 = null;
        Object v60 = null;
        Object v61 = null;
        Object v62 = null;
        Object[] v63 = new Object[0];
        Object v64 = null;
        Object v65 = null;
        Object v66 = null;
        Object v67 = null;
        Object v68 = null;
        Object[] v69 = new Object[0];
        Object[] v70 = new Object[0];
        Object[] v71 = new Object[0];
        Object[] v72 = new Object[0];
        Object[] v73 = new Object[0];
        Object v74 = null;
        Object v75 = null;
        Object v76 = null;
        Object v79 = null;
        Object v8 = null;
        Object[] v81 = new Object[0];
        Object[] v82 = new Object[0];
        Object v83 = null;
        Object v84 = null;
        Object v85 = null;
        Object v86 = null;
        Object[] v88 = new Object[0];
        Object[] v89 = new Object[0];
        Object v9 = null;
        Object[] v90 = new Object[0];
        Object[] v91 = new Object[0];
        Object[] v92 = new Object[0];
        Object v93 = null;
        Object v94 = null;
        Object v95 = null;
        Object v96 = null;
        Object v97 = null;
        Object v98 = null;
        Object v99 = null;
        long var11_7 = 0L;
        long var13_8 = 0L;
        long var15_9 = 0L;
        long var17_10 = 0L;
        long var19_11 = 0L;
        long var21_12 = 0L;
        long var23_13 = 0L;
        long var25_14 = 0L;
        long var27_15 = 0L;
        long var29_16 = 0L;
        long var2_2 = 0L;
        Object var31_20 = null;
        Object var31_21 = null;
        Object var31_22 = null;
        Object var32_23 = null;
        Object var32_24 = null;
        Object var32_25 = null;
        Object var33_26 = null;
        Object var34_46 = null;
        Object var35_27 = null;
        Object var36_47 = null;
        Object var37_28 = null;
        Object var38_18 = null;
        Object var39_17 = null;
        Object var40_19 = null;
        Object var42_29 = null;
        Object var43_30 = null;
        boolean var44_31 = false;
        Object var45_32 = null;
        Object var46_33 = null;
        Object var48_34 = null;
        Object var4_3 = null;
        Object var50_35 = null;
        Object var52_36 = null;
        Object var54_37 = null;
        Object var56_38 = null;
        Object var58_39 = null;
        long var5_4 = 0L;
        Object var60_40 = null;
        Object var60_41 = null;
        Object var61_42 = null;
        Object var62_43 = null;
        Object var62_44 = null;
        Object var63_45 = null;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block142: {
            block144: {
                block138: {
                    block143: {
                        block137: {
                            block136: {
                                block134: {
                                    block135: {
                                        block141: {
                                            block133: {
                                                block140: {
                                                    block132: {
                                                        block131: {
                                                            block130: {
                                                                block139: {
                                                                    block128: {
                                                                        block127: {
                                                                            var2_2 = (Long)var1_1[0];
                                                                            var4_3 = (GuiGraphicsExtractor)var1_1[1];
                                                                            v0 = var2_2;
                                                                            var5_4 = v0 ^ 48832421252934L;
                                                                            var7_5 = v0 ^ 28862062446299L;
                                                                            var9_6 = v0 ^ 135926657432569L;
                                                                            var11_7 = v0 ^ 29246134977891L;
                                                                            var13_8 = v0 ^ 135009990861182L;
                                                                            var15_9 = v0 ^ 26411641879116L;
                                                                            var17_10 = v0 ^ 91697474739804L;
                                                                            var19_11 = v0 ^ 53876145232865L;
                                                                            var21_12 = v0 ^ 127906343215137L;
                                                                            var23_13 = v0 ^ 136454285082817L;
                                                                            var25_14 = v0 ^ 22747422839635L;
                                                                            var27_15 = v0 ^ 63377432250946L;
                                                                            var29_16 = v0 ^ 17150374821820L;
                                                                            v1 = new Object[1];
                                                                            v1[0] = var21_12;
                                                                            var39_17 = uW.a(v1);
                                                                            var38_18 = StringDecryptor.a("r", (long)-8943191425606346266L, (long)var2_2);
                                                                            if (var39_17 == null) break block127;
                                                                            try {
                                                                                v2 = kX.l;
                                                                            }
                                                                            catch (MatchException v3) {
                                                                                throw v3;
                                                                            }
                                                                            catch (MatchException v4) {
                                                                                throw v4;
                                                                            }
                                                                            if (v2.player.connection.getPlayerInfo(var39_17.getUUID()) == null) break block127;
                                                                            cfr_temp_0 = kX.l.player.distanceTo(var39_17) - (float)this.L.a(new Object[0]).intValue();
                                                                            v6 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                                            if (v6 <= 0) break block139;
                                                                        }
                                                                        try {
                                                                            if (!(kX.l.gui.screen() instanceof wo)) break block128;
                                                                        }
                                                                        catch (MatchException v8) {
                                                                            throw v8;
                                                                        }
                                                                        catch (MatchException v9) {
                                                                            throw v9;
                                                                        }
                                                                        if (wo.j.k) {
                                                                            block129: {
                                                                                v10 = new Object[1];
                                                                                v10[0] = var23_13;
                                                                                v11 = new Object[2];
                                                                                v11[1] = "Example42";
                                                                                v11[0] = var13_8;
                                                                                this.U = q6.a(v10).f(v11);
                                                                                v12 = new Object[1];
                                                                                v12[0] = var23_13;
                                                                                v13 = new Object[1];
                                                                                v13[0] = var5_4;
                                                                                this.V = q6.a(v12).h(v13);
                                                                                v14 = new Object[1];
                                                                                v14[0] = var11_7;
                                                                                StringDecryptor.a("\u00fd", (Object)this, (Object)v14, (long)-8991434789531350543L, (long)var2_2);
                                                                                if (nM.x.ac.a().booleanValue()) {
                                                                                    try {
                                                                                        v15 = this.y.a();
                                                                                    }
                                                                                    catch (MatchException v16) {
                                                                                        throw v16;
                                                                                    }
                                                                                    catch (MatchException v17) {
                                                                                        throw v17;
                                                                                    }
                                                                                    if (!v15) break block129;
                                                                                    v19 = new Object[1];
                                                                                    v19[0] = var25_14;
                                                                                    v20 = new Object[1];
                                                                                    v20[0] = var19_11;
                                                                                    v21 = new Object[1];
                                                                                    v21[0] = var15_9;
                                                                                    v22 = new Object[7];
                                                                                    v22[6] = var29_16;
                                                                                    v22[5] = Float.valueOf(1.0f);
                                                                                    v22[4] = qx_.a.b.a(v21);
                                                                                    v22[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)var2_2);
                                                                                    v22[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)var2_2);
                                                                                    v22[1] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v20, (long)-9061550572622596681L, (long)var2_2);
                                                                                    v22[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v19, (long)-9129062782000685416L, (long)var2_2);
                                                                                    qb_.a.r(v22);
                                                                                }
                                                                            }
                                                                            if (this.y.a().booleanValue()) {
                                                                                v23 = new Object[1];
                                                                                v23[0] = var25_14;
                                                                                v24 = new Object[1];
                                                                                v24[0] = var19_11;
                                                                                v25 = new Object[6];
                                                                                v25[5] = nM.x.ab.a(new Object[0]);
                                                                                v25[4] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)var2_2);
                                                                                v25[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)var2_2);
                                                                                v25[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v24, (long)-9061550572622596681L, (long)var2_2);
                                                                                v25[1] = var17_10;
                                                                                v25[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v23, (long)-9129062782000685416L, (long)var2_2);
                                                                                qj_.g(v25);
                                                                            }
                                                                        }
                                                                    }
                                                                    return;
                                                                }
                                                                v26 = new Object[1];
                                                                v26[0] = var23_13;
                                                                v27 = new Object[2];
                                                                v27[1] = StringDecryptor.a("\u00fd", (Object)var39_17.getName(), (long)-9023529591125735438L, (long)var2_2);
                                                                v27[0] = var13_8;
                                                                v28 = new Object[1];
                                                                v28[0] = var23_13;
                                                                v29 = new Object[2];
                                                                v29[1] = "Example42";
                                                                v29[0] = var13_8;
                                                                this.U = Math.max(q6.a(v26).f(v27), q6.a(v28).f(v29));
                                                                v30 = new Object[1];
                                                                v30[0] = var23_13;
                                                                v31 = new Object[1];
                                                                v31[0] = var5_4;
                                                                this.V = q6.a(v30).h(v31);
                                                                v32 = new Object[1];
                                                                v32[0] = var11_7;
                                                                StringDecryptor.a("\u00fd", (Object)this, (Object)v32, (long)-8991434789531350543L, (long)var2_2);
                                                                if (nM.x.ac.a().booleanValue()) {
                                                                    try {
                                                                        v33 = this.y.a();
                                                                    }
                                                                    catch (MatchException v34) {
                                                                        throw v34;
                                                                    }
                                                                    catch (MatchException v35) {
                                                                        throw v35;
                                                                    }
                                                                    if (!v33) break block130;
                                                                    v37 = nM.x.aa.a();
                                                                    if (!v37) break block130;
                                                                    v40 = new Object[1];
                                                                    v40[0] = var25_14;
                                                                    v41 = new Object[1];
                                                                    v41[0] = var19_11;
                                                                    v42 = new Object[1];
                                                                    v42[0] = var15_9;
                                                                    v43 = new Object[7];
                                                                    v43[6] = var29_16;
                                                                    v43[5] = Float.valueOf(1.0f);
                                                                    v43[4] = qx_.a.b.a(v42);
                                                                    v43[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)var2_2);
                                                                    v43[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)var2_2);
                                                                    v43[1] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v41, (long)-9061550572622596681L, (long)var2_2);
                                                                    v43[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v40, (long)-9129062782000685416L, (long)var2_2);
                                                                    qb_.a.r(v43);
                                                                }
                                                            }
                                                            if (this.y.a().booleanValue()) {
                                                                try {
                                                                    if (!nM.x.aa.a().booleanValue()) break block131;
                                                                }
                                                                catch (MatchException v44) {
                                                                    throw v44;
                                                                }
                                                                catch (MatchException v45) {
                                                                    throw v45;
                                                                }
                                                                v46 = new Object[1];
                                                                v46[0] = var25_14;
                                                                v47 = new Object[1];
                                                                v47[0] = var19_11;
                                                                v48 = new Object[6];
                                                                v48[5] = nM.x.ab.a(new Object[0]);
                                                                v48[4] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)var2_2);
                                                                v48[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)var2_2);
                                                                v48[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v47, (long)-9061550572622596681L, (long)var2_2);
                                                                v48[1] = var17_10;
                                                                v48[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v46, (long)-9129062782000685416L, (long)var2_2);
                                                                qj_.g(v48);
                                                            }
                                                        }
                                                        v49 = new Object[1];
                                                        v49[0] = var9_6;
                                                        var40_19 = StringDecryptor.a("\u00fd", (Object)this, (Object)v49, (long)-8986055061691023570L, (long)var2_2);
                                                        v50 = new Object[1];
                                                        v50[0] = var23_13;
                                                        v51 = q6.a(v50);
                                                        v52 = StringDecryptor.a("\u00fd", (Object)var39_17.getName(), (long)-9023529591125735438L, (long)var2_2);
                                                        v53 = new Object[1];
                                                        v53[0] = var25_14;
                                                        v54 = StringDecryptor.a("\u00fd", (Object)this, (Object)v53, (long)-9129062782000685416L, (long)var2_2) + var40_19 + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9221048033016621611L, (long)var2_2) * 2.0;
                                                        v55 = new Object[1];
                                                        v55[0] = var19_11;
                                                        v56 = StringDecryptor.a("\u00fd", (Object)this, (Object)v55, (long)-9061550572622596681L, (long)var2_2) + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9221048033016621611L, (long)var2_2);
                                                        try {
                                                            if (!this.N.a().booleanValue()) break block132;
                                                        }
                                                        catch (MatchException v57) {
                                                            throw v57;
                                                        }
                                                        catch (MatchException v58) {
                                                            throw v58;
                                                        }
                                                        v59 = this.O.a(new Object[0]);
                                                        break block140;
                                                    }
                                                    v59 = nM.x.K.a(new Object[0]);
                                                }
                                                try {
                                                    if (!this.N.a().booleanValue()) break block133;
                                                }
                                                catch (MatchException v60) {
                                                    throw v60;
                                                }
                                                catch (MatchException v61) {
                                                    throw v61;
                                                }
                                                v62 = this.P.a();
                                                break block141;
                                            }
                                            v62 = nM.x.M.a();
                                        }
                                        var31_20 = v62;
                                        var32_23 = v59;
                                        var33_26 = v56;
                                        var35_27 = v54;
                                        var37_28 = v52;
                                        v63 = new Object[6];
                                        v63[5] = var31_20;
                                        v63[4] = var32_23;
                                        v63[3] = (double)var33_26;
                                        v63[2] = (double)var35_27;
                                        v63[1] = var37_28;
                                        v63[0] = var27_15;
                                        v51.i(v63);
                                        var42_29 = var39_17.getHealth();
                                        var43_30 = var39_17.getAbsorptionAmount();
                                        try {
                                            if (kX.l.getCurrentServer() != null) {
                                            }
                                            // pseudo: GOTO lbl_1000
                                        }
                                        catch (MatchException v64) {
                                            throw v64;
                                        }
                                        catch (MatchException v65) {
                                            throw v65;
                                        }
                                        try {
                                            if (kX.l.getCurrentServer().ip != null) {
                                            }
                                            // pseudo: GOTO lbl_1000
                                        }
                                        catch (MatchException v66) {
                                            throw v66;
                                        }
                                        catch (MatchException v67) {
                                            throw v67;
                                        }
                                        if (kX.l.getCurrentServer().ip.contains("hoplite.gg")) {
                                            v68 = true;
                                        } else lbl_1000:
                                        // 3 sources

                                        {
                                            v68 = var44_31 = false;
                                        }
                                        if (var44_31) {
                                            v69 = new Object[2];
                                            v69[1] = var7_5;
                                            v69[0] = var39_17;
                                            var45_32 = StringDecryptor.a("\u00fd", (Object)this, (Object)v69, (long)-8962437947192138374L, (long)var2_2);
                                            if (var45_32 != null) {
                                                var42_29 = var45_32.floatValue();
                                                var43_30 = 0.0f;
                                            }
                                        }
                                        var45_32 = String.format("%.1f", new Object[]{Float.valueOf(var42_29)});
                                        v70 = new Object[1];
                                        v70[0] = var23_13;
                                        v71 = new Object[2];
                                        v71[1] = var45_32;
                                        v71[0] = var13_8;
                                        var46_33 = q6.a(v70).f(v71);
                                        v72 = new Object[1];
                                        v72[0] = var25_14;
                                        var48_34 = StringDecryptor.a("\u00fd", (Object)this, (Object)v72, (long)-9129062782000685416L, (long)var2_2) + var40_19 + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9221048033016621611L, (long)var2_2) * 2.0;
                                        v73 = new Object[1];
                                        v73[0] = var19_11;
                                        var50_35 = StringDecryptor.a("\u00fd", (Object)this, (Object)v73, (long)-9061550572622596681L, (long)var2_2) + this.V + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9221048033016621611L, (long)var2_2) * 2.0;
                                        var52_36 = 0.0;
                                        var54_37 = 0.0;
                                        var56_38 = 0.0;
                                        var58_39 = 0.0;
                                        try {
                                            if (this.M.a() == ba_.Number) break block134;
                                        }
                                        catch (MatchException v74) {
                                            throw v74;
                                        }
                                        catch (MatchException v75) {
                                            throw v75;
                                        }
                                        v76 = var43_30;
                                        if (v76 != 0.0f) break block135;
                                        v79 = this;
                                        var52_36 = v79.M.a() == ba_.Both ? Math.max(0.0, this.U - var46_33 - StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9221048033016621611L, (long)var2_2)) : this.U;
                                        var54_37 = var52_36 * (double)var42_29 / (double)var39_17.getMaxHealth();
                                        break block134;
                                    }
                                    var60_40 = var39_17.getMaxHealth();
                                    var61_42 = 16.0f;
                                    var62_43 = var60_40 + var61_42;
                                    if (this.M.a() == ba_.Both) {
                                        var63_45 = Math.max(0.0, this.U - var46_33 - StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9221048033016621611L, (long)var2_2));
                                        var52_36 = var63_45 * (double)var60_40 / (double)var62_43;
                                        var54_37 = var52_36 * (double)var42_29 / (double)var39_17.getMaxHealth();
                                        var56_38 = var63_45 * (double)var61_42 / (double)var62_43;
                                        var58_39 = var56_38 * (double)var43_30 / (double)var61_42;
                                    } else {
                                        var52_36 = this.U * (double)var60_40 / (double)var62_43;
                                        var54_37 = var52_36 * (double)var42_29 / (double)var39_17.getMaxHealth();
                                        var56_38 = this.U * (double)var61_42 / (double)var62_43;
                                        var58_39 = var56_38 * (double)var43_30 / (double)var61_42;
                                    }
                                }
                                if (this.M.a() != ba_.Number) {
                                    try {
                                        v81 = new Object[6];
                                        v81[5] = this.R.a(new Object[0]);
                                        v81[4] = this.V;
                                        v81[3] = var52_36;
                                        v81[2] = (double)var50_35;
                                        v81[1] = var17_10;
                                        v81[0] = (double)var48_34;
                                        qj_.g(v81);
                                        v82 = new Object[6];
                                        v82[5] = this.Q.a(new Object[0]);
                                        v82[4] = this.V;
                                        v82[3] = var54_37;
                                        v82[2] = (double)var50_35;
                                        v82[1] = var17_10;
                                        v82[0] = (double)var48_34;
                                        qj_.g(v82);
                                        v83 = var56_38;
                                        v84 = 0.0;
                                    }
                                    catch (MatchException v85) {
                                        throw v85;
                                    }
                                    catch (MatchException v86) {
                                        throw v86;
                                    }
                                    if (!(v83 > v84)) break block136;
                                    v88 = new Object[6];
                                    v88[5] = this.T.a(new Object[0]);
                                    v88[4] = this.V;
                                    v88[3] = var56_38;
                                    v88[2] = (double)var50_35;
                                    v88[1] = var17_10;
                                    v88[0] = (double)(var48_34 + var52_36);
                                    qj_.g(v88);
                                    var31_21 = this.S.a(new Object[0]);
                                    var32_24 = this.V;
                                    var34_46 = var58_39;
                                    var36_47 = var50_35;
                                    v89 = new Object[6];
                                    v89[5] = var31_21;
                                    v89[4] = var32_24;
                                    v89[3] = var34_46;
                                    v89[2] = (double)var36_47;
                                    v89[1] = var17_10;
                                    v89[0] = (double)(var48_34 + var52_36);
                                    qj_.g(v89);
                                }
                            }
                            if (this.M.a() == ba_.Bar) break block142;
                            var60_41 = this.M.a() == ba_.Number ? var48_34 : var48_34 + var52_36 + var56_38 + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9221048033016621611L, (long)var2_2);
                            v90 = new Object[1];
                            v90[0] = var23_13;
                            v91 = new Object[1];
                            v91[0] = var5_4;
                            var62_44 = var50_35 + (this.V - q6.a(v90).h(v91)) / 2.0;
                            v92 = new Object[1];
                            v92[0] = var23_13;
                            v93 = q6.a(v92);
                            try {
                                if (!this.N.a().booleanValue()) break block137;
                            }
                            catch (MatchException v94) {
                                throw v94;
                            }
                            catch (MatchException v95) {
                                throw v95;
                            }
                            v96 = this.O.a(new Object[0]);
                            break block143;
                        }
                        v96 = nM.x.K.a(new Object[0]);
                    }
                    try {
                        if (!this.N.a().booleanValue()) break block138;
                    }
                    catch (MatchException v97) {
                        throw v97;
                    }
                    catch (MatchException v98) {
                        throw v98;
                    }
                    v99 = this.P.a();
                    break block144;
                }
                v99 = nM.x.M.a();
            }
            var31_22 = v99;
            var32_25 = v96;
            var33_26 = var62_44;
            var35_27 = var60_41;
            var37_28 = var45_32;
            v100 = new Object[6];
            v100[5] = var31_22;
            v100[4] = var32_25;
            v100[3] = (double)var33_26;
            v100[2] = (double)var35_27;
            v100[1] = var37_28;
            v100[0] = var27_15;
            v93.i(v100);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        PlayerInfo playerInfo;
        LocalPlayer localPlayer;
        Player player;
        long l;
        long l10;
        long l11;
        GuiGraphicsExtractor guiGraphicsExtractor;
        long l12;
        block11: {
            l12 = (Long)objectArray[0];
            guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
            long l13 = l12;
            l11 = l13 ^ 0x47AF68606D8AL;
            long l14 = l13 ^ 0x2FBE839164AL;
            l10 = l13 ^ 0xD30883E4D92L;
            l = l13 ^ 0x621F20112538L;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l14;
            player = uW.a(objectArray2);
            CallSite callSite = StringDecryptor.a("r", (long)8469037135489789837L, (long)l12);
            if (player == null) return;
            try {
                localPlayer = kX.l.player;
                if (callSite == null) break block11;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (localPlayer.distanceTo(player) > (float)this.L.a(new Object[0]).intValue()) {
                return;
            }
            localPlayer = kX.l.player;
        }
        if ((playerInfo = localPlayer.connection.getPlayerInfo(player.getUUID())) == null) {
            return;
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l10;
        int n = (int)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)8439860220549777733L, (long)l12) + 0.5);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l11;
        PlayerFaceExtractor.extractRenderState(guiGraphicsExtractor, playerInfo.getSkin(), (int)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)8585122493168347379L, (long)l12) + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)8530722610078884798L, (long)l12)), (int)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)8382766177692697564L, (long)l12) + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)8530722610078884798L, (long)l12) + 0.5), n);
    }

    private void K(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = W ^ l) ^ 0x7DBE0DC11A45L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = (double)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)2519509634862980754L, (long)l) + this.U + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)2428644759889933417L, (long)l) * 3.0);
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)2331298205446906008L, (long)l);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l10;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = (double)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)2519509634862980754L, (long)l) + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)2428644759889933417L, (long)l) * 2.0);
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)2495416544593753814L, (long)l);
    }

    private double p(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = W ^ l;
        return this.V * 2.0 + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)2246775647504911091L, (long)l);
    }

    private double q(Object[] objectArray) {
        return this.V * 0.2;
    }

    // removed duplicate method

    static {
        W = 31578958603487L;
        Z = new HashMap(13);
        K = new kX();
    }

    private static String c(byte[] byArray) {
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

