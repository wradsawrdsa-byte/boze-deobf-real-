/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.client.module;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.api.client.ModuleManager;
import dev.boze.api.client.module.BaseModule;
import dev.boze.api.client.module.ClientModule;
import dev.boze.client.Module;
import java.security.Key;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class BaseModule$BaseModuleArgument
implements ArgumentType {
    private static final Collection EXAMPLES;
    private static final DynamicCommandExceptionType NO_SUCH_MODULE;
    private static final long a;

    public static BaseModule$BaseModuleArgument module() {
        return new BaseModule$BaseModuleArgument();
    }

    public static BaseModule getModule(CommandContext commandContext, String string) {
        return commandContext.getArgument(string, BaseModule.class);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public BaseModule parse(StringReader stringReader) {
        long l = a ^ 0x768B46B37E22L;
        String string = stringReader.readString();
        String string2 = ClientModule.b();
        BaseModule baseModule = null;
        for (BaseModule baseModule2 : ModuleManager.getModules()) {
            block19: {
                try {
                    if (baseModule2.getTitle().equalsIgnoreCase(string)) break block19;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                BaseModule baseModule3 = baseModule2;
                if (!baseModule3.getName().equalsIgnoreCase(string)) continue;
            }
            baseModule = baseModule2;
            break;
        }
        try {
            if (baseModule == null) {
                throw NO_SUCH_MODULE.create(string);
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (Module.u()) return baseModule;
        ClientModule.b("X22EIc");
        return baseModule;
    }

    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        return SharedSuggestionProvider.suggest(ModuleManager.getModules().stream().map(BaseModule::getTitle).collect(Collectors.toList()), suggestionsBuilder);
    }

    public Collection getExamples() {
        return EXAMPLES;
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = 59049625888590L;
        long l = a ^ 0x632A9EAA6C43L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -3036994491437368924L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                long l11 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                EXAMPLES = ModuleManager.getModules().stream().limit(l11).map(BaseModule::getTitle).collect(Collectors.toList());
                NO_SUCH_MODULE = new DynamicCommandExceptionType(object -> {
                    long l = a ^ 0x62656FB22D69L;
                    return Component.literal("Module with name " + String.valueOf(object) + " doesn't exist.");
                });
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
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

