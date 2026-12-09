/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Boze;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.TravelEvent;
import dev.boze.client.ct_;
import dev.boze.client.fV;
import dev.boze.client.gF;
import dev.boze.client.gJ;
import dev.boze.client.gc_;
import dev.boze.client.gf_;
import dev.boze.client.hb_;
import dev.boze.client.m6;
import dev.boze.client.mixin.EntityAccessor;
import dev.boze.client.mixin.LivingEntityAccessor;
import dev.boze.client.nA;
import dev.boze.client.pA;
import dev.boze.client.r1;
import dev.boze.client.s_;
import dev.boze.client.uZ;
import java.lang.invoke.CallSite;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.WebBlock;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class pE
extends pA {
    private int b = 0;
    private double c = 0.0;
    private double d = 0.0;
    private boolean e = false;
    private int f;
    private int g = 0;
    private double h = 0.0;
    private final Timer i = new Timer();
    private double j;
    private static final long k = 25251620988583L;
    private static final Map p = new HashMap(13);

    public pE(long l, nA nA2) {
        super(nA2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            long l10 = l;
            long l11 = l10 ^ 0x7482B8F779DAL;
            long l12 = l10 ^ 0x444DDE9571C5L;
            this.b = 4;
            CallSite callSite = StringDecryptor.a("r", (long)-5501999434920545858L, (long)l);
            pE pE2 = this;
            double d = 0.0;
            if (callSite == null) {
                try {
                    pE2.d = d;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l11;
                    if (!r1.a(objectArray2)) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                pE2 = this;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l12;
                d = s_.a(objectArray3);
            }
            pE2.c = d;
        }
    }

    @Override
    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x3EF1CED5EA3BL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = this.a;
        objectArray2[0] = l10;
        uZ.b(objectArray2);
    }

    private void i(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = k ^ l) ^ 0x6007B367570EL;
        this.b = 4;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        this.c = s_.a(objectArray2);
        this.d = 0.0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void c(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v100 = null;
        Object v101 = null;
        Object v102 = null;
        Object v103 = null;
        Object v104 = null;
        Object[] v106 = new Object[0];
        Object v107 = null;
        Object v108 = null;
        Object v109 = null;
        Object v11 = null;
        Object[] v110 = new Object[0];
        Object[] v111 = new Object[0];
        Object v112 = null;
        Object v113 = null;
        Object v114 = null;
        Object v117 = null;
        Object v120 = null;
        Object v121 = null;
        Object v122 = null;
        Object[] v124 = new Object[0];
        Object[] v125 = new Object[0];
        Object[] v126 = new Object[0];
        Object[] v127 = new Object[0];
        Object[] v128 = new Object[0];
        Object v129 = null;
        Object[] v13 = new Object[0];
        Object v130 = null;
        Object v131 = null;
        Object v133 = null;
        Object v135 = null;
        Object v136 = null;
        Object v137 = null;
        Object v138 = null;
        Object[] v14 = new Object[0];
        Object v140 = null;
        Object[] v141 = new Object[0];
        Object[] v142 = new Object[0];
        Object[] v143 = new Object[0];
        Object[] v144 = new Object[0];
        Object v145 = null;
        Object v146 = null;
        Object v147 = null;
        Object v15 = null;
        Object v150 = null;
        Object[] v152 = new Object[0];
        Object[] v154 = new Object[0];
        Object v155 = null;
        Object v156 = null;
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
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object[] v3 = new Object[0];
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object[] v35 = new Object[0];
        Object[] v36 = new Object[0];
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object[] v41 = new Object[0];
        Object[] v42 = new Object[0];
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object[] v47 = new Object[0];
        Object[] v48 = new Object[0];
        Object[] v49 = new Object[0];
        Object v5 = null;
        Object[] v50 = new Object[0];
        Object v51 = null;
        Object v52 = null;
        Object v53 = null;
        Object[] v56 = new Object[0];
        Object[] v57 = new Object[0];
        Object[] v58 = new Object[0];
        Object[] v59 = new Object[0];
        Object v6 = null;
        Object[] v60 = new Object[0];
        Object v61 = null;
        Object v62 = null;
        Object v63 = null;
        Object[] v64 = new Object[0];
        Object[] v65 = new Object[0];
        Object[] v66 = new Object[0];
        Object[] v67 = new Object[0];
        Object[] v68 = new Object[0];
        Object v69 = null;
        Object v70 = null;
        Object v71 = null;
        Object v74 = null;
        Object[] v76 = new Object[0];
        Object v78 = null;
        Object v79 = null;
        Object[] v8 = new Object[0];
        Object v80 = null;
        Object v81 = null;
        Object v82 = null;
        Object v83 = null;
        Object v84 = null;
        Object v85 = null;
        Object v86 = null;
        Object v87 = null;
        Object v88 = null;
        Object v89 = null;
        Object v9 = null;
        Object v91 = null;
        Object v92 = null;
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
        long var2_3 = 0L;
        long var31_17 = 0L;
        Object var33_18 = null;
        Object var34_19 = null;
        Object var36_20 = null;
        Object var38_21 = null;
        Object var40_22 = null;
        Object var41_23 = null;
        Object var41_24 = null;
        Object var41_25 = null;
        boolean var43_26 = false;
        Object var44_27 = null;
        Object var44_28 = null;
        Object var45_29 = null;
        Object var46_30 = null;
        Object var47_31 = null;
        Object var48_32 = null;
        Object var4_2 = null;
        Object var50_33 = null;
        Object var52_34 = null;
        Object var54_35 = null;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block336: {
            block329: {
                block328: {
                    block338: {
                        block325: {
                            block327: {
                                block339: {
                                    block337: {
                                        block326: {
                                            block324: {
                                                block314: {
                                                    block323: {
                                                        block334: {
                                                            block335: {
                                                                block322: {
                                                                    block333: {
                                                                        block321: {
                                                                            block332: {
                                                                                block320: {
                                                                                    block317: {
                                                                                        block331: {
                                                                                            block315: {
                                                                                                block313: {
                                                                                                    block330: {
                                                                                                        block312: {
                                                                                                            block311: {
                                                                                                                block310: {
                                                                                                                    var4_2 = (gc_)var1_1[0];
                                                                                                                    var2_3 = (Long)var1_1[1];
                                                                                                                    v0 = var2_3;
                                                                                                                    var5_4 = v0 ^ 91784324726851L;
                                                                                                                    var7_5 = v0 ^ 89479192768695L;
                                                                                                                    var9_6 = v0 ^ 52492711134842L;
                                                                                                                    var11_7 = v0 ^ 138988310067906L;
                                                                                                                    var13_8 = v0 ^ 65473262095164L;
                                                                                                                    var15_9 = v0 ^ 71595411302183L;
                                                                                                                    var17_10 = v0 ^ 41034701397209L;
                                                                                                                    var19_11 = v0 ^ 94849184296116L;
                                                                                                                    var21_12 = v0 ^ 40755995115222L;
                                                                                                                    var23_13 = v0 ^ 138992819102390L;
                                                                                                                    var25_14 = v0 ^ 35953732132125L;
                                                                                                                    var27_15 = v0 ^ 100428926442913L;
                                                                                                                    var29_16 = v0 ^ 115606407472233L;
                                                                                                                    var31_17 = v0 ^ 63656819524053L;
                                                                                                                    var33_18 = StringDecryptor.a("r", (long)3374861486858153167L, (long)var2_3);
                                                                                                                    try {
                                                                                                                        if (!var4_2.f) break block310;
                                                                                                                    }
                                                                                                                    catch (MatchException v1) {
                                                                                                                        throw v1;
                                                                                                                    }
                                                                                                                    catch (MatchException v2) {
                                                                                                                        throw v2;
                                                                                                                    }
                                                                                                                    v3 = new Object[2];
                                                                                                                    v3[1] = "ES";
                                                                                                                    v3[0] = var23_13;
                                                                                                                    StringDecryptor.a("r", (Object)v3, (long)3249678685090659303L, (long)var2_3);
                                                                                                                    return;
                                                                                                                }
                                                                                                                if (!this.a.D.a().booleanValue()) {
                                                                                                                    try {
                                                                                                                        v4 = pE.l.player.isShiftKeyDown();
                                                                                                                    }
                                                                                                                    catch (MatchException v5) {
                                                                                                                        throw v5;
                                                                                                                    }
                                                                                                                    catch (MatchException v6) {
                                                                                                                        throw v6;
                                                                                                                    }
                                                                                                                    if (!v4) break block311;
                                                                                                                    v8 = new Object[2];
                                                                                                                    v8[1] = "IS";
                                                                                                                    v8[0] = var23_13;
                                                                                                                    StringDecryptor.a("r", (Object)v8, (long)3249678685090659303L, (long)var2_3);
                                                                                                                    return;
                                                                                                                }
                                                                                                            }
                                                                                                            if (this.a.E.a().booleanValue()) break block330;
                                                                                                            try {
                                                                                                                v9 = pE.l.player.isInWater();
                                                                                                            }
                                                                                                            catch (MatchException v10) {
                                                                                                                throw v10;
                                                                                                            }
                                                                                                            catch (MatchException v11) {
                                                                                                                throw v11;
                                                                                                            }
                                                                                                            if (v9) break block312;
                                                                                                            if (!pE.l.player.isUnderWater() && !pE.l.player.isInLava()) break block330;
                                                                                                        }
                                                                                                        v13 = new Object[2];
                                                                                                        v13[1] = "FB";
                                                                                                        v13[0] = var23_13;
                                                                                                        StringDecryptor.a("r", (Object)v13, (long)3249678685090659303L, (long)var2_3);
                                                                                                        return;
                                                                                                    }
                                                                                                    if (!this.a.F.a().booleanValue()) {
                                                                                                        try {
                                                                                                            v14 = new Object[2];
                                                                                                            v14[1] = WebBlock.class;
                                                                                                            v14[0] = var29_16;
                                                                                                            v15 = s_.o(v14);
                                                                                                        }
                                                                                                        catch (MatchException v16) {
                                                                                                            throw v16;
                                                                                                        }
                                                                                                        catch (MatchException v17) {
                                                                                                            throw v17;
                                                                                                        }
                                                                                                        if (!v15) break block313;
                                                                                                        v19 = new Object[2];
                                                                                                        v19[1] = "WB";
                                                                                                        v19[0] = var23_13;
                                                                                                        StringDecryptor.a("r", (Object)v19, (long)3249678685090659303L, (long)var2_3);
                                                                                                        return;
                                                                                                    }
                                                                                                }
                                                                                                v20 = new Object[1];
                                                                                                v20[0] = var5_4;
                                                                                                if (StringDecryptor.a("\u00fd", (Object)this, (Object)v20, (long)3321371412876038092L, (long)var2_3) != false) {
                                                                                                    v21 = new Object[2];
                                                                                                    v21[1] = "FL";
                                                                                                    v21[0] = var23_13;
                                                                                                    StringDecryptor.a("r", (Object)v21, (long)3249678685090659303L, (long)var2_3);
                                                                                                    return;
                                                                                                }
                                                                                                if (pE.l.player.onGround()) {
                                                                                                    this.j = pE.l.player.getY();
                                                                                                }
                                                                                                if (pE.l.player.fallDistance > 2.0) {
                                                                                                    v22 = new Object[2];
                                                                                                    v22[1] = "2F";
                                                                                                    v22[0] = var23_13;
                                                                                                    StringDecryptor.a("r", (Object)v22, (long)3249678685090659303L, (long)var2_3);
                                                                                                    v23 = new Object[1];
                                                                                                    v23[0] = var25_14;
                                                                                                    StringDecryptor.a("\u00fd", (Object)this, (Object)v23, (long)3124532014390861410L, (long)var2_3);
                                                                                                    return;
                                                                                                }
                                                                                                v24 = new Object[1];
                                                                                                v24[0] = var9_6;
                                                                                                if (StringDecryptor.a("\u00fd", (Object)this, (Object)v24, (long)3369951501785458813L, (long)var2_3) != false) {
                                                                                                    v25 = new Object[2];
                                                                                                    v25[1] = "TB";
                                                                                                    v25[0] = var23_13;
                                                                                                    StringDecryptor.a("r", (Object)v25, (long)3249678685090659303L, (long)var2_3);
                                                                                                    v26 = new Object[1];
                                                                                                    v26[0] = var25_14;
                                                                                                    StringDecryptor.a("\u00fd", (Object)this, (Object)v26, (long)3124532014390861410L, (long)var2_3);
                                                                                                    return;
                                                                                                }
                                                                                                var34_19 = var4_2.e.x;
                                                                                                var36_20 = var4_2.e.y;
                                                                                                var38_21 = var4_2.e.z;
                                                                                                try {
                                                                                                    if (StringDecryptor.a("\u00fd", (Object)m6.x, (Object)new Object[0], (long)3327280398881195953L, (long)var2_3) != false) {
                                                                                                    }
                                                                                                    // pseudo: GOTO lbl_1000
                                                                                                }
                                                                                                catch (MatchException v27) {
                                                                                                    throw v27;
                                                                                                }
                                                                                                catch (MatchException v28) {
                                                                                                    throw v28;
                                                                                                }
                                                                                                if (m6.x.z.a() != ct_.Baritone) {
                                                                                                    v29 = m6.x.y.a().booleanValue() ? -1.0f : 1.0f;
                                                                                                } else lbl_1000:
                                                                                                // 2 sources

                                                                                                {
                                                                                                    v29 = pE.l.player.input.getMoveVector().y;
                                                                                                }
                                                                                                var40_22 = v29;
                                                                                                try {
                                                                                                    if (!this.a.L.a().booleanValue()) break block314;
                                                                                                }
                                                                                                catch (MatchException v30) {
                                                                                                    throw v30;
                                                                                                }
                                                                                                catch (MatchException v31) {
                                                                                                    throw v31;
                                                                                                }
                                                                                                ++this.f;
                                                                                                this.f %= 5;
                                                                                                v32 = this.f;
                                                                                                if (v32 == 0) break block315;
                                                                                                v35 = new Object[2];
                                                                                                v35[1] = this.a;
                                                                                                v35[0] = var7_5;
                                                                                                uZ.b(v35);
                                                                                                break block331;
                                                                                            }
                                                                                            v36 = new Object[1];
                                                                                            v36[0] = var15_9;
                                                                                            if (s_.m(v36)) {
                                                                                                block316: {
                                                                                                    try {
                                                                                                        v37 = this.a;
                                                                                                    }
                                                                                                    catch (MatchException v38) {
                                                                                                        throw v38;
                                                                                                    }
                                                                                                    catch (MatchException v39) {
                                                                                                        throw v39;
                                                                                                    }
                                                                                                    if (!v37.B.a().booleanValue()) break block316;
                                                                                                    v41 = new Object[4];
                                                                                                    v41[3] = var17_10;
                                                                                                    v41[2] = 1.440000057220459;
                                                                                                    v41[1] = 10;
                                                                                                    v41[0] = this.a;
                                                                                                    uZ.a(v41);
                                                                                                }
                                                                                                pE.l.player.setDeltaMovement(pE.l.player.getDeltaMovement().x * 1.0199999809265137, pE.l.player.getDeltaMovement().y, pE.l.player.getDeltaMovement().z * 1.0199999809265137);
                                                                                            }
                                                                                        }
                                                                                        if (pE.l.player.onGround()) {
                                                                                            try {
                                                                                                v42 = new Object[1];
                                                                                                v42[0] = var15_9;
                                                                                                v43 = s_.m(v42);
                                                                                            }
                                                                                            catch (MatchException v44) {
                                                                                                throw v44;
                                                                                            }
                                                                                            catch (MatchException v45) {
                                                                                                throw v45;
                                                                                            }
                                                                                            if (!v43) break block317;
                                                                                            this.b = 2;
                                                                                            v47 = new Object[2];
                                                                                            v47[1] = "S2";
                                                                                            v47[0] = var23_13;
                                                                                            StringDecryptor.a("r", (Object)v47, (long)3249678685090659303L, (long)var2_3);
                                                                                        }
                                                                                    }
                                                                                    v48 = new Object[1];
                                                                                    v48[0] = pE.l.player.getY() - (double)((int)pE.l.player.getY());
                                                                                    v49 = new Object[1];
                                                                                    v49[0] = 0.138;
                                                                                    if (StringDecryptor.a("\u00fd", (Object)this, (Object)v48, (long)3222332964264747234L, (long)var2_3) == StringDecryptor.a("\u00fd", (Object)this, (Object)v49, (long)3222332964264747234L, (long)var2_3)) {
                                                                                        pE.l.player.setDeltaMovement(pE.l.player.getDeltaMovement().x, pE.l.player.getDeltaMovement().y - 0.08, pE.l.player.getDeltaMovement().z);
                                                                                        var36_20 -= 0.09316090325960147;
                                                                                        pE.l.player.setPosRaw(pE.l.player.getX(), pE.l.player.getY() - 0.09316090325960147, pE.l.player.getZ());
                                                                                        v50 = new Object[2];
                                                                                        v50[1] = "STCT";
                                                                                        v50[0] = var23_13;
                                                                                        StringDecryptor.a("r", (Object)v50, (long)3249678685090659303L, (long)var2_3);
                                                                                    }
                                                                                    var41_23 = var36_20;
                                                                                    var43_26 = false;
                                                                                    try {
                                                                                        if (this.b != 1) { /* pseudo: break block318 */ }
                                                                                    }
                                                                                    catch (MatchException v51) {
                                                                                        throw v51;
                                                                                    }
                                                                                    catch (MatchException v52) {
                                                                                        throw v52;
                                                                                    }
                                                                                    cfr_temp_0 = var40_22 - 0.0f;
                                                                                    v53 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                                                    if (v53 != false) { /* pseudo: break block319 */ }
                                                                                    if (pE.l.player.input.getMoveVector().x != 0.0f) {
                                                                                        this.b = 2;
                                                                                        v56 = new Object[1];
                                                                                        v56[0] = var19_11;
                                                                                        this.d = 1.38 * s_.a(v56) - 0.01;
                                                                                        v57 = new Object[2];
                                                                                        v57[1] = "S1T2";
                                                                                        v57[0] = var23_13;
                                                                                        StringDecryptor.a("r", (Object)v57, (long)3249678685090659303L, (long)var2_3);
                                                                                    } else {
                                                                                        if (this.b == 2) {
                                                                                            this.b = 3;
                                                                                            var43_26 = true;
                                                                                            v58 = new Object[2];
                                                                                            v58[1] = var11_7;
                                                                                            v58[0] = 0.399399995803833;
                                                                                            var36_20 = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v58, (long)3304299281121467478L, (long)var2_3);
                                                                                            v59 = new Object[1];
                                                                                            v59[0] = var13_8;
                                                                                            if (StringDecryptor.a("\u00fd", (Object)this, (Object)v59, (long)3345052123316162283L, (long)var2_3) == false) {
                                                                                                var36_20 = 0.2;
                                                                                            }
                                                                                            this.d *= 2.149;
                                                                                            v60 = new Object[2];
                                                                                            v60[1] = "S2T3";
                                                                                            v60[0] = var23_13;
                                                                                            StringDecryptor.a("r", (Object)v60, (long)3249678685090659303L, (long)var2_3);
                                                                                        } else {
                                                                                            try {
                                                                                                v61 = this.b;
                                                                                            }
                                                                                            catch (MatchException v62) {
                                                                                                throw v62;
                                                                                            }
                                                                                            catch (MatchException v63) {
                                                                                                throw v63;
                                                                                            }
                                                                                            if (v61 == 3) {
                                                                                                this.b = 4;
                                                                                                v64 = new Object[1];
                                                                                                v64[0] = var19_11;
                                                                                                var44_27 = 0.66 * (this.d - s_.a(v64));
                                                                                                this.d -= var44_27;
                                                                                                v65 = new Object[2];
                                                                                                v65[1] = "S3T4";
                                                                                                v65[0] = var23_13;
                                                                                                StringDecryptor.a("r", (Object)v65, (long)3249678685090659303L, (long)var2_3);
                                                                                            } else {
                                                                                                if (!pE.l.level.noCollision(pE.l.player.getBoundingBox().move(0.0, pE.l.player.getDeltaMovement().y, 0.0)) || pE.l.player.verticalCollision) {
                                                                                                    this.b = 1;
                                                                                                    v66 = new Object[2];
                                                                                                    v66[1] = "S4T1";
                                                                                                    v66[0] = var23_13;
                                                                                                    StringDecryptor.a("r", (Object)v66, (long)3249678685090659303L, (long)var2_3);
                                                                                                }
                                                                                                v67 = new Object[2];
                                                                                                v67[1] = "S4";
                                                                                                v67[0] = var23_13;
                                                                                                StringDecryptor.a("r", (Object)v67, (long)3249678685090659303L, (long)var2_3);
                                                                                                this.d -= this.d / 159.0;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    v68 = new Object[1];
                                                                                    v68[0] = var19_11;
                                                                                    this.d = Math.max(this.d, s_.a(v68));
                                                                                    try {
                                                                                        if (!(this.h > 0.0)) break block320;
                                                                                    }
                                                                                    catch (MatchException v69) {
                                                                                        throw v69;
                                                                                    }
                                                                                    catch (MatchException v70) {
                                                                                        throw v70;
                                                                                    }
                                                                                    v71 = this;
                                                                                    if (!v71.a.O.a().booleanValue()) break block320;
                                                                                    v74 = this;
                                                                                    v76 = new Object[2];
                                                                                    v76[1] = 75.0;
                                                                                    v76[0] = var21_12;
                                                                                    if (v74.i.a(v76)) break block320;
                                                                                    this.d = Math.max(this.d, this.h);
                                                                                    break block332;
                                                                                }
                                                                                this.d = Math.min(this.d, this.g > 25 ? 0.449 : 0.433);
                                                                            }
                                                                            var44_28 = var40_22;
                                                                            var45_29 = pE.l.player.input.getMoveVector().x;
                                                                            var46_30 = pE.l.player.getYRot();
                                                                            ++this.g;
                                                                            try {
                                                                                if (this.g <= 50) break block321;
                                                                            }
                                                                            catch (MatchException v78) {
                                                                                throw v78;
                                                                            }
                                                                            catch (MatchException v79) {
                                                                                throw v79;
                                                                            }
                                                                            this.g = 0;
                                                                        }
                                                                        if (var44_28 != 0.0f) break block333;
                                                                        try {
                                                                            cfr_temp_1 = var45_29 - 0.0f;
                                                                            v80 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 > 0.0f ? 1 : -1);
                                                                        }
                                                                        catch (MatchException v81) {
                                                                            throw v81;
                                                                        }
                                                                        catch (MatchException v82) {
                                                                            throw v82;
                                                                        }
                                                                        if (v80 != false) break block333;
                                                                        var34_19 = 0.0;
                                                                        var38_21 = 0.0;
                                                                        break block334;
                                                                    }
                                                                    try {
                                                                        v83 = var44_28;
                                                                        v84 = 0.0f;
                                                                    }
                                                                    catch (MatchException v85) {
                                                                        throw v85;
                                                                    }
                                                                    catch (MatchException v86) {
                                                                        throw v86;
                                                                    }
                                                                    if (v83 == v84) break block334;
                                                                    try {
                                                                        cfr_temp_2 = var45_29 - 1.0f;
                                                                        v87 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 > 0.0f ? 1 : -1);
                                                                    }
                                                                    catch (MatchException v88) {
                                                                        throw v88;
                                                                    }
                                                                    catch (MatchException v89) {
                                                                        throw v89;
                                                                    }
                                                                    if (v87 < 0) break block322;
                                                                    v91 = var46_30;
                                                                    cfr_temp_3 = var44_28 - 0.0f;
                                                                    v92 = cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 > 0.0f ? 1 : -1);
                                                                    var46_30 = v91 + (float)(v92 > 0 ? -45 : 45);
                                                                    var45_29 = 0.0f;
                                                                    break block335;
                                                                }
                                                                if (var45_29 <= -1.0f) {
                                                                    try {
                                                                        v94 = var46_30;
                                                                        cfr_temp_4 = var44_28 - 0.0f;
                                                                        v95 = cfr_temp_4 == 0.0f ? 0 : (cfr_temp_4 > 0.0f ? 1 : -1);
                                                                    }
                                                                    catch (MatchException v96) {
                                                                        throw v96;
                                                                    }
                                                                    catch (MatchException v97) {
                                                                        throw v97;
                                                                    }
                                                                    var46_30 = v94 + (float)(v95 > 0 ? 45 : -45);
                                                                    var45_29 = 0.0f;
                                                                }
                                                            }
                                                            if (var44_28 > 0.0f) {
                                                                var44_28 = 1.0f;
                                                            } else {
                                                                try {
                                                                    v98 = var44_28;
                                                                    v99 = 0.0f;
                                                                }
                                                                catch (MatchException v100) {
                                                                    throw v100;
                                                                }
                                                                catch (MatchException v101) {
                                                                    throw v101;
                                                                }
                                                                if (v98 < v99) {
                                                                    var44_28 = -1.0f;
                                                                }
                                                            }
                                                        }
                                                        var47_31 = (float)Math.sqrt(var44_28 * var44_28 + var45_29 * var45_29);
                                                        if (var47_31 > 1.0f) {
                                                            var44_28 /= var47_31;
                                                            var45_29 /= var47_31;
                                                        }
                                                        var48_32 = Math.cos(Math.toRadians(var46_30 + 90.0f));
                                                        var50_33 = Math.sin(Math.toRadians(var46_30 + 90.0f));
                                                        var34_19 = (double)var44_28 * this.d * var48_32 + (double)var45_29 * this.d * var50_33;
                                                        var38_21 = (double)var44_28 * this.d * var50_33 - (double)var45_29 * this.d * var48_32;
                                                        try {
                                                            if (var44_28 != 0.0f) break block323;
                                                        }
                                                        catch (MatchException v102) {
                                                            throw v102;
                                                        }
                                                        catch (MatchException v103) {
                                                            throw v103;
                                                        }
                                                        cfr_temp_5 = var45_29 - 0.0f;
                                                        v104 = cfr_temp_5 == 0.0f ? 0 : (cfr_temp_5 > 0.0f ? 1 : -1);
                                                        if (v104 == false) {
                                                            var34_19 = 0.0;
                                                            var38_21 = 0.0;
                                                        }
                                                    }
                                                    v106 = new Object[2];
                                                    v106[1] = new Vec3(var34_19, var36_20, var38_21);
                                                    v106[0] = var31_17;
                                                    if (StringDecryptor.a("\u00fd", (Object)this, (Object)v106, (long)3194780443916571626L, (long)var2_3) != false) {
                                                        try {
                                                            v107 = var43_26;
                                                        }
                                                        catch (MatchException v108) {
                                                            throw v108;
                                                        }
                                                        catch (MatchException v109) {
                                                            throw v109;
                                                        }
                                                        if (v107) {
                                                            var43_26 = false;
                                                            var36_20 = var41_23;
                                                            this.b = 4;
                                                        }
                                                        v110 = new Object[1];
                                                        v110[0] = var19_11;
                                                        var52_34 = s_.a(v110);
                                                        var54_35 = Math.sqrt(var34_19 * var34_19 + var38_21 * var38_21);
                                                        if (var54_35 > var52_34) {
                                                            var34_19 *= var52_34 / var54_35;
                                                            var38_21 *= var52_34 / var54_35;
                                                        }
                                                        this.d = Math.min(this.d, var52_34);
                                                        v111 = new Object[2];
                                                        v111[1] = "STEP";
                                                        v111[0] = var23_13;
                                                        StringDecryptor.a("r", (Object)v111, (long)3249678685090659303L, (long)var2_3);
                                                    }
                                                    if (var43_26) {
                                                        Boze.d.post(gJ.a(new Object[0]));
                                                        pE.l.player.setDeltaMovement(pE.l.player.getDeltaMovement().x, var36_20, pE.l.player.getDeltaMovement().z);
                                                    }
                                                    break block336;
                                                }
                                                try {
                                                    if (this.b != 1) break block324;
                                                }
                                                catch (MatchException v112) {
                                                    throw v112;
                                                }
                                                catch (MatchException v113) {
                                                    throw v113;
                                                }
                                                cfr_temp_6 = var40_22 - 0.0f;
                                                v114 = cfr_temp_6 == 0.0f ? 0 : (cfr_temp_6 > 0.0f ? 1 : -1);
                                                if (v114 == false) break block324;
                                                cfr_temp_7 = pE.l.player.input.getMoveVector().x - 0.0f;
                                                v117 = cfr_temp_7 == 0.0f ? 0 : (cfr_temp_7 > 0.0f ? 1 : -1);
                                                if (v117 != false) break block325;
                                            }
                                            if (this.b != 2) break block337;
                                            try {
                                                cfr_temp_8 = var40_22 - 0.0f;
                                                v120 = cfr_temp_8 == 0.0f ? 0 : (cfr_temp_8 > 0.0f ? 1 : -1);
                                            }
                                            catch (MatchException v121) {
                                                throw v121;
                                            }
                                            catch (MatchException v122) {
                                                throw v122;
                                            }
                                            if (v120 != false) break block326;
                                            if (pE.l.player.input.getMoveVector().x == 0.0f) break block337;
                                        }
                                        v124 = new Object[2];
                                        v124[1] = var11_7;
                                        v124[0] = 0.3999;
                                        var41_24 = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v124, (long)3304299281121467478L, (long)var2_3);
                                        Boze.d.post(gJ.a(new Object[0]));
                                        v125 = new Object[1];
                                        v125[0] = var13_8;
                                        if (StringDecryptor.a("\u00fd", (Object)this, (Object)v125, (long)3345052123316162283L, (long)var2_3) == false) {
                                            var41_24 = 0.2;
                                        }
                                        pE.l.player.setDeltaMovement(new Vec3(pE.l.player.getDeltaMovement().x, var41_24, pE.l.player.getDeltaMovement().z));
                                        var36_20 = var41_24;
                                        this.c *= this.e != false ? 1.6835 * (double)this.a.A.a(new Object[0]).floatValue() : 1.395 * (double)this.a.A.a(new Object[0]).floatValue();
                                        v126 = new Object[2];
                                        v126[1] = "X2";
                                        v126[0] = var23_13;
                                        StringDecryptor.a("r", (Object)v126, (long)3249678685090659303L, (long)var2_3);
                                        break block338;
                                    }
                                    if (this.b != 3) break block339;
                                    v127 = new Object[1];
                                    v127[0] = var19_11;
                                    var41_24 = 0.66 * (this.d - s_.a(v127));
                                    this.c = this.d - var41_24;
                                    this.e = this.e == false;
                                    v128 = new Object[2];
                                    v128[1] = "X3";
                                    v128[0] = var23_13;
                                    StringDecryptor.a("r", (Object)v128, (long)3249678685090659303L, (long)var2_3);
                                    break block338;
                                }
                                if (pE.l.level.noCollision(pE.l.player.getBoundingBox().move(0.0, pE.l.player.getDeltaMovement().y, 0.0))) {
                                    try {
                                        v129 = pE.l.player.verticalCollision;
                                    }
                                    catch (MatchException v130) {
                                        throw v130;
                                    }
                                    catch (MatchException v131) {
                                        throw v131;
                                    }
                                    if (!v129) break block327;
                                }
                                v133 = this;
                                if (v133.b <= 0) break block327;
                                try {
                                    v135 = this;
                                    cfr_temp_9 = var40_22 - 0.0f;
                                    v136 = cfr_temp_9 == 0.0f ? 0 : (cfr_temp_9 > 0.0f ? 1 : -1);
                                }
                                catch (MatchException v137) {
                                    throw v137;
                                }
                                catch (MatchException v138) {
                                    throw v138;
                                }
                                if (v136 == false) {
                                }
                                // pseudo: GOTO lbl_1000
                                if (pE.l.player.input.getMoveVector().x == 0.0f) {
                                    v140 = 0;
                                } else lbl_1000:
                                // 2 sources

                                {
                                    v140 = 1;
                                }
                                v135.b = v140;
                            }
                            this.c = this.d - this.d / 159.0;
                            v141 = new Object[2];
                            v141[1] = "X1";
                            v141[0] = var23_13;
                            StringDecryptor.a("r", (Object)v141, (long)3249678685090659303L, (long)var2_3);
                            break block338;
                        }
                        v142 = new Object[2];
                        v142[1] = "X4";
                        v142[0] = var23_13;
                        StringDecryptor.a("r", (Object)v142, (long)3249678685090659303L, (long)var2_3);
                        v143 = new Object[1];
                        v143[0] = var19_11;
                        this.c = 1.35 * s_.a(v143) - 0.01;
                    }
                    v144 = new Object[1];
                    v144[0] = var19_11;
                    this.c = Math.max(this.c, s_.a(v144));
                    try {
                        if (!(this.h > 0.0)) break block328;
                    }
                    catch (MatchException v145) {
                        throw v145;
                    }
                    catch (MatchException v146) {
                        throw v146;
                    }
                    v147 = this;
                    if (!v147.a.O.a().booleanValue()) break block328;
                    v150 = this;
                    v152 = new Object[2];
                    v152[1] = 75.0;
                    v152[0] = var21_12;
                    if (v150.i.a(v152)) break block328;
                    this.c = Math.max(this.c, this.h);
                }
                v154 = new Object[2];
                v154[1] = var27_15;
                v154[0] = this.c;
                var41_25 = s_.a(v154);
                var34_19 = var41_25.x;
                var38_21 = var41_25.z;
                try {
                    if (var40_22 != 0.0f) break block329;
                }
                catch (MatchException v155) {
                    throw v155;
                }
                catch (MatchException v156) {
                    throw v156;
                }
                if (pE.l.player.input.getMoveVector().x == 0.0f) break block336;
            }
            ++this.b;
        }
        var4_2.e = new Vec3(var34_19, var36_20, var38_21);
        var4_2.f = true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void d(Object[] objectArray) {
        block13: {
            long l;
            long l10;
            long l11;
            long l12;
            block12: {
                l12 = (Long)objectArray[0];
                gf_ gf_2 = (gf_)objectArray[1];
                long l13 = l12;
                l11 = l13 ^ 0x27568F7BADE0L;
                l10 = l13 ^ 0x85E399FBFE1L;
                long l14 = l13 ^ 0x372A6B0ABA70L;
                l = l13 ^ 0x5365D2C8818EL;
                CallSite callSite = StringDecryptor.a("r", (long)8323387219902984600L, (long)l12);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l14;
                try {
                    if (s_.m(objectArray2)) break block12;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.c = 0.0;
                pE.l.player.setDeltaMovement(0.0, pE.l.player.getDeltaMovement().y, 0.0);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = this.a;
                objectArray3[0] = l11;
                uZ.b(objectArray3);
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = "Z1";
                objectArray4[0] = l10;
                StringDecryptor.a("r", (Object)objectArray4, (long)8092506443895858864L, (long)l12);
                break block13;
            }
            if (this.a.B.a().booleanValue()) {
                Object[] objectArray5 = new Object[4];
                objectArray5[3] = l;
                objectArray5[2] = this.a.C.a(new Object[0]) + 5.0E-4;
                objectArray5[1] = 69;
                objectArray5[0] = this.a;
                uZ.a(objectArray5);
                Object[] objectArray6 = new Object[2];
                objectArray6[1] = "Z2";
                objectArray6[0] = l10;
                StringDecryptor.a("r", (Object)objectArray6, (long)8092506443895858864L, (long)l12);
            } else {
                Object[] objectArray7 = new Object[2];
                objectArray7[1] = this.a;
                objectArray7[0] = l11;
                uZ.b(objectArray7);
                Object[] objectArray8 = new Object[2];
                objectArray8[1] = "Z3";
                objectArray8[0] = l10;
                StringDecryptor.a("r", (Object)objectArray8, (long)8092506443895858864L, (long)l12);
            }
        }
        double d = pE.l.player.getX() - pE.l.player.xo;
        double d9 = pE.l.player.getZ() - pE.l.player.zo;
        this.d = Math.sqrt(d * d + d9 * d9);
    }

    @Override
    public void e(Object[] objectArray) {
        fV fV2 = (fV)objectArray[0];
    }

    @Override
    public void g(Object[] objectArray) {
        hb_ hb_2 = (hb_)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }

    @Override
    public void f(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        TravelEvent travelEvent = (TravelEvent)objectArray[1];
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void h(Object[] objectArray) {
        gF gF2 = (gF)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l;
        long l11 = l10 ^ 0x7BA014687A2CL;
        long l12 = l10 ^ 0x2A7434951EE0L;
        long l13 = l10 ^ 0x150066001B71L;
        CallSite callSite = StringDecryptor.a("r", (long)-3277566398672580455L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        Object object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-3273504411947002837L, (long)l);
        if (callSite == null) {
            try {
                if (object == false) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l13;
            object = s_.m(objectArray3);
        }
        if (object == false) return;
        gF2.f = true;
        pE.l.player.setSprinting(true);
        ((LivingEntityAccessor)((Object)pE.l.player)).setJumpCooldown(0);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = "M2B";
        objectArray4[0] = l12;
        StringDecryptor.a("r", (Object)objectArray4, (long)-3364336711068661839L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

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

