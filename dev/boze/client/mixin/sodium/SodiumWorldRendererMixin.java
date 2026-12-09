/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.caffeinemc.mods.sodium.client.render.SodiumWorldRenderer
 *  net.caffeinemc.mods.sodium.client.util.FogParameters
 */
package dev.boze.client.mixin.sodium;

import dev.boze.client.n_;
import dev.boze.client.ob_;
import net.caffeinemc.mods.sodium.client.render.SodiumWorldRenderer;
import net.caffeinemc.mods.sodium.client.util.FogParameters;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value={SodiumWorldRenderer.class}, remap=false)
public class SodiumWorldRendererMixin {
    @Unique
    private static final FogParameters NO_FOG;
    private static final long a;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @ModifyVariable(method={"setupTerrain"}, at=@At(value="HEAD"), argsOnly=true, ordinal=0)
    private FogParameters modifyFogParameters(FogParameters fogParameters) {
        long l = a ^ 0x26B844D46732L;
        long l10 = l ^ 0x71F6EC4B57FDL;
        if (n_.x.m(new Object[0])) return NO_FOG;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        if (!ob_.A(objectArray)) return fogParameters;
        return NO_FOG;
    }

    static {
        a = 93205071645094L;
        NO_FOG = new FogParameters(0.0f, 0.0f, 0.0f, 0.0f, Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE);
    }
}

