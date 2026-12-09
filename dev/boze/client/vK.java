/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.b8;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.world.item.ItemStack;

public final class vK
extends Record {
    public final int a;
    public final ItemStack b;
    public final double c;
    public final double d;
    public final double e;
    public final double f;
    public final float g;
    public final boolean h;
    private static final long i = 40829455433650L;

    public vK(int n, ItemStack itemStack, double d, double d9, double d10, double d11, float f, boolean bl) {
        this.a = n;
        this.b = itemStack;
        this.c = d;
        this.d = d9;
        this.e = d10;
        this.f = d11;
        this.g = f;
        this.h = bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(double d, double d9) {
        double d10;
        double d11;
        double d12;
        long l = i ^ 0x62CF4328CA88L;
        String string = b8.b();
        try {
            double d13 = d - this.c;
            d12 = d13 == 0.0 ? (byte)0 : (d13 > 0.0 ? (byte)1 : -1);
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
            if (d12 < 0) return false;
        }
        try {
            try {
                double d14 = d - (this.c + this.e);
                if ((d14 == 0.0 ? (byte)0 : (d14 < 0.0 ? (byte)-1 : 1)) >= 0) return false;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            double d15 = d9 - this.d;
            d11 = d15 == 0.0 ? (byte)0 : (d15 > 0.0 ? (byte)1 : -1);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            try {
                if (d11 < 0) return false;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            double d16 = d9 - (this.d + this.f);
            d10 = d16 == 0.0 ? (byte)0 : (d16 < 0.0 ? (byte)-1 : 1);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (d10 >= 0) return false;
            return true;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{vK.class, "a;b;c;d;e;f;g;h", "a", "b", "c", "d", "e", "f", "g", "h"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{vK.class, "a;b;c;d;e;f;g;h", "a", "b", "c", "d", "e", "f", "g", "h"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{vK.class, "a;b;c;d;e;f;g;h", "a", "b", "c", "d", "e", "f", "g", "h"}, this, object);
    }
}

