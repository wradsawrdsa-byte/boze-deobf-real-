/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import dev.boze.client.ob_;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value={EquipmentLayerRenderer.class})
public class EquipmentRendererMixin {
    private static final long a = 45233394378620L;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Redirect(method={"renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V"}, at=@At(value="INVOKE", target="Lnet/minecraft/world/item/ItemStack;get(Lnet/minecraft/core/component/DataComponentType;)Ljava/lang/Object;"))
    private Object onGetTrimComponent(ItemStack itemStack, DataComponentType dataComponentType) {
        long l = a ^ 0x10E99E1EE456L;
        long l10 = l ^ 0x3120CE75C25AL;
        try {
            if (dataComponentType != DataComponents.TRIM) return itemStack.get(dataComponentType);
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        if (!ob_.L(objectArray)) return itemStack.get(dataComponentType);
        return null;
    }
}

