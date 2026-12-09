/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.PostPlayerTickEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.a__;
import dev.boze.client.b8;
import dev.boze.client.bP;
import dev.boze.client.bQ;
import dev.boze.client.bR;
import dev.boze.client.bS;
import dev.boze.client.dN;
import dev.boze.client.f3;
import dev.boze.client.f7;
import dev.boze.client.f8;
import dev.boze.client.gE;
import dev.boze.client.gH;
import dev.boze.client.gq_;
import dev.boze.client.lc_;
import dev.boze.client.lg_;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.r1;
import dev.boze.client.r2;
import dev.boze.client.rE;
import dev.boze.client.rv_;
import dev.boze.client.sL;
import dev.boze.client.tB;
import dev.boze.client.tP;
import dev.boze.client.tr_;
import dev.boze.client.ts_;
import dev.boze.client.tt_;
import dev.boze.client.tv_;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.ShearsItem;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.RedStoneOreBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec2;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class mq_
extends Module {
    public static final mq_ x;
    private final ModeOption y;
    private final BooleanOption z;
    private final BooleanOption A;
    private final rE B;
    private final ModeOption C;
    private final BooleanOption D;
    private final ModeOption E;
    private final ModeOption F;
    private final ModeOption G;
    private final ModeOption H;
    private final BooleanOption I;
    private final ModeOption J;
    private final BooleanOption K;
    private final BooleanOption L;
    private final BooleanOption M;
    private final IntOption N;
    private final BooleanOption O;
    private final IntOption P;
    private final ModeOption Q;
    private final BooleanOption R;
    private final rv_ S;
    private final rv_ T;
    private final rv_ U;
    private final DoubleOption V;
    public int W;
    private int X;
    private int Y;
    private int Z;
    private final Timer aa;
    private final Timer ab;
    private final Timer ac;
    private final Timer ad;
    private final Timer ae;
    private boolean af;
    private Vec2 ag;
    private double ah;
    private boolean ai;
    private boolean aj;
    private boolean ak;
    private boolean al;
    private boolean am;
    private boolean an;
    private static final long bb;
    private static final Map fb;
    private static final long mb;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a() {
        boolean bl;
        long l = bb ^ 0x7BAECBAED86CL;
        long l10 = l ^ 0x3F01E652CE4L;
        String string = b8.b();
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            bl = lc_.x.b(objectArray);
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
            if (bl) return true;
            if (this.y.a() != bQ.Ghost) return false;
        }
        return true;
    }

    private boolean b() {
        boolean bl;
        block3: {
            block2: {
                long l = bb ^ 0x4A55BC92E5B8L;
                String string = b8.b();
                try {
                    if (this.a()) break block2;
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
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = bb ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)8051236075439795604L, (long)l);
        Enum enum_ = this.Q.a();
        bP bP2 = bP.Auto;
        if (callSite != null) {
            try {
                if (enum_ == bP2) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            enum_ = this.Q.a();
            bP2 = bP.Silent;
        }
        if (enum_ == bP2) return true;
        return false;
    }

    public mq_() {
        long l;
        long l10 = l = bb ^ 0x5F67D8B68FBAL;
        long l11 = l10 ^ 0x57FB1220EB1CL;
        long l12 = l10 ^ 0x389F6F91C9D0L;
        long l13 = l10 ^ 0x486B629887EFL;
        long l14 = l10 ^ 0x2C7251F6C153L;
        long l15 = l10 ^ 0x7BEB8B124CBCL;
        long l16 = l10 ^ 0x7741DF75EAB1L;
        int n = (int)(l16 >>> 48);
        int n10 = (int)(l16 << 16 >>> 48);
        int n11 = (int)(l16 << 32 >>> 32);
        long l17 = l10 ^ 0x7C1C59A6B00AL;
        long l18 = l10 ^ 0xA2E40AB5CFFL;
        long l19 = l10 ^ 0x211C98555DF2L;
        int n12 = (int)(l19 >>> 32);
        int n13 = (int)(l19 << 32 >>> 48);
        int n14 = (int)(l19 << 48 >>> 48);
        super("AutoTool", "Automatically swaps to the best tool or weapon when you mine or attack", ModuleCategory.Misc, l18);
        this.y = new ModeOption("Mode", bQ.Anarchy, "Mode for AutoTool", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = bb ^ 0x279586A3FDA1L;
                    long l10 = l ^ 0x5FCB53680929L;
                    String string = b8.b();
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
        this.z = new BooleanOption("MultiTask", false, "Place while already using items", this::b);
        this.A = new BooleanOption("SwapBack", false, "Swap back to previous item after breaking block\nOnly applies to block mining, not attacks\n", this::a);
        this.B = new rE("SwapDelay", new int[]{1, 3}, 0, 20, 1, "Min delay in ticks between swaps", this::a);
        this.C = new ModeOption("Swap", dN.Normal, "Mode for swapping items\nHot-bar only modes:\n - Normal: Vanilla swap\n - Silent: Instantaneously swap to tool and back\nWhole inventory modes (you don't need to keep the tool in your hot-bar):\n - Alt: Alternative silent swap mode, may work where mode silent is patched\nNote: Whole inventory modes may not work on some servers\n", this::b);
        this.D = new BooleanOption("Tool", true, "Automatically equip the best tool when you mine");
        this.E = new ModeOption("Prefer", bR.Both, "Preferred tool", l12, (Option)this.D);
        this.F = new ModeOption("PreferOres", bR.Fortune, "Preferred tool for ores", l12, (Option)this.D);
        this.G = new ModeOption("PreferGlowStone", bR.SilkTouch, "Preferred tool for glowstone", l12, (Option)this.D);
        this.H = new ModeOption("EChests", bR.Fortune, "Preferred tool for e-chests", l12, (Option)this.D);
        this.I = new BooleanOption("Weapon", true, "Automatically equip the best weapon when you attack");
        this.J = new ModeOption("WeaponPrefer", bS.Sword, "Preferred weapon\nFalls back to the best other weapon if none of this type is in your hotbar\n", this.I::a);
        this.K = new BooleanOption("OnlyWhileSneaking", false, "Only swap while sneaking");
        this.L = new BooleanOption("Preserve", false, "Don't equip tools or weapons if they're about to break");
        this.M = new BooleanOption("ToolSaver", false, "Move worn out tools out of your hotbar into your inventory\nPreserve stops you swapping to them, this gets them out of the way\n");
        this.N = new IntOption(n12, (short)n13, "MinDurability", 5, (char)n14, 1, 100, 1, "Durability percentage a hotbar tool must drop below before it is moved out\n", this.M);
        this.O = new BooleanOption("Replace", true, l13, "Pull a fresh tool of the same kind into the slot instead of leaving it empty\n", (Option)this.M);
        this.P = new IntOption("Interval", 2, 0, 20, 1, "Ticks between moves", this::b, this.M, l11);
        this.Q = new ModeOption(l14, "Inventory", bP.Await, "How to handle inventory\n - Await: Wait for inventory to be open\n - Auto: Automatically open and close inventory\n - Silent: Auto, but hides inventory screen\n", this::a, this.M);
        this.R = new BooleanOption("KeepMovement", false, "Keep movement while the inventory is open\nSlightly increases chances of getting detected\n", l17, () -> {
            boolean bl;
            long l = bb ^ 0x670F99C8E2E2L;
            long l10 = l ^ 0x271A611C8A68L;
            String string = b8.b();
            try {
                bl = this.a();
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
                if (!bl) return false;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            try {
                if (!this.c(objectArray)) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, this.M);
        this.S = new rv_("OpenDelay", new double[]{0.1, 0.3}, 0.0, (char)n, 1.0, 0.01, "Delay in seconds before opening inventory", (char)n10, () -> {
            boolean bl;
            long l = bb ^ 0xA6F3AD0FD41L;
            long l10 = l ^ 0x4A7AC20495CBL;
            String string = b8.b();
            try {
                bl = this.a();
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
                if (!bl) return false;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            try {
                if (!this.c(objectArray)) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, this.M, n11);
        this.T = new rv_("MoveDelay", new double[]{0.2, 0.4}, 0.0, (char)n, 1.0, 0.01, "Delay in seconds between moves", (char)n10, this::a, this.M, n11);
        this.U = new rv_("CloseDelay", new double[]{0.15, 0.3}, 0.0, (char)n, 1.0, 0.01, "Delay in seconds before closing inventory", (char)n10, () -> {
            boolean bl;
            long l = bb ^ 0x62BC46D713A9L;
            long l10 = l ^ 0x22A9BE037B23L;
            String string = b8.b();
            try {
                bl = this.a();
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
                if (!bl) return false;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            try {
                if (!this.c(objectArray)) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, this.M, n11);
        this.V = new DoubleOption("RandomDelay", 0.25, 0.0, 1.0, 0.01, "Extra random delay, scaled by mouse delta between the two slots\n", this::a, this.M, l15);
        this.W = -1;
        this.X = -1;
        this.Y = -1;
        this.Z = -1;
        this.aa = new Timer();
        this.ab = new Timer();
        this.ac = new Timer();
        this.ad = new Timer();
        this.ae = new Timer();
        this.af = false;
        this.ag = null;
        this.ah = 0.0;
        this.p = true;
        this.q = true;
    }

    @Override
    public void l() {
        this.Y = -1;
        this.W = -1;
        this.X = -1;
        this.Z = -1;
        this.ag = null;
        this.af = false;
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
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object[] v19 = new Object[0];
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
        Object[] v43 = new Object[0];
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
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_9 = null;
        Object var11_8 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        Object var9_6 = null;
        Object var9_7 = null;
        block109: {
            block108: {
                block107: {
                    block103: {
                        block106: {
                            block104: {
                                block105: {
                                    block102: {
                                        v0 = var2_2 = mq_.bb ^ 104806081162570L;
                                        var4_3 = v0 ^ 107804887460262L;
                                        var6_4 = v0 ^ 95446044897625L;
                                        var8_5 = b8.b();
                                        try {
                                            if (this.b()) {
                                                return;
                                            }
                                        }
                                        catch (MatchException v1) {
                                            throw new RuntimeException(v1);
                                        }
                                        try {
                                            try {
                                                if (!this.K.a().booleanValue()) break block102;
                                            }
                                            catch (MatchException v2) {
                                                throw new RuntimeException(v2);
                                            }
                                        }
                                        catch (MatchException v3) {
                                            try {
                                                throw new RuntimeException(v3);
                                            }
                                            catch (MatchException v4) {
                                                throw new RuntimeException(v4);
                                            }
                                        }
                                        {
                                            // pseudo: if (mq_.l.player.isShiftKeyDown()) goto lbl37
                                        }
lbl36:
                                        // 1 sources

                                        return;
                                    }
                                    v5 = new Object[2];
                                    v5[1] = (double)(this.B.f(new Object[0]) * 50);
                                    v5[0] = var4_3;
                                    try {
                                        if (!this.aa.a(v5)) {
                                            return;
                                        }
                                    }
                                    catch (MatchException v6) {
                                        throw new RuntimeException(v6);
                                    }
                                    try {
                                        try {
                                            if (!this.D.a().booleanValue()) break block103;
                                        }
                                        catch (MatchException v7) {
                                            throw new RuntimeException(v7);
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
                                    {
                                        v10 = mq_.l.gameMode.isDestroying();
                                    }
                                    if (!v10) { /* pseudo: GOTO lbl180 */ }
                                    var9_6 = ((ClientPlayerInteractionManagerAccessor)mq_.l.gameMode).getDestroyBlockPos();
                                    try {
                                        try {
                                            if (var9_6 == null) break block104;
                                        }
                                        catch (MatchException v11) {
                                            throw new RuntimeException(v11);
                                        }
                                        this.ab.a(new Object[0]);
                                    }
                                    catch (MatchException v12) {
                                        throw new RuntimeException(v12);
                                    }
                                    try {
                                        v13 = this.X;
                                        v14 = -1;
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
                                    {
                                        if (v13 != v14) break block104;
                                        v18 = this.Z;
                                    }
                                    try {
                                        if (v18 != -1) break block104;
                                        var11_8 = var9_6;
                                        v19 = new Object[3];
                                        v19[2] = dN.Normal;
                                        // pseudo: v19[1] = (Function<ItemStack, Float>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$handleHotbar$0(net.minecraft.core.BlockPos net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Ljava/lang/Float;)((BlockPos)var11_8);
                                        v19[0] = var6_4;
                                        v20 = tr_.h(v19);
                                    }
                                    catch (MatchException v21) {
                                        throw new RuntimeException(v21);
                                    }
                                    var10_9 = v20;
                                    try {
                                        v22 = var10_9;
                                        v23 = mq_.l.player.getInventory().getSelectedSlot();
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
                                                throw new RuntimeException(v26);
                                            }
                                        }
                                    }
                                    {
                                        if (v22 == v23) break block104;
                                        v27 = var10_9;
                                    }
                                    try {
                                        if (v27 == -1) break block104;
                                        v28 = this.A.a();
                                    }
                                    catch (MatchException v29) {
                                        throw new RuntimeException(v29);
                                    }
                                    try {
                                        try {
                                            if (!v28) break block105;
                                        }
                                        catch (MatchException v30) {
                                            throw new RuntimeException(v30);
                                        }
                                    }
                                    catch (MatchException v31) {
                                        try {
                                            throw new RuntimeException(v31);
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
                                    {
                                        if (this.Y != -1) break block105;
                                    }
                                    this.Y = mq_.l.player.getInventory().getSelectedSlot();
                                }
                                ((KeyBindingAccessor)mq_.l.options.keyHotbarSlots[var10_9]).setClickCount(1);
                                this.B.g(new Object[0]);
                            }
                            try {
                                break block103;
lbl180:
                                // 1 sources

                                v34 = this.Y;
                            }
                            catch (MatchException v35) {
                                throw new RuntimeException(v35);
                            }
                            try {
                                try {
                                    if (v34 == -1) break block103;
                                }
                                catch (MatchException v36) {
                                    throw new RuntimeException(v36);
                                }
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
                                                throw new RuntimeException(v41);
                                            }
                                        }
                                    }
                                }
                            }
                            {
                                v42 = mq_.l.options.keyAttack.isDown();
                                if (!v42) break block106;
                            }
                            v43 = new Object[2];
                            v43[1] = 1000.0;
                            v43[0] = var4_3;
                            v44 = this.ab.a(v43);
                            if (!v44) break block103;
                        }
                        ((KeyBindingAccessor)mq_.l.options.keyHotbarSlots[this.Y]).setClickCount(1);
                        this.B.g(new Object[0]);
                        this.Y = -1;
                    }
                    try {
                        try {
                            if (this.I.a() == false) return;
                        }
                        catch (MatchException v45) {
                            throw new RuntimeException(v45);
                        }
                        v46 = this.Z;
                    }
                    catch (MatchException v47) {
                        throw new RuntimeException(v47);
                    }
                    try {
                        v48 = -1;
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
                        if (v46 == v48) return;
                        v52 = this.W;
                    }
                    try {
                        if (v52 != -1) break block107;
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
                                throw new RuntimeException(v55);
                            }
                        }
                    }
                    {
                        if (this.X == -1) break block108;
                    }
                }
                this.Z = -1;
                return;
            }
            var9_7 = mq_.l.player.getInventory().getSelectedSlot();
            try {
                v56 = this;
            }
            catch (MatchException v57) {
                try {
                    throw new RuntimeException(v57);
                }
                catch (MatchException v58) {
                    throw new RuntimeException(v58);
                }
            }
            {
                if (v56.Z == var9_7) break block109;
            }
            ((KeyBindingAccessor)mq_.l.options.keyHotbarSlots[this.Z]).setClickCount(1);
            this.B.g(new Object[0]);
        }
        this.Z = -1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gq_ var1_1) {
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
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object[] v23 = new Object[0];
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object[] v31 = new Object[0];
        Object v4 = null;
        Object v5 = null;
        Object[] v6 = new Object[0];
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_6 = null;
        Object var11_8 = null;
        Object var12_7 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block56: {
            block54: {
                v0 = var2_2 = mq_.bb ^ 45210387626465L;
                var4_3 = v0 ^ 103531467933598L;
                var6_4 = v0 ^ 23892636456632L;
                var8_5 = v0 ^ 35745129375218L;
                var10_6 = b8.b();
                try {
                    if (!this.D.a().booleanValue()) {
                        return;
                    }
                }
                catch (MatchException v1) {
                    throw new RuntimeException(v1);
                }
                try {
                    if (this.a()) {
                        return;
                    }
                }
                catch (MatchException v2) {
                    throw new RuntimeException(v2);
                }
                try {
                    try {
                        if (!this.K.a().booleanValue()) break block54;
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
                        throw new RuntimeException(v5);
                    }
                }
                {
                    // pseudo: if (mq_.l.player.isShiftKeyDown()) goto lbl44
                }
lbl43:
                // 1 sources

                return;
            }
            v6 = new Object[2];
            v6[1] = var4_3;
            v6[0] = (boolean)this.z.a();
            try {
                if (lc_.a(v6)) {
                    return;
                }
            }
            catch (MatchException v7) {
                throw new RuntimeException(v7);
            }
            try {
                try {
                    if (this.X != -1) {
                        return;
                    }
                }
                catch (MatchException v8) {
                    throw new RuntimeException(v8);
                }
            }
            catch (MatchException v9) {
                throw new RuntimeException(v9);
            }
            var12_7 = var1_1;
            v10 = new Object[3];
            v10[2] = (dN)this.C.a();
            // pseudo: v10[1] = (Function<ItemStack, Float>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$onMinePre$0(dev.boze.client.gq_ net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Ljava/lang/Float;)((gq_)var12_7);
            v10[0] = var8_5;
            var11_8 = tr_.h(v10);
            try {
                v11 = var11_8;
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
                if (v11 == v12) break block56;
            }
            this.ab.a(new Object[0]);
        }
        try {
            try {
                if (var11_8 == mq_.l.player.getInventory().getSelectedSlot()) return;
            }
            catch (MatchException v15) {
                throw new RuntimeException(v15);
            }
            v16 = var11_8;
            v17 = -1;
        }
        catch (MatchException v18) {
            throw new RuntimeException(v18);
        }
        try {
            try {
                if (v16 == v17) return;
            }
            catch (MatchException v19) {
                throw new RuntimeException(v19);
            }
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
            v22 = var11_8;
        }
        try {
            if (v22 != this.W) {
                v23 = new Object[5];
                v23[4] = var11_8;
                v23[3] = var6_4;
                v23[2] = (dN)this.C.a();
                v23[1] = 121;
                v23[0] = this;
                tB.f(v23);
            }
            // pseudo: GOTO lbl_1000
        }
        catch (MatchException v24) {
            throw new RuntimeException(v24);
        }
        try {
            v25 = this;
        }
        catch (MatchException v26) {
            try {
                throw new RuntimeException(v26);
            }
            catch (MatchException v27) {
                throw new RuntimeException(v27);
            }
        }
        {
            if (v25.C.a() == dN.Normal) return;
        }
        try {
            this.W = var11_8;
            return;
        }
        catch (MatchException v28) {
            try {
                throw new RuntimeException(v28);
            }
            catch (MatchException v29) {
                try {
                    throw new RuntimeException(v29);
                }
                catch (MatchException v30) {
                    throw new RuntimeException(v30);
                }
            }
        }
lbl_1000:
        // 1 sources

        {
            if (this.C.a() == dN.Normal) return;
        }
        v31 = new Object[5];
        v31[4] = var11_8;
        v31[3] = var6_4;
        v31[2] = (dN)this.C.a();
        v31[1] = 121;
        v31[0] = this;
        tB.f(v31);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gH gH2) {
        mq_ mq_2;
        mq_ mq_3;
        int n;
        long l;
        long l10 = l = bb ^ 0x6715CAC49C84L;
        long l11 = l10 ^ 0x1A2FEACDC8E9L;
        long l12 = l10 ^ 0x5A4B93FDD868L;
        long l13 = l10 ^ 0x5FE24C23A533L;
        String string = b8.b();
        try {
            Object[] objectArray = new Object[2];
            objectArray[1] = l11;
            objectArray[0] = a__.Sequential;
            if (gH2.a(objectArray)) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (!this.D.a().booleanValue()) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (this.a()) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            try {
                if (mq_.l.gameMode.isDestroying()) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            n = this.W;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            try {
                if (n == -1) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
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
            mq_3 = this;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = 50.0;
        objectArray[0] = l12;
        try {
            if (!mq_3.ab.a(objectArray)) return;
            this.W = -1;
            mq_2 = this;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l13;
        objectArray2[0] = mq_2;
        tB.i(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(f8 var1_1) {
        long v0 = 0L;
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
        Object[] v23 = new Object[0];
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
        Object[] v34 = new Object[0];
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object[] v8 = new Object[0];
        Object v9 = null;
        Object var10_6 = null;
        Object var11_9 = null;
        Object var12_7 = null;
        Object var12_8 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block78: {
            block77: {
                block75: {
                    block76: {
                        block73: {
                            v0 = var2_2 = mq_.bb ^ 75333239127837L;
                            var4_3 = v0 ^ 138444568593783L;
                            var6_4 = v0 ^ 84022326376086L;
                            var8_5 = v0 ^ 132110240632900L;
                            var10_6 = b8.b();
                            try {
                                if (!this.I.a().booleanValue()) {
                                    return;
                                }
                            }
                            catch (MatchException v1) {
                                throw new RuntimeException(v1);
                            }
                            try {
                                try {
                                    if (!this.K.a().booleanValue()) break block73;
                                }
                                catch (MatchException v2) {
                                    throw new RuntimeException(v2);
                                }
                            }
                            catch (MatchException v3) {
                                try {
                                    throw new RuntimeException(v3);
                                }
                                catch (MatchException v4) {
                                    throw new RuntimeException(v4);
                                }
                            }
                            {
                                // pseudo: if (mq_.l.player.isShiftKeyDown()) goto lbl36
                            }
lbl35:
                            // 1 sources

                            return;
                        }
                        var12_7 = var1_1.c;
                        try {
                            v5 = var12_7;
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
                            if (v5 instanceof LivingEntity == false) return;
                        }
                        var11_9 = (LivingEntity)var12_7;
                        try {
                            v8 = new Object[2];
                            v8[1] = var4_3;
                            v8[0] = var1_1.c;
                            if (StringDecryptor.a("r", (Object)v8, (long)2968406466314493332L, (long)var2_2) != false) {
                                return;
                            }
                        }
                        catch (MatchException v9) {
                            throw new RuntimeException(v9);
                        }
                        try {
                            try {
                                if (this.X != -1) {
                                    return;
                                }
                            }
                            catch (MatchException v10) {
                                throw new RuntimeException(v10);
                            }
                        }
                        catch (MatchException v11) {
                            throw new RuntimeException(v11);
                        }
                        try {
                            try {
                                if (!this.D.a().booleanValue()) break block75;
                            }
                            catch (MatchException v12) {
                                throw new RuntimeException(v12);
                            }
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
                            v18 = this.a();
                            if (!v18) break block76;
                        }
                        if (mq_.l.gameMode.isDestroying() != false) return;
                        try {
                            try {
                                if (this.Y != -1) {
                                    return;
                                }
                                break block75;
                            }
                            catch (MatchException v19) {
                                throw new RuntimeException(v19);
                            }
                        }
                        catch (MatchException v20) {
                            throw new RuntimeException(v20);
                        }
                    }
                    try {
                        try {
                            if (this.W != -1) {
                                return;
                            }
                        }
                        catch (MatchException v21) {
                            throw new RuntimeException(v21);
                        }
                    }
                    catch (MatchException v22) {
                        throw new RuntimeException(v22);
                    }
                }
                v23 = new Object[2];
                v23[1] = var6_4;
                v23[0] = var11_9;
                var12_8 = this.d(v23);
                try {
                    v24 = var12_8;
                }
                catch (MatchException v25) {
                    try {
                        throw new RuntimeException(v25);
                    }
                    catch (MatchException v26) {
                        throw new RuntimeException(v26);
                    }
                }
                {
                    if (v24 != -1) break block77;
                    return;
                }
            }
            try {
                try {
                    if (!this.a()) { /* pseudo: GOTO lbl186 */ }
                }
                catch (MatchException v27) {
                    throw new RuntimeException(v27);
                }
            }
            catch (MatchException v28) {
                try {
                    throw new RuntimeException(v28);
                }
                catch (MatchException v29) {
                    throw new RuntimeException(v29);
                }
            }
            {
                if (mq_.l.player.getInventory().getSelectedSlot() != var12_8) break block78;
                return;
            }
        }
        try {
            this.Z = var12_8;
            return;
lbl186:
            // 1 sources

            v30 = mq_.l.player.getInventory().getSelectedSlot();
        }
        catch (MatchException v31) {
            throw new RuntimeException(v31);
        }
        try {
            try {
                if (v30 == var12_8) {
                    return;
                }
            }
            catch (MatchException v32) {
                throw new RuntimeException(v32);
            }
        }
        catch (MatchException v33) {
            throw new RuntimeException(v33);
        }
        try {
            v34 = new Object[5];
            v34[4] = var12_8;
            v34[3] = var8_5;
            v34[2] = (dN)this.C.a();
            v34[1] = 122;
            v34[0] = this;
            v35 = tB.f(v34);
        }
        catch (MatchException v36) {
            throw new RuntimeException(v36);
        }
        try {
            if (v35 == false) return;
            v37 = this;
            v38 = var12_8;
        }
        catch (MatchException v39) {
            throw new RuntimeException(v39);
        }
        v37.X = v38;
    }

    @EventHandler
    private void a(f7 f72) {
        int n;
        long l;
        block10: {
            block9: {
                long l10 = bb ^ 0x5AEE6D8DA550L;
                l = l10 ^ 0x6219EB6A9CE7L;
                String string = b8.b();
                try {
                    if (this.I.a().booleanValue()) break block9;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                return;
            }
            try {
                if (!this.a()) break block10;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return;
        }
        try {
            n = this.X;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (n == -1) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = this;
        tB.i(objectArray);
        this.X = -1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(PostPlayerTickEvent postPlayerTickEvent) {
        boolean bl;
        int n;
        int n10;
        long l;
        long l10;
        block31: {
            int n11;
            long l11;
            block30: {
                int n12;
                boolean bl2;
                long l12;
                long l13 = l12 = bb ^ 0x53D777ECB075L;
                long l14 = l13 ^ 0x2D14BDC46EE4L;
                long l15 = l13 ^ 0x17441B554F72L;
                l11 = l13 ^ 0x1A8005E160AEL;
                l10 = l13 ^ 0x297ABA9217F2L;
                l = l13 ^ 0x2C64189735FAL;
                long l16 = l13 ^ 0x6E892ED5F499L;
                String string = b8.b();
                try {
                    bl2 = this.M.a();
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
                    if (!bl2) return;
                }
                boolean bl3 = this.a();
                try {
                    if (bl3) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l14;
                try {
                    if (!r1.a(objectArray)) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = (double)((long)this.P.a(new Object[0]).intValue() * mb);
                objectArray2[0] = l16;
                try {
                    if (!this.ad.a(objectArray2)) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l15;
                n10 = this.a(objectArray3);
                try {
                    n12 = n10;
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
                    if (n12 != -1) break block30;
                    return;
                }
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l11;
            objectArray[0] = mq_.l.player.getInventory().getItem(n10);
            n = this.b(objectArray);
            try {
                n11 = n;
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
                if (n11 != -1) break block31;
                return;
            }
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = n10;
        objectArray[1] = l;
        objectArray[0] = n;
        this.c(objectArray);
        this.ad.a(new Object[0]);
        try {
            try {
                if (lg_.x.M.a() == false) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l10;
            bl = ts_.a(objectArray4);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (bl) return;
            mq_.l.player.connection.send(new ServerboundContainerClosePacket(0));
            return;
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
    private void a(f3 var1_1) {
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
        Object[] v18 = new Object[0];
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object[] v25 = new Object[0];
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
        Object[] v36 = new Object[0];
        Object v37 = null;
        Object v38 = null;
        Object[] v39 = new Object[0];
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object v42 = null;
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        Object[] v48 = new Object[0];
        Object[] v49 = new Object[0];
        Object[] v5 = new Object[0];
        Object v50 = null;
        Object v51 = null;
        Object[] v52 = new Object[0];
        Object v53 = null;
        Object v54 = null;
        Object v55 = null;
        Object v56 = null;
        Object[] v57 = new Object[0];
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
        Object[] v67 = new Object[0];
        Object[] v68 = new Object[0];
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        long var20_11 = 0L;
        Object var22_12 = null;
        Object var23_13 = null;
        Object var24_14 = null;
        Object var25_15 = null;
        Object var26_16 = null;
        Object var28_17 = null;
        Object var29_18 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block102: {
            block101: {
                block100: {
                    block99: {
                        block103: {
                            block98: {
                                block97: {
                                    v0 = var2_2 = mq_.bb ^ 120352805449016L;
                                    var4_3 = v0 ^ 2373683426690L;
                                    var6_4 = v0 ^ 21672809706409L;
                                    var8_5 = v0 ^ 46071016231487L;
                                    var10_6 = v0 ^ 39731135692259L;
                                    var12_7 = v0 ^ 101396326532119L;
                                    var14_8 = v0 ^ 20644788758711L;
                                    var16_9 = v0 ^ 12378961349034L;
                                    var18_10 = v0 ^ 49891059631538L;
                                    var20_11 = v0 ^ 88147946777044L;
                                    var22_12 = b8.b();
                                    try {
                                        v1 = this.M.a();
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
                                        if (v1 == false) return;
                                    }
                                    try {
                                        if (!this.a()) {
                                            return;
                                        }
                                    }
                                    catch (MatchException v4) {
                                        throw new RuntimeException(v4);
                                    }
                                    v5 = new Object[1];
                                    v5[0] = var6_4;
                                    try {
                                        try {
                                            if (r1.a(v5) == false) return;
                                        }
                                        catch (MatchException v6) {
                                            throw new RuntimeException(v6);
                                        }
                                        v7 = var1_1.a(new Object[0]);
                                    }
                                    catch (MatchException v8) {
                                        throw new RuntimeException(v8);
                                    }
                                    if (v7) {
                                        return;
                                    }
                                    try {
                                        v9 = mq_.l;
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
                                        if (v9.gameMode != null) break block97;
                                        return;
                                    }
                                }
                                try {
                                    if (mq_.l.gui.screen() instanceof LevelLoadingScreen) {
                                        return;
                                    }
                                }
                                catch (MatchException v12) {
                                    throw new RuntimeException(v12);
                                }
                                v13 = new Object[1];
                                v13[0] = var8_5;
                                var23_13 = this.a(v13);
                                try {
                                    v14 = var23_13;
                                }
                                catch (MatchException v15) {
                                    try {
                                        throw new RuntimeException(v15);
                                    }
                                    catch (MatchException v16) {
                                        throw new RuntimeException(v16);
                                    }
                                }
                                {
                                    if (v14 != -1) break block98;
                                }
                                v17 = -1;
                                break block103;
                            }
                            v18 = new Object[2];
                            v18[1] = var10_6;
                            v18[0] = mq_.l.player.getInventory().getItem(var23_13);
                            v17 = this.b(v18);
                        }
                        var24_14 = v17;
                        try {
                            v19 = var24_14;
                        }
                        catch (MatchException v20) {
                            try {
                                throw new RuntimeException(v20);
                            }
                            catch (MatchException v21) {
                                try {
                                    throw new RuntimeException(v21);
                                }
                                catch (MatchException v22) {
                                    try {
                                        throw new RuntimeException(v22);
                                    }
                                    catch (MatchException v23) {
                                        throw new RuntimeException(v23);
                                    }
                                }
                            }
                        }
                        {
                            if (v19 != -1) break block99;
                            v24 = mq_.l.gui.screen() instanceof InventoryScreen;
                        }
                        if (!v24) { /* pseudo: GOTO lbl214 */ }
                        v25 = new Object[1];
                        v25[0] = var18_10;
                        try {
                            try {
                                if (this.c(v25) == false) return;
                            }
                            catch (MatchException v26) {
                                throw new RuntimeException(v26);
                            }
                            v27 = this.af;
                        }
                        catch (MatchException v28) {
                            throw new RuntimeException(v28);
                        }
                        try {
                            try {
                                if (v27 == false) return;
                            }
                            catch (MatchException v29) {
                                throw new RuntimeException(v29);
                            }
                            v30 = mq_.l.player.containerMenu.getCarried().isEmpty();
                        }
                        catch (MatchException v31) {
                            throw new RuntimeException(v31);
                        }
                        try {
                            try {
                                if (v30 == false) return;
                            }
                            catch (MatchException v32) {
                                throw new RuntimeException(v32);
                            }
                        }
                        catch (MatchException v33) {
                            try {
                                throw new RuntimeException(v33);
                            }
                            catch (MatchException v34) {
                                throw new RuntimeException(v34);
                            }
                        }
                        {
                            v35 = this.ae;
                        }
                        v36 = new Object[2];
                        v36[1] = this.U.d(new Object[0]) * 1000.0;
                        v36[0] = var20_11;
                        try {
                            if (v35.a(v36) == false) return;
                            mq_.l.player.closeContainer();
                            this.U.e(new Object[0]);
                            v37 = this.ae;
                        }
                        catch (MatchException v38) {
                            throw new RuntimeException(v38);
                        }
                        try {
                            v37.a(new Object[0]);
                            this.af = false;
                            v39 = new Object[1];
                            v39[0] = var4_3;
                            this.b(v39);
                            return;
lbl214:
                            // 1 sources

                            this.ac.a(new Object[0]);
                            return;
                        }
                        catch (MatchException v40) {
                            throw new RuntimeException(v40);
                        }
                    }
                    try {
                        try {
                            if (mq_.l.gui.screen() instanceof InventoryScreen) break block100;
                        }
                        catch (MatchException v41) {
                            throw new RuntimeException(v41);
                        }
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
                                    try {
                                        throw new RuntimeException(v45);
                                    }
                                    catch (MatchException v46) {
                                        try {
                                            throw new RuntimeException(v46);
                                        }
                                        catch (MatchException v47) {
                                            throw new RuntimeException(v47);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    {
                        this.ad.a(new Object[0]);
                        this.ag = null;
                        this.ah = this.T.d(new Object[0]) * 1000.0;
                        v48 = new Object[1];
                        v48[0] = var18_10;
                        if (this.c(v48) == false) return;
                        if (mq_.l.gui.screen() != null) return;
                    }
                    v49 = new Object[2];
                    v49[1] = this.S.d(new Object[0]) * 1000.0;
                    v49[0] = var20_11;
                    if (this.ac.a(v49) == false) return;
                    this.af = true;
                    this.S.e(new Object[0]);
                    try {
                        if (this.R.a().booleanValue()) {
                            this.a(new Object[0]);
                        }
                    }
                    catch (MatchException v50) {
                        throw new RuntimeException(v50);
                    }
                    try {
                        if (this.Q.a() == bP.Silent) {
                            r2.q = true;
                        }
                    }
                    catch (MatchException v51) {
                        throw new RuntimeException(v51);
                    }
                    ((KeyBindingAccessor)mq_.l.options.keyInventory).setClickCount(1);
                    return;
                }
                if (!mq_.l.player.containerMenu.getCarried().isEmpty()) {
                    return;
                }
                v52 = new Object[2];
                v52[1] = var24_14;
                v52[0] = var12_7;
                var25_15 = this.a(v52);
                try {
                    if (var25_15 == null) {
                        return;
                    }
                }
                catch (MatchException v53) {
                    throw new RuntimeException(v53);
                }
                try {
                    v54 = this;
                }
                catch (MatchException v55) {
                    try {
                        throw new RuntimeException(v55);
                    }
                    catch (MatchException v56) {
                        throw new RuntimeException(v56);
                    }
                }
                {
                    if (v54.ag != null) break block101;
                }
                this.ag = new Vec2((float)mq_.l.getWindow().getGuiScaledWidth() / 2.0f, (float)mq_.l.getWindow().getGuiScaledHeight() / 2.0f);
            }
            var26_16 = this.V.a(new Object[0]);
            try {
                v57 = new Object[3];
                v57[2] = var25_15;
                v57[1] = var16_9;
                v57[0] = null;
                v58 = tv_.a(v57);
                v59 = v60;
                v61 = v60;
                v62 = var26_16 == 0.0 ? 0.0f : (float)ThreadLocalRandom.current().nextDouble(-var26_16 * 30.0, var26_16 * 30.0);
            }
            catch (MatchException v63) {
                throw new RuntimeException(v63);
            }
            v59(v62, var26_16 == 0.0 ? 0.0f : (float)ThreadLocalRandom.current().nextDouble(-var26_16 * 30.0, var26_16 * 30.0));
            var28_17 = v58.add(v61);
            var29_18 = this.ag.distanceToSqr(var28_17);
            try {
                v64 = this.ad;
            }
            catch (MatchException v65) {
                try {
                    throw new RuntimeException(v65);
                }
                catch (MatchException v66) {
                    throw new RuntimeException(v66);
                }
            }
            {
                v67 = new Object[2];
                v67[1] = this.ah + Math.sqrt(var29_18) * var26_16 * 10.0;
                v67[0] = var20_11;
                if (v64.a(v67)) break block102;
                return;
            }
        }
        this.ag = var28_17;
        v68 = new Object[3];
        v68[2] = var23_13;
        v68[1] = var14_8;
        v68[0] = var24_14;
        this.c(v68);
        this.T.e(new Object[0]);
        this.ah = this.T.d(new Object[0]) * 1000.0;
        this.ad.a(new Object[0]);
        this.ae.a(new Object[0]);
        var1_1.b(new Object[]{true});
    }

    private void a(Object[] objectArray) {
        this.ai = mq_.l.options.keyUp.isDown();
        this.aj = mq_.l.options.keyDown.isDown();
        this.ak = mq_.l.options.keyLeft.isDown();
        this.al = mq_.l.options.keyRight.isDown();
        this.am = mq_.l.options.keySprint.isDown();
        this.an = mq_.l.options.keyShift.isDown();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void b(Object[] objectArray) {
        block5: {
            long l = (Long)objectArray[0];
            l = bb ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-2338613106515927644L, (long)l);
            if (callSite == null) return;
            if (this.R.a().booleanValue()) break block5;
            return;
        }
        mq_.l.options.keyUp.setDown(this.ai);
        mq_.l.options.keyDown.setDown(this.aj);
        mq_.l.options.keyLeft.setDown(this.ak);
        mq_.l.options.keyRight.setDown(this.al);
        mq_.l.options.keySprint.setDown(this.am);
        mq_.l.options.keyShift.setDown(this.an);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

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
    private int d(Object[] objectArray) {
        int n;
        int n10;
        block27: {
            LivingEntity livingEntity = (LivingEntity)objectArray[0];
            long l = (Long)objectArray[1];
            long l10 = l = bb ^ l;
            long l11 = l10 ^ 0xF315F616264L;
            long l12 = l10 ^ 0x41EBB0E671D3L;
            bS bS2 = (bS)this.J.a();
            int n11 = -1;
            n10 = -1;
            double d = 0.0;
            CallSite callSite = StringDecryptor.a("r", (long)-8161942607318102891L, (long)l);
            double d9 = 0.0;
            int n12 = 0;
            while (n12 < 0) {
                block28: {
                    CallSite callSite2;
                    ItemStack itemStack;
                    block26: {
                        itemStack = mq_.l.player.getInventory().getItem(n12);
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = itemStack;
                        objectArray2[0] = l11;
                        callSite2 = StringDecryptor.a("r", (Object)objectArray2, (long)-8173881938532449908L, (long)l);
                        if (callSite2 == null) break block28;
                        int n13 = this.L.a().booleanValue();
                        if (l >= 0L) {
                            try {
                                if (n13 == 0) break block26;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            n13 = itemStack.getMaxDamage() - itemStack.getDamageValue();
                        }
                        if (n13 <= 0) break block28;
                    }
                    Object[] objectArray3 = new Object[4];
                    objectArray3[3] = l12;
                    objectArray3[2] = itemStack;
                    objectArray3[1] = livingEntity;
                    objectArray3[0] = mq_.l.player;
                    double d10 = sL.i(objectArray3);
                    if (d10 > d9) {
                        d9 = d10;
                        n10 = n12;
                    }
                    if (l <= 0L) continue;
                    if (callSite2 == bS2) {
                        double d11;
                        try {
                            d11 = d10 == d ? 0 : (d10 > d ? 1 : -1);
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (d11 > 0) {
                            d = d10;
                            n11 = n12;
                        }
                    }
                }
                ++n12;
            }
            n = n11;
            if (l < 0L) return n;
            try {
                if (n == -1) break block27;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            n = n11;
            return n;
        }
        n = n10;
        return n;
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private static /* synthetic */ Float lambda$onMinePre$0(gq_ gq_2, ItemStack itemStack) {
        long l = bb ^ 0x6D77DCBDF527L;
        long l10 = l ^ 0x2963CCF028F0L;
        Object[] objectArray = new Object[3];
        objectArray[2] = mq_.l.level.getBlockState(gq_2.a(new Object[0]));
        objectArray[1] = itemStack;
        objectArray[0] = l10;
        return Float.valueOf(mq_.a(objectArray));
    }

    private static /* synthetic */ Float lambda$handleHotbar$0(BlockPos blockPos, ItemStack itemStack) {
        long l = bb ^ 0x3D7C0BED3A73L;
        long l10 = l ^ 0x79681BA0E7A4L;
        Object[] objectArray = new Object[3];
        objectArray[2] = mq_.l.level.getBlockState(blockPos);
        objectArray[1] = itemStack;
        objectArray[0] = l10;
        return Float.valueOf(mq_.a(objectArray));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        bb = 37996680581769L;
        fb = new HashMap(13);
        long l = bb ^ 0x70D0EC38646L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 60226003975284343L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                mb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new mq_();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

