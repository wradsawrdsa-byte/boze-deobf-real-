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

public class kP
extends kf_ {
    public static final kP K;
    private final BooleanOption L;
    private final BooleanOption M;
    private final rt_ N;
    private final rt_ O;
    private final rt_ P;
    private final BooleanOption Q;
    private final BooleanOption R;
    private static final long S;
    private static final Map V;

    public kP() {
        long l;
        long l10 = l = S ^ 0x2DA26A30D2A8L;
        long l11 = l10 ^ 0x19230755A4C2L;
        int n = (int)(l11 >>> 48);
        int n10 = (int)(l11 << 16 >>> 32);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x21A3A9CF3380L;
        long l13 = l10 ^ 0x616919E2B0A3L;
        super((short)n, n10, n11, "HP", "Shows your current health\nHint: .set hp background false\nOverrides global HUD background\nIf you want to have this by cross-hair\n", 40.0, 40.0);
        this.L = new BooleanOption("ShowPrefix", false, "Show prefix (Health)");
        this.M = new BooleanOption("Custom", false, "Use custom theme settings");
        this.N = new rt_(l12, "Prefix", qx_.O, "Prefix color", (Option)this.M);
        this.O = new rt_(l12, "Number", qx_.a, "Number color", (Option)this.M);
        this.P = new rt_(l12, "Suffix", qx_.j, "Suffix color", (Option)this.M);
        this.Q = new BooleanOption("Shadow", false, l13, "Text shadow", (Option)this.M);
        this.R = new BooleanOption("FlipOrder", false, l13, "Flip prefix and suffix order", (Option)this.M);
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
        kP kP2;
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
                                kP kP3;
                                String string3;
                                block123: {
                                    Boolean bl3;
                                    qv_ qv_6;
                                    qv_ qv_7;
                                    String string4;
                                    String string5;
                                    kP kP4;
                                    block126: {
                                        block109: {
                                            block125: {
                                                block108: {
                                                    block124: {
                                                        block107: {
                                                            kP kP5;
                                                            boolean bl4;
                                                            block114: {
                                                                boolean bl5;
                                                                block97: {
                                                                    Boolean bl6;
                                                                    qv_ qv_8;
                                                                    qv_ qv_9;
                                                                    qv_ qv_10;
                                                                    String string6;
                                                                    String string7;
                                                                    String string8;
                                                                    kP kP6;
                                                                    long l11;
                                                                    block122: {
                                                                        block106: {
                                                                            block121: {
                                                                                block105: {
                                                                                    block120: {
                                                                                        block104: {
                                                                                            block119: {
                                                                                                block103: {
                                                                                                    kP kP7;
                                                                                                    block98: {
                                                                                                        Boolean bl7;
                                                                                                        qv_ qv_11;
                                                                                                        qv_ qv_12;
                                                                                                        qv_ qv_13;
                                                                                                        String string9;
                                                                                                        String string10;
                                                                                                        String string11;
                                                                                                        kP kP8;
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
                                                                                                                                                long l12 = l10;
                                                                                                                                                l = l12 ^ 0x69ADB716DCE8L;
                                                                                                                                                l11 = l12 ^ 0x350B33C6ED39L;
                                                                                                                                                string3 = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/kP.b>", Float.valueOf(kP.l.player.getHealth() + kP.l.player.getAbsorptionAmount()));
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
                                                                                                                                        if (l10 < 0L) break block114;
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
                                                                                                                                        kP8 = this;
                                                                                                                                        string11 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kP.b>";
                                                                                                                                        string10 = string3;
                                                                                                                                        string9 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kP.b>";
                                                                                                                                        kP kP9 = this;
                                                                                                                                        if (!kP9.M.a().booleanValue()) break block99;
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
                                                                                                        Object[] objectArray2 = new Object[8];
                                                                                                        objectArray2[7] = l11;
                                                                                                        objectArray2[6] = (boolean)bl7;
                                                                                                        objectArray2[5] = qv_11;
                                                                                                        objectArray2[4] = qv_12;
                                                                                                        objectArray2[3] = qv_13;
                                                                                                        objectArray2[2] = string9;
                                                                                                        objectArray2[1] = string10;
                                                                                                        objectArray2[0] = string11;
                                                                                                        StringDecryptor.a("\u00fd", (Object)kP8, (Object)objectArray2, (long)-9137325369785706727L, (long)l10);
                                                                                                        if (l10 > 0L) {
                                                                                                            return;
                                                                                                        }
                                                                                                    }
                                                                                                    try {
                                                                                                        kP6 = this;
                                                                                                        string8 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kP.b>";
                                                                                                        string7 = string3;
                                                                                                        string6 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kP.b>";
                                                                                                        kP7 = this;
                                                                                                    }
                                                                                                    catch (MatchException matchException) {
                                                                                                        throw matchException;
                                                                                                    }
                                                                                                    catch (MatchException matchException) {
                                                                                                        throw matchException;
                                                                                                    }
                                                                                                    if (!kP7.M.a().booleanValue()) break block103;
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
                                                                    Object[] objectArray3 = new Object[8];
                                                                    objectArray3[7] = l11;
                                                                    objectArray3[6] = (boolean)bl6;
                                                                    objectArray3[5] = qv_8;
                                                                    objectArray3[4] = qv_9;
                                                                    objectArray3[3] = qv_10;
                                                                    objectArray3[2] = string6;
                                                                    objectArray3[1] = string7;
                                                                    objectArray3[0] = string8;
                                                                    StringDecryptor.a("\u00fd", (Object)kP6, (Object)objectArray3, (long)-9137325369785706727L, (long)l10);
                                                                    return;
                                                                }
                                                                bl4 = bl5;
                                                            }
                                                            if (!bl4) break block123;
                                                            try {
                                                                kP4 = this;
                                                                string5 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kP.b>";
                                                                string4 = string3;
                                                                kP5 = this;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw matchException;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw matchException;
                                                            }
                                                            if (!kP5.M.a().booleanValue()) break block107;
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
                                    Object[] objectArray4 = new Object[6];
                                    objectArray4[5] = bl2;
                                    objectArray4[4] = qv_5;
                                    objectArray4[3] = qv_4;
                                    objectArray4[2] = l;
                                    objectArray4[1] = string4;
                                    objectArray4[0] = string5;
                                    StringDecryptor.a("\u00fd", (Object)kP4, (Object)objectArray4, (long)-9025084835472661686L, (long)l10);
                                    if (l10 > 0L) {
                                        return;
                                    }
                                }
                                try {
                                    kP2 = this;
                                    string2 = string3;
                                    string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kP.b>";
                                    kP3 = this;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (!kP3.M.a().booleanValue()) break block110;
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
        Object[] objectArray5 = new Object[6];
        objectArray5[5] = bl2;
        objectArray5[4] = qv_5;
        objectArray5[3] = qv_4;
        objectArray5[2] = l;
        objectArray5[1] = string;
        objectArray5[0] = string2;
        StringDecryptor.a("\u00fd", (Object)kP2, (Object)objectArray5, (long)-9025084835472661686L, (long)l10);
    }

    static {
        S = 133354495834327L;
        V = new HashMap(13);
        K = new kP();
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

