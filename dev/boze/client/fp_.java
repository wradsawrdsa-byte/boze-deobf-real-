/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.api.addon.AddonModule;
import dev.boze.api.client.ModuleManager;
import dev.boze.api.client.module.BaseModule;
import dev.boze.client.ClientModuleWrapper;
import dev.boze.client.Module;
import dev.boze.client.ModuleRegistry;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.eU;
import dev.boze.client.ej_;
import dev.boze.client.ek_;
import dev.boze.client.jS;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;

public class fp_
extends ek_ {
    private static final long f = 3400478097336L;
    private static final Map i = new HashMap(13);

    public fp_() {
        super("set", "Set", "Set settings", new String[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void c(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object[] v13 = new Object[0];
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object[] v23 = new Object[0];
        Object[] v3 = new Object[0];
        Object v4 = null;
        Object[] v5 = new Object[0];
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
        Object var16_13 = null;
        boolean var16_14 = false;
        Object var17_15 = null;
        Object var18_16 = null;
        Object var2_3 = null;
        long var3_2 = 0L;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block51: {
            var3_2 = (Long)var1_1[0];
            var2_3 = (LiteralArgumentBuilder)var1_1[1];
            v0 = var3_2;
            var5_4 = v0 ^ 52465454441154L;
            var7_5 = v0 ^ 61305841182343L;
            var9_6 = v0 ^ 112874938103462L;
            var12_7 = StringDecryptor.a("r", (Object)new Object[0], (long)4337928481014491477L, (long)var3_2).a.iterator();
            var11_8 = StringDecryptor.a("r", (long)4406267816643464015L, (long)var3_2);
            block26: while (var12_7.hasNext()) {
                v1 = var12_7.next();
                do {
                    block64: {
                        block65: {
                            block63: {
                                block62: {
                                    block52: {
                                        block61: {
                                            block58: {
                                                block59: {
                                                    block60: {
                                                        var13_9 = (Module)v1;
                                                        var14_10 = LiteralArgumentBuilder.literal(var13_9.c.toLowerCase(Locale.ROOT));
                                                        v2 = StringDecryptor.a("\u00fd", (Object)var13_9, (Object)new Object[0], (long)4562460769986225770L, (long)var3_2).iterator();
                                                        if (var11_8 == false) break block51;
                                                        var15_11 = v2;
                                                        while (var15_11.hasNext()) {
                                                            var16_12 = (Option)var15_11.next();
                                                            v3 = new Object[2];
                                                            v3[1] = var14_10;
                                                            v3[0] = var5_4;
                                                            var16_12.g(v3);
                                                            v4 /* !! */  = var11_8;
                                                            if (var3_2 >= 0L) {
                                                                if (v4 /* !! */ ) continue;
                                                            }
                                                            // pseudo: GOTO lbl108
                                                        }
                                                        v5 = new Object[2];
                                                        v5[1] = var7_5;
                                                        v5[0] = var13_9;
                                                        v6 = var15_11 = (ClientModuleWrapper)ModuleRegistry.a.a(v5);
                                                        if (var3_2 < 0L) { /* pseudo: GOTO lbl110 */ }
                                                        v7 = var11_8;
                                                        if (var3_2 <= 0L) break block58;
                                                        if (v7 == false) break block59;
                                                        if (v6 == null) break block60;
                                                        for (Object var17_15 : var15_11.getOptions()) {
                                                            block54: {
                                                                block53: {
                                                                    v8 = var17_15 instanceof jS;
                                                                    v9 = var11_8;
                                                                    if (var3_2 < 0L) { /* pseudo: GOTO lbl48 */ }
                                                                    if (v9 == false) break block52;
                                                                    try {
                                                                        v9 = var11_8;
lbl48:
                                                                        // 2 sources

                                                                        if (v9 == false) break block53;
                                                                    }
                                                                    catch (MatchException v10) {
                                                                        throw v10;
                                                                    }
                                                                    catch (MatchException v11) {
                                                                        throw v11;
                                                                    }
                                                                    if (var3_2 <= 0L) break block54;
                                                                    if (v8) break block53;
                                                                    v13 = new Object[3];
                                                                    v13[2] = var9_6;
                                                                    v13[1] = var14_10;
                                                                    v13[0] = var17_15;
                                                                    ej_.a(v13);
                                                                }
                                                                v14 = var11_8;
                                                            }
                                                            if (v14 != false) continue;
                                                        }
                                                    }
                                                    if (var3_2 < 0L) continue block26;
                                                    v15 = var15_11;
                                                }
                                                if (var3_2 <= 0L) break block61;
                                                v7 = var11_8;
                                            }
                                            if (v7 == false) break block61;
                                            if (v15 == null) { /* pseudo: GOTO lbl_1000 */ }
                                            v15 = var15_11;
                                        }
                                        // pseudo: if (v15.getOptions().stream().anyMatch((Predicate<dev.boze.api.option.Option>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$build$0(dev.boze.api.option.Option ), (Ldev/boze/api/option/Option;)Z)())) {
                                            v8 = true;
                                        } if (true) {
                                        // 2 sources

                                        {
                                            v8 = false;
                                        }
                                    }
                                    var16_13 = v8;
                                    v16 /* !! */  = StringDecryptor.a("\u00fd", (Object)var13_9, (Object)new Object[0], (long)4562460769986225770L, (long)var3_2).isEmpty();
                                    if (var3_2 < 0L) break block62;
                                    if (!v16 /* !! */ ) break block63;
                                    v16 /* !! */  = var16_13;
                                }
                                if (var3_2 < 0L) break block64;
                                if (!v16 /* !! */ ) break block65;
                            }
                            var2_3.then(var14_10);
                        }
                        v16 /* !! */  = var11_8;
                    }
                    if (v16 /* !! */ ) continue block26;
                    v1 = ModuleManager.getModules();
                } while (var3_2 < 0L);
            }
            v2 = v1.iterator();
        }
        var12_7 = v2;
        block30: while (true) {
            v4 /* !! */  = var12_7.hasNext();
            while (v4 /* !! */ ) {
                block55: {
                    block56: {
                        block57: {
                            v6 = (BaseModule)var12_7.next();
lbl110:
                            // 2 sources

                            v17 = var13_9 = v6;
                            if (var11_8 != false) {
                                try {
                                    v4 /* !! */  = v17 instanceof AddonModule;
                                    if (var3_2 < 0L) break block55;
                                    if (!v4 /* !! */ ) break block56;
                                }
                                catch (MatchException v18) {
                                    throw v18;
                                }
                                catch (MatchException v19) {
                                    throw v19;
                                }
                                v17 = var13_9;
                            }
                            v20 = var14_10 = (AddonModule)v17;
                            if (var11_8 != false) {
                                try {
                                    if (v20.getOptions().isEmpty()) {
                                        continue block30;
                                    }
                                }
                                catch (MatchException v21) {
                                    throw v21;
                                }
                                catch (MatchException v22) {
                                    throw v22;
                                }
                                v20 = var14_10;
                            }
                            var15_11 = LiteralArgumentBuilder.literal(v20.getName().toLowerCase(Locale.ROOT));
                            var16_14 = false;
                            for (dev.boze.api.option.Option var18_16 : var14_10.getOptions()) {
                                v23 = new Object[3];
                                v23[2] = var9_6;
                                v23[1] = var15_11;
                                v23[0] = var18_16;
                                v4 /* !! */  = ej_.a(v23);
                                if (var3_2 > 0L && var11_8 != false) {
                                    if (!v4 /* !! */ ) continue;
                                    var16_14 = true;
                                    continue;
                                }
                                break block57;
                            }
                            if (var3_2 < 0L) break block56;
                            v4 /* !! */  = var16_14;
                        }
                        if (var3_2 <= 0L) break block55;
                        if (v4 /* !! */ ) {
                            var2_3.then(var15_11);
                        }
                    }
                    v4 /* !! */  = var11_8;
                }
                if (var3_2 <= 0L) continue;
                if (!v4 /* !! */ ) break block30;
                continue block30;
            }
            break;
        }
    }

    private static /* synthetic */ boolean lambda$build$0(dev.boze.api.option.Option option) {
        boolean bl;
        block2: {
            block3: {
                long l = f ^ 0x2BCE1DEC19E1L;
                int n = eU.a();
                try {
                    bl = option instanceof jS;
                    if (n == 0) break block2;
                    if (bl) break block3;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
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

