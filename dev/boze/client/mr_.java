/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.a__;
import dev.boze.client.b8;
import dev.boze.client.bT;
import dev.boze.client.f3;
import dev.boze.client.gH;
import dev.boze.client.lc_;
import dev.boze.client.rv_;
import dev.boze.client.tr_;
import dev.boze.client.tv_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.SmithingScreen;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.SmithingMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class mr_
extends Module {
    public static final mr_ x;
    private final ModeOption y;
    private final rv_ z;
    private final Timer A;
    private static final long B;
    private static final Map E;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a() {
        boolean bl;
        long l = B ^ 0x7A199F25FDABL;
        long l10 = l ^ 0x35AB6EAE0CB1L;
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
            if (this.y.a() != bT.Ghost) return false;
        }
        return true;
    }

    private mr_() {
        long l = B ^ 0x6056F820501AL;
        long l10 = l ^ 0x2F3447D86CDL;
        super("AutoUpgrade", "Automatically upgrades all tools/armor in inventory, when you open smithing table\n", ModuleCategory.Misc, l10);
        this.y = new ModeOption("Mode", bT.Anarchy, "Mode for AutoUpgrade", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = B ^ 0x6002D7069C10L;
                    long l10 = l ^ 0x2FB0268D6D0AL;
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
        this.z = new rv_("Delay", new double[]{5.0, 7.5}, 0.0, 20.0, 0.1, "Delay in ticks between each click", this::a);
        this.A = new Timer();
        this.p = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(f3 f32) {
        mr_ mr_2;
        boolean bl;
        boolean bl2;
        boolean bl3;
        long l;
        long l10 = l = B ^ 0x50248C36F171L;
        long l11 = l10 ^ 0x403157174152L;
        long l12 = l10 ^ 0x5A96F14FB00FL;
        String string = b8.b();
        try {
            bl3 = f32.a(new Object[0]);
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
            if (bl3) return;
        }
        try {
            try {
                if (!this.a()) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = this.z.d(new Object[0]) * 50.0;
            objectArray[0] = l12;
            bl2 = this.A.a(objectArray);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (!bl2) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l11;
            bl = this.b(objectArray);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (!bl) return;
            this.A.a(new Object[0]);
            mr_2 = this;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        mr_2.z.e(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gH gH2) {
        boolean bl;
        long l;
        long l10 = l = B ^ 0x56D78B05038L;
        long l11 = l10 ^ 0x4FBB7CF901C7L;
        long l12 = l10 ^ 0x1578A391E01BL;
        String string = b8.b();
        try {
            Object[] objectArray = new Object[2];
            objectArray[1] = l11;
            objectArray[0] = a__.Sequential;
            bl = gH2.a(objectArray);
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
            if (bl) return;
        }
        boolean bl2 = this.a();
        try {
            if (bl2) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        this.b(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        SmithingScreen smithingScreen;
        long l;
        long l10;
        block30: {
            long l11 = (Long)objectArray[0];
            long l12 = l11 = B ^ l11;
            l10 = l12 ^ 0x7145467C631FL;
            l = l12 ^ 0x481B07735228L;
            Screen screen = mr_.l.gui.screen();
            CallSite callSite = StringDecryptor.a("r", (long)-5254877722629114563L, (long)l11);
            boolean bl = screen instanceof SmithingScreen;
            if (callSite == null) return bl;
            if (!bl) {
                return false;
            }
            smithingScreen = (SmithingScreen)screen;
            if (((SmithingMenu)smithingScreen.getMenu()).getSlot(0).getItem().getItem() != Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE) {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l;
                objectArray2[0] = itemStack -> {
                    boolean bl;
                    long l = B ^ 0x51B9B2641D20L;
                    try {
                        bl = itemStack.getItem() == Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    return bl;
                };
                int n = tr_.d(objectArray2);
                try {
                    if (n == -1) {
                        return false;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l10;
                objectArray3[0] = n;
                mr_.l.gameMode.handleContainerInput(((SmithingMenu)smithingScreen.getMenu()).containerId, tv_.a(objectArray3), 0, ContainerInput.QUICK_MOVE, mr_.l.player);
                return true;
            }
            ItemStack itemStack2 = ((SmithingMenu)smithingScreen.getMenu()).getSlot(2).getItem();
            if (l11 > 0L) {
                if (itemStack2.getItem() != Items.NETHERITE_INGOT) {
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = l;
                    objectArray4[0] = itemStack -> {
                        boolean bl;
                        long l = B ^ 0x2734648298D4L;
                        try {
                            bl = itemStack.getItem() == Items.NETHERITE_INGOT;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        return bl;
                    };
                    int n = tr_.d(objectArray4);
                    try {
                        if (n == -1) {
                            return false;
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = l10;
                    objectArray5[0] = n;
                    mr_.l.gameMode.handleContainerInput(((SmithingMenu)smithingScreen.getMenu()).containerId, tv_.a(objectArray5), 0, ContainerInput.QUICK_MOVE, mr_.l.player);
                    return true;
                }
                itemStack2 = ((SmithingMenu)smithingScreen.getMenu()).getSlot(3).getItem();
            }
            try {
                if (itemStack2.isEmpty()) break block30;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            mr_.l.gameMode.handleContainerInput(((SmithingMenu)smithingScreen.getMenu()).containerId, 3, 0, ContainerInput.QUICK_MOVE, mr_.l.player);
            return true;
        }
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l;
        objectArray6[0] = itemStack -> {
            boolean bl;
            block43: {
                Item item;
                Item item2;
                Item item3;
                Item item4;
                Item item5;
                Item item6;
                block42: {
                    ItemStack itemStack2;
                    long l = B ^ 0x6230B5DB5507L;
                    String string = b8.b();
                    try {
                        itemStack2 = itemStack;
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
                        if (itemStack2.getItem() != Items.DIAMOND_SWORD) break block42;
                        return true;
                    }
                }
                try {
                    if (!itemStack.is(ItemTags.MINING_ENCHANTABLE)) break block43;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                Item item7 = itemStack.getItem();
                try {
                    item6 = item7;
                    item5 = Items.DIAMOND_PICKAXE;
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
                    if (item6 == item5) return true;
                }
                try {
                    try {
                        if (item7 == Items.DIAMOND_AXE) return true;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    item4 = item7;
                    item3 = Items.DIAMOND_SHOVEL;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    try {
                        if (item4 == item3) return true;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    item2 = item7;
                    item = Items.DIAMOND_HOE;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    if (item2 != item) return false;
                    return true;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            try {
                bl = itemStack.is(ItemTags.ARMOR_ENCHANTABLE);
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            if (bl) {
                Item item;
                Item item8;
                Item item9;
                Item item10;
                Item item11;
                Item item12;
                Item item13 = itemStack.getItem();
                try {
                    item12 = item13;
                    item11 = Items.DIAMOND_HELMET;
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
                    if (item12 == item11) return true;
                }
                try {
                    try {
                        if (item13 == Items.DIAMOND_CHESTPLATE) return true;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    item10 = item13;
                    item9 = Items.DIAMOND_LEGGINGS;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    try {
                        if (item10 == item9) return true;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    item8 = item13;
                    item = Items.DIAMOND_BOOTS;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    if (item8 != item) return false;
                    return true;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            try {
                if (itemStack.getItem() != Items.DIAMOND_SWORD) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        };
        int n = tr_.d(objectArray6);
        try {
            if (n == -1) {
                return false;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = l10;
        objectArray7[0] = n;
        mr_.l.gameMode.handleContainerInput(((SmithingMenu)smithingScreen.getMenu()).containerId, tv_.a(objectArray7), 0, ContainerInput.QUICK_MOVE, mr_.l.player);
        return true;
    }

    static {
        B = 23514659034907L;
        E = new HashMap(13);
        x = new mr_();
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

