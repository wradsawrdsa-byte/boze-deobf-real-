/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.hi_;
import dev.boze.client.i4;
import dev.boze.client.iw_;
import dev.boze.client.iz_;
import dev.boze.client.qt_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

public class hj_
extends hi_ {
    public final String g;
    public final iw_ h;
    private static final Map n = new HashMap(13);

    public hj_(iz_ iz_2, String string, double d, double d9, double d10, double d11, String string2, iw_ iw_2) {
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
            long l11 = l10 ^ 0x64EC4A79988DL;
            int n10 = (int)(l11 >>> 48);
            int n11 = (int)(l11 << 16 >>> 32);
            int n12 = (int)(l11 << 48 >>> 48);
            long l12 = l10 ^ 0x4E0E7053510FL;
            CallSite callSite = StringDecryptor.a("r", (long)6702810565422714226L, (long)l);
            if (callSite == false) {
                try {
                    if (n != 0) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                hj_.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
            }
            qt_ qt_2 = new qt_(149, 123, 211);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = new i4((char)n10, this.g, n11, (short)n12, qt_2, this.h);
            objectArray2[0] = l12;
            wo.j.d(objectArray2);
        }
    }
}

