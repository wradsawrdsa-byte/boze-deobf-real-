/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.Gson;
import dev.boze.client.StringDecryptor;
import dev.boze.client.sl_;
import dev.boze.client.sm_;
import dev.boze.client.so_;
import dev.boze.client.uc_;
import dev.boze.client.wC;
import java.lang.invoke.CallSite;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class sk_ {
    public static wC a;
    private static final long b;
    private static final Map e;

    public static void a(Object[] objectArray) {
        a = new wC();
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

    static {
        b = 43900350879814L;
        e = new HashMap(13);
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

