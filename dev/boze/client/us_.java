/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.ny_;
import dev.boze.client.ut_;
import dev.boze.client.wD;
import dev.boze.client.we_;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CactusBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.SignBlock;
import net.minecraft.world.level.block.SlimeBlock;
import net.minecraft.world.level.block.SoulSandBlock;
import net.minecraft.world.level.block.TripWireBlock;
import net.minecraft.world.level.block.VineBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.WebBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.LavaFluid;
import net.minecraft.world.level.material.WaterFluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class us_
implements MinecraftAccess {
    private static final EntityDimensions a;
    private final wD b;
    public wD c;
    public final BlockPos d;
    private Vec3 e;
    private Vec3 f;
    private double g;
    private boolean h;
    private final we_ i;
    private final HashMap j;
    public final HashMap k;
    private final ut_ m;
    public int n;
    public int o;
    private int p;
    public boolean q;
    public boolean r;
    private final ArrayList s;
    private static final long t;
    private static final Map w;

    public us_(BlockPos blockPos, long l, we_ we_2, byte by) {
        block6: {
            us_ us_2;
            block7: {
                long l10 = (l << 8 | (long)by << 56 >>> 56) ^ t;
                CallSite callSite = StringDecryptor.a("r", (long)1107859627955761256L, (long)l10);
                this.j = new HashMap();
                this.k = new HashMap();
                this.m = new ut_();
                CallSite callSite2 = callSite;
                this.n = 8192;
                this.o = 20;
                us_2 = this;
                if (callSite2 == null) break block6;
                us_2.s = new ArrayList();
                if (!us_.l.player.onGround()) break block7;
                this.b = new wD(BlockPos.containing(us_.l.player.getX(), us_.l.player.getY() + 0.5, us_.l.player.getZ()));
            }
            us_2 = this;
        }
        us_2.b = new wD(BlockPos.containing(us_.l.player.getX(), us_.l.player.getY(), us_.l.player.getZ()));
        this.d = blockPos;
        this.i = we_2;
        this.j.put(new wD(this.b), Float.valueOf(0.0f));
        Object[] objectArray = new Object[2];
        objectArray[1] = Float.valueOf(this.b(new Object[]{this.b}));
        objectArray[0] = this.b;
        this.m.b(objectArray);
    }

    public us_(BlockPos blockPos, BlockPos blockPos2, we_ we_2, long l) {
        l = t ^ l;
        this.j = new HashMap();
        this.k = new HashMap();
        CallSite callSite = StringDecryptor.a("r", (long)5507816628822668120L, (long)l);
        this.m = new ut_();
        this.n = 8192;
        this.o = 20;
        this.s = new ArrayList();
        this.b = new wD(blockPos);
        this.d = blockPos2;
        this.i = we_2;
        this.j.put(new wD(this.b), Float.valueOf(0.0f));
        Object[] objectArray = new Object[2];
        objectArray[1] = Float.valueOf(this.b(new Object[]{this.b}));
        objectArray[0] = this.b;
        this.m.b(objectArray);
        CallSite callSite2 = callSite;
        if (StringDecryptor.a("r", (long)5492955845771771534L, (long)l) == false) {
            StringDecryptor.a("r", (Object)new String[5], (long)5697804546626723940L, (long)l);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        int n;
        long l = (Long)objectArray[0];
        long l10 = l = t ^ l;
        long l11 = l10 ^ 0x80AC59D8FD8L;
        long l12 = l10 ^ 0x741C59F003CEL;
        long l13 = l10 ^ 0x54BDD8D90CECL;
        CallSite callSite = StringDecryptor.a("r", (long)-6132231586568137262L, (long)l);
        if (this.q) {
            return;
        }
        block22: for (n = 0; n < this.n; ++n) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l11;
            if (this.p(objectArray2)) break;
            this.c = this.m.a(new Object[0]);
            us_ us_2 = this;
            try {
                if (us_2.o(new Object[0])) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = this.c;
            objectArray3[0] = l12;
            Iterator iterator = this.a(objectArray3).iterator();
            while (true) {
                if (!iterator.hasNext()) continue block22;
                wD wD2 = (wD)iterator.next();
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = wD2;
                objectArray4[1] = l13;
                objectArray4[0] = this.c;
                float f = ((Float)this.j.get(this.c)).floatValue() + this.a(objectArray4);
                if (this.j.containsKey(wD2)) {
                    float f5 = ((Float)this.j.get(wD2)).floatValue() - f;
                    float f10 = f5 == 0.0f ? 0 : (f5 < 0.0f ? -1 : 1);
                    try {
                        if (f10 <= 0) {
                            continue;
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                }
                this.j.put(wD2, Float.valueOf(f));
                this.k.put(wD2, this.c);
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = Float.valueOf(f + this.b(new Object[]{wD2}));
                objectArray5[0] = wD2;
                this.m.b(objectArray5);
            }
        }
        this.p += n;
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
    private boolean b(Object[] objectArray) {
        BlockPos blockPos;
        block31: {
            long l = (Long)objectArray[0];
            blockPos = (BlockPos)objectArray[1];
            l = t ^ l;
            Block block = us_.l.level.getBlockState(blockPos).getBlock();
            CallSite callSite = StringDecryptor.a("r", (long)-5519003123695285153L, (long)l);
            boolean bl = block instanceof LiquidBlock;
            if (callSite == null) return bl;
            try {
                if (bl) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            boolean bl2 = block instanceof LadderBlock;
            if (bl2) return true;
            boolean bl3 = block instanceof VineBlock;
            if (bl3) return true;
            Block block2 = block;
            if (!(block2 instanceof WebBlock)) break block31;
            return true;
        }
        Block block = us_.l.level.getBlockState(blockPos.above()).getBlock();
        try {
            if (block instanceof LiquidBlock) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        boolean bl = block instanceof WebBlock;
        if (bl) return true;
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        long l;
        BlockPos blockPos;
        block52: {
            long l10 = (Long)objectArray[0];
            blockPos = (BlockPos)objectArray[1];
            l = (l10 = t ^ l10) ^ 0x3DE0EEFF0C0DL;
            Block block = us_.l.level.getBlockState(blockPos).getBlock();
            CallSite callSite = StringDecryptor.a("r", (long)5886627973642579590L, (long)l10);
            boolean bl = block instanceof LadderBlock;
            if (callSite != null) {
                try {
                    if (bl) break block52;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = block instanceof VineBlock;
            }
            if (callSite == null) return bl;
            if (!bl) {
                return false;
            }
        }
        BlockPos blockPos2 = blockPos.above();
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = blockPos.north();
        try {
            if (this.a(objectArray2)) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = blockPos.east();
        boolean bl = this.a(objectArray3);
        if (bl) return true;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l;
        objectArray4[0] = blockPos.south();
        boolean bl2 = this.a(objectArray4);
        if (bl2) return true;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l;
        objectArray5[0] = blockPos.west();
        boolean bl3 = this.a(objectArray5);
        if (bl3) return true;
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l;
        objectArray6[0] = blockPos2.north();
        boolean bl4 = this.a(objectArray6);
        if (bl4) return true;
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = l;
        objectArray7[0] = blockPos2.east();
        boolean bl5 = this.a(objectArray7);
        if (bl5) return true;
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = l;
        objectArray8[0] = blockPos2.south();
        boolean bl6 = this.a(objectArray8);
        if (bl6) return true;
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = l;
        objectArray9[0] = blockPos2.west();
        boolean bl7 = this.a(objectArray9);
        if (bl7) return true;
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        BlockPos blockPos2 = (BlockPos)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = l = t ^ l;
        long l11 = l10 ^ 0x7152707CA2E4L;
        long l12 = l10 ^ 0x6870C607FE03L;
        long l13 = l10 ^ 0x188C60531786L;
        CallSite callSite = StringDecryptor.a("r", (long)3051676411969181038L, (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l12;
        objectArray2[0] = blockPos2;
        boolean bl = this.f(objectArray2);
        if (callSite == null) return bl;
        try {
            if (!bl) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        boolean bl2 = this.i.bZ();
        if (bl2) return true;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = blockPos2.below();
        objectArray3[0] = l13;
        boolean bl3 = this.j(objectArray3);
        if (bl3) return true;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l11;
        objectArray4[0] = blockPos2.below();
        boolean bl4 = this.l(objectArray4);
        if (!bl4) return false;
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean e(Object[] objectArray) {
        long l;
        long l10;
        Direction direction;
        Direction direction2;
        BlockPos blockPos;
        block16: {
            blockPos = (BlockPos)objectArray[0];
            long l11 = (Long)objectArray[1];
            direction2 = (Direction)objectArray[2];
            direction = (Direction)objectArray[3];
            long l12 = l11 = t ^ l11;
            l10 = l12 ^ 0x3CBED112696L;
            l = l12 ^ 0x28A3EDE5AE9DL;
            CallSite callSite = StringDecryptor.a("r", (long)-5835076880506023886L, (long)l11);
            boolean bl = this.i.b2();
            if (callSite != null) {
                try {
                    if (!bl) break block16;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = ny_.x.T.a();
            }
            if (callSite == null) return bl;
            if (!bl) {
                return false;
            }
        }
        BlockPos blockPos2 = blockPos.relative(direction2);
        BlockPos blockPos3 = blockPos.relative(direction);
        BlockPos blockPos4 = blockPos2.relative(direction);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = blockPos2;
        try {
            if (!this.g(objectArray2)) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l10;
        objectArray3[0] = blockPos3;
        if (!this.g(objectArray3)) return false;
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = l;
        objectArray4[1] = blockPos4;
        objectArray4[0] = blockPos;
        if (!this.d(objectArray4)) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean f(Object[] objectArray) {
        long l;
        BlockPos blockPos;
        block8: {
            long l10;
            block7: {
                blockPos = (BlockPos)objectArray[0];
                long l11 = (Long)objectArray[1];
                long l12 = l11 = t ^ l11;
                l = l12 ^ 0x17B78D95D87FL;
                long l13 = l12 ^ 0x7F783DA09725L;
                l10 = l12 ^ 0x47A65735C244L;
                CallSite callSite = StringDecryptor.a("r", (long)-28177540703436628L, (long)l11);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = true;
                objectArray2[1] = blockPos;
                objectArray2[0] = l13;
                boolean bl = this.h(objectArray2);
                if (callSite == null) return bl;
                if (bl) break block7;
                return false;
            }
            BlockPos blockPos2 = blockPos.above();
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = blockPos2;
            objectArray3[0] = l10;
            boolean bl = this.j(objectArray3);
            if (bl) break block8;
            return false;
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = blockPos.below();
        objectArray4[0] = l;
        return this.k(objectArray4);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean g(Object[] objectArray) {
        long l;
        BlockPos blockPos;
        block12: {
            long l10;
            block11: {
                blockPos = (BlockPos)objectArray[0];
                long l11 = (Long)objectArray[1];
                long l12 = l11 = t ^ l11;
                l = l12 ^ 0x63F5BA0785B6L;
                long l13 = l12 ^ 0xB3A0A32CAECL;
                l10 = l12 ^ 0x33E460A79F8DL;
                CallSite callSite = StringDecryptor.a("r", (long)-6750173534361215643L, (long)l11);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = true;
                objectArray2[1] = blockPos;
                objectArray2[0] = l13;
                boolean bl = this.h(objectArray2);
                if (callSite == null) return bl;
                if (bl) break block11;
                return false;
            }
            BlockPos blockPos2 = blockPos.above();
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = blockPos2;
            objectArray3[0] = l10;
            boolean bl = this.j(objectArray3);
            if (bl) break block12;
            return false;
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = blockPos.below();
        objectArray4[0] = l;
        if (this.k(objectArray4)) return true;
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean h(Object[] objectArray) {
        BlockPos blockPos;
        BlockPos blockPos2;
        long l;
        block31: {
            Object object;
            double d;
            BlockPos blockPos3;
            block30: {
                block29: {
                    boolean bl;
                    long l10;
                    block28: {
                        long l11 = (Long)objectArray[0];
                        blockPos3 = (BlockPos)objectArray[1];
                        boolean bl2 = (Boolean)objectArray[2];
                        long l12 = l11 = t ^ l11;
                        l = l12 ^ 0x5EC40A5E4859L;
                        l10 = l12 ^ 0xF849BF47EA0L;
                        CallSite callSite = StringDecryptor.a("r", (long)4863795856043408456L, (long)l11);
                        bl = this.i.b2();
                        if (callSite == null) return bl;
                        try {
                            if (!bl) break block28;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (bl2) break block29;
                    }
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = blockPos3;
                    objectArray2[0] = l10;
                    bl = this.j(objectArray2);
                    return bl;
                }
                d = blockPos3.getY();
                Entity entity2 = us_.l.player.getVehicle();
                try {
                    if (entity2 instanceof Boat) {
                    }
                    break block30;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = (Boat)entity2;
                d = ((Entity)object).getY();
            }
            object = a.makeBoundingBox((double)blockPos3.getX() + 0.5, blockPos3.getY(), (double)blockPos3.getZ() + 0.5);
            object = ((AABB)object).inflate(ny_.x.X.a(new Object[0]), 0.0, ny_.x.X.a(new Object[0]));
            try {
                if (!us_.l.level.getEntities(us_.l.player, (AABB)object, entity -> {
                    boolean bl;
                    String[] stringArray;
                    block7: {
                        long l = t ^ 0xF8420051BCAL;
                        stringArray = we_.b();
                        try {
                            bl = entity instanceof Boat;
                            if (stringArray == null) break block7;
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
                            if (bl) return false;
                        }
                        bl = entity instanceof EndCrystal;
                    }
                    try {
                        if (stringArray == null) return bl;
                        if (bl) return false;
                        return true;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                }).isEmpty()) {
                    return false;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            double d9 = (double)blockPos3.getY() + ((AABB)object).getYsize();
            int n = (int)Math.floor(d);
            int n10 = (int)Math.ceil(d9);
            blockPos2 = new BlockPos(blockPos3.getX(), n, blockPos3.getZ());
            blockPos = new BlockPos(blockPos3.getX(), n10, blockPos3.getZ());
            try {
                if (!blockPos2.equals(blockPos)) break block31;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l;
            objectArray3[0] = blockPos2;
            return this.i(objectArray3);
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l;
        objectArray4[0] = blockPos2;
        if (!this.i(objectArray4)) return false;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l;
        objectArray5[0] = blockPos;
        if (!this.i(objectArray5)) return false;
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean i(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = t ^ l) ^ 0x661A60CB1D38L;
        CallSite callSite = StringDecryptor.a("r", (long)2371080406582992848L, (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = blockPos;
        objectArray2[0] = l10;
        boolean bl = this.j(objectArray2);
        if (callSite != null) {
            try {
                if (!bl) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = blockPos.north();
            objectArray3[0] = l10;
            bl = this.j(objectArray3);
        }
        if (callSite != null) {
            try {
                if (!bl) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = blockPos.east();
            objectArray4[0] = l10;
            bl = this.j(objectArray4);
        }
        if (callSite != null) {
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
            objectArray5[1] = blockPos.south();
            objectArray5[0] = l10;
            bl = this.j(objectArray5);
        }
        if (callSite != null) {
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
            objectArray6[1] = blockPos.west();
            objectArray6[0] = l10;
            bl = this.j(objectArray6);
        }
        if (callSite != null) {
            try {
                if (!bl) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = blockPos.north().east();
            objectArray7[0] = l10;
            bl = this.j(objectArray7);
        }
        if (callSite != null) {
            try {
                if (!bl) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray8 = new Object[2];
            objectArray8[1] = blockPos.south().east();
            objectArray8[0] = l10;
            bl = this.j(objectArray8);
        }
        if (callSite != null) {
            try {
                if (!bl) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray9 = new Object[2];
            objectArray9[1] = blockPos.south().west();
            objectArray9[0] = l10;
            bl = this.j(objectArray9);
        }
        if (callSite != null) {
            try {
                if (!bl) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray10 = new Object[2];
            objectArray10[1] = blockPos.north().west();
            objectArray10[0] = l10;
            bl = this.j(objectArray10);
        }
        if (callSite == null) return bl;
        if (!bl) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean j(Object[] objectArray) {
        Block block;
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        l = t ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)1593874396599986473L, (long)l);
        ClientLevel clientLevel = us_.l.level;
        BlockPos blockPos2 = blockPos;
        if (callSite != null) {
            try {
                if (!clientLevel.hasChunkAt(blockPos2)) {
                    return false;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            clientLevel = us_.l.level;
            blockPos2 = blockPos;
        }
        BlockState blockState = clientLevel.getBlockState(blockPos2);
        Block block2 = blockState.getBlock();
        boolean bl = blockState.blocksMotion();
        if (callSite != null) {
            block39: {
                try {
                    if (!bl) break block39;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                boolean bl2 = block2 instanceof SignBlock;
                if (!bl2) {
                    return false;
                }
            }
            bl = block2 instanceof TripWireBlock;
        }
        if (callSite == null) return bl;
        try {
            if (bl) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        boolean bl3 = block2 instanceof PressurePlateBlock;
        if (bl3) {
            return false;
        }
        if (this.n(new Object[0])) return true;
        try {
            block = block2;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (block == Blocks.LAVA) return false;
        if (block2 instanceof BaseFireBlock) return false;
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        l = t ^ l;
        Block block = us_.l.level.getBlockState(blockPos).getBlock();
        CallSite callSite = StringDecryptor.a("r", (long)875321483684918034L, (long)l);
        boolean bl = block instanceof FenceBlock;
        if (callSite != null) {
            try {
                if (bl) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = block instanceof WallBlock;
        }
        if (callSite != null) {
            try {
                if (bl) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = block instanceof FenceGateBlock;
        }
        if (callSite == null) return bl;
        if (bl) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean l(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = t ^ l) ^ 0x409B5AE9FEC0L;
        CallSite callSite = StringDecryptor.a("r", (long)-6666174554676585397L, (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = blockPos;
        boolean bl = this.a(objectArray2);
        if (callSite == null) return bl;
        if (!bl) {
            return false;
        }
        BlockState blockState = us_.l.level.getBlockState(blockPos);
        Fluid fluid = blockState.getFluidState().getType();
        try {
            if (blockState.getBlock() instanceof CactusBlock) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        boolean bl2 = fluid instanceof LavaFluid;
        if (!bl2) return true;
        boolean bl3 = this.n(new Object[0]);
        if (bl3) return true;
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean m(Object[] objectArray) {
        BlockPos blockPos;
        long l;
        wD wD2;
        block53: {
            wD2 = (wD)objectArray[0];
            long l10 = (Long)objectArray[1];
            long l11 = l10 = t ^ l10;
            l = l11 ^ 0x3E8F75147380L;
            long l12 = l11 ^ 0x5751653BC6E2L;
            blockPos = wD2.below(2);
            CallSite callSite = StringDecryptor.a("r", (long)-342849328190831606L, (long)l10);
            try {
                if (!this.i.b1()) break block53;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = blockPos;
            objectArray2[0] = l12;
            boolean bl = this.j(objectArray2);
            if (bl) {
                return true;
            }
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = blockPos;
        if (!this.l(objectArray3)) {
            return false;
        }
        if (this.i.b1()) {
            return true;
        }
        if (us_.l.level.getBlockState(blockPos).getBlock() instanceof SlimeBlock) {
            return true;
        }
        BlockPos blockPos2 = wD2;
        int n = 0;
        while (n <= 3) {
            try {
                if (blockPos2 == null) {
                    return true;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (!wD2.above(n).equals(blockPos2)) {
                return true;
            }
            BlockState blockState = us_.l.level.getBlockState(blockPos2);
            Block block = blockState.getBlock();
            try {
                if (blockState.getFluidState().getType() instanceof WaterFluid) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            boolean bl = block instanceof LadderBlock;
            if (bl) return true;
            boolean bl2 = block instanceof VineBlock;
            if (bl2) return true;
            Block block2 = block;
            if (block2 instanceof WebBlock) {
                return true;
            }
            blockPos2 = (BlockPos)this.k.get(blockPos2);
            ++n;
        }
        return false;
    }

    private boolean n(Object[] objectArray) {
        return us_.l.player.hasEffect(MobEffects.FIRE_RESISTANCE);
    }

    public boolean o(Object[] objectArray) {
        this.q = this.d.equals(this.c);
        return this.q;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean p(Object[] objectArray) {
        boolean bl;
        block14: {
            long l = (Long)objectArray[0];
            l = t ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)1079967313040617931L, (long)l);
            bl = this.m.a(new Object[0]);
            if (callSite != null) {
                block13: {
                    block12: {
                        try {
                            if (bl) break block12;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        int n = this.p;
                        if (n < this.n * this.o) break block13;
                    }
                    bl = true;
                    break block14;
                }
                bl = false;
            }
        }
        this.r = bl;
        return bl;
    }

    public boolean q(Object[] objectArray) {
        return this.q;
    }

    public boolean r(Object[] objectArray) {
        return this.r;
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    static {
        t = 60863736261569L;
        w = new HashMap(13);
        a = EntityDimensions.fixed(1.375f, 0.5625f);
    }
}

