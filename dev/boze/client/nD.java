/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.c6;
import dev.boze.client.di_;
import dev.boze.client.dx_;
import dev.boze.client.gS;
import dev.boze.client.gT;
import dev.boze.client.j_;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.p4;
import dev.boze.client.q6;
import dev.boze.client.qX;
import dev.boze.client.qr_;
import dev.boze.client.qs_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import dev.boze.client.tV;
import dev.boze.client.vd_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Vector3d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class nD
extends Module
implements j_ {
    public static final nD x;
    private final BooleanOption y;
    private final BooleanOption z;
    private final BooleanOption A;
    private final ModeOption B;
    public final rt_ C;
    private final BooleanOption D;
    private final FloatOption E;
    private final BooleanOption F;
    private final BooleanOption G;
    private final p4 H;
    private final qX I;
    private ConcurrentHashMap J;
    private ConcurrentHashMap K;
    private static final long L;
    private static final Map O;

    public nD() {
        long l = L ^ 0xBB21C518991L;
        long l10 = l ^ 0x5C2023FFC0A4L;
        super("BreakHighlight", "Highlights blocks being broken", ModuleCategory.Render, l10);
        this.y = new BooleanOption("Predict", false, "Predicts block breaking");
        this.z = new BooleanOption("BreakAlert", false, "Alerts you when a block besides is being broken");
        this.A = new BooleanOption("Self", false, "Highlights blocks you're breaking");
        this.B = new ModeOption("Mode", c6.Grow, "Render mode");
        this.C = new rt_("Color", qx_.k, "Color for blocks");
        this.D = new BooleanOption("MapColors", true, "Map changing colors to break progress", () -> this.C.a((Object[])new Object[0]).b instanceof qr_);
        this.E = new FloatOption("Fade", 0.0f, -1.0f, 1.0f, 0.05f, "Fade out render\nPositive for upwards\nNegative for downwards\n");
        this.F = new BooleanOption("Percentage", false, "Show mining percentage");
        this.G = new BooleanOption("Player", false, "Show mining player's name");
        this.H = new p4();
        this.I = new qX();
        this.J = new ConcurrentHashMap();
        this.K = new ConcurrentHashMap();
        this.H.a.d(new Object[]{() -> {
            long l = L ^ 0x4481F781F44BL;
            int n = di_.c();
            boolean bl = this.F.a();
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
            boolean bl2 = this.G.a();
            if (bl2) return true;
            return false;
        }});
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(RotationEvent rotationEvent) {
        block5: {
            long l10 = L ^ 0x56AB6CA511A5L;
            int n = di_.c();
            if (n == 0) return;
            if (rotationEvent.a(new Object[0]) != RotationMode.Grim) break block5;
            return;
        }
        this.J.forEach((blockPos, l) -> {
            block14: {
                block13: {
                    long l10 = L ^ 0x21CFA17C3279L;
                    int n = di_.b();
                    long l11 = System.currentTimeMillis() - l - 10000L;
                    long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                    if (n == 0) {
                        try {
                            if (l12 > 0) break block13;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        BlockState blockState = nD.l.level.getBlockState((BlockPos)blockPos);
                        l12 = (long)blockState.isAir();
                    }
                    if (l12 == false) break block14;
                }
                this.J.remove(blockPos);
            }
        });
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gS gS2) {
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        block28: {
            long l14 = l13 = L ^ 0x3AB53A09B6F6L;
            l12 = l14 ^ 0x56BB3F14B47DL;
            l11 = l14 ^ 0x3A9E78B51085L;
            l10 = l14 ^ 0x41592D322F85L;
            l = l14 ^ 0x225490F54376L;
            int n = di_.c();
            try {
                if (this.F.a().booleanValue()) break block28;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (this.G.a() == false) return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = (boolean)this.y.a();
        objectArray[0] = l10;
        Iterator iterator = vd_.a.a(objectArray).entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry;
            block30: {
                block29: {
                    entry = iterator.next();
                    try {
                        if (!this.A.a().booleanValue()) break block29;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    boolean bl = this.F.a();
                    if (bl) break block30;
                }
                if (((BlockPos)entry.getKey()).equals(((ClientPlayerInteractionManagerAccessor)((Object)nD.l.gameMode)).getDestroyBlockPos())) {
                    return;
                }
            }
            BlockState blockState = nD.l.level.getBlockState((BlockPos)entry.getKey());
            VoxelShape voxelShape = blockState.getShape(nD.l.level, (BlockPos)entry.getKey());
            try {
                if (voxelShape.isEmpty()) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            AABB aABB = voxelShape.bounds().move((BlockPos)entry.getKey());
            Vec3 vec3 = aABB.getCenter();
            Vector3d vector3d = new Vector3d(vec3.x, vec3.y, vec3.z);
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l12;
            objectArray2[1] = this.H;
            objectArray2[0] = vector3d;
            boolean bl = tV.a(objectArray2);
            if (!bl) continue;
            double d = -1.0;
            int n = -1;
            if (this.F.a().booleanValue()) {
                d = ((Float)entry.getValue()).floatValue();
            }
            if (this.G.a().booleanValue()) {
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l;
                objectArray3[0] = (BlockPos)entry.getKey();
                n = vd_.a.a(objectArray3);
            }
            Object[] objectArray4 = new Object[4];
            objectArray4[3] = n;
            objectArray4[2] = d;
            objectArray4[1] = l11;
            objectArray4[0] = vector3d;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)4195273057193011131L, (long)l13);
        }
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(gT var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous, and can't clone.
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.examineSwitchContiguity(SwitchReplacer.java:611)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.replaceRawSwitches(SwitchReplacer.java:94)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:517)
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
        Object object;
        double d;
        CallSite callSite;
        long l;
        long l10;
        long l11;
        long l12;
        block54: {
            CallSite callSite2;
            String string;
            long l13;
            block49: {
                CallSite callSite3;
                long l14;
                block50: {
                    long l15;
                    block47: {
                        Object object2;
                        int n;
                        int n10;
                        block52: {
                            block53: {
                                String string2;
                                block51: {
                                    block45: {
                                        Vector3d vector3d = (Vector3d)objectArray[0];
                                        l14 = (Long)objectArray[1];
                                        double d9 = (Double)objectArray[2];
                                        n10 = (Integer)objectArray[3];
                                        long l16 = l14 = L ^ l14;
                                        l13 = l16 ^ 0xA9F1A306F52L;
                                        l12 = l16 ^ 0x5C3CC3A4C16AL;
                                        l11 = l16 ^ 0x6B27BF5F7696L;
                                        l10 = l16 ^ 0x5AEC081FE0D5L;
                                        l = l16 ^ 0x15E2C98D1544L;
                                        l15 = l16 ^ 0x632CA7E836BEL;
                                        CallSite callSite4 = StringDecryptor.a("r", (long)-6743420384949240266L, (long)l14);
                                        tV.b(new Object[]{vector3d});
                                        callSite3 = callSite4;
                                        double d10 = d9 - 0.0;
                                        int n11 = d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
                                        if (callSite3 == false) {
                                            try {
                                                if (n11 < 0) break block45;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            n11 = (int)Mth.clamp(d9 * 100.0, 0.0, 100.0);
                                        }
                                        string2 = String.valueOf(n11);
                                        break block51;
                                    }
                                    string2 = null;
                                }
                                string = string2;
                                callSite = null;
                                n = n10;
                                object2 = callSite3;
                                if (l14 < 0L) break block52;
                                if (object2 != false) break block53;
                                if (n < 0) break block47;
                                n = n10;
                            }
                            object2 = nD.l.player.getId();
                        }
                        if (n != object2) {
                            Entity entity;
                            block46: {
                                try {
                                    entity = nD.l.level.getEntity(n10);
                                    if (callSite3 != false) break block46;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (entity == null) break block47;
                                entity = nD.l.level.getEntity(n10);
                            }
                            callSite = StringDecryptor.a("\u00fd", (Object)entity.getDisplayName(), (long)-6714342216827492378L, (long)l14);
                        }
                    }
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l10;
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l15;
                    objectArray3[0] = 1.5;
                    q6.a(objectArray2).k(objectArray3);
                    d = 0.0;
                    object = string;
                    CallSite callSite5 = callSite3;
                    if (l14 >= 0L) {
                        if (callSite5 == false) {
                            if (object != null) {
                                Object[] objectArray4 = new Object[1];
                                objectArray4[0] = l10;
                                Object[] objectArray5 = new Object[1];
                                objectArray5[0] = l13;
                                d -= q6.a(objectArray4).h(objectArray5) / 2.0;
                            }
                            object = callSite;
                        }
                        callSite5 = callSite3;
                    }
                    if (l14 > 0L) {
                        if (callSite5 == false) {
                            if (object != null) {
                                Object[] objectArray6 = new Object[1];
                                objectArray6[0] = l10;
                                Object[] objectArray7 = new Object[1];
                                objectArray7[0] = l13;
                                d -= q6.a(objectArray6).h(objectArray7) / 2.0;
                            }
                            object = string;
                        }
                        callSite5 = callSite3;
                    }
                    if (callSite5 == false) {
                        block48: {
                            try {
                                if (object == null) break block48;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            object = callSite;
                            callSite2 = callSite3;
                            if (l14 < 0L) break block49;
                            if (callSite2 != false) break block50;
                            if (object != null) {
                                Object[] objectArray8 = new Object[1];
                                objectArray8[0] = l10;
                                Object[] objectArray9 = new Object[1];
                                objectArray9[0] = l13;
                                d -= q6.a(objectArray8).h(objectArray9) / 8.0;
                            }
                        }
                        object = string;
                    }
                }
                if (l14 <= 0L) break block54;
                callSite2 = callSite3;
            }
            if (callSite2 == false) {
                if (object != null) {
                    Object[] objectArray10 = new Object[1];
                    objectArray10[0] = l10;
                    Object[] objectArray11 = new Object[1];
                    objectArray11[0] = l10;
                    Object[] objectArray12 = new Object[2];
                    objectArray12[1] = string;
                    objectArray12[0] = l12;
                    Object[] objectArray13 = new Object[5];
                    objectArray13[4] = l;
                    objectArray13[3] = qx_.a;
                    objectArray13[2] = d;
                    objectArray13[1] = -q6.a(objectArray11).f(objectArray12) / 2.0;
                    objectArray13[0] = string;
                    q6.a(objectArray10).j(objectArray13);
                    Object[] objectArray14 = new Object[1];
                    objectArray14[0] = l10;
                    Object[] objectArray15 = new Object[1];
                    objectArray15[0] = l13;
                    d += q6.a(objectArray14).h(objectArray15) * 1.25;
                }
                object = callSite;
            }
        }
        if (object != null) {
            Object[] objectArray16 = new Object[1];
            objectArray16[0] = l10;
            Object[] objectArray17 = new Object[1];
            objectArray17[0] = l10;
            Object[] objectArray18 = new Object[2];
            objectArray18[1] = callSite;
            objectArray18[0] = l12;
            Object[] objectArray19 = new Object[5];
            objectArray19[4] = l;
            objectArray19[3] = qx_.a;
            objectArray19[2] = d;
            objectArray19[1] = -q6.a(objectArray17).f(objectArray18) / 2.0;
            objectArray19[0] = callSite;
            q6.a(objectArray16).j(objectArray19);
        }
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l10;
        Object[] objectArray21 = new Object[1];
        objectArray21[0] = l11;
        q6.a(objectArray20).n(objectArray21);
        tV.e(new Object[0]);
    }

    // removed duplicate method

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v2 = null;
        Object[] v3 = new Object[0];
        Object v4 = null;
        Object[] v5 = new Object[0];
        Object[] v6 = new Object[0];
        long var11_8 = 0L;
        Object var13_10 = null;
        Object var14_9 = null;
        Object var15_12 = null;
        Object var16_11 = null;
        Object var2_3 = null;
        Object var3_5 = null;
        long var4_2 = 0L;
        Object var6_4 = null;
        long var7_6 = 0L;
        long var9_7 = 0L;
        var4_2 = (Long)var1_1[0];
        var2_3 = (gT)var1_1[1];
        var6_4 = (AABB)var1_1[2];
        var3_5 = ((Float)var1_1[3]).floatValue();
        v0 = var4_2 = nD.L ^ var4_2;
        var7_6 = v0 ^ 84784262445567L;
        var9_7 = v0 ^ 12276372226671L;
        var11_8 = v0 ^ 49506344536209L;
        var14_9 = this.C.a(new Object[0]);
        var13_10 = StringDecryptor.a("r", (long)5875777004035182038L, (long)var4_2);
        if (this.D.a().booleanValue()) {
            var16_11 = var14_9.b;
            try {
                if (!(var16_11 instanceof qr_)) { /* pseudo: break block10 */ }
            }
            catch (MatchException v1) {
                throw v1;
            }
            catch (MatchException v2) {
                throw v2;
            }
            var15_12 = (qr_)var16_11;
            v3 = new Object[2];
            v3[1] = var11_8;
            v3[0] = Float.valueOf(var3_5);
            var16_11 = var15_12.b(v3);
            v4 = this;
            if (var4_2 >= 0L) {
                v5 = new Object[9];
                v5[8] = 0;
                v5[7] = Float.valueOf(this.E.a(new Object[0]).floatValue());
                v5[6] = dx_.Full;
                v5[5] = var9_7;
                v5[4] = Float.valueOf(var14_9.d);
                v5[3] = Float.valueOf(var14_9.c);
                v5[2] = var16_11;
                v5[1] = var6_4;
                v5[0] = var2_3;
                v4.I.m(v5);
                return;
            }
        } else {
            v4 = this;
        }
        v6 = new Object[5];
        v6[4] = Float.valueOf(this.E.a(new Object[0]).floatValue());
        v6[3] = var14_9;
        v6[2] = var7_6;
        v6[1] = var6_4;
        v6[0] = var2_3;
        v4.I.j(v6);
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
    // removed duplicate method

    static {
        L = 35551274436857L;
        O = new HashMap(13);
        x = new nD();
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

