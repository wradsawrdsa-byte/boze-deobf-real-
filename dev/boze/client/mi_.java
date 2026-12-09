/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.b8;
import dev.boze.client.bK;
import dev.boze.client.bL;
import dev.boze.client.bM;
import dev.boze.client.rH;
import dev.boze.client.ru_;
import dev.boze.client.s1;
import dev.boze.client.tr_;
import dev.boze.client.tv_;
import dev.boze.client.v4;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.recipebook.RecipeCollection;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.entity.player.StackedItemContents;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.display.RecipeDisplayEntry;
import net.minecraft.world.item.crafting.display.SlotDisplayContext;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class mi_
extends Module {
    public static final mi_ x;
    private final ModeOption y;
    private final ModeOption z;
    public final rH A;
    public final IntOption B;
    public final ru_ C;
    private final BooleanOption D;
    private final ModeOption E;
    private final IntOption F;
    private final IntOption G;
    private final BooleanOption H;
    private final BooleanOption I;
    private final BooleanOption J;
    private Queue K;
    private int L;
    private int M;
    private int N;
    private boolean O;
    private boolean P;
    private static final long Q;
    private static final Map T;

    private mi_() {
        long l = Q ^ 0x26CB82CC3102L;
        long l10 = l ^ 0x4460214850C5L;
        super("AutoCraft", "Automatically crafts items\n - Set item: .autocraft item <item> [count]\n - Add to list: .autocraft add <item> [count]\n - Remove from list: .autocraft remove <item>\n - List entries: .autocraft list\n - Clear: .autocraft clear\n", ModuleCategory.Misc, l10);
        this.y = new ModeOption("Mode", bL.Single, "What AutoCraft crafts\n - Single: Craft one item set via .autocraft item <item> [count]\n - List: Craft a list of items set via .autocraft add <item> [count]\n");
        this.z = new ModeOption("Method", bK.Click, "How items are crafted\n - Click: Places ingredients into the grid by hand (works with any recipe)\n - Recipe: Uses the recipe book (fewer packets, but only works with unlocked recipes)\n");
        this.A = new rH("Item", "Item to craft (Single mode)");
        this.B = new IntOption("Count", 0, 0, 6400, 1, "Stop once your inventory holds this many of the item\n0 = craft as much as possible\nSet via .autocraft item <item> <count>\n", () -> {
            boolean bl;
            long l = Q ^ 0x6FCB47B4AEA9L;
            try {
                bl = this.y.a() == bL.Single;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.C = new ru_("CraftList", "Items to craft in List mode, each with a per-entry target count\nManaged via .autocraft add/remove/list/clear\n");
        this.D = new BooleanOption("FD3", false, "Only craft fireworks with flight duration 3", () -> {
            mi_ mi_2;
            long l = Q ^ 0x20BC3ED50C7BL;
            long l10 = l ^ 0xC9F26408A05L;
            String string = b8.b();
            try {
                mi_2 = this;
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
                if (mi_2.y.a() != bL.Single) return false;
            }
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (this.A.b(objectArray) != Items.FIREWORK_ROCKET) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.E = new ModeOption("Output", bM.Store, "Where crafted items go\n - Store: Store crafted items in inventory\n - Drop: Drop crafted items on the ground\n");
        this.F = new IntOption("ClickDelay", 1, 0, 10, 1, "Tick delay between clicks");
        this.G = new IntOption("CraftDelay", 1, 0, 10, 1, "Tick delay between crafting items");
        this.H = new BooleanOption("ShiftCraft", false, "Craft items with shift click\nWill craft as many items as possible with the items in the inventory\n");
        this.I = new BooleanOption("Strict", false, "Strict mode\nIf your inventory is getting de-synced, try enabling this\n");
        this.J = new BooleanOption("AutoClose", false, "Automatically close the crafting table after crafting");
        this.K = new LinkedList();
        this.L = 0;
        this.M = 0;
        this.N = 0;
        this.O = false;
        this.P = false;
    }

    public void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.y.a("<UNRESOLVED_ZKM_STRING:dev/boze/client/mi_.a>");
    }

    public void b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.y.a("<UNRESOLVED_ZKM_STRING:dev/boze/client/mi_.b>");
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x759809E599AFL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        s1.a(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RotationEvent rotationEvent) {
        boolean bl;
        CallSite callSite;
        block99: {
            mi_ mi_2;
            Enum enum_;
            long l;
            block96: {
                long l10;
                block95: {
                    CallSite callSite2;
                    boolean bl2;
                    long l11;
                    long l12;
                    long l13;
                    block94: {
                        block92: {
                            block93: {
                                block91: {
                                    boolean bl3;
                                    long l14 = l13 = Q ^ 0x584428340998L;
                                    l = l14 ^ 0x6AEA28CDC0B7L;
                                    l12 = l14 ^ 0x2623CCFB81E5L;
                                    l11 = l14 ^ 0x36BEC6DB0D25L;
                                    l10 = l14 ^ 0x152605594B98L;
                                    String string = b8.b();
                                    try {
                                        if (rotationEvent.a(new Object[0]) == RotationMode.Grim) {
                                            return;
                                        }
                                    }
                                    catch (MatchException matchException) {
                                        throw new RuntimeException(matchException);
                                    }
                                    try {
                                        bl3 = mi_.l.player.containerMenu instanceof CraftingMenu;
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
                                        if (bl3) break block91;
                                    }
                                    this.O = false;
                                    this.P = false;
                                    this.N = 0;
                                    return;
                                }
                                try {
                                    try {
                                        if (this.K.isEmpty()) break block92;
                                    }
                                    catch (MatchException matchException) {
                                        throw new RuntimeException(matchException);
                                    }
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
                                    if (this.L <= 0) break block93;
                                }
                                --this.L;
                                return;
                            }
                            ((Runnable)this.K.poll()).run();
                            this.L = this.F.a(new Object[0]);
                            return;
                        }
                        try {
                            try {
                                if (this.M <= 0) break block94;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            --this.M;
                            return;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                    }
                    try {
                        bl2 = this.I.a();
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        if (bl2) {
                            mi_.l.player.getInventory().tick();
                        }
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l11;
                    callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-6011426952250809309L, (long)l13);
                    try {
                        callSite2 = callSite;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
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
                                    throw new RuntimeException(matchException7);
                                }
                            }
                        }
                    }
                    {
                        if (callSite2 != null) break block95;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l12;
                        if (!this.a(objectArray2)) return;
                    }
                    try {
                        if (this.J.a() == false) return;
                        mi_.l.player.closeContainer();
                        return;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                }
                try {
                    if (callSite != Items.FIREWORK_ROCKET) break block96;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException8) {
                        try {
                            throw new RuntimeException(matchException8);
                        }
                        catch (MatchException matchException9) {
                            try {
                                throw new RuntimeException(matchException9);
                            }
                            catch (MatchException matchException10) {
                                throw new RuntimeException(matchException10);
                            }
                        }
                    }
                }
                if (this.D.a().booleanValue() && this.y.a() == bL.Single) {
                    int n;
                    int n10;
                    block98: {
                        boolean bl4;
                        block97: {
                            int n11;
                            Object[] objectArray = new Object[2];
                            objectArray[1] = l10;
                            objectArray[0] = itemStack -> {
                                boolean bl;
                                long l = Q ^ 0x6FF8D1CD1CAEL;
                                try {
                                    bl = itemStack.getItem() == Items.GUNPOWDER;
                                }
                                catch (MatchException matchException) {
                                    throw new RuntimeException(matchException);
                                }
                                return bl;
                            };
                            n10 = tr_.d(objectArray);
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = l10;
                            objectArray3[0] = itemStack -> {
                                boolean bl;
                                long l = Q ^ 0x6C85276103C0L;
                                try {
                                    bl = itemStack.getItem() == Items.PAPER;
                                }
                                catch (MatchException matchException) {
                                    throw new RuntimeException(matchException);
                                }
                                return bl;
                            };
                            n = tr_.d(objectArray3);
                            try {
                                n11 = n10;
                            }
                            catch (MatchException matchException) {
                                try {
                                    throw new RuntimeException(matchException);
                                }
                                catch (MatchException matchException11) {
                                    try {
                                        throw new RuntimeException(matchException11);
                                    }
                                    catch (MatchException matchException12) {
                                        try {
                                            throw new RuntimeException(matchException12);
                                        }
                                        catch (MatchException matchException13) {
                                            throw new RuntimeException(matchException13);
                                        }
                                    }
                                }
                            }
                            {
                                if (n11 == -1) break block97;
                                if (n != -1) break block98;
                            }
                        }
                        try {
                            try {
                                if (!this.O) return;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            bl4 = this.J.a();
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        try {
                            if (!bl4) return;
                            mi_.l.player.closeContainer();
                            return;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                    }
                    int n12 = n10;
                    this.K.add(() -> mi_.lambda$onRotate$2(n12));
                    int n13 = n;
                    this.K.add(() -> mi_.lambda$onRotate$3(n13));
                    this.K.add(() -> mi_.l.gameMode.handleContainerInput(mi_.l.player.containerMenu.containerId, 0, 0, ContainerInput.QUICK_MOVE, mi_.l.player));
                    this.O = true;
                    this.M = this.G.a(new Object[0]);
                    return;
                }
            }
            try {
                enum_ = this.z.a();
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (enum_ != bK.Click) break block99;
                mi_2 = this;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = callSite;
            objectArray[0] = l;
            mi_2.c(objectArray);
            return;
        }
        CraftingMenu craftingMenu = (CraftingMenu)mi_.l.player.containerMenu;
        StackedItemContents stackedItemContents = new StackedItemContents();
        mi_.l.player.getInventory().fillStackedContents(stackedItemContents);
        List<RecipeCollection> list = mi_.l.player.getRecipeBook().getCollections();
        for (RecipeCollection recipeCollection : list) {
            for (RecipeDisplayEntry recipeDisplayEntry : recipeCollection.getRecipes()) {
                boolean bl5;
                try {
                    bl5 = recipeDisplayEntry.canCraft(stackedItemContents);
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                if (!bl5) continue;
                for (ItemStack itemStack2 : recipeDisplayEntry.display().result().resolveForStacks(SlotDisplayContext.fromLevel(mi_.l.level))) {
                    ContainerInput containerInput;
                    int n;
                    int n14;
                    int n15;
                    MultiPlayerGameMode multiPlayerGameMode;
                    boolean bl6;
                    try {
                        bl6 = itemStack2.getItem().equals(callSite);
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        if (!bl6) continue;
                        mi_.l.gameMode.handlePlaceRecipe(craftingMenu.containerId, recipeDisplayEntry.id(), this.H.a());
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        multiPlayerGameMode = mi_.l.gameMode;
                        n15 = craftingMenu.containerId;
                        n14 = 0;
                        n = 1;
                        containerInput = this.E.a() == bM.Drop ? ContainerInput.THROW : ContainerInput.QUICK_MOVE;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    multiPlayerGameMode.handleContainerInput(n15, n14, n, containerInput, mi_.l.player);
                    this.O = true;
                    this.M = this.G.a(new Object[0]);
                    return;
                }
            }
        }
        try {
            bl = this.O;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException14) {
                throw new RuntimeException(matchException14);
            }
        }
        {
            if (!bl) return;
        }
        try {
            if (this.J.a() == false) return;
            mi_.l.player.closeContainer();
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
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

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        Object object;
        block56: {
            CallSite callSite;
            block55: {
                CallSite callSite2;
                long l;
                block51: {
                    block52: {
                        long l10;
                        Item item;
                        block48: {
                            CallSite callSite3;
                            int n;
                            int n10;
                            AbstractContainerMenu abstractContainerMenu;
                            block49: {
                                block50: {
                                    l = (Long)objectArray[0];
                                    item = (Item)objectArray[1];
                                    long l11 = l = Q ^ l;
                                    long l12 = l11 ^ 0x621AA91BCF87L;
                                    l10 = l11 ^ 0x611EA6A5D6EFL;
                                    abstractContainerMenu = mi_.l.player.containerMenu;
                                    callSite2 = StringDecryptor.a("r", (long)-3594208719672734671L, (long)l);
                                    n10 = abstractContainerMenu.containerId;
                                    ItemStack itemStack = abstractContainerMenu.getSlot(0).getItem();
                                    object = itemStack.isEmpty();
                                    if (callSite2 != null) {
                                        block47: {
                                            try {
                                                if (object) break block47;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            if (l < 0L) return;
                                            if (itemStack.getItem() != item) {
                                                return;
                                            }
                                            this.N = 0;
                                            int n11 = n10;
                                            mi_ mi_2 = this;
                                            this.K.add(() -> {
                                                ContainerInput containerInput;
                                                int n10;
                                                int n11;
                                                int n12;
                                                MultiPlayerGameMode multiPlayerGameMode;
                                                long l = Q ^ 0x4A6998F364F8L;
                                                try {
                                                    multiPlayerGameMode = mi_.l.gameMode;
                                                    n12 = n11;
                                                    n11 = 0;
                                                    n10 = 1;
                                                    containerInput = this.E.a() == bM.Drop ? ContainerInput.THROW : ContainerInput.QUICK_MOVE;
                                                }
                                                catch (MatchException matchException) {
                                                    throw new RuntimeException(matchException);
                                                }
                                                multiPlayerGameMode.handleContainerInput(n12, n11, n10, containerInput, mi_.l.player);
                                            });
                                            this.O = true;
                                            this.M = this.G.a(new Object[0]);
                                            return;
                                        }
                                        Object[] objectArray2 = new Object[2];
                                        objectArray2[1] = abstractContainerMenu;
                                        objectArray2[0] = l12;
                                        object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-3686506354594123923L, (long)l);
                                    }
                                    callSite = callSite2;
                                    if (l <= 0L) break block51;
                                    if (callSite == null) break block52;
                                    try {
                                        if (!object) break block48;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    n = this.P;
                                    callSite3 = callSite2;
                                    if (l < 0L) break block49;
                                    if (callSite3 == null) break block50;
                                    if (n == 0) {
                                        return;
                                    }
                                    n = this.N = this.N + 1;
                                }
                                callSite3 = callSite2;
                            }
                            if (callSite3 != null) {
                                try {
                                    if (n <= 0) return;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                this.N = 0;
                                this.P = false;
                                n = 1;
                            }
                            int n12 = n;
                            do {
                                block54: {
                                    int n13;
                                    int n14;
                                    block53: {
                                        if (n12 > 0) return;
                                        n14 = abstractContainerMenu.getSlot(n12).getItem().isEmpty();
                                        if (callSite2 == null) break block53;
                                        if (n14 != 0 && l >= 0L) break block54;
                                        n14 = n12;
                                    }
                                    int n15 = n13 = n14;
                                    int n16 = n10;
                                    this.K.add(() -> mi_.l.gameMode.handleContainerInput(n16, n15, 0, ContainerInput.QUICK_MOVE, mi_.l.player));
                                }
                                ++n12;
                            } while (callSite2 != null);
                            return;
                        }
                        this.N = 0;
                        this.P = false;
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = l10;
                        objectArray3[0] = item;
                        object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-3592432734913037629L, (long)l);
                    }
                    callSite = callSite2;
                }
                if (l <= 0L) break block55;
                if (callSite != null) {
                    try {
                        if (object) return;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    this.M = this.G.a(new Object[0]);
                    object = this.O;
                }
                if (l < 0L) break block56;
                callSite = callSite2;
            }
            if (callSite != null) {
                try {
                    if (!object) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = this.J.a();
            }
        }
        if (!object) return;
        mi_.l.player.closeContainer();
    }

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method
    private void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n10 = (Integer)objectArray[1];
        int[] nArray = (int[])objectArray[2];
        long l10 = (l = Q ^ l) ^ 0x66454C6C54F8L;
        LinkedHashMap<Integer, List> linkedHashMap = new LinkedHashMap<Integer, List>();
        CallSite callSite = StringDecryptor.a("r", (long)-9154134082160704806L, (long)l);
        for (int i = 0; i < 9; ++i) {
            int n11 = nArray[i];
            if (callSite == null) continue;
            if (n11 == -1) {
                continue;
            }
            n11 = linkedHashMap.computeIfAbsent(nArray[i], n -> new ArrayList()).add(1 + i) ? 1 : 0;
            if (callSite != null) continue;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            block12: {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l10;
                objectArray2[0] = (int)((Integer)entry.getKey());
                int n12 = tv_.a(objectArray2);
                List list = (List)entry.getValue();
                int n13 = n12;
                int n14 = n10;
                this.K.add(() -> mi_.l.gameMode.handleContainerInput(n14, n13, 0, ContainerInput.PICKUP, mi_.l.player));
                Iterator iterator = list.iterator();
                while (iterator.hasNext()) {
                    int n15 = (Integer)iterator.next();
                    int n16 = n15;
                    int n17 = n10;
                    this.K.add(() -> mi_.l.gameMode.handleContainerInput(n17, n16, 1, ContainerInput.PICKUP, mi_.l.player));
                    if (callSite != null) {
                        continue;
                    }
                    break block12;
                }
                int n18 = n12;
                int n19 = n10;
                this.K.add(() -> {
                    block5: {
                        Minecraft minecraft;
                        long l = Q ^ 0x686BCB3DBBEL;
                        String string = b8.b();
                        try {
                            minecraft = mi_.l;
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
                            if (minecraft.player.containerMenu.getCarried().isEmpty()) break block5;
                        }
                        mi_.l.gameMode.handleContainerInput(n19, n18, 0, ContainerInput.PICKUP, mi_.l.player);
                    }
                });
            }
            if (callSite != null) continue;
        }
    }

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ void lambda$onRotate$3(int var0) {
        block9: {
            var1_1 = mi_.Q ^ 128515294673470L;
            var3_2 = var1_1 ^ 954021628169L;
            var6_3 = mi_.l.player.containerMenu.getCarried().isEmpty();
            Object[] v0 = new Object[2];
            v0[1] = var3_2;
            v0[0] = var0;
            mi_.l.gameMode.handleContainerInput(mi_.l.player.containerMenu.containerId, tv_.a(v0), 0, ContainerInput.PICKUP, mi_.l.player);
            mi_.l.gameMode.handleContainerInput(mi_.l.player.containerMenu.containerId, -999, AbstractContainerMenu.getQuickcraftMask(0, 0), ContainerInput.QUICK_CRAFT, mi_.l.player);
            mi_.l.gameMode.handleContainerInput(mi_.l.player.containerMenu.containerId, 6, AbstractContainerMenu.getQuickcraftMask(1, 0), ContainerInput.QUICK_CRAFT, mi_.l.player);
            v1 = b8.b();
            mi_.l.gameMode.handleContainerInput(mi_.l.player.containerMenu.containerId, -999, AbstractContainerMenu.getQuickcraftMask(2, 0), ContainerInput.QUICK_CRAFT, mi_.l.player);
            var5_4 = v1;
            try {
                v2 = var6_3;
            }
            catch (MatchException v3) {
                try {
                    throw new RuntimeException(v3);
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
            {
                if (!v2) break block9;
                // pseudo: if (mi_.l.player.containerMenu.getCarried().isEmpty()) goto lbl33
            }
            // 1 sources

            {
                Object[] v6 = new Object[2];
                v6[1] = var3_2;
                v6[0] = var0;
                mi_.l.gameMode.handleContainerInput(mi_.l.player.containerMenu.containerId, tv_.a(v6), 0, ContainerInput.PICKUP, mi_.l.player);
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
    private static /* synthetic */ void lambda$onRotate$2(int var0) {
        block9: {
            var1_1 = mi_.Q ^ 102230109255542L;
            var3_2 = var1_1 ^ 44831426118721L;
            v0 = b8.b();
            var6_3 = mi_.l.player.containerMenu.getCarried().isEmpty();
            v1 = new Object[2];
            v1[1] = var3_2;
            v1[0] = var0;
            mi_.l.gameMode.handleContainerInput(mi_.l.player.containerMenu.containerId, tv_.a(v1), 0, ContainerInput.PICKUP, mi_.l.player);
            mi_.l.gameMode.handleContainerInput(mi_.l.player.containerMenu.containerId, -999, AbstractContainerMenu.getQuickcraftMask(0, 0), ContainerInput.QUICK_CRAFT, mi_.l.player);
            var5_4 = v0;
            try {
                mi_.l.gameMode.handleContainerInput(mi_.l.player.containerMenu.containerId, 1, AbstractContainerMenu.getQuickcraftMask(1, 0), ContainerInput.QUICK_CRAFT, mi_.l.player);
                mi_.l.gameMode.handleContainerInput(mi_.l.player.containerMenu.containerId, 2, AbstractContainerMenu.getQuickcraftMask(1, 0), ContainerInput.QUICK_CRAFT, mi_.l.player);
                mi_.l.gameMode.handleContainerInput(mi_.l.player.containerMenu.containerId, 3, AbstractContainerMenu.getQuickcraftMask(1, 0), ContainerInput.QUICK_CRAFT, mi_.l.player);
                mi_.l.gameMode.handleContainerInput(mi_.l.player.containerMenu.containerId, -999, AbstractContainerMenu.getQuickcraftMask(2, 0), ContainerInput.QUICK_CRAFT, mi_.l.player);
                v2 = var6_3;
            }
            catch (MatchException v3) {
                try {
                    throw new RuntimeException(v3);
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
            {
                if (!v2) break block9;
                // pseudo: if (mi_.l.player.containerMenu.getCarried().isEmpty()) goto lbl35
            }
            // 1 sources

            {
                v6 = new Object[2];
                v6[1] = var3_2;
                v6[0] = var0;
                mi_.l.gameMode.handleContainerInput(mi_.l.player.containerMenu.containerId, tv_.a(v6), 0, ContainerInput.PICKUP, mi_.l.player);
            }
        }
    }

    static {
        Q = 23557648130059L;
        T = new HashMap(13);
        x = new mi_();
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

