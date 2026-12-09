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
import dev.boze.client.fN;
import dev.boze.client.uT;
import java.util.HashMap;
import java.util.Map;

public class em_
extends ek_ {
    private static final long f = 93329948376878L;
    private static final Map i = new HashMap(13);

    public em_() {
        super("add", "Friends", "Add a friend (alias for 'friends add')", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = fN.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/em_.c>";
        literalArgumentBuilder.then(em_.a(objectArray2).executes(em_::lambda$build$0));
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ int lambda$build$0(CommandContext var0) {
        v0 = var1_1 = em_.f ^ 50529940332727L;
        var3_2 = v0 ^ 42649071578382L;
        var5_3 = v0 ^ 13556113770590L;
        var7_4 = v0 ^ 101776135075853L;
        var9_5 = v0 ^ 73356476840795L;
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
                        throw em_.a((Exception)v2);
                    }
                    // pseudo: try [egrp 2[TRYBLOCK] [6 : 96->194)] {
lbl25:
                    // 1 sources

                    v3 = new Object[2];
                    v3[1] = var3_2;
                    v3[0] = var13_9;
                    if (StringDecryptor.a("r", (Object)v3, (long)-7387193068437306476L, (long)var1_1) != false) {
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
                    throw em_.a((Exception)v5);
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
                throw em_.a((Exception)v7);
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

