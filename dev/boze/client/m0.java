/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.PrePlayerTickEvent;
import dev.boze.client.b8;
import dev.boze.client.lD;
import dev.boze.client.vc_;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class m0
extends Module {
    public static final m0 x;
    private static final long y;
    private static final Map B;

    public m0() {
        long l = y ^ 0x6E2B68B732A3L;
        long l10 = l ^ 0x71DA340160D6L;
        super("WallInteract", "Interact with block entities through walls", ModuleCategory.Misc, l10);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(PrePlayerTickEvent prePlayerTickEvent) {
        boolean bl;
        long l = y ^ 0x763DF9EE4682L;
        long l10 = l ^ 0x7C219ED3C450L;
        String string = b8.b();
        try {
            bl = m0.l.player.isShiftKeyDown();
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
            if (bl) return;
        }
        if (!m0.l.options.keyUse.isDown()) {
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        double d = lD.b(objectArray);
        double d9 = (d + 2.0) * (d + 2.0);
        Vec3 vec3 = m0.l.player.getEyePosition();
        BlockPos blockPos = BlockPos.containing(m0.l.player.pick(d, m0.l.getDeltaTracker().getGameTimeDeltaPartialTick(true), false).getLocation());
        HashSet<BlockPos> hashSet = new HashSet<BlockPos>();
        Vec3 vec32 = new Vec3(0.0, 0.0, 0.1).xRot(-((float)Math.toRadians(m0.l.player.getXRot()))).yRot(-((float)Math.toRadians(m0.l.player.getYRot())));
        Vec3 vec33 = m0.l.player.getEyePosition(m0.l.getDeltaTracker().getGameTimeDeltaPartialTick(true));
        int n = 1;
        while ((double)n < d * 10.0) {
            hashSet.add(BlockPos.containing(vec33.add(vec32.scale(n))));
            ++n;
        }
        BlockEntity blockEntity = null;
        Vec3 vec34 = null;
        double d10 = Double.MAX_VALUE;
        for (BlockEntity blockEntity2 : vc_.a(new Object[0])) {
            BlockPos blockPos2 = blockEntity2.getBlockPos();
            double d11 = blockPos2.distToCenterSqr(vec3);
            try {
                double d12;
                try {
                    d12 = d11 == d9 ? 0 : (d11 > d9 ? 1 : -1);
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                if (d12 > 0) {
                    continue;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (blockPos2.equals(blockPos)) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            if (!hashSet.contains(blockPos2)) continue;
            double d13 = Math.sqrt(d11);
            try {
                if (!(d13 < d10)) continue;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            blockEntity = blockEntity2;
            vec34 = new Vec3((double)blockPos2.getX() + 0.5, (double)blockPos2.getY() + 0.5, (double)blockPos2.getZ() + 0.5);
            d10 = d13;
        }
        try {
            if (blockEntity == null) return;
            m0.l.gameMode.useItemOn(m0.l.player, InteractionHand.MAIN_HAND, new BlockHitResult(vec34, Direction.UP, blockEntity.getBlockPos(), true));
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    static {
        y = 114581373293497L;
        B = new HashMap(13);
        x = new m0();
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

