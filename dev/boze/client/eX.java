/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.Boze;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.r5;
import dev.boze.client.r_;
import dev.boze.client.sQ;
import dev.boze.client.ub_;
import java.util.HashMap;
import java.util.Map;
import org.lwjgl.glfw.GLFW;

public class eX
extends ek_ {
    private static final long f = 29882304823629L;
    private static final Map i = new HashMap(13);

    public eX() {
        super("mslogin", "MsLogin", "Copy a Microsoft login URL to clipboard (for when Java can't open a browser) and add the account on completion", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.executes(commandContext -> {
            block5: {
                String string2;
                long l;
                block6: {
                    long l10;
                    long l11 = l10 = f ^ 0x2B7F38496E75L;
                    long l12 = l11 ^ 0x4FB5BC376F3EL;
                    int n = (int)(l12 >>> 48);
                    int n10 = (int)(l12 << 16 >>> 48);
                    int n11 = (int)(l12 << 32 >>> 32);
                    long l13 = l11 ^ 0x571F98FD7BC6L;
                    l = l11 ^ 0x541C7B12AC1CL;
                    Object[] objectArray = new Object[4];
                    objectArray[3] = string -> {
                        r5 r52;
                        block5: {
                            long l = f ^ 0x683102A5CDE9L;
                            long l10 = l ^ 0x1451A211D85AL;
                            int n = eU.e();
                            try {
                                if (n != 0) return;
                            }
                            catch (MatchException matchException) {
                                try {
                                    throw new RuntimeException(matchException);
                                }
                                catch (MatchException matchException2) {
                                    throw new RuntimeException(matchException2);
                                }
                            }
                            {
                                if (string != null) break block5;
                            }
                            Object[] objectArray = new Object[3];
                            objectArray[2] = l10;
                            objectArray[1] = new Object[0];
                            objectArray[0] = "Microsoft login failed.";
                            this.f(objectArray);
                            return;
                        }
                        r5 r53 = r52 = new r5((String)string);
                        eX eX2 = this;
                        ub_.b(new Object[]{() -> eX2.lambda$build$2(r53)});
                    };
                    objectArray[2] = n11;
                    objectArray[1] = (int)((char)n10);
                    objectArray[0] = (int)((char)n);
                    string2 = r_.b(objectArray);
                    int n12 = eU.a();
                    try {
                        if (n12 == 0) break block5;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException2) {
                            throw new RuntimeException(matchException2);
                        }
                    }
                    {
                        if (string2 != null) break block6;
                    }
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l13;
                    objectArray2[1] = new Object[0];
                    objectArray2[0] = "Unable to start Microsoft login. Another login may already be active; check the log.";
                    this.f(objectArray2);
                    return 1;
                }
                GLFW.glfwSetClipboardString((long)l.getWindow().handle(), (CharSequence)string2);
                Object[] objectArray = new Object[3];
                objectArray[2] = l;
                objectArray[1] = new Object[0];
                objectArray[0] = "Microsoft login URL copied to clipboard. Open it in your browser to continue.";
                this.d(objectArray);
            }
            return 1;
        });
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$build$2(r5 var1_1) {
        block7: {
            v0 = var2_2 = eX.f ^ 134285459877655L;
            var4_3 = v0 ^ 102451901679807L;
            var6_4 = v0 ^ 45808568323584L;
            var8_5 = v0 ^ 5783282101630L;
            var10_6 = v0 ^ 6877947001508L;
            var12_7 = v0 ^ 92158593999830L;
            var14_8 = eU.e();
            try {
                if (var14_8 != 0) break block7;
            }
            catch (MatchException v1) {
                try {
                    throw new RuntimeException(v1);
                }
                catch (MatchException v2) {
                    throw new RuntimeException(v2);
                }
            }
            {
                v3 = new Object[1];
                v3[0] = var6_4;
                if (!var1_1.b(v3)) { /* pseudo: GOTO lbl51 */ }
            }
            Boze.a(new Object[0]).b(new Object[]{var1_1});
            v4 = new Object[1];
            v4[0] = var12_7;
            v5 = new Object[4];
            v5[3] = Boze.a(new Object[0]).a(v4);
            v5[2] = "accounts";
            v5[1] = Boze.c;
            v5[0] = var4_3;
            sQ.e(v5);
            v6 = new Object[3];
            v6[2] = var8_5;
            v6[1] = new Object[]{var1_1.a()};
            v6[0] = "Account (highlight)%s(default) added.";
            this.d(v6);
        }
        try {
            if (var14_8 == 0) return;
lbl51:
            // 2 sources

            v7 = new Object[3];
            v7[2] = var10_6;
            v7[1] = new Object[0];
            v7[0] = "Failed to fetch account info.";
            this.f(v7);
            return;
        }
        catch (MatchException v8) {
            throw new RuntimeException(v8);
        }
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

