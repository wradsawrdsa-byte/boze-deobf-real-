/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.k9;
import java.util.HashMap;
import java.util.Map;

public class ev_
extends ek_ {
    private static final long f = 73827752559297L;
    private static final Map i = new HashMap(13);

    public ev_() {
        super("chatprefix", "ChatPrefix", "Sets your Boze Chat prefix", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = StringArgumentType.greedyString();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ev_.c>";
        literalArgumentBuilder.then(ev_.a(objectArray2).executes(commandContext -> {
            String string;
            long l;
            block5: {
                int n;
                long l10;
                long l11 = l10 = f ^ 0x36B3D44097EEL;
                long l12 = l11 ^ 0x104CC7AC96D9L;
                l = l11 ^ 0x11D84FC6160BL;
                string = commandContext.getArgument("prefix", String.class);
                int n10 = eU.a();
                try {
                    n = string.contains(" ");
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
                    if (n == 0) break block5;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l12;
                objectArray[1] = new Object[0];
                objectArray[0] = "Prefix not changed, prefix cannot contain spaces";
                this.e(objectArray);
                return 1;
            }
            k9.x.y.d(new Object[]{string});
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = "Chat prefix set to: " + string;
            this.d(objectArray);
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

