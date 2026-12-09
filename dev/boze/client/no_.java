/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.PrePlayerTickEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.cK;
import dev.boze.client.cL;
import dev.boze.client.cM;
import dev.boze.client.cN;
import dev.boze.client.cO;
import dev.boze.client.ct_;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.gc_;
import dev.boze.client.ge_;
import dev.boze.client.gr_;
import dev.boze.client.r1;
import dev.boze.client.uL;
import dev.boze.client.wF;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.SectionPos;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class no_
extends Module {
    public static final no_ x;
    private final DoubleOption y;
    private final ModeOption z;
    private final DoubleOption A;
    private final BooleanOption B;
    private final ModeOption C;
    private final ModeOption D;
    private final ModeOption E;
    private final BooleanOption F;
    private final BooleanOption G;
    private final ModeOption H;
    private final BooleanOption I;
    private int J;
    private ServerboundAcceptTeleportationPacket K;
    private ServerboundMovePlayerPacket.Pos L;
    private final ArrayList M;
    private final ConcurrentHashMap N;
    private int O;
    private int P;
    private int Q;
    private boolean R;
    private int S;
    private int T;
    private int U;
    private boolean V;
    private double W;
    private double X;
    private double Y;
    private final Random Z;
    private static final long ab;
    private static final Map db;
    private static final long lb;

    public no_() {
        long l = ab ^ 0x61462D9B3E0AL;
        long l10 = l ^ 0x53E2DEEEC402L;
        super("PacketFly", "Fly using packets", ModuleCategory.Movement, l10);
        this.y = new DoubleOption("Speed", 1.0, 0.1, 10.0, 0.1, "Speed");
        this.z = new ModeOption("Mode", cM.Factor, "Mode for packet flying");
        this.A = new DoubleOption("Factor", 1.0, 0.1, 10.0, 0.1, "Factor for packetfly", () -> {
            cM cM2;
            Enum enum_;
            long l = ab ^ 0x143FB1753321L;
            String string = ct_.b();
            try {
                enum_ = this.z.a();
                cM2 = cM.Factor;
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
                if (enum_ == cM2) return true;
            }
            try {
                if (this.z.a() != cM.Slow) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.B = new BooleanOption("Thrust", false, "Thrust forwards");
        this.C = new ModeOption("Bounds", cK.World, "Bounds mode");
        this.D = new ModeOption("Type", cO.Down, "Type of bounds packets to send");
        this.E = new ModeOption("Limit", cL.Off, "Limit for packets");
        this.F = new BooleanOption("Conceal", false, "Conceal packet flying");
        this.G = new BooleanOption("AntiKick", true, "Slowly go down to not get kicked");
        this.H = new ModeOption("Phase", cN.Off, "Phase");
        this.I = new BooleanOption("Constrict", false, "Constrict flight");
        this.J = 0;
        this.K = null;
        this.L = null;
        this.M = new ArrayList();
        this.N = new ConcurrentHashMap();
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        this.R = false;
        this.S = 0;
        this.T = 0;
        this.U = 0;
        this.V = false;
        this.W = 0.0;
        this.X = 0.0;
        this.Y = 0.0;
        this.Z = new Random();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gr_ gr_2) {
        long l;
        block11: {
            boolean bl;
            long l10;
            long l11 = l10 = ab ^ 0x71133C934D8DL;
            long l12 = l11 ^ 0x683D9DD3BA51L;
            l = l11 ^ 0x386186577463L;
            String string = ct_.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                bl = r1.a(objectArray);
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
                if (!bl) break block11;
                if (!(no_.l.gui.screen() instanceof LevelLoadingScreen)) return;
            }
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = false;
        this.n(objectArray);
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    private void a(PrePlayerTickEvent var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [168[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        ServerboundMovePlayerPacket.Pos pos;
        CallSite callSite;
        Vec3 vec3;
        CallSite callSite2;
        boolean bl;
        long l;
        block31: {
            no_ no_2;
            block30: {
                long l10;
                double d;
                double d9;
                double d10;
                block28: {
                    d10 = (Double)objectArray[0];
                    d9 = (Double)objectArray[1];
                    d = (Double)objectArray[2];
                    l = (Long)objectArray[3];
                    bl = (Boolean)objectArray[4];
                    l10 = (l = ab ^ l) ^ 0x3C07240795FAL;
                    callSite2 = StringDecryptor.a("r", (long)4034851692979181582L, (long)l);
                    no_ no_3 = this;
                    if (callSite2 != null) {
                        try {
                            if (no_3.K == null) break block28;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        no_.l.player.connection.send(this.K);
                        no_3 = this;
                    }
                    no_3.K = null;
                }
                vec3 = new Vec3(no_.l.player.getX() + d10, no_.l.player.getY() + d9, no_.l.player.getZ() + d);
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = d;
                objectArray2[2] = d9;
                objectArray2[1] = l10;
                objectArray2[0] = d10;
                callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)3888400087460591910L, (long)l);
                pos = new ServerboundMovePlayerPacket.Pos(vec3.x, vec3.y, vec3.z, no_.l.player.onGround(), no_.l.player.horizontalCollision);
                this.M.add(pos);
                no_.l.player.connection.send(pos);
                no_2 = this;
                if (callSite2 != null) {
                    block29: {
                        try {
                            if (no_2.E.a() == cL.Tick) break block29;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        no_2 = this;
                        if (l < 0L) break block30;
                        if (no_2.E.a() != cL.Both) break block31;
                    }
                    no_2 = this;
                }
            }
            if (no_2.S == 0) {
                return;
            }
        }
        ServerboundMovePlayerPacket.Pos pos2 = new ServerboundMovePlayerPacket.Pos(((Vec3)((Object)callSite)).x, ((Vec3)((Object)callSite)).y, ((Vec3)((Object)callSite)).z, no_.l.player.onGround(), no_.l.player.horizontalCollision);
        this.M.add(pos2);
        no_.l.player.connection.send(pos2);
        boolean bl2 = this.I.a();
        if (l >= 0L && callSite2 != null) {
            if (bl2) {
                int n = 0;
                block20: while (n <= 0) {
                    pos = new ServerboundMovePlayerPacket.Pos(vec3.x, vec3.y, vec3.z, no_.l.player.onGround(), no_.l.player.horizontalCollision);
                    this.M.add(pos);
                    no_.l.player.connection.send(pos);
                    ++n;
                    do {
                        CallSite callSite3 = callSite2;
                        if (l > 0L) {
                            if (callSite3 == null) return;
                            callSite3 = callSite2;
                        }
                        if (callSite3 != null) continue block20;
                    } while (l < 0L);
                }
            }
            bl2 = bl;
        }
        if (!bl2) return;
        ++this.J;
        this.N.put(this.J, new wF(vec3.x, vec3.y, vec3.z, System.currentTimeMillis()));
        this.K = new ServerboundAcceptTeleportationPacket(this.J);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private double b(Object[] objectArray) {
        int n;
        int n10;
        block5: {
            long l = (Long)objectArray[0];
            l = ab ^ l;
            n10 = this.Z.nextInt(0);
            n10 += 70;
            CallSite callSite = StringDecryptor.a("r", (long)-2858719689376942173L, (long)l);
            n = this.Z.nextBoolean();
            if (callSite == null) return n;
            if (n == 0) break block5;
            return n10;
        }
        n = -n10;
        return n;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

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
        long l13 = l10 ^ 0x47EF06A5263FL;
        CallSite callSite = StringDecryptor.a("r", (long)-452416080885410232L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        boolean bl = r1.a(objectArray2);
        if (callSite != null) {
            block6: {
                try {
                    if (bl) break block6;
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
            this.M.clear();
            this.N.clear();
            this.J = 0;
            this.P = 0;
            this.Q = 0;
            this.O = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.W = 0.0;
            this.X = 0.0;
            this.Y = 0.0;
            this.V = false;
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l13;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l13;
            this.L = new ServerboundMovePlayerPacket.Pos((double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-354738897063983093L, (long)l), 1.0, (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-354738897063983093L, (long)l), no_.l.player.onGround(), no_.l.player.horizontalCollision);
            bl = this.M.add(this.L);
        }
        no_.l.player.connection.send(this.L);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        block5: {
            LocalPlayer localPlayer;
            long l = ab ^ 0x31E284BE3A44L;
            String string = ct_.b();
            try {
                localPlayer = no_.l.player;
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
                if (localPlayer == null) break block5;
            }
            no_.l.player.setDeltaMovement(Vec3.ZERO);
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
        ClientboundPlayerPositionPacket clientboundPlayerPositionPacket;
        long l;
        block49: {
            boolean bl;
            block50: {
                boolean bl2;
                long l10 = ab ^ 0x2B43A6F31B2AL;
                l = l10 ^ 0x7565E7955143L;
                String string = ct_.b();
                try {
                    bl2 = fV2.c instanceof ClientboundPlayerPositionPacket;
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
                    if (!bl2) return;
                }
                boolean bl3 = no_.l.gui.screen() instanceof LevelLoadingScreen;
                try {
                    if (bl3) {
                        this.J = 0;
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)fV2.c;
                try {
                    try {
                        if (!no_.l.player.isAlive()) break block49;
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
                        try {
                            throw new RuntimeException(matchException3);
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
                }
                {
                    if (this.J > 0) break block50;
                }
                this.J = clientboundPlayerPositionPacket.id();
                break block49;
            }
            try {
                try {
                    if (this.z.a() == cM.Setback) break block49;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException6) {
                    try {
                        throw new RuntimeException(matchException6);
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
            }
            {
                boolean bl4 = no_.l.level.hasChunk(SectionPos.posToSectionCoord(clientboundPlayerPositionPacket.change().position().x), SectionPos.posToSectionCoord(clientboundPlayerPositionPacket.change().position().z));
                if (!bl4) break block49;
            }
            boolean bl5 = this.N.containsKey(clientboundPlayerPositionPacket.id());
            if (!bl5) break block49;
            Vec3 vec3 = (Vec3)this.N.get(clientboundPlayerPositionPacket.id());
            try {
                try {
                    if (vec3.x != clientboundPlayerPositionPacket.change().position().x) break block49;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException9) {
                    try {
                        throw new RuntimeException(matchException9);
                    }
                    catch (MatchException matchException10) {
                        throw new RuntimeException(matchException10);
                    }
                }
            }
            {
                double d = vec3.y - clientboundPlayerPositionPacket.change().position().y;
                if ((d == 0.0 ? 0 : (d > 0.0 ? 1 : -1)) != false) break block49;
            }
            try {
                try {
                    double d = vec3.z - clientboundPlayerPositionPacket.change().position().z;
                    if ((d == 0.0 ? 0 : (d > 0.0 ? 1 : -1)) != false) break block49;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                this.N.remove(clientboundPlayerPositionPacket.id());
                fV2.a(new Object[0]);
                bl = this.F.a();
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (!bl) return;
                no_.l.player.setPos(clientboundPlayerPositionPacket.change().position().x, clientboundPlayerPositionPacket.change().position().y, clientboundPlayerPositionPacket.change().position().z);
                return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = clientboundPlayerPositionPacket;
        uL.a(objectArray);
        this.J = clientboundPlayerPositionPacket.id();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gc_ gc_2) {
        no_ no_2;
        block59: {
            cM cM2;
            Enum enum_;
            block54: {
                double d;
                double d9;
                Vec3 vec3;
                Vec3 vec32;
                int n;
                long l;
                block56: {
                    block55: {
                        long l10 = ab ^ 0x1563DC66E102L;
                        l = l10 ^ 0x392FBB50D092L;
                        String string = ct_.b();
                        try {
                            if (this.z.a() != cM.Slow) break block54;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        double d10 = this.A.a(new Object[0]);
                        n = (int)Math.floor(d10);
                        double d11 = d10 - (double)n;
                        try {
                            if (!(Math.random() < d11)) break block55;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        ++n;
                    }
                    try {
                        try {
                            if (!this.B.a().booleanValue()) break block56;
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
                        if (this.S != 1) break block56;
                    }
                    ++n;
                }
                for (int i = 1; i <= n; ++i) {
                    block58: {
                        block57: {
                            no_ no_3;
                            try {
                                try {
                                    no_3 = this;
                                }
                                catch (MatchException matchException) {
                                    throw new RuntimeException(matchException);
                                }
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
                                if (no_3.F.a().booleanValue()) break block57;
                            }
                            no_.l.player.setDeltaMovement(this.W, this.X, this.Y);
                        }
                        Object[] objectArray = new Object[5];
                        objectArray[4] = true;
                        objectArray[3] = l;
                        objectArray[2] = this.Y;
                        objectArray[1] = this.X;
                        objectArray[0] = this.W;
                        this.a(objectArray);
                        try {
                            try {
                                if (this.E.a() == cL.Tick) break block58;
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
                            if (this.E.a() != cL.Both) continue;
                        }
                    }
                    try {
                        if (this.S != 0) continue;
                        break;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                }
                this.W = no_.l.player.getDeltaMovement().x();
                this.X = no_.l.player.getDeltaMovement().y();
                try {
                    Vec3 vec33;
                    this.Y = no_.l.player.getDeltaMovement().z();
                    gc_ gc_3 = gc_2;
                    vec32 = vec33;
                    vec3 = vec33;
                    d9 = 0.0;
                    d = no_.l.options.keyJump.isDown() ? 0.05 : 0.0;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                vec32(d9, d, 0.0);
                gc_3.e = vec3;
                return;
            }
            try {
                enum_ = this.z.a();
                cM2 = cM.Setback;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (enum_ == cM2) break block59;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException7) {
                    throw new RuntimeException(matchException7);
                }
            }
            {
                if (this.J > 0) break block59;
            }
            return;
        }
        try {
            gc_2.e = this.F.a() != false ? Vec3.ZERO : new Vec3(this.W, this.X, this.Y);
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException8) {
                throw new RuntimeException(matchException8);
            }
        }
        try {
            no_2 = this;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException9) {
                throw new RuntimeException(matchException9);
            }
        }
        {
            if (no_2.H.a() == cN.Off) return;
        }
        try {
            if (!this.b(new Object[0])) return;
            no_.l.player.noPhysics = true;
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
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
    private void a(fW var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        Object var5_4 = null;
        block17: {
            var2_2 = no_.ab ^ 45302009505107L;
            var4_3 = ct_.b();
            try {
                v0 = var1_1.c instanceof ServerboundMovePlayerPacket;
            }
            catch (MatchException v1) {
                try {
                    throw new RuntimeException(v1);
                }
                catch (MatchException v2) {
                    try {
                        throw new RuntimeException(v2);
                    }
                    catch (MatchException v3) {
                        throw new RuntimeException(v3);
                    }
                }
            }
            {
                if (v0 == false) return;
                v4 = var1_1.c instanceof ServerboundMovePlayerPacket.Pos;
            }
            if (!v4) { /* pseudo: GOTO lbl52 */ }
            var5_4 = (ServerboundMovePlayerPacket)var1_1.c;
            try {
                v5 = this.M.contains(var5_4);
            }
            catch (MatchException v6) {
                try {
                    throw new RuntimeException(v6);
                }
                catch (MatchException v7) {
                    throw new RuntimeException(v7);
                }
            }
            {
                if (!v5) { /* pseudo: GOTO lbl43 */ }
            }
            this.M.remove(var5_4);
            try {
                break block17;
lbl43:
                // 1 sources

                var1_1.a(new Object[0]);
            }
            catch (MatchException v8) {
                throw new RuntimeException(v8);
            }
        }
        try {
            return;
lbl52:
            // 1 sources

            v9 = var1_1;
        }
        catch (MatchException v10) {
            throw new RuntimeException(v10);
        }
        v9.a(new Object[0]);
    }

    @EventHandler
    public void a(ge_ ge_2) {
        ge_2.a(new Object[0]);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        ab = 76294218726340L;
        db = new HashMap(13);
        long l = ab ^ 0x3A806AAAB8C2L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -6559245422434767145L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                lb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new no_();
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

