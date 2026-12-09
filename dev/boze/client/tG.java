/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.client.ChatUtility;
import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import dev.boze.client.k9;
import dev.boze.client.r1;
import dev.boze.client.sQ;
import dev.boze.client.tF;
import dev.boze.client.tI;
import dev.boze.client.tJ;
import dev.boze.client.tL;
import dev.boze.client.tM;
import dev.boze.client.ub_;
import dev.boze.client.vb_;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class tG {
    public static final tG a;
    private static final Gson b;
    private final AtomicBoolean c = new AtomicBoolean(false);
    private volatile Socket d = null;
    private volatile BlockingQueue e = null;
    private volatile boolean f = false;
    private volatile boolean g = false;
    private volatile long h = 0L;
    private volatile long i = 5000L;
    private volatile long j = 0L;
    private volatile long k = 0L;
    private volatile Boolean l = null;
    private volatile Boolean m = null;
    private static final long n;
    private static final Map q;

    private tG() {
    }

    public void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.g = false;
        this.i = 0L;
        this.h = 0L;
        this.k = 0L;
    }

    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = n ^ l) ^ 0x31CE8F6E54B4L;
        this.f = false;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = this.d;
        tG.t(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object[] v18 = new Object[0];
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object[] v24 = new Object[0];
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v3 = null;
        Object v4 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_7 = null;
        Object var11_8 = null;
        Object var12_9 = null;
        Object var13_10 = null;
        Object var14_11 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        Object var9_6 = null;
        block70: {
            block77: {
                block76: {
                    block74: {
                        block68: {
                            block75: {
                                block69: {
                                    block73: {
                                        block72: {
                                            block71: {
                                                block67: {
                                                    var2_2 = (Long)var1_1[0];
                                                    v0 = var2_2 = tG.n ^ var2_2;
                                                    var4_3 = v0 ^ 167914977304L;
                                                    var6_4 = v0 ^ 43640085315159L;
                                                    var8_5 = StringDecryptor.a("r", (long)-5261292651395354625L, (long)var2_2);
                                                    v1 /* !! */  = StringDecryptor.a("\u00fd", (Object)k9.x, (Object)new Object[0], (long)-5417655697130480307L, (long)var2_2);
                                                    if (var8_5 != null) {
                                                        try {
                                                            if (v1 /* !! */  == false) break block67;
                                                        }
                                                        catch (MatchException v2) {
                                                            throw v2;
                                                        }
                                                        catch (MatchException v3) {
                                                            throw v3;
                                                        }
                                                        v4 = this;
                                                        v1 /* !! */  = (CallSite)v4.g;
                                                    }
                                                    if (v1 /* !! */  == false) break block71;
                                                }
                                                return;
                                            }
                                            v6 = var9_6 = this.d;
                                            if (var8_5 == null) break block72;
                                            if (v6 == null) break block73;
                                            v6 = var9_6;
                                        }
                                        v7 /* !! */  = StringDecryptor.a("\u00fd", (Object)v6, (long)-5423271280227628219L, (long)var2_2);
                                        if (var8_5 != null) {
                                            try {
                                                if (v7 /* !! */  == false) break block68;
                                            }
                                            catch (MatchException v8) {
                                                throw v8;
                                            }
                                            catch (MatchException v9) {
                                                throw v9;
                                            }
                                        }
                                        break block74;
                                    }
                                    v10 = this.c.get();
                                    if (v10) break block69;
                                    if (System.currentTimeMillis() < this.h) break block69;
                                    try {
                                        v13 = sQ.j;
                                    }
                                    catch (MatchException v14) {
                                        throw v14;
                                    }
                                    catch (MatchException v15) {
                                        throw v15;
                                    }
                                    if (v13 != null && !sQ.j.isEmpty()) break block75;
                                }
                                return;
                            }
                            if (this.c.compareAndSet(false, true)) {
                                // pseudo: ub_.b(new Object[]{(Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, d(), ()V)((tG)this)});
                            }
                            return;
                        }
                        v7 /* !! */  = (CallSite)this.f;
                    }
                    if (var8_5 == null) break block76;
                    try {
                        if (v7 /* !! */  != false) {
                        }
                        // pseudo: GOTO lbl117
                    }
                    catch (MatchException v16) {
                        throw v16;
                    }
                    catch (MatchException v17) {
                        throw v17;
                    }
                    v18 = new Object[1];
                    v18[0] = var6_4;
                    v7 /* !! */  = (CallSite)r1.a(v18);
                }
                var10_7 = v7 /* !! */ ;
                var11_8 = k9.x.A.a();
                var12_9 = this.l;
                var13_10 = this.m;
                v19 = var12_9;
                if (var8_5 == null) break block77;
                if (v19 == null) break block70;
                v19 = var12_9;
            }
            v20 /* !! */  = v19;
            if (var8_5 != null) {
                try {
                    if (v20 /* !! */  != var10_7) break block70;
                }
                catch (MatchException v21) {
                    throw v21;
                }
                catch (MatchException v22) {
                    throw v22;
                }
                v23 = var13_10;
            }
lbl106:
            // 3 sources

            while (true) {
                var14_11 = v20 /* !! */  != false ? Minecraft.getInstance().player.getStringUUID() : null;
                this.l = (boolean)var10_7;
                this.m = var11_8;
                v24 = new Object[4];
                v24[3] = var11_8;
                v24[2] = var14_11;
                v24[1] = var4_3;
                v24[0] = (boolean)var10_7;
                this.k(v24);
lbl117:
                // 3 sources

                return;
            }
            if (v23 != null) {
                try {
                    if (var13_10 == var11_8) { /* pseudo: continue */ }
                }
                catch (MatchException v25) {
                    throw v25;
                }
                catch (MatchException v26) {
                    throw v26;
                }
            }
            break block70;
            if (true) { // pseudo catch (MatchException v27)
                throw v27;
            }
        }
        v20 /* !! */  = var10_7;
        // pseudo: while (true)
    }

    public void d(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = n ^ l) ^ 0x4F7AA00EAD49L;
        JsonObject jsonObject = tG.a(new Object[]{"chat"});
        jsonObject.addProperty("msg", string);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = true;
        objectArray2[1] = l10;
        objectArray2[0] = jsonObject;
        this.c(objectArray2);
    }

    // removed duplicate method

    public void e(Object[] objectArray) {
        String string = (String)objectArray[0];
        vb_ vb_2 = (vb_)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = (l = n ^ l) ^ 0x4A044305717CL;
        CallSite callSite = StringDecryptor.a("r", (long)6558416886545121799L, (long)l);
        JsonObject jsonObject = tG.a(new Object[]{"waypoint_share"});
        jsonObject.addProperty("to", string);
        jsonObject.addProperty("name", vb_2.a);
        CallSite callSite2 = callSite;
        jsonObject.addProperty("x", vb_2.b);
        jsonObject.addProperty("y", vb_2.c);
        jsonObject.addProperty("z", vb_2.d);
        jsonObject.addProperty("dim", vb_2.e);
        jsonObject.addProperty("ip", vb_2.f);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = true;
        objectArray2[1] = l10;
        objectArray2[0] = jsonObject;
        this.c(objectArray2);
        if (StringDecryptor.a("r", (long)6607969960472903740L, (long)l) != false) {
            StringDecryptor.a("r", (Object)new Module[4], (long)6565500943552563061L, (long)l);
        }
    }

    public void f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l10 = (l = n ^ l) ^ 0x60A516967B12L;
        JsonObject jsonObject = tG.a(new Object[]{"cmd"});
        jsonObject.addProperty("cmd", string);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = true;
        objectArray2[1] = l10;
        objectArray2[0] = jsonObject;
        this.c(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void g(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v17 = null;
        Object[] v18 = new Object[0];
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v27 = null;
        Object[] v28 = new Object[0];
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object[] v34 = new Object[0];
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object[] v4 = new Object[0];
        Object[] v40 = new Object[0];
        Object[] v41 = new Object[0];
        Object v5 = null;
        Object[] v8 = new Object[0];
        Object v9 = null;
        long var11_7 = 0L;
        long var13_8 = 0L;
        long var15_9 = 0L;
        long var17_10 = 0L;
        Object var19_11 = null;
        Object var20_12 = null;
        String var2_3 = null;
        long var3_2 = 0L;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block88: {
            block93: {
                block86: {
                    block91: {
                        block83: {
                            block92: {
                                block84: {
                                    block82: {
                                        block89: {
                                            block80: {
                                                block90: {
                                                    block81: {
                                                        block79: {
                                                            var3_2 = (Long)var1_1[0];
                                                            var2_3 = (String)var1_1[1];
                                                            v0 = var3_2 = tG.n ^ var3_2;
                                                            var5_4 = v0 ^ 20282791353055L;
                                                            var7_5 = v0 ^ 59974367212264L;
                                                            var9_6 = v0 ^ 104880645275052L;
                                                            var11_7 = v0 ^ 80610171295917L;
                                                            var13_8 = v0 ^ 56921734305585L;
                                                            var15_9 = v0 ^ 39906014404915L;
                                                            var17_10 = v0 ^ 26829354906981L;
                                                            var19_11 = StringDecryptor.a("r", (long)5447675523762426521L, (long)var3_2);
                                                            v1 = var2_3.startsWith("friend add ");
                                                            if (var19_11 != null) {
                                                                block78: {
                                                                    if (v1) {
                                                                        var20_12 = var2_3.trim().split("\\s+");
                                                                        try {
                                                                            if (var20_12.length < 3) break block78;
                                                                        }
                                                                        catch (MatchException v2) {
                                                                            throw v2;
                                                                        }
                                                                        catch (MatchException v3) {
                                                                            throw v3;
                                                                        }
                                                                        v4 = new Object[2];
                                                                        v4[1] = var11_7;
                                                                        v4[0] = var20_12[2];
                                                                        v5 = tF.c(v4);
                                                                        if (!v5) break block78;
                                                                        v8 = new Object[2];
                                                                        v8[1] = var5_4;
                                                                        v8[0] = "Boze 2.0.4 and below doesn't support friends.";
                                                                        StringDecryptor.a("\u00fd", (Object)k9.x, (Object)v8, (long)5206190804654998084L, (long)var3_2);
                                                                        return;
                                                                    }
                                                                }
                                                                v1 = var2_3.equals("ping");
                                                            }
                                                            if (var19_11 != null) {
                                                                try {
                                                                    if (v1) break block79;
                                                                }
                                                                catch (MatchException v9) {
                                                                    throw v9;
                                                                }
                                                                catch (MatchException v10) {
                                                                    throw v10;
                                                                }
                                                                v1 = var2_3.startsWith("ping ");
                                                            }
                                                            if (var19_11 != null) {
                                                                try {
                                                                    if (!v1) break block80;
                                                                }
                                                                catch (MatchException v11) {
                                                                    throw v11;
                                                                }
                                                                catch (MatchException v12) {
                                                                    throw v12;
                                                                }
                                                            }
                                                            break block89;
                                                        }
                                                        v13 = tJ.a;
                                                        v14 = var2_3;
                                                        if (v14.length() <= 4) break block81;
                                                        v17 = var2_3.substring(5);
                                                        break block90;
                                                    }
                                                    v17 = "";
                                                }
                                                v18 = new Object[2];
                                                v18[1] = var7_5;
                                                v18[0] = v17;
                                                v13.a(v18);
                                                return;
                                            }
                                            v1 = var2_3.equals("unping");
                                        }
                                        if (var19_11 != null) {
                                            try {
                                                if (v1) break block82;
                                            }
                                            catch (MatchException v19) {
                                                throw v19;
                                            }
                                            catch (MatchException v20) {
                                                throw v20;
                                            }
                                            v1 = var2_3.startsWith("unping ");
                                        }
                                        if (var19_11 != null) {
                                            try {
                                                if (!v1) break block83;
                                            }
                                            catch (MatchException v21) {
                                                throw v21;
                                            }
                                            catch (MatchException v22) {
                                                throw v22;
                                            }
                                        }
                                        break block91;
                                    }
                                    v23 = tJ.a;
                                    v24 = var2_3;
                                    if (v24.length() <= 6) break block84;
                                    v27 = var2_3.substring(7);
                                    break block92;
                                }
                                v27 = "";
                            }
                            v28 = new Object[2];
                            v28[1] = v27;
                            v28[0] = var9_6;
                            v23.b(v28);
                            return;
                        }
                        v1 = var2_3.equals("party");
                    }
                    if (var19_11 != null) {
                        block85: {
                            try {
                                if (v1) break block85;
                            }
                            catch (MatchException v29) {
                                throw v29;
                            }
                            catch (MatchException v30) {
                                throw v30;
                            }
                            v31 = var2_3.startsWith("party ");
                            if (!v31) break block86;
                        }
                        v34 = new Object[2];
                        v34[1] = var2_3;
                        v34[0] = var15_9;
                        v1 = tI.a.a(v34);
                    }
                    if (var19_11 != null) {
                        if (v1) {
                            return;
                        } else {
                            // pseudo: GOTO lbl166
                        }
                    }
                    break block93;
                }
                v1 = var2_3.equals("waypoint");
            }
            if (var19_11 != null) {
                block87: {
                    try {
                        if (v1) break block87;
                    }
                    catch (MatchException v35) {
                        throw v35;
                    }
                    catch (MatchException v36) {
                        throw v36;
                    }
                    v37 = var2_3.startsWith("waypoint ");
                    if (!v37) break block88;
                }
                v40 = new Object[2];
                v40[1] = var17_10;
                v40[0] = var2_3;
                v1 = tM.a.a(v40);
            }
            if (v1) {
                return;
            }
        }
        v41 = new Object[2];
        v41[1] = var2_3;
        v41[0] = var13_8;
        this.f(v41);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void h(Object[] objectArray) {
        String string = (String)objectArray[0];
        String string2 = (String)objectArray[1];
        double d = (Double)objectArray[2];
        double d9 = (Double)objectArray[3];
        double d10 = (Double)objectArray[4];
        String string3 = (String)objectArray[5];
        long l = (Long)objectArray[6];
        String string4 = (String)objectArray[7];
        String string5 = (String)objectArray[8];
        long l10 = (l = n ^ l) ^ 0x20A6D96AD65FL;
        JsonObject jsonObject = tG.a(new Object[]{"ping"});
        jsonObject.addProperty("kind", string);
        jsonObject.addProperty("dim", string2);
        CallSite callSite = StringDecryptor.a("r", (long)-277173912421423836L, (long)l);
        jsonObject.addProperty("x", d);
        CallSite callSite2 = callSite;
        jsonObject.addProperty("y", d9);
        jsonObject.addProperty("z", d10);
        String string6 = string3;
        if (callSite2 != null) {
            block14: {
                try {
                    if (string6 == null) break block14;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                jsonObject.addProperty("entityUuid", string3);
            }
            string6 = string4;
        }
        if (callSite2 != null) {
            block15: {
                try {
                    if (string6 == null) break block15;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                jsonObject.addProperty("entityType", string4);
            }
            string6 = string5;
        }
        if (string6 != null) {
            jsonObject.addProperty("label", string5);
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = true;
        objectArray2[1] = l10;
        objectArray2[0] = jsonObject;
        this.c(objectArray2);
    }

    public void i(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        String string2 = (String)objectArray[2];
        double d = (Double)objectArray[3];
        double d9 = (Double)objectArray[4];
        double d10 = (Double)objectArray[5];
        long l10 = (l = n ^ l) ^ 0x2373F90AABACL;
        JsonObject jsonObject = tG.a(new Object[]{"ping_update"});
        jsonObject.addProperty("pingId", string);
        jsonObject.addProperty("dim", string2);
        jsonObject.addProperty("x", d);
        jsonObject.addProperty("y", d9);
        jsonObject.addProperty("z", d10);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = false;
        objectArray2[1] = l10;
        objectArray2[0] = jsonObject;
        this.c(objectArray2);
    }

    public void j(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = n ^ l) ^ 0x4BAA791832D5L;
        JsonObject jsonObject = tG.a(new Object[]{"unping"});
        jsonObject.addProperty("pingId", string);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = false;
        objectArray2[1] = l10;
        objectArray2[0] = jsonObject;
        this.c(objectArray2);
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void k(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        long l = (Long)objectArray[1];
        String string = (String)objectArray[2];
        boolean bl2 = (Boolean)objectArray[3];
        long l10 = (l = n ^ l) ^ 0x79740A92695DL;
        JsonObject jsonObject = tG.a(new Object[]{"presence"});
        CallSite callSite = StringDecryptor.a("r", (long)4838306468524792358L, (long)l);
        jsonObject.addProperty("inWorld", bl);
        if (callSite != null) {
            block6: {
                try {
                    if (string == null) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                jsonObject.addProperty("uuid", string);
            }
            jsonObject.addProperty("anonymous", bl2);
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = false;
            objectArray2[1] = l10;
            objectArray2[0] = jsonObject;
            this.c(objectArray2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    /*
     * Exception decompiling
     */
    private void d() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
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
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    private void l(Object[] objectArray) {
        Socket socket = (Socket)objectArray[0];
        DataOutputStream dataOutputStream = (DataOutputStream)objectArray[1];
        ((Long)objectArray[2]).longValue();
        SecretKey secretKey = (SecretKey)objectArray[3];
        BlockingQueue blockingQueue = (BlockingQueue)objectArray[4];
        SecretKey secretKey2 = secretKey;
        DataOutputStream dataOutputStream2 = dataOutputStream;
        BlockingQueue blockingQueue2 = blockingQueue;
        Socket socket2 = socket;
        Thread thread = new Thread(() -> {
            block9: {
                long l;
                long l10 = l = n ^ 0x1F9B16E9F3C5L;
                long l11 = l10 ^ 0x162FB83D72A4L;
                long l12 = l10 ^ 0x4FE80AAE1B70L;
                Module[] moduleArray = tF.b();
                try {
                    while (true) {
                        String string;
                        block10: {
                            if (socket2.isClosed()) break;
                            string = (String)blockingQueue2.poll(25L, TimeUnit.SECONDS);
                            if (moduleArray == null) break block9;
                            try {
                                block11: {
                                    break block11;
                                    if (true) { // pseudo catch (Exception exception)
                                        throw tG.a((Exception)exception);
                                    }
                                }
                                if (string != null) break block10;
                            }
                            catch (Exception exception) {
                                throw tG.a((Exception)exception);
                            }
                            string = b.toJson(tG.a(new Object[]{"keepalive"}));
                        }
                        Object[] objectArray = new Object[4];
                        objectArray[3] = string;
                        objectArray[2] = secretKey2;
                        objectArray[1] = dataOutputStream2;
                        objectArray[0] = l12;
                        tG.s(objectArray);
                    }
                }
                catch (Exception exception) {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l11;
                    objectArray[0] = socket2;
                    tG.t(objectArray);
                    if (true) { // pseudo catch (Throwable throwable)
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = l11;
                        objectArray2[0] = socket2;
                        tG.t(objectArray2);
                        throw throwable;
                    }
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l11;
                objectArray[0] = socket2;
                tG.t(objectArray);
            }
        }, "boze-irc-writer");
        thread.setDaemon(true);
        thread.start();
    }

    /*
     * Exception decompiling
     */
    private void m(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [128[CATCHBLOCK], 127[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void n(Object[] objectArray) {
        Object object;
        String string;
        String string2;
        block14: {
            String string3;
            block13: {
                String string4;
                block12: {
                    long l = (Long)objectArray[0];
                    JsonObject jsonObject = (JsonObject)objectArray[1];
                    long l10 = (l = n ^ l) ^ 0x6129E4E3A74DL;
                    CallSite callSite = StringDecryptor.a("r", (long)6138521121668795443L, (long)l);
                    String string5 = "request";
                    if (callSite != null) {
                        try {
                            Object[] objectArray2 = new Object[4];
                            objectArray2[3] = "";
                            objectArray2[2] = "event";
                            objectArray2[1] = jsonObject;
                            objectArray2[0] = l10;
                            if (!string5.equals(tG.b(objectArray2))) {
                                return;
                            }
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray3 = new Object[4];
                        objectArray3[3] = "?";
                        objectArray3[2] = "username";
                        objectArray3[1] = jsonObject;
                        objectArray3[0] = l10;
                        string5 = tG.b(objectArray3);
                    }
                    string2 = string5;
                    Object[] objectArray4 = new Object[4];
                    objectArray4[3] = "";
                    objectArray4[2] = "reason";
                    objectArray4[1] = jsonObject;
                    objectArray4[0] = l10;
                    string4 = tG.b(objectArray4);
                    string = k9.x.y.b(new Object[0]);
                    string3 = string4;
                    if (callSite == null) break block13;
                    try {
                        if (!string3.isEmpty()) break block12;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    object = "";
                    break block14;
                }
                string3 = string4;
            }
            object = " (" + string3 + ")";
        }
        String string6 = string2 + " sent you a friend request" + (String)object + " ";
        String string7 = string2;
        String string8 = string;
        String string9 = string6;
        Minecraft.getInstance().execute(() -> {
            long l;
            long l10 = l = n ^ 0xD26D41A915EL;
            long l11 = l10 ^ 0x300798FDCEE6L;
            long l12 = l10 ^ 0x1228E6665FCBL;
            Object[] objectArray = new Object[4];
            objectArray[3] = l11;
            objectArray[2] = string8 + "/friend accept " + string7;
            objectArray[1] = ChatFormatting.GREEN;
            objectArray[0] = "[Accept]";
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = l11;
            objectArray2[2] = string8 + "/friend deny " + string7;
            objectArray2[1] = ChatFormatting.RED;
            objectArray2[0] = "[Deny]";
            MutableComponent mutableComponent = Component.literal(string9).withStyle(ChatFormatting.AQUA).append(tG.a(objectArray)).append(Component.literal(" ")).append(tG.a(objectArray2));
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = mutableComponent;
            objectArray3[1] = l12;
            objectArray3[0] = "IRC";
            ChatUtility.j(objectArray3);
        });
    }

    private void o(Object[] objectArray) {
        JsonObject jsonObject = (JsonObject)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l = n ^ l;
        long l11 = l10 ^ 0x6A12CB5A1323L;
        long l12 = l10 ^ 0x2B46B192C085L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = "?";
        objectArray2[2] = "from";
        objectArray2[1] = jsonObject;
        objectArray2[0] = l12;
        String string = tG.b(objectArray2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = string;
        objectArray3[0] = l11;
        tI.a.a(objectArray3);
        String string2 = k9.x.y.b(new Object[0]);
        String string3 = string + " invited you to their party ";
        String string4 = string;
        String string5 = string2;
        String string6 = string3;
        Minecraft.getInstance().execute(() -> {
            long l;
            long l10 = l = n ^ 0x6654D5C67EDL;
            long l11 = l10 ^ 0x3B4401BB3855L;
            long l12 = l10 ^ 0x196B7F20A978L;
            Object[] objectArray = new Object[4];
            objectArray[3] = l11;
            objectArray[2] = string5 + "/party accept " + string4;
            objectArray[1] = ChatFormatting.GREEN;
            objectArray[0] = "[Accept]";
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = l11;
            objectArray2[2] = string5 + "/party deny " + string4;
            objectArray2[1] = ChatFormatting.RED;
            objectArray2[0] = "[Deny]";
            MutableComponent mutableComponent = Component.literal(string6).withStyle(ChatFormatting.AQUA).append(tG.a(objectArray)).append(Component.literal(" ")).append(tG.a(objectArray2));
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = mutableComponent;
            objectArray3[1] = l12;
            objectArray3[0] = "IRC";
            ChatUtility.j(objectArray3);
        });
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void p(Object[] objectArray) {
        JsonArray jsonArray;
        long l;
        block15: {
            long l10 = (Long)objectArray[0];
            JsonObject jsonObject = (JsonObject)objectArray[1];
            long l11 = l10 = n ^ l10;
            long l12 = l11 ^ 0x6AAB01BF118DL;
            l = l11 ^ 0x7A34D3473DDBL;
            CallSite callSite = StringDecryptor.a("r", (long)-3483970324487629147L, (long)l10);
            JsonObject jsonObject2 = jsonObject;
            String string = "entries";
            if (callSite != null) {
                try {
                    if (!jsonObject2.has(string)) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                jsonObject2 = jsonObject;
                string = "entries";
            }
            jsonArray = jsonObject2.getAsJsonArray(string);
            if (callSite == null) return;
            try {
                if (!jsonArray.isEmpty()) break block15;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l12;
            objectArray2[0] = "Inbox empty.";
            StringDecryptor.a("\u00fd", (Object)k9.x, (Object)objectArray2, (long)-3582262157562989200L, (long)l10);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder("=== Inbox (" + jsonArray.size() + ") ===");
        Iterator<JsonElement> iterator = jsonArray.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = ChatFormatting.LIGHT_PURPLE;
                objectArray3[0] = stringBuilder.toString();
                this.r(objectArray3);
                return;
            }
            JsonElement jsonElement = iterator.next();
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            Object[] objectArray4 = new Object[4];
            objectArray4[3] = "?";
            objectArray4[2] = "from";
            objectArray4[1] = jsonObject;
            objectArray4[0] = l;
            Object[] objectArray5 = new Object[4];
            objectArray5[3] = "";
            objectArray5[2] = "msg";
            objectArray5[1] = jsonObject;
            objectArray5[0] = l;
            stringBuilder.append("\n<").append(tG.b(objectArray4)).append("> ").append(tG.b(objectArray5));
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void q(Object[] objectArray) {
        long l = (Long)objectArray[0];
        JsonObject jsonObject = (JsonObject)objectArray[1];
        long l10 = l = n ^ l;
        long l11 = l10 ^ 0x39E93F4A09F5L;
        long l12 = l10 ^ 0x11969E1BA314L;
        CallSite callSite = StringDecryptor.a("r", (long)5866247274173368426L, (long)l);
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = "?";
        objectArray2[2] = "sender";
        objectArray2[1] = jsonObject;
        objectArray2[0] = l12;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = tG.b(objectArray2);
        objectArray3[0] = l11;
        tL.a.b(objectArray3);
        StringBuilder stringBuilder = new StringBuilder();
        CallSite callSite2 = callSite;
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = "main";
        objectArray4[2] = "channel";
        objectArray4[1] = jsonObject;
        objectArray4[0] = l12;
        boolean bl = "party".equals(tG.b(objectArray4));
        if (callSite2 != null) {
            block8: {
                try {
                    if (!bl) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                stringBuilder.append("[P] ");
            }
            Object[] objectArray5 = new Object[4];
            objectArray5[3] = "boze";
            objectArray5[2] = "source";
            objectArray5[1] = jsonObject;
            objectArray5[0] = l12;
            bl = "discord".equals(tG.b(objectArray5));
        }
        if (bl) {
            stringBuilder.append("[D] ");
        }
        Object[] objectArray6 = new Object[4];
        objectArray6[3] = "?";
        objectArray6[2] = "sender";
        objectArray6[1] = jsonObject;
        objectArray6[0] = l12;
        stringBuilder.append("<").append(tG.b(objectArray6)).append("> ");
        Object[] objectArray7 = new Object[4];
        objectArray7[3] = "";
        objectArray7[2] = "msg";
        objectArray7[1] = jsonObject;
        objectArray7[0] = l12;
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = ChatFormatting.AQUA;
        objectArray8[0] = String.valueOf(stringBuilder) + tG.b(objectArray7);
        this.r(objectArray8);
    }

    private void r(Object[] objectArray) {
        String string = (String)objectArray[0];
        ChatFormatting chatFormatting = (ChatFormatting)((Object)objectArray[1]);
        ChatFormatting chatFormatting2 = chatFormatting;
        String string2 = string;
        Minecraft.getInstance().execute(() -> {
            long l = n ^ 0x4A7681C4BED3L;
            long l10 = l ^ 0x5578B3B87046L;
            Object[] objectArray = new Object[3];
            objectArray[2] = Component.literal(string2).withStyle(chatFormatting2);
            objectArray[1] = l10;
            objectArray[0] = "IRC";
            ChatUtility.j(objectArray);
        });
    }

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

    private static void s(Object[] objectArray) {
        long l = (Long)objectArray[0];
        DataOutputStream dataOutputStream = (DataOutputStream)objectArray[1];
        SecretKey secretKey = (SecretKey)objectArray[2];
        String string = (String)objectArray[3];
        l = n ^ l;
        byte[] byArray = new byte[12];
        new SecureRandom().nextBytes(byArray);
        CallSite callSite = StringDecryptor.a("r", "AES/GCM/NoPadding", (long)-1273107858659275879L, (long)l);
        StringDecryptor.a("\u00fd", (Object)callSite, (int)1, (Object)new SecretKeySpec(secretKey.getEncoded(), "AES"), (Object)new GCMParameterSpec(128, byArray), (long)-1292275346061831389L, (long)l);
        CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)callSite, (Object)string.getBytes(StandardCharsets.UTF_8), (long)-1164041161595774558L, (long)l);
        byte[] byArray2 = Arrays.copyOf(byArray, byArray.length + ((CallSite)callSite2).length);
        System.arraycopy(callSite2, 0, byArray2, byArray.length, ((CallSite)callSite2).length);
        dataOutputStream.writeInt(byArray2.length);
        dataOutputStream.write(byArray2);
        dataOutputStream.flush();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Unable to fully structure code
     */
    private static void t(Object[] var0) {
        Object v0 = null;
        Object v1 = null;
        long var1_2 = 0L;
        Object var3_1 = null;
        Object var4_3 = null;
        Object var5_4 = null;
        block5: {
            var3_1 = (Socket)var0[0];
            var1_2 = (Long)var0[1];
            var1_2 = tG.n ^ var1_2;
            var4_3 = StringDecryptor.a("r", (long)-8803885825505436463L, (long)var1_2);
            try {
                v0 = var3_1;
                if (var4_3 != null) {
                    if (v0 == null) break block5;
                }
                // pseudo: GOTO lbl16
            }
            catch (IOException v1) {
                throw StringDecryptor.a("r", (Object)v1, (long)-8769668654073974220L, (long)var1_2);
            }
            try {
                v0 = var3_1;
lbl16:
                // 2 sources

                StringDecryptor.a("\u00fd", (Object)v0, (long)-8802914874602058596L, (long)var1_2);
            }
            catch (IOException var5_4) {
                // empty catch block
            }
        }
    }

    static {
        n = 66021638720961L;
        q = new HashMap(13);
        a = new tG();
        b = new Gson();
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

