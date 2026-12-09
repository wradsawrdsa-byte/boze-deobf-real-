/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Boze;
import dev.boze.client.DoubleOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.a__;
import dev.boze.client.ak_;
import dev.boze.client.dN;
import dev.boze.client.gH;
import dev.boze.client.jW;
import dev.boze.client.jX;
import dev.boze.client.jY;
import dev.boze.client.k__;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixininterfaces.IEndCrystalEntity;
import dev.boze.client.sL;
import dev.boze.client.t6;
import dev.boze.client.uf_;
import dev.boze.client.v__;
import dev.boze.client.ww;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lF
extends Module {
    public static final lF x;
    private ModeOption y;
    private final ModeOption z;
    private ModeOption A;
    private BooleanOption B;
    private BooleanOption C;
    private BooleanOption D;
    private final BooleanOption E;
    private final ModeOption F;
    private final BooleanOption G;
    private final BooleanOption H;
    private final DoubleOption I;
    private final BooleanOption J;
    private final DoubleOption K;
    private final DoubleOption L;
    private BlockPos M;
    private boolean N;
    private EndCrystal O;
    private jW P;
    private boolean Q;
    private static final long R;
    private static final Map U;

    public lF() {
        long l;
        long l10 = l = R ^ 0x72B7D7208568L;
        long l11 = l10 ^ 0x417E2110F71FL;
        long l12 = l10 ^ 0x3B157C9D8B0L;
        super("SelfFill", "Places a block in your feet", ModuleCategory.Combat, l12);
        this.y = new ModeOption("Type", ak_.Burrow, "Type of SelfFill");
        this.z = new ModeOption("Place", k__.Vanilla, "Place mode");
        this.A = new ModeOption("Mode", RotationMode.NCP, "Mode to use for placing", () -> {
            boolean bl;
            long l = R ^ 0x5718E7B11D48L;
            try {
                bl = this.y.a() == ak_.Web;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.B = new BooleanOption("Rotate", true, "Rotate");
        this.C = new BooleanOption("Swing", true, "Swing", () -> {
            boolean bl;
            long l = R ^ 0x638BE1B92E93L;
            try {
                bl = this.y.a() == ak_.Burrow;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.D = new BooleanOption("OnlyEChests", false, "Only use E-Chests", () -> {
            boolean bl;
            long l = R ^ 0x45D92EF7931L;
            try {
                bl = this.y.a() == ak_.Burrow;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.E = new BooleanOption("AttackCrystals", true, "Attack crystals in the way", () -> {
            boolean bl;
            long l = R ^ 0x255551D52746L;
            try {
                bl = this.y.a() == ak_.Burrow;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.F = new ModeOption("Swap", dN.Silent, "Auto Swap mode");
        this.G = new BooleanOption("Await", false, "When in block, wait till mined instead of disabling instantly");
        this.H = new BooleanOption("CustomOffset", false, "Custom SelfFill offset", () -> {
            boolean bl;
            long l = R ^ 0xF7616AFB946L;
            try {
                bl = this.y.a() == ak_.Burrow;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.I = new DoubleOption("Offset", -9.0, -30.0, 30.0, 0.1, "SelfFill offset", () -> {
            boolean bl;
            lF lF2;
            long l = R ^ 0x363EE75518E5L;
            int[] nArray = v__.b();
            try {
                lF2 = this;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            try {
                bl = lF2.H.a();
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.J = new BooleanOption("Proximity", false, "Only self fill when a target is nearby");
        this.K = new DoubleOption("Horizontal", 4.0, 0.5, 8.0, 0.5, "Horizontal proximity radius", l11, this.J);
        this.L = new DoubleOption("Vertical", 2.0, 0.5, 8.0, 0.5, "Vertical proximity radius", l11, this.J);
        this.M = null;
        this.N = false;
        this.O = null;
        this.P = null;
        this.Q = false;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.M = null;
        this.N = false;
        this.P = null;
        this.O = null;
        this.Q = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=150)
    public void a(RotationEvent rotationEvent) {
        float f;
        jW jW2;
        long l;
        long l10;
        block91: {
            BlockPos blockPos;
            long l11;
            block90: {
                block89: {
                    boolean bl;
                    long l12;
                    long l13;
                    block85: {
                        EndCrystal endCrystal;
                        boolean bl2;
                        Object object;
                        block87: {
                            double d;
                            long l14;
                            block88: {
                                double d9;
                                block86: {
                                    Entity entity2;
                                    List<Entity> list;
                                    lF lF2;
                                    boolean bl3;
                                    long l15;
                                    long l16 = l15 = R ^ 0x28F61F644E3FL;
                                    l11 = l16 ^ 0x373280C9D34EL;
                                    long l17 = l16 ^ 0x1A501768CB30L;
                                    l13 = l16 ^ 0x12BAC91539DL;
                                    long l18 = l16 ^ 0x46CB27EA7B3FL;
                                    l14 = l16 ^ 0x4D05A911E09BL;
                                    l12 = l16 ^ 0x62F20253B541L;
                                    l10 = l16 ^ 0x6BC9D3F57724L;
                                    l = l16 ^ 0x6FEA983269A0L;
                                    int[] nArray = v__.b();
                                    try {
                                        Object[] objectArray = new Object[3];
                                        objectArray[2] = true;
                                        objectArray[1] = l13;
                                        objectArray[0] = (RotationMode)this.A.a();
                                        if (rotationEvent.b(objectArray)) {
                                            return;
                                        }
                                    }
                                    catch (MatchException matchException) {
                                        throw new RuntimeException(matchException);
                                    }
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l17;
                                    try {
                                        if (StringDecryptor.a("r", (Object)objectArray, (long)-2986755276988903970L, (long)l15) != false) {
                                            return;
                                        }
                                    }
                                    catch (MatchException matchException) {
                                        throw new RuntimeException(matchException);
                                    }
                                    try {
                                        Object[] objectArray2 = new Object[1];
                                        objectArray2[0] = l18;
                                        bl3 = this.a(objectArray2);
                                    }
                                    catch (MatchException matchException) {
                                        throw new RuntimeException(matchException);
                                    }
                                    if (!bl3) {
                                        return;
                                    }
                                    try {
                                        try {
                                            if (this.y.a() != ak_.Burrow) break block85;
                                        }
                                        catch (MatchException matchException) {
                                            throw new RuntimeException(matchException);
                                        }
                                        lF2 = this;
                                    }
                                    catch (MatchException matchException) {
                                        throw new RuntimeException(matchException);
                                    }
                                    try {
                                        if (!lF2.E.a().booleanValue()) {
                                            return;
                                        }
                                    }
                                    catch (MatchException matchException) {
                                        throw new RuntimeException(matchException);
                                    }
                                    BlockPos blockPos2 = BlockPos.containing(lF.l.player.getX(), lF.l.player.getY(), lF.l.player.getZ());
                                    List<Entity> list2 = lF.l.level.getEntities((Entity)null, new AABB(blockPos2), entity -> entity instanceof EndCrystal);
                                    try {
                                        list = list2;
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
                                        if (list.isEmpty()) break block86;
                                    }
                                    Entity entity3 = list2.get(0);
                                    try {
                                        entity2 = entity3;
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
                                        if (!(entity2 instanceof EndCrystal)) break block86;
                                    }
                                    this.O = object = (EndCrystal)entity3;
                                }
                                try {
                                    if (this.O == null) break block87;
                                }
                                catch (MatchException matchException) {
                                    throw new RuntimeException(matchException);
                                }
                                object = (IEndCrystalEntity)((Object)this.O);
                                try {
                                    d9 = System.currentTimeMillis() - object.getLastAttackTime();
                                }
                                catch (MatchException matchException) {
                                    try {
                                        throw new RuntimeException(matchException);
                                    }
                                    catch (MatchException matchException4) {
                                        try {
                                            throw new RuntimeException(matchException4);
                                        }
                                        catch (MatchException matchException5) {
                                            throw new RuntimeException(matchException5);
                                        }
                                    }
                                }
                                {
                                    if (!(d9 < Boze.a((Object[])new Object[0]).c.a)) break block88;
                                }
                                this.O = null;
                                break block87;
                            }
                            Object[] objectArray = new Object[3];
                            objectArray[2] = this.O.position();
                            objectArray[1] = l14;
                            objectArray[0] = lF.l.player;
                            double d10 = sL.c(objectArray);
                            try {
                                double d11 = d10 - (double)(lF.l.player.getHealth() + lF.l.player.getAbsorptionAmount());
                                d = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
                            }
                            catch (MatchException matchException) {
                                try {
                                    throw new RuntimeException(matchException);
                                }
                                catch (MatchException matchException6) {
                                    throw new RuntimeException(matchException6);
                                }
                            }
                            {
                                if (d < 0) break block87;
                            }
                            this.Q = true;
                            this.O = null;
                        }
                        try {
                            bl2 = this.B.a();
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        if (!bl2) return;
                        try {
                            endCrystal = this.O;
                        }
                        catch (MatchException matchException) {
                            try {
                                throw new RuntimeException(matchException);
                            }
                            catch (MatchException matchException7) {
                                throw new RuntimeException(matchException7);
                            }
                        }
                        {
                            if (endCrystal == null) return;
                        }
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l10;
                        objectArray[0] = this.O.position();
                        object = t6.a(objectArray);
                        rotationEvent.b(new Object[]{true});
                        rotationEvent.e = (float)object[0];
                        rotationEvent.f = (float)object[1];
                        return;
                    }
                    try {
                        Object[] objectArray = new Object[3];
                        objectArray[2] = (boolean)this.B.a();
                        objectArray[1] = l13;
                        objectArray[0] = (RotationMode)this.A.a();
                        if (rotationEvent.b(objectArray)) {
                            return;
                        }
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    blockPos = BlockPos.containing(lF.l.player.getX(), lF.l.player.getY(), lF.l.player.getZ());
                    try {
                        jY.a = true;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l12;
                        objectArray[0] = blockPos;
                        bl = jX.b(objectArray);
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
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
                                    try {
                                        throw new RuntimeException(matchException10);
                                    }
                                    catch (MatchException matchException11) {
                                        throw new RuntimeException(matchException11);
                                    }
                                }
                            }
                        }
                    }
                    {
                        if (!bl) break block89;
                        if (lF.l.player.onGround()) break block90;
                    }
                }
                jY.a = false;
                if (this.G.a() != false) return;
                Object[] objectArray = new Object[1];
                objectArray[0] = l11;
                this.m(objectArray);
                return;
            }
            jY.a = false;
            jW2 = jW.a(new Object[]{blockPos});
            try {
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l;
                    if (jW2.a(objectArray) != null) break block91;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException12) {
                    try {
                        throw new RuntimeException(matchException12);
                    }
                    catch (MatchException matchException13) {
                        throw new RuntimeException(matchException13);
                    }
                }
            }
            {
                if (this.G.a() != false) return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l11;
            this.m(objectArray);
            return;
        }
        this.P = jW2;
        if (this.B.a() == false) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l10;
        objectArray3[0] = jW2.a(objectArray).getLocation();
        float[] fArray = t6.a(objectArray3);
        try {
            rotationEvent.b(new Object[]{true});
            rotationEvent.e = fArray[0];
            rotationEvent.f = fArray[1];
            float f5 = ((ClientPlayerEntityAccessor)((Object)lF.l.player)).getLastPitchClient() - 0.0f;
            f = f5 == 0.0f ? 0 : (f5 < 0.0f ? -1 : 1);
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException14) {
                try {
                    throw new RuntimeException(matchException14);
                }
                catch (MatchException matchException15) {
                    throw new RuntimeException(matchException15);
                }
            }
        }
        {
            if (f >= 0) return;
            float f10 = rotationEvent.f - 0.0f;
            if ((f10 == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1)) <= 0) return;
        }
        rotationEvent.f = 0.0f;
        this.P = null;
    }

    @EventHandler(priority=150)
    public void a(gH gH2) {
        long l = R ^ 0x34BFC6EA209AL;
        long l10 = l ^ 0x6DCAFE17FA6AL;
        int[] nArray = v__.b();
        try {
            if (this.y.a() == ak_.Burrow) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = a__.Sequential;
            gH2.a(objectArray);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=200)
    public void b(RotationEvent rotationEvent) {
        boolean bl;
        long l;
        block121: {
            block120: {
                int n;
                boolean bl2;
                block119: {
                    float f;
                    float f5;
                    float f10;
                    Direction direction;
                    BlockPos blockPos;
                    long l10;
                    block118: {
                        boolean bl3;
                        int n10;
                        BlockPos blockPos2;
                        int n11;
                        block116: {
                            block117: {
                                block115: {
                                    EndCrystal endCrystal;
                                    block114: {
                                        block113: {
                                            block112: {
                                                lF lF2;
                                                boolean bl4;
                                                block111: {
                                                    BlockPos blockPos3;
                                                    block110: {
                                                        long l11;
                                                        long l12 = l11 = R ^ 0x7971485F2955L;
                                                        long l13 = l12 ^ 0x59FA342FA714L;
                                                        l = l12 ^ 0x66B5D7F2B424L;
                                                        long l14 = l12 ^ 0x4BD74053AC5AL;
                                                        long l15 = l12 ^ 0x50ACFBAA34F7L;
                                                        long l16 = l12 ^ 0x174C70D11C55L;
                                                        l10 = l12 ^ 0x2F9FB6671497L;
                                                        int[] nArray = v__.b();
                                                        try {
                                                            Object[] objectArray = new Object[3];
                                                            objectArray[2] = (boolean)this.B.a();
                                                            objectArray[1] = l15;
                                                            objectArray[0] = (RotationMode)this.A.a();
                                                            if (rotationEvent.b(objectArray)) {
                                                                return;
                                                            }
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw new RuntimeException(matchException);
                                                        }
                                                        try {
                                                            if (this.y.a() == ak_.Web) {
                                                                return;
                                                            }
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw new RuntimeException(matchException);
                                                        }
                                                        try {
                                                            Object[] objectArray = new Object[1];
                                                            objectArray[0] = l14;
                                                            if (StringDecryptor.a("r", (Object)objectArray, (long)-5627607956608062796L, (long)l11) != false) {
                                                                return;
                                                            }
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw new RuntimeException(matchException);
                                                        }
                                                        Object[] objectArray = new Object[1];
                                                        objectArray[0] = l16;
                                                        try {
                                                            if (!this.a(objectArray)) {
                                                                return;
                                                            }
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw new RuntimeException(matchException);
                                                        }
                                                        Object[] objectArray2 = new Object[1];
                                                        objectArray2[0] = l13;
                                                        n11 = this.a(objectArray2);
                                                        try {
                                                            try {
                                                                if (n11 != -1) break block110;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw new RuntimeException(matchException);
                                                            }
                                                            Object[] objectArray3 = new Object[1];
                                                            objectArray3[0] = l;
                                                            this.m(objectArray3);
                                                            return;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw new RuntimeException(matchException);
                                                        }
                                                    }
                                                    blockPos2 = BlockPos.containing(lF.l.player.getX(), lF.l.player.getY(), lF.l.player.getZ());
                                                    try {
                                                        blockPos3 = this.M;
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
                                                        if (blockPos3 != null) break block111;
                                                    }
                                                    this.M = blockPos2;
                                                    break block112;
                                                }
                                                try {
                                                    bl4 = this.M.equals(blockPos2);
                                                }
                                                catch (MatchException matchException) {
                                                    try {
                                                        throw new RuntimeException(matchException);
                                                    }
                                                    catch (MatchException matchException4) {
                                                        try {
                                                            throw new RuntimeException(matchException4);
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
                                                                            throw new RuntimeException(matchException9);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                {
                                                    if (bl4) break block112;
                                                    lF2 = this;
                                                }
                                                if (lF2.G.a().booleanValue() && !lF.l.player.onGround()) {
                                                    try {
                                                        if (!this.N) {
                                                            this.M = blockPos2;
                                                            return;
                                                        }
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw new RuntimeException(matchException);
                                                    }
                                                }
                                                Object[] objectArray = new Object[1];
                                                objectArray[0] = l;
                                                this.m(objectArray);
                                                return;
                                            }
                                            try {
                                                try {
                                                    if (!lF.l.level.getBlockState(blockPos2).canBeReplaced()) break block113;
                                                }
                                                catch (MatchException matchException) {
                                                    throw new RuntimeException(matchException);
                                                }
                                            }
                                            catch (MatchException matchException) {
                                                try {
                                                    throw new RuntimeException(matchException);
                                                }
                                                catch (MatchException matchException10) {
                                                    try {
                                                        throw new RuntimeException(matchException10);
                                                    }
                                                    catch (MatchException matchException11) {
                                                        try {
                                                            throw new RuntimeException(matchException11);
                                                        }
                                                        catch (MatchException matchException12) {
                                                            throw new RuntimeException(matchException12);
                                                        }
                                                    }
                                                }
                                            }
                                            {
                                                if (lF.l.player.onGround()) break block114;
                                            }
                                        }
                                        if (this.G.a().booleanValue()) {
                                            return;
                                        }
                                        Object[] objectArray = new Object[1];
                                        objectArray[0] = l;
                                        this.m(objectArray);
                                        return;
                                    }
                                    try {
                                        endCrystal = this.O;
                                    }
                                    catch (MatchException matchException) {
                                        try {
                                            throw new RuntimeException(matchException);
                                        }
                                        catch (MatchException matchException13) {
                                            throw new RuntimeException(matchException13);
                                        }
                                    }
                                    {
                                        if (endCrystal == null) break block115;
                                    }
                                    lF.l.player.connection.send(new ServerboundAttackPacket(this.O.getId()));
                                    lF.l.player.swing(InteractionHand.MAIN_HAND);
                                    IEndCrystalEntity iEndCrystalEntity = (IEndCrystalEntity)((Object)this.O);
                                    iEndCrystalEntity.setLastAttackTime(System.currentTimeMillis());
                                    this.O = null;
                                    return;
                                }
                                blockPos = blockPos2.below();
                                direction = Direction.UP;
                                try {
                                    try {
                                        if (!this.B.a().booleanValue()) break block116;
                                    }
                                    catch (MatchException matchException) {
                                        throw new RuntimeException(matchException);
                                    }
                                }
                                catch (MatchException matchException) {
                                    try {
                                        throw new RuntimeException(matchException);
                                    }
                                    catch (MatchException matchException14) {
                                        try {
                                            throw new RuntimeException(matchException14);
                                        }
                                        catch (MatchException matchException15) {
                                            throw new RuntimeException(matchException15);
                                        }
                                    }
                                }
                                {
                                    ClientPlayerEntityAccessor clientPlayerEntityAccessor = (ClientPlayerEntityAccessor)((Object)lF.l.player);
                                    if (!(clientPlayerEntityAccessor.getLastPitchClient() < 0.0f)) break block117;
                                }
                                lF.l.player.connection.send(new ServerboundMovePlayerPacket.Rot(lF.l.player.getYRot(), 0.0f, true, lF.l.player.horizontalCollision));
                            }
                            lF.l.player.connection.send(new ServerboundMovePlayerPacket.PosRot(lF.l.player.getX(), lF.l.player.getY(), lF.l.player.getZ(), lF.l.player.getYRot(), 90.0f, true, lF.l.player.horizontalCollision));
                            ((ClientPlayerEntityAccessor)((Object)lF.l.player)).setLastYClient(lF.l.player.getY() + 1.16);
                            ((ClientPlayerEntityAccessor)((Object)lF.l.player)).setLastPitchClient(90.0f);
                        }
                        lF.l.player.connection.send(new ServerboundMovePlayerPacket.Pos(lF.l.player.getX(), lF.l.player.getY() + 0.42, lF.l.player.getZ(), false, lF.l.player.horizontalCollision));
                        lF.l.player.connection.send(new ServerboundMovePlayerPacket.Pos(lF.l.player.getX(), lF.l.player.getY() + 0.75, lF.l.player.getZ(), false, lF.l.player.horizontalCollision));
                        lF.l.player.connection.send(new ServerboundMovePlayerPacket.Pos(lF.l.player.getX(), lF.l.player.getY() + 1.01, lF.l.player.getZ(), false, lF.l.player.horizontalCollision));
                        lF.l.player.connection.send(new ServerboundMovePlayerPacket.Pos(lF.l.player.getX(), lF.l.player.getY() + 1.16, lF.l.player.getZ(), false, lF.l.player.horizontalCollision));
                        f10 = (float)(0.5 + (double)blockPos2.getX());
                        f5 = (float)((double)blockPos2.getY());
                        f = (float)(0.5 + (double)blockPos2.getZ());
                        try {
                            n10 = lF.l.player.getInventory().getSelectedSlot();
                        }
                        catch (MatchException matchException) {
                            try {
                                throw new RuntimeException(matchException);
                            }
                            catch (MatchException matchException16) {
                                throw new RuntimeException(matchException16);
                            }
                        }
                        {
                            bl2 = n10 != n11;
                        }
                        n = lF.l.player.getInventory().getSelectedSlot();
                        try {
                            bl3 = bl2;
                        }
                        catch (MatchException matchException) {
                            try {
                                throw new RuntimeException(matchException);
                            }
                            catch (MatchException matchException17) {
                                throw new RuntimeException(matchException17);
                            }
                        }
                        {
                            if (!bl3) break block118;
                        }
                        lF.l.player.getInventory().setSelectedSlot(n11);
                        ((ClientPlayerInteractionManagerAccessor)((Object)lF.l.gameMode)).callEnsureHasSentCarriedItem();
                    }
                    Object[] objectArray = new Object[3];
                    objectArray[2] = new BlockHitResult(new Vec3(f10, f5, f), direction, blockPos, false);
                    objectArray[1] = InteractionHand.MAIN_HAND;
                    objectArray[0] = l10;
                    uf_.a(objectArray);
                    try {
                        try {
                            if (!this.C.a().booleanValue()) break block119;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        lF.l.player.swing(InteractionHand.MAIN_HAND);
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                }
                this.N = true;
                try {
                    try {
                        if (!bl2) break block120;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    lF.l.player.getInventory().setSelectedSlot(n);
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            try {
                try {
                    if (!this.H.a().booleanValue()) break block121;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                lF.l.player.connection.send(new ServerboundMovePlayerPacket.Pos(lF.l.player.getX(), lF.l.player.getY() + this.I.a(new Object[0]), lF.l.player.getZ(), false, lF.l.player.horizontalCollision));
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                this.m(objectArray);
                return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        try {
            bl = lF.l.level.noCollision(lF.l.player.getBoundingBox().move(0.0, 2.34, 0.0));
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        if (bl) {
            lF.l.player.connection.send(new ServerboundMovePlayerPacket.Pos(lF.l.player.getX(), lF.l.player.getY() + 2.34, lF.l.player.getZ(), false, lF.l.player.horizontalCollision));
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            this.m(objectArray);
            return;
        }
        double d = 9.0;
        while (true) {
            block122: {
                Minecraft minecraft;
                if (!(d < 16.0)) {
                    lF.l.player.connection.send(new ServerboundMovePlayerPacket.Pos(lF.l.player.getX(), lF.l.player.getY() + 2.34, lF.l.player.getZ(), false, lF.l.player.horizontalCollision));
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l;
                    this.m(objectArray);
                    return;
                }
                try {
                    try {
                        minecraft = lF.l;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException18) {
                        throw new RuntimeException(matchException18);
                    }
                }
                {
                    if (!minecraft.level.noCollision(lF.l.player.getBoundingBox().move(0.0, -d, 0.0))) break block122;
                }
                lF.l.player.connection.send(new ServerboundMovePlayerPacket.Pos(lF.l.player.getX(), lF.l.player.getY() - d, lF.l.player.getZ(), false, lF.l.player.horizontalCollision));
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                this.m(objectArray);
                return;
            }
            d += 1.0;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int a(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object[] v12 = new Object[0];
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v19 = null;
        Object v2 = null;
        Object[] v20 = new Object[0];
        Object v3 = null;
        Object[] v6 = new Object[0];
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_8 = null;
        Object var10_9 = null;
        Object var11_10 = null;
        Object var12_11 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_6 = null;
        Object var7_4 = null;
        Object var8_5 = null;
        Object var9_7 = null;
        block61: {
            block62: {
                block60: {
                    block59: {
                        block56: {
                            block57: {
                                block55: {
                                    block58: {
                                        var2_2 = (Long)var1_1[0];
                                        var4_3 = (var2_2 = lF.R ^ var2_2) ^ 91514058783421L;
                                        var7_4 /* !! */  = -1;
                                        var8_5 = lF.l.player.getMainHandItem();
                                        var6_6 = StringDecryptor.a("r", (long)-8417894199406321283L, (long)var2_2);
                                        v0 = var8_5;
                                        if (var6_6 != null) break block57;
                                        try {
                                            if (v0 == ItemStack.EMPTY) break block55;
                                        }
                                        catch (MatchException v1) {
                                            throw v1;
                                        }
                                        catch (MatchException v2) {
                                            throw v2;
                                        }
                                        v3 = var8_5;
                                        if (!(v3.getItem() instanceof BlockItem)) break block55;
                                        var9_7 = ((BlockItem)var8_5.getItem()).getBlock();
                                        v6 = new Object[2];
                                        v6[1] = var9_7;
                                        v6[0] = var4_3;
                                        v7 /* !! */  = StringDecryptor.a("\u00fd", (Object)this, (Object)v6, (long)-8480153570050843040L, (long)var2_2);
                                        if (var2_2 < 0L) break block58;
                                        if (v7 /* !! */  == false) break block55;
                                        v7 /* !! */  = (CallSite)lF.l.player.getInventory().getSelectedSlot();
                                    }
                                    var7_4 /* !! */  = (int)v7 /* !! */ ;
                                }
                                v0 = lF.l.player.getOffhandItem();
                            }
                            var9_7 = v0;
                            v8 = var9_7;
                            if (var2_2 > 0L && var6_6 == null) {
                                try {
                                    if (v8 == ItemStack.EMPTY) break block56;
                                }
                                catch (MatchException v9) {
                                    throw v9;
                                }
                                catch (MatchException v10) {
                                    throw v10;
                                }
                                v8 = var9_7;
                            }
                            v11 /* !! */  = v8.getItem() instanceof BlockItem;
                            if (var6_6 != null) break block59;
                            if (v11 /* !! */  == 0) break block56;
                            var10_8 = ((BlockItem)var9_7.getItem()).getBlock();
                            v12 = new Object[2];
                            v12[1] = var10_8;
                            v12[0] = var4_3;
                            v11 /* !! */  = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)v12, (long)-8480153570050843040L, (long)var2_2);
                            v13 = var6_6;
                            if (var2_2 < 0L) break block60;
                            if (v13 != null) break block59;
                            if (v11 /* !! */  != 0) {
                                var7_4 /* !! */  = 0;
                            }
                        }
                        v11 /* !! */  = var7_4 /* !! */ ;
                    }
                    v13 = var6_6;
                }
                if (v13 != null) break block61;
                if (v11 /* !! */  != -1) break block62;
                var10_9 = 0;
                while (var10_9 < 0) {
                    block64: {
                        block63: {
                            var11_10 = lF.l.player.getInventory().getItem(var10_9);
                            if (var6_6 != null) break block63;
                            try {
                                if (var11_10 != ItemStack.EMPTY) {
                                }
                                // pseudo: GOTO lbl_1000
                            }
                            catch (MatchException v14) {
                                throw v14;
                            }
                            catch (MatchException v15) {
                                throw v15;
                            }
                            v16 = var11_10.getItem();
                            if (v16 instanceof BlockItem) {
                            }
                            // pseudo: GOTO lbl_1000
                            var12_11 = ((BlockItem)var11_10.getItem()).getBlock();
                            v19 = var6_6;
                            if (var2_2 <= 0L) break block64;
                            if (v19 == null) {
                                v20 = new Object[2];
                                v20[1] = var12_11;
                                v20[0] = var4_3;
                                // pseudo: if (StringDecryptor.a("\u00fd", (Object)this, (Object)v20, (long)-8480153570050843040L, (long)var2_2) == false) goto lbl_1000
                                // 1 sources

                                {
                                    var7_4 /* !! */  = var10_9;
                                    if (var2_2 >= 0L) {
                                        break;
                                    } else {
                                        // pseudo: GOTO lbl108
                                    }
lbl108:
                                    // 2 sources

                                    // pseudo: GOTO lbl111
                            break block63;
                            // 3 sources

                            {
                                ++var10_9;
                            }
                        }
                        v19 = var6_6;
                    }
                    if (v19 == null) continue;
                }
            }
            v11 /* !! */  = var7_4 /* !! */ ;
        }
        return v11 /* !! */ ;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    }
    }
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        Block block;
        Block block2;
        block39: {
            CallSite callSite;
            Block block3;
            block38: {
                long l = (Long)objectArray[0];
                block3 = (Block)objectArray[1];
                l = R ^ l;
                CallSite callSite2 = StringDecryptor.a("r", (long)3280014888838432724L, (long)l);
                lF lF2 = this;
                if (callSite2 == null) {
                    block37: {
                        try {
                            if (lF2.y.a() != ak_.Web) break block37;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (block3 != Blocks.COBWEB) return false;
                        return true;
                    }
                    lF2 = this;
                }
                if (lF2.D.a().booleanValue()) {
                    try {
                        if (block3 != Blocks.ENDER_CHEST) return false;
                        return true;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                }
                block2 = block3;
                block = Blocks.OBSIDIAN;
                callSite = callSite2;
                if (l > 0L) {
                    if (callSite == null) {
                        try {
                            if (block2 == block) return true;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        block2 = block3;
                        block = Blocks.CRYING_OBSIDIAN;
                    }
                    callSite = callSite2;
                }
                if (l <= 0L) break block38;
                if (callSite == null) {
                    try {
                        if (block2 == block) return true;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    block2 = block3;
                    block = Blocks.NETHERITE_BLOCK;
                }
                if (l < 0L) break block39;
                callSite = callSite2;
            }
            if (callSite == null) {
                try {
                    if (block2 == block) return true;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                block2 = block3;
                block = Blocks.ENDER_CHEST;
            }
        }
        if (block2 == block) return true;
        return false;
    }

    static {
        R = 7429527084052L;
        U = new HashMap(13);
        x = new lF();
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

