/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.gX;
import dev.boze.client.p0;
import dev.boze.client.p2;
import dev.boze.client.p3;
import dev.boze.client.qt_;
import dev.boze.client.rI;
import dev.boze.client.tN;
import dev.boze.client.tR;
import dev.boze.client.tl_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.state.MapRenderState;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BannerItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class oc_
extends Module {
    public static final oc_ x;
    public static final qt_ y;
    public static int z;
    private final rI A;
    private final BooleanOption B;
    public final DoubleOption C;
    private final BooleanOption D;
    private final BooleanOption E;
    public final DoubleOption F;
    private final BooleanOption G;
    public final DoubleOption H;
    private final BooleanOption I;
    private static final long J;
    private static final Map M;

    public oc_() {
        long l;
        long l10 = l = J ^ 0x7A0EB0D825FAL;
        long l11 = l10 ^ 0x7B88E806E18DL;
        long l12 = l10 ^ 0x7B02BCEC1532L;
        long l13 = l10 ^ 0x39CDCA353A9DL;
        super("Tooltips", "Better inventory tooltips", ModuleCategory.Render, l13);
        this.A = new rI("Bind", tl_.a(new Object[0]), "Bind for showing tooltips, unbind to always show");
        this.B = new BooleanOption("Maps", true, "Map tooltips");
        this.C = new DoubleOption("Scale", 1.0, 0.1, 2.0, 0.05, "Map tooltip scale", l12, this.B);
        this.D = new BooleanOption("InSlot", false, l11, "Render filled maps in their hotbar slots", (Option)this.B);
        this.E = new BooleanOption("Banners", true, "Banner tooltips");
        this.F = new DoubleOption("Scale", 1.0, 0.1, 2.0, 0.05, "Banner tooltip scale", l12, this.E);
        this.G = new BooleanOption("Containers", true, "Container tooltips");
        this.H = new DoubleOption("Scale", 1.0, 0.1, 2.0, 0.05, "Container tooltip scale", l12, this.G);
        this.I = new BooleanOption("MatchColor", true, l11, "Match tooltip color to shulker dye color", (Option)this.G);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gX var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object[] v25 = new Object[0];
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object[] v32 = new Object[0];
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object[] v36 = new Object[0];
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object[] v42 = new Object[0];
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object[] v46 = new Object[0];
        Object[] v47 = new Object[0];
        Object[] v5 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        long var20_11 = 0L;
        Object var22_12 = null;
        Object var23_13 = null;
        Object var23_14 = null;
        Object var24_15 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block80: {
            block79: {
                block78: {
                    block77: {
                        v0 = var2_2 = oc_.J ^ 83464428239324L;
                        var4_3 = v0 ^ 73330066194470L;
                        var6_4 = v0 ^ 3833675462863L;
                        var8_5 = v0 ^ 90333466531790L;
                        var10_6 = v0 ^ 79105592997634L;
                        var12_7 = v0 ^ 36722603607662L;
                        var14_8 = v0 ^ 27012271949391L;
                        var16_9 = v0 ^ 97601900451256L;
                        var18_10 = v0 ^ 31391114702537L;
                        var20_11 = v0 ^ 56622688756756L;
                        var22_12 = p2.b();
                        try {
                            v1 = new Object[1];
                            v1[0] = var10_6;
                            v2 = this.A.a(new Object[0]).a(v1);
                        }
                        catch (MatchException v3) {
                            try {
                                throw new RuntimeException(v3);
                            }
                            catch (MatchException v4) {
                                throw new RuntimeException(v4);
                            }
                        }
                        {
                            if (!v2) break block77;
                        }
                        v5 = new Object[1];
                        v5[0] = var8_5;
                        if (!this.A.a(new Object[0]).d(v5)) {
                            return;
                        }
                    }
                    try {
                        v6 = var1_1.c.getItem();
                    }
                    catch (MatchException v7) {
                        try {
                            throw new RuntimeException(v7);
                        }
                        catch (MatchException v8) {
                            try {
                                throw new RuntimeException(v8);
                            }
                            catch (MatchException v9) {
                                throw new RuntimeException(v9);
                            }
                        }
                    }
                    {
                        if (v6 != Items.FILLED_MAP) { /* pseudo: GOTO lbl68 */ }
                        v10 = this.B.a();
                    }
                    if (!v10) { /* pseudo: GOTO lbl68 */ }
                    var23_13 = var1_1.c.get(DataComponents.MAP_ID);
                    try {
                        if (var23_13 != null) {
                            var1_1.b = new p3(var23_13.id());
                        }
                    }
                    catch (MatchException v11) {
                        throw new RuntimeException(v11);
                    }
                    try {
                        return;
lbl68:
                        // 2 sources

                        v12 = var1_1.c.getItem();
                    }
                    catch (MatchException v13) {
                        throw new RuntimeException(v13);
                    }
                    try {
                        try {
                            if (!(v12 instanceof BannerItem)) { /* pseudo: GOTO lbl_1000 */ }
                        }
                        catch (MatchException v14) {
                            throw new RuntimeException(v14);
                        }
                    }
                    catch (MatchException v15) {
                        try {
                            throw new RuntimeException(v15);
                        }
                        catch (MatchException v16) {
                            try {
                                throw new RuntimeException(v16);
                            }
                            catch (MatchException v17) {
                                try {
                                    throw new RuntimeException(v17);
                                }
                                catch (MatchException v18) {
                                    try {
                                        throw new RuntimeException(v18);
                                    }
                                    catch (MatchException v19) {
                                        throw new RuntimeException(v19);
                                    }
                                }
                            }
                        }
                    }
                    {
                        v20 = this.E.a();
                        if (!v20) { /* pseudo: GOTO lbl_1000 */ }
                    }
                    var1_1.b = new p0(var1_1.c, var4_3);
                    return;
lbl_1000:
                    // 2 sources

                    {
                        v21 = var1_1.c.has(DataComponents.PROVIDES_BANNER_PATTERNS);
                    }
                    try {
                        if (!v21) break block78;
                    }
                    catch (MatchException v22) {
                        try {
                            throw new RuntimeException(v22);
                        }
                        catch (MatchException v23) {
                            try {
                                throw new RuntimeException(v23);
                            }
                            catch (MatchException v24) {
                                throw new RuntimeException(v24);
                            }
                        }
                    }
                    {
                        if (!this.E.a().booleanValue()) break block78;
                    }
                    v25 = new Object[2];
                    v25[1] = var16_9;
                    v25[0] = var1_1.c;
                    var1_1.b = this.b(v25);
                    return;
                }
                try {
                    if (var1_1.c.getItem() == Items.SHIELD) {
                    }
                    // pseudo: GOTO lbl179
                }
                catch (MatchException v26) {
                    try {
                        throw new RuntimeException(v26);
                    }
                    catch (MatchException v27) {
                        try {
                            throw new RuntimeException(v27);
                        }
                        catch (MatchException v28) {
                            try {
                                throw new RuntimeException(v28);
                            }
                            catch (MatchException v29) {
                                try {
                                    throw new RuntimeException(v29);
                                }
                                catch (MatchException v30) {
                                    throw new RuntimeException(v30);
                                }
                            }
                        }
                    }
                }
                {
                    v31 = this.E.a();
                    if (!v31) { /* pseudo: GOTO lbl179 */ }
                }
                if (var1_1.c.getOrDefault(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY).layers().isEmpty() != false) return;
                try {
                    v32 = new Object[2];
                    v32[1] = var1_1.c;
                    v32[0] = var18_10;
                    var1_1.b = this.a(v32);
                    return;
lbl179:
                    // 2 sources

                    v33 = this.G.a();
                }
                catch (MatchException v34) {
                    throw new RuntimeException(v34);
                }
                try {
                    try {
                        if (v33 == false) return;
                    }
                    catch (MatchException v35) {
                        throw new RuntimeException(v35);
                    }
                    v36 = new Object[2];
                    v36[1] = var1_1.c;
                    v36[0] = var12_7;
                    v37 = tN.a(v36);
                }
                catch (MatchException v38) {
                    throw new RuntimeException(v38);
                }
                try {
                    try {
                        if (v37) break block79;
                    }
                    catch (MatchException v39) {
                        throw new RuntimeException(v39);
                    }
                }
                catch (MatchException v40) {
                    try {
                        throw new RuntimeException(v40);
                    }
                    catch (MatchException v41) {
                        throw new RuntimeException(v41);
                    }
                }
                {
                    if (var1_1.c.getItem() != Items.ENDER_CHEST) return;
                }
            }
            var23_14 = new ItemStack[27];
            v42 = new Object[3];
            v42[2] = var23_14;
            v42[1] = var1_1.c;
            v42[0] = var20_11;
            tN.a(v42);
            var24_15 = new p2(var23_14);
            try {
                if (!this.I.a().booleanValue()) break block80;
            }
            catch (MatchException v43) {
                try {
                    throw new RuntimeException(v43);
                }
                catch (MatchException v44) {
                    try {
                        throw new RuntimeException(v44);
                    }
                    catch (MatchException v45) {
                        throw new RuntimeException(v45);
                    }
                }
            }
            {
                if (var1_1.c.getItem() == Items.ENDER_CHEST) break block80;
            }
            v46 = new Object[2];
            v46[1] = var14_8;
            v46[0] = var1_1.c;
            v47 = new Object[2];
            v47[1] = tR.a(v46);
            v47[0] = var6_4;
            var24_15.b = oc_.a(v47);
        }
        var1_1.b = var24_15;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        int n;
        int n10;
        ItemStack itemStack;
        GuiGraphicsExtractor guiGraphicsExtractor;
        block35: {
            Object object;
            block34: {
                guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
                Player player = (Player)objectArray[1];
                itemStack = (ItemStack)objectArray[2];
                n10 = (Integer)objectArray[3];
                n = (Integer)objectArray[4];
                long l = (Long)objectArray[5];
                long l10 = (l = J ^ l) ^ 0x79693FF8CB1CL;
                CallSite callSite = StringDecryptor.a("r", (long)3544707391038144844L, (long)l);
                object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)3607836353490328460L, (long)l);
                if (callSite != null) return (boolean)object;
                try {
                    if (object == false) break block34;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = this.B.a();
                if (l <= 0L) return (boolean)object;
                if (object == false) break block34;
                object = this.D.a();
                if (l <= 0L) return (boolean)object;
                if (object == false) break block34;
                oc_ oc_2 = this;
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l10;
                objectArray2[1] = itemStack;
                objectArray2[0] = player;
                if (StringDecryptor.a("\u00fd", (Object)oc_2, (Object)objectArray2, (long)3609757149027403683L, (long)l) != false) break block35;
            }
            object = false;
            return (boolean)object;
        }
        MapId mapId = itemStack.get(DataComponents.MAP_ID);
        if (itemStack.getItem() != Items.FILLED_MAP) return false;
        try {
            if (mapId == null) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (oc_.l.level == null) {
            return false;
        }
        MapItemSavedData mapItemSavedData = MapItem.getSavedData(mapId, (Level)oc_.l.level);
        if (mapItemSavedData == null) {
            return false;
        }
        MapRenderState mapRenderState = new MapRenderState();
        l.getMapRenderer().extractRenderState(mapId, mapItemSavedData, mapRenderState);
        guiGraphicsExtractor.pose().pushMatrix();
        guiGraphicsExtractor.pose().translate(n10, n);
        guiGraphicsExtractor.pose().scale(0.125f, 0.125f);
        guiGraphicsExtractor.map(mapRenderState);
        guiGraphicsExtractor.pose().popMatrix();
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean b(Object[] objectArray) {
        Player player = (Player)objectArray[0];
        ItemStack itemStack = (ItemStack)objectArray[1];
        long l = (Long)objectArray[2];
        l = J ^ l;
        int n = 0;
        CallSite callSite = StringDecryptor.a("r", (long)2631819595860268283L, (long)l);
        while (n < 0) {
            block4: {
                if (l <= 0L) break block4;
                if (player.getInventory().getItem(n) == itemStack) {
                    return true;
                }
                ++n;
            }
            if (callSite == null) continue;
        }
        boolean bl = false;
        if (l < 0L) return bl;
        return bl;
    }

    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        J = 57192461295275L;
        M = new HashMap(13);
        x = new oc_();
        y = new qt_(15, 50, 25);
        z = -1;
    }

    private static String b(byte[] byArray) {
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

