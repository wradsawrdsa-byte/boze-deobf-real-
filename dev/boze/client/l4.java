/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.DoubleOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.a__;
import dev.boze.client.gH;
import dev.boze.client.nL;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

public class l4
extends Module {
    public static final l4 x;
    private final DoubleOption y;
    private boolean z;
    private static final long A;
    private static final Map D;

    private l4() {
        long l = A ^ 0x4A543BB7D745L;
        long l10 = l ^ 0x523FD77E0E03L;
        super("NoMissDelay", "Removes miss delay and swinging\nWarning: this is semi-blatant with AutoClicker, use Trigger instead\nThis is due to hit accuracy checks on some servers\n", ModuleCategory.Legit, l10);
        this.y = new DoubleOption("Chance", 1.0, 0.01, 1.0, 0.01, "Chance of removing miss delay\nAt 1.0, some servers may detect 100% hit accuracy and ban\n");
        this.z = true;
    }

    public boolean a(Object[] objectArray) {
        return this.z;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=1000)
    public void a(gH gH2) {
        block9: {
            int n;
            int n10;
            block8: {
                long l = A ^ 0x35FF32C77E24L;
                long l10 = l ^ 0x5E7661A204AL;
                n10 = nL.l();
                try {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l10;
                    objectArray[0] = a__.Vanilla;
                    n = gH2.a(objectArray);
                    if (n10 != 0) break block8;
                    if (n != 0) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                double d = Math.random() - this.y.a(new Object[0]);
                n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
            }
            try {
                if (n <= 0) break block9;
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
                this.z = false;
                if (n10 == 0) return;
            }
        }
        this.z = true;
    }

    static {
        A = 122787720206474L;
        D = new HashMap(13);
        x = new l4();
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

