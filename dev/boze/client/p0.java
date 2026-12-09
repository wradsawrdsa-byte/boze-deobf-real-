/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import dev.boze.client.oc_;
import dev.boze.client.p1;
import dev.boze.client.p2;
import dev.boze.client.vT;
import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.object.banner.BannerFlagModel;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.BannerItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BannerPatternLayers;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class p0
implements ClientTooltipComponent,
p1,
MinecraftAccess {
    private final DyeColor a;
    private final BannerPatternLayers b;
    private final BannerFlagModel c;
    private static final long d = 74218850325724L;

    public p0(ItemStack itemStack, long l) {
        long l10 = (l = d ^ l) ^ 0x32B143838D6EL;
        this.a = ((BannerItem)itemStack.getItem()).getColor();
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = itemStack.getOrDefault(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY);
        this.b = StringDecryptor.a("r", (Object)objectArray, (long)-765986077630991559L, (long)l);
        ModelPart modelPart = p0.l.getEntityModels().bakeLayer(ModelLayers.STANDING_BANNER_FLAG);
        this.c = new BannerFlagModel(modelPart);
    }

    public p0(DyeColor dyeColor, BannerPatternLayers bannerPatternLayers, int n, short s, int n10) {
        long l = ((long)n << 32 | (long)s << 48 >>> 32 | (long)n10 << 48 >>> 48) ^ d;
        long l10 = l ^ 0x4C5C043109B4L;
        this.a = dyeColor;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = bannerPatternLayers;
        this.b = StringDecryptor.a("r", (Object)objectArray, (long)8179897387554863075L, (long)l);
        ModelPart modelPart = p0.l.getEntityModels().bakeLayer(ModelLayers.STANDING_BANNER_FLAG);
        this.c = new BannerFlagModel(modelPart);
    }

    private static BannerPatternLayers a(Object[] objectArray) {
        BannerPatternLayers bannerPatternLayers = (BannerPatternLayers)objectArray[0];
        long l = (Long)objectArray[1];
        l = d ^ l;
        List<BannerPatternLayers.Layer> list = bannerPatternLayers.layers().stream().filter(layer -> layer.pattern().isBound()).toList();
        if (list.size() == bannerPatternLayers.layers().size()) {
            return bannerPatternLayers;
        }
        return new BannerPatternLayers(list);
    }

    // removed duplicate method

    @Override
    public int getHeight(Font font) {
        return (int)(80.0 * oc_.x.F.a(new Object[0]));
    }

    @Override
    public int getWidth(Font font) {
        return (int)(40.0 * oc_.x.F.a(new Object[0]));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void extractImage(Font font, int n, int n10, int n11, int n12, GuiGraphicsExtractor guiGraphicsExtractor) {
        block5: {
            boolean bl;
            block7: {
                block6: {
                    long l = d ^ 0x368950B23A2FL;
                    int n13 = n11 / 2 - StringDecryptor.a("\u00fd", (Object)this, null, (long)-6132377481739271960L, (long)l) / 2;
                    Module[] moduleArray = p2.b();
                    try {
                        guiGraphicsExtractor.guiRenderState.addPicturesInPictureState(new vT(this.c, this.a, this.b, n13 + n, n10, n13 + n + StringDecryptor.a("\u00fd", (Object)this, null, (long)-6132377481739271960L, (long)l), n10 + StringDecryptor.a("\u00fd", (Object)this, null, (long)-6129801684584469755L, (long)l), guiGraphicsExtractor.scissorStack.peek(), (int)(32.0 * oc_.x.F.a(new Object[0]))));
                        if (moduleArray == null) break block5;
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
                        if (!Module.t()) break block6;
                    }
                    bl = false;
                    break block7;
                }
                bl = true;
            }
            Module.r((boolean)bl);
        }
    }
}

