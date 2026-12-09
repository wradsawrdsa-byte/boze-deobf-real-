/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.PrePlayerTickEvent;
import dev.boze.client.RotationEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.TravelEvent;
import dev.boze.client.c0;
import dev.boze.client.cX;
import dev.boze.client.gc_;
import dev.boze.client.gf_;
import dev.boze.client.nz_;
import dev.boze.client.pt_;
import dev.boze.client.r1;
import dev.boze.client.sx_;
import dev.boze.client.sy_;
import dev.boze.client.t1;
import dev.boze.client.t9;
import dev.boze.client.tb_;
import dev.boze.client.wc_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class pu_
extends pt_ {
    private final sx_ q;
    private float r;
    private float s;
    private boolean t;
    private float u;
    private float v;
    private boolean w;
    private boolean x;
    private boolean y;
    private int z;
    private c0 A;
    private Vec3 B;
    private boolean C;
    private float D;
    private float E;
    private boolean F;
    private int G;
    private float H;
    private boolean I;
    private boolean J;
    private int K;
    private double L;
    private int M;
    private float N;
    private int O;
    private final double[] P;
    private final float[] Q;
    private final double[] R;
    private final double[] S;
    private final float[] T;
    private int U;
    private int V;
    private static final long X = 53083618043599L;
    private static final Map eb = new HashMap(13);

    public pu_(nz_ nz_2, long l) {
        long l10 = (l = X ^ l) ^ 0x66A7E79CE7E2L;
        super(nz_2);
        this.q = new sx_(nz_::a, l10);
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = -1;
        this.A = c0.Off;
        this.M = -1;
        this.O = -100;
        this.P = new double[8];
        this.Q = new float[8];
        this.R = new double[8];
        this.S = new double[8];
        this.T = new float[8];
        this.U = 0;
        this.V = 0;
    }

    @Override
    public boolean f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        boolean bl = this.a.y.a() == cX.GrimRocket;
        return bl;
    }

    @Override
    public int a(Object[] objectArray) {
        return this.a.am.a(new Object[0]);
    }

    @Override
    public boolean h(Object[] objectArray) {
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] objectArray) {
        pu_ pu_2;
        CallSite callSite;
        long l;
        long l10;
        block33: {
            block32: {
                Object object;
                block31: {
                    l10 = (Long)objectArray[0];
                    long l11 = l10;
                    l = l11 ^ 0x3DCE4D223A75L;
                    long l12 = l11 ^ 0x1065509C64CFL;
                    callSite = StringDecryptor.a("r", (long)-8280274112511074136L, (long)l10);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l12;
                    object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-8137800304190766163L, (long)l10);
                    if (callSite != false) return (boolean)object;
                    try {
                        if (object == false) break block31;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    object = this.z;
                    if (l10 <= 0L) return (boolean)object;
                    if (object != pu_.l.player.tickCount) break block31;
                    pu_ pu_3 = this;
                    if (pu_3.A == c0.Brake) break block32;
                    pu_2 = this;
                    if (l10 < 0L) break block33;
                    if (pu_2.A == c0.Freeze) break block32;
                }
                object = true;
                return (boolean)object;
            }
            pu_2 = this;
        }
        boolean bl = pu_2.F;
        CallSite callSite2 = callSite;
        if (l10 > 0L) {
            if (callSite2 == false) {
                try {
                    if (!bl) return false;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l;
                bl = this.q.d(objectArray3);
            }
            callSite2 = callSite;
        }
        if (callSite2 != false) return bl;
        if (!bl) return false;
        return true;
    }

    // removed duplicate method

    @Override
    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x4971B0CCF951L;
        long l12 = l10 ^ 0L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        super.b(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)379679306405150858L, (long)l);
    }

    private void q(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = X ^ l) ^ 0x6F0EDD72FAE8L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        this.q.a(objectArray2);
        this.t = false;
        this.k = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = -1;
        this.A = c0.Off;
        this.B = null;
        this.C = false;
        this.F = false;
        this.I = false;
        this.O = -100;
        this.M = -1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void d(Object[] var1_1) {
        Object v0 = null;
        long v1 = 0L;
        Object v11 = null;
        Object v12 = null;
        Object[] v13 = new Object[0];
        Object[] v14 = new Object[0];
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v2 = null;
        Object[] v20 = new Object[0];
        Object v21 = null;
        Object[] v26 = new Object[0];
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object[] v3 = new Object[0];
        Object v30 = null;
        Object v4 = null;
        Object v5 = null;
        Object[] v6 = new Object[0];
        Object v7 = null;
        Object v8 = null;
        Object var11_7 = null;
        Object var13_8 = null;
        long var14_9 = 0L;
        Object var16_10 = null;
        Object var2_3 = null;
        long var3_2 = 0L;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block55: {
            block56: {
                block60: {
                    block61: {
                        block62: {
                            block54: {
                                block53: {
                                    block58: {
                                        block59: {
                                            block52: {
                                                block57: {
                                                    block49: {
                                                        block50: {
                                                            block51: {
                                                                var3_2 = (Long)var1_1[0];
                                                                var2_3 = (PrePlayerTickEvent)var1_1[1];
                                                                v0 = var3_2;
                                                                var5_4 = v0 ^ 93187985559859L;
                                                                var7_5 = v0 ^ 119680100782536L;
                                                                var9_6 = v0 ^ 39625176904291L;
                                                                v1 = v0 ^ 91817456330323L;
                                                                var11_7 = v1 >>> 32;
                                                                var13_8 = (int)(v1 << 32 >>> 32);
                                                                var14_9 = v0 ^ 126640105814446L;
                                                                var16_10 = StringDecryptor.a("r", (long)1998114977879275012L, (long)var3_2);
                                                                v2 = this;
                                                                if (var16_10 != false) break block57;
                                                                try {
                                                                    v3 = new Object[1];
                                                                    v3[0] = var9_6;
                                                                    if (StringDecryptor.a("\u00fd", (Object)v2, (Object)v3, (long)1854513077969442049L, (long)var3_2) == false) break block49;
                                                                }
                                                                catch (MatchException v4) {
                                                                    throw v4;
                                                                }
                                                                catch (MatchException v5) {
                                                                    throw v5;
                                                                }
                                                                v6 = new Object[1];
                                                                v6[0] = var5_4;
                                                                v7 = r1.a(v6);
                                                                v8 = var16_10;
                                                                if (var3_2 <= 0L) break block50;
                                                                if (v8 != false) break block51;
                                                                if (v7 == false) break block49;
                                                                v7 = pu_.l.player.isFallFlying();
                                                            }
                                                            v8 = var16_10;
                                                        }
                                                        if (var3_2 < 0L) break block58;
                                                        if (v8 == false) {
                                                            try {
                                                                if (v7 != false) break block52;
                                                            }
                                                            catch (MatchException v11) {
                                                                throw v11;
                                                            }
                                                            catch (MatchException v12) {
                                                                throw v12;
                                                            }
                                                        }
                                                        break block59;
                                                    }
                                                    v13 = new Object[1];
                                                    v13[0] = var14_9;
                                                    this.q.a(v13);
                                                    this.C = false;
                                                    v2 = this;
                                                }
                                                v2.F = false;
                                                return;
                                            }
                                            v14 = new Object[2];
                                            v14[1] = var13_8;
                                            v14[0] = var11_7;
                                            this.q.b(v14);
                                            v7 = this.k;
                                        }
                                        v8 = var16_10;
                                    }
                                    if (v8 != false) break block54;
                                    try {
                                        if (v7 == false) break block53;
                                    }
                                    catch (MatchException v15) {
                                        throw v15;
                                    }
                                    catch (MatchException v16) {
                                        throw v16;
                                    }
                                    v17 = this.x;
                                    if (v17) break block53;
                                    v20 = new Object[1];
                                    v20[0] = var7_5;
                                    v21 = this.q.a(v20);
                                    if (v21) break block53;
                                    cfr_temp_0 = this.q.a(new Object[0]).length() - 1.7;
                                    v7 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                    if (var3_2 <= 0L) break block54;
                                    if (v7 >= 0) break block53;
                                    v26 = new Object[2];
                                    v26[1] = Float.valueOf(pu_.l.player.getYRot());
                                    v26[0] = Float.valueOf(pu_.l.player.getXRot());
                                    this.q.c(new Object[]{t9.a(v26).scale(1.7)});
                                }
                                this.x = this.k;
                                v27 = this;
                                v28 /* !! */  = var16_10;
                                if (var3_2 < 0L) break block60;
                                if (v28 /* !! */  != false) break block61;
                                v7 = v27.t;
                            }
                            if (var3_2 <= 0L) { /* pseudo: GOTO lbl139 */ }
                            if (v7 == false) break block62;
                            try {
                                this.u = this.r;
                                this.v = this.s;
                                if (var3_2 <= 0L) break block55;
                                v7 = var16_10;
lbl139:
                                // 2 sources

                                if (v7 == false) break block56;
                            }
                            catch (MatchException v29) {
                                throw v29;
                            }
                            catch (MatchException v30) {
                                throw v30;
                            }
                        }
                        this.u = sy_.a(new Object[0]);
                        v27 = this;
                    }
                    v28 /* !! */  = (CallSite)false;
                }
                v27.v = sy_.b(new Object[v28 /* !! */ ]);
            }
            this.w = true;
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private boolean j(Object[] objectArray) {
        long l = (Long)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        float f5 = ((Float)objectArray[2]).floatValue();
        l = X ^ l;
        Vec3 vec3 = pu_.l.player.getEyePosition();
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = Float.valueOf(f);
        objectArray2[0] = Float.valueOf(f5);
        Vec3 vec32 = vec3.add(t9.a(objectArray2).scale(40.0));
        ClipContext clipContext = new ClipContext(vec3, vec32, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, pu_.l.player);
        boolean bl = pu_.l.level.clip(clipContext).getType() != HitResult.Type.MISS;
        return bl;
    }

    /*
     * Exception decompiling
     */
    private float c(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [21[CATCHBLOCK], 22[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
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
    // removed duplicate method

    /*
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
    private void r(Object[] objectArray) {
        block74: {
            pu_ pu_2;
            block71: {
                float f;
                CallSite callSite;
                long l;
                long l10;
                block73: {
                    Vec3 vec3;
                    long l11;
                    block75: {
                        block72: {
                            boolean bl;
                            boolean bl2;
                            int n;
                            CallSite callSite2;
                            long l12;
                            long l13;
                            long l14;
                            long l15;
                            long l16;
                            block65: {
                                l10 = (Long)objectArray[0];
                                long l17 = l10 = X ^ l10;
                                l16 = l17 ^ 0x126806D45B44L;
                                l15 = l17 ^ 0x2E75638C2773L;
                                l14 = l17 ^ 0x2EB05C9CAEAL;
                                l13 = l17 ^ 0x531CBE63DBACL;
                                l11 = l17 ^ 0x30B4C5FEE42AL;
                                l12 = l17 ^ 0x6C535E9D9D77L;
                                l = l17 ^ 0x298D2A180D6L;
                                callSite2 = StringDecryptor.a("r", (long)8566049425672788870L, (long)l10);
                                int n10 = this.z;
                                if (callSite2 != false) {
                                    try {
                                        if (n10 == pu_.l.player.tickCount) {
                                            return;
                                        }
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    this.z = pu_.l.player.tickCount;
                                    this.B = null;
                                    n10 = pu_.l.options.keyJump.isDown() ? 1 : 0;
                                }
                                n = n10;
                                bl2 = pu_.l.options.keyShift.isDown();
                                bl = this.k;
                                if (callSite2 != false) {
                                    block64: {
                                        try {
                                            if (bl) break block64;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        int n11 = n;
                                        if (n11) break block64;
                                        bl = bl2;
                                        if (l10 <= 0L) break block65;
                                        if (bl) break block64;
                                        this.F = false;
                                        Object[] objectArray2 = new Object[1];
                                        objectArray2[0] = l;
                                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)8432080245600528284L, (long)l10);
                                        return;
                                    }
                                    bl = this.k;
                                }
                            }
                            if (!bl) {
                                this.C = false;
                                this.F = false;
                                this.A = c0.Vanilla;
                                return;
                            }
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l15;
                            CallSite callSite3 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)8640067323149540094L, (long)l10);
                            Object[] objectArray4 = new Object[3];
                            objectArray4[2] = bl2;
                            objectArray4[1] = l12;
                            objectArray4[0] = n != 0;
                            callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)8372689982631979691L, (long)l10);
                            pu_ pu_3 = this;
                            if (callSite2 != false) {
                                block66: {
                                    Object object;
                                    block69: {
                                        block70: {
                                            pu_ pu_4;
                                            block68: {
                                                CallSite callSite4;
                                                block67: {
                                                    try {
                                                        if (!pu_3.F) break block66;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    callSite4 = callSite;
                                                    if (l10 < 0L) break block67;
                                                    if (callSite4 != this.G) break block68;
                                                    pu_4 = this;
                                                    object = callSite2;
                                                    if (l10 <= 0L) break block69;
                                                    if (!object) break block70;
                                                    Object[] objectArray5 = new Object[3];
                                                    objectArray5[2] = l16;
                                                    objectArray5[1] = Float.valueOf(this.H);
                                                    objectArray5[0] = Float.valueOf((float)callSite3);
                                                    callSite4 = StringDecryptor.a("\u00fd", (Object)pu_4, (Object)objectArray5, (long)8443770140211879843L, (long)l10);
                                                }
                                                if (callSite4 == false) {
                                                    Object[] objectArray6 = new Object[1];
                                                    objectArray6[0] = l;
                                                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)8432080245600528284L, (long)l10);
                                                    return;
                                                }
                                            }
                                            this.F = false;
                                            pu_4 = this;
                                        }
                                        object = false;
                                    }
                                    pu_4.C = object;
                                }
                                pu_3 = this;
                            }
                            Object[] objectArray7 = new Object[2];
                            objectArray7[1] = l14;
                            objectArray7[0] = Float.valueOf((float)callSite3);
                            f = Mth.clamp((float)StringDecryptor.a("\u00fd", (Object)pu_3, (Object)objectArray7, (long)8556960354446574366L, (long)l10), -90.0f, 90.0f);
                            this.r = (float)callSite3;
                            this.s = f;
                            Object[] objectArray8 = new Object[3];
                            objectArray8[2] = Float.valueOf(f);
                            objectArray8[1] = l13;
                            objectArray8[0] = Float.valueOf((float)callSite3);
                            this.B = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)8548033600704179060L, (long)l10);
                            pu_2 = this;
                            if (callSite2 == false) break block74;
                            try {
                                if (!pu_2.a.B.a().booleanValue()) break block71;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Vec3 vec32 = this.B;
                            if (vec32 == null) break block72;
                            vec3 = this.B;
                            break block75;
                        }
                        vec3 = pu_.l.player.getDeltaMovement();
                    }
                    Vec3 vec33 = vec3;
                    if (l10 <= 0L) return;
                    try {
                        Object[] objectArray9 = new Object[2];
                        objectArray9[1] = l11;
                        objectArray9[0] = vec33;
                        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray9, (long)8455513872949942852L, (long)l10) == false) break block71;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (l10 <= 0L) return;
                    if (!nz_.ax) break block73;
                    StringDecryptor.a("r", String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/pu_.r>", vec33.length()), (long)8527180281961471528L, (long)l10);
                }
                this.F = true;
                this.G = (int)callSite;
                this.H = f;
                Object[] objectArray10 = new Object[1];
                objectArray10[0] = l;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray10, (long)8432080245600528284L, (long)l10);
                return;
            }
            this.C = false;
            pu_2 = this;
        }
        pu_2.A = c0.Steer;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void s(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object[] v13 = new Object[0];
        Object v15 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object[] v22 = new Object[0];
        Object[] v23 = new Object[0];
        Object v3 = null;
        Object v4 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        long var10_6 = 0L;
        Object var12_7 = null;
        Object var13_8 = null;
        Object var14_9 = null;
        Object var15_10 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block33: {
            block34: {
                block40: {
                    block36: {
                        block39: {
                            block35: {
                                block37: {
                                    block31: {
                                        block38: {
                                            block32: {
                                                var2_2 = (Long)var1_1[0];
                                                v0 = var2_2 = pu_.X ^ var2_2;
                                                var4_3 = v0 ^ 39892572932345L;
                                                var6_4 = v0 ^ 49921016079751L;
                                                var8_5 = v0 ^ 111540096477861L;
                                                var10_6 = v0 ^ 61443277540848L;
                                                var12_7 = StringDecryptor.a("r", (long)-7861985078985474214L, (long)var2_2);
                                                v1 = this.C;
                                                if (var12_7 != false) break block37;
                                                try {
                                                    if (v1) break block31;
                                                }
                                                catch (MatchException v2) {
                                                    throw v2;
                                                }
                                                catch (MatchException v3) {
                                                    throw v3;
                                                }
                                                this.C = true;
                                                v4 = this;
                                                if (!sy_.a(new Object[0])) break block32;
                                                v6 = sy_.a(new Object[0]);
                                                break block38;
                                            }
                                            v6 = pu_.l.player.getYRot();
                                        }
                                        v4.D = v6;
                                        v7 = sy_.a(new Object[0]);
                                        if (var2_2 <= 0L) { /* pseudo: GOTO lbl36 */ }
                                        if (v7 != 0) {
                                            v7 = 0;
lbl36:
                                            // 2 sources

                                            v8 = sy_.b(new Object[v7]);
                                        } else {
                                            v8 = pu_.l.player.getXRot();
                                        }
                                        this.E = v8;
                                    }
                                    v9 = new Object[1];
                                    v9[0] = var6_4;
                                    v1 = this.q.d(v9);
                                }
                                if (!v1) break block34;
                                try {
                                    v10 = this;
                                    if (var12_7 != false) break block33;
                                }
                                catch (MatchException v11) {
                                    throw v11;
                                }
                                catch (MatchException v12) {
                                    throw v12;
                                }
                                v13 = new Object[1];
                                v13[0] = var8_5;
                                if (!v10.q.b(v13)) break block34;
                                v15 = this;
                                if (!v15.w) break block35;
                                v18 = this.u;
                                break block39;
                            }
                            v18 = this.D;
                        }
                        var13_8 = v18;
                        try {
                            if (!this.w) break block36;
                        }
                        catch (MatchException v19) {
                            throw v19;
                        }
                        catch (MatchException v20) {
                            throw v20;
                        }
                        v21 = this.v;
                        break block40;
                    }
                    v21 = this.E;
                }
                var14_9 = v21;
                v22 = new Object[6];
                v22[5] = (double)this.a.al.a(new Object[0]);
                v22[4] = Float.valueOf(var13_8);
                v22[3] = Float.valueOf(var14_9);
                v22[2] = Float.valueOf(this.D);
                v22[1] = var4_3;
                v22[0] = Float.valueOf(this.E);
                var15_10 = this.q.a(v22);
                v23 = new Object[2];
                v23[1] = var10_6;
                v23[0] = var15_10;
                this.B = this.q.b(v23);
                this.r = this.D;
                this.s = this.E;
                this.A = c0.Brake;
                return;
            }
            v10 = this;
        }
        v10.A = c0.Freeze;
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

    private boolean k(Object[] objectArray) {
        Object object;
        block2: {
            block3: {
                float f = ((Float)objectArray[0]).floatValue();
                float f5 = ((Float)objectArray[1]).floatValue();
                long l = (Long)objectArray[2];
                long l10 = (l = X ^ l) ^ 0x129BBD18D9A1L;
                CallSite callSite = StringDecryptor.a("r", (long)5293575408071206088L, (long)l);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = Float.valueOf(f);
                objectArray2[0] = Float.valueOf(f5);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l10;
                objectArray3[0] = t9.a(objectArray2).scale(1.7);
                object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)5247581138300938191L, (long)l);
                if (callSite != false) break block2;
                if (object != false) break block3;
                object = true;
                break block2;
            }
            object = false;
        }
        return (boolean)object;
    }

    /*
     * Exception decompiling
     */
    private boolean l(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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
     * Loose catch block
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
    @Override
    // removed duplicate method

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

