/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.du_;
import dev.boze.client.q1;
import dev.boze.client.q7;
import dev.boze.client.sK;
import dev.boze.client.sQ;
import dev.boze.client.sR;
import dev.boze.client.uJ;
import java.io.File;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class p_ {
    private static du_ a;
    private static Map b;
    private static Map c;
    private static Map d;
    private static final long e;
    private static final Map h;

    public static void a(Object[] objectArray) {
        du_ du_2 = (du_)((Object)objectArray[0]);
        a = du_2;
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    public static void b(Object[] objectArray) {
        String string = (String)objectArray[0];
        c.put(a, string);
        d.put(a, false);
    }

    public static void c(Object[] objectArray) {
        d.put(a, true);
    }

    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void d(Object[] objectArray) {
        du_ du_2 = (du_)((Object)objectArray[0]);
        long l = (Long)objectArray[1];
        long l10 = l = e ^ l;
        long l11 = l10 ^ 0x6811301779CEL;
        long l12 = l10 ^ 0x52B1B298A186L;
        long l13 = l10 ^ 0x76A6E8FFD377L;
        long l14 = l10 ^ 0x1B9627DC51B5L;
        int n = (int)(l14 >>> 48);
        int n10 = (int)(l14 << 16 >>> 32);
        int n11 = (int)(l14 << 48 >>> 48);
        long l15 = l10 ^ 0x72393A0A69B0L;
        String string = (String)c.get((Object)du_2);
        CallSite callSite = StringDecryptor.a("r", (long)8970996318041375566L, (long)l);
        if (string == null) {
            string = "lexend";
            c.put(du_2, string);
        }
        if (b.containsKey(string)) return;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = l11;
        objectArray2[2] = ".ttf";
        objectArray2[1] = string;
        objectArray2[0] = sQ.a;
        File file = sR.a(objectArray2);
        if (file == null) {
            c.put(du_2, "lexend");
            if (string.equals("lexend")) return;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l12;
            objectArray3[0] = du_2;
            p_.d(objectArray3);
            return;
        }
        if (!file.exists()) {
            if (!string.equals("lexend")) {
                c.put(du_2, "lexend");
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = l12;
                objectArray4[0] = du_2;
                p_.d(objectArray4);
                return;
            }
            try {
                Object[] objectArray5 = new Object[3];
                objectArray5[2] = file;
                objectArray5[1] = Minecraft.class.getClassLoader().getResourceAsStream("assets/boze/fonts/lexend.ttf");
                objectArray5[0] = l13;
                uJ.a(objectArray5);
            }
            catch (Exception exception) {}
        }
        try {
            b.put(string, new q1((short)n, n10, file, n11));
            return;
        }
        catch (IOException iOException) {
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = l15;
            objectArray6[0] = iOException;
            sK.a(objectArray6);
        }
    }

    static {
        e = 90923159036294L;
        h = new HashMap(13);
        a = du_.WORLD;
        b = new HashMap();
        c = new HashMap();
        d = new HashMap();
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

