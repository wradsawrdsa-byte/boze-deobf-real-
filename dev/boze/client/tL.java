/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class tL {
    public static final tL a;
    private final List b = new CopyOnWriteArrayList();
    private final List c = new CopyOnWriteArrayList();
    private final List d = new CopyOnWriteArrayList();
    private final List e = new CopyOnWriteArrayList();
    private final List f = new CopyOnWriteArrayList();
    private final List g = new CopyOnWriteArrayList();
    private volatile String h = null;
    private final Set i = new CopyOnWriteArraySet();
    private volatile boolean j = false;
    private static final long k;
    private static final Map n;

    private tL() {
    }

    public void a(Object[] objectArray) {
        JsonObject jsonObject = (JsonObject)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = k ^ l) ^ 0x3B31D8778647L;
        int n = (int)(l10 >>> 48);
        long l11 = l10 << 16 >>> 16;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = "username";
        objectArray2[3] = jsonObject.getAsJsonArray("friends");
        objectArray2[2] = l11;
        objectArray2[1] = this.b;
        objectArray2[0] = (int)((short)n);
        tL.g(objectArray2);
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = "username";
        objectArray3[3] = jsonObject.getAsJsonArray("incoming");
        objectArray3[2] = l11;
        objectArray3[1] = this.c;
        objectArray3[0] = (int)((short)n);
        tL.g(objectArray3);
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = "username";
        objectArray4[3] = jsonObject.getAsJsonArray("outgoing");
        objectArray4[2] = l11;
        objectArray4[1] = this.d;
        objectArray4[0] = (int)((short)n);
        tL.g(objectArray4);
        Object[] objectArray5 = new Object[5];
        objectArray5[4] = "username";
        objectArray5[3] = jsonObject.getAsJsonArray("mutes");
        objectArray5[2] = l11;
        objectArray5[1] = this.e;
        objectArray5[0] = (int)((short)n);
        tL.g(objectArray5);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = k ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)574808021858541305L, (long)l);
        String string2 = string;
        if (callSite != null) {
            if (string2 == null) return;
            string2 = string;
        }
        boolean bl = string2.isEmpty();
        if (callSite != null) {
            try {
                if (bl) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = "?".equals(string);
        }
        if (callSite == null) return;
        try {
            if (bl) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        bl = this.i.add(string);
    }

    // removed duplicate method

    public void c(Object[] objectArray) {
        this.i.clear();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        JsonObject jsonObject = (JsonObject)objectArray[1];
        long l10 = (l = k ^ l) ^ 0x7F584B562A65L;
        int n = (int)(l10 >>> 48);
        long l11 = l10 << 16 >>> 16;
        CallSite callSite = StringDecryptor.a("r", (long)-7436816468491189816L, (long)l);
        if (callSite != null) {
            block10: {
                try {
                    if (!jsonObject.has("exists")) break block10;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (!jsonObject.get("exists").getAsBoolean()) break block10;
                this.j = true;
                Object[] objectArray2 = new Object[5];
                objectArray2[4] = "username";
                objectArray2[3] = jsonObject.getAsJsonArray("members");
                objectArray2[2] = l11;
                objectArray2[1] = this.f;
                objectArray2[0] = (int)((short)n);
                tL.g(objectArray2);
                return;
            }
            this.j = false;
        }
        this.f.clear();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v4 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        Object var5_4 = null;
        Object var7_6 = null;
        var2_2 = (Long)var1_1[0];
        var4_3 = (JsonObject)var1_1[1];
        var2_2 = tL.k ^ var2_2;
        var5_4 = StringDecryptor.a("r", (long)5002487963812568175L, (long)var2_2);
        this.g.clear();
        if (var4_3.has("available")) {
            for (JsonElement var7_6 : var4_3.getAsJsonArray("available")) {
                this.g.add(var7_6.getAsString());
            }
        }
        try {
            if (var4_3.has("selected")) {
            }
            // pseudo: GOTO lbl_1000
        }
        catch (MatchException v0) {
            throw v0;
        }
        catch (MatchException v1) {
            throw v1;
        }
        v2 = var4_3.get("selected");
        if (v2.isJsonPrimitive()) {
            v4 = var4_3.get("selected").getAsString();
        } else lbl_1000:
        // 2 sources

        {
            v4 = null;
        }
        this.h = v4;
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    public void f(Object[] objectArray) {
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.g.clear();
        this.h = null;
        this.i.clear();
        this.j = false;
    }

    // removed duplicate method

    // removed duplicate method
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void g(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        List list = (List)objectArray[1];
        long l = (Long)objectArray[2];
        JsonArray jsonArray = (JsonArray)objectArray[3];
        String string = (String)objectArray[4];
        long l10 = ((long)n << 48 | l << 16 >>> 16) ^ k;
        CallSite callSite = StringDecryptor.a("r", (long)-1312693280671288117L, (long)l10);
        list.clear();
        CallSite callSite2 = callSite;
        if (jsonArray == null) {
            return;
        }
        Iterator<JsonElement> iterator = jsonArray.iterator();
        while (iterator.hasNext()) {
            JsonElement jsonElement = iterator.next();
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            try {
                if (!jsonObject.has(string)) continue;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            list.add(jsonObject.get(string).getAsString());
        }
        return;
    }

    static {
        k = 2062223105894L;
        n = new HashMap(13);
        a = new tL();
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

