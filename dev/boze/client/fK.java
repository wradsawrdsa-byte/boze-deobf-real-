/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.client.Boze;
import dev.boze.client.StringDecryptor;
import dev.boze.client.tS;
import dev.boze.client.tT;
import java.lang.invoke.CallSite;
import java.security.Key;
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
public class fK
implements ArgumentType {
    private static final Collection a;
    private static final DynamicCommandExceptionType b;
    private static final long c;

    public static fK a(Object[] objectArray) {
        return new fK();
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public tS b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringReader stringReader = (StringReader)objectArray[1];
        l = c ^ l;
        String string = stringReader.readString();
        tS tS2 = null;
        CallSite callSite = StringDecryptor.a("r", (long)2676672253797926726L, (long)l);
        Iterator iterator = ((tT)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)2767844292519155361L, (long)l))).a.iterator();
        while (iterator.hasNext()) {
            tS tS3;
            tS tS4 = tS3 = (tS)iterator.next();
            if (callSite == false) {
                try {
                    if (!tS4.a().equalsIgnoreCase(string)) continue;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                tS4 = tS3;
            }
            tS2 = tS4;
            break;
        }
        tS tS5 = tS2;
        if (callSite != false) return tS5;
        try {
            if (tS5 == null) {
                throw b.create(string);
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        tS5 = tS2;
        return tS5;
    }

    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        long l = c ^ 0x2E3B8DF346E3L;
        return SharedSuggestionProvider.suggest(Boze.a((Object[])new Object[0]).a.stream().map(tS::a).collect(Collectors.toList()), suggestionsBuilder);
    }

    public Collection getExamples() {
        return a;
    }

    public Object parse(StringReader stringReader) {
        long l = c ^ 0x3647E5707872L;
        long l10 = l ^ 0x35EABC605B40L;
        Object[] objectArray = new Object[2];
        objectArray[1] = stringReader;
        objectArray[0] = l10;
        return this.b(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = 131575926667300L;
        long l = c ^ 0x5F086FFB5EA5L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -8067548825981795734L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                long l11 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = Boze.a((Object[])new Object[0]).a.stream().limit(l11).map(tS::a).collect(Collectors.toList());
                b = new DynamicCommandExceptionType(object -> {
                    long l = c ^ 0x1E1EF5B37A34L;
                    return Component.literal("Macro with name " + String.valueOf(object) + " doesn't exist");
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

