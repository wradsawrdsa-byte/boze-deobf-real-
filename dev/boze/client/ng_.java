/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.cB;
import dev.boze.client.cC;
import dev.boze.client.ct_;
import dev.boze.client.dR;
import dev.boze.client.dv_;
import dev.boze.client.fV;
import dev.boze.client.gF;
import dev.boze.client.gc_;
import dev.boze.client.nA;
import dev.boze.client.sH;
import dev.boze.client.u9;
import dev.boze.client.uZ;
import dev.boze.client.un_;
import dev.boze.client.uq_;
import dev.boze.client.us_;
import dev.boze.client.wD;
import dev.boze.client.we_;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ng_
extends Module {
    public static final ng_ x;
    private final ModeOption y;
    private final ModeOption z;
    private final IntOption A;
    private final FloatOption B;
    private final DoubleOption C;
    private final IntOption D;
    private final DoubleOption E;
    private final IntOption F;
    private final DoubleOption G;
    private final BooleanOption H;
    private final BooleanOption I;
    private final we_ J;
    private final BlockPos.MutableBlockPos K;
    private us_ L;
    private ArrayList M;
    private int N;
    private boolean O;
    private boolean P;
    private final Timer Q;
    private static final long R;
    private static final Map U;

    public ng_() {
        long l;
        long l10 = l = R ^ 0x531503365D0DL;
        long l11 = l10 ^ 0x7F39795B749CL;
        long l12 = l10 ^ 0x22EC2BD0C37FL;
        super("HoleTP", "Get into holes easier", ModuleCategory.Movement, l12);
        this.y = new ModeOption("Mode", cC.Path, "Mode for HoleTP\n - Normal: Normal hole tp\n - Path: Physics-based path walking\n - Baritone: Baritone with timer\nNote: Baritone only works when Baritone is loaded\n");
        this.z = new ModeOption("Blocks", cB.BlastProof, "Blocks that count as hole walls\n - BlastProof: Obsidian, Bedrock, etc. (blast resistance >= 600)\n - Bedrock: Only unbreakable blocks (bedrock, etc.)\n - Any: Any solid block that blocks movement\n");
        this.A = new IntOption("Range", 10, 5, 25, 1, "Range for detecting holes", () -> {
            boolean bl;
            long l = R ^ 0x271513B51486L;
            try {
                bl = this.y.a() != cC.Normal;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.B = new FloatOption("Timer", 1.0f, 1.0f, 10.0f, 0.1f, "Timer speed multiplier", () -> {
            cC cC2;
            Enum enum_;
            long l = R ^ 0x18BFEC8E80E4L;
            String string = ct_.b();
            try {
                enum_ = this.y.a();
                cC2 = cC.Path;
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
                if (enum_ == cC2) return true;
            }
            try {
                if (this.y.a() != cC.Baritone) return false;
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
                if (!sH.a()) return false;
            }
            return true;
        });
        this.C = new DoubleOption("Timeout", 5.0, 0.5, 20.0, 0.1, "Timeout for baritone in seconds", () -> {
            long l = R ^ 0x875D18CF7B8L;
            String string = ct_.b();
            try {
                if (this.y.a() != cC.Baritone) return false;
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
                if (!sH.a()) return false;
            }
            return true;
        });
        this.D = new IntOption("Height", 3, 1, 10, 1, "Max height for detecting holes", () -> {
            boolean bl;
            long l = R ^ 0x287317C16E4L;
            try {
                bl = this.y.a() == cC.Normal;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.E = new DoubleOption("PullInwards", 0.0, 0.0, 1.0, 0.01, "Horizontal velocity added towards nearby holes\nSet to 0 to disable\n", () -> {
            boolean bl;
            long l = R ^ 0x27AE2AE9E369L;
            try {
                bl = this.y.a() == cC.Normal;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.F = new IntOption("Range", 3, 1, 5, 1, "Horizontal range for pulling towards holes", () -> {
            ng_ ng_2;
            long l = R ^ 0x36C07ED20128L;
            String string = ct_.b();
            try {
                ng_2 = this;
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
                if (ng_2.y.a() != cC.Normal) return false;
            }
            ng_ ng_3 = this;
            try {
                if (!(ng_3.E.a(new Object[0]) > 0.0)) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, this.E, l11);
        this.G = new DoubleOption("PullDown", 0.0, 0.0, 1.0, 0.01, "Pull down into holes", () -> {
            boolean bl;
            long l = R ^ 0x4032FB97893DL;
            try {
                bl = this.y.a() == cC.Normal;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.H = new BooleanOption("DisableSpeed", true, "Disable speed module after anchoring", () -> {
            boolean bl;
            long l = R ^ 0x4F4657435D31L;
            try {
                bl = this.y.a() == cC.Normal;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.I = new BooleanOption("LagBackDisable", true, "Disable on lag-back");
        this.J = new we_(false, true, true, false);
        this.K = new BlockPos.MutableBlockPos();
        this.L = null;
        this.M = null;
        this.N = 0;
        this.O = false;
        this.P = false;
        this.Q = new Timer();
    }

    @Override
    public void l() {
        long l = R ^ 0x72BF5F2D5E3EL;
        long l10 = l ^ 0x1F21F70CD984L;
        Object[] objectArray = new Object[2];
        objectArray[1] = this;
        objectArray[0] = l10;
        uZ.b(objectArray);
        this.O = false;
        this.L = null;
        this.M = null;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=800)
    public void a(gF var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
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
        Object v24 = null;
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
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object v42 = null;
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        boolean v48 = false;
        Object v49 = null;
        Object v5 = null;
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
        boolean v67 = false;
        Object v68 = null;
        Object v69 = null;
        Object v7 = null;
        boolean v70 = false;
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
        Object v82 = null;
        Object v83 = null;
        Object v84 = null;
        Object v85 = null;
        Object v86 = null;
        Object v87 = null;
        Object v88 = null;
        Object v89 = null;
        Object v9 = null;
        Object v90 = null;
        Object v91 = null;
        Object v92 = null;
        Object var10_10 = null;
        Object var10_11 = null;
        Object var11_12 = null;
        double var11_13 = 0.0;
        double var13_14 = 0.0;
        Object var15_15 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        Object var5_4 = null;
        Object var6_5 = null;
        Object var7_6 = null;
        Object var8_7 = null;
        Object var9_8 = null;
        Object var9_9 = null;
        block174: {
            block172: {
                block171: {
                    block170: {
                        block169: {
                            block168: {
                                block167: {
                                    block166: {
                                        block165: {
                                            block164: {
                                                block163: {
                                                    block162: {
                                                        var2_2 = ng_.R ^ 56006840024865L;
                                                        var4_3 = ct_.b();
                                                        try {
                                                            if (this.O == false) return;
                                                            // pseudo: GOTO lbl13
                                                        }
                                                        catch (MatchException v0) {
                                                            try {
                                                                throw new RuntimeException(v0);
lbl13:
                                                                // 1 sources

                                                                v1 = this;
                                                            }
                                                            catch (MatchException v2) {
                                                                throw new RuntimeException(v2);
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                if (v1.y.a() != cC.Path) return;
                                                            }
                                                            catch (MatchException v3) {
                                                                throw new RuntimeException(v3);
                                                            }
                                                            v4 = this;
                                                        }
                                                        catch (MatchException v5) {
                                                            throw new RuntimeException(v5);
                                                        }
                                                        try {
                                                            try {
                                                                if (v4.M == null) {
                                                                    return;
                                                                }
                                                            }
                                                            catch (MatchException v6) {
                                                                throw new RuntimeException(v6);
                                                            }
                                                        }
                                                        catch (MatchException v7) {
                                                            throw new RuntimeException(v7);
                                                        }
                                                        try {
                                                            if (this.N >= this.M.size()) {
                                                                return;
                                                            }
                                                        }
                                                        catch (MatchException v8) {
                                                            try {
                                                                throw new RuntimeException(v8);
                                                            }
                                                            catch (MatchException v9) {
                                                                throw new RuntimeException(v9);
                                                            }
                                                        }
                                                        try {
                                                            v10 = ng_.l.player.onGround();
                                                        }
                                                        catch (MatchException v11) {
                                                            throw new RuntimeException(v11);
                                                        }
                                                        if (!v10) { /* pseudo: GOTO lbl71 */ }
                                                        var5_4 = BlockPos.containing(ng_.l.player.getX(), ng_.l.player.getY() + 0.5, ng_.l.player.getZ());
                                                        try {
                                                            break block162;
lbl71:
                                                            // 1 sources

                                                            v12 = ng_.l.player;
                                                        }
                                                        catch (MatchException v13) {
                                                            throw new RuntimeException(v13);
                                                        }
                                                        var5_4 = BlockPos.containing(v12.position());
                                                    }
                                                    var6_5 = (wD)this.M.get(this.N);
                                                    var7_6 = this.M.indexOf(var5_4);
                                                    try {
                                                        if (var5_4.equals(var6_5)) {
                                                        }
                                                        // pseudo: GOTO lbl192
                                                    }
                                                    catch (MatchException v14) {
                                                        throw new RuntimeException(v14);
                                                    }
                                                    var8_7 = 0;
                                                    try {
                                                        if (this.N + 1 >= this.M.size()) break block163;
                                                    }
                                                    catch (MatchException v15) {
                                                        throw new RuntimeException(v15);
                                                    }
                                                    var9_8 = (wD)this.M.get(this.N + 1);
                                                    try {
                                                        if (var9_8.getX() != var6_5.getX()) { /* pseudo: GOTO lbl_1000 */ }
                                                        // pseudo: GOTO lbl106
                                                    }
                                                    catch (MatchException v16) {
                                                        try {
                                                            throw new RuntimeException(v16);
lbl106:
                                                            // 1 sources

                                                            v17 = var9_8.getZ();
                                                            v18 = var6_5.getZ();
                                                        }
                                                        catch (MatchException v19) {
                                                            throw new RuntimeException(v19);
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            if (v17 == v18) {
                                                            }
                                                            // pseudo: GOTO lbl_1000
                                                        }
                                                        catch (MatchException v20) {
                                                            throw new RuntimeException(v20);
                                                        }
                                                        v21 = var9_8.getY();
                                                        // pseudo: GOTO lbl129
                                                    }
                                                    catch (MatchException v22) {
                                                        try {
                                                            throw new RuntimeException(v22);
lbl129:
                                                            // 1 sources

                                                            v23 = var6_5.getY();
                                                        }
                                                        catch (MatchException v24) {
                                                            throw new RuntimeException(v24);
                                                        }
                                                    }
                                                    if (v21 > v23) {
                                                        v25 = 1;
                                                    } else lbl_1000:
                                                    // 3 sources

                                                    {
                                                        v25 = 0;
                                                    }
                                                    var8_7 = v25;
                                                }
                                                try {
                                                    try {
                                                        if (var8_7 != 0) {
                                                        }
                                                        // pseudo: GOTO lbl165
                                                    }
                                                    catch (MatchException v26) {
                                                        throw new RuntimeException(v26);
                                                    }
                                                    v27 = ng_.l.player.onGround();
                                                    // pseudo: GOTO lbl157
                                                }
                                                catch (MatchException v28) {
                                                    throw new RuntimeException(v28);
lbl157:
                                                    // 1 sources

                                                    try {
                                                        if (!v27) break block164;
                                                        // pseudo: GOTO lbl165
                                                    }
                                                    catch (MatchException v29) {
                                                        throw new RuntimeException(v29);
lbl165:
                                                        // 2 sources

                                                        try {
                                                            ++this.N;
                                                            v30 = this;
                                                            // pseudo: GOTO lbl174
                                                        }
                                                        catch (MatchException v31) {
                                                            try {
                                                                throw new RuntimeException(v31);
lbl174:
                                                                // 1 sources

                                                                v32 = v30.N;
                                                            }
                                                            catch (MatchException v33) {
                                                                throw new RuntimeException(v33);
                                                            }
                                                        }
                                                    }
                                                }
                                                try {
                                                    if (v32 >= this.M.size()) {
                                                        return;
                                                    }
                                                }
                                                catch (MatchException v34) {
                                                    throw new RuntimeException(v34);
                                                }
                                                var6_5 = (wD)this.M.get(this.N);
                                            }
                                            try {
                                                break block165;
lbl192:
                                                // 1 sources

                                                v35 = var7_6;
                                            }
                                            catch (MatchException v36) {
                                                throw new RuntimeException(v36);
                                            }
                                            try {
                                                if (v35 <= this.N) break block165;
                                            }
                                            catch (MatchException v37) {
                                                throw new RuntimeException(v37);
                                            }
                                            var8_7 = var7_6 + 1;
                                            try {
                                                if (var8_7 >= this.M.size()) break block165;
                                            }
                                            catch (MatchException v38) {
                                                throw new RuntimeException(v38);
                                            }
                                            var9_8 = (wD)this.M.get(var8_7);
                                            var10_10 = (wD)this.M.get(var7_6);
                                            try {
                                                if (var9_8.getX() != var10_10.getX()) { /* pseudo: GOTO lbl_1000 */ }
                                                // pseudo: GOTO lbl223
                                            }
                                            catch (MatchException v39) {
                                                try {
                                                    throw new RuntimeException(v39);
lbl223:
                                                    // 1 sources

                                                    v40 = var9_8.getZ();
                                                    v41 = var10_10.getZ();
                                                }
                                                catch (MatchException v42) {
                                                    throw new RuntimeException(v42);
                                                }
                                            }
                                            try {
                                                try {
                                                    if (v40 == v41) {
                                                    }
                                                    // pseudo: GOTO lbl_1000
                                                }
                                                catch (MatchException v43) {
                                                    throw new RuntimeException(v43);
                                                }
                                                v44 = var9_8.getY();
                                                // pseudo: GOTO lbl246
                                            }
                                            catch (MatchException v45) {
                                                try {
                                                    throw new RuntimeException(v45);
lbl246:
                                                    // 1 sources

                                                    v46 = var10_10.getY();
                                                }
                                                catch (MatchException v47) {
                                                    throw new RuntimeException(v47);
                                                }
                                            }
                                            if (v44 > v46) {
                                                v48 = true;
                                            } else lbl_1000:
                                            // 3 sources

                                            {
                                                v48 = false;
                                            }
                                            var11_12 = v48;
                                            try {
                                                v49 = var11_12;
                                                if (!v49) { /* pseudo: GOTO lbl282 */ }
                                                // pseudo: GOTO lbl266
                                            }
                                            catch (MatchException v50) {
                                                throw new RuntimeException(v50);
lbl266:
                                                // 1 sources

                                                try {
                                                    v51 = ng_.l.player.onGround();
                                                    // pseudo: GOTO lbl274
                                                }
                                                catch (MatchException v52) {
                                                    throw new RuntimeException(v52);
lbl274:
                                                    // 1 sources

                                                    try {
                                                        if (!v51) break block165;
                                                        // pseudo: GOTO lbl282
                                                    }
                                                    catch (MatchException v53) {
                                                        throw new RuntimeException(v53);
lbl282:
                                                        // 2 sources

                                                        try {
                                                            this.N = var8_7;
                                                            v54 = this;
                                                            // pseudo: GOTO lbl291
                                                        }
                                                        catch (MatchException v55) {
                                                            try {
                                                                throw new RuntimeException(v55);
lbl291:
                                                                // 1 sources

                                                                v56 = v54.N;
                                                            }
                                                            catch (MatchException v57) {
                                                                throw new RuntimeException(v57);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            try {
                                                if (v56 >= this.M.size()) {
                                                    return;
                                                }
                                            }
                                            catch (MatchException v58) {
                                                throw new RuntimeException(v58);
                                            }
                                            var6_5 = (wD)this.M.get(this.N);
                                        }
                                        var1_1.b = false;
                                        var1_1.c = false;
                                        var1_1.d = false;
                                        var1_1.e = false;
                                        var1_1.f = false;
                                        var1_1.h = true;
                                        try {
                                            v59 = var6_5.getX();
                                        }
                                        catch (MatchException v60) {
                                            throw new RuntimeException(v60);
                                        }
                                        try {
                                            if (var5_4.getX() != v59) { /* pseudo: GOTO lbl337 */ }
                                            v61 = var5_4.getZ();
                                            // pseudo: GOTO lbl329
                                        }
                                        catch (MatchException v62) {
                                            throw new RuntimeException(v62);
lbl329:
                                            // 1 sources

                                            try {
                                                if (v61 == var6_5.getZ()) break block166;
                                                // pseudo: GOTO lbl337
                                            }
                                            catch (MatchException v63) {
                                                try {
                                                    throw new RuntimeException(v63);
lbl337:
                                                    // 2 sources

                                                    v64 = 1;
                                                    break block167;
                                                }
                                                catch (MatchException v65) {
                                                    throw new RuntimeException(v65);
                                                }
                                            }
                                        }
                                    }
                                    v64 = 0;
                                }
                                var8_7 = v64;
                                try {
                                    if (var5_4.getY() >= var6_5.getY()) break block168;
                                    // pseudo: GOTO lbl355
                                }
                                catch (MatchException v66) {
                                    try {
                                        throw new RuntimeException(v66);
lbl355:
                                        // 1 sources

                                        v67 = true;
                                        break block169;
                                    }
                                    catch (MatchException v68) {
                                        throw new RuntimeException(v68);
                                    }
                                }
                            }
                            v67 = false;
                        }
                        var9_9 = v67;
                        try {
                            if (var5_4.getY() <= var6_5.getY()) break block170;
                            // pseudo: GOTO lbl373
                        }
                        catch (MatchException v69) {
                            try {
                                throw new RuntimeException(v69);
lbl373:
                                // 1 sources

                                v70 = true;
                                break block171;
                            }
                            catch (MatchException v71) {
                                throw new RuntimeException(v71);
                            }
                        }
                    }
                    v70 = false;
                }
                var10_11 = v70;
                try {
                    if (var8_7 == 0) break block172;
                }
                catch (MatchException v72) {
                    throw new RuntimeException(v72);
                }
                var11_13 = (double)var6_5.getX() + 0.5 - ng_.l.player.getX();
                var13_14 = (double)var6_5.getZ() + 0.5 - ng_.l.player.getZ();
                var15_15 = (float)Math.toDegrees(Math.atan2(-var11_13, var13_14));
                ng_.l.player.setYRot(var15_15);
            }
            try {
                try {
                    if (var8_7 != 0) {
                    }
                    // pseudo: GOTO lbl427
                }
                catch (MatchException v73) {
                    throw new RuntimeException(v73);
                }
                var1_1.b = true;
                v74 = ng_.l.player.onGround();
                // pseudo: GOTO lbl412
            }
            catch (MatchException v75) {
                try {
                    throw new RuntimeException(v75);
lbl412:
                    // 1 sources

                    if (v74 == false) return;
                }
                catch (MatchException v76) {
                    throw new RuntimeException(v76);
                }
            }
            try {
                if (var9_9 == false) return;
                var1_1.f = true;
                return;
            }
            catch (MatchException v77) {
                try {
                    throw new RuntimeException(v77);
lbl427:
                    // 1 sources

                    v78 = var9_9;
                }
                catch (MatchException v79) {
                    throw new RuntimeException(v79);
                }
            }
            try {
                try {
                    if (v78) {
                    }
                    // pseudo: GOTO lbl456
                }
                catch (MatchException v80) {
                    throw new RuntimeException(v80);
                }
                if (ng_.l.player.onGround() == false) return;
                // pseudo: GOTO lbl449
            }
            catch (MatchException v81) {
                try {
                    throw new RuntimeException(v81);
lbl449:
                    // 1 sources

                    var1_1.f = true;
                    return;
                }
                catch (MatchException v82) {
                    try {
                        throw new RuntimeException(v82);
lbl456:
                        // 1 sources

                        v83 = var10_11;
                    }
                    catch (MatchException v84) {
                        throw new RuntimeException(v84);
                    }
                }
            }
            try {
                try {
                    if (v83 == false) return;
                }
                catch (MatchException v85) {
                    throw new RuntimeException(v85);
                }
            }
            catch (MatchException v86) {
                throw new RuntimeException(v86);
            }
            while (true) {
                if (++this.N >= this.M.size() - 1) break block174;
                {
                    if (true) { // pseudo catch (MatchException v87)
                        try {
                            throw new RuntimeException(v87);
                        }
                        catch (MatchException v88) {
                            throw new RuntimeException(v88);
                        }
                    }
                }
                v89 = ((wD)this.M.get(this.N)).below().equals(this.M.get(this.N + 1));
                if (v89) {
                    continue;
                }
                break;
            }
            if (true) { // pseudo catch (MatchException v90)
                try {
                    throw new RuntimeException(v90);
                }
                catch (MatchException v91) {
                    throw new RuntimeException(v91);
                }
            }
        }
        try {
            if (ng_.l.player.onGround() == false) return;
            var1_1.b = true;
            return;
        }
        catch (MatchException v92) {
            throw new RuntimeException(v92);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=600)
    public void a(gc_ var1_1) {
        long v0 = 0L;
        long v1 = 0L;
        Object[] v10 = new Object[0];
        Object v100 = null;
        Object v101 = null;
        Object v102 = null;
        Object v103 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object[] v18 = new Object[0];
        Object[] v19 = new Object[0];
        Object[] v2 = new Object[0];
        Object[] v20 = new Object[0];
        Object v21 = null;
        Object v22 = null;
        Object[] v23 = new Object[0];
        Object[] v24 = new Object[0];
        Object[] v25 = new Object[0];
        Object v26 = null;
        Object v27 = null;
        Object[] v28 = new Object[0];
        Object[] v29 = new Object[0];
        Object v3 = null;
        Object v30 = null;
        Object[] v31 = new Object[0];
        Object v32 = null;
        Object v33 = null;
        Object[] v34 = new Object[0];
        Object[] v35 = new Object[0];
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object v42 = null;
        Object[] v43 = new Object[0];
        Object v44 = null;
        Object[] v45 = new Object[0];
        Object[] v46 = new Object[0];
        Object v47 = null;
        Object v48 = null;
        Object[] v49 = new Object[0];
        Object v5 = null;
        Object v50 = null;
        Object v51 = null;
        Object v52 = null;
        Object v53 = null;
        Object v54 = null;
        Object v55 = null;
        Object v56 = null;
        Object v57 = null;
        Object[] v58 = new Object[0];
        Object[] v59 = new Object[0];
        Object v6 = null;
        Object[] v60 = new Object[0];
        Object v61 = null;
        Object v62 = null;
        Object v63 = null;
        Object[] v64 = new Object[0];
        Object[] v65 = new Object[0];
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
        Object[] v76 = new Object[0];
        Object[] v77 = new Object[0];
        Object v78 = null;
        Object v79 = null;
        Object v8 = null;
        Object v80 = null;
        Object v81 = null;
        Object v82 = null;
        Object[] v83 = new Object[0];
        Object v84 = null;
        Object[] v85 = new Object[0];
        Object v86 = null;
        Object v87 = null;
        Object v88 = null;
        Object v89 = null;
        Object[] v9 = new Object[0];
        Object v90 = null;
        Object v91 = null;
        Object v92 = null;
        Object[] v93 = new Object[0];
        Object v94 = null;
        Object v95 = null;
        Object[] v96 = new Object[0];
        Object v97 = null;
        Object v98 = null;
        Object v99 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        Object var18_10 = null;
        Object var20_11 = null;
        long var21_12 = 0L;
        long var23_13 = 0L;
        long var25_14 = 0L;
        long var27_15 = 0L;
        long var29_16 = 0L;
        long var2_2 = 0L;
        long var31_17 = 0L;
        Object var33_20 = null;
        Object var34_18 = null;
        Object var35_19 = null;
        Object var36_21 = null;
        Object var37_22 = null;
        Object var37_23 = null;
        boolean var37_24 = false;
        Object var38_25 = null;
        Object var39_26 = null;
        Object var39_27 = null;
        Object var39_28 = null;
        double var40_30 = 0.0;
        Object var41_29 = null;
        double var42_31 = 0.0;
        Object var44_32 = null;
        Object var46_33 = null;
        Object var48_34 = null;
        long var4_3 = 0L;
        Object var50_35 = null;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block150: {
            block151: {
                block149: {
                    block148: {
                        block147: {
                            block146: {
                                block144: {
                                    block145: {
                                        block143: {
                                            block142: {
                                                block140: {
                                                    block141: {
                                                        v0 = var2_2 = ng_.R ^ 27313132081610L;
                                                        var4_3 = v0 ^ 128960648746608L;
                                                        var6_4 = v0 ^ 20857248173150L;
                                                        var8_5 = v0 ^ 125387684375903L;
                                                        var10_6 = v0 ^ 1626183809566L;
                                                        var12_7 = v0 ^ 136966379930368L;
                                                        var14_8 = v0 ^ 1347483801617L;
                                                        var16_9 = v0 ^ 2359736013540L;
                                                        v1 = v0 ^ 139691527270275L;
                                                        var18_10 = v1 >>> 8;
                                                        var20_11 = (int)(v1 << 56 >>> 56);
                                                        var21_12 = v0 ^ 119462061548228L;
                                                        var23_13 = v0 ^ 112688225931039L;
                                                        var25_14 = v0 ^ 5048192462245L;
                                                        var27_15 = v0 ^ 6749761727376L;
                                                        var29_16 = v0 ^ 132656989588025L;
                                                        var31_17 = v0 ^ 18375729762034L;
                                                        var34_18 = (int)Math.floor(ng_.l.player.getX());
                                                        var35_19 = (int)Math.floor(ng_.l.player.getY());
                                                        var33_20 = ct_.b();
                                                        var36_21 = (int)Math.floor(ng_.l.player.getZ());
                                                        try {
                                                            v2 = new Object[2];
                                                            v2[1] = this;
                                                            v2[0] = var4_3;
                                                            uZ.b(v2);
                                                            v3 = this.y.a();
                                                            v4 = cC.Baritone;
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
                                                        {
                                                            if (v3 != v4) { /* pseudo: GOTO lbl_1000 */ }
                                                            // pseudo: if (sH.a()) goto lbl72
                                                        }
                                                        // 1 sources

                                                        {
                                                            v9 = new Object[2];
                                                            v9[1] = var23_13;
                                                            v9[0] = new un_(this.a(), "Baritone is required for Baritone mode", dv_.WARNING, dR.Red);
                                                            uq_.a(v9);
                                                            v10 = new Object[2];
                                                            v10[1] = var6_4;
                                                            v10[0] = false;
                                                            this.n(v10);
                                                            return;
                                                        }
lbl72:
                                                        // 1 sources

                                                        try {
                                                            v11 = this.P;
                                                        }
                                                        catch (MatchException v12) {
                                                            throw new RuntimeException(v12);
                                                        }
                                                        try {
                                                            if (!v11) break block140;
                                                        }
                                                        catch (MatchException v13) {
                                                            try {
                                                                throw new RuntimeException(v13);
                                                            }
                                                            catch (MatchException v14) {
                                                                try {
                                                                    throw new RuntimeException(v14);
                                                                }
                                                                catch (MatchException v15) {
                                                                    try {
                                                                        throw new RuntimeException(v15);
                                                                    }
                                                                    catch (MatchException v16) {
                                                                        try {
                                                                            throw new RuntimeException(v16);
                                                                        }
                                                                        catch (MatchException v17) {
                                                                            throw new RuntimeException(v17);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        {
                                                            v18 = new Object[1];
                                                            v18[0] = var27_15;
                                                            if (sH.c(v18)) break block141;
                                                        }
                                                        this.P = false;
                                                        v19 = new Object[2];
                                                        v19[1] = var6_4;
                                                        v19[0] = false;
                                                        this.n(v19);
                                                        return;
                                                    }
                                                    try {
                                                        v20 = new Object[2];
                                                        v20[1] = this.C.a(new Object[0]) * 1000.0;
                                                        v20[0] = var14_8;
                                                        v21 = this.Q.a(v20);
                                                    }
                                                    catch (MatchException v22) {
                                                        throw new RuntimeException(v22);
                                                    }
                                                    try {
                                                        if (v21) {
                                                            v23 = new Object[2];
                                                            v23[1] = var23_13;
                                                            v23[0] = new un_(this.a(), "Baritone timeout", dv_.WARNING, dR.Red);
                                                            uq_.a(v23);
                                                            v24 = new Object[2];
                                                            v24[1] = var31_17;
                                                            v24[0] = "stop";
                                                            sH.a(v24);
                                                            v25 = new Object[2];
                                                            v25[1] = var6_4;
                                                            v25[0] = false;
                                                            this.n(v25);
                                                            return;
                                                        }
                                                    }
                                                    catch (MatchException v26) {
                                                        try {
                                                            throw new RuntimeException(v26);
                                                        }
                                                        catch (MatchException v27) {
                                                            throw new RuntimeException(v27);
                                                        }
                                                    }
                                                    v28 = new Object[4];
                                                    v28[3] = var10_6;
                                                    v28[2] = (double)this.B.a(new Object[0]).floatValue();
                                                    v28[1] = 15;
                                                    v28[0] = this;
                                                    uZ.a(v28);
                                                    return;
                                                }
                                                v29 = new Object[4];
                                                v29[3] = var25_14;
                                                v29[2] = var36_21;
                                                v29[1] = var35_19;
                                                v29[0] = var34_18;
                                                var37_22 = this.b(v29);
                                                try {
                                                    try {
                                                        if (var37_22 == null) break block142;
                                                    }
                                                    catch (MatchException v30) {
                                                        throw new RuntimeException(v30);
                                                    }
                                                    v31 = new Object[2];
                                                    v31[1] = var37_22;
                                                    v31[0] = var16_9;
                                                    sH.f(v31);
                                                    this.P = true;
                                                    this.Q.a(new Object[0]);
                                                    break block143;
                                                }
                                                catch (MatchException v32) {
                                                    try {
                                                        throw new RuntimeException(v32);
                                                    }
                                                    catch (MatchException v33) {
                                                        throw new RuntimeException(v33);
                                                    }
                                                }
                                            }
                                            v34 = new Object[2];
                                            v34[1] = var23_13;
                                            v34[0] = new un_(this.a(), "No holes found", dv_.WARNING, dR.Red);
                                            uq_.a(v34);
                                            v35 = new Object[2];
                                            v35[1] = var6_4;
                                            v35[0] = false;
                                            this.n(v35);
                                        }
                                        try {
                                            return;
                                        }
                                        catch (MatchException v36) {
                                            try {
                                                throw new RuntimeException(v36);
                                            }
                                            catch (MatchException v37) {
                                                throw new RuntimeException(v37);
                                            }
                                        }
                                        // 1 sources

                                        {
                                            v38 = this.y.a();
                                        }
                                        if (v38 != cC.Path) { /* pseudo: GOTO lbl_1000 */ }
                                        try {
                                            try {
                                                if (this.L == null) break block144;
                                            }
                                            catch (MatchException v39) {
                                                throw new RuntimeException(v39);
                                            }
                                        }
                                        catch (MatchException v40) {
                                            try {
                                                throw new RuntimeException(v40);
                                            }
                                            catch (MatchException v41) {
                                                try {
                                                    throw new RuntimeException(v41);
                                                }
                                                catch (MatchException v42) {
                                                    throw new RuntimeException(v42);
                                                }
                                            }
                                        }
                                        {
                                            v43 = new Object[1];
                                            v43[0] = var29_16;
                                            this.L.a(v43);
                                            v44 = this.L.r(new Object[0]);
                                            if (!v44) break block145;
                                        }
                                        v45 = new Object[2];
                                        v45[1] = var23_13;
                                        v45[0] = new un_(this.a(), "Unable to find path", dv_.WARNING, dR.Red);
                                        uq_.a(v45);
                                        this.L = null;
                                        v46 = new Object[2];
                                        v46[1] = var6_4;
                                        v46[0] = false;
                                        this.n(v46);
                                        return;
                                    }
                                    try {
                                        v47 = this.L.q(new Object[0]);
                                    }
                                    catch (MatchException v48) {
                                        throw new RuntimeException(v48);
                                    }
                                    try {
                                        if (v47 == false) return;
                                        v49 = new Object[1];
                                        v49[0] = var12_7;
                                        this.M = this.L.b(v49);
                                        this.L = null;
                                        this.N = 0;
                                        v50 = this;
                                    }
                                    catch (MatchException v51) {
                                        throw new RuntimeException(v51);
                                    }
                                    v50.O = true;
                                    return;
                                }
                                try {
                                    try {
                                        if (!this.O) break block146;
                                    }
                                    catch (MatchException v52) {
                                        throw new RuntimeException(v52);
                                    }
                                }
                                catch (MatchException v53) {
                                    try {
                                        throw new RuntimeException(v53);
                                    }
                                    catch (MatchException v54) {
                                        try {
                                            throw new RuntimeException(v54);
                                        }
                                        catch (MatchException v55) {
                                            try {
                                                throw new RuntimeException(v55);
                                            }
                                            catch (MatchException v56) {
                                                try {
                                                    throw new RuntimeException(v56);
                                                }
                                                catch (MatchException v57) {
                                                    throw new RuntimeException(v57);
                                                }
                                            }
                                        }
                                    }
                                }
                                {
                                    if (this.M == null) break block146;
                                }
                                v58 = new Object[4];
                                v58[3] = var10_6;
                                v58[2] = (double)this.B.a(new Object[0]).floatValue();
                                v58[1] = 15;
                                v58[0] = this;
                                uZ.a(v58);
                                if (this.N < this.M.size()) return;
                                this.O = false;
                                this.M = null;
                                v59 = new Object[2];
                                v59[1] = var6_4;
                                v59[0] = false;
                                this.n(v59);
                                return;
                            }
                            v60 = new Object[4];
                            v60[3] = var25_14;
                            v60[2] = var36_21;
                            v60[1] = var35_19;
                            v60[0] = var34_18;
                            var37_23 = this.b(v60);
                            try {
                                try {
                                    if (var37_23 == null) break block147;
                                }
                                catch (MatchException v61) {
                                    throw new RuntimeException(v61);
                                }
                                this.L = new us_(var37_23, var18_10, this.J, (byte)var20_11);
                                break block148;
                            }
                            catch (MatchException v62) {
                                try {
                                    throw new RuntimeException(v62);
                                }
                                catch (MatchException v63) {
                                    throw new RuntimeException(v63);
                                }
                            }
                        }
                        v64 = new Object[2];
                        v64[1] = var23_13;
                        v64[0] = new un_(this.a(), "No holes found", dv_.WARNING, dR.Red);
                        uq_.a(v64);
                        v65 = new Object[2];
                        v65[1] = var6_4;
                        v65[0] = false;
                        this.n(v65);
                    }
                    try {
                        return;
                    }
                    catch (MatchException v66) {
                        try {
                            throw new RuntimeException(v66);
                        }
                        catch (MatchException v67) {
                            try {
                                throw new RuntimeException(v67);
                            }
                            catch (MatchException v68) {
                                try {
                                    throw new RuntimeException(v68);
                                }
                                catch (MatchException v69) {
                                    try {
                                        throw new RuntimeException(v69);
                                    }
                                    catch (MatchException v70) {
                                        try {
                                            throw new RuntimeException(v70);
                                        }
                                        catch (MatchException v71) {
                                            try {
                                                throw new RuntimeException(v71);
                                            }
                                            catch (MatchException v72) {
                                                throw new RuntimeException(v72);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // 1 sources

                    {
                        cfr_temp_0 = ng_.l.player.getY() - (double)var35_19 - 0.0;
                        if ((cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1)) != false) break block149;
                    }
                    v73 = new Object[4];
                    v73[3] = var36_21;
                    v73[2] = var8_5;
                    v73[1] = var35_19;
                    v73[0] = var34_18;
                    v74 = this.b(v73);
                    if (v74) {
                        v75 = this.H.a();
                        if (v75) {
                            v76 = new Object[2];
                            v76[1] = var6_4;
                            v76[0] = false;
                            nA.x.n(v76);
                        }
                        v77 = new Object[2];
                        v77[1] = var6_4;
                        v77[0] = false;
                        this.n(v77);
                        return;
                    }
                }
                var37_24 = false;
                var38_25 = var35_19;
                for (var39_26 = 0; var39_26 < this.D.a(new Object[0]); --var35_19, ++var39_26) {
                    try {
                        try {
                            v78 = var35_19;
                        }
                        catch (MatchException v79) {
                            throw new RuntimeException(v79);
                        }
                    }
                    catch (MatchException v80) {
                        try {
                            throw new RuntimeException(v80);
                        }
                        catch (MatchException v81) {
                            try {
                                throw new RuntimeException(v81);
                            }
                            catch (MatchException v82) {
                                throw new RuntimeException(v82);
                            }
                        }
                    }
                    {
                        if (v78 <= 0) break;
                        v83 = new Object[3];
                        v83[2] = var36_21;
                        v83[1] = var35_19;
                        v83[0] = var34_18;
                        v84 = this.d(v83);
                    }
                    if (!v84) break;
                    v85 = new Object[4];
                    v85[3] = var36_21;
                    v85[2] = var8_5;
                    v85[1] = var35_19;
                    v85[0] = var34_18;
                    try {
                        if (!this.b(v85)) continue;
                    }
                    catch (MatchException v86) {
                        throw new RuntimeException(v86);
                    }
                    var37_24 = true;
                    try {
                        break;
                    }
                    catch (MatchException v87) {
                        throw new RuntimeException(v87);
                    }
                }
                try {
                    try {
                        if (!var37_24) break block150;
                    }
                    catch (MatchException v88) {
                        throw new RuntimeException(v88);
                    }
                }
                catch (MatchException v89) {
                    try {
                        throw new RuntimeException(v89);
                    }
                    catch (MatchException v90) {
                        try {
                            throw new RuntimeException(v90);
                        }
                        catch (MatchException v91) {
                            throw new RuntimeException(v91);
                        }
                    }
                }
                {
                    v92 = this.H.a();
                    if (!v92) break block151;
                }
                v93 = new Object[2];
                v93[1] = var6_4;
                v93[0] = false;
                nA.x.n(v93);
            }
            var39_27 = Mth.clamp((double)var34_18 + 0.5 - ng_.l.player.getX(), -0.0525, 0.0525);
            var41_29 = Mth.clamp((double)var36_21 + 0.5 - ng_.l.player.getZ(), -0.0525, 0.0525);
            var1_1.f = true;
            var1_1.e = new Vec3(var39_27, var1_1.e.y, var41_29);
            ng_.l.player.setDeltaMovement(ng_.l.player.getDeltaMovement().subtract(0.0, this.G.a(new Object[0]), 0.0));
            return;
        }
        try {
            cfr_temp_1 = this.E.a(new Object[0]) - 0.0;
            v94 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
        }
        catch (MatchException v95) {
            throw new RuntimeException(v95);
        }
        if (v94 <= 0) return;
        v96 = new Object[4];
        v96[3] = var36_21;
        v96[2] = var38_25;
        v96[1] = var34_18;
        v96[0] = var21_12;
        var39_28 = this.a(v96);
        try {
            if (var39_28 == null) return;
        }
        catch (MatchException v97) {
            throw new RuntimeException(v97);
        }
        var40_30 = (double)var39_28.getX() + 0.5 - ng_.l.player.getX();
        var42_31 = (double)var39_28.getZ() + 0.5 - ng_.l.player.getZ();
        var44_32 = Math.sqrt(var40_30 * var40_30 + var42_31 * var42_31);
        try {
            v98 = var44_32;
            v99 = 0.0;
        }
        catch (MatchException v100) {
            try {
                throw new RuntimeException(v100);
            }
            catch (MatchException v101) {
                throw new RuntimeException(v101);
            }
        }
        {
            if (!(v98 > v99)) return;
        }
        var46_33 = Math.min(this.E.a(new Object[0]), var44_32);
        var48_34 = var1_1.e.x + var40_30 / var44_32 * var46_33;
        var50_35 = var1_1.e.z + var42_31 / var44_32 * var46_33;
        try {
            try {
                if (ng_.l.level.noCollision(ng_.l.player, ng_.l.player.getBoundingBox().move(var48_34, 0.0, var50_35)) == false) return;
            }
            catch (MatchException v102) {
                throw new RuntimeException(v102);
            }
            var1_1.f = true;
        }
        catch (MatchException v103) {
            throw new RuntimeException(v103);
        }
        var1_1.e = new Vec3(var48_34, var1_1.e.y, var50_35);
    }

    /*
     * Exception decompiling
     */
    private BlockPos a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Exception decompiling
     */
    private BlockPos b(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fV fV2) {
        block18: {
            boolean bl;
            boolean bl2;
            long l;
            long l10 = l = R ^ 0x697D3C6EA700L;
            long l11 = l10 ^ 0x63525D39FA94L;
            long l12 = l10 ^ 0x3331D0F23E04L;
            long l13 = l10 ^ 0x17D72C4AF9D5L;
            String string = ct_.b();
            try {
                bl2 = fV2.c instanceof ClientboundPlayerPositionPacket;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    try {
                        throw new RuntimeException(matchException2);
                    }
                    catch (MatchException matchException3) {
                        throw new RuntimeException(matchException3);
                    }
                }
            }
            {
                if (!bl2) break block18;
                bl = this.I.a();
            }
            if (bl) {
                block20: {
                    boolean bl3;
                    block19: {
                        try {
                            try {
                                if (this.M == null) break block19;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            this.M = null;
                            ng_ ng_2 = this;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        ng_2.O = false;
                    }
                    try {
                        bl3 = sH.a();
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException4) {
                            throw new RuntimeException(matchException4);
                        }
                    }
                    {
                        if (!bl3) break block20;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l12;
                    sH.d(objectArray);
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l11;
                objectArray[0] = false;
                this.n(objectArray);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l13;
                objectArray2[0] = new un_(this.a(), "HoleTP lagged back", dv_.WARNING, dR.Red);
                uq_.a(objectArray2);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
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
    private boolean c(Object[] objectArray) {
        boolean bl;
        int n = (Integer)objectArray[0];
        int n10 = (Integer)objectArray[1];
        long l = (Long)objectArray[2];
        int n11 = (Integer)objectArray[3];
        long l10 = l = R ^ l;
        long l11 = l10 ^ 0x2B7301115E59L;
        long l12 = l10 ^ 0x647E73999981L;
        this.K.set(n, n10, n11);
        BlockState blockState = ng_.l.level.getBlockState(this.K);
        switch (((cB)this.z.a()).ordinal()) {
            default: {
                throw new MatchException(null, null);
            }
            case 0: {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = blockState;
                objectArray2[0] = l11;
                bl = u9.f(objectArray2);
                return bl;
            }
            case 1: {
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = blockState;
                objectArray3[0] = l12;
                bl = u9.h(objectArray3);
                return bl;
            }
            case 2: 
        }
        bl = blockState.blocksMotion();
        return bl;
    }

    private boolean d(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n10 = (Integer)objectArray[1];
        int n11 = (Integer)objectArray[2];
        this.K.set(n, n10, n11);
        return ng_.l.level.getBlockState(this.K).isAir();
    }

    static {
        R = 6865410678718L;
        U = new HashMap(13);
        x = new ng_();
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

