/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.ModeOption;
import dev.boze.client.a5;
import dev.boze.client.a6;
import dev.boze.client.fW;
import dev.boze.client.gt_;
import dev.boze.client.kk_;
import dev.boze.client.r1;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;

public class km_
extends kk_ {
    public static final km_ U;
    private final ModeOption V;
    private int W;
    private static final long X;
    private static final Map mb;
    private static final long nb;

    public km_() {
        long l;
        long l10 = l = X ^ 0x16E9743DB8C8L;
        long l11 = l10 ^ 0x39E1D28A8351L;
        long l12 = l10 ^ 0x66081B8F3102L;
        super("ClientPackets", l12, "Graphs outbound packets");
        this.V = new ModeOption("Mode", a5.Second, "Count per tick or per second");
        Object[] objectArray = new Object[2];
        objectArray[1] = true;
        objectArray[0] = l11;
        this.K.a(objectArray);
    }

    @EventHandler
    public void a(fW fW2) {
        long l = X ^ 0x6783CED25802L;
        String string = a6.b();
        km_ km_2 = this;
        ++km_2.W;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gt_ gt_2) {
        long l;
        block21: {
            long l10;
            long l11 = l10 = X ^ 0x714DCA774A1AL;
            long l12 = l11 ^ 0x66ED5E10DDCL;
            l = l11 ^ 0x715355FCC2ADL;
            String string = a6.b();
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            if (!r1.a(objectArray)) {
                return;
            }
            try {
                if (this.V.a() != a5.Second) break block21;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Minecraft minecraft = km_.l;
            if (minecraft.player.tickCount % (int)nb != 0) return;
            try {
                if (km_.l.getConnection() == null) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (km_.l.getConnection().getConnection() == null) {
                return;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l;
            objectArray2[0] = (double)km_.l.getConnection().getConnection().getAverageSentPackets();
            this.a(objectArray2);
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = (double)this.W;
        this.a(objectArray);
        this.W = 0;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        X = 47751968099294L;
        mb = new HashMap(13);
        long l = X ^ 0x6BDD3867B403L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -7610067647653194505L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                nb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                U = new km_();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String d(byte[] byArray) {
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

