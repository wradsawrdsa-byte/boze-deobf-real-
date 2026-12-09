/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.DoubleOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.ct_;
import dev.boze.client.gc_;
import dev.boze.client.gf_;
import dev.boze.client.s_;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.phys.Vec3;

public class nj_
extends Module {
    public static final nj_ x;
    private final DoubleOption y;
    private Timer z;
    private boolean A;
    private int B;
    private double C;
    private int D;
    private double E;
    private static final long F;
    private static final Map I;

    public nj_() {
        long l = F ^ 0x7AFA2C5E6276L;
        long l10 = l ^ 0x44A49FF43742L;
        super("LongJump", "Jump further", ModuleCategory.Movement, l10);
        this.y = new DoubleOption("Speed", 1.0, 1.0, 3.0, 0.1, "Speed");
        this.z = new Timer();
        this.B = 0;
    }

    @EventHandler
    private void a(gf_ gf_2) {
        double d = nj_.l.player.getX() - nj_.l.player.xo;
        double d9 = nj_.l.player.getZ() - nj_.l.player.zo;
        this.C = Math.sqrt(d * d + d9 * d9);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gc_ var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object[] v13 = new Object[0];
        Object v14 = null;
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
        Object[] v24 = new Object[0];
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object[] v34 = new Object[0];
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        Object[] v41 = new Object[0];
        Object v42 = null;
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        Object v48 = null;
        Object v49 = null;
        Object[] v5 = new Object[0];
        Object v50 = null;
        Object v51 = null;
        Object v52 = null;
        Object v53 = null;
        Object v54 = null;
        Object v55 = null;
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
        Object v65 = null;
        Object v66 = null;
        Object v67 = null;
        Object v68 = null;
        Object v69 = null;
        Object v7 = null;
        Object v70 = null;
        Object v71 = null;
        Object v72 = null;
        Object v73 = null;
        Object v74 = null;
        Object v75 = null;
        Object v76 = null;
        Object v77 = null;
        Object v78 = null;
        Object v79 = null;
        Object v8 = null;
        Object v80 = null;
        Object v81 = null;
        Object[] v82 = new Object[0];
        Object v83 = null;
        Object v84 = null;
        Object[] v85 = new Object[0];
        Object v86 = null;
        Object v87 = null;
        Object v88 = null;
        Object v89 = null;
        Object v9 = null;
        Object var10_6 = null;
        Object var11_7 = null;
        Object var13_8 = null;
        Object var15_9 = null;
        Object var17_10 = null;
        Object var17_11 = null;
        Object var18_12 = null;
        Object var19_13 = null;
        Object var20_14 = null;
        Object var22_15 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block150: {
            block149: {
                block148: {
                    block135: {
                        block147: {
                            block143: {
                                block145: {
                                    block152: {
                                        block146: {
                                            block151: {
                                                block144: {
                                                    block142: {
                                                        block140: {
                                                            block141: {
                                                                block139: {
                                                                    block138: {
                                                                        block137: {
                                                                            block136: {
                                                                                v0 = var2_2 = nj_.F ^ 59977514677149L;
                                                                                var4_3 = v0 ^ 121838247056688L;
                                                                                var6_4 = v0 ^ 21539756548962L;
                                                                                var8_5 = v0 ^ 106403133534464L;
                                                                                var10_6 = ct_.b();
                                                                                try {
                                                                                    if (!this.A) break block135;
                                                                                }
                                                                                catch (IllegalArgumentException v1) {
                                                                                    throw nj_.a((IllegalArgumentException)v1);
                                                                                }
                                                                                var11_7 = var1_1.e.x;
                                                                                var13_8 = var1_1.e.y;
                                                                                var15_9 = var1_1.e.z;
                                                                                try {
                                                                                    v2 = nj_.l.player.onGround();
                                                                                    if (!v2) break block136;
                                                                                    // pseudo: GOTO lbl28
                                                                                }
                                                                                catch (IllegalArgumentException v3) {
                                                                                    try {
                                                                                        throw nj_.a((IllegalArgumentException)v3);
lbl28:
                                                                                        // 1 sources

                                                                                        this.z.a(new Object[0]);
                                                                                    }
                                                                                    catch (IllegalArgumentException v4) {
                                                                                        throw nj_.a((IllegalArgumentException)v4);
                                                                                    }
                                                                                }
                                                                            }
                                                                            v5 = new Object[3];
                                                                            v5[2] = 3;
                                                                            v5[1] = nj_.l.player.getY() - (double)((int)nj_.l.player.getY());
                                                                            v5[0] = var4_3;
                                                                            try {
                                                                                try {
                                                                                    if (this.a(v5) != 0.41) break block137;
                                                                                }
                                                                                catch (IllegalArgumentException v6) {
                                                                                    throw nj_.a((IllegalArgumentException)v6);
                                                                                }
                                                                                nj_.l.player.setDeltaMovement(nj_.l.player.getDeltaMovement().x(), 0.0, nj_.l.player.getDeltaMovement().z());
                                                                            }
                                                                            catch (IllegalArgumentException v7) {
                                                                                throw nj_.a((IllegalArgumentException)v7);
                                                                            }
                                                                        }
                                                                        try {
                                                                            try {
                                                                                if (nj_.l.player.xxa != 0.0f) break block138;
                                                                            }
                                                                            catch (IllegalArgumentException v8) {
                                                                                throw nj_.a((IllegalArgumentException)v8);
                                                                            }
                                                                            cfr_temp_0 = nj_.l.player.zza - 0.0f;
                                                                            v9 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                                            // pseudo: GOTO lbl74
                                                                        }
                                                                        catch (IllegalArgumentException v10) {
                                                                            throw nj_.a((IllegalArgumentException)v10);
lbl74:
                                                                            // 1 sources

                                                                            try {
                                                                                if (v9 != false) break block138;
                                                                                // pseudo: GOTO lbl82
                                                                            }
                                                                            catch (IllegalArgumentException v11) {
                                                                                try {
                                                                                    throw nj_.a((IllegalArgumentException)v11);
lbl82:
                                                                                    // 1 sources

                                                                                    this.D = 1;
                                                                                }
                                                                                catch (IllegalArgumentException v12) {
                                                                                    throw nj_.a((IllegalArgumentException)v12);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    v13 = new Object[3];
                                                                    v13[2] = 3;
                                                                    v13[1] = nj_.l.player.getY() - (double)((int)nj_.l.player.getY());
                                                                    v13[0] = var4_3;
                                                                    try {
                                                                        try {
                                                                            if (this.a(v13) != 0.943) break block139;
                                                                        }
                                                                        catch (IllegalArgumentException v14) {
                                                                            throw nj_.a((IllegalArgumentException)v14);
                                                                        }
                                                                        nj_.l.player.setDeltaMovement(nj_.l.player.getDeltaMovement().x(), 0.0, nj_.l.player.getDeltaMovement().z());
                                                                    }
                                                                    catch (IllegalArgumentException v15) {
                                                                        throw nj_.a((IllegalArgumentException)v15);
                                                                    }
                                                                }
                                                                try {
                                                                    if (this.D != 1) { /* pseudo: GOTO lbl165 */ }
                                                                    // pseudo: GOTO lbl120
                                                                }
                                                                catch (IllegalArgumentException v16) {
                                                                    throw nj_.a((IllegalArgumentException)v16);
lbl120:
                                                                    // 1 sources

                                                                    try {
                                                                        cfr_temp_1 = nj_.l.player.zza - 0.0f;
                                                                        v17 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 > 0.0f ? 1 : -1);
                                                                        // pseudo: GOTO lbl129
                                                                    }
                                                                    catch (IllegalArgumentException v18) {
                                                                        throw nj_.a((IllegalArgumentException)v18);
lbl129:
                                                                        // 1 sources

                                                                        try {
                                                                            if (v17 != false) { /* pseudo: GOTO lbl154 */ }
                                                                            // pseudo: GOTO lbl137
                                                                        }
                                                                        catch (IllegalArgumentException v19) {
                                                                            throw nj_.a((IllegalArgumentException)v19);
lbl137:
                                                                            // 1 sources

                                                                            try {
                                                                                v20 = nj_.l.player.xxa;
                                                                                // pseudo: GOTO lbl145
                                                                            }
                                                                            catch (IllegalArgumentException v21) {
                                                                                try {
                                                                                    throw nj_.a((IllegalArgumentException)v21);
lbl145:
                                                                                    // 1 sources

                                                                                    cfr_temp_2 = v20 - 0.0f;
                                                                                    v22 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 > 0.0f ? 1 : -1);
                                                                                }
                                                                                catch (IllegalArgumentException v23) {
                                                                                    throw nj_.a((IllegalArgumentException)v23);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                try {
                                                                    if (v22 == false) break block140;
lbl154:
                                                                    // 2 sources

                                                                    this.D = 2;
                                                                    v24 = new Object[1];
                                                                    v24[0] = var6_4;
                                                                    this.E = s_.a(v24) - 0.01;
                                                                    break block140;
                                                                }
                                                                catch (IllegalArgumentException v25) {
                                                                    try {
                                                                        throw nj_.a((IllegalArgumentException)v25);
lbl165:
                                                                        // 1 sources

                                                                        v26 = this.D;
                                                                        v27 = 2;
                                                                    }
                                                                    catch (IllegalArgumentException v28) {
                                                                        throw nj_.a((IllegalArgumentException)v28);
                                                                    }
                                                                }
                                                                try {
                                                                    if (v26 == v27) {
                                                                    }
                                                                    // pseudo: GOTO lbl186
                                                                }
                                                                catch (IllegalArgumentException v29) {
                                                                    throw nj_.a((IllegalArgumentException)v29);
                                                                }
                                                                this.D = 3;
                                                                nj_.l.player.setDeltaMovement(nj_.l.player.getDeltaMovement().x(), 0.424, nj_.l.player.getDeltaMovement().z());
                                                                var13_8 = 0.424;
                                                                try {
                                                                    this.E *= 2.149802 * this.y.a(new Object[0]);
                                                                    break block140;
lbl186:
                                                                    // 1 sources

                                                                    v30 = this.D;
                                                                    // pseudo: GOTO lbl193
                                                                }
                                                                catch (IllegalArgumentException v31) {
                                                                    try {
                                                                        throw nj_.a((IllegalArgumentException)v31);
lbl193:
                                                                        // 1 sources

                                                                        v32 = 3;
                                                                    }
                                                                    catch (IllegalArgumentException v33) {
                                                                        throw nj_.a((IllegalArgumentException)v33);
                                                                    }
                                                                }
                                                                if (v30 != v32) { /* pseudo: GOTO lbl208 */ }
                                                                this.D = 4;
                                                                v34 = new Object[1];
                                                                v34[0] = var6_4;
                                                                var17_10 = 0.66 * (this.C - s_.a(v34));
                                                                try {
                                                                    this.E = this.C - var17_10;
                                                                    break block140;
lbl208:
                                                                    // 1 sources

                                                                    v35 = nj_.l.level.noCollision(nj_.l.player.getBoundingBox().move(0.0, nj_.l.player.getDeltaMovement().y, 0.0));
                                                                }
                                                                catch (IllegalArgumentException v36) {
                                                                    throw nj_.a((IllegalArgumentException)v36);
                                                                }
                                                                try {
                                                                    try {
                                                                        if (v35) {
                                                                        }
                                                                        // pseudo: GOTO lbl231
                                                                    }
                                                                    catch (IllegalArgumentException v37) {
                                                                        throw nj_.a((IllegalArgumentException)v37);
                                                                    }
                                                                    v38 = nj_.l.player.verticalCollision;
                                                                }
                                                                catch (IllegalArgumentException v39) {
                                                                    throw nj_.a((IllegalArgumentException)v39);
                                                                }
                                                                try {
                                                                    if (!v38) break block141;
lbl231:
                                                                    // 2 sources

                                                                    this.D = 1;
                                                                }
                                                                catch (IllegalArgumentException v40) {
                                                                    throw nj_.a((IllegalArgumentException)v40);
                                                                }
                                                            }
                                                            this.E = this.C - this.C / 159.0;
                                                        }
                                                        v41 = new Object[1];
                                                        v41[0] = var6_4;
                                                        this.E = Math.max(this.E, s_.a(v41));
                                                        var17_11 = nj_.l.player.input.getMoveVector().y;
                                                        var18_12 = nj_.l.player.input.getMoveVector().x;
                                                        var19_13 = nj_.l.player.getYRot();
                                                        try {
                                                            try {
                                                                if (var17_11 == 0.0f) break block142;
                                                            }
                                                            catch (IllegalArgumentException v42) {
                                                                throw nj_.a((IllegalArgumentException)v42);
                                                            }
                                                            cfr_temp_3 = var18_12 - 0.0f;
                                                            v43 = cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 > 0.0f ? 1 : -1);
                                                            // pseudo: GOTO lbl263
                                                        }
                                                        catch (IllegalArgumentException v44) {
                                                            try {
                                                                throw nj_.a((IllegalArgumentException)v44);
lbl263:
                                                                // 1 sources

                                                                if (v43 == false) {
                                                                }
                                                                // pseudo: GOTO lbl275
                                                            }
                                                            catch (IllegalArgumentException v45) {
                                                                throw nj_.a((IllegalArgumentException)v45);
                                                            }
                                                        }
                                                    }
                                                    var11_7 = 0.0;
                                                    var15_9 = 0.0;
                                                    try {
                                                        break block143;
lbl275:
                                                        // 1 sources

                                                        cfr_temp_4 = var18_12 - 1.0f;
                                                        v46 = cfr_temp_4 == 0.0f ? 0 : (cfr_temp_4 > 0.0f ? 1 : -1);
                                                    }
                                                    catch (IllegalArgumentException v47) {
                                                        throw nj_.a((IllegalArgumentException)v47);
                                                    }
                                                    try {
                                                        try {
                                                            if (v46 >= 0) {
                                                            }
                                                            // pseudo: GOTO lbl315
                                                        }
                                                        catch (IllegalArgumentException v48) {
                                                            throw nj_.a((IllegalArgumentException)v48);
                                                        }
                                                        v49 = var19_13;
                                                        cfr_temp_5 = var17_11 - 0.0f;
                                                        v50 = cfr_temp_5 == 0.0f ? 0 : (cfr_temp_5 > 0.0f ? 1 : -1);
                                                        // pseudo: GOTO lbl300
                                                    }
                                                    catch (IllegalArgumentException v51) {
                                                        try {
                                                            throw nj_.a((IllegalArgumentException)v51);
lbl300:
                                                            // 1 sources

                                                            if (v50 <= 0) break block144;
                                                        }
                                                        catch (IllegalArgumentException v52) {
                                                            throw nj_.a((IllegalArgumentException)v52);
                                                        }
                                                    }
                                                    v53 = -45;
                                                    break block151;
                                                }
                                                v53 = 45;
                                            }
                                            var19_13 = v49 + (float)v53;
                                            var18_12 = 0.0f;
                                            try {
                                                break block145;
lbl315:
                                                // 1 sources

                                                cfr_temp_6 = var18_12 - -1.0f;
                                                v54 = cfr_temp_6 == 0.0f ? 0 : (cfr_temp_6 < 0.0f ? -1 : 1);
                                            }
                                            catch (IllegalArgumentException v55) {
                                                throw nj_.a((IllegalArgumentException)v55);
                                            }
                                            try {
                                                try {
                                                    if (v54 > 0) break block145;
                                                }
                                                catch (IllegalArgumentException v56) {
                                                    throw nj_.a((IllegalArgumentException)v56);
                                                }
                                                v57 = var19_13;
                                                cfr_temp_7 = var17_11 - 0.0f;
                                                v58 = cfr_temp_7 == 0.0f ? 0 : (cfr_temp_7 > 0.0f ? 1 : -1);
                                                // pseudo: GOTO lbl339
                                            }
                                            catch (IllegalArgumentException v59) {
                                                try {
                                                    throw nj_.a((IllegalArgumentException)v59);
lbl339:
                                                    // 1 sources

                                                    if (v58 <= 0) break block146;
                                                }
                                                catch (IllegalArgumentException v60) {
                                                    throw nj_.a((IllegalArgumentException)v60);
                                                }
                                            }
                                            v61 = 45;
                                            break block152;
                                        }
                                        v61 = -45;
                                    }
                                    var19_13 = v57 + (float)v61;
                                    var18_12 = 0.0f;
                                }
                                try {
                                    if (var17_11 > 0.0f) {
                                    }
                                    // pseudo: GOTO lbl364
                                }
                                catch (IllegalArgumentException v62) {
                                    throw nj_.a((IllegalArgumentException)v62);
                                }
                                var17_11 = 1.0f;
                                try {
                                    break block143;
lbl364:
                                    // 1 sources

                                    v63 = var17_11;
                                    v64 = 0.0f;
                                    // pseudo: GOTO lbl372
                                }
                                catch (IllegalArgumentException v65) {
                                    try {
                                        throw nj_.a((IllegalArgumentException)v65);
lbl372:
                                        // 1 sources

                                        cfr_temp_8 = v63 - v64;
                                        v66 = cfr_temp_8 == 0.0f ? 0 : (cfr_temp_8 < 0.0f ? -1 : 1);
                                    }
                                    catch (IllegalArgumentException v67) {
                                        throw nj_.a((IllegalArgumentException)v67);
                                    }
                                }
                                if (v66 < 0) {
                                    var17_11 = -1.0f;
                                }
                            }
                            var20_14 = Math.cos(Math.toRadians(var19_13 + 90.0f));
                            var22_15 = Math.sin(Math.toRadians(var19_13 + 90.0f));
                            try {
                                if (var17_11 != 0.0f) break block147;
                                // pseudo: GOTO lbl392
                            }
                            catch (IllegalArgumentException v68) {
                                throw nj_.a((IllegalArgumentException)v68);
lbl392:
                                // 1 sources

                                try {
                                    v69 = var18_12;
                                    // pseudo: GOTO lbl400
                                }
                                catch (IllegalArgumentException v70) {
                                    throw nj_.a((IllegalArgumentException)v70);
lbl400:
                                    // 1 sources

                                    try {
                                        if (v69 != 0.0f) break block147;
                                        // pseudo: GOTO lbl408
                                    }
                                    catch (IllegalArgumentException v71) {
                                        try {
                                            throw nj_.a((IllegalArgumentException)v71);
lbl408:
                                            // 1 sources

                                            var1_1.e = new Vec3(0.0, var13_8, 0.0);
                                            break block135;
                                        }
                                        catch (IllegalArgumentException v72) {
                                            throw nj_.a((IllegalArgumentException)v72);
                                        }
                                    }
                                }
                            }
                        }
                        var11_7 = (double)var17_11 * this.E * var20_14 + (double)var18_12 * this.E * var22_15;
                        var15_9 = (double)var17_11 * this.E * var22_15 - (double)var18_12 * this.E * var20_14;
                        var1_1.e = new Vec3(var11_7, var13_8, var15_9);
                    }
                    try {
                        try {
                            if (nj_.l.player.onGround()) {
                            }
                            // pseudo: GOTO lbl435
                        }
                        catch (IllegalArgumentException v73) {
                            throw nj_.a((IllegalArgumentException)v73);
                        }
                        ++this.B;
                        break block148;
                    }
                    catch (IllegalArgumentException v74) {
                        try {
                            throw nj_.a((IllegalArgumentException)v74);
lbl435:
                            // 1 sources

                            v75 = nj_.l.player.onGround();
                        }
                        catch (IllegalArgumentException v76) {
                            throw nj_.a((IllegalArgumentException)v76);
                        }
                    }
                    try {
                        try {
                            if (v75) break block148;
                        }
                        catch (IllegalArgumentException v77) {
                            throw nj_.a((IllegalArgumentException)v77);
                        }
                        v78 = this.B--;
                        // pseudo: GOTO lbl466
                    }
                    catch (IllegalArgumentException v79) {
                        try {
                            throw nj_.a((IllegalArgumentException)v79);
                        }
                        catch (IllegalArgumentException v80) {
                            try {
                                throw nj_.a((IllegalArgumentException)v80);
                            }
                            catch (IllegalArgumentException v81) {
                                throw nj_.a((IllegalArgumentException)v81);
                            }
                        }
lbl466:
                        // 2 sources

                        if (v78 != 0) {
                            // empty if block
                        }
                    }
                }
                v82 = new Object[2];
                v82[1] = 480.0;
                v82[0] = var8_5;
                try {
                    try {
                        if (!this.z.a(v82)) break block149;
                    }
                    catch (IllegalArgumentException v83) {
                        throw nj_.a((IllegalArgumentException)v83);
                    }
                    nj_.l.player.setDeltaMovement(0.0, nj_.l.player.getDeltaMovement().y(), 0.0);
                    this.A = false;
                }
                catch (IllegalArgumentException v84) {
                    throw nj_.a((IllegalArgumentException)v84);
                }
            }
            try {
                v85 = new Object[2];
                v85[1] = 780.0;
                v85[0] = var8_5;
                v86 = this.z.a(v85);
            }
            catch (IllegalArgumentException v87) {
                throw nj_.a((IllegalArgumentException)v87);
            }
            try {
                if (!v86) break block150;
                nj_.l.player.setDeltaMovement(0.0, nj_.l.player.getDeltaMovement().y(), 0.0);
                this.A = true;
                v88 = this.z;
            }
            catch (IllegalArgumentException v89) {
                throw nj_.a((IllegalArgumentException)v89);
            }
            v88.a(new Object[0]);
        }
    }

    private double a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        int n = (Integer)objectArray[2];
        l = F ^ l;
        try {
            if (n < 0) {
                throw new IllegalArgumentException();
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)6951877932692859605L, (long)l);
        }
        BigDecimal bigDecimal = new BigDecimal(d);
        bigDecimal = bigDecimal.setScale(n, RoundingMode.HALF_UP);
        return bigDecimal.doubleValue();
    }

    static {
        F = 80925254849784L;
        I = new HashMap(13);
        x = new nj_();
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

