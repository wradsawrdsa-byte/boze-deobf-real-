/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.internal.interfaces.IMath;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.ModuleRegistry;
import dev.boze.client.s_;
import dev.boze.client.t3;
import dev.boze.client.tZ;
import dev.boze.client.t_;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class jI
implements IMath,
MinecraftAccess {
    private static final long a = 99378393030779L;

    @Override
    public float[] calculateRotation(Vec3 vec3, Vec3 vec32) {
        float[] fArray;
        long l = a ^ 0x3A8C163FB20EL;
        double d = vec32.x - vec3.x;
        double d9 = vec32.y - vec3.y;
        double d10 = vec32.z - vec3.z;
        double d11 = Math.sqrt(d * d + d10 * d10);
        float f = (float)Math.toDegrees(Math.atan2(d10, d)) - 90.0f;
        float f5 = (float)(-Math.toDegrees(Math.atan2(d9, d11)));
        String[] stringArray = ModuleRegistry.b();
        f = this.normalizeAngle(f);
        try {
            float[] fArray2 = new float[2];
            fArray2[0] = f;
            fArray = fArray2;
            fArray2[1] = f5;
            if (!Module.u()) {
                ModuleRegistry.b((String[])new String[1]);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return fArray;
    }

    @Override
    public Vec3 getRotationVector(float f, float f5) {
        double d = Math.toRadians(f);
        double d9 = Math.toRadians(f5);
        double d10 = -Math.sin(d) * Math.cos(d9);
        double d11 = -Math.sin(d9);
        double d12 = Math.cos(d) * Math.cos(d9);
        return new Vec3(d10, d11, d12);
    }

    @Override
    public float normalizeAngle(float f) {
        float f5;
        block5: {
            block6: {
                long l = a ^ 0x2DBD20777C99L;
                f %= 360.0f;
                String[] stringArray = ModuleRegistry.b();
                try {
                    float f10 = f - 180.0f;
                    f5 = f10 == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1);
                    if (stringArray == null) break block5;
                    if (f5 <= 0) break block6;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                f -= 360.0f;
            }
            try {
                float f11 = f - -180.0f;
                f5 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        if (f5 < 0) {
            f += 360.0f;
        }
        return f;
    }

    @Override
    public Vec3 yawToVector(float f, double d) {
        double d9 = Math.toRadians(f);
        double d10 = -Math.sin(d9) * d;
        double d11 = Math.cos(d9) * d;
        return new Vec3(d10, 0.0, d11);
    }

    @Override
    public Vec3 getDirectionalSpeed(double d) {
        long l = a ^ 0x712DF8137D48L;
        long l10 = l ^ 0x1246F4C9B01EL;
        Object[] objectArray = new Object[2];
        objectArray[1] = d;
        objectArray[0] = l10;
        return s_.c(objectArray);
    }

    @Override
    public double lerp(double d, double d9, double d10) {
        return d9 + (d10 - d9) * d;
    }

    @Override
    public float lerp(float f, float f5, float f10) {
        return f5 + (f10 - f5) * f;
    }

    @Override
    public Vec3 lerp(double d, Vec3 vec3, Vec3 vec32) {
        double d9 = this.lerp(d, vec3.x, vec32.x);
        double d10 = this.lerp(d, vec3.y, vec32.y);
        double d11 = this.lerp(d, vec3.z, vec32.z);
        return new Vec3(d9, d10, d11);
    }

    @Override
    public double bringCloser(double d, double d9, double d10) {
        long l = a ^ 0x617FCF64F707L;
        long l10 = l ^ 0x6F7D36DD737FL;
        Object[] objectArray = new Object[4];
        objectArray[3] = l10;
        objectArray[2] = d10;
        objectArray[1] = d9;
        objectArray[0] = d;
        return t3.b(objectArray);
    }

    @Override
    public double clamp(double d, double d9, double d10) {
        return Mth.clamp(d, d9, d10);
    }

    @Override
    public int clamp(int n, int n10, int n11) {
        return Mth.clamp(n, n10, n11);
    }

    @Override
    public Vec3 clampToBox(Vec3 vec3, AABB aABB) {
        Object[] objectArray = new Object[2];
        objectArray[1] = aABB;
        objectArray[0] = vec3;
        return t_.a(objectArray);
    }

    @Override
    public Vec3 closestPointToBox(Vec3 vec3, AABB aABB) {
        Object[] objectArray = new Object[2];
        objectArray[1] = aABB;
        objectArray[0] = vec3;
        return t3.a(objectArray);
    }

    @Override
    public Vec3 normalize(Vec3 vec3) {
        Vec3 vec32;
        long l = a ^ 0x29B6B4E9C589L;
        double d = vec3.length();
        try {
            vec32 = d > 0.0 ? vec3.scale(1.0 / d) : Vec3.ZERO;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return vec32;
    }

    @Override
    public double dotProduct(Vec3 vec3, Vec3 vec32) {
        return vec3.x * vec32.x + vec3.y * vec32.y + vec3.z * vec32.z;
    }

    @Override
    public Vec3 crossProduct(Vec3 vec3, Vec3 vec32) {
        double d = vec3.y * vec32.z - vec3.z * vec32.y;
        double d9 = vec3.z * vec32.x - vec3.x * vec32.z;
        double d10 = vec3.x * vec32.y - vec3.y * vec32.x;
        return new Vec3(d, d9, d10);
    }

    @Override
    public double distance(Vec3 vec3, Vec3 vec32) {
        return vec3.distanceTo(vec32);
    }

    @Override
    public double degreesToRadians(double d) {
        return Math.toRadians(d);
    }

    @Override
    public double radiansToDegrees(double d) {
        return Math.toDegrees(d);
    }

    @Override
    public double angleDifference(double d, double d9) {
        double d10;
        block7: {
            double d11;
            block6: {
                long l = a ^ 0x59A017BF4AFAL;
                String[] stringArray = ModuleRegistry.b();
                for (d11 = d9 - d; d11 > 180.0; d11 -= 360.0) {
                    try {
                        if (stringArray != null) {
                            continue;
                        }
                        break block6;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                }
                while (d11 < -180.0) {
                    d10 = d11 + 360.0;
                    if (stringArray != null) {
                        d11 = d10;
                        continue;
                    }
                    break block7;
                }
            }
            d10 = d11;
        }
        return d10;
    }

    @Override
    public Vec3 findClosestPointOnBox(AABB aABB, Vec3 vec3) {
        Object[] objectArray = new Object[2];
        objectArray[1] = vec3;
        objectArray[0] = aABB;
        return t3.c(objectArray);
    }

    @Override
    public Vec3 getBestAimPoint(AABB aABB) {
        long l = a ^ 0x4F382F16ABCAL;
        long l10 = l ^ 0x1A3AF874A146L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = aABB;
        return t3.b(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean isPointInBox(Vec3 vec3, AABB aABB) {
        double d;
        block28: {
            String[] stringArray;
            block32: {
                block31: {
                    block30: {
                        block29: {
                            block27: {
                                long l = a ^ 0x3C10B0EE5445L;
                                stringArray = ModuleRegistry.b();
                                try {
                                    double d9 = vec3.x - aABB.minX;
                                    d = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
                                    if (stringArray == null) break block27;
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
                                    if (d < 0) break block28;
                                }
                                double d10 = vec3.x - aABB.maxX;
                                d = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
                            }
                            try {
                                if (stringArray == null) break block29;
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
                                if (d > 0) break block28;
                            }
                            double d11 = vec3.y - aABB.minY;
                            d = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
                        }
                        try {
                            if (stringArray == null) break block30;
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
                            if (d < 0) break block28;
                        }
                        double d12 = vec3.y - aABB.maxY;
                        d = d12 == 0.0 ? 0 : (d12 < 0.0 ? -1 : 1);
                    }
                    try {
                        if (stringArray == null) break block31;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException5) {
                            throw new RuntimeException(matchException5);
                        }
                    }
                    {
                        if (d > 0) break block28;
                    }
                    double d13 = vec3.z - aABB.minZ;
                    d = d13 == 0.0 ? 0 : (d13 > 0.0 ? 1 : -1);
                }
                try {
                    if (stringArray == null) break block32;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException6) {
                        throw new RuntimeException(matchException6);
                    }
                }
                {
                    if (d < 0) break block28;
                }
                double d14 = vec3.z - aABB.maxZ;
                d = d14 == 0.0 ? 0 : (d14 < 0.0 ? -1 : 1);
            }
            try {
                if (stringArray == null) return (boolean)d;
                if (d > 0) break block28;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            d = 1.0;
            return (boolean)d;
        }
        d = 0.0;
        return (boolean)d;
    }

    @Override
    public double fastSin(double d) {
        long l = a ^ 0x3B5CE71EBDFEL;
        long l10 = l ^ 0x5E224C4832EBL;
        Object[] objectArray = new Object[2];
        objectArray[1] = d;
        objectArray[0] = l10;
        return tZ.b(objectArray);
    }

    @Override
    public double fastCos(double d) {
        long l = a ^ 0x2E4EEAACFC48L;
        long l10 = l ^ 0x73DE1F7EDFB3L;
        Object[] objectArray = new Object[2];
        objectArray[1] = d;
        objectArray[0] = l10;
        return tZ.c(objectArray);
    }
}

