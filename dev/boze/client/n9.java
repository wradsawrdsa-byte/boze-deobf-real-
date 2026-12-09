/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.dA;
import dev.boze.client.di_;
import dev.boze.client.fV;
import dev.boze.client.gS;
import dev.boze.client.gT;
import dev.boze.client.ob_;
import dev.boze.client.qj_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.r1;
import dev.boze.client.rt_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class n9
extends Module {
    public static final n9 x;
    public final BooleanOption y;
    public final rt_ z;
    public final BooleanOption A;
    public final rt_ B;
    public final BooleanOption C;
    public final rt_ D;
    public final BooleanOption E;
    public final rt_ F;
    public final BooleanOption G;
    public final rt_ H;
    public final FloatOption I;
    public final FloatOption J;
    public final FloatOption K;
    private final BooleanOption L;
    private final IntOption M;
    public final BooleanOption N;
    public final rt_ O;
    public final BooleanOption P;
    public final rt_ Q;
    public final rt_ R;
    public final BooleanOption S;
    public final FloatOption T;
    public final IntOption U;
    public final rt_ V;
    public final BooleanOption W;
    public final rt_ X;
    public final BooleanOption Y;
    public final rt_ Z;
    public final BooleanOption aa;
    public final rt_ ab;
    public final BooleanOption ac;
    public final rt_ ad;
    public final BooleanOption ae;
    public final rt_ af;
    public final BooleanOption ag;
    public final rt_ ah;
    private final BooleanOption ai;
    private final rt_ aj;
    public final BooleanOption ak;
    public final FloatOption al;
    public final FloatOption am;
    public final FloatOption an;
    public final FloatOption ao;
    public final FloatOption ap;
    public final FloatOption aq;
    public final FloatOption ar;
    public final FloatOption as;
    public final FloatOption at;
    public final FloatOption au;
    public final FloatOption av;
    public final FloatOption aw;
    public final Random ax;
    private boolean ay;
    private int az;
    private boolean aA;
    private int aB;
    private boolean aC;
    private int aD;
    private boolean aE;
    private int aF;
    private final Timer aG;
    private long aH;
    private long aI;
    private static final long bb;
    private static final Map fb;

    public n9() {
        long l;
        long l10 = l = bb ^ 0x536B8A2CB985L;
        long l11 = l10 ^ 0x37B4245A79EL;
        long l12 = l10 ^ 0x617BDB60F8F6L;
        int n = (int)(l12 >>> 32);
        int n10 = (int)(l12 << 32 >>> 48);
        int n11 = (int)(l12 << 48 >>> 48);
        long l13 = l10 ^ 0x1F4D05BFFADL;
        long l14 = l10 ^ 0x2AC608A5FEA0L;
        int n12 = (int)(l14 >>> 32);
        int n13 = (int)(l14 << 32 >>> 48);
        int n14 = (int)(l14 << 48 >>> 48);
        super("WorldTweaks", "Change tint and more for various world renders", ModuleCategory.Render, l13);
        this.y = new BooleanOption("Players", false, "Tint players");
        this.z = new rt_(l11, "Color", qx_.j, "Color for players", (Option)this.y);
        this.A = new BooleanOption("Friends", false, "Tint friends");
        this.B = new rt_(l11, "Color", qx_.j, "Color for friends", (Option)this.A);
        this.C = new BooleanOption("Animals", false, "Tint animals");
        this.D = new rt_(l11, "Color", qx_.j, "Color for animals", (Option)this.C);
        this.E = new BooleanOption("Monsters", false, "Tint monsters");
        this.F = new rt_(l11, "Color", qx_.j, "Color for monsters", (Option)this.E);
        this.G = new BooleanOption("Crystals", false, "Tint end crystals");
        this.H = new rt_(l11, "Color", qx_.j, "Color for end crystals", (Option)this.G);
        this.I = new FloatOption("Scale", 1.0f, -5.0f, 5.0f, n, 0.1f, "Scale for crystals", (short)n10, this.G, n11);
        this.J = new FloatOption("Spin", 1.0f, -5.0f, 5.0f, n, 0.1f, "Spin multiplier for crystals", (short)n10, this.G, n11);
        this.K = new FloatOption("Bounce", 1.0f, -5.0f, 5.0f, n, 0.1f, "Bounce multiplier for crystals", (short)n10, this.G, n11);
        this.L = new BooleanOption("TimeChanger", false, "Change time");
        this.M = new IntOption(n12, (short)n13, "Time", 0, (char)n14, -24000, 24000, 1, "Time", this.L);
        this.N = new BooleanOption("Fog", false, "Tint fog", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x2CEB7DBFAFC7L;
                    long l10 = l ^ 0xA3922C3D14AL;
                    int n = di_.b();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l10;
                        bl = ob_.A(objectArray);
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
        this.O = new rt_(l11, "Color", qx_.j, "Fog tint color", (Option)this.N);
        this.P = new BooleanOption("Sky", false, "Tint the sky");
        this.Q = new rt_(l11, "Overworld", qx_.j, "Overworld sky color", (Option)this.P);
        this.R = new rt_(l11, "End", qx_.j, "End sky color", (Option)this.P);
        this.S = new BooleanOption("Stars", false, "Tint and/or bloom the night-sky stars");
        this.T = new FloatOption("Scale", 1.0f, 0.1f, 5.0f, n, 0.1f, "Star size multiplier", (short)n10, this.S, n11);
        this.U = new IntOption(n12, (short)n13, "Bloom", 0, (char)n14, 0, 6, 1, "Star bloom blur passes\nSet to 0 to disable bloom\n", this.S);
        this.V = new rt_(l11, "Color", qx_.a, "Star tint color", (Option)this.S);
        this.W = new BooleanOption("Lightning", false, "Tint lightning");
        this.X = new rt_(l11, "Color", qx_.j, "Lightning tint color", (Option)this.W);
        this.Y = new BooleanOption("Blocks", false, "Tint blocks");
        this.Z = new rt_(l11, "Color", qx_.j, "Block tint color", (Option)this.Y);
        this.aa = new BooleanOption("Water", false, "Tint water");
        this.ab = new rt_(l11, "Color", qx_.j, "Water tint color", (Option)this.aa);
        this.ac = new BooleanOption("Lava", false, "Tint lava");
        this.ad = new rt_(l11, "Color", qx_.j, "Lava tint color", (Option)this.ac);
        this.ae = new BooleanOption("Grass", false, "Tint grass");
        this.af = new rt_(l11, "Color", qx_.j, "Grass tint color", (Option)this.ae);
        this.ag = new BooleanOption("Foliage", false, "Tint foliage (leaves)\nWorks on leaves with dynamic color (i.e. Oak)\nWon't work on static colored leaves (i.e. Spruce)\n");
        this.ah = new rt_(l11, "Color", qx_.j, "Foliage tint color", (Option)this.ag);
        this.ai = new BooleanOption("Screen", false, "Tint the screen");
        this.aj = new rt_(l11, "Color", qx_.j, "Screen tint color", (Option)this.ai);
        this.ak = new BooleanOption("PopParticles", false, "Tint totem pop particles");
        this.al = new FloatOption("YellowR", 0.8f, 0.0f, 1.0f, n, 0.1f, "Redness for yellow particles", (short)n10, this.ak, n11);
        this.am = new FloatOption("YellowRRand", 0.25f, 0.0f, 1.0f, n, 0.05f, "Randomness for redness of yellow particles", (short)n10, this.ak, n11);
        this.an = new FloatOption("YellowG", 0.9f, 0.0f, 1.0f, n, 0.1f, "Greenness for yellow particles", (short)n10, this.ak, n11);
        this.ao = new FloatOption("YellowGRand", 0.33f, 0.0f, 1.0f, n, 0.05f, "Randomness for greenness of yellow particles", (short)n10, this.ak, n11);
        this.ap = new FloatOption("YellowB", 0.2f, 0.0f, 1.0f, n, 0.1f, "Blueness for yellow particles", (short)n10, this.ak, n11);
        this.aq = new FloatOption("YellowBRand", 1.0f, 0.0f, 1.0f, n, 0.05f, "Randomness for blueness of yellow particles", (short)n10, this.ak, n11);
        this.ar = new FloatOption("GreenR", 0.3f, 0.0f, 1.0f, n, 0.1f, "Redness for green particles", (short)n10, this.ak, n11);
        this.as = new FloatOption("GreenRRand", 0.66f, 0.0f, 1.0f, n, 0.05f, "Randomness for redness of green particles", (short)n10, this.ak, n11);
        this.at = new FloatOption("GreenG", 0.7f, 0.0f, 1.0f, n, 0.1f, "Greenness for green particles", (short)n10, this.ak, n11);
        this.au = new FloatOption("GreenGRand", 0.42f, 0.0f, 1.0f, n, 0.05f, "Randomness for greenness of green particles", (short)n10, this.ak, n11);
        this.av = new FloatOption("GreenB", 0.2f, 0.0f, 1.0f, n, 0.1f, "Blueness for green particles", (short)n10, this.ak, n11);
        this.aw = new FloatOption("GreenBRand", 1.0f, 0.0f, 1.0f, n, 0.05f, "Randomness for blueness of green particles", (short)n10, this.ak, n11);
        this.ax = new Random();
        this.aG = new Timer();
        this.L.f(new Object[]{bl -> {
            block14: {
                boolean bl2;
                int n;
                block13: {
                    long l = bb ^ 0x13E85886059BL;
                    n = di_.c();
                    try {
                        if (n9.l.level == null) return;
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
                        bl2 = this.m(new Object[0]);
                        if (n == 0) break block13;
                        if (!bl2) return;
                    }
                    bl2 = bl;
                }
                try {
                    if (!bl2) break block14;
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
                    this.aH = n9.l.level.getGameTime();
                    this.aI = n9.l.level.getOverworldClockTime();
                    if (n != 0) return;
                }
            }
            n9.l.level.setTimeFromServer(this.aH);
        }});
        this.O.o = true;
        this.O.h(new Object[]{dA.SIMPLE});
        this.Q.o = true;
        this.R.o = true;
        this.X.o = true;
        this.X.h(new Object[]{dA.STATIC});
        this.Z.o = true;
        this.Z.h(new Object[]{dA.STATIC});
        this.ab.o = true;
        this.ab.h(new Object[]{dA.STATIC});
        this.ad.o = true;
        this.ad.h(new Object[]{dA.STATIC});
        this.af.o = true;
        this.af.h(new Object[]{dA.STATIC});
        this.ah.o = true;
        this.ah.h(new Object[]{dA.STATIC});
        this.z.o = true;
        this.z.h(new Object[]{dA.SIMPLE});
        this.B.o = true;
        this.B.h(new Object[]{dA.SIMPLE});
        this.D.o = true;
        this.D.h(new Object[]{dA.SIMPLE});
        this.F.o = true;
        this.F.h(new Object[]{dA.SIMPLE});
        this.H.o = true;
        this.H.h(new Object[]{dA.SIMPLE});
        this.V.o = true;
        this.V.h(new Object[]{dA.SIMPLE});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = bb ^ l) ^ 0x5B2F520C5AC1L;
        CallSite callSite = StringDecryptor.a("r", (long)8519629620776938087L, (long)l);
        boolean bl = livingEntity instanceof Player;
        if (callSite == false) {
            block25: {
                try {
                    if (!bl) break block25;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l10;
                objectArray2[0] = livingEntity;
                CallSite callSite2 = StringDecryptor.a("r", (Object)objectArray2, (long)8541009835112301090L, (long)l);
                if (callSite2 == false) return this.y.a();
                return this.A.a();
            }
            bl = livingEntity instanceof Animal;
        }
        CallSite callSite3 = callSite;
        if (l >= 0L) {
            if (callSite3 == false) {
                try {
                    if (bl) {
                        return this.C.a();
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = livingEntity instanceof Enemy;
            }
            callSite3 = callSite;
        }
        if (callSite3 != false) return bl;
        try {
            if (!bl) return false;
            return this.E.a();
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        CallSite callSite = StringDecryptor.a("r", (long)-474428359885655311L, (long)l);
        Minecraft minecraft = n9.l;
        if (l > 0L && callSite != false) {
            block7: {
                try {
                    if (minecraft.levelRenderer == null) break block7;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                n9.l.levelExtractor.allChanged();
            }
            minecraft = n9.l;
        }
        if (minecraft.level == null) return;
        this.aH = n9.l.level.getGameTime();
        this.aI = n9.l.level.getOverworldClockTime();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        Minecraft minecraft;
        block10: {
            block11: {
                long l = bb ^ 0x51D92DBC8664L;
                int n = di_.b();
                try {
                    minecraft = n9.l;
                    if (n != 0) break block10;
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
                    if (minecraft.levelRenderer == null) break block11;
                }
                n9.l.levelExtractor.allChanged();
            }
            minecraft = l;
        }
        try {
            if (minecraft.level == null) return;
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
            if (this.L.a() == false) return;
        }
        n9.l.level.setTimeFromServer(this.aH);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gT gT2) {
        boolean bl;
        long l;
        long l10;
        block62: {
            boolean bl2;
            block60: {
                block61: {
                    boolean bl3;
                    int n;
                    block59: {
                        boolean bl4;
                        block57: {
                            block58: {
                                boolean bl5;
                                block56: {
                                    boolean bl6;
                                    block54: {
                                        block55: {
                                            boolean bl7;
                                            block53: {
                                                boolean bl8;
                                                block51: {
                                                    block52: {
                                                        boolean bl9;
                                                        block50: {
                                                            long l11;
                                                            long l12 = l11 = bb ^ 0x5D7D44D694D4L;
                                                            l10 = l12 ^ 0x46FDCB01AF1BL;
                                                            l = l12 ^ 0xD48862263E0L;
                                                            long l13 = l12 ^ 0x67F5DF854555L;
                                                            n = di_.b();
                                                            try {
                                                                if (n9.l.levelRenderer == null) return;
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
                                                                Object[] objectArray = new Object[2];
                                                                objectArray[1] = 1000.0;
                                                                objectArray[0] = l13;
                                                                bl9 = this.aG.a(objectArray);
                                                                if (n != 0) break block50;
                                                            }
                                                            if (!bl9) {
                                                                return;
                                                            }
                                                            bl9 = false;
                                                        }
                                                        bl = bl9;
                                                        try {
                                                            bl8 = this.ay;
                                                            if (n != 0) break block51;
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
                                                                    throw new RuntimeException(matchException4);
                                                                }
                                                            }
                                                        }
                                                        {
                                                            if (bl8 != this.Y.a()) break block52;
                                                            Object[] objectArray = new Object[1];
                                                            objectArray[0] = l10;
                                                            Object[] objectArray2 = new Object[2];
                                                            objectArray2[1] = Float.valueOf(this.Z.a((Object[])new Object[0]).c);
                                                            objectArray2[0] = l;
                                                            if (this.az == this.Z.a((Object[])new Object[0]).b.a(objectArray).f(objectArray2)) break block53;
                                                        }
                                                    }
                                                    bl8 = true;
                                                }
                                                bl = bl8;
                                            }
                                            try {
                                                bl6 = this.aA;
                                                if (n != 0) break block54;
                                                bl7 = this.ac.a();
                                            }
                                            catch (MatchException matchException) {
                                                throw new RuntimeException(matchException);
                                            }
                                            try {
                                                if (bl6 != bl7) break block55;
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
                                                Object[] objectArray = new Object[1];
                                                objectArray[0] = l10;
                                                Object[] objectArray3 = new Object[2];
                                                objectArray3[1] = Float.valueOf(this.ad.a((Object[])new Object[0]).c);
                                                objectArray3[0] = l;
                                                if (this.aB == this.ad.a((Object[])new Object[0]).b.a(objectArray).f(objectArray3)) break block56;
                                            }
                                        }
                                        bl6 = true;
                                    }
                                    bl = bl6;
                                }
                                try {
                                    bl4 = this.aC;
                                    if (n != 0) break block57;
                                    bl5 = this.aa.a();
                                }
                                catch (MatchException matchException) {
                                    throw new RuntimeException(matchException);
                                }
                                try {
                                    if (bl4 != bl5) break block58;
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
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l10;
                                    Object[] objectArray4 = new Object[2];
                                    objectArray4[1] = Float.valueOf(this.ab.a((Object[])new Object[0]).c);
                                    objectArray4[0] = l;
                                    if (this.aD == this.ab.a((Object[])new Object[0]).b.a(objectArray).f(objectArray4)) break block59;
                                }
                            }
                            bl4 = true;
                        }
                        bl = bl4;
                    }
                    try {
                        bl2 = this.aE;
                        if (n != 0) break block60;
                        bl3 = this.ae.a();
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        if (bl2 != bl3) break block61;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException7) {
                            try {
                                throw new RuntimeException(matchException7);
                            }
                            catch (MatchException matchException8) {
                                throw new RuntimeException(matchException8);
                            }
                        }
                    }
                    {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l10;
                        Object[] objectArray5 = new Object[2];
                        objectArray5[1] = Float.valueOf(this.af.a((Object[])new Object[0]).c);
                        objectArray5[0] = l;
                        if (this.aF == this.af.a((Object[])new Object[0]).b.a(objectArray).f(objectArray5)) break block62;
                    }
                }
                bl2 = true;
            }
            bl = bl2;
        }
        try {
            if (bl) {
                n9.l.levelExtractor.allChanged();
                this.aG.a(new Object[0]);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        this.ay = this.Y.a();
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = Float.valueOf(this.Z.a((Object[])new Object[0]).c);
        objectArray6[0] = l;
        this.az = this.Z.a((Object[])new Object[0]).b.a(objectArray).f(objectArray6);
        this.aA = this.ac.a();
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l10;
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = Float.valueOf(this.ad.a((Object[])new Object[0]).c);
        objectArray8[0] = l;
        this.aB = this.ad.a((Object[])new Object[0]).b.a(objectArray7).f(objectArray8);
        this.aC = this.aa.a();
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l10;
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = Float.valueOf(this.ab.a((Object[])new Object[0]).c);
        objectArray10[0] = l;
        this.aD = this.ab.a((Object[])new Object[0]).b.a(objectArray9).f(objectArray10);
        this.aE = this.ae.a();
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l10;
        Object[] objectArray12 = new Object[2];
        objectArray12[1] = Float.valueOf(this.af.a((Object[])new Object[0]).c);
        objectArray12[0] = l;
        this.aF = this.af.a((Object[])new Object[0]).b.a(objectArray11).f(objectArray12);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=-190)
    private void a(gS gS2) {
        block6: {
            long l;
            block5: {
                long l10;
                long l11 = l10 = bb ^ 0x7E8D523C626BL;
                l = l11 ^ 0x491FAEAD354CL;
                long l12 = l11 ^ 0x2E6D560BFDB4L;
                int n = di_.c();
                try {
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
                {
                    if (!this.ai.a().booleanValue()) break block6;
                }
                qj_.c(new Object[0]);
                Object[] objectArray = new Object[6];
                objectArray[5] = this.aj.a(new Object[0]);
                objectArray[4] = (double)n9.l.getWindow().getGuiScaledHeight();
                objectArray[3] = (double)n9.l.getWindow().getGuiScaledWidth();
                objectArray[2] = 0.0;
                objectArray[1] = l12;
                objectArray[0] = 0.0;
                qj_.g(objectArray);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            qj_.d(objectArray);
        }
    }

    @EventHandler
    public void a(RotationEvent rotationEvent) {
        long l = bb ^ 0x784E5B44275FL;
        try {
            if (rotationEvent.a(new Object[0]) == RotationMode.Grim) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (this.L.a().booleanValue()) {
                n9.l.level.setTimeFromServer(this.M.a(new Object[0]).intValue());
            }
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
    private void a(fV fV2) {
        boolean bl;
        block11: {
            int n;
            block10: {
                long l = bb ^ 0x6083246E2B68L;
                long l10 = l ^ 0x19962C2C6094L;
                n = di_.c();
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    bl = r1.a(objectArray);
                    if (n == 0) break block10;
                    if (!bl) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = fV2.c instanceof ClientboundSetTimePacket;
            }
            try {
                if (n == 0) break block11;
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
                if (!bl) return;
            }
            this.aH = ((ClientboundSetTimePacket)fV2.c).gameTime();
            this.aI = n9.l.level.getOverworldClockTime();
            bl = this.L.a();
        }
        try {
            if (!bl) return;
            fV2.b(new Object[]{true});
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    static {
        bb = 41060034971620L;
        fb = new HashMap(13);
        x = new n9();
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

