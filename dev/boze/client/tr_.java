/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dN;
import dev.boze.client.dP;
import dev.boze.client.m1;
import dev.boze.client.r1;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

public class tr_
implements MinecraftAccess {
    private static int[] b;
    private static final long a;
    private static final Map e;

    public static int a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Predicate predicate = (Predicate)objectArray[1];
        dP dP2 = (dP)((Object)objectArray[2]);
        long l10 = (l = a ^ l) ^ 0x781E8B9EE65EL;
        if (dP2 == dP.Off) {
            return -1;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l10;
        objectArray2[1] = dP2.swapMode;
        objectArray2[0] = predicate;
        return tr_.b(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static int b(Object[] objectArray) {
        int n;
        int n10;
        int n11;
        Predicate predicate;
        block8: {
            predicate = (Predicate)objectArray[0];
            dN dN2 = (dN)((Object)objectArray[1]);
            long l = (Long)objectArray[2];
            long l10 = l = a ^ l;
            long l11 = l10 ^ 0x152502D6871EL;
            n11 = (int)(l11 >>> 32);
            n10 = (int)(l11 << 32 >>> 48);
            n = (int)(l11 << 48 >>> 48);
            long l12 = l10 ^ 0x735AC4F081A6L;
            CallSite callSite = StringDecryptor.a("r", (long)7266532157429738807L, (long)l);
            dN dN3 = dN2;
            dN dN4 = dN.Normal;
            if (callSite != null) {
                try {
                    if (dN3 == dN4) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                dN3 = dN2;
                dN4 = dN.Silent;
            }
            if (dN3 != dN4) {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l12;
                objectArray2[0] = predicate;
                return tr_.d(objectArray2);
            }
        }
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = (int)((char)n);
        objectArray3[2] = n10;
        objectArray3[1] = n11;
        objectArray3[0] = predicate;
        return tr_.c(objectArray3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int c(Object[] objectArray) {
        int n;
        long l;
        Predicate predicate;
        block12: {
            CallSite callSite;
            block10: {
                block11: {
                    long l10;
                    predicate = (Predicate)objectArray[0];
                    int n10 = (Integer)objectArray[1];
                    int n11 = (Integer)objectArray[2];
                    int n12 = (Integer)objectArray[3];
                    long l11 = l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)n12 << 48 >>> 48) ^ a;
                    long l12 = l11 ^ 0x115826C266CAL;
                    l = l11 ^ 0x7CC59D0BD60CL;
                    callSite = StringDecryptor.a("r", (long)-5933336110403705784L, (long)l10);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l12;
                    n = r1.a(objectArray2);
                    if (callSite == null) break block10;
                    if (n != 0) break block11;
                    return -1;
                }
                n = predicate.test(tr_.l.player.getMainHandItem()) ? 1 : 0;
            }
            if (callSite == null) return n;
            if (n == 0) break block12;
            return tr_.l.player.getInventory().getSelectedSlot();
        }
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = 8;
        objectArray3[2] = 0;
        objectArray3[1] = l;
        objectArray3[0] = predicate;
        n = tr_.e(objectArray3);
        return n;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int d(Object[] objectArray) {
        int n;
        long l;
        Predicate predicate;
        block5: {
            predicate = (Predicate)objectArray[0];
            long l10 = (Long)objectArray[1];
            long l11 = l10 = a ^ l10;
            long l12 = l11 ^ 0x7727E0E46072L;
            l = l11 ^ 0x1ABA5B2DD0B4L;
            CallSite callSite = StringDecryptor.a("r", (long)-6120136525037067536L, (long)l10);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l12;
            n = r1.a(objectArray2);
            if (callSite == null) return n;
            if (n != 0) break block5;
            return -1;
        }
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = tr_.l.player.getInventory().getContainerSize();
        objectArray3[2] = 0;
        objectArray3[1] = l;
        objectArray3[0] = predicate;
        n = tr_.e(objectArray3);
        return n;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int e(Object[] objectArray) {
        int n;
        Predicate predicate;
        block13: {
            predicate = (Predicate)objectArray[0];
            long l = (Long)objectArray[1];
            int n10 = (Integer)objectArray[2];
            n = (Integer)objectArray[3];
            long l10 = (l = a ^ l) ^ 0x1EF987F1FEA7L;
            CallSite callSite = StringDecryptor.a("r", (long)3874645577665887269L, (long)l);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            boolean bl = r1.a(objectArray2);
            if (bl) break block13;
            return -1;
        }
        for (int i = n10; i <= n; ++i) {
            ItemStack itemStack = tr_.l.player.getInventory().getItem(i);
            boolean bl = predicate.test(itemStack);
            if (!bl) continue;
            return i;
        }
        return -1;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int f(Object[] objectArray) {
        int n;
        BiPredicate biPredicate;
        block13: {
            long l = (Long)objectArray[0];
            biPredicate = (BiPredicate)objectArray[1];
            int n10 = (Integer)objectArray[2];
            n = (Integer)objectArray[3];
            long l10 = (l = a ^ l) ^ 0x63782ABBD277L;
            CallSite callSite = StringDecryptor.a("r", (long)1807628033018433781L, (long)l);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            boolean bl = r1.a(objectArray2);
            if (bl) break block13;
            return -1;
        }
        for (int i = n10; i <= n; ++i) {
            ItemStack itemStack = tr_.l.player.getInventory().getItem(i);
            boolean bl = biPredicate.test(itemStack, i);
            if (!bl) continue;
            return i;
        }
        return -1;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int g(Object[] objectArray) {
        BiPredicate biPredicate;
        long l;
        block15: {
            l = (Long)objectArray[0];
            biPredicate = (BiPredicate)objectArray[1];
            long l10 = (l = a ^ l) ^ 0x11B7758981DL;
            CallSite callSite = StringDecryptor.a("r", (long)6016701887837461151L, (long)l);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            boolean bl = r1.a(objectArray2);
            if (bl) break block15;
            return -1;
        }
        if (StringDecryptor.a("\u00fd", (Object)m1.x, (Object)new Object[0], (long)5952272662552804103L, (long)l) == false) return -1;
        for (int i = 1; i <= 4; ++i) {
            Slot slot = tr_.l.player.inventoryMenu.getSlot(i);
            int n = 420 + slot.index;
            boolean bl = biPredicate.test(slot.getItem(), n);
            if (!bl) continue;
            return 420 + slot.index;
        }
        return -1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static int h(Object[] objectArray) {
        long l;
        Function function;
        block8: {
            long l10 = (Long)objectArray[0];
            function = (Function)objectArray[1];
            dN dN2 = (dN)((Object)objectArray[2]);
            long l11 = l10 = a ^ l10;
            l = l11 ^ 0x4B3B1BE79055L;
            long l12 = l11 ^ 0x1F3FE5862A95L;
            CallSite callSite = StringDecryptor.a("r", (long)5152570274101874273L, (long)l10);
            dN dN3 = dN2;
            dN dN4 = dN.Normal;
            if (callSite != null) {
                try {
                    if (dN3 == dN4) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                dN3 = dN2;
                dN4 = dN.Silent;
            }
            if (dN3 != dN4) {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l12;
                objectArray2[0] = function;
                return tr_.j(objectArray2);
            }
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = function;
        return tr_.i(objectArray3);
    }

    public static int i(Object[] objectArray) {
        Function function = (Function)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = a ^ l) ^ 0x6DBB0B3F49EDL;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = 8;
        objectArray2[2] = l10;
        objectArray2[1] = 0;
        objectArray2[0] = function;
        return tr_.k(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int j(Object[] objectArray) {
        int n;
        long l;
        Function function;
        block5: {
            function = (Function)objectArray[0];
            long l10 = (Long)objectArray[1];
            long l11 = l10 = a ^ l10;
            l = l11 ^ 0x39BFF55EF32DL;
            long l12 = l11 ^ 0x6860FD0BE817L;
            CallSite callSite = StringDecryptor.a("r", (long)2555219971926534805L, (long)l10);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l12;
            n = r1.a(objectArray2);
            if (callSite == null) return n;
            if (n != 0) break block5;
            return -1;
        }
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = tr_.l.player.getInventory().getContainerSize();
        objectArray3[2] = l;
        objectArray3[1] = 0;
        objectArray3[0] = function;
        n = tr_.k(objectArray3);
        return n;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int k(Object[] objectArray) {
        int n;
        Function function;
        block10: {
            function = (Function)objectArray[0];
            int n10 = (Integer)objectArray[1];
            long l = (Long)objectArray[2];
            n = (Integer)objectArray[3];
            long l10 = (l = a ^ l) ^ 0x22BB346D555BL;
            CallSite callSite = StringDecryptor.a("r", (long)-7045391383199442983L, (long)l);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            boolean bl = r1.a(objectArray2);
            if (bl) break block10;
            return -1;
        }
        int n11 = -1;
        float f = -1.0f;
        for (int i = n10; i <= n; ++i) {
            ItemStack itemStack = tr_.l.player.getInventory().getItem(i);
            float f5 = ((Float)function.apply(itemStack)).floatValue();
            float f10 = f5 == f ? (byte)0 : (f5 > f ? (byte)1 : -1);
            if (f10 <= 0) continue;
            f = f5;
            n11 = i;
        }
        return n11;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ boolean lambda$findBlockHotbar$0(Block[] blockArray, ItemStack itemStack) {
        long l = a ^ 0x48C2E5AFF17AL;
        Block[] blockArray2 = blockArray;
        int[] nArray = tr_.b();
        int n = blockArray2.length;
        int n10 = 0;
        while (n10 < n) {
            block11: {
                boolean bl;
                Block block = blockArray2[n10];
                try {
                    try {
                        bl = itemStack.getItem() instanceof BlockItem;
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
                        try {
                            throw new RuntimeException(matchException2);
                        }
                        catch (MatchException matchException3) {
                            throw new RuntimeException(matchException3);
                        }
                    }
                }
                {
                    if (!bl || ((BlockItem)itemStack.getItem()).getBlock() != block) break block11;
                    return true;
                }
            }
            ++n10;
        }
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ boolean lambda$findBlock$0(Block[] blockArray, ItemStack itemStack) {
        long l = a ^ 0x3B2310F81CFBL;
        Block[] blockArray2 = blockArray;
        int n = blockArray2.length;
        int i = 0;
        int[] nArray = tr_.b();
        while (i < n) {
            block11: {
                boolean bl;
                Block block = blockArray2[i];
                try {
                    try {
                        bl = itemStack.getItem() instanceof BlockItem;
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
                        try {
                            throw new RuntimeException(matchException2);
                        }
                        catch (MatchException matchException3) {
                            throw new RuntimeException(matchException3);
                        }
                    }
                }
                {
                    if (!bl || ((BlockItem)itemStack.getItem()).getBlock() != block) break block11;
                    return true;
                }
            }
            ++i;
        }
        return false;
    }

    public static void b(int[] nArray) {
        b = nArray;
    }

    public static int[] b() {
        return b;
    }

    static {
        a = 126874344246881L;
        long l = a ^ 0x1111A3DD6045L;
        e = new HashMap(13);
        tr_.b(new int[5]);
    }
}

