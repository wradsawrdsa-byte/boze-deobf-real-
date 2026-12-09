/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.datafixers.util.Pair;
import dev.boze.client.BooleanOption;
import dev.boze.client.ChatUtility;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.a__;
import dev.boze.client.b8;
import dev.boze.client.bU;
import dev.boze.client.bV;
import dev.boze.client.dA;
import dev.boze.client.fT;
import dev.boze.client.fV;
import dev.boze.client.fY;
import dev.boze.client.gC;
import dev.boze.client.gH;
import dev.boze.client.lc_;
import dev.boze.client.qx_;
import dev.boze.client.r1;
import dev.boze.client.rP;
import dev.boze.client.rW;
import dev.boze.client.rX;
import dev.boze.client.rt_;
import dev.boze.client.uW;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.network.protocol.game.ClientboundPlayerChatPacket;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class mv_
extends Module {
    public static final mv_ x;
    private final ModeOption y;
    public final BooleanOption z;
    public final rX A;
    public final BooleanOption B;
    public final BooleanOption C;
    public final BooleanOption D;
    public final IntOption E;
    public final BooleanOption F;
    public final rt_ G;
    public final BooleanOption H;
    public final BooleanOption I;
    public final ModeOption J;
    public final rW K;
    public final BooleanOption L;
    public final IntOption M;
    public final BooleanOption N;
    public final BooleanOption O;
    private final rP P;
    private final BooleanOption Q;
    private final BooleanOption R;
    private final BooleanOption S;
    private final BooleanOption T;
    private final rW U;
    private static final Pattern V;
    private static final String[] W;
    private static final String[] X;
    private static final String[] Y;
    private static final String[] Z;
    public final SimpleDateFormat aa;
    private static final Pattern ab;
    private static final Pattern ac;
    private final HashMap ad;
    private final Timer ae;
    private final HashMap af;
    private static final long bb;
    private static final Map fb;
    private static final long mb;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        Object object;
        block9: {
            block8: {
                long l = (Long)objectArray[0];
                long l10 = (l = bb ^ l) ^ 0x66859D5E067AL;
                CallSite callSite = StringDecryptor.a("r", (long)-1780398712254519963L, (long)l);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                object = StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)objectArray2, (long)-1847563622922718371L, (long)l);
                if (callSite == null) return (boolean)object;
                try {
                    if (object != false) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (this.y.a() != bU.Ghost) break block9;
            }
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    public boolean b() {
        boolean bl;
        block3: {
            block2: {
                long l = bb ^ 0x45AC0C3F38A6L;
                long l10 = l ^ 0x79F98E0CD8DDL;
                String string = b8.b();
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    if (this.a(objectArray)) break block2;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block3;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean c(Object[] objectArray) {
        Object object;
        block15: {
            long l = (Long)objectArray[0];
            l = bb ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)7570216844115454753L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)7539247471624470845L, (long)l);
            if (callSite != null) {
                try {
                    if (object == false) break block15;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = StringDecryptor.a("\u00fd", (Object)x, (long)7668181193016987351L, (long)l);
            }
            CallSite callSite2 = callSite;
            if (l > 0L) {
                if (callSite2 != null) {
                    try {
                        if (object == false) break block15;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    object = mv_.x.C.a();
                }
                callSite2 = callSite;
            }
            if (callSite2 == null) return (boolean)object;
            if (object != false) {
                object = true;
                return (boolean)object;
            }
        }
        object = false;
        return (boolean)object;
    }

    public mv_() {
        long l;
        long l10 = l = bb ^ 0x7682021E02D2L;
        long l11 = l10 ^ 0x5833A74776BFL;
        long l12 = l10 ^ 0x30A23BDD59E6L;
        long l13 = l10 ^ 0x18F9176AF59CL;
        long l14 = l10 ^ 0x5ABC35592E8CL;
        long l15 = l10 ^ 0x718EEDA72F81L;
        int n = (int)(l15 >>> 32);
        int n10 = (int)(l15 << 32 >>> 48);
        int n11 = (int)(l15 << 48 >>> 48);
        super("ExtraChat", "Customize chat", ModuleCategory.Misc, l14);
        this.y = new ModeOption("Mode", bU.Anarchy, "Mode for ExtraChat", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = bb ^ 0x7DF4936F72BEL;
                    long l10 = l ^ 0x7CDDE9FE792DL;
                    String string = b8.b();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l10;
                        if (lc_.x.b(objectArray)) break block2;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block3;
                }
                bl = false;
            }
            return bl;
        });
        this.z = new BooleanOption("Suffix", true, "Boze client suffix", this::b);
        this.A = new rX("SuffixText", " | boze.dev", "Client suffix text");
        this.B = new BooleanOption("GreenText", false, "Green text prefix", this::b);
        this.C = new BooleanOption("InfiniteChat", false, "Removes the 100 message chat history limit\nLets you scroll back through every message received this session", this::b);
        this.D = new BooleanOption("Fade", true, "Fade in messages");
        this.E = new IntOption(n, (short)n10, "Duration", 10, (char)n11, 1, 50, 1, "Fade duration", this.D);
        this.F = new BooleanOption("Timestamps", true, "Show timestamps in chat");
        this.G = new rt_(l11, "Color", qx_.d, "Color for chat timestamps", (Option)this.F);
        this.H = new BooleanOption("PortalChat", true, "Chat in portals", this::b);
        this.I = new BooleanOption("SecretAura", false, "Taunts enemies by revealing their secrets in chat", this::b);
        this.J = new ModeOption("Repeat", bV.Off, "Repeat incoming chat messages\n - Off: Don't repeat messages\n - List: Repeat messages from players in repeaters list\n - All: Repeat all player messages\n'.extrachat repeaters add <name>' - Add a player\n'.extrachat repeaters del <name>' - Remove a player\n'.extrachat repeaters list' - List all players\n'.extrachat repeaters clear' - Clear all players\n", this::b);
        this.K = new rW("Repeaters", "Player names to repeat", this::b);
        this.L = new BooleanOption("CoordProtect", true, "Protect from sending coords in chat");
        this.M = new IntOption(n, (short)n10, "MinDigits", 5, (char)n11, 4, 8, 1, "Minimum digits per coordinate to flag", this.L);
        this.N = new BooleanOption("Scoreboard", false, "Keeps track of your scores with others", this::b);
        this.O = new BooleanOption("Taunt", true, l13, "Sends a message in chat when you kill", (Option)this.N);
        this.P = new rP("AntiSpam", "Chat spam filtering options");
        this.Q = new BooleanOption("Discord", false, l13, "Hide discord invites", (Option)this.P);
        this.R = new BooleanOption("URLs", false, l13, "Hide URLs", (Option)this.P);
        this.S = new BooleanOption("Announcer", false, l13, "Hide announcer messages", (Option)this.P);
        this.T = new BooleanOption("Swearing", false, l13, "Hide swear words and slurs", (Option)this.P);
        this.U = new rW("Phrases", l12, "Custom phrases to filter", this.P);
        this.aa = new SimpleDateFormat("HH:mm");
        this.ad = new HashMap();
        this.ae = new Timer();
        this.af = new HashMap();
        this.p = true;
        this.j(new Object[]{new Option[]{this.G}});
        this.G.o = true;
        this.G.h(new Object[]{dA.SIMPLE});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gC var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object[] v13 = new Object[0];
        Object[] v14 = new Object[0];
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object[] v8 = new Object[0];
        Object[] v9 = new Object[0];
        Object var10_7 = null;
        Object var11_8 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        Object var9_6 = null;
        block25: {
            block26: {
                block27: {
                    block24: {
                        v0 = var2_2 = mv_.bb ^ 1405614348506L;
                        var4_3 = v0 ^ 98509288429340L;
                        var6_4 = v0 ^ 117189309417932L;
                        var8_5 = b8.b();
                        try {
                            v1 = this.b();
                        }
                        catch (MatchException v2) {
                            try {
                                throw new RuntimeException(v2);
                            }
                            catch (MatchException v3) {
                                throw new RuntimeException(v3);
                            }
                        }
                        {
                            if (!v1) break block24;
                        }
                        if (this.N.a().booleanValue()) break block27;
                    }
                    return;
                }
                var9_6 = var1_1.a(new Object[0]);
                try {
                    v4 = var9_6;
                }
                catch (MatchException v5) {
                    try {
                        throw new RuntimeException(v5);
                    }
                    catch (MatchException v6) {
                        throw new RuntimeException(v6);
                    }
                }
                {
                    if (!(v4 instanceof Player)) break block25;
                }
                var10_7 = (Player)var9_6;
                try {
                    if (this.af.containsKey(var10_7.getName().getString())) {
                    }
                    // pseudo: GOTO lbl76
                }
                catch (MatchException v7) {
                    throw new RuntimeException(v7);
                }
                var11_8 = (Pair)this.af.get(var10_7.getName().getString());
                try {
                    this.af.put(var10_7.getName().getString(), Pair.of((Integer)var11_8.getFirst() + 1, (Integer)var11_8.getSecond()));
                    v8 = new Object[4];
                    v8[3] = (int)((Integer)var11_8.getSecond());
                    v8[2] = (Integer)var11_8.getFirst() + 1;
                    v8[1] = var6_4;
                    v8[0] = var10_7.getName().getString();
                    v9 = new Object[3];
                    v9[2] = var4_3;
                    v9[1] = new Object[0];
                    v9[0] = this.a(v8);
                    ChatUtility.c(v9);
                    break block26;
lbl76:
                    // 1 sources

                    v10 = this.af;
                    v11 = var10_7.getName().getString();
                }
                catch (MatchException v12) {
                    throw new RuntimeException(v12);
                }
                v10.put(v11, Pair.of(1, 0));
                v13 = new Object[4];
                v13[3] = 0;
                v13[2] = 1;
                v13[1] = var6_4;
                v13[0] = var10_7.getName().getString();
                v14 = new Object[3];
                v14[2] = var4_3;
                v14[1] = new Object[0];
                v14[0] = this.a(v13);
                ChatUtility.c(v14);
            }
            try {
                v15 = this.O.a();
            }
            catch (MatchException v16) {
                try {
                    throw new RuntimeException(v16);
                }
                catch (MatchException v17) {
                    throw new RuntimeException(v17);
                }
            }
            {
                if (!v15.booleanValue()) break block25;
            }
            var11_8 = (Pair)this.af.get(var10_7.getName().getString());
            mv_.l.player.sendSystemMessage(Component.literal(String.valueOf(var11_8.getSecond()) + "-" + ((Integer)var11_8.getFirst() + 1) + " " + var10_7.getName().getString()));
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fY var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object[] v16 = new Object[0];
        Object[] v17 = new Object[0];
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object[] v21 = new Object[0];
        Object[] v22 = new Object[0];
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_7 = null;
        Object var11_8 = null;
        Object var12_9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        Object var9_6 = null;
        block30: {
            block29: {
                v0 = var2_2 = mv_.bb ^ 108453308315612L;
                var4_3 = v0 ^ 64269872445466L;
                var6_4 = v0 ^ 10382125475530L;
                var8_5 = b8.b();
                try {
                    v1 = this.b();
                }
                catch (MatchException v2) {
                    try {
                        throw new RuntimeException(v2);
                    }
                    catch (MatchException v3) {
                        throw new RuntimeException(v3);
                    }
                }
                {
                    if (!v1) break block29;
                }
                v4 = this.N.a();
                try {
                    try {
                        if (!v4) break block29;
                    }
                    catch (MatchException v5) {
                        throw new RuntimeException(v5);
                    }
                    v6 = var1_1.d instanceof DeathScreen;
                }
                catch (MatchException v7) {
                    throw new RuntimeException(v7);
                }
                if (v6) break block30;
            }
            return;
        }
        var9_6 = uW.a(new Object[0]).iterator();
        while (true) {
            if (!var9_6.hasNext()) {
                return;
            }
            var10_7 = (Entity)var9_6.next();
            try {
                v8 = var10_7;
            }
            catch (MatchException v9) {
                try {
                    throw new RuntimeException(v9);
                }
                catch (MatchException v10) {
                    throw new RuntimeException(v10);
                }
            }
            {
                if (!(v8 instanceof Player)) continue;
            }
            var11_8 = (Player)var10_7;
            try {
                cfr_temp_0 = var11_8.getHealth() - 0.0f;
                v11 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
            }
            catch (MatchException v12) {
                try {
                    throw new RuntimeException(v12);
                }
                catch (MatchException v13) {
                    try {
                        throw new RuntimeException(v13);
                    }
                    catch (MatchException v14) {
                        throw new RuntimeException(v14);
                    }
                }
            }
            {
                if (v11 <= 0) continue;
                v15 = this.af.containsKey(var11_8.getName().getString());
            }
            if (!v15) { /* pseudo: GOTO lbl110 */ }
            var12_9 = (Pair)this.af.get(var11_8.getName().getString());
            try {
                this.af.put(var11_8.getName().getString(), Pair.of((Integer)var12_9.getFirst(), (Integer)var12_9.getSecond() + 1));
                v16 = new Object[4];
                v16[3] = (int)((Integer)var12_9.getSecond());
                v16[2] = (int)((Integer)var12_9.getFirst());
                v16[1] = var6_4;
                v16[0] = var11_8.getName().getString();
                v17 = new Object[3];
                v17[2] = var4_3;
                v17[1] = new Object[0];
                v17[0] = this.a(v16);
                ChatUtility.c(v17);
                continue;
lbl110:
                // 1 sources

                v18 = this.af;
                v19 = var11_8.getName().getString();
            }
            catch (MatchException v20) {
                throw new RuntimeException(v20);
            }
            v18.put(v19, Pair.of(0, 1));
            v21 = new Object[4];
            v21[3] = 1;
            v21[2] = 0;
            v21[1] = var6_4;
            v21[0] = var11_8.getName().getString();
            v22 = new Object[3];
            v22[2] = var4_3;
            v22[1] = new Object[0];
            v22[0] = this.a(v21);
            ChatUtility.c(v22);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gH gH2) {
        boolean bl;
        long l;
        long l10 = l = bb ^ 0x70BBB16539C2L;
        long l11 = l10 ^ 0x4CEE3356D9B9L;
        long l12 = l10 ^ 0x349247068235L;
        String string = b8.b();
        try {
            if (gH2.b == a__.Vanilla) return;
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
            Object[] objectArray = new Object[1];
            objectArray[0] = l11;
            if (this.a(objectArray)) return;
        }
        boolean bl2 = this.I.a();
        try {
            try {
                if (!bl2) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = 10000.0;
            objectArray[0] = l12;
            bl = this.ae.a(objectArray);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        if (!bl) {
            return;
        }
        AABB aABB = mv_.l.player.getBoundingBox().inflate(4.0);
        List<Player> list = mv_.l.level.getEntitiesOfClass(Player.class, aABB, player -> {
            Player player2;
            long l = bb ^ 0x51E747881FCFL;
            long l10 = l ^ 0x11F92972DABEL;
            String string = b8.b();
            try {
                player2 = player;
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
                if (player2 == mv_.l.player) return false;
            }
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = l10;
                objectArray[0] = player;
                if (StringDecryptor.a("r", (Object)objectArray, (long)-650618520261754275L, (long)l) != false) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        for (Player player2 : list) {
            block25: {
                boolean bl3;
                try {
                    bl3 = this.ad.containsKey(player2);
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
                    if (!bl3) break block25;
                }
                try {
                    long l13 = System.currentTimeMillis() - (Long)this.ad.get(player2) - mb;
                    if ((l13 == 0L ? 0 : (l13 < 0L ? -1 : 1)) < 0) {
                        continue;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            String string2 = player2.getName().getString() + Z[(int)(Math.random() * (double)Z.length)];
            mv_.l.player.connection.sendChat(string2);
            this.ad.put(player2, System.currentTimeMillis());
            this.ae.a(new Object[0]);
            return;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(fT fT2) {
        long l;
        long l10;
        long l11;
        block6: {
            boolean bl;
            long l12;
            long l13 = l12 = bb ^ 0x23B40C922BBFL;
            long l14 = l13 ^ 0x435FEA5307A8L;
            l11 = l13 ^ 0x4695EE757A06L;
            l10 = l13 ^ 0xD20A356B6FDL;
            l = l13 ^ 0x7F30CDEF30D9L;
            String string = b8.b();
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = fT2.a(new Object[0]).getString();
                objectArray[0] = l14;
                bl = this.b(objectArray);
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
            fT2.b(new Object[]{true});
            return;
        }
        if (this.F.a().booleanValue()) {
            Component component = fT2.a(new Object[0]);
            Object[] objectArray = new Object[1];
            objectArray[0] = l11;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = Float.valueOf(this.G.a((Object[])new Object[0]).c);
            objectArray2[0] = l10;
            int n = this.G.a((Object[])new Object[0]).b.a(objectArray).f(objectArray2);
            MutableComponent mutableComponent = Component.literal("<" + this.aa.format(new Date()) + "> ").setStyle(Style.EMPTY.withColor(TextColor.fromRgb(n)));
            component = Component.empty().append(mutableComponent).append(component);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l;
            objectArray3[0] = component;
            fT2.c(objectArray3);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(fV var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object[] v18 = new Object[0];
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v3 = null;
        Object[] v4 = new Object[0];
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_13 = null;
        Object var11_6 = null;
        Object var12_8 = null;
        Object var12_9 = null;
        Object var13_10 = null;
        Object var13_11 = null;
        Object var14_14 = null;
        Object var15_12 = null;
        Object var16_15 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        Object var9_7 = null;
        block46: {
            v0 = var2_2 = mv_.bb ^ 94601221401483L;
            var4_3 = v0 ^ 89878452783617L;
            var6_4 = v0 ^ 60344138680220L;
            var8_5 = b8.b();
            try {
                v1 = new Object[1];
                v1[0] = var4_3;
                if (!r1.a(v1)) {
                    return;
                }
            }
            catch (MatchException v2) {
                throw new RuntimeException(v2);
            }
            var11_6 = var1_1.c;
            try {
                if (!(var11_6 instanceof ClientboundPlayerChatPacket)) break block46;
            }
            catch (MatchException v3) {
                throw new RuntimeException(v3);
            }
            var9_7 = (ClientboundPlayerChatPacket)var11_6;
            var11_6 = var9_7.body().content();
            try {
                v4 = new Object[2];
                v4[1] = var11_6;
                v4[0] = var6_4;
                if (this.b(v4)) {
                    return;
                }
            }
            catch (MatchException v5) {
                throw new RuntimeException(v5);
            }
            try {
                v6 = this.b();
            }
            catch (MatchException v7) {
                throw new RuntimeException(v7);
            }
            if (v6 == false) return;
            if (this.J.a() == bV.Off) return;
            var12_8 = mv_.l.getConnection().getPlayerInfo(var9_7.sender());
            try {
                if (var12_8 == null) return;
            }
            catch (MatchException v8) {
                throw new RuntimeException(v8);
            }
            try {
                v9 = var12_8.getProfile();
            }
            catch (MatchException v10) {
                try {
                    throw new RuntimeException(v10);
                }
                catch (MatchException v11) {
                    throw new RuntimeException(v11);
                }
            }
            {
                if (v9.id().equals(mv_.l.player.getGameProfile().id()) != false) return;
            }
            var13_10 = var12_8.getProfile().name();
            try {
                v12 = this;
            }
            catch (MatchException v13) {
                try {
                    throw new RuntimeException(v13);
                }
                catch (MatchException v14) {
                    throw new RuntimeException(v14);
                }
            }
            {
                if (v12.J.a() == bV.All) { /* pseudo: GOTO lbl68 */ }
            }
            try {
                var15_12 = var13_10;
                // pseudo: if (this.K.c(new Object[0]).stream().anyMatch((Predicate<String>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onPacket$0(java.lang.String java.lang.String ), (Ljava/lang/String;)Z)((String)var15_12)) == false) return;
lbl68:
                // 2 sources

                mv_.l.player.connection.sendChat((String)var11_6);
                return;
            }
            catch (MatchException v15) {
                throw new RuntimeException(v15);
            }
        }
        var11_6 = var1_1.c;
        try {
            v16 = var11_6 instanceof ClientboundSystemChatPacket;
        }
        catch (MatchException v17) {
            throw new RuntimeException(v17);
        }
        if (v16 == false) return;
        var10_13 = (ClientboundSystemChatPacket)var11_6;
        var11_6 = var10_13.content().getString();
        try {
            v18 = new Object[2];
            v18[1] = var11_6;
            v18[0] = var6_4;
            if (this.b(v18)) {
                return;
            }
        }
        catch (MatchException v19) {
            throw new RuntimeException(v19);
        }
        try {
            v20 = this.b();
        }
        catch (MatchException v21) {
            throw new RuntimeException(v21);
        }
        if (v20 == false) return;
        if (this.J.a() == bV.Off) return;
        var12_9 = mv_.ac.matcher((CharSequence)var11_6);
        try {
            v22 = var12_9;
        }
        catch (MatchException v23) {
            try {
                throw new RuntimeException(v23);
            }
            catch (MatchException v24) {
                throw new RuntimeException(v24);
            }
        }
        {
            if (v22.matches() == false) return;
        }
        var13_11 = var12_9.group(1);
        var14_14 = var12_9.group(2);
        try {
            if (var13_11.equalsIgnoreCase(mv_.l.player.getGameProfile().name()) != false) return;
        }
        catch (MatchException v25) {
            try {
                throw new RuntimeException(v25);
            }
            catch (MatchException v26) {
                try {
                    throw new RuntimeException(v26);
                }
                catch (MatchException v27) {
                    throw new RuntimeException(v27);
                }
            }
        }
        {
            if (this.J.a() == bV.All) { /* pseudo: GOTO lbl126 */ }
        }
        try {
            var16_15 = var13_11;
            // pseudo: if (this.K.c(new Object[0]).stream().anyMatch((Predicate<String>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onPacket$1(java.lang.String java.lang.String ), (Ljava/lang/String;)Z)((String)var16_15)) == false) return;
lbl126:
            // 2 sources

            mv_.l.player.connection.sendChat(var14_14);
            return;
        }
        catch (MatchException v28) {
            throw new RuntimeException(v28);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v3 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        long var2_2 = 0L;
        String var4_3 = null;
        Object var5_4 = null;
        Object var6_5 = null;
        Object var7_6 = null;
        String var7_7 = null;
        Object var8_8 = null;
        Object var9_9 = null;
        block78: {
            block76: {
                block77: {
                    block72: {
                        block75: {
                            block71: {
                                block74: {
                                    block73: {
                                        block70: {
                                            block68: {
                                                block69: {
                                                    var2_2 = (Long)var1_1[0];
                                                    var4_3 = (String)var1_1[1];
                                                    var2_2 = mv_.bb ^ var2_2;
                                                    var5_4 = StringDecryptor.a("r", (long)3109344613592426761L, (long)var2_2);
                                                    v0 = this.T.a();
                                                    if (var5_4 != null) {
                                                        block67: {
                                                            try {
                                                                if (!v0) break block67;
                                                            }
                                                            catch (MatchException v1) {
                                                                throw v1;
                                                            }
                                                            catch (MatchException v2) {
                                                                throw v2;
                                                            }
                                                            v0 = mv_.V.matcher(var4_3).find();
                                                            v3 = var5_4;
                                                            if (var2_2 <= 0L) break block68;
                                                            if (v3 == null) break block69;
                                                            if (v0) {
                                                                return true;
                                                            }
                                                        }
                                                        v0 = this.Q.a();
                                                    }
                                                }
                                                v3 = var5_4;
                                            }
                                            if (var2_2 <= 0L) break block73;
                                            if (v3 == null) break block70;
                                            if (v0) {
                                                var6_5 = mv_.W;
                                                var7_6 = ((String[])var6_5).length;
                                                var8_8 = 0;
                                                while (var8_8 < var7_6) {
                                                    var9_9 = var6_5[var8_8];
                                                    v6 = var5_4;
                                                    if (var2_2 > 0L) {
                                                        if (v6 != null) {
                                                            try {
                                                                v0 = var4_3.contains((CharSequence)var9_9);
                                                                if (var5_4 == null) break block70;
                                                            }
                                                            catch (MatchException v7) {
                                                                throw v7;
                                                            }
                                                            catch (MatchException v8) {
                                                                throw v8;
                                                            }
                                                            if (v0) {
                                                                return true;
                                                            }
                                                            ++var8_8;
                                                        }
                                                        v6 = var5_4;
                                                    }
                                                    if (v6 != null) continue;
                                                }
                                            }
                                            v10 = this.S.a();
                                            if (var2_2 <= 0L) break block74;
                                            v0 = v10;
                                        }
                                        v3 = var5_4;
                                    }
                                    if (var2_2 < 0L) break block75;
                                    if (v3 == null) break block71;
                                    if (v0) {
                                        var6_5 = mv_.Y;
                                        var7_6 = ((String[])var6_5).length;
                                        var8_8 = 0;
                                        while (var8_8 < var7_6) {
                                            var9_9 = var6_5[var8_8];
                                            v11 = var5_4;
                                            if (var2_2 > 0L) {
                                                if (v11 != null) {
                                                    try {
                                                        v0 = var4_3.contains((CharSequence)var9_9);
                                                        if (var5_4 == null) break block71;
                                                    }
                                                    catch (MatchException v12) {
                                                        throw v12;
                                                    }
                                                    catch (MatchException v13) {
                                                        throw v13;
                                                    }
                                                    if (v0) {
                                                        return true;
                                                    }
                                                    ++var8_8;
                                                }
                                                v11 = var5_4;
                                            }
                                            if (v11 != null) continue;
                                        }
                                    }
                                    v15 = this;
                                    if (var2_2 < 0L) break block76;
                                    v10 = v15.R.a();
                                }
                                v0 = v10;
                            }
                            v3 = var5_4;
                        }
                        if (var2_2 <= 0L) break block77;
                        if (v3 == null) break block72;
                        if (v0) {
                            var6_5 = mv_.X;
                            var7_6 = ((String[])var6_5).length;
                            var8_8 = 0;
                            while (var8_8 < var7_6) {
                                var9_9 = var6_5[var8_8];
                                v16 = var5_4;
                                if (var2_2 > 0L) {
                                    if (v16 != null) {
                                        try {
                                            v0 = var4_3.contains((CharSequence)var9_9);
                                            if (var5_4 == null) break block72;
                                        }
                                        catch (MatchException v17) {
                                            throw v17;
                                        }
                                        catch (MatchException v18) {
                                            throw v18;
                                        }
                                        if (v0) {
                                            return true;
                                        }
                                        ++var8_8;
                                    }
                                    v16 = var5_4;
                                }
                                if (v16 != null) continue;
                            }
                        }
                        v20 = this.U.c(new Object[0]);
                        if (var2_2 <= 0L) break block78;
                        v0 = v20.isEmpty();
                    }
                    v3 = var5_4;
                }
                if (v3 == null) return v0;
                if (v0 != false) return false;
                v15 = this;
            }
            v20 = v15.U.c(new Object[0]);
        }
        var6_5 = v20.iterator();
        do {
            if (var6_5.hasNext() == false) return false;
            var7_7 = (String)var6_5.next();
            v0 = var4_3.contains(var7_7);
            v21 = var5_4;
            if (var2_2 <= 0L) { /* pseudo: GOTO lbl154 */ }
            if (v21 == null) return v0;
            try {
                v21 = var5_4;
lbl154:
                // 2 sources

                if (v21 == null) return v22;
            }
            catch (MatchException v23) {
                throw v23;
            }
            catch (MatchException v24) {
                throw v24;
            }
            if (!v0) continue;
            return true;
        } while (var5_4 != null);
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean d(Object[] objectArray) {
        CallSite callSite;
        int n;
        block14: {
            CallSite callSite2;
            block15: {
                String string = (String)objectArray[0];
                long l = (Long)objectArray[1];
                l = bb ^ l;
                int n10 = 0;
                char[] cArray = string.toCharArray();
                int n11 = cArray.length;
                int n12 = 0;
                callSite2 = StringDecryptor.a("r", (long)-7716439515031873850L, (long)l);
                while (n12 < n11) {
                    char c = cArray[n12];
                    CallSite callSite3 = callSite2;
                    if (l >= 0L) {
                        if (callSite3 != null) {
                            try {
                                n = Character.isDigit(c);
                                callSite = callSite2;
                                if (l < 0L) break block14;
                                if (callSite == null) break block15;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (n != 0) {
                                ++n10;
                            }
                            ++n12;
                        }
                        callSite3 = callSite2;
                    }
                    if (callSite3 != null) continue;
                }
                if (l <= 0L) return 0 != 0;
                n = n10;
            }
            callSite = callSite2;
        }
        if (callSite == null) return n != 0;
        try {
            if (n < mv_.x.M.a(new Object[0])) return 0 != 0;
            return 1 != 0;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    @Override
    // removed duplicate method

    private static /* synthetic */ boolean lambda$onPacket$1(String string, String string2) {
        return string2.equalsIgnoreCase(string);
    }

    private static /* synthetic */ boolean lambda$onPacket$0(String string, String string2) {
        return string2.equalsIgnoreCase(string);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        bb = 101126716059026L;
        long l = bb ^ 0x7CA85325524BL;
        fb = new HashMap(13);
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 7907349364642274928L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                mb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new mv_();
                V = Pattern.compile("^[a@][s\\$][s\\$]$|[a@][s\\$][s\\$]h[o0][l1][e3][s\\$]?|b[a@][s\\$][t\\+][a@]rd|b[e3][a@][s\\$][t\\+][i1][a@]?[l1]([i1][t\\+]y)?|b[e3][a@][s\\$][t\\+][i1][l1][i1][t\\+]y|b[e3][s\\$][t\\+][i1][a@][l1]([i1][t\\+]y)?|b[i1][t\\+]ch[s\\$]?|b[i1][t\\+]ch[e3]r[s\\$]?|b[i1][t\\+]ch[e3][s\\$]|b[i1][t\\+]ch[i1]ng?|b[l1][o0]wj[o0]b[s\\$]?|c[l1][i1][t\\+]|^(c|k|ck|q)[o0](c|k|ck|q)[s\\$]?$|(c|k|ck|q)[o0](c|k|ck|q)[s\\$]u|(c|k|ck|q)[o0](c|k|ck|q)[s\\$]u(c|k|ck|q)[e3]d|(c|k|ck|q)[o0](c|k|ck|q)[s\\$]u(c|k|ck|q)[e3]r|(c|k|ck|q)[o0](c|k|ck|q)[s\\$]u(c|k|ck|q)[i1]ng|(c|k|ck|q)[o0](c|k|ck|q)[s\\$]u(c|k|ck|q)[s\\$]|^cum[s\\$]?$|cumm??[e3]r|cumm?[i1]ngcock|(c|k|ck|q)um[s\\$]h[o0][t\\+]|(c|k|ck|q)un[i1][l1][i1]ngu[s\\$]|(c|k|ck|q)un[i1][l1][l1][i1]ngu[s\\$]|(c|k|ck|q)unn[i1][l1][i1]ngu[s\\$]|(c|k|ck|q)un[t\\+][s\\$]?|(c|k|ck|q)un[t\\+][l1][i1](c|k|ck|q)|(c|k|ck|q)un[t\\+][l1][i1](c|k|ck|q)[e3]r|(c|k|ck|q)un[t\\+][l1][i1](c|k|ck|q)[i1]ng|cyb[e3]r(ph|f)u(c|k|ck|q)|d[a@]mn|d[i1]ck|d[i1][l1]d[o0]|d[i1][l1]d[o0][s\\$]|d[i1]n(c|k|ck|q)|d[i1]n(c|k|ck|q)[s\\$]|[e3]j[a@]cu[l1]|(ph|f)[a@]g[s\\$]?|(ph|f)[a@]gg[i1]ng|(ph|f)[a@]gg?[o0][t\\+][s\\$]?|(ph|f)[a@]gg[s\\$]|(ph|f)[e3][l1][l1]?[a@][t\\+][i1][o0]|(ph|f)u(c|k|ck|q)|(ph|f)u(c|k|ck|q)[s\\$]?|g[a@]ngb[a@]ng[s\\$]?|g[a@]ngb[a@]ng[e3]d|g[a@]y|h[o0]m?m[o0]|h[o0]rny|j[a@](c|k|ck|q)\\-?[o0](ph|f)(ph|f)?|j[e3]rk\\-?[o0](ph|f)(ph|f)?|j[i1][s\\$z][s\\$z]?m?|[ck][o0]ndum[s\\$]?|mast(e|ur)b(8|ait|ate)|n+[i1]+[gq]+[e3]*r+[s\\$]*|n+[i1]+[gq]+[gq]+[a@]+[s\\$]*|[o0]rg[a@][s\\$][i1]m[s\\$]?|[o0]rg[a@][s\\$]m[s\\$]?|p[e3]nn?[i1][s\\$]|p[i1][s\\$][s\\$]|p[i1][s\\$][s\\$][o0](ph|f)(ph|f)|p[o0]rn|p[o0]rn[o0][s\\$]?|p[o0]rn[o0]gr[a@]phy|pr[i1]ck[s\\$]?|pu[s\\$][s\\$][i1][e3][s\\$]|pu[s\\$][s\\$]y[s\\$]?|[s\\$][e3]x|[s\\$]h[i1][t\\+][s\\$]?|[s\\$][l1]u[t\\+][s\\$]?|[s\\$]mu[t\\+][s\\$]?|[s\\$]punk[s\\$]?|[t\\+]w[a@][t\\+][s\\$]?", 2);
                long cfr_ignored_0 = 0x7D101FA7173D4916L ^ l;
                W = new String[]{"discord.gg"};
                X = new String[]{"http", ".com", ".ru", ".net", ".in", ".ir", ".au", ".uk", ".de", ".br", ".xyz", ".org", ".co", ".cc", ".me", ".tk", ".us", ".bar", ".gq", ".nl", ".space"};
                Y = new String[]{"Looking for new anarchy servers?", "I just walked", "I just flew", "I just placed", "I just ate", "I just healed", "I just took", "I just spotted", "I walked", "I flew", "I placed", "I ate", "I healed", "I took", "I gained", "I mined", "I lost", "I moved"};
                Z = new String[]{" can't count to 10", "'s parents pay people to play with them", " still dies to lava at spawn", " thinks bedrock is rare ore", " once tried to use obsidian to make tools", " built a dirt shack 5k out and called it a base", " thinks spawn coords are a secret", " eats spider eyes as a food source", " begs for gear everyday", " still wets the bed", " got lost on the highway at 1k", " thought the world border was a plugin", " once drowned in a 2-block deep river", " thinks crystals are just decoration", " tried to ender pearl through the roof, and died", " keeps getting killed by their own crystals", " calls elytra 'wingy things'", " thought the Nether roof was fake", " made a secret base under spawn", " logs out every time they hear a totem sound", " once tried to craft a nether star", " once bed trapped themselves", " thought water buckets worked in the Nether", " once lost all their stash to a creeper", " brags about walking to 200k like it\u2019s far", " thinks Fit owns the server"};
                ab = Pattern.compile("^(?:<[0-9]{2}:[0-9]{2}>\\s)?<(.*?)>.*");
                ac = Pattern.compile("^(?:<[0-9]{2}:[0-9]{2}>\\s)?<(.+?)>\\s(.+)");
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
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

