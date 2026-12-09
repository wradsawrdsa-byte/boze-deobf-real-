/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.RotationEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.lO;
import dev.boze.client.uD;
import dev.boze.client.uz_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;

public class oM
implements MinecraftAccess {
    private static final long a = 42340614800452L;
    private static final long b;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=10000)
    public void a(RotationEvent rotationEvent) {
        AABB aABB;
        long l;
        long l10;
        long l11;
        block28: {
            lO lO2;
            AABB aABB2;
            boolean bl;
            long l12;
            long l13 = l12 = a ^ 0x59DB5B86AD6L;
            l11 = l13 ^ 0x2F0E9FFC6CB8L;
            long l14 = l13 ^ 0x4E1222100A7EL;
            l10 = l13 ^ 0x677044BB6ACAL;
            l = l13 ^ 0xEF0FA408FE7L;
            Module[] moduleArray = wo.b();
            try {
                bl = lO.x.m(new Object[0]);
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            {
                if (bl) return;
            }
            if (lO.x.L.a() == false) return;
            Object[] objectArray = new Object[1];
            objectArray[0] = l14;
            aABB = uD.a(objectArray);
            try {
                aABB2 = lO.x.ae;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException3) {
                    try {
                        throw new RuntimeException(matchException3);
                    }
                    catch (MatchException matchException4) {
                        try {
                            throw new RuntimeException(matchException4);
                        }
                        catch (MatchException matchException5) {
                            throw new RuntimeException(matchException5);
                        }
                    }
                }
            }
            {
                if (aABB2 == null) break block28;
                lO2 = lO.x;
            }
            if (lO2.ae.intersects(aABB)) {
                return;
            }
            lO.x.ae = null;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = aABB;
        objectArray[0] = l;
        BlockPos[] blockPosArray = uz_.b(objectArray);
        HashSet<BlockPos> hashSet = new HashSet<BlockPos>(Arrays.asList(blockPosArray));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = hashSet.size();
        int n = this.a(objectArray2);
        Iterator<BlockPos> iterator = hashSet.iterator();
        while (iterator.hasNext()) {
            float f;
            BlockPos blockPos = iterator.next();
            try {
                float f5 = oM.l.level.getBlockState(blockPos).getBlock().getExplosionResistance() - 600.0f;
                f = f5 == 0.0f ? 0 : (f5 > 0.0f ? 1 : -1);
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException6) {
                    throw new RuntimeException(matchException6);
                }
            }
            {
                if (f < 0) continue;
            }
            int n10 = --n;
            if (n10 > 0) {
                continue;
            }
            break block29;
        }
        return;
        {
            block29: {
                if (true) { // pseudo catch (MatchException matchException)
                    throw new RuntimeException(matchException);
                }
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l11;
            objectArray3[0] = true;
            lO.x.n(objectArray3);
            return;
        }
        if (true) { // pseudo catch (MatchException matchException)
            throw new RuntimeException(matchException);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private int a(Object[] objectArray) {
        int n;
        int n10;
        block9: {
            int n11;
            block10: {
                n11 = (Integer)objectArray[0];
                long l = (Long)objectArray[1];
                l = a ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)302112998911630153L, (long)l);
                n10 = n11;
                n = 4;
                if (callSite == null) break block9;
                if (n10 != n) break block10;
                return lO.x.M.a(new Object[0]);
            }
            n10 = n11;
            n = (int)b;
        }
        if (n10 != n) return lO.x.O.a(new Object[0]);
        return lO.x.N.a(new Object[0]);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x53F22375DFB3L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -7718878100121626779L;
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

