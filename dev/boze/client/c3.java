/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.nA;
import dev.boze.client.pA;
import dev.boze.client.pB;
import dev.boze.client.pC;
import dev.boze.client.pD;
import dev.boze.client.pE;
import dev.boze.client.pF;
import dev.boze.client.pG;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class c3
extends Enum {
    public static final c3 Vanilla;
    public static final c3 NCP;
    public static final c3 Grim;
    public static final c3 Ghost;
    public static final c3 BHop;
    public static final c3 OnGround;
    private pA a;
    private static final /* synthetic */ c3[] b;
    private static final long c;
    private static final long d;

    public static c3[] values() {
        return (c3[])b.clone();
    }

    public static c3 valueOf(String string) {
        return Enum.valueOf(c3.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private c3() {
        // pseudo: void var2_-1;
        // pseudo: void var1_-1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public pA a(Object[] objectArray) {
        nA nA2 = (nA)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l = c ^ l;
        long l11 = l10 ^ 0x30CAD7950E08L;
        long l12 = l10 ^ 0x50D07B656EEEL;
        long l13 = l10 ^ 0x34B5FEDCA506L;
        CallSite callSite = StringDecryptor.a("r", (long)6433815541588679507L, (long)l);
        pA pA2 = this.a;
        if (callSite == null) {
            block15: {
                try {
                    if (pA2 != null) break block15;
                }
                catch (MatchException matchException) {
                    try {
                        throw matchException;
                    }
                    catch (MatchException matchException2) {
                        throw StringDecryptor.a("r", (Object)matchException2, (long)6418175381559095101L, (long)l);
                    }
                }
                this.a = switch (this.ordinal()) {
                    default -> throw new MatchException(null, null);
                    case 0 -> new pG(nA2);
                    case 1 -> new pE(l12, nA2);
                    case 2 -> new pD(nA2);
                    case 3 -> new pC(nA2);
                    case 4 -> new pB(nA2, l11);
                    case 5 -> new pF(l13, nA2);
                };
            }
            pA2 = this.a;
        }
        return pA2;
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = 81092191079191L;
        long l = c ^ 0x5E16E39172E4L;
        long l10 = l ^ 0xF205BDCC993L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l11 = 7867159021193445971L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11});
                d = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                Vanilla = new c3("Vanilla", 0);
                NCP = new c3("NCP", 1);
                Grim = new c3("Grim", 2);
                Ghost = new c3("Ghost", 3);
                BHop = new c3("BHop", 4);
                OnGround = new c3("OnGround", 5);
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                b = c3.a(objectArray);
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

