/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.boze.client.Boze;
import dev.boze.client.StringDecryptor;
import dev.boze.client.jk_;
import dev.boze.client.jm_;
import dev.boze.client.jn_;
import dev.boze.client.vg_;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.client.Minecraft;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class jl_ {
    public static final Gson a;
    private static final Map b;
    private static final ArrayDeque c;
    private static long d;
    private static boolean e;
    private static volatile boolean f;
    private static final long h;
    private static final Map k;

    private jl_() {
    }

    /*
     * Unable to fully structure code
     */
    public static synchronized void a(Object[] var0) {
        long v0 = 0L;
        Object v1 = null;
        Object v2 = null;
        Object[] v5 = new Object[0];
        Object[] v6 = new Object[0];
        Object[] v7 = new Object[0];
        Object var10_6 = null;
        long var1_1 = 0L;
        long var3_2 = 0L;
        long var5_3 = 0L;
        long var7_4 = 0L;
        Object var9_5 = null;
        block11: {
            block10: {
                block9: {
                    var1_1 = (Long)var0[0];
                    v0 = var1_1 = jl_.h ^ var1_1;
                    var3_2 = v0 ^ 41463497847820L;
                    var5_3 = v0 ^ 27670878961506L;
                    var7_4 = v0 ^ 108411824931661L;
                    var9_5 = StringDecryptor.a("r", (long)8259929173042434926L, (long)var1_1);
                    v1 = jl_.e;
                    if (var9_5 != false) break block9;
                    {
                        if (true) { // pseudo catch (Exception v2)
                            throw v2;
                        }
                    }
                    if (v1) break block10;
                    v1 = Boolean.getBoolean("boze.hardness");
                }
                if (var9_5 == false) {
                    if (v1) break block11;
                }
                // pseudo: GOTO lbl58
            }
            return;
        }
        jl_.e = true;
        v5 = new Object[1];
        v5[0] = var7_4;
        jk_.a(v5);
        // pseudo: 5590471461889969175L ^ var1_1;
        // pseudo: ServiceLoader.load(jm_.class).forEach((Consumer<jm_>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, a(), (Ldev/boze/client/jm_;)V)());
        v6 = new Object[7];
        v6[6] = new String[0];
        // pseudo: v6[5] = (Function<JsonObject, JsonElement>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$start$0(com.google.gson.JsonObject ), (Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonElement;)();
        v6[4] = var3_2;
        v6[3] = "{\"after\":{\"type\":\"integer\",\"minimum\":0},\"limit\":{\"type\":\"integer\",\"minimum\":1,\"maximum\":500}}";
        v6[2] = true;
        v6[1] = "Read bounded mixin and diagnostic events after a sequence cursor.";
        v6[0] = "events";
        jl_.b(v6);
        try {
            v7 = new Object[1];
            v7[0] = var5_3;
            jn_.a(v7);
            v1 = true;
lbl58:
            // 2 sources

            jl_.f = v1;
        }
        catch (Exception var10_6) {
            Boze.a.error("Could not start Hardness", (Throwable)var10_6);
        }
    }

    public static synchronized void b(Object[] objectArray) {
        String string = (String)objectArray[0];
        String string2 = (String)objectArray[1];
        boolean bl = (Boolean)objectArray[2];
        String string3 = (String)objectArray[3];
        long l = (Long)objectArray[4];
        Function function = (Function)objectArray[5];
        String[] stringArray = (String[])objectArray[6];
        l = h ^ l;
        try {
            if (b.containsKey(string)) {
                throw new IllegalArgumentException("Duplicate tool: " + string);
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)-7090436562222444750L, (long)l);
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", "object");
        jsonObject.add("properties", JsonParser.parseString(string3));
        jsonObject.addProperty("additionalProperties", false);
        jsonObject.add("required", a.toJsonTree(stringArray));
        b.put(string, new vg_(string, string2, bl, jsonObject, function));
    }
    // removed duplicate method

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Exception decompiling
     */
    private static void c(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [63[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }
    // removed duplicate method

    public static synchronized void d(Object[] objectArray) {
        String string = (String)objectArray[0];
        JsonElement jsonElement = (JsonElement)objectArray[1];
        long l = (Long)objectArray[2];
        l = h ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)1053388278132240209L, (long)l);
        try {
            if (!f) {
                return;
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)1060474729405848604L, (long)l);
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("sequence", ++d);
        jsonObject.addProperty("time", System.currentTimeMillis());
        jsonObject.addProperty("kind", string);
        jsonObject.add("data", jsonElement);
        c.addLast(jsonObject);
        while (c.size() > 2048) {
            c.removeFirst();
            if (callSite == false) continue;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private static /* synthetic */ JsonElement lambda$start$0(JsonObject jsonObject) {
        long l = h ^ 0x6B23302FE5EEL;
        long l10 = l ^ 0x65D00F075266L;
        Object[] objectArray = new Object[2];
        objectArray[1] = jsonObject;
        objectArray[0] = l10;
        return jl_.b(objectArray);
    }

    static {
        h = 82241937185565L;
        long l = h ^ 0x4CC085ACF632L;
        k = new HashMap(13);
        jl_.b((boolean)true);
        a = new GsonBuilder().serializeNulls().create();
        b = new LinkedHashMap();
        c = new ArrayDeque();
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

