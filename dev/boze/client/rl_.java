/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.client.Option;
import dev.boze.client.dB;
import dev.boze.client.ue_;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import net.minecraft.commands.SharedSuggestionProvider;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class rl_
implements ArgumentType {
    private final dB a;
    private static final long b = 49370322165389L;
    private static final Map e = new HashMap(13);

    public rl_(dB dB2) {
        this.a = dB2;
    }

    public static rl_ a(Object[] objectArray) {
        dB dB2 = (dB)((Object)objectArray[0]);
        return new rl_(dB2);
    }

    // removed duplicate method

    public static String b(Object[] objectArray) {
        CommandContext commandContext = (CommandContext)objectArray[0];
        String string = (String)objectArray[1];
        return commandContext.getArgument(string, String.class);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        Set set;
        block7: {
            Object object;
            block5: {
                block6: {
                    long l = b ^ 0x5FF0F5574175L;
                    boolean bl = Option.g();
                    try {
                        object = this.a;
                        if (bl) break block5;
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
                        if (object != dB.INCOMING) break block6;
                    }
                    set = ue_.a(new Object[0]).stream().map(ue_::a).collect(Collectors.toSet());
                    break block7;
                }
                object = ue_.b(new Object[0]).stream().map(ue_::a).collect(Collectors.toSet());
            }
            set = (Set)object;
        }
        Set set2 = set;
        return SharedSuggestionProvider.suggest(set2, suggestionsBuilder);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Collection getExamples() {
        Set set;
        Object object;
        block5: {
            block6: {
                long l = b ^ 0x34FA73023CDFL;
                boolean bl = Option.h();
                try {
                    object = this.a;
                    if (!bl) break block5;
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
                    if (object != dB.INCOMING) break block6;
                }
                set = ue_.a(new Object[0]).stream().map(ue_::a).limit(3L).collect(Collectors.toSet());
                return set;
            }
            object = ue_.b(new Object[0]).stream().map(ue_::a).limit(3L).collect(Collectors.toSet());
        }
        set = (Set)object;
        return set;
    }

    public Object parse(StringReader stringReader) {
        return this.a(new Object[]{stringReader});
    }
}

