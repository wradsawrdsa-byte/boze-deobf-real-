/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Option;
import dev.boze.client.PostPlayerTickEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.kf_;
import dev.boze.client.nM;
import dev.boze.client.oO;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import dev.boze.client.uZ;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.phys.Vec3;

public class kV
extends kf_ {
    private final BooleanOption K;
    private final BooleanOption L;
    private final BooleanOption M;
    private final rt_ N;
    private final rt_ O;
    private final rt_ P;
    private final BooleanOption Q;
    private final BooleanOption R;
    public static final kV S;
    private double T;
    private double[] U;
    private int V;
    private Vec3 W;
    private static final long X;
    private static final Map ab;

    public kV() {
        long l;
        long l10 = l = X ^ 0x7541C37F0B3AL;
        long l11 = l10 ^ 0x70E77A448BADL;
        int n = (int)(l11 >>> 48);
        int n10 = (int)(l11 << 16 >>> 32);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x4867D4DE1CEFL;
        long l13 = l10 ^ 0x8AD64F39FCCL;
        super((short)n, n10, n11, "Speedometer", "Shows your current speed", 40.0, 40.0);
        this.K = new BooleanOption("ShowPrefix", false, "Show prefix (Speed)");
        this.L = new BooleanOption("BPS", false, "Show speed in bp/s");
        this.M = new BooleanOption("Custom", false, "Use custom theme settings");
        this.N = new rt_(l12, "Prefix", qx_.O, "Prefix color", (Option)this.M);
        this.O = new rt_(l12, "Number", qx_.a, "Number color", (Option)this.M);
        this.P = new rt_(l12, "Suffix", qx_.j, "Suffix color", (Option)this.M);
        this.Q = new BooleanOption("Shadow", false, l13, "Text shadow", (Option)this.M);
        this.R = new BooleanOption("FlipOrder", false, l13, "Flip prefix and suffix order", (Option)this.M);
        this.T = 0.0;
        this.U = new double[30];
        this.V = 0;
        this.W = null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PostPlayerTickEvent postPlayerTickEvent) {
        block12: {
            block11: {
                long l = X ^ 0x3B87518CEC30L;
                String string = oO.b();
                try {
                    if (this.W != null) break block11;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.W = new Vec3(kV.l.player.getX(), 0.0, kV.l.player.getZ());
                return;
            }
            Vec3 vec3 = new Vec3(kV.l.player.getX(), 0.0, kV.l.player.getZ());
            this.T = vec3.distanceTo(this.W);
            this.W = vec3;
            try {
                if (this.V <= 29) break block12;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            this.V = 0;
        }
        this.U[this.V] = this.T;
        ++this.V;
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
        Object v11 = null;
        Object[] v12 = new Object[0];
        Object[] v13 = new Object[0];
        Object v14 = null;
        String v15 = null;
        Object v16 = null;
        Object v19 = null;
        Object v2 = null;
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
        Object v3 = null;
        Object v30 = null;
        String v31 = null;
        Object[] v32 = new Object[0];
        Object[] v33 = new Object[0];
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object v42 = null;
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        Object v48 = null;
        Object v49 = null;
        String v5 = null;
        Object[] v50 = new Object[0];
        Object v51 = null;
        Object v52 = null;
        Object[] v53 = new Object[0];
        Object[] v54 = new Object[0];
        Object v55 = null;
        Object v56 = null;
        Object v57 = null;
        Object v58 = null;
        Object v6 = null;
        Object v60 = null;
        Object v61 = null;
        Object v62 = null;
        Object v63 = null;
        Object v64 = null;
        Object v65 = null;
        Object v66 = null;
        Object[] v67 = new Object[0];
        Object v68 = null;
        Object[] v69 = new Object[0];
        Object v7 = null;
        Object[] v70 = new Object[0];
        Object v71 = null;
        Object v72 = null;
        Object v73 = null;
        Object v74 = null;
        Object v75 = null;
        Object v77 = null;
        Object v78 = null;
        Object v79 = null;
        Object v8 = null;
        Object v80 = null;
        Object v81 = null;
        Object v82 = null;
        Object v83 = null;
        Object[] v84 = new Object[0];
        Object var11_10 = null;
        Object var12_11 = null;
        Object var13_12 = null;
        Object var14_7 = null;
        Object var15_8 = null;
        Object var16_9 = null;
        Object var2_3 = null;
        long var3_2 = 0L;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block132: {
            block115: {
                block131: {
                    block114: {
                        block130: {
                            block113: {
                                block126: {
                                    block129: {
                                        block112: {
                                            block128: {
                                                block111: {
                                                    block127: {
                                                        block110: {
                                                            block117: {
                                                                block100: {
                                                                    block125: {
                                                                        block109: {
                                                                            block124: {
                                                                                block108: {
                                                                                    block123: {
                                                                                        block107: {
                                                                                            block122: {
                                                                                                block106: {
                                                                                                    block101: {
                                                                                                        block121: {
                                                                                                            block105: {
                                                                                                                block120: {
                                                                                                                    block104: {
                                                                                                                        block119: {
                                                                                                                            block103: {
                                                                                                                                block118: {
                                                                                                                                    block102: {
                                                                                                                                        block116: {
                                                                                                                                            block99: {
                                                                                                                                                var3_2 = (Long)var1_1[0];
                                                                                                                                                var2_3 = (GuiGraphicsExtractor)var1_1[1];
                                                                                                                                                v0 = var3_2;
                                                                                                                                                var5_4 = v0 ^ 116194821987560L;
                                                                                                                                                var7_5 = v0 ^ 138303242456193L;
                                                                                                                                                var9_6 = v0 ^ 58322229587257L;
                                                                                                                                                var14_7 = StringDecryptor.a("r", (long)-8943191425606346266L, (long)var3_2);
                                                                                                                                                try {
                                                                                                                                                    if (!this.M.a().booleanValue()) break block99;
                                                                                                                                                }
                                                                                                                                                catch (MatchException v1) {
                                                                                                                                                    throw v1;
                                                                                                                                                }
                                                                                                                                                catch (MatchException v2) {
                                                                                                                                                    throw v2;
                                                                                                                                                }
                                                                                                                                                v3 = this.R.a();
                                                                                                                                                break block116;
                                                                                                                                            }
                                                                                                                                            v3 = nM.x.N.a();
                                                                                                                                        }
                                                                                                                                        var15_8 = v3;
                                                                                                                                        v4 = this.L.a().booleanValue();
                                                                                                                                        if (var3_2 <= 0L) { /* pseudo: GOTO lbl29 */ }
                                                                                                                                        if (v4 != 0) {
                                                                                                                                            v5 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kV.b>";
                                                                                                                                        } else {
                                                                                                                                            v4 = 1166;
lbl29:
                                                                                                                                            // 2 sources

                                                                                                                                            v5 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kV.b>";
                                                                                                                                        }
                                                                                                                                        var16_9 = v5;
                                                                                                                                        v6 = this.K.a();
                                                                                                                                        if (var3_2 <= 0L) break block117;
                                                                                                                                        try {
                                                                                                                                            if (!v6) break block100;
                                                                                                                                        }
                                                                                                                                        catch (MatchException v7) {
                                                                                                                                            throw v7;
                                                                                                                                        }
                                                                                                                                        catch (MatchException v8) {
                                                                                                                                            throw v8;
                                                                                                                                        }
                                                                                                                                        if (var3_2 < 0L || !var15_8) break block101;
                                                                                                                                        v10 = this;
                                                                                                                                        v11 = var16_9;
                                                                                                                                        v12 = new Object[1];
                                                                                                                                        v13 = new Object[1];
                                                                                                                                        v13[0] = var7_5;
                                                                                                                                        v12[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v13, (long)-9203067063492801168L, (long)var3_2);
                                                                                                                                        v14 = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/kV.b>", v12);
                                                                                                                                        v15 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kV.b>";
                                                                                                                                        v16 = this;
                                                                                                                                        if (!v16.M.a().booleanValue()) break block102;
                                                                                                                                        v19 = this.P.a(new Object[0]);
                                                                                                                                        break block118;
                                                                                                                                    }
                                                                                                                                    v19 = nM.x.J.a(new Object[0]);
                                                                                                                                }
                                                                                                                                try {
                                                                                                                                    if (!this.M.a().booleanValue()) break block103;
                                                                                                                                }
                                                                                                                                catch (MatchException v20) {
                                                                                                                                    throw v20;
                                                                                                                                }
                                                                                                                                catch (MatchException v21) {
                                                                                                                                    throw v21;
                                                                                                                                }
                                                                                                                                v22 = this.O.a(new Object[0]);
                                                                                                                                break block119;
                                                                                                                            }
                                                                                                                            v22 = nM.x.K.a(new Object[0]);
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            if (!this.M.a().booleanValue()) break block104;
                                                                                                                        }
                                                                                                                        catch (MatchException v23) {
                                                                                                                            throw v23;
                                                                                                                        }
                                                                                                                        catch (MatchException v24) {
                                                                                                                            throw v24;
                                                                                                                        }
                                                                                                                        v25 = this.N.a(new Object[0]);
                                                                                                                        break block120;
                                                                                                                    }
                                                                                                                    v25 = nM.x.L.a(new Object[0]);
                                                                                                                }
                                                                                                                try {
                                                                                                                    if (!this.M.a().booleanValue()) break block105;
                                                                                                                }
                                                                                                                catch (MatchException v26) {
                                                                                                                    throw v26;
                                                                                                                }
                                                                                                                catch (MatchException v27) {
                                                                                                                    throw v27;
                                                                                                                }
                                                                                                                v28 = this.Q.a();
                                                                                                                break block121;
                                                                                                            }
                                                                                                            v28 = nM.x.M.a();
                                                                                                        }
                                                                                                        v29 = new Object[8];
                                                                                                        v29[7] = var9_6;
                                                                                                        v29[6] = (boolean)v28;
                                                                                                        v29[5] = v25;
                                                                                                        v29[4] = v22;
                                                                                                        v29[3] = v19;
                                                                                                        v29[2] = v15;
                                                                                                        v29[1] = v14;
                                                                                                        v29[0] = v11;
                                                                                                        StringDecryptor.a("\u00fd", (Object)v10, (Object)v29, (long)-9137325369785706727L, (long)var3_2);
                                                                                                        if (var3_2 > 0L) {
                                                                                                            return;
                                                                                                        }
                                                                                                    }
                                                                                                    try {
                                                                                                        v30 = this;
                                                                                                        v31 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kV.b>";
                                                                                                        v32 = new Object[1];
                                                                                                        v33 = new Object[1];
                                                                                                        v33[0] = var7_5;
                                                                                                        v32[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v33, (long)-9203067063492801168L, (long)var3_2);
                                                                                                        v34 = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/kV.b>", v32);
                                                                                                        v35 = var16_9;
                                                                                                        v36 = this;
                                                                                                    }
                                                                                                    catch (MatchException v37) {
                                                                                                        throw v37;
                                                                                                    }
                                                                                                    catch (MatchException v38) {
                                                                                                        throw v38;
                                                                                                    }
                                                                                                    if (!v36.M.a().booleanValue()) break block106;
                                                                                                    v40 = this.N.a(new Object[0]);
                                                                                                    break block122;
                                                                                                }
                                                                                                v40 = nM.x.L.a(new Object[0]);
                                                                                            }
                                                                                            try {
                                                                                                if (!this.M.a().booleanValue()) break block107;
                                                                                            }
                                                                                            catch (MatchException v41) {
                                                                                                throw v41;
                                                                                            }
                                                                                            catch (MatchException v42) {
                                                                                                throw v42;
                                                                                            }
                                                                                            v43 = this.O.a(new Object[0]);
                                                                                            break block123;
                                                                                        }
                                                                                        v43 = nM.x.K.a(new Object[0]);
                                                                                    }
                                                                                    try {
                                                                                        if (!this.M.a().booleanValue()) break block108;
                                                                                    }
                                                                                    catch (MatchException v44) {
                                                                                        throw v44;
                                                                                    }
                                                                                    catch (MatchException v45) {
                                                                                        throw v45;
                                                                                    }
                                                                                    v46 = this.P.a(new Object[0]);
                                                                                    break block124;
                                                                                }
                                                                                v46 = nM.x.J.a(new Object[0]);
                                                                            }
                                                                            try {
                                                                                if (!this.M.a().booleanValue()) break block109;
                                                                            }
                                                                            catch (MatchException v47) {
                                                                                throw v47;
                                                                            }
                                                                            catch (MatchException v48) {
                                                                                throw v48;
                                                                            }
                                                                            v49 = this.Q.a();
                                                                            break block125;
                                                                        }
                                                                        v49 = nM.x.M.a();
                                                                    }
                                                                    v50 = new Object[8];
                                                                    v50[7] = var9_6;
                                                                    v50[6] = (boolean)v49;
                                                                    v50[5] = v46;
                                                                    v50[4] = v43;
                                                                    v50[3] = v40;
                                                                    v50[2] = v35;
                                                                    v50[1] = v34;
                                                                    v50[0] = v31;
                                                                    StringDecryptor.a("\u00fd", (Object)v30, (Object)v50, (long)-9137325369785706727L, (long)var3_2);
                                                                    return;
                                                                }
                                                                v6 = var15_8;
                                                            }
                                                            if (!v6) break block126;
                                                            try {
                                                                v51 = this;
                                                                v52 = var16_9;
                                                                v53 = new Object[1];
                                                                v54 = new Object[1];
                                                                v54[0] = var7_5;
                                                                v53[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v54, (long)-9203067063492801168L, (long)var3_2);
                                                                v55 = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/kV.b>", v53);
                                                                v56 = this;
                                                            }
                                                            catch (MatchException v57) {
                                                                throw v57;
                                                            }
                                                            catch (MatchException v58) {
                                                                throw v58;
                                                            }
                                                            if (!v56.M.a().booleanValue()) break block110;
                                                            v60 = this.P.a(new Object[0]);
                                                            break block127;
                                                        }
                                                        v60 = nM.x.J.a(new Object[0]);
                                                    }
                                                    try {
                                                        if (!this.M.a().booleanValue()) break block111;
                                                    }
                                                    catch (MatchException v61) {
                                                        throw v61;
                                                    }
                                                    catch (MatchException v62) {
                                                        throw v62;
                                                    }
                                                    v63 = this.O.a(new Object[0]);
                                                    break block128;
                                                }
                                                v63 = nM.x.K.a(new Object[0]);
                                            }
                                            try {
                                                if (!this.M.a().booleanValue()) break block112;
                                            }
                                            catch (MatchException v64) {
                                                throw v64;
                                            }
                                            catch (MatchException v65) {
                                                throw v65;
                                            }
                                            v66 = this.Q.a();
                                            break block129;
                                        }
                                        v66 = nM.x.M.a();
                                    }
                                    var11_10 = v66;
                                    var12_11 = v63;
                                    var13_12 = v60;
                                    v67 = new Object[6];
                                    v67[5] = var11_10;
                                    v67[4] = var12_11;
                                    v67[3] = var13_12;
                                    v67[2] = var5_4;
                                    v67[1] = v55;
                                    v67[0] = v52;
                                    StringDecryptor.a("\u00fd", (Object)v51, (Object)v67, (long)-9025084835472661686L, (long)var3_2);
                                    if (var3_2 >= 0L) {
                                        return;
                                    }
                                }
                                try {
                                    v68 = this;
                                    v69 = new Object[1];
                                    v70 = new Object[1];
                                    v70[0] = var7_5;
                                    v69[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v70, (long)-9203067063492801168L, (long)var3_2);
                                    v71 = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/kV.b>", v69);
                                    v72 = var16_9;
                                    v73 = this;
                                }
                                catch (MatchException v74) {
                                    throw v74;
                                }
                                catch (MatchException v75) {
                                    throw v75;
                                }
                                if (!v73.M.a().booleanValue()) break block113;
                                v77 = this.O.a(new Object[0]);
                                break block130;
                            }
                            v77 = nM.x.K.a(new Object[0]);
                        }
                        try {
                            if (!this.M.a().booleanValue()) break block114;
                        }
                        catch (MatchException v78) {
                            throw v78;
                        }
                        catch (MatchException v79) {
                            throw v79;
                        }
                        v80 = this.P.a(new Object[0]);
                        break block131;
                    }
                    v80 = nM.x.J.a(new Object[0]);
                }
                try {
                    if (!this.M.a().booleanValue()) break block115;
                }
                catch (MatchException v81) {
                    throw v81;
                }
                catch (MatchException v82) {
                    throw v82;
                }
                v83 = this.Q.a();
                break block132;
            }
            v83 = nM.x.M.a();
        }
        var11_10 = v83;
        var12_11 = v80;
        var13_12 = v77;
        v84 = new Object[6];
        v84[5] = var11_10;
        v84[4] = var12_11;
        v84[3] = var13_12;
        v84[2] = var5_4;
        v84[1] = v72;
        v84[0] = v71;
        StringDecryptor.a("\u00fd", (Object)v68, (Object)v84, (long)-9025084835472661686L, (long)var3_2);
    }

    private double p(Object[] objectArray) {
        double d;
        long l;
        block5: {
            long l10 = (Long)objectArray[0];
            l = (l10 = X ^ l10) ^ 0x32A36B71E93AL;
            double d9 = 0.0;
            CallSite callSite = StringDecryptor.a("r", (long)4704101550800100173L, (long)l10);
            for (int i = 0; i < 30; ++i) {
                d = d9 + this.U[i];
                if (callSite != null) {
                    d9 = d;
                    continue;
                }
                break block5;
            }
            d = d9 / 30.0;
        }
        double d10 = d;
        if (this.L.a().booleanValue()) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            return d10 * 20.0 * uZ.a(objectArray2);
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        return d10 * 20.0 * 3.6 * uZ.a(objectArray3);
    }

    static {
        X = 79640891002410L;
        ab = new HashMap(13);
        S = new kV();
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

