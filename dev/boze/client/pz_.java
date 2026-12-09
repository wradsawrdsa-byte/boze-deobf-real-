/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.nz_;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class pz_
implements MinecraftAccess {
    private final nz_ a;
    private boolean b = false;
    private boolean c = false;
    private boolean d = true;
    private float e = 40.0f;
    private double f = 0.0;
    private double g = 0.0;
    private int h = 0;
    private static final long i = 121304670744632L;
    private static final Map m = new HashMap(13);
    private static final long n;

    public pz_(nz_ nz_2) {
        this.a = nz_2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = i ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-1262467616436304956L, (long)l);
        boolean bl = this.b;
        if (callSite == false) {
            try {
                if (!bl) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = this.c;
        }
        if (callSite != false) return bl;
        if (!bl) return false;
        return true;
    }

    public boolean b(Object[] objectArray) {
        return this.b;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    private boolean c(Object[] objectArray) {
        double d;
        Vec3 vec3;
        block5: {
            double d9;
            block4: {
                int n = (Integer)objectArray[0];
                long l = (Long)objectArray[1];
                l = i ^ l;
                vec3 = pz_.l.player.getEyePosition();
                CallSite callSite = StringDecryptor.a("r", (long)723020197556234166L, (long)l);
                d = Math.min((double)n + 1.0, (double)pz_.l.level.getMaxY() + 1.0);
                double d10 = d - vec3.y;
                d9 = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
                if (callSite != false) break block4;
                if (d9 > 0) break block5;
                d9 = 1.0;
            }
            return (boolean)d9;
        }
        BlockHitResult blockHitResult = pz_.l.level.clip(new ClipContext(vec3, new Vec3(vec3.x, d, vec3.z), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, pz_.l.player));
        boolean bl = ((HitResult)blockHitResult).getType() == HitResult.Type.MISS;
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = i ^ 0x1E159B0B1305L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 1069738885595576055L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                pz_.n = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n10 = byArray.length;
        char[] cArray = new char[n10];
        for (int i = 0; i < n10; ++i) {
            char c;
            int n11 = 0xFF & byArray[i];
            if (n11 < 192) {
                cArray[n++] = (char)n11;
                continue;
            }
            if (n11 < 224) {
                c = (char)((char)(n11 & 0x1F) << 6);
                n11 = byArray[++i];
                c = (char)(c | (char)(n11 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n10 - 2) continue;
            c = (char)((char)(n11 & 0xF) << 12);
            n11 = byArray[++i];
            c = (char)(c | (char)(n11 & 0x3F) << 6);
            n11 = byArray[++i];
            c = (char)(c | (char)(n11 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

