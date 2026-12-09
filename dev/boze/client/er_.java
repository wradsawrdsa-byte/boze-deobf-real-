/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.sH;
import java.util.HashMap;
import java.util.Map;

public class er_
extends ek_ {
    private static final long f = 77266079705095L;
    private static final Map i = new HashMap(13);

    public er_() {
        super("baritone", "Baritone", "Run Baritone commands", new String[]{"b"});
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = StringArgumentType.greedyString();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/er_.c>";
        literalArgumentBuilder.then(er_.a(objectArray2).executes(commandContext -> {
            String string;
            long l;
            block5: {
                int n;
                long l10;
                long l11 = l10 = f ^ 0xD2561CACAA8L;
                long l12 = l11 ^ 0x2EBAC7EA6159L;
                l = l11 ^ 0x453FC9FD2229L;
                string = commandContext.getArgument("command", String.class);
                int n10 = eU.a();
                try {
                    n = sH.a();
                    if (n10 == 0) return n;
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
                    if (n != 0) break block5;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l12;
                objectArray[1] = new Object[0];
                objectArray[0] = "Baritone is not loaded.";
                this.e(objectArray);
                return 1;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = string;
            sH.a(objectArray);
            return 1;
        }));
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

