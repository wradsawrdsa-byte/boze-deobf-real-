/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.platform.InputConstants;
import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.PrePlayerTickEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.b8;
import dev.boze.client.dN;
import dev.boze.client.gh_;
import dev.boze.client.jY;
import dev.boze.client.lg_;
import dev.boze.client.mixin.MinecraftClientAccessor;
import dev.boze.client.sH;
import dev.boze.client.tB;
import dev.boze.client.tO;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class mk_
extends Module {
    public static final mk_ x;
    public FloatOption y;
    public BooleanOption z;
    public BooleanOption A;
    public FloatOption B;
    public FloatOption C;
    public ModeOption D;
    private final BooleanOption E;
    private final BooleanOption F;
    private Timer G;
    public boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private static final long L;
    private static final Map O;

    public mk_() {
        long l = L ^ 0x7CA55813E15AL;
        long l10 = l ^ 0x4224F20E62F6L;
        super("AutoEat", "Automatically eats food when you're hungry", ModuleCategory.Misc, l10);
        this.y = new FloatOption("Delay", 5.0f, 0.0f, 10.0f, 1.0f, "Delay");
        this.z = new BooleanOption("PreferGaps", true, "Prefer golden apples");
        this.A = new BooleanOption("EatChorus", false, "Eat chorus");
        this.B = new FloatOption("Health", 15.0f, 0.0f, 19.0f, 1.0f, "Health");
        this.C = new FloatOption("Hunger", 19.0f, 0.0f, 19.0f, 1.0f, "Hunger");
        this.D = new ModeOption("Swap", dN.Normal, "Swap mode for eating");
        this.E = new BooleanOption("PauseBaritone", false, "Pause baritone while eating", sH::a);
        this.F = new BooleanOption("PauseModules", false, "Pause modules while eating\nApplies to modules with disabled MultiTask\n");
        this.G = new Timer();
        this.H = false;
        this.I = false;
        this.J = false;
        this.K = false;
        this.q = true;
    }

    public boolean a(Object[] objectArray) {
        return this.K;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        block16: {
            long l;
            block15: {
                block14: {
                    boolean bl;
                    long l10;
                    long l11 = l10 = L ^ 0x3DC7DDD643E0L;
                    long l12 = l11 ^ 0x7283267F926CL;
                    long l13 = l11 ^ 0x6EF869312ABEL;
                    l = l11 ^ 0x7ADE647C0106L;
                    String string = b8.b();
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l12;
                    this.a(objectArray);
                    String string2 = string;
                    try {
                        bl = this.J;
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
                        if (!bl) break block14;
                    }
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l13;
                    objectArray2[0] = this;
                    tB.i(objectArray2);
                    this.J = false;
                }
                this.H = false;
                try {
                    try {
                        if (!this.I) break block15;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    KeyMapping.set(mk_.l.options.keyUse.getDefaultKey(), InputConstants.isKeyDown(mk_.l.getWindow(), mk_.l.options.keyUse.getDefaultKey().getValue()));
                    this.I = false;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            try {
                if (!this.K) break block16;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (sH.a()) {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l;
                    objectArray[0] = "resume";
                    sH.a(objectArray);
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            this.K = false;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PrePlayerTickEvent var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object[] v10 = new Object[0];
        Object v100 = null;
        Object v101 = null;
        Object v102 = null;
        Object v103 = null;
        Object[] v104 = new Object[0];
        Object v105 = null;
        Object[] v11 = new Object[0];
        Object v12 = null;
        boolean v13 = false;
        Object v14 = null;
        Object[] v15 = new Object[0];
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object[] v19 = new Object[0];
        Object v2 = null;
        Object[] v20 = new Object[0];
        Object v21 = null;
        Object v22 = null;
        Object[] v23 = new Object[0];
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object[] v28 = new Object[0];
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object[] v32 = new Object[0];
        Object[] v33 = new Object[0];
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object[] v38 = new Object[0];
        Object v39 = null;
        Object[] v4 = new Object[0];
        Object[] v40 = new Object[0];
        Object[] v41 = new Object[0];
        Object[] v42 = new Object[0];
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        Object v48 = null;
        Object v49 = null;
        Object v5 = null;
        Object v50 = null;
        Object[] v51 = new Object[0];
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
        Object[] v79 = new Object[0];
        Object v8 = null;
        Object v80 = null;
        Object[] v81 = new Object[0];
        Object v82 = null;
        Object v83 = null;
        Object v84 = null;
        Object v85 = null;
        Object v86 = null;
        Object v87 = null;
        Object v88 = null;
        Object v89 = null;
        Object v9 = null;
        Object[] v90 = new Object[0];
        Object v91 = null;
        Object[] v92 = new Object[0];
        Object v93 = null;
        Object[] v94 = new Object[0];
        Object v95 = null;
        Object v96 = null;
        Object v97 = null;
        Object[] v98 = new Object[0];
        Object v99 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        long var20_11 = 0L;
        long var22_12 = 0L;
        long var24_13 = 0L;
        Object var26_14 = null;
        Object var27_15 = null;
        Object var28_16 = null;
        Object var29_17 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block163: {
            block162: {
                block159: {
                    block161: {
                        block160: {
                            block158: {
                                block157: {
                                    block156: {
                                        block155: {
                                            block154: {
                                                block153: {
                                                    v0 = var2_2 = mk_.L ^ 124735723018684L;
                                                    var4_3 = v0 ^ 99173729538317L;
                                                    var6_4 = v0 ^ 132426418829364L;
                                                    var8_5 = v0 ^ 90535608009348L;
                                                    var10_6 = v0 ^ 68404734052400L;
                                                    var12_7 = v0 ^ 122459046502636L;
                                                    var14_8 = v0 ^ 95725453012542L;
                                                    var16_9 = v0 ^ 41913838577164L;
                                                    var18_10 = v0 ^ 20652832500554L;
                                                    var20_11 = v0 ^ 43860865519033L;
                                                    var22_12 = v0 ^ 37718278107362L;
                                                    var24_13 = v0 ^ 59837314259802L;
                                                    var26_14 = b8.b();
                                                    try {
                                                        v1 = new Object[2];
                                                        v1[1] = (double)(this.y.a(new Object[0]).floatValue() * 100.0f);
                                                        v1[0] = var20_11;
                                                        if (!this.G.a(v1)) {
                                                            return;
                                                        }
                                                    }
                                                    catch (MatchException v2) {
                                                        throw new RuntimeException(v2);
                                                    }
                                                    try {
                                                        if (mk_.l.player.isCreative()) {
                                                            return;
                                                        }
                                                    }
                                                    catch (MatchException v3) {
                                                        throw new RuntimeException(v3);
                                                    }
                                                    v4 = new Object[1];
                                                    v4[0] = var6_4;
                                                    try {
                                                        try {
                                                            if (!this.c(v4)) { /* pseudo: GOTO lbl496 */ }
                                                        }
                                                        catch (MatchException v5) {
                                                            throw new RuntimeException(v5);
                                                        }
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
                                                                try {
                                                                    throw new RuntimeException(v8);
                                                                }
                                                                catch (MatchException v9) {
                                                                    throw new RuntimeException(v9);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    {
                                                        this.H = true;
                                                        v10 = new Object[2];
                                                        v10[1] = mk_.l.player.getMainHandItem();
                                                        v10[0] = var18_10;
                                                        if (tO.a(v10)) { /* pseudo: GOTO lbl_1000 */ }
                                                    }
                                                    v11 = new Object[2];
                                                    v11[1] = mk_.l.player.getOffhandItem();
                                                    v11[0] = var18_10;
                                                    v12 = tO.a(v11);
                                                    if (v12) lbl_1000:
                                                    // 2 sources

                                                    {
                                                        v13 = true;
                                                    } else {
                                                        v13 = false;
                                                    }
                                                    var27_15 = v13;
                                                    try {
                                                        if (!var27_15) {
                                                        }
                                                        // pseudo: GOTO lbl157
                                                    }
                                                    catch (MatchException v14) {
                                                        throw new RuntimeException(v14);
                                                    }
                                                    v15 = new Object[1];
                                                    v15[0] = var14_8;
                                                    var28_16 = this.a(v15);
                                                    try {
                                                        v16 = var28_16;
                                                    }
                                                    catch (MatchException v17) {
                                                        try {
                                                            throw new RuntimeException(v17);
                                                        }
                                                        catch (MatchException v18) {
                                                            throw new RuntimeException(v18);
                                                        }
                                                    }
                                                    {
                                                        if (v16 != -1) break block153;
                                                    }
                                                    this.H = false;
                                                    v19 = new Object[1];
                                                    v19[0] = var10_6;
                                                    this.a(v19);
                                                    return;
                                                }
                                                try {
                                                    v20 = new Object[5];
                                                    v20[4] = var28_16;
                                                    v20[3] = var16_9;
                                                    v20[2] = (dN)this.D.a();
                                                    v20[1] = 105;
                                                    v20[0] = this;
                                                    v21 = tB.f(v20);
                                                }
                                                catch (MatchException v22) {
                                                    throw new RuntimeException(v22);
                                                }
                                                try {
                                                    if (!v21) {
                                                        this.H = false;
                                                        v23 = new Object[1];
                                                        v23[0] = var10_6;
                                                        this.a(v23);
                                                        return;
                                                    }
                                                }
                                                catch (MatchException v24) {
                                                    throw new RuntimeException(v24);
                                                }
                                                try {
                                                    this.J = true;
                                                    break block154;
lbl157:
                                                    // 1 sources

                                                    v25 = this.J;
                                                }
                                                catch (MatchException v26) {
                                                    throw new RuntimeException(v26);
                                                }
                                                try {
                                                    if (!v25) break block154;
                                                }
                                                catch (MatchException v27) {
                                                    throw new RuntimeException(v27);
                                                }
                                                v28 = new Object[1];
                                                v28[0] = var14_8;
                                                var28_16 = this.a(v28);
                                                try {
                                                    v29 = var28_16;
                                                }
                                                catch (MatchException v30) {
                                                    try {
                                                        throw new RuntimeException(v30);
                                                    }
                                                    catch (MatchException v31) {
                                                        throw new RuntimeException(v31);
                                                    }
                                                }
                                                {
                                                    if (v29 == -1) break block154;
                                                }
                                                v32 = new Object[5];
                                                v32[4] = var28_16;
                                                v32[3] = var16_9;
                                                v32[2] = (dN)this.D.a();
                                                v32[1] = 105;
                                                v32[0] = this;
                                                tB.f(v32);
                                            }
                                            v33 = new Object[2];
                                            v33[1] = mk_.l.player.getOffhandItem();
                                            v33[0] = var18_10;
                                            var29_17 = tO.a(v33);
                                            try {
                                                v34 = this.J;
                                            }
                                            catch (MatchException v35) {
                                                try {
                                                    throw new RuntimeException(v35);
                                                }
                                                catch (MatchException v36) {
                                                    try {
                                                        throw new RuntimeException(v36);
                                                    }
                                                    catch (MatchException v37) {
                                                        throw new RuntimeException(v37);
                                                    }
                                                }
                                            }
                                            {
                                                if (!v34) { /* pseudo: GOTO lbl241 */ }
                                                v38 = new Object[1];
                                                v38[0] = var8_5;
                                                v39 = this.d(v38);
                                            }
                                            if (!v39) { /* pseudo: GOTO lbl241 */ }
                                            v40 = new Object[1];
                                            v40[0] = var4_3;
                                            v41 = new Object[2];
                                            v41[1] = tB.c(v40);
                                            v41[0] = var18_10;
                                            var28_16 = (int)tO.a(v41);
                                            try {
                                                break block155;
lbl241:
                                                // 2 sources

                                                v42 = new Object[2];
                                                v42[1] = mk_.l.player.getMainHandItem();
                                                v42[0] = var18_10;
                                                v43 = tO.a(v42);
                                            }
                                            catch (MatchException v44) {
                                                throw new RuntimeException(v44);
                                            }
                                            var28_16 = (int)v43;
                                        }
                                        try {
                                            v45 = var28_16;
                                        }
                                        catch (MatchException v46) {
                                            try {
                                                throw new RuntimeException(v46);
                                            }
                                            catch (MatchException v47) {
                                                try {
                                                    throw new RuntimeException(v47);
                                                }
                                                catch (MatchException v48) {
                                                    try {
                                                        throw new RuntimeException(v48);
                                                    }
                                                    catch (MatchException v49) {
                                                        throw new RuntimeException(v49);
                                                    }
                                                }
                                            }
                                        }
                                        {
                                            if (v45 == 0) { /* pseudo: GOTO lbl345 */ }
                                            v50 = this.J;
                                        }
                                        if (v50) {
                                            v51 = new Object[1];
                                            v51[0] = var8_5;
                                            v52 = this.d(v51);
                                            try {
                                                if (!v52) break block156;
                                            }
                                            catch (MatchException v53) {
                                                throw new RuntimeException(v53);
                                            }
                                            jY.m = true;
                                        }
                                    }
                                    try {
                                        v54 = mk_.l;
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
                                                try {
                                                    throw new RuntimeException(v57);
                                                }
                                                catch (MatchException v58) {
                                                    throw new RuntimeException(v58);
                                                }
                                            }
                                        }
                                    }
                                    {
                                        if (v54.gui.screen() == null) break block157;
                                        v59 = mk_.l;
                                    }
                                    if (!(v59.gui.screen() instanceof InventoryScreen)) break block158;
                                }
                                v60 = mk_.l;
                                try {
                                    try {
                                        if (!v60.isWindowActive()) break block158;
                                    }
                                    catch (MatchException v61) {
                                        throw new RuntimeException(v61);
                                    }
                                    ((MinecraftClientAccessor)mk_.l).callPick(1.0f);
                                    KeyMapping.set(mk_.l.options.keyUse.getDefaultKey(), true);
                                    break block159;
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
                            try {
                                mk_.l.gameMode.useItem(mk_.l.player, InteractionHand.MAIN_HAND);
                                break block159;
lbl345:
                                // 1 sources

                                v64 = var29_17;
                            }
                            catch (MatchException v65) {
                                throw new RuntimeException(v65);
                            }
                            try {
                                try {
                                    if (!v64) { /* pseudo: GOTO lbl_1000 */ }
                                }
                                catch (MatchException v66) {
                                    throw new RuntimeException(v66);
                                }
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
                                                throw new RuntimeException(v71);
                                            }
                                        }
                                    }
                                }
                            }
                            {
                                if (mk_.l.gui.screen() == null) break block160;
                            }
                            v72 = mk_.l;
                            if (!(v72.gui.screen() instanceof InventoryScreen)) break block161;
                        }
                        v73 = mk_.l;
                        try {
                            try {
                                if (!v73.isWindowActive()) break block161;
                            }
                            catch (MatchException v74) {
                                throw new RuntimeException(v74);
                            }
                            ((MinecraftClientAccessor)mk_.l).callPick(1.0f);
                            KeyMapping.set(mk_.l.options.keyUse.getDefaultKey(), true);
                            break block159;
                        }
                        catch (MatchException v75) {
                            try {
                                throw new RuntimeException(v75);
                            }
                            catch (MatchException v76) {
                                throw new RuntimeException(v76);
                            }
                        }
                    }
                    try {
                        mk_.l.gameMode.useItem(mk_.l.player, InteractionHand.OFF_HAND);
                    }
                    catch (MatchException v77) {
                        try {
                            throw new RuntimeException(v77);
                        }
                        catch (MatchException v78) {
                            throw new RuntimeException(v78);
                        }
                    }
lbl_1000:
                    // 1 sources

                    {
                        this.H = false;
                        v79 = new Object[1];
                        v79[0] = var10_6;
                        this.a(v79);
                        v80 = this.J;
                    }
                    try {
                        if (v80 == false) return;
                        v81 = new Object[2];
                        v81[1] = var22_12;
                        v81[0] = this;
                        tB.i(v81);
                        v82 = this;
                    }
                    catch (MatchException v83) {
                        throw new RuntimeException(v83);
                    }
                    v82.J = false;
                    return;
                }
                try {
                    v84 = this;
                }
                catch (MatchException v85) {
                    try {
                        throw new RuntimeException(v85);
                    }
                    catch (MatchException v86) {
                        try {
                            throw new RuntimeException(v86);
                        }
                        catch (MatchException v87) {
                            try {
                                throw new RuntimeException(v87);
                            }
                            catch (MatchException v88) {
                                try {
                                    throw new RuntimeException(v88);
                                }
                                catch (MatchException v89) {
                                    throw new RuntimeException(v89);
                                }
                            }
                        }
                    }
                }
                {
                    if (!v84.E.a().booleanValue()) break block162;
                    v90 = new Object[1];
                    v90[0] = var12_7;
                    v91 = sH.b(v90);
                }
                if (v91) {
                    try {
                        if (!this.K) {
                            v92 = new Object[2];
                            v92[1] = var24_13;
                            v92[0] = "pause";
                            sH.a(v92);
                            this.K = true;
                        }
                    }
                    catch (MatchException v93) {
                        throw new RuntimeException(v93);
                    }
                }
            }
            try {
                this.I = true;
                return;
lbl496:
                // 1 sources

                this.H = false;
                v94 = new Object[1];
                v94[0] = var10_6;
                this.a(v94);
                v95 = this.J;
            }
            catch (MatchException v96) {
                throw new RuntimeException(v96);
            }
            try {
                try {
                    if (!v95) break block163;
                }
                catch (MatchException v97) {
                    throw new RuntimeException(v97);
                }
                v98 = new Object[2];
                v98[1] = var22_12;
                v98[0] = this;
                tB.i(v98);
                this.J = false;
            }
            catch (MatchException v99) {
                throw new RuntimeException(v99);
            }
        }
        try {
            try {
                if (this.I == false) return;
            }
            catch (MatchException v100) {
                throw new RuntimeException(v100);
            }
            this.G.a(new Object[0]);
            KeyMapping.set(mk_.l.options.keyUse.getDefaultKey(), InputConstants.isKeyDown(mk_.l.getWindow(), mk_.l.options.keyUse.getDefaultKey().getValue()));
            this.I = false;
            v101 = this.K;
        }
        catch (MatchException v102) {
            throw new RuntimeException(v102);
        }
        try {
            if (v101 == false) return;
        }
        catch (MatchException v103) {
            throw new RuntimeException(v103);
        }
        try {
            if (sH.a() == false) return;
            v104 = new Object[2];
            v104[1] = var24_13;
            v104[0] = "resume";
            sH.a(v104);
            this.K = false;
            return;
        }
        catch (MatchException v105) {
            throw new RuntimeException(v105);
        }
    }

    @EventHandler
    public void a(gh_ gh_2) {
        block4: {
            long l = L ^ 0x20D602CA08C4L;
            String string = b8.b();
            try {
                try {
                    if (this.H) break block4;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        gh_2.a(new Object[0]);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        Object object;
        block25: {
            long l = (Long)objectArray[0];
            long l10 = l = L ^ l;
            long l11 = l10 ^ 0x67D3DA515F28L;
            long l12 = l10 ^ 0x48ACE6690922L;
            CallSite callSite = StringDecryptor.a("r", (long)4319474378796726750L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)4206294650191483842L, (long)l);
            if (callSite != null) {
                try {
                    if (object == false) break block25;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = mk_.x.F.a();
            }
            CallSite callSite2 = callSite;
            if (l >= 0L) {
                if (callSite2 != null) {
                    try {
                        if (object == false) break block25;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l11;
                    object = StringDecryptor.a("\u00fd", (Object)x, (Object)objectArray2, (long)4211530410692480245L, (long)l);
                }
                callSite2 = callSite;
            }
            if (l >= 0L) {
                if (callSite2 != null) {
                    try {
                        if (object == false) break block25;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l12;
                    object = StringDecryptor.a("\u00fd", (Object)x, (Object)objectArray3, (long)4112756167264338514L, (long)l);
                }
                callSite2 = callSite;
            }
            if (callSite2 == null) return (boolean)object;
            try {
                if (object == -1) break block25;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean c(Object[] objectArray) {
        float f;
        block9: {
            long l = (Long)objectArray[0];
            l = L ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)2790531490174428310L, (long)l);
            float f5 = mk_.l.player.getHealth() + mk_.l.player.getAbsorptionAmount() - this.B.a(new Object[0]).floatValue();
            f = f5 == 0.0f ? 0 : (f5 < 0.0f ? -1 : 1);
            if (callSite == null) return (boolean)f;
            try {
                if (f <= 0) break block9;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            float f10 = (float)mk_.l.player.getFoodData().getFoodLevel() - this.C.a(new Object[0]).floatValue();
            float f11 = f10 == 0.0f ? 0 : (f10 < 0.0f ? -1 : 1);
            if (f11 > 0) {
                f = 0.0f;
                return (boolean)f;
            }
        }
        f = 1.0f;
        return (boolean)f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = L ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)6632077930816413222L, (long)l);
        Enum enum_ = this.D.a();
        dN dN2 = dN.Silent;
        if (callSite != null) {
            try {
                if (enum_ == dN2) {
                    return true;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            enum_ = this.D.a();
            dN2 = dN.Alt;
        }
        if (enum_ != dN2) return false;
        try {
            bl = lg_.x.O.a();
            if (callSite == null) return bl;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!bl) return false;
        return true;
    }

    /*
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
    // removed duplicate method

    static {
        L = 80569168183904L;
        O = new HashMap(13);
        x = new mk_();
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

