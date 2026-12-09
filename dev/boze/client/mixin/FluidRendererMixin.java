/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.boze.client.StringDecryptor;
import dev.boze.client.n9;
import dev.boze.client.nX;
import dev.boze.client.n_;
import dev.boze.client.ob_;
import dev.boze.client.qt_;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.FluidRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={FluidRenderer.class})
public abstract class FluidRendererMixin {
    @Unique
    private boolean boze$isLava;
    private static final long a = 76603834426764L;
    private static final long b;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"tesselate"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRender(BlockAndTintGetter blockAndTintGetter, BlockPos blockPos, FluidRenderer.Output output, BlockState blockState, FluidState fluidState, CallbackInfo callbackInfo) {
        boolean bl;
        block27: {
            block25: {
                boolean bl2;
                block26: {
                    block24: {
                        long l;
                        block23: {
                            long l10 = a ^ 0x4D4BCBB95242L;
                            l = l10 ^ 0x76FEF0C366E6L;
                            nX nX2 = nX.x;
                            try {
                                if (!nX2.m(new Object[0]) || StringDecryptor.a("\u00fd", (Object)nX2, (Object)new Object[]{fluidState.createLegacyBlock().getBlock()}, (long)-5710638392232232812L, (long)l10) == false) break block23;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            Vec3 vec3 = new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5);
                            try {
                                if (Minecraft.getInstance().player == null) break block23;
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
                                if (!(Minecraft.getInstance().player.getEyePosition().distanceToSqr(vec3) <= (double)(nX2.C.a(new Object[0]) * nX2.C.a(new Object[0])))) break block23;
                            }
                            nX2.J.add(new BlockPos(blockPos));
                        }
                        try {
                            if (!n_.x.m(new Object[0])) break block24;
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
                            Object[] objectArray = new Object[2];
                            objectArray[1] = fluidState.createLegacyBlock().getBlock();
                            objectArray[0] = l;
                            if (n_.x.b(objectArray)) break block24;
                        }
                        bl2 = true;
                        break block26;
                    }
                    bl2 = false;
                }
                boolean bl3 = bl2;
                try {
                    if (bl3) {
                        callbackInfo.cancel();
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    FluidRendererMixin fluidRendererMixin = this;
                    if (!n9.x.m(new Object[0])) break block25;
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
                    if (!n9.x.ac.a().booleanValue() || !fluidState.is(FluidTags.LAVA)) break block25;
                }
                bl = true;
                break block27;
            }
            bl = false;
        }
        fluidRendererMixin.boze$isLava = bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @WrapOperation(method={"tesselate"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/block/FluidRenderer;isFaceOccludedByNeighbor(Lnet/minecraft/core/Direction;FLnet/minecraft/world/level/block/state/BlockState;)Z")})
    private boolean tesselate$isFaceOccludedByNeighbor(Direction direction, float f, BlockState blockState, Operation operation, @Local(argsOnly=true) FluidState fluidState) {
        long l = a ^ 0x17753DD2E632L;
        long l10 = l ^ 0x2CC006A8D296L;
        try {
            if (!n_.x.m(new Object[0])) return (Boolean)operation.call(direction, Float.valueOf(f), blockState);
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
        objectArray[1] = fluidState.createLegacyBlock().getBlock();
        objectArray[0] = l10;
        if (!n_.x.b(objectArray)) return (Boolean)operation.call(direction, Float.valueOf(f), blockState);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @ModifyArg(method={"tesselate"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/renderer/block/FluidRenderer;addFace(Lcom/mojang/blaze3d/vertex/VertexConsumer;FFFFFFFFFFFFFFFFFFFFIIZ)V"), index=23)
    private boolean tesselate$underwaterBackFace(boolean bl, @Local(argsOnly=true) FluidState fluidState) {
        long l = a ^ 0x567725361735L;
        long l10 = l ^ 0x7ABA7FF1F8ECL;
        try {
            if (!bl) return false;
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
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (!ob_.H(objectArray)) return true;
            if (fluidState.is(FluidTags.WATER)) return false;
        }
        return true;
    }

    @Inject(method={"vertex"}, at={@At(value="HEAD")}, cancellable=true)
    private void onVertex(VertexConsumer vertexConsumer, float f, float f5, float f10, int n, float f11, float f12, int n10, CallbackInfo callbackInfo) {
        long l = a ^ 0x79A0F3C29AD3L;
        long l10 = l ^ 0x2D3CC8FC374L;
        if (this.boze$isLava) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            qt_ qt_2 = n9.x.ad.a((Object[])new Object[0]).b.a(objectArray);
            this.setLavaTint(vertexConsumer, f, f5, f10, qt_2.d, qt_2.e, qt_2.f, f11, f12, n10);
            callbackInfo.cancel();
        }
    }

    @Unique
    private void setLavaTint(VertexConsumer vertexConsumer, float f, float f5, float f10, int n, int n10, int n11, float f11, float f12, int n12) {
        vertexConsumer.addVertex(f, f5, f10).setColor(n, n10, n11, (int)b).setUv(f11, f12).setLight(n12).setNormal(0.0f, 1.0f, 0.0f);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x47581AB7D86L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -6157332357077722751L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

