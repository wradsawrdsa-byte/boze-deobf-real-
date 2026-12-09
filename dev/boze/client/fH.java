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
import dev.boze.client.dF;
import dev.boze.client.sQ;
import java.lang.invoke.CallSite;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class fH
implements ArgumentType {
    private static CopyOnWriteArrayList a;
    private static Collection b;
    private static final DynamicCommandExceptionType c;
    private static final long d;
    private static final Map g;

    public static fH a(Object[] objectArray) {
        return new fH();
    }

    private fH() {
        long l = d ^ 0x578FDD9D300CL;
        long l10 = l ^ 0x3BF695D198F2L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = dF.CONFIG;
        a = new CopyOnWriteArrayList<String>(Arrays.asList(sQ.a(objectArray)));
        b = a.stream().limit(3L).collect(Collectors.toList());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static void b(Object[] var0) {
        Object v0 = null;
        String var1_2 = null;
        long var2_1 = 0L;
        Object var4_3 = null;
        Object var5_4 = null;
        block5: {
            var2_1 = (Long)var0[0];
            var1_2 = (String)var0[1];
            var2_1 = fH.d ^ var2_1;
            var4_3 = StringDecryptor.a("r", (long)-2220750657611840691L, (long)var2_1);
            v0 /* !! */  = fH.a;
            if (var4_3 == false) {
                if (!v0 /* !! */ .remove(var1_2)) break block5;
            }
            // pseudo: GOTO lbl16
            try {
                v0 /* !! */  = fH.a.stream().limit(3L).collect(Collectors.toList());
lbl16:
                // 2 sources

                fH.b = v0 /* !! */ ;
            }
            catch (Exception var5_4) {
                // empty catch block
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        return SharedSuggestionProvider.suggest(a, suggestionsBuilder);
    }

    public Collection getExamples() {
        return b;
    }

    public Object parse(StringReader stringReader) {
        long l = d ^ 0x4E5BE5745B56L;
        long l10 = l ^ 0x2CBC9A53BF4BL;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = stringReader;
        return this.a(objectArray);
    }

    static {
        d = 7976456097838L;
        g = new HashMap(13);
        c = new DynamicCommandExceptionType(object -> {
            long l = d ^ 0xD7365D165D1L;
            return Component.literal("Preset with name " + String.valueOf(object) + " doesn't exist");
        });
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

