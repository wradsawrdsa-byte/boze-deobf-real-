/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.t9;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class t0 {
    private static final long a = 73542872843294L;
    private static final long b;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Vec3 a(Object[] objectArray) {
        double d;
        Vec3 vec3 = (Vec3)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        float f5 = ((Float)objectArray[2]).floatValue();
        boolean bl = (Boolean)objectArray[3];
        long l = (Long)objectArray[4];
        l = a ^ l;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = Float.valueOf(f);
        objectArray2[0] = Float.valueOf(f5);
        Vec3 vec32 = t9.a(objectArray2);
        float f10 = f5 * ((float)Math.PI / 180);
        double d9 = Math.sqrt(vec32.x * vec32.x + vec32.z * vec32.z);
        double d10 = vec3.horizontalDistance();
        double d11 = vec32.length();
        double d12 = Math.cos(f10);
        d12 = d12 * d12 * Math.min(1.0, d11 / 0.4);
        CallSite callSite = StringDecryptor.a("r", (long)5935504818250811725L, (long)l);
        vec3 = vec3.add(0.0, 0.08 * (-1.0 + d12 * 0.75), 0.0);
        double d13 = vec3.y - 0.0;
        double d14 = d13 == 0.0 ? 0 : (d13 < 0.0 ? -1 : 1);
        if (callSite != null) {
            float f11;
            block23: {
                try {
                    if (d14 >= 0) break block23;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                double d15 = d9 - 0.0;
                double d16 = d15 == 0.0 ? 0 : (d15 > 0.0 ? 1 : -1);
                if (d16 > 0) {
                    d = vec3.y * -0.1 * d12;
                    vec3 = vec3.add(vec32.x * d / d9, d, vec32.z * d / d9);
                }
            }
            d14 = (f11 = f10 - 0.0f) == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
        }
        if (callSite != null) {
            double d17;
            block24: {
                try {
                    if (d14 >= 0) break block24;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                double d18 = d9 - 0.0;
                double d19 = d18 == 0.0 ? 0 : (d18 > 0.0 ? 1 : -1);
                if (d19 > 0) {
                    d = d10 * (double)(-Mth.sin(f10)) * 0.04;
                    vec3 = vec3.add(-vec32.x * d / d9, d * 3.2, -vec32.z * d / d9);
                }
            }
            d14 = (d17 = d9 - 0.0) == 0.0 ? 0 : (d17 > 0.0 ? 1 : -1);
        }
        if (callSite != null) {
            if (d14 > 0) {
                vec3 = vec3.add((vec32.x / d9 * d10 - vec3.x) * 0.1, 0.0, (vec32.z / d9 * d10 - vec3.z) * 0.1);
            }
            vec3 = vec3.multiply(0.99f, 0.98f, 0.99f);
            d14 = (double)bl;
        }
        if (d14 == false) return vec3;
        return vec3.add(vec32.x * 0.1 + (vec32.x * 1.5 - vec3.x) * 0.5, vec32.y * 0.1 + (vec32.y * 1.5 - vec3.y) * 0.5, vec32.z * 0.1 + (vec32.z * 1.5 - vec3.z) * 0.5);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x3AA9CCFF1CA1L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 2439383802274213320L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

