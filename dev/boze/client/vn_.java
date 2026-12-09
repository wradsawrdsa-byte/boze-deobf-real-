/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.RotationMode;
import dev.boze.client.aT;
import dev.boze.client.lL;
import dev.boze.client.oE;
import dev.boze.client.oG;
import dev.boze.client.sC;
import dev.boze.client.sv_;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.function.Function;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class vn_
extends Record {
    public final BlockPos f;
    private final boolean a;
    private static final long b = 33236305152171L;

    public vn_(BlockPos blockPos, boolean bl) {
        this.f = blockPos;
        this.a = bl;
    }

    public oG a() {
        long l = b ^ 0x5D322344ECBBL;
        long l10 = l ^ 0x46D80B1099C1L;
        int n = (int)(l10 >>> 32);
        int n10 = (int)(l10 << 32 >>> 48);
        int n11 = (int)(l10 << 48 >>> 48);
        return new oG(this.f, this.a(), n, aT.Auto, n10, n11);
    }

    public oG a(Function function) {
        long l = b ^ 0x5E7AEDE80751L;
        long l10 = l ^ 0xC5C781F8310L;
        return new oG(this.f, l10, this.a(), aT.Auto, function);
    }

    public oG a(aT aT2, Function function) {
        long l = b ^ 0x676FA35C07CDL;
        long l10 = l ^ 0x354936AB838CL;
        return new oG(this.f, l10, this.a(), aT2, function);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{vn_.class, "f;a", "f", "a"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{vn_.class, "f;a", "f", "a"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{vn_.class, "f;a", "f", "a"}, this, object);
    }

    public BlockPos f() {
        return this.f;
    }
}

