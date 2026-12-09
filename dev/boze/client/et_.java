/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import dev.boze.client.Module;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.fL;
import java.util.HashMap;
import java.util.Map;

public class et_
extends ek_ {
    private static final long f = 41711552480389L;
    private static final Map i = new HashMap(13);

    public et_() {
        super("binds", "Binds", "Hide or show modules in the Binds HUD list", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = fL.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/et_.c>";
        literalArgumentBuilder.then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)et_.a(objectArray2).executes(commandContext -> {
            String string;
            Object[] objectArray;
            String string2;
            et_ et_2;
            long l;
            block9: {
                int n;
                Object[] objectArray2;
                boolean bl;
                Module module;
                int n10;
                Module module2;
                block7: {
                    block8: {
                        long l10 = f ^ 0x446CE2C0857EL;
                        l = l10 ^ 0x5CD9FF582DFL;
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = "module";
                        objectArray3[0] = commandContext;
                        module2 = fL.a(objectArray3);
                        n10 = eU.a();
                        try {
                            module = module2;
                            bl = module2.s(new Object[0]);
                            if (n10 == 0) break block7;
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
                    module.q(new Object[]{bl});
                    et_2 = this;
                    string2 = "%s is now %s in the bind list";
                    Object[] objectArray4 = new Object[2];
                    objectArray2 = objectArray4;
                    objectArray = objectArray4;
                    n = 0;
                    string = module2.a();
                    if (n10 == 0) break block9;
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
                    objectArray2[n] = string;
                    objectArray2 = objectArray;
                    objectArray = objectArray;
                    n = 1;
                    string = module2.s(new Object[0]) ? "hidden" : "shown";
                }
            }
            objectArray2[n] = string;
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = l;
            objectArray5[1] = objectArray;
            objectArray5[0] = string2;
            et_2.d(objectArray5);
            return 1;
        })).then(et_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/et_.c>"}).executes(commandContext -> {
            long l = f ^ 0x498A98CB35EEL;
            long l10 = l ^ 0x82BE5FE324FL;
            Object[] objectArray = new Object[2];
            objectArray[1] = "module";
            objectArray[0] = commandContext;
            Module module = fL.a(objectArray);
            module.q(new Object[]{true});
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = module.a();
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = l10;
            objectArray3[1] = objectArray2;
            objectArray3[0] = "%s is now hidden in the bind list";
            this.d(objectArray3);
            return 1;
        }))).then(et_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/et_.c>"}).executes(commandContext -> {
            long l = f ^ 0x5DE5A36A3EF5L;
            long l10 = l ^ 0x1C44DE5F3954L;
            Object[] objectArray = new Object[2];
            objectArray[1] = "module";
            objectArray[0] = commandContext;
            Module module = fL.a(objectArray);
            module.q(new Object[]{false});
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = module.a();
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = l10;
            objectArray3[1] = objectArray2;
            objectArray3[0] = "%s is now shown in the bind list";
            this.d(objectArray3);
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

