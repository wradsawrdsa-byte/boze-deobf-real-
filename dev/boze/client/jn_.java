/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import dev.boze.client.StringDecryptor;
import dev.boze.client.jl_;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.Minecraft;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class jn_ {
    private static final AtomicInteger a;
    private static String b;
    private static final long c;
    private static final Map f;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        block7: {
            long l = (Long)objectArray[0];
            l = c ^ l;
            b = String.valueOf(UUID.randomUUID()) + "-" + String.valueOf(UUID.randomUUID());
            HttpServer httpServer = HttpServer.create(new InetSocketAddress("127.0.0.1", (int)Integer.getInteger("boze.hardness.port", 0)), 8);
            httpServer.setExecutor(Executors.newVirtualThreadPerTaskExecutor());
            httpServer.createContext("/mcp", jn_::a);
            httpServer.start();
            Path path = Path.of(System.getProperty("boze.hardness.discovery", Minecraft.getInstance().gameDirectory.toPath().resolve("boze/hardness.json").toString()), new String[0]);
            JsonObject jsonObject = new JsonObject();
            CallSite callSite = StringDecryptor.a("r", (long)5054744431139650365L, (long)l);
            jsonObject.addProperty("url", "http://127.0.0.1:" + (int)StringDecryptor.a("\u00fd", (Object)httpServer.getAddress(), (long)5004875441851225279L, (long)l) + "/mcp");
            jsonObject.addProperty("token", b);
            CallSite callSite2 = callSite;
            jsonObject.addProperty("pid", ProcessHandle.current().pid());
            Files.createDirectories(path.toAbsolutePath().getParent(), new FileAttribute[0]);
            try {
                Files.writeString(path, (CharSequence)jl_.a.toJson(jsonObject), new OpenOption[0]);
            }
            catch (IOException iOException) {
                httpServer.stop(0);
                throw iOException;
            }
            try {
                JsonObject jsonObject2 = jsonObject;
                Path path2 = path;
                HttpServer httpServer2 = httpServer;
                Runtime.getRuntime().addShutdownHook(new Thread(() -> jn_.lambda$start$0(httpServer2, path2, jsonObject2), "Hardness shutdown"));
                if (StringDecryptor.a("r", (long)4999536582570915797L, (long)l) != false) break block7;
            }
            catch (IOException iOException) {
                try {
                    throw StringDecryptor.a("r", (Object)iOException, (long)4928932170968067508L, (long)l);
                }
                catch (IOException iOException2) {
                    throw StringDecryptor.a("r", (Object)iOException2, (long)4928932170968067508L, (long)l);
                }
            }
            {
                StringDecryptor.a("r", (callSite2 == false ? 1 : 0) != 0, (long)5026134197470326414L, (long)l);
            }
        }
    }

    /*
     * Exception decompiling
     */
    private static void a(HttpExchange var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [30[TRYBLOCK]], but top level block is 44[SWITCH]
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private static JsonObject b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        String string = (String)objectArray[1];
        boolean bl = (Boolean)objectArray[2];
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("type", "text");
        jsonObject2.addProperty("text", string);
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(jsonObject2);
        jsonObject.add("content", jsonArray);
        jsonObject.addProperty("isError", bl);
        return jsonObject;
    }

    private static JsonObject c(Object[] objectArray) {
        JsonElement jsonElement = (JsonElement)objectArray[0];
        ((Long)objectArray[1]).longValue();
        int n = (Integer)objectArray[2];
        String string = (String)objectArray[3];
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("jsonrpc", "2.0");
        jsonObject.add("id", jsonElement);
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("code", n);
        jsonObject2.addProperty("message", string);
        jsonObject.add("error", jsonObject2);
        return jsonObject;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    private static /* synthetic */ void lambda$invoke$0(CompletableFuture completableFuture, long l, String string, JsonObject jsonObject) {
        block17: {
            long l10;
            block16: {
                block13: {
                    int n;
                    block14: {
                        long l11 = c ^ 0x757FBDC65ADDL;
                        l10 = l11 ^ 0x27A8FCC5A837L;
                        boolean bl = jl_.c();
                        n = completableFuture.isDone();
                        if (bl) break block13;
                        {
                            if (true) { // pseudo catch (Throwable throwable)
                                throw jn_.a((Throwable)throwable);
                            }
                        }
                        if (n != 0) break block14;
                        try {
                            block18: {
                                break block18;
                                if (true) { // pseudo catch (Throwable throwable)
                                    throw jn_.a((Throwable)throwable);
                                }
                            }
                            if (System.nanoTime() <= l) break block16;
                        }
                        catch (Throwable throwable) {
                            throw jn_.a((Throwable)throwable);
                        }
                    }
                    n = a.decrementAndGet();
                }
                return;
            }
            try {
                Object[] objectArray = new Object[3];
                objectArray[2] = l10;
                objectArray[1] = jsonObject;
                objectArray[0] = string;
                completableFuture.complete(jl_.a(objectArray));
                break block17;
            }
            catch (Throwable throwable) {
                throw throwable;
            }
            finally {
                a.decrementAndGet();
            }
            {
                if (true) { // pseudo catch (Throwable throwable)
                    completableFuture.completeExceptionally(throwable);
                }
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    private static /* synthetic */ void lambda$start$0(HttpServer var0, Path var1_1, JsonObject var2_2) {
        block9: {
            var3_3 = jn_.c ^ 53102185851137L;
            v0 = jl_.b();
            var0.stop(0);
            var5_4 = v0;
            v1 = Files.exists(var1_1, new LinkOption[0]);
            if (!var5_4) { /* pseudo: GOTO lbl32 */ }
            {
                if (true) { // pseudo catch (IOException v2)
                    throw jn_.a((Throwable)v2);
                }
            }
            if (!v1) break block9;
            try {
                try {
                    block11: {
                        break block11;
                        if (true) { // pseudo catch (IOException v3)
                            throw jn_.a((Throwable)v3);
                        }
                    }
                    v1 = Files.readString(var1_1).equals(jl_.a.toJson(var2_2));
                }
                catch (IOException v4) {
                    throw jn_.a((Throwable)v4);
                }
lbl32:
                // 2 sources

                if (v1) {
                    Files.delete(var1_1);
                }
            }
            catch (IOException var6_5) {
                // empty catch block
            }
        }
    }

    static {
        c = 135036150155712L;
        f = new HashMap(13);
        a = new AtomicInteger();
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

