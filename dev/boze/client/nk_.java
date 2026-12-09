/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.a__;
import dev.boze.client.cF;
import dev.boze.client.ct_;
import dev.boze.client.f4;
import dev.boze.client.fV;
import dev.boze.client.fX;
import dev.boze.client.gE;
import dev.boze.client.gH;
import dev.boze.client.gf_;
import dev.boze.client.hc_;
import dev.boze.client.kd_;
import dev.boze.client.lc_;
import dev.boze.client.mb_;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.p9;
import dev.boze.client.r1;
import dev.boze.client.rv_;
import dev.boze.client.tr_;
import dev.boze.client.ty_;
import dev.boze.client.u8;
import dev.boze.client.uy_;
import dev.boze.client.wj;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlockContainer;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class nk_
extends Module {
    public static final nk_ x;
    private ModeOption y;
    private final rv_ z;
    public final rv_ A;
    public final rv_ B;
    private final BooleanOption C;
    public final rv_ D;
    private final BooleanOption E;
    private DoubleOption F;
    private BooleanOption G;
    private DoubleOption H;
    private double I;
    private final Timer J;
    private boolean K;
    private boolean L;
    private final Timer M;
    private final Timer N;
    private final Timer O;
    private boolean P;
    private boolean Q;
    private wj R;
    private static final long S;
    private static final Map V;

    private cF a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = S ^ l) ^ 0x6176A30CCEC0L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        if (StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)objectArray2, (long)3379429661507533799L, (long)l) != false) {
            return cF.Ghost;
        }
        return (cF)this.y.a();
    }

    private boolean a() {
        boolean bl;
        long l = S ^ 0x126E4A6B85F7L;
        long l10 = l ^ 0x29C8F60AAD36L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            bl = this.a(objectArray) == cF.Ghost;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    public nk_() {
        long l;
        long l10 = l = S ^ 0x4CF987F1A617L;
        long l11 = l10 ^ 0x72155B8A4B57L;
        long l12 = l10 ^ 0x25ABFBD363D7L;
        long l13 = l10 ^ 0x67648D0A4C78L;
        super("NoFall", "Prevent falling or fall damage\nGhost mode requires Water Bucket\n", ModuleCategory.Movement, l13);
        this.y = new ModeOption("Mode", cF.Grim, "Mode for no fall", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = S ^ 0x49FCACEB3E1FL;
                    long l10 = l ^ 0x4F76EBC6F3BDL;
                    String string = ct_.b();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l10;
                        if (lc_.x.b(objectArray)) break block2;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block3;
                }
                bl = false;
            }
            return bl;
        });
        this.z = new rv_("AimSpeed", new double[]{2.0, 4.0}, 0.1, 5.0, 0.1, "Aim speed", this::a);
        this.A = new rv_("SwapDelay", new double[]{1.5, 3.0}, 0.0, 10.0, 0.1, "Delay to swap in ticks", this::a);
        this.B = new rv_("PlaceDelay", new double[]{1.5, 3.0}, 0.0, 10.0, 0.1, "Delay to place in ticks", this::a);
        this.C = new BooleanOption("PickUp", false, "Pick up bucket after placing water", this::a);
        this.D = new rv_("Delay", new double[]{2.0, 4.0}, 0.0, l11, 10.0, 0.1, "Delay to pick up in ticks", this.C);
        this.E = new BooleanOption("MultiTask", false, "Place blocks while already using items", this::a);
        this.F = new DoubleOption("Distance", 3.0, 0.1, 20.0, 0.1, "Minimum fall distance to activate no fall");
        this.G = new BooleanOption("Proximity", false, "Only activate no fall when close to ground", () -> {
            boolean bl;
            long l = S ^ 0x6A0830906B43L;
            long l10 = l ^ 0x51AE8CF14382L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) != cF.Grim;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.H = new DoubleOption("Height", 4.0, 0.1, 10.0, 0.1, "Height above ground to activate no fall", l12, this.G);
        this.I = 0.0;
        this.J = new Timer();
        this.K = false;
        this.L = false;
        this.M = new Timer();
        this.N = new Timer();
        this.O = new Timer();
        this.P = false;
        this.Q = false;
        this.R = null;
        this.p = true;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.K = false;
        this.L = false;
        this.I = 0.0;
        this.P = false;
        this.Q = false;
        this.R = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=300)
    public void a(f4 var1_1) {
        long v0 = 0L;
        long v1 = 0L;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object[] v14 = new Object[0];
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        long v2 = 0L;
        Object[] v20 = new Object[0];
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object[] v24 = new Object[0];
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object[] v3 = new Object[0];
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object[] v34 = new Object[0];
        Object[] v35 = new Object[0];
        Object v36 = null;
        Object v37 = null;
        Object[] v38 = new Object[0];
        Object v39 = null;
        Object v4 = null;
        Object[] v40 = new Object[0];
        Object[] v41 = new Object[0];
        Object v42 = null;
        Object[] v43 = new Object[0];
        Object[] v44 = new Object[0];
        Object[] v45 = new Object[0];
        Object v46 = null;
        Object v47 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var11_8 = 0L;
        long var13_9 = 0L;
        long var15_10 = 0L;
        long var17_11 = 0L;
        Object var19_12 = null;
        Object var20_13 = null;
        Object var21_14 = null;
        long var22_15 = 0L;
        long var24_16 = 0L;
        long var26_17 = 0L;
        Object var28_18 = null;
        Object var29_19 = null;
        long var2_2 = 0L;
        Object var30_20 = null;
        Object var31_21 = null;
        Object var31_22 = null;
        Object var32_23 = null;
        Object var33_24 = null;
        Object var34_25 = null;
        Object var36_26 = null;
        Object var37_27 = null;
        Object var38_28 = null;
        Object var39_29 = null;
        Object var40_30 = null;
        Object var44_34 = null;
        Object var45_35 = null;
        Object var4_3 = null;
        Object var5_4 = null;
        Object var6_5 = null;
        long var7_6 = 0L;
        long var9_7 = 0L;
        block69: {
            block68: {
                block67: {
                    block66: {
                        block65: {
                            block64: {
                                block63: {
                                    block62: {
                                        block61: {
                                            v0 = var2_2 = nk_.S ^ 46608002610197L;
                                            v1 = v0 ^ 79476344273669L;
                                            var4_3 = (int)(v1 >>> 32);
                                            var5_4 = (int)(v1 << 32 >>> 48);
                                            var6_5 = (int)(v1 << 48 >>> 48);
                                            var7_6 = v0 ^ 46680351085486L;
                                            var9_7 = v0 ^ 8518883147341L;
                                            var11_8 = v0 ^ 111551624023832L;
                                            var13_9 = v0 ^ 96678104787181L;
                                            var15_10 = v0 ^ 49594275610950L;
                                            var17_11 = v0 ^ 43413629131377L;
                                            v2 = v0 ^ 71638264377442L;
                                            var19_12 = (int)(v2 >>> 32);
                                            var20_13 = (int)(v2 << 32 >>> 48);
                                            var21_14 = (int)(v2 << 48 >>> 48);
                                            var22_15 = v0 ^ 88428060497215L;
                                            var24_16 = v0 ^ 34117494950986L;
                                            var26_17 = v0 ^ 25411850536997L;
                                            var28_18 = ct_.b();
                                            try {
                                                v3 = new Object[1];
                                                v3[0] = var7_6;
                                                v4 = r1.a(v3);
                                            }
                                            catch (MatchException v5) {
                                                try {
                                                    throw new RuntimeException(v5);
                                                }
                                                catch (MatchException v6) {
                                                    throw new RuntimeException(v6);
                                                }
                                            }
                                            {
                                                if (v4 == false) return;
                                            }
                                            try {
                                                try {
                                                    if (this.a() == false) return;
                                                }
                                                catch (MatchException v7) {
                                                    throw new RuntimeException(v7);
                                                }
                                                v8 = var1_1.a(new Object[0]);
                                            }
                                            catch (MatchException v9) {
                                                throw new RuntimeException(v9);
                                            }
                                            if (v8) {
                                                return;
                                            }
                                            try {
                                                v10 = nk_.l.gui.screen();
                                            }
                                            catch (MatchException v11) {
                                                try {
                                                    throw new RuntimeException(v11);
                                                }
                                                catch (MatchException v12) {
                                                    throw new RuntimeException(v12);
                                                }
                                            }
                                            {
                                                if (v10 == null) break block61;
                                            }
                                            try {
                                                if (!(nk_.l.gui.screen() instanceof wo)) {
                                                    return;
                                                }
                                            }
                                            catch (MatchException v13) {
                                                throw new RuntimeException(v13);
                                            }
                                        }
                                        v14 = new Object[1];
                                        v14[0] = var15_10;
                                        var29_19 = this.b(v14);
                                        var30_20 = this.Q;
                                        try {
                                            v15 = var29_19;
                                        }
                                        catch (MatchException v16) {
                                            try {
                                                throw new RuntimeException(v16);
                                            }
                                            catch (MatchException v17) {
                                                try {
                                                    throw new RuntimeException(v17);
                                                }
                                                catch (MatchException v18) {
                                                    throw new RuntimeException(v18);
                                                }
                                            }
                                        }
                                        {
                                            if (v15 || var30_20) break block62;
                                        }
                                        return;
                                    }
                                    try {
                                        if (var29_19) {
                                        }
                                        // pseudo: GOTO lbl145
                                    }
                                    catch (MatchException v19) {
                                        throw new RuntimeException(v19);
                                    }
                                    v20 = new Object[2];
                                    v20[1] = var11_8;
                                    v20[0] = uy_.a;
                                    var31_21 = tr_.i(v20);
                                    try {
                                        try {
                                            if (var31_21 == -1) break block63;
                                        }
                                        catch (MatchException v21) {
                                            throw new RuntimeException(v21);
                                        }
                                    }
                                    catch (MatchException v22) {
                                        try {
                                            throw new RuntimeException(v22);
                                        }
                                        catch (MatchException v23) {
                                            throw new RuntimeException(v23);
                                        }
                                    }
                                    {
                                        if (nk_.l.player.getInventory().getSelectedSlot() == var31_21) break block64;
                                    }
                                }
                                this.N.a(new Object[0]);
                                return;
                            }
                            try {
                                break block65;
lbl145:
                                // 1 sources

                                v24 = new Object[4];
                                v24[3] = (int)((char)var6_5);
                                v24[2] = var5_4;
                                v24[1] = var4_3;
                                // pseudo: v24[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onUpdateMouse$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
                                v25 = tr_.c(v24);
                            }
                            catch (MatchException v26) {
                                throw new RuntimeException(v26);
                            }
                            var31_21 = v25;
                            try {
                                v27 = var31_21;
                                v28 = -1;
                            }
                            catch (MatchException v29) {
                                try {
                                    throw new RuntimeException(v29);
                                }
                                catch (MatchException v30) {
                                    throw new RuntimeException(v30);
                                }
                            }
                            {
                                if (v27 == v28) return;
                            }
                            if (nk_.l.player.getInventory().getSelectedSlot() != var31_21) {
                                return;
                            }
                        }
                        try {
                            v31 = kd_.x;
                        }
                        catch (MatchException v32) {
                            try {
                                throw new RuntimeException(v32);
                            }
                            catch (MatchException v33) {
                                throw new RuntimeException(v33);
                            }
                        }
                        {
                            var31_22 = v31.O == null ? new hc_(nk_.l.player) : kd_.x.O;
                        }
                        var32_23 = new hc_(var31_22.a(new Object[0]), 90.0f);
                        v34 = new Object[3];
                        v34[2] = this.z.a();
                        v34[1] = var9_7;
                        v34[0] = var32_23;
                        var33_24 = var31_22.e(v34);
                        try {
                            if (!var29_19) break block66;
                            v35 = new Object[3];
                            v35[2] = var21_14;
                            v35[1] = (int)((char)var20_13);
                            v35[0] = var19_12;
                            v36 = this.a(v35);
                            break block67;
                        }
                        catch (MatchException v37) {
                            throw new RuntimeException(v37);
                        }
                    }
                    v36 = var34_25 = 0.0;
                }
                if (var34_25 > 0.0) {
                    v38 = new Object[2];
                    v38[1] = var34_25;
                    v38[0] = var32_23;
                    var36_26 = var31_22.f(v38);
                    try {
                        if (!(Math.abs(90.0f - var36_26.b(new Object[0])) < Math.abs(90.0f - var33_24.b(new Object[0])))) break block68;
                    }
                    catch (MatchException v39) {
                        throw new RuntimeException(v39);
                    }
                    var33_24 = var36_26;
                }
            }
            var36_26 = new hc_(nk_.l.player);
            v40 = new Object[1];
            v40[0] = var13_9;
            var37_27 = var33_24.b(v40);
            var38_28 = var37_27.h(new Object[]{var36_26});
            v41 = new Object[2];
            v41[1] = var38_28;
            v41[0] = var17_11;
            var39_29 = hc_.a(v41);
            var40_30 = var39_29[0];
            try {
                if (!var29_19) break block69;
            }
            catch (MatchException v42) {
                throw new RuntimeException(v42);
            }
            for (Pair var44_34 : var39_29) {
                v43 = new Object[3];
                v43[2] = var44_34;
                v43[1] = var36_26;
                v43[0] = var26_17;
                var45_35 = hc_.l(v43);
                try {
                    v44 = new Object[2];
                    v44[1] = var22_15;
                    v44[0] = var45_35.a(new Object[0]);
                    v45 = new Object[2];
                    v45[1] = this.a(v44);
                    v45[0] = var24_16;
                    if (!this.d(v45)) continue;
                }
                catch (MatchException v46) {
                    throw new RuntimeException(v46);
                }
                var40_30 = var44_34;
                try {
                    break;
                }
                catch (MatchException v47) {
                    throw new RuntimeException(v47);
                }
            }
        }
        var1_1.e += ((Double)var40_30.getSecond()).doubleValue();
        var1_1.b(new Object[]{true});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gE var1_1) {
        long v0 = 0L;
        long v1 = 0L;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object[] v14 = new Object[0];
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object[] v22 = new Object[0];
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object[] v28 = new Object[0];
        Object v29 = null;
        Object[] v3 = new Object[0];
        Object[] v30 = new Object[0];
        Object v31 = null;
        Object v32 = null;
        Object[] v33 = new Object[0];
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
        Object[] v44 = new Object[0];
        Object v45 = null;
        Object[] v46 = new Object[0];
        Object v47 = null;
        Object v48 = null;
        Object v49 = null;
        Object v5 = null;
        Object[] v50 = new Object[0];
        Object v51 = null;
        Object v52 = null;
        Object v53 = null;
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
        Object[] v65 = new Object[0];
        Object v66 = null;
        Object v67 = null;
        Object v68 = null;
        Object[] v69 = new Object[0];
        Object v7 = null;
        Object v70 = null;
        Object[] v71 = new Object[0];
        Object v72 = null;
        Object[] v73 = new Object[0];
        Object v74 = null;
        Object v75 = null;
        Object v8 = null;
        Object v9 = null;
        long var11_8 = 0L;
        long var13_9 = 0L;
        long var15_10 = 0L;
        long var17_11 = 0L;
        long var19_12 = 0L;
        Object var21_13 = null;
        Object var22_14 = null;
        Object var23_15 = null;
        Object var23_16 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        Object var5_4 = null;
        Object var6_5 = null;
        long var7_6 = 0L;
        long var9_7 = 0L;
        block121: {
            block120: {
                block119: {
                    block118: {
                        block117: {
                            v0 = var2_2 = nk_.S ^ 57207150225350L;
                            v1 = v0 ^ 94750500382934L;
                            var4_3 = (int)(v1 >>> 32);
                            var5_4 = (int)(v1 << 32 >>> 48);
                            var6_5 = (int)(v1 << 48 >>> 48);
                            var7_6 = v0 ^ 135312747715787L;
                            var9_7 = v0 ^ 56621753438869L;
                            var11_8 = v0 ^ 97863399273432L;
                            var13_9 = v0 ^ 133072835118934L;
                            var15_10 = v0 ^ 131448950577664L;
                            var17_11 = v0 ^ 140609478896607L;
                            var19_12 = v0 ^ 58262289536492L;
                            var21_13 = ct_.b();
                            try {
                                if (!this.a()) {
                                    return;
                                }
                            }
                            catch (MatchException v2) {
                                throw new RuntimeException(v2);
                            }
                            v3 = new Object[1];
                            v3[0] = var9_7;
                            var22_14 = this.b(v3);
                            try {
                                v4 = this.P;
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
                                            try {
                                                throw new RuntimeException(v8);
                                            }
                                            catch (MatchException v9) {
                                                try {
                                                    throw new RuntimeException(v9);
                                                }
                                                catch (MatchException v10) {
                                                    try {
                                                        throw new RuntimeException(v10);
                                                    }
                                                    catch (MatchException v11) {
                                                        try {
                                                            throw new RuntimeException(v11);
                                                        }
                                                        catch (MatchException v12) {
                                                            throw new RuntimeException(v12);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            {
                                if (!v4) break block117;
                                // pseudo: if (var22_14) goto lbl90
                            }
                            // 1 sources

                            {
                                v13 = this.C.a();
                                if (v13) {
                                    v14 = new Object[1];
                                    v14[0] = var11_8;
                                    v15 = this.e(v14);
                                    if (v15) {
                                        this.Q = true;
                                        this.O.a(new Object[0]);
                                        this.M.a(new Object[0]);
                                    }
                                }
                            }
                        }
                        this.P = var22_14;
                        try {
                            try {
                                if (!this.Q) break block118;
                            }
                            catch (MatchException v16) {
                                throw new RuntimeException(v16);
                            }
                        }
                        catch (MatchException v17) {
                            try {
                                throw new RuntimeException(v17);
                            }
                            catch (MatchException v18) {
                                try {
                                    throw new RuntimeException(v18);
                                }
                                catch (MatchException v19) {
                                    try {
                                        throw new RuntimeException(v19);
                                    }
                                    catch (MatchException v20) {
                                        try {
                                            throw new RuntimeException(v20);
                                        }
                                        catch (MatchException v21) {
                                            throw new RuntimeException(v21);
                                        }
                                    }
                                }
                            }
                        }
                        {
                            if (var22_14) break block118;
                        }
                        v22 = new Object[1];
                        v22[0] = var11_8;
                        if (!this.e(v22)) {
                            this.Q = false;
                        }
                    }
                    try {
                        try {
                            if (!var22_14) break block119;
                        }
                        catch (MatchException v23) {
                            throw new RuntimeException(v23);
                        }
                    }
                    catch (MatchException v24) {
                        try {
                            throw new RuntimeException(v24);
                        }
                        catch (MatchException v25) {
                            try {
                                throw new RuntimeException(v25);
                            }
                            catch (MatchException v26) {
                                try {
                                    throw new RuntimeException(v26);
                                }
                                catch (MatchException v27) {
                                    throw new RuntimeException(v27);
                                }
                            }
                        }
                    }
                    {
                        v28 = new Object[1];
                        v28[0] = var19_12;
                        v29 = this.c(v28);
                        if (!v29) break block119;
                    }
                    v30 = new Object[2];
                    v30[1] = var13_9;
                    v30[0] = this;
                    ty_.a(v30);
                    this.M.a(new Object[0]);
                    return;
                }
                v31 = var22_14;
                try {
                    if (v31) {
                    }
                    // pseudo: GOTO lbl_1000
                }
                catch (MatchException v32) {
                    throw new RuntimeException(v32);
                }
                v33 = new Object[2];
                v33[1] = var7_6;
                v33[0] = uy_.a;
                var23_15 = tr_.i(v33);
                try {
                    v34 = var23_15;
                    v35 = -1;
                }
                catch (MatchException v36) {
                    try {
                        throw new RuntimeException(v36);
                    }
                    catch (MatchException v37) {
                        try {
                            throw new RuntimeException(v37);
                        }
                        catch (MatchException v38) {
                            throw new RuntimeException(v38);
                        }
                    }
                }
                {
                    if (v34 == v35) break block120;
                    v39 = nk_.l.player.getInventory().getSelectedSlot();
                }
                try {
                    if (v39 != var23_15) {
                    }
                    // pseudo: GOTO lbl259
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
                            try {
                                throw new RuntimeException(v42);
                            }
                            catch (MatchException v43) {
                                throw new RuntimeException(v43);
                            }
                        }
                    }
                }
                {
                    v44 = new Object[2];
                    v44[1] = this.A.d(new Object[0]) * 50.0;
                    v44[0] = var15_10;
                    v45 = this.M.a(v44);
                    if (!v45) break block120;
                }
                v46 = new Object[4];
                v46[3] = var23_15;
                v46[2] = var17_11;
                v46[1] = 300;
                v46[0] = this;
                v47 = ty_.a(v46);
                try {
                    if (!v47) break block120;
                    this.M.a(new Object[0]);
                    v48 = this;
                }
                catch (MatchException v49) {
                    throw new RuntimeException(v49);
                }
                try {
                    v48.A.e(new Object[0]);
                    break block120;
lbl259:
                    // 1 sources

                    v50 = new Object[4];
                    v50[3] = var23_15;
                    v50[2] = var17_11;
                    v50[1] = 300;
                    v50[0] = this;
                    ty_.a(v50);
                }
                catch (MatchException v51) {
                    throw new RuntimeException(v51);
                }
            }
            try {
                return;
            }
            catch (MatchException v52) {
                try {
                    throw new RuntimeException(v52);
                }
                catch (MatchException v53) {
                    throw new RuntimeException(v53);
                }
            }
            // 1 sources

            {
                v54 = this.Q;
            }
            if (!v54) { /* pseudo: GOTO lbl387 */ }
            v55 = new Object[4];
            v55[3] = (int)((char)var6_5);
            v55[2] = var5_4;
            v55[1] = var4_3;
            // pseudo: v55[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$handleHotbar$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
            var23_16 = tr_.c(v55);
            try {
                try {
                    if (var23_16 == -1) { /* pseudo: GOTO lbl372 */ }
                }
                catch (MatchException v56) {
                    throw new RuntimeException(v56);
                }
            }
            catch (MatchException v57) {
                try {
                    throw new RuntimeException(v57);
                }
                catch (MatchException v58) {
                    try {
                        throw new RuntimeException(v58);
                    }
                    catch (MatchException v59) {
                        try {
                            throw new RuntimeException(v59);
                        }
                        catch (MatchException v60) {
                            try {
                                throw new RuntimeException(v60);
                            }
                            catch (MatchException v61) {
                                try {
                                    throw new RuntimeException(v61);
                                }
                                catch (MatchException v62) {
                                    throw new RuntimeException(v62);
                                }
                            }
                        }
                    }
                }
            }
            {
                if (nk_.l.player.getInventory().getSelectedSlot() == var23_16) { /* pseudo: GOTO lbl357 */ }
            }
            v63 = new Object[2];
            v63[1] = this.A.d(new Object[0]) * 50.0;
            v63[0] = var15_10;
            v64 = this.M.a(v63);
            if (!v64) break block121;
            v65 = new Object[4];
            v65[3] = var23_16;
            v65[2] = var17_11;
            v65[1] = 300;
            v65[0] = this;
            v66 = ty_.a(v65);
            try {
                if (!v66) break block121;
                this.M.a(new Object[0]);
                v67 = this;
            }
            catch (MatchException v68) {
                throw new RuntimeException(v68);
            }
            try {
                v67.A.e(new Object[0]);
                break block121;
lbl357:
                // 1 sources

                v69 = new Object[4];
                v69[3] = var23_16;
                v69[2] = var17_11;
                v69[1] = 300;
                v69[0] = this;
                ty_.a(v69);
            }
            catch (MatchException v70) {
                throw new RuntimeException(v70);
            }
            try {
                break block121;
lbl372:
                // 1 sources

                this.Q = false;
                v71 = new Object[2];
                v71[1] = var13_9;
                v71[0] = this;
                ty_.a(v71);
            }
            catch (MatchException v72) {
                throw new RuntimeException(v72);
            }
            this.M.a(new Object[0]);
        }
        try {
            return;
lbl387:
            // 1 sources

            v73 = new Object[2];
            v73[1] = var13_9;
            v73[0] = this;
            ty_.a(v73);
            v74 = this;
        }
        catch (MatchException v75) {
            throw new RuntimeException(v75);
        }
        v74.M.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=76)
    public void a(gH var1_1) {
        long v0 = 0L;
        long v1 = 0L;
        Object[] v10 = new Object[0];
        Object v11 = null;
        Object[] v12 = new Object[0];
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object[] v16 = new Object[0];
        Object[] v17 = new Object[0];
        Object v18 = null;
        Object[] v19 = new Object[0];
        Object[] v2 = new Object[0];
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object[] v27 = new Object[0];
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object[] v36 = new Object[0];
        Object v37 = null;
        Object v38 = null;
        Object[] v39 = new Object[0];
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object v42 = null;
        Object v43 = null;
        Object v5 = null;
        Object[] v6 = new Object[0];
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var11_8 = 0L;
        long var13_9 = 0L;
        long var15_10 = 0L;
        long var17_11 = 0L;
        long var19_12 = 0L;
        long var21_13 = 0L;
        Object var23_14 = null;
        Object var24_15 = null;
        Object var25_16 = null;
        Object var25_17 = null;
        Object var26_18 = null;
        Object var27_19 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_4 = null;
        Object var7_5 = null;
        Object var8_6 = null;
        long var9_7 = 0L;
        block54: {
            block53: {
                block52: {
                    block51: {
                        v0 = var2_2 = nk_.S ^ 106804686305114L;
                        var4_3 = v0 ^ 108636190562845L;
                        v1 = v0 ^ 3333521143882L;
                        var6_4 = (int)(v1 >>> 32);
                        var7_5 = (int)(v1 << 32 >>> 48);
                        var8_6 = (int)(v1 << 48 >>> 48);
                        var9_7 = v0 ^ 115177681039375L;
                        var11_8 = v0 ^ 50800889941079L;
                        var13_9 = v0 ^ 112544035176969L;
                        var15_10 = v0 ^ 13354892223300L;
                        var17_11 = v0 ^ 29877423117936L;
                        var19_12 = v0 ^ 38112142838428L;
                        var21_13 = v0 ^ 92664913039109L;
                        var23_14 = ct_.b();
                        try {
                            v2 = new Object[2];
                            v2[1] = var9_7;
                            v2[0] = (boolean)this.E.a();
                            v3 = lc_.a(v2);
                        }
                        catch (MatchException v4) {
                            try {
                                throw new RuntimeException(v4);
                            }
                            catch (MatchException v5) {
                                throw new RuntimeException(v5);
                            }
                        }
                        {
                            if (v3 != false) return;
                        }
                        v6 = new Object[2];
                        v6[1] = var4_3;
                        v6[0] = a__.Vanilla;
                        v7 = var1_1.a(v6);
                        try {
                            if (v7) {
                                return;
                            }
                        }
                        catch (MatchException v8) {
                            throw new RuntimeException(v8);
                        }
                        try {
                            if (!this.a()) {
                                return;
                            }
                        }
                        catch (MatchException v9) {
                            throw new RuntimeException(v9);
                        }
                        v10 = new Object[1];
                        v10[0] = var13_9;
                        var24_15 = this.b(v10);
                        try {
                            if (var24_15) {
                            }
                            // pseudo: GOTO lbl150
                        }
                        catch (MatchException v11) {
                            throw new RuntimeException(v11);
                        }
                        v12 = new Object[2];
                        v12[1] = var11_8;
                        v12[0] = uy_.a;
                        var25_16 = tr_.i(v12);
                        try {
                            try {
                                if (var25_16 == -1) break block51;
                            }
                            catch (MatchException v13) {
                                throw new RuntimeException(v13);
                            }
                        }
                        catch (MatchException v14) {
                            try {
                                throw new RuntimeException(v14);
                            }
                            catch (MatchException v15) {
                                throw new RuntimeException(v15);
                            }
                        }
                        {
                            if (nk_.l.player.getInventory().getSelectedSlot() == var25_16) break block52;
                        }
                    }
                    this.N.a(new Object[0]);
                    return;
                }
                v16 = new Object[2];
                v16[1] = var17_11;
                v16[0] = nk_.l.player.getViewVector(1.0f);
                var26_18 = this.a(v16);
                v17 = new Object[2];
                v17[1] = var26_18;
                v17[0] = var21_13;
                var27_19 = this.d(v17);
                try {
                    if (!var27_19) {
                        return;
                    }
                }
                catch (MatchException v18) {
                    throw new RuntimeException(v18);
                }
                try {
                    v19 = new Object[2];
                    v19[1] = this.B.d(new Object[0]) * 50.0;
                    v19[0] = var19_12;
                    v20 = this.N.a(v19);
                }
                catch (MatchException v21) {
                    throw new RuntimeException(v21);
                }
                try {
                    if (!v20) break block53;
                    ((KeyBindingAccessor)nk_.l.options.keyUse).setClickCount(1);
                    v22 = this.N;
                }
                catch (MatchException v23) {
                    throw new RuntimeException(v23);
                }
                v22.a(new Object[0]);
                this.B.e(new Object[0]);
            }
            try {
                return;
lbl150:
                // 1 sources

                v24 = this.Q;
            }
            catch (MatchException v25) {
                throw new RuntimeException(v25);
            }
            try {
                try {
                    if (v24 == false) return;
                }
                catch (MatchException v26) {
                    throw new RuntimeException(v26);
                }
                v27 = new Object[4];
                v27[3] = (int)((char)var8_6);
                v27[2] = var7_5;
                v27[1] = var6_4;
                // pseudo: v27[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onInteract$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
                v28 = tr_.c(v27);
            }
            catch (MatchException v29) {
                throw new RuntimeException(v29);
            }
            var25_17 = v28;
            try {
                v30 = var25_17;
                v31 = -1;
            }
            catch (MatchException v32) {
                try {
                    throw new RuntimeException(v32);
                }
                catch (MatchException v33) {
                    try {
                        throw new RuntimeException(v33);
                    }
                    catch (MatchException v34) {
                        throw new RuntimeException(v34);
                    }
                }
            }
            {
                if (v30 == v31) return;
                v35 = nk_.l.player.getInventory().getSelectedSlot();
            }
            if (v35 != var25_17) {
                return;
            }
            v36 = new Object[1];
            v36[0] = var15_10;
            try {
                try {
                    if (this.e(v36)) break block54;
                }
                catch (MatchException v37) {
                    throw new RuntimeException(v37);
                }
                this.Q = false;
                return;
            }
            catch (MatchException v38) {
                throw new RuntimeException(v38);
            }
        }
        try {
            v39 = new Object[2];
            v39[1] = this.D.d(new Object[0]) * 50.0;
            v39[0] = var19_12;
            v40 = this.O.a(v39);
        }
        catch (MatchException v41) {
            throw new RuntimeException(v41);
        }
        try {
            if (v40 == false) return;
            ((KeyBindingAccessor)nk_.l.options.keyUse).setClickCount(1);
            v42 = this.O;
        }
        catch (MatchException v43) {
            throw new RuntimeException(v43);
        }
        v42.a(new Object[0]);
        this.D.e(new Object[0]);
        this.Q = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        CallSite callSite;
        int n;
        CallSite callSite2;
        block69: {
            block70: {
                block68: {
                    wj wj2;
                    long l;
                    block72: {
                        CallSite callSite3;
                        block71: {
                            l = (Long)objectArray[0];
                            l = S ^ l;
                            callSite2 = StringDecryptor.a("r", (long)3692255738110958797L, (long)l);
                            n = nk_.l.player.isFallFlying();
                            if (callSite2 != null) {
                                try {
                                    if (n != 0) {
                                        return false;
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                n = StringDecryptor.a("\u00fd", (Object)this, (long)3538652391970298033L, (long)l);
                            }
                            callSite = callSite2;
                            if (l <= 0L) break block69;
                            if (callSite == null) break block70;
                            try {
                                if (n == 0) break block68;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (l > 0L && nk_.l.level.dimension() == Level.NETHER) {
                                return false;
                            }
                            wj2 = this.R;
                            callSite3 = callSite2;
                            if (l < 0L) break block71;
                            if (callSite3 != null) {
                                try {
                                    if (wj2 == null) return false;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                wj2 = this.R;
                            }
                            if (l < 0L) break block72;
                            callSite3 = callSite2;
                        }
                        if (callSite3 != null) {
                            try {
                                if (wj2.cf() == null) return false;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            wj2 = this.R;
                        }
                    }
                    int n10 = wj2.ce();
                    CallSite callSite4 = callSite2;
                    if (l >= 0L) {
                        if (callSite4 != null) {
                            try {
                                if (n10 != 0) {
                                    return false;
                                }
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            double d = this.R.ci() - this.F.a(new Object[0]);
                            n10 = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
                        }
                        callSite4 = callSite2;
                    }
                    if (l >= 0L) {
                        if (callSite4 != null) {
                            try {
                                if (n10 < 0) {
                                    return false;
                                }
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            n10 = this.G.a().booleanValue();
                        }
                        callSite4 = callSite2;
                    }
                    if (callSite4 == null) return n10 != 0;
                    try {
                        if (n10 == 0) return 1 != 0;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    double d = nk_.l.player.getBoundingBox().minY - this.R.cg() - this.H.a(new Object[0]);
                    n10 = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
                    if (callSite2 == null) return n10 != 0;
                    if (n10 <= 0) return 1 != 0;
                    return 0 != 0;
                }
                double d = this.I - this.F.a(new Object[0]);
                n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
            }
            callSite = callSite2;
        }
        if (callSite == null) return n != 0;
        try {
            if (n < 0) return 0 != 0;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        boolean bl = this.G.a();
        if (callSite2 == null) return bl;
        if (!bl) return true;
        boolean bl2 = nk_.l.level.noCollision(new AABB(nk_.l.player.getBoundingBox().minX, nk_.l.player.getBoundingBox().minY - this.H.a(new Object[0]), nk_.l.player.getBoundingBox().minZ, nk_.l.player.getBoundingBox().maxX, nk_.l.player.getBoundingBox().maxY, nk_.l.player.getBoundingBox().maxZ));
        if (bl2) return 0 != 0;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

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
    private boolean c(Object[] objectArray) {
        Object v22 = null;
        reference v22;
        block8: {
            long l = (Long)objectArray[0];
            long l10 = l = S ^ l;
            long l11 = l10 ^ 0x63EF46E7B2FAL;
            long l12 = l10 ^ 0x2D8150EF420BL;
            CallSite callSite = StringDecryptor.a("r", (long)8377962538931985332L, (long)l);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l12;
            v22 = StringDecryptor.a("\u00fd", (Object)mb_.x, (Object)objectArray2, (long)8575004378587114555L, (long)l);
            if (callSite != null) {
                try {
                    if (v22 == false) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l11;
                reference cfr_temp_0 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)8457557866136722401L, (long)l) - 0.0;
                v22 = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 > 0 ? 1 : -1);
            }
            if (callSite == null) return (boolean)v22;
            if (v22 > 0) {
                v22 = (reference)true;
                return (boolean)v22;
            }
        }
        v22 = (reference)false;
        return (boolean)v22;
    }

    /*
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
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        CallSite callSite;
        int n;
        block44: {
            CallSite callSite2;
            block45: {
                int n10;
                BlockPos blockPos;
                block43: {
                    int n11;
                    long l;
                    block42: {
                        wj wj2;
                        block41: {
                            l = (Long)objectArray[0];
                            blockPos = (BlockPos)objectArray[1];
                            l = S ^ l;
                            callSite2 = StringDecryptor.a("r", (long)-4741809832959094335L, (long)l);
                            if (blockPos == null) return false;
                            try {
                                wj2 = this.R;
                                if (l < 0L || callSite2 == null) break block41;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (wj2 == null) return false;
                            wj2 = this.R;
                        }
                        BlockPos blockPos2 = wj2.cf();
                        if (callSite2 != null) {
                            try {
                                if (blockPos2 == null) {
                                    return false;
                                }
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            blockPos2 = this.R.ch();
                        }
                        BlockPos blockPos3 = blockPos2;
                        int n12 = blockPos.getX();
                        if (callSite2 == null) return n12 != 0;
                        try {
                            if (n12 != blockPos3.getX()) return 0 != 0;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        n11 = blockPos.getZ();
                        if (l <= 0L) break block42;
                        int n13 = blockPos3.getZ();
                        if (n11 != n13) {
                            return 0 != 0;
                        }
                        n11 = blockPos.getY() - blockPos3.getY();
                    }
                    int n14 = n11;
                    try {
                        if (n14 == 0) return true;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    n = n14;
                    n10 = 1;
                    if (l < 0L) break block43;
                    if (n == n10) {
                        return true;
                    }
                    n = n14;
                    callSite = callSite2;
                    if (l <= 0L) break block44;
                    if (callSite == null) break block45;
                    n10 = -1;
                }
                if (n != n10) return 0 != 0;
                n = blockPos.equals(this.R.cf());
            }
            callSite = callSite2;
        }
        if (callSite == null) return n != 0;
        if (n == 0) return 0 != 0;
        return 1 != 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = S ^ l;
        BlockPos blockPos = nk_.l.player.blockPosition();
        CallSite callSite = StringDecryptor.a("r", (long)5940509003131272576L, (long)l);
        Block block = nk_.l.level.getBlockState(blockPos).getBlock();
        Block block2 = Blocks.WATER;
        if (callSite != null) {
            try {
                if (block == block2) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            block = nk_.l.level.getBlockState(blockPos.below()).getBlock();
            block2 = Blocks.WATER;
        }
        if (block == block2) return true;
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(RotationEvent var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object[] v7 = new Object[0];
        Object v8 = null;
        Object v9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_4 = null;
        block17: {
            block16: {
                block15: {
                    block14: {
                        var2_2 = nk_.S ^ 128759565858414L;
                        var4_3 = var2_2 ^ 4153957055830L;
                        var6_4 = ct_.b();
                        try {
                            if (var1_1.a(new Object[0]) != RotationMode.Grim) {
                                return;
                            }
                        }
                        catch (MatchException v0) {
                            throw new RuntimeException(v0);
                        }
                        try {
                            v1 = nk_.l.player.isFallFlying();
                        }
                        catch (MatchException v2) {
                            try {
                                throw new RuntimeException(v2);
                            }
                            catch (MatchException v3) {
                                throw new RuntimeException(v3);
                            }
                        }
                        {
                            if (v1) { /* pseudo: GOTO lbl23 */ }
                        }
                        try {
                            cfr_temp_0 = nk_.l.player.getY() - nk_.l.player.yo;
                            if ((cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1)) < 0) break block14;
lbl23:
                            // 2 sources

                            this.I = 0.0;
                            break block15;
                        }
                        catch (MatchException v4) {
                            try {
                                throw new RuntimeException(v4);
                            }
                            catch (MatchException v5) {
                                throw new RuntimeException(v5);
                            }
                        }
                    }
                    this.I += nk_.l.player.yo - nk_.l.player.getY();
                }
                try {
                    v6 = this;
                    if (!this.a()) break block16;
                    v7 = new Object[1];
                    v7[0] = var4_3;
                    v8 = u8.a(v7);
                    break block17;
                }
                catch (MatchException v9) {
                    throw new RuntimeException(v9);
                }
            }
            v8 = null;
        }
        v6.R = v8;
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    private void a(gf_ var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [38[CATCHBLOCK], 37[CATCHBLOCK]], but top level block is 8[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    @EventHandler
    private void a(fV fV2) {
        long l = S ^ 0x722EADFD5CABL;
        try {
            if (fV2.c instanceof ClientboundPlayerPositionPacket) {
                this.J.a(new Object[0]);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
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
    private void a(fX var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        long var2_2 = 0L;
        Object var4_4 = null;
        Object var5_5 = null;
        Object var6_3 = null;
        block14: {
            var2_2 = nk_.S ^ 93473795251473L;
            var6_3 = var1_1.c;
            var4_4 = ct_.b();
            try {
                v0 = var6_3;
            }
            catch (MatchException v1) {
                try {
                    throw new RuntimeException(v1);
                }
                catch (MatchException v2) {
                    throw new RuntimeException(v2);
                }
            }
            {
                if (!(v0 instanceof ServerboundMovePlayerPacket)) break block14;
            }
            var5_5 = (ServerboundMovePlayerPacket)var6_3;
            try {
                v3 = this.L;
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
                        throw new RuntimeException(v6);
                    }
                }
            }
            {
                if (!v3) break block14;
                // pseudo: if (this.a()) goto lbl29
            }
            // 1 sources

            {
                this.L = false;
                nk_.l.getConnection().send(new ServerboundMovePlayerPacket.PosRot(var5_5.getX(nk_.l.player.getX()), var5_5.getY(nk_.l.player.getY()) + 1.00001E-9, var5_5.getZ(nk_.l.player.getZ()), var5_5.getYRot(nk_.l.player.getYRot()) + 1337.0f, var5_5.getXRot(nk_.l.player.getXRot()), var5_5.isOnGround(), nk_.l.player.horizontalCollision));
            }
        }
    }

    private static /* synthetic */ boolean lambda$onSendMovementPackets$0(ItemStack itemStack) {
        return itemStack.getItem() instanceof BlockItem;
    }

    private static /* synthetic */ boolean lambda$onInteract$0(ItemStack itemStack) {
        boolean bl;
        long l = S ^ 0x7D45805579C7L;
        try {
            bl = itemStack.getItem() == Items.BUCKET;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    private static /* synthetic */ boolean lambda$handleHotbar$0(ItemStack itemStack) {
        boolean bl;
        long l = S ^ 0xBB8268F823FL;
        try {
            bl = itemStack.getItem() == Items.BUCKET;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    private static /* synthetic */ boolean lambda$onUpdateMouse$0(ItemStack itemStack) {
        boolean bl;
        long l = S ^ 0xAB532BEEC81L;
        try {
            bl = itemStack.getItem() == Items.BUCKET;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    static {
        S = 101543097412515L;
        V = new HashMap(13);
        x = new nk_();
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

