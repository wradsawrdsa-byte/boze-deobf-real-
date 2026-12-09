/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.b8;
import dev.boze.client.fW;
import dev.boze.client.fY;
import dev.boze.client.mixin.AbstractSignEditScreenAccessor;
import dev.boze.client.r1;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ServerboundSignUpdatePacket;
import net.minecraft.world.level.block.entity.SignBlockEntity;

public class mp_
extends Module {
    public static final mp_ x;
    private String[] y;
    private static final long z;
    private static final Map C;

    public mp_() {
        long l = z ^ 0x2D6F1E9BD653L;
        long l10 = l ^ 0x646530E13E04L;
        super("AutoSign", "Captures the first sign you write after enabling, then auto-pastes\nthat text on every subsequent sign and closes the GUI immediately\n", ModuleCategory.Misc, l10);
        this.y = null;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.y = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fW fW2) {
        int n;
        String[] stringArray;
        String[] stringArray2;
        String string;
        int n10;
        String[] stringArray3;
        String[] stringArray4;
        String string2;
        int n11;
        String[] stringArray5;
        String[] stringArray6;
        String string3;
        int n12;
        String[] stringArray7;
        String[] stringArray8;
        String[] stringArray9;
        block50: {
            int n13;
            String[] stringArray10;
            long l = z ^ 0xDAFC68ED472L;
            stringArray9 = fW2.c;
            String string4 = b8.b();
            try {
                stringArray10 = stringArray9;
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
                if (!(stringArray10 instanceof ServerboundSignUpdatePacket)) return;
            }
            ServerboundSignUpdatePacket serverboundSignUpdatePacket = (ServerboundSignUpdatePacket)stringArray9;
            try {
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (this.y != null) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            stringArray9 = serverboundSignUpdatePacket.getLines();
            try {
                if (stringArray9 == null) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                n13 = stringArray9.length;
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
                if (n13 >= 4) break block50;
                return;
            }
        }
        boolean bl = false;
        for (String string5 : stringArray9) {
            try {
                try {
                    if (string5 == null) continue;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException4) {
                    throw new RuntimeException(matchException4);
                }
            }
            {
                if (string5.isEmpty()) continue;
            }
            bl = true;
            try {
                break;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        try {
            if (!bl) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            mp_ mp_2 = this;
            String[] stringArray11 = new String[4];
            String[] stringArray12 = stringArray11;
            stringArray8 = stringArray11;
            int n14 = 0;
            stringArray7 = stringArray9;
            n12 = 0;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException5) {
                throw new RuntimeException(matchException5);
            }
        }
        {
            string3 = stringArray7[n12] == null ? "" : stringArray9[0];
        }
        try {
            stringArray12[n14] = string3;
            String[] stringArray13 = stringArray8;
            stringArray6 = stringArray8;
            int n15 = 1;
            stringArray5 = stringArray9;
            n11 = 1;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException6) {
                throw new RuntimeException(matchException6);
            }
        }
        {
            string2 = stringArray5[n11] == null ? "" : stringArray9[1];
        }
        try {
            stringArray13[n15] = string2;
            String[] stringArray14 = stringArray6;
            stringArray4 = stringArray6;
            int n16 = 2;
            stringArray3 = stringArray9;
            n10 = 2;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException7) {
                throw new RuntimeException(matchException7);
            }
        }
        {
            string = stringArray3[n10] == null ? "" : stringArray9[2];
        }
        try {
            stringArray14[n16] = string;
            String[] stringArray15 = stringArray4;
            stringArray2 = stringArray4;
            int n17 = 3;
            stringArray = stringArray9;
            n = 3;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException8) {
                throw new RuntimeException(matchException8);
            }
        }
        {
            stringArray15[n17] = stringArray[n] == null ? "" : stringArray9[3];
        }
        mp_2.y = stringArray2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fY fY2) {
        AbstractSignEditScreen abstractSignEditScreen;
        Object object;
        block18: {
            Screen screen;
            long l = z ^ 0x1645661791F7L;
            long l10 = l ^ 0x74C51A587474L;
            String string = b8.b();
            try {
                if (this.y == null) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            object = fY2.d;
            try {
                screen = object;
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
                if (!(screen instanceof AbstractSignEditScreen)) return;
            }
            abstractSignEditScreen = (AbstractSignEditScreen)object;
            try {
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (!r1.a(objectArray)) return;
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
                if (mp_.l.getConnection() != null) break block18;
                return;
            }
        }
        object = (AbstractSignEditScreenAccessor)((Object)abstractSignEditScreen);
        SignBlockEntity signBlockEntity = object.getBlockEntity();
        try {
            if (signBlockEntity == null) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        BlockPos blockPos = signBlockEntity.getBlockPos();
        boolean bl = object.isFront();
        l.getConnection().send(new ServerboundSignUpdatePacket(blockPos, bl, this.y[0], this.y[1], this.y[2], this.y[3]));
        fY2.a(new Object[0]);
    }

    static {
        z = 69052282251675L;
        C = new HashMap(13);
        x = new mp_();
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

