/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.client.StringDecryptor;
import dev.boze.client.ka_;
import dev.boze.client.s0;
import dev.boze.client.sZ;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

public class sU
implements ka_ {
    public static sU a;
    private static final long b;
    private static final Map e;

    @Override
    public JsonObject b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x2BE054D8D1A1L;
        long l12 = l10 ^ 0L;
        long l13 = l10 ^ 0x5F7517BFBC63L;
        JsonObject jsonObject = new JsonObject();
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        CallSite callSite = StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("r", (Object)new Object[0], (long)-6326392385438499502L, (long)l), (Object)objectArray2, (long)-6216918481248709714L, (long)l);
        jsonObject.add("modules", (JsonElement)((Object)callSite));
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        jsonObject.add("rpvisuals", sZ.a.a(objectArray3));
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l13;
        jsonObject.add("serverconfigs", s0.b.a(objectArray4));
        return jsonObject;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public sU a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        JsonObject jsonObject = (JsonObject)objectArray[1];
        long l10 = l = b ^ l;
        long l11 = l10 ^ 0xBAEFD68C7B3L;
        int n = (int)(l11 >>> 56);
        int n10 = (int)(l11 << 8 >>> 32);
        int n11 = (int)(l11 << 40 >>> 40);
        long l12 = l10 ^ 0x60A6DAAAB702L;
        long l13 = l10 ^ 0x5E51D98FAB80L;
        CallSite callSite = StringDecryptor.a("r", (long)-7542931300649135867L, (long)l);
        JsonObject jsonObject2 = jsonObject;
        if (callSite == false) {
            try {
                if (jsonObject2 == null) {
                    return this;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            jsonObject2 = jsonObject;
        }
        boolean bl = jsonObject2.has("modules");
        if (callSite == false) {
            block20: {
                try {
                    if (!bl) break block20;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = jsonObject.getAsJsonObject("modules");
                objectArray2[0] = l12;
                StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("r", (Object)new Object[0], (long)-7722759975654882891L, (long)l), (Object)objectArray2, (long)-7551063725364772803L, (long)l);
            }
            bl = jsonObject.has("rpvisuals");
        }
        if (callSite == false) {
            block21: {
                try {
                    if (!bl) break block21;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = n11;
                objectArray3[2] = n10;
                objectArray3[1] = jsonObject.getAsJsonObject("rpvisuals");
                objectArray3[0] = (int)((byte)n);
                sZ.a.c(objectArray3);
            }
            bl = jsonObject.has("serverconfigs");
        }
        if (!bl) return this;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = jsonObject.getAsJsonObject("serverconfigs");
        objectArray4[0] = l13;
        s0.b.e(objectArray4);
        return this;
    }

    static {
        b = 74859811386411L;
        e = new HashMap(13);
        a = new sU();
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

