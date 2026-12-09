/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.annotations.SerializedName;
import dev.boze.client.StringDecryptor;
import dev.boze.client.sp_;
import java.lang.invoke.CallSite;

public class so_ {
    @SerializedName(value="properties")
    public sp_[] a;
    private static final long b = 130014631044916L;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public String a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = b ^ l;
        sp_[] sp_Array = this.a;
        CallSite callSite = StringDecryptor.a("r", (long)5550330503923772882L, (long)l);
        int n = sp_Array.length;
        int n10 = 0;
        while (n10 < n) {
            block6: {
                block7: {
                    sp_ sp_2 = sp_Array[n10];
                    if (callSite != false) break block6;
                    if (!sp_2.a.equals(string)) break block7;
                    return sp_2.b;
                }
                ++n10;
            }
            if (callSite == false) continue;
        }
        return null;
    }
}

