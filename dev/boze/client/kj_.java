/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.fV;
import dev.boze.client.kh_;
import dev.boze.client.nM;
import dev.boze.client.qv_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;

public class kj_
extends kh_ {
    public static final kj_ N;
    private final Timer O;
    private static final long Q;
    private static final Map W;

    public kj_() {
        long l = Q ^ 0x208189AA12A2L;
        long l10 = l ^ 0x2BA50DA46E70L;
        super(l10, "Lag", "Shows lag spikes");
        this.O = new Timer();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        block32: {
            Boolean bl;
            qv_ qv_2;
            String string;
            long l;
            long l10;
            block34: {
                block31: {
                    block33: {
                        block30: {
                            StringBuilder stringBuilder;
                            block29: {
                                long l11;
                                block28: {
                                    l10 = (Long)objectArray[0];
                                    GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                                    long l12 = l10;
                                    l11 = l12 ^ 0x390D640CD002L;
                                    l = l12 ^ 0x448D1EED2533L;
                                    CallSite callSite = StringDecryptor.a("r", (long)-8943191425606346266L, (long)l10);
                                    Object[] objectArray2 = new Object[2];
                                    objectArray2[1] = 2500.0;
                                    objectArray2[0] = l11;
                                    try {
                                        if (this.O.a(objectArray2)) break block28;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    if (!(kj_.l.gui.screen() instanceof wo) || !wo.j.k) break block32;
                                }
                                long l13 = System.currentTimeMillis() - this.O.a(new Object[0]);
                                stringBuilder = new StringBuilder(Long.toString(l13));
                                Object[] objectArray3 = new Object[2];
                                objectArray3[1] = 1000.0;
                                objectArray3[0] = l11;
                                try {
                                    if (this.O.a(objectArray3)) break block29;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                while (stringBuilder.length() < 4) {
                                    try {
                                        stringBuilder.insert(0, "0");
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                }
                            }
                            string = "Server not responding for " + String.valueOf(stringBuilder) + " ms";
                            try {
                                if (!this.K.a().booleanValue()) break block30;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            qv_2 = this.L.a(new Object[0]);
                            break block33;
                        }
                        qv_2 = nM.x.J.a(new Object[0]);
                    }
                    try {
                        if (!this.K.a().booleanValue()) break block31;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = this.M.a();
                    break block34;
                }
                bl = nM.x.M.a();
            }
            Object[] objectArray4 = new Object[4];
            objectArray4[3] = (boolean)bl;
            objectArray4[2] = qv_2;
            objectArray4[1] = l;
            objectArray4[0] = string;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-8981879986437162900L, (long)l10);
        }
    }

    @Override
    public String d(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return "";
    }

    @EventHandler
    public void a(fV fV2) {
        long l = Q ^ 0x239018CDE1F3L;
        if (!(fV2.c instanceof ClientboundSystemChatPacket)) {
            this.O.a(new Object[0]);
        }
    }

    static {
        Q = 129338363937991L;
        W = new HashMap(13);
        N = new kj_();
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

