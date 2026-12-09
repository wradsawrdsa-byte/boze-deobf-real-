/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.internal.interfaces.IWorld;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.ModuleRegistry;
import dev.boze.client.StringDecryptor;
import dev.boze.client.j__;
import dev.boze.client.r1;
import dev.boze.client.u9;
import dev.boze.client.vc_;
import dev.boze.client.vd_;
import dev.boze.client.ve_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class jQ
implements IWorld,
MinecraftAccess {
    private static final long a = 86009304302230L;
    private static final Map d = new HashMap(13);

    @Override
    public boolean isHole(BlockPos blockPos, boolean bl) {
        boolean bl2;
        long l = a ^ 0x13519457A5L;
        long l10 = l ^ 0x24424735B638L;
        try {
            Object[] objectArray = new Object[4];
            objectArray[3] = null;
            objectArray[2] = bl;
            objectArray[1] = l10;
            objectArray[0] = blockPos;
            bl2 = this.a(objectArray) != j__.NONE;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl2;
    }

    @Override
    public boolean isSafeHole(BlockPos blockPos, boolean bl) {
        long l;
        long l10 = l = a ^ 0x641A8F393D31L;
        long l11 = l10 ^ 0x7D3F9C0D4AF6L;
        long l12 = l10 ^ 0x404B9998DCACL;
        Object[] objectArray = new Object[4];
        objectArray[3] = null;
        objectArray[2] = bl;
        objectArray[1] = l12;
        objectArray[0] = blockPos;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        return this.a(objectArray).a(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean isUnsafeHole(BlockPos blockPos, boolean bl) {
        j__ j__2;
        String[] stringArray;
        long l;
        block7: {
            long l10;
            long l11 = l10 = a ^ 0x1A1854D2DD55L;
            l = l11 ^ 0x33D47E6AA92L;
            long l12 = l11 ^ 0x3E4942733CC8L;
            Object[] objectArray = new Object[4];
            objectArray[3] = null;
            objectArray[2] = bl;
            objectArray[1] = l12;
            objectArray[0] = blockPos;
            j__ j__3 = this.a(objectArray);
            stringArray = ModuleRegistry.b();
            try {
                j__2 = j__3;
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
                if (j__2 == j__.NONE) return false;
            }
            j__2 = j__3;
        }
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            boolean bl2 = j__2.a(objectArray);
            if (stringArray == null) return bl2;
            if (bl2) return false;
            return true;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Override
    public BlockPos findDoubleHole(BlockPos blockPos) {
        BlockPos blockPos2;
        long l;
        long l10 = l = a ^ 0x169B31A05906L;
        long l11 = l10 ^ 0x32CA2701B89BL;
        long l12 = l10 ^ 0xB90FE84C1ADL;
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        Object[] objectArray = new Object[4];
        objectArray[3] = mutableBlockPos;
        objectArray[2] = true;
        objectArray[1] = l11;
        objectArray[0] = blockPos;
        j__ j__2 = this.a(objectArray);
        try {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l12;
            blockPos2 = j__2.b(objectArray2) ? mutableBlockPos.immutable() : null;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return blockPos2;
    }

    @Override
    public BlockPos findSafeDoubleHole(BlockPos blockPos) {
        BlockPos blockPos2;
        long l = a ^ 0x20846ABE2604L;
        long l10 = l ^ 0x4D57C1FC799L;
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        Object[] objectArray = new Object[4];
        objectArray[3] = mutableBlockPos;
        objectArray[2] = true;
        objectArray[1] = l10;
        objectArray[0] = blockPos;
        j__ j__2 = this.a(objectArray);
        try {
            blockPos2 = j__2 == j__.DOUBLE_SAFE ? mutableBlockPos.immutable() : null;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return blockPos2;
    }

    @Override
    public BlockPos findUnsafeDoubleHole(BlockPos blockPos) {
        BlockPos blockPos2;
        long l = a ^ 0x719FB875502L;
        long l10 = l ^ 0x2348ED26B49FL;
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        Object[] objectArray = new Object[4];
        objectArray[3] = mutableBlockPos;
        objectArray[2] = true;
        objectArray[1] = l10;
        objectArray[0] = blockPos;
        j__ j__2 = this.a(objectArray);
        try {
            blockPos2 = j__2 == j__.DOUBLE_UNSAFE ? mutableBlockPos.immutable() : null;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return blockPos2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private j__ a(Object[] objectArray) {
        j__ j__2;
        boolean bl;
        block72: {
            BlockPos blockPos = (BlockPos)objectArray[0];
            long l = (Long)objectArray[1];
            boolean bl2 = (Boolean)objectArray[2];
            BlockPos.MutableBlockPos mutableBlockPos = (BlockPos.MutableBlockPos)objectArray[3];
            long l10 = l = a ^ l;
            long l11 = l10 ^ 0xADD888DDF55L;
            long l12 = l10 ^ 0x1756235FEF4AL;
            int n = 3;
            CallSite callSite = StringDecryptor.a("r", (long)-1931356430630813532L, (long)l);
            if (!this.isClear(blockPos, n)) {
                return j__.NONE;
            }
            BlockPos.MutableBlockPos mutableBlockPos2 = new BlockPos.MutableBlockPos();
            mutableBlockPos2.setWithOffset(blockPos, 0, -1, 0);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = mutableBlockPos2;
            objectArray2[0] = l12;
            try {
                if (!u9.e(objectArray2)) {
                    return j__.NONE;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = mutableBlockPos2;
            objectArray3[0] = l11;
            bl = u9.g(objectArray3);
            int n10 = 0;
            Direction direction = null;
            for (Direction direction2 : Direction.Plane.HORIZONTAL) {
                block70: {
                    boolean bl3;
                    mutableBlockPos2.set(blockPos).move(direction2);
                    try {
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = mutableBlockPos2;
                        objectArray4[0] = l12;
                        bl3 = u9.e(objectArray4);
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (!bl3) break block70;
                    boolean bl4 = bl;
                    if (!bl4) continue;
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = mutableBlockPos2;
                    objectArray5[0] = l11;
                    if (u9.g(objectArray5)) continue;
                    bl = false;
                    continue;
                }
                ++n10;
                direction = direction2;
            }
            if (n10 == 0) {
                j__ j__3;
                block71: {
                    try {
                        if (!bl) break block71;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    j__3 = j__.SINGLE_SAFE;
                    return j__3;
                }
                j__3 = j__.SINGLE_UNSAFE;
                return j__3;
            }
            if (n10 != true) return j__.NONE;
            if (!bl2) {
                return j__.NONE;
            }
            mutableBlockPos2.set(blockPos).move(direction);
            if (!this.isClear(mutableBlockPos2, n)) {
                return j__.NONE;
            }
            int n11 = mutableBlockPos2.getX();
            int n12 = mutableBlockPos2.getY();
            int n13 = mutableBlockPos2.getZ();
            mutableBlockPos2.move(Direction.DOWN);
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = mutableBlockPos2;
            objectArray6[0] = l12;
            try {
                if (!u9.e(objectArray6)) {
                    return j__.NONE;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (bl) {
                Object[] objectArray7 = new Object[2];
                objectArray7[1] = mutableBlockPos2;
                objectArray7[0] = l11;
                if (!u9.g(objectArray7)) {
                    bl = false;
                }
            }
            for (Direction direction3 : Direction.Plane.HORIZONTAL) {
                if (direction3 == direction.getOpposite()) continue;
                mutableBlockPos2.set(n11, n12, n13).move(direction3);
                Object[] objectArray8 = new Object[2];
                objectArray8[1] = mutableBlockPos2;
                objectArray8[0] = l12;
                try {
                    if (!u9.e(objectArray8)) {
                        return j__.NONE;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (!bl) continue;
                Object[] objectArray9 = new Object[2];
                objectArray9[1] = mutableBlockPos2;
                objectArray9[0] = l11;
                if (u9.g(objectArray9)) continue;
                bl = false;
            }
            try {
                if (mutableBlockPos == null) break block72;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            mutableBlockPos.set(n11, n12, n13);
        }
        if (bl) {
            j__2 = j__.DOUBLE_SAFE;
            return j__2;
        }
        j__2 = j__.DOUBLE_UNSAFE;
        return j__2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isAir(BlockPos blockPos) {
        boolean bl;
        block5: {
            long l = a ^ 0x409974EA4477L;
            long l10 = l ^ 0x52EDEE634AF9L;
            String[] stringArray = ModuleRegistry.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = r1.a(objectArray);
                if (stringArray == null) return bl;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (bl) break block5;
            return false;
        }
        bl = jQ.l.level.getBlockState(blockPos).isAir();
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean isClear(BlockPos blockPos, int n) {
        long l = a ^ 0xD7BCFAD697AL;
        long l10 = l ^ 0x1F0F552467F4L;
        String[] stringArray = ModuleRegistry.b();
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (!r1.a(objectArray)) {
                return false;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        int i = 0;
        while (i < n) {
            block12: {
                try {
                    mutableBlockPos.set(blockPos).move(Direction.UP, i);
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
                    if (jQ.l.level.getBlockState(mutableBlockPos).isAir()) break block12;
                    return false;
                }
            }
            ++i;
        }
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isReplaceable(BlockPos blockPos) {
        boolean bl;
        block5: {
            long l = a ^ 0x3B432DF3EF45L;
            long l10 = l ^ 0x2937B77AE1CBL;
            String[] stringArray = ModuleRegistry.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = r1.a(objectArray);
                if (stringArray == null) return bl;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (bl) break block5;
            return false;
        }
        bl = jQ.l.level.getBlockState(blockPos).canBeReplaced();
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean blocksMovement(BlockPos blockPos) {
        boolean bl;
        block5: {
            long l = a ^ 0x7119C17DEEA4L;
            long l10 = l ^ 0x636D5BF4E02AL;
            String[] stringArray = ModuleRegistry.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = r1.a(objectArray);
                if (stringArray == null) return bl;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (bl) break block5;
            return false;
        }
        bl = jQ.l.level.getBlockState(blockPos).isRedstoneConductor(jQ.l.level, blockPos);
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isSolidBlock(BlockPos blockPos) {
        boolean bl;
        block5: {
            long l = a ^ 0x48CDABA7FDECL;
            long l10 = l ^ 0x5AB9312EF362L;
            String[] stringArray = ModuleRegistry.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = r1.a(objectArray);
                if (stringArray == null) return bl;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (bl) break block5;
            return false;
        }
        bl = jQ.l.level.getBlockState(blockPos).isRedstoneConductor(jQ.l.level, blockPos);
        return bl;
    }

    @Override
    public BlockState getBlockState(BlockPos blockPos) {
        long l = a ^ 0x53B8B5F3F56BL;
        long l10 = l ^ 0x41CC2F7AFBE5L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (!r1.a(objectArray)) {
                return null;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return jQ.l.level.getBlockState(blockPos);
    }

    @Override
    public Block getBlock(BlockPos blockPos) {
        long l = a ^ 0x4FC2197A2F0FL;
        long l10 = l ^ 0x5DB683F32181L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (!r1.a(objectArray)) {
                return null;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return jQ.l.level.getBlockState(blockPos).getBlock();
    }

    @Override
    public double getBlastResistance(BlockPos blockPos) {
        long l = a ^ 0x4A3539EE01EEL;
        long l10 = l ^ 0x5841A3670F60L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (!r1.a(objectArray)) {
                return 0.0;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return jQ.l.level.getBlockState(blockPos).getBlock().getExplosionResistance();
    }

    @Override
    public boolean isUnbreakable(BlockPos blockPos) {
        long l = a ^ 0x492AA58467E4L;
        long l10 = l ^ 0x7FAD1960B3EDL;
        Object[] objectArray = new Object[2];
        objectArray[1] = blockPos;
        objectArray[0] = l10;
        return ve_.a(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean canBreak(BlockPos blockPos) {
        boolean bl;
        block9: {
            long l = a ^ 0x1CE0D12501FEL;
            long l10 = l ^ 0xE944BAC0F70L;
            String[] stringArray = ModuleRegistry.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                boolean bl2 = r1.a(objectArray);
                if (stringArray == null) return bl2;
                if (bl2) break block9;
                return false;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        BlockState blockState = jQ.l.level.getBlockState(blockPos);
        try {
            bl = blockState.isAir();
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
        try {
            float f = blockState.getDestroySpeed(jQ.l.level, blockPos) - 0.0f;
            if ((f == 0.0f ? 0 : (f > 0.0f ? 1 : -1)) < 0) return false;
            return true;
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
    @Override
    public boolean canPlaceAt(BlockPos blockPos) {
        boolean bl;
        String[] stringArray;
        block14: {
            block12: {
                block13: {
                    long l = a ^ 0x54AE1B475855L;
                    long l10 = l ^ 0x46DA81CE56DBL;
                    stringArray = ModuleRegistry.b();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l10;
                        bl = r1.a(objectArray);
                        if (stringArray == null) break block12;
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
                        if (bl) break block13;
                        return false;
                    }
                }
                bl = jQ.l.level.getBlockState(blockPos).canBeReplaced();
            }
            try {
                if (stringArray == null) break block14;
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
                if (!bl) return false;
            }
            bl = jQ.l.level.getBlockState(blockPos).isRedstoneConductor(jQ.l.level, blockPos);
        }
        try {
            if (stringArray == null) return bl;
            if (bl) return false;
            return true;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Override
    public boolean isValidPlacement(BlockPos blockPos, Block block) {
        return block.defaultBlockState().canSurvive(jQ.l.level, blockPos);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isInWorldBounds(BlockPos blockPos) {
        boolean bl;
        block5: {
            long l = a ^ 0x2C89A88E8E36L;
            long l10 = l ^ 0x3EFD320780B8L;
            String[] stringArray = ModuleRegistry.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = r1.a(objectArray);
                if (stringArray == null) return bl;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (bl) break block5;
            return false;
        }
        bl = jQ.l.level.isInWorldBounds(blockPos);
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isRegionLoaded(BlockPos blockPos) {
        int n;
        block5: {
            block6: {
                long l = a ^ 0x50E5AD82387AL;
                long l10 = l ^ 0x4291370B36F4L;
                String[] stringArray = ModuleRegistry.b();
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    n = r1.a(objectArray);
                    if (stringArray == null) break block5;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        throw new RuntimeException(matchException2);
                    }
                }
                if (n != 0) break block6;
                return false;
            }
            n = blockPos.getX() >> 4;
        }
        int n10 = n;
        int n11 = blockPos.getZ() >> 4;
        return jQ.l.level.getChunkSource().hasChunk(n10, n11);
    }

    @Override
    public int getRenderDistance() {
        return vc_.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean isInRenderDistance(BlockPos blockPos) {
        int n;
        int n10;
        block21: {
            BlockPos blockPos2;
            int n11;
            String[] stringArray;
            block20: {
                int n12;
                block18: {
                    block19: {
                        long l = a ^ 0x1EACEBD9004BL;
                        long l10 = l ^ 0xCD871500EC5L;
                        stringArray = ModuleRegistry.b();
                        try {
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l10;
                            n12 = r1.a(objectArray);
                            if (stringArray == null) break block18;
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
                            if (n12 != 0) break block19;
                            return false;
                        }
                    }
                    n12 = this.getRenderDistance();
                }
                n11 = n12;
                blockPos2 = jQ.l.player.blockPosition();
                try {
                    n10 = Math.abs(blockPos.getX() - blockPos2.getX());
                    n = n11 * 16;
                    if (stringArray == null) break block20;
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
                    if (n10 > n) return false;
                }
                n10 = Math.abs(blockPos.getY() - blockPos2.getY());
                n = n11 * 16;
            }
            try {
                if (stringArray == null) break block21;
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
                if (n10 > n) return false;
                n10 = Math.abs(blockPos.getZ() - blockPos2.getZ());
            }
            n = n11 * 16;
        }
        if (n10 > n) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean canMine(BlockPos blockPos) {
        boolean bl;
        String[] stringArray;
        block7: {
            long l = a ^ 0x1D9F4356657FL;
            stringArray = ModuleRegistry.b();
            try {
                bl = this.canBreak(blockPos);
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
                if (!bl) return false;
            }
            bl = this.isUnbreakable(blockPos);
        }
        try {
            if (stringArray == null) return bl;
            if (bl) return false;
            return true;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Override
    public float getHardness(BlockPos blockPos) {
        long l = a ^ 0x2A33DBD871CBL;
        long l10 = l ^ 0x384741517F45L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (!r1.a(objectArray)) {
                return 0.0f;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return jQ.l.level.getBlockState(blockPos).getDestroySpeed(jQ.l.level, blockPos);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isBeingMined(BlockPos blockPos, boolean bl) {
        boolean bl2;
        long l;
        block5: {
            long l10;
            long l11 = l10 = a ^ 0x9376EEC42L;
            long l12 = l11 ^ 0x127DADE7E2CCL;
            l = l11 ^ 0x1589D7473F5EL;
            String[] stringArray = ModuleRegistry.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                bl2 = r1.a(objectArray);
                if (stringArray == null) return bl2;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (bl2) break block5;
            return false;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = bl;
        objectArray[0] = l;
        bl2 = vd_.a.a(objectArray).containsKey(blockPos);
        return bl2;
    }

    @Override
    public boolean hasBlockEntity(BlockPos blockPos) {
        boolean bl;
        block5: {
            boolean bl2;
            block4: {
                long l = a ^ 0x6CC5AEC86EF4L;
                long l10 = l ^ 0x7EB13441607AL;
                String[] stringArray = ModuleRegistry.b();
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    bl2 = r1.a(objectArray);
                    if (stringArray == null) break block4;
                    if (bl2) break block5;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl2 = false;
            }
            return bl2;
        }
        try {
            bl = jQ.l.level.getBlockEntity(blockPos) != null;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    @Override
    public BlockEntity getBlockEntity(BlockPos blockPos) {
        long l = a ^ 0x6B3841CA32CFL;
        long l10 = l ^ 0x794CDB433C41L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (!r1.a(objectArray)) {
                return null;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return jQ.l.level.getBlockEntity(blockPos);
    }

    @Override
    public Iterable getBlockEntities() {
        return vc_.a(new Object[0]);
    }

    @Override
    public Vec3 findVisiblePointOnBlock(BlockPos blockPos, Vec3 vec3) {
        Vec3 vec32;
        block3: {
            long l = a ^ 0x2463D93C933FL;
            double d = Double.MAX_VALUE;
            Vec3 vec33 = Vec3.atCenterOf(blockPos);
            Direction[] directionArray = Direction.values();
            String[] stringArray = ModuleRegistry.b();
            for (Direction direction : directionArray) {
                Vec3 vec34;
                vec32 = vec34 = Vec3.atCenterOf(blockPos).add(Vec3.atLowerCornerOf(direction.getUnitVec3i()).scale(0.5));
                if (stringArray == null) break block3;
                double d9 = vec32.distanceTo(vec3);
                try {
                    if (!(d9 < d)) continue;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                d = d9;
                vec33 = vec34;
            }
            vec32 = vec33;
        }
        return vec32;
    }
}

