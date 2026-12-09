/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.PrePlayerTickEvent;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.TravelEvent;
import dev.boze.client.a0;
import dev.boze.client.a1;
import dev.boze.client.a2;
import dev.boze.client.a3;
import dev.boze.client.a__;
import dev.boze.client.dN;
import dev.boze.client.dR;
import dev.boze.client.dv_;
import dev.boze.client.fV;
import dev.boze.client.gE;
import dev.boze.client.gH;
import dev.boze.client.gc_;
import dev.boze.client.gf_;
import dev.boze.client.gr_;
import dev.boze.client.hb_;
import dev.boze.client.hc_;
import dev.boze.client.lc_;
import dev.boze.client.lg_;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.nz_;
import dev.boze.client.r1;
import dev.boze.client.rv_;
import dev.boze.client.s_;
import dev.boze.client.sx_;
import dev.boze.client.sy_;
import dev.boze.client.t0;
import dev.boze.client.t1;
import dev.boze.client.t9;
import dev.boze.client.tB;
import dev.boze.client.tb_;
import dev.boze.client.tm_;
import dev.boze.client.tn_;
import dev.boze.client.tp_;
import dev.boze.client.tr_;
import dev.boze.client.ts_;
import dev.boze.client.tt_;
import dev.boze.client.ty_;
import dev.boze.client.uX;
import dev.boze.client.uf_;
import dev.boze.client.un_;
import dev.boze.client.uq_;
import dev.boze.client.va_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.network.protocol.game.ClientboundSetEquipmentPacket;
import net.minecraft.network.protocol.game.ClientboundSetHeldSlotPacket;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.util.Unit;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.component.AttackRange;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lM
extends Module {
    public static final lM x;
    public final ModeOption y;
    public final ModeOption z;
    public final rv_ A;
    public final DoubleOption B;
    public final rv_ C;
    public final IntOption D;
    public final BooleanOption E;
    public final IntOption F;
    public final IntOption G;
    public final BooleanOption H;
    public final BooleanOption I;
    public final BooleanOption J;
    public final ModeOption K;
    private final uX L;
    public static boolean M;
    private a3 N;
    private LivingEntity O;
    private int P;
    private int Q;
    private int R;
    private int S;
    private double T;
    private float U;
    private int V;
    private float W;
    private float X;
    private boolean Y;
    private int Z;
    private final tn_ aa;
    private boolean ab;
    private boolean ac;
    private final sx_ ad;
    private boolean ae;
    private a1 af;
    private int ag;
    private int ah;
    private boolean ai;
    private int aj;
    private int ak;
    private float[] al;
    private int am;
    private boolean an;
    private int ao;
    private static final long bb;
    private static final Map fb;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void a(String string) {
        block5: {
            long l = bb ^ 0x40CBAC8C342AL;
            try {
                if (!M) return;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (lM.l.player != null) break block5;
            return;
        }
        System.out.println("[ElytraMace @" + lM.l.player.tickCount + "] " + string);
    }

    private lM() {
        long l;
        long l10 = l = bb ^ 0x43327367B7F3L;
        long l11 = l10 ^ 0x812A47D22AFL;
        long l12 = l10 ^ 0xC3BF702042EL;
        long l13 = l10 ^ 0x2A67E65F9982L;
        super("ElytraMace", "Climb above a target, dive into it with rockets\nand mace it with a mid-air chestplate swap\nDoesn't flag anticheats directly, but looks very suspicious\nUse at your own risk\n", ModuleCategory.Combat, l13);
        this.y = new ModeOption("Mode", a2.Normal, "How the module acts\n - Normal: packet swaps and the ControlRocket rotation channel\n - GrimRocket: Normal, riding Grim's firework window on the climb and dive,\n   and holding at the apex without packets instead of rockets\n - Ghost: ghost rotations and vanilla key presses only\n   Mace, rockets and the chestplate (or elytra) must be in the hotbar\n", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x7D861D1341BCL;
                    long l10 = l ^ 0x39C4C5FD4800L;
                    String[] stringArray = a3.b();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l10;
                        bl = lc_.x.b(objectArray);
                        if (stringArray != null) break block2;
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
        this.z = new ModeOption("Swap", dN.Silent, "Swap mode for the mace and rockets\n - Normal: Regular hotbar swap\n - Silent: Silent swap via packet\n - Alt: Alt swap via inventory click\n", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x6EA08955F33CL;
                    long l10 = l ^ 0x33E72F9C38F3L;
                    String[] stringArray = a3.b();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l10;
                        bl = this.a(objectArray);
                        if (stringArray != null) break block2;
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
        this.A = new rv_("AimSpeed", new double[]{4.0, 6.0}, 0.1, 10.0, 0.1, "Aim speed for ghost rotations", () -> {
            long l = bb ^ 0x89A7D7AF0CAL;
            long l10 = l ^ 0x55DDDBB33B05L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            return this.a(objectArray);
        });
        this.B = new DoubleOption("Speed", 6.0, 0.5, 10.0, 0.1, "Hard speed cap in blocks per tick on the climb and dive\nkm/h = this x 72\n", this::b);
        this.C = new rv_("ApexHeight", new double[]{19.0, 21.0}, 5.0, 128.0, 1.0, "Preferred height above the target to climb to before diving");
        this.D = new IntOption("TargetRange", 32, 2, 64, 1, "Horizontal range to pick a target in");
        this.E = new BooleanOption("Sticky", false, "Stick to the same target when possible");
        this.F = new IntOption("SwapTicks", 1, 1, 3, 1, "Ticks between the chestplate swap and the attack\nThe server needs one tick in between to drop the glide flag, or the smash bonus is lost\nHigher is safer against packet jitter but strikes lower\n");
        this.G = new IntOption("AcquireTimeout", 60, 10, 400, 5, "Ticks to hover at the apex with no target before disabling");
        this.H = new BooleanOption("MultiTask", false, "Allow rocket swaps while eating, drinking, or using another item");
        this.I = new BooleanOption("Repeat", true, "Put the elytra back on right after the strike and climb for the next one");
        this.J = new BooleanOption("EnableEFly", false, "Turn ElytraFly on when disabling mid-glide, so it holds you where the run ended");
        this.K = new ModeOption(l12, "Mode", a0.ControlRocket, "ElytraFly mode to hand off to", () -> {
            boolean bl;
            String[] stringArray;
            block13: {
                block12: {
                    long l = bb ^ 0x53A90710448BL;
                    long l10 = l ^ 0xEEEA1D98F44L;
                    stringArray = a3.b();
                    try {
                        bl = this.J.a();
                        if (stringArray != null) break block12;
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
                        if (!bl) return false;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    bl = this.a(objectArray);
                }
                try {
                    if (stringArray != null) break block13;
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
                    if (bl) return false;
                }
                bl = this.b();
            }
            try {
                if (stringArray != null) return bl;
                if (bl) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, this.J);
        this.L = new uX();
        this.N = a3.Rise;
        this.O = null;
        this.P = 0;
        this.Q = 0;
        this.R = -1;
        this.S = 0;
        this.T = Double.NaN;
        this.U = 0.0f;
        this.V = -1;
        this.W = 0.0f;
        this.X = 0.0f;
        this.Y = false;
        this.Z = -6;
        this.aa = new tn_();
        this.ab = false;
        this.ac = false;
        this.ad = new sx_(lM::a, l11);
        this.ae = false;
        this.af = a1.None;
        this.ag = -1;
        this.ah = -1;
        this.ai = false;
        this.aj = 0;
        this.ak = -1;
        this.al = null;
        this.am = -1;
        this.an = false;
        this.ao = 0;
        this.p = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        Object object;
        block9: {
            block8: {
                long l = (Long)objectArray[0];
                long l10 = (l = bb ^ l) ^ 0x797B9A42DCEL;
                CallSite callSite = StringDecryptor.a("r", (long)-3484170294924950943L, (long)l);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                object = StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)objectArray2, (long)-3609560616416847639L, (long)l);
                if (callSite != null) return (boolean)object;
                try {
                    if (object != false) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (this.y.a() != a2.Ghost) break block9;
            }
            object = true;
            return (boolean)object;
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
    public boolean b() {
        lM lM2;
        block7: {
            long l = bb ^ 0x4D0A2067C18AL;
            long l10 = l ^ 0x104D86AE0A45L;
            String[] stringArray = a3.b();
            try {
                lM2 = this;
                if (stringArray != null) break block7;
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
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (lM2.a(objectArray)) return false;
            }
            lM2 = this;
        }
        try {
            if (lM2.y.a() != a2.GrimRocket) return false;
            return true;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Override
    public String b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.N.toString();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object[] v11 = new Object[0];
        Object[] v12 = new Object[0];
        Object[] v13 = new Object[0];
        Object[] v14 = new Object[0];
        Object[] v15 = new Object[0];
        Object[] v16 = new Object[0];
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object[] v2 = new Object[0];
        Object v20 = null;
        Object[] v22 = new Object[0];
        Object[] v23 = new Object[0];
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object[] v28 = new Object[0];
        Object[] v29 = new Object[0];
        Object v3 = null;
        Object[] v30 = new Object[0];
        Object v31 = null;
        Object v32 = null;
        boolean v33 = false;
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object v4 = null;
        Object[] v5 = new Object[0];
        Object[] v6 = new Object[0];
        Object[] v7 = new Object[0];
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        long var20_11 = 0L;
        long var22_12 = 0L;
        long var24_13 = 0L;
        Object var26_14 = null;
        Object var27_15 = null;
        Object var28_16 = null;
        Object var29_17 = null;
        Object var29_18 = null;
        long var2_2 = 0L;
        Object var30_19 = null;
        Object var31_20 = null;
        Object var33_21 = null;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block66: {
            block65: {
                block64: {
                    block62: {
                        block61: {
                            var2_2 = (Long)var1_1[0];
                            v0 = var2_2;
                            var4_3 = v0 ^ 120694737613774L;
                            var6_4 = v0 ^ 51332747904004L;
                            var8_5 = v0 ^ 132315173710454L;
                            var10_6 = v0 ^ 67729309761020L;
                            var12_7 = v0 ^ 109221918479939L;
                            var14_8 = v0 ^ 125744012516260L;
                            var16_9 = v0 ^ 81543589894995L;
                            var18_10 = v0 ^ 118859163704593L;
                            var20_11 = v0 ^ 6001600390891L;
                            var22_12 = v0 ^ 139099978117233L;
                            var24_13 = v0 ^ 114273568027108L;
                            this.O = null;
                            this.P = 0;
                            this.Q = 0;
                            this.R = -1;
                            this.S = 0;
                            this.T = NaN;
                            this.V = -1;
                            this.Y = false;
                            this.Z = -6;
                            this.aa.d(new Object[0]);
                            this.an = false;
                            this.af = a1.None;
                            this.ag = -1;
                            this.ah = -1;
                            this.ai = false;
                            this.aj = 0;
                            this.ak = -1;
                            this.al = null;
                            v1 = StringDecryptor.a("r", (long)-307140479710464392L, (long)var2_2);
                            v2 = new Object[1];
                            v2[0] = var16_9;
                            this.ad.a(v2);
                            var26_14 = v1;
                            this.ae = false;
                            this.ab = StringDecryptor.a("\u00fd", (Object)nz_.x, (Object)new Object[0], (long)-483621644932951852L, (long)var2_2);
                            try {
                                if (!this.ab) break block61;
                            }
                            catch (MatchException v3) {
                                throw v3;
                            }
                            catch (MatchException v4) {
                                throw v4;
                            }
                            v5 = new Object[2];
                            v5[1] = var10_6;
                            v5[0] = false;
                            StringDecryptor.a("\u00fd", (Object)nz_.x, (Object)v5, (long)-407551864203720644L, (long)var2_2);
                        }
                        v6 = new Object[1];
                        v6[0] = var4_3;
                        if (!r1.a(v6)) {
                            return;
                        }
                        var27_15 = lM.l.player.getItemBySlot(EquipmentSlot.CHEST).getItem() == Items.ELYTRA;
                        try {
                            this.ac = var27_15;
                            v7 = new Object[1];
                            v7[0] = var18_10;
                            if (!tn_.b(v7)) break block62;
                        }
                        catch (MatchException v8) {
                            throw v8;
                        }
                        catch (MatchException v9) {
                            throw v9;
                        }
                        v10 = new Object[2];
                        v10[1] = "Can't start elytra flying while crawling";
                        v10[0] = var12_7;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)v10, (long)-464140360899723916L, (long)var2_2);
                        return;
                    }
                    v11 = new Object[1];
                    v11[0] = var22_12;
                    var28_16 = StringDecryptor.a("\u00fd", (Object)this, (Object)v11, (long)-303038150939799798L, (long)var2_2);
                    if (var28_16 != null) {
                        v12 = new Object[2];
                        v12[1] = var28_16;
                        v12[0] = var12_7;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)v12, (long)-464140360899723916L, (long)var2_2);
                        return;
                    }
                    v13 = new Object[1];
                    v13[0] = var14_8;
                    if (StringDecryptor.a("\u00fd", (Object)this, (Object)v13, (long)-414313398773105968L, (long)var2_2) != false) {
                        v14 = new Object[1];
                        v14[0] = var6_4;
                        var29_17 = StringDecryptor.a("\u00fd", (Object)this, (Object)v14, (long)-300386848875469000L, (long)var2_2);
                        if (var29_17 != null) {
                            v15 = new Object[2];
                            v15[1] = var29_17;
                            v15[0] = var12_7;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)v15, (long)-464140360899723916L, (long)var2_2);
                            return;
                        }
                    } else {
                        block63: {
                            if (!var27_15) {
                                try {
                                    v16 = new Object[1];
                                    v16[0] = var20_11;
                                    v17 = StringDecryptor.a("\u00fd", (Object)this, (Object)v16, (long)-462302446633169007L, (long)var2_2);
                                    v18 = -1;
                                }
                                catch (MatchException v19) {
                                    throw v19;
                                }
                                catch (MatchException v20) {
                                    throw v20;
                                }
                                if (v17 != v18) break block63;
                                v22 = new Object[2];
                                v22[1] = "No elytra";
                                v22[0] = var12_7;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)v22, (long)-464140360899723916L, (long)var2_2);
                                return;
                            }
                        }
                        v23 = new Object[1];
                        v23[0] = var8_5;
                        if (StringDecryptor.a("\u00fd", (Object)this, (Object)v23, (long)-300620725048505567L, (long)var2_2) == -1) {
                            try {
                                v24 = lM.l.player;
                            }
                            catch (MatchException v25) {
                                throw v25;
                            }
                            catch (MatchException v26) {
                                throw v26;
                            }
                            if (v24.getMainHandItem().getItem() instanceof MaceItem) break block64;
                            v28 = new Object[2];
                            v28[1] = "No mace";
                            v28[0] = var12_7;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)v28, (long)-464140360899723916L, (long)var2_2);
                            return;
                        }
                    }
                }
                v29 = new Object[2];
                v29[1] = false;
                v29[0] = var24_13;
                this.O = StringDecryptor.a("\u00fd", (Object)this, (Object)v29, (long)-507771124169522729L, (long)var2_2);
                if (this.O == null) {
                    v30 = new Object[2];
                    v30[1] = "No target in range";
                    v30[0] = var12_7;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)v30, (long)-464140360899723916L, (long)var2_2);
                    return;
                }
                this.U = lM.l.player.getYRot();
                try {
                    if (lM.l.player.isFallFlying()) {
                    }
                    // pseudo: GOTO lbl_1000
                }
                catch (MatchException v31) {
                    throw v31;
                }
                catch (MatchException v32) {
                    throw v32;
                }
                if (lM.l.player.getY() >= StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-291626295562832640L, (long)var2_2)) {
                    v33 = true;
                } else lbl_1000:
                // 2 sources

                {
                    v33 = false;
                }
                var29_18 = v33;
                try {
                    if (var27_15) break block65;
                }
                catch (MatchException v34) {
                    throw v34;
                }
                catch (MatchException v35) {
                    throw v35;
                }
                v36 = a3.Equip;
                break block66;
            }
            v36 = var29_18 != false ? a3.Acquire : a3.Rise;
        }
        this.N = v36;
        var30_19 = String.valueOf((Object)this.N);
        var31_20 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-291626295562832640L, (long)var2_2);
        var33_21 = this.O.getScoreboardName();
        StringDecryptor.a("r", "onEnable target=" + var33_21 + " apexY=" + (double)var31_20 + " phase=" + var30_19, (long)-452112701017343644L, (long)var2_2);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void l() {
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object[] v13 = new Object[0];
        Object[] v14 = new Object[0];
        Object[] v15 = new Object[0];
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object[] v2 = new Object[0];
        Object v20 = null;
        Object v21 = null;
        Object v23 = null;
        Object v24 = null;
        String v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object[] v28 = new Object[0];
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object[] v8 = new Object[0];
        Object v9 = null;
        long var10_7 = 0L;
        long var12_8 = 0L;
        long var14_9 = 0L;
        Object var16_10 = null;
        Object var17_11 = null;
        Object var18_12 = null;
        Object var19_13 = null;
        Object var20_14 = null;
        Object var21_15 = null;
        Object var22_16 = null;
        Object var23_17 = null;
        Object var24_18 = null;
        Object var25_19 = null;
        Object var26_20 = null;
        Object var27_21 = null;
        Object var28_22 = null;
        Object var29_23 = null;
        boolean var2_2 = false;
        Object var30_24 = null;
        Object var31_25 = null;
        Object var32_26 = null;
        Object var33_27 = null;
        boolean var3_3 = false;
        long var4_4 = 0L;
        long var6_5 = 0L;
        long var8_6 = 0L;
        block65: {
            block66: {
                block59: {
                    block64: {
                        block58: {
                            block63: {
                                block62: {
                                    block61: {
                                        block60: {
                                            var2_2 = (Boolean)var1_1[0];
                                            var3_3 = (Boolean)var1_1[1];
                                            var4_4 = (Long)var1_1[2];
                                            v0 = var4_4 = lM.bb ^ var4_4;
                                            var6_5 = v0 ^ 89032690342514L;
                                            var8_6 = v0 ^ 25882983671472L;
                                            var10_7 = v0 ^ 87281925190168L;
                                            var12_8 = v0 ^ 94990013476971L;
                                            var14_9 = v0 ^ 19718642083255L;
                                            var16_10 = StringDecryptor.a("r", (long)5908982610547269572L, (long)var4_4);
                                            v1 = lM.M;
                                            if (var16_10 == null) {
                                                if (!v1) {
                                                    return;
                                                }
                                                v2 = new Object[1];
                                                v2[0] = var6_5;
                                                v1 = r1.a(v2);
                                            }
                                            var17_11 = v1;
                                            v3 = this.J.a();
                                            v4 = String.valueOf(this.K.a());
                                            v5 = var17_11;
                                            if (var16_10 != null) break block60;
                                            try {
                                                if (v5) {
                                                }
                                                // pseudo: GOTO lbl_1000
                                            }
                                            catch (MatchException v6) {
                                                throw v6;
                                            }
                                            catch (MatchException v7) {
                                                throw v7;
                                            }
                                            v5 = lM.l.player.isFallFlying();
                                        }
                                        if (var16_10 == null) {
                                            // pseudo: if (!v5) goto lbl_1000
                                            // 1 sources

                                            {
                                                v5 = true;
                                                // pseudo: GOTO lbl42
                                            }
                                        }
                                        break block61;
                                        // 2 sources

                                        {
                                            v5 = false;
                                        }
                                    }
                                    if (var17_11) {
                                        v8 = new Object[2];
                                        v8[1] = var8_6;
                                        v8[0] = lM.l.player.getItemBySlot(EquipmentSlot.CHEST);
                                        v9 = StringDecryptor.a("r", (Object)v8, (long)5918681740208683068L, (long)var4_4);
                                    } else {
                                        v9 = "no player";
                                    }
                                    v10 = var17_11;
                                    if (var16_10 != null) break block62;
                                    try {
                                        if (v10) {
                                        }
                                        // pseudo: GOTO lbl_1000
                                    }
                                    catch (MatchException v11) {
                                        throw v11;
                                    }
                                    catch (MatchException v12) {
                                        throw v12;
                                    }
                                    v10 = lM.l.player.onGround();
                                }
                                if (var16_10 == null) {
                                    // pseudo: if (!v10) goto lbl_1000
                                    // 1 sources

                                    {
                                        v10 = true;
                                        // pseudo: GOTO lbl69
                                    }
                                }
                                break block63;
                                // 2 sources

                                {
                                    v10 = false;
                                }
                            }
                            v13 = new Object[1];
                            v13[0] = var10_7;
                            v14 = new Object[1];
                            v14[0] = var12_8;
                            v15 = new Object[2];
                            v15[1] = var14_9;
                            v15[0] = nz_.x;
                            var18_12 = String.valueOf((Object)this.N);
                            var19_13 = StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)v15, (long)5836054610392284814L, (long)var4_4);
                            var20_14 = StringDecryptor.a("\u00fd", (Object)nz_.x, (Object)new Object[0], (long)5833825704646769000L, (long)var4_4);
                            var21_15 = StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)v14, (long)5786301220052092236L, (long)var4_4);
                            var22_16 = StringDecryptor.a("\u00fd", (Object)this, (long)5913842852407630815L, (long)var4_4);
                            var23_17 = StringDecryptor.a("\u00fd", (Object)this, (Object)v13, (long)6051761564668007276L, (long)var4_4);
                            var24_18 = this.ab;
                            var25_19 = this.ac;
                            var26_20 = var3_3;
                            var27_21 = v10;
                            var28_22 = v9;
                            var29_23 = v5;
                            var30_24 = var2_2;
                            var31_25 = v4;
                            var32_26 = v3;
                            var33_27 = this.an;
                            StringDecryptor.a("r", "onDisable: autoDisabling=" + var33_27 + " enableEFly=" + var32_26 + " eflyMode=" + var31_25 + " gliding=" + var30_24 + " isFallFlying=" + var29_23 + " chest=" + (String)var28_22 + " onGround=" + var27_21 + " wantsWings=" + var26_20 + " wasElytraWorn=" + var25_19 + " wasElytraFlyOn=" + var24_18 + " ghostActive=" + (boolean)var23_17 + " grimActive=" + (boolean)var22_16 + " clientGhostMode=" + (boolean)var21_15 + " eflyState=" + (boolean)var20_14 + " eflyAllowed=" + (boolean)var19_13 + " phase=" + var18_12, (long)5766288505428545752L, (long)var4_4);
                            v16 = this.J.a();
                            if (var16_10 == null) {
                                block56: {
                                    try {
                                        if (v16) break block56;
                                    }
                                    catch (MatchException v17) {
                                        throw v17;
                                    }
                                    catch (MatchException v18) {
                                        throw v18;
                                    }
                                    StringDecryptor.a("r", "EnableEFly: off, no handoff", (long)5766288505428545752L, (long)var4_4);
                                    return;
                                }
                                v16 = this.an;
                            }
                            if (var16_10 == null) {
                                block57: {
                                    try {
                                        if (!v16) break block57;
                                    }
                                    catch (MatchException v19) {
                                        throw v19;
                                    }
                                    catch (MatchException v20) {
                                        throw v20;
                                    }
                                    v21 = var2_2;
                                    if (v21) {
                                        return;
                                    }
                                }
                                v16 = this.an;
                            }
                            if (var16_10 != null) break block64;
                            try {
                                if (v16) break block58;
                            }
                            catch (MatchException v23) {
                                throw v23;
                            }
                            catch (MatchException v24) {
                                throw v24;
                            }
                            v25 = "this was a manual toggle; the handoff only runs when the module disables itself";
                            break block65;
                        }
                        v16 = var17_11;
                    }
                    if (var16_10 != null) break block66;
                    try {
                        if (v16) break block59;
                    }
                    catch (MatchException v26) {
                        throw v26;
                    }
                    catch (MatchException v27) {
                        throw v27;
                    }
                    v25 = "no player";
                    break block65;
                }
                v16 = lM.l.player.isFallFlying();
            }
            if (!v16) {
                v25 = "not gliding at disable";
            } else {
                v28 = new Object[2];
                v28[1] = var8_6;
                v28[0] = lM.l.player.getItemBySlot(EquipmentSlot.CHEST);
                v25 = "the chest holds " + (String)StringDecryptor.a("r", (Object)v28, (long)5918681740208683068L, (long)var4_4) + ", not an elytra";
            }
        }
        StringDecryptor.a("r", "EnableEFly: skipped, " + (String)v25, (long)5766288505428545752L, (long)var4_4);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(Object[] objectArray) {
        String string;
        boolean bl;
        boolean bl2;
        boolean bl3;
        boolean bl4;
        CallSite callSite;
        CallSite callSite2;
        String string2;
        CallSite callSite3;
        int n;
        long l;
        long l10;
        block24: {
            Screen screen;
            block23: {
                block20: {
                    CallSite callSite4;
                    long l11;
                    long l12;
                    long l13;
                    long l14;
                    block21: {
                        block22: {
                            block19: {
                                l10 = (Long)objectArray[0];
                                long l15 = l10 = bb ^ l10;
                                long l16 = l15 ^ 0x6DB491F175D0L;
                                l14 = l15 ^ 0x3E7C32FF30CCL;
                                l13 = l15 ^ 0x1CB9CB7C9455L;
                                l12 = l15 ^ 0x2AC7421CC912L;
                                l = l15 ^ 0x3A2254B9DF58L;
                                l11 = l15 ^ 0x6C6BF13C5B0FL;
                                callSite4 = StringDecryptor.a("r", (long)-4782029860598861722L, (long)l10);
                                n = this.ao--;
                                if (callSite4 == null) {
                                    if (n <= 0) {
                                        return;
                                    }
                                    n = M ? 1 : 0;
                                }
                                if (callSite4 == null) {
                                    try {
                                        if (n == 0) break block19;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    Object[] objectArray2 = new Object[1];
                                    objectArray2[0] = l16;
                                    n = r1.a(objectArray2) ? 1 : 0;
                                }
                                if (callSite4 != null) break block21;
                                if (n != 0) break block22;
                            }
                            return;
                        }
                        n = 40 - this.ao;
                    }
                    callSite3 = StringDecryptor.a("\u00fd", (Object)nz_.x, (Object)new Object[0], (long)-4659021244390992182L, (long)l10);
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l13;
                    string2 = String.valueOf(StringDecryptor.a("\u00fd", (Object)nz_.x, (Object)objectArray3, (long)-4818015295718495383L, (long)l10));
                    callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-4659021244390992182L, (long)l10);
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = l12;
                    objectArray4[0] = lM.l.player.getItemBySlot(EquipmentSlot.CHEST);
                    callSite = StringDecryptor.a("r", (Object)objectArray4, (long)-4791446401745004642L, (long)l10);
                    bl4 = lM.l.player.isFallFlying();
                    bl3 = lM.l.player.onGround();
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l14;
                    bl2 = tb_.b(objectArray5);
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = l11;
                    bl = tn_.b(objectArray6);
                    screen = lM.l.gui.screen();
                    if (callSite4 != null) break block23;
                    try {
                        if (screen != null) break block20;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    string = "none";
                    break block24;
                }
                screen = lM.l.gui.screen();
            }
            string = screen.getClass().getSimpleName();
        }
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = l;
        objectArray7[0] = lM.l.player.getY();
        CallSite callSite5 = StringDecryptor.a("r", (Object)objectArray7, (long)-4883740764968228701L, (long)l10);
        String string3 = string;
        boolean bl5 = bl;
        boolean bl6 = bl2;
        boolean bl7 = bl3;
        boolean bl8 = bl4;
        CallSite callSite6 = callSite;
        CallSite callSite7 = callSite2;
        String string4 = string2;
        CallSite callSite8 = callSite3;
        int n10 = n;
        StringDecryptor.a("r", "handoff +" + n10 + ": eflyState=" + (boolean)callSite8 + " eflyMode=" + string4 + " maceState=" + (boolean)callSite7 + " chest=" + (String)((Object)callSite6) + " gliding=" + bl8 + " onGround=" + bl7 + " rocket=" + bl6 + " crawlBlocked=" + bl5 + " screen=" + string3 + " y=" + (String)((Object)callSite5), (long)-4636520046834974854L, (long)l10);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    private void e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l10 = l = bb ^ l;
        long l11 = l10 ^ 0x5549D1A3074DL;
        long l12 = l10 ^ 0x513C22FB3F6BL;
        long l13 = l10 ^ 0x34D8F6250743L;
        StringDecryptor.a("r", "bail: " + string + " phase=" + String.valueOf((Object)this.N), (long)20187171517350042L, (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l12;
        objectArray2[0] = "bail";
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)20872462385085410L, (long)l);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l13;
        objectArray3[0] = new un_((String)((Object)StringDecryptor.a("\u00fd", (Object)this, (long)82007362358858563L, (long)l)), string, dv_.WARNING, dR.Yellow);
        uq_.a(objectArray3);
        this.an = true;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l11;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)287517096805077063L, (long)l);
    }

    private void f(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = bb ^ l) ^ 0xABDDA5FA99L;
        StringDecryptor.a("r", "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.f>" + string, (long)-174534542264550066L, (long)l);
        this.an = true;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-132536623141360237L, (long)l);
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(gr_ var1_1) {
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void g(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            long l10 = (l = bb ^ l) ^ 0x5AAE4FE5C6B6L;
            CallSite callSite = StringDecryptor.a("r", (long)5635380973247284208L, (long)l);
            lM lM2 = this;
            if (callSite == null) {
                try {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l10;
                    objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.g>";
                    if (StringDecryptor.a("\u00fd", (Object)lM2, (Object)objectArray2, (long)5643442981760881244L, (long)l) == false) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                lM2 = this;
            }
            lM2.N = a3.Rise;
        }
    }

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
    private void x(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object[] v11 = new Object[0];
        Object[] v12 = new Object[0];
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object[] v19 = new Object[0];
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object[] v25 = new Object[0];
        Object[] v26 = new Object[0];
        Object[] v27 = new Object[0];
        Object[] v28 = new Object[0];
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object[] v35 = new Object[0];
        Object[] v36 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        Object var18_10 = null;
        Object var19_11 = null;
        Object var19_12 = null;
        Object var20_13 = null;
        Object var22_14 = null;
        Object var23_15 = null;
        Object var24_16 = null;
        Object var25_17 = null;
        Object var26_18 = null;
        Object var27_19 = null;
        Object var28_20 = null;
        Object var29_21 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block71: {
            block70: {
                block69: {
                    block67: {
                        block63: {
                            block65: {
                                block68: {
                                    block64: {
                                        var2_2 = (Long)var1_1[0];
                                        v0 = var2_2 = lM.bb ^ var2_2;
                                        var4_3 = v0 ^ 104685926467631L;
                                        var6_4 = v0 ^ 85500087138408L;
                                        var8_5 = v0 ^ 98373989401014L;
                                        var10_6 = v0 ^ 80940471982076L;
                                        var12_7 = v0 ^ 4383861597266L;
                                        var14_8 = v0 ^ 18249082018041L;
                                        var16_9 = v0 ^ 95427961869278L;
                                        var18_10 = StringDecryptor.a("r", (long)-790765933703661374L, (long)var2_2);
                                        if (var18_10 != null) break block67;
                                        try {
                                            if (lM.l.player.getItemBySlot(EquipmentSlot.CHEST).getItem() == Items.ELYTRA) break block63;
                                        }
                                        catch (MatchException v1) {
                                            throw v1;
                                        }
                                        catch (MatchException v2) {
                                            throw v2;
                                        }
                                        v3 = this.R;
                                        if (v3 >= 0) break block64;
                                        v6 = 0x7FFFFFFF;
                                        break block68;
                                    }
                                    v6 = lM.l.player.tickCount - this.R;
                                }
                                var19_11 = v6;
                                try {
                                    if (var19_11 >= 20) break block65;
                                }
                                catch (MatchException v7) {
                                    throw v7;
                                }
                                catch (MatchException v8) {
                                    throw v8;
                                }
                                v9 = new Object[2];
                                v9[1] = var8_5;
                                v9[0] = lM.l.player.getItemBySlot(EquipmentSlot.CHEST);
                                StringDecryptor.a("r", "Rise: chest=" + (String)StringDecryptor.a("r", (Object)v9, (long)-782166883682541766L, (long)var2_2) + " waiting for elytra confirm, age=" + var19_11, (long)-647473629524576290L, (long)var2_2);
                                return;
                            }
                            if (this.S < 1) {
                                ++this.S;
                                StringDecryptor.a("r", "Rise: elytra unconfirmed after " + var19_11 + " ticks, retrying swap", (long)-647473629524576290L, (long)var2_2);
                                v10 = new Object[2];
                                v10[1] = var4_3;
                                v10[0] = "Rise-retry";
                                StringDecryptor.a("\u00fd", (Object)this, (Object)v10, (long)-644532140225983322L, (long)var2_2);
                                this.N = a3.SwapOn;
                                return;
                            }
                            v11 = new Object[2];
                            v11[1] = "No elytra equipped";
                            v11[0] = var14_8;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)v11, (long)-633467115545005106L, (long)var2_2);
                            return;
                        }
                        this.R = -1;
                        this.S = 0;
                    }
                    v12 = new Object[2];
                    v12[1] = false;
                    v12[0] = var12_7;
                    v13 /* !! */  = StringDecryptor.a("\u00fd", (Object)this, (Object)v12, (long)-723343593298451767L, (long)var2_2);
                    if (var18_10 == null) {
                        if (v13 /* !! */  == false) {
                            return;
                        }
                        v13 /* !! */  = (CallSite)lM.l.player.isFallFlying();
                    }
                    var19_12 = v13 /* !! */ ;
                    var20_13 = lM.l.player.getY() - this.O.getY();
                    v14 /* !! */  = var19_12;
                    if (var18_10 != null) break block69;
                    try {
                        if (v14 /* !! */  != false) {
                        }
                        // pseudo: GOTO lbl_1000
                    }
                    catch (MatchException v15) {
                        throw v15;
                    }
                    catch (MatchException v16) {
                        throw v16;
                    }
                    v14 /* !! */  = (CallSite)lM.l.player.onGround();
                }
                if (var18_10 != null) break block70;
                try {
                    if (v14 /* !! */  == false) {
                    }
                    // pseudo: GOTO lbl_1000
                }
                catch (MatchException v17) {
                    throw v17;
                }
                catch (MatchException v18) {
                    throw v18;
                }
                v19 = new Object[1];
                v19[0] = var16_9;
                v14 /* !! */  = StringDecryptor.a("\u00fd", (Object)this, (Object)v19, (long)-645358307727023990L, (long)var2_2);
            }
            if (var18_10 != null) break block71;
            try {
                if (v14 /* !! */  == false) {
                }
                // pseudo: GOTO lbl_1000
            }
            catch (MatchException v20) {
                throw v20;
            }
            catch (MatchException v21) {
                throw v21;
            }
            v22 = lM.l.player.verticalCollision;
            if (v22) {
            }
            // pseudo: GOTO lbl_1000
            if (lM.l.player.getDeltaMovement().y >= 0.0) lbl_1000:
            // 2 sources

            {
                v14 /* !! */  = (CallSite)true;
            } else lbl_1000:
            // 4 sources

            {
                v14 /* !! */  = (CallSite)false;
            }
        }
        var22_14 /* !! */  = v14 /* !! */ ;
        v25 = new Object[2];
        v25[1] = var10_6;
        v25[0] = lM.l.player.getY();
        v26 = new Object[2];
        v26[1] = var10_6;
        v26[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-771913636645274694L, (long)var2_2);
        v27 = new Object[2];
        v27[1] = var10_6;
        v27[0] = var20_13;
        v28 = new Object[1];
        v28[0] = var6_4;
        var23_15 = tb_.b(v28);
        var24_16 = lM.l.player.onGround();
        var25_17 = var19_12;
        var26_18 /* !! */  = var22_14 /* !! */ ;
        var27_19 = StringDecryptor.a("r", (Object)v27, (long)-820495049672089593L, (long)var2_2);
        var28_20 = StringDecryptor.a("r", (Object)v26, (long)-820495049672089593L, (long)var2_2);
        var29_21 = StringDecryptor.a("r", (Object)v25, (long)-820495049672089593L, (long)var2_2);
        StringDecryptor.a("r", "Rise: y=" + (String)var29_21 + " apexY=" + (String)var28_20 + " drop=" + (String)var27_19 + " blocked=" + (boolean)var26_18 /* !! */  + " gliding=" + (boolean)var25_17 + " onGround=" + var24_16 + " rocket=" + var23_15, (long)-647473629524576290L, (long)var2_2);
        v29 = var19_12;
        if (var18_10 == null) {
            block66: {
                try {
                    if (v29 == false) break block66;
                }
                catch (MatchException v30) {
                    throw v30;
                }
                catch (MatchException v31) {
                    throw v31;
                }
                cfr_temp_0 = lM.l.player.getY() - StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-771913636645274694L, (long)var2_2);
                v32 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                if (v32 < 0) break block66;
                this.P = 0;
                this.N = a3.Acquire;
                return;
            }
            v29 = var22_14 /* !! */ ;
        }
        if (v29 == false) return;
        this.T = lM.l.player.getY();
        v35 = new Object[2];
        v35[1] = var10_6;
        v35[0] = this.T;
        v36 = new Object[2];
        v36[1] = var10_6;
        v36[0] = var20_13;
        StringDecryptor.a("r", "Rise: ceiling at y=" + (String)StringDecryptor.a("r", (Object)v35, (long)-820495049672089593L, (long)var2_2) + ", diving from here, drop=" + (String)StringDecryptor.a("r", (Object)v36, (long)-820495049672089593L, (long)var2_2), (long)-647473629524576290L, (long)var2_2);
        this.P = 0;
        this.N = a3.Acquire;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void y(Object[] objectArray) {
        block30: {
            LocalPlayer localPlayer;
            long l = (Long)objectArray[0];
            long l10 = l = bb ^ l;
            long l11 = l10 ^ 0x7069FB95E541L;
            long l12 = l10 ^ 0x74379DD30AD5L;
            long l13 = l10 ^ 0x2D3203CA85D0L;
            long l14 = l10 ^ 0x298A55006277L;
            CallSite callSite = StringDecryptor.a("r", (long)7507394168274773483L, (long)l);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l12;
            objectArray2[0] = lM.l.player.getY();
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l11;
            int n = this.P;
            boolean bl = tb_.b(objectArray3);
            boolean bl2 = lM.l.player.onGround();
            boolean bl3 = lM.l.player.isFallFlying();
            CallSite callSite2 = StringDecryptor.a("r", (Object)objectArray2, (long)7616776313060441390L, (long)l);
            StringDecryptor.a("r", "Acquire: y=" + (String)((Object)callSite2) + " gliding=" + bl3 + " onGround=" + bl2 + " rocket=" + bl + " ticks=" + n, (long)7650080302790257399L, (long)l);
            CallSite callSite3 = callSite;
            Object object = lM.l.player;
            if (callSite3 == null) {
                block27: {
                    try {
                        if (!((Entity)object).onGround()) break block27;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = "Landed while acquiring";
                    objectArray4[0] = l13;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)7646061760827092711L, (long)l);
                    return;
                }
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = true;
                objectArray5[0] = l14;
                object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)7739232268174053956L, (long)l);
            }
            LocalPlayer localPlayer2 = localPlayer = object;
            if (callSite3 == null) {
                block28: {
                    try {
                        if (localPlayer2 == null) break block28;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    LocalPlayer localPlayer3 = lM.l.player;
                    if (!localPlayer3.isFallFlying()) break block28;
                    this.O = localPlayer;
                    this.N = a3.Dive;
                    return;
                }
                localPlayer2 = localPlayer;
            }
            if (localPlayer2 == null) {
                lM lM2;
                block29: {
                    try {
                        lM2 = this;
                        if (callSite3 != null) break block29;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (++lM2.P <= this.G.a(new Object[0])) break block30;
                    lM2 = this;
                }
                Object[] objectArray6 = new Object[2];
                objectArray6[1] = "No target in range";
                objectArray6[0] = l13;
                StringDecryptor.a("\u00fd", (Object)lM2, (Object)objectArray6, (long)7646061760827092711L, (long)l);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void z(Object[] objectArray) {
        Object var16_10 = null;
        Object object;
        Object object2;
        long l;
        long l10;
        block26: {
            Object object3;
            block25: {
                block24: {
                    l10 = (Long)objectArray[0];
                    long l11 = l10 = bb ^ l10;
                    long l12 = l11 ^ 0x5F2DA93A999DL;
                    long l13 = l11 ^ 0x1ACB618AA4A4L;
                    long l14 = l11 ^ 0x9AF2104D80FL;
                    long l15 = l11 ^ 0x18A41B9115E8L;
                    l = l11 ^ 0x5DB95A964BE9L;
                    CallSite callSite = StringDecryptor.a("r", (long)3886812797880055860L, (long)l10);
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = true;
                    objectArray2[0] = l13;
                    Object object4 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)3819109530939023935L, (long)l10);
                    if (callSite == null) {
                        if (object4 == false) {
                            return;
                        }
                        object4 = lM.l.player.onGround();
                    }
                    CallSite callSite2 = callSite;
                    if (l10 >= 0L) {
                        if (callSite2 == null) {
                            block22: {
                                try {
                                    if (object4 == false) break block22;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                Object[] objectArray3 = new Object[2];
                                objectArray3[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.z>";
                                objectArray3[0] = l14;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)4018161069301543736L, (long)l10);
                                return;
                            }
                            object4 = lM.l.player.isFallFlying();
                        }
                        callSite2 = callSite;
                    }
                    if (callSite2 == null) {
                        block23: {
                            try {
                                if (object4 != false) break block23;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            StringDecryptor.a("r", "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.z>", (long)4032321583787341608L, (long)l10);
                            return;
                        }
                        Object[] objectArray4 = new Object[1];
                        objectArray4[0] = l12;
                        object4 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)3878802484578920638L, (long)l10);
                    }
                    object2 = object4;
                    StringDecryptor.a("r", "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.z>" + (int)object2 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.z>" + String.valueOf(lM.l.player.getDeltaMovement()), (long)4032321583787341608L, (long)l10);
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l15;
                    object3 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)3750507630524789916L, (long)l10);
                    if (callSite != null) break block25;
                    try {
                        if (object3 == false) break block24;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    object = this.F.a(new Object[0]) + 2;
                    break block26;
                }
                object3 = this.F.a(new Object[0]);
            }
            object = object3 + true;
        }
        reference var16_10 = object;
        if (l10 < 0L) return;
        if (object2 > var16_10) return;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)3810563428332932802L, (long)l10);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void A(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        long l16;
        long l17;
        long l18;
        block13: {
            l18 = (Long)objectArray[0];
            long l19 = l18 = bb ^ l18;
            l17 = l19 ^ 0x2144EBFC049BL;
            l16 = l19 ^ 0x5C065E35B981L;
            l15 = l19 ^ 0x2284A6B9F4E8L;
            l14 = l19 ^ 0x52A5969AC8DL;
            l13 = l19 ^ 0x7632BB5DCE81L;
            l12 = l19 ^ 0x36434ADE514L;
            l11 = l19 ^ 0x13812208F35EL;
            l10 = l19 ^ 0xCDBF26FB0D9L;
            long l20 = l19 ^ 0x5B8F8684B1BCL;
            l = l19 ^ 0x4A84BC117C5BL;
            long l21 = l19 ^ 0x3F1B0E62895BL;
            CallSite callSite = StringDecryptor.a("r", (long)-7951957749451940768L, (long)l18);
            lM lM2 = this;
            if (callSite == null) {
                try {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l20;
                    if (StringDecryptor.a("\u00fd", (Object)lM2, (Object)objectArray2, (long)-8045616987423387448L, (long)l18) == false) break block13;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                lM2 = this;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l21;
            StringDecryptor.a("\u00fd", (Object)lM2, (Object)objectArray3, (long)-7868160040665883252L, (long)l18);
            return;
        }
        if (lM.l.player.containerMenu != lM.l.player.inventoryMenu) {
            StringDecryptor.a("r", "swapOff: another GUI open, waiting", (long)-7808700560720440452L, (long)l18);
            return;
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l17;
        CallSite callSite = StringDecryptor.a("r", (Object)objectArray4, (long)-8067588276110769552L, (long)l18);
        if (callSite == -1) {
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l13;
            callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-7805261791183096865L, (long)l18);
        }
        if (callSite == -1) {
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = "No slot for the elytra";
            objectArray6[0] = l;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)-7811736410199681172L, (long)l18);
            return;
        }
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = l12;
        objectArray7[0] = lM.l.player.getInventory().getItem((int)callSite);
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = l12;
        objectArray8[0] = lM.l.player.getItemBySlot(EquipmentSlot.CHEST);
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = l12;
        objectArray9[0] = lM.l.player.containerMenu.getCarried();
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = l11;
        objectArray10[0] = lM.l.player.fallDistance;
        CallSite callSite2 = StringDecryptor.a("r", (Object)objectArray10, (long)-8052614232236604251L, (long)l18);
        boolean bl = lM.l.player.isFallFlying();
        int n = lM.l.player.containerMenu.getStateId();
        String string = lM.l.player.containerMenu.getClass().getSimpleName();
        CallSite callSite3 = StringDecryptor.a("r", (Object)objectArray9, (long)-7960264893094200424L, (long)l18);
        CallSite callSite4 = StringDecryptor.a("r", (Object)objectArray8, (long)-7960264893094200424L, (long)l18);
        CallSite callSite5 = StringDecryptor.a("r", (Object)objectArray7, (long)-7960264893094200424L, (long)l18);
        CallSite callSite6 = callSite;
        StringDecryptor.a("r", "swapOff BEFORE: slot=" + (int)callSite6 + " slotItem=" + (String)((Object)callSite5) + " chest=" + (String)((Object)callSite4) + " cursor=" + (String)((Object)callSite3) + " menu=" + string + " stateId=" + n + " gliding=" + bl + " fallDistance=" + (String)((Object)callSite2), (long)-7808700560720440452L, (long)l18);
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = l15;
        objectArray11[0] = EquipmentSlot.CHEST.getIndex();
        Object[] objectArray12 = new Object[2];
        objectArray12[1] = (int)callSite;
        objectArray12[0] = l16;
        tt_.a(new Object[0]).d(objectArray11).b(objectArray12);
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l10;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray13, (long)-7834335710682986076L, (long)l18);
        Object[] objectArray14 = new Object[2];
        objectArray14[1] = l12;
        objectArray14[0] = lM.l.player.getInventory().getItem((int)callSite);
        Object[] objectArray15 = new Object[2];
        objectArray15[1] = l12;
        objectArray15[0] = lM.l.player.getItemBySlot(EquipmentSlot.CHEST);
        Object[] objectArray16 = new Object[2];
        objectArray16[1] = l12;
        objectArray16[0] = lM.l.player.containerMenu.getCarried();
        int n10 = lM.l.player.containerMenu.getStateId();
        CallSite callSite7 = StringDecryptor.a("r", (Object)objectArray16, (long)-7960264893094200424L, (long)l18);
        CallSite callSite8 = StringDecryptor.a("r", (Object)objectArray15, (long)-7960264893094200424L, (long)l18);
        CallSite callSite9 = StringDecryptor.a("r", (Object)objectArray14, (long)-7960264893094200424L, (long)l18);
        CallSite callSite10 = callSite;
        StringDecryptor.a("r", "swapOff AFTER: slot=" + (int)callSite10 + " slotItem=" + (String)((Object)callSite9) + " chest=" + (String)((Object)callSite8) + " cursor=" + (String)((Object)callSite7) + " stateId=" + n10, (long)-7808700560720440452L, (long)l18);
        Object[] objectArray17 = new Object[2];
        objectArray17[1] = l14;
        objectArray17[0] = "swapOff";
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray17, (long)-7805737117964933116L, (long)l18);
        this.Q = this.F.a(new Object[0]);
        this.N = a3.Attack;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void B(Object[] objectArray) {
        CallSite callSite;
        long l = (Long)objectArray[0];
        long l10 = l = bb ^ l;
        long l11 = l10 ^ 0x4FDF8D1CDDCBL;
        long l12 = l10 ^ 0x22EDFD4C83F2L;
        long l13 = l10 ^ 0x3208EBE995B8L;
        long l14 = l10 ^ 0x6B0D75F01ABDL;
        Object[] objectArray2 = StringDecryptor.a("r", (long)-629702373070996858L, (long)l);
        if (this.af == a1.EquipChest) {
            return;
        }
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = 0;
        objectArray3[1] = l11;
        objectArray3[0] = 0;
        CallSite callSite2 = callSite = StringDecryptor.a("r", (Object)objectArray3, (long)-756496598558108141L, (long)l);
        Object[] objectArray4 = objectArray2;
        if (l >= 0L) {
            if (objectArray4 == null) {
                block9: {
                    try {
                        if (callSite2 != -1) break block9;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.B>";
                    objectArray5[0] = l14;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-760824017590324854L, (long)l);
                    return;
                }
                callSite2 = callSite;
            }
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = l12;
            objectArray4 = objectArray6;
            objectArray6[0] = lM.l.player.getItemBySlot(EquipmentSlot.CHEST);
        }
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = l13;
        objectArray7[0] = lM.l.player.fallDistance;
        CallSite callSite3 = StringDecryptor.a("r", (Object)objectArray7, (long)-659355626871643581L, (long)l);
        CallSite callSite4 = StringDecryptor.a("r", (Object)objectArray4, (long)-621122053466350210L, (long)l);
        CallSite callSite5 = callSite2;
        StringDecryptor.a("r", "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.B>" + (int)callSite5 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.B>" + (String)((Object)callSite4) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.B>" + (String)((Object)callSite3), (long)-772422588411660902L, (long)l);
        this.af = a1.EquipChest;
        this.ag = (int)callSite;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void C(Object[] objectArray) {
        block24: {
            lM lM2;
            block23: {
                Object object;
                block22: {
                    CallSite callSite;
                    block21: {
                        long l = (Long)objectArray[0];
                        long l10 = l = bb ^ l;
                        long l11 = l10 ^ 0x66BF2FFE6D49L;
                        long l12 = l10 ^ 0x15A52D95815AL;
                        callSite = StringDecryptor.a("r", (long)-279847900553285159L, (long)l);
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = false;
                        objectArray2[0] = l11;
                        object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-221433300813009966L, (long)l);
                        if (callSite == null) {
                            if (object == false) {
                                return;
                            }
                            object = lM.l.player.onGround();
                        }
                        CallSite callSite2 = callSite;
                        if (l >= 0L) {
                            if (callSite2 == null) {
                                block20: {
                                    try {
                                        if (object == false) break block20;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    Object[] objectArray3 = new Object[2];
                                    objectArray3[1] = l12;
                                    objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.C>";
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-104433439965461297L, (long)l);
                                    return;
                                }
                                double d = lM.l.player.getY() - (this.O.getY() - 4.0);
                                object = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
                            }
                            callSite2 = callSite;
                        }
                        if (callSite2 != null) break block22;
                        try {
                            if (object >= 0) break block21;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = l12;
                        objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.C>";
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-104433439965461297L, (long)l);
                        return;
                    }
                    lM2 = this;
                    if (callSite != null) break block23;
                    object = lM2.Q;
                }
                if (object <= 0) break block24;
                lM2 = this;
            }
            --lM2.Q;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void D(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = bb ^ l) ^ 0x2B0E896082D1L;
        CallSite callSite = StringDecryptor.a("r", (long)-7855741308114591938L, (long)l);
        this.C.e(new Object[0]);
        CallSite callSite2 = callSite;
        lM lM2 = this;
        if (callSite2 == null) {
            block6: {
                try {
                    if (lM2.I.a().booleanValue()) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l10;
                objectArray2[0] = string;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-7819915879349417208L, (long)l);
                return;
            }
            StringDecryptor.a("r", "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.D>" + string + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.D>", (long)-7998436513309634526L, (long)l);
            this.T = Double.NaN;
            lM2 = this;
        }
        lM2.N = a3.SwapOn;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void E(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            long l10 = l = bb ^ l;
            long l11 = l10 ^ 0x6C13A7565D07L;
            long l12 = l10 ^ 0x7CF6B1F34B4DL;
            long l13 = l10 ^ 0x28740378A135L;
            CallSite callSite = StringDecryptor.a("r", (long)3006038373891253363L, (long)l);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l11;
            objectArray2[0] = lM.l.player.getItemBySlot(EquipmentSlot.CHEST);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l11;
            objectArray3[0] = lM.l.player.containerMenu.getCarried();
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = l12;
            objectArray4[0] = lM.l.player.getY();
            CallSite callSite2 = StringDecryptor.a("r", (Object)objectArray4, (long)2894743028968455350L, (long)l);
            boolean bl = lM.l.player.onGround();
            boolean bl2 = lM.l.player.isFallFlying();
            int n = lM.l.player.containerMenu.getStateId();
            String string = lM.l.player.containerMenu.getClass().getSimpleName();
            CallSite callSite3 = StringDecryptor.a("r", (Object)objectArray3, (long)2996048475010941835L, (long)l);
            CallSite callSite4 = StringDecryptor.a("r", (Object)objectArray2, (long)2996048475010941835L, (long)l);
            StringDecryptor.a("r", "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.E>" + (String)((Object)callSite4) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.E>" + (String)((Object)callSite3) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.E>" + string + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.E>" + n + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.E>" + bl2 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.E>" + bl + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.E>" + (String)((Object)callSite2), (long)3148723408089836399L, (long)l);
            CallSite callSite5 = callSite;
            lM lM2 = this;
            if (callSite5 == null) {
                try {
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = l13;
                    objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.E>";
                    if (StringDecryptor.a("\u00fd", (Object)lM2, (Object)objectArray5, (long)3013747797801973215L, (long)l) == false) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                lM2 = this;
            }
            lM2.N = a3.Rise;
        }
    }

    @EventHandler(priority=400)
    public void a(TravelEvent travelEvent) {
        float[] fArray;
        long l;
        long l10;
        long l11;
        long l12;
        block23: {
            int n;
            long l13;
            block22: {
                block21: {
                    long l14;
                    block20: {
                        long l15 = l12 = bb ^ 0xA53DB19EA12L;
                        l14 = l15 ^ 0x488C1C14C9B7L;
                        l13 = l15 ^ 0x219437837010L;
                        l11 = l15 ^ 0x351521BDB2F4L;
                        l10 = l15 ^ 0x4584845B0068L;
                        long l16 = l15 ^ 0x57147DD021DDL;
                        l = l15 ^ 0x75E429F9523CL;
                        String[] stringArray = a3.b();
                        try {
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l16;
                            if (!this.a(objectArray)) break block20;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        return;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l14;
                    try {
                        if (r1.a(objectArray)) break block21;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    return;
                }
                try {
                    try {
                        if (!travelEvent.a(new Object[0])) break block22;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    this.Y = false;
                    return;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            try {
                n = this.V;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (n == lM.l.player.tickCount) {
                    travelEvent.d = this.W;
                    travelEvent.e = this.X;
                    travelEvent.a(new Object[0]);
                    this.Y = true;
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l13;
            fArray = this.a(objectArray);
            try {
                try {
                    if (fArray != null) break block23;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                this.Y = false;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return;
        }
        hc_ hc_2 = new hc_(lM.l.player);
        Object[] objectArray = new Object[2];
        objectArray[1] = 1.0;
        objectArray[0] = new hc_(fArray[0], fArray[1]);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        hc_ hc_3 = hc_2.f(objectArray).b(objectArray2);
        hc_ hc_4 = hc_3.h(new Object[]{hc_2});
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = hc_4;
        objectArray3[0] = l10;
        Pair[] pairArray = hc_.a(objectArray3);
        hc_ hc_5 = hc_4;
        double d = 3.4028234663852886E38;
        for (Pair pair : pairArray) {
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = pair;
            objectArray4[1] = hc_2;
            objectArray4[0] = l;
            hc_ hc_6 = hc_.l(objectArray4);
            double d9 = hc_6.a(new Object[0]).distanceTo(hc_3.a(new Object[0]));
            try {
                if (!(d9 < d)) continue;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            hc_5 = hc_6;
            d = d9;
        }
        this.V = lM.l.player.tickCount;
        this.W = hc_5.a(new Object[0]);
        long cfr_ignored_0 = 0x7FB9413462D8764FL ^ l12;
        this.X = hc_5.b(new Object[0]);
        this.Y = true;
        travelEvent.d = this.W;
        travelEvent.e = this.X;
        travelEvent.a(new Object[0]);
        float f = this.X;
        float f5 = this.W;
        String string = String.valueOf((Object)this.N);
        lM.a("onGrim phase=" + string + " yaw=" + f5 + " pitch=" + f);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=1000)
    public void a(RotationEvent rotationEvent) {
        boolean bl;
        block23: {
            block24: {
                float f;
                float f5;
                boolean bl2;
                String[] stringArray;
                block22: {
                    block21: {
                        long l = bb ^ 0x4D3E9DEC8C0CL;
                        long l10 = l ^ 0x10793B2547C3L;
                        stringArray = a3.b();
                        try {
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l10;
                            if (this.a(objectArray)) {
                                return;
                            }
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        try {
                            if (rotationEvent.a(new Object[0]) == RotationMode.Grim) {
                                return;
                            }
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        try {
                            bl2 = this.Y;
                            if (stringArray != null) break block21;
                            if (!bl2) {
                                return;
                            }
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        rotationEvent.e = this.W;
                        rotationEvent.f = this.X;
                        rotationEvent.a(new Object[0]);
                        this.Y = false;
                        bl2 = this.b();
                    }
                    try {
                        if (stringArray != null) break block22;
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
                        if (!bl2) return;
                    }
                    bl2 = lM.l.player.isFallFlying();
                }
                try {
                    if (!bl2) return;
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
                    rotationEvent.g = true;
                    RotationEvent rotationEvent2 = rotationEvent;
                    RotationEvent rotationEvent3 = rotationEvent2;
                    f5 = rotationEvent2.e;
                    f = this.ae ? 1.0E-4f : -1.0E-4f;
                }
                try {
                    rotationEvent3.e = f5 + f;
                    lM lM2 = this;
                    bl = this.ae;
                    if (stringArray != null) break block23;
                    if (bl) break block24;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block23;
            }
            bl = false;
        }
        lM2.ae = bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PrePlayerTickEvent prePlayerTickEvent) {
        int n;
        long l;
        block12: {
            long l10;
            block11: {
                boolean bl;
                block10: {
                    long l11;
                    long l12 = l11 = bb ^ 0x2154492C5170L;
                    long l13 = l12 ^ 0x638B8E2172D5L;
                    long l14 = l12 ^ 0x64CB6039C5B5L;
                    l = l14 >>> 32;
                    n = (int)(l14 << 32 >>> 32);
                    l10 = l12 ^ 0x44673862DA48L;
                    String[] stringArray = a3.b();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l13;
                        bl = r1.a(objectArray);
                        if (stringArray != null) break block10;
                        if (!bl) {
                            return;
                        }
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        bl = this.b();
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                }
                try {
                    if (!bl) break block11;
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
                    if (lM.l.player.isFallFlying()) break block12;
                }
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            this.ad.a(objectArray);
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = n;
        objectArray[0] = l;
        this.ad.b(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gc_ var1_1) {
        long v0 = 0L;
        long v1 = 0L;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object[] v25 = new Object[0];
        Object v26 = null;
        Object[] v27 = new Object[0];
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object[] v32 = new Object[0];
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object[] v40 = new Object[0];
        Object[] v41 = new Object[0];
        Object[] v42 = new Object[0];
        Object v43 = null;
        Object[] v44 = new Object[0];
        Object[] v45 = new Object[0];
        Object v46 = null;
        Object v47 = null;
        Object[] v48 = new Object[0];
        Object[] v5 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        Object var14_8 = null;
        Object var15_9 = null;
        Object var16_10 = null;
        long var17_11 = 0L;
        Object var19_12 = null;
        Object var20_13 = null;
        Object var21_14 = null;
        Object var22_15 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block69: {
            block70: {
                block71: {
                    block68: {
                        block67: {
                            v0 = var2_2 = lM.bb ^ 99587519285588L;
                            var4_3 = v0 ^ 51723546559616L;
                            var6_4 = v0 ^ 26717946850033L;
                            var8_5 = v0 ^ 83563933989477L;
                            var10_6 = v0 ^ 76068909504283L;
                            var12_7 = v0 ^ 14542690998329L;
                            v1 = v0 ^ 39993814320566L;
                            var14_8 = (int)(v1 >>> 32);
                            var15_9 = (int)(v1 << 32 >>> 48);
                            var16_10 = (int)(v1 << 48 >>> 48);
                            var17_11 = v0 ^ 105183354896236L;
                            var19_12 = a3.b();
                            try {
                                v2 = this.b();
                            }
                            catch (MatchException v3) {
                                try {
                                    throw new RuntimeException(v3);
                                }
                                catch (MatchException v4) {
                                    throw new RuntimeException(v4);
                                }
                            }
                            {
                                if (v2 == false) return;
                            }
                            v5 = new Object[1];
                            v5[0] = var6_4;
                            try {
                                try {
                                    if (r1.a(v5) == false) return;
                                }
                                catch (MatchException v6) {
                                    throw new RuntimeException(v6);
                                }
                                v7 = lM.l.player.isFallFlying();
                            }
                            catch (MatchException v8) {
                                throw new RuntimeException(v8);
                            }
                            try {
                                if (!v7) {
                                    return;
                                }
                            }
                            catch (MatchException v9) {
                                throw new RuntimeException(v9);
                            }
                            try {
                                try {
                                    if (this.V != lM.l.player.tickCount) return;
                                }
                                catch (MatchException v10) {
                                    throw new RuntimeException(v10);
                                }
                            }
                            catch (MatchException v11) {
                                try {
                                    throw new RuntimeException(v11);
                                }
                                catch (MatchException v12) {
                                    throw new RuntimeException(v12);
                                }
                            }
                            {
                                // pseudo: if (this.Y) goto lbl76
                            }
lbl75:
                            // 1 sources

                            return;
lbl76:
                            // 1 sources

                            try {
                                v13 = this.N;
                                v14 = a3.Rise;
                            }
                            catch (MatchException v15) {
                                try {
                                    throw new RuntimeException(v15);
                                }
                                catch (MatchException v16) {
                                    throw new RuntimeException(v16);
                                }
                            }
                            {
                                if (v13 == v14) break block67;
                            }
                            try {
                                try {
                                    if (this.N == a3.Acquire) break block67;
                                }
                                catch (MatchException v17) {
                                    throw new RuntimeException(v17);
                                }
                                v18 = this.N;
                                v19 = a3.Dive;
                            }
                            catch (MatchException v20) {
                                throw new RuntimeException(v20);
                            }
                            if (v18 != v19) {
                                return;
                            }
                        }
                        try {
                            v21 = var1_1.f;
                        }
                        catch (MatchException v22) {
                            try {
                                throw new RuntimeException(v22);
                            }
                            catch (MatchException v23) {
                                throw new RuntimeException(v23);
                            }
                        }
                        {
                            if (v21 != false) return;
                        }
                        try {
                            if (var1_1.a(new Object[0])) {
                                return;
                            }
                        }
                        catch (MatchException v24) {
                            throw new RuntimeException(v24);
                        }
                        v25 = new Object[1];
                        v25[0] = var4_3;
                        try {
                            if (!this.ad.c(v25)) {
                                return;
                            }
                        }
                        catch (MatchException v26) {
                            throw new RuntimeException(v26);
                        }
                        try {
                            v27 = new Object[1];
                            v27[0] = var12_7;
                            v28 = this.ad.b(v27);
                        }
                        catch (MatchException v29) {
                            throw new RuntimeException(v29);
                        }
                        try {
                            if (!v28) break block68;
                            v30 = this.ad;
                        }
                        catch (MatchException v31) {
                            throw new RuntimeException(v31);
                        }
                        v32 = new Object[6];
                        v32[5] = 0.005;
                        v32[4] = Float.valueOf(sy_.a(new Object[0]));
                        v32[3] = Float.valueOf(sy_.b(new Object[0]));
                        v32[2] = Float.valueOf(this.W);
                        v32[1] = var8_5;
                        v32[0] = Float.valueOf(this.X);
                        v33 = v30.a(v32);
                        break block71;
                    }
                    v33 = null;
                }
                var20_13 = v33;
                try {
                    if (this.N != a3.Acquire) break block69;
                }
                catch (MatchException v34) {
                    try {
                        throw new RuntimeException(v34);
                    }
                    catch (MatchException v35) {
                        try {
                            throw new RuntimeException(v35);
                        }
                        catch (MatchException v36) {
                            try {
                                throw new RuntimeException(v36);
                            }
                            catch (MatchException v37) {
                                try {
                                    throw new RuntimeException(v37);
                                }
                                catch (MatchException v38) {
                                    throw new RuntimeException(v38);
                                }
                            }
                        }
                    }
                }
                {
                    if (var20_13 == null) break block70;
                    v39 = this.ad;
                }
                v40 = new Object[1];
                v40[0] = var10_6;
                if (v39.d(v40)) {
                    v41 = new Object[2];
                    v41[1] = var17_11;
                    v41[0] = var20_13;
                    v42 = new Object[2];
                    v42[1] = this.ad.b(v41);
                    v42[0] = var1_1;
                    this.ad.d(v42);
                    return;
                }
            }
            this.ad.e(new Object[]{var1_1});
            return;
        }
        try {
            if (var20_13 == null) {
                return;
            }
        }
        catch (MatchException v43) {
            throw new RuntimeException(v43);
        }
        v44 = new Object[2];
        v44[1] = Float.valueOf(this.W);
        v44[0] = Float.valueOf(this.X);
        var21_14 = t9.a(v44);
        v45 = new Object[7];
        v45[6] = (double)this.B.a(new Object[0]);
        v45[5] = (int)((char)var16_10);
        v45[4] = 0.0;
        v45[3] = var15_9;
        v45[2] = var21_14;
        v45[1] = var20_13;
        v45[0] = var14_8;
        var22_15 = t1.c(v45);
        try {
            if (var22_15 == null) return;
        }
        catch (MatchException v46) {
            throw new RuntimeException(v46);
        }
        try {
            if (var22_15.dot(var21_14) <= lM.l.player.getDeltaMovement().dot(var21_14)) {
                return;
            }
        }
        catch (MatchException v47) {
            throw new RuntimeException(v47);
        }
        v48 = new Object[2];
        v48[1] = var22_15;
        v48[0] = var1_1;
        this.ad.d(v48);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=50)
    public void a(hb_ hb_2) {
        lM lM2;
        long l;
        block29: {
            int n;
            String[] stringArray;
            long l10;
            long l11;
            long l12;
            block28: {
                block27: {
                    block26: {
                        long l13;
                        long l14 = l13 = bb ^ 0x786A3669982EL;
                        long l15 = l14 ^ 0x3AB5F164BB8BL;
                        l12 = l14 ^ 0x53ADDAF3022CL;
                        l11 = l14 ^ 0x177E19DAD668L;
                        l10 = l14 ^ 0x472CCCCDC0C8L;
                        l = l14 ^ 0x6D23342C1103L;
                        long l16 = l14 ^ 0x252D90A053E1L;
                        stringArray = a3.b();
                        try {
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l16;
                            n = this.a(objectArray);
                            if (stringArray != null) break block26;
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
                            if (n == 0) return;
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l15;
                        n = r1.a(objectArray) ? 1 : 0;
                    }
                    try {
                        if (stringArray != null) break block27;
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
                        if (n == 0) return;
                    }
                    n = hb_2.a(new Object[0]);
                }
                try {
                    if (stringArray != null) break block28;
                    if (n != 0) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    n = this.ak;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            try {
                if (n != lM.l.player.tickCount) {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l12;
                    this.al = this.a(objectArray);
                    this.ak = lM.l.player.tickCount;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (this.al == null) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            hc_ hc_2 = new hc_(this.al[0], this.al[1]);
            try {
                Object[] objectArray = new Object[3];
                objectArray[2] = this.A.a();
                objectArray[1] = l11;
                objectArray[0] = hc_2;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                hb_2.a(new Object[]{hb_2.a(new Object[0]).e(objectArray).b(objectArray2)});
                lM2 = this;
                if (stringArray != null) break block29;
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
                if (lM2.am == lM.l.player.tickCount) return;
            }
            this.am = lM.l.player.tickCount;
            lM2 = this;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = (double)this.al[0];
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = (double)this.al[1];
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l;
        objectArray4[0] = (double)lM.l.player.getYRot();
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l;
        objectArray5[0] = (double)lM.l.player.getXRot();
        String string = lM.a(objectArray5);
        String string2 = lM.a(objectArray4);
        String string3 = lM.a(objectArray3);
        String string4 = lM.a(objectArray);
        String string5 = String.valueOf((Object)lM2.N);
        lM.a("ghostRotate phase=" + string5 + " target=" + string4 + "/" + string3 + " body=" + string2 + "/" + string);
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
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=1000)
    public void a(gf_ var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object[] v16 = new Object[0];
        Object[] v17 = new Object[0];
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object[] v23 = new Object[0];
        Object v24 = null;
        Object[] v25 = new Object[0];
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object[] v30 = new Object[0];
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object[] v36 = new Object[0];
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object[] v8 = new Object[0];
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        Object var20_11 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block79: {
            block80: {
                block81: {
                    block77: {
                        block78: {
                            block75: {
                                block76: {
                                    block73: {
                                        block74: {
                                            block71: {
                                                block72: {
                                                    block69: {
                                                        block70: {
                                                            block67: {
                                                                block68: {
                                                                    block66: {
                                                                        v0 = var2_2 = lM.bb ^ 76271600766971L;
                                                                        var4_3 = v0 ^ 8253226789982L;
                                                                        var6_4 = v0 ^ 95527838596471L;
                                                                        var8_5 = v0 ^ 62252880014541L;
                                                                        var10_6 = v0 ^ 92673476716866L;
                                                                        var12_7 = v0 ^ 113247835250986L;
                                                                        var14_8 = v0 ^ 99928710435252L;
                                                                        var16_9 = v0 ^ 26499870770228L;
                                                                        var18_10 = v0 ^ 110988625213166L;
                                                                        var20_11 = a3.b();
                                                                        try {
                                                                            v1 = new Object[1];
                                                                            v1[0] = var4_3;
                                                                            v2 = r1.a(v1);
                                                                            if (var20_11 != null) break block66;
                                                                            if (!v2) {
                                                                                return;
                                                                            }
                                                                        }
                                                                        catch (MatchException v3) {
                                                                            throw new RuntimeException(v3);
                                                                        }
                                                                        v2 = this.b();
                                                                    }
                                                                    try {
                                                                        if (var20_11 != null) break block67;
                                                                    }
                                                                    catch (MatchException v4) {
                                                                        try {
                                                                            throw new RuntimeException(v4);
                                                                        }
                                                                        catch (MatchException v5) {
                                                                            try {
                                                                                throw new RuntimeException(v5);
                                                                            }
                                                                            catch (MatchException v6) {
                                                                                try {
                                                                                    throw new RuntimeException(v6);
                                                                                }
                                                                                catch (MatchException v7) {
                                                                                    throw new RuntimeException(v7);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    {
                                                                        if (!v2) break block68;
                                                                        v8 = new Object[1];
                                                                        v8[0] = var18_10;
                                                                        v9 = this.ad.e(v8);
                                                                    }
                                                                    if (v9) {
                                                                        var1_1.m = true;
                                                                    }
                                                                }
                                                                v2 = this.b();
                                                            }
                                                            try {
                                                                if (var20_11 != null) break block69;
                                                            }
                                                            catch (MatchException v10) {
                                                                try {
                                                                    throw new RuntimeException(v10);
                                                                }
                                                                catch (MatchException v11) {
                                                                    try {
                                                                        throw new RuntimeException(v11);
                                                                    }
                                                                    catch (MatchException v12) {
                                                                        try {
                                                                            throw new RuntimeException(v12);
                                                                        }
                                                                        catch (MatchException v13) {
                                                                            try {
                                                                                throw new RuntimeException(v13);
                                                                            }
                                                                            catch (MatchException v14) {
                                                                                try {
                                                                                    throw new RuntimeException(v14);
                                                                                }
                                                                                catch (MatchException v15) {
                                                                                    throw new RuntimeException(v15);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            {
                                                                if (!v2) break block70;
                                                                // pseudo: if (this.N != a3.Acquire) goto lbl103
                                                            }
                                                            // 1 sources

                                                            {
                                                                v16 = new Object[1];
                                                                v16[0] = var14_8;
                                                                if (!this.ad.d(v16)) {
                                                                    this.ai = false;
                                                                    return;
                                                                }
                                                            }
                                                        }
                                                        try {
                                                            v17 = new Object[1];
                                                            v17[0] = var6_4;
                                                            v2 = this.f(v17);
                                                        }
                                                        catch (MatchException v18) {
                                                            throw new RuntimeException(v18);
                                                        }
                                                    }
                                                    try {
                                                        if (!v2) break block71;
                                                    }
                                                    catch (MatchException v19) {
                                                        try {
                                                            throw new RuntimeException(v19);
                                                        }
                                                        catch (MatchException v20) {
                                                            try {
                                                                throw new RuntimeException(v20);
                                                            }
                                                            catch (MatchException v21) {
                                                                throw new RuntimeException(v21);
                                                            }
                                                        }
                                                    }
                                                    {
                                                        v22 = lM.l.player.isFallFlying();
                                                        if (var20_11 != null) break block72;
                                                        if (v22 == 0) break block71;
                                                    }
                                                    v23 = new Object[1];
                                                    v23[0] = var10_6;
                                                    v22 = (int)tb_.b(v23);
                                                }
                                                try {
                                                    if (var20_11 != null) break block73;
                                                    if (v22 == 0) break block74;
                                                }
                                                catch (MatchException v24) {
                                                    throw new RuntimeException(v24);
                                                }
                                            }
                                            this.ai = false;
                                            return;
                                        }
                                        v25 = new Object[1];
                                        v25[0] = var8_5;
                                        v22 = (int)tm_.b(v25);
                                    }
                                    try {
                                        if (var20_11 != null) break block75;
                                    }
                                    catch (MatchException v26) {
                                        try {
                                            throw new RuntimeException(v26);
                                        }
                                        catch (MatchException v27) {
                                            throw new RuntimeException(v27);
                                        }
                                    }
                                    {
                                        if (v22 == 0) break block76;
                                    }
                                    this.ai = false;
                                    return;
                                }
                                v22 = lM.l.player.tickCount - this.Z;
                            }
                            try {
                                if (var20_11 != null) break block77;
                            }
                            catch (MatchException v28) {
                                try {
                                    throw new RuntimeException(v28);
                                }
                                catch (MatchException v29) {
                                    throw new RuntimeException(v29);
                                }
                            }
                            {
                                if (v22 >= 6) break block78;
                                return;
                            }
                        }
                        try {
                            v30 = new Object[1];
                            v30[0] = var16_9;
                            v22 = (int)this.a(v30);
                        }
                        catch (MatchException v31) {
                            throw new RuntimeException(v31);
                        }
                    }
                    try {
                        if (v22 == 0) break block79;
                    }
                    catch (MatchException v32) {
                        try {
                            throw new RuntimeException(v32);
                        }
                        catch (MatchException v33) {
                            try {
                                throw new RuntimeException(v33);
                            }
                            catch (MatchException v34) {
                                throw new RuntimeException(v34);
                            }
                        }
                    }
                    {
                        v35 = this;
                        if (var20_11 != null) break block80;
                        if (v35.ai) break block81;
                    }
                    lM.a("ghost: rocket due");
                }
                v35 = this;
            }
            v35.ai = true;
            return;
        }
        v36 = new Object[1];
        v36[0] = var12_7;
        this.F(v36);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void F(Object[] objectArray) {
        int n;
        dN dN2;
        long l;
        long l10;
        long l11;
        long l12;
        block35: {
            long l13;
            long l14;
            block34: {
                long l15;
                block33: {
                    l12 = (Long)objectArray[0];
                    long l16 = l12 = bb ^ l12;
                    l15 = l16 ^ 0x5A3E53A6E1F3L;
                    l11 = l16 ^ 0x75B5D34D2CEDL;
                    l14 = l16 ^ 0x7B91E9CC431DL;
                    l10 = l16 ^ 0x3D8BAAF39301L;
                    l13 = l16 ^ 0x717F96898744L;
                    l = l16 ^ 0x39D8811745EFL;
                    CallSite callSite = StringDecryptor.a("r", (long)7690955699326052223L, (long)l12);
                    try {
                        if (lM.l.player.getMainHandItem().getItem() != Items.FIREWORK_ROCKET) break block33;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    lM.l.gameMode.useItem(lM.l.player, InteractionHand.MAIN_HAND);
                    lM.l.player.swing(InteractionHand.MAIN_HAND);
                    this.Z = lM.l.player.tickCount;
                    return;
                }
                if (lM.l.player.getOffhandItem().getItem() == Items.FIREWORK_ROCKET) {
                    lM.l.gameMode.useItem(lM.l.player, InteractionHand.OFF_HAND);
                    lM.l.player.swing(InteractionHand.OFF_HAND);
                    this.Z = lM.l.player.tickCount;
                    return;
                }
                try {
                    if (this.H.a().booleanValue()) break block34;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l15;
                if (tb_.a(objectArray2)) {
                    return;
                }
            }
            dN2 = (dN)this.z.a();
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = l14;
            objectArray3[1] = dN2;
            objectArray3[0] = itemStack -> {
                boolean bl;
                long l = bb ^ 0x7ADFCB72135AL;
                try {
                    bl = itemStack.getItem() == Items.FIREWORK_ROCKET;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                return bl;
            };
            n = tr_.b(objectArray3);
            try {
                if (n != -1) break block35;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = "No fireworks";
            objectArray4[0] = l13;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)7532297747085978739L, (long)l12);
            return;
        }
        Object[] objectArray5 = new Object[5];
        objectArray5[4] = n;
        objectArray5[3] = l10;
        objectArray5[2] = dN2;
        objectArray5[1] = 48;
        objectArray5[0] = this;
        if (!tB.f(objectArray5)) {
            StringDecryptor.a("r", "fireRocket: swap failed", (long)7547707302904965219L, (long)l12);
            return;
        }
        if (dN2 == dN.Normal) {
            lM.l.gameMode.useItem(lM.l.player, InteractionHand.MAIN_HAND);
        } else {
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = l11;
            objectArray6[0] = InteractionHand.MAIN_HAND;
            uf_.a(objectArray6);
        }
        lM.l.player.swing(InteractionHand.MAIN_HAND);
        try {
            this.Z = lM.l.player.tickCount;
            if (dN2 == dN.Normal) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = l;
        objectArray7[0] = this;
        tB.i(objectArray7);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=45)
    public void a(gH var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object[] v11 = new Object[0];
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object[] v18 = new Object[0];
        Object v19 = null;
        Object v2 = null;
        Object[] v20 = new Object[0];
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object[] v26 = new Object[0];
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
        Object[] v36 = new Object[0];
        Object[] v37 = new Object[0];
        Object[] v38 = new Object[0];
        Object v39 = null;
        Object[] v4 = new Object[0];
        Object v40 = null;
        Object[] v41 = new Object[0];
        Object[] v42 = new Object[0];
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        long var20_11 = 0L;
        long var22_12 = 0L;
        long var24_13 = 0L;
        long var26_14 = 0L;
        Object var28_15 = null;
        Object var29_16 = null;
        long var2_2 = 0L;
        Object var30_17 = null;
        Object var31_18 = null;
        Object var32_19 = null;
        Object var33_20 = null;
        Object var34_21 = null;
        Object var35_22 = null;
        Object var36_23 = null;
        Object var37_24 = null;
        Object var38_25 = null;
        Object var39_26 = null;
        Object var40_27 = null;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block74: {
            block73: {
                block72: {
                    block71: {
                        block69: {
                            block70: {
                                block67: {
                                    block68: {
                                        block66: {
                                            block65: {
                                                block64: {
                                                    block62: {
                                                        block63: {
                                                            block61: {
                                                                v0 = var2_2 = lM.bb ^ 97848203249407L;
                                                                var4_3 = v0 ^ 28732398544218L;
                                                                var6_4 = v0 ^ 17264165518562L;
                                                                var8_5 = v0 ^ 39212166690410L;
                                                                var10_6 = v0 ^ 116331887836380L;
                                                                var12_7 = v0 ^ 97060611396754L;
                                                                var14_8 = v0 ^ 102607230409112L;
                                                                var16_9 = v0 ^ 85448594558930L;
                                                                var18_10 = v0 ^ 128423043010671L;
                                                                var20_11 = v0 ^ 6294973730096L;
                                                                var22_12 = v0 ^ 61377275431023L;
                                                                var24_13 = v0 ^ 22757206753495L;
                                                                var26_14 = v0 ^ 101247489622652L;
                                                                var28_15 = a3.b();
                                                                try {
                                                                    v1 = new Object[1];
                                                                    v1[0] = var4_3;
                                                                    v2 = r1.a(v1);
                                                                    if (var28_15 != null) break block61;
                                                                    if (!v2) {
                                                                        return;
                                                                    }
                                                                }
                                                                catch (MatchException v3) {
                                                                    throw new RuntimeException(v3);
                                                                }
                                                                v4 = new Object[1];
                                                                v4[0] = var20_11;
                                                                v2 = this.a(v4);
                                                            }
                                                            try {
                                                                if (var28_15 != null) break block62;
                                                            }
                                                            catch (MatchException v5) {
                                                                try {
                                                                    throw new RuntimeException(v5);
                                                                }
                                                                catch (MatchException v6) {
                                                                    try {
                                                                        throw new RuntimeException(v6);
                                                                    }
                                                                    catch (MatchException v7) {
                                                                        try {
                                                                            throw new RuntimeException(v7);
                                                                        }
                                                                        catch (MatchException v8) {
                                                                            throw new RuntimeException(v8);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            {
                                                                if (!v2) break block63;
                                                                if (var1_1.b != a__.Vanilla) return;
                                                            }
                                                            try {
                                                                if (var1_1.f(new Object[0]) != false) return;
                                                                v9 = new Object[2];
                                                                v9[1] = var1_1;
                                                                v9[0] = var22_12;
                                                                this.H(v9);
                                                                return;
                                                            }
                                                            catch (MatchException v10) {
                                                                throw new RuntimeException(v10);
                                                            }
                                                        }
                                                        v11 = new Object[3];
                                                        v11[2] = true;
                                                        v11[1] = a__.Sequential;
                                                        v11[0] = var8_5;
                                                        v2 = var1_1.b(v11);
                                                    }
                                                    if (v2) {
                                                        return;
                                                    }
                                                    try {
                                                        v12 = this;
                                                        if (var28_15 != null) break block64;
                                                    }
                                                    catch (MatchException v13) {
                                                        try {
                                                            throw new RuntimeException(v13);
                                                        }
                                                        catch (MatchException v14) {
                                                            throw new RuntimeException(v14);
                                                        }
                                                    }
                                                    {
                                                        if (v12.N != a3.Attack) return;
                                                    }
                                                    v12 = this;
                                                }
                                                try {
                                                    v15 = v12.Q;
                                                    if (var28_15 != null) break block65;
                                                }
                                                catch (MatchException v16) {
                                                    try {
                                                        throw new RuntimeException(v16);
                                                    }
                                                    catch (MatchException v17) {
                                                        throw new RuntimeException(v17);
                                                    }
                                                }
                                                {
                                                    if (v15 > 0) return;
                                                }
                                                v18 = new Object[2];
                                                v18[1] = var10_6;
                                                v18[0] = this.O;
                                                v15 = (int)lM.i(v18);
                                            }
                                            try {
                                                if (var28_15 != null) break block66;
                                                if (v15 == 0) {
                                                    return;
                                                }
                                            }
                                            catch (MatchException v19) {
                                                throw new RuntimeException(v19);
                                            }
                                            v20 = new Object[1];
                                            v20[0] = var6_4;
                                            v15 = this.c(v20);
                                        }
                                        var29_16 = v15;
                                        var30_17 = lM.l.player.getMainHandItem().getItem() instanceof MaceItem;
                                        try {
                                            v21 = var29_16;
                                            if (var28_15 != null) break block67;
                                        }
                                        catch (MatchException v22) {
                                            try {
                                                throw new RuntimeException(v22);
                                            }
                                            catch (MatchException v23) {
                                                try {
                                                    throw new RuntimeException(v23);
                                                }
                                                catch (MatchException v24) {
                                                    try {
                                                        throw new RuntimeException(v24);
                                                    }
                                                    catch (MatchException v25) {
                                                        throw new RuntimeException(v25);
                                                    }
                                                }
                                            }
                                        }
                                        {
                                            if (v21 != -1) break block68;
                                            // pseudo: if (var30_17 != 0) goto lbl175
                                        }
                                        // 1 sources

                                        {
                                            v26 = new Object[2];
                                            v26[1] = "No mace";
                                            v26[0] = var24_13;
                                            this.e(v26);
                                            return;
                                        }
                                    }
                                    v21 = var30_17;
                                }
                                try {
                                    v27 = v21 != 0 ? lM.l.player.getMainHandItem() : lM.l.player.getInventory().getItem(var29_16);
                                }
                                catch (MatchException v28) {
                                    throw new RuntimeException(v28);
                                }
                                var31_18 = v27;
                                try {
                                    v29 = lM.l.player.getAttackRangeWith(var31_18).isInRange((LivingEntity)lM.l.player, this.O.getBoundingBox(), 0.0);
                                    if (var28_15 != null) break block69;
                                }
                                catch (MatchException v30) {
                                    try {
                                        throw new RuntimeException(v30);
                                    }
                                    catch (MatchException v31) {
                                        throw new RuntimeException(v31);
                                    }
                                }
                                {
                                    if (v29 != 0) break block70;
                                }
                                lM.a("Attack: out of reach, waiting");
                                return;
                            }
                            v29 = var29_16;
                        }
                        try {
                            if (var28_15 != null) break block71;
                        }
                        catch (MatchException v32) {
                            try {
                                throw new RuntimeException(v32);
                            }
                            catch (MatchException v33) {
                                throw new RuntimeException(v33);
                            }
                        }
                        {
                            if (v29 == -1) break block72;
                        }
                        v34 = new Object[5];
                        v34[4] = var29_16;
                        v34[3] = var12_7;
                        v34[2] = (dN)this.z.a();
                        v34[1] = 48;
                        v34[0] = this;
                        v29 = (int)tB.f(v34);
                    }
                    try {
                        if (var28_15 != null) break block73;
                        if (v29 == 0) break block72;
                    }
                    catch (MatchException v35) {
                        throw new RuntimeException(v35);
                    }
                    v29 = 1;
                    break block73;
                }
                v29 = 0;
            }
            var32_19 = v29;
            v36 = new Object[2];
            v36[1] = var14_8;
            v36[0] = lM.l.player.getItemBySlot(EquipmentSlot.CHEST);
            v37 = new Object[2];
            v37[1] = var16_9;
            v37[0] = lM.l.player.getY();
            v38 = new Object[2];
            v38[1] = var16_9;
            v38[0] = this.O.getY();
            var33_20 = lM.a(v38);
            var34_21 = lM.a(v37);
            var35_22 = lM.l.player.isFallFlying();
            var36_23 = lM.e(v36);
            var37_24 = var29_16;
            var38_25 = String.valueOf(this.z.a());
            var39_26 = var32_19;
            var40_27 = lM.l.player.fallDistance;
            try {
                lM.a("Attack: sending, fallDistance=" + var40_27 + " swapped=" + (boolean)var39_26 + " swapMode=" + var38_25 + " maceSlot=" + var37_24 + " chest=" + var36_23 + " gliding=" + var35_22 + " y=" + var34_21 + " targetY=" + var33_20);
                lM.l.player.connection.send(new ServerboundAttackPacket(this.O.getId()));
                lM.l.player.swing(InteractionHand.MAIN_HAND);
                if (var28_15 != null) return;
            }
            catch (MatchException v39) {
                try {
                    throw new RuntimeException(v39);
                }
                catch (MatchException v40) {
                    throw new RuntimeException(v40);
                }
            }
            {
                if (var32_19 == 0) break block74;
            }
            v41 = new Object[2];
            v41[1] = var26_14;
            v41[0] = this;
            tB.i(v41);
        }
        v42 = new Object[2];
        v42[1] = var18_10;
        v42[0] = "Strike sent";
        this.D(v42);
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(gE var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [39[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void G(Object[] objectArray) {
        boolean bl;
        String string;
        int n;
        long l;
        block19: {
            Object object;
            int n10;
            String string2;
            block22: {
                block20: {
                    boolean bl2;
                    long l10;
                    block21: {
                        block18: {
                            l = (Long)objectArray[0];
                            n = (Integer)objectArray[1];
                            string = (String)objectArray[2];
                            l10 = (l = bb ^ l) ^ 0x8F8DEDA9D6AL;
                            CallSite callSite = StringDecryptor.a("r", (long)4520206183440593790L, (long)l);
                            try {
                                if (lM.l.player.getInventory().getSelectedSlot() != n) break block18;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            bl2 = true;
                            break block21;
                        }
                        bl2 = false;
                    }
                    bl = bl2;
                    Object[] objectArray2 = new Object[4];
                    objectArray2[3] = n;
                    objectArray2[2] = l10;
                    objectArray2[1] = 48;
                    objectArray2[0] = this;
                    try {
                        if (ty_.a(objectArray2)) break block19;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    string2 = string;
                    n10 = n;
                    Module module = ty_.a(new Object[0]);
                    if (module != null) break block20;
                    object = "none";
                    break block22;
                }
                object = StringDecryptor.a("\u00fd", (Object)ty_.a(new Object[0]), (long)4457167566159212475L, (long)l);
            }
            int n11 = ty_.a(new Object[0]);
            Object object2 = object;
            int n12 = n10;
            String string3 = string2;
            StringDecryptor.a("r", "ghostSelect " + string3 + ": slot " + n12 + " refused, lock owner=" + (String)object2 + " priority=" + n11, (long)4377475935299828834L, (long)l);
            return;
        }
        if (bl) return;
        StringDecryptor.a("r", "ghostSelect " + string + ": pressed hotbar " + n, (long)4377475935299828834L, (long)l);
    }

    /*
     * Exception decompiling
     */
    private void H(Object[] var1_1) {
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void I(Object[] objectArray) {
        Object object;
        long l;
        long l10;
        long l11;
        long l12;
        gH gH2;
        block30: {
            long l13;
            block29: {
                gH2 = (gH)objectArray[0];
                l12 = (Long)objectArray[1];
                long l14 = l12 = bb ^ l12;
                l13 = l14 ^ 0x39639F893750L;
                long l15 = l14 ^ 0x55464FED3252L;
                l11 = l14 ^ 0x61D9F4B19716L;
                l10 = l14 ^ 0x713CE214815CL;
                l = l14 ^ 0x48473EE89EE1L;
                CallSite callSite = StringDecryptor.a("r", (long)-2042775836542833054L, (long)l12);
                int n = this.Q;
                if (callSite == null) {
                    block28: {
                        try {
                            if (n > 0) break block28;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = l15;
                        objectArray2[0] = this.O;
                        CallSite callSite2 = StringDecryptor.a("r", (Object)objectArray2, (long)-2122130215417235754L, (long)l12);
                        if (callSite2 != false) break block29;
                    }
                    n = this.Q;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l15;
                objectArray3[0] = this.O;
                StringDecryptor.a("r", "Attack: waiting, attackWait=" + n + " alive=" + (boolean)StringDecryptor.a("r", (Object)objectArray3, (long)-2122130215417235754L, (long)l12), (long)-2187748263757536898L, (long)l12);
                return;
            }
            if (!(lM.l.player.getMainHandItem().getItem() instanceof MaceItem)) {
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = l11;
                objectArray4[0] = lM.l.player.getMainHandItem();
                StringDecryptor.a("r", "Attack: mace not in hand, hand=" + (String)((Object)StringDecryptor.a("r", (Object)objectArray4, (long)-2052207681799255654L, (long)l12)), (long)-2187748263757536898L, (long)l12);
                return;
            }
            object = lM.l.hitResult;
            if (object instanceof EntityHitResult) {
                EntityHitResult entityHitResult = (EntityHitResult)object;
                try {
                    if (entityHitResult.getEntity() == this.O) break block30;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l13;
            objectArray5[0] = lM.l.hitResult;
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = l10;
            objectArray6[0] = lM.l.player.getEyePosition().distanceTo(this.O.getEyePosition());
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = l10;
            objectArray7[0] = lM.l.player.getY();
            Object[] objectArray8 = new Object[2];
            objectArray8[1] = l10;
            objectArray8[0] = this.O.getY();
            Object[] objectArray9 = new Object[2];
            objectArray9[1] = l10;
            objectArray9[0] = (double)lM.l.player.getYRot();
            Object[] objectArray10 = new Object[2];
            objectArray10[1] = l10;
            objectArray10[0] = (double)lM.l.player.getXRot();
            CallSite callSite = StringDecryptor.a("r", (Object)objectArray10, (long)-2144491082454124889L, (long)l12);
            CallSite callSite3 = StringDecryptor.a("r", (Object)objectArray9, (long)-2144491082454124889L, (long)l12);
            CallSite callSite4 = StringDecryptor.a("r", (Object)objectArray8, (long)-2144491082454124889L, (long)l12);
            CallSite callSite5 = StringDecryptor.a("r", (Object)objectArray7, (long)-2144491082454124889L, (long)l12);
            CallSite callSite6 = StringDecryptor.a("r", (Object)objectArray6, (long)-2144491082454124889L, (long)l12);
            boolean bl = lM.l.player.getAttackRangeWith(lM.l.player.getMainHandItem()).isInRange((LivingEntity)lM.l.player, this.O.getBoundingBox(), 0.0);
            String string = s_.b(objectArray5);
            StringDecryptor.a("r", "Attack: crosshair not on target, hit=" + string + " inRange=" + bl + " dist=" + (String)((Object)callSite6) + " y=" + (String)((Object)callSite5) + " targetY=" + (String)((Object)callSite4) + " body=" + (String)((Object)callSite3) + "/" + (String)((Object)callSite), (long)-2187748263757536898L, (long)l12);
            return;
        }
        object = (KeyBindingAccessor)((Object)lM.l.options.keyAttack);
        try {
            if (object.getClickCount() != 0) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = l11;
        objectArray11[0] = lM.l.player.getItemBySlot(EquipmentSlot.CHEST);
        Object[] objectArray12 = new Object[2];
        objectArray12[1] = l10;
        objectArray12[0] = lM.l.player.getY();
        Object[] objectArray13 = new Object[2];
        objectArray13[1] = l10;
        objectArray13[0] = this.O.getY();
        CallSite callSite = StringDecryptor.a("r", (Object)objectArray13, (long)-2144491082454124889L, (long)l12);
        CallSite callSite7 = StringDecryptor.a("r", (Object)objectArray12, (long)-2144491082454124889L, (long)l12);
        boolean bl = lM.l.player.isFallFlying();
        CallSite callSite8 = StringDecryptor.a("r", (Object)objectArray11, (long)-2052207681799255654L, (long)l12);
        double d = lM.l.player.fallDistance;
        StringDecryptor.a("r", "Attack: ghost click, fallDistance=" + d + " chest=" + (String)((Object)callSite8) + " gliding=" + bl + " y=" + (String)((Object)callSite7) + " targetY=" + (String)((Object)callSite), (long)-2187748263757536898L, (long)l12);
        object.setClickCount(1);
        gH2.a(new Object[0]);
        Object[] objectArray14 = new Object[2];
        objectArray14[1] = l;
        objectArray14[0] = "Strike sent";
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray14, (long)-2218119896039761036L, (long)l12);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void J(Object[] objectArray) {
        block41: {
            long l;
            block38: {
                LocalPlayer localPlayer;
                CallSite callSite;
                long l10;
                long l11;
                long l12;
                block42: {
                    CallSite callSite2;
                    block36: {
                        block37: {
                            Object object;
                            block39: {
                                long l13;
                                block40: {
                                    block35: {
                                        l12 = (Long)objectArray[0];
                                        long l14 = l12 = bb ^ l12;
                                        long l15 = l14 ^ 0x69E38014502CL;
                                        l = l14 ^ 0x467CC6401E43L;
                                        l13 = l14 ^ 0x3883D4504105L;
                                        l11 = l14 ^ 0x2245C114D669L;
                                        l10 = l14 ^ 0x767BE1D0B846L;
                                        long l16 = l14 ^ 0x1AC5D666CA41L;
                                        CallSite callSite3 = StringDecryptor.a("r", (long)-7467296409950841446L, (long)l12);
                                        Object[] objectArray2 = new Object[1];
                                        objectArray2[0] = l16;
                                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-7390905311691979243L, (long)l12);
                                        callSite = callSite3;
                                        object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-7301513071959821514L, (long)l12);
                                        if (callSite == null) {
                                            try {
                                                if (object == false) break block35;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            Object[] objectArray3 = new Object[1];
                                            objectArray3[0] = l15;
                                            object = r1.a(objectArray3);
                                        }
                                        if (l12 < 0L || callSite != null) break block39;
                                        if (object != false) break block40;
                                    }
                                    return;
                                }
                                if (l12 <= 0L) break block41;
                                Object[] objectArray4 = new Object[1];
                                objectArray4[0] = l13;
                                object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-7443643857551093631L, (long)l12);
                            }
                            if (object == false) break block38;
                            try {
                                localPlayer = lM.l.player;
                                callSite2 = callSite;
                                if (l12 <= 0L) break block36;
                                if (callSite2 != null) break block37;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (localPlayer.isFallFlying()) break block38;
                            localPlayer = lM.l.player;
                        }
                        if (l12 <= 0L) break block42;
                        callSite2 = callSite;
                    }
                    if (callSite2 == null) {
                        try {
                            if (localPlayer.getItemBySlot(EquipmentSlot.CHEST).getItem() != Items.ELYTRA) break block38;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        localPlayer = lM.l.player;
                    }
                }
                boolean bl = localPlayer.isInWater();
                if (callSite == null) {
                    try {
                        if (bl) break block38;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = lM.l.player.onClimbable();
                }
                if (!bl) {
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l10;
                    Object[] objectArray6 = new Object[2];
                    objectArray6[1] = (boolean)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-7376311187730605774L, (long)l12);
                    objectArray6[0] = l11;
                    this.aa.a(objectArray6);
                    return;
                }
            }
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l;
            this.aa.c(objectArray7);
        }
    }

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
    private boolean h(Object[] objectArray) {
        Object v62 = null;
        boolean bl;
        Object[] objectArray2;
        long l;
        LivingEntity livingEntity;
        block52: {
            long l10 = (Long)objectArray[0];
            livingEntity = (LivingEntity)objectArray[1];
            boolean bl2 = (Boolean)objectArray[2];
            long l11 = l10 = bb ^ l10;
            long l12 = l11 ^ 0x61B7D0DA9764L;
            long l13 = l11 ^ 0x322E0526A840L;
            l = l11 ^ 0x5ACC5C16DB1AL;
            objectArray2 = StringDecryptor.a("r", (long)8769912943456777328L, (long)l10);
            LivingEntity livingEntity2 = livingEntity;
            if (objectArray2 == null) {
                if (livingEntity2 == null) return false;
                livingEntity2 = livingEntity;
            }
            Object[] objectArray3 = objectArray2;
            if (l10 > 0L) {
                if (objectArray3 == null) {
                    try {
                        if (livingEntity2 == lM.l.player) return false;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    livingEntity2 = livingEntity;
                }
                Object[] objectArray4 = new Object[2];
                objectArray3 = objectArray4;
                objectArray4[1] = l13;
            }
            objectArray3[0] = livingEntity2;
            reference v62 = StringDecryptor.a("r", (Object)objectArray3, (long)8691607223771933892L, (long)l10);
            Object[] objectArray5 = objectArray2;
            if (l10 >= 0L) {
                if (objectArray5 == null) {
                    try {
                        if (v62 == false) {
                            return false;
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray6 = new Object[2];
                    objectArray6[1] = livingEntity;
                    objectArray6[0] = l12;
                    v62 = (reference)this.L.b(objectArray6);
                }
                objectArray5 = objectArray2;
            }
            if (l10 > 0L) {
                if (objectArray5 == null) {
                    try {
                        if (v62 == false) {
                            return false;
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    reference cfr_temp_0 = StringDecryptor.a("r", (Object)new Object[]{livingEntity}, (long)8827058509054969578L, (long)l10) - (double)this.D.a(new Object[0]).intValue();
                    v62 = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 > 0 ? 1 : -1);
                }
                objectArray5 = objectArray2;
            }
            if (l10 >= 0L) {
                if (objectArray5 == null) {
                    try {
                        if (v62 > 0) {
                            return false;
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    v62 = (reference)bl2;
                }
                objectArray5 = objectArray2;
            }
            if (l10 > 0L) {
                if (objectArray5 == null) {
                    try {
                        if (v62 == false) break block52;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    double d = livingEntity.getY() - (lM.l.player.getY() - 3.0);
                    v62 = (reference)(d == 0.0 ? 0 : (d > 0.0 ? 1 : -1));
                }
                objectArray5 = objectArray2;
            }
            if (objectArray5 != null) return (boolean)v62;
            if (v62 > 0) {
                v62 = (reference)false;
                return (boolean)v62;
            }
        }
        if (this.N != a3.Attack) {
            try {
                bl = livingEntity.isInWater();
                if (objectArray2 != null) return bl;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (bl) {
                return false;
            }
        }
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = livingEntity;
        objectArray7[0] = l;
        bl = va_.a(objectArray7);
        return bl;
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean i(Object[] objectArray) {
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        long l = (Long)objectArray[1];
        l = bb ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)4488349296595448717L, (long)l);
        LivingEntity livingEntity2 = livingEntity;
        if (callSite == null) {
            if (livingEntity2 == null) return 0 != 0;
            livingEntity2 = livingEntity;
        }
        int n = livingEntity2.isRemoved();
        CallSite callSite2 = callSite;
        if (l >= 0L) {
            if (callSite2 == null) {
                try {
                    if (n != 0) return 0 != 0;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                n = livingEntity.isDeadOrDying();
            }
            callSite2 = callSite;
        }
        if (l >= 0L) {
            if (callSite2 == null) {
                try {
                    if (n != 0) return 0 != 0;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                float f = livingEntity.getHealth() + livingEntity.getAbsorptionAmount() - 0.0f;
                n = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
            }
            callSite2 = callSite;
        }
        if (callSite2 != null) return n != 0;
        if (n <= 0) return 0 != 0;
        return 1 != 0;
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
    private void K(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = bb ^ l) ^ 0x5230D5FA7FA4L;
        CallSite callSite = StringDecryptor.a("r", (long)-3548578362342718716L, (long)l);
        boolean bl = lg_.x.M.a();
        if (callSite == null) {
            try {
                if (!bl) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            bl = ts_.a(objectArray2);
        }
        if (bl) return;
        lM.l.player.connection.send(new ServerboundContainerClosePacket(0));
    }

    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void L(Object[] objectArray) {
        ItemStack itemStack;
        int n;
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = bb ^ l) ^ 0x18DCAA47A624L;
        CallSite callSite = StringDecryptor.a("r", (long)-3272741206011224240L, (long)l);
        if (!M) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>" + string + "]");
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = lM.l.player.getItemBySlot(EquipmentSlot.CHEST);
        stringBuilder.append("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>").append((String)((Object)StringDecryptor.a("r", (Object)objectArray2, (long)-3263017385657812824L, (long)l)));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l10;
        objectArray3[0] = lM.l.player.getItemBySlot(EquipmentSlot.HEAD);
        stringBuilder.append("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>").append((String)((Object)StringDecryptor.a("r", (Object)objectArray3, (long)-3263017385657812824L, (long)l)));
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l10;
        objectArray4[0] = lM.l.player.getItemBySlot(EquipmentSlot.LEGS);
        stringBuilder.append("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>").append((String)((Object)StringDecryptor.a("r", (Object)objectArray4, (long)-3263017385657812824L, (long)l)));
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l10;
        objectArray5[0] = lM.l.player.getItemBySlot(EquipmentSlot.FEET);
        stringBuilder.append("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>").append((String)((Object)StringDecryptor.a("r", (Object)objectArray5, (long)-3263017385657812824L, (long)l)));
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l10;
        objectArray6[0] = lM.l.player.getOffhandItem();
        stringBuilder.append("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>").append((String)((Object)StringDecryptor.a("r", (Object)objectArray6, (long)-3263017385657812824L, (long)l)));
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = l10;
        objectArray7[0] = lM.l.player.containerMenu.getCarried();
        stringBuilder.append("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>").append((String)((Object)StringDecryptor.a("r", (Object)objectArray7, (long)-3263017385657812824L, (long)l)));
        stringBuilder.append("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>").append(lM.l.player.getInventory().getSelectedSlot());
        stringBuilder.append("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>").append(lM.l.player.getInventory().getContainerSize());
        stringBuilder.append("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>").append(lM.l.player.containerMenu.getClass().getSimpleName());
        stringBuilder.append("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>").append(lM.l.player.containerMenu.getStateId());
        for (n = 0; n < lM.l.player.getInventory().getContainerSize(); ++n) {
            itemStack = lM.l.player.getInventory().getItem(n);
            if (itemStack.isEmpty() && l > 0L) continue;
            Object[] objectArray8 = new Object[2];
            objectArray8[1] = l10;
            objectArray8[0] = itemStack;
            stringBuilder.append("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>").append(n).append("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>").append((String)((Object)StringDecryptor.a("r", (Object)objectArray8, (long)-3263017385657812824L, (long)l)));
        }
        StringDecryptor.a("r", stringBuilder.toString(), (long)-3417678449614581684L, (long)l);
        if (l >= 0L) {
            n = 0;
        }
        while (true) {
            block14: {
                boolean bl;
                CallSite callSite2;
                block15: {
                    block13: {
                        if (n >= lM.l.player.getInventory().getContainerSize()) {
                            return;
                        }
                        itemStack = lM.l.player.getInventory().getItem(n);
                        if (l > 0L && itemStack.getItem() != Items.ELYTRA) break block14;
                        Object[] objectArray9 = new Object[2];
                        objectArray9[1] = l10;
                        objectArray9[0] = itemStack;
                        callSite2 = StringDecryptor.a("r", (Object)objectArray9, (long)-3263017385657812824L, (long)l);
                        try {
                            if (itemStack.getDamageValue() >= itemStack.getMaxDamage() - 0) break block13;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        bl = true;
                        break block15;
                    }
                    bl = false;
                }
                boolean bl2 = itemStack.nextDamageWillBreak();
                boolean bl3 = bl;
                CallSite callSite3 = callSite2;
                int n10 = n;
                StringDecryptor.a("r", "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>" + n10 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>" + (String)((Object)callSite3) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>" + bl3 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>" + bl2, (long)-3417678449614581684L, (long)l);
            }
            ++n;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fV var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object[] v14 = new Object[0];
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object[] v18 = new Object[0];
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v3 = null;
        Object[] v4 = new Object[0];
        Object v5 = null;
        Object[] v6 = new Object[0];
        Object v7 = null;
        Object[] v8 = new Object[0];
        Object v9 = null;
        Object var10_13 = null;
        Object var11_23 = null;
        Object var12_24 = null;
        Object var13_6 = null;
        Object var14_19 = null;
        Object var14_20 = null;
        Object var15_21 = null;
        Object var15_22 = null;
        Object var16_8 = null;
        Object var17_9 = null;
        Object var18_10 = null;
        Object var19_11 = null;
        Object var20_12 = null;
        Object var21_14 = null;
        Object var22_15 = null;
        Object var23_16 = null;
        Object var24_17 = null;
        Object var25_18 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        Object var9_7 = null;
        block35: {
            block33: {
                block32: {
                    v0 = var2_2 = lM.bb ^ 23059229649799L;
                    var4_3 = v0 ^ 94726078072866L;
                    var6_4 = v0 ^ 19056531977440L;
                    var8_5 = a3.b();
                    try {
                        v1 = lM.M;
                    }
                    catch (MatchException v2) {
                        try {
                            throw new RuntimeException(v2);
                        }
                        catch (MatchException v3) {
                            throw new RuntimeException(v3);
                        }
                    }
                    {
                        if (v1 == false) return;
                    }
                    v4 = new Object[1];
                    v4[0] = var4_3;
                    if (!r1.a(v4)) {
                        return;
                    }
                    var13_6 = var1_1.c;
                    try {
                        if (!(var13_6 instanceof ClientboundContainerSetSlotPacket)) break block32;
                    }
                    catch (MatchException v5) {
                        throw new RuntimeException(v5);
                    }
                    var9_7 = (ClientboundContainerSetSlotPacket)var13_6;
                    v6 = new Object[2];
                    v6[1] = var6_4;
                    v6[0] = var9_7.getItem();
                    var16_8 = String.valueOf((Object)this.N);
                    var17_9 = lM.e(v6);
                    var18_10 = var9_7.getSlot();
                    var19_11 = var9_7.getStateId();
                    var20_12 = var9_7.getContainerId();
                    lM.a("RECV SetSlot container=" + var20_12 + " stateId=" + var19_11 + " slot=" + var18_10 + " item=" + var17_9 + " phase=" + var16_8);
                    return;
                }
                var13_6 = var1_1.c;
                try {
                    if (!(var13_6 instanceof ClientboundContainerSetContentPacket)) break block33;
                }
                catch (MatchException v7) {
                    throw new RuntimeException(v7);
                }
                var10_13 = (ClientboundContainerSetContentPacket)var13_6;
                v8 = new Object[2];
                v8[1] = var6_4;
                v8[0] = var10_13.carriedItem();
                var21_14 = String.valueOf((Object)this.N);
                var22_15 = var10_13.items().size();
                var23_16 = lM.e(v8);
                var24_17 = var10_13.stateId();
                var25_18 = var10_13.containerId();
                var13_6 = new StringBuilder("RECV SetContent container=" + var25_18 + " stateId=" + var24_17 + " carried=" + var23_16 + " items=" + var22_15 + " phase=" + var21_14);
                var14_19 = 0;
                while (true) {
                    block34: {
                        if (var14_19 >= var10_13.items().size()) {
                            lM.a(var13_6.toString());
                            return;
                        }
                        var15_21 = var10_13.items().get(var14_19);
                        try {
                            try {
                                v9 = var15_21.getItem();
                            }
                            catch (MatchException v10) {
                                throw new RuntimeException(v10);
                            }
                        }
                        catch (MatchException v11) {
                            try {
                                throw new RuntimeException(v11);
                            }
                            catch (MatchException v12) {
                                throw new RuntimeException(v12);
                            }
                        }
                        {
                            if (v9 == Items.ELYTRA) { /* pseudo: GOTO lbl120 */ }
                        }
                        v13 = var15_21.getItem();
                        try {
                            if (!(v13 instanceof MaceItem)) break block34;
lbl120:
                            // 2 sources

                            v14 = new Object[2];
                            v14[1] = var6_4;
                            v14[0] = var15_21;
                            var13_6.append(" [").append(var14_19).append("]=").append(lM.e(v14));
                        }
                        catch (MatchException v15) {
                            throw new RuntimeException(v15);
                        }
                    }
                    ++var14_19;
                }
            }
            var13_6 = var1_1.c;
            try {
                if (!(var13_6 instanceof ClientboundSetEquipmentPacket)) break block35;
            }
            catch (MatchException v16) {
                throw new RuntimeException(v16);
            }
            var11_23 = (ClientboundSetEquipmentPacket)var13_6;
            try {
                if (var11_23.getEntity() != lM.l.player.getId()) break block35;
            }
            catch (MatchException v17) {
                throw new RuntimeException(v17);
            }
            var13_6 = new StringBuilder("RECV SetEquipment self phase=" + String.valueOf((Object)this.N));
            var14_20 = var11_23.getSlots().iterator();
            while (true) {
                if (!var14_20.hasNext()) {
                    lM.a(var13_6.toString());
                    return;
                }
                var15_22 = var14_20.next();
                try {
                    v18 = new Object[2];
                    v18[1] = var6_4;
                    v18[0] = var15_22.getSecond();
                    var13_6.append(" ").append(var15_22.getFirst()).append("=").append(lM.e(v18));
                }
                catch (MatchException v19) {
                    throw new RuntimeException(v19);
                }
            }
        }
        var13_6 = var1_1.c;
        try {
            v20 = var13_6 instanceof ClientboundSetHeldSlotPacket;
        }
        catch (MatchException v21) {
            throw new RuntimeException(v21);
        }
        if (v20 == false) return;
        var12_24 = (ClientboundSetHeldSlotPacket)var13_6;
        lM.a("RECV SetHeldSlot slot=" + var12_24.slot() + " phase=" + String.valueOf((Object)this.N));
    }

    private static /* synthetic */ boolean lambda$onHandleInput$0(ItemStack itemStack) {
        boolean bl;
        long l = bb ^ 0x3341D047B42BL;
        try {
            bl = itemStack.getItem() == Items.FIREWORK_ROCKET;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    static {
        bb = 33615761371069L;
        fb = new HashMap(13);
        x = new lM();
        M = false;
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

