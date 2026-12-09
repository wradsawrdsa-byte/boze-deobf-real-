/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.BooleanOption;
import dev.boze.client.Boze;
import dev.boze.client.ChatUtility;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.RotationEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.d2;
import dev.boze.client.d3;
import dev.boze.client.dS;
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
import dev.boze.client.jY;
import dev.boze.client.kd_;
import dev.boze.client.lD;
import dev.boze.client.lc_;
import dev.boze.client.md_;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.r1;
import dev.boze.client.rP;
import dev.boze.client.s_;
import dev.boze.client.st_;
import dev.boze.client.tE;
import dev.boze.client.tr_;
import dev.boze.client.ty_;
import dev.boze.client.uA;
import dev.boze.client.uC;
import dev.boze.client.uE;
import dev.boze.client.uz_;
import dev.boze.client.v__;
import dev.boze.client.va_;
import dev.boze.client.vd_;
import dev.boze.client.wo;
import dev.boze.client.ww;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lh_
extends Module {
    public static final lh_ x;
    private final uA y;
    private final uC z;
    private final rP A;
    private final BooleanOption B;
    private final BooleanOption C;
    private final BooleanOption D;
    private final BooleanOption E;
    private final BooleanOption F;
    private final BooleanOption G;
    private final BooleanOption H;
    private final tE I;
    private HitResult[] J;
    private BlockHitResult K;
    private hc_ L;
    private final Timer M;
    private final Timer N;
    private int O;
    private Entity P;
    private static final long Q;
    private static final Map T;

    private lh_() {
        long l;
        long l10 = l = Q ^ 0x5443F57B667DL;
        long l11 = l10 ^ 0x3C0FA90865EBL;
        long l12 = l10 ^ 0x7E4A8B3BBEFBL;
        super("AntiPhase", "Places item frames below players to prevent phasing", ModuleCategory.Combat, l12);
        this.y = new uA();
        this.z = new uC();
        this.A = new rP("AutoDisable", "Auto disable settings");
        this.B = new BooleanOption("OnJump", false, l11, "Disable when you jump", (Option)this.A);
        this.C = new BooleanOption("OnStep", false, l11, "Disable when you step", (Option)this.A);
        this.D = new BooleanOption("OnTP", false, l11, "Disable when you teleport/chorus", (Option)this.A);
        this.E = new BooleanOption("OnDeath", true, l11, "Disable when you die", (Option)this.A);
        this.F = new BooleanOption("WhenDone", false, l11, "Disable when done placing", (Option)this.A);
        this.G = new BooleanOption("OnlySurrounded", false, "Only frame targets in holes");
        this.H = new BooleanOption("Friends", false, "Target friends");
        this.I = new tE(this, 75);
        this.J = null;
        this.K = null;
        this.M = new Timer();
        this.N = new Timer();
        this.O = 0;
        this.P = null;
        Boze.d.subscribe(this.y);
        this.p = true;
        this.j(new Object[]{this.y.k});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        boolean bl;
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        long l16;
        block72: {
            long l17;
            long l18;
            long l19;
            long l20;
            block71: {
                l16 = (Long)objectArray[0];
                long l21 = l16 = Q ^ l16;
                l15 = l21 ^ 0x7B2E9AE8278BL;
                l20 = l21 ^ 0x3DACCD5F93EBL;
                l19 = l21 ^ 0x37920CF78A18L;
                l14 = l21 ^ 0x5F1FE594FDB3L;
                l13 = l21 ^ 0x64BFCE80DD9AL;
                l12 = l21 ^ 0x1CE34E0AFC19L;
                l11 = l21 ^ 0x6A238DF3B8BEL;
                l10 = l21 ^ 0x201F94937E06L;
                l = l21 ^ 0x3833D65B3A94L;
                l18 = l21 ^ 0x4939CF142874L;
                l17 = l21 ^ 0x648FE8F76C56L;
                CallSite callSite = StringDecryptor.a("r", (long)2558857625604655570L, (long)l16);
                try {
                    if (!this.B.a().booleanValue()) break block71;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                boolean bl2 = lh_.l.player.input.keyPresses.jump();
                if (!bl2) break block71;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l15;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)2538720817494110337L, (long)l16);
                return false;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l19;
            objectArray3[0] = this.z.c.a() != false && this.z.a();
            try {
                if (StringDecryptor.a("r", (Object)objectArray3, (long)2430209870198848573L, (long)l16) != false) {
                    return false;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l20;
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = this.z.a(objectArray4);
            objectArray5[1] = itemStack -> {
                long l = Q ^ 0x141D2D069152L;
                float f = itemStack.is(Items.ITEM_FRAME) ? 1.0f : 0.0f;
                return Float.valueOf(f);
            };
            objectArray5[0] = l18;
            int n = tr_.h(objectArray5);
            try {
                if (n != -1) break block72;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray6 = new Object[4];
            objectArray6[3] = new Object[0];
            objectArray6[2] = "No item frames found, disabling";
            objectArray6[1] = StringDecryptor.a("\u00fd", (Object)this, (long)2442489376888255365L, (long)l16);
            objectArray6[0] = l17;
            ChatUtility.g(objectArray6);
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l15;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)2538720817494110337L, (long)l16);
            return false;
        }
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l13;
        CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)2589351966748500962L, (long)l16);
        this.P = null;
        ArrayList<HitResult> arrayList = new ArrayList<HitResult>();
        Iterator iterator = callSite.iterator();
        block67: while (iterator.hasNext()) {
            LivingEntity livingEntity;
            block73: {
                livingEntity = (LivingEntity)iterator.next();
                try {
                    if (!this.G.a().booleanValue()) break block73;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray9 = new Object[3];
                objectArray9[2] = l12;
                objectArray9[1] = livingEntity;
                objectArray9[0] = true;
                if (!s_.c(objectArray9)) continue;
            }
            AABB aABB = livingEntity.getBoundingBox();
            Object[] objectArray10 = new Object[3];
            objectArray10[2] = l11;
            objectArray10[1] = dS.Feet;
            objectArray10[0] = aABB;
            BlockPos[] blockPosArray = uz_.a(objectArray10);
            HashSet<BlockPos> hashSet = new HashSet<BlockPos>();
            for (BlockPos blockPos : blockPosArray) {
                boolean bl3;
                Object[] objectArray11 = new Object[4];
                objectArray11[3] = d3.Off;
                objectArray11[2] = blockPos;
                objectArray11[1] = hashSet;
                objectArray11[0] = l;
                if (!uE.a(objectArray11)) continue;
                try {
                    bl3 = lh_.l.level.getEntitiesOfClass(ItemFrame.class, new AABB(blockPos), itemFrame -> true).isEmpty();
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (!bl3) continue;
                jY.l = true;
                jY.a = true;
                Object[] objectArray12 = new Object[3];
                objectArray12[2] = blockPos;
                objectArray12[1] = hashSet;
                objectArray12[0] = l10;
                HitResult hitResult = this.z.a(objectArray12);
                jY.l = false;
                jY.a = false;
                try {
                    if (hitResult == null) continue;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                HitResult hitResult2 = hitResult;
                if (!(hitResult2 instanceof BlockHitResult)) continue;
                BlockHitResult blockHitResult = (BlockHitResult)hitResult;
                if (blockHitResult.getDirection() != Direction.UP) continue;
                try {
                    arrayList.add(hitResult);
                    hashSet.add(blockPos);
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray13 = new Object[1];
                objectArray13[0] = l14;
                if (arrayList.size() < this.z.a(objectArray13)) continue;
                continue block67;
            }
        }
        if (!arrayList.isEmpty()) {
            this.J = arrayList.toArray(new HitResult[0]);
            return true;
        }
        try {
            bl = this.F.a();
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!bl) return false;
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l15;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray14, (long)2538720817494110337L, (long)l16);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        hc_ hc_2;
        long l;
        block34: {
            block33: {
                block31: {
                    lh_ lh_2;
                    block32: {
                        long l10 = (Long)objectArray[0];
                        long l11 = l10 = Q ^ l10;
                        l = l11 ^ 0x575897C7B8B2L;
                        long l12 = l11 ^ 0x193B841B26EDL;
                        CallSite callSite = StringDecryptor.a("r", (long)2028211402578540149L, (long)l10);
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = this.z.h;
                        objectArray2[1] = this.z.g;
                        objectArray2[0] = this.z.e;
                        st_.a.a(objectArray2);
                        CallSite callSite2 = callSite;
                        lh_ lh_3 = this;
                        if (callSite2 == null) {
                            block29: {
                                try {
                                    Object[] objectArray3 = new Object[1];
                                    objectArray3[0] = l12;
                                    if (StringDecryptor.a("\u00fd", (Object)lh_3, (Object)objectArray3, (long)2024122130170818238L, (long)l10) != false) break block29;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                this.L = null;
                                return false;
                            }
                            lh_3 = this;
                        }
                        if (callSite2 == null) {
                            block30: {
                                try {
                                    if (lh_3.J == null) break block30;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                int n = this.J.length;
                                if (n == 0) break block30;
                                lh_2 = this;
                                if (l10 <= 0L) break block31;
                                if (lh_2.J[0] instanceof BlockHitResult) break block32;
                            }
                            lh_3 = this;
                        }
                        lh_3.L = null;
                        return false;
                    }
                    lh_2 = this;
                }
                lh_2.K = (BlockHitResult)this.J[0];
                try {
                    if (kd_.x.O != null) break block33;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                hc_2 = new hc_(lh_.l.player);
                break block34;
            }
            hc_2 = kd_.x.O;
        }
        hc_ hc_3 = hc_2;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = this.K.getLocation();
        objectArray4[0] = lh_.l.player.getEyePosition();
        hc_ hc_4 = hd_.a(objectArray4);
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = this.z.f.a();
        objectArray5[1] = l;
        objectArray5[0] = hc_4;
        this.L = hc_3.e(objectArray5);
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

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
            this.J = null;
            this.z.g.e(new Object[0]);
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l13;
            this.z.c(objectArray4);
            this.P = null;
        }
    }

    @Override
    public void l() {
        long l;
        long l10 = l = Q ^ 0x294F098B18CAL;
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
        long l = Q ^ 0x1307E3B321CL;
        long l10 = l ^ 0x45FB1F3F2A33L;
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
        long l = Q ^ 0x1BE5C91CD45L;
        long l10 = l ^ 0x45753D95D56AL;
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
        long l = Q ^ 0x10E1752B5F93L;
        long l10 = l ^ 0x542A142F47BCL;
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
        long l10 = l = Q ^ 0xB7AB44DFEA6L;
        long l11 = l10 ^ 0x45F9A76A3742L;
        long l12 = l10 ^ 0x47EE3C39ECDFL;
        long l13 = l10 ^ 0x49640B29B189L;
        long l14 = l10 ^ 0x410B61224056L;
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
        if (this.L == null) {
            Object[] objectArray = new Object[2];
            objectArray[1] = l12;
            objectArray[0] = this;
            ty_.a(objectArray);
            this.M.a(new Object[0]);
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l11;
        objectArray[0] = itemStack -> {
            long l = Q ^ 0x1F9BC03FC6A7L;
            float f = itemStack.is(Items.ITEM_FRAME) ? 1.0f : 0.0f;
            return Float.valueOf(f);
        };
        int n = tr_.i(objectArray);
        try {
            if (n == -1) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        int n10 = lh_.l.player.getInventory().getSelectedSlot();
        if (n10 == n) {
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = n;
            objectArray2[2] = l14;
            objectArray2[1] = 75;
            objectArray2[0] = this;
            ty_.a(objectArray2);
            return;
        }
        try {
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = this.z.i.d(new Object[0]) * 50.0;
            objectArray3[0] = l13;
            bl = this.M.a(objectArray3);
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!bl) return;
        lh_ lh_2 = this;
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = n;
        objectArray4[2] = l14;
        objectArray4[1] = 75;
        objectArray4[0] = lh_2;
        if (!ty_.a(objectArray4)) return;
        this.M.a(new Object[0]);
        this.z.i.e(new Object[0]);
    }

    @EventHandler(priority=78)
    public void a(hb_ hb_2) {
        boolean bl;
        long l;
        int n;
        block10: {
            block9: {
                long l10 = Q ^ 0x6C61B39B129CL;
                long l11 = l10 ^ 0x1FED806952E2L;
                n = (int)(l11 >>> 32);
                l = l11 << 32 >>> 32;
                int[] nArray = v__.b();
                uC uC2 = this.z;
                if (uC2.d.a() == dZ.Mouse) break block9;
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
            long l10 = l = Q ^ 0x5466A3D70C80L;
            long l11 = l10 ^ 0x6B82E61C04A1L;
            long l12 = l10 ^ 0x510284BFF385L;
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
            boolean bl = blockHitResult2.getDirection() == this.K.getDirection();
            return bl;
        };
        hb_2.a(new Object[]{this.L.c(objectArray)});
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
                lh_ lh_2;
                block39: {
                    block42: {
                        block38: {
                            long l16 = l15 = Q ^ 0x57D8CFA4F03FL;
                            long l17 = l16 ^ 0x565BE3D1256DL;
                            l14 = l16 ^ 0x7106B053E976L;
                            l13 = l16 ^ 0x2BC2DE785E2EL;
                            l12 = l16 ^ 0x5B537B9EECB2L;
                            l11 = l16 ^ 0x683C8A6FF81EL;
                            l10 = l16 ^ 0x52BCE8CC0F3AL;
                            l = l16 ^ 0x6B33D63CBEE6L;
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
                        if (lh_.l.gui.screen() == null) break block39;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (!(lh_.l.gui.screen() instanceof wo)) {
                        return;
                    }
                }
                if (this.z.a()) break block43;
                try {
                    lh_2 = this;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (lh_2.z.d.a() != dZ.Normal) break block44;
            }
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l14;
        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-1334652094801100280L, (long)l15) == false) {
            return;
        }
        hc_ hc_2 = new hc_(lh_.l.player);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l13;
        hc_ hc_3 = this.L.b(objectArray2);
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
                if (blockHitResult.getBlockPos() == this.K.getBlockPos() && blockHitResult.getDirection() == this.K.getDirection()) {
                    pair = pair2;
                }
            }
            ++n10;
        }
    }

    @EventHandler(priority=78)
    public void a(RotationEvent rotationEvent) {
        long l = Q ^ 0x3EC2B48B1400L;
        long l10 = l ^ 0x5AFE6D592DE0L;
        int[] nArray = v__.b();
        boolean bl = this.z.b();
        if (bl) {
            HitResult hitResult = this.J[0];
            Vec3 vec3 = hitResult.getLocation();
            Object[] objectArray = new Object[2];
            objectArray[1] = vec3;
            objectArray[0] = l10;
            rotationEvent.c(objectArray);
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
        Object v11 = null;
        Object v12 = null;
        Object[] v13 = new Object[0];
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object[] v19 = new Object[0];
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object[] v22 = new Object[0];
        Object[] v23 = new Object[0];
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v29 = null;
        boolean v3 = false;
        Object[] v31 = new Object[0];
        Object[] v32 = new Object[0];
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object[] v36 = new Object[0];
        Object[] v37 = new Object[0];
        Object[] v38 = new Object[0];
        Object v39 = null;
        Object[] v4 = new Object[0];
        Object v40 = null;
        Object v41 = null;
        Object[] v43 = new Object[0];
        Object v45 = null;
        Object[] v47 = new Object[0];
        Object[] v49 = new Object[0];
        Object v5 = null;
        Object[] v50 = new Object[0];
        Object v51 = null;
        Object v52 = null;
        Object v53 = null;
        Object[] v54 = new Object[0];
        Object[] v55 = new Object[0];
        Object[] v56 = new Object[0];
        Object[] v57 = new Object[0];
        Object[] v58 = new Object[0];
        Object[] v59 = new Object[0];
        Object v6 = null;
        Object v60 = null;
        Object v61 = null;
        Object v62 = null;
        boolean v63 = false;
        Object[] v64 = new Object[0];
        Object v65 = null;
        Object v66 = null;
        Object[] v67 = new Object[0];
        Object v68 = null;
        Object v69 = null;
        Object[] v7 = new Object[0];
        Object v70 = null;
        Object[] v72 = new Object[0];
        Object v73 = null;
        Object v74 = null;
        Object v75 = null;
        Object v76 = null;
        boolean v78 = false;
        Object[] v79 = new Object[0];
        Object[] v8 = new Object[0];
        Object v80 = null;
        Object v81 = null;
        Object v82 = null;
        Object v83 = null;
        boolean v84 = false;
        Object v85 = null;
        Object v86 = null;
        Object v87 = null;
        Object v88 = null;
        Object[] v89 = new Object[0];
        Object v9 = null;
        Object[] v90 = new Object[0];
        Object v91 = null;
        Object v92 = null;
        Object[] v93 = new Object[0];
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
        Object var48_32 = null;
        Object var49_33 = null;
        long var4_3 = 0L;
        Object var50_34 = null;
        Object var51_35 = null;
        Object var52_25 = null;
        Object var53_26 = null;
        Object var53_27 = null;
        Object var54_28 = null;
        Object var54_29 = null;
        Object var55_30 = null;
        Object var55_31 = null;
        Object var56_36 = null;
        Object var57_37 = null;
        Object var58_38 = null;
        Object var59_39 = null;
        Object var60_40 = null;
        Object var61_41 = null;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block141: {
            block148: {
                block147: {
                    block153: {
                        block146: {
                            block145: {
                                block144: {
                                    block143: {
                                        block142: {
                                            v0 = var2_2 = lh_.Q ^ 27424559085441L;
                                            var4_3 = v0 ^ 63714334001963L;
                                            var6_4 = v0 ^ 95049039609445L;
                                            var8_5 = v0 ^ 50141978705494L;
                                            var10_6 = v0 ^ 33561173245761L;
                                            var12_7 = v0 ^ 21705181620530L;
                                            var14_8 = v0 ^ 18785828323613L;
                                            var16_9 = v0 ^ 43731784010817L;
                                            var18_10 = v0 ^ 42971195064224L;
                                            var20_11 = v0 ^ 87440572438168L;
                                            var22_12 = v0 ^ 64867140615152L;
                                            var24_13 = v0 ^ 99986712721582L;
                                            var26_14 = v0 ^ 39963979630832L;
                                            var28_15 = v0 ^ 139894902043611L;
                                            var30_16 = v0 ^ 29379483245518L;
                                            var32_17 = v0 ^ 18170664550973L;
                                            var34_18 = v0 ^ 36091839018099L;
                                            var36_19 = v0 ^ 57648949079210L;
                                            var38_20 = v0 ^ 36259863163363L;
                                            var40_21 = v0 ^ 98102807161545L;
                                            var42_22 = v0 ^ 121141496782929L;
                                            var44_23 = v0 ^ 110932127163840L;
                                            var46_24 = v0 ^ 32527405467780L;
                                            var52_25 = v__.b();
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
                                            v4[1] = var32_17;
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
                                            v7[0] = var28_15;
                                            v8 = new Object[3];
                                            v8[2] = this.z.d(new Object[0]);
                                            v8[1] = this.z.a((Object[])v7).type;
                                            v8[0] = var38_20;
                                            if (var1_1.b(v8)) {
                                                return;
                                            }
                                            try {
                                                if (this.J == null) {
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
                                                if (!this.z.b()) break block141;
                                            }
                                            catch (MatchException v11) {
                                                throw v11;
                                            }
                                            catch (MatchException v12) {
                                                throw v12;
                                            }
                                            v13 = new Object[1];
                                            v13[0] = var22_12;
                                            this.z.a(v13);
                                            try {
                                                if (this.K == null) break block142;
                                            }
                                            catch (MatchException v14) {
                                                throw v14;
                                            }
                                            catch (MatchException v15) {
                                                throw v15;
                                            }
                                            v16 = this;
                                            if (v16.L != null) break block143;
                                        }
                                        try {
                                            v19 = new Object[1];
                                            v19[0] = var14_8;
                                            if (this.z.e(v19) != false) return;
                                        }
                                        catch (MatchException v20) {
                                            throw v20;
                                        }
                                        catch (MatchException v21) {
                                            throw v21;
                                        }
                                        v22 = new Object[1];
                                        v22[0] = var12_7;
                                        this.z.c(v22);
                                        return;
                                    }
                                    v23 = new Object[2];
                                    v23[1] = var6_4;
                                    // pseudo: v23[0] = (Function<ItemStack, Float>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$onInteract$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Ljava/lang/Float;)();
                                    var53_26 = tr_.i(v23);
                                    try {
                                        if (var53_26 == -1) break block144;
                                    }
                                    catch (MatchException v24) {
                                        throw v24;
                                    }
                                    catch (MatchException v25) {
                                        throw v25;
                                    }
                                    v26 = lh_.l.player.getInventory().getSelectedSlot();
                                    if (v26 == var53_26) break block145;
                                }
                                v29 = this;
                                v31 = new Object[1];
                                v31[0] = var14_8;
                                if (!v29.z.e(v31)) {
                                    v32 = new Object[1];
                                    v32[0] = var12_7;
                                    this.z.c(v32);
                                }
                                this.J = null;
                                this.K = null;
                                this.N.a(new Object[0]);
                                return;
                            }
                            try {
                                if (kd_.x.O != null) break block146;
                            }
                            catch (MatchException v33) {
                                throw v33;
                            }
                            catch (MatchException v34) {
                                throw v34;
                            }
                            v35 = new hc_(lh_.l.player);
                            break block153;
                        }
                        v35 = kd_.x.O;
                    }
                    var54_28 = v35;
                    v36 = new Object[1];
                    v36[0] = var18_10;
                    v37 = new Object[4];
                    v37[3] = true;
                    v37[2] = var54_28;
                    v37[1] = var46_24;
                    v37[0] = lD.b(v36);
                    var55_30 = va_.b(v37);
                    v38 = new Object[3];
                    v38[2] = var26_14;
                    v38[1] = var55_30;
                    v38[0] = this.K;
                    try {
                        if (!jX.a(v38)) break block147;
                    }
                    catch (MatchException v39) {
                        throw v39;
                    }
                    catch (MatchException v40) {
                        throw v40;
                    }
                    v41 = this;
                    v43 = new Object[2];
                    v43[1] = this.z.j.d(new Object[0]) * 50.0;
                    v43[0] = var24_13;
                    if (!v41.N.a(v43)) break block148;
                    v45 = this;
                    v47 = new Object[2];
                    v47[1] = var8_5;
                    v47[0] = this.K;
                    if (!v45.z.c(v47)) break block148;
                    ((KeyBindingAccessor)lh_.l.options.keyUse).setClickCount(1);
                    v49 = new Object[1];
                    v49[0] = var16_9;
                    this.z.b(v49);
                    this.N.a(new Object[0]);
                    this.z.j.e(new Object[0]);
                    v50 = new Object[2];
                    v50[1] = this.K;
                    v50[0] = var40_21;
                    this.y.a(v50);
                    break block148;
                }
                try {
                    v51 = this;
                }
                catch (MatchException v52) {
                    throw v52;
                }
                catch (MatchException v53) {
                    throw v53;
                }
                v54 = new Object[1];
                v54[0] = var14_8;
                if (!v51.z.e(v54)) {
                    v55 = new Object[1];
                    v55[0] = var12_7;
                    this.z.c(v55);
                }
                this.N.a(new Object[0]);
            }
            this.J = null;
            this.K = null;
            return;
        }
        v56 = new Object[2];
        v56[1] = true;
        v56[0] = var10_6;
        var53_27 = vd_.a.a(v56);
        for (var54_29 = 0; var54_29 < this.J.length; ++var54_29) {
            block156: {
                block157: {
                    block152: {
                        block154: {
                            block155: {
                                block151: {
                                    block150: {
                                        block149: {
                                            var55_31 = this.J[var54_29];
                                            if (var55_31.getType() != HitResult.Type.BLOCK) continue;
                                            v57 = new Object[1];
                                            v57[0] = var30_16;
                                            v58 = new Object[3];
                                            v58[2] = this.z.a(v57);
                                            // pseudo: v58[1] = (Function<ItemStack, Float>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$onInteract$1(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Ljava/lang/Float;)();
                                            v58[0] = var42_22;
                                            var56_36 = tr_.h(v58);
                                            if (var56_36 == -1) {
                                                this.J = null;
                                                break;
                                            }
                                            var57_37 = (BlockHitResult)var55_31;
                                            var58_38 = var57_37.getBlockPos();
                                            var59_39 = lh_.l.level.getBlockState(var58_38).isAir();
                                            if (!var59_39) {
                                                var58_38 = var58_38.relative(var57_37.getDirection());
                                            }
                                            v59 = new Object[1];
                                            v59[0] = var30_16;
                                            v60 = this.z.a(v59);
                                            try {
                                                if (this.z.v.a().booleanValue()) {
                                                }
                                                // pseudo: GOTO lbl_1000
                                            }
                                            catch (MatchException v61) {
                                                throw v61;
                                            }
                                            catch (MatchException v62) {
                                                throw v62;
                                            }
                                            if (this.z.v.e(new Object[0])) {
                                                v63 = true;
                                            } else lbl_1000:
                                            // 2 sources

                                            {
                                                v63 = false;
                                            }
                                            v64 = new Object[4];
                                            v64[3] = v63;
                                            v64[2] = var56_36;
                                            v64[1] = var36_19;
                                            v64[0] = v60;
                                            try {
                                                if (this.I.b(v64)) break block149;
                                            }
                                            catch (MatchException v65) {
                                                throw v65;
                                            }
                                            catch (MatchException v66) {
                                                throw v66;
                                            }
                                            this.J = null;
                                            break;
                                        }
                                        var60_40 = var53_27.containsKey(var58_38) != false && var58_38.equals(((ClientPlayerInteractionManagerAccessor)lh_.l.gameMode).getDestroyBlockPos()) == false;
                                        var61_41 = new AABB(var58_38);
                                        // pseudo: if (!lh_.l.level.getEntitiesOfClass(EndCrystal.class, var61_41, (Predicate<EndCrystal>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onInteract$2(net.minecraft.world.entity.boss.enderdragon.EndCrystal ), (Lnet/minecraft/world/entity/boss/enderdragon/EndCrystal;)Z)()).isEmpty()) {
                                            var60_40 = true;
                                        }
                                        if (var54_29 > 0) {
                                            try {
                                                v67 = new Object[2];
                                                v67[1] = var55_31.getLocation();
                                                v67[0] = var34_18;
                                                v68 = this.z.b(v67);
                                            }
                                            catch (MatchException v69) {
                                                throw v69;
                                            }
                                            catch (MatchException v70) {
                                                throw v70;
                                            }
                                            if (v68) break block150;
                                            v72 = new Object[1];
                                            v72[0] = var4_3;
                                            this.I.a(v72);
                                            this.J = null;
                                            return;
                                        }
                                    }
                                    if (!lh_.l.level.getBlockState(var57_37.getBlockPos()).isAir()) break block154;
                                    try {
                                        v73 = var57_37;
                                        v74 = var56_36;
                                    }
                                    catch (MatchException v75) {
                                        throw v75;
                                    }
                                    catch (MatchException v76) {
                                        throw v76;
                                    }
                                    if (v74 != -2) break block151;
                                    v78 = true;
                                    break block155;
                                }
                                v78 = false;
                            }
                            v79 = new Object[3];
                            v79[2] = var20_11;
                            v79[1] = v78;
                            v79[0] = v73;
                            md_.a(v79);
                            break block156;
                        }
                        try {
                            v80 = var1_1;
                            v81 = this;
                            v82 = d2.Packet;
                            v83 = this.z.w.a();
                            v84 = false;
                            v85 = var57_37;
                            if (var56_36 != -2) break block152;
                        }
                        catch (MatchException v86) {
                            throw v86;
                        }
                        catch (MatchException v87) {
                            throw v87;
                        }
                        v88 = InteractionHand.OFF_HAND;
                        break block157;
                    }
                    v88 = InteractionHand.MAIN_HAND;
                }
                var48_32 = v88;
                var49_33 = v85;
                var50_34 = v84;
                var51_35 = v83;
                v89 = new Object[7];
                v89[6] = var48_32;
                v89[5] = var49_33;
                v89[4] = var50_34;
                v89[3] = var51_35;
                v89[2] = var44_23;
                v89[1] = v82;
                v89[0] = v81;
                v80.e(v89);
            }
            uE.a.put(var58_38, System.currentTimeMillis());
            v90 = new Object[2];
            v90[1] = var57_37;
            v90[0] = var40_21;
            this.y.a(v90);
            this.O = this.z.b(new Object[0]);
            try {
                if (!var60_40) continue;
            }
            catch (MatchException v91) {
                throw v91;
            }
            catch (MatchException v92) {
                throw v92;
            }
            uE.a.remove(var58_38);
        v93 = new Object[1];
        v93[0] = var4_3;
        this.I.a(v93);
        this.J = null;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    }
    private List c(Object[] objectArray) {
        Object object;
        block16: {
            long l = (Long)objectArray[0];
            long l10 = (l = Q ^ l) ^ 0x7B51C53F6737L;
            ArrayList arrayList = new ArrayList();
            Iterator<Entity> iterator = lh_.l.level.entitiesForRendering().iterator();
            CallSite callSite = StringDecryptor.a("r", (long)-1778119200220590846L, (long)l);
            while (iterator.hasNext()) {
                CallSite callSite2;
                Object object2;
                Entity entity;
                block17: {
                    block18: {
                        entity = iterator.next();
                        object = entity;
                        if (l <= 0L || callSite != null) break block16;
                        try {
                            object2 = object instanceof LivingEntity;
                            callSite2 = callSite;
                            if (l < 0L) break block17;
                            if (callSite2 != null) break block18;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (object2 == 0 && l > 0L) continue;
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = entity;
                        objectArray2[0] = l10;
                        object2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-1789932620085989193L, (long)l);
                    }
                    callSite2 = callSite;
                }
                if (l >= 0L) {
                    if (callSite2 == null) {
                        if (object2 == 0 && l >= 0L) continue;
                        double d = entity.getEyePosition().distanceTo(lh_.l.player.getEyePosition()) - (this.z.o.a(new Object[0]) + 2.5);
                        object2 = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                    }
                    callSite2 = callSite;
                }
                if (l >= 0L) {
                    if (callSite2 == null) {
                        if (object2 > 0 && l > 0L) continue;
                        object2 = ((LivingEntity)entity).isDeadOrDying();
                    }
                    callSite2 = callSite;
                }
                if (l > 0L) {
                    if (callSite2 == null) {
                        if (object2 != 0 && l > 0L) continue;
                        float f = ((LivingEntity)entity).getHealth() + ((LivingEntity)entity).getAbsorptionAmount() - 0.0f;
                        object2 = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
                    }
                    callSite2 = callSite;
                }
                if (callSite2 != null || object2 <= 0 && l > 0L) continue;
                object2 = arrayList.add((LivingEntity)entity);
            }
            object = arrayList.stream().sorted(Comparator.comparing(livingEntity -> Float.valueOf(livingEntity.distanceTo(lh_.l.player)))).collect(Collectors.toList());
        }
        return (List)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    @EventHandler
    public void a(gJ gJ2) {
        long l = Q ^ 0x74BD17609A0EL;
        long l10 = l ^ 0x307676648221L;
        int[] nArray = v__.b();
        lh_ lh_2 = this;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        lh_2.m(objectArray);
    }

    private static /* synthetic */ boolean lambda$onInteract$2(EndCrystal endCrystal) {
        return true;
    }

    private static /* synthetic */ Float lambda$onInteract$1(ItemStack itemStack) {
        long l = Q ^ 0x18CF9FF00325L;
        float f = itemStack.is(Items.ITEM_FRAME) ? 1.0f : 0.0f;
        return Float.valueOf(f);
    }

    private static /* synthetic */ Float lambda$onInteract$0(ItemStack itemStack) {
        long l = Q ^ 0x3FDBB30C0385L;
        float f = itemStack.is(Items.ITEM_FRAME) ? 1.0f : 0.0f;
        return Float.valueOf(f);
    }

    static {
        Q = 103140099299658L;
        T = new HashMap(13);
        x = new lh_();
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

