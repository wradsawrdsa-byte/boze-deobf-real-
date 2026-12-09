/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.fU;
import java.lang.invoke.CallSite;
import net.minecraft.network.protocol.Packet;

public class fW
extends fU {
    private static final long e = 78804347075378L;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public fW(Packet packet, long l) {
        block6: {
            boolean bl;
            block7: {
                block5: {
                    l = e ^ l;
                    this.c = packet;
                    CallSite callSite = StringDecryptor.a("r", (long)-8695144118098085552L, (long)l);
                    this.b(new Object[]{false});
                    if (callSite == null) break block6;
                    try {
                        if (StringDecryptor.a("r", (long)-8657383699564169874L, (long)l) == false) break block5;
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
            StringDecryptor.a("r", (boolean)bl, (long)-8774470946185313093L, (long)l);
        }
    }
}

