/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.ChatUtility;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.a__;
import dev.boze.client.b8;
import dev.boze.client.bD;
import dev.boze.client.dD;
import dev.boze.client.f4;
import dev.boze.client.fY;
import dev.boze.client.g1;
import dev.boze.client.gF;
import dev.boze.client.gH;
import dev.boze.client.gt_;
import dev.boze.client.lJ;
import dev.boze.client.mk_;
import dev.boze.client.rv_;
import dev.boze.client.sH;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.InteractionHand;

public class me_
extends Module {
    public static final me_ x;
    private final ModeOption y;
    private final rv_ z;
    private final BooleanOption A;
    private final BooleanOption B;
    private final IntOption C;
    private final BooleanOption D;
    private final IntOption E;
    private final Timer F;
    private final Timer G;
    private BlockPos H;
    private boolean I;
    private boolean J;
    private boolean K;
    private ResourceKey L;
    private int M;
    private boolean N;
    private boolean O;
    private static final long P;
    private static final Map S;

    private me_() {
        long l;
        long l10 = l = P ^ 0x41D399A4FFA1L;
        long l11 = l10 ^ 0x3F0246ACF3BBL;
        long l12 = l10 ^ 0x14E50D2AA8ADL;
        long l13 = l10 ^ 0x62D714274458L;
        super("AntiAFK", "Prevents you from getting kicked for being AFK", ModuleCategory.Misc, l13);
        this.y = new ModeOption("Mode", bD.Jump, "Mode of AntiAFK\n - Jump: Jumps to prevent being kicked\n - Sneak: Sneaks to prevent being kicked\n - Swing: Swings to prevent being kicked\n");
        this.z = new rv_("Delay", new double[]{5.0, 10.0}, 0.1, 100.0, 1.0, "Delay in minutes between actions");
        this.A = new BooleanOption("UseBaritone", false, "Walk around with Baritone explore to prevent AFK detection. Requires Baritone to be loaded.", sH::a);
        this.B = new BooleanOption("KeepRange", true, "Keep within Range of where AntiAFK started; when exceeded, return to start then re-explore.", l12, () -> {
            boolean bl;
            block5: {
                block4: {
                    long l = P ^ 0xF2AB683B82FL;
                    String string = b8.b();
                    try {
                        if (!this.A.a().booleanValue()) break block4;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        if (!sH.a()) break block4;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block5;
                }
                bl = false;
            }
            return bl;
        }, this.A);
        this.C = new IntOption("Range", 500, 1, 1000, 10, "Maximum horizontal distance from start position when KeepRange is enabled.", () -> {
            boolean bl;
            block5: {
                block4: {
                    long l = P ^ 0x71A75EAB37D8L;
                    String string = b8.b();
                    try {
                        if (!this.A.a().booleanValue()) break block4;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        if (!sH.a()) break block4;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block5;
                }
                bl = false;
            }
            return bl;
        }, this.A, l11);
        this.D = new BooleanOption("KillIfStuck", false, "Run /kill when Baritone explore repeatedly fails to find a path", l12, () -> {
            boolean bl;
            block5: {
                block4: {
                    long l = P ^ 0x543B2F7851C7L;
                    String string = b8.b();
                    try {
                        if (!this.A.a().booleanValue()) break block4;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        if (!sH.a()) break block4;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block5;
                }
                bl = false;
            }
            return bl;
        }, this.A);
        this.E = new IntOption("FailLimit", 3, 1, 20, 1, "Consecutive explore path-find failures (CALC_FAILED) before running /kill", () -> {
            boolean bl;
            long l = P ^ 0x522D24D48C33L;
            String string = b8.b();
            try {
                bl = this.A.a();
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
                if (!bl) return false;
            }
            try {
                if (this.D.a() == false) return false;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (!sH.a()) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, this.D, l11);
        this.F = new Timer();
        this.G = new Timer();
        this.H = null;
        this.I = false;
        this.J = false;
        this.K = false;
        this.M = 0;
        this.N = false;
        this.O = false;
        this.p = true;
        this.z.f(new Object[]{dArray -> this.z.e(new Object[0])});
        this.A.f(new Object[]{bl -> {
            long l;
            long l10 = l = P ^ 0x17CC69259786L;
            long l11 = l10 ^ 0x224FDF9793F7L;
            long l12 = l10 ^ 0x502F5EBA020FL;
            String string = b8.b();
            try {
                if (!this.m(new Object[0])) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (bl.booleanValue()) {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l12;
                    this.a(objectArray);
                    return;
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
            Object[] objectArray = new Object[1];
            objectArray[0] = l11;
            this.b(objectArray);
        }});
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            long l10 = l ^ 0x22A886DF106AL;
            CallSite callSite = StringDecryptor.a("r", (long)-511214563244721464L, (long)l);
            me_ me_2 = this;
            if (callSite != null) {
                try {
                    if (!me_2.A.a().booleanValue()) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                me_2 = this;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            StringDecryptor.a("\u00fd", (Object)me_2, (Object)objectArray2, (long)-553239007015908899L, (long)l);
        }
    }

    @Override
    public void l() {
        long l = P ^ 0x2042FA487BB5L;
        long l10 = l ^ 0x15C14CFA7FC4L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        this.b(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = P ^ l) ^ 0x79132F6B8398L;
        CallSite callSite = StringDecryptor.a("r", (long)-7874337809754107753L, (long)l);
        if (!sH.a()) return;
        try {
            if (me_.l.player == null) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (l <= 0L) return;
        me_ me_2 = this;
        if (callSite != null) {
            block12: {
                try {
                    if (me_2.O) break block12;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l10;
                objectArray2[0] = this::a;
                sH.b(objectArray2);
                this.O = true;
            }
            this.H = me_.l.player.blockPosition();
            this.L = me_.l.level.dimension();
            this.I = false;
            this.J = false;
            this.K = false;
            this.M = 0;
            me_2 = this;
        }
        me_2.N = false;
    }

    private void b(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            long l10 = (l = P ^ l) ^ 0x1C498F8F602DL;
            if (this.H == null) {
                return;
            }
            if (l <= 0L) break block6;
            if (sH.a()) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                sH.c(objectArray2);
            }
            this.H = null;
            this.I = false;
            this.J = false;
            this.K = false;
            this.M = 0;
            this.N = false;
        }
    }

    /*
     * Exception decompiling
     */
    private void a(dD var1_1) {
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
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void c(Object[] objectArray) {
        block5: {
            me_ me_2;
            block6: {
                long l = (Long)objectArray[0];
                l = P ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)-2903831461974141540L, (long)l);
                me_2 = this;
                if (callSite == null) break block5;
                if (!me_2.N) break block6;
                return;
            }
            me_2 = this;
        }
        me_2.N = true;
        l.execute(() -> {
            long l;
            long l10;
            block14: {
                boolean bl;
                boolean bl2;
                long l11;
                long l12 = l11 = P ^ 0x5DEC8905EFC6L;
                l10 = l12 ^ 0x3886972FDD89L;
                l = l12 ^ 0x20E56F00F1AFL;
                this.N = false;
                String string = b8.b();
                try {
                    bl2 = this.m(new Object[0]);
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
                try {
                    try {
                        if (this.A.a() == false) return;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = this.D.a();
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    if (!bl) return;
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
                    if (me_.l.player != null) break block14;
                    return;
                }
            }
            this.M = 0;
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            sH.c(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l10;
            objectArray2[0] = "/kill";
            ChatUtility.b(objectArray2);
        });
    }

    @EventHandler
    private void a(fY fY2) {
        long l = P ^ 0x2B273C5C1E36L;
        long l10 = l ^ 0x1EA48AEE1A47L;
        try {
            if (fY2.d instanceof DeathScreen) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                this.b(objectArray);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @EventHandler
    private void a(g1 g12) {
        long l = P ^ 0x647C85854F2DL;
        long l10 = l ^ 0x51FF33374B5CL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        this.b(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gt_ var1_1) {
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
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object[] v26 = new Object[0];
        Object v27 = null;
        Object[] v28 = new Object[0];
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object[] v38 = new Object[0];
        Object[] v39 = new Object[0];
        Object v4 = null;
        Object[] v40 = new Object[0];
        Object v41 = null;
        Object v42 = null;
        Object[] v43 = new Object[0];
        Object v44 = null;
        Object[] v45 = new Object[0];
        Object v46 = null;
        Object v47 = null;
        Object v48 = null;
        Object v49 = null;
        Object v5 = null;
        Object v50 = null;
        Object v51 = null;
        Object v52 = null;
        Object v53 = null;
        Object[] v54 = new Object[0];
        Object v6 = null;
        Object[] v7 = new Object[0];
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        long var20_11 = 0L;
        Object var22_12 = null;
        Object var23_13 = null;
        Object var25_14 = null;
        Object var27_15 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block96: {
            block95: {
                block94: {
                    block93: {
                        block92: {
                            block91: {
                                block90: {
                                    v0 = var2_2 = me_.P ^ 121573536697937L;
                                    var4_3 = v0 ^ 100131756706336L;
                                    var6_4 = v0 ^ 131505423649296L;
                                    var8_5 = v0 ^ 136337909872685L;
                                    var10_6 = v0 ^ 119869708652372L;
                                    var12_7 = v0 ^ 95592256623123L;
                                    var14_8 = v0 ^ 45566329854936L;
                                    var16_9 = v0 ^ 41237186814465L;
                                    var18_10 = v0 ^ 38051106673024L;
                                    var20_11 = v0 ^ 57237239002338L;
                                    var22_12 = b8.b();
                                    try {
                                        try {
                                            if (me_.l.player != null) break block90;
                                        }
                                        catch (MatchException v1) {
                                            throw new RuntimeException(v1);
                                        }
                                        this.F.a(new Object[0]);
                                        this.H = null;
                                        this.I = false;
                                        this.J = false;
                                        this.K = false;
                                        this.M = 0;
                                        this.N = false;
                                        return;
                                    }
                                    catch (MatchException v2) {
                                        throw new RuntimeException(v2);
                                    }
                                }
                                try {
                                    if (this.A.a() == false) return;
                                }
                                catch (MatchException v3) {
                                    throw new RuntimeException(v3);
                                }
                                if (!sH.a()) {
                                    return;
                                }
                                try {
                                    if (this.H == null) break block91;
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
                                {
                                    if (me_.l.level.dimension() == this.L) break block91;
                                }
                                v7 = new Object[1];
                                v7[0] = var4_3;
                                this.b(v7);
                            }
                            try {
                                v8 = me_.l.getConnection().hasClientLoaded();
                            }
                            catch (MatchException v9) {
                                try {
                                    throw new RuntimeException(v9);
                                }
                                catch (MatchException v10) {
                                    throw new RuntimeException(v10);
                                }
                            }
                            {
                                if (v8 == false) return;
                            }
                            v11 = me_.l.player.isDeadOrDying();
                            try {
                                if (v11) {
                                    return;
                                }
                            }
                            catch (MatchException v12) {
                                throw new RuntimeException(v12);
                            }
                            try {
                                try {
                                    if (StringDecryptor.a("\u00fd", (Object)lJ.x, (Object)new Object[0], (long)8092272852341647026L, (long)var2_2) != false) return;
                                }
                                catch (MatchException v13) {
                                    throw new RuntimeException(v13);
                                }
                                v14 = mk_.x.a(new Object[0]);
                            }
                            catch (MatchException v15) {
                                throw new RuntimeException(v15);
                            }
                            if (v14) {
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
                                if (v16.H != null) break block92;
                            }
                            v19 = new Object[1];
                            v19[0] = var14_8;
                            this.a(v19);
                            return;
                        }
                        var23_13 = me_.l.player.getX() - ((double)this.H.getX() + 0.5);
                        var25_14 = me_.l.player.getZ() - ((double)this.H.getZ() + 0.5);
                        var27_15 = Math.sqrt(var23_13 * var23_13 + var25_14 * var25_14);
                        try {
                            v20 = this.I;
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
                                    try {
                                        throw new RuntimeException(v23);
                                    }
                                    catch (MatchException v24) {
                                        try {
                                            throw new RuntimeException(v24);
                                        }
                                        catch (MatchException v25) {
                                            throw new RuntimeException(v25);
                                        }
                                    }
                                }
                            }
                        }
                        {
                            if (!v20) break block93;
                            cfr_temp_0 = var27_15 - 3.0;
                            // pseudo: if ((cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1)) > 0) goto lbl164
                        }
lbl_1000:
                        // 1 sources

                        {
                            this.I = false;
                            return;
                        }
lbl164:
                        // 1 sources

                        v26 = new Object[2];
                        v26[1] = 1000.0;
                        v26[0] = var16_9;
                        try {
                            try {
                                if (this.G.a(v26) == false) return;
                            }
                            catch (MatchException v27) {
                                throw new RuntimeException(v27);
                            }
                            v28 = new Object[1];
                            v28[0] = var8_5;
                            v29 = sH.d(v28);
                        }
                        catch (MatchException v30) {
                            throw new RuntimeException(v30);
                        }
                        try {
                            if (v29 != false) return;
                            this.H = me_.l.player.blockPosition();
                            this.I = false;
                            this.J = false;
                            return;
                        }
                        catch (MatchException v31) {
                            throw new RuntimeException(v31);
                        }
                    }
                    try {
                        try {
                            if (!this.B.a().booleanValue()) break block94;
                        }
                        catch (MatchException v32) {
                            throw new RuntimeException(v32);
                        }
                    }
                    catch (MatchException v33) {
                        try {
                            throw new RuntimeException(v33);
                        }
                        catch (MatchException v34) {
                            try {
                                throw new RuntimeException(v34);
                            }
                            catch (MatchException v35) {
                                try {
                                    throw new RuntimeException(v35);
                                }
                                catch (MatchException v36) {
                                    try {
                                        throw new RuntimeException(v36);
                                    }
                                    catch (MatchException v37) {
                                        throw new RuntimeException(v37);
                                    }
                                }
                            }
                        }
                    }
                    {
                        cfr_temp_1 = var27_15 - (double)this.C.a(new Object[0]).intValue();
                        if ((cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1)) <= 0) break block94;
                    }
                    v38 = new Object[2];
                    v38[1] = 500.0;
                    v38[0] = var16_9;
                    if (this.G.a(v38) == false) return;
                    this.I = true;
                    v39 = new Object[3];
                    v39[2] = this.H.getZ();
                    v39[1] = this.H.getX();
                    v39[0] = var12_7;
                    sH.e(v39);
                    this.G.a(new Object[0]);
                    return;
                }
                v40 = new Object[1];
                v40[0] = var6_4;
                try {
                    try {
                        if (!sH.f(v40)) break block95;
                    }
                    catch (MatchException v41) {
                        throw new RuntimeException(v41);
                    }
                    this.K = true;
                    return;
                }
                catch (MatchException v42) {
                    throw new RuntimeException(v42);
                }
            }
            v43 = new Object[1];
            v43[0] = var10_6;
            try {
                try {
                    if (sH.b(v43) != false) return;
                }
                catch (MatchException v44) {
                    throw new RuntimeException(v44);
                }
                v45 = new Object[1];
                v45[0] = var18_10;
                v46 = sH.c(v45);
            }
            catch (MatchException v47) {
                throw new RuntimeException(v47);
            }
            try {
                if (v46) {
                    return;
                }
            }
            catch (MatchException v48) {
                throw new RuntimeException(v48);
            }
            try {
                v49 = this.J;
            }
            catch (MatchException v50) {
                throw new RuntimeException(v50);
            }
            try {
                if (!v49) break block96;
            }
            catch (MatchException v51) {
                try {
                    throw new RuntimeException(v51);
                }
                catch (MatchException v52) {
                    try {
                        throw new RuntimeException(v52);
                    }
                    catch (MatchException v53) {
                        throw new RuntimeException(v53);
                    }
                }
            }
            {
                if (this.K == false) return;
            }
        }
        v54 = new Object[2];
        v54[1] = var20_11;
        v54[0] = "explore";
        sH.a(v54);
        this.J = true;
        this.K = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gH gH2) {
        Timer timer;
        me_ me_2;
        Enum enum_;
        long l;
        block14: {
            a__ a__2;
            long l10 = P ^ 0x54DD664DD9FAL;
            l = l10 ^ 0x1FCE2AEAF5AAL;
            String string = b8.b();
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
            {
                if (a__2 != a__.Sequential) break block14;
                return;
            }
        }
        try {
            enum_ = this.y.a();
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (enum_ != bD.Swing) return;
            me_2 = this;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            timer = me_2.F;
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
            Object[] objectArray = new Object[2];
            objectArray[1] = this.z.d(new Object[0]) * 60000.0;
            objectArray[0] = l;
            if (!timer.a(objectArray)) return;
        }
        me_.l.player.swing(InteractionHand.MAIN_HAND);
        this.F.a(new Object[0]);
        this.z.e(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(f4 var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        var2_2 = me_.P ^ 14305196669588L;
        var4_3 = b8.b();
        try {
            cfr_temp_0 = var1_1.d - 0.0;
            v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
        }
        catch (MatchException v1) {
            try {
                throw new RuntimeException(v1);
            }
            catch (MatchException v2) {
                throw new RuntimeException(v2);
            }
        }
        {
            if (v0 != false) { /* pseudo: GOTO lbl16 */ }
        }
        try {
            cfr_temp_1 = var1_1.e - 0.0;
            if ((cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1)) == false) return;
lbl16:
            // 2 sources

            this.F.a(new Object[0]);
            return;
        }
        catch (MatchException v3) {
            throw new RuntimeException(v3);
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
    public void a(gF var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object[] v7 = new Object[0];
        Object v8 = null;
        Object v9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        block22: {
            block21: {
                v0 = var2_2 = me_.P ^ 65325793054124L;
                var4_3 = v0 ^ 127521870501518L;
                var6_4 = v0 ^ 123671772897788L;
                var8_5 = b8.b();
                try {
                    try {
                        v1 = new Object[1];
                        v1[0] = var4_3;
                        if (var1_1.a(v1)) {
                        }
                        // pseudo: GOTO lbl_1000
                    }
                    catch (MatchException v2) {
                        throw new RuntimeException(v2);
                    }
                    this.F.a(new Object[0]);
                }
                catch (MatchException v3) {
                    throw new RuntimeException(v3);
                }
                try {
                    return;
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
lbl_1000:
                // 1 sources

                {
                    if (this.y.a() == bD.Swing) return;
                }
                try {
                    try {
                        v7 = new Object[2];
                        v7[1] = this.z.d(new Object[0]) * 60000.0;
                        v7[0] = var6_4;
                        if (this.F.a(v7) == false) return;
                    }
                    catch (MatchException v8) {
                        throw new RuntimeException(v8);
                    }
                    v9 = this;
                }
                catch (MatchException v10) {
                    throw new RuntimeException(v10);
                }
                try {
                    if (v9.y.a() != bD.Jump) break block21;
                    var1_1.f = true;
                    break block22;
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
            var1_1.g = true;
        }
        this.F.a(new Object[0]);
        this.z.e(new Object[0]);
    }

    static {
        P = 93200240376373L;
        S = new HashMap(13);
        x = new me_();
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

