/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.dn_;
import dev.boze.client.nL;
import dev.boze.client.p__;
import dev.boze.client.qx_;
import dev.boze.client.rP;
import dev.boze.client.rt_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;

public class nM
extends Module {
    public static final nM x;
    public final BooleanOption y;
    private final rP z;
    public final DoubleOption A;
    public final DoubleOption B;
    public final IntOption C;
    public final IntOption D;
    public final BooleanOption E;
    public final BooleanOption F;
    public final BooleanOption G;
    public final BooleanOption H;
    private final rP I;
    public final rt_ J;
    public final rt_ K;
    public final rt_ L;
    public final BooleanOption M;
    public final BooleanOption N;
    public final DoubleOption O;
    public final IntOption P;
    public final ModeOption Q;
    public final FloatOption R;
    private final rP S;
    public final IntOption T;
    public final rt_ U;
    public final rt_ V;
    public final BooleanOption W;
    public final rt_ X;
    public final rt_ Y;
    public final BooleanOption Z;
    public final BooleanOption aa;
    public final rt_ ab;
    public final BooleanOption ac;
    public final rt_ ad;
    public final IntOption ae;
    public final ModeOption af;
    public final FloatOption ag;
    public final IntOption ah;
    public final FloatOption ai;
    public final ModeOption aj;
    public final BooleanOption ak;
    public final FloatOption al;
    public final FloatOption am;
    public final FloatOption an;
    public final BooleanOption ao;
    private static final long bb;
    private static final Map fb;

    public nM() {
        long l;
        long l10 = l = bb ^ 0x3430873A5932L;
        long l11 = l10 ^ 0x1EF35CE95A1FL;
        long l12 = l10 ^ 0x705C8608E7BL;
        long l13 = l10 ^ 0x7758AA801E7CL;
        long l14 = l10 ^ 0x7CF3C5CC0577L;
        int n = (int)(l14 >>> 32);
        int n10 = (int)(l14 << 32 >>> 48);
        int n11 = (int)(l14 << 48 >>> 48);
        long l15 = l10 ^ 0x5E39ECC4D93CL;
        long l16 = l10 ^ 0x3A20DFAA9F80L;
        long l17 = l10 ^ 0x24E7A6CD472DL;
        long l18 = l10 ^ 0x5EB3B82E2D83L;
        long l19 = l10 ^ 0x6A4ED7FAEED9L;
        long l20 = l10 ^ 0x374E16090321L;
        int n12 = (int)(l20 >>> 32);
        int n13 = (int)(l20 << 32 >>> 48);
        int n14 = (int)(l20 << 48 >>> 48);
        super("HUD", "Boze HUD", ModuleCategory.Client, l17, p__.Visuals);
        this.y = new BooleanOption("Render", true, "Render the HUD");
        this.z = new rP("Layout", "HUD layout settings");
        this.A = new DoubleOption("Scale", 1.0, 0.25, 2.25, 0.05, "Global HUD Scale", l18, this.z);
        this.B = new DoubleOption("Margin", 0.005, 0.0, 0.1, 0.001, "Margin between HUD and screen edge\nAs a percentage of screen width/height\n", l18, this.z);
        this.C = new IntOption(n12, (short)n13, "HPadding", 2, (char)n14, 0, 5, 1, "Horizontal Padding", this.z);
        this.D = new IntOption(n12, (short)n13, "VPadding", 1, (char)n14, 0, 5, 1, "Vertical Padding", this.z);
        this.E = new BooleanOption("ChatOffset", true, l15, "Offset HUD modules when typing in chat", (Option)this.z);
        this.F = new BooleanOption("ToastOffset", true, l15, "Offset HUD modules when toasts pop up", (Option)this.z);
        this.G = new BooleanOption("EffectsOffset", true, l15, "Offset HUD modules when you have status effects", (Option)this.z);
        this.H = new BooleanOption("Overlap", false, l15, "Allow HUD modules to overlap", (Option)this.z);
        this.I = new rP("Theme", "Global HUD theme settings\nEach HUD element has an option to use a custom theme\n");
        this.J = new rt_(l11, "AccentText", qx_.j, "Text color", (Option)this.I);
        this.K = new rt_(l11, "PrimaryText", qx_.a, "Text color", (Option)this.I);
        this.L = new rt_(l11, "SecondaryText", qx_.O, "Text color", (Option)this.I);
        this.M = new BooleanOption("Shadow", false, l15, "Text shadow", (Option)this.I);
        this.N = new BooleanOption("FlipOrder", false, l15, "Flip prefix and suffix order", (Option)this.I);
        this.O = new DoubleOption("LineSpacing", 1.5, 0.0, 3.0, 0.05, "Spacing between lines\nFor multi-line HUD elements\n", l18, this.I);
        this.P = new IntOption("TextBloom", 0, 0, 6, 1, "Text bloom blur passes (0 = disabled)");
        this.Q = new ModeOption(l16, "Original", di_.Keep, "How to handle original text with bloom\n - Off: Only bloom, no original\n - Keep: Original text + glow only outside text\n - Add: Original text + glow everywhere (brighter)\n", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x5C314F96A709L;
                    int n = di_.c();
                    try {
                        bl = this.P.a(new Object[0]).intValue();
                        if (n == 0) break block2;
                        if (bl <= false) break block3;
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
        }, this.P);
        this.R = new FloatOption("Opacity", 1.0f, 0.0f, 2.0f, 0.05f, "Bloom opacity/intensity scale", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x135549C9ED17L;
                    int n = di_.b();
                    try {
                        bl = this.P.a(new Object[0]).intValue();
                        if (n != 0) break block2;
                        if (bl <= false) break block3;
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
        }, l13, this.P);
        this.S = new rP("Graph", "Global HUD graph theme settings\nEach HUD graph has an option to use a custom theme\n");
        this.T = new IntOption(n12, (short)n13, "Length", 100, (char)n14, 10, 1200, 1, "Length of the line", this.S);
        this.U = new rt_(l11, "LineTop", qx_.a, "Line top color", (Option)this.S);
        this.V = new rt_(l11, "LineBottom", qx_.a, "Line bottom color", (Option)this.S);
        this.W = new BooleanOption("Minimalistic", false, l15, "No text, just draw the line", (Option)this.S);
        this.X = new rt_(l12, "Header", qx_.a, "Header color", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x488C94B16D63L;
                    int n = di_.b();
                    try {
                        bl = this.W.a();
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
        }, this.S);
        this.Y = new rt_(l12, "Values", qx_.a, "Values color", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x234B25AF25A9L;
                    int n = di_.c();
                    try {
                        bl = this.W.a();
                        if (n == 0) break block2;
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
        }, this.S);
        this.Z = new BooleanOption("Shadow", false, "Text shadow", l19, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x718BC15D2DEDL;
                    int n = di_.c();
                    try {
                        bl = this.W.a();
                        if (n == 0) break block2;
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
        }, this.S);
        this.aa = new BooleanOption("DoBackground", true, "Draw background for HUD");
        this.ab = new rt_("Background", qx_.P, "Background color", this.aa::a);
        this.ac = new BooleanOption("Outline", false, "Outline", this.aa::a);
        this.ad = new rt_(l11, "Color", qx_.j, "Outline color", (Option)this.ac);
        this.ae = new IntOption(n12, (short)n13, "Radius", 3, (char)n14, 0, 15, 1, "Outline radius", this.ac);
        this.af = new ModeOption(l16, "Quality", dn_.Medium, "Outline quality", () -> {
            int n;
            long l = bb ^ 0x3CC8DFC27802L;
            int n10 = di_.b();
            try {
                n = this.ae.a(new Object[0]);
                if (n10 != 0) return n != 0;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (n <= 3) return 0 != 0;
            return 1 != 0;
        }, this.ac);
        this.ag = new FloatOption("Glow", 0.0f, 0.0f, 0.5f, n, 0.01f, "Glow intensity\nSet to 0 to disable glow\n", (short)n10, this.ac, n11);
        this.ah = new IntOption(n12, (short)n13, "Bloom", 0, (char)n14, 0, 5, 1, "Bloom passes\nSet to 0 to disable bloom\n", this.ac);
        this.ai = new FloatOption("Spread", 1.0f, 0.1f, 10.0f, 0.1f, "Bloom spread factor", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x29DB8155617CL;
                    int n = di_.c();
                    try {
                        bl = this.ah.a(new Object[0]).intValue();
                        if (n == 0) break block2;
                        if (bl <= false) break block3;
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
        }, l13, this.ac);
        this.aj = new ModeOption(l16, "Original", di_.Keep, "How to handle original outline with bloom\n - Off: Only bloom, no original\n - Keep: Original outline + glow only outside outline\n - Add: Original outline + glow everywhere (brighter)\n", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x7405D6498C86L;
                    int n = di_.b();
                    try {
                        bl = this.ah.a(new Object[0]).intValue();
                        if (n != 0) break block2;
                        if (bl <= false) break block3;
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
        }, this.ac);
        this.ak = new BooleanOption("Parallax", false, "HUD parallax effect\nHUD elements lag behind camera rotation and overshoot when stopping\n");
        this.al = new FloatOption("Intensity", 0.5f, 0.1f, 2.0f, n, 0.05f, "How many pixels of offset per degree of rotation\nHigher = more dramatic parallax\n", (short)n10, this.ak, n11);
        this.am = new FloatOption("Smoothing", 0.25f, 0.01f, 0.5f, n, 0.01f, "Spring damping ratio\nLower = more floaty/laggy, higher = snappier\n", (short)n10, this.ak, n11);
        this.an = new FloatOption("Overshoot", 1.5f, 0.0f, 3.0f, n, 0.05f, "Spring frequency multiplier\nHigher = bouncier overshoot when rotation stops\nAt 1.0 = critically damped (minimal overshoot)\n", (short)n10, this.ak, n11);
        this.ao = new BooleanOption("Pitch", true, l15, "Include pitch (vertical) in parallax, or yaw-only", (Option)this.ak);
        Object[] objectArray = new Object[2];
        objectArray[1] = 259;
        objectArray[0] = true;
        this.i.b(objectArray);
        this.ab.o = true;
        this.ad.o = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean n(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l ^ 0L;
        CallSite callSite = StringDecryptor.a("r", (long)330522485002211085L, (long)l);
        boolean bl2 = bl;
        if (callSite == false) return bl2;
        try {
            if (!bl2) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Minecraft minecraft = nM.l;
        if (minecraft.player == null) return false;
        if (nM.l.gui.screen() == null) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l10;
            objectArray2[0] = true;
            StringDecryptor.a("\u00fd", (Object)nL.x, (Object)objectArray2, (long)348449876953756973L, (long)l);
        }
        wo.j.k = true;
        return false;
    }

    static {
        bb = 105051065850578L;
        fb = new HashMap(13);
        x = new nM();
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

