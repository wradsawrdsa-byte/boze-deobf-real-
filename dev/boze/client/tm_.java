/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.platform.InputConstants;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.mixin.KeyBindingAccessor;
import java.lang.invoke.CallSite;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.Gui;
import net.minecraft.world.entity.player.Input;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class tm_
implements MinecraftAccess {
    private static final long a = 34075886220672L;

    public static boolean a(Object[] objectArray) {
        InputConstants.Key key = ((KeyBindingAccessor)((Object)tm_.l.options.keyShift)).getKey();
        return InputConstants.isKeyDown(l.getWindow(), key.getValue());
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)4366241772347082840L, (long)l);
        Gui gui = tm_.l.gui;
        if (callSite != null) {
            try {
                if (gui == null) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            gui = tm_.l.gui;
        }
        if (gui.screen() == null) return false;
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method
}

