/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.utility.WorldHelper;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.ct_;
import dev.boze.client.m6;
import dev.boze.client.mixin.BlockHitResultAccessor;
import dev.boze.client.mixininterfaces.IClientPlayerEntity;
import dev.boze.client.r1;
import dev.boze.client.u9;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.BasePressurePlateBlock;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraft.world.level.block.CraftingTableBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.EnderChestBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.level.block.NoteBlock;
import net.minecraft.world.level.block.RepeaterBlock;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class s_
implements MinecraftAccess {
    private static final double a;
    private static String b;
    private static final long c;
    private static final Map f;

    /*
     * Exception decompiling
     */
    public static HitResult a(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [22[CATCHBLOCK], 21[CATCHBLOCK]], but top level block is 10[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }
    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        boolean bl = (Boolean)objectArray[1];
        Entity entity = (Entity)objectArray[2];
        long l10 = (l = c ^ l) ^ 0x6793914CC579L;
        CallSite callSite = StringDecryptor.a("r", (long)1006598128409536607L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        boolean bl2 = r1.a(objectArray2);
        if (callSite == null) return bl2;
        try {
            if (!bl2) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Entity entity2 = entity;
        if (entity2 == null) return false;
        BlockPos blockPos = entity.blockPosition();
        return WorldHelper.isHole(blockPos, bl);
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static boolean c(Object[] objectArray) {
        Object object22;
        long l;
        Entity entity;
        boolean bl;
        block36: {
            bl = (Boolean)objectArray[0];
            entity = (Entity)objectArray[1];
            long l10 = (Long)objectArray[2];
            long l11 = l10 = c ^ l10;
            long l12 = l11 ^ 0x2DCD8CF1B516L;
            l = l11 ^ 0x4287B98177D9L;
            CallSite callSite = StringDecryptor.a("r", (long)9049822872017639472L, (long)l10);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l12;
            if (!r1.a(objectArray2)) return false;
            Entity entity2 = entity;
            if (entity2 == null) {
                return false;
            }
            break block36;
            if (true) { // pseudo catch (MatchException matchException)
                throw matchException;
            }
        }
        BlockPos blockPos = entity.blockPosition();
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        mutableBlockPos.set(blockPos).move(Direction.DOWN);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = mutableBlockPos;
        objectArray3[0] = l;
        try {
            if (!u9.e(objectArray3)) {
                return false;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        int n = 0;
        Direction direction = null;
        for (Object object22 : Direction.Plane.HORIZONTAL) {
            mutableBlockPos.set(blockPos).move((Direction)object22);
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = mutableBlockPos;
            objectArray4[0] = l;
            if (u9.e(objectArray4)) continue;
            direction = object22;
            if (++n <= 1) continue;
            return false;
        }
        if (n == 0) {
            return true;
        }
        if (!bl) return false;
        try {
            if (direction == null) {
                return false;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        BlockPos blockPos2 = blockPos.relative(direction);
        mutableBlockPos.set(blockPos2).move(Direction.DOWN);
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = mutableBlockPos;
        objectArray5[0] = l;
        if (!u9.e(objectArray5)) {
            return false;
        }
        object22 = Direction.Plane.HORIZONTAL.iterator();
        while (object22.hasNext()) {
            Direction direction2 = (Direction)object22.next();
            if (direction2 == direction.getOpposite()) continue;
            mutableBlockPos.set(blockPos2).move(direction2);
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = mutableBlockPos;
            objectArray6[0] = l;
            if (!u9.e(objectArray6)) return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean d(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = c ^ l) ^ 0x57C14105485EL;
        CallSite callSite = StringDecryptor.a("r", (long)-9160576759049624200L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        boolean bl = r1.a(objectArray2);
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
        Entity entity2 = entity;
        if (entity2 == null) {
            return false;
        }
        BlockPos blockPos = BlockPos.containing(entity.getX(), entity.getY(), entity.getZ());
        BlockState blockState = s_.l.level.getBlockState(blockPos);
        try {
            if (blockState.isCollisionShapeFullBlock(s_.l.level, blockPos)) {
                return true;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Block block = blockState.getBlock();
        try {
            if (block instanceof EnderChestBlock) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        boolean bl2 = block instanceof AnvilBlock;
        if (bl2) return true;
        return false;
    }

    /*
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

    // removed duplicate method

    public static boolean e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        long l10 = (l = c ^ l) ^ 0x5DA237DC99E0L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = s_.l.level.getBlockState(blockPos).getBlock();
        objectArray2[0] = l10;
        return s_.f(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Block block = (Block)objectArray[1];
        l = c ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)5591052475698260016L, (long)l);
        boolean bl = block instanceof EnderChestBlock;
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
        boolean bl2 = block instanceof RespawnAnchorBlock;
        if (bl2) return true;
        boolean bl3 = block instanceof BedBlock;
        if (bl3) return true;
        boolean bl4 = block instanceof AnvilBlock;
        if (bl4) return true;
        boolean bl5 = block instanceof ButtonBlock;
        if (bl5) return true;
        boolean bl6 = block instanceof BasePressurePlateBlock;
        if (bl6) return true;
        boolean bl7 = block instanceof BaseEntityBlock;
        if (bl7) return true;
        boolean bl8 = block instanceof CraftingTableBlock;
        if (bl8) return true;
        boolean bl9 = block instanceof DoorBlock;
        if (bl9) return true;
        boolean bl10 = block instanceof FenceGateBlock;
        if (bl10) return true;
        boolean bl11 = block instanceof NoteBlock;
        if (bl11) return true;
        boolean bl12 = block instanceof TrapDoorBlock;
        if (bl12) return true;
        boolean bl13 = block instanceof LeverBlock;
        if (bl13) return true;
        boolean bl14 = block instanceof RepeaterBlock;
        if (bl14) return true;
        boolean bl15 = block instanceof CakeBlock;
        if (bl15) return true;
        boolean bl16 = block instanceof ComposterBlock;
        if (bl16) return true;
        boolean bl17 = block instanceof FlowerPotBlock;
        if (bl17) return true;
        return false;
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
    public static boolean g(Object[] objectArray) {
        BlockState blockState = (BlockState)objectArray[0];
        BlockHitResult blockHitResult = (BlockHitResult)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = (l = c ^ l) ^ 0xA319E854DD4L;
        CallSite callSite = StringDecryptor.a("r", (long)-6648881077773941219L, (long)l);
        BlockState blockState2 = blockState;
        if (callSite != null) {
            try {
                if (blockState2.getMenuProvider(s_.l.level, blockHitResult.getBlockPos()) != null) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            blockState2 = blockState;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = blockState2.getBlock();
        objectArray2[0] = l10;
        boolean bl = s_.f(objectArray2);
        if (callSite == null) return bl;
        if (bl) return true;
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean h(Object[] objectArray) {
        Entity entity;
        Entity entity2;
        block5: {
            long l = (Long)objectArray[0];
            entity2 = (Entity)objectArray[1];
            l = c ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-8454304618393374965L, (long)l);
            entity = entity2;
            if (callSite == null) return entity.position().equals(new Vec3(entity2.xo, entity2.yo, entity2.zo));
            if (entity != null) break block5;
            return true;
        }
        entity = entity2;
        return entity.position().equals(new Vec3(entity2.xo, entity2.yo, entity2.zo));
    }

    public static boolean i(Object[] objectArray) {
        return s_.l.player.position().equals(new Vec3(s_.l.player.xo, s_.l.player.yo, s_.l.player.zo));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean j(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = c ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)3140553883690683954L, (long)l);
        boolean bl = s_.l.options.keyJump.isDown();
        if (callSite != null) {
            try {
                if (bl) {
                    return false;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = s_.l.options.keyUp.isDown();
        }
        CallSite callSite2 = callSite;
        if (l >= 0L) {
            if (callSite2 != null) {
                try {
                    if (bl) {
                        return false;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = s_.l.options.keyDown.isDown();
            }
            callSite2 = callSite;
        }
        if (l > 0L) {
            if (callSite2 != null) {
                try {
                    if (bl) {
                        return false;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = s_.l.options.keyLeft.isDown();
            }
            callSite2 = callSite;
        }
        if (l > 0L) {
            if (callSite2 != null) {
                try {
                    if (bl) {
                        return false;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = s_.l.options.keyRight.isDown();
            }
            callSite2 = callSite;
        }
        if (callSite2 == null) return bl;
        try {
            if (!bl) return true;
            return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
    }

    public static boolean k(Object[] objectArray) {
        boolean bl;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                l = c ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)-5158766336908075569L, (long)l);
                bl = s_.i(new Object[0]);
                if (callSite == null) break block2;
                if (bl) break block3;
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean l(Object[] objectArray) {
        AABB aABB;
        Block block;
        block17: {
            block16: {
                long l = (Long)objectArray[0];
                block = (Block)objectArray[1];
                long l10 = (l = c ^ l) ^ 0x20AF67F7C02EL;
                CallSite callSite = StringDecryptor.a("r", (long)625825074176814344L, (long)l);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                if (r1.a(objectArray2)) break block16;
                return false;
            }
            aABB = s_.l.player.getBoundingBox();
            AABB aABB2 = aABB;
            if (aABB2 != null) break block17;
            return false;
        }
        BlockPos blockPos = BlockPos.containing(aABB.minX + 0.001, aABB.minY + 0.001, aABB.minZ + 0.001);
        BlockPos blockPos2 = BlockPos.containing(aABB.maxX - 0.001, aABB.maxY - 0.001, aABB.maxZ - 0.001);
        if (!s_.l.level.hasChunksAt(blockPos, blockPos2)) return false;
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        for (int i = blockPos.getX(); i <= blockPos2.getX(); ++i) {
            for (int j = blockPos.getY(); j <= blockPos2.getY(); ++j) {
                for (int k = blockPos.getZ(); k <= blockPos2.getZ(); ++k) {
                    mutableBlockPos.set(i, j, k);
                    BlockState blockState = s_.l.level.getBlockState(mutableBlockPos);
                    if (blockState.getBlock() != block) continue;
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean m(Object[] objectArray) {
        float f;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                l = c ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)7562784987989216595L, (long)l);
                float f5 = s_.l.player.input.getMoveVector().lengthSquared() - 0.0f;
                f = f5 == 0.0f ? (byte)0 : (f5 > 0.0f ? (byte)1 : -1);
                if (callSite == null) break block2;
                if (f == false) break block3;
                f = 1.0f;
                break block2;
            }
            f = 0.0f;
        }
        return (boolean)f;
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
    public static boolean n(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        long l = (Long)objectArray[1];
        Vec3 vec32 = (Vec3)objectArray[2];
        l = c ^ l;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = vec32;
        objectArray2[0] = vec3;
        HitResult hitResult = s_.a(objectArray2);
        CallSite callSite = StringDecryptor.a("r", (long)1273709720674923530L, (long)l);
        HitResult hitResult2 = hitResult;
        if (callSite != null) {
            if (hitResult2 == null) return true;
            hitResult2 = hitResult;
        }
        boolean bl = hitResult2 instanceof BlockHitResult;
        if (callSite == null) return bl;
        try {
            if (!bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        boolean bl2 = ((BlockHitResultAccessor)((Object)hitResult)).isMiss();
        if (bl2) return true;
        return false;
    }

    public static boolean o(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Class clazz = (Class)objectArray[1];
        long l10 = (l = c ^ l) ^ 0x2BE1263F0E5DL;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l10;
        objectArray2[1] = (int)Math.floor(s_.l.player.getLocalBoundsForPose((Pose)s_.l.player.getPose()).minY);
        objectArray2[0] = clazz;
        return s_.p(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean p(Object[] objectArray) {
        Class clazz = (Class)objectArray[0];
        int n = (Integer)objectArray[1];
        long l = (Long)objectArray[2];
        l = c ^ l;
        int n10 = Mth.floor(s_.l.player.getLocalBoundsForPose((Pose)s_.l.player.getPose()).minX);
        CallSite callSite = StringDecryptor.a("r", (long)-4170785770295286855L, (long)l);
        while (n10 < Mth.ceil(s_.l.player.getLocalBoundsForPose((Pose)s_.l.player.getPose()).maxX)) {
            for (int i = Mth.floor(s_.l.player.getLocalBoundsForPose((Pose)s_.l.player.getPose()).minZ); i < Mth.ceil(s_.l.player.getLocalBoundsForPose((Pose)s_.l.player.getPose()).maxZ); ++i) {
                boolean bl;
                BlockState blockState = s_.l.level.getBlockState(new BlockPos(n10, n, i));
                if (blockState == null) continue;
                try {
                    bl = clazz.isInstance(blockState.getBlock());
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (!bl) continue;
                return true;
            }
            ++n10;
        }
        return false;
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ boolean lambda$getTargetedEntity$0(Entity entity) {
        boolean bl;
        long l = c ^ 0x53E82D85EB3FL;
        String string = s_.b();
        try {
            bl = entity.isSpectator();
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
            if (!entity.isPickable()) return false;
            return true;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    static {
        c = 16802270847993L;
        long l = c ^ 0x29EE329C77D8L;
        f = new HashMap(13);
        s_.b("Y4bSj");
        a = 1.0 / Math.sqrt(2.0);
    }

    public static void b(String string) {
        b = string;
    }

    public static String b() {
        return b;
    }

    private static String a(byte[] byArray) {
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

