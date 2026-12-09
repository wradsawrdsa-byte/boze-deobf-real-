/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import dev.boze.api.client.module.BaseModule;
import dev.boze.api.client.module.BaseModule$BaseModuleArgument;
import dev.boze.client.Boze;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.fF;
import java.util.HashMap;
import java.util.Map;

public class eJ
extends ek_ {
    private static final long f = 110426404248782L;
    private static final Map i = new HashMap(13);

    public eJ() {
        super("drawn", "Drawn", "Draw and undraw modules from the arraylist", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = BaseModule$BaseModuleArgument.module();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eJ.c>";
        literalArgumentBuilder.then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)eJ.a(objectArray2).executes(commandContext -> {
            boolean bl;
            BaseModule baseModule;
            block2: {
                block3: {
                    long l = f ^ 0x623BEC8BBC20L;
                    BaseModule baseModule2 = BaseModule$BaseModuleArgument.getModule(commandContext, "module");
                    int n = eU.a();
                    try {
                        baseModule = baseModule2;
                        bl = baseModule2.isVisible();
                        if (n == 0) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            baseModule.setVisible(bl);
            return 1;
        })).then(eJ.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eJ.c>"}).executes(commandContext -> {
            BaseModule baseModule = BaseModule$BaseModuleArgument.getModule(commandContext, "module");
            baseModule.setVisible(true);
            return 1;
        }))).then(eJ.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eJ.c>"}).executes(commandContext -> {
            BaseModule baseModule = BaseModule$BaseModuleArgument.getModule(commandContext, "module");
            baseModule.setVisible(false);
            return 1;
        })));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = fF.a(new Object[0]);
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eJ.c>";
        literalArgumentBuilder.then(((RequiredArgumentBuilder)eJ.a(objectArray3).then(eJ.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eJ.c>"}).executes(commandContext -> {
            long l = f ^ 0x3C4E479ABE75L;
            Object[] objectArray = new Object[2];
            objectArray[1] = "category";
            objectArray[0] = commandContext;
            ModuleCategory moduleCategory = fF.a(objectArray);
            int n = eU.a();
            for (Module module : Boze.a((Object[])new Object[0]).a) {
                block7: {
                    Module module2;
                    block6: {
                        try {
                            module2 = module;
                            if (n == 0) break block6;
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
                            if (module2.g != moduleCategory) break block7;
                        }
                        module2 = module;
                    }
                    module2.o(new Object[]{true});
                }
                if (n != 0) continue;
            }
            return 1;
        }))).then(eJ.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eJ.c>"}).executes(commandContext -> {
            long l = f ^ 0x45FB7460BCDDL;
            Object[] objectArray = new Object[2];
            objectArray[1] = "category";
            objectArray[0] = commandContext;
            ModuleCategory moduleCategory = fF.a(objectArray);
            int n = eU.e();
            for (Module module : Boze.a((Object[])new Object[0]).a) {
                block7: {
                    Module module2;
                    block6: {
                        try {
                            module2 = module;
                            if (n != 0) break block6;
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
                            if (module2.g != moduleCategory) break block7;
                        }
                        module2 = module;
                    }
                    module2.o(new Object[]{false});
                }
                if (n == 0) continue;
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

