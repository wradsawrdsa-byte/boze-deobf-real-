/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.client.StringDecryptor;
import dev.boze.client.sY;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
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
public class fJ
implements ArgumentType {
    private static final DynamicCommandExceptionType a;
    private static final long b;
    private static final Map e;
    private static final long f;

    public static fJ a(Object[] objectArray) {
        return new fJ();
    }

    private fJ() {
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String b(Object[] objectArray) {
        StringReader stringReader = (StringReader)objectArray[0];
        long l = (Long)objectArray[1];
        l = b ^ l;
        String string = stringReader.readString();
        CallSite callSite = StringDecryptor.a("r", (long)-6688583070627298994L, (long)l);
        String string2 = null;
        Iterator iterator = sY.a.iterator();
        while (iterator.hasNext()) {
            String string3;
            String string4 = string3 = (String)iterator.next();
            if (callSite == false) {
                try {
                    if (!string4.equalsIgnoreCase(string)) continue;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                string4 = string3;
            }
            string2 = string4;
            break;
        }
        String string5 = string2;
        if (callSite != false) return string5;
        try {
            if (string5 == null) {
                throw a.create(string);
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        string5 = string2;
        return string5;
    }

    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        return SharedSuggestionProvider.suggest(sY.a, suggestionsBuilder);
    }

    public Collection getExamples() {
        return sY.a.stream().limit(f).collect(Collectors.toList());
    }

    public Object parse(StringReader stringReader) {
        long l = b ^ 0x16B4AF4097F6L;
        long l10 = l ^ 0x700CD0432CCL;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = stringReader;
        return this.b(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        b = 112702165031728L;
        e = new HashMap(13);
        long l = b ^ 0x3685815D0A07L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -2333995486688816145L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                f = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = new DynamicCommandExceptionType(object -> {
                    long l = b ^ 0x62C41C6CEEC0L;
                    return Component.literal("Config with name " + String.valueOf(object) + " doesn't exist");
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

