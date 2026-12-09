/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dL;
import dev.boze.client.th_;
import dev.boze.client.tm_;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.concurrent.ThreadLocalRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.Options;
import net.minecraft.client.player.LocalPlayer;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class tn_
implements MinecraftAccess {
    private dL a = dL.Idle;
    private int b = 0;
    private boolean c = false;
    private static final long d = 30501328480975L;
    private static final long e;

    public boolean a(Object[] objectArray) {
        return this.c;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = d ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-8242930634015508133L, (long)l);
        LocalPlayer localPlayer = tn_.l.player;
        if (callSite != null) {
            try {
                if (localPlayer == null) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            localPlayer = tn_.l.player;
        }
        boolean bl = localPlayer.isVisuallyCrawling();
        if (callSite != null) {
            try {
                if (!bl) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = tn_.l.player.onGround();
        }
        if (callSite == null) return bl;
        if (!bl) return false;
        return true;
    }

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            long l10 = (l = d ^ l) ^ 0x5821124C747DL;
            this.a = dL.Idle;
            this.b = 0;
            CallSite callSite = StringDecryptor.a("r", (long)-1356968860581324309L, (long)l);
            tn_ tn_2 = this;
            if (callSite != null) {
                try {
                    if (!tn_2.c) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                tn_2 = this;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l10;
            objectArray2[0] = false;
            tn_2.e(objectArray2);
        }
    }

    public void d(Object[] objectArray) {
        this.a = dL.Idle;
        this.b = 0;
        this.c = false;
    }

    private void e(Object[] objectArray) {
        Options options;
        long l;
        boolean bl;
        block2: {
            block3: {
                bl = (Boolean)objectArray[0];
                long l10 = (Long)objectArray[1];
                l = (l10 = d ^ l10) ^ 0x4692BEDC625EL;
                this.c = bl;
                CallSite callSite = StringDecryptor.a("r", (long)-893586713004374183L, (long)l10);
                options = tn_.l.options;
                if (callSite == null) break block2;
                if (options != null) break block3;
                return;
            }
            tn_.l.options.keyJump.setDown(bl);
            options = tn_.l.options;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = bl;
        objectArray2[1] = options.keyJump;
        objectArray2[0] = l;
        th_.c(objectArray2);
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = d ^ 0x1FBAFBB5C8B8L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -8225342778369478169L;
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

