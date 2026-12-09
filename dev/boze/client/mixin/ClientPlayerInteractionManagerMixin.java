/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import dev.boze.client.Boze;
import dev.boze.client.StringDecryptor;
import dev.boze.client.f7;
import dev.boze.client.f8;
import dev.boze.client.g0;
import dev.boze.client.gZ;
import dev.boze.client.gp_;
import dev.boze.client.gq_;
import dev.boze.client.l4;
import dev.boze.client.lL;
import dev.boze.client.lV;
import dev.boze.client.lt_;
import dev.boze.client.mD;
import dev.boze.client.mq_;
import dev.boze.client.my_;
import dev.boze.client.tB;
import dev.boze.client.tO;
import dev.boze.client.tW;
import dev.boze.client.u9;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={MultiPlayerGameMode.class})
public abstract class ClientPlayerInteractionManagerMixin {
    @Shadow
    private int destroyDelay;
    @Shadow
    private float destroyProgress;
    @Shadow
    @Final
    private Minecraft minecraft;
    private static final long a = 81755767804544L;

    @Shadow
    public abstract void ensureHasSentCarriedItem();

    @Inject(method={"useItemOn"}, at={@At(value="HEAD")})
    private void onInteractBlock(LocalPlayer localPlayer, InteractionHand interactionHand, BlockHitResult blockHitResult, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x3BAD91B33F25L;
        long l10 = l ^ 0x2023EDE1A5A4L;
        try {
            if (lL.x.m(new Object[0])) {
                Object[] objectArray = new Object[3];
                objectArray[2] = blockHitResult;
                objectArray[1] = interactionHand;
                objectArray[0] = l10;
                StringDecryptor.a("\u00fd", (Object)lL.x, (Object)objectArray, (long)-6243271433045856484L, (long)l);
            }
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
    @Redirect(method={"tick"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;ensureHasSentCarriedItem()V"))
    private void onTickSyncSelectedSlot(MultiPlayerGameMode multiPlayerGameMode) {
        long l = a ^ 0x2C233B7379BEL;
        long l10 = l ^ 0x5ADD1BA52676L;
        try {
            if (this.minecraft.player == null) return;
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
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (tB.c(objectArray)) return;
        }
        this.ensureHasSentCarriedItem();
    }

    @Redirect(method={"continueDestroyBlock"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;ensureHasSentCarriedItem()V"))
    private void onBlockBreakingSyncSelectedSlot(MultiPlayerGameMode multiPlayerGameMode) {
        long l = a ^ 0x4738BCBFA964L;
        long l10 = l ^ 0x31C69C69F6ACL;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (!tB.c(objectArray)) {
                this.ensureHasSentCarriedItem();
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Redirect(method={"useItemOn"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;ensureHasSentCarriedItem()V"))
    private void onInteractBlockSyncSelectedSlot(MultiPlayerGameMode multiPlayerGameMode) {
        long l = a ^ 0x4756586E1730L;
        long l10 = l ^ 0x31A878B848F8L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (!tB.c(objectArray)) {
                this.ensureHasSentCarriedItem();
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Redirect(method={"useItem"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;ensureHasSentCarriedItem()V"))
    private void onInteractItemSyncSelectedSlot(MultiPlayerGameMode multiPlayerGameMode) {
        long l = a ^ 0x13459CEA729FL;
        long l10 = l ^ 0x65BBBC3C2D57L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (!tB.c(objectArray)) {
                this.ensureHasSentCarriedItem();
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Inject(method={"useItem"}, at={@At(value="HEAD")})
    public void onInteract(Player player, InteractionHand interactionHand, CallbackInfoReturnable callbackInfoReturnable) {
        my_.y = true;
    }

    @Inject(method={"stopDestroyBlock"}, at={@At(value="HEAD")}, cancellable=true)
    private void onCancelBlockBreaking(CallbackInfo callbackInfo) {
        if (u9.a) {
            callbackInfo.cancel();
        }
    }

    @Inject(method={"useItem"}, at={@At(value="RETURN")})
    public void onInteractPost(Player player, InteractionHand interactionHand, CallbackInfoReturnable callbackInfoReturnable) {
        my_.y = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"releaseUsingItem"}, at={@At(value="HEAD")}, cancellable=true)
    private void onStoppedUsingItemInject(Player player, CallbackInfo callbackInfo) {
        long l = a ^ 0x64842FCDD48EL;
        long l10 = l ^ 0x42338DCB698L;
        try {
            if (player != Minecraft.getInstance().player) return;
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
                    try {
                        throw new RuntimeException(matchException3);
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
            }
        }
        {
            if (!my_.x.m(new Object[0])) return;
            if (my_.x.b()) return;
        }
        if (my_.x.K.a() == false) return;
        Object[] objectArray = new Object[2];
        objectArray[1] = player.getItemInHand(player.getUsedItemHand());
        objectArray[0] = l10;
        if (!tO.a(objectArray)) return;
        this.ensureHasSentCarriedItem();
        player.releaseUsingItem();
        callbackInfo.cancel();
    }

    @Inject(method={"startDestroyBlock"}, at={@At(value="HEAD")}, cancellable=true)
    private void onAttackBlock(BlockPos blockPos, Direction direction, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x1B00C2AD5C51L;
        long l10 = l ^ 0x6CFECB6FD5F3L;
        Object[] objectArray = new Object[6];
        objectArray[5] = true;
        objectArray[4] = Float.valueOf(this.destroyProgress);
        objectArray[3] = l10;
        objectArray[2] = this.destroyDelay;
        objectArray[1] = direction;
        objectArray[0] = blockPos;
        gq_ gq_2 = gq_.a(objectArray);
        try {
            Boze.d.post(gq_2);
            this.destroyDelay = gq_2.a(new Object[0]);
            this.destroyProgress = gq_2.a(new Object[0]);
            if (gq_2.a(new Object[0])) {
                callbackInfoReturnable.setReturnValue(false);
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Redirect(method={"destroyBlock"}, at=@At(value="INVOKE", target="Lnet/minecraft/world/level/block/state/BlockState;isAir()Z"))
    private boolean onBreakBlockIsAir(BlockState blockState) {
        long l = a ^ 0x7152E86539E1L;
        try {
            if (!mD.x.m(new Object[0])) return blockState.isAir();
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        if (!mD.x.z.a().booleanValue()) return blockState.isAir();
        return true;
    }

    @Inject(method={"startDestroyBlock"}, at={@At(value="RETURN")})
    private void onAttackBlockPost(BlockPos blockPos, Direction direction, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x4B13915C3A0FL;
        long l10 = l ^ 0xA0E10B2326BL;
        Object[] objectArray = new Object[5];
        objectArray[4] = Float.valueOf(this.destroyProgress);
        objectArray[3] = l10;
        objectArray[2] = this.destroyDelay;
        objectArray[1] = direction;
        objectArray[0] = blockPos;
        gp_ gp_2 = gp_.a(objectArray);
        Boze.d.post(gp_2);
    }

    @Inject(method={"continueDestroyBlock"}, at={@At(value="HEAD")}, cancellable=true)
    private void onUpdateBlockBreakingProgress(BlockPos blockPos, Direction direction, CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l10 = l = a ^ 0x5BBC8A9AA0B1L;
        long l11 = l10 ^ 0x67737098D508L;
        long l12 = l10 ^ 0x2C4283582913L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        lt_.x.b(objectArray);
        lt_.x.N.a(new Object[0]);
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = false;
        objectArray2[4] = Float.valueOf(this.destroyProgress);
        objectArray2[3] = l12;
        objectArray2[2] = this.destroyDelay;
        objectArray2[1] = direction;
        objectArray2[0] = blockPos;
        gq_ gq_2 = gq_.a(objectArray2);
        try {
            Boze.d.post(gq_2);
            this.destroyDelay = gq_2.a(new Object[0]);
            this.destroyProgress = gq_2.a(new Object[0]);
            if (gq_2.a(new Object[0])) {
                callbackInfoReturnable.setReturnValue(false);
                return;
            }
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
    @Inject(method={"hasMissTime"}, at={@At(value="HEAD")}, cancellable=true)
    private void onDoAttack(CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x516270EF04BEL;
        try {
            if (!l4.x.m(new Object[0])) return;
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
                    try {
                        throw new RuntimeException(matchException3);
                    }
                    catch (MatchException matchException4) {
                        try {
                            throw new RuntimeException(matchException4);
                        }
                        catch (MatchException matchException5) {
                            try {
                                throw new RuntimeException(matchException5);
                            }
                            catch (MatchException matchException6) {
                                throw new RuntimeException(matchException6);
                            }
                        }
                    }
                }
            }
        }
        {
            if (!l4.x.a(new Object[0])) return;
            if (!lV.x.m(new Object[0])) return;
        }
        if (lV.x.z.a() == false) return;
        if (lV.x.B.a() == false) return;
        if (!this.minecraft.options.keyAttack.isDown()) return;
        callbackInfoReturnable.setReturnValue(false);
    }

    @Inject(method={"continueDestroyBlock"}, at={@At(value="RETURN")})
    private void onUpdateBlockBreakingProgressPost(BlockPos blockPos, Direction direction, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x294FA89428CDL;
        long l10 = l ^ 0x6852297A20A9L;
        Object[] objectArray = new Object[5];
        objectArray[4] = Float.valueOf(this.destroyProgress);
        objectArray[3] = l10;
        objectArray[2] = this.destroyDelay;
        objectArray[1] = direction;
        objectArray[0] = blockPos;
        gp_ gp_2 = gp_.a(objectArray);
        Boze.d.post(gp_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Redirect(method={"continueDestroyBlock"}, at=@At(value="INVOKE", target="Lnet/minecraft/world/level/block/state/BlockState;getDestroyProgress(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;)F"))
    private float onUpdateBlockBreakingProgress(BlockState blockState, Player player, BlockGetter blockGetter, BlockPos blockPos) {
        block14: {
            long l;
            long l10;
            long l11;
            block13: {
                long l12 = l11 = a ^ 0x5ABE8EC50D3BL;
                l10 = l12 ^ 0x54572B64346CL;
                l = l12 ^ 0x40C2C6E771D2L;
                try {
                    if (!mq_.x.m(new Object[0])) break block13;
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
                    if (mq_.x.W == -1) break block13;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = player.getInventory().getItem(mq_.x.W);
                objectArray[1] = l10;
                objectArray[0] = blockPos;
                return Math.max(tW.a(objectArray), blockState.getDestroyProgress(player, blockGetter, blockPos));
            }
            try {
                if (!lL.x.m(new Object[0])) break block14;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException3) {
                    try {
                        throw new RuntimeException(matchException3);
                    }
                    catch (MatchException matchException4) {
                        throw new RuntimeException(matchException4);
                    }
                }
            }
            {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                if (StringDecryptor.a("\u00fd", (Object)lL.x, (Object)objectArray, (long)-7344649313458593922L, (long)l11) == false || StringDecryptor.a("\u00fd", (Object)lL.x, (Object)new Object[0], (long)-7441016212474209006L, (long)l11) == -1) break block14;
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = player.getInventory().getItem((int)StringDecryptor.a("\u00fd", (Object)lL.x, (Object)new Object[0], (long)-7441016212474209006L, (long)l11));
            objectArray[1] = l10;
            objectArray[0] = blockPos;
            return Math.max(tW.a(objectArray), blockState.getDestroyProgress(player, blockGetter, blockPos));
        }
        return blockState.getDestroyProgress(player, blockGetter, blockPos);
    }

    @Inject(method={"destroyBlock"}, at={@At(value="HEAD")})
    private void boze$onBreakBlockHead(BlockPos blockPos, CallbackInfoReturnable callbackInfoReturnable) {
        if (this.minecraft.level == null || this.minecraft.player == null) {
            return;
        }
        BlockState blockState = this.minecraft.level.getBlockState(blockPos);
        if (blockState.isAir()) {
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = blockState;
        objectArray[0] = blockPos;
        Boze.d.post(gZ.a(objectArray));
    }

    @Inject(method={"useItemOn"}, at={@At(value="RETURN")})
    private void boze$onInteractBlockReturn(LocalPlayer localPlayer, InteractionHand interactionHand, BlockHitResult blockHitResult, CallbackInfoReturnable callbackInfoReturnable) {
        InteractionResult interactionResult = (InteractionResult)callbackInfoReturnable.getReturnValue();
        if (interactionResult == null || !interactionResult.consumesAction()) {
            return;
        }
        if (this.minecraft.level == null) {
            return;
        }
        ItemStack itemStack = localPlayer.getItemInHand(interactionHand);
        Object object = itemStack.getItem();
        if (!(object instanceof BlockItem)) {
            return;
        }
        BlockItem blockItem = (BlockItem)object;
        object = blockHitResult.getBlockPos();
        BlockState blockState = this.minecraft.level.getBlockState((BlockPos)object);
        Object object2 = blockState.canBeReplaced() ? object : ((BlockPos)object).relative(blockHitResult.getDirection());
        BlockState blockState2 = blockItem.getBlock().defaultBlockState();
        Object[] objectArray = new Object[2];
        objectArray[1] = blockState2;
        objectArray[0] = object2;
        Boze.d.post(g0.a(objectArray));
    }

    @Inject(method={"attack"}, at={@At(value="HEAD")}, cancellable=true)
    private void onAttackEntityPre(Player player, Entity entity, CallbackInfo callbackInfo) {
        if (Boze.d.post(f8.a(new Object[]{entity})).a(new Object[0])) {
            callbackInfo.cancel();
        }
    }

    @Inject(method={"attack"}, at={@At(value="TAIL")}, cancellable=true)
    private void onAttackEntityPost(Player player, Entity entity, CallbackInfo callbackInfo) {
        if (Boze.d.post(f7.a(new Object[]{entity})).a(new Object[0])) {
            callbackInfo.cancel();
        }
    }
}

