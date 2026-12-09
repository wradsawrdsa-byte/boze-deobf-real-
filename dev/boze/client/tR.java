/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.oc_;
import dev.boze.client.qt_;
import dev.boze.client.qx_;
import java.lang.invoke.CallSite;
import net.minecraft.world.flag.FeatureElement;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ShulkerBoxBlock;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class tR {
    private static final long a = 77788384612809L;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        ItemStack itemStack = (ItemStack)objectArray[0];
        long l = (Long)objectArray[1];
        l = a ^ l;
        Item item = itemStack.getItem();
        CallSite callSite = StringDecryptor.a("r", (long)2982482397092889376L, (long)l);
        Item item2 = item;
        if (callSite != null) {
            try {
                if (!(item2 instanceof BlockItem)) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            item2 = item;
        }
        BlockItem blockItem = (BlockItem)item2;
        boolean bl = blockItem.getBlock() instanceof ShulkerBoxBlock;
        if (callSite == null) return bl;
        if (!bl) return false;
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method
}

