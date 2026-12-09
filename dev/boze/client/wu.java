/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.authlib.GameProfile;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.mixininterfaces.ILivingEntityClientAttack;
import dev.boze.client.mixininterfaces.IOtherClientPlayerEntity;
import dev.boze.client.s9;
import dev.boze.client.tf_;
import java.util.function.BooleanSupplier;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.world.damagesource.DamageSource;

public class wu
extends RemotePlayer
implements MinecraftAccess,
IOtherClientPlayerEntity,
ILivingEntityClientAttack {
    private BooleanSupplier a;
    public tf_ b;
    private static final long c = 25988727084243L;

    public wu(long l, ClientLevel clientLevel, GameProfile gameProfile) {
        long l10 = (l = c ^ l) ^ 0x2FDA015367D2L;
        super(clientLevel, gameProfile);
        this.a = () -> true;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        this.setId(s9.a(objectArray));
    }

    @Override
    public void markHurt() {
    }

    @Override
    public float getYRot() {
        return super.getYRot();
    }

    @Override
    public float getXRot() {
        return super.getXRot();
    }

    @Override
    public float getYHeadRot() {
        return super.getYHeadRot();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void aiStep() {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        long var1_1 = 0L;
        Object var3_2 = null;
        Object var4_3 = null;
        block16: {
            var1_1 = wu.c ^ 118674054286871L;
            var3_2 = StringDecryptor.a("r", (long)2259900743515146670L, (long)var1_1);
            v0 = this;
            if (var3_2 == false) {
                block15: {
                    try {
                        if (v0.b == null) break block15;
                    }
                    catch (MatchException v1) {
                        throw v1;
                    }
                    catch (MatchException v2) {
                        throw v2;
                    }
                    this.xo = this.getX();
                    this.yo = this.getY();
                    this.zo = this.getZ();
                    this.setPos(this.b.a((Object[])new Object[0]).x, this.b.a((Object[])new Object[0]).y, this.b.a((Object[])new Object[0]).z);
                    this.setRot(this.b.a(new Object[0]), this.b.b(new Object[0]));
                    this.setYHeadRot(this.b.c(new Object[0]));
                    this.b = null;
                }
                this.updateSwingTime();
                v0 = this;
            }
            v3 = v0.onGround();
            if (var3_2 != false) break block16;
            try {
                if (v3) {
                }
                // pseudo: GOTO lbl_1000
            }
            catch (MatchException v4) {
                throw v4;
            }
            catch (MatchException v5) {
                throw v5;
            }
            v3 = this.isDeadOrDying();
        }
        if (v3) lbl_1000:
        // 2 sources

        {
            v6 = 0.0f;
        } else {
            v6 = (float)Math.min(0.1, this.getDeltaMovement().horizontalDistance());
        }
        var4_3 = v6;
        this.avatarState().updateBob(var4_3);
        this.pushEntities();
    }

    @Override
    public boolean shouldClientAttack() {
        return this.a.getAsBoolean();
    }

    @Override
    public boolean returnDamage(DamageSource damageSource, float f) {
        IOtherClientPlayerEntity.super.returnDamage(damageSource, f);
        return true;
    }

    @Override
    public boolean shouldDamage() {
        return true;
    }

    @Override
    public boolean hasMoved() {
        return true;
    }
}

