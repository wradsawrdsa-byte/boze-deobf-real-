/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.di_;
import dev.boze.client.f2;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;

public class nE
extends Module {
    public static final nE x;
    public final BooleanOption y;
    public final FloatOption z;
    private final BooleanOption A;
    private final FloatOption B;
    private static final long C;
    private static final Map F;

    public nE() {
        long l;
        long l10 = l = C ^ 0x4C41292464F7L;
        long l11 = l10 ^ 0x3A28A9897DDBL;
        int n = (int)(l11 >>> 32);
        int n10 = (int)(l11 << 32 >>> 48);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x5AA7A2B27A80L;
        super("CameraClip", "Clip the camera through walls when in third person", ModuleCategory.Render, l12);
        this.y = new BooleanOption("Clip", true, "Clip the camera through walls");
        this.z = new FloatOption("Distance", 4.0f, 1.0f, 20.0f, 0.2f, "Camera distance");
        this.A = new BooleanOption("ScrollZoom", true, "Zoom by scrolling");
        this.B = new FloatOption("Sensitivity", 1.0f, 0.1f, 10.0f, n, 0.1f, "Scroll sensitivity", (short)n10, this.A, n11);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(f2 f22) {
        Minecraft minecraft;
        block10: {
            long l = C ^ 0x14A650076362L;
            int n = di_.c();
            try {
                if (this.A.a() == false) return;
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
                        throw new RuntimeException(matchException3);
                    }
                }
            }
            {
                minecraft = nE.l;
                if (n == 0) break block10;
                if (minecraft.gui.screen() != null) return;
            }
            minecraft = nE.l;
        }
        try {
            if (minecraft.options.getCameraType().isFirstPerson()) return;
            this.z.c(new Object[]{Float.valueOf(Mth.clamp(this.z.a(new Object[0]).floatValue() - this.B.a(new Object[0]).floatValue() * (float)f22.d, 1.0f, 20.0f))});
            f22.a(new Object[0]);
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    static {
        C = 106798005477307L;
        F = new HashMap(13);
        x = new nE();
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

