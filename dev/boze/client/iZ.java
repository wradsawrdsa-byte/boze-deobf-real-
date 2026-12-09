/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.d4;
import dev.boze.client.dv_;
import dev.boze.client.hS;
import dev.boze.client.i3;
import dev.boze.client.iK;
import dev.boze.client.i__;
import dev.boze.client.q6;
import dev.boze.client.qc_;
import dev.boze.client.qj_;
import dev.boze.client.qx_;
import dev.boze.client.rS;
import dev.boze.client.uF;
import dev.boze.client.uG;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class iZ
extends iK {
    private final rS r;
    private final uF s;
    private static final long t = 68955208950022L;
    private static final Map w = new HashMap(13);
    private static final long x;

    public iZ(rS rS2, long l) {
        long l10 = l = t ^ l;
        long l11 = l10 ^ 0x6A347B9ED530L;
        long l12 = l10 ^ 0x39085D72A0E7L;
        super(l12, "Manage Proxies", i__.AddClose, 0.18, 0.4);
        this.r = rS2;
        this.s = StringDecryptor.a("r", (Object)new Object[0], (long)-3208405116530848874L, (long)l);
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        this.s.c(objectArray);
    }

    @Override
    public int a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.s.a(new Object[0]);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void p(Object[] objectArray) {
        block8: {
            GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
            int n = (Integer)objectArray[1];
            double d = (Double)objectArray[2];
            double d9 = (Double)objectArray[3];
            long l = (Long)objectArray[4];
            double d10 = (Double)objectArray[5];
            double d11 = (Double)objectArray[6];
            long l10 = l;
            long l11 = l10 ^ 0x7B2F346DBA2EL;
            long l12 = l10 ^ 0x465C03A5837DL;
            long l13 = l10 ^ 0x28D0D66FFF47L;
            long l14 = l10 ^ 0x59CD6645D7BDL;
            long l15 = l10 ^ 0x5B6E57618F9AL;
            long l16 = l10 ^ 0x10FFDA312D45L;
            long l17 = l10 ^ 0x162F118A0CFAL;
            long l18 = l10 ^ 0x5921D018F96BL;
            long l19 = l10 ^ 0x31546AAEA7B5L;
            uG uG2 = (uG)this.s.a.get(n);
            CallSite callSite = StringDecryptor.a("r", (long)5745628388178275708L, (long)l);
            Object[] objectArray2 = new Object[8];
            objectArray2[7] = uG2.c ? StringDecryptor.a("r", (Object)new Object[0], (long)5639310877211226353L, (long)l) : StringDecryptor.a("r", (Object)new Object[0], (long)5716134711965295032L, (long)l);
            objectArray2[6] = l14;
            objectArray2[5] = StringDecryptor.a("r", (Object)new Object[0], (long)5582193954810802048L, (long)l) != false ? hS.a * 2.0 : 0.0;
            objectArray2[4] = (int)x;
            objectArray2[3] = d11;
            objectArray2[2] = d10;
            objectArray2[1] = d9;
            objectArray2[0] = d;
            qj_.n(objectArray2);
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l13;
            double d12 = d9 + d11 * 0.5 - qc_.a(objectArray3) * 0.5;
            double d13 = d + hS.a * 6.0;
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l11;
            Object[] objectArray5 = new Object[4];
            objectArray5[3] = uG2.f.a(objectArray4);
            objectArray5[2] = l15;
            objectArray5[1] = d12;
            objectArray5[0] = d13;
            dv_.SYNC.a(objectArray5);
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l17;
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l19;
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = l17;
            Object[] objectArray9 = new Object[1];
            objectArray9[0] = l12;
            Object[] objectArray10 = new Object[5];
            objectArray10[4] = l18;
            objectArray10[3] = StringDecryptor.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
            objectArray10[2] = d9 + d11 * 0.5 - q6.a(objectArray8).h(objectArray9) * 0.5;
            objectArray10[1] = d13 + dv_.SYNC.a(objectArray7) + hS.a * 6.0;
            objectArray10[0] = uG2.a(new Object[0]);
            q6.a(objectArray6).j(objectArray10);
            Object[] objectArray11 = new Object[1];
            objectArray11[0] = l19;
            double d14 = d + d10 - dv_.DELETE.a(objectArray11) - hS.a * 6.0;
            Object[] objectArray12 = new Object[1];
            objectArray12[0] = l19;
            double d15 = d14 - dv_.EDIT.a(objectArray12) - hS.a * 6.0;
            Object[] objectArray13 = new Object[4];
            objectArray13[3] = StringDecryptor.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
            objectArray13[2] = l15;
            objectArray13[1] = d12;
            objectArray13[0] = d14;
            dv_.DELETE.a(objectArray13);
            Object[] objectArray14 = new Object[4];
            objectArray14[3] = StringDecryptor.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
            objectArray14[2] = l15;
            objectArray14[1] = d12;
            objectArray14[0] = d15;
            dv_.EDIT.a(objectArray14);
            uG uG3 = uG2;
            if (callSite != false) {
                try {
                    if (uG3.f != d4.ALIVE) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                uG3 = uG2;
            }
            String string = uG3.g + "ms";
            Object[] objectArray15 = new Object[1];
            objectArray15[0] = l17;
            Object[] objectArray16 = new Object[1];
            objectArray16[0] = l17;
            Object[] objectArray17 = new Object[2];
            objectArray17[1] = string;
            objectArray17[0] = l16;
            Object[] objectArray18 = new Object[1];
            objectArray18[0] = l17;
            Object[] objectArray19 = new Object[1];
            objectArray19[0] = l12;
            Object[] objectArray20 = new Object[5];
            objectArray20[4] = l18;
            objectArray20[3] = qx_.g;
            objectArray20[2] = d9 + d11 * 0.5 - q6.a(objectArray18).h(objectArray19) * 0.5;
            objectArray20[1] = d15 - q6.a(objectArray16).f(objectArray17) - hS.a * 6.0;
            objectArray20[0] = string;
            q6.a(objectArray15).j(objectArray20);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] objectArray) {
        uG uG2;
        long l;
        block20: {
            int n = (Integer)objectArray[0];
            long l10 = (Long)objectArray[1];
            ((Integer)objectArray[2]).intValue();
            double d = (Double)objectArray[3];
            double d9 = (Double)objectArray[4];
            double d10 = (Double)objectArray[5];
            double d11 = (Double)objectArray[6];
            double d12 = (Double)objectArray[7];
            double d13 = (Double)objectArray[8];
            long l11 = l10;
            long l12 = l11 ^ 0x3C20A9544310L;
            l = l11 ^ 0x35B2756F2FC3L;
            long l13 = l11 ^ 0x1E533E343B9FL;
            long l14 = l11 ^ 0x674F3F3F3A72L;
            long l15 = l11 ^ 0x38DFE27DDA35L;
            long l16 = l15 >>> 16;
            int n10 = (int)(l15 << 48 >>> 48);
            long l17 = l11 ^ 0x25A415951BE2L;
            long l18 = l11 ^ 0x2AEBE9A2271DL;
            uG2 = (uG)this.s.a.get(n);
            CallSite callSite = StringDecryptor.a("r", (long)-870454340253413077L, (long)l10);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l12;
            double d14 = d9 + d11 * 0.5 - qc_.a(objectArray2) * 0.5;
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l12;
            double d15 = qc_.a(objectArray3);
            double d16 = d + hS.a * 6.0;
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l17;
            double d17 = d + d10 - dv_.DELETE.a(objectArray4) - hS.a * 6.0;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l17;
            double d18 = d17 - dv_.EDIT.a(objectArray5) - hS.a * 6.0;
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l17;
            Object[] objectArray7 = new Object[7];
            objectArray7[6] = d15;
            objectArray7[5] = dv_.SYNC.a(objectArray6);
            objectArray7[4] = l13;
            objectArray7[3] = d14;
            objectArray7[2] = d16;
            objectArray7[1] = d13;
            objectArray7[0] = d12;
            boolean bl = iZ.e(objectArray7);
            if (callSite != false) {
                block18: {
                    try {
                        if (!bl) break block18;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray8 = new Object[2];
                    objectArray8[1] = l14;
                    objectArray8[0] = uG2;
                    this.s.d(objectArray8);
                    return true;
                }
                Object[] objectArray9 = new Object[1];
                objectArray9[0] = l17;
                Object[] objectArray10 = new Object[7];
                objectArray10[6] = d15;
                objectArray10[5] = dv_.DELETE.a(objectArray9);
                objectArray10[4] = l13;
                objectArray10[3] = d14;
                objectArray10[2] = d17;
                objectArray10[1] = d13;
                objectArray10[0] = d12;
                bl = iZ.e(objectArray10);
            }
            if (callSite != false) {
                block19: {
                    try {
                        if (!bl) break block19;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    this.s.a(new Object[]{uG2});
                    return true;
                }
                Object[] objectArray11 = new Object[1];
                objectArray11[0] = l17;
                Object[] objectArray12 = new Object[7];
                objectArray12[6] = d15;
                objectArray12[5] = dv_.EDIT.a(objectArray11);
                objectArray12[4] = l13;
                objectArray12[3] = d14;
                objectArray12[2] = d18;
                objectArray12[1] = d13;
                objectArray12[0] = d12;
                bl = iZ.e(objectArray12);
            }
            if (callSite == false) return bl;
            try {
                if (!bl) break block20;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray13 = new Object[2];
            objectArray13[1] = l18;
            objectArray13[0] = new i3(uG2, l16, (short)n10, this.r, false);
            wo.j.a(objectArray13);
            return true;
        }
        Object[] objectArray14 = new Object[3];
        objectArray14[2] = !uG2.c;
        objectArray14[1] = l;
        objectArray14[0] = uG2;
        this.s.b(objectArray14);
        return true;
    }

    @Override
    public void r(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x5E8469061667L;
        long l12 = l11 >>> 16;
        int n = (int)(l11 << 48 >>> 48);
        long l13 = l10 ^ 0x4CB062D9EB4FL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l13;
        objectArray2[0] = new i3(new uG(), l12, (short)n, this.r, true);
        wo.j.a(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = t ^ 0x28537A1BD78FL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 4926182645349251690L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                x = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String b(byte[] byArray) {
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

