/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Event;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import net.minecraft.client.multiplayer.chat.GuiMessageTag;
import net.minecraft.network.chat.Component;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class fT
extends Event {
    private static final fT c;
    private Component d;
    private GuiMessageTag e;
    private boolean f;
    private static final long h;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static fT a(Object[] objectArray) {
        block6: {
            boolean bl;
            long l;
            block7: {
                block5: {
                    Component component = (Component)objectArray[0];
                    l = (Long)objectArray[1];
                    GuiMessageTag guiMessageTag = (GuiMessageTag)objectArray[2];
                    l = h ^ l;
                    c.b(new Object[]{false});
                    fT.c.d = component;
                    CallSite callSite = StringDecryptor.a("r", (long)4013720745433645811L, (long)l);
                    fT.c.e = guiMessageTag;
                    fT.c.f = false;
                    if (callSite == false) break block6;
                    try {
                        if (StringDecryptor.a("r", (long)3794797299864421917L, (long)l) == false) break block5;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = false;
                    break block7;
                }
                bl = true;
            }
            StringDecryptor.a("r", (boolean)bl, (long)3839826952565045192L, (long)l);
        }
        return c;
    }

    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - void declaration
     */
    public void c(Object[] objectArray) {
        Object var5_5 = null;
        Component component = (Component)objectArray[0];
        long l = (Long)objectArray[1];
        l = h ^ l;
        this.d = component;
        CallSite callSite = StringDecryptor.a("r", (long)-8979421068926978526L, (long)l);
        this.f = true;
        if (StringDecryptor.a("r", (long)-9189315945564900660L, (long)l) == false) {
            // pseudo: void var5_5;
            StringDecryptor.a("r", (int)(++var5_5), (long)-9193032872223268174L, (long)l);
        }
    }

    public boolean b(Object[] objectArray) {
        return this.f;
    }

    static {
        h = 17961984619440L;
        long l = h ^ 0x373477D7E4C3L;
        c = new fT();
        fT.b((int)36);
    }
}

