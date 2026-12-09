/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.BozeInstance;
import dev.boze.api.addon.Addon;
import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dc_;
import dev.boze.client.dd_;
import dev.boze.client.de_;
import dev.boze.client.df_;
import dev.boze.client.dg_;
import dev.boze.client.dh_;
import dev.boze.client.di_;
import dev.boze.client.dn_;
import dev.boze.client.h__;
import dev.boze.client.p__;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.rP;
import dev.boze.client.rt_;
import dev.boze.client.tl_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class nL
extends Module {
    public static final nL x;
    private final rt_ y;
    private final rt_ z;
    private final rt_ A;
    private final rt_ B;
    private final rt_ C;
    private final rP D;
    private final rt_ E;
    private final rt_ F;
    private final rt_ G;
    private final rt_ H;
    private final BooleanOption I;
    public final DoubleOption J;
    public final DoubleOption K;
    private final rt_ L;
    private final rt_ M;
    private final rt_ N;
    private final BooleanOption O;
    public final rt_ P;
    public final IntOption Q;
    public final ModeOption R;
    public final FloatOption S;
    public final IntOption T;
    public final FloatOption U;
    private final ModeOption V;
    private final BooleanOption W;
    private final BooleanOption X;
    private final BooleanOption Y;
    private final BooleanOption Z;
    private final BooleanOption aa;
    private final BooleanOption ab;
    private final rP ac;
    private final IntOption ad;
    private final ModeOption ae;
    private final ModeOption af;
    private final ModeOption ag;
    private final BooleanOption ah;
    private final rt_ ai;
    private final rP aj;
    private final IntOption ak;
    private final DoubleOption al;
    private final IntOption am;
    private final IntOption an;
    private final rP ao;
    private final IntOption ap;
    private final ModeOption aq;
    private final ModeOption ar;
    private final BooleanOption as;
    private final rt_ at;
    private final rt_ au;
    private final rP av;
    private final BooleanOption aw;
    private final IntOption ax;
    private final rP ay;
    private final IntOption az;
    private final BooleanOption aA;
    private final rt_ aB;
    private final BooleanOption aC;
    private final DoubleOption aD;
    public final BooleanOption aE;
    public final IntOption aF;
    public final rt_ aG;
    public final rP aH;
    public final IntOption aI;
    public final FloatOption aJ;
    public final BooleanOption aK;
    public final BooleanOption aL;
    public final BooleanOption aM;
    public final BooleanOption aN;
    public final BooleanOption aO;
    public final BooleanOption aP;
    public final BooleanOption aQ;
    public final BooleanOption aR;
    private final rP aS;
    public final BooleanOption aT;
    public final BooleanOption aU;
    public final ModeOption aV;
    public final IntOption aW;
    public final DoubleOption aX;
    public final IntOption aY;
    public final IntOption aZ;
    public final ModeOption a0;
    public final BooleanOption a1;
    private static final long bb;
    private static final Map fb;

    public nL() {
        long l;
        long l10 = l = bb ^ 0x3C5D6FE2FFE4L;
        long l11 = l10 ^ 0x118361097E45L;
        long l12 = l10 ^ 0x61DE03E9EE42L;
        long l13 = l10 ^ 0x6A756CA5F549L;
        int n = (int)(l13 >>> 32);
        int n10 = (int)(l13 << 32 >>> 48);
        int n11 = (int)(l13 << 48 >>> 48);
        long l14 = l10 ^ 0x48BF45AD2902L;
        long l15 = l10 ^ 0x2CA676C36FBEL;
        long l16 = l10 ^ 0x4E696BF4D27DL;
        long l17 = l10 ^ 0x48351147DDBDL;
        long l18 = l10 ^ 0x875F580AA21L;
        long l19 = l10 ^ 0x5770732539F6L;
        long l20 = l10 ^ 0x572F351545F1L;
        long l21 = l10 ^ 0x384B48A4673DL;
        long l22 = l10 ^ 0x7B3FAC27E251L;
        long l23 = l10 ^ 0x32610FA4B713L;
        long l24 = l10 ^ 0x7CC87E931EE7L;
        long l25 = l10 ^ 0x21C8BF60F31FL;
        int n12 = (int)(l25 >>> 32);
        int n13 = (int)(l25 << 32 >>> 48);
        int n14 = (int)(l25 << 48 >>> 48);
        super("Gui", "Boze Gui", ModuleCategory.Client, l23, p__.Visuals);
        this.y = new rt_("Accent", qx_.j, "Accent color");
        this.z = new rt_("Primary", qx_.H, "Primary color");
        this.A = new rt_("Secondary", qx_.I, "Secondary color");
        this.B = new rt_("Background", qx_.J, "Background color");
        this.C = new rt_("Fill", qx_.K, "Fill color\nFull-screen background\nWon't show in HUD Editor\n");
        this.D = new rP("Text", "Text colors and shadow");
        this.E = new rt_(l18, "Color", qx_.a, "Text color", (Option)this.D);
        this.F = new rt_(l18, "SubColor", qx_.L, "Sub-text color", (Option)this.D);
        this.G = new rt_(l18, "AccentColor", qx_.a, "Accent text color", (Option)this.D);
        this.H = new rt_(l18, "AccentSubColor", qx_.M, "Accent sub-text color", (Option)this.D);
        this.I = new BooleanOption("Shadow", false, l14, "Text shadow", (Option)this.D);
        this.J = new DoubleOption("BrightFactor", 0.7, 0.05, 0.95, 0.05, "Factor for brightening colors");
        this.K = new DoubleOption("DarkenFactor", 0.4, 0.05, 0.95, 0.05, "Factor for darkening colors");
        Object[] objectArray = new Object[2];
        objectArray[1] = l19;
        objectArray[0] = (double)this.K.a(new Object[0]);
        this.L = new rt_("AccentDark", this.y.a(new Object[0]).c(objectArray), "Accent color (darkened)", () -> false);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l16;
        objectArray2[0] = (double)this.J.a(new Object[0]);
        this.M = new rt_("AccentBright", this.y.a(new Object[0]).b(objectArray2), "Accent color (brightened)", () -> false);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l16;
        objectArray3[0] = (double)this.J.a(new Object[0]);
        this.N = new rt_("SecondaryBright", this.A.a(new Object[0]).b(objectArray3), "Secondary color (brightened)", () -> false);
        this.O = new BooleanOption("Outline", true, "Outline");
        this.P = new rt_(l18, "Color", qx_.j, "Outline color", (Option)this.O);
        this.Q = new IntOption(n12, (short)n13, "Radius", 1, (char)n14, 0, 15, 1, "Outline radius", this.O);
        this.R = new ModeOption(l15, "Quality", dn_.Low, "Outline quality\nLow works fine for Gui\nSince it's just rectangles\n", () -> {
            int n;
            long l = bb ^ 0x59A7C6015A2DL;
            int n10 = di_.b();
            try {
                n = this.Q.a(new Object[0]);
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
        }, this.O);
        this.S = new FloatOption("Glow", 0.0f, 0.0f, 0.5f, n, 0.01f, "Glow intensity\nSet to 0 to disable glow\n", (short)n10, this.O, n11);
        this.T = new IntOption(n12, (short)n13, "Bloom", 0, (char)n14, 0, 5, 1, "Bloom passes\nSet to 0 to disable bloom\n", this.O);
        this.U = new FloatOption("Spread", 1.0f, 1.0f, 5.0f, 0.01f, "Spread of bloom", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x1ED3CFCD93F0L;
                    int n = di_.c();
                    try {
                        bl = this.T.a(new Object[0]).intValue();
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
        }, l12, this.O);
        this.V = new ModeOption("ModuleOption", df_.Icons, "Option to show on module elements");
        this.W = new BooleanOption("HoverOnly", true, l14, "Only show option when hovering over module", (Option)this.V);
        this.X = new BooleanOption("ShowBinds", true, "Show binds on modules when not hovering", l24, () -> {
            nL nL2;
            block7: {
                long l = bb ^ 0x3990B58E1710L;
                int n = di_.c();
                try {
                    nL2 = this;
                    if (n == 0) break block7;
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
                    if (nL2.W.a() == false) return false;
                }
                nL2 = this;
            }
            try {
                if (nL2.V.a() != df_.Icons) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, this.V);
        this.Y = new BooleanOption("PowerButton", true, "Show power button icon", l24, () -> {
            boolean bl;
            long l = bb ^ 0xD60C4D27B93L;
            try {
                bl = this.V.a() == df_.Icons;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.V);
        this.Z = new BooleanOption("TuneButton", true, "Show tune button icon", l24, () -> {
            boolean bl;
            long l = bb ^ 0x587CFE0C75E2L;
            try {
                bl = this.V.a() == df_.Icons;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.V);
        this.aa = new BooleanOption("PresetsButton", true, "Show presets button icon", l24, () -> {
            boolean bl;
            long l = bb ^ 0x69BBA761F611L;
            try {
                bl = this.V.a() == df_.Icons;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.V);
        this.ab = new BooleanOption("ExpandButton", true, "Show expand button icon", l24, () -> {
            boolean bl;
            long l = bb ^ 0x546CB8349367L;
            try {
                bl = this.V.a() == df_.Icons;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.V);
        this.ac = new rP("Header", "Header elements' settings");
        this.ad = new IntOption(n12, (short)n13, "Height", 12, (char)n14, 10, 20, 1, "Header height", this.ac);
        this.ae = new ModeOption("Align", dc_.Left, "Header alignment", l21, (Option)this.ac);
        this.af = new ModeOption("Style", dg_.Normal, "Header style", l21, (Option)this.ac);
        this.ag = new ModeOption("Mode", dd_.Text, "Header mode", l21, (Option)this.ac);
        this.ah = new BooleanOption("CustomColor", false, l14, "Custom color for header", (Option)this.ac);
        this.ai = new rt_(l11, "Color", qx_.j, "Color for header", this.ah::a, this.ac);
        this.aj = new rP("ModuleList", "Module list elements' settings");
        this.ak = new IntOption(n12, (short)n13, "Width", 120, (char)n14, 80, 200, 5, "Module list width", this.aj);
        this.al = new DoubleOption("Spacing", 0.25, 0.0, 1.0, 0.05, "Spacing between module lists\nAs a fraction of width\nYou need to re-open the gui for changes to take effect\n", l17, this.aj);
        this.am = new IntOption(n12, (short)n13, "Indentation", 2, (char)n14, 0, 10, 1, "Module indentation", this.aj);
        this.an = new IntOption(n12, (short)n13, "Separation", 1, (char)n14, 0, 10, 1, "Module separation", this.aj);
        this.ao = new rP("Module", "Module elements' settings");
        this.ap = new IntOption(n12, (short)n13, "Height", 12, (char)n14, 0, 20, 1, "Module height", this.ao);
        this.aq = new ModeOption("Align", dc_.Left, "Module alignment", l21, (Option)this.ao);
        this.ar = new ModeOption("Style", dg_.Normal, "Module style", l21, (Option)this.ao);
        this.as = new BooleanOption("CustomColors", false, l14, "Custom colors for modules", (Option)this.ao);
        this.at = new rt_(l11, "OffColor", qx_.H, "Color for disabled modules", this.as::a, this.ao);
        this.au = new rt_(l11, "OnColor", qx_.j, "Color for enabled modules", this.as::a, this.ao);
        this.av = new rP("Settings", "Settings elements' settings");
        this.aw = new BooleanOption("SideBar", true, l14, "Show sidebar for settings", (Option)this.av);
        this.ax = new IntOption(n12, (short)n13, "SettingHeight", 14, (char)n14, 6, 20, 1, "Setting height", this.av);
        this.ay = new rP("Footer", "Footer elements' settings");
        this.az = new IntOption(n12, (short)n13, "Height", 0, (char)n14, 0, 20, 1, "Footer height", this.ay);
        this.aA = new BooleanOption("CustomColor", false, l14, "Custom color for footer", (Option)this.ay);
        this.aB = new rt_(l11, "Color", qx_.j, "Color for footer", this.aA::a, this.ay);
        this.aC = new BooleanOption("RoundedCorners", false, "Rounded corners", () -> false);
        this.aD = new DoubleOption("Scale", 0.8, 0.1, 2.0, 0.1, "Scale factor for the ClickGUI\nYou need to re-open the gui for changes to take effect");
        this.aE = new BooleanOption("Descriptions", true, "Draws descriptions for settings and modules");
        this.aF = new IntOption(n12, (short)n13, "Delay", 0, (char)n14, 0, 10, 1, "Delay for showing description upon hovering", this.aE);
        this.aG = new rt_(l18, "DescriptionColor", qx_.N, "Color for descriptions", (Option)this.aE);
        this.aH = new rP("OpacityMods", "Modifications to Gui opacity");
        this.aI = new IntOption(n12, (short)n13, "ToggleAnim", 80, (char)n14, 0, 1000, 10, "Opening/closing animation time (ms)\nSet to 0 to disable\n", this.aH);
        this.aJ = new FloatOption("Dim", 0.0f, 0.0f, 0.5f, n, 0.05f, "Dim opacity of other modules by this amount\nWhen hovering over an expanded module\n", (short)n10, this.aH, n11);
        this.aK = new BooleanOption("ParentDim", false, l14, "Apply dim to around expanded parents as well", (Option)this.aH);
        this.aL = new BooleanOption("SaveScroll", true, "Save scroll to config, so it doesn't reset when you re-open gui");
        this.aM = new BooleanOption("SaveExtend", false, "Save module setting extended state to config");
        this.aN = new BooleanOption("RenderHud", false, "Render Boze HUD when the GUI is open");
        this.aO = new BooleanOption("OpenInScreens", false, "Allow the keybind to open the ClickGUI\nfrom the main menu and other screens\n");
        this.aP = new BooleanOption("SearchBar", true, "Search bar for modules");
        this.aQ = new BooleanOption("AnyKeySearch", false, l14, "Start searching with any key, disables invmove in gui", (Option)this.aP);
        this.aR = new BooleanOption("DoubleEsc", true, l14, "Press escape once to stop searching\nPress escape twice to close the gui\n", (Option)this.aP);
        this.aS = new rP("Advanced", "Advanced settings for the ClickGUI");
        this.aT = new BooleanOption("SingleModule", false, l14, "Hides all other modules when displaying settings for a module", (Option)this.aS);
        this.aU = new BooleanOption("DoubleEsc", false, "Press escape once to close the current module\nPress escape twice to close the entire gui\n", l24, this.aT::a, this.aS);
        this.aV = new ModeOption("Height", de_.Relative, "Max height mode for category elements", l21, (Option)this.aS);
        this.aW = new IntOption("HeightPx", 400, 100, 800, 5, "Max height for category elements", () -> {
            boolean bl;
            long l = bb ^ 0x53FF0A7B66A6L;
            try {
                bl = this.aV.a() == de_.Absolute;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.aS, l20);
        this.aX = new DoubleOption("HeightPct", 0.9, 0.1, 1.0, 0.01, "Max height relative to screen height for category elements", () -> {
            boolean bl;
            long l = bb ^ 0x5426AE29BB50L;
            try {
                bl = this.aV.a() == de_.Relative;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.aS, l22);
        this.aY = new IntOption(n12, (short)n13, "ScrollSpeed", 10, (char)n14, -20, 20, 1, "Scroll speed in category elements", this.aS);
        this.aZ = new IntOption(n12, (short)n13, "AnimTime", 150, (char)n14, 0, 1000, 10, "Opening/closing animation time (ms) for category elements", this.aS);
        this.a0 = new ModeOption("Toggles", dh_.Switch, "Render mode for toggle elements", l21, (Option)this.aS);
        this.a1 = new BooleanOption("ModeBox", false, l14, "Draws a box around the mode selector", (Option)this.aS);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = 344;
        objectArray4[0] = true;
        this.i.b(objectArray4);
        this.y.o = true;
        this.z.o = true;
        this.A.o = true;
        this.B.o = true;
        this.C.o = true;
        this.E.o = true;
        this.F.o = true;
        this.G.o = true;
        this.H.o = true;
        this.aG.o = true;
        this.P.o = true;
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
        boolean bl3 = nL.l.gui.screen() instanceof wo;
        if (bl3) return false;
        wo.j.a = h__.Normal;
        wo.j.k = false;
        nL.l.gui.setScreen(wo.j);
        return false;
    }

    public static qv_ a(Object[] objectArray) {
        return nL.x.A.a(new Object[0]);
    }

    public static qv_ b(Object[] objectArray) {
        return nL.x.E.a(new Object[0]);
    }

    public static qv_ c(Object[] objectArray) {
        return nL.x.y.a(new Object[0]);
    }

    // removed duplicate method

    // removed duplicate method

    public static qv_ d(Object[] objectArray) {
        return nL.x.L.a(new Object[0]);
    }

    public static qv_ e(Object[] objectArray) {
        return nL.x.L.a(new Object[0]);
    }

    public static qv_ f(Object[] objectArray) {
        return nL.x.N.a(new Object[0]);
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    public static qv_ g(Object[] objectArray) {
        return nL.x.P.a(new Object[0]);
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    public static qv_ h(Object[] objectArray) {
        return nL.x.ai.a(new Object[0]);
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    public static qv_ i(Object[] objectArray) {
        return nL.x.B.a(new Object[0]);
    }

    public static qv_ j(Object[] objectArray) {
        return nL.x.C.a(new Object[0]);
    }

    // removed duplicate method

    // removed duplicate method

    public static qv_ k(Object[] objectArray) {
        return nL.x.aB.a(new Object[0]);
    }

    public static qv_ l(Object[] objectArray) {
        return nL.x.G.a(new Object[0]);
    }

    public static qv_ m(Object[] objectArray) {
        return nL.x.H.a(new Object[0]);
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    public static qv_ o(Object[] objectArray) {
        return nL.x.F.a(new Object[0]);
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static qv_ p(Object[] objectArray) {
        nL nL2;
        block5: {
            long l = (Long)objectArray[0];
            l = bb ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-5275362327777460911L, (long)l);
            nL2 = x;
            if (callSite == false) return nL2.z.a(new Object[0]);
            if (!nL2.as.a().booleanValue()) break block5;
            return nL.x.at.a(new Object[0]);
        }
        nL2 = x;
        return nL2.z.a(new Object[0]);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static qv_ q(Object[] objectArray) {
        nL nL2;
        block5: {
            long l = (Long)objectArray[0];
            l = bb ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)4392127029174231215L, (long)l);
            nL2 = x;
            if (callSite != false) return nL2.y.a(new Object[0]);
            if (!nL2.as.a().booleanValue()) break block5;
            return nL.x.au.a(new Object[0]);
        }
        nL2 = x;
        return nL2.y.a(new Object[0]);
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    public static boolean v(Object[] objectArray) {
        return nL.x.aR.a();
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

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        bb = 71882095709242L;
        long l = bb ^ 0x4C73F024C24FL;
        fb = new HashMap(13);
        nL.b((int)0);
        x = new nL();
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

