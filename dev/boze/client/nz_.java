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
import dev.boze.client.PostPlayerTickEvent;
import dev.boze.client.PrePlayerTickEvent;
import dev.boze.client.RotationEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.TravelEvent;
import dev.boze.client.cX;
import dev.boze.client.cY;
import dev.boze.client.cZ;
import dev.boze.client.dN;
import dev.boze.client.dR;
import dev.boze.client.dv_;
import dev.boze.client.f0;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.gE;
import dev.boze.client.gF;
import dev.boze.client.gH;
import dev.boze.client.gc_;
import dev.boze.client.gf_;
import dev.boze.client.gr_;
import dev.boze.client.hb_;
import dev.boze.client.lM;
import dev.boze.client.lO;
import dev.boze.client.lc_;
import dev.boze.client.pq_;
import dev.boze.client.px_;
import dev.boze.client.py_;
import dev.boze.client.r1;
import dev.boze.client.rv_;
import dev.boze.client.sH;
import dev.boze.client.th_;
import dev.boze.client.tn_;
import dev.boze.client.uZ;
import dev.boze.client.un_;
import dev.boze.client.uq_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Items;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class nz_
extends Module {
    public static final nz_ x;
    public final ModeOption y;
    public final BooleanOption z;
    public final IntOption A;
    public final BooleanOption B;
    public final DoubleOption C;
    public final BooleanOption D;
    public final DoubleOption E;
    public final DoubleOption F;
    public final DoubleOption G;
    public final DoubleOption H;
    public final DoubleOption I;
    public final DoubleOption J;
    public final DoubleOption K;
    public final DoubleOption L;
    public final ModeOption M;
    public final BooleanOption N;
    public final DoubleOption O;
    public final BooleanOption P;
    public final BooleanOption Q;
    public final IntOption R;
    public final BooleanOption S;
    public final IntOption T;
    public final IntOption U;
    public final rv_ V;
    public final ModeOption W;
    public final FloatOption X;
    public final ModeOption Y;
    public final IntOption Z;
    public final BooleanOption aa;
    public final rv_ ab;
    public final rv_ ac;
    public final BooleanOption ad;
    public final rv_ ae;
    public final DoubleOption af;
    public final rv_ ag;
    public final BooleanOption ah;
    public final IntOption ai;
    public final DoubleOption aj;
    public final DoubleOption ak;
    public final DoubleOption al;
    public final IntOption am;
    public final DoubleOption an;
    public final BooleanOption ao;
    public final BooleanOption ap;
    public final BooleanOption aq;
    public final BooleanOption ar;
    public final BooleanOption as;
    public final BooleanOption at;
    public final BooleanOption au;
    public final BooleanOption av;
    public final IntOption aw;
    public static boolean ax;
    public final Timer ay;
    public final Timer az;
    private boolean aA;
    private boolean aB;
    private final tn_ aC;
    private static final long bb;
    private static final Map fb;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void a(String string) {
        block5: {
            long l = bb ^ 0x3DE6E646501DL;
            try {
                if (!ax) return;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (nz_.l.player != null) break block5;
            return;
        }
        System.out.println("[ElytraFly @" + nz_.l.player.tickCount + "] " + string);
    }

    public nz_() {
        long l;
        long l10 = l = bb ^ 0x254A186CD782L;
        long l11 = l10 ^ 0x3D74CD50C759L;
        long l12 = l10 ^ 0x1164546260F9L;
        long l13 = l10 ^ 0x1DCE0005C6F4L;
        int n = (int)(l13 >>> 48);
        int n10 = (int)(l13 << 16 >>> 48);
        int n11 = (int)(l13 << 32 >>> 32);
        long l14 = l10 ^ 0x169386D69C4FL;
        long l15 = l10 ^ 0x60A19FDB70BAL;
        long l16 = l10 ^ 0x4B93472571B7L;
        int n12 = (int)(l16 >>> 32);
        int n13 = (int)(l16 << 32 >>> 48);
        int n14 = (int)(l16 << 48 >>> 48);
        super("ElytraFly", "Elytra Fly\nGhost only drives the mouse and keyboard\nIt does not hide you from staff: visibly AFK orbiting can still get you banned\nDoesn't flag anticheats directly, but looks very suspicious\nUse at your own risk\n", ModuleCategory.Movement, l15);
        this.y = new ModeOption("Mode", cX.Control, "Mode for Elytra flight\n - Creative: Regular creative flight, but with Elytra\n - Control: Like creative, but simulates vanilla deceleration going up\n - ControlStrict: Like Control, but with acceleration and no stopping\n - ControlRocket: Like Control, but uses firework rockets\n - GrimRocket: Rides Grim's firework uncertainty window, needs rockets\n - Packet: Spams packets to fly around, usually only works horizontally\n - Recast: Recast (bounce) Elytra flight\n - Ghost: ControlRocket through ghost rotations and vanilla key presses only\n", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x7C8CDCBD43E6L;
                    long l10 = l ^ 0x147016DCC313L;
                    int n = pq_.c();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l10;
                        bl = lc_.x.b(objectArray);
                        if (n != 0) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.z = new BooleanOption("AvoidUnloaded", false, "Avoid unloaded chunks\nThis will stop you from flying into unloaded chunks\n", () -> {
            cX cX2;
            cX cX3;
            block7: {
                long l = bb ^ 0x4D99E12B8962L;
                long l10 = l ^ 0x52F56E24C20BL;
                int n = pq_.b();
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    cX3 = this.a(objectArray);
                    cX2 = cX.Packet;
                    if (n == 0) break block7;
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
                    if (cX3 == cX2) return false;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                cX3 = this.a(objectArray);
                cX2 = cX.Ghost;
            }
            try {
                if (cX3 == cX2) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.A = new IntOption(n12, (short)n13, "TicksAhead", 1, (char)n14, 1, 20, 1, "How many ticks ahead to check for unloaded chunks", this.z);
        this.B = new BooleanOption("AvoidCollisions", false, "Stop when you're about to collide with a block", () -> {
            cX cX2;
            cX cX3;
            block19: {
                int n;
                long l;
                block18: {
                    block17: {
                        long l10 = bb ^ 0x500A7431BA14L;
                        l = l10 ^ 0x4F66FB3EF17DL;
                        n = pq_.b();
                        try {
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l;
                            cX3 = this.a(objectArray);
                            cX2 = cX.ControlRocket;
                            if (n == 0) break block17;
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
                            if (cX3 == cX2) return false;
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l;
                        cX3 = this.a(objectArray);
                        cX2 = cX.Packet;
                    }
                    try {
                        if (n == 0) break block18;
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
                        if (cX3 == cX2) return false;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l;
                    cX3 = this.a(objectArray);
                    cX2 = cX.Recast;
                }
                try {
                    if (n == 0) break block19;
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
                    if (cX3 == cX2) return false;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                cX3 = this.a(objectArray);
                cX2 = cX.Ghost;
            }
            try {
                if (cX3 == cX2) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.C = new DoubleOption("Ticks", 1.5, 0.1, 15.0, 0.1, "Ticks to predict for collision evasion", () -> {
            cX cX2;
            cX cX3;
            block13: {
                int n;
                long l;
                block12: {
                    long l10 = bb ^ 0x512C27499447L;
                    l = l10 ^ 0x4E40A846DF2EL;
                    n = pq_.b();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l;
                        cX3 = this.a(objectArray);
                        cX2 = cX.ControlRocket;
                        if (n == 0) break block12;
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
                        if (cX3 == cX2) return false;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l;
                    cX3 = this.a(objectArray);
                    cX2 = cX.Recast;
                }
                try {
                    if (n == 0) break block13;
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
                    if (cX3 == cX2) return false;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                cX3 = this.a(objectArray);
                cX2 = cX.Ghost;
            }
            try {
                if (cX3 == cX2) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, this.B, l12);
        this.D = new BooleanOption("AutoTakeoff", true, "Automatically takeoff", () -> {
            boolean bl;
            long l = bb ^ 0x3C43942CC3F7L;
            long l10 = l ^ 0x232F1B23889EL;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) != cX.ControlStrict;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.E = new DoubleOption("Speed", 1.8, 0.1, 10.0, 0.1, "Speed", () -> {
            cX cX2;
            cX cX3;
            block25: {
                int n;
                long l;
                block24: {
                    block23: {
                        block22: {
                            long l10 = bb ^ 0x2F3ED81F5068L;
                            l = l10 ^ 0x305257101B01L;
                            n = pq_.c();
                            try {
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l;
                                cX3 = this.a(objectArray);
                                cX2 = cX.ControlStrict;
                                if (n != 0) break block22;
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
                                if (cX3 == cX2) return false;
                            }
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l;
                            cX3 = this.a(objectArray);
                            cX2 = cX.ControlRocket;
                        }
                        try {
                            if (n != 0) break block23;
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
                            if (cX3 == cX2) return false;
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l;
                        cX3 = this.a(objectArray);
                        cX2 = cX.GrimRocket;
                    }
                    try {
                        if (n != 0) break block24;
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
                        if (cX3 == cX2) return false;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l;
                    cX3 = this.a(objectArray);
                    cX2 = cX.Recast;
                }
                try {
                    if (n != 0) break block25;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException5) {
                        throw new RuntimeException(matchException5);
                    }
                }
                {
                    if (cX3 == cX2) return false;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                cX3 = this.a(objectArray);
                cX2 = cX.Ghost;
            }
            try {
                if (cX3 == cX2) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.F = new DoubleOption("UpSpeed", 1.0, 0.1, 10.0, 0.1, "Upwards Speed\nOnly applies when moving horizontally\nIf no horizontal movement, goes straight up\n", () -> {
            cX cX2;
            cX cX3;
            block31: {
                int n;
                long l;
                block30: {
                    block29: {
                        block28: {
                            block27: {
                                long l10 = bb ^ 0x6A8F40A1DAB2L;
                                l = l10 ^ 0x75E3CFAE91DBL;
                                n = pq_.c();
                                try {
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l;
                                    cX3 = this.a(objectArray);
                                    cX2 = cX.Packet;
                                    if (n != 0) break block27;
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
                                    if (cX3 == cX2) return false;
                                }
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l;
                                cX3 = this.a(objectArray);
                                cX2 = cX.ControlStrict;
                            }
                            try {
                                if (n != 0) break block28;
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
                                if (cX3 == cX2) return false;
                            }
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l;
                            cX3 = this.a(objectArray);
                            cX2 = cX.Recast;
                        }
                        try {
                            if (n != 0) break block29;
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
                            if (cX3 == cX2) return false;
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l;
                        cX3 = this.a(objectArray);
                        cX2 = cX.Ghost;
                    }
                    try {
                        if (n != 0) break block30;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException5) {
                            throw new RuntimeException(matchException5);
                        }
                    }
                    {
                        if (cX3 == cX2) return false;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l;
                    cX3 = this.a(objectArray);
                    cX2 = cX.ControlRocket;
                }
                try {
                    if (n != 0) break block31;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException6) {
                        throw new RuntimeException(matchException6);
                    }
                }
                {
                    if (cX3 == cX2) return false;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                cX3 = this.a(objectArray);
                cX2 = cX.GrimRocket;
            }
            try {
                if (cX3 == cX2) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.G = new DoubleOption("DownSpeed", 1.0, 0.1, 10.0, 0.1, "Downwards Speed\nOnly applies when moving horizontally\nIf no horizontal movement, goes straight down\n", () -> {
            cX cX2;
            cX cX3;
            block31: {
                int n;
                long l;
                block30: {
                    block29: {
                        block28: {
                            block27: {
                                long l10 = bb ^ 0x1AA24C04934CL;
                                l = l10 ^ 0x5CEC30BD825L;
                                n = pq_.c();
                                try {
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l;
                                    cX3 = this.a(objectArray);
                                    cX2 = cX.Packet;
                                    if (n != 0) break block27;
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
                                    if (cX3 == cX2) return false;
                                }
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l;
                                cX3 = this.a(objectArray);
                                cX2 = cX.ControlStrict;
                            }
                            try {
                                if (n != 0) break block28;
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
                                if (cX3 == cX2) return false;
                            }
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l;
                            cX3 = this.a(objectArray);
                            cX2 = cX.Recast;
                        }
                        try {
                            if (n != 0) break block29;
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
                            if (cX3 == cX2) return false;
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l;
                        cX3 = this.a(objectArray);
                        cX2 = cX.Ghost;
                    }
                    try {
                        if (n != 0) break block30;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException5) {
                            throw new RuntimeException(matchException5);
                        }
                    }
                    {
                        if (cX3 == cX2) return false;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l;
                    cX3 = this.a(objectArray);
                    cX2 = cX.ControlRocket;
                }
                try {
                    if (n != 0) break block31;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException6) {
                        throw new RuntimeException(matchException6);
                    }
                }
                {
                    if (cX3 == cX2) return false;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                cX3 = this.a(objectArray);
                cX2 = cX.GrimRocket;
            }
            try {
                if (cX3 == cX2) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.H = new DoubleOption("ClimbPitch", 20.0, 1.0, 90.0, 1.0, "Pitch used while holding jump or sneak (manual climb/dive override)", () -> {
            boolean bl;
            long l = bb ^ 0xBEE3F85D983L;
            long l10 = l ^ 0x1482B08A92EAL;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cX.GrimRocket;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.I = new DoubleOption("UpAngle", 45.0, 0.0, 90.0, 1.0, "Upwards angle while moving horizontally and up", () -> {
            cX cX2;
            cX cX3;
            block7: {
                long l = bb ^ 0x1ABEE8A657C2L;
                long l10 = l ^ 0x5D267A91CABL;
                int n = pq_.c();
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    cX3 = this.a(objectArray);
                    cX2 = cX.Ghost;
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
                    if (cX3 == cX2) return true;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                cX3 = this.a(objectArray);
                cX2 = cX.ControlRocket;
            }
            try {
                if (cX3 != cX2) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.J = new DoubleOption("DownAngle", 45.0, 0.0, 90.0, 1.0, "Downwards angle while moving horizontally and down", () -> {
            cX cX2;
            cX cX3;
            block7: {
                long l = bb ^ 0x35D6F9ACCE95L;
                long l10 = l ^ 0x2ABA76A385FCL;
                int n = pq_.c();
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    cX3 = this.a(objectArray);
                    cX2 = cX.Ghost;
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
                    if (cX3 == cX2) return true;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                cX3 = this.a(objectArray);
                cX2 = cX.ControlRocket;
            }
            try {
                if (cX3 != cX2) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.K = new DoubleOption("AccelSpeed", 0.5, 0.05, 1.0, 0.05, "Acceleration speed", () -> {
            cX cX2;
            cX cX3;
            block13: {
                long l;
                block14: {
                    long l10 = bb ^ 0x3BAE1DB040C1L;
                    l = l10 ^ 0x24C292BF0BA8L;
                    int n = pq_.c();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l;
                        cX3 = this.a(objectArray);
                        cX2 = cX.Control;
                        if (n != 0) break block13;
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
                                try {
                                    throw new RuntimeException(matchException3);
                                }
                                catch (MatchException matchException4) {
                                    throw new RuntimeException(matchException4);
                                }
                            }
                        }
                    }
                    {
                        if (cX3 == cX2) break block14;
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l;
                        if (this.a(objectArray) != cX.Packet) return false;
                    }
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                cX3 = this.a(objectArray);
                cX2 = cX.Recast;
            }
            try {
                if (cX3 == cX2) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.L = new DoubleOption("SetbackDelay", 0.25, 0.0, 20.0, 0.05, "Delay in seconds after rubber-banding before resuming", () -> {
            boolean bl;
            long l = bb ^ 0x60DE66941092L;
            long l10 = l ^ 0x7FB2E99B5BFBL;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cX.Packet;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.M = new ModeOption("Pose", cY.Standing, "Your pose while flying\n - Standing: Stay standing, even when pressing jump\n - Flying: Use the elytra flying pose\n", () -> {
            boolean bl;
            long l = bb ^ 0x261885AC43C5L;
            long l10 = l ^ 0x39740AA308ACL;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cX.Packet;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.N = new BooleanOption("AutoPilot", false, "AutoPilot for OnGround mode\nUses baritone to walk around obstructions\n", () -> {
            boolean bl;
            long l = bb ^ 0x9F9043C328CL;
            long l10 = l ^ 0x16958B3379E5L;
            int n = pq_.c();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (this.a(objectArray) != cX.Packet) return false;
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
                bl = sH.a();
                if (n != 0) return bl;
            }
            if (!bl) return false;
            return true;
        });
        this.O = new DoubleOption("Acceleration", 0.0, 0.0, 0.1, 0.001, "Acceleration", () -> {
            boolean bl;
            long l = bb ^ 0x7A20A03B06DDL;
            long l10 = l ^ 0x654C2F344DB4L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cX.ControlStrict;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.P = new BooleanOption("MultiTask", false, "Allow rocket swaps while eating, drinking, or using another item", () -> {
            cX cX2;
            cX cX3;
            block13: {
                int n;
                long l;
                block12: {
                    long l10 = bb ^ 0x15E714A282D7L;
                    l = l10 ^ 0xA8B9BADC9BEL;
                    n = pq_.c();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l;
                        cX3 = this.a(objectArray);
                        cX2 = cX.ControlRocket;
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
                        if (cX3 == cX2) return true;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l;
                    cX3 = this.a(objectArray);
                    cX2 = cX.GrimRocket;
                }
                try {
                    if (n != 0) break block13;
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
                    if (cX3 == cX2) return true;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                cX3 = this.a(objectArray);
                cX2 = cX.Ghost;
            }
            try {
                if (cX3 != cX2) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.Q = new BooleanOption("SwingRocket", false, "Automatically swing your hand if you're holding a rocket", () -> {
            cX cX2;
            cX cX3;
            block25: {
                int n;
                long l;
                block24: {
                    block23: {
                        block22: {
                            long l10 = bb ^ 0x269F0F5B1BEFL;
                            l = l10 ^ 0x39F380545086L;
                            n = pq_.b();
                            try {
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l;
                                cX3 = this.a(objectArray);
                                cX2 = cX.Packet;
                                if (n == 0) break block22;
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
                                if (cX3 == cX2) return false;
                            }
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l;
                            cX3 = this.a(objectArray);
                            cX2 = cX.ControlRocket;
                        }
                        try {
                            if (n == 0) break block23;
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
                            if (cX3 == cX2) return false;
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l;
                        cX3 = this.a(objectArray);
                        cX2 = cX.GrimRocket;
                    }
                    try {
                        if (n == 0) break block24;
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
                        if (cX3 == cX2) return false;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l;
                    cX3 = this.a(objectArray);
                    cX2 = cX.Recast;
                }
                try {
                    if (n == 0) break block25;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException5) {
                        throw new RuntimeException(matchException5);
                    }
                }
                {
                    if (cX3 == cX2) return false;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                cX3 = this.a(objectArray);
                cX2 = cX.Ghost;
            }
            try {
                if (cX3 == cX2) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.R = new IntOption(n12, (short)n13, "SwingDelay", 10, (char)n14, 1, 50, 1, "Delay for swinging hand", this.Q);
        this.S = new BooleanOption("Infinite", false, "With no movement key held, climb to MaxHeight on rockets, then glide\na dive and pull-up cycle between MinHeight and MaxHeight without rockets\nKeys steer as usual; letting go returns to the cycle\n", () -> {
            cX cX2;
            cX cX3;
            block7: {
                long l = bb ^ 0xB8AA0AB80F0L;
                long l10 = l ^ 0x14E62FA4CB99L;
                int n = pq_.c();
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    cX3 = this.a(objectArray);
                    cX2 = cX.ControlRocket;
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
                    if (cX3 == cX2) return true;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                cX3 = this.a(objectArray);
                cX2 = cX.Ghost;
            }
            try {
                if (cX3 != cX2) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.T = new IntOption("MinHeight", 320, -64, 512, 1, "Height to pull up at; the overworld build limit by default, so nothing is in the way", this::b, this.S, l11);
        this.U = new IntOption("MaxHeight", 360, -64, 512, 1, "Height to dive from, and where the climb ends", this::b, this.S, l11);
        this.V = new rv_("PitchStep", new double[]{0.6, 1.0}, 0.1, (char)n, 2.0, 0.1, "Pitch change per tick in units of five degrees, wandering within this range\n", (char)n10, this::b, this.S, n11);
        this.W = new ModeOption("TryHold", cZ.Timer, "Try to hold still while not pressing movement keys\nThis may flag the anti-cheat if you hold still for too long\n - Off: Do not hold still\n - On: Hold still using movement keys\n - Timer: Hold still using negative timer\nTimer works on 2b2t\n", () -> {
            nz_ nz_2;
            int n;
            block7: {
                long l = bb ^ 0x1A53668E02CCL;
                long l10 = l ^ 0x53FE98149A5L;
                n = pq_.b();
                try {
                    nz_2 = this;
                    if (n == 0) break block7;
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
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    if (nz_2.a(objectArray) != cX.ControlRocket) return false;
                }
                nz_2 = this;
            }
            try {
                boolean bl = nz_2.b();
                if (n == 0) return bl;
                if (bl) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.X = new FloatOption("TimerSpeed", 0.025f, 0.01f, 0.5f, 0.005f, " Timer speed for holding still", () -> {
            nz_ nz_2;
            block13: {
                int n;
                block12: {
                    long l = bb ^ 0x60EEC1D59983L;
                    long l10 = l ^ 0x7F824EDAD2EAL;
                    n = pq_.c();
                    try {
                        nz_2 = this;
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
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l10;
                        if (nz_2.a(objectArray) != cX.ControlRocket) return false;
                    }
                    nz_2 = this;
                }
                try {
                    if (n != 0) break block13;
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
                    if (nz_2.b()) return false;
                }
                nz_2 = this;
            }
            try {
                if (nz_2.W.a() != cZ.Timer) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.Y = new ModeOption("Swap", dN.Silent, "Mode for swapping to fireworks\n - Normal: Vanilla swap, hot-bar only\n - Silent: Instantaneously swap to firework and back\n - Alt: Alternative silent swap, searches entire inventory\n", () -> {
            cX cX2;
            cX cX3;
            block7: {
                long l = bb ^ 0x21B2720424CBL;
                long l10 = l ^ 0x3EDEFD0B6FA2L;
                int n = pq_.b();
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    cX3 = this.a(objectArray);
                    cX2 = cX.ControlRocket;
                    if (n == 0) break block7;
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
                    if (cX3 == cX2) return true;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                cX3 = this.a(objectArray);
                cX2 = cX.GrimRocket;
            }
            try {
                if (cX3 != cX2) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.Z = new IntOption("ConserveDelay", 0, 0, 100, 1, "Tick delay after rocket dies before next rocket\nWill affect y-level control effectiveness\nSet to 0 to disable\n", () -> {
            cX cX2;
            cX cX3;
            block13: {
                int n;
                long l;
                block12: {
                    long l10 = bb ^ 0x41E20554484L;
                    l = l10 ^ 0x1B72AF5A0FEDL;
                    n = pq_.c();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l;
                        cX3 = this.a(objectArray);
                        cX2 = cX.ControlRocket;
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
                        if (cX3 == cX2) return true;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l;
                    cX3 = this.a(objectArray);
                    cX2 = cX.GrimRocket;
                }
                try {
                    if (n != 0) break block13;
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
                    if (cX3 == cX2) return true;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                cX3 = this.a(objectArray);
                cX2 = cX.Ghost;
            }
            try {
                if (cX3 != cX2) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.aa = new BooleanOption("DisableOnLand", true, "Turn the module off when a glide ends back on the ground\nOff stays on there instead, so AutoTakeoff starts the next glide\n", () -> {
            boolean bl;
            long l = bb ^ 0x18061250EC85L;
            long l10 = l ^ 0x76A9D5FA7ECL;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cX.Ghost;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.ab = new rv_("AimSpeed", new double[]{4.0, 6.0}, 0.1, 10.0, 0.1, "Horizontal aim speed for ghost rotations", () -> {
            boolean bl;
            long l = bb ^ 0x7E0EEB7CF059L;
            long l10 = l ^ 0x61626473BB30L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cX.Ghost;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.ac = new rv_("PitchSpeed", new double[]{4.0, 6.0}, 0.1, 10.0, 0.1, "Vertical aim speed for ghost rotations", () -> {
            boolean bl;
            long l = bb ^ 0x1F36F4CA7F8AL;
            long l10 = l ^ 0x5A7BC534E3L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cX.Ghost;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.ad = new BooleanOption("Orbit", true, "Circle while no movement key is held\nA vanilla player cannot hover, so this stands in for TryHold\n", () -> {
            nz_ nz_2;
            int n;
            block7: {
                long l = bb ^ 0x682B39C581F3L;
                long l10 = l ^ 0x7747B6CACA9AL;
                n = pq_.b();
                try {
                    nz_2 = this;
                    if (n == 0) break block7;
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
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    if (nz_2.a(objectArray) != cX.Ghost) return false;
                }
                nz_2 = this;
            }
            try {
                boolean bl = nz_2.b();
                if (n == 0) return bl;
                if (bl) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.ae = new rv_("Radius", new double[]{6.7, 7.3}, 4.8, (char)n, 50.0, 0.1, "Radius of the circle in blocks, wandering within this range\nMiddle click to type a larger one for a patrol lap\nAlso how tightly A and D turn when GhostRotations Silent is off\n", (char)n10, () -> {
            boolean bl;
            long l = bb ^ 0x1A9340333C93L;
            long l10 = l ^ 0x5FFCF3C77FAL;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cX.Ghost;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.ad, n11);
        this.af = new DoubleOption("Variance", 10.0, 0.0, 45.0, 0.5, "Turn speed sway in degrees per second while orbiting\nPeriod controls how many seconds each smooth sway cycle takes\n", () -> {
            boolean bl;
            long l = bb ^ 0x5DF9AC1C545BL;
            long l10 = l ^ 0x429523131F32L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cX.Ghost;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.ad, l12);
        this.ag = new rv_("Period", new double[]{0.5, 1.5}, 0.1, (char)n, 30.0, 0.1, "Seconds per sway cycle, randomized within this range\nVariance controls turn speed sway, capped at 25% of the orbit rate\n", (char)n10, () -> {
            boolean bl;
            long l = bb ^ 0xC06F1C55374L;
            long l10 = l ^ 0x136A7ECA181DL;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cX.Ghost;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.ad, n11);
        this.ah = new BooleanOption("Oscillate", true, "Oscillate altitude up and down while flying\nThe dives feed speed into the glide and the pull-up converts it forward\nThis gets 'level' flight past ~200 km/h. Off is slow level flight.\n", () -> {
            boolean bl;
            long l = bb ^ 0x2C36005C2627L;
            long l10 = l ^ 0x335A8F536D4EL;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cX.GrimRocket;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.ai = new IntOption("Height", 48, 4, 120, 1, "Blocks of altitude the oscillation swings through\nBigger is faster (24 ~= 270, 48 ~= 310, 80 ~= 330 km/h) but bobs more visibly\n", () -> {
            boolean bl;
            long l = bb ^ 0x4C256740B52CL;
            long l10 = l ^ 0x5349E84FFE45L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cX.GrimRocket;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.ah, l11);
        this.aj = new DoubleOption("Alignment", 15.0, 0.0, 90.0, 1.0, "Degrees the heading may drift off your aim toward the faster box corner\n0 is slow (pure look-lock); ~15 is the sweet spot; higher drifts sideways for little gain\n", () -> {
            boolean bl;
            long l = bb ^ 0x1356F2EF8AA6L;
            long l10 = l ^ 0xC3A7DE0C1CFL;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cX.GrimRocket;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.ak = new DoubleOption("Speed", 6.0, 0.5, 10.0, 0.1, "Hard speed cap in blocks per tick\nkm/h = this x 72, so 6.0 ~= 432 km/h\n6.0 works consistently on 2b but higher values may rubberband\n", () -> {
            boolean bl;
            long l = bb ^ 0x45166FC36EDEL;
            long l10 = l ^ 0x5A7AE0CC25B7L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cX.GrimRocket;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.al = new DoubleOption("Margin", 0.005, 0.0, 0.2, 0.005, "Safety gap kept from the edge of the window\nCosts a few percent speed and absorbs rounding and rotation error\nRaise this if you get set back\n", () -> {
            boolean bl;
            long l = bb ^ 0x1CB78D46B7ABL;
            long l10 = l ^ 0x3DB0249FCC2L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cX.GrimRocket;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.am = new IntOption("Overlap", 1, 0, 8, 1, "Ticks before the current firework expires to fire the next one\nKeeps a firework always live so Grim always sees one\nLower uses fewer rockets; 0 fires on death (may set you back in the gap)\n", () -> {
            boolean bl;
            long l = bb ^ 0x35BA83B761ADL;
            long l10 = l ^ 0x2AD60CB82AC4L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cX.GrimRocket;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.an = new DoubleOption("Pitch", 72.0, -90.0, 90.0, 0.1, "Pitch held while bouncing", () -> {
            boolean bl;
            long l = bb ^ 0x275C824B9D2EL;
            long l10 = l ^ 0x38300D44D647L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cX.Recast;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.ao = new BooleanOption("YawControl", true, "Whether looking around turns your player\n - On: You steer with the mouse\n - Off: Your heading is locked, only the camera looks around\n", () -> {
            boolean bl;
            long l = bb ^ 0x65EFFB71B99DL;
            long l10 = l ^ 0x7A83747EF2F4L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cX.Recast;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.ap = new BooleanOption("Maximize", false, "Maximize the start-fly packets sent\nIf you keep dropping out of gliding, try this on\nOn most servers it makes it work less reliably\n", () -> {
            boolean bl;
            long l = bb ^ 0x1CD76EFF0B0EL;
            long l10 = l ^ 0x3BBE1F04067L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cX.Recast;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.aq = new BooleanOption("Bypass", true, "Anti-cheat bypass for bouncing\nTurn off if the mode misbehaves on a server that doesn't need it\n", () -> {
            boolean bl;
            long l = bb ^ 0x4737D1FD0FF1L;
            long l10 = l ^ 0x585B5EF24498L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cX.Recast;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.ar = new BooleanOption("AutoMend", false, "Automatically mend the elytra using the AutoMend module\n", () -> {
            boolean bl;
            long l = bb ^ 0x2BEAC4F80D29L;
            long l10 = l ^ 0x34864BF74640L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cX.Recast;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.as = new BooleanOption("StrictStop", false, "Stop flying more reliably by quickly taking the elytra off and putting it back on\n", () -> {
            boolean bl;
            long l = bb ^ 0x7EABD214FB38L;
            long l10 = l ^ 0x61C75D1BB051L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cX.Recast;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.at = new BooleanOption("UseBaritone", false, "Use baritone to walk around obstructions", () -> {
            boolean bl;
            long l = bb ^ 0x4B218CDB1379L;
            long l10 = l ^ 0x544D03D45810L;
            int n = pq_.c();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (this.a(objectArray) != cX.Recast) return false;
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
                bl = sH.a();
                if (n != 0) return bl;
            }
            if (!bl) return false;
            return true;
        });
        this.au = new BooleanOption("LockOn", false, "Lock onto initial direction when enabled", l14, () -> {
            boolean bl;
            long l = bb ^ 0x499AAB2954A2L;
            long l10 = l ^ 0x56F624261FCBL;
            int n = pq_.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (this.a(objectArray) != cX.Recast) return false;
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
                bl = sH.a();
                if (n == 0) return bl;
            }
            if (!bl) return false;
            return true;
        }, this.at);
        this.av = new BooleanOption("ForceY", false, "Force baritone pathfinding Y level", l14, () -> {
            boolean bl;
            long l = bb ^ 0x6843DD1A821BL;
            long l10 = l ^ 0x772F5215C972L;
            int n = pq_.c();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (this.a(objectArray) != cX.Recast) return false;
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
                bl = sH.a();
                if (n != 0) return bl;
            }
            if (!bl) return false;
            return true;
        }, this.at);
        this.aw = new IntOption("YLevel", 120, -64, 320, 1, "Y level for baritone pathfinding", () -> {
            boolean bl;
            long l = bb ^ 0x4A2788C402D6L;
            long l10 = l ^ 0x554B07CB49BFL;
            int n = pq_.c();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (this.a(objectArray) != cX.Recast) return false;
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
                bl = sH.a();
                if (n != 0) return bl;
            }
            if (!bl) return false;
            return true;
        }, this.av, l11);
        this.ay = new Timer();
        this.az = new Timer();
        this.aA = false;
        this.aB = false;
        this.aC = new tn_();
        this.p = true;
    }

    private pq_ a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = bb ^ l;
        long l11 = l10 ^ 0x575E8A1D3B0DL;
        long l12 = l10 ^ 0x19890F5EC76CL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = this;
        objectArray3[0] = l12;
        return StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)1331573979918189617L, (long)l), (Object)objectArray3, (long)1233658049617438656L, (long)l);
    }

    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b() {
        cX cX2;
        cX cX3;
        block13: {
            nz_ nz_2;
            int n;
            long l;
            block12: {
                long l10 = bb ^ 0x56B229DA5873L;
                l = l10 ^ 0x49DEA6D5131AL;
                n = pq_.c();
                try {
                    nz_2 = this;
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
                    if (nz_2.S.a() == false) return false;
                }
                nz_2 = this;
            }
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                cX3 = nz_2.a(objectArray);
                cX2 = cX.ControlRocket;
                if (n != 0) break block13;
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
                if (cX3 == cX2) return true;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            cX3 = this.a(objectArray);
            cX2 = cX.Ghost;
        }
        try {
            if (cX3 != cX2) return false;
            return true;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Override
    public String b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x479731819154L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return ((Enum)((Object)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5178115155561419160L, (long)l))).toString();
    }

    @EventHandler
    public void a(gc_ gc_2) {
        boolean bl;
        block6: {
            long l;
            long l10;
            block7: {
                long l11;
                long l12 = l11 = bb ^ 0x18BC0899EC5DL;
                l10 = l12 ^ 0x18F9A96C7426L;
                l = l12 ^ 0x62A2D887FACDL;
                int n = pq_.c();
                try {
                    if (nz_.l.player.getItemBySlot(EquipmentSlot.CHEST).getItem() != Items.ELYTRA) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    bl = lO.x.F.n;
                    if (n != 0) break block6;
                    if (bl) break block7;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l10;
            objectArray2[0] = gc_2;
            bl = this.a(objectArray).a(objectArray2);
        }
        if (bl) {
            return;
        }
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        CallSite callSite;
        Object object;
        long l;
        long l10;
        block24: {
            CallSite callSite2;
            block25: {
                l10 = (Long)objectArray[0];
                long l11 = l10 = bb ^ l10;
                l = l11 ^ 0x794A1ECD6B6DL;
                long l12 = l11 ^ 0x1ED1F00D565BL;
                callSite2 = StringDecryptor.a("r", (long)7963708055500375010L, (long)l10);
                boolean bl = nz_.l.player.isFallFlying();
                if (callSite2 != false) {
                    block23: {
                        try {
                            if (!bl) break block23;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        this.aB = true;
                        return false;
                    }
                    bl = this.aB;
                }
                if (callSite2 == false) return bl;
                try {
                    if (!bl) return false;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = nz_.l.player.onGround();
                callSite = callSite2;
                if (l10 < 0L) break block24;
                if (callSite == false) break block25;
                if (!object) {
                    return false;
                }
                this.aB = false;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l12;
                object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)7803196961596706519L, (long)l10);
            }
            callSite = callSite2;
        }
        if (callSite == false) return object;
        try {
            if (!object) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        boolean bl = this.aa.a();
        if (!bl) return false;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)8060699262029495399L, (long)l10);
        return true;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        long l10;
        block36: {
            boolean bl2;
            block31: {
                String string;
                CallSite callSite2;
                un_ un_2;
                un_ un_3;
                long l11;
                block37: {
                    block32: {
                        un_ un_4;
                        Object object;
                        block34: {
                            block35: {
                                block30: {
                                    l10 = (Long)objectArray[0];
                                    long l12 = l10 = bb ^ l10;
                                    l = l12 ^ 0x28D48A5265AL;
                                    long l13 = l12 ^ 0x7C2CC4B6E830L;
                                    long l14 = l12 ^ 0x6516A6651B6CL;
                                    l11 = l12 ^ 0x631C6F232654L;
                                    long l15 = l12 ^ 0x461A6519C5F8L;
                                    callSite = StringDecryptor.a("r", (long)2427064133526719504L, (long)l10);
                                    Object[] objectArray2 = new Object[1];
                                    objectArray2[0] = l15;
                                    object = tn_.b(objectArray2);
                                    if (callSite == false) {
                                        block29: {
                                            if (object) break block29;
                                            this.aA = false;
                                            return false;
                                            if (true) { // pseudo catch (MatchException matchException)
                                                throw matchException;
                                            }
                                        }
                                        Object[] objectArray3 = new Object[1];
                                        objectArray3[0] = l13;
                                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)2491170458340188788L, (long)l10);
                                        Object[] objectArray4 = new Object[1];
                                        objectArray4[0] = l14;
                                        object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)2413363755058021344L, (long)l10);
                                    }
                                    if (callSite != false) break block34;
                                    if (object) {
                                    }
                                    break block30;
                                    boolean bl3 = this.aa.a();
                                    if (!bl3) break block35;
                                    break block30;
                                    if (true) { // pseudo catch (MatchException matchException)
                                        throw matchException;
                                    }
                                }
                                object = true;
                                break block34;
                            }
                            object = false;
                        }
                        bl2 = object;
                        bl = this.aA;
                        if (callSite != false) break block36;
                        if (!bl) {
                        }
                        break block31;
                        this.aA = true;
                        un_3 = un_4;
                        un_2 = un_4;
                        callSite2 = StringDecryptor.a("\u00fd", (Object)this, (long)2320495678559351380L, (long)l10);
                        if (!bl2) break block32;
                        string = "Can't start elytra flying while crawling";
                        break block37;
                        if (true) { // pseudo catch (MatchException matchException)
                            throw matchException;
                        }
                    }
                    string = "Can't start elytra flying while crawling, waiting for room";
                }
                un_3((String)((Object)callSite2), string, dv_.WARNING, dR.Yellow);
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = l11;
                objectArray5[0] = un_2;
                uq_.a(objectArray5);
            }
            bl = bl2;
        }
        if (callSite != false) return bl;
        try {
            if (!bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)2515859085311422800L, (long)l10);
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gr_ gr_2) {
        nz_ nz_2;
        long l;
        long l10;
        block34: {
            block35: {
                nz_ nz_3;
                LocalPlayer localPlayer;
                boolean bl;
                int n;
                long l11;
                long l12;
                block33: {
                    block32: {
                        long l13;
                        block30: {
                            long l14;
                            long l15;
                            block31: {
                                long l16;
                                long l17 = l16 = bb ^ 0x650105DEC3BAL;
                                long l18 = l17 ^ 0x7633F2800B2CL;
                                l15 = l17 ^ 0x3C8D02AE7D4AL;
                                l14 = l17 ^ 0xB60D05C6956L;
                                long l19 = l17 ^ 0x4AF3E1414F5BL;
                                l13 = l17 ^ 0x54E56ECA9B2L;
                                long l20 = l17 ^ 0x728EA042E64AL;
                                l12 = l17 ^ 0x48BE5F1D5124L;
                                l11 = l17 ^ 0x29B373ED991DL;
                                l10 = l17 ^ 0x7633F2800B2CL;
                                l = l17 ^ 0x1F1FD5C0D52AL;
                                n = pq_.c();
                                try {
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l19;
                                    bl = nz_.f(objectArray);
                                    if (n != 0) break block30;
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
                                    if (!bl) break block31;
                                }
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l20;
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = gr_2;
                                objectArray2[0] = l18;
                                ((py_)this.a(objectArray)).c(objectArray2);
                                return;
                            }
                            Object[] objectArray = new Object[2];
                            objectArray[1] = this;
                            objectArray[0] = l15;
                            uZ.b(objectArray);
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l14;
                            bl = r1.a(objectArray3);
                        }
                        try {
                            if (n != 0) break block32;
                            if (!bl) {
                                return;
                            }
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l13;
                        bl = this.c(objectArray);
                    }
                    try {
                        if (n != 0) break block33;
                        if (bl) {
                            return;
                        }
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        bl = nz_.l.player.isFallFlying();
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                }
                try {
                    if (!bl) return;
                    localPlayer = nz_.l.player;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                double d = localPlayer.getDeltaMovement().x() * (double)this.A.a(new Object[0]).intValue();
                double d9 = nz_.l.player.getDeltaMovement().z() * (double)this.A.a(new Object[0]).intValue();
                try {
                    nz_2 = this;
                    if (n != 0) break block34;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException3) {
                        try {
                            throw new RuntimeException(matchException3);
                        }
                        catch (MatchException matchException4) {
                            try {
                                throw new RuntimeException(matchException4);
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
                    }
                }
                {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l11;
                    if (nz_2.a(objectArray)) break block35;
                    nz_3 = this;
                }
                if (nz_3.z.a().booleanValue() && !nz_.l.level.getChunkSource().hasChunk((int)((nz_.l.player.getX() + d) / 16.0), (int)((nz_.l.player.getZ() + d9) / 16.0))) {
                    Object[] objectArray = new Object[4];
                    objectArray[3] = l12;
                    objectArray[2] = (double)0.1f;
                    objectArray[1] = 50;
                    objectArray[0] = this;
                    uZ.a(objectArray);
                }
            }
            nz_2 = this;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = gr_2;
        objectArray4[0] = l10;
        nz_2.a(objectArray).c(objectArray4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=1000)
    public void a(gf_ var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v11 = null;
        Object[] v12 = new Object[0];
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object[] v16 = new Object[0];
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object[] v27 = new Object[0];
        Object v3 = null;
        Object v4 = null;
        Object[] v5 = new Object[0];
        Object[] v6 = new Object[0];
        Object v7 = null;
        Object[] v8 = new Object[0];
        Object[] v9 = new Object[0];
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        Object var20_11 = null;
        Object var21_12 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block35: {
            block34: {
                v0 = var2_2 = nz_.bb ^ 107768511714120L;
                var4_3 = v0 ^ 5992759920707L;
                var6_4 = v0 ^ 85698208358313L;
                var8_5 = v0 ^ 129245938972344L;
                var10_6 = v0 ^ 45415109697025L;
                var12_7 = v0 ^ 45415109697025L;
                var14_8 = v0 ^ 29796160106988L;
                var16_9 = v0 ^ 87958938510297L;
                var18_10 = v0 ^ 26513366173144L;
                var20_11 = pq_.b();
                try {
                    v1 = new Object[1];
                    v1[0] = var6_4;
                    v2 = nz_.f(v1);
                }
                catch (MatchException v3) {
                    try {
                        throw new RuntimeException(v3);
                    }
                    catch (MatchException v4) {
                        throw new RuntimeException(v4);
                    }
                }
                {
                    if (!v2) break block34;
                }
                v5 = new Object[1];
                v5[0] = var8_5;
                v6 = new Object[2];
                v6[1] = var12_7;
                v6[0] = var1_1;
                this.a(v5).b(v6);
                return;
            }
            try {
                if (nz_.l.player.getItemBySlot(EquipmentSlot.CHEST).getItem() != Items.ELYTRA) {
                    return;
                }
            }
            catch (MatchException v7) {
                throw new RuntimeException(v7);
            }
            v8 = new Object[1];
            v8[0] = var18_10;
            var21_12 = this.a(v8);
            try {
                v9 = new Object[2];
                v9[1] = var10_6;
                v9[0] = var1_1;
                if (var21_12.b(v9)) {
                    return;
                }
            }
            catch (MatchException v10) {
                throw new RuntimeException(v10);
            }
            try {
                try {
                    if (!this.Q.a().booleanValue()) break block35;
                }
                catch (MatchException v11) {
                    throw new RuntimeException(v11);
                }
                v12 = new Object[2];
                v12[1] = (double)(this.R.a(new Object[0]) * 50);
                v12[0] = var16_9;
                v13 = this.ay.a(v12);
            }
            catch (MatchException v14) {
                throw new RuntimeException(v14);
            }
            try {
                try {
                    if (!v13) break block35;
                }
                catch (MatchException v15) {
                    throw new RuntimeException(v15);
                }
                v16 = new Object[1];
                v16[0] = var14_8;
                v17 = this.Q.d(v16);
            }
            catch (MatchException v18) {
                throw new RuntimeException(v18);
            }
            try {
                if (!v17) break block35;
            }
            catch (MatchException v19) {
                try {
                    throw new RuntimeException(v19);
                }
                catch (MatchException v20) {
                    try {
                        throw new RuntimeException(v20);
                    }
                    catch (MatchException v21) {
                        try {
                            throw new RuntimeException(v21);
                        }
                        catch (MatchException v22) {
                            try {
                                throw new RuntimeException(v22);
                            }
                            catch (MatchException v23) {
                                throw new RuntimeException(v23);
                            }
                        }
                    }
                }
            }
            {
                if (nz_.l.player.getMainHandItem().getItem() != Items.FIREWORK_ROCKET) { /* pseudo: GOTO lbl_1000 */ }
            }
            nz_.l.player.swing(InteractionHand.MAIN_HAND);
            this.ay.a(new Object[0]);
            break block35;
lbl_1000:
            // 1 sources

            {
                v24 = nz_.l.player.getOffhandItem().getItem();
            }
            try {
                if (v24 != Items.FIREWORK_ROCKET) break block35;
                v25 = nz_.l.player;
            }
            catch (MatchException v26) {
                throw new RuntimeException(v26);
            }
            v25.swing(InteractionHand.OFF_HAND);
            this.ay.a(new Object[0]);
        }
        v27 = new Object[2];
        v27[1] = var1_1;
        v27[0] = var4_3;
        var21_12.f(v27);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fW fW2) {
        block5: {
            long l;
            long l10;
            block6: {
                long l11;
                long l12 = l11 = bb ^ 0x650EE2909B55L;
                long l13 = l12 ^ 0x4AFC060F17B4L;
                long l14 = l12 ^ 0x7281470CBEA5L;
                long l15 = l12 ^ 0x39B62F020CEBL;
                l10 = l12 ^ 0x39B62F020CEBL;
                l = l12 ^ 0x1F10328E8DC5L;
                int n = pq_.c();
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
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l13;
                    if (!nz_.f(objectArray)) break block6;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l14;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = fW2;
                objectArray2[0] = l15;
                ((py_)this.a(objectArray)).g(objectArray2);
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = fW2;
            objectArray3[0] = l10;
            this.a(objectArray).g(objectArray3);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PrePlayerTickEvent prePlayerTickEvent) {
        block5: {
            long l;
            long l10;
            block6: {
                long l11;
                long l12 = l11 = bb ^ 0x29B327D5600L;
                long l13 = l12 ^ 0x2D69D6E2DAE1L;
                long l14 = l12 ^ 0x151497E173F0L;
                long l15 = l12 ^ 0x383BE3392DDFL;
                l10 = l12 ^ 0x383BE3392DDFL;
                l = l12 ^ 0x7885E2634090L;
                int n = pq_.c();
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
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l13;
                    if (!nz_.f(objectArray)) break block6;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l14;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = prePlayerTickEvent;
                objectArray2[0] = l15;
                ((py_)this.a(objectArray)).d(objectArray2);
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = prePlayerTickEvent;
            objectArray3[0] = l10;
            this.a(objectArray).d(objectArray3);
        }
    }

    @EventHandler
    public void a(PostPlayerTickEvent postPlayerTickEvent) {
        long l = bb ^ 0x3D1804F5C4D2L;
        long l10 = l ^ 0x4706D4EBD242L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        this.a(objectArray).e(new Object[]{postPlayerTickEvent});
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block25: {
            nz_ nz_2;
            long l;
            long l10;
            long l11;
            block26: {
                Object object;
                long l12;
                block24: {
                    CallSite callSite;
                    CallSite callSite2;
                    long l13;
                    block23: {
                        l11 = (Long)objectArray[0];
                        long l14 = l11;
                        long l15 = l14 ^ 0x6DC56EF633CEL;
                        long l16 = l14 ^ 0x3D997572FDFCL;
                        long l17 = l14 ^ 0x2C565FEB15C3L;
                        long l18 = l14 ^ 0x29BDF9589795L;
                        long l19 = l14 ^ 0x142B1EE8BCD2L;
                        l13 = l14 ^ 0x4F16CD47C385L;
                        l12 = l14 ^ 0x521FB1382E2AL;
                        l10 = l14 ^ 0x29BDF9589795L;
                        l = l14 ^ 0x79BA6B6A8FB2L;
                        callSite2 = StringDecryptor.a("r", (long)-484273333495311111L, (long)l11);
                        object = StringDecryptor.a("\u00fd", (Object)lM.x, (Object)new Object[0], (long)-483621644932951852L, (long)l11);
                        if (callSite2 == false) {
                            block21: {
                                try {
                                    if (object == false) break block21;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = l16;
                                objectArray2[0] = false;
                                StringDecryptor.a("\u00fd", (Object)lM.x, (Object)objectArray2, (long)-407551864203720644L, (long)l11);
                            }
                            this.aA = false;
                            this.aB = false;
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l17;
                            object = StringDecryptor.a("r", (Object)objectArray3, (long)-519197867607206807L, (long)l11);
                        }
                        callSite = callSite2;
                        if (l11 < 0L) break block23;
                        if (callSite == false) {
                            block22: {
                                try {
                                    if (object == false) break block22;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                Object[] objectArray4 = new Object[1];
                                objectArray4[0] = l19;
                                Object[] objectArray5 = new Object[1];
                                objectArray5[0] = l18;
                                StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-476870810407184865L, (long)l11), (Object)objectArray5, (long)-339786122631328725L, (long)l11);
                                return;
                            }
                            this.aC.d(new Object[0]);
                            Object[] objectArray6 = new Object[1];
                            objectArray6[0] = l15;
                            object = r1.a(objectArray6);
                        }
                        if (l11 < 0L) break block24;
                        callSite = callSite2;
                    }
                    if (callSite != false) break block24;
                    if (object == false) {
                        return;
                    }
                    if (l11 <= 0L) break block25;
                    nz_2 = this;
                    if (callSite2 != false) break block26;
                    Object[] objectArray7 = new Object[1];
                    objectArray7[0] = l13;
                    object = StringDecryptor.a("\u00fd", (Object)nz_2, (Object)objectArray7, (long)-462507864927528183L, (long)l11);
                }
                if (object == false) {
                    Object[] objectArray8 = new Object[2];
                    objectArray8[1] = this;
                    objectArray8[0] = l12;
                    Object[] objectArray9 = new Object[1];
                    objectArray9[0] = l10;
                    StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)((Object)cX.ControlStrict), (Object)objectArray8, (long)-551516256493547898L, (long)l11), (Object)objectArray9, (long)-278254557265117480L, (long)l11);
                    Object[] objectArray10 = new Object[2];
                    objectArray10[1] = this;
                    objectArray10[0] = l12;
                    Object[] objectArray11 = new Object[1];
                    objectArray11[0] = l10;
                    StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)((Object)cX.Packet), (Object)objectArray10, (long)-551516256493547898L, (long)l11), (Object)objectArray11, (long)-278254557265117480L, (long)l11);
                }
                nz_2 = this;
            }
            Object[] objectArray12 = new Object[1];
            objectArray12[0] = l;
            Object[] objectArray13 = new Object[1];
            objectArray13[0] = l10;
            StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)nz_2, (Object)objectArray12, (long)-338429554924160916L, (long)l11), (Object)objectArray13, (long)-278254557265117480L, (long)l11);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        boolean bl;
        long l;
        block8: {
            long l10;
            long l11;
            long l12;
            long l13;
            block9: {
                long l14;
                long l15 = l14 = bb ^ 0x46ADF07C6774L;
                l13 = l15 ^ 0x1F21F70CD984L;
                l12 = l15 ^ 0x28CC25FECD98L;
                long l16 = l15 ^ 0x695F14E3EB95L;
                long l17 = l15 ^ 0x512255E04284L;
                l11 = l15 ^ 0x191880310073L;
                long l18 = l15 ^ 0x191880310073L;
                l10 = l15 ^ 0x3CB3206271E4L;
                l = l15 ^ 0x670BD9C33C38L;
                this.aB = false;
                int n = pq_.c();
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l16;
                    bl = nz_.f(objectArray);
                    if (n != 0) break block8;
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
                    if (!bl) break block9;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l17;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l18;
                ((py_)this.a(objectArray)).b(objectArray2);
                return;
            }
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l11;
                this.a(objectArray).b(objectArray3);
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = this;
                objectArray4[0] = l13;
                uZ.b(objectArray4);
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l12;
                bl = r1.a(objectArray5);
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        if (bl) {
            Object[] objectArray = new Object[3];
            objectArray[2] = false;
            objectArray[1] = l;
            objectArray[0] = nz_.l.options.keyJump;
            this.a(objectArray);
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
        pq_ pq_2;
        long l;
        block15: {
            boolean bl;
            long l10;
            long l11;
            long l12;
            long l13;
            block14: {
                long l14;
                long l15 = l14 = bb ^ 0x66E2038EA646L;
                l = l15 ^ 0x48DD016E38D5L;
                long l16 = l15 ^ 0x4910E7112AA7L;
                l13 = l15 ^ 0x73B25AF5DF59L;
                long l17 = l15 ^ 0x716DA61283B6L;
                l12 = l15 ^ 0x2A5075BDFCE1L;
                l11 = l15 ^ 0x375909C2114EL;
                l10 = l15 ^ 0x1CFCD390B0D6L;
                long l18 = l15 ^ 0x48DD016E38D5L;
                int n = pq_.c();
                try {
                    if (n != 0) return;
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
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l16;
                    if (!nz_.f(objectArray)) break block14;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l17;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l18;
                objectArray2[0] = fV2;
                ((py_)this.a(objectArray)).i(objectArray2);
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            pq_2 = this.a(objectArray);
            try {
                if (pq_2.c(new Object[0])) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                try {
                    if (!(fV2.c instanceof ClientboundPlayerPositionPacket)) break block15;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l12;
                bl = this.a(objectArray3);
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (bl) return;
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = this;
                objectArray4[0] = l11;
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l13;
                cX.ControlStrict.a(objectArray4).h(objectArray5);
                Object[] objectArray6 = new Object[2];
                objectArray6[1] = this;
                objectArray6[0] = l11;
                Object[] objectArray7 = new Object[1];
                objectArray7[0] = l13;
                cX.Packet.a(objectArray6).h(objectArray7);
                return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = fV2;
        pq_2.i(objectArray);
    }

    @EventHandler(priority=1000)
    public void a(RotationEvent rotationEvent) {
        boolean bl;
        long l;
        long l10;
        long l11;
        long l12;
        block5: {
            long l13;
            block6: {
                long l14;
                long l15 = l14 = bb ^ 0x49D2B9668CFL;
                l12 = l15 ^ 0x5BA0E6638C1DL;
                l13 = l15 ^ 0x2B6FCF09E42EL;
                l11 = l15 ^ 0x5BA0E6638C1DL;
                l10 = l15 ^ 0x13128E0A4D3FL;
                long l16 = l15 ^ 0x482F5DA53268L;
                l = l15 ^ 0x7E83FB887E5FL;
                int n = pq_.b();
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l16;
                    bl = this.a(objectArray);
                    if (n == 0) break block5;
                    if (!bl) break block6;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l13;
            bl = nz_.f(objectArray);
        }
        try {
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = rotationEvent;
                objectArray2[0] = l11;
                ((py_)this.a(objectArray)).j(objectArray2);
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = rotationEvent;
        objectArray3[0] = l12;
        this.a(objectArray).j(objectArray3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler(priority=400)
    public void a(TravelEvent travelEvent) {
        nz_ nz_2;
        long l;
        long l10;
        block5: {
            block6: {
                long l11;
                long l12 = l11 = bb ^ 0x38A4A5F3A0B4L;
                l10 = l12 ^ 0x3380AA919856L;
                long l13 = l12 ^ 0x7416D3C0FA13L;
                l = l12 ^ 0x42BA75EDB624L;
                int n = pq_.c();
                try {
                    nz_2 = this;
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
                Object[] objectArray = new Object[1];
                objectArray[0] = l13;
                if (!nz_2.a(objectArray)) break block6;
                return;
            }
            nz_2 = this;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = travelEvent;
        objectArray2[0] = l10;
        nz_2.a(objectArray).k(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler(priority=3)
    public void a(hb_ hb_2) {
        nz_ nz_2;
        long l;
        long l10;
        block5: {
            block6: {
                long l11;
                long l12 = l11 = bb ^ 0x4EB1C4E3E7L;
                l10 = l12 ^ 0x3DA1A1A61E75L;
                long l13 = l12 ^ 0x4CFCC7F7B940L;
                l = l12 ^ 0x7A5061DAF577L;
                int n = pq_.b();
                try {
                    nz_2 = this;
                    if (n == 0) break block5;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        throw new RuntimeException(matchException2);
                    }
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l13;
                if (nz_2.a(objectArray)) break block6;
                return;
            }
            nz_2 = this;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = hb_2;
        nz_2.a(objectArray).n(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(gE gE2) {
        nz_ nz_2;
        long l;
        long l10;
        block5: {
            block6: {
                long l11;
                long l12 = l11 = bb ^ 0x9DFAC5E6913L;
                l10 = l12 ^ 0x634EEA1F212AL;
                long l13 = l12 ^ 0x456DDA6D33B4L;
                l = l12 ^ 0x73C17C407F83L;
                int n = pq_.c();
                try {
                    nz_2 = this;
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
                Object[] objectArray = new Object[1];
                objectArray[0] = l13;
                if (nz_2.a(objectArray)) break block6;
                return;
            }
            nz_2 = this;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = gE2;
        nz_2.a(objectArray).o(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(gH gH2) {
        nz_ nz_2;
        long l;
        long l10;
        block5: {
            block6: {
                long l11;
                long l12 = l11 = bb ^ 0x2E7EFFA74BA1L;
                l10 = l12 ^ 0x45C79690E2BEL;
                long l13 = l12 ^ 0x62CC89941106L;
                l = l12 ^ 0x54602FB95D31L;
                int n = pq_.c();
                try {
                    nz_2 = this;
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
                Object[] objectArray = new Object[1];
                objectArray[0] = l13;
                if (nz_2.a(objectArray)) break block6;
                return;
            }
            nz_2 = this;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = gH2;
        nz_2.a(objectArray).p(objectArray2);
    }

    @EventHandler(priority=400)
    public void a(gF gF2) {
        boolean bl;
        long l;
        long l10;
        block5: {
            block6: {
                long l11;
                long l12 = l11 = bb ^ 0x223768215922L;
                long l13 = l12 ^ 0x4C56BDA3F3CEL;
                l10 = l12 ^ 0x1E6DB2D3A119L;
                l = l12 ^ 0x5829B83F4FB2L;
                int n = pq_.b();
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l13;
                    bl = r1.a(objectArray);
                    if (n == 0) break block5;
                    if (bl) break block6;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                return;
            }
            bl = nz_.l.player.isFallFlying();
        }
        try {
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l10;
                objectArray2[0] = gF2;
                this.a(objectArray).l(objectArray2);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @EventHandler
    public void a(f0 f02) {
        long l;
        long l10 = l = bb ^ 0x7A6D041D819CL;
        long l11 = l10 ^ 0x2B8DD87D6407L;
        long l12 = l10 ^ 0x73D403970CL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l11;
        objectArray2[0] = f02;
        this.a(objectArray).m(objectArray2);
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean e(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            long l10 = l = bb ^ l;
            long l11 = l10 ^ 0x5D0A69FCD362L;
            long l12 = l10 ^ 0x34E52638CDA8L;
            CallSite callSite = StringDecryptor.a("r", (long)-5097834190773382106L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)-4948442299055566130L, (long)l);
            if (callSite != false) {
                try {
                    if (object == false) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l12;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l11;
                object = StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)x, (Object)objectArray2, (long)-5091348774973719946L, (long)l), (Object)objectArray3, (long)-5072641256821149746L, (long)l);
            }
            if (callSite == false) return (boolean)object;
            if (object != false) {
                object = true;
                return (boolean)object;
            }
        }
        object = false;
        return (boolean)object;
    }

    public static boolean f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = bb ^ l) ^ 0x2B2BE9CA17CL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        boolean bl = StringDecryptor.a("\u00fd", (Object)x, (Object)objectArray2, (long)-8643561524034740672L, (long)l) == cX.Recast;
        return bl;
    }

    public static boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = bb ^ l;
        long l11 = l10 ^ 0x6CD90A35B2D5L;
        long l12 = l10 ^ 0x67514FAC9B12L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        return (boolean)StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)x, (Object)objectArray2, (long)-2404460422965399073L, (long)l), (Object)objectArray3, (long)-2466811667633307165L, (long)l);
    }

    // removed duplicate method

    // removed duplicate method

    static {
        bb = 55168134309620L;
        fb = new HashMap(13);
        x = new nz_();
        ax = false;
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

