/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import java.awt.Desktop;
import java.lang.invoke.CallSite;
import java.net.URI;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class sX {
    private static final long a = 17334915917997L;
    private static final Map d = new HashMap(13);

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        String string;
        block11: {
            String string2;
            string = (String)objectArray[0];
            long l = (Long)objectArray[1];
            l = a ^ l;
            callSite = StringDecryptor.a("r", (long)-5883947226488559601L, (long)l);
            try {
                string2 = System.getProperty("os.name").toLowerCase(Locale.ROOT);
                bl = string2.contains("win");
                if (callSite != false) break block11;
            }
            catch (Exception exception) {
                // empty catch block
                return;
            }
            if (bl) {
                new ProcessBuilder("rundll32", "url.dll,FileProtocolHandler", string).start();
                return;
            }
            bl = string2.contains("mac");
        }
        if (bl) {
            new ProcessBuilder("open", string).start();
            if (callSite == false) return;
        }
        new ProcessBuilder("xdg-open", string).start();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] var0) {
        Object[] v0 = new Object[0];
        long var1_2 = 0L;
        String var3_1 = null;
        long var4_3 = 0L;
        Object var6_4 = null;
        Object var7_5 = null;
        var3_1 = (String)var0[0];
        var1_2 = (Long)var0[1];
        var4_3 = (var1_2 = sX.a ^ var1_2) ^ 27249488266685L;
        var6_4 = StringDecryptor.a("r", (long)4890896674664959707L, (long)var1_2);
        if (var6_4 == false) { /* pseudo: GOTO lbl11 */ }
        try {
            block7: {
                if (!Desktop.isDesktopSupported()) break block7;
                Desktop.getDesktop().browse(new URI(var3_1));
lbl11:
                // 2 sources

                if (var6_4 != false) return;
            }
            v0 = new Object[2];
            v0[1] = var4_3;
            v0[0] = var3_1;
            sX.a(v0);
            return;
        }
        catch (Exception var7_5) {
            // empty catch block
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

