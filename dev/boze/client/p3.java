/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.oc_;
import dev.boze.client.p1;
import dev.boze.client.p2;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.state.MapRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;

public class p3
implements ClientTooltipComponent,
p1,
MinecraftAccess {
    private static final Identifier a;
    private final int b;
    private final MapRenderState c = new MapRenderState();
    private static final long d;

    public p3(int n) {
        this.b = n;
    }

    @Override
    public ClientTooltipComponent a(Object[] objectArray) {
        return this;
    }

    @Override
    public int getHeight(Font font) {
        return (int)(72.0 * oc_.x.C.a(new Object[0])) + 2;
    }

    @Override
    public int getWidth(Font font) {
        return (int)(72.0 * oc_.x.C.a(new Object[0]));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void extractImage(Font font, int n, int n10, int n11, int n12, GuiGraphicsExtractor guiGraphicsExtractor) {
        block7: {
            MapItemSavedData mapItemSavedData;
            float f;
            block8: {
                long l = d ^ 0xFF128CF268L;
                f = oc_.x.C.a(new Object[0]).floatValue();
                int n13 = (int)(144.0f * f);
                guiGraphicsExtractor.blit(RenderPipelines.GUI_TEXTURED, a, n, n10, 0.0f, 0.0f, n13, n13, n13, n13);
                mapItemSavedData = MapItem.getSavedData(new MapId(this.b), (Level)p3.l.level);
                Module[] moduleArray = p2.b();
                try {
                    if (moduleArray != null) break block7;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        throw new RuntimeException(matchException2);
                    }
                }
                if (mapItemSavedData != null) break block8;
                return;
            }
            guiGraphicsExtractor.pose().pushMatrix();
            guiGraphicsExtractor.pose().translate(n, n10);
            guiGraphicsExtractor.pose().scale(f, f);
            guiGraphicsExtractor.pose().translate(8.0f, 8.0f);
            l.getMapRenderer().extractRenderState(new MapId(this.b), mapItemSavedData, this.c);
            guiGraphicsExtractor.map(this.c);
            guiGraphicsExtractor.pose().popMatrix();
        }
        try {
            if (Module.u()) return;
            p2.b((Module[])new Module[3]);
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    static {
        d = 108324509748014L;
        String string = "textures/map/map_background.png";
        a = Identifier.parse(string);
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n10 = byArray.length;
        char[] cArray = new char[n10];
        for (int i = 0; i < n10; ++i) {
            char c;
            int n11 = 0xFF & byArray[i];
            if (n11 < 192) {
                cArray[n++] = (char)n11;
                continue;
            }
            if (n11 < 224) {
                c = (char)((char)(n11 & 0x1F) << 6);
                n11 = byArray[++i];
                c = (char)(c | (char)(n11 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n10 - 2) continue;
            c = (char)((char)(n11 & 0xF) << 12);
            n11 = byArray[++i];
            c = (char)(c | (char)(n11 & 0x3F) << 6);
            n11 = byArray[++i];
            c = (char)(c | (char)(n11 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

