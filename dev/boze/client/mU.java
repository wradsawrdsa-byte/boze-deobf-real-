/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Timer;
import dev.boze.client.b8;
import dev.boze.client.gT;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.player.PlayerModelPart;

public class mU
extends Module {
    public static final mU x;
    private final FloatOption y;
    private final BooleanOption z;
    private Timer A;
    private static final long B;
    private static final Map E;

    public mU() {
        long l = B ^ 0x2E37FD17EA39L;
        long l10 = l ^ 0x191B41F49027L;
        super("SkinBlinker", "Flashes your skin parts", ModuleCategory.Misc, l10);
        this.y = new FloatOption("Delay", 0.0f, 0.0f, 20.0f, 0.1f, "Delay in seconds");
        this.z = new BooleanOption("Random", true, "Randomize skin parts to flash");
        this.A = new Timer();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gT gT2) {
        block23: {
            long l = B ^ 0x70392C1CD7A1L;
            long l10 = l ^ 0x2F0251DB3A16L;
            String string = b8.b();
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = (double)(this.y.a(new Object[0]).floatValue() * 1000.0f);
                objectArray[0] = l10;
                if (!this.A.a(objectArray)) break block23;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            boolean bl = false;
            for (PlayerModelPart playerModelPart : PlayerModelPart.values()) {
                boolean bl2;
                boolean bl3;
                block26: {
                    block25: {
                        block24: {
                            boolean bl4;
                            bl3 = mU.l.options.isModelPartEnabled(playerModelPart);
                            try {
                                try {
                                    bl4 = this.z.a();
                                }
                                catch (MatchException matchException) {
                                    throw new RuntimeException(matchException);
                                }
                            }
                            catch (MatchException matchException) {
                                try {
                                    throw new RuntimeException(matchException);
                                }
                                catch (MatchException matchException2) {
                                    try {
                                        throw new RuntimeException(matchException2);
                                    }
                                    catch (MatchException matchException3) {
                                        try {
                                            throw new RuntimeException(matchException3);
                                        }
                                        catch (MatchException matchException4) {
                                            throw new RuntimeException(matchException4);
                                        }
                                    }
                                }
                            }
                            {
                                if (!bl4) break block24;
                                double d = Math.random() - 0.5;
                                bl2 = (d == 0.0 ? 0 : (d < 0.0 ? -1 : 1)) < 0;
                            }
                            break block26;
                        }
                        try {
                            if (bl3) break block25;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        bl2 = true;
                        break block26;
                    }
                    bl2 = false;
                }
                boolean bl5 = bl2;
                try {
                    if (bl5 == bl3) continue;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                mU.l.options.setModelPart(playerModelPart, bl5);
                bl = true;
            }
            try {
                if (bl) {
                    mU.l.options.broadcastOptions();
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            this.A.a(new Object[0]);
        }
    }

    static {
        B = 71382060284882L;
        E = new HashMap(13);
        x = new mU();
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

