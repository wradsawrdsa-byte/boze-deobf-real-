/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.annotations.SerializedName;
import dev.boze.client.StringDecryptor;
import dev.boze.client.sc_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

public class sb_ {
    @SerializedName(value="items")
    private sc_[] a;
    private static final long b = 87332258145102L;
    private static final Map e = new HashMap(13);

    private sb_() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-7470735773486876538L, (long)l);
        if (this.a == null) {
            return false;
        }
        boolean bl = false;
        boolean bl2 = false;
        for (sc_ sc_2 : this.a) {
            if (sc_2.a.equals("product_minecraft")) {
                bl = true;
                continue;
            }
            if (!sc_2.a.equals("game_minecraft")) continue;
            bl2 = true;
        }
        if (!bl) return false;
        if (!bl2) return false;
        return true;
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

