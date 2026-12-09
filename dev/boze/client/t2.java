/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.qt_;
import dev.boze.client.qw_;
import java.lang.invoke.CallSite;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class t2 {
    private static final long a = 138348878462945L;

    public static qt_ a(Object[] objectArray) {
        qt_ qt_2 = (qt_)objectArray[0];
        qt_ qt_3 = (qt_)objectArray[1];
        double d = (Double)objectArray[2];
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = d;
        objectArray2[1] = (double)qt_3.d;
        objectArray2[0] = (double)qt_2.d;
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = d;
        objectArray3[1] = (double)qt_3.e;
        objectArray3[0] = (double)qt_2.e;
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = d;
        objectArray4[1] = (double)qt_3.f;
        objectArray4[0] = (double)qt_2.f;
        return new qt_((int)t2.a(objectArray2), (int)t2.a(objectArray3), (int)t2.a(objectArray4));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static qt_ b(Object[] objectArray) {
        float[] fArray;
        float[] fArray2;
        long l;
        double d;
        block13: {
            float f;
            block12: {
                long l10 = (Long)objectArray[0];
                qt_ qt_2 = (qt_)objectArray[1];
                qt_ qt_3 = (qt_)objectArray[2];
                d = (Double)objectArray[3];
                long l11 = l10 = a ^ l10;
                long l12 = l11 ^ 0x1E805301F074L;
                l = l11 ^ 0x1447685E3F0EL;
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = qt_2.f;
                objectArray2[2] = l12;
                objectArray2[1] = qt_2.e;
                objectArray2[0] = qt_2.d;
                fArray2 = qw_.a(objectArray2);
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = qt_3.f;
                objectArray3[2] = l12;
                objectArray3[1] = qt_3.e;
                objectArray3[0] = qt_3.d;
                fArray = qw_.a(objectArray3);
                CallSite callSite = StringDecryptor.a("r", (long)-2422262001775803024L, (long)l10);
                try {
                    if (!(fArray[0] - fArray2[0] > 0.5f)) break block12;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                fArray2[0] = fArray2[0] + 1.0f;
                break block13;
            }
            try {
                f = fArray2[0] - fArray[0];
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (f > 0.5f) {
                fArray[0] = fArray[0] + 1.0f;
            }
        }
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = d;
        objectArray4[1] = (double)fArray[0];
        objectArray4[0] = (double)fArray2[0];
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = d;
        objectArray5[1] = (double)fArray[1];
        objectArray5[0] = (double)fArray2[1];
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = d;
        objectArray6[1] = (double)fArray[2];
        objectArray6[0] = (double)fArray2[2];
        Object[] objectArray7 = new Object[4];
        objectArray7[3] = t2.a(objectArray6);
        objectArray7[2] = t2.a(objectArray5);
        objectArray7[1] = t2.a(objectArray4) * 360.0;
        objectArray7[0] = l;
        int[] nArray = qw_.a(objectArray7);
        return new qt_(nArray[0], nArray[1], nArray[2]);
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    public static Vec3 c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Entity entity = (Entity)objectArray[1];
        long l10 = (l = a ^ l) ^ 0x6CF59B84BD4FL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = entity;
        Vec3 vec3 = t2.a(objectArray2);
        return vec3.add(0.0, entity.getEyeHeight(entity.getPose()), 0.0);
    }

    // removed duplicate method

    // removed duplicate method
}

