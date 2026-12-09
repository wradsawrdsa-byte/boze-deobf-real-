/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.BooleanOption;
import dev.boze.client.Boze;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.RotationEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.d1;
import dev.boze.client.d2;
import dev.boze.client.dS;
import dev.boze.client.dT;
import dev.boze.client.dV;
import dev.boze.client.dX;
import dev.boze.client.dZ;
import dev.boze.client.f4;
import dev.boze.client.fV;
import dev.boze.client.fY;
import dev.boze.client.gE;
import dev.boze.client.gH;
import dev.boze.client.gJ;
import dev.boze.client.gO;
import dev.boze.client.hb_;
import dev.boze.client.hc_;
import dev.boze.client.hd_;
import dev.boze.client.jX;
import dev.boze.client.kd_;
import dev.boze.client.lD;
import dev.boze.client.lO;
import dev.boze.client.lc_;
import dev.boze.client.md_;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.mixininterfaces.IBlockHitResult;
import dev.boze.client.r1;
import dev.boze.client.rP;
import dev.boze.client.rx_;
import dev.boze.client.st_;
import dev.boze.client.tE;
import dev.boze.client.tr_;
import dev.boze.client.ty_;
import dev.boze.client.uA;
import dev.boze.client.uD;
import dev.boze.client.uE;
import dev.boze.client.uU;
import dev.boze.client.uy_;
import dev.boze.client.uz_;
import dev.boze.client.v__;
import dev.boze.client.va_;
import dev.boze.client.wo;
import dev.boze.client.ww;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lr_
extends Module {
    public static final lr_ x;
    private final uA y;
    private final uD z;
    private final rP A;
    private final BooleanOption B;
    private final BooleanOption C;
    private final BooleanOption D;
    private final BooleanOption E;
    private final BooleanOption F;
    private final rP G;
    private final BooleanOption H;
    private final BooleanOption I;
    private final BooleanOption J;
    private final BooleanOption K;
    private final BooleanOption L;
    private final BooleanOption M;
    private final rx_ N;
    private final tE O;
    private HitResult[] P;
    private BlockHitResult Q;
    private hc_ R;
    private final Timer S;
    private final Timer T;
    private int U;
    private Entity V;
    public static Entity W;
    private int X;
    private static final long Y;
    private static final Map bb;

    private lr_() {
        long l;
        long l10 = l = Y ^ 0x78CA47A93391L;
        long l11 = l10 ^ 0x7BC8EFCB5AA2L;
        long l12 = l10 ^ 0x4FBFD4F56D47L;
        long l13 = l10 ^ 0x398DCDF881B2L;
        super("CrawlTrap", "Traps crawling players with blocks", ModuleCategory.Combat, l13);
        this.y = new uA();
        this.z = new uD();
        this.A = new rP("AutoDisable", "Auto disable settings");
        this.B = new BooleanOption("OnJump", false, l11, "Disable when you jump", (Option)this.A);
        this.C = new BooleanOption("OnStep", false, l11, "Disable when you step", (Option)this.A);
        this.D = new BooleanOption("OnTP", false, l11, "Disable when you teleport/chorus", (Option)this.A);
        this.E = new BooleanOption("OnDeath", true, l11, "Disable when you die", (Option)this.A);
        this.F = new BooleanOption("WhenDone", false, l11, "Disable when done trapping", (Option)this.A);
        this.G = new rP("Targets", "Entities to target");
        this.H = new BooleanOption("Custom", false, l11, "Manually pick target entities by type instead of the group toggles\n'.set crawltrap entities add <entity>' - Add an entity\n'.set crawltrap entities del <entity>' - Remove an entity\n'.set crawltrap entities list' - List entities\n'.set crawltrap entities clear' - Clear entities\n", (Option)this.G);
        this.I = new BooleanOption("Players", true, "Target players", l12, () -> {
            long l = Y ^ 0xA22374CC1B9L;
            int[] nArray = v__.b();
            boolean bl = this.H.a();
            return bl;
        }, this.G);
        this.J = new BooleanOption("Friends", false, "Target friends", l12, () -> {
            long l = Y ^ 0x18602BAD3B78L;
            int[] nArray = v__.b();
            boolean bl = this.H.a();
            return bl;
        }, this.G);
        this.K = new BooleanOption("Self", true, "Target yourself", l12, () -> {
            long l = Y ^ 0x199569599919L;
            int[] nArray = v__.b();
            boolean bl = this.H.a();
            return bl;
        }, this.G);
        this.L = new BooleanOption("Animals", false, "Target animals", l12, () -> {
            long l = Y ^ 0x1942757530FL;
            int[] nArray = v__.b();
            boolean bl = this.H.a();
            return bl;
        }, this.G);
        this.M = new BooleanOption("Monsters", false, "Target monsters", l12, () -> {
            long l = Y ^ 0x124B8281B3C2L;
            int[] nArray = v__.b();
            boolean bl = this.H.a();
            return bl;
        }, this.G);
        this.N = new rx_("Entities", "Entities to target").a(new Object[]{lr_::a});
        this.O = new tE(this, 75);
        this.P = null;
        this.Q = null;
        this.S = new Timer();
        this.T = new Timer();
        this.U = 0;
        this.V = null;
        this.X = 0;
        Boze.d.subscribe(this.y);
        this.p = true;
        this.j(new Object[]{this.y.k});
        this.z.J.d(new Object[]{() -> false});
        this.z.K.d(new Object[]{() -> false});
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String b(Object[] objectArray) {
        lr_ lr_2;
        long l;
        block5: {
            block6: {
                long l10 = (Long)objectArray[0];
                l = l10 ^ 0L;
                CallSite callSite = StringDecryptor.a("r", (long)-5069386805042572299L, (long)l10);
                lr_2 = this;
                if (callSite != null) break block5;
                if (lr_2.V == null) break block6;
                return StringDecryptor.a("\u00fd", (Object)this.V.getName(), (long)-5157826982340674212L, (long)l10);
            }
            lr_2 = this;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        return super.b(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x288D2387FEB3L;
        long l12 = l10 ^ 0x6DC56EF633CEL;
        long l13 = l10 ^ 0x670AA43A382FL;
        CallSite callSite = StringDecryptor.a("r", (long)-379796809992056598L, (long)l);
        if (callSite == null) {
            block6: {
                try {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l12;
                    if (r1.a(objectArray2)) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l11;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-431489584630601287L, (long)l);
                return;
            }
            this.P = null;
            this.z.g.e(new Object[0]);
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l13;
            this.z.c(objectArray4);
            this.V = null;
            W = null;
            this.X = 0;
        }
    }

    @Override
    public void l() {
        long l;
        long l10 = l = Y ^ 0x4201FD9A726FL;
        long l11 = l10 ^ 0x2203EF32C679L;
        long l12 = l10 ^ 0x65DB81FF0AB3L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l12;
        objectArray[0] = this;
        ty_.a(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        this.z.c(objectArray2);
    }

    @EventHandler
    public void a(gO gO2) {
        long l = Y ^ 0x45CE55F7EAC8L;
        long l10 = l ^ 0x6A4BC0E29842L;
        int[] nArray = v__.b();
        boolean bl = this.C.a();
        if (bl) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            this.m(objectArray);
        }
    }

    @EventHandler
    public void a(fY fY2) {
        long l = Y ^ 0x9E1BA5AAB50L;
        long l10 = l ^ 0x26642F4FD9DAL;
        int[] nArray = v__.b();
        boolean bl = fY2.d instanceof DeathScreen;
        if (bl) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            this.m(objectArray);
        }
    }

    @EventHandler
    public void a(fV fV2) {
        long l = Y ^ 0x5C1581ED48BFL;
        long l10 = l ^ 0x739014F83A35L;
        Packet packet = fV2.c;
        int[] nArray = v__.b();
        Packet packet2 = packet;
        ClientboundPlayerPositionPacket clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet2;
        int n = this.D.a().booleanValue();
        if (n > 0) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            this.m(objectArray);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gE gE2) {
        boolean bl;
        long l;
        long l10 = l = Y ^ 0x7E71375354FEL;
        long l11 = l10 ^ 0x5BBCD065F7BFL;
        long l12 = l10 ^ 0x3FEDBEF46F12L;
        long l13 = l10 ^ 0x59AB4B362C22L;
        long l14 = l10 ^ 0x57217C267174L;
        long l15 = l10 ^ 0x5F4E162D80ABL;
        int[] nArray = v__.b();
        try {
            if (this.z.a()) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (this.R == null) {
            Object[] objectArray = new Object[2];
            objectArray[1] = l13;
            objectArray[0] = this;
            ty_.a(objectArray);
            this.S.a(new Object[0]);
            return;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = this.z.M;
        objectArray[1] = l12;
        objectArray[0] = (dV)this.z.L.a();
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l11;
        objectArray2[0] = uy_.a(objectArray);
        int n = tr_.i(objectArray2);
        try {
            if (n == -1) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        int n10 = lr_.l.player.getInventory().getSelectedSlot();
        if (n10 == n) {
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = n;
            objectArray3[2] = l15;
            objectArray3[1] = 75;
            objectArray3[0] = this;
            ty_.a(objectArray3);
            return;
        }
        try {
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = this.z.i.d(new Object[0]) * 50.0;
            objectArray4[0] = l14;
            bl = this.S.a(objectArray4);
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!bl) return;
        lr_ lr_2 = this;
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = n;
        objectArray5[2] = l15;
        objectArray5[1] = 75;
        objectArray5[0] = lr_2;
        if (!ty_.a(objectArray5)) return;
        this.S.a(new Object[0]);
        this.z.i.e(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object[] v14 = new Object[0];
        Object[] v15 = new Object[0];
        Object[] v16 = new Object[0];
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object[] v20 = new Object[0];
        Object v21 = null;
        Object[] v22 = new Object[0];
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object[] v29 = new Object[0];
        Object v3 = null;
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object[] v34 = new Object[0];
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        Object[] v41 = new Object[0];
        Object[] v7 = new Object[0];
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        Object var20_11 = null;
        Object var21_12 = null;
        Object var22_13 = null;
        Object var23_14 = null;
        Object var24_15 = null;
        Object var25_16 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block70: {
            block71: {
                block75: {
                    block69: {
                        block78: {
                            block76: {
                                block77: {
                                    block67: {
                                        block68: {
                                            var2_2 = (Long)var1_1[0];
                                            v0 = var2_2 = lr_.Y ^ var2_2;
                                            var4_3 = v0 ^ 83970789346864L;
                                            var6_4 = v0 ^ 24643110478481L;
                                            var8_5 = v0 ^ 88974482675441L;
                                            var10_6 = v0 ^ 99871910989570L;
                                            var12_7 = v0 ^ 132425508908023L;
                                            var14_8 = v0 ^ 56842837139675L;
                                            var16_9 = v0 ^ 40127848295790L;
                                            var18_10 = v0 ^ 81926245140361L;
                                            var20_11 = StringDecryptor.a("r", (long)-6442242909511643960L, (long)var2_2);
                                            v1 = this.B.a();
                                            if (var20_11 == null) {
                                                block66: {
                                                    try {
                                                        if (!v1) break block66;
                                                    }
                                                    catch (MatchException v2) {
                                                        throw v2;
                                                    }
                                                    catch (MatchException v3) {
                                                        throw v3;
                                                    }
                                                    v1 = lr_.l.player.input.keyPresses.jump();
                                                    v4 = var20_11;
                                                    if (var2_2 <= 0L) break block67;
                                                    if (v4 != null) break block68;
                                                    if (!v1) break block66;
                                                    v7 = new Object[1];
                                                    v7[0] = var6_4;
                                                    StringDecryptor.a("\u00fd", (Object)this, (Object)v7, (long)-6475837173008386661L, (long)var2_2);
                                                    return false;
                                                }
                                                v1 = this.z.c.a();
                                            }
                                        }
                                        v4 = var20_11;
                                    }
                                    if (var2_2 <= 0L) break block76;
                                    if (v4 != null) break block77;
                                    try {
                                        if (v1) {
                                        }
                                        // pseudo: GOTO lbl_1000
                                    }
                                    catch (MatchException v8) {
                                        throw v8;
                                    }
                                    catch (MatchException v9) {
                                        throw v9;
                                    }
                                    v1 = this.z.a();
                                }
                                v4 = var20_11;
                            }
                            if (v4 == null) {
                                // pseudo: if (!v1) goto lbl_1000
                                // 1 sources

                                {
                                    v1 = true;
                                    // pseudo: GOTO lbl66
                                }
                            }
                            break block78;
                            // 2 sources

                            {
                                v1 = false;
                            }
                        }
                        v10 = new Object[2];
                        v10[1] = var10_6;
                        v10[0] = v1;
                        v11 /* !! */  = StringDecryptor.a("r", (Object)v10, (long)-6583213414101206745L, (long)var2_2);
                        if (var20_11 == null) {
                            try {
                                if (v11 /* !! */  != false) {
                                    return false;
                                }
                            }
                            catch (MatchException v12) {
                                throw v12;
                            }
                            catch (MatchException v13) {
                                throw v13;
                            }
                            v14 = new Object[3];
                            v14[2] = this.z.M;
                            v14[1] = var12_7;
                            v14[0] = (dV)this.z.L.a();
                            v15 = new Object[1];
                            v15[0] = var8_5;
                            v16 = new Object[3];
                            v16[2] = this.z.a(v15);
                            v16[1] = uy_.a(v14);
                            v16[0] = var16_9;
                            v11 /* !! */  = (CallSite)tr_.h(v16);
                        }
                        v17 /* !! */  = var21_12 = v11 /* !! */ ;
                        if (var20_11 != null) return (boolean)v17 /* !! */ ;
                        try {
                            if (v17 /* !! */  != -1) break block69;
                        }
                        catch (MatchException v18) {
                            throw v18;
                        }
                        catch (MatchException v19) {
                            throw v19;
                        }
                        v17 /* !! */  = (CallSite)false;
                        return (boolean)v17 /* !! */ ;
                    }
                    v20 = new Object[1];
                    v20[0] = var4_3;
                    var22_13 = StringDecryptor.a("\u00fd", (Object)this, (Object)v20, (long)-6427474589004162377L, (long)var2_2);
                    this.V = null;
                    var23_14 = var22_13.iterator();
                    block56: while (var23_14.hasNext()) {
                        v21 /* !! */  = var23_14.next();
                        do {
                            block72: {
                                block73: {
                                    block74: {
                                        var24_15 = (LivingEntity)v21 /* !! */ ;
                                        v22 = new Object[2];
                                        v22[1] = var24_15;
                                        v22[0] = var14_8;
                                        var25_16 = uD.b(v22);
                                        cfr_temp_0 = Math.floor(var24_15.getEyeY()) - Math.floor(var24_15.getY());
                                        v23 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                        v24 = var20_11;
                                        if (var2_2 < 0L) break block70;
                                        if (v24 != null) break block71;
                                        try {
                                            v25 = var20_11;
                                            if (var2_2 < 0L) break block72;
                                            if (v25 != null) break block73;
                                        }
                                        catch (MatchException v26) {
                                            throw v26;
                                        }
                                        catch (MatchException v27) {
                                            throw v27;
                                        }
                                        if (v23) break block74;
                                        v29 = new Object[4];
                                        v29[3] = var18_10;
                                        v29[2] = dS.Above;
                                        v29[1] = var25_16;
                                        v29[0] = this.z;
                                        this.P = uz_.a(v29);
                                        this.V = var24_15;
                                        if (this.P.length <= 0) continue block56;
                                    }
                                    v31 = this.z.a();
                                }
                                v25 = var20_11;
                            }
                            if (v25 == null) {
                                try {
                                    if (v31 == false) continue block56;
                                }
                                catch (MatchException v32) {
                                    throw v32;
                                }
                                catch (MatchException v33) {
                                    throw v33;
                                }
                                lr_.W = var24_15;
                                v34 = new Object[4];
                                v34[3] = var18_10;
                                v34[2] = dS.Above;
                                v34[1] = var25_16;
                                v34[0] = this.z;
                                this.P = uz_.a(v34);
                                lr_.W = null;
                                this.V = var24_15;
                                v31 = this.P.length;
                            }
                            if (v31 <= 0) continue block56;
                            v21 /* !! */  = this;
                        } while (var2_2 < 0L);
                    }
                    try {
                        if (v21 /* !! */ .P == null) break block75;
                    }
                    catch (MatchException v35) {
                        throw v35;
                    }
                    catch (MatchException v36) {
                        throw v36;
                    }
                    v37 = this.P.length;
                    if (v37 != 0) return true;
                }
                v23 = this.F.a();
            }
            v24 = var20_11;
        }
        if (v24 != null) return v23;
        try {
            if (v23 == false) return false;
        }
        catch (MatchException v39) {
            throw v39;
        }
        catch (MatchException v40) {
            throw v40;
        }
        v41 = new Object[1];
        v41[0] = var6_4;
        StringDecryptor.a("\u00fd", (Object)this, (Object)v41, (long)-6475837173008386661L, (long)var2_2);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    @EventHandler(priority=78)
    public void a(hb_ hb_2) {
        boolean bl;
        long l;
        int n;
        block10: {
            block9: {
                long l10 = Y ^ 0x6E9D835A36FFL;
                long l11 = l10 ^ 0x765F44B91C24L;
                n = (int)(l11 >>> 32);
                l = l11 << 32 >>> 32;
                int[] nArray = v__.b();
                uD uD2 = this.z;
                if (uD2.d.a() == dZ.Mouse) break block9;
                bl = hb_2.a(new Object[0]);
                break block10;
            }
            return;
        }
        if (!bl) {
            return;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = n;
        objectArray[0] = hc_2 -> {
            long l;
            long l10 = l = Y ^ 0x3819ED92A90CL;
            long l11 = l10 ^ 0x6CB35C48CB88L;
            long l12 = l10 ^ 0x56333EEB3CACL;
            Object[] objectArray = new Object[1];
            objectArray[0] = l11;
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = true;
            objectArray2[2] = hc_2;
            objectArray2[1] = l12;
            objectArray2[0] = lD.b(objectArray);
            BlockHitResult blockHitResult = va_.b(objectArray2);
            int[] nArray = v__.b();
            BlockHitResult blockHitResult2 = blockHitResult;
            boolean bl = blockHitResult2.getDirection() == this.Q.getDirection();
            return bl;
        };
        hb_2.a(new Object[]{this.R.c(objectArray)});
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=78)
    public void a(f4 f42) {
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        block44: {
            block43: {
                lr_ lr_2;
                block39: {
                    block42: {
                        block38: {
                            long l16 = l15 = Y ^ 0x742356A37012L;
                            long l17 = l16 ^ 0x1EEE8EC7CFE5L;
                            l14 = l16 ^ 0x4C23B9BF7AC8L;
                            l13 = l16 ^ 0x6377B36EB4A6L;
                            l12 = l16 ^ 0x13E61688063AL;
                            l11 = l16 ^ 0x2089E7791296L;
                            l10 = l16 ^ 0x1A0985DAE5B2L;
                            l = l16 ^ 0x2386BB2A546EL;
                            int[] nArray = v__.b();
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l17;
                            try {
                                if (!r1.a(objectArray)) break block38;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (!f42.a(new Object[0])) break block42;
                        }
                        return;
                    }
                    try {
                        if (lr_.l.gui.screen() == null) break block39;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (!(lr_.l.gui.screen() instanceof wo)) {
                        return;
                    }
                }
                if (this.z.a()) break block43;
                try {
                    lr_2 = this;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (lr_2.z.d.a() != dZ.Normal) break block44;
            }
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l14;
        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)401778751739929367L, (long)l15) == false) {
            return;
        }
        hc_ hc_2 = new hc_(lr_.l.player);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l13;
        hc_ hc_3 = this.R.b(objectArray2);
        hc_ hc_4 = hc_3.h(new Object[]{hc_2});
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = hc_4;
        objectArray3[0] = l12;
        Pair[] pairArray = hc_.a(objectArray3);
        Pair pair = pairArray[0];
        Pair[] pairArray2 = pairArray;
        int n = pairArray2.length;
        int n10 = 0;
        while (true) {
            block41: {
                BlockHitResult blockHitResult;
                Pair pair2;
                block40: {
                    if (n10 >= n) {
                        f42.d += ((Double)pair.getFirst()).doubleValue();
                        f42.e += ((Double)pair.getSecond()).doubleValue();
                        f42.b(new Object[]{true});
                        return;
                    }
                    pair2 = pairArray2[n10];
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l11;
                    Object[] objectArray5 = new Object[3];
                    objectArray5[2] = pair2;
                    objectArray5[1] = hc_2;
                    objectArray5[0] = l;
                    Object[] objectArray6 = new Object[4];
                    objectArray6[3] = true;
                    objectArray6[2] = hc_.l(objectArray5);
                    objectArray6[1] = l10;
                    objectArray6[0] = lD.b(objectArray4);
                    blockHitResult = va_.b(objectArray6);
                    try {
                        if (blockHitResult.getType() != HitResult.Type.MISS) break block40;
                        break block41;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                }
                if (blockHitResult.getBlockPos() == this.Q.getBlockPos() && blockHitResult.getDirection() == this.Q.getDirection()) {
                    pair = pair2;
                }
            }
            ++n10;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=78)
    public void a(RotationEvent rotationEvent) {
        block27: {
            long l;
            long l10 = l = Y ^ 0x48E89EDDD81EL;
            long l11 = l10 ^ 0x446CFC27B6E1L;
            long l12 = l10 ^ 0x55949AC08D35L;
            long l13 = l10 ^ 0x4A0F9C69B2EAL;
            long l14 = l10 ^ 0x517427902A47L;
            long l15 = l10 ^ 0x29CB71923C5CL;
            long l16 = l10 ^ 0x7F3CE53C4813L;
            long l17 = l10 ^ 0x478478FA7BEAL;
            long l18 = l10 ^ 0x479AB31E8B5BL;
            int[] nArray = v__.b();
            if (this.z.b()) {
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            this.z.e(objectArray);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l11;
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = this.z.d(new Object[0]);
            objectArray3[1] = l14;
            objectArray3[0] = this.z.a((Object[])objectArray2).interactMode;
            if (rotationEvent.b(objectArray3)) {
                return;
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l13;
            if (StringDecryptor.a("r", (Object)objectArray4, (long)-5812254060978572284L, (long)l) != false) {
                return;
            }
            if (this.U > 0) {
                --this.U;
                return;
            }
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l17;
            if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-5955883209938246807L, (long)l) == false) {
                return;
            }
            if (!this.z.d(new Object[0])) break block27;
            for (int i = 0; i < this.P.length; ++i) {
                boolean bl;
                Vec3 vec3;
                block25: {
                    boolean bl2;
                    block29: {
                        block26: {
                            BlockPos blockPos;
                            block28: {
                                HitResult hitResult = this.P[i];
                                vec3 = hitResult.getLocation();
                                bl = false;
                                if (!(hitResult instanceof BlockHitResult)) break block25;
                                BlockHitResult blockHitResult = (BlockHitResult)hitResult;
                                blockPos = blockHitResult.getBlockPos();
                                Vec3 vec32 = ((IBlockHitResult)((Object)blockHitResult)).boze$getAttack();
                                if (vec32 == null) break block28;
                                AABB aABB = lO.S.makeBoundingBox(vec32);
                                if (aABB.contains(lr_.l.player.getEyePosition())) continue;
                                vec3 = vec32;
                                bl = true;
                                break block25;
                            }
                            try {
                                if (!lr_.l.level.getBlockState(blockPos).isAir()) break block25;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray6 = new Object[1];
                            objectArray6[0] = l11;
                            if (this.z.a(objectArray6) != d1.Grim) break block26;
                            bl2 = true;
                            break block29;
                        }
                        bl2 = false;
                    }
                    Object[] objectArray7 = new Object[2];
                    objectArray7[1] = bl2;
                    objectArray7[0] = l16;
                    if (StringDecryptor.a("r", (Object)objectArray7, (long)-6024584753158863106L, (long)l) != false) continue;
                }
                Object[] objectArray8 = new Object[2];
                objectArray8[1] = vec3;
                objectArray8[0] = l18;
                rotationEvent.c(objectArray8);
                this.X = i;
                Object[] objectArray9 = new Object[3];
                objectArray9[2] = bl;
                objectArray9[1] = rotationEvent;
                objectArray9[0] = l15;
                this.z.d(objectArray9);
                return;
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
    @EventHandler(priority=76)
    public void a(gH var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v100 = null;
        Object v101 = null;
        Object v102 = null;
        boolean v103 = false;
        Object[] v104 = new Object[0];
        Object[] v105 = new Object[0];
        Object v106 = null;
        Object v107 = null;
        Object[] v108 = new Object[0];
        Object v11 = null;
        Object v12 = null;
        Object[] v13 = new Object[0];
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v18 = null;
        Object v2 = null;
        Object[] v21 = new Object[0];
        Object v22 = null;
        Object v23 = null;
        Object[] v24 = new Object[0];
        Object[] v25 = new Object[0];
        Object[] v26 = new Object[0];
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        boolean v3 = false;
        Object v32 = null;
        Object[] v34 = new Object[0];
        Object[] v35 = new Object[0];
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object[] v39 = new Object[0];
        Object[] v4 = new Object[0];
        Object[] v40 = new Object[0];
        Object[] v41 = new Object[0];
        Object v42 = null;
        Object v43 = null;
        Object v44 = null;
        Object[] v46 = new Object[0];
        Object v48 = null;
        Object v5 = null;
        Object[] v50 = new Object[0];
        Object[] v52 = new Object[0];
        Object[] v53 = new Object[0];
        Object v54 = null;
        Object v55 = null;
        Object v56 = null;
        Object[] v57 = new Object[0];
        Object[] v58 = new Object[0];
        Object[] v59 = new Object[0];
        Object v6 = null;
        Object[] v60 = new Object[0];
        Object[] v61 = new Object[0];
        Object[] v62 = new Object[0];
        Object v63 = null;
        Object v64 = null;
        Object v65 = null;
        boolean v66 = false;
        Object[] v67 = new Object[0];
        Object v68 = null;
        Object v69 = null;
        Object[] v7 = new Object[0];
        Object v70 = null;
        Object v71 = null;
        Object v72 = null;
        Object[] v74 = new Object[0];
        boolean v76 = false;
        Object[] v77 = new Object[0];
        Object v78 = null;
        Object v79 = null;
        Object[] v8 = new Object[0];
        Object[] v80 = new Object[0];
        Object v81 = null;
        Object v83 = null;
        Object v84 = null;
        Object[] v85 = new Object[0];
        Object v86 = null;
        Object[] v89 = new Object[0];
        Object v9 = null;
        Object v90 = null;
        Object v91 = null;
        Object v92 = null;
        Object v93 = null;
        boolean v95 = false;
        Object[] v96 = new Object[0];
        Object v97 = null;
        Object v98 = null;
        Object v99 = null;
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
        long var38_20 = 0L;
        long var40_21 = 0L;
        long var42_22 = 0L;
        long var44_23 = 0L;
        long var46_24 = 0L;
        long var48_25 = 0L;
        long var4_3 = 0L;
        long var50_26 = 0L;
        Object var52_37 = null;
        Object var53_38 = null;
        Object var54_39 = null;
        Object var55_40 = null;
        Object var56_27 = null;
        Object var57_28 = null;
        Object var57_29 = null;
        Object var58_30 = null;
        Object var58_31 = null;
        Object var59_32 = null;
        Object var59_33 = null;
        Object var60_41 = null;
        Object var61_42 = null;
        Object var62_43 = null;
        boolean var63_44 = false;
        Object var63_45 = null;
        Object var64_34 = null;
        Object var64_35 = null;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block187: {
            block180: {
                block179: {
                    block188: {
                        block178: {
                            block177: {
                                block176: {
                                    block175: {
                                        block174: {
                                            block173: {
                                                v0 = var2_2 = lr_.Y ^ 88427846654488L;
                                                var4_3 = v0 ^ 28731776617495L;
                                                var6_4 = v0 ^ 129335714773337L;
                                                var8_5 = v0 ^ 15709173987690L;
                                                var10_6 = v0 ^ 53251769363982L;
                                                var12_7 = v0 ^ 55830010906145L;
                                                var14_8 = v0 ^ 19723559657972L;
                                                var16_9 = v0 ^ 58244892218779L;
                                                var18_10 = v0 ^ 4488712391549L;
                                                var20_11 = v0 ^ 5248579614876L;
                                                var22_12 = v0 ^ 119116038558116L;
                                                var24_13 = v0 ^ 27676965846220L;
                                                var26_14 = v0 ^ 133302851108754L;
                                                var28_15 = v0 ^ 8297132806092L;
                                                var30_16 = v0 ^ 102155068978407L;
                                                var32_17 = v0 ^ 63133683129586L;
                                                var34_18 = v0 ^ 56443208828161L;
                                                var36_19 = v0 ^ 3299815617359L;
                                                var38_20 = v0 ^ 26102467242902L;
                                                var40_21 = v0 ^ 3476460107487L;
                                                var42_22 = v0 ^ 114043419544085L;
                                                var44_23 = v0 ^ 135146842942965L;
                                                var46_24 = v0 ^ 85755305797485L;
                                                var48_25 = v0 ^ 78303216050940L;
                                                var50_26 = v0 ^ 68472064888760L;
                                                var56_27 = v__.b();
                                                try {
                                                    if (this.z.c.a().booleanValue()) {
                                                    }
                                                    // pseudo: GOTO lbl_1000
                                                }
                                                catch (MatchException v1) {
                                                    throw v1;
                                                }
                                                catch (MatchException v2) {
                                                    throw v2;
                                                }
                                                if (this.z.a()) {
                                                    v3 = true;
                                                } else lbl_1000:
                                                // 2 sources

                                                {
                                                    v3 = false;
                                                }
                                                v4 = new Object[2];
                                                v4[1] = var34_18;
                                                v4[0] = v3;
                                                try {
                                                    if (lc_.a(v4) != false) return;
                                                }
                                                catch (MatchException v5) {
                                                    throw v5;
                                                }
                                                catch (MatchException v6) {
                                                    throw v6;
                                                }
                                                v7 = new Object[1];
                                                v7[0] = var30_16;
                                                v8 = new Object[3];
                                                v8[2] = this.z.d(new Object[0]);
                                                v8[1] = this.z.a((Object[])v7).type;
                                                v8[0] = var40_21;
                                                if (var1_1.b(v8)) {
                                                    return;
                                                }
                                                try {
                                                    if (this.P == null) {
                                                        return;
                                                    }
                                                }
                                                catch (MatchException v9) {
                                                    throw v9;
                                                }
                                                catch (MatchException v10) {
                                                    throw v10;
                                                }
                                                try {
                                                    if (!this.z.h(new Object[0])) break block173;
                                                }
                                                catch (MatchException v11) {
                                                    throw v11;
                                                }
                                                catch (MatchException v12) {
                                                    throw v12;
                                                }
                                                this.P = null;
                                                this.X = 0;
                                                return;
                                            }
                                            if (!this.z.b()) break block187;
                                            try {
                                                v13 = new Object[1];
                                                v13[0] = var24_13;
                                                this.z.a(v13);
                                                v14 = this;
                                            }
                                            catch (MatchException v15) {
                                                throw v15;
                                            }
                                            catch (MatchException v16) {
                                                throw v16;
                                            }
                                            if (v14.Q == null) break block174;
                                            v18 = this;
                                            if (v18.R != null) break block175;
                                        }
                                        try {
                                            v21 = new Object[1];
                                            v21[0] = var12_7;
                                            if (this.z.e(v21) != false) return;
                                        }
                                        catch (MatchException v22) {
                                            throw v22;
                                        }
                                        catch (MatchException v23) {
                                            throw v23;
                                        }
                                        v24 = new Object[1];
                                        v24[0] = var10_6;
                                        this.z.c(v24);
                                        return;
                                    }
                                    v25 = new Object[3];
                                    v25[2] = this.z.M;
                                    v25[1] = var14_8;
                                    v25[0] = (dV)this.z.L.a();
                                    v26 = new Object[2];
                                    v26[1] = var6_4;
                                    v26[0] = uy_.a(v25);
                                    var57_28 = tr_.i(v26);
                                    try {
                                        if (var57_28 == -1) break block176;
                                    }
                                    catch (MatchException v27) {
                                        throw v27;
                                    }
                                    catch (MatchException v28) {
                                        throw v28;
                                    }
                                    v29 = lr_.l.player.getInventory().getSelectedSlot();
                                    if (v29 == var57_28) break block177;
                                }
                                v32 = this;
                                v34 = new Object[1];
                                v34[0] = var12_7;
                                if (!v32.z.e(v34)) {
                                    v35 = new Object[1];
                                    v35[0] = var10_6;
                                    this.z.c(v35);
                                }
                                this.P = null;
                                this.Q = null;
                                this.T.a(new Object[0]);
                                return;
                            }
                            try {
                                if (kd_.x.O != null) break block178;
                            }
                            catch (MatchException v36) {
                                throw v36;
                            }
                            catch (MatchException v37) {
                                throw v37;
                            }
                            v38 = new hc_(lr_.l.player);
                            break block188;
                        }
                        v38 = kd_.x.O;
                    }
                    var58_30 = v38;
                    v39 = new Object[1];
                    v39[0] = var20_11;
                    v40 = new Object[4];
                    v40[3] = true;
                    v40[2] = var58_30;
                    v40[1] = var50_26;
                    v40[0] = lD.b(v39);
                    var59_32 = va_.b(v40);
                    v41 = new Object[3];
                    v41[2] = var28_15;
                    v41[1] = var59_32;
                    v41[0] = this.Q;
                    try {
                        if (!jX.a(v41)) break block179;
                    }
                    catch (MatchException v42) {
                        throw v42;
                    }
                    catch (MatchException v43) {
                        throw v43;
                    }
                    v44 = this;
                    v46 = new Object[2];
                    v46[1] = this.z.j.d(new Object[0]) * 50.0;
                    v46[0] = var26_14;
                    if (!v44.T.a(v46)) break block180;
                    v48 = this;
                    v50 = new Object[2];
                    v50[1] = var8_5;
                    v50[0] = this.Q;
                    if (!v48.z.c(v50)) break block180;
                    ((KeyBindingAccessor)lr_.l.options.keyUse).setClickCount(1);
                    v52 = new Object[1];
                    v52[0] = var18_10;
                    this.z.b(v52);
                    this.T.a(new Object[0]);
                    this.z.j.e(new Object[0]);
                    v53 = new Object[2];
                    v53[1] = this.Q;
                    v53[0] = var44_23;
                    this.y.a(v53);
                    break block180;
                }
                try {
                    v54 = this;
                }
                catch (MatchException v55) {
                    throw v55;
                }
                catch (MatchException v56) {
                    throw v56;
                }
                v57 = new Object[1];
                v57[0] = var12_7;
                if (!v54.z.e(v57)) {
                    v58 = new Object[1];
                    v58[0] = var10_6;
                    this.z.c(v58);
                }
                this.T.a(new Object[0]);
            }
            this.P = null;
            this.Q = null;
            return;
        }
        for (var57_29 = 0; var57_29 < this.P.length; ++var57_29) {
            block192: {
                block193: {
                    block186: {
                        block190: {
                            block191: {
                                block185: {
                                    block184: {
                                        block189: {
                                            block182: {
                                                var58_31 = this.P[var57_29];
                                                if (var58_31.getType() != HitResult.Type.BLOCK) continue;
                                                v59 = new Object[3];
                                                v59[2] = this.z.M;
                                                v59[1] = var14_8;
                                                v59[0] = (dV)this.z.L.a();
                                                v60 = new Object[1];
                                                v60[0] = var32_17;
                                                v61 = new Object[3];
                                                v61[2] = this.z.a(v60);
                                                v61[1] = uy_.a(v59);
                                                v61[0] = var46_24;
                                                var59_33 = tr_.h(v61);
                                                if (var59_33 == -1) break;
                                                var60_41 = (BlockHitResult)var58_31;
                                                var61_42 = var60_41.getBlockPos();
                                                var62_43 = lr_.l.level.getBlockState(var61_42).isAir();
                                                if (!var62_43) {
                                                    var61_42 = var61_42.relative(var60_41.getDirection());
                                                }
                                                v62 = new Object[1];
                                                v62[0] = var32_17;
                                                v63 = this.z.a(v62);
                                                try {
                                                    if (this.z.v.a().booleanValue()) {
                                                    }
                                                    // pseudo: GOTO lbl_1000
                                                }
                                                catch (MatchException v64) {
                                                    throw v64;
                                                }
                                                catch (MatchException v65) {
                                                    throw v65;
                                                }
                                                if (this.z.v.e(new Object[0])) {
                                                    v66 = true;
                                                } else lbl_1000:
                                                // 2 sources

                                                {
                                                    v66 = false;
                                                }
                                                v67 = new Object[4];
                                                v67[3] = v66;
                                                v67[2] = var59_33;
                                                v67[1] = var38_20;
                                                v67[0] = v63;
                                                try {
                                                    if (!this.O.b(v67)) {
                                                        break;
                                                    }
                                                }
                                                catch (MatchException v68) {
                                                    throw v68;
                                                }
                                                catch (MatchException v69) {
                                                    throw v69;
                                                }
                                                if (!this.z.d(new Object[0])) break block184;
                                                try {
                                                    v70 = var62_43;
                                                }
                                                catch (MatchException v71) {
                                                    throw v71;
                                                }
                                                catch (MatchException v72) {
                                                    throw v72;
                                                }
                                                if (!v70) { /* pseudo: break block181 */ }
                                                v74 = new Object[1];
                                                v74[0] = var30_16;
                                                if (this.z.a(v74) != d1.Grim) break block182;
                                                v76 = true;
                                                break block189;
                                            }
                                            v76 = false;
                                        }
                                        v77 = new Object[2];
                                        v77[1] = v76;
                                        v77[0] = var42_22;
                                        if (StringDecryptor.a("r", (Object)v77, (long)3342366441990374648L, (long)var2_2) == false) {
                                            try {
                                                if (var57_29 <= this.X) { /* pseudo: break block183 */ }
                                            }
                                            catch (MatchException v78) {
                                                throw v78;
                                            }
                                            catch (MatchException v79) {
                                                throw v79;
                                            }
                                            v80 = new Object[2];
                                            v80[1] = var60_41.getLocation();
                                            v80[0] = var36_19;
                                            v81 = this.z.b(v80);
                                            if (!v81) {
                                                break;
                                            }
                                        } else {
                                            if (var57_29 != this.X && (var63_45 = ((IBlockHitResult)var60_41).boze$getAttack()) != null) {
                                                var64_35 = lO.S.makeBoundingBox(var63_45);
                                                try {
                                                    if (var64_35.contains(lr_.l.player.getEyePosition())) break block184;
                                                }
                                                catch (MatchException v83) {
                                                    throw v83;
                                                }
                                                catch (MatchException v84) {
                                                    throw v84;
                                                }
                                                v85 = new Object[2];
                                                v85[1] = var63_45;
                                                v85[0] = var36_19;
                                                v86 = this.z.b(v85);
                                                if (!v86) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    var63_44 = false;
                                    v89 = new Object[3];
                                    v89[2] = var60_41;
                                    v89[1] = var16_9;
                                    v89[0] = this.z;
                                    var64_34 = uz_.b(v89);
                                    if (var64_34 && this.z.F.a() == dX.On) {
                                        var63_44 = true;
                                    }
                                    // pseudo: if (!lr_.l.level.getEntitiesOfClass(EndCrystal.class, var65_36 = new AABB(var61_42), (Predicate<EndCrystal>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onInteract$0(net.minecraft.world.entity.boss.enderdragon.EndCrystal ), (Lnet/minecraft/world/entity/boss/enderdragon/EndCrystal;)Z)()).isEmpty()) {
                                        var63_44 = true;
                                    }
                                    if (!lr_.l.level.getBlockState(var60_41.getBlockPos()).isAir()) break block190;
                                    try {
                                        v90 = var60_41;
                                        v91 = var59_33;
                                    }
                                    catch (MatchException v92) {
                                        throw v92;
                                    }
                                    catch (MatchException v93) {
                                        throw v93;
                                    }
                                    if (v91 != -2) break block185;
                                    v95 = true;
                                    break block191;
                                }
                                v95 = false;
                            }
                            v96 = new Object[3];
                            v96[2] = var22_12;
                            v96[1] = v95;
                            v96[0] = v90;
                            md_.a(v96);
                            break block192;
                        }
                        try {
                            v97 = var1_1;
                            v98 = this;
                            v99 = d2.Packet;
                            v100 = this.z.w.a();
                            if (this.z.D.a() == dT.Off) break block186;
                        }
                        catch (MatchException v101) {
                            throw v101;
                        }
                        catch (MatchException v102) {
                            throw v102;
                        }
                        v103 = true;
                        break block193;
                    }
                    v103 = false;
                }
                var52_37 = var59_33 == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
                var53_38 = var60_41;
                var54_39 = v103;
                var55_40 = v100;
                v104 = new Object[7];
                v104[6] = var52_37;
                v104[5] = var53_38;
                v104[4] = var54_39;
                v104[3] = var55_40;
                v104[2] = var48_25;
                v104[1] = v99;
                v104[0] = v98;
                v97.e(v104);
            }
            uE.a.put(var61_42, System.currentTimeMillis());
            v105 = new Object[2];
            v105[1] = var60_41;
            v105[0] = var44_23;
            this.y.a(v105);
            this.U = this.z.b(new Object[0]);
            try {
                if (!var63_44) continue;
            }
            catch (MatchException v106) {
                throw v106;
            }
            catch (MatchException v107) {
                throw v107;
            }
            uE.a.remove(var61_42);
        v108 = new Object[1];
        v108[0] = var4_3;
        this.O.a(v108);
        this.P = null;
        this.X = 0;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    }
    private List c(Object[] objectArray) {
        Object object;
        block19: {
            long l = (Long)objectArray[0];
            long l10 = (l = Y ^ l) ^ 0x655D90E2F78FL;
            ArrayList arrayList = new ArrayList();
            CallSite callSite = StringDecryptor.a("r", (long)-2645876966233738985L, (long)l);
            for (Entity entity : lr_.l.level.entitiesForRendering()) {
                CallSite callSite2;
                Object object2;
                block20: {
                    block21: {
                        object = entity;
                        if (l < 0L || callSite != null) break block19;
                        try {
                            object2 = object instanceof LivingEntity;
                            callSite2 = callSite;
                            if (l <= 0L) break block20;
                            if (callSite2 != null) break block21;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (object2 == 0 && l >= 0L) continue;
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = entity;
                        objectArray2[0] = l10;
                        object2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-2661703298090520859L, (long)l);
                    }
                    callSite2 = callSite;
                }
                if (l > 0L) {
                    if (callSite2 == null) {
                        if (object2 == 0 && l >= 0L) continue;
                        double d = entity.getEyePosition().distanceTo(lr_.l.player.getEyePosition()) - (this.z.o.a(new Object[0]) + 2.5);
                        object2 = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                    }
                    callSite2 = callSite;
                }
                if (l >= 0L) {
                    if (callSite2 == null) {
                        if (object2 > 0 && l >= 0L) continue;
                        object2 = ((LivingEntity)entity).isDeadOrDying();
                    }
                    callSite2 = callSite;
                }
                if (l > 0L) {
                    if (callSite2 == null) {
                        if (object2 != 0 && l >= 0L) continue;
                        float f = ((LivingEntity)entity).getHealth() + ((LivingEntity)entity).getAbsorptionAmount() - 0.0f;
                        object2 = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
                    }
                    callSite2 = callSite;
                }
                if (l >= 0L) {
                    if (callSite2 == null) {
                        if (object2 <= 0 && l >= 0L) continue;
                        object2 = ((LivingEntity)entity).isVisuallySwimming();
                    }
                    callSite2 = callSite;
                }
                if (callSite2 != null || object2 == 0 && l >= 0L) continue;
                object2 = arrayList.add((LivingEntity)entity);
            }
            object = arrayList.stream().sorted(Comparator.comparing(livingEntity -> Float.valueOf(livingEntity.distanceTo(lr_.l.player)))).collect(Collectors.toList());
        }
        return (List)object;
    }

    private static boolean a(EntityType entityType) {
        long l = Y ^ 0x708AD0CC7BAFL;
        long l10 = l ^ 0x18003BF8055EL;
        int[] nArray = v__.b();
        EntityType entityType2 = entityType;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = entityType2;
        boolean bl = uU.c(objectArray);
        return bl;
    }
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Entity entity = (Entity)objectArray[1];
        long l10 = l = Y ^ l;
        long l11 = l10 ^ 0x32C0FE2704B0L;
        long l12 = l10 ^ 0x3446355E8E7CL;
        long l13 = l10 ^ 0x3D8884D172A8L;
        long l14 = l10 ^ 0x5D7A6FA24A77L;
        long l15 = l10 ^ 0x7C862DE726D5L;
        CallSite callSite = StringDecryptor.a("r", (long)6856632815115007351L, (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = entity;
        objectArray2[0] = l11;
        Object object = StringDecryptor.a("r", (Object)objectArray2, (long)6708961123146744495L, (long)l);
        if (callSite == null) {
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
            object = this.H.a();
        }
        CallSite callSite2 = callSite;
        if (l >= 0L) {
            if (callSite2 == null) {
                block96: {
                    boolean bl;
                    block97: {
                        Entity entity2;
                        block98: {
                            block99: {
                                CallSite callSite3;
                                boolean bl2;
                                block100: {
                                    block101: {
                                        try {
                                            if (object == false) break block96;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        bl = entity instanceof Player;
                                        if (callSite != null) return bl;
                                        if (!bl) break block97;
                                        entity2 = entity;
                                        if (l < 0L) break block98;
                                        if (entity2 != lr_.l.player) break block99;
                                        bl2 = this.K.a();
                                        callSite3 = callSite;
                                        if (l <= 0L) break block100;
                                        if (callSite3 != null) break block101;
                                        if (!bl2) return false;
                                        Object[] objectArray3 = new Object[2];
                                        objectArray3[1] = l15;
                                        objectArray3[0] = EntityTypes.PLAYER;
                                        bl2 = this.N.i(objectArray3);
                                    }
                                    callSite3 = callSite;
                                }
                                if (callSite3 != null) return bl2;
                                if (!bl2) return false;
                                return true;
                            }
                            entity2 = entity;
                        }
                        Object object2 = entity2 instanceof ww;
                        CallSite callSite4 = callSite;
                        if (l >= 0L) {
                            if (callSite4 == null) {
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
                                Object[] objectArray4 = new Object[2];
                                objectArray4[1] = l15;
                                objectArray4[0] = EntityTypes.PLAYER;
                                object2 = this.N.i(objectArray4);
                            }
                            callSite4 = callSite;
                        }
                        if (l >= 0L) {
                            if (callSite4 == null) {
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
                                Object[] objectArray5 = new Object[2];
                                objectArray5[1] = l13;
                                objectArray5[0] = entity;
                                object2 = StringDecryptor.a("r", (Object)objectArray5, (long)6840586950003501643L, (long)l);
                            }
                            callSite4 = callSite;
                        }
                        if (callSite4 != null) return object2;
                        try {
                            if (!object2) return true;
                            return this.J.a();
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                    }
                    Object[] objectArray6 = new Object[2];
                    objectArray6[1] = l15;
                    objectArray6[0] = entity.getType();
                    bl = this.N.i(objectArray6);
                    return bl;
                }
                object = entity instanceof Player;
            }
            callSite2 = callSite;
        }
        if (l > 0L) {
            if (callSite2 == null) {
                block102: {
                    Entity entity3;
                    block103: {
                        try {
                            if (object == false) break block102;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        entity3 = entity;
                        if (l < 0L || callSite != null) break block103;
                        if (entity3 == lr_.l.player) {
                            return this.K.a();
                        }
                        entity3 = entity;
                    }
                    Object object3 = entity3 instanceof ww;
                    CallSite callSite5 = callSite;
                    if (l > 0L) {
                        if (callSite5 == null) {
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
                            objectArray7[1] = l13;
                            objectArray7[0] = entity;
                            object3 = StringDecryptor.a("r", (Object)objectArray7, (long)6840586950003501643L, (long)l);
                        }
                        callSite5 = callSite;
                    }
                    if (callSite5 != null) return object3;
                    try {
                        if (object3) {
                            return this.J.a();
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    object3 = this.I.a();
                    return object3;
                }
                Object[] objectArray8 = new Object[2];
                objectArray8[1] = l14;
                objectArray8[0] = entity;
                object = uU.a(objectArray8);
            }
            callSite2 = callSite;
        }
        if (l > 0L) {
            if (callSite2 == null) {
                try {
                    if (object != false) {
                        return this.L.a();
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray9 = new Object[2];
                objectArray9[1] = l12;
                objectArray9[0] = entity;
                object = uU.b(objectArray9);
            }
            callSite2 = callSite;
        }
        if (callSite2 != null) return (boolean)object;
        try {
            if (object != false) {
                return this.M.a();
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

    @EventHandler
    public void a(gJ gJ2) {
        long l = Y ^ 0x2D62B259656L;
        long l10 = l ^ 0x2D53BE30E4DCL;
        int[] nArray = v__.b();
        lr_ lr_2 = this;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        lr_2.m(objectArray);
    }

    private static /* synthetic */ boolean lambda$onInteract$0(EndCrystal endCrystal) {
        return true;
    }

    static {
        Y = 59927022957551L;
        bb = new HashMap(13);
        x = new lr_();
        W = null;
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

