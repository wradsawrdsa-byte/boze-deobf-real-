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
import dev.boze.client.dR;
import dev.boze.client.di_;
import dev.boze.client.dn_;
import dev.boze.client.dv_;
import dev.boze.client.gD;
import dev.boze.client.gv_;
import dev.boze.client.gx_;
import dev.boze.client.mW;
import dev.boze.client.qt_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.rP;
import dev.boze.client.r__;
import dev.boze.client.rt_;
import dev.boze.client.sQ;
import dev.boze.client.sR;
import dev.boze.client.s__;
import dev.boze.client.t__;
import dev.boze.client.uW;
import dev.boze.client.un_;
import dev.boze.client.uq_;
import dev.boze.client.wu;
import dev.boze.client.ww;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.player.Player;

public class lb_
extends Module {
    public static final lb_ x;
    public final BooleanOption y;
    public final ModeOption z;
    public final ModeOption A;
    public final rt_ B;
    public final rt_ C;
    public final BooleanOption D;
    public final IntOption E;
    public final FloatOption F;
    public final FloatOption G;
    public final FloatOption H;
    public final DoubleOption I;
    public final IntOption J;
    public final IntOption K;
    public final BooleanOption L;
    public final rt_ M;
    public final BooleanOption N;
    public final rt_ O;
    public final IntOption P;
    public final FloatOption Q;
    public final IntOption R;
    public final ModeOption S;
    public final FloatOption T;
    public final BooleanOption U;
    public final BooleanOption V;
    public final rt_ W;
    public final IntOption X;
    public final ModeOption Y;
    public final FloatOption Z;
    public final IntOption aa;
    public final FloatOption ab;
    public final BooleanOption ac;
    public final BooleanOption ad;
    public final BooleanOption ae;
    public final rP af;
    public final BooleanOption ag;
    public final BooleanOption ah;
    private final BooleanOption ai;
    private final BooleanOption aj;
    private final BooleanOption ak;
    private final BooleanOption al;
    private final BooleanOption am;
    public final BooleanOption an;
    private static final long bb;
    private static final Map fb;

    private lb_() {
        long l;
        long l10 = l = bb ^ 0x1F7080BC0658L;
        long l11 = l10 ^ 0x7D8878E2B63BL;
        long l12 = l10 ^ 0x4D1A34D2DEEL;
        long l13 = l10 ^ 0x4DB6C5C67B27L;
        long l14 = l10 ^ 0x14238E8BF258L;
        long l15 = l10 ^ 0x1F88E1C7E953L;
        int n = (int)(l15 >>> 32);
        int n10 = (int)(l15 << 32 >>> 48);
        int n11 = (int)(l15 << 48 >>> 48);
        long l16 = l10 ^ 0x3D42C8CF3518L;
        long l17 = l10 ^ 0x595BFBA173A4L;
        long l18 = l10 ^ 0x3DC89C25C1A7L;
        long l19 = l10 ^ 0x4968484E94ABL;
        long l20 = l10 ^ 0x935F3F102FDL;
        long l21 = l10 ^ 0x7F07EAFCEE08L;
        long l22 = l10 ^ 0x54353202EF05L;
        int n12 = (int)(l22 >>> 32);
        int n13 = (int)(l22 << 32 >>> 48);
        int n14 = (int)(l22 << 48 >>> 48);
        super("Notifications", "Displays notifications", ModuleCategory.Client, l21);
        this.y = new BooleanOption("Toasts", false, "Display notifications as toasts instead of chat messages");
        this.z = new ModeOption("Position", s__.BottomRight, "Toast position", l13, (Option)this.y);
        this.A = new ModeOption("Order", r__.BottomUp, "Order in which new notifications are added\n - BottomUp: newest on bottom, older ones shift up\n - TopDown: newest on top, older ones shift down\n", l13, (Option)this.y);
        this.B = new rt_(l11, "Color", qx_.H, "Notification color", (Option)this.y);
        this.C = new rt_(l11, "TextColor", qx_.a, "Color for text/icons", (Option)this.y);
        this.D = new BooleanOption("TextShadow", false, l16, "Drop shadow on toast text", (Option)this.y);
        this.E = new IntOption(n12, (short)n13, "Padding", 5, (char)n14, 1, 15, 1, "Notification padding", this.y);
        this.F = new FloatOption("Duration", 1.0f, 0.5f, 10.0f, n, 0.1f, "Notification duration in seconds", (short)n10, this.y, n11);
        this.G = new FloatOption("Slide", 0.3f, 0.05f, 3.0f, n, 0.05f, "Notification slide duration in seconds", (short)n10, this.y, n11);
        this.H = new FloatOption("Scale", 0.4f, 0.1f, 1.0f, n, 0.05f, "Notification scale", (short)n10, this.y, n11);
        this.I = new DoubleOption("YAnim", 0.15, 0.0, 1.0, 0.05, "Y animation duration in seconds when notifications shift", l18, this.y);
        this.J = new IntOption(n12, (short)n13, "MaxNotis", 5, (char)n14, 1, 20, 1, "Max notifications rendered at once", this.y);
        this.K = new IntOption(n12, (short)n13, "MaxQueue", 5, (char)n14, 1, 20, 1, "Max notifications in queue before trimming oldest", this.y);
        this.L = new BooleanOption("CustomOff", false, "Use a custom color for the toggle-off icon instead of TextColor", this.y::a);
        this.M = new rt_(l11, "Color", new qv_(new qt_(0, 0, 0), 1.0f, l19, 1.0f), "Color used for the toggle-off icon when CustomOff is enabled", (Option)this.L);
        this.N = new BooleanOption("LoadingBar", false, "Show a loading bar below the text indicating time remaining", this.y::a);
        this.O = new rt_(l11, "Color", qx_.a, "Loading bar color", (Option)this.N);
        this.P = new IntOption(n12, (short)n13, "Thickness", 2, (char)n14, 1, 10, 1, "Loading bar thickness", this.N);
        this.Q = new FloatOption("TopPadding", 0.5f, 0.0f, 1.5f, n, 0.05f, "Multiplier applied to the notification padding to produce the gap between text and the loading bar\n1.0 = same as text-to-top / bar-to-bottom, 0.5 = half, 0 = bar touches the text\n", (short)n10, this.N, n11);
        this.R = new IntOption("TextBloom", 0, 0, 6, 1, "Text bloom blur passes (0 = disabled)", this.y::a);
        this.S = new ModeOption(l17, "Original", di_.Keep, "How to handle original text with bloom\n - Off: Only bloom, no original\n - Keep: Original text + glow only outside text\n - Add: Original text + glow everywhere (brighter)\n", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x24620A564BDFL;
                    boolean bl2 = t__.b();
                    bl = this.R.a(new Object[0]).intValue();
                    if (bl2) break block2;
                    if (bl <= false) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.R);
        this.T = new FloatOption("Opacity", 1.0f, 0.0f, 2.0f, 0.05f, "Bloom opacity/intensity scale", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x3B8A05932E92L;
                    boolean bl2 = t__.c();
                    bl = this.R.a(new Object[0]).intValue();
                    if (!bl2) break block2;
                    if (bl <= false) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, l14, this.R);
        this.U = new BooleanOption("LoadingBar", false, "Also apply the text bloom to the loading bar\nUses the same Passes / Opacity / Original settings as the toast text bloom\n", l20, () -> {
            long l = bb ^ 0x314D349565BFL;
            boolean bl = t__.c();
            boolean bl2 = this.R.a(new Object[0]).intValue();
            if (bl) {
                try {
                    if (bl2 <= false) return false;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl2 = this.N.a();
            }
            if (!bl) return bl2;
            if (!bl2) return false;
            return true;
        }, this.R);
        this.V = new BooleanOption("Outline", true, "Outline around notifications", this.y::a);
        this.W = new rt_(l11, "Color", qx_.j, "Outline color", (Option)this.V);
        this.X = new IntOption(n12, (short)n13, "Radius", 1, (char)n14, 0, 15, 1, "Outline radius", this.V);
        this.Y = new ModeOption(l17, "Quality", dn_.Low, "Outline quality\nLow works fine for notifications\n", () -> {
            long l = bb ^ 0x7367FF429321L;
            boolean bl = t__.c();
            int n = this.X.a(new Object[0]);
            if (!bl) return n != 0;
            if (n <= 3) return 0 != 0;
            return 1 != 0;
        }, this.V);
        this.Z = new FloatOption("Glow", 0.0f, 0.0f, 0.5f, n, 0.01f, "Glow intensity\nSet to 0 to disable glow\n", (short)n10, this.V, n11);
        this.aa = new IntOption(n12, (short)n13, "Bloom", 0, (char)n14, 0, 5, 1, "Bloom passes\nSet to 0 to disable bloom\n", this.V);
        this.ab = new FloatOption("Spread", 1.0f, 1.0f, 5.0f, 0.01f, "Spread of bloom", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x4DBED788649EL;
                    boolean bl2 = t__.c();
                    bl = this.aa.a(new Object[0]).intValue();
                    if (!bl2) break block2;
                    if (bl <= false) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, l14, this.V);
        this.ac = new BooleanOption("KeepInChat", false, "Keep messages in chat", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x33BF492953A0L;
                    boolean bl2 = t__.c();
                    bl = this.y.a();
                    if (!bl2) break block2;
                    if (bl) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.ad = new BooleanOption("Indicator", true, "Show the indicator bar to the left of client chat messages");
        this.ae = new BooleanOption("CmdNotis", false, "Also notify when modules are toggled via commands or macros\nOnly modules with notifications enabled will notify\n");
        this.af = new rP("VisualRange", "Visual range notifications");
        this.ag = new BooleanOption("Entering", false, l16, "Notify when player enters visual range", (Option)this.af);
        this.ah = new BooleanOption("Leaving", false, l16, "Notify when player leaves visual range", (Option)this.af);
        this.ai = new BooleanOption("FriendIgnore", true, l16, "Ignore friends", (Option)this.af);
        this.aj = new BooleanOption("JoinIgnore", true, l16, "Ignore within 5s of joining server", (Option)this.af);
        this.ak = new BooleanOption("TotemPops", false, "Notify when other players pop totems");
        this.al = new BooleanOption("Deaths", false, l16, "Notify when popped players die\nNote: not always accurate, i.e. going out of visual range\n", (Option)this.ak);
        this.am = new BooleanOption("LeaveRender", true, l16, "Reset pop counter when a player leaves render distance\n", (Option)this.ak);
        this.an = new BooleanOption("MacroToggles", true, "Notify when macros are activated/deactivated");
        Object[] objectArray = new Object[2];
        objectArray[1] = l12;
        objectArray[0] = true;
        this.n(objectArray);
        this.B.o = true;
        this.C.o = true;
        this.W.o = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gv_ gv_2) {
        Object object;
        boolean bl;
        long l;
        long l10;
        block69: {
            block68: {
                long l11;
                block67: {
                    long l12;
                    long l13 = l12 = bb ^ 0x8689AC33C3DL;
                    long l14 = l13 ^ 0x480331ED151AL;
                    l10 = l13 ^ 0x3A70C0C1505AL;
                    l = l13 ^ 0x5265F15115CCL;
                    l11 = l13 ^ 0x674CC84114CAL;
                    bl = t__.b();
                    if (lb_.l.player == null) {
                        return;
                    }
                    object = this.aj.a();
                    if (!bl) {
                        block66: {
                            try {
                                if (!object) break block66;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            int n = lb_.l.player.tickCount;
                            if (n < 100) {
                                return;
                            }
                        }
                        object = gv_2.b instanceof Player;
                    }
                    if (!bl) {
                        try {
                            if (!object) return;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        object = gv_2.b instanceof ww;
                    }
                    if (!bl) {
                        try {
                            if (object) return;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        object = gv_2.b instanceof wu;
                    }
                    if (!bl) {
                        try {
                            if (object) return;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        object = gv_2.b.getUUID().equals(lb_.l.player.getUUID());
                    }
                    if (!bl) {
                        try {
                            if (object) return;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        object = this.ag.a();
                    }
                    if (!bl) {
                        try {
                            if (!object) return;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        object = this.ai.a();
                    }
                    if (!bl) {
                        try {
                            if (!object) break block67;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l14;
                        objectArray[0] = gv_2.b.getScoreboardName();
                        object = StringDecryptor.a("r", (Object)objectArray, (long)1605867884899790529L, (long)l12);
                    }
                    if (!bl) {
                        try {
                            if (object) break block68;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                    }
                    break block69;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l11;
                objectArray[0] = new un_(null, gv_2.b.getScoreboardName() + " entered visual range", dv_.CATEGORY_RENDER, dR.Normal);
                uq_.a(objectArray);
            }
            object = mW.x.m(new Object[0]);
        }
        if (!bl) {
            try {
                if (!object) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            mW mW2 = mW.x;
            object = mW2.E.b(new Object[0]).isEmpty();
        }
        if (object) return;
        Object[] objectArray = new Object[4];
        objectArray[3] = l;
        objectArray[2] = ".wav";
        objectArray[1] = mW.x.E.b(new Object[0]);
        objectArray[0] = sQ.d;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = sR.a(objectArray);
        mW.x.c(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gx_ var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v13 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object[] v34 = new Object[0];
        Object v35 = null;
        Object[] v38 = new Object[0];
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object[] v43 = new Object[0];
        Object[] v44 = new Object[0];
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        Object v7 = null;
        long var10_6 = 0L;
        Object var12_7 = null;
        Object var13_8 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block108: {
            block107: {
                v0 = var2_2 = lb_.bb ^ 139768923733347L;
                var4_3 = v0 ^ 69775336313924L;
                var6_4 = v0 ^ 84688820424964L;
                var8_5 = v0 ^ 40763914097810L;
                var10_6 = v0 ^ 17842092021140L;
                var12_7 = t__.b();
                if (lb_.l.player == null) {
                    return;
                }
                v1 = var1_1.d;
                if (!var12_7) {
                    if (v1) {
                        return;
                    }
                    v1 = this.ak.a();
                }
                if (var12_7) { /* pseudo: GOTO lbl71 */ }
                try {
                    if (!v1) break block107;
                }
                catch (MatchException v2) {
                    throw v2;
                }
                catch (MatchException v3) {
                    throw v3;
                }
                v4 = this.am.a();
                if (!v4) break block107;
                v7 = var1_1.b instanceof Player;
                if (!v7) break block107;
                v10 = var1_1.b instanceof ww;
                if (v10) break block107;
                v13 = var1_1.b instanceof wu;
                if (v13) break block107;
                v16 = var1_1.b.getUUID().equals(lb_.l.player.getUUID());
                if (!v16) break block108;
            }
lbl69:
            // 3 sources

            while (true) {
                v1 = this.aj.a();
lbl71:
                // 2 sources

                if (!var12_7) {
                    block109: {
                        try {
                            if (!v1) break block109;
                        }
                        catch (MatchException v17) {
                            throw v17;
                        }
                        catch (MatchException v18) {
                            throw v18;
                        }
                        v19 = lb_.l.player.tickCount;
                        if (v19 < 100) {
                            return;
                        }
                    }
                    v1 = var1_1.b instanceof Player;
                }
                if (!var12_7) {
                    try {
                        if (v1 == false) return;
                    }
                    catch (MatchException v22) {
                        throw v22;
                    }
                    catch (MatchException v23) {
                        throw v23;
                    }
                    v1 = var1_1.b instanceof ww;
                }
                if (!var12_7) {
                    try {
                        if (v1 != false) return;
                    }
                    catch (MatchException v24) {
                        throw v24;
                    }
                    catch (MatchException v25) {
                        throw v25;
                    }
                    v1 = var1_1.b instanceof wu;
                }
                if (!var12_7) {
                    try {
                        if (v1 != false) return;
                    }
                    catch (MatchException v26) {
                        throw v26;
                    }
                    catch (MatchException v27) {
                        throw v27;
                    }
                    v1 = var1_1.b.getUUID().equals(lb_.l.player.getUUID());
                }
                if (!var12_7) {
                    try {
                        if (v1 != false) return;
                    }
                    catch (MatchException v28) {
                        throw v28;
                    }
                    catch (MatchException v29) {
                        throw v29;
                    }
                    v1 = this.ah.a();
                }
                if (!var12_7) {
                    try {
                        if (v1 == false) return;
                    }
                    catch (MatchException v30) {
                        throw v30;
                    }
                    catch (MatchException v31) {
                        throw v31;
                    }
                    v1 = this.ai.a();
                }
                if (!var12_7) {
                    block110: {
                        try {
                            if (!v1) break block110;
                        }
                        catch (MatchException v32) {
                            throw v32;
                        }
                        catch (MatchException v33) {
                            throw v33;
                        }
                        v34 = new Object[2];
                        v34[1] = var4_3;
                        v34[0] = var1_1.b.getScoreboardName();
                        v35 = StringDecryptor.a("r", (Object)v34, (long)-7559495231110418529L, (long)var2_2);
                        if (v35 != false) return;
                    }
                    v38 = new Object[2];
                    v38[1] = var10_6;
                    v38[0] = new un_(null, var1_1.b.getScoreboardName() + " left visual range", dv_.VISIBLE_OFF, dR.Normal);
                    uq_.a(v38);
                    v1 = mW.x.m(new Object[0]);
                }
                if (!var12_7) {
                    try {
                        if (v1 == false) return;
                    }
                    catch (MatchException v39) {
                        throw v39;
                    }
                    catch (MatchException v40) {
                        throw v40;
                    }
                    v41 = mW.x;
                    v1 = v41.F.b(new Object[0]).isEmpty();
                }
                if (v1 != false) return;
                v43 = new Object[4];
                v43[3] = var8_5;
                v43[2] = ".wav";
                v43[1] = mW.x.F.b(new Object[0]);
                v43[0] = sQ.d;
                v44 = new Object[2];
                v44[1] = var6_4;
                v44[0] = sR.a(v43);
                mW.x.c(v44);
                return;
            }
        }
        var13_8 = var1_1.b.getScoreboardName();
        try {
            if (var13_8 == null) { /* pseudo: GOTO lbl69 */ }
        }
        catch (MatchException v45) {
            throw v45;
        }
        catch (MatchException v46) {
            throw v46;
        }
        catch (MatchException v47) {
            throw v47;
        }
        uW.b.remove(var13_8);
        uW.c.remove(var13_8);
        // pseudo: while (true)
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gD gD2) {
        block53: {
            String string;
            long l;
            block57: {
                block60: {
                    String string2;
                    int n;
                    block59: {
                        block58: {
                            boolean bl;
                            block55: {
                                block56: {
                                    int n10;
                                    int n11;
                                    block54: {
                                        gD gD3;
                                        long l10 = bb ^ 0x476E591CACDAL;
                                        l = l10 ^ 0x284A0B9E842DL;
                                        boolean bl2 = t__.c();
                                        if (!this.ak.a().booleanValue()) break block53;
                                        try {
                                            gD3 = gD2;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        if (gD3.a == lb_.l.player) break block53;
                                        try {
                                            if (gD2.b >= 0) break block54;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        if (this.al.a().booleanValue()) {
                                            int n12 = -gD2.b;
                                            String string3 = n12 > 1 ? "s" : "";
                                            Object[] objectArray = new Object[2];
                                            objectArray[1] = l;
                                            objectArray[0] = new un_(null, gD2.a.getName().getString() + " died after popping " + n12 + " totem" + string3, dv_.PRIORITY, dR.Normal);
                                            uq_.a(objectArray);
                                        }
                                        return;
                                    }
                                    string = "th";
                                    if (gD2.b == 3) break block56;
                                    try {
                                        n11 = gD2.b;
                                        n10 = 22;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    if (n11 <= n10) break block55;
                                    boolean bl3 = Integer.toString(gD2.b).endsWith("3");
                                    if (!bl3) break block55;
                                }
                                string = "rd";
                                break block57;
                            }
                            if (gD2.b == 2) break block58;
                            if (gD2.b <= 21) break block59;
                            try {
                                bl = Integer.toString(gD2.b).endsWith("2");
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (!bl) break block59;
                        }
                        string = "nd";
                        break block57;
                    }
                    if (gD2.b == 1) break block60;
                    try {
                        n = gD2.b;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (n <= 20) break block57;
                    try {
                        string2 = Integer.toString(gD2.b);
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (!string2.endsWith("1")) break block57;
                }
                string = "st";
            }
            String string4 = string;
            int n = gD2.b;
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = new un_(null, gD2.a.getName().getString() + " popped " + n + string4 + " totem", dv_.PRIORITY, dR.Normal);
            uq_.a(objectArray);
        }
    }

    static {
        bb = 26045637667228L;
        fb = new HashMap(13);
        x = new lb_();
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

