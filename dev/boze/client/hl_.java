/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.hi_;
import dev.boze.client.iU;
import dev.boze.client.iw_;
import dev.boze.client.iz_;
import dev.boze.client.k5;
import dev.boze.client.qs_;
import dev.boze.client.qt_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

public class hl_
extends hi_ {
    public final String g;
    public final iw_ h;
    private static final Map n = new HashMap(13);

    public hl_(iz_ iz_2, String string, double d, double d9, double d10, double d11, String string2, iw_ iw_2) {
        this.g = string2;
        this.h = iw_2;
        Objects.requireNonNull(iz_2);
        super(string, d, d9, d10, d11);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        block7: {
            long l;
            long l10;
            block6: {
                int n = (Integer)objectArray[0];
                long l11 = (Long)objectArray[1];
                long l12 = l11;
                l10 = l12 ^ 0x3628FFFA19EFL;
                l = l12 ^ 0x4E0E7053510FL;
                CallSite callSite = StringDecryptor.a("r", (long)6702810565422714226L, (long)l11);
                if (callSite != false) break block6;
                if (n != 0) break block7;
                hl_.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
            }
            qs_ qs_2 = new qs_(this.g);
            qs_2.e.add(new qt_(149, 123, 211));
            qs_2.e.add(new qt_(123, 148, 211));
            HashMap hashMap = k5.x.y;
            synchronized (hashMap) {
                k5.x.y.put(this.g, qs_2);
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = new iU(this.g, qs_2, l10, this.h);
            objectArray2[0] = l;
            wo.j.d(objectArray2);
        }
    }
}

