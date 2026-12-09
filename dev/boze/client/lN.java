/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.dR;
import dev.boze.client.dv_;
import dev.boze.client.fV;
import dev.boze.client.g1;
import dev.boze.client.gr_;
import dev.boze.client.kf_;
import dev.boze.client.r1;
import dev.boze.client.un_;
import dev.boze.client.uq_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.network.protocol.game.ServerboundChatCommandPacket;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lN
extends Module {
    public static final lN x;
    public final BooleanOption y;
    private final Timer z;
    private boolean A;
    private BlockPos B;
    private static final long C;
    private static final Map F;

    private lN() {
        long l = C ^ 0x56EAC1C588D3L;
        long l10 = l ^ 0x7FA1C447E2D0L;
        super("PingBypass", "Toggles ZenithProxy PingBypass addon\nBreaks the crystals AutoCrystal places, with zero server latency\nRequires you to be connected to a Boze+Zenith proxy\n", ModuleCategory.Combat, l10);
        this.y = new BooleanOption("Visible", false, "Show PingBypass in GUI");
        this.z = new Timer();
        this.A = false;
        this.B = null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x6DC56EF633CEL;
        long l12 = l10 ^ 0x3D997572FDFCL;
        long l13 = l10 ^ 0x1177FF9F5BDL;
        CallSite callSite = StringDecryptor.a("r", (long)-420752907446079221L, (long)l);
        if (callSite == null) {
            block6: {
                try {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l11;
                    if (r1.a(objectArray2)) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l12;
                objectArray3[0] = false;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-407551864203720644L, (long)l);
                return;
            }
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = l13;
            objectArray4[0] = "connect";
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-527482877581917943L, (long)l);
            this.z.a(new Object[0]);
            this.A = false;
            this.B = null;
        }
    }

    @Override
    public void l() {
        boolean bl;
        long l;
        block7: {
            long l10;
            long l11 = l10 = C ^ 0x2A0D7249AA4FL;
            long l12 = l11 ^ 0x28CC25FECD98L;
            l = l11 ^ 0x441E34F10BEBL;
            String string = kf_.c();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                if (r1.a(objectArray)) break block7;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return;
        }
        try {
            bl = this.A;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (bl) {
                Object[] objectArray = new Object[2];
                objectArray[1] = l;
                objectArray[0] = "ac:disable";
                this.c(objectArray);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        this.B = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gr_ gr_2) {
        block16: {
            boolean bl;
            long l;
            long l10;
            long l11;
            block15: {
                boolean bl2;
                long l12;
                long l13 = l12 = C ^ 0x59EE7CD96FBAL;
                long l14 = l13 ^ 0x5B2F2B6E086DL;
                l11 = l13 ^ 0xB7330EAC65FL;
                l10 = l13 ^ 0x18B2B87F9210L;
                l = l13 ^ 0x7FF64199C51EL;
                String string = kf_.c();
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l14;
                    bl2 = r1.a(objectArray);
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
                    if (bl2) break block15;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l11;
                objectArray[0] = false;
                this.n(objectArray);
                return;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = 5000.0;
            objectArray[0] = l10;
            try {
                try {
                    if (!this.z.a(objectArray)) break block16;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = this.A;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                try {
                    if (bl) break block16;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l;
                objectArray2[0] = new un_(this.a(), "Failed to connect", dv_.WARNING, dR.Red);
                uq_.a(objectArray2);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l11;
                objectArray3[0] = false;
                this.n(objectArray3);
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        try {
            if (!Module.t()) return;
            kf_.b("WDCsIb");
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fV fV2) {
        block14: {
            Object object;
            Packet packet;
            long l = C ^ 0x3332C04CC671L;
            Object object2 = fV2.c;
            String string = kf_.c();
            try {
                packet = object2;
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
                if (!(packet instanceof ClientboundSystemChatPacket)) break block14;
            }
            ClientboundSystemChatPacket clientboundSystemChatPacket = (ClientboundSystemChatPacket)object2;
            object2 = clientboundSystemChatPacket.content().getString();
            try {
                object = object2;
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
                if (!((String)object).startsWith("boze:")) break block14;
            }
            fV2.a(new Object[0]);
            String string2 = ((String)object2).substring(5);
            try {
                try {
                    if (!string2.equals("pong")) break block14;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                this.A = true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            System.out.println("[PB] RECV pong (handshake ok)");
        }
    }

    @EventHandler
    public void a(g1 g12) {
        this.B = null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = C ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)4423226458451572288L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)4468290872030467999L, (long)l);
            if (callSite == null) {
                try {
                    if (object == false) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = this.A;
            }
            if (callSite != null) return (boolean)object;
            if (object != false) {
                object = true;
                return (boolean)object;
            }
        }
        object = false;
        return (boolean)object;
    }

    // removed duplicate method

    public void b(Object[] objectArray) {
        this.B = null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        block6: {
            boolean bl;
            long l;
            block7: {
                block5: {
                    String string = (String)objectArray[0];
                    l = (Long)objectArray[1];
                    l = C ^ l;
                    CallSite callSite = StringDecryptor.a("r", (long)-6603560258592379015L, (long)l);
                    System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/lN.c>" + string);
                    lN.l.player.connection.send(new ServerboundChatCommandPacket("<UNRESOLVED_ZKM_STRING:dev/boze/client/lN.c>" + string));
                    CallSite callSite2 = callSite;
                    if (callSite2 == null) break block6;
                    try {
                        if (StringDecryptor.a("r", (long)-6586368300038859220L, (long)l) == false) break block5;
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
            StringDecryptor.a("r", (boolean)bl, (long)-6523289648539523079L, (long)l);
        }
    }

    static {
        C = 103956851829711L;
        F = new HashMap(13);
        x = new lN();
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

