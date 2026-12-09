/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.kf_;
import dev.boze.client.nM;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public abstract class kh_
extends kf_ {
    public final BooleanOption K;
    public final rt_ L;
    public final BooleanOption M;
    private static final long P = 134452548672405L;
    private static final Map T = new HashMap(13);

    public kh_(long l, String string, String string2) {
        long l10 = l = P ^ l;
        long l11 = l10 ^ 0x4905A96B6D3DL;
        int n = (int)(l11 >>> 48);
        int n10 = (int)(l11 << 16 >>> 32);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x718507F1FA7FL;
        long l13 = l10 ^ 0x314FB7DC795CL;
        super((short)n, n10, n11, string, string2, 20.0, 20.0);
        this.K = new BooleanOption("Custom", false, "Use custom theme settings");
        this.L = new rt_(l12, "Text", qx_.j, "Text color", (Option)this.K);
        this.M = new BooleanOption("Shadow", false, l13, "Text shadow", (Option)this.K);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        Boolean bl;
        qv_ qv_2;
        CallSite callSite;
        long l;
        long l10;
        block15: {
            BooleanOption booleanOption;
            block14: {
                block12: {
                    CallSite callSite2;
                    block13: {
                        block11: {
                            l10 = (Long)objectArray[0];
                            GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                            long l11 = l10;
                            long l12 = l11 ^ 0xA69BB9C3F1AL;
                            l = l11 ^ 0x448D1EED2533L;
                            callSite2 = StringDecryptor.a("r", (long)-8977030351085358495L, (long)l10);
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l12;
                            callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-9128743147874790790L, (long)l10);
                            kh_ kh_2 = this;
                            if (callSite2 == false) {
                                try {
                                    if (!kh_2.K.a().booleanValue()) break block11;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                kh_2 = this;
                            }
                            qv_2 = kh_2.L.a(new Object[0]);
                            break block13;
                        }
                        qv_2 = nM.x.J.a(new Object[0]);
                    }
                    booleanOption = this.K;
                    if (callSite2 != false) break block14;
                    try {
                        if (!booleanOption.a().booleanValue()) break block12;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = this.M.a();
                    break block15;
                }
                booleanOption = nM.x.M;
            }
            bl = booleanOption.a();
        }
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = (boolean)bl;
        objectArray3[2] = qv_2;
        objectArray3[1] = l;
        objectArray3[0] = callSite;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-8981879986437162900L, (long)l10);
    }

    public abstract String d(Object[] var1);

    private static String c(byte[] byArray) {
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

