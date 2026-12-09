/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import net.minecraft.client.Minecraft;

public class r1
implements MinecraftAccess {
    private static final long a = 6894018429577L;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-3780074872022871945L, (long)l);
        Minecraft minecraft = r1.l;
        if (callSite == null) {
            if (minecraft == null) return false;
            minecraft = r1.l;
        }
        if (callSite == null) {
            try {
                if (minecraft.player == null) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            minecraft = r1.l;
        }
        if (minecraft.level == null) return false;
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-8506105261131623927L, (long)l);
        Minecraft minecraft = r1.l;
        if (callSite == null) {
            if (minecraft == null) return false;
            minecraft = r1.l;
        }
        if (callSite == null) {
            try {
                if (minecraft.player == null) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            minecraft = r1.l;
        }
        if (callSite == null) {
            try {
                if (minecraft.level == null) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            minecraft = r1.l;
        }
        boolean bl = minecraft.isSameThread();
        if (callSite != null) return bl;
        if (!bl) return false;
        return true;
    }

    static {
        long l = a ^ 0x29DD851A8DD8L;
        if (r1.b() != null) {
            r1.b((String[])new String[2]);
        }
    }
}

