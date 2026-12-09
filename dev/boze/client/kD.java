/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.kt_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.multiplayer.ClientPacketListener;

public class kD
extends kt_ {
    public static final kD Q;
    private static final long R;
    private static final Map U;

    public kD() {
        long l = R ^ 0x17D082B14DF1L;
        long l10 = l ^ 0x486992548720L;
        long l11 = l10 >>> 16;
        int n = (int)(l10 << 48 >>> 48);
        super(l11, "PlayerCount", "Shows the number of players on the server", (char)n);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String d(Object[] objectArray) {
        ClientPacketListener clientPacketListener;
        block5: {
            long l = (Long)objectArray[0];
            CallSite callSite = StringDecryptor.a("r", (long)-5946967145411037315L, (long)l);
            clientPacketListener = kD.l.getConnection();
            if (callSite == null) return String.valueOf(clientPacketListener.getOnlinePlayers().size());
            if (clientPacketListener != null) break block5;
            return "1";
        }
        clientPacketListener = l.getConnection();
        return String.valueOf(clientPacketListener.getOnlinePlayers().size());
    }

    @Override
    public String e(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kD.e>";
    }

    static {
        R = 104384609575448L;
        U = new HashMap(13);
        Q = new kD();
    }

    private static String d(byte[] byArray) {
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

