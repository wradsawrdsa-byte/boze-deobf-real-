/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.jX;
import java.lang.invoke.CallSite;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.BlockHitResult;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class jW {
    private final BlockPos a;
    private boolean b = false;
    private boolean c = false;
    private double d = 0.0;
    private BlockHitResult e = null;
    private boolean f = false;
    private static final long g = 121074921522455L;

    private jW(BlockPos blockPos) {
        this.a = blockPos;
    }

    public static jW a(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        return new jW(blockPos);
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method
}

