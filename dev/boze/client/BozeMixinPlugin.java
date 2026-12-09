package dev.boze.client;

import java.util.List;
import java.util.Set;
import net.fabricmc.loader.api.FabricLoader;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

public class BozeMixinPlugin implements IMixinConfigPlugin {
   private static final String MIXIN_PACKAGE = "dev.boze.client.mixin";
   private static final String SODIUM_PACKAGE = "dev.boze.client.mixin.sodium";
   private static final String INDIGO_PACKAGE = "dev.boze.client.mixin.indigo";
   private boolean sodiumPresent;
   private boolean indigoPresent;

   @Override
   public void onLoad(String var1) {
      this.sodiumPresent = FabricLoader.getInstance().isModLoaded("sodium");
      this.indigoPresent = FabricLoader.getInstance().isModLoaded("fabric-renderer-indigo");
   }

   @Override
   public String getRefMapperConfig() {
      return null;
   }

   @Override
   public boolean shouldApplyMixin(String var1, String var2) {
      if (!var2.startsWith("dev.boze.client.mixin")) {
         throw new IllegalArgumentException("Mixin " + var2 + " is not in the mixin package");
      } else if (var2.startsWith("dev.boze.client.mixin.sodium")) {
         return this.sodiumPresent;
      } else {
         return var2.startsWith("dev.boze.client.mixin.indigo") ? this.indigoPresent : true;
      }
   }

   @Override
   public void acceptTargets(Set var1, Set var2) {
   }

   @Override
   public List getMixins() {
      return null;
   }

   @Override
   public void preApply(String var1, ClassNode var2, String var3, IMixinInfo var4) {
   }

   @Override
   public void postApply(String var1, ClassNode var2, String var3, IMixinInfo var4) {
   }
}
