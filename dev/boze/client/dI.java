/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.lwjgl.glfw.GLFW;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class dI
extends Enum {
    public static final dI Normal;
    public static final dI IBeam;
    private boolean a;
    private long b;
    private static final /* synthetic */ dI[] c;
    private static final long d;
    private static final long e;

    public static dI[] values() {
        return (dI[])c.clone();
    }

    public static dI valueOf(String string) {
        return Enum.valueOf(dI.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private dI() {
        // pseudo: void var2_-1;
        // pseudo: void var1_-1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public long a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = d ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)3572504385374995796L, (long)l);
        dI dI2 = this;
        if (callSite != null) {
            block14: {
                dI dI3;
                if (!dI2.a) {
                }
                break block14;
                try {
                    dI3 = this;
                }
                catch (MatchException matchException) {
                    try {
                        throw matchException;
                    }
                    catch (MatchException matchException2) {
                        throw StringDecryptor.a("r", (Object)matchException2, (long)3591736037998492581L, (long)l);
                    }
                }
                switch (dI3.ordinal()) {
                    case 1: {
                        this.b = GLFW.glfwCreateStandardCursor((int)((int)e));
                        break;
                    }
                }
                this.a = true;
            }
            dI2 = this;
        }
        return dI2.b;
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = 36962881572293L;
        long l = d ^ 0x449379528379L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 6835475933337811672L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                e = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                Normal = new dI("Normal", 0);
                IBeam = new dI("IBeam", 1);
                c = dI.a(new Object[0]);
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

