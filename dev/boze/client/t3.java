/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.t_;
import java.lang.invoke.CallSite;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class t3
implements MinecraftAccess {
    private static final long a = 21625250259895L;

    public static double a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        return d / ((1.0 / d9 - 2.0) * (1.0 - d) + 1.0);
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Vec3 b(Object[] objectArray) {
        Vec3 vec3;
        AABB aABB;
        block23: {
            aABB = (AABB)objectArray[0];
            long l = (Long)objectArray[1];
            l = a ^ l;
            vec3 = t3.l.player.getEyePosition();
            CallSite callSite = StringDecryptor.a("r", (long)-8186045574807005833L, (long)l);
            double d = aABB.minX - vec3.x;
            double d9 = d == 0.0 ? (byte)0 : (d < 0.0 ? (byte)-1 : 1);
            if (callSite != null) {
                try {
                    if (d9 >= 0) break block23;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Vec3 vec32 = vec3;
                double d10 = vec32.x - aABB.maxX;
                d9 = d10 == 0.0 ? (byte)0 : (d10 < 0.0 ? (byte)-1 : 1);
            }
            if (d9 < 0) {
                double d11;
                block24: {
                    try {
                        double d12 = aABB.minZ - vec3.z;
                        d11 = d12 == 0.0 ? (byte)0 : (d12 < 0.0 ? (byte)-1 : 1);
                        if (callSite == null) break block24;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (d11 >= 0) break block23;
                    Vec3 vec33 = vec3;
                    double d13 = vec33.z - aABB.maxZ;
                    d11 = d13 == 0.0 ? (byte)0 : (d13 < 0.0 ? (byte)-1 : 1);
                }
                if (d11 < 0) {
                    return new Vec3(aABB.minX + (aABB.maxX - aABB.minX) / 2.0, Math.max(aABB.minY, Math.min(vec3.y, aABB.maxY)), aABB.minZ + (aABB.maxZ - aABB.minZ) / 2.0);
                }
            }
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = aABB;
        objectArray2[0] = vec3;
        return t3.a(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    public static Vec3 c(Object[] objectArray) {
        AABB aABB = (AABB)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = aABB;
        objectArray2[0] = vec3;
        return t_.a(objectArray2);
    }
}

