/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dC;
import dev.boze.client.j9;
import dev.boze.client.r3;
import dev.boze.client.r4;
import dev.boze.client.r5;
import dev.boze.client.r6;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class r8
implements j9 {
    private List a = new ArrayList();
    private static final long b = 131840248869621L;
    private static final Map e = new HashMap(13);

    public r3 a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        return (r3)this.a.get(n);
    }

    // removed duplicate method

    public void b(Object[] objectArray) {
        r3 r32 = (r3)objectArray[0];
        r3 r34 = r32;
        this.a.removeIf(r33 -> {
            r3 r34;
            CallSite callSite;
            block7: {
                long l = b ^ 0x53A0C958AD29L;
                callSite = StringDecryptor.a("r", (long)-2782739805499311691L, (long)l);
                try {
                    r34 = r33;
                    if (callSite != false) break block7;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        throw new RuntimeException(matchException2);
                    }
                }
                {
                    if (r34.a(new Object[0]) != r34.a(new Object[0])) return false;
                }
                r34 = r33;
            }
            try {
                boolean bl = r34.a().equalsIgnoreCase(r34.a());
                if (callSite != false) return bl;
                if (!bl) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.a.add(r32);
    }

    // removed duplicate method

    public void c(Object[] objectArray) {
        r3 r32 = (r3)objectArray[0];
        this.a.remove(r32);
    }

    // removed duplicate method

    // removed duplicate method

    @Override
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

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

