/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.ChatUtility;
import dev.boze.client.Module;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.fN;
import dev.boze.client.k9;
import dev.boze.client.n7;
import dev.boze.client.tG;
import dev.boze.client.tL;
import dev.boze.client.vb_;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.commands.SharedSuggestionProvider;

public class fy_
extends ek_ {
    private static final long f = 14999661549107L;
    private static final Map i = new HashMap(13);

    public fy_() {
        super("waypoints", "Waypoints", "Manage waypoints", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = StringArgumentType.string();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fy_.c>";
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = IntegerArgumentType.integer();
        objectArray3[0] = "x";
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = IntegerArgumentType.integer();
        objectArray4[0] = "y";
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = IntegerArgumentType.integer();
        objectArray5[0] = "z";
        literalArgumentBuilder.then(fy_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fy_.c>"}).then(fy_.a(objectArray2).then(fy_.a(objectArray3).then(fy_.a(objectArray4).then(fy_.a(objectArray5).executes(commandContext -> {
            block20: {
                int n;
                String string;
                int n10;
                block19: {
                    ServerData serverData;
                    block18: {
                        long l = f ^ 0x3907125E7686L;
                        n10 = eU.e();
                        try {
                            serverData = l.getCurrentServer();
                            if (n10 != 0) break block18;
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
                        serverData = l.getCurrentServer();
                    }
                    try {
                        string = serverData.ip;
                        if (n10 != 0) break block19;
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
                    string = fy_.l.getCurrentServer().ip;
                }
                try {
                    n = string.isEmpty() ? 1 : 0;
                    if (n10 != 0) return n;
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
                    if (fy_.l.level != null) break block20;
                }
                return 0;
            }
            n7.x.y.a(new Object[0]).add(new vb_(commandContext.getArgument("name", String.class), commandContext.getArgument("x", Integer.class), commandContext.getArgument("y", Integer.class), commandContext.getArgument("z", Integer.class), fy_.l.level.dimension().identifier().getPath(), fy_.l.getCurrentServer().ip));
            return 1;
        }))))));
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = StringArgumentType.string();
        objectArray6[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fy_.c>";
        literalArgumentBuilder.then(fy_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fy_.c>"}).then(fy_.a(objectArray6).executes(commandContext -> {
            block25: {
                int n;
                Minecraft minecraft;
                int n10;
                block24: {
                    ServerData serverData;
                    block23: {
                        long l = f ^ 0x3E8CDB81537CL;
                        n10 = eU.e();
                        try {
                            serverData = l.getCurrentServer();
                            if (n10 != 0) break block23;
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
                            serverData = l.getCurrentServer();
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
                        if (n10 != 0) break block24;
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
                    if (n10 != 0) return n;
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
                    if (fy_.l.level != null) break block25;
                }
                return 0;
            }
            n7.x.y.a(new Object[0]).add(new vb_(commandContext.getArgument("name", String.class), (int)fy_.l.player.getX(), (int)fy_.l.player.getY(), (int)fy_.l.player.getZ(), fy_.l.level.dimension().identifier().getPath(), fy_.l.getCurrentServer().ip));
            return 1;
        })));
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = StringArgumentType.string();
        objectArray7[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fy_.c>";
        literalArgumentBuilder.then(fy_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fy_.c>"}).then(fy_.a(objectArray7).executes(commandContext -> {
            String string;
            String string2 = string = commandContext.getArgument("name", String.class);
            n7.x.y.a(new Object[0]).removeIf(vb_2 -> vb_2.a.equalsIgnoreCase(string2));
            return 1;
        })));
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = StringArgumentType.string();
        objectArray8[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fy_.c>";
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = fN.a(new Object[0]);
        objectArray9[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fy_.c>";
        literalArgumentBuilder.then(fy_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fy_.c>"}).then(fy_.a(objectArray8).then(fy_.a(objectArray9).executes(commandContext -> {
            String string;
            long l;
            long l10 = l = f ^ 0x44C081646D3EL;
            long l11 = l10 ^ 0x78CD2109B377L;
            long l12 = l10 ^ 0x6CE28334DC99L;
            Object[] objectArray = new Object[2];
            objectArray[1] = commandContext;
            objectArray[0] = l12;
            PlayerInfo playerInfo = fN.a(objectArray);
            String string2 = playerInfo.getProfile().name();
            String string3 = string = commandContext.getArgument("name", String.class);
            vb_ vb_3 = n7.x.y.a(new Object[0]).stream().filter(vb_2 -> {
                boolean bl;
                int n;
                block7: {
                    long l = f ^ 0x398356A4AAAFL;
                    n = eU.e();
                    try {
                        bl = vb_2.a.equalsIgnoreCase(string3);
                        if (n != 0) break block7;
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
                    bl = vb_2.f.equalsIgnoreCase(fy_.l.getCurrentServer().ip);
                }
                try {
                    if (n != 0) return bl;
                    if (!bl) return false;
                    return true;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }).findFirst().orElse(null);
            if (vb_3 != null) {
                String string4 = vb_3.e.replace("_", " ");
                int n = vb_3.d;
                int n10 = vb_3.c;
                int n11 = vb_3.b;
                String string5 = string2;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l11;
                objectArray2[0] = "/msg " + string5 + " I shared a waypoint at X" + n11 + " Y" + n10 + " Z" + n + " in " + string4 + " with you";
                ChatUtility.b(objectArray2);
            }
            return 1;
        }))));
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = StringArgumentType.string();
        objectArray10[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fy_.c>";
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = StringArgumentType.string();
        objectArray11[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fy_.c>";
        literalArgumentBuilder.then(fy_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fy_.c>"}).then(fy_.a(objectArray10).then(fy_.a(objectArray11).suggests((commandContext, suggestionsBuilder) -> SharedSuggestionProvider.suggest(tL.a.c(new Object[0]), suggestionsBuilder)).executes(commandContext -> {
            block12: {
                vb_ vb_3;
                String string;
                long l;
                block13: {
                    Object object;
                    int n;
                    long l10;
                    block10: {
                        block11: {
                            long l11;
                            long l12 = l11 = f ^ 0x700B4098E33FL;
                            l10 = l12 ^ 0x1AE2057961F2L;
                            l = l12 ^ 0x3505CFB5E77AL;
                            n = eU.a();
                            try {
                                object = k9.x;
                                if (n == 0) break block10;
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
                                if (((Module)object).m(new Object[0])) break block11;
                            }
                            Object[] objectArray = new Object[3];
                            objectArray[2] = l10;
                            objectArray[1] = new Object[0];
                            objectArray[0] = "IRC is disabled. Enable the IRC module to share waypoints.";
                            this.f(objectArray);
                            return 0;
                        }
                        object = commandContext.getArgument("name", String.class);
                    }
                    String string2 = (String)object;
                    string = commandContext.getArgument("friend", String.class);
                    String string3 = string2;
                    vb_3 = n7.x.y.a(new Object[0]).stream().filter(vb_2 -> vb_2.a.equalsIgnoreCase(string3)).findFirst().orElse(null);
                    try {
                        if (n == 0) break block12;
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
                        if (vb_3 != null) break block13;
                    }
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l10;
                    objectArray[1] = new Object[0];
                    objectArray[0] = "No waypoint named '" + string2 + "'.";
                    this.f(objectArray);
                    return 0;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l;
                objectArray[1] = vb_3;
                objectArray[0] = string;
                tG.a.e(objectArray);
            }
            return 1;
        }))));
        literalArgumentBuilder.then(fy_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fy_.c>"}).executes(commandContext -> {
            long l;
            block20: {
                int n;
                String string;
                int n10;
                block19: {
                    ServerData serverData;
                    block18: {
                        long l10 = f ^ 0x5E646603EBE5L;
                        l = l10 ^ 0x378EC00DBEF2L;
                        n10 = eU.e();
                        try {
                            serverData = l.getCurrentServer();
                            if (n10 != 0) break block18;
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
                        serverData = l.getCurrentServer();
                    }
                    try {
                        string = serverData.ip;
                        if (n10 != 0) break block19;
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
                    string = fy_.l.getCurrentServer().ip;
                }
                try {
                    n = string.isEmpty() ? 1 : 0;
                    if (n10 != 0) return n;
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
                    if (fy_.l.level != null) break block20;
                }
                return 0;
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = "Waypoints: ";
            this.d(objectArray);
            n7.x.y.a(new Object[0]).forEach(vb_2 -> {
                block7: {
                    boolean bl;
                    long l;
                    block6: {
                        long l10 = f ^ 0x6903A42614FEL;
                        l = l10 ^ 0xE9022841E9L;
                        int n = eU.e();
                        try {
                            bl = vb_2.e.equals(fy_.l.level.dimension().identifier().getPath());
                            if (n != 0) break block6;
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
                            if (!bl) break block7;
                        }
                        bl = vb_2.f.equalsIgnoreCase(fy_.l.getCurrentServer().ip);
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
                        this.d(objectArray);
                    }
                }
            });
            return 1;
        }));
        literalArgumentBuilder.then(fy_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fy_.c>"}).executes(commandContext -> {
            String string;
            long l = f ^ 0x510595D6CD7EL;
            long l10 = l ^ 0x38EF33D89869L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all waypoints for the current server/dimension...";
            this.d(objectArray);
            String string2 = fy_.l.level.dimension().identifier().getPath();
            String string3 = string = fy_.l.getCurrentServer().ip;
            String string4 = string2;
            n7.x.y.a(new Object[0]).removeIf(vb_2 -> {
                boolean bl;
                int n;
                block7: {
                    long l = f ^ 0x4F033DC6FB49L;
                    n = eU.e();
                    try {
                        bl = vb_2.e.equals(string4);
                        if (n != 0) break block7;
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
                    bl = vb_2.f.equalsIgnoreCase(string3);
                }
                try {
                    if (n != 0) return bl;
                    if (!bl) return false;
                    return true;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            });
            return 1;
        }));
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

