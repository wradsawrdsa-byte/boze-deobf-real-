/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.hi_;
import dev.boze.client.i4;
import dev.boze.client.jf_;
import dev.boze.client.qt_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.Objects;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

public class hp_
extends hi_ {
    public final jf_ g;
    public final qt_ h;

    public hp_(i4 i42, String string, double d, double d9, double d10, double d11, jf_ jf_2, qt_ qt_2) {
        this.g = jf_2;
        this.h = qt_2;
        Objects.requireNonNull(i42);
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
            long l10 = l ^ 0x42D2878E2C06L;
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
                hp_.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
                this.g.a(this.h);
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            wo.j.c(objectArray2);
        }
    }
}

