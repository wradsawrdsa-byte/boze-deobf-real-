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
import dev.boze.client.PostPlayerTickEvent;
import dev.boze.client.PrePlayerTickEvent;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.a__;
import dev.boze.client.cQ;
import dev.boze.client.ct_;
import dev.boze.client.dN;
import dev.boze.client.dP;
import dev.boze.client.fV;
import dev.boze.client.gH;
import dev.boze.client.gc_;
import dev.boze.client.gf_;
import dev.boze.client.lM;
import dev.boze.client.lc_;
import dev.boze.client.lg_;
import dev.boze.client.mixin.FireworkRocketEntityAccessor;
import dev.boze.client.nz_;
import dev.boze.client.r1;
import dev.boze.client.sx_;
import dev.boze.client.sy_;
import dev.boze.client.t1;
import dev.boze.client.t9;
import dev.boze.client.tB;
import dev.boze.client.tc_;
import dev.boze.client.tr_;
import dev.boze.client.uf_;
import dev.boze.client.wc_;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ClientboundPingPacket;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ClientboundRemoveEntitiesPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class nr_
extends Module {
    public static nr_ x;
    private final BooleanOption y;
    private final DoubleOption z;
    private final ModeOption A;
    private final IntOption B;
    private final BooleanOption C;
    private final ModeOption D;
    private final BooleanOption E;
    private final DoubleOption F;
    private final IntOption G;
    private final FloatOption H;
    private final ModeOption I;
    private final BooleanOption J;
    private final DoubleOption K;
    private final IntOption L;
    private final IntOption M;
    private final LinkedList N;
    private final LinkedList O;
    private final Timer P;
    private final Timer Q;
    private final Timer R;
    private Vec3 S;
    private final sx_ T;
    private final tc_ U;
    private boolean V;
    private static final long W;
    private static final Map Z;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = W ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)2944470002828527404L, (long)l);
        boolean bl = this.L.a(new Object[0]).intValue();
        if (callSite != null) {
            try {
                if (bl <= false) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = this.y.a();
        }
        if (callSite == null) return bl;
        if (bl) return false;
        return true;
    }

    private nr_() {
        long l;
        long l10 = l = W ^ 0x7732E736F56DL;
        long l11 = l10 ^ 0x1452CA58400EL;
        long l12 = l10 ^ 0x6BF2DAF14CC0L;
        long l13 = l10 ^ 0x496A7406E0CL;
        long l14 = l10 ^ 0x56A88341FC78L;
        int n = (int)(l14 >>> 32);
        int n10 = (int)(l14 << 32 >>> 48);
        int n11 = (int)(l14 << 48 >>> 48);
        long l15 = l10 ^ 0x7462AA492033L;
        long l16 = l10 ^ 0x47E243C3EB60L;
        long l17 = l10 ^ 0x74E8FEA3D48CL;
        long l18 = l10 ^ 0x4015917717D6L;
        long l19 = l10 ^ 0x3627887AFB23L;
        long l20 = l10 ^ 0x1D155084FA2EL;
        int n12 = (int)(l20 >>> 32);
        int n13 = (int)(l20 << 32 >>> 48);
        int n14 = (int)(l20 << 48 >>> 48);
        super("RocketTweaks", "Tweaks for firework rockets", ModuleCategory.Movement, l19);
        this.y = new BooleanOption("GrimBoost", false, "Ride Grim's firework window while flying normally\nGoes where you look, faster than the rocket alone\nKeeps a rocket live the way ElytraFly GrimRocket does\nPauses while ElytraFly or ElytraMace is on, or another module rotates\n");
        this.z = new DoubleOption("GrimSpeed", 6.0, 0.5, 10.0, 0.1, "Hard speed cap in blocks per tick\nkm/h = this x 72\n", l17, this.y);
        this.A = new ModeOption("Swap", dN.Silent, "Mode for swapping to fireworks\n - Normal: Vanilla swap, hot-bar only\n - Silent: Instantaneously swap to firework and back\n - Alt: Alternative silent swap, searches entire inventory\n", l13, (Option)this.y);
        this.B = new IntOption(n12, (short)n13, "Overlap", 1, (char)n14, 0, 8, 1, "Ticks before the current firework expires to fire the next one\nKeeps a firework always live so Grim always sees one\nLower uses fewer rockets; 0 fires on death (may set you back in the gap)\n", this.y);
        this.C = new BooleanOption("MultiTask", false, l15, "Allow rocket swaps while eating, drinking, or using another item", (Option)this.y);
        this.D = new ModeOption("Auto", cQ.Off, "Automatically fire fireworks", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = W ^ 0xE80316F21CEL;
                    String string = ct_.b();
                    try {
                        if (this.y.a().booleanValue()) break block2;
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
        this.E = new BooleanOption("OnTakeoff", false, "Fire on takeoff", l18, () -> {
            boolean bl;
            long l = W ^ 0x712079F7F806L;
            try {
                bl = this.D.a() == cQ.Smart;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.D);
        this.F = new DoubleOption("BelowSpeed", 0.0, 0.0, 3.5, 0.1, "Fire below this speed (blocks/tick)\nSet to 0 to disable\n", () -> {
            boolean bl;
            long l = W ^ 0x42D2EC37CA27L;
            try {
                bl = this.D.a() == cQ.Smart;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.D, l16);
        this.G = new IntOption("BelowPitch", -90, -90, 0, 1, "Fire below this pitch\nRemember, negative pitch = up\nSet to -90 to disable\n", () -> {
            boolean bl;
            long l = W ^ 0xBA51D92D011L;
            try {
                bl = this.D.a() == cQ.Smart;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.D, l12);
        this.H = new FloatOption("MinDelay", 1.0f, 1.0f, 60.0f, n, 0.5f, "Minimum delay between firing fireworks (in seconds)", (short)n10, this.D, n11);
        this.I = new ModeOption("Swap", dP.Silent, "Mode for swapping to fireworks\n - Off: Don't swap, won't firework when not holding fireworks\nHot-bar only modes:\n - Normal: Vanilla swap, hot-bar only\n - Silent: Instantaneously swap to tool and back\nWhole inventory modes (you don't need to keep the firework in your hot-bar):\n - Alt: Alternative silent swap mode, may work where mode silent is patched\nNote: Whole inventory modes may not work on some servers\n", l13, (Option)this.D);
        this.J = new BooleanOption("AutoDisable", false, l15, "Automatically disables after using one firework\nAlso disables if no fireworks are found in inventory\nAlso disables if player is not gliding\n", (Option)this.D);
        this.K = new DoubleOption("ExtraBoost", 0.0, 0.0, 10.0, 0.1, "Additional boost when using firework rockets", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = W ^ 0x42614F183F34L;
                    String string = ct_.b();
                    try {
                        if (this.y.a().booleanValue()) break block2;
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
        this.L = new IntOption("ExtendDuration", 0, 0, 60, 1, "Extend rocket duration by this amount", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = W ^ 0x57F6C6B559DEL;
                    String string = ct_.b();
                    try {
                        if (this.y.a().booleanValue()) break block2;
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
        this.M = new IntOption(n12, (short)n13, "ChunkLimit", 8, (char)n14, 1, 15, 1, "The max amount of chunks away from the starting chunk to extend for\nThis must not be greater than the server's view distance\n", this.L);
        this.N = new LinkedList();
        this.O = new LinkedList();
        this.P = new Timer();
        this.Q = new Timer();
        this.R = new Timer();
        this.S = null;
        this.T = new sx_(string -> {}, l11);
        this.U = new tc_();
        this.V = false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String b(Object[] objectArray) {
        nr_ nr_2;
        long l;
        block5: {
            block6: {
                long l10 = (Long)objectArray[0];
                l = l10 ^ 0L;
                CallSite callSite = StringDecryptor.a("r", (long)-4996767255512689321L, (long)l10);
                nr_2 = this;
                if (callSite == null) break block5;
                if (nr_2.S == null) break block6;
                return "Extending";
            }
            nr_2 = this;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        return super.b(objectArray2);
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x4A29D8B59B53L;
        this.R.a(new Object[0]);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        this.T.a(objectArray2);
        this.V = false;
    }

    @Override
    public void l() {
        long l;
        block4: {
            long l10;
            long l11 = l10 = W ^ 0x42531887CE02L;
            l = l11 ^ 0x1DF6FE729C87L;
            long l12 = l11 ^ 0x28CC25FECD98L;
            String string = ct_.b();
            try {
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l12;
                    if (r1.a(objectArray)) break block4;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        this.b(objectArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(gH gH2) {
        nr_ nr_2;
        nr_ nr_3;
        Enum enum_;
        long l;
        block13: {
            a__ a__2;
            long l10 = W ^ 0x12343FD05616L;
            l = l10 ^ 0x2250E009EB74L;
            String string = ct_.b();
            try {
                a__2 = gH2.b;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (a__2 != a__.Vanilla) break block13;
            return;
        }
        try {
            enum_ = this.D.a();
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (enum_ == cQ.Off) return;
            nr_3 = this;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            try {
                if (nr_3.y.a().booleanValue()) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            nr_2 = this;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        nr_2.a(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Exception decompiling
     */
    @EventHandler(priority=1000)
    public void a(gf_ var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [20[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
    @EventHandler
    public void a(PrePlayerTickEvent prePlayerTickEvent) {
        long l;
        block18: {
            boolean bl;
            boolean bl2;
            long l10;
            long l11 = l10 = W ^ 0x4B3F5A23AA3AL;
            long l12 = l11 ^ 0x21A0675AA9A0L;
            long l13 = l11 ^ 0x26E089421EC0L;
            long l14 = l13 >>> 32;
            int n = (int)(l13 << 32 >>> 32);
            l = l11 ^ 0x64CD119013DL;
            String string = ct_.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                if (!r1.a(objectArray)) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                bl2 = this.y.a();
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (!bl2) break block18;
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
                boolean bl3 = nr_.l.player.isFallFlying();
                if (!bl3) break block18;
            }
            try {
                try {
                    if (nz_.x.m(new Object[0])) break block18;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = lM.x.m(new Object[0]);
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            if (!bl) {
                Object[] objectArray = new Object[2];
                objectArray[1] = n;
                objectArray[0] = l14;
                this.T.b(objectArray);
                return;
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        this.T.a(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gc_ gc_2) {
        float f;
        float f5;
        boolean bl;
        float f10;
        boolean bl2;
        boolean bl3;
        boolean bl4;
        boolean bl5;
        boolean bl6;
        long l;
        long l10 = l = W ^ 0xA9B2F3DD7CDL;
        long l11 = l10 ^ 0x574200617A26L;
        long l12 = l10 ^ 0x60041244D457L;
        long l13 = l10 ^ 0x3448ED6604C3L;
        long l14 = l10 ^ 0x75712811A69FL;
        long l15 = l10 ^ 0x239981554E2AL;
        long l16 = l10 ^ 0x5C171AE77B10L;
        int n = (int)(l16 >>> 32);
        int n10 = (int)(l16 << 32 >>> 48);
        int n11 = (int)(l16 << 48 >>> 48);
        String string = ct_.b();
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            bl6 = r1.a(objectArray);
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
            if (!bl6) return;
        }
        try {
            try {
                if (this.y.a() == false) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            bl5 = nr_.l.player.isFallFlying();
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (!bl5) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            try {
                if (nz_.x.m(new Object[0])) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            bl4 = lM.x.m(new Object[0]);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (bl4) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            try {
                if (gc_2.f) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            bl3 = gc_2.a(new Object[0]);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (bl3) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = (double)Math.max(500, lg_.x.G.a(new Object[0]) * 50 + 100);
        objectArray[0] = l15;
        try {
            if (!lc_.M.a(objectArray)) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l14;
        try {
            try {
                if (!this.T.b(objectArray2)) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            bl2 = sy_.a(new Object[0]);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (!bl2) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        if (!this.T.c(objectArray3)) {
            return;
        }
        float f11 = nr_.l.player.getYRot();
        float f12 = nr_.l.player.getXRot();
        try {
            float f13 = f11 - sy_.a(new Object[0]);
            f10 = f13 == 0.0f ? 0 : (f13 > 0.0f ? 1 : -1);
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
            bl = f10 != false || f12 != sy_.b(new Object[0]);
        }
        try {
            f5 = bl ? sy_.a(new Object[0]) : sy_.c(new Object[0]);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        float f14 = f5;
        try {
            f = bl ? sy_.b(new Object[0]) : sy_.d(new Object[0]);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        float f15 = f;
        Object[] objectArray4 = new Object[6];
        objectArray4[5] = 0.005;
        objectArray4[4] = Float.valueOf(f14);
        objectArray4[3] = Float.valueOf(f15);
        objectArray4[2] = Float.valueOf(f11);
        objectArray4[1] = l13;
        objectArray4[0] = Float.valueOf(f12);
        wc_ wc_2 = this.T.a(objectArray4);
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = Float.valueOf(f11);
        objectArray5[0] = Float.valueOf(f12);
        Vec3 vec3 = t9.a(objectArray5);
        Object[] objectArray6 = new Object[7];
        objectArray6[6] = (double)this.z.a(new Object[0]);
        objectArray6[5] = (int)((char)n11);
        objectArray6[4] = 0.0;
        objectArray6[3] = n10;
        objectArray6[2] = vec3;
        objectArray6[1] = wc_2;
        objectArray6[0] = n;
        Vec3 vec32 = t1.c(objectArray6);
        try {
            if (vec32 == null) return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (vec32.dot(vec3) <= nr_.l.player.getDeltaMovement().dot(vec3)) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = vec32;
        objectArray7[0] = gc_2;
        this.T.d(objectArray7);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PostPlayerTickEvent postPlayerTickEvent) {
        boolean bl;
        boolean bl2;
        double d;
        long l = W ^ 0x6A3E6C3AEF26L;
        long l10 = l ^ 0xA15143ECBCL;
        String string = ct_.b();
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (!r1.a(objectArray)) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            try {
                if (!nr_.l.player.isFallFlying()) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            double d9 = this.K.a(new Object[0]) - 0.0;
            d = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            try {
                if (d <= 0) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            bl2 = this.y.a();
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            try {
                if (bl2) return;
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
                throw new RuntimeException(matchException2);
            }
        }
        {
            bl = nr_.l.level.getEntities(EntityTypes.FIREWORK_ROCKET, nr_.l.player.getBoundingBox().inflate(30.0), fireworkRocketEntity -> {
                boolean bl;
                long l = W ^ 0x43E02AA09F4BL;
                try {
                    bl = ((FireworkRocketEntityAccessor)((Object)fireworkRocketEntity)).getAttachedToEntity() == nr_.l.player;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                return bl;
            }).isEmpty();
        }
        if (bl) {
            return;
        }
        Vec3 vec3 = nr_.l.player.getLookAngle();
        Vec3 vec32 = nr_.l.player.getDeltaMovement();
        nr_.l.player.push((vec3.x * 0.1 + (vec3.x * 1.5 - vec32.x) * 0.5) * this.K.a(new Object[0]), (vec3.y * 0.1 + (vec3.y * 1.5 - vec32.y) * 0.5) * this.K.a(new Object[0]), (vec3.z * 0.1 + (vec3.z * 1.5 - vec32.z) * 0.5) * this.K.a(new Object[0]));
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RotationEvent var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object[] v19 = new Object[0];
        Object v2 = null;
        Object v20 = null;
        Object[] v21 = new Object[0];
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object[] v7 = new Object[0];
        Object[] v8 = new Object[0];
        Object v9 = null;
        Object var10_6 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block39: {
            block40: {
                block38: {
                    v0 = var2_2 = nr_.W ^ 93147476610585L;
                    var4_3 = v0 ^ 12173828168860L;
                    var6_4 = v0 ^ 16607338061995L;
                    var8_5 = v0 ^ 138217284818942L;
                    var10_6 = ct_.b();
                    try {
                        if (var1_1.a(new Object[0]) == RotationMode.Grim) {
                            return;
                        }
                    }
                    catch (MatchException v1) {
                        throw new RuntimeException(v1);
                    }
                    try {
                        v2 = this;
                    }
                    catch (MatchException v3) {
                        try {
                            throw new RuntimeException(v3);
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
                    }
                    {
                        v7 = new Object[1];
                        v7[0] = var6_4;
                        if (v2.a(v7)) break block38;
                        // pseudo: if (this.S == null) goto lbl36
                    }
                    // 1 sources

                    {
                        v8 = new Object[1];
                        v8[0] = var4_3;
                        this.b(v8);
                    }
lbl36:
                    // 2 sources

                    return;
                }
                try {
                    v9 = this.S;
                }
                catch (MatchException v10) {
                    try {
                        throw new RuntimeException(v10);
                    }
                    catch (MatchException v11) {
                        try {
                            throw new RuntimeException(v11);
                        }
                        catch (MatchException v12) {
                            throw new RuntimeException(v12);
                        }
                    }
                }
                {
                    if (v9 == null) break block39;
                    v13 = this.S;
                }
                try {
                    if (v13.distanceToSqr(nr_.l.player.getX(), 0.0, nr_.l.player.getZ()) > Math.pow(this.M.a(new Object[0]) * 16, 2.0)) break block40;
                }
                catch (MatchException v14) {
                    try {
                        throw new RuntimeException(v14);
                    }
                    catch (MatchException v15) {
                        try {
                            throw new RuntimeException(v15);
                        }
                        catch (MatchException v16) {
                            try {
                                throw new RuntimeException(v16);
                            }
                            catch (MatchException v17) {
                                throw new RuntimeException(v17);
                            }
                        }
                    }
                }
                {
                    v18 = nr_.l.player.isFallFlying();
                    if (!v18) break block40;
                }
                v19 = new Object[2];
                v19[1] = 55000.0;
                v19[0] = var8_5;
                v20 = this.P.a(v19);
                if (!v20) break block39;
            }
            v21 = new Object[1];
            v21[0] = var4_3;
            this.b(v21);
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
    public void a(fV var1_1) {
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
        Object v18 = null;
        Object[] v19 = new Object[0];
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
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object v4 = null;
        Object[] v5 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_6 = null;
        Object var11_8 = null;
        Object var11_9 = null;
        Object var12_10 = null;
        Object var13_11 = null;
        Object var14_12 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        Object var9_7 = null;
        block61: {
            v0 = var2_2 = nr_.W ^ 71739801765522L;
            var4_3 = v0 ^ 47966263936264L;
            var6_4 = v0 ^ 29214860093472L;
            var8_5 = ct_.b();
            try {
                v1 = new Object[1];
                v1[0] = var4_3;
                v2 = r1.a(v1);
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
                if (v2 == false) return;
            }
            v5 = new Object[1];
            v5[0] = var6_4;
            if (!this.a(v5)) {
                return;
            }
            var10_6 = var1_1.c;
            try {
                v6 = var10_6;
            }
            catch (MatchException v7) {
                try {
                    throw new RuntimeException(v7);
                }
                catch (MatchException v8) {
                    throw new RuntimeException(v8);
                }
            }
            {
                if (!(v6 instanceof ClientboundEntityEventPacket)) break block61;
            }
            var9_7 = (ClientboundEntityEventPacket)var10_6;
            var11_8 = StringDecryptor.a("\u00fd", (Object)var9_7, (Object)nr_.l.level, (long)5498140088773054538L, (long)var2_2);
            try {
                v9 = var11_8;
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
                if (v9 instanceof FireworkRocketEntity == false) return;
            }
            var10_6 = (FireworkRocketEntity)var11_8;
            try {
                if (((FireworkRocketEntityAccessor)var10_6).getAttachedToEntity() != nr_.l.player) return;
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
                        try {
                            throw new RuntimeException(v14);
                        }
                        catch (MatchException v15) {
                            throw new RuntimeException(v15);
                        }
                    }
                }
            }
            {
                if (nr_.l.player.isFallFlying() == false) return;
                // pseudo: if (this.S != null) goto lbl87
            }
            // 1 sources

            {
                this.S = new Vec3(nr_.l.player.getX(), 0.0, nr_.l.player.getZ());
                this.P.a(new Object[0]);
            }
lbl87:
            // 2 sources

            this.N.add(var9_7);
            var1_1.a(new Object[0]);
            return;
        }
        try {
            v16 = this;
        }
        catch (MatchException v17) {
            try {
                throw new RuntimeException(v17);
            }
            catch (MatchException v18) {
                throw new RuntimeException(v18);
            }
        }
        {
            if (v16.S == null) return;
        }
        try {
            v19 = new Object[1];
            v19[0] = var6_4;
            v20 = this.a(v19);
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
        {
            if (v20 == false) return;
            v24 = var1_1.c instanceof ClientboundPingPacket;
        }
        try {
            if (v24) {
                var1_1.a(new Object[0]);
                return;
            }
        }
        catch (MatchException v25) {
            try {
                throw new RuntimeException(v25);
            }
            catch (MatchException v26) {
                throw new RuntimeException(v26);
            }
        }
        var11_9 = var1_1.c;
        try {
            v27 = var11_9;
        }
        catch (MatchException v28) {
            try {
                throw new RuntimeException(v28);
            }
            catch (MatchException v29) {
                throw new RuntimeException(v29);
            }
        }
        {
            if (v27 instanceof ClientboundRemoveEntitiesPacket == false) return;
        }
        var10_6 = (ClientboundRemoveEntitiesPacket)var11_9;
        var11_9 = var10_6.getEntityIds().iterator();
        while (var11_9.hasNext() != false) {
            var12_10 = (Integer)var11_9.next();
            var14_12 = nr_.l.level.getEntity(var12_10);
            try {
                v30 = var14_12;
            }
            catch (MatchException v31) {
                try {
                    throw new RuntimeException(v31);
                }
                catch (MatchException v32) {
                    throw new RuntimeException(v32);
                }
            }
            {
                if (!(v30 instanceof FireworkRocketEntity)) continue;
            }
            var13_11 = (FireworkRocketEntity)var14_12;
            try {
                try {
                    if (((FireworkRocketEntityAccessor)var13_11).getAttachedToEntity() != nr_.l.player) continue;
                }
                catch (MatchException v33) {
                    throw new RuntimeException(v33);
                }
                this.O.add(var10_6);
            }
            catch (MatchException v34) {
                throw new RuntimeException(v34);
            }
            var1_1.a(new Object[0]);
        }
    }

    private static /* synthetic */ boolean lambda$handleAutoFirework$0(ItemStack itemStack) {
        boolean bl;
        long l = W ^ 0x1EEF2B367A6FL;
        try {
            bl = itemStack.getItem() == Items.FIREWORK_ROCKET;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    static {
        W = 60276610682754L;
        Z = new HashMap(13);
        x = new nr_();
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

