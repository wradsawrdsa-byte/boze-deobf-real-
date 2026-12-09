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
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.a__;
import dev.boze.client.bs_;
import dev.boze.client.bt_;
import dev.boze.client.dE;
import dev.boze.client.e__;
import dev.boze.client.f4;
import dev.boze.client.fV;
import dev.boze.client.fY;
import dev.boze.client.g5;
import dev.boze.client.gG;
import dev.boze.client.gH;
import dev.boze.client.lc_;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.nL;
import dev.boze.client.r1;
import dev.boze.client.rE;
import dev.boze.client.rH;
import dev.boze.client.rP;
import dev.boze.client.rv_;
import dev.boze.client.rx_;
import dev.boze.client.s6;
import dev.boze.client.s_;
import dev.boze.client.tY;
import dev.boze.client.tg_;
import dev.boze.client.uU;
import dev.boze.client.wo;
import dev.boze.client.ww;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.entity.animal.equine.Llama;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.creaking.Creaking;
import net.minecraft.world.entity.monster.zombie.ZombifiedPiglin;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.minecart.Minecart;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class l_
extends Module {
    public static final l_ x;
    private final FloatOption y;
    private final rv_ z;
    private final BooleanOption A;
    private final ModeOption B;
    private final rH C;
    private final DoubleOption D;
    private final ModeOption E;
    private final rE F;
    private final rE G;
    private final IntOption H;
    private final BooleanOption I;
    private final BooleanOption J;
    private final ModeOption K;
    private final ModeOption L;
    private final IntOption M;
    private final rE N;
    private final BooleanOption O;
    private final FloatOption P;
    private final rv_ Q;
    private final DoubleOption R;
    private final BooleanOption S;
    private final BooleanOption T;
    private final rP U;
    private final BooleanOption V;
    private final BooleanOption W;
    private final BooleanOption X;
    private final BooleanOption Y;
    private final BooleanOption Z;
    private final BooleanOption aa;
    private final BooleanOption ab;
    private final BooleanOption ac;
    private final BooleanOption ad;
    private final BooleanOption ae;
    private final rx_ af;
    private final g5 ag;
    private final tg_ ah;
    private float ai;
    private Entity aj;
    private final Timer ak;
    private boolean al;
    private boolean am;
    private final Timer an;
    private final Timer ao;
    private long ap;
    private long aq;
    private boolean ar;
    private KeyMapping as;
    private boolean at;
    private final Timer au;
    private long av;
    private boolean aw;
    private static final long bb;
    private static final Map fb;
    private static final long mb;

    private double a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = bb ^ l) ^ 0x4E039388C79CL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return (double)(StringDecryptor.a("r", (Object)objectArray2, (long)7777629201592024385L, (long)l) - this.z.d(new Object[0]));
    }

    private l_() {
        long l;
        long l10 = l = bb ^ 0x5E57DFDC3ED8L;
        long l11 = l10 ^ 0x21306193A335L;
        long l12 = l10 ^ 0x554A46B271E9L;
        long l13 = l10 ^ 0x3EA0112BCFC6L;
        long l14 = l10 ^ 0xAD72A15F823L;
        long l15 = l10 ^ 0x7CE5331814D6L;
        super("Trigger", "Automatically attacks when you look at an entity", ModuleCategory.Legit, l15);
        this.y = new FloatOption("Jitter", 0.0f, 0.0f, 2.0f, 0.01f, "Mouse jitter amount");
        this.z = new rv_("ReachVariation", new double[]{0.0, 0.0}, 0.0, 1.0, 0.01, "Reach variation amount");
        this.A = new BooleanOption("OnlyWeapon", true, "Only attack when holding a weapon");
        this.B = new ModeOption("GunMode", bt_.Off, "Trigger for gun mini-games\n - Off: Normal melee trigger (uses crosshair entity)\n - LeftClick: Enable gun mode, fire left click on target found via raycast\n - RightClick: Enable gun mode, fire right click on target found via raycast\nTargets are found by ray casting your look out to GunRange, since the\ncrosshair target only reaches a few blocks\nSet item for OnlyWeapon: .set trigger gun <item name>\n");
        this.C = new rH("Gun", "Gun item");
        this.D = new DoubleOption("GunRange", 100.0, 1.0, 300.0, 1.0, "Range to ray cast for targets", () -> {
            boolean bl;
            long l = bb ^ 0x539A04CABF6EL;
            try {
                bl = this.B.a() != bt_.Off;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.E = new ModeOption("FireMode", bs_.Click, "Fire mode for gun mode\n - Click: Discrete clicks (uses Mode and CPS)\n - Hold: Holds the click while a target is in sight\n - Burst: Holds the click in randomized bursts while a target is in sight\n", () -> {
            boolean bl;
            long l = bb ^ 0xFB033EC4766L;
            try {
                bl = this.B.a() != bt_.Off;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.F = new rE("BurstHold", new int[]{2, 4}, 1, 40, 1, "Ticks to hold the click for each burst", () -> {
            Enum enum_;
            block7: {
                long l = bb ^ 0x371E5B5F48ECL;
                int n = nL.m();
                try {
                    enum_ = this.B.a();
                    if (n == 0) break block7;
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
                    if (enum_ == bt_.Off) return false;
                }
                enum_ = this.E.a();
            }
            try {
                if (enum_ != bs_.Burst) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.G = new rE("BurstDelay", new int[]{4, 8}, 1, 40, 1, "Ticks to release the click between bursts", () -> {
            Enum enum_;
            block7: {
                long l = bb ^ 0x2A16289959BAL;
                int n = nL.m();
                try {
                    enum_ = this.B.a();
                    if (n == 0) break block7;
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
                    if (enum_ == bt_.Off) return false;
                }
                enum_ = this.E.a();
            }
            try {
                if (enum_ != bs_.Burst) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.H = new IntOption("Extrapolation", 0, 0, 20, 1, "Ticks to extrapolate the target's position when ray casting\nLets the trigger fire when you lead a moving target\nSet to 0 to disable\n", () -> {
            boolean bl;
            long l = bb ^ 0x9CD6ABBF3C4L;
            try {
                bl = this.B.a() != bt_.Off;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.I = new BooleanOption("OnlyWhenHolding", false, "Only attack when holding left click");
        this.J = new BooleanOption("NoShield", false, "Don't attack when blocking with a shield");
        this.K = new ModeOption("AwaitCrits", dE.Off, "Only attack when you can crit\n - Off: Don't wait for crits\n - Normal: Wait for crits when in air\n - Force: Always wait for crits\n - Auto: Automatically jump to crit\n");
        this.L = new ModeOption("Mode", e__.Normal, "Click Mode");
        this.M = new IntOption("JumpTicks", 4, 0, 10, 1, "Jump N ticks before cooldown is ready", () -> {
            Enum enum_;
            block7: {
                long l = bb ^ 0x39AFE7835BC8L;
                int n = nL.l();
                try {
                    enum_ = this.K.a();
                    if (n != 0) break block7;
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
                    if (enum_ != dE.Auto) return false;
                }
                enum_ = this.L.a();
            }
            try {
                if (enum_ != e__.Vanilla) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, this.L, l11);
        this.N = new rE("CPS", new int[]{6, 10}, 1, 20, 1, "Clicks per second");
        this.O = new BooleanOption("Limit", false, "Limit clicks, strictly\nMakes high CPS harder to detect\n");
        this.P = new FloatOption("CooldownOffset", 0.0f, -2.5f, 2.5f, 0.05f, "The offset for vanilla clicking", () -> {
            boolean bl;
            long l = bb ^ 0x39EAA63264C5L;
            try {
                bl = this.L.a() == e__.Vanilla;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.Q = new rv_("ReactionTime", new double[]{0.0, 1.0}, 0.0, 10.0, 0.01, "Reaction time in ticks for target changes\nSet to 0.0 - 0.0 to disable\n");
        this.R = new DoubleOption("MissChance", 0.0, 0.0, 100.0, 0.1, "Artificial miss chance (%)");
        this.S = new BooleanOption("DisableOnDeath", true, "Disable when you die");
        this.T = new BooleanOption("DisableOnTP", true, "Disable when you get teleported");
        this.U = new rP("Targets", "Entities to target");
        this.V = new BooleanOption("Custom", false, l13, "Manually pick target entities by type instead of the group toggles\n'.set trigger entities add <entity>' - Add an entity\n'.set trigger entities del <entity>' - Remove an entity\n'.set trigger entities list' - List entities\n'.set trigger entities clear' - Clear entities\n", (Option)this.U);
        this.W = new BooleanOption("Players", true, "Target players", l14, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0xC0B1CE31E07L;
                    int n = nL.m();
                    try {
                        bl = this.V.a();
                        if (n == 0) break block2;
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
        }, this.U);
        this.X = new BooleanOption("Friends", false, "Target friends", l14, () -> {
            boolean bl;
            long l = bb ^ 0x50F0BF8E000DL;
            long l10 = l ^ 0x242437840097L;
            int n = nL.l();
            try {
                bl = this.V.a();
                if (n != 0) return bl;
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
                        throw new RuntimeException(matchException3);
                    }
                }
            }
            {
                if (!bl) return true;
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (!this.c(objectArray)) return false;
            }
            return true;
        }, this.U);
        this.Y = new BooleanOption("Villagers", false, "Target villagers", l14, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x5E6388A7527BL;
                    int n = nL.l();
                    try {
                        bl = this.V.a();
                        if (n != 0) break block2;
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
        }, this.U);
        this.Z = new BooleanOption("Animals", false, "Target animals", l14, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x4E17F9000991L;
                    int n = nL.l();
                    try {
                        bl = this.V.a();
                        if (n != 0) break block2;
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
        }, this.U);
        this.aa = new BooleanOption("Monsters", false, "Target monsters", l14, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x514C37CD8A76L;
                    int n = nL.m();
                    try {
                        bl = this.V.a();
                        if (n == 0) break block2;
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
        }, this.U);
        this.ab = new BooleanOption("Neutrals", false, "Attack neutral mobs regardless of aggression state\nWhen off, only attacks neutral mobs that are aggroed\nApplies to pigmen, endermen, iron golems, and wolves\nRequires the corresponding target option (Animals/Monsters) to be enabled\n", l14, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x39C47195CB7L;
                    int n = nL.l();
                    try {
                        bl = this.V.a();
                        if (n != 0) break block2;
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
        }, this.U);
        this.ac = new BooleanOption("Crystals", false, "Target crystals", l14, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x1B8B57648634L;
                    int n = nL.l();
                    try {
                        bl = this.V.a();
                        if (n != 0) break block2;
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
        }, this.U);
        this.ad = new BooleanOption("Minecarts", false, "Target minecarts", l14, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x17253F681227L;
                    int n = nL.m();
                    try {
                        bl = this.V.a();
                        if (n == 0) break block2;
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
        }, this.U);
        this.ae = new BooleanOption("Boats", false, "Target boats", l14, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x669E4126EBCDL;
                    int n = nL.m();
                    try {
                        bl = this.V.a();
                        if (n == 0) break block2;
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
        }, this.U);
        this.af = new rx_("Entities", "Entities to target").a(new Object[]{l_::a});
        this.ag = new g5(this.L, this.N, this.O, this.P, l12);
        this.ah = new tg_();
        this.ai = 0.0f;
        this.aj = null;
        this.ak = new Timer();
        this.al = false;
        this.am = true;
        this.an = new Timer();
        this.ao = new Timer();
        this.ap = 0L;
        this.aq = 0L;
        this.ar = false;
        this.as = null;
        this.at = false;
        this.au = new Timer();
        this.av = 0L;
        this.aw = false;
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        this.aj = null;
        this.ai = 0.0f;
        this.am = true;
        this.al = false;
        this.aw = false;
        StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-467285297016259835L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        l_ l_2;
        block5: {
            block6: {
                long l = bb ^ 0x21F49B0FEA42L;
                int n = nL.l();
                try {
                    l_2 = this;
                    if (n != 0) break block5;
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
                    if (!l_2.aw) break block6;
                }
                l_.l.options.keyJump.setDown(false);
                this.aw = false;
            }
            l_2 = this;
        }
        l_2.c(new Object[0]);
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String b(Object[] var1_1) {
        Object v0 = null;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object[] v5 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        Object var10_7 = null;
        Object var11_6 = null;
        Object var12_8 = null;
        Object var13_9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block19: {
            block18: {
                var2_2 = (Long)var1_1[0];
                v0 = var2_2;
                var4_3 = v0 ^ 0L;
                var6_4 = v0 ^ 29441834559112L;
                var8_5 = v0 ^ 128677087931052L;
                v1 = new Object[1];
                v1[0] = var6_4;
                var11_6 = this.ah.a(v1);
                var10_7 = StringDecryptor.a("r", (long)-5079094085416432749L, (long)var2_2);
                var12_8 = var11_6 > 0.0f ? String.format("%.1f", new Object[]{Float.valueOf(var11_6)}) : "";
                v2 = this;
                if (var10_7 != false) {
                    try {
                        if (v2.aj == null) break block18;
                    }
                    catch (MatchException v3) {
                        throw v3;
                    }
                    catch (MatchException v4) {
                        throw v4;
                    }
                    v2 = this;
                }
                v5 = new Object[2];
                v5[1] = 2500.0;
                v5[0] = var8_5;
                v6 = v2.ak.a(v5);
                if (var10_7 != false) {
                    if (!v6) {
                        var13_9 = StringDecryptor.a("\u00fd", (Object)this.aj.getName(), (long)-5157826982340674212L, (long)var2_2);
                        try {
                            if (var12_8.isEmpty() == false) return (String)var13_9 + ", " + var12_8;
                            return var13_9;
                        }
                        catch (MatchException v7) {
                            throw v7;
                        }
                        catch (MatchException v8) {
                            throw v8;
                        }
                    } else {
                        // pseudo: GOTO lbl41
                    }
                }
                break block19;
            }
            v6 = var12_8.isEmpty();
        }
        if (v6) {
            v9 = new Object[1];
            v9[0] = var4_3;
            v10 = super.b(v9);
            return v10;
        }
        v10 = var12_8;
        return v10;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=57)
    public void a(f4 f42) {
        block13: {
            float f;
            int n;
            block12: {
                long l = bb ^ 0x39D692C9CA2L;
                n = nL.m();
                try {
                    float f5 = this.ai - 0.0f;
                    f = f5 == 0.0f ? 0 : (f5 > 0.0f ? 1 : -1);
                    if (n == 0) break block12;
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
                    if (f <= 0) break block13;
                }
                f = (float)f42.a(new Object[0]);
            }
            if (f == false) {
                double d;
                double d9;
                block16: {
                    double d10;
                    double d11;
                    double d12;
                    block14: {
                        block15: {
                            d9 = (double)(this.ai * this.y.a(new Object[0]).floatValue()) * Math.random();
                            d = (double)(this.ai * this.y.a(new Object[0]).floatValue()) * Math.random();
                            try {
                                double d13 = Math.random() - 0.5;
                                d12 = d13 == 0.0 ? 0 : (d13 > 0.0 ? 1 : -1);
                                if (n == 0) break block14;
                                if (d12 <= 0) break block15;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            d9 *= -1.0;
                        }
                        try {
                            double d14 = Math.random() - 0.5;
                            d12 = d14 == 0.0 ? 0 : (d14 > 0.0 ? 1 : -1);
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                    }
                    try {
                        if (d12 <= 0) break block16;
                        d11 = d;
                        d10 = -1.0;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    d = d11 * d10;
                }
                f42.d += d9;
                f42.e += d;
                f42.b(new Object[]{true});
                this.ai = 0.0f;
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
    @EventHandler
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
        Object v18 = null;
        Object[] v19 = new Object[0];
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
        Object[] v3 = new Object[0];
        Object[] v30 = new Object[0];
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object[] v35 = new Object[0];
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object[] v40 = new Object[0];
        Object v41 = null;
        Object[] v42 = new Object[0];
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object[] v47 = new Object[0];
        Object v48 = null;
        Object v49 = null;
        Object v5 = null;
        Object v50 = null;
        Object v51 = null;
        Object v52 = null;
        Object v53 = null;
        Object v54 = null;
        Object v55 = null;
        Object v56 = null;
        Object[] v57 = new Object[0];
        Object v58 = null;
        Object v59 = null;
        Object[] v6 = new Object[0];
        Object v60 = null;
        Object[] v61 = new Object[0];
        Object v62 = null;
        Object v63 = null;
        Object v64 = null;
        Object v65 = null;
        Object[] v66 = new Object[0];
        Object[] v67 = new Object[0];
        Object[] v68 = new Object[0];
        Object v69 = null;
        Object v7 = null;
        Object[] v70 = new Object[0];
        Object v71 = null;
        Object v72 = null;
        Object v73 = null;
        Object v74 = null;
        Object v75 = null;
        Object v76 = null;
        Object v77 = null;
        Object v78 = null;
        Object v79 = null;
        Object v8 = null;
        Object v80 = null;
        Object v81 = null;
        Object v82 = null;
        Object v83 = null;
        Object v84 = null;
        Object v85 = null;
        Object[] v86 = new Object[0];
        Object[] v87 = new Object[0];
        Object[] v88 = new Object[0];
        Object v89 = null;
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        long var20_11 = 0L;
        long var22_12 = 0L;
        Object var24_13 = null;
        Object var25_14 = null;
        Object var26_15 = null;
        Object var27_17 = null;
        Object var28_16 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block160: {
            block159: {
                block156: {
                    block158: {
                        block157: {
                            block155: {
                                block154: {
                                    block153: {
                                        block152: {
                                            block151: {
                                                block150: {
                                                    block148: {
                                                        block149: {
                                                            block147: {
                                                                v0 = var2_2 = l_.bb ^ 94110401636137L;
                                                                var4_3 = v0 ^ 104825620498959L;
                                                                var6_4 = v0 ^ 43978522185050L;
                                                                var8_5 = v0 ^ 61958718793868L;
                                                                var10_6 = v0 ^ 46061857841905L;
                                                                var12_7 = v0 ^ 59264847663813L;
                                                                var14_8 = v0 ^ 75910397132317L;
                                                                var16_9 = v0 ^ 34303449733774L;
                                                                var18_10 = v0 ^ 83796326771506L;
                                                                var20_11 = v0 ^ 136746646559313L;
                                                                var22_12 = v0 ^ 63417857272478L;
                                                                var24_13 = nL.l();
                                                                try {
                                                                    v1 = new Object[2];
                                                                    v1[1] = var4_3;
                                                                    v1[0] = a__.Vanilla;
                                                                    if (var1_1.a(v1)) {
                                                                        return;
                                                                    }
                                                                }
                                                                catch (MatchException v2) {
                                                                    throw new RuntimeException(v2);
                                                                }
                                                                try {
                                                                    v3 = new Object[1];
                                                                    v3[0] = var12_7;
                                                                    this.a(v3);
                                                                    v4 = this.am;
                                                                }
                                                                catch (MatchException v5) {
                                                                    throw new RuntimeException(v5);
                                                                }
                                                                try {
                                                                    if (v4) {
                                                                        v6 = new Object[1];
                                                                        v6[0] = var10_6;
                                                                        this.ag.a(v6);
                                                                        this.am = false;
                                                                    }
                                                                }
                                                                catch (MatchException v7) {
                                                                    throw new RuntimeException(v7);
                                                                }
                                                                try {
                                                                    try {
                                                                        this.ar = false;
                                                                        if (l_.l.gui.screen() == null) break block147;
                                                                    }
                                                                    catch (MatchException v8) {
                                                                        throw new RuntimeException(v8);
                                                                    }
                                                                }
                                                                catch (MatchException v9) {
                                                                    try {
                                                                        throw new RuntimeException(v9);
                                                                    }
                                                                    catch (MatchException v10) {
                                                                        throw new RuntimeException(v10);
                                                                    }
                                                                }
                                                                {
                                                                    if (l_.l.gui.screen() instanceof wo) break block147;
                                                                }
                                                                v11 = new Object[1];
                                                                v11[0] = var10_6;
                                                                this.ag.a(v11);
                                                                return;
                                                            }
                                                            try {
                                                                v12 = this.B.a() == bt_.RightClick ? l_.l.options.keyUse : l_.l.options.keyAttack;
                                                            }
                                                            catch (MatchException v13) {
                                                                throw new RuntimeException(v13);
                                                            }
                                                            var25_14 = v12;
                                                            try {
                                                                v14 = this.A.a();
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
                                                                        try {
                                                                            throw new RuntimeException(v17);
                                                                        }
                                                                        catch (MatchException v18) {
                                                                            throw new RuntimeException(v18);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            {
                                                                if (!v14) break block148;
                                                                if (this.B.a() == bt_.Off) break block149;
                                                            }
                                                            v19 = new Object[1];
                                                            v19[0] = var22_12;
                                                            if (l_.l.player.getMainHandItem().getItem() != this.C.b(v19)) {
                                                                v20 = new Object[1];
                                                                v20[0] = var10_6;
                                                                this.ag.a(v20);
                                                                return;
                                                            }
                                                            break block148;
                                                        }
                                                        var26_15 = l_.l.player.getMainHandItem().getItem();
                                                        try {
                                                            v21 = l_.l.player.getMainHandItem().is(ItemTags.SWORDS);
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
                                                                        try {
                                                                            throw new RuntimeException(v25);
                                                                        }
                                                                        catch (MatchException v26) {
                                                                            try {
                                                                                throw new RuntimeException(v26);
                                                                            }
                                                                            catch (MatchException v27) {
                                                                                try {
                                                                                    throw new RuntimeException(v27);
                                                                                }
                                                                                catch (MatchException v28) {
                                                                                    try {
                                                                                        throw new RuntimeException(v28);
                                                                                    }
                                                                                    catch (MatchException v29) {
                                                                                        throw new RuntimeException(v29);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        {
                                                            if (v21) break block148;
                                                            // pseudo: if (var26_15 instanceof AxeItem || var26_15 instanceof TridentItem || var26_15 instanceof MaceItem) goto lbl170
                                                        }
lbl_1000:
                                                        // 1 sources

                                                        {
                                                            v30 = new Object[1];
                                                            v30[0] = var10_6;
                                                            this.ag.a(v30);
                                                            return;
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            if (!this.I.a().booleanValue()) break block150;
                                                        }
                                                        catch (MatchException v31) {
                                                            throw new RuntimeException(v31);
                                                        }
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
                                                        if (var25_14.isDown()) break block150;
                                                    }
                                                    v35 = new Object[1];
                                                    v35[0] = var10_6;
                                                    this.ag.a(v35);
                                                    return;
                                                }
                                                try {
                                                    try {
                                                        if (!this.J.a().booleanValue()) break block151;
                                                    }
                                                    catch (MatchException v36) {
                                                        throw new RuntimeException(v36);
                                                    }
                                                }
                                                catch (MatchException v37) {
                                                    try {
                                                        throw new RuntimeException(v37);
                                                    }
                                                    catch (MatchException v38) {
                                                        try {
                                                            throw new RuntimeException(v38);
                                                        }
                                                        catch (MatchException v39) {
                                                            throw new RuntimeException(v39);
                                                        }
                                                    }
                                                }
                                                {
                                                    if (!l_.l.player.isBlocking()) break block151;
                                                }
                                                v40 = new Object[1];
                                                v40[0] = var10_6;
                                                this.ag.a(v40);
                                                return;
                                            }
                                            try {
                                                try {
                                                    if (!((dE)this.K.a()).a(new Object[0])) break block152;
                                                }
                                                catch (MatchException v41) {
                                                    throw new RuntimeException(v41);
                                                }
                                                v42 = new Object[1];
                                                v42[0] = var10_6;
                                                this.ag.a(v42);
                                                return;
                                            }
                                            catch (MatchException v43) {
                                                throw new RuntimeException(v43);
                                            }
                                        }
                                        if (l_.l.gameMode.isDestroying()) { /* pseudo: GOTO lbl501 */ }
                                        var26_15 = null;
                                        try {
                                            v44 = this;
                                        }
                                        catch (MatchException v45) {
                                            try {
                                                throw new RuntimeException(v45);
                                            }
                                            catch (MatchException v46) {
                                                throw new RuntimeException(v46);
                                            }
                                        }
                                        {
                                            if (v44.B.a() == bt_.Off) break block153;
                                        }
                                        v47 = new Object[1];
                                        v47[0] = var18_10;
                                        var26_15 = StringDecryptor.a("\u00fd", (Object)this, (Object)v47, (long)-3989237760599485075L, (long)var2_2);
                                        break block154;
                                    }
                                    try {
                                        v48 = l_.l.hitResult;
                                    }
                                    catch (MatchException v49) {
                                        try {
                                            throw new RuntimeException(v49);
                                        }
                                        catch (MatchException v50) {
                                            throw new RuntimeException(v50);
                                        }
                                    }
                                    {
                                        if (v48 == null) break block154;
                                    }
                                    var28_16 = l_.l.hitResult;
                                    try {
                                        v51 = var28_16;
                                    }
                                    catch (MatchException v52) {
                                        try {
                                            throw new RuntimeException(v52);
                                        }
                                        catch (MatchException v53) {
                                            throw new RuntimeException(v53);
                                        }
                                    }
                                    {
                                        if (!(v51 instanceof EntityHitResult)) break block154;
                                    }
                                    var27_17 = (EntityHitResult)var28_16;
                                    try {
                                        v54 = var27_17;
                                    }
                                    catch (MatchException v55) {
                                        try {
                                            throw new RuntimeException(v55);
                                        }
                                        catch (MatchException v56) {
                                            throw new RuntimeException(v56);
                                        }
                                    }
                                    {
                                        if (v54.getType() == HitResult.Type.MISS) break block154;
                                    }
                                    var26_15 = var27_17.getEntity();
                                }
                                if (var26_15 == null) break block156;
                                v57 = new Object[1];
                                v57[0] = var20_11;
                                var27_17 = this.c(v57);
                                try {
                                    v58 = var27_17.isEmpty();
                                }
                                catch (MatchException v59) {
                                    try {
                                        throw new RuntimeException(v59);
                                    }
                                    catch (MatchException v60) {
                                        throw new RuntimeException(v60);
                                    }
                                }
                                {
                                    if (!v58) break block155;
                                }
                                v61 = new Object[1];
                                v61[0] = var10_6;
                                this.ag.a(v61);
                                return;
                            }
                            try {
                                try {
                                    if (!var27_17.contains(var26_15)) break block156;
                                }
                                catch (MatchException v62) {
                                    throw new RuntimeException(v62);
                                }
                            }
                            catch (MatchException v63) {
                                try {
                                    throw new RuntimeException(v63);
                                }
                                catch (MatchException v64) {
                                    try {
                                        throw new RuntimeException(v64);
                                    }
                                    catch (MatchException v65) {
                                        throw new RuntimeException(v65);
                                    }
                                }
                            }
                            {
                                v66 = new Object[1];
                                v66[0] = var14_8;
                                if (!this.b(v66)) break block157;
                            }
                            v67 = new Object[2];
                            v67[1] = var25_14;
                            v67[0] = var6_4;
                            this.b(v67);
                            this.aj = var26_15;
                            this.ak.a(new Object[0]);
                            return;
                        }
                        v68 = new Object[2];
                        v68[1] = (double)this.ap;
                        v68[0] = var16_9;
                        try {
                            try {
                                if (this.an.a(v68) == false) return;
                            }
                            catch (MatchException v69) {
                                throw new RuntimeException(v69);
                            }
                            v70 = new Object[4];
                            v70[3] = var1_1;
                            v70[2] = this.ag;
                            v70[1] = var8_5;
                            v70[0] = var25_14;
                            v71 = this.a(v70);
                        }
                        catch (MatchException v72) {
                            throw new RuntimeException(v72);
                        }
                        try {
                            try {
                                if (v71 == false) return;
                            }
                            catch (MatchException v73) {
                                throw new RuntimeException(v73);
                            }
                        }
                        catch (MatchException v74) {
                            try {
                                throw new RuntimeException(v74);
                            }
                            catch (MatchException v75) {
                                throw new RuntimeException(v75);
                            }
                        }
                        {
                            cfr_temp_0 = this.R.a(new Object[0]) - 0.0;
                            v76 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                        }
                        try {
                            if (v76 <= 0) break block158;
                        }
                        catch (MatchException v77) {
                            try {
                                throw new RuntimeException(v77);
                            }
                            catch (MatchException v78) {
                                try {
                                    throw new RuntimeException(v78);
                                }
                                catch (MatchException v79) {
                                    throw new RuntimeException(v79);
                                }
                            }
                        }
                        {
                            v80 = Math.random() * 100.0;
                            if (!(v80 < this.R.a(new Object[0]))) break block158;
                        }
                        this.al = true;
                    }
                    this.ao.a(new Object[0]);
                    this.aq = (long)(this.Q.e(new Object[0]) * 50.0);
                    this.aj = var26_15;
                    this.ak.a(new Object[0]);
                    this.z.e(new Object[0]);
                    return;
                }
                this.an.a(new Object[0]);
                this.ap = (long)(this.Q.e(new Object[0]) * 50.0);
                try {
                    try {
                        if (this.al) break block159;
                    }
                    catch (MatchException v81) {
                        throw new RuntimeException(v81);
                    }
                }
                catch (MatchException v82) {
                    try {
                        throw new RuntimeException(v82);
                    }
                    catch (MatchException v83) {
                        try {
                            throw new RuntimeException(v83);
                        }
                        catch (MatchException v84) {
                            try {
                                throw new RuntimeException(v84);
                            }
                            catch (MatchException v85) {
                                throw new RuntimeException(v85);
                            }
                        }
                    }
                }
                {
                    v86 = new Object[2];
                    v86[1] = (double)this.aq;
                    v86[0] = var16_9;
                    if (this.ao.a(v86)) break block160;
                }
            }
            v87 = new Object[4];
            v87[3] = var1_1;
            v87[2] = this.ag;
            v87[1] = var8_5;
            v87[0] = var25_14;
            if (this.a(v87)) {
                this.al = false;
            }
        }
        try {
            return;
lbl501:
            // 1 sources

            v88 = new Object[1];
            v88[0] = var10_6;
            this.ag.a(v88);
            return;
        }
        catch (MatchException v89) {
            throw new RuntimeException(v89);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fY fY2) {
        block10: {
            boolean bl;
            long l;
            block9: {
                long l10 = bb ^ 0x18A5864A9E36L;
                l = l10 ^ 0x54D575CA7491L;
                int n = nL.l();
                try {
                    bl = fY2.d instanceof DeathScreen;
                    if (n != 0) break block9;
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
                            throw new RuntimeException(matchException3);
                        }
                    }
                }
                {
                    if (!bl) break block10;
                    bl = this.S.a();
                }
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                this.m(objectArray);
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
    public void a(fV fV2) {
        int n;
        long l;
        block25: {
            ClientboundPlayerPositionPacket clientboundPlayerPositionPacket;
            int n10;
            block24: {
                block23: {
                    Packet packet;
                    long l10;
                    block22: {
                        long l11;
                        long l12 = l11 = bb ^ 0x32A91EDE939CL;
                        l = l12 ^ 0x7ED9ED5E793BL;
                        l10 = l12 ^ 0x3B91A02FB446L;
                        Packet packet2 = fV2.c;
                        n10 = nL.m();
                        try {
                            packet = packet2;
                            if (n10 == 0) break block22;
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
                            if (!(packet instanceof ClientboundPlayerPositionPacket)) return;
                        }
                        packet = packet2;
                    }
                    clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet;
                    try {
                        n = this.T.a().booleanValue();
                        if (n10 == 0) break block23;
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
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    n = r1.a(objectArray) ? 1 : 0;
                }
                try {
                    if (n10 == 0) break block24;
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
                    if (n == 0) return;
                }
                n = clientboundPlayerPositionPacket.relatives().contains((Object)Relative.X) ? 1 : 0;
            }
            try {
                if (n10 == 0) break block25;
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
                if (n == 0) return;
            }
            double d = l_.l.player.position().distanceTo(clientboundPlayerPositionPacket.change().position()) - lc_.x.I.a(new Object[0]);
            n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        try {
            if (n <= 0) return;
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            this.m(objectArray);
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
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

    private void c(Object[] objectArray) {
        this.ar = false;
        this.as = null;
        this.at = false;
        this.av = 0L;
        this.au.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gG gG2) {
        block16: {
            gG gG3;
            KeyMapping keyMapping;
            block17: {
                l_ l_2;
                int n;
                block15: {
                    long l = bb ^ 0x3B59D9F2B31CL;
                    n = nL.l();
                    try {
                        l_2 = this;
                        if (n != 0) break block15;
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
                        if (!l_2.ar) break block16;
                    }
                    l_2 = this;
                }
                try {
                    keyMapping = l_2.as;
                    if (n != 0) break block17;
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
                    if (keyMapping == null) break block16;
                    keyMapping = gG2.a(new Object[0]);
                }
            }
            try {
                if (!keyMapping.same(this.as)) break block16;
                gG3 = gG2;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            gG3.a(new Object[]{true});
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
        boolean bl;
        EntityType<Entity> entityType2;
        EntityType entityType3;
        int n;
        long l;
        long l10;
        block34: {
            block33: {
                long l11;
                long l12 = l11 = bb ^ 0x237E76617CEFL;
                l10 = l12 ^ 0x5E1896D35504L;
                l = l12 ^ 0x2801FBC09A33L;
                n = nL.m();
                try {
                    entityType3 = entityType;
                    entityType2 = EntityTypes.PLAYER;
                    if (n == 0) break block33;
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
                    if (entityType3 == entityType2) return true;
                }
                entityType3 = entityType;
                entityType2 = EntityTypes.VILLAGER;
            }
            try {
                if (n == 0) break block34;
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
                if (entityType3 == entityType2) return true;
                entityType3 = entityType;
            }
            entityType2 = EntityTypes.END_CRYSTAL;
        }
        if (entityType3 == entityType2) return true;
        try {
            bl = uU.e(new Object[]{entityType});
            if (n == 0) return bl;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException5) {
                try {
                    throw new RuntimeException(matchException5);
                }
                catch (MatchException matchException6) {
                    try {
                        throw new RuntimeException(matchException6);
                    }
                    catch (MatchException matchException7) {
                        try {
                            throw new RuntimeException(matchException7);
                        }
                        catch (MatchException matchException8) {
                            try {
                                throw new RuntimeException(matchException8);
                            }
                            catch (MatchException matchException9) {
                                try {
                                    throw new RuntimeException(matchException9);
                                }
                                catch (MatchException matchException10) {
                                    throw new RuntimeException(matchException10);
                                }
                            }
                        }
                    }
                }
            }
        }
        {
            if (bl) return true;
            if (uU.f(new Object[]{entityType})) return true;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = entityType;
        if (uU.c(objectArray)) return true;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = entityType;
        if (!uU.d(objectArray2)) return false;
        return true;
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        CallSite callSite;
        Object object;
        CallSite callSite2;
        long l;
        Entity entity;
        long l10;
        block217: {
            block205: {
                long l11;
                block200: {
                    CallSite callSite3;
                    PathfinderMob pathfinderMob;
                    block216: {
                        block214: {
                            block215: {
                                CallSite callSite4;
                                block213: {
                                    block211: {
                                        block212: {
                                            CallSite callSite5;
                                            long l12;
                                            block210: {
                                                block208: {
                                                    block209: {
                                                        CallSite callSite6;
                                                        block207: {
                                                            block201: {
                                                                block206: {
                                                                    CallSite callSite7;
                                                                    long l13;
                                                                    long l14;
                                                                    long l15;
                                                                    long l16;
                                                                    block204: {
                                                                        block202: {
                                                                            block203: {
                                                                                l10 = (Long)objectArray[0];
                                                                                entity = (Entity)objectArray[1];
                                                                                long l17 = l10 = bb ^ l10;
                                                                                long l18 = l17 ^ 0x3D4618432FF9L;
                                                                                l = l17 ^ 0x3BC0D33AA535L;
                                                                                l16 = l17 ^ 0x320E62B559E1L;
                                                                                l11 = l17 ^ 0x52FC89C6613EL;
                                                                                l15 = l17 ^ 0x166B378E79CBL;
                                                                                l14 = l17 ^ 0x43FA44C0B24BL;
                                                                                l12 = l17 ^ 0x45672E7B13B4L;
                                                                                l13 = l17 ^ 0x7300CB830D9CL;
                                                                                callSite2 = StringDecryptor.a("r", (long)8588187269570989701L, (long)l10);
                                                                                Object[] objectArray2 = new Object[2];
                                                                                objectArray2[1] = entity;
                                                                                objectArray2[0] = l18;
                                                                                object = StringDecryptor.a("r", (Object)objectArray2, (long)8525889269845551590L, (long)l10);
                                                                                if (callSite2 == false) {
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
                                                                                if (callSite2 != false) break block202;
                                                                                if (object == false) break block203;
                                                                                pathfinderMob = (Creaking)entity;
                                                                                object = ((Creaking)pathfinderMob).isHeartBound();
                                                                                callSite7 = callSite2;
                                                                                if (l10 < 0L) break block204;
                                                                                if (callSite7 == false) {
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
                                                                            object = this.V.a();
                                                                        }
                                                                        callSite7 = callSite2;
                                                                    }
                                                                    if (l10 > 0L) {
                                                                        if (callSite7 == false) {
                                                                            block193: {
                                                                                CallSite callSite8;
                                                                                boolean bl;
                                                                                block194: {
                                                                                    block195: {
                                                                                        block196: {
                                                                                            Entity entity2;
                                                                                            block197: {
                                                                                                try {
                                                                                                    if (object == false) break block193;
                                                                                                }
                                                                                                catch (MatchException matchException) {
                                                                                                    throw matchException;
                                                                                                }
                                                                                                catch (MatchException matchException) {
                                                                                                    throw matchException;
                                                                                                }
                                                                                                bl = entity instanceof Player;
                                                                                                callSite8 = callSite2;
                                                                                                if (l10 < 0L) break block194;
                                                                                                if (callSite8 != false) break block195;
                                                                                                if (!bl) break block196;
                                                                                                entity2 = entity;
                                                                                                if (l10 < 0L || callSite2 != false) break block197;
                                                                                                if (entity2 == l_.l.player) {
                                                                                                    return false;
                                                                                                }
                                                                                                entity2 = entity;
                                                                                            }
                                                                                            Object object2 = ((Player)entity2).isCreative();
                                                                                            CallSite callSite9 = callSite2;
                                                                                            if (l10 > 0L) {
                                                                                                if (callSite9 == false) {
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
                                                                                                callSite9 = callSite2;
                                                                                            }
                                                                                            if (l10 > 0L) {
                                                                                                if (callSite9 == false) {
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
                                                                                                    object2 = this.af.i(objectArray3);
                                                                                                }
                                                                                                callSite9 = callSite2;
                                                                                            }
                                                                                            if (l10 > 0L) {
                                                                                                if (callSite9 == false) {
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
                                                                                                    objectArray4[1] = l16;
                                                                                                    objectArray4[0] = entity;
                                                                                                    object2 = StringDecryptor.a("r", (Object)objectArray4, (long)8477931811060941058L, (long)l10);
                                                                                                }
                                                                                                callSite9 = callSite2;
                                                                                            }
                                                                                            if (l10 > 0L) {
                                                                                                if (callSite9 == false) {
                                                                                                    try {
                                                                                                        if (object2) {
                                                                                                            return this.X.a();
                                                                                                        }
                                                                                                    }
                                                                                                    catch (MatchException matchException) {
                                                                                                        throw matchException;
                                                                                                    }
                                                                                                    catch (MatchException matchException) {
                                                                                                        throw matchException;
                                                                                                    }
                                                                                                    Object[] objectArray5 = new Object[2];
                                                                                                    objectArray5[1] = entity;
                                                                                                    objectArray5[0] = l15;
                                                                                                    object2 = StringDecryptor.a("r", (Object)objectArray5, (long)8503744175282701473L, (long)l10);
                                                                                                }
                                                                                                callSite9 = callSite2;
                                                                                            }
                                                                                            if (callSite9 != false) return object2;
                                                                                            try {
                                                                                                if (!object2) return true;
                                                                                                return false;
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
                                                                                    callSite8 = callSite2;
                                                                                }
                                                                                if (l10 > 0L) {
                                                                                    if (callSite8 == false) {
                                                                                        try {
                                                                                            if (!bl) return false;
                                                                                        }
                                                                                        catch (MatchException matchException) {
                                                                                            throw matchException;
                                                                                        }
                                                                                        catch (MatchException matchException) {
                                                                                            throw matchException;
                                                                                        }
                                                                                        Object[] objectArray6 = new Object[2];
                                                                                        objectArray6[1] = l13;
                                                                                        objectArray6[0] = entity.getType();
                                                                                        bl = this.af.i(objectArray6);
                                                                                    }
                                                                                    callSite8 = callSite2;
                                                                                }
                                                                                if (callSite8 != false) return bl;
                                                                                if (!bl) return false;
                                                                                return true;
                                                                            }
                                                                            object = entity instanceof Player;
                                                                        }
                                                                        callSite7 = callSite2;
                                                                    }
                                                                    if (l10 > 0L) {
                                                                        if (callSite7 == false) {
                                                                            block198: {
                                                                                Entity entity3;
                                                                                block199: {
                                                                                    try {
                                                                                        if (object == false) break block198;
                                                                                    }
                                                                                    catch (MatchException matchException) {
                                                                                        throw matchException;
                                                                                    }
                                                                                    catch (MatchException matchException) {
                                                                                        throw matchException;
                                                                                    }
                                                                                    entity3 = entity;
                                                                                    if (l10 < 0L || callSite2 != false) break block199;
                                                                                    if (entity3 == l_.l.player) {
                                                                                        return false;
                                                                                    }
                                                                                    entity3 = entity;
                                                                                }
                                                                                Object object3 = ((Player)entity3).isCreative();
                                                                                CallSite callSite10 = callSite2;
                                                                                if (l10 > 0L) {
                                                                                    if (callSite10 == false) {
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
                                                                                    callSite10 = callSite2;
                                                                                }
                                                                                if (l10 >= 0L) {
                                                                                    if (callSite10 == false) {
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
                                                                                        Object[] objectArray7 = new Object[2];
                                                                                        objectArray7[1] = l16;
                                                                                        objectArray7[0] = entity;
                                                                                        object3 = StringDecryptor.a("r", (Object)objectArray7, (long)8477931811060941058L, (long)l10);
                                                                                    }
                                                                                    callSite10 = callSite2;
                                                                                }
                                                                                if (l10 >= 0L) {
                                                                                    if (callSite10 == false) {
                                                                                        try {
                                                                                            if (object3) {
                                                                                                return this.X.a();
                                                                                            }
                                                                                        }
                                                                                        catch (MatchException matchException) {
                                                                                            throw matchException;
                                                                                        }
                                                                                        catch (MatchException matchException) {
                                                                                            throw matchException;
                                                                                        }
                                                                                        Object[] objectArray8 = new Object[2];
                                                                                        objectArray8[1] = entity;
                                                                                        objectArray8[0] = l15;
                                                                                        object3 = StringDecryptor.a("r", (Object)objectArray8, (long)8503744175282701473L, (long)l10);
                                                                                    }
                                                                                    callSite10 = callSite2;
                                                                                }
                                                                                if (callSite10 != false) return object3;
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
                                                                                object3 = this.W.a();
                                                                                return object3;
                                                                            }
                                                                            object = entity instanceof Villager;
                                                                        }
                                                                        callSite7 = callSite2;
                                                                    }
                                                                    if (l10 > 0L) {
                                                                        if (callSite7 == false) {
                                                                            try {
                                                                                if (object != false) {
                                                                                    return this.Y.a();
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
                                                                        callSite7 = callSite2;
                                                                    }
                                                                    if (callSite7 != false) break block205;
                                                                    try {
                                                                        if (object != false) break block200;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw matchException;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw matchException;
                                                                    }
                                                                    object = entity instanceof ZombifiedPiglin;
                                                                    if (callSite2 != false) break block201;
                                                                    if (object == false) break block206;
                                                                    pathfinderMob = (ZombifiedPiglin)entity;
                                                                    Object[] objectArray9 = new Object[2];
                                                                    objectArray9[1] = l14;
                                                                    objectArray9[0] = pathfinderMob;
                                                                    object = s6.b(objectArray9);
                                                                    callSite6 = callSite2;
                                                                    if (l10 <= 0L) break block207;
                                                                    if (callSite6 == false) {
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
                                                                    break block201;
                                                                }
                                                                object = entity instanceof EnderMan;
                                                            }
                                                            callSite6 = callSite2;
                                                        }
                                                        if (callSite6 != false) break block208;
                                                        if (object == false) break block209;
                                                        pathfinderMob = (EnderMan)entity;
                                                        object = s6.a(new Object[]{pathfinderMob});
                                                        callSite5 = callSite2;
                                                        if (l10 <= 0L) break block210;
                                                        if (callSite5 == false) {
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
                                                callSite5 = callSite2;
                                            }
                                            if (callSite5 != false) break block211;
                                            if (object == false) break block212;
                                            pathfinderMob = (IronGolem)entity;
                                            Object[] objectArray10 = new Object[2];
                                            objectArray10[1] = pathfinderMob;
                                            objectArray10[0] = l12;
                                            object = s6.c(objectArray10);
                                            callSite4 = callSite2;
                                            if (l10 <= 0L) break block213;
                                            if (callSite4 == false) {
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
                                    callSite4 = callSite2;
                                }
                                if (callSite4 != false) break block214;
                                if (object == false) break block215;
                                pathfinderMob = (Wolf)entity;
                                object = s6.d(new Object[]{pathfinderMob});
                                callSite3 = callSite2;
                                if (l10 <= 0L) break block216;
                                if (callSite3 == false) {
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
                        callSite3 = callSite2;
                    }
                    if (callSite3 != false) break block205;
                    if (object == false) break block200;
                    pathfinderMob = (Llama)entity;
                    object = pathfinderMob.isAggressive();
                    callSite = callSite2;
                    if (l10 <= 0L) break block217;
                    if (callSite == false) {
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
                Object[] objectArray11 = new Object[2];
                objectArray11[1] = l11;
                objectArray11[0] = entity;
                object = uU.a(objectArray11);
            }
            callSite = callSite2;
        }
        if (l10 >= 0L) {
            if (callSite == false) {
                try {
                    if (object != false) {
                        return this.Z.a();
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray12 = new Object[2];
                objectArray12[1] = l;
                objectArray12[0] = entity;
                object = uU.b(objectArray12);
            }
            callSite = callSite2;
        }
        if (callSite != false) return (boolean)object;
        try {
            if (object != false) {
                return this.aa.a();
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

    private static /* synthetic */ Float lambda$getTargetList$0(Entity entity) {
        return Float.valueOf(entity.distanceTo(l_.l.player));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        bb = 93964195589058L;
        fb = new HashMap(13);
        long l = bb ^ 0x972217FF2A6L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -9067921442841439355L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                mb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new l_();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

