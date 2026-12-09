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
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.a__;
import dev.boze.client.b8;
import dev.boze.client.b9;
import dev.boze.client.b_;
import dev.boze.client.ca_;
import dev.boze.client.d2;
import dev.boze.client.dN;
import dev.boze.client.dP;
import dev.boze.client.dY;
import dev.boze.client.dx_;
import dev.boze.client.gH;
import dev.boze.client.gT;
import dev.boze.client.gZ;
import dev.boze.client.gq_;
import dev.boze.client.hb_;
import dev.boze.client.hc_;
import dev.boze.client.hd_;
import dev.boze.client.jT;
import dev.boze.client.j_;
import dev.boze.client.kd_;
import dev.boze.client.lD;
import dev.boze.client.lL;
import dev.boze.client.lc_;
import dev.boze.client.lg_;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.qX;
import dev.boze.client.qq_;
import dev.boze.client.qr_;
import dev.boze.client.qs_;
import dev.boze.client.qx_;
import dev.boze.client.rP;
import dev.boze.client.rq_;
import dev.boze.client.rt_;
import dev.boze.client.rv_;
import dev.boze.client.sB;
import dev.boze.client.sC;
import dev.boze.client.sq_;
import dev.boze.client.st_;
import dev.boze.client.sv_;
import dev.boze.client.t3;
import dev.boze.client.t6;
import dev.boze.client.tE;
import dev.boze.client.tW;
import dev.boze.client.tx_;
import dev.boze.client.u0;
import dev.boze.client.u1;
import dev.boze.client.u9;
import dev.boze.client.uC;
import dev.boze.client.vL;
import dev.boze.client.vM;
import dev.boze.client.va_;
import dev.boze.client.wf_;
import dev.boze.client.wg;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CocoaBlock;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.NetherWartBlock;
import net.minecraft.world.level.block.PitcherCropBlock;
import net.minecraft.world.level.block.SweetBerryBushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class mJ
extends Module
implements j_ {
    public static final mJ x;
    public static boolean y;
    private final ModeOption z;
    private final BooleanOption A;
    public final rt_ B;
    private final qX C;
    private final BooleanOption D;
    public final BooleanOption E;
    private final FloatOption F;
    private final rt_ G;
    private final BooleanOption H;
    private final rP I;
    private final ModeOption J;
    private final BooleanOption K;
    private final BooleanOption L;
    private final DoubleOption M;
    private final BooleanOption N;
    private final ModeOption O;
    private final rv_ P;
    private final rv_ Q;
    private final IntOption R;
    private final BooleanOption S;
    private final BooleanOption T;
    private final IntOption U;
    private final BooleanOption V;
    private final BooleanOption W;
    private final ModeOption X;
    private final IntOption Y;
    private final IntOption Z;
    private final IntOption aa;
    private final BooleanOption ab;
    private final ModeOption ac;
    private final ModeOption ad;
    public final rq_ ae;
    private final IntOption af;
    private final rt_ ag;
    private final BooleanOption ah;
    private final ModeOption ai;
    private boolean aj;
    private int ak;
    private int al;
    private final BlockPos.MutableBlockPos am;
    private BlockPos an;
    private jT ao;
    private Block ap;
    private final LinkedHashSet aq;
    private b_ ar;
    private b9 as;
    private int at;
    private BlockPos au;
    private final List av;
    private final tE aw;
    private int ax;
    private final HashMap ay;
    private final tE az;
    private BlockHitResult aA;
    private int aB;
    private BlockPos aC;
    private Direction aD;
    private hc_ aE;
    private BlockHitResult aF;
    private final HashSet aG;
    private Vec3 aH;
    private boolean aI;
    private boolean aJ;
    private BlockPos aK;
    private Item aL;
    private Item aM;
    private BlockPos aN;
    private final List aO;
    private List aP;
    private List aQ;
    private boolean aR;
    private int aS;
    private final ConcurrentHashMap aT;
    public final HashMap aU;
    private static final long bb;
    private static final Map fb;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void a(Object[] objectArray) {
        String string;
        block5: {
            string = (String)objectArray[0];
            long l = (Long)objectArray[1];
            l = bb ^ l;
            if (!y) return;
            if (mJ.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/mJ.a>" + mJ.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mJ.a>" + string);
    }

    public mJ() {
        long l;
        long l10 = l = bb ^ 0x50DA21E5B855L;
        long l11 = l10 ^ 0x77F8F6C1D8AAL;
        long l12 = l10 ^ 0x28A23654377AL;
        long l13 = l10 ^ 0x6E0E62480CCEL;
        long l14 = l10 ^ 0x15F86FE487C2L;
        int n = (int)(l14 >>> 32);
        int n10 = (int)(l14 << 32 >>> 48);
        int n11 = (int)(l14 << 48 >>> 48);
        long l15 = l10 ^ 0x532B75821D35L;
        long l16 = l10 ^ 0x4B2AF6690DAL;
        long l17 = l10 ^ 0x818FB0136D7L;
        int n12 = (int)(l17 >>> 48);
        int n13 = (int)(l17 << 16 >>> 48);
        int n14 = (int)(l17 << 32 >>> 32);
        long l18 = l10 ^ 0x3457DD26C6CL;
        long l19 = l10 ^ 0x6E43DB5682A8L;
        long l20 = l10 ^ 0x757764DF8099L;
        super("Nuker", "Destroys blocks around you", ModuleCategory.Misc, l20);
        this.z = new ModeOption("Mode", b_.Normal, "Nuker mode\n - Normal: Vanilla nuker or use AutoMine when enabled\n - Creative: Creative nuker\n - Ghost: Ghost mode nuker", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = bb ^ 0x667AE996F2FDL;
                    long l10 = l ^ 0x6EC0E17AEDFCL;
                    String string = b8.b();
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    if (lc_.x.b(objectArray)) break block2;
                    bl = true;
                    break block3;
                }
                bl = false;
            }
            return bl;
        });
        this.A = new BooleanOption("Render", true, "Render block being mined\n", () -> {
            boolean bl;
            long l = bb ^ 0x2D44EEC20D78L;
            long l10 = l ^ 0x716409441C99L;
            String string = b8.b();
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            try {
                if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-1151215647955630289L, (long)l) == b_.Creative) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-1151215647955630289L, (long)l) == b_.Ghost) return true;
            try {
                bl = lL.x.m(new Object[0]);
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (!bl) return true;
            return false;
        });
        this.B = new rt_(l11, "Color", qx_.k, "Color for blocks", (Option)this.A);
        this.C = new qX();
        this.D = new BooleanOption("MapColors", true, "Map changing colors to break progress", l18, () -> this.B.a((Object[])new Object[0]).b instanceof qr_, this.A);
        this.E = new BooleanOption("Fade", true, "Fade render", () -> {
            block15: {
                long l = bb ^ 0xE3799C7D8CBL;
                long l10 = l ^ 0x52177E41C92AL;
                String string = b8.b();
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)2717126349180244636L, (long)l) == b_.Creative) break block15;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                mJ mJ2 = this;
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (StringDecryptor.a("\u00fd", (Object)mJ2, (Object)objectArray, (long)2717126349180244636L, (long)l) == b_.Ghost) break block15;
                boolean bl = lL.x.m(new Object[0]);
                if (bl) return false;
            }
            if (this.A.a() == false) return false;
            return true;
        });
        this.F = new FloatOption("Duration", 1.0f, 0.1f, 5.0f, n, 0.1f, "Fade duration in seconds", (short)n10, this.E, n11);
        this.G = new rt_(l11, "Fade", qx_.n, "Color for faded blocks", (Option)this.E);
        this.H = new BooleanOption("MapColors", true, "Map changing colors to break progress\nSince this is for fade, will always map to last color\n", l18, () -> this.G.a((Object[])new Object[0]).b instanceof qr_, this.E);
        this.I = new rP("AntiCheat", "Mining interaction and rotation settings");
        this.J = new ModeOption(l15, "Mode", RotationMode.Grim, "The anti-cheat mode to use\n - Grim: For 2b2t, grim cc, etc.\n - NCP: For cc, 6b6t, etc.\n", () -> {
            long l = bb ^ 0x28722225041L;
            long l10 = l ^ 0x5EA7C5A441A0L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            boolean bl = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-5963011422012335594L, (long)l) != b_.Ghost;
            return bl;
        }, this.I);
        this.K = new BooleanOption("MultiTask", false, "Multi Task", l18, () -> {
            long l = bb ^ 0x393A3F314DE7L;
            long l10 = l ^ 0x3B2475522DC7L;
            String string = b8.b();
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            try {
                if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-5512386244659789331L, (long)l) == false) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (lL.x.m(new Object[0])) return false;
            return true;
        }, this.I);
        this.L = new BooleanOption("Rotate", true, "Rotate", l18, () -> {
            boolean bl;
            long l = bb ^ 0x56783AEA9B47L;
            long l10 = l ^ 0xA58DD6C8AA6L;
            String string = b8.b();
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            try {
                if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)7366046532750233872L, (long)l) == b_.Ghost) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)7366046532750233872L, (long)l) == b_.Creative) return true;
            try {
                bl = lL.x.m(new Object[0]);
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (bl) return false;
            return true;
        }, this.I);
        this.M = new DoubleOption("Range", 4.5, 1.0, 6.0, 0.1, "Range", () -> {
            long l = bb ^ 0x461FF764331EL;
            long l10 = l ^ 0x1A3F10E222FFL;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            boolean bl = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-3575747961136744119L, (long)l) != b_.Ghost;
            return bl;
        }, this.I, l16);
        this.N = new BooleanOption("RayCast", false, "Ray cast to see if block is visible", l18, () -> {
            long l = bb ^ 0x4D7167A45FC0L;
            long l10 = l ^ 0x115180224E21L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            boolean bl = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-6719811263744076393L, (long)l) != b_.Ghost;
            return bl;
        }, this.I);
        this.O = new ModeOption(l15, "AimPoint", dY.Distance, "Aim point to use\n - Distance: Point closest to you\n - Angle: Point with the smallest angle to you\n", () -> {
            long l = bb ^ 0x97CF3DD924CL;
            long l10 = l ^ 0x555C145B83ADL;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            boolean bl = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)8012514308277950491L, (long)l) == b_.Ghost;
            return bl;
        }, this.I);
        this.P = new rv_("AimSpeed", new double[]{2.0, 4.0}, 0.1, (char)n12, 10.0, 0.1, "Aim speed", (char)n13, () -> {
            long l = bb ^ 0x18AC9AD3A06DL;
            long l10 = l ^ 0x448C7D55B18CL;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            boolean bl = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)6706768728008845882L, (long)l) == b_.Ghost;
            return bl;
        }, this.I, n14);
        this.Q = new rv_("BoxScale", new double[]{0.87, 0.93}, 0.1, (char)n12, 0.95, 0.01, "Scale the target block's bounding box when choosing an aim point\nRecommended to keep close to max\n", (char)n13, () -> {
            long l = bb ^ 0x6EF13E2E00FCL;
            long l10 = l ^ 0x32D1D9A8111DL;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            boolean bl = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-179496637367334229L, (long)l) == b_.Ghost;
            return bl;
        }, this.I, n14);
        this.R = new IntOption("Resolution", 3, 2, 8, 1, "Resolution of ray casting checks\nHigher = better, but more CPU usage\n", () -> {
            long l = bb ^ 0x23B907F2E12AL;
            long l10 = l ^ 0x7F99E074F0CBL;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            boolean bl = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)2041258224841862013L, (long)l) == b_.Ghost;
            return bl;
        }, this.I, l12);
        this.S = new BooleanOption("AutoSwap", true, "Automatically swap to the best hotbar tool", l18, () -> {
            long l = bb ^ 0x566156A9D9AAL;
            long l10 = l ^ 0xA41B12FC84BL;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            boolean bl = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)2653873976162391037L, (long)l) == b_.Ghost;
            return bl;
        }, this.I);
        this.T = new BooleanOption("SkipMineFix", false, "Skip Grim V3 MineFix for mining owned by Nuker", l18, lg_.x::c, this.I);
        this.U = new IntOption("MaxActions", 3, 1, 8, 1, "Max mines per tick", () -> {
            long l = bb ^ 0x101D1E4C4542L;
            long l10 = l ^ 0x4C3DF9CA54A3L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            boolean bl = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-5171203097850704107L, (long)l) == b_.Creative;
            return bl;
        });
        this.V = new BooleanOption("PacketMine", false, "Packet mine blocks", () -> {
            long l = bb ^ 0x6BBB1B2CFBC1L;
            long l10 = l ^ 0x379BFCAAEA20L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            boolean bl = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)486188134423671190L, (long)l) == b_.Creative;
            return bl;
        });
        this.W = new BooleanOption("Swing", true, "Swing hand when mining", () -> {
            long l = bb ^ 0x646023F52805L;
            long l10 = l ^ 0x3840C47339E4L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            boolean bl = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-3063777797076098478L, (long)l) == b_.Creative;
            return bl;
        });
        this.X = new ModeOption("Swap", dP.Off, "Mode for swapping to the best tool when mining\n - Off: No automatic tool swapping\n - Normal: Vanilla swap, hot-bar only\n - Silent: Instantaneously swap to tool and back\n - Alt: Alternative silent swap mode, may work where silent is patched", () -> {
            long l = bb ^ 0x624467B22E83L;
            long l10 = l ^ 0x605A2DD14EA3L;
            String string = b8.b();
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            try {
                if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-3394506216145247607L, (long)l) == false) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (lL.x.m(new Object[0])) return false;
            return true;
        });
        this.Y = new IntOption("Interval", 0, 0, 5, 1, "Mining interval", () -> {
            boolean bl;
            long l = bb ^ 0x35FD49C46F7BL;
            long l10 = l ^ 0x69DDAE427E9AL;
            String string = b8.b();
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            try {
                if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-7924901795409844948L, (long)l) == b_.Creative) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-7924901795409844948L, (long)l) == b_.Ghost) return true;
            try {
                bl = lL.x.m(new Object[0]);
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (!bl) return true;
            return false;
        });
        this.Z = new IntOption("FailDelay", 5, 0, 20, 1, "Delay in seconds after failing before next mine", () -> {
            long l = bb ^ 0x6E59A2F50D2EL;
            long l10 = l ^ 0x6C47E8966D0EL;
            String string = b8.b();
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            try {
                if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-916123494775160540L, (long)l) == false) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (!lL.x.m(new Object[0])) return false;
            return true;
        });
        this.aa = new IntOption("Delay", 1, 1, 10, 1, "Delay in ticks before adding second block when double mine is on", () -> {
            long l;
            long l10 = l = bb ^ 0x586B875EE79BL;
            long l11 = l10 ^ 0x35C5E4FE103FL;
            long l12 = l10 ^ 0x5A75CD3D87BBL;
            String string = b8.b();
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            try {
                if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)1872495494314486673L, (long)l) == false) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (!lL.x.m(new Object[0])) return false;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l11;
            if (StringDecryptor.a("\u00fd", (Object)lL.x, (Object)objectArray2, (long)1806187222009367940L, (long)l) == false) return false;
            return true;
        });
        this.ab = new BooleanOption("Flatten", true, "Flatten");
        this.ac = new ModeOption("Priority", ca_.Closest, "Block priority");
        this.ad = new ModeOption("Filter", b9.Off, "Block filter\n - Off: Mine every valid block\n - Whitelist: Only mine blocks in the block list\n - Blacklist: Mine every valid block except blocks in the block list\n - CropFarmer: Only mine fully grown crops, with optional replanting\n - Bed: In Ghost mode, mine the fastest path through a bed defense\n - Vein: After you mine an ore, mine its face-connected blocks of the same type\nTo control which blocks are filtered:\n - Add block: .nuker add <block name>\n - Remove block: .nuker del <block name>\n - List blocks: .nuker list\n - Clear blocks: .nuker clear");
        this.ae = new rq_("Blocks", "Blocks to filter", () -> {
            long l = bb ^ 0x460FDA21BAAL;
            String string = b8.b();
            try {
                if (this.ad.a() == b9.Whitelist) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (this.ad.a() == b9.Blacklist) return true;
            return false;
        }, l19, (Option)this.ad);
        this.af = new IntOption("BedRange", 20, 5, 40, 1, "Range to search for defended beds", this::e, this.ad, l12);
        this.ag = new rt_(l13, "BedStart", qx_.n, "Color for the block to approach before mining a bed path", () -> {
            long l = bb ^ 0x71EE37BC823L;
            String string = b8.b();
            try {
                if (StringDecryptor.a("\u00fd", (Object)this, (long)3882672528416127713L, (long)l) == false) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (this.A.a() == false) return false;
            return true;
        }, this.ad);
        this.ah = new BooleanOption("Replant", false, "Replant crops after breaking", l18, () -> {
            long l = bb ^ 0x430490990B61L;
            boolean bl = this.ad.a() == b9.CropFarmer;
            return bl;
        }, this.ad);
        this.ai = new ModeOption(l15, "Swap", dN.Silent, "Mode for swapping to seeds\n - Normal: Vanilla swap, hot-bar only\n - Silent: Instantaneously swap to seed and back\n - Alt: Alternative silent swap mode, may work where silent is patched", () -> {
            long l = bb ^ 0x4DF5F633F5E4L;
            long l10 = l ^ 0x11D511B5E405L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            boolean bl = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)619930797784842163L, (long)l) != b_.Ghost;
            return bl;
        }, this.ah);
        this.am = new BlockPos.MutableBlockPos();
        this.an = null;
        this.ao = null;
        this.ap = null;
        this.aq = new LinkedHashSet();
        this.ar = null;
        this.as = null;
        this.at = 0;
        this.au = null;
        this.av = new ArrayList();
        this.aw = new tE(this, 121);
        this.ax = -1;
        this.ay = new HashMap();
        this.az = new tE(this, 20);
        this.aA = null;
        this.aB = -1;
        this.aC = null;
        this.aD = null;
        this.aE = null;
        this.aF = null;
        this.aG = new HashSet();
        this.aH = null;
        this.aI = false;
        this.aJ = false;
        this.aK = null;
        this.aL = null;
        this.aM = null;
        this.aN = null;
        this.aO = new ArrayList();
        this.aP = List.of();
        this.aQ = List.of();
        this.aR = false;
        this.aS = 0;
        this.aT = new ConcurrentHashMap();
        this.aU = new HashMap();
        this.p = true;
        this.ae.q = false;
        this.C.b(new Object[]{this.A});
        this.j(new Object[]{new Option[]{this.A, this.B, this.D, this.ag, this.E, this.F, this.G, this.H, this.C.a}});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = bb ^ l) ^ 0x41DD20031AACL;
        CallSite callSite = StringDecryptor.a("r", (long)-757533757888088237L, (long)l);
        mJ mJ2 = this;
        if (callSite != null) {
            block53: {
                block55: {
                    mJ mJ3;
                    boolean bl;
                    block54: {
                        try {
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l10;
                            if (StringDecryptor.a("\u00fd", (Object)mJ2, (Object)objectArray2, (long)-706150559970967270L, (long)l) != b_.Ghost) break block53;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        bl = this.A.a();
                        if (l < 0L) return bl;
                        if (!bl) return false;
                        mJ3 = this;
                        if (l <= 0L) break block54;
                        if (mJ3.aC == null) return false;
                        mJ3 = this;
                    }
                    try {
                        if (mJ3.aJ) return false;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = mJ.l.options.keyAttack.isDown();
                    if (l <= 0L) return bl;
                    if (!bl) return false;
                    MultiPlayerGameMode multiPlayerGameMode = mJ.l.gameMode;
                    if (multiPlayerGameMode.isDestroying()) break block55;
                    return false;
                }
                BlockPos blockPos = ((ClientPlayerInteractionManagerAccessor)((Object)mJ.l.gameMode)).getDestroyBlockPos();
                return this.aC.equals(blockPos);
            }
            mJ2 = this;
        }
        Object object = mJ2.A.a();
        CallSite callSite2 = callSite;
        if (l > 0L) {
            if (callSite2 != null) {
                try {
                    if (!object) return false;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = StringDecryptor.a("\u00fd", (Object)lL.x, (Object)new Object[0], (long)-805393699207324337L, (long)l);
            }
            callSite2 = callSite;
        }
        if (l > 0L) {
            if (callSite2 != null) {
                if (object) return false;
                object = u9.a;
            }
            callSite2 = callSite;
        }
        if (l >= 0L) {
            if (callSite2 != null) {
                try {
                    if (!object) return false;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = mJ.l.gameMode.isDestroying();
            }
            callSite2 = callSite;
        }
        if (callSite2 == null) return object;
        if (!object) return false;
        return 1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gT gT2) {
        long l;
        long l10;
        block17: {
            BlockPos blockPos;
            long l11;
            long l12;
            long l13;
            long l14;
            block16: {
                long l15 = l10 = bb ^ 0x6CD11FC643EBL;
                l14 = l15 ^ 0x4C5BEA22D6E0L;
                l13 = l15 ^ 0x30F1F840520AL;
                l12 = l15 ^ 0x2346CFC2B1A6L;
                long l16 = l15 ^ 0xB95C88D75C4L;
                l = l15 ^ 0x568CAA710D3FL;
                l11 = l15 ^ 0x1021439AFC9CL;
                String string = b8.b();
                Object[] objectArray = new Object[1];
                objectArray[0] = l13;
                try {
                    if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-4713774701283931716L, (long)l10) != b_.Ghost) break block16;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l16;
                objectArray2[0] = gT2;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-4668592617411820260L, (long)l10);
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l13;
            if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-4713774701283931716L, (long)l10) == b_.Creative) {
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l11;
                objectArray3[0] = gT2;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-4696181203761775773L, (long)l10);
                return;
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l12;
            if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-4752406198236775721L, (long)l10) != false && (blockPos = ((ClientPlayerInteractionManagerAccessor)((Object)mJ.l.gameMode)).getDestroyBlockPos()) != null) {
                float f = Mth.clamp((float)mJ.l.gameMode.getDestroyStage() * 0.1f, 0.0f, 1.0f);
                Object[] objectArray5 = new Object[4];
                objectArray5[3] = Float.valueOf(f);
                objectArray5[2] = blockPos;
                objectArray5[1] = l14;
                objectArray5[0] = gT2;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-4840352321544770816L, (long)l10);
                try {
                    if (!this.E.a().booleanValue()) break block17;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.aU.put(blockPos, System.currentTimeMillis());
            }
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = gT2;
        objectArray[0] = l;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-4884913040289056137L, (long)l10);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] objectArray) {
        block17: {
            mJ mJ2;
            long l;
            long l10;
            gT gT2;
            block18: {
                gT2 = (gT)objectArray[0];
                l10 = (Long)objectArray[1];
                long l11 = l10 = bb ^ l10;
                l = l11 ^ 0x14C7FE6A08A3L;
                long l12 = l11 ^ 0xD1FC93BA88BL;
                long l13 = l11 ^ 0x2B3301E16275L;
                CallSite callSite = StringDecryptor.a("r", (long)-5168302338130118039L, (long)l10);
                boolean bl = this.A.a();
                if (callSite != null) {
                    if (!bl) {
                        return;
                    }
                    bl = this.aT.entrySet().removeIf(entry -> {
                        boolean bl;
                        boolean bl2;
                        boolean bl3;
                        block18: {
                            long l = bb ^ 0x5FB4BA4E9BACL;
                            bl3 = mJ.l.level.getBlockState((BlockPos)entry.getKey()).isAir();
                            String string = b8.b();
                            bl2 = System.currentTimeMillis() - (Long)entry.getValue() > 1000L;
                            try {
                                if (!bl3) break block18;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            boolean bl4 = this.E.a();
                            if (!bl4) break block18;
                            this.aU.putIfAbsent((BlockPos)entry.getKey(), System.currentTimeMillis());
                        }
                        if (bl3) return true;
                        try {
                            bl = bl2;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (bl) return true;
                        return false;
                    });
                }
                for (Map.Entry entry2 : this.aT.entrySet()) {
                    CallSite callSite2;
                    block22: {
                        block23: {
                            mJ mJ3;
                            AABB aABB;
                            block19: {
                                block20: {
                                    qq_ qq_2;
                                    block21: {
                                        qq_ qq_3;
                                        BlockPos blockPos = (BlockPos)entry2.getKey();
                                        aABB = new AABB(blockPos);
                                        if (l10 <= 0L) break block17;
                                        mJ2 = this;
                                        if (callSite == null) break block18;
                                        try {
                                            if (l10 <= 0L) break block19;
                                            if (!mJ2.D.a().booleanValue()) break block20;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        qq_2 = qq_3 = this.B.a((Object[])new Object[0]).b;
                                        if (l10 < 0L) break block21;
                                        if (!(qq_2 instanceof qr_)) break block20;
                                        qq_2 = qq_3;
                                    }
                                    qr_ qr_2 = (qr_)qq_2;
                                    Object[] objectArray2 = new Object[2];
                                    objectArray2[1] = l13;
                                    objectArray2[0] = Float.valueOf(1.0f);
                                    Object[] objectArray3 = new Object[9];
                                    objectArray3[8] = 0;
                                    objectArray3[7] = Float.valueOf(0.0f);
                                    objectArray3[6] = dx_.Full;
                                    objectArray3[5] = l12;
                                    objectArray3[4] = Float.valueOf(this.B.a((Object[])new Object[0]).d);
                                    objectArray3[3] = Float.valueOf(this.B.a((Object[])new Object[0]).c);
                                    objectArray3[2] = qr_2.b(objectArray2);
                                    objectArray3[1] = aABB;
                                    objectArray3[0] = gT2;
                                    this.C.m(objectArray3);
                                    callSite2 = callSite;
                                    if (l10 <= 0L) break block22;
                                    if (callSite2 != null) break block23;
                                }
                                mJ3 = this;
                            }
                            Object[] objectArray4 = new Object[9];
                            objectArray4[8] = 0;
                            objectArray4[7] = Float.valueOf(0.0f);
                            objectArray4[6] = dx_.Full;
                            objectArray4[5] = l12;
                            objectArray4[4] = Float.valueOf(this.B.a((Object[])new Object[0]).d);
                            objectArray4[3] = Float.valueOf(this.B.a((Object[])new Object[0]).c);
                            objectArray4[2] = this.B.a((Object[])new Object[0]).b;
                            objectArray4[1] = aABB;
                            objectArray4[0] = gT2;
                            mJ3.C.m(objectArray4);
                        }
                        callSite2 = callSite;
                    }
                    if (callSite2 != null) continue;
                }
                if (l10 <= 0L) break block17;
                mJ2 = this;
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = gT2;
            objectArray5[0] = l;
            StringDecryptor.a("\u00fd", (Object)mJ2, (Object)objectArray5, (long)-5068503189767143445L, (long)l10);
        }
    }

    /*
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
    private void d(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object[] v7 = new Object[0];
        Object[] v8 = new Object[0];
        Object[] v9 = new Object[0];
        Object var11_8 = null;
        Object var12_9 = null;
        Object var14_10 = null;
        Object var15_12 = null;
        Object var16_11 = null;
        Object var2_2 = null;
        Object var3_5 = null;
        Object var4_4 = null;
        long var5_3 = 0L;
        long var7_6 = 0L;
        long var9_7 = 0L;
        block15: {
            var2_2 = (gT)var1_1[0];
            var5_3 = (Long)var1_1[1];
            var4_4 = (BlockPos)var1_1[2];
            var3_5 = ((Float)var1_1[3]).floatValue();
            v0 = var5_3 = mJ.bb ^ var5_3;
            var7_6 = v0 ^ 89495852778231L;
            var9_7 = v0 ^ 131158240741385L;
            var11_8 = StringDecryptor.a("r", (long)-7909767822797516779L, (long)var5_3);
            try {
                if (!(var3_5 > 1.0f)) break block15;
            }
            catch (MatchException v1) {
                throw v1;
            }
            catch (MatchException v2) {
                throw v2;
            }
            var3_5 = 1.0f;
        }
        var12_9 = 0.5 * (double)var3_5;
        var14_10 = new AABB((double)var4_4.getX() + 0.5 - var12_9, (double)var4_4.getY() + 0.5 - var12_9, (double)var4_4.getZ() + 0.5 - var12_9, (double)var4_4.getX() + 0.5 + var12_9, (double)var4_4.getY() + 0.5 + var12_9, (double)var4_4.getZ() + 0.5 + var12_9);
        try {
            if (this.D.a().booleanValue()) {
            }
            // pseudo: GOTO lbl_1000
        }
        catch (MatchException v3) {
            throw v3;
        }
        catch (MatchException v4) {
            throw v4;
        }
        v5 = var16_11 = this.B.a((Object[])new Object[0]).b;
        if (var5_3 <= 0L) { /* pseudo: GOTO lbl34 */ }
        if (v5 instanceof qr_) {
            v5 = var16_11;
lbl34:
            // 2 sources

            var15_12 = (qr_)v5;
            v6 = this;
            if (var5_3 >= 0L) {
                v7 = new Object[2];
                v7[1] = var9_7;
                v7[0] = Float.valueOf(var3_5);
                v8 = new Object[9];
                v8[8] = 0;
                v8[7] = Float.valueOf(0.0f);
                v8[6] = dx_.Full;
                v8[5] = var7_6;
                v8[4] = Float.valueOf(this.B.a((Object[])new Object[0]).d);
                v8[3] = Float.valueOf(this.B.a((Object[])new Object[0]).c);
                v8[2] = var15_12.b(v7);
                v8[1] = var14_10;
                v8[0] = var2_2;
                v6.C.m(v8);
                return;
            }
        } else lbl_1000:
        // 2 sources

        {
            v6 = this;
        }
        v9 = new Object[9];
        v9[8] = 0;
        v9[7] = Float.valueOf(0.0f);
        v9[6] = dx_.Full;
        v9[5] = var7_6;
        v9[4] = Float.valueOf(this.B.a((Object[])new Object[0]).d);
        v9[3] = Float.valueOf(this.B.a((Object[])new Object[0]).c);
        v9[2] = this.B.a((Object[])new Object[0]).b;
        v9[1] = var14_10;
        v9[0] = var2_2;
        v6.C.m(v9);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block6: {
            boolean bl;
            long l;
            block7: {
                block5: {
                    l = (Long)objectArray[0];
                    long l10 = l ^ 0x3FC29E7F1737L;
                    this.aj = true;
                    this.ak = 0;
                    this.al = 0;
                    this.at = 0;
                    this.au = null;
                    CallSite callSite = StringDecryptor.a("r", (long)-511214563244721464L, (long)l);
                    this.ax = -1;
                    this.av.clear();
                    this.ay.clear();
                    this.aA = null;
                    this.aB = -1;
                    this.aC = null;
                    this.aD = null;
                    this.aF = null;
                    this.aE = null;
                    this.aJ = false;
                    this.aK = null;
                    this.aL = null;
                    this.aM = null;
                    this.aI = false;
                    this.aG.clear();
                    this.aH = null;
                    CallSite callSite2 = callSite;
                    this.an = null;
                    this.ao = null;
                    this.ap = null;
                    this.aq.clear();
                    StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-435995125052476688L, (long)l);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l10;
                    this.ar = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-312927807585858431L, (long)l);
                    this.as = (b9)this.ad.a();
                    if (callSite2 != null) break block6;
                    try {
                        if (StringDecryptor.a("r", (long)-366239117869447074L, (long)l) == false) break block5;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = false;
                    break block7;
                }
                bl = true;
            }
            StringDecryptor.a("r", (boolean)bl, (long)-357260760015832693L, (long)l);
        }
    }

    @Override
    public void l() {
        long l = bb ^ 0x26EB32F1F880L;
        long l10 = l ^ 0x84CE8AFE460L;
        this.av.clear();
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        this.aw.a(objectArray);
        this.ax = -1;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        this.az.a(objectArray2);
        this.aA = null;
        this.aB = -1;
        this.ay.clear();
        mJ.l.options.keyAttack.setDown(false);
        this.aC = null;
        this.aD = null;
        this.aF = null;
        this.aE = null;
        this.aJ = false;
        String string = b8.b();
        this.aK = null;
        this.aL = null;
        this.aM = null;
        this.aI = false;
        this.aG.clear();
        this.aH = null;
        this.an = null;
        this.ao = null;
        this.ap = null;
        this.aq.clear();
        StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)550931978543238310L, (long)l);
        this.ar = null;
        this.as = null;
        if (Module.t()) {
            b8.b("qMUlU");
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=17)
    public void a(RotationEvent var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        boolean v12 = false;
        Object[] v13 = new Object[0];
        boolean v14 = false;
        Object[] v15 = new Object[0];
        Object v16 = null;
        Object v18 = null;
        Object v19 = null;
        Object[] v2 = new Object[0];
        Object v20 = null;
        Object v21 = null;
        Object[] v22 = new Object[0];
        Object[] v23 = new Object[0];
        Object[] v24 = new Object[0];
        Object[] v25 = new Object[0];
        Object[] v26 = new Object[0];
        Object v28 = null;
        Object[] v3 = new Object[0];
        Object[] v30 = new Object[0];
        Object v31 = null;
        Object v32 = null;
        Object[] v33 = new Object[0];
        Object v34 = null;
        Object v36 = null;
        Object v37 = null;
        Object[] v38 = new Object[0];
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        Object[] v41 = new Object[0];
        Object v42 = null;
        Object v43 = null;
        Object v45 = null;
        Object v47 = null;
        Object v48 = null;
        Object v49 = null;
        Object v5 = null;
        Object v51 = null;
        Object v52 = null;
        Object[] v53 = new Object[0];
        Object v55 = null;
        Object v56 = null;
        Object v57 = null;
        Object v58 = null;
        Object v59 = null;
        Object[] v6 = new Object[0];
        Object[] v60 = new Object[0];
        Object v61 = null;
        Object[] v62 = new Object[0];
        Object[] v63 = new Object[0];
        Object[] v64 = new Object[0];
        Object[] v65 = new Object[0];
        Object[] v67 = new Object[0];
        Object v68 = null;
        Object[] v69 = new Object[0];
        Object[] v7 = new Object[0];
        Object v70 = null;
        Object v71 = null;
        Object[] v72 = new Object[0];
        Object v73 = null;
        Object v74 = null;
        Object v75 = null;
        Object[] v76 = new Object[0];
        Object[] v8 = new Object[0];
        Object v9 = null;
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
        Object var38_20 = null;
        Object var39_21 = null;
        Object var39_22 = null;
        Object var40_23 = null;
        Object var40_24 = null;
        Object var41_25 = null;
        Object var42_26 = null;
        Object var43_27 = null;
        Object var44_28 = null;
        Object var45_29 = null;
        Object var46_30 = null;
        Object var47_31 = null;
        Object var48_32 = null;
        Object var49_35 = null;
        long var4_3 = 0L;
        Object var50_36 = null;
        Object var51_37 = null;
        Object var52_38 = null;
        Object var53_39 = null;
        Object var54_43 = null;
        Object var55_44 = null;
        Object var56_40 = null;
        Object var57_41 = null;
        Object var58_42 = null;
        Object var59_34 = null;
        Object var60_33 = null;
        Object var61_48 = null;
        Object var62_47 = null;
        Object var63_46 = null;
        Object var64_45 = null;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block173: {
            block172: {
                block177: {
                    block171: {
                        block176: {
                            block170: {
                                block168: {
                                    block169: {
                                        block175: {
                                            block166: {
                                                block167: {
                                                    block165: {
                                                        v0 = var2_2 = mJ.bb ^ 136610598488757L;
                                                        var4_3 = v0 ^ 1414454866435L;
                                                        var6_4 = v0 ^ 47662318442179L;
                                                        var8_5 = v0 ^ 19315568082193L;
                                                        var10_6 = v0 ^ 61514450833931L;
                                                        var12_7 = v0 ^ 21921564387479L;
                                                        var14_8 = v0 ^ 49685417771948L;
                                                        var16_9 = v0 ^ 118382912362170L;
                                                        var18_10 = v0 ^ 96941517592039L;
                                                        var20_11 = v0 ^ 3093842277073L;
                                                        var22_12 = v0 ^ 35320832990036L;
                                                        var24_13 = v0 ^ 136257540939587L;
                                                        var26_14 = v0 ^ 136316135215998L;
                                                        var28_15 = v0 ^ 7184018933998L;
                                                        var30_16 = v0 ^ 85561230887327L;
                                                        var32_17 = v0 ^ 36617025718581L;
                                                        var34_18 = v0 ^ 101370994266149L;
                                                        var36_19 = v0 ^ 26300827679438L;
                                                        v1 = b8.b();
                                                        v2 = new Object[1];
                                                        v2[0] = var18_10;
                                                        StringDecryptor.a("\u00fd", (Object)this, (Object)v2, (long)-612041180260444584L, (long)var2_2);
                                                        var38_20 = v1;
                                                        v3 = new Object[1];
                                                        v3[0] = var22_12;
                                                        try {
                                                            if (StringDecryptor.a("\u00fd", (Object)this, (Object)v3, (long)-591275518300798750L, (long)var2_2) != b_.Ghost) break block165;
                                                        }
                                                        catch (MatchException v4) {
                                                            throw v4;
                                                        }
                                                        catch (MatchException v5) {
                                                            throw v5;
                                                        }
                                                        v6 = new Object[1];
                                                        v6[0] = var10_6;
                                                        StringDecryptor.a("\u00fd", (Object)this, (Object)v6, (long)-827100104386259725L, (long)var2_2);
                                                        return;
                                                    }
                                                    v7 = new Object[1];
                                                    v7[0] = var22_12;
                                                    if (StringDecryptor.a("\u00fd", (Object)this, (Object)v7, (long)-591275518300798750L, (long)var2_2) == b_.Creative) {
                                                        v8 = new Object[2];
                                                        v8[1] = var26_14;
                                                        v8[0] = var1_1;
                                                        StringDecryptor.a("\u00fd", (Object)this, (Object)v8, (long)-705442014346586710L, (long)var2_2);
                                                        return;
                                                    }
                                                    v9 = (RotationMode)this.J.a();
                                                    try {
                                                        if (this.L.a().booleanValue()) {
                                                        }
                                                        // pseudo: GOTO lbl_1000
                                                    }
                                                    catch (MatchException v10) {
                                                        throw v10;
                                                    }
                                                    catch (MatchException v11) {
                                                        throw v11;
                                                    }
                                                    if (!lL.x.m(new Object[0])) {
                                                        v12 = true;
                                                    } else lbl_1000:
                                                    // 2 sources

                                                    {
                                                        v12 = false;
                                                    }
                                                    v13 = new Object[3];
                                                    v13[2] = v12;
                                                    v13[1] = var4_3;
                                                    v13[0] = v9;
                                                    if (var1_1.b(v13)) {
                                                        return;
                                                    }
                                                    if (!this.K.a().booleanValue()) { /* pseudo: GOTO lbl_1000 */ }
                                                    if (!lL.x.m(new Object[0])) {
                                                        v14 = true;
                                                    } else lbl_1000:
                                                    // 2 sources

                                                    {
                                                        v14 = false;
                                                    }
                                                    v15 = new Object[2];
                                                    v15[1] = var24_13;
                                                    v15[0] = v14;
                                                    if (lc_.a(v15)) {
                                                        return;
                                                    }
                                                    if (lL.x.m(new Object[0])) {
                                                        v16 = this;
                                                    }
                                                    if (this.ak > 0) {
                                                        --this.ak;
                                                        return;
                                                    }
                                                    break block175;
                                                    try {
                                                        if (v16.au == null) break block166;
                                                    }
                                                    catch (MatchException v18) {
                                                        throw v18;
                                                    }
                                                    catch (MatchException v19) {
                                                        throw v19;
                                                    }
                                                    try {
                                                        if (this.at <= 0) break block167;
                                                    }
                                                    catch (MatchException v20) {
                                                        throw v20;
                                                    }
                                                    catch (MatchException v21) {
                                                        throw v21;
                                                    }
                                                    --this.at;
                                                    return;
                                                }
                                                v22 = new Object[2];
                                                v22[1] = this.au;
                                                v22[0] = var6_4;
                                                if (StringDecryptor.a("\u00fd", (Object)this, (Object)v22, (long)-600144874679213531L, (long)var2_2) != false) {
                                                    v23 = new Object[1];
                                                    v23[0] = var32_17;
                                                    v24 = new Object[4];
                                                    v24[3] = (double)this.M.a(new Object[0]);
                                                    v24[2] = (boolean)StringDecryptor.a("\u00fd", (Object)this, (Object)v23, (long)-705336922675514776L, (long)var2_2);
                                                    v24[1] = this.au;
                                                    v24[0] = var30_16;
                                                    var39_21 = u9.a(v24);
                                                    if (var39_21 != null) {
                                                        v25 = new Object[6];
                                                        v25[5] = true;
                                                        v25[4] = Float.valueOf(0.0f);
                                                        v25[3] = var12_7;
                                                        v25[2] = 0;
                                                        v25[1] = var39_21;
                                                        v25[0] = this.au;
                                                        var40_23 = gq_.a(v25);
                                                        StringDecryptor.a("\u00fd", (Object)lL.x, (Object)var40_23, (long)-714004309418982074L, (long)var2_2);
                                                        this.aT.put(this.au, System.currentTimeMillis());
                                                    }
                                                }
                                                this.au = null;
                                                return;
                                            }
                                            v26 = new Object[1];
                                            v26[0] = var14_8;
                                            if (StringDecryptor.a("\u00fd", (Object)lL.x, (Object)v26, (long)-805419159126417266L, (long)var2_2) != false) {
                                                return;
                                            }
                                            // pseudo: this.aT.entrySet().removeIf((Predicate<Map.Entry>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onRotate$0(java.util.Map$Entry ), (Ljava/util/Map$Entry;)Z)((mJ)this));
                                            if (!this.aT.isEmpty()) {
                                                return;
                                            }
                                        }
                                        var39_22 = mJ.l.player.getBlockX();
                                        var40_24 = mJ.l.player.getBlockY();
                                        var41_25 = mJ.l.player.getBlockZ();
                                        var42_26 = t6.a(new Object[]{mJ.l.player});
                                        var43_27 = (int)Math.ceil(this.M.a(new Object[0])) + 1;
                                        var44_28 = new ArrayList<Object>();
                                        if (this.an != null) {
                                        }
                                        break block168;
                                        v28 = this;
                                        try {
                                            v30 = new Object[2];
                                            v30[1] = this.an;
                                            v30[0] = var6_4;
                                            if (StringDecryptor.a("\u00fd", (Object)v28, (Object)v30, (long)-600144874679213531L, (long)var2_2) == false) break block169;
                                        }
                                        catch (MatchException v31) {
                                            throw v31;
                                        }
                                        catch (MatchException v32) {
                                            throw v32;
                                        }
                                        var44_28.add(this.an);
                                        break block168;
                                    }
                                    v33 = new Object[2];
                                    v33[1] = var28_15;
                                    v33[0] = "Sticky target " + this.an.toShortString() + " no longer valid, rescanning";
                                    StringDecryptor.a("r", (Object)v33, (long)-638303937471130164L, (long)var2_2);
                                    this.an = null;
                                }
                                if (this.an != null) break block176;
                                v34 = this;
                                try {
                                    if (v34.ad.a() != b9.Vein) break block170;
                                }
                                catch (MatchException v36) {
                                    throw v36;
                                }
                                catch (MatchException v37) {
                                    throw v37;
                                }
                                // pseudo: this.aq.removeIf((Predicate<BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onRotate$1(net.minecraft.core.BlockPos ), (Lnet/minecraft/core/BlockPos;)Z)((mJ)this));
                                var44_28.addAll(this.aq);
                                break block176;
                            }
                            for (var45_29 = var39_22 - var43_27; var45_29 <= var39_22 + var43_27; ++var45_29) {
                                for (var46_30 = var41_25 - var43_27; var46_30 <= var41_25 + var43_27; ++var46_30) {
                                    for (var47_31 = Math.max(mJ.l.level.getMinY(), var40_24 - var43_27); var47_31 <= var40_24 + var43_27; ++var47_31) {
                                        var48_32 = new BlockPos(var45_29, var47_31, var46_30);
                                        v38 = new Object[2];
                                        v38[1] = var48_32;
                                        v38[0] = var6_4;
                                        if (StringDecryptor.a("\u00fd", (Object)this, (Object)v38, (long)-600144874679213531L, (long)var2_2) == false) continue;
                                        var44_28.add(var48_32);
                                    }
                                }
                            }
                        }
                        try {
                            if (this.ac.a() != ca_.Highest) break block171;
                        }
                        catch (MatchException v39) {
                            throw v39;
                        }
                        catch (MatchException v40) {
                            throw v40;
                        }
                        // pseudo: var44_28.sort(Comparator.comparingDouble((ToDoubleFunction<BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, lambda$onRotate$2(net.minecraft.core.BlockPos ), (Lnet/minecraft/core/BlockPos;)D)()));
                        break block177;
                    }
                    if (this.ac.a() != ca_.Random) {
                        var60_33 = var42_26;
                        var59_34 = this;
                        // pseudo: var44_28.sort(Comparator.comparingDouble((ToDoubleFunction<BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, lambda$onRotate$3(net.minecraft.world.phys.Vec3 net.minecraft.core.BlockPos ), (Lnet/minecraft/core/BlockPos;)D)((mJ)var59_34, (Vec3)var60_33)));
                    }
                }
                if (var44_28.isEmpty()) {
                    v41 = new Object[2];
                    v41[1] = var28_15;
                    v41[0] = "No valid blocks in range (range/Flatten/Filter rejected all)";
                    StringDecryptor.a("r", (Object)v41, (long)-638303937471130164L, (long)var2_2);
                    v42 = this.al;
                    v43 = v42;
                    this.al = v42 + 1;
                }
                this.al = 0;
                if (!this.aj) {
                    v45 = this.am.equals(var44_28.get(0));
                }
                break block173;
                try {
                    if (v43 < this.Y.a(new Object[0])) break block172;
                }
                catch (MatchException v47) {
                    throw v47;
                }
                catch (MatchException v48) {
                    throw v48;
                }
                this.aj = true;
            }
            if (lL.x.m(new Object[0]) != false) return;
            v49 = this;
            try {
                if (v49.ad.a() != b9.CropFarmer) return;
            }
            catch (MatchException v51) {
                throw v51;
            }
            catch (MatchException v52) {
                throw v52;
            }
            if (this.ah.a() == false) return;
            v53 = new Object[2];
            v53[1] = var34_18;
            v53[0] = var1_1;
            StringDecryptor.a("\u00fd", (Object)this, (Object)v53, (long)-854212843635344187L, (long)var2_2);
            return;
            if (!v45) {
            }
            break block173;
            try {
                this.ak = this.Y.a(new Object[0]);
                this.aj = false;
                this.am.set((Vec3i)var44_28.get(0));
                v55 = this.ak;
            }
            catch (MatchException v56) {
                throw v56;
            }
            catch (MatchException v57) {
                throw v57;
            }
            if (v55 > 0) {
                return;
            }
        }
        var45_29 = 0;
        try {
            if (lL.x.m(new Object[0])) {
            }
            // pseudo: GOTO lbl_1000
        }
        catch (MatchException v58) {
            throw v58;
        }
        catch (MatchException v59) {
            throw v59;
        }
        v60 = new Object[1];
        v60[0] = var8_5;
        if (StringDecryptor.a("\u00fd", (Object)lL.x, (Object)v60, (long)-846964931632095062L, (long)var2_2) != false) {
            v61 = 1;
        } else lbl_1000:
        // 2 sources

        {
            v61 = 0;
        }
        var46_30 = v61;
        var47_31 = var46_30 != 0 ? 2 : 1;
        var48_32 = var44_28.iterator();
        while (var48_32.hasNext() != false) {
            block174: {
                var49_35 = (BlockPos)var48_32.next();
                if (var45_29 >= var47_31) {
                    return;
                }
                v62 = new Object[1];
                v62[0] = var32_17;
                v63 = new Object[4];
                v63[3] = (double)this.M.a(new Object[0]);
                v63[2] = (boolean)StringDecryptor.a("\u00fd", (Object)this, (Object)v62, (long)-705336922675514776L, (long)var2_2);
                v63[1] = var49_35;
                v63[0] = var30_16;
                var50_36 = u9.a(v63);
                if (var50_36 == null) {
                    var56_40 = this.M.a(new Object[0]);
                    var57_41 = this.N.a();
                    var58_42 = var49_35.toShortString();
                    v64 = new Object[2];
                    v64[1] = var28_15;
                    v64[0] = "Candidate " + var58_42 + " has no reachable face (RayCast=" + var57_41 + ", Range=" + var56_40 + ")";
                    StringDecryptor.a("r", (Object)v64, (long)-638303937471130164L, (long)var2_2);
                    continue;
                }
                var51_37 = new Vec3((double)var49_35.getX() + 0.5 + (double)var50_36.getUnitVec3i().getX() * 0.5, (double)var49_35.getY() + 0.5 + (double)var50_36.getUnitVec3i().getY() * 0.5, (double)var49_35.getZ() + 0.5 + (double)var50_36.getUnitVec3i().getZ() * 0.5);
                v65 = new Object[2];
                v65[1] = var16_9;
                v65[0] = var51_37;
                var52_38 = t6.a(v65);
                this.ao = null;
                this.aj = false;
                if (lL.x.m(new Object[0])) {
                }
                if (this.ad.a() == b9.CropFarmer && this.ah.a().booleanValue()) {
                    v67 = new Object[2];
                    v67[1] = var36_19;
                    v67[0] = mJ.l.level.getBlockState(var49_35).getBlock();
                    var53_39 = StringDecryptor.a("r", (Object)v67, (long)-580909318558280877L, (long)var2_2);
                } else {
                    var53_39 = null;
                }
                v68 = var54_43 = this.X.a() != dP.Off;
                if (var54_43) {
                    v69 = new Object[3];
                    v69[2] = var20_11;
                    v69[1] = (dP)this.X.a();
                    v69[0] = var49_35;
                    this.ax = tx_.a(v69);
                } else {
                    this.ax = -1;
                }
                var55_44 = var54_43;
                var64_45 = var53_39;
                var63_46 = var55_44;
                var62_47 = var49_35;
                var61_48 = this;
                // pseudo: this.ao = new jT((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onRotate$4(net.minecraft.core.BlockPos boolean net.minecraft.world.item.Item ), ()V)((mJ)var61_48, (BlockPos)var62_47, (boolean)var63_46, (Item)var64_45), var52_38[0], var52_38[1], this.L.a());
                try {
                    if (!this.ao.a) break block174;
                }
                catch (MatchException v70) {
                    throw v70;
                }
                catch (MatchException v71) {
                    throw v71;
                }
                var1_1.e = this.ao.c;
                var1_1.f = this.ao.d;
                var1_1.a(new Object[0]);
            }
            this.am.set(var49_35);
            this.an = var49_35;
            v72 = new Object[2];
            v72[1] = var28_15;
            v72[0] = "Mining " + var49_35.toShortString() + " face=" + String.valueOf(var50_36);
            StringDecryptor.a("r", (Object)v72, (long)-638303937471130164L, (long)var2_2);
            return;
            try {
                v73 = var45_29++;
            }
            catch (MatchException v74) {
                throw v74;
            }
            catch (MatchException v75) {
                throw v75;
            }
            if (v73 == 0) {
                v76 = new Object[6];
                v76[5] = true;
                v76[4] = Float.valueOf(0.0f);
                v76[3] = var12_7;
                v76[2] = 0;
                v76[1] = var50_36;
                v76[0] = var49_35;
                var53_39 = gq_.a(v76);
                StringDecryptor.a("\u00fd", (Object)lL.x, (Object)var53_39, (long)-714004309418982074L, (long)var2_2);
                this.am.set(var49_35);
                this.aT.put(var49_35, System.currentTimeMillis());
                continue;
            }
            if (var45_29 != 1) continue;
            this.au = var49_35;
            this.at = this.aa.a(new Object[0]);
            ++var45_29;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gH gH2) {
        boolean bl;
        long l;
        long l10;
        long l11;
        block42: {
            long l12;
            long l13 = l12 = bb ^ 0x87B5B6F0276L;
            long l14 = l13 ^ 0x545BBCE91397L;
            l11 = l13 ^ 0x26DC81311E96L;
            l10 = l13 ^ 0x39A4DB610407L;
            long l15 = l13 ^ 0x2EE162380ACL;
            long l16 = l13 ^ 0x171388AB6D8BL;
            l = l13 ^ 0x4409B2F08E21L;
            String string = b8.b();
            Object[] objectArray = new Object[1];
            objectArray[0] = l14;
            if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-69759305396074463L, (long)l12) == b_.Ghost) {
                try {
                    if (gH2.b != a__.Vanilla) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = gH2;
                objectArray2[0] = l15;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-112294110770224420L, (long)l12);
                return;
            }
            if (gH2.b == a__.Vanilla) {
                return;
            }
            try {
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l14;
                if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-69759305396074463L, (long)l12) != b_.Creative) break block42;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l16;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-115530127882767237L, (long)l12);
            return;
        }
        if (this.ao != null) {
            block43: {
                mJ mJ2;
                try {
                    mJ2 = this;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (mJ2.ax == -1) break block43;
                mJ mJ3 = this;
                if (mJ3.X.a() == dP.Off) break block43;
                Object[] objectArray = new Object[3];
                objectArray[2] = this.ax;
                objectArray[1] = l10;
                objectArray[0] = ((dP)this.X.a()).swapMode;
                this.aw.a(objectArray);
            }
            this.ao.e.run();
            Object[] objectArray = new Object[1];
            objectArray[0] = l11;
            this.aw.a(objectArray);
            this.ax = -1;
            this.ao = null;
        }
        if (this.aA == null) return;
        try {
            bl = gH2.f(new Object[0]);
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (bl) return;
        tE tE2 = this.az;
        Object[] objectArray = new Object[3];
        objectArray[2] = this.aB;
        objectArray[1] = l10;
        objectArray[0] = (dN)this.ai.a();
        if (tE2.a(objectArray)) {
            Object[] objectArray5 = new Object[5];
            objectArray5[4] = InteractionHand.MAIN_HAND;
            objectArray5[3] = l;
            objectArray5[2] = this.aA;
            objectArray5[1] = d2.Packet;
            objectArray5[0] = this;
            gH2.d(objectArray5);
        }
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l11;
        this.az.a(objectArray6);
        this.aA = null;
        this.aB = -1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void e(Object[] var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v26 = null;
        Object v27 = null;
        Object v29 = null;
        Object v3 = null;
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object[] v35 = new Object[0];
        Object[] v36 = new Object[0];
        Object[] v37 = new Object[0];
        Object v38 = null;
        Object v39 = null;
        Object v3999810 = null;
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object v42 = null;
        Object v43 = null;
        Object v44 = null;
        Object[] v45 = new Object[0];
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        long var11_7 = 0L;
        long var13_8 = 0L;
        long var15_9 = 0L;
        Object var17_10 = null;
        Object var18_11 = null;
        Object var19_12 = null;
        Object var20_13 = null;
        Object var21_14 = null;
        Object var22_15 = null;
        Object var23_16 = null;
        Object var24_17 = null;
        Object var24_18 = null;
        Object var25_19 = null;
        Object var25_21 = null;
        Object var25_22 = null;
        Object var26_23 = null;
        Object var26_24 = null;
        Object var27_25 = null;
        Object var28_27 = null;
        Object var29_26 = null;
        long var2_3 = 0L;
        Object var4_2 = null;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block106: {
            block105: {
                block104: {
                    block102: {
                        block103: {
                            block108: {
                                block100: {
                                    block101: {
                                        block95: {
                                            block96: {
                                                block98: {
                                                    block99: {
                                                        block107: {
                                                            block97: {
                                                                var4_2 = (RotationEvent)var1_1[0];
                                                                var2_3 = (Long)var1_1[1];
                                                                v0 = var2_3 = mJ.bb ^ var2_3;
                                                                var5_4 = v0 ^ 44915983947901L;
                                                                var7_5 = v0 ^ 3065446907069L;
                                                                var9_6 = v0 ^ 72824091884740L;
                                                                var11_7 = v0 ^ 49773490965287L;
                                                                var13_8 = v0 ^ 110233617097697L;
                                                                var15_9 = v0 ^ 9745643561803L;
                                                                var17_10 = StringDecryptor.a("r", (long)2232372946181119189L, (long)var2_3);
                                                                v1 = new Object[3];
                                                                v1[2] = (boolean)this.L.a();
                                                                v1[1] = var5_4;
                                                                v1[0] = (RotationMode)this.J.a();
                                                                v2 = var4_2.b(v1);
                                                                if (var17_10 != null) {
                                                                    if (v2 != 0) {
                                                                        return;
                                                                    }
                                                                    v2 = this.ak;
                                                                }
                                                                if (var17_10 != null) {
                                                                    block94: {
                                                                        try {
                                                                            if (v2 <= 0) break block94;
                                                                        }
                                                                        catch (MatchException v3) {
                                                                            throw v3;
                                                                        }
                                                                        catch (MatchException v4) {
                                                                            throw v4;
                                                                        }
                                                                        --this.ak;
                                                                        return;
                                                                    }
                                                                    v2 = mJ.l.player.getBlockX();
                                                                }
                                                                var18_11 = v2;
                                                                var19_12 = mJ.l.player.getBlockY();
                                                                var20_13 = mJ.l.player.getBlockZ();
                                                                var21_14 = t6.a(new Object[]{mJ.l.player});
                                                                var22_15 = (int)Math.ceil(this.M.a(new Object[0])) + 1;
                                                                var23_16 = new ArrayList<BlockPos>();
                                                                var24_17 = var18_11 - var22_15;
                                                                block65: while (true) {
                                                                    v5 = var24_17;
                                                                    block66: while (v5 <= var18_11 + var22_15) {
                                                                        v6 = var20_13 - var22_15;
                                                                        v7 = var17_10;
                                                                        if (var2_3 < 0L) break block95;
                                                                        if (v7 == null) break block96;
                                                                        block67: for (var25_19 = v3999810; var25_19 <= var20_13 + var22_15; ++var25_19) {
                                                                            v5 = Math.max(mJ.l.level.getMinY(), var19_12 - var22_15);
                                                                            block68: while (var17_10 != null) {
                                                                                var26_23 = v5;
                                                                                while (var26_23 <= var19_12 + var22_15) {
                                                                                    var27_25 = new BlockPos(var24_17, var26_23, var25_19);
                                                                                    v8 = var17_10;
                                                                                    if (var2_3 >= 0L) {
                                                                                        if (v8 != null) {
                                                                                            v9 = new Object[2];
                                                                                            v9[1] = var27_25;
                                                                                            v9[0] = var7_5;
                                                                                            v10 = StringDecryptor.a("\u00fd", (Object)this, (Object)v9, (long)2149891552957794395L, (long)var2_3);
                                                                                            if (var2_3 <= 0L) continue block68;
                                                                                            if (var2_3 >= 0L && v10 != false) {
                                                                                                var23_16.add((BlockPos)var27_25);
                                                                                            }
                                                                                            ++var26_23;
                                                                                        }
                                                                                        v8 = var17_10;
                                                                                    }
                                                                                    if (v8 != null) continue;
                                                                                }
                                                                                v11 = var17_10;
                                                                                if (var2_3 < 0L) continue block65;
                                                                                if (v11 != null) continue block67;
                                                                            }
                                                                            continue block66;
                                                                        }
                                                                        {
                                                                            ++var24_17;
                                                                            v11 = var17_10;
                                                                            if (var2_3 < 0L) { /* pseudo: GOTO lbl98 */ }
                                                                            if (v11 != null) continue block65;
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                                }
                                                                v12 = this;
                                                                if (var2_3 < 0L) break block102;
                                                                v13 = v12.ac.a();
                                                                v14 = ca_.Highest;
                                                                if (var2_3 < 0L || var17_10 == null) break block107;
                                                                try {
                                                                    if (v13 != v14) break block97;
                                                                }
                                                                catch (MatchException v15) {
                                                                    throw v15;
                                                                }
                                                                catch (MatchException v16) {
                                                                    throw v16;
                                                                }
                                                                v17 = var23_16;
                                                                if (var2_3 <= 0L) break block98;
                                                                // pseudo: v17.sort(Comparator.comparingDouble((ToDoubleFunction<BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, lambda$onRotateCreative$0(net.minecraft.core.BlockPos ), (Lnet/minecraft/core/BlockPos;)D)()));
                                                                v11 = var17_10;
lbl98:
                                                                // 2 sources

                                                                if (v11 != null) break block99;
                                                            }
                                                            v13 = this.ac.a();
                                                            v14 = ca_.Random;
                                                        }
                                                        if (v13 != v14) {
                                                            var29_26 = var21_14;
                                                            var28_27 = this;
                                                            // pseudo: var23_16.sort(Comparator.comparingDouble((ToDoubleFunction<BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, lambda$onRotateCreative$1(net.minecraft.world.phys.Vec3 net.minecraft.core.BlockPos ), (Lnet/minecraft/core/BlockPos;)D)((mJ)var28_27, (Vec3)var29_26)));
                                                        }
                                                    }
                                                    v17 = var23_16;
                                                }
                                                v6 = (int)v17.isEmpty();
                                            }
                                            if (var2_3 <= 0L) break block108;
                                            v7 = var17_10;
                                        }
                                        if (v7 == null) break block108;
                                        try {
                                            if (v6 == 0) break block100;
                                        }
                                        catch (MatchException v19) {
                                            throw v19;
                                        }
                                        catch (MatchException v20) {
                                            throw v20;
                                        }
                                        v21 = this;
                                        v22 = v21;
                                        v23 = v21.al;
                                        if (var17_10 == null) break block101;
                                        v22.al = v23 + 1;
                                        if (v23 < this.Y.a(new Object[0])) return;
                                        v22 = this;
                                        v23 = 1;
                                    }
                                    v22.aj = v23;
                                    return;
                                }
                                this.al = 0;
                                v12 = this;
                                if (var17_10 == null) break block102;
                                v6 = (int)v12.aj;
                            }
                            if (v6 == 0) {
                                try {
                                    v12 = this;
                                    if (var17_10 == null) break block102;
                                }
                                catch (MatchException v26) {
                                    throw v26;
                                }
                                catch (MatchException v27) {
                                    throw v27;
                                }
                                if (v12.am.equals(var23_16.get(0))) break block103;
                                this.ak = this.Y.a(new Object[0]);
                                this.aj = false;
                                this.am.set((Vec3i)var23_16.get(0));
                                if (var2_3 < 0L) break block104;
                                v29 = this;
                                if (v29.ak > 0) {
                                    return;
                                }
                            }
                        }
                        v12 = this;
                    }
                    v12.av.clear();
                }
                for (BlockPos var25_21 : var23_16) {
                    v32 = this.av.size();
                    if (var2_3 <= 0L || var2_3 <= 0L || var17_10 == null) break block105;
                    try {
                        if (v32 >= this.U.a(new Object[0])) {
                            break;
                        }
                    }
                    catch (MatchException v33) {
                        throw v33;
                    }
                    catch (MatchException v34) {
                        throw v34;
                    }
                    v35 = new Object[2];
                    v35[1] = var25_21;
                    v35[0] = var11_7;
                    var26_23 = (int)u9.d(v35);
                    v36 = new Object[1];
                    v36[0] = var15_9;
                    v37 = new Object[4];
                    v37[3] = (double)this.M.a(new Object[0]);
                    v37[2] = (boolean)StringDecryptor.a("\u00fd", (Object)this, (Object)v36, (long)2037890233611425814L, (long)var2_3);
                    v37[1] = var25_21;
                    v37[0] = var13_8;
                    var27_25 = u9.a(v37);
                    if (var2_3 >= 0L) {
                        try {
                            if (var27_25 == null) {
                                continue;
                            }
                        }
                        catch (MatchException v38) {
                            throw v38;
                        }
                        catch (MatchException v39) {
                            throw v39;
                        }
                        this.av.add(new vL(var25_21, (Direction)var27_25));
                        this.am.set(var25_21);
                    }
                    try {
                        if (var26_23 != 0) continue;
                    }
                    catch (MatchException v40) {
                        throw v40;
                    }
                    catch (MatchException v41) {
                        throw v41;
                    }
                    if (this.V.a().booleanValue()) continue;
                }
                v42 = this;
                if (var17_10 == null) break block106;
                v32 = v42.av.isEmpty();
            }
            if (v32 == 0) {
                try {
                    v42 = this;
                    if (var17_10 == null) break block106;
                }
                catch (MatchException v43) {
                    throw v43;
                }
                catch (MatchException v44) {
                    throw v44;
                }
                if (v42.L.a().booleanValue()) {
                    var24_18 = (vL)this.av.get(0);
                    var25_22 = new Vec3((double)var24_18.bo.getX() + 0.5 + (double)var24_18.a.getUnitVec3i().getX() * 0.5, (double)var24_18.bo.getY() + 0.5 + (double)var24_18.a.getUnitVec3i().getY() * 0.5, (double)var24_18.bo.getZ() + 0.5 + (double)var24_18.a.getUnitVec3i().getZ() * 0.5);
                    v45 = new Object[2];
                    v45[1] = var9_6;
                    v45[0] = var25_22;
                    var26_24 = t6.a(v45);
                    var4_2.e = var26_24[0];
                    var4_2.f = var26_24[1];
                    var4_2.a(new Object[0]);
                }
            }
            v42 = this;
        }
        v42.aj = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void f(Object[] objectArray) {
        block32: {
            mJ mJ2;
            block33: {
                long l = (Long)objectArray[0];
                long l10 = l = bb ^ l;
                long l11 = l10 ^ 0x73F1F1A135C9L;
                long l12 = l10 ^ 0x107076B8157DL;
                long l13 = l10 ^ 0x7DC63CB311FDL;
                Iterator iterator = this.av.iterator();
                CallSite callSite = StringDecryptor.a("r", (long)7551661297481689827L, (long)l);
                while (iterator.hasNext()) {
                    boolean bl;
                    vL vL2;
                    block40: {
                        block38: {
                            block37: {
                                CallSite callSite2;
                                block39: {
                                    block35: {
                                        block36: {
                                            block34: {
                                                boolean bl2;
                                                vL2 = (vL)iterator.next();
                                                if (l < 0L) break block32;
                                                mJ2 = this;
                                                if (callSite == null) break block33;
                                                try {
                                                    bl2 = mJ2.V.a();
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                if (!bl2) break block34;
                                                Object[] objectArray2 = new Object[2];
                                                objectArray2[1] = 2;
                                                objectArray2[0] = l11;
                                                bl = sq_.b(objectArray2);
                                                callSite2 = callSite;
                                                if (l <= 0L) break block35;
                                                if (callSite2 == null) break block36;
                                                if (!bl && l >= 0L) break;
                                            }
                                            bl = this.V.a();
                                        }
                                        callSite2 = callSite;
                                    }
                                    if (l < 0L) break block39;
                                    if (callSite2 != null) {
                                        try {
                                            if (!bl) break block37;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        mJ.l.getConnection().send(new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.START_DESTROY_BLOCK, vL2.bo, vL2.a));
                                        mJ.l.getConnection().send(new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.STOP_DESTROY_BLOCK, vL2.bo, vL2.a));
                                        bl = this.W.a();
                                    }
                                    if (l < 0L) break block40;
                                    callSite2 = callSite;
                                }
                                if (callSite2 == null) break block40;
                                try {
                                    if (!bl) break block38;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                mJ.l.player.swing(InteractionHand.MAIN_HAND);
                                if (l >= 0L) {
                                    // empty if block
                                }
                                break block38;
                            }
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l12;
                            Object[] objectArray4 = new Object[4];
                            objectArray4[3] = (boolean)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)7673591652832964128L, (long)l);
                            objectArray4[2] = (double)this.M.a(new Object[0]);
                            objectArray4[1] = l13;
                            objectArray4[0] = vL2.bo;
                            u9.a(objectArray4);
                        }
                        bl = this.A.a();
                    }
                    if (!bl) continue;
                    this.aT.put(vL2.bo, System.currentTimeMillis());
                }
                if (l < 0L) break block32;
                mJ2 = this;
            }
            mJ2.av.clear();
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
    private void a(gZ var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object[] v13 = new Object[0];
        Object[] v14 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object[] v5 = new Object[0];
        Object[] v6 = new Object[0];
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        Object var12_7 = null;
        Object var13_8 = null;
        Object var14_9 = null;
        Object var15_10 = null;
        Object var16_11 = null;
        Object var17_12 = null;
        Object var18_13 = null;
        Object var19_14 = null;
        Object var20_15 = null;
        Object var21_16 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block37: {
            v0 = var2_2 = mJ.bb ^ 32994593774287L;
            var4_3 = v0 ^ 47426944185837L;
            var6_4 = v0 ^ 110731468806292L;
            var8_5 = v0 ^ 63874510407069L;
            var10_6 = v0 ^ 98561303288360L;
            var12_7 = b8.b();
            if (this.ad.a() != b9.Vein) return;
            try {
                v1 = mJ.l;
            }
            catch (MatchException v2) {
                throw v2;
            }
            catch (MatchException v3) {
                throw v3;
            }
            if (v1.level == null) return;
            if (mJ.l.player == null) {
                return;
            }
            v5 = new Object[1];
            v5[0] = var8_5;
            StringDecryptor.a("\u00fd", (Object)this, (Object)v5, (long)7492852846460847650L, (long)var2_2);
            var13_8 = var1_1.a(new Object[0]).immutable();
            try {
                v6 = new Object[2];
                v6[1] = var1_1.a(new Object[0]);
                v6[0] = var10_6;
                if (StringDecryptor.a("\u00fd", (Object)this, (Object)v6, (long)7457245551404982182L, (long)var2_2) != false) break block37;
            }
            catch (MatchException v7) {
                throw v7;
            }
            catch (MatchException v8) {
                throw v8;
            }
            this.ap = null;
            this.aq.clear();
            return;
        }
        if (this.ap == var1_1.a(new Object[0]).getBlock()) {
            try {
                v9 = this.aq;
            }
            catch (MatchException v10) {
                throw v10;
            }
            catch (MatchException v11) {
                throw v11;
            }
            if (v9.remove(var13_8)) {
                return;
            }
        }
        this.ap = var1_1.a(new Object[0]).getBlock();
        this.aq.clear();
        this.an = null;
        this.ao = null;
        this.au = null;
        var14_9 = new ArrayDeque<BlockPos>();
        var15_10 = new HashSet<BlockPos>();
        var14_9.add(var13_8);
        block30: while (true) {
            if (var14_9.isEmpty()) {
                this.aq.remove(var13_8);
                v13 = new Object[2];
                v13[1] = var6_4;
                v13[0] = "Captured " + this.aq.size() + " connected " + this.ap.getName().getString() + " block(s)";
                StringDecryptor.a("r", (Object)v13, (long)7448438999115646390L, (long)var2_2);
                return;
            }
            var16_11 = (BlockPos)var14_9.removeFirst();
            if (!var15_10.add(var16_11)) continue;
            v14 = new Object[3];
            v14[2] = (double)this.M.a(new Object[0]);
            v14[1] = var4_3;
            v14[0] = var16_11;
            if (StringDecryptor.a("\u00fd", (Object)this, (Object)v14, (long)7360673422617350360L, (long)var2_2) == false || !mJ.l.level.hasChunkAt(var16_11) || mJ.l.level.getBlockState(var16_11).getBlock() != this.ap) continue;
            this.aq.add(var16_11.immutable());
            var17_12 = Direction.values();
            var18_13 = var17_12.length;
            var19_14 = 0;
            while (true) {
                if (var19_14 < var18_13) { /* pseudo: break */ }
                continue block30;
                var20_15 = var17_12[var19_14];
                var21_16 = var16_11.relative(var20_15);
                if (!var15_10.contains(var21_16)) {
                    var14_9.addLast(var21_16);
                }
                ++var19_14;
            }
            break;
        }
    }

    // removed duplicate method
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean e() {
        long l = bb ^ 0xA317AC3C5F2L;
        long l10 = l ^ 0x56119D45D413L;
        String string = b8.b();
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        try {
            if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)4074675752585007013L, (long)l) != b_.Ghost) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (this.ad.a() != b9.Bed) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void g(Object[] objectArray) {
        b9 b92;
        CallSite callSite;
        long l;
        block9: {
            l = (Long)objectArray[0];
            long l10 = (l = bb ^ l) ^ 0x2A5F268DB7B3L;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)6569718644445703173L, (long)l);
            CallSite callSite2 = StringDecryptor.a("r", (long)6369172400436157004L, (long)l);
            b92 = (b9)this.ad.a();
            if (callSite2 == null) return;
            try {
                if (callSite != this.ar) break block9;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (l <= 0L) return;
            if (b92 == this.as) {
                return;
            }
        }
        mJ.l.options.keyAttack.setDown(false);
        this.an = null;
        this.ao = null;
        this.au = null;
        this.av.clear();
        this.aC = null;
        this.aD = null;
        this.aF = null;
        this.aG.clear();
        this.ap = null;
        this.aq.clear();
        StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)6446653431515140724L, (long)l);
        this.aj = true;
        this.ak = 0;
        this.ar = callSite;
        this.as = b92;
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
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void x(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        block205: {
            block215: {
                Direction direction;
                block216: {
                    Direction direction2;
                    block208: {
                        block206: {
                            block204: {
                                block198: {
                                    block201: {
                                        block199: {
                                            Vec3 vec3;
                                            long l15;
                                            block196: {
                                                block197: {
                                                    block195: {
                                                        l14 = (Long)objectArray[0];
                                                        long l16 = l14 = bb ^ l14;
                                                        l13 = l16 ^ 0x4EC15AF33DC8L;
                                                        long l17 = l16 ^ 0x7642CB3E6F5BL;
                                                        l12 = l16 ^ 0x6310CD99E3E5L;
                                                        l15 = l16 ^ 0x29E739FF89D5L;
                                                        l11 = l16 ^ 0x284923BA6294L;
                                                        l10 = l16 ^ 0x7273C601D1C5L;
                                                        l = l16 ^ 0x33F2C41768F5L;
                                                        CallSite callSite2 = StringDecryptor.a("r", (long)-6949134124049375840L, (long)l14);
                                                        try {
                                                            if (StringDecryptor.a("\u00fd", (Object)this, (long)-7169984944949914756L, (long)l14) == false) break block195;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        Object[] objectArray2 = new Object[1];
                                                        objectArray2[0] = l17;
                                                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-6990278547960477769L, (long)l14);
                                                        return;
                                                    }
                                                    vec3 = mJ.l.player.getEyePosition();
                                                    if (!this.aG.isEmpty()) {
                                                    }
                                                    break block196;
                                                    mJ mJ2 = this;
                                                    if (mJ2.aH != null) {
                                                    }
                                                    break block197;
                                                    double d = this.aH.distanceToSqr(vec3) - 0.01;
                                                    double d9 = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                                                    if (d9 <= 0) break block196;
                                                }
                                                Object[] objectArray3 = new Object[2];
                                                objectArray3[1] = l12;
                                                objectArray3[0] = "View moved, clearing " + this.aG.size() + " occluded target(s) for re-evaluation";
                                                StringDecryptor.a("r", (Object)objectArray3, (long)-7192481241794298169L, (long)l14);
                                                this.aG.clear();
                                                break block196;
                                                if (true) { // pseudo catch (MatchException matchException)
                                                    throw matchException;
                                                }
                                            }
                                            this.aH = vec3;
                                            if (this.ak > 0) {
                                                Object[] objectArray4 = new Object[2];
                                                objectArray4[1] = l12;
                                                objectArray4[0] = "Gated by Interval setting (" + this.ak + " ticks left)";
                                                StringDecryptor.a("r", (Object)objectArray4, (long)-7192481241794298169L, (long)l14);
                                                --this.ak;
                                                return;
                                            }
                                            Object[] objectArray5 = new Object[1];
                                            objectArray5[0] = l15;
                                            callSite = StringDecryptor.a("r", (Object)objectArray5, (long)-7201662903226799026L, (long)l14);
                                            if (this.aC != null) {
                                            }
                                            break block198;
                                            boolean bl = this.aJ;
                                            if (!bl) {
                                            }
                                            break block198;
                                            Object[] objectArray6 = new Object[2];
                                            objectArray6[1] = this.aC;
                                            objectArray6[0] = l13;
                                            CallSite callSite3 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)-7160513456909252306L, (long)l14);
                                            if (callSite3 == false) {
                                            }
                                            break block198;
                                            Object[] objectArray7 = new Object[2];
                                            objectArray7[1] = l12;
                                            objectArray7[0] = "Ghost target " + this.aC.toShortString() + " no longer valid, clearing";
                                            StringDecryptor.a("r", (Object)objectArray7, (long)-7192481241794298169L, (long)l14);
                                            mJ.l.options.keyAttack.setDown(false);
                                            this.aG.clear();
                                            boolean bl2 = this.ah.a();
                                            if (bl2) {
                                            }
                                            break block199;
                                            mJ mJ3 = this;
                                            if (mJ3.aM != null) {
                                            }
                                            break block199;
                                            boolean bl3 = mJ.l.level.getBlockState(this.aC).isAir();
                                            if (!bl3) break block199;
                                            this.ay.put(new BlockPos(this.aC), new vM(System.currentTimeMillis(), this.aM));
                                            break block199;
                                            if (true) { // pseudo catch (MatchException matchException)
                                                throw matchException;
                                            }
                                        }
                                        if (this.E.a().booleanValue()) {
                                            mJ mJ4 = this;
                                            if (mJ4.A.a().booleanValue()) {
                                            }
                                            break block201;
                                            BlockState blockState = mJ.l.level.getBlockState(this.aC);
                                            if (!blockState.isAir()) break block201;
                                            this.aU.put(this.aC, System.currentTimeMillis());
                                            break block201;
                                            if (true) { // pseudo catch (MatchException matchException)
                                                throw matchException;
                                            }
                                        }
                                    }
                                    this.aC = null;
                                    this.aD = null;
                                    this.aF = null;
                                    this.aM = null;
                                }
                                if (this.aJ) {
                                    block203: {
                                        mJ mJ5 = this;
                                        if (mJ5.aK != null) {
                                        }
                                        break block203;
                                        try {
                                            if (mJ.l.level.getBlockState(this.aK).isAir()) break block204;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                    }
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-6942024437354086539L, (long)l14);
                                }
                            }
                            if (this.aC == null) break block205;
                            if (!this.aJ) {
                            }
                            break block205;
                            mJ mJ6 = this;
                            if (!mJ6.aG.contains(this.aC)) break block206;
                            Object[] objectArray8 = new Object[2];
                            objectArray8[1] = l12;
                            objectArray8[0] = "Sticky ghost target " + this.aC.toShortString() + " has no unoccluded aim point, dropping to rescan";
                            StringDecryptor.a("r", (Object)objectArray8, (long)-7192481241794298169L, (long)l14);
                            mJ.l.options.keyAttack.setDown(false);
                            this.aC = null;
                            this.aD = null;
                            this.aF = null;
                            break block205;
                            if (true) { // pseudo catch (MatchException matchException)
                                throw matchException;
                            }
                        }
                        Object[] objectArray9 = new Object[4];
                        objectArray9[3] = (double)callSite;
                        objectArray9[2] = true;
                        objectArray9[1] = this.aC;
                        objectArray9[0] = l11;
                        direction2 = u9.a(objectArray9);
                        if (direction2 == null) break block215;
                        mJ mJ7 = this;
                        if (this.ad.a() != b9.CropFarmer) break block208;
                        direction = Direction.UP;
                        break block216;
                        if (true) { // pseudo catch (MatchException matchException)
                            throw matchException;
                        }
                    }
                    direction = direction2;
                }
                mJ7.aD = direction;
                return;
            }
            Object[] objectArray10 = new Object[2];
            objectArray10[1] = l12;
            objectArray10[0] = "Sticky ghost target " + this.aC.toShortString() + " out of reach, dropping";
            StringDecryptor.a("r", (Object)objectArray10, (long)-7192481241794298169L, (long)l14);
            mJ.l.options.keyAttack.setDown(false);
            this.aC = null;
            this.aD = null;
            this.aF = null;
        }
        int n = mJ.l.player.getBlockX();
        int n10 = mJ.l.player.getBlockY();
        int n11 = mJ.l.player.getBlockZ();
        Vec3 vec3 = t6.a(new Object[]{mJ.l.player});
        int n12 = (int)Math.ceil((double)callSite) + 1;
        ArrayList<BlockPos> arrayList = new ArrayList<BlockPos>();
        int n13 = n - n12;
        block169: while (true) {
            block217: {
                block221: {
                    block222: {
                        block219: {
                            BlockPos blockPos2;
                            block220: {
                                block213: {
                                    Direction direction;
                                    block212: {
                                        block210: {
                                            block218: {
                                                block209: {
                                                    if (n13 <= n + n12) break block217;
                                                    if (this.ac.a() != ca_.Highest) break block209;
                                                    arrayList.sort(Comparator.comparingDouble(blockPos -> -1 * blockPos.getY()));
                                                    break block218;
                                                    if (true) { // pseudo catch (MatchException matchException)
                                                        throw matchException;
                                                    }
                                                }
                                                if (this.ac.a() != ca_.Random) {
                                                    Vec3 vec32 = vec3;
                                                    mJ mJ8 = this;
                                                    arrayList.sort(Comparator.comparingDouble(blockPos -> {
                                                        long l = bb ^ 0x4C38FDB8914BL;
                                                        double d = vec32.distanceToSqr((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5);
                                                        int n = this.ac.a() == ca_.Closest ? 1 : -1;
                                                        return d * (double)n;
                                                    }));
                                                }
                                            }
                                            if (arrayList.isEmpty()) break block219;
                                            mJ mJ9 = this;
                                            if (!mJ9.aJ) break block210;
                                            StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-6942024437354086539L, (long)l14);
                                            break block210;
                                            if (true) { // pseudo catch (MatchException matchException)
                                                throw matchException;
                                            }
                                        }
                                        this.al = 0;
                                        blockPos2 = (BlockPos)arrayList.get(0);
                                        Object[] objectArray11 = new Object[4];
                                        objectArray11[3] = (double)callSite;
                                        objectArray11[2] = true;
                                        objectArray11[1] = blockPos2;
                                        objectArray11[0] = l11;
                                        direction = u9.a(objectArray11);
                                        if (direction == null) {
                                            CallSite callSite4 = callSite;
                                            String string = blockPos2.toShortString();
                                            Object[] objectArray12 = new Object[2];
                                            objectArray12[1] = l12;
                                            objectArray12[0] = "Best candidate " + string + " has no reachable face (reach=" + (double)callSite4 + ")";
                                            StringDecryptor.a("r", (Object)objectArray12, (long)-7192481241794298169L, (long)l14);
                                            return;
                                        }
                                        if (this.ad.a() == b9.CropFarmer) {
                                            direction = Direction.UP;
                                        }
                                        if (!this.aj) {
                                        }
                                        break block212;
                                        boolean bl = this.am.equals(blockPos2);
                                        if (!bl) {
                                        }
                                        break block212;
                                        this.ak = this.Y.a(new Object[0]);
                                        this.aj = false;
                                        this.am.set(blockPos2);
                                        int n14 = this.ak;
                                        if (n14 > 0) {
                                            return;
                                        }
                                        break block212;
                                        if (true) { // pseudo catch (MatchException matchException)
                                            throw matchException;
                                        }
                                    }
                                    Object[] objectArray13 = new Object[2];
                                    objectArray13[1] = l12;
                                    objectArray13[0] = "New ghost target " + blockPos2.toShortString() + " face=" + String.valueOf(direction);
                                    StringDecryptor.a("r", (Object)objectArray13, (long)-7192481241794298169L, (long)l14);
                                    this.aC = blockPos2;
                                    this.aD = direction;
                                    this.aF = null;
                                    this.aJ = false;
                                    if (!this.ah.a().booleanValue()) break block213;
                                    mJ mJ10 = this;
                                    if (mJ10.ad.a() != b9.CropFarmer) break block213;
                                    Object[] objectArray14 = new Object[2];
                                    objectArray14[1] = l10;
                                    objectArray14[0] = mJ.l.level.getBlockState(blockPos2).getBlock();
                                    this.aM = StringDecryptor.a("r", (Object)objectArray14, (long)-7135012886876587944L, (long)l14);
                                    break block220;
                                    if (true) { // pseudo catch (MatchException matchException)
                                        throw matchException;
                                    }
                                }
                                this.aM = null;
                            }
                            this.am.set(blockPos2);
                            this.aj = false;
                            return;
                        }
                        if (this.al++ >= this.Y.a(new Object[0])) {
                            this.aj = true;
                        }
                        if (!this.aJ) break block221;
                        mJ mJ11 = this;
                        if (mJ11.aC == null) break block221;
                        Vec3 vec33 = new Vec3((double)this.aC.getX() + 0.5, (double)this.aC.getY() + 1.0, (double)this.aC.getZ() + 0.5);
                        if (mJ.l.player.getEyePosition().distanceTo(vec33) <= callSite) {
                            return;
                        }
                        break block222;
                        if (true) { // pseudo catch (MatchException matchException)
                            throw matchException;
                        }
                    }
                    StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-6942024437354086539L, (long)l14);
                }
                if (this.ah.a() == false) return;
                if (this.ad.a() != b9.CropFarmer) return;
                Object[] objectArray15 = new Object[1];
                objectArray15[0] = l;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray15, (long)-7070492450953288796L, (long)l14);
                return;
            }
            int n15 = n11 - n12;
            while (true) {
                if (n15 <= n11 + n12) {
                } else {
                    ++n13;
                    continue block169;
                }
                for (int i = Math.max(mJ.l.level.getMinY(), n10 - n12); i <= n10 + n12; ++i) {
                    BlockPos blockPos3 = new BlockPos(n13, i, n15);
                    Object[] objectArray16 = new Object[2];
                    objectArray16[1] = blockPos3;
                    objectArray16[0] = l13;
                    if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray16, (long)-7160513456909252306L, (long)l14) == false) continue;
                    boolean bl = this.aG.contains(blockPos3);
                    if (bl) continue;
                    arrayList.add(blockPos3);
                    continue;
                    if (true) { // pseudo catch (MatchException matchException)
                        throw matchException;
                    }
                }
                ++n15;
            }
            break;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void y(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object[] v16 = new Object[0];
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v24 = null;
        Object v25 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v32 = null;
        Object v33 = null;
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object[] v42 = new Object[0];
        Object[] v43 = new Object[0];
        Object v44 = null;
        Object[] v45 = new Object[0];
        Object v46 = null;
        Object v47 = null;
        Object v48 = null;
        Object v49 = null;
        Object v50 = null;
        Object[] v53 = new Object[0];
        Object[] v54 = new Object[0];
        Object v55 = null;
        Object v56 = null;
        Object v57 = null;
        Object v58 = null;
        Object[] v60 = new Object[0];
        Object v62 = null;
        Object v66 = null;
        Object[] v67 = new Object[0];
        Object[] v68 = new Object[0];
        Object v69 = null;
        Object v70 = null;
        Object[] v71 = new Object[0];
        Object v72 = null;
        Object v73 = null;
        Object v74 = null;
        Object[] v75 = new Object[0];
        Object[] v76 = new Object[0];
        Object[] v77 = new Object[0];
        Object v78 = null;
        Object v79 = null;
        Object v80 = null;
        Object v81 = null;
        Object v82 = null;
        Object v83 = null;
        Object v86 = null;
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        Object var18_11 = null;
        Object var19_10 = null;
        Object var20_12 = null;
        Object var21_13 = null;
        Object var22_14 = null;
        Object var22_15 = null;
        Object var22_16 = null;
        Object var24_17 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block211: {
            block202: {
                block201: {
                    block199: {
                        block200: {
                            block210: {
                                block195: {
                                    block196: {
                                        block209: {
                                            block194: {
                                                block197: {
                                                    block198: {
                                                        block208: {
                                                            block191: {
                                                                block192: {
                                                                    block193: {
                                                                        block206: {
                                                                            block207: {
                                                                                block205: {
                                                                                    block183: {
                                                                                        block184: {
                                                                                            block181: {
                                                                                                block190: {
                                                                                                    block189: {
                                                                                                        block186: {
                                                                                                            block187: {
                                                                                                                block185: {
                                                                                                                    block182: {
                                                                                                                        block204: {
                                                                                                                            block203: {
                                                                                                                                block180: {
                                                                                                                                    block178: {
                                                                                                                                        var2_2 = (Long)var1_1[0];
                                                                                                                                        v0 = var2_2 = mJ.bb ^ var2_2;
                                                                                                                                        var4_3 = v0 ^ 17877463923623L;
                                                                                                                                        var6_4 = v0 ^ 9551182190791L;
                                                                                                                                        var8_5 = v0 ^ 54811565704259L;
                                                                                                                                        var10_6 = v0 ^ 15186555576206L;
                                                                                                                                        var12_7 = v0 ^ 13615029941455L;
                                                                                                                                        var14_8 = v0 ^ 108419003947452L;
                                                                                                                                        var16_9 = v0 ^ 117640767415915L;
                                                                                                                                        var19_10 = mJ.l.player.getEyePosition();
                                                                                                                                        var18_11 = StringDecryptor.a("r", (long)708353210036931579L, (long)var2_2);
                                                                                                                                        v1 = this;
                                                                                                                                        if (var18_11 != null) {
                                                                                                                                            block179: {
                                                                                                                                                block175: {
                                                                                                                                                    block176: {
                                                                                                                                                        block177: {
                                                                                                                                                            try {
                                                                                                                                                                if (v1.aG.isEmpty()) break block175;
                                                                                                                                                            }
                                                                                                                                                            catch (MatchException v2) {
                                                                                                                                                                throw v2;
                                                                                                                                                            }
                                                                                                                                                            catch (MatchException v3) {
                                                                                                                                                                throw v3;
                                                                                                                                                            }
                                                                                                                                                            v4 = this;
                                                                                                                                                            if (var2_2 < 0L) break block176;
                                                                                                                                                            if (v4.aH == null) break block177;
                                                                                                                                                            v1 = this;
                                                                                                                                                            if (var2_2 < 0L) break block178;
                                                                                                                                                            if (var2_2 <= 0L) break block179;
                                                                                                                                                            if (!(v1.aH.distanceToSqr(var19_10) > 0.01)) break block175;
                                                                                                                                                        }
                                                                                                                                                        v4 = this;
                                                                                                                                                    }
                                                                                                                                                    v4.aG.clear();
                                                                                                                                                }
                                                                                                                                                v9 = this;
                                                                                                                                            }
                                                                                                                                            v9.aH = var19_10;
                                                                                                                                            v1 = this;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    if (v1.aC == null) { /* pseudo: GOTO lbl_1000 */ }
                                                                                                                                    try {
                                                                                                                                        v10 = mJ.l.level.getBlockState(this.aC).isAir();
                                                                                                                                        if (var18_11 == null) break block180;
                                                                                                                                    }
                                                                                                                                    catch (MatchException v11) {
                                                                                                                                        throw v11;
                                                                                                                                    }
                                                                                                                                    catch (MatchException v12) {
                                                                                                                                        throw v12;
                                                                                                                                    }
                                                                                                                                    if (v10) {
                                                                                                                                        v10 = true;
                                                                                                                                    } else lbl_1000:
                                                                                                                                    // 2 sources

                                                                                                                                    {
                                                                                                                                        v10 = false;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                var20_12 = v10;
                                                                                                                                v13 = this.aC;
                                                                                                                                if (var2_2 < 0L || var18_11 == null) break block203;
                                                                                                                                try {
                                                                                                                                    if (v13 != null) {
                                                                                                                                    }
                                                                                                                                    // pseudo: GOTO lbl_1000
                                                                                                                                }
                                                                                                                                catch (MatchException v14) {
                                                                                                                                    throw v14;
                                                                                                                                }
                                                                                                                                catch (MatchException v15) {
                                                                                                                                    throw v15;
                                                                                                                                }
                                                                                                                                v13 = this.aC;
                                                                                                                            }
                                                                                                                            v16 = new Object[2];
                                                                                                                            v16[1] = v13;
                                                                                                                            v16[0] = var4_3;
                                                                                                                            v17 = u9.b(v16);
                                                                                                                            if (var18_11 != null) {
                                                                                                                                // pseudo: if (v17) goto lbl_1000
                                                                                                                                // 1 sources

                                                                                                                                {
                                                                                                                                    v17 = true;
                                                                                                                                    // pseudo: GOTO lbl95
                                                                                                                                }
                                                                                                                            }
                                                                                                                            break block204;
                                                                                                                            // 2 sources

                                                                                                                            {
                                                                                                                                v17 = false;
                                                                                                                            }
                                                                                                                        }
                                                                                                                        var21_13 = v17;
                                                                                                                        v18 = this.aC;
                                                                                                                        if (var18_11 == null) break block205;
                                                                                                                        try {
                                                                                                                            if (v18 == null) break block181;
                                                                                                                        }
                                                                                                                        catch (MatchException v19) {
                                                                                                                            throw v19;
                                                                                                                        }
                                                                                                                        catch (MatchException v20) {
                                                                                                                            throw v20;
                                                                                                                        }
                                                                                                                        v21 = var21_13;
                                                                                                                        if (v21) break block182;
                                                                                                                        v24 = this;
                                                                                                                        v25 = var18_11;
                                                                                                                        if (var2_2 <= 0L) break block183;
                                                                                                                        if (v25 == null) break block184;
                                                                                                                        if (!v24.aG.contains(this.aC)) break block181;
                                                                                                                    }
                                                                                                                    var22_14 = this.aC;
                                                                                                                    try {
                                                                                                                        if (!this.E.a().booleanValue()) break block185;
                                                                                                                    }
                                                                                                                    catch (MatchException v27) {
                                                                                                                        throw v27;
                                                                                                                    }
                                                                                                                    catch (MatchException v28) {
                                                                                                                        throw v28;
                                                                                                                    }
                                                                                                                    v29 = this.A.a();
                                                                                                                    if (!v29) break block185;
                                                                                                                    v32 = var20_12;
                                                                                                                    v33 = var18_11;
                                                                                                                    if (var2_2 <= 0L) break block186;
                                                                                                                    if (v33 == null) break block187;
                                                                                                                    if (!v32) break block185;
                                                                                                                    this.aU.put(this.aC, System.currentTimeMillis());
                                                                                                                }
                                                                                                                v32 = var20_12;
                                                                                                            }
                                                                                                            v33 = var18_11;
                                                                                                        }
                                                                                                        if (var2_2 > 0L) {
                                                                                                            if (v33 != null) {
                                                                                                                block188: {
                                                                                                                    try {
                                                                                                                        if (!v32) break block188;
                                                                                                                    }
                                                                                                                    catch (MatchException v36) {
                                                                                                                        throw v36;
                                                                                                                    }
                                                                                                                    catch (MatchException v37) {
                                                                                                                        throw v37;
                                                                                                                    }
                                                                                                                    this.aG.clear();
                                                                                                                }
                                                                                                                this.aC = null;
                                                                                                                this.aD = null;
                                                                                                                this.aF = null;
                                                                                                                v32 = var20_12;
                                                                                                            }
                                                                                                            v33 = var18_11;
                                                                                                        }
                                                                                                        if (v33 == null) break block190;
                                                                                                        try {
                                                                                                            if (!v32) break block189;
                                                                                                        }
                                                                                                        catch (MatchException v38) {
                                                                                                            throw v38;
                                                                                                        }
                                                                                                        catch (MatchException v39) {
                                                                                                            throw v39;
                                                                                                        }
                                                                                                        v32 = this.aR;
                                                                                                        if (var2_2 <= 0L) break block190;
                                                                                                        if (var2_2 <= 0L) break block190;
                                                                                                        if (!v32) break block189;
                                                                                                        v42 = new Object[2];
                                                                                                        v42[1] = var14_8;
                                                                                                        v42[0] = var22_14;
                                                                                                        StringDecryptor.a("\u00fd", (Object)this, (Object)v42, (long)850903668535124641L, (long)var2_2);
                                                                                                        break block181;
                                                                                                    }
                                                                                                    v32 = var21_13;
                                                                                                }
                                                                                                if (v32) {
                                                                                                    StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)630599414309258179L, (long)var2_2);
                                                                                                }
                                                                                            }
                                                                                            v24 = this;
                                                                                        }
                                                                                        v25 = var18_11;
                                                                                    }
                                                                                    if (var2_2 <= 0L) break block206;
                                                                                    if (v25 == null) break block207;
                                                                                    v18 = v24.aC;
                                                                                }
                                                                                if (v18 != null) {
                                                                                    v43 = new Object[1];
                                                                                    v43[0] = var10_6;
                                                                                    var22_15 = StringDecryptor.a("r", (Object)v43, (long)744687775138282005L, (long)var2_2);
                                                                                    v44 = this;
                                                                                    if (var2_2 >= 0L && var18_11 != null) {
                                                                                        try {
                                                                                            v45 = new Object[3];
                                                                                            v45[2] = (double)var22_15;
                                                                                            v45[1] = var6_4;
                                                                                            v45[0] = this.aC;
                                                                                            if (StringDecryptor.a("\u00fd", (Object)v44, (Object)v45, (long)796150833631690226L, (long)var2_2) != false) return;
                                                                                        }
                                                                                        catch (MatchException v46) {
                                                                                            throw v46;
                                                                                        }
                                                                                        catch (MatchException v47) {
                                                                                            throw v47;
                                                                                        }
                                                                                        mJ.l.options.keyAttack.setDown(false);
                                                                                        this.aC = null;
                                                                                        this.aD = null;
                                                                                        v44 = this;
                                                                                    }
                                                                                    v44.aF = null;
                                                                                    if (var18_11 == null) {
                                                                                        return;
                                                                                    }
                                                                                }
                                                                                v24 = this;
                                                                            }
                                                                            if (var2_2 <= 0L) break block208;
                                                                            v25 = var18_11;
                                                                        }
                                                                        if (v25 == null) break block208;
                                                                        try {
                                                                            if (v24.aR) break block191;
                                                                        }
                                                                        catch (MatchException v48) {
                                                                            throw v48;
                                                                        }
                                                                        catch (MatchException v49) {
                                                                            throw v49;
                                                                        }
                                                                        v50 = this;
                                                                        if (var18_11 == null) break block192;
                                                                        if (var2_2 <= 0L) break block192;
                                                                        if (v50.aS > 0) break block193;
                                                                        v53 = new Object[1];
                                                                        v53[0] = var8_5;
                                                                        StringDecryptor.a("\u00fd", (Object)this, (Object)v53, (long)734972003753280489L, (long)var2_2);
                                                                        break block191;
                                                                    }
                                                                    --this.aS;
                                                                    v50 = this;
                                                                }
                                                                v54 = new Object[1];
                                                                v54[0] = var16_9;
                                                                StringDecryptor.a("\u00fd", (Object)v50, (Object)v54, (long)585507505083718246L, (long)var2_2);
                                                            }
                                                            v24 = this;
                                                        }
                                                        v55 = v24.aN;
                                                        if (var18_11 == null) break block196;
                                                        try {
                                                            if (v55 == null) break block194;
                                                        }
                                                        catch (MatchException v56) {
                                                            throw v56;
                                                        }
                                                        catch (MatchException v57) {
                                                            throw v57;
                                                        }
                                                        v55 = this.aN;
                                                        v58 = var18_11;
                                                        if (var2_2 < 0L) break block195;
                                                        if (v58 == null) break block196;
                                                        v60 = new Object[2];
                                                        v60[1] = v55;
                                                        v60[0] = var4_3;
                                                        if (u9.b(v60)) break block194;
                                                        v62 = this;
                                                        if (var2_2 <= 0L) break block197;
                                                        if (!v62.aR) break block198;
                                                        if (!mJ.l.level.getBlockState(this.aN).isAir()) break block198;
                                                        v66 = this;
                                                        if (var2_2 <= 0L) break block209;
                                                        v67 = new Object[2];
                                                        v67[1] = var14_8;
                                                        v67[0] = this.aN;
                                                        StringDecryptor.a("\u00fd", (Object)v66, (Object)v67, (long)850903668535124641L, (long)var2_2);
                                                        break block194;
                                                    }
                                                    v62 = this;
                                                }
                                                v68 = new Object[1];
                                                v68[0] = var8_5;
                                                StringDecryptor.a("\u00fd", (Object)v62, (Object)v68, (long)734972003753280489L, (long)var2_2);
                                            }
                                            v66 = this;
                                        }
                                        v55 = v66.aN;
                                    }
                                    if (var2_2 <= 0L) break block210;
                                    v58 = var18_11;
                                }
                                if (v58 != null) {
                                    try {
                                        if (v55 == null) return;
                                    }
                                    catch (MatchException v69) {
                                        throw v69;
                                    }
                                    catch (MatchException v70) {
                                        throw v70;
                                    }
                                    v55 = this.aN;
                                }
                            }
                            v71 = new Object[2];
                            v71[1] = v55;
                            v71[0] = var4_3;
                            v72 = u9.b(v71);
                            if (var18_11 != null) {
                                try {
                                    if (v72 == false) return;
                                }
                                catch (MatchException v73) {
                                    throw v73;
                                }
                                catch (MatchException v74) {
                                    throw v74;
                                }
                                v72 = this.aG.contains(this.aN);
                            }
                            if (v72) {
                                return;
                            }
                            v75 = new Object[1];
                            v75[0] = var10_6;
                            var22_16 = StringDecryptor.a("r", (Object)v75, (long)744687775138282005L, (long)var2_2);
                            v76 = new Object[4];
                            v76[3] = (double)var22_16;
                            v76[2] = true;
                            v76[1] = this.aN;
                            v76[0] = var12_7;
                            var24_17 = u9.a(v76);
                            if (var24_17 == null) return;
                            try {
                                v77 = new Object[3];
                                v77[2] = (double)var22_16;
                                v77[1] = var6_4;
                                v77[0] = this.aN;
                                v78 /* !! */  = StringDecryptor.a("\u00fd", (Object)this, (Object)v77, (long)796150833631690226L, (long)var2_2);
                                v79 = var18_11;
                                if (var2_2 < 0L) break block199;
                                if (v79 == null) break block200;
                            }
                            catch (MatchException v80) {
                                throw v80;
                            }
                            catch (MatchException v81) {
                                throw v81;
                            }
                            if (v78 /* !! */  == false) {
                                return;
                            }
                            v78 /* !! */  = (CallSite)this.aj;
                        }
                        v79 = var18_11;
                    }
                    if (v79 == null) break block202;
                    try {
                        if (v78 /* !! */  != false) break block201;
                    }
                    catch (MatchException v82) {
                        throw v82;
                    }
                    catch (MatchException v83) {
                        throw v83;
                    }
                    v78 /* !! */  = (CallSite)this.am.equals(this.aN);
                    if (var2_2 < 0L || var18_11 == null) break block202;
                    if (v78 /* !! */  != false) break block201;
                    this.ak = this.Y.a(new Object[0]);
                    this.am.set(this.aN);
                }
                if (var2_2 <= 0L) return;
                v86 = this;
                if (var18_11 == null) break block211;
                v78 /* !! */  = (CallSite)v86.ak;
            }
            if (v78 /* !! */  > 0) {
                --this.ak;
                return;
            }
            this.aC = this.aN;
            this.aD = var24_17;
            this.aF = null;
            this.aJ = false;
            this.am.set(this.aC);
            this.aj = false;
            v86 = this;
        }
        v86.aR = true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void z(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = bb ^ l;
        long l11 = l10 ^ 0x7CF281AC0BEBL;
        long l12 = l10 ^ 0x6C3CA1A4455AL;
        long l13 = l10 ^ 0x94DB8419B28L;
        CallSite callSite = StringDecryptor.a("r", (long)-5433609657649924424L, (long)l);
        StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-5367387642900005248L, (long)l);
        this.aS = 20;
        CallSite callSite2 = callSite;
        BlockPos blockPos = mJ.l.player.blockPosition();
        int n = this.af.a(new Object[0]);
        ArrayList<BlockPos> arrayList = new ArrayList<BlockPos>();
        for (BlockPos blockPos2 : BlockPos.betweenClosed(blockPos.offset(-n, -n, -n), blockPos.offset(n, n, n))) {
            try {
                if (!mJ.l.level.hasChunkAt(blockPos2)) continue;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (!(mJ.l.level.getBlockState(blockPos2).getBlock() instanceof BedBlock)) continue;
            arrayList.add(blockPos2.immutable());
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = this::a;
        objectArray2[2] = l11;
        objectArray2[1] = arrayList;
        objectArray2[0] = mJ.l.level;
        for (wf_ wf_2 : u0.a(objectArray2)) {
            try {
                if (wf_2.b7()) continue;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            arrayList2.addAll(wf_2.b5());
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        double d = arrayList2.stream().mapToDouble(wg::b_).min().orElse(Double.POSITIVE_INFINITY);
        if (!Double.isFinite(d)) {
            return;
        }
        HashMap<BlockPos, wg> hashMap = new HashMap<BlockPos, wg>();
        Iterator iterator = arrayList2.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                this.aQ = hashMap.values().stream().sorted(Comparator.comparingInt(wg2 -> wg2.b8().getX()).thenComparingInt(wg2 -> wg2.b8().getY()).thenComparingInt(wg2 -> wg2.b8().getZ())).toList();
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l13;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-5376382840932817115L, (long)l);
                return;
            }
            wg wg4 = (wg)iterator.next();
            try {
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = d;
                objectArray4[1] = l12;
                objectArray4[0] = wg4.b_();
                if (StringDecryptor.a("r", (Object)objectArray4, (long)-5378217723057305386L, (long)l) == false) {
                    continue;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            hashMap.merge(wg4.b8(), wg4, (wg2, wg3) -> {
                wg wg4;
                block5: {
                    long l = bb ^ 0x5490D7499D46L;
                    long l10 = l ^ 0x58AE537F05D6L;
                    String string = b8.b();
                    try {
                        Object[] objectArray = new Object[3];
                        objectArray[2] = wg2.b9();
                        objectArray[1] = l10;
                        objectArray[0] = wg3.b9();
                        if (StringDecryptor.a("r", (Object)objectArray, (long)7050585860068728748L, (long)l) >= 0) break block5;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    wg4 = wg3;
                    return wg4;
                }
                wg4 = wg2;
                return wg4;
            });
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void A(Object[] objectArray) {
        List list;
        wg wg3;
        long l;
        block30: {
            block28: {
                BlockPos blockPos;
                block29: {
                    block27: {
                        Vec3 vec3;
                        block26: {
                            l = (Long)objectArray[0];
                            l = bb ^ l;
                            CallSite callSite = StringDecryptor.a("r", (long)-2972468209067453296L, (long)l);
                            try {
                                if (!this.aQ.isEmpty()) break block26;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            this.aN = null;
                            this.aO.clear();
                            return;
                        }
                        Vec3 vec32 = vec3 = mJ.l.player.getEyePosition();
                        wg3 = this.aQ.stream().min(Comparator.comparingDouble(wg2 -> {
                            long l = bb ^ 0x21C36FD51057L;
                            long l10 = l ^ 0x7C4BDA833362L;
                            Object[] objectArray = new Object[2];
                            objectArray[1] = l10;
                            objectArray[0] = wg2.b8();
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = u1.b(objectArray);
                            objectArray2[0] = vec32;
                            return t3.a(objectArray2).distanceToSqr(vec32);
                        }).thenComparingInt(wg2 -> wg2.b8().getX()).thenComparingInt(wg2 -> wg2.b8().getY()).thenComparingInt(wg2 -> wg2.b8().getZ())).orElse(null);
                        try {
                            if (wg3 != null) break block27;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        blockPos = null;
                        break block29;
                    }
                    blockPos = wg3.b8();
                }
                this.aN = blockPos;
                try {
                    if (wg3 != null) break block28;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                list = List.of();
                break block30;
            }
            list = wg3.b9();
        }
        this.aP = list;
        this.aO.clear();
        Iterator iterator = this.aQ.iterator();
        while (true) {
            wg wg4;
            block32: {
                wg wg5;
                block31: {
                    if (!iterator.hasNext()) {
                        return;
                    }
                    wg4 = (wg)iterator.next();
                    wg5 = wg3;
                    if (l < 0L) break block31;
                    if (wg5 == null) break block32;
                    wg5 = wg4;
                }
                try {
                    if (wg5.b8().equals(wg3.b8())) continue;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
            }
            this.aO.add(wg4.b8());
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void B(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object var2_2 = null;
        long var3_3 = 0L;
        Object var5_5 = null;
        Object var6_4 = null;
        Object var7_6 = null;
        block18: {
            block17: {
                var2_2 = (BlockPos)var1_1[0];
                var3_3 = (Long)var1_1[1];
                var3_3 = mJ.bb ^ var3_3;
                var6_4 = this.aP.indexOf(var2_2);
                var5_5 = StringDecryptor.a("r", (long)7595500595406187335L, (long)var3_3);
                if (var5_5 == null) return;
                try {
                    if (var6_4 >= 0) break block17;
                }
                catch (MatchException v0) {
                    throw v0;
                }
                catch (MatchException v1) {
                    throw v1;
                }
                StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)7529004976875463551L, (long)var3_3);
                return;
            }
            var7_6 = new ArrayList<E>(this.aP.subList(var6_4 + 1, this.aP.size()));
            while (!var7_6.isEmpty()) {
                v2 = mJ.l.level.getBlockState((BlockPos)var7_6.get(0)).isAir();
                v3 = var5_5;
                if (var3_3 <= 0L) { /* pseudo: GOTO lbl26 */ }
                if (v3 == null) break block18;
                try {
                    v3 = var5_5;
lbl26:
                    // 2 sources

                    if (v3 == null) break block18;
                }
                catch (MatchException v4) {
                    throw v4;
                }
                catch (MatchException v5) {
                    throw v5;
                }
                if (!v2) break;
                var7_6.remove(0);
            }
            if (var3_3 < 0L) return;
            v2 = var7_6.isEmpty();
        }
        if (v2) {
            StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)7529004976875463551L, (long)var3_3);
            return;
        }
        this.aP = List.copyOf(var7_6);
        this.aN = (BlockPos)this.aP.get(0);
        this.aO.clear();
        this.aQ = List.of();
        this.aR = true;
    }

    private double a(BlockPos blockPos) {
        long l;
        long l10 = l = bb ^ 0x5AD8C1FDC3F7L;
        long l11 = l10 ^ 0x4C004CA29120L;
        long l12 = l10 ^ 0x771531EECFB5L;
        String string = b8.b();
        Object[] objectArray = new Object[2];
        objectArray[1] = blockPos;
        objectArray[0] = l12;
        if (!u9.b(objectArray)) {
            return Double.POSITIVE_INFINITY;
        }
        float f = 0.0f;
        for (int i = 0; i < 9; ++i) {
            ItemStack itemStack = mJ.l.player.getInventory().getItem(i);
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = itemStack;
            objectArray2[1] = l11;
            objectArray2[0] = blockPos;
            f = Math.max(f, tW.a(objectArray2));
            continue;
        }
        double d = f > 0.0f ? 1.0 / (double)f : Double.POSITIVE_INFINITY;
        return d;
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

    private void C(Object[] objectArray) {
        this.aN = null;
        this.aO.clear();
        this.aP = List.of();
        this.aQ = List.of();
        this.aR = false;
        this.aS = 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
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
    @EventHandler(priority=17)
    public void a(hb_ hb_2) {
        boolean[] blArray;
        long l;
        long l10;
        int n;
        long l11;
        long l12;
        block16: {
            long l13 = l12 = bb ^ 0x47CC83C14F91L;
            long l14 = l13 ^ 0x1BEC64475E70L;
            l11 = l13 ^ 0x3D7B0916CDCAL;
            long l15 = l13 ^ 0x3BE48B49EFA5L;
            n = (int)(l15 >>> 32);
            l10 = l15 << 32 >>> 32;
            l = l13 ^ 0x2E7654959BA3L;
            String string = b8.b();
            Object[] objectArray = new Object[1];
            objectArray[0] = l14;
            if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-5553107665896831546L, (long)l12) != b_.Ghost) {
                return;
            }
            try {
                if (!hb_2.a(new Object[0])) break block16;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            BlockPos blockPos = this.aC;
            if (blockPos == null) return;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l11;
            objectArray2[0] = "Another module owns rotation this tick, can't aim at " + this.aC.toShortString();
            StringDecryptor.a("r", (Object)objectArray2, (long)-5620366987315146520L, (long)l12);
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-5574772038598884789L, (long)l12) == false) {
            return;
        }
        boolean[] blArray2 = blArray = new boolean[]{false};
        mJ mJ2 = this;
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l10;
        objectArray3[1] = n;
        objectArray3[0] = arg_0 -> mJ2.lambda$onGhostRotate$0(blArray2, arg_0);
        hb_2.a(new Object[]{this.aE.c(objectArray3)});
        if (blArray[0]) return;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l11;
        objectArray4[0] = "Aim point found but no rotation lands on " + this.aC.toShortString() + " this tick (fell back to closest angle; crosshair will miss)";
        StringDecryptor.a("r", (Object)objectArray4, (long)-5620366987315146520L, (long)l12);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void D(Object[] var1_1) {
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
        Object v19 = null;
        Object v2 = null;
        Object[] v20 = new Object[0];
        Object v21 = null;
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
        Object[] v33 = new Object[0];
        Object[] v35 = new Object[0];
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object v40 = null;
        Object v41 = null;
        Object v42 = null;
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object[] v47 = new Object[0];
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var11_7 = null;
        Object var12_8 = null;
        Object var12_9 = null;
        Object var13_10 = null;
        Object var13_11 = null;
        Object var14_12 = null;
        Object var14_13 = null;
        Object var14_14 = null;
        Object var14_15 = null;
        Object var15_16 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block110: {
            block103: {
                block111: {
                    block112: {
                        block105: {
                            block104: {
                                block109: {
                                    block108: {
                                        block107: {
                                            var2_2 = (Long)var1_1[0];
                                            var4_3 = (gH)var1_1[1];
                                            v0 = var2_2 = mJ.bb ^ var2_2;
                                            var5_4 = v0 ^ 134797211717740L;
                                            var7_5 = v0 ^ 38080396111882L;
                                            var9_6 = v0 ^ 37696124418433L;
                                            var11_7 = StringDecryptor.a("r", (long)-8796666911124437052L, (long)var2_2);
                                            if (mJ.l.gui.screen() != null) {
                                                block101: {
                                                    try {
                                                        v1 = this;
                                                        if (var11_7 == null) break block101;
                                                    }
                                                    catch (MatchException v2) {
                                                        throw v2;
                                                    }
                                                    catch (MatchException v3) {
                                                        throw v3;
                                                    }
                                                    if (v1.aC == null) return;
                                                    mJ.l.options.keyAttack.setDown(false);
                                                    v1 = this;
                                                }
                                                v1.aI = true;
                                                return;
                                            }
                                            v5 = this;
                                            v6 = var11_7;
                                            if (var2_2 > 0L) {
                                                if (v6 != null) {
                                                    block102: {
                                                        try {
                                                            if (!v5.aI) break block102;
                                                        }
                                                        catch (MatchException v7) {
                                                            throw v7;
                                                        }
                                                        catch (MatchException v8) {
                                                            throw v8;
                                                        }
                                                        this.aI = false;
                                                        mJ.l.options.keyAttack.setDown(false);
                                                        return;
                                                    }
                                                    v5 = this;
                                                }
                                                v6 = var11_7;
                                            }
                                            if (v6 != null) {
                                                try {
                                                    if (v5.aC == null) {
                                                        return;
                                                    }
                                                }
                                                catch (MatchException v9) {
                                                    throw v9;
                                                }
                                                catch (MatchException v10) {
                                                    throw v10;
                                                }
                                                v5 = this;
                                            }
                                            if (v5.aJ) {
                                                v11 = var12_8 = mJ.l.hitResult;
                                                if (var11_7 != null) {
                                                    try {
                                                        if (v11 instanceof BlockHitResult == false) return;
                                                    }
                                                    catch (MatchException v12) {
                                                        throw v12;
                                                    }
                                                    catch (MatchException v13) {
                                                        throw v13;
                                                    }
                                                    v11 = var12_8;
                                                }
                                                v14 = var13_10 = (BlockHitResult)v11;
                                                if (var2_2 > 0L && var11_7 != null) {
                                                    try {
                                                        if (v14.getType() != HitResult.Type.BLOCK) return;
                                                    }
                                                    catch (MatchException v15) {
                                                        throw v15;
                                                    }
                                                    catch (MatchException v16) {
                                                        throw v16;
                                                    }
                                                    v14 = var13_10;
                                                }
                                                v17 /* !! */  = v14.getBlockPos().equals(this.aC);
                                                if (var11_7 != null) {
                                                    try {
                                                        if (v17 /* !! */  == 0) return;
                                                    }
                                                    catch (MatchException v18) {
                                                        throw v18;
                                                    }
                                                    catch (MatchException v19) {
                                                        throw v19;
                                                    }
                                                    v20 = new Object[2];
                                                    v20[1] = this.aL;
                                                    v20[0] = var5_4;
                                                    v17 /* !! */  = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)v20, (long)-8709009757559738979L, (long)var2_2);
                                                }
                                                v21 = var14_12 = v17 /* !! */ ;
                                                v22 = -1;
                                                if (var2_2 >= 0L && var11_7 != null) {
                                                    if (v21 == v22) {
                                                        return;
                                                    }
                                                    v21 = var14_12;
                                                    v22 = mJ.l.player.getInventory().getSelectedSlot();
                                                }
                                                if (v21 != v22) {
                                                    ((KeyBindingAccessor)mJ.l.options.keyHotbarSlots[var14_12]).setClickCount(1);
                                                }
                                                ((KeyBindingAccessor)mJ.l.options.keyUse).setClickCount(1);
                                                var4_3.a(new Object[0]);
                                                return;
                                            }
                                            v23 = var12_9 = mJ.l.hitResult;
                                            if (var11_7 == null) break block107;
                                            try {
                                                if (v23 instanceof BlockHitResult) {
                                                }
                                                // pseudo: GOTO lbl_1000
                                            }
                                            catch (MatchException v24) {
                                                throw v24;
                                            }
                                            catch (MatchException v25) {
                                                throw v25;
                                            }
                                            v23 = var12_9;
                                        }
                                        v26 = var14_13 = (BlockHitResult)v23;
                                        if (var2_2 <= 0L || var11_7 == null) break block108;
                                        try {
                                            if (v26.getType() == HitResult.Type.BLOCK) {
                                            }
                                            // pseudo: GOTO lbl_1000
                                        }
                                        catch (MatchException v27) {
                                            throw v27;
                                        }
                                        catch (MatchException v28) {
                                            throw v28;
                                        }
                                        v26 = var14_13;
                                    }
                                    v29 = v26.getBlockPos().equals(this.aC);
                                    if (var11_7 != null) {
                                        // pseudo: if (!v29) goto lbl_1000
                                        // 1 sources

                                        {
                                            v29 = true;
                                            // pseudo: GOTO lbl134
                                        }
                                    }
                                    break block109;
                                    // 3 sources

                                    {
                                        v29 = false;
                                    }
                                }
                                v30 = var13_11 = v29;
                                if (var11_7 == null) break block110;
                                try {
                                    if (!v30) break block103;
                                }
                                catch (MatchException v31) {
                                    throw v31;
                                }
                                catch (MatchException v32) {
                                    throw v32;
                                }
                                v33 = new Object[2];
                                v33[1] = var9_6;
                                v33[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mJ.D>" + this.aC.toShortString() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mJ.D>";
                                StringDecryptor.a("r", (Object)v33, (long)-8769795783081614173L, (long)var2_2);
                                if (!this.S.a().booleanValue()) break block104;
                                v35 = new Object[2];
                                v35[1] = this.aC;
                                v35[0] = var7_5;
                                var14_14 = StringDecryptor.a("\u00fd", (Object)this, (Object)v35, (long)-8703994386856493857L, (long)var2_2);
                                v36 = var11_7;
                                if (var2_2 <= 0L) break block111;
                                if (v36 == null) break block112;
                                try {
                                    if (var14_14 == -1) break block104;
                                }
                                catch (MatchException v37) {
                                    throw v37;
                                }
                                catch (MatchException v38) {
                                    throw v38;
                                }
                                if (var2_2 < 0L) break block105;
                                if (var14_14 == mJ.l.player.getInventory().getSelectedSlot()) break block104;
                                ((KeyBindingAccessor)mJ.l.options.keyHotbarSlots[var14_14]).setClickCount(1);
                            }
                            mJ.l.options.keyAttack.setDown(true);
                        }
                        var4_3.a(new Object[0]);
                    }
                    if (var2_2 <= 0L) break block103;
                    v36 = var11_7;
                }
                if (v36 != null) return;
            }
            try {
                v40 = var12_9;
            }
            catch (MatchException v41) {
                throw v41;
            }
            catch (MatchException v42) {
                throw v42;
            }
            v30 = v40 instanceof BlockHitResult;
        }
        if (v30) {
            v43 = var15_16 = (BlockHitResult)var12_9;
            if (var11_7 != null) {
                try {
                    if (v43.getType() != HitResult.Type.BLOCK) { /* pseudo: break block106 */ }
                }
                catch (MatchException v44) {
                    throw v44;
                }
                catch (MatchException v45) {
                    throw v45;
                }
                v43 = var15_16;
            }
            v46 = v43.getBlockPos().toShortString();
        } else {
            v46 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mJ.D>";
        }
        var14_15 = v46;
        v47 = new Object[2];
        v47[1] = var9_6;
        v47[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mJ.D>" + this.aC.toShortString() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mJ.D>" + var14_15 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mJ.D>";
        StringDecryptor.a("r", (Object)v47, (long)-8769795783081614173L, (long)var2_2);
        mJ.l.options.keyAttack.setDown(false);
    }

    // removed duplicate method

    private void E(Object[] objectArray) {
        this.aJ = false;
        this.aC = null;
        this.aD = null;
        this.aF = null;
        this.aK = null;
        this.aL = null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void F(Object[] objectArray) {
        block32: {
            BlockPos blockPos;
            vM vM2;
            BlockPos blockPos2;
            long l = (Long)objectArray[0];
            long l10 = l = bb ^ l;
            long l11 = l10 ^ 0x5A5825FE5BFDL;
            long l12 = l10 ^ 0x5362DAF6FCC9L;
            long l13 = l10 ^ 0x487FEA691820L;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l13;
            CallSite callSite = StringDecryptor.a("r", (Object)objectArray2, (long)1007658589845224891L, (long)l);
            Vec3 vec3 = mJ.l.player.getEyePosition();
            CallSite callSite2 = StringDecryptor.a("r", (long)1043382443352738901L, (long)l);
            Iterator iterator = this.ay.entrySet().iterator();
            block21: while (true) {
                block31: {
                    long l14;
                    Object object;
                    block29: {
                        block30: {
                            Iterator iterator2 = iterator;
                            while (true) {
                                if (!iterator2.hasNext()) {
                                    return;
                                }
                                Map.Entry entry = iterator.next();
                                blockPos2 = (BlockPos)entry.getKey();
                                vM2 = (vM)entry.getValue();
                                long l15 = System.currentTimeMillis() - vM2.a - 0L;
                                object = l15 == 0L ? 0 : (l15 < 0L ? -1 : 1);
                                CallSite callSite3 = callSite2;
                                if (l >= 0L) {
                                    if (callSite3 != null) {
                                        block28: {
                                            try {
                                                if (object <= 0) break block28;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            iterator2 = iterator;
                                            if (l <= 0L) continue;
                                            iterator2.remove();
                                            if (callSite2 != null) continue block21;
                                        }
                                        object = mJ.l.level.getBlockState(blockPos2).isAir();
                                    }
                                    callSite3 = callSite2;
                                }
                                if (callSite3 == null) break block29;
                                try {
                                    if (object != false) break block30;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                iterator2 = iterator;
                                if (l >= 0L) break;
                            }
                            iterator2.remove();
                            if (callSite2 != null) continue;
                        }
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = vM2.b;
                        objectArray3[0] = l11;
                        object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)914865160838456844L, (long)l);
                    }
                    if ((l14 = object) == -1) continue;
                    blockPos = blockPos2.below();
                    Block block = mJ.l.level.getBlockState(blockPos).getBlock();
                    CallSite callSite4 = callSite2;
                    if (l > 0L) {
                        if (callSite4 != null) {
                            try {
                                Object[] objectArray4 = new Object[3];
                                objectArray4[2] = l12;
                                objectArray4[1] = block;
                                objectArray4[0] = vM2.b;
                                if (StringDecryptor.a("r", (Object)objectArray4, (long)968244618037141519L, (long)l) != false) break block31;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            iterator.remove();
                        }
                        callSite4 = callSite2;
                    }
                    if (callSite4 != null) continue;
                }
                Vec3 vec32 = new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 1.0, (double)blockPos.getZ() + 0.5);
                if (callSite2 == null) break block32;
                try {
                    if (!(vec3.distanceTo(vec32) > callSite)) break;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
            }
            mJ.l.options.keyAttack.setDown(false);
            this.aC = blockPos;
            this.aD = Direction.UP;
            this.aF = null;
            this.aJ = true;
            this.aK = blockPos2;
            this.aL = vM2.b;
            iterator.remove();
        }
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
    private void G(Object[] objectArray) {
        block10: {
            mJ mJ2;
            long l;
            long l10;
            gT gT2;
            block9: {
                block8: {
                    BlockPos blockPos;
                    gT2 = (gT)objectArray[0];
                    l10 = (Long)objectArray[1];
                    long l11 = l10 = bb ^ l10;
                    long l12 = l11 ^ 0x15A4352E5A24L;
                    long l13 = l11 ^ 0x7AB910CE3D62L;
                    long l14 = l11 ^ 0x372CC70ACBDCL;
                    l = l11 ^ 0xF73757D81FBL;
                    CallSite callSite = StringDecryptor.a("r", (long)3539437728652948273L, (long)l10);
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l14;
                    objectArray2[0] = gT2;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)3690037870609514993L, (long)l10);
                    CallSite callSite2 = callSite;
                    mJ2 = this;
                    if (callSite2 == null) break block9;
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l13;
                    if (StringDecryptor.a("\u00fd", (Object)mJ2, (Object)objectArray3, (long)3659269539423057427L, (long)l10) == false || (blockPos = ((ClientPlayerInteractionManagerAccessor)((Object)mJ.l.gameMode)).getDestroyBlockPos()) == null) break block8;
                    float f = Mth.clamp((float)mJ.l.gameMode.getDestroyStage() * 0.1f, 0.0f, 1.0f);
                    Object[] objectArray4 = new Object[4];
                    objectArray4[3] = Float.valueOf(f);
                    objectArray4[2] = blockPos;
                    objectArray4[1] = l12;
                    objectArray4[0] = gT2;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)3465454812992808900L, (long)l10);
                    if (l10 < 0L) break block10;
                    try {
                        if (!this.E.a().booleanValue()) break block8;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    this.aU.put(blockPos, System.currentTimeMillis());
                }
                mJ2 = this;
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = gT2;
            objectArray5[0] = l;
            StringDecryptor.a("\u00fd", (Object)mJ2, (Object)objectArray5, (long)3526622555373385395L, (long)l10);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void H(Object[] objectArray) {
        BlockPos blockPos;
        long l;
        long l10;
        gT gT2;
        block34: {
            BlockPos blockPos2;
            block36: {
                block33: {
                    block35: {
                        block31: {
                            mJ mJ2;
                            block32: {
                                gT2 = (gT)objectArray[0];
                                long l11 = (Long)objectArray[1];
                                long l12 = l11 = bb ^ l11;
                                l10 = l12 ^ 0x7DA5E052F1B1L;
                                l = l12 ^ 0x47116D67FA4DL;
                                CallSite callSite = StringDecryptor.a("r", (long)271058866457952749L, (long)l11);
                                try {
                                    if (!this.A.a().booleanValue()) break block31;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                mJ2 = this;
                                if (l11 <= 0L) break block32;
                                if (StringDecryptor.a("\u00fd", (Object)mJ2, (long)14163226163089201L, (long)l11) == false) break block31;
                                mJ2 = this;
                            }
                            if (mJ2.aN != null) break block35;
                        }
                        return;
                    }
                    try {
                        if (!mJ.l.gameMode.isDestroying()) break block33;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    blockPos2 = ((ClientPlayerInteractionManagerAccessor)((Object)mJ.l.gameMode)).getDestroyBlockPos();
                    break block36;
                }
                blockPos2 = null;
            }
            blockPos = blockPos2;
            try {
                if (this.aN.equals(blockPos)) break block34;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            mJ mJ3 = this;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = mJ3.aN;
            objectArray2[0] = l10;
            if (!u9.b(objectArray2)) break block34;
            Object[] objectArray3 = new Object[10];
            objectArray3[9] = Float.valueOf(1.0f);
            objectArray3[8] = 0;
            objectArray3[7] = Float.valueOf(0.0f);
            objectArray3[6] = dx_.Full;
            objectArray3[5] = Float.valueOf(this.ag.a((Object[])new Object[0]).d);
            objectArray3[4] = l;
            objectArray3[3] = Float.valueOf(this.ag.a((Object[])new Object[0]).c);
            objectArray3[2] = this.ag.a((Object[])new Object[0]).b;
            objectArray3[1] = new AABB(this.aN);
            objectArray3[0] = gT2;
            this.C.n(objectArray3);
        }
        Iterator iterator = this.aO.iterator();
        while (iterator.hasNext()) {
            BlockPos blockPos3 = (BlockPos)iterator.next();
            if (blockPos3.equals(blockPos)) continue;
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = blockPos3;
            objectArray4[0] = l10;
            if (!u9.b(objectArray4)) continue;
            Object[] objectArray5 = new Object[10];
            objectArray5[9] = Float.valueOf(0.5f);
            objectArray5[8] = 0;
            objectArray5[7] = Float.valueOf(0.0f);
            objectArray5[6] = dx_.Full;
            objectArray5[5] = Float.valueOf(this.ag.a((Object[])new Object[0]).d);
            objectArray5[4] = l;
            objectArray5[3] = Float.valueOf(this.ag.a((Object[])new Object[0]).c);
            objectArray5[2] = this.ag.a((Object[])new Object[0]).b;
            objectArray5[1] = new AABB(blockPos3);
            objectArray5[0] = gT2;
            this.C.n(objectArray5);
        }
        return;
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = bb ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-8885142559449430370L, (long)l);
        boolean bl = this.N.a();
        if (callSite == null) return bl;
        try {
            if (!bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (this.ad.a() != b9.CropFarmer) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean i(Object[] objectArray) {
        mJ mJ2;
        CallSite callSite;
        Block block;
        block21: {
            b9 b92;
            Enum enum_;
            block20: {
                long l;
                block19: {
                    block = (Block)objectArray[0];
                    l = (Long)objectArray[1];
                    l = bb ^ l;
                    callSite = StringDecryptor.a("r", (long)-1272922030665454470L, (long)l);
                    enum_ = this.ad.a();
                    b92 = b9.Blacklist;
                    if (callSite == null) break block20;
                    try {
                        if (enum_ != b92) break block19;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    boolean bl = this.ae.a(new Object[0]).contains(block);
                    if (!bl) return true;
                    return false;
                }
                mJ2 = this;
                if (l <= 0L) break block21;
                enum_ = mJ2.ad.a();
                b92 = b9.Whitelist;
            }
            if (enum_ != b92) return true;
            mJ2 = this;
        }
        boolean bl = mJ2.ae.a(new Object[0]).contains(block);
        if (callSite == null) return bl;
        try {
            if (bl) return true;
            return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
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
    private boolean j(Object[] objectArray) {
        mJ mJ2;
        BlockState blockState;
        CallSite callSite;
        long l;
        long l10;
        block66: {
            b9 b92;
            Enum enum_;
            long l11;
            block65: {
                block62: {
                    mJ mJ3;
                    BlockPos blockPos;
                    block63: {
                        CallSite callSite2;
                        block64: {
                            CallSite callSite3;
                            Object object;
                            block60: {
                                block61: {
                                    l10 = (Long)objectArray[0];
                                    blockPos = (BlockPos)objectArray[1];
                                    long l12 = l10 = bb ^ l10;
                                    l11 = l12 ^ 0x7B0A1EF9F0BL;
                                    long l13 = l12 ^ 0x28C1FA2FA934L;
                                    l = l12 ^ 0x55BC12E44C12L;
                                    long l14 = l12 ^ 0x10DD641631C7L;
                                    long l15 = l12 ^ 0x302C5F1F0A54L;
                                    Object[] objectArray2 = new Object[1];
                                    objectArray2[0] = l14;
                                    CallSite callSite4 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)6473023760759026552L, (long)l10);
                                    callSite = StringDecryptor.a("r", (long)6577414889316227432L, (long)l10);
                                    Object[] objectArray3 = new Object[3];
                                    objectArray3[2] = (double)callSite4;
                                    objectArray3[1] = l15;
                                    objectArray3[0] = blockPos;
                                    object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)6457957857319071585L, (long)l10);
                                    if (callSite != null) {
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
                                        object = this.ab.a();
                                    }
                                    if (callSite != null) {
                                        block59: {
                                            try {
                                                if (object == false) break block59;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            object = blockPos.getY();
                                            callSite3 = callSite;
                                            if (l10 < 0L) break block60;
                                            if (callSite3 == null) break block61;
                                            if (object < StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)6452999157919599665L, (long)l10)) {
                                                return false;
                                            }
                                        }
                                        Object[] objectArray4 = new Object[2];
                                        objectArray4[1] = blockPos;
                                        objectArray4[0] = l13;
                                        object = u9.b(objectArray4);
                                    }
                                }
                                callSite3 = callSite;
                            }
                            if (callSite3 == null) return (boolean)object;
                            if (object == false) {
                                object = false;
                                return (boolean)object;
                            }
                            blockState = mJ.l.level.getBlockState(blockPos);
                            enum_ = this.ad.a();
                            b92 = b9.Bed;
                            callSite2 = callSite;
                            if (l10 <= 0L) break block64;
                            if (callSite2 != null) {
                                try {
                                    if (enum_ == b92) {
                                        return false;
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                enum_ = this.ad.a();
                                b92 = b9.Vein;
                            }
                            if (l10 <= 0L) break block65;
                            callSite2 = callSite;
                        }
                        if (callSite2 == null) break block65;
                        try {
                            if (enum_ != b92) break block62;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        mJ3 = this;
                        if (l10 < 0L || callSite == null) break block63;
                        if (mJ3.ap == null) return false;
                        mJ3 = this;
                    }
                    if (!mJ3.aq.contains(blockPos)) return false;
                    try {
                        if (blockState.getBlock() != this.ap) return false;
                        return true;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                }
                mJ2 = this;
                if (l10 <= 0L || callSite == null) break block66;
                enum_ = mJ2.ad.a();
                b92 = b9.CropFarmer;
            }
            if (enum_ == b92) {
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = l11;
                objectArray5[0] = blockState;
                return (boolean)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)6625800517289109301L, (long)l10);
            }
            mJ2 = this;
        }
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l;
        objectArray6[0] = blockState.getBlock();
        Object object = StringDecryptor.a("\u00fd", (Object)mJ2, (Object)objectArray6, (long)6493228347475846692L, (long)l10);
        if (callSite == null) return (boolean)object;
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
        return (boolean)object;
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
    private boolean q(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockState blockState = (BlockState)objectArray[1];
        l = bb ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)564844680118814201L, (long)l);
        boolean bl = blockState.is(BlockItemTags.COAL_ORES.block());
        if (callSite == null) return bl;
        try {
            if (bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        boolean bl2 = blockState.is(BlockTags.COPPER_ORES);
        if (bl2) return true;
        boolean bl3 = blockState.is(BlockTags.IRON_ORES);
        if (bl3) return true;
        boolean bl4 = blockState.is(BlockTags.GOLD_ORES);
        if (bl4) return true;
        boolean bl5 = blockState.is(BlockItemTags.REDSTONE_ORES.block());
        if (bl5) return true;
        boolean bl6 = blockState.is(BlockItemTags.LAPIS_ORES.block());
        if (bl6) return true;
        boolean bl7 = blockState.is(BlockItemTags.DIAMOND_ORES.block());
        if (bl7) return true;
        boolean bl8 = blockState.is(BlockItemTags.EMERALD_ORES.block());
        if (bl8) return true;
        boolean bl9 = blockState.is(Blocks.NETHER_QUARTZ_ORE);
        if (bl9) return true;
        boolean bl10 = blockState.is(Blocks.ANCIENT_DEBRIS);
        if (bl10) return true;
        return false;
    }

    private boolean t(Object[] objectArray) {
        double d;
        block2: {
            block3: {
                BlockPos blockPos = (BlockPos)objectArray[0];
                long l = (Long)objectArray[1];
                double d9 = (Double)objectArray[2];
                l = bb ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)-6335498458491655620L, (long)l);
                double d10 = t6.a(new Object[]{mJ.l.player}).distanceToSqr((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5) - d9 * d9;
                d = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
                if (callSite == null) break block2;
                if (d > 0) break block3;
                d = 1.0;
                break block2;
            }
            d = 0.0;
        }
        return (boolean)d;
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean u(Object[] objectArray) {
        BlockState blockState = (BlockState)objectArray[0];
        long l = (Long)objectArray[1];
        l = bb ^ l;
        Block block = blockState.getBlock();
        CallSite callSite = StringDecryptor.a("r", (long)4417184769215922019L, (long)l);
        boolean bl = block instanceof CropBlock;
        if (callSite != null) {
            if (bl) {
                CropBlock cropBlock = (CropBlock)block;
                return cropBlock.isMaxAge(blockState);
            }
            bl = block instanceof NetherWartBlock;
        }
        CallSite callSite2 = callSite;
        if (l >= 0L) {
            if (callSite2 != null) {
                block53: {
                    try {
                        if (!bl) break block53;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    int n = blockState.getValue(NetherWartBlock.AGE);
                    if (callSite == null) return n != 0;
                    if (n != 3) return 0 != 0;
                    return 1 != 0;
                }
                bl = block instanceof CocoaBlock;
            }
            callSite2 = callSite;
        }
        if (l > 0L) {
            if (callSite2 != null) {
                block54: {
                    try {
                        if (!bl) break block54;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    int n = blockState.getValue(CocoaBlock.AGE);
                    if (callSite == null) return n != 0;
                    if (n != 2) return 0 != 0;
                    return 1 != 0;
                }
                bl = block instanceof SweetBerryBushBlock;
            }
            callSite2 = callSite;
        }
        if (l > 0L) {
            if (callSite2 != null) {
                block55: {
                    try {
                        if (!bl) break block55;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    int n = blockState.getValue(SweetBerryBushBlock.AGE);
                    if (callSite == null) return n != 0;
                    if (n != 3) return 0 != 0;
                    return 1 != 0;
                }
                bl = block instanceof PitcherCropBlock;
            }
            callSite2 = callSite;
        }
        if (callSite2 == null) return bl;
        try {
            if (!bl) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        int n = blockState.getValue(PitcherCropBlock.AGE);
        if (callSite == null) return n != 0;
        if (n != 4) return 0 != 0;
        return 1 != 0;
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
    private static boolean v(Object[] objectArray) {
        Item item = (Item)objectArray[0];
        Block block = (Block)objectArray[1];
        long l = (Long)objectArray[2];
        l = bb ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)843254796652399004L, (long)l);
        Item item2 = item;
        Item item3 = Items.NETHER_WART;
        if (callSite != null) {
            block16: {
                try {
                    if (item2 != item3) break block16;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (block != Blocks.SOUL_SAND) return false;
                return true;
            }
            item2 = item;
            item3 = Items.SWEET_BERRIES;
        }
        if (item2 == item3) {
            boolean bl;
            try {
                bl = block.defaultBlockState().isAir();
                if (callSite == null) return bl;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (bl) return false;
            return true;
        }
        if (block != Blocks.FARMLAND) return false;
        return true;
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
    private void I(Object[] objectArray) {
        HitResult hitResult;
        long l;
        RotationEvent rotationEvent = (RotationEvent)objectArray[0];
        long l10 = (Long)objectArray[1];
        long l11 = l10 = bb ^ l10;
        long l12 = l11 ^ 0x5000C28FC826L;
        long l13 = l11 ^ 0x593A3D876F12L;
        long l14 = l11 ^ 0x3BBB153856B7L;
        long l15 = l11 ^ 0x642063C900CDL;
        long l16 = l11 ^ 0x19FF9101BA3AL;
        long l17 = System.currentTimeMillis();
        CallSite callSite = StringDecryptor.a("r", (long)-7088141804996206706L, (long)l10);
        Iterator iterator = this.ay.entrySet().iterator();
        while (true) {
            BlockPos blockPos;
            block29: {
                Vec3 vec3;
                if (!iterator.hasNext()) {
                    return;
                }
                Map.Entry entry = iterator.next();
                blockPos = (BlockPos)entry.getKey();
                vM vM2 = (vM)entry.getValue();
                long l18 = l17 - vM2.a - 60000L;
                Object object = l18 == 0L ? 0 : (l18 < 0L ? -1 : 1);
                if (callSite != null) {
                    block27: {
                        try {
                            if (object <= 0) break block27;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        iterator.remove();
                        continue;
                    }
                    object = mJ.l.level.getBlockState(blockPos).isAir();
                }
                if (callSite != null) {
                    block28: {
                        try {
                            if (object != false) break block28;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        iterator.remove();
                        continue;
                    }
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = vM2.b;
                    objectArray2[0] = l12;
                    object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-6959948887824419369L, (long)l10);
                }
                if ((l = object) == -1 || (vec3 = t6.a(new Object[]{mJ.l.player})).distanceToSqr((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5) > this.M.a(new Object[0]) * this.M.a(new Object[0]) && callSite != null) continue;
                BlockPos blockPos2 = blockPos.below();
                Block block = mJ.l.level.getBlockState(blockPos2).getBlock();
                if (callSite != null) {
                    try {
                        Object[] objectArray3 = new Object[3];
                        objectArray3[2] = l13;
                        objectArray3[1] = block;
                        objectArray3[0] = vM2.b;
                        if (StringDecryptor.a("r", (Object)objectArray3, (long)-7010715931148536876L, (long)l10) != false) break block29;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    iterator.remove();
                }
                if (callSite != null) continue;
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l15;
            CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-6956463080807616026L, (long)l10);
            Object[] objectArray5 = new Object[8];
            objectArray5[7] = 0.0;
            objectArray5[6] = (double)this.M.a(new Object[0]);
            objectArray5[5] = true;
            objectArray5[4] = l14;
            objectArray5[3] = false;
            objectArray5[2] = callSite2;
            objectArray5[1] = blockPos;
            objectArray5[0] = null;
            HitResult hitResult2 = hitResult = uC.b(objectArray5);
            if (callSite != null) {
                if (hitResult2 == null) continue;
                hitResult2 = hitResult;
            }
            if (hitResult2.getType() == HitResult.Type.BLOCK) break;
        }
        iterator.remove();
        this.aA = (BlockHitResult)hitResult;
        this.aB = (int)l;
        if (this.L.a().booleanValue()) {
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = this.aA.getLocation();
            objectArray6[0] = l16;
            rotationEvent.c(objectArray6);
        }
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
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
    private /* synthetic */ Boolean lambda$onGhostRotate$0(boolean[] var1_1, hc_ var2_2) {
        v0 = var3_3 = mJ.bb ^ 123633132329703L;
        var5_4 = v0 ^ 94852556272112L;
        var7_5 = v0 ^ 70583129649804L;
        v1 = new Object[1];
        v1[0] = var7_5;
        v2 = new Object[3];
        v2[2] = var2_2;
        v2[1] = var5_4;
        v2[0] = lD.b(v1);
        var10_6 = StringDecryptor.a("\u00fd", (Object)this, (Object)v2, (long)-6567709881719577882L, (long)var3_3);
        var9_7 = b8.b();
        try {
            if (var10_6.getType() != HitResult.Type.MISS) {
            }
            // pseudo: GOTO lbl_1000
        }
        catch (MatchException v3) {
            throw v3;
        }
        catch (MatchException v4) {
            throw v4;
        }
        if (var10_6.getBlockPos().equals(this.aC)) {
            v5 = true;
        } else lbl_1000:
        // 2 sources

        {
            v5 = false;
        }
        var11_8 = v5;
        try {
            if (var11_8 == false) return var11_8;
        }
        catch (MatchException v6) {
            throw v6;
        }
        catch (MatchException v7) {
            throw v7;
        }
        var1_1[0] = true;
        return var11_8;
    }

    private /* synthetic */ double lambda$onRotateCreative$1(Vec3 vec3, BlockPos blockPos) {
        long l = bb ^ 0x35B37B05BB7DL;
        double d = vec3.distanceToSqr((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5);
        int n = this.ac.a() == ca_.Closest ? 1 : -1;
        return d * (double)n;
    }

    private static /* synthetic */ double lambda$onRotateCreative$0(BlockPos blockPos) {
        return -1 * blockPos.getY();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$onRotate$4(BlockPos blockPos, boolean bl, Item item) {
        long l;
        long l10 = l = bb ^ 0x3E3BAB0E633L;
        long l11 = l10 ^ 0x214B057D86A9L;
        long l12 = l10 ^ 0x5E91084D65B3L;
        String string = b8.b();
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = bl;
        objectArray2[3] = (boolean)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)1923138276830977774L, (long)l);
        objectArray2[2] = l11;
        objectArray2[1] = (double)this.M.a(new Object[0]);
        objectArray2[0] = blockPos;
        u9.b(objectArray2);
        String string2 = string;
        try {
            if (item == null) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        this.ay.put(blockPos, new vM(System.currentTimeMillis(), item));
    }

    private /* synthetic */ double lambda$onRotate$3(Vec3 vec3, BlockPos blockPos) {
        long l = bb ^ 0x34B47FB78CDEL;
        double d = vec3.distanceToSqr((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5);
        int n = this.ac.a() == ca_.Closest ? 1 : -1;
        return d * (double)n;
    }

    private static /* synthetic */ double lambda$onRotate$2(BlockPos blockPos) {
        return -1 * blockPos.getY();
    }

    private /* synthetic */ boolean lambda$onRotate$1(BlockPos blockPos) {
        boolean bl;
        block3: {
            block2: {
                long l = bb ^ 0x6E3E51E8D2EDL;
                long l10 = l ^ 0x3E3055C730D2L;
                String string = b8.b();
                Object[] objectArray = new Object[2];
                objectArray[1] = blockPos;
                objectArray[0] = l10;
                if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)3237546092008979054L, (long)l) != false) break block2;
                bl = true;
                break block3;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private /* synthetic */ boolean lambda$onRotate$0(Map.Entry entry) {
        block7: {
            long l = bb ^ 0x2E69F018CF97L;
            String string = b8.b();
            boolean bl = mJ.l.level.getBlockState((BlockPos)entry.getKey()).isAir();
            if (!bl) break block7;
            return true;
        }
        if (System.currentTimeMillis() - (Long)entry.getValue() <= (long)(this.Z.a(new Object[0]) * 1000)) return false;
        return true;
    }

    static {
        bb = 90615614404864L;
        fb = new HashMap(13);
        x = new mJ();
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

