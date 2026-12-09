/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.boze.client.Boze;
import dev.boze.client.RotationManager;
import dev.boze.client.StringDecryptor;
import dev.boze.client.TravelEvent;
import dev.boze.client.lg_;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={FireworkRocketEntity.class})
public class FireworkRocketEntityMixin {
    private static final long a = 100194504806593L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @WrapOperation(method={"tick"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/LivingEntity;getLookAngle()Lnet/minecraft/world/phys/Vec3;")})
    private Vec3 tick$getRotationVector(LivingEntity livingEntity, Operation operation) {
        block11: {
            long l;
            long l10 = l = a ^ 0x48CC303572CL;
            long l11 = l10 ^ 0x793EB8881647L;
            long l12 = l10 ^ 0x684ED065FE0BL;
            try {
                if (livingEntity != Minecraft.getInstance().player) return (Vec3)operation.call(livingEntity);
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
                if (!RotationManager.a.a(new Object[0])) break block11;
                Object[] objectArray = new Object[1];
                objectArray[0] = l11;
                if (StringDecryptor.a("\u00fd", (Object)lg_.x, (Object)objectArray, (long)4821426055757581826L, (long)l) != false) break block11;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            return livingEntity.calculateViewVector(livingEntity.getXRot(), RotationManager.a.a(objectArray));
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = Float.valueOf(livingEntity.getXRot());
        objectArray[0] = Float.valueOf(livingEntity.getYRot());
        TravelEvent travelEvent = TravelEvent.a(objectArray);
        try {
            Boze.d.post(travelEvent);
            if (!travelEvent.a(new Object[0])) return (Vec3)operation.call(livingEntity);
            return livingEntity.calculateViewVector(travelEvent.e, travelEvent.d);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }
}

