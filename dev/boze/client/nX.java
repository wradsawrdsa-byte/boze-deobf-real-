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
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.dx_;
import dev.boze.client.gR;
import dev.boze.client.gT;
import dev.boze.client.j_;
import dev.boze.client.nY;
import dev.boze.client.qX;
import dev.boze.client.qh_;
import dev.boze.client.qk_;
import dev.boze.client.qr_;
import dev.boze.client.qs_;
import dev.boze.client.qx_;
import dev.boze.client.rq_;
import dev.boze.client.rt_;
import dev.boze.client.rx_;
import dev.boze.client.t2;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class nX
extends Module
implements j_ {
    public static final nX x;
    public final rq_ y;
    public final BooleanOption z;
    public final rx_ A;
    private final rt_ B;
    public final IntOption C;
    private final FloatOption D;
    private final BooleanOption E;
    private final rt_ F;
    private final BooleanOption G;
    private final BooleanOption H;
    private final qX I;
    public CopyOnWriteArraySet J;
    private qk_ K;
    private boolean L;
    private static final long M;
    private static final Map P;

    public nX() {
        long l;
        long l10 = l = M ^ 0x2C687DA81CDBL;
        long l11 = l10 ^ 0x622DA4D25C2DL;
        long l12 = l10 ^ 0x22E714FFDF0EL;
        long l13 = l10 ^ 0x60A236CC041EL;
        super("Search", "Search for blocks and entities, to control which to highlight:\n - Add block: .search add <block name>\n - Remove block: .search del <block name>\n - List blocks: .search list\n - Clear blocks: .search clear\n - Entities: .search entities <add|del|list|clear>\n", ModuleCategory.Render, l13);
        this.y = new rq_("Blocks", "Blocks to highlight");
        this.z = new BooleanOption("Entities", false, "Highlight entities from the entity list\n'.search entities add <entity>' - Add an entity\n'.search entities del <entity>' - Remove an entity\n'.search entities list' - List all entities\n'.search entities clear' - Clear all entities\n");
        this.A = new rx_("EntityList", "Entities to highlight");
        this.B = new rt_("Color", qx_.i, "Color for blocks");
        this.C = new IntOption("Range", 250, 10, 500, 10, "Max render distance for blocks");
        this.D = new FloatOption("Animate", 0.0f, 0.0f, 1.0f, 0.01f, "Opacity animation range (0 = no animation, 1 = animate entire range)\nRange has to be lower than render distance for this to function\n");
        this.E = new BooleanOption("Tracers", false, "Draw tracers to blocks");
        this.F = new rt_(l11, "Color", qx_.j, "Color for tracers", (Option)this.E);
        this.G = new BooleanOption("Shader", false, l12, "Apply line bloom to tracers\nThickness in Shader module controls bloom strength\n", (Option)this.E);
        this.H = new BooleanOption("MapColors", false, "Map changing colors to distance not time", () -> {
            long l = M ^ 0x751F461DFB0DL;
            int n = di_.c();
            boolean bl = this.B.a((Object[])new Object[0]).b instanceof qr_;
            if (n == 0) return bl;
            try {
                if (bl) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            boolean bl2 = this.E.a();
            if (!bl2) return false;
            if (!(this.F.a((Object[])new Object[0]).b instanceof qr_)) return false;
            return true;
        });
        this.I = new qX();
        this.J = new CopyOnWriteArraySet();
        this.K = null;
        this.F.o = true;
    }

    public boolean c(Object[] objectArray) {
        Block block = (Block)objectArray[0];
        return this.y.a(new Object[0]).contains(block);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean d(Object[] objectArray) {
        boolean bl;
        int n = (Integer)objectArray[0];
        int n10 = (Integer)objectArray[1];
        Entity entity = (Entity)objectArray[2];
        int n11 = (Integer)objectArray[3];
        long l = ((long)n << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ M;
        CallSite callSite = StringDecryptor.a("r", (long)-2770713666616569321L, (long)l);
        if (entity == nX.l.player) return false;
        try {
            bl = this.A.b(new Object[0]).contains(entity.getType());
            if (callSite == false) return bl;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!bl) return false;
        return true;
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
            CallSite callSite = StringDecryptor.a("r", (long)-474428359885655311L, (long)l);
            Minecraft minecraft = nX.l;
            if (callSite != false) {
                try {
                    if (minecraft.levelRenderer == null) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                minecraft = nX.l;
            }
            minecraft.levelExtractor.allChanged();
        }
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    private void a(gR var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [9[CATCHBLOCK], 10[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gT gT2) {
        Object object;
        Object object2;
        long l;
        long l10 = l = M ^ 0x4DB8D775BD1CL;
        long l11 = l10 ^ 0x6FFD269EF60DL;
        long l12 = l10 ^ 0x70F03F8D3D22L;
        long l13 = l10 ^ 0x224DFACABC9EL;
        long l14 = l10 ^ 0x6D19CA5A215AL;
        long l15 = l10 ^ 0x7342BE56622CL;
        int n = (int)(l15 >>> 48);
        int n10 = (int)(l15 << 16 >>> 32);
        int n11 = (int)(l15 << 48 >>> 48);
        long l16 = l10 ^ 0x7C5F8DB89A3EL;
        long l17 = l10 ^ 0x54E69625B192L;
        this.J.removeIf(blockPos -> {
            Object object;
            block2: {
                block3: {
                    long l = M ^ 0x14F76E6983B8L;
                    int n = di_.c();
                    object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{nX.l.level.getBlockState((BlockPos)blockPos).getBlock()}, (long)6755570661840901611L, (long)l);
                    if (n == 0) break block2;
                    if (object != false) break block3;
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        Object object3 = this.J.iterator();
        int n12 = di_.b();
        while (object3.hasNext()) {
            boolean bl;
            BlockPos blockPos2 = (BlockPos)object3.next();
            Object object4 = nX.l.level.getBlockState(blockPos2);
            object2 = null;
            object = ((BlockBehaviour.BlockStateBase)object4).getShape(nX.l.level, blockPos2);
            try {
                bl = ((VoxelShape)object).isEmpty();
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            object2 = bl ? new AABB(blockPos2) : ((VoxelShape)object).bounds().move(blockPos2);
            if (object2 == null) continue;
            Object[] objectArray = new Object[3];
            objectArray[2] = l11;
            objectArray[1] = object2;
            objectArray[0] = gT2;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)7068958293979639593L, (long)l);
        }
        if (this.z.a().booleanValue()) {
            for (Entity entity : nX.l.level.entitiesForRendering()) {
                Object[] objectArray = new Object[4];
                objectArray[3] = (int)((char)n11);
                objectArray[2] = entity;
                objectArray[1] = n10;
                objectArray[0] = (int)((char)n);
                if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)7165995478378619248L, (long)l) == false || entity.getEyePosition().distanceTo(nX.l.player.getEyePosition()) > (double)this.C.a(new Object[0]).intValue()) continue;
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = Float.valueOf(gT2.e);
                objectArray2[1] = entity;
                objectArray2[0] = l12;
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = l11;
                objectArray3[1] = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)7094513126172202756L, (long)l);
                objectArray3[0] = gT2;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)7068958293979639593L, (long)l);
            }
        }
        if (this.E.a().booleanValue()) {
            block37: {
                if (this.K == null) {
                    this.K = new qk_();
                }
                object3 = null;
                try {
                    if (!this.G.a().booleanValue()) break block37;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l16;
                objectArray[0] = (int)nY.x.I.a(new Object[0]);
                qX.e(objectArray);
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l14;
                object3 = qX.a(objectArray4);
            }
            for (Object object4 : this.J) {
                object2 = null;
                object = nX.l.level.getBlockState((BlockPos)object4);
                VoxelShape voxelShape = ((BlockBehaviour.BlockStateBase)object).getShape(nX.l.level, (BlockPos)object4);
                object2 = voxelShape == null || voxelShape.isEmpty() ? new Vec3((double)((Vec3i)object4).getX() + 0.5, (double)((Vec3i)object4).getY() + 0.5, (double)((Vec3i)object4).getZ() + 0.5) : voxelShape.bounds().getCenter().add(((Vec3i)object4).getX(), ((Vec3i)object4).getY(), ((Vec3i)object4).getZ());
                Object[] objectArray = new Object[3];
                objectArray[2] = object2;
                objectArray[1] = object3;
                objectArray[0] = l17;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)7039041808937263528L, (long)l);
            }
            if (this.z.a().booleanValue()) {
                for (Object object4 : nX.l.level.entitiesForRendering()) {
                    try {
                        Object[] objectArray = new Object[4];
                        objectArray[3] = (int)((char)n11);
                        objectArray[2] = object4;
                        objectArray[1] = n10;
                        objectArray[0] = (int)((char)n);
                        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)7165995478378619248L, (long)l) == false) {
                            continue;
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray = new Object[3];
                    objectArray[2] = Float.valueOf(gT2.e);
                    objectArray[1] = object4;
                    objectArray[0] = l12;
                    Object[] objectArray5 = new Object[3];
                    objectArray5[2] = ((AABB)((Object)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)7094513126172202756L, (long)l))).getCenter();
                    objectArray5[1] = object3;
                    objectArray5[0] = l17;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)7039041808937263528L, (long)l);
                }
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l13;
            objectArray[0] = gT2.b;
            this.K.c(objectArray);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object[] v2 = new Object[0];
        Object v3 = null;
        Object v4 = null;
        Object[] v5 = new Object[0];
        Object v6 = null;
        Object[] v7 = new Object[0];
        Object[] v8 = new Object[0];
        long var10_7 = 0L;
        long var12_8 = 0L;
        long var14_9 = 0L;
        Object var16_15 = null;
        Object var17_10 = null;
        Object var18_11 = null;
        Object var20_12 = null;
        Object var22_13 = null;
        Object var23_14 = null;
        Object var24_18 = null;
        Object var25_16 = null;
        Object var25_17 = null;
        Object var27_19 = null;
        long var2_4 = 0L;
        Object var4_2 = null;
        Object var5_3 = null;
        long var6_5 = 0L;
        long var8_6 = 0L;
        var4_2 = (gT)var1_1[0];
        var5_3 = (AABB)var1_1[1];
        var2_4 = (Long)var1_1[2];
        v0 = var2_4 = nX.M ^ var2_4;
        var6_5 = v0 ^ 123969839481681L;
        var8_6 = v0 ^ 26210859779826L;
        var10_7 = v0 ^ 100817025164257L;
        var12_8 = v0 ^ 112549177919353L;
        var14_9 = v0 ^ 129221277423123L;
        var17_10 = var5_3.getCenter();
        v1 = new Object[1];
        v1[0] = var10_7;
        var18_11 = t2.b(v1).distanceTo(var17_10);
        v2 = new Object[2];
        v2[1] = var18_11;
        v2[0] = var12_8;
        var20_12 = StringDecryptor.a("\u00fd", (Object)this, (Object)v2, (long)5677046519598882056L, (long)var2_4);
        var22_13 = this.B.a(new Object[0]);
        var23_14 = (float)var20_12;
        var16_15 = StringDecryptor.a("r", (long)5694991454237037396L, (long)var2_4);
        if (this.H.a().booleanValue()) {
            var25_16 = var22_13.b;
            try {
                if (!(var25_16 instanceof qr_)) { /* pseudo: break block10 */ }
            }
            catch (MatchException v3) {
                throw v3;
            }
            catch (MatchException v4) {
                throw v4;
            }
            var24_18 = (qr_)var25_16;
            var25_17 = Mth.clamp(var18_11 / (double)this.C.a(new Object[0]).intValue(), 0.0, 1.0);
            v5 = new Object[2];
            v5[1] = var14_9;
            v5[0] = Float.valueOf((float)var25_17);
            var27_19 = var24_18.b(v5);
            v6 = this;
            if (var2_4 >= 0L) {
                v7 = new Object[10];
                v7[9] = 0;
                v7[8] = Float.valueOf(var23_14);
                v7[7] = Float.valueOf(var23_14);
                v7[6] = dx_.Full;
                v7[5] = Float.valueOf(var22_13.d);
                v7[4] = Float.valueOf(var22_13.c);
                v7[3] = var27_19;
                v7[2] = var5_3;
                v7[1] = var6_5;
                v7[0] = var4_2;
                v6.I.o(v7);
                return;
            }
        } else {
            v6 = this;
        }
        v8 = new Object[8];
        v8[7] = 0;
        v8[6] = Float.valueOf(var23_14);
        v8[5] = Float.valueOf(var23_14);
        v8[4] = var8_6;
        v8[3] = dx_.Full;
        v8[2] = var22_13;
        v8[1] = var5_3;
        v8[0] = var4_2;
        v6.I.l(v8);
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void b(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object[] v11 = new Object[0];
        Object v12 = null;
        Object[] v14 = new Object[0];
        Object v15 = null;
        Object[] v17 = new Object[0];
        Object[] v19 = new Object[0];
        Object[] v4 = new Object[0];
        Object[] v7 = new Object[0];
        Object[] v8 = new Object[0];
        Object[] v9 = new Object[0];
        long var10_7 = 0L;
        long var12_8 = 0L;
        long var14_9 = 0L;
        long var16_10 = 0L;
        Object var18_12 = null;
        Object var19_11 = null;
        Object var21_13 = null;
        Object var23_14 = null;
        Object var24_15 = null;
        Object var25_18 = null;
        Object var26_16 = null;
        Object var26_17 = null;
        Object var28_19 = null;
        Object var2_4 = null;
        Object var3_3 = null;
        long var4_2 = 0L;
        long var6_5 = 0L;
        long var8_6 = 0L;
        block18: {
            block20: {
                block19: {
                    block17: {
                        var4_2 = (Long)var1_1[0];
                        var3_3 = (qk_)var1_1[1];
                        var2_4 = (Vec3)var1_1[2];
                        v0 = var4_2 = nX.M ^ var4_2;
                        var6_5 = v0 ^ 38017060477125L;
                        var8_6 = v0 ^ 134907354365582L;
                        var10_7 = v0 ^ 122468110751444L;
                        var12_8 = v0 ^ 102560958398694L;
                        var14_9 = v0 ^ 126271043197740L;
                        var16_10 = v0 ^ 86436702179724L;
                        var19_11 = var2_4.distanceTo(qh_.e);
                        var18_12 = StringDecryptor.a("r", (long)619130145698239691L, (long)var4_2);
                        v1 = var19_11;
                        if (!(v1 > (double)this.C.a(new Object[0]).intValue())) break block17;
                        return;
                    }
                    v4 = new Object[2];
                    v4[1] = var19_11;
                    v4[0] = var12_8;
                    var21_13 = StringDecryptor.a("\u00fd", (Object)this, (Object)v4, (long)673236057188489879L, (long)var4_2);
                    var23_14 = this.F.a(new Object[0]);
                    var24_15 = var23_14.c * (float)var21_13;
                    if (var4_2 <= 0L) break block18;
                    if (this.H.a().booleanValue()) {
                    }
                    // pseudo: GOTO lbl120
                    var26_16 = var23_14.b;
                    if (var4_2 <= 0L) break block18;
                    if (var26_16 instanceof qr_) {
                    }
                    // pseudo: GOTO lbl120
                    var25_18 = (qr_)var26_16;
                    var26_17 = Mth.clamp(var19_11 / (double)this.C.a(new Object[0]).intValue(), 0.0, 1.0);
                    v7 = new Object[2];
                    v7[1] = var16_10;
                    v7[0] = Float.valueOf((float)var26_17);
                    var28_19 = var25_18.b(v7);
                    v8 = new Object[1];
                    v8[0] = var8_6;
                    this.K.a(v8);
                    v9 = new Object[1];
                    v9[0] = var10_7;
                    this.K.b.h(v9);
                    v10 = this.K;
                    v11 = new Object[12];
                    v11[11] = Float.valueOf(var24_15);
                    v11[10] = Float.valueOf(var24_15);
                    v11[9] = var28_19;
                    v11[8] = var28_19;
                    v11[7] = var2_4.z;
                    v11[6] = var2_4.y;
                    v11[5] = var2_4.x;
                    v11[4] = var14_9;
                    v11[3] = qh_.e.z;
                    v11[2] = qh_.e.y;
                    v11[1] = qh_.e.x;
                    v12 = v11;
                    v11[0] = this.K.b;
                    if (var4_2 < 0L) break block19;
                    v10.w(v12);
                    if (var3_3 == null) break block20;
                    v10 = var3_3;
                    v14 = new Object[10];
                    v14[9] = Float.valueOf(var24_15);
                    v14[8] = Float.valueOf(var24_15);
                    v14[7] = var28_19;
                    v14[6] = var2_4.z;
                    v14[5] = var6_5;
                    v14[4] = var2_4.y;
                    v14[3] = var2_4.x;
                    v14[2] = qh_.e.z;
                    v14[1] = qh_.e.y;
                    v12 = v14;
                    v14[0] = qh_.e.x;
                }
                v10.p(v12);
            }
            return;
lbl120:
            // 2 sources

            v15 = this;
            v17 = new Object[10];
            v17[9] = Float.valueOf(var24_15);
            v17[8] = Float.valueOf(var24_15);
            v17[7] = var23_14.b;
            v17[6] = var2_4.z;
            v17[5] = var6_5;
            v17[4] = var2_4.y;
            v17[3] = var2_4.x;
            v17[2] = qh_.e.z;
            v17[1] = qh_.e.y;
            v17[0] = qh_.e.x;
            v15.K.p(v17);
        }
        if (var3_3 == null) return;
        v19 = new Object[10];
        v19[9] = Float.valueOf(var24_15);
        v19[8] = Float.valueOf(var24_15);
        v19[7] = var23_14.b;
        v19[6] = var2_4.z;
        v19[5] = var6_5;
        v19[4] = var2_4.y;
        v19[3] = var2_4.x;
        v19[2] = qh_.e.z;
        v19[1] = qh_.e.y;
        v19[0] = qh_.e.x;
        var3_3.p(v19);
    }
    // removed duplicate method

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
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        M = 64927454714121L;
        P = new HashMap(13);
        x = new nX();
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

