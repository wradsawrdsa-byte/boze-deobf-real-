/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.BooleanOption;
import dev.boze.client.Boze;
import dev.boze.client.DoubleOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.RotationEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.b8;
import dev.boze.client.cg_;
import dev.boze.client.ch_;
import dev.boze.client.d1;
import dev.boze.client.d2;
import dev.boze.client.d3;
import dev.boze.client.dN;
import dev.boze.client.dZ;
import dev.boze.client.f4;
import dev.boze.client.gE;
import dev.boze.client.gH;
import dev.boze.client.gc_;
import dev.boze.client.gt_;
import dev.boze.client.hb_;
import dev.boze.client.hc_;
import dev.boze.client.hd_;
import dev.boze.client.jX;
import dev.boze.client.jY;
import dev.boze.client.kd_;
import dev.boze.client.lD;
import dev.boze.client.lc_;
import dev.boze.client.md_;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.mixin.LivingEntityAccessor;
import dev.boze.client.r1;
import dev.boze.client.rI;
import dev.boze.client.rq_;
import dev.boze.client.sE;
import dev.boze.client.s_;
import dev.boze.client.st_;
import dev.boze.client.t6;
import dev.boze.client.tE;
import dev.boze.client.tX;
import dev.boze.client.tl_;
import dev.boze.client.tm_;
import dev.boze.client.tr_;
import dev.boze.client.ty_;
import dev.boze.client.uA;
import dev.boze.client.uC;
import dev.boze.client.uE;
import dev.boze.client.uZ;
import dev.boze.client.va_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class mT
extends Module {
    public static final mT x;
    public static boolean y;
    private String z;
    private String A;
    private String B;
    private String C;
    private int D;
    private Boolean E;
    private Boolean F;
    private Long G;
    private Integer H;
    private final uA I;
    public final uC J;
    private final tE K;
    public final rq_ L;
    private final ModeOption M;
    private final BooleanOption N;
    private final IntOption O;
    private final DoubleOption P;
    private final DoubleOption Q;
    private final ModeOption R;
    private final BooleanOption S;
    private final BooleanOption T;
    private final IntOption U;
    private final BooleanOption V;
    public final rI W;
    public final List X;
    private int Y;
    private final Timer Z;
    private boolean aa;
    private final Timer ab;
    private final Timer ac;
    private final Timer ad;
    private int ae;
    private BlockHitResult af;
    private BlockHitResult ag;
    private hc_ ah;
    private hc_ ai;
    private final Timer aj;
    private static final long bb;
    private static final Map fb;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        l = bb ^ l;
        if (!y) return;
        if (mT.l.player == null) {
            return;
        }
        try {
            System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/mT.a>" + mT.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mT.a>" + string);
            return;
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object[] v11 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object[] v8 = new Object[0];
        Object v9 = null;
        String var2_2 = null;
        long var3_3 = 0L;
        long var5_4 = 0L;
        Object var7_5 = null;
        block26: {
            block27: {
                var2_2 = (String)var1_1[0];
                var3_3 = (Long)var1_1[1];
                var5_4 = (var3_3 = mT.bb ^ var3_3) ^ 10922638440441L;
                var7_5 = StringDecryptor.a("r", (long)-7906660124558438294L, (long)var3_3);
                if (!mT.y) {
                    return;
                }
                v0 = var2_2;
                v1 = var7_5;
                if (var3_3 >= 0L) {
                    if (v1 != null) {
                        block22: {
                            block25: {
                                block23: {
                                    block24: {
                                        try {
                                            if (v0 != null) break block22;
                                        }
                                        catch (MatchException v2) {
                                            throw v2;
                                        }
                                        catch (MatchException v3) {
                                            throw v3;
                                        }
                                        v4 = this;
                                        if (var3_3 < 0L) break block23;
                                        v5 = v4.z;
                                        if (var7_5 == null) break block24;
                                        if (v5 == null) break block25;
                                        v5 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mT.b>" + this.z + ")";
                                    }
                                    v8 = new Object[2];
                                    v8[1] = var5_4;
                                    v8[0] = v5;
                                    StringDecryptor.a("r", (Object)v8, (long)-7928021082381117147L, (long)var3_3);
                                    v4 = this;
                                }
                                v4.z = null;
                            }
                            return;
                        }
                        v0 = var2_2;
                    }
                    v1 = var7_5;
                }
                if (var3_3 <= 0L) { /* pseudo: GOTO lbl52 */ }
                if (v1 == null) break block27;
                try {
                    v1 = this.z;
lbl52:
                    // 2 sources

                    if (v0.equals(v1)) break block26;
                }
                catch (MatchException v9) {
                    throw v9;
                }
                catch (MatchException v10) {
                    throw v10;
                }
                v0 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mT.b>" + var2_2;
            }
            v11 = new Object[2];
            v11[1] = var5_4;
            v11[0] = v0;
            StringDecryptor.a("r", (Object)v11, (long)-7928021082381117147L, (long)var3_3);
            this.z = var2_2;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object[] v11 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object[] v8 = new Object[0];
        Object v9 = null;
        String var2_3 = null;
        long var3_2 = 0L;
        long var5_4 = 0L;
        Object var7_5 = null;
        block26: {
            block27: {
                var3_2 = (Long)var1_1[0];
                var2_3 = (String)var1_1[1];
                var5_4 = (var3_2 = mT.bb ^ var3_2) ^ 53662482145186L;
                var7_5 = StringDecryptor.a("r", (long)-423655422392092623L, (long)var3_2);
                if (!mT.y) {
                    return;
                }
                v0 = var2_3;
                v1 = var7_5;
                if (var3_2 >= 0L) {
                    if (v1 != null) {
                        block22: {
                            block25: {
                                block23: {
                                    block24: {
                                        try {
                                            if (v0 != null) break block22;
                                        }
                                        catch (MatchException v2) {
                                            throw v2;
                                        }
                                        catch (MatchException v3) {
                                            throw v3;
                                        }
                                        v4 = this;
                                        if (var3_2 < 0L) break block23;
                                        v5 = v4.A;
                                        if (var7_5 == null) break block24;
                                        if (v5 == null) break block25;
                                        v5 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mT.c>" + this.A + ")";
                                    }
                                    v8 = new Object[2];
                                    v8[1] = var5_4;
                                    v8[0] = v5;
                                    StringDecryptor.a("r", (Object)v8, (long)-459019762923867778L, (long)var3_2);
                                    v4 = this;
                                }
                                v4.A = null;
                            }
                            return;
                        }
                        v0 = var2_3;
                    }
                    v1 = var7_5;
                }
                if (var3_2 < 0L) { /* pseudo: GOTO lbl52 */ }
                if (v1 == null) break block27;
                try {
                    v1 = this.A;
lbl52:
                    // 2 sources

                    if (v0.equals(v1)) break block26;
                }
                catch (MatchException v9) {
                    throw v9;
                }
                catch (MatchException v10) {
                    throw v10;
                }
                v0 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mT.c>" + var2_3;
            }
            v11 = new Object[2];
            v11[1] = var5_4;
            v11[0] = v0;
            StringDecryptor.a("r", (Object)v11, (long)-459019762923867778L, (long)var3_2);
            this.A = var2_3;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object[] v11 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object[] v8 = new Object[0];
        Object v9 = null;
        long var2_2 = 0L;
        String var4_3 = null;
        long var5_4 = 0L;
        Object var7_5 = null;
        block26: {
            block27: {
                var2_2 = (Long)var1_1[0];
                var4_3 = (String)var1_1[1];
                var5_4 = (var2_2 = mT.bb ^ var2_2) ^ 55497221189096L;
                var7_5 = StringDecryptor.a("r", (long)-4011338288497522053L, (long)var2_2);
                if (!mT.y) {
                    return;
                }
                v0 = var4_3;
                v1 = var7_5;
                if (var2_2 > 0L) {
                    if (v1 != null) {
                        block22: {
                            block25: {
                                block23: {
                                    block24: {
                                        try {
                                            if (v0 != null) break block22;
                                        }
                                        catch (MatchException v2) {
                                            throw v2;
                                        }
                                        catch (MatchException v3) {
                                            throw v3;
                                        }
                                        v4 = this;
                                        if (var2_2 <= 0L) break block23;
                                        v5 = v4.B;
                                        if (var7_5 == null) break block24;
                                        if (v5 == null) break block25;
                                        v5 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mT.d>" + this.B + ")";
                                    }
                                    v8 = new Object[2];
                                    v8[1] = var5_4;
                                    v8[0] = v5;
                                    StringDecryptor.a("r", (Object)v8, (long)-3752842908466560204L, (long)var2_2);
                                    v4 = this;
                                }
                                v4.B = null;
                            }
                            return;
                        }
                        v0 = var4_3;
                    }
                    v1 = var7_5;
                }
                if (var2_2 <= 0L) { /* pseudo: GOTO lbl52 */ }
                if (v1 == null) break block27;
                try {
                    v1 = this.B;
lbl52:
                    // 2 sources

                    if (v0.equals(v1)) break block26;
                }
                catch (MatchException v9) {
                    throw v9;
                }
                catch (MatchException v10) {
                    throw v10;
                }
                v0 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mT.d>" + var4_3;
            }
            v11 = new Object[2];
            v11[1] = var5_4;
            v11[0] = v0;
            StringDecryptor.a("r", (Object)v11, (long)-3752842908466560204L, (long)var2_2);
            this.B = var4_3;
        }
    }

    private void e(Object[] objectArray) {
        block9: {
            String string;
            block8: {
                boolean bl;
                long l;
                long l10;
                block6: {
                    block7: {
                        l10 = (Long)objectArray[0];
                        string = (String)objectArray[1];
                        l = (l10 = bb ^ l10) ^ 0x58353D0739AEL;
                        CallSite callSite = StringDecryptor.a("r", (long)6634566790343958077L, (long)l10);
                        bl = y;
                        if (callSite == null) break block6;
                        if (bl) break block7;
                        return;
                    }
                    if (l10 <= 0L) break block8;
                    bl = Objects.equals(string, this.C);
                }
                if (bl) break block9;
                String string2 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mT.e>" + string;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l;
                objectArray2[0] = string2;
                StringDecryptor.a("r", (Object)objectArray2, (long)6894257925747988338L, (long)l10);
            }
            this.C = string;
        }
    }
    // removed duplicate method

    public mT() {
        long l;
        long l10 = l = bb ^ 0x22B82CF33E9BL;
        long l11 = l10 ^ 0x294D8F8EE726L;
        long l12 = l10 ^ 0x316771871568L;
        long l13 = l10 ^ 0x7F1B5B0D477CL;
        super("Scaffold", "Places blocks under you\nEverything ghost mode does is possible in vanilla\nHowever, the nature of Scaffold is rather blatant\nEspecially with AntiCheat -> GhostRotate -> Normal\nUsing GhostRotate -> Mouse is recommended\nIf you want a truly ghost Scaffold, try AutoBridge\n", ModuleCategory.Misc, l12);
        this.z = null;
        this.A = null;
        this.B = null;
        this.C = null;
        this.D = Integer.MIN_VALUE;
        this.E = null;
        this.F = null;
        this.G = null;
        this.H = null;
        this.I = new uA();
        this.J = new uC();
        this.K = new tE(this, 20);
        this.L = new rq_("Blocks", "Blocks to filter");
        this.M = new ModeOption("Filter", cg_.Off, "Block filter\nTo control which blocks are filtered:\n - Add block: .scaffold add <block name>\n - Remove block: .scaffold del <block name>\n - List blocks: .scaffold list\n - Clear blocks: .scaffold clear");
        this.N = new BooleanOption("Strict", false, "Only place under player");
        this.O = new IntOption("HoldRot", 10, 0, 100, 1, "Amount of ticks to hold rotation for after placing\nRotating back and forth to place is detectable\nHolding rotations prevents such detection\n", this.J::b);
        this.P = new DoubleOption("Delay", 1.5, 0.0, 3.5, 0.5, "Block placement delay", this.J::b);
        this.Q = new DoubleOption("Expand", 1.0, 0.0, 6.0, 0.1, "Blocks to expand forward", this.J::a);
        this.R = new ModeOption("Tower", ch_.Strict, "Mode for Tower (go up faster)\n - Off: Don't tower\n - Normal: Normal tower for NCP\n - Fast: Fast tower for NCP without strict timer checks\n - Strict: Strict tower, for 2b2t\n", this.J::a);
        this.S = new BooleanOption("Center", true, "Center when towering", this.J::a);
        this.T = new BooleanOption("Safe", true, "Prevent walking off edges");
        this.U = new IntOption("SafeDelay", 1, 0, 10, 1, "Safe sneak delay\nWorks backwards\nHigher values = sneak earlier\n", () -> {
            long l = bb ^ 0x60C4FF0E2BAL;
            String string = b8.b();
            try {
                if (this.T.a() == false) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (this.J.b.a() == d1.NCP) return false;
            return true;
        });
        this.V = new BooleanOption("KeepY", false, "Maintain placement Y level");
        this.W = new rI("Down", tl_.b(new Object[]{342}), "Keybind to go down");
        Object[] objectArray = new Object[1];
        objectArray[0] = l13;
        this.X = StringDecryptor.a("r", (Object)objectArray, (long)-3277472698498776410L, (long)l);
        this.Z = new Timer();
        this.ab = new Timer();
        this.ac = new Timer();
        this.ad = new Timer();
        this.ae = 0;
        this.aj = new Timer();
        Boze.d.subscribe(this.I);
        this.p = true;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l11;
        objectArray2[0] = dZ.Mouse;
        this.J.d.a(objectArray2);
        this.j(new Object[]{this.I.a(new Object[0])});
    }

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
    @EventHandler
    public void a(RotationEvent rotationEvent) {
        long l;
        long l10 = l = bb ^ 0x2CB5A68BCDDL;
        long l11 = l10 ^ 0x5CD7EFB74BF2L;
        long l12 = l10 ^ 0x1A5D6791B1FAL;
        long l13 = l10 ^ 0x49CF3400D754L;
        long l14 = l10 ^ 0x12841D60D005L;
        long l15 = l10 ^ 0x5F21A08E7648L;
        String string = b8.b();
        if (this.J.b()) {
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = this.J.d(new Object[0]);
        objectArray2[1] = l13;
        objectArray2[0] = this.J.a((Object[])objectArray).interactMode;
        if (rotationEvent.b(objectArray2)) {
            return;
        }
        if (mT.l.player.isFallFlying()) {
            return;
        }
        if (this.ae > 0) {
            --this.ae;
            return;
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l12;
        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)5980978578651451459L, (long)l) == false) {
            return;
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l14;
        CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)6014211554941840178L, (long)l);
        if (callSite == -1) {
            return;
        }
        try {
            if (this.af == null) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!this.J.d(new Object[0])) return;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = this.af.getLocation();
        objectArray5[0] = l15;
        rotationEvent.c(objectArray5);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gt_ gt_2) {
        block21: {
            block22: {
                block20: {
                    long l = bb ^ 0x1630E6544BCL;
                    long l10 = l ^ 0x39360124629BL;
                    String string = b8.b();
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    try {
                        if (!r1.a(objectArray)) break block20;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (!this.J.b()) break block22;
                }
                return;
            }
            if (mT.l.player.isFallFlying()) {
                return;
            }
            if (this.R.a() == ch_.Strict) {
                Minecraft minecraft;
                try {
                    minecraft = l;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (!minecraft.options.keyJump.isDown()) break block21;
                ((LivingEntityAccessor)((Object)mT.l.player)).setJumpCooldown(0);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gE gE2) {
        long l;
        block35: {
            long l10;
            long l11 = l10 = bb ^ 0x5FB0A6C9C142L;
            long l12 = l11 ^ 0x4FFFE1C1AD9AL;
            long l13 = l11 ^ 0x1470D0759A61L;
            l = l11 ^ 0x2AF20D89204EL;
            long l14 = l11 ^ 0x24783A997D18L;
            long l15 = l11 ^ 0x2C1750928CC7L;
            String string = b8.b();
            if (this.J.a()) {
                return;
            }
            if (mT.l.player.isFallFlying()) {
                return;
            }
            if (this.ah != null) {
                block33: {
                    CallSite callSite;
                    block34: {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l12;
                        callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)3380401154377307821L, (long)l10);
                        try {
                            if (callSite == -1) break block33;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        int n = mT.l.player.getInventory().getSelectedSlot();
                        if (n == callSite) {
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = "holding slot " + (int)callSite;
                            objectArray2[0] = l13;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)3403379970124011367L, (long)l10);
                            Object[] objectArray3 = new Object[4];
                            objectArray3[3] = (int)callSite;
                            objectArray3[2] = l15;
                            objectArray3[1] = 20;
                            objectArray3[0] = this;
                            ty_.a(objectArray3);
                            return;
                        }
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = this.J.i.d(new Object[0]) * 50.0;
                        objectArray4[0] = l14;
                        boolean bl = this.ac.a(objectArray4);
                        try {
                            if (!bl) break block34;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray5 = new Object[4];
                        objectArray5[3] = (int)callSite;
                        objectArray5[2] = l15;
                        objectArray5[1] = 20;
                        objectArray5[0] = this;
                        boolean bl2 = ty_.a(objectArray5);
                        if (!bl2) {
                            Object[] objectArray6 = new Object[2];
                            objectArray6[1] = "hotbar switch refused for slot " + (int)callSite + " (another module is holding priority)";
                            objectArray6[0] = l13;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)3403379970124011367L, (long)l10);
                            return;
                        }
                        Object[] objectArray7 = new Object[2];
                        objectArray7[1] = "switching to slot " + (int)callSite;
                        objectArray7[0] = l13;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)3403379970124011367L, (long)l10);
                        this.ac.a(new Object[0]);
                        this.J.i.e(new Object[0]);
                        return;
                    }
                    double d = this.J.i.d(new Object[0]) * 50.0;
                    CallSite callSite2 = callSite;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = "waiting on SwapDelay setting before switching to slot " + (int)callSite2 + " (" + d + "ms)";
                    objectArray[0] = l13;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)3403379970124011367L, (long)l10);
                    return;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = "rotation ready but no valid block in inventory to switch to";
                objectArray[0] = l13;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)3403379970124011367L, (long)l10);
                return;
            }
            if (this.C != null) {
                try {
                    if ("idle (no rotation)".equals(this.C)) break block35;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = "idle (no rotation)";
                objectArray[0] = l13;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)3403379970124011367L, (long)l10);
            }
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = this;
        ty_.a(objectArray);
        this.ac.a(new Object[0]);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=100)
    public void a(gH var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v101 = null;
        Object v104 = null;
        Object v106 = null;
        Object v107 = null;
        Object v109 = null;
        Object v110 = null;
        Object v111 = null;
        Object v112 = null;
        Object v114 = null;
        Object v115 = null;
        Object[] v116 = new Object[0];
        Object[] v117 = new Object[0];
        Object[] v118 = new Object[0];
        Object[] v119 = new Object[0];
        Object[] v12 = new Object[0];
        Object v120 = null;
        Object v121 = null;
        Object v122 = null;
        Object v123 = null;
        Object v126 = null;
        Object[] v127 = new Object[0];
        Object[] v128 = new Object[0];
        Object v129 = null;
        Object[] v13 = new Object[0];
        Object v130 = null;
        Object v131 = null;
        boolean v132 = false;
        Object[] v133 = new Object[0];
        Object v135 = null;
        Object v136 = null;
        Object v137 = null;
        Object v14 = null;
        boolean v140 = false;
        Object v141 = null;
        Object[] v142 = new Object[0];
        Object[] v143 = new Object[0];
        Object[] v144 = new Object[0];
        Object[] v145 = new Object[0];
        Object[] v147 = new Object[0];
        Object v148 = null;
        Object[] v149 = new Object[0];
        Object[] v15 = new Object[0];
        Object v16 = null;
        Object v19 = null;
        Object v2 = null;
        Object v21 = null;
        Object v22 = null;
        Object[] v23 = new Object[0];
        Object[] v24 = new Object[0];
        Object v25 = null;
        Object v26 = null;
        Object[] v27 = new Object[0];
        Object[] v28 = new Object[0];
        boolean v3 = false;
        Object[] v30 = new Object[0];
        Object v31 = null;
        Object[] v32 = new Object[0];
        Object v33 = null;
        Object[] v35 = new Object[0];
        Object[] v37 = new Object[0];
        Object v38 = null;
        Object[] v39 = new Object[0];
        Object[] v4 = new Object[0];
        Object v40 = null;
        Object[] v42 = new Object[0];
        Object v43 = null;
        Object[] v44 = new Object[0];
        Object v46 = null;
        Object v47 = null;
        Object[] v48 = new Object[0];
        Object[] v49 = new Object[0];
        Object[] v50 = new Object[0];
        Object v51 = null;
        Object[] v55 = new Object[0];
        Object v56 = null;
        Object v57 = null;
        Object v59 = null;
        Object[] v6 = new Object[0];
        Object[] v60 = new Object[0];
        Object[] v61 = new Object[0];
        Object[] v62 = new Object[0];
        Object[] v63 = new Object[0];
        Object v65 = null;
        Object[] v68 = new Object[0];
        Object[] v69 = new Object[0];
        Object[] v7 = new Object[0];
        Object v70 = null;
        Object v71 = null;
        Object[] v73 = new Object[0];
        Object[] v74 = new Object[0];
        Object[] v75 = new Object[0];
        Object v76 = null;
        Object[] v77 = new Object[0];
        Object[] v78 = new Object[0];
        Object v79 = null;
        Object v8 = null;
        Object[] v81 = new Object[0];
        Object v82 = null;
        Object[] v83 = new Object[0];
        Object[] v84 = new Object[0];
        Object v86 = null;
        Object v89 = null;
        Object v9 = null;
        Object v92 = null;
        Object v95 = null;
        Object v98 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        long var20_11 = 0L;
        long var22_12 = 0L;
        long var24_13 = 0L;
        long var26_14 = 0L;
        long var28_15 = 0L;
        long var2_2 = 0L;
        long var30_16 = 0L;
        long var32_17 = 0L;
        long var34_18 = 0L;
        long var36_19 = 0L;
        long var38_20 = 0L;
        long var40_21 = 0L;
        long var42_22 = 0L;
        long var44_23 = 0L;
        long var46_24 = 0L;
        long var48_25 = 0L;
        long var4_3 = 0L;
        long var50_26 = 0L;
        long var52_27 = 0L;
        long var54_28 = 0L;
        long var56_29 = 0L;
        Object var58_30 = null;
        Object var59_31 = null;
        Object var59_32 = null;
        Object var60_33 = null;
        Object var60_34 = null;
        Object var61_35 = null;
        Object var61_36 = null;
        Object var62_37 = null;
        String var63_38 = null;
        Object var63_39 = null;
        Object var64_45 = null;
        Object var65_40 = null;
        Object var66_41 = null;
        Object var67_42 = null;
        Object var68_43 = null;
        Object var69_44 = null;
        long var6_4 = 0L;
        Object var70_46 = null;
        Object var72_47 = null;
        Object var73_48 = null;
        Object var74_49 = null;
        long var8_5 = 0L;
        block269: {
            block290: {
                block288: {
                    block289: {
                        block267: {
                            block266: {
                                block265: {
                                    block261: {
                                        block262: {
                                            block286: {
                                                block287: {
                                                    block264: {
                                                        block263: {
                                                            block271: {
                                                                block283: {
                                                                    block284: {
                                                                        block285: {
                                                                            block281: {
                                                                                block282: {
                                                                                    block260: {
                                                                                        block259: {
                                                                                            block256: {
                                                                                                block277: {
                                                                                                    block280: {
                                                                                                        block278: {
                                                                                                            block279: {
                                                                                                                block257: {
                                                                                                                    block276: {
                                                                                                                        block255: {
                                                                                                                            block273: {
                                                                                                                                block274: {
                                                                                                                                    block275: {
                                                                                                                                        block272: {
                                                                                                                                            block253: {
                                                                                                                                                block252: {
                                                                                                                                                    block251: {
                                                                                                                                                        block250: {
                                                                                                                                                            block248: {
                                                                                                                                                                block270: {
                                                                                                                                                                    v0 = var2_2 = mT.bb ^ 67630415868722L;
                                                                                                                                                                    var4_3 = v0 ^ 21518974246317L;
                                                                                                                                                                    var6_4 = v0 ^ 55227698561289L;
                                                                                                                                                                    var8_5 = v0 ^ 53935223642510L;
                                                                                                                                                                    var10_6 = v0 ^ 54149271194000L;
                                                                                                                                                                    var12_7 = v0 ^ 15053329331931L;
                                                                                                                                                                    var14_8 = v0 ^ 65296718412679L;
                                                                                                                                                                    var16_9 = v0 ^ 77008476958055L;
                                                                                                                                                                    var18_10 = v0 ^ 77287713754984L;
                                                                                                                                                                    var20_11 = v0 ^ 62662969425718L;
                                                                                                                                                                    var22_12 = v0 ^ 12030874775120L;
                                                                                                                                                                    var24_13 = v0 ^ 109533933732893L;
                                                                                                                                                                    var26_14 = v0 ^ 6723694668808L;
                                                                                                                                                                    var28_15 = v0 ^ 13347596973563L;
                                                                                                                                                                    var30_16 = v0 ^ 44854422182764L;
                                                                                                                                                                    var32_17 = v0 ^ 66380372395557L;
                                                                                                                                                                    var34_18 = v0 ^ 76537864903951L;
                                                                                                                                                                    var36_19 = v0 ^ 56313122364319L;
                                                                                                                                                                    var38_20 = v0 ^ 1307460370242L;
                                                                                                                                                                    var40_21 = v0 ^ 41058494446829L;
                                                                                                                                                                    var42_22 = v0 ^ 16598629146356L;
                                                                                                                                                                    var44_23 = v0 ^ 65627235944550L;
                                                                                                                                                                    var46_24 = v0 ^ 91413320917342L;
                                                                                                                                                                    var48_25 = v0 ^ 42168057629750L;
                                                                                                                                                                    var50_26 = v0 ^ 81841316789120L;
                                                                                                                                                                    var52_27 = v0 ^ 50359194197994L;
                                                                                                                                                                    var54_28 = v0 ^ 33781536591389L;
                                                                                                                                                                    var56_29 = v0 ^ 78626342595674L;
                                                                                                                                                                    var58_30 = b8.b();
                                                                                                                                                                    try {
                                                                                                                                                                        if (this.J.c.a().booleanValue()) {
                                                                                                                                                                        }
                                                                                                                                                                        // pseudo: GOTO lbl_1000
                                                                                                                                                                    }
                                                                                                                                                                    catch (MatchException v1) {
                                                                                                                                                                        throw v1;
                                                                                                                                                                    }
                                                                                                                                                                    catch (MatchException v2) {
                                                                                                                                                                        throw v2;
                                                                                                                                                                    }
                                                                                                                                                                    if (this.J.a()) {
                                                                                                                                                                        v3 = true;
                                                                                                                                                                    } else lbl_1000:
                                                                                                                                                                    // 2 sources

                                                                                                                                                                    {
                                                                                                                                                                        v3 = false;
                                                                                                                                                                    }
                                                                                                                                                                    v4 = new Object[2];
                                                                                                                                                                    v4[1] = var28_15;
                                                                                                                                                                    v4[0] = v3;
                                                                                                                                                                    if (lc_.a(v4) != false) return;
                                                                                                                                                                    v6 = new Object[1];
                                                                                                                                                                    v6[0] = var24_13;
                                                                                                                                                                    v7 = new Object[3];
                                                                                                                                                                    v7[2] = this.J.d(new Object[0]);
                                                                                                                                                                    v7[1] = this.J.a((Object[])v6).type;
                                                                                                                                                                    v7[0] = var32_17;
                                                                                                                                                                    if (var1_1.b(v7)) {
                                                                                                                                                                        return;
                                                                                                                                                                    }
                                                                                                                                                                    break block270;
                                                                                                                                                                    if (true) { // pseudo catch (MatchException v8)
                                                                                                                                                                        throw v8;
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                if (mT.l.player.isFallFlying()) {
                                                                                                                                                                    return;
                                                                                                                                                                }
                                                                                                                                                                if (this.T.a().booleanValue()) {
                                                                                                                                                                    v9 = this.J;
                                                                                                                                                                    if (v9.b.a() == d1.NCP) break block248;
                                                                                                                                                                    v12 = new Object[2];
                                                                                                                                                                    v12[1] = (int)this.U.a(new Object[0]);
                                                                                                                                                                    v12[0] = var36_19;
                                                                                                                                                                    v13 = new Object[2];
                                                                                                                                                                    v13[1] = sE.a(v12);
                                                                                                                                                                    v13[0] = var4_3;
                                                                                                                                                                    tm_.a(v13);
                                                                                                                                                                    break block248;
                                                                                                                                                                    if (true) { // pseudo catch (MatchException v14)
                                                                                                                                                                        throw v14;
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            if (!this.J.b()) break block271;
                                                                                                                                                            v15 = new Object[1];
                                                                                                                                                            v15[0] = var48_25;
                                                                                                                                                            this.J.a(v15);
                                                                                                                                                            v16 = this;
                                                                                                                                                            if (v16.ag != null) {
                                                                                                                                                            }
                                                                                                                                                            break block250;
                                                                                                                                                            v19 = this;
                                                                                                                                                            try {
                                                                                                                                                                if (v19.ah != null) break block251;
                                                                                                                                                            }
                                                                                                                                                            catch (MatchException v21) {
                                                                                                                                                                throw v21;
                                                                                                                                                            }
                                                                                                                                                            catch (MatchException v22) {
                                                                                                                                                                throw v22;
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        v23 = new Object[2];
                                                                                                                                                        v23[1] = "no target this tick (target=" + (this.ag == null ? "missing" : "ok") + ", rotation=" + (this.ah == null ? "missing" : "ok") + ")";
                                                                                                                                                        v23[0] = var54_28;
                                                                                                                                                        StringDecryptor.a("\u00fd", (Object)this, (Object)v23, (long)2266690931192634105L, (long)var2_2);
                                                                                                                                                        try {
                                                                                                                                                            v24 = new Object[1];
                                                                                                                                                            v24[0] = var12_7;
                                                                                                                                                            if (this.J.e(v24) != false) return;
                                                                                                                                                        }
                                                                                                                                                        catch (MatchException v25) {
                                                                                                                                                            throw v25;
                                                                                                                                                        }
                                                                                                                                                        catch (MatchException v26) {
                                                                                                                                                            throw v26;
                                                                                                                                                        }
                                                                                                                                                        v27 = new Object[1];
                                                                                                                                                        v27[0] = var42_22;
                                                                                                                                                        this.J.c(v27);
                                                                                                                                                        return;
                                                                                                                                                    }
                                                                                                                                                    v28 = new Object[1];
                                                                                                                                                    v28[0] = var52_27;
                                                                                                                                                    var59_31 = StringDecryptor.a("\u00fd", (Object)this, (Object)v28, (long)2060954017187161309L, (long)var2_2);
                                                                                                                                                    if (var59_31 == this.D) break block252;
                                                                                                                                                    v30 = new Object[2];
                                                                                                                                                    v30[1] = var50_26;
                                                                                                                                                    v30[0] = "block slot resolved to " + (int)var59_31 + " (currently held: " + mT.l.player.getInventory().getSelectedSlot() + ")";
                                                                                                                                                    StringDecryptor.a("r", (Object)v30, (long)2126615279319061852L, (long)var2_2);
                                                                                                                                                    this.D = (int)var59_31;
                                                                                                                                                    break block252;
                                                                                                                                                    if (true) { // pseudo catch (MatchException v31)
                                                                                                                                                        throw v31;
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                if (var59_31 != -1) break block272;
                                                                                                                                                v32 = new Object[2];
                                                                                                                                                v32[1] = "no valid block in inventory (filter rejects everything or inventory empty)";
                                                                                                                                                v32[0] = var54_28;
                                                                                                                                                StringDecryptor.a("\u00fd", (Object)this, (Object)v32, (long)2266690931192634105L, (long)var2_2);
                                                                                                                                                v33 = this;
                                                                                                                                                v35 = new Object[1];
                                                                                                                                                v35[0] = var12_7;
                                                                                                                                                if (v33.J.e(v35)) break block253;
                                                                                                                                                v37 = new Object[1];
                                                                                                                                                v37[0] = var42_22;
                                                                                                                                                this.J.c(v37);
                                                                                                                                                break block253;
                                                                                                                                                if (true) { // pseudo catch (MatchException v38)
                                                                                                                                                    throw v38;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            this.af = null;
                                                                                                                                            this.ag = null;
                                                                                                                                            this.ad.a(new Object[0]);
                                                                                                                                            return;
                                                                                                                                        }
                                                                                                                                        if (mT.l.player.getInventory().getSelectedSlot() == var59_31) break block273;
                                                                                                                                        v39 = new Object[2];
                                                                                                                                        v39[1] = "waiting for hotbar to switch (held slot " + mT.l.player.getInventory().getSelectedSlot() + ", need slot " + (int)var59_31 + ")";
                                                                                                                                        v39[0] = var54_28;
                                                                                                                                        StringDecryptor.a("\u00fd", (Object)this, (Object)v39, (long)2266690931192634105L, (long)var2_2);
                                                                                                                                        v40 = this;
                                                                                                                                        v42 = new Object[1];
                                                                                                                                        v42[0] = var12_7;
                                                                                                                                        if (v40.J.e(v42)) break block274;
                                                                                                                                        break block275;
                                                                                                                                        if (true) { // pseudo catch (MatchException v43)
                                                                                                                                            throw v43;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    v44 = new Object[1];
                                                                                                                                    v44[0] = var42_22;
                                                                                                                                    this.J.c(v44);
                                                                                                                                }
                                                                                                                                this.af = null;
                                                                                                                                this.ag = null;
                                                                                                                                this.ad.a(new Object[0]);
                                                                                                                                return;
                                                                                                                            }
                                                                                                                            if (kd_.x.O != null) break block255;
                                                                                                                            v46 = new hc_(mT.l.player);
                                                                                                                            break block276;
                                                                                                                            if (true) { // pseudo catch (MatchException v47)
                                                                                                                                throw v47;
                                                                                                                            }
                                                                                                                        }
                                                                                                                        v46 = kd_.x.O;
                                                                                                                    }
                                                                                                                    var60_33 = v46;
                                                                                                                    v48 = new Object[1];
                                                                                                                    v48[0] = var44_23;
                                                                                                                    v49 = new Object[4];
                                                                                                                    v49[3] = true;
                                                                                                                    v49[2] = var60_33;
                                                                                                                    v49[1] = var38_20;
                                                                                                                    v49[0] = lD.b(v48);
                                                                                                                    var61_35 = va_.b(v49);
                                                                                                                    v50 = new Object[3];
                                                                                                                    v50[2] = var20_11;
                                                                                                                    v50[1] = var61_35;
                                                                                                                    v50[0] = this.ag;
                                                                                                                    var62_37 = jX.a(v50);
                                                                                                                    if (this.E != null) {
                                                                                                                        v51 = var62_37;
                                                                                                                        if (v51 != this.E) {
                                                                                                                        }
                                                                                                                        break block256;
                                                                                                                    }
                                                                                                                    if (!var62_37) break block257;
                                                                                                                    v55 = new Object[2];
                                                                                                                    v55[1] = var50_26;
                                                                                                                    v55[0] = "crosshair is now on the target (pos=" + String.valueOf(this.ag.getBlockPos()) + " side=" + String.valueOf(this.ag.getDirection()) + ")";
                                                                                                                    StringDecryptor.a("r", (Object)v55, (long)2126615279319061852L, (long)var2_2);
                                                                                                                    break block277;
                                                                                                                    if (true) { // pseudo catch (MatchException v56)
                                                                                                                        throw v56;
                                                                                                                    }
                                                                                                                }
                                                                                                                v57 = var61_35;
                                                                                                                if (v57 != null && var61_35.getType() != HitResult.Type.MISS) break block278;
                                                                                                                break block279;
                                                                                                                if (true) { // pseudo catch (MatchException v59)
                                                                                                                    throw v59;
                                                                                                                }
                                                                                                            }
                                                                                                            var63_38 = "looking at nothing in reach";
                                                                                                            break block280;
                                                                                                        }
                                                                                                        var63_38 = "looking at pos=" + String.valueOf(var61_35.getBlockPos()) + " side=" + String.valueOf(var61_35.getDirection());
                                                                                                    }
                                                                                                    var65_40 = var60_33.b(new Object[0]);
                                                                                                    var66_41 = var60_33.a(new Object[0]);
                                                                                                    var67_42 = var63_38;
                                                                                                    var68_43 = String.valueOf(this.ag.getDirection());
                                                                                                    var69_44 = String.valueOf(this.ag.getBlockPos());
                                                                                                    v60 = new Object[2];
                                                                                                    v60[1] = var50_26;
                                                                                                    v60[0] = "crosshair NOT on target yet (want pos=" + var69_44 + " side=" + var68_43 + ", actually " + var67_42 + ", current yaw/pitch=" + var66_41 + "/" + var65_40 + ")";
                                                                                                    StringDecryptor.a("r", (Object)v60, (long)2126615279319061852L, (long)var2_2);
                                                                                                }
                                                                                                this.E = var62_37;
                                                                                            }
                                                                                            if (!var62_37) break block281;
                                                                                            v61 = new Object[2];
                                                                                            v61[1] = null;
                                                                                            v61[0] = var54_28;
                                                                                            StringDecryptor.a("\u00fd", (Object)this, (Object)v61, (long)2266690931192634105L, (long)var2_2);
                                                                                            v62 = new Object[2];
                                                                                            v62[1] = this.J.j.d(new Object[0]) * 50.0;
                                                                                            v62[0] = var18_10;
                                                                                            var63_39 = this.ad.a(v62);
                                                                                            v63 = new Object[2];
                                                                                            v63[1] = var10_6;
                                                                                            v63[0] = this.ag;
                                                                                            var64_45 = this.J.c(v63);
                                                                                            if (this.F != null) {
                                                                                            }
                                                                                            break block259;
                                                                                            v65 = var64_45;
                                                                                            if (v65 == this.F) break block260;
                                                                                        }
                                                                                        v68 = new Object[1];
                                                                                        v68[0] = var12_7;
                                                                                        v69 = new Object[2];
                                                                                        v69[1] = var50_26;
                                                                                        v69[0] = "sneak gate (chest/etc) ready=" + var64_45 + ", currently releasing sneak=" + this.J.e(v68);
                                                                                        StringDecryptor.a("r", (Object)v69, (long)2126615279319061852L, (long)var2_2);
                                                                                        this.F = var64_45;
                                                                                        break block260;
                                                                                        if (true) { // pseudo catch (MatchException v70)
                                                                                            throw v70;
                                                                                        }
                                                                                    }
                                                                                    if (!var63_39) break block282;
                                                                                    v71 = var64_45;
                                                                                    if (!v71) break block282;
                                                                                    var70_46 = this.J.j.d(new Object[0]);
                                                                                    var72_47 = var59_31;
                                                                                    var73_48 = String.valueOf(this.ag.getDirection());
                                                                                    var74_49 = String.valueOf(this.ag.getBlockPos());
                                                                                    v73 = new Object[2];
                                                                                    v73[1] = var50_26;
                                                                                    v73[0] = "PLACING at pos=" + var74_49 + " side=" + var73_48 + " slot=" + (int)var72_47 + " (PlaceDelay was " + var70_46 + " ticks)";
                                                                                    StringDecryptor.a("r", (Object)v73, (long)2126615279319061852L, (long)var2_2);
                                                                                    ((KeyBindingAccessor)mT.l.options.keyUse).setClickCount(1);
                                                                                    v74 = new Object[1];
                                                                                    v74[0] = var14_8;
                                                                                    this.J.b(v74);
                                                                                    this.ad.a(new Object[0]);
                                                                                    this.J.j.e(new Object[0]);
                                                                                    v75 = new Object[2];
                                                                                    v75[1] = this.ag;
                                                                                    v75[0] = var34_18;
                                                                                    this.I.a(v75);
                                                                                    break block283;
                                                                                    if (true) { // pseudo catch (MatchException v76)
                                                                                        throw v76;
                                                                                    }
                                                                                }
                                                                                if (!var63_39) {
                                                                                    v77 = new Object[2];
                                                                                    v77[1] = "waiting on PlaceDelay setting (" + this.J.j.d(new Object[0]) * 50.0 + "ms remaining between places)";
                                                                                    v77[0] = var54_28;
                                                                                    StringDecryptor.a("\u00fd", (Object)this, (Object)v77, (long)2266690931192634105L, (long)var2_2);
                                                                                }
                                                                                break block283;
                                                                            }
                                                                            v78 = new Object[2];
                                                                            v78[1] = "crosshair not on target, place-delay reset until rotation aligns";
                                                                            v78[0] = var54_28;
                                                                            StringDecryptor.a("\u00fd", (Object)this, (Object)v78, (long)2266690931192634105L, (long)var2_2);
                                                                            v79 = this;
                                                                            v81 = new Object[1];
                                                                            v81[0] = var12_7;
                                                                            if (v79.J.e(v81)) break block284;
                                                                            break block285;
                                                                            if (true) { // pseudo catch (MatchException v82)
                                                                                throw v82;
                                                                            }
                                                                        }
                                                                        v83 = new Object[1];
                                                                        v83[0] = var42_22;
                                                                        this.J.c(v83);
                                                                    }
                                                                    this.ad.a(new Object[0]);
                                                                }
                                                                this.af = null;
                                                                this.ag = null;
                                                                return;
                                                            }
                                                            if (this.af == null) return;
                                                            v84 = new Object[1];
                                                            v84[0] = var52_27;
                                                            var59_32 = StringDecryptor.a("\u00fd", (Object)this, (Object)v84, (long)2060954017187161309L, (long)var2_2);
                                                            if (var59_32 == -1) {
                                                                return;
                                                            }
                                                            if (this.R.a() != ch_.Off) {
                                                            }
                                                            break block261;
                                                            v86 = this;
                                                            if (v86.R.a() != ch_.Strict) {
                                                            }
                                                            break block261;
                                                            v89 = mT.l.options.keyJump.isDown();
                                                            if (v89) {
                                                            }
                                                            break block262;
                                                            cfr_temp_0 = mT.l.player.zza - 0.0f;
                                                            v92 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                            if (v92 == false) {
                                                            }
                                                            break block262;
                                                            cfr_temp_1 = mT.l.player.xxa - 0.0f;
                                                            v95 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 > 0.0f ? 1 : -1);
                                                            if (v95 == false) {
                                                            }
                                                            break block262;
                                                            v98 = mT.l.player.hasEffect(MobEffects.JUMP_BOOST);
                                                            if (!v98) {
                                                            }
                                                            break block262;
                                                            v101 = this.aa;
                                                            if (!v101) {
                                                            }
                                                            break block263;
                                                            v104 = this.S.a();
                                                            if (v104) {
                                                                this.aa = true;
                                                                var60_34 = BlockPos.containing(mT.l.player.getX(), mT.l.player.getY(), mT.l.player.getZ());
                                                                mT.l.player.setPos((double)var60_34.getX() + 0.5, var60_34.getY(), (double)var60_34.getZ() + 0.5);
                                                            }
                                                            break block263;
                                                            if (true) { // pseudo catch (MatchException v106)
                                                                throw v106;
                                                            }
                                                        }
                                                        if (this.S.a().booleanValue()) {
                                                            v107 = this;
                                                            try {
                                                                if (!v107.aa) {
                                                                    return;
                                                                }
                                                            }
                                                            catch (MatchException v109) {
                                                                throw v109;
                                                            }
                                                            catch (MatchException v110) {
                                                                throw v110;
                                                            }
                                                        }
                                                        if (this.R.a() != ch_.Fast) break block286;
                                                        v111 = this;
                                                        v112 = 25;
                                                        if (mT.l.player.tickCount % 10 != 0) break block264;
                                                        v114 = 1.0;
                                                        break block287;
                                                        if (true) { // pseudo catch (MatchException v115)
                                                            throw v115;
                                                        }
                                                    }
                                                    v114 = 1.5781999826431274;
                                                }
                                                v116 = new Object[4];
                                                v116[3] = var16_9;
                                                v116[2] = v114;
                                                v116[1] = v112;
                                                v116[0] = v111;
                                                uZ.a(v116);
                                            }
                                            mT.l.player.setDeltaMovement(0.0, 0.41999998688697815, 0.0);
                                            v117 = new Object[2];
                                            v117[1] = 1500.0;
                                            v117[0] = var18_10;
                                            if (this.ab.a(v117)) {
                                                v118 = new Object[2];
                                                v118[1] = this;
                                                v118[0] = var6_4;
                                                uZ.b(v118);
                                                this.ab.a(new Object[0]);
                                                mT.l.player.setDeltaMovement(0.0, -0.28, 0.0);
                                            }
                                            break block265;
                                        }
                                        try {
                                            v119 = new Object[2];
                                            v119[1] = this;
                                            v119[0] = var6_4;
                                            uZ.b(v119);
                                            this.ab.a(new Object[0]);
                                            v120 = this;
                                        }
                                        catch (MatchException v121) {
                                            throw v121;
                                        }
                                        catch (MatchException v122) {
                                            throw v122;
                                        }
                                        if (!v120.aa) break block265;
                                        v123 = this;
                                        if (v123.S.a().booleanValue()) {
                                        }
                                        break block265;
                                        this.aa = false;
                                        break block265;
                                        if (true) { // pseudo catch (MatchException v126)
                                            throw v126;
                                        }
                                    }
                                    v127 = new Object[2];
                                    v127[1] = this;
                                    v127[0] = var6_4;
                                    uZ.b(v127);
                                }
                                ((ClientPlayerInteractionManagerAccessor)mT.l.gameMode).callEnsureHasSentCarriedItem();
                                v128 = new Object[1];
                                v128[0] = var26_14;
                                v129 = this.J.a(v128);
                                try {
                                    if (this.J.v.a().booleanValue()) {
                                    }
                                    // pseudo: GOTO lbl_1000
                                }
                                catch (MatchException v130) {
                                    throw v130;
                                }
                                catch (MatchException v131) {
                                    throw v131;
                                }
                                if (this.J.v.e(new Object[0])) {
                                    v132 = true;
                                } else lbl_1000:
                                // 2 sources

                                {
                                    v132 = false;
                                }
                                v133 = new Object[4];
                                v133[3] = v132;
                                v133[2] = (int)var59_32;
                                v133[1] = var30_16;
                                v133[0] = v129;
                                if (this.K.b(v133)) break block266;
                                this.af = null;
                                return;
                                if (true) { // pseudo catch (MatchException v135)
                                    throw v135;
                                }
                            }
                            if (!mT.l.level.getBlockState(this.af.getBlockPos()).isAir()) break block288;
                            v136 = this.af;
                            v137 = var59_32;
                            if (v137 != -2) break block267;
                            v140 = true;
                            break block289;
                            if (true) { // pseudo catch (MatchException v141)
                                throw v141;
                            }
                        }
                        v140 = false;
                    }
                    v142 = new Object[3];
                    v142[2] = var46_24;
                    v142[1] = v140;
                    v142[0] = v136;
                    md_.a(v142);
                    uE.a.put(this.af.getBlockPos(), System.currentTimeMillis());
                    break block290;
                }
                jY.m = true;
                v143 = new Object[5];
                v143[4] = var59_32 >= 0 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
                v143[3] = var56_29;
                v143[2] = this.af;
                v143[1] = d2.Vanilla;
                v143[0] = this;
                var1_1.d(v143);
                jY.m = false;
            }
            v144 = new Object[1];
            v144[0] = var40_21;
            this.K.a(v144);
            var60_34 = this.af.getBlockPos();
            var61_36 = mT.l.level.getBlockState(var60_34).isAir();
            if (!var61_36) {
                var60_34 = var60_34.relative(this.af.getDirection());
            }
            v145 = new Object[1];
            v145[0] = var24_13;
            if (this.J.a(v145) == d1.Grim) {
                if (mT.l.level.getBlockState(this.af.getBlockPos()).isAir()) break block269;
            }
            v147 = new Object[2];
            v147[1] = var22_12;
            v147[0] = var60_34;
            jX.a(v147);
            break block269;
            if (true) { // pseudo catch (MatchException v148)
                throw v148;
            }
        }
        v149 = new Object[2];
        v149[1] = var60_34;
        v149[0] = var8_5;
        this.I.b(v149);
        this.af = null;
        this.Z.a(new Object[0]);
        this.ae = this.J.b(new Object[0]);
    }

    @EventHandler
    public void a(gc_ gc_2) {
        block13: {
            long l;
            long l10;
            block12: {
                long l11;
                long l12 = l11 = bb ^ 0x1B88C5263B17L;
                l10 = l12 ^ 0x52559708A191L;
                l = l12 ^ 0x359FC37F5AD5L;
                String string = b8.b();
                if (this.J.b.a() != d1.NCP) {
                    return;
                }
                if (!mT.l.player.isFallFlying()) break block12;
                return;
            }
            if (!this.T.a().booleanValue()) break block13;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            boolean bl = this.W.a(new Object[0]).d(objectArray);
            if (!bl) {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = gc_2.e;
                objectArray2[0] = l;
                gc_2.e = sE.a(objectArray2);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=375)
    public void a(hb_ hb_2) {
        long l;
        int n;
        long l10;
        long l11;
        long l12;
        long l13;
        block43: {
            long l14;
            block44: {
                mT mT2;
                uC uC2;
                long l15;
                block42: {
                    long l16 = l13 = bb ^ 0x38643AC6D8CDL;
                    l15 = l16 ^ 0x66788F192FE2L;
                    l12 = l16 ^ 0x19822BCA97FDL;
                    l11 = l16 ^ 0x753CBEC106BDL;
                    l10 = l16 ^ 0x19E8055A17A8L;
                    l14 = l16 ^ 0x3A3B9E07795EL;
                    long l17 = l16 ^ 0x723E2A006BC6L;
                    n = (int)(l17 >>> 32);
                    l = l17 << 32 >>> 32;
                    String string = b8.b();
                    try {
                        if (this.J.a()) break block42;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (this.J.d.a() == dZ.Mouse) break block42;
                    boolean bl = hb_2.a(new Object[0]);
                    if (!bl) break block44;
                }
                if (!y) return;
                try {
                    uC2 = this.J;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (uC2.a()) {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l15;
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = "AntiCheat mode is " + String.valueOf((Object)this.J.a(objectArray)) + ", not Ghost (normal rotation path)";
                    objectArray2[0] = l10;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)3918252934453007547L, (long)l13);
                    return;
                }
                try {
                    mT2 = this;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (mT2.J.d.a() == dZ.Mouse) {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = "GhostRotate setting is Mouse (rotation handled by mouse path)";
                    objectArray[0] = l10;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)3918252934453007547L, (long)l13);
                    return;
                }
                try {
                    if (!hb_2.a(new Object[0])) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = "another module already claimed rotation this tick";
                objectArray[0] = l10;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)3918252934453007547L, (long)l13);
                return;
            }
            if (mT.l.player.isFallFlying()) {
                Object[] objectArray = new Object[2];
                objectArray[1] = "you are gliding (elytra), rotation suppressed";
                objectArray[0] = l10;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)3918252934453007547L, (long)l13);
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l14;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)3978775197703237421L, (long)l13);
            try {
                if (this.ah != null) break block43;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = "no rotation produced (no target available)";
            objectArray3[0] = l10;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)3918252934453007547L, (long)l13);
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = null;
        objectArray[0] = l10;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)3918252934453007547L, (long)l13);
        if (this.ag != null) {
            Object object = new AABB(this.ag.getBlockPos());
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = l11;
            objectArray4[1] = this.ag.getDirection();
            objectArray4[0] = object;
            object = StringDecryptor.a("r", (Object)objectArray4, (long)3812363145511304004L, (long)l13);
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = object;
            objectArray5[0] = mT.l.player.getEyePosition();
            Vec3 vec3 = tX.a(objectArray5);
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = l12;
            objectArray6[0] = vec3;
            float f = t6.a(objectArray6)[0];
            this.ai = this.ah = new hc_(f, this.ah.b(new Object[0]) + 0.1f);
        }
        Object[] objectArray7 = new Object[3];
        objectArray7[2] = l;
        objectArray7[1] = n;
        objectArray7[0] = hc_2 -> {
            BlockHitResult blockHitResult;
            block18: {
                block17: {
                    long l;
                    long l10;
                    block16: {
                        long l11;
                        long l12 = l11 = bb ^ 0x2A988FD5EC2EL;
                        l10 = l12 ^ 0x2CAAE92A177AL;
                        l = l12 ^ 0x162A8B89E05EL;
                        String string = b8.b();
                        BlockHitResult blockHitResult2 = this.ag;
                        if (blockHitResult2 != null) break block16;
                        return true;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    Object[] objectArray2 = new Object[4];
                    objectArray2[3] = true;
                    objectArray2[2] = hc_2;
                    objectArray2[1] = l;
                    objectArray2[0] = lD.b(objectArray);
                    blockHitResult = va_.b(objectArray2);
                    BlockHitResult blockHitResult3 = blockHitResult;
                    if (blockHitResult3.getType() != HitResult.Type.MISS) break block17;
                    return false;
                }
                if (blockHitResult.getBlockPos() == this.ag.getBlockPos()) break block18;
                return false;
            }
            boolean bl = blockHitResult.getDirection() == this.ag.getDirection();
            return bl;
        };
        hb_2.a(new Object[]{this.ah.c(objectArray7)});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=375)
    public void a(f4 f42) {
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        block66: {
            long l16;
            block65: {
                mT mT2;
                long l17;
                block64: {
                    long l18 = l15 = bb ^ 0x424CECFD0C28L;
                    l17 = l18 ^ 0x1C505922FB07L;
                    long l19 = l18 ^ 0x7A19E3BC2A0FL;
                    l14 = l18 ^ 0x780DE15514CL;
                    l13 = l18 ^ 0x77117BF3E3D0L;
                    l12 = l18 ^ 0x63C0D361C34DL;
                    l11 = l18 ^ 0x447E8A02F77CL;
                    l16 = l18 ^ 0x4013483CADBBL;
                    l10 = l18 ^ 0x7EFEE8A10058L;
                    l = l18 ^ 0x4771D651B184L;
                    String string = b8.b();
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l19;
                    try {
                        if (!r1.a(objectArray)) return;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (f42.a(new Object[0])) {
                        return;
                    }
                    if (mT.l.player.isFallFlying()) {
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = "you are gliding (elytra), mouse rotation suppressed";
                        objectArray2[0] = l12;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-2124269244872933282L, (long)l15);
                        return;
                    }
                    try {
                        if (mT.l.gui.screen() == null) break block64;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    try {
                        if (mT.l.gui.screen() instanceof wo) break block64;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = "a screen is open (" + mT.l.gui.screen().getClass().getSimpleName() + "), mouse rotation suppressed";
                    objectArray3[0] = l12;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-2124269244872933282L, (long)l15);
                    return;
                }
                if (!this.J.a()) {
                    mT mT3;
                    try {
                        mT3 = this;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (mT3.J.d.a() != dZ.Normal) break block65;
                }
                if (!y) return;
                try {
                    mT2 = this;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (mT2.J.a()) {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l17;
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = "AntiCheat mode is " + String.valueOf((Object)this.J.a(objectArray)) + ", not Ghost (normal rotation path)";
                    objectArray4[0] = l12;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-2124269244872933282L, (long)l15);
                    return;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = "GhostRotate setting is Normal (rotation handled by ghost-rotate path)";
                objectArray[0] = l12;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-2124269244872933282L, (long)l15);
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l16;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-2030550728488535096L, (long)l15);
            try {
                if (this.ah != null) break block66;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = "no rotation produced (no target available)";
            objectArray5[0] = l12;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-2124269244872933282L, (long)l15);
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = null;
        objectArray[0] = l12;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-2124269244872933282L, (long)l15);
        hc_ hc_2 = new hc_(mT.l.player);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l14;
        hc_ hc_3 = this.ah.b(objectArray6);
        hc_ hc_4 = hc_3.h(new Object[]{hc_2});
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = hc_4;
        objectArray7[0] = l13;
        Pair[] pairArray = hc_.a(objectArray7);
        Pair pair = pairArray[0];
        Pair[] pairArray2 = pairArray;
        int n = pairArray2.length;
        int n10 = 0;
        while (true) {
            block68: {
                BlockHitResult blockHitResult;
                Pair pair2;
                block69: {
                    block67: {
                        if (n10 >= n) {
                            f42.e += ((Double)pair.getSecond()).doubleValue();
                            f42.b(new Object[]{true});
                            return;
                        }
                        pair2 = pairArray2[n10];
                        Object[] objectArray8 = new Object[1];
                        objectArray8[0] = l11;
                        Object[] objectArray9 = new Object[3];
                        objectArray9[2] = pair2;
                        objectArray9[1] = hc_2;
                        objectArray9[0] = l;
                        Object[] objectArray10 = new Object[4];
                        objectArray10[3] = true;
                        objectArray10[2] = hc_.l(objectArray9);
                        objectArray10[1] = l10;
                        objectArray10[0] = lD.b(objectArray8);
                        blockHitResult = va_.b(objectArray10);
                        try {
                            if (blockHitResult.getType() != HitResult.Type.MISS) break block67;
                            break block68;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                    }
                    if (this.ag != null) {
                        BlockHitResult blockHitResult2;
                        try {
                            blockHitResult2 = blockHitResult;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (blockHitResult2.getBlockPos() == this.ag.getBlockPos()) break block69;
                        break block68;
                    }
                }
                if (this.ag != null && blockHitResult.getDirection() == this.ag.getDirection()) {
                    pair = pair2;
                }
            }
            ++n10;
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
    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0xB8CD468E2C6L;
        long l12 = l10 ^ 0x227D25C39D5BL;
        CallSite callSite = StringDecryptor.a("r", (long)-511214563244721464L, (long)l);
        if (callSite != null) {
            block6: {
                try {
                    if (mT.l.level == null) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.ab.a(new Object[0]);
                this.Y = Mth.ceil(mT.l.player.getY()) - 1;
            }
            this.z = null;
            this.A = null;
            this.B = null;
            this.C = null;
            this.D = Integer.MIN_VALUE;
            this.E = null;
            this.F = null;
            this.G = null;
            this.H = null;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l11;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l12;
            objectArray3[0] = "enabled (AntiCheat mode=" + String.valueOf((Object)this.J.a(objectArray2)) + ", GhostRotate=" + String.valueOf(this.J.d.a()) + ")";
            StringDecryptor.a("r", (Object)objectArray3, (long)-335472790425177209L, (long)l);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        long l;
        long l10;
        block5: {
            long l11 = l10 = bb ^ 0x10992ABFEBBFL;
            long l12 = l11 ^ 0x1F21F70CD984L;
            l = l11 ^ 0x67746ECB630DL;
            long l13 = l11 ^ 0x28CC25FECD98L;
            long l14 = l11 ^ 0x2203EF32C679L;
            long l15 = l11 ^ 0x65DB81FF0AB3L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l15;
            objectArray[0] = this;
            ty_.a(objectArray);
            String string = b8.b();
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = this;
            objectArray2[0] = l12;
            uZ.b(objectArray2);
            String string2 = string;
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l14;
            this.J.c(objectArray3);
            try {
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l13;
                if (!r1.a(objectArray4)) break block5;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            mT.l.options.keyShift.setDown(false);
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = "disabled";
        StringDecryptor.a("r", (Object)objectArray, (long)364347706655444433L, (long)l10);
    }

    /*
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

    static {
        bb = 110054507276863L;
        fb = new HashMap(13);
        x = new mT();
        y = false;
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

