/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.BooleanOption;
import dev.boze.client.Boze;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.RotationEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.al_;
import dev.boze.client.d1;
import dev.boze.client.d2;
import dev.boze.client.dS;
import dev.boze.client.dT;
import dev.boze.client.dV;
import dev.boze.client.dW;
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
import dev.boze.client.s7;
import dev.boze.client.sD;
import dev.boze.client.s_;
import dev.boze.client.st_;
import dev.boze.client.tE;
import dev.boze.client.tr_;
import dev.boze.client.ty_;
import dev.boze.client.uA;
import dev.boze.client.uD;
import dev.boze.client.uE;
import dev.boze.client.uy_;
import dev.boze.client.uz_;
import dev.boze.client.v__;
import dev.boze.client.va_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lG
extends Module {
    public static lG x;
    private final uA y;
    private final uD z;
    private final ModeOption A;
    private final BooleanOption B;
    private final BooleanOption C;
    private final rP D;
    private final BooleanOption E;
    private final BooleanOption F;
    private final BooleanOption G;
    private final BooleanOption H;
    private final BooleanOption I;
    private final tE J;
    private HitResult[] K;
    private BlockHitResult L;
    private hc_ M;
    private final Timer N;
    private final Timer O;
    private int P;
    private LinkedList Q;
    private int R;
    private static final long S;
    private static final Map V;

    private lG() {
        long l;
        long l10 = l = S ^ 0x11BD58109303L;
        long l11 = l10 ^ 0x17FF64777F4FL;
        long l12 = l10 ^ 0x55BA4644A45FL;
        super("SelfTrap", "Traps yourself with obsidian, which protects you from explosions\nIf no Obsidian, will use Ender Chests or other blast proof blocks\n", ModuleCategory.Combat, l12);
        this.y = new uA();
        this.z = new uD();
        this.A = new ModeOption("Head", al_.Cover, "Head move\n - Open: Leave head open\n - Cover: Cover head with obsidian\n - Only: Only place head block(s)\nOnly is only recommended together with AirPlace\n");
        this.B = new BooleanOption("DoubleHead", false, "Place 2 blocks above head instead of 1", () -> {
            long l = S ^ 0x592E80267C86L;
            boolean bl = this.A.a() != al_.Open;
            return bl;
        });
        this.C = new BooleanOption("AutoCenter", true, "Automatically center on block", () -> {
            long l = S ^ 0x5E712EEFFFB9L;
            long l10 = l ^ 0x57B5D8101439L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            boolean bl = this.z.a(objectArray) == d1.NCP;
            return bl;
        });
        this.D = new rP("AutoDisable", "Auto disable settings");
        this.E = new BooleanOption("OnJump", false, l11, "Disable when you jump", (Option)this.D);
        this.F = new BooleanOption("OnStep", false, l11, "Disable when you step", (Option)this.D);
        this.G = new BooleanOption("OnTP", false, l11, "Disable when you teleport/chorus", (Option)this.D);
        this.H = new BooleanOption("OnDeath", true, l11, "Disable when you die", (Option)this.D);
        this.I = new BooleanOption("WhenDone", false, l11, "Disable when done selfTraping", (Option)this.D);
        this.J = new tE(this, 151);
        this.K = null;
        this.L = null;
        this.N = new Timer();
        this.O = new Timer();
        this.P = 0;
        this.Q = new LinkedList();
        this.R = 0;
        Boze.d.subscribe(this.y);
        this.p = true;
        this.j(new Object[]{this.y.a(new Object[0])});
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String b(Object[] objectArray) {
        lG lG2;
        long l;
        block5: {
            block6: {
                long l10 = (Long)objectArray[0];
                long l11 = l10;
                long l12 = l11 ^ 0x50D3D192A1D9L;
                l = l11 ^ 0L;
                CallSite callSite = StringDecryptor.a("r", (long)-5069386805042572299L, (long)l10);
                lG2 = this;
                if (callSite != null) break block5;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l12;
                if (lG2.z.a(objectArray2) != d1.NCP) break block6;
                return String.valueOf(sD.a(new Object[0]));
            }
            lG2 = this;
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        return super.b(objectArray3);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        lG lG2;
        long l;
        block11: {
            boolean bl;
            block10: {
                long l10;
                long l11;
                block9: {
                    l11 = (Long)objectArray[0];
                    long l12 = l11;
                    l = l12 ^ 0xB8CD468E2C6L;
                    long l13 = l12 ^ 0x288D2387FEB3L;
                    long l14 = l12 ^ 0x6DC56EF633CEL;
                    l10 = l12 ^ 0x670AA43A382FL;
                    CallSite callSite = StringDecryptor.a("r", (long)-379796809992056598L, (long)l11);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l14;
                    bl = r1.a(objectArray2);
                    if (callSite != null) break block10;
                    try {
                        if (bl) break block9;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l13;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-431489584630601287L, (long)l11);
                    return;
                }
                this.K = null;
                this.z.g.e(new Object[0]);
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l10;
                this.z.c(objectArray4);
                this.R = 0;
                lG2 = this;
                if (l11 <= 0L) break block11;
                bl = lG2.C.a();
            }
            if (!bl) return;
            lG2 = this;
        }
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l;
        if (lG2.z.a(objectArray5) != d1.NCP) return;
        s_.a(new Object[0]);
    }

    @Override
    public void l() {
        long l;
        long l10 = l = S ^ 0x4741699FF710L;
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
        long l = S ^ 0x2E7A739BF574L;
        long l10 = l ^ 0x4BF728B0281L;
        int[] nArray = v__.b();
        boolean bl = this.F.a();
        if (bl) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            this.m(objectArray);
        }
    }

    @EventHandler
    public void a(fY fY2) {
        long l = S ^ 0x4CC39A0C062L;
        long l10 = l ^ 0x2E0938B03797L;
        int[] nArray = v__.b();
        boolean bl = fY2.d instanceof DeathScreen;
        if (bl) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            this.m(objectArray);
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
        Object[] v1 = new Object[0];
        Object[] v10 = new Object[0];
        Object[] v11 = new Object[0];
        Object[] v12 = new Object[0];
        Object[] v13 = new Object[0];
        Object[] v14 = new Object[0];
        Object[] v2 = new Object[0];
        Object[] v3 = new Object[0];
        Object[] v4 = new Object[0];
        Object[] v5 = new Object[0];
        Object[] v6 = new Object[0];
        Object[] v7 = new Object[0];
        Object[] v8 = new Object[0];
        Object[] v9 = new Object[0];
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        long var20_11 = 0L;
        long var22_12 = 0L;
        long var24_13 = 0L;
        Object var26_14 = null;
        Object var27_18 = null;
        Object var28_19 = null;
        Object var29_20 = null;
        long var2_2 = 0L;
        Object var30_35 = null;
        Object var31_15 = null;
        Object var31_16 = null;
        Object var31_17 = null;
        Object var32_21 = null;
        Object var32_22 = null;
        Object var33_23 = null;
        Object var34_24 = null;
        Object var34_25 = null;
        Object var35_26 = null;
        Object var36_27 = null;
        Object var37_28 = null;
        Object var38_29 = null;
        Object var39_30 = null;
        Object var40_31 = null;
        Object var41_32 = null;
        Object var42_33 = null;
        Object var43_34 = null;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        v0 = var2_2 = lG.S ^ 12083748870303L;
        var4_3 = v0 ^ 35426880450410L;
        var6_4 = v0 ^ 116172714347982L;
        var8_5 = v0 ^ 111532716204567L;
        var10_6 = v0 ^ 112949606243082L;
        var12_7 = v0 ^ 119317957985017L;
        var14_8 = v0 ^ 54105339097183L;
        var16_9 = v0 ^ 85905422263820L;
        var18_10 = v0 ^ 92567778003683L;
        var20_11 = v0 ^ 87265431079797L;
        var22_12 = v0 ^ 130828701709176L;
        var24_13 = v0 ^ 19993666510997L;
        var26_14 = v__.b();
        v1 = new Object[1];
        v1[0] = var8_5;
        if (!r1.a(v1)) {
            return;
        }
        var31_15 = var1_1.c;
        if (var31_15 instanceof ClientboundPlayerPositionPacket) {
            var27_18 = (ClientboundPlayerPositionPacket)var31_15;
            if (this.G.a().booleanValue()) {
                if (var27_18.relatives().contains((Object)Relative.X) == false) return;
                if (!(lG.l.player.position().distanceTo(var27_18.change().position()) > lc_.x.I.a(new Object[0]))) return;
                v2 = new Object[1];
                v2[0] = var4_3;
                this.m(v2);
                return;
            }
        }
        if ((var31_15 = var1_1.c) instanceof ClientboundBlockUpdatePacket) {
            var28_19 = (ClientboundBlockUpdatePacket)var31_15;
            if (this.z.a()) {
                if (uE.a.containsKey(var28_19.getPos())) {
                    uE.a.remove(var28_19.getPos());
                    return;
                }
                try {
                    v3 = new Object[2];
                    v3[1] = var12_7;
                    v3[0] = (boolean)this.z.c.a();
                    if (lc_.a(v3) != false) return;
                    if (StringDecryptor.a("\u00fd", (Object)var28_19, (long)-1661645477172660115L, (long)var2_2).canBeReplaced() == false) return;
                    if (lG.l.level.getBlockState(var28_19.getPos()).getBlock().equals(StringDecryptor.a("\u00fd", (Object)var28_19, (long)-1661645477172660115L, (long)var2_2).getBlock()) != false) return;
                    v4 = new Object[2];
                    v4[1] = var20_11;
                    v4[0] = var28_19.getPos();
                    StringDecryptor.a("\u00fd", (Object)this, (Object)v4, (long)-1616378706367482286L, (long)var2_2);
                    return;
                }
                catch (Exception var31_16) {
                    return;
                }
            }
        }
        if ((var31_15 = var1_1.c) instanceof ClientboundAddEntityPacket && StringDecryptor.a("\u00fd", (Object)(var29_20 = (ClientboundAddEntityPacket)var31_15), (long)-1636369477559087507L, (long)var2_2) == EntityTypes.END_CRYSTAL && this.z.a()) {
            v5 = new Object[2];
            v5[1] = var12_7;
            v5[0] = (boolean)this.z.c.a();
            if (!lc_.a(v5) && this.z.D.a() == dT.Packet) {
                block64: {
                    block65: {
                        v6 = new Object[3];
                        v6[2] = this.z.M;
                        v6[1] = var16_9;
                        v6[0] = (dV)this.z.L.a();
                        v7 = new Object[1];
                        v7[0] = var10_6;
                        v8 = new Object[3];
                        v8[2] = this.z.a(v7);
                        v8[1] = uy_.a(v6);
                        v8[0] = var24_13;
                        var31_17 = tr_.h(v8);
                        if (var31_17 == -1) {
                            return;
                        }
                        var32_21 = new Vec3(var29_20.getX(), var29_20.getY(), var29_20.getZ());
                        var33_23 = BlockPos.containing(var32_21);
                        try {
                            v9 = new Object[1];
                            v9[0] = var18_10;
                            var34_24 = uD.a(v9);
                            v10 = new Object[3];
                            v10[2] = var14_8;
                            v10[1] = dS.Flat;
                            v10[0] = var34_24;
                            var35_26 = uz_.a(v10);
                            var36_27 = lO.S.makeBoundingBox(var32_21);
                            var37_28 = var33_23.below();
                            var38_29 = var35_26;
                            var39_30 = var38_29.length;
                            var40_31 = 0;
lbl116:
                            // 2 sources

                            while (true) {
                                if (var40_31 >= var39_30) return;
                                var41_32 = var38_29[var40_31];
                                var42_33 = new AABB(var41_32);
                                break;
                            }
                        }
                        catch (Exception var34_25) {
                            return;
                        }
                        {
                            if (!var41_32.equals(var33_23) && (this.z.K.a() != dW.PrePlace && this.z.K.a() != dW.Both || !var42_33.intersects(var36_27) && !var41_32.equals(var37_28))) break block64;
                            v11 = new Object[2];
                            v11[1] = var32_21;
                            v11[0] = var22_12;
                            if (!this.z.f(v11)) break block65;
                            return;
                        }
                    }
                    v12 = new Object[7];
                    v12[6] = var6_4;
                    v12[5] = var36_27;
                    v12[4] = var32_21;
                    v12[3] = var29_20.getId();
                    v12[2] = var31_17;
                    v12[1] = this.J;
                    v12[0] = var33_23;
                    if (this.z.g(v12) == false) return;
                    if (this.z.E.a() == false) return;
                    var43_34 = var32_21;
                    // pseudo: this.Q.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onPacketReceive$0(net.minecraft.world.phys.Vec3 ), ()V)((Vec3)var43_34));
                    return;
                }
                ++var40_31;
                // pseudo: continue;
            }
        }
        if ((var31_15 = var1_1.c) instanceof ClientboundExplodePacket == false) return;
        var30_35 = (ClientboundExplodePacket)var31_15;
        if (this.z.a() == false) return;
        v13 = new Object[2];
        v13[1] = var12_7;
        v13[0] = (boolean)this.z.c.a();
        if (lc_.a(v13) != false) return;
        if (this.z.D.a() == dT.Packet) return;
        var31_15 = BlockPos.containing(StringDecryptor.a("\u00fd", (Object)var30_35, (long)-1540896588278035923L, (long)var2_2).z, StringDecryptor.a("\u00fd", (Object)var30_35, (long)-1540896588278035923L, (long)var2_2).y, StringDecryptor.a("\u00fd", (Object)var30_35, (long)-1540896588278035923L, (long)var2_2).z);
        try {
            v14 = new Object[2];
            v14[1] = var20_11;
            v14[0] = var31_15;
            StringDecryptor.a("\u00fd", (Object)this, (Object)v14, (long)-1616378706367482286L, (long)var2_2);
            return;
        }
        catch (Exception var32_22) {
            // empty catch block
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        BlockPos[] blockPosArray;
        BlockPos blockPos = (BlockPos)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l = S ^ l;
        long l11 = l10 ^ 0x1536CCB5B02BL;
        long l12 = l10 ^ 0x1A247CC2E6EFL;
        long l13 = l10 ^ 0x4DAB3C6ECDBAL;
        long l14 = l10 ^ 0x32BF37C71BE9L;
        long l15 = l10 ^ 0x28AEC06C3706L;
        long l16 = l10 ^ 0x6EB17E895D70L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = this.z.M;
        objectArray2[1] = l14;
        objectArray2[0] = (dV)this.z.L.a();
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l12;
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = this.z.a(objectArray3);
        objectArray4[1] = uy_.a(objectArray2);
        objectArray4[0] = l16;
        int n = tr_.h(objectArray4);
        CallSite callSite = StringDecryptor.a("r", (long)6234887317755690198L, (long)l);
        if (n == -1) {
            return;
        }
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l15;
        AABB aABB = uD.a(objectArray5);
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = l13;
        objectArray6[1] = dS.Flat;
        objectArray6[0] = aABB;
        BlockPos[] blockPosArray2 = blockPosArray = uz_.a(objectArray6);
        int n10 = blockPosArray2.length;
        int n11 = 0;
        while (n11 < n10) {
            BlockPos blockPos2 = blockPosArray2[n11];
            CallSite callSite2 = callSite;
            if (l >= 0L) {
                if (callSite2 == null) {
                    block10: {
                        try {
                            if (!blockPos2.equals(blockPos)) break block10;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray7 = new Object[7];
                        objectArray7[6] = l11;
                        objectArray7[5] = null;
                        objectArray7[4] = null;
                        objectArray7[3] = -1;
                        objectArray7[2] = n;
                        objectArray7[1] = this.J;
                        objectArray7[0] = blockPos;
                        this.z.g(objectArray7);
                        return;
                    }
                    ++n11;
                }
                callSite2 = callSite;
            }
            if (callSite2 == null) continue;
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
        long l10 = l = S ^ 0x18975DB3690DL;
        long l11 = l10 ^ 0x381A2E804F33L;
        long l12 = l10 ^ 0x5C4B4011D79EL;
        long l13 = l10 ^ 0x3A0DB5D394AEL;
        long l14 = l10 ^ 0x348782C3C9F8L;
        long l15 = l10 ^ 0x3CE8E8C83827L;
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
        if (this.M == null) {
            Object[] objectArray = new Object[2];
            objectArray[1] = l13;
            objectArray[0] = this;
            ty_.a(objectArray);
            this.N.a(new Object[0]);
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
        int n10 = lG.l.player.getInventory().getSelectedSlot();
        if (n10 == n) {
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = n;
            objectArray3[2] = l15;
            objectArray3[1] = 151;
            objectArray3[0] = this;
            ty_.a(objectArray3);
            return;
        }
        try {
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = this.z.i.d(new Object[0]) * 50.0;
            objectArray4[0] = l14;
            bl = this.N.a(objectArray4);
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!bl) return;
        lG lG2 = this;
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = n;
        objectArray5[2] = l15;
        objectArray5[1] = 151;
        objectArray5[0] = lG2;
        if (!ty_.a(objectArray5)) return;
        this.N.a(new Object[0]);
        this.z.i.e(new Object[0]);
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    @EventHandler(priority=149)
    public void a(hb_ hb_2) {
        boolean bl;
        long l;
        int n;
        block10: {
            block9: {
                long l10 = S ^ 0x756458C80299L;
                long l11 = l10 ^ 0x68E60B2EAD3DL;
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
            long l10 = l = S ^ 0x1B575CAF0EFFL;
            long l11 = l10 ^ 0x4ABD7970E904L;
            long l12 = l10 ^ 0x703D1BD31E20L;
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
            boolean bl = blockHitResult2.getDirection() == this.L.getDirection();
            return bl;
        };
        hb_2.a(new Object[]{this.M.c(objectArray)});
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=149)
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
                lG lG2;
                block39: {
                    block42: {
                        block38: {
                            long l16 = l15 = S ^ 0x6E23FB8D16FBL;
                            long l17 = l16 ^ 0x1AEB7EC2C73L;
                            l14 = l16 ^ 0x7C378A455730L;
                            l13 = l16 ^ 0xCA62FA3E5ACL;
                            l12 = l16 ^ 0x3AAEFB2FDCD8L;
                            l11 = l16 ^ 0x3FC9DE52F100L;
                            l10 = l16 ^ 0x549BCF10624L;
                            l = l16 ^ 0x3CC68201B7F8L;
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
                        if (lG.l.gui.screen() == null) break block39;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (!(lG.l.gui.screen() instanceof wo)) {
                        return;
                    }
                }
                if (this.z.a()) break block43;
                try {
                    lG2 = this;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (lG2.z.d.a() != dZ.Normal) break block44;
            }
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-1820268139223266338L, (long)l15) == false) {
            return;
        }
        hc_ hc_2 = new hc_(lG.l.player);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l14;
        hc_ hc_3 = this.M.b(objectArray2);
        hc_ hc_4 = hc_3.h(new Object[]{hc_2});
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = hc_4;
        objectArray3[0] = l13;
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
                if (blockHitResult.getBlockPos() == this.L.getBlockPos() && blockHitResult.getDirection() == this.L.getDirection()) {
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
    @EventHandler(priority=149)
    public void a(RotationEvent rotationEvent) {
        block27: {
            long l;
            long l10 = l = S ^ 0x354AA58E7801L;
            long l11 = l10 ^ 0x3C8E53719381L;
            long l12 = l10 ^ 0x2D763596A855L;
            long l13 = l10 ^ 0x32ED333F978AL;
            long l14 = l10 ^ 0x299688C60F27L;
            long l15 = l10 ^ 0x5129DEC4193CL;
            long l16 = l10 ^ 0x7DE4A6A6D73L;
            long l17 = l10 ^ 0x1EFA3DF97648L;
            long l18 = l10 ^ 0x3F781C48AE3BL;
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
            if (StringDecryptor.a("r", (Object)objectArray4, (long)-8487383849933024924L, (long)l) != false) {
                return;
            }
            if (this.P > 0) {
                --this.P;
                return;
            }
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l17;
            if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-8434283006608546298L, (long)l) == false) {
                return;
            }
            if (!this.z.d(new Object[0])) break block27;
            for (int i = 0; i < this.K.length; ++i) {
                boolean bl;
                Vec3 vec3;
                block25: {
                    boolean bl2;
                    block29: {
                        block26: {
                            BlockPos blockPos;
                            block28: {
                                HitResult hitResult = this.K[i];
                                vec3 = hitResult.getLocation();
                                bl = false;
                                if (!(hitResult instanceof BlockHitResult)) break block25;
                                BlockHitResult blockHitResult = (BlockHitResult)hitResult;
                                blockPos = blockHitResult.getBlockPos();
                                Vec3 vec32 = ((IBlockHitResult)((Object)blockHitResult)).boze$getAttack();
                                if (vec32 == null) break block28;
                                AABB aABB = lO.S.makeBoundingBox(vec32);
                                if (aABB.contains(lG.l.player.getEyePosition())) continue;
                                vec3 = vec32;
                                bl = true;
                                break block25;
                            }
                            try {
                                if (!lG.l.level.getBlockState(blockPos).isAir()) break block25;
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
                    if (StringDecryptor.a("r", (Object)objectArray7, (long)-8573700352142122082L, (long)l) != false) continue;
                }
                Object[] objectArray8 = new Object[2];
                objectArray8[1] = vec3;
                objectArray8[0] = l18;
                rotationEvent.c(objectArray8);
                this.R = i;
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
    @EventHandler(priority=151)
    public void a(gH var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v100 = null;
        Object v101 = null;
        Object v102 = null;
        Object v103 = null;
        Object v104 = null;
        Object v105 = null;
        boolean v106 = false;
        Object[] v107 = new Object[0];
        Object[] v108 = new Object[0];
        Object v109 = null;
        Object v11 = null;
        Object v110 = null;
        Object[] v111 = new Object[0];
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
        Object[] v63 = new Object[0];
        Object v64 = null;
        Object v65 = null;
        Object v66 = null;
        boolean v67 = false;
        Object[] v68 = new Object[0];
        Object v69 = null;
        Object[] v7 = new Object[0];
        Object v70 = null;
        Object v71 = null;
        Object v72 = null;
        Object v73 = null;
        Object[] v75 = new Object[0];
        boolean v77 = false;
        Object[] v78 = new Object[0];
        Object v79 = null;
        Object[] v8 = new Object[0];
        Object v80 = null;
        Object[] v81 = new Object[0];
        Object v82 = null;
        Object v84 = null;
        Object v85 = null;
        Object[] v86 = new Object[0];
        Object v87 = null;
        Object v9 = null;
        Object[] v90 = new Object[0];
        Object v91 = null;
        Object v92 = null;
        Object v93 = null;
        Object v94 = null;
        Object v95 = null;
        Object v96 = null;
        boolean v98 = false;
        Object[] v99 = new Object[0];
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
        long var52_27 = 0L;
        Object var54_40 = null;
        Object var55_41 = null;
        Object var56_42 = null;
        Object var57_43 = null;
        Object var58_28 = null;
        Object var59_29 = null;
        Object var59_30 = null;
        Object var60_31 = null;
        Object var60_32 = null;
        Object var61_33 = null;
        Object var61_34 = null;
        Object var62_44 = null;
        Object var63_45 = null;
        Object var64_35 = null;
        boolean var65_36 = false;
        Object var65_37 = null;
        Object var66_38 = null;
        Object var66_39 = null;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block194: {
            block186: {
                block185: {
                    block195: {
                        block184: {
                            block183: {
                                block182: {
                                    block181: {
                                        block180: {
                                            block179: {
                                                v0 = var2_2 = lG.S ^ 35102843714574L;
                                                var4_3 = v0 ^ 69683557734960L;
                                                var6_4 = v0 ^ 75353949035011L;
                                                var8_5 = v0 ^ 131974833808712L;
                                                var10_6 = v0 ^ 100266433381021L;
                                                var12_7 = v0 ^ 86673429555220L;
                                                var14_8 = v0 ^ 57165410147579L;
                                                var16_9 = v0 ^ 84984337935525L;
                                                var18_10 = v0 ^ 24369417443214L;
                                                var20_11 = v0 ^ 87449802366635L;
                                                var22_12 = v0 ^ 127175359528859L;
                                                var24_13 = v0 ^ 133679037343336L;
                                                var26_14 = v0 ^ 102788544121087L;
                                                var28_15 = v0 ^ 81262052775350L;
                                                var30_16 = v0 ^ 52963212103324L;
                                                var32_17 = v0 ^ 15351379247509L;
                                                var34_18 = v0 ^ 128124309974225L;
                                                var36_19 = v0 ^ 88925246304126L;
                                                var38_20 = v0 ^ 134894221692263L;
                                                var40_21 = v0 ^ 138779335407346L;
                                                var42_22 = v0 ^ 85792531176437L;
                                                var44_23 = v0 ^ 42421321413325L;
                                                var46_24 = v0 ^ 92278133022629L;
                                                var48_25 = v0 ^ 81095067897894L;
                                                var50_26 = v0 ^ 50001663469948L;
                                                var52_27 = v0 ^ 7968513541124L;
                                                var58_28 = v__.b();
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
                                                v4[1] = var24_13;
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
                                                v7[0] = var18_10;
                                                v8 = new Object[3];
                                                v8[2] = this.z.d(new Object[0]);
                                                v8[1] = this.z.a((Object[])v7).type;
                                                v8[0] = var28_15;
                                                if (var1_1.b(v8)) {
                                                    return;
                                                }
                                                try {
                                                    if (this.K == null) {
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
                                                    if (!this.z.h(new Object[0])) break block179;
                                                }
                                                catch (MatchException v11) {
                                                    throw v11;
                                                }
                                                catch (MatchException v12) {
                                                    throw v12;
                                                }
                                                this.K = null;
                                                this.R = 0;
                                                return;
                                            }
                                            if (!this.z.b()) break block194;
                                            try {
                                                v13 = new Object[1];
                                                v13[0] = var46_24;
                                                this.z.a(v13);
                                                v14 = this;
                                            }
                                            catch (MatchException v15) {
                                                throw v15;
                                            }
                                            catch (MatchException v16) {
                                                throw v16;
                                            }
                                            if (v14.L == null) break block180;
                                            v18 = this;
                                            if (v18.M != null) break block181;
                                        }
                                        try {
                                            v21 = new Object[1];
                                            v21[0] = var8_5;
                                            if (this.z.e(v21) != false) return;
                                        }
                                        catch (MatchException v22) {
                                            throw v22;
                                        }
                                        catch (MatchException v23) {
                                            throw v23;
                                        }
                                        v24 = new Object[1];
                                        v24[0] = var38_20;
                                        this.z.c(v24);
                                        return;
                                    }
                                    v25 = new Object[3];
                                    v25[2] = this.z.M;
                                    v25[1] = var10_6;
                                    v25[0] = (dV)this.z.L.a();
                                    v26 = new Object[2];
                                    v26[1] = var4_3;
                                    v26[0] = uy_.a(v25);
                                    var59_29 = tr_.i(v26);
                                    try {
                                        if (var59_29 == -1) break block182;
                                    }
                                    catch (MatchException v27) {
                                        throw v27;
                                    }
                                    catch (MatchException v28) {
                                        throw v28;
                                    }
                                    v29 = lG.l.player.getInventory().getSelectedSlot();
                                    if (v29 == var59_29) break block183;
                                }
                                v32 = this;
                                v34 = new Object[1];
                                v34[0] = var8_5;
                                if (!v32.z.e(v34)) {
                                    v35 = new Object[1];
                                    v35[0] = var38_20;
                                    this.z.c(v35);
                                }
                                this.K = null;
                                this.L = null;
                                this.O.a(new Object[0]);
                                return;
                            }
                            try {
                                if (kd_.x.O != null) break block184;
                            }
                            catch (MatchException v36) {
                                throw v36;
                            }
                            catch (MatchException v37) {
                                throw v37;
                            }
                            v38 = new hc_(lG.l.player);
                            break block195;
                        }
                        v38 = kd_.x.O;
                    }
                    var60_31 = v38;
                    v39 = new Object[1];
                    v39[0] = var42_22;
                    v40 = new Object[4];
                    v40[3] = true;
                    v40[2] = var60_31;
                    v40[1] = var34_18;
                    v40[0] = lD.b(v39);
                    var61_33 = va_.b(v40);
                    v41 = new Object[3];
                    v41[2] = var16_9;
                    v41[1] = var61_33;
                    v41[0] = this.L;
                    try {
                        if (!jX.a(v41)) break block185;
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
                    v46[0] = var14_8;
                    if (!v44.O.a(v46)) break block186;
                    v48 = this;
                    v50 = new Object[2];
                    v50[1] = var6_4;
                    v50[0] = this.L;
                    if (!v48.z.c(v50)) break block186;
                    ((KeyBindingAccessor)lG.l.options.keyUse).setClickCount(1);
                    v52 = new Object[1];
                    v52[0] = var12_7;
                    this.z.b(v52);
                    this.O.a(new Object[0]);
                    this.z.j.e(new Object[0]);
                    v53 = new Object[2];
                    v53[1] = this.L;
                    v53[0] = var30_16;
                    this.y.a(v53);
                    break block186;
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
                v57[0] = var8_5;
                if (!v54.z.e(v57)) {
                    v58 = new Object[1];
                    v58[0] = var38_20;
                    this.z.c(v58);
                }
                this.O.a(new Object[0]);
            }
            this.K = null;
            this.L = null;
            return;
        }
        for (var59_30 = 0; var59_30 < this.K.length; ++var59_30) {
            block199: {
                block200: {
                    block193: {
                        block197: {
                            block198: {
                                block192: {
                                    block191: {
                                        block190: {
                                            block196: {
                                                block188: {
                                                    var60_32 = this.K[var59_30];
                                                    if (var60_32.getType() != HitResult.Type.BLOCK) continue;
                                                    v59 = new Object[3];
                                                    v59[2] = this.z.M;
                                                    v59[1] = var10_6;
                                                    v59[0] = (dV)this.z.L.a();
                                                    v60 = new Object[1];
                                                    v60[0] = var22_12;
                                                    v61 = new Object[3];
                                                    v61[2] = this.z.a(v60);
                                                    v61[1] = uy_.a(v59);
                                                    v61[0] = var52_27;
                                                    var61_34 = tr_.h(v61);
                                                    if (var61_34 == -1) break;
                                                    var62_44 = (BlockHitResult)var60_32;
                                                    var63_45 = var62_44.getBlockPos();
                                                    var64_35 = lG.l.level.getBlockState(var63_45).isAir();
                                                    if (!var64_35) {
                                                        var63_45 = var63_45.relative(var62_44.getDirection());
                                                    }
                                                    v62 = new Object[4];
                                                    v62[3] = lG.l.player;
                                                    v62[2] = var63_45;
                                                    v62[1] = var20_11;
                                                    v62[0] = var62_44.getBlockPos();
                                                    if (this.z.i(v62)) continue;
                                                    v63 = new Object[1];
                                                    v63[0] = var22_12;
                                                    v64 = this.z.a(v63);
                                                    try {
                                                        if (this.z.v.a().booleanValue()) {
                                                        }
                                                        // pseudo: GOTO lbl_1000
                                                    }
                                                    catch (MatchException v65) {
                                                        throw v65;
                                                    }
                                                    catch (MatchException v66) {
                                                        throw v66;
                                                    }
                                                    if (this.z.v.e(new Object[0])) {
                                                        v67 = true;
                                                    } else lbl_1000:
                                                    // 2 sources

                                                    {
                                                        v67 = false;
                                                    }
                                                    v68 = new Object[4];
                                                    v68[3] = v67;
                                                    v68[2] = var61_34;
                                                    v68[1] = var26_14;
                                                    v68[0] = v64;
                                                    try {
                                                        if (!this.J.b(v68)) {
                                                            break;
                                                        }
                                                    }
                                                    catch (MatchException v69) {
                                                        throw v69;
                                                    }
                                                    catch (MatchException v70) {
                                                        throw v70;
                                                    }
                                                    if (!this.z.d(new Object[0])) break block190;
                                                    try {
                                                        v71 = var64_35;
                                                    }
                                                    catch (MatchException v72) {
                                                        throw v72;
                                                    }
                                                    catch (MatchException v73) {
                                                        throw v73;
                                                    }
                                                    if (!v71) { /* pseudo: break block187 */ }
                                                    v75 = new Object[1];
                                                    v75[0] = var18_10;
                                                    if (this.z.a(v75) != d1.Grim) break block188;
                                                    v77 = true;
                                                    break block196;
                                                }
                                                v77 = false;
                                            }
                                            v78 = new Object[2];
                                            v78[1] = v77;
                                            v78[0] = var50_26;
                                            if (StringDecryptor.a("r", (Object)v78, (long)5551586298313353105L, (long)var2_2) == false) {
                                                try {
                                                    if (var59_30 <= this.R) { /* pseudo: break block189 */ }
                                                }
                                                catch (MatchException v79) {
                                                    throw v79;
                                                }
                                                catch (MatchException v80) {
                                                    throw v80;
                                                }
                                                v81 = new Object[2];
                                                v81[1] = var62_44.getLocation();
                                                v81[0] = var48_25;
                                                v82 = this.z.b(v81);
                                                if (!v82) {
                                                    break;
                                                }
                                            } else {
                                                if (var59_30 != this.R && (var65_37 = ((IBlockHitResult)var62_44).boze$getAttack()) != null) {
                                                    var66_39 = lO.S.makeBoundingBox(var65_37);
                                                    try {
                                                        if (var66_39.contains(lG.l.player.getEyePosition())) break block190;
                                                    }
                                                    catch (MatchException v84) {
                                                        throw v84;
                                                    }
                                                    catch (MatchException v85) {
                                                        throw v85;
                                                    }
                                                    v86 = new Object[2];
                                                    v86[1] = var65_37;
                                                    v86[0] = var48_25;
                                                    v87 = this.z.b(v86);
                                                    if (!v87) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        var65_36 = false;
                                        v90 = new Object[3];
                                        v90[2] = var62_44;
                                        v90[1] = var40_21;
                                        v90[0] = this.z;
                                        var66_38 = uz_.b(v90);
                                        try {
                                            if (!var66_38) break block191;
                                        }
                                        catch (MatchException v91) {
                                            throw v91;
                                        }
                                        catch (MatchException v92) {
                                            throw v92;
                                        }
                                        if (this.z.F.a() == dX.On) {
                                            var65_36 = true;
                                        }
                                    }
                                    if (!lG.l.level.getBlockState(var62_44.getBlockPos()).isAir()) break block197;
                                    try {
                                        v93 = var62_44;
                                        v94 = var61_34;
                                    }
                                    catch (MatchException v95) {
                                        throw v95;
                                    }
                                    catch (MatchException v96) {
                                        throw v96;
                                    }
                                    if (v94 != -2) break block192;
                                    v98 = true;
                                    break block198;
                                }
                                v98 = false;
                            }
                            v99 = new Object[3];
                            v99[2] = var44_23;
                            v99[1] = v98;
                            v99[0] = v93;
                            md_.a(v99);
                            break block199;
                        }
                        try {
                            v100 = var1_1;
                            v101 = this;
                            v102 = d2.Packet;
                            v103 = this.z.w.a();
                            if (this.z.D.a() == dT.Off) break block193;
                        }
                        catch (MatchException v104) {
                            throw v104;
                        }
                        catch (MatchException v105) {
                            throw v105;
                        }
                        v106 = true;
                        break block200;
                    }
                    v106 = false;
                }
                var54_40 = var61_34 == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
                var55_41 = var62_44;
                var56_42 = v106;
                var57_43 = v103;
                v107 = new Object[7];
                v107[6] = var54_40;
                v107[5] = var55_41;
                v107[4] = var56_42;
                v107[3] = var57_43;
                v107[2] = var32_17;
                v107[1] = v102;
                v107[0] = v101;
                v100.e(v107);
            }
            uE.a.put(var63_45, System.currentTimeMillis());
            v108 = new Object[2];
            v108[1] = var62_44;
            v108[0] = var30_16;
            this.y.a(v108);
            this.P = this.z.b(new Object[0]);
            try {
                if (!var65_36) continue;
            }
            catch (MatchException v109) {
                throw v109;
            }
            catch (MatchException v110) {
                throw v110;
            }
            uE.a.remove(var63_45);
        }
        v111 = new Object[1];
        v111[0] = var36_19;
        this.J.a(v111);
        this.K = null;
        this.R = 0;
    }

    @EventHandler
    public void a(gJ gJ2) {
        long l = S ^ 0x4743B5FC781DL;
        long l10 = l ^ 0x6D86B4EC8FE8L;
        int[] nArray = v__.b();
        lG lG2 = this;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        lG2.m(objectArray);
    }

    private static /* synthetic */ void lambda$onPacketReceive$0(Vec3 vec3) {
        long l = S ^ 0x16DF03D20D84L;
        long l10 = l ^ 0x2BCBE43D434L;
        Object[] objectArray = new Object[2];
        objectArray[1] = vec3;
        objectArray[0] = l10;
        s7.b(objectArray);
    }

    static {
        S = 56901017532048L;
        V = new HashMap(13);
        x = new lG();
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

