/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.uN;
import dev.boze.client.uO;
import dev.boze.client.uP;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.multiplayer.ServerData;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class d6
extends Enum
implements MinecraftAccess {
    public static final d6 Hypixel;
    public static final d6 Generic;
    private uP a;
    private static final /* synthetic */ d6[] b;
    private static final long d;
    private static final Map g;

    public static d6[] values() {
        return (d6[])b.clone();
    }

    public static d6 valueOf(String string) {
        return Enum.valueOf(d6.class, string);
    }

    public uP a(Object[] objectArray) {
        return this.a;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private d6() {
        Object var3_2 = null;
        // pseudo: void var3_2;
        // pseudo: void var2_-1;
        // pseudo: void var1_-1;
        this.a = var3_2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    // removed duplicate method

    static {
        d = 6337786204660L;
        long l = d ^ 0x5D61BF38F999L;
        g = new HashMap(13);
        d6.b((boolean)true);
        Hypixel = new d6("Hypixel", 0, (uP)new uO());
        Generic = new d6("Generic", 1, (uP)new uN());
        b = d6.a(new Object[0]);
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

