/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.jU;
import dev.boze.client.jY;
import dev.boze.client.jZ;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.t6;
import dev.boze.client.uf_;
import dev.boze.client.va_;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.ArmorStandItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BoneMealItem;
import net.minecraft.world.item.CompassItem;
import net.minecraft.world.item.DebugStickItem;
import net.minecraft.world.item.EndCrystalItem;
import net.minecraft.world.item.EnderEyeItem;
import net.minecraft.world.item.FireChargeItem;
import net.minecraft.world.item.FireworkRocketItem;
import net.minecraft.world.item.FlintAndSteelItem;
import net.minecraft.world.item.HangingEntityItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.HoneycombItem;
import net.minecraft.world.item.LeadItem;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.item.MinecartItem;
import net.minecraft.world.item.ShearsItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SolidBucketItem;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.WritableBookItem;
import net.minecraft.world.item.WrittenBookItem;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class jX
implements MinecraftAccess {
    public static final List a;
    private static final long b;
    private static final long c;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        block21: {
            boolean bl;
            long l;
            block22: {
                block19: {
                    CallSite callSite;
                    block18: {
                        boolean bl2;
                        BlockHitResult blockHitResult;
                        long l10;
                        block20: {
                            block17: {
                                BlockPos blockPos = (BlockPos)objectArray[0];
                                l = (Long)objectArray[1];
                                l10 = (l = b ^ l) ^ 0x55990D26EE86L;
                                blockHitResult = new BlockHitResult(Vec3.atCenterOf(blockPos).add(0.0, 0.5, 0.0), Direction.UP, blockPos, false);
                                callSite = StringDecryptor.a("r", (long)5369904441354048067L, (long)l);
                                bl2 = a.contains(jX.l.player.getMainHandItem().getItem().getClass());
                                if (callSite != false) break block20;
                                try {
                                    if (bl2) break block17;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                ((ClientPlayerInteractionManagerAccessor)((Object)jX.l.gameMode)).callEnsureHasSentCarriedItem();
                                Object[] objectArray2 = new Object[3];
                                objectArray2[2] = blockHitResult;
                                objectArray2[1] = InteractionHand.MAIN_HAND;
                                objectArray2[0] = l10;
                                uf_.a(objectArray2);
                                break block18;
                            }
                            bl2 = a.contains(jX.l.player.getOffhandItem().getItem().getClass());
                        }
                        if (!bl2) {
                            try {
                                ((ClientPlayerInteractionManagerAccessor)((Object)jX.l.gameMode)).callEnsureHasSentCarriedItem();
                                Object[] objectArray3 = new Object[3];
                                objectArray3[2] = blockHitResult;
                                objectArray3[1] = InteractionHand.OFF_HAND;
                                objectArray3[0] = l10;
                                uf_.a(objectArray3);
                                if (callSite == false) break block18;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                        }
                        jX.l.player.connection.send(new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.START_DESTROY_BLOCK, blockHitResult.getBlockPos(), blockHitResult.getDirection()));
                        jX.l.player.connection.send(new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.ABORT_DESTROY_BLOCK, blockHitResult.getBlockPos(), blockHitResult.getDirection()));
                    }
                    if (StringDecryptor.a("r", (long)5427761949129347291L, (long)l) == false) break block21;
                    try {
                        if (callSite == false) break block19;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = false;
                    break block22;
                }
                bl = true;
            }
            StringDecryptor.a("r", (boolean)bl, (long)5434563928082999832L, (long)l);
        }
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
    public static boolean b(Object[] objectArray) {
        Entity entity2;
        VoxelShape voxelShape;
        BlockPos blockPos;
        block66: {
            block64: {
                boolean bl;
                block65: {
                    boolean bl2;
                    block63: {
                        blockPos = (BlockPos)objectArray[0];
                        long l = (Long)objectArray[1];
                        l = b ^ l;
                        CallSite callSite = StringDecryptor.a("r", (long)6535466389152744052L, (long)l);
                        try {
                            if (jY.e) break block63;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        boolean bl3 = jZ.a.containsKey(blockPos);
                        if (!bl3) break block63;
                        long l10 = System.currentTimeMillis() - (Long)jZ.a.get(blockPos) - c;
                        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
                        if (l11 <= 0) return false;
                        jZ.a.remove(blockPos);
                    }
                    if (jY.f) break block64;
                    try {
                        bl2 = jX.l.level.getBlockState(blockPos).canBeReplaced();
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (bl2) break block64;
                    if (jX.l.level.getBlockState(blockPos).getBlock() == Blocks.SNOW) break block64;
                    boolean bl4 = jY.g;
                    if (!bl4) break block65;
                    boolean bl5 = jX.l.level.getBlockState(blockPos).getBlock() instanceof BedBlock;
                    if (bl5) break block64;
                }
                if (!jY.k) return false;
                try {
                    bl = jX.l.level.getBlockState(blockPos).getBlock() instanceof RespawnAnchorBlock;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (!bl) return false;
            }
            if (jY.a) {
                return true;
            }
            voxelShape = Blocks.DIRT.defaultBlockState().getCollisionShape(jX.l.level, blockPos, CollisionContext.empty());
            entity2 = null;
            if (jY.b) {
                List<Entity> list = jX.l.level.getEntities((Entity)null, new AABB(blockPos), entity -> entity instanceof EndCrystal);
                try {
                    if (list.isEmpty()) break block66;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                entity2 = list.get(0);
            }
        }
        try {
            if (voxelShape.isEmpty()) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        boolean bl = jX.l.level.isUnobstructed(entity2, voxelShape.move(blockPos.getX(), blockPos.getY(), blockPos.getZ()));
        if (bl) return true;
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private static /* synthetic */ Double lambda$getPlacement$0(BlockHitResult blockHitResult) {
        return t6.a(new Object[]{jX.l.player}).distanceTo(blockHitResult.getLocation());
    }

    /*
     * Unable to fully structure code
     */
    static {
        block12: {
            block11: {
                block10: {
                    jX.b = 95508939814925L;
                    var16 = jX.b ^ 117548730746132L;
                    var6_1 = Cipher.getInstance("DES/CBC/NoPadding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var16 >>> 56);
                    for (var7_2 = 1; var7_2 < 8; ++var7_2) {
                        v2 = v2;
                        v2[var7_2] = (byte)(var16 << var7_2 * 8 >>> 56);
                    }
                    var6_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    long[] var5_3 = new long[18];
                    var9_4 = 0;
                    var10_5 = "\u00f0\u001b\u00d0\u009dd\u00f6e\u0018\u00d3\u0015\u00a9\u001c\u00b3\u00a4\u00c0\u00e1\u00eat'\u00ef\u00c5\u00e5\u00cd[A<p\u00dba\u00b5u\u00b1\u00feY\u0086\u00be@\u00bd\u0006[L\u00c3)\u0085\u00e9TYq\u0017\u00f5@\u0086\u0002f3\u00ea\u007f\u00fbK?cS\b25(\u00c0bV\u00b2\u001f_S\u0089\u00ebrU\u008d\u00a4\r\fHk\u00da\u00a9\u00c5`\u00b9L?C\u00d3\u0013\t!|\u00c0ob:\u0097\u00a6\u00b7\u00f8`L\u00d9\u00d3\u0088}\u000el?$\u00c6\u00c9\u00ce\u00d0\u00d4\u00f0\u0095mh\u00d6\u009d\u008e\u00fc\u009e";
                    var11_6 = "\u00f0\u001b\u00d0\u009dd\u00f6e\u0018\u00d3\u0015\u00a9\u001c\u00b3\u00a4\u00c0\u00e1\u00eat'\u00ef\u00c5\u00e5\u00cd[A<p\u00dba\u00b5u\u00b1\u00feY\u0086\u00be@\u00bd\u0006[L\u00c3)\u0085\u00e9TYq\u0017\u00f5@\u0086\u0002f3\u00ea\u007f\u00fbK?cS\b25(\u00c0bV\u00b2\u001f_S\u0089\u00ebrU\u008d\u00a4\r\fHk\u00da\u00a9\u00c5`\u00b9L?C\u00d3\u0013\t!|\u00c0ob:\u0097\u00a6\u00b7\u00f8`L\u00d9\u00d3\u0088}\u000el?$\u00c6\u00c9\u00ce\u00d0\u00d4\u00f0\u0095mh\u00d6\u009d\u008e\u00fc\u009e".length();
                    var8_7 = 0;
                    while (true) {
                        var12_8 = var10_5.substring(var8_7, var8_7 += 8).getBytes("ISO-8859-1");
                        v3 = var5_3;
                        v4 = var9_4++;
                        v5 = ((long)var12_8[0] & 255L) << 56 | ((long)var12_8[1] & 255L) << 48 | ((long)var12_8[2] & 255L) << 40 | ((long)var12_8[3] & 255L) << 32 | ((long)var12_8[4] & 255L) << 24 | ((long)var12_8[5] & 255L) << 16 | ((long)var12_8[6] & 255L) << 8 | (long)var12_8[7] & 255L;
                        v6 = -1;
                        break block10;
                        break;
                    }
lbl25:
                    // 1 sources

                    while (true) {
                        v3[v4] = v7;
                        if (var8_7 < var11_6) { /* pseudo: continue */ }
                        var10_5 = "\u00a4\u00b7\u0013\u0018\u00aez\u00a8\u00b5\u0012)3Y\u00de8!\u00cd";
                        var11_6 = "\u00a4\u00b7\u0013\u0018\u00aez\u00a8\u00b5\u0012)3Y\u00de8!\u00cd".length();
                        var8_7 = 0;
                        while (true) {
                            var12_8 = var10_5.substring(var8_7, var8_7 += 8).getBytes("ISO-8859-1");
                            v3 = var5_3;
                            v4 = var9_4++;
                            v5 = ((long)var12_8[0] & 255L) << 56 | ((long)var12_8[1] & 255L) << 48 | ((long)var12_8[2] & 255L) << 40 | ((long)var12_8[3] & 255L) << 32 | ((long)var12_8[4] & 255L) << 24 | ((long)var12_8[5] & 255L) << 16 | ((long)var12_8[6] & 255L) << 8 | (long)var12_8[7] & 255L;
                            v6 = 0;
                            break block10;
                            break;
                        }
                        break;
                    }
lbl38:
                    // 1 sources

                    while (true) {
                        v3[v4] = v7;
                        if (var8_7 < var11_6) { /* pseudo: continue */ }
                        break block11;
                        break;
                    }
                }
                var13_9 = v5;
                var15_10 = var6_1.doFinal(new byte[]{(byte)(var13_9 >>> 56), (byte)(var13_9 >>> 48), (byte)(var13_9 >>> 40), (byte)(var13_9 >>> 32), (byte)(var13_9 >>> 24), (byte)(var13_9 >>> 16), (byte)(var13_9 >>> 8), (byte)var13_9});
                v7 = ((long)var15_10[0] & 255L) << 56 | ((long)var15_10[1] & 255L) << 48 | ((long)var15_10[2] & 255L) << 40 | ((long)var15_10[3] & 255L) << 32 | ((long)var15_10[4] & 255L) << 24 | ((long)var15_10[5] & 255L) << 16 | ((long)var15_10[6] & 255L) << 8 | (long)var15_10[7] & 255L;
                switch (v6) {
                    default: {
                        // pseudo: continue;
                    }
                    // pseudo: case 0:
lbl51:
                    // 1 sources

                    // pseudo: continue;
            var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
            v8 = SecretKeyFactory.getInstance("DES");
            byte[] v9 = new byte[8];
            v10 = v9;
            v9[0] = (byte)(var16 >>> 56);
            for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                v10 = v10;
                v10[var1_12] = (byte)(var16 << var1_12 * 8 >>> 56);
            }
            break block12;
lbl63:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        var0_11.init(2, (Key)v8.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
        var2_13 = 7011943261325389529L;
        var4_14 = var0_11.doFinal(new byte[]{(byte)(var2_13 >>> 56), (byte)(var2_13 >>> 48), (byte)(var2_13 >>> 40), (byte)(var2_13 >>> 32), (byte)(var2_13 >>> 24), (byte)(var2_13 >>> 16), (byte)(var2_13 >>> 8), (byte)var2_13});
        // pseudo: while (true)
        jX.c = ((long)var4_14[0] & 255L) << 56 | ((long)var4_14[1] & 255L) << 48 | ((long)var4_14[2] & 255L) << 40 | ((long)var4_14[3] & 255L) << 32 | ((long)var4_14[4] & 255L) << 24 | ((long)var4_14[5] & 255L) << 16 | ((long)var4_14[6] & 255L) << 8 | (long)var4_14[7] & 255L;
        v11 = new Class[(int)var5_3[7]];
        v11[0] = ArmorStandItem.class;
        v11[1] = AxeItem.class;
        v11[2] = BlockItem.class;
        v11[3] = BoneMealItem.class;
        v11[4] = CompassItem.class;
        v11[5] = DebugStickItem.class;
        v11[(int)var5_3[11]] = HangingEntityItem.class;
        v11[(int)var5_3[6]] = EndCrystalItem.class;
        v11[(int)var5_3[9]] = EnderEyeItem.class;
        v11[(int)var5_3[17]] = MapItem.class;
        v11[(int)var5_3[2]] = FireChargeItem.class;
        v11[(int)var5_3[8]] = FireworkRocketItem.class;
        v11[(int)var5_3[12]] = FlintAndSteelItem.class;
        v11[(int)var5_3[1]] = HoeItem.class;
        v11[(int)var5_3[10]] = HoneycombItem.class;
        v11[(int)var5_3[4]] = LeadItem.class;
        v11[(int)var5_3[15]] = MinecartItem.class;
        v11[(int)var5_3[3]] = SolidBucketItem.class;
        v11[(int)var5_3[13]] = ShearsItem.class;
        v11[(int)var5_3[16]] = ShovelItem.class;
        v11[(int)var5_3[5]] = SpawnEggItem.class;
        v11[(int)var5_3[0]] = WritableBookItem.class;
        v11[(int)var5_3[14]] = WrittenBookItem.class;
        jX.a = Arrays.asList(v11);
    }

}
}
}
}
