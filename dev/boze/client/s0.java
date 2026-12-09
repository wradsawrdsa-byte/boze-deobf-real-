/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.client.ChatUtility;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.gr_;
import dev.boze.client.gs_;
import dev.boze.client.rR;
import dev.boze.client.sQ;
import dev.boze.client.sY;
import dev.boze.client.sZ;
import dev.boze.client.tS;
import dev.boze.client.v7;
import java.lang.invoke.CallSite;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import meteordevelopment.orbit.EventHandler;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class s0
implements MinecraftAccess {
    public static final String[] a;
    public static final s0 b;
    private final Map c = new LinkedHashMap();
    private final Map d = new LinkedHashMap();
    private volatile boolean e = false;
    private String f = null;
    private String g = null;
    private int h = 0;
    private static final long i;
    private static final Map m;

    public s0() {
        for (String string : a) {
            this.c.put(string, new LinkedHashMap());
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        String string2 = (String)objectArray[2];
        String string3 = (String)objectArray[3];
        long l10 = (l = i ^ l) ^ 0x39B5361666F8L;
        Map map = (Map)this.c.get(string);
        CallSite callSite = StringDecryptor.a("r", (long)-582579961305861699L, (long)l);
        Object object = map;
        if (callSite != false) return;
        try {
            if (object == null) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = string2;
        objectArray2[0] = l10;
        object = map.put(s0.a(objectArray2), string3);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        String string2 = (String)objectArray[2];
        long l10 = (l = i ^ l) ^ 0x5811A5024BC6L;
        Map map = (Map)this.c.get(string);
        CallSite callSite = StringDecryptor.a("r", (long)-2678477154113659773L, (long)l);
        Map map2 = map;
        if (callSite != false) return;
        try {
            if (map2 == null) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = string2;
        objectArray2[0] = l10;
        map2 = map.remove(s0.a(objectArray2));
    }

    public void c(Object[] objectArray) {
        Object v7 = null;
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = (String)objectArray[2];
        int n = (Integer)objectArray[3];
        long l10 = (l = i ^ l) ^ 0x4789CAF4F44DL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = string;
        objectArray2[0] = l10;
        this.d.put(s0.a(objectArray2), new v7(string2, n));
    }

    public void d(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = i ^ l) ^ 0x1F9007357883L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = string;
        objectArray2[0] = l10;
        this.d.remove(s0.a(objectArray2));
    }

    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    @EventHandler
    private void a(gs_ gs_2) {
        this.e = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gr_ var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object[] v16 = new Object[0];
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object[] v20 = new Object[0];
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object[] v26 = new Object[0];
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object[] v32 = new Object[0];
        Object[] v33 = new Object[0];
        Object[] v34 = new Object[0];
        Object[] v35 = new Object[0];
        Object[] v36 = new Object[0];
        Object[] v37 = new Object[0];
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object v42 = null;
        Object[] v43 = new Object[0];
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object[] v47 = new Object[0];
        Object[] v48 = new Object[0];
        Object[] v49 = new Object[0];
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        long var20_11 = 0L;
        long var22_12 = 0L;
        Object var24_13 = null;
        Object var25_14 = null;
        Object var26_15 = null;
        boolean var26_16 = false;
        Object var26_17 = null;
        Object var27_18 = null;
        Object var28_19 = null;
        long var2_2 = 0L;
        Object var31_22 = null;
        String var32_23 = null;
        Object var33_24 = null;
        Object var34_25 = null;
        Object var35_26 = null;
        Object var36_27 = null;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block74: {
            block73: {
                block72: {
                    block71: {
                        v0 = var2_2 = s0.i ^ 112603401405964L;
                        var4_3 = v0 ^ 96521299740090L;
                        var6_4 = v0 ^ 77193003718023L;
                        var8_5 = v0 ^ 21996918816748L;
                        var10_6 = v0 ^ 95930802379890L;
                        var12_7 = v0 ^ 73936948008162L;
                        var14_8 = v0 ^ 91791808240219L;
                        var16_9 = v0 ^ 26658114586103L;
                        var18_10 = v0 ^ 40938410011533L;
                        var20_11 = v0 ^ 3605764896983L;
                        var22_12 = v0 ^ 61187525916339L;
                        var24_13 = sQ.b();
                        try {
                            if (s0.l.player == null) {
                                return;
                            }
                        }
                        catch (MatchException v1) {
                            throw new RuntimeException(v1);
                        }
                        try {
                            v2 = this;
                        }
                        catch (MatchException v3) {
                            try {
                                throw new RuntimeException(v3);
                            }
                            catch (MatchException v4) {
                                throw new RuntimeException(v4);
                            }
                        }
                        {
                            if (!v2.e) break block71;
                        }
                        this.e = false;
                        var25_14 = s0.l.getCurrentServer();
                        try {
                            if (var25_14 == null) break block71;
                        }
                        catch (MatchException v5) {
                            try {
                                throw new RuntimeException(v5);
                            }
                            catch (MatchException v6) {
                                try {
                                    throw new RuntimeException(v6);
                                }
                                catch (MatchException v7) {
                                    try {
                                        throw new RuntimeException(v7);
                                    }
                                    catch (MatchException v8) {
                                        throw new RuntimeException(v8);
                                    }
                                }
                            }
                        }
                        if (var25_14.ip != null && !var25_14.ip.isEmpty()) {
                            v9 = new Object[2];
                            v9[1] = var25_14.ip;
                            v9[0] = var22_12;
                            this.f = var26_15 = s0.a(v9);
                            var27_18 = (v7)this.d.get(var26_15);
                            try {
                                if (var27_18 != null) {
                                    this.h = var27_18.bI() * 20;
                                    this.g = var26_15;
                                }
                            }
                            catch (MatchException v10) {
                                throw new RuntimeException(v10);
                            }
                        }
                    }
                    try {
                        if (this.f == null) break block72;
                    }
                    catch (MatchException v11) {
                        throw new RuntimeException(v11);
                    }
                    var25_14 = this.f;
                    this.f = null;
                    var26_16 = false;
                    for (String[] var28_19 : this.c.values()) {
                        try {
                            try {
                                v12 = var28_19.containsKey(var25_14);
                            }
                            catch (MatchException v13) {
                                throw new RuntimeException(v13);
                            }
                            if (!v12) continue;
                        }
                        catch (MatchException v14) {
                            throw new RuntimeException(v14);
                        }
                        var26_16 = true;
                        try {
                            break;
                        }
                        catch (MatchException v15) {
                            throw new RuntimeException(v15);
                        }
                    }
                    if (!var26_16) break block72;
                    v16 = new Object[1];
                    v16[0] = var10_6;
                    var27_18 = sZ.a.b(v16);
                    for (String var31_22 : s0.a) {
                        var32_23 = (String)((Map)this.c.get(var31_22)).get(var25_14);
                        try {
                            try {
                                v17 = var32_23;
                            }
                            catch (MatchException v18) {
                                throw new RuntimeException(v18);
                            }
                            if (v17 == null) {
                                continue;
                            }
                        }
                        catch (MatchException v19) {
                            throw new RuntimeException(v19);
                        }
                        v20 = new Object[2];
                        v20[1] = var31_22;
                        v20[0] = var12_7;
                        var33_24 = s0.a(v20);
                        try {
                            if (var33_24 == null) {
                                continue;
                            }
                        }
                        catch (MatchException v21) {
                            throw new RuntimeException(v21);
                        }
                        try {
                            v22 = var31_22;
                        }
                        catch (MatchException v23) {
                            try {
                                throw new RuntimeException(v23);
                            }
                            catch (MatchException v24) {
                                try {
                                    throw new RuntimeException(v24);
                                }
                                catch (MatchException v25) {
                                    throw new RuntimeException(v25);
                                }
                            }
                        }
                        {
                            if (!v22.equals("visuals") || var27_18 == null) { /* pseudo: GOTO lbl174 */ }
                        }
                        var34_25 = var32_23.substring(var32_23.lastIndexOf(46) + 1);
                        try {
                            v26 = new Object[4];
                            v26[3] = new Object[]{var34_25};
                            v26[2] = "Skipping visuals swap to (highlight)%s(default) (RPVisuals override active)";
                            v26[1] = "ServerConfig";
                            v26[0] = var16_9;
                            ChatUtility.d(v26);
                            continue;
lbl174:
                            // 1 sources

                            v27 = var33_24.b(new Object[0]);
                        }
                        catch (MatchException v28) {
                            throw new RuntimeException(v28);
                        }
                        var34_25 = v27;
                        try {
                            v29 = var32_23;
                        }
                        catch (MatchException v30) {
                            try {
                                throw new RuntimeException(v30);
                            }
                            catch (MatchException v31) {
                                throw new RuntimeException(v31);
                            }
                        }
                        {
                            if (v29.equals(var34_25)) continue;
                        }
                        v32 = new Object[2];
                        v32[1] = var8_5;
                        v32[0] = var31_22;
                        var35_26 = s0.a(v32);
                        if (!var35_26.contains(var32_23)) {
                            var36_27 = var32_23.substring(var32_23.lastIndexOf(46) + 1);
                            v33 = new Object[2];
                            v34 = new Object[2];
                            v34[1] = var4_3;
                            v34[0] = var31_22;
                            v33[0] = s0.c(v34);
                            v33[1] = var36_27;
                            v35 = new Object[4];
                            v35[3] = v33;
                            v35[2] = "%s config (highlight)%s(default) not found, skipping";
                            v35[1] = "ServerConfig";
                            v35[0] = var18_10;
                            ChatUtility.g(v35);
                            continue;
                        }
                        var36_27 = var32_23.substring(var32_23.lastIndexOf(46) + 1);
                        v36 = new Object[4];
                        v36[3] = new Object[]{var31_22, var36_27};
                        v36[2] = "Auto-switching %s config to (highlight)%s";
                        v36[1] = "ServerConfig";
                        v36[0] = var16_9;
                        ChatUtility.d(v36);
                        v37 = new Object[3];
                        v37[2] = var32_23;
                        v37[1] = var33_24;
                        v37[0] = var14_8;
                        sY.b(v37);
                    }
                }
                try {
                    v38 = this.g;
                }
                catch (MatchException v39) {
                    throw new RuntimeException(v39);
                }
                if (v38 == null) return;
                try {
                    try {
                        if (this.h <= 0) break block73;
                    }
                    catch (MatchException v40) {
                        throw new RuntimeException(v40);
                    }
                    --this.h;
                    return;
                }
                catch (MatchException v41) {
                    throw new RuntimeException(v41);
                }
            }
            var25_14 = this.g;
            this.g = null;
            var26_17 = (v7)this.d.get(var25_14);
            try {
                if (var26_17 == null) {
                    return;
                }
            }
            catch (MatchException v42) {
                throw new RuntimeException(v42);
            }
            v43 = new Object[2];
            v43[1] = var26_17.bH();
            v43[0] = var6_4;
            var27_18 = s0.a(v43);
            try {
                v44 = var27_18;
            }
            catch (MatchException v45) {
                try {
                    throw new RuntimeException(v45);
                }
                catch (MatchException v46) {
                    throw new RuntimeException(v46);
                }
            }
            {
                if (v44 != null) break block74;
            }
            v47 = new Object[4];
            v47[3] = new Object[]{var26_17.bH()};
            v47[2] = "Macro (highlight)%s(default) not found, skipping";
            v47[1] = "ServerMacro";
            v47[0] = var18_10;
            ChatUtility.g(v47);
            return;
        }
        v48 = new Object[4];
        v48[3] = new Object[]{var26_17.bH()};
        v48[2] = "Running macro (highlight)%s";
        v48[1] = "ServerMacro";
        v48[0] = var16_9;
        ChatUtility.d(v48);
        v49 = new Object[1];
        v49[0] = var20_11;
        var27_18.a(v49);
    }

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e(Object[] objectArray) {
        Object v7 = null;
        block51: {
            String string;
            JsonObject jsonObject;
            Object object;
            long l = (Long)objectArray[0];
            JsonObject jsonObject2 = (JsonObject)objectArray[1];
            l = i ^ l;
            Object object2 = a;
            int n = ((String[])object2).length;
            CallSite callSite = StringDecryptor.a("r", (long)6623392444108168636L, (long)l);
            for (int i = 0; i < n; ++i) {
                String string2 = object2[i];
                ((Map)this.c.get(string2)).clear();
            }
            this.d.clear();
            if (jsonObject2 == null) {
                return;
            }
            for (String string3 : a) {
                try {
                    if (!jsonObject2.has(string3)) continue;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                JsonObject jsonObject3 = jsonObject2;
                String string4 = string3;
                if (!jsonObject3.get(string4).isJsonObject()) continue;
                object = jsonObject2.getAsJsonObject(string3);
                Map map = (Map)this.c.get(string3);
                for (Map.Entry<String, JsonElement> entry : ((JsonObject)object).entrySet()) {
                    if (!entry.getValue().isJsonPrimitive()) continue;
                    map.put(entry.getKey(), entry.getValue().getAsString());
                }
            }
            if (!jsonObject2.has("macros")) break block51;
            try {
                jsonObject = jsonObject2;
                string = "macros";
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (!jsonObject.get(string).isJsonObject()) return;
            object2 = jsonObject2.getAsJsonObject("macros");
            for (Map.Entry<String, JsonElement> entry : ((JsonObject)object2).entrySet()) {
                int n10;
                block53: {
                    block50: {
                        String string5;
                        JsonObject jsonObject4;
                        block52: {
                            block49: {
                                try {
                                    if (!entry.getValue().isJsonObject()) continue;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                jsonObject4 = entry.getValue().getAsJsonObject();
                                try {
                                    if (!jsonObject4.has("macro")) break block49;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                string5 = jsonObject4.get("macro").getAsString();
                                break block52;
                            }
                            string5 = "";
                        }
                        object = string5;
                        try {
                            if (!jsonObject4.has("delay")) break block50;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        n10 = jsonObject4.get("delay").getAsInt();
                        break block53;
                    }
                    n10 = 0;
                }
                int n11 = n10;
                try {
                    if (((String)object).isEmpty()) continue;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.d.put(entry.getKey(), new v7((String)object, n11));
            }
        }
    }

    static {
        i = 76923086530361L;
        m = new HashMap(13);
        a = new String[]{"main", "visuals", "binds", "client"};
        b = new s0();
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

