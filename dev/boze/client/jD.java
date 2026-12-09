/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.internal.interfaces.IInteraction;
import dev.boze.api.utility.interaction.InteractionMode;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.ModuleRegistry;
import dev.boze.client.d3;
import dev.boze.client.md_;
import dev.boze.client.u9;
import dev.boze.client.uE;
import dev.boze.client.uf_;
import dev.boze.client.uh_;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class jD
implements IInteraction,
MinecraftAccess {
    private static final long a = 71943775792567L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean place(InteractionMode var1_1, BlockHitResult var2_2, InteractionHand var3_3) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object[] v10 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object[] v7 = new Object[0];
        Object[] v8 = new Object[0];
        Object v9 = null;
        long var10_7 = 0L;
        long var12_8 = 0L;
        Object var14_10 = null;
        Object var15_9 = null;
        Object var16_11 = null;
        Object var17_12 = null;
        long var4_4 = 0L;
        long var6_5 = 0L;
        long var8_6 = 0L;
        block12: {
            block11: {
                v0 = var4_4 = jD.a ^ 92410412593946L;
                var6_5 = v0 ^ 35034002138878L;
                var8_6 = v0 ^ 76185783074683L;
                var10_7 = v0 ^ 23190852810142L;
                var12_8 = v0 ^ 43743675563017L;
                var15_9 = var2_2.getBlockPos();
                var14_10 = ModuleRegistry.b();
                var16_11 = jD.l.level.getBlockState(var15_9).isAir();
                if (!var16_11) {
                    var15_9 = var15_9.relative(var2_2.getDirection());
                }
                v1 = new Object[2];
                v1[1] = var10_7;
                v1[0] = var2_2.getBlockPos();
                var17_12 = uh_.a(v1);
                try {
                    if (var14_10 == null) break block11;
                }
                catch (MatchException v2) {
                    try {
                        throw new RuntimeException(v2);
                    }
                    catch (MatchException v3) {
                        try {
                            throw new RuntimeException(v3);
                        }
                        catch (MatchException v4) {
                            throw new RuntimeException(v4);
                        }
                    }
                }
                {
                    if (!var16_11) { /* pseudo: GOTO lbl49 */ }
                    v5 = var2_2;
                    v6 = var3_3 == InteractionHand.OFF_HAND;
                }
                try {
                    v7 = new Object[3];
                    v7[2] = var6_5;
                    v7[1] = v6;
                    v7[0] = v5;
                    md_.a(v7);
                    break block12;
lbl49:
                    // 1 sources

                    v8 = new Object[3];
                    v8[2] = var2_2;
                    v8[1] = var3_3;
                    v8[0] = var8_6;
                    uf_.a(v8);
                }
                catch (MatchException v9) {
                    throw new RuntimeException(v9);
                }
            }
            jD.l.player.swing(var3_3);
        }
        uE.a.put(var15_9, System.currentTimeMillis());
        v10 = new Object[2];
        v10[1] = var12_8;
        v10[0] = var17_12;
        uh_.a(v10);
        return true;
    }

    @Override
    public boolean isEmpty(BlockPos blockPos) {
        long l = a ^ 0x5138A02FFFC9L;
        long l10 = l ^ 0x4A4E1650CE04L;
        Object[] objectArray = new Object[4];
        objectArray[3] = d3.All;
        objectArray[2] = blockPos;
        objectArray[1] = null;
        objectArray[0] = l10;
        return uE.a(objectArray);
    }

    @Override
    public boolean canBreak(BlockPos blockPos) {
        long l = a ^ 0x21B7A8B0C97AL;
        long l10 = l ^ 0x1F7EF811118FL;
        Object[] objectArray = new Object[2];
        objectArray[1] = blockPos;
        objectArray[0] = l10;
        return u9.b(objectArray);
    }

    @Override
    public BlockHitResult breakCast(BlockPos blockPos, double d, boolean bl) {
        long l = a ^ 0xE8F88396225L;
        long l10 = l ^ 0xF6E62064060L;
        Object[] objectArray = new Object[5];
        objectArray[4] = ClipContext.Block.OUTLINE;
        objectArray[3] = d;
        objectArray[2] = bl;
        objectArray[1] = blockPos;
        objectArray[0] = l10;
        Direction direction = u9.b(objectArray);
        try {
            if (direction == null) {
                return null;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Vec3 vec3 = new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5).add(new Vec3(direction.step()).scale(0.5));
        return new BlockHitResult(vec3, direction, blockPos, false);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean breakBlock(BlockPos blockPos, double d, boolean bl) {
        BlockPos blockPos2;
        long l;
        long l10;
        block10: {
            block11: {
                long l11;
                long l12 = l11 = a ^ 0x75BE082B46A1L;
                l10 = l12 ^ 0xF7BC3C6A97EL;
                long l13 = l12 ^ 0x4B77588A9E54L;
                l = l12 ^ 0x745FE21464E4L;
                String[] stringArray = ModuleRegistry.b();
                try {
                    blockPos2 = blockPos;
                    if (stringArray == null) break block10;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        throw new RuntimeException(matchException2);
                    }
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = blockPos2;
                objectArray[0] = l13;
                if (u9.b(objectArray)) break block11;
                return false;
            }
            blockPos2 = blockPos;
        }
        ClipContext.Block block = ClipContext.Block.OUTLINE;
        double d9 = d;
        boolean bl2 = bl;
        BlockPos blockPos3 = blockPos2;
        Object[] objectArray = new Object[5];
        objectArray[4] = block;
        objectArray[3] = d9;
        objectArray[2] = bl2;
        objectArray[1] = blockPos3;
        objectArray[0] = l;
        Direction direction = u9.b(objectArray);
        try {
            if (direction == null) {
                return false;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = l10;
            objectArray2[2] = false;
            objectArray2[1] = direction;
            objectArray2[0] = blockPos;
            if (u9.c(objectArray2) == null) return false;
            return true;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }
}

