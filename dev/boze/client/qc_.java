/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Boze;
import dev.boze.client.StringDecryptor;
import dev.boze.client.q1;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class qc_ {
    public static q1 a;
    private static final long b;
    private static final Map e;

    /*
     * Unable to fully structure code
     */
    public static void a(Object[] var0) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        long var1_1 = 0L;
        long var3_2 = 0L;
        Object var5_3 = null;
        Object var6_4 = null;
        Object var7_5 = null;
        Object var7_6 = null;
        block9: {
            var1_1 = (Long)var0[0];
            var3_2 = (var1_1 = qc_.b ^ var1_1) ^ 6153494450893L;
            var5_3 = StringDecryptor.a("r", (long)-5772977853641043757L, (long)var1_1);
            try {
                if (qc_.a != null) {
                    return;
                }
            }
            catch (IOException v0) {
                throw StringDecryptor.a("r", (Object)v0, (long)-5796415540482560723L, (long)var1_1);
            }
            var6_4 = Minecraft.getInstance().getResourceManager().getResource(Identifier.fromNamespaceAndPath("boze", "fonts/icons.ttf"));
            v1 = var6_4;
            if (var5_3 != null) { /* pseudo: GOTO lbl28 */ }
            {
                if (true) { // pseudo catch (IOException v2)
                    throw StringDecryptor.a("r", (Object)v2, (long)-5796415540482560723L, (long)var1_1);
                }
            }
            try {
                if (!v1.isEmpty()) break block9;
                Boze.a.error("Fonts file missing");
                return;
            }
            catch (IOException v3) {
                throw StringDecryptor.a("r", (Object)v3, (long)-5796415540482560723L, (long)var1_1);
            }
        }
        try {
            v1 = var6_4.get();
lbl28:
            // 2 sources

            var7_5 = ((Resource)v1).open();
            qc_.a = new q1(var3_2, var7_5);
        }
        catch (IOException var7_6) {
            Boze.a.error("Failed to load icons font");
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l = b ^ l;
        long l11 = l10 ^ 0x179011D27AB4L;
        long l12 = l10 ^ 0x3B2BD8846F13L;
        CallSite callSite = StringDecryptor.a("r", (long)-431751696203446989L, (long)l);
        q1 q12 = a;
        if (callSite == null) {
            block6: {
                try {
                    if (q12 != null) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l11;
                qc_.a(objectArray2);
            }
            q12 = a;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l12;
        objectArray3[0] = d;
        q12.k(objectArray3);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        long l10 = l = b ^ l;
        long l11 = l10 ^ 0xCDFE08F9757L;
        long l12 = l10 ^ 0x329BCA92E6B3L;
        CallSite callSite = StringDecryptor.a("r", (long)1720664578679040208L, (long)l);
        q1 q12 = a;
        if (callSite == null) {
            block6: {
                try {
                    if (q12 != null) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l11;
                qc_.a(objectArray2);
            }
            q12 = a;
        }
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l12;
        objectArray3[1] = true;
        objectArray3[0] = d;
        q12.j(objectArray3);
    }

    public static void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = b ^ l) ^ 0x673B8755166DL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        a.n(objectArray2);
    }
    // removed duplicate method

    static {
        b = 79938816978772L;
        e = new HashMap(13);
        a = null;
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

