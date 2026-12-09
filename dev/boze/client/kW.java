/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.a_;
import dev.boze.client.kf_;
import dev.boze.client.nM;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import dev.boze.client.uY;
import java.lang.invoke.CallSite;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class kW
extends kf_ {
    private final ModeOption K;
    private final BooleanOption L;
    private final BooleanOption M;
    private final rt_ N;
    private final rt_ O;
    private final rt_ P;
    private final BooleanOption Q;
    private final BooleanOption R;
    public static final kW S;
    private static final long T;
    private static final Map W;

    public kW() {
        long l;
        long l10 = l = T ^ 0x33005B2123C0L;
        long l11 = l10 ^ 0x673199846C47L;
        int n = (int)(l11 >>> 48);
        int n10 = (int)(l11 << 16 >>> 32);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x5FB1371EFB05L;
        long l13 = l10 ^ 0x1F7B87337826L;
        super((short)n, n10, n11, "TPS", "Shows the server's current TickRate", 40.0, 40.0);
        this.K = new ModeOption("Mode", a_.Average, "Which TPS value to display\n - Average: Average TPS across the sample window\n - Min: Lowest TPS in the sample window\n - Max: Highest TPS in the sample window\n - Latest: Most recent TPS sample\nThe sample window is 20 ticks\n");
        this.L = new BooleanOption("ShowPrefix", false, "Show prefix (TickRate)");
        this.M = new BooleanOption("Custom", false, "Use custom theme settings");
        this.N = new rt_(l12, "Prefix", qx_.I, "Prefix color", (Option)this.M);
        this.O = new rt_(l12, "Number", qx_.a, "Number color", (Option)this.M);
        this.P = new rt_(l12, "Suffix", qx_.j, "Suffix color", (Option)this.M);
        this.Q = new BooleanOption("Shadow", false, l13, "Text shadow", (Option)this.M);
        this.R = new BooleanOption("FlipOrder", false, l13, "Flip prefix and suffix order", (Option)this.M);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private float a(Object[] objectArray) {
        float f;
        long l = (Long)objectArray[0];
        long l10 = l = T ^ l;
        long l11 = l10 ^ 0x123D62A02646L;
        long l12 = l10 ^ 0x4FD4D7516C13L;
        long l13 = l10 ^ 0x1307D51B597BL;
        switch (((a_)this.K.a()).ordinal()) {
            default: {
                throw new MatchException(null, null);
            }
            case 0: {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l11;
                f = uY.a(objectArray2);
                return f;
            }
            case 1: {
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l13;
                f = uY.b(objectArray3);
                return f;
            }
            case 2: {
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l12;
                f = uY.c(objectArray4);
                return f;
            }
            case 3: 
        }
        f = uY.d(new Object[0]);
        return f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        Boolean bl;
        qv_ qv_2;
        qv_ qv_3;
        String string;
        String string2;
        kW kW2;
        qv_ qv_4;
        qv_ qv_5;
        boolean bl2;
        long l;
        long l10;
        block129: {
            block112: {
                block128: {
                    block111: {
                        block127: {
                            block110: {
                                kW kW3;
                                DecimalFormat decimalFormat;
                                long l11;
                                block123: {
                                    Boolean bl3;
                                    qv_ qv_6;
                                    qv_ qv_7;
                                    String string3;
                                    String string4;
                                    kW kW4;
                                    block126: {
                                        block109: {
                                            block125: {
                                                block108: {
                                                    block124: {
                                                        block107: {
                                                            kW kW5;
                                                            boolean bl4;
                                                            block114: {
                                                                boolean bl5;
                                                                block97: {
                                                                    Boolean bl6;
                                                                    qv_ qv_8;
                                                                    qv_ qv_9;
                                                                    qv_ qv_10;
                                                                    String string5;
                                                                    String string6;
                                                                    String string7;
                                                                    kW kW6;
                                                                    long l12;
                                                                    block122: {
                                                                        block106: {
                                                                            block121: {
                                                                                block105: {
                                                                                    block120: {
                                                                                        block104: {
                                                                                            block119: {
                                                                                                block103: {
                                                                                                    kW kW7;
                                                                                                    block98: {
                                                                                                        Boolean bl7;
                                                                                                        qv_ qv_11;
                                                                                                        qv_ qv_12;
                                                                                                        qv_ qv_13;
                                                                                                        String string8;
                                                                                                        String string9;
                                                                                                        String string10;
                                                                                                        kW kW8;
                                                                                                        block118: {
                                                                                                            block102: {
                                                                                                                block117: {
                                                                                                                    block101: {
                                                                                                                        block116: {
                                                                                                                            block100: {
                                                                                                                                block115: {
                                                                                                                                    block99: {
                                                                                                                                        Boolean bl8;
                                                                                                                                        block113: {
                                                                                                                                            block96: {
                                                                                                                                                l10 = (Long)objectArray[0];
                                                                                                                                                GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                                                                                                                                                long l13 = l10;
                                                                                                                                                l11 = l13 ^ 0x73AFF686D759L;
                                                                                                                                                l = l13 ^ 0x69ADB716DCE8L;
                                                                                                                                                l12 = l13 ^ 0x350B33C6ED39L;
                                                                                                                                                decimalFormat = new DecimalFormat("<UNRESOLVED_ZKM_STRING:dev/boze/client/kW.b>");
                                                                                                                                                CallSite callSite = StringDecryptor.a("r", (long)-8943191425606346266L, (long)l10);
                                                                                                                                                try {
                                                                                                                                                    if (!this.M.a().booleanValue()) break block96;
                                                                                                                                                }
                                                                                                                                                catch (MatchException matchException) {
                                                                                                                                                    throw matchException;
                                                                                                                                                }
                                                                                                                                                catch (MatchException matchException) {
                                                                                                                                                    throw matchException;
                                                                                                                                                }
                                                                                                                                                bl8 = this.R.a();
                                                                                                                                                break block113;
                                                                                                                                            }
                                                                                                                                            bl8 = nM.x.N.a();
                                                                                                                                        }
                                                                                                                                        bl5 = bl8;
                                                                                                                                        bl4 = this.L.a();
                                                                                                                                        if (l10 <= 0L) break block114;
                                                                                                                                        try {
                                                                                                                                            if (!bl4) break block97;
                                                                                                                                        }
                                                                                                                                        catch (MatchException matchException) {
                                                                                                                                            throw matchException;
                                                                                                                                        }
                                                                                                                                        catch (MatchException matchException) {
                                                                                                                                            throw matchException;
                                                                                                                                        }
                                                                                                                                        if (l10 <= 0L || !bl5) break block98;
                                                                                                                                        kW8 = this;
                                                                                                                                        string10 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kW.b>";
                                                                                                                                        Object[] objectArray2 = new Object[1];
                                                                                                                                        objectArray2[0] = l11;
                                                                                                                                        string9 = decimalFormat.format((double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-9080698268967875416L, (long)l10));
                                                                                                                                        string8 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kW.b>";
                                                                                                                                        kW kW9 = this;
                                                                                                                                        if (!kW9.M.a().booleanValue()) break block99;
                                                                                                                                        qv_13 = this.P.a(new Object[0]);
                                                                                                                                        break block115;
                                                                                                                                    }
                                                                                                                                    qv_13 = nM.x.J.a(new Object[0]);
                                                                                                                                }
                                                                                                                                try {
                                                                                                                                    if (!this.M.a().booleanValue()) break block100;
                                                                                                                                }
                                                                                                                                catch (MatchException matchException) {
                                                                                                                                    throw matchException;
                                                                                                                                }
                                                                                                                                catch (MatchException matchException) {
                                                                                                                                    throw matchException;
                                                                                                                                }
                                                                                                                                qv_12 = this.O.a(new Object[0]);
                                                                                                                                break block116;
                                                                                                                            }
                                                                                                                            qv_12 = nM.x.K.a(new Object[0]);
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            if (!this.M.a().booleanValue()) break block101;
                                                                                                                        }
                                                                                                                        catch (MatchException matchException) {
                                                                                                                            throw matchException;
                                                                                                                        }
                                                                                                                        catch (MatchException matchException) {
                                                                                                                            throw matchException;
                                                                                                                        }
                                                                                                                        qv_11 = this.N.a(new Object[0]);
                                                                                                                        break block117;
                                                                                                                    }
                                                                                                                    qv_11 = nM.x.L.a(new Object[0]);
                                                                                                                }
                                                                                                                try {
                                                                                                                    if (!this.M.a().booleanValue()) break block102;
                                                                                                                }
                                                                                                                catch (MatchException matchException) {
                                                                                                                    throw matchException;
                                                                                                                }
                                                                                                                catch (MatchException matchException) {
                                                                                                                    throw matchException;
                                                                                                                }
                                                                                                                bl7 = this.Q.a();
                                                                                                                break block118;
                                                                                                            }
                                                                                                            bl7 = nM.x.M.a();
                                                                                                        }
                                                                                                        Object[] objectArray3 = new Object[8];
                                                                                                        objectArray3[7] = l12;
                                                                                                        objectArray3[6] = (boolean)bl7;
                                                                                                        objectArray3[5] = qv_11;
                                                                                                        objectArray3[4] = qv_12;
                                                                                                        objectArray3[3] = qv_13;
                                                                                                        objectArray3[2] = string8;
                                                                                                        objectArray3[1] = string9;
                                                                                                        objectArray3[0] = string10;
                                                                                                        StringDecryptor.a("\u00fd", (Object)kW8, (Object)objectArray3, (long)-9137325369785706727L, (long)l10);
                                                                                                        if (l10 >= 0L) {
                                                                                                            return;
                                                                                                        }
                                                                                                    }
                                                                                                    try {
                                                                                                        kW6 = this;
                                                                                                        string7 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kW.b>";
                                                                                                        Object[] objectArray4 = new Object[1];
                                                                                                        objectArray4[0] = l11;
                                                                                                        string6 = decimalFormat.format((double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-9080698268967875416L, (long)l10));
                                                                                                        string5 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kW.b>";
                                                                                                        kW7 = this;
                                                                                                    }
                                                                                                    catch (MatchException matchException) {
                                                                                                        throw matchException;
                                                                                                    }
                                                                                                    catch (MatchException matchException) {
                                                                                                        throw matchException;
                                                                                                    }
                                                                                                    if (!kW7.M.a().booleanValue()) break block103;
                                                                                                    qv_10 = this.N.a(new Object[0]);
                                                                                                    break block119;
                                                                                                }
                                                                                                qv_10 = nM.x.L.a(new Object[0]);
                                                                                            }
                                                                                            try {
                                                                                                if (!this.M.a().booleanValue()) break block104;
                                                                                            }
                                                                                            catch (MatchException matchException) {
                                                                                                throw matchException;
                                                                                            }
                                                                                            catch (MatchException matchException) {
                                                                                                throw matchException;
                                                                                            }
                                                                                            qv_9 = this.O.a(new Object[0]);
                                                                                            break block120;
                                                                                        }
                                                                                        qv_9 = nM.x.K.a(new Object[0]);
                                                                                    }
                                                                                    try {
                                                                                        if (!this.M.a().booleanValue()) break block105;
                                                                                    }
                                                                                    catch (MatchException matchException) {
                                                                                        throw matchException;
                                                                                    }
                                                                                    catch (MatchException matchException) {
                                                                                        throw matchException;
                                                                                    }
                                                                                    qv_8 = this.P.a(new Object[0]);
                                                                                    break block121;
                                                                                }
                                                                                qv_8 = nM.x.J.a(new Object[0]);
                                                                            }
                                                                            try {
                                                                                if (!this.M.a().booleanValue()) break block106;
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw matchException;
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw matchException;
                                                                            }
                                                                            bl6 = this.Q.a();
                                                                            break block122;
                                                                        }
                                                                        bl6 = nM.x.M.a();
                                                                    }
                                                                    Object[] objectArray5 = new Object[8];
                                                                    objectArray5[7] = l12;
                                                                    objectArray5[6] = (boolean)bl6;
                                                                    objectArray5[5] = qv_8;
                                                                    objectArray5[4] = qv_9;
                                                                    objectArray5[3] = qv_10;
                                                                    objectArray5[2] = string5;
                                                                    objectArray5[1] = string6;
                                                                    objectArray5[0] = string7;
                                                                    StringDecryptor.a("\u00fd", (Object)kW6, (Object)objectArray5, (long)-9137325369785706727L, (long)l10);
                                                                    return;
                                                                }
                                                                bl4 = bl5;
                                                            }
                                                            if (!bl4) break block123;
                                                            try {
                                                                kW4 = this;
                                                                string4 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kW.b>";
                                                                Object[] objectArray6 = new Object[1];
                                                                objectArray6[0] = l11;
                                                                string3 = decimalFormat.format((double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)-9080698268967875416L, (long)l10));
                                                                kW5 = this;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw matchException;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw matchException;
                                                            }
                                                            if (!kW5.M.a().booleanValue()) break block107;
                                                            qv_7 = this.P.a(new Object[0]);
                                                            break block124;
                                                        }
                                                        qv_7 = nM.x.J.a(new Object[0]);
                                                    }
                                                    try {
                                                        if (!this.M.a().booleanValue()) break block108;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    qv_6 = this.O.a(new Object[0]);
                                                    break block125;
                                                }
                                                qv_6 = nM.x.K.a(new Object[0]);
                                            }
                                            try {
                                                if (!this.M.a().booleanValue()) break block109;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            bl3 = this.Q.a();
                                            break block126;
                                        }
                                        bl3 = nM.x.M.a();
                                    }
                                    bl2 = bl3;
                                    qv_5 = qv_6;
                                    qv_4 = qv_7;
                                    Object[] objectArray7 = new Object[6];
                                    objectArray7[5] = bl2;
                                    objectArray7[4] = qv_5;
                                    objectArray7[3] = qv_4;
                                    objectArray7[2] = l;
                                    objectArray7[1] = string3;
                                    objectArray7[0] = string4;
                                    StringDecryptor.a("\u00fd", (Object)kW4, (Object)objectArray7, (long)-9025084835472661686L, (long)l10);
                                    if (l10 > 0L) {
                                        return;
                                    }
                                }
                                try {
                                    kW2 = this;
                                    Object[] objectArray8 = new Object[1];
                                    objectArray8[0] = l11;
                                    string2 = decimalFormat.format((double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)-9080698268967875416L, (long)l10));
                                    string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kW.b>";
                                    kW3 = this;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (!kW3.M.a().booleanValue()) break block110;
                                qv_3 = this.O.a(new Object[0]);
                                break block127;
                            }
                            qv_3 = nM.x.K.a(new Object[0]);
                        }
                        try {
                            if (!this.M.a().booleanValue()) break block111;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        qv_2 = this.P.a(new Object[0]);
                        break block128;
                    }
                    qv_2 = nM.x.J.a(new Object[0]);
                }
                try {
                    if (!this.M.a().booleanValue()) break block112;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = this.Q.a();
                break block129;
            }
            bl = nM.x.M.a();
        }
        bl2 = bl;
        qv_5 = qv_2;
        qv_4 = qv_3;
        Object[] objectArray9 = new Object[6];
        objectArray9[5] = bl2;
        objectArray9[4] = qv_5;
        objectArray9[3] = qv_4;
        objectArray9[2] = l;
        objectArray9[1] = string;
        objectArray9[0] = string2;
        StringDecryptor.a("\u00fd", (Object)kW2, (Object)objectArray9, (long)-9025084835472661686L, (long)l10);
    }

    static {
        T = 28560133341498L;
        W = new HashMap(13);
        S = new kW();
    }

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

