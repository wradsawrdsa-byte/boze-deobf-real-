/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.fX;
import dev.boze.client.g1;
import dev.boze.client.sr_;
import dev.boze.client.st_;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayDeque;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class sq_ {
    public static final sq_ a;
    private final ArrayDeque b = new ArrayDeque();
    private static final long c;
    private static final long d;
    private static final long e;

    private sq_() {
    }

    /*
     * Unable to fully structure code
     */
    private static boolean a(Object[] var0) {
        Object v0 = null;
        Object v1 = null;
        long var1_2 = 0L;
        Object var3_1 = null;
        Object var4_3 = null;
        block5: {
            var3_1 = (ServerboundPlayerActionPacket)var0[0];
            var1_2 = (Long)var0[1];
            var1_2 = sq_.c ^ var1_2;
            var4_3 = StringDecryptor.a("r", (long)-6961485299172720252L, (long)var1_2);
            try {
                v0 = sr_.a[StringDecryptor.a("\u00fd", (Object)var3_1, (long)-6951855431444885445L, (long)var1_2).ordinal()];
                if (var4_3 != false) break;
            }
            catch (MatchException v1) {
                throw StringDecryptor.a("r", (Object)v1, (long)-7204503797082183307L, (long)var1_2);
            }
            {
                // pseudo: switch (v0)
            }
            // 1 sources

            {
                // pseudo: case 1:
                // pseudo: case 2:
                { // pseudo: case 3:
                    v0 = true;
                    break;
                }
                // 1 sources

                { // pseudo: default:
                    v0 = false;
                }
            }
        }
        return v0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l10 = (l = c ^ l) ^ 0x3CCEA28F82L;
        ArrayDeque arrayDeque = sq_.a.b;
        synchronized (arrayDeque) {
            CallSite callSite = StringDecryptor.a("r", (long)86684940475850708L, (long)l);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l10;
            objectArray2[0] = System.currentTimeMillis();
            a.a(objectArray2);
            boolean bl = sq_.a.b.size() + n;
            if (callSite != false) return bl;
            if (bl > (int)d) return false;
            return true;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    // removed duplicate method

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(fX fX2) {
        Packet packet;
        boolean bl;
        long l;
        long l10;
        block13: {
            long l11;
            long l12 = l11 = c ^ 0x5BC81E5955D6L;
            l10 = l12 ^ 0x5C6D81B6CEF6L;
            l = l12 ^ 0x376DF29E8060L;
            Packet packet2 = fX2.c;
            bl = st_.b();
            packet = packet2;
            if (!bl) break;
            {
                if (true) { // pseudo catch (MatchException matchException)
                    throw new RuntimeException(matchException);
                }
            }
            try {
                if (!(packet instanceof ServerboundPlayerActionPacket)) return;
                packet = packet2;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        ServerboundPlayerActionPacket serverboundPlayerActionPacket = (ServerboundPlayerActionPacket)packet;
        try {
            if (!bl) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = serverboundPlayerActionPacket;
            if (!sq_.a(objectArray)) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        long l13 = System.currentTimeMillis();
        ArrayDeque arrayDeque = this.b;
        synchronized (arrayDeque) {
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = l13;
            this.a(objectArray);
            this.b.addLast(l13);
            return;
        }
    }

    @EventHandler
    public void a(g1 g12) {
        sq_.b(new Object[0]);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = 81654849625924L;
        long l = c ^ 0x11F0B38E0D4AL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long l10 = 2911994573080924169L;
        byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
        d = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l11 = -874650037080827209L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11});
                e = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                a = new sq_();
                return;
            }
            byArray5 = byArray5;
            byArray5[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

