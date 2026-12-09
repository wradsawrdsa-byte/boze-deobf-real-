/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundClientTickEndPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class o9 {
    private Vec3 a;
    private Vec3 b = Vec3.ZERO;
    private boolean c;
    private boolean d;
    private static final long e = 83445728644396L;

    public void a(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        boolean bl = (Boolean)objectArray[1];
        this.a = vec3;
        this.b = Vec3.ZERO;
        this.c = false;
        this.d = bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        block23: {
            Object object;
            block24: {
                block25: {
                    o9 o92;
                    Object object2;
                    CallSite callSite;
                    long l;
                    block26: {
                        Packet packet;
                        block27: {
                            Vec3 vec3;
                            Vec3 vec32;
                            block28: {
                                block22: {
                                    l = (Long)objectArray[0];
                                    packet = (Packet)objectArray[1];
                                    l = e ^ l;
                                    callSite = StringDecryptor.a("r", (long)7709407357604940233L, (long)l);
                                    object2 = packet instanceof ServerboundMovePlayerPacket;
                                    if (callSite == false) break block26;
                                    if (!object2) break block27;
                                    ServerboundMovePlayerPacket serverboundMovePlayerPacket = (ServerboundMovePlayerPacket)packet;
                                    this.d = StringDecryptor.a("\u00fd", (Object)serverboundMovePlayerPacket, (long)7529747852867299359L, (long)l);
                                    if (StringDecryptor.a("\u00fd", (Object)serverboundMovePlayerPacket, (long)7723461254841016913L, (long)l) == false) {
                                        return;
                                    }
                                    vec32 = new Vec3((double)StringDecryptor.a("\u00fd", (Object)serverboundMovePlayerPacket, (double)0.0, (long)7721904445028124876L, (long)l), (double)StringDecryptor.a("\u00fd", (Object)serverboundMovePlayerPacket, (double)0.0, (long)7631709300173744970L, (long)l), (double)StringDecryptor.a("\u00fd", (Object)serverboundMovePlayerPacket, (double)0.0, (long)7620086513864590663L, (long)l));
                                    try {
                                        if (this.a != null) break block22;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    vec3 = Vec3.ZERO;
                                    break block28;
                                }
                                vec3 = vec32.subtract(this.a);
                            }
                            this.b = vec3;
                            this.a = vec32;
                            this.c = true;
                            object2 = callSite;
                            if (l < 0L) break block26;
                            if (object2) break block23;
                        }
                        object2 = packet instanceof ServerboundClientTickEndPacket;
                    }
                    if (l >= 0L && callSite != false) {
                        try {
                            if (!object2) break block23;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        o92 = this;
                        object = callSite;
                        if (l <= 0L) break block24;
                        if (!object) break block25;
                        object2 = o92.c;
                    }
                    if (!object2) {
                        this.b = Vec3.ZERO;
                    }
                    o92 = this;
                }
                object = false;
            }
            o92.c = object;
        }
    }

    // removed duplicate method
}

