/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixin.CrossbowItemAccessor;
import dev.boze.client.mixin.PersistentProjectileEntityAccessor;
import dev.boze.client.mixininterfaces.IVec3d;
import dev.boze.client.r2;
import dev.boze.client.t9;
import dev.boze.client.t_;
import dev.boze.client.wE;
import java.lang.invoke.CallSite;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.entity.projectile.arrow.ThrownTrident;
import net.minecraft.world.entity.projectile.hurtingprojectile.DragonFireball;
import net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball;
import net.minecraft.world.entity.projectile.hurtingprojectile.WitherSkull;
import net.minecraft.world.entity.projectile.throwableitemprojectile.Snowball;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEgg;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownExperienceBottle;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.EggItem;
import net.minecraft.world.item.EnderpearlItem;
import net.minecraft.world.item.ExperienceBottleItem;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SnowballItem;
import net.minecraft.world.item.ThrowablePotionItem;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaterniond;
import org.joml.Vector3d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class t5
implements MinecraftAccess {
    private static final BlockPos.MutableBlockPos a;
    private static final Vec3 b;
    private static final Vec3 c;
    public final Vector3d d = new Vector3d();
    private final Vector3d e = new Vector3d();
    private double f;
    private double g;
    private double h;
    private static final long i;

    public boolean a(Object[] objectArray) {
        double d;
        long l;
        double d9;
        double d10;
        ItemStack itemStack;
        Entity entity;
        block3: {
            block2: {
                entity = (Entity)objectArray[0];
                long l10 = (Long)objectArray[1];
                itemStack = (ItemStack)objectArray[2];
                d10 = (Double)objectArray[3];
                d9 = (Double)objectArray[4];
                l = (l10 = i ^ l10) ^ 0x20F8FA7AE03EL;
                CallSite callSite = StringDecryptor.a("r", (long)1846026416487514764L, (long)l10);
                if (!(entity instanceof LocalPlayer)) break block2;
                d = Mth.lerp(d9, (double)r2.g, (double)((ClientPlayerEntityAccessor)((Object)entity)).getLastYawClient());
                if (callSite != null) break block3;
            }
            d = Mth.lerp(d9, (double)entity.yRotO, (double)entity.getYRot());
        }
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = d9;
        objectArray2[4] = d10;
        objectArray2[3] = itemStack;
        objectArray2[2] = d;
        objectArray2[1] = l;
        objectArray2[0] = entity;
        return this.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] objectArray) {
        Item item;
        long l;
        long l10;
        double d;
        double d9;
        ItemStack itemStack;
        double d10;
        Entity entity;
        block42: {
            entity = (Entity)objectArray[0];
            long l11 = (Long)objectArray[1];
            d10 = (Double)objectArray[2];
            itemStack = (ItemStack)objectArray[3];
            d9 = (Double)objectArray[4];
            d = (Double)objectArray[5];
            long l12 = l11 = i ^ l11;
            l10 = l12 ^ 0x2C05245E9BCBL;
            l = l12 ^ 0x1370F79A3C3L;
            item = itemStack.getItem();
            CallSite callSite = StringDecryptor.a("r", (long)883961061082519382L, (long)l11);
            try {
                if (!(item instanceof BowItem)) break block42;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            boolean bl = entity instanceof LivingEntity;
            if (bl) {
                LivingEntity livingEntity = (LivingEntity)entity;
                double d11 = BowItem.getPowerForTime(livingEntity.getTicksUsingItem());
                if (!(d11 <= 0.0)) {
                    Object[] objectArray2 = new Object[9];
                    objectArray2[8] = d;
                    objectArray2[7] = 0.6;
                    objectArray2[6] = (double)0.05f;
                    objectArray2[5] = d9;
                    objectArray2[4] = d11 * 3.0;
                    objectArray2[3] = 0.0;
                    objectArray2[2] = l;
                    objectArray2[1] = d10;
                    objectArray2[0] = entity;
                    this.a(objectArray2);
                    return true;
                }
                return false;
            }
        }
        if (item instanceof CrossbowItem) {
            ChargedProjectiles chargedProjectiles = itemStack.getOrDefault(DataComponents.CHARGED_PROJECTILES, ChargedProjectiles.EMPTY);
            if (chargedProjectiles.isEmpty()) {
                return false;
            }
            Object[] objectArray3 = new Object[9];
            objectArray3[8] = d;
            objectArray3[7] = 0.6;
            objectArray3[6] = (double)0.05f;
            objectArray3[5] = d9;
            objectArray3[4] = (double)CrossbowItemAccessor.getSpeed(chargedProjectiles);
            objectArray3[3] = 0.0;
            objectArray3[2] = l;
            objectArray3[1] = d10;
            objectArray3[0] = entity;
            this.a(objectArray3);
            return true;
        }
        if (item instanceof FishingRodItem) {
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = d;
            objectArray4[1] = l10;
            objectArray4[0] = entity;
            this.e(objectArray4);
            return true;
        }
        if (item instanceof TridentItem) {
            Object[] objectArray5 = new Object[9];
            objectArray5[8] = d;
            objectArray5[7] = 0.99;
            objectArray5[6] = (double)0.05f;
            objectArray5[5] = d9;
            objectArray5[4] = 2.5;
            objectArray5[3] = 0.0;
            objectArray5[2] = l;
            objectArray5[1] = d10;
            objectArray5[0] = entity;
            this.a(objectArray5);
            return true;
        }
        if (item instanceof SnowballItem || item instanceof EggItem || item instanceof EnderpearlItem) {
            Object[] objectArray6 = new Object[9];
            objectArray6[8] = d;
            objectArray6[7] = 0.8;
            objectArray6[6] = 0.03;
            objectArray6[5] = d9;
            objectArray6[4] = 1.5;
            objectArray6[3] = 0.0;
            objectArray6[2] = l;
            objectArray6[1] = d10;
            objectArray6[0] = entity;
            this.a(objectArray6);
            return true;
        }
        if (item instanceof ExperienceBottleItem) {
            Object[] objectArray7 = new Object[9];
            objectArray7[8] = d;
            objectArray7[7] = 0.8;
            objectArray7[6] = 0.07;
            objectArray7[5] = d9;
            objectArray7[4] = 0.7;
            objectArray7[3] = -20.0;
            objectArray7[2] = l;
            objectArray7[1] = d10;
            objectArray7[0] = entity;
            this.a(objectArray7);
            return true;
        }
        if (!(item instanceof ThrowablePotionItem)) return false;
        Object[] objectArray8 = new Object[9];
        objectArray8[8] = d;
        objectArray8[7] = 0.8;
        objectArray8[6] = 0.05;
        objectArray8[5] = d9;
        objectArray8[4] = 0.5;
        objectArray8[3] = -20.0;
        objectArray8[2] = l;
        objectArray8[1] = d10;
        objectArray8[0] = entity;
        this.a(objectArray8);
        return true;
    }

    // removed duplicate method

    // removed duplicate method

    /*
     * Unable to fully structure code
     */
    private void c(Object[] var1_1) {
        Object v0 = null;
        Object[] v3 = new Object[0];
        Object[] v4 = new Object[0];
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        double var10_7 = 0.0;
        double var12_8 = 0.0;
        long var14_9 = 0L;
        double var16_10 = 0.0;
        Object var18_2 = null;
        Object var19_11 = null;
        Object var20_12 = null;
        Object var22_13 = null;
        Object var24_14 = null;
        Object var26_15 = null;
        Object var27_16 = null;
        Object var28_17 = null;
        Object var29_18 = null;
        double var2_3 = 0.0;
        double var4_4 = 0.0;
        double var6_5 = 0.0;
        double var8_6 = 0.0;
        block8: {
            block7: {
                var18_2 = (Entity)var1_1[0];
                var2_3 = (Double)var1_1[1];
                var4_4 = (Double)var1_1[2];
                var6_5 = (Double)var1_1[3];
                var8_6 = (Double)var1_1[4];
                var10_7 = (Double)var1_1[5];
                var12_8 = (Double)var1_1[6];
                var14_9 = (Long)var1_1[7];
                var16_10 = (Double)var1_1[8];
                var14_9 = t5.i ^ var14_9;
                var19_11 = StringDecryptor.a("r", (long)-1124199913740489868L, (long)var14_9);
                v0 = var10_7;
                if (var19_11 == null) break block7;
                if (v0 == 0.0) {
                }
                // pseudo: GOTO lbl26
                var20_12 = -Math.sin(var2_3 * 0.017453292) * Math.cos(var4_4 * 0.017453292);
                var22_13 = -Math.sin((var4_4 + var6_5) * 0.017453292);
                var24_14 = Math.cos(var2_3 * 0.017453292) * Math.cos(var4_4 * 0.017453292);
                break block8;
lbl26:
                // 1 sources

                v0 = var4_4;
            }
            v3 = new Object[2];
            v3[1] = Float.valueOf((float)var2_3);
            v3[0] = Float.valueOf((float)v0 - 90.0f);
            var26_15 = t9.a(v3);
            var27_16 = new Quaterniond().setAngleAxis(var10_7, var26_15.x, var26_15.y, var26_15.z);
            v4 = new Object[2];
            v4[1] = Float.valueOf((float)var2_3);
            v4[0] = Float.valueOf((float)var4_4);
            var28_17 = t9.a(v4);
            var29_18 = new Vector3d(var28_17.x, var28_17.y, var28_17.z);
            var29_18.rotate(var27_16);
            var20_12 = var29_18.x;
            var22_13 = var29_18.y;
            var24_14 = var29_18.z;
        }
        this.e.set(var20_12, var22_13, var24_14).normalize().mul(var8_6);
        var26_15 = var18_2.getDeltaMovement();
        v5 = this.e;
        v6 = var26_15.x;
        v7 = var18_2.onGround() != false ? 0.0 : var26_15.y;
        v5.add(v6, v7, var26_15.z);
        this.f = var12_8;
        this.g = 0.99;
        this.h = var16_10;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    public void d(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        long l = (Long)objectArray[1];
        double d = (Double)objectArray[2];
        double d9 = (Double)objectArray[3];
        double d10 = (Double)objectArray[4];
        double d11 = (Double)objectArray[5];
        l = i ^ l;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = d11;
        objectArray2[1] = entity;
        objectArray2[0] = this.d;
        t_.b(objectArray2);
        this.e.set(entity.getDeltaMovement().x, entity.getDeltaMovement().y, entity.getDeltaMovement().z).normalize().mul(d);
        Vec3 vec3 = entity.getDeltaMovement();
        Vector3d vector3d = this.e;
        double d12 = vec3.x;
        double d13 = entity.onGround() ? 0.0 : vec3.y;
        vector3d.add(d12, d13, vec3.z);
        this.f = d9;
        this.g = 0.99;
        this.h = d10;
    }

    public void e(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        long l = (Long)objectArray[1];
        double d = (Double)objectArray[2];
        l = i ^ l;
        double d9 = Mth.lerp(d, (double)entity.yRotO, (double)entity.getYRot());
        double d10 = Mth.lerp(d, (double)entity.xRotO, (double)entity.getXRot());
        double d11 = Math.cos(-d9 * 0.01745329238474369 - 3.1415927410125732);
        double d12 = Math.sin(-d9 * 0.01745329238474369 - 3.1415927410125732);
        CallSite callSite = StringDecryptor.a("r", (long)7091880524001425785L, (long)l);
        double d13 = -Math.cos(-d10 * 0.01745329238474369);
        double d14 = Math.sin(-d10 * 0.01745329238474369);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = d;
        objectArray2[1] = entity;
        objectArray2[0] = this.d;
        t_.b(objectArray2).sub(d12 * 0.3, 0.0, d11 * 0.3).add(0.0, entity.getEyeHeight(entity.getPose()), 0.0);
        this.e.set(-d12, Mth.clamp(-(d14 / d13), -5.0, 5.0), -d11);
        double d15 = this.e.length();
        this.e.mul(0.6 / d15 + 0.5, 0.6 / d15 + 0.5, 0.6 / d15 + 0.5);
        this.f = 0.03;
        this.g = 0.92;
        this.h = 0.0;
        if (StringDecryptor.a("r", (long)6949844899889517254L, (long)l) == false) {
            StringDecryptor.a("r", "OyktRb", (long)6940125627566382059L, (long)l);
        }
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
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        i = 55116977337828L;
        a = new BlockPos.MutableBlockPos();
        b = new Vec3(0.0, 0.0, 0.0);
        c = new Vec3(0.0, 0.0, 0.0);
    }
}

