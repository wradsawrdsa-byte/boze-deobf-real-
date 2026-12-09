/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import dev.boze.api.option.ModeOption;
import dev.boze.api.option.Option;
import dev.boze.api.option.SliderOption;
import dev.boze.api.option.ToggleOption;
import dev.boze.client.StringDecryptor;
import dev.boze.client.ek_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ej_ {
    private static final long a = 94721354756899L;
    private static final Map d = new HashMap(13);

    public static RequiredArgumentBuilder a(Object[] objectArray) {
        String string = (String)objectArray[0];
        ArgumentType argumentType = (ArgumentType)objectArray[1];
        return RequiredArgumentBuilder.argument(string, argumentType);
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private static boolean b(Object[] objectArray) {
        ToggleOption toggleOption = (ToggleOption)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        ((Long)objectArray[2]).longValue();
        String string = toggleOption.getFullName().toLowerCase(Locale.ROOT);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = BoolArgumentType.bool();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ej_.b>";
        ToggleOption toggleOption2 = toggleOption;
        literalArgumentBuilder.then(ej_.a(new Object[]{string}).then(ej_.a(objectArray2).executes(commandContext -> {
            Boolean bl = commandContext.getArgument("value", Boolean.class);
            toggleOption2.setValue(bl);
            return 1;
        })));
        ToggleOption toggleOption3 = toggleOption;
        literalArgumentBuilder.then(ej_.a(new Object[]{string}).then(ej_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ej_.b>"}).executes(commandContext -> {
            boolean bl;
            ToggleOption toggleOption2;
            block2: {
                block3: {
                    long l = a ^ 0x2DEEDB97A503L;
                    int n = ek_.c();
                    try {
                        toggleOption2 = toggleOption3;
                        bl = toggleOption3.getValue();
                        if (n != 0) break block2;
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
            toggleOption2.setValue(bl);
            return 1;
        })));
        ToggleOption toggleOption4 = toggleOption;
        literalArgumentBuilder.then(ej_.a(new Object[]{string}).then(ej_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ej_.b>"}).executes(commandContext -> {
            toggleOption4.setValue(true);
            return 1;
        })));
        ToggleOption toggleOption5 = toggleOption;
        literalArgumentBuilder.then(ej_.a(new Object[]{string}).then(ej_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ej_.b>"}).executes(commandContext -> {
            toggleOption5.setValue(false);
            return 1;
        })));
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean c(Object[] objectArray) {
        Double d;
        String string;
        LiteralArgumentBuilder literalArgumentBuilder;
        SliderOption sliderOption;
        block8: {
            sliderOption = (SliderOption)objectArray[0];
            long l = (Long)objectArray[1];
            literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[2];
            l = a ^ l;
            string = sliderOption.getFullName().toLowerCase(Locale.ROOT);
            CallSite callSite = StringDecryptor.a("r", (long)-4614801052578695242L, (long)l);
            d = sliderOption.getValue();
            try {
                if (!(d instanceof Double)) break block8;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = DoubleArgumentType.doubleArg();
            objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ej_.c>";
            SliderOption sliderOption2 = sliderOption;
            literalArgumentBuilder.then(ej_.a(new Object[]{string}).then(ej_.a(objectArray2).executes(commandContext -> {
                Double d = commandContext.getArgument("value", Double.class);
                sliderOption2.setValue(d);
                return 1;
            })));
            return true;
        }
        if (!(d instanceof Float)) return true;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = FloatArgumentType.floatArg();
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ej_.c>";
        SliderOption sliderOption3 = sliderOption;
        literalArgumentBuilder.then(ej_.a(new Object[]{string}).then(ej_.a(objectArray3).executes(commandContext -> {
            Float f = commandContext.getArgument("value", Float.class);
            sliderOption3.setValue(f.doubleValue());
            return 1;
        })));
        return true;
    }

    private static boolean d(Object[] objectArray) {
        ModeOption modeOption = (ModeOption)objectArray[0];
        long l = (Long)objectArray[1];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[2];
        l = a ^ l;
        String string = modeOption.getFullName().toLowerCase(Locale.ROOT);
        Enum[] enumArray = (Enum[])modeOption.getEnumClass().getEnumConstants();
        CallSite callSite = StringDecryptor.a("r", (long)8014030845079086965L, (long)l);
        for (Enum enum_ : enumArray) {
            Enum enum_2 = enum_;
            ModeOption modeOption2 = modeOption;
            literalArgumentBuilder.then(ej_.a(new Object[]{string}).then(ej_.a(new Object[]{enum_.name().toLowerCase(Locale.ROOT)}).executes(commandContext -> {
                modeOption2.setValue(enum_2);
                return 1;
            })));
            if (callSite != false) continue;
        }
        return true;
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

