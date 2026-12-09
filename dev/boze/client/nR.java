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
import dev.boze.client.StringDecryptor;
import dev.boze.client.d__;
import dev.boze.client.di_;
import dev.boze.client.dl_;
import dev.boze.client.dm_;
import dev.boze.client.dn_;
import dev.boze.client.dw_;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.gH;
import dev.boze.client.gS;
import dev.boze.client.hb_;
import dev.boze.client.lR;
import dev.boze.client.la_;
import dev.boze.client.lc_;
import dev.boze.client.nI;
import dev.boze.client.nJ;
import dev.boze.client.p4;
import dev.boze.client.q3;
import dev.boze.client.q6;
import dev.boze.client.qM;
import dev.boze.client.qe_;
import dev.boze.client.qf_;
import dev.boze.client.qj_;
import dev.boze.client.qs_;
import dev.boze.client.qt_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.r1;
import dev.boze.client.rE;
import dev.boze.client.rP;
import dev.boze.client.rt_;
import dev.boze.client.s9;
import dev.boze.client.s_;
import dev.boze.client.t7;
import dev.boze.client.tP;
import dev.boze.client.tV;
import dev.boze.client.t_;
import dev.boze.client.td_;
import dev.boze.client.uW;
import dev.boze.client.v8;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMaps;
import java.lang.invoke.CallSite;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.StreamSupport;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.TextColor;
import net.minecraft.util.StringUtil;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.npc.villager.VillagerData;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.ReadOnlyScoreInfo;
import net.minecraft.world.scores.ScoreHolder;
import net.minecraft.world.scores.Scoreboard;
import org.joml.Vector3d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class nR
extends Module {
    public static final nR x;
    private static final qj_ y;
    public static boolean z;
    public final p4 A;
    private final BooleanOption B;
    private final BooleanOption C;
    private final IntOption D;
    private final DoubleOption E;
    private final BooleanOption F;
    private final DoubleOption G;
    private final rP H;
    private final rt_ I;
    private final rt_ J;
    private final rt_ K;
    private final BooleanOption L;
    private final rt_ M;
    private final BooleanOption N;
    private final rt_ O;
    private final BooleanOption P;
    private final rt_ Q;
    private final rt_ R;
    private final BooleanOption S;
    private final rt_ T;
    private final BooleanOption U;
    private final BooleanOption V;
    private final rt_ W;
    private final BooleanOption X;
    private final rt_ Y;
    private final rt_ Z;
    private final rt_ aa;
    private final BooleanOption ab;
    private final IntOption ac;
    private final IntOption ad;
    private final BooleanOption ae;
    private final IntOption af;
    private final ModeOption ag;
    private final BooleanOption ah;
    private final BooleanOption ai;
    private final DoubleOption aj;
    private final rt_ ak;
    private final BooleanOption al;
    private final rt_ am;
    private final IntOption an;
    private final IntOption ao;
    private final BooleanOption ap;
    public final rt_ aq;
    public final IntOption ar;
    public final ModeOption as;
    public final FloatOption at;
    public final IntOption au;
    public final FloatOption av;
    private final IntOption aw;
    private final ModeOption ax;
    private final FloatOption ay;
    private final BooleanOption az;
    private final DoubleOption aA;
    private final rt_ aB;
    private final rt_ aC;
    private final BooleanOption aD;
    private final BooleanOption aE;
    private final ModeOption aF;
    private final BooleanOption aG;
    private final FloatOption aH;
    private final rE aI;
    private final rE aJ;
    private final IntOption aK;
    private final DoubleOption aL;
    private final DoubleOption aM;
    private final rt_ aN;
    private final rt_ aO;
    private Player[] aP;
    private ItemEntity[] aQ;
    private AbstractVillager[] aR;
    private final Vector3d aS;
    private final double[] aT;
    private static final long bb;
    private static final Map fb;

    private nR() {
        long l;
        long l10 = l = bb ^ 0x4677257E4889L;
        long l11 = l10 ^ 0x453BA329A3BEL;
        long l12 = l10 ^ 0x3566C1C933B9L;
        long l13 = l10 ^ 0x1C07878DF4F9L;
        long l14 = l10 ^ 0x781EB4E3B245L;
        long l15 = l10 ^ 0x1C8DD3670046L;
        long l16 = l10 ^ 0x5CCD37A077DAL;
        long l17 = l10 ^ 0x397F735980AL;
        long l18 = l10 ^ 0x6CF38A84BAC6L;
        long l19 = l10 ^ 0x2F876E073FAAL;
        long l20 = l10 ^ 0x55CBDBA2E30CL;
        long l21 = l10 ^ 0x2870BCB3C31CL;
        long l22 = l10 ^ 0x5E42A5BE2FE9L;
        long l23 = l10 ^ 0x75707D402EE4L;
        int n = (int)(l23 >>> 32);
        int n10 = (int)(l23 << 32 >>> 48);
        int n11 = (int)(l23 << 48 >>> 48);
        super("Nametags", "Shows custom Nametags instead of the Vanilla ones", ModuleCategory.Render, l22);
        this.A = new p4();
        this.B = new BooleanOption("Self", true, "Show your own Nametag\nWorks in F5/Freecam/FreeLook\n");
        this.C = new BooleanOption("Invisibles", true, "Show Nametags for invisible players");
        this.D = new IntOption("Range", 500, 10, 1000, 10, "Range to show Nametags within");
        this.E = new DoubleOption("YOffset", 0.5, 0.0, 2.0, 0.1, "Y Offset between player eyes and Nametag");
        this.F = new BooleanOption("Shadow", false, "Text shadow");
        this.G = new DoubleOption("NameScale", 1.0, 0.5, 3.0, 0.05, "Scale of name line text");
        this.H = new rP("Name", "Name colors (neutral/friend/target)");
        this.I = new rt_(l16, "NeutralName", qx_.a, "Neutral name color", (Option)this.H);
        this.J = new rt_(l16, "FriendName", qx_.a, "Friend name color", (Option)this.H);
        this.K = new rt_(l16, "TargetName", qx_.a, "Target name color", (Option)this.H);
        this.L = new BooleanOption("ShowBurrowed", false, l13, "Show burrowed player in another color", (Option)this.H);
        this.M = new rt_(l11, "BurrowedColor", qx_.f, "Burrowed player color", this.L::a, this.H);
        this.N = new BooleanOption("Gamemode", true, "Show player's gamemode in name line");
        this.O = new rt_(l16, "GamemodeColor", qx_.a, "Gamemode segment color", (Option)this.N);
        this.P = new BooleanOption("Ping", true, "Show player's ping in name line");
        this.Q = new rt_(l16, "PingColor", qx_.g, "Ping color for <= 150 ms", (Option)this.P);
        this.R = new rt_(l16, "PingHighColor", qx_.f, "Ping color for > 150 ms", (Option)this.P);
        this.S = new BooleanOption("Pops", true, "Show player's totem pops in name line");
        this.T = new rt_("PopsColor", qx_.a, "Pops segment color");
        this.U = new BooleanOption("Distance", false, "Show player's distance in name line");
        this.V = new BooleanOption("Suffix", true, l13, "Append 'm' suffix to the distance value", (Option)this.U);
        this.W = new rt_(l16, "Color", qx_.a, "Distance segment color", (Option)this.U);
        this.X = new BooleanOption("Health", true, "Show player's health in name line");
        this.Y = new rt_(l16, "HealthLow", qx_.f, "Low HP color", (Option)this.X);
        this.Z = new rt_(l16, "HealthMid", qx_.e, "Mid HP color", (Option)this.X);
        this.aa = new rt_(l16, "HealthHigh", qx_.g, "High HP color", (Option)this.X);
        this.ab = new BooleanOption("DisplayItems", true, "Show player items below nametag");
        this.ac = new IntOption(n, (short)n10, "ItemPadding", 4, (char)n11, 0, 20, 1, "Padding between nametag and items above", this.ab);
        this.ad = new IntOption(n, (short)n10, "ItemTextPadding", 0, (char)n11, 0, 20, 1, "Padding between items and text above", this.ab);
        this.ae = new BooleanOption("IgnoreEmpty", true, l13, "Don't show empty item slots", (Option)this.ab);
        this.af = new IntOption(n, (short)n10, "ItemSpacing", 2, (char)n11, 0, 10, 1, "Spacing between items", this.ab);
        this.ag = new ModeOption("Durability", dl_.Overlay, "Show item durability\n - Off: Don't show\n - Overlay: Show Vanilla overlay\n - Text: Show percentage text\n - Both: Show overlay and text\n - Hybrid: Show Vanilla count and text\n", l18, (Option)this.ab);
        this.ah = new BooleanOption("OnlyDura", false, l13, "Only show durability bar/text, hide item icons and enchants", (Option)this.ab);
        this.ai = new BooleanOption("DisplayEnchants", true, l13, "Show enchantments on items", (Option)this.ab);
        this.aj = new DoubleOption("EnchantTextScale", 1.0, 0.1, 2.0, 0.1, "Scale of enchantment text", this.ai::a, this.ab, l19);
        this.ak = new rt_(l11, "EnchantColor", qx_.a, "Enchantment text color", this.ai::a, this.ab);
        this.al = new BooleanOption("Background", true, "Draw background behind Nametags");
        this.am = new rt_(l16, "Color", qx_.P, "Background color", (Option)this.al);
        this.an = new IntOption(n, (short)n10, "Padding", 1, (char)n11, 0, 10, 1, "Background padding", this.al);
        this.ao = new IntOption(n, (short)n10, "Roundness", 0, (char)n11, 0, 10, 1, "Background roundness", this.al);
        this.ap = new BooleanOption("Outline", true, "Outline", this.al::a);
        this.aq = new rt_(l11, "Color", qx_.j, "Outline color", this.al::a, this.ap);
        this.ar = new IntOption("Radius", 1, 0, 15, 1, "Outline radius", this.al::a, this.ap, l17);
        this.as = new ModeOption(l14, "Quality", dn_.Low, "Outline quality\nLow works fine for nametags rectangles\nSince it's just rectangles\n", () -> {
            long l = bb ^ 0x210CD4021581L;
            int n = di_.b();
            int n10 = this.al.a().booleanValue();
            if (n == 0) {
                try {
                    if (n10 == 0) return 0 != 0;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                n10 = this.ar.a(new Object[0]);
            }
            if (n != 0) return n10 != 0;
            try {
                if (n10 <= 3) return 0 != 0;
                return 1 != 0;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
        }, this.ap);
        this.at = new FloatOption("Glow", 0.0f, 0.0f, 0.5f, 0.01f, "Glow intensity\nSet to 0 to disable glow\n", this.al::a, l12, this.ap);
        this.au = new IntOption("Bloom", 0, 0, 5, 1, "Bloom passes\nSet to 0 to disable bloom\n", this.al::a, this.ap, l17);
        this.av = new FloatOption("Spread", 1.0f, 1.0f, 5.0f, 0.01f, "Spread of bloom", () -> {
            long l = bb ^ 0x50BB77F8E7ACL;
            int n = di_.c();
            int n10 = this.al.a().booleanValue();
            if (n != 0) {
                try {
                    if (n10 == 0) return 0 != 0;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                n10 = this.au.a(new Object[0]);
            }
            if (n == 0) return n10 != 0;
            if (n10 <= 0) return 0 != 0;
            return 1 != 0;
        }, l12, this.ap);
        this.aw = new IntOption("TextBloom", 0, 0, 6, 1, "Text bloom blur passes (0 = disabled)");
        this.ax = new ModeOption(l14, "Original", di_.Keep, "How to handle original text with bloom\n - Off: Only bloom, no original\n - Keep: Original text + glow only outside text\n - Add: Original text + glow everywhere (brighter)\n", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x4DA17F43C54FL;
                    int n = di_.c();
                    bl = this.aw.a(new Object[0]).intValue();
                    if (n == 0) break block2;
                    if (bl <= false) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.aw);
        this.ay = new FloatOption("Opacity", 1.0f, 0.0f, 2.0f, 0.05f, "Bloom opacity/intensity scale", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x3A09B3D19075L;
                    int n = di_.b();
                    bl = this.aw.a(new Object[0]).intValue();
                    if (n != 0) break block2;
                    if (bl <= false) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, l12, this.aw);
        this.az = new BooleanOption("Items", false, "Show nametags on dropped items");
        this.aA = new DoubleOption("ItemScale", 0.75, 0.1, 2.0, 0.05, "Text scale for item nametags", l15, this.az);
        this.aB = new rt_(l16, "Name", qx_.a, "Item name color", (Option)this.az);
        this.aC = new rt_(l16, "Count", qx_.a, "Item count color", (Option)this.az);
        this.aD = new BooleanOption("Villagers", false, "Show villager nametags with their trades\nTrades are cached whenever a trade GUI is opened\n");
        this.aE = new BooleanOption("AutoOpen", false, l13, "Silently query villagers in interact range for their trades\nThe trade GUI only opens when you actually right click\n", (Option)this.aD);
        this.aF = new ModeOption(l14, "Mode", d__.Grim, "Interaction mode for AutoOpen\n - NCP: Rotates/interacts on the NCP pass (cc, 6b6t, etc.)\n - Grim: Rotates/interacts on the Grim pass (2b2t, grim cc, etc.)\n - Ghost: Ghost rotations + use key presses only, no injected packets\n", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x7A50CBF72031L;
                    long l10 = l ^ 0x4F7206E1609CL;
                    int n = di_.b();
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    bl = lc_.x.b(objectArray);
                    if (n != 0) break block2;
                    if (bl) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.aE);
        this.aG = new BooleanOption("Rotate", true, "Rotate towards villagers when silently fetching their trades", l21, () -> {
            Object object;
            block2: {
                block3: {
                    long l = bb ^ 0x2FA96BA9EACEL;
                    int n = di_.b();
                    object = StringDecryptor.a("\u00fd", (Object)this, (long)5289721016980838305L, (long)l);
                    if (n != 0) break block2;
                    if (object != false) break block3;
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        }, this.aE);
        this.aH = new FloatOption("AimSpeed", 0.3f, 0.1f, 1.0f, 0.05f, "Ghost aim speed", this::a, l12, this.aE);
        this.aI = new rE("ClickDelay", new int[]{150, 400}, 0, 2000, 10, l20, "Reaction time (ms) between the crosshair landing on a villager and pressing use", this::a, (Option)this.aE);
        this.aJ = new rE("CloseDelay", new int[]{600, 1500}, 0, 5000, 10, l20, "Reaction time (ms) the trade menu stays open (reading trades) before it is closed", this::a, (Option)this.aE);
        this.aK = new IntOption(n, (short)n10, "Range", 30, (char)n11, 5, 100, 5, "Range to show villager nametags within", this.aD);
        this.aL = new DoubleOption("Scale", 1.0, 0.3, 2.0, 0.05, "Scale of villager nametags", l15, this.aD);
        this.aM = new DoubleOption("ItemScale", 1.5, 0.5, 3.0, 0.05, "Scale of trade item icons relative to the text", l15, this.aD);
        this.aN = new rt_(l16, "Header", qx_.a, "Profession and level text color", (Option)this.aD);
        this.aO = new rt_(l16, "Label", qx_.a, "Enchanted book label color", (Option)this.aD);
        this.aP = null;
        this.aQ = null;
        this.aR = null;
        this.aS = new Vector3d();
        this.aT = new double[6];
        this.am.o = true;
        this.aq.o = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block24: {
            Vec3 vec3;
            long l;
            block25: {
                block23: {
                    long l10;
                    block22: {
                        block21: {
                            l10 = (Long)objectArray[0];
                            long l11 = l10 = bb ^ l10;
                            long l12 = l11 ^ 0x601DE1CCEC63L;
                            l = l11 ^ 0x601896442C02L;
                            CallSite callSite = StringDecryptor.a("r", (long)2794325458531790172L, (long)l10);
                            try {
                                if (StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)2802603967604723577L, (long)l10) == false) break block21;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l12;
                            if (r1.a(objectArray2)) break block22;
                        }
                        this.aP = null;
                        return;
                    }
                    Vec3 vec32 = vec3 = nR.l.gameRenderer.mainCamera().position();
                    nR nR2 = this;
                    Vec3 vec33 = vec3;
                    this.aP = (Player[])nR.l.level.players().stream().filter(abstractClientPlayer -> {
                        boolean bl;
                        block2: {
                            block3: {
                                long l = bb ^ 0x6EE304699DCEL;
                                long l10 = l ^ 0x2469FF62B99DL;
                                int n = di_.c();
                                Object[] objectArray = new Object[2];
                                objectArray[1] = l10;
                                objectArray[0] = abstractClientPlayer;
                                bl = lR.a(objectArray);
                                if (n == 0) break block2;
                                if (bl) break block3;
                                bl = true;
                                break block2;
                            }
                            bl = false;
                        }
                        return bl;
                    }).filter(abstractClientPlayer -> {
                        long l = bb ^ 0x71FBD43B8083L;
                        int n = di_.c();
                        boolean bl = this.C.a();
                        if (n == 0) return bl;
                        try {
                            if (bl) return true;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        boolean bl2 = abstractClientPlayer.isInvisible();
                        if (!bl2) return true;
                        return false;
                    }).filter(abstractClientPlayer -> {
                        double d;
                        block2: {
                            block3: {
                                long l = bb ^ 0x6F2CA3814B97L;
                                int n = di_.b();
                                double d9 = vec32.distanceTo(abstractClientPlayer.getEyePosition()) - (double)this.D.a(new Object[0]).intValue();
                                d = d9 == 0.0 ? 0 : (d9 < 0.0 ? -1 : 1);
                                if (n != 0) break block2;
                                if (d > 0) break block3;
                                d = 1.0;
                                break block2;
                            }
                            d = 0.0;
                        }
                        return (boolean)d;
                    }).filter(abstractClientPlayer -> {
                        long l = bb ^ 0x2480E3C63C0AL;
                        int n = di_.c();
                        if (abstractClientPlayer != nR.l.player) {
                            return true;
                        }
                        boolean bl = this.B.a();
                        if (n != 0) {
                            try {
                                if (!bl) {
                                    return false;
                                }
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            bl = nR.l.options.getCameraType().isFirstPerson();
                        }
                        if (n != 0) {
                            try {
                                if (!bl) {
                                    return true;
                                }
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            bl = nJ.x.m(new Object[0]);
                        }
                        if (n == 0) return bl;
                        try {
                            if (bl) return true;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        boolean bl2 = nI.x.m(new Object[0]);
                        if (bl2) return true;
                        return false;
                    }).sorted(Comparator.comparing(player -> player.distanceToSqr(vec33)).reversed()).toArray(Player[]::new);
                    try {
                        if (!this.az.a().booleanValue()) break block23;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Vec3 vec34 = vec3;
                    nR nR3 = this;
                    Vec3 vec35 = vec3;
                    this.aQ = (ItemEntity[])StreamSupport.stream(nR.l.level.entitiesForRendering().spliterator(), false).filter(entity -> entity instanceof ItemEntity).map(entity -> (ItemEntity)entity).filter(itemEntity -> {
                        double d;
                        block2: {
                            block3: {
                                long l = bb ^ 0x581DAC6BFA4AL;
                                int n = di_.c();
                                double d9 = vec34.distanceTo(itemEntity.position()) - (double)this.D.a(new Object[0]).intValue();
                                d = d9 == 0.0 ? 0 : (d9 < 0.0 ? -1 : 1);
                                if (n == 0) break block2;
                                if (d > 0) break block3;
                                d = 1.0;
                                break block2;
                            }
                            d = 0.0;
                        }
                        return (boolean)d;
                    }).sorted(Comparator.comparing(itemEntity -> itemEntity.distanceToSqr(vec35)).reversed()).toArray(ItemEntity[]::new);
                    if (l10 >= 0L) {
                        // empty if block
                    }
                    break block25;
                }
                this.aQ = null;
            }
            try {
                if (!this.aD.a().booleanValue()) break block24;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Vec3 vec36 = vec3;
            nR nR4 = this;
            Vec3 vec37 = vec3;
            this.aR = (AbstractVillager[])StreamSupport.stream(nR.l.level.entitiesForRendering().spliterator(), false).filter(entity -> entity instanceof AbstractVillager).map(entity -> (AbstractVillager)entity).filter(abstractVillager -> {
                double d;
                block2: {
                    block3: {
                        long l = bb ^ 0x8931B3735C7L;
                        int n = di_.c();
                        double d9 = vec36.distanceTo(abstractVillager.getEyePosition()) - (double)this.aK.a(new Object[0]).intValue();
                        d = d9 == 0.0 ? 0 : (d9 < 0.0 ? -1 : 1);
                        if (n == 0) break block2;
                        if (d > 0) break block3;
                        d = 1.0;
                        break block2;
                    }
                    d = 0.0;
                }
                return (boolean)d;
            }).sorted(Comparator.comparing(abstractVillager -> abstractVillager.distanceToSqr(vec37)).reversed()).toArray(AbstractVillager[]::new);
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l;
            td_.c(objectArray3);
            return;
        }
        this.aR = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a() {
        long l = bb ^ 0x47C39A443692L;
        long l10 = l ^ 0x72E15752763FL;
        int n = di_.c();
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        boolean bl = lc_.x.b(objectArray);
        if (n == 0) return bl;
        try {
            if (bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (this.aF.a() != d__.Ghost) return false;
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RotationEvent rotationEvent) {
        long l = bb ^ 0x538D73A1ECF8L;
        long l10 = l ^ 0x74691777613EL;
        int n = di_.c();
        Object object = this.aD.a();
        if (n != 0) {
            try {
                if (!object) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            object = this.aE.a();
        }
        if (n != 0) {
            try {
                if (!object) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            object = StringDecryptor.a("\u00fd", (Object)this, (long)5719185706526937495L, (long)l);
        }
        if (object) return;
        Object[] objectArray = new Object[4];
        objectArray[3] = l10;
        objectArray[2] = (boolean)this.aG.a();
        objectArray[1] = ((d__)this.aF.a()).interactMode;
        objectArray[0] = rotationEvent;
        td_.d(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=45)
    public void a(hb_ hb_2) {
        long l = bb ^ 0x2EF4BD5A84B1L;
        long l10 = l ^ 0x40A02E71C47DL;
        int n = di_.c();
        Object object = this.aD.a();
        if (n != 0) {
            try {
                if (!object) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            object = this.aE.a();
        }
        if (n != 0) {
            try {
                if (!object) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            object = StringDecryptor.a("\u00fd", (Object)this, (long)2816962400928725470L, (long)l);
        }
        if (!object) return;
        Object[] objectArray = new Object[3];
        objectArray[2] = (double)this.aH.a(new Object[0]).floatValue();
        objectArray[1] = hb_2;
        objectArray[0] = l10;
        td_.f(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gH gH2) {
        long l;
        long l10 = l = bb ^ 0x3B00AE068AC0L;
        long l11 = l10 ^ 0x7E4540A98167L;
        long l12 = l10 ^ 0x6D6B06175306L;
        long l13 = l10 ^ 0x5D9F1CC31CB3L;
        long l14 = l10 ^ 0x543405DC757DL;
        int n = di_.c();
        try {
            if (this.aD.a() == false) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!this.aE.a().booleanValue()) {
            return;
        }
        if (StringDecryptor.a("\u00fd", (Object)this, (long)2983293444557961135L, (long)l) != false) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l11;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l14;
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = this.aI.b(objectArray2);
            objectArray3[2] = this.aI.a(objectArray);
            objectArray3[1] = l13;
            objectArray3[0] = gH2;
            td_.g(objectArray3);
            return;
        }
        Object[] objectArray = new Object[4];
        objectArray[3] = (boolean)this.aG.a();
        objectArray[2] = ((d__)this.aF.a()).interactMode;
        objectArray[1] = gH2;
        objectArray[0] = l12;
        td_.e(objectArray);
    }

    @EventHandler
    public void a(fW fW2) {
        long l = bb ^ 0x7DABB041EF6L;
        long l10 = l ^ 0x75E15B90F077L;
        if (this.aD.a().booleanValue()) {
            Object[] objectArray = new Object[2];
            objectArray[1] = fW2;
            objectArray[0] = l10;
            td_.i(objectArray);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fV fV2) {
        long l;
        long l10 = l = bb ^ 0x798083D28264L;
        long l11 = l10 ^ 0x5D054875A3EFL;
        long l12 = l10 ^ 0x3CC56D7D89C3L;
        long l13 = l10 ^ 0x16B428087DD9L;
        int n = di_.c();
        if (!this.aD.a().booleanValue()) {
            return;
        }
        if (this.aE.a().booleanValue() && StringDecryptor.a("\u00fd", (Object)this, (long)2432659670145761035L, (long)l) != false) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l13;
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = this.aJ.b(objectArray2);
            objectArray3[2] = l11;
            objectArray3[1] = this.aJ.a(objectArray);
            objectArray3[0] = fV2;
            td_.j(objectArray3);
            return;
        }
        Object[] objectArray = new Object[4];
        objectArray[3] = 0;
        objectArray[2] = l11;
        objectArray[1] = 0;
        objectArray[0] = fV2;
        td_.j(objectArray);
    }

    @Override
    public void l() {
        this.aR = null;
        td_.a(new Object[0]);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Could not resolve type clashes
     * Unable to fully structure code
     */
    @EventHandler
    public void a(gS var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v101 = null;
        Object v104 = null;
        Object[] v105 = new Object[0];
        Object v106 = null;
        Object v109 = null;
        Object v11 = null;
        Object[] v110 = new Object[0];
        Object v111 = null;
        Object v112 = null;
        Object v113 = null;
        Object v119 = null;
        Object v12 = null;
        Object v120 = null;
        Object v121 = null;
        Object v122 = null;
        Object[] v124 = new Object[0];
        Object[] v125 = new Object[0];
        Object v126 = null;
        Object[] v128 = new Object[0];
        Object[] v129 = new Object[0];
        Object[] v13 = new Object[0];
        Object[] v130 = new Object[0];
        Object[] v131 = new Object[0];
        Object[] v133 = new Object[0];
        Object[] v134 = new Object[0];
        Object v135 = null;
        Object v137 = null;
        Object[] v138 = new Object[0];
        Object[] v139 = new Object[0];
        Object v14 = null;
        Object[] v140 = new Object[0];
        Object v141 = null;
        Object[] v142 = new Object[0];
        Object[] v144 = new Object[0];
        Object v146 = null;
        Object v148 = null;
        Object v149 = null;
        Object[] v15 = new Object[0];
        Object[] v151 = new Object[0];
        Object[] v152 = new Object[0];
        Object[] v153 = new Object[0];
        Object[] v154 = new Object[0];
        Object[] v155 = new Object[0];
        Object[] v156 = new Object[0];
        Object[] v158 = new Object[0];
        Object v159 = null;
        Object v161 = null;
        Object v162 = null;
        Object v163 = null;
        Object v164 = null;
        Object v165 = null;
        Object v166 = null;
        Object v168 = null;
        Object v169 = null;
        Object[] v17 = new Object[0];
        Object v170 = null;
        Object v171 = null;
        Object[] v175 = new Object[0];
        Object[] v176 = new Object[0];
        Object[] v177 = new Object[0];
        Object[] v178 = new Object[0];
        Object v18 = null;
        Object v181 = null;
        Object v184 = null;
        Object v185 = null;
        Object v186 = null;
        Object v187 = null;
        Object v188 = null;
        Object v19 = null;
        Object v190 = null;
        Object v191 = null;
        Object[] v193 = new Object[0];
        Object[] v195 = new Object[0];
        Object[] v196 = new Object[0];
        Object[] v197 = new Object[0];
        Object[] v198 = new Object[0];
        Object[] v199 = new Object[0];
        Object v2 = null;
        Object v20 = null;
        Object[] v200 = new Object[0];
        Object[] v202 = new Object[0];
        Object v204 = null;
        Object[] v207 = new Object[0];
        Object[] v208 = new Object[0];
        Object[] v209 = new Object[0];
        Object v210 = null;
        Object v211 = null;
        Object v212 = null;
        Object v213 = null;
        Object v214 = null;
        Object v215 = null;
        Object v216 = null;
        Object v217 = null;
        Object v218 = null;
        Object v219 = null;
        Object v22 = null;
        Object v220 = null;
        Object v222 = null;
        Object v223 = null;
        boolean v225 = false;
        Object v227 = null;
        Object[] v229 = new Object[0];
        Object v23 = null;
        Object v230 = null;
        Object v231 = null;
        Object v232 = null;
        Object v233 = null;
        Object v234 = null;
        Object v235 = null;
        Object v237 = null;
        Object v238 = null;
        Object v24 = null;
        Object[] v240 = new Object[0];
        Object[] v241 = new Object[0];
        Object[] v242 = new Object[0];
        Object[] v243 = new Object[0];
        Object[] v244 = new Object[0];
        Object[] v245 = new Object[0];
        Object[] v246 = new Object[0];
        Object[] v247 = new Object[0];
        Object[] v248 = new Object[0];
        Object[] v249 = new Object[0];
        Object v251 = null;
        Object[] v253 = new Object[0];
        Object[] v254 = new Object[0];
        Object[] v255 = new Object[0];
        Object[] v256 = new Object[0];
        Object[] v257 = new Object[0];
        Object[] v258 = new Object[0];
        Object[] v259 = new Object[0];
        Object[] v260 = new Object[0];
        Object[] v261 = new Object[0];
        Object[] v262 = new Object[0];
        Object[] v263 = new Object[0];
        Object[] v264 = new Object[0];
        Object[] v266 = new Object[0];
        Object[] v267 = new Object[0];
        Object[] v268 = new Object[0];
        Object v269 = null;
        boolean v27 = false;
        Object v270 = null;
        Object v271 = null;
        Object v274 = null;
        Object[] v277 = new Object[0];
        Object[] v278 = new Object[0];
        Object v279 = null;
        Object v28 = null;
        Object[] v281 = new Object[0];
        Object[] v282 = new Object[0];
        Object[] v283 = new Object[0];
        Object[] v284 = new Object[0];
        Object[] v285 = new Object[0];
        Object[] v286 = new Object[0];
        Object[] v287 = new Object[0];
        Object[] v288 = new Object[0];
        Object[] v289 = new Object[0];
        Object v29 = null;
        Object[] v290 = new Object[0];
        Object[] v291 = new Object[0];
        Object[] v292 = new Object[0];
        Object[] v293 = new Object[0];
        Object[] v294 = new Object[0];
        Object[] v295 = new Object[0];
        Object[] v296 = new Object[0];
        Object[] v297 = new Object[0];
        Object v298 = null;
        Object[] v299 = new Object[0];
        Object v30 = null;
        Object v300 = null;
        Object[] v301 = new Object[0];
        Object[] v303 = new Object[0];
        Object[] v304 = new Object[0];
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        boolean v37 = false;
        Object[] v38 = new Object[0];
        Object v39 = null;
        Object[] v41 = new Object[0];
        Object[] v42 = new Object[0];
        Object v43 = null;
        Object[] v46 = new Object[0];
        Object[] v47 = new Object[0];
        Object[] v48 = new Object[0];
        boolean v5 = false;
        Object[] v50 = new Object[0];
        Object v51 = null;
        Object[] v54 = new Object[0];
        Object v55 = null;
        Object v56 = null;
        Object v57 = null;
        Object v58 = null;
        Object v59 = null;
        Object v6 = null;
        Object v60 = null;
        Object v64 = null;
        Object v65 = null;
        Object v68 = null;
        Object v69 = null;
        Object v70 = null;
        Object v71 = null;
        Object v72 = null;
        Object v74 = null;
        Object v75 = null;
        Object v76 = null;
        Object v77 = null;
        Object v79 = null;
        Object v80 = null;
        Object v81 = null;
        Object v85 = null;
        Object v86 = null;
        Object v87 = null;
        Object v88 = null;
        boolean v89 = false;
        boolean v9 = false;
        Object[] v91 = new Object[0];
        Object v92 = null;
        Object v93 = null;
        Object v94 = null;
        Object[] v95 = new Object[0];
        Object[] v97 = new Object[0];
        Object v98 = null;
        Object var100_85 = null;
        Object var100_86 = null;
        Object var100_87 = null;
        Object var102_88 = null;
        Object var104_89 = null;
        Object var106_90 = null;
        Object var108_91 = null;
        Object var109_92 = null;
        long var10_6 = 0L;
        Object var110_93 = null;
        Object var111_94 = null;
        Object var111_95 = null;
        Object var112_96 = null;
        Object var113_97 = null;
        Object var113_98 = null;
        Object var114_99 = null;
        Object var115_100 = null;
        Object var115_101 = null;
        Object var116_103 = null;
        double var117_104 = 0.0;
        Object var117_105 = null;
        Object var118_107 = null;
        Object var119_108 = null;
        Object var121_109 = null;
        Object var123_110 = null;
        Object var124_111 = null;
        Object var125_112 = null;
        Object var127_113 = null;
        Object var127_114 = null;
        Object var128_45 = null;
        Object var128_46 = null;
        Object var128_47 = null;
        long var12_7 = 0L;
        Object var130_48 = null;
        Object var133_50 = null;
        Object var134_51 = null;
        Object var135_52 = null;
        Object var137_115 = null;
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
        long var58_30 = 0L;
        long var60_31 = 0L;
        long var62_32 = 0L;
        long var64_33 = 0L;
        long var66_34 = 0L;
        long var68_35 = 0L;
        long var6_4 = 0L;
        long var70_36 = 0L;
        Object var72_53 = null;
        Object var73_54 = null;
        Object var74_55 = null;
        Object var75_56 = null;
        Object var76_57 = null;
        Object var77_58 = null;
        Object var78_59 = null;
        Object var79_37 = null;
        Object var80_38 = null;
        Object var81_39 = null;
        Object var82_40 = null;
        Object var83_41 = null;
        Object var87_60 = null;
        Object var88_61 = null;
        Object var89_62 = null;
        long var8_5 = 0L;
        Object var90_63 = null;
        Object var91_64 = null;
        Object var92_65 = null;
        Object var92_66 = null;
        Object var92_67 = null;
        Object var92_68 = null;
        Object var93_69 = null;
        Object var94_70 = null;
        Object var94_72 = null;
        Object var95_73 = null;
        Object var95_74 = null;
        Object var95_75 = null;
        Object var96_76 = null;
        Object var96_77 = null;
        Object var96_78 = null;
        Object var97_79 = null;
        Object var97_80 = null;
        Object var98_81 = null;
        Object var98_82 = null;
        Object var98_83 = null;
        Object var99_84 = null;
        block335: {
            block277: {
                block276: {
                    v0 = var2_2 = nR.bb ^ 68528859962775L;
                    var4_3 = v0 ^ 32960185758025L;
                    var6_4 = v0 ^ 93892695841924L;
                    var8_5 = v0 ^ 98904943461790L;
                    var10_6 = v0 ^ 81487530761599L;
                    var12_7 = v0 ^ 64517686078430L;
                    var14_8 = v0 ^ 38136126944372L;
                    var16_9 = v0 ^ 17633997537364L;
                    var18_10 = v0 ^ 55291938517481L;
                    var20_11 = v0 ^ 90047739322770L;
                    var22_12 = v0 ^ 73776337988184L;
                    var24_13 = v0 ^ 74129935739896L;
                    var26_14 = v0 ^ 81665701925848L;
                    var28_15 = v0 ^ 122568891352848L;
                    var30_16 = v0 ^ 99362651136730L;
                    var32_17 = v0 ^ 86692017272606L;
                    var34_18 = v0 ^ 81129651341016L;
                    var36_19 = v0 ^ 7694939461276L;
                    var38_20 = v0 ^ 60653048465671L;
                    var40_21 = v0 ^ 3479942713753L;
                    var42_22 = v0 ^ 56818466574012L;
                    var44_23 = v0 ^ 135809372107662L;
                    var46_24 = v0 ^ 55691389037558L;
                    var48_25 = v0 ^ 20802406118122L;
                    var50_26 = v0 ^ 67922852554068L;
                    var52_27 = v0 ^ 128435274408788L;
                    var54_28 = v0 ^ 47209703599010L;
                    var56_29 = v0 ^ 75335627302618L;
                    var58_30 = v0 ^ 113914345567672L;
                    var60_31 = v0 ^ 39690880836352L;
                    var62_32 = v0 ^ 15078778280994L;
                    var64_33 = v0 ^ 12532823768477L;
                    var66_34 = v0 ^ 75067373622789L;
                    var68_35 = v0 ^ 93859318895071L;
                    var70_36 = v0 ^ 35567869792181L;
                    var79_37 = di_.c();
                    v1 = this;
                    {
                        if (true) { // pseudo catch (MatchException v2)
                            throw v2;
                        }
                    }
                    if (v1.aP != null) break block276;
                    return;
                }
                if (this.aw.a(new Object[0]) <= 0) break block277;
                v5 = true;
                break block335;
            }
            v5 = false;
        }
        nR.z = v5;
        try {
            block333: {
                block334: {
                    block332: {
                        block338: {
                            block283: {
                                block337: {
                                    block282: {
                                        block279: {
                                            block281: {
                                                block336: {
                                                    block278: {
                                                        if (!this.ap.a().booleanValue()) break block278;
                                                        v6 = this.al.a();
                                                        if (!v6) break block278;
                                                        v9 = true;
                                                        break block336;
                                                    }
                                                    v9 = false;
                                                }
                                                var80_38 = v9;
                                                v10 = var80_38;
                                                {
                                                    if (true) { // pseudo catch (MatchException v11)
                                                        throw v11;
                                                    }
                                                }
                                                if (!v10) break block279;
                                                if (this.aq.a((Object[])new Object[0]).b instanceof qs_) {
                                                    break block281;
                                                }
                                                // pseudo: GOTO lbl103
                                                if (true) { // pseudo catch (MatchException v12)
                                                    throw v12;
                                                }
                                            }
                                            v13 = new Object[1];
                                            v13[0] = var40_21;
                                            qM.j.i(v13);
                                            break block279;
                                            if (true) { // pseudo catch (MatchException v14)
                                                throw v14;
                                            }
lbl103:
                                            // 1 sources

                                            v15 = new Object[1];
                                            v15[0] = var40_21;
                                            qM.i.i(v15);
                                        }
                                        v17 = new Object[2];
                                        v17[1] = var10_6;
                                        v17[0] = (int)this.aw.a(new Object[0]);
                                        q3.a(v17);
                                        v18 = nR.l.getCurrentServer();
                                        {
                                            if (true) { // pseudo catch (MatchException v19)
                                                throw v19;
                                            }
                                        }
                                        if (v18 == null) break block282;
                                        v20 = nR.l.getCurrentServer();
                                        v22 = v20.ip;
                                        {
                                            if (true) { // pseudo catch (MatchException v23)
                                                throw v23;
                                            }
                                        }
                                        if (v22 == null) break block282;
                                        v24 = nR.l.getCurrentServer().ip;
                                        if (!v24.contains("hoplite.gg")) break block282;
                                        v27 = true;
                                        break block337;
                                    }
                                    v27 = false;
                                }
                                var81_39 = v27;
                                v28 = nR.l.getCurrentServer();
                                {
                                    if (true) { // pseudo catch (MatchException v29)
                                        throw v29;
                                    }
                                }
                                if (v28 == null) break block283;
                                v30 = nR.l.getCurrentServer();
                                v32 = v30.ip;
                                {
                                    if (true) { // pseudo catch (MatchException v33)
                                        throw v33;
                                    }
                                }
                                if (v32 == null) break block283;
                                v34 = nR.l.getCurrentServer().ip.toLowerCase();
                                if (!v34.contains("hypixel")) break block283;
                                v37 = true;
                                break block338;
                            }
                            v37 = false;
                        }
                        var82_40 = v37;
                        v38 = new Object[1];
                        v38[0] = var14_8;
                        v39 = qf_.a(v38) != false ? qf_.a(new Object[0]) : var1_1.b;
                        var83_41 = v39;
                        for (Entity var87_60 : this.aP) {
                            block310: {
                                block345: {
                                    block322: {
                                        block321: {
                                            block319: {
                                                block320: {
                                                    block306: {
                                                        block308: {
                                                            block343: {
                                                                block304: {
                                                                    block303: {
                                                                        block297: {
                                                                            block302: {
                                                                                block301: {
                                                                                    block342: {
                                                                                        block300: {
                                                                                            block299: {
                                                                                                block298: {
                                                                                                    block296: {
                                                                                                        block341: {
                                                                                                            block295: {
                                                                                                                block289: {
                                                                                                                    block340: {
                                                                                                                        block294: {
                                                                                                                            block285: {
                                                                                                                                block288: {
                                                                                                                                    block287: {
                                                                                                                                        block339: {
                                                                                                                                            block284: {
                                                                                                                                                v41 = new Object[3];
                                                                                                                                                v41[2] = (double)var1_1.e;
                                                                                                                                                v41[1] = var87_60;
                                                                                                                                                v41[0] = this.aS;
                                                                                                                                                t_.b(v41);
                                                                                                                                                this.aS.add(0.0, (double)var87_60.getEyeHeight(var87_60.getPose()) + this.E.a(new Object[0]), 0.0);
                                                                                                                                                v42 = new Object[3];
                                                                                                                                                v42[2] = var4_3;
                                                                                                                                                v42[1] = this.A;
                                                                                                                                                v42[0] = this.aS;
                                                                                                                                                v43 = tV.a(v42);
                                                                                                                                                if (!v43) {
                                                                                                                                                    continue;
                                                                                                                                                }
                                                                                                                                                v46 = new Object[2];
                                                                                                                                                v46[1] = var83_41;
                                                                                                                                                v46[0] = this.aS;
                                                                                                                                                tV.c(v46);
                                                                                                                                                v47 = new Object[1];
                                                                                                                                                v47[0] = var64_33;
                                                                                                                                                v48 = new Object[2];
                                                                                                                                                v48[1] = var46_24;
                                                                                                                                                v48[0] = (double)this.G.a(new Object[0]);
                                                                                                                                                q6.a(v47).k(v48);
                                                                                                                                                var88_61 = new String[16];
                                                                                                                                                var89_62 /* !! */  = new qv_[16];
                                                                                                                                                var90_63 /* !! */  = new boolean[16];
                                                                                                                                                var91_64 = 0;
                                                                                                                                                if (!this.N.a().booleanValue()) break block284;
                                                                                                                                                v50 = new Object[2];
                                                                                                                                                v50[1] = var30_16;
                                                                                                                                                v50[0] = var87_60;
                                                                                                                                                var92_66 = s9.a(v50);
                                                                                                                                                v51 = var92_66 == GameType.CREATIVE ? "[C]" : "[S]";
                                                                                                                                                var88_61[var91_64] = var93_69 = v51;
                                                                                                                                                var89_62 /* !! */ [var91_64] = this.O.a(new Object[0]);
                                                                                                                                                var90_63 /* !! */ [var91_64] = false;
                                                                                                                                                ++var91_64;
                                                                                                                                            }
                                                                                                                                            if (!this.P.a().booleanValue()) break block285;
                                                                                                                                            v54 = new Object[2];
                                                                                                                                            v54[1] = var42_22;
                                                                                                                                            v54[0] = var87_60;
                                                                                                                                            var92_67 = s9.b(v54);
                                                                                                                                            v55 = var92_67;
                                                                                                                                            {
                                                                                                                                                if (true) { // pseudo catch (MatchException v56)
                                                                                                                                                    throw v56;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            if (v55 <= 0) break block285;
                                                                                                                                            var88_61[var91_64] = Integer.toString(var92_67);
                                                                                                                                            v57 = var89_62 /* !! */ ;
                                                                                                                                            v58 = var91_64;
                                                                                                                                            if (var92_67 <= 150) break block287;
                                                                                                                                            break block339;
                                                                                                                                            if (true) { // pseudo catch (MatchException v59)
                                                                                                                                                throw v59;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        v60 = this.R.a(new Object[0]);
                                                                                                                                        break block288;
                                                                                                                                    }
                                                                                                                                    v60 = this.Q.a(new Object[0]);
                                                                                                                                }
                                                                                                                                v57[v58] = v60;
                                                                                                                                var90_63 /* !! */ [var91_64] = false;
                                                                                                                                ++var91_64;
                                                                                                                            }
                                                                                                                            var92_65 = false;
                                                                                                                            if (!var82_40) break block289;
                                                                                                                            var93_69 = nR.l.level.getScoreboard().getPlayersTeam(var87_60.getScoreboardName());
                                                                                                                            if (var93_69 != null) {
                                                                                                                            }
                                                                                                                            break block289;
                                                                                                                            var94_70 = var93_69.getPlayerPrefix().getString();
                                                                                                                            if (var94_70.isEmpty()) break block289;
                                                                                                                            var95_74 = null;
                                                                                                                            var96_77 = 0;
                                                                                                                            var97_79 = 0;
                                                                                                                            while (var97_79 < var94_70.length()) {
                                                                                                                                block292: {
                                                                                                                                    block291: {
                                                                                                                                        block290: {
                                                                                                                                            v64 = var91_64;
                                                                                                                                            v65 = var88_61.length - 4;
                                                                                                                                            if (v64 >= v65) break;
                                                                                                                                            var98_82 = var94_70.charAt(var97_79);
                                                                                                                                            v68 = var98_82;
                                                                                                                                            v69 = '\u00a7';
                                                                                                                                            {
                                                                                                                                                if (true) { // pseudo catch (MatchException v70)
                                                                                                                                                    throw v70;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            if (v68 != v69) { /* pseudo: GOTO lbl383 */ }
                                                                                                                                            v71 = var97_79 + 1;
                                                                                                                                            v72 = var94_70.length();
                                                                                                                                            if (v71 >= v72) { /* pseudo: GOTO lbl383 */ }
                                                                                                                                            {
                                                                                                                                                if (true) { // pseudo catch (MatchException v74)
                                                                                                                                                    throw v74;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            // pseudo: try [egrp 36[TRYBLOCK] [125 : 1256->1267)] {
                                                                                                                                            {
lbl341:
                                                                                                                                                // 1 sources

                                                                                                                                                v75 = var97_79;
                                                                                                                                                v76 = var96_77;
                                                                                                                                            }
lbl344:
                                                                                                                                            // 1 sources

                                                                                                                                            if (true) { // pseudo catch (MatchException v77)
                                                                                                                                                throw v77;
                                                                                                                                            }
                                                                                                                                            if (v75 <= v76 || var95_74 == null) break block290;
                                                                                                                                            var88_61[var91_64] = var94_70.substring(var96_77, var97_79);
                                                                                                                                            var89_62 /* !! */ [var91_64] = var95_74;
                                                                                                                                            var90_63 /* !! */ [var91_64] = var92_65;
                                                                                                                                            ++var91_64;
                                                                                                                                            var92_65 = true;
                                                                                                                                        }
                                                                                                                                        var99_84 = ChatFormatting.getByCode(var94_70.charAt(var97_79 + 1));
                                                                                                                                        v79 = var99_84;
                                                                                                                                        {
                                                                                                                                            if (true) { // pseudo catch (MatchException v80)
                                                                                                                                                throw v80;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        if (v79 != null) break block291;
                                                                                                                                        v81 = null;
                                                                                                                                    }
                                                                                                                                    v81 = TextColor.fromLegacyFormat(var99_84);
                                                                                                                                    var100_86 = v81;
                                                                                                                                    if (var100_86 != null) {
                                                                                                                                    }
                                                                                                                                    break block292;
                                                                                                                                    var95_74 = new qv_(new qt_(var66_34, var100_86.getValue()), 1.0f, var16_9, 1.0f);
                                                                                                                                }
                                                                                                                                var96_77 = var97_79 += 2;
                                                                                                                                continue;
lbl383:
                                                                                                                                // 2 sources

                                                                                                                                ++var97_79;
                                                                                                                            }
                                                                                                                            if (var96_77 >= var94_70.length()) break block289;
                                                                                                                            {
                                                                                                                                if (true) { // pseudo catch (MatchException v85)
                                                                                                                                    throw v85;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            if (var95_74 == null) break block289;
                                                                                                                            v86 = var91_64;
                                                                                                                            break block294;
                                                                                                                            if (true) { // pseudo catch (MatchException v87)
                                                                                                                                throw v87;
                                                                                                                            }
                                                                                                                        }
                                                                                                                        if (v86 >= var88_61.length - 3) break block289;
                                                                                                                        break block340;
                                                                                                                        if (true) { // pseudo catch (MatchException v88)
                                                                                                                            throw v88;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    var88_61[var91_64] = var94_70.substring(var96_77);
                                                                                                                    var89_62 /* !! */ [var91_64] = var95_74;
                                                                                                                    var90_63 /* !! */ [var91_64] = var92_65;
                                                                                                                    ++var91_64;
                                                                                                                    v89 = true;
                                                                                                                    var92_65 = v89;
                                                                                                                }
                                                                                                                v91 = new Object[2];
                                                                                                                v91[1] = var50_26;
                                                                                                                v91[0] = var87_60.getScoreboardName();
                                                                                                                var93_69 = la_.a(v91);
                                                                                                                var94_70 = this.I.a(new Object[0]);
                                                                                                                v92 = this.L.a();
                                                                                                                {
                                                                                                                    if (true) { // pseudo catch (MatchException v93)
                                                                                                                        throw v93;
                                                                                                                    }
                                                                                                                }
                                                                                                                if (v92) {
                                                                                                                    break block295;
                                                                                                                }
                                                                                                                // pseudo: GOTO lbl451
                                                                                                            }
                                                                                                            break block341;
                                                                                                            if (true) { // pseudo catch (MatchException v94)
                                                                                                                throw v94;
                                                                                                            }
                                                                                                        }
                                                                                                        v95 = new Object[2];
                                                                                                        v95[1] = var6_4;
                                                                                                        v95[0] = var87_60;
                                                                                                        if (s_.d(v95)) {
                                                                                                        }
                                                                                                        // pseudo: GOTO lbl451
                                                                                                        var94_70 = this.M.a(new Object[0]);
                                                                                                        break block296;
lbl451:
                                                                                                        // 2 sources

                                                                                                        v97 = new Object[2];
                                                                                                        v97[1] = var26_14;
                                                                                                        v97[0] = var87_60;
                                                                                                        v98 = StringDecryptor.a("r", (Object)v97, (long)9196018765774949179L, (long)var2_2);
                                                                                                        if (v98 != false) {
                                                                                                        }
                                                                                                        // pseudo: GOTO lbl468
                                                                                                        var94_70 = this.J.a(new Object[0]);
                                                                                                        break block296;
lbl468:
                                                                                                        // 1 sources

                                                                                                        v101 = uW.a(new Object[]{var87_60});
                                                                                                        if (!v101) break block296;
                                                                                                        var94_70 = this.K.a(new Object[0]);
                                                                                                    }
                                                                                                    var88_61[var91_64] = var93_69;
                                                                                                    var89_62 /* !! */ [var91_64] = var94_70;
                                                                                                    var90_63 /* !! */ [var91_64] = var92_65;
                                                                                                    ++var91_64;
                                                                                                    if (!this.X.a().booleanValue()) break block297;
                                                                                                    {
                                                                                                        if (true) { // pseudo catch (MatchException v104)
                                                                                                            throw v104;
                                                                                                        }
                                                                                                    }
                                                                                                    if (!var81_39) break block298;
                                                                                                    v105 = new Object[2];
                                                                                                    v105[1] = var36_19;
                                                                                                    v105[0] = var87_60;
                                                                                                    v106 = StringDecryptor.a("\u00fd", (Object)this, (Object)v105, (long)9043650588866118934L, (long)var2_2);
                                                                                                    break block299;
                                                                                                }
                                                                                                v106 = null;
                                                                                            }
                                                                                            var95_74 = v106;
                                                                                            if (var95_74 == null) break block300;
                                                                                            v109 = var95_74.floatValue();
                                                                                            break block342;
                                                                                        }
                                                                                        v110 = new Object[2];
                                                                                        v110[1] = 1;
                                                                                        v110[0] = Float.valueOf(var87_60.getHealth() + var87_60.getAbsorptionAmount());
                                                                                        v109 = t7.a(v110);
                                                                                    }
                                                                                    var96_78 = v109;
                                                                                    var97_80 = Float.toString(var96_78).replace(".0", "");
                                                                                    cfr_temp_0 = var96_78 - 20.0f;
                                                                                    v111 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                                                    {
                                                                                        if (true) { // pseudo catch (MatchException v112)
                                                                                            throw v112;
                                                                                        }
                                                                                    }
                                                                                    if (v111 < 0) break block301;
                                                                                    v113 = this.aa.a(new Object[0]);
                                                                                    break block302;
                                                                                }
                                                                                v113 = var96_78 < 5.0f ? this.Y.a(new Object[0]) : this.Z.a(new Object[0]);
                                                                            }
                                                                            var98_83 = v113;
                                                                            var88_61[var91_64] = var97_80;
                                                                            var89_62 /* !! */ [var91_64] = var98_83;
                                                                            var90_63 /* !! */ [var91_64] = false;
                                                                            ++var91_64;
                                                                        }
                                                                        if (!this.S.a().booleanValue()) break block303;
                                                                        var95_74 = (Integer)uW.b.get(var87_60.getScoreboardName());
                                                                        if (var95_74 == null) break block303;
                                                                        var88_61[var91_64] = "-" + (Integer)var95_74;
                                                                        var89_62 /* !! */ [var91_64] = this.T.a(new Object[0]);
                                                                        var90_63 /* !! */ [var91_64] = false;
                                                                        ++var91_64;
                                                                    }
                                                                    if (!this.U.a().booleanValue()) break block304;
                                                                    var95_75 = nR.l.gameRenderer.mainCamera().position().distanceTo(var87_60.getEyePosition());
                                                                    v119 = var88_61;
                                                                    v120 = var91_64;
                                                                    v121 = (int)Math.round(var95_75);
                                                                    v122 = this.V.a() != false ? "m" : "";
                                                                    v119[v120] = v121 + v122;
                                                                    var89_62 /* !! */ [var91_64] = this.W.a(new Object[0]);
                                                                    var90_63 /* !! */ [var91_64] = false;
                                                                    ++var91_64;
                                                                }
                                                                var95_73 = this.F.a();
                                                                v124 = new Object[1];
                                                                v124[0] = var64_33;
                                                                v125 = new Object[3];
                                                                v125[2] = var95_73;
                                                                v125[1] = " ";
                                                                v125[0] = var34_18;
                                                                var96_76 = q6.a(v124).e(v125);
                                                                var98_81 = 0.0;
                                                                for (var100_87 = 0; var100_87 < var91_64; ++var100_87) {
                                                                    block305: {
                                                                        if (var100_87 <= 0) break block305;
                                                                        v126 = var90_63 /* !! */ [var100_87];
                                                                        if (!v126) {
                                                                            var98_81 += var96_76;
                                                                        }
                                                                    }
                                                                    v128 = new Object[1];
                                                                    v128[0] = var64_33;
                                                                    v129 = new Object[3];
                                                                    v129[2] = var95_73;
                                                                    v129[1] = var88_61[var100_87];
                                                                    v129[0] = var34_18;
                                                                    var98_81 += q6.a(v128).e(v129);
                                                                }
                                                                v130 = new Object[1];
                                                                v130[0] = var64_33;
                                                                v131 = new Object[2];
                                                                v131[1] = var18_10;
                                                                v131[0] = var95_73;
                                                                var100_85 = q6.a(v130).g(v131);
                                                                var102_88 = var98_81 / 2.0;
                                                                var104_89 = 0.0;
                                                                if (!this.al.a().booleanValue()) break block306;
                                                                var104_89 = (double)this.an.a(new Object[0]).intValue() + (double)this.ao.a(new Object[0]).intValue() * 0.5;
                                                                qj_.c(new Object[0]);
                                                                qj_.a = 0.0f;
                                                                v133 = new Object[8];
                                                                v133[7] = this.am.a(new Object[0]);
                                                                v133[6] = var56_29;
                                                                v133[5] = (double)this.ao.a(new Object[0]).intValue();
                                                                v133[4] = 15;
                                                                v133[3] = var100_85 + var104_89 * 2.0;
                                                                v133[2] = var98_81 + var104_89 * 2.0;
                                                                v133[1] = -var100_85 - var104_89;
                                                                v133[0] = -var102_88 - var104_89;
                                                                qj_.n(v133);
                                                                v134 = new Object[1];
                                                                v134[0] = var24_13;
                                                                qj_.d(v134);
                                                                qj_.a = 1.0f;
                                                                v135 = var80_38;
                                                                if (!v135) break block306;
                                                                {
                                                                    if (true) { // pseudo catch (MatchException v137)
                                                                        throw v137;
                                                                    }
                                                                }
                                                                v138 = new Object[1];
                                                                v138[0] = var22_12;
                                                                nR.y.u(v138);
                                                                qj_.a = 0.0f;
                                                                v139 = new Object[1];
                                                                v139[0] = var28_15;
                                                                v140 = new Object[9];
                                                                v140[8] = Float.valueOf(1.0f);
                                                                v140[7] = qx_.a.b.a(v139);
                                                                v140[6] = (double)this.ao.a(new Object[0]).intValue();
                                                                v140[5] = 15;
                                                                v140[4] = var100_85 + var104_89 * 2.0;
                                                                v140[3] = var98_81 + var104_89 * 2.0;
                                                                v140[2] = var54_28;
                                                                v140[1] = -var100_85 - var104_89;
                                                                v140[0] = -var102_88 - var104_89;
                                                                nR.y.o(v140);
                                                                if (!(this.aq.a((Object[])new Object[0]).b instanceof qs_)) { /* pseudo: GOTO lbl701 */ }
                                                                break block343;
                                                                if (true) { // pseudo catch (MatchException v141)
                                                                    throw v141;
                                                                }
                                                            }
                                                            v142 = new Object[2];
                                                            v142[1] = nR.y;
                                                            v142[0] = var52_27;
                                                            qM.j.h(v142);
                                                            break block308;
lbl701:
                                                            // 1 sources

                                                            v144 = new Object[2];
                                                            v144[1] = nR.y;
                                                            v144[0] = var52_27;
                                                            qM.i.h(v144);
                                                        }
                                                        qj_.a = 1.0f;
                                                    }
                                                    var106_90 = -var102_88;
                                                    for (var108_91 = 0; var108_91 < var91_64; ++var108_91) {
                                                        block309: {
                                                            v146 = var108_91;
                                                            {
                                                                if (true) { // pseudo catch (MatchException v148)
                                                                    throw v148;
                                                                }
                                                            }
                                                            if (v146 <= 0) break block309;
                                                            v149 = var90_63 /* !! */ [var108_91];
                                                            if (!v149) {
                                                                var106_90 += var96_76;
                                                            }
                                                        }
                                                        v151 = new Object[1];
                                                        v151[0] = var64_33;
                                                        v152 = new Object[6];
                                                        v152[5] = var95_73;
                                                        v152[4] = var89_62 /* !! */ [var108_91];
                                                        v152[3] = -var100_85;
                                                        v152[2] = var106_90;
                                                        v152[1] = var88_61[var108_91];
                                                        v152[0] = var32_17;
                                                        q6.a(v151).i(v152);
                                                        v153 = new Object[1];
                                                        v153[0] = var64_33;
                                                        v154 = new Object[3];
                                                        v154[2] = var95_73;
                                                        v154[1] = var88_61[var108_91];
                                                        v154[0] = var34_18;
                                                        var106_90 += q6.a(v153).e(v154);
                                                    }
                                                    v155 = new Object[1];
                                                    v155[0] = var64_33;
                                                    v156 = new Object[1];
                                                    v156[0] = var12_7;
                                                    q6.a(v155).n(v156);
                                                    if (!this.ab.a().booleanValue()) break block310;
                                                    Arrays.fill(this.aT, 0.0);
                                                    var108_91 = 0;
                                                    var109_92 = 0;
                                                    var110_93 = this.ah.a();
                                                    for (var111_95 = 0; var111_95 < 6; ++var111_95) {
                                                        block318: {
                                                            block314: {
                                                                block316: {
                                                                    block344: {
                                                                        block317: {
                                                                            block313: {
                                                                                block312: {
                                                                                    block311: {
                                                                                        v158 = new Object[3];
                                                                                        v158[2] = dm_.values()[var111_95];
                                                                                        v158[1] = var87_60;
                                                                                        v158[0] = var38_20;
                                                                                        var112_96 = StringDecryptor.a("\u00fd", (Object)this, (Object)v158, (long)9113663931392578514L, (long)var2_2);
                                                                                        v159 = var110_93;
                                                                                        {
                                                                                            if (true) { // pseudo catch (MatchException v161)
                                                                                                throw v161;
                                                                                            }
                                                                                        }
                                                                                        if (v159) {
                                                                                            break block311;
                                                                                        }
                                                                                        // pseudo: GOTO lbl815
                                                                                    }
                                                                                    v162 = var112_96.isDamageableItem();
                                                                                    break block312;
                                                                                    if (true) { // pseudo catch (MatchException v163)
                                                                                        throw v163;
                                                                                    }
                                                                                }
                                                                                if (!v162) {
                                                                                    break block313;
                                                                                }
                                                                                // pseudo: GOTO lbl815
                                                                                if (true) { // pseudo catch (MatchException v164)
                                                                                    throw v164;
                                                                                }
                                                                            }
                                                                            this.aT[var111_95] = 0.0;
                                                                            continue;
                                                                            if (true) { // pseudo catch (MatchException v165)
                                                                                throw v165;
                                                                            }
lbl815:
                                                                            // 2 sources

                                                                            v166 = (cfr_temp_1 = this.aT[var111_95] - 0.0) == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                                                            if (v166 != false) break block314;
                                                                            {
                                                                                if (true) { // pseudo catch (MatchException v168)
                                                                                    throw v168;
                                                                                }
                                                                            }
                                                                            v169 = this;
                                                                            if (!v169.ae.a().booleanValue()) break block316;
                                                                            break block317;
                                                                            if (true) { // pseudo catch (MatchException v170)
                                                                                throw v170;
                                                                            }
                                                                        }
                                                                        break block344;
                                                                        if (true) { // pseudo catch (MatchException v171)
                                                                            throw v171;
                                                                        }
                                                                    }
                                                                    if (var112_96.isEmpty()) break block314;
                                                                }
                                                                this.aT[var111_95] = 32 + this.af.a(new Object[0]);
                                                            }
                                                            if (var112_96.isEmpty()) break block318;
                                                            var108_91 = 1;
                                                        }
                                                        if (!this.ai.a().booleanValue()) continue;
                                                        if (var110_93) continue;
                                                        v175 = new Object[2];
                                                        v175[1] = var112_96;
                                                        v175[0] = var8_5;
                                                        var113_98 = tP.a(v175);
                                                        var114_99 = 0;
                                                        var115_101 = Object2IntMaps.fastIterable(var113_98).iterator();
                                                        while (var115_101.hasNext()) {
                                                            var116_103 = (Object2IntMap.Entry)var115_101.next();
                                                            v176 = new Object[2];
                                                            v176[1] = var68_35;
                                                            v176[0] = (Holder)var116_103.getKey();
                                                            var117_105 = tP.a(v176) + " " + var116_103.getIntValue();
                                                            v177 = new Object[1];
                                                            v177[0] = var64_33;
                                                            v178 = new Object[3];
                                                            v178[2] = (boolean)this.F.a();
                                                            v178[1] = var117_105;
                                                            v178[0] = var34_18;
                                                            this.aT[var111_95] = Math.max(this.aT[var111_95], q6.a(v177).e(v178) / 2.0);
                                                            ++var114_99;
                                                        }
                                                        var109_92 = Math.max(var109_92, var114_99);
                                                    }
                                                    if (var108_91 == 0) break block319;
                                                    if (!var110_93) break block320;
                                                    v181 = 4;
                                                    break block321;
                                                }
                                                v181 = 32;
                                                break block321;
                                            }
                                            v181 = 0;
                                        }
                                        var111_94 = v181;
                                        var113_97 = 0.0;
                                        for (double var118_107 : this.aT) {
                                            var113_97 += var118_107;
                                        }
                                        var115_100 = var113_97 / 2.0;
                                        var117_104 = (double)(-this.ac.a(new Object[0]).intValue()) - var111_94 - var100_85 - var104_89 * 2.0;
                                        var119_108 = -var115_100;
                                        var121_109 = this.ad.a(new Object[0]).intValue();
                                        v184 = this.ag.a();
                                        v185 = dl_.Text;
                                        {
                                            if (true) { // pseudo catch (MatchException v186)
                                                throw v186;
                                            }
                                        }
                                        if (v184 == v185) break block322;
                                        v187 = this.ag.a();
                                        v188 = dl_.Both;
                                        if (v187 == v188) break block322;
                                        v190 = this.ag.a();
                                        v191 = dl_.Hybrid;
                                        if (v190 != v191) break block345;
                                    }
                                    for (var123_110 = 0; var123_110 < 6; ++var123_110) {
                                        v193 = new Object[3];
                                        v193[2] = dm_.values()[var123_110];
                                        v193[1] = var87_60;
                                        v193[0] = var38_20;
                                        var124_111 = StringDecryptor.a("\u00fd", (Object)this, (Object)v193, (long)9113663931392578514L, (long)var2_2);
                                        if (!var124_111.isDamageableItem()) continue;
                                        v195 = new Object[1];
                                        v195[0] = var64_33;
                                        v196 = new Object[3];
                                        v196[2] = var70_36;
                                        v196[1] = true;
                                        v196[0] = 0.75;
                                        q6.a(v195).j(v196);
                                        v197 = new Object[1];
                                        v197[0] = var64_33;
                                        v198 = new Object[2];
                                        v198[1] = var18_10;
                                        v198[0] = (boolean)this.F.a();
                                        var121_109 += q6.a(v197).g(v198);
                                        v199 = new Object[1];
                                        v199[0] = var64_33;
                                        v200 = new Object[1];
                                        v200[0] = var12_7;
                                        q6.a(v199).n(v200);
                                        break;
                                    }
                                }
                                for (var123_110 = 0; var123_110 < 6; ++var123_110) {
                                    block331: {
                                        block328: {
                                            block330: {
                                                block347: {
                                                    block324: {
                                                        block327: {
                                                            block326: {
                                                                block346: {
                                                                    block323: {
                                                                        v202 = new Object[3];
                                                                        v202[2] = dm_.values()[var123_110];
                                                                        v202[1] = var87_60;
                                                                        v202[0] = var38_20;
                                                                        var124_111 = StringDecryptor.a("\u00fd", (Object)this, (Object)v202, (long)9113663931392578514L, (long)var2_2);
                                                                        var125_112 = this.aT[var123_110];
                                                                        if (var125_112 == 0.0) {
                                                                            continue;
                                                                        }
                                                                        if (!var110_93) break block323;
                                                                        v204 = var124_111.isDamageableItem();
                                                                        if (!v204) break block324;
                                                                        var127_113 = var124_111.getBarWidth();
                                                                        var128_45 = 26.0;
                                                                        var130_48 = var119_108 + (var125_112 - var128_45) / 2.0;
                                                                        qj_.c(new Object[0]);
                                                                        v207 = new Object[6];
                                                                        v207[5] = new qv_(new qt_(0, 0, 0), 1.0f, var16_9, 1.0f);
                                                                        v207[4] = 4.0;
                                                                        v207[3] = var128_45;
                                                                        v207[2] = var117_104;
                                                                        v207[1] = var60_31;
                                                                        v207[0] = var130_48;
                                                                        qj_.g(v207);
                                                                        v208 = new Object[6];
                                                                        v208[5] = new qv_(new qt_(var66_34, var124_111.getBarColor()), 1.0f, var16_9, 1.0f);
                                                                        v208[4] = 2.0;
                                                                        v208[3] = (double)(var127_113 * 2);
                                                                        v208[2] = var117_104;
                                                                        v208[1] = var60_31;
                                                                        v208[0] = var130_48;
                                                                        qj_.g(v208);
                                                                        v209 = new Object[1];
                                                                        v209[0] = var24_13;
                                                                        qj_.d(v209);
                                                                        {
                                                                            if (true) { // pseudo catch (MatchException v210)
                                                                                throw v210;
                                                                            }
                                                                        }
                                                                    }
                                                                    v211 = var83_41;
                                                                    v212 = var124_111;
                                                                    v213 = (int)var119_108;
                                                                    v214 = (int)var117_104;
                                                                    v215 = 2.0f;
                                                                    v216 = this.ag.a();
                                                                    v217 = dl_.Overlay;
                                                                    if (v216 == v217) { /* pseudo: GOTO lbl1081 */ }
                                                                    break block346;
                                                                    if (true) { // pseudo catch (MatchException v218)
                                                                        throw v218;
                                                                    }
                                                                }
                                                                v219 = this.ag.a();
                                                                v220 = dl_.Both;
                                                                if (v219 != v220) {
                                                                    v222 = this.ag.a();
                                                                    v223 = dl_.Hybrid;
                                                                }
                                                                // pseudo: GOTO lbl1081
                                                                if (v222 != v223) break block326;
lbl1081:
                                                                // 3 sources

                                                                v225 = true;
                                                                break block327;
                                                            }
                                                            v225 = false;
                                                        }
                                                        v227 = this.ag.a() != dl_.Hybrid;
                                                        var72_53 = v227;
                                                        var73_54 = v225;
                                                        var74_55 = v215;
                                                        var75_56 = v214;
                                                        var76_57 = v213;
                                                        var77_58 = v212;
                                                        var78_59 = v211;
                                                        v229 = new Object[8];
                                                        v229[7] = var72_53;
                                                        v229[6] = var73_54;
                                                        v229[5] = Float.valueOf(var74_55);
                                                        v229[4] = var75_56;
                                                        v229[3] = var76_57;
                                                        v229[2] = var77_58;
                                                        v229[1] = var78_59;
                                                        v229[0] = var20_11;
                                                        qe_.a(v229);
                                                    }
                                                    if (!var124_111.isDamageableItem()) break block328;
                                                    {
                                                        if (true) { // pseudo catch (MatchException v230)
                                                            throw v230;
                                                        }
                                                    }
                                                    v231 = this.ag.a();
                                                    v232 = dl_.Text;
                                                    if (v231 == v232) break block330;
                                                    break block347;
                                                    if (true) { // pseudo catch (MatchException v233)
                                                        throw v233;
                                                    }
                                                }
                                                v234 = this.ag.a();
                                                v235 = dl_.Both;
                                                if (v234 == v235) break block330;
                                                v237 = this.ag.a();
                                                v238 = dl_.Hybrid;
                                                if (v237 != v238) break block328;
                                            }
                                            v240 = new Object[1];
                                            v240[0] = var64_33;
                                            v241 = new Object[2];
                                            v241[1] = var46_24;
                                            v241[0] = 0.75;
                                            q6.a(v240).k(v241);
                                            var127_114 = String.format("%.0f%%", new Object[]{Float.valueOf((float)(var124_111.getMaxDamage() - var124_111.getDamageValue()) * 100.0f / (float)var124_111.getMaxDamage())});
                                            var128_46 = new qv_(new qt_(var66_34, var124_111.getBarColor()), 1.0f, var16_9, 1.0f);
                                            v242 = new Object[1];
                                            v242[0] = var64_33;
                                            v243 = new Object[1];
                                            v243[0] = var64_33;
                                            v244 = new Object[2];
                                            v244[1] = var127_114;
                                            v244[0] = var62_32;
                                            v245 = new Object[1];
                                            v245[0] = var64_33;
                                            v246 = new Object[2];
                                            v246[1] = var18_10;
                                            v246[0] = (boolean)this.F.a();
                                            v247 = new Object[6];
                                            v247[5] = (boolean)this.F.a();
                                            v247[4] = var128_46;
                                            v247[3] = var117_104 - q6.a(v245).g(v246);
                                            v247[2] = var119_108 + var125_112 / 2.0 - q6.a(v243).f(v244) * 0.5;
                                            v247[1] = var127_114;
                                            v247[0] = var32_17;
                                            q6.a(v242).i(v247);
                                            v248 = new Object[1];
                                            v248[0] = var64_33;
                                            v249 = new Object[1];
                                            v249[0] = var12_7;
                                            q6.a(v248).n(v249);
                                        }
                                        if (var110_93) break block331;
                                        if (var109_92 <= 0) break block331;
                                        v251 = this.ai.a();
                                        if (v251) {
                                            v253 = new Object[1];
                                            v253[0] = var64_33;
                                            v254 = new Object[2];
                                            v254[1] = var46_24;
                                            v254[0] = 0.5 * this.aj.a(new Object[0]);
                                            q6.a(v253).k(v254);
                                            v255 = new Object[2];
                                            v255[1] = var124_111;
                                            v255[0] = var8_5;
                                            var127_114 = tP.a(v255);
                                            var128_47 = 0.0;
                                            v256 = new Object[1];
                                            v256[0] = var64_33;
                                            v257 = new Object[2];
                                            v257[1] = var18_10;
                                            v257[0] = (boolean)this.F.a();
                                            var130_48 = -((double)var127_114.size() * q6.a(v256).g(v257));
                                            for (Object2IntMap.Entry var133_50 : Object2IntMaps.fastIterable(var127_114)) {
                                                v258 = new Object[2];
                                                v258[1] = var68_35;
                                                v258[0] = (Holder)var133_50.getKey();
                                                var134_51 = tP.a(v258) + " " + var133_50.getIntValue();
                                                v259 = new Object[1];
                                                v259[0] = var64_33;
                                                v260 = new Object[3];
                                                v260[2] = (boolean)this.F.a();
                                                v260[1] = var134_51;
                                                v260[0] = var34_18;
                                                var135_52 = var119_108 + var125_112 / 2.0 - q6.a(v259).e(v260) / 2.0;
                                                v261 = new Object[1];
                                                v261[0] = var64_33;
                                                v262 = new Object[6];
                                                v262[5] = (boolean)this.F.a();
                                                v262[4] = this.ak.a(new Object[0]);
                                                v262[3] = var117_104 + var130_48 + var128_47 - var121_109;
                                                v262[2] = var135_52;
                                                v262[1] = var134_51;
                                                v262[0] = var32_17;
                                                q6.a(v261).i(v262);
                                                v263 = new Object[1];
                                                v263[0] = var64_33;
                                                v264 = new Object[2];
                                                v264[1] = var18_10;
                                                v264[0] = (boolean)this.F.a();
                                                var128_47 += q6.a(v263).g(v264);
                                            }
                                            v266 = new Object[1];
                                            v266[0] = var64_33;
                                            v267 = new Object[1];
                                            v267[0] = var12_7;
                                            q6.a(v266).n(v267);
                                        }
                                    }
                                    var119_108 += this.aT[var123_110];
                                }
                            }
                            tV.f(new Object[]{var83_41});
                        }
                        v268 = new Object[4];
                        v268[3] = var80_38;
                        v268[2] = var48_25;
                        v268[1] = var83_41;
                        v268[0] = var1_1;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)v268, (long)9043484852994005781L, (long)var2_2);
                        v269 = this;
                        {
                            if (true) { // pseudo catch (MatchException v270)
                                throw v270;
                            }
                        }
                        if (v269.aQ == null) break block332;
                        v271 = this;
                        if (!v271.az.a().booleanValue()) break block332;
                        for (Entity var87_60 : this.aQ) {
                            var88_61 = var87_60.getItem();
                            v274 = var88_61.isEmpty();
                            if (v274) {
                                continue;
                            }
                            v277 = new Object[3];
                            v277[2] = (double)var1_1.e;
                            v277[1] = var87_60;
                            v277[0] = this.aS;
                            t_.b(v277);
                            this.aS.add(0.0, (double)var87_60.getBbHeight() / 2.0, 0.0);
                            v278 = new Object[3];
                            v278[2] = var4_3;
                            v278[1] = this.A;
                            v278[0] = this.aS;
                            v279 = tV.a(v278);
                            if (!v279) continue;
                            v281 = new Object[2];
                            v281[1] = var1_1.b;
                            v281[0] = this.aS;
                            tV.c(v281);
                            v282 = new Object[1];
                            v282[0] = var64_33;
                            v283 = new Object[2];
                            v283[1] = var46_24;
                            v283[0] = (double)this.aA.a(new Object[0]);
                            q6.a(v282).k(v283);
                            var89_62 /* !! */  = var88_61.getHoverName().getString();
                            var90_63 /* !! */  = (boolean[])("x" + var88_61.getCount());
                            var91_64 = (int)this.F.a().booleanValue();
                            v284 = new Object[1];
                            v284[0] = var64_33;
                            v285 = new Object[3];
                            v285[2] = (boolean)var91_64;
                            v285[1] = var89_62 /* !! */ ;
                            v285[0] = var34_18;
                            var92_68 = q6.a(v284).e(v285);
                            v286 = new Object[1];
                            v286[0] = var64_33;
                            v287 = new Object[3];
                            v287[2] = (boolean)var91_64;
                            v287[1] = " ";
                            v287[0] = var34_18;
                            var94_72 = q6.a(v286).e(v287);
                            v288 = new Object[1];
                            v288[0] = var64_33;
                            v289 = new Object[3];
                            v289[2] = (boolean)var91_64;
                            v289[1] = var90_63 /* !! */ ;
                            v289[0] = var34_18;
                            var96_76 = q6.a(v288).e(v289);
                            var98_81 = var92_68 + var94_72 + var96_76;
                            v290 = new Object[1];
                            v290[0] = var64_33;
                            v291 = new Object[2];
                            v291[1] = var18_10;
                            v291[0] = (boolean)var91_64;
                            var100_85 = q6.a(v290).g(v291);
                            var102_88 = -var98_81 / 2.0;
                            v292 = new Object[1];
                            v292[0] = var64_33;
                            v293 = new Object[6];
                            v293[5] = (boolean)var91_64;
                            v293[4] = this.aB.a(new Object[0]);
                            v293[3] = -var100_85;
                            v293[2] = var102_88;
                            v293[1] = var89_62 /* !! */ ;
                            v293[0] = var32_17;
                            q6.a(v292).i(v293);
                            var102_88 += var92_68 + var94_72;
                            v294 = new Object[1];
                            v294[0] = var64_33;
                            v295 = new Object[6];
                            v295[5] = (boolean)var91_64;
                            v295[4] = this.aC.a(new Object[0]);
                            v295[3] = -var100_85;
                            v295[2] = var102_88;
                            v295[1] = var90_63 /* !! */ ;
                            v295[0] = var32_17;
                            q6.a(v294).i(v295);
                            v296 = new Object[1];
                            v296[0] = var64_33;
                            v297 = new Object[1];
                            v297[0] = var12_7;
                            q6.a(v296).n(v297);
                            tV.f(new Object[]{var1_1.b});
                        }
                    }
                    if (!var80_38) break block333;
                    {
                        if (true) { // pseudo catch (MatchException v298)
                            throw v298;
                        }
                    }
                    if (this.aq.a((Object[])new Object[0]).b instanceof qs_) {
                        break block334;
                    }
                    // pseudo: GOTO lbl1448
                }
                v299 = new Object[1];
                v299[0] = var44_23;
                qM.j.j(v299);
                break block333;
                if (true) { // pseudo catch (MatchException v300)
                    throw v300;
                }
lbl1448:
                // 1 sources

                v301 = new Object[1];
                v301[0] = var44_23;
                qM.i.j(v301);
            }
            nR.z = false;
        }
        catch (Throwable var137_115) {
            nR.z = false;
            v303 = new Object[1];
            v303[0] = var58_30;
            q3.b(v303);
            throw var137_115;
        }
        v304 = new Object[1];
        v304[0] = var58_30;
        q3.b(v304);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] objectArray) {
        Object v8 = null;
        Object v82 = null;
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
        long l19;
        long l20;
        long l21;
        long l22;
        long l23;
        long l24;
        long l25;
        boolean bl;
        long l26;
        GuiGraphicsExtractor guiGraphicsExtractor;
        gS gS2;
        block97: {
            block88: {
                gS2 = (gS)objectArray[0];
                guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                l26 = (Long)objectArray[2];
                bl = (Boolean)objectArray[3];
                long l27 = l26 = bb ^ l26;
                l25 = l27 ^ 0x60E38654A50FL;
                l24 = l27 ^ 0x76E86DA68C2CL;
                l23 = l27 ^ 0x47B413BFFF98L;
                l22 = l27 ^ 0x7D7510504BDDL;
                l21 = l27 ^ 0x4FBF0B08BFB0L;
                l20 = l27 ^ 0x4F500A27E5AFL;
                l19 = l27 ^ 0x9D608953712L;
                l18 = l27 ^ 0x57F67FE1BFE4L;
                l17 = l27 ^ 0x3E00C6167E1EL;
                l16 = l27 ^ 0x3E721A01FFBEL;
                l15 = l27 ^ 0x399DD330B29CL;
                l14 = l27 ^ 0x126069479356L;
                l13 = l27 ^ 0x62902C5DF165L;
                l12 = l27 ^ 0x767FA4FF69DBL;
                l11 = l27 ^ 0x33C12C99A358L;
                l10 = l27 ^ 0x5D40E843DBF3L;
                l = l27 ^ 0x34D0DA71D29EL;
                CallSite callSite = StringDecryptor.a("r", (long)3126802647434688312L, (long)l26);
                try {
                    if (this.aR == null) break block88;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (this.aD.a().booleanValue()) break block97;
            }
            return;
        }
        float f = this.aM.a(new Object[0]).floatValue();
        double d = 16.0f * f;
        double d9 = 2.0;
        double d10 = d + 2.0;
        double d11 = 3.0;
        double d12 = 10.0;
        double d13 = 2.0;
        double d14 = 3.0;
        double d15 = 0.75;
        boolean bl2 = this.F.a();
        AbstractVillager[] abstractVillagerArray = this.aR;
        int n = abstractVillagerArray.length;
        int n10 = 0;
        while (true) {
            block98: {
                double d16;
                double d17;
                double d18;
                double[] dArray;
                double[] dArray2;
                double d19;
                double d20;
                String[] stringArray;
                int n11;
                int n12;
                int n13;
                MerchantOffers merchantOffers;
                double d21;
                double d22;
                CallSite callSite;
                block95: {
                    block104: {
                        block96: {
                            int n14;
                            block102: {
                                block92: {
                                    int n15;
                                    block101: {
                                        block91: {
                                            int n16;
                                            block100: {
                                                block90: {
                                                    MerchantOffers merchantOffers2;
                                                    block99: {
                                                        v8 v82;
                                                        block89: {
                                                            if (n10 >= n) {
                                                                return;
                                                            }
                                                            AbstractVillager abstractVillager = abstractVillagerArray[n10];
                                                            Object[] objectArray2 = new Object[2];
                                                            objectArray2[1] = abstractVillager;
                                                            objectArray2[0] = l13;
                                                            if (!td_.a(objectArray2)) break block98;
                                                            Object[] objectArray3 = new Object[3];
                                                            objectArray3[2] = (double)gS2.e;
                                                            objectArray3[1] = abstractVillager;
                                                            objectArray3[0] = this.aS;
                                                            t_.b(objectArray3);
                                                            this.aS.add(0.0, (double)abstractVillager.getEyeHeight(abstractVillager.getPose()) + this.E.a(new Object[0]), 0.0);
                                                            Object[] objectArray4 = new Object[3];
                                                            objectArray4[2] = l25;
                                                            objectArray4[1] = this.A;
                                                            objectArray4[0] = this.aS;
                                                            if (!tV.a(objectArray4)) break block98;
                                                            tV.i *= this.aL.a(new Object[0]).doubleValue();
                                                            Object[] objectArray5 = new Object[2];
                                                            objectArray5[1] = guiGraphicsExtractor;
                                                            objectArray5[0] = this.aS;
                                                            tV.c(objectArray5);
                                                            if (abstractVillager instanceof Villager) {
                                                                Villager villager = (Villager)abstractVillager;
                                                                VillagerData villagerData = villager.getVillagerData();
                                                                callSite = (String)((Object)StringDecryptor.a("\u00fd", (Object)villagerData.profession().value().name(), (long)3161511271941418728L, (long)l26)) + " - " + (String)((Object)StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("r", "merchant.level." + villagerData.level(), (long)3150129677201643955L, (long)l26), (long)3212869954062395173L, (long)l26));
                                                            } else {
                                                                callSite = StringDecryptor.a("\u00fd", (Object)abstractVillager.getName(), (long)3161511271941418728L, (long)l26);
                                                            }
                                                            Object[] objectArray6 = new Object[1];
                                                            objectArray6[0] = l12;
                                                            Object[] objectArray7 = new Object[3];
                                                            objectArray7[2] = l10;
                                                            objectArray7[1] = true;
                                                            objectArray7[0] = 1.0;
                                                            q6.a(objectArray6).j(objectArray7);
                                                            Object[] objectArray8 = new Object[1];
                                                            objectArray8[0] = l12;
                                                            Object[] objectArray9 = new Object[3];
                                                            objectArray9[2] = bl2;
                                                            objectArray9[1] = callSite;
                                                            objectArray9[0] = l;
                                                            d22 = q6.a(objectArray8).e(objectArray9);
                                                            Object[] objectArray10 = new Object[1];
                                                            objectArray10[0] = l12;
                                                            Object[] objectArray11 = new Object[2];
                                                            objectArray11[1] = l20;
                                                            objectArray11[0] = bl2;
                                                            d21 = q6.a(objectArray10).g(objectArray11);
                                                            Object[] objectArray12 = new Object[1];
                                                            objectArray12[0] = l12;
                                                            Object[] objectArray13 = new Object[1];
                                                            objectArray13[0] = l23;
                                                            q6.a(objectArray12).n(objectArray13);
                                                            v82 = td_.a(new Object[]{abstractVillager.getUUID()});
                                                            try {
                                                                if (v82 != null) break block89;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw matchException;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw matchException;
                                                            }
                                                            merchantOffers2 = null;
                                                            break block99;
                                                        }
                                                        merchantOffers2 = v82.bJ();
                                                    }
                                                    merchantOffers = merchantOffers2;
                                                    try {
                                                        if (merchantOffers != null) break block90;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    n16 = 0;
                                                    break block100;
                                                }
                                                n16 = merchantOffers.size();
                                            }
                                            n13 = n16;
                                            try {
                                                if (n13 <= 5) break block91;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            n15 = 2;
                                            break block101;
                                        }
                                        n15 = n13 > 0 ? 1 : 0;
                                    }
                                    n12 = n15;
                                    try {
                                        if (n12 != 0) break block92;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    n14 = 0;
                                    break block102;
                                }
                                n14 = (n13 + n12 - 1) / n12;
                            }
                            n11 = n14;
                            stringArray = new String[n13];
                            boolean[] blArray = new boolean[Math.max(n12, 1)];
                            double[] dArray3 = new double[Math.max(n12, 1)];
                            d20 = 0.0;
                            d19 = 0.0;
                            if (n13 > 0) {
                                Object[] objectArray14 = new Object[1];
                                objectArray14[0] = l12;
                                Object[] objectArray15 = new Object[3];
                                objectArray15[2] = l10;
                                objectArray15[1] = true;
                                objectArray15[0] = 0.75;
                                q6.a(objectArray14).j(objectArray15);
                                Object[] objectArray16 = new Object[1];
                                objectArray16[0] = l12;
                                Object[] objectArray17 = new Object[3];
                                objectArray17[2] = bl2;
                                objectArray17[1] = ">";
                                objectArray17[0] = l;
                                d20 = q6.a(objectArray16).e(objectArray17);
                                Object[] objectArray18 = new Object[1];
                                objectArray18[0] = l12;
                                Object[] objectArray19 = new Object[2];
                                objectArray19[1] = l20;
                                objectArray19[0] = bl2;
                                d19 = q6.a(objectArray18).g(objectArray19);
                                for (int i = 0; i < n13; ++i) {
                                    MerchantOffer merchantOffer;
                                    int n17;
                                    block93: {
                                        n17 = i / n11;
                                        merchantOffer = (MerchantOffer)merchantOffers.get(i);
                                        try {
                                            if (merchantOffer.getCostB().isEmpty()) break block93;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        blArray[n17] = true;
                                    }
                                    Object[] objectArray20 = new Object[2];
                                    objectArray20[1] = l24;
                                    objectArray20[0] = merchantOffer.getResult();
                                    stringArray[i] = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray20, (long)3039882709384151410L, (long)l26);
                                    if (stringArray[i] == null) continue;
                                    Object[] objectArray21 = new Object[1];
                                    objectArray21[0] = l12;
                                    Object[] objectArray22 = new Object[3];
                                    objectArray22[2] = bl2;
                                    objectArray22[1] = stringArray[i];
                                    objectArray22[0] = l;
                                    dArray3[n17] = Math.max(dArray3[n17], q6.a(objectArray21).e(objectArray22));
                                }
                                Object[] objectArray23 = new Object[1];
                                objectArray23[0] = l12;
                                Object[] objectArray24 = new Object[1];
                                objectArray24[0] = l23;
                                q6.a(objectArray23).n(objectArray24);
                            }
                            dArray2 = new double[Math.max(n12, 1)];
                            dArray = new double[Math.max(n12, 1)];
                            d18 = 0.0;
                            for (int i = 0; i < n12; d18 += dArray[i] + (i > 0 ? 10.0 : 0.0), ++i) {
                                double d23;
                                double d24;
                                block103: {
                                    block94: {
                                        dArray2[i] = d + (blArray[i] ? 2.0 + d : 0.0);
                                        d24 = dArray2[i] + 3.0 + d20 + 3.0 + d;
                                        try {
                                            if (!(dArray3[i] > 0.0)) break block94;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        d23 = 2.0 + dArray3[i];
                                        break block103;
                                    }
                                    d23 = 0.0;
                                }
                                dArray[i] = d24 + d23;
                            }
                            double d25 = Math.max(d22, d18);
                            double d26 = d21 + (n11 > 0 ? 3.0 + (double)n11 * d10 - 2.0 : 0.0);
                            d17 = -d26;
                            if (!this.al.a().booleanValue()) break block95;
                            d16 = (double)this.an.a(new Object[0]).intValue() + (double)this.ao.a(new Object[0]).intValue() * 0.5;
                            qj_.c(new Object[0]);
                            qj_.a = 0.0f;
                            Object[] objectArray25 = new Object[8];
                            objectArray25[7] = this.am.a(new Object[0]);
                            objectArray25[6] = l15;
                            objectArray25[5] = (double)this.ao.a(new Object[0]).intValue();
                            objectArray25[4] = 15;
                            objectArray25[3] = d26 + d16 * 2.0;
                            objectArray25[2] = d25 + d16 * 2.0;
                            objectArray25[1] = d17 - d16;
                            objectArray25[0] = -d25 / 2.0 - d16;
                            qj_.n(objectArray25);
                            Object[] objectArray26 = new Object[1];
                            objectArray26[0] = l16;
                            qj_.d(objectArray26);
                            qj_.a = 1.0f;
                            try {
                                if (!bl) break block95;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray27 = new Object[1];
                            objectArray27[0] = l17;
                            y.u(objectArray27);
                            qj_.a = 0.0f;
                            Object[] objectArray28 = new Object[1];
                            objectArray28[0] = l14;
                            Object[] objectArray29 = new Object[9];
                            objectArray29[8] = Float.valueOf(1.0f);
                            objectArray29[7] = qx_.a.b.a(objectArray28);
                            objectArray29[6] = (double)this.ao.a(new Object[0]).intValue();
                            objectArray29[5] = 15;
                            objectArray29[4] = d26 + d16 * 2.0;
                            objectArray29[3] = d25 + d16 * 2.0;
                            objectArray29[2] = l18;
                            objectArray29[1] = d17 - d16;
                            objectArray29[0] = -d25 / 2.0 - d16;
                            y.o(objectArray29);
                            if (!(this.aq.a((Object[])new Object[0]).b instanceof qs_)) break block96;
                            Object[] objectArray30 = new Object[2];
                            objectArray30[1] = y;
                            objectArray30[0] = l19;
                            qM.j.h(objectArray30);
                            break block104;
                        }
                        Object[] objectArray31 = new Object[2];
                        objectArray31[1] = y;
                        objectArray31[0] = l19;
                        qM.i.h(objectArray31);
                    }
                    qj_.a = 1.0f;
                }
                Object[] objectArray32 = new Object[1];
                objectArray32[0] = l12;
                Object[] objectArray33 = new Object[2];
                objectArray33[1] = l21;
                objectArray33[0] = 1.0;
                q6.a(objectArray32).k(objectArray33);
                Object[] objectArray34 = new Object[1];
                objectArray34[0] = l12;
                Object[] objectArray35 = new Object[6];
                objectArray35[5] = bl2;
                objectArray35[4] = this.aN.a(new Object[0]);
                objectArray35[3] = d17;
                objectArray35[2] = -d22 / 2.0;
                objectArray35[1] = callSite;
                objectArray35[0] = l11;
                q6.a(objectArray34).i(objectArray35);
                Object[] objectArray36 = new Object[1];
                objectArray36[0] = l12;
                Object[] objectArray37 = new Object[1];
                objectArray37[0] = l23;
                q6.a(objectArray36).n(objectArray37);
                if (n11 > 0) {
                    double d27;
                    MerchantOffer merchantOffer;
                    int n18;
                    int n19;
                    int n20;
                    double d28;
                    d16 = d17 + d21 + 3.0;
                    double d29 = d28 = -d18 / 2.0;
                    for (n20 = 0; n20 < n12; d29 += dArray[n20] + 10.0, ++n20) {
                        for (n19 = 0; n19 < n11 && (n18 = n20 * n11 + n19) < n13; ++n19) {
                            merchantOffer = (MerchantOffer)merchantOffers.get(n18);
                            d27 = d16 + (double)n19 * d10;
                            Object[] objectArray38 = new Object[7];
                            objectArray38[6] = true;
                            objectArray38[5] = Float.valueOf(f);
                            objectArray38[4] = l22;
                            objectArray38[3] = (int)d27;
                            objectArray38[2] = (int)d29;
                            objectArray38[1] = merchantOffer.getCostA();
                            objectArray38[0] = guiGraphicsExtractor;
                            qe_.b(objectArray38);
                            ItemStack itemStack = merchantOffer.getCostB();
                            if (!itemStack.isEmpty()) {
                                Object[] objectArray39 = new Object[7];
                                objectArray39[6] = true;
                                objectArray39[5] = Float.valueOf(f);
                                objectArray39[4] = l22;
                                objectArray39[3] = (int)d27;
                                objectArray39[2] = (int)(d29 + d + 2.0);
                                objectArray39[1] = itemStack;
                                objectArray39[0] = guiGraphicsExtractor;
                                qe_.b(objectArray39);
                            }
                            Object[] objectArray40 = new Object[7];
                            objectArray40[6] = true;
                            objectArray40[5] = Float.valueOf(f);
                            objectArray40[4] = l22;
                            objectArray40[3] = (int)d27;
                            objectArray40[2] = (int)(d29 + dArray2[n20] + 3.0 + d20 + 3.0);
                            objectArray40[1] = merchantOffer.getResult();
                            objectArray40[0] = guiGraphicsExtractor;
                            qe_.b(objectArray40);
                        }
                    }
                    Object[] objectArray41 = new Object[1];
                    objectArray41[0] = l12;
                    Object[] objectArray42 = new Object[2];
                    objectArray42[1] = l21;
                    objectArray42[0] = 0.75;
                    q6.a(objectArray41).k(objectArray42);
                    d29 = d28;
                    for (n20 = 0; n20 < n12; d29 += dArray[n20] + 10.0, ++n20) {
                        for (n19 = 0; n19 < n11 && (n18 = n20 * n11 + n19) < n13; ++n19) {
                            merchantOffer = (MerchantOffer)merchantOffers.get(n18);
                            d27 = d16 + (double)n19 * d10 + (d - d19) / 2.0;
                            Object[] objectArray43 = new Object[1];
                            objectArray43[0] = l12;
                            boolean bl3 = bl2;
                            qv_ qv_2 = merchantOffer.isOutOfStock() ? qx_.f : qx_.d;
                            double d30 = d27;
                            double d31 = d29 + dArray2[n20] + 3.0;
                            String string = ">";
                            Object[] objectArray44 = new Object[6];
                            objectArray44[5] = bl3;
                            objectArray44[4] = qv_2;
                            objectArray44[3] = d30;
                            objectArray44[2] = d31;
                            objectArray44[1] = string;
                            objectArray44[0] = l11;
                            q6.a(objectArray43).i(objectArray44);
                            try {
                                if (stringArray[n18] == null) continue;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray45 = new Object[1];
                            objectArray45[0] = l12;
                            Object[] objectArray46 = new Object[6];
                            objectArray46[5] = bl2;
                            objectArray46[4] = this.aO.a(new Object[0]);
                            objectArray46[3] = d27;
                            objectArray46[2] = d29 + dArray2[n20] + 3.0 + d20 + 3.0 + d + 2.0;
                            objectArray46[1] = stringArray[n18];
                            objectArray46[0] = l11;
                            q6.a(objectArray45).i(objectArray46);
                        }
                    }
                    Object[] objectArray47 = new Object[1];
                    objectArray47[0] = l12;
                    Object[] objectArray48 = new Object[1];
                    objectArray48[0] = l23;
                    q6.a(objectArray47).n(objectArray48);
                }
                tV.f(new Object[]{guiGraphicsExtractor});
            }
            ++n10;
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
    public static void c(Object[] objectArray) {
        double d;
        double d9;
        q6 q62;
        Object object;
        long l;
        long l10;
        long l11;
        GuiGraphicsExtractor guiGraphicsExtractor;
        qv_ qv_2;
        block34: {
            block36: {
                long l12;
                block35: {
                    long l13;
                    long l14;
                    long l15;
                    long l16;
                    long l17;
                    long l18;
                    long l19;
                    block33: {
                        String string = (String)objectArray[0];
                        Vec3 vec3 = (Vec3)objectArray[1];
                        qv_2 = (qv_)objectArray[2];
                        boolean bl = (Boolean)objectArray[3];
                        long l20 = (Long)objectArray[4];
                        float f = ((Float)objectArray[5]).floatValue();
                        GameType gameType = (GameType)objectArray[6];
                        guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[7];
                        long l21 = l20 = bb ^ l20;
                        long l22 = l21 ^ 0x755F09CEE8EFL;
                        l11 = l21 ^ 0x52089C25B278L;
                        long l23 = l21 ^ 0x5A038492F250L;
                        l19 = l21 ^ 0x5AEC85BDA84FL;
                        l12 = l21 ^ 0x1C6A870F7AF2L;
                        l18 = l21 ^ 0x424AF07BF204L;
                        l17 = l21 ^ 0x2BBC498C33FEL;
                        l16 = l21 ^ 0x2BCE959BB25EL;
                        l15 = l21 ^ 0x2C215CAAFF7CL;
                        l14 = l21 ^ 0x7DCE6DDDEB6L;
                        l10 = l21 ^ 0x63C32B65243BL;
                        l = l21 ^ 0x267DA303EEB8L;
                        l13 = l21 ^ 0x216C55EB9F7EL;
                        CallSite callSite = StringDecryptor.a("r", (long)7215177165784641466L, (long)l20);
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = vec3;
                        objectArray2[0] = nR.x.aS;
                        t_.a(objectArray2);
                        CallSite callSite2 = callSite;
                        try {
                            Object[] objectArray3 = new Object[3];
                            objectArray3[2] = l22;
                            objectArray3[1] = nR.x.A;
                            objectArray3[0] = nR.x.aS;
                            if (!tV.a(objectArray3)) {
                                return;
                            }
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = guiGraphicsExtractor;
                        objectArray4[0] = nR.x.aS;
                        tV.c(objectArray4);
                        Object[] objectArray5 = new Object[1];
                        objectArray5[0] = l10;
                        Object[] objectArray6 = new Object[2];
                        objectArray6[1] = l23;
                        objectArray6[0] = (double)nR.x.G.a(new Object[0]);
                        q6.a(objectArray5).k(objectArray6);
                        object = string;
                        if (gameType != null && gameType != GameType.SURVIVAL) {
                            object = "[" + (String)((Object)StringDecryptor.a("\u00fd", (Object)gameType.getShortDisplayName(), (long)7367858740167205640L, (long)l20)) + "] " + string;
                        }
                        try {
                            if (!bl) break block33;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        float f5 = f;
                        if (f5 >= 0.0f) {
                            Object[] objectArray7 = new Object[2];
                            objectArray7[1] = 1;
                            objectArray7[0] = Float.valueOf(f);
                            float f10 = t7.a(objectArray7);
                            String string2 = Float.toString(f10).replace(".0", "");
                            object = (String)object + " " + string2 + " HP";
                        }
                    }
                    Object[] objectArray8 = new Object[1];
                    objectArray8[0] = l10;
                    q62 = q6.a(objectArray8);
                    Object[] objectArray9 = new Object[3];
                    objectArray9[2] = false;
                    objectArray9[1] = object;
                    objectArray9[0] = l13;
                    d9 = q62.e(objectArray9);
                    Object[] objectArray10 = new Object[2];
                    objectArray10[1] = l19;
                    objectArray10[0] = false;
                    d = q62.g(objectArray10);
                    if (!nR.x.al.a().booleanValue()) break block34;
                    double d10 = nR.x.an.a(new Object[0]).intValue();
                    double d11 = d9 + d10 * 2.0;
                    double d12 = d + d10 * 2.0;
                    qj_.c(new Object[0]);
                    qj_.a = 0.0f;
                    Object[] objectArray11 = new Object[8];
                    objectArray11[7] = nR.x.am.a(new Object[0]);
                    objectArray11[6] = l15;
                    objectArray11[5] = (double)nR.x.ao.a(new Object[0]).intValue();
                    objectArray11[4] = 15;
                    objectArray11[3] = d12;
                    objectArray11[2] = d11;
                    objectArray11[1] = -d12 / 2.0;
                    objectArray11[0] = -d11 / 2.0;
                    qj_.n(objectArray11);
                    Object[] objectArray12 = new Object[1];
                    objectArray12[0] = l16;
                    qj_.d(objectArray12);
                    qj_.a = 1.0f;
                    try {
                        if (!nR.x.ap.a().booleanValue()) break block34;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray13 = new Object[1];
                    objectArray13[0] = l17;
                    y.u(objectArray13);
                    qj_.a = 0.0f;
                    Object[] objectArray14 = new Object[1];
                    objectArray14[0] = l14;
                    Object[] objectArray15 = new Object[9];
                    objectArray15[8] = Float.valueOf(1.0f);
                    objectArray15[7] = qx_.a.b.a(objectArray14);
                    objectArray15[6] = (double)nR.x.ao.a(new Object[0]).intValue();
                    objectArray15[5] = 15;
                    objectArray15[4] = d12;
                    objectArray15[3] = d11;
                    objectArray15[2] = l18;
                    objectArray15[1] = -d12 / 2.0;
                    objectArray15[0] = -d11 / 2.0;
                    y.o(objectArray15);
                    if (!(nR.x.aq.a((Object[])new Object[0]).b instanceof qs_)) break block35;
                    Object[] objectArray16 = new Object[2];
                    objectArray16[1] = y;
                    objectArray16[0] = l12;
                    qM.j.h(objectArray16);
                    break block36;
                }
                Object[] objectArray17 = new Object[2];
                objectArray17[1] = y;
                objectArray17[0] = l12;
                qM.i.h(objectArray17);
            }
            qj_.a = 1.0f;
        }
        Object[] objectArray18 = new Object[6];
        objectArray18[5] = (boolean)nR.x.F.a();
        objectArray18[4] = qv_2;
        objectArray18[3] = -d / 2.0;
        objectArray18[2] = -d9 / 2.0;
        objectArray18[1] = object;
        objectArray18[0] = l;
        q62.i(objectArray18);
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l10;
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l11;
        q6.a(objectArray19).n(objectArray20);
        tV.f(new Object[]{guiGraphicsExtractor});
    }
    // removed duplicate method
    // removed duplicate method
    // removed duplicate method
    // removed duplicate method
    // removed duplicate method
    // removed duplicate method
    // removed duplicate method
    // removed duplicate method
    // removed duplicate method
    // removed duplicate method

    static {
        bb = 123088704087724L;
        fb = new HashMap(13);
        x = new nR();
        y = new qj_(dw_.RGBA);
        z = false;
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

