/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.StringDecryptor;
import dev.boze.client.ek_;
import dev.boze.client.sQ;
import dev.boze.client.sW;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.File;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class fj_
extends ek_ {
    private static final long f = 1164538111472L;
    private static final Map i = new HashMap(13);

    public fj_() {
        super("savemap", "SaveMap", "Save the map you're holding to boze/maps", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.executes(commandContext -> {
            long l = f ^ 0x6E0394753A5EL;
            long l10 = l ^ 0x39F04303229AL;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            this.g(objectArray);
            return 1;
        });
        literalArgumentBuilder.then(fj_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fj_.c>"}).executes(commandContext -> {
            long l;
            long l10 = l = f ^ 0x2867B9D8EF78L;
            long l11 = l10 ^ 0x77CA714E5871L;
            long l12 = l10 ^ 0x5068753FC7A1L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l11;
            File file = fj_.a(objectArray);
            file.mkdirs();
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = file;
            objectArray2[0] = l12;
            sW.a(objectArray2);
            return 1;
        }));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void g(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        long l12;
        block25: {
            block24: {
                long l13 = (Long)objectArray[0];
                long l14 = l13 = f ^ l13;
                l12 = l14 ^ 0x9513C01CA3DL;
                l11 = l14 ^ 0x6540B471B40DL;
                l10 = l14 ^ 0x30BEF3E80C3AL;
                l = l14 ^ 0x33BD1007DBE0L;
                CallSite callSite = StringDecryptor.a("r", (long)2072859150470556333L, (long)l13);
                if (callSite == false) break block24;
                if (fj_.l.player != null && fj_.l.level != null) break block25;
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l10;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "You're not in a world";
                this.f(objectArray2);
            }
            return;
        }
        ItemStack itemStack = fj_.l.player.getItemInHand(InteractionHand.MAIN_HAND);
        if (itemStack.getItem() != Items.FILLED_MAP) {
            itemStack = fj_.l.player.getItemInHand(InteractionHand.OFF_HAND);
        }
        if (itemStack.getItem() != Items.FILLED_MAP) {
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = l10;
            objectArray3[1] = new Object[0];
            objectArray3[0] = "Hold a filled map in either hand";
            this.f(objectArray3);
            return;
        }
        MapId mapId = itemStack.get(DataComponents.MAP_ID);
        if (mapId == null) {
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = l10;
            objectArray4[1] = new Object[0];
            objectArray4[0] = "That map has no id";
            this.f(objectArray4);
            return;
        }
        MapItemSavedData mapItemSavedData = MapItem.getSavedData(mapId, (Level)fj_.l.level);
        if (mapItemSavedData == null) {
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = l10;
            objectArray5[1] = new Object[0];
            objectArray5[0] = "No map data received yet, try again in a moment";
            this.f(objectArray5);
            return;
        }
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l12;
        File file = fj_.a(objectArray6);
        if (!file.exists() && !file.mkdirs()) {
            Object[] objectArray7 = new Object[3];
            objectArray7[2] = l10;
            objectArray7[1] = new Object[0];
            objectArray7[0] = "Couldn't create " + file.getAbsolutePath();
            this.f(objectArray7);
            return;
        }
        File file2 = new File(file, mapId.id() + ".png");
        try {
            Object[] objectArray8 = new Object[2];
            objectArray8[1] = l11;
            objectArray8[0] = mapItemSavedData;
            ImageIO.write((RenderedImage)fj_.a(objectArray8), "png", file2);
        }
        catch (Exception exception) {
            Object[] objectArray9 = new Object[3];
            objectArray9[2] = l10;
            objectArray9[1] = new Object[0];
            objectArray9[0] = "Failed to save: " + exception.getMessage();
            this.f(objectArray9);
            return;
        }
        Object[] objectArray10 = new Object[3];
        objectArray10[2] = l;
        objectArray10[1] = new Object[0];
        objectArray10[0] = "Saved map " + mapId.id() + " to " + file2.getAbsolutePath();
        this.d(objectArray10);
    }

    private static BufferedImage a(Object[] objectArray) {
        MapItemSavedData mapItemSavedData = (MapItemSavedData)objectArray[0];
        long l = (Long)objectArray[1];
        l = f ^ l;
        BufferedImage bufferedImage = new BufferedImage(128, 128, 2);
        int n = 0;
        CallSite callSite = StringDecryptor.a("r", (long)-3658855677223765168L, (long)l);
        while (n < 128) {
            block5: {
                for (int i = 0; i < 128; ++i) {
                    bufferedImage.setRGB(n, i, MapColor.getColorFromPackedId(mapItemSavedData.colors[n + i * 128]));
                    if (callSite != false) {
                        continue;
                    }
                    break block5;
                }
                ++n;
            }
            if (callSite != false) continue;
        }
        return bufferedImage;
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = f ^ l;
        IntegratedServer integratedServer = fj_.l.getSingleplayerServer();
        CallSite callSite = StringDecryptor.a("r", (long)2894136832696852035L, (long)l);
        IntegratedServer integratedServer2 = integratedServer;
        if (callSite == false) return integratedServer2.getWorldData().getLevelName();
        if (integratedServer2 != null) {
            integratedServer2 = integratedServer;
            return integratedServer2.getWorldData().getLevelName();
        }
        ServerData serverData = fj_.l.getCurrentServer();
        if (serverData == null) return "unknown";
        try {
            if (serverData.ip == null) return "unknown";
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        String string = serverData.ip;
        if (string.isBlank()) return "unknown";
        return serverData.ip;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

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

