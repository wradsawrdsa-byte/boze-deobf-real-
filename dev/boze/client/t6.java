/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class t6
implements MinecraftAccess {
    private static final long a = 125638608129384L;

    public static Vec3 a(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        return entity.position().add(0.0, entity.getEyeHeight(entity.getPose()), 0.0);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static float[] b(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        Vec3 vec32 = (Vec3)objectArray[1];
        long l = (Long)objectArray[2];
        l = a ^ l;
        double d = vec32.x - vec3.x;
        double d9 = (vec32.y - vec3.y) * -1.0;
        double d10 = vec32.z - vec3.z;
        double d11 = Mth.sqrt((float)(d * d + d10 * d10));
        CallSite callSite = StringDecryptor.a("r", (long)-4449773920684140243L, (long)l);
        float f = (float)Mth.wrapDegrees(Math.toDegrees(Math.atan2(d10, d)) - 90.0);
        float f5 = (float)Mth.wrapDegrees(Math.toDegrees(Math.atan2(d9, d11)));
        if (f5 > 90.0f) {
            f5 = 90.0f;
            return new float[]{f, f5};
        } else {
            if (!(f5 < -90.0f)) return new float[]{f, f5};
            f5 = -90.0f;
        }
        return new float[]{f, f5};
    }
}

