/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.kf_;
import dev.boze.client.nJ;
import dev.boze.client.nM;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class kM
extends kf_ {
    public static final kM K;
    private final BooleanOption L;
    private final BooleanOption M;
    private final BooleanOption N;
    public final BooleanOption O;
    private final rt_ P;
    private final rt_ Q;
    private final rt_ R;
    private final BooleanOption S;
    private final BooleanOption T;
    private static final long U;
    private static final Map X;

    public kM() {
        long l;
        long l10 = l = U ^ 0x6A6995F0A3FDL;
        long l11 = l10 ^ 0x2F800704C2FBL;
        long l12 = l10 ^ 0x56D9DCAB592EL;
        long l13 = l10 ^ 0x6F4AB72941D8L;
        long l14 = l10 ^ 0x49465607CF38L;
        int n = (int)(l14 >>> 48);
        int n10 = (int)(l14 << 16 >>> 32);
        int n11 = (int)(l14 << 48 >>> 48);
        super("Coordinates", "Shows your current coords", ModuleCategory.Hud, 0.0, 0.0, (short)n, 3, n10, 40.0, (short)n11, 40.0);
        this.L = new BooleanOption("FreecamCoords", true, "Show freecam coords when in freecam");
        this.M = new BooleanOption("NetherCoords", true, "Show nether coords when in overworld and vice-versa");
        this.N = new BooleanOption("NoDecimal", false, "Hide decimals");
        this.O = new BooleanOption("Custom", false, "Use custom theme settings");
        this.P = new rt_(l11, "XYZ", qx_.j, "XYZ color", (Option)this.O);
        this.Q = new rt_(l11, "Coords", qx_.a, "Coords color", (Option)this.O);
        this.R = new rt_(l11, "Nether", qx_.O, "Nether coords color", (Option)this.O);
        this.S = new BooleanOption("Shadow", false, l13, "Text shadow", (Option)this.O);
        this.T = new BooleanOption("FlipOrder", false, l13, "Flip prefix and suffix order", (Option)this.O);
        Object[] objectArray = new Object[2];
        objectArray[1] = l12;
        objectArray[0] = true;
        this.n(objectArray);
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
        Object v1 = null;
        Object v10 = null;
        Object v100 = null;
        Object v101 = null;
        Object v102 = null;
        Object v103 = null;
        Object v104 = null;
        Object v105 = null;
        Object v106 = null;
        Object[] v107 = new Object[0];
        Object[] v11 = new Object[0];
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v17 = null;
        Object[] v18 = new Object[0];
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object[] v32 = new Object[0];
        Object v34 = null;
        Object[] v35 = new Object[0];
        Object v36 = null;
        Object v37 = null;
        String v38 = null;
        Object v39 = null;
        Object[] v4 = new Object[0];
        String v40 = null;
        Object v41 = null;
        Object v42 = null;
        Object v43 = null;
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        Object v48 = null;
        Object v49 = null;
        Object v5 = null;
        Object v50 = null;
        Object v51 = null;
        Object v52 = null;
        Object v53 = null;
        Object v54 = null;
        Object[] v55 = new Object[0];
        Object v56 = null;
        Object v57 = null;
        Object v58 = null;
        boolean v59 = false;
        Object v6 = null;
        String v60 = null;
        Object v61 = null;
        Object v62 = null;
        Object v63 = null;
        Object v64 = null;
        Object v65 = null;
        Object v66 = null;
        Object v67 = null;
        Object v68 = null;
        Object v69 = null;
        Object v7 = null;
        Object v70 = null;
        Object v71 = null;
        Object v72 = null;
        Object[] v73 = new Object[0];
        Object v74 = null;
        Object v75 = null;
        String v76 = null;
        Object v77 = null;
        Object v78 = null;
        Object v79 = null;
        Object v8 = null;
        Object v81 = null;
        Object v82 = null;
        Object v83 = null;
        Object v84 = null;
        Object v85 = null;
        Object v86 = null;
        Object v87 = null;
        Object v88 = null;
        Object v89 = null;
        Object[] v90 = new Object[0];
        Object v91 = null;
        String v92 = null;
        Object v93 = null;
        Object v94 = null;
        Object v95 = null;
        Object v96 = null;
        Object v98 = null;
        Object v99 = null;
        Object var11_20 = null;
        Object var12_21 = null;
        Object var13_22 = null;
        Object var14_7 = null;
        Object var15_8 = null;
        Object var16_9 = null;
        Object var17_10 = null;
        Object var18_11 = null;
        Object var19_12 = null;
        String var20_16 = null;
        Object var21_17 = null;
        Object var22_18 = null;
        Object var23_19 = null;
        Object var24_13 = null;
        Object var25_14 = null;
        Object var26_15 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block181: {
            block190: {
                block189: {
                    block161: {
                        block188: {
                            block160: {
                                block187: {
                                    block159: {
                                        block158: {
                                            block182: {
                                                block186: {
                                                    block185: {
                                                        block157: {
                                                            block184: {
                                                                block156: {
                                                                    block183: {
                                                                        block155: {
                                                                            block154: {
                                                                                block167: {
                                                                                    block143: {
                                                                                        block174: {
                                                                                            block175: {
                                                                                                block180: {
                                                                                                    block153: {
                                                                                                        block179: {
                                                                                                            block152: {
                                                                                                                block178: {
                                                                                                                    block151: {
                                                                                                                        block177: {
                                                                                                                            block150: {
                                                                                                                                block169: {
                                                                                                                                    block176: {
                                                                                                                                        block149: {
                                                                                                                                            block173: {
                                                                                                                                                block148: {
                                                                                                                                                    block172: {
                                                                                                                                                        block147: {
                                                                                                                                                            block171: {
                                                                                                                                                                block146: {
                                                                                                                                                                    block170: {
                                                                                                                                                                        block145: {
                                                                                                                                                                            block168: {
                                                                                                                                                                                block144: {
                                                                                                                                                                                    block166: {
                                                                                                                                                                                        block165: {
                                                                                                                                                                                            block142: {
                                                                                                                                                                                                block164: {
                                                                                                                                                                                                    block163: {
                                                                                                                                                                                                        block162: {
                                                                                                                                                                                                            block141: {
                                                                                                                                                                                                                var2_2 = (Long)var1_1[0];
                                                                                                                                                                                                                var4_3 = (GuiGraphicsExtractor)var1_1[1];
                                                                                                                                                                                                                v0 = var2_2;
                                                                                                                                                                                                                var5_4 = v0 ^ 116194821987560L;
                                                                                                                                                                                                                var7_5 = v0 ^ 93330582182773L;
                                                                                                                                                                                                                var9_6 = v0 ^ 58322229587257L;
                                                                                                                                                                                                                var14_7 = StringDecryptor.a("r", (long)-8943191425606346266L, (long)var2_2);
                                                                                                                                                                                                                var15_8 = this.N.a() != false ? "<UNRESOLVED_ZKM_STRING:dev/boze/client/kM.b>" : "<UNRESOLVED_ZKM_STRING:dev/boze/client/kM.b>";
                                                                                                                                                                                                                var16_9 = kM.l.player;
                                                                                                                                                                                                                v1 = kM.l.player.getVehicle();
                                                                                                                                                                                                                if (var14_7 != null) {
                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        if (v1 == null) break block141;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    catch (MatchException v2) {
                                                                                                                                                                                                                        throw v2;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    catch (MatchException v3) {
                                                                                                                                                                                                                        throw v3;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    v1 = kM.l.player.getVehicle();
                                                                                                                                                                                                                }
                                                                                                                                                                                                                var16_9 = v1;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            v4 = new Object[1];
                                                                                                                                                                                                            v5 /* !! */  = this.L.a();
                                                                                                                                                                                                            if (var14_7 == null) break block162;
                                                                                                                                                                                                            try {
                                                                                                                                                                                                                if (v5 /* !! */ ) {
                                                                                                                                                                                                                }
                                                                                                                                                                                                                // pseudo: GOTO lbl_1000
                                                                                                                                                                                                            }
                                                                                                                                                                                                            catch (MatchException v6) {
                                                                                                                                                                                                                throw v6;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            catch (MatchException v7) {
                                                                                                                                                                                                                throw v7;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            v8 = nJ.x;
                                                                                                                                                                                                            v5 /* !! */  = StringDecryptor.a("\u00fd", (Object)v8, (Object)new Object[0], (long)-9153350769590687387L, (long)var2_2);
                                                                                                                                                                                                        }
                                                                                                                                                                                                        if (v5 /* !! */ ) {
                                                                                                                                                                                                            v10 = nJ.x.M;
                                                                                                                                                                                                        } else lbl_1000:
                                                                                                                                                                                                        // 2 sources

                                                                                                                                                                                                        {
                                                                                                                                                                                                            v10 = var16_9.getX();
                                                                                                                                                                                                        }
                                                                                                                                                                                                        v4[0] = v10;
                                                                                                                                                                                                        var17_10 = String.format(var15_8, v4);
                                                                                                                                                                                                        v11 = new Object[1];
                                                                                                                                                                                                        v12 /* !! */  = this.L.a();
                                                                                                                                                                                                        if (var14_7 == null) break block163;
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            if (v12 /* !! */ ) {
                                                                                                                                                                                                            }
                                                                                                                                                                                                            // pseudo: GOTO lbl_1000
                                                                                                                                                                                                        }
                                                                                                                                                                                                        catch (MatchException v13) {
                                                                                                                                                                                                            throw v13;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        catch (MatchException v14) {
                                                                                                                                                                                                            throw v14;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        v15 = nJ.x;
                                                                                                                                                                                                        v12 /* !! */  = StringDecryptor.a("\u00fd", (Object)v15, (Object)new Object[0], (long)-9153350769590687387L, (long)var2_2);
                                                                                                                                                                                                    }
                                                                                                                                                                                                    if (v12 /* !! */ ) {
                                                                                                                                                                                                        v17 = nJ.x.N;
                                                                                                                                                                                                    } else lbl_1000:
                                                                                                                                                                                                    // 2 sources

                                                                                                                                                                                                    {
                                                                                                                                                                                                        v17 = var16_9.getY();
                                                                                                                                                                                                    }
                                                                                                                                                                                                    v11[0] = v17;
                                                                                                                                                                                                    var18_11 = String.format(var15_8, v11);
                                                                                                                                                                                                    v18 = new Object[1];
                                                                                                                                                                                                    v19 /* !! */  = this.L.a();
                                                                                                                                                                                                    if (var14_7 == null) break block164;
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        if (v19 /* !! */ ) {
                                                                                                                                                                                                        }
                                                                                                                                                                                                        // pseudo: GOTO lbl_1000
                                                                                                                                                                                                    }
                                                                                                                                                                                                    catch (MatchException v20) {
                                                                                                                                                                                                        throw v20;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    catch (MatchException v21) {
                                                                                                                                                                                                        throw v21;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    v22 = nJ.x;
                                                                                                                                                                                                    v19 /* !! */  = StringDecryptor.a("\u00fd", (Object)v22, (Object)new Object[0], (long)-9153350769590687387L, (long)var2_2);
                                                                                                                                                                                                }
                                                                                                                                                                                                if (v19 /* !! */ ) {
                                                                                                                                                                                                    v24 = nJ.x.O;
                                                                                                                                                                                                } else lbl_1000:
                                                                                                                                                                                                // 2 sources

                                                                                                                                                                                                {
                                                                                                                                                                                                    v24 = var16_9.getZ();
                                                                                                                                                                                                }
                                                                                                                                                                                                v18[0] = v24;
                                                                                                                                                                                                var24_13 = var19_12 = String.format(var15_8, v18);
                                                                                                                                                                                                var25_14 = var18_11;
                                                                                                                                                                                                var26_15 = var17_10;
                                                                                                                                                                                                var20_16 = " " + var26_15 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/kM.b>" + var25_14 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/kM.b>" + var24_13;
                                                                                                                                                                                                v25 = this.O;
                                                                                                                                                                                                if (var14_7 == null) break block165;
                                                                                                                                                                                                try {
                                                                                                                                                                                                    if (!v25.a().booleanValue()) break block142;
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (MatchException v26) {
                                                                                                                                                                                                    throw v26;
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (MatchException v27) {
                                                                                                                                                                                                    throw v27;
                                                                                                                                                                                                }
                                                                                                                                                                                                v28 = this.T.a();
                                                                                                                                                                                                break block166;
                                                                                                                                                                                            }
                                                                                                                                                                                            v25 = nM.x.N;
                                                                                                                                                                                        }
                                                                                                                                                                                        v28 = v25.a();
                                                                                                                                                                                    }
                                                                                                                                                                                    var21_17 = v28;
                                                                                                                                                                                    v29 = this.M.a();
                                                                                                                                                                                    if (var2_2 <= 0L || var14_7 == null) break block167;
                                                                                                                                                                                    try {
                                                                                                                                                                                        if (!v29) break block143;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (MatchException v30) {
                                                                                                                                                                                        throw v30;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (MatchException v31) {
                                                                                                                                                                                        throw v31;
                                                                                                                                                                                    }
                                                                                                                                                                                    v32 = new Object[1];
                                                                                                                                                                                    v32[0] = var7_5;
                                                                                                                                                                                    if (StringDecryptor.a("\u00fd", (Object)this, (Object)v32, (long)-9038220259039966210L, (long)var2_2) != false) break block144;
                                                                                                                                                                                    v34 = String.format(var15_8, new Object[]{var16_9.getX() / 8.0});
                                                                                                                                                                                    break block168;
                                                                                                                                                                                }
                                                                                                                                                                                v34 = String.format(var15_8, new Object[]{var16_9.getX() * 8.0});
                                                                                                                                                                            }
                                                                                                                                                                            var22_18 = v34;
                                                                                                                                                                            v35 = new Object[1];
                                                                                                                                                                            v35[0] = var7_5;
                                                                                                                                                                            v36 = var23_19 = StringDecryptor.a("\u00fd", (Object)this, (Object)v35, (long)-9038220259039966210L, (long)var2_2) == false ? String.format(var15_8, new Object[]{var16_9.getZ() / 8.0}) : String.format(var15_8, new Object[]{var16_9.getZ() * 8.0});
                                                                                                                                                                            if (var2_2 < 0L || !var21_17) break block169;
                                                                                                                                                                            try {
                                                                                                                                                                                v37 = this;
                                                                                                                                                                                v38 = "[" + var22_18 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/kM.b>" + var23_19 + "]";
                                                                                                                                                                                v39 = var20_16;
                                                                                                                                                                                v40 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kM.b>";
                                                                                                                                                                                v41 = this;
                                                                                                                                                                            }
                                                                                                                                                                            catch (MatchException v42) {
                                                                                                                                                                                throw v42;
                                                                                                                                                                            }
                                                                                                                                                                            catch (MatchException v43) {
                                                                                                                                                                                throw v43;
                                                                                                                                                                            }
                                                                                                                                                                            if (!v41.O.a().booleanValue()) break block145;
                                                                                                                                                                            v45 = this.R.a(new Object[0]);
                                                                                                                                                                            break block170;
                                                                                                                                                                        }
                                                                                                                                                                        v45 = nM.x.L.a(new Object[0]);
                                                                                                                                                                    }
                                                                                                                                                                    try {
                                                                                                                                                                        if (!this.O.a().booleanValue()) break block146;
                                                                                                                                                                    }
                                                                                                                                                                    catch (MatchException v46) {
                                                                                                                                                                        throw v46;
                                                                                                                                                                    }
                                                                                                                                                                    catch (MatchException v47) {
                                                                                                                                                                        throw v47;
                                                                                                                                                                    }
                                                                                                                                                                    v48 = this.Q.a(new Object[0]);
                                                                                                                                                                    break block171;
                                                                                                                                                                }
                                                                                                                                                                v48 = nM.x.K.a(new Object[0]);
                                                                                                                                                            }
                                                                                                                                                            try {
                                                                                                                                                                if (!this.O.a().booleanValue()) break block147;
                                                                                                                                                            }
                                                                                                                                                            catch (MatchException v49) {
                                                                                                                                                                throw v49;
                                                                                                                                                            }
                                                                                                                                                            catch (MatchException v50) {
                                                                                                                                                                throw v50;
                                                                                                                                                            }
                                                                                                                                                            v51 = this.P.a(new Object[0]);
                                                                                                                                                            break block172;
                                                                                                                                                        }
                                                                                                                                                        v51 = nM.x.J.a(new Object[0]);
                                                                                                                                                    }
                                                                                                                                                    try {
                                                                                                                                                        if (!this.O.a().booleanValue()) break block148;
                                                                                                                                                    }
                                                                                                                                                    catch (MatchException v52) {
                                                                                                                                                        throw v52;
                                                                                                                                                    }
                                                                                                                                                    catch (MatchException v53) {
                                                                                                                                                        throw v53;
                                                                                                                                                    }
                                                                                                                                                    v54 = this.S.a();
                                                                                                                                                    break block173;
                                                                                                                                                }
                                                                                                                                                v54 = nM.x.M.a();
                                                                                                                                            }
                                                                                                                                            v55 = new Object[8];
                                                                                                                                            v55[7] = var9_6;
                                                                                                                                            v55[6] = (boolean)v54;
                                                                                                                                            v55[5] = v51;
                                                                                                                                            v55[4] = v48;
                                                                                                                                            v55[3] = v45;
                                                                                                                                            v55[2] = v40;
                                                                                                                                            v55[1] = v39;
                                                                                                                                            v55[0] = v38;
                                                                                                                                            StringDecryptor.a("\u00fd", (Object)v37, (Object)v55, (long)-9137325369785706727L, (long)var2_2);
                                                                                                                                            v56 = var14_7;
                                                                                                                                            if (var2_2 <= 0L) break block174;
                                                                                                                                            if (v56 != null) break block175;
                                                                                                                                            try {
                                                                                                                                                if (StringDecryptor.a("r", (long)-8981360577181814289L, (long)var2_2) == false) break block149;
                                                                                                                                            }
                                                                                                                                            catch (MatchException v57) {
                                                                                                                                                throw v57;
                                                                                                                                            }
                                                                                                                                            catch (MatchException v58) {
                                                                                                                                                throw v58;
                                                                                                                                            }
                                                                                                                                            v59 = false;
                                                                                                                                            break block176;
                                                                                                                                        }
                                                                                                                                        v59 = true;
                                                                                                                                    }
                                                                                                                                    StringDecryptor.a("r", (boolean)v59, (long)-9026385256659648454L, (long)var2_2);
                                                                                                                                }
                                                                                                                                v60 = "[" + var22_18 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/kM.b>" + var23_19 + "]";
                                                                                                                                try {
                                                                                                                                    if (!this.O.a().booleanValue()) break block150;
                                                                                                                                }
                                                                                                                                catch (MatchException v61) {
                                                                                                                                    throw v61;
                                                                                                                                }
                                                                                                                                catch (MatchException v62) {
                                                                                                                                    throw v62;
                                                                                                                                }
                                                                                                                                v63 = this.P.a(new Object[0]);
                                                                                                                                break block177;
                                                                                                                            }
                                                                                                                            v63 = nM.x.J.a(new Object[0]);
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            if (!this.O.a().booleanValue()) break block151;
                                                                                                                        }
                                                                                                                        catch (MatchException v64) {
                                                                                                                            throw v64;
                                                                                                                        }
                                                                                                                        catch (MatchException v65) {
                                                                                                                            throw v65;
                                                                                                                        }
                                                                                                                        v66 = this.Q.a(new Object[0]);
                                                                                                                        break block178;
                                                                                                                    }
                                                                                                                    v66 = nM.x.K.a(new Object[0]);
                                                                                                                }
                                                                                                                try {
                                                                                                                    if (!this.O.a().booleanValue()) break block152;
                                                                                                                }
                                                                                                                catch (MatchException v67) {
                                                                                                                    throw v67;
                                                                                                                }
                                                                                                                catch (MatchException v68) {
                                                                                                                    throw v68;
                                                                                                                }
                                                                                                                v69 = this.R.a(new Object[0]);
                                                                                                                break block179;
                                                                                                            }
                                                                                                            v69 = nM.x.L.a(new Object[0]);
                                                                                                        }
                                                                                                        try {
                                                                                                            if (!this.O.a().booleanValue()) break block153;
                                                                                                        }
                                                                                                        catch (MatchException v70) {
                                                                                                            throw v70;
                                                                                                        }
                                                                                                        catch (MatchException v71) {
                                                                                                            throw v71;
                                                                                                        }
                                                                                                        v72 = this.S.a();
                                                                                                        break block180;
                                                                                                    }
                                                                                                    v72 = nM.x.M.a();
                                                                                                }
                                                                                                v73 = new Object[8];
                                                                                                v73[7] = var9_6;
                                                                                                v73[6] = (boolean)v72;
                                                                                                v73[5] = v69;
                                                                                                v73[4] = v66;
                                                                                                v73[3] = v63;
                                                                                                v73[2] = v60;
                                                                                                v73[1] = var20_16;
                                                                                                v73[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kM.b>";
                                                                                                StringDecryptor.a("\u00fd", (Object)this, (Object)v73, (long)-9137325369785706727L, (long)var2_2);
                                                                                            }
                                                                                            v56 = var14_7;
                                                                                        }
                                                                                        if (v56 != null) break block181;
                                                                                    }
                                                                                    v29 = var21_17;
                                                                                }
                                                                                if (!v29) break block182;
                                                                                try {
                                                                                    v74 = this;
                                                                                    v75 = var20_16;
                                                                                    v76 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kM.b>";
                                                                                    v77 = this;
                                                                                    if (var14_7 == null) break block154;
                                                                                }
                                                                                catch (MatchException v78) {
                                                                                    throw v78;
                                                                                }
                                                                                catch (MatchException v79) {
                                                                                    throw v79;
                                                                                }
                                                                                if (!v77.O.a().booleanValue()) break block155;
                                                                                v77 = this;
                                                                            }
                                                                            v81 = v77.Q.a(new Object[0]);
                                                                            break block183;
                                                                        }
                                                                        v81 = nM.x.K.a(new Object[0]);
                                                                    }
                                                                    v82 = this;
                                                                    if (var14_7 != null) {
                                                                        try {
                                                                            if (!v82.O.a().booleanValue()) break block156;
                                                                        }
                                                                        catch (MatchException v83) {
                                                                            throw v83;
                                                                        }
                                                                        catch (MatchException v84) {
                                                                            throw v84;
                                                                        }
                                                                        v82 = this;
                                                                    }
                                                                    v85 = v82.P.a(new Object[0]);
                                                                    break block184;
                                                                }
                                                                v85 = nM.x.J.a(new Object[0]);
                                                            }
                                                            v86 = this.O;
                                                            if (var14_7 == null) break block185;
                                                            try {
                                                                if (!v86.a().booleanValue()) break block157;
                                                            }
                                                            catch (MatchException v87) {
                                                                throw v87;
                                                            }
                                                            catch (MatchException v88) {
                                                                throw v88;
                                                            }
                                                            v89 = this.S.a();
                                                            break block186;
                                                        }
                                                        v86 = nM.x.M;
                                                    }
                                                    v89 = v86.a();
                                                }
                                                var11_20 = v89;
                                                var12_21 = v85;
                                                var13_22 = v81;
                                                v90 = new Object[6];
                                                v90[5] = var11_20;
                                                v90[4] = var12_21;
                                                v90[3] = var13_22;
                                                v90[2] = var5_4;
                                                v90[1] = v76;
                                                v90[0] = v75;
                                                StringDecryptor.a("\u00fd", (Object)v74, (Object)v90, (long)-9025084835472661686L, (long)var2_2);
                                                if (var2_2 >= 0L && var14_7 != null) break block181;
                                            }
                                            try {
                                                v91 = this;
                                                v92 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kM.b>";
                                                v93 = var20_16;
                                                v94 = this;
                                                if (var14_7 == null) break block158;
                                            }
                                            catch (MatchException v95) {
                                                throw v95;
                                            }
                                            catch (MatchException v96) {
                                                throw v96;
                                            }
                                            if (!v94.O.a().booleanValue()) break block159;
                                            v94 = this;
                                        }
                                        v98 = v94.P.a(new Object[0]);
                                        break block187;
                                    }
                                    v98 = nM.x.J.a(new Object[0]);
                                }
                                v99 = this;
                                if (var14_7 != null) {
                                    try {
                                        if (!v99.O.a().booleanValue()) break block160;
                                    }
                                    catch (MatchException v100) {
                                        throw v100;
                                    }
                                    catch (MatchException v101) {
                                        throw v101;
                                    }
                                    v99 = this;
                                }
                                v102 = v99.Q.a(new Object[0]);
                                break block188;
                            }
                            v102 = nM.x.K.a(new Object[0]);
                        }
                        v103 = this.O;
                        if (var14_7 == null) break block189;
                        try {
                            if (!v103.a().booleanValue()) break block161;
                        }
                        catch (MatchException v104) {
                            throw v104;
                        }
                        catch (MatchException v105) {
                            throw v105;
                        }
                        v106 = this.S.a();
                        break block190;
                    }
                    v103 = nM.x.M;
                }
                v106 = v103.a();
            }
            var11_20 = v106;
            var12_21 = v102;
            var13_22 = v98;
            v107 = new Object[6];
            v107[5] = var11_20;
            v107[4] = var12_21;
            v107[3] = var13_22;
            v107[2] = var5_4;
            v107[1] = v93;
            v107[0] = v92;
            StringDecryptor.a("\u00fd", (Object)v91, (Object)v107, (long)-9025084835472661686L, (long)var2_2);
        }
    }

    private boolean f(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return kM.l.level.dimension().identifier().getPath().equals("<UNRESOLVED_ZKM_STRING:dev/boze/client/kM.f>");
    }

    static {
        U = 53469428971769L;
        X = new HashMap(13);
        K = new kM();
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

