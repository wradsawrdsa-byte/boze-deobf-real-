/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.bB;
import dev.boze.client.bC;
import dev.boze.client.bz_;
import dev.boze.client.dR;
import dev.boze.client.dv_;
import dev.boze.client.f3;
import dev.boze.client.f4;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.gE;
import dev.boze.client.gH;
import dev.boze.client.g__;
import dev.boze.client.gr_;
import dev.boze.client.gv_;
import dev.boze.client.gx_;
import dev.boze.client.ha_;
import dev.boze.client.hb_;
import dev.boze.client.mh_;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.o1;
import dev.boze.client.o4;
import dev.boze.client.r1;
import dev.boze.client.r2;
import dev.boze.client.rE;
import dev.boze.client.rv_;
import dev.boze.client.s_;
import dev.boze.client.tn_;
import dev.boze.client.tp_;
import dev.boze.client.tr_;
import dev.boze.client.uX;
import dev.boze.client.un_;
import dev.boze.client.uq_;
import dev.boze.client.vx_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class mc_
extends Module
implements o1 {
    public static final mc_ x;
    public static boolean y;
    private final ModeOption z;
    private final rv_ A;
    private final ModeOption B;
    private final IntOption C;
    private final rE D;
    private final DoubleOption E;
    private final DoubleOption F;
    private final uX G;
    private final BooleanOption H;
    private final BooleanOption I;
    private final rE J;
    private final BooleanOption K;
    private final ModeOption L;
    private final BooleanOption M;
    private final rv_ N;
    private final rv_ O;
    private final rv_ P;
    private final ha_ Q;
    private final o4 R;
    private Vec3 S;
    private String T;
    private bB U;
    private final Timer V;
    private final Timer W;
    private final Timer X;
    private boolean Y;
    private int Z;
    private int aa;
    private int ab;
    private final tn_ ac;
    private static final long bb;
    private static final Map fb;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = bb ^ l) ^ 0x5FCA17215590L;
        CallSite callSite = StringDecryptor.a("r", (long)3435545714612070339L, (long)l);
        int n = this.M.a().booleanValue();
        if (callSite != false) return n;
        try {
            if (n == 0) return -1;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = 8;
        objectArray2[2] = 0;
        objectArray2[1] = l10;
        objectArray2[0] = tp_::a;
        n = tr_.e(objectArray2);
        return n;
    }

    private mc_() {
        long l;
        long l10 = l = bb ^ 0x5D2A9D3D460BL;
        long l11 = l10 ^ 0x70D83560438CL;
        long l12 = l10 ^ 0x68DB7FB12954L;
        long l13 = l10 ^ 0x2BEBBBE3686EL;
        int n = (int)(l13 >>> 48);
        int n10 = (int)(l13 << 16 >>> 48);
        int n11 = (int)(l13 << 32 >>> 32);
        long l14 = l10 ^ 0x3ECA61D74051L;
        long l15 = l10 ^ 0x20B63D3032D5L;
        long l16 = l10 ^ 0x5684243DDE20L;
        super("PearlCatch", "Throws a pearl and catches it with a wind charge inside a distance window", ModuleCategory.Legit, l16);
        this.z = new ModeOption("Rotate", g__.Normal, "Ghost rotation mode\n - Normal: Rotate normally\n - Mouse: Rotate like AimAssist, using mouse\n");
        this.A = new rv_("AimSpeed", new double[]{4.0, 6.0}, 0.1, 10.0, 0.1, "Aim speed\nA faster aim allows closer catches\n");
        this.B = new ModeOption("Mode", bz_.Crosshair, "Where the catch has to happen\n - Crosshair: along the crosshair, inside the Range window\n - Elevator: straight up, inside the Height window\n - Target: straight up over a target, inside the Height window\n");
        this.C = new IntOption("GoalRange", 22, 4, 64, 1, "Distance along the crosshair to aim the catch for\nThe closest catch to it is taken, so a distance that cannot be reached does not fail the run\n", () -> {
            boolean bl;
            long l = bb ^ 0x5B83DF6F8017L;
            try {
                bl = this.B.a() == bz_.Crosshair;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.D = new rE("ChargeDelay", new int[]{1, 2}, 1, 20, 1, "Delay in ticks for throwing the charge after the pearl", () -> {
            boolean bl;
            long l = bb ^ 0x6B872295B63BL;
            try {
                bl = this.B.a() == bz_.Elevator;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        this.E = new DoubleOption("GoalHeight", 12.0, 1.0, o4.a(objectArray), 0.5, "Height above the target to aim the catch for\nThe closest catch to it is taken\n", () -> {
            boolean bl;
            long l = bb ^ 0x20E7C765CFEFL;
            try {
                bl = this.B.a() == bz_.Target;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.F = new DoubleOption("TargetRange", 24.0, 2.0, 64.0, 1.0, "How far away a target may be", () -> {
            boolean bl;
            long l = bb ^ 0x9B2417902C4L;
            try {
                bl = this.B.a() == bz_.Target;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.G = new uX(() -> {
            boolean bl;
            long l = bb ^ 0x4C434D0BE96CL;
            try {
                bl = this.B.a() == bz_.Target;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, l14);
        this.H = new BooleanOption("Extrapolate", false, "Extrapolate the pearl arc from the throw, on our own clock\nOff flies the arc the server's own pearl entity reports instead\nWorth toggling if catches keep missing, especially on high ping\nThe server's version arrives delayed due to ping\n");
        this.I = new BooleanOption("SwapBack", false, "Swap back to the original slot after the wind charge");
        this.J = new rE("SwapBackDelay", new int[]{2, 4}, 1, 20, 1, "Ticks to wait before swapping back", this.I::a);
        this.K = new BooleanOption("Elytra", false, "Put an elytra on after the wind charge and glide once the pearl drops you in the air\nIf AutoArmor is on, it is told to leave the elytra on until you land\n");
        this.L = new ModeOption(l11, "Inventory", bC.Auto, "How to handle inventory when putting the elytra on\n - Auto: Automatically open and close inventory\n - Silent: Auto, but hides inventory screen\n", this.K::a, this.K);
        this.M = new BooleanOption("HotbarSwap", true, "Swap from hotbar by right-clicking", l15, this.K::a, this.K);
        this.N = new rv_("OpenDelay", new double[]{0.1, 0.3}, 0.0, (char)n, 1.0, 0.01, "Delay in seconds before opening inventory", (char)n10, this.K::a, this.K, n11);
        this.O = new rv_("SwapDelay", new double[]{0.2, 0.4}, 0.0, (char)n, 1.0, 0.01, "Delay in seconds before swapping item", (char)n10, this.K::a, this.K, n11);
        this.P = new rv_("CloseDelay", new double[]{0.15, 0.3}, 0.0, (char)n, 1.0, 0.01, "Delay in seconds before closing inventory", (char)n10, this.K::a, this.K, n11);
        this.Q = new ha_(this.A::a, this.z::a);
        this.R = new o4(this);
        this.U = bB.None;
        this.V = new Timer();
        this.W = new Timer();
        this.X = new Timer();
        this.Z = -1;
        this.aa = -1;
        this.ac = new tn_();
    }

    @Override
    public Module a(Object[] objectArray) {
        return this;
    }

    // removed duplicate method

    // removed duplicate method

    @Override
    public Vec3 b(Object[] objectArray) {
        return this.S;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    @Override
    public boolean g(Object[] objectArray) {
        return this.H.a();
    }

    @Override
    public boolean h(Object[] objectArray) {
        return this.I.a();
    }

    // removed duplicate method

    // removed duplicate method

    @Override
    public boolean i(Object[] objectArray) {
        return y;
    }

    @Override
    public void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x7DF9E3F21A4DL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-3858374754163466051L, (long)l);
    }

    @Override
    public void e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x1970067FB4F4L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)2165568424001442296L, (long)l);
    }

    @Override
    public void f(Object[] objectArray) {
        gH gH2 = (gH)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l ^ 0x10B85F3C3D80L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = gH2;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5382703320371346888L, (long)l);
    }

    @Override
    public boolean j(Object[] objectArray) {
        long l = (Long)objectArray[0];
        boolean bl = this.U == bB.Equip;
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        CallSite callSite = StringDecryptor.a("r", (long)6398896441781025785L, (long)l);
        bB bB2 = this.U;
        bB bB3 = bB.Equip;
        if (l > 0L && callSite != false) {
            try {
                if (bB2 == bB3) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bB2 = this.U;
            bB3 = bB.Takeoff;
        }
        if (bB2 == bB3) return true;
        return false;
    }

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
    @Override
    public void l() {
        block16: {
            mc_ mc_2;
            block17: {
                boolean bl;
                long l;
                long l10 = l = bb ^ 0x8E8CECB5867L;
                long l11 = l10 ^ 0x75363AA83F7L;
                long l12 = l10 ^ 0x28CC25FECD98L;
                long l13 = l10 ^ 0x558FB3E129B7L;
                boolean bl2 = vx_.c();
                Object[] objectArray = new Object[1];
                objectArray[0] = l13;
                this.R.b(objectArray);
                boolean bl3 = bl2;
                try {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l11;
                    this.ac.c(objectArray2);
                    mc_2 = this;
                    if (bl3) break block16;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        try {
                            throw new RuntimeException(matchException2);
                        }
                        catch (MatchException matchException3) {
                            try {
                                throw new RuntimeException(matchException3);
                            }
                            catch (MatchException matchException4) {
                                try {
                                    throw new RuntimeException(matchException4);
                                }
                                catch (MatchException matchException5) {
                                    throw new RuntimeException(matchException5);
                                }
                            }
                        }
                    }
                }
                {
                    if (!mc_2.Y) break block17;
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l12;
                    bl = r1.a(objectArray3);
                }
                if (bl) {
                    boolean bl4 = mc_.l.gui.screen() instanceof InventoryScreen;
                    if (bl4) {
                        mc_.l.player.closeContainer();
                    }
                }
            }
            this.Y = false;
            this.U = bB.None;
            this.Z = -1;
            mc_2 = this;
        }
        mc_2.aa = -1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean v(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            long l10 = (l = bb ^ l) ^ 0x359BCB6C4D74L;
            CallSite callSite = StringDecryptor.a("r", (long)1565361454451930765L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)1667904844874268344L, (long)l);
            if (callSite != false) {
                try {
                    if (object == false) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)1503997963522190877L, (long)l);
            }
            if (callSite == false) return (boolean)object;
            if (object != false) {
                object = true;
                return (boolean)object;
            }
        }
        object = false;
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gr_ gr_2) {
        block17: {
            boolean bl;
            long l;
            block16: {
                mc_ mc_2;
                boolean bl2;
                long l10;
                block14: {
                    long l11;
                    block15: {
                        long l12;
                        long l13 = l12 = bb ^ 0x2182261D73EFL;
                        long l14 = l13 ^ 0x44EE80592B6DL;
                        l10 = l13 ^ 0x218F74FA5B7L;
                        long l15 = l13 ^ 0x1A6CD28E610L;
                        l11 = l13 ^ 0x721BF8CDF88DL;
                        l = l13 ^ 0x65736613ACB6L;
                        bl2 = vx_.b();
                        try {
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l15;
                            bl = r1.a(objectArray);
                            if (!bl2) break block14;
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
                            if (bl) break block15;
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l14;
                        this.m(objectArray);
                        return;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l11;
                    this.R.e(objectArray);
                    bl = r2.s;
                }
                try {
                    if (!bl2) break block16;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException3) {
                        try {
                            throw new RuntimeException(matchException3);
                        }
                        catch (MatchException matchException4) {
                            throw new RuntimeException(matchException4);
                        }
                    }
                }
                {
                    if (bl) break block17;
                    mc_2 = this;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = mc_2.R.b(objectArray);
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                this.x(objectArray);
                return;
            }
        }
    }

    @EventHandler
    public void a(fW fW2) {
        long l = bb ^ 0x50C8A3E53B1BL;
        long l10 = l ^ 0x6E008EA73499L;
        Object[] objectArray = new Object[2];
        objectArray[1] = fW2;
        objectArray[0] = l10;
        this.R.h(objectArray);
    }

    @EventHandler
    public void a(fV fV2) {
        long l = bb ^ 0x7117367A4143L;
        long l10 = l ^ 0x4C8B578DBFB9L;
        Object[] objectArray = new Object[2];
        objectArray[1] = fV2;
        objectArray[0] = l10;
        this.R.g(objectArray);
    }

    @EventHandler
    public void a(gv_ gv_2) {
        long l = bb ^ 0x724B495AA3E5L;
        long l10 = l ^ 0x7AC55295064EL;
        Object[] objectArray = new Object[2];
        objectArray[1] = gv_2;
        objectArray[0] = l10;
        this.R.i(objectArray);
    }

    @EventHandler
    public void a(gx_ gx_2) {
        long l = bb ^ 0x54E794951D8AL;
        long l10 = l ^ 0x4BC6AF1E2453L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = gx_2;
        this.R.j(objectArray);
    }

    @EventHandler
    public void a(gE gE2) {
        long l = bb ^ 0x25D44B92D59DL;
        long l10 = l ^ 0x7D081CFC204CL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        this.R.k(objectArray);
    }

    @EventHandler(priority=1000)
    public void a(hb_ hb_2) {
        long l = bb ^ 0x817D2811EACL;
        long l10 = l ^ 0x29D7A2C633ADL;
        Object[] objectArray = new Object[2];
        objectArray[1] = hb_2;
        objectArray[0] = l10;
        this.Q.c(objectArray);
    }

    @EventHandler(priority=1000)
    public void a(f4 f42) {
        long l = bb ^ 0x1C2BB0D90206L;
        long l10 = l ^ 0x2775EFF3244DL;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = f42;
        this.Q.d(objectArray);
    }

    @EventHandler(priority=1000)
    public void d(gH gH2) {
        long l = bb ^ 0x2AB3B97F43BDL;
        long l10 = l ^ 0x6182E336A799L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = gH2;
        this.R.l(objectArray);
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void x(Object[] objectArray) {
        int n;
        long l;
        long l10;
        long l11;
        block100: {
            block96: {
                boolean bl;
                block99: {
                    block98: {
                        block95: {
                            block92: {
                                long l12;
                                block93: {
                                    boolean bl2;
                                    block97: {
                                        l11 = (Long)objectArray[0];
                                        long l13 = l11 = bb ^ l11;
                                        l12 = l13 ^ 0x464308E1AD00L;
                                        l10 = l13 ^ 0x372306D45D2EL;
                                        l = l13 ^ 0x55A7A3C9CCE4L;
                                        CallSite callSite = StringDecryptor.a("r", (long)-2757706777885044268L, (long)l11);
                                        try {
                                            if (this.U == bB.None) return;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        if (this.U == bB.Done) {
                                            return;
                                        }
                                        boolean bl3 = bl2 = mc_.l.player.getItemBySlot(EquipmentSlot.CHEST).getItem() == Items.ELYTRA;
                                        if (this.U != bB.Equip) break block97;
                                        boolean bl4 = bl2;
                                        if (bl4) {
                                        }
                                        break block92;
                                        int n10 = this.Z;
                                        if (n10 == -1) {
                                        }
                                        break block92;
                                        int n11 = this.aa;
                                        if (n11 == -1) {
                                        }
                                        break block92;
                                        boolean bl5 = mc_.l.player.containerMenu.getCarried().isEmpty();
                                        if (bl5) {
                                        }
                                        break block92;
                                        this.U = bB.Takeoff;
                                        this.X.a(new Object[0]);
                                        Object[] objectArray2 = new Object[3];
                                        objectArray2[2] = l;
                                        objectArray2[1] = new Object[0];
                                        objectArray2[0] = "elytra on, waiting for the teleport to take off";
                                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-2806274571398515538L, (long)l11);
                                        break block92;
                                        if (true) { // pseudo catch (MatchException matchException)
                                            throw matchException;
                                        }
                                    }
                                    boolean bl6 = bl2;
                                    if (bl6) break block93;
                                    this.U = bB.Equip;
                                    this.W.a(new Object[0]);
                                    break block92;
                                    if (true) { // pseudo catch (MatchException matchException)
                                        throw matchException;
                                    }
                                }
                                if (mc_.l.player.isFallFlying()) {
                                    Object[] objectArray3 = new Object[1];
                                    objectArray3[0] = l12;
                                    StringDecryptor.a("\u00fd", (Object)mh_.x, (Object)objectArray3, (long)-2750138896376134330L, (long)l11);
                                    this.U = bB.Done;
                                    Object[] objectArray4 = new Object[1];
                                    objectArray4[0] = l10;
                                    this.ac.c(objectArray4);
                                    Object[] objectArray5 = new Object[3];
                                    objectArray5[2] = l;
                                    objectArray5[1] = new Object[0];
                                    objectArray5[0] = "gliding, released the chest";
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-2806274571398515538L, (long)l11);
                                    return;
                                }
                            }
                            if (StringDecryptor.a("\u00fd", (Object)this.R, (Object)new Object[0], (long)-2734244358319652859L, (long)l11) == false) {
                                CallSite callSite = StringDecryptor.a("\u00fd", (Object)this.R, (Object)new Object[0], (long)-2696135227228663418L, (long)l11);
                                try {
                                    if (callSite == false) return;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                            }
                            if (mc_.l.player.onGround()) break block95;
                            boolean bl7 = mc_.l.player.isInWater();
                            if (!bl7) {
                            }
                            break block95;
                            boolean bl8 = mc_.l.player.isInLava();
                            if (!bl8) {
                            }
                            break block95;
                            boolean bl9 = mc_.l.player.isPassenger();
                            if (!bl9) break block98;
                            break block95;
                            if (true) { // pseudo catch (MatchException matchException)
                                throw matchException;
                            }
                        }
                        bl = true;
                        break block99;
                    }
                    bl = false;
                }
                boolean bl10 = bl;
                if (!bl10) break block96;
                n = this.ab + 1;
                break block100;
                if (true) { // pseudo catch (MatchException matchException)
                    throw matchException;
                }
            }
            n = 0;
        }
        this.ab = n;
        if (this.ab < 5) return;
        this.U = bB.Done;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l10;
        this.ac.c(objectArray6);
        Object[] objectArray7 = new Object[3];
        objectArray7[2] = l;
        objectArray7[1] = new Object[0];
        objectArray7[0] = "elytra: landed without a glide, done";
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)-2806274571398515538L, (long)l11);
        return;
        if (true) { // pseudo catch (MatchException matchException)
            throw matchException;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void y(Object[] objectArray) {
        block53: {
            mc_ mc_2;
            long l;
            block58: {
                block52: {
                    LocalPlayer localPlayer;
                    long l10;
                    block59: {
                        CallSite callSite;
                        block55: {
                            CallSite callSite2;
                            long l11;
                            block56: {
                                Minecraft minecraft;
                                block54: {
                                    block57: {
                                        block51: {
                                            l11 = (Long)objectArray[0];
                                            long l12 = l11 = bb ^ l11;
                                            long l13 = l12 ^ 0x5A98A92DF14BL;
                                            l = l12 ^ 0x7507EF79BF24L;
                                            l10 = l12 ^ 0x113EE82D770EL;
                                            callSite2 = StringDecryptor.a("r", (long)4301195406816343006L, (long)l11);
                                            Object object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)4309069567307485777L, (long)l11);
                                            if (callSite2 == false) {
                                                try {
                                                    if (object == false) break block51;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                Object[] objectArray2 = new Object[1];
                                                objectArray2[0] = l13;
                                                object = r1.a(objectArray2);
                                            }
                                            if (object != false) break block57;
                                        }
                                        return;
                                    }
                                    mc_2 = this;
                                    if (callSite2 != false) break block58;
                                    try {
                                        if (mc_2.U != bB.Takeoff) break block52;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    if (l11 <= 0L) break block53;
                                    mc_ mc_3 = this;
                                    if (StringDecryptor.a("\u00fd", (Object)mc_3.R, (Object)new Object[0], (long)4036422749387760143L, (long)l11) == false) break block52;
                                    minecraft = mc_.l;
                                    if (l11 < 0L) break block54;
                                    if (minecraft.gui.screen() != null) break block52;
                                    minecraft = mc_.l;
                                }
                                boolean bl = minecraft.player.onGround();
                                if (l11 > 0L) {
                                    try {
                                        if (bl) break block52;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    localPlayer = mc_.l.player;
                                    callSite = callSite2;
                                    if (l11 < 0L) break block55;
                                    if (callSite != false) break block56;
                                    bl = localPlayer.isFallFlying();
                                }
                                if (bl) break block52;
                                localPlayer = mc_.l.player;
                            }
                            if (l11 <= 0L) break block59;
                            callSite = callSite2;
                        }
                        if (callSite == false) {
                            try {
                                if (localPlayer.getItemBySlot(EquipmentSlot.CHEST).getItem() != Items.ELYTRA) break block52;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            localPlayer = mc_.l.player;
                        }
                    }
                    try {
                        if (localPlayer.isInWater()) break block52;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (!mc_.l.player.onClimbable()) {
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = true;
                        objectArray3[0] = l10;
                        this.ac.a(objectArray3);
                        return;
                    }
                }
                mc_2 = this;
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l;
            mc_2.ac.c(objectArray4);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void z(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object[] v3 = new Object[0];
        Object v4 = null;
        String v5 = null;
        Object[] v6 = new Object[0];
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_4 = null;
        Object var7_5 = null;
        block17: {
            block16: {
                var2_2 = (Long)var1_1[0];
                var4_3 = (var2_2 = mc_.bb ^ var2_2) ^ 85760941464582L;
                var6_4 = StringDecryptor.a("r", (long)-8549890294751706826L, (long)var2_2);
                v0 = this;
                if (var6_4 == false) {
                    try {
                        if (!v0.K.a().booleanValue()) break block16;
                    }
                    catch (MatchException v1) {
                        throw v1;
                    }
                    catch (MatchException v2) {
                        throw v2;
                    }
                    v0 = this;
                }
                if (v0.U == bB.None) break block17;
            }
            return;
        }
        var7_5 = mc_.l.player.getItemBySlot(EquipmentSlot.CHEST).getItem() == Items.ELYTRA ? 1 : 0;
        this.U = var7_5 != 0 ? bB.Takeoff : bB.Equip;
        this.ab = 0;
        this.V.a(new Object[0]);
        this.W.a(new Object[0]);
        this.X.a(new Object[0]);
        v3 = new Object[1];
        v4 = var7_5;
        if (var2_2 <= 0L) { /* pseudo: GOTO lbl33 */ }
        if (v4 != 0) {
            v5 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mc_.z>";
        } else {
            v4 = 7555;
lbl33:
            // 2 sources

            v5 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mc_.z>";
        }
        v3[0] = v5;
        v6 = new Object[3];
        v6[2] = var4_3;
        v6[1] = v3;
        v6[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mc_.z>";
        StringDecryptor.a("\u00fd", (Object)this, (Object)v6, (long)-8508420660552391604L, (long)var2_2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void A(Object[] objectArray) {
        int n;
        int n10;
        int n11;
        block15: {
            block16: {
                Object object;
                CallSite callSite;
                block13: {
                    long l;
                    long l10;
                    block14: {
                        mc_ mc_2;
                        long l11;
                        block11: {
                            block12: {
                                l10 = (Long)objectArray[0];
                                long l12 = l10 = bb ^ l10;
                                l = l12 ^ 0xB3A137D8645L;
                                l11 = l12 ^ 0x699C73FA089L;
                                callSite = StringDecryptor.a("r", (long)-941484317151014437L, (long)l10);
                                mc_2 = this;
                                if (callSite == false) break block11;
                                if (mc_2.U == bB.Equip) break block12;
                                return;
                            }
                            mc_2 = this;
                        }
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = this.O.d(new Object[0]) * 1000.0;
                        objectArray2[0] = l11;
                        object = mc_2.W.a(objectArray2);
                        if (callSite == false) break block13;
                        if (object != 0) break block14;
                        return;
                    }
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l;
                    object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-950078986615245536L, (long)l10);
                }
                n11 = object;
                n10 = n11;
                n = -1;
                if (callSite == false) break block15;
                if (n10 != n) break block16;
                return;
            }
            n10 = mc_.l.player.getInventory().getSelectedSlot();
            n = n11;
        }
        if (n10 == n) return;
        ((KeyBindingAccessor)((Object)mc_.l.options.keyHotbarSlots[n11])).setClickCount(1);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void B(Object[] objectArray) {
        long l;
        long l10;
        gH gH2;
        block28: {
            gH2 = (gH)objectArray[0];
            l10 = (Long)objectArray[1];
            long l11 = l10 = bb ^ l10;
            long l12 = l11 ^ 0x1E53B84A77CL;
            long l13 = l11 ^ 0x774A00D37DE6L;
            l = l11 ^ 0x2C09F9EC468L;
            long l14 = l11 ^ 0x4BF1AF2B612L;
            long l15 = l11 ^ 0xC46EFC681B0L;
            CallSite callSite = StringDecryptor.a("r", (long)-3371226702952883880L, (long)l10);
            mc_ mc_2 = this;
            if (callSite == false) {
                try {
                    if (mc_2.U != bB.Equip) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                mc_2 = this;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l12;
            Object object = StringDecryptor.a("\u00fd", (Object)mc_2, (Object)objectArray2, (long)-3176815728418024423L, (long)l10);
            if (callSite == false) {
                try {
                    if (object == -1) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = tp_.a(mc_.l.player.getMainHandItem());
            }
            if (callSite == false) {
                if (object == false) {
                    return;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = this.O.d(new Object[0]) * 1000.0;
                objectArray3[0] = l15;
                object = this.W.a(objectArray3);
            }
            if (object == false) {
                return;
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l13;
            String string = s_.a(objectArray4);
            if (callSite != false) return;
            try {
                if (string == null) break block28;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = "elytra click held: " + string;
            objectArray5[0] = l14;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-3190865957167033822L, (long)l10);
            return;
        }
        KeyBindingAccessor keyBindingAccessor = (KeyBindingAccessor)((Object)mc_.l.options.keyUse);
        try {
            if (keyBindingAccessor.getClickCount() != 0) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        keyBindingAccessor.setClickCount(1);
        gH2.a(new Object[0]);
        this.O.e(new Object[0]);
        this.W.a(new Object[0]);
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = l;
        objectArray6[1] = new Object[0];
        objectArray6[0] = "elytra: use click";
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)-3350032423927448542L, (long)l10);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(f3 f32) {
        int n;
        block125: {
            int n10;
            block126: {
                int n11;
                block124: {
                    int n12;
                    int n13;
                    block123: {
                        int n14;
                        int n15;
                        boolean bl;
                        long l;
                        long l10;
                        long l11;
                        block121: {
                            block122: {
                                int n16;
                                int n17;
                                block120: {
                                    int n18;
                                    long l12;
                                    block119: {
                                        mc_ mc_2;
                                        boolean bl2;
                                        boolean bl3;
                                        long l13;
                                        block117: {
                                            Timer timer;
                                            Timer timer2;
                                            boolean bl4;
                                            block118: {
                                                boolean bl5;
                                                mc_ mc_3;
                                                block116: {
                                                    int n19;
                                                    mc_ mc_4;
                                                    boolean bl6;
                                                    boolean bl7;
                                                    boolean bl8;
                                                    boolean bl9;
                                                    long l14;
                                                    long l15 = l14 = bb ^ 0x126FF4025A42L;
                                                    long l16 = l15 ^ 0x31F525508C1AL;
                                                    long l17 = l15 ^ 0x7C755864730CL;
                                                    long l18 = l15 ^ 0x324B1F37CFBDL;
                                                    l11 = l15 ^ 0x7F50FC7E1018L;
                                                    l10 = l15 ^ 0x6E762F6E4CF3L;
                                                    l13 = l15 ^ 0x7C6EEE73383L;
                                                    l12 = l15 ^ 0x71D68C2655C0L;
                                                    l = l15 ^ 0x5FD6A4FE7F7BL;
                                                    boolean bl10 = vx_.b();
                                                    try {
                                                        Object[] objectArray = new Object[1];
                                                        objectArray[0] = l16;
                                                        bl9 = this.R.b(objectArray);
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
                                                        if (!bl9) return;
                                                    }
                                                    Object[] objectArray = new Object[1];
                                                    objectArray[0] = l18;
                                                    try {
                                                        try {
                                                            if (!r1.a(objectArray)) return;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw new RuntimeException(matchException);
                                                        }
                                                        bl8 = f32.a(new Object[0]);
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw new RuntimeException(matchException);
                                                    }
                                                    try {
                                                        try {
                                                            if (bl8) return;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw new RuntimeException(matchException);
                                                        }
                                                        bl7 = this.K.a();
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw new RuntimeException(matchException);
                                                    }
                                                    try {
                                                        if (!bl7) {
                                                            return;
                                                        }
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw new RuntimeException(matchException);
                                                    }
                                                    try {
                                                        try {
                                                            if (mc_.l.player.isCreative()) return;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw new RuntimeException(matchException);
                                                        }
                                                        bl6 = mc_.l.player.isSpectator();
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw new RuntimeException(matchException);
                                                    }
                                                    if (bl6) {
                                                        return;
                                                    }
                                                    try {
                                                        mc_4 = this;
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
                                                        if (mc_4.U != bB.Equip) break block116;
                                                    }
                                                    try {
                                                        Object[] objectArray2 = new Object[1];
                                                        objectArray2[0] = l17;
                                                        n19 = this.c(objectArray2);
                                                    }
                                                    catch (MatchException matchException) {
                                                        try {
                                                            throw new RuntimeException(matchException);
                                                        }
                                                        catch (MatchException matchException4) {
                                                            throw new RuntimeException(matchException4);
                                                        }
                                                    }
                                                    {
                                                        if (n19 == -1) break block116;
                                                        return;
                                                    }
                                                }
                                                bl3 = mc_.l.gui.screen() instanceof InventoryScreen;
                                                try {
                                                    mc_3 = this;
                                                }
                                                catch (MatchException matchException) {
                                                    try {
                                                        throw new RuntimeException(matchException);
                                                    }
                                                    catch (MatchException matchException5) {
                                                        throw new RuntimeException(matchException5);
                                                    }
                                                }
                                                {
                                                    if (mc_3.U == bB.Equip) break block117;
                                                }
                                                this.Z = -1;
                                                try {
                                                    this.aa = -1;
                                                    bl5 = bl3;
                                                }
                                                catch (MatchException matchException) {
                                                    try {
                                                        throw new RuntimeException(matchException);
                                                    }
                                                    catch (MatchException matchException6) {
                                                        try {
                                                            throw new RuntimeException(matchException6);
                                                        }
                                                        catch (MatchException matchException7) {
                                                            throw new RuntimeException(matchException7);
                                                        }
                                                    }
                                                }
                                                {
                                                    if (bl5) break block118;
                                                }
                                                this.Y = false;
                                                return;
                                            }
                                            try {
                                                try {
                                                    if (!this.Y) return;
                                                }
                                                catch (MatchException matchException) {
                                                    throw new RuntimeException(matchException);
                                                }
                                                bl4 = mc_.l.player.containerMenu.getCarried().isEmpty();
                                            }
                                            catch (MatchException matchException) {
                                                throw new RuntimeException(matchException);
                                            }
                                            try {
                                                try {
                                                    if (!bl4) return;
                                                }
                                                catch (MatchException matchException) {
                                                    throw new RuntimeException(matchException);
                                                }
                                            }
                                            catch (MatchException matchException) {
                                                try {
                                                    throw new RuntimeException(matchException);
                                                }
                                                catch (MatchException matchException8) {
                                                    throw new RuntimeException(matchException8);
                                                }
                                            }
                                            {
                                                timer2 = this.X;
                                            }
                                            Object[] objectArray = new Object[2];
                                            objectArray[1] = this.P.d(new Object[0]) * 1000.0;
                                            objectArray[0] = l12;
                                            try {
                                                if (!timer2.a(objectArray)) return;
                                                mc_.l.player.closeContainer();
                                                this.P.e(new Object[0]);
                                                timer = this.X;
                                            }
                                            catch (MatchException matchException) {
                                                throw new RuntimeException(matchException);
                                            }
                                            timer.a(new Object[0]);
                                            this.Y = false;
                                            Object[] objectArray3 = new Object[3];
                                            objectArray3[2] = l11;
                                            objectArray3[1] = new Object[0];
                                            objectArray3[0] = "elytra: inventory closed";
                                            this.F(objectArray3);
                                            return;
                                        }
                                        try {
                                            bl2 = bl3;
                                        }
                                        catch (MatchException matchException) {
                                            try {
                                                throw new RuntimeException(matchException);
                                            }
                                            catch (MatchException matchException9) {
                                                throw new RuntimeException(matchException9);
                                            }
                                        }
                                        {
                                            if (bl2) break block119;
                                        }
                                        this.Z = -1;
                                        this.aa = -1;
                                        this.W.a(new Object[0]);
                                        Object[] objectArray = new Object[1];
                                        objectArray[0] = l13;
                                        try {
                                            if (!this.R.c(objectArray)) return;
                                        }
                                        catch (MatchException matchException) {
                                            try {
                                                throw new RuntimeException(matchException);
                                            }
                                            catch (MatchException matchException10) {
                                                try {
                                                    throw new RuntimeException(matchException10);
                                                }
                                                catch (MatchException matchException11) {
                                                    try {
                                                        throw new RuntimeException(matchException11);
                                                    }
                                                    catch (MatchException matchException12) {
                                                        throw new RuntimeException(matchException12);
                                                    }
                                                }
                                            }
                                        }
                                        {
                                            if (mc_.l.gui.screen() != null) return;
                                            mc_2 = this;
                                        }
                                        Object[] objectArray4 = new Object[2];
                                        objectArray4[1] = this.N.d(new Object[0]) * 1000.0;
                                        objectArray4[0] = l12;
                                        if (!mc_2.V.a(objectArray4)) return;
                                        this.Y = true;
                                        this.N.e(new Object[0]);
                                        try {
                                            if (this.L.a() == bC.Silent) {
                                                r2.q = true;
                                            }
                                        }
                                        catch (MatchException matchException) {
                                            throw new RuntimeException(matchException);
                                        }
                                        ((KeyBindingAccessor)((Object)mc_.l.options.keyInventory)).setClickCount(1);
                                        return;
                                    }
                                    try {
                                        if (mc_.l.player.containerMenu != mc_.l.player.inventoryMenu) {
                                            return;
                                        }
                                    }
                                    catch (MatchException matchException) {
                                        throw new RuntimeException(matchException);
                                    }
                                    try {
                                        Object[] objectArray = new Object[2];
                                        objectArray[1] = this.O.d(new Object[0]) * 1000.0;
                                        objectArray[0] = l12;
                                        if (!this.W.a(objectArray)) {
                                            return;
                                        }
                                    }
                                    catch (MatchException matchException) {
                                        throw new RuntimeException(matchException);
                                    }
                                    try {
                                        n18 = -1;
                                    }
                                    catch (MatchException matchException) {
                                        try {
                                            throw new RuntimeException(matchException);
                                        }
                                        catch (MatchException matchException13) {
                                            throw new RuntimeException(matchException13);
                                        }
                                    }
                                    {
                                        if (this.Z == n18) break block120;
                                    }
                                    Object[] objectArray = new Object[3];
                                    objectArray[2] = ContainerInput.PICKUP;
                                    objectArray[1] = this.Z;
                                    objectArray[0] = f32;
                                    this.C(objectArray);
                                    this.Z = -1;
                                    return;
                                }
                                try {
                                    n17 = this.aa;
                                    n16 = -1;
                                }
                                catch (MatchException matchException) {
                                    throw new RuntimeException(matchException);
                                }
                                try {
                                    if (n17 == n16) break block121;
                                }
                                catch (MatchException matchException) {
                                    try {
                                        throw new RuntimeException(matchException);
                                    }
                                    catch (MatchException matchException14) {
                                        try {
                                            throw new RuntimeException(matchException14);
                                        }
                                        catch (MatchException matchException15) {
                                            throw new RuntimeException(matchException15);
                                        }
                                    }
                                }
                                {
                                    if (!mc_.l.player.containerMenu.getCarried().isEmpty()) break block122;
                                }
                                this.aa = -1;
                                return;
                            }
                            Object[] objectArray = new Object[3];
                            objectArray[2] = ContainerInput.PICKUP;
                            objectArray[1] = this.aa;
                            objectArray[0] = f32;
                            this.C(objectArray);
                            this.aa = -1;
                            return;
                        }
                        try {
                            bl = mc_.l.player.containerMenu.getCarried().isEmpty();
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        if (!bl) {
                            return;
                        }
                        try {
                            if (mc_.l.player.getItemBySlot(EquipmentSlot.CHEST).getItem() == Items.ELYTRA) {
                                return;
                            }
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        Object[] objectArray = new Object[4];
                        objectArray[3] = 35;
                        objectArray[2] = 0;
                        objectArray[1] = l;
                        objectArray[0] = tp_::a;
                        n11 = tr_.e(objectArray);
                        try {
                            n15 = n11;
                            n14 = -1;
                        }
                        catch (MatchException matchException) {
                            try {
                                throw new RuntimeException(matchException);
                            }
                            catch (MatchException matchException16) {
                                throw new RuntimeException(matchException16);
                            }
                        }
                        {
                            if (n15 != n14) break block123;
                        }
                        Object[] objectArray5 = new Object[2];
                        objectArray5[1] = l10;
                        objectArray5[0] = "No elytra found";
                        this.D(objectArray5);
                        Object[] objectArray6 = new Object[3];
                        objectArray6[2] = l11;
                        objectArray6[1] = new Object[0];
                        objectArray6[0] = "elytra: none in the inventory";
                        this.F(objectArray6);
                        this.U = bB.Done;
                        return;
                    }
                    try {
                        try {
                            if (n11 >= 9) break block124;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        n13 = 36;
                        n12 = n11;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    n10 = n13 + n12;
                    break block126;
                }
                n10 = n11;
            }
            n = n10;
            try {
                try {
                    if (!mc_.l.player.getItemBySlot(EquipmentSlot.CHEST).isEmpty()) break block125;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = ContainerInput.QUICK_MOVE;
                objectArray[1] = n;
                objectArray[0] = f32;
                this.C(objectArray);
                return;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException17) {
                    throw new RuntimeException(matchException17);
                }
            }
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = ContainerInput.PICKUP;
        objectArray[1] = n;
        objectArray[0] = f32;
        this.C(objectArray);
        this.Z = 8 - EquipmentSlot.CHEST.getIndex();
        this.aa = n;
    }

    private void C(Object[] objectArray) {
        f3 f32 = (f3)objectArray[0];
        int n = (Integer)objectArray[1];
        ContainerInput containerInput = (ContainerInput)((Object)objectArray[2]);
        mc_.l.gameMode.handleContainerInput(mc_.l.player.containerMenu.containerId, n, 0, containerInput, mc_.l.player);
        this.O.e(new Object[0]);
        this.W.a(new Object[0]);
        this.X.a(new Object[0]);
        f32.b(new Object[]{true});
    }

    private void D(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = bb ^ l) ^ 0x48DB11517DAL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = new un_((String)((Object)StringDecryptor.a("\u00fd", (Object)this, (long)1277448994794882010L, (long)l)), string, dv_.WARNING, dR.Yellow);
        uq_.a(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void E(Object[] objectArray) {
        long l;
        String string;
        long l10;
        block5: {
            l10 = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = (l10 = bb ^ l10) ^ 0x7A166ED72B9DL;
            CallSite callSite = StringDecryptor.a("r", (long)4522607959299552941L, (long)l10);
            if (callSite != false) return;
            if (!string.equals(this.T)) break block5;
            return;
        }
        this.T = string;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l;
        objectArray2[1] = new Object[]{string};
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mc_.E>";
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)4501123065619059671L, (long)l10);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void F(Object[] objectArray) {
        Object[] objectArray2;
        String string;
        block5: {
            string = (String)objectArray[0];
            objectArray2 = (Object[])objectArray[1];
            long l = (Long)objectArray[2];
            l = bb ^ l;
            if (!y) return;
            if (mc_.l.player != null) break block5;
            return;
        }
        String string2 = String.format(Locale.ROOT, string, objectArray2);
        int n = mc_.l.player.tickCount;
        String string3 = this.c;
        System.out.println("[" + string3 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mc_.F>" + n + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mc_.F>" + string2);
    }

    static {
        bb = 136794368334311L;
        fb = new HashMap(13);
        x = new mc_();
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

