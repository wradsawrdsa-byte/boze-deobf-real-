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
import dev.boze.client.Option;
import dev.boze.client.PrePlayerTickEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.a__;
import dev.boze.client.b8;
import dev.boze.client.bF;
import dev.boze.client.bG;
import dev.boze.client.bH;
import dev.boze.client.bI;
import dev.boze.client.bJ;
import dev.boze.client.dJ;
import dev.boze.client.dR;
import dev.boze.client.dv_;
import dev.boze.client.f0;
import dev.boze.client.f1;
import dev.boze.client.f3;
import dev.boze.client.gE;
import dev.boze.client.gH;
import dev.boze.client.lM;
import dev.boze.client.lc_;
import dev.boze.client.lg_;
import dev.boze.client.lj_;
import dev.boze.client.m1;
import dev.boze.client.mb_;
import dev.boze.client.mc_;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.nJ;
import dev.boze.client.nz_;
import dev.boze.client.pd_;
import dev.boze.client.r1;
import dev.boze.client.rI;
import dev.boze.client.rP;
import dev.boze.client.rv_;
import dev.boze.client.s_;
import dev.boze.client.tP;
import dev.boze.client.tl_;
import dev.boze.client.tm_;
import dev.boze.client.ts_;
import dev.boze.client.tt_;
import dev.boze.client.tv_;
import dev.boze.client.ty_;
import dev.boze.client.un_;
import dev.boze.client.uq_;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.lang.invoke.CallSite;
import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.phys.Vec2;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class mh_
extends Module {
    public static final mh_ x;
    private final ModeOption y;
    private final ModeOption z;
    private final BooleanOption A;
    private final BooleanOption B;
    private final rI C;
    private final BooleanOption D;
    private final IntOption E;
    private final rP F;
    private final BooleanOption G;
    private final BooleanOption H;
    private final BooleanOption I;
    private final ModeOption J;
    private final BooleanOption K;
    private final BooleanOption L;
    private final rv_ M;
    private final rv_ N;
    private final rv_ O;
    private final DoubleOption P;
    private final ModeOption Q;
    private final ModeOption R;
    private final ModeOption S;
    private final ModeOption T;
    private final BooleanOption U;
    public final ModeOption V;
    public final BooleanOption W;
    private final Timer X;
    private boolean Y;
    private Vec2 Z;
    private long aa;
    public boolean ab;
    private final Timer ac;
    private final Timer ad;
    private final Timer ae;
    private boolean af;
    private boolean ag;
    private boolean ah;
    private boolean ai;
    private boolean aj;
    private boolean ak;
    private boolean al;
    private int am;
    private int an;
    private final Timer ao;
    private final EnumSet ap;
    private int aq;
    private int ar;
    private boolean as;
    public final Object2IntMap at;
    private final pd_[] au;
    private final pd_ av;
    private final pd_ aw;
    private final pd_ ax;
    private final pd_ ay;
    private int az;
    private boolean aA;
    private boolean aB;
    private boolean aC;
    private final Timer aD;
    private final Timer aE;
    private int aF;
    private Boolean aG;
    private static final long bb;
    private static final Map fb;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = bb ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-4271756720001612136L, (long)l);
        Enum enum_ = this.J.a();
        bG bG2 = bG.Auto;
        if (callSite != null) {
            try {
                if (enum_ == bG2) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            enum_ = this.J.a();
            bG2 = bG.Silent;
        }
        if (enum_ == bG2) return true;
        return false;
    }

    // removed duplicate method

    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = bb ^ l;
        boolean bl = this.V.a() != bI.Off;
        return bl;
    }

    // removed duplicate method

    /*
     * Exception decompiling
     */
    private boolean c(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [33[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
    // removed duplicate method

    public mh_() {
        long l;
        long l10 = l = bb ^ 0x6313D0CA68CDL;
        long l11 = l10 ^ 0x63E93C740849L;
        long l12 = l10 ^ 0x579E074A3FACL;
        long l13 = l10 ^ 0x21AC1E47D359L;
        super("AutoArmor", "Automatically equips armor\n", ModuleCategory.Misc, l13);
        this.y = new ModeOption("Mode", bH.Anarchy, "Mode for auto armor", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = bb ^ 0x480F9AAA1B88L;
                    long l10 = l ^ 0x27A719F187D1L;
                    String string = b8.b();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l10;
                        if (lc_.x.b(objectArray)) break block2;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block3;
                }
                bl = false;
            }
            return bl;
        });
        this.z = new ModeOption("Elytra", bF.ElytraFly, "Mode to wear on Elytra instead of Chestplate\n - Off: Always wear Chestplate\n - DoubleJump: Wear Elytra on double jump\n - Bind: Wear Elytra on bind press\n - ElytraFly: Wear Elytra when ElytraFly enabled\n - Always: Always wear Elytra\nDoubleJump/Bind will toggle off if you press jump/bind again\nDoubleJump will take off automatically for you\nDoubleJump also acts as ElytraFly\nOn Ghost with HotbarSwap,\nthe counterpart (chestplate or elytra) must be in the hotbar\n");
        this.A = new BooleanOption("BindState", false, "Bind state", () -> false);
        this.B = new BooleanOption("AwaitLanding", false, "Await landing before swapping from Elytra", () -> {
            boolean bl;
            long l = bb ^ 0x57AA31EA365AL;
            try {
                bl = this.z.a() == bF.ElytraFly;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.C = new rI("Swap", tl_.a(new Object[0]), "Key to swap chest armor", () -> {
            boolean bl;
            long l = bb ^ 0x1FCEFADCF415L;
            try {
                bl = this.z.a() == bF.Bind;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.D = new BooleanOption("Notify", false, "Notify when switching between elytra and chestplate", () -> {
            bF bF2;
            Enum enum_;
            long l = bb ^ 0xCFA8BFFD290L;
            String string = b8.b();
            try {
                enum_ = this.z.a();
                bF2 = bF.Off;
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
                if (enum_ == bF2) return false;
            }
            try {
                if (this.z.a() == bF.Always) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.E = new IntOption("Interval", 0, 0, 5, 1, "Interval for equipping armor", () -> {
            boolean bl;
            long l = bb ^ 0x3AB163B1FF65L;
            long l10 = l ^ 0x1ECE64CEC54CL;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == bH.Anarchy;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.F = new rP("Cancel", "What to cancel when swapping\nThis is not necessary on most servers", () -> {
            boolean bl;
            long l = bb ^ 0x129AC83D6706L;
            long l10 = l ^ 0x36E5CF425D2FL;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == bH.Anarchy;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.G = new BooleanOption("Movement", false, l11, "Cancel movement when swapping", (Option)this.F);
        this.H = new BooleanOption("Eating", false, l11, "Cancel eating when swapping", (Option)this.F);
        this.I = new BooleanOption("Attacks", false, l11, "Cancel attacks when swapping", (Option)this.F);
        this.J = new ModeOption("Inventory", bG.Await, "How to handle inventory\n - Await: Wait for inventory to be open\n - Auto: Automatically open and close inventory\n - Silent: Auto, but hides inventory screen\n", () -> {
            boolean bl;
            long l = bb ^ 0x1749383F331L;
            long l10 = l ^ 0x250B94FCC918L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == bH.Ghost;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.K = new BooleanOption("HotbarSwap", true, "Swap from hotbar by right-clicking", l12, () -> {
            boolean bl;
            long l = bb ^ 0x4B5B86848B50L;
            long l10 = l ^ 0x6F2481FBB179L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == bH.Ghost;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.J);
        this.L = new BooleanOption("KeepMovement", false, "Keep movement after swapping\nSlightly increases chances of getting detected\n", () -> {
            mh_ mh_2;
            long l;
            long l10 = l = bb ^ 0x430D2681B12EL;
            long l11 = l10 ^ 0x677221FE8B07L;
            long l12 = l10 ^ 0x1470205972A8L;
            String string = b8.b();
            try {
                mh_2 = this;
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
                if (mh_2.a(objectArray) != bH.Ghost) return false;
            }
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                if (!this.a(objectArray)) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.M = new rv_("OpenDelay", new double[]{0.1, 0.3}, 0.0, 1.0, 0.01, "Delay in seconds before opening inventory", () -> {
            mh_ mh_2;
            long l;
            long l10 = l = bb ^ 0x33F6D995721FL;
            long l11 = l10 ^ 0x1789DEEA4836L;
            long l12 = l10 ^ 0x648BDF4DB199L;
            String string = b8.b();
            try {
                mh_2 = this;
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
                if (mh_2.a(objectArray) != bH.Ghost) return false;
            }
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                if (!this.a(objectArray)) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.N = new rv_("SwapDelay", new double[]{0.2, 0.4}, 0.0, 1.0, 0.01, "Delay in seconds before swapping item", () -> {
            boolean bl;
            long l = bb ^ 0x364D9984CCD8L;
            long l10 = l ^ 0x12329EFBF6F1L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == bH.Ghost;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.O = new rv_("CloseDelay", new double[]{0.15, 0.3}, 0.0, 1.0, 0.01, "Delay in seconds before closing inventory", () -> {
            mh_ mh_2;
            long l;
            long l10 = l = bb ^ 0x211E216BDA3BL;
            long l11 = l10 ^ 0x5612614E012L;
            long l12 = l10 ^ 0x766327B319BDL;
            String string = b8.b();
            try {
                mh_2 = this;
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
                if (mh_2.a(objectArray) != bH.Ghost) return false;
            }
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                if (!this.a(objectArray)) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.P = new DoubleOption("RandomDelay", 0.25, 0.0, 1.0, 0.01, "Extra random delay, scaled by mouse delta between two slots", () -> {
            boolean bl;
            long l = bb ^ 0x3E0EC58FF5AEL;
            long l10 = l ^ 0x1A71C2F0CF87L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == bH.Ghost;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.Q = new ModeOption("PreferHead", bJ.Prot, "Protection preference for head");
        this.R = new ModeOption("PreferChest", bJ.Prot, "Protection preference for chest");
        this.S = new ModeOption("PreferLegs", bJ.Blast, "Protection preference for legs");
        this.T = new ModeOption("PreferFeet", bJ.Prot, "Protection preference for feet");
        this.U = new BooleanOption("NetherGold", false, "Prefer gold armor in the Nether to avoid Piglin aggression");
        this.V = new ModeOption("Preserve", bI.Off, "Take off armor pieces if they're about to break\n - Smart: Only if a replacement exists in inventory\n - Strict: Always remove, even if it's the last piece\n", () -> {
            boolean bl;
            long l = bb ^ 0x19982061D5E8L;
            long l10 = l ^ 0x3DE7271EEFC1L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == bH.Anarchy;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.W = new BooleanOption("AvoidBinding", true, "Avoid the binding curse");
        this.X = new Timer();
        this.Y = true;
        this.Z = null;
        this.aa = 0L;
        this.ab = false;
        this.ac = new Timer();
        this.ad = new Timer();
        this.ae = new Timer();
        this.af = false;
        this.ag = false;
        this.ah = false;
        this.ai = false;
        this.aj = false;
        this.ak = false;
        this.al = false;
        this.am = -1;
        this.an = -1;
        this.ao = new Timer();
        this.ap = EnumSet.noneOf(EquipmentSlot.class);
        this.aq = -1;
        this.ar = -1;
        this.as = false;
        this.at = new Object2IntOpenHashMap();
        this.au = new pd_[4];
        this.av = new pd_(this, EquipmentSlot.HEAD);
        this.aw = new pd_(this, EquipmentSlot.CHEST);
        this.ax = new pd_(this, EquipmentSlot.LEGS);
        this.ay = new pd_(this, EquipmentSlot.FEET);
        this.az = 0;
        this.aA = false;
        this.aB = false;
        this.aC = false;
        this.aD = new Timer();
        this.aE = new Timer();
        this.aF = 0;
        this.aG = null;
        this.au[0] = this.av;
        this.au[1] = this.aw;
        this.au[2] = this.ax;
        this.au[3] = this.ay;
        this.p = true;
    }

    @Override
    public boolean n(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l ^ 0L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = bl;
        return super.n(objectArray2);
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.az = 0;
        this.X.a(new Object[0]);
        this.Y = true;
        this.Z = null;
        this.aa = 0L;
        this.af = false;
        this.ab = false;
        this.am = -1;
        this.an = -1;
        this.aq = -1;
        this.ar = -1;
        this.as = false;
        this.aB = false;
        this.aC = false;
        this.aF = 0;
        this.aD.a(new Object[0]);
        this.aE.a(new Object[0]);
        this.aG = null;
    }

    @Override
    public void l() {
        long l = bb ^ 0x41F9B9467BD8L;
        long l10 = l ^ 0x65DB81FF0AB3L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = this;
        ty_.a(objectArray);
        this.am = -1;
        this.an = -1;
        this.aq = -1;
        this.ar = -1;
        this.as = false;
    }

    // removed duplicate method
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean d(Object[] objectArray) {
        Object object;
        block21: {
            long l = (Long)objectArray[0];
            long l10 = l = bb ^ l;
            long l11 = l10 ^ 0x46DD6D9574F5L;
            long l12 = l10 ^ 0x6F427F4F164DL;
            long l13 = l10 ^ 0x5C1EE70C485DL;
            CallSite callSite = StringDecryptor.a("r", (long)4294663379853932982L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)lM.x, (Object)new Object[0], (long)4195010874639651754L, (long)l);
            if (callSite == null) return (boolean)object;
            try {
                if (object != false) break block21;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l13;
            CallSite callSite2 = StringDecryptor.a("r", (Object)objectArray2, (long)4103381581472232499L, (long)l);
            if (callSite2 != false) break block21;
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l11;
            CallSite callSite3 = StringDecryptor.a("\u00fd", (Object)mc_.x, (Object)objectArray3, (long)4301264846084035136L, (long)l);
            if (callSite3 != false) break block21;
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l12;
            CallSite callSite4 = StringDecryptor.a("\u00fd", (Object)mb_.x, (Object)objectArray4, (long)4233525731352631515L, (long)l);
            if (callSite4 == false) {
                object = false;
                return (boolean)object;
            }
        }
        object = true;
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(f0 f02) {
        block16: {
            mh_ mh_2;
            long l;
            long l10 = l = bb ^ 0x44BB2177D346L;
            long l11 = l10 ^ 0x6D7E1DC6A48BL;
            long l12 = l10 ^ 0x37FC2FECDF42L;
            long l13 = l10 ^ 0x75A504EE1959L;
            String string = b8.b();
            try {
                mh_2 = this;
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
                if (mh_2.a(new Object[0]) != bF.Bind) break block16;
            }
            try {
                Object[] objectArray = new Object[3];
                objectArray[2] = f02.d;
                objectArray[1] = true;
                objectArray[0] = l12;
                if (!this.C.a(new Object[0]).b(objectArray)) break block16;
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
                        try {
                            throw new RuntimeException(matchException4);
                        }
                        catch (MatchException matchException5) {
                            throw new RuntimeException(matchException5);
                        }
                    }
                }
            }
            {
                if (f02.g != dJ.Press || mh_.l.gui.screen() != null) break block16;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = !this.A.a().booleanValue();
            objectArray[0] = l13;
            this.A.a(objectArray);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l11;
            this.a(objectArray2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(f1 f12) {
        block16: {
            mh_ mh_2;
            long l;
            long l10 = l = bb ^ 0x1446357AC577L;
            long l11 = l10 ^ 0x3D8309CBB2BAL;
            long l12 = l10 ^ 0x67013BE1C973L;
            long l13 = l10 ^ 0x255810E30F68L;
            String string = b8.b();
            try {
                mh_2 = this;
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
                if (mh_2.a(new Object[0]) != bF.Bind) break block16;
            }
            try {
                Object[] objectArray = new Object[3];
                objectArray[2] = f12.d;
                objectArray[1] = false;
                objectArray[0] = l12;
                if (!this.C.a(new Object[0]).b(objectArray)) break block16;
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
                        try {
                            throw new RuntimeException(matchException4);
                        }
                        catch (MatchException matchException5) {
                            throw new RuntimeException(matchException5);
                        }
                    }
                }
            }
            {
                if (f12.f != dJ.Press || mh_.l.gui.screen() != null) break block16;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = !this.A.a().booleanValue();
            objectArray[0] = l13;
            this.A.a(objectArray);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l11;
            this.a(objectArray2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void b(f0 f02) {
        long l = bb ^ 0x33C1EE49158AL;
        long l10 = l ^ 0x5198F763621EL;
        try {
            if (nz_.x.m(new Object[0])) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (this.a(new Object[0]) != bF.DoubleJump) return;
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
            if (!mh_.l.options.keyJump.matches(f02.f)) return;
            if (f02.g != dJ.Press) return;
        }
        if (mh_.l.gui.screen() != null) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        this.d(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void b(f1 f12) {
        long l = bb ^ 0x2D3ABFBB9BEDL;
        long l10 = l ^ 0x4F63A691EC79L;
        try {
            if (nz_.x.m(new Object[0])) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (this.a(new Object[0]) != bF.DoubleJump) return;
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
            if (!mh_.l.options.keyJump.matchesMouse(new MouseButtonEvent(0.0, 0.0, f12.e))) return;
            if (f12.f != dJ.Press) return;
        }
        if (mh_.l.gui.screen() != null) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        this.d(objectArray);
    }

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
    @EventHandler
    public void a(f3 var1_1) {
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

    private void e(Object[] objectArray) {
        Vec2 vec2;
        Vec2 vec22;
        f3 f32 = (f3)objectArray[0];
        int n = (Integer)objectArray[1];
        long l = (Long)objectArray[2];
        ContainerInput containerInput = (ContainerInput)((Object)objectArray[3]);
        long l10 = (l = bb ^ l) ^ 0x183F5D32FE51L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = mh_.l.player.containerMenu.getSlot(n);
        objectArray2[1] = l10;
        objectArray2[0] = null;
        Vec2 vec23 = tv_.a(objectArray2);
        Vec2 vec24 = vec22;
        Vec2 vec25 = vec22;
        float f = this.P.a(new Object[0]) == 0.0 ? 0.0f : (float)ThreadLocalRandom.current().nextDouble(-this.P.a(new Object[0]).doubleValue() * 30.0, this.P.a(new Object[0]) * 30.0);
        vec24(f, this.P.a(new Object[0]) == 0.0 ? 0.0f : (float)ThreadLocalRandom.current().nextDouble(-this.P.a(new Object[0]).doubleValue() * 30.0, this.P.a(new Object[0]) * 30.0));
        this.Z = vec2 = vec23.add(vec25);
        mh_.l.gameMode.handleContainerInput(mh_.l.player.containerMenu.containerId, n, 0, containerInput, mh_.l.player);
        this.N.e(new Object[0]);
        this.ad.a(new Object[0]);
        this.ae.a(new Object[0]);
        f32.b(new Object[]{true});
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gE var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object[] v10 = new Object[0];
        Object v11 = null;
        Object[] v12 = new Object[0];
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object[] v17 = new Object[0];
        Object[] v18 = new Object[0];
        Object[] v19 = new Object[0];
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        long var10_6 = 0L;
        long var12_7 = 0L;
        Object var14_8 = null;
        Object var15_9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block45: {
            block44: {
                block43: {
                    v0 = var2_2 = mh_.bb ^ 136167559378890L;
                    var4_3 = v0 ^ 105509155292833L;
                    var6_4 = v0 ^ 108204798644563L;
                    var8_5 = v0 ^ 89610007387127L;
                    var10_6 = v0 ^ 97927915858472L;
                    var12_7 = v0 ^ 81336923982697L;
                    var14_8 = b8.b();
                    try {
                        v1 = new Object[1];
                        v1[0] = var12_7;
                        v2 = this.e(v1);
                    }
                    catch (MatchException v3) {
                        try {
                            throw new RuntimeException(v3);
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
                                        try {
                                            throw new RuntimeException(v7);
                                        }
                                        catch (MatchException v8) {
                                            throw new RuntimeException(v8);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    {
                        if (v2) break block43;
                        // pseudo: if (this.aq != -1) goto lbl35
                    }
lbl_1000:
                    // 1 sources

                    {
                        if (this.ar == -1) return;
                    }
lbl35:
                    // 2 sources

                    this.aq = -1;
                    this.ar = -1;
                    v9 = new Object[2];
                    v9[1] = var4_3;
                    v9[0] = this;
                    ty_.a(v9);
                    return;
                }
                v10 = new Object[2];
                v10[1] = this.N.d(new Object[0]) * 1000.0;
                v10[0] = var8_5;
                try {
                    if (!this.ao.a(v10)) {
                        return;
                    }
                }
                catch (MatchException v11) {
                    throw new RuntimeException(v11);
                }
                v12 = new Object[1];
                v12[0] = var6_4;
                this.aq = this.b(v12);
                try {
                    try {
                        if (this.aq != -1) break block44;
                    }
                    catch (MatchException v13) {
                        throw new RuntimeException(v13);
                    }
                }
                catch (MatchException v14) {
                    try {
                        throw new RuntimeException(v14);
                    }
                    catch (MatchException v15) {
                        try {
                            throw new RuntimeException(v15);
                        }
                        catch (MatchException v16) {
                            throw new RuntimeException(v16);
                        }
                    }
                }
                {
                    if (this.ar == -1) return;
                }
                v17 = new Object[4];
                v17[3] = this.ar;
                v17[2] = var10_6;
                v17[1] = 45;
                v17[0] = this;
                ty_.a(v17);
                this.ar = -1;
                v18 = new Object[2];
                v18[1] = var4_3;
                v18[0] = this;
                ty_.a(v18);
                this.N.e(new Object[0]);
                this.ao.a(new Object[0]);
                return;
            }
            var15_9 = mh_.l.player.getInventory().getSelectedSlot();
            try {
                v19 = new Object[4];
                v19[3] = this.aq;
                v19[2] = var10_6;
                v19[1] = 45;
                v19[0] = this;
                v20 = ty_.a(v19);
            }
            catch (MatchException v21) {
                try {
                    throw new RuntimeException(v21);
                }
                catch (MatchException v22) {
                    throw new RuntimeException(v22);
                }
            }
            {
                if (v20) break block45;
            }
            this.aq = -1;
            return;
        }
        try {
            v23 = -1;
        }
        catch (MatchException v24) {
            try {
                throw new RuntimeException(v24);
            }
            catch (MatchException v25) {
                throw new RuntimeException(v25);
            }
        }
        {
            if (this.ar != v23) return;
        }
        try {
            if (var15_9 == this.aq) return;
            this.ar = var15_9;
            return;
        }
        catch (MatchException v26) {
            throw new RuntimeException(v26);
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
    public void a(gH var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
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
        Object v23 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object[] v7 = new Object[0];
        Object v8 = null;
        Object v9 = null;
        Object var10_7 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        Object var9_6 = null;
        block43: {
            block42: {
                v0 = var2_2 = mh_.bb ^ 75889381009975L;
                var4_3 = v0 ^ 22684929112668L;
                var6_4 = v0 ^ 131027086300820L;
                var8_5 = b8.b();
                try {
                    v1 = var1_1;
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
                    if (v1.b != a__.Vanilla) return;
                }
                v4 = var1_1;
                try {
                    if (v4.f(new Object[0])) {
                        return;
                    }
                }
                catch (MatchException v5) {
                    throw new RuntimeException(v5);
                }
                try {
                    try {
                        if (this.aq == -1) return;
                    }
                    catch (MatchException v6) {
                        throw new RuntimeException(v6);
                    }
                    v7 = new Object[1];
                    v7[0] = var6_4;
                    v8 = this.e(v7);
                }
                catch (MatchException v9) {
                    throw new RuntimeException(v9);
                }
                try {
                    if (!v8) {
                        return;
                    }
                }
                catch (MatchException v10) {
                    throw new RuntimeException(v10);
                }
                try {
                    v11 = mh_.l.player.getInventory().getSelectedSlot();
                }
                catch (MatchException v12) {
                    throw new RuntimeException(v12);
                }
                try {
                    if (v11 != this.aq) {
                        return;
                    }
                }
                catch (MatchException v13) {
                    throw new RuntimeException(v13);
                }
                var9_6 = mh_.l.player.getMainHandItem();
                try {
                    try {
                        if (var9_6.isEmpty()) { /* pseudo: GOTO lbl70 */ }
                    }
                    catch (MatchException v14) {
                        throw new RuntimeException(v14);
                    }
                }
                catch (MatchException v15) {
                    try {
                        throw new RuntimeException(v15);
                    }
                    catch (MatchException v16) {
                        try {
                            throw new RuntimeException(v16);
                        }
                        catch (MatchException v17) {
                            throw new RuntimeException(v17);
                        }
                    }
                }
                {
                    if (var9_6.is(ItemTags.ARMOR_ENCHANTABLE)) break block42;
                }
                try {
                    if (var9_6.has(DataComponents.GLIDER)) break block42;
lbl70:
                    // 2 sources

                    this.aq = -1;
                    return;
                }
                catch (MatchException v18) {
                    throw new RuntimeException(v18);
                }
            }
            try {
                v19 = new Object[1];
                v19[0] = var4_3;
                if (s_.a(v19) != null) {
                    return;
                }
            }
            catch (MatchException v20) {
                throw new RuntimeException(v20);
            }
            var10_7 = (KeyBindingAccessor)mh_.l.options.keyUse;
            try {
                v21 = var10_7;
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
                if (v21.getClickCount() == 0) break block43;
                return;
            }
        }
        var10_7.setClickCount(1);
        var1_1.a(new Object[0]);
        this.aq = -1;
        this.N.e(new Object[0]);
        this.ao.a(new Object[0]);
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void b(gH var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        boolean v16 = false;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object[] v23 = new Object[0];
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object[] v30 = new Object[0];
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        boolean v8 = false;
        Object v9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_4 = null;
        Object var7_5 = null;
        Object var8_6 = null;
        block57: {
            block56: {
                var2_2 = mh_.bb ^ 81356821477197L;
                var4_3 = var2_2 ^ 105808142581888L;
                var6_4 = b8.b();
                try {
                    if (var1_1.b == a__.Vanilla) {
                        return;
                    }
                }
                catch (MatchException v0) {
                    throw new RuntimeException(v0);
                }
                try {
                    v1 = mh_.l.player.isInWater();
                }
                catch (MatchException v2) {
                    try {
                        throw new RuntimeException(v2);
                    }
                    catch (MatchException v3) {
                        try {
                            throw new RuntimeException(v3);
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
                                    throw new RuntimeException(v6);
                                }
                            }
                        }
                    }
                }
                {
                    if (v1) { /* pseudo: GOTO lbl_1000 */ }
                    if (mh_.l.player.isUnderWater()) { /* pseudo: GOTO lbl_1000 */ }
                }
                v7 = mh_.l.player.isInLava();
                if (v7) lbl_1000:
                // 3 sources

                {
                    v8 = true;
                } else {
                    v8 = false;
                }
                var7_5 = v8;
                try {
                    v9 = mh_.l.player.onGround();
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
                                    throw new RuntimeException(v14);
                                }
                            }
                        }
                    }
                }
                {
                    if (v9) { /* pseudo: GOTO lbl_1000 */ }
                    if (var7_5) { /* pseudo: GOTO lbl_1000 */ }
                }
                v15 = mh_.l.player.isPassenger();
                if (v15) lbl_1000:
                // 3 sources

                {
                    v16 = true;
                } else {
                    v16 = false;
                }
                var8_6 = v16;
                try {
                    v17 = var8_6;
                }
                catch (MatchException v18) {
                    try {
                        throw new RuntimeException(v18);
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
                }
                {
                    if (!v17) break block56;
                    v22 = this.aB;
                }
                if (v22) {
                    this.aB = false;
                    v23 = new Object[1];
                    v23[0] = var4_3;
                    this.a(v23);
                }
            }
            try {
                try {
                    if (!var8_6) break block57;
                }
                catch (MatchException v24) {
                    throw new RuntimeException(v24);
                }
            }
            catch (MatchException v25) {
                try {
                    throw new RuntimeException(v25);
                }
                catch (MatchException v26) {
                    throw new RuntimeException(v26);
                }
            }
            {
                v27 = this.as;
            }
            try {
                if (!v27) break block57;
                this.as = false;
                v28 = this;
            }
            catch (MatchException v29) {
                throw new RuntimeException(v29);
            }
            v30 = new Object[1];
            v30[0] = var4_3;
            v28.a(v30);
        }
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(PrePlayerTickEvent var1_1) {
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

    private boolean f(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n10 = (Integer)objectArray[1];
        int n11 = (Integer)objectArray[2];
        long l = ((long)n << 32 | (long)n10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ bb;
        long l10 = l ^ 0x4E0D80CD9303L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = false;
        objectArray2[0] = l10;
        return (boolean)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)4736137846348233792L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(Object[] objectArray) {
        CallSite callSite;
        boolean bl;
        block14: {
            CallSite callSite2;
            block15: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = bb ^ l;
                callSite2 = StringDecryptor.a("r", (long)-6128905285065250594L, (long)l);
                bl = this.W.a();
                if (callSite2 != null) {
                    block13: {
                        try {
                            if (bl) break block13;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        bl = bl2;
                        callSite = callSite2;
                        if (l < 0L) break block14;
                        if (callSite == null) break block15;
                        if (!bl) return false;
                    }
                    bl = this.at.containsKey(Enchantments.BINDING_CURSE);
                }
            }
            callSite = callSite2;
        }
        if (callSite == null) return bl;
        if (!bl) return false;
        return true;
    }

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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Exception decompiling
     */
    // removed duplicate method

    private boolean h(Object[] objectArray) {
        boolean bl;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                l = bb ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)6732524223494364993L, (long)l);
                bl = this.az;
                if (callSite == null) break block2;
                if (bl <= false) break block3;
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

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
    private void x(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        int n;
        int n10;
        block15: {
            long l12 = (Long)objectArray[0];
            n10 = (Integer)objectArray[1];
            n = (Integer)objectArray[2];
            long l13 = l12 = bb ^ l12;
            long l14 = l13 ^ 0x4E4665F0F0E4L;
            l11 = l13 ^ 0x4FD89B2B76F1L;
            l10 = l13 ^ 0x873EBD409E4L;
            l = l13 ^ 0x78E270B6B472L;
            CallSite callSite = StringDecryptor.a("r", (long)-4265212983363139871L, (long)l12);
            try {
                if (this.aA) break block15;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l14;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-4217933100117828836L, (long)l12);
        }
        if (n10 >= 420) {
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n;
            objectArray3[0] = l;
            tt_.a(new Object[0]).a(new Object[]{n10 - 420}).e(objectArray3);
        } else {
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = n10;
            objectArray4[0] = l10;
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = n;
            objectArray5[0] = l;
            tt_.a(new Object[0]).b(objectArray4).e(objectArray5);
        }
        this.az = this.E.a(new Object[0]);
        try {
            if (lg_.x.M.a() == false) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l11;
        if (ts_.a(objectArray6)) return;
        mh_.l.player.connection.send(new ServerboundContainerClosePacket(0));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void y(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l10 = l = bb ^ l;
        long l11 = l10 ^ 0x77339DF7F478L;
        long l12 = l10 ^ 0x6AD2DD0FEB2CL;
        long l13 = l10 ^ 0x14502583A645L;
        int n10 = 0;
        CallSite callSite = StringDecryptor.a("r", (long)-4588374077411523971L, (long)l);
        block10: while (true) {
            if (n10 >= mh_.l.player.getInventory().getNonEquipmentItems().size()) return;
            do {
                CallSite callSite2;
                block21: {
                    block19: {
                        block20: {
                            mh_ mh_2;
                            int n11 = mh_.l.player.getInventory().getItem(n10).isEmpty();
                            if (l >= 0L && callSite != null) {
                                try {
                                    if (n11 == 0) break block19;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                mh_2 = this;
                                if (l < 0L) break block20;
                                n11 = mh_2.aA ? 1 : 0;
                            }
                            if (l >= 0L) {
                                if (n11 == 0) {
                                    Object[] objectArray2 = new Object[1];
                                    objectArray2[0] = l11;
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-4473519993277227136L, (long)l);
                                }
                                n11 = 0;
                            }
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = l13;
                            objectArray3[0] = n;
                            Object[] objectArray4 = new Object[2];
                            objectArray4[1] = n10;
                            objectArray4[0] = l12;
                            tt_.a(new Object[n11]).d(objectArray3).b(objectArray4);
                            mh_2 = this;
                        }
                        mh_2.az = this.E.a(new Object[0]);
                        callSite2 = callSite;
                        if (l <= 0L) break block21;
                        if (callSite2 != null) return;
                    }
                    ++n10;
                    callSite2 = callSite;
                }
                if (callSite2 != null) continue block10;
            } while (l < 0L);
            break;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean i(Object[] objectArray) {
        Object var12_8 = null;
        CallSite callSite;
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l = bb ^ l;
        long l11 = l10 ^ 0x7EEEC04720AEL;
        long l12 = l10 ^ 0x1D8D78337293L;
        long l13 = l10 ^ 0x4D2F3C3389F9L;
        CallSite callSite2 = StringDecryptor.a("r", (long)1478548244336629419L, (long)l);
        Object object = StringDecryptor.a("\u00fd", (Object)m1.x, (Object)new Object[0], (long)1525245237879389367L, (long)l);
        if (callSite2 != null) {
            try {
                if (object == false) {
                    return false;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            object = true;
        }
        reference var12_8 = object;
        do {
            if (var12_8 > 4) return false;
            Slot slot = mh_.l.player.inventoryMenu.getSlot((int)var12_8);
            callSite = callSite2;
            if (l <= 0L) continue;
            if (callSite != null) {
                block23: {
                    int n10;
                    block24: {
                        block25: {
                            boolean bl;
                            try {
                                bl = slot.getItem().isEmpty();
                                if (callSite2 == null) return bl;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (!bl) break block23;
                            n10 = this.aA;
                            if (l <= 0L) break block24;
                            if (n10 != 0) break block25;
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l11;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)1530331730427939670L, (long)l);
                        }
                        n10 = 0;
                    }
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l12;
                    objectArray3[0] = n;
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = l13;
                    objectArray4[0] = (int)var12_8;
                    tt_.a(new Object[n10]).d(objectArray3).a(objectArray4);
                    this.az = this.E.a(new Object[0]);
                    return true;
                }
                ++var12_8;
            }
            callSite = callSite2;
        } while (callSite != null);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void z(Object[] objectArray) {
        block81: {
            CallSite callSite;
            long l;
            long l10;
            long l11;
            block90: {
                block80: {
                    CallSite callSite2;
                    Object object;
                    block87: {
                        block88: {
                            long l12;
                            block89: {
                                block79: {
                                    l11 = (Long)objectArray[0];
                                    long l13 = l11 = bb ^ l11;
                                    l12 = l13 ^ 0x34BC54FF9541L;
                                    l10 = l13 ^ 0x54AEC2E92B90L;
                                    l = l13 ^ 0x483E3D840FAFL;
                                    callSite = StringDecryptor.a("r", (long)6844252586068483284L, (long)l11);
                                    object = StringDecryptor.a("\u00fd", (Object)nz_.x, (Object)new Object[0], (long)6869593395337590472L, (long)l11);
                                    if (callSite != null) {
                                        try {
                                            if (object != false) break block79;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)6869593395337590472L, (long)l11);
                                    }
                                    callSite2 = callSite;
                                    if (l11 <= 0L) break block87;
                                    if (callSite2 == null) break block88;
                                    if (object != false) break block89;
                                }
                                return;
                            }
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l12;
                            object = tm_.b(objectArray2);
                        }
                        callSite2 = callSite;
                    }
                    if (l11 > 0L) {
                        if (callSite2 != null) {
                            if (object != false) {
                                return;
                            }
                            object = mh_.l.player.isInWater();
                        }
                        callSite2 = callSite;
                    }
                    if (l11 > 0L) {
                        if (callSite2 != null) {
                            try {
                                if (object != false) break block80;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            object = mh_.l.player.isUnderWater();
                        }
                        callSite2 = callSite;
                    }
                    if (callSite2 != null) {
                        try {
                            if (object != false) break block80;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        object = mh_.l.player.isInLava();
                    }
                    if (object == false) break block90;
                }
                return;
            }
            mh_ mh_2 = this;
            if (l11 > 0L && callSite != null) {
                try {
                    if (StringDecryptor.a("\u00fd", (Object)mh_2, (Object)new Object[0], (long)6815500338206204757L, (long)l11) != bF.DoubleJump) break block81;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                mh_2 = this;
            }
            if (mh_2.aB) {
                CallSite callSite3;
                int n;
                block84: {
                    block85: {
                        LocalPlayer localPlayer;
                        block82: {
                            try {
                                localPlayer = mh_.l.player;
                                if (l11 <= 0L || callSite == null) break block82;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (localPlayer.getItemBySlot(EquipmentSlot.CHEST).getItem() != Items.ELYTRA) break block81;
                            localPlayer = mh_.l.player;
                        }
                        n = localPlayer.isFallFlying();
                        CallSite callSite4 = callSite;
                        if (l11 > 0L) {
                            if (callSite4 != null) {
                                try {
                                    if (n != false) break block81;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                n = mh_.l.player.onGround();
                            }
                            callSite4 = callSite;
                        }
                        if (callSite4 != null) {
                            block83: {
                                try {
                                    if (n == false) break block83;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                Object[] objectArray3 = new Object[2];
                                objectArray3[1] = 2500.0;
                                objectArray3[0] = l;
                                n = this.aD.a(objectArray3) ? 1 : 0;
                                callSite3 = callSite;
                                if (l11 < 0L) break block84;
                                if (callSite3 == null) break block85;
                                if (n == 0) break block81;
                            }
                            Object[] objectArray4 = new Object[2];
                            objectArray4[1] = 50.0;
                            objectArray4[0] = l;
                            n = this.aE.a(objectArray4) ? 1 : 0;
                        }
                    }
                    callSite3 = callSite;
                }
                if (l11 > 0L) {
                    if (callSite3 != null) {
                        try {
                            if (n == false) break block81;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        n = this.aF;
                    }
                    callSite3 = callSite;
                }
                if (callSite3 != null) {
                    block86: {
                        try {
                            if (n < 5) break block86;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        this.aF = 0;
                        this.aD.a(new Object[0]);
                        return;
                    }
                    n = 0;
                }
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = n != 0;
                objectArray5[0] = l10;
                tm_.b(objectArray5);
                this.aC = true;
                ++this.aF;
                this.aE.a(new Object[0]);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void A(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            long l10 = (l = bb ^ l) ^ 0x384D213A32B7L;
            CallSite callSite = StringDecryptor.a("r", (long)5178233114643269107L, (long)l);
            boolean bl = this.aC;
            if (callSite != null) {
                try {
                    if (!bl) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.aC = false;
                bl = true;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = bl;
            objectArray2[0] = l10;
            tm_.b(objectArray2);
        }
    }

    static {
        bb = 58792133163608L;
        fb = new HashMap(13);
        x = new mh_();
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

