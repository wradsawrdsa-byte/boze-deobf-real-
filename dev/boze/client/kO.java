/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.kf_;
import dev.boze.client.mixin.MinecraftClientAccessor;
import dev.boze.client.nM;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class kO
extends kf_ {
    private final BooleanOption K;
    private final BooleanOption L;
    private final BooleanOption M;
    private final rt_ N;
    private final rt_ O;
    private final rt_ P;
    private final BooleanOption Q;
    private final BooleanOption R;
    public static final kO S;
    private long T;
    private long U;
    private static final long V;
    private static final Map Y;
    private static final long Z;

    public kO() {
        long l;
        long l10 = l = V ^ 0x42F602D62A7EL;
        long l11 = l10 ^ 0x75F67EF9B2EAL;
        int n = (int)(l11 >>> 48);
        int n10 = (int)(l11 << 16 >>> 32);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x4D76D06325A8L;
        long l13 = l10 ^ 0xDBC604EA68BL;
        super((short)n, n10, n11, "FPS", "Shows your current FrameRate", 40.0, 40.0);
        this.K = new BooleanOption("ShowPrefix", false, "Show prefix (FrameRate)");
        this.L = new BooleanOption("FastUpdate", false, "Fast update");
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
        kO kO2;
        qv_ qv_4;
        qv_ qv_5;
        boolean bl2;
        long l;
        long l10;
        block136: {
            block118: {
                block135: {
                    block117: {
                        block134: {
                            block116: {
                                kO kO3;
                                String string3;
                                block130: {
                                    Boolean bl3;
                                    qv_ qv_6;
                                    qv_ qv_7;
                                    String string4;
                                    String string5;
                                    kO kO4;
                                    block133: {
                                        block115: {
                                            block132: {
                                                block114: {
                                                    block131: {
                                                        block113: {
                                                            kO kO5;
                                                            boolean bl4;
                                                            block121: {
                                                                boolean bl5;
                                                                block103: {
                                                                    Boolean bl6;
                                                                    qv_ qv_8;
                                                                    qv_ qv_9;
                                                                    qv_ qv_10;
                                                                    String string6;
                                                                    String string7;
                                                                    String string8;
                                                                    kO kO6;
                                                                    long l11;
                                                                    block129: {
                                                                        block112: {
                                                                            block128: {
                                                                                block111: {
                                                                                    block127: {
                                                                                        block110: {
                                                                                            block126: {
                                                                                                block109: {
                                                                                                    kO kO7;
                                                                                                    block104: {
                                                                                                        Boolean bl7;
                                                                                                        qv_ qv_11;
                                                                                                        qv_ qv_12;
                                                                                                        qv_ qv_13;
                                                                                                        String string9;
                                                                                                        String string10;
                                                                                                        String string11;
                                                                                                        kO kO8;
                                                                                                        block125: {
                                                                                                            block108: {
                                                                                                                block124: {
                                                                                                                    block107: {
                                                                                                                        block123: {
                                                                                                                            block106: {
                                                                                                                                block122: {
                                                                                                                                    block105: {
                                                                                                                                        Boolean bl8;
                                                                                                                                        block120: {
                                                                                                                                            block102: {
                                                                                                                                                String string12;
                                                                                                                                                block119: {
                                                                                                                                                    block101: {
                                                                                                                                                        l10 = (Long)objectArray[0];
                                                                                                                                                        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                                                                                                                                                        long l12 = l10;
                                                                                                                                                        l = l12 ^ 0x69ADB716DCE8L;
                                                                                                                                                        l11 = l12 ^ 0x350B33C6ED39L;
                                                                                                                                                        CallSite callSite = StringDecryptor.a("r", (long)-8943191425606346266L, (long)l10);
                                                                                                                                                        try {
                                                                                                                                                            if (!this.L.a().booleanValue()) break block101;
                                                                                                                                                        }
                                                                                                                                                        catch (MatchException matchException) {
                                                                                                                                                            throw matchException;
                                                                                                                                                        }
                                                                                                                                                        catch (MatchException matchException) {
                                                                                                                                                            throw matchException;
                                                                                                                                                        }
                                                                                                                                                        string12 = Long.toString(Z / this.U);
                                                                                                                                                        break block119;
                                                                                                                                                    }
                                                                                                                                                    string12 = Integer.toString(((MinecraftClientAccessor)((Object)kO.l)).callGetCurrentFps());
                                                                                                                                                }
                                                                                                                                                string3 = string12;
                                                                                                                                                try {
                                                                                                                                                    if (!this.M.a().booleanValue()) break block102;
                                                                                                                                                }
                                                                                                                                                catch (MatchException matchException) {
                                                                                                                                                    throw matchException;
                                                                                                                                                }
                                                                                                                                                catch (MatchException matchException) {
                                                                                                                                                    throw matchException;
                                                                                                                                                }
                                                                                                                                                bl8 = this.R.a();
                                                                                                                                                break block120;
                                                                                                                                            }
                                                                                                                                            bl8 = nM.x.N.a();
                                                                                                                                        }
                                                                                                                                        bl5 = bl8;
                                                                                                                                        bl4 = this.K.a();
                                                                                                                                        if (l10 < 0L) break block121;
                                                                                                                                        try {
                                                                                                                                            if (!bl4) break block103;
                                                                                                                                        }
                                                                                                                                        catch (MatchException matchException) {
                                                                                                                                            throw matchException;
                                                                                                                                        }
                                                                                                                                        catch (MatchException matchException) {
                                                                                                                                            throw matchException;
                                                                                                                                        }
                                                                                                                                        if (l10 <= 0L || !bl5) break block104;
                                                                                                                                        kO8 = this;
                                                                                                                                        string11 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kO.b>";
                                                                                                                                        string10 = string3;
                                                                                                                                        string9 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kO.b>";
                                                                                                                                        kO kO9 = this;
                                                                                                                                        if (!kO9.M.a().booleanValue()) break block105;
                                                                                                                                        qv_13 = this.P.a(new Object[0]);
                                                                                                                                        break block122;
                                                                                                                                    }
                                                                                                                                    qv_13 = nM.x.J.a(new Object[0]);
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
                                                                                                                                qv_12 = this.O.a(new Object[0]);
                                                                                                                                break block123;
                                                                                                                            }
                                                                                                                            qv_12 = nM.x.K.a(new Object[0]);
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            if (!this.M.a().booleanValue()) break block107;
                                                                                                                        }
                                                                                                                        catch (MatchException matchException) {
                                                                                                                            throw matchException;
                                                                                                                        }
                                                                                                                        catch (MatchException matchException) {
                                                                                                                            throw matchException;
                                                                                                                        }
                                                                                                                        qv_11 = this.N.a(new Object[0]);
                                                                                                                        break block124;
                                                                                                                    }
                                                                                                                    qv_11 = nM.x.L.a(new Object[0]);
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
                                                                                                                bl7 = this.Q.a();
                                                                                                                break block125;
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
                                                                                                        StringDecryptor.a("\u00fd", (Object)kO8, (Object)objectArray2, (long)-9137325369785706727L, (long)l10);
                                                                                                        if (l10 >= 0L) {
                                                                                                            return;
                                                                                                        }
                                                                                                    }
                                                                                                    try {
                                                                                                        kO6 = this;
                                                                                                        string8 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kO.b>";
                                                                                                        string7 = string3;
                                                                                                        string6 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kO.b>";
                                                                                                        kO7 = this;
                                                                                                    }
                                                                                                    catch (MatchException matchException) {
                                                                                                        throw matchException;
                                                                                                    }
                                                                                                    catch (MatchException matchException) {
                                                                                                        throw matchException;
                                                                                                    }
                                                                                                    if (!kO7.M.a().booleanValue()) break block109;
                                                                                                    qv_10 = this.N.a(new Object[0]);
                                                                                                    break block126;
                                                                                                }
                                                                                                qv_10 = nM.x.L.a(new Object[0]);
                                                                                            }
                                                                                            try {
                                                                                                if (!this.M.a().booleanValue()) break block110;
                                                                                            }
                                                                                            catch (MatchException matchException) {
                                                                                                throw matchException;
                                                                                            }
                                                                                            catch (MatchException matchException) {
                                                                                                throw matchException;
                                                                                            }
                                                                                            qv_9 = this.O.a(new Object[0]);
                                                                                            break block127;
                                                                                        }
                                                                                        qv_9 = nM.x.K.a(new Object[0]);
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
                                                                                    qv_8 = this.P.a(new Object[0]);
                                                                                    break block128;
                                                                                }
                                                                                qv_8 = nM.x.J.a(new Object[0]);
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
                                                                            bl6 = this.Q.a();
                                                                            break block129;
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
                                                                    StringDecryptor.a("\u00fd", (Object)kO6, (Object)objectArray3, (long)-9137325369785706727L, (long)l10);
                                                                    return;
                                                                }
                                                                bl4 = bl5;
                                                            }
                                                            if (!bl4) break block130;
                                                            try {
                                                                kO4 = this;
                                                                string5 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kO.b>";
                                                                string4 = string3;
                                                                kO5 = this;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw matchException;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw matchException;
                                                            }
                                                            if (!kO5.M.a().booleanValue()) break block113;
                                                            qv_7 = this.P.a(new Object[0]);
                                                            break block131;
                                                        }
                                                        qv_7 = nM.x.J.a(new Object[0]);
                                                    }
                                                    try {
                                                        if (!this.M.a().booleanValue()) break block114;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    qv_6 = this.O.a(new Object[0]);
                                                    break block132;
                                                }
                                                qv_6 = nM.x.K.a(new Object[0]);
                                            }
                                            try {
                                                if (!this.M.a().booleanValue()) break block115;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            bl3 = this.Q.a();
                                            break block133;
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
                                    StringDecryptor.a("\u00fd", (Object)kO4, (Object)objectArray4, (long)-9025084835472661686L, (long)l10);
                                    if (l10 > 0L) {
                                        return;
                                    }
                                }
                                try {
                                    kO2 = this;
                                    string2 = string3;
                                    string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kO.b>";
                                    kO3 = this;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (!kO3.M.a().booleanValue()) break block116;
                                qv_3 = this.O.a(new Object[0]);
                                break block134;
                            }
                            qv_3 = nM.x.K.a(new Object[0]);
                        }
                        try {
                            if (!this.M.a().booleanValue()) break block117;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        qv_2 = this.P.a(new Object[0]);
                        break block135;
                    }
                    qv_2 = nM.x.J.a(new Object[0]);
                }
                try {
                    if (!this.M.a().booleanValue()) break block118;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = this.Q.a();
                break block136;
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
        StringDecryptor.a("\u00fd", (Object)kO2, (Object)objectArray5, (long)-9025084835472661686L, (long)l10);
    }

    public void a(Object[] objectArray) {
        this.U = System.nanoTime() - this.T;
        this.T = System.nanoTime();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        V = 134999715124777L;
        Y = new HashMap(13);
        long l = V ^ 0x61EDA928D0DBL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -4814961124935161341L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                Z = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                S = new kO();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

