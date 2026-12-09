/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.ct_;
import dev.boze.client.gF;
import dev.boze.client.rv_;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

public class np_
extends Module {
    public static final np_ x;
    private final rv_ y;
    private final BooleanOption z;
    private static final long A;
    private static final Map D;

    public np_() {
        long l = A ^ 0x257FB7A9B1C4L;
        long l10 = l ^ 0x3CC72DF6EFCEL;
        super("Parkour", "Automatically jumps for you on edges", ModuleCategory.Movement, l10);
        this.y = new rv_("TicksAhead", new double[]{1.0, 3.0}, 0.0, 5.0, 0.1, "Ticks ahead before edge to jump");
        this.z = new BooleanOption("Slabs", true, "Parkour on slabs");
        this.p = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gF var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        var2_2 = np_.A ^ 106829960150569L;
        var4_3 = ct_.b();
        try {
            v0 = np_.l.player.isShiftKeyDown();
        }
        catch (MatchException v1) {
            try {
                throw new RuntimeException(v1);
            }
            catch (MatchException v2) {
                try {
                    throw new RuntimeException(v2);
                }
                catch (MatchException v3) {
                    throw new RuntimeException(v3);
                }
            }
        }
        {
            if (v0 != false) return;
            // pseudo: if (np_.l.player.onGround()) goto lbl17
        }
lbl16:
        // 1 sources

        return;
lbl17:
        // 1 sources

        try {
            v4 = np_.l.level;
            v5 = np_.l.player;
            v6 = np_.l.player.getBoundingBox();
            v7 = np_.l.player.getDeltaMovement().x;
            v8 = this.y.d(new Object[0]);
        }
        catch (MatchException v9) {
            try {
                throw new RuntimeException(v9);
            }
            catch (MatchException v10) {
                throw new RuntimeException(v10);
            }
        }
        {
            v11 = v7 * v8;
            v12 = this.z.a() != false ? -0.45 : -0.6;
        }
        try {
            if (v4.noCollision(v5, v6.move(v11, v12, np_.l.player.getDeltaMovement().z * this.y.d(new Object[0]))) == false) return;
            var1_1.f = true;
            this.y.e(new Object[0]);
            return;
        }
        catch (MatchException v13) {
            throw new RuntimeException(v13);
        }
    }

    static {
        A = 121495110328262L;
        D = new HashMap(13);
        x = new np_();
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

