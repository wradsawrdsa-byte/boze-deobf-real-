/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.boze.client.Boze;
import dev.boze.client.Module;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.fC;
import dev.boze.client.jl_;
import dev.boze.client.od_;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class jk_ {
    private static final Minecraft a;
    private static final Map b;
    private static final Map c;
    private static long d;
    private static Object e;
    private static final long f;
    private static final Map i;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object[] v2 = new Object[0];
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object[] v3 = new Object[0];
        Object[] v4 = new Object[0];
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var11_8 = null;
        Object var12_7 = null;
        Object var13_9 = null;
        Object var14_10 = null;
        Object var15_11 = null;
        Object var16_12 = null;
        Object var17_13 = null;
        Object var18_14 = null;
        Object var1_1 = null;
        long var2_2 = 0L;
        long var3_2 = 0L;
        boolean var4_3 = false;
        Object var5_4 = null;
        Object var6_3 = null;
        Object var7_5 = null;
        Object var7_6 = null;
        Object var8_7 = null;
        long var9_6 = 0L;
        block5: {
            long l = (Long)objectArray[0];
            long l10 = (l = f ^ l) ^ 0x26BD5D37209EL;
            Object[] objectArray2 = new Object[7];
            objectArray2[6] = new String[0];
            objectArray2[5] = jsonObject -> {
                long l = f ^ 0x4E1390DF1B38L;
                long l10 = l ^ 0x2180A5074268L;
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                return jk_.a(objectArray);
            };
            objectArray2[4] = l10;
            objectArray2[3] = "{}";
            objectArray2[2] = true;
            objectArray2[1] = "Read player, screen, world, crosshair and mixin tick counter.";
            objectArray2[0] = "game_state";
            jl_.b(objectArray2);
            Object[] objectArray3 = new Object[7];
            objectArray3[6] = new String[0];
            objectArray3[5] = jsonObject -> {
                jk_.c(new Object[0]);
                a.stop();
                return new JsonPrimitive("client shutdown requested");
            };
            objectArray3[4] = l10;
            objectArray3[3] = "{}";
            objectArray3[2] = false;
            objectArray3[1] = "Close the client through its normal shutdown, saving settings and disconnecting. Available from menus too.";
            objectArray3[0] = "shutdown";
            jl_.b(objectArray3);
            Object[] objectArray4 = new Object[7];
            objectArray4[6] = new String[]{"address"};
            objectArray4[5] = jsonObject -> {
                long l = f ^ 0x2896CA238136L;
                long l10 = l ^ 0x538263B72CEAL;
                try {
                    if (!Boolean.getBoolean("boze.hardness.multiplayer")) {
                        throw new IllegalStateException("Multiplayer mutations are disabled");
                    }
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw jk_.a((IllegalArgumentException)illegalArgumentException);
                }
                try {
                    if (jk_.a.level != null) {
                        throw new IllegalStateException("Disconnect from the current world first");
                    }
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw jk_.a((IllegalArgumentException)illegalArgumentException);
                }
                Object[] objectArray = new Object[4];
                objectArray[3] = 255;
                objectArray[2] = l10;
                objectArray[1] = "address";
                objectArray[0] = jsonObject;
                String string = jk_.b(objectArray);
                ConnectScreen.startConnecting(new TitleScreen(), a, ServerAddress.parseString(string), new ServerData("Hardness", string, ServerData.Type.OTHER), false, null);
                return new JsonPrimitive("connecting; inspect game_state for result");
            };
            objectArray4[4] = l10;
            objectArray4[3] = "{\"address\":{\"type\":\"string\",\"maxLength\":255}}";
            objectArray4[2] = false;
            objectArray4[1] = "Join a server directly from the menu. Requires multiplayer mutations to be enabled and no loaded world.";
            objectArray4[0] = "connect";
            jl_.b(objectArray4);
            Object[] objectArray5 = new Object[7];
            objectArray5[6] = new String[0];
            objectArray5[5] = jsonObject -> {
                long l = f ^ 0x499A5518CC9CL;
                long l10 = l ^ 0x511744E7C7AL;
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                return jk_.b(objectArray);
            };
            objectArray5[4] = l10;
            objectArray5[3] = "{}";
            objectArray5[2] = true;
            objectArray5[1] = "Read inventory indices and menu slot indices separately, including both hands.";
            objectArray5[0] = "inventory";
            jl_.b(objectArray5);
            Object[] objectArray6 = new Object[7];
            objectArray6[6] = new String[0];
            objectArray6[5] = jsonObject -> {
                long l;
                long l10 = l = f ^ 0x34A1B56AC6FAL;
                long l11 = l10 ^ 0x429802BDBFADL;
                long l12 = l10 ^ 0x6DCD9C1D973EL;
                long l13 = l10 ^ 0x349782D92809L;
                long l14 = l10 ^ 0x33B2FCC6D181L;
                Object[] objectArray = new Object[1];
                objectArray[0] = l13;
                jk_.e(objectArray);
                Object[] objectArray2 = new Object[6];
                objectArray2[5] = 128.0;
                objectArray2[4] = 1.0;
                objectArray2[3] = 16.0;
                objectArray2[2] = "radius";
                objectArray2[1] = jsonObject;
                objectArray2[0] = l12;
                double d = jk_.a(objectArray2);
                boolean bl = jl_.c();
                Object[] objectArray3 = new Object[6];
                objectArray3[5] = 256;
                objectArray3[4] = l11;
                objectArray3[3] = 1;
                objectArray3[2] = 64;
                objectArray3[1] = "limit";
                objectArray3[0] = jsonObject;
                int n = jk_.a(objectArray3);
                JsonArray jsonArray = new JsonArray();
                for (Entity entity : jk_.a.level.entitiesForRendering()) {
                    double d9;
                    block7: {
                        try {
                            double d10 = entity.distanceToSqr(jk_.a.player) - d * d;
                            d9 = d10 == 0.0 ? (byte)0 : (d10 > 0.0 ? (byte)1 : (byte)-1);
                            if (bl) break block7;
                            if (d9 > 0) {
                                continue;
                            }
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw jk_.a((IllegalArgumentException)illegalArgumentException);
                        }
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = entity;
                        objectArray4[0] = l14;
                        jsonArray.add(jk_.c(objectArray4));
                        d9 = jsonArray.size();
                    }
                    try {
                        if (d9 >= n) {
                            break;
                        }
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw jk_.a((IllegalArgumentException)illegalArgumentException);
                    }
                    if (!bl) continue;
                }
                return jsonArray;
            };
            objectArray6[4] = l10;
            objectArray6[3] = "{\"radius\":{\"type\":\"number\",\"minimum\":1,\"maximum\":128},\"limit\":{\"type\":\"integer\",\"minimum\":1,\"maximum\":256}}";
            objectArray6[2] = true;
            objectArray6[1] = "Read nearby entities, with IDs, positions and health.";
            objectArray6[0] = "entities";
            jl_.b(objectArray6);
            Object[] objectArray7 = new Object[7];
            objectArray7[6] = new String[]{"x", "y", "z"};
            objectArray7[5] = var0 -> {
                /*
                 * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                 * 
                 * java.lang.UnsupportedOperationException
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.NewAnonymousArray.getDimSize(NewAnonymousArray.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.isNewArrayLambda(LambdaRewriter.java:455)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteDynamicExpression(LambdaRewriter.java:409)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteDynamicExpression(LambdaRewriter.java:167)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteExpression(LambdaRewriter.java:105)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.rewriters.ExpressionRewriterHelper.applyForwards(ExpressionRewriterHelper.java:12)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractMemberFunctionInvokation.applyExpressionRewriterToArgs(AbstractMemberFunctionInvokation.java:101)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractMemberFunctionInvokation.applyExpressionRewriter(AbstractMemberFunctionInvokation.java:88)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteExpression(LambdaRewriter.java:103)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractMemberFunctionInvokation.applyExpressionRewriter(AbstractMemberFunctionInvokation.java:87)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteExpression(LambdaRewriter.java:103)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.rewriters.ExpressionRewriterHelper.applyForwards(ExpressionRewriterHelper.java:12)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractMemberFunctionInvokation.applyExpressionRewriterToArgs(AbstractMemberFunctionInvokation.java:101)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractMemberFunctionInvokation.applyExpressionRewriter(AbstractMemberFunctionInvokation.java:88)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteExpression(LambdaRewriter.java:103)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.rewriters.ExpressionRewriterHelper.applyForwards(ExpressionRewriterHelper.java:12)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractMemberFunctionInvokation.applyExpressionRewriterToArgs(AbstractMemberFunctionInvokation.java:101)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractMemberFunctionInvokation.applyExpressionRewriter(AbstractMemberFunctionInvokation.java:88)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteExpression(LambdaRewriter.java:103)
                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredExpressionStatement.rewriteExpressions(StructuredExpressionStatement.java:70)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewrite(LambdaRewriter.java:88)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.rewriteLambdas(Op04StructuredStatement.java:1137)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:912)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
                 *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
                 *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
                 *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
                 *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
                 *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
                 *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
                 *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
                 *     at org.benf.cfr.reader.Main.main(Main.java:54)
                 */
                throw new IllegalStateException("Decompilation failed");
            };
            objectArray7[4] = l10;
            objectArray7[3] = "{\"x\":{\"type\":\"integer\"},\"y\":{\"type\":\"integer\"},\"z\":{\"type\":\"integer\"}}";
            objectArray7[2] = true;
            objectArray7[1] = "Read a loaded block, state, and collision boxes at world coordinates.";
            objectArray7[0] = "block";
            jl_.b(objectArray7);
            Object[] objectArray8 = new Object[7];
            objectArray8[6] = new String[0];
            objectArray8[5] = jsonObject -> {
                block6: {
                    String string;
                    JsonObject jsonObject2;
                    long l;
                    long l10;
                    block5: {
                        long l11;
                        long l12 = l11 = f ^ 0x23786395D5ADL;
                        l10 = l12 ^ 0x7939BD7885A9L;
                        l = l12 ^ 0x2A85860FC823L;
                        boolean bl = jl_.b();
                        try {
                            jsonObject2 = jsonObject;
                            string = "module";
                            if (!bl) break block5;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            try {
                                throw jk_.a((IllegalArgumentException)illegalArgumentException);
                            }
                            catch (IllegalArgumentException illegalArgumentException2) {
                                throw jk_.a((IllegalArgumentException)illegalArgumentException2);
                            }
                        }
                        {
                            if (!jsonObject2.has(string)) break block6;
                        }
                        jsonObject2 = jsonObject;
                        string = "module";
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = jsonObject2.get(string).getAsString();
                    objectArray[0] = l;
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = true;
                    objectArray2[1] = l10;
                    objectArray2[0] = jk_.a(objectArray);
                    return jk_.e(objectArray2);
                }
                JsonArray jsonArray = new JsonArray();
                JsonArray jsonArray2 = jsonArray;
                Boze.a((Object[])new Object[0]).a.forEach(module -> {
                    long l = f ^ 0x2EA107F05652L;
                    long l10 = l ^ 0x74E0D91D0656L;
                    Object[] objectArray = new Object[3];
                    objectArray[2] = false;
                    objectArray[1] = l10;
                    objectArray[0] = module;
                    jsonArray2.add(jk_.e(objectArray));
                });
                return jsonArray;
            };
            objectArray8[4] = l10;
            objectArray8[3] = "{\"module\":{\"type\":\"string\"}}";
            objectArray8[2] = true;
            objectArray8[1] = "List Boze modules, or inspect all settings of one module (including hidden settings).";
            objectArray8[0] = "modules";
            jl_.b(objectArray8);
            Object[] objectArray9 = new Object[7];
            objectArray9[6] = new String[]{"module", "enabled"};
            objectArray9[5] = jsonObject -> {
                long l;
                long l10 = l = f ^ 0x33564C892A7CL;
                long l11 = l10 ^ 0x691792647A78L;
                long l12 = l10 ^ 0x5ED66BEBFF89L;
                long l13 = l10 ^ 0x3AABA91337F2L;
                Object[] objectArray = new Object[2];
                objectArray[1] = jsonObject.get("module").getAsString();
                objectArray[0] = l13;
                Module module = jk_.a(objectArray);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l12;
                objectArray2[0] = jsonObject.get("enabled").getAsBoolean();
                module.n(objectArray2);
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = false;
                objectArray3[1] = l11;
                objectArray3[0] = module;
                return jk_.e(objectArray3);
            };
            objectArray9[4] = l10;
            objectArray9[3] = "{\"module\":{\"type\":\"string\"},\"enabled\":{\"type\":\"boolean\"}}";
            objectArray9[2] = false;
            objectArray9[1] = "Enable or disable a Boze module through its normal lifecycle.";
            objectArray9[0] = "module_set";
            jl_.b(objectArray9);
            CallSite callSite = StringDecryptor.a("r", (long)2752590909843228668L, (long)l);
            Object[] objectArray10 = new Object[7];
            objectArray10[6] = new String[]{"module", "path", "value"};
            objectArray10[5] = jsonObject -> {
                Module module;
                long l;
                block5: {
                    String string;
                    long l10;
                    block6: {
                        long l11;
                        long l12 = l11 = f ^ 0x67AE5453C220L;
                        l = l12 ^ 0x3DEF8ABE9224L;
                        l10 = l12 ^ 0x2CAF4A081BDCL;
                        long l13 = l12 ^ 0x6E53B1C9DFAEL;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = jsonObject.get("module").getAsString();
                        objectArray[0] = l13;
                        module = jk_.a(objectArray);
                        string = jsonObject.get("path").getAsString();
                        boolean bl = jl_.b();
                        String string2 = string;
                        boolean bl2 = module.a(new Object[0]).stream().anyMatch(option -> {
                            long l = f ^ 0x57F93E5A31F8L;
                            long l10 = l ^ 0x37EBBD2ED2CFL;
                            Object[] objectArray = new Object[2];
                            objectArray[1] = option;
                            objectArray[0] = l10;
                            return jk_.a(objectArray).equalsIgnoreCase(string2);
                        });
                        try {
                            if (!bl) break block5;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            try {
                                throw jk_.a((IllegalArgumentException)illegalArgumentException);
                            }
                            catch (IllegalArgumentException illegalArgumentException2) {
                                throw jk_.a((IllegalArgumentException)illegalArgumentException2);
                            }
                        }
                        if (bl2) break block6;
                        throw new IllegalArgumentException("Unknown setting path");
                    }
                    String string3 = jsonObject.get("value").getAsString();
                    String string4 = string.toLowerCase(Locale.ROOT);
                    String string5 = module.c.toLowerCase(Locale.ROOT);
                    Object[] objectArray = new Object[2];
                    objectArray[1] = "set " + string5 + " " + string4 + " " + string3;
                    objectArray[0] = l10;
                    jk_.d(objectArray);
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = true;
                objectArray[1] = l;
                objectArray[0] = module;
                return jk_.e(objectArray);
            };
            objectArray10[4] = l10;
            objectArray10[3] = "{\"module\":{\"type\":\"string\"},\"path\":{\"type\":\"string\"},\"value\":{\"type\":\"string\"}}";
            objectArray10[2] = false;
            objectArray10[1] = "Set a setting using its normal Brigadier parser and callbacks. Use the path from modules; value is command syntax.";
            objectArray10[0] = "setting_set";
            jl_.b(objectArray10);
            Object[] objectArray11 = new Object[7];
            objectArray11[6] = new String[]{"command"};
            objectArray11[5] = jsonObject -> {
                long l;
                long l10 = l = f ^ 0x5BB4EC7AC9DEL;
                long l11 = l10 ^ 0x20A045EE6402L;
                long l12 = l10 ^ 0x10B5F2211022L;
                Object[] objectArray = new Object[4];
                objectArray[3] = 2048;
                objectArray[2] = l11;
                objectArray[1] = "command";
                objectArray[0] = jsonObject;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = jk_.b(objectArray);
                objectArray2[0] = l12;
                jk_.d(objectArray2);
                return new JsonPrimitive("executed");
            };
            objectArray11[4] = l10;
            objectArray11[3] = "{\"command\":{\"type\":\"string\",\"maxLength\":2048}}";
            objectArray11[2] = false;
            objectArray11[1] = "Execute a Boze command without its chat prefix. May change modules or test state.";
            objectArray11[0] = "client_command";
            jl_.b(objectArray11);
            CallSite callSite2 = callSite;
            try {
                Object[] objectArray12 = new Object[7];
                objectArray12[6] = new String[]{"command"};
                objectArray12[5] = jsonObject -> {
                    long l;
                    long l10 = l = f ^ 0x620F7EE66598L;
                    long l11 = l10 ^ 0x191BD772C844L;
                    long l12 = l10 ^ 0x623949558B6BL;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l12;
                    jk_.e(objectArray);
                    Object[] objectArray2 = new Object[4];
                    objectArray2[3] = 2048;
                    objectArray2[2] = l11;
                    objectArray2[1] = "command";
                    objectArray2[0] = jsonObject;
                    jk_.a.player.connection.sendCommand(jk_.b(objectArray2));
                    return new JsonPrimitive("sent; inspect game state/events for result");
                };
                objectArray12[4] = l10;
                objectArray12[3] = "{\"command\":{\"type\":\"string\",\"maxLength\":2048}}";
                objectArray12[2] = false;
                objectArray12[1] = "Send a Minecraft command in singleplayer (or explicitly enabled multiplayer). No slash prefix.";
                objectArray12[0] = "server_command";
                jl_.b(objectArray12);
                Object[] objectArray13 = new Object[7];
                objectArray13[6] = new String[]{"yaw", "pitch"};
                objectArray13[5] = jsonObject -> {
                    long l;
                    long l10 = l = f ^ 0x4E35D44BCC90L;
                    long l11 = l10 ^ 0x21A6E19395C0L;
                    long l12 = l10 ^ 0x1759FD3C9D54L;
                    long l13 = l10 ^ 0x4E03E3F82263L;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l13;
                    jk_.e(objectArray);
                    Object[] objectArray2 = new Object[6];
                    objectArray2[5] = 360000.0;
                    objectArray2[4] = -360000.0;
                    objectArray2[3] = 0.0;
                    objectArray2[2] = "yaw";
                    objectArray2[1] = jsonObject;
                    objectArray2[0] = l12;
                    jk_.a.player.setYRot((float)jk_.a(objectArray2));
                    Object[] objectArray3 = new Object[6];
                    objectArray3[5] = 90.0;
                    objectArray3[4] = -90.0;
                    objectArray3[3] = 0.0;
                    objectArray3[2] = "pitch";
                    objectArray3[1] = jsonObject;
                    objectArray3[0] = l12;
                    jk_.a.player.setXRot((float)jk_.a(objectArray3));
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l11;
                    return jk_.a(objectArray4);
                };
                objectArray13[4] = l10;
                objectArray13[3] = "{\"yaw\":{\"type\":\"number\"},\"pitch\":{\"type\":\"number\",\"minimum\":-90,\"maximum\":90}}";
                objectArray13[2] = false;
                objectArray13[1] = "Set the player's view for a controlled test.";
                objectArray13[0] = "look";
                jl_.b(objectArray13);
                Object[] objectArray14 = new Object[7];
                objectArray14[6] = new String[]{"key"};
                objectArray14[5] = var0 -> {
                    /*
                     * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                     * 
                     * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [54[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
                     *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
                     *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
                     *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
                     *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
                     *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
                     *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
                     *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
                     *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
                     *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
                     *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
                     *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
                     *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
                     *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
                     *     at org.benf.cfr.reader.Main.main(Main.java:54)
                     */
                    throw new IllegalStateException("Decompilation failed");
                };
                objectArray14[4] = l10;
                objectArray14[3] = "{\"key\":{\"type\":\"string\",\"enum\":[\"forward\",\"back\",\"left\",\"right\",\"jump\",\"sneak\",\"sprint\",\"use\",\"attack\",\"release_all\"]},\"ticks\":{\"type\":\"integer\",\"minimum\":1,\"maximum\":200}}";
                objectArray14[2] = false;
                objectArray14[1] = "Hold a named movement/use/attack key for 1-200 ticks, then release automatically. release_all clears harness holds.";
                objectArray14[0] = "input";
                jl_.b(objectArray14);
                Object[] objectArray15 = new Object[7];
                objectArray15[6] = new String[]{"action"};
                objectArray15[5] = var0 -> {
                    /*
                     * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                     * 
                     * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [31[CATCHBLOCK], 32[CATCHBLOCK]], but top level block is 3[TRYBLOCK]
                     *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
                     *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
                     *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
                     *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
                     *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
                     *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
                     *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
                     *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
                     *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
                     *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
                     *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
                     *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
                     *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
                     *     at org.benf.cfr.reader.Main.main(Main.java:54)
                     */
                    throw new IllegalStateException("Decompilation failed");
                };
                objectArray15[4] = l10;
                objectArray15[3] = "{\"action\":{\"type\":\"string\",\"enum\":[\"attack\",\"use\",\"select_slot\",\"close_screen\"]},\"slot\":{\"type\":\"integer\",\"minimum\":0,\"maximum\":8}}";
                objectArray15[2] = false;
                objectArray15[1] = "Perform a vanilla attack/use through Minecraft mixin invokers, select a hotbar slot, or close the screen.";
                objectArray15[0] = "action";
                jl_.b(objectArray15);
                Object[] objectArray16 = new Object[7];
                objectArray16[6] = new String[]{"name"};
                objectArray16[5] = jk_::lambda$register$17;
                objectArray16[4] = l10;
                objectArray16[3] = "{\"name\":{\"type\":\"string\"},\"restore\":{\"type\":\"boolean\"}}";
                objectArray16[2] = false;
                objectArray16[1] = "Save or restore an in-memory snapshot of all module settings and enabled states. At most 8 snapshots.";
                objectArray16[0] = "checkpoint";
                jl_.b(objectArray16);
                if (callSite2 == false) break block5;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)2600664939887387462L, (long)l);
                }
                catch (IllegalArgumentException illegalArgumentException2) {
                    throw StringDecryptor.a("r", (Object)illegalArgumentException2, (long)2600664939887387462L, (long)l);
                }
            }
            {
                StringDecryptor.a("r", (StringDecryptor.a("r", (long)2833200650067105253L, (long)l) == false ? (byte)1 : 0) != 0, (long)2788175360451945520L, (long)l);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] objectArray) {
        block19: {
            block17: {
                block18: {
                    long l = (Long)objectArray[0];
                    l = f ^ l;
                    CallSite callSite = StringDecryptor.a("r", (long)8883667682417547910L, (long)l);
                    try {
                        if (!jl_.a(new Object[0])) {
                            return;
                        }
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)8749755831802510908L, (long)l);
                    }
                    try {
                        ++d;
                        if (callSite != false) break block17;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        try {
                            throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)8749755831802510908L, (long)l);
                        }
                        catch (IllegalArgumentException illegalArgumentException2) {
                            try {
                                throw StringDecryptor.a("r", (Object)illegalArgumentException2, (long)8749755831802510908L, (long)l);
                            }
                            catch (IllegalArgumentException illegalArgumentException3) {
                                try {
                                    throw StringDecryptor.a("r", (Object)illegalArgumentException3, (long)8749755831802510908L, (long)l);
                                }
                                catch (IllegalArgumentException illegalArgumentException4) {
                                    throw StringDecryptor.a("r", (Object)illegalArgumentException4, (long)8749755831802510908L, (long)l);
                                }
                            }
                        }
                    }
                    {
                        if (e != jk_.a.level) break block18;
                        if (jk_.a.player != null) break block19;
                    }
                }
                jk_.c(new Object[0]);
            }
            e = jk_.a.level;
        }
        b.entrySet().removeIf(entry -> {
            long l;
            block5: {
                block6: {
                    long l10 = f ^ 0x5EE3F83F5506L;
                    boolean bl = jl_.b();
                    try {
                        long l11 = (Long)entry.getValue() - d;
                        l = l11 == 0L ? (byte)0 : (l11 < 0L ? (byte)-1 : (byte)1);
                        if (!bl) break block5;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        try {
                            throw jk_.a((IllegalArgumentException)illegalArgumentException);
                        }
                        catch (IllegalArgumentException illegalArgumentException2) {
                            throw jk_.a((IllegalArgumentException)illegalArgumentException2);
                        }
                    }
                    {
                        if (l > 0) break block6;
                    }
                    ((KeyMapping)entry.getKey()).setDown(false);
                    return true;
                }
                ((KeyMapping)entry.getKey()).setDown(true);
                l = 0;
            }
            return (boolean)l;
        });
    }

    private static void c(Object[] objectArray) {
        b.keySet().forEach(keyMapping -> keyMapping.setDown(false));
        b.clear();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method
    // removed duplicate method
    // removed duplicate method

    public static JsonObject d(Object[] objectArray) {
        ItemStack itemStack = (ItemStack)objectArray[0];
        ((Long)objectArray[1]).longValue();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("item", BuiltInRegistries.ITEM.getKey(itemStack.getItem()).toString());
        jsonObject.addProperty("count", itemStack.getCount());
        return jsonObject;
    }
    // removed duplicate method
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static JsonObject e(Object[] var0) {
        block39: {
            var1_1 = (Module)var0[0];
            var2_2 = (Long)var0[1];
            var4_3 = (Boolean)var0[2];
            v0 = var2_2 = jk_.f ^ var2_2;
            var5_4 = v0 ^ 100890424993004L;
            var7_5 = v0 ^ 134215842425773L;
            var9_6 = v0 ^ 108266296586333L;
            var12_7 = new JsonObject();
            var11_8 = StringDecryptor.a("r", (long)6232792703082195812L, (long)var2_2);
            try {
                var12_7.addProperty("name", var1_1.c);
                var12_7.addProperty("enabled", (boolean)StringDecryptor.a("\u00fd", (Object)var1_1, (Object)new Object[0], (long)6240792147293994758L, (long)var2_2));
                if (!var4_3) break block39;
            }
            catch (IllegalArgumentException v1) {
                throw StringDecryptor.a("r", (Object)v1, (long)6232514311885197615L, (long)var2_2);
            }
            var13_9 = new JsonArray();
            var14_10 = StringDecryptor.a("\u00fd", (Object)var1_1, (Object)new Object[0], (long)6229431588485484360L, (long)var2_2).iterator();
            while (var14_10.hasNext()) {
                block42: {
                    block41: {
                        block40: {
                            var15_11 = (Option)var14_10.next();
                            var16_12 = new JsonObject();
                            v2 = new Object[2];
                            v2[1] = var15_11;
                            v2[0] = var5_4;
                            var16_12.addProperty("path", jk_.a(v2));
                            var16_12.addProperty("type", var15_11.getClass().getSimpleName());
                            var16_12.addProperty("description", var15_11.b);
                            var16_12.addProperty("visible", var15_11.e(new Object[0]));
                            v3 = new Object[1];
                            v3[0] = var7_5;
                            var16_12.addProperty("nbt", var15_11.e(v3).toString());
                            v4 = new Object[1];
                            v4[0] = var9_6;
                            var17_13 = var15_11.a(v4);
                            try {
                                try {
                                    v5 = var17_13;
                                }
                                catch (IllegalArgumentException v6) {
                                    throw StringDecryptor.a("r", (Object)v6, (long)6232514311885197615L, (long)var2_2);
                                }
                                if (!(v5 instanceof Enum)) break block40;
                            }
                            catch (IllegalArgumentException v7) {
                                throw StringDecryptor.a("r", (Object)v7, (long)6232514311885197615L, (long)var2_2);
                            }
                            var18_14 = (Enum)var17_13;
                            var16_12.add("choices", jl_.a.toJsonTree(var18_14.getDeclaringClass().getEnumConstants()));
                        }
                        try {
                            if (var17_13 != null) {
                            }
                            // pseudo: GOTO lbl114
                        }
                        catch (IllegalArgumentException v8) {
                            throw StringDecryptor.a("r", (Object)v8, (long)6232514311885197615L, (long)var2_2);
                        }
                        try {
                            v9 = var17_13 instanceof Number;
                        }
                        catch (IllegalArgumentException v10) {
                            try {
                                throw StringDecryptor.a("r", (Object)v10, (long)6232514311885197615L, (long)var2_2);
                            }
                            catch (IllegalArgumentException v11) {
                                throw StringDecryptor.a("r", (Object)v11, (long)6232514311885197615L, (long)var2_2);
                            }
                        }
                        {
                            if (v9) { /* pseudo: GOTO lbl114 */ }
                        }
                        try {
                            try {
                                if (!(var17_13 instanceof Boolean)) {
                                }
                                // pseudo: GOTO lbl114
                            }
                            catch (IllegalArgumentException v12) {
                                throw StringDecryptor.a("r", (Object)v12, (long)6232514311885197615L, (long)var2_2);
                            }
                            v13 = var17_13 instanceof String;
                        }
                        catch (IllegalArgumentException v14) {
                            throw StringDecryptor.a("r", (Object)v14, (long)6232514311885197615L, (long)var2_2);
                        }
                        try {
                            try {
                                if (!v13) {
                                }
                                // pseudo: GOTO lbl114
                            }
                            catch (IllegalArgumentException v15) {
                                throw StringDecryptor.a("r", (Object)v15, (long)6232514311885197615L, (long)var2_2);
                            }
                            v16 = var17_13 instanceof Enum;
                        }
                        catch (IllegalArgumentException v17) {
                            throw StringDecryptor.a("r", (Object)v17, (long)6232514311885197615L, (long)var2_2);
                        }
                        try {
                            try {
                                if (!v16) {
                                }
                                // pseudo: GOTO lbl114
                            }
                            catch (IllegalArgumentException v18) {
                                throw StringDecryptor.a("r", (Object)v18, (long)6232514311885197615L, (long)var2_2);
                            }
                            v19 = var17_13 instanceof double[];
                        }
                        catch (IllegalArgumentException v20) {
                            throw StringDecryptor.a("r", (Object)v20, (long)6232514311885197615L, (long)var2_2);
                        }
                        try {
                            try {
                                if (!v19) {
                                }
                                // pseudo: GOTO lbl114
                            }
                            catch (IllegalArgumentException v21) {
                                throw StringDecryptor.a("r", (Object)v21, (long)6232514311885197615L, (long)var2_2);
                            }
                            v22 = var17_13 instanceof int[];
                        }
                        catch (IllegalArgumentException v23) {
                            throw StringDecryptor.a("r", (Object)v23, (long)6232514311885197615L, (long)var2_2);
                        }
                        try {
                            if (!v22) break block41;
lbl114:
                            // 7 sources

                            var16_12.add("value", jl_.a.toJsonTree(var17_13));
                            break block42;
                        }
                        catch (IllegalArgumentException v24) {
                            try {
                                throw StringDecryptor.a("r", (Object)v24, (long)6232514311885197615L, (long)var2_2);
                            }
                            catch (IllegalArgumentException v25) {
                                throw StringDecryptor.a("r", (Object)v25, (long)6232514311885197615L, (long)var2_2);
                            }
                        }
                    }
                    var16_12.addProperty("value", String.valueOf(var17_13));
                }
                var13_9.add(var16_12);
            }
            var12_7.add("settings", var13_9);
        }
        return var12_7;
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ JsonElement lambda$register$17(JsonObject var0) {
        block23: {
            block22: {
                var1_1 = jk_.f ^ 1186235479421L;
                var3_2 = var1_1 ^ 134142980282529L;
                v0 = new Object[4];
                v0[3] = 80;
                v0[2] = var3_2;
                v0[1] = "name";
                v0[0] = var0;
                var6_3 = jk_.b(v0);
                var5_4 = jl_.c();
                try {
                    v1 = var0.has("restore");
                }
                catch (IllegalArgumentException v2) {
                    try {
                        throw jk_.a((IllegalArgumentException)v2);
                    }
                    catch (IllegalArgumentException v3) {
                        try {
                            throw jk_.a((IllegalArgumentException)v3);
                        }
                        catch (IllegalArgumentException v4) {
                            throw jk_.a((IllegalArgumentException)v4);
                        }
                    }
                }
                {
                    if (!v1) { /* pseudo: GOTO lbl55 */ }
                    v5 = var0.get("restore").getAsBoolean();
                }
                if (!v5) { /* pseudo: GOTO lbl55 */ }
                var7_5 = (Map)jk_.c.get(var6_3);
                try {
                    v6 = var7_5;
                }
                catch (IllegalArgumentException v7) {
                    try {
                        throw jk_.a((IllegalArgumentException)v7);
                    }
                    catch (IllegalArgumentException v8) {
                        throw jk_.a((IllegalArgumentException)v8);
                    }
                }
                {
                    if (v6 != null) break block22;
                    throw new IllegalArgumentException("Unknown checkpoint");
                }
            }
            // pseudo: var7_5.keySet().forEach((Consumer<Module>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, lambda$register$18(dev.boze.client.Module ), (Ldev/boze/client/Module;)V)());
            // pseudo: var7_5.forEach((BiConsumer<Module, CompoundTag>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)V, lambda$register$19(dev.boze.client.Module net.minecraft.nbt.CompoundTag ), (Ldev/boze/client/Module;Lnet/minecraft/nbt/CompoundTag;)V)());
            try {
                // pseudo: var7_5.forEach((BiConsumer<Module, CompoundTag>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)V, lambda$register$20(dev.boze.client.Module net.minecraft.nbt.CompoundTag ), (Ldev/boze/client/Module;Lnet/minecraft/nbt/CompoundTag;)V)());
                return new JsonPrimitive(var6_3);
lbl55:
                // 2 sources

                v9 = jk_.c.size();
            }
            catch (IllegalArgumentException v10) {
                throw jk_.a((IllegalArgumentException)v10);
            }
            try {
                try {
                    if (v9 < 8) break block23;
                }
                catch (IllegalArgumentException v11) {
                    throw jk_.a((IllegalArgumentException)v11);
                }
                v12 = jk_.c.containsKey(var6_3);
            }
            catch (IllegalArgumentException v13) {
                throw jk_.a((IllegalArgumentException)v13);
            }
            try {
                if (!v12) {
                    throw new IllegalStateException("Checkpoint limit reached");
                }
            }
            catch (IllegalArgumentException v14) {
                throw jk_.a((IllegalArgumentException)v14);
            }
        }
        var7_6 = new IdentityHashMap<K, V>();
        var8_7 = var7_6;
        // pseudo: Boze.a((Object[])new Object[0]).a.forEach((Consumer<Module>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, lambda$register$21(java.util.Map dev.boze.client.Module ), (Ldev/boze/client/Module;)V)(var8_7));
        jk_.c.put(var6_3, var7_6);
        return new JsonPrimitive(var6_3);
    }

    private static /* synthetic */ void lambda$register$21(Map map, Module module) {
        long l = f ^ 0x4969B54A54C5L;
        long l10 = l ^ 0x8A8D853B8B3L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        map.put(module, module.e(objectArray).copy());
    }

    private static /* synthetic */ void lambda$register$20(Module module, CompoundTag compoundTag) {
        long l = f ^ 0x6CF2E8099B2L;
        long l10 = l ^ 0x76251A820950L;
        Object[] objectArray = new Object[2];
        objectArray[1] = compoundTag.getBooleanOr("State", false);
        objectArray[0] = l10;
        module.o(objectArray);
    }

    private static /* synthetic */ void lambda$register$19(Module module, CompoundTag compoundTag) {
        long l = f ^ 0x9D7EA315847L;
        CompoundTag compoundTag2 = compoundTag.copy();
        compoundTag2.putBoolean("State", false);
        module.a(compoundTag2);
    }

    private static /* synthetic */ void lambda$register$18(Module module) {
        long l = f ^ 0x278714D3F1B0L;
        long l10 = l ^ 0x576D20D16152L;
        Object[] objectArray = new Object[2];
        objectArray[1] = false;
        objectArray[0] = l10;
        module.o(objectArray);
    }

    static {
        f = 107276411656159L;
        i = new HashMap(13);
        a = Minecraft.getInstance();
        b = new IdentityHashMap();
        c = new HashMap();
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

