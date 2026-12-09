/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.hi_;
import dev.boze.client.i4;
import dev.boze.client.qt_;
import java.lang.invoke.CallSite;
import java.util.Objects;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;
import org.lwjgl.glfw.GLFW;

public class hn_
extends hi_ {
    public final qt_ g;

    public hn_(i4 i42, String string, double d, double d9, double d10, double d11, qt_ qt_2) {
        this.g = qt_2;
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
        block18: {
            qt_ qt_2;
            String string;
            int n = (Integer)objectArray[0];
            long l = (Long)objectArray[1];
            long l10 = l ^ 0x126D4EE39765L;
            CallSite callSite = StringDecryptor.a("r", (long)6702810565422714226L, (long)l);
            if (callSite == false) {
                try {
                    if (n != 0) break block18;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                hn_.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
            }
            String string2 = string = GLFW.glfwGetClipboardString((long)hn_.l.getWindow().handle());
            if (callSite == false) {
                try {
                    if (string2 == null) break block18;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                string2 = string.trim();
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = string2;
            objectArray2[0] = l10;
            qt_ qt_3 = qt_2 = i4.a(objectArray2);
            if (callSite == false) {
                try {
                    if (qt_3 == null) break block18;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.g.d = qt_2.d;
                this.g.e = qt_2.e;
                qt_3 = this.g;
            }
            qt_3.f = qt_2.f;
        }
    }
}

