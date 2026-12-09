/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.O;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.a__;
import dev.boze.client.dA;
import dev.boze.client.dN;
import dev.boze.client.gE;
import dev.boze.client.gH;
import dev.boze.client.gS;
import dev.boze.client.lc_;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.oz_;
import dev.boze.client.qj_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import dev.boze.client.rv_;
import dev.boze.client.sL;
import dev.boze.client.sO;
import dev.boze.client.tB;
import dev.boze.client.tr_;
import dev.boze.client.v__;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lt_
extends Module {
    public static final lt_ x;
    private final ModeOption y;
    public final rt_ z;
    private final BooleanOption A;
    private final BooleanOption B;
    private final BooleanOption C;
    private final FloatOption D;
    private final BooleanOption E;
    private final BooleanOption F;
    private final BooleanOption G;
    private final BooleanOption H;
    private final FloatOption I;
    private final FloatOption J;
    private final rv_ K;
    private final BooleanOption L;
    private final BooleanOption M;
    public final Timer N;
    private final Timer O;
    private boolean P;
    private int Q;
    private float R;
    private float S;
    private float T;
    private float U;
    private static final long V;
    private static final Map Y;

    private O a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = V ^ l) ^ 0x387BA56BB5BBL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        if (StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)objectArray2, (long)6169223757336690844L, (long)l) != false) {
            return dev.boze.client.O.Ghost;
        }
        return (O)this.y.a();
    }

    private boolean a() {
        boolean bl;
        long l = V ^ 0x251B4F839EC5L;
        long l10 = l ^ 0x47B0F585CD7FL;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            bl = this.a(objectArray) == dev.boze.client.O.Anarchy;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    private boolean b() {
        boolean bl;
        long l = V ^ 0x7EF2A81F9A50L;
        long l10 = l ^ 0x1C591219C9EAL;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            bl = this.a(objectArray) == dev.boze.client.O.Ghost;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    private lt_() {
        long l;
        long l10 = l = V ^ 0x89AA0581870L;
        long l11 = l10 ^ 0x7C9CC1C4F1CDL;
        long l12 = l10 ^ 0xAAED8C91D38L;
        super("DoubleHand", "Silent swaps to Totem in HotBar when not using other items", ModuleCategory.Combat, l12);
        this.y = new ModeOption("Mode", dev.boze.client.O.Anarchy, "The mode to use\n - Anarchy: 2b2t DoubleHand to prevent totem fails\n - Ghost: HotbarTotem, for legit servers\n", () -> {
            boolean bl;
            long l = V ^ 0x1EE7BAF9E1DAL;
            long l10 = l ^ 0x31C48FBEC35FL;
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
        this.z = new rt_("Color", qx_.l, "Second selected slot color", this::a);
        this.A = new BooleanOption("MultiTask", false, "Allow multi tasking\nPatched by default, few servers allow this\n");
        this.B = new BooleanOption("InInventory", true, "Double hand while in inventory", this::a);
        this.C = new BooleanOption("HoldingSword", true, "Double hand while holding sword\n");
        this.D = new FloatOption("Health", 12.0f, 1.0f, 36.0f, 0.5f, "Health at which to start double handing\n", this::a);
        this.E = new BooleanOption("Predict", false, "Predicts nearby explosive damage\nSubtracts the worst single hit from your health");
        this.F = new BooleanOption("Crystals", true, "Predict damage from nearby end crystals", l11, this.E::a, this.E);
        this.G = new BooleanOption("Beds", false, "Predict damage from nearby beds (non-overworld only)", l11, this.E::a, this.E);
        this.H = new BooleanOption("Anchors", false, "Predict damage from nearby charged respawn anchors (non-nether only)", l11, this.E::a, this.E);
        this.I = new FloatOption("OnceHealth", 6.0f, 1.0f, 20.0f, 0.1f, "Health to swap to a totem once\nWhen you reach this health, it will swap to a totem once\n", this::b);
        this.J = new FloatOption("StayHealth", 0.0f, 0.0f, 20.0f, 0.1f, "Health to swap to totem permanently\nWhen you reach this health, it will swap to a totem permanently\nYou won't be able to use other items until your health is above this value\nSetting this to 0 will disable this feature\n", this::b);
        this.K = new rv_("Delay", new double[]{0.75, 2.5}, 0.0, 20.0, 0.25, "Delay in ticks between swaps", this::b);
        this.L = new BooleanOption("SwapBack", false, "Swap back once health goes above once health\nOr Offhand has Totem if IgnoreOffhand disabled\n", this::b);
        this.M = new BooleanOption("IgnoreOffhand", false, "Still swaps even when holding a totem in Offhand", this::b);
        this.N = new Timer();
        this.O = new Timer();
        this.P = false;
        this.Q = -1;
        this.p = true;
        this.z.o = true;
        this.z.h(new Object[]{dA.SIMPLE});
        this.j(new Object[]{new Option[]{this.z}});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gH gH2) {
        long l;
        block12: {
            boolean bl;
            long l10;
            long l11 = l10 = V ^ 0x153A7C259B1AL;
            long l12 = l11 ^ 0x65FA756F7958L;
            long l13 = l11 ^ 0x47ED8168EFFCL;
            l = l11 ^ 0x1C948A32A094L;
            int[] nArray = v__.b();
            try {
                if (gH2.b == a__.Vanilla) return;
                bl = this.b();
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            try {
                if (!bl) break block12;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException3) {
                    try {
                        throw new RuntimeException(matchException3);
                    }
                    catch (MatchException matchException4) {
                        throw new RuntimeException(matchException4);
                    }
                }
            }
            {
                Object[] objectArray = new Object[1];
                objectArray[0] = l13;
                if (tB.a(objectArray) == this) break block12;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l12;
                if (tB.l(objectArray2)) break block12;
                return;
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        this.c(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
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
    public void b(Object[] objectArray) {
        Object object;
        long l;
        long l10;
        block25: {
            CallSite callSite;
            long l11;
            block24: {
                long l12 = (Long)objectArray[0];
                long l13 = l12 = V ^ l12;
                l10 = l13 ^ 0x2443383093DFL;
                l11 = l13 ^ 0x3FC2F0FEEEF5L;
                l = l13 ^ 0x191EA3160883L;
                CallSite callSite2 = StringDecryptor.a("r", (long)2797160053968669825L, (long)l12);
                object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)2675954302458727615L, (long)l12);
                if (callSite2 == null) {
                    try {
                        if (object == false) return;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    object = StringDecryptor.a("\u00fd", (Object)this, (long)2670052926977772199L, (long)l12);
                }
                callSite = callSite2;
                if (l12 < 0L) break block24;
                if (callSite == null) {
                    try {
                        if (object != false) return;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    object = this.A.a();
                }
                if (l12 <= 0L) break block25;
                callSite = callSite2;
            }
            if (callSite == null) {
                if (object != false) {
                    return;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l11;
                object = tB.c(objectArray2);
            }
        }
        if (object == false) return;
        try {
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l10;
            if (tB.a(objectArray3) != this) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l;
        objectArray4[0] = this;
        tB.i(objectArray4);
        ((ClientPlayerInteractionManagerAccessor)((Object)lt_.l.gameMode)).callEnsureHasSentCarriedItem();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] var1_1) {
        long v0 = 0L;
        long v1 = 0L;
        Object[] v11 = new Object[0];
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v2 = null;
        Object v21 = null;
        Object v22 = null;
        Object[] v23 = new Object[0];
        Object[] v24 = new Object[0];
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object[] v3 = new Object[0];
        Object v31 = null;
        Object v32 = null;
        Object[] v34 = new Object[0];
        Object v35 = null;
        Object v36 = null;
        Object[] v37 = new Object[0];
        Object[] v39 = new Object[0];
        Object v4 = null;
        Object v40 = null;
        Object[] v43 = new Object[0];
        Object[] v44 = new Object[0];
        Object v45 = null;
        Object v46 = null;
        Object[] v47 = new Object[0];
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        long var11_8 = 0L;
        long var13_9 = 0L;
        long var15_10 = 0L;
        long var17_11 = 0L;
        long var19_12 = 0L;
        long var21_13 = 0L;
        Object var23_14 = null;
        Object var24_15 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        Object var5_4 = null;
        Object var6_5 = null;
        long var7_6 = 0L;
        long var9_7 = 0L;
        block106: {
            block107: {
                block101: {
                    block102: {
                        block99: {
                            block100: {
                                block98: {
                                    block105: {
                                        block97: {
                                            block95: {
                                                block96: {
                                                    block103: {
                                                        block104: {
                                                            block94: {
                                                                block93: {
                                                                    var2_2 = (Long)var1_1[0];
                                                                    v0 = var2_2 = lt_.V ^ var2_2;
                                                                    v1 = v0 ^ 61434883202877L;
                                                                    var4_3 = (int)(v1 >>> 32);
                                                                    var5_4 = (int)(v1 << 32 >>> 48);
                                                                    var6_5 = (int)(v1 << 48 >>> 48);
                                                                    var7_6 = v0 ^ 101254625204088L;
                                                                    var9_7 = v0 ^ 19447706556477L;
                                                                    var11_8 = v0 ^ 51170801388524L;
                                                                    var13_9 = v0 ^ 58325282518726L;
                                                                    var15_10 = v0 ^ 35637335115959L;
                                                                    var17_11 = v0 ^ 25858147534430L;
                                                                    var19_12 = v0 ^ 24732125130219L;
                                                                    var21_13 = v0 ^ 21817265098928L;
                                                                    var23_14 = StringDecryptor.a("r", (long)4531334768955430066L, (long)var2_2);
                                                                    v2 /* !! */  = oz_.a;
                                                                    if (var23_14 == null) {
                                                                        if (v2 /* !! */ ) {
                                                                            return;
                                                                        }
                                                                        v3 = new Object[2];
                                                                        v3[1] = var7_6;
                                                                        v3[0] = (boolean)this.A.a();
                                                                        v2 /* !! */  = StringDecryptor.a("r", (Object)v3, (long)4384742993447985501L, (long)var2_2);
                                                                    }
                                                                    v4 = var23_14;
                                                                    if (var2_2 > 0L) {
                                                                        if (v4 == null) {
                                                                            try {
                                                                                if (v2 /* !! */  != false) return;
                                                                            }
                                                                            catch (MatchException v5) {
                                                                                throw v5;
                                                                            }
                                                                            catch (MatchException v6) {
                                                                                throw v6;
                                                                            }
                                                                            v2 /* !! */  = this.A.a();
                                                                        }
                                                                        v4 = var23_14;
                                                                    }
                                                                    if (v4 == null) {
                                                                        block92: {
                                                                            try {
                                                                                if (v2 /* !! */ ) break block92;
                                                                            }
                                                                            catch (MatchException v7) {
                                                                                throw v7;
                                                                            }
                                                                            catch (MatchException v8) {
                                                                                throw v8;
                                                                            }
                                                                            v2 /* !! */  = lt_.l.gameMode.isDestroying();
                                                                            if (var23_14 != null) break block93;
                                                                            if (v2 /* !! */  != false) return;
                                                                        }
                                                                        v11 = new Object[2];
                                                                        v11[1] = 150.0;
                                                                        v11[0] = var19_12;
                                                                        v2 /* !! */  = this.N.a(v11);
                                                                    }
                                                                }
                                                                if (!v2 /* !! */ ) {
                                                                    return;
                                                                }
                                                                v12 = lt_.l;
                                                                if (var2_2 > 0L && var23_14 == null) {
                                                                    try {
                                                                        if (v12.player.inventoryMenu != lt_.l.player.containerMenu) break block94;
                                                                    }
                                                                    catch (MatchException v13) {
                                                                        throw v13;
                                                                    }
                                                                    catch (MatchException v14) {
                                                                        throw v14;
                                                                    }
                                                                    v12 = lt_.l;
                                                                }
                                                                v15 = v12.gui.screen() instanceof InventoryScreen;
                                                                v16 = var23_14;
                                                                if (var2_2 < 0L) break block103;
                                                                if (v16 == null) {
                                                                    try {
                                                                        if (v15 != 0) break block94;
                                                                    }
                                                                    catch (MatchException v17) {
                                                                        throw v17;
                                                                    }
                                                                    catch (MatchException v18) {
                                                                        throw v18;
                                                                    }
                                                                    v15 = lt_.l.player.isCreative();
                                                                    if (var23_14 != null) break block95;
                                                                    if (v15 == 0) break block96;
                                                                }
                                                                break block104;
                                                            }
                                                            v15 = this.B.a().booleanValue();
                                                        }
                                                        v16 = var23_14;
                                                    }
                                                    if (var2_2 >= 0L) {
                                                        if (v16 == null) {
                                                            try {
                                                                if (v15 == 0) return;
                                                            }
                                                            catch (MatchException v21) {
                                                                throw v21;
                                                            }
                                                            catch (MatchException v22) {
                                                                throw v22;
                                                            }
                                                            v15 = lt_.l.gui.screen() instanceof InventoryScreen;
                                                        }
                                                        v16 = var23_14;
                                                    }
                                                    if (v16 == null) {
                                                        if (v15 == 0) {
                                                            return;
                                                        } else {
                                                            // pseudo: GOTO lbl122
                                                        }
                                                    }
                                                    break block95;
                                                }
                                                v23 = new Object[4];
                                                v23[3] = (int)((char)var6_5);
                                                v23[2] = var5_4;
                                                v23[1] = var4_3;
                                                // pseudo: v23[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$swap$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
                                                v15 = tr_.c(v23);
                                            }
                                            var24_15 /* !! */  = v15;
                                            v24 = new Object[1];
                                            v24[0] = var9_7;
                                            cfr_temp_0 = StringDecryptor.a("\u00fd", (Object)this, (Object)v24, (long)4370655590875723660L, (long)var2_2) - this.D.a(new Object[0]).floatValue();
                                            v25 /* !! */  = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 > 0 ? 1 : -1);
                                            if (var23_14 != null) break block105;
                                            try {
                                                if (v25 /* !! */  > 0) break block97;
                                            }
                                            catch (MatchException v26) {
                                                throw v26;
                                            }
                                            catch (MatchException v27) {
                                                throw v27;
                                            }
                                            v28 = this.C.a();
                                            if (v28) break block98;
                                            v31 /* !! */  = lt_.l.player.getMainHandItem().is(ItemTags.SWORDS);
                                            v32 = var23_14;
                                            if (var2_2 < 0L) break block99;
                                            if (v32 != null) break block100;
                                            if (v31 /* !! */  == 0) break block98;
                                        }
                                        v25 /* !! */  = (reference)-1;
                                    }
                                    var24_15 /* !! */  = v25 /* !! */ ;
                                }
                                v34 = new Object[1];
                                v34[0] = var13_9;
                                v31 /* !! */  = tB.c(v34);
                            }
                            v32 = var23_14;
                        }
                        if (var2_2 <= 0L) break block106;
                        if (v32 != null) break block107;
                        try {
                            if (v31 /* !! */  == 0) break block101;
                        }
                        catch (MatchException v35) {
                            throw v35;
                        }
                        catch (MatchException v36) {
                            throw v36;
                        }
                        v37 = new Object[1];
                        v37[0] = var11_8;
                        if (tB.a(v37) != this) break block101;
                        if (var2_2 <= 0L) return;
                        v39 = new Object[1];
                        v39[0] = var15_10;
                        v40 = tB.b(v39);
                        if (var23_14 != null) return;
                        if (var2_2 <= 0L) return;
                        if (v40 == var24_15 /* !! */ ) break block102;
                        v43 = new Object[2];
                        v43[1] = var21_13;
                        v43[0] = this;
                        tB.i(v43);
                        break block101;
                    }
                    v44 = new Object[5];
                    v44[4] = var24_15 /* !! */ ;
                    v44[3] = var17_11;
                    v44[2] = dN.Silent;
                    v44[1] = 2;
                    v44[0] = this;
                    v40 = (int)tB.f(v44);
                    return;
                }
                v31 /* !! */  = var24_15 /* !! */ ;
            }
            v32 = var23_14;
        }
        if (v32 != null) return;
        try {
            if (v31 /* !! */  == -1) {
                return;
            }
        }
        catch (MatchException v45) {
            throw v45;
        }
        catch (MatchException v46) {
            throw v46;
        }
        v47 = new Object[5];
        v47[4] = var24_15 /* !! */ ;
        v47[3] = var17_11;
        v47[2] = dN.Silent;
        v47[1] = 2;
        v47[0] = this;
        v31 /* !! */  = (int)tB.f(v47);
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.P = false;
        this.Q = -1;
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
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object[] v16 = new Object[0];
        Object v17 = null;
        Object v18 = null;
        Object[] v19 = new Object[0];
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        boolean v22 = false;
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
        Object v48 = null;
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
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_7 = null;
        boolean var11_8 = false;
        Object var12_9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        Object var9_6 = null;
        block128: {
            block127: {
                block124: {
                    block126: {
                        block125: {
                            block130: {
                                block123: {
                                    block122: {
                                        block121: {
                                            block120: {
                                                v0 = var2_2 = lt_.V ^ 84714597174216L;
                                                var4_3 = v0 ^ 36155015900415L;
                                                var6_4 = v0 ^ 43085481204009L;
                                                var8_5 = v__.b();
                                                try {
                                                    if (this.a() != false) return;
                                                }
                                                catch (MatchException v1) {
                                                    throw new RuntimeException(v1);
                                                }
                                                try {
                                                    if (oz_.a) {
                                                        return;
                                                    }
                                                }
                                                catch (MatchException v2) {
                                                    throw new RuntimeException(v2);
                                                }
                                                try {
                                                    try {
                                                        if (this.A.a().booleanValue()) break block120;
                                                    }
                                                    catch (MatchException v3) {
                                                        throw new RuntimeException(v3);
                                                    }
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
                                                    if (lt_.l.player.isUsingItem() != false) return;
                                                }
                                                v7 = lt_.l.gameMode.isDestroying();
                                                try {
                                                    if (v7) {
                                                        return;
                                                    }
                                                }
                                                catch (MatchException v8) {
                                                    throw new RuntimeException(v8);
                                                }
                                            }
                                            try {
                                                try {
                                                    if (this.C.a().booleanValue()) break block121;
                                                }
                                                catch (MatchException v9) {
                                                    throw new RuntimeException(v9);
                                                }
                                            }
                                            catch (MatchException v10) {
                                                try {
                                                    throw new RuntimeException(v10);
                                                }
                                                catch (MatchException v11) {
                                                    throw new RuntimeException(v11);
                                                }
                                            }
                                            {
                                                v12 = lt_.l.player.getMainHandItem().is(ItemTags.SWORDS);
                                            }
                                            if (v12) {
                                                return;
                                            }
                                        }
                                        try {
                                            try {
                                                if (this.Q == -1) break block122;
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
                                            if (lt_.l.player.getMainHandItem().getItem() == Items.TOTEM_OF_UNDYING) break block122;
                                        }
                                        this.Q = lt_.l.player.getInventory().getSelectedSlot();
                                    }
                                    try {
                                        v16 = new Object[2];
                                        v16[1] = this.K.d(new Object[0]) * 50.0;
                                        v16[0] = var6_4;
                                        v17 = this.O.a(v16);
                                    }
                                    catch (MatchException v18) {
                                        throw new RuntimeException(v18);
                                    }
                                    if (!v17) {
                                        return;
                                    }
                                    v19 = new Object[1];
                                    v19[0] = var4_3;
                                    var9_6 = this.a(v19);
                                    try {
                                        if (this.M.a().booleanValue()) break block123;
                                    }
                                    catch (MatchException v20) {
                                        try {
                                            throw new RuntimeException(v20);
                                        }
                                        catch (MatchException v21) {
                                            throw new RuntimeException(v21);
                                        }
                                    }
                                    {
                                        if (lt_.l.player.getOffhandItem().getItem() != Items.TOTEM_OF_UNDYING) break block123;
                                    }
                                    v22 = true;
                                    break block130;
                                }
                                v22 = false;
                            }
                            var10_7 = v22;
                            try {
                                if (lt_.l.player.getMainHandItem().getItem() != Items.TOTEM_OF_UNDYING) break block124;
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
                                        try {
                                            throw new RuntimeException(v25);
                                        }
                                        catch (MatchException v26) {
                                            try {
                                                throw new RuntimeException(v26);
                                            }
                                            catch (MatchException v27) {
                                                try {
                                                    throw new RuntimeException(v27);
                                                }
                                                catch (MatchException v28) {
                                                    throw new RuntimeException(v28);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            {
                                cfr_temp_0 = var9_6 - this.I.a(new Object[0]).floatValue();
                                if ((cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1)) > 0) break block125;
                            }
                            if (var10_7 == false) return;
                        }
                        v29 = this.L.a();
                        try {
                            if (!v29) break block126;
                        }
                        catch (MatchException v30) {
                            try {
                                throw new RuntimeException(v30);
                            }
                            catch (MatchException v31) {
                                try {
                                    throw new RuntimeException(v31);
                                }
                                catch (MatchException v32) {
                                    throw new RuntimeException(v32);
                                }
                            }
                        }
                        {
                            if (this.Q == -1) break block126;
                        }
                        ((KeyBindingAccessor)lt_.l.options.keyHotbarSlots[this.Q]).setClickCount(1);
                        this.Q = -1;
                        this.O.a(new Object[0]);
                        this.K.e(new Object[0]);
                    }
                    this.P = false;
                    return;
                }
                try {
                    if (!(var9_6 > this.I.a(new Object[0]).floatValue())) {
                    }
                    // pseudo: GOTO lbl219
                }
                catch (MatchException v33) {
                    throw new RuntimeException(v33);
                }
                try {
                    try {
                        if (!var10_7) break block127;
                    }
                    catch (MatchException v34) {
                        throw new RuntimeException(v34);
                    }
lbl219:
                    // 2 sources

                    this.Q = -1;
                }
                catch (MatchException v35) {
                    throw new RuntimeException(v35);
                }
            }
            try {
                if (var10_7) {
                    return;
                }
            }
            catch (MatchException v36) {
                throw new RuntimeException(v36);
            }
            var11_8 = false;
            try {
                cfr_temp_1 = (double)this.J.a(new Object[0]).floatValue() - 0.0;
                v37 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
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
                        throw new RuntimeException(v40);
                    }
                }
            }
            {
                if (v37 <= 0) { /* pseudo: GOTO lbl259 */ }
                cfr_temp_2 = var9_6 - this.J.a(new Object[0]).floatValue();
                if ((cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1)) > 0) { /* pseudo: GOTO lbl259 */ }
            }
            var11_8 = true;
            try {
                break block128;
lbl259:
                // 2 sources

                v41 = (cfr_temp_3 = var9_6 - this.I.a(new Object[0]).floatValue()) == 0.0f ? 0 : (cfr_temp_3 < 0.0f ? -1 : 1);
            }
            catch (MatchException v42) {
                throw new RuntimeException(v42);
            }
            try {
                try {
                    if (v41 > 0) { /* pseudo: GOTO lbl286 */ }
                }
                catch (MatchException v43) {
                    throw new RuntimeException(v43);
                }
            }
            catch (MatchException v44) {
                try {
                    throw new RuntimeException(v44);
                }
                catch (MatchException v45) {
                    throw new RuntimeException(v45);
                }
            }
            {
                if (this.P) { /* pseudo: GOTO lbl286 */ }
            }
            var11_8 = true;
            try {
                break block128;
lbl286:
                // 2 sources

                v46 = (cfr_temp_4 = var9_6 - this.I.a(new Object[0]).floatValue()) == 0.0f ? 0 : (cfr_temp_4 > 0.0f ? 1 : -1);
            }
            catch (MatchException v47) {
                throw new RuntimeException(v47);
            }
            try {
                try {
                    if (v46 <= 0) break block128;
                }
                catch (MatchException v48) {
                    throw new RuntimeException(v48);
                }
            }
            catch (MatchException v49) {
                try {
                    throw new RuntimeException(v49);
                }
                catch (MatchException v50) {
                    try {
                        throw new RuntimeException(v50);
                    }
                    catch (MatchException v51) {
                        throw new RuntimeException(v51);
                    }
                }
            }
            {
                v52 = this.P;
                if (!v52) break block128;
            }
            this.P = false;
        }
        try {
            if (!var11_8) {
                return;
            }
        }
        catch (MatchException v53) {
            throw new RuntimeException(v53);
        }
        var12_9 = 0;
        while (var12_9 < 9) {
            block129: {
                try {
                    if (lt_.l.player.getInventory().getItem(var12_9).getItem() == Items.TOTEM_OF_UNDYING) {
                    }
                    // pseudo: GOTO lbl357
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
                            throw new RuntimeException(v56);
                        }
                    }
                }
                {
                    v57 = this;
                    if (!v57.L.a().booleanValue()) break block129;
                }
                this.Q = lt_.l.player.getInventory().getSelectedSlot();
            }
            ((KeyBindingAccessor)lt_.l.options.keyHotbarSlots[var12_9]).setClickCount(1);
            this.P = true;
            this.O.a(new Object[0]);
            try {
                this.K.e(new Object[0]);
                return;
lbl357:
                // 1 sources

                ++var12_9;
            }
            catch (MatchException v58) {
                throw new RuntimeException(v58);
            }
        }
    }

    public void d(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        float f5 = ((Float)objectArray[1]).floatValue();
        float f10 = ((Float)objectArray[2]).floatValue();
        float f11 = ((Float)objectArray[3]).floatValue();
        this.R = f;
        this.S = f5;
        this.T = f10;
        this.U = f11;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    private void a(gS gS2) {
        long l;
        long l10;
        block5: {
            long l11;
            long l12 = l11 = V ^ 0x24D249453528L;
            l10 = l12 ^ 0x43EB9732216FL;
            long l13 = l12 ^ 0x7605B40841CEL;
            l = l12 ^ 0x7EF147DCE448L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l13;
                if (tB.a(objectArray) != x) return;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (!lt_.l.gui.hud.isHidden()) break block5;
            return;
        }
        qj_.c(new Object[0]);
        qv_ qv_2 = this.z.a(new Object[0]);
        Object[] objectArray = new Object[7];
        objectArray[6] = Float.valueOf(qv_2.c);
        objectArray[5] = qv_2.b;
        objectArray[4] = (double)this.U;
        objectArray[3] = l;
        objectArray[2] = (double)this.T;
        objectArray[1] = (double)this.S;
        objectArray[0] = (double)this.R;
        qj_.j(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        qj_.d(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private static /* synthetic */ boolean lambda$swap$0(ItemStack itemStack) {
        boolean bl;
        long l = V ^ 0x41B1989CE3C8L;
        try {
            bl = itemStack.getItem() == Items.TOTEM_OF_UNDYING;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    static {
        V = 129687244948612L;
        Y = new HashMap(13);
        x = new lt_();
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

