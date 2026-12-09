package dev.boze.client;

import java.util.List;
import java.util.Objects;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.resources.model.sprite.Material.Baked;
import net.minecraft.core.Direction;
import org.jetbrains.annotations.Nullable;

public class qm_ implements BlockStateModelPart {
   public final BlockStateModelPart a;
   public final wz b;

   public qm_(wz var1, BlockStateModelPart var2) {
      this.a = var2;
      Objects.requireNonNull(var1);
      this.b = var1;
      super();
   }

   @Override
   public List getQuads(@Nullable Direction var1) {
      return new wk(this.b, this.a.getQuads(var1));
   }

   @Override
   public boolean useAmbientOcclusion() {
      return this.a.useAmbientOcclusion();
   }

   @Override
   public Baked particleMaterial() {
      return this.a.particleMaterial();
   }

   @Override
   public int materialFlags() {
      return this.a.materialFlags();
   }
}
