/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.dV;
import dev.boze.client.rq_;
import dev.boze.client.uC;
import java.lang.invoke.CallSite;
import java.util.function.Function;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class uy_ {
    public static final Function a;
    public static final Function b;
    public static final Function c;
    public static final Function d;
    private static final long e;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static Function a(Object[] objectArray) {
        dV dV2;
        dV dV3;
        rq_ rq_2;
        block8: {
            dV dV4;
            block9: {
                dV4 = (dV)((Object)objectArray[0]);
                long l = (Long)objectArray[1];
                rq_2 = (rq_)objectArray[2];
                l = e ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)-3943581380755311170L, (long)l);
                dV3 = dV4;
                dV2 = dV.Obsidian;
                if (callSite != false) break block8;
                if (dV3 != dV2) break block9;
                return c;
            }
            dV3 = dV4;
            dV2 = dV.BlastProof;
        }
        if (dV3 == dV2) {
            return d;
        }
        rq_ rq_3 = rq_2;
        return itemStack -> {
            Item item;
            block7: {
                long l = e ^ 0x14ABAAB56FB7L;
                Item item2 = itemStack.getItem();
                boolean bl = uC.f();
                try {
                    item = item2;
                    if (bl) break block7;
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
                    if (!(item instanceof BlockItem)) return Float.valueOf(-1.0f);
                }
                item = item2;
            }
            BlockItem blockItem = (BlockItem)item;
            try {
                if (!rq_3.a(new Object[0]).contains(blockItem.getBlock())) return Float.valueOf(-1.0f);
                return Float.valueOf(2000.0f);
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        };
    }

    static {
        e = 45702971753516L;
        a = itemStack -> {
            long l = e ^ 0x5CFE4C10E9C5L;
            try {
                if (itemStack.getItem() == Items.WATER_BUCKET) {
                    return Float.valueOf(2000.0f);
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return Float.valueOf(-1.0f);
        };
        b = itemStack -> {
            Item item;
            block7: {
                long l = e ^ 0x2F8B8610A249L;
                Item item2 = itemStack.getItem();
                boolean bl = uC.f();
                try {
                    item = item2;
                    if (bl) break block7;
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
                    if (!(item instanceof BlockItem)) return Float.valueOf(-1.0f);
                }
                item = item2;
            }
            BlockItem blockItem = (BlockItem)item;
            try {
                if (blockItem.getBlock() != Blocks.COBWEB) return Float.valueOf(-1.0f);
                return Float.valueOf(2000.0f);
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        };
        c = itemStack -> {
            Item item;
            block7: {
                long l = e ^ 0x2B519F76D139L;
                Item item2 = itemStack.getItem();
                boolean bl = uC.f();
                try {
                    item = item2;
                    if (bl) break block7;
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
                    if (!(item instanceof BlockItem)) return Float.valueOf(-1.0f);
                }
                item = item2;
            }
            BlockItem blockItem = (BlockItem)item;
            try {
                if (blockItem.getBlock() != Blocks.OBSIDIAN) return Float.valueOf(-1.0f);
                return Float.valueOf(2000.0f);
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        };
        d = itemStack -> {
            Block block;
            BlockItem blockItem;
            block11: {
                Item item;
                boolean bl;
                block10: {
                    long l = e ^ 0x3138F8B8ABF1L;
                    Item item2 = itemStack.getItem();
                    bl = uC.g();
                    try {
                        item = item2;
                        if (!bl) break block10;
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
                        if (!(item instanceof BlockItem)) return Float.valueOf(-1.0f);
                    }
                    item = item2;
                }
                blockItem = (BlockItem)item;
                try {
                    block = blockItem.getBlock();
                    if (!bl) return Float.valueOf(block.getExplosionResistance());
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
                    if (block != Blocks.OBSIDIAN) break block11;
                    return Float.valueOf(2000.0f);
                }
            }
            block = blockItem.getBlock();
            return Float.valueOf(block.getExplosionResistance());
        };
    }
}

