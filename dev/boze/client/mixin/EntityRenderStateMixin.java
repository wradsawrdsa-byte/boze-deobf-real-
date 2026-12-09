package dev.boze.client.mixin;

import dev.boze.client.mixininterfaces.IEntityRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(EntityRenderState.class)
public abstract class EntityRenderStateMixin implements IEntityRenderState {
   @Unique
   private Entity boze$entity;

   @Override
   public Entity boze$getEntity() {
      return this.boze$entity;
   }

   @Override
   public void boze$setEntity(Entity var1) {
      this.boze$entity = var1;
   }
}
