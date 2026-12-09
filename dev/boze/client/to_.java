/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.fY;
import dev.boze.client.gs_;
import dev.boze.client.tr_;
import java.lang.invoke.CallSite;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.core.NonNullList;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.EnderChestBlock;
import net.minecraft.world.level.block.state.BlockState;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class to_
implements MinecraftAccess {
    public static final NonNullList a;
    private static int b;
    private static final long c;

    public static void a(Object[] objectArray) {
        block5: {
            int n;
            block6: {
                CallSite callSite;
                block4: {
                    BlockState blockState = (BlockState)objectArray[0];
                    long l = (Long)objectArray[1];
                    l = c ^ l;
                    callSite = StringDecryptor.a("r", (long)-7317328531977301101L, (long)l);
                    n = blockState.getBlock() instanceof EnderChestBlock;
                    if (callSite == null) break block4;
                    if (n == 0) break block5;
                    n = b;
                }
                if (callSite == null) break block6;
                if (n != 0) break block5;
                n = 1;
            }
            b = n;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private static void a(fY fY2) {
        boolean bl;
        block25: {
            boolean bl2;
            int n;
            long l = c ^ 0x43286813E75DL;
            int[] nArray = tr_.b();
            try {
                n = b;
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
            {
                if (n != 1) break block25;
                bl2 = fY2.d instanceof ContainerScreen;
            }
            if (bl2) {
                b = 2;
                return;
            }
        }
        try {
            if (b == 0) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            bl = to_.l.gui.screen() instanceof ContainerScreen;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        if (!bl) {
            return;
        }
        ChestMenu chestMenu = (ChestMenu)((ContainerScreen)to_.l.gui.screen()).getMenu();
        try {
            if (chestMenu == null) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Container container = chestMenu.getContainer();
        int n = 0;
        while (true) {
            if (n >= 27) {
                b = 0;
                return;
            }
            try {
                a.set(n, container.getItem(n));
                ++n;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
    }

    @EventHandler
    private static void a(gs_ gs_2) {
        long l = c ^ 0x1F22276FACB4L;
        int[] nArray = tr_.b();
        for (int i = 0; i < 27; ++i) {
            try {
                a.set(i, ItemStack.EMPTY);
                continue;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        b = 0;
    }

    // removed duplicate method

    static {
        c = 33492629529155L;
        a = NonNullList.withSize(27, ItemStack.EMPTY);
    }
}

