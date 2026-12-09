/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import dev.boze.client.lL;
import dev.boze.client.s9;
import dev.boze.client.sN;
import dev.boze.client.tP;
import dev.boze.client.tp_;
import dev.boze.client.v5;
import dev.boze.client.ww;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.lang.invoke.CallSite;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.damagesource.CombatRules;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class sL
implements MinecraftAccess {
    public static final sN a;
    public static final sN b;
    private static final long d;

    public static float a(Object[] objectArray) {
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        Vec3 vec32 = (Vec3)objectArray[2];
        long l = (Long)objectArray[3];
        sN sN2 = (sN)objectArray[4];
        long l10 = (l = d ^ l) ^ 0x3CB014FD8704L;
        AABB aABB = livingEntity.getBoundingBox().move(vec3.subtract(livingEntity.position()));
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = sN2;
        objectArray2[5] = Float.valueOf(12.0f);
        objectArray2[4] = l10;
        objectArray2[3] = vec32;
        objectArray2[2] = aABB;
        objectArray2[1] = vec3;
        objectArray2[0] = livingEntity;
        return sL.b(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static float b(Object[] objectArray) {
        double d;
        double d9;
        long l;
        float f;
        LivingEntity livingEntity;
        block5: {
            long l10;
            sN sN2;
            Vec3 vec3;
            AABB aABB;
            block6: {
                livingEntity = (LivingEntity)objectArray[0];
                Vec3 vec32 = (Vec3)objectArray[1];
                aABB = (AABB)objectArray[2];
                vec3 = (Vec3)objectArray[3];
                long l11 = (Long)objectArray[4];
                f = ((Float)objectArray[5]).floatValue();
                sN2 = (sN)objectArray[6];
                long l12 = l11 = sL.d ^ l11;
                l10 = l12 ^ 0x15DFF7DF8D61L;
                l = l12 ^ 0x2F298B9F98D1L;
                d9 = vec32.distanceTo(vec3);
                CallSite callSite = StringDecryptor.a("r", (long)4703914896015784368L, (long)l11);
                d = d9;
                if (callSite == null) break block5;
                if (!(d > (double)f)) break block6;
                return 0.0f;
            }
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = sN2;
            objectArray2[2] = aABB;
            objectArray2[1] = l10;
            objectArray2[0] = vec3;
            d = sL.p(objectArray2);
        }
        double d10 = d;
        double d11 = (1.0 - d9 / (double)f) * d10;
        float f5 = (int)((d11 * d11 + d11) / 2.0 * 7.0 * 12.0 + 1.0);
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = sL.l.level.damageSources().explosion(null);
        objectArray3[2] = livingEntity;
        objectArray3[1] = l;
        objectArray3[0] = Float.valueOf(f5);
        return sL.l(objectArray3);
    }

    public static float c(Object[] objectArray) {
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        long l = (Long)objectArray[1];
        Vec3 vec3 = (Vec3)objectArray[2];
        long l10 = (l = d ^ l) ^ 0xD9C9356F012L;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = l10;
        objectArray2[3] = false;
        objectArray2[2] = Float.valueOf(12.0f);
        objectArray2[1] = vec3;
        objectArray2[0] = livingEntity;
        return sL.g(objectArray2);
    }

    public static float d(Object[] objectArray) {
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = (l = d ^ l) ^ 0x2D576D8827F1L;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = l10;
        objectArray2[3] = false;
        objectArray2[2] = Float.valueOf(10.0f);
        objectArray2[1] = vec3;
        objectArray2[0] = livingEntity;
        return sL.g(objectArray2);
    }

    public static float e(Object[] objectArray) {
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        long l = (Long)objectArray[1];
        Vec3 vec3 = (Vec3)objectArray[2];
        long l10 = (l = d ^ l) ^ 0x779D971931F9L;
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = Blocks.AIR.defaultBlockState();
        objectArray2[5] = BlockPos.containing(vec3);
        objectArray2[4] = l10;
        objectArray2[3] = false;
        objectArray2[2] = Float.valueOf(10.0f);
        objectArray2[1] = vec3;
        objectArray2[0] = livingEntity;
        return sL.f(objectArray2);
    }

    private static float f(Object[] objectArray) {
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        float f = ((Float)objectArray[2]).floatValue();
        boolean bl = (Boolean)objectArray[3];
        long l = (Long)objectArray[4];
        BlockPos blockPos = (BlockPos)objectArray[5];
        BlockState blockState = (BlockState)objectArray[6];
        long l10 = (l = d ^ l) ^ 0x7B0DFEC9440BL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = blockState;
        objectArray2[0] = blockPos;
        Object[] objectArray3 = new Object[6];
        objectArray3[5] = l10;
        objectArray3[4] = sL.a(objectArray2);
        objectArray3[3] = bl;
        objectArray3[2] = Float.valueOf(f);
        objectArray3[1] = vec3;
        objectArray3[0] = livingEntity;
        return sL.h(objectArray3);
    }

    private static float g(Object[] objectArray) {
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        float f = ((Float)objectArray[2]).floatValue();
        boolean bl = (Boolean)objectArray[3];
        long l = (Long)objectArray[4];
        long l10 = (l = d ^ l) ^ 0x3CFA49540EA2L;
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = l10;
        objectArray2[4] = a;
        objectArray2[3] = bl;
        objectArray2[2] = Float.valueOf(f);
        objectArray2[1] = vec3;
        objectArray2[0] = livingEntity;
        return sL.h(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static float h(Object[] objectArray) {
        Object object;
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        float f = ((Float)objectArray[2]).floatValue();
        boolean bl = (Boolean)objectArray[3];
        sN sN2 = (sN)objectArray[4];
        long l = (Long)objectArray[5];
        long l10 = l = d ^ l;
        long l11 = l10 ^ 0x291BAA878FFFL;
        long l12 = l10 ^ 0x8BB2BE18B03L;
        CallSite callSite = StringDecryptor.a("r", (long)-8044887268242708307L, (long)l);
        LivingEntity livingEntity2 = livingEntity;
        if (callSite != null) {
            try {
                if (livingEntity2 == null) {
                    return 0.0f;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            livingEntity2 = livingEntity;
        }
        boolean bl2 = livingEntity2 instanceof Player;
        if (callSite != null) {
            block23: {
                if (bl2) {
                    object = (Player)livingEntity;
                    try {
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = l11;
                        objectArray2[0] = object;
                        if (s9.a(objectArray2) != GameType.CREATIVE) break block23;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    try {
                        if (!(object instanceof ww)) {
                            return 0.0f;
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                }
            }
            bl2 = bl;
        }
        object = bl2 ? livingEntity.position().add(livingEntity.getDeltaMovement()) : livingEntity.position();
        AABB aABB = livingEntity.getBoundingBox();
        if (bl) {
            aABB = aABB.move(livingEntity.getDeltaMovement());
        }
        Object[] objectArray3 = new Object[7];
        objectArray3[6] = sN2;
        objectArray3[5] = Float.valueOf(f);
        objectArray3[4] = l12;
        objectArray3[3] = vec3;
        objectArray3[2] = aABB;
        objectArray3[1] = object;
        objectArray3[0] = livingEntity;
        return sL.b(objectArray3);
    }

    // removed duplicate method

    /*
     * Exception decompiling
     */
    public static float i(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [9[CATCHBLOCK]], but top level block is 5[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static float j(Object[] objectArray) {
        AttributeInstance attributeInstance2;
        ItemStack itemStack;
        block16: {
            block15: {
                long l = (Long)objectArray[0];
                itemStack = (ItemStack)objectArray[1];
                l = d ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)-2577265589478366004L, (long)l);
                LocalPlayer localPlayer = sL.l.player;
                if (localPlayer != null) break block15;
                return 0.0f;
            }
            attributeInstance2 = sL.l.player.getAttribute(Attributes.ATTACK_DAMAGE);
            AttributeInstance attributeInstance3 = attributeInstance2;
            if (attributeInstance3 != null) break block16;
            return 0.0f;
        }
        AttributeInstance attributeInstance4 = new AttributeInstance(Attributes.ATTACK_DAMAGE, attributeInstance -> {});
        attributeInstance4.setBaseValue(attributeInstance2.getBaseValue());
        for (AttributeModifier attributeModifier2 : attributeInstance2.getModifiers()) {
            attributeInstance4.addTransientModifier(attributeModifier2);
        }
        attributeInstance4.removeModifier(Item.BASE_ATTACK_DAMAGE_ID);
        ItemAttributeModifiers itemAttributeModifiers = itemStack.get(DataComponents.ATTRIBUTE_MODIFIERS);
        if (itemAttributeModifiers == null) return (float)attributeInstance4.getValue();
        AttributeInstance attributeInstance5 = attributeInstance4;
        itemAttributeModifiers.forEach(EquipmentSlot.MAINHAND, (holder, attributeModifier) -> {
            long l = d ^ 0xA3725CA4E4L;
            try {
                if (holder == Attributes.ATTACK_DAMAGE) {
                    attributeInstance5.addOrUpdateTransientModifier((AttributeModifier)attributeModifier);
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        return (float)attributeInstance4.getValue();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static float k(Object[] var0) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object[] v10 = new Object[0];
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object[] v16 = new Object[0];
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object[] v2 = new Object[0];
        Object v20 = null;
        Object v22 = null;
        Object[] v23 = new Object[0];
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object[] v4 = new Object[0];
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        long var10_8 = 0L;
        long var12_9 = 0L;
        Object var14_12 = null;
        Object var15_10 = null;
        Object var16_11 = null;
        Object var17_13 = null;
        Object var18_14 = null;
        Object var19_15 = null;
        Object var1_3 = null;
        Object var20_16 = null;
        Object var21_17 = null;
        Object var22_18 = null;
        Object var23_21 = null;
        Object var24_19 = null;
        Object var24_20 = null;
        Object var25_22 = null;
        Object var2_4 = null;
        long var3_6 = 0L;
        Object var5_1 = null;
        Object var6_5 = null;
        Object var7_2 = null;
        long var8_7 = 0L;
        block85: {
            block82: {
                block80: {
                    block81: {
                        block83: {
                            block84: {
                                var5_1 = (LivingEntity)var0[0];
                                var7_2 = (LivingEntity)var0[1];
                                var1_3 = (ItemStack)var0[2];
                                var2_4 = (DamageSource)var0[3];
                                var6_5 = ((Float)var0[4]).floatValue();
                                var3_6 = (Long)var0[5];
                                v0 = var3_6 = sL.d ^ var3_6;
                                var8_7 = v0 ^ 84692011291770L;
                                var10_8 = v0 ^ 6767301145440L;
                                var12_9 = v0 ^ 108602812397730L;
                                var15_10 = new Object2IntOpenHashMap<K>();
                                v1 = new Object[3];
                                v1[2] = var15_10;
                                v1[1] = var10_8;
                                v1[0] = var1_3;
                                tP.a(v1);
                                var16_11 = 0.0f;
                                var14_12 = StringDecryptor.a("r", (long)-7897664264526321006L, (long)var3_6);
                                v2 = new Object[3];
                                v2[2] = Enchantments.SHARPNESS;
                                v2[1] = var15_10;
                                v2[0] = var12_9;
                                v3 = var17_13 = tP.b(v2);
                                if (var14_12 != null) {
                                    if (v3 > 0) {
                                        var16_11 += 1.0f + 0.5f * (float)(var17_13 - 1);
                                    }
                                    v4 = new Object[3];
                                    v4[2] = Enchantments.BANE_OF_ARTHROPODS;
                                    v4[1] = var15_10;
                                    v4[0] = var12_9;
                                    v3 = tP.b(v4);
                                }
                                v5 = var18_14 = v3;
                                if (var14_12 != null) {
                                    block77: {
                                        try {
                                            if (v5 <= 0) break block77;
                                        }
                                        catch (MatchException v6) {
                                            throw v6;
                                        }
                                        catch (MatchException v7) {
                                            throw v7;
                                        }
                                        v8 = var7_2.getType().builtInRegistryHolder().is(EntityTypeTags.SENSITIVE_TO_BANE_OF_ARTHROPODS);
                                        if (v8) {
                                            var16_11 += 2.5f * (float)var18_14;
                                        }
                                    }
                                    v10 = new Object[3];
                                    v10[2] = Enchantments.IMPALING;
                                    v10[1] = var15_10;
                                    v10[0] = var12_9;
                                    v5 = tP.b(v10);
                                }
                                v11 = var19_15 = v5;
                                if (var14_12 != null) {
                                    block78: {
                                        try {
                                            if (v11 <= 0) break block78;
                                        }
                                        catch (MatchException v12) {
                                            throw v12;
                                        }
                                        catch (MatchException v13) {
                                            throw v13;
                                        }
                                        v14 = var7_2.getType().builtInRegistryHolder().is(EntityTypeTags.SENSITIVE_TO_IMPALING);
                                        if (v14) {
                                            var16_11 += 2.5f * (float)var19_15;
                                        }
                                    }
                                    v16 = new Object[3];
                                    v16[2] = Enchantments.SMITE;
                                    v16[1] = var15_10;
                                    v16[0] = var12_9;
                                    v11 = tP.b(v16);
                                }
                                v17 = var20_16 = v11;
                                if (var14_12 != null) {
                                    block79: {
                                        try {
                                            if (v17 <= 0) break block79;
                                        }
                                        catch (MatchException v18) {
                                            throw v18;
                                        }
                                        catch (MatchException v19) {
                                            throw v19;
                                        }
                                        v20 = var7_2.getType().builtInRegistryHolder().is(EntityTypeTags.SENSITIVE_TO_SMITE);
                                        if (v20) {
                                            var16_11 += 2.5f * (float)var20_16;
                                        }
                                    }
                                    v17 = var5_1 instanceof Player;
                                }
                                if (v17 == 0) break block82;
                                var21_17 = (Player)var5_1;
                                var22_18 = var21_17.getAttackStrengthScale(0.5f);
                                var6_5 *= 0.2f + var22_18 * var22_18 * 0.8f;
                                var16_11 *= var22_18;
                                var24_19 = var1_3.getItem();
                                v22 = var24_19 instanceof MaceItem;
                                if (var14_12 == null) break block83;
                                if (v22 == 0) break block84;
                                var23_21 = (MaceItem)var24_19;
                                var24_20 = var23_21.getAttackDamageBonus(var7_2, var6_5, var2_4);
                                cfr_temp_0 = var24_20 - 0.0f;
                                v22 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                if (var3_6 < 0L) break block83;
                                if (v22 > 0) {
                                    v23 = new Object[3];
                                    v23[2] = var8_7;
                                    v23[1] = Enchantments.DENSITY;
                                    v23[0] = var1_3;
                                    var25_22 = tP.a(v23);
                                    if (var25_22 > 0) {
                                        var24_20 = (float)((double)var24_20 + 0.5 * var5_1.fallDistance);
                                    }
                                    var6_5 += var24_20;
                                }
                            }
                            v24 = var22_18;
                            if (var3_6 < 0L) break block85;
                            cfr_temp_1 = v24 - 0.9f;
                            v22 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 > 0.0f ? 1 : -1);
                        }
                        if (var3_6 <= 0L) { /* pseudo: GOTO lbl136 */ }
                        if (v22 <= 0) break block82;
                        try {
                            cfr_temp_2 = var5_1.fallDistance - 0.0;
                            v22 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
lbl136:
                            // 2 sources

                            v25 = var14_12;
                            if (var3_6 < 0L) break block80;
                            if (v25 == null) break block81;
                        }
                        catch (MatchException v26) {
                            throw v26;
                        }
                        catch (MatchException v27) {
                            throw v27;
                        }
                        if (v22 <= 0) break block82;
                        v22 = (int)var5_1.onGround();
                    }
                    v25 = var14_12;
                }
                if (var3_6 >= 0L) {
                    if (v25 != null) {
                        try {
                            if (v22 != 0) break block82;
                        }
                        catch (MatchException v29) {
                            throw v29;
                        }
                        catch (MatchException v30) {
                            throw v30;
                        }
                        v22 = (int)var5_1.onClimbable();
                    }
                    v25 = var14_12;
                }
                if (var3_6 >= 0L) {
                    if (v25 != null) {
                        try {
                            if (v22 != 0) break block82;
                        }
                        catch (MatchException v31) {
                            throw v31;
                        }
                        catch (MatchException v32) {
                            throw v32;
                        }
                        v22 = (int)var5_1.isInWater();
                    }
                    v25 = var14_12;
                }
                if (var3_6 > 0L) {
                    if (v25 != null) {
                        try {
                            if (v22 != 0) break block82;
                        }
                        catch (MatchException v33) {
                            throw v33;
                        }
                        catch (MatchException v34) {
                            throw v34;
                        }
                        v22 = (int)var5_1.hasEffect(MobEffects.BLINDNESS);
                    }
                    v25 = var14_12;
                }
                if (v25 != null) {
                    try {
                        if (v22 != 0) break block82;
                    }
                    catch (MatchException v35) {
                        throw v35;
                    }
                    catch (MatchException v36) {
                        throw v36;
                    }
                    v22 = (int)var5_1.isPassenger();
                }
                if (v22 == 0) {
                    var6_5 *= 1.5f;
                }
            }
            v24 = var6_5 + var16_11;
        }
        return v24;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static float l(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        long l = (Long)objectArray[1];
        LivingEntity livingEntity = (LivingEntity)objectArray[2];
        DamageSource damageSource = (DamageSource)objectArray[3];
        long l10 = l = d ^ l;
        long l11 = l10 ^ 0x2E9E0331200FL;
        long l12 = l10 ^ 0x78C99F3E8FA2L;
        CallSite callSite = StringDecryptor.a("r", (long)-8968647947895260289L, (long)l);
        if (callSite != null) {
            block11: {
                try {
                    if (!damageSource.scalesWithDifficulty()) break block11;
                }
                catch (MatchException matchException) {
                    try {
                        throw matchException;
                    }
                    catch (MatchException matchException2) {
                        throw StringDecryptor.a("r", (Object)matchException2, (long)-8941226970261398471L, (long)l);
                    }
                }
                switch (sL.l.level.getDifficulty()) {
                    case EASY: {
                        f = Math.min(f / 2.0f + 1.0f, f);
                        break;
                    }
                    case HARD: {
                        f *= 1.5f;
                        break;
                    }
                }
            }
            f = CombatRules.getDamageAfterAbsorb(livingEntity, f, damageSource, sL.m(new Object[]{livingEntity}), (float)livingEntity.getAttributeValue(Attributes.ARMOR_TOUGHNESS));
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = Float.valueOf(f);
            objectArray2[1] = l11;
            objectArray2[0] = livingEntity;
            f = sL.o(objectArray2);
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = damageSource;
            objectArray3[2] = l12;
            objectArray3[1] = Float.valueOf(f);
            objectArray3[0] = livingEntity;
            f = sL.n(objectArray3);
        }
        float f5 = Math.max(f, 0.0f);
        if (StringDecryptor.a("r", (long)-9092969421010478521L, (long)l) == false) return f5;
        StringDecryptor.a("r", (Object)new Module[2], (long)-9054755775350186468L, (long)l);
        return f5;
    }

    private static float m(Object[] objectArray) {
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        return (float)Math.floor(livingEntity.getAttributeValue(Attributes.ARMOR));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static float n(Object[] objectArray) {
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        long l = (Long)objectArray[2];
        DamageSource damageSource = (DamageSource)objectArray[3];
        long l10 = l = d ^ l;
        long l11 = l10 ^ 0x4472206A880EL;
        long l12 = l10 ^ 0x245AB5197731L;
        long l13 = l10 ^ 0x40BB07803CF3L;
        CallSite callSite = StringDecryptor.a("r", (long)6211869392617172675L, (long)l);
        try {
            if (damageSource.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
                return f;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        int n = 0;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l11;
        objectArray2[0] = livingEntity;
        ItemStack[] itemStackArray = tp_.a(objectArray2);
        int n10 = itemStackArray.length;
        int n11 = 0;
        while (n11 < n10) {
            block49: {
                Object2IntOpenHashMap object2IntOpenHashMap;
                block48: {
                    block47: {
                        block46: {
                            ItemStack itemStack = itemStackArray[n11];
                            object2IntOpenHashMap = new Object2IntOpenHashMap();
                            Object[] objectArray3 = new Object[3];
                            objectArray3[2] = object2IntOpenHashMap;
                            objectArray3[1] = l12;
                            objectArray3[0] = itemStack;
                            tP.a(objectArray3);
                            Object[] objectArray4 = new Object[3];
                            objectArray4[2] = Enchantments.PROTECTION;
                            objectArray4[1] = object2IntOpenHashMap;
                            objectArray4[0] = l13;
                            int n12 = tP.b(objectArray4);
                            if (n12 > 0) {
                                n += n12;
                            }
                            Object[] objectArray5 = new Object[3];
                            objectArray5[2] = Enchantments.FIRE_PROTECTION;
                            objectArray5[1] = object2IntOpenHashMap;
                            objectArray5[0] = l13;
                            int n13 = tP.b(objectArray5);
                            try {
                                if (n13 <= 0) break block46;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            boolean bl = damageSource.is(DamageTypeTags.IS_FIRE);
                            if (bl) {
                                n += 2 * n13;
                            }
                        }
                        Object[] objectArray6 = new Object[3];
                        objectArray6[2] = Enchantments.BLAST_PROTECTION;
                        objectArray6[1] = object2IntOpenHashMap;
                        objectArray6[0] = l13;
                        int n14 = tP.b(objectArray6);
                        try {
                            if (n14 <= 0) break block47;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        boolean bl = damageSource.is(DamageTypeTags.IS_EXPLOSION);
                        if (bl) {
                            n += 2 * n14;
                        }
                    }
                    Object[] objectArray7 = new Object[3];
                    objectArray7[2] = Enchantments.PROJECTILE_PROTECTION;
                    objectArray7[1] = object2IntOpenHashMap;
                    objectArray7[0] = l13;
                    int n15 = tP.b(objectArray7);
                    try {
                        if (n15 <= 0) break block48;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    boolean bl = damageSource.is(DamageTypeTags.IS_PROJECTILE);
                    if (bl) {
                        n += 2 * n15;
                    }
                }
                Object[] objectArray8 = new Object[3];
                objectArray8[2] = Enchantments.FEATHER_FALLING;
                objectArray8[1] = object2IntOpenHashMap;
                objectArray8[0] = l13;
                int n16 = tP.b(objectArray8);
                if (n16 > 0) {
                    boolean bl;
                    try {
                        bl = damageSource.is(DamageTypeTags.IS_FALL);
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (!bl) break block49;
                    n += 3 * n16;
                }
            }
            ++n11;
        }
        return CombatRules.getDamageAfterMagicAbsorb(f, n);
    }

    private static float o(Object[] objectArray) {
        float f;
        block3: {
            MobEffectInstance mobEffectInstance;
            block2: {
                LivingEntity livingEntity = (LivingEntity)objectArray[0];
                long l = (Long)objectArray[1];
                f = ((Float)objectArray[2]).floatValue();
                l = d ^ l;
                MobEffectInstance mobEffectInstance2 = livingEntity.getEffect(MobEffects.RESISTANCE);
                CallSite callSite = StringDecryptor.a("r", (long)-461152651197890194L, (long)l);
                mobEffectInstance = mobEffectInstance2;
                if (callSite == null) break block2;
                if (mobEffectInstance == null) break block3;
                mobEffectInstance = mobEffectInstance2;
            }
            int n = mobEffectInstance.getAmplifier() + 1;
            f *= 1.0f - (float)n * 0.2f;
        }
        return Math.max(f, 0.0f);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private static float p(Object[] objectArray) {
        Object v5 = null;
        Vec3 vec3 = (Vec3)objectArray[0];
        long l = (Long)objectArray[1];
        AABB aABB = (AABB)objectArray[2];
        sN sN2 = (sN)objectArray[3];
        l = d ^ l;
        double d = aABB.maxX - aABB.minX;
        double d9 = aABB.maxY - aABB.minY;
        double d10 = aABB.maxZ - aABB.minZ;
        double d11 = 1.0 / (d * 2.0 + 1.0);
        double d12 = 1.0 / (d9 * 2.0 + 1.0);
        double d13 = 1.0 / (d10 * 2.0 + 1.0);
        CallSite callSite = StringDecryptor.a("r", (long)-7622117227501015345L, (long)l);
        try {
            if (!(d11 > 0.0)) return 0.0f;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!(d12 > 0.0)) return 0.0f;
        if (!(d13 > 0.0)) return 0.0f;
        int n = 0;
        int n10 = 0;
        double d14 = (1.0 - Math.floor(1.0 / d11) * d11) * 0.5;
        double d15 = (1.0 - Math.floor(1.0 / d13) * d13) * 0.5;
        d11 *= d;
        d12 *= d9;
        d13 *= d10;
        double d16 = aABB.minX + d14;
        double d17 = aABB.minY;
        double d18 = aABB.minZ + d15;
        double d19 = aABB.maxX + d14;
        double d20 = aABB.maxY;
        double d21 = aABB.maxZ + d15;
        double d22 = d16;
        while (d22 <= d19) {
            for (double d23 = d17; d23 <= d20; d23 += d12) {
                for (double d24 = d18; d24 <= d21; ++n10, d24 += d13) {
                    Vec3 vec32 = new Vec3(d22, d23, d24);
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = sN2;
                    objectArray2[0] = new v5(vec32, vec3);
                    if (sL.a(objectArray2) != null) continue;
                    ++n;
                }
            }
            d22 += d11;
        }
        return (float)n / (float)n10;
    }

    // removed duplicate method

    private static /* synthetic */ void lambda$getAttackDamage$1(AttributeInstance attributeInstance, Holder holder, AttributeModifier attributeModifier) {
        long l = d ^ 0x142F822B3E99L;
        try {
            if (holder == Attributes.ATTACK_DAMAGE) {
                attributeInstance.addOrUpdateTransientModifier(attributeModifier);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    private static /* synthetic */ void lambda$getAttackDamage$0(AttributeInstance attributeInstance) {
    }

    static {
        d = 123905293769246L;
        long l = d ^ 0x2B92C140F0E6L;
        a = (v52, blockPos) -> {
            float f;
            BlockState blockState;
            block14: {
                Module[] moduleArray;
                long l;
                block12: {
                    block13: {
                        long l10 = d ^ 0x114B395B3F13L;
                        l = l10 ^ 0x5B9257885F91L;
                        blockState = sL.l.level.getBlockState((BlockPos)blockPos);
                        moduleArray = sL.b();
                        try {
                            float f5 = blockState.getBlock().getExplosionResistance() - 600.0f;
                            f = f5 == 0.0f ? 0 : (f5 < 0.0f ? -1 : 1);
                            if (moduleArray == null) break block12;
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
                            if (f >= 0) break block13;
                            return null;
                        }
                    }
                    f = (float)lL.x.m(new Object[0]);
                }
                try {
                    if (moduleArray == null) break block14;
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
                    if (f == false) return blockState.getCollisionShape(sL.l.level, (BlockPos)blockPos).clip(v52.bD(), v52.bE(), (BlockPos)blockPos);
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = blockPos;
                objectArray[0] = l;
                f = (float)lL.x.C.f(objectArray);
            }
            try {
                if (f == false) return blockState.getCollisionShape(sL.l.level, (BlockPos)blockPos).clip(v52.bD(), v52.bE(), (BlockPos)blockPos);
                return null;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        };
        b = (v52, blockPos) -> {
            float f;
            BlockState blockState;
            block14: {
                Module[] moduleArray;
                long l;
                block12: {
                    block13: {
                        long l10 = d ^ 0x3CABBFB6246BL;
                        l = l10 ^ 0x7672D16544E9L;
                        blockState = sL.l.level.getBlockState((BlockPos)blockPos);
                        moduleArray = sL.b();
                        try {
                            float f5 = blockState.getBlock().getExplosionResistance() - 600.0f;
                            f = f5 == 0.0f ? 0 : (f5 < 0.0f ? -1 : 1);
                            if (moduleArray == null) break block12;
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
                            if (f >= 0) break block13;
                            return null;
                        }
                    }
                    f = (float)lL.x.m(new Object[0]);
                }
                try {
                    if (moduleArray == null) break block14;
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
                    if (f == false) return blockState.getCollisionShape(sL.l.level, (BlockPos)blockPos).clip(v52.bD(), v52.bE(), (BlockPos)blockPos);
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = blockPos;
                objectArray[0] = l;
                f = (float)lL.x.C.f(objectArray);
            }
            try {
                if (f == false) return blockState.getCollisionShape(sL.l.level, (BlockPos)blockPos).clip(v52.bD(), v52.bE(), (BlockPos)blockPos);
                return null;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        };
        sL.b((Module[])new Module[5]);
    }
}

