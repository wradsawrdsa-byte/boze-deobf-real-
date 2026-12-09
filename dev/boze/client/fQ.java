/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import dev.boze.client.StringDecryptor;
import dev.boze.client.fR;
import dev.boze.client.tH;
import dev.boze.client.tI;
import dev.boze.client.tJ;
import dev.boze.client.tL;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.commands.SharedSuggestionProvider;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class fQ {
    public static final CommandDispatcher a;
    private static final SuggestionProvider b;
    private static final SuggestionProvider c;
    private static final SuggestionProvider d;
    private static final SuggestionProvider e;
    private static final SuggestionProvider f;
    private static final SuggestionProvider g;
    private static final SuggestionProvider h;
    private static final SuggestionProvider i;
    private static final SuggestionProvider j;
    private static final SuggestionProvider k;
    private static final SuggestionProvider l;
    private static final long n;
    private static final Map q;

    private static SuggestionProvider a(Object[] objectArray) {
        fR fR2 = (fR)objectArray[0];
        fR fR3 = fR2;
        return (commandContext, suggestionsBuilder) -> SharedSuggestionProvider.suggest(fR3.a(), suggestionsBuilder);
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static List a() {
        long l = n ^ 0x71EF6074F94CL;
        ClientPacketListener clientPacketListener = Minecraft.getInstance().getConnection();
        int n = fQ.c();
        try {
            if (clientPacketListener == null) {
                return List.of();
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        for (PlayerInfo playerInfo : clientPacketListener.getOnlinePlayers()) {
            block13: {
                GameProfile gameProfile;
                block12: {
                    try {
                        gameProfile = playerInfo.getProfile();
                        if (n != 0) break block12;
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
                        if (gameProfile == null) break block13;
                    }
                    gameProfile = playerInfo.getProfile();
                }
                try {
                    if (gameProfile.name() != null) {
                        arrayList.add(playerInfo.getProfile().name());
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            if (n == 0) continue;
        }
        return arrayList;
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    private static RequiredArgumentBuilder b(Object[] objectArray) {
        SuggestionProvider suggestionProvider = (SuggestionProvider)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return RequiredArgumentBuilder.argument("user", StringArgumentType.word()).suggests(suggestionProvider);
    }

    static {
        n = 68896693074853L;
        long l = n ^ 0x1162C64DCBDL;
        long l10 = l ^ 0x1D753E4890CFL;
        q = new HashMap(13);
        fQ.b((int)22);
        a = new CommandDispatcher();
        b = fQ.a(new Object[]{() -> tL.a.c(new Object[0])});
        c = fQ.a(new Object[]{() -> tL.a.d(new Object[0])});
        d = fQ.a(new Object[]{() -> tL.a.e(new Object[0])});
        e = fQ.a(new Object[]{() -> tL.a.a(new Object[0])});
        f = fQ.a(new Object[]{() -> tL.a.b(new Object[0])});
        g = fQ.a(new Object[]{() -> {
            long l = n ^ 0x6F177D886944L;
            long l10 = l ^ 0x3EA935360E65L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            return new ArrayList(tH.a.a(objectArray));
        }});
        h = fQ.a(new Object[]{() -> tI.a.a(new Object[0])});
        i = fQ.a(new Object[]{() -> {
            long l = n ^ 0x2AACBC0C4D45L;
            long l10 = l ^ 0x726A137CE914L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            return tJ.a.a(objectArray);
        }});
        j = fQ.a(new Object[]{fQ::a});
        k = fQ.a(new Object[]{() -> {
            long l;
            long l10 = l = n ^ 0x588BFE72956BL;
            long l11 = l10 ^ 0x935B6CCF24AL;
            long l12 = l10 ^ 0x14A9317E5402L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l11;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = tH.a.a(objectArray);
            objectArray2[0] = l12;
            Set set = fQ.a(objectArray2);
            ArrayList<String> arrayList = new ArrayList<String>();
            Iterator iterator = tL.a.c(new Object[0]).iterator();
            int n = fQ.b();
            while (iterator.hasNext()) {
                block6: {
                    boolean bl;
                    String string = (String)iterator.next();
                    try {
                        bl = set.contains(string.toLowerCase());
                        if (n == 0) break block6;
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
                        if (!bl) break block6;
                    }
                    bl = arrayList.add(string);
                }
                if (n != 0) continue;
            }
            return arrayList;
        }});
        fQ.l = fQ.a(new Object[]{() -> {
            long l = n ^ 0x98CFEB4A4AAL;
            long l10 = l ^ 0x5832B60AC38BL;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.addAll(tL.a.c(new Object[0]));
            linkedHashSet.addAll(tL.a.a(new Object[0]));
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            linkedHashSet.addAll(tH.a.a(objectArray));
            linkedHashSet.addAll(tL.a.a(new Object[0]));
            return new ArrayList(linkedHashSet);
        }});
        fQ.a(new Object[]{"help"});
        fQ.a(new Object[]{"commands"});
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = g;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = StringArgumentType.greedyString();
        objectArray2[0] = "reason";
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l10;
        objectArray3[0] = c;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l10;
        objectArray4[0] = c;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l10;
        objectArray5[0] = b;
        a.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)fQ.a(new Object[]{"friend"}).then(fQ.a(new Object[]{"add"}).then(fQ.b(objectArray).then(fQ.a(objectArray2))))).then(fQ.a(new Object[]{"accept"}).then(fQ.b(objectArray3)))).then(fQ.a(new Object[]{"deny"}).then(fQ.b(objectArray4)))).then(fQ.a(new Object[]{"del"}).then(fQ.b(objectArray5)))).then(fQ.a(new Object[]{"list"}))).then(fQ.a(new Object[]{"requests"})));
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l10;
        objectArray6[0] = b;
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = StringArgumentType.greedyString();
        objectArray7[0] = "message";
        a.register((LiteralArgumentBuilder)fQ.a(new Object[]{"dm"}).then(fQ.b(objectArray6).then(fQ.a(objectArray7))));
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = l10;
        objectArray8[0] = b;
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = StringArgumentType.greedyString();
        objectArray9[0] = "message";
        a.register((LiteralArgumentBuilder)fQ.a(new Object[]{"msg"}).then(fQ.b(objectArray8).then(fQ.a(objectArray9))));
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = StringArgumentType.greedyString();
        objectArray10[0] = "message";
        a.register((LiteralArgumentBuilder)fQ.a(new Object[]{"reply"}).then(fQ.a(objectArray10)));
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = StringArgumentType.greedyString();
        objectArray11[0] = "message";
        a.register((LiteralArgumentBuilder)fQ.a(new Object[]{"r"}).then(fQ.a(objectArray11)));
        fQ.a(new Object[]{"inbox"});
        fQ.a(new Object[]{"online"});
        Object[] objectArray12 = new Object[2];
        objectArray12[1] = l10;
        objectArray12[0] = fQ.l;
        a.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)fQ.a(new Object[]{"mute"}).then(fQ.a(new Object[]{"list"}))).then(fQ.b(objectArray12)));
        Object[] objectArray13 = new Object[2];
        objectArray13[1] = l10;
        objectArray13[0] = d;
        a.register((LiteralArgumentBuilder)fQ.a(new Object[]{"unmute"}).then(fQ.b(objectArray13)));
        Object[] objectArray14 = new Object[2];
        objectArray14[1] = l10;
        objectArray14[0] = k;
        Object[] objectArray15 = new Object[2];
        objectArray15[1] = l10;
        objectArray15[0] = h;
        Object[] objectArray16 = new Object[2];
        objectArray16[1] = l10;
        objectArray16[0] = h;
        Object[] objectArray17 = new Object[2];
        objectArray17[1] = l10;
        objectArray17[0] = e;
        a.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)fQ.a(new Object[]{"party"}).then(fQ.a(new Object[]{"invite"}).then(fQ.b(objectArray14)))).then(fQ.a(new Object[]{"accept"}).then(fQ.b(objectArray15)))).then(fQ.a(new Object[]{"deny"}).then(fQ.b(objectArray16)))).then(fQ.a(new Object[]{"kick"}).then(fQ.b(objectArray17)))).then(fQ.a(new Object[]{"leave"}))).then(fQ.a(new Object[]{"disband"}))).then(fQ.a(new Object[]{"list"})));
        a.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)fQ.a(new Object[]{"channel"}).then(fQ.a(new Object[]{"main"}))).then(fQ.a(new Object[]{"party"})));
        a.register((LiteralArgumentBuilder)fQ.a(new Object[]{"cape"}).then(RequiredArgumentBuilder.argument("name", StringArgumentType.word()).suggests(f)));
        Object[] objectArray18 = new Object[2];
        objectArray18[1] = StringArgumentType.word();
        objectArray18[0] = "x";
        Object[] objectArray19 = new Object[2];
        objectArray19[1] = StringArgumentType.word();
        objectArray19[0] = "y";
        Object[] objectArray20 = new Object[2];
        objectArray20[1] = StringArgumentType.word();
        objectArray20[0] = "z";
        Object[] objectArray21 = new Object[2];
        objectArray21[1] = l10;
        objectArray21[0] = j;
        a.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)fQ.a(new Object[]{"ping"}).then(fQ.a(new Object[]{"block"}).then(fQ.a(objectArray18).then(fQ.a(objectArray19).then(fQ.a(objectArray20)))))).then(fQ.a(new Object[]{"entity"}).then(fQ.b(objectArray21))));
        Object[] objectArray22 = new Object[2];
        objectArray22[1] = StringArgumentType.word();
        objectArray22[0] = "x";
        Object[] objectArray23 = new Object[2];
        objectArray23[1] = StringArgumentType.word();
        objectArray23[0] = "y";
        Object[] objectArray24 = new Object[2];
        objectArray24[1] = StringArgumentType.word();
        objectArray24[0] = "z";
        Object[] objectArray25 = new Object[2];
        objectArray25[1] = l10;
        objectArray25[0] = i;
        a.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)fQ.a(new Object[]{"unping"}).then(fQ.a(new Object[]{"block"}).then(fQ.a(objectArray22).then(fQ.a(objectArray23).then(fQ.a(objectArray24)))))).then(fQ.a(new Object[]{"entity"}).then(fQ.b(objectArray25))));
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

