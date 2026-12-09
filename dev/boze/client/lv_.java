/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Boze;
import dev.boze.client.DoubleOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.Q;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.fW;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.r1;
import dev.boze.client.rP;
import dev.boze.client.s_;
import dev.boze.client.v__;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.EggItem;
import net.minecraft.world.item.EnderpearlItem;
import net.minecraft.world.item.ExperienceBottleItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SnowballItem;
import net.minecraft.world.item.SplashPotionItem;
import net.minecraft.world.item.TridentItem;

public class lv_
extends Module {
    public static final lv_ x;
    private final ModeOption y;
    private final IntOption z;
    private final IntOption A;
    private final IntOption B;
    private final IntOption C;
    private final BooleanOption D;
    private final BooleanOption E;
    private final BooleanOption F;
    public final BooleanOption G;
    public final DoubleOption H;
    private final DoubleOption I;
    private final rP J;
    private final BooleanOption K;
    private final BooleanOption L;
    private final BooleanOption M;
    private final BooleanOption N;
    private final BooleanOption O;
    private final BooleanOption P;
    private final BooleanOption Q;
    private final Timer R;
    private static final long S;
    private static final Map V;

    public lv_() {
        long l;
        long l10 = l = S ^ 0x2D4BEBBA8211L;
        long l11 = l10 ^ 0x6941A2CD2D45L;
        long l12 = l10 ^ 0x2B0480FEF655L;
        super("FastProjectile", "Shoot and throw projectiles faster", ModuleCategory.Combat, l12);
        this.y = new ModeOption("Mode", dev.boze.client.Q.Old2b, "Mode for FastProjectile\n - Old2b: Old 2b2t FastProjectile exploit\n - PaperClip: FastProjectile using PaperClip\n - Protocol: 1.12 FastProjectile exploit\n");
        this.z = new IntOption("Runs", 8, 1, 200, 1, "Runs", () -> {
            boolean bl;
            long l = S ^ 0x331F0519C0CCL;
            try {
                bl = this.y.a() == dev.boze.client.Q.Protocol;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.A = new IntOption("Buffer", 10, 0, 200, 1, "Buffer", () -> {
            boolean bl;
            long l = S ^ 0x5FCA05123DD3L;
            try {
                bl = this.y.a() == dev.boze.client.Q.Protocol;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.B = new IntOption("Teleports", 0, 0, 100, 1, "Teleports", () -> {
            boolean bl;
            long l = S ^ 0x10977890D571L;
            try {
                bl = this.y.a() == dev.boze.client.Q.Protocol;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.C = new IntOption("Interval", 25, 0, 100, 1, "Interval", () -> {
            boolean bl;
            long l = S ^ 0x65AD8ED38953L;
            try {
                bl = this.y.a() == dev.boze.client.Q.Protocol;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.D = new BooleanOption("Move", true, "Move while shooting", () -> {
            boolean bl;
            long l = S ^ 0x574FB5D5B7BCL;
            try {
                bl = this.y.a() == dev.boze.client.Q.Protocol;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.E = new BooleanOption("Rotate", false, "Rotate", () -> {
            boolean bl;
            long l = S ^ 0x13D7B832D741L;
            try {
                bl = this.y.a() != dev.boze.client.Q.Protocol;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.F = new BooleanOption("Minimize", false, "Minimizes movement", () -> {
            boolean bl;
            long l = S ^ 0x602CA3E29B40L;
            try {
                bl = this.y.a() == dev.boze.client.Q.Old2b;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.G = new BooleanOption("Diagonal", false, "Make Trajectories show a 2nd diagonal path when needed\nIf you're looking between two axis when shooting\nThe arrow will accelerate faster along the diagonal\nSo it will not go exactly where you are looking\n", () -> {
            boolean bl;
            long l = S ^ 0x6D86911BB8E6L;
            try {
                bl = this.y.a() == dev.boze.client.Q.PaperClip;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.H = new DoubleOption("Factor", 1.0, 0.1, 20.0, 0.1, "Factor", () -> {
            boolean bl;
            long l = S ^ 0x2BC7B1A40847L;
            try {
                bl = this.y.a() != dev.boze.client.Q.Protocol;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.I = new DoubleOption("Cooldown", 5.0, 0.0, 10.0, 0.1, "Cooldown in seconds");
        this.J = new rP("Selection", "Projectile selection");
        this.K = new BooleanOption("Bows", true, l11, "Apply on bows", (Option)this.J);
        this.L = new BooleanOption("Tridents", true, l11, "Apply on tridents", (Option)this.J);
        this.M = new BooleanOption("EPearls", false, l11, "Apply on ender pearls", (Option)this.J);
        this.N = new BooleanOption("Xp", false, l11, "Apply on xp", (Option)this.J);
        this.O = new BooleanOption("Eggs", false, l11, "Apply on eggs", (Option)this.J);
        this.P = new BooleanOption("SplashPotions", false, l11, "Apply on splash potions", (Option)this.J);
        this.Q = new BooleanOption("Snowballs", false, l11, "Apply on snowballs", (Option)this.J);
        this.R = new Timer();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fW var1_1) {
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
        Object v20 = null;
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
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object v42 = null;
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object[] v46 = new Object[0];
        Object v47 = null;
        Object v48 = null;
        Object v49 = null;
        Object v5 = null;
        Object v50 = null;
        Object v51 = null;
        Object v52 = null;
        Object v53 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        long var10_6 = 0L;
        long var12_7 = 0L;
        Object var14_8 = null;
        Object var15_10 = null;
        Object var15_11 = null;
        Object var15_9 = null;
        Object var16_19 = null;
        Object var16_20 = null;
        Object var17_12 = null;
        Object var17_13 = null;
        Object var19_14 = null;
        Object var21_15 = null;
        Object var23_16 = null;
        Object var24_17 = null;
        Object var24_18 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block74: {
            block71: {
                v0 = var2_2 = lv_.S ^ 45131739636982L;
                var4_3 = v0 ^ 42202775863095L;
                var6_4 = v0 ^ 5262211439974L;
                var8_5 = v0 ^ 42522413906674L;
                var10_6 = v0 ^ 75763299342519L;
                var12_7 = v0 ^ 78428907751195L;
                var14_8 = v__.b();
                try {
                    v1 = new Object[1];
                    v1[0] = var6_4;
                    if (!r1.a(v1)) {
                        return;
                    }
                }
                catch (MatchException v2) {
                    throw new RuntimeException(v2);
                }
                try {
                    try {
                        if (!(var1_1.c instanceof ServerboundPlayerActionPacket)) break block71;
                    }
                    catch (MatchException v3) {
                        throw new RuntimeException(v3);
                    }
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
                {
                    if (!((ServerboundPlayerActionPacket)var1_1.c).getAction().equals((Object)ServerboundPlayerActionPacket.Action.RELEASE_USE_ITEM)) break block71;
                }
                v9 = new Object[1];
                v9[0] = var8_5;
                if (this.b(v9)) { /* pseudo: GOTO lbl_1000 */ }
            }
            try {
                try {
                    if (var1_1.c instanceof ServerboundUseItemPacket == false) return;
                }
                catch (MatchException v10) {
                    throw new RuntimeException(v10);
                }
                v11 = new Object[2];
                v11[1] = lv_.l.player.getItemInHand(((ServerboundUseItemPacket)var1_1.c).getHand()).getItem();
                v11[0] = var10_6;
                v12 = this.a(v11);
            }
            catch (MatchException v13) {
                throw new RuntimeException(v13);
            }
            try {
                try {
                    if (v12 == false) return;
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
                    throw new RuntimeException(v16);
                }
            }
lbl_1000:
            // 2 sources

            {
                v17 = this;
            }
            v18 = new Object[2];
            v18[1] = this.I.a(new Object[0]) * 1000.0;
            v18[0] = var12_7;
            if (!v17.R.a(v18)) {
                return;
            }
            try {
                if (this.y.a() == dev.boze.client.Q.Old2b) {
                }
                // pseudo: GOTO lbl156
            }
            catch (MatchException v19) {
                throw new RuntimeException(v19);
            }
            for (var15_9 = 0; var15_9 < (int)(this.H.a(new Object[0]) * 10.0); ++var15_9) {
                block72: {
                    try {
                        try {
                            if (!this.E.a().booleanValue()) break block72;
                        }
                        catch (MatchException v20) {
                            throw new RuntimeException(v20);
                        }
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
                        v23(lv_.l.player.getX(), lv_.l.player.getY() + (this.F.a() != false ? 1.3E-13 : 4.3E-13), lv_.l.player.getZ(), ((ClientPlayerEntityAccessor)lv_.l.player).getLastYawClient(), ((ClientPlayerEntityAccessor)lv_.l.player).getLastPitchClient(), true, lv_.l.player.horizontalCollision);
                        lv_.l.player.connection.send(v23);
                    }
                    lv_.l.player.connection.send(new ServerboundMovePlayerPacket.PosRot(lv_.l.player.getX(), lv_.l.player.getY() + (this.F.a() != false ? 2.7E-13 : 8.4E-13), lv_.l.player.getZ(), ((ClientPlayerEntityAccessor)lv_.l.player).getLastYawClient(), ((ClientPlayerEntityAccessor)lv_.l.player).getLastPitchClient(), false, lv_.l.player.horizontalCollision));
                    continue;
                }
                try {
                    v24 = lv_.l.player.connection;
                    v25 = v26;
                    v27 = v26;
                    v28 = lv_.l.player.getX();
                    v29 = lv_.l.player.getY();
                    v30 = this.F.a() != false ? 1.3E-13 : 4.3E-13;
                }
                catch (MatchException v31) {
                    throw new RuntimeException(v31);
                }
                v25(v28, v29 + v30, lv_.l.player.getZ(), true, lv_.l.player.horizontalCollision);
                v24.send(v27);
                lv_.l.player.connection.send(new ServerboundMovePlayerPacket.Pos(lv_.l.player.getX(), lv_.l.player.getY() + (this.F.a() != false ? 2.7E-13 : 8.4E-13), lv_.l.player.getZ(), false, lv_.l.player.horizontalCollision));
            }
            try {
                return;
lbl156:
                // 1 sources

                v32 = this.y.a();
                v33 = dev.boze.client.Q.PaperClip;
            }
            catch (MatchException v34) {
                throw new RuntimeException(v34);
            }
            if (v32 != v33) break block74;
            lv_.l.player.connection.send(new ServerboundPlayerCommandPacket(lv_.l.player, ServerboundPlayerCommandPacket.Action.START_SPRINTING));
            var15_10 = lv_.l.player.getX();
            var17_12 = lv_.l.player.getY();
            var19_14 = lv_.l.player.getZ();
            var21_15 = this.H.a(new Object[0]) / 10.0 * Math.sqrt(500.0);
            var23_16 = lv_.l.player.getViewVector(1.0f).scale(var21_15);
            try {
                if (this.E.a().booleanValue()) {
                }
                // pseudo: GOTO lbl190
            }
            catch (MatchException v35) {
                throw new RuntimeException(v35);
            }
            for (var24_17 = 0; var24_17 < 4; ++var24_17) {
                try {
                    lv_.l.player.connection.send(new ServerboundMovePlayerPacket.PosRot(var15_10, var17_12, var19_14, lv_.l.player.getYRot(), lv_.l.player.getXRot(), true, lv_.l.player.horizontalCollision));
                    continue;
                }
                catch (MatchException v36) {
                    throw new RuntimeException(v36);
                }
            }
            lv_.l.player.connection.send(new ServerboundMovePlayerPacket.PosRot(var15_10 - var23_16.x, var17_12, var19_14 - var23_16.z, lv_.l.player.getYRot(), lv_.l.player.getXRot(), true, lv_.l.player.horizontalCollision));
            lv_.l.player.connection.send(new ServerboundMovePlayerPacket.PosRot(var15_10, var17_12, var19_14, lv_.l.player.getYRot(), lv_.l.player.getXRot(), false, lv_.l.player.horizontalCollision));
            try {
                return;
lbl190:
                // 1 sources

                v37 = 0;
            }
            catch (MatchException v38) {
                throw new RuntimeException(v38);
            }
            var24_18 = v37;
            while (true) {
                if (var24_18 >= 4) {
                    lv_.l.player.connection.send(new ServerboundMovePlayerPacket.Pos(var15_10 - var23_16.x, var17_12, var19_14 - var23_16.z, true, lv_.l.player.horizontalCollision));
                    lv_.l.player.connection.send(new ServerboundMovePlayerPacket.Pos(var15_10, var17_12, var19_14, false, lv_.l.player.horizontalCollision));
                    return;
                }
                try {
                    lv_.l.player.connection.send(new ServerboundMovePlayerPacket.Pos(var15_10, var17_12, var19_14, true, lv_.l.player.horizontalCollision));
                    ++var24_18;
                }
                catch (MatchException v39) {
                    throw new RuntimeException(v39);
                }
            }
        }
        var15_11 = 0;
        while (var15_11 < this.z.a(new Object[0]) + this.A.a(new Object[0])) {
            block73: {
                try {
                    v40 = var15_11;
                }
                catch (MatchException v41) {
                    try {
                        throw new RuntimeException(v41);
                    }
                    catch (MatchException v42) {
                        throw new RuntimeException(v42);
                    }
                }
                {
                    if (v40 == 0) break block73;
                }
                try {
                    try {
                        if (var15_11 % this.C.a(new Object[0]) != 0) break block73;
                    }
                    catch (MatchException v43) {
                        throw new RuntimeException(v43);
                    }
                    v44 = Boze.a((Object[])new Object[0]).e.b;
                }
                catch (MatchException v45) {
                    throw new RuntimeException(v45);
                }
                var16_20 = v44;
                for (var17_13 = 0; var17_13 < this.B.a(new Object[0]); ++var17_13) {
                    lv_.l.player.connection.send(new ServerboundAcceptTeleportationPacket(++var16_20));
                }
            }
            v46 = new Object[3];
            v46[2] = var4_3;
            v46[1] = true;
            v46[0] = 0.001;
            var16_19 = s_.b(v46);
            try {
                v47 = lv_.l.player.connection;
                v48 = v49;
                v50 = v49;
                v51 = lv_.l.player.getX();
                v52 = this.D.a() != false ? var16_19.x : 0.0;
            }
            catch (MatchException v53) {
                throw new RuntimeException(v53);
            }
            v48(v51 + v52, lv_.l.player.getY() + 1.3E-13, lv_.l.player.getZ() + (this.D.a() != false ? var16_19.z : 0.0), ((ClientPlayerEntityAccessor)lv_.l.player).getLastYawClient(), ((ClientPlayerEntityAccessor)lv_.l.player).getLastPitchClient(), true, lv_.l.player.horizontalCollision);
            v47.send(v50);
            lv_.l.player.connection.send(new ServerboundMovePlayerPacket.PosRot(lv_.l.player.getX() + (this.D.a() != false ? var16_19.x * 2.0 : 0.0), lv_.l.player.getY() + 2.7E-13, lv_.l.player.getZ() + (this.D.a() != false ? var16_19.z * 2.0 : 0.0), ((ClientPlayerEntityAccessor)lv_.l.player).getLastYawClient(), ((ClientPlayerEntityAccessor)lv_.l.player).getLastPitchClient(), false, lv_.l.player.horizontalCollision));
            ++var15_11;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Item item = (Item)objectArray[1];
        l = S ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)8731895545312072573L, (long)l);
        boolean bl = item instanceof EnderpearlItem;
        if (callSite == null) {
            block59: {
                try {
                    if (!bl) break block59;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                boolean bl2 = this.M.a();
                if (bl2) return true;
            }
            bl = item instanceof ExperienceBottleItem;
        }
        CallSite callSite2 = callSite;
        if (l >= 0L) {
            if (callSite2 == null) {
                block60: {
                    try {
                        if (!bl) break block60;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = this.N.a();
                    if (callSite != null) return bl;
                    if (bl) return true;
                }
                bl = item instanceof EggItem;
            }
            callSite2 = callSite;
        }
        if (l >= 0L) {
            if (callSite2 == null) {
                block61: {
                    try {
                        if (!bl) break block61;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = this.O.a();
                    if (callSite != null) return bl;
                    if (bl) return true;
                }
                bl = item instanceof SplashPotionItem;
            }
            callSite2 = callSite;
        }
        if (l > 0L) {
            if (callSite2 == null) {
                block62: {
                    try {
                        if (!bl) break block62;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = this.P.a();
                    if (callSite != null) return bl;
                    if (bl) return true;
                }
                bl = item instanceof SnowballItem;
            }
            callSite2 = callSite;
        }
        if (l >= 0L) {
            if (callSite2 == null) {
                try {
                    if (!bl) return false;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = this.Q.a();
            }
            callSite2 = callSite;
        }
        if (callSite2 != null) return bl;
        if (!bl) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] objectArray) {
        CallSite callSite;
        boolean bl;
        CallSite callSite2;
        long l;
        block32: {
            block33: {
                l = (Long)objectArray[0];
                l = S ^ l;
                callSite2 = StringDecryptor.a("r", (long)1974985635153260856L, (long)l);
                bl = this.K.a();
                if (callSite2 == null) {
                    block31: {
                        try {
                            if (!bl) break block31;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        boolean bl2 = lv_.l.player.getMainHandItem().getItem() instanceof BowItem;
                        if (bl2) return true;
                        bl = lv_.l.player.getOffhandItem().getItem() instanceof BowItem;
                        callSite = callSite2;
                        if (l < 0L) break block32;
                        if (callSite != null) break block33;
                        if (bl) {
                            return true;
                        }
                    }
                    bl = this.L.a();
                }
            }
            callSite = callSite2;
        }
        if (l > 0L) {
            if (callSite == null) {
                try {
                    if (!bl) return false;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = lv_.l.player.getMainHandItem().getItem() instanceof TridentItem;
            }
            callSite = callSite2;
        }
        if (callSite != null) return bl;
        try {
            if (bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        bl = lv_.l.player.getOffhandItem().getItem() instanceof TridentItem;
        if (callSite2 != null) return bl;
        if (!bl) return false;
        return true;
    }

    static {
        S = 124829902550408L;
        V = new HashMap(13);
        x = new lv_();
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

