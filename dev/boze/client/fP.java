/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.fN;
import dev.boze.client.n7;
import dev.boze.client.vb_;
import java.lang.invoke.CallSite;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class fP
implements ArgumentType,
MinecraftAccess {
    private static final DynamicCommandExceptionType a;
    private static final long b;
    private static final Map e;

    public static fP a(Object[] objectArray) {
        return new fP();
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String b(Object[] objectArray) {
        String string;
        block28: {
            block27: {
                long l = (Long)objectArray[0];
                StringReader stringReader = (StringReader)objectArray[1];
                l = b ^ l;
                string = stringReader.readString();
                CallSite callSite = StringDecryptor.a("r", (long)7155164382305166128L, (long)l);
                try {
                    if (fP.l.getCurrentServer() == null) break block27;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                try {
                    if (fP.l.getCurrentServer().ip == null) break block27;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (!fP.l.getCurrentServer().ip.isEmpty()) break block28;
            }
            throw a.create(string);
        }
        String string2 = fP.l.getCurrentServer().ip;
        boolean bl = false;
        for (vb_ vb_2 : n7.x.y.a(new Object[0])) {
            try {
                if (!vb_2.a.equalsIgnoreCase(string)) continue;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (!vb_2.f.equalsIgnoreCase(string2)) continue;
            bl = true;
            break;
        }
        if (!bl) {
            throw a.create(string);
        }
        return string;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        String string;
        String string2;
        block17: {
            block18: {
                int n;
                block16: {
                    ServerData serverData;
                    block15: {
                        long l = b ^ 0x7673DD5C9E81L;
                        n = fN.b();
                        try {
                            serverData = fP.l.getCurrentServer();
                            if (n == 0) break block15;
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
                            if (serverData == null) return Suggestions.empty();
                        }
                        serverData = fP.l.getCurrentServer();
                    }
                    try {
                        string2 = serverData.ip;
                        if (n == 0) break block16;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException3) {
                            throw new RuntimeException(matchException3);
                        }
                    }
                    {
                        if (string2 == null) return Suggestions.empty();
                    }
                    string2 = fP.l.getCurrentServer().ip;
                }
                try {
                    if (n == 0) break block17;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException4) {
                        throw new RuntimeException(matchException4);
                    }
                }
                {
                    if (!string2.isEmpty()) break block18;
                    return Suggestions.empty();
                }
            }
            string2 = fP.l.getCurrentServer().ip;
        }
        String string3 = string = string2;
        return SharedSuggestionProvider.suggest(n7.x.y.a(new Object[0]).stream().filter(vb_2 -> vb_2.f.equalsIgnoreCase(string3)).map(vb_2 -> vb_2.a).collect(Collectors.toList()), suggestionsBuilder);
    }

    public Collection getExamples() {
        return Collections.emptyList();
    }

    public Object parse(StringReader stringReader) {
        long l = b ^ 0x6A47B6840351L;
        long l10 = l ^ 0x548CB7E16528L;
        Object[] objectArray = new Object[2];
        objectArray[1] = stringReader;
        objectArray[0] = l10;
        return this.b(objectArray);
    }

    static {
        b = 58983619391024L;
        e = new HashMap(13);
        a = new DynamicCommandExceptionType(object -> {
            long l = b ^ 0xD3052677A1L;
            return Component.literal("Waypoint with name " + String.valueOf(object) + " doesn't exist");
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

