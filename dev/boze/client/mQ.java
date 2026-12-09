/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.ChatUtility;
import dev.boze.client.FloatOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.b8;
import dev.boze.client.gS;
import dev.boze.client.lg_;
import dev.boze.client.mixin.ShulkerBoxScreenHandlerAccessor;
import dev.boze.client.rJ;
import dev.boze.client.tQ;
import dev.boze.client.tR;
import dev.boze.client.ts_;
import dev.boze.client.tt_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.ShulkerBoxScreen;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.world.inventory.ShulkerBoxMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class mQ
extends Module {
    public static final mQ x;
    private final rJ y;
    private final FloatOption z;
    private final BooleanOption A;
    private Timer B;
    private static final long C;
    private static final Map F;

    public mQ() {
        long l = C ^ 0x4488C992FCC1L;
        long l10 = l ^ 0x7A78D475BF54L;
        super("ReGear", "Automatically re-gears you when you open a shulker", ModuleCategory.Misc, l10);
        this.y = new rJ("Kit", "", "Current kit");
        this.z = new FloatOption("Delay", 0.5f, 0.0f, 5.0f, 0.1f, "Delay for moving items");
        this.A = new BooleanOption("ReplaceItems", false, "Replace items in inventory if they don't match kit");
        this.B = new Timer();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x3D997572FDFCL;
        long l12 = l10 ^ 0xA2935891B14L;
        CallSite callSite = StringDecryptor.a("r", (long)-511214563244721464L, (long)l);
        Object object = this.y.b(new Object[0]).isEmpty();
        if (callSite == null) return;
        try {
            if (!object) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = new Object[0];
        objectArray2[2] = "Please select a kit using the .set regear kit ... command before using the module";
        objectArray2[1] = this.c;
        objectArray2[0] = l12;
        ChatUtility.d(objectArray2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l11;
        objectArray3[0] = false;
        object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-407551864203720644L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gS gS2) {
        boolean bl;
        boolean bl2;
        HashMap hashMap;
        rJ rJ2;
        Screen screen;
        long l;
        long l10 = l = C ^ 0x5AF8D47FB6BCL;
        long l11 = l10 ^ 0x4BEC9CFB81EBL;
        long l12 = l10 ^ 0x76202D7A4AB2L;
        Object object = mQ.l.gui.screen();
        String string2 = b8.b();
        try {
            screen = object;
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
            if (!(screen instanceof ShulkerBoxScreen)) return;
        }
        ShulkerBoxScreen shulkerBoxScreen = (ShulkerBoxScreen)object;
        try {
            rJ2 = this.y;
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
            if (rJ2.b(new Object[0]).isEmpty()) return;
        }
        try {
            hashMap = this.y.a(new Object[0]);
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
            if (hashMap == null) return;
        }
        if (this.y.a(new Object[0]).isEmpty()) return;
        object = (ShulkerBoxMenu)shulkerBoxScreen.getMenu();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        for (int i = 0; i < ((ShulkerBoxScreenHandlerAccessor)object).getContainer().getContainerSize(); ++i) {
            boolean bl3;
            ItemStack itemStack = ((ShulkerBoxScreenHandlerAccessor)object).getContainer().getItem(i);
            try {
                try {
                    bl3 = itemStack.isEmpty();
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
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
                        throw new RuntimeException(matchException6);
                    }
                }
            }
            {
                if (bl3) continue;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l12;
            objectArray[0] = itemStack;
            boolean bl4 = tR.a(objectArray);
            try {
                try {
                    if (bl4) {
                        continue;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException7) {
                    throw new RuntimeException(matchException7);
                }
            }
            int n = i;
            AtomicBoolean atomicBoolean2 = atomicBoolean;
            int n11 = n;
            ItemStack itemStack2 = itemStack;
            mQ mQ2 = this;
            this.y.a(new Object[0]).forEach((string, n10) -> {
                long l;
                block50: {
                    boolean bl;
                    boolean bl2;
                    ItemStack itemStack2;
                    long l10;
                    block48: {
                        boolean bl3;
                        long l11;
                        long l12 = l11 = C ^ 0x5312DDD961CCL;
                        l = l12 ^ 0x5E792B7ECFDAL;
                        l10 = l12 ^ 0x474ED8DBD8F1L;
                        long l13 = l12 ^ 0x5F5011AB5F0L;
                        String string2 = b8.b();
                        try {
                            Object[] objectArray = new Object[2];
                            objectArray[1] = (double)(this.z.a(new Object[0]).floatValue() * 50.0f);
                            objectArray[0] = l13;
                            if (!this.B.a(objectArray)) {
                                return;
                            }
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        itemStack2 = mQ.l.player.getInventory().getItem((int)n10);
                        try {
                            bl3 = itemStack2.isEmpty();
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
                                        throw new RuntimeException(matchException4);
                                    }
                                }
                            }
                        }
                        if (!bl3 && itemStack2.getItem() != Items.AIR && !this.A.a().booleanValue()) {
                            return;
                        }
                        try {
                            try {
                                if (!this.A.a().booleanValue()) break block48;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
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
                                        try {
                                            throw new RuntimeException(matchException7);
                                        }
                                        catch (MatchException matchException8) {
                                            throw new RuntimeException(matchException8);
                                        }
                                    }
                                }
                            }
                        }
                        if (itemStack2.isEmpty() && itemStack2.getItem() == Items.AIR) break block48;
                        try {
                            try {
                                if (itemStack2.getCount() < itemStack2.getMaxStackSize()) break block48;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                        }
                        catch (MatchException matchException) {
                            try {
                                throw new RuntimeException(matchException);
                            }
                            catch (MatchException matchException9) {
                                throw new RuntimeException(matchException9);
                            }
                        }
                        {
                            if (!itemStack2.getItem().equals(itemStack2.getItem())) break block48;
                        }
                        return;
                    }
                    int n11 = string.indexOf(">");
                    try {
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l10;
                        objectArray[0] = itemStack2;
                        bl2 = string.substring(0, n11).equalsIgnoreCase(tQ.a(objectArray));
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException10) {
                            throw new RuntimeException(matchException10);
                        }
                    }
                    {
                        if (!bl2) return;
                    }
                    try {
                        try {
                            if (itemStack2.getCount() < itemStack2.getMaxStackSize()) break block50;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        bl = itemStack2.getItem().equals(itemStack2.getItem());
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    if (bl) {
                        return;
                    }
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = (int)n10;
                objectArray[0] = l;
                tt_.a(new Object[0]).a(new Object[]{n11}).b(objectArray);
                atomicBoolean2.set(true);
                this.B.a(new Object[0]);
            });
        }
        try {
            try {
                if (!atomicBoolean.get()) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            bl2 = lg_.x.M.a();
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            try {
                if (!bl2) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l11;
            bl = ts_.a(objectArray);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (bl) return;
            mQ.l.player.connection.send(new ServerboundContainerClosePacket(0));
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    static {
        C = 80501903491673L;
        F = new HashMap(13);
        x = new mQ();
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

