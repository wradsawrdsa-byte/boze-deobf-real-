/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.IntOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.fV;
import dev.boze.client.g1;
import dev.boze.client.gT;
import dev.boze.client.mixin.PalettedContainerAccessor;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.rP;
import dev.boze.client.rt_;
import dev.boze.client.vR;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.Palette;
import net.minecraft.world.level.chunk.PalettedContainer;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class nS
extends Module {
    public static final nS x;
    private final BooleanOption y;
    private final rP z;
    private final BooleanOption A;
    private final BooleanOption B;
    private final BooleanOption C;
    private final IntOption D;
    private final IntOption E;
    private final BooleanOption F;
    private final BooleanOption G;
    private final BooleanOption H;
    private final BooleanOption I;
    private final rt_ J;
    private final rt_ K;
    private final rt_ L;
    private final rt_ M;
    private final Set N;
    private final Set O;
    private final Set P;
    private final Set Q;
    private ResourceKey R;
    private static final Set S;
    private static final Set T;
    private static final Set U;
    private static final Set V;
    private static final long W;
    private static final Map Z;

    private nS() {
        long l;
        long l10 = l = W ^ 0x130DA5BDF667L;
        long l11 = l10 ^ 0xF2CDBB0CBDFL;
        long l12 = l10 ^ 0x4D69F98310CFL;
        super("NewChunks", "Detects new, legacy, and updating chunks via palette exploit\nSeparate detection and render toggles intentional\nSo you can detect without rendering, for later use\n", ModuleCategory.Render, l12);
        this.y = new BooleanOption("DetectUpdating", true, "Detect legacy chunks currently being upgraded");
        this.z = new rP("DetectLegacy", "Toggles for legacy chunk detection (pre-1.13/16/17)");
        this.A = new BooleanOption("Overworld", true, l11, "Detect pre-1.17 overworld chunks", (Option)this.z);
        this.B = new BooleanOption("Nether", true, l11, "Detect pre-1.16 nether chunks", (Option)this.z);
        this.C = new BooleanOption("End", true, l11, "Detect pre-1.13 end chunks", (Option)this.z);
        this.D = new IntOption("RenderDistance", 64, 4, 1024, 1, "Render distance in chunks");
        this.E = new IntOption("RenderHeight", 0, -128, 512, 1, "Y level to render chunk highlights");
        this.F = new BooleanOption("RenderNew", true, "Render newly generated chunks");
        this.G = new BooleanOption("RenderOld", true, "Render already explored chunks");
        this.H = new BooleanOption("RenderUpdating", true, "Render chunks currently updating from old terrain");
        this.I = new BooleanOption("RenderLegacy", true, "Render chunks generated in legacy versions");
        this.J = new rt_("NewColor", qx_.g, "Color for new chunks", this.F::a);
        this.K = new rt_("OldColor", qx_.f, "Color for old chunks", this.G::a);
        this.L = new rt_("UpdatingColor", qx_.e, "Color for updating legacy chunks", this.H::a);
        this.M = new rt_("LegacyColor", qx_.h, "Color for legacy generation chunks", this.I::a);
        this.N = Collections.synchronizedSet(new HashSet());
        this.O = Collections.synchronizedSet(new HashSet());
        this.P = Collections.synchronizedSet(new HashSet());
        this.Q = Collections.synchronizedSet(new HashSet());
        this.j(new Object[]{new Option[]{this.J, this.K, this.L, this.M}});
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        ResourceKey<Level> resourceKey;
        block7: {
            block6: {
                long l = (Long)objectArray[0];
                long l10 = l ^ 0L;
                CallSite callSite = StringDecryptor.a("r", (long)-301812366344149101L, (long)l);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                super.k(objectArray2);
                StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-379096507481829367L, (long)l);
                CallSite callSite2 = callSite;
                ClientLevel clientLevel = nS.l.level;
                if (callSite2 == false) {
                    try {
                        if (clientLevel == null) break block6;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    clientLevel = nS.l.level;
                }
                resourceKey = clientLevel.dimension();
                break block7;
            }
            resourceKey = null;
        }
        this.R = resourceKey;
    }

    @Override
    public void l() {
        long l = W ^ 0x5D222BF526E4L;
        super.l();
        this.d(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(g1 g12) {
        ResourceKey<Level> resourceKey;
        block7: {
            block6: {
                ClientLevel clientLevel;
                block5: {
                    long l = W ^ 0x9F7826FB1E6L;
                    int n = di_.b();
                    this.d(new Object[0]);
                    int n10 = n;
                    try {
                        nS nS2 = this;
                        clientLevel = nS.l.level;
                        if (n10 != 0) break block5;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw nS.a((Exception)matchException);
                        }
                        catch (MatchException matchException2) {
                            throw nS.a((Exception)matchException2);
                        }
                    }
                    {
                        if (clientLevel == null) break block6;
                    }
                    clientLevel = nS.l.level;
                }
                resourceKey = clientLevel.dimension();
                break block7;
            }
            resourceKey = null;
        }
        nS2.R = resourceKey;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(fV var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object[] v8 = new Object[0];
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_5 = null;
        Object var7_6 = null;
        Object var8_4 = null;
        block16: {
            block15: {
                var2_2 = nS.W ^ 128578960346561L;
                var4_3 = var2_2 ^ 91341714731086L;
                var8_4 = var1_1.c;
                var6_5 = di_.c();
                try {
                    v0 = var8_4;
                }
                catch (MatchException v1) {
                    try {
                        throw nS.a((Exception)v1);
                    }
                    catch (MatchException v2) {
                        throw nS.a((Exception)v2);
                    }
                }
                {
                    if (!(v0 instanceof ClientboundLevelChunkWithLightPacket)) { /* pseudo: GOTO lbl24 */ }
                }
                var7_6 = (ClientboundLevelChunkWithLightPacket)var8_4;
                try {
                    break block15;
lbl24:
                    // 1 sources

                    return;
                }
                catch (MatchException v3) {
                    throw nS.a((Exception)v3);
                }
            }
            var8_4 = nS.l.level;
            try {
                if (var8_4 == null) {
                    return;
                }
            }
            catch (MatchException v4) {
                throw nS.a((Exception)v4);
            }
            try {
                v5 = this;
            }
            catch (MatchException v6) {
                try {
                    throw nS.a((Exception)v6);
                }
                catch (MatchException v7) {
                    throw nS.a((Exception)v7);
                }
            }
            {
                if (v5.R == var8_4.dimension()) break block16;
            }
            this.d(new Object[0]);
            this.R = var8_4.dimension();
        }
        v8 = new Object[3];
        v8[2] = var7_6;
        v8[1] = var8_4;
        v8[0] = var4_3;
        this.a(v8);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gT var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object v11 = null;
        Object v12 = null;
        Object[] v13 = new Object[0];
        Object v14 = null;
        Object[] v15 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object[] v7 = new Object[0];
        Object v8 = null;
        Object v9 = null;
        Object var11_7 = null;
        Object var13_8 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_4 = null;
        double var7_5 = 0.0;
        Object var9_6 = null;
        block32: {
            block33: {
                block30: {
                    block31: {
                        block28: {
                            block29: {
                                block27: {
                                    block26: {
                                        var2_2 = nS.W ^ 20263397237944L;
                                        var4_3 = var2_2 ^ 802543071719L;
                                        var6_4 = di_.b();
                                        try {
                                            v0 = nS.l;
                                            if (var6_4 != 0) break block26;
                                        }
                                        catch (MatchException v1) {
                                            try {
                                                throw nS.a((Exception)v1);
                                            }
                                            catch (MatchException v2) {
                                                throw nS.a((Exception)v2);
                                            }
                                        }
                                        {
                                            if (v0.player == null) { /* pseudo: GOTO lbl25 */ }
                                        }
                                        v0 = nS.l;
                                    }
                                    try {
                                        if (v0.level != null) break block27;
lbl25:
                                        // 2 sources

                                        return;
                                    }
                                    catch (MatchException v3) {
                                        throw nS.a((Exception)v3);
                                    }
                                }
                                var7_5 = (double)this.D.a(new Object[0]).intValue() * 16.0;
                                var9_6 = var7_5 * var7_5;
                                var11_7 = this.E.a(new Object[0]).intValue();
                                var13_8 = var11_7 + 0.02;
                                try {
                                    v4 = this.F.a();
                                    if (var6_4 != 0) break block28;
                                }
                                catch (MatchException v5) {
                                    try {
                                        throw nS.a((Exception)v5);
                                    }
                                    catch (MatchException v6) {
                                        throw nS.a((Exception)v6);
                                    }
                                }
                                {
                                    if (!v4) break block29;
                                }
                                v7 = new Object[7];
                                v7[6] = var13_8;
                                v7[5] = var11_7;
                                v7[4] = var9_6;
                                v7[3] = this.J.a(new Object[0]);
                                v7[2] = var4_3;
                                v7[1] = this.N;
                                v7[0] = var1_1;
                                this.c(v7);
                            }
                            v4 = this.I.a();
                        }
                        try {
                            if (var6_4 != 0) break block30;
                        }
                        catch (MatchException v8) {
                            try {
                                throw nS.a((Exception)v8);
                            }
                            catch (MatchException v9) {
                                throw nS.a((Exception)v9);
                            }
                        }
                        {
                            if (!v4) break block31;
                        }
                        v10 = new Object[7];
                        v10[6] = var13_8;
                        v10[5] = var11_7;
                        v10[4] = var9_6;
                        v10[3] = this.M.a(new Object[0]);
                        v10[2] = var4_3;
                        v10[1] = this.Q;
                        v10[0] = var1_1;
                        this.c(v10);
                    }
                    v4 = this.H.a();
                }
                try {
                    if (var6_4 != 0) break block32;
                }
                catch (MatchException v11) {
                    try {
                        throw nS.a((Exception)v11);
                    }
                    catch (MatchException v12) {
                        throw nS.a((Exception)v12);
                    }
                }
                {
                    if (!v4) break block33;
                }
                v13 = new Object[7];
                v13[6] = var13_8;
                v13[5] = var11_7;
                v13[4] = var9_6;
                v13[3] = this.L.a(new Object[0]);
                v13[2] = var4_3;
                v13[1] = this.P;
                v13[0] = var1_1;
                this.c(v13);
            }
            try {
                v4 = this.G.a();
            }
            catch (MatchException v14) {
                throw nS.a((Exception)v14);
            }
        }
        if (v4) {
            v15 = new Object[7];
            v15[6] = var13_8;
            v15[5] = var11_7;
            v15[4] = var9_6;
            v15[3] = this.K.a(new Object[0]);
            v15[2] = var4_3;
            v15[1] = this.O;
            v15[0] = var1_1;
            this.c(v15);
        }
    }

    /*
     * Exception decompiling
     */
    private void a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [124[CATCHBLOCK], 125[CATCHBLOCK]], but top level block is 9[TRYBLOCK]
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
     * Exception decompiling
     */
    // removed duplicate method

    private void b(Object[] objectArray) {
        Set set = (Set)objectArray[0];
        ChunkPos chunkPos = (ChunkPos)objectArray[1];
        this.N.remove(chunkPos);
        this.O.remove(chunkPos);
        this.P.remove(chunkPos);
        this.Q.remove(chunkPos);
        set.add(chunkPos);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        CallSite callSite;
        long l;
        double d;
        double d9;
        double d10;
        qv_ qv_2;
        long l10;
        Set set;
        gT gT2;
        block21: {
            float f;
            block20: {
                gT2 = (gT)objectArray[0];
                set = (Set)objectArray[1];
                l10 = (Long)objectArray[2];
                qv_2 = (qv_)objectArray[3];
                d10 = (Double)objectArray[4];
                d9 = (Double)objectArray[5];
                d = (Double)objectArray[6];
                l = (l10 = W ^ l10) ^ 0x1A044714A2E6L;
                callSite = StringDecryptor.a("r", (long)6044779255740455032L, (long)l10);
                float f = qv_2.c - 0.01f;
                f = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
                if (callSite == false) break block20;
                if (f > 0) break block21;
                float f = qv_2.d - 0.01f;
                f = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
            }
            if (f <= 0) {
                return;
            }
        }
        BlockPos blockPos = nS.l.player.blockPosition();
        ArrayList<AABB> arrayList = new ArrayList<AABB>();
        Set set2 = set;
        synchronized (set2) {
            block19: {
                for (ChunkPos chunkPos : set) {
                    double d11;
                    block23: {
                        Object object;
                        block22: {
                            double d12 = chunkPos.getMiddleBlockX() - blockPos.getX();
                            double d13 = chunkPos.getMiddleBlockZ() - blockPos.getZ();
                            if (l10 < 0L) break block19;
                            object = callSite;
                            if (l10 <= 0L) break block22;
                            if (object == false) break block19;
                            d11 = d12 * d12 + d13 * d13;
                            if (l10 <= 0L) break block23;
                            double d14 = d11 - d10;
                            object = d14 == 0.0 ? 0 : (d14 > 0.0 ? 1 : -1);
                        }
                        if (callSite != false) {
                            if (object > 0 && l10 >= 0L) continue;
                            object = chunkPos.getMinBlockX();
                        }
                        d11 = (double)object;
                    }
                    double d15 = d11;
                    double d16 = chunkPos.getMinBlockZ();
                    arrayList.add(new AABB(d15, d9, d16, d15 + 16.0, d, d16 + 16.0));
                    if (l10 > 0L) {
                        if (callSite != false) continue;
                    }
                    break;
                }
            }
            for (AABB aABB : arrayList) {
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = qv_2;
                objectArray2[1] = l;
                objectArray2[0] = aABB;
                gT2.d.e(objectArray2);
                if (callSite != false) continue;
            }
            return;
        }
    }

    public void d(Object[] objectArray) {
        this.N.clear();
        this.O.clear();
        this.P.clear();
        this.Q.clear();
    }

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
    // removed duplicate method

    // removed duplicate method

    private static /* synthetic */ void lambda$processChunkData$0(Map map, Heightmap.Types types, long[] lArray) {
        map.put(types, (long[])lArray.clone());
    }

    static {
        W = 45780300015460L;
        long l = W ^ 0x4928644FFEE7L;
        Z = new HashMap(13);
        x = new nS();
        S = nS.a(new Object[0]);
        T = nS.b(new Object[0]);
        U = nS.c(new Object[0]);
        V = nS.d(new Object[0]);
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

