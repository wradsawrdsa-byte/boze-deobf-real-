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
import dev.boze.client.r3;
import dev.boze.client.r5;
import dev.boze.client.r8;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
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
public class fE
implements ArgumentType {
    private static final DynamicCommandExceptionType a;
    private static final long b;
    private static final long d;

    public static fE a(Object[] objectArray) {
        return new fE();
    }

    // removed duplicate method

    // removed duplicate method

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public r5 b(Object[] objectArray) {
        StringReader stringReader = (StringReader)objectArray[0];
        long l = (Long)objectArray[1];
        l = b ^ l;
        String string = stringReader.readString();
        CallSite callSite = StringDecryptor.a("r", (long)-225349312451715396L, (long)l);
        Iterator iterator = ((r8)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)-68476979931045365L, (long)l))).a(new Object[0]).iterator();
        while (iterator.hasNext()) {
            r3 r32 = (r3)iterator.next();
            try {
                if (!(r32 instanceof r5)) continue;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            r5 r52 = (r5)r32;
            if (r52.a().equalsIgnoreCase(string)) return r52;
        }
        throw a.create(string);
        if (true) { // pseudo catch (MatchException matchException)
            throw matchException;
        }
        if (true) { // pseudo catch (MatchException matchException)
            throw matchException;
        }
    }

    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        long l = b ^ 0x76173D601DBL;
        long l10 = l ^ 0x3314DECCB8DCL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        return SharedSuggestionProvider.suggest(this.a(objectArray), suggestionsBuilder);
    }

    public Collection getExamples() {
        long l = b ^ 0x5C7A9DBDD89BL;
        long l10 = l ^ 0x680F30A7619CL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        return this.a(objectArray).stream().limit(d).collect(Collectors.toList());
    }

    public Object parse(StringReader stringReader) {
        long l = b ^ 0x45A8F1C11D33L;
        long l10 = l ^ 0x50C093FBE7FBL;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = stringReader;
        return this.b(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        b = 98278631269368L;
        long l = b ^ 0x5DD811D3780DL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -2597554249215358437L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                d = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = new DynamicCommandExceptionType(object -> {
                    long l = b ^ 0x498728F151D7L;
                    return Component.literal("No Microsoft account named " + String.valueOf(object));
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

