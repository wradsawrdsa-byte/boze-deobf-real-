/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.tP;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.state.BlockState;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class tW
implements MinecraftAccess {
    private static final long a = 116242930477241L;
    private static final Map d = new HashMap(13);

    public static float a(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        long l = (Long)objectArray[1];
        ItemStack itemStack = (ItemStack)objectArray[2];
        long l10 = (l = a ^ l) ^ 0x4DC85336AFECL;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = false;
        objectArray2[2] = itemStack;
        objectArray2[1] = l10;
        objectArray2[0] = blockPos;
        return tW.b(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static float b(Object[] objectArray) {
        float f;
        float f5;
        BlockState blockState;
        long l;
        boolean bl;
        ItemStack itemStack;
        block9: {
            block10: {
                CallSite callSite;
                block7: {
                    int n;
                    int n10;
                    int n11;
                    block8: {
                        BlockPos blockPos = (BlockPos)objectArray[0];
                        long l10 = (Long)objectArray[1];
                        itemStack = (ItemStack)objectArray[2];
                        bl = (Boolean)objectArray[3];
                        long l11 = l10 = a ^ l10;
                        l = l11 ^ 0x4CA65F6E7C47L;
                        long l12 = l11 ^ 0x1E3895104449L;
                        n11 = (int)(l12 >>> 32);
                        n10 = (int)(l12 << 32 >>> 56);
                        n = (int)(l12 << 40 >>> 40);
                        blockState = tW.l.level.getBlockState(blockPos);
                        callSite = StringDecryptor.a("r", (long)224695485846181900L, (long)l10);
                        f5 = blockState.getDestroySpeed(tW.l.level, blockPos);
                        float f10 = f5 - -1.0f;
                        f = f10 == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1);
                        if (callSite == null) break block7;
                        if (f != false) break block8;
                        return 0.0f;
                    }
                    Object[] objectArray2 = new Object[5];
                    objectArray2[4] = n;
                    objectArray2[3] = itemStack;
                    objectArray2[2] = (int)((byte)n10);
                    objectArray2[1] = n11;
                    objectArray2[0] = blockState;
                    f = (float)tW.a(objectArray2);
                }
                if (callSite == null) break block9;
                if (f == false) break block10;
                f = 30;
                break block9;
            }
            f = 100;
        }
        float f11 = f;
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = bl;
        objectArray3[2] = itemStack;
        objectArray3[1] = l;
        objectArray3[0] = blockState;
        return tW.c(objectArray3) / f5 / (float)f11;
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
    private static float c(Object[] objectArray) {
        float f;
        block29: {
            float f5;
            block28: {
                BlockState blockState = (BlockState)objectArray[0];
                long l = (Long)objectArray[1];
                ItemStack itemStack = (ItemStack)objectArray[2];
                boolean bl = (Boolean)objectArray[3];
                long l10 = (l = a ^ l) ^ 0x4E100FC5509EL;
                f = itemStack.getDestroySpeed(blockState);
                CallSite callSite = StringDecryptor.a("r", (long)6332169121043877106L, (long)l);
                float f10 = f - 1.0f;
                f5 = f10 == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1);
                if (callSite != null) {
                    if (f5 > 0) {
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = l10;
                        objectArray2[1] = Enchantments.EFFICIENCY;
                        objectArray2[0] = itemStack;
                        float f11 = (float)Mth.square(tP.a(objectArray2)) + 1.0f;
                        f += f11;
                    }
                    f5 = (float)MobEffectUtil.hasDigSpeed(tW.l.player);
                }
                if (callSite != null) {
                    if (f5 != false) {
                        f *= 1.0f + (float)(MobEffectUtil.getDigSpeedAmplification(tW.l.player) + 1) * 0.2f;
                    }
                    f5 = (float)tW.l.player.hasEffect(MobEffects.MINING_FATIGUE);
                }
                if (callSite != null) {
                    block27: {
                        try {
                            if (f5 == false) break block27;
                        }
                        catch (MatchException matchException) {
                            try {
                                throw matchException;
                            }
                            catch (MatchException matchException2) {
                                throw StringDecryptor.a("r", (Object)matchException2, (long)6268760329062067550L, (long)l);
                            }
                        }
                        f = f * (switch (tW.l.player.getEffect(MobEffects.MINING_FATIGUE).getAmplifier()) {
                            case 0 -> 0.3f;
                            case 1 -> 0.09f;
                            case 2 -> 0.0027f;
                            default -> 8.1E-4f;
                        });
                    }
                    f5 = (float)tW.l.player.isEyeInFluid(FluidTags.WATER);
                }
                if (callSite != null) {
                    if (f5 != false) {
                        f *= (float)tW.l.player.getAttribute(Attributes.SUBMERGED_MINING_SPEED).getValue();
                    }
                    f5 = (float)tW.l.player.onGround();
                }
                if (callSite == null) break block28;
                if (f5 != false) break block29;
                f5 = (float)bl;
            }
            if (f5 == false) {
                f /= 5.0f;
            }
        }
        return f;
    }
}

