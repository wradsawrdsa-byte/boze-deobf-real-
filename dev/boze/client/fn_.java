/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import dev.boze.client.StringDecryptor;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.fO;
import dev.boze.client.rR;
import dev.boze.client.s0;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerList;
import net.minecraft.commands.SharedSuggestionProvider;

public class fn_
extends ek_ {
    private static final SuggestionProvider f;
    private static final long g;
    private static final Map k;
    private static final long m;

    public fn_() {
        super("serverconfig", "ServerConfig", "Link configs to servers for auto-loading", new String[]{"sc"});
    }

    @Override
    public void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        long l10 = l ^ 0x44037F030CF1L;
        CallSite callSite = StringDecryptor.a("r", (long)4598035099493132157L, (long)l);
        literalArgumentBuilder.then(fn_.a(new Object[]{"list"}).executes(commandContext -> {
            long l = g ^ 0x5FA818EF0AD7L;
            long l10 = l ^ 0x6B66331C2920L;
            Map map = s0.b.b(new Object[0]);
            boolean bl = true;
            int n = eU.e();
            for (Map map2 : map.values()) {
                try {
                    boolean bl2;
                    try {
                        bl2 = map2.isEmpty();
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    if (bl2) continue;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = false;
                try {
                    break;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            try {
                if (bl) {
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l10;
                    objectArray[1] = new Object[0];
                    objectArray[0] = "No server config links configured";
                    this.d(objectArray);
                    return 1;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = new Object[0];
            objectArray[0] = "Server Config links:";
            this.d(objectArray);
            String[] stringArray = s0.a;
            int n10 = stringArray.length;
            int n11 = 0;
            while (n11 < n10) {
                block24: {
                    String string = stringArray[n11];
                    Map map3 = (Map)map.get(string);
                    try {
                        try {
                            if (map3 == null) break block24;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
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
                        if (map3.isEmpty()) break block24;
                    }
                    for (Map.Entry entry : map3.entrySet()) {
                        String string2 = ((String)entry.getValue()).substring(((String)entry.getValue()).lastIndexOf((int)m) + 1);
                        try {
                            Object[] objectArray2 = new Object[3];
                            objectArray2[2] = l10;
                            objectArray2[1] = new Object[]{string, entry.getKey(), string2};
                            objectArray2[0] = " - (highlight)%s(default) | %s -> (highlight)%s";
                            this.d(objectArray2);
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                    }
                }
                ++n11;
            }
            return 1;
        }));
        CallSite callSite2 = callSite;
        for (String string : s0.a) {
            block7: {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = string;
                objectArray2[0] = l10;
                rR rR2 = s0.a(objectArray2);
                if (callSite2 != false) break block7;
                if (rR2 == null) {
                    continue;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = StringArgumentType.word();
                objectArray3[0] = "server";
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = fO.a(new Object[]{rR2});
                objectArray4[0] = "config";
                String string2 = string;
                fn_ fn_2 = this;
                literalArgumentBuilder.then(fn_.a(new Object[]{"link"}).then(fn_.a(new Object[]{string}).then(fn_.a(objectArray3).suggests(f).then(fn_.a(objectArray4).executes(commandContext -> {
                    String string2;
                    String string3;
                    long l;
                    long l10;
                    block5: {
                        String string4;
                        long l11;
                        block6: {
                            long l12;
                            long l13 = l12 = g ^ 0x720E2B9735A6L;
                            long l14 = l13 ^ 0x1510C11F4BACL;
                            long l15 = l13 ^ 0x45C3E38BC18BL;
                            l10 = l13 ^ 0x46C000641651L;
                            long l16 = l13 ^ 0x7C461054B936L;
                            l11 = l13 ^ 0x4AF420014332L;
                            l = l13 ^ 0x36B71B2842F3L;
                            string3 = StringArgumentType.getString(commandContext, "server");
                            int n = eU.e();
                            Object[] objectArray = new Object[2];
                            objectArray[1] = "config";
                            objectArray[0] = commandContext;
                            string2 = fO.a(objectArray);
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = string2;
                            objectArray2[0] = l16;
                            String string5 = s0.b(objectArray2);
                            string4 = string5 + string2;
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = l14;
                            objectArray3[0] = string2;
                            Set set = s0.a(objectArray3);
                            try {
                                if (n != 0) break block5;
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
                                if (((HashSet)set).contains(string4)) break block6;
                            }
                            Object[] objectArray4 = new Object[3];
                            objectArray4[2] = l15;
                            objectArray4[1] = new Object[]{Character.toUpperCase(string2.charAt(0)) + string2.substring(1), string2};
                            objectArray4[0] = "%s config (highlight)%s(default) doesn't exist";
                            this.f(objectArray4);
                            return 1;
                        }
                        Object[] objectArray = new Object[4];
                        objectArray[3] = string4;
                        objectArray[2] = string3;
                        objectArray[1] = string2;
                        objectArray[0] = l11;
                        s0.b.a(objectArray);
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = string3;
                    objectArray[0] = l;
                    String string6 = s0.a(objectArray);
                    Object[] objectArray5 = new Object[3];
                    objectArray5[2] = l10;
                    objectArray5[1] = new Object[]{string2, string6, string2};
                    objectArray5[0] = "Linked (highlight)%s(default) | (highlight)%s(default) -> (highlight)%s";
                    this.d(objectArray5);
                    return 1;
                })))));
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = StringArgumentType.word();
            objectArray5[0] = "server";
            String string3 = string;
            String string4 = string;
            fn_ fn_3 = this;
            literalArgumentBuilder.then(fn_.a(new Object[]{"unlink"}).then(fn_.a(new Object[]{string}).then(fn_.a(objectArray5).suggests((commandContext, suggestionsBuilder) -> {
                long l = g ^ 0xC1AF90C515BL;
                long l10 = l ^ 0x47A4B351AE0BL;
                Object[] objectArray = new Object[2];
                objectArray[1] = l10;
                objectArray[0] = string3;
                Set<String> set = s0.b.c(objectArray).keySet();
                return SharedSuggestionProvider.suggest(set, suggestionsBuilder);
            }).executes(commandContext -> {
                String string2;
                s0 s02;
                String string3;
                String string4;
                long l;
                long l10;
                block7: {
                    block8: {
                        long l11;
                        long l12 = l11 = g ^ 0x5F8C78630CC6L;
                        long l13 = l12 ^ 0x6841B07FF8EBL;
                        l10 = l12 ^ 0x6B4253902F31L;
                        long l14 = l12 ^ 0x1432323EF396L;
                        l = l12 ^ 0x6D2E0E1576CL;
                        long l15 = l12 ^ 0x1B3548DC7B93L;
                        string4 = StringArgumentType.getString(commandContext, "server");
                        Object[] objectArray = new Object[2];
                        objectArray[1] = string4;
                        objectArray[0] = l15;
                        string3 = s0.a(objectArray);
                        int n = eU.a();
                        try {
                            s02 = s0.b;
                            string2 = string4;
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
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = l14;
                            objectArray2[0] = string2;
                            if (s02.c(objectArray2).containsKey(string3)) break block8;
                        }
                        Object[] objectArray3 = new Object[3];
                        objectArray3[2] = l13;
                        objectArray3[1] = new Object[]{string4, string3};
                        objectArray3[0] = "No %s link found for (highlight)%s";
                        this.f(objectArray3);
                        return 1;
                    }
                    s02 = s0.b;
                    string2 = string4;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = string4;
                objectArray[1] = string2;
                objectArray[0] = l;
                s02.b(objectArray);
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = l10;
                objectArray4[1] = new Object[]{string4, string3};
                objectArray4[0] = "Unlinked (highlight)%s(default) | (highlight)%s";
                this.d(objectArray4);
                return 1;
            }))));
            if (callSite2 == false) continue;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        g = 88514654036179L;
        k = new HashMap(13);
        long l = g ^ 0x3E0EB09E7868L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -8941060557150262080L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                m = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                f = (commandContext, suggestionsBuilder) -> {
                    LinkedHashSet<String> linkedHashSet;
                    long l;
                    long l10;
                    block27: {
                        boolean bl;
                        String string;
                        ServerData serverData;
                        long l11;
                        long l12 = l11 = g ^ 0x3EA1A24E35ADL;
                        l10 = l12 ^ 0x5BD7AB447447L;
                        l = l12 ^ 0x7A1892F142F8L;
                        linkedHashSet = new LinkedHashSet<String>();
                        int n = eU.e();
                        try {
                            serverData = fn_.l.getCurrentServer();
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
                            string = fn_.l.getCurrentServer().ip;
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
                            bl = fn_.l.getCurrentServer().ip.isEmpty();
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
                        objectArray[1] = fn_.l.getCurrentServer().ip;
                        objectArray[0] = l;
                        linkedHashSet.add(s0.a(objectArray));
                    }
                    ServerList serverList = new ServerList(fn_.l);
                    serverList.load();
                    int n = 0;
                    while (true) {
                        block28: {
                            if (n >= serverList.size()) {
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l10;
                                linkedHashSet.addAll(s0.b.a(objectArray));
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

