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
import dev.boze.client.uT;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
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
public class fI
implements ArgumentType {
    private static final Collection a;
    private static final DynamicCommandExceptionType b;
    private static final long c;

    public static fI a(Object[] objectArray) {
        return new fI();
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public uT b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringReader stringReader = (StringReader)objectArray[1];
        l = c ^ l;
        String string = stringReader.readString();
        uT uT2 = null;
        Iterator iterator = ((ArrayList)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)8167048970587037883L, (long)l))).iterator();
        CallSite callSite = StringDecryptor.a("r", (long)8306921657313546539L, (long)l);
        while (iterator.hasNext()) {
            uT uT3;
            uT uT4 = uT3 = (uT)iterator.next();
            if (callSite == false) {
                try {
                    if (!uT4.a().equalsIgnoreCase(string)) continue;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                uT4 = uT3;
            }
            uT2 = uT4;
            break;
        }
        uT uT5 = uT2;
        if (callSite != false) return uT5;
        try {
            if (uT5 == null) {
                throw b.create(string);
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        uT5 = uT2;
        return uT5;
    }

    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        long l = c ^ 0x13D9D95DF3BAL;
        return SharedSuggestionProvider.suggest(StringDecryptor.a("r", (Object)new Object[0], (long)-2176859567887290330L, (long)l).stream().map(uT::a).collect(Collectors.toList()), suggestionsBuilder);
    }

    public Collection getExamples() {
        return a;
    }

    public Object parse(StringReader stringReader) {
        long l = c ^ 0x2894599FCC60L;
        long l10 = l ^ 0x453EF266B93FL;
        Object[] objectArray = new Object[2];
        objectArray[1] = stringReader;
        objectArray[0] = l10;
        return this.b(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = 119255328691832L;
        long l = c ^ 0x6BD4F8D0D261L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -5729123898676715871L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                long l11 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = StringDecryptor.a("r", (Object)new Object[0], (long)-4606824199004630531L, (long)l).stream().limit(l11).map(uT::a).collect(Collectors.toList());
                b = new DynamicCommandExceptionType(object -> {
                    long l = c ^ 0x1E195BAEA762L;
                    return Component.literal("Friend with name " + String.valueOf(object) + " doesn't exist");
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

