/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.bW;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.mw_;
import java.util.HashMap;
import java.util.Map;

public class eM
extends ek_ {
    private static final long f = 59861162422014L;
    private static final Map i = new HashMap(13);

    public eM() {
        super("fakeplayer", "FakePlayer", "Spawns a fake player", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.executes(eM::lambda$build$0);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ int lambda$build$0(CommandContext var0) {
        block15: {
            var1_1 = eM.f ^ 61737414153612L;
            var3_2 = var1_1 ^ 2502975797592L;
            var5_3 = eU.a();
            try {
                v0 = mw_.x;
            }
            catch (MatchException v1) {
                try {
                    throw new RuntimeException(v1);
                }
                catch (MatchException v2) {
                    try {
                        throw new RuntimeException(v2);
                    }
                    catch (MatchException v3) {
                        throw new RuntimeException(v3);
                    }
                }
            }
            {
                if (v0.y.a() != bW.Toggle) { /* pseudo: GOTO lbl39 */ }
                v4 = mw_.x;
                v5 = mw_.x.m(new Object[0]) == false;
            }
            try {
                v6 = new Object[2];
                v6[1] = var3_2;
                v6[0] = v5;
                v4.n(v6);
                return 1;
lbl39:
                // 1 sources

                v7 = mw_.x;
            }
            catch (MatchException v8) {
                throw new RuntimeException(v8);
            }
            try {
                v9 = v7.m(new Object[0]);
            }
            catch (MatchException v10) {
                try {
                    throw new RuntimeException(v10);
                }
                catch (MatchException v11) {
                    throw new RuntimeException(v11);
                }
            }
            {
                if (!v9) break block15;
            }
            v12 = new Object[2];
            v12[1] = var3_2;
            v12[0] = false;
            mw_.x.n(v12);
        }
        v13 = new Object[2];
        v13[1] = var3_2;
        v13[0] = true;
        mw_.x.n(v13);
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

