/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.ChatUtility;
import dev.boze.client.StringDecryptor;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.fI;
import dev.boze.client.fN;
import dev.boze.client.uT;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class eP
extends ek_ {
    private static final long f = 109026917883207L;
    private static final Map i = new HashMap(13);

    public eP() {
        super("friends", "Friends", "Manage friends", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = fN.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eP.c>";
        literalArgumentBuilder.then(eP.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eP.c>"}).then(eP.a(objectArray2).executes(eP::lambda$build$0)));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = fI.a(new Object[0]);
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eP.c>";
        literalArgumentBuilder.then(eP.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eP.c>"}).then(eP.a(objectArray3).executes(eP::lambda$build$1)));
        literalArgumentBuilder.then(eP.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eP.c>"}).executes(commandContext -> {
            long l;
            long l10 = l = f ^ 0xA32D8A94194L;
            long l11 = l10 ^ 0x4E02F83A7BD0L;
            long l12 = l11 >>> 16;
            int n = (int)(l11 << 48 >>> 48);
            long l13 = l10 ^ 0x6A33CDE3BE87L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l13;
            objectArray[1] = new Object[0];
            objectArray[0] = "Friends: " + ((ArrayList)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)6402759073240533303L, (long)l))).size();
            ChatUtility.c(objectArray);
            ChatUtility.a(l12, "Friends", StringDecryptor.a("r", (Object)new Object[0], (long)6402759073240533303L, (long)l).stream().map(uT::a).toList(), (short)n);
            return 1;
        }));
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ int lambda$build$1(CommandContext var0) {
        v0 = var1_1 = eP.f ^ 105486761082624L;
        var3_2 = v0 ^ 80930006709632L;
        var5_3 = v0 ^ 8216703125125L;
        var7_4 = eU.a();
        try {
            block9: {
                v1 = new Object[2];
                v1[1] = "player";
                v1[0] = var0;
                var8_5 = fI.a(v1);
                if (var7_4 == 0) break block9;
                {
                    if (true) { // pseudo catch (Exception v2)
                        throw eP.a((Exception)v2);
                    }
                    // pseudo: try [egrp 2[TRYBLOCK] [6 : 61->149)] {
lbl21:
                    // 1 sources

                    if (StringDecryptor.a("r", (Object)new Object[]{var8_5}, (long)2664935315229470593L, (long)var1_1) != false) {
                        v3 = new Object[4];
                        v3[3] = new Object[]{var8_5.a()};
                        v3[2] = "Unfriended (highlight)%s";
                        v3[1] = "Friends";
                        v3[0] = var5_3;
                        ChatUtility.d(v3);
                    }
                    // pseudo: GOTO lbl39
                }
lbl31:
                // 1 sources

                if (true) { // pseudo catch (Exception v4)
                    throw eP.a((Exception)v4);
                }
            }
            try {
                if (var7_4 != 0) return 1;
lbl39:
                // 2 sources

                v5 = new Object[3];
                v5[2] = new Object[0];
                v5[1] = var3_2;
                v5[0] = "That person is already unfriended.";
                ChatUtility.h(v5);
                return 1;
            }
            catch (Exception v6) {
                throw eP.a((Exception)v6);
            }
        }
        catch (Exception var8_6) {
            v7 = new Object[3];
            v7[2] = new Object[0];
            v7[1] = var3_2;
            v7[0] = "That person is already unfriended.";
            ChatUtility.h(v7);
        }
        return 1;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ int lambda$build$0(CommandContext var0) {
        v0 = var1_1 = eP.f ^ 107745517394256L;
        var3_2 = v0 ^ 102298612217472L;
        var5_3 = v0 ^ 131477638173648L;
        var7_4 = v0 ^ 43228188599171L;
        var9_5 = v0 ^ 63187022880981L;
        var11_6 = eU.e();
        try {
            block9: {
                v1 = new Object[2];
                v1[1] = var0;
                v1[0] = var7_4;
                var12_7 = fN.a(v1).getProfile();
                var13_9 = new uT(var12_7.name());
                if (var11_6 != 0) break block9;
                {
                    if (true) { // pseudo catch (Exception v2)
                        throw eP.a((Exception)v2);
                    }
                    // pseudo: try [egrp 2[TRYBLOCK] [6 : 96->194)] {
lbl25:
                    // 1 sources

                    v3 = new Object[2];
                    v3[1] = var3_2;
                    v3[0] = var13_9;
                    if (StringDecryptor.a("r", (Object)v3, (long)4824781041306884122L, (long)var1_1) != false) {
                        v4 = new Object[4];
                        v4[3] = new Object[]{var13_9.a()};
                        v4[2] = "Friended (highlight)%s";
                        v4[1] = "Friends";
                        v4[0] = var9_5;
                        ChatUtility.d(v4);
                    }
                    // pseudo: GOTO lbl47
                }
lbl39:
                // 1 sources

                if (true) { // pseudo catch (Exception v5)
                    throw eP.a((Exception)v5);
                }
            }
            try {
                if (var11_6 == 0) return 1;
lbl47:
                // 2 sources

                v6 = new Object[3];
                v6[2] = new Object[0];
                v6[1] = var5_3;
                v6[0] = "That person is already friended.";
                ChatUtility.h(v6);
                return 1;
            }
            catch (Exception v7) {
                throw eP.a((Exception)v7);
            }
        }
        catch (Exception var12_8) {
            v8 = new Object[3];
            v8[2] = new Object[0];
            v8[1] = var5_3;
            v8[0] = "Error friending player";
            ChatUtility.h(v8);
        }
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

