/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Boze;
import dev.boze.client.DoubleOption;
import dev.boze.client.IntOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.hb_;
import dev.boze.client.hc_;
import dev.boze.client.rP;
import dev.boze.client.rv_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class kd_
extends Module {
    public static final kd_ x;
    public final BooleanOption y;
    private final rv_ z;
    public final DoubleOption A;
    public final rP B;
    public final DoubleOption C;
    public final DoubleOption D;
    public final DoubleOption E;
    public final DoubleOption F;
    public final BooleanOption G;
    public final DoubleOption H;
    public final rP I;
    public final DoubleOption J;
    public final DoubleOption K;
    public final DoubleOption L;
    public final BooleanOption M;
    private final IntOption N;
    public hc_ O;
    private final Timer P;
    private boolean Q;
    private float R;
    private float S;
    private float T;
    private float U;
    private static final long V;
    private static final Map Y;

    public kd_() {
        long l;
        long l10 = l = V ^ 0x133BB57464DCL;
        long l11 = l10 ^ 0x15DC851B89C7L;
        long l12 = l10 ^ 0x265C6C914294L;
        long l13 = l10 ^ 0x1556D1F17D78L;
        long l14 = l10 ^ 0x5799A72852D7L;
        super("GhostRotations", "Ghost rotations", ModuleCategory.Legit, l14);
        this.y = new BooleanOption("Silent", true, "Silent rotation");
        this.z = new rv_("BackAimSpeed", new double[]{2.0, 4.0}, 0.1, 10.0, 0.1, "Aim speed to rotate back (for silent rotations)");
        this.A = new DoubleOption("PointScale", 0.1, 0.01, 1.0, 0.01, "Aim point scaling");
        this.B = new rP("Tracking", "Tracking options");
        this.C = new DoubleOption("TrackStrength", 0.4, 0.0, 1.0, 0.01, "Tracking strength", l13, this.B);
        this.D = new DoubleOption("Offset", 0.5, 0.0, 1.0, 0.01, "Tracking offset", l13, this.B);
        this.E = new DoubleOption("Deviation", 2.0, 0.0, 2.0, 0.1, "Tracking deviation from straight line", l13, this.B);
        this.F = new DoubleOption("Lag", 0.5, 0.0, 1.0, 0.01, "Tracking lag", l13, this.B);
        this.G = new BooleanOption("AccuracyGradient", false, l11, "Tracking accuracy gradient based on distance", (Option)this.B);
        this.H = new DoubleOption("VerticalFactor", 0.2, 0.0, 1.0, 0.01, "Vertical distance scale factor for accuracy gradient", this.G::a, this.B, l12);
        this.I = new rP("Noise", "Noise options");
        this.J = new DoubleOption("Horizontal", 0.5, 0.0, 1.0, 0.01, "Horizontal noise", l13, this.I);
        this.K = new DoubleOption("Vertical", 0.5, 0.0, 1.0, 0.01, "Vertical noise", l13, this.I);
        this.L = new DoubleOption("VDeviation", 0.2, 0.0, 1.0, 0.01, "Vertical noise caused deviation from eyes", l13, this.I);
        this.M = new BooleanOption("DistanceScale", false, l11, "Scale noise with distance", (Option)this.I);
        this.N = new IntOption("Timeout", 20, 5, 50, 1, "Timeout for rotations  - if ghost rotating fails, set client-side rotation");
        this.O = null;
        this.P = new Timer();
        Boze.d.subscribe(this);
        this.b = false;
        this.h(new Object[0]);
    }

    @Override
    public boolean m(Object[] objectArray) {
        return false;
    }

    @Override
    public boolean n(Object[] objectArray) {
        ((Boolean)objectArray[0]).booleanValue();
        ((Long)objectArray[1]).longValue();
        this.b = false;
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block43: {
            block48: {
                block45: {
                    long l;
                    block47: {
                        block46: {
                            kd_ kd_2;
                            long l10;
                            block44: {
                                long l11 = (Long)objectArray[0];
                                long l12 = l11 = V ^ l11;
                                long l13 = l12 ^ 0x64293D2D490BL;
                                l = l12 ^ 0x1F1A63E4FC7DL;
                                l10 = l12 ^ 0xD661ED71FB6L;
                                CallSite callSite = StringDecryptor.a("r", (long)5512268937463238756L, (long)l11);
                                try {
                                    if (kd_.l.player == null) break block43;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (kd_.l.gameMode == null || kd_.l.gui.screen() != null) break block43;
                                hb_ hb_2 = hb_.a(new Object[]{new hc_(kd_.l.player)});
                                Boze.d.post(hb_2);
                                try {
                                    if (!hb_2.a(new Object[0])) break block44;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                this.O = hb_2.a(new Object[0]);
                                this.P.a(new Object[0]);
                                kd_ kd_3 = this;
                                if (kd_3.y.a().booleanValue()) {
                                    Object[] objectArray2 = new Object[1];
                                    objectArray2[0] = l13;
                                    this.c(objectArray2);
                                }
                                break block48;
                            }
                            try {
                                kd_2 = this;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (kd_2.O == null) break block45;
                            kd_ kd_4 = this;
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = (double)(this.N.a(new Object[0]) * 100);
                            objectArray3[0] = l10;
                            if (kd_4.P.a(objectArray3)) break block46;
                            kd_ kd_5 = this;
                            if (kd_5.y.a().booleanValue()) break block47;
                        }
                        this.O.a(new Object[]{kd_.l.player});
                        kd_.l.player.yBob = this.O.a(new Object[0]);
                        kd_.l.player.yBobO = this.O.a(new Object[0]);
                        kd_.l.player.yRotO = this.O.a(new Object[0]);
                        this.O = null;
                        return;
                    }
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = new hc_(this.T, this.U);
                    objectArray4[0] = l;
                    this.b(objectArray4);
                    break block48;
                }
                this.d(new Object[0]);
            }
            try {
                if (this.O == null) break block43;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            this.O.a(new Object[]{kd_.l.player});
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        hc_ hc_2 = (hc_)objectArray[1];
        long l10 = l = V ^ l;
        long l11 = l10 ^ 0x4F4F467BE392L;
        long l12 = l10 ^ 0x1F1D936CF532L;
        CallSite callSite = StringDecryptor.a("r", (long)5171732280035089374L, (long)l);
        if (this.O == null) {
            return;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = this.z.a();
        objectArray2[1] = l11;
        objectArray2[0] = hc_2;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l12;
        hc_ hc_3 = this.O.e(objectArray2).b(objectArray3);
        if (!this.O.equals(hc_3)) {
            this.O = hc_3;
            return;
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l12;
        hc_ hc_4 = hc_2.b(objectArray4);
        this.O = null;
        try {
            if (kd_.l.player == null) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        hc_4.a(new Object[]{kd_.l.player});
        kd_.l.player.yBob = hc_4.a(new Object[0]);
        kd_.l.player.yBobO = hc_4.a(new Object[0]);
        kd_.l.player.yRotO = hc_4.a(new Object[0]);
        this.d(new Object[0]);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void c(Object[] objectArray) {
        block5: {
            kd_ kd_2;
            block6: {
                long l = (Long)objectArray[0];
                l = V ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)-958189023977787736L, (long)l);
                kd_2 = this;
                if (callSite != null) break block5;
                if (!kd_2.Q) break block6;
                return;
            }
            this.T = this.R = kd_.l.player.getYRot();
            this.U = this.S = kd_.l.player.getXRot();
            kd_2 = this;
        }
        kd_2.Q = true;
    }

    public void d(Object[] objectArray) {
        this.Q = false;
    }

    public void e(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        this.R = this.T;
        this.S = this.U;
        this.T += (float)d;
        this.U += (float)d9;
        this.U = Mth.clamp(this.U, -90.0f, 90.0f);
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
    // removed duplicate method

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
        V = 56509973657543L;
        Y = new HashMap(13);
        x = new kd_();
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

