/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.boze.api.BozeInstance;
import dev.boze.api.event.EventTick$Post;
import dev.boze.api.event.EventTick$Pre;
import dev.boze.client.Boze;
import dev.boze.client.Module;
import dev.boze.client.RotationManager;
import dev.boze.client.StringDecryptor;
import dev.boze.client.f3;
import dev.boze.client.gE;
import dev.boze.client.gr_;
import dev.boze.client.gt_;
import dev.boze.client.jE;
import dev.boze.client.jk_;
import dev.boze.client.jo_;
import dev.boze.client.jr_;
import dev.boze.client.kO;
import dev.boze.client.kd_;
import dev.boze.client.ko_;
import dev.boze.client.l4;
import dev.boze.client.lL;
import dev.boze.client.lV;
import dev.boze.client.lc_;
import dev.boze.client.lg_;
import dev.boze.client.mC;
import dev.boze.client.mD;
import dev.boze.client.mE;
import dev.boze.client.mZ;
import dev.boze.client.mk_;
import dev.boze.client.p5;
import dev.boze.client.p9;
import dev.boze.client.q7;
import dev.boze.client.qA;
import dev.boze.client.qB;
import dev.boze.client.qC;
import dev.boze.client.qE;
import dev.boze.client.qN;
import dev.boze.client.qO;
import dev.boze.client.qR;
import dev.boze.client.qn_;
import dev.boze.client.r1;
import dev.boze.client.r2;
import dev.boze.client.tB;
import dev.boze.client.wE;
import java.io.File;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.main.GameConfig;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={Minecraft.class})
public abstract class MinecraftClientMixin
implements jo_ {
    @Shadow
    @Nullable
    public MultiPlayerGameMode gameMode;
    @Shadow
    @Nullable
    public LocalPlayer player;
    @Shadow
    @Nullable
    public HitResult hitResult;
    @Shadow
    @Nullable
    public Entity crosshairPickEntity;
    @Shadow
    @Nullable
    public ClientLevel level;
    @Shadow
    @Final
    public Options options;
    @Shadow
    private int rightClickDelay;
    private static final long a = 48945554164422L;
    private static final long b;

    @Override
    @Invoker(value="startAttack")
    public abstract boolean hardness$attack();

    @Override
    @Invoker(value="startUseItem")
    public abstract void hardness$use();

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"pick"}, at={@At(value="HEAD")}, cancellable=true)
    private void updateCrosshairTarget$HEAD(CallbackInfo callbackInfo) {
        long l = a ^ 0x7F31EE1A2095L;
        try {
            if (!mk_.x.m(new Object[0])) return;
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
            if (!mk_.x.H) return;
        }
        callbackInfo.cancel();
        this.hitResult = wE.a;
        this.crosshairPickEntity = null;
    }

    @Inject(method={"<init>"}, at={@At(value="FIELD", target="Lnet/minecraft/client/Minecraft;instance:Lnet/minecraft/client/Minecraft;")})
    public void onInitPre(GameConfig gameConfig, CallbackInfo callbackInfo) {
        long l;
        long l10 = l = a ^ 0x45B4F6ED8F95L;
        long l11 = l10 ^ 0x1D263E0CE574L;
        long l12 = l10 ^ 0x595236CDECEL;
        Boze.c = new File(gameConfig.location.gameDirectory, "boze");
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        jr_.a(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        jE.a(objectArray2);
    }

    @Inject(method={"<init>"}, at={@At(value="TAIL")})
    public void onInit(GameConfig gameConfig, CallbackInfo callbackInfo) {
        long l = a ^ 0x744A57A2F4BCL;
        long l10 = l ^ 0x5D3061BB2BD7L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        new Boze().a(objectArray);
    }

    @Inject(method={"isWindowActive"}, at={@At(value="HEAD")}, cancellable=true)
    private void onIsWindowFocused(CallbackInfoReturnable callbackInfoReturnable) {
        if (lc_.x.F.a().booleanValue()) {
            callbackInfoReturnable.setReturnValue(true);
        }
    }

    @Redirect(method={"continueAttack"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/player/LocalPlayer;isUsingItem()Z"))
    private boolean onIsUsingItemBlockBreaking(LocalPlayer localPlayer) {
        long l = a ^ 0x5E2E94C18676L;
        try {
            if (mE.x.m(new Object[0])) {
                return false;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return localPlayer.isUsingItem();
    }

    @Redirect(method={"startUseItem"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;isDestroying()Z"))
    private boolean onIsBreakingBlockItemUse(MultiPlayerGameMode multiPlayerGameMode) {
        long l = a ^ 0x2D23EA0A1C99L;
        try {
            if (mE.x.m(new Object[0])) {
                return false;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return multiPlayerGameMode.isDestroying();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"pickBlockOrEntity"}, at={@At(value="HEAD")}, cancellable=true)
    private void onItemPick(CallbackInfo callbackInfo) {
        long l = a ^ 0x57461BE42D06L;
        try {
            if (!mC.x.m(new Object[0])) return;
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
            if (mC.x.B.a() == false) return;
        }
        callbackInfo.cancel();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"disconnectFromWorld(Lnet/minecraft/network/chat/Component;)V"}, at={@At(value="HEAD")})
    private void disconnect$HEAD(CallbackInfo callbackInfo) {
        long l;
        long l10 = l = a ^ 0x5E7EAB9DFC99L;
        long l11 = l10 ^ 0x2EB7AD4DBA47L;
        long l12 = l10 ^ 0x282AB2AE905EL;
        try {
            if (lg_.x.L.a() == false) return;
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
            objectArray[0] = l12;
            if (lc_.x.b(objectArray)) return;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l11;
            if (!r1.a(objectArray2)) return;
        }
        this.player.connection.send(new ServerboundSetCarriedItemPacket((int)b));
    }

    @ModifyExpressionValue(method={"tick"}, at={@At(value="FIELD", target="Lnet/minecraft/client/Minecraft;rightClickDelay:I", ordinal=0)})
    private int tick$freezeItemUseCooldown(int n) {
        if (r2.s) {
            return 0;
        }
        return n;
    }

    @Inject(method={"tick"}, at={@At(value="HEAD")})
    private void tick(CallbackInfo callbackInfo) {
        long l;
        long l10 = l = a ^ 0xABEBF8E85D6L;
        long l11 = l10 ^ 0x6C08C96580F7L;
        long l12 = l10 ^ 0x789B4039C0E6L;
        long l13 = l10 ^ 0x165410A75969L;
        long l14 = l10 ^ 0x2BC6ABDCA7D8L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l14;
            jk_.b(objectArray);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l12;
            mZ.x.a(objectArray2);
            if (this.player != null) {
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l11;
                tB.c(objectArray3);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l13;
        RotationManager.a.a(objectArray);
        Boze.d.post(gr_.a(new Object[0]));
        EventTick$Pre eventTick$Pre = EventTick$Pre.get();
        BozeInstance.INSTANCE.post(eventTick$Pre);
    }

    @Inject(method={"tick"}, at={@At(value="TAIL")})
    private void tickPost(CallbackInfo callbackInfo) {
        Boze.d.post(gt_.a(new Object[0]));
        EventTick$Post eventTick$Post = EventTick$Post.get();
        BozeInstance.INSTANCE.post(eventTick$Post);
        r2.s = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"startAttack"}, at={@At(value="HEAD")}, cancellable=true)
    private void onDoAttack(CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0xC8BAE1A2C63L;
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
                                try {
                                    throw new RuntimeException(matchException6);
                                }
                                catch (MatchException matchException7) {
                                    try {
                                        throw new RuntimeException(matchException7);
                                    }
                                    catch (MatchException matchException8) {
                                        throw new RuntimeException(matchException8);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        {
            if (!l4.x.a(new Object[0])) return;
            if (this.hitResult == null) return;
        }
        if (this.hitResult.getType() != HitResult.Type.MISS) return;
        if (lV.x.m(new Object[0]) && lV.x.z.a().booleanValue() && lV.x.B.a().booleanValue() && this.options.keyAttack.isDown()) {
            return;
        }
        callbackInfoReturnable.setReturnValue(false);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"startAttack"}, at={@At(value="HEAD")})
    private void doAttack$swapBack(CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l10 = l = a ^ 0x72DC6A5C4741L;
        long l11 = l10 ^ 0x62FD73AB00CFL;
        long l12 = l10 ^ 0x2F88EEF0CBA2L;
        try {
            if (this.player == null) return;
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
            objectArray[0] = l11;
            if (!tB.c(objectArray)) return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        tB.p(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"startUseItem"}, at={@At(value="HEAD")})
    private void doItemUse$swapBack(CallbackInfo callbackInfo) {
        block7: {
            long l;
            block8: {
                long l10;
                long l11 = l10 = a ^ 0x7C09ED0A2007L;
                long l12 = l11 ^ 0x77A93C331AA3L;
                long l13 = l11 ^ 0x6C28F4FD6789L;
                l = l11 ^ 0x215D69A6ACE4L;
                try {
                    if (this.player == null) return;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l13;
                    if (!tB.c(objectArray)) break block7;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                Module module = tB.a(objectArray);
                try {
                    if (module == null) break block8;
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
                    if (!module.q) break block8;
                }
                tB.o(new Object[0]);
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            tB.p(objectArray);
            return;
        }
        tB.o(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"continueAttack"}, at={@At(value="HEAD")})
    private void handleBlockBreaking$swapBack(boolean bl, CallbackInfo callbackInfo) {
        long l;
        long l10 = l = a ^ 0x730283C966D5L;
        long l11 = l10 ^ 0x550ACE59B7B2L;
        long l12 = l10 ^ 0x5CE3F9895C0AL;
        long l13 = l10 ^ 0x2E560765EA36L;
        long l14 = l10 ^ 0xFA1F2CA027AL;
        try {
            if (!bl) return;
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
            if (this.player == null) return;
            Object[] objectArray = new Object[1];
            objectArray[0] = l11;
            if (!tB.k(objectArray)) return;
        }
        if (lL.x.m(new Object[0])) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l14;
            if (StringDecryptor.a("\u00fd", (Object)lL.x, (Object)objectArray, (long)-1604724851848336170L, (long)l) != false) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l12;
                if (StringDecryptor.a("\u00fd", (Object)lL.x, (Object)objectArray2, (long)-1480309503657378008L, (long)l) != false) return;
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l13;
        tB.p(objectArray);
    }

    @Inject(method={"handleKeybinds"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/player/LocalPlayer;isUsingItem()Z")}, slice={@Slice(to=@At(value="INVOKE", target="Lnet/minecraft/client/Minecraft;startAttack()Z"))})
    public void onHandleInputEvents(CallbackInfo callbackInfo) {
        long l = a ^ 0x77415D9ABDACL;
        long l10 = l ^ 0xA2979B98DE0L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        RotationManager.a.b(objectArray);
    }

    @Inject(method={"handleKeybinds"}, at={@At(value="HEAD")}, cancellable=true)
    public void onHandleInputEventsHead(CallbackInfo callbackInfo) {
        if (r2.s) {
            callbackInfo.cancel();
            return;
        }
        gE gE2 = gE.a(new Object[0]);
        Boze.d.post(gE2);
    }

    @Inject(method={"runTick"}, at={@At(value="HEAD")})
    public void renderPre(boolean bl, CallbackInfo callbackInfo) {
        p9.b = System.nanoTime();
    }

    @Inject(method={"runTick"}, at={@At(value="TAIL")})
    private void renderPost(boolean bl, CallbackInfo callbackInfo) {
        long l = a ^ 0x7C9445280E8L;
        long l10 = l ^ 0x771199B2C3AEL;
        p9.a = (double)(System.nanoTime() - p9.b) / 1000000.0;
        StringDecryptor.a("\u00fd", (Object)kO.S, (Object)new Object[0], (long)888759751260893313L, (long)l);
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        StringDecryptor.a("\u00fd", (Object)ko_.U, (Object)objectArray, (long)1131006301601872937L, (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @ModifyExpressionValue(method={"continueAttack"}, at={@At(value="FIELD", target="Lnet/minecraft/client/Minecraft;missTime:I", ordinal=1)})
    private int handleBlockBreaking$attackCooldown(int n) {
        long l = a ^ 0x278D14D61DC8L;
        try {
            if (!mD.x.m(new Object[0])) return n;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        if (!mD.x.y.a().booleanValue()) return n;
        return 0;
    }

    @Inject(method={"renderFrame"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/LevelRenderer;endFrame()V", shift=At.Shift.AFTER)})
    private void onFlipFrame(boolean bl, CallbackInfo callbackInfo) {
        long l;
        long l10 = l = a ^ 0x71A558D8173FL;
        long l11 = l10 ^ 0x7CF2932923EDL;
        long l12 = l10 ^ 0x1BD38C7918E2L;
        Boze.d.post(f3.a(new Object[0]));
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        kd_.x.a(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        p5.a(objectArray2);
        q7.p(new Object[0]);
        qn_.a(new Object[0]);
        qB.a(new Object[0]);
        qA.a(new Object[0]);
        qN.a(new Object[0]);
        qE.f(new Object[0]);
        qC.m(new Object[0]);
        qO.a(new Object[0]);
        qR.a(new Object[0]);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x31DB19028875L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 7121606046299404663L;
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

