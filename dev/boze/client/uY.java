/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.fV;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class uY {
    private static final float[] a;
    private static int b;
    private static long c;
    private static final long d;
    private static final long[] e;
    private static final Long[] f;
    private static final Map g;

    @EventHandler
    public static void a(fV fV2) {
        long l = d ^ 0x7E8E947B7A25L;
        long l10 = l ^ 0x3C07A225DDBCL;
        try {
            if (fV2.c instanceof ClientboundSetTimePacket) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                uY.b(objectArray);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    public static void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        b = 0;
        c = 0L;
        Arrays.fill(a, 0.0f);
    }

    /*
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
    public static float b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = d ^ l;
        float f = 20.0f;
        float[] fArray = a;
        int n = fArray.length;
        int n10 = 0;
        CallSite callSite = StringDecryptor.a("r", (long)2012856688513411661L, (long)l);
        while (true) {
            block14: {
                if (n10 >= n) {
                    return Mth.clamp(f, 0.0f, 20.0f);
                }
                float f5 = fArray[n10];
                try {
                    if (!(f5 > 0.0f)) break block14;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                float f10 = f5;
                if (!(f10 < f)) break block14;
                f = f5;
            }
            ++n10;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static float c(Object[] objectArray) {
        float f;
        float f5;
        long l;
        block20: {
            l = (Long)objectArray[0];
            l = d ^ l;
            float f10 = 0.0f;
            float[] fArray = a;
            int n = fArray.length;
            int n10 = 0;
            CallSite callSite = StringDecryptor.a("r", (long)3352726158001463077L, (long)l);
            block15: while (n10 < n) {
                f5 = fArray[n10];
                do {
                    float f11 = f5;
                    CallSite callSite2 = callSite;
                    if (l >= 0L) {
                        if (callSite2 != null) {
                            block21: {
                                try {
                                    f5 = f11;
                                    f = 0.0f;
                                    if (l <= 0L || callSite == null) break block20;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (!(f5 > f)) break block21;
                                float f12 = f11;
                                if (!(f12 > f10)) break block21;
                                f10 = f11;
                            }
                            ++n10;
                        }
                        callSite2 = callSite;
                    }
                    if (callSite2 != null) continue block15;
                    f5 = f10;
                } while (l <= 0L);
            }
            f = 0.0f;
        }
        float f13 = Mth.clamp(f5, f, 20.0f);
        Object object = StringDecryptor.a("r", (long)3227762404329060163L, (long)l);
        if (l >= 0L) {
            if (object == false) return f13;
            object = 2;
        }
        StringDecryptor.a("r", (Object)new int[object], (long)3446365385232203197L, (long)l);
        return f13;
    }

    public static float d(Object[] objectArray) {
        try {
            return Mth.clamp(a[a.length - 1], 0.0f, 20.0f);
        }
        catch (Exception exception) {
            return 20.0f;
        }
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = 33652239652063L;
        long l = d ^ 0x36D551CD6377L;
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
        long l10 = 2178772578695829627L;
        byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
        long l11 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
        g = new HashMap(13);
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray5 = byArray5;
            byArray5[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n = 0;
        String string = "\u00b6\u00c9\u00a1v\u00d8\u00f3\u0010V,\u00c6Oy2c\u000fZ";
        int n10 = "\u00b6\u00c9\u00a1v\u00d8\u00f3\u0010V,\u00c6Oy2c\u000fZ".length();
        int n11 = 0;
        do {
            byte[] byArray6 = string.substring(n11, n11 += 8).getBytes("ISO-8859-1");
            int n12 = n++;
            long l12 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l12 >>> 56), (byte)(l12 >>> 48), (byte)(l12 >>> 40), (byte)(l12 >>> 32), (byte)(l12 >>> 24), (byte)(l12 >>> 16), (byte)(l12 >>> 8), (byte)l12});
            lArray[n12] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[2] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n11 < n10);
        e = lArray;
        f = new Long[2];
        a = new float[(int)l11];
        b = 0;
    }
}

