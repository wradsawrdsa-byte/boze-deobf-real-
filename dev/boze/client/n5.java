/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.gr_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Mth;

public class n5
extends Module {
    public static final n5 x;
    public final BooleanOption y;
    public final BooleanOption z;
    public final FloatOption A;
    public final FloatOption B;
    public final FloatOption C;
    public final FloatOption D;
    public final FloatOption E;
    public final FloatOption F;
    public final FloatOption G;
    public final FloatOption H;
    public final FloatOption I;
    public final FloatOption J;
    public final FloatOption K;
    public final FloatOption L;
    public final FloatOption M;
    public final FloatOption N;
    public final FloatOption O;
    public final FloatOption P;
    public final FloatOption Q;
    public final FloatOption R;
    public final BooleanOption S;
    public final FloatOption T;
    public final FloatOption U;
    public final FloatOption V;
    public final FloatOption W;
    public final FloatOption X;
    public final FloatOption Y;
    public final FloatOption Z;
    public final FloatOption aa;
    public final FloatOption ab;
    public final FloatOption ac;
    public final FloatOption ad;
    public final FloatOption ae;
    public final FloatOption af;
    public final FloatOption ag;
    public final FloatOption ah;
    public final FloatOption ai;
    public final FloatOption aj;
    public final FloatOption ak;
    public final BooleanOption al;
    public final FloatOption am;
    public final FloatOption an;
    public final FloatOption ao;
    public final FloatOption ap;
    public final FloatOption aq;
    public final FloatOption ar;
    public final FloatOption as;
    public final FloatOption at;
    public final FloatOption au;
    public final FloatOption av;
    public final FloatOption aw;
    public final FloatOption ax;
    public final FloatOption ay;
    public final FloatOption az;
    public final FloatOption aA;
    public final FloatOption aB;
    public final FloatOption aC;
    public final FloatOption aD;
    private final float[][] aE;
    private final float[][] aF;
    private final float[][] aG;
    private final float[][] aH;
    private static final long bb;
    private static final Map fb;

    public n5() {
        long l;
        long l10 = l = bb ^ 0x11B69219E0DFL;
        long l11 = l10 ^ 0x21C4A45F9A5FL;
        int n = (int)(l11 >>> 32);
        int n10 = (int)(l11 << 32 >>> 48);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x414BAF649D04L;
        super("ViewModel", "Transforms held items", ModuleCategory.Render, l12);
        this.y = new BooleanOption("Same", false, "Apply the same transformations to both hands");
        this.z = new BooleanOption("Mirror", false, "Mirror X offset for off hand", this.y::a);
        this.A = new FloatOption("OffX", 0.0f, -2.0f, 2.0f, 0.01f, "X Offset for both hands", this.y::a);
        this.B = new FloatOption("OffY", 0.0f, -2.0f, 2.0f, 0.01f, "Y Offset for both hands", this.y::a);
        this.C = new FloatOption("OffZ", 0.0f, -2.0f, 2.0f, 0.01f, "Z Offset for both hands", this.y::a);
        this.D = new FloatOption("RotX", 0.0f, -180.0f, 180.0f, 1.0f, "X Rotation for both hands", this.y::a);
        this.E = new FloatOption("RotY", 0.0f, -180.0f, 180.0f, 1.0f, "Y Rotation for both hands", this.y::a);
        this.F = new FloatOption("RotZ", 0.0f, -180.0f, 180.0f, 1.0f, "Z Rotation for both hands", this.y::a);
        this.G = new FloatOption("AnimRotX", 0.0f, -180.0f, 180.0f, 0.1f, "Animated X Rotation speed for both hands (deg/tick)", this.y::a);
        this.H = new FloatOption("AnimRotY", 0.0f, -180.0f, 180.0f, 0.1f, "Animated Y Rotation speed for both hands (deg/tick)", this.y::a);
        this.I = new FloatOption("AnimRotZ", 0.0f, -180.0f, 180.0f, 0.1f, "Animated Z Rotation speed for both hands (deg/tick)", this.y::a);
        this.J = new FloatOption("SpinX", 0.0f, -180.0f, 180.0f, 1.0f, "X Spin for both hands (in-place)", this.y::a);
        this.K = new FloatOption("SpinY", 0.0f, -180.0f, 180.0f, 1.0f, "Y Spin for both hands (in-place)", this.y::a);
        this.L = new FloatOption("SpinZ", 0.0f, -180.0f, 180.0f, 1.0f, "Z Spin for both hands (in-place)", this.y::a);
        this.M = new FloatOption("AnimSpinX", 0.0f, -180.0f, 180.0f, 0.1f, "Animated X Spin speed for both hands (deg/tick)", this.y::a);
        this.N = new FloatOption("AnimSpinY", 0.0f, -180.0f, 180.0f, 0.1f, "Animated Y Spin speed for both hands (deg/tick)", this.y::a);
        this.O = new FloatOption("AnimSpinZ", 0.0f, -180.0f, 180.0f, 0.1f, "Animated Z Spin speed for both hands (deg/tick)", this.y::a);
        this.P = new FloatOption("ScaleX", 1.0f, 0.0f, 2.0f, 0.01f, "X Scale for both hands", this.y::a);
        this.Q = new FloatOption("ScaleY", 1.0f, 0.0f, 2.0f, 0.01f, "Y Scale for both hands", this.y::a);
        this.R = new FloatOption("ScaleZ", 1.0f, 0.0f, 2.0f, 0.01f, "Z Scale for both hands", this.y::a);
        this.S = new BooleanOption("MainHand", true, "Transformations for main hand", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x329138B1AEAAL;
                    int n = di_.b();
                    try {
                        bl = this.y.a();
                        if (n != 0) break block2;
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
        this.T = new FloatOption("OffX", 0.0f, -2.0f, 2.0f, n, 0.01f, "X Offset for main hand", (short)n10, this.S, n11);
        this.U = new FloatOption("OffY", 0.0f, -2.0f, 2.0f, n, 0.01f, "Y Offset for main hand", (short)n10, this.S, n11);
        this.V = new FloatOption("OffZ", 0.0f, -2.0f, 2.0f, n, 0.01f, "Z Offset for main hand", (short)n10, this.S, n11);
        this.W = new FloatOption("RotX", 0.0f, -180.0f, 180.0f, n, 1.0f, "X Rotation for main hand", (short)n10, this.S, n11);
        this.X = new FloatOption("RotY", 0.0f, -180.0f, 180.0f, n, 1.0f, "Y Rotation for main hand", (short)n10, this.S, n11);
        this.Y = new FloatOption("RotZ", 0.0f, -180.0f, 180.0f, n, 1.0f, "Z Rotation for main hand", (short)n10, this.S, n11);
        this.Z = new FloatOption("AnimRotX", 0.0f, -180.0f, 180.0f, n, 0.1f, "Animated X Rotation speed for main hand (deg/tick)", (short)n10, this.S, n11);
        this.aa = new FloatOption("AnimRotY", 0.0f, -180.0f, 180.0f, n, 0.1f, "Animated Y Rotation speed for main hand (deg/tick)", (short)n10, this.S, n11);
        this.ab = new FloatOption("AnimRotZ", 0.0f, -180.0f, 180.0f, n, 0.1f, "Animated Z Rotation speed for main hand (deg/tick)", (short)n10, this.S, n11);
        this.ac = new FloatOption("SpinX", 0.0f, -180.0f, 180.0f, n, 1.0f, "X Spin for main hand (in-place)", (short)n10, this.S, n11);
        this.ad = new FloatOption("SpinY", 0.0f, -180.0f, 180.0f, n, 1.0f, "Y Spin for main hand (in-place)", (short)n10, this.S, n11);
        this.ae = new FloatOption("SpinZ", 0.0f, -180.0f, 180.0f, n, 1.0f, "Z Spin for main hand (in-place)", (short)n10, this.S, n11);
        this.af = new FloatOption("AnimSpinX", 0.0f, -180.0f, 180.0f, n, 0.1f, "Animated X Spin speed for main hand (deg/tick)", (short)n10, this.S, n11);
        this.ag = new FloatOption("AnimSpinY", 0.0f, -180.0f, 180.0f, n, 0.1f, "Animated Y Spin speed for main hand (deg/tick)", (short)n10, this.S, n11);
        this.ah = new FloatOption("AnimSpinZ", 0.0f, -180.0f, 180.0f, n, 0.1f, "Animated Z Spin speed for main hand (deg/tick)", (short)n10, this.S, n11);
        this.ai = new FloatOption("ScaleX", 1.0f, 0.0f, 2.0f, n, 0.01f, "X Scale for main hand", (short)n10, this.S, n11);
        this.aj = new FloatOption("ScaleY", 1.0f, 0.0f, 2.0f, n, 0.01f, "Y Scale for main hand", (short)n10, this.S, n11);
        this.ak = new FloatOption("ScaleZ", 1.0f, 0.0f, 2.0f, n, 0.01f, "Z Scale for main hand", (short)n10, this.S, n11);
        this.al = new BooleanOption("OffHand", true, "Transformations for off hand", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x2A725CF7A6BL;
                    int n = di_.b();
                    try {
                        bl = this.y.a();
                        if (n != 0) break block2;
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
        this.am = new FloatOption("OffX", 0.0f, -2.0f, 2.0f, n, 0.01f, "X Offset for off hand", (short)n10, this.al, n11);
        this.an = new FloatOption("OffY", 0.0f, -2.0f, 2.0f, n, 0.01f, "Y Offset for off hand", (short)n10, this.al, n11);
        this.ao = new FloatOption("OffZ", 0.0f, -2.0f, 2.0f, n, 0.01f, "Z Offset for off hand", (short)n10, this.al, n11);
        this.ap = new FloatOption("RotX", 0.0f, -180.0f, 180.0f, n, 1.0f, "X Rotation for off hand", (short)n10, this.al, n11);
        this.aq = new FloatOption("RotY", 0.0f, -180.0f, 180.0f, n, 1.0f, "Y Rotation for off hand", (short)n10, this.al, n11);
        this.ar = new FloatOption("RotZ", 0.0f, -180.0f, 180.0f, n, 1.0f, "Z Rotation for off hand", (short)n10, this.al, n11);
        this.as = new FloatOption("AnimRotX", 0.0f, -180.0f, 180.0f, n, 0.1f, "Animated X Rotation speed for off hand (deg/tick)", (short)n10, this.al, n11);
        this.at = new FloatOption("AnimRotY", 0.0f, -180.0f, 180.0f, n, 0.1f, "Animated Y Rotation speed for off hand (deg/tick)", (short)n10, this.al, n11);
        this.au = new FloatOption("AnimRotZ", 0.0f, -180.0f, 180.0f, n, 0.1f, "Animated Z Rotation speed for off hand (deg/tick)", (short)n10, this.al, n11);
        this.av = new FloatOption("SpinX", 0.0f, -180.0f, 180.0f, n, 1.0f, "X Spin for off hand (in-place)", (short)n10, this.al, n11);
        this.aw = new FloatOption("SpinY", 0.0f, -180.0f, 180.0f, n, 1.0f, "Y Spin for off hand (in-place)", (short)n10, this.al, n11);
        this.ax = new FloatOption("SpinZ", 0.0f, -180.0f, 180.0f, n, 1.0f, "Z Spin for off hand (in-place)", (short)n10, this.al, n11);
        this.ay = new FloatOption("AnimSpinX", 0.0f, -180.0f, 180.0f, n, 0.1f, "Animated X Spin speed for off hand (deg/tick)", (short)n10, this.al, n11);
        this.az = new FloatOption("AnimSpinY", 0.0f, -180.0f, 180.0f, n, 0.1f, "Animated Y Spin speed for off hand (deg/tick)", (short)n10, this.al, n11);
        this.aA = new FloatOption("AnimSpinZ", 0.0f, -180.0f, 180.0f, n, 0.1f, "Animated Z Spin speed for off hand (deg/tick)", (short)n10, this.al, n11);
        this.aB = new FloatOption("ScaleX", 1.0f, 0.0f, 2.0f, n, 0.01f, "X Scale for off hand", (short)n10, this.al, n11);
        this.aC = new FloatOption("ScaleY", 1.0f, 0.0f, 2.0f, n, 0.01f, "Y Scale for off hand", (short)n10, this.al, n11);
        this.aD = new FloatOption("ScaleZ", 1.0f, 0.0f, 2.0f, n, 0.01f, "Z Scale for off hand", (short)n10, this.al, n11);
        this.aE = new float[3][3];
        this.aF = new float[3][3];
        this.aG = new float[3][3];
        this.aH = new float[3][3];
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = 0;
        CallSite callSite = StringDecryptor.a("r", (long)-474428359885655311L, (long)l);
        while (n < 3) {
            CallSite callSite2;
            block4: {
                block5: {
                    int n10 = 0;
                    block2: while (n10 < 3) {
                        this.aE[n][n10] = 0.0f;
                        this.aF[n][n10] = 0.0f;
                        this.aG[n][n10] = 0.0f;
                        this.aH[n][n10] = 0.0f;
                        ++n10;
                        do {
                            callSite2 = callSite;
                            if (l < 0L) break block4;
                            if (callSite2 == false) break block5;
                            if (callSite != false) continue block2;
                        } while (l < 0L);
                    }
                    ++n;
                }
                callSite2 = callSite;
            }
            if (callSite2 != false) continue;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gr_ gr_2) {
        long l;
        long l10 = l = bb ^ 0x1291A8EA63B3L;
        long l11 = l10 ^ 0xD80FCEAC3DBL;
        long l12 = l10 ^ 0x38209DD0CE70L;
        int n = 0;
        int n10 = di_.c();
        while (true) {
            float f;
            block37: {
                float f5;
                block36: {
                    float f10;
                    float f11;
                    float f12;
                    block35: {
                        float f13;
                        block34: {
                            float f14;
                            if (n >= 3) {
                                return;
                            }
                            Object[] objectArray = new Object[3];
                            objectArray[2] = 0;
                            objectArray[1] = l12;
                            objectArray[0] = n;
                            float f15 = this.d(objectArray);
                            Object[] objectArray2 = new Object[3];
                            objectArray2[2] = 1;
                            objectArray2[1] = l12;
                            objectArray2[0] = n;
                            f13 = this.d(objectArray2);
                            Object[] objectArray3 = new Object[3];
                            objectArray3[2] = 2;
                            objectArray3[1] = l12;
                            objectArray3[0] = n;
                            f12 = this.d(objectArray3);
                            for (int i = 0; i < 3; ++i) {
                                try {
                                    this.aF[n][i] = this.aE[n][i];
                                    continue;
                                }
                                catch (MatchException matchException) {
                                    throw new RuntimeException(matchException);
                                }
                            }
                            try {
                                float f16 = f15 - 0.0f;
                                f14 = f16 == 0.0f ? 0 : (f16 > 0.0f ? 1 : -1);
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
                                if (f14 == false) break block34;
                            }
                            this.aE[n][0] = Mth.wrapDegrees(this.aE[n][0] + f15);
                        }
                        try {
                            try {
                                if (f13 == 0.0f) break block35;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            this.aE[n][1] = Mth.wrapDegrees(this.aE[n][1] + f13);
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                    }
                    try {
                        float f17 = f12 - 0.0f;
                        f11 = f17 == 0.0f ? 0 : (f17 > 0.0f ? 1 : -1);
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        if (f11 != false) {
                            this.aE[n][2] = Mth.wrapDegrees(this.aE[n][2] + f12);
                        }
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    Object[] objectArray = new Object[3];
                    objectArray[2] = 0;
                    objectArray[1] = l11;
                    objectArray[0] = n;
                    float f18 = this.c(objectArray);
                    Object[] objectArray4 = new Object[3];
                    objectArray4[2] = 1;
                    objectArray4[1] = l11;
                    objectArray4[0] = n;
                    f5 = this.c(objectArray4);
                    Object[] objectArray5 = new Object[3];
                    objectArray5[2] = 2;
                    objectArray5[1] = l11;
                    objectArray5[0] = n;
                    f = this.c(objectArray5);
                    for (int i = 0; i < 3; ++i) {
                        try {
                            this.aH[n][i] = this.aG[n][i];
                            continue;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                    }
                    try {
                        float f19 = f18 - 0.0f;
                        f10 = f19 == 0.0f ? 0 : (f19 > 0.0f ? 1 : -1);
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
                        if (f10 == false) break block36;
                    }
                    this.aG[n][0] = Mth.wrapDegrees(this.aG[n][0] + f18);
                }
                try {
                    try {
                        if (f5 == 0.0f) break block37;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    this.aG[n][1] = Mth.wrapDegrees(this.aG[n][1] + f5);
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            try {
                if (f != 0.0f) {
                    this.aG[n][2] = Mth.wrapDegrees(this.aG[n][2] + f);
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            ++n;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public float a(Object[] objectArray) {
        Object object;
        float f;
        int n;
        int n10;
        block5: {
            block6: {
                n10 = (Integer)objectArray[0];
                n = (Integer)objectArray[1];
                f = ((Float)objectArray[2]).floatValue();
                long l = (Long)objectArray[3];
                long l10 = (l = bb ^ l) ^ 0xCD58BD529ABL;
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = n;
                objectArray2[1] = l10;
                objectArray2[0] = n10;
                CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)4368576737028173031L, (long)l);
                CallSite callSite2 = StringDecryptor.a("r", (long)4522543375852057944L, (long)l);
                object = callSite;
                if (callSite2 == false) break block5;
                if (object != 0.0f) break block6;
                return 0.0f;
            }
            object = this.aF[n10][n];
        }
        CallSite callSite = object;
        float f5 = this.aE[n10][n];
        float f10 = Mth.wrapDegrees(f5 - callSite);
        return Mth.wrapDegrees((float)(callSite + f10 * f));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public float b(Object[] objectArray) {
        Object object;
        float f;
        int n;
        int n10;
        block5: {
            block6: {
                n10 = (Integer)objectArray[0];
                n = (Integer)objectArray[1];
                long l = (Long)objectArray[2];
                f = ((Float)objectArray[3]).floatValue();
                long l10 = (l = bb ^ l) ^ 0x29D33BDF50C9L;
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = n;
                objectArray2[1] = l10;
                objectArray2[0] = n10;
                CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)5395840229508850076L, (long)l);
                CallSite callSite2 = StringDecryptor.a("r", (long)5335179633031987601L, (long)l);
                object = callSite;
                if (callSite2 == false) break block5;
                if (object != 0.0f) break block6;
                return 0.0f;
            }
            object = this.aH[n10][n];
        }
        CallSite callSite = object;
        float f5 = this.aG[n10][n];
        float f10 = Mth.wrapDegrees(f5 - callSite);
        return Mth.wrapDegrees((float)(callSite + f10 * f));
    }

    /*
     * Exception decompiling
     */
    private float c(Object[] var1_1) {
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
     * Exception decompiling
     */
    private float d(Object[] var1_1) {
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

    static {
        bb = 43131936881687L;
        fb = new HashMap(13);
        x = new n5();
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

