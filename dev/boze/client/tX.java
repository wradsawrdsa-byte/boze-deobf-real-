/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class tX {
    private static final long a = 77527651749820L;

    public static double a(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        AABB aABB = (AABB)objectArray[1];
        double d = Mth.clamp(vec3.x(), aABB.minX, aABB.maxX);
        double d9 = Mth.clamp(vec3.y(), aABB.minY, aABB.maxY);
        double d10 = Mth.clamp(vec3.z(), aABB.minZ, aABB.maxZ);
        double d11 = d - vec3.x();
        double d12 = d9 - vec3.y();
        double d13 = d10 - vec3.z();
        return Math.sqrt(d11 * d11 + d12 * d12 + d13 * d13);
    }

    // removed duplicate method

    public static Vec3 b(Object[] objectArray) {
        AABB aABB = (AABB)objectArray[0];
        AABB aABB2 = (AABB)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = (l = a ^ l) ^ 0x5D94096C5C61L;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = aABB2.maxX;
        objectArray2[3] = aABB2.minX;
        objectArray2[2] = aABB.maxX;
        objectArray2[1] = aABB.minX;
        objectArray2[0] = l10;
        double d = tX.b(objectArray2);
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = aABB2.maxY;
        objectArray3[3] = aABB2.minY;
        objectArray3[2] = aABB.maxY;
        objectArray3[1] = aABB.minY;
        objectArray3[0] = l10;
        double d9 = tX.b(objectArray3);
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = aABB2.maxZ;
        objectArray4[3] = aABB2.minZ;
        objectArray4[2] = aABB.maxZ;
        objectArray4[1] = aABB.minZ;
        objectArray4[0] = l10;
        double d10 = tX.b(objectArray4);
        return new Vec3(d, d9, d10);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method
}

