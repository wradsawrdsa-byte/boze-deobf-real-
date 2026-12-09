/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.cR;
import dev.boze.client.ct_;
import dev.boze.client.gH;
import dev.boze.client.gc_;
import dev.boze.client.lc_;
import dev.boze.client.r1;
import dev.boze.client.sE;
import dev.boze.client.tm_;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

public class ns_
extends Module {
    public static final ns_ x;
    private final ModeOption y;
    private final IntOption z;
    private final IntOption A;
    private static final long B;
    private static final Map E;

    public ns_() {
        long l = B ^ 0xBDE5391BEA3L;
        long l10 = l ^ 0x44387F2B5B78L;
        super("SafeWalk", "Prevents you from falling off edges", ModuleCategory.Movement, l10);
        this.y = new ModeOption("Mode", cR.Grim, "SafeWalk mode\n - Ghost: Sneaks at edges (legit, for ghost mode)\n - Grim: Sneaks at edges (for Grim anticheat)\n - NCP: Movement modification (for NCP servers)\n", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = B ^ 0x36A95F2167CL;
                    long l10 = l ^ 0x619BF49ED46AL;
                    String string = ct_.b();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l10;
                        if (lc_.x.b(objectArray)) break block2;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block3;
                }
                bl = false;
            }
            return bl;
        });
        this.z = new IntOption("Delay", 1, 0, 10, 1, "Sneak delay\nWorks backwards\nHigher values = sneak earlier\n", () -> {
            boolean bl;
            long l = B ^ 0x39C25C5EC700L;
            long l10 = l ^ 0x6DB4B5FD2AE3L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) != cR.NCP;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.A = new IntOption("MinDrop", 0, 0, 256, 1, "Only protect when the drop ahead is at least this many blocks down\n0 = always protect (off)\nLets you walk off small ledges while still stopping deep/void falls\nSo you can leave SafeWalk on without toggling for normal movement\n");
        this.p = true;
    }

    private cR a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = B ^ l) ^ 0xEA6F6CE0BE2L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        if (StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)objectArray2, (long)-1457958401046610235L, (long)l) != false) {
            return cR.Ghost;
        }
        return (cR)this.y.a();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        long l;
        long l10 = l = B ^ 0x4CA05B712597L;
        long l11 = l10 ^ 0x28CC25FECD98L;
        long l12 = l10 ^ 0x18D6B2D2C874L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l11;
            if (!r1.a(objectArray)) return;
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
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            if (this.a(objectArray) == cR.NCP) return;
        }
        ns_.l.options.keyShift.setDown(false);
    }

    @EventHandler
    public void a(gH gH2) {
        long l;
        long l10;
        block5: {
            long l11;
            long l12 = l11 = B ^ 0x5D36941D3035L;
            l10 = l12 ^ 0x2F1FCDEAD082L;
            long l13 = l12 ^ 0x9407DBEDDD6L;
            l = l12 ^ 0x4913A266DBB7L;
            String string = ct_.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l13;
                if (this.a(objectArray) == cR.NCP) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (!ns_.l.player.isFallFlying()) break block5;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = (int)this.A.a(new Object[0]);
        objectArray[1] = l;
        objectArray[0] = (int)this.z.a(new Object[0]);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = sE.b(objectArray);
        objectArray2[0] = l10;
        tm_.a(objectArray2);
    }

    @EventHandler
    public void a(gc_ gc_2) {
        long l;
        long l10 = l = B ^ 0x4FD7004315D3L;
        long l11 = l10 ^ 0x8F1305C79DDL;
        long l12 = l10 ^ 0x1BA1E9E0F830L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            if (this.a(objectArray) != cR.NCP) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (ns_.l.player.isFallFlying()) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = (int)this.A.a(new Object[0]);
        objectArray[1] = l11;
        objectArray[0] = gc_2.e;
        gc_2.e = sE.b(objectArray);
    }

    static {
        B = 61716499080215L;
        E = new HashMap(13);
        x = new ns_();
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

