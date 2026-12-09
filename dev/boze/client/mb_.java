/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.bv_;
import dev.boze.client.bw_;
import dev.boze.client.bx_;
import dev.boze.client.bz_;
import dev.boze.client.dR;
import dev.boze.client.dv_;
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
import dev.boze.client.hc_;
import dev.boze.client.kd_;
import dev.boze.client.mh_;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.mixin.MinecraftClientAccessor;
import dev.boze.client.o1;
import dev.boze.client.o4;
import dev.boze.client.oY;
import dev.boze.client.oZ;
import dev.boze.client.r1;
import dev.boze.client.rv_;
import dev.boze.client.s_;
import dev.boze.client.t6;
import dev.boze.client.tn_;
import dev.boze.client.tp_;
import dev.boze.client.tr_;
import dev.boze.client.ty_;
import dev.boze.client.uX;
import dev.boze.client.un_;
import dev.boze.client.uq_;
import dev.boze.client.va_;
import dev.boze.client.vo_;
import dev.boze.client.vp_;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;
import java.util.function.Supplier;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Mth;
import net.minecraft.util.Unit;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class mb_
extends Module
implements o1 {
    public static final mb_ x;
    public static boolean y;
    private final ModeOption z;
    private final rv_ A;
    private final ModeOption B;
    private final DoubleOption C;
    private final BooleanOption D;
    private final DoubleOption E;
    private final BooleanOption F;
    private final DoubleOption G;
    private final BooleanOption H;
    private final DoubleOption I;
    private final BooleanOption J;
    private final BooleanOption K;
    private final DoubleOption L;
    private final BooleanOption M;
    private final uX N;
    private final ha_ O;
    private final o4 P;
    private final oY Q;
    private final oZ R;
    private bx_ S;
    private LivingEntity T;
    private Vec3 U;
    private boolean V;
    private int W;
    private int X;
    private int Y;
    private String Z;
    private int aa;
    private int ab;
    private int ac;
    private int ad;
    private bv_ ae;
    private boolean af;
    private int ag;
    private int ah;
    private final tn_ ai;
    private int aj;
    private int ak;
    private static final long bb;
    private static final Map fb;

    private mb_() {
        long l;
        long l10 = l = bb ^ 0x78A6F45787A4L;
        long l11 = l10 ^ 0x2813666A3850L;
        long l12 = l10 ^ 0x164C3DE6CF24L;
        super("AutoMace", "Gets above a target with a wind charge or a pearl and smashes them with a mace", ModuleCategory.Legit, l12);
        this.z = new ModeOption("Rotate", g__.Normal, "Ghost rotation mode\n - Normal: Rotate normally\n - Mouse: Rotate like AimAssist, using mouse\n");
        this.A = new rv_("AimSpeed", new double[]{4.0, 6.0}, 0.1, 10.0, 0.1, "Aim speed\nA faster aim allows closer catches\n");
        this.B = new ModeOption("Mode", bw_.Wind, "How to get above the target\n - Wind: charge yourself up from your own feet\n - Pearl: catch a pearl above the target and land on them\n");
        this.C = new DoubleOption("Radius", 2.5, 0.5, 6.0, 0.1, "How close the target has to be horizontally before the charge goes out\nThe launch is vertical, so this is what decides whether you come down on them\n", () -> {
            boolean bl;
            long l = bb ^ 0x2B23FF3710DCL;
            try {
                bl = this.B.a() == bw_.Wind;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.D = new BooleanOption("Jump", false, "Jump before throwing wind charge", () -> {
            boolean bl;
            long l = bb ^ 0x4833E65DC27FL;
            try {
                bl = this.B.a() == bw_.Wind;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        this.E = new DoubleOption("GoalHeight", 12.0, 1.0, o4.a(objectArray), 0.5, "Height above the target to aim the catch for\nThe closest catch to it is taken\n", () -> {
            boolean bl;
            long l = bb ^ 0x43161B33A8F3L;
            try {
                bl = this.B.a() == bw_.Pearl;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.F = new BooleanOption("Extrapolate", false, "Extrapolate the pearl arc from the throw, on our own clock\nOff flies the arc the server's own pearl entity reports instead\nWorth toggling if catches keep missing, especially on high ping\nThe server's version arrives delayed due to ping\n", () -> {
            boolean bl;
            long l = bb ^ 0x43B0480D468AL;
            try {
                bl = this.B.a() == bw_.Pearl;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.G = new DoubleOption("MinFall", 2.0, 1.6, 20.0, 0.1, "Fall distance to wait for before the smash\nThe smash itself needs 1.5, a higher fall yields greater damage\n");
        this.H = new BooleanOption("Elytra", false, "Glide down to the target after the catch instead of falling at where they were\nHotbar only: the elytra and a chestplate both have to be in the hotbar, since both\nswaps are a hotbar key and a right click\n", () -> {
            boolean bl;
            long l = bb ^ 0x7AAAC954C4F1L;
            try {
                bl = this.B.a() == bw_.Pearl;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.I = new DoubleOption("SwapHeight", 10.0, 1.5, 24.0, 0.5, "Height above the target to end the glide at\nThe drop from here is what affects smash damage, a glide can't smash at all\n", () -> {
            mb_ mb_2;
            long l = bb ^ 0x718A45AF6C10L;
            String string = bw_.b();
            try {
                mb_2 = this;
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
                if (mb_2.B.a() != bw_.Pearl) return false;
            }
            try {
                if (this.H.a() == false) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.J = new BooleanOption("Axe", false, "Break a blocking shield with an axe before the smash\nOnly swings when they are actually blocking and the shield is turned far enough toward\nus to stop the hit, so a lowered or turned-away shield is smashed straight through\nHotbar only: the axe is taken with a hotbar key, the same way the mace is\nThe hit costs the attack cooldown, which is the weapon damage and the critical, never\nthe smash bonus\n");
        this.K = new BooleanOption("OnlyOnce", false, "Disable after one smash");
        this.L = new DoubleOption("TargetRange", 24.0, 2.0, 64.0, 1.0, "How far away a target may be");
        this.M = new BooleanOption("Prediction", true, "Aim at where the target is going instead of where it stands\nWind: the charge waits until they are predicted to be inside Radius when you land\nPearl: the catch is planned over where they are predicted to be\n");
        this.N = new uX();
        this.O = new ha_(this.A::a, this.z::a);
        this.P = new o4(this);
        this.Q = new oY();
        this.R = new oZ(this::a);
        this.S = bx_.Acquire;
        this.ab = -1;
        this.ac = -1;
        this.ad = -1;
        this.ae = bv_.None;
        this.ag = -1;
        this.ah = -1;
        this.ai = new tn_();
    }

    @Override
    public Module a(Object[] objectArray) {
        return this;
    }

    // removed duplicate method

    // removed duplicate method

    @Override
    public Vec3 b(Object[] objectArray) {
        return this.U;
    }

    // removed duplicate method

    @Override
    public boolean g(Object[] objectArray) {
        return this.F.a();
    }

    // removed duplicate method

    @Override
    public boolean i(Object[] objectArray) {
        return y;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x6D2971CD4052L;
        long l12 = l10 ^ 0x6F62312ABAC6L;
        long l13 = l10 ^ 0x592FC078C71AL;
        CallSite callSite = StringDecryptor.a("r", (long)2092431791203128358L, (long)l);
        mb_ mb_2 = this;
        if (callSite != null) {
            block6: {
                try {
                    if (mb_2.ae != bv_.Equip) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l12;
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = l13;
                objectArray3[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.e>";
                objectArray3[0] = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)2295431346171235099L, (long)l);
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)2047938650980324825L, (long)l);
                return;
            }
            mb_2 = this;
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l11;
        StringDecryptor.a("\u00fd", (Object)mb_2, (Object)objectArray4, (long)2242446014925105304L, (long)l);
    }

    @Override
    public void f(Object[] objectArray) {
        gH gH2 = (gH)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l ^ 0x6FD9CB5A7A3AL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = gH2;
        objectArray2[0] = l10;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5362929487179469614L, (long)l);
    }

    @Override
    public boolean j(Object[] objectArray) {
        long l = (Long)objectArray[0];
        boolean bl = this.ae == bv_.Equip;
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
        CallSite callSite = StringDecryptor.a("r", (long)6501216336195343127L, (long)l);
        bv_ bv_2 = this.ae;
        bv_ bv_3 = bv_.Equip;
        if (l > 0L && callSite != null) {
            try {
                if (bv_2 == bv_3) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bv_2 = this.ae;
            bv_3 = bv_.Takeoff;
        }
        if (bv_2 == bv_3) return true;
        return false;
    }

    @Override
    public void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x60194D1F9ECDL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-4023653297779066810L, (long)l);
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        long l;
        long l10;
        block10: {
            block9: {
                mb_ mb_2;
                long l11;
                long l12 = l11 = bb ^ 0x6DACBE7A88CCL;
                long l13 = l12 ^ 0x2B721F998E3FL;
                long l14 = l12 ^ 0x658709418F24L;
                long l15 = l12 ^ 0x3120C3964667L;
                l10 = l12 ^ 0x65DB81FF0AB3L;
                l = l12 ^ 0x558FB3E129B7L;
                long l16 = l12 ^ 0x3AEB0519C26BL;
                Object[] objectArray = new Object[1];
                objectArray[0] = l16;
                this.D(objectArray);
                String string = bw_.b();
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l15;
                this.R.b(objectArray2);
                String string2 = string;
                try {
                    mb_2 = this;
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
                                throw new RuntimeException(matchException4);
                            }
                        }
                    }
                }
                {
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l13;
                    if (!mb_2.P.b(objectArray3)) break block9;
                }
                Object[] objectArray4 = new Object[2];
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l14;
                objectArray4[0] = this.P.a(objectArray5);
                objectArray4[1] = this.P.a(new Object[0]);
                this.a("disabled while the catch run was in %s on its tick %d", objectArray4);
                break block10;
            }
            this.a("disabled in phase %s", new Object[]{this.S});
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        this.P.b(objectArray);
        this.O.b(new Object[0]);
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l10;
        objectArray6[0] = this;
        ty_.a(objectArray6);
        this.S = bx_.Acquire;
        this.T = null;
        this.U = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean v(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = bb ^ l;
        long l11 = l10 ^ 0x6763C755F1E7L;
        long l12 = l10 ^ 0x2C308FBD311FL;
        CallSite callSite = StringDecryptor.a("r", (long)-4639965842410817868L, (long)l);
        mb_ mb_2 = this;
        if (callSite != null) {
            try {
                if (StringDecryptor.a("\u00fd", (Object)mb_2, (Object)new Object[0], (long)-4615396375557466513L, (long)l) == false) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            mb_2 = this;
        }
        if (l >= 0L && callSite != null) {
            try {
                if (mb_2.S != bx_.Strike) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            mb_2 = this;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l11;
        objectArray2[0] = this.T;
        Object object = StringDecryptor.a("\u00fd", (Object)mb_2, (Object)objectArray2, (long)-5000218163863022935L, (long)l);
        CallSite callSite2 = callSite;
        if (l >= 0L) {
            if (callSite2 != null) {
                try {
                    if (object == false) return false;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = mb_.l.player.onGround();
            }
            callSite2 = callSite;
        }
        if (l > 0L) {
            if (callSite2 != null) {
                try {
                    if (object != false) return false;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                double d = mb_.l.player.getY() - this.T.getY();
                object = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
            }
            callSite2 = callSite;
        }
        if (l >= 0L) {
            if (callSite2 != null) {
                try {
                    if (object <= 0) return false;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l12;
                object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-4613254071547368752L, (long)l);
            }
            callSite2 = callSite;
        }
        if (callSite2 == null) return (boolean)object;
        try {
            if (object != -1) return 1 != 0;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        object = mb_.l.player.getMainHandItem().getItem() instanceof MaceItem;
        if (callSite == null) return (boolean)object;
        if (object == 0) return false;
        return 1 != 0;
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(gr_ var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [18[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
    @EventHandler
    public void a(fV fV2) {
        block5: {
            o4 o42;
            long l;
            long l10 = l = bb ^ 0xD6B178DD80AL;
            long l11 = l10 ^ 0x4BB5B66EDEF9L;
            long l12 = l10 ^ 0x1358CF4985FEL;
            long l13 = l10 ^ 0x55B306CBF65BL;
            String string = bw_.b();
            Object[] objectArray = new Object[2];
            objectArray[1] = l12;
            objectArray[0] = fV2.c;
            this.R.e(objectArray);
            String string2 = string;
            try {
                o42 = this.P;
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
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l11;
                if (!o42.b(objectArray2)) break block5;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = fV2;
            objectArray3[0] = l13;
            this.P.g(objectArray3);
        }
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(fW var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [17[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
    private void x(Object[] objectArray) {
        block37: {
            String string;
            Object[] objectArray2;
            String string2;
            mb_ mb_2;
            long l;
            block42: {
                Screen screen;
                block38: {
                    block39: {
                        int n;
                        CallSite callSite;
                        block41: {
                            CallSite callSite2;
                            block34: {
                                block35: {
                                    block33: {
                                        String string3;
                                        Object[] objectArray3;
                                        String string4;
                                        mb_ mb_3;
                                        block40: {
                                            block36: {
                                                l = (Long)objectArray[0];
                                                l = bb ^ l;
                                                callSite = StringDecryptor.a("r", (long)-248635902809442909L, (long)l);
                                                n = this.ab;
                                                if (callSite == null) break block35;
                                                try {
                                                    if (n < 0) break block33;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                n = mb_.l.player.tickCount;
                                                callSite2 = callSite;
                                                if (l <= 0L) break block34;
                                                if (callSite2 == null) break block35;
                                                if (n <= this.ab) break block33;
                                                mb_3 = this;
                                                string4 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.x>";
                                                Object[] objectArray4 = new Object[5];
                                                objectArray4[0] = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-72885791517302893L, (long)l);
                                                objectArray4[1] = mb_.l.player.isUsingItem();
                                                objectArray4[2] = mb_.l.player.isHandsBusy();
                                                Object[] objectArray5 = objectArray4;
                                                objectArray3 = objectArray4;
                                                int n10 = 3;
                                                Screen screen2 = mb_.l.gui.screen();
                                                if (screen2 != null) break block36;
                                                string3 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.x>";
                                                break block40;
                                            }
                                            string3 = mb_.l.gui.screen().getClass().getSimpleName();
                                        }
                                        objectArray5[n10] = string3;
                                        objectArray3[4] = ((KeyBindingAccessor)((Object)mb_.l.options.keyAttack)).getClickCount();
                                        StringDecryptor.a("\u00fd", (Object)mb_3, (Object)string4, (Object)objectArray3, (long)-26300075550571262L, (long)l);
                                        this.ab = -1;
                                        this.ac = -1;
                                    }
                                    n = this.ad;
                                }
                                if (l < 0L) break block41;
                                callSite2 = callSite;
                            }
                            if (callSite2 != null) {
                                try {
                                    if (n < 0) break block37;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                n = mb_.l.player.tickCount;
                            }
                        }
                        if (n <= this.ad) break block37;
                        try {
                            mb_2 = this;
                            string2 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.x>";
                            Object[] objectArray6 = new Object[4];
                            objectArray6[0] = mb_.l.player.isUsingItem();
                            objectArray6[1] = ((MinecraftClientAccessor)((Object)mb_.l)).getItemUseCooldown();
                            Object[] objectArray7 = objectArray6;
                            objectArray2 = objectArray6;
                            int n11 = 2;
                            screen = mb_.l.gui.screen();
                            if (callSite == null) break block38;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (screen != null) break block39;
                        string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.x>";
                        break block42;
                    }
                    screen = mb_.l.gui.screen();
                }
                string = screen.getClass().getSimpleName();
            }
            objectArray7[n11] = string;
            objectArray2[3] = ((KeyBindingAccessor)((Object)mb_.l.options.keyUse)).getClickCount();
            StringDecryptor.a("\u00fd", (Object)mb_2, (Object)string2, (Object)objectArray2, (long)-26300075550571262L, (long)l);
            this.ad = -1;
        }
    }

    private int c(Object[] objectArray) {
        return ((MinecraftClientAccessor)((Object)l)).getMissTime();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gv_ gv_2) {
        block5: {
            o4 o42;
            long l;
            long l10 = l = bb ^ 0x7EE56DB97B81L;
            long l11 = l10 ^ 0x132F06C70E81L;
            long l12 = l10 ^ 0x383BCC5A7D72L;
            String string = bw_.b();
            try {
                o42 = this.P;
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
                objectArray[0] = l12;
                if (!o42.b(objectArray)) break block5;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = gv_2;
            objectArray[0] = l11;
            this.P.i(objectArray);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gx_ gx_2) {
        block5: {
            o4 o42;
            long l;
            long l10 = l = bb ^ 0x706EAEFF87ECL;
            long l11 = l10 ^ 0x36B00F1C811FL;
            long l12 = l10 ^ 0xA0BE5C56E9EL;
            String string = bw_.b();
            try {
                o42 = this.P;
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
                objectArray[0] = l11;
                if (!o42.b(objectArray)) break block5;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l12;
            objectArray[0] = gx_2;
            this.P.j(objectArray);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gE var1_1) {
        block32: {
            v0 = var2_2 = mb_.bb ^ 49868987378921L;
            v1 = v0 ^ 11027432947990L;
            var4_3 = (int)(v1 >>> 32);
            var5_4 = (int)(v1 << 32 >>> 48);
            var6_5 = (int)(v1 << 48 >>> 48);
            var7_6 = v0 ^ 28246724634483L;
            var9_7 = v0 ^ 40747779030536L;
            var11_8 = v0 ^ 118221770598938L;
            var13_9 = v0 ^ 114605242411453L;
            var15_10 = v0 ^ 18430251501971L;
            var17_11 = v0 ^ 35546678273275L;
            var19_12 = v0 ^ 140133501321405L;
            var21_13 = v0 ^ 18734199699776L;
            var23_14 = v0 ^ 115992590401016L;
            var25_15 = bw_.b();
            try {
                v2 = new Object[1];
                v2[0] = var13_9;
                if (!r1.a(v2)) {
                    return;
                }
            }
            catch (MatchException v3) {
                throw new RuntimeException(v3);
            }
            v4 = new Object[1];
            v4[0] = var17_11;
            this.R.g(v4);
            v5 = new Object[1];
            v5[0] = var11_8;
            try {
                try {
                    if (!this.P.b(v5)) break block32;
                }
                catch (MatchException v6) {
                    throw new RuntimeException(v6);
                }
                v7 = new Object[1];
                v7[0] = var15_10;
                this.P.k(v7);
                return;
            }
            catch (MatchException v8) {
                throw new RuntimeException(v8);
            }
        }
        try {
            v9 = this.S.ordinal();
        }
        catch (MatchException v10) {
            throw new RuntimeException(v10);
        }
        switch (v9) {
            case 1: {
                v11 = new Object[4];
                v11[3] = (int)((char)var6_5);
                v11[2] = var5_4;
                v11[1] = var4_3;
                // pseudo: v11[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onHandleInput$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
                v12 = new Object[3];
                v12[2] = var21_13;
                v12[1] = "charge";
                v12[0] = tr_.c(v11);
                this.U(v12);
                return;
            }
            case 3: {
                try {
                    v13 = this;
                    // pseudo: GOTO lbl95
                }
                catch (MatchException v14) {
                    throw new RuntimeException(v14);
lbl95:
                    // 1 sources

                    try {
                        if (v13.ae != bv_.Chest) return;
                        // pseudo: GOTO lbl103
                    }
                    catch (MatchException v15) {
                        try {
                            throw new RuntimeException(v15);
lbl103:
                            // 1 sources

                            v16 = this;
                        }
                        catch (MatchException v17) {
                            throw new RuntimeException(v17);
                        }
                    }
                }
                v18 = new Object[1];
                v18[0] = var23_14;
                v19 = new Object[3];
                v19[2] = var21_13;
                v19[1] = "chestplate";
                v19[0] = this.e(v18);
                v16.U(v19);
                return;
            }
            case 4: {
                try {
                    v20 = this;
                    // pseudo: GOTO lbl133
                }
                catch (MatchException v21) {
                    throw new RuntimeException(v21);
lbl133:
                    // 1 sources

                    try {
                        v22 = new Object[1];
                        v22[0] = var19_12;
                        if (!v20.z(v22)) { /* pseudo: GOTO lbl165 */ }
                        // pseudo: GOTO lbl146
                    }
                    catch (MatchException v23) {
                        try {
                            throw new RuntimeException(v23);
lbl146:
                            // 1 sources

                            v24 = new Object[1];
                            v24[0] = var7_6;
                            v25 = new Object[3];
                            v25[2] = var21_13;
                            v25[1] = "axe";
                            v25[0] = this.f(v24);
                            this.U(v25);
                            return;
                        }
                        catch (MatchException v26) {
                            try {
                                throw new RuntimeException(v26);
lbl165:
                                // 1 sources

                                v27 = this;
                            }
                            catch (MatchException v28) {
                                throw new RuntimeException(v28);
                            }
                        }
                    }
                }
                v29 = new Object[1];
                v29[0] = var9_7;
                v27.T(v29);
                return;
            }
        }
    }

    @EventHandler(priority=1000)
    public void a(hb_ hb_2) {
        long l = bb ^ 0xCEEE258A5C0L;
        long l10 = l ^ 0x486AE2AE586AL;
        Object[] objectArray = new Object[2];
        objectArray[1] = hb_2;
        objectArray[0] = l10;
        this.O.c(objectArray);
    }

    @EventHandler(priority=1000)
    public void a(f4 f42) {
        long l = bb ^ 0x74C6F9516D73L;
        long l10 = l ^ 0x2ADCD6CA9B93L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = f42;
        this.O.d(objectArray);
    }

    /*
     * Exception decompiling
     */
    @EventHandler(priority=1000)
    public void d(gH var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [40[CATCHBLOCK]], but top level block is 5[TRYBLOCK]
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
    private void y(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        long l12;
        int n;
        int n10;
        int n11;
        long l13;
        long l14;
        block53: {
            long l15;
            block49: {
                block50: {
                    Object object;
                    Object[] objectArray2;
                    mb_ mb_2;
                    block55: {
                        Object object2;
                        Object[] objectArray3;
                        CallSite callSite;
                        long l16;
                        block54: {
                            l14 = (Long)objectArray[0];
                            long l17 = l14 = bb ^ l14;
                            l13 = l17 ^ 0x52EE136DA738L;
                            long l18 = l17 ^ 0x5665EA05EBAFL;
                            n11 = (int)(l18 >>> 32);
                            n10 = (int)(l18 << 32 >>> 48);
                            n = (int)(l18 << 48 >>> 48);
                            l12 = l17 ^ 0x7111BD8E0E79L;
                            long l19 = l17 ^ 0x12DB996A2D6EL;
                            l11 = l17 ^ 0x32E6FE02DE70L;
                            long l20 = l17 ^ 0x794E54FE042FL;
                            l15 = l17 ^ 0x3C53792E4288L;
                            long l21 = l17 ^ 0x14A745A74531L;
                            l10 = l17 ^ 0x96210783A7DL;
                            long l22 = l17 ^ 0x707218E5876EL;
                            l = l17 ^ 0x6C490A8F4D3EL;
                            long l23 = l17 ^ 0x267ED018CCF7L;
                            l16 = l17 ^ 0x1C9AA4F9FD8L;
                            this.O.b(new Object[0]);
                            Object[] objectArray4 = new Object[2];
                            objectArray4[1] = l20;
                            objectArray4[0] = this;
                            ty_.a(objectArray4);
                            Object[] objectArray5 = new Object[3];
                            objectArray5[2] = this::a;
                            objectArray5[1] = (double)this.L.a(new Object[0]);
                            objectArray5[0] = l21;
                            this.T = this.N.b(objectArray5);
                            callSite = StringDecryptor.a("r", (long)714625267325239493L, (long)l14);
                            mb_2 = this;
                            if (callSite != null) {
                                block47: {
                                    try {
                                        if (mb_2.T != null) break block47;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    Object[] objectArray6 = new Object[3];
                                    objectArray6[2] = l11;
                                    objectArray6[1] = () -> {
                                        long l = bb ^ 0x4DB665FA87B0L;
                                        long l10 = l ^ 0x4E213168122L;
                                        Object[] objectArray = new Object[1];
                                        objectArray[0] = l10;
                                        return "no target in range: " + this.d(objectArray);
                                    };
                                    objectArray6[0] = "no target in range";
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)927769327743353459L, (long)l14);
                                    return;
                                }
                                mb_2 = this;
                            }
                            if (callSite != null) {
                                block48: {
                                    try {
                                        Object[] objectArray7 = new Object[1];
                                        objectArray7[0] = l22;
                                        if (StringDecryptor.a("\u00fd", (Object)mb_2, (Object)objectArray7, (long)687697930187168929L, (long)l14) != -1) break block48;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    Object[] objectArray8 = new Object[2];
                                    objectArray8[1] = l10;
                                    objectArray8[0] = "Mace must be in the hotbar";
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)793560425906794203L, (long)l14);
                                    Object[] objectArray9 = new Object[1];
                                    objectArray9[0] = l12;
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray9, (long)777243802665884019L, (long)l14);
                                    return;
                                }
                                mb_2 = this;
                            }
                            if (callSite != null) {
                                try {
                                    if (mb_2.B.a() != bw_.Pearl) break block49;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                Object[] objectArray10 = new Object[2];
                                objectArray10[1] = l13;
                                objectArray10[0] = this.T;
                                this.U = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray10, (long)677982639101103827L, (long)l14);
                                mb_2 = this;
                            }
                            if (callSite != null) {
                                try {
                                    Object[] objectArray11 = new Object[1];
                                    objectArray11[0] = l19;
                                    if (StringDecryptor.a("\u00fd", (Object)mb_2.P, (Object)objectArray11, (long)725620345699671294L, (long)l14) == false) break block50;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                Object[] objectArray12 = new Object[1];
                                objectArray12[0] = l23;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray12, (long)682298225528095768L, (long)l14);
                                Object[] objectArray13 = new Object[3];
                                objectArray13[2] = l;
                                objectArray13[1] = "catch run started";
                                objectArray13[0] = bx_.Catch;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray13, (long)699275638420692768L, (long)l14);
                                mb_2 = this;
                            }
                            Object[] objectArray14 = new Object[9];
                            Object[] objectArray15 = objectArray14;
                            objectArray3 = objectArray14;
                            int n12 = 0;
                            object2 = StringDecryptor.a("\u00fd", (Object)this.T.getName(), (long)846313256583368329L, (long)l14);
                            if (callSite != null) {
                                block51: {
                                    try {
                                        objectArray15[n12] = object2;
                                        objectArray3[1] = this.E.a(new Object[0]);
                                        objectArray15 = objectArray3;
                                        objectArray3 = objectArray3;
                                        n12 = 2;
                                        if (!this.F.a().booleanValue()) break block51;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    object2 = "on";
                                    break block54;
                                }
                                object2 = "off";
                            }
                        }
                        objectArray15[n12] = object2;
                        Object[] objectArray16 = new Object[2];
                        objectArray16[1] = this.T.position();
                        objectArray16[0] = l16;
                        objectArray3[3] = StringDecryptor.a("r", (Object)objectArray16, (long)842892585147739174L, (long)l14);
                        objectArray3[4] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{this.T}, (long)657564483112363444L, (long)l14);
                        Object[] objectArray17 = objectArray3;
                        objectArray2 = objectArray3;
                        int n13 = 5;
                        Object[] objectArray18 = new Object[2];
                        objectArray18[1] = this.U;
                        objectArray18[0] = l16;
                        object = StringDecryptor.a("r", (Object)objectArray18, (long)842892585147739174L, (long)l14);
                        if (callSite != null) {
                            block52: {
                                try {
                                    objectArray17[n13] = object;
                                    objectArray2[6] = this.U.distanceTo(this.T.position());
                                    objectArray2[7] = this.T.position().subtract(mb_.l.player.position()).horizontalDistance();
                                    objectArray17 = objectArray2;
                                    objectArray2 = objectArray2;
                                    n13 = 8;
                                    if (!mb_.l.player.onGround()) break block52;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                object = "on the ground";
                                break block55;
                            }
                            object = "airborne";
                        }
                    }
                    objectArray17[n13] = object;
                    StringDecryptor.a("\u00fd", (Object)mb_2, (Object)"catch run started over %s at %.1f blocks (Extrapolate %s): target %s, moving %.3f b/t, anchor %s (%.2fb ahead of them), we are %.2fb away horizontally and %s", (Object)objectArray2, (long)775992607324827748L, (long)l14);
                }
                return;
            }
            try {
                if (mb_.l.player.onGround()) break block53;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray19 = new Object[2];
            objectArray19[1] = "wind waiting: not standing on anything";
            objectArray19[0] = l15;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray19, (long)596149160633397213L, (long)l14);
            return;
        }
        Object[] objectArray20 = new Object[4];
        objectArray20[3] = (int)((char)n);
        objectArray20[2] = n10;
        objectArray20[1] = n11;
        objectArray20[0] = itemStack -> {
            boolean bl;
            long l = bb ^ 0x6AE06DA5CA31L;
            try {
                bl = itemStack.getItem() == Items.WIND_CHARGE;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        };
        if (tr_.c(objectArray20) == -1) {
            Object[] objectArray21 = new Object[2];
            objectArray21[1] = l10;
            objectArray21[0] = "Wind charges must be in the hotbar";
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray21, (long)793560425906794203L, (long)l14);
            Object[] objectArray22 = new Object[1];
            objectArray22[0] = l12;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray22, (long)777243802665884019L, (long)l14);
            return;
        }
        Object[] objectArray23 = new Object[2];
        objectArray23[1] = l13;
        objectArray23[0] = this.T;
        CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray23, (long)677982639101103827L, (long)l14);
        double d = ((Vec3)((Object)callSite)).subtract(mb_.l.player.position()).horizontalDistance();
        if (d > this.C.a(new Object[0])) {
            CallSite callSite2 = callSite;
            double d9 = d;
            mb_ mb_3 = this;
            Object[] objectArray24 = new Object[3];
            objectArray24[2] = l11;
            objectArray24[1] = () -> mb_3.lambda$tickAcquire$2(d9, (Vec3)((Object)callSite2));
            objectArray24[0] = "wind waiting: target is outside Radius";
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray24, (long)927769327743353459L, (long)l14);
            return;
        }
        Object[] objectArray25 = new Object[4];
        objectArray25[0] = d;
        objectArray25[1] = this.M.a().booleanValue() ? " when we land" : "";
        objectArray25[2] = 20;
        objectArray25[3] = Math.min(20, 20);
        Object[] objectArray26 = new Object[3];
        objectArray26[2] = l;
        objectArray26[1] = String.format(Locale.ROOT, "target %.2f blocks away%s (lead %d ticks asked, %d used)", objectArray25);
        objectArray26[0] = bx_.Launch;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray26, (long)699275638420692768L, (long)l14);
        this.X = 0;
        this.Y = 0;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void z(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object[] v14 = new Object[0];
        Object[] v15 = new Object[0];
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v3 = null;
        Object[] v4 = new Object[0];
        Object[] v5 = new Object[0];
        Object[] v6 = new Object[0];
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        Object var9_6 = null;
        block28: {
            block29: {
                block27: {
                    block26: {
                        var2_2 = (Long)var1_1[0];
                        v0 = var2_2 = mb_.bb ^ var2_2;
                        var4_3 = v0 ^ 98994436311037L;
                        var6_4 = v0 ^ 64902138480171L;
                        var8_5 = StringDecryptor.a("r", (long)-6255549351495786496L, (long)var2_2);
                        v1 /* !! */  = StringDecryptor.a("\u00fd", (Object)this, (Object)this.T, (long)-6245339699446092615L, (long)var2_2);
                        if (var8_5 != null) {
                            block25: {
                                try {
                                    if (v1 /* !! */  != false) break block25;
                                }
                                catch (MatchException v2) {
                                    throw v2;
                                }
                                catch (MatchException v3) {
                                    throw v3;
                                }
                                v4 = new Object[2];
                                v4[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.z>";
                                v4[0] = var6_4;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)v4, (long)-6163366266359035407L, (long)var2_2);
                                return;
                            }
                            v1 /* !! */  = (CallSite)mb_.l.player.onGround();
                        }
                        if (v1 /* !! */  == false) {
                            v5 = new Object[2];
                            v5[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.z>";
                            v5[0] = var6_4;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)v5, (long)-6163366266359035407L, (long)var2_2);
                            return;
                        }
                        v6 = new Object[2];
                        v6[1] = var4_3;
                        v6[0] = this.T;
                        var9_6 = StringDecryptor.a("\u00fd", (Object)this, (Object)v6, (long)-6220133571808760298L, (long)var2_2).subtract(mb_.l.player.position()).horizontalDistance();
                        cfr_temp_0 = var9_6 - this.C.a(new Object[0]);
                        v7 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                        if (var2_2 < 0L || var8_5 == null) break block27;
                        try {
                            if (v7 > 0) {
                            }
                            break block26;
                        }
                        catch (MatchException v8) {
                            throw v8;
                        }
                        catch (MatchException v9) {
                            throw v9;
                        }
                        v10 = new Object[2];
                        v10[1] = String.format(Locale.ROOT, "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.z>", new Object[]{var9_6});
                        v10[0] = var6_4;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)v10, (long)-6163366266359035407L, (long)var2_2);
                        return;
                    }
                    v11 = this;
                    v12 = var8_5;
                    if (var2_2 < 0L) break block28;
                    if (v12 == null) break block29;
                    v13 = v11.X + 1;
                    v7 = v13;
                    v11.X = v13;
                }
                if (v7 > false) {
                    v14 = new Object[2];
                    v14[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.z>";
                    v14[0] = var6_4;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)v14, (long)-6163366266359035407L, (long)var2_2);
                    return;
                }
                this.O.a(new Object[]{new hc_(mb_.l.player.getYRot(), 90.0f)});
                v11 = this;
            }
            v12 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.z>";
        }
        v15 = new Object[]{};
        v15[0] = this.X;
        v16 = v15;
        v17 = v15;
        v18 = 1;
        v19 = 0;
        if (var2_2 <= 0L) { /* pseudo: GOTO lbl92 */ }
        v16[v18] = v19;
        v17[2] = var9_6;
        v17[3] = this.C.a(new Object[0]);
        v17[4] = Float.valueOf(mb_.l.player.getXRot());
        v17[5] = Float.valueOf(89.5f);
        v16 = v17;
        v17 = v17;
        v18 = 0;
        if (kd_.x.O == null) {
            v19 = 6173;
lbl92:
            // 2 sources

            v20 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.z>";
        } else {
            v20 = String.format(Locale.ROOT, "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.z>", new Object[]{Float.valueOf(kd_.x.O.b(new Object[0]))});
        }
        v16[v18] = v20;
        v17[0] = mb_.l.player.getMainHandItem().getItem();
        v17[0] = mb_.l.player.getInventory().getSelectedSlot();
        v17[0] = mb_.l.player.getCooldowns().isOnCooldown(mb_.l.player.getMainHandItem());
        StringDecryptor.a("\u00fd", (Object)v11, (Object)v12, (Object)v17, (long)-6196414546266599263L, (long)var2_2);
    }

    private void A(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l10 = l = bb ^ l;
        long l11 = l10 ^ 0x7795A2EA759L;
        long l12 = l10 ^ 0x53821847EB8DL;
        long l13 = l10 ^ 0x46854636A29CL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        StringDecryptor.a("\u00fd", (Object)this.R, (Object)objectArray2, (long)-1893015260612966960L, (long)l);
        this.O.b(new Object[0]);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l12;
        objectArray3[0] = this;
        ty_.a(objectArray3);
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = l13;
        objectArray4[1] = "launch dropped: " + string;
        objectArray4[0] = bx_.Acquire;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-1867171195714031486L, (long)l);
        this.X = 0;
        this.Y = 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void B(Object[] objectArray) {
        block27: {
            Object object;
            mb_ mb_2;
            long l;
            long l10;
            block31: {
                block32: {
                    int n;
                    block30: {
                        CallSite callSite;
                        block28: {
                            CallSite callSite2;
                            block29: {
                                l10 = (Long)objectArray[0];
                                long l11 = l10 = bb ^ l10;
                                long l12 = l11 ^ 0x4934CA7EFB77L;
                                long l13 = l11 ^ 0x6FF0A26504E8L;
                                l = l11 ^ 0xCD9496FD796L;
                                long l14 = l11 ^ 0x71D9DFCBD0AFL;
                                callSite = StringDecryptor.a("r", (long)-5401036473736414172L, (long)l10);
                                mb_ mb_3 = this;
                                LivingEntity livingEntity = this.T;
                                if (callSite != null) {
                                    block25: {
                                        try {
                                            Object[] objectArray2 = new Object[2];
                                            objectArray2[1] = l12;
                                            objectArray2[0] = livingEntity;
                                            if (StringDecryptor.a("\u00fd", (Object)mb_3, (Object)objectArray2, (long)-5761363665461307335L, (long)l10) != false) break block25;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        Object[] objectArray3 = new Object[2];
                                        objectArray3[1] = l;
                                        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.B>";
                                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-5210078306596722381L, (long)l10);
                                        return;
                                    }
                                    mb_3 = this;
                                    livingEntity = this.T;
                                }
                                Object[] objectArray4 = new Object[2];
                                objectArray4[1] = l14;
                                objectArray4[0] = livingEntity;
                                CallSite callSite3 = StringDecryptor.a("\u00fd", (Object)mb_3, (Object)objectArray4, (long)-5285798265951177016L, (long)l10);
                                this.O.a(new Object[]{callSite3});
                                Object[] objectArray5 = new Object[2];
                                objectArray5[1] = l13;
                                objectArray5[0] = callSite3;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-5390956885004995830L, (long)l10);
                                n = mb_.l.player.onGround();
                                callSite2 = callSite;
                                if (l10 <= 0L) break block29;
                                if (callSite2 != null) {
                                    block26: {
                                        try {
                                            if (n != 0) break block26;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        this.V = true;
                                        if (callSite != null) break block27;
                                    }
                                    n = this.V;
                                }
                                if (l10 < 0L) break block30;
                                callSite2 = callSite;
                            }
                            if (callSite2 == null) break block30;
                            try {
                                if (n == 0) break block28;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray6 = new Object[2];
                            objectArray6[1] = l;
                            objectArray6[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.B>";
                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)-5210078306596722381L, (long)l10);
                            return;
                        }
                        mb_2 = this;
                        object = callSite;
                        if (l10 <= 0L) break block31;
                        if (object == null) break block32;
                        n = mb_2.W = mb_2.W + 1;
                    }
                    if (n <= 0) break block27;
                    mb_2 = this;
                }
                object = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.B>";
            }
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = l;
            objectArray7[0] = object;
            StringDecryptor.a("\u00fd", (Object)mb_2, (Object)objectArray7, (long)-5210078306596722381L, (long)l10);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void C(Object[] objectArray) {
        mb_ mb_2;
        long l;
        long l10;
        long l11;
        hc_ hc_2;
        block19: {
            block20: {
                hc_2 = (hc_)objectArray[0];
                l11 = (Long)objectArray[1];
                long l12 = l11 = bb ^ l11;
                l10 = l12 ^ 0x2F58EB36EEC5L;
                l = l12 ^ 0x27D990B1DB41L;
                CallSite callSite = StringDecryptor.a("r", (long)4084728768553070976L, (long)l11);
                int n = y;
                if (callSite != null) {
                    if (n == 0) {
                        return;
                    }
                    n = this.ag;
                }
                if (n >= 0) {
                    try {
                        mb_2 = this;
                        if (callSite == null) break block19;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (mb_2.ah >= 0) break block20;
                    LocalPlayer localPlayer = mb_.l.player;
                    if (localPlayer.isFallFlying()) break block20;
                    this.ah = mb_.l.player.tickCount;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)"elytra: the client saw the glide flag drop %dt after the chestplate click (the smash did not wait for it)", (Object)new Object[]{this.ah - this.ag}, (long)4287961081624707361L, (long)l11);
                }
            }
            mb_2 = this;
        }
        Vec3 vec3 = mb_2.T.getBoundingBox().getCenter().subtract(mb_.l.player.getEyePosition());
        Object[] objectArray2 = new Object[21];
        objectArray2[0] = this.W;
        objectArray2[1] = mb_.l.player.fallDistance;
        objectArray2[2] = this.G.a(new Object[0]);
        objectArray2[3] = mb_.l.player.getY() - this.T.getY();
        objectArray2[4] = vec3.horizontalDistance();
        objectArray2[5] = vec3.length();
        objectArray2[6] = mb_.l.player.entityInteractionRange();
        objectArray2[7] = Float.valueOf(hc_2.a(new Object[0]));
        objectArray2[8] = Float.valueOf(hc_2.b(new Object[0]));
        objectArray2[9] = Float.valueOf(mb_.l.player.getYRot());
        objectArray2[10] = Float.valueOf(mb_.l.player.getXRot());
        objectArray2[11] = this.O.c(new Object[]{hc_2});
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l10;
        objectArray3[0] = mb_.l.hitResult;
        objectArray2[12] = s_.b(objectArray3);
        objectArray2[13] = mb_.l.player.getMainHandItem().getItem();
        objectArray2[14] = Float.valueOf(mb_.l.player.getAttackStrengthScale(0.5f));
        objectArray2[15] = mb_.l.player.isSprinting();
        objectArray2[16] = mb_.l.player.isFallFlying();
        objectArray2[17] = mb_.l.player.isUsingItem();
        objectArray2[18] = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)4241963245742513072L, (long)l11);
        objectArray2[19] = this.T.isBlocking();
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l;
        objectArray2[20] = (boolean)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)4070087312314852643L, (long)l11);
        StringDecryptor.a("\u00fd", (Object)this, (Object)"strike t=%d: fall %.2f (need %.2f), dy %.2f, horizontal %.2f, eye to centre %.2f (entity reach %.2f), aim %.2f/%.2f body %.2f/%.2f (%.2f deg off), crosshair %s, hand %s, strength %.2f, sprinting %s, gliding %s, using item %s, missTime %d, target blocking %s, axe owed %s", (Object)objectArray2, (long)4287961081624707361L, (long)l11);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void D(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = bb ^ l) ^ 0x2495FDB9C8D0L;
        CallSite callSite = StringDecryptor.a("r", (long)5499428097803601278L, (long)l);
        mb_ mb_2 = this;
        if (callSite != null) {
            block6: {
                try {
                    if (mb_2.ae == bv_.None) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                StringDecryptor.a("\u00fd", (Object)this, (Object)"elytra: reset from %s for a new attempt", (Object)new Object[]{this.ae}, (long)5728541864206710239L, (long)l);
            }
            this.ae = bv_.None;
            this.aj = 0;
            this.ak = 0;
            this.ag = -1;
            this.ah = -1;
            mb_2 = this;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        mb_2.ai.c(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void E(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object[] v14 = new Object[0];
        Object v15 = null;
        Object v16 = null;
        Object[] v17 = new Object[0];
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object[] v22 = new Object[0];
        Object v23 = null;
        String v24 = null;
        Object[] v25 = new Object[0];
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v32 = null;
        Object[] v33 = new Object[0];
        Object[] v34 = new Object[0];
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        String v40 = null;
        Object v5 = null;
        Object[] v6 = new Object[0];
        Object[] v7 = new Object[0];
        Object[] v8 = new Object[0];
        Object v9 = null;
        long var10_6 = 0L;
        Object var12_7 = null;
        Object var13_8 = null;
        Object var14_9 = null;
        Object var15_10 = null;
        Object var16_11 = null;
        Object var17_12 = null;
        Object var18_13 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block78: {
            block77: {
                block70: {
                    block74: {
                        block75: {
                            block68: {
                                block67: {
                                    block76: {
                                        block69: {
                                            block72: {
                                                block73: {
                                                    block63: {
                                                        block64: {
                                                            block65: {
                                                                block71: {
                                                                    block62: {
                                                                        var2_2 = (Long)var1_1[0];
                                                                        v0 = var2_2 = mb_.bb ^ var2_2;
                                                                        var4_3 = v0 ^ 101716966395930L;
                                                                        var6_4 = v0 ^ 76395051085553L;
                                                                        var8_5 = v0 ^ 60745662757545L;
                                                                        var10_6 = v0 ^ 133065712124877L;
                                                                        var12_7 = StringDecryptor.a("r", (long)-2493138226560543671L, (long)var2_2);
                                                                        v1 = this;
                                                                        if (var12_7 != null) {
                                                                            try {
                                                                                if (!v1.H.a().booleanValue()) break block62;
                                                                            }
                                                                            catch (MatchException v2) {
                                                                                throw v2;
                                                                            }
                                                                            catch (MatchException v3) {
                                                                                throw v3;
                                                                            }
                                                                            v1 = this;
                                                                        }
                                                                        if (var2_2 > 0L && var12_7 != null) {
                                                                            try {
                                                                                if (v1.B.a() != bw_.Pearl) break block62;
                                                                            }
                                                                            catch (MatchException v4) {
                                                                                throw v4;
                                                                            }
                                                                            catch (MatchException v5) {
                                                                                throw v5;
                                                                            }
                                                                            v1 = this;
                                                                        }
                                                                        if (v1.ae == bv_.None) break block71;
                                                                    }
                                                                    return;
                                                                }
                                                                var13_8 = mb_.l.player.getItemBySlot(EquipmentSlot.CHEST);
                                                                var14_9 = var13_8.getItem() == Items.ELYTRA;
                                                                v6 = new Object[2];
                                                                v6[1] = var4_3;
                                                                v6[0] = var13_8;
                                                                var15_10 = StringDecryptor.a("r", (Object)v6, (long)-2476413622504115402L, (long)var2_2);
                                                                v7 = new Object[1];
                                                                v7[0] = var8_5;
                                                                var16_11 = StringDecryptor.a("\u00fd", (Object)this, (Object)v7, (long)-2327135083957744780L, (long)var2_2);
                                                                v8 = new Object[1];
                                                                v8[0] = var10_6;
                                                                var17_12 = StringDecryptor.a("\u00fd", (Object)this, (Object)v8, (long)-2453343105029054529L, (long)var2_2);
                                                                var18_13 = EnchantmentHelper.has(var13_8, EnchantmentEffectComponents.PREVENT_ARMOR_CHANGE);
                                                                v9 /* !! */  = var14_9;
                                                                v10 = var12_7;
                                                                if (var2_2 < 0L) break block72;
                                                                if (v10 == null) break block73;
                                                                try {
                                                                    if (v9 /* !! */  == false) break block63;
                                                                }
                                                                catch (MatchException v11) {
                                                                    throw v11;
                                                                }
                                                                catch (MatchException v12) {
                                                                    throw v12;
                                                                }
                                                                if (var2_2 <= 0L) break block64;
                                                                if (var17_12 != -1) break block65;
                                                                v14 = new Object[2];
                                                                v14[1] = var6_4;
                                                                v14[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.E>";
                                                                StringDecryptor.a("\u00fd", (Object)this, (Object)v14, (long)-2337641874566497705L, (long)var2_2);
                                                                StringDecryptor.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.E>", (Object)new Object[0], (long)-2429501563598461720L, (long)var2_2);
                                                                this.ae = bv_.Done;
                                                                return;
                                                            }
                                                            this.ae = bv_.Takeoff;
                                                        }
                                                        if (var2_2 < 0L) break block74;
                                                        if (var12_7 != null) break block75;
                                                    }
                                                    v9 /* !! */  = var16_11;
                                                }
                                                v10 = var12_7;
                                            }
                                            if (var2_2 >= 0L) {
                                                if (v10 != null) {
                                                    block66: {
                                                        try {
                                                            if (v9 /* !! */  != -1) break block66;
                                                        }
                                                        catch (MatchException v15) {
                                                            throw v15;
                                                        }
                                                        catch (MatchException v16) {
                                                            throw v16;
                                                        }
                                                        v17 = new Object[2];
                                                        v17[1] = var6_4;
                                                        v17[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.E>";
                                                        StringDecryptor.a("\u00fd", (Object)this, (Object)v17, (long)-2337641874566497705L, (long)var2_2);
                                                        StringDecryptor.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.E>", (Object)new Object[0], (long)-2429501563598461720L, (long)var2_2);
                                                        this.ae = bv_.Done;
                                                        return;
                                                    }
                                                    v9 /* !! */  = (int)var15_10;
                                                }
                                                v10 = var12_7;
                                            }
                                            if (v10 == null) break block68;
                                            try {
                                                if (v9 /* !! */  != false) break block67;
                                            }
                                            catch (MatchException v18) {
                                                throw v18;
                                            }
                                            catch (MatchException v19) {
                                                throw v19;
                                            }
                                            v9 /* !! */  = (int)var17_12;
                                            if (var2_2 <= 0L || var12_7 == null) break block68;
                                            if (v9 /* !! */  != -1) break block67;
                                            v22 = new Object[2];
                                            v22[1] = var6_4;
                                            v22[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.E>";
                                            StringDecryptor.a("\u00fd", (Object)this, (Object)v22, (long)-2337641874566497705L, (long)var2_2);
                                            v23 = this;
                                            v24 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.E>";
                                            v25 = new Object[1];
                                            v26 = v25;
                                            v27 = v25;
                                            v28 = 0;
                                            v29 = var13_8;
                                            if (!v29.isEmpty()) break block69;
                                            v32 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.E>";
                                            break block76;
                                        }
                                        v32 = var13_8.getItem().toString();
                                    }
                                    v26[v28] = v32;
                                    StringDecryptor.a("\u00fd", (Object)v23, (Object)v24, (Object)v27, (long)-2429501563598461720L, (long)var2_2);
                                    this.ae = bv_.Done;
                                    return;
                                }
                                v9 /* !! */  = (int)var18_13;
                            }
                            if (v9 /* !! */  != 0) {
                                v33 = new Object[2];
                                v33[1] = var6_4;
                                v33[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.E>";
                                StringDecryptor.a("\u00fd", (Object)this, (Object)v33, (long)-2337641874566497705L, (long)var2_2);
                                StringDecryptor.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.E>", (Object)new Object[]{var13_8.getItem()}, (long)-2429501563598461720L, (long)var2_2);
                                this.ae = bv_.Done;
                                return;
                            }
                            this.ae = bv_.Equip;
                        }
                        this.ak = 0;
                    }
                    v34 = new Object[5];
                    v34[0] = this.ae == bv_.Takeoff ? "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.E>" : "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.E>";
                    v35 = var13_8;
                    if (var12_7 == null) break block77;
                    try {
                        if (!v35.isEmpty()) break block70;
                    }
                    catch (MatchException v36) {
                        throw v36;
                    }
                    catch (MatchException v37) {
                        throw v37;
                    }
                    v38 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.E>";
                    break block78;
                }
                v35 = var13_8;
            }
            v38 = v35.getItem().toString();
        }
        v34[1] = v38;
        v34[2] = (int)var16_11;
        v34[3] = (int)var17_12;
        v39 /* !! */  = var15_10;
        if (var2_2 <= 0L) { /* pseudo: GOTO lbl196 */ }
        if (v39 /* !! */  != false) {
            v40 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.E>";
        } else {
            v39 /* !! */  = (CallSite)7083;
lbl196:
            // 2 sources

            v40 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.E>";
        }
        v34[4] = v40;
        StringDecryptor.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.E>", (Object)v34, (long)-2429501563598461720L, (long)var2_2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void F(Object[] objectArray) {
        gH gH2;
        long l;
        block15: {
            l = (Long)objectArray[0];
            gH2 = (gH)objectArray[1];
            long l10 = l = bb ^ l;
            long l11 = l10 ^ 0x6D6FE404EAF7L;
            long l12 = l10 ^ 0x534196FD91A8L;
            CallSite callSite = StringDecryptor.a("r", (long)5058310131076288285L, (long)l);
            if (this.ae != bv_.Equip) {
                return;
            }
            if (!tp_.a(mb_.l.player.getMainHandItem())) {
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l12;
                objectArray2[1] = () -> {
                    long l = bb ^ 0x93D41FBFE62L;
                    long l10 = l ^ 0x32252BFD617L;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    return "elytra waiting: hand holds " + String.valueOf(mb_.l.player.getMainHandItem().getItem()) + ", want the elytra in slot " + this.d(objectArray);
                };
                objectArray2[0] = "elytra waiting: not in hand yet";
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)4843754366413966763L, (long)l);
                return;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l11;
            String string = s_.a(objectArray3);
            if (callSite == null) return;
            try {
                if (string == null) break block15;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            String string2 = string;
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = l12;
            objectArray4[1] = () -> "elytra click held: " + string2;
            objectArray4[0] = "elytra click held";
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)4843754366413966763L, (long)l);
            return;
        }
        KeyBindingAccessor keyBindingAccessor = (KeyBindingAccessor)((Object)mb_.l.options.keyUse);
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
        this.ad = mb_.l.player.tickCount;
        StringDecryptor.a("\u00fd", (Object)this, (Object)"elytra: use click to wear it", (Object)new Object[0], (long)4979996632437473212L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void G(Object[] objectArray) {
        block55: {
            mb_ mb_2;
            long l;
            block57: {
                block53: {
                    Object object;
                    long l10;
                    long l11;
                    block59: {
                        CallSite callSite;
                        long l12;
                        block58: {
                            Minecraft minecraft;
                            CallSite callSite2;
                            block54: {
                                block56: {
                                    block52: {
                                        l11 = (Long)objectArray[0];
                                        long l13 = l11 = bb ^ l11;
                                        long l14 = l13 ^ 0x2869AF398D9L;
                                        l = l13 ^ 0x2D19DCA7D6B6L;
                                        l10 = l13 ^ 0x4920DBF31E9CL;
                                        l12 = l13 ^ 0x3453864D6388L;
                                        callSite2 = StringDecryptor.a("r", (long)5924464675113458456L, (long)l11);
                                        Object object2 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)5935387993355418563L, (long)l11);
                                        if (callSite2 != null) {
                                            try {
                                                if (object2 == false) break block52;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            Object[] objectArray2 = new Object[1];
                                            objectArray2[0] = l14;
                                            object2 = r1.a(objectArray2);
                                        }
                                        if (object2 != false) break block56;
                                    }
                                    return;
                                }
                                mb_2 = this;
                                if (callSite2 == null) break block57;
                                try {
                                    if (mb_2.ae != bv_.Takeoff) break block53;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                minecraft = mb_.l;
                                if (l11 <= 0L) break block54;
                                if (minecraft.gui.screen() != null) break block53;
                                minecraft = mb_.l;
                            }
                            object = minecraft.player.onGround();
                            callSite = callSite2;
                            if (l11 < 0L) break block58;
                            if (callSite != null) {
                                try {
                                    if (object) break block53;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                object = mb_.l.player.isFallFlying();
                            }
                            if (l11 <= 0L) break block59;
                            callSite = callSite2;
                        }
                        if (callSite != null) {
                            try {
                                if (object) break block53;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (l11 < 0L) break block55;
                            mb_ mb_3 = this;
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l12;
                            object = StringDecryptor.a("\u00fd", (Object)mb_3, (Object)objectArray3, (long)5875450426185016070L, (long)l11);
                        }
                    }
                    if (l11 >= 0L) {
                        if (object) {
                            try {
                                object = mb_.l.player.isInWater();
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                        }
                    } else {
                        if (object) break block53;
                        if (!mb_.l.player.onClimbable()) {
                            Object[] objectArray4 = new Object[2];
                            objectArray4[1] = true;
                            objectArray4[0] = l10;
                            this.ai.a(objectArray4);
                            return;
                        }
                    }
                }
                mb_2 = this;
            }
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l;
            mb_2.ai.c(objectArray5);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void H(Object[] objectArray) {
        block53: {
            bv_ bv_2;
            bv_ bv_3;
            CallSite callSite;
            long l;
            long l10;
            long l11;
            long l12;
            long l13;
            block54: {
                block55: {
                    block48: {
                        l13 = (Long)objectArray[0];
                        long l14 = l13 = bb ^ l13;
                        l12 = l14 ^ 0x3883691B4F0FL;
                        l11 = l14 ^ 0x49E3672EBF21L;
                        l10 = l14 ^ 0xCBF1FC42B97L;
                        l = l14 ^ 0x50A93DC40A1FL;
                        callSite = StringDecryptor.a("r", (long)4296585507203560079L, (long)l13);
                        bv_3 = this.ae;
                        bv_2 = bv_.None;
                        if (callSite != null) {
                            try {
                                if (bv_3 == bv_2) break block48;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            bv_3 = this.ae;
                            bv_2 = bv_.Done;
                        }
                        if (callSite == null) break block54;
                        if (bv_3 != bv_2) break block55;
                    }
                    return;
                }
                bv_3 = this.ae;
                bv_2 = bv_.Equip;
            }
            if (callSite != null) {
                block49: {
                    block50: {
                        try {
                            if (bv_3 != bv_2) break block49;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        mb_ mb_2 = this;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l;
                        if (StringDecryptor.a("\u00fd", (Object)mb_2, (Object)objectArray2, (long)4043862972691745425L, (long)l13) == false) break block50;
                        this.ae = bv_.Takeoff;
                        this.ak = 0;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)"elytra: on, waiting for the teleport to take off", (Object)new Object[0], (long)4075391593755558446L, (long)l13);
                    }
                    return;
                }
                bv_3 = this.ae;
                bv_2 = bv_.Takeoff;
            }
            if (bv_3 == bv_2) {
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l;
                Object object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)4043862972691745425L, (long)l13);
                if (callSite != null) {
                    block51: {
                        try {
                            if (object != false) break block51;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        this.ae = bv_.Equip;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)"elytra: came back off, putting it on again", (Object)new Object[0], (long)4075391593755558446L, (long)l13);
                        return;
                    }
                    object = mb_.l.player.isFallFlying();
                }
                if (callSite != null) {
                    block52: {
                        try {
                            if (object == false) break block52;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        this.ae = bv_.Glide;
                        this.aj = 0;
                        Object[] objectArray4 = new Object[1];
                        objectArray4[0] = l11;
                        this.ai.c(objectArray4);
                        Object[] objectArray5 = new Object[1];
                        objectArray5[0] = l12;
                        StringDecryptor.a("\u00fd", (Object)mh_.x, (Object)objectArray5, (long)4313030068717676361L, (long)l13);
                        StringDecryptor.a("\u00fd", (Object)this, (Object)"elytra: gliding", (Object)new Object[0], (long)4075391593755558446L, (long)l13);
                        return;
                    }
                    object = mb_.l.player.onGround();
                }
                if (callSite != null) {
                    try {
                        if (object != false) break block53;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    mb_ mb_3 = this;
                    int n = mb_3.ak + 1;
                    object = n;
                    mb_3.ak = n;
                }
                if (object > 20) {
                    StringDecryptor.a("\u00fd", (Object)this, (Object)"elytra: no glide after %d airborne ticks, giving the takeoff up", (Object)new Object[]{this.ak}, (long)4075391593755558446L, (long)l13);
                    Object[] objectArray6 = new Object[2];
                    objectArray6[1] = l10;
                    objectArray6[0] = "the glide never started";
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)4036072742781145833L, (long)l13);
                }
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void I(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object[] v14 = new Object[0];
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object[] v19 = new Object[0];
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object[] v22 = new Object[0];
        Object[] v23 = new Object[0];
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object[] v29 = new Object[0];
        Object v3 = null;
        Object[] v30 = new Object[0];
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object[] v34 = new Object[0];
        Object[] v35 = new Object[0];
        Object[] v36 = new Object[0];
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object[] v4 = new Object[0];
        Object[] v40 = new Object[0];
        Object[] v41 = new Object[0];
        Object[] v42 = new Object[0];
        Object[] v43 = new Object[0];
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        Object v48 = null;
        Object v49 = null;
        Object v5 = null;
        Object v50 = null;
        Object[] v53 = new Object[0];
        Object v54 = null;
        String v55 = null;
        Object v56 = null;
        Object v57 = null;
        Object v58 = null;
        Object[] v59 = new Object[0];
        Object v8 = null;
        String v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        long var20_11 = 0L;
        Object var22_12 = null;
        Object var23_13 = null;
        Object var24_14 = null;
        Object var26_15 = null;
        Object var27_16 = null;
        Object var28_17 = null;
        Object var29_18 = null;
        long var2_2 = 0L;
        Object var31_19 = null;
        Object var32_20 = null;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block88: {
            block89: {
                block83: {
                    block84: {
                        block87: {
                            block85: {
                                block72: {
                                    block77: {
                                        block78: {
                                            block73: {
                                                block74: {
                                                    block86: {
                                                        block75: {
                                                            var2_2 = (Long)var1_1[0];
                                                            v0 = var2_2 = mb_.bb ^ var2_2;
                                                            var4_3 = v0 ^ 27309486736666L;
                                                            var6_4 = v0 ^ 70178270365028L;
                                                            var8_5 = v0 ^ 55869995088282L;
                                                            var10_6 = v0 ^ 44447115947708L;
                                                            var12_7 = v0 ^ 138309263686514L;
                                                            var14_8 = v0 ^ 67483762874685L;
                                                            var16_9 = v0 ^ 7138683140775L;
                                                            var18_10 = v0 ^ 134407343139205L;
                                                            var20_11 = v0 ^ 41114024106931L;
                                                            var22_12 = StringDecryptor.a("r", (long)799634219450860087L, (long)var2_2);
                                                            v1 = this;
                                                            if (var22_12 == null) break block85;
                                                            try {
                                                                if (v1.ae != bv_.Chest) break block72;
                                                            }
                                                            catch (MatchException v2) {
                                                                throw v2;
                                                            }
                                                            catch (MatchException v3) {
                                                                throw v3;
                                                            }
                                                            v4 = new Object[1];
                                                            v4[0] = var16_9;
                                                            v5 /* !! */  = StringDecryptor.a("\u00fd", (Object)this, (Object)v4, (long)623459539518077481L, (long)var2_2);
                                                            if (var2_2 <= 0L) break block73;
                                                            if (v5 /* !! */  != false) break block74;
                                                            v8 = this;
                                                            v9 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.I>";
                                                            v10 = new Object[3];
                                                            v11 = v10;
                                                            v12 = v10;
                                                            v13 = 0;
                                                            v14 = new Object[2];
                                                            v14[1] = var6_4;
                                                            v14[0] = this.T;
                                                            if (StringDecryptor.a("\u00fd", (Object)this, (Object)v14, (long)1015826295063881258L, (long)var2_2) == false) break block75;
                                                            v16 = String.format(Locale.ROOT, "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.I>", new Object[]{mb_.l.player.getY() - this.T.getY()});
                                                            break block86;
                                                        }
                                                        v16 = "";
                                                    }
                                                    v11[v13] = v16;
                                                    v12[1] = mb_.l.player.fallDistance;
                                                    v12[2] = mb_.l.player.isFallFlying();
                                                    StringDecryptor.a("\u00fd", (Object)v8, (Object)v9, (Object)v12, (long)591913120360952470L, (long)var2_2);
                                                    this.ae = bv_.Done;
                                                    v17 = this;
                                                    v18 = var22_12;
                                                    if (var2_2 >= 0L) {
                                                        if (v18 != null) {
                                                            block76: {
                                                                try {
                                                                    v19 = new Object[2];
                                                                    v19[1] = var6_4;
                                                                    v19[0] = this.T;
                                                                    if (StringDecryptor.a("\u00fd", (Object)v17, (Object)v19, (long)1015826295063881258L, (long)var2_2) == false) break block76;
                                                                }
                                                                catch (MatchException v20) {
                                                                    throw v20;
                                                                }
                                                                catch (MatchException v21) {
                                                                    throw v21;
                                                                }
                                                                v22 = new Object[1];
                                                                v22[0] = var14_8;
                                                                StringDecryptor.a("\u00fd", (Object)this, (Object)v22, (long)852645393648050209L, (long)var2_2);
                                                                return;
                                                            }
                                                            v17 = this;
                                                        }
                                                        v18 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.I>";
                                                    }
                                                    v23 = new Object[2];
                                                    v23[1] = var18_10;
                                                    v23[0] = v18;
                                                    StringDecryptor.a("\u00fd", (Object)v17, (Object)v23, (long)693945240738584352L, (long)var2_2);
                                                    if (var2_2 > 0L) {
                                                        return;
                                                    }
                                                }
                                                try {
                                                    v24 = this;
                                                    v25 = var22_12;
                                                    if (var2_2 <= 0L) break block77;
                                                    if (v25 == null) break block78;
                                                }
                                                catch (MatchException v26) {
                                                    throw v26;
                                                }
                                                catch (MatchException v27) {
                                                    throw v27;
                                                }
                                                v28 = v24.aj + 1;
                                                v5 /* !! */  = (CallSite)v28;
                                                v24.aj = v28;
                                            }
                                            if (v5 /* !! */  <= false) return;
                                            v24 = this;
                                        }
                                        v25 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.I>";
                                    }
                                    v29 = new Object[2];
                                    v29[1] = var12_7;
                                    v29[0] = v25;
                                    StringDecryptor.a("\u00fd", (Object)v24, (Object)v29, (long)634883707921467451L, (long)var2_2);
                                    return;
                                }
                                v1 = this;
                            }
                            v30 = new Object[2];
                            v30[1] = var6_4;
                            v30[0] = this.T;
                            v31 /* !! */  = StringDecryptor.a("\u00fd", (Object)v1, (Object)v30, (long)1015826295063881258L, (long)var2_2);
                            if (var2_2 >= 0L && var22_12 != null) {
                                block79: {
                                    try {
                                        if (v31 /* !! */  != false) break block79;
                                    }
                                    catch (MatchException v32) {
                                        throw v32;
                                    }
                                    catch (MatchException v33) {
                                        throw v33;
                                    }
                                    v34 = new Object[2];
                                    v34[1] = var12_7;
                                    v34[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.I>";
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)v34, (long)634883707921467451L, (long)var2_2);
                                    return;
                                }
                                v31 /* !! */  = (CallSite)mb_.l.player.onGround();
                            }
                            if (v31 /* !! */  != false) {
                                v35 = new Object[2];
                                v35[1] = var12_7;
                                v35[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.I>";
                                StringDecryptor.a("\u00fd", (Object)this, (Object)v35, (long)634883707921467451L, (long)var2_2);
                                return;
                            }
                            v36 = new Object[1];
                            v36[0] = var8_5;
                            var23_13 = StringDecryptor.a("\u00fd", (Object)this, (Object)v36, (long)596305736346369384L, (long)var2_2);
                            this.O.a(new Object[]{var23_13});
                            v37 = mb_.l.player;
                            if (var22_12 != null) {
                                block80: {
                                    try {
                                        if (v37.isFallFlying()) break block80;
                                    }
                                    catch (MatchException v38) {
                                        throw v38;
                                    }
                                    catch (MatchException v39) {
                                        throw v39;
                                    }
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.I>", (Object)new Object[]{mb_.l.player.getY() - this.T.getY()}, (long)591913120360952470L, (long)var2_2);
                                    this.ae = bv_.Done;
                                    v40 = new Object[1];
                                    v40[0] = var14_8;
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)v40, (long)852645393648050209L, (long)var2_2);
                                    return;
                                }
                                v37 = mb_.l.player;
                            }
                            var24_14 = v37.getY() - this.T.getY();
                            var26_15 = new hc_(mb_.l.player);
                            v41 = new Object[3];
                            v41[2] = (double)var26_15.b(new Object[0]);
                            v41[1] = var20_11;
                            v41[0] = var26_15.a(new Object[0]);
                            var27_16 = StringDecryptor.a("\u00fd", (Object)this, (Object)v41, (long)776648705938670458L, (long)var2_2);
                            v42 = new Object[1];
                            v42[0] = var4_3;
                            var28_17 = StringDecryptor.a("\u00fd", (Object)this, (Object)v42, (long)707302320004965011L, (long)var2_2);
                            v43 = new Object[6];
                            v43[5] = var28_17;
                            v43[4] = var10_6;
                            v43[3] = var27_16;
                            v43[2] = var24_14;
                            v43[1] = var26_15;
                            v43[0] = var23_13;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)v43, (long)834783663289476352L, (long)var2_2);
                            var29_18 = mb_.l.player.entityInteractionRange();
                            cfr_temp_0 = StringDecryptor.a("\u00fd", (Object)var28_17, (long)833241514165561058L, (long)var2_2) - var29_18;
                            v44 = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 < 0 ? -1 : 1);
                            if (var22_12 != null) {
                                v44 = v44 <= 0 ? (Object)true : (Object)false;
                            }
                            var31_19 /* !! */  = v44;
                            v45 /* !! */  = StringDecryptor.a("\u00fd", (Object)var28_17, (long)653878600477583822L, (long)var2_2);
                            if (var22_12 != null) {
                                block81: {
                                    try {
                                        if (v45 /* !! */  > 4) break block81;
                                    }
                                    catch (MatchException v46) {
                                        throw v46;
                                    }
                                    catch (MatchException v47) {
                                        throw v47;
                                    }
                                    v45 /* !! */  = (CallSite)true;
                                    break block87;
                                }
                                v45 /* !! */  = var32_20 = (CallSite)false;
                            }
                        }
                        if (var2_2 > 0L && var22_12 != null) {
                            block82: {
                                try {
                                    if (var31_19 /* !! */  != false) break block82;
                                }
                                catch (MatchException v48) {
                                    throw v48;
                                }
                                catch (MatchException v49) {
                                    throw v49;
                                }
                                v50 /* !! */  = var32_20;
                                if (var2_2 <= 0L) break block83;
                                if (v50 /* !! */  == false) break block84;
                            }
                            this.ae = bv_.Chest;
                            this.aj = 0;
                        }
                        v53 = new Object[]{};
                        v53[0] = var24_14;
                        v54 /* !! */  = var31_19 /* !! */ ;
                        if (var2_2 < 0L) { /* pseudo: GOTO lbl247 */ }
                        if (v54 /* !! */  != false) {
                            v55 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.I>";
                        } else {
                            v54 /* !! */  = (reference)24266;
lbl247:
                            // 2 sources

                            v55 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.I>";
                        }
                        v53[1] = v55;
                        v53[2] = (int)StringDecryptor.a("\u00fd", (Object)var28_17, (long)653878600477583822L, (long)var2_2);
                        v53[3] = (double)StringDecryptor.a("\u00fd", (Object)var28_17, (long)833241514165561058L, (long)var2_2);
                        v53[4] = var29_18;
                        v53[5] = -mb_.l.player.getDeltaMovement().y;
                        v53[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)771434158921897436L, (long)var2_2);
                        v53[0] = mb_.l.player.fallDistance;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.I>", (Object)v53, (long)591913120360952470L, (long)var2_2);
                        return;
                    }
                    v56 = this;
                    v57 = var22_12;
                    if (var2_2 <= 0L) break block88;
                    if (v57 == null) break block89;
                    v58 = v56.aj + 1;
                    v50 /* !! */  = (CallSite)v58;
                    v56.aj = v58;
                }
                if (v50 /* !! */  <= false) return;
                v56 = this;
            }
            v57 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.I>";
        }
        v59 = new Object[2];
        v59[1] = var12_7;
        v59[0] = v57;
        StringDecryptor.a("\u00fd", (Object)v56, (Object)v59, (long)634883707921467451L, (long)var2_2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void J(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        gH gH2;
        block16: {
            gH2 = (gH)objectArray[0];
            l11 = (Long)objectArray[1];
            long l12 = l11 = bb ^ l11;
            long l13 = l12 ^ 0x2F8AE618E7E7L;
            long l14 = l12 ^ 0x33D9B2DCC65EL;
            l10 = l12 ^ 0x18633AEE055EL;
            long l15 = l12 ^ 0x11A494E19CB8L;
            l = l12 ^ 0x228BC0ACDD10L;
            CallSite callSite = StringDecryptor.a("r", (long)5414163096527946253L, (long)l11);
            if (this.ae != bv_.Chest) {
                return;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l14;
            objectArray2[0] = mb_.l.player.getMainHandItem();
            if (StringDecryptor.a("r", (Object)objectArray2, (long)5469179422463403378L, (long)l11) == false) {
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = l15;
                objectArray3[1] = () -> {
                    long l = bb ^ 0x999E6BD97EEL;
                    long l10 = l ^ 0x4DBC40DF06FFL;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    return "chestplate waiting: hand holds " + String.valueOf(mb_.l.player.getMainHandItem().getItem()) + ", want the chestplate in slot " + this.e(objectArray);
                };
                objectArray3[0] = "chestplate waiting: not in hand yet";
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)5631815156557545659L, (long)l11);
                return;
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l13;
            String string = s_.a(objectArray4);
            if (callSite == null) return;
            try {
                if (string == null) break block16;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            String string2 = string;
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = l15;
            objectArray5[1] = () -> "chestplate click held: " + string2;
            objectArray5[0] = "chestplate click held";
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)5631815156557545659L, (long)l11);
            return;
        }
        KeyBindingAccessor keyBindingAccessor = (KeyBindingAccessor)((Object)mb_.l.options.keyUse);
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
        this.ad = mb_.l.player.tickCount;
        this.ag = mb_.l.player.tickCount;
        this.ah = -1;
        Object[] objectArray6 = new Object[3];
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = l10;
        objectArray7[0] = this.T;
        objectArray6[0] = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)5630298958669997584L, (long)l11) != false ? String.format(Locale.ROOT, " %.2f blocks above them", mb_.l.player.getY() - this.T.getY()) : "";
        objectArray6[1] = mb_.l.player.fallDistance;
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = mb_.l.player.getDeltaMovement();
        objectArray8[0] = l;
        objectArray6[2] = StringDecryptor.a("r", (Object)objectArray8, (long)5294734618898591470L, (long)l11);
        StringDecryptor.a("\u00fd", (Object)this, (Object)"elytra: chestplate use click%s, fall distance %.2f, velocity %s", (Object)objectArray6, (long)5191738223743709868L, (long)l11);
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private void K(Object[] objectArray) {
        hc_ hc_2 = (hc_)objectArray[0];
        hc_ hc_3 = (hc_)objectArray[1];
        double d = (Double)objectArray[2];
        vo_ vo_2 = (vo_)objectArray[3];
        long l = (Long)objectArray[4];
        vp_ vp_2 = (vp_)objectArray[5];
        long l10 = (l = bb ^ l) ^ 0x347A6126BADAL;
        if (!y) {
            return;
        }
        Vec3 vec3 = this.T.getBoundingBox().getCenter().subtract(mb_.l.player.getEyePosition());
        CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{0}, (long)3236993430344960646L, (long)l);
        Object[] objectArray2 = new Object[]{};
        objectArray2[0] = this.aj;
        objectArray2[1] = 0;
        objectArray2[2] = d;
        objectArray2[3] = this.I.a(new Object[0]);
        objectArray2[4] = vec3.horizontalDistance();
        objectArray2[5] = mb_.l.player.position().distanceTo((Vec3)((Object)callSite));
        objectArray2[0] = (double)StringDecryptor.a("\u00fd", (Object)vo_2, (long)3243980344171243455L, (long)l);
        objectArray2[0] = (int)StringDecryptor.a("\u00fd", (Object)vo_2, (long)3360338386565309490L, (long)l);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = mb_.l.player.getDeltaMovement();
        objectArray3[0] = l10;
        objectArray2[0] = StringDecryptor.a("r", (Object)objectArray3, (long)3364395513513478436L, (long)l);
        objectArray2[0] = -mb_.l.player.getDeltaMovement().y;
        objectArray2[0] = mb_.l.player.fallDistance;
        objectArray2[0] = (int)StringDecryptor.a("\u00fd", (Object)vp_2, (long)3378608322305723966L, (long)l);
        objectArray2[0] = (double)StringDecryptor.a("\u00fd", (Object)vp_2, (long)3197685474356773138L, (long)l);
        objectArray2[0] = Float.valueOf(hc_2.a(new Object[0]));
        objectArray2[0] = Float.valueOf(hc_2.b(new Object[0]));
        objectArray2[0] = Float.valueOf(Mth.wrapDegrees(hc_3.a(new Object[0])));
        objectArray2[0] = Float.valueOf(hc_3.b(new Object[0]));
        objectArray2[0] = this.O.c(new Object[]{hc_2});
        objectArray2[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{this.T}, (long)3180129412766646454L, (long)l);
        objectArray2[0] = mb_.l.player.isFallFlying();
        objectArray2[0] = mb_.l.player.getItemBySlot(EquipmentSlot.CHEST).getItem();
        StringDecryptor.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.K>", (Object)objectArray2, (long)3442672722801710438L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void L(Object[] objectArray) {
        Object object;
        mb_ mb_2;
        long l;
        long l10;
        block23: {
            String string;
            block24: {
                string = (String)objectArray[0];
                l10 = (Long)objectArray[1];
                long l11 = l10 = bb ^ l10;
                long l12 = l11 ^ 0x3E8F01216911L;
                long l13 = l11 ^ 0x629923214899L;
                l = l11 ^ 0x1ED91C7C1BBBL;
                long l14 = l11 ^ 0x55090279678DL;
                CallSite callSite = StringDecryptor.a("r", (long)8729871572423208969L, (long)l10);
                StringDecryptor.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.L>", (Object)new Object[]{string}, (long)8793420384126664872L, (long)l10);
                CallSite callSite2 = callSite;
                mb_2 = this;
                if (callSite2 != null) {
                    block25: {
                        long l15;
                        long l16;
                        Object[] objectArray2;
                        mb_ mb_3;
                        block22: {
                            block21: {
                                try {
                                    if (mb_2.ae == bv_.Chest) break block21;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                mb_3 = this;
                                Object[] objectArray3 = new Object[1];
                                objectArray2 = objectArray3;
                                objectArray3[0] = l13;
                                l16 = 8833984129281345559L;
                                l15 = l10;
                                if (l10 < 0L) break block22;
                                if (StringDecryptor.a("\u00fd", (Object)mb_3, (Object)objectArray2, (long)l16, (long)l15) == false) break block21;
                                mb_2 = this;
                                object = callSite2;
                                if (l10 < 0L) break block23;
                                if (object == null) break block24;
                                Object[] objectArray4 = new Object[1];
                                objectArray2 = objectArray4;
                                objectArray4[0] = l14;
                                l16 = 8769587632342531071L;
                                l15 = l10;
                                if (l10 <= 0L) break block22;
                                if (StringDecryptor.a("\u00fd", (Object)mb_2, (Object)objectArray2, (long)l16, (long)l15) == -1) break block21;
                                if (l10 < 0L) break block25;
                                if (mb_.l.player.onGround()) break block21;
                                this.ae = bv_.Chest;
                                this.aj = 0;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.L>", (Object)new Object[0], (long)8793420384126664872L, (long)l10);
                                return;
                            }
                            mb_3 = this;
                            Object[] objectArray5 = new Object[2];
                            objectArray5[1] = l12;
                            objectArray2 = objectArray5;
                            objectArray5[0] = string;
                            l16 = 8828516480199823471L;
                            l15 = l10;
                        }
                        StringDecryptor.a("\u00fd", (Object)mb_3, (Object)objectArray2, (long)l16, (long)l15);
                    }
                    mb_2 = this;
                }
            }
            object = string;
        }
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l;
        objectArray6[0] = object;
        StringDecryptor.a("\u00fd", (Object)mb_2, (Object)objectArray6, (long)8907846706360919326L, (long)l10);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void M(Object[] objectArray) {
        block10: {
            String string = (String)objectArray[0];
            long l = (Long)objectArray[1];
            long l10 = (l = bb ^ l) ^ 0x5C71E3E01DFAL;
            CallSite callSite = StringDecryptor.a("r", (long)-7387138880736391084L, (long)l);
            bv_ bv_2 = this.ae;
            bv_ bv_3 = bv_.None;
            if (callSite != null) {
                try {
                    if (bv_2 == bv_3) break block10;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                mb_ mb_2 = this;
                bv_2 = mb_2.ae;
                bv_3 = bv_.Done;
            }
            if (bv_2 != bv_3) {
                StringDecryptor.a("\u00fd", (Object)this, (Object)"elytra: done (%s)", (Object)new Object[]{string}, (long)-7325766023751704331L, (long)l);
                this.ae = bv_.Done;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                this.ai.c(objectArray2);
                return;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean w(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = bb ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)553618135150005889L, (long)l);
        bv_ bv_2 = this.ae;
        bv_ bv_3 = bv_.None;
        if (callSite != null) {
            try {
                if (bv_2 == bv_3) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bv_2 = this.ae;
            bv_3 = bv_.Done;
        }
        if (bv_2 == bv_3) return false;
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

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
    private void N(Object[] objectArray) {
        double d;
        Object[] objectArray2;
        long l;
        long l10;
        block15: {
            LivingEntity livingEntity;
            block14: {
                block11: {
                    Object object;
                    CallSite callSite;
                    block13: {
                        LivingEntity livingEntity2;
                        block12: {
                            block10: {
                                l10 = (Long)objectArray[0];
                                l = (l10 = bb ^ l10) ^ 0x4CF62EDE1FBDL;
                                this.af = false;
                                callSite = StringDecryptor.a("r", (long)6587072301792088646L, (long)l10);
                                objectArray2 = new Object[3];
                                livingEntity2 = this.T;
                                if (callSite == null) break block12;
                                try {
                                    if (livingEntity2 != null) break block10;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                object = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.N>";
                                break block13;
                            }
                            livingEntity2 = this.T;
                        }
                        object = StringDecryptor.a("\u00fd", (Object)livingEntity2.getName(), (long)6430460578154306570L, (long)l10);
                    }
                    objectArray2[0] = object;
                    objectArray2[1] = mb_.l.player.getY();
                    livingEntity = this.T;
                    if (callSite == null) break block14;
                    try {
                        if (livingEntity != null) break block11;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    d = Double.NaN;
                    break block15;
                }
                livingEntity = this.T;
            }
            d = livingEntity.getY();
        }
        objectArray2[2] = d;
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l;
        objectArray3[1] = String.format(Locale.ROOT, "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.N>", objectArray2);
        objectArray3[0] = bx_.Strike;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)6572849466158026147L, (long)l10);
        this.V = false;
        this.W = 0;
        this.Y = 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void O(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l = bb ^ l;
        long l11 = l10 ^ 0x16F0F598EC42L;
        long l12 = l10 ^ 0x4A545E81AAC0L;
        long l13 = l10 ^ 0x1EAF1CE8E614L;
        long l14 = l10 ^ 0xBA84299AF05L;
        StringDecryptor.a("\u00fd", (Object)this, (Object)"strike over: %s", (Object)new Object[]{string}, (long)-1657457929466801569L, (long)l);
        CallSite callSite = StringDecryptor.a("r", (long)-1454174471808720130L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        StringDecryptor.a("\u00fd", (Object)this.R, (Object)objectArray2, (long)-1719278245810386871L, (long)l);
        this.O.b(new Object[0]);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l13;
        objectArray3[0] = this;
        ty_.a(objectArray3);
        CallSite callSite2 = callSite;
        mb_ mb_2 = this;
        if (callSite2 != null) {
            block6: {
                try {
                    if (!mb_2.K.a().booleanValue()) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l11;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-1661207040278594744L, (long)l);
                return;
            }
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = l14;
            objectArray5[1] = "strike ended";
            objectArray5[0] = bx_.Acquire;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-1472900701189260005L, (long)l);
            this.U = null;
            this.V = false;
            this.W = 0;
            this.X = 0;
            mb_2 = this;
        }
        mb_2.Y = 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void P(Object[] objectArray) {
        KeyBindingAccessor keyBindingAccessor;
        long l;
        long l10;
        long l11;
        long l12;
        gH gH2;
        block25: {
            long l13;
            long l14;
            long l15;
            long l16;
            block24: {
                ItemStack itemStack;
                block23: {
                    gH2 = (gH)objectArray[0];
                    l12 = (Long)objectArray[1];
                    long l17 = l12 = bb ^ l12;
                    l16 = l17 ^ 0x2D1BE6C103A2L;
                    l11 = l17 ^ 0xA432210790DL;
                    l10 = l17 ^ 0x3BC950EBB751L;
                    l15 = l17 ^ 0x1335943878FDL;
                    l14 = l17 ^ 0x1D801314E405L;
                    l = l17 ^ 0x1841D5617D42L;
                    l13 = l17 ^ 0x376C8A95A57BL;
                    itemStack = mb_.l.player.getMainHandItem();
                    CallSite callSite = StringDecryptor.a("r", (long)-5807398077718714808L, (long)l12);
                    if (callSite == null) return;
                    try {
                        if (itemStack.getItem() == Items.WIND_CHARGE) break block23;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = "charge waiting: hotbar selection";
                    objectArray2[0] = l14;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5852195359605274288L, (long)l12);
                    return;
                }
                try {
                    if (!mb_.l.player.getCooldowns().isOnCooldown(itemStack)) break block24;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = "charge waiting: cooldown";
                objectArray3[0] = l14;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-5852195359605274288L, (long)l12);
                return;
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l13;
            if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-6043262128281680351L, (long)l12) == false) {
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = "charge waiting: body turning down";
                objectArray5[0] = l14;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-5852195359605274288L, (long)l12);
                return;
            }
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l16;
            String string = s_.a(objectArray6);
            if (string != null) {
                String string2 = string;
                Object[] objectArray7 = new Object[3];
                objectArray7[2] = l15;
                objectArray7[1] = () -> "charge click held: " + string2;
                objectArray7[0] = "charge click held";
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)-6166210077106641666L, (long)l12);
                return;
            }
            keyBindingAccessor = (KeyBindingAccessor)((Object)mb_.l.options.keyUse);
            try {
                if (keyBindingAccessor.getClickCount() == 0) break block25;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            KeyBindingAccessor keyBindingAccessor2 = keyBindingAccessor;
            Object[] objectArray8 = new Object[3];
            objectArray8[2] = l15;
            objectArray8[1] = () -> "charge waiting: the use key already has " + keyBindingAccessor2.getClickCount() + " queued clicks";
            objectArray8[0] = "charge waiting: the use key is already queued";
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)-6166210077106641666L, (long)l12);
            return;
        }
        keyBindingAccessor.setClickCount(1);
        gH2.a(new Object[0]);
        this.ad = mb_.l.player.tickCount;
        Object[] objectArray9 = new Object[4];
        objectArray9[0] = Float.valueOf(mb_.l.player.getYRot());
        objectArray9[1] = Float.valueOf(mb_.l.player.getXRot());
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = l11;
        objectArray10[0] = mb_.l.hitResult;
        objectArray9[2] = s_.b(objectArray10);
        objectArray9[3] = ((MinecraftClientAccessor)((Object)mb_.l)).getItemUseCooldown();
        StringDecryptor.a("\u00fd", (Object)this, (Object)"charge click queued at %.2f/%.2f, crosshair %s, right click delay %d (the use packet line below is the proof it went out)", (Object)objectArray9, (long)-6032078048833677591L, (long)l12);
        if (this.D.a().booleanValue()) {
            Object[] objectArray11 = new Object[1];
            objectArray11[0] = l10;
            StringDecryptor.a("\u00fd", (Object)this.R, (Object)objectArray11, (long)-6163190241378526798L, (long)l12);
        }
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray12, (long)-5788795308572654498L, (long)l12);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Unable to fully structure code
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
    private void Q(Object[] objectArray) {
        Object object;
        Object[] objectArray2;
        long l;
        block28: {
            block25: {
                Object object2;
                long l10;
                gH gH2;
                block27: {
                    block26: {
                        EntityHitResult entityHitResult;
                        gH2 = (gH)objectArray[0];
                        l = (Long)objectArray[1];
                        long l11 = l = bb ^ l;
                        long l12 = l11 ^ 0x53683969F36FL;
                        l10 = l11 ^ 0x5DDDBE456F97L;
                        CallSite callSite = StringDecryptor.a("r", (long)2663239719912713690L, (long)l);
                        Minecraft minecraft = mb_.l;
                        if (callSite != null) {
                            block23: {
                                try {
                                    if (minecraft.player.getMainHandItem().getItem() instanceof AxeItem) break block23;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                Object[] objectArray3 = new Object[3];
                                objectArray3[2] = l12;
                                objectArray3[1] = () -> {
                                    long l = bb ^ 0x6ACC18683C7L;
                                    long l10 = l ^ 0x3247753D485DL;
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l10;
                                    return "axe waiting: hand holds " + String.valueOf(mb_.l.player.getMainHandItem().getItem()) + ", want the axe in slot " + this.f(objectArray);
                                };
                                objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.Q>";
                                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)2449809520467013484L, (long)l);
                                return;
                            }
                            minecraft = mb_.l;
                        }
                        object2 = minecraft.hitResult;
                        if (callSite == null) break block26;
                        if (object2 instanceof EntityHitResult && (entityHitResult = (EntityHitResult)object2).getEntity() == this.T) break block27;
                        Object[] objectArray4 = new Object[3];
                        objectArray4[2] = l12;
                        objectArray4[1] = () -> {
                            long l = bb ^ 0x7C14AD6E975CL;
                            long l10 = l ^ 0x26BD8E3FCE8CL;
                            Object[] objectArray = new Object[2];
                            objectArray[1] = l10;
                            objectArray[0] = mb_.l.hitResult;
                            return "axe waiting: crosshair on " + s_.b(objectArray);
                        };
                        objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.Q>";
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)2449809520467013484L, (long)l);
                    }
                    return;
                }
                Object object3 = object2 = (KeyBindingAccessor)((Object)mb_.l.options.keyAttack);
                if (l > 0L) {
                    block24: {
                        try {
                            if (object3.getClickCount() == 0) break block24;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray5 = new Object[2];
                        objectArray5[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.Q>";
                        objectArray5[0] = l10;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)2691625415911948994L, (long)l);
                        return;
                    }
                    object3 = object2;
                }
                object3.setClickCount(1);
                gH2.a(new Object[0]);
                this.af = true;
                this.ab = mb_.l.player.tickCount;
                this.ac = this.T.getId();
                objectArray2 = new Object[5];
                objectArray2[0] = mb_.l.player.getMainHandItem().getItem();
                try {
                    if (this.T.getItemBlockingWith() != null) break block25;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.Q>";
                break block28;
            }
            object = this.T.getItemBlockingWith().getItem();
        }
        objectArray2[1] = object;
        objectArray2[2] = mb_.l.player.getY() - this.T.getY();
        objectArray2[3] = mb_.l.player.fallDistance;
        objectArray2[4] = Float.valueOf(mb_.l.player.getAttackStrengthScale(0.5f));
        StringDecryptor.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.Q>", (Object)objectArray2, (long)2872030633478577531L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void R(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object[] v14 = new Object[0];
        Object v15 = null;
        Object v16 = null;
        Object[] v17 = new Object[0];
        Object[] v18 = new Object[0];
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object[] v28 = new Object[0];
        Object[] v29 = new Object[0];
        Object v3 = null;
        Object v30 = null;
        String v31 = null;
        Object[] v32 = new Object[0];
        Object v33 = null;
        Object v34 = null;
        Object[] v35 = new Object[0];
        Object[] v36 = new Object[0];
        Object[] v37 = new Object[0];
        Object[] v4 = new Object[0];
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object[] v8 = new Object[0];
        Object v9 = null;
        long var11_7 = 0L;
        long var13_8 = 0L;
        Object var15_9 = null;
        Object var16_10 = null;
        Object var17_11 = null;
        Object var18_12 = null;
        Object var19_16 = null;
        Object var20_15 = null;
        Object var21_14 = null;
        Object var22_13 = null;
        Object var23_17 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block87: {
            block86: {
                block85: {
                    block78: {
                        block79: {
                            block84: {
                                block77: {
                                    block76: {
                                        block83: {
                                            block81: {
                                                block82: {
                                                    var2_2 = (Long)var1_1[0];
                                                    var4_3 = (gH)var1_1[1];
                                                    v0 = var2_2 = mb_.bb ^ var2_2;
                                                    var5_4 = v0 ^ 69049953771168L;
                                                    var7_5 = v0 ^ 17654552790840L;
                                                    var9_6 = v0 ^ 33788548979648L;
                                                    var11_7 = v0 ^ 35616403939613L;
                                                    var13_8 = v0 ^ 101312511849023L;
                                                    var15_9 = StringDecryptor.a("r", (long)-3412891735290062451L, (long)var2_2);
                                                    v1 /* !! */  = mb_.l.player.getMainHandItem().getItem() instanceof MaceItem;
                                                    if (var15_9 != null) {
                                                        block74: {
                                                            try {
                                                                if (v1 /* !! */  != 0) break block74;
                                                            }
                                                            catch (MatchException v2) {
                                                                throw v2;
                                                            }
                                                            catch (MatchException v3) {
                                                                throw v3;
                                                            }
                                                            v4 = new Object[2];
                                                            v4[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.R>";
                                                            v4[0] = var9_6;
                                                            StringDecryptor.a("\u00fd", (Object)this, (Object)v4, (long)-3382818596971825515L, (long)var2_2);
                                                            return;
                                                        }
                                                        v1 /* !! */  = this.ag;
                                                    }
                                                    v5 = var15_9;
                                                    if (var2_2 < 0L) break block81;
                                                    if (v5 == null) break block82;
                                                    try {
                                                        if (v1 /* !! */  >= 0) {
                                                        }
                                                        // pseudo: GOTO lbl_1000
                                                    }
                                                    catch (MatchException v6) {
                                                        throw v6;
                                                    }
                                                    catch (MatchException v7) {
                                                        throw v7;
                                                    }
                                                    v8 = new Object[1];
                                                    v8[0] = var11_7;
                                                    v1 /* !! */  = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)v8, (long)-3234464968846122605L, (long)var2_2);
                                                }
                                                v5 = var15_9;
                                            }
                                            if (v5 != null) {
                                                // pseudo: if (v1 /* !! */  != 0) goto lbl_1000
lbl_1000:
                                                // 1 sources

                                                {
                                                    v1 /* !! */  = 1;
                                                    // pseudo: GOTO lbl53
                                                }
                                            }
                                            break block83;
lbl_1000:
                                            // 2 sources

                                            {
                                                v1 /* !! */  = 0;
                                            }
                                        }
                                        var16_10 = v1 /* !! */ ;
                                        v9 = mb_.l.player.isFallFlying();
                                        if (var15_9 != null) {
                                            block75: {
                                                try {
                                                    if (v9 == 0) break block75;
                                                }
                                                catch (MatchException v10) {
                                                    throw v10;
                                                }
                                                catch (MatchException v11) {
                                                    throw v11;
                                                }
                                                v9 = var16_10;
                                                if (var2_2 < 0L) break block76;
                                                if (v9 != 0) break block75;
                                                v14 = new Object[2];
                                                v14[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.R>";
                                                v14[0] = var9_6;
                                                StringDecryptor.a("\u00fd", (Object)this, (Object)v14, (long)-3382818596971825515L, (long)var2_2);
                                                return;
                                            }
                                            v9 = this.ag;
                                        }
                                    }
                                    if (var2_2 <= 0L) { /* pseudo: GOTO lbl88 */ }
                                    if (v9 < 0) break block77;
                                    try {
                                        v9 = mb_.l.player.tickCount - this.ag;
lbl88:
                                        // 2 sources

                                        if (v9 >= 1) break block77;
                                    }
                                    catch (MatchException v15) {
                                        throw v15;
                                    }
                                    catch (MatchException v16) {
                                        throw v16;
                                    }
                                    v17 = new Object[3];
                                    v17[2] = var7_5;
                                    // pseudo: v17[1] = (Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$clickMace$0(), ()Ljava/lang/String;)((mb_)this);
                                    v17[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.R>";
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)v17, (long)-3051123181529162949L, (long)var2_2);
                                    return;
                                }
                                v18 = new Object[1];
                                v18[0] = var5_4;
                                var17_11 = StringDecryptor.a("\u00fd", (Object)this, (Object)v18, (long)-3284547253401650903L, (long)var2_2);
                                v19 /* !! */  = StringDecryptor.a("\u00fd", (Object)var17_11, (long)-3267030551323413900L, (long)var2_2);
                                if (var15_9 == null) break block84;
                                try {
                                    if (v19 /* !! */  > true) {
                                    }
                                    // pseudo: GOTO lbl_1000
                                }
                                catch (MatchException v20) {
                                    throw v20;
                                }
                                catch (MatchException v21) {
                                    throw v21;
                                }
                                cfr_temp_0 = mb_.l.player.getY() - this.T.getY();
                                v22 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                if (v22 <= 0) lbl_1000:
                                // 2 sources

                                {
                                    v19 /* !! */  = (CallSite)true;
                                } else {
                                    v19 /* !! */  = (CallSite)false;
                                }
                            }
                            var18_12 = v19 /* !! */ ;
                            v24 = mb_.l;
                            if (var15_9 == null) break block85;
                            try {
                                if (!(v24.player.fallDistance <= this.G.a(new Object[0]))) break block78;
                            }
                            catch (MatchException v25) {
                                throw v25;
                            }
                            catch (MatchException v26) {
                                throw v26;
                            }
                            if (var2_2 < 0L || var18_12 != false) break block79;
                            var22_13 = var17_11;
                            var21_14 = this;
                            v28 = new Object[3];
                            v28[2] = var7_5;
                            // pseudo: v28[1] = (Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$clickMace$1(dev.boze.client.vp_ ), ()Ljava/lang/String;)((mb_)var21_14, (vp_)var22_13);
                            v28[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.R>";
                            StringDecryptor.a("\u00fd", (Object)this, (Object)v28, (long)-3051123181529162949L, (long)var2_2);
                            return;
                        }
                        v29 = new Object[4];
                        v29[0] = mb_.l.player.fallDistance;
                        v29[1] = this.G.a(new Object[0]);
                        v29[2] = (int)StringDecryptor.a("\u00fd", (Object)var17_11, (long)-3267030551323413900L, (long)var2_2);
                        cfr_temp_1 = mb_.l.player.fallDistance - 1.5;
                        v30 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                        if (var2_2 < 0L) { /* pseudo: GOTO lbl163 */ }
                        if (v30 > 0) {
                            v31 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.R>";
                        } else {
                            v30 = 13775;
lbl163:
                            // 2 sources

                            v31 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.R>";
                        }
                        v29[3] = v31;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.R>", (Object)v29, (long)-3202969995890448084L, (long)var2_2);
                    }
                    v24 = mb_.l;
                }
                var20_15 = v24.hitResult;
                if (var15_9 == null) break block86;
                if (var20_15 instanceof EntityHitResult && (var19_16 = (EntityHitResult)var20_15).getEntity() == this.T) break block87;
                v32 = new Object[3];
                v32[2] = var7_5;
                // pseudo: v32[1] = (Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$clickMace$2(), ()Ljava/lang/String;)();
                v32[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.R>";
                StringDecryptor.a("\u00fd", (Object)this, (Object)v32, (long)-3051123181529162949L, (long)var2_2);
            }
            return;
        }
        var20_15 = (KeyBindingAccessor)mb_.l.options.keyAttack;
        if (var2_2 >= 0L) {
            block80: {
                try {
                    if (var20_15.getClickCount() == 0) break block80;
                }
                catch (MatchException v33) {
                    throw v33;
                }
                catch (MatchException v34) {
                    throw v34;
                }
                var23_17 = var20_15;
                v35 = new Object[3];
                v35[2] = var7_5;
                // pseudo: v35[1] = (Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$clickMace$3(dev.boze.client.mixin.KeyBindingAccessor ), ()Ljava/lang/String;)((KeyBindingAccessor)var23_17);
                v35[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.R>";
                StringDecryptor.a("\u00fd", (Object)this, (Object)v35, (long)-3051123181529162949L, (long)var2_2);
                return;
            }
            var20_15.setClickCount(1);
            var4_3.a(new Object[0]);
            this.ab = mb_.l.player.tickCount;
            this.ac = this.T.getId();
            v36 = new Object[]{};
            v36[0] = mb_.l.player.fallDistance;
            v36[1] = mb_.l.player.getY();
            v36[2] = this.T.getY();
            v36[3] = Float.valueOf(mb_.l.player.getAttackStrengthScale(0.5f));
            v36[4] = mb_.l.player.isSprinting();
            v36[5] = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-3255155610475744323L, (long)var2_2);
            v36[0] = mb_.l.player.isUsingItem();
            v36[0] = mb_.l.player.isHandsBusy();
            StringDecryptor.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.R>", (Object)v36, (long)-3202969995890448084L, (long)var2_2);
            v37 = new Object[2];
            v37[1] = var13_8;
            v37[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.R>";
            StringDecryptor.a("\u00fd", (Object)this, (Object)v37, (long)-3306972949982147430L, (long)var2_2);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void S(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object[] v13 = new Object[0];
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object[] v2 = new Object[0];
        Object v21 = null;
        Object[] v22 = new Object[0];
        Object[] v3 = new Object[0];
        Object[] v4 = new Object[0];
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object[] v8 = new Object[0];
        Object v9 = null;
        long var10_6 = 0L;
        Object var12_7 = null;
        Object var13_8 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block28: {
            block24: {
                block25: {
                    var2_2 = (Long)var1_1[0];
                    v0 = var2_2 = mb_.bb ^ var2_2;
                    var4_3 = v0 ^ 111879576139951L;
                    var6_4 = v0 ^ 43926545858177L;
                    var8_5 = v0 ^ 107847032073318L;
                    var10_6 = v0 ^ 32004090078927L;
                    var12_7 = StringDecryptor.a("r", (long)3530196721232820690L, (long)var2_2);
                    v1 /* !! */  = mb_.y;
                    if (var12_7 != null) {
                        if (v1 /* !! */  == 0) {
                            return;
                        }
                        v2 = new Object[2];
                        v2[1] = var6_4;
                        v2[0] = this.T;
                        v1 /* !! */  = StringDecryptor.a("\u00fd", (Object)this, (Object)v2, (long)3890521301550472655L, (long)var2_2);
                    }
                    var13_8 = v1 /* !! */ ;
                    v3 = new Object[]{};
                    v3[0] = (int)StringDecryptor.a("\u00fd", (Object)this.P, (Object)new Object[0], (long)3472542540857705713L, (long)var2_2);
                    v4 = new Object[1];
                    v4[0] = var4_3;
                    v3[1] = StringDecryptor.a("\u00fd", (Object)this.P, (Object)v4, (long)3675920363742984434L, (long)var2_2);
                    v5 = v3;
                    v6 = v3;
                    v7 = 2;
                    if (var2_2 <= 0L) { /* pseudo: GOTO lbl42 */ }
                    v8 = new Object[2];
                    v8[1] = this.U;
                    v8[0] = var10_6;
                    v9 = StringDecryptor.a("r", (Object)v8, (long)3649484173043733809L, (long)var2_2);
                    if (var12_7 == null) break block28;
                    try {
                        v5[v7] = v9;
                        v5 = v6;
                        v6 = v6;
                        v7 = 3;
lbl42:
                        // 2 sources

                        v10 = var13_8;
                        if (var2_2 < 0L) break block24;
                        if (v10 == 0) break block25;
                    }
                    catch (MatchException v11) {
                        throw v11;
                    }
                    catch (MatchException v12) {
                        throw v12;
                    }
                    v13 = new Object[2];
                    v13[1] = this.T.position();
                    v13[0] = var10_6;
                    v9 = StringDecryptor.a("r", (Object)v13, (long)3649484173043733809L, (long)var2_2);
                    break block28;
                }
                v10 = 8138;
            }
            v9 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.S>";
        }
        v5[v7] = v9;
        v14 = v6;
        v15 = v6;
        v16 = 4;
        if (var13_8 != 0) {
            block26: {
                try {
                    v17 = this.U;
                    if (var12_7 == null) break block26;
                }
                catch (MatchException v18) {
                    throw v18;
                }
                catch (MatchException v19) {
                    throw v19;
                }
                if (v17 == null) { /* pseudo: break block27 */ }
                v17 = this.U;
            }
            v21 = v17.distanceTo(this.T.position());
        } else {
            v21 = NaN;
        }
        if (var2_2 >= 0L) {
            v14[v16] = v21;
            v14 = v15;
            v15 = v15;
            v16 = 5;
            v21 = var13_8 != 0 ? (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{this.T}, (long)3474315714141576355L, (long)var2_2) : NaN;
        }
        if (var2_2 >= 0L) {
            v14[v16] = v21;
            v14 = v15;
            v15 = v15;
            v16 = 0;
            v21 = var13_8 != 0 ? this.T.position().subtract(mb_.l.player.position()).horizontalDistance() : NaN;
        }
        v14[v16] = v21;
        v22 = new Object[1];
        v22[0] = var8_5;
        v15[0] = (boolean)StringDecryptor.a("\u00fd", (Object)this.P, (Object)v22, (long)3469858121339076657L, (long)var2_2);
        StringDecryptor.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.S>", (Object)v15, (long)3734607758046579059L, (long)var2_2);
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(LivingEntity livingEntity) {
        boolean bl;
        long l;
        block15: {
            mb_ mb_2;
            long l10;
            long l11 = l10 = bb ^ 0x5FD1672B719FL;
            long l12 = l11 ^ 0x15C95C5DB059L;
            l = l11 ^ 0x1BFCD2E5E17L;
            String string = bw_.b();
            try {
                mb_2 = this;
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
                Object[] objectArray = new Object[2];
                objectArray[1] = l12;
                objectArray[0] = livingEntity;
                if (mb_2.q(objectArray)) break block15;
                return false;
            }
        }
        try {
            if (this.S == bx_.Strike) {
                return true;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            bl = livingEntity.isInWater();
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
        Object[] objectArray = new Object[2];
        objectArray[1] = livingEntity;
        objectArray[0] = l;
        try {
            if (!va_.a(objectArray)) return false;
            return true;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean q(Object[] objectArray) {
        boolean bl;
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = bb ^ l) ^ 0x362086B52B7CL;
        CallSite callSite = StringDecryptor.a("r", (long)-4093497285420823009L, (long)l);
        LivingEntity livingEntity2 = livingEntity;
        if (callSite != null) {
            if (livingEntity2 == null) return false;
            livingEntity2 = livingEntity;
        }
        if (l > 0L && callSite != null) {
            try {
                if (!livingEntity2.isAlive()) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            livingEntity2 = livingEntity;
        }
        if (livingEntity2.level() != mb_.l.level) return false;
        try {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = livingEntity;
            objectArray2[0] = l10;
            bl = this.N.b(objectArray2);
            if (callSite == null) return bl;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!bl) return false;
        return true;
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void T(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = bb ^ l;
        long l11 = l10 ^ 0x5C13DAFC9F75L;
        long l12 = l10 ^ 0x1032BB375A93L;
        long l13 = l10 ^ 0x2D2B2ABF0E04L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-3137230071756947108L, (long)l);
        CallSite callSite2 = StringDecryptor.a("r", (long)-3163853898718749384L, (long)l);
        if (callSite2 != null) {
            block6: {
                try {
                    if (callSite != -1) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.T>";
                objectArray3[0] = l11;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-3046523792783199712L, (long)l);
                return;
            }
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = l13;
            objectArray4[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.T>";
            objectArray4[0] = (int)callSite;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-3065322562843157305L, (long)l);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void U(Object[] objectArray) {
        Object object;
        Object object2;
        CallSite callSite;
        long l;
        long l10;
        long l11;
        String string;
        block29: {
            Module module;
            block28: {
                block27: {
                    int n = (Integer)objectArray[0];
                    string = (String)objectArray[1];
                    l11 = (Long)objectArray[2];
                    long l12 = l11 = bb ^ l11;
                    l10 = l12 ^ 0x66A0EC6584C5L;
                    long l13 = l12 ^ 0x2BED1B82F213L;
                    l = l12 ^ 0x2A8AC17B31C2L;
                    callSite = StringDecryptor.a("r", (long)6007678357709773424L, (long)l11);
                    int n10 = n;
                    if (callSite != null) {
                        try {
                            if (n10 == -1) {
                                return;
                            }
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray2 = new Object[4];
                        objectArray2[3] = n;
                        objectArray2[2] = l13;
                        objectArray2[1] = 49;
                        objectArray2[0] = this;
                        n10 = ty_.a(objectArray2) ? 1 : 0;
                    }
                    if (n10 != 0) {
                        this.Y = 0;
                        return;
                    }
                    module = ty_.a(new Object[0]);
                    if (callSite == null) break block28;
                    try {
                        if (module != null) break block27;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    object2 = "no owner";
                    break block29;
                }
                module = ty_.a(new Object[0]);
            }
            object2 = StringDecryptor.a("\u00fd", (Object)module, (long)5954367134734188738L, (long)l11);
        }
        Object object3 = object = object2;
        String string2 = string;
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l10;
        objectArray3[1] = () -> mb_.lambda$select$0(string2, (String)object3);
        objectArray3[0] = "hotbar refused for the " + string;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)6220963190050789574L, (long)l11);
        mb_ mb_2 = this;
        if (callSite != null) {
            try {
                if (++mb_2.Y <= 3) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            mb_2 = this;
        }
        if (callSite != null) {
            try {
                if (mb_2.S != bx_.Strike) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            mb_2 = this;
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l;
        objectArray4[0] = "hotbar held by " + (String)object;
        StringDecryptor.a("\u00fd", (Object)mb_2, (Object)objectArray4, (long)5901460651208970087L, (long)l11);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private void V(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = bb ^ l) ^ 0xCF117ABD46L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = new un_((String)((Object)StringDecryptor.a("\u00fd", (Object)this, (long)-4961157727377004218L, (long)l)), string, dv_.WARNING, dR.Yellow);
        uq_.a(objectArray2);
    }

    private void W(Object[] objectArray) {
        bx_ bx_2 = (bx_)((Object)objectArray[0]);
        String string = (String)objectArray[1];
        long l = (Long)objectArray[2];
        l = bb ^ l;
        StringDecryptor.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.W>", (Object)new Object[]{this.S, bx_2, string}, (long)-3551488190547676138L, (long)l);
        this.S = bx_2;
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

    // removed duplicate method

    private void X(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l10 = (l = bb ^ l) ^ 0x17981C2615B4L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l10;
        // pseudo: objectArray2[1] = (Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$note$0(java.lang.String ), ()Ljava/lang/String;)((String)string);
        objectArray2[0] = string;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-4097083552477115977L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void Y(Object[] objectArray) {
        long l;
        Supplier supplier;
        String string;
        block16: {
            block19: {
                Object object;
                mb_ mb_2;
                block17: {
                    block18: {
                        string = (String)objectArray[0];
                        supplier = (Supplier)objectArray[1];
                        l = (Long)objectArray[2];
                        l = bb ^ l;
                        CallSite callSite = StringDecryptor.a("r", (long)6833913571709605881L, (long)l);
                        int n = y;
                        if (callSite != null) {
                            if (n == 0) {
                                return;
                            }
                            n = string.equals(this.Z);
                        }
                        if (callSite != null) {
                            try {
                                if (n == 0) break block16;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            ++this.aa;
                            mb_2 = this;
                            object = callSite;
                            if (l < 0L) break block17;
                            if (object == null) break block18;
                            n = mb_2.aa % 0;
                        }
                        if (n != 0) break block19;
                        mb_2 = this;
                    }
                    object = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.Y>";
                }
                StringDecryptor.a("\u00fd", (Object)mb_2, (Object)object, (Object)new Object[]{supplier.get(), this.aa}, (long)6771385109060036440L, (long)l);
            }
            return;
        }
        this.Z = string;
        this.aa = 1;
        StringDecryptor.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb_.Y>", (Object)new Object[]{supplier.get()}, (long)6771385109060036440L, (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void a(String string, Object[] objectArray) {
        block5: {
            long l = bb ^ 0x2077557872E2L;
            try {
                if (!y) return;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (mb_.l.player != null) break block5;
            return;
        }
        String string2 = String.format(Locale.ROOT, string, objectArray);
        int n = mb_.l.player.tickCount;
        String string3 = this.c;
        System.out.println("[" + string3 + " @" + n + "] " + string2);
    }

    private static /* synthetic */ String lambda$select$0(String string, String string2) {
        int n = ty_.a(new Object[0]);
        String string3 = string2;
        String string4 = string;
        return "hotbar refused for the " + string4 + ": " + string3 + " holds it, priority " + n + " over 49";
    }

    private static /* synthetic */ String lambda$clickMace$3(KeyBindingAccessor keyBindingAccessor) {
        return "smash waiting: the attack key already has " + keyBindingAccessor.getClickCount() + " queued clicks";
    }

    private static /* synthetic */ String lambda$clickMace$2() {
        long l = bb ^ 0x1881F3245277L;
        long l10 = l ^ 0x4228D0750BA7L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = mb_.l.hitResult;
        return "smash waiting: crosshair on " + s_.b(objectArray);
    }

    private /* synthetic */ String lambda$clickMace$1(vp_ vp_2) {
        long l = bb ^ 0x3CAD8CDE0191L;
        Object[] objectArray = new Object[3];
        objectArray[0] = mb_.l.player.fallDistance;
        objectArray[1] = this.G.a(new Object[0]);
        objectArray[2] = vp_2.i();
        return String.format(Locale.ROOT, "smash waiting: fall distance %.2f is not past MinFall %.2f, the fall has %dt left", objectArray);
    }

    private /* synthetic */ String lambda$clickMace$0() {
        return "smash waiting: " + (mb_.l.player.tickCount - this.ag) + "t since the chestplate click, need 1";
    }

    private /* synthetic */ String lambda$tickAcquire$2(double d, Vec3 vec3) {
        long l = bb ^ 0x76CFE070D6E9L;
        Object[] objectArray = new Object[6];
        objectArray[0] = d;
        objectArray[1] = this.C.a(new Object[0]);
        objectArray[2] = this.T.position().subtract(mb_.l.player.position()).horizontalDistance();
        objectArray[3] = this.d(new Object[]{this.T});
        objectArray[4] = Math.min(20, 20);
        objectArray[5] = vec3.distanceTo(this.T.position());
        return String.format(Locale.ROOT, "wind waiting: target is outside Radius (%.2f > %.2f; they are %.2fb away now, moving %.3f b/t, the %dt lead puts them %.2fb from there)", objectArray);
    }

    private static /* synthetic */ String lambda$onInteract$1() {
        return "click skipped: " + mb_.l.gui.screen().getClass().getSimpleName() + " is open, vanilla input is suppressed";
    }

    private /* synthetic */ String lambda$onInteract$0() {
        long l = bb ^ 0x6DCBBE7AC441L;
        long l10 = l ^ 0x111ADD31EA63L;
        int n = (int)(l10 >>> 48);
        int n10 = (int)(l10 << 16 >>> 48);
        int n11 = (int)(l10 << 32 >>> 32);
        Object[] objectArray = new Object[3];
        objectArray[2] = n11;
        objectArray[1] = (int)((char)n10);
        objectArray[0] = (int)((short)n);
        return "click skipped: " + this.c(objectArray);
    }

    private static /* synthetic */ boolean lambda$onHandleInput$0(ItemStack itemStack) {
        boolean bl;
        long l = bb ^ 0x3B59979E2921L;
        try {
            bl = itemStack.getItem() == Items.WIND_CHARGE;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    static {
        bb = 27683665381708L;
        fb = new HashMap(13);
        x = new mb_();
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

