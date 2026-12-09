/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import dev.boze.api.client.ModuleManager;
import dev.boze.api.client.module.BaseModule;
import dev.boze.api.client.module.BaseModule$BaseModuleArgument;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.uq_;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class fu_
extends ek_ {
    private static final long f = 86613843057828L;
    private static final Map i = new HashMap(13);

    public fu_() {
        super("toggle", "Toggle", "Toggles modules", new String[]{"t"});
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = BaseModule$BaseModuleArgument.module();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fu_.c>";
        literalArgumentBuilder.then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)fu_.a(objectArray2).executes(commandContext -> {
            int n;
            boolean bl;
            BaseModule baseModule;
            int n10;
            BaseModule baseModule2;
            long l;
            block7: {
                block8: {
                    long l10 = f ^ 0x87090EB44CL;
                    l = l10 ^ 0xC0E5CBFB9B4L;
                    baseModule2 = BaseModule$BaseModuleArgument.getModule(commandContext, "module");
                    n10 = eU.e();
                    try {
                        baseModule = baseModule2;
                        bl = baseModule2.getState();
                        if (n10 != 0) break block7;
                        if (bl) break block8;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block7;
                }
                bl = false;
            }
            try {
                n = baseModule.setState(bl);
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
            objectArray[1] = l;
            objectArray[0] = baseModule2;
            uq_.b(objectArray);
            return 1;
        })).then(fu_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fu_.c>"}).executes(commandContext -> {
            int n;
            long l = f ^ 0x3D298274135DL;
            long l10 = l ^ 0x31A0D7C51EA5L;
            BaseModule baseModule = BaseModule$BaseModuleArgument.getModule(commandContext, "module");
            int n10 = eU.a();
            try {
                n = baseModule.setState(true);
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
                if (n == 0) return 1;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = baseModule;
            uq_.b(objectArray);
            return 1;
        }))).then(fu_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fu_.c>"}).executes(commandContext -> {
            int n;
            long l = f ^ 0x5B422F3D7FE6L;
            long l10 = l ^ 0x57CB7A8C721EL;
            BaseModule baseModule = BaseModule$BaseModuleArgument.getModule(commandContext, "module");
            int n10 = eU.a();
            try {
                n = baseModule.setState(false);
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
                if (n == 0) return 1;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = baseModule;
            uq_.b(objectArray);
            return 1;
        })));
        literalArgumentBuilder.then(((LiteralArgumentBuilder)fu_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fu_.c>"}).then(fu_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fu_.c>"}).executes(commandContext -> {
            long l = f ^ 0x3B84F7DA2819L;
            Iterator iterator = ModuleManager.getModules().iterator();
            int n = eU.a();
            while (iterator.hasNext()) {
                BaseModule baseModule = (BaseModule)iterator.next();
                baseModule.setNotify(true);
                if (n != 0) continue;
            }
            return 1;
        }))).then(fu_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fu_.c>"}).executes(commandContext -> {
            long l = f ^ 0x4BFB43DC7AFFL;
            Iterator iterator = ModuleManager.getModules().iterator();
            int n = eU.a();
            while (iterator.hasNext()) {
                BaseModule baseModule = (BaseModule)iterator.next();
                baseModule.setNotify(false);
                if (n != 0) continue;
            }
            return 1;
        })));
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

