/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class fF
implements ArgumentType {
    private static final Collection a;
    private static final DynamicCommandExceptionType b;
    private static final long c;

    public static fF a(Object[] objectArray) {
        return new fF();
    }

    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public ModuleCategory b(Object[] objectArray) {
        CallSite callSite;
        CallSite callSite2;
        block9: {
            StringReader stringReader = (StringReader)objectArray[0];
            long l = (Long)objectArray[1];
            l = c ^ l;
            String string = stringReader.readString();
            callSite2 = null;
            CallSite callSite3 = StringDecryptor.a("r", (long)3550019448433930552L, (long)l);
            CallSite callSite4 = StringDecryptor.a("r", (long)3501358583113435540L, (long)l);
            int n = ((CallSite)callSite4).length;
            int n10 = 0;
            while (n10 < n) {
                block8: {
                    CallSite callSite5 = callSite4[n10];
                    if (callSite3 == false) continue;
                    if (!((Enum)((Object)callSite5)).name().equalsIgnoreCase(string)) break block8;
                    callSite2 = callSite5;
                    break;
                }
                ++n10;
            }
            callSite = callSite2;
            if (callSite3 == false) return callSite;
            if (callSite != null) break block9;
            throw b.create(string);
        }
        callSite = callSite2;
        return callSite;
    }

    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        long l = c ^ 0x77FFDC95D7CFL;
        return SharedSuggestionProvider.suggest(Stream.of(ModuleCategory.values()).map(Enum::name), suggestionsBuilder);
    }

    public Collection getExamples() {
        return a;
    }

    public Object parse(StringReader stringReader) {
        long l = c ^ 0x47F352D6EFDEL;
        long l10 = l ^ 0xAC1EEC1DBAFL;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = stringReader;
        return this.b(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = 99869344532332L;
        long l = c ^ 0x79AAEB8B9643L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -2123908940233406128L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                long l11 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = Stream.of(ModuleCategory.values()).limit(l11).map(Enum::name).collect(Collectors.toList());
                b = new DynamicCommandExceptionType(object -> {
                    long l = c ^ 0xE425CC58A9CL;
                    return Component.literal("Category with name " + String.valueOf(object) + " doesn't exist.");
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

