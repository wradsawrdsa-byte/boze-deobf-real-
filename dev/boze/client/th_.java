/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dI;
import dev.boze.client.ti_;
import dev.boze.client.tk_;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class th_
implements MinecraftAccess {
    private static final boolean[] a;
    private static final boolean[] b;
    private static dI c;
    private static final long d;

    public static void a(Object[] objectArray) {
        block6: {
            int n;
            boolean bl;
            block5: {
                long l = (Long)objectArray[0];
                int n10 = (Integer)objectArray[1];
                bl = (Boolean)objectArray[2];
                l = d ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)3150105902769069943L, (long)l);
                n = n10;
                if (callSite == null) break block5;
                if (n < 0) break block6;
                n = n10;
            }
            if (n < a.length) {
                th_.a[n10] = bl;
            }
        }
    }

    public static void b(Object[] objectArray) {
        block6: {
            int n;
            boolean bl;
            block5: {
                long l = (Long)objectArray[0];
                int n10 = (Integer)objectArray[1];
                bl = (Boolean)objectArray[2];
                l = d ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)1942187963852287540L, (long)l);
                n = n10;
                if (callSite == null) break block5;
                if (n < 0) break block6;
                n = n10;
            }
            if (n < b.length) {
                th_.b[n10] = bl;
            }
        }
    }

    public static void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        KeyMapping keyMapping = (KeyMapping)objectArray[1];
        boolean bl = (Boolean)objectArray[2];
        long l10 = (l = d ^ l) ^ 0x7DAC26E8BA70L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = bl;
        objectArray2[1] = tk_.a(new Object[]{keyMapping});
        objectArray2[0] = l10;
        th_.a(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void d(Object[] objectArray) {
        block6: {
            dI dI2 = (dI)((Object)objectArray[0]);
            long l = (Long)objectArray[1];
            long l10 = (l = d ^ l) ^ 0x87B7D355526L;
            CallSite callSite = StringDecryptor.a("r", (long)7599609051232935351L, (long)l);
            dI dI3 = c;
            if (callSite != null) {
                try {
                    if (dI3 == dI2) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                GLFW.glfwSetCursor((long)th_.l.getWindow().handle(), (long)dI2.a(objectArray2));
                dI3 = dI2;
            }
            c = dI3;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = 139390611825698L;
        long l = d ^ 0x3EE074A34E7EL;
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
        long[] lArray = new long[2];
        int n = 0;
        String string = "R_\u0018z\u008a\u0089\u00b5\u00ceg\u00eb\u00ab\u0092\u00e0\u00f8\u00bcj";
        int n10 = "R_\u0018z\u008a\u0089\u00b5\u00ceg\u00eb\u00ab\u0092\u00e0\u00f8\u00bcj".length();
        int n11 = 0;
        do {
            byte[] byArray3 = string.substring(n11, n11 += 8).getBytes("ISO-8859-1");
            int n12 = n++;
            long l10 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
            lArray[n12] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n11 < n10);
        a = new boolean[(int)lArray[0]];
        b = new boolean[(int)lArray[1]];
        c = dI.Normal;
    }
}

