/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.systems.RenderPass;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ql_
implements MinecraftAccess {
    private static int[] a;
    private static final long b;

    public static void a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        double d10 = (Double)objectArray[2];
        double d11 = (Double)objectArray[3];
        a = new int[]{(int)Math.round(d * (double)l.getWindow().getGuiScale()), (int)Math.round((double)l.getWindow().getHeight() - (d9 + d11) * (double)l.getWindow().getGuiScale()), (int)Math.round(d10 * (double)l.getWindow().getGuiScale()), (int)Math.round(d11 * (double)l.getWindow().getGuiScale())};
    }

    public static void b(Object[] objectArray) {
        a = null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        b = 10281484597882L;
        a = null;
    }
}

