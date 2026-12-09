/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public class te_
implements MinecraftAccess {
    private static final long a = 35053687301007L;

    public static void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockHitResult blockHitResult = (BlockHitResult)objectArray[1];
        long l10 = (l = a ^ l) ^ 0x42E39787D00AL;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = false;
        objectArray2[1] = l10;
        objectArray2[0] = blockHitResult;
        te_.b(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void b(Object[] objectArray) {
        Object var5_5 = null;
        VoxelShape voxelShape;
        Direction direction;
        reference var5_5;
        BlockPos blockPos;
        boolean bl;
        long l;
        BlockHitResult blockHitResult;
        block19: {
            block18: {
                blockHitResult = (BlockHitResult)objectArray[0];
                l = (Long)objectArray[1];
                bl = (Boolean)objectArray[2];
                l = a ^ l;
                blockPos = blockHitResult.getBlockPos();
                var5_5 = StringDecryptor.a("r", (long)7415652960527811456L, (long)l);
                direction = blockHitResult.getDirection();
                BlockState blockState = te_.l.level.getBlockState(blockPos);
                if (blockState.useWithoutItem(te_.l.level, te_.l.player, blockHitResult) == InteractionResult.PASS) break block18;
                return;
            }
            BlockState blockState = te_.l.level.getBlockState(blockPos);
            voxelShape = blockState.getCollisionShape(te_.l.level, blockPos);
            if (!voxelShape.isEmpty()) break block19;
            voxelShape = blockState.getShape(te_.l.level, blockPos);
        }
        boolean bl2 = voxelShape.isEmpty();
        double d = bl2 ? 1.0 : voxelShape.max(Direction.Axis.Y);
        double d9 = d;
        Vec3 vec3 = bl ? blockHitResult.getLocation() : new Vec3((double)blockPos.getX() + 0.5 + (double)direction.getStepX(), (double)blockPos.getY() + d9, (double)blockPos.getZ() + 0.5 + (double)direction.getStepZ());
        Vec3 vec32 = vec3;
        int n = (int)Math.ceil(te_.l.player.position().distanceTo(vec32) / 10.0) - 1;
        for (int i = 0; i < n; ++i) {
            te_.l.player.connection.send(new ServerboundMovePlayerPacket.StatusOnly(true, te_.l.player.horizontalCollision));
            continue;
        }
        te_.l.player.connection.send(new ServerboundMovePlayerPacket.Pos(vec32.x, vec32.y, vec32.z, true, te_.l.player.horizontalCollision));
        te_.l.player.setPos(vec32);
        if (StringDecryptor.a("r", (long)7268419012774303338L, (long)l) != false) return;
        StringDecryptor.a("r", (int)(++var5_5), (long)7268467418484185318L, (long)l);
        return;
    }

    public static void c(Object[] objectArray) {
        block4: {
            Vec3 vec3 = (Vec3)objectArray[0];
            long l = (Long)objectArray[1];
            l = a ^ l;
            int n = (int)Math.ceil(te_.l.player.position().distanceTo(vec3) / 10.0) - 1;
            CallSite callSite = StringDecryptor.a("r", (long)7940887479032050152L, (long)l);
            for (int i = 0; i < n; ++i) {
                te_.l.player.connection.send(new ServerboundMovePlayerPacket.StatusOnly(true, te_.l.player.horizontalCollision));
                if (callSite != false) {
                    continue;
                }
                break block4;
            }
            te_.l.player.connection.send(new ServerboundMovePlayerPacket.Pos(vec3.x, vec3.y, vec3.z, true, te_.l.player.horizontalCollision));
            te_.l.player.setPos(vec3);
        }
    }

    static {
        long l = a ^ 0x58B56A2A53ACL;
        if (te_.b() != 0) {
            te_.b((int)81);
        }
    }
}

