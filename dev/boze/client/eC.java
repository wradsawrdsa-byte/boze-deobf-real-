/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.ChatUtility;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.fK;
import dev.boze.client.lb_;
import dev.boze.client.tS;
import java.util.HashMap;
import java.util.Map;

public class eC
extends ek_ {
    private static final long f = 28898279291853L;
    private static final Map i = new HashMap(13);

    public eC() {
        super("deactivate", "Deactivate", "Deactivates macros", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = fK.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eC.c>";
        literalArgumentBuilder.then(eC.a(objectArray2).executes(commandContext -> {
            int n;
            long l = f ^ 0x73B81249B44EL;
            long l10 = l ^ 0x52512E13AB41L;
            Object[] objectArray = new Object[2];
            objectArray[1] = "macro";
            objectArray[0] = commandContext;
            tS tS2 = fK.a(objectArray);
            int n10 = eU.e();
            try {
                tS2.c = false;
                n = lb_.x.an.a().booleanValue();
                if (n10 != 0) return n;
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
                if (n == 0) return 1;
            }
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = new Object[0];
            objectArray2[2] = "Deactivated macro (highlight)" + tS2.a;
            objectArray2[1] = "Deactivate";
            objectArray2[0] = l10;
            ChatUtility.d(objectArray2);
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

