/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.PostPlayerTickEvent;
import dev.boze.client.bl_;
import dev.boze.client.bm_;
import dev.boze.client.fV;
import dev.boze.client.fY;
import dev.boze.client.gF;
import dev.boze.client.lc_;
import dev.boze.client.nL;
import dev.boze.client.r1;
import dev.boze.client.rE;
import dev.boze.client.uX;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAnimatePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.entity.Relative;

public class l1
extends Module {
    public static final l1 x;
    private final ModeOption y;
    private final DoubleOption z;
    private final IntOption A;
    private final rE B;
    private final BooleanOption C;
    private final ModeOption D;
    private final DoubleOption E;
    private final BooleanOption F;
    private final BooleanOption G;
    private final BooleanOption H;
    private final uX I;
    private int J;
    private int K;
    private boolean L;
    private volatile int M;
    private static final long N;
    private static final Map Q;

    private l1() {
        long l = N ^ 0x69FAD011880DL;
        long l10 = l ^ 0xAFD35892182L;
        super("Dodge", "Strafes away when an enemy is about to hit you", ModuleCategory.Legit, l10);
        this.y = new ModeOption("Direction", bm_.Random, "Strafe direction\n - Left: Always strafe left\n - Right: Always strafe right\n - Random: Randomly left or right per trigger");
        this.z = new DoubleOption("Range", 4.0, 1.0, 7.0, 0.1, "Distance an enemy must be within to trigger a dodge");
        this.A = new IntOption("Duration", 3, 1, 20, 1, "How many ticks to strafe for");
        this.B = new rE("Delay", new int[]{1, 2}, 0, 20, 1, "Reaction delay in ticks before strafing");
        this.C = new BooleanOption("OnSwing", true, "Dodge when an enemy in range swings");
        this.D = new ModeOption("Approach", bl_.Enemy, "Dodge when the distance is being closed, and who must be closing it\n - Off: Don't dodge on approach\n - Enemy: When the enemy moves toward you\n - You: When you move toward the enemy\n - Either: When either of you closes the distance");
        this.E = new DoubleOption("Facing", 0.5, -1.0, 1.0, 0.05, "How directly an approaching enemy must face you to trigger\nHigher = must look more directly at you (1.0 = dead-on, 0 = within 90 degrees)\n", () -> {
            boolean bl;
            long l = N ^ 0x8E092C3C1FCL;
            try {
                bl = this.D.a() != bl_.Off;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.F = new BooleanOption("OnlyOnce", false, "Disable the module after a single dodge");
        this.G = new BooleanOption("DisableOnDeath", false, "Disable when you die");
        this.H = new BooleanOption("DisableOnTP", false, "Disable when you get teleported");
        this.I = new uX().a(new Object[0]);
        this.J = 0;
        this.K = 0;
        this.M = -1;
    }

    @Override
    public void l() {
        this.J = 0;
        this.K = 0;
        this.M = -1;
    }

    /*
     * Exception decompiling
     */
    private void a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [13[CATCHBLOCK], 14[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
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
    public void a(fV fV2) {
        boolean bl;
        Packet<ClientGamePacketListener> packet;
        Packet packet2;
        block29: {
            double d;
            boolean bl2;
            long l;
            long l10 = l = N ^ 0x3BF51FBABC84L;
            long l11 = l10 ^ 0x3630E566D5A2L;
            long l12 = l10 ^ 0x7378A81718DFL;
            packet2 = fV2.c;
            int n = nL.m();
            try {
                if (!(packet2 instanceof ClientboundPlayerPositionPacket)) break block29;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            packet = (ClientboundPlayerPositionPacket)packet2;
            try {
                bl2 = this.H.a();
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
                if (!bl2) break block29;
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                if (!r1.a(objectArray)) return;
            }
            try {
                try {
                    if (!((ClientboundPlayerPositionPacket)packet).relatives().contains((Object)Relative.X)) return;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                double d9 = l1.l.player.position().distanceTo(((ClientboundPlayerPositionPacket)packet).change().position()) - lc_.x.I.a(new Object[0]);
                d = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (d <= 0) return;
                Object[] objectArray = new Object[1];
                objectArray[0] = l11;
                this.m(objectArray);
                return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        try {
            if (!this.C.a().booleanValue()) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        packet2 = fV2.c;
        try {
            bl = packet2 instanceof ClientboundAnimatePacket;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        if (!bl) return;
        packet = (ClientboundAnimatePacket)packet2;
        try {
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (((ClientboundAnimatePacket)packet).getAction() != 0) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        this.M = ((ClientboundAnimatePacket)packet).getId();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fY fY2) {
        block10: {
            boolean bl;
            long l;
            block9: {
                long l10 = N ^ 0x67171D3667E5L;
                l = l10 ^ 0x6AD2E7EA0EC3L;
                int n = nL.m();
                try {
                    bl = fY2.d instanceof DeathScreen;
                    if (n == 0) break block9;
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
                    bl = this.G.a();
                }
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                this.m(objectArray);
            }
        }
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(PostPlayerTickEvent var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=3500)
    public void a(gF var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object[] v13 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_4 = null;
        var2_2 = l1.N ^ 51440121454096L;
        var4_3 = var2_2 ^ 38539495929654L;
        var6_4 = nL.m();
        try {
            v0 = this.K--;
            if (v0 > 0) {
                return;
            }
        }
        catch (MatchException v1) {
            try {
                throw new RuntimeException(v1);
            }
            catch (MatchException v2) {
                throw new RuntimeException(v2);
            }
        }
        try {
            try {
                if (this.J <= 0) return;
            }
            catch (MatchException v3) {
                throw new RuntimeException(v3);
            }
            v4 = this.L;
        }
        catch (MatchException v5) {
            throw new RuntimeException(v5);
        }
        try {
            if (v4) {
                var1_1.e = true;
                var1_1.d = false;
            }
            // pseudo: GOTO lbl46
        }
        catch (MatchException v6) {
            try {
                throw new RuntimeException(v6);
lbl46:
                // 1 sources

                var1_1.d = true;
                var1_1.e = false;
            }
            catch (MatchException v7) {
                throw new RuntimeException(v7);
            }
        }
        try {
            if (--this.J != 0) return;
            // pseudo: GOTO lbl61
        }
        catch (MatchException v8) {
            throw new RuntimeException(v8);
lbl61:
            // 1 sources

            try {
                v9 = this;
                // pseudo: GOTO lbl69
            }
            catch (MatchException v10) {
                try {
                    throw new RuntimeException(v10);
lbl69:
                    // 1 sources

                    v11 = v9.F.a();
                }
                catch (MatchException v12) {
                    throw new RuntimeException(v12);
                }
            }
        }
        if (v11 == false) return;
        v13 = new Object[1];
        v13[0] = var4_3;
        this.m(v13);
    }

    static {
        N = 22817938827331L;
        Q = new HashMap(13);
        x = new l1();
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

