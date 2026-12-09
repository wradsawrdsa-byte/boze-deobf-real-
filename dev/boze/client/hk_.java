/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.hi_;
import dev.boze.client.iN;
import dev.boze.client.iw_;
import dev.boze.client.iz_;
import dev.boze.client.qr_;
import dev.boze.client.qt_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

public class hk_
extends hi_ {
    public final String g;
    public final iw_ h;
    private static final Map n = new HashMap(13);

    public hk_(iz_ iz_2, String string, double d, double d9, double d10, double d11, String string2, iw_ iw_2) {
        this.g = string2;
        this.h = iw_2;
        Objects.requireNonNull(iz_2);
        super(string, d, d9, d10, d11);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        block6: {
            int n = (Integer)objectArray[0];
            long l = (Long)objectArray[1];
            long l10 = l;
            long l11 = l10 ^ 0x4E0E7053510FL;
            long l12 = l10 ^ 0x19C6D8400815L;
            CallSite callSite = StringDecryptor.a("r", (long)6755873232217521921L, (long)l);
            if (callSite != false) {
                try {
                    if (n != 0) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                hk_.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
            }
            qr_ qr_2 = new qr_();
            qr_2.d.add(new qt_(149, 123, 211));
            qr_2.d.add(new qt_(123, 148, 211));
            qr_2.g = 0.1f;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = new iN(l12, this.g, qr_2, this.h);
            objectArray2[0] = l11;
            wo.j.d(objectArray2);
        }
    }
}

