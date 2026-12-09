/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Boze;
import dev.boze.client.ChatUtility;
import dev.boze.client.DoubleOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.PostPlayerTickEvent;
import dev.boze.client.RotationEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.g1;
import dev.boze.client.lg_;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.o__;
import dev.boze.client.od_;
import dev.boze.client.p__;
import dev.boze.client.r2;
import dev.boze.client.rX;
import dev.boze.client.rs_;
import dev.boze.client.s5;
import dev.boze.client.sV;
import dev.boze.client.t__;
import dev.boze.client.u__;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lc_
extends Module {
    public static final lc_ x;
    private final BooleanOption y;
    public final ModeOption z;
    private final BooleanOption A;
    private final ModeOption B;
    private final IntOption C;
    public final BooleanOption D;
    public final BooleanOption E;
    public final BooleanOption F;
    public final rX G;
    public final BooleanOption H;
    public final DoubleOption I;
    public final DoubleOption J;
    public final BooleanOption K;
    public static boolean L;
    public static final Timer M;
    private int N;
    private int O;
    private float P;
    private float Q;
    private boolean R;
    private double S;
    private double T;
    private static boolean U;
    private static final long V;
    private static final Map Y;
    private static final long Z;

    public lc_() {
        long l;
        long l10 = l = V ^ 0x7AE560CCDA02L;
        long l11 = l10 ^ 0x45006A7022CFL;
        long l12 = l10 ^ 0x56A9DAB466C3L;
        int n = (int)(l12 >>> 32);
        int n10 = (int)(l12 << 32 >>> 48);
        int n11 = (int)(l12 << 48 >>> 48);
        super("Options", "Change client options", ModuleCategory.Client, l11, p__.Main);
        this.y = new BooleanOption("ModeLock", false, "", () -> false);
        this.z = new ModeOption("Mode", t__.Both, "Client mode\n - Ghost: Ghost modules only\n - Anarchy: All modules except Legit\n - Both: All modules", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = V ^ 0x2460168E034CL;
                    boolean bl2 = t__.b();
                    try {
                        bl = this.y.a();
                        if (bl2) break block2;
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
        this.A = new rs_(this, "GhostMode", false, "Legacy ghost mode toggle");
        this.B = new ModeOption("PacketRender", u__.Auto, "Render rotations in third person");
        this.C = new IntOption(n, (short)n10, "AnimTicks", 0, (char)n11, 0, (int)Z, 1, "How many ticks to animate rotations over. 0 = disabled.", this.B);
        this.D = new BooleanOption("MainMenu", true, "Show the Boze button in the main menu");
        this.E = new BooleanOption("ServerMenu", true, "Show the Accounts button in the multiplayer menu and disconnected screen");
        this.F = new BooleanOption("NoPause", false, "Don't pause the game when tabbed out");
        this.G = new rX("Watermark", "Boze", "Client's watermark, displayed in HUD and Chat");
        this.H = new BooleanOption("CmdToggleNotis", true, "Show chat notifications when toggling toggle settings with commands");
        this.I = new DoubleOption("TPThreshold", 1.0, 0.0, 10.0, 0.1, "Distance threshold for DisableOnTP");
        this.J = new DoubleOption("LineWidth", 1.0, 0.5, 8.0, 0.1, "Thickness of world ESP lines, in pixels");
        this.K = new BooleanOption("NoSwapKeys", false, "Disable swap keys for hotbar\nPrevents number keys from swapping items into hotbar\n");
        this.N = 0;
        this.O = 0;
        this.P = 0.0f;
        this.Q = 0.0f;
        this.R = false;
        this.S = 0.0;
        this.T = 0.0;
        this.j(new Object[]{new Option[]{this.J}});
        this.z.f(new Object[]{lc_::lambda$new$2});
        this.A.e(new Object[0]);
        this.h(new Object[0]);
    }

    public static String c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = V ^ l;
        String string = U ? "<UNRESOLVED_ZKM_STRING:dev/boze/client/lc_.c>" : lc_.x.G.b(new Object[0]);
        return string;
    }

    /*
     * Exception decompiling
     */
    @EventHandler(priority=9999)
    public void a(RotationEvent var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [11[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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

    @EventHandler
    public void a(g1 g12) {
        this.R = false;
        this.S = 0.0;
        this.T = 0.0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PostPlayerTickEvent var1_1) {
        Object v0 = null;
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
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object[] v24 = new Object[0];
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_10 = null;
        Object var11_11 = null;
        Object var12_12 = null;
        Object var13_13 = null;
        Object var14_14 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_4 = null;
        Object var7_5 = null;
        Object var7_6 = null;
        Object var8_7 = null;
        Object var9_8 = null;
        Object var9_9 = null;
        block47: {
            block46: {
                block43: {
                    block48: {
                        block45: {
                            block44: {
                                block42: {
                                    var2_2 = lc_.V ^ 59112739931066L;
                                    var4_3 = var2_2 ^ 38536344399211L;
                                    var6_4 = t__.c();
                                    try {
                                        try {
                                            if (this.C.a(new Object[0]) != 0) break block42;
                                        }
                                        catch (MatchException v0) {
                                            throw new RuntimeException(v0);
                                        }
                                        r2.k = r2.g;
                                        r2.m = r2.h;
                                        r2.i = ((ClientPlayerEntityAccessor)lc_.l.player).getLastYawClient();
                                        r2.j = ((ClientPlayerEntityAccessor)lc_.l.player).getLastPitchClient();
                                        break block43;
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
                                }
                                r2.k = r2.i;
                                r2.m = r2.j;
                                var7_5 = ((ClientPlayerEntityAccessor)lc_.l.player).getLastYawClient();
                                var8_7 = ((ClientPlayerEntityAccessor)lc_.l.player).getLastPitchClient();
                                try {
                                    try {
                                        if (Math.abs(var7_5 - this.P) > 0.001f) {
                                        }
                                        // pseudo: GOTO lbl56
                                    }
                                    catch (MatchException v4) {
                                        throw new RuntimeException(v4);
                                    }
                                    this.N = this.C.a(new Object[0]);
                                }
                                catch (MatchException v5) {
                                    throw new RuntimeException(v5);
                                }
                                try {
                                    break block44;
lbl56:
                                    // 1 sources

                                    this.N = Math.max(1, this.N - 1);
                                }
                                catch (MatchException v6) {
                                    throw new RuntimeException(v6);
                                }
                            }
                            try {
                                v7 = this;
                            }
                            catch (MatchException v8) {
                                try {
                                    throw new RuntimeException(v8);
                                }
                                catch (MatchException v9) {
                                    try {
                                        throw new RuntimeException(v9);
                                    }
                                    catch (MatchException v10) {
                                        throw new RuntimeException(v10);
                                    }
                                }
                            }
                            {
                                v7.P = var7_5;
                                if (!(Math.abs(var8_7 - this.Q) > 0.001f)) break block45;
                            }
                            this.O = this.C.a(new Object[0]);
                            break block48;
                        }
                        this.O = Math.max(1, this.O - 1);
                    }
                    this.Q = var8_7;
                    var9_8 = Mth.wrapDegrees(var7_5 - r2.i);
                    r2.i += var9_8 / (float)this.N;
                    r2.i = Mth.wrapDegrees(r2.i);
                    var10_10 = var8_7 - r2.j;
                    r2.j += var10_10 / (float)this.O;
                }
                try {
                    v11 = this;
                }
                catch (MatchException v12) {
                    try {
                        throw new RuntimeException(v12);
                    }
                    catch (MatchException v13) {
                        throw new RuntimeException(v13);
                    }
                }
                {
                    if (v11.R) break block46;
                }
                r2.n = lc_.l.player.yBodyRot;
                r2.o = lc_.l.player.yBodyRotO;
                this.S = lc_.l.player.getX();
                this.T = lc_.l.player.getZ();
                this.R = true;
            }
            r2.o = r2.n;
            var7_6 = lc_.l.player.getX() - this.S;
            var9_9 = lc_.l.player.getZ() - this.T;
            var11_11 = (float)(var7_6 * var7_6 + var9_9 * var9_9);
            var12_12 = r2.n;
            try {
                if (!(var11_11 > 0.0025000002f)) break block47;
            }
            catch (MatchException v14) {
                throw new RuntimeException(v14);
            }
            var13_13 = (float)Mth.atan2(var9_9, var7_6) * 57.295776f - 90.0f;
            var14_14 = Mth.abs(Mth.wrapDegrees(r2.i - var13_13));
            try {
                v15 = 95.0f;
            }
            catch (MatchException v16) {
                try {
                    throw new RuntimeException(v16);
                }
                catch (MatchException v17) {
                    try {
                        throw new RuntimeException(v17);
                    }
                    catch (MatchException v18) {
                        throw new RuntimeException(v18);
                    }
                }
            }
            {
                if (!(v15 < var14_14)) { /* pseudo: GOTO lbl150 */ }
                v19 = var14_14;
            }
            if (!(v19 < 265.0f)) { /* pseudo: GOTO lbl150 */ }
            var12_12 = var13_13 - 180.0f;
            try {
                break block47;
lbl150:
                // 2 sources

                v20 = var13_13;
            }
            catch (MatchException v21) {
                throw new RuntimeException(v21);
            }
            var12_12 = v20;
        }
        try {
            cfr_temp_0 = lc_.l.player.attackAnim - 0.0f;
            v22 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
        }
        catch (MatchException v23) {
            throw new RuntimeException(v23);
        }
        if (v22 > 0) {
            var12_12 = r2.i;
        }
        v24 = new Object[3];
        v24[2] = Float.valueOf(r2.i);
        v24[1] = Float.valueOf(var12_12);
        v24[0] = var4_3;
        this.a(v24);
        this.S = lc_.l.player.getX();
        this.T = lc_.l.player.getZ();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        float f5 = ((Float)objectArray[2]).floatValue();
        l = V ^ l;
        float f10 = Mth.wrapDegrees(f - r2.n);
        CallSite callSite = StringDecryptor.a("r", (long)-1575457836570798472L, (long)l);
        float f11 = Mth.wrapDegrees(f5 - (r2.n += f10 * 0.3f));
        float f12 = 50.0f;
        float f13 = Math.abs(f11);
        if (callSite != false) {
            block6: {
                try {
                    if (!(f13 > f12)) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                r2.n += f11 - Math.signum(f11) * f12;
            }
            f13 = Mth.wrapDegrees(r2.n);
        }
        r2.n = f13;
    }

    @Override
    public boolean n(Object[] objectArray) {
        ((Boolean)objectArray[0]).booleanValue();
        ((Long)objectArray[1]).longValue();
        return false;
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
    private void e(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l = V ^ l;
        long l11 = l10 ^ 0x50CF38D6A3B6L;
        long l12 = l10 ^ 0x3B442DCB2073L;
        CallSite callSite = StringDecryptor.a("r", (long)1510437965319388242L, (long)l);
        boolean bl = compoundTag.getCompoundOrEmpty("GhostMode").getBooleanOr("Value", false);
        if (callSite == false) {
            if (!bl) {
                return;
            }
            bl = compoundTag.getCompound("Mode").isEmpty();
        }
        if (bl) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l12;
            objectArray2[0] = t__.Ghost;
            this.z.a(objectArray2);
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = false;
        objectArray3[0] = l11;
        this.A.a(objectArray3);
    }

    @Override
    public void a(CompoundTag compoundTag) {
        long l;
        long l10 = l = V ^ 0x5D0950A12174L;
        long l11 = l10 ^ 0x9A0D1D83285L;
        long l12 = l10 ^ 0x3E5B17083F4DL;
        boolean bl = this.y.a();
        sV.a(new Object[0]);
        try {
            super.a(compoundTag);
            Object[] objectArray = new Object[2];
            objectArray[1] = l12;
            objectArray[0] = bl;
            this.b(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l11;
            objectArray2[0] = compoundTag.getCompoundOrEmpty("settings");
            this.e(objectArray2);
        }
        finally {
            sV.b(new Object[0]);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] objectArray) {
        block11: {
            boolean bl = (Boolean)objectArray[0];
            long l = (Long)objectArray[1];
            long l10 = l = V ^ l;
            long l11 = l10 ^ 0x6734FE06AE7EL;
            long l12 = l10 ^ 0x65F678495481L;
            CallSite callSite = StringDecryptor.a("r", (long)1818909615072489882L, (long)l);
            boolean bl2 = bl;
            if (callSite == false) {
                try {
                    if (!bl2) break block11;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Boolean bl3 = this.y.a();
                bl2 = bl3;
            }
            if (!bl2) {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = true;
                objectArray2[0] = l11;
                this.y.a(objectArray2);
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = new Object[0];
                objectArray3[2] = "A loaded config tried to turn the mode lock off. Use (highlight).unlock(default) if that was you.";
                objectArray3[1] = "Mode Lock";
                objectArray3[0] = l12;
                ChatUtility.g(objectArray3);
            }
        }
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Module module = (Module)objectArray[1];
        t__ t__2 = (t__)((Object)objectArray[2]);
        l = V ^ l;
        switch (t__2.ordinal()) {
            default: {
                throw new MatchException(null, null);
            }
            case 0: {
                boolean bl = module.p;
                if (l < 0L) return bl;
                if (bl) return true;
                try {
                    if (StringDecryptor.a("\u00fd", (Object)module, (Object)new Object[0], (long)-4590809283678803134L, (long)l) == null) return false;
                    return true;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
            }
            case 1: {
                if (module.g == ModuleCategory.Legit) return false;
                return true;
            }
            case 2: 
        }
        return true;
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean f(Object[] objectArray) {
        ModuleCategory moduleCategory = (ModuleCategory)((Object)objectArray[0]);
        long l = (Long)objectArray[1];
        long l10 = (l = V ^ l) ^ 0x7043DD8DF1F6L;
        Iterator iterator = ((od_)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)-8701478662926134696L, (long)l))).a.iterator();
        CallSite callSite = StringDecryptor.a("r", (long)-8850665209982636664L, (long)l);
        while (iterator.hasNext()) {
            block9: {
                Object object;
                block8: {
                    Module module = (Module)iterator.next();
                    if (module.g != moduleCategory) break block9;
                    try {
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = l10;
                        objectArray2[0] = module;
                        object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-8882025269438469425L, (long)l);
                        if (callSite != false) break block8;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (object == false) break block9;
                    object = true;
                }
                return (boolean)object;
            }
            if (callSite == false) continue;
        }
        return false;
    }

    @Override
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ void lambda$new$2(t__ var0) {
        v0 = var1_1 = lc_.V ^ 22358423005258L;
        var3_2 = v0 ^ 85405433704110L;
        var5_3 = v0 ^ 53412822969409L;
        var7_4 = v0 ^ 115438300894816L;
        var9_5 = v0 ^ 63230666369467L;
        var12_6 = Boze.a((Object[])new Object[0]).a.iterator();
        var11_7 = t__.c();
        while (true) {
            block29: {
                if (!var12_6.hasNext()) {
                    // pseudo: lc_.l.schedule((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$new$3(), ()V)());
                    return;
                }
                var13_8 = (Module)var12_6.next();
                v1 = new Object[3];
                v1[2] = var0;
                v1[1] = var13_8;
                v1[0] = var3_2;
                var14_9 = lc_.d(v1);
                try {
                    v2 = var13_8;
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
                                try {
                                    throw new RuntimeException(v6);
                                }
                                catch (MatchException v7) {
                                    try {
                                        throw new RuntimeException(v7);
                                    }
                                    catch (MatchException v8) {
                                        throw new RuntimeException(v8);
                                    }
                                }
                            }
                        }
                    }
                }
                {
                    v9 = new Object[4];
                    v9[3] = var14_9;
                    v9[2] = var9_5;
                    v9[1] = var0;
                    v9[0] = v2;
                    s5.b(v9);
                    if (var14_9) { /* pseudo: GOTO lbl80 */ }
                }
                if (var13_8.r == null) {
                    var13_8.r = var13_8.m(new Object[0]) != false ? o__.On : o__.Off;
                }
                try {
                    v10 = new Object[2];
                    v10[1] = var7_4;
                    v10[0] = false;
                    var13_8.n(v10);
                    break block29;
lbl80:
                    // 1 sources

                    v11 = var13_8;
                }
                catch (MatchException v12) {
                    throw new RuntimeException(v12);
                }
                try {
                    try {
                        if (v11.r == null) break block29;
                    }
                    catch (MatchException v13) {
                        throw new RuntimeException(v13);
                    }
                }
                catch (MatchException v14) {
                    try {
                        throw new RuntimeException(v14);
                    }
                    catch (MatchException v15) {
                        throw new RuntimeException(v15);
                    }
                }
                {
                    v16 = var13_8;
                    v17 = var13_8.r == o__.On;
                }
                v18 = new Object[2];
                v18[1] = var7_4;
                v18[0] = v17;
                v16.n(v18);
                var13_8.r = null;
            }
            v19 = new Object[3];
            v19[2] = var5_3;
            v19[1] = var0;
            v19[0] = var13_8;
            s5.c(v19);
        }
    }

    private static /* synthetic */ void lambda$new$3() {
        long l = V ^ 0x22593CCD5D22L;
        long l10 = l ^ 0x41AC539A6B87L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        wo.j.j(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        V = 123940680596480L;
        Y = new HashMap(13);
        long l = V ^ 0x721EA5DEF185L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long l10 = 8911105467578115754L;
        byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
        Z = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
        x = new lc_();
        L = false;
        M = new Timer();
        U = Math.random() < 0.001;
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

