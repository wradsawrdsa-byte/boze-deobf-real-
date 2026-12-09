/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.bi_;
import dev.boze.client.f3;
import dev.boze.client.nL;
import dev.boze.client.rW;
import dev.boze.client.rv_;
import dev.boze.client.sL;
import dev.boze.client.tP;
import dev.boze.client.tv_;
import it.unimi.dsi.fastutil.objects.Object2IntArrayMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.ObjectIntBiConsumer;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.phys.Vec2;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lX
extends Module {
    public static final lX x;
    private final BooleanOption y;
    private final BooleanOption z;
    private final DoubleOption A;
    private final rv_ B;
    private final DoubleOption C;
    private final DoubleOption D;
    private final DoubleOption E;
    private final BooleanOption F;
    private final ModeOption G;
    public final rW H;
    private final Timer I;
    private boolean J;
    private Vec2 K;
    private long L;
    private static final long M;
    private static final Map P;
    private static final long Q;

    public lX() {
        long l;
        long l10 = l = M ^ 0x110AD11ABB58L;
        long l11 = l10 ^ 0x7FFC262D6C3L;
        long l12 = l10 ^ 0x2FA4EED57AB9L;
        long l13 = l10 ^ 0x6DE1CCE6A1A9L;
        super("ChestStealer", "Steals items from chests", ModuleCategory.Legit, l13);
        this.y = new BooleanOption("Smart", false, "Steal only items that are better than yours");
        this.z = new BooleanOption("Durability", false, l12, "Prioritize items with higher durability", (Option)this.y);
        this.A = new DoubleOption("SuccessRate", 1.0, 0.0, 1.0, 0.01, "Chance of stealing an item");
        this.B = new rv_("Delay", new double[]{2.0, 5.0}, 0.0, 20.0, 0.01, "Delay between stealing items");
        this.C = new DoubleOption("RandomDelay", 0.25, 0.0, 1.0, 0.01, "Random stealing delay");
        this.D = new DoubleOption("InitialDelay", 2.0, 0.0, 20.0, 0.01, "Initial delay before stealing items");
        this.E = new DoubleOption("FinalDelay", 2.0, 0.0, 20.0, 0.01, "Delay after stealing before closing the chest");
        this.F = new BooleanOption("IgnoreNamed", false, "Don't steal from containers with custom names");
        this.G = new ModeOption("Filter", bi_.Off, "Chest name filter\n'.cheststealer add <name>' - Add a chest name to the filter\n'.cheststealer del <name>' - Remove a chest name from the filter\n'.cheststealer clear' - Clear the chest name filter\n'.cheststealer list' - List all chest names in the filter\n");
        this.H = new rW("List", l11, "Chest name filter list", this.G);
        this.I = new Timer();
        this.J = true;
        this.K = null;
        this.L = 0L;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.J = true;
        this.K = null;
        this.L = 0L;
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(f3 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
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

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean a(Object[] objectArray) {
        Component component;
        CallSite callSite;
        long l;
        block9: {
            Component component2;
            block10: {
                l = (Long)objectArray[0];
                component2 = (Component)objectArray[1];
                l = M ^ l;
                callSite = StringDecryptor.a("r", (long)-5024482919057831851L, (long)l);
                component = component2;
                if (callSite == false) break block9;
                if (StringDecryptor.a("\u00fd", (Object)component, (long)-5156518137715392804L, (long)l).isEmpty()) break block10;
                return true;
            }
            component = component2;
        }
        CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)component, (long)-4929598599965181973L, (long)l);
        boolean bl = callSite2 instanceof TranslatableContents;
        if (callSite == false) return bl;
        if (!bl) return true;
        TranslatableContents translatableContents = (TranslatableContents)((Object)callSite2);
        if (((String)((Object)StringDecryptor.a("\u00fd", (Object)translatableContents, (long)-4935406219505888089L, (long)l))).startsWith("<UNRESOLVED_ZKM_STRING:dev/boze/client/lX.a>")) return false;
        return true;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] var0) {
        Object v0 = null;
        Object v1 = null;
        boolean v10 = false;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object[] v5 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_10 = null;
        Object var12_12 = null;
        Object var13_7 = null;
        Object var14_9 = null;
        boolean var1_3 = false;
        Object var2_2 = null;
        long var3_4 = 0L;
        Object var5_1 = null;
        long var6_5 = 0L;
        Object var8_8 = null;
        Object var9_6 = null;
        block14: {
            block15: {
                block12: {
                    block13: {
                        block11: {
                            var5_1 = (Slot)var0[0];
                            var2_2 = (List)var0[1];
                            var1_3 = (Boolean)var0[2];
                            var3_4 = (Long)var0[3];
                            var6_5 = (var3_4 = lX.M ^ var3_4) ^ 20891831339638L;
                            var9_6 = new ArrayList<Slot>(var2_2);
                            var9_6.remove(var5_1);
                            v0 = StringDecryptor.a("r", (long)-806045252742084928L, (long)var3_4);
                            var13_7 = var5_1;
                            // pseudo: var9_6.removeIf((Predicate<Slot>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$hasBetterEquivalent$0(net.minecraft.world.inventory.Slot net.minecraft.world.inventory.Slot ), (Lnet/minecraft/world/inventory/Slot;)Z)((Slot)var13_7));
                            var8_8 = v0;
                            var14_9 = var5_1;
                            // pseudo: var10_10 = var9_6.stream().map((Function<Slot, ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, getItem(), (Lnet/minecraft/world/inventory/Slot;)Lnet/minecraft/world/item/ItemStack;)()).distinct().filter((Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$hasBetterEquivalent$1(net.minecraft.world.inventory.Slot net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)((Slot)var14_9)).toList();
                            v1 = lX.l.player;
                            if (var8_8 != false) {
                                try {
                                    if (v1 == null) break block11;
                                }
                                catch (MatchException v2) {
                                    throw v2;
                                }
                                catch (MatchException v3) {
                                    throw v3;
                                }
                                v1 = lX.l.player;
                            }
                            v4 = v1.inventoryMenu;
                            break block13;
                        }
                        v4 = null;
                    }
                    // pseudo: var11_11 = tv_.a(new Object[]{v4}).stream().filter((Predicate<Slot>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, hasItem(), (Lnet/minecraft/world/inventory/Slot;)Z)()).toList();
                    var12_12 = new ArrayList<ItemStack>();
                    var12_12.addAll(var10_10);
                    // pseudo: var12_12.addAll(var11_11.stream().map((Function<Slot, ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, getItem(), (Lnet/minecraft/world/inventory/Slot;)Lnet/minecraft/world/item/ItemStack;)()).toList());
                    v5 = new Object[4];
                    v5[3] = var1_3;
                    v5[2] = var12_12;
                    v5[1] = var5_1.getItem();
                    v5[0] = var6_5;
                    v6 = StringDecryptor.a("r", (Object)v5, (long)-636905385167770167L, (long)var3_4);
                    v7 = var8_8;
                    if (var3_4 < 0L) { /* pseudo: GOTO lbl52 */ }
                    if (v7 != false) break block14;
                    try {
                        v7 = StringDecryptor.a("r", (long)-749546871706472943L, (long)var3_4);
lbl52:
                        // 2 sources

                        if (v7 == false) break block12;
                    }
                    catch (MatchException v8) {
                        throw v8;
                    }
                    catch (MatchException v9) {
                        throw v9;
                    }
                    v10 = false;
                    break block15;
                }
                v10 = true;
            }
            StringDecryptor.a("r", (boolean)v10, (long)-772738222182107193L, (long)var3_4);
        }
        return (boolean)v6;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean c(Object[] objectArray) {
        InventoryMenu inventoryMenu;
        InventoryMenu inventoryMenu2;
        CallSite callSite;
        Slot slot;
        block14: {
            block13: {
                long l = (Long)objectArray[0];
                slot = (Slot)objectArray[1];
                l = M ^ l;
                callSite = StringDecryptor.a("r", (long)-7441273603895629141L, (long)l);
                LocalPlayer localPlayer = lX.l.player;
                if (callSite != false) {
                    try {
                        if (localPlayer == null) break block13;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    localPlayer = lX.l.player;
                }
                inventoryMenu2 = localPlayer.inventoryMenu;
                break block14;
            }
            inventoryMenu2 = null;
        }
        InventoryMenu inventoryMenu3 = inventoryMenu = inventoryMenu2;
        if (callSite != false) {
            try {
                if (inventoryMenu3 == null) {
                    return false;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            inventoryMenu3 = inventoryMenu;
        }
        Slot slot3 = slot;
        return inventoryMenu3.slots.stream().filter(Slot::isActive).anyMatch(slot2 -> {
            boolean bl;
            long l = M ^ 0x1B53CA1B901FL;
            int n = nL.l();
            try {
                bl = slot2.hasItem();
                if (n != 0) return bl;
            }
            catch (MatchException matchException) {
                try {
                    throw lX.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    try {
                        throw lX.a((Exception)matchException2);
                    }
                    catch (MatchException matchException3) {
                        try {
                            throw lX.a((Exception)matchException3);
                        }
                        catch (MatchException matchException4) {
                            throw lX.a((Exception)matchException4);
                        }
                    }
                }
            }
            {
                if (!bl) return true;
                if (!ItemStack.isSameItemSameComponents(slot2.getItem(), slot3.getItem())) return false;
            }
            try {
                try {
                    if (slot2.getItem().getCount() >= slot2.getItem().getMaxStackSize()) return false;
                    return true;
                }
                catch (MatchException matchException) {
                    throw lX.a((Exception)matchException);
                }
            }
            catch (MatchException matchException) {
                throw lX.a((Exception)matchException);
            }
        });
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
    private static boolean d(Object[] objectArray) {
        ItemStack itemStack;
        ItemStack itemStack2;
        block97: {
            ItemStack itemStack3;
            block98: {
                boolean bl;
                CallSite callSite;
                long l;
                block96: {
                    block95: {
                        CallSite callSite2;
                        block93: {
                            block94: {
                                CallSite callSite3;
                                block90: {
                                    block91: {
                                        CallSite callSite4;
                                        block87: {
                                            block88: {
                                                CallSite callSite5;
                                                block84: {
                                                    block85: {
                                                        l = (Long)objectArray[0];
                                                        itemStack3 = (ItemStack)objectArray[1];
                                                        itemStack2 = (ItemStack)objectArray[2];
                                                        l = M ^ l;
                                                        callSite = StringDecryptor.a("r", (long)7869012703567453988L, (long)l);
                                                        bl = itemStack3.is(ItemTags.SWORDS);
                                                        if (callSite != false) {
                                                            block83: {
                                                                try {
                                                                    if (!bl) break block83;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw matchException;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw matchException;
                                                                }
                                                                bl = itemStack2.is(ItemTags.SWORDS);
                                                                callSite5 = callSite;
                                                                if (l <= 0L) break block84;
                                                                if (callSite5 == false) break block85;
                                                                if (bl) {
                                                                    return true;
                                                                }
                                                            }
                                                            bl = itemStack3.getItem() instanceof AxeItem;
                                                        }
                                                    }
                                                    callSite5 = callSite;
                                                }
                                                if (callSite5 != false) {
                                                    block86: {
                                                        try {
                                                            if (!bl) break block86;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        bl = itemStack2.getItem() instanceof AxeItem;
                                                        callSite4 = callSite;
                                                        if (l <= 0L) break block87;
                                                        if (callSite4 == false) break block88;
                                                        if (bl) {
                                                            return true;
                                                        }
                                                    }
                                                    bl = itemStack3.is(ItemTags.PICKAXES);
                                                }
                                            }
                                            callSite4 = callSite;
                                        }
                                        if (callSite4 != false) {
                                            block89: {
                                                try {
                                                    if (!bl) break block89;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                bl = itemStack2.is(ItemTags.PICKAXES);
                                                callSite3 = callSite;
                                                if (l <= 0L) break block90;
                                                if (callSite3 == false) break block91;
                                                if (bl) {
                                                    return true;
                                                }
                                            }
                                            bl = itemStack3.getItem() instanceof HoeItem;
                                        }
                                    }
                                    callSite3 = callSite;
                                }
                                if (callSite3 != false) {
                                    block92: {
                                        try {
                                            if (!bl) break block92;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        bl = itemStack2.getItem() instanceof HoeItem;
                                        callSite2 = callSite;
                                        if (l <= 0L) break block93;
                                        if (callSite2 == false) break block94;
                                        if (bl) {
                                            return true;
                                        }
                                    }
                                    bl = itemStack3.getItem() instanceof ShovelItem;
                                }
                            }
                            callSite2 = callSite;
                        }
                        if (callSite2 == false) break block96;
                        try {
                            if (!bl) break block95;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        bl = itemStack2.getItem() instanceof ShovelItem;
                        if (l < 0L || callSite == false) break block96;
                        if (bl) {
                            return true;
                        }
                    }
                    itemStack = itemStack3;
                    if (callSite == false) break block97;
                    bl = itemStack.is(ItemTags.ARMOR_ENCHANTABLE);
                }
                if (bl) {
                    try {
                        itemStack = itemStack2;
                        if (l < 0L || callSite == false) break block97;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (!itemStack.is(ItemTags.ARMOR_ENCHANTABLE)) break block98;
                    int n = itemStack3.get(DataComponents.EQUIPPABLE).slot().getIndex();
                    if (n != itemStack2.get(DataComponents.EQUIPPABLE).slot().getIndex()) return false;
                    return true;
                }
            }
            itemStack = itemStack3;
        }
        if (itemStack.getItem() != itemStack2.getItem()) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean e(Object[] var0) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object[] v15 = new Object[0];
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
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object[] v3 = new Object[0];
        Object v30 = null;
        Object v4 = null;
        Object[] v5 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var10_7 = 0L;
        long var12_8 = 0L;
        Object var14_11 = null;
        Object var15_9 = null;
        Object var16_10 = null;
        Object var17_12 = null;
        Object var18_13 = null;
        Object var19_14 = null;
        Object var1_4 = null;
        Object var20_15 = null;
        Object var21_16 = null;
        Object var22_17 = null;
        Object var23_18 = null;
        Object var24_19 = null;
        Object var25_20 = null;
        Object var26_21 = null;
        Object var2_3 = null;
        Object var3_2 = null;
        long var4_1 = 0L;
        long var6_5 = 0L;
        long var8_6 = 0L;
        var4_1 = (Long)var0[0];
        var3_2 = (ItemStack)var0[1];
        var2_3 = (List)var0[2];
        var1_4 = ((Boolean)var0[3]).booleanValue();
        v0 = var4_1 = lX.M ^ var4_1;
        var6_5 = v0 ^ 17867305653138L;
        var8_6 = v0 ^ 86192013074036L;
        var10_7 = v0 ^ 24623585972371L;
        var12_8 = v0 ^ 122476462507920L;
        v1 = new Object[2];
        v1[1] = var10_7;
        v1[0] = var3_2;
        var15_9 = StringDecryptor.a("r", (Object)v1, (long)-6354790415054216396L, (long)var4_1);
        v2 = StringDecryptor.a("r", (long)-6414197851059232938L, (long)var4_1);
        var16_10 = new Object2IntArrayMap<Holder>();
        v3 = new Object[3];
        v3[2] = var16_10;
        v3[1] = var12_8;
        v3[0] = var3_2;
        tP.a(v3);
        var14_11 = v2;
        var17_12 = var2_3.iterator();
        block39: while (true) {
            v4 = var17_12.hasNext();
            while (v4 != 0) {
                block66: {
                    block67: {
                        block73: {
                            block71: {
                                block72: {
                                    block70: {
                                        block68: {
                                            block69: {
                                                block63: {
                                                    block62: {
                                                        block65: {
                                                            block64: {
                                                                block59: {
                                                                    block60: {
                                                                        block61: {
                                                                            var18_13 = (ItemStack)var17_12.next();
                                                                            v5 = new Object[3];
                                                                            v5[2] = var18_13;
                                                                            v5[1] = var3_2;
                                                                            v5[0] = var6_5;
                                                                            v6 /* !! */  = StringDecryptor.a("r", (Object)v5, (long)-6557522351478668082L, (long)var4_1);
                                                                            v7 /* !! */  = var14_11;
                                                                            if (var4_1 <= 0L) { /* pseudo: GOTO lbl42 */ }
                                                                            if (v7 /* !! */  != false) return v6 /* !! */ ;
                                                                            try {
                                                                                v7 /* !! */  = var14_11;
lbl42:
                                                                                // 2 sources

                                                                                if (var4_1 < 0L) break block59;
                                                                                if (v7 /* !! */  != false) break block60;
                                                                            }
                                                                            catch (MatchException v8) {
                                                                                throw v8;
                                                                            }
                                                                            catch (MatchException v9) {
                                                                                throw v9;
                                                                            }
                                                                            if (v6 /* !! */ ) break block61;
                                                                            v4 = var14_11;
                                                                            if (var4_1 < 0L) continue;
                                                                            if (v4 == 0) continue block39;
                                                                        }
                                                                        v4 = var1_4;
                                                                    }
                                                                    v7 /* !! */  = var14_11;
                                                                }
                                                                if (var4_1 <= 0L) break block64;
                                                                if (v7 /* !! */  == false) {
                                                                    try {
                                                                        if (v4 == 0) break block62;
                                                                    }
                                                                    catch (MatchException v11) {
                                                                        throw v11;
                                                                    }
                                                                    catch (MatchException v12) {
                                                                        throw v12;
                                                                    }
                                                                    v13 = var18_13;
                                                                    if (var14_11 != false) break block63;
                                                                    v4 = v13.getDamageValue();
                                                                }
                                                                if (var4_1 < 0L) break block65;
                                                                v7 /* !! */  = (CallSite)var3_2.getDamageValue();
                                                            }
                                                            if (v4 <= v7 /* !! */ ) break block62;
                                                            v4 = var14_11;
                                                        }
                                                        if (var4_1 < 0L) continue;
                                                        if (v4 == 0) continue block39;
                                                    }
                                                    v13 = var18_13;
                                                }
                                                v15 = new Object[2];
                                                v15[1] = var10_7;
                                                v15[0] = v13;
                                                var19_14 = StringDecryptor.a("r", (Object)v15, (long)-6354790415054216396L, (long)var4_1);
                                                v16 = var19_14 == var15_9 ? 0 : (var19_14 > var15_9 ? 1 : -1);
                                                if (var14_11 == false) {
                                                    v16 = v16 > 0 ? (Object)true : (Object)false;
                                                }
                                                var20_15 /* !! */  = v16;
                                                v17 = var20_15 /* !! */ ;
                                                if (var4_1 < 0L) break block66;
                                                if (v17 == false) break block67;
                                                v18 = new Object[2];
                                                v18[1] = var18_13;
                                                v18[0] = var8_6;
                                                var21_16 = tP.a(v18);
                                                v19 = var16_10.isEmpty();
                                                v20 = var14_11;
                                                if (var4_1 <= 0L) break block68;
                                                if (v20 != false) break block69;
                                                try {
                                                    if (v19) {
                                                    }
                                                    // pseudo: GOTO lbl_1000
                                                }
                                                catch (MatchException v21) {
                                                    throw v21;
                                                }
                                                catch (MatchException v22) {
                                                    throw v22;
                                                }
                                                v19 = var21_16.isEmpty();
                                            }
                                            v20 = var14_11;
                                        }
                                        if (v20 == false) {
                                            // pseudo: if (v19) goto lbl_1000
lbl_1000:
                                            // 1 sources

                                            {
                                                v19 = true;
                                                // pseudo: GOTO lbl128
                                            }
                                        }
                                        break block70;
lbl_1000:
                                        // 2 sources

                                        {
                                            v19 = false;
                                        }
                                    }
                                    var22_17 = v19;
                                    v23 = var16_10.isEmpty();
                                    v24 = var14_11;
                                    if (var4_1 < 0L) break block71;
                                    if (v24 != false) break block72;
                                    try {
                                        if (v23) {
                                        }
                                        // pseudo: GOTO lbl_1000
                                    }
                                    catch (MatchException v25) {
                                        throw v25;
                                    }
                                    catch (MatchException v26) {
                                        throw v26;
                                    }
                                    v23 = var21_16.isEmpty();
                                }
                                v24 = var14_11;
                            }
                            if (v24 == false) {
                                // pseudo: if (!v23) goto lbl_1000
lbl_1000:
                                // 1 sources

                                {
                                    v23 = true;
                                    // pseudo: GOTO lbl152
                                }
                            }
                            break block73;
lbl_1000:
                            // 2 sources

                            {
                                v23 = false;
                            }
                        }
                        var23_18 = v23;
                        v27 = var22_17;
                        if (var14_11 != false) return v27;
                        try {
                            if (v27 != false) return true;
                        }
                        catch (MatchException v28) {
                            throw v28;
                        }
                        catch (MatchException v29) {
                            throw v29;
                        }
                        v30 = var23_18;
                        if (v30) {
                            return true;
                        }
                        var26_21 = var24_19 = new AtomicBoolean(false);
                        var25_20 = var21_16;
                        // pseudo: var16_10.forEach((ObjectIntBiConsumer<Holder>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;I)V, lambda$hasBetterEquivalent$2(it.unimi.dsi.fastutil.objects.Object2IntMap java.util.concurrent.atomic.AtomicBoolean net.minecraft.core.Holder int ), (Lnet/minecraft/core/Holder;I)V)((Object2IntMap)var25_20, (AtomicBoolean)var26_21));
                        if (var24_19.get()) {
                            return true;
                        }
                    }
                    v17 = var14_11;
                }
                if (v17 == false) continue block39;
            }
            if (var4_1 > 0L) break;
        }
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ void lambda$hasBetterEquivalent$2(Object2IntMap object2IntMap, AtomicBoolean atomicBoolean, Holder holder, int n) {
        int n10;
        block7: {
            long l = M ^ 0x49C09AA7147AL;
            int n11 = nL.l();
            try {
                n10 = object2IntMap.containsKey(holder);
                if (n11 != 0) break block7;
            }
            catch (MatchException matchException) {
                try {
                    throw lX.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    throw lX.a((Exception)matchException2);
                }
            }
            {
                if (n10 == 0) return;
            }
            n10 = object2IntMap.getInt(holder);
        }
        try {
            if (n10 >= n) return;
            atomicBoolean.set(true);
            return;
        }
        catch (MatchException matchException) {
            throw lX.a((Exception)matchException);
        }
    }

    private static /* synthetic */ boolean lambda$hasBetterEquivalent$1(Slot slot, ItemStack itemStack) {
        boolean bl;
        long l = M ^ 0x62D0171079B2L;
        try {
            bl = itemStack != slot.getItem();
        }
        catch (MatchException matchException) {
            throw lX.a((Exception)matchException);
        }
        return bl;
    }

    private static /* synthetic */ boolean lambda$hasBetterEquivalent$0(Slot slot, Slot slot2) {
        return ItemStack.isSameItemSameComponents(slot.getItem(), slot2.getItem());
    }

    private static /* synthetic */ boolean lambda$onScreenInput$1(Slot slot, List list) {
        boolean bl;
        block2: {
            block3: {
                long l = M ^ 0x3E4ACD0EF22EL;
                int n = nL.m();
                try {
                    bl = slot.hasItem();
                    if (n == 0) break block2;
                    if (bl) break block3;
                }
                catch (MatchException matchException) {
                    throw lX.a((Exception)matchException);
                }
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ boolean lambda$onScreenInput$0(ChestMenu chestMenu, Slot slot, List list) {
        int n;
        int n10;
        block25: {
            long l;
            block26: {
                long l10;
                block24: {
                    block23: {
                        long l11;
                        long l12 = l11 = M ^ 0x2C7B2B3042C9L;
                        l = l12 ^ 0x616F9A0ADF38L;
                        l10 = l12 ^ 0x7266542EB353L;
                        n10 = nL.l();
                        try {
                            n = slot.hasItem();
                            if (n10 != 0) break block23;
                        }
                        catch (MatchException matchException) {
                            try {
                                throw lX.a((Exception)matchException);
                            }
                            catch (MatchException matchException2) {
                                throw lX.a((Exception)matchException2);
                            }
                        }
                        {
                            if (n == 0) return 0 != 0;
                        }
                        n = slot.index;
                    }
                    try {
                        if (n10 != 0) break block24;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw lX.a((Exception)matchException);
                        }
                        catch (MatchException matchException3) {
                            throw lX.a((Exception)matchException3);
                        }
                    }
                    {
                        if (n >= chestMenu.getContainer().getContainerSize()) return 0 != 0;
                    }
                    n = this.y.a().booleanValue() ? 1 : 0;
                }
                try {
                    if (n10 != 0) break block25;
                }
                catch (MatchException matchException) {
                    try {
                        throw lX.a((Exception)matchException);
                    }
                    catch (MatchException matchException4) {
                        try {
                            throw lX.a((Exception)matchException4);
                        }
                        catch (MatchException matchException5) {
                            try {
                                throw lX.a((Exception)matchException5);
                            }
                            catch (MatchException matchException6) {
                                throw lX.a((Exception)matchException6);
                            }
                        }
                    }
                }
                {
                    if (n == 0) break block26;
                    Object[] objectArray = new Object[4];
                    objectArray[3] = l10;
                    objectArray[2] = (boolean)this.z.a();
                    objectArray[1] = list;
                    objectArray[0] = slot;
                    if (lX.b(objectArray)) return 0 != 0;
                }
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = slot;
            objectArray[0] = l;
            n = lX.c(objectArray) ? 1 : 0;
        }
        try {
            if (n10 != 0) return n != 0;
            if (n == 0) return 0 != 0;
            return 1 != 0;
        }
        catch (MatchException matchException) {
            throw lX.a((Exception)matchException);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        M = 12284936575805L;
        P = new HashMap(13);
        long l = M ^ 0x5A6C70BDD919L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -1557712036859794873L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                Q = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new lX();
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

