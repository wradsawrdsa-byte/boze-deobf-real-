/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import java.io.File;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class sW {
    private static final long a = 106337979713536L;
    private static final Map d = new HashMap(13);

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        File file;
        block11: {
            String string;
            long l = (Long)objectArray[0];
            file = (File)objectArray[1];
            l = a ^ l;
            callSite = StringDecryptor.a("r", (long)-8953870028374669846L, (long)l);
            try {
                string = System.getProperty("os.name").toLowerCase(Locale.ROOT);
                bl = string.contains("win");
                if (callSite != false) break block11;
            }
            catch (Exception exception) {
                // empty catch block
                return;
            }
            if (bl) {
                Runtime.getRuntime().exec("explorer " + file.getAbsolutePath());
                return;
            }
            bl = string.contains("mac");
        }
        if (bl) {
            Runtime.getRuntime().exec("open " + file.getAbsolutePath());
            if (callSite == false) return;
        }
        Runtime.getRuntime().exec("xdg-open " + file.getAbsolutePath());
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

