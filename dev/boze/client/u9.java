/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dN;
import dev.boze.client.gr_;
import dev.boze.client.gt_;
import dev.boze.client.jY;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mq_;
import dev.boze.client.r1;
import dev.boze.client.t6;
import dev.boze.client.tr_;
import dev.boze.client.va_;
import java.lang.invoke.CallSite;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class u9
implements MinecraftAccess {
    public static boolean a;
    public static boolean b;
    private static final long c;

    @EventHandler(priority=200)
    private static void a(gr_ gr_2) {
        b = false;
    }

    @EventHandler(priority=-200)
    private static void a(gt_ gt_2) {
        block5: {
            boolean bl;
            block6: {
                Module[] moduleArray;
                block4: {
                    long l = c ^ 0x60E245A0A724L;
                    moduleArray = va_.b();
                    try {
                        bl = b;
                        if (moduleArray == null) break block4;
                        if (bl) break block5;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = a;
                }
                try {
                    if (moduleArray == null) break block6;
                    if (!bl) break block5;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = false;
            }
            a = bl;
        }
    }

    public static Vec3 a(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        long l = (Long)objectArray[1];
        double d = (Double)objectArray[2];
        boolean bl = (Boolean)objectArray[3];
        long l10 = (l = c ^ l) ^ 0x21D8166CF221L;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = false;
        objectArray2[3] = bl;
        objectArray2[2] = l10;
        objectArray2[1] = d;
        objectArray2[0] = blockPos;
        return u9.b(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static Vec3 b(Object[] objectArray) {
        BlockPos blockPos;
        long l;
        long l10;
        boolean bl;
        boolean bl2;
        double d;
        BlockPos blockPos2;
        block8: {
            block9: {
                blockPos2 = (BlockPos)objectArray[0];
                d = (Double)objectArray[1];
                long l11 = (Long)objectArray[2];
                bl2 = (Boolean)objectArray[3];
                bl = (Boolean)objectArray[4];
                long l12 = l11 = c ^ l11;
                l10 = l12 ^ 0x78DD85C54E49L;
                l = l12 ^ 0x20F28A6E760BL;
                long l13 = l12 ^ 0x58A11F61E3A5L;
                CallSite callSite = StringDecryptor.a("r", (long)-8464916751606825109L, (long)l11);
                blockPos = blockPos2;
                if (callSite == null) break block8;
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = u9.l.level.getBlockState(blockPos2);
                objectArray2[1] = blockPos;
                objectArray2[0] = l13;
                if (u9.a(objectArray2)) break block9;
                return null;
            }
            blockPos = blockPos2;
        }
        double d9 = d;
        boolean bl3 = bl2;
        BlockPos blockPos3 = blockPos;
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = d9;
        objectArray3[2] = bl3;
        objectArray3[1] = blockPos3;
        objectArray3[0] = l;
        Direction direction = u9.a(objectArray3);
        if (direction == null) {
            return null;
        }
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = l10;
        objectArray4[2] = bl;
        objectArray4[1] = direction;
        objectArray4[0] = blockPos2;
        return u9.c(objectArray4);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Vec3 c(Object[] objectArray) {
        int n;
        BlockPos blockPos;
        long l;
        Direction direction;
        block27: {
            BlockPos blockPos2;
            long l10;
            boolean bl;
            block28: {
                BlockPos blockPos3;
                block26: {
                    blockPos3 = (BlockPos)objectArray[0];
                    direction = (Direction)objectArray[1];
                    bl = (Boolean)objectArray[2];
                    l = (Long)objectArray[3];
                    l10 = (l = c ^ l) ^ 0x230D358AD949L;
                    CallSite callSite = StringDecryptor.a("r", (long)-3353817804327689063L, (long)l);
                    try {
                        if (!(blockPos3 instanceof BlockPos.MutableBlockPos)) break block26;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    blockPos2 = new BlockPos(blockPos3);
                    break block28;
                }
                blockPos2 = blockPos3;
            }
            blockPos = blockPos2;
            n = -1;
            if (!bl) {
                BlockPos blockPos4 = blockPos;
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = dN.Normal;
                objectArray2[1] = itemStack -> {
                    long l = c ^ 0x60AB6BC98DAAL;
                    long l10 = l ^ 0x3585E075574FL;
                    Object[] objectArray = new Object[3];
                    objectArray[2] = u9.l.level.getBlockState(blockPos4);
                    objectArray[1] = itemStack;
                    objectArray[0] = l10;
                    return Float.valueOf(mq_.a(objectArray));
                };
                objectArray2[0] = l10;
                int n10 = tr_.h(objectArray2);
                if (n10 != -1) {
                    n = u9.l.player.getInventory().getSelectedSlot();
                    u9.l.player.getInventory().setSelectedSlot(n10);
                    ((ClientPlayerInteractionManagerAccessor)((Object)u9.l.gameMode)).callEnsureHasSentCarriedItem();
                }
            }
            b = true;
            if (bl) {
                jY.m = true;
            }
            if (u9.l.gameMode.isDestroying()) {
                u9.l.gameMode.continueDestroyBlock(blockPos, direction);
            } else {
                u9.l.gameMode.startDestroyBlock(blockPos, direction);
            }
            try {
                if (!bl) break block27;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            jY.m = false;
        }
        u9.l.getConnection().send(new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
        if (n != -1) {
            u9.l.player.getInventory().setSelectedSlot(n);
        }
        a = true;
        Vec3 vec3 = new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5).add(new Vec3(direction.step()).scale(0.5));
        if (StringDecryptor.a("r", (long)-3183968979048134568L, (long)l) == false) return vec3;
        StringDecryptor.a("r", (Object)new Module[2], (long)-3412558257100523646L, (long)l);
        return vec3;
    }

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
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    public static boolean d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        long l10 = (l = c ^ l) ^ 0x78C50150E29FL;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l10;
        objectArray2[1] = u9.l.level.getBlockState(blockPos);
        objectArray2[0] = blockPos;
        return u9.c(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean e(Object[] objectArray) {
        boolean bl;
        long l;
        BlockPos blockPos;
        block5: {
            long l10 = (Long)objectArray[0];
            blockPos = (BlockPos)objectArray[1];
            long l11 = l10 = c ^ l10;
            long l12 = l11 ^ 0x5CFE6427D774L;
            l = l11 ^ 0x4DCE7BE3119CL;
            CallSite callSite = StringDecryptor.a("r", (long)2147039263345748006L, (long)l10);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l12;
            bl = r1.a(objectArray2);
            if (callSite == null) return bl;
            if (bl) break block5;
            return false;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = u9.l.level.getBlockState(blockPos);
        objectArray3[0] = l;
        bl = u9.f(objectArray3);
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean f(Object[] objectArray) {
        float f;
        block8: {
            long l = (Long)objectArray[0];
            BlockState blockState = (BlockState)objectArray[1];
            l = c ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)1868060014380198913L, (long)l);
            float f5 = blockState.getBlock().getExplosionResistance() - 600.0f;
            f = f5 == 0.0f ? 0 : (f5 > 0.0f ? 1 : -1);
            if (callSite != null) {
                try {
                    if (f < 0) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                f = (float)blockState.blocksMotion();
            }
            if (callSite == null) return (boolean)f;
            if (f != false) {
                f = 1.0f;
                return (boolean)f;
            }
        }
        f = 0.0f;
        return (boolean)f;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean g(Object[] objectArray) {
        boolean bl;
        long l;
        BlockPos blockPos;
        block5: {
            long l10 = (Long)objectArray[0];
            blockPos = (BlockPos)objectArray[1];
            long l11 = l10 = c ^ l10;
            long l12 = l11 ^ 0x4175CFF5E76BL;
            l = l11 ^ 0x1F48A2B9E65BL;
            CallSite callSite = StringDecryptor.a("r", (long)3302490230536804409L, (long)l10);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l12;
            bl = r1.a(objectArray2);
            if (callSite == null) return bl;
            if (bl) break block5;
            return false;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = u9.l.level.getBlockState(blockPos);
        objectArray3[0] = l;
        bl = u9.h(objectArray3);
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean h(Object[] objectArray) {
        float f;
        block8: {
            long l = (Long)objectArray[0];
            BlockState blockState = (BlockState)objectArray[1];
            l = c ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-2435073408393352231L, (long)l);
            float f5 = blockState.getBlock().getExplosionResistance() - 3600000.0f;
            f = f5 == 0.0f ? 0 : (f5 > 0.0f ? 1 : -1);
            if (callSite != null) {
                try {
                    if (f < 0) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                f = (float)blockState.blocksMotion();
            }
            if (callSite == null) return (boolean)f;
            if (f != false) {
                f = 1.0f;
                return (boolean)f;
            }
        }
        f = 0.0f;
        return (boolean)f;
    }

    static {
        c = 56849551791547L;
    }
}

