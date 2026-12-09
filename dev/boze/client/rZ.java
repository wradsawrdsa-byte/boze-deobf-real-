/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.ChatUtility;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.fN;
import dev.boze.client.k9;
import dev.boze.client.tG;
import dev.boze.client.tL;
import dev.boze.client.vb_;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class rZ
extends Option
implements MinecraftAccess {
    private ArrayList n;
    private static final long o = 26365985165763L;
    private static final Map r = new HashMap(13);

    public rZ(String string, ArrayList arrayList, String string2) {
        super(string, string2);
        this.n = arrayList;
    }

    @Override
    public ArrayList a(Object[] objectArray) {
        return this.n;
    }

    @Override
    public ArrayList b(Object[] objectArray) {
        this.n.clear();
        return this.n;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] objectArray) {
        block6: {
            boolean bl;
            long l;
            block7: {
                block5: {
                    l = (Long)objectArray[0];
                    LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
                    long l10 = l ^ 0x6EB618ECFFC3L;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l10;
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = StringArgumentType.string();
                    objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>";
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = IntegerArgumentType.integer();
                    objectArray4[0] = "x";
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = IntegerArgumentType.integer();
                    objectArray5[0] = "y";
                    Object[] objectArray6 = new Object[2];
                    objectArray6[1] = IntegerArgumentType.integer();
                    objectArray6[0] = "z";
                    literalArgumentBuilder.then(((ArgumentBuilder)rZ.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rZ.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>"})).then(((ArgumentBuilder)rZ.a(objectArray3)).then(((ArgumentBuilder)rZ.a(objectArray4)).then(((ArgumentBuilder)rZ.a(objectArray5)).then(((ArgumentBuilder)rZ.a(objectArray6)).executes(commandContext -> {
                        block20: {
                            int n;
                            String string;
                            boolean bl;
                            block19: {
                                ServerData serverData;
                                block18: {
                                    long l = o ^ 0x267796B9FB6AL;
                                    bl = Option.h();
                                    try {
                                        serverData = rZ.l.getCurrentServer();
                                        if (!bl) break block18;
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
                                        if (serverData == null) return 0;
                                    }
                                    serverData = rZ.l.getCurrentServer();
                                }
                                try {
                                    string = serverData.ip;
                                    if (!bl) break block19;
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
                                    if (string == null) return 0;
                                }
                                string = rZ.l.getCurrentServer().ip;
                            }
                            try {
                                n = string.isEmpty() ? 1 : 0;
                                if (!bl) return n;
                            }
                            catch (MatchException matchException) {
                                try {
                                    throw new RuntimeException(matchException);
                                }
                                catch (MatchException matchException4) {
                                    try {
                                        throw new RuntimeException(matchException4);
                                    }
                                    catch (MatchException matchException5) {
                                        throw new RuntimeException(matchException5);
                                    }
                                }
                            }
                            {
                                if (n != 0) return 0;
                                if (rZ.l.level != null) break block20;
                            }
                            return 0;
                        }
                        this.n.add(new vb_(commandContext.getArgument("name", String.class), commandContext.getArgument("x", Integer.class), commandContext.getArgument("y", Integer.class), commandContext.getArgument("z", Integer.class), rZ.l.level.dimension().identifier().getPath(), rZ.l.getCurrentServer().ip));
                        return 1;
                    })))))));
                    Object[] objectArray7 = new Object[1];
                    objectArray7[0] = l10;
                    Object[] objectArray8 = new Object[2];
                    objectArray8[1] = StringArgumentType.string();
                    objectArray8[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>";
                    literalArgumentBuilder.then(((ArgumentBuilder)rZ.a(new Object[]{((String)this.a(objectArray7)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rZ.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>"})).then(((ArgumentBuilder)rZ.a(objectArray8)).executes(commandContext -> {
                        block25: {
                            int n;
                            Minecraft minecraft;
                            boolean bl;
                            block24: {
                                ServerData serverData;
                                block23: {
                                    long l = o ^ 0x67B02E607CB6L;
                                    bl = Option.h();
                                    try {
                                        serverData = rZ.l.getCurrentServer();
                                        if (!bl) break block23;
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
                                        if (serverData == null) return 0;
                                        serverData = rZ.l.getCurrentServer();
                                    }
                                }
                                try {
                                    if (serverData.ip == null) return 0;
                                    minecraft = l;
                                }
                                catch (MatchException matchException) {
                                    throw new RuntimeException(matchException);
                                }
                                try {
                                    if (!bl) break block24;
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
                                    if (minecraft.player == null) return 0;
                                }
                                minecraft = l;
                            }
                            try {
                                n = minecraft.getCurrentServer().ip.isEmpty() ? 1 : 0;
                                if (!bl) return n;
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
                                if (n != 0) return 0;
                                if (rZ.l.level != null) break block25;
                            }
                            return 0;
                        }
                        this.n.add(new vb_(commandContext.getArgument("name", String.class), (int)rZ.l.player.getX(), (int)rZ.l.player.getY(), (int)rZ.l.player.getZ(), rZ.l.level.dimension().identifier().getPath(), rZ.l.getCurrentServer().ip));
                        return 1;
                    }))));
                    Object[] objectArray9 = new Object[1];
                    objectArray9[0] = l10;
                    Object[] objectArray10 = new Object[2];
                    objectArray10[1] = StringArgumentType.string();
                    objectArray10[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>";
                    literalArgumentBuilder.then(((ArgumentBuilder)rZ.a(new Object[]{((String)this.a(objectArray9)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rZ.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>"})).then(((ArgumentBuilder)rZ.a(objectArray10)).executes(commandContext -> {
                        String string;
                        String string2 = string = commandContext.getArgument("name", String.class);
                        this.n.removeIf(vb_2 -> vb_2.a.equalsIgnoreCase(string2));
                        return 1;
                    }))));
                    CallSite callSite = StringDecryptor.a("r", (long)6845600204090467832L, (long)l);
                    Object[] objectArray11 = new Object[1];
                    objectArray11[0] = l10;
                    Object[] objectArray12 = new Object[2];
                    objectArray12[1] = StringArgumentType.string();
                    objectArray12[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>";
                    Object[] objectArray13 = new Object[2];
                    objectArray13[1] = fN.a(new Object[0]);
                    objectArray13[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>";
                    literalArgumentBuilder.then(((ArgumentBuilder)rZ.a(new Object[]{((String)this.a(objectArray11)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rZ.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>"})).then(((ArgumentBuilder)rZ.a(objectArray12)).then(((ArgumentBuilder)rZ.a(objectArray13)).executes(this::lambda$build$4)))));
                    Object[] objectArray14 = new Object[1];
                    objectArray14[0] = l10;
                    Object[] objectArray15 = new Object[2];
                    objectArray15[1] = StringArgumentType.string();
                    objectArray15[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>";
                    Object[] objectArray16 = new Object[2];
                    objectArray16[1] = StringArgumentType.string();
                    objectArray16[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>";
                    literalArgumentBuilder.then(((ArgumentBuilder)rZ.a(new Object[]{((String)this.a(objectArray14)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rZ.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>"})).then(((ArgumentBuilder)rZ.a(objectArray15)).then(((RequiredArgumentBuilder)rZ.a(objectArray16)).suggests((commandContext, suggestionsBuilder) -> SharedSuggestionProvider.suggest(tL.a.c(new Object[0]), suggestionsBuilder)).executes(commandContext -> {
                        vb_ vb_2;
                        long l;
                        long l10;
                        block14: {
                            k9 k92;
                            long l11;
                            long l12 = l11 = o ^ 0x4DF7FC259AFDL;
                            l10 = l12 ^ 0x2F4F8D1C9CF9L;
                            l = l12 ^ 0x12A7DD591948L;
                            boolean bl = Option.g();
                            try {
                                k92 = k9.x;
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
                                if (k92.m(new Object[0])) break block14;
                            }
                            Object[] objectArray = new Object[3];
                            objectArray[2] = new Object[0];
                            objectArray[1] = l10;
                            objectArray[0] = "IRC is disabled. Enable the IRC module to share waypoints.";
                            ChatUtility.h(objectArray);
                            return 0;
                        }
                        String string = commandContext.getArgument("name", String.class);
                        String string2 = commandContext.getArgument("friend", String.class);
                        Iterator iterator = this.n.iterator();
                        while (true) {
                            boolean bl;
                            if (!iterator.hasNext()) {
                                Object[] objectArray = new Object[3];
                                objectArray[2] = new Object[0];
                                objectArray[1] = l10;
                                objectArray[0] = "No waypoint named '" + string + "'.";
                                ChatUtility.h(objectArray);
                                return 0;
                            }
                            vb_2 = (vb_)iterator.next();
                            try {
                                try {
                                    bl = vb_2.a.equalsIgnoreCase(string);
                                    continue;
                                }
                                catch (MatchException matchException) {
                                    throw new RuntimeException(matchException);
                                }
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
                                if (!bl) continue;
                            }
                            break;
                        }
                        Object[] objectArray = new Object[3];
                        objectArray[2] = l;
                        objectArray[1] = vb_2;
                        objectArray[0] = string2;
                        tG.a.e(objectArray);
                        return 1;
                    })))));
                    Object[] objectArray17 = new Object[1];
                    objectArray17[0] = l10;
                    literalArgumentBuilder.then(((ArgumentBuilder)rZ.a(new Object[]{((String)this.a(objectArray17)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rZ.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>"})).executes(commandContext -> {
                        long l;
                        block20: {
                            int n;
                            String string;
                            boolean bl;
                            block19: {
                                ServerData serverData;
                                block18: {
                                    long l10 = o ^ 0x136D574A3865L;
                                    l = l10 ^ 0x7BE4398CBF2L;
                                    bl = Option.g();
                                    try {
                                        serverData = rZ.l.getCurrentServer();
                                        if (bl) break block18;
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
                                        if (serverData == null) return 0;
                                    }
                                    serverData = rZ.l.getCurrentServer();
                                }
                                try {
                                    string = serverData.ip;
                                    if (bl) break block19;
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
                                    if (string == null) return 0;
                                }
                                string = rZ.l.getCurrentServer().ip;
                            }
                            try {
                                n = string.isEmpty() ? 1 : 0;
                                if (bl) return n;
                            }
                            catch (MatchException matchException) {
                                try {
                                    throw new RuntimeException(matchException);
                                }
                                catch (MatchException matchException4) {
                                    try {
                                        throw new RuntimeException(matchException4);
                                    }
                                    catch (MatchException matchException5) {
                                        throw new RuntimeException(matchException5);
                                    }
                                }
                            }
                            {
                                if (n != 0) return 0;
                                if (rZ.l.level != null) break block20;
                            }
                            return 0;
                        }
                        Object[] objectArray = new Object[3];
                        objectArray[2] = l;
                        objectArray[1] = new Object[0];
                        objectArray[0] = "Waypoints: ";
                        ChatUtility.c(objectArray);
                        this.n.forEach(vb_2 -> {
                            block10: {
                                boolean bl;
                                long l;
                                block9: {
                                    long l10 = o ^ 0x63E65A78AECDL;
                                    l = l10 ^ 0x77354EAA5D5AL;
                                    boolean bl2 = Option.h();
                                    try {
                                        bl = vb_2.e.equals(rZ.l.level.dimension().identifier().getPath());
                                        if (!bl2) break block9;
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
                                        if (!bl) break block10;
                                        bl = vb_2.f.equalsIgnoreCase(rZ.l.getCurrentServer().ip);
                                    }
                                }
                                if (bl) {
                                    int n = vb_2.d;
                                    int n10 = vb_2.c;
                                    int n11 = vb_2.b;
                                    String string = vb_2.a;
                                    Object[] objectArray = new Object[3];
                                    objectArray[2] = l;
                                    objectArray[1] = new Object[0];
                                    objectArray[0] = " - " + string + " X" + n11 + " Y" + n10 + " Z" + n;
                                    ChatUtility.c(objectArray);
                                }
                            }
                        });
                        return 1;
                    })));
                    Object[] objectArray18 = new Object[1];
                    objectArray18[0] = l10;
                    literalArgumentBuilder.then(((ArgumentBuilder)rZ.a(new Object[]{((String)this.a(objectArray18)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rZ.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>"})).executes(commandContext -> {
                        long l = o ^ 0x693745BC747CL;
                        long l10 = l ^ 0x7DE4516E87EBL;
                        Object[] objectArray = new Object[3];
                        objectArray[2] = l10;
                        objectArray[1] = new Object[0];
                        objectArray[0] = "Clearing all waypoints for the current server/dimension...";
                        ChatUtility.c(objectArray);
                        this.n.removeIf(vb_2 -> {
                            boolean bl;
                            boolean bl2;
                            block7: {
                                long l = o ^ 0x4106D943915FL;
                                bl2 = Option.g();
                                try {
                                    bl = vb_2.e.equals(rZ.l.level.dimension().identifier().getPath());
                                    if (bl2) break block7;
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
                                    if (!bl) return false;
                                }
                                bl = vb_2.f.equalsIgnoreCase(rZ.l.getSingleplayerServer().getLocalIp());
                            }
                            try {
                                if (bl2) return bl;
                                if (!bl) return false;
                                return true;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                        });
                        return 1;
                    })));
                    CallSite callSite2 = callSite;
                    if (callSite2 != false) break block6;
                    try {
                        if (StringDecryptor.a("r", (long)6834460836991380588L, (long)l) == false) break block5;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = false;
                    break block7;
                }
                bl = true;
            }
            StringDecryptor.a("r", (boolean)bl, (long)6861510725025357241L, (long)l);
        }
        return true;
    }

    // removed duplicate method

    @Override
    public ArrayList c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        return this.n;
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    @Override
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$4(CommandContext var1_1) {
        block14: {
            v0 = var2_2 = rZ.o ^ 26977812847603L;
            var4_3 = v0 ^ 69107312476746L;
            var6_4 = v0 ^ 47235764235684L;
            v1 = new Object[2];
            v1[1] = var1_1;
            v1[0] = var6_4;
            var9_5 = fN.a(v1);
            var10_6 = var9_5.getProfile().name();
            var11_7 = var1_1.getArgument("name", String.class);
            var12_8 = this.n.iterator();
            var8_9 = Option.g();
            while (var12_8.hasNext() != false) {
                var13_10 = (vb_)var12_8.next();
                try {
                    try {
                        v2 = var13_10.a.equalsIgnoreCase(var11_7);
                    }
                    catch (MatchException v3) {
                        throw new RuntimeException(v3);
                    }
                }
                catch (MatchException v4) {
                    try {
                        throw new RuntimeException(v4);
                    }
                    catch (MatchException v5) {
                        try {
                            throw new RuntimeException(v5);
                        }
                        catch (MatchException v6) {
                            throw new RuntimeException(v6);
                        }
                    }
                }
                {
                    if (!v2) continue;
                    // pseudo: if (var13_10.f.equalsIgnoreCase((String)rZ.l.getCurrentServer().ip)) goto lbl43
                }
lbl_1000:
                // 1 sources

                {
                    continue;
                }
lbl43:
                // 1 sources

                break block14;
            }
            return 1;
        }
        var14_11 = var13_10.e.replace("_", " ");
        var15_12 = var13_10.d;
        var16_13 = var13_10.c;
        var17_14 = var13_10.b;
        var18_15 = var10_6;
        try {
            v7 = new Object[2];
            v7[1] = var4_3;
            v7[0] = "/msg " + var18_15 + " I shared a waypoint at X" + var17_14 + " Y" + var16_13 + " Z" + var15_12 + " in " + var14_11 + " with you";
            ChatUtility.b(v7);
            return 1;
        }
        catch (MatchException v8) {
            throw new RuntimeException(v8);
        }
    }

    private static String b(byte[] byArray) {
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

