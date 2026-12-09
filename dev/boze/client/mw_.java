/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import dev.boze.client.BooleanOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.b8;
import dev.boze.client.bW;
import dev.boze.client.dJ;
import dev.boze.client.f0;
import dev.boze.client.f1;
import dev.boze.client.fW;
import dev.boze.client.g1;
import dev.boze.client.gr_;
import dev.boze.client.gs_;
import dev.boze.client.lm_;
import dev.boze.client.ls_;
import dev.boze.client.mixin.PlayerEntityAccessor;
import dev.boze.client.r1;
import dev.boze.client.rI;
import dev.boze.client.s9;
import dev.boze.client.tf_;
import dev.boze.client.tl_;
import dev.boze.client.vc_;
import dev.boze.client.wu;
import dev.boze.client.wv;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.BiFunction;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.core.SectionPos;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class mw_
extends Module {
    public static final mw_ x;
    public final ModeOption y;
    public final BooleanOption z;
    public final BooleanOption A;
    private final rI B;
    public final List C;
    public final Timer D;
    public wu E;
    public int F;
    private static final long G;
    private static final Map J;

    public mw_() {
        long l;
        long l10 = l = G ^ 0x4AADB5BC9F70L;
        long l11 = l10 ^ 0x2A2698FEACB9L;
        long l12 = l10 ^ 0x2D42C5776251L;
        super("FakePlayer", "Spawns a fake player", ModuleCategory.Misc, l12);
        this.y = new ModeOption("Command", bW.Spawn, "Mode to use for .fakeplayer command\n - Spawn: Spawns fakeplayer at current location\n - Toggle: Toggles module on/off\n");
        this.z = new BooleanOption("Move", false, "Move the player along path");
        this.A = new BooleanOption("Loop", true, "Loop the path");
        this.B = new rI(l11, "Record", tl_.a(new Object[0]), "Bind to record path", (Option)this.z);
        this.C = new ArrayList();
        this.D = new Timer();
        this.E = null;
        this.p = true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        Object object;
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x2A7E026F71B0L;
        long l12 = l10 ^ 0x4EA90723DB18L;
        long l13 = l10 ^ 0x76D0E59DC888L;
        long l14 = l10 ^ 0x6AFAE32E60B6L;
        CallSite callSite = StringDecryptor.a("r", (long)-511214563244721464L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        boolean bl = r1.b(objectArray2);
        if (callSite != null) {
            block11: {
                try {
                    if (bl) break block11;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l14;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-551922844744527074L, (long)l);
                return;
            }
            bl = this.C.isEmpty();
        }
        if (!bl) {
            object = ((tf_)this.C.getFirst()).a(new Object[0]);
            int n = SectionPos.blockToSectionCoord((int)((Vec3)object).x);
            int n10 = SectionPos.blockToSectionCoord((int)((Vec3)object).z);
            if (!mw_.l.level.getChunkSource().hasChunk(n, n10)) {
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l13;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-413704704673456907L, (long)l);
            }
        }
        object = new GameProfile(new UUID(1L, 1L), "FakePlayer");
        this.F = 0;
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = wv::new;
        objectArray5[1] = l12;
        objectArray5[0] = object;
        this.E = (wu)((Object)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-376805827942203509L, (long)l));
    }

    @Override
    public void l() {
        block4: {
            long l = G ^ 0x64A907003D6DL;
            long l10 = l ^ 0x28CC25FECD98L;
            String string = b8.b();
            try {
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    if (r1.a(objectArray)) break block4;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        mw_.l.level.removeEntity(this.E.getId(), Entity.RemovalReason.DISCARDED);
        this.E = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(f0 f02) {
        long l = G ^ 0x1A5589327F7EL;
        long l10 = l ^ 0x4C4239EF35CFL;
        try {
            Object[] objectArray = new Object[3];
            objectArray[2] = f02.d;
            objectArray[1] = true;
            objectArray[0] = l10;
            if (!this.B.a(new Object[0]).b(objectArray)) return;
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
            if (f02.g != dJ.Press) return;
            if (mw_.l.gui.screen() != null) return;
        }
        this.C.clear();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(f1 f12) {
        long l = G ^ 0x4FC018A4EBA2L;
        long l10 = l ^ 0x19D7A879A113L;
        try {
            Object[] objectArray = new Object[3];
            objectArray[2] = f12.d;
            objectArray[1] = false;
            objectArray[0] = l10;
            if (!this.B.a(new Object[0]).b(objectArray)) return;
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
            if (f12.f != dJ.Press) return;
            if (mw_.l.gui.screen() != null) return;
        }
        this.C.clear();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gr_ gr_2) {
        double d;
        long l;
        long l10;
        block18: {
            block17: {
                boolean bl;
                long l11;
                long l12 = l11 = G ^ 0x7295D1AC2439L;
                long l13 = l12 ^ 0x3EF0F352D4CCL;
                l10 = l12 ^ 0x6EACE8D61AFEL;
                l = l12 ^ 0x25E578392F8AL;
                String string = b8.b();
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l13;
                    bl = r1.a(objectArray);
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
                                throw new RuntimeException(matchException4);
                            }
                        }
                    }
                }
                {
                    if (!bl) break block17;
                    if (this.E != null) break block18;
                }
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            this.a(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l10;
            objectArray2[0] = false;
            this.n(objectArray2);
            return;
        }
        try {
            double d9 = (double)mw_.l.player.distanceTo(this.E) - (double)vc_.a(new Object[0]) * 16.0;
            d = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException5) {
                throw new RuntimeException(matchException5);
            }
        }
        {
            if (d <= 0) return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        this.a(objectArray);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l10;
        objectArray3[0] = false;
        this.n(objectArray3);
    }

    @EventHandler
    private void a(g1 g12) {
        long l = G ^ 0x3CBA0A7C35B7L;
        long l10 = l ^ 0x6BCAA3E93E04L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        this.a(objectArray);
    }

    @EventHandler
    private void a(gs_ gs_2) {
        long l = G ^ 0x58A0DB85E561L;
        long l10 = l ^ 0xFD07210EED2L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        this.a(objectArray);
    }

    private void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = G ^ l) ^ 0x5316103ABBF4L;
        this.C.clear();
        this.F = 0;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = false;
        objectArray2[0] = l10;
        this.z.a(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RotationEvent rotationEvent) {
        tf_ tf_2;
        block49: {
            long l;
            block48: {
                long l10;
                block47: {
                    boolean bl;
                    boolean bl2;
                    block46: {
                        boolean bl3;
                        long l11;
                        long l12 = l11 = G ^ 0x4ED7084427DEL;
                        l10 = l12 ^ 0x5A99939BAB74L;
                        long l13 = l12 ^ 0x733A77D56B8AL;
                        l = l12 ^ 0x19A7A1D12C6DL;
                        String string = b8.b();
                        try {
                            if (rotationEvent.a(new Object[0]) == RotationMode.Grim) {
                                return;
                            }
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        try {
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l13;
                            bl3 = this.B.a(new Object[0]).d(objectArray);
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
                                        throw new RuntimeException(matchException4);
                                    }
                                }
                            }
                        }
                        {
                            if (!bl3 || mw_.l.gui.screen() != null) break block46;
                        }
                        this.C.add(new tf_(mw_.l.player));
                        return;
                    }
                    try {
                        try {
                            if (this.z.a() == false) return;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        bl2 = this.C.isEmpty();
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        try {
                            if (bl2) return;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        bl = lm_.x.m(new Object[0]);
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        try {
                            if (!bl) break block47;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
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
                                    throw new RuntimeException(matchException7);
                                }
                            }
                        }
                    }
                    {
                        if (lm_.x.F >= 0) return;
                    }
                }
                try {
                    if (this.F < this.C.size()) break block48;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException8) {
                        try {
                            throw new RuntimeException(matchException8);
                        }
                        catch (MatchException matchException9) {
                            throw new RuntimeException(matchException9);
                        }
                    }
                }
                {
                    this.F = 0;
                    if (this.A.a().booleanValue()) break block48;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = false;
                objectArray[0] = l10;
                this.z.a(objectArray);
                return;
            }
            tf_2 = (tf_)this.C.get(this.F);
            int n = SectionPos.blockToSectionCoord((int)tf_2.a((Object[])new Object[0]).x);
            int n10 = SectionPos.blockToSectionCoord((int)tf_2.a((Object[])new Object[0]).z);
            try {
                try {
                    if (mw_.l.level.getChunkSource().hasChunk(n, n10)) break block49;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                this.a(objectArray);
                return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        this.E.b = tf_2;
        ++this.F;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(fW var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var2_2 = 0L;
        Object var4_4 = null;
        Object var5_5 = null;
        Object var6_3 = null;
        block61: {
            var2_2 = mw_.G ^ 15284636328434L;
            var6_3 = var1_1.c;
            var4_4 = b8.b();
            try {
                v0 = var6_3;
            }
            catch (MatchException v1) {
                try {
                    throw new RuntimeException(v1);
                }
                catch (MatchException v2) {
                    throw new RuntimeException(v2);
                }
            }
            {
                if (v0 instanceof ServerboundAttackPacket == false) return;
            }
            var5_5 = (ServerboundAttackPacket)var6_3;
            try {
                v3 = this.E.getId();
            }
            catch (MatchException v4) {
                try {
                    throw new RuntimeException(v4);
                }
                catch (MatchException v5) {
                    try {
                        throw new RuntimeException(v5);
                    }
                    catch (MatchException v6) {
                        throw new RuntimeException(v6);
                    }
                }
            }
            {
                if (v3 != var5_5.entityId()) return;
                var1_1.a(new Object[0]);
            }
            try {
                if (ls_.x.m(new Object[0])) break block61;
            }
            catch (MatchException v7) {
                try {
                    throw new RuntimeException(v7);
                }
                catch (MatchException v8) {
                    try {
                        throw new RuntimeException(v8);
                    }
                    catch (MatchException v9) {
                        try {
                            throw new RuntimeException(v9);
                        }
                        catch (MatchException v10) {
                            try {
                                throw new RuntimeException(v10);
                            }
                            catch (MatchException v11) {
                                try {
                                    throw new RuntimeException(v11);
                                }
                                catch (MatchException v12) {
                                    try {
                                        throw new RuntimeException(v12);
                                    }
                                    catch (MatchException v13) {
                                        try {
                                            throw new RuntimeException(v13);
                                        }
                                        catch (MatchException v14) {
                                            try {
                                                throw new RuntimeException(v14);
                                            }
                                            catch (MatchException v15) {
                                                try {
                                                    throw new RuntimeException(v15);
                                                }
                                                catch (MatchException v16) {
                                                    try {
                                                        throw new RuntimeException(v16);
                                                    }
                                                    catch (MatchException v17) {
                                                        try {
                                                            throw new RuntimeException(v17);
                                                        }
                                                        catch (MatchException v18) {
                                                            try {
                                                                throw new RuntimeException(v18);
                                                            }
                                                            catch (MatchException v19) {
                                                                throw new RuntimeException(v19);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            {
                if (mw_.l.player.isSprinting()) { /* pseudo: GOTO lbl_1000 */ }
            }
            cfr_temp_0 = mw_.l.player.fallDistance - 0.0;
            if ((cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1)) <= 0) { /* pseudo: GOTO lbl_1000 */ }
            if (mw_.l.player.onGround()) { /* pseudo: GOTO lbl_1000 */ }
            if (mw_.l.player.isSuppressingSlidingDownLadder()) { /* pseudo: GOTO lbl_1000 */ }
            if (mw_.l.player.isUnderWater()) { /* pseudo: GOTO lbl_1000 */ }
            if (mw_.l.player.isHandsBusy()) { /* pseudo: GOTO lbl_1000 */ }
        }
        mw_.l.level.playSound((Entity)mw_.l.player, mw_.l.player.getX(), mw_.l.player.getY(), mw_.l.player.getZ(), SoundEvents.PLAYER_ATTACK_CRIT, mw_.l.player.getSoundSource(), 1.0f, 1.0f);
        try {
            return;
        }
        catch (MatchException v20) {
            try {
                throw new RuntimeException(v20);
            }
            catch (MatchException v21) {
                throw new RuntimeException(v21);
            }
        }
lbl_1000:
        // 6 sources

        {
            v22 = (cfr_temp_1 = (double)mw_.l.player.getAttackStrengthScale(0.5f) - 0.9) == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
        }
        try {
            if (v22 > 0) {
                mw_.l.level.playSound((Entity)mw_.l.player, mw_.l.player.getX(), mw_.l.player.getY(), mw_.l.player.getZ(), SoundEvents.PLAYER_ATTACK_STRONG, mw_.l.player.getSoundSource(), 1.0f, 1.0f);
                return;
            }
        }
        catch (MatchException v23) {
            try {
                throw new RuntimeException(v23);
            }
            catch (MatchException v24) {
                throw new RuntimeException(v24);
            }
        }
        mw_.l.level.playSound((Entity)mw_.l.player, mw_.l.player.getX(), mw_.l.player.getY(), mw_.l.player.getZ(), SoundEvents.PLAYER_ATTACK_WEAK, mw_.l.player.getSoundSource(), 1.0f, 1.0f);
    }

    /*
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
    private static RemotePlayer b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        GameProfile gameProfile = (GameProfile)objectArray[1];
        BiFunction biFunction = (BiFunction)objectArray[2];
        l = G ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)851356547982838271L, (long)l);
        RemotePlayer remotePlayer = (RemotePlayer)biFunction.apply(mw_.l.level, gameProfile);
        ((PlayerEntityAccessor)((Object)remotePlayer)).setInventory(mw_.l.player.getInventory());
        ((PlayerEntityAccessor)((Object)remotePlayer)).setInventoryMenu(mw_.l.player.inventoryMenu);
        Object object = EquipmentSlot.VALUES.iterator();
        CallSite callSite2 = callSite;
        while (true) {
            Object object2;
            Object object3;
            if (object.hasNext()) {
                object3 = object.next();
            } else {
                remotePlayer.absSnapTo(mw_.l.player.getX(), mw_.l.player.getY(), mw_.l.player.getZ(), mw_.l.player.getYRot(), mw_.l.player.getXRot());
                remotePlayer.setYHeadRot(mw_.l.player.getYHeadRot());
                remotePlayer.yHeadRotO = mw_.l.player.getYHeadRot();
                remotePlayer.setYRot(mw_.l.player.getYRot());
                remotePlayer.yRotO = mw_.l.player.getYRot();
                remotePlayer.setYBodyRot(mw_.l.player.yBodyRot);
                remotePlayer.yBodyRotO = mw_.l.player.yBodyRot;
                remotePlayer.setXRot(mw_.l.player.getXRot());
                remotePlayer.xRotO = mw_.l.player.getXRot();
                remotePlayer.setOnGround(mw_.l.player.onGround());
                remotePlayer.setShiftKeyDown(mw_.l.player.isShiftKeyDown());
                remotePlayer.setPose(mw_.l.player.getPose());
                remotePlayer.swimAmount = mw_.l.player.swimAmount;
                remotePlayer.swimAmountO = mw_.l.player.swimAmountO;
                remotePlayer.setHealth(mw_.l.player.getHealth());
                remotePlayer.setAbsorptionAmount(mw_.l.player.getAbsorptionAmount());
                object3 = mw_.l.player.getActiveEffectsMap().values().iterator();
                if (l >= 0L) {
                    object = object3;
                    while (true) {
                        if (!object.hasNext()) {
                            return remotePlayer;
                        }
                        object2 = (MobEffectInstance)object.next();
                        if (l < 0L) continue;
                        remotePlayer.addEffect((MobEffectInstance)object2);
                    }
                }
            }
            object2 = object3;
            ItemStack itemStack = mw_.l.player.getItemBySlot((EquipmentSlot)object2);
            try {
                if (itemStack.isEmpty()) continue;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            remotePlayer.setItemSlot((EquipmentSlot)object2, itemStack.copy());
        }
    }

    public JsonObject c(Object[] objectArray) {
        JsonObject jsonObject;
        block4: {
            JsonObject jsonObject2;
            block5: {
                long l = (Long)objectArray[0];
                l = G ^ l;
                jsonObject2 = new JsonObject();
                JsonArray jsonArray = new JsonArray();
                CallSite callSite = StringDecryptor.a("r", (long)7514698421249124966L, (long)l);
                for (tf_ tf_2 : this.C) {
                    JsonObject jsonObject3 = new JsonObject();
                    jsonObject3.addProperty("x", tf_2.a((Object[])new Object[0]).x);
                    jsonObject3.addProperty("y", tf_2.a((Object[])new Object[0]).y);
                    jsonObject3.addProperty("z", tf_2.a((Object[])new Object[0]).z);
                    jsonObject3.addProperty("<UNRESOLVED_ZKM_STRING:dev/boze/client/mw_.c>", Float.valueOf(tf_2.a(new Object[0])));
                    jsonObject3.addProperty("<UNRESOLVED_ZKM_STRING:dev/boze/client/mw_.c>", Float.valueOf(tf_2.b(new Object[0])));
                    jsonObject = jsonObject3;
                    if (l <= 0L) break block4;
                    jsonObject.addProperty("<UNRESOLVED_ZKM_STRING:dev/boze/client/mw_.c>", Float.valueOf(tf_2.c(new Object[0])));
                    jsonArray.add(jsonObject3);
                    if (callSite != null) {
                        continue;
                    }
                    break block5;
                }
                jsonObject2.add("<UNRESOLVED_ZKM_STRING:dev/boze/client/mw_.c>", jsonArray);
            }
            jsonObject = jsonObject2;
        }
        return jsonObject;
    }

    // removed duplicate method

    static {
        G = 17764562517229L;
        J = new HashMap(13);
        x = new mw_();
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

