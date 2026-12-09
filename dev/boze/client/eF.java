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
import java.util.HashMap;
import java.util.Map;

public class eF
extends ek_ {
    private static final long f = 97299724606215L;
    private static final Map i = new HashMap(13);

    public eF() {
        super("del", "Friends", "Remove a friend (alias for 'friends del')", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = fI.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eF.c>";
        literalArgumentBuilder.then(eF.a(objectArray2).executes(eF::lambda$build$0));
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ int lambda$build$0(CommandContext var0) {
        v0 = var1_1 = eF.f ^ 19332154890307L;
        var3_2 = v0 ^ 66700769432707L;
        var5_3 = v0 ^ 125662661568390L;
        var7_4 = eU.e();
        try {
            block9: {
                v1 = new Object[2];
                v1[1] = "player";
                v1[0] = var0;
                var8_5 = fI.a(v1);
                if (var7_4 != 0) break block9;
                {
                    if (true) { // pseudo catch (Exception v2)
                        throw eF.a((Exception)v2);
                    }
                    // pseudo: try [egrp 2[TRYBLOCK] [6 : 61->149)] {
lbl21:
                    // 1 sources

                    if (StringDecryptor.a("r", (Object)new Object[]{var8_5}, (long)430293599482236546L, (long)var1_1) != false) {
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
                    throw eF.a((Exception)v4);
                }
            }
            try {
                if (var7_4 == 0) return 1;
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
                throw eF.a((Exception)v6);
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

