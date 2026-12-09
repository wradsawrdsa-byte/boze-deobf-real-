/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.gT;
import dev.boze.client.n8;
import dev.boze.client.qk_;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.phys.Vec3;

public class pT {
    private final Vec3 a;
    private final Timer b;
    public final n8 c;
    private static final long d = 46192343312054L;
    private static final long e;

    public pT(n8 n82, Vec3 vec3) {
        n8 n83 = n82;
        Objects.requireNonNull(n83);
        this.c = n83;
        this.b = new Timer();
        this.a = vec3;
        this.b.a(new Object[0]);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        CallSite callSite;
        long l;
        int n = (Integer)objectArray[0];
        gT gT2 = (gT)objectArray[1];
        qk_ qk_2 = (qk_)objectArray[2];
        int n10 = (Integer)objectArray[3];
        int n11 = (Integer)objectArray[4];
        long l10 = l = ((long)n << 48 | (long)n10 << 48 >>> 16 | (long)n11 << 32 >>> 32) ^ d;
        long l11 = l10 ^ 0x56F9F8679FA5L;
        long l12 = l10 ^ 0x72E4A3CA5D8BL;
        CallSite callSite2 = StringDecryptor.a("r", (long)959866331476854473L, (long)l);
        Timer timer = this.b;
        if (callSite2 != false) {
            try {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = (double)(this.c.H.a(new Object[0]).floatValue() * 1000.0f);
                objectArray2[0] = l12;
                if (timer.a(objectArray2)) {
                    return true;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            timer = this.b;
        }
        float f = (float)timer.b(new Object[0]) / (this.c.H.a(new Object[0]).floatValue() * 1000.0f);
        float f5 = f * this.c.L.a(new Object[0]).floatValue();
        float f10 = this.c.G.a((Object[])new Object[0]).c;
        int n12 = this.c.J.a().booleanValue();
        if (callSite2 != false) {
            if (n12 != 0) {
                f10 *= 1.0f - f;
            }
            n12 = 0;
        }
        int n13 = n12;
        do {
            if (n13 >= (int)e) return false;
            double d = this.a.x + Math.sin(Math.toRadians(n13)) * (double)this.c.K.a(new Object[0]).floatValue() * 0.5;
            double d9 = this.a.z + Math.cos(Math.toRadians(n13)) * (double)this.c.K.a(new Object[0]).floatValue() * 0.5;
            double d10 = this.a.y + (double)f5;
            double d11 = this.a.x + Math.sin(Math.toRadians(n13 + 1)) * (double)this.c.K.a(new Object[0]).floatValue() * 0.5;
            double d12 = this.a.z + Math.cos(Math.toRadians(n13 + 1)) * (double)this.c.K.a(new Object[0]).floatValue() * 0.5;
            double d13 = this.a.y + (double)f5;
            Object[] objectArray3 = new Object[10];
            objectArray3[9] = Float.valueOf(f10);
            objectArray3[8] = Float.valueOf(f10);
            objectArray3[7] = this.c.G.a((Object[])new Object[0]).b;
            objectArray3[6] = d12;
            objectArray3[5] = l11;
            objectArray3[4] = d13;
            objectArray3[3] = d11;
            objectArray3[2] = d9;
            objectArray3[1] = d10;
            objectArray3[0] = d;
            gT2.d.p(objectArray3);
            callSite = callSite2;
            if (n11 >= 0) continue;
            if (callSite != false) {
                block17: {
                    try {
                        if (qk_2 == null) break block17;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray4 = new Object[10];
                    objectArray4[9] = Float.valueOf(f10);
                    objectArray4[8] = Float.valueOf(f10);
                    objectArray4[7] = this.c.G.a((Object[])new Object[0]).b;
                    objectArray4[6] = d12;
                    objectArray4[5] = l11;
                    objectArray4[4] = d13;
                    objectArray4[3] = d11;
                    objectArray4[2] = d9;
                    objectArray4[1] = d10;
                    objectArray4[0] = d;
                    qk_2.p(objectArray4);
                }
                ++n13;
            }
            callSite = callSite2;
        } while (callSite != false);
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = d ^ 0x7B90548B395FL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -6304711247993124668L;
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

