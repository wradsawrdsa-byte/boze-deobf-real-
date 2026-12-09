/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.FloatOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.g7;
import java.lang.invoke.CallSite;
import net.minecraft.world.item.MaceItem;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class g9
extends g7
implements MinecraftAccess {
    private final Timer a = new Timer();
    private final FloatOption c;

    public g9(FloatOption floatOption) {
        this.c = floatOption;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public int a(Object[] objectArray) {
        float f;
        block37: {
            boolean bl;
            long l;
            block38: {
                block36: {
                    CallSite callSite;
                    CallSite callSite2;
                    long l10;
                    double d;
                    block33: {
                        block34: {
                            float f5;
                            d = (Double)objectArray[0];
                            l = (Long)objectArray[1];
                            l10 = l ^ 0x44BD1D876B29L;
                            callSite2 = StringDecryptor.a("r", (long)4146794320339428223L, (long)l);
                            float f10 = g9.l.player.getAttackStrengthScale(-this.c.a(new Object[0]).floatValue() * g9.l.player.getCurrentItemAttackStrengthDelay() * 0.5f) - 1.0f;
                            float f11 = f10 == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1);
                            if (callSite2 == null) {
                                f11 = f11 >= 0 ? 1.0f : 0.0f;
                            }
                            f = f5 = f11;
                            if (callSite2 == null) {
                                block32: {
                                    try {
                                        if (f != false) break block32;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    boolean bl2 = g9.l.player.getMainHandItem().getItem() instanceof MaceItem;
                                    if (!bl2) break block32;
                                    double d9 = g9.l.player.fallDistance - 0.0;
                                    f = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
                                    callSite = callSite2;
                                    if (l < 0L) break block33;
                                    if (callSite != null) break block34;
                                    if (f > 0) {
                                        f5 = 1.0f;
                                    }
                                }
                                f = f5;
                            }
                        }
                        callSite = callSite2;
                    }
                    if (l >= 0L) {
                        if (callSite == null) {
                            block35: {
                                try {
                                    if (f != false) break block35;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                this.a.a(new Object[0]);
                                return 0;
                            }
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = 1000.0 / d;
                            objectArray2[0] = l10;
                            f = (float)this.a.a(objectArray2);
                        }
                        callSite = callSite2;
                    }
                    if (callSite == null) {
                        f = f != false ? 1.0f : 0.0f;
                    }
                    if (callSite2 == null) break block37;
                    try {
                        if (StringDecryptor.a("r", (long)4066945710932282052L, (long)l) == false) break block36;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = false;
                    break block38;
                }
                bl = true;
            }
            StringDecryptor.a("r", (boolean)bl, (long)4148004229655640849L, (long)l);
        }
        return (int)f;
    }

    // removed duplicate method
}

