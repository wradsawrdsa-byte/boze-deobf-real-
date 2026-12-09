/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.ModeOption;
import dev.boze.client.StringDecryptor;
import dev.boze.client.a8;
import dev.boze.client.fV;
import dev.boze.client.kt_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;

public class kB
extends kt_ {
    public static final kB Q;
    private final ModeOption R;
    private static final long S;
    private long T;
    private static final long U;
    private static final Map cb;

    public kB() {
        long l = U ^ 0x4EBD30262427L;
        long l10 = l ^ 0x72C24CB1572FL;
        long l11 = l10 >>> 16;
        int n = (int)(l10 << 48 >>> 48);
        super(l11, "OnlineTime", "Shows how long you've been online", (char)n);
        this.R = new ModeOption("Mode", a8.Server, "What to track\n - Server: Time since joining the current server\n - Client: Time since opening Minecraft\n");
        this.T = System.currentTimeMillis();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            CallSite callSite = StringDecryptor.a("r", (long)-409139694471651241L, (long)l);
            kB kB2 = this;
            if (callSite != null) {
                try {
                    if (kB2.T != 0L) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                kB2 = this;
            }
            kB2.T = System.currentTimeMillis();
        }
    }

    @EventHandler
    public void a(fV fV2) {
        long l = U ^ 0x4FBFCD78BBB2L;
        if (fV2.c instanceof ClientboundLoginPacket) {
            this.T = System.currentTimeMillis();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String d(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        long l12;
        block7: {
            block6: {
                l12 = (Long)objectArray[0];
                l11 = l12 ^ 0x77724D376F8EL;
                CallSite callSite = StringDecryptor.a("r", (long)-5946967145411037315L, (long)l12);
                l10 = System.currentTimeMillis();
                kB kB2 = this;
                if (callSite != null) {
                    try {
                        if (kB2.R.a() != a8.Server) break block6;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    kB2 = this;
                }
                l = kB2.T;
                break block7;
            }
            l = S;
        }
        long l13 = l10 - l;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l11;
        objectArray2[0] = l13;
        return StringDecryptor.a("r", (Object)objectArray2, (long)-5856387747696657325L, (long)l12);
    }

    @Override
    public String e(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kB.e>";
    }

    private static String a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (Long)objectArray[1];
        l10 = U ^ l10;
        long l11 = l / 0L;
        long l12 = l11 / 0L;
        long l13 = l11 % 0L / 0L;
        long l14 = l11 % 0L;
        if (l12 > 0L) {
            return String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/kB.a>", l12, l13, l14);
        }
        return String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/kB.a>", l13, l14);
    }

    static {
        U = 67248515472321L;
        cb = new HashMap(13);
        Q = new kB();
        S = System.currentTimeMillis();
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

