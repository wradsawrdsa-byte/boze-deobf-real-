/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.cW;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.gT;
import dev.boze.client.gg_;
import dev.boze.client.gr_;
import dev.boze.client.pm_;
import dev.boze.client.rI;
import dev.boze.client.tl_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.game.ClientboundMoveVehiclePacket;

public class ny_
extends Module {
    public static final ny_ x;
    private final ModeOption y;
    public final FloatOption z;
    public final FloatOption A;
    public final FloatOption B;
    public final rI C;
    public final BooleanOption D;
    public final BooleanOption E;
    public final BooleanOption F;
    public final BooleanOption G;
    public final BooleanOption H;
    public final BooleanOption I;
    public final IntOption J;
    public final DoubleOption K;
    public final DoubleOption L;
    public final rI M;
    public final DoubleOption N;
    public final IntOption O;
    public final BooleanOption P;
    public final BooleanOption Q;
    public final BooleanOption R;
    public final IntOption S;
    public final BooleanOption T;
    public final IntOption U;
    public final IntOption V;
    public final DoubleOption W;
    public final DoubleOption X;
    public final BooleanOption Y;
    private static final long Z;
    private static final Map cb;

    public ny_() {
        long l;
        long l10 = l = Z ^ 0x66C0D7885C03L;
        long l11 = l10 ^ 0x5F572AB7FA9FL;
        long l12 = l10 ^ 0x7347B3855D3FL;
        long l13 = l10 ^ 0x40C75A0F966CL;
        long l14 = l10 ^ 0x74B06131A189L;
        long l15 = l10 ^ 0x404D0EE562D3L;
        long l16 = l10 ^ 0x282783C4D7CL;
        long l17 = l10 ^ 0x29B0A0C24C71L;
        int n = (int)(l17 >>> 32);
        int n10 = (int)(l17 << 32 >>> 48);
        int n11 = (int)(l17 << 48 >>> 48);
        super("BoatFly", "Fly with boats\nFor Grim mode:\n 1. Logout inside boat\n 2. Turn on module\n 3. Log back in\n 4. Turn off module before leaving boat\n", ModuleCategory.Movement, l16);
        this.y = new ModeOption("Mode", cW.NCP, "The mode to use\n - Grim: Grim BoatFly for 2b2t\n - NCP: 1.12.2 NCP BoatFly - may work on some servers\n");
        this.z = new FloatOption("Speed", 1.0f, 0.1f, 50.0f, 0.1f, "Speed", () -> {
            boolean bl;
            long l = Z ^ 0x766D3074A568L;
            try {
                bl = this.y.a() == cW.NCP;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.A = new FloatOption("UpSpeed", 0.5f, 0.0f, 10.0f, 0.1f, "Upwards speed", () -> {
            boolean bl;
            long l = Z ^ 0x79FBBA3E0D6EL;
            try {
                bl = this.y.a() == cW.NCP;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.B = new FloatOption("DownSpeed", 1.0f, 0.0f, 10.0f, 0.1f, "Downwards speed", () -> {
            boolean bl;
            long l = Z ^ 0x1FDE809212B6L;
            try {
                bl = this.y.a() == cW.NCP;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.C = new rI("Down", tl_.b(new Object[]{341}), "Key to go down");
        this.D = new BooleanOption("Sync", true, "Sync with server position", () -> {
            boolean bl;
            long l = Z ^ 0x19D92CDF0D9BL;
            try {
                bl = this.y.a() == cW.NCP;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.E = new BooleanOption("Hover", true, "Hover", () -> {
            boolean bl;
            long l = Z ^ 0x59BDDF126705L;
            try {
                bl = this.y.a() == cW.NCP;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.F = new BooleanOption("Vanilla", false, "Vanilla BoatFly\nBypass will still send non-vanilla packets\nThis controls non-bypass related mechanics\n", () -> {
            boolean bl;
            long l = Z ^ 0x4DE2AFEFEA4AL;
            try {
                bl = this.y.a() == cW.NCP;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.G = new BooleanOption("Bypass", true, "Try bypass boat fly patch", () -> {
            boolean bl;
            long l = Z ^ 0x6FEA28C790A3L;
            try {
                bl = this.y.a() == cW.NCP;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.H = new BooleanOption("Strong", false, "Strong", l14, () -> {
            boolean bl;
            long l = Z ^ 0x4F8B4C94EB98L;
            try {
                bl = this.y.a() == cW.NCP;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.G);
        this.I = new BooleanOption("Semi", true, "Semi", l14, () -> {
            boolean bl;
            long l = Z ^ 0x1A4769B78957L;
            try {
                bl = this.y.a() == cW.NCP;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.G);
        this.J = new IntOption("MaxFrequency", 21, 1, 21, 1, "Max setback frequency", () -> {
            boolean bl;
            long l = Z ^ 0x61C41BA955AEL;
            try {
                bl = this.y.a() == cW.NCP;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.K = new DoubleOption("HorizSpeed", 1.0, 0.01, 1.0, 0.01, "Horizontal speed factor", () -> {
            boolean bl;
            long l = Z ^ 0x4EE7622D6B31L;
            try {
                bl = this.y.a() == cW.Grim;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.L = new DoubleOption("VerticalSpeed", 1.0, 0.01, 1.0, 0.01, "Vertical speed factor", () -> {
            boolean bl;
            long l = Z ^ 0x795315FEC2CBL;
            try {
                bl = this.y.a() == cW.Grim;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.M = new rI("SlowDown", tl_.b(new Object[]{342}), "Key to slow down", () -> {
            boolean bl;
            long l = Z ^ 0x1A22F9C8BDAFL;
            try {
                bl = this.y.a() == cW.Grim;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.N = new DoubleOption("Factor", 0.95, 0.01, 1.0, 0.01, "Slow down factor", () -> {
            boolean bl;
            long l = Z ^ 0x69DE2958B122L;
            try {
                bl = this.y.a() == cW.Grim;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.M, l12);
        this.O = new IntOption("SyncInterval", 10, 1, 100, 1, "Sync interval\nIf you get kicked, try lowering this\nIt's ping-dependent\n", () -> {
            boolean bl;
            long l = Z ^ 0x66399A9E924AL;
            try {
                bl = this.y.a() == cW.Grim;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.P = new BooleanOption("RayCast", true, "RayCast to prevent teleporting into blocks or nether roof", () -> {
            boolean bl;
            long l = Z ^ 0x35E258B1A3A9L;
            try {
                bl = this.y.a() == cW.Grim;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.Q = new BooleanOption("AutoPilot", false, "Automatically path-finds and avoids obstacles\nExperimental feature\nUse at y=121 for best results\n", () -> {
            boolean bl;
            long l = Z ^ 0xD023F09CD32L;
            try {
                bl = this.y.a() == cW.Grim;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.R = new BooleanOption("LockOn", false, l13, "Lock onto initial direction when enabled", (Option)this.Q);
        this.S = new IntOption("MaxBlocks", 5, 1, 20, 1, "Max blocks to steer off course for lock on", this.R::a, this.Q, l11);
        this.T = new BooleanOption("AllowDiagonal", false, l13, "Allow diagonal movement\nReduces consistency\nNeeded for diagonal highways\n", (Option)this.Q);
        this.U = new IntOption(n, (short)n10, "TicksAhead", 10, (char)n11, 5, 15, 1, "How many fly ticks ahead to pathfind", this.Q);
        this.V = new IntOption(n, (short)n10, "MaxFails", 10, (char)n11, 1, 20, 1, "Max pathfinding fails before autopilot is disabled", this.Q);
        this.W = new DoubleOption("RetryDelay", 5.0, 0.1, 20.0, 0.1, "Delay in seconds before retrying pathfinding on fail\nIf too many mobs are in the way to avoid\nThis helps wait long enough for them to move\n", l15, this.Q);
        this.X = new DoubleOption("BoxExpand", 0.0, 0.0, 1.0, 0.1, "Boat hitbox expand factor\nIncrease if you get stuck around mobs\n", l15, this.Q);
        this.Y = new BooleanOption("Cache", false, l13, "Cache pathfinding data for future pathfinding\nReduces CPU usage\nWill break if mobs move in the way after caching\nNot recommended for highways\n", (Option)this.Q);
        this.Q.f(new Object[]{bl -> {
            long l;
            long l10 = l = Z ^ 0x51D8BD531FA9L;
            long l11 = l10 ^ 0x4C49AFAF905CL;
            long l12 = l10 ^ 0x267CA976AD6BL;
            Object[] objectArray = new Object[2];
            objectArray[1] = this;
            objectArray[0] = l11;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l12;
            ((pm_)cW.Grim.a(objectArray)).i(objectArray2);
        }});
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x3F9C818BA090L;
        long l12 = l10 ^ 0x2B0E7934ECD7L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = this;
        objectArray2[0] = l11;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l12;
        StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)((Object)((cW)this.y.a())), (Object)objectArray2, (long)-303318935162071532L, (long)l), (Object)objectArray3, (long)-385171190993610354L, (long)l);
    }

    @Override
    public void l() {
        long l;
        long l10 = l = Z ^ 0x6704D87FD133L;
        long l11 = l10 ^ 0x7A95CA835EC6L;
        long l12 = l10 ^ 0xEC32064F18BL;
        Object[] objectArray = new Object[2];
        objectArray[1] = this;
        objectArray[0] = l11;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        ((cW)this.y.a()).a(objectArray).b(objectArray2);
    }

    @EventHandler
    private void a(fW fW2) {
        long l;
        long l10 = l = Z ^ 0x166DED3CD06BL;
        long l11 = l10 ^ 0x38140665498L;
        long l12 = l10 ^ 0xBFCFFC05F9EL;
        Object[] objectArray = new Object[2];
        objectArray[1] = this;
        objectArray[0] = l12;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = fW2;
        objectArray2[0] = l11;
        ((cW)this.y.a()).a(objectArray).d(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean a(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l10;
        block5: {
            l10 = (Long)objectArray[0];
            l = (l10 = Z ^ l10) ^ 0x4D4F2AE4818FL;
            CallSite callSite2 = StringDecryptor.a("r", (long)-2642656314992565499L, (long)l10);
            callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-2857913851083755061L, (long)l10);
            if (callSite2 != false) return (boolean)callSite;
            if (callSite != false) break block5;
            return false;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = this;
        objectArray2[0] = l;
        callSite = StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)((Object)((cW)this.y.a())), (Object)objectArray2, (long)-2678208175321319669L, (long)l10), (Object)new Object[0], (long)-2504363425324066092L, (long)l10);
        return (boolean)callSite;
    }

    @EventHandler
    private void a(gr_ gr_2) {
        long l;
        long l10 = l = Z ^ 0x417D2F34F748L;
        long l11 = l10 ^ 0x713AA9EC58C5L;
        long l12 = l10 ^ 0x5CEC3DC878BDL;
        Object[] objectArray = new Object[2];
        objectArray[1] = this;
        objectArray[0] = l12;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = gr_2;
        objectArray2[0] = l11;
        ((cW)this.y.a()).a(objectArray).f(objectArray2);
    }

    @EventHandler
    private void a(gg_ gg_2) {
        long l;
        long l10 = l = Z ^ 0x4F13CD00CE4DL;
        long l11 = l10 ^ 0x5282DFFC41B8L;
        long l12 = l10 ^ 0x5F7C333D772DL;
        Object[] objectArray = new Object[2];
        objectArray[1] = this;
        objectArray[0] = l11;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l12;
        objectArray2[0] = gg_2;
        ((cW)this.y.a()).a(objectArray).e(objectArray2);
    }

    @EventHandler
    private void a(fV fV2) {
        long l;
        long l10 = l = Z ^ 0x4A56A9370EA4L;
        long l11 = l10 ^ 0x350A553571DL;
        long l12 = l10 ^ 0x57C7BBCB8151L;
        Object[] objectArray = new Object[2];
        objectArray[1] = this;
        objectArray[0] = l12;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = fV2;
        objectArray2[0] = l11;
        ((cW)this.y.a()).a(objectArray).c(objectArray2);
    }

    @EventHandler
    private void a(gT gT2) {
        long l = Z ^ 0x655B6D424C8DL;
        long l10 = l ^ 0x78CA7FBEC378L;
        Object[] objectArray = new Object[2];
        objectArray[1] = this;
        objectArray[0] = l10;
        ((cW)this.y.a()).a(objectArray).g(new Object[]{gT2});
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean b(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l10;
        long l11;
        block5: {
            l11 = (Long)objectArray[0];
            long l12 = l11 = Z ^ l11;
            l10 = l12 ^ 0x51A6457CBFD2L;
            l = l12 ^ 0x44941BBF1576L;
            CallSite callSite2 = StringDecryptor.a("r", (long)-1941479165140869800L, (long)l11);
            callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-1870196058699346026L, (long)l11);
            if (callSite2 != false) return (boolean)callSite;
            if (callSite != false) break block5;
            return false;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = this;
        objectArray2[0] = l10;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        callSite = StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)((Object)((cW)this.y.a())), (Object)objectArray2, (long)-1979319718851065514L, (long)l11), (Object)objectArray3, (long)-1949682188599767694L, (long)l11);
        return (boolean)callSite;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean c(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l10;
        ClientboundMoveVehiclePacket clientboundMoveVehiclePacket;
        long l11;
        block5: {
            l11 = (Long)objectArray[0];
            clientboundMoveVehiclePacket = (ClientboundMoveVehiclePacket)objectArray[1];
            long l12 = l11 = Z ^ l11;
            l10 = l12 ^ 0x3A5B0AF9C88L;
            l = l12 ^ 0x5AF29A4210AFL;
            CallSite callSite2 = StringDecryptor.a("r", (long)5474638798202322253L, (long)l11);
            callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)5293613864101699819L, (long)l11);
            if (callSite2 == false) return (boolean)callSite;
            if (callSite != false) break block5;
            return false;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = this;
        objectArray2[0] = l;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l10;
        objectArray3[0] = clientboundMoveVehiclePacket;
        callSite = StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)((Object)((cW)this.y.a())), (Object)objectArray2, (long)5473281364583933483L, (long)l11), (Object)objectArray3, (long)5305809553337744994L, (long)l11);
        return (boolean)callSite;
    }

    static {
        Z = 21466197250227L;
        cb = new HashMap(13);
        x = new ny_();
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

