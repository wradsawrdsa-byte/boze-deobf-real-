/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.StringDecryptor;
import dev.boze.client.kY;
import dev.boze.client.nM;
import dev.boze.client.oW;
import dev.boze.client.q6;
import java.lang.invoke.CallSite;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.PlayerFaceExtractor;
import net.minecraft.client.multiplayer.PlayerInfo;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class oX
extends oW {
    private final PlayerInfo c;
    private double d;
    private double e;
    private int f;
    private static final long g = 40990413679998L;

    public oX(PlayerInfo playerInfo) {
        super(null, null);
        this.c = playerInfo;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        block23: {
            block24: {
                double d;
                double d9;
                block18: {
                    int n;
                    block19: {
                        oX oX2;
                        oX oX3;
                        block20: {
                            block21: {
                                Boolean bl;
                                q6 q62;
                                long l;
                                long l10;
                                block22: {
                                    block17: {
                                        double d10 = (Double)objectArray[0];
                                        d9 = (Double)objectArray[1];
                                        l10 = (Long)objectArray[2];
                                        long l11 = l10;
                                        long l12 = l11 ^ 0x759A236E5C75L;
                                        l = l11 ^ 0x4CB58DB6D001L;
                                        this.d = d10;
                                        CallSite callSite = StringDecryptor.a("r", (long)2258396095597282642L, (long)l10);
                                        Object[] objectArray2 = new Object[1];
                                        objectArray2[0] = l12;
                                        q62 = q6.a(objectArray2);
                                        try {
                                            if (!kY.aa.S.a().booleanValue()) break block17;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        bl = kY.aa.Y.a();
                                        break block22;
                                    }
                                    bl = nM.x.M.a();
                                }
                                Object[] objectArray3 = new Object[2];
                                objectArray3[1] = l;
                                objectArray3[0] = (boolean)bl;
                                d = q62.g(objectArray3);
                                if (l10 < 0L) break block23;
                                try {
                                    if (this.f != 0) break block18;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                oX3 = this;
                                n = (int)d;
                                if (l10 <= 0L) break block19;
                                oX3.f = n;
                                oX2 = this;
                                if (l10 <= 0L) break block20;
                                if (oX2.f % 2 != 0) break block21;
                                this.f -= 2;
                                if (l10 <= 0L) break block24;
                                break block18;
                            }
                            oX2 = this;
                        }
                        oX3 = oX2;
                        n = oX2.f - 1;
                    }
                    oX3.f = n;
                }
                this.e = d9 + d / 2.0 - (double)this.f / 2.0;
            }
            kY.aa.ag.add(this);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void b(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor;
        block5: {
            guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
            long l = (Long)objectArray[1];
            l = g ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)6708168317469116189L, (long)l);
            if (callSite == null) return;
            if (this.c != null) break block5;
            return;
        }
        PlayerFaceExtractor.extractRenderState(guiGraphicsExtractor, this.c.getSkin(), (int)this.d + 1, (int)this.e + 1, this.f);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method
}

