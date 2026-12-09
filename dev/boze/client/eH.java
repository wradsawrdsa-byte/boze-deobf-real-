/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.api.client.module.BaseModule;
import dev.boze.api.client.module.BaseModule$BaseModuleArgument;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.uq_;
import java.util.HashMap;
import java.util.Map;

public class eH
extends ek_ {
    private static final long f = 126632489359552L;
    private static final Map i = new HashMap(13);

    public eH() {
        super("disable", "Disable", "Disables modules", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = BaseModule$BaseModuleArgument.module();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eH.c>";
        literalArgumentBuilder.then(eH.a(objectArray2).executes(commandContext -> {
            int n;
            long l = f ^ 0x41876CF87149L;
            long l10 = l ^ 0x70E38E9BF8D5L;
            BaseModule baseModule = BaseModule$BaseModuleArgument.getModule(commandContext, "module");
            int n10 = eU.e();
            try {
                n = baseModule.setState(false);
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
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = baseModule;
            uq_.b(objectArray);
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

