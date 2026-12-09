/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.d4;
import dev.boze.client.j9;
import dev.boze.client.uG;
import dev.boze.client.ub_;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class uF
implements j9,
MinecraftAccess {
    public final List a = new ArrayList();
    private static final long b = 79381881729492L;
    private static final Map e = new HashMap(13);
    private static final long f;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        uG uG2;
        block12: {
            long l = (Long)objectArray[0];
            uG2 = (uG)objectArray[1];
            l = b ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-6789275413393233855L, (long)l);
            boolean bl = this.a.contains(uG2);
            if (callSite != false) {
                try {
                    if (bl) {
                        return false;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = this.a.isEmpty();
            }
            if (callSite == false) return bl;
            try {
                if (!bl) break block12;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            uG2.c = true;
        }
        this.a.add(uG2);
        return true;
    }

    // removed duplicate method

    /*
     * Exception decompiling
     */
    // removed duplicate method

    public void b(Object[] objectArray) {
        block4: {
            uG uG2 = (uG)objectArray[0];
            long l = (Long)objectArray[1];
            boolean bl = (Boolean)objectArray[2];
            l = b ^ l;
            Iterator iterator = this.a.iterator();
            CallSite callSite = StringDecryptor.a("r", (long)7841597402449175892L, (long)l);
            while (iterator.hasNext()) {
                uG uG3 = (uG)iterator.next();
                uG3.c = false;
                if (callSite != false) {
                    continue;
                }
                break block4;
            }
            uG2.c = bl;
        }
    }

    // removed duplicate method

    public void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = b ^ l) ^ 0x748DE3FE7E9AL;
        Iterator iterator = this.a.iterator();
        CallSite callSite = StringDecryptor.a("r", (long)-5319422925593821269L, (long)l);
        while (iterator.hasNext()) {
            uG uG2 = (uG)iterator.next();
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l10;
            objectArray2[0] = uG2;
            this.d(objectArray2);
            if (callSite != false) continue;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void d(Object[] objectArray) {
        uG uG2;
        block5: {
            uG uG3;
            block6: {
                uG3 = (uG)objectArray[0];
                long l = (Long)objectArray[1];
                l = b ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)8747012709554057445L, (long)l);
                uG2 = uG3;
                if (callSite == false) break block5;
                if (uG2.f != d4.CHECKING) break block6;
                return;
            }
            uG2 = uG3;
        }
        uG uG4 = uG2;
        ub_.b(new Object[]{() -> {
            long l = b ^ 0x67CD6B1CC198L;
            long l10 = l ^ 0x2373E598003AL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)f;
            objectArray[0] = l10;
            uG4.a(objectArray);
        }});
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = b ^ 0x3854B9B9FCE4L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -2859169230661004728L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                f = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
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

