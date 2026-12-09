/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import dev.boze.client.StringDecryptor;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.fK;
import dev.boze.client.s0;
import dev.boze.client.tS;
import dev.boze.client.v7;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerList;
import net.minecraft.commands.SharedSuggestionProvider;

public class fo_
extends ek_ {
    private static final SuggestionProvider f;
    private static final SuggestionProvider g;
    private static final long h;
    private static final Map m;

    public fo_() {
        super("servermacro", "ServerMacro", "Link macros to servers for auto-running on join", new String[]{"sm"});
    }

    @Override
    public void c(Object[] objectArray) {
        Object v7 = null;
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.then(fo_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fo_.c>"}).executes(commandContext -> {
            Map map;
            long l;
            block15: {
                Map map2;
                long l10 = h ^ 0x2198BDA2F20CL;
                l = l10 ^ 0x5DC431BFB896L;
                map = s0.b.a(new Object[0]);
                int n = eU.a();
                try {
                    map2 = map;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        try {
                            throw new RuntimeException(matchException2);
                        }
                        catch (MatchException matchException3) {
                            throw new RuntimeException(matchException3);
                        }
                    }
                }
                {
                    if (!map2.isEmpty()) break block15;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l;
                objectArray[1] = new Object[0];
                objectArray[0] = "No server macro links configured";
                this.d(objectArray);
                return 1;
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = "Server Macro links:";
            this.d(objectArray);
            Iterator iterator = map.entrySet().iterator();
            while (iterator.hasNext()) {
                String string;
                int n;
                Map.Entry entry = iterator.next();
                try {
                    try {
                        n = ((v7)entry.getValue()).bI();
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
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
                    string = n > 0 ? " (delay: " + ((v7)entry.getValue()).bI() + "s)" : "";
                }
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l;
                objectArray2[1] = new Object[]{entry.getKey(), ((v7)entry.getValue()).bH(), string};
                objectArray2[0] = " - (highlight)%s(default) -> macro (highlight)%s(default)%s";
                this.d(objectArray2);
            }
            return 1;
        }));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = fK.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fo_.c>";
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = StringArgumentType.word();
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fo_.c>";
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = IntegerArgumentType.integer(0);
        objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fo_.c>";
        literalArgumentBuilder.then(fo_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fo_.c>"}).then(fo_.a(objectArray2).then(((RequiredArgumentBuilder)fo_.a(objectArray3).suggests(f).executes(commandContext -> {
            long l = h ^ 0x2BD05C657FA1L;
            long l10 = l ^ 0x609228802463L;
            Object[] objectArray = new Object[2];
            objectArray[1] = "macro";
            objectArray[0] = commandContext;
            tS tS2 = fK.a(objectArray);
            String string = StringArgumentType.getString(commandContext, "server");
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = l10;
            objectArray2[2] = 0;
            objectArray2[1] = string;
            objectArray2[0] = tS2;
            return this.a(objectArray2);
        })).then(fo_.a(objectArray4).executes(commandContext -> {
            long l = h ^ 0x69351BCCBE44L;
            long l10 = l ^ 0x22776F29E586L;
            Object[] objectArray = new Object[2];
            objectArray[1] = "macro";
            objectArray[0] = commandContext;
            tS tS2 = fK.a(objectArray);
            String string = StringArgumentType.getString(commandContext, "server");
            int n = IntegerArgumentType.getInteger(commandContext, "delay");
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = l10;
            objectArray2[2] = n;
            objectArray2[1] = string;
            objectArray2[0] = tS2;
            return this.a(objectArray2);
        })))));
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = StringArgumentType.word();
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fo_.c>";
        literalArgumentBuilder.then(fo_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fo_.c>"}).then(fo_.a(objectArray5).suggests(g).executes(commandContext -> {
            s0 s02;
            String string;
            String string2;
            long l;
            long l10;
            block7: {
                block8: {
                    long l11;
                    long l12 = l11 = h ^ 0x57DE46D02691L;
                    long l13 = l12 ^ 0x28812922BBD1L;
                    l10 = l12 ^ 0x2B82CACD6C0BL;
                    long l14 = l12 ^ 0x5BF5D18138A9L;
                    l = l12 ^ 0x193DB8B2713L;
                    string2 = StringArgumentType.getString(commandContext, "server");
                    int n = eU.a();
                    Object[] objectArray = new Object[2];
                    objectArray[1] = string2;
                    objectArray[0] = l14;
                    string = s0.a(objectArray);
                    try {
                        s02 = s0.b;
                        if (n == 0) break block7;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException2) {
                            try {
                                throw new RuntimeException(matchException2);
                            }
                            catch (MatchException matchException3) {
                                throw new RuntimeException(matchException3);
                            }
                        }
                    }
                    {
                        if (s02.a(new Object[0]).containsKey(string)) break block8;
                    }
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l13;
                    objectArray2[1] = new Object[]{string};
                    objectArray2[0] = "No macro link found for (highlight)%s";
                    this.f(objectArray2);
                    return 1;
                }
                s02 = s0.b;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = string2;
            s02.d(objectArray);
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = l10;
            objectArray3[1] = new Object[]{string};
            objectArray3[0] = "Unlinked macro from (highlight)%s";
            this.d(objectArray3);
            return 1;
        })));
    }

    private int a(Object[] objectArray) {
        Object object;
        String string;
        long l;
        tS tS2;
        block4: {
            block3: {
                int n;
                block2: {
                    tS2 = (tS)objectArray[0];
                    String string2 = (String)objectArray[1];
                    int n10 = (Integer)objectArray[2];
                    long l10 = (Long)objectArray[3];
                    long l11 = l10 = h ^ l10;
                    long l12 = l11 ^ 0x5D046F135F30L;
                    l = l11 ^ 0x2F0CB39498E6L;
                    long l13 = l11 ^ 0x5F7BA8D8CC44L;
                    CallSite callSite = StringDecryptor.a("r", (long)6713722931843794329L, (long)l10);
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = string2;
                    objectArray2[0] = l13;
                    string = s0.a(objectArray2);
                    Object[] objectArray3 = new Object[4];
                    objectArray3[3] = n10;
                    objectArray3[2] = tS2.a();
                    objectArray3[1] = l12;
                    objectArray3[0] = string2;
                    s0.b.c(objectArray3);
                    CallSite callSite2 = callSite;
                    n = n10;
                    if (callSite2 != false) break block2;
                    if (n <= 0) break block3;
                    n = n10;
                }
                object = " with (highlight)" + n + "s(default) delay";
                break block4;
            }
            object = "";
        }
        String string3 = object;
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = l;
        objectArray4[1] = new Object[]{tS2.a(), string, string3};
        objectArray4[0] = "Linked macro (highlight)%s(default) to (highlight)%s(default)%s";
        this.d(objectArray4);
        return 1;
    }

    static {
        h = 26466853882302L;
        m = new HashMap(13);
        f = (commandContext, suggestionsBuilder) -> {
            LinkedHashSet<String> linkedHashSet;
            long l;
            block27: {
                boolean bl;
                String string;
                ServerData serverData;
                long l10 = h ^ 0x5D6E76C1A61L;
                l = l10 ^ 0x9FD703D0459L;
                linkedHashSet = new LinkedHashSet<String>();
                int n = eU.a();
                try {
                    serverData = l.getCurrentServer();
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
                    if (serverData == null) break block27;
                }
                try {
                    string = fo_.l.getCurrentServer().ip;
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
                    if (string == null) break block27;
                }
                try {
                    bl = fo_.l.getCurrentServer().ip.isEmpty();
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
                    if (bl) break block27;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = fo_.l.getCurrentServer().ip;
                objectArray[0] = l;
                linkedHashSet.add(s0.a(objectArray));
            }
            ServerList serverList = new ServerList(l);
            serverList.load();
            int n = 0;
            while (true) {
                block28: {
                    if (n >= serverList.size()) {
                        linkedHashSet.addAll(s0.b.a(new Object[0]).keySet());
                        return SharedSuggestionProvider.suggest(linkedHashSet, suggestionsBuilder);
                    }
                    String string = serverList.get((int)n).ip;
                    try {
                        try {
                            if (string == null) break block28;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException5) {
                            try {
                                throw new RuntimeException(matchException5);
                            }
                            catch (MatchException matchException6) {
                                throw new RuntimeException(matchException6);
                            }
                        }
                    }
                    {
                        if (string.isEmpty()) break block28;
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = string;
                    objectArray[0] = l;
                    linkedHashSet.add(s0.a(objectArray));
                }
                ++n;
            }
        };
        g = (commandContext, suggestionsBuilder) -> SharedSuggestionProvider.suggest(s0.b.a(new Object[0]).keySet(), suggestionsBuilder);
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

