/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.wc_;
import java.lang.invoke.CallSite;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class t1 {
    private static final long a = 16915934438224L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static double a(Object[] objectArray) {
        double d;
        double d9;
        block9: {
            long l = (Long)objectArray[0];
            Player player = (Player)objectArray[1];
            Vec3 vec3 = (Vec3)objectArray[2];
            l = a ^ l;
            d9 = player.getGravity();
            CallSite callSite = StringDecryptor.a("r", (long)-722732838759026966L, (long)l);
            d = vec3.y;
            if (callSite == null) return d;
            try {
                if (!(d <= 0.0)) break block9;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (player.hasEffect(MobEffects.SLOW_FALLING)) {
                return Math.min(d9, 0.01);
            }
        }
        d = d9;
        return d;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    public static Vec3 b(Object[] objectArray) {
        wc_ wc_2 = (wc_)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        return new Vec3(Mth.clamp(vec3.x, wc_2.bQ(), wc_2.bT()), Mth.clamp(vec3.y, wc_2.bR(), wc_2.bU()), Mth.clamp(vec3.z, wc_2.bS(), wc_2.bV()));
    }

    public static Vec3 c(Object[] objectArray) {
        long l;
        int n = (Integer)objectArray[0];
        wc_ wc_2 = (wc_)objectArray[1];
        Vec3 vec3 = (Vec3)objectArray[2];
        int n10 = (Integer)objectArray[3];
        double d = (Double)objectArray[4];
        int n11 = (Integer)objectArray[5];
        double d9 = (Double)objectArray[6];
        long l10 = l = ((long)n << 32 | (long)n10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x4D32B4CBB1A7L;
        long l12 = l10 ^ 0x329A0B2DF074L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = l12;
        objectArray2[2] = d;
        objectArray2[1] = wc_2;
        objectArray2[0] = vec3;
        Vec3 vec32 = t1.d(objectArray2);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l11;
        objectArray3[1] = wc_2;
        objectArray3[0] = vec32;
        double d10 = t1.b(objectArray3);
        if (d10 <= 1.0E-9) {
            return null;
        }
        Vec3 vec33 = vec32.scale(Math.min(d10, d9));
        return new Vec3(Mth.clamp(vec33.x, wc_2.bQ(), wc_2.bT()), Mth.clamp(vec33.y, wc_2.bR(), wc_2.bU()), Mth.clamp(vec33.z, wc_2.bS(), wc_2.bV()));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static Vec3 d(Object[] objectArray) {
        double d;
        double d9;
        Vec3 vec3;
        double d10;
        Vec3 vec32;
        block16: {
            block17: {
                vec32 = (Vec3)objectArray[0];
                wc_ wc_2 = (wc_)objectArray[1];
                double d11 = (Double)objectArray[2];
                long l = (Long)objectArray[3];
                long l10 = (l = a ^ l) ^ 0x6669786FCC71L;
                d10 = Math.toRadians(d11);
                CallSite callSite = StringDecryptor.a("r", (long)-7778247739458564324L, (long)l);
                if (d10 <= 1.0E-6) {
                    return vec32;
                }
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = l10;
                objectArray2[2] = wc_2.bT();
                objectArray2[1] = wc_2.bQ();
                objectArray2[0] = vec32.x;
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = l10;
                objectArray3[2] = wc_2.bU();
                objectArray3[1] = wc_2.bR();
                objectArray3[0] = vec32.y;
                Object[] objectArray4 = new Object[4];
                objectArray4[3] = l10;
                objectArray4[2] = wc_2.bV();
                objectArray4[1] = wc_2.bS();
                objectArray4[0] = vec32.z;
                Vec3 vec33 = new Vec3(t1.d(objectArray2), t1.d(objectArray3), t1.d(objectArray4));
                double d12 = vec33.length();
                if (d12 <= 1.0E-9) {
                    return vec32;
                }
                vec3 = vec33.scale(1.0 / d12);
                d9 = Math.acos(Mth.clamp(vec3.dot(vec32), -1.0, 1.0));
                d = d9 == d10 ? 0 : (d9 < d10 ? -1 : 1);
                if (callSite == null) break block16;
                if (d > 0) break block17;
                return vec3;
            }
            double d13 = d9 - Math.PI;
            d = d13 == 0.0 ? 0 : (d13 > 0.0 ? 1 : -1);
        }
        if (d >= 0) {
            return vec32;
        }
        double d14 = d10 / d9;
        double d15 = Math.sin(d9);
        return vec32.scale(Math.sin((1.0 - d14) * d9) / d15).add(vec3.scale(Math.sin(d14 * d9) / d15));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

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
    private static double e(Object[] objectArray) {
        double d;
        long l = (Long)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        int n = (Integer)objectArray[2];
        l = a ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)2034534313055864622L, (long)l);
        int n10 = n;
        if (callSite != null) {
            block8: {
                try {
                    if (n10 != 0) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                d = vec3.x;
                return d;
            }
            n10 = n;
        }
        if (n10 == 1) {
            d = vec3.y;
            return d;
        }
        d = vec3.z;
        return d;
    }
}

