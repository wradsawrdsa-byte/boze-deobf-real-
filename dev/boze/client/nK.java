/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.di_;
import dev.boze.client.gT;
import dev.boze.client.r1;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;

public class nK
extends Module {
    public static final nK x;
    public final BooleanOption y;
    public final IntOption z;
    public final FloatOption A;
    public final BooleanOption B;
    public static int C;
    private static final long D;
    private static final Map G;

    public nK() {
        long l = D ^ 0x2B6AE32263E2L;
        long l10 = l ^ 0x7446E6BDCB9L;
        super("FullBright", "Makes the world brighter", ModuleCategory.Render, l10);
        this.y = new BooleanOption("Gamma", true, "Change gamma (global fullbright)");
        this.z = new IntOption("Brightness", 15, 1, 15, 1, "Brightness for light");
        this.A = new FloatOption("Ambient", 0.0f, 0.0f, 1.0f, 0.05f, "Ambient light");
        this.B = new BooleanOption("HeldItems", false, "Render held items in full brightness");
    }

    @Override
    public void l() {
        long l = D ^ 0x2F68FA827F17L;
        long l10 = l ^ 0x28CC25FECD98L;
        try {
            C = 0;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (r1.a(objectArray)) {
                nK.l.levelExtractor.allChanged();
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gT gT2) {
        block11: {
            Minecraft minecraft;
            block12: {
                int n;
                int n10;
                block10: {
                    long l = D ^ 0x64DB70B9B013L;
                    n10 = di_.b();
                    try {
                        n = C;
                        if (n10 != 0) break block10;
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
                        if (n == this.z.a(new Object[0])) break block11;
                    }
                    n = this.z.a(new Object[0]);
                }
                try {
                    C = n;
                    minecraft = l;
                    if (n10 != 0) break block12;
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
                    if (minecraft.levelRenderer == null) break block11;
                }
                minecraft = l;
            }
            minecraft.levelExtractor.allChanged();
        }
    }

    static {
        D = 101060042718871L;
        G = new HashMap(13);
        x = new nK();
        C = 0;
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

