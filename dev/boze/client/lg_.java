/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Boze;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.fW;
import dev.boze.client.lC;
import dev.boze.client.lc_;
import dev.boze.client.sP;
import dev.boze.client.v__;
import dev.boze.client.ve_;
import dev.boze.client.w_;
import dev.boze.client.x_;
import dev.boze.client.y_;
import dev.boze.client.z_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lg_
extends Module {
    public static final lg_ x;
    public final ModeOption y;
    private final IntOption z;
    public final BooleanOption A;
    private final ModeOption B;
    private final ModeOption C;
    public final BooleanOption D;
    public final BooleanOption E;
    public final BooleanOption F;
    public final IntOption G;
    public final BooleanOption H;
    public final BooleanOption I;
    public final BooleanOption J;
    public final BooleanOption K;
    public final BooleanOption L;
    public final BooleanOption M;
    public final ModeOption N;
    public final BooleanOption O;
    public final BooleanOption P;
    public final IntOption Q;
    public final FloatOption R;
    public final BooleanOption S;
    public final BooleanOption T;
    public static boolean U;
    public static int V;
    private int W;
    private long X;
    private static final long Y;
    private static final Map bb;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = Y ^ l;
        long l11 = l10 ^ 0x3130790DC702L;
        long l12 = l10 ^ 0x44109C063D89L;
        CallSite callSite = StringDecryptor.a("r", (long)-2027310655228294771L, (long)l);
        Object object = this.A.a();
        if (callSite == null) {
            try {
                if (!object) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l11;
            object = StringDecryptor.a("\u00fd", (Object)lC.x, (Object)objectArray2, (long)-2055203679312596639L, (long)l);
        }
        CallSite callSite2 = callSite;
        if (l > 0L) {
            if (callSite2 == null) {
                try {
                    if (object) return false;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l12;
                object = StringDecryptor.a("r", (Object)objectArray3, (long)-2041534289484873662L, (long)l);
            }
            callSite2 = callSite;
        }
        if (callSite2 != null) return object;
        if (object) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = Y ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)53745162309217006L, (long)l);
        Enum enum_ = this.B.a();
        y_ y_2 = y_.Auto;
        if (callSite == null) {
            block24: {
                ServerData serverData;
                block25: {
                    try {
                        if (enum_ != y_2) break block24;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    serverData = lg_.l.getCurrentServer();
                    if (l < 0L) break block25;
                    if (serverData == null) return false;
                    serverData = lg_.l.getCurrentServer();
                }
                String string = serverData.ip;
                if (l > 0L) {
                    try {
                        if (string == null) return false;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    string = lg_.l.getCurrentServer().ip;
                }
                try {
                    if (!string.contains("<UNRESOLVED_ZKM_STRING:dev/boze/client/lg_.b>")) return false;
                    return true;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
            }
            enum_ = this.B.a();
            y_2 = y_.V3;
        }
        if (enum_ != y_2) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean c() {
        long l;
        long l10 = l = Y ^ 0x3E0264F3074BL;
        long l11 = l10 ^ 0x4FAAF4C50299L;
        long l12 = l10 ^ 0x48AB33EB5651L;
        int[] nArray = v__.b();
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        if (lc_.x.b(objectArray)) return false;
        Enum enum_ = this.C.a();
        x_ x_2 = x_.On;
        if (enum_ != x_2) return false;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        Object object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5298680319778290990L, (long)l);
        return object;
    }

    private lg_() {
        long l = Y ^ 0x2B912EA67128L;
        long l10 = l ^ 0x702F346807FFL;
        super("AntiCheat", "Global Anti-Cheat related options for non-ghost mode\nAdvanced options, only change if you know what you're doing\n", ModuleCategory.Combat, l10);
        this.y = new ModeOption("Limit", z_.Strict, "Respect spigot (paper)'s interaction limit\nSpigot/paper is used by almost every non-vanilla server\n - Off: Disable limit (not recommended)\n - Strict: Default interactions limit\n - Strong: One extra interaction, but might not work on all servers\n");
        this.z = new IntOption("Threshold", 300, 50, 500, 10, "Spigot threshold to assume\n300 is default in it's config\n", () -> {
            long l = Y ^ 0x41C389FE7F0FL;
            boolean bl = this.y.a() != z_.Off;
            return bl;
        });
        this.A = new BooleanOption("SilentProtocol", false, "Grim silent rotations for 1.20\nOnly works with ViaFabric to 1.20.x\nWon't work on 1.21+\n");
        this.B = new ModeOption("GrimVer", y_.Auto, "Grim version to assume for Grim mode\n - V2: Grim V2\n - V3: Grim V3\n - Auto: Assume V3 on 2b2t.org, V2 elsewhere\n");
        this.C = new ModeOption("GrimV3MineFix", x_.Off, "Grim V3 mining fix - lets you AutoMine after vanilla mining\nNot needed on 2b2t, may be needed on other GrimV3 servers\n - Off: No fix, vanilla mining will break AutoMine\n - On: Always fix vanilla mining\n - Auto: Use GrimVer to determine if fix is needed\n");
        this.D = new BooleanOption("RayCastFix", false, "=When rotating, modify cross-hair ray casts\nMake them use server rotation, not client rotation\nBlockHighlight is highly recommended if this is on\n");
        this.E = new BooleanOption("SensFix", false, "=Vanilla rotations depend on mouse sensitivity\nThis will adjust Boze rotations to match\nMost anarchy servers don't check for this\n");
        this.F = new BooleanOption("StaticFix", false, "=In some edge-cases, Boze rotations may get de-synced\nOnly happens when rotating to same yaw/pitch for a while\nThis will prevent that from happening\nIt will slightly adjust your rotation to avoid de-sync\n");
        this.G = new IntOption("HoldRotations", 0, 0, 20, 1, "=Most modules normally rotate for 1 tick\nThis will hold that rotation for this many ticks after\n");
        this.H = new BooleanOption("AirplaceBypass", false, "Use the offhand swap AirPlace bypass for all air placements\nApplies to the AirPlace module and every module that air places\nOff: vanilla AirPlace everywhere, including Grim mode\n");
        this.I = new BooleanOption("PlaceOnGhost", true, "=Place on ghost blocks\nThis will place on blocks before they're confirmed\n");
        this.J = new BooleanOption("StrictMultiTask", false, "=When MultiTask is off in modules, they pause while eating\nWith this on, they'll also pause while breaking blocks\n");
        this.K = new BooleanOption("SilentSync", true, "=Sync selected slot after Boze silent swap\nThis isn't required, as Vanilla syncs if un-synced on action\nHowever, turning this off breaks MultiTask where it's allowed\n");
        this.L = new BooleanOption("KickDisconnect", false, "=Makes server kick you when you press disconnect\nPrevents logout de-sync\n");
        this.M = new BooleanOption("StrictInventory", false, "Strict Inventory option for inventory-affecting modules\nThis is not needed on most servers\nIf you get stuck after modules move around items in inventory, enable\n");
        this.N = new ModeOption("FastClick", w_.Off, "Rate-limit inventory clicks for alt swap\n - Off: No rate limiting\n - Budget: NCP FastClick budget tracking (ActionFrequency)\n - Strict: Hard limit of 1 click per tick\n");
        this.O = new BooleanOption("AltSilent", false, "Makes alt swap use raw packets (no local inventory change)\nAllows eating/using items while swapped on servers with MultiTask enabled\nRequires MultiTask to be enabled in the modules swapping\nMay flag/kick on servers with strict inventory checks\n");
        this.P = new BooleanOption("AltSwapCompat", false, "Use PICKUP clicks instead of SWAP for alt swap\nMay fix alt swap issues on older protocol versions\n", sP::a);
        this.Q = new IntOption("AltSwapStack", 3, 1, 5, 1, "Max alt swap stack height\nHigher values allow more concurrent swap operations\nLower values are safer but may reject swaps\n");
        this.R = new FloatOption("MineDuration", 1.0f, 0.5f, 1.1f, 0.05f, "Duration to assume for predicting mining");
        this.S = new BooleanOption("AssumeDouble", false, "Assume enemies are double mining\nBreakHighlight will show last 2 blocks per player\nSmart HeadBlock will trigger on either block\n");
        this.T = new BooleanOption("PhysicsTimer", false, "When Timer is active, only speed up physics/movement\nEating, mining, interactions, rotations, and packets\nwill run at normal speed. Only movement ticks faster.\n");
        this.X = -1L;
        this.h(new Object[0]);
        this.p = false;
        Boze.d.subscribe(this);
    }

    @Override
    public boolean n(Object[] objectArray) {
        ((Boolean)objectArray[0]).booleanValue();
        ((Long)objectArray[1]).longValue();
        return false;
    }

    @EventHandler
    public void a(fW fW2) {
        long l;
        long l10 = l = Y ^ 0x16A5EEBAE90EL;
        long l11 = l10 ^ 0x4262802C488AL;
        long l12 = l10 ^ 0x600CB9A2B814L;
        int[] nArray = v__.b();
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        boolean bl = lc_.x.b(objectArray);
        if (!bl) {
            return;
        }
        Packet packet = fW2.c;
        Packet packet2 = packet;
        ServerboundPlayerActionPacket serverboundPlayerActionPacket = (ServerboundPlayerActionPacket)packet2;
        ServerboundPlayerActionPacket serverboundPlayerActionPacket2 = serverboundPlayerActionPacket;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = serverboundPlayerActionPacket2.getPos();
        objectArray2[0] = l11;
        boolean bl2 = ve_.a(objectArray2);
        if (bl2) {
            return;
        }
        if (serverboundPlayerActionPacket.getAction() == ServerboundPlayerActionPacket.Action.START_DESTROY_BLOCK) {
            fW2.a(new Object[0]);
            U = true;
            lg_.l.player.connection.send(new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.STOP_DESTROY_BLOCK, serverboundPlayerActionPacket.getPos(), serverboundPlayerActionPacket.getDirection()));
            lg_.l.player.connection.send(new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.START_DESTROY_BLOCK, serverboundPlayerActionPacket.getPos(), serverboundPlayerActionPacket.getDirection()));
            lg_.l.player.connection.send(new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.ABORT_DESTROY_BLOCK, serverboundPlayerActionPacket.getPos(), serverboundPlayerActionPacket.getDirection()));
            U = false;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        boolean bl = (Boolean)objectArray[1];
        l = Y ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)5878794510344813509L, (long)l);
        boolean bl2 = bl;
        if (callSite == null) {
            try {
                if (!bl2) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl2 = lg_.x.H.a();
        }
        if (callSite != null) return bl2;
        if (!bl2) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean d(Object[] objectArray) {
        lg_ lg_2;
        long l;
        long l10;
        block5: {
            block6: {
                l10 = (Long)objectArray[0];
                l = (l10 = Y ^ l10) ^ 0x3215CE164297L;
                CallSite callSite = StringDecryptor.a("r", (long)-6094327666695241412L, (long)l10);
                lg_2 = x;
                if (callSite != null) break block5;
                if (lg_2.y.a() != z_.Off) break block6;
                return false;
            }
            lg_2 = x;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = 1;
        objectArray2[0] = l;
        return (boolean)StringDecryptor.a("\u00fd", (Object)lg_2, (Object)objectArray2, (long)-6168640022598646775L, (long)l10);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean e(Object[] objectArray) {
        lg_ lg_2;
        long l;
        long l10;
        block5: {
            block6: {
                l10 = (Long)objectArray[0];
                l = (l10 = Y ^ l10) ^ 0x549A7E6F7F2DL;
                CallSite callSite = StringDecryptor.a("r", (long)-7577588084088062842L, (long)l10);
                lg_2 = x;
                if (callSite != null) break block5;
                if (lg_2.y.a() != z_.Off) break block6;
                return false;
            }
            lg_2 = x;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = 2;
        objectArray2[0] = l;
        return (boolean)StringDecryptor.a("\u00fd", (Object)lg_2, (Object)objectArray2, (long)-7503295931979581005L, (long)l10);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean f(Object[] objectArray) {
        long l;
        long l10;
        block16: {
            block15: {
                l10 = (Long)objectArray[0];
                l = (l10 = Y ^ l10) ^ 0x402E4464A9E3L;
                CallSite callSite = StringDecryptor.a("r", (long)6553527401132224674L, (long)l10);
                int n = V;
                if (callSite != null) return n != 0;
                if (n != 2) break block15;
                return 1 != 0;
            }
            lg_ lg_2 = x;
            if (lg_2.y.a() != z_.Off) break block16;
            return true;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        CallSite callSite = StringDecryptor.a("\u00fd", (Object)x, (Object)objectArray2, (long)6590809083948909911L, (long)l10);
        int n = V;
        if (n != 1) return (boolean)callSite;
        return true;
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(Object[] objectArray) {
        long l;
        block18: {
            long l10 = (Long)objectArray[0];
            int n = (Integer)objectArray[1];
            long l11 = (l10 = Y ^ l10) ^ 0x3DF16C6857DDL;
            long l12 = System.currentTimeMillis();
            CallSite callSite = StringDecryptor.a("r", (long)6836612849874793648L, (long)l10);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l11;
            CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)6636041994541355873L, (long)l10);
            long l13 = this.X - 0L;
            l = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
            if (callSite == null) {
                try {
                    if (l == false) break block18;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                long l14 = l12 - this.X - (long)this.z.a(new Object[0]).intValue();
                l = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
            }
            CallSite callSite3 = callSite;
            if (l10 > 0L) {
                if (callSite3 == null) {
                    try {
                        if (l >= 0) break block18;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    l = this.W + n;
                }
                callSite3 = callSite;
            }
            if (callSite3 != null) return (boolean)l;
            try {
                if (l < callSite2) break block18;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            l = 1;
            return (boolean)l;
        }
        l = 0;
        return (boolean)l;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean h(Object[] objectArray) {
        long l;
        block34: {
            long l10;
            long l11;
            block33: {
                CallSite callSite;
                CallSite callSite2;
                block31: {
                    block32: {
                        long l12 = (Long)objectArray[0];
                        long l13 = (l12 = Y ^ l12) ^ 0x18FF5D974D37L;
                        l11 = System.currentTimeMillis();
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l13;
                        CallSite callSite3 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)5115473479554648459L, (long)l12);
                        callSite2 = StringDecryptor.a("r", (long)4902909420089339482L, (long)l12);
                        long l14 = this.X - 0L;
                        l10 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
                        if (callSite2 == null) {
                            long l15;
                            block30: {
                                try {
                                    if (l10 == false) break block30;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                long l16 = l11 - this.X - (long)this.z.a(new Object[0]).intValue();
                                long l17 = l16 == 0L ? 0 : (l16 < 0L ? -1 : 1);
                                if (l17 >= 0) break block30;
                                int n = this.W;
                                l10 = n;
                                this.W = n + 1;
                                callSite = callSite2;
                                if (l12 <= 0L) break block31;
                                if (callSite != null) break block32;
                                if (l10 >= callSite3) {
                                    return false;
                                }
                            }
                            l10 = (l15 = this.X - 0L) == 0L ? 0 : (l15 < 0L ? -1 : 1);
                        }
                    }
                    callSite = callSite2;
                }
                if (callSite != null) return (boolean)l10;
                try {
                    if (l10 == false) break block33;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                long l18 = l11 - this.X - (long)this.z.a(new Object[0]).intValue();
                l = l18 == 0L ? 0 : (l18 < 0L ? -1 : 1);
                if (callSite2 != null) return (boolean)l;
                if (l < 0) break block34;
            }
            this.X = l11;
            this.W = 0;
            l10 = 1;
            return (boolean)l10;
        }
        l = 1;
        return (boolean)l;
    }

    static {
        Y = 48899418339099L;
        bb = new HashMap(13);
        x = new lg_();
        U = false;
        V = 0;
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

