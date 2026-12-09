/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.BooleanOption;
import dev.boze.client.Boze;
import dev.boze.client.ChatUtility;
import dev.boze.client.IntOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.RotationEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.a4;
import dev.boze.client.d1;
import dev.boze.client.d2;
import dev.boze.client.dN;
import dev.boze.client.dS;
import dev.boze.client.dT;
import dev.boze.client.dV;
import dev.boze.client.dX;
import dev.boze.client.dZ;
import dev.boze.client.dx_;
import dev.boze.client.f4;
import dev.boze.client.fV;
import dev.boze.client.fY;
import dev.boze.client.gE;
import dev.boze.client.gH;
import dev.boze.client.gJ;
import dev.boze.client.gO;
import dev.boze.client.gT;
import dev.boze.client.hb_;
import dev.boze.client.hc_;
import dev.boze.client.hd_;
import dev.boze.client.jX;
import dev.boze.client.kd_;
import dev.boze.client.lD;
import dev.boze.client.lc_;
import dev.boze.client.md_;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.mixininterfaces.IBlockHitResult;
import dev.boze.client.nu_;
import dev.boze.client.oM;
import dev.boze.client.oN;
import dev.boze.client.qx_;
import dev.boze.client.r1;
import dev.boze.client.rP;
import dev.boze.client.s7;
import dev.boze.client.sD;
import dev.boze.client.sL;
import dev.boze.client.s_;
import dev.boze.client.st_;
import dev.boze.client.tB;
import dev.boze.client.tD;
import dev.boze.client.tE;
import dev.boze.client.tr_;
import dev.boze.client.ty_;
import dev.boze.client.uA;
import dev.boze.client.uD;
import dev.boze.client.uE;
import dev.boze.client.uK;
import dev.boze.client.uf_;
import dev.boze.client.uy_;
import dev.boze.client.uz_;
import dev.boze.client.va_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lO
extends Module {
    public static lO x;
    public static boolean y;
    private final uA z;
    public final uD A;
    private final BooleanOption B;
    private final BooleanOption C;
    public final BooleanOption D;
    public final IntOption E;
    public final rP F;
    private final BooleanOption G;
    private final BooleanOption H;
    private final BooleanOption I;
    private final BooleanOption J;
    private final BooleanOption K;
    public final BooleanOption L;
    public final IntOption M;
    public final IntOption N;
    public final IntOption O;
    private final tE P;
    private final oM Q;
    private final oN R;
    public static final EntityDimensions S;
    private HitResult[] T;
    private HitResult[] U;
    private BlockHitResult V;
    private hc_ W;
    private final Timer X;
    private final Timer Y;
    private final LinkedList Z;
    private final Timer aa;
    private int ab;
    private int ac;
    private int ad;
    public AABB ae;
    private static final long bb;
    private static final Map fb;

    /*
     * Unable to fully structure code
     */
    public static void a(Object[] var0) {
        Object v0 = null;
        Object v1 = null;
        Object[] v3 = new Object[0];
        String var1_2 = null;
        long var2_1 = 0L;
        long var4_3 = 0L;
        Object var6_4 = null;
        Object var7_5 = null;
        block7: {
            block6: {
                var2_1 = (Long)var0[0];
                var1_2 = (String)var0[1];
                var4_3 = (var2_1 = lO.bb ^ var2_1) ^ 18286701303977L;
                var6_4 = StringDecryptor.a("r", (long)4526156445041680808L, (long)var2_1);
                if (!lO.y) break block6;
                {
                    if (true) { // pseudo catch (Exception v0)
                        throw v0;
                    }
                }
                v1 = lO.l.player;
                if (var6_4 == null) { /* pseudo: GOTO lbl25 */ }
                if (v1 != null) break block7;
            }
            return;
        }
        try {
            v1 = lO.l.player;
lbl25:
            // 2 sources

            v3 = new Object[3];
            v3[2] = var4_3;
            v3[1] = new Object[0];
            v3[0] = "[" + v1.tickCount + "] " + var1_2;
            ChatUtility.c(v3);
        }
        catch (Exception var7_5) {
            // empty catch block
        }
    }

    private lO() {
        long l;
        long l10 = l = bb ^ 0x636123E646A1L;
        long l11 = l10 ^ 0x485EBD2832B8L;
        long l12 = l10 ^ 0x4CE8A08CB263L;
        long l13 = l10 ^ 0xEAD82BF6973L;
        long l14 = l10 ^ 0x259F5A41687EL;
        int n = (int)(l14 >>> 32);
        int n10 = (int)(l14 << 32 >>> 48);
        int n11 = (int)(l14 << 48 >>> 48);
        super("Surround", "Surrounds your feet with obsidian, which protects you from explosions\nIf no Obsidian, will use Ender Chests or other blast proof blocks\n", ModuleCategory.Combat, l13);
        this.z = new uA();
        this.A = new uD();
        this.B = new BooleanOption("CoverHead", false, "Cover head\nVelocity workaround for 2b2t\n", this.A::c);
        this.C = new BooleanOption("AutoCenter", true, "Automatically center on block", () -> {
            long l = bb ^ 0x7CCAB426FAD2L;
            long l10 = l ^ 0x5CC5FDD409DCL;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            boolean bl = this.A.a(objectArray) == d1.NCP;
            return bl;
        });
        this.D = new BooleanOption("Fireworks", false, "Put a firework above surround blocks being mined to deny crystals\nA block can't go into a crystal, a firework can\nShield leaves that block to the firework while you have any\n", this.A::a);
        this.E = new IntOption(n, (short)n10, "Delay", 1, (char)n11, 1, 10, 1, "Ticks between fireworks\n1 sends one every tick\n", this.D);
        this.F = new rP("AutoDisable", "Auto disable settings");
        this.G = new BooleanOption("OnJump", false, l12, "Disable when you jump", (Option)this.F);
        this.H = new BooleanOption("OnStep", false, l12, "Disable when you step", (Option)this.F);
        this.I = new BooleanOption("OnTP", false, l12, "Disable when you teleport/chorus", (Option)this.F);
        this.J = new BooleanOption("OnDeath", true, l12, "Disable when you die", (Option)this.F);
        this.K = new BooleanOption("WhenDone", false, l12, "Disable when done surrounding", (Option)this.F);
        this.L = new BooleanOption("AutoEnable", false, "Auto enable surround when in semi/full hole\nTo make it only auto-enable in full holes, set all sub-settings to max (4/6/8)");
        this.M = new IntOption(n, (short)n10, "Min1x1", 3, (char)n11, 2, 4, 1, "Minimum existing blocks to auto-enable in 1x1 holes", this.L);
        this.N = new IntOption(n, (short)n10, "Min2x1", 4, (char)n11, 3, 6, 1, "Minimum existing blocks to auto-enable in 2x1 holes", this.L);
        this.O = new IntOption(n, (short)n10, "Min2x2", 6, (char)n11, 4, 8, 1, "Minimum existing blocks to auto-enable in 2x2 holes", this.L);
        this.P = new tE(this, 450);
        this.Q = new oM();
        this.R = new oN(this.A, this.P, l11);
        this.T = null;
        this.U = null;
        this.V = null;
        this.X = new Timer();
        this.Y = new Timer();
        this.Z = new LinkedList();
        this.aa = new Timer();
        this.ab = -1;
        this.ac = 0;
        this.ad = 0;
        this.ae = null;
        Boze.d.subscribe(this.z);
        Boze.d.subscribe(this.Q);
        this.p = true;
        this.j(new Object[]{this.z.a(new Object[0])});
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String b(Object[] objectArray) {
        lO lO2;
        long l;
        block5: {
            block6: {
                long l10 = (Long)objectArray[0];
                long l11 = l10;
                long l12 = l11 ^ 0x50D3D192A1D9L;
                l = l11 ^ 0L;
                CallSite callSite = StringDecryptor.a("r", (long)-5123871445291210852L, (long)l10);
                lO2 = this;
                if (callSite == null) break block5;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l12;
                if (lO2.A.a(objectArray2) != d1.NCP) break block6;
                return String.valueOf(sD.a(new Object[0]));
            }
            lO2 = this;
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        return super.b(objectArray3);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        lO lO2;
        long l;
        block11: {
            boolean bl;
            block10: {
                long l10;
                long l11;
                block9: {
                    l11 = (Long)objectArray[0];
                    long l12 = l11;
                    l = l12 ^ 0xB8CD468E2C6L;
                    long l13 = l12 ^ 0x6DC56EF633CEL;
                    l10 = l12 ^ 0x670AA43A382FL;
                    long l14 = l12 ^ 0x288D2387FEB3L;
                    CallSite callSite = StringDecryptor.a("r", (long)-289636314882759549L, (long)l11);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l13;
                    bl = r1.a(objectArray2);
                    if (callSite == null) break block10;
                    try {
                        if (bl) break block9;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l14;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-448826999162531016L, (long)l11);
                    return;
                }
                this.T = null;
                this.U = null;
                this.A.g.e(new Object[0]);
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l10;
                this.A.c(objectArray4);
                this.ab = -1;
                this.ac = 0;
                lO2 = this;
                if (l11 < 0L) break block11;
                bl = lO2.C.a();
            }
            if (!bl) return;
            lO2 = this;
        }
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l;
        if (lO2.A.a(objectArray5) != d1.NCP) return;
        s_.a(new Object[0]);
    }

    @Override
    public void l() {
        long l;
        long l10 = l = bb ^ 0x6E8AD692EF9EL;
        long l11 = l10 ^ 0x2203EF32C679L;
        long l12 = l10 ^ 0x6D5B15052E2FL;
        long l13 = l10 ^ 0x65DB81FF0AB3L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l13;
        objectArray[0] = this;
        ty_.a(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        this.A.c(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l12;
        nu_.x.b(objectArray3);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gO gO2) {
        long l = bb ^ 0x1F42668C9A5CL;
        long l10 = l ^ 0x1C4CD8917527L;
        Module[] moduleArray = wo.b();
        boolean bl = this.H.a();
        if (moduleArray != null) {
            try {
                if (!bl) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = nu_.x.m(new Object[0]);
        }
        if (!bl) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)8237443229206091948L, (long)l);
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
            long l = bb ^ 0x528BA5393ED4L;
            long l10 = l ^ 0x51851B24D1AFL;
            Module[] moduleArray = wo.b();
            boolean bl = fY2.d instanceof DeathScreen;
            if (moduleArray != null) {
                try {
                    if (!bl) break block10;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                lO lO2 = this;
                bl = lO2.J.a();
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-2965326575136719836L, (long)l);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gT gT2) {
        Object var15_12 = null;
        long l;
        long l10 = l = bb ^ 0x7A00F32AB39AL;
        long l11 = l10 ^ 0x3C460046919CL;
        long l12 = l10 ^ 0x48C4CAA8318DL;
        Module[] moduleArray = wo.b();
        if (!y) return;
        try {
            if (this.U == null) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        if (!r1.a(objectArray)) {
            return;
        }
        HitResult[] hitResultArray = this.U;
        int n = hitResultArray.length;
        int n10 = 0;
        while (n10 < n) {
            HitResult hitResult = hitResultArray[n10];
            if (hitResult instanceof EntityHitResult) {
                EntityHitResult entityHitResult = (EntityHitResult)hitResult;
                var15_12 = entityHitResult.getEntity();
                AABB aABB = ((Entity)var15_12).getBoundingBox();
                Object[] objectArray2 = new Object[5];
                objectArray2[4] = 0;
                objectArray2[3] = dx_.Triangles;
                objectArray2[2] = l12;
                objectArray2[1] = qx_.f;
                objectArray2[0] = aABB;
                gT2.d.f(objectArray2);
            } else {
                HitResult hitResult2;
                try {
                    hitResult2 = hitResult;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (hitResult2 instanceof BlockHitResult) {
                    BlockHitResult blockHitResult = (BlockHitResult)hitResult;
                    var15_12 = blockHitResult.getBlockPos();
                    boolean bl = lO.l.level.getBlockState((BlockPos)var15_12).isAir();
                    if (!bl) {
                        var15_12 = ((BlockPos)var15_12).relative(blockHitResult.getDirection());
                    }
                    AABB aABB = new AABB((BlockPos)var15_12);
                    Object[] objectArray3 = new Object[5];
                    objectArray3[4] = 0;
                    objectArray3[3] = dx_.Triangles;
                    objectArray3[2] = l12;
                    objectArray3[1] = qx_.f;
                    objectArray3[0] = aABB;
                    gT2.d.f(objectArray3);
                }
            }
            ++n10;
        }
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(fV var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [17[TRYBLOCK]], but top level block is 67[SWITCH]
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
    @EventHandler
    public void a(gE gE2) {
        boolean bl;
        long l;
        long l10 = l = bb ^ 0x2F4A76A12978L;
        long l11 = l10 ^ 0x260CBA9F17C8L;
        long l12 = l10 ^ 0x3CC219081385L;
        long l13 = l10 ^ 0x425DD40E8F65L;
        long l14 = l10 ^ 0x241B21CCCC55L;
        long l15 = l10 ^ 0x2A9116DC9103L;
        long l16 = l10 ^ 0x22FE7CD760DCL;
        Module[] moduleArray = wo.b();
        try {
            if (this.A.a()) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = "handleHotbar: rot=" + (this.W != null ? "set" : "null");
        objectArray[0] = l12;
        StringDecryptor.a("r", (Object)objectArray, (long)-4329989885327582235L, (long)l);
        if (this.W == null) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l14;
            objectArray2[0] = this;
            ty_.a(objectArray2);
            this.X.a(new Object[0]);
            return;
        }
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = this.A.M;
        objectArray3[1] = l13;
        objectArray3[0] = (dV)this.A.L.a();
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l11;
        objectArray4[0] = uy_.a(objectArray3);
        int n = tr_.i(objectArray4);
        try {
            if (n == -1) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        int n10 = lO.l.player.getInventory().getSelectedSlot();
        if (n10 == n) {
            Object[] objectArray5 = new Object[4];
            objectArray5[3] = n;
            objectArray5[2] = l16;
            objectArray5[1] = 450;
            objectArray5[0] = this;
            ty_.a(objectArray5);
            return;
        }
        try {
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = this.A.i.d(new Object[0]) * 50.0;
            objectArray6[0] = l15;
            bl = this.X.a(objectArray6);
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!bl) return;
        lO lO2 = this;
        Object[] objectArray7 = new Object[4];
        objectArray7[3] = n;
        objectArray7[2] = l16;
        objectArray7[1] = 450;
        objectArray7[0] = lO2;
        if (!ty_.a(objectArray7)) return;
        this.X.a(new Object[0]);
        this.A.i.e(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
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
        hc_ hc_2;
        long l;
        block34: {
            block33: {
                block31: {
                    lO lO2;
                    block32: {
                        long l10 = (Long)objectArray[0];
                        long l11 = l10 = bb ^ l10;
                        l = l11 ^ 0x355407158903L;
                        long l12 = l11 ^ 0x530D5B84A907L;
                        CallSite callSite = StringDecryptor.a("r", (long)3230615940714591149L, (long)l10);
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = this.A.h;
                        objectArray2[1] = this.A.g;
                        objectArray2[0] = this.A.e;
                        st_.a.a(objectArray2);
                        CallSite callSite2 = callSite;
                        lO lO3 = this;
                        if (callSite2 != null) {
                            block29: {
                                try {
                                    Object[] objectArray3 = new Object[1];
                                    objectArray3[0] = l12;
                                    if (StringDecryptor.a("\u00fd", (Object)lO3, (Object)objectArray3, (long)3307218027944601474L, (long)l10) != false) break block29;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                this.W = null;
                                return false;
                            }
                            lO3 = this;
                        }
                        if (callSite2 != null) {
                            block30: {
                                try {
                                    if (lO3.T == null) break block30;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                int n = this.T.length;
                                if (n == 0) break block30;
                                lO2 = this;
                                if (l10 < 0L) break block31;
                                if (lO2.T[0] instanceof BlockHitResult) break block32;
                            }
                            lO3 = this;
                        }
                        lO3.W = null;
                        return false;
                    }
                    lO2 = this;
                }
                lO2.V = (BlockHitResult)this.T[0];
                try {
                    if (kd_.x.O != null) break block33;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                hc_2 = new hc_(lO.l.player);
                break block34;
            }
            hc_2 = kd_.x.O;
        }
        hc_ hc_3 = hc_2;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = this.V.getLocation();
        objectArray4[0] = lO.l.player.getEyePosition();
        hc_ hc_4 = hd_.a(objectArray4);
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = this.A.f.a();
        objectArray5[1] = l;
        objectArray5[0] = hc_4;
        this.W = hc_3.e(objectArray5);
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=375)
    public void a(hb_ hb_2) {
        Object object;
        long l;
        int n;
        block13: {
            long l10;
            long l11 = l10 = bb ^ 0x615E6983FB81L;
            long l12 = l11 ^ 0x258C86A6D379L;
            long l13 = l11 ^ 0x551785684CABL;
            n = (int)(l13 >>> 32);
            l = l13 << 32 >>> 32;
            Module[] moduleArray = wo.b();
            uD uD2 = this.A;
            if (moduleArray != null) {
                try {
                    if (uD2.a()) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                uD2 = this.A;
            }
            if (uD2.d.a() == dZ.Mouse) return;
            try {
                object = hb_2.a(new Object[0]);
                if (moduleArray == null) break block13;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (object) {
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)1186510750488449599L, (long)l10);
        }
        if (!object) {
            return;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = n;
        objectArray[0] = hc_2 -> {
            BlockHitResult blockHitResult;
            block14: {
                BlockHitResult blockHitResult2;
                block15: {
                    Module[] moduleArray;
                    block12: {
                        block13: {
                            long l;
                            long l10 = l = bb ^ 0x67BF29970FFFL;
                            long l11 = l10 ^ 0x1F9EB345F08AL;
                            long l12 = l10 ^ 0x251ED1E607AEL;
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l11;
                            Object[] objectArray2 = new Object[4];
                            objectArray2[3] = true;
                            objectArray2[2] = hc_2;
                            objectArray2[1] = l12;
                            objectArray2[0] = lD.b(objectArray);
                            blockHitResult2 = va_.b(objectArray2);
                            moduleArray = wo.b();
                            blockHitResult = blockHitResult2;
                            if (moduleArray == null) break block12;
                            if (blockHitResult.getType() != HitResult.Type.MISS) break block13;
                            return false;
                        }
                        blockHitResult = blockHitResult2;
                    }
                    if (moduleArray == null) break block14;
                    if (blockHitResult.getBlockPos() == this.V.getBlockPos()) break block15;
                    return false;
                }
                blockHitResult = blockHitResult2;
            }
            boolean bl = blockHitResult.getDirection() == this.V.getDirection();
            return bl;
        };
        hb_2.a(new Object[]{this.W.c(objectArray)});
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=375)
    public void a(f4 f42) {
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        block44: {
            block43: {
                lO lO2;
                block39: {
                    block42: {
                        block38: {
                            long l16 = l15 = bb ^ 0x4D13DA1D2B23L;
                            long l17 = l16 ^ 0xB5529710925L;
                            l14 = l16 ^ 0x76CC14D87266L;
                            l13 = l16 ^ 0x65DB13EC0FAL;
                            l12 = l16 ^ 0x9C1353803DBL;
                            l11 = l16 ^ 0x353240CFD456L;
                            l10 = l16 ^ 0xFB2226C2372L;
                            l = l16 ^ 0x363D1C9C92AEL;
                            Module[] moduleArray = wo.b();
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l17;
                            try {
                                if (!r1.a(objectArray)) break block38;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (!f42.a(new Object[0])) break block42;
                        }
                        return;
                    }
                    try {
                        if (lO.l.gui.screen() == null) break block39;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (!(lO.l.gui.screen() instanceof wo)) {
                        return;
                    }
                }
                if (this.A.a()) break block43;
                try {
                    lO2 = this;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (lO2.A.d.a() != dZ.Normal) break block44;
            }
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-4551598326200073571L, (long)l15) == false) {
            return;
        }
        hc_ hc_2 = new hc_(lO.l.player);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l14;
        hc_ hc_3 = this.W.b(objectArray2);
        hc_ hc_4 = hc_3.h(new Object[]{hc_2});
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = hc_4;
        objectArray3[0] = l13;
        Pair[] pairArray = hc_.a(objectArray3);
        Pair pair = pairArray[0];
        Pair[] pairArray2 = pairArray;
        int n = pairArray2.length;
        int n10 = 0;
        while (true) {
            block41: {
                BlockHitResult blockHitResult;
                Pair pair2;
                block40: {
                    if (n10 >= n) {
                        f42.d += ((Double)pair.getFirst()).doubleValue();
                        f42.e += ((Double)pair.getSecond()).doubleValue();
                        f42.b(new Object[]{true});
                        return;
                    }
                    pair2 = pairArray2[n10];
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l11;
                    Object[] objectArray5 = new Object[3];
                    objectArray5[2] = pair2;
                    objectArray5[1] = hc_2;
                    objectArray5[0] = l;
                    Object[] objectArray6 = new Object[4];
                    objectArray6[3] = true;
                    objectArray6[2] = hc_.l(objectArray5);
                    objectArray6[1] = l10;
                    objectArray6[0] = lD.b(objectArray4);
                    blockHitResult = va_.b(objectArray6);
                    try {
                        if (blockHitResult.getType() != HitResult.Type.MISS) break block40;
                        break block41;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                }
                if (blockHitResult.getBlockPos() == this.V.getBlockPos() && blockHitResult.getDirection() == this.V.getDirection()) {
                    pair = pair2;
                }
            }
            ++n10;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=375)
    public void a(RotationEvent rotationEvent) {
        HitResult hitResult;
        Object object;
        boolean bl;
        BlockPos blockPos;
        Object object2;
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        long l16;
        long l17;
        long l18;
        long l19;
        long l20;
        long l21;
        long l22;
        long l23;
        long l24;
        long l25;
        block73: {
            String string;
            int n;
            long l26;
            block79: {
                block74: {
                    long l27 = l25 = bb ^ 0x588D9EBB6B66L;
                    l24 = l27 ^ 0x1B50C1469E3FL;
                    l23 = l27 ^ 0x76E1B7079C63L;
                    l22 = l27 ^ 0x6D9A0CFE04CEL;
                    l21 = l27 ^ 0x4ECFCF645A00L;
                    l20 = l27 ^ 0x2F8BCBBFE194L;
                    l19 = l27 ^ 0x5559D9F80487L;
                    l18 = l27 ^ 0x44D09D2B7E8AL;
                    l17 = l27 ^ 0x7B749870A5D2L;
                    l16 = l27 ^ 0x7882D7499868L;
                    l15 = l27 ^ 0x697AB1AEA3BCL;
                    long l28 = l27 ^ 0x65A2BA3E351AL;
                    l14 = l27 ^ 0x265E26070C13L;
                    l13 = l27 ^ 0x15255AFC12D5L;
                    l26 = l27 ^ 0x6B41EDFDF641L;
                    l12 = l27 ^ 0x4B05F112519BL;
                    l11 = l27 ^ 0x41AFB6A5672CL;
                    l10 = l27 ^ 0x43D2CE52669AL;
                    l = l27 ^ 0x5FAABC81D87L;
                    Module[] moduleArray = wo.b();
                    try {
                        if (!tB.b) break block73;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    LocalPlayer localPlayer = lO.l.player;
                    if (localPlayer == null) break block73;
                    n = lO.l.player.tickCount;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l28;
                    try {
                        if (tB.a(objectArray) == null) break block74;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l28;
                    string = tB.a((Object[])objectArray2).c;
                    break block79;
                }
                string = "null";
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l26;
            boolean bl2 = this.A.b();
            int n10 = tB.c(new Object[0]);
            int n11 = tB.b(objectArray);
            String string2 = string;
            int n12 = n;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = "Sur.onRotate START @" + n12 + " swappedMod=" + string2 + " swappedSlot=" + n11 + " stackDepth=" + n10 + " ghost=" + bl2;
            objectArray3[0] = l14;
            tB.b(objectArray3);
        }
        if (this.A.b()) {
            Object[] objectArray = new Object[2];
            objectArray[1] = "onRotate: ghost mode";
            objectArray[0] = l18;
            this.R.a(objectArray);
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l15;
        this.A.e(objectArray);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l16;
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = this.A.d(new Object[0]);
        objectArray5[1] = l22;
        objectArray5[0] = this.A.a((Object[])objectArray4).interactMode;
        if (rotationEvent.b(objectArray5)) {
            block75: {
                try {
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = l16;
                    if (rotationEvent.a(new Object[0]) != this.A.a((Object[])objectArray6).interactMode) break block75;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray7 = new Object[2];
                objectArray7[1] = "onRotate: rotation already claimed by another module";
                objectArray7[0] = l18;
                this.R.a(objectArray7);
            }
            if (!tB.b) return;
            try {
                if (lO.l.player == null) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray8 = new Object[2];
            objectArray8[1] = "Sur.onRotate SKIP (shouldSkip)";
            objectArray8[0] = l14;
            tB.b(objectArray8);
            return;
        }
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l23;
        if (StringDecryptor.a("r", (Object)objectArray9, (long)-9088398910872692083L, (long)l25) != false) {
            Object[] objectArray10 = new Object[2];
            objectArray10[1] = "Skipping due to spigot limit";
            objectArray10[0] = l12;
            StringDecryptor.a("r", (Object)objectArray10, (long)-9081861711746983429L, (long)l25);
            Object[] objectArray11 = new Object[2];
            objectArray11[1] = "onRotate: spigot interaction limit";
            objectArray11[0] = l18;
            this.R.a(objectArray11);
            return;
        }
        if (this.ad > 0) {
            Object[] objectArray12 = new Object[2];
            objectArray12[1] = "onRotate: " + this.ad + " delay ticks left";
            objectArray12[0] = l18;
            this.R.a(objectArray12);
            --this.ad;
            return;
        }
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l20;
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l;
        Object[] objectArray15 = new Object[3];
        objectArray15[2] = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray14, (long)-9046018835948597193L, (long)l25);
        objectArray15[1] = uD.a(objectArray13);
        objectArray15[0] = l21;
        this.R.b(objectArray15);
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l19;
        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray16, (long)-9194768161795519998L, (long)l25) == false) {
            Object[] objectArray17 = new Object[2];
            objectArray17[1] = "onRotate: calculate() false";
            objectArray17[0] = l12;
            StringDecryptor.a("r", (Object)objectArray17, (long)-9081861711746983429L, (long)l25);
            Object[] objectArray18 = new Object[2];
            objectArray18[1] = rotationEvent;
            objectArray18[0] = l24;
            this.R.c(objectArray18);
            return;
        }
        Object[] objectArray19 = new Object[2];
        objectArray19[1] = "onRotate: calculate() true, actions.length=" + this.T.length;
        objectArray19[0] = l12;
        StringDecryptor.a("r", (Object)objectArray19, (long)-9081861711746983429L, (long)l25);
        if (tB.b) {
            StringBuilder stringBuilder = new StringBuilder("[Sur.T @%d] onRotate: %d actions:".formatted(lO.l.player.tickCount, this.T.length));
            for (int i = 0; i < this.T.length; ++i) {
                Object object3;
                object2 = this.T[i];
                if (object2 instanceof BlockHitResult) {
                    BlockHitResult blockHitResult = (BlockHitResult)object2;
                    blockPos = blockHitResult.getBlockPos();
                    bl = lO.l.level.getBlockState(blockPos).isAir();
                    object = bl ? blockPos : blockPos.relative(blockHitResult.getDirection());
                    Object[] objectArray20 = new Object[5];
                    objectArray20[0] = i;
                    objectArray20[1] = blockPos.toShortString();
                    objectArray20[2] = bl;
                    objectArray20[3] = ((Vec3i)object).toShortString();
                    objectArray20[4] = lO.l.level.getBlockState((BlockPos)object).getBlock().getName().getString();
                    stringBuilder.append(" [%d]=%s(air=%b,target=%s,state=%s)".formatted(objectArray20));
                    continue;
                }
                try {
                    object3 = object2;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (!(object3 instanceof EntityHitResult)) continue;
                hitResult = (EntityHitResult)object2;
                Object[] objectArray21 = new Object[2];
                objectArray21[0] = i;
                objectArray21[1] = ((EntityHitResult)hitResult).getEntity().getName().getString();
                stringBuilder.append(" [%d]=entity(%s)".formatted(objectArray21));
            }
            Object[] objectArray22 = new Object[3];
            objectArray22[2] = l11;
            objectArray22[1] = new Object[0];
            objectArray22[0] = stringBuilder.toString();
            ChatUtility.c(objectArray22);
        }
        if (!this.A.d(new Object[0])) return;
        int n = 0;
        while (n < this.T.length) {
            block78: {
                boolean bl3;
                block76: {
                    boolean bl4;
                    block81: {
                        block77: {
                            boolean bl5;
                            block80: {
                                HitResult hitResult2 = this.T[n];
                                object2 = hitResult2.getLocation();
                                bl3 = false;
                                if (!(hitResult2 instanceof BlockHitResult)) break block76;
                                hitResult = (BlockHitResult)hitResult2;
                                blockPos = ((BlockHitResult)hitResult).getBlockPos();
                                bl = lO.l.level.getBlockState(blockPos).isAir();
                                object = ((IBlockHitResult)((Object)hitResult)).boze$getAttack();
                                if (object == null) break block80;
                                AABB aABB = S.makeBoundingBox((Vec3)object);
                                if (aABB.contains(lO.l.player.getEyePosition())) break block78;
                                object2 = object;
                                bl3 = true;
                                break block76;
                            }
                            try {
                                bl5 = bl;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (!bl5) break block76;
                            Object[] objectArray23 = new Object[1];
                            objectArray23[0] = l16;
                            if (this.A.a(objectArray23) != d1.Grim) break block77;
                            bl4 = true;
                            break block81;
                        }
                        bl4 = false;
                    }
                    Object[] objectArray24 = new Object[2];
                    objectArray24[1] = bl4;
                    objectArray24[0] = l10;
                    try {
                        if (StringDecryptor.a("r", (Object)objectArray24, (long)-9012445058945423241L, (long)l25) == false) break block76;
                        break block78;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                }
                Object[] objectArray25 = new Object[2];
                objectArray25[1] = object2;
                objectArray25[0] = l17;
                rotationEvent.c(objectArray25);
                this.ac = n;
                Object[] objectArray26 = new Object[3];
                objectArray26[2] = bl3;
                objectArray26[1] = rotationEvent;
                objectArray26[0] = l13;
                this.A.d(objectArray26);
                Object[] objectArray27 = new Object[2];
                objectArray27[1] = "First rotating action index " + this.ac;
                objectArray27[0] = l12;
                StringDecryptor.a("r", (Object)objectArray27, (long)-9081861711746983429L, (long)l25);
                return;
            }
            ++n;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=450)
    public void a(gH var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object[] v100 = new Object[0];
        Object[] v101 = new Object[0];
        Object[] v102 = new Object[0];
        Object[] v103 = new Object[0];
        Object[] v104 = new Object[0];
        Object[] v105 = new Object[0];
        Object[] v106 = new Object[0];
        Object[] v107 = new Object[0];
        Object[] v108 = new Object[0];
        Object[] v109 = new Object[0];
        Object v11 = null;
        Object v110 = null;
        Object v111 = null;
        Object v112 = null;
        Object[] v113 = new Object[0];
        Object[] v115 = new Object[0];
        Object[] v116 = new Object[0];
        Object[] v117 = new Object[0];
        Object v118 = null;
        Object v119 = null;
        Object v12 = null;
        Object v120 = null;
        boolean v121 = false;
        Object[] v122 = new Object[0];
        Object v123 = null;
        Object v124 = null;
        Object[] v125 = new Object[0];
        Object[] v126 = new Object[0];
        Object v127 = null;
        Object v128 = null;
        Object v129 = null;
        Object v13 = null;
        Object[] v131 = new Object[0];
        boolean v133 = false;
        Object[] v134 = new Object[0];
        Object v135 = null;
        Object v136 = null;
        Object[] v137 = new Object[0];
        Object v138 = null;
        Object[] v14 = new Object[0];
        Object v140 = null;
        Object v141 = null;
        Object[] v142 = new Object[0];
        Object v143 = null;
        Object[] v146 = new Object[0];
        Object v147 = null;
        Object v148 = null;
        Object v149 = null;
        Object v15 = null;
        String v151 = null;
        Object v152 = null;
        Object v153 = null;
        Object v154 = null;
        Object[] v155 = new Object[0];
        Object v156 = null;
        Object v157 = null;
        Object v158 = null;
        Object v159 = null;
        Object v16 = null;
        boolean v161 = false;
        Object[] v162 = new Object[0];
        Object[] v163 = new Object[0];
        Object v164 = null;
        Object v165 = null;
        Object v166 = null;
        Object v167 = null;
        Object v168 = null;
        Object v169 = null;
        Object[] v17 = new Object[0];
        boolean v170 = false;
        Object[] v171 = new Object[0];
        Object[] v172 = new Object[0];
        Object[] v173 = new Object[0];
        Object[] v174 = new Object[0];
        Object[] v175 = new Object[0];
        Object[] v176 = new Object[0];
        Object[] v177 = new Object[0];
        Object[] v178 = new Object[0];
        Object v179 = null;
        Object v18 = null;
        Object v180 = null;
        Object[] v181 = new Object[0];
        Object[] v182 = new Object[0];
        Object v183 = null;
        Object v184 = null;
        Object v185 = null;
        Object v187 = null;
        Object[] v188 = new Object[0];
        Object v189 = null;
        Object[] v19 = new Object[0];
        Object v190 = null;
        Object[] v191 = new Object[0];
        Object v192 = null;
        Object[] v193 = new Object[0];
        Object v2 = null;
        Object[] v20 = new Object[0];
        Object[] v21 = new Object[0];
        Object v22 = null;
        Object v23 = null;
        Object[] v24 = new Object[0];
        Object[] v25 = new Object[0];
        Object[] v26 = new Object[0];
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object[] v3 = new Object[0];
        String v31 = null;
        Object[] v32 = new Object[0];
        Object[] v33 = new Object[0];
        Object v34 = null;
        Object v35 = null;
        Object[] v36 = new Object[0];
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v41 = null;
        Object[] v44 = new Object[0];
        Object[] v45 = new Object[0];
        Object[] v46 = new Object[0];
        Object v47 = null;
        Object v48 = null;
        Object[] v49 = new Object[0];
        Object v5 = null;
        Object[] v52 = new Object[0];
        Object[] v53 = new Object[0];
        Object v54 = null;
        Object v55 = null;
        Object[] v56 = new Object[0];
        Object v57 = null;
        Object v58 = null;
        Object v59 = null;
        Object v6 = null;
        Object v61 = null;
        Object[] v64 = new Object[0];
        Object v65 = null;
        Object v66 = null;
        Object[] v67 = new Object[0];
        Object[] v68 = new Object[0];
        Object[] v69 = new Object[0];
        Object v70 = null;
        Object v71 = null;
        Object v72 = null;
        Object v75 = null;
        Object[] v77 = new Object[0];
        Object[] v78 = new Object[0];
        Object v79 = null;
        Object v8 = null;
        Object v80 = null;
        Object v81 = null;
        Object[] v82 = new Object[0];
        Object[] v83 = new Object[0];
        Object[] v84 = new Object[0];
        Object v85 = null;
        Object v86 = null;
        Object v87 = null;
        Object[] v89 = new Object[0];
        Object v9 = null;
        Object v91 = null;
        Object[] v93 = new Object[0];
        Object[] v95 = new Object[0];
        Object[] v96 = new Object[0];
        Object v97 = null;
        Object v98 = null;
        Object v99 = null;
        Object var100_69 = null;
        Object var101_70 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        long var20_11 = 0L;
        long var22_12 = 0L;
        long var24_13 = 0L;
        long var26_14 = 0L;
        long var28_15 = 0L;
        long var2_2 = 0L;
        long var30_16 = 0L;
        long var32_17 = 0L;
        long var34_18 = 0L;
        long var36_19 = 0L;
        long var38_20 = 0L;
        long var40_21 = 0L;
        long var42_22 = 0L;
        long var44_23 = 0L;
        long var46_24 = 0L;
        long var48_25 = 0L;
        long var4_3 = 0L;
        long var50_26 = 0L;
        long var52_27 = 0L;
        long var54_28 = 0L;
        long var56_29 = 0L;
        long var58_30 = 0L;
        long var60_31 = 0L;
        long var62_32 = 0L;
        long var64_33 = 0L;
        long var66_34 = 0L;
        long var68_35 = 0L;
        long var6_4 = 0L;
        long var70_36 = 0L;
        long var72_37 = 0L;
        Object var74_53 = null;
        Object var75_54 = null;
        Object var76_55 = null;
        Object var77_56 = null;
        Object var78_38 = null;
        Object var79_46 = null;
        Object var80_47 = null;
        Object var80_48 = null;
        Object var81_49 = null;
        Object var81_50 = null;
        Object var82_51 = null;
        Object var82_52 = null;
        Object var83_57 = null;
        Object var84_58 = null;
        Object var85_59 = null;
        boolean var86_60 = false;
        Object var86_61 = null;
        Object var87_62 = null;
        Object var87_63 = null;
        Object var88_39 = null;
        Object var89_40 = null;
        long var8_5 = 0L;
        Object var90_41 = null;
        Object var91_42 = null;
        Object var92_43 = null;
        Object var93_44 = null;
        Object var94_45 = null;
        Object var95_64 = null;
        Object var96_65 = null;
        Object var97_66 = null;
        Object var98_67 = null;
        Object var99_68 = null;
        block305: {
            block320: {
                block306: {
                    block311: {
                        block294: {
                            block293: {
                                block312: {
                                    block292: {
                                        block291: {
                                            block290: {
                                                block289: {
                                                    block288: {
                                                        block287: {
                                                            block286: {
                                                                block285: {
                                                                    block309: {
                                                                        block282: {
                                                                            block310: {
                                                                                block283: {
                                                                                    block281: {
                                                                                        block278: {
                                                                                            block308: {
                                                                                                block280: {
                                                                                                    block307: {
                                                                                                        block279: {
                                                                                                            block277: {
                                                                                                                v0 = var2_2 = lO.bb ^ 12202722830261L;
                                                                                                                var4_3 = v0 ^ 41184496537776L;
                                                                                                                var6_4 = v0 ^ 2610917251333L;
                                                                                                                var8_5 = v0 ^ 133827492206902L;
                                                                                                                var10_6 = v0 ^ 21048577443858L;
                                                                                                                var12_7 = v0 ^ 76108303804029L;
                                                                                                                var14_8 = v0 ^ 112212603175336L;
                                                                                                                var16_9 = v0 ^ 127456032189217L;
                                                                                                                var18_10 = v0 ^ 16227636879310L;
                                                                                                                var20_11 = v0 ^ 123649494953872L;
                                                                                                                var22_12 = v0 ^ 47375150699707L;
                                                                                                                var24_13 = v0 ^ 126132168482206L;
                                                                                                                var26_14 = v0 ^ 86405134941358L;
                                                                                                                var28_15 = v0 ^ 75501279896925L;
                                                                                                                var30_16 = v0 ^ 59605798418889L;
                                                                                                                var32_17 = v0 ^ 105844164774858L;
                                                                                                                var34_18 = v0 ^ 128470436091523L;
                                                                                                                var36_19 = v0 ^ 20044661369855L;
                                                                                                                var38_20 = v0 ^ 14383376666025L;
                                                                                                                var40_21 = v0 ^ 53643420025504L;
                                                                                                                var42_22 = v0 ^ 81058154721252L;
                                                                                                                var44_23 = v0 ^ 35897083247823L;
                                                                                                                var46_24 = v0 ^ 120804893830219L;
                                                                                                                var48_25 = v0 ^ 78684125236818L;
                                                                                                                var50_26 = v0 ^ 73699583735239L;
                                                                                                                var52_27 = v0 ^ 126687310731456L;
                                                                                                                var54_28 = v0 ^ 30423043551736L;
                                                                                                                var56_29 = v0 ^ 25581519745625L;
                                                                                                                var58_30 = v0 ^ 121851379047568L;
                                                                                                                var60_31 = v0 ^ 77229675881908L;
                                                                                                                var62_32 = v0 ^ 128638494708499L;
                                                                                                                var64_33 = v0 ^ 129512898150592L;
                                                                                                                var66_34 = v0 ^ 62488984107666L;
                                                                                                                var68_35 = v0 ^ 27012213022024L;
                                                                                                                var70_36 = v0 ^ 17894882454089L;
                                                                                                                var72_37 = v0 ^ 63774913742641L;
                                                                                                                var78_38 = wo.b();
                                                                                                                try {
                                                                                                                    if (!tD.a) break block277;
                                                                                                                }
                                                                                                                catch (MatchException v1) {
                                                                                                                    throw v1;
                                                                                                                }
                                                                                                                catch (MatchException v2) {
                                                                                                                    throw v2;
                                                                                                                }
                                                                                                                v3 = new Object[2];
                                                                                                                v3[1] = "Sur.onInteract(" + String.valueOf((Object)var1_1.b) + ")";
                                                                                                                v3[0] = var60_31;
                                                                                                                tD.b(v3);
                                                                                                            }
                                                                                                            if (!tB.b) break block278;
                                                                                                            try {
                                                                                                                v4 = lO.l.player;
                                                                                                            }
                                                                                                            catch (MatchException v5) {
                                                                                                                throw v5;
                                                                                                            }
                                                                                                            catch (MatchException v6) {
                                                                                                                throw v6;
                                                                                                            }
                                                                                                            if (v4 == null) break block278;
                                                                                                            v8 = lO.l.player.tickCount;
                                                                                                            v9 = String.valueOf((Object)var1_1.b);
                                                                                                            try {
                                                                                                                if (this.T == null) break block279;
                                                                                                            }
                                                                                                            catch (MatchException v10) {
                                                                                                                throw v10;
                                                                                                            }
                                                                                                            catch (MatchException v11) {
                                                                                                                throw v11;
                                                                                                            }
                                                                                                            v12 = this.T.length;
                                                                                                            break block307;
                                                                                                        }
                                                                                                        v12 = "null";
                                                                                                    }
                                                                                                    v13 = String.valueOf(v12);
                                                                                                    v14 = new Object[1];
                                                                                                    v14[0] = var30_16;
                                                                                                    try {
                                                                                                        if (tB.a(v14) == null) break block280;
                                                                                                    }
                                                                                                    catch (MatchException v15) {
                                                                                                        throw v15;
                                                                                                    }
                                                                                                    catch (MatchException v16) {
                                                                                                        throw v16;
                                                                                                    }
                                                                                                    v17 = new Object[1];
                                                                                                    v17[0] = var30_16;
                                                                                                    v18 = tB.a((Object[])v17).c;
                                                                                                    break block308;
                                                                                                }
                                                                                                v18 = "null";
                                                                                            }
                                                                                            v19 = new Object[1];
                                                                                            v19[0] = var66_34;
                                                                                            var88_39 = lO.l.player.getMainHandItem().getHoverName().getString();
                                                                                            var89_40 = tB.c(new Object[0]);
                                                                                            var90_41 = tB.b(v19);
                                                                                            var91_42 = v18;
                                                                                            var92_43 = v13;
                                                                                            var93_44 = v9;
                                                                                            var94_45 = v8;
                                                                                            v20 = new Object[2];
                                                                                            v20[1] = "Sur.onInteract START @" + var94_45 + " type=" + var93_44 + " actions=" + var92_43 + " swappedMod=" + var91_42 + " swappedSlot=" + var90_41 + " stackDepth=" + var89_40 + " mainHand=" + var88_39;
                                                                                            v20[0] = var64_33;
                                                                                            tB.b(v20);
                                                                                        }
                                                                                        v21 = new Object[2];
                                                                                        v21[1] = var28_15;
                                                                                        v21[0] = this.A.c.a() != false && this.A.a() != false;
                                                                                        var79_46 = lc_.a(v21);
                                                                                        try {
                                                                                            if (var79_46) break block281;
                                                                                        }
                                                                                        catch (MatchException v22) {
                                                                                            throw v22;
                                                                                        }
                                                                                        catch (MatchException v23) {
                                                                                            throw v23;
                                                                                        }
                                                                                        v24 = new Object[1];
                                                                                        v24[0] = var22_12;
                                                                                        v25 = new Object[3];
                                                                                        v25[2] = this.A.d(new Object[0]);
                                                                                        v25[1] = this.A.a((Object[])v24).type;
                                                                                        v25[0] = var34_18;
                                                                                        if (!var1_1.b(v25)) break block309;
                                                                                    }
                                                                                    try {
                                                                                        v26 = new Object[1];
                                                                                        v26[0] = var22_12;
                                                                                        if (var1_1.b != this.A.a((Object[])v26).type) break block282;
                                                                                    }
                                                                                    catch (MatchException v27) {
                                                                                        throw v27;
                                                                                    }
                                                                                    catch (MatchException v28) {
                                                                                        throw v28;
                                                                                    }
                                                                                    v29 = this.R;
                                                                                    if (!var79_46) break block283;
                                                                                    v31 = "onInteract: skipTask, using an item or StrictMultiTask while mining";
                                                                                    break block310;
                                                                                }
                                                                                v31 = "onInteract: event already dirty, another module interacted first";
                                                                            }
                                                                            v32 = new Object[2];
                                                                            v32[1] = v31;
                                                                            v32[0] = var56_29;
                                                                            v29.a(v32);
                                                                        }
                                                                        v33 = new Object[2];
                                                                        v33[1] = "onInteract: skipped (shouldSkip or multiTask)";
                                                                        v33[0] = var68_35;
                                                                        StringDecryptor.a("r", (Object)v33, (long)5559110383040943400L, (long)var2_2);
                                                                        if (tB.b == false) return;
                                                                        try {
                                                                            if (lO.l.player == null) return;
                                                                        }
                                                                        catch (MatchException v34) {
                                                                            throw v34;
                                                                        }
                                                                        catch (MatchException v35) {
                                                                            throw v35;
                                                                        }
                                                                        v36 = new Object[2];
                                                                        v36[1] = "Sur.onInteract SKIP (shouldSkip/multiTask)";
                                                                        v36[0] = var64_33;
                                                                        tB.b(v36);
                                                                        return;
                                                                    }
                                                                    if (!this.A.b()) {
                                                                        block284: {
                                                                            try {
                                                                                v37 = this;
                                                                            }
                                                                            catch (MatchException v38) {
                                                                                throw v38;
                                                                            }
                                                                            catch (MatchException v39) {
                                                                                throw v39;
                                                                            }
                                                                            if (v37.T == null) break block284;
                                                                            v41 = this.T.length;
                                                                            if (v41 != 0) break block285;
                                                                        }
                                                                        v44 = new Object[2];
                                                                        v44[1] = var10_6;
                                                                        v44[0] = var1_1;
                                                                        this.R.b(v44);
                                                                        v45 = new Object[1];
                                                                        v45[0] = var46_24;
                                                                        this.P.a(v45);
                                                                        this.T = null;
                                                                        this.ac = 0;
                                                                        return;
                                                                    }
                                                                }
                                                                if (!this.A.b()) {
                                                                    v46 = new Object[2];
                                                                    v46[1] = "onInteract: " + this.T.length + " placements pending, fireworks wait";
                                                                    v46[0] = var56_29;
                                                                    this.R.a(v46);
                                                                }
                                                                try {
                                                                    if (this.T != null) break block286;
                                                                }
                                                                catch (MatchException v47) {
                                                                    throw v47;
                                                                }
                                                                catch (MatchException v48) {
                                                                    throw v48;
                                                                }
                                                                v49 = new Object[2];
                                                                v49[1] = "onInteract: actions==null, skipping";
                                                                v49[0] = var68_35;
                                                                StringDecryptor.a("r", (Object)v49, (long)5559110383040943400L, (long)var2_2);
                                                                if (tB.b == false) return;
                                                                if (lO.l.player == null) return;
                                                                v52 = new Object[2];
                                                                v52[1] = "Sur.onInteract SKIP (actions==null)";
                                                                v52[0] = var64_33;
                                                                tB.b(v52);
                                                                return;
                                                            }
                                                            v53 = new Object[2];
                                                            v53[1] = "onInteract: actions.length=" + this.T.length + " ghost=" + this.A.b();
                                                            v53[0] = var68_35;
                                                            StringDecryptor.a("r", (Object)v53, (long)5559110383040943400L, (long)var2_2);
                                                            try {
                                                                if (!this.A.h(new Object[0])) break block287;
                                                            }
                                                            catch (MatchException v54) {
                                                                throw v54;
                                                            }
                                                            catch (MatchException v55) {
                                                                throw v55;
                                                            }
                                                            this.T = null;
                                                            this.ac = 0;
                                                            return;
                                                        }
                                                        if (!this.A.b()) break block311;
                                                        try {
                                                            v56 = new Object[1];
                                                            v56[0] = var58_30;
                                                            this.A.a(v56);
                                                            v57 = this;
                                                        }
                                                        catch (MatchException v58) {
                                                            throw v58;
                                                        }
                                                        catch (MatchException v59) {
                                                            throw v59;
                                                        }
                                                        if (v57.V == null) break block288;
                                                        v61 = this;
                                                        if (v61.W != null) break block289;
                                                    }
                                                    try {
                                                        v64 = new Object[1];
                                                        v64[0] = var12_7;
                                                        if (this.A.e(v64) != false) return;
                                                    }
                                                    catch (MatchException v65) {
                                                        throw v65;
                                                    }
                                                    catch (MatchException v66) {
                                                        throw v66;
                                                    }
                                                    v67 = new Object[1];
                                                    v67[0] = var48_25;
                                                    this.A.c(v67);
                                                    return;
                                                }
                                                v68 = new Object[3];
                                                v68[2] = this.A.M;
                                                v68[1] = var14_8;
                                                v68[0] = (dV)this.A.L.a();
                                                v69 = new Object[2];
                                                v69[1] = var6_4;
                                                v69[0] = uy_.a(v68);
                                                var80_47 = tr_.i(v69);
                                                try {
                                                    if (var80_47 == -1) break block290;
                                                }
                                                catch (MatchException v70) {
                                                    throw v70;
                                                }
                                                catch (MatchException v71) {
                                                    throw v71;
                                                }
                                                v72 = lO.l.player.getInventory().getSelectedSlot();
                                                if (v72 == var80_47) break block291;
                                            }
                                            v75 = this;
                                            v77 = new Object[1];
                                            v77[0] = var12_7;
                                            if (!v75.A.e(v77)) {
                                                v78 = new Object[1];
                                                v78[0] = var48_25;
                                                this.A.c(v78);
                                            }
                                            this.T = null;
                                            this.V = null;
                                            this.Y.a(new Object[0]);
                                            return;
                                        }
                                        try {
                                            if (kd_.x.O != null) break block292;
                                        }
                                        catch (MatchException v79) {
                                            throw v79;
                                        }
                                        catch (MatchException v80) {
                                            throw v80;
                                        }
                                        v81 = new hc_(lO.l.player);
                                        break block312;
                                    }
                                    v81 = kd_.x.O;
                                }
                                var81_49 = v81;
                                v82 = new Object[1];
                                v82[0] = var52_27;
                                v83 = new Object[4];
                                v83[3] = true;
                                v83[2] = var81_49;
                                v83[1] = var42_22;
                                v83[0] = lD.b(v82);
                                var82_51 = va_.b(v83);
                                v84 = new Object[3];
                                v84[2] = var20_11;
                                v84[1] = var82_51;
                                v84[0] = this.V;
                                try {
                                    if (!jX.a(v84)) break block293;
                                }
                                catch (MatchException v85) {
                                    throw v85;
                                }
                                catch (MatchException v86) {
                                    throw v86;
                                }
                                v87 = this;
                                v89 = new Object[2];
                                v89[1] = this.A.j.d(new Object[0]) * 50.0;
                                v89[0] = var18_10;
                                if (!v87.Y.a(v89)) break block294;
                                v91 = this;
                                v93 = new Object[2];
                                v93[1] = var8_5;
                                v93[0] = this.V;
                                if (!v91.A.c(v93)) break block294;
                                ((KeyBindingAccessor)lO.l.options.keyUse).setClickCount(1);
                                v95 = new Object[1];
                                v95[0] = var16_9;
                                this.A.b(v95);
                                this.Y.a(new Object[0]);
                                this.A.j.e(new Object[0]);
                                v96 = new Object[2];
                                v96[1] = this.V;
                                v96[0] = var38_20;
                                this.z.a(v96);
                                break block294;
                            }
                            try {
                                v97 = this;
                            }
                            catch (MatchException v98) {
                                throw v98;
                            }
                            catch (MatchException v99) {
                                throw v99;
                            }
                            v100 = new Object[1];
                            v100[0] = var12_7;
                            if (!v97.A.e(v100)) {
                                v101 = new Object[1];
                                v101[0] = var48_25;
                                this.A.c(v101);
                            }
                            this.Y.a(new Object[0]);
                        }
                        this.T = null;
                        this.V = null;
                        return;
                    }
                    for (var80_48 = 0; var80_48 < this.T.length; ++var80_48) {
                        block318: {
                            block319: {
                                block304: {
                                    block316: {
                                        block317: {
                                            block303: {
                                                block314: {
                                                    block315: {
                                                        block302: {
                                                            block301: {
                                                                block300: {
                                                                    block313: {
                                                                        block298: {
                                                                            block296: {
                                                                                block295: {
                                                                                    var81_50 = this.T[var80_48];
                                                                                    if (var81_50.getType() != HitResult.Type.BLOCK) continue;
                                                                                    v102 = new Object[3];
                                                                                    v102[2] = this.A.M;
                                                                                    v102[1] = var14_8;
                                                                                    v102[0] = (dV)this.A.L.a();
                                                                                    v103 = new Object[1];
                                                                                    v103[0] = var26_14;
                                                                                    v104 = new Object[3];
                                                                                    v104[2] = this.A.a(v103);
                                                                                    v104[1] = uy_.a(v102);
                                                                                    v104[0] = var72_37;
                                                                                    var82_52 = tr_.h(v104);
                                                                                    if (var82_52 == -1) {
                                                                                        v105 = new Object[2];
                                                                                        v105[1] = "No valid blocks found in inventory";
                                                                                        v105[0] = var68_35;
                                                                                        StringDecryptor.a("r", (Object)v105, (long)5559110383040943400L, (long)var2_2);
                                                                                        this.T = null;
                                                                                        break;
                                                                                    }
                                                                                    var83_57 = (BlockHitResult)var81_50;
                                                                                    var84_58 = var83_57.getBlockPos();
                                                                                    var85_59 = lO.l.level.getBlockState(var84_58).isAir();
                                                                                    if (!var85_59) {
                                                                                        var84_58 = var84_58.relative(var83_57.getDirection());
                                                                                    }
                                                                                    v106 = new Object[4];
                                                                                    v106[3] = lO.l.player;
                                                                                    v106[2] = var84_58;
                                                                                    v106[1] = var24_13;
                                                                                    v106[0] = var83_57.getBlockPos();
                                                                                    if (this.A.i(v106)) {
                                                                                        v107 = new Object[2];
                                                                                        v107[1] = "Awaiting block update at " + String.valueOf(var84_58);
                                                                                        v107[0] = var68_35;
                                                                                        StringDecryptor.a("r", (Object)v107, (long)5559110383040943400L, (long)var2_2);
                                                                                        continue;
                                                                                    }
                                                                                    v108 = new Object[1];
                                                                                    v108[0] = var4_3;
                                                                                    if (StringDecryptor.a("r", (Object)v108, (long)5552048575664100958L, (long)var2_2) != false) {
                                                                                        v109 = new Object[2];
                                                                                        v109[1] = "Reached spigot limit";
                                                                                        v109[0] = var68_35;
                                                                                        StringDecryptor.a("r", (Object)v109, (long)5559110383040943400L, (long)var2_2);
                                                                                        break;
                                                                                    }
                                                                                    if (tB.b) {
                                                                                        try {
                                                                                            v110 = this;
                                                                                        }
                                                                                        catch (MatchException v111) {
                                                                                            throw v111;
                                                                                        }
                                                                                        catch (MatchException v112) {
                                                                                            throw v112;
                                                                                        }
                                                                                        v113 = new Object[1];
                                                                                        v113[0] = var26_14;
                                                                                        if (v110.A.a(v113) != dN.Alt) break block295;
                                                                                        v115 = new Object[7];
                                                                                        v115[0] = lO.l.player.tickCount;
                                                                                        v115[1] = var82_52;
                                                                                        v115[2] = lO.l.player.getMainHandItem().getHoverName().getString();
                                                                                        v115[3] = var83_57.getBlockPos().toShortString();
                                                                                        v115[4] = var85_59;
                                                                                        v115[5] = var84_58.toShortString();
                                                                                        v115[6] = lO.l.level.getBlockState(var84_58).getBlock().getName().getString();
                                                                                        v116 = new Object[3];
                                                                                        v116[2] = var36_19;
                                                                                        v116[1] = new Object[0];
                                                                                        v116[0] = "[Sur.T @%d] begin(Alt, %d), mainHand=%s, pos=%s, airPlace=%b, targetPos=%s, targetState=%s".formatted(v115);
                                                                                        ChatUtility.c(v116);
                                                                                    }
                                                                                }
                                                                                v117 = new Object[1];
                                                                                v117[0] = var26_14;
                                                                                v118 = this.A.a(v117);
                                                                                try {
                                                                                    if (this.A.v.a().booleanValue()) {
                                                                                    }
                                                                                    // pseudo: GOTO lbl_1000
                                                                                }
                                                                                catch (MatchException v119) {
                                                                                    throw v119;
                                                                                }
                                                                                catch (MatchException v120) {
                                                                                    throw v120;
                                                                                }
                                                                                if (this.A.v.e(new Object[0])) {
                                                                                    v121 = true;
                                                                                } else lbl_1000:
                                                                                // 2 sources

                                                                                {
                                                                                    v121 = false;
                                                                                }
                                                                                v122 = new Object[4];
                                                                                v122[3] = v121;
                                                                                v122[2] = var82_52;
                                                                                v122[1] = var32_17;
                                                                                v122[0] = v118;
                                                                                try {
                                                                                    if (this.P.b(v122)) break block296;
                                                                                }
                                                                                catch (MatchException v123) {
                                                                                    throw v123;
                                                                                }
                                                                                catch (MatchException v124) {
                                                                                    throw v124;
                                                                                }
                                                                                v125 = new Object[2];
                                                                                v125[1] = "Failed to swap to slot " + var82_52;
                                                                                v125[0] = var68_35;
                                                                                StringDecryptor.a("r", (Object)v125, (long)5559110383040943400L, (long)var2_2);
                                                                                break;
                                                                            }
                                                                            v126 = new Object[2];
                                                                            v126[1] = "Placing block at " + var84_58.toShortString() + " using slot " + var82_52;
                                                                            v126[0] = var68_35;
                                                                            StringDecryptor.a("r", (Object)v126, (long)5559110383040943400L, (long)var2_2);
                                                                            if (!this.A.d(new Object[0])) break block300;
                                                                            try {
                                                                                v127 = var85_59;
                                                                            }
                                                                            catch (MatchException v128) {
                                                                                throw v128;
                                                                            }
                                                                            catch (MatchException v129) {
                                                                                throw v129;
                                                                            }
                                                                            if (!v127) { /* pseudo: break block297 */ }
                                                                            v131 = new Object[1];
                                                                            v131[0] = var22_12;
                                                                            if (this.A.a(v131) != d1.Grim) break block298;
                                                                            v133 = true;
                                                                            break block313;
                                                                        }
                                                                        v133 = false;
                                                                    }
                                                                    v134 = new Object[2];
                                                                    v134[1] = v133;
                                                                    v134[0] = var70_36;
                                                                    if (StringDecryptor.a("r", (Object)v134, (long)5637960743058646180L, (long)var2_2) == false) {
                                                                        try {
                                                                            if (var80_48 <= this.ac) { /* pseudo: break block299 */ }
                                                                        }
                                                                        catch (MatchException v135) {
                                                                            throw v135;
                                                                        }
                                                                        catch (MatchException v136) {
                                                                            throw v136;
                                                                        }
                                                                        v137 = new Object[2];
                                                                        v137[1] = var83_57.getLocation();
                                                                        v137[0] = var62_32;
                                                                        v138 = this.A.b(v137);
                                                                        if (!v138) {
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        if (var80_48 != this.ac && (var86_61 = ((IBlockHitResult)var83_57).boze$getAttack()) != null) {
                                                                            var87_63 = lO.S.makeBoundingBox(var86_61);
                                                                            try {
                                                                                if (var87_63.contains(lO.l.player.getEyePosition())) break block300;
                                                                            }
                                                                            catch (MatchException v140) {
                                                                                throw v140;
                                                                            }
                                                                            catch (MatchException v141) {
                                                                                throw v141;
                                                                            }
                                                                            v142 = new Object[2];
                                                                            v142[1] = var86_61;
                                                                            v142[0] = var62_32;
                                                                            v143 = this.A.b(v142);
                                                                            if (!v143) {
                                                                                break;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                var86_60 = false;
                                                                v146 = new Object[3];
                                                                v146[2] = var83_57;
                                                                v146[1] = var50_26;
                                                                v146[0] = this.A;
                                                                var87_62 = uz_.b(v146);
                                                                try {
                                                                    if (!var87_62) break block301;
                                                                }
                                                                catch (MatchException v147) {
                                                                    throw v147;
                                                                }
                                                                catch (MatchException v148) {
                                                                    throw v148;
                                                                }
                                                                v149 = this;
                                                                if (v149.A.F.a() == dX.On) {
                                                                    var86_60 = true;
                                                                }
                                                            }
                                                            this.ab = var82_52;
                                                            if (!tD.a) break block314;
                                                            try {
                                                                v151 = "Sur.onInteract";
                                                                if (var82_52 != -2) break block302;
                                                            }
                                                            catch (MatchException v152) {
                                                                throw v152;
                                                            }
                                                            catch (MatchException v153) {
                                                                throw v153;
                                                            }
                                                            v154 = InteractionHand.OFF_HAND;
                                                            break block315;
                                                        }
                                                        v154 = InteractionHand.MAIN_HAND;
                                                    }
                                                    v155 = new Object[5];
                                                    v155[4] = null;
                                                    v155[3] = var44_23;
                                                    v155[2] = var83_57.getBlockPos();
                                                    v155[1] = v154;
                                                    v155[0] = v151;
                                                    tD.e(v155);
                                                }
                                                if (!lO.l.level.getBlockState(var83_57.getBlockPos()).isAir()) break block316;
                                                try {
                                                    v156 = var83_57;
                                                    v157 = var82_52;
                                                }
                                                catch (MatchException v158) {
                                                    throw v158;
                                                }
                                                catch (MatchException v159) {
                                                    throw v159;
                                                }
                                                if (v157 != -2) break block303;
                                                v161 = true;
                                                break block317;
                                            }
                                            v161 = false;
                                        }
                                        v162 = new Object[3];
                                        v162[2] = var54_28;
                                        v162[1] = v161;
                                        v162[0] = v156;
                                        md_.a(v162);
                                        v163 = new Object[2];
                                        v163[1] = "Air placing";
                                        v163[0] = var68_35;
                                        StringDecryptor.a("r", (Object)v163, (long)5559110383040943400L, (long)var2_2);
                                        break block318;
                                    }
                                    try {
                                        v164 = var1_1;
                                        v165 = this;
                                        v166 = d2.Packet;
                                        v167 = this.A.w.a();
                                        if (this.A.D.a() == dT.Off) break block304;
                                    }
                                    catch (MatchException v168) {
                                        throw v168;
                                    }
                                    catch (MatchException v169) {
                                        throw v169;
                                    }
                                    v170 = true;
                                    break block319;
                                }
                                v170 = false;
                            }
                            var74_53 = var82_52 == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
                            var75_54 = var83_57;
                            var76_55 = v170;
                            var77_56 = v167;
                            v171 = new Object[7];
                            v171[6] = var74_53;
                            v171[5] = var75_54;
                            v171[4] = var76_55;
                            v171[3] = var77_56;
                            v171[2] = var40_21;
                            v171[1] = v166;
                            v171[0] = v165;
                            v164.e(v171);
                            v172 = new Object[2];
                            v172[1] = "Normal placing";
                            v172[0] = var68_35;
                            StringDecryptor.a("r", (Object)v172, (long)5559110383040943400L, (long)var2_2);
                        }
                        this.aa.a(new Object[0]);
                        this.ad = this.A.b(new Object[0]);
                        v173 = new Object[1];
                        v173[0] = var30_16;
                        if (tB.a(v173) != null) {
                            v174 = new Object[1];
                            v174[0] = var66_34;
                            v175 = new Object[1];
                            v175[0] = var30_16;
                            var95_64 = Boze.a((Object[])new Object[0]).d.a;
                            var96_65 = tB.a((Object[])v175).c;
                            var97_66 = tB.b(v174);
                            v176 = new Object[2];
                            v176[1] = "Placed block, Slot: " + var97_66 + ", Module: " + var96_65 + ", Last selected slot: " + var95_64;
                            v176[0] = var68_35;
                            StringDecryptor.a("r", (Object)v176, (long)5559110383040943400L, (long)var2_2);
                        } else {
                            v177 = new Object[2];
                            v177[1] = "Placed block without swapping, Last selected slot: " + Boze.a((Object[])new Object[0]).d.a;
                            v177[0] = var68_35;
                            StringDecryptor.a("r", (Object)v177, (long)5559110383040943400L, (long)var2_2);
                        }
                        uE.a.put(var84_58, System.currentTimeMillis());
                        v178 = new Object[2];
                        v178[1] = var83_57;
                        v178[0] = var38_20;
                        this.z.a(v178);
                        try {
                            if (!var86_60) continue;
                        }
                        catch (MatchException v179) {
                            throw v179;
                        }
                        catch (MatchException v180) {
                            throw v180;
                        }
                        v181 = new Object[2];
                        v181[1] = "Cancelling await for block at " + var84_58.toShortString();
                        v181[0] = var68_35;
                        StringDecryptor.a("r", (Object)v181, (long)5559110383040943400L, (long)var2_2);
                        uE.a.remove(var84_58);
                    }
                    v182 = new Object[1];
                    v182[0] = var46_24;
                    this.P.a(v182);
                    if (!tB.b) break block305;
                    try {
                        v183 = lO.l.player;
                    }
                    catch (MatchException v184) {
                        throw v184;
                    }
                    catch (MatchException v185) {
                        throw v185;
                    }
                    if (v183 == null) break block305;
                    v187 = lO.l.player.tickCount;
                    v188 = new Object[1];
                    v188[0] = var30_16;
                    try {
                        if (tB.a(v188) == null) break block306;
                    }
                    catch (MatchException v189) {
                        throw v189;
                    }
                    catch (MatchException v190) {
                        throw v190;
                    }
                    v191 = new Object[1];
                    v191[0] = var30_16;
                    v192 = tB.a((Object[])v191).c;
                    break block320;
                }
                v192 = "null";
            }
            var98_67 = lO.l.player.getMainHandItem().getHoverName().getString();
            var99_68 = tB.c(new Object[0]);
            var100_69 = v192;
            var101_70 = v187;
            v193 = new Object[2];
            v193[1] = "Sur.onInteract END @" + var101_70 + " swappedMod=" + var100_69 + " stackDepth=" + var99_68 + " mainHand=" + var98_67;
            v193[0] = var64_33;
            tB.b(v193);
        }
        this.T = null;
        this.ac = 0;
        if (Module.t() == false) return;
        wo.b((Module[])new Module[5]);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gJ gJ2) {
        block6: {
            long l = bb ^ 0x766292804155L;
            long l10 = l ^ 0x756C2C9DAE2EL;
            Module[] moduleArray = wo.b();
            lO lO2 = this;
            if (moduleArray != null) {
                try {
                    if (!lO2.G.a().booleanValue()) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                lO2 = this;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            StringDecryptor.a("\u00fd", (Object)lO2, (Object)objectArray, (long)-6244188270364048475L, (long)l);
        }
    }

    /*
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
    public void m(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            long l10 = l;
            long l11 = l10 ^ 0L;
            long l12 = l10 ^ 0x45484D71CD7DL;
            long l13 = l10 ^ 0x7408EB196589L;
            CallSite callSite = StringDecryptor.a("r", (long)380600087129872944L, (long)l);
            lO lO2 = this;
            if (callSite != null) {
                try {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l11;
                    super.m(objectArray2);
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l12;
                    if (!r1.a(objectArray3)) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                lO2 = this;
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l13;
            lO2.ae = uD.a(objectArray4);
        }
    }

    private static /* synthetic */ void lambda$onPacketReceive$0(Vec3 vec3) {
        long l = bb ^ 0x48512F2F5374L;
        long l10 = l ^ 0x75F92DB3924AL;
        Object[] objectArray = new Object[2];
        objectArray[1] = vec3;
        objectArray[0] = l10;
        s7.b(objectArray);
    }

    static {
        bb = 28638638698014L;
        fb = new HashMap(13);
        x = new lO();
        y = false;
        S = EntityDimensions.fixed(2.0f, 2.0f);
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

