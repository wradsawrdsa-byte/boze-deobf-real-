/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.joml.Vector3d;

public class pP {
    public final int a;
    public Vector3d b;
    public long c;
    private static final long d = 140353390324724L;
    private static final long e;

    public pP(int n, Vector3d vector3d) {
        this.a = n;
        this.b = new Vector3d(vector3d);
        this.c = System.currentTimeMillis();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Vector3d vector3d = (Vector3d)objectArray[1];
        l = d ^ l;
        double d = this.b.distance(vector3d);
        long l10 = System.currentTimeMillis() - this.c;
        CallSite callSite = StringDecryptor.a("r", (long)7055524912879987313L, (long)l);
        double d9 = d - 1.0;
        double d10 = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
        if (callSite != false) {
            block8: {
                try {
                    if (d10 < 0) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.b.set(vector3d);
                this.c = System.currentTimeMillis();
                return false;
            }
            long l11 = l10 - e;
            d10 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        }
        if (callSite == false) return (boolean)d10;
        if (d10 > 0) {
            d10 = 1.0;
            return (boolean)d10;
        }
        d10 = 0.0;
        return (boolean)d10;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = d ^ 0x1D2877D146CEL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 6797660538489096750L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                e = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

