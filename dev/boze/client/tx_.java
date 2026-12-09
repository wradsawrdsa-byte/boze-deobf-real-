/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dN;
import dev.boze.client.dP;
import dev.boze.client.tP;
import dev.boze.client.tr_;
import java.lang.invoke.CallSite;
import java.util.function.Function;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.state.BlockState;

public class tx_
implements MinecraftAccess {
    private static String b;
    private static final long a;

    public static int a(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        dP dP2 = (dP)((Object)objectArray[1]);
        long l = (Long)objectArray[2];
        long l10 = (l = a ^ l) ^ 0x5751898E191DL;
        if (dP2 == dP.Off) {
            return tx_.l.player.getInventory().getSelectedSlot();
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = dP2.swapMode;
        objectArray2[1] = blockPos;
        objectArray2[0] = l10;
        return tx_.c(objectArray2);
    }

    public static int b(Object[] objectArray) {
        BlockState blockState = (BlockState)objectArray[0];
        long l = (Long)objectArray[1];
        dP dP2 = (dP)((Object)objectArray[2]);
        long l10 = (l = a ^ l) ^ 0x9FF491E47EFL;
        if (dP2 == dP.Off) {
            return tx_.l.player.getInventory().getSelectedSlot();
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l10;
        objectArray2[1] = dP2.swapMode;
        objectArray2[0] = blockState;
        return tx_.d(objectArray2);
    }

    public static int c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        dN dN2 = (dN)((Object)objectArray[2]);
        long l10 = (l = a ^ l) ^ 0x19A4D8CBF835L;
        BlockState blockState = tx_.l.level.getBlockState(blockPos);
        CallSite callSite = StringDecryptor.a("r", (long)6681587816248495217L, (long)l);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l10;
        objectArray2[1] = dN2;
        objectArray2[0] = blockState;
        int n = tx_.d(objectArray2);
        if (StringDecryptor.a("r", (long)6720937632547844081L, (long)l) == false) {
            StringDecryptor.a("r", "tN1g", (long)6661299704398450084L, (long)l);
        }
        return n;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static int d(Object[] objectArray) {
        boolean bl;
        int n;
        long l;
        block13: {
            block12: {
                int n10;
                BlockState blockState = (BlockState)objectArray[0];
                dN dN2 = (dN)((Object)objectArray[1]);
                l = (Long)objectArray[2];
                long l10 = (l = a ^ l) ^ 0x3B6C8BB6F72CL;
                BlockState blockState2 = blockState;
                Function<ItemStack, Float> function = itemStack -> {
                    float f;
                    float f5;
                    block27: {
                        block26: {
                            long l;
                            block25: {
                                ItemStack itemStack2;
                                long l10 = a ^ 0x6F8FB5AD75D9L;
                                l = l10 ^ 0x7FF566672C78L;
                                String string = tx_.b();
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
                                    if (itemStack2.isEmpty()) return Float.valueOf(-2.0f);
                                }
                                try {
                                    try {
                                        if (itemStack.getItem() == Items.AIR) {
                                            return Float.valueOf(-2.0f);
                                        }
                                    }
                                    catch (MatchException matchException) {
                                        throw new RuntimeException(matchException);
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw new RuntimeException(matchException);
                                }
                                try {
                                    try {
                                        if (itemStack.is(ItemTags.MINING_ENCHANTABLE)) break block25;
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
                                    if (itemStack.is(ItemTags.WEAPON_ENCHANTABLE)) break block25;
                                    return Float.valueOf(-3.0f);
                                }
                            }
                            f5 = itemStack.getDestroySpeed(blockState2);
                            try {
                                if (!(f5 > 1.0f)) return Float.valueOf(f5);
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            Object[] objectArray = new Object[3];
                            objectArray[2] = l;
                            objectArray[1] = Enchantments.EFFICIENCY;
                            objectArray[0] = itemStack;
                            int n = tP.a(objectArray);
                            try {
                                if (n <= 0) break block26;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            f = (float)(Math.pow(n, 2.0) + 1.0);
                            break block27;
                        }
                        f = 0.0f;
                    }
                    f5 += f;
                    return Float.valueOf(f5);
                };
                CallSite callSite = StringDecryptor.a("r", (long)-182766193159475778L, (long)l);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = dN2;
                objectArray2[1] = function;
                objectArray2[0] = l10;
                n = n10 = tr_.h(objectArray2);
                if (callSite != null) {
                    try {
                        if (n == -1) {
                            return tx_.l.player.getInventory().getSelectedSlot();
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    n = n10;
                }
                if (callSite != null) return n;
                try {
                    if (StringDecryptor.a("r", (long)-165123056287275459L, (long)l) == false) break block12;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = false;
                break block13;
            }
            bl = true;
        }
        StringDecryptor.a("r", (boolean)bl, (long)-186089260441600021L, (long)l);
        return n;
    }

    public static void b(String string) {
        b = string;
    }

    public static String b() {
        return b;
    }

    static {
        a = 125407141386746L;
        long l = a ^ 0x5823BC9D185DL;
        if (tx_.b() == null) {
            tx_.b("i1hHNc");
        }
    }
}

