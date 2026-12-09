/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Option;
import dev.boze.client.RotationEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.d1;
import dev.boze.client.dT;
import dev.boze.client.dU;
import dev.boze.client.dV;
import dev.boze.client.dW;
import dev.boze.client.dX;
import dev.boze.client.jY;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.rq_;
import dev.boze.client.s7;
import dev.boze.client.sL;
import dev.boze.client.t6;
import dev.boze.client.tE;
import dev.boze.client.uC;
import dev.boze.client.uE;
import dev.boze.client.uK;
import dev.boze.client.uf_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class uD
extends uC {
    private final ModeOption C;
    public final ModeOption D;
    public final BooleanOption E;
    public final ModeOption F;
    public final BooleanOption G;
    private final BooleanOption H;
    private final FloatOption I;
    public final BooleanOption J;
    public final ModeOption K;
    public final ModeOption L;
    public final rq_ M;
    private final Option[] N;
    private boolean O;
    private final LinkedList P;
    private static final long Q = 14759239845607L;
    private static final Map X = new HashMap(13);

    public uD() {
        long l;
        long l10 = l = Q ^ 0x3585B40FE251L;
        long l11 = l10 ^ 0x7D9FAEB13055L;
        long l12 = l10 ^ 0x240AE5FCB92AL;
        long l13 = l10 ^ 0xD6BA3B87E6AL;
        long l14 = l10 ^ 0x391C9886498FL;
        this.C = new ModeOption("Await", dU.Semi, "Await placement confirmation before further placements\n - Off: Don't await\n - Semi: Only await when placing many blocks\n - Strict: Always await\nNot needed on most servers\n", this::a);
        this.D = new ModeOption("Attack", dT.Packet, "Attack crystals in the way of placements\n - Off: Don't attack\n - Tick: Attack on tick\n - Packet: Attack on spawn packet\n", this::a);
        this.E = new BooleanOption("Inhibit", true, l13, "Prevent repeated attacks on the same crystal", (Option)this.D);
        this.F = new ModeOption("Async", dX.Off, "Place asynchronously after attacking\n - Off: Don't place asynchronously\n - Strict: Place asynchronously till next tick\n - On: Place asynchronously till server responds\nExperimental option - please give feedback\n", l11, (Option)this.D);
        this.G = new BooleanOption("AntiPop", false, l13, "Won't attack crystals that will pop/kill you\nThe enemy can still attack them, damaging you\nIn most cases, it makes sense to leave this off\n", (Option)this.D);
        this.H = new BooleanOption("YawStep", false, "Slow down rotations when attacking crystals in the way", l14, () -> {
            boolean bl;
            long l = Q ^ 0x70BC779E17E8L;
            long l10 = l ^ 0x47D4AAB18C1FL;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == d1.NCP;
            }
            catch (MatchException matchException) {
                throw uD.a((Exception)matchException);
            }
            return bl;
        }, this.D);
        this.I = new FloatOption("YawAngle", 0.3f, 0.1f, 1.0f, 0.05f, "Maximum angle fraction to rotate by per tick", () -> {
            uD uD2;
            boolean bl;
            block7: {
                long l = Q ^ 0x2ADD89CCA95CL;
                long l10 = l ^ 0x1DB554E332ABL;
                bl = uC.g();
                try {
                    uD2 = this;
                    if (!bl) break block7;
                }
                catch (MatchException matchException) {
                    try {
                        throw uD.a((Exception)matchException);
                    }
                    catch (MatchException matchException2) {
                        throw uD.a((Exception)matchException2);
                    }
                }
                {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    if (uD2.a(objectArray) != d1.NCP) return false;
                }
                uD2 = this;
            }
            try {
                boolean bl2 = uD2.H.a();
                if (!bl) return bl2;
                if (!bl2) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw uD.a((Exception)matchException);
            }
        }, l12, this.D);
        this.J = new BooleanOption("Extension", false, "Extend around players in the way");
        this.K = new ModeOption("Shield", dW.Both, "Shield placements from being mined or pre-placed\n - Off: Don't shield\n - Mine: Surround blocks being mined\n - PrePlace: Block positions where there is a pre-placed crystal\n - Both: Do both\nPrePlace only works when Attack is enabled\n");
        this.L = new ModeOption("Filter", dV.BlastProof, "Filter for blocks to place\n - Obsidian: Only Obsidian\n - BlastProof: Most blast-proof block found\n - Custom: Custom blocks\nTo add or remove custom blocks:\n Use '.set <module> blocklist add <block>' to add\n Use '.set <module> blocklist del <block>' to remove\n Use '.set <module> blocklist list' to list all blocks\n");
        this.M = new rq_("BlockList", "Blocks for custom mode");
        this.N = new Option[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.k, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.C, this.u, this.v, this.w, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M};
        this.O = false;
        this.P = new LinkedList();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] objectArray) {
        block23: {
            CallSite callSite;
            RotationEvent rotationEvent;
            block24: {
                block22: {
                    long l = (Long)objectArray[0];
                    rotationEvent = (RotationEvent)objectArray[1];
                    boolean bl = (Boolean)objectArray[2];
                    long l10 = (l = Q ^ l) ^ 0x60CBEA8A0C5AL;
                    callSite = StringDecryptor.a("r", (long)1575496852341495245L, (long)l);
                    uD uD2 = this;
                    if (callSite != false) {
                        try {
                            uD2.O = false;
                            if (!bl) break block22;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        uD2 = this;
                    }
                    if (callSite != false) {
                        try {
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l10;
                            if (uD2.a(objectArray2) != d1.NCP) break block22;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        uD2 = this;
                    }
                    if (uD2.H.a().booleanValue()) break block24;
                }
                return;
            }
            float f = ((ClientPlayerEntityAccessor)((Object)uD.l.player)).getLastYawClient();
            float f5 = Mth.wrapDegrees(rotationEvent.e - f);
            float f10 = 180.0f * this.I.a(new Object[0]).floatValue();
            if (callSite != false) {
                try {
                    if (!(Math.abs(f5) > f10)) break block23;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                rotationEvent.e = f + f5 * (f10 / Math.abs(f5));
            }
            this.O = true;
        }
    }

    public boolean h(Object[] objectArray) {
        return this.O;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        long l10 = l = Q ^ l;
        long l11 = l10 ^ 0x78A90805C680L;
        long l12 = l10 ^ 0x753ACD67E9FL;
        CallSite callSite = StringDecryptor.a("r", (long)-2375839668194222313L, (long)l);
        uD uD2 = this;
        if (callSite != false) {
            try {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l11;
                if (uD2.a(objectArray2) != d1.NCP) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            uD2 = this;
        }
        boolean bl = uD2.H.a();
        if (callSite == false) return bl;
        if (!bl) {
            return false;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l12;
        objectArray3[0] = vec3;
        float f = t6.a(objectArray3)[0];
        float f5 = ((ClientPlayerEntityAccessor)((Object)uD.l.player)).getLastYawClient();
        float f10 = Mth.wrapDegrees(f - f5);
        float f11 = 180.0f * this.I.a(new Object[0]).floatValue();
        if (!(Math.abs(f10) > f11)) return false;
        return true;
    }

    @Override
    public Option[] a(Object[] objectArray) {
        return this.N;
    }

    public void e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = Q ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-6578573413225519964L, (long)l);
        while (!this.P.isEmpty()) {
            ((Runnable)this.P.poll()).run();
            if (callSite != false) continue;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean g(Object[] objectArray) {
        InteractionHand interactionHand;
        BlockHitResult blockHitResult;
        long l;
        long l10;
        long l11;
        long l12;
        int n;
        tE tE2;
        BlockPos blockPos;
        block68: {
            double d;
            long l13;
            Vec3 vec3;
            int n10;
            block73: {
                double d9;
                block69: {
                    long l14;
                    block66: {
                        boolean bl;
                        long l15;
                        block72: {
                            block67: {
                                AABB aABB;
                                block64: {
                                    boolean bl2;
                                    block71: {
                                        block65: {
                                            blockPos = (BlockPos)objectArray[0];
                                            tE2 = (tE)objectArray[1];
                                            n = (Integer)objectArray[2];
                                            n10 = (Integer)objectArray[3];
                                            vec3 = (Vec3)objectArray[4];
                                            aABB = (AABB)objectArray[5];
                                            long l16 = (Long)objectArray[6];
                                            long l17 = l16 = Q ^ l16;
                                            long l18 = l17 ^ 0x699E175E7C3DL;
                                            l12 = l17 ^ 0x27ED748D023L;
                                            l11 = l17 ^ 0x213400DF80C6L;
                                            l13 = l17 ^ 0x6C62470E048CL;
                                            l14 = l17 ^ 0x3ECBA9275796L;
                                            l15 = l17 ^ 0x3E10BCB2347EL;
                                            long l19 = l17 ^ 0x1FCD8E843DCEL;
                                            l10 = l17 ^ 0x3E4C5A8F9A57L;
                                            l = l17 ^ 0xDD6E16AC4F0L;
                                            CallSite callSite = StringDecryptor.a("r", (long)6939086964223417527L, (long)l16);
                                            Object[] objectArray2 = new Object[1];
                                            objectArray2[0] = l18;
                                            if (StringDecryptor.a("r", (Object)objectArray2, (long)7026066392079874771L, (long)l16) != false) {
                                                return false;
                                            }
                                            Object[] objectArray3 = new Object[3];
                                            objectArray3[2] = blockPos;
                                            objectArray3[1] = null;
                                            objectArray3[0] = l19;
                                            HitResult hitResult = this.a(objectArray3);
                                            if (!(hitResult instanceof BlockHitResult)) return false;
                                            blockHitResult = (BlockHitResult)hitResult;
                                            if (!this.d(new Object[0])) break block66;
                                            BlockPos blockPos2 = blockHitResult.getBlockPos();
                                            boolean bl3 = uD.l.level.getBlockState(blockPos2).isAir();
                                            try {
                                                if (bl3) break block64;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            if (this.b.a() != d1.Grim) break block65;
                                            bl2 = true;
                                            break block71;
                                        }
                                        bl2 = false;
                                    }
                                    Object[] objectArray4 = new Object[4];
                                    objectArray4[3] = true;
                                    objectArray4[2] = blockHitResult.getLocation();
                                    objectArray4[1] = l15;
                                    objectArray4[0] = bl2;
                                    uK.b(objectArray4);
                                    break block66;
                                }
                                try {
                                    if (n10 == -1) break block66;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (vec3 == null) break block66;
                                boolean bl4 = aABB.contains(uD.l.player.getEyePosition());
                                if (bl4) break block66;
                                if (this.b.a() != d1.Grim) break block67;
                                bl = true;
                                break block72;
                            }
                            bl = false;
                        }
                        Object[] objectArray5 = new Object[4];
                        objectArray5[3] = true;
                        objectArray5[2] = vec3;
                        objectArray5[1] = l15;
                        objectArray5[0] = bl;
                        uK.b(objectArray5);
                    }
                    if (n10 == -1) break block68;
                    try {
                        if (vec3 == null) break block68;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (!this.G.a().booleanValue()) break block69;
                    Object[] objectArray6 = new Object[3];
                    objectArray6[2] = vec3;
                    objectArray6[1] = l14;
                    objectArray6[0] = uD.l.player;
                    d9 = sL.c(objectArray6);
                    break block73;
                }
                d9 = d = 0.0;
            }
            if (d > (double)(uD.l.player.getHealth() + uD.l.player.getAbsorptionAmount())) {
                return false;
            }
            Object[] objectArray7 = new Object[3];
            objectArray7[2] = l13;
            objectArray7[1] = vec3;
            objectArray7[0] = n10;
            this.f(objectArray7);
        }
        if (n >= 0) {
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = l12;
            Object[] objectArray9 = new Object[3];
            objectArray9[2] = n;
            objectArray9[1] = l10;
            objectArray9[0] = this.a(objectArray8);
            tE2.a(objectArray9);
        }
        InteractionHand interactionHand2 = interactionHand = n == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
        if (this.w.a().booleanValue()) {
            block70: {
                jY.m = true;
                try {
                    if (this.D.a() == dT.Off) break block70;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                jY.b = true;
            }
            uD.l.gameMode.useItemOn(uD.l.player, interactionHand, blockHitResult);
            jY.m = false;
            if (this.D.a() != dT.Off) {
                jY.b = false;
            }
        } else {
            Object[] objectArray10 = new Object[3];
            objectArray10[2] = blockHitResult;
            objectArray10[1] = interactionHand;
            objectArray10[0] = l;
            uf_.a(objectArray10);
        }
        uD.l.player.connection.send(new ServerboundSwingPacket(interactionHand));
        if (n >= 0) {
            Object[] objectArray11 = new Object[1];
            objectArray11[0] = l11;
            tE2.a(objectArray11);
        }
        try {
            if (this.F.a() == dX.Strict) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        uE.a.put(blockPos, System.currentTimeMillis());
        return true;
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
    public boolean i(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        Entity entity;
        BlockPos blockPos;
        block28: {
            BlockPos blockPos2 = (BlockPos)objectArray[0];
            long l = (Long)objectArray[1];
            blockPos = (BlockPos)objectArray[2];
            entity = (Entity)objectArray[3];
            l = Q ^ l;
            callSite = StringDecryptor.a("r", (long)1604827435271296597L, (long)l);
            if (entity == null) {
                return false;
            }
            if (this.C.a() == dU.Off) return false;
            try {
                bl = uD.l.level.getBlockState(blockPos2).isAir();
                if (callSite == false) break block28;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (bl) {
                return false;
            }
            bl = uE.a.containsKey(blockPos2);
        }
        if (callSite == false) return bl;
        try {
            if (!bl) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Enum enum_ = this.C.a();
        dU dU2 = dU.Strict;
        if (enum_ == dU2) {
            return true;
        }
        if (this.C.a() != dU.Semi) return false;
        AABB aABB = entity.getBoundingBox();
        try {
            if (!aABB.contains((double)blockPos.getX() + 0.5, blockPos.getY() - 1, (double)blockPos.getZ() + 0.5)) return false;
            return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
    }

    // removed duplicate method

    public static int c(Object[] objectArray) {
        double d = (Double)objectArray[0];
        return Mth.floor(d + 0.5);
    }

    public static AABB b(Object[] objectArray) {
        AABB aABB;
        block4: {
            AABB aABB2;
            block3: {
                long l = (Long)objectArray[0];
                Entity entity = (Entity)objectArray[1];
                l = Q ^ l;
                aABB2 = entity.getBoundingBox().contract(1.0E-4, 0.0, 1.0E-4);
                BlockPos blockPos = BlockPos.containing(entity.getX(), aABB2.minY, entity.getZ());
                CallSite callSite = StringDecryptor.a("r", (long)-9177497526380430247L, (long)l);
                if (uD.l.level.getBlockState(blockPos).getCollisionShape(uD.l.level, blockPos).isEmpty()) break block3;
                aABB = aABB2;
                if (callSite != false) break block4;
                double d = aABB.minY - Math.floor(aABB2.minY);
                if (d >= 0.5) {
                    aABB2 = aABB2.move(0.0, 1.0 - d + 0.005, 0.0);
                }
            }
            aABB = aABB2;
        }
        return aABB;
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

