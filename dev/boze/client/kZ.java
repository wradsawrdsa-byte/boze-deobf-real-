/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.kf_;
import dev.boze.client.nM;
import dev.boze.client.oO;
import dev.boze.client.oe_;
import dev.boze.client.qb_;
import dev.boze.client.qe_;
import dev.boze.client.qj_;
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
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class kZ
extends kf_
implements oe_ {
    private final BooleanOption K;
    public final BooleanOption L;
    public final rt_ M;
    public final rt_ N;
    public final BooleanOption O;
    public final BooleanOption P;
    private final BooleanOption Q;
    public static final kZ R;
    private static final long S;
    private static final Map V;
    private static final long W;

    public kZ() {
        long l;
        long l10 = l = S ^ 0x11C3F7202D3AL;
        long l11 = l10 ^ 0x4E41FA6259A9L;
        int n = (int)(l11 >>> 48);
        int n10 = (int)(l11 << 16 >>> 32);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x76C154F8CEEBL;
        long l13 = l10 ^ 0x360BE4D54DC8L;
        super((short)n, n10, n11, "Totems", "Shows your totem count", 40.0, 40.0);
        this.K = new BooleanOption("Item", false, "Show as item stack");
        this.L = new BooleanOption("Custom", false, "Use custom theme settings", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = S ^ 0x3CD718D1B284L;
                    String string = oO.b();
                    if (this.K.a().booleanValue()) break block2;
                    bl = true;
                    break block3;
                }
                bl = false;
            }
            return bl;
        });
        this.M = new rt_(l12, "Accent", qx_.j, "Accent text color", (Option)this.L);
        this.N = new rt_(l12, "Primary", qx_.a, "Primary text color", (Option)this.L);
        this.O = new BooleanOption("Shadow", false, l13, "Text shadow", (Option)this.L);
        this.P = new BooleanOption("FlipOrder", false, l13, "Flip prefix and suffix order", (Option)this.L);
        this.Q = new BooleanOption("DrawBackground", false, "Draw background, like on other HUD modules", nM.x.aa::a);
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
        kZ kZ2;
        long l;
        long l10;
        block85: {
            block78: {
                block84: {
                    block77: {
                        block83: {
                            block76: {
                                kZ kZ3;
                                long l11;
                                block79: {
                                    Boolean bl2;
                                    qv_ qv_4;
                                    qv_ qv_5;
                                    String string3;
                                    String string4;
                                    kZ kZ4;
                                    block82: {
                                        block75: {
                                            block81: {
                                                block74: {
                                                    block80: {
                                                        block73: {
                                                            kZ kZ5;
                                                            BooleanOption booleanOption;
                                                            l10 = (Long)objectArray[0];
                                                            GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                                                            long l12 = l10;
                                                            l = l12 ^ 0x69ADB716DCE8L;
                                                            long l13 = l12 ^ 0x180570883A4CL;
                                                            long l14 = l12 ^ 0x5365FB689E5CL;
                                                            long l15 = l12 ^ 0x3100047F9BE1L;
                                                            long l16 = l12 ^ 0x14B04C0ED353L;
                                                            l11 = l12 ^ 0x792BCDA668DAL;
                                                            long l17 = l12 ^ 0xF9921FFBFBCL;
                                                            CallSite callSite = StringDecryptor.a("r", (long)-8943191425606346266L, (long)l10);
                                                            if (this.K.a().booleanValue()) {
                                                                block72: {
                                                                    double d = this.x.a(new Object[0]) * nM.x.A.a(new Object[0]);
                                                                    Object[] objectArray2 = new Object[1];
                                                                    objectArray2[0] = 24.0 * d;
                                                                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-9086459215521021660L, (long)l10);
                                                                    Object[] objectArray3 = new Object[1];
                                                                    objectArray3[0] = 24.0 * d;
                                                                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-8998889138698315926L, (long)l10);
                                                                    try {
                                                                        if (!nM.x.ac.a().booleanValue()) break block72;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw matchException;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw matchException;
                                                                    }
                                                                    boolean bl3 = this.y.a();
                                                                    if (!bl3) break block72;
                                                                    boolean bl4 = this.Q.a();
                                                                    if (!bl4) break block72;
                                                                    boolean bl5 = nM.x.aa.a();
                                                                    if (!bl5) break block72;
                                                                    Object[] objectArray4 = new Object[1];
                                                                    objectArray4[0] = l16;
                                                                    Object[] objectArray5 = new Object[1];
                                                                    objectArray5[0] = l15;
                                                                    Object[] objectArray6 = new Object[1];
                                                                    objectArray6[0] = l13;
                                                                    Object[] objectArray7 = new Object[7];
                                                                    objectArray7[6] = l17;
                                                                    objectArray7[5] = Float.valueOf(1.0f);
                                                                    objectArray7[4] = qx_.a.b.a(objectArray6);
                                                                    objectArray7[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)l10);
                                                                    objectArray7[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)l10);
                                                                    objectArray7[1] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-9061550572622596681L, (long)l10);
                                                                    objectArray7[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-9129062782000685416L, (long)l10);
                                                                    qb_.a.r(objectArray7);
                                                                }
                                                                if (this.y.a() == false) return;
                                                                if (this.Q.a() == false) return;
                                                                if (nM.x.aa.a() == false) return;
                                                                Object[] objectArray8 = new Object[1];
                                                                objectArray8[0] = l16;
                                                                Object[] objectArray9 = new Object[1];
                                                                objectArray9[0] = l15;
                                                                Object[] objectArray10 = new Object[6];
                                                                objectArray10[5] = nM.x.ab.a(new Object[0]);
                                                                objectArray10[4] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)l10);
                                                                objectArray10[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)l10);
                                                                objectArray10[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray9, (long)-9061550572622596681L, (long)l10);
                                                                objectArray10[1] = l14;
                                                                objectArray10[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)-9129062782000685416L, (long)l10);
                                                                qj_.g(objectArray10);
                                                                return;
                                                            }
                                                            try {
                                                                booleanOption = this.L;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw matchException;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw matchException;
                                                            }
                                                            boolean bl6 = booleanOption.a() != false ? this.P.a() : nM.x.N.a();
                                                            if (!bl6) break block79;
                                                            try {
                                                                kZ4 = this;
                                                                Object[] objectArray11 = new Object[1];
                                                                objectArray11[0] = l11;
                                                                string4 = Integer.toString((int)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray11, (long)-8949974781697927113L, (long)l10));
                                                                string3 = "Totems:";
                                                                kZ5 = this;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw matchException;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw matchException;
                                                            }
                                                            if (!kZ5.L.a().booleanValue()) break block73;
                                                            qv_5 = this.N.a(new Object[0]);
                                                            break block80;
                                                        }
                                                        qv_5 = nM.x.K.a(new Object[0]);
                                                    }
                                                    try {
                                                        if (!this.L.a().booleanValue()) break block74;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    qv_4 = this.M.a(new Object[0]);
                                                    break block81;
                                                }
                                                qv_4 = nM.x.J.a(new Object[0]);
                                            }
                                            try {
                                                if (!this.L.a().booleanValue()) break block75;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            bl2 = this.O.a();
                                            break block82;
                                        }
                                        bl2 = nM.x.M.a();
                                    }
                                    boolean bl7 = bl2;
                                    qv_ qv_6 = qv_4;
                                    qv_ qv_7 = qv_5;
                                    Object[] objectArray12 = new Object[6];
                                    objectArray12[5] = bl7;
                                    objectArray12[4] = qv_6;
                                    objectArray12[3] = qv_7;
                                    objectArray12[2] = l;
                                    objectArray12[1] = string3;
                                    objectArray12[0] = string4;
                                    StringDecryptor.a("\u00fd", (Object)kZ4, (Object)objectArray12, (long)-9025084835472661686L, (long)l10);
                                    return;
                                }
                                try {
                                    kZ2 = this;
                                    string2 = "Totems:";
                                    Object[] objectArray13 = new Object[1];
                                    objectArray13[0] = l11;
                                    string = Integer.toString((int)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray13, (long)-8949974781697927113L, (long)l10));
                                    kZ3 = this;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (!kZ3.L.a().booleanValue()) break block76;
                                qv_3 = this.M.a(new Object[0]);
                                break block83;
                            }
                            qv_3 = nM.x.J.a(new Object[0]);
                        }
                        try {
                            if (!this.L.a().booleanValue()) break block77;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        qv_2 = this.N.a(new Object[0]);
                        break block84;
                    }
                    qv_2 = nM.x.K.a(new Object[0]);
                }
                try {
                    if (!this.L.a().booleanValue()) break block78;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = this.O.a();
                break block85;
            }
            bl = nM.x.M.a();
        }
        boolean bl8 = bl;
        qv_ qv_8 = qv_2;
        qv_ qv_9 = qv_3;
        Object[] objectArray14 = new Object[6];
        objectArray14[5] = bl8;
        objectArray14[4] = qv_8;
        objectArray14[3] = qv_9;
        objectArray14[2] = l;
        objectArray14[1] = string;
        objectArray14[0] = string2;
        StringDecryptor.a("\u00fd", (Object)kZ2, (Object)objectArray14, (long)-9025084835472661686L, (long)l10);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
            long l10 = l;
            long l11 = l10 ^ 0x47AF68606D8AL;
            long l12 = l10 ^ 0x1BF658014ACL;
            long l13 = l10 ^ 0x621F20112538L;
            long l14 = l10 ^ 0xF84A1B99EB1L;
            CallSite callSite = StringDecryptor.a("r", (long)8469037135489789837L, (long)l);
            kZ kZ2 = this;
            if (callSite != null) {
                try {
                    if (!kZ2.K.a().booleanValue()) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                kZ2 = this;
            }
            double d = kZ2.x.a(new Object[0]) * nM.x.A.a(new Object[0]);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l14;
            ItemStack itemStack = new ItemStack(Items.TOTEM_OF_UNDYING, (int)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)8475840424449093212L, (long)l));
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l13;
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l11;
            Object[] objectArray5 = new Object[7];
            objectArray5[6] = true;
            objectArray5[5] = Float.valueOf((float)d);
            objectArray5[4] = l12;
            objectArray5[3] = (int)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)8382766177692697564L, (long)l) + 4.0 * d);
            objectArray5[2] = (int)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)8585122493168347379L, (long)l) + 4.0 * d);
            objectArray5[1] = itemStack;
            objectArray5[0] = guiGraphicsExtractor;
            qe_.b(objectArray5);
        }
    }

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    static {
        S = 20110706047534L;
        V = new HashMap(13);
        long l = S ^ 0x122F01496F78L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 9206682063896563150L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                W = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                R = new kZ();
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

