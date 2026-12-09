/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client;

import com.google.gson.JsonParser;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.Boze;
import dev.boze.client.dC;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.r5;
import dev.boze.client.sQ;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import org.lwjgl.glfw.GLFW;

public class eT
extends ek_ {
    private static final long f = 12570030644540L;
    private static final Map i = new HashMap(13);

    public eT() {
        super("loadalt", "LoadAlt", "Load a shared Microsoft account from a share string in your clipboard", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.executes(this::lambda$build$0);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$0(CommandContext var1_1) {
        block31: {
            block30: {
                block29: {
                    block28: {
                        block27: {
                            v0 = var2_2 = eT.f ^ 110532435497411L;
                            var4_3 = v0 ^ 92119910279706L;
                            var6_4 = v0 ^ 123925966234049L;
                            var8_5 = v0 ^ 9503724918785L;
                            var10_6 = v0 ^ 12812454334427L;
                            var12_7 = v0 ^ 102482213699955L;
                            var15_8 = GLFW.glfwGetClipboardString((long)eT.l.getWindow().handle());
                            var14_9 = eU.a();
                            if (var14_9 == 0) return 1;
                            {
                                if (true) { // pseudo catch (Exception v1)
                                    throw eT.a((Exception)v1);
                                }
                            }
                            if (var15_8 != null) {
                                break block27;
                            }
                            // pseudo: GOTO lbl38
                        }
                        v2 = var15_8;
                        break block28;
                        if (true) { // pseudo catch (Exception v3)
                            throw eT.a((Exception)v3);
                        }
                    }
                    try {
                        block32: {
                            if (!v2.isBlank()) break block29;
                            break block32;
                            if (true) { // pseudo catch (Exception v4)
                                throw eT.a((Exception)v4);
                            }
                        }
                        v5 = new Object[3];
                        v5[2] = var8_5;
                        v5[1] = new Object[0];
                        v5[0] = "Your clipboard is empty.";
                        this.f(v5);
                        return 1;
                    }
                    catch (Exception v6) {
                        throw eT.a((Exception)v6);
                    }
                }
                var15_8 = var15_8.trim();
                try {
                    var17_10 = Base64.getDecoder().decode(var15_8);
                    var18_12 = new String((byte[])var17_10, StandardCharsets.UTF_8);
                    var16_13 = JsonParser.parseString(var18_12).getAsJsonObject();
                }
                catch (Exception var17_11) {
                    v7 = new Object[3];
                    v7[2] = var8_5;
                    v7[1] = new Object[0];
                    v7[0] = "Your clipboard doesn't contain a valid share string.";
                    this.f(v7);
                    return 1;
                }
                try {
                    if (!var16_13.has("type")) { /* pseudo: GOTO lbl89 */ }
                    // pseudo: GOTO lbl73
                }
                catch (Exception v8) {
                    throw eT.a((Exception)v8);
lbl73:
                    // 1 sources

                    try {
                        v9 = var16_13.get("type").getAsString().equals(dC.Microsoft.name());
                        // pseudo: GOTO lbl81
                    }
                    catch (Exception v10) {
                        throw eT.a((Exception)v10);
lbl81:
                        // 1 sources

                        try {
                            if (v9) break block30;
                            // pseudo: GOTO lbl89
                        }
                        catch (Exception v11) {
                            try {
                                throw eT.a((Exception)v11);
lbl89:
                                // 2 sources

                                v12 = new Object[3];
                                v12[2] = var8_5;
                                v12[1] = new Object[0];
                                v12[0] = "That share string is not a Microsoft account.";
                                this.f(v12);
                                return 1;
                            }
                            catch (Exception v13) {
                                throw eT.a((Exception)v13);
                            }
                        }
                    }
                }
            }
            v14 = new Object[2];
            v14[1] = var6_4;
            v14[0] = var16_13;
            var17_10 = (r5)new r5(null).a(v14);
            try {
                if (!Boze.a(new Object[0]).a(new Object[]{var17_10})) break block31;
                // pseudo: GOTO lbl116
            }
            catch (Exception v15) {
                try {
                    throw eT.a((Exception)v15);
lbl116:
                    // 1 sources

                    v16 = new Object[3];
                    v16[2] = var8_5;
                    v16[1] = new Object[0];
                    v16[0] = "That account is already added.";
                    this.f(v16);
                    return 1;
                }
                catch (Exception v17) {
                    throw eT.a((Exception)v17);
                }
            }
        }
        Boze.a(new Object[0]).a(new Object[]{var17_10});
        v18 = new Object[1];
        v18[0] = var12_7;
        v19 = new Object[4];
        v19[3] = Boze.a(new Object[0]).a(v18);
        v19[2] = "accounts";
        v19[1] = Boze.c;
        v19[0] = var4_3;
        sQ.e(v19);
        v20 = new Object[3];
        v20[2] = var10_6;
        v20[1] = new Object[]{var17_10.a()};
        v20[0] = "Account (highlight)%s(default) added.";
        this.d(v20);
        return 1;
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

