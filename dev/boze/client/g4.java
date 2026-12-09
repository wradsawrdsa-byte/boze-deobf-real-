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
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.aD;
import dev.boze.client.aE;
import dev.boze.client.aF;
import dev.boze.client.aG;
import dev.boze.client.dY;
import dev.boze.client.dZ;
import dev.boze.client.d__;
import dev.boze.client.e__;
import dev.boze.client.f4;
import dev.boze.client.g2;
import dev.boze.client.g5;
import dev.boze.client.gE;
import dev.boze.client.gH;
import dev.boze.client.hb_;
import dev.boze.client.hc_;
import dev.boze.client.hd_;
import dev.boze.client.jX;
import dev.boze.client.kd_;
import dev.boze.client.lD;
import dev.boze.client.lK;
import dev.boze.client.lc_;
import dev.boze.client.mY;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.oz_;
import dev.boze.client.rE;
import dev.boze.client.rP;
import dev.boze.client.rv_;
import dev.boze.client.sL;
import dev.boze.client.sN;
import dev.boze.client.s_;
import dev.boze.client.st_;
import dev.boze.client.t3;
import dev.boze.client.tg_;
import dev.boze.client.ty_;
import dev.boze.client.uC;
import dev.boze.client.uX;
import dev.boze.client.va_;
import dev.boze.client.vk_;
import dev.boze.client.vl_;
import dev.boze.client.vm_;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class g4
extends g2 {
    private final lK a;
    private final ModeOption c;
    private final ModeOption d;
    private final rv_ e;
    private final IntOption f;
    private final ModeOption g;
    private final IntOption h;
    private final rP i;
    private final ModeOption j;
    private final rE k;
    private final BooleanOption m;
    private final FloatOption n;
    private final rv_ o;
    private final rv_ p;
    private final rP q;
    private final ModeOption r;
    private final rE s;
    private final BooleanOption t;
    private final FloatOption u;
    private final rv_ v;
    private final rv_ w;
    private final ModeOption x;
    private final FloatOption y;
    private final ModeOption z;
    private final rv_ A;
    private final rv_ B;
    private final IntOption C;
    private final rv_ D;
    private final rv_ E;
    private final rv_ F;
    private final rv_ G;
    private final rP H;
    private final FloatOption I;
    private final FloatOption J;
    private final FloatOption K;
    private final FloatOption L;
    private final FloatOption M;
    private final BooleanOption N;
    private final DoubleOption O;
    private final BooleanOption P;
    private final uX Q;
    private aE R;
    private aE S;
    private boolean T;
    private List U;
    private hc_ V;
    private EndCrystal W;
    private BlockPos X;
    private BlockHitResult Y;
    private BlockHitResult Z;
    private hc_ aa;
    private final g5 ab;
    private final g5 ac;
    private final tg_ ad;
    private final Timer ae;
    private final Timer af;
    private final Timer ag;
    private final Timer ah;
    private final Timer ai;
    private final Timer aj;
    private long ak;
    private long al;
    private final Timer am;
    private final Timer an;
    private long ao;
    private long ap;
    private aG aq;
    private final Timer ar;
    private final Timer as;
    private boolean at;
    private String au;
    private String av;
    private double aw;
    private boolean ax;
    private boolean ay;
    private static final long cb = 62549561143036L;
    private static final Map gb = new HashMap(13);

    public g4(lK lK2, byte by, long l) {
        long l10;
        long l11 = l10 = ((long)by << 56 | l << 8 >>> 8) ^ cb;
        long l12 = l11 ^ 0xA6A87459540L;
        int n = (int)(l12 >>> 32);
        long l13 = l12 << 32 >>> 32;
        long l14 = l11 ^ 0x3954B536AC6EL;
        long l15 = l11 ^ 0x71F0313D1CA2L;
        long l16 = l11 ^ 0x58A161CCE7EL;
        long l17 = l11 ^ 0x1E944C8C3E6EL;
        long l18 = l11 ^ 0x470107C1B711L;
        long l19 = l11 ^ 0x4CAA688DAC1AL;
        int n10 = (int)(l19 >>> 32);
        int n11 = (int)(l19 << 32 >>> 48);
        int n12 = (int)(l19 << 48 >>> 48);
        long l20 = l11 ^ 0x6E6041857051L;
        long l21 = l11 ^ 0xA7972EB36EDL;
        long l22 = l11 ^ 0x514AFC681D0FL;
        int n13 = (int)(l22 >>> 48);
        int n14 = (int)(l22 << 16 >>> 48);
        int n15 = (int)(l22 << 32 >>> 32);
        long l23 = l11 ^ 0x6EEA156F84EEL;
        this.c = new ModeOption("Rotate", dZ.Normal, "Ghost rotation mode\n - Normal: Rotate normally\n - Mouse: Rotate like AimAssist, using mouse");
        this.d = new ModeOption("AimPoint", dY.Angle, "Aim point for crystal break and placement");
        this.e = new rv_("AimSpeed", new double[]{2.0, 4.0}, 0.1, 10.0, 0.1, "Crystal aim speed");
        this.f = new IntOption("Resolution", 3, 2, 8, 1, "Resolution of ray casting checks\nHigher = better, but more CPU usage\n");
        this.g = new ModeOption("Reference", aF.Client, "The frame of reference for FOV checks");
        this.h = new IntOption("FOV", 180, 1, 180, 1, "The maximum FOV to attack/place within\nApplies to crystal break, crystal place, and base place\nDoes not affect target selection\n");
        this.i = new rP("Break", "Crystal break settings");
        this.j = new ModeOption("Clicking", e__.Normal, "Break click mode", l17, (Option)this.i);
        rP rP2 = this.i;
        String string = "Break clicks per second";
        int n16 = 1;
        int n17 = 20;
        int n18 = 1;
        int[] nArray = new int[]{6, 10};
        String string2 = "CPS";
        this.k = new rE(n, string2, l13, nArray, n18, n17, n16, string, (Option)rP2);
        this.m = new BooleanOption("Limit", false, l20, "Limit break clicks strictly", (Option)this.i);
        this.n = new FloatOption("Offset", 0.0f, -2.5f, 2.5f, 0.05f, "Break vanilla cooldown offset", () -> {
            boolean bl;
            long l = cb ^ 0x16CBD8DD77E3L;
            try {
                bl = this.j.a() == e__.Vanilla;
            }
            catch (MatchException matchException) {
                throw g4.b((Exception)matchException);
            }
            return bl;
        }, l18, this.i);
        this.o = new rv_("ReactionTime", new double[]{1.0, 3.0}, 0.0, l14, 10.0, 0.01, "Reaction time in ticks for break target changes", this.i);
        this.p = new rv_("BoxScale", new double[]{0.87, 0.93}, 0.1, l14, 0.95, 0.01, "Crystal/entity hit box scale for aiming", this.i);
        this.q = new rP("Place", "Crystal place settings");
        this.r = new ModeOption("Clicking", e__.Normal, "Place click mode", l17, (Option)this.q);
        rP2 = this.q;
        string = "Place clicks per second";
        n16 = 1;
        n17 = 20;
        n18 = 1;
        nArray = new int[]{4, 8};
        string2 = "CPS";
        this.s = new rE(n, string2, l13, nArray, n18, n17, n16, string, (Option)rP2);
        this.t = new BooleanOption("Limit", false, l20, "Limit place clicks strictly", (Option)this.q);
        this.u = new FloatOption("Offset", 0.0f, -2.5f, 2.5f, 0.05f, "Place vanilla cooldown offset", () -> {
            boolean bl;
            long l = cb ^ 0x3E43880504E8L;
            try {
                bl = this.r.a() == e__.Vanilla;
            }
            catch (MatchException matchException) {
                throw g4.b((Exception)matchException);
            }
            return bl;
        }, l18, this.q);
        this.v = new rv_("ReactionTime", new double[]{1.0, 3.0}, 0.0, l14, 10.0, 0.01, "Reaction time in ticks for place target changes", this.q);
        this.w = new rv_("BoxScale", new double[]{0.87, 0.93}, 0.1, l14, 0.95, 0.01, "Block face box scale for crystal placement", this.q);
        this.x = new ModeOption("BasePlace", aD.Off, "Base place obsidian for crystal placement\n - Off: Disabled\n - Auto: When no valid crystal positions\n - Force: Always place at highest damage");
        this.y = new FloatOption("DmgThreshold", 1.0f, 0.0f, 10.0f, 0.1f, "Minimum damage improvement over existing positions to justify force base placing", () -> {
            boolean bl;
            long l = cb ^ 0xAEB43E98A09L;
            try {
                bl = this.x.a() == aD.Force;
            }
            catch (MatchException matchException) {
                throw g4.b((Exception)matchException);
            }
            return bl;
        }, l18, this.x);
        this.z = new ModeOption(l21, "AimPoint", dY.Distance, "Base place aim point", () -> {
            boolean bl;
            long l = cb ^ 0x2D9D9FC56733L;
            try {
                bl = this.x.a() != aD.Off;
            }
            catch (MatchException matchException) {
                throw g4.b((Exception)matchException);
            }
            return bl;
        }, this.x);
        this.A = new rv_("AimSpeed", new double[]{2.0, 4.0}, 0.1, (char)n13, 5.0, 0.1, "Base place aim speed", (char)n14, () -> {
            boolean bl;
            long l = cb ^ 0x5A2F9B5DC3D3L;
            try {
                bl = this.x.a() != aD.Off;
            }
            catch (MatchException matchException) {
                throw g4.b((Exception)matchException);
            }
            return bl;
        }, this.x, n15);
        this.B = new rv_("BoxScale", new double[]{0.87, 0.93}, 0.1, (char)n13, 0.95, 0.01, "Base place block box scale", (char)n14, () -> {
            boolean bl;
            long l = cb ^ 0x3B6D268ED896L;
            try {
                bl = this.x.a() != aD.Off;
            }
            catch (MatchException matchException) {
                throw g4.b((Exception)matchException);
            }
            return bl;
        }, this.x, n15);
        this.C = new IntOption("Resolution", 3, 2, 8, 1, "Base place ray resolution", () -> {
            boolean bl;
            long l = cb ^ 0x5F2F3431483EL;
            try {
                bl = this.x.a() != aD.Off;
            }
            catch (MatchException matchException) {
                throw g4.b((Exception)matchException);
            }
            return bl;
        }, this.x, l15);
        this.D = new rv_("SwapDelay", new double[]{1.5, 3.0}, 0.0, (char)n13, 10.0, 0.1, "Swap delay (ticks)", (char)n14, () -> {
            boolean bl;
            long l = cb ^ 0x6A76B5191EFBL;
            try {
                bl = this.x.a() != aD.Off;
            }
            catch (MatchException matchException) {
                throw g4.b((Exception)matchException);
            }
            return bl;
        }, this.x, n15);
        this.E = new rv_("PlaceDelay", new double[]{1.5, 3.0}, 0.0, (char)n13, 10.0, 0.1, "Place delay (ticks)", (char)n14, () -> {
            boolean bl;
            long l = cb ^ 0x4BEFF1EABBC1L;
            try {
                bl = this.x.a() != aD.Off;
            }
            catch (MatchException matchException) {
                throw g4.b((Exception)matchException);
            }
            return bl;
        }, this.x, n15);
        this.F = new rv_("SneakDelay", new double[]{1.0, 2.0}, 0.0, (char)n13, 10.0, 0.1, "Sneak delay (ticks)", (char)n14, () -> {
            boolean bl;
            long l = cb ^ 0x683DCF91FB2AL;
            try {
                bl = this.x.a() != aD.Off;
            }
            catch (MatchException matchException) {
                throw g4.b((Exception)matchException);
            }
            return bl;
        }, this.x, n15);
        this.G = new rv_("UnsneakDelay", new double[]{1.0, 2.0}, 0.0, (char)n13, 10.0, 0.1, "Unsneak delay (ticks)", (char)n14, () -> {
            boolean bl;
            long l = cb ^ 0x4D38CF1A3ABL;
            try {
                bl = this.x.a() != aD.Off;
            }
            catch (MatchException matchException) {
                throw g4.b((Exception)matchException);
            }
            return bl;
        }, this.x, n15);
        this.H = new rP("Targeting", "Targeting settings");
        this.I = new FloatOption("MinDamage", 6.0f, 0.0f, 20.0f, n10, 0.1f, "Minimum damage for placing crystals", (short)n11, this.H, n12);
        this.J = new FloatOption("LethalHP", 4.0f, 0.0f, 20.0f, n10, 0.1f, "Health at which to ignore min damage", (short)n11, this.H, n12);
        this.K = new FloatOption("FPMinDmg", 0.1f, 0.0f, 4.0f, n10, 0.1f, "Min damage during face-place", (short)n11, this.H, n12);
        this.L = new FloatOption("TargetRange", 8.0f, 4.0f, 16.0f, n10, 0.5f, "Range from which to select targets", (short)n11, this.H, n12);
        this.M = new FloatOption("CrystalRange", 6.0f, 1.0f, 16.0f, n10, 0.5f, "Max range from target to place crystals", (short)n11, this.H, n12);
        this.N = new BooleanOption("AntiSuicide", true, l20, "Don't break/place crystals that would kill you", (Option)this.H);
        this.O = new DoubleOption("MaxSelfDmg", 12.0, 0.0, 36.0, 0.1, "Maximum self damage allowed", l23, this.H);
        this.P = new BooleanOption("DamageSync", false, l20, "Wait 500ms between attacking crystals", (Option)this.H);
        this.Q = new uX();
        this.R = aE.IDLE;
        this.S = aE.IDLE;
        this.T = false;
        this.U = new ArrayList();
        this.V = null;
        this.W = null;
        this.X = null;
        this.Y = null;
        this.Z = null;
        this.aa = null;
        this.ad = new tg_();
        this.ae = new Timer();
        this.af = new Timer();
        this.ag = new Timer();
        this.ah = new Timer();
        this.ai = new Timer();
        this.aj = new Timer();
        this.ak = 0L;
        this.al = 0L;
        this.am = new Timer();
        this.an = new Timer();
        this.ao = 0L;
        this.ap = 0L;
        this.aq = aG.IDLE;
        this.ar = new Timer();
        this.as = new Timer();
        this.at = true;
        this.au = "";
        this.av = "";
        this.aw = 0.0;
        this.ax = false;
        this.ay = false;
        this.a = lK2;
        this.ab = new g5(this.j, this.k, this.m, this.n, l16);
        this.ac = new g5(this.r, this.s, this.t, this.u, l16);
    }

    @Override
    public d__ a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x25441418F37FL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        if (StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)objectArray2, (long)1394252684496143960L, (long)l) != false) {
            return d__.Ghost;
        }
        return (d__)this.a.C.a.a();
    }

    // removed duplicate method

    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = cb ^ l;
        long l11 = l10 ^ 0x16114850A26EL;
        long l12 = l10 ^ 0x3E70B2342617L;
        long l13 = l10 ^ 0x4D6ED55F273L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l12;
        objectArray2[0] = this.a;
        ty_.a(objectArray2);
        this.R = aE.IDLE;
        this.S = aE.IDLE;
        this.T = false;
        this.U.clear();
        this.V = null;
        this.W = null;
        this.X = null;
        this.Y = null;
        this.Z = null;
        this.aa = null;
        this.aw = 0.0;
        this.ax = false;
        this.ay = false;
        StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)2939866983547041444L, (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l13;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)2918805503403335810L, (long)l);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l11;
        this.ad.b(objectArray4);
    }

    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void c(Object[] objectArray) {
        String string;
        block5: {
            long l = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = cb ^ l;
            if (!lK.z) return;
            if (g4.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/g4.c>" + g4.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/g4.c>" + string);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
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
     * Unable to fully structure code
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
    public void d(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        var4_3 = (hb_)var1_1[1];
        v0 = var2_2 = g4.cb ^ var2_2;
        var5_4 = v0 ^ 139597398904008L;
        v1 = v0 ^ 75648767845117L;
        var7_5 = (int)(v1 >>> 32);
        var8_6 = v1 << 32 >>> 32;
        var10_7 = StringDecryptor.a("r", (long)4462683925361097656L, (long)var2_2);
        if (var4_3.a(new Object[0])) {
            return;
        }
        v2 = this;
        if (var2_2 >= 0L && var10_7 != false) {
            try {
                if (v2.c.a() == dZ.Mouse) {
                    return;
                }
            }
            catch (MatchException v3) {
                throw v3;
            }
            catch (MatchException v4) {
                throw v4;
            }
            v2 = this;
        }
        v5 = new Object[1];
        v5[0] = var5_4;
        v6 /* !! */  = StringDecryptor.a("\u00fd", (Object)v2, (Object)v5, (long)4552541547854628533L, (long)var2_2);
        if (var2_2 > 0L && var10_7 != false) {
            if (v6 /* !! */  == false) {
                return;
            }
            v6 /* !! */  = (CallSite)this.R.ordinal();
        }
        if (var2_2 <= 0L) { /* pseudo: GOTO lbl44 */ }
        switch (v6 /* !! */ ) {
            case 1: {
                try {
                    Object[] v7 = new Object[3];
                    v7[2] = var8_6;
                    v7[1] = var7_5;
                    // pseudo: v7[0] = (Function<hc_, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$onRotate$0(dev.boze.client.hc_ ), (Ldev/boze/client/hc_;)Ljava/lang/Boolean;)();
                    var4_3.a(new Object[]{this.V.c(v7)});
                    v6 /* !! */  = var10_7;
lbl44:
                    // 2 sources

                    if (v6 /* !! */  != false) return;
                }
                catch (MatchException v8) {
                    throw v8;
                }
                catch (MatchException v9) {
                    throw v9;
                }
            }
            case 2: {
                v10 = new Object[3];
                v10[2] = var8_6;
                v10[1] = var7_5;
                // pseudo: v10[0] = (Function<hc_, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$onRotate$1(dev.boze.client.hc_ ), (Ldev/boze/client/hc_;)Ljava/lang/Boolean;)((g4)this);
                var4_3.a(new Object[]{this.V.c(v10)});
                if (var10_7 != false) return;
            }
            case 3: {
                v12 = new Object[3];
                v12[2] = var8_6;
                v12[1] = var7_5;
                // pseudo: v12[0] = (Function<hc_, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$onRotate$2(dev.boze.client.hc_ ), (Ldev/boze/client/hc_;)Ljava/lang/Boolean;)((g4)this);
                var4_3.a(new Object[]{this.V.c(v12)});
                return;
            }
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e(Object[] var1_1) {
        var3_2 = (Long)var1_1[0];
        var2_3 = (f4)var1_1[1];
        v0 = var3_2 = g4.cb ^ var3_2;
        var5_4 = v0 ^ 128428383908213L;
        var7_5 = v0 ^ 89959620747208L;
        var9_6 = v0 ^ 110486651871122L;
        var11_7 = v0 ^ 23008278588686L;
        var13_8 = v0 ^ 43443488602530L;
        var15_9 = v0 ^ 40472242999026L;
        var17_10 = v0 ^ 31897029136006L;
        var19_11 = v0 ^ 40190792433498L;
        var21_12 = v0 ^ 9224591704776L;
        var23_13 = StringDecryptor.a("r", (long)-5841577438309717832L, (long)var3_2);
        if (var2_3.a(new Object[0])) {
            return;
        }
        if (var3_2 > 0L && g4.l.gui.screen() != null) {
            return;
        }
        v1 = this;
        if (var3_2 >= 0L && var23_13 != false) {
            try {
                if (v1.c.a() == dZ.Normal) {
                    return;
                }
            }
            catch (MatchException v2) {
                throw v2;
            }
            catch (MatchException v3) {
                throw v3;
            }
            v1 = this;
        }
        v4 = new Object[1];
        v4[0] = var7_5;
        if (StringDecryptor.a("\u00fd", (Object)v1, (Object)v4, (long)-6039943595355040331L, (long)var3_2) == false) {
            return;
        }
        var24_14 = new hc_(g4.l.player);
        v5 = new Object[1];
        v5[0] = var9_6;
        var25_15 = this.V.b(v5);
        var26_16 = var25_15.h(new Object[]{var24_14});
        v6 = new Object[2];
        v6[1] = var26_16;
        v6[0] = var11_7;
        var27_17 = hc_.a(v6);
        var28_18 = var27_17[0];
        var29_19 = var27_17;
        var30_20 = var29_19.length;
        var31_21 = 0;
        while (var31_21 < var30_20) {
            block41: {
                var32_22 = var29_19[var31_21];
                v7 = new Object[3];
                v7[2] = var32_22;
                v7[1] = var24_14;
                v7[0] = var19_11;
                var33_23 = hc_.l(v7);
                v8 /* !! */  = var23_13;
                if (var3_2 <= 0L) { /* pseudo: GOTO lbl64 */ }
                if (v8 /* !! */  == false) return;
                try {
                    v8 /* !! */  = (CallSite)this.R.ordinal();
lbl64:
                    // 2 sources

                    if (var23_13 == false) break block41;
                }
                catch (MatchException v9) {
                    try {
                        throw v9;
                    }
                    catch (MatchException v10) {
                        throw StringDecryptor.a("r", (Object)v10, (long)-5838721119433819714L, (long)var3_2);
                    }
                }
                if (var3_2 < 0L) break block41;
                switch (v8 /* !! */ ) {
                    case 1: {
                        v11 = new Object[1];
                        v11[0] = var21_12;
                        v12 = new Object[4];
                        v12[3] = false;
                        v12[2] = var5_4;
                        v12[1] = var33_23;
                        v12[0] = (double)StringDecryptor.a("r", (Object)v11, (long)-5855815391412799467L, (long)var3_2);
                        v8 /* !! */  = (CallSite)(s_.a(v12) instanceof EntityHitResult);
                        break;
                    }
                    case 2: {
                        v13 = new Object[1];
                        v13[0] = var13_8;
                        Object[] v14 = new Object[4];
                        v14[3] = true;
                        v14[2] = var33_23;
                        v14[1] = var17_10;
                        v14[0] = (double)StringDecryptor.a("r", (Object)v13, (long)-6018634449891763143L, (long)var3_2);
                        var35_25 = va_.b(v14);
                        try {
                            if (var35_25.getType() == HitResult.Type.MISS) {
                            }
                            // pseudo: GOTO lbl108
                        }
                        catch (MatchException v15) {
                            throw v15;
                        }
                        catch (MatchException v16) {
                            throw v16;
                        }
                        v8 /* !! */  = (CallSite)false;
                        break;
lbl108:
                        // 1 sources

                        v17 = new Object[3];
                        v17[2] = var15_9;
                        v17[1] = var35_25;
                        v17[0] = this.Y;
                        v8 /* !! */  = (CallSite)jX.a(v17);
                        break;
                    }
                    case 3: {
                        v18 = new Object[1];
                        v18[0] = var13_8;
                        v19 = new Object[4];
                        v19[3] = true;
                        v19[2] = var33_23;
                        v19[1] = var17_10;
                        v19[0] = (double)StringDecryptor.a("r", (Object)v18, (long)-6018634449891763143L, (long)var3_2);
                        var35_25 = va_.b(v19);
                        try {
                            if (var35_25.getType() == HitResult.Type.MISS) {
                            }
                            // pseudo: GOTO lbl137
                        }
                        catch (MatchException v20) {
                            throw v20;
                        }
                        catch (MatchException v21) {
                            throw v21;
                        }
                        v8 /* !! */  = (CallSite)false;
                        break;
lbl137:
                        // 1 sources

                        v22 = new Object[3];
                        v22[2] = var15_9;
                        v22[1] = var35_25;
                        v22[0] = this.Z;
                        v8 /* !! */  = (CallSite)jX.a(v22);
                        break;
                    }
                    default: {
                        v8 /* !! */  = (CallSite)false;
                    }
                }
            }
            var34_24 = v8 /* !! */ ;
            v23 = var23_13;
            if (var3_2 >= 0L) {
                if (v23 != false) {
                    if (var34_24 != false) {
                        var28_18 = var32_22;
                    }
                    ++var31_21;
                }
                v23 = var23_13;
            }
            if (v23 != false) continue;
        }
        var2_3.d += ((Double)var28_18.getFirst()).doubleValue();
        var2_3.e += ((Double)var28_18.getSecond()).doubleValue();
        var2_3.b(new Object[]{true});
        if (var3_2 <= 0L) return;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void f(Object[] objectArray) {
        hc_ hc_2;
        long l;
        long l10;
        long l11;
        gH gH2;
        long l12;
        block30: {
            long l13;
            block29: {
                l12 = (Long)objectArray[0];
                gH2 = (gH)objectArray[1];
                long l14 = l12 = cb ^ l12;
                l11 = l14 ^ 0x440573EE9F4CL;
                long l15 = l14 ^ 0x622A668691ADL;
                l13 = l14 ^ 0x68802D46F184L;
                l10 = l14 ^ 0x8E61FBB404DL;
                l = l14 ^ 0x99AAFB9630DL;
                CallSite callSite = StringDecryptor.a("r", (long)-466234078122044722L, (long)l12);
                if (g4.l.gui.screen() != null) {
                    return;
                }
                try {
                    if (!this.at) break block29;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l15;
                this.ab.a(objectArray2);
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l15;
                this.ac.a(objectArray3);
                this.at = false;
            }
            if (this.c.a() == dZ.Mouse) {
                hc_2 = new hc_(g4.l.player);
            } else {
                hc_2 = kd_.x.O;
                if (hc_2 == null) {
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = "interact: aborted, fakeRotation=null (no ghost rotation active)";
                    objectArray4[0] = l13;
                    StringDecryptor.a("r", (Object)objectArray4, (long)-565655745718446385L, (long)l12);
                    return;
                }
            }
            try {
                if (!lK.z) break block30;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (g4.l.player != null) {
            }
            break block30;
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = "interact phase=%s sel=%d main=%s off=%s".formatted(new Object[]{this.R, g4.l.player.getInventory().getSelectedSlot(), g4.l.player.getMainHandItem().getItem(), g4.l.player.getOffhandItem().getItem()});
            objectArray5[0] = l13;
            StringDecryptor.a("r", (Object)objectArray5, (long)-565655745718446385L, (long)l12);
        }
        switch (this.R.ordinal()) {
            case 1: {
                Object[] objectArray6 = new Object[3];
                objectArray6[2] = gH2;
                objectArray6[1] = hc_2;
                objectArray6[0] = l11;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)-409701958820925899L, (long)l12);
                return;
            }
            case 2: {
                Object[] objectArray7 = new Object[3];
                objectArray7[2] = gH2;
                objectArray7[1] = l10;
                objectArray7[0] = hc_2;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)-312781879407221856L, (long)l12);
                return;
            }
            case 3: {
                Object[] objectArray8 = new Object[2];
                objectArray8[1] = hc_2;
                objectArray8[0] = l;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)-559783321386070295L, (long)l12);
                return;
            }
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void g(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object[] v11 = new Object[0];
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object[] v18 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        long var10_7 = 0L;
        long var12_8 = 0L;
        Object var14_9 = null;
        Object var15_10 = null;
        Object var17_11 = null;
        Object var18_12 = null;
        Object var2_3 = null;
        Object var3_4 = null;
        long var4_2 = 0L;
        long var6_5 = 0L;
        long var8_6 = 0L;
        block35: {
            block34: {
                var4_2 = (Long)var1_1[0];
                var2_3 = (hc_)var1_1[1];
                var3_4 = (gH)var1_1[2];
                v0 = var4_2 = g4.cb ^ var4_2;
                var6_5 = v0 ^ 7335977949115L;
                var8_6 = v0 ^ 44092561315938L;
                var10_7 = v0 ^ 105714858269802L;
                var12_8 = v0 ^ 134148453606406L;
                var14_9 = StringDecryptor.a("r", (long)585747395282947702L, (long)var4_2);
                v1 = this;
                if (var14_9 != false) {
                    try {
                        if (!v1.ax) {
                            return;
                        }
                    }
                    catch (MatchException v2) {
                        throw v2;
                    }
                    catch (MatchException v3) {
                        throw v3;
                    }
                    v1 = this;
                }
                if (var4_2 > 0L && var14_9 != false) {
                    try {
                        if (v1.W == null) {
                            return;
                        }
                    }
                    catch (MatchException v4) {
                        throw v4;
                    }
                    catch (MatchException v5) {
                        throw v5;
                    }
                    v1 = this;
                }
                v6 = v1.P.a();
                if (var14_9 != false) {
                    try {
                        if (!v6) break block34;
                    }
                    catch (MatchException v7) {
                        throw v7;
                    }
                    catch (MatchException v8) {
                        throw v8;
                    }
                    v9 = new Object[2];
                    v9[1] = 500.0;
                    v9[0] = var8_6;
                    v6 = this.ah.a(v9);
                }
                if (!v6) {
                    return;
                }
            }
            v10 = new Object[1];
            v10[0] = var12_8;
            var15_10 = StringDecryptor.a("r", (Object)v10, (long)609539075753156315L, (long)var4_2);
            v11 = new Object[4];
            v11[3] = false;
            v11[2] = var6_5;
            v11[1] = var2_3;
            v11[0] = (double)var15_10;
            v12 = var17_11 = s_.a(v11);
            if (var14_9 != false) {
                try {
                    if (v12 instanceof EntityHitResult == false) return;
                }
                catch (MatchException v13) {
                    throw v13;
                }
                catch (MatchException v14) {
                    throw v14;
                }
                v12 = var17_11;
            }
            var18_12 = (EntityHitResult)v12;
            v15 /* !! */  = var14_9;
            if (var4_2 < 0L) { /* pseudo: GOTO lbl78 */ }
            if (v15 /* !! */  == false) break block35;
            try {
                v15 /* !! */  = (CallSite)(var18_12.getEntity() instanceof EndCrystal);
lbl78:
                // 2 sources

                if (v15 /* !! */  == false) return;
            }
            catch (MatchException v16) {
                throw v16;
            }
            catch (MatchException v17) {
                throw v17;
            }
            v18 = new Object[4];
            v18[3] = var10_7;
            v18[2] = var3_4;
            v18[1] = this.ab;
            v18[0] = g4.l.options.keyAttack;
            StringDecryptor.a("\u00fd", (Object)this, (Object)v18, (long)639615404757590434L, (long)var4_2);
        }
        this.ah.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void h(Object[] objectArray) {
        String string;
        Object[] objectArray2;
        String string2;
        long l;
        long l10;
        block50: {
            BlockHitResult blockHitResult;
            block49: {
                BlockHitResult blockHitResult2;
                block47: {
                    long l11;
                    gH gH2;
                    block48: {
                        long l12;
                        long l13;
                        long l14;
                        hc_ hc_2;
                        block46: {
                            block45: {
                                hc_2 = (hc_)objectArray[0];
                                l10 = (Long)objectArray[1];
                                gH2 = (gH)objectArray[2];
                                long l15 = l10 = cb ^ l10;
                                l14 = l15 ^ 0x19038F8EC06DL;
                                l = l15 ^ 0x588546A2DF35L;
                                l13 = l15 ^ 0x1A4E5B90B73DL;
                                l12 = l15 ^ 0x2383ED2D3749L;
                                l11 = l15 ^ 0x2CC6C4C6C36BL;
                                CallSite callSite = StringDecryptor.a("r", (long)-2938974145242809217L, (long)l10);
                                try {
                                    if (this.ay) break block45;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                Object[] objectArray3 = new Object[2];
                                objectArray3[1] = "  -> no click: canPlace=false";
                                objectArray3[0] = l;
                                StringDecryptor.a("r", (Object)objectArray3, (long)-2983824840723580802L, (long)l10);
                                return;
                            }
                            if (this.X == null || this.Y == null) {
                                Object[] objectArray4 = new Object[2];
                                objectArray4[1] = "  -> no click: no place target";
                                objectArray4[0] = l;
                                StringDecryptor.a("r", (Object)objectArray4, (long)-2983824840723580802L, (long)l10);
                                return;
                            }
                            try {
                                if (g4.l.player.getMainHandItem().getItem() == Items.END_CRYSTAL) break block46;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            LocalPlayer localPlayer = g4.l.player;
                            if (localPlayer.getOffhandItem().getItem() == Items.END_CRYSTAL) break block46;
                            Object[] objectArray5 = new Object[2];
                            objectArray5[1] = "  -> no click: not holding a crystal in either hand";
                            objectArray5[0] = l;
                            StringDecryptor.a("r", (Object)objectArray5, (long)-2983824840723580802L, (long)l10);
                            return;
                        }
                        if (g4.l.player.isUsingItem()) {
                            Object[] objectArray6 = new Object[2];
                            objectArray6[1] = "  -> no click: isUsingItem";
                            objectArray6[0] = l;
                            StringDecryptor.a("r", (Object)objectArray6, (long)-2983824840723580802L, (long)l10);
                            return;
                        }
                        Object[] objectArray7 = new Object[1];
                        objectArray7[0] = l14;
                        Object[] objectArray8 = new Object[4];
                        objectArray8[3] = true;
                        objectArray8[2] = hc_2;
                        objectArray8[1] = l12;
                        objectArray8[0] = (double)StringDecryptor.a("r", (Object)objectArray7, (long)-3047039901821327882L, (long)l10);
                        blockHitResult = va_.b(objectArray8);
                        try {
                            if (blockHitResult.getType() == HitResult.Type.MISS) break block47;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray9 = new Object[3];
                        objectArray9[2] = l13;
                        objectArray9[1] = blockHitResult;
                        objectArray9[0] = this.Y;
                        try {
                            if (!jX.a(objectArray9)) break block47;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (lK.z) {
                        }
                        break block48;
                        Object[] objectArray10 = new Object[2];
                        objectArray10[1] = "  -> click USE pos=%s keyUseClickCount=%d".formatted(this.X.toShortString(), ((KeyBindingAccessor)((Object)g4.l.options.keyUse)).getClickCount());
                        objectArray10[0] = l;
                        StringDecryptor.a("r", (Object)objectArray10, (long)-2983824840723580802L, (long)l10);
                    }
                    Object[] objectArray11 = new Object[4];
                    objectArray11[3] = l11;
                    objectArray11[2] = gH2;
                    objectArray11[1] = this.ac;
                    objectArray11[0] = g4.l.options.keyUse;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray11, (long)-2891009483911954781L, (long)l10);
                    return;
                }
                if (!lK.z) return;
                try {
                    string2 = "  -> no click: rotation not on target yet (raycast=%s want=%s)";
                    Object[] objectArray12 = new Object[2];
                    Object[] objectArray13 = objectArray12;
                    objectArray2 = objectArray12;
                    int n = 0;
                    blockHitResult2 = blockHitResult;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (blockHitResult2.getType() != HitResult.Type.MISS) break block49;
                string = "MISS";
                break block50;
            }
            string = blockHitResult.getBlockPos().toShortString();
        }
        objectArray13[n] = string;
        objectArray2[1] = this.X.toShortString();
        Object[] objectArray14 = new Object[2];
        objectArray14[1] = string2.formatted(objectArray2);
        objectArray14[0] = l;
        StringDecryptor.a("r", (Object)objectArray14, (long)-2983824840723580802L, (long)l10);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void i(Object[] objectArray) {
        CallSite callSite;
        g4 g42;
        long l;
        long l10;
        block59: {
            CallSite callSite2;
            block60: {
                long l11;
                long l12;
                long l13;
                long l14;
                long l15;
                long l16;
                hc_ hc_2;
                block54: {
                    CallSite callSite3;
                    g4 g43;
                    block52: {
                        block53: {
                            l10 = (Long)objectArray[0];
                            hc_2 = (hc_)objectArray[1];
                            long l17 = l10 = cb ^ l10;
                            long l18 = l17 ^ 0x76D1D4F4DF79L;
                            l16 = l17 ^ 0x2FD3EC0967FEL;
                            l15 = l17 ^ 0x187F3F8CE32DL;
                            l14 = l17 ^ 0x2866BEF14BB6L;
                            l = l17 ^ 0x51A9AD522D11L;
                            l13 = l17 ^ 0x6585C523A423L;
                            l12 = l17 ^ 0x1B32EB92947DL;
                            l11 = l17 ^ 0x22FF5D2F1409L;
                            CallSite callSite4 = StringDecryptor.a("r", (long)-837190449308061129L, (long)l10);
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l18;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-686631362910962570L, (long)l10);
                            callSite2 = callSite4;
                            g43 = this;
                            if (callSite2 != false) {
                                block51: {
                                    try {
                                        if (g43.Z == null) break block51;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    g43 = this;
                                    callSite3 = callSite2;
                                    if (l10 < 0L) break block52;
                                    if (callSite3 == false) break block53;
                                    if (g43.aa != null) break block54;
                                }
                                g43 = this;
                            }
                        }
                        callSite3 = callSite2;
                    }
                    if (callSite3 != false) {
                        try {
                            if (g43.aq == aG.UNSNEAK) return;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        g43 = this;
                    }
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l;
                    StringDecryptor.a("\u00fd", (Object)g43, (Object)objectArray3, (long)-584347157045674016L, (long)l10);
                    return;
                }
                if (l10 < 0L || g4.l.player.getMainHandItem().getItem() != Items.OBSIDIAN) {
                    g4 g44;
                    try {
                        g44 = this;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (g44.aq == aG.UNSNEAK) return;
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-584347157045674016L, (long)l10);
                    return;
                }
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l15;
                Object[] objectArray6 = new Object[4];
                objectArray6[3] = true;
                objectArray6[2] = hc_2;
                objectArray6[1] = l11;
                objectArray6[0] = (double)StringDecryptor.a("r", (Object)objectArray5, (long)-651126221031242058L, (long)l10);
                BlockHitResult blockHitResult = va_.b(objectArray6);
                g42 = this;
                callSite = callSite2;
                if (l10 <= 0L) break block59;
                if (callSite != false) {
                    block55: {
                        block57: {
                            Object object;
                            block56: {
                                try {
                                    Object[] objectArray7 = new Object[3];
                                    objectArray7[2] = l12;
                                    objectArray7[1] = blockHitResult;
                                    objectArray7[0] = g42.Z;
                                    if (!jX.a(objectArray7)) break block55;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                Object[] objectArray8 = new Object[2];
                                objectArray8[1] = this.E.d(new Object[0]) * 50.0;
                                objectArray8[0] = l13;
                                object = this.af.a(objectArray8);
                                if (l10 <= 0L) break block56;
                                if (!object) return;
                                g42 = this;
                                if (l10 < 0L) break block57;
                                Object[] objectArray9 = new Object[2];
                                objectArray9[1] = this.Z;
                                objectArray9[0] = l16;
                                object = StringDecryptor.a("\u00fd", (Object)g42, (Object)objectArray9, (long)-846906237800982570L, (long)l10);
                            }
                            if (!object) return;
                            mY.D = System.currentTimeMillis();
                            ((KeyBindingAccessor)((Object)g4.l.options.keyUse)).setClickCount(1);
                            Object[] objectArray10 = new Object[1];
                            objectArray10[0] = l14;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray10, (long)-770212162675064984L, (long)l10);
                            this.af.a(new Object[0]);
                            g42 = this;
                        }
                        if (l10 > 0L) {
                            g42.E.e(new Object[0]);
                            return;
                        }
                        break block60;
                    }
                    g42 = this;
                }
            }
            callSite = callSite2;
        }
        if (callSite != false) {
            block58: {
                try {
                    if (g42.aq == aG.UNSNEAK) break block58;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray11 = new Object[1];
                objectArray11[0] = l;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray11, (long)-584347157045674016L, (long)l10);
            }
            g42 = this;
        }
        g42.af.a(new Object[0]);
    }

    /*
     * Recovered potentially malformed switches.  Disable with '--allowmalformedswitch false'
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void j(Object[] var1_1) {
        block68: {
            block70: {
                block69: {
                    var2_2 = (gE)var1_1[0];
                    var3_3 = (Long)var1_1[1];
                    v0 = var3_3 = g4.cb ^ var3_3;
                    var5_4 = v0 ^ 56673425598677L;
                    var7_5 = v0 ^ 40305276501076L;
                    var9_6 = v0 ^ 61134411163279L;
                    var11_7 = v0 ^ 95580141536798L;
                    var13_8 = v0 ^ 58746872857692L;
                    var15_9 = v0 ^ 67076525323651L;
                    var17_10 = v0 ^ 1637656931797L;
                    var19_11 = v0 ^ 94532703829468L;
                    var21_12 = v0 ^ 16838505479340L;
                    var23_13 = StringDecryptor.a("r", (long)-6496737758228656481L, (long)var3_3);
                    if (lK.z) {
                    }
                    break block68;
                    if (g4.l.player != null) {
                    }
                    break block68;
                    v3 = "input phase=%s canPlace=%s canBreak=%s sel=%d main=%s off=%s crystalHotbar=%s lock=%s swapTimer=%dms%s";
                    v4 = new Object[10];
                    v4[0] = this.R;
                    v4[1] = this.ay;
                    v4[2] = this.ax;
                    v4[3] = g4.l.player.getInventory().getSelectedSlot();
                    v4[4] = g4.l.player.getMainHandItem().getItem();
                    v4[5] = g4.l.player.getOffhandItem().getItem();
                    v5 = new Object[2];
                    v5[1] = Items.END_CRYSTAL;
                    v5[0] = var7_5;
                    v4[6] = StringDecryptor.a("\u00fd", (Object)this, (Object)v5, (long)-6499533987922180418L, (long)var3_3);
                    v6 = new Object[1];
                    v6[0] = var9_6;
                    v4[7] = StringDecryptor.a("r", (Object)v6, (long)-6444979113695898584L, (long)var3_3);
                    v4[8] = this.ae.b(new Object[0]);
                    v7 = v4;
                    v8 = v4;
                    v9 = 9;
                    v10 = this;
                    try {
                        if (v10.R != aE.IDLE) break block69;
                    }
                    catch (MatchException v12) {
                        throw v12;
                    }
                    catch (MatchException v13) {
                        throw v13;
                    }
                    v14 = " idleBecause=[" + this.av + "]";
                    break block70;
                }
                v14 = "";
            }
            v7[v9] = v14;
            v15 = new Object[2];
            v15[1] = v3.formatted(v8);
            v15[0] = var17_10;
            StringDecryptor.a("r", (Object)v15, (long)-6595791147275629922L, (long)var3_3);
        }
        switch (this.R.ordinal()) {
            case 2: {
                v16 = this.ay;
                if (v16) { /* pseudo: GOTO lbl99 */ }
                v19 = new Object[2];
                v19[1] = "  -> no swap: canPlace=false (reaction time gate), releasing lock";
                v19[0] = var17_10;
                StringDecryptor.a("r", (Object)v19, (long)-6595791147275629922L, (long)var3_3);
                v20 = new Object[2];
                v20[1] = var5_4;
                v20[0] = this.a;
                ty_.a(v20);
                return;
                if (true) { // pseudo catch (MatchException v21)
                    throw v21;
                }
lbl99:
                // 1 sources

                v22 = new Object[2];
                v22[1] = Items.END_CRYSTAL;
                v22[0] = var11_7;
                if (StringDecryptor.a("\u00fd", (Object)this, (Object)v22, (long)-6538052945972281602L, (long)var3_3) == false) { /* pseudo: GOTO lbl133 */ }
                v23 = new Object[2];
                v23[1] = var21_12;
                v23[0] = Items.END_CRYSTAL;
                var24_14 = StringDecryptor.a("\u00fd", (Object)this, (Object)v23, (long)-6572798075237417047L, (long)var3_3);
                if (lK.z) {
                }
                // pseudo: GOTO lbl123
                v25 = new Object[2];
                v25[1] = "  -> no swap: hasItem(END_CRYSTAL)=true (main/offhand), claimSlot=%d".formatted(new Object[]{(int)var24_14});
                v25[0] = var17_10;
                StringDecryptor.a("r", (Object)v25, (long)-6595791147275629922L, (long)var3_3);
                // pseudo: GOTO lbl123
                if (true) { // pseudo catch (MatchException v26)
                    throw v26;
                }
lbl123:
                // 2 sources

                if (var24_14 == -1) return;
                Object[] v27 = new Object[4];
                v27[3] = (int)var24_14;
                v27[2] = var13_8;
                v27[1] = 25;
                v27[0] = this.a;
                ty_.a(v27);
                return;
lbl133:
                // 1 sources

                v28 = new Object[2];
                v28[1] = 100.0;
                v28[0] = var15_9;
                if (this.ae.a(v28)) {
                    v29 = new Object[2];
                    v29[1] = var19_11;
                    v29[0] = Items.END_CRYSTAL;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)v29, (long)-6524261310745526749L, (long)var3_3);
                    return;
                }
                if (lK.z == false) return;
                v30 = new Object[2];
                v30[1] = "  -> no swap: throttled, swapTimer=%dms < 100ms".formatted(new Object[]{this.ae.b(new Object[0])});
                v30[0] = var17_10;
                StringDecryptor.a("r", (Object)v30, (long)-6595791147275629922L, (long)var3_3);
                return;
            }
            case 3: {
                v31 = this;
                if (v31.aa != null) { /* pseudo: GOTO lbl178 */ }
                Object[] v34 = new Object[2];
                v34[1] = "  -> no swap: bpRot=null, releasing lock";
                v34[0] = var17_10;
                StringDecryptor.a("r", (Object)v34, (long)-6595791147275629922L, (long)var3_3);
                v35 = new Object[2];
                v35[1] = var5_4;
                v35[0] = this.a;
                ty_.a(v35);
                return;
                if (true) { // pseudo catch (MatchException v36)
                    throw v36;
                }
lbl178:
                // 1 sources

                if (g4.l.player.getMainHandItem().getItem() == Items.OBSIDIAN) {
                    v37 = new Object[2];
                    v37[1] = "  -> no swap: already holding obsidian";
                    v37[0] = var17_10;
                    StringDecryptor.a("r", (Object)v37, (long)-6595791147275629922L, (long)var3_3);
                    v38 = new Object[4];
                    v38[3] = g4.l.player.getInventory().getSelectedSlot();
                    v38[2] = var13_8;
                    v38[1] = 25;
                    v38[0] = this.a;
                    ty_.a(v38);
                    return;
                }
            }
            v39 = new Object[2];
            v39[1] = this.D.d(new Object[0]) * 50.0;
            v39[0] = var15_9;
            if (this.ag.a(v39)) {
            }
            // pseudo: GOTO lbl225
            v41 = this;
            v43 = new Object[2];
            v43[1] = var19_11;
            v43[0] = Items.OBSIDIAN;
            if (StringDecryptor.a("\u00fd", (Object)v41, (Object)v43, (long)-6524261310745526749L, (long)var3_3) == false) return;
            this.ag.a(new Object[0]);
            this.D.e(new Object[0]);
            return;
            if (true) { // pseudo catch (MatchException v45)
                throw v45;
            }
lbl225:
            // 1 sources

            if (lK.z == false) return;
            Object[] v46 = new Object[2];
            v46[1] = "  -> no swap: bp throttled, bpSwapTimer=%dms".formatted(new Object[]{this.ag.b(new Object[0])});
            v46[0] = var17_10;
            StringDecryptor.a("r", (Object)v46, (long)-6595791147275629922L, (long)var3_3);
            return;
        }
        Object[] v47 = new Object[2];
        v47[1] = "  -> no swap: phase not a place phase, releasing lock";
        v47[0] = var17_10;
        StringDecryptor.a("r", (Object)v47, (long)-6595791147275629922L, (long)var3_3);
        Object[] v48 = new Object[2];
        v48[1] = var5_4;
        v48[0] = this.a;
        ty_.a(v48);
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = cb ^ l) ^ 0x1A338C8EC9E8L;
        CallSite callSite = StringDecryptor.a("r", (long)2699256957081314083L, (long)l);
        this.U.clear();
        CallSite callSite2 = callSite;
        Iterator<Entity> iterator = g4.l.level.entitiesForRendering().iterator();
        block5: while (true) {
            Object object = iterator.hasNext();
            while (object != 0) {
                block18: {
                    CallSite callSite3;
                    LivingEntity livingEntity;
                    block17: {
                        Entity entity;
                        Entity entity2 = entity = iterator.next();
                        if (callSite2 != false) {
                            object = entity2 instanceof LivingEntity;
                            if (l < 0L) continue;
                            if (object == 0) continue block5;
                            entity2 = entity;
                        }
                        livingEntity = (LivingEntity)entity2;
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = entity;
                        objectArray2[0] = l10;
                        object = this.Q.b(objectArray2);
                        callSite3 = callSite2;
                        if (l > 0L) {
                            if (callSite3 != false) {
                                if (object == 0 && l > 0L) continue block5;
                                float f = entity.distanceTo(g4.l.player) - this.L.a(new Object[0]).floatValue();
                                object = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
                            }
                            callSite3 = callSite2;
                        }
                        if (l > 0L) {
                            if (callSite3 != false) {
                                if (object > 0 && l > 0L) continue block5;
                                object = livingEntity.isDeadOrDying();
                            }
                            callSite3 = callSite2;
                        }
                        if (l < 0L) break block17;
                        if (callSite3 != false) {
                            if (object != 0) continue block5;
                            float f = livingEntity.getHealth() + livingEntity.getAbsorptionAmount() - 0.0f;
                            object = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
                        }
                        if (l <= 0L) break block18;
                        callSite3 = callSite2;
                    }
                    if (callSite3 != false) {
                        if (object <= 0 && l > 0L) continue block5;
                        this.U.add(livingEntity);
                    }
                    object = callSite2;
                }
                if (l <= 0L) continue;
                if (object == 0) break block5;
                continue block5;
            }
            break;
        }
    }

    /*
     * Handled impossible loop by adding 'first' condition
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
    // removed duplicate method

    /*
     * Exception decompiling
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

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    // removed duplicate method
    private void l(Object[] objectArray) {
        block13: {
            Object object;
            KeyBindingAccessor keyBindingAccessor;
            int n;
            long l;
            gH gH2;
            block14: {
                block15: {
                    KeyMapping keyMapping = (KeyMapping)objectArray[0];
                    g5 g52 = (g5)objectArray[1];
                    gH2 = (gH)objectArray[2];
                    long l10 = (Long)objectArray[3];
                    long l11 = l10 = cb ^ l10;
                    long l12 = l11 ^ 0x2A6DB9C84CECL;
                    l = l11 ^ 0x3ECB5BF3A3EDL;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l12;
                    n = g52.a(objectArray2);
                    CallSite callSite = StringDecryptor.a("r", (long)8836553622640071144L, (long)l10);
                    int n10 = n;
                    if (callSite == false) {
                        try {
                            if (n10 <= 0) break block13;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        keyBindingAccessor = (KeyBindingAccessor)((Object)keyMapping);
                        object = callSite;
                        if (l10 <= 0L) break block14;
                        if (object != false) break block15;
                        n10 = keyBindingAccessor.getClickCount();
                    }
                    if (n10 != 0) break block13;
                    mY.D = System.currentTimeMillis();
                    keyBindingAccessor = (KeyBindingAccessor)((Object)keyMapping);
                }
                object = n;
            }
            keyBindingAccessor.setClickCount((int)object);
            gH2.a(new Object[0]);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l;
            objectArray3[0] = n;
            this.ad.a(objectArray3);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private void m(Object[] objectArray) {
        AABB aABB = (AABB)objectArray[0];
        double d = (Double)objectArray[1];
        this.a.B.p = aABB;
        this.a.B.q = d;
        this.a.B.t.a(new Object[0]);
    }

    private void n(Object[] objectArray) {
        this.a.B.p = null;
        this.a.B.r = null;
        this.a.B.s = null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void o(Object[] objectArray) {
        block12: {
            long l = (Long)objectArray[0];
            long l10 = (l = cb ^ l) ^ 0x2BB7658815A6L;
            CallSite callSite = StringDecryptor.a("r", (long)5036429054384735154L, (long)l);
            g4 g42 = this;
            if (callSite != false) {
                try {
                    if (g42.aq != aG.UNSNEAK) break block12;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                g42 = this;
            }
            if (callSite != false) {
                try {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = this.G.d(new Object[0]) * 50.0;
                    objectArray2[0] = l10;
                    if (!g42.as.a(objectArray2)) break block12;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                g4.l.options.keyShift.setDown(false);
                this.aq = aG.IDLE;
                g42 = this;
            }
            g42.G.e(new Object[0]);
        }
    }

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void p(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            l = cb ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-3374424012975597699L, (long)l);
            g4 g42 = this;
            if (callSite != false) {
                try {
                    if (g42.aq != aG.SNEAKING) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.F.e(new Object[0]);
                this.aq = aG.UNSNEAK;
                g42 = this;
            }
            g42.as.a(new Object[0]);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void q(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            l = cb ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-5220557134933397030L, (long)l);
            g4 g42 = this;
            if (callSite != false) {
                try {
                    if (g42.aq == aG.IDLE) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                g4.l.options.keyShift.setDown(false);
                g42 = this;
            }
            g42.aq = aG.IDLE;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private /* synthetic */ Boolean lambda$onRotate$2(hc_ hc_2) {
        BlockHitResult blockHitResult;
        BlockHitResult blockHitResult2;
        long l;
        block5: {
            block6: {
                long l10;
                long l11 = l10 = cb ^ 0x6F716A2FB505L;
                long l12 = l11 ^ 0x35B87740CA92L;
                l = l11 ^ 0x36F5A35EBDC2L;
                long l13 = l11 ^ 0xF3815E33DB6L;
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = true;
                objectArray2[2] = hc_2;
                objectArray2[1] = l13;
                objectArray2[0] = lD.b(objectArray);
                blockHitResult2 = va_.b(objectArray2);
                int n = oz_.b();
                try {
                    blockHitResult = blockHitResult2;
                    if (n != 0) break block5;
                }
                catch (MatchException matchException) {
                    try {
                        throw g4.b((Exception)matchException);
                    }
                    catch (MatchException matchException2) {
                        throw g4.b((Exception)matchException2);
                    }
                }
                if (blockHitResult.getType() != HitResult.Type.MISS) break block6;
                return false;
            }
            blockHitResult = this.Z;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = blockHitResult2;
        objectArray[0] = blockHitResult;
        return jX.a(objectArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private /* synthetic */ Boolean lambda$onRotate$1(hc_ hc_2) {
        BlockHitResult blockHitResult;
        BlockHitResult blockHitResult2;
        long l;
        block5: {
            block6: {
                long l10;
                long l11 = l10 = cb ^ 0x393FFABFC44CL;
                long l12 = l11 ^ 0x63F6E7D0BBDBL;
                l = l11 ^ 0x60BB33CECC8BL;
                long l13 = l11 ^ 0x597685734CFFL;
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = true;
                objectArray2[2] = hc_2;
                objectArray2[1] = l13;
                objectArray2[0] = lD.b(objectArray);
                blockHitResult2 = va_.b(objectArray2);
                int n = oz_.c();
                try {
                    blockHitResult = blockHitResult2;
                    if (n == 0) break block5;
                }
                catch (MatchException matchException) {
                    try {
                        throw g4.b((Exception)matchException);
                    }
                    catch (MatchException matchException2) {
                        throw g4.b((Exception)matchException2);
                    }
                }
                if (blockHitResult.getType() != HitResult.Type.MISS) break block6;
                return false;
            }
            blockHitResult = this.Y;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = blockHitResult2;
        objectArray[0] = blockHitResult;
        return jX.a(objectArray);
    }

    private static /* synthetic */ Boolean lambda$onRotate$0(hc_ hc_2) {
        long l;
        long l10 = l = cb ^ 0x468647EEA50DL;
        long l11 = l10 ^ 0x4F03B306D24DL;
        long l12 = l10 ^ 0x33AE67B661F0L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = false;
        objectArray2[2] = l11;
        objectArray2[1] = hc_2;
        objectArray2[0] = lD.a(objectArray);
        return s_.a(objectArray2) instanceof EntityHitResult;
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

