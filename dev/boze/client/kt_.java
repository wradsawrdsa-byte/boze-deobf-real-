/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.ModuleCategory;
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

public abstract class kt_
extends kf_ {
    public final BooleanOption K;
    public final rt_ L;
    public final rt_ M;
    public final BooleanOption N;
    public final BooleanOption O;
    private static final long V = 78524883195710L;
    private static final Map Z;

    public kt_(long l, String string, String string2, char c) {
        long l10;
        long l11 = l10 = (l << 16 | (long)c << 48 >>> 48) ^ V;
        long l12 = l11 ^ 0xBF46E8CF14AL;
        int n = (int)(l12 >>> 48);
        int n10 = (int)(l12 << 16 >>> 32);
        int n11 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x3374C0166608L;
        long l14 = l11 ^ 0x73BE703BE52BL;
        super((short)n, n10, n11, string, string2, 20.0, 20.0);
        this.K = new BooleanOption("Custom", false, "Use custom theme settings");
        this.L = new rt_(l13, "Accent", qx_.j, "Accent text color", (Option)this.K);
        this.M = new rt_(l13, "Primary", qx_.a, "Primary text color", (Option)this.K);
        this.N = new BooleanOption("Shadow", false, l14, "Text shadow", (Option)this.K);
        this.O = new BooleanOption("FlipOrder", false, l14, "Flip prefix and suffix order", (Option)this.K);
    }

    public kt_(String string, long l, String string2, double d, double d9, int n) {
        long l10 = l = V ^ l;
        long l11 = l10 ^ 0x6490544931C3L;
        long l12 = l10 ^ 0x245AE464B2E0L;
        long l13 = l10 ^ 0x256054A3C00L;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 32);
        int n12 = (int)(l13 << 48 >>> 48);
        super(string, string2, ModuleCategory.Hud, d, d9, (short)n10, n, n11, 20.0, (short)n12, 20.0);
        this.K = new BooleanOption("Custom", false, "Use custom theme settings");
        this.L = new rt_(l11, "Accent", qx_.j, "Accent text color", (Option)this.K);
        this.M = new rt_(l11, "Primary", qx_.a, "Primary text color", (Option)this.K);
        this.N = new BooleanOption("Shadow", false, l12, "Text shadow", (Option)this.K);
        this.O = new BooleanOption("FlipOrder", false, l12, "Flip prefix and suffix order", (Option)this.K);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        Object v24 = null;
        Object var14_7 = null;
        reference v24;
        reference var14_7;
        long l;
        block61: {
            block62: {
                Boolean bl;
                qv_ qv_2;
                qv_ qv_3;
                CallSite callSite;
                CallSite callSite2;
                kt_ kt_2;
                qv_ qv_4;
                qv_ qv_5;
                boolean bl2;
                long l10;
                block66: {
                    BooleanOption booleanOption;
                    block65: {
                        block53: {
                            block64: {
                                block52: {
                                    block63: {
                                        block51: {
                                            kt_ kt_3;
                                            block50: {
                                                long l11;
                                                long l12;
                                                block56: {
                                                    Boolean bl3;
                                                    qv_ qv_6;
                                                    qv_ qv_7;
                                                    CallSite callSite3;
                                                    CallSite callSite4;
                                                    kt_ kt_4;
                                                    block60: {
                                                        BooleanOption booleanOption2;
                                                        block59: {
                                                            block49: {
                                                                block58: {
                                                                    block48: {
                                                                        block57: {
                                                                            block47: {
                                                                                kt_ kt_5;
                                                                                block46: {
                                                                                    Boolean bl4;
                                                                                    block55: {
                                                                                        BooleanOption booleanOption3;
                                                                                        block54: {
                                                                                            block45: {
                                                                                                l = (Long)objectArray[0];
                                                                                                GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                                                                                                long l13 = l;
                                                                                                l12 = l13 ^ 0x462BB0B12E9BL;
                                                                                                l10 = l13 ^ 0x69ADB716DCE8L;
                                                                                                l11 = l13 ^ 0x6FF3CCA4EF20L;
                                                                                                var14_7 = StringDecryptor.a("r", (long)-8977030351085358495L, (long)l);
                                                                                                booleanOption3 = this.K;
                                                                                                if (var14_7 != false) break block54;
                                                                                                try {
                                                                                                    if (!booleanOption3.a().booleanValue()) break block45;
                                                                                                }
                                                                                                catch (MatchException matchException) {
                                                                                                    throw matchException;
                                                                                                }
                                                                                                catch (MatchException matchException) {
                                                                                                    throw matchException;
                                                                                                }
                                                                                                bl4 = this.O.a();
                                                                                                break block55;
                                                                                            }
                                                                                            booleanOption3 = nM.x.N;
                                                                                        }
                                                                                        bl4 = booleanOption3.a();
                                                                                    }
                                                                                    boolean bl5 = bl4;
                                                                                    if (l < 0L || !bl5) break block56;
                                                                                    try {
                                                                                        kt_4 = this;
                                                                                        Object[] objectArray2 = new Object[1];
                                                                                        objectArray2[0] = l11;
                                                                                        callSite4 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-9218514008814039466L, (long)l);
                                                                                        Object[] objectArray3 = new Object[1];
                                                                                        objectArray3[0] = l12;
                                                                                        callSite3 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-9009695286843757183L, (long)l);
                                                                                        kt_5 = this;
                                                                                        if (var14_7 != false) break block46;
                                                                                    }
                                                                                    catch (MatchException matchException) {
                                                                                        throw matchException;
                                                                                    }
                                                                                    catch (MatchException matchException) {
                                                                                        throw matchException;
                                                                                    }
                                                                                    if (!kt_5.K.a().booleanValue()) break block47;
                                                                                    kt_5 = this;
                                                                                }
                                                                                qv_7 = kt_5.M.a(new Object[0]);
                                                                                break block57;
                                                                            }
                                                                            qv_7 = nM.x.K.a(new Object[0]);
                                                                        }
                                                                        kt_ kt_6 = this;
                                                                        if (var14_7 == false) {
                                                                            try {
                                                                                if (!kt_6.K.a().booleanValue()) break block48;
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw matchException;
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw matchException;
                                                                            }
                                                                            kt_6 = this;
                                                                        }
                                                                        qv_6 = kt_6.L.a(new Object[0]);
                                                                        break block58;
                                                                    }
                                                                    qv_6 = nM.x.J.a(new Object[0]);
                                                                }
                                                                booleanOption2 = this.K;
                                                                if (var14_7 != false) break block59;
                                                                try {
                                                                    if (!booleanOption2.a().booleanValue()) break block49;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw matchException;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw matchException;
                                                                }
                                                                bl3 = this.N.a();
                                                                break block60;
                                                            }
                                                            booleanOption2 = nM.x.M;
                                                        }
                                                        bl3 = booleanOption2.a();
                                                    }
                                                    bl2 = bl3;
                                                    qv_5 = qv_6;
                                                    qv_4 = qv_7;
                                                    Object[] objectArray4 = new Object[6];
                                                    objectArray4[5] = bl2;
                                                    objectArray4[4] = qv_5;
                                                    objectArray4[3] = qv_4;
                                                    objectArray4[2] = l10;
                                                    objectArray4[1] = callSite3;
                                                    objectArray4[0] = callSite4;
                                                    StringDecryptor.a("\u00fd", (Object)kt_4, (Object)objectArray4, (long)-9025084835472661686L, (long)l);
                                                    v24 = var14_7;
                                                    if (l < 0L) break block61;
                                                    if (v24 == false) break block62;
                                                }
                                                try {
                                                    kt_2 = this;
                                                    Object[] objectArray5 = new Object[1];
                                                    objectArray5[0] = l12;
                                                    callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-9009695286843757183L, (long)l);
                                                    Object[] objectArray6 = new Object[1];
                                                    objectArray6[0] = l11;
                                                    callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)-9218514008814039466L, (long)l);
                                                    kt_3 = this;
                                                    if (var14_7 != false) break block50;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                if (!kt_3.K.a().booleanValue()) break block51;
                                                kt_3 = this;
                                            }
                                            qv_3 = kt_3.L.a(new Object[0]);
                                            break block63;
                                        }
                                        qv_3 = nM.x.J.a(new Object[0]);
                                    }
                                    kt_ kt_7 = this;
                                    if (var14_7 == false) {
                                        try {
                                            if (!kt_7.K.a().booleanValue()) break block52;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        kt_7 = this;
                                    }
                                    qv_2 = kt_7.M.a(new Object[0]);
                                    break block64;
                                }
                                qv_2 = nM.x.K.a(new Object[0]);
                            }
                            booleanOption = this.K;
                            if (var14_7 != false) break block65;
                            try {
                                if (!booleanOption.a().booleanValue()) break block53;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            bl = this.N.a();
                            break block66;
                        }
                        booleanOption = nM.x.M;
                    }
                    bl = booleanOption.a();
                }
                bl2 = bl;
                qv_5 = qv_2;
                qv_4 = qv_3;
                Object[] objectArray7 = new Object[6];
                objectArray7[5] = bl2;
                objectArray7[4] = qv_5;
                objectArray7[3] = qv_4;
                objectArray7[2] = l10;
                objectArray7[1] = callSite;
                objectArray7[0] = callSite2;
                StringDecryptor.a("\u00fd", (Object)kt_2, (Object)objectArray7, (long)-9025084835472661686L, (long)l);
            }
            v24 = StringDecryptor.a("r", (long)-9050990776155940372L, (long)l);
        }
        if (l >= 0L) {
            if (v24 == false) return;
            v24 = ++var14_7;
        }
        StringDecryptor.a("r", (int)v24, (long)-8986932820449840537L, (long)l);
    }

    public abstract String d(Object[] var1);

    public abstract String e(Object[] var1);

    static {
        long l = V ^ 0xE82C24EDE8AL;
        Z = new HashMap(13);
        kt_.b((int)117);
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

