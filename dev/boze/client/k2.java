/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Boze;
import dev.boze.client.DoubleOption;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.dA;
import dev.boze.client.gT;
import dev.boze.client.qt_;
import dev.boze.client.qv_;
import dev.boze.client.rP;
import dev.boze.client.rt_;
import dev.boze.client.sH;
import dev.boze.client.t__;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;

public class k2
extends Module {
    public static final k2 x;
    private final rP y;
    private final BooleanOption z;
    private final DoubleOption A;
    private final IntOption B;
    private final DoubleOption C;
    private final IntOption D;
    private final BooleanOption E;
    private final BooleanOption F;
    private final BooleanOption G;
    private final BooleanOption H;
    private final BooleanOption I;
    private final BooleanOption J;
    private final BooleanOption K;
    private final BooleanOption L;
    private final IntOption M;
    private final BooleanOption N;
    private final BooleanOption O;
    private final BooleanOption P;
    private final BooleanOption Q;
    private final BooleanOption R;
    private final BooleanOption S;
    private final BooleanOption T;
    private final BooleanOption U;
    private final BooleanOption V;
    private final BooleanOption W;
    private final BooleanOption X;
    private final IntOption Y;
    private final BooleanOption Z;
    private final BooleanOption aa;
    private final BooleanOption ab;
    private final BooleanOption ac;
    private final IntOption ad;
    private final IntOption ae;
    private final IntOption af;
    private final BooleanOption ag;
    private final BooleanOption ah;
    private final IntOption ai;
    private final BooleanOption aj;
    private final BooleanOption ak;
    private final BooleanOption al;
    private final IntOption am;
    private final BooleanOption an;
    private final DoubleOption ao;
    private final FloatOption ap;
    private final IntOption aq;
    private final IntOption ar;
    private final BooleanOption as;
    private final IntOption at;
    private final BooleanOption au;
    private final DoubleOption av;
    private final BooleanOption aw;
    private final BooleanOption ax;
    private final BooleanOption ay;
    private final BooleanOption az;
    private final BooleanOption aA;
    private final BooleanOption aB;
    private final IntOption aC;
    private final IntOption aD;
    private final IntOption aE;
    private final IntOption aF;
    private final IntOption aG;
    private final IntOption aH;
    private final DoubleOption aI;
    private final FloatOption aJ;
    private final DoubleOption aK;
    private final BooleanOption aL;
    private final BooleanOption aM;
    private final rP aN;
    private final BooleanOption aO;
    private final BooleanOption aP;
    private final BooleanOption aQ;
    private final BooleanOption aR;
    private final BooleanOption aS;
    private final BooleanOption aT;
    private final BooleanOption aU;
    private final BooleanOption aV;
    private final BooleanOption aW;
    private final BooleanOption aX;
    private final BooleanOption aY;
    private final BooleanOption aZ;
    private final BooleanOption a0;
    private final BooleanOption a1;
    private final BooleanOption a2;
    private final BooleanOption a3;
    private final BooleanOption a4;
    private final BooleanOption a5;
    private final BooleanOption a6;
    private final BooleanOption a7;
    private final BooleanOption a8;
    private final BooleanOption a9;
    private final BooleanOption a_;
    private final BooleanOption ba;
    private final BooleanOption bb;
    private final BooleanOption bc;
    private final BooleanOption bd;
    private final BooleanOption be;
    private final BooleanOption bf;
    private final BooleanOption bg;
    private final BooleanOption bh;
    private final BooleanOption bi;
    private final BooleanOption bj;
    private final BooleanOption bk;
    private final rP bl;
    private final DoubleOption bm;
    private final DoubleOption bn;
    private final DoubleOption bo;
    private final DoubleOption bp;
    private final DoubleOption bq;
    private final DoubleOption br;
    private final DoubleOption bs;
    private final DoubleOption bt;
    private final DoubleOption bu;
    private final FloatOption bv;
    private final IntOption bw;
    private final IntOption bx;
    private final IntOption by;
    private final IntOption bz;
    private final IntOption bA;
    private final IntOption bB;
    private final IntOption bC;
    private final BooleanOption bD;
    private final IntOption bE;
    private final IntOption bF;
    private final IntOption bG;
    private final IntOption bH;
    private final IntOption bI;
    private final IntOption bJ;
    private final IntOption bK;
    private final BooleanOption bL;
    private final rP bM;
    private final BooleanOption bN;
    private final BooleanOption bO;
    private final BooleanOption bP;
    private final BooleanOption bQ;
    private final BooleanOption bR;
    private final BooleanOption bS;
    private final BooleanOption bT;
    private final BooleanOption bU;
    private final BooleanOption bV;
    private final BooleanOption bW;
    private final BooleanOption bX;
    private final BooleanOption bY;
    private final BooleanOption bZ;
    private final IntOption b0;
    private final IntOption b1;
    private final IntOption b2;
    private final IntOption b3;
    private final IntOption b4;
    private final IntOption b5;
    private final DoubleOption b6;
    private final DoubleOption b7;
    private final IntOption b8;
    private final rP b9;
    private final BooleanOption b_;
    private final BooleanOption ca;
    private final IntOption cb;
    private final BooleanOption cc;
    private final BooleanOption cd;
    private final BooleanOption ce;
    private final BooleanOption cf;
    private final BooleanOption cg;
    private final IntOption ch;
    private final IntOption ci;
    private final IntOption cj;
    private final IntOption ck;
    private final IntOption cl;
    private final IntOption cm;
    private final IntOption cn;
    private final rP co;
    private final BooleanOption cp;
    private final BooleanOption cq;
    private final BooleanOption cr;
    private final BooleanOption cs;
    private final BooleanOption ct;
    private final IntOption cu;
    private final IntOption cv;
    private final BooleanOption cw;
    private final BooleanOption cx;
    private final BooleanOption cy;
    private final IntOption cz;
    private final IntOption cA;
    private final IntOption cB;
    private final IntOption cC;
    private final BooleanOption cD;
    private final BooleanOption cE;
    private final BooleanOption cF;
    private final BooleanOption cG;
    private final IntOption cH;
    private final DoubleOption cI;
    private final DoubleOption cJ;
    private final BooleanOption cK;
    private final BooleanOption cL;
    private final BooleanOption cM;
    private final ModeOption cN;
    private final ModeOption cO;
    private final IntOption cP;
    private final rP cQ;
    private final BooleanOption cR;
    private final FloatOption cS;
    private final BooleanOption cT;
    private final BooleanOption cU;
    private final BooleanOption cV;
    private final BooleanOption cW;
    private final BooleanOption cX;
    private final BooleanOption cY;
    private final BooleanOption cZ;
    private final BooleanOption c0;
    private final BooleanOption c1;
    private final BooleanOption c2;
    private final BooleanOption c3;
    private final BooleanOption c4;
    private final BooleanOption c5;
    private final FloatOption c6;
    private final FloatOption c7;
    private final FloatOption c8;
    private final FloatOption c9;
    private final rP c_;
    private final rt_ da;
    private final rt_ db;
    private final rt_ dc;
    private final rt_ dd;
    private final rt_ de;
    private final rt_ df;
    private final rt_ dg;
    private final rt_ dh;
    private final rt_ di;
    private final rt_ dj;
    private final rt_ dk;
    private final rt_ dl;
    private static final long fb;
    private static final Map lb;

    private rt_ a(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        Color color = (Color)objectArray[2];
        String string2 = (String)objectArray[3];
        long l10 = (l = fb ^ l) ^ 0x55B91B538957L;
        rt_ rt_2 = new rt_(l10, string, new qv_(string, new qt_(color.getRed(), color.getGreen(), color.getBlue()), 0.5f, 1.0f), string2, (Option)this.c_);
        rt_2.h(new Object[]{dA.SIMPLE});
        return rt_2;
    }

    private k2() {
        Runnable runnable;
        long l;
        long l10 = l = fb ^ 0x5F0827DE453FL;
        long l11 = l10 ^ 0x62CCD83D6AC3L;
        long l12 = l10 ^ 0x2BABBEB63C0AL;
        long l13 = l10 ^ 0x30F2FC3CF8B7L;
        int n10 = (int)(l13 >>> 32);
        int n11 = (int)(l13 << 32 >>> 48);
        int n12 = (int)(l13 << 48 >>> 48);
        long l14 = l10 ^ 0x1238D53424FCL;
        long l15 = l10 ^ 0x12B281DED043L;
        long l16 = l10 ^ 0x7FF9FC285597L;
        long l17 = l10 ^ 0x507DF707FFECL;
        long l18 = l10 ^ 0x7B4F2FF9FEE1L;
        int n13 = (int)(l18 >>> 32);
        int n14 = (int)(l18 << 32 >>> 48);
        int n15 = (int)(l18 << 48 >>> 48);
        super("Baritone", "Configure Baritone from your GUI", ModuleCategory.Client, l17);
        this.y = new rP("General", "Miscellaneous settings");
        this.z = new BooleanOption("Avoidance", false, l14, "Mob avoidance", (Option)this.y);
        this.A = new DoubleOption("SpawnerAvoidCoeff", 2.0, 0.0, 5.0, 0.1, "Spawner avoidance coefficient", l15, this.y);
        this.B = new IntOption(n13, (short)n14, "SpawnerAvoidRad", 16, (char)n15, 0, 32, 1, "Spawner avoidance radius", this.y);
        this.C = new DoubleOption("MobAvoidCoeff", 1.5, 0.0, 5.0, 0.1, "Mob avoidance coefficient", l15, this.y);
        this.D = new IntOption(n13, (short)n14, "MobAvoidRad", 8, (char)n15, 0, 32, 1, "Mob avoidance radius", this.y);
        this.E = new BooleanOption("Backfill", false, l14, "Backfill", (Option)this.y);
        this.F = new BooleanOption("ToastLog", false, l14, "Log as toast", (Option)this.y);
        this.G = new BooleanOption("ChatDebug", false, l14, "Chat debug", (Option)this.y);
        this.H = new BooleanOption("ChatControl", true, l14, "Chat control", (Option)this.y);
        this.I = new BooleanOption("ChatControlAnyway", false, l14, "Chat control anyway", (Option)this.y);
        this.J = new BooleanOption("FreeLook", true, l14, "Free look", (Option)this.y);
        this.K = new BooleanOption("BlockFreeLook", false, l14, "Block free look", (Option)this.y);
        this.L = new BooleanOption("SmoothLook", false, l14, "Smooth look", (Option)this.y);
        this.M = new IntOption(n13, (short)n14, "SmoothLookTicks", 5, (char)n15, 1, 20, 1, "Smooth look ticks", this.y);
        this.N = new BooleanOption("KeepLookDir", true, l14, "Remain with existing look direction", (Option)this.y);
        this.O = new BooleanOption("AntiCheatCompat", true, l14, "Anti cheat compatibility", (Option)this.y);
        this.P = new BooleanOption("PathCachedOnly", false, l14, "Path through cached only", (Option)this.y);
        this.Q = new BooleanOption("SprintWater", true, l14, "Sprint in water", (Option)this.y);
        this.R = new BooleanOption("PrefixControl", true, l14, "Prefix control", (Option)this.y);
        this.S = new BooleanOption("ShortPrefix", false, l14, "Short baritone prefix", (Option)this.y);
        this.T = new BooleanOption("MsgTag", false, l14, "Use message tag", (Option)this.y);
        this.U = new BooleanOption("EchoCommands", true, l14, "Echo commands", (Option)this.y);
        this.V = new BooleanOption("CensorCoords", false, l14, "Censor coordinates", (Option)this.y);
        this.W = new BooleanOption("CensorCommands", false, l14, "Censor ran commands", (Option)this.y);
        this.X = new BooleanOption("ItemSaver", false, l14, "Item saver", (Option)this.y);
        this.Y = new IntOption(n13, (short)n14, "SaveThreshold", 10, (char)n15, 0, 64, 1, "Item saver threshold", this.y);
        this.Z = new BooleanOption("PreferSilk", false, l14, "Prefer silk touch", (Option)this.y);
        this.aa = new BooleanOption("WalkBreak", true, l14, "Walk while breaking", (Option)this.y);
        this.ab = new BooleanOption("SplicePath", true, l14, "Splice path", (Option)this.y);
        this.ac = new BooleanOption("ExploreBlocks", true, l14, "Explore for blocks", (Option)this.y);
        this.ad = new IntOption(n13, (short)n14, "ExploreOffset", 0, (char)n15, 0, 100, 1, "World exploring chunk offset", this.y);
        this.ae = new IntOption(n13, (short)n14, "ExploreMinSize", 10, (char)n15, 1, 100, 1, "Explore chunk set minimum size", this.y);
        this.af = new IntOption(n13, (short)n14, "ExploreY", 64, (char)n15, -64, 320, 1, "Explore maintain Y", this.y);
        this.ag = new BooleanOption("ReplantCrops", true, l14, "Replant crops", (Option)this.y);
        this.ah = new BooleanOption("ReplantWart", false, l14, "Replant nether wart", (Option)this.y);
        this.ai = new IntOption(n13, (short)n14, "FarmScanSize", 256, (char)n15, 1, 512, 1, "Farm max scan size", this.y);
        this.aj = new BooleanOption("ExtendCache", false, l14, "Extend cache on threshold", (Option)this.y);
        this.ak = new BooleanOption("DistTrim", true, l14, "Distance trim", (Option)this.y);
        this.al = new BooleanOption("CancelInvalid", true, l14, "Cancel on goal invalidation", (Option)this.y);
        this.am = new IntOption(n13, (short)n14, "AxisHeight", 120, (char)n15, 0, 320, 1, "Axis height", this.y);
        this.an = new BooleanOption("DisconnectArrive", false, l14, "Disconnect on arrival", (Option)this.y);
        this.ao = new DoubleOption("FollowDist", 0.0, 0.0, 10.0, 0.1, "Follow offset distance", l15, this.y);
        this.ap = new FloatOption("FollowDir", 0.0f, 0.0f, 360.0f, n10, 1.0f, "Follow offset direction", (short)n11, this.y, n12);
        this.aq = new IntOption(n13, (short)n14, "FollowRad", 3, (char)n15, 0, 20, 1, "Follow radius", this.y);
        this.ar = new IntOption(n13, (short)n14, "FollowMaxDist", 0, (char)n15, 0, 1000, 10, "Follow target max distance", this.y);
        this.as = new BooleanOption("DisableCompCheck", false, l14, "Disable completion check", (Option)this.y);
        this.at = new IntOption(n13, (short)n14, "ChunkExpiry", -1, (char)n15, -1, 3600, 1, "Cached chunks expiry (s)", this.y);
        this.au = new BooleanOption("VerboseEx", false, l14, "Verbose command exceptions", (Option)this.y);
        this.av = new DoubleOption("YBoxSize", 15.0, 0.0, 50.0, 1.0, "Y level box size", l15, this.y);
        this.aw = new BooleanOption("DesktopNotify", false, l14, "Desktop notifications", (Option)this.y);
        this.ax = new BooleanOption("NotifyPath", true, l14, "Notify on path complete", (Option)this.y);
        this.ay = new BooleanOption("NotifyFarmFail", true, l14, "Notify on farm fail", (Option)this.y);
        this.az = new BooleanOption("NotifyBuild", true, l14, "Notify on build finished", (Option)this.y);
        this.aA = new BooleanOption("NotifyExplore", true, l14, "Notify on explore finished", (Option)this.y);
        this.aB = new BooleanOption("NotifyMineFail", true, l14, "Notify on mine fail", (Option)this.y);
        this.aC = new IntOption(n13, (short)n14, "MaxHistLen", 300, (char)n15, 1, 1000, 10, "Max path history length", this.y);
        this.aD = new IntOption(n13, (short)n14, "HistCutoff", 50, (char)n15, 1, 100, 1, "Path history cutoff amount", this.y);
        this.aE = new IntOption(n13, (short)n14, "ChunkPackerSize", 2000, (char)n15, 100, 10000, 100, "Chunk packer queue max size", this.y);
        this.aF = new IntOption(n13, (short)n14, "RightClickSpeed", 4, (char)n15, 1, 20, 1, "Right click speed", this.y);
        this.aG = new IntOption(n13, (short)n14, "BreakSpeed", 6, (char)n15, 1, 20, 1, "Block break speed", this.y);
        this.aH = new IntOption(n13, (short)n14, "MaxChunkFetch", 50, (char)n15, 1, 200, 1, "Pathing max chunk border fetch", this.y);
        this.aI = new DoubleOption("RndLook113", 2.0, 0.0, 10.0, 0.1, "Random looking 1.13", l15, this.y);
        this.aJ = new FloatOption("ReachDist", 4.5f, 1.0f, 10.0f, n10, 0.1f, "Block reach distance", (short)n11, this.y, n12);
        this.aK = new DoubleOption("RndLook", 0.01, 0.0, 1.0, 0.01, "Random looking", l15, this.y);
        this.aL = new BooleanOption("MinImpReprop", true, l14, "Minimum improvement repropagation", (Option)this.y);
        this.aM = new BooleanOption("CutoffLoadBound", false, l14, "Cutoff at load boundary", (Option)this.y);
        this.aN = new rP("Allow", "Permissions and Assumptions");
        this.aO = new BooleanOption("Breaking", true, l14, "Allow breaking blocks", (Option)this.aN);
        this.aP = new BooleanOption("Sprinting", true, l14, "Allow sprinting", (Option)this.aN);
        this.aQ = new BooleanOption("Placing", true, l14, "Allow placing blocks", (Option)this.aN);
        this.aR = new BooleanOption("PlaceInFluidsSource", true, l14, "Allow placing in source fluids", (Option)this.aN);
        this.aS = new BooleanOption("PlaceInFluidsFlow", true, l14, "Allow placing in flowing fluids", (Option)this.aN);
        this.aT = new BooleanOption("Inventory", false, l14, "Allow inventory usage", (Option)this.aN);
        this.aU = new BooleanOption("InvMoveStationary", false, l14, "Only move items when stationary", (Option)this.aN);
        this.aV = new BooleanOption("ExtAutoTool", false, l14, "Assume external auto tool", (Option)this.aN);
        this.aW = new BooleanOption("AutoTool", true, l14, "Use auto tool", (Option)this.aN);
        this.aX = new BooleanOption("StrictLiquid", false, l14, "Strict liquid check", (Option)this.aN);
        this.aY = new BooleanOption("WaterBucketFall", true, l14, "Allow water bucket fall", (Option)this.aN);
        this.aZ = new BooleanOption("WalkOnWater", false, l14, "Assume walk on water (Jesus)", (Option)this.aN);
        this.a0 = new BooleanOption("WalkOnLava", false, l14, "Assume walk on lava (Jesus)", (Option)this.aN);
        this.a1 = new BooleanOption("Step", false, l14, "Assume step", (Option)this.aN);
        this.a2 = new BooleanOption("SafeWalk", false, l14, "Assume safe walk", (Option)this.aN);
        this.a3 = new BooleanOption("JumpAtBuildLimit", false, l14, "Allow jump at build limit", (Option)this.aN);
        this.a4 = new BooleanOption("ParkourAscend", true, l14, "Allow parkour ascend", (Option)this.aN);
        this.a5 = new BooleanOption("DiagonalDescend", false, l14, "Allow diagonal descend", (Option)this.aN);
        this.a6 = new BooleanOption("DiagonalAscend", false, l14, "Allow diagonal ascend", (Option)this.aN);
        this.a7 = new BooleanOption("Downward", true, l14, "Allow downward movement", (Option)this.aN);
        this.a8 = new BooleanOption("Vines", false, l14, "Allow vines", (Option)this.aN);
        this.a9 = new BooleanOption("WalkOnBottomSlab", true, l14, "Allow walk on bottom slab", (Option)this.aN);
        this.a_ = new BooleanOption("Parkour", false, l14, "Allow parkour", (Option)this.aN);
        this.ba = new BooleanOption("ParkourPlace", false, l14, "Allow parkour place", (Option)this.aN);
        this.bb = new BooleanOption("PotionEffects", true, l14, "Consider potion effects", (Option)this.aN);
        this.bc = new BooleanOption("SprintAscends", true, l14, "Sprint ascends", (Option)this.aN);
        this.bd = new BooleanOption("OvershootTraverse", true, l14, "Overshoot traverse", (Option)this.aN);
        this.be = new BooleanOption("PauseFallBlocks", true, l14, "Pause mining for falling blocks", (Option)this.aN);
        this.bf = new BooleanOption("RightClickContainer", true, l14, "Right click container on arrival", (Option)this.aN);
        this.bg = new BooleanOption("EnterPortal", true, l14, "Enter portals", (Option)this.aN);
        this.bh = new BooleanOption("OvershootDiagDesc", true, l14, "Allow overshoot diagonal descend", (Option)this.aN);
        this.bi = new BooleanOption("SimplifyUnloadedY", true, l14, "Simplify unloaded Y coord", (Option)this.aN);
        this.bj = new BooleanOption("RepackBlockChange", true, l14, "Repack on any block change", (Option)this.aN);
        this.bk = new BooleanOption("OnlyExposedOres", false, l14, "Only mine exposed ores", (Option)this.aN);
        this.bl = new rP("Pathing", "Pathfinding behavior and costs");
        this.bm = new DoubleOption("PlacePenalty", 20.0, 0.0, 100.0, 0.1, "Block placement penalty", l15, this.bl);
        this.bn = new DoubleOption("BreakPenalty", 2.0, 0.0, 100.0, 0.1, "Block break additional penalty", l15, this.bl);
        this.bo = new DoubleOption("JumpPenalty", 2.0, 0.0, 100.0, 0.1, "Jump penalty", l15, this.bl);
        this.bp = new DoubleOption("WalkWaterPenalty", 3.0, 0.0, 100.0, 0.1, "Walk on water penalty", l15, this.bl);
        this.bq = new DoubleOption("AvoidBreakMult", 0.1, 0.0, 10.0, 0.1, "Avoid breaking multiplier for avoid blocks", l15, this.bl);
        this.br = new DoubleOption("CostHeuristic", 3.563, 0.0, 10.0, 0.01, "Cost heuristic", l15, this.bl);
        this.bs = new DoubleOption("BacktrackCoeff", 0.5, 0.0, 5.0, 0.1, "Backtrack cost favoring coefficient", l15, this.bl);
        this.bt = new DoubleOption("MaxCostInc", 10.0, 0.0, 100.0, 0.1, "Max cost increase", l15, this.bl);
        this.bu = new DoubleOption("CutoffFactor", 0.9, 0.0, 1.0, 0.01, "Path cutoff factor", l15, this.bl);
        this.bv = new FloatOption("MapLoadFactor", 0.75f, 0.1f, 1.0f, n10, 0.05f, "Pathing map load factor", (short)n11, this.bl, n12);
        this.bw = new IntOption(n13, (short)n14, "CostVerifLookahead", 5, (char)n15, 1, 20, 1, "Cost verification lookahead", this.bl);
        this.bx = new IntOption(n13, (short)n14, "CutoffMinLen", 30, (char)n15, 1, 100, 1, "Path cutoff minimum length", this.bl);
        this.by = new IntOption(n13, (short)n14, "PlanTickLookahead", 150, (char)n15, 1, 1000, 10, "Planning tick lookahead", this.bl);
        this.bz = new IntOption(n13, (short)n14, "MapDefaultSize", 1024, (char)n15, 128, 65536, 128, "Pathing map default size", this.bl);
        this.bA = new IntOption(n13, (short)n14, "MaxFallNoWater", 3, (char)n15, 1, 10, 1, "Max fall height (no water)", this.bl);
        this.bB = new IntOption(n13, (short)n14, "MaxFallBucket", 20, (char)n15, 1, 100, 1, "Max fall height (bucket)", this.bl);
        this.bC = new IntOption(n13, (short)n14, "MoveTimeout", 100, (char)n15, 10, 1000, 10, "Movement timeout ticks", this.bl);
        this.bD = new BooleanOption("SlowPath", false, l14, "Slow path", (Option)this.bl);
        this.bE = new IntOption(n13, (short)n14, "SlowPathDelay", 100, (char)n15, 0, 1000, 10, "Slow path delay MS", this.bl);
        this.bF = new IntOption(n13, (short)n14, "SlowPathTimeout", 40000, (char)n15, 1000, 100000, 1000, "Slow path timeout MS", this.bl);
        this.bG = new IntOption(n13, (short)n14, "PrimaryTimeout", 500, (char)n15, 100, 5000, 100, "Primary timeout MS", this.bl);
        this.bH = new IntOption(n13, (short)n14, "FailureTimeout", 2000, (char)n15, 500, 10000, 100, "Failure timeout MS", this.bl);
        this.bI = new IntOption(n13, (short)n14, "PlanAheadPrimTimeout", 4000, (char)n15, 500, 10000, 100, "Plan ahead primary timeout MS", this.bl);
        this.bJ = new IntOption(n13, (short)n14, "PlanAheadFailTimeout", 5000, (char)n15, 500, 20000, 100, "Plan ahead failure timeout MS", this.bl);
        this.bK = new IntOption(n13, (short)n14, "InvMoveTicks", 1, (char)n15, 1, 20, 1, "Ticks between inventory moves", this.bl);
        this.bL = new BooleanOption("BlacklistOnFail", true, l14, "Blacklist closest on failure", (Option)this.bl);
        this.bM = new rP("Elytra", "Elytra flight configuration");
        this.bN = new BooleanOption("FreeLook", true, l14, "Elytra free look", (Option)this.bM);
        this.bO = new BooleanOption("SmoothLook", false, l14, "Elytra smooth look", (Option)this.bM);
        this.bP = new BooleanOption("ConserveFireworks", false, l14, "Conserve fireworks", (Option)this.bM);
        this.bQ = new BooleanOption("Raytraces", false, l14, "Render raytraces", (Option)this.bM);
        this.bR = new BooleanOption("HitboxRaytraces", false, l14, "Render hitbox raytraces", (Option)this.bM);
        this.bS = new BooleanOption("Simulation", true, l14, "Render simulation", (Option)this.bM);
        this.bT = new BooleanOption("AutoJump", false, l14, "Elytra auto jump", (Option)this.bM);
        this.bU = new BooleanOption("PredictTerrain", false, l14, "Predict terrain", (Option)this.bM);
        this.bV = new BooleanOption("AutoSwap", true, l14, "Auto swap", (Option)this.bM);
        this.bW = new BooleanOption("EmergencyLand", true, l14, "Allow emergency land", (Option)this.bM);
        this.bX = new BooleanOption("LandNetherFort", false, l14, "Allow land on nether fortress", (Option)this.bM);
        this.bY = new BooleanOption("TermsAccepted", false, l14, "Terms accepted", (Option)this.bM);
        this.bZ = new BooleanOption("ChatSpam", false, l14, "Chat spam", (Option)this.bM);
        this.b0 = new IntOption(n13, (short)n14, "SimTicks", 20, (char)n15, 1, 100, 1, "Simulation ticks", this.bM);
        this.b1 = new IntOption(n13, (short)n14, "PitchRange", 25, (char)n15, 1, 90, 1, "Pitch range", this.bM);
        this.b2 = new IntOption(n13, (short)n14, "FireworkDelay", 15, (char)n15, 0, 100, 1, "Firework setback use delay", this.bM);
        this.b3 = new IntOption(n13, (short)n14, "MinDurability", 5, (char)n15, 1, 100, 1, "Minimum durability", this.bM);
        this.b4 = new IntOption(n13, (short)n14, "MinFireworks", 5, (char)n15, 0, 64, 1, "Min fireworks before landing", this.bM);
        this.b5 = new IntOption(n13, (short)n14, "CullDist", 5000, (char)n15, 1000, 20000, 100, "Cache cull distance", this.bM);
        this.b6 = new DoubleOption("FireworkSpeed", 1.2, 0.1, 5.0, 0.1, "Firework speed", l15, this.bM);
        this.b7 = new DoubleOption("MinAvoidance", 0.2, 0.0, 2.0, 0.1, "Minimum avoidance", l15, this.bM);
        this.b8 = new IntOption(n13, (short)n14, "CullTime", 180, (char)n15, 10, 1000, 10, "Time between cache cull (s)", this.bM);
        this.b9 = new rP("Mining", "Mining configuration");
        this.b_ = new BooleanOption("LegitMine", false, l14, "Legit mining mode", (Option)this.b9);
        this.ca = new BooleanOption("LegitDiagonals", false, l14, "Legit mine include diagonals", (Option)this.b9);
        this.cb = new IntOption(n13, (short)n14, "LegitY", -59, (char)n15, -64, 320, 1, "Legit mine Y level", this.b9);
        this.cc = new BooleanOption("ScanDropped", true, l14, "Scan dropped items", (Option)this.b9);
        this.cd = new BooleanOption("InternalAirExc", true, l14, "Internal mining air exception", (Option)this.b9);
        this.ce = new BooleanOption("ForceInternal", true, l14, "Force internal mining", (Option)this.b9);
        this.cf = new BooleanOption("UseSword", true, l14, "Use sword to mine", (Option)this.b9);
        this.cg = new BooleanOption("ExposedDist", false, l14, "Allow only exposed ores distance", (Option)this.b9);
        this.ch = new IntOption(n13, (short)n14, "ExpOresDist", 1, (char)n15, 1, 10, 1, "Allow only exposed ores distance val", this.b9);
        this.ci = new IntOption(n13, (short)n14, "MaxOreLocs", 64, (char)n15, 1, 500, 1, "Max ore locations count", this.b9);
        this.cj = new IntOption(n13, (short)n14, "GoalUpdateInt", 5, (char)n15, 1, 100, 1, "Mine goal update interval", this.b9);
        this.ck = new IntOption(n13, (short)n14, "MaxCachedScan", 10, (char)n15, 1, 100, 1, "Max cached world scan count", this.b9);
        this.cl = new IntOption(n13, (short)n14, "MinY", 0, (char)n15, -64, 320, 1, "Min Y while mining", this.b9);
        this.cm = new IntOption(n13, (short)n14, "MaxY", 2031, (char)n15, -64, 2031, 1, "Max Y while mining", this.b9);
        this.cn = new IntOption(n13, (short)n14, "DropLoiterMS", 250, (char)n15, 0, 5000, 50, "Mine drop loiter duration", this.b9);
        this.co = new rP("Building", "Builder configuration");
        this.cp = new BooleanOption("IgnoreExisting", false, l14, "Build ignore existing", (Option)this.co);
        this.cq = new BooleanOption("IgnoreDirection", false, l14, "Build ignore direction", (Option)this.co);
        this.cr = new BooleanOption("AvoidFalling", true, l14, "Avoid updating falling blocks", (Option)this.co);
        this.cs = new BooleanOption("InLayers", false, l14, "Build in layers", (Option)this.co);
        this.ct = new BooleanOption("LayerOrder", false, l14, "Layer order", (Option)this.co);
        this.cu = new IntOption(n13, (short)n14, "LayerHeight", 1, (char)n15, 1, 256, 1, "Layer height", this.co);
        this.cv = new IntOption(n13, (short)n14, "StartLayer", 0, (char)n15, 0, 256, 1, "Start at layer", this.co);
        this.cw = new BooleanOption("SkipFailed", false, l14, "Skip failed layers", (Option)this.co);
        this.cx = new BooleanOption("OnlySelection", false, l14, "Build only selection", (Option)this.co);
        this.cy = new BooleanOption("RepeatSneaky", true, l14, "Build repeat sneaky", (Option)this.co);
        this.cz = new IntOption(n13, (short)n14, "RepeatCount", -1, (char)n15, -1, 100, 1, "Build repeat count", this.co);
        this.cA = new IntOption(n13, (short)n14, "RepeatX", 0, (char)n15, 0, 10, 1, "Repeat X", this.co);
        this.cB = new IntOption(n13, (short)n14, "RepeatY", 0, (char)n15, 0, 10, 1, "Repeat Y", this.co);
        this.cC = new IntOption(n13, (short)n14, "RepeatZ", 0, (char)n15, 0, 10, 1, "Repeat Z", this.co);
        this.cD = new BooleanOption("BreakAbove", false, l14, "Break from above", (Option)this.co);
        this.cE = new BooleanOption("GoalBreakAbove", false, l14, "Goal break from above", (Option)this.co);
        this.cF = new BooleanOption("MapArt", false, l14, "Map art mode", (Option)this.co);
        this.cG = new BooleanOption("OkIfWater", false, l14, "Ok if water", (Option)this.co);
        this.cH = new IntOption(n13, (short)n14, "IncorrectSize", 100, (char)n15, 0, 1000, 1, "Incorrect size", this.co);
        this.cI = new DoubleOption("BreakCorrectMult", 10.0, 0.0, 100.0, 0.1, "Break correct block penalty multiplier", l15, this.co);
        this.cJ = new DoubleOption("PlaceIncorrectMult", 2.0, 0.0, 100.0, 0.1, "Place incorrect block penalty multiplier", l15, this.co);
        this.cK = new BooleanOption("SchemX", false, l14, "Schematic orientation X", (Option)this.co);
        this.cL = new BooleanOption("SchemY", false, l14, "Schematic orientation Y", (Option)this.co);
        this.cM = new BooleanOption("SchemZ", false, l14, "Schematic orientation Z", (Option)this.co);
        this.cN = new ModeOption("SchemRotation", Rotation.NONE, "Schematic rotation", l11, (Option)this.co);
        this.cO = new ModeOption("SchemMirror", Mirror.NONE, "Schematic mirror", l11, (Option)this.co);
        this.cP = new IntOption(n13, (short)n14, "ScanRadius", 5, (char)n15, 1, 10, 1, "Builder tick scan radius", this.co);
        this.cQ = new rP("Rendering", "Visual settings");
        this.cR = new BooleanOption("CachedChunks", false, l14, "Render cached chunks", (Option)this.cQ);
        this.cS = new FloatOption("CachedOpacity", 0.5f, 0.05f, 1.0f, n10, 0.05f, "Cached chunks opacity", (short)n11, this.cQ, n12);
        this.cT = new BooleanOption("Path", true, l14, "Render path", (Option)this.cQ);
        this.cU = new BooleanOption("PathLine", false, l14, "Render path as line", (Option)this.cQ);
        this.cV = new BooleanOption("Goal", true, l14, "Render goal", (Option)this.cQ);
        this.cW = new BooleanOption("GoalAnimated", true, l14, "Render goal animated", (Option)this.cQ);
        this.cX = new BooleanOption("SelectionBoxes", true, l14, "Render selection boxes", (Option)this.cQ);
        this.cY = new BooleanOption("GoalIgnoreDepth", true, l14, "Render goal ignore depth", (Option)this.cQ);
        this.cZ = new BooleanOption("GoalXZBeacon", false, l14, "Render goal XZ beacon", (Option)this.cQ);
        this.c0 = new BooleanOption("SelBoxIgnoreDepth", true, l14, "Render selection boxes ignore depth", (Option)this.cQ);
        this.c1 = new BooleanOption("PathIgnoreDepth", true, l14, "Render path ignore depth", (Option)this.cQ);
        this.c2 = new BooleanOption("FadePath", false, l14, "Fade path", (Option)this.cQ);
        this.c3 = new BooleanOption("Selection", true, l14, "Render selection", (Option)this.cQ);
        this.c4 = new BooleanOption("SelIgnoreDepth", true, l14, "Render selection ignore depth", (Option)this.cQ);
        this.c5 = new BooleanOption("SelCorners", true, l14, "Render selection corners", (Option)this.cQ);
        this.c6 = new FloatOption("SelOpacity", 0.5f, 0.0f, 1.0f, n10, 0.05f, "Selection opacity", (short)n11, this.cQ, n12);
        this.c7 = new FloatOption("SelWidth", 2.0f, 0.1f, 10.0f, n10, 0.1f, "Selection line width", (short)n11, this.cQ, n12);
        this.c8 = new FloatOption("PathWidth", 5.0f, 1.0f, 10.0f, n10, 0.1f, "Path line width", (short)n11, this.cQ, n12);
        this.c9 = new FloatOption("GoalWidth", 3.0f, 1.0f, 10.0f, n10, 0.1f, "Goal line width", (short)n11, this.cQ, n12);
        this.c_ = new rP("Colors", "Color configuration");
        Object[] objectArray = new Object[4];
        objectArray[3] = "Color for current path";
        objectArray[2] = Color.RED;
        objectArray[1] = l16;
        objectArray[0] = "CurrentPath";
        this.da = this.a(objectArray);
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = "Color for next path";
        objectArray2[2] = Color.MAGENTA;
        objectArray2[1] = l16;
        objectArray2[0] = "NextPath";
        this.db = this.a(objectArray2);
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = "Color for blocks to break";
        objectArray3[2] = Color.RED;
        objectArray3[1] = l16;
        objectArray3[0] = "ToBreak";
        this.dc = this.a(objectArray3);
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = "Color for blocks to place";
        objectArray4[2] = Color.GREEN;
        objectArray4[1] = l16;
        objectArray4[0] = "ToPlace";
        this.dd = this.a(objectArray4);
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = "Color for blocks to walk into";
        objectArray5[2] = Color.MAGENTA;
        objectArray5[1] = l16;
        objectArray5[0] = "ToWalkInto";
        this.de = this.a(objectArray5);
        Object[] objectArray6 = new Object[4];
        objectArray6[3] = "Color for best path so far";
        objectArray6[2] = Color.BLUE;
        objectArray6[1] = l16;
        objectArray6[0] = "BestPath";
        this.df = this.a(objectArray6);
        Object[] objectArray7 = new Object[4];
        objectArray7[3] = "Color for most recent considered";
        objectArray7[2] = Color.CYAN;
        objectArray7[1] = l16;
        objectArray7[0] = "RecentConsidered";
        this.dg = this.a(objectArray7);
        Object[] objectArray8 = new Object[4];
        objectArray8[3] = "Color for goal box";
        objectArray8[2] = Color.GREEN;
        objectArray8[1] = l16;
        objectArray8[0] = "GoalBox";
        this.dh = this.a(objectArray8);
        Object[] objectArray9 = new Object[4];
        objectArray9[3] = "Color for inverted goal box";
        objectArray9[2] = Color.RED;
        objectArray9[1] = l16;
        objectArray9[0] = "InvGoalBox";
        this.di = this.a(objectArray9);
        Object[] objectArray10 = new Object[4];
        objectArray10[3] = "Color for selection";
        objectArray10[2] = Color.CYAN;
        objectArray10[1] = l16;
        objectArray10[0] = "Selection";
        this.dj = this.a(objectArray10);
        Object[] objectArray11 = new Object[4];
        objectArray11[3] = "Color for selection pos 1";
        objectArray11[2] = Color.BLACK;
        objectArray11[1] = l16;
        objectArray11[0] = "SelPos1";
        this.dk = this.a(objectArray11);
        Object[] objectArray12 = new Object[4];
        objectArray12[3] = "Color for selection pos 2";
        objectArray12[2] = Color.ORANGE;
        objectArray12[1] = l16;
        objectArray12[0] = "SelPos2";
        this.dl = this.a(objectArray12);
        Object[] objectArray13 = new Object[2];
        objectArray13[1] = l12;
        objectArray13[0] = false;
        this.n(objectArray13);
        Boze.d.subscribe(this);
        this.h(new Object[0]);
        this.z.f(new Object[]{sH::N});
        this.A.f(new Object[]{sH::bY});
        this.B.f(new Object[]{sH::Z});
        this.C.f(new Object[]{sH::bZ});
        this.D.f(new Object[]{sH::aa});
        this.E.f(new Object[]{sH::W});
        this.F.f(new Object[]{sH::X});
        this.G.f(new Object[]{sH::Y});
        this.H.f(new Object[]{sH::Z});
        this.I.f(new Object[]{sH::aa});
        this.J.f(new Object[]{sH::al});
        this.K.f(new Object[]{sH::am});
        this.L.f(new Object[]{sH::ao});
        this.M.f(new Object[]{sH::ax});
        this.N.f(new Object[]{sH::aq});
        this.O.f(new Object[]{sH::ar});
        this.P.f(new Object[]{sH::as});
        this.Q.f(new Object[]{sH::at});
        this.R.f(new Object[]{sH::aw});
        this.S.f(new Object[]{sH::ax});
        this.T.f(new Object[]{sH::ay});
        this.U.f(new Object[]{bl -> {
            long l = fb ^ 0x71C9D83F20E3L;
            long l10 = l ^ 0x10A45D0212E7L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.az(objectArray);
        }});
        this.V.f(new Object[]{bl -> {
            long l = fb ^ 0x72B5158CB3ADL;
            long l10 = l ^ 0x4FD79F592FD1L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.aA(objectArray);
        }});
        this.W.f(new Object[]{bl -> {
            long l = fb ^ 0x6DEC37A53FA8L;
            long l10 = l ^ 0x4635B572E115L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.aB(objectArray);
        }});
        this.X.f(new Object[]{bl -> {
            long l = fb ^ 0x33E7E9341E3FL;
            long l10 = l ^ 0x2D1A2936A9A8L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.aC(objectArray);
        }});
        this.Y.f(new Object[]{n -> {
            long l = fb ^ 0x19D58CFD01B4L;
            long l10 = l ^ 0x16215834AE91L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l10;
            sH.ay(objectArray);
        }});
        this.Z.f(new Object[]{bl -> {
            long l = fb ^ 0x1D9E319B9E1EL;
            long l10 = l ^ 0x292A3295AF3DL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.aD(objectArray);
        }});
        this.aa.f(new Object[]{bl -> {
            long l = fb ^ 0x6FD89B49F1FDL;
            long l10 = l ^ 0x6BD05A73ED16L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.aE(objectArray);
        }});
        this.ab.f(new Object[]{bl -> {
            long l = fb ^ 0x40E960AFBC65L;
            long l10 = l ^ 0x2D69D3540995L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.aF(objectArray);
        }});
        this.ac.f(new Object[]{bl -> {
            long l = fb ^ 0x3E6E2237BA0BL;
            long l10 = l ^ 0x63CDA2C372C6L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.aH(objectArray);
        }});
        this.ad.f(new Object[]{n -> {
            long l = fb ^ 0x5D9549587A26L;
            long l10 = l ^ 0x13D1081F4698L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l10;
            sH.by(objectArray);
        }});
        this.ae.f(new Object[]{n -> {
            long l = fb ^ 0x4AE4DB439E7L;
            long l10 = l ^ 0x7B7ABDF470C9L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (int)n;
            sH.bz(objectArray);
        }});
        this.af.f(new Object[]{n -> {
            long l = fb ^ 0x63F7F72419BFL;
            long l10 = l ^ 0x5EA62820F7AEL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l10;
            sH.bA(objectArray);
        }});
        this.ag.f(new Object[]{bl -> {
            long l = fb ^ 0x4896EC8A1410L;
            long l10 = l ^ 0x5BF60A300193L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.aI(objectArray);
        }});
        this.ah.f(new Object[]{bl -> {
            long l = fb ^ 0x3ABF31603DB8L;
            long l10 = l ^ 0x27DB3796EC79L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.aJ(objectArray);
        }});
        this.ai.f(new Object[]{n -> {
            long l = fb ^ 0x572A8730F072L;
            long l10 = l ^ 0x3D5D6DF0F408L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l10;
            sH.bB(objectArray);
        }});
        this.aj.f(new Object[]{bl -> {
            long l = fb ^ 0x11D7E24AB7EFL;
            long l10 = l ^ 0x5C523852982L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.aK(objectArray);
        }});
        this.ak.f(new Object[]{bl -> {
            long l = fb ^ 0x78F314ADC975L;
            long l10 = l ^ 0x5A1E107B762AL;
            int n = (int)(l10 >>> 32);
            int n10 = (int)(l10 << 32 >>> 48);
            int n11 = (int)(l10 << 48 >>> 48);
            Object[] objectArray = new Object[4];
            objectArray[3] = (int)((short)n11);
            objectArray[2] = (int)((short)n10);
            objectArray[1] = (boolean)bl;
            objectArray[0] = n;
            sH.aX(objectArray);
        }});
        this.al.f(new Object[]{bl -> {
            long l = fb ^ 0xF6DDF977499L;
            long l10 = l ^ 0x3C90B4D77B59L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.aY(objectArray);
        }});
        this.am.f(new Object[]{n -> {
            long l = fb ^ 0x3CB72CE453E5L;
            long l10 = l ^ 0xF8497BF5037L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (int)n;
            sH.bH(objectArray);
        }});
        this.an.f(new Object[]{bl -> {
            long l = fb ^ 0x65A9AA691873L;
            long l10 = l ^ 0x6D8C1DA8D39L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.aZ(objectArray);
        }});
        this.ao.f(new Object[]{d -> {
            long l = fb ^ 0x25B697DD1F97L;
            long l10 = l ^ 0x2186F5EB54BCL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (double)d;
            sH.b4(objectArray);
        }});
        this.ap.f(new Object[]{f -> {
            long l = fb ^ 0x17ED45BB9692L;
            long l10 = l ^ 0x24608D335EB1L;
            Object[] objectArray = new Object[2];
            objectArray[1] = Float.valueOf(f.floatValue());
            objectArray[0] = l10;
            sH.bZ(objectArray);
        }});
        this.aq.f(new Object[]{n -> {
            long l = fb ^ 0x3682BA50081AL;
            long l10 = l ^ 0xF917F3B8451L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l10;
            sH.bJ(objectArray);
        }});
        this.ar.f(new Object[]{n -> {
            long l = fb ^ 0x562F647326CCL;
            long l10 = l ^ 0x51C6945DC670L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l10;
            sH.bK(objectArray);
        }});
        this.as.f(new Object[]{bl -> {
            long l = fb ^ 0x3202E01B50C9L;
            long l10 = l ^ 0x2AA55CCC12A4L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.a4(objectArray);
        }});
        this.at.f(new Object[]{n -> {
            long l = fb ^ 0x45B9BE31E9EBL;
            long l10 = l ^ 0x4893E8922CCDL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (long)n.intValue();
            sH.cl(objectArray);
        }});
        this.au.f(new Object[]{bl -> {
            long l = fb ^ 0x313EA1F5E7A4L;
            long l10 = l ^ 0xD164EC389ABL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.a5(objectArray);
        }});
        this.av.f(new Object[]{d -> {
            long l = fb ^ 0x7DFCD0466E7DL;
            long l10 = l ^ 0x6AC62F96CA6L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (double)d;
            objectArray[0] = l10;
            sH.b5(objectArray);
        }});
        this.aw.f(new Object[]{bl -> {
            long l = fb ^ 0x5B3C4EA8E8DFL;
            long l10 = l ^ 0x4B8BA8BF15F7L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.a_(objectArray);
        }});
        this.ax.f(new Object[]{bl -> {
            long l = fb ^ 0x49EC623B8623L;
            long l10 = l ^ 0x435386514D8CL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.ba(objectArray);
        }});
        this.ay.f(new Object[]{bl -> {
            long l = fb ^ 0x528669CFE5B4L;
            long l10 = l ^ 0x3C9B2AFECD4CL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.bb(objectArray);
        }});
        this.az.f(new Object[]{bl -> {
            long l = fb ^ 0x6FD26950B456L;
            long l10 = l ^ 0x616423DB2C1AL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.bc(objectArray);
        }});
        this.aA.f(new Object[]{bl -> {
            long l = fb ^ 0x31D89BA7548EL;
            long l10 = l ^ 0x2D4EADCA455L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.bd(objectArray);
        }});
        this.aB.f(new Object[]{bl -> {
            long l = fb ^ 0x7C68E23D6585L;
            long l10 = l ^ 0x2F884332E867L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.be(objectArray);
        }});
        this.aC.f(new Object[]{n -> {
            long l = fb ^ 0x69BDDB78B1L;
            long l10 = l ^ 0x49D31B222389L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l10;
            sH.bq(objectArray);
        }});
        this.aD.f(new Object[]{n -> {
            long l = fb ^ 0x391D536920A2L;
            long l10 = l ^ 0x1565106BFE92L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (int)n;
            sH.br(objectArray);
        }});
        this.aE.f(new Object[]{n -> {
            long l = fb ^ 0x631D86106E87L;
            long l10 = l ^ 0x585721136200L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l10;
            sH.aw(objectArray);
        }});
        this.aF.f(new Object[]{n -> {
            long l = fb ^ 0x73589667974DL;
            long l10 = l ^ 0x18EDA5D633F5L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l10;
            sH.W(objectArray);
        }});
        this.aG.f(new Object[]{n -> {
            long l = fb ^ 0x63600A83E7ACL;
            long l10 = l ^ 0x4263D611C2CAL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (int)n;
            sH.X(objectArray);
        }});
        this.aH.f(new Object[]{n -> {
            long l = fb ^ 0x257C3B28567AL;
            long l10 = l ^ 0x7AD8A5158EE2L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (int)n;
            sH.Y(objectArray);
        }});
        this.aI.f(new Object[]{d -> {
            long l = fb ^ 0x524906681783L;
            long l10 = l ^ 0x5E19345ED321L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (double)d;
            objectArray[0] = l10;
            sH.bT(objectArray);
        }});
        this.aJ.f(new Object[]{f -> {
            long l = fb ^ 0x7F39D5B64B4CL;
            long l10 = l ^ 0x6BF711F0A1C3L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = Float.valueOf(f.floatValue());
            sH.bU(objectArray);
        }});
        this.aK.f(new Object[]{d -> {
            long l = fb ^ 0x51D1BEEA9214L;
            long l10 = l ^ 0x2EE9DC2D8EBAL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (double)d;
            sH.bV(objectArray);
        }});
        this.aL.f(new Object[]{bl -> {
            long l = fb ^ 0x5E415D90B4D3L;
            long l10 = l ^ 0x101D9D2552A1L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.Q(objectArray);
        }});
        this.aM.f(new Object[]{bl -> {
            long l = fb ^ 0x4BBE8B596BDEL;
            long l10 = l ^ 0xB2C8BBD5DA4L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.R(objectArray);
        }});
        this.aO.f(new Object[]{bl -> {
            long l = fb ^ 0x38C4994B9603L;
            long l10 = l ^ 0x3FDEFB191F9L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.k(objectArray);
        }});
        this.aP.f(new Object[]{bl -> {
            long l = fb ^ 0x37C46FADC7BAL;
            long l10 = l ^ 0x642D3ADC3DDBL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.l(objectArray);
        }});
        this.aQ.f(new Object[]{bl -> {
            long l = fb ^ 0xF42C76C4A79L;
            long l10 = l ^ 0x4E6441DCF4B9L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.m(objectArray);
        }});
        this.aR.f(new Object[]{bl -> {
            long l = fb ^ 0xE0E8975B1AFL;
            long l10 = l ^ 0x12C7D858B8B0L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.n(objectArray);
        }});
        this.aS.f(new Object[]{bl -> {
            long l = fb ^ 0x52B1B668982EL;
            long l10 = l ^ 0x1B2A42672721L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.o(objectArray);
        }});
        this.aT.f(new Object[]{bl -> {
            long l = fb ^ 0x29E87B28FF4CL;
            long l10 = l ^ 0x78F2BE141504L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.p(objectArray);
        }});
        this.aU.f(new Object[]{bl -> {
            long l = fb ^ 0x2CE166E192D8L;
            long l10 = l ^ 0x31E349C98892L;
            int n = (int)(l10 >>> 32);
            int n10 = (int)(l10 << 32 >>> 32);
            Object[] objectArray = new Object[3];
            objectArray[2] = (boolean)bl;
            objectArray[1] = n10;
            objectArray[0] = n;
            sH.q(objectArray);
        }});
        this.aV.f(new Object[]{bl -> {
            long l = fb ^ 0x3E890B535EF9L;
            long l10 = l ^ 0x7A65B46AD7C4L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.r(objectArray);
        }});
        this.aW.f(new Object[]{bl -> {
            long l = fb ^ 0x107C5E0DF4C6L;
            long l10 = l ^ 0x77511B8A74E9L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.s(objectArray);
        }});
        this.aX.f(new Object[]{bl -> {
            long l = fb ^ 0x15B1AF325AE7L;
            long l10 = l ^ 0x394D95B073C8L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.t(objectArray);
        }});
        this.aY.f(new Object[]{bl -> {
            long l = fb ^ 0x8D551AC6A21L;
            long l10 = l ^ 0x12F06EF21B1FL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.u(objectArray);
        }});
        this.aZ.f(new Object[]{bl -> {
            long l = fb ^ 0xB3712044964L;
            long l10 = l ^ 0x51F436EEF9EBL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.i(objectArray);
        }});
        this.a0.f(new Object[]{bl -> {
            long l = fb ^ 0x5B500622DD62L;
            long l10 = l ^ 0x28671ECA4598L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.j(objectArray);
        }});
        this.a1.f(new Object[]{bl -> {
            long l = fb ^ 0x391DA99A6BE2L;
            long l10 = l ^ 0x7F0F087651BL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.v(objectArray);
        }});
        this.a2.f(new Object[]{bl -> {
            long l = fb ^ 0x413564D4A11FL;
            long l10 = l ^ 0x2D150A4FDE8DL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.w(objectArray);
        }});
        this.a3.f(new Object[]{bl -> {
            long l = fb ^ 0x209CA33B3526L;
            long l10 = l ^ 0x19A6F2398EB9L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.x(objectArray);
        }});
        this.a4.f(new Object[]{bl -> {
            long l = fb ^ 0x4BDCB1276AE6L;
            long l10 = l ^ 0x634F7E0D99B3L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.y(objectArray);
        }});
        this.a5.f(new Object[]{bl -> {
            long l = fb ^ 0x42CF13B6DC9CL;
            long l10 = l ^ 0x2C00F471DF1CL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.z(objectArray);
        }});
        this.a6.f(new Object[]{bl -> {
            long l = fb ^ 0x613B4E915B33L;
            long l10 = l ^ 0x53DC51C99C8DL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.A(objectArray);
        }});
        this.a7.f(new Object[]{bl -> {
            long l = fb ^ 0x10E9C6B71BEBL;
            long l10 = l ^ 0x379D7965782FL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.B(objectArray);
        }});
        this.a8.f(new Object[]{bl -> {
            long l = fb ^ 0x65493B309443L;
            long l10 = l ^ 0x509CB637F9CEL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.F(objectArray);
        }});
        this.a9.f(new Object[]{bl -> {
            long l = fb ^ 0x65DF3C06400EL;
            long l10 = l ^ 0x8E506E5EC9L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.G(objectArray);
        }});
        this.a_.f(new Object[]{bl -> {
            long l = fb ^ 0x71D2D248AD1FL;
            long l10 = l ^ 0x5A515AC34F60L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.H(objectArray);
        }});
        this.ba.f(new Object[]{bl -> {
            long l = fb ^ 0x15582E5D5B19L;
            long l10 = l ^ 0x5B6B553AF6C4L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.I(objectArray);
        }});
        this.bb.f(new Object[]{bl -> {
            long l = fb ^ 0xE42CEE043E3L;
            long l10 = l ^ 0xDAA40277D55L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.J(objectArray);
        }});
        this.bc.f(new Object[]{bl -> {
            long l = fb ^ 0x6881DA962789L;
            long l10 = l ^ 0x6BA8DB1F99EEL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.K(objectArray);
        }});
        this.bd.f(new Object[]{bl -> {
            long l = fb ^ 0x1C532D824A61L;
            long l10 = l ^ 0x7432A59A287BL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.L(objectArray);
        }});
        this.be.f(new Object[]{bl -> {
            long l = fb ^ 0x1ABD0B4209CFL;
            long l10 = l ^ 0x771D270C0E1DL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.M(objectArray);
        }});
        this.bf.f(new Object[]{bl -> {
            long l = fb ^ 0x21F92E5B90ECL;
            long l10 = l ^ 0x5000AD232963L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.O(objectArray);
        }});
        this.bg.f(new Object[]{bl -> {
            long l = fb ^ 0x7D40B3D43BF8L;
            long l10 = l ^ 0x25C87B482ABL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.P(objectArray);
        }});
        this.bh.f(new Object[]{bl -> {
            long l = fb ^ 0x25845D8E783AL;
            long l10 = l ^ 0x49E4593A41AL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.S(objectArray);
        }});
        this.bi.f(new Object[]{bl -> {
            long l = fb ^ 0x452525F2267AL;
            long l10 = l ^ 0x21331AC80939L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.T(objectArray);
        }});
        this.bj.f(new Object[]{bl -> {
            long l = fb ^ 0x1058A1C24F38L;
            long l10 = l ^ 0x2755E4946352L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.U(objectArray);
        }});
        this.bk.f(new Object[]{bl -> {
            long l = fb ^ 0x72071B58D927L;
            long l10 = l ^ 0x76B438DCF252L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.aG(objectArray);
        }});
        this.bm.f(new Object[]{d -> {
            long l = fb ^ 0x4AC02D532C53L;
            long l10 = l ^ 0x357D2A6AB496L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (double)d;
            objectArray[0] = l10;
            sH.Z(objectArray);
        }});
        this.bn.f(new Object[]{d -> {
            long l = fb ^ 0x5430F9CC6D62L;
            long l10 = l ^ 0x16346A5B96C5L;
            long l11 = l10 >>> 32;
            int n = (int)(l10 << 32 >>> 32);
            Object[] objectArray = new Object[3];
            objectArray[2] = n;
            objectArray[1] = (double)d;
            objectArray[0] = l11;
            sH.aa(objectArray);
        }});
        this.bo.f(new Object[]{d -> {
            long l = fb ^ 0x691CDD9FF523L;
            long l10 = l ^ 0x5D14F57041A8L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (double)d;
            sH.ax(objectArray);
        }});
        this.bp.f(new Object[]{d -> {
            long l = fb ^ 0x24D50EEB300CL;
            long l10 = l ^ 0x7D8605016EF3L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (double)d;
            objectArray[0] = l10;
            sH.bR(objectArray);
        }});
        this.bq.f(new Object[]{d -> {
            long l = fb ^ 0x7378CB1AE014L;
            long l10 = l ^ 0x47D0020E47B6L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (double)d;
            objectArray[0] = l10;
            sH.bS(objectArray);
        }});
        this.br.f(new Object[]{d -> {
            long l = fb ^ 0x4571DB1C8382L;
            long l10 = l ^ 0x411B4402581DL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (double)d;
            objectArray[0] = l10;
            sH.bW(objectArray);
        }});
        this.bs.f(new Object[]{d -> {
            long l = fb ^ 0x61647335AE45L;
            long l10 = l ^ 0x4E8CDB207ECCL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (double)d;
            sH.bX(objectArray);
        }});
        this.bt.f(new Object[]{d -> {
            long l = fb ^ 0x29222E17F66EL;
            long l10 = l ^ 0x30CA26A7186AL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (double)d;
            sH.b0(objectArray);
        }});
        this.bu.f(new Object[]{d -> {
            long l = fb ^ 0x2E94CD07C93BL;
            long l10 = l ^ 0x599FF21589FFL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (double)d;
            objectArray[0] = l10;
            sH.b1(objectArray);
        }});
        this.bv.f(new Object[]{f -> {
            long l = fb ^ 0xA9DF4243412L;
            long l10 = l ^ 0x4C14C557464CL;
            Object[] objectArray = new Object[2];
            objectArray[1] = Float.valueOf(f.floatValue());
            objectArray[0] = l10;
            sH.bY(objectArray);
        }});
        this.bw.f(new Object[]{n -> {
            long l = fb ^ 0x5706D423878CL;
            long l10 = l ^ 0x355857F67E0AL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l10;
            sH.al(objectArray);
        }});
        this.bx.f(new Object[]{n -> {
            long l = fb ^ 0x7BF9F6B4C60AL;
            long l10 = l ^ 0x34C98C546B1L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (int)n;
            sH.am(objectArray);
        }});
        this.by.f(new Object[]{n -> {
            long l = fb ^ 0xA1017C3CC09L;
            long l10 = l ^ 0x2DF679E2C821L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (int)n;
            sH.ao(objectArray);
        }});
        this.bz.f(new Object[]{n -> {
            long l = fb ^ 0x45E77B19E4B4L;
            long l10 = l ^ 0x4750568188EBL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l10;
            sH.aq(objectArray);
        }});
        this.bA.f(new Object[]{n -> {
            long l = fb ^ 0x7A76A48ADCFL;
            long l10 = l ^ 0x74AEAA709C8L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l10;
            sH.ar(objectArray);
        }});
        this.bB.f(new Object[]{n -> {
            long l = fb ^ 0x660A0D9ECAADL;
            long l10 = l ^ 0x7D97EA3F67EEL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (int)n;
            sH.as(objectArray);
        }});
        this.bC.f(new Object[]{n -> {
            long l = fb ^ 0x7B0EBB510C7CL;
            long l10 = l ^ 0x2DBAAF9B2846L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l10;
            sH.at(objectArray);
        }});
        this.bD.f(new Object[]{bl -> {
            long l = fb ^ 0x279FC10E34A9L;
            long l10 = l ^ 0x1394E5524423L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.V(objectArray);
        }});
        this.bE.f(new Object[]{n -> {
            long l = fb ^ 0x386816260C52L;
            long l10 = l ^ 0x1E97DE46D17AL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (long)n.intValue();
            sH.ci(objectArray);
        }});
        this.bF.f(new Object[]{n -> {
            long l = fb ^ 0x2C411D266845L;
            long l10 = l ^ 0x4A191167C93FL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (long)n.intValue();
            sH.cj(objectArray);
        }});
        this.bG.f(new Object[]{n -> {
            long l = fb ^ 0x2859242E7F8L;
            long l10 = l ^ 0x2EB9B29DE420L;
            long l11 = l10 >>> 16;
            int n10 = (int)(l10 << 48 >>> 48);
            Object[] objectArray = new Object[3];
            objectArray[2] = (long)n.intValue();
            objectArray[1] = (int)((short)n10);
            objectArray[0] = l11;
            sH.ce(objectArray);
        }});
        this.bH.f(new Object[]{n -> {
            long l = fb ^ 0x2454661D4155L;
            long l10 = l ^ 0x1623D071273AL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (long)n.intValue();
            sH.cf(objectArray);
        }});
        this.bI.f(new Object[]{n -> {
            long l = fb ^ 0x3559936FB2E0L;
            long l10 = l ^ 0x2B75C81FD037L;
            long l11 = l10 >>> 16;
            int n10 = (int)(l10 << 48 >>> 48);
            Object[] objectArray = new Object[3];
            objectArray[2] = (long)n.intValue();
            objectArray[1] = (int)((char)n10);
            objectArray[0] = l11;
            sH.cg(objectArray);
        }});
        this.bJ.f(new Object[]{n -> {
            long l = fb ^ 0x2C7A97E9EE6EL;
            long l10 = l ^ 0x2F292A9D5C04L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (long)n.intValue();
            sH.ch(objectArray);
        }});
        this.bK.f(new Object[]{n -> {
            long l = fb ^ 0xE4F15BAB2E9L;
            long l10 = l ^ 0x30821FAC24D0L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (int)n;
            sH.N(objectArray);
        }});
        this.bL.f(new Object[]{bl -> {
            long l = fb ^ 0x38C25E2D42EL;
            long l10 = l ^ 0x64CC09FE80CEL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.au(objectArray);
        }});
        this.bN.f(new Object[]{bl -> {
            long l = fb ^ 0x2F168C2F52B5L;
            long l10 = l ^ 0x46773192B529L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.an(objectArray);
        }});
        this.bO.f(new Object[]{bl -> {
            long l = fb ^ 0x5F7E3485F124L;
            long l10 = l ^ 0x45726CC7630BL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.ap(objectArray);
        }});
        this.bP.f(new Object[]{bl -> {
            long l = fb ^ 0x14B62EC8840FL;
            long l10 = l ^ 0x44B35BC3D127L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.bf(objectArray);
        }});
        this.bQ.f(new Object[]{bl -> {
            long l = fb ^ 0x342C0DB12E6BL;
            long l10 = l ^ 0x18E071793AAEL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.bg(objectArray);
        }});
        this.bR.f(new Object[]{bl -> {
            long l = fb ^ 0x4F4F1206A99EL;
            long l10 = l ^ 0x7FEF6AE85D79L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.bh(objectArray);
        }});
        this.bS.f(new Object[]{bl -> {
            long l = fb ^ 0x7C8F52EAAA01L;
            long l10 = l ^ 0x6585147E8AF2L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.bi(objectArray);
        }});
        this.bT.f(new Object[]{bl -> {
            long l = fb ^ 0x146116EAE4D0L;
            long l10 = l ^ 0x24CDD3B868A8L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.bj(objectArray);
        }});
        this.bU.f(new Object[]{bl -> {
            long l = fb ^ 0xD01D09BF131L;
            long l10 = l ^ 0x24B9B7106F13L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.bk(objectArray);
        }});
        this.bV.f(new Object[]{bl -> {
            long l = fb ^ 0x1B2D38EC7F98L;
            long l10 = l ^ 0x5BA54155C6BAL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.bl(objectArray);
        }});
        this.bW.f(new Object[]{bl -> {
            long l = fb ^ 0x1CED1147994EL;
            long l10 = l ^ 0x74B29BC76E88L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.bm(objectArray);
        }});
        this.bX.f(new Object[]{bl -> {
            long l = fb ^ 0x7FA7626138B2L;
            long l10 = l ^ 0x1508B2675ECFL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.bn(objectArray);
        }});
        this.bY.f(new Object[]{bl -> {
            long l = fb ^ 0x2DFEA8B8E44DL;
            long l10 = l ^ 0x607E621D5CDEL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.bo(objectArray);
        }});
        this.bZ.f(new Object[]{bl -> {
            long l = fb ^ 0x29A24316CFB3L;
            long l10 = l ^ 0x1AB868A204EL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.bp(objectArray);
        }});
        this.b0.f(new Object[]{n -> {
            long l = fb ^ 0x4051EC4520E6L;
            long l10 = l ^ 0xB213F4B1607L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (int)n;
            sH.bL(objectArray);
        }});
        this.b1.f(new Object[]{n -> {
            long l = fb ^ 0x399706E3AA20L;
            long l10 = l ^ 0x534505212CD2L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l10;
            sH.bM(objectArray);
        }});
        this.b2.f(new Object[]{n -> {
            long l = fb ^ 0x30FC6393EEEAL;
            long l10 = l ^ 0x4FF9742F0568L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l10;
            sH.bN(objectArray);
        }});
        this.b3.f(new Object[]{n -> {
            long l = fb ^ 0x2F13ED7D2784L;
            long l10 = l ^ 0x3EDB55C75251L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (int)n;
            sH.bO(objectArray);
        }});
        this.b4.f(new Object[]{n -> {
            long l = fb ^ 0x437BAD60D1E6L;
            long l10 = l ^ 0x635D0572C6DAL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (int)n;
            sH.bP(objectArray);
        }});
        this.b5.f(new Object[]{n -> {
            long l = fb ^ 0x141460064404L;
            long l10 = l ^ 0x4120E707390FL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l10;
            sH.bQ(objectArray);
        }});
        this.b6.f(new Object[]{d -> {
            long l = fb ^ 0x4D16C996DB39L;
            long l10 = l ^ 0x548E12E23333L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (double)d;
            objectArray[0] = l10;
            sH.ca(objectArray);
        }});
        this.b7.f(new Object[]{d -> {
            long l = fb ^ 0x937D508AEC3L;
            long l10 = l ^ 0x557F26063C1EL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (double)d;
            objectArray[0] = l10;
            sH.cb(objectArray);
        }});
        this.b8.f(new Object[]{n -> {
            long l = fb ^ 0x7C21CBBE4859L;
            long l10 = l ^ 0x9095790E311L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (long)n.intValue();
            sH.cn(objectArray);
        }});
        this.b_.f(new Object[]{bl -> {
            long l = fb ^ 0x2B82953AD351L;
            long l10 = l ^ 0x7D8232035AACL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.a0(objectArray);
        }});
        this.ca.f(new Object[]{bl -> {
            long l = fb ^ 0x4B26273873B0L;
            long l10 = l ^ 0x6CA6C6ABCD46L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.a1(objectArray);
        }});
        this.cb.f(new Object[]{n -> {
            long l = fb ^ 0xD1E01EC4D5BL;
            long l10 = l ^ 0x464377F3D5E6L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (int)n;
            sH.bI(objectArray);
        }});
        this.cc.f(new Object[]{bl -> {
            long l = fb ^ 0x1C47E52EC70EL;
            long l10 = l ^ 0x4765F79BF2F8L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.h(objectArray);
        }});
        this.cd.f(new Object[]{bl -> {
            long l = fb ^ 0xC49B1AF0B39L;
            long l10 = l ^ 0x1C149E1AD350L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.a3(objectArray);
        }});
        this.ce.f(new Object[]{bl -> {
            long l = fb ^ 0x25A0EC81456EL;
            long l10 = l ^ 0x7034ADE926F9L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.a2(objectArray);
        }});
        this.cf.f(new Object[]{bl -> {
            long l = fb ^ 0x555D120395A8L;
            long l10 = l ^ 0x330D57C64CA4L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.a9(objectArray);
        }});
        this.cg.f(new Object[]{bl -> {
            long l = fb ^ 0xF142C941370L;
            long l10 = l ^ 0x150BA517D960L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)this.ch.a(new Object[0]);
            objectArray[0] = l10;
            sH.bx(objectArray);
        }});
        this.ch.f(new Object[]{n -> {
            long l = fb ^ 0x1409FC2ED872L;
            long l10 = l ^ 0xE1675AD1262L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l10;
            sH.bx(objectArray);
        }});
        this.ci.f(new Object[]{n -> {
            long l = fb ^ 0xF483AB8686EL;
            long l10 = l ^ 0x7720C7F36548L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l10;
            sH.bu(objectArray);
        }});
        this.cj.f(new Object[]{n -> {
            long l = fb ^ 0x57896E177847L;
            long l10 = l ^ 0x3C0547B744E0L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (int)n;
            sH.bs(objectArray);
        }});
        this.ck.f(new Object[]{n -> {
            long l = fb ^ 0x646B94450F6AL;
            long l10 = l ^ 0x4C20C1CD324CL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l10;
            sH.bt(objectArray);
        }});
        this.cl.f(new Object[]{n -> {
            long l = fb ^ 0x2DB0492EC454L;
            long l10 = l ^ 0x471338543739L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l10;
            sH.bv(objectArray);
        }});
        this.cm.f(new Object[]{n -> {
            long l = fb ^ 0x70CC319F0D01L;
            long l10 = l ^ 0x32A88C708603L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l10;
            sH.bw(objectArray);
        }});
        this.cn.f(new Object[]{n -> {
            long l = fb ^ 0x476CE67D94A3L;
            long l10 = l ^ 0x1F5A47C27B99L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (long)n.intValue();
            sH.ck(objectArray);
        }});
        this.cp.f(new Object[]{bl -> {
            long l = fb ^ 0x1D3AAAD995EFL;
            long l10 = l ^ 0x733421EDA44CL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.C(objectArray);
        }});
        this.cq.f(new Object[]{bl -> {
            long l = fb ^ 0x430DE96CB870L;
            long l10 = l ^ 0x38F65071823L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.D(objectArray);
        }});
        this.cr.f(new Object[]{bl -> {
            long l = fb ^ 0x23CC40AFC83AL;
            long l10 = l ^ 0x253D457148D3L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.E(objectArray);
        }});
        this.cs.f(new Object[]{bl -> {
            long l = fb ^ 0x390B30C1500CL;
            long l10 = l ^ 0xB6B8FB057ADL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.aL(objectArray);
        }});
        this.ct.f(new Object[]{bl -> {
            long l = fb ^ 0x3521C06DEA8EL;
            long l10 = l ^ 0x4D95E01250EEL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.aM(objectArray);
        }});
        this.cu.f(new Object[]{n -> {
            long l = fb ^ 0x1550FBDC977L;
            long l10 = l ^ 0x1BC64F80067DL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l10;
            sH.bC(objectArray);
        }});
        this.cv.f(new Object[]{n -> {
            long l = fb ^ 0x4C24CCAC3159L;
            long l10 = l ^ 0x600043B04C8BL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (int)n;
            sH.bD(objectArray);
        }});
        this.cw.f(new Object[]{bl -> {
            long l = fb ^ 0x55BA9A6C1415L;
            long l10 = l ^ 0x4E2FBDA3A340L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.aN(objectArray);
        }});
        this.cx.f(new Object[]{bl -> {
            long l = fb ^ 0x2AFDD4D45A84L;
            long l10 = l ^ 0x3541B2624CC2L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.aO(objectArray);
        }});
        this.cy.f(new Object[]{bl -> {
            long l = fb ^ 0x1D772B59606CL;
            long l10 = l ^ 0x496B94348545L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.aP(objectArray);
        }});
        this.cz.f(new Object[]{n -> {
            long l = fb ^ 0x2E9C3B72CA80L;
            long l10 = l ^ 0x1CD5B65783BEL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l10;
            sH.bE(objectArray);
        }});
        Runnable runnable2 = runnable = () -> {
            long l = fb ^ 0x6D04D4AB5A43L;
            long l10 = l ^ 0x523FD2A7FF83L;
            Object[] objectArray = new Object[4];
            objectArray[3] = (int)this.cC.a(new Object[0]);
            objectArray[2] = l10;
            objectArray[1] = (int)this.cB.a(new Object[0]);
            objectArray[0] = (int)this.cA.a(new Object[0]);
            sH.cA(objectArray);
        };
        this.cA.f(new Object[]{n -> runnable2.run()});
        Runnable runnable3 = runnable;
        this.cB.f(new Object[]{n -> runnable3.run()});
        Runnable runnable4 = runnable;
        this.cC.f(new Object[]{n -> runnable4.run()});
        this.cD.f(new Object[]{bl -> {
            long l = fb ^ 0x2E90795578B2L;
            long l10 = l ^ 0x7BE7F946B027L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.aQ(objectArray);
        }});
        this.cE.f(new Object[]{bl -> {
            long l = fb ^ 0x6337AD0E1D7DL;
            long l10 = l ^ 0x6EE3FB483357L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.aR(objectArray);
        }});
        this.cF.f(new Object[]{bl -> {
            long l = fb ^ 0x672F69675250L;
            long l10 = l ^ 0x3D5E557DF8ECL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.aS(objectArray);
        }});
        this.cG.f(new Object[]{bl -> {
            long l = fb ^ 0x68EBA0485F90L;
            long l10 = l ^ 0x4109A1178FFL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.aT(objectArray);
        }});
        this.cH.f(new Object[]{n -> {
            long l = fb ^ 0x716EF623DF77L;
            long l10 = l ^ 0x97CBD359DEEL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (int)n;
            sH.bF(objectArray);
        }});
        this.cI.f(new Object[]{d -> {
            long l = fb ^ 0x27A35E91ADF7L;
            long l10 = l ^ 0x629649CC7538L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (double)d;
            objectArray[0] = l10;
            sH.b2(objectArray);
        }});
        this.cJ.f(new Object[]{d -> {
            long l = fb ^ 0x1185BCDE0AA9L;
            long l10 = l ^ 0x3F3716D1EB61L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (double)d;
            objectArray[0] = l10;
            sH.b3(objectArray);
        }});
        this.cK.f(new Object[]{bl -> {
            long l = fb ^ 0x253371A65D82L;
            long l10 = l ^ 0x2243B26886B3L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.aU(objectArray);
        }});
        this.cL.f(new Object[]{bl -> {
            long l = fb ^ 0x2A3122F3F2D5L;
            long l10 = l ^ 0x739F90DEEA41L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.aV(objectArray);
        }});
        this.cM.f(new Object[]{bl -> {
            long l = fb ^ 0x7AFBA1C0BDFAL;
            long l10 = l ^ 0x1B2B5E49F78BL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.aW(objectArray);
        }});
        this.cN.f(new Object[]{rotation -> {
            long l = fb ^ 0x2AC839C87B31L;
            long l10 = l ^ 0x59EEF5E73D0AL;
            Object[] objectArray = new Object[2];
            objectArray[1] = rotation;
            objectArray[0] = l10;
            sH.cc(objectArray);
        }});
        this.cO.f(new Object[]{mirror -> {
            long l = fb ^ 0x75655CC0C2F2L;
            long l10 = l ^ 0x3986389CF5A8L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = mirror;
            sH.cd(objectArray);
        }});
        this.cP.f(new Object[]{n -> {
            long l = fb ^ 0x3C83020DA993L;
            long l10 = l ^ 0x448107DF8839L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l10;
            sH.bG(objectArray);
        }});
        this.cR.f(new Object[]{bl -> {
            long l = fb ^ 0x743B6D78C3CAL;
            long l10 = l ^ 0x52D6A36BCD13L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.av(objectArray);
        }});
        this.cS.f(new Object[]{f -> {
            long l = fb ^ 0x1FB174849F2EL;
            long l10 = l ^ 0x7135EAF20D58L;
            Object[] objectArray = new Object[2];
            objectArray[1] = Float.valueOf(f.floatValue());
            objectArray[0] = l10;
            sH.b_(objectArray);
        }});
        this.cT.f(new Object[]{bl -> {
            long l = fb ^ 0x1C2231316F0BL;
            long l10 = l ^ 0x4C0CD582ECAL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.ab(objectArray);
        }});
        this.cU.f(new Object[]{bl -> {
            long l = fb ^ 0x42617FAAA91CL;
            long l10 = l ^ 0x69CB9F4EF337L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.ac(objectArray);
        }});
        this.cV.f(new Object[]{bl -> {
            long l = fb ^ 0x53B91BBA536BL;
            long l10 = l ^ 0x21EE4C5FAC5FL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.ad(objectArray);
        }});
        this.cW.f(new Object[]{bl -> {
            long l = fb ^ 0x365282F72C71L;
            long l10 = l ^ 0x83C3C4A0C1FL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.ae(objectArray);
        }});
        this.cX.f(new Object[]{bl -> {
            long l = fb ^ 0x7127E2F84F3L;
            long l10 = l ^ 0x4A088A02AAE3L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.af(objectArray);
        }});
        this.cY.f(new Object[]{bl -> {
            long l = fb ^ 0xD1D3DDA9E26L;
            long l10 = l ^ 0x5719EC5661D4L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.ag(objectArray);
        }});
        this.cZ.f(new Object[]{bl -> {
            long l = fb ^ 0x60A5E837DAAAL;
            long l10 = l ^ 0x18D160187006L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.ah(objectArray);
        }});
        this.c0.f(new Object[]{bl -> {
            long l = fb ^ 0x6588C0E06FBL;
            long l10 = l ^ 0x10D6B0221620L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.ai(objectArray);
        }});
        this.c1.f(new Object[]{bl -> {
            long l = fb ^ 0x61452DCBCC40L;
            long l10 = l ^ 0x2616DEAA7E98L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.aj(objectArray);
        }});
        this.c2.f(new Object[]{bl -> {
            long l = fb ^ 0x5B6BADB19E6AL;
            long l10 = l ^ 0x4F7BD41B39EFL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l10;
            sH.ak(objectArray);
        }});
        this.c3.f(new Object[]{bl -> {
            long l = fb ^ 0x254303DAF452L;
            long l10 = l ^ 0x6271D94646D7L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.a6(objectArray);
        }});
        this.c4.f(new Object[]{bl -> {
            long l = fb ^ 0x7396283D861L;
            long l10 = l ^ 0x7FCD72688563L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.a7(objectArray);
        }});
        this.c5.f(new Object[]{bl -> {
            long l = fb ^ 0x3D2E84636069L;
            long l10 = l ^ 0x48B6FE5C1F72L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = (boolean)bl;
            sH.a8(objectArray);
        }});
        this.c6.f(new Object[]{f -> {
            long l = fb ^ 0x65A2F72FD7C1L;
            long l10 = l ^ 0x7E284C14FE75L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = Float.valueOf(f.floatValue());
            sH.b6(objectArray);
        }});
        this.c7.f(new Object[]{f -> {
            long l = fb ^ 0x5B244726714BL;
            long l10 = l ^ 0x5E39E2FA9718L;
            long l11 = l10 >>> 16;
            int n = (int)(l10 << 48 >>> 48);
            Object[] objectArray = new Object[3];
            objectArray[2] = (int)((char)n);
            objectArray[1] = l11;
            objectArray[0] = Float.valueOf(f.floatValue());
            sH.b7(objectArray);
        }});
        this.c8.f(new Object[]{f -> {
            long l = fb ^ 0x454179C4ED1FL;
            long l10 = l ^ 0x63D0FDBBC7EBL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = Float.valueOf(f.floatValue());
            sH.b8(objectArray);
        }});
        this.c9.f(new Object[]{f -> {
            long l = fb ^ 0x2E8CAE55A1A9L;
            long l10 = l ^ 0x2BF9E227F656L;
            Object[] objectArray = new Object[2];
            objectArray[1] = Float.valueOf(f.floatValue());
            objectArray[0] = l10;
            sH.b9(objectArray);
        }});
        this.da.f(new Object[]{qv_2 -> {
            long l = fb ^ 0xFB7AB0A2768L;
            long l10 = l ^ 0x1E3E4EB2FBA8L;
            Object[] objectArray = new Object[2];
            objectArray[1] = qv_2;
            objectArray[0] = l10;
            sH.co(objectArray);
        }});
        this.db.f(new Object[]{qv_2 -> {
            long l = fb ^ 0x6AC12C717FC1L;
            long l10 = l ^ 0x19F302A70E81L;
            Object[] objectArray = new Object[2];
            objectArray[1] = qv_2;
            objectArray[0] = l10;
            sH.cp(objectArray);
        }});
        this.dc.f(new Object[]{qv_2 -> {
            long l = fb ^ 0x250779B2E7B1L;
            long l10 = l ^ 0x6FEE227E2DB7L;
            int n = (int)(l10 >>> 48);
            int n10 = (int)(l10 << 16 >>> 32);
            int n11 = (int)(l10 << 48 >>> 48);
            Object[] objectArray = new Object[4];
            objectArray[3] = n11;
            objectArray[2] = n10;
            objectArray[1] = (int)((char)n);
            objectArray[0] = qv_2;
            sH.cq(objectArray);
        }});
        this.dd.f(new Object[]{qv_2 -> {
            long l = fb ^ 0x78481C71C52BL;
            long l10 = l ^ 0x187D08384405L;
            Object[] objectArray = new Object[2];
            objectArray[1] = qv_2;
            objectArray[0] = l10;
            sH.cr(objectArray);
        }});
        this.de.f(new Object[]{qv_2 -> {
            long l = fb ^ 0x56DD4A32B44DL;
            long l10 = l ^ 0x72E19C43D932L;
            Object[] objectArray = new Object[2];
            objectArray[1] = qv_2;
            objectArray[0] = l10;
            sH.cs(objectArray);
        }});
        this.df.f(new Object[]{qv_2 -> {
            long l = fb ^ 0x51BCEBBC1B63L;
            long l10 = l ^ 0x57E9456A36F0L;
            Object[] objectArray = new Object[2];
            objectArray[1] = qv_2;
            objectArray[0] = l10;
            sH.ct(objectArray);
        }});
        this.dg.f(new Object[]{qv_2 -> {
            long l = fb ^ 0x2F8FC88AAAF3L;
            long l10 = l ^ 0x263C24FFDE6L;
            Object[] objectArray = new Object[2];
            objectArray[1] = qv_2;
            objectArray[0] = l10;
            sH.cu(objectArray);
        }});
        this.dh.f(new Object[]{qv_2 -> {
            long l = fb ^ 0x442BF829623EL;
            long l10 = l ^ 0x456E63648444L;
            Object[] objectArray = new Object[2];
            objectArray[1] = qv_2;
            objectArray[0] = l10;
            sH.cv(objectArray);
        }});
        this.di.f(new Object[]{qv_2 -> {
            long l = fb ^ 0x23EBF6B20FA4L;
            long l10 = l ^ 0x32C4A1133A46L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = qv_2;
            sH.cw(objectArray);
        }});
        this.dj.f(new Object[]{qv_2 -> {
            long l = fb ^ 0x746019C7AF6L;
            long l10 = l ^ 0x2843D161CBD1L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = qv_2;
            sH.cx(objectArray);
        }});
        this.dk.f(new Object[]{qv_2 -> {
            long l = fb ^ 0x3E6E676DF70AL;
            long l10 = l ^ 0x517A70498A94L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = qv_2;
            sH.cy(objectArray);
        }});
        this.dl.f(new Object[]{qv_2 -> {
            long l = fb ^ 0x328EA17BEE4AL;
            long l10 = l ^ 0x3000AC1EC711L;
            Object[] objectArray = new Object[2];
            objectArray[1] = qv_2;
            objectArray[0] = l10;
            sH.cz(objectArray);
        }});
    }

    @Override
    public boolean n(Object[] objectArray) {
        ((Boolean)objectArray[0]).booleanValue();
        ((Long)objectArray[1]).longValue();
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(gT gT2) {
        long l;
        long l10;
        int n;
        int n10;
        int n11;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        long l16;
        long l17;
        long l18;
        long l19;
        block5: {
            long l20;
            long l21 = l20 = fb ^ 0x6F5A459D07F7L;
            l19 = l21 ^ 0x1C686B4B76B7L;
            l18 = l21 ^ 0xF6F51D486D9L;
            l17 = l21 ^ 0x4B6693EC6A88L;
            l16 = l21 ^ 0x6E1FDED0E18DL;
            l15 = l21 ^ 0x7ED3A025DB37L;
            l14 = l21 ^ 0x42B64F5850E2L;
            l13 = l21 ^ 0x6DD448F82EACL;
            l12 = l21 ^ 0x690FEB4B2A64L;
            l11 = l21 ^ 0x405F9560B6D0L;
            long l22 = l21 ^ 0x25B31E51CDF1L;
            n11 = (int)(l22 >>> 48);
            n10 = (int)(l22 << 16 >>> 32);
            n = (int)(l22 << 48 >>> 48);
            l10 = l21 ^ 0x7E75123C3215L;
            l = l21 ^ 0x4E52B97A69L;
            boolean bl = t__.b();
            try {
                if (bl) return;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (sH.a()) break block5;
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = this.da.a(new Object[0]);
        objectArray[0] = l15;
        sH.co(objectArray);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = this.db.a(new Object[0]);
        objectArray2[0] = l19;
        sH.cp(objectArray2);
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = n;
        objectArray3[2] = n10;
        objectArray3[1] = (int)((char)n11);
        objectArray3[0] = this.dc.a(new Object[0]);
        sH.cq(objectArray3);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = this.dd.a(new Object[0]);
        objectArray4[0] = l18;
        sH.cr(objectArray4);
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = this.de.a(new Object[0]);
        objectArray5[0] = l17;
        sH.cs(objectArray5);
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = this.df.a(new Object[0]);
        objectArray6[0] = l12;
        sH.ct(objectArray6);
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = this.dg.a(new Object[0]);
        objectArray7[0] = l14;
        sH.cu(objectArray7);
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = this.dh.a(new Object[0]);
        objectArray8[0] = l16;
        sH.cv(objectArray8);
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = l10;
        objectArray9[0] = this.di.a(new Object[0]);
        sH.cw(objectArray9);
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = l11;
        objectArray10[0] = this.dj.a(new Object[0]);
        sH.cx(objectArray10);
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = l;
        objectArray11[0] = this.dk.a(new Object[0]);
        sH.cy(objectArray11);
        Object[] objectArray12 = new Object[2];
        objectArray12[1] = this.dl.a(new Object[0]);
        objectArray12[0] = l13;
        sH.cz(objectArray12);
    }

    static {
        fb = 132708087003935L;
        lb = new HashMap(13);
        x = new k2();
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

