/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.dv_;
import dev.boze.client.hS;
import java.lang.invoke.CallSite;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class jj_ {
    private static final long a = 76950984564772L;

    public static double a(Object[] objectArray) {
        return hS.a * 4.0;
    }

    public static double b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = a ^ l) ^ 0xEEC0F9079DFL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return dv_.DELETE.a(objectArray2);
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    public static double c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        double d9 = (Double)objectArray[2];
        int n = (Integer)objectArray[3];
        long l10 = (l = a ^ l) ^ 0x1B7F48F690ECL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l10;
        return d + d9 - hS.a * 4.0 - jj_.b(objectArray2) - (double)n * (jj_.b(objectArray3) + jj_.a(new Object[0]));
    }

    public static double d(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        return d + d9 * 0.5;
    }

    // removed duplicate method

    static {
        long l = a ^ 0x6B6A547E007CL;
        if (!jj_.c()) {
            jj_.b((boolean)true);
        }
    }
}

