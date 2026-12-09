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
import dev.boze.client.RotationManager;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.a__;
import dev.boze.client.an_;
import dev.boze.client.ao_;
import dev.boze.client.ap_;
import dev.boze.client.aq_;
import dev.boze.client.ar_;
import dev.boze.client.as_;
import dev.boze.client.dE;
import dev.boze.client.dP;
import dev.boze.client.d__;
import dev.boze.client.dx_;
import dev.boze.client.fV;
import dev.boze.client.fY;
import dev.boze.client.g2;
import dev.boze.client.g3;
import dev.boze.client.gH;
import dev.boze.client.gT;
import dev.boze.client.hb_;
import dev.boze.client.j_;
import dev.boze.client.lc_;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixin.LivingEntityAccessor;
import dev.boze.client.mk_;
import dev.boze.client.mw_;
import dev.boze.client.qX;
import dev.boze.client.qs_;
import dev.boze.client.qx_;
import dev.boze.client.r1;
import dev.boze.client.rP;
import dev.boze.client.rt_;
import dev.boze.client.rx_;
import dev.boze.client.s6;
import dev.boze.client.sH;
import dev.boze.client.t6;
import dev.boze.client.tB;
import dev.boze.client.te_;
import dev.boze.client.tr_;
import dev.boze.client.uU;
import dev.boze.client.uW;
import dev.boze.client.uY;
import dev.boze.client.va_;
import dev.boze.client.ww;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Function;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.equine.Llama;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.creaking.Creaking;
import net.minecraft.world.entity.monster.zombie.ZombifiedPiglin;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.projectile.ShulkerBullet;
import net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.minecart.Minecart;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lJ
extends Module
implements j_ {
    public static final lJ x;
    public final ModeOption y;
    private final g3 z;
    public final BooleanOption A;
    public final rt_ B;
    private final FloatOption C;
    private final qX D;
    private final BooleanOption E;
    private final BooleanOption F;
    private final BooleanOption G;
    private final BooleanOption H;
    private final BooleanOption I;
    private final ModeOption J;
    private final DoubleOption K;
    private final DoubleOption L;
    private final DoubleOption M;
    private final BooleanOption N;
    public final BooleanOption O;
    public final FloatOption P;
    private final ModeOption Q;
    private final ModeOption R;
    private final ModeOption S;
    private final ModeOption T;
    private final IntOption U;
    private final ModeOption V;
    private final IntOption W;
    private final ModeOption X;
    public final FloatOption Y;
    private final ModeOption Z;
    private final BooleanOption aa;
    private final BooleanOption ab;
    private final BooleanOption ac;
    private final BooleanOption ad;
    private final rP ae;
    private final BooleanOption af;
    private final BooleanOption ag;
    private final BooleanOption ah;
    private final BooleanOption ai;
    private final BooleanOption aj;
    private final BooleanOption ak;
    private final BooleanOption al;
    private final BooleanOption am;
    private final BooleanOption an;
    private final BooleanOption ao;
    private final BooleanOption ap;
    private final BooleanOption aq;
    private final rx_ ar;
    private final Timer as;
    private final Timer at;
    private boolean au;
    private Entity av;
    private final Timer aw;
    private Entity ax;
    private float[] ay;
    private boolean az;
    private static final long bb;
    private static final Map fb;

    @Override
    public g2 a(Object[] objectArray) {
        return this.z;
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
    @Override
    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x4905FFD882D5L;
        long l12 = l10 ^ 0x1C068FE0AB9BL;
        long l13 = l10 ^ 0x58D8C341E103L;
        CallSite callSite = StringDecryptor.a("r", (long)956418164811864033L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        Object object = this.z.a(objectArray2);
        if (callSite == null) {
            block28: {
                try {
                    if (!object) break block28;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l13;
                return (boolean)StringDecryptor.a("\u00fd", (Object)this.z, (Object)objectArray3, (long)1031018415719669052L, (long)l);
            }
            object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)1008126749063521376L, (long)l);
        }
        if (callSite == null) {
            try {
                if (!object) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            object = this.A.a();
        }
        if (callSite == null) {
            try {
                if (!object) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            lJ lJ2 = this;
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l11;
            object = lJ2.D.a(objectArray4);
        }
        if (!object) return false;
        lJ lJ3 = this;
        if (callSite == null) {
            try {
                if (lJ3.av == null) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            lJ3 = this;
        }
        boolean bl = lJ3.B.a((Object[])new Object[0]).b instanceof qs_;
        if (callSite != null) return bl;
        if (!bl) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean c(Object[] objectArray) {
        lJ lJ2;
        block5: {
            long l = (Long)objectArray[0];
            l = bb ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)2210958378824139786L, (long)l);
            lJ2 = this;
            if (callSite != null) return lJ2.N.a();
            if (lJ2.J.a() == ao_.Off) break block5;
            return false;
        }
        lJ2 = this;
        return lJ2.N.a();
    }

    public lJ() {
        long l;
        long l10 = l = bb ^ 0x6307DD8CF84BL;
        long l11 = l10 ^ 0x2C5A7DB0881L;
        long l12 = l10 ^ 0x1FCB4FCE73E5L;
        long l13 = l10 ^ 0x5D9F674EE751L;
        long l14 = l10 ^ 0x32FB1AFFC59DL;
        long l15 = l10 ^ 0x6B6E51B24CE2L;
        long l16 = l10 ^ 0x60C53EFE57E9L;
        int n = (int)(l16 >>> 32);
        int n10 = (int)(l16 << 32 >>> 48);
        int n11 = (int)(l16 << 48 >>> 48);
        long l17 = l10 ^ 0x420F17F68BA2L;
        long l18 = l10 ^ 0x76782CC8BC47L;
        long l19 = l10 ^ 0x4A35C550B2L;
        super("Aura", "Attacks nearby enemies with sword/axe/hand", ModuleCategory.Combat, l19);
        this.y = new ModeOption("Mode", d__.NCP, "Interaction mode", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x43F793371849L;
                    long l10 = l ^ 0xDAD36A8977DL;
                    Module[] moduleArray = g3.a();
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    bl = lc_.x.b(objectArray);
                    if (moduleArray != null) break block2;
                    if (bl) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.z = new g3(this, l12);
        this.A = new BooleanOption("Render", true, "Render target");
        this.B = new rt_(l11, "Color", qx_.l, "Color for target", (Option)this.A);
        this.C = new FloatOption("Fade", 0.0f, -1.0f, 1.0f, n, 0.05f, "Fade out render\nPositive for upwards\nNegative for downwards\n", (short)n10, this.A, n11);
        this.D = new qX();
        this.E = new BooleanOption("MultiTask", false, "Multi Task");
        this.F = new BooleanOption("Rotate", true, "Rotate");
        this.G = new BooleanOption("Silent", false, "Silent rotate");
        this.H = new BooleanOption("Swing", true, "Swing");
        this.I = new BooleanOption("Test", false, "Test option", () -> false);
        this.J = new ModeOption("Infinite", ao_.Off, "Infinite mode\nUses paper clip exploit to tp to entities and attack them\nThis won't work on most servers with anti-cheats\n - Off: Don't paper clip\n - On: Paper clip to targets\n - Above: Paper clip above targets\n");
        this.K = new DoubleOption("ClipRange", 20.0, 8.0, 600.0, 0.1, "Range for paper clip exploit", () -> {
            long l = bb ^ 0x6B1C4F394E17L;
            boolean bl = this.J.a() != ao_.Off;
            return bl;
        });
        this.L = new DoubleOption("Range", 4.5, 0.5, 6.0, 0.1, "Max range");
        this.M = new DoubleOption("WallsRange", 1.5, 0.5, 6.0, 0.1, "Max range through walls", () -> {
            long l = bb ^ 0x7F517FAB4241L;
            boolean bl = this.J.a() == ao_.Off;
            return bl;
        });
        this.N = new BooleanOption("RayCast", true, "Ray cast look to check if looking at target entity", () -> {
            long l = bb ^ 0x3CB06746DAEAL;
            boolean bl = this.J.a() == ao_.Off;
            return bl;
        });
        this.O = new BooleanOption("YawStep", false, "Slow down rotations");
        this.P = new FloatOption("YawAngle", 0.3f, 0.1f, 1.0f, n, 0.05f, "Maximum angle fraction to rotate by per tick", (short)n10, this.O, n11);
        this.Q = new ModeOption("Target", aq_.Health, "Target algorithm");
        this.R = new ModeOption("Priority", ap_.Lowest, "Target priority");
        this.S = new ModeOption("Delay", an_.Dynamic, "Delay mode");
        this.T = new ModeOption("TPSSync", ar_.Avg, "Sync delay to tick rate", l14, (Option)this.S);
        this.U = new IntOption("Ticks", 5, 0, 50, 1, "Tick delay for hitting enemies", () -> {
            long l = bb ^ 0xA2B94BF84CDL;
            boolean bl = this.S.a() == an_.Tick;
            return bl;
        }, this.S, l13);
        this.V = new ModeOption("AwaitCrits", dE.Off, "Only attack when you can crit\n - Off: Don't wait for crits\n - Normal: Wait for crits when in air\n - Force: Always wait for crits\n - Auto: Automatically jump to crit\n");
        this.W = new IntOption("JumpTicks", 4, 0, 10, 1, "Jump N ticks before cooldown is ready", () -> {
            long l = bb ^ 0xBB23EC50636L;
            Module[] moduleArray = g3.a();
            Enum enum_ = this.V.a();
            if (moduleArray == null) {
                try {
                    if (enum_ != dE.Auto) return false;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                enum_ = this.S.a();
            }
            if (enum_ != an_.Dynamic) return false;
            return true;
        }, this.V, l13);
        this.X = new ModeOption("Swap", dP.Off, "Auto Swap mode\n - Off: Don't auto swap\nHot-bar only modes:\n - Normal: Vanilla swap\n - Silent: Instantaneously swap to weapon and back\nWhole inventory modes (you don't need to keep the weapon in your hot-bar):\n - Alt: Alternative silent swap mode, may work where mode silent is patched\nNote: Whole inventory modes may not work on some servers\n");
        this.Y = new FloatOption("Delay", 10.0f, 0.0f, 20.0f, 1.0f, "Delay to wait after swapping", () -> {
            long l = bb ^ 0x1E217296A55BL;
            boolean bl = this.X.a() == dP.Normal;
            return bl;
        }, l15, this.X);
        this.Z = new ModeOption("Weapon", as_.Sword, "Weapon to swap to", l14, (Option)this.X);
        this.aa = new BooleanOption("OnlyWeapon", false, l17, "Only attack when holding a weapon\nUses Weapon setting above\n", (Option)this.X);
        this.ab = new BooleanOption("PauseBaritone", true, "Pause Baritone if it's pathfinding when fighting", sH::a);
        this.ac = new BooleanOption("DisableOnDeath", true, "Disable when you die");
        this.ad = new BooleanOption("DisableOnTP", true, "Disable when you get teleported");
        this.ae = new rP("Targets", "Entities to target");
        this.af = new BooleanOption("Custom", false, l17, "Manually pick target entities by type instead of the group toggles\n'.set aura entities add <entity>' - Add an entity\n'.set aura entities del <entity>' - Remove an entity\n'.set aura entities list' - List entities\n'.set aura entities clear' - Clear entities\n", (Option)this.ae);
        this.ag = new BooleanOption("Players", true, "Target players", l18, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x6BBCA4FA32AL;
                    Module[] moduleArray = g3.a();
                    bl = this.af.a();
                    if (moduleArray != null) break block2;
                    if (bl) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.ae);
        this.ah = new BooleanOption("Friends", false, "Target friends", l18, () -> {
            long l = bb ^ 0x1037E44816B7L;
            long l10 = l ^ 0x1196F277EAA3L;
            Module[] moduleArray = g3.a();
            boolean bl = this.af.a();
            if (moduleArray != null) return bl;
            try {
                if (!bl) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)8740801652066812783L, (long)l);
            if (callSite != false) return true;
            return false;
        }, this.ae);
        this.ai = new BooleanOption("Villagers", false, "Target villagers", l18, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x2040000CF5BCL;
                    Module[] moduleArray = g3.a();
                    bl = this.af.a();
                    if (moduleArray != null) break block2;
                    if (bl) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.ae);
        this.aj = new BooleanOption("Animals", false, "Target animals", l18, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x703F5750F39L;
                    Module[] moduleArray = g3.a();
                    bl = this.af.a();
                    if (moduleArray != null) break block2;
                    if (bl) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.ae);
        this.ak = new BooleanOption("Monsters", false, "Target monsters", l18, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x32E5C9504372L;
                    Module[] moduleArray = g3.a();
                    bl = this.af.a();
                    if (moduleArray != null) break block2;
                    if (bl) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.ae);
        this.al = new BooleanOption("Neutrals", false, "Attack neutral mobs regardless of aggression state\nWhen off, only attacks neutral mobs that are aggroed\nApplies to pigmen, endermen, iron golems, and wolves\nRequires the corresponding target option (Animals/Monsters) to be enabled\n", l18, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0xF7FDCAB475L;
                    Module[] moduleArray = g3.a();
                    bl = this.af.a();
                    if (moduleArray != null) break block2;
                    if (bl) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.ae);
        this.am = new BooleanOption("ArmorStands", false, "Target armor stands", l18, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x196D1BA24582L;
                    Module[] moduleArray = g3.a();
                    bl = this.af.a();
                    if (moduleArray != null) break block2;
                    if (bl) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.ae);
        this.an = new BooleanOption("Boats", false, "Target boats", l18, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x6B937EA4D5BFL;
                    Module[] moduleArray = g3.a();
                    bl = this.af.a();
                    if (moduleArray != null) break block2;
                    if (bl) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.ae);
        this.ao = new BooleanOption("Minecarts", false, "Target minecarts", l18, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x2247F6ADD27FL;
                    Module[] moduleArray = g3.a();
                    bl = this.af.a();
                    if (moduleArray != null) break block2;
                    if (bl) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.ae);
        this.ap = new BooleanOption("Fireballs", false, "Target Ghast fireballs", l18, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x643E52274318L;
                    Module[] moduleArray = g3.a();
                    bl = this.af.a();
                    if (moduleArray != null) break block2;
                    if (bl) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.ae);
        this.aq = new BooleanOption("Bullets", false, "Target Shulker bullets", l18, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x6C084DB5656BL;
                    Module[] moduleArray = g3.a();
                    bl = this.af.a();
                    if (moduleArray != null) break block2;
                    if (bl) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.ae);
        this.ar = new rx_("Entities", "Entities to target").a(new Object[]{lJ::a});
        this.as = new Timer();
        this.at = new Timer();
        this.aw = new Timer();
        this.ax = null;
        this.ay = null;
        this.az = false;
        this.j(new Object[]{new Option[]{this.A, this.B, this.C, this.D.a, this.z.e, this.z.f, this.z.g, this.z.h.a}});
        this.D.b(new Object[]{this.A});
        this.z.h.b(new Object[]{this.z.e});
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=45)
    public void a(RotationEvent rotationEvent) {
        block60: {
            block59: {
                Module[] moduleArray;
                long l;
                long l10;
                long l11;
                long l12;
                block57: {
                    long l13 = l12 = bb ^ 0x40E06256B2B4L;
                    long l14 = l13 ^ 0x7B76B9035A37L;
                    long l15 = l13 ^ 0x38A6C7A87B78L;
                    long l16 = l13 ^ 0x4C33221F7764L;
                    long l17 = l13 ^ 0x3ABBA324A521L;
                    long l18 = l13 ^ 0x4F07B4CBEF45L;
                    l11 = l13 ^ 0x7108EF27C2L;
                    l10 = l13 ^ 0x76EDF01ECA51L;
                    l = l13 ^ 0x4BBA4B3B8DE4L;
                    moduleArray = g3.a();
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l15;
                    boolean bl = this.z.a(objectArray);
                    if (moduleArray == null) {
                        if (bl) {
                            return;
                        }
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = (boolean)this.F.a();
                        objectArray2[1] = l14;
                        objectArray2[0] = ((d__)this.y.a()).interactMode;
                        bl = rotationEvent.b(objectArray2);
                    }
                    if (moduleArray == null) {
                        if (bl) {
                            return;
                        }
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l17;
                        bl = mk_.b(objectArray3);
                    }
                    if (moduleArray == null) {
                        if (bl) {
                            return;
                        }
                        Object[] objectArray4 = new Object[1];
                        objectArray4[0] = l18;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-2465670848648315787L, (long)l12);
                        bl = this.F.a();
                    }
                    if (!bl) return;
                    lJ lJ2 = this;
                    if (moduleArray == null) {
                        try {
                            if (lJ2.ay == null) return;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        lJ2 = this;
                    }
                    if (moduleArray == null) {
                        try {
                            Object[] objectArray5 = new Object[2];
                            objectArray5[1] = lJ.l.player.getMainHandItem().getItem();
                            objectArray5[0] = l16;
                            if (StringDecryptor.a("\u00fd", (Object)lJ2, (Object)objectArray5, (long)-2470141165002736629L, (long)l12) != false) break block57;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        lJ2 = this;
                    }
                    if (moduleArray == null) {
                        try {
                            if (lJ2.X.a() == dP.Off) return;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        lJ2 = this;
                    }
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = l11;
                    if (StringDecryptor.a("\u00fd", (Object)lJ2, (Object)objectArray6, (long)-2325583060252643382L, (long)l12) == -1) return;
                }
                ItemStack itemStack = lJ.l.player.getMainHandItem();
                lJ lJ3 = this;
                if (moduleArray == null) {
                    if (lJ3.X.a() != dP.Off) {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l11;
                        CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-2325583060252643382L, (long)l12);
                        if (callSite != -1) {
                            itemStack = lJ.l.player.getInventory().getItem((int)callSite);
                        }
                    }
                    lJ3 = this;
                }
                boolean bl = lJ3.G.a();
                if (moduleArray == null) {
                    block58: {
                        try {
                            if (!bl) break block58;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray = new Object[3];
                        objectArray[2] = itemStack;
                        objectArray[1] = Float.valueOf(0.95f);
                        objectArray[0] = l10;
                        CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-2334819745835014898L, (long)l12);
                        if (callSite != false) break block58;
                        Object[] objectArray7 = new Object[2];
                        objectArray7[1] = 70.0;
                        objectArray7[0] = l;
                        boolean bl2 = this.aw.a(objectArray7);
                        if (bl2) {
                            return;
                        }
                    }
                    bl = this.O.a();
                }
                if (!bl) break block59;
                float f = Mth.wrapDegrees(this.ay[0] - ((ClientPlayerEntityAccessor)((Object)lJ.l.player)).getLastYawClient());
                if (moduleArray != null) break block60;
                try {
                    if (!(Math.abs(f) > 180.0f * this.P.a(new Object[0]).floatValue())) break block59;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.ay[0] = ((ClientPlayerEntityAccessor)((Object)lJ.l.player)).getLastYawClient() + f * (180.0f * this.P.a(new Object[0]).floatValue() / Math.abs(f));
            }
            rotationEvent.b(new Object[]{true});
            rotationEvent.e = this.ay[0];
        }
        rotationEvent.f = this.ay[1];
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=45)
    public void a(hb_ hb_2) {
        block6: {
            long l;
            long l10 = l = bb ^ 0x4959950212AAL;
            long l11 = l10 ^ 0x311F30FCDB66L;
            long l12 = l10 ^ 0x1A79647B576FL;
            Module[] moduleArray = g3.a();
            g3 g32 = this.z;
            if (moduleArray == null) {
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l11;
                    if (!g32.a(objectArray)) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                g32 = this.z;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l12;
            objectArray[0] = hb_2;
            g32.f(objectArray);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=45)
    public void a(gH gH2) {
        Object object;
        long l;
        long l10;
        block30: {
            long l11 = l10 = bb ^ 0x788B4DE635B1L;
            l = l11 ^ 0x47244F31A798L;
            long l12 = l11 ^ 0xCDE818FC7DL;
            long l13 = l11 ^ 0x9C4F4B603ACL;
            long l14 = l11 ^ 0x2D08C942224L;
            long l15 = l11 ^ 0x47A9F22DAE9FL;
            Module[] moduleArray = g3.a();
            Object[] objectArray = new Object[1];
            objectArray[0] = l14;
            boolean bl = mk_.b(objectArray);
            if (moduleArray == null) {
                if (bl) {
                    return;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l12;
                bl = this.z.a(objectArray2);
            }
            if (bl) {
                try {
                    if (gH2.b != a__.Vanilla) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = gH2;
                objectArray3[0] = l15;
                this.z.i(objectArray3);
                return;
            }
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = (boolean)this.F.a();
            objectArray4[1] = this.I.a().booleanValue() ? a__.Vanilla : a__.Sequential;
            objectArray4[0] = l13;
            object = gH2.b(objectArray4);
            if (moduleArray != null) return;
            try {
                if (!object) break block30;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (this.I.a() == false) return;
            if (gH2.b != a__.Sequential) return;
            lJ lJ2 = this;
            if (lJ2.ax == null) return;
            lJ.l.player.connection.send(new ServerboundAttackPacket(this.av.getId()));
            if (this.H.a().booleanValue()) {
                lJ.l.player.swing(InteractionHand.MAIN_HAND);
            }
            this.ax = null;
            System.out.println("2nd-attacking entity");
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)6361666485726123503L, (long)l10);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gT gT2) {
        block22: {
            long l;
            long l10 = l = bb ^ 0x436BCB1CD457L;
            long l11 = l10 ^ 0xB8A8AA1168AL;
            long l12 = l10 ^ 0x3B2D6EE21D9BL;
            long l13 = l10 ^ 0x6FFC33A5075DL;
            long l14 = l10 ^ 0x4831E271EB07L;
            Module[] moduleArray = g3.a();
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            boolean bl = this.z.a(objectArray);
            if (moduleArray == null) {
                block21: {
                    try {
                        if (!bl) break block21;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = gT2;
                    objectArray2[0] = l13;
                    this.z.j(objectArray2);
                    return;
                }
                bl = this.A.a();
            }
            if (bl) {
                lJ lJ2 = this;
                if (moduleArray == null) {
                    try {
                        if (lJ2.av == null) break block22;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    lJ2 = this;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = 2500.0;
                objectArray3[0] = l14;
                if (!lJ2.aw.a(objectArray3)) {
                    AABB aABB;
                    double d = Mth.lerp((double)gT2.e, this.av.xOld, this.av.getX()) - this.av.getX();
                    double d9 = Mth.lerp((double)gT2.e, this.av.yOld, this.av.getY()) - this.av.getY();
                    double d10 = Mth.lerp((double)gT2.e, this.av.zOld, this.av.getZ()) - this.av.getZ();
                    AABB aABB2 = aABB = this.av.getBoundingBox();
                    if (moduleArray == null) {
                        try {
                            if (aABB2 == null) break block22;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        aABB2 = new AABB(d + aABB.minX, d9 + aABB.minY, d10 + aABB.minZ, d + aABB.maxX, d9 + aABB.maxY, d10 + aABB.maxZ);
                    }
                    AABB aABB3 = aABB2;
                    Object[] objectArray4 = new Object[7];
                    objectArray4[6] = 0;
                    objectArray4[5] = Float.valueOf(this.C.a(new Object[0]).floatValue());
                    objectArray4[4] = dx_.Full;
                    objectArray4[3] = this.B.a(new Object[0]);
                    objectArray4[2] = l11;
                    objectArray4[1] = aABB3;
                    objectArray4[0] = gT2;
                    this.D.k(objectArray4);
                }
            }
        }
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringDecryptor.a("\u00fd", (Object)this.z, (Object)new Object[0], (long)-497017525392325422L, (long)l);
    }

    public boolean d(Object[] objectArray) {
        return this.au;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        long l;
        block10: {
            long l10;
            long l11 = l10 = bb ^ 0x600B9F8268B5L;
            l = l11 ^ 0x5BD59428D116L;
            long l12 = l11 ^ 0x7ADE647C0106L;
            Module[] moduleArray = g3.a();
            try {
                if (!this.au) break block10;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l12;
            objectArray[0] = "resume";
            sH.a(objectArray);
        }
        this.au = false;
        this.ay = null;
        if (this.az) {
            lJ.l.options.keyJump.setDown(false);
            this.az = false;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        this.z.d(objectArray);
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
    public void a(fV fV2) {
        long l;
        long l10;
        block21: {
            long l11;
            long l12 = l11 = bb ^ 0x44FD959E1C1AL;
            l10 = l12 ^ 0x49726293744AL;
            l = l12 ^ 0xC3A2FE2B937L;
            long l13 = l12 ^ 0x3CBB3060D5D6L;
            long l14 = l12 ^ 0x552E73E2D28EL;
            Module[] moduleArray = g3.a();
            g3 g32 = this.z;
            if (moduleArray == null) {
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l13;
                    if (!g32.a(objectArray)) break block21;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                g32 = this.z;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = fV2;
            objectArray[0] = l14;
            g32.h(objectArray);
            return;
        }
        Packet packet = fV2.c;
        try {
            if (!(packet instanceof ClientboundPlayerPositionPacket)) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        ClientboundPlayerPositionPacket clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet;
        try {
            if (this.ad.a() == false) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        if (!r1.a(objectArray)) return;
        if (!clientboundPlayerPositionPacket.relatives().contains((Object)Relative.X)) return;
        if (!(lJ.l.player.position().distanceTo(clientboundPlayerPositionPacket.change().position()) > lc_.x.I.a(new Object[0]))) return;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        this.m(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fY fY2) {
        block17: {
            long l;
            long l10 = l = bb ^ 0x65C4A857A27AL;
            long l11 = l10 ^ 0x684B5F5ACA2AL;
            long l12 = l10 ^ 0x1D820DA96BB6L;
            long l13 = l10 ^ 0x577A810C20BAL;
            Module[] moduleArray = g3.a();
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            boolean bl = this.z.a(objectArray);
            if (moduleArray == null) {
                block16: {
                    try {
                        if (!bl) break block16;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = fY2;
                    objectArray2[0] = l13;
                    this.z.g(objectArray2);
                    return;
                }
                bl = fY2.d instanceof DeathScreen;
            }
            if (moduleArray == null) {
                try {
                    if (!bl) break block17;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                lJ lJ2 = this;
                bl = lJ2.ac.a();
            }
            if (bl) {
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l11;
                this.m(objectArray3);
            }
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
    private boolean e(Object[] objectArray) {
        Object var34_21 = null;
        Object object;
        Vec3 vec3;
        boolean bl;
        Object object2;
        double d;
        long l;
        long l10;
        block118: {
            block117: {
                Object object3;
                long l11;
                block116: {
                    Object object4;
                    long l12;
                    long l13;
                    long l14;
                    long l15;
                    block115: {
                        long l16;
                        block114: {
                            l15 = (Long)objectArray[0];
                            long l17 = l15 = bb ^ l15;
                            long l18 = l17 ^ 0x6A16D9373EDFL;
                            long l19 = l17 ^ 0xD682B550D9BL;
                            l10 = l17 ^ 0x56259DAA9044L;
                            long l20 = l17 ^ 0x3470D83B913FL;
                            l16 = l17 ^ 0x6BB4D29C6E6AL;
                            l11 = l17 ^ 0x52255C60758EL;
                            l14 = l17 ^ 0x68FB81F0A919L;
                            l13 = l17 ^ 0x1D282A6D83F9L;
                            l = l17 ^ 0x25D64E96B917L;
                            long l21 = l17 ^ 0x5C41AC62E395L;
                            long l22 = l17 ^ 0x4214E0437E3BL;
                            l12 = l17 ^ 0x31F043DB92AFL;
                            CallSite callSite = StringDecryptor.a("r", (long)-7778088030464897366L, (long)l15);
                            try {
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = l18;
                                objectArray2[0] = (boolean)this.E.a();
                                if (StringDecryptor.a("r", (Object)objectArray2, (long)-7674544412783212294L, (long)l15) != false) {
                                    return false;
                                }
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (this.av == null) {
                                return false;
                            }
                            Vec3 vec32 = lJ.l.player.getEyePosition();
                            d = vec32.distanceTo(this.av.getEyePosition());
                            try {
                                if (((d__)this.y.a()).interactMode != RotationMode.Grim) break block114;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            try {
                                if (!this.F.a().booleanValue()) break block114;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l21;
                            CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-7576700600800425513L, (long)l15);
                            if (callSite2 != false) {
                                Object[] objectArray4 = new Object[1];
                                objectArray4[0] = l19;
                                Object[] objectArray5 = new Object[1];
                                objectArray5[0] = l20;
                                Vec3 vec33 = RotationManager.a(objectArray4).scale((double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-7624020816190301025L, (long)l15));
                                object4 = vec32.add(vec33);
                                Object[] objectArray6 = new Object[1];
                                objectArray6[0] = l22;
                                if (d > StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)-7537242966548781020L, (long)l15)) {
                                    var34_21 = lJ.l.player.getBoundingBox().expandTowards(vec33).inflate(1.0, 1.0, 1.0);
                                    Object[] objectArray7 = new Object[1];
                                    objectArray7[0] = l20;
                                    object2 = ProjectileUtil.getEntityHitResult(lJ.l.player, vec32, (Vec3)object4, var34_21, entity -> {
                                        long l = bb ^ 0x1D0D658BAAE3L;
                                        Module[] moduleArray = g3.a();
                                        boolean bl = entity.isSpectator();
                                        if (moduleArray == null) {
                                            try {
                                                if (bl) return false;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            bl = entity.isPickable();
                                        }
                                        if (moduleArray != null) return bl;
                                        if (!bl) return false;
                                        return true;
                                    }, (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)-7624020816190301025L, (long)l15));
                                    try {
                                        if (object2 == null) {
                                            return false;
                                        }
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    if (((EntityHitResult)object2).getEntity() != this.av) {
                                        return false;
                                    }
                                } else {
                                    var34_21 = this.av.getBoundingBox();
                                    try {
                                        if (!var34_21.intersects(vec32, (Vec3)object4)) {
                                            return false;
                                        }
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                }
                            }
                        }
                        object3 = -1;
                        object4 = lJ.l.player.getMainHandItem();
                        if (this.X.a() != dP.Off) {
                            Object[] objectArray8 = new Object[1];
                            objectArray8[0] = l16;
                            object3 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)-7633120594324953502L, (long)l15);
                            if (object3 != -1) {
                                object4 = lJ.l.player.getInventory().getItem((int)object3);
                            }
                            if (lJ.l.player.getInventory().getSelectedSlot() != object3) {
                                Object object5;
                                try {
                                    object5 = object3;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (object5 == -1) break block115;
                                lJ lJ2 = this;
                                if (lJ2.X.a() == dP.Normal) {
                                    Object[] objectArray9 = new Object[5];
                                    objectArray9[4] = l11;
                                    objectArray9[3] = object3;
                                    objectArray9[2] = (dP)this.X.a();
                                    objectArray9[1] = 23;
                                    objectArray9[0] = this;
                                    tB.e(objectArray9);
                                    object3 = -1;
                                }
                            }
                        }
                    }
                    Object[] objectArray10 = new Object[3];
                    objectArray10[2] = object4;
                    objectArray10[1] = Float.valueOf(1.0f);
                    objectArray10[0] = l13;
                    if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray10, (long)-7624200500612895578L, (long)l15) == false) {
                        return false;
                    }
                    if (this.ab.a().booleanValue()) {
                        boolean bl2;
                        try {
                            Object[] objectArray11 = new Object[1];
                            objectArray11[0] = l14;
                            bl2 = sH.b(objectArray11);
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (!bl2) break block116;
                        boolean bl3 = this.au;
                        if (bl3) break block116;
                        Object[] objectArray12 = new Object[2];
                        objectArray12[1] = l12;
                        objectArray12[0] = "pause";
                        sH.a(objectArray12);
                        this.au = true;
                    }
                }
                bl = false;
                try {
                    if (object3 == -1) break block117;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (((dP)this.X.a()).swapBack) {
                    Object[] objectArray13 = new Object[5];
                    objectArray13[4] = l11;
                    objectArray13[3] = object3;
                    objectArray13[2] = (dP)this.X.a();
                    objectArray13[1] = 23;
                    objectArray13[0] = this;
                    if (!tB.e(objectArray13)) {
                        return false;
                    }
                    bl = true;
                }
            }
            object2 = lJ.l.player.blockPosition();
            vec3 = lJ.l.player.position();
            try {
                if (this.J.a() == ao_.Off) break block118;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (d > this.L.a(new Object[0])) {
                object = BlockPos.containing(this.av.position()).below();
                Vec3 vec34 = new Vec3((double)((Vec3i)object).getX() + 0.5, (double)((Vec3i)object).getY() + (this.J.a() == ao_.Above ? 3.0 : 1.0), (double)((Vec3i)object).getZ() + 0.5);
                BlockHitResult blockHitResult = new BlockHitResult(vec34, Direction.UP, (BlockPos)object, false);
                Object[] objectArray14 = new Object[3];
                objectArray14[2] = false;
                objectArray14[1] = l10;
                objectArray14[0] = blockHitResult;
                te_.b(objectArray14);
            }
        }
        if (this.av == mw_.x.E) {
            lJ.l.player.attack(this.av);
        } else {
            lJ.l.player.connection.send(new ServerboundAttackPacket(this.av.getId()));
            if (this.I.a().booleanValue()) {
                this.ax = this.av;
            }
        }
        if (this.J.a() != ao_.Off) {
            double d9;
            try {
                double d10 = d - this.L.a(new Object[0]);
                d9 = d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (d9 > 0) {
                object = new BlockHitResult(vec3, Direction.UP, (BlockPos)object2, false);
                Object[] objectArray15 = new Object[3];
                objectArray15[2] = true;
                objectArray15[1] = l10;
                objectArray15[0] = object;
                te_.b(objectArray15);
            }
        }
        this.at.a(new Object[0]);
        this.aw.a(new Object[0]);
        if (this.H.a().booleanValue()) {
            lJ.l.player.swing(InteractionHand.MAIN_HAND);
        }
        lJ.l.player.resetAttackStrengthTicker();
        if (!bl) return true;
        Object[] objectArray16 = new Object[2];
        objectArray16[1] = l;
        objectArray16[0] = this;
        tB.i(objectArray16);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean f(Object[] objectArray) {
        Object[] objectArray2;
        int n;
        block89: {
            Object[] objectArray3;
            block90: {
                block82: {
                    CallSite callSite;
                    Object[] objectArray4;
                    lJ lJ2;
                    float f;
                    long l;
                    block78: {
                        float f5;
                        long l10;
                        ItemStack itemStack;
                        block79: {
                            block86: {
                                ar_ ar_2;
                                Enum enum_;
                                block87: {
                                    block88: {
                                        Object[] objectArray5;
                                        long l11;
                                        block83: {
                                            block84: {
                                                block85: {
                                                    lJ lJ3;
                                                    long l12;
                                                    block77: {
                                                        block76: {
                                                            lJ lJ4;
                                                            long l13;
                                                            block81: {
                                                                Object object;
                                                                block80: {
                                                                    Object[] objectArray6;
                                                                    long l14;
                                                                    block73: {
                                                                        block74: {
                                                                            block75: {
                                                                                l = (Long)objectArray[0];
                                                                                f = ((Float)objectArray[1]).floatValue();
                                                                                itemStack = (ItemStack)objectArray[2];
                                                                                long l15 = l = bb ^ l;
                                                                                l12 = l15 ^ 0x68BB5D674EA7L;
                                                                                l14 = l15 ^ 0x2E5468F3D400L;
                                                                                l10 = l15 ^ 0xB85CF772CC8L;
                                                                                l13 = l15 ^ 0x29DD01D72E80L;
                                                                                l11 = l15 ^ 0x6981EADC319AL;
                                                                                objectArray3 = StringDecryptor.a("r", (long)9134047196431508582L, (long)l);
                                                                                Object object2 = this.av instanceof LargeFireball;
                                                                                if (objectArray3 == null) {
                                                                                    block72: {
                                                                                        try {
                                                                                            if (object2) break block72;
                                                                                        }
                                                                                        catch (MatchException matchException) {
                                                                                            throw matchException;
                                                                                        }
                                                                                        catch (MatchException matchException) {
                                                                                            throw matchException;
                                                                                        }
                                                                                        object = this.av instanceof ShulkerBullet;
                                                                                        objectArray6 = objectArray3;
                                                                                        if (l <= 0L) break block73;
                                                                                        if (objectArray6 != null) break block74;
                                                                                        if (!object) break block75;
                                                                                    }
                                                                                    Object[] objectArray7 = new Object[2];
                                                                                    objectArray7[1] = itemStack.getItem();
                                                                                    objectArray7[0] = l14;
                                                                                    object2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)9141227342354292591L, (long)l);
                                                                                }
                                                                                Object[] objectArray8 = objectArray3;
                                                                                if (l >= 0L) {
                                                                                    if (objectArray8 == null) {
                                                                                        try {
                                                                                            if (!object2) return false;
                                                                                        }
                                                                                        catch (MatchException matchException) {
                                                                                            throw matchException;
                                                                                        }
                                                                                        catch (MatchException matchException) {
                                                                                            throw matchException;
                                                                                        }
                                                                                        Object[] objectArray9 = new Object[2];
                                                                                        objectArray9[1] = (double)(this.Y.a(new Object[0]).floatValue() * 50.0f * f);
                                                                                        objectArray9[0] = l13;
                                                                                        object2 = this.as.a(objectArray9);
                                                                                    }
                                                                                    objectArray8 = objectArray3;
                                                                                }
                                                                                if (objectArray8 != null) return object2;
                                                                                if (!object2) return false;
                                                                                return true;
                                                                            }
                                                                            Object[] objectArray10 = new Object[2];
                                                                            objectArray10[1] = (double)(this.Y.a(new Object[0]).floatValue() * 50.0f * f);
                                                                            objectArray10[0] = l13;
                                                                            object = this.as.a(objectArray10);
                                                                        }
                                                                        if (l < 0L) break block80;
                                                                        objectArray6 = objectArray3;
                                                                    }
                                                                    if (objectArray6 != null) break block80;
                                                                    try {
                                                                        if (!object) {
                                                                            return false;
                                                                        }
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw matchException;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw matchException;
                                                                    }
                                                                    lJ4 = this;
                                                                    if (l < 0L) break block81;
                                                                    Object[] objectArray11 = new Object[2];
                                                                    objectArray11[1] = itemStack.getItem();
                                                                    objectArray11[0] = l14;
                                                                    object = StringDecryptor.a("\u00fd", (Object)lJ4, (Object)objectArray11, (long)9141227342354292591L, (long)l);
                                                                }
                                                                if (l <= 0L) return object;
                                                                if (!object) {
                                                                    return false;
                                                                }
                                                                lJ4 = this;
                                                            }
                                                            try {
                                                                if (lJ4.S.a() != an_.Tick) break block76;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw matchException;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw matchException;
                                                            }
                                                            lJ3 = this;
                                                            if (l < 0L) break block77;
                                                            Object[] objectArray12 = new Object[2];
                                                            objectArray12[1] = (double)((float)this.U.a(new Object[0]).intValue() * 50.0f * f);
                                                            objectArray12[0] = l13;
                                                            if (!lJ3.at.a(objectArray12)) {
                                                                return false;
                                                            }
                                                        }
                                                        lJ3 = this;
                                                    }
                                                    if (lJ3.S.a() != an_.Dynamic) break block82;
                                                    f5 = 0.0f;
                                                    enum_ = this.T.a();
                                                    ar_2 = ar_.Avg;
                                                    objectArray5 = objectArray3;
                                                    if (l <= 0L) break block83;
                                                    if (objectArray5 != null) break block84;
                                                    if (enum_ != ar_2) break block85;
                                                    Object[] objectArray13 = new Object[1];
                                                    objectArray13[0] = l12;
                                                    f5 = 20.0f - uY.a(objectArray13);
                                                    break block86;
                                                }
                                                enum_ = this.T.a();
                                                ar_2 = ar_.Min;
                                            }
                                            objectArray5 = objectArray3;
                                        }
                                        if (objectArray5 != null) break block87;
                                        if (enum_ != ar_2) break block88;
                                        Object[] objectArray14 = new Object[1];
                                        objectArray14[0] = l11;
                                        f5 = 20.0f - uY.b(objectArray14);
                                        if (l > 0L) break block86;
                                    }
                                    try {
                                        lJ2 = this;
                                        objectArray4 = objectArray3;
                                        if (l <= 0L) break block78;
                                        if (objectArray4 != null) break block79;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    enum_ = lJ2.T.a();
                                    ar_2 = ar_.Last;
                                }
                                if (enum_ == ar_2) {
                                    f5 = 20.0f - uY.d(new Object[0]);
                                }
                            }
                            lJ2 = this;
                        }
                        Object[] objectArray15 = new Object[3];
                        objectArray15[2] = itemStack;
                        objectArray15[1] = l10;
                        objectArray4 = objectArray15;
                        objectArray15[0] = Float.valueOf(-f5);
                    }
                    n = (callSite = StringDecryptor.a("\u00fd", (Object)lJ2, (Object)objectArray4, (long)9064369052625035277L, (long)l) - f) == 0 ? 0 : (callSite < 0 ? -1 : 1);
                    objectArray2 = objectArray3;
                    if (l < 0L) break block89;
                    if (objectArray2 == null) {
                        try {
                            if (n < 0) {
                                return false;
                            }
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                    }
                    break block90;
                }
                n = ((dE)this.V.a()).a(new Object[0]);
            }
            objectArray2 = objectArray3;
        }
        if (objectArray2 != null) return n != 0;
        try {
            if (n == false) return true;
            return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
    }

    // removed duplicate method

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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean a(EntityType entityType) {
        long l;
        long l10 = l = bb ^ 0xD9EAAD9DCEL;
        long l11 = l10 ^ 0x3C400E9236D2L;
        long l12 = l10 ^ 0x4A596381F9E5L;
        Module[] moduleArray = g3.a();
        EntityType entityType2 = entityType;
        EntityType<Entity> entityType3 = EntityTypes.PLAYER;
        if (moduleArray == null) {
            try {
                if (entityType2 == entityType3) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            entityType2 = entityType;
            entityType3 = EntityTypes.VILLAGER;
        }
        if (moduleArray == null) {
            try {
                if (entityType2 == entityType3) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            entityType2 = entityType;
            entityType3 = EntityTypes.ARMOR_STAND;
        }
        if (moduleArray == null) {
            try {
                if (entityType2 == entityType3) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            entityType2 = entityType;
            entityType3 = EntityTypes.FIREBALL;
        }
        if (moduleArray == null) {
            try {
                if (entityType2 == entityType3) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            entityType2 = entityType;
            entityType3 = EntityTypes.SHULKER_BULLET;
        }
        if (entityType2 == entityType3) return true;
        boolean bl = uU.e(new Object[]{entityType});
        if (moduleArray != null) return bl;
        try {
            if (bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        boolean bl2 = uU.f(new Object[]{entityType});
        if (bl2) return true;
        Object[] objectArray = new Object[2];
        objectArray[1] = l12;
        objectArray[0] = entityType;
        boolean bl3 = uU.c(objectArray);
        if (bl3) return true;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l11;
        objectArray2[0] = entityType;
        boolean bl4 = uU.d(objectArray2);
        if (bl4) return true;
        return false;
    }

    private boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = bb ^ l) ^ 0x5B48B40F808AL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = EntityTypes.PLAYER;
        return this.ar.i(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean h(Object[] objectArray) {
        CallSite callSite;
        Object object;
        CallSite callSite2;
        long l;
        long l10;
        Entity entity;
        block200: {
            block201: {
                CallSite callSite3;
                long l11;
                block217: {
                    block205: {
                        block197: {
                            CallSite callSite4;
                            PathfinderMob pathfinderMob;
                            block216: {
                                block214: {
                                    block215: {
                                        CallSite callSite5;
                                        block213: {
                                            block211: {
                                                block212: {
                                                    CallSite callSite6;
                                                    long l12;
                                                    block210: {
                                                        block208: {
                                                            block209: {
                                                                CallSite callSite7;
                                                                block207: {
                                                                    block198: {
                                                                        block206: {
                                                                            CallSite callSite8;
                                                                            long l13;
                                                                            long l14;
                                                                            long l15;
                                                                            block204: {
                                                                                block202: {
                                                                                    block203: {
                                                                                        entity = (Entity)objectArray[0];
                                                                                        l10 = (Long)objectArray[1];
                                                                                        long l16 = l10 = bb ^ l10;
                                                                                        long l17 = l16 ^ 0x4EDBC6B5F1A0L;
                                                                                        l = l16 ^ 0x485D0DCC7B6CL;
                                                                                        l15 = l16 ^ 0x4193BC4387B8L;
                                                                                        l11 = l16 ^ 0x21615730BF67L;
                                                                                        l14 = l16 ^ 0x30679A366C12L;
                                                                                        l12 = l16 ^ 0x36FAF08DCDEDL;
                                                                                        l13 = l16 ^ 0x9D1575D3C5L;
                                                                                        callSite2 = StringDecryptor.a("r", (long)-6233883488949488680L, (long)l10);
                                                                                        Object[] objectArray2 = new Object[2];
                                                                                        objectArray2[1] = entity;
                                                                                        objectArray2[0] = l17;
                                                                                        object = StringDecryptor.a("r", (Object)objectArray2, (long)-6337839543512483905L, (long)l10);
                                                                                        if (callSite2 == null) {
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
                                                                                            object = entity instanceof Creaking;
                                                                                        }
                                                                                        if (callSite2 != null) break block202;
                                                                                        if (object == false) break block203;
                                                                                        pathfinderMob = (Creaking)entity;
                                                                                        object = ((Creaking)pathfinderMob).isHeartBound();
                                                                                        callSite8 = callSite2;
                                                                                        if (l10 < 0L) break block204;
                                                                                        if (callSite8 == null) {
                                                                                            try {
                                                                                                if (object != false) {
                                                                                                    return false;
                                                                                                }
                                                                                            }
                                                                                            catch (MatchException matchException) {
                                                                                                throw matchException;
                                                                                            }
                                                                                            catch (MatchException matchException) {
                                                                                                throw matchException;
                                                                                            }
                                                                                        }
                                                                                        break block202;
                                                                                    }
                                                                                    object = this.af.a();
                                                                                }
                                                                                callSite8 = callSite2;
                                                                            }
                                                                            if (l10 >= 0L) {
                                                                                if (callSite8 == null) {
                                                                                    block190: {
                                                                                        CallSite callSite9;
                                                                                        boolean bl;
                                                                                        block191: {
                                                                                            block192: {
                                                                                                block193: {
                                                                                                    Entity entity2;
                                                                                                    block194: {
                                                                                                        try {
                                                                                                            if (object == false) break block190;
                                                                                                        }
                                                                                                        catch (MatchException matchException) {
                                                                                                            throw matchException;
                                                                                                        }
                                                                                                        catch (MatchException matchException) {
                                                                                                            throw matchException;
                                                                                                        }
                                                                                                        bl = entity instanceof Player;
                                                                                                        callSite9 = callSite2;
                                                                                                        if (l10 < 0L) break block191;
                                                                                                        if (callSite9 != null) break block192;
                                                                                                        if (!bl) break block193;
                                                                                                        entity2 = entity;
                                                                                                        if (l10 < 0L || callSite2 != null) break block194;
                                                                                                        if (entity2 == lJ.l.player) {
                                                                                                            return false;
                                                                                                        }
                                                                                                        entity2 = entity;
                                                                                                    }
                                                                                                    Object object2 = ((Player)entity2).isCreative();
                                                                                                    CallSite callSite10 = callSite2;
                                                                                                    if (l10 >= 0L) {
                                                                                                        if (callSite10 == null) {
                                                                                                            try {
                                                                                                                if (object2) {
                                                                                                                    return false;
                                                                                                                }
                                                                                                            }
                                                                                                            catch (MatchException matchException) {
                                                                                                                throw matchException;
                                                                                                            }
                                                                                                            catch (MatchException matchException) {
                                                                                                                throw matchException;
                                                                                                            }
                                                                                                            object2 = entity instanceof ww;
                                                                                                        }
                                                                                                        callSite10 = callSite2;
                                                                                                    }
                                                                                                    if (l10 >= 0L) {
                                                                                                        if (callSite10 == null) {
                                                                                                            try {
                                                                                                                if (object2) {
                                                                                                                    return false;
                                                                                                                }
                                                                                                            }
                                                                                                            catch (MatchException matchException) {
                                                                                                                throw matchException;
                                                                                                            }
                                                                                                            catch (MatchException matchException) {
                                                                                                                throw matchException;
                                                                                                            }
                                                                                                            Object[] objectArray3 = new Object[2];
                                                                                                            objectArray3[1] = l13;
                                                                                                            objectArray3[0] = EntityTypes.PLAYER;
                                                                                                            object2 = this.ar.i(objectArray3);
                                                                                                        }
                                                                                                        callSite10 = callSite2;
                                                                                                    }
                                                                                                    if (l10 >= 0L) {
                                                                                                        if (callSite10 == null) {
                                                                                                            try {
                                                                                                                if (!object2) {
                                                                                                                    return false;
                                                                                                                }
                                                                                                            }
                                                                                                            catch (MatchException matchException) {
                                                                                                                throw matchException;
                                                                                                            }
                                                                                                            catch (MatchException matchException) {
                                                                                                                throw matchException;
                                                                                                            }
                                                                                                            Object[] objectArray4 = new Object[2];
                                                                                                            objectArray4[1] = l15;
                                                                                                            objectArray4[0] = entity;
                                                                                                            object2 = StringDecryptor.a("r", (Object)objectArray4, (long)-6053161646527652005L, (long)l10);
                                                                                                        }
                                                                                                        callSite10 = callSite2;
                                                                                                    }
                                                                                                    if (callSite10 != null) return object2;
                                                                                                    try {
                                                                                                        if (!object2) return true;
                                                                                                        return this.ah.a();
                                                                                                    }
                                                                                                    catch (MatchException matchException) {
                                                                                                        throw matchException;
                                                                                                    }
                                                                                                    catch (MatchException matchException) {
                                                                                                        throw matchException;
                                                                                                    }
                                                                                                }
                                                                                                bl = entity instanceof LivingEntity;
                                                                                            }
                                                                                            callSite9 = callSite2;
                                                                                        }
                                                                                        if (l10 >= 0L) {
                                                                                            if (callSite9 == null) {
                                                                                                try {
                                                                                                    if (!bl) return false;
                                                                                                }
                                                                                                catch (MatchException matchException) {
                                                                                                    throw matchException;
                                                                                                }
                                                                                                catch (MatchException matchException) {
                                                                                                    throw matchException;
                                                                                                }
                                                                                                Object[] objectArray5 = new Object[2];
                                                                                                objectArray5[1] = l13;
                                                                                                objectArray5[0] = entity.getType();
                                                                                                bl = this.ar.i(objectArray5);
                                                                                            }
                                                                                            callSite9 = callSite2;
                                                                                        }
                                                                                        if (callSite9 != null) return bl;
                                                                                        if (!bl) return false;
                                                                                        return true;
                                                                                    }
                                                                                    object = entity instanceof Player;
                                                                                }
                                                                                callSite8 = callSite2;
                                                                            }
                                                                            if (l10 > 0L) {
                                                                                if (callSite8 == null) {
                                                                                    block195: {
                                                                                        Entity entity3;
                                                                                        block196: {
                                                                                            try {
                                                                                                if (object == false) break block195;
                                                                                            }
                                                                                            catch (MatchException matchException) {
                                                                                                throw matchException;
                                                                                            }
                                                                                            catch (MatchException matchException) {
                                                                                                throw matchException;
                                                                                            }
                                                                                            entity3 = entity;
                                                                                            if (l10 < 0L || callSite2 != null) break block196;
                                                                                            if (entity3 == lJ.l.player) {
                                                                                                return false;
                                                                                            }
                                                                                            entity3 = entity;
                                                                                        }
                                                                                        Object object3 = ((Player)entity3).isCreative();
                                                                                        CallSite callSite11 = callSite2;
                                                                                        if (l10 >= 0L) {
                                                                                            if (callSite11 == null) {
                                                                                                try {
                                                                                                    if (object3) {
                                                                                                        return false;
                                                                                                    }
                                                                                                }
                                                                                                catch (MatchException matchException) {
                                                                                                    throw matchException;
                                                                                                }
                                                                                                catch (MatchException matchException) {
                                                                                                    throw matchException;
                                                                                                }
                                                                                                object3 = entity instanceof ww;
                                                                                            }
                                                                                            callSite11 = callSite2;
                                                                                        }
                                                                                        if (l10 > 0L) {
                                                                                            if (callSite11 == null) {
                                                                                                try {
                                                                                                    if (object3) {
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
                                                                                                objectArray6[1] = l15;
                                                                                                objectArray6[0] = entity;
                                                                                                object3 = StringDecryptor.a("r", (Object)objectArray6, (long)-6053161646527652005L, (long)l10);
                                                                                            }
                                                                                            callSite11 = callSite2;
                                                                                        }
                                                                                        if (callSite11 != null) return object3;
                                                                                        try {
                                                                                            if (object3) {
                                                                                                return this.ah.a();
                                                                                            }
                                                                                        }
                                                                                        catch (MatchException matchException) {
                                                                                            throw matchException;
                                                                                        }
                                                                                        catch (MatchException matchException) {
                                                                                            throw matchException;
                                                                                        }
                                                                                        object3 = this.ag.a();
                                                                                        return object3;
                                                                                    }
                                                                                    object = entity instanceof Villager;
                                                                                }
                                                                                callSite8 = callSite2;
                                                                            }
                                                                            if (l10 >= 0L) {
                                                                                if (callSite8 == null) {
                                                                                    try {
                                                                                        if (object != false) {
                                                                                            return this.ai.a();
                                                                                        }
                                                                                    }
                                                                                    catch (MatchException matchException) {
                                                                                        throw matchException;
                                                                                    }
                                                                                    catch (MatchException matchException) {
                                                                                        throw matchException;
                                                                                    }
                                                                                    object = this.al.a();
                                                                                }
                                                                                callSite8 = callSite2;
                                                                            }
                                                                            if (callSite8 != null) break block205;
                                                                            try {
                                                                                if (object != false) break block197;
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw matchException;
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw matchException;
                                                                            }
                                                                            object = entity instanceof ZombifiedPiglin;
                                                                            if (callSite2 != null) break block198;
                                                                            if (object == false) break block206;
                                                                            pathfinderMob = (ZombifiedPiglin)entity;
                                                                            Object[] objectArray7 = new Object[2];
                                                                            objectArray7[1] = l14;
                                                                            objectArray7[0] = pathfinderMob;
                                                                            object = s6.b(objectArray7);
                                                                            callSite7 = callSite2;
                                                                            if (l10 <= 0L) break block207;
                                                                            if (callSite7 == null) {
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
                                                                            }
                                                                            break block198;
                                                                        }
                                                                        object = entity instanceof EnderMan;
                                                                    }
                                                                    callSite7 = callSite2;
                                                                }
                                                                if (callSite7 != null) break block208;
                                                                if (object == false) break block209;
                                                                pathfinderMob = (EnderMan)entity;
                                                                object = s6.a(new Object[]{pathfinderMob});
                                                                callSite6 = callSite2;
                                                                if (l10 < 0L) break block210;
                                                                if (callSite6 == null) {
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
                                                                }
                                                                break block208;
                                                            }
                                                            object = entity instanceof IronGolem;
                                                        }
                                                        callSite6 = callSite2;
                                                    }
                                                    if (callSite6 != null) break block211;
                                                    if (object == false) break block212;
                                                    pathfinderMob = (IronGolem)entity;
                                                    Object[] objectArray8 = new Object[2];
                                                    objectArray8[1] = pathfinderMob;
                                                    objectArray8[0] = l12;
                                                    object = s6.c(objectArray8);
                                                    callSite5 = callSite2;
                                                    if (l10 < 0L) break block213;
                                                    if (callSite5 == null) {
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
                                                    }
                                                    break block211;
                                                }
                                                object = entity instanceof Wolf;
                                            }
                                            callSite5 = callSite2;
                                        }
                                        if (callSite5 != null) break block214;
                                        if (object == false) break block215;
                                        pathfinderMob = (Wolf)entity;
                                        object = s6.d(new Object[]{pathfinderMob});
                                        callSite4 = callSite2;
                                        if (l10 < 0L) break block216;
                                        if (callSite4 == null) {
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
                                        }
                                        break block214;
                                    }
                                    object = entity instanceof Llama;
                                }
                                callSite4 = callSite2;
                            }
                            if (callSite4 != null) break block205;
                            if (object == false) break block197;
                            pathfinderMob = (Llama)entity;
                            object = pathfinderMob.isAggressive();
                            callSite3 = callSite2;
                            if (l10 < 0L) break block217;
                            if (callSite3 == null) {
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
                            }
                            break block205;
                        }
                        object = entity instanceof ArmorStand;
                    }
                    callSite3 = callSite2;
                }
                if (callSite3 == null) {
                    block199: {
                        try {
                            if (object == false) break block199;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        object = this.am.a();
                        callSite = callSite2;
                        if (l10 <= 0L) break block200;
                        if (callSite != null) break block201;
                        if (object != false) {
                            return true;
                        }
                    }
                    Object[] objectArray9 = new Object[2];
                    objectArray9[1] = l11;
                    objectArray9[0] = entity;
                    object = uU.a(objectArray9);
                }
            }
            callSite = callSite2;
        }
        if (l10 >= 0L) {
            if (callSite == null) {
                try {
                    if (object != false) {
                        return this.aj.a();
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray10 = new Object[2];
                objectArray10[1] = l;
                objectArray10[0] = entity;
                object = uU.b(objectArray10);
            }
            callSite = callSite2;
        }
        if (callSite != null) return (boolean)object;
        try {
            if (object != false) {
                return this.ak.a();
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        object = false;
        return (boolean)object;
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean i(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Item item = (Item)objectArray[1];
        long l10 = (l = bb ^ l) ^ 0x3C1449915AD4L;
        CallSite callSite = StringDecryptor.a("r", (long)-4325815910499460781L, (long)l);
        boolean bl = this.aa.a();
        if (callSite != null) return bl;
        try {
            if (!bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = item;
        CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-4559473865869420449L, (long)l);
        if (callSite2 != false) return true;
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean j(Object[] objectArray) {
        as_ as_2;
        Enum enum_;
        block39: {
            Item item = (Item)objectArray[0];
            long l = (Long)objectArray[1];
            l = bb ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-1146529185434342734L, (long)l);
            boolean bl = item.builtInRegistryHolder().is(ItemTags.SWORDS);
            if (callSite == null) {
                block35: {
                    as_ as_3;
                    Enum enum_2;
                    block36: {
                        try {
                            if (!bl) break block35;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        enum_2 = this.Z.a();
                        as_3 = as_.Axe;
                        if (l <= 0L) break block36;
                        if (enum_2 == as_3) break block35;
                        enum_2 = this.Z.a();
                        as_3 = as_.Mace;
                    }
                    if (enum_2 != as_3) return true;
                }
                bl = item instanceof MaceItem;
            }
            if (l > 0L && callSite == null) {
                block37: {
                    as_ as_4;
                    Enum enum_3;
                    block38: {
                        try {
                            if (!bl) break block37;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        enum_3 = this.Z.a();
                        as_4 = as_.Axe;
                        if (l < 0L) break block38;
                        if (enum_3 == as_4) break block37;
                        enum_3 = this.Z.a();
                        as_4 = as_.Sword;
                    }
                    if (enum_3 != as_4) return true;
                }
                bl = item instanceof AxeItem;
            }
            if (!bl) return false;
            try {
                enum_ = this.Z.a();
                as_2 = as_.Sword;
                if (l <= 0L || callSite != null) break block39;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (enum_ == as_2) return false;
            enum_ = this.Z.a();
            as_2 = as_.Mace;
        }
        if (enum_ == as_2) return false;
        return true;
    }

    private static /* synthetic */ Float lambda$getTarget$3(Entity entity) {
        return Float.valueOf(entity.distanceTo(lJ.l.player));
    }

    private static /* synthetic */ Float lambda$getTarget$2(LivingEntity livingEntity) {
        return Float.valueOf(livingEntity.getHealth() + livingEntity.getAbsorptionAmount());
    }

    private static /* synthetic */ Float lambda$getTarget$1(Entity entity) {
        return Float.valueOf(entity.distanceTo(lJ.l.player));
    }

    private static /* synthetic */ Float lambda$getTarget$0(LivingEntity livingEntity) {
        return Float.valueOf(livingEntity.getHealth() + livingEntity.getAbsorptionAmount());
    }

    static {
        bb = 22586074491189L;
        fb = new HashMap(13);
        x = new lJ();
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

