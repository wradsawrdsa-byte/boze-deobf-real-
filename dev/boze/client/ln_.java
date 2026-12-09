/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.BooleanOption;
import dev.boze.client.F;
import dev.boze.client.G;
import dev.boze.client.H;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.RotationEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.a__;
import dev.boze.client.dN;
import dev.boze.client.dR;
import dev.boze.client.d__;
import dev.boze.client.dv_;
import dev.boze.client.gE;
import dev.boze.client.gH;
import dev.boze.client.hb_;
import dev.boze.client.hc_;
import dev.boze.client.hd_;
import dev.boze.client.kd_;
import dev.boze.client.lc_;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.rE;
import dev.boze.client.rv_;
import dev.boze.client.t4;
import dev.boze.client.t6;
import dev.boze.client.tB;
import dev.boze.client.tr_;
import dev.boze.client.ty_;
import dev.boze.client.uX;
import dev.boze.client.un_;
import dev.boze.client.uq_;
import dev.boze.client.v__;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ln_
extends Module {
    public static final ln_ x;
    private final ModeOption y;
    private final BooleanOption z;
    private final ModeOption A;
    private final BooleanOption B;
    private final rE C;
    private final BooleanOption D;
    private final BooleanOption E;
    private final ModeOption F;
    private final rv_ G;
    private final ModeOption H;
    private final ModeOption I;
    private final IntOption J;
    private final IntOption K;
    private final IntOption L;
    private final uX M;
    private Entity N;
    private float[] O;
    private final Timer P;
    private final Timer Q;
    private int R;
    private static final long S;
    private static final Map V;

    private d__ a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = S ^ l) ^ 0x33FB26598DE9L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        if (StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)objectArray2, (long)7912674817374320846L, (long)l) != false) {
            return d__.Ghost;
        }
        return (d__)this.y.a();
    }

    public boolean a() {
        boolean bl;
        long l = S ^ 0x566CF666E319L;
        long l10 = l ^ 0x3F47CF5288F1L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            bl = this.a(objectArray) != d__.Ghost;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    public boolean b() {
        boolean bl;
        long l = S ^ 0x3536516ECF70L;
        long l10 = l ^ 0x5C1D685AA498L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            bl = this.a(objectArray) == d__.Ghost;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    public ln_() {
        long l = S ^ 0x28D7E73504A0L;
        long l10 = l ^ 0x1A15F6FDED13L;
        super("Blower", "Gone with the wind", ModuleCategory.Combat, l10);
        this.y = new ModeOption("Mode", d__.NCP, "Interaction mode", () -> {
            boolean bl;
            long l = S ^ 0x67DD3ED09FFEL;
            long l10 = l ^ 0x780862CE5180L;
            int[] nArray = v__.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = lc_.x.b(objectArray);
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.z = new BooleanOption("MultiTask", false, "Blow while already using items", this::a);
        this.A = new ModeOption("Swap", dN.Silent, "Mode for swapping to blocks\nHot-bar only modes:\n - Normal: Vanilla swap, hot-bar only\n - Silent: Instantaneously swap to block and back\nWhole inventory modes (you don't need to keep the block(s) in your hot-bar):\n - Alt: Alternative silent swap mode, may work where mode silent is patched\nNote: Whole inventory modes may not work on some servers\n", this::a);
        this.B = new BooleanOption("SwapBack", false, "Swap back to the original slot once there's no target\nDisable to stay on the wind charge after the fight ends\n", this::b);
        this.C = new rE("Delay", new int[]{0, 3}, 0, 20, 1, "Delay in ticks, before using charge again\nApplied on top of 0.5s wind charge delay\n", this::b);
        this.D = new BooleanOption("AwaitGround", false, "Await till target is on ground");
        this.E = new BooleanOption("AutoDisable", false, "Disable after one charge");
        this.F = new ModeOption("Aim", dev.boze.client.F.Feet, "Where to aim at");
        this.G = new rv_("AimSpeed", new double[]{2.0, 4.0}, 0.1, 10.0, 0.1, "Aim speed", this::b);
        this.H = new ModeOption("Target", dev.boze.client.H.Health, "Target algorithm");
        this.I = new ModeOption("Priority", dev.boze.client.G.Lowest, "Target priority");
        this.J = new IntOption("Range", 20, 1, 100, 1, "The maximum range to target within");
        this.K = new IntOption("FOV", 180, 1, 180, 1, "The maximum FOV to target within");
        this.L = new IntOption("Extrapolation", 0, 0, 20, 1, "Extrapolation ticks");
        this.M = new uX().a(new Object[0]);
        this.N = null;
        this.O = null;
        this.P = new Timer();
        this.Q = new Timer();
        this.R = -1;
        this.p = true;
    }

    @Override
    public void l() {
        int[] nArray = v__.b();
        try {
            ln_ ln_2 = this;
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
                    try {
                        throw new RuntimeException(matchException3);
                    }
                    catch (MatchException matchException4) {
                        try {
                            throw new RuntimeException(matchException4);
                        }
                        catch (MatchException matchException5) {
                            try {
                                throw new RuntimeException(matchException5);
                            }
                            catch (MatchException matchException6) {
                                try {
                                    throw new RuntimeException(matchException6);
                                }
                                catch (MatchException matchException7) {
                                    try {
                                        throw new RuntimeException(matchException7);
                                    }
                                    catch (MatchException matchException8) {
                                        try {
                                            throw new RuntimeException(matchException8);
                                        }
                                        catch (MatchException matchException9) {
                                            throw new RuntimeException(matchException9);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        ln_2.O = null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        CallSite callSite = StringDecryptor.a("r", (long)-5069386805042572299L, (long)l);
        Entity entity = this.N;
        if (callSite != null) return entity.getScoreboardName();
        try {
            if (entity == null) return "";
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        entity = this.N;
        return entity.getScoreboardName();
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
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object[] v15 = new Object[0];
        Object[] v16 = new Object[0];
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
        Object[] v26 = new Object[0];
        Object v27 = null;
        Object[] v28 = new Object[0];
        Object v29 = null;
        Object v3 = null;
        Object[] v30 = new Object[0];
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
        Object[] v47 = new Object[0];
        Object[] v48 = new Object[0];
        Object[] v49 = new Object[0];
        Object v5 = null;
        Object v50 = null;
        Object v51 = null;
        Object v52 = null;
        Object v53 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        Object var16_9 = null;
        Object var17_10 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block81: {
            block80: {
                block79: {
                    block78: {
                        v0 = var2_2 = ln_.S ^ 101459980110343L;
                        var4_3 = v0 ^ 304684655389L;
                        var6_4 = v0 ^ 71964760461236L;
                        var8_5 = v0 ^ 8903902292299L;
                        var10_6 = v0 ^ 7229218403357L;
                        var12_7 = v0 ^ 107579654595347L;
                        var14_8 = v0 ^ 16476651472322L;
                        var16_9 = v__.b();
                        try {
                            v1 = this;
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
                            if (!v1.a()) break block78;
                            return;
                        }
                    }
                    try {
                        v4 = this.N;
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
                                throw new RuntimeException(v7);
                            }
                        }
                    }
                    {
                        if (v4 == null) { /* pseudo: GOTO lbl166 */ }
                        v8 = this;
                    }
                    v9 = new Object[2];
                    v9[1] = 350.0;
                    v9[0] = var10_6;
                    if (!v8.P.a(v9)) { /* pseudo: GOTO lbl166 */ }
                    v10 = new Object[3];
                    v10[2] = var6_4;
                    v10[1] = (dN)this.A.a();
                    // pseudo: v10[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$handleHotbar$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
                    var17_10 = tr_.b(v10);
                    try {
                        v11 = var17_10;
                        v12 = -1;
                    }
                    catch (MatchException v13) {
                        try {
                            throw new RuntimeException(v13);
                        }
                        catch (MatchException v14) {
                            throw new RuntimeException(v14);
                        }
                    }
                    {
                        if (v11 != v12) break block79;
                    }
                    v15 = new Object[2];
                    v15[1] = var12_7;
                    v15[0] = new un_(this.a(), "No wind charges found", dv_.WARNING, dR.Yellow);
                    uq_.a(v15);
                    v16 = new Object[1];
                    v16[0] = var4_3;
                    this.m(v16);
                    return;
                }
                try {
                    try {
                        if (this.R != -1) break block80;
                    }
                    catch (MatchException v17) {
                        throw new RuntimeException(v17);
                    }
                    this.R = ln_.l.player.getInventory().getSelectedSlot();
                }
                catch (MatchException v18) {
                    throw new RuntimeException(v18);
                }
            }
            try {
                v19 = ln_.l.player.getInventory().getSelectedSlot();
                v20 = var17_10;
            }
            catch (MatchException v21) {
                throw new RuntimeException(v21);
            }
            try {
                if (v19 != v20) {
                }
                // pseudo: GOTO lbl151
            }
            catch (MatchException v22) {
                try {
                    throw new RuntimeException(v22);
                }
                catch (MatchException v23) {
                    try {
                        throw new RuntimeException(v23);
                    }
                    catch (MatchException v24) {
                        try {
                            throw new RuntimeException(v24);
                        }
                        catch (MatchException v25) {
                            throw new RuntimeException(v25);
                        }
                    }
                }
            }
            {
                v26 = new Object[2];
                v26[1] = 100.0;
                v26[0] = var10_6;
                v27 = this.Q.a(v26);
                if (!v27) break block81;
            }
            v28 = new Object[4];
            v28[3] = var17_10;
            v28[2] = var14_8;
            v28[1] = 15;
            v28[0] = this;
            v29 = ty_.a(v28);
            if (!v29) break block81;
            try {
                this.Q.a(new Object[0]);
                break block81;
lbl151:
                // 1 sources

                v30 = new Object[4];
                v30[3] = var17_10;
                v30[2] = var14_8;
                v30[1] = 15;
                v30[0] = this;
                ty_.a(v30);
            }
            catch (MatchException v31) {
                throw new RuntimeException(v31);
            }
        }
        try {
            return;
lbl166:
            // 2 sources

            v32 = this;
        }
        catch (MatchException v33) {
            throw new RuntimeException(v33);
        }
        try {
            try {
                if (v32.N != null) { /* pseudo: GOTO lbl255 */ }
            }
            catch (MatchException v34) {
                throw new RuntimeException(v34);
            }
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
                    try {
                        throw new RuntimeException(v37);
                    }
                    catch (MatchException v38) {
                        try {
                            throw new RuntimeException(v38);
                        }
                        catch (MatchException v39) {
                            try {
                                throw new RuntimeException(v39);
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
                                            try {
                                                throw new RuntimeException(v43);
                                            }
                                            catch (MatchException v44) {
                                                try {
                                                    throw new RuntimeException(v44);
                                                }
                                                catch (MatchException v45) {
                                                    throw new RuntimeException(v45);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        {
            v46 = this;
            if (!v46.B.a().booleanValue()) { /* pseudo: GOTO lbl255 */ }
        }
        if (this.R < 0) { /* pseudo: GOTO lbl255 */ }
        if (this.R > 8) { /* pseudo: GOTO lbl255 */ }
        if (ln_.l.player.getInventory().getSelectedSlot() == this.R) { /* pseudo: GOTO lbl255 */ }
        v47 = new Object[2];
        v47[1] = 100.0;
        v47[0] = var10_6;
        if (this.Q.a(v47) == false) return;
        ((KeyBindingAccessor)ln_.l.options.keyHotbarSlots[this.R]).setClickCount(1);
        try {
            this.Q.a(new Object[0]);
            v48 = new Object[2];
            v48[1] = var8_5;
            v48[0] = this;
            ty_.a(v48);
            this.R = -1;
            return;
lbl255:
            // 5 sources

            v49 = new Object[2];
            v49[1] = var8_5;
            v49[0] = this;
            ty_.a(v49);
            v50 = this;
        }
        catch (MatchException v51) {
            throw new RuntimeException(v51);
        }
        try {
            v52 = v50.N;
        }
        catch (MatchException v53) {
            throw new RuntimeException(v53);
        }
        if (v52 != null) return;
        this.R = -1;
    }

    @EventHandler(priority=20)
    public void a(hb_ hb_2) {
        boolean bl;
        long l;
        long l10 = l = S ^ 0x7F60CE8C2DBDL;
        long l11 = l10 ^ 0x4BE365CFA439L;
        long l12 = l10 ^ 0x1BB1B0D8B299L;
        long l13 = l10 ^ 0x173A225E7D5DL;
        int[] nArray = v__.b();
        try {
            bl = hb_2.a(new Object[0]);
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
        if (bl) {
            return;
        }
        this.N = null;
        Object[] objectArray = new Object[1];
        objectArray[0] = l13;
        float[] fArray = this.a(objectArray);
        if (fArray != null) {
            kd_ kd_2;
            hc_ hc_2 = new hc_(fArray[0], fArray[1]);
            try {
                kd_2 = kd_.x;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException4) {
                    throw new RuntimeException(matchException4);
                }
            }
            hc_ hc_3 = kd_2.O;
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = this.G.a();
            objectArray2[1] = l11;
            objectArray2[0] = hc_2;
            hc_ hc_4 = hc_3.e(objectArray2);
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l12;
            hb_2.a(new Object[]{hc_4.b(objectArray3)});
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=19)
    public void a(RotationEvent var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object v11 = null;
        Object[] v12 = new Object[0];
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object[] v2 = new Object[0];
        Object v20 = null;
        Object[] v3 = new Object[0];
        Object v4 = null;
        Object[] v5 = new Object[0];
        Object v6 = null;
        Object[] v7 = new Object[0];
        Object v8 = null;
        Object[] v9 = new Object[0];
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        Object var18_10 = null;
        Object var19_11 = null;
        Object var20_12 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block25: {
            v0 = var2_2 = ln_.S ^ 59748581261833L;
            var4_3 = v0 ^ 116923010018067L;
            var6_4 = v0 ^ 101491924986816L;
            var8_5 = v0 ^ 47700630259642L;
            var10_6 = v0 ^ 104988156242401L;
            var12_7 = v0 ^ 119308220513299L;
            var14_8 = v0 ^ 12946742471453L;
            var16_9 = v0 ^ 103412614304489L;
            var18_10 = v__.b();
            try {
                if (this.b()) {
                    return;
                }
            }
            catch (MatchException v1) {
                throw new RuntimeException(v1);
            }
            v2 = new Object[1];
            v2[0] = var10_6;
            v3 = new Object[3];
            v3[2] = true;
            v3[1] = var6_4;
            v3[0] = this.a((Object[])v2).interactMode;
            try {
                if (var1_1.b(v3)) {
                    return;
                }
            }
            catch (MatchException v4) {
                throw new RuntimeException(v4);
            }
            this.N = null;
            v5 = new Object[2];
            v5[1] = 500.0;
            v5[0] = var12_7;
            try {
                if (!this.P.a(v5)) {
                    return;
                }
            }
            catch (MatchException v6) {
                throw new RuntimeException(v6);
            }
            v7 = new Object[3];
            v7[2] = var8_5;
            v7[1] = (dN)this.A.a();
            // pseudo: v7[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onRotate$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
            var19_11 = tr_.b(v7);
            try {
                try {
                    if (var19_11 != -1) break block25;
                }
                catch (MatchException v8) {
                    throw new RuntimeException(v8);
                }
                v9 = new Object[2];
                v9[1] = var14_8;
                v9[0] = new un_(this.a(), "No wind charges found", dv_.WARNING, dR.Yellow);
                uq_.a(v9);
                v10 = new Object[1];
                v10[0] = var4_3;
                this.m(v10);
                return;
            }
            catch (MatchException v11) {
                throw new RuntimeException(v11);
            }
        }
        v12 = new Object[1];
        v12[0] = var16_9;
        var20_12 = this.a(v12);
        try {
            v13 = var20_12;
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
        {
            if (v13 == null) { /* pseudo: GOTO lbl_1000 */ }
        }
        var1_1.e = var20_12[0];
        var1_1.f = var20_12[1];
        var1_1.b(new Object[]{true});
        this.O = var20_12;
        return;
lbl_1000:
        // 1 sources

        {
            v18 = this.O;
        }
        try {
            if (v18 == null) return;
            var1_1.e = this.O[0];
            var1_1.f = this.O[1];
            var1_1.b(new Object[]{true});
            v19 = this;
        }
        catch (MatchException v20) {
            throw new RuntimeException(v20);
        }
        v19.O = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=19)
    public void a(gH var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object[] v10 = new Object[0];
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
        Object[] v20 = new Object[0];
        Object v21 = null;
        Object v22 = null;
        Object[] v23 = new Object[0];
        Object v3 = null;
        Object v4 = null;
        Object[] v5 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var14_6 = 0L;
        Object var20_7 = null;
        Object var21_8 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block30: {
            v0 = var2_2 = ln_.S ^ 120411217096145L;
            var4_3 = v0 ^ 131059887768394L;
            var6_4 = v0 ^ 54440411153611L;
            var8_5 = v0 ^ 137713617594712L;
            var14_6 = v0 ^ 60113687984254L;
            var20_7 = v__.b();
            try {
                v1 = this.z.a();
            }
            catch (MatchException v2) {
                try {
                    throw new RuntimeException(v2);
                }
                catch (MatchException v3) {
                    throw new RuntimeException(v3);
                }
            }
            try {
            }
            catch (MatchException v4) {
                throw new RuntimeException(v4);
            }
            try {
                v5 = new Object[2];
                v5[1] = var8_5;
                v5[0] = v1;
                if (!lc_.a(v5)) {
                }
                // pseudo: GOTO lbl41
            }
            catch (MatchException v6) {
                try {
                    throw new RuntimeException(v6);
                }
                catch (MatchException v7) {
                    throw new RuntimeException(v7);
                }
            }
            {
                v8 = var1_1;
                v9 = this.b() != false ? a__.Vanilla : a__.Sequential;
            }
            try {
                v10 = new Object[2];
                v10[1] = var4_3;
                v10[0] = v9;
                if (!v8.a(v10)) break block30;
lbl41:
                // 2 sources

                return;
            }
            catch (MatchException v11) {
                throw new RuntimeException(v11);
            }
        }
        try {
            v12 = this;
        }
        catch (MatchException v13) {
            try {
                throw new RuntimeException(v13);
            }
            catch (MatchException v14) {
                throw new RuntimeException(v14);
            }
        }
        try {
            v15 = v12.b();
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
        try {
        }
        catch (MatchException v19) {
            throw new RuntimeException(v19);
        }
        var21_8 = v15;
        try {
            v20 = new Object[5];
            v20[4] = var21_8;
            v20[3] = var14_6;
            v20[2] = (dN)this.A.a();
            v20[1] = 15;
            v20[0] = this;
            v21 = tB.f(v20);
        }
        catch (MatchException v22) {
            throw new RuntimeException(v22);
        }
        if (v21) {
            v23 = new Object[1];
            v23[0] = var6_4;
            this.m(v23);
        }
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
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private static /* synthetic */ boolean lambda$onInteract$0(ItemStack itemStack) {
        boolean bl;
        long l = S ^ 0x15A99EA064FFL;
        try {
            bl = itemStack.getItem() == Items.WIND_CHARGE;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    private static /* synthetic */ boolean lambda$onRotate$0(ItemStack itemStack) {
        boolean bl;
        long l = S ^ 0x1AFC17C9EA2AL;
        try {
            bl = itemStack.getItem() == Items.WIND_CHARGE;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    private static /* synthetic */ boolean lambda$handleHotbar$0(ItemStack itemStack) {
        boolean bl;
        long l = S ^ 0x3AD35A30B1E2L;
        try {
            bl = itemStack.getItem() == Items.WIND_CHARGE;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    static {
        S = 75888908773503L;
        V = new HashMap(13);
        x = new ln_();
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

