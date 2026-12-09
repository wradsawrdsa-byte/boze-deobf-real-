/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client;

import dev.boze.client.ChatUtility;
import dev.boze.client.StringDecryptor;
import dev.boze.client.hi_;
import dev.boze.client.i4;
import dev.boze.client.qt_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;
import org.lwjgl.glfw.GLFW;

public class hm_
extends hi_ {
    public final qt_ g;
    private static final Map k = new HashMap(13);

    public hm_(i4 i42, String string, double d, double d9, double d10, double d11, qt_ qt_2) {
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
        block6: {
            int n = (Integer)objectArray[0];
            long l = (Long)objectArray[1];
            long l10 = l ^ 0x4B33C9F9BCE3L;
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
                hm_.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
            }
            String string = String.format("#%02X%02X%02X", this.g.d, this.g.e, this.g.f);
            GLFW.glfwSetClipboardString((long)hm_.l.getWindow().handle(), (CharSequence)string);
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = new Object[]{string};
            objectArray2[2] = "(highlight)%s(default) copied to clipboard";
            objectArray2[1] = "Colors";
            objectArray2[0] = l10;
            ChatUtility.d(objectArray2);
        }
    }

    private static String a(byte[] byArray) {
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

