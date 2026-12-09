/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.fM;
import dev.boze.client.lI;
import java.util.HashMap;
import java.util.Map;

public class fr_
extends ek_ {
    private static final long f = 29976882336264L;
    private static final Map i = new HashMap(13);

    public fr_() {
        super("stickytargets", "StickyTargets", "Manage sticky targets", new String[]{"stickytarget"});
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.then(fr_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fr_.c>"}).executes(commandContext -> {
            long l = f ^ 0x5BFEBAC7008CL;
            long l10 = l ^ 0x24F3F4DA91A0L;
            lI.x.c(new Object[0]);
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = new Object[0];
            objectArray[0] = "Target reset";
            this.d(objectArray);
            return 1;
        }));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = fM.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fr_.c>";
        literalArgumentBuilder.then(fr_.a(objectArray2).executes(this::lambda$build$1));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$1(CommandContext var1_1) {
        block23: {
            block22: {
                block21: {
                    v0 = var2_2 = fr_.f ^ 106318186449616L;
                    var4_3 = v0 ^ 33173921307438L;
                    var6_4 = v0 ^ 113768424934448L;
                    var8_5 = v0 ^ 31596133403686L;
                    var10_6 = v0 ^ 34907072044028L;
                    var12_7 = v0 ^ 107458338184932L;
                    var14_8 = v0 ^ 92034195784459L;
                    var16_9 = eU.a();
                    try {
                        v1 = new Object[1];
                        v1[0] = var6_4;
                        v2 = lI.x.b(v1);
                        if (var16_9 == 0) return v2;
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
                        if (v2 != 0) break block21;
                    }
                    v5 = new Object[3];
                    v5[2] = var8_5;
                    v5[1] = new Object[0];
                    v5[0] = "Mode is Hit, set it to Command or Both to set the target by command";
                    this.f(v5);
                    return 1;
                }
                v6 = new Object[2];
                v6[1] = var1_1;
                v6[0] = var12_7;
                var17_10 = fM.a(v6);
                try {
                    try {
                        if (var17_10 != null) break block22;
                    }
                    catch (MatchException v7) {
                        throw new RuntimeException(v7);
                    }
                    v8 = new Object[3];
                    v8[2] = var8_5;
                    v8[1] = new Object[0];
                    v8[0] = "Player not found in visual range";
                    this.f(v8);
                    return 1;
                }
                catch (MatchException v9) {
                    throw new RuntimeException(v9);
                }
            }
            try {
                v10 = lI.x.m(new Object[0]);
            }
            catch (MatchException v11) {
                try {
                    throw new RuntimeException(v11);
                }
                catch (MatchException v12) {
                    try {
                        throw new RuntimeException(v12);
                    }
                    catch (MatchException v13) {
                        try {
                            throw new RuntimeException(v13);
                        }
                        catch (MatchException v14) {
                            throw new RuntimeException(v14);
                        }
                    }
                }
            }
            {
                if (v10) break block23;
                v15 = new Object[1];
                v15[0] = var14_8;
                // pseudo: if (lI.x.c((Object[])v15)) goto lbl103
            }
lbl_1000:
            // 1 sources

            {
                v16 = new Object[3];
                v16[2] = var4_3;
                v16[1] = new Object[0];
                v16[0] = "StickyTargets is disabled";
                this.e(v16);
            }
        }
        lI.x.b(new Object[]{var17_10});
        v17 = new Object[3];
        v17[2] = var10_6;
        v17[1] = new Object[0];
        v17[0] = "Set target to " + var17_10.getName().getString();
        this.d(v17);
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

