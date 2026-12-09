/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.internal.interfaces.IEntities;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.ModuleRegistry;
import dev.boze.client.StringDecryptor;
import dev.boze.client.s9;
import dev.boze.client.s_;
import dev.boze.client.uU;
import dev.boze.client.uW;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.Vec3;

public class jz_
implements IEntities,
MinecraftAccess {
    private static final long a = 137206284751937L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean isWithinRange(Entity entity, double d) {
        double d9;
        block12: {
            Entity entity2;
            String[] stringArray;
            block10: {
                block11: {
                    long l = a ^ 0x68C5B6E90415L;
                    stringArray = ModuleRegistry.b();
                    try {
                        if (entity == null) return false;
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
                        entity2 = jz_.l.player;
                        if (stringArray == null) break block10;
                        if (entity2 != null) break block11;
                        return false;
                    }
                }
                entity2 = entity;
            }
            try {
                double d10 = entity2.position().distanceTo(jz_.l.player.position()) - d;
                d9 = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
                if (stringArray == null) return (boolean)d9;
                if (d9 > 0) break block12;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            d9 = 1.0;
            return (boolean)d9;
        }
        d9 = 0.0;
        return (boolean)d9;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public double getDistance(Entity entity, Entity entity2) {
        Entity entity3;
        block8: {
            String[] stringArray;
            block7: {
                long l = a ^ 0x31E9B4F2B549L;
                stringArray = ModuleRegistry.b();
                try {
                    entity3 = entity;
                    if (stringArray == null) break block7;
                    if (entity3 == null) return Double.MAX_VALUE;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                entity3 = entity2;
            }
            try {
                if (stringArray == null) return entity3.position().distanceTo(entity2.position());
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (entity3 != null) break block8;
            return Double.MAX_VALUE;
        }
        entity3 = entity;
        return entity3.position().distanceTo(entity2.position());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public Vec3 getEyePos(Entity entity) {
        Entity entity2;
        block5: {
            long l = a ^ 0x44A7D1DE6802L;
            String[] stringArray = ModuleRegistry.b();
            try {
                entity2 = entity;
                if (stringArray == null) return entity2.getEyePosition();
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (entity2 != null) break block5;
            return Vec3.ZERO;
        }
        entity2 = entity;
        return entity2.getEyePosition();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean canSee(Entity entity, Entity entity2) {
        Entity entity3;
        long l;
        block8: {
            block9: {
                String[] stringArray;
                block7: {
                    long l10 = a ^ 0x30F9395FA92EL;
                    l = l10 ^ 0x7F325A840BA2L;
                    stringArray = ModuleRegistry.b();
                    try {
                        entity3 = entity;
                        if (stringArray == null) break block7;
                        if (entity3 == null) return false;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    entity3 = entity2;
                }
                try {
                    if (stringArray == null) break block8;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        throw new RuntimeException(matchException2);
                    }
                }
                if (entity3 != null) break block9;
                return false;
            }
            entity3 = entity;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = entity2.getEyePosition();
        objectArray[1] = l;
        objectArray[0] = entity3.getEyePosition();
        return s_.n(objectArray);
    }

    @Override
    public Vec3 getInterpolatedPos(Entity entity, float f) {
        long l = a ^ 0x6D147626C755L;
        try {
            if (entity == null) {
                return Vec3.ZERO;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        double d = Mth.lerp((double)f, entity.xOld, entity.getX());
        double d9 = Mth.lerp((double)f, entity.yOld, entity.getY());
        double d10 = Mth.lerp((double)f, entity.zOld, entity.getZ());
        return new Vec3(d, d9, d10);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public float getHealth(Entity entity) {
        block6: {
            Entity entity2;
            long l;
            block5: {
                long l10 = a ^ 0x10080BDD37B0L;
                l = l10 ^ 0x97CC44FF888L;
                String[] stringArray = ModuleRegistry.b();
                try {
                    entity2 = entity;
                    if (stringArray == null) break block5;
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
                    if (!(entity2 instanceof LivingEntity)) break block6;
                }
                entity2 = entity;
            }
            LivingEntity livingEntity = (LivingEntity)entity2;
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = livingEntity;
            return s9.a(objectArray);
        }
        return 0.0f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public float getMaxHealth(Entity entity) {
        block6: {
            Entity entity2;
            block5: {
                long l = a ^ 0x3B82067DC897L;
                String[] stringArray = ModuleRegistry.b();
                try {
                    entity2 = entity;
                    if (stringArray == null) break block5;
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
                    if (!(entity2 instanceof LivingEntity)) break block6;
                }
                entity2 = entity;
            }
            LivingEntity livingEntity = (LivingEntity)entity2;
            return livingEntity.getMaxHealth();
        }
        return 0.0f;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public int getArmorDurability(Entity entity) {
        long l = a ^ 0x7099CAEB6737L;
        String[] stringArray = ModuleRegistry.b();
        try {
            int n = entity instanceof LivingEntity;
            if (stringArray == null) return n;
            if (n == 0) return 0;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        LivingEntity livingEntity = (LivingEntity)entity;
        try {
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        int n = 0;
        EquipmentSlot[] equipmentSlotArray = EquipmentSlot.values();
        int n10 = equipmentSlotArray.length;
        int n11 = 0;
        while (n11 < n10) {
            block9: {
                EquipmentSlot equipmentSlot = equipmentSlotArray[n11];
                try {
                    if (equipmentSlot.getType() != EquipmentSlot.Type.HUMANOID_ARMOR) break block9;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                ItemStack itemStack = livingEntity.getItemBySlot(equipmentSlot);
                try {
                    if (itemStack.isEmpty()) break block9;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                n += itemStack.getMaxDamage() - itemStack.getDamageValue();
            }
            ++n11;
        }
        return n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean hasTotem(Entity entity) {
        ItemStack itemStack;
        long l = a ^ 0x755A8BDC083CL;
        String[] stringArray = ModuleRegistry.b();
        try {
            if (!(entity instanceof LivingEntity)) return false;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        LivingEntity livingEntity = (LivingEntity)entity;
        try {
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        ItemStack itemStack2 = livingEntity.getOffhandItem();
        try {
            itemStack = itemStack2;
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
            if (itemStack.isEmpty()) return false;
        }
        try {
            if (itemStack2.getItem() != Items.TOTEM_OF_UNDYING) return false;
            return true;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Override
    public int getPing(Player player) {
        long l = a ^ 0x6E10A4CD4CF3L;
        long l10 = l ^ 0x70D52FB56D35L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = player;
        return s9.b(objectArray);
    }

    @Override
    public boolean isHostile(Entity entity) {
        long l = a ^ 0x559CC57D9E7EL;
        long l10 = l ^ 0x3B7CAC295E08L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = entity;
        return uU.b(objectArray);
    }

    @Override
    public boolean isPassive(Entity entity) {
        long l = a ^ 0x66348631192AL;
        long l10 = l ^ 0x61E8B5991D57L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = entity;
        return uU.a(objectArray);
    }

    @Override
    public boolean isFriend(Entity entity) {
        long l = a ^ 0x4B980143A3E1L;
        long l10 = l ^ 0x2CB6D9989F43L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = entity;
        return (boolean)StringDecryptor.a("r", (Object)objectArray, (long)-5546828728775456864L, (long)l);
    }

    @Override
    public boolean isTarget(Entity entity) {
        return uW.a(new Object[]{entity});
    }

    @Override
    public boolean isInHole(Entity entity, boolean bl) {
        long l = a ^ 0x2E4EA3158E36L;
        long l10 = l ^ 0x6611F46830EFL;
        Object[] objectArray = new Object[3];
        objectArray[2] = entity;
        objectArray[1] = bl;
        objectArray[0] = l10;
        return s_.b(objectArray);
    }

    @Override
    public boolean isBurrowed(Entity entity) {
        long l = a ^ 0x6F800D4094FDL;
        long l10 = l ^ 0x178D8A74A703L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = entity;
        return s_.d(objectArray);
    }

    @Override
    public boolean isAlive(Entity entity) {
        boolean bl;
        block6: {
            block5: {
                Entity entity2;
                String[] stringArray;
                block4: {
                    long l = a ^ 0x52D7605D2F1BL;
                    stringArray = ModuleRegistry.b();
                    try {
                        entity2 = entity;
                        if (stringArray == null) break block4;
                        if (entity2 == null) break block5;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    entity2 = entity;
                }
                try {
                    bl = entity2.isAlive();
                    if (stringArray == null) break block6;
                    if (!bl) break block5;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block6;
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isInvisible(Entity entity) {
        boolean bl;
        block6: {
            block5: {
                Entity entity2;
                String[] stringArray;
                block4: {
                    long l = a ^ 0x6D5F04C0C08FL;
                    stringArray = ModuleRegistry.b();
                    try {
                        entity2 = entity;
                        if (stringArray == null) break block4;
                        if (entity2 == null) break block5;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    entity2 = entity;
                }
                try {
                    bl = entity2.isInvisible();
                    if (stringArray == null) break block6;
                    if (!bl) break block5;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block6;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isMoving(Entity entity) {
        double d;
        block9: {
            Entity entity2;
            String[] stringArray;
            block7: {
                block8: {
                    long l = a ^ 0x73B4CF8789FL;
                    stringArray = ModuleRegistry.b();
                    try {
                        entity2 = entity;
                        if (stringArray == null) break block7;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException2) {
                            throw new RuntimeException(matchException2);
                        }
                    }
                    if (entity2 != null) break block8;
                    return false;
                }
                entity2 = entity;
            }
            try {
                double d9 = entity2.position().distanceTo(new Vec3(entity.xo, entity.yo, entity.zo)) - 0.001;
                d = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
                if (stringArray == null) return (boolean)d;
                if (d <= 0) break block9;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            d = 1.0;
            return (boolean)d;
        }
        d = 0.0;
        return (boolean)d;
    }

    @Override
    public GameType getGameMode(Player player) {
        long l = a ^ 0x273DB913165CL;
        long l10 = l ^ 0x500B8D691BFCL;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = player;
        return s9.a(objectArray);
    }
}

