/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Boze;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dv_;
import dev.boze.client.hS;
import dev.boze.client.iK;
import dev.boze.client.i__;
import dev.boze.client.ix_;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.qx_;
import dev.boze.client.r3;
import dev.boze.client.r7;
import dev.boze.client.r8;
import dev.boze.client.ro_;
import dev.boze.client.sQ;
import dev.boze.client.ub_;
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

public class iM
extends iK {
    private final ro_ r;
    private final r8 s;
    private static final long t = 113953078385176L;
    private static final Map w = new HashMap(13);
    private static final long x;

    public iM(long l, ro_ ro_2) {
        long l10 = (l = t ^ l) ^ 0x74863E659EDBL;
        super(l10, ro_2.a, i__.AddClose, 0.15, 0.4);
        this.r = ro_2;
        this.s = StringDecryptor.a("r", (Object)new Object[0], (long)-1297166750108405512L, (long)l);
    }

    @Override
    public int a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.s.a(new Object[0]);
    }

    @Override
    public void p(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        int n = (Integer)objectArray[1];
        double d = (Double)objectArray[2];
        double d9 = (Double)objectArray[3];
        long l = (Long)objectArray[4];
        double d10 = (Double)objectArray[5];
        double d11 = (Double)objectArray[6];
        long l10 = l;
        long l11 = l10 ^ 0x465C03A5837DL;
        long l12 = l10 ^ 0x59CD6645D7BDL;
        long l13 = l10 ^ 0x5B6E57618F9AL;
        long l14 = l10 ^ 0x162F118A0CFAL;
        long l15 = l10 ^ 0x5921D018F96BL;
        long l16 = l10 ^ 0x2AF8B22D6053L;
        long l17 = l10 ^ 0x31546AAEA7B5L;
        r3 r32 = this.s.a(new Object[]{n});
        String string = "[" + r32.a(new Object[0]).toString().substring(0, 1) + "] " + r32.a();
        boolean bl = r32.a().equals(this.r.b(new Object[0]));
        double d12 = d;
        double d13 = d9;
        double d14 = d10;
        double d15 = d11;
        int n10 = (int)x;
        double d16 = StringDecryptor.a("r", (Object)new Object[0], (long)5582193954810802048L, (long)l) != false ? hS.a * 2.0 : 0.0;
        CallSite callSite = bl ? StringDecryptor.a("r", (Object)new Object[0], (long)5639310877211226353L, (long)l) : StringDecryptor.a("r", (Object)new Object[0], (long)5716134711965295032L, (long)l);
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = callSite;
        objectArray2[6] = l12;
        objectArray2[5] = d16;
        objectArray2[4] = n10;
        objectArray2[3] = d15;
        objectArray2[2] = d14;
        objectArray2[1] = d13;
        objectArray2[0] = d12;
        qj_.n(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l14;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l14;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l11;
        Object[] objectArray6 = new Object[5];
        objectArray6[4] = l15;
        objectArray6[3] = StringDecryptor.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray6[2] = d9 + d11 * 0.5 - q6.a(objectArray4).h(objectArray5) * 0.5;
        objectArray6[1] = d + hS.a * 18.0;
        objectArray6[0] = string;
        q6.a(objectArray3).j(objectArray6);
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l17;
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l16;
        Object[] objectArray9 = new Object[4];
        objectArray9[3] = StringDecryptor.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray9[2] = l13;
        objectArray9[1] = d9 + d11 * 0.5 - dv_.DELETE.b(objectArray8) * 0.5;
        objectArray9[0] = d + d10 - hS.a * 6.0 - dv_.DELETE.a(objectArray7);
        dv_.DELETE.a(objectArray9);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void q(Object[] objectArray) {
        double d;
        double d9;
        r7 r72;
        long l;
        long l10;
        long l11;
        long l12;
        double d10;
        double d11;
        double d12;
        block7: {
            GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
            int n = (Integer)objectArray[1];
            d12 = (Double)objectArray[2];
            d11 = (Double)objectArray[3];
            double d13 = (Double)objectArray[4];
            long l13 = (Long)objectArray[5];
            d10 = (Double)objectArray[6];
            long l14 = l13;
            long l15 = l14 ^ 0x7856F2D63C73L;
            l12 = l14 ^ 0x56329027F356L;
            l11 = l14 ^ 0x111782CABD4L;
            l10 = l14 ^ 0x54365D87D13BL;
            l = l14 ^ 0x65DC9B8EEB20L;
            r3 r32 = this.s.a(new Object[]{n});
            CallSite callSite = StringDecryptor.a("r", (long)7561742327764552240L, (long)l13);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l15;
            qj_.f.u(objectArray2);
            r72 = r32.a(new Object[0]);
            d9 = hS.a;
            d = 8.0;
            if (callSite != false) {
                block6: {
                    try {
                        d9 = d9 * d;
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l11;
                        if (!r72.a(objectArray3).a(new Object[0])) break block6;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    d = 90.0;
                    break block7;
                }
                d = 0.0;
            }
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l10;
        Object[] objectArray5 = new Object[12];
        objectArray5[11] = Float.valueOf(1.0f);
        objectArray5[10] = qx_.a.b.a(objectArray4);
        objectArray5[9] = 1.0;
        objectArray5[8] = 1.0;
        objectArray5[7] = 0.0;
        objectArray5[6] = 0.0;
        objectArray5[5] = l;
        objectArray5[4] = d;
        objectArray5[3] = d9;
        objectArray5[2] = hS.a * 8.0;
        objectArray5[1] = d11 + d10 * 0.5 - hS.a * 4.0;
        objectArray5[0] = d12 + hS.a * 6.0;
        qj_.f.t(objectArray5);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l11;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l11;
        Object[] objectArray8 = new Object[3];
        objectArray8[2] = r72.a(objectArray7).getSampler();
        objectArray8[1] = l12;
        objectArray8[0] = r72.a(objectArray6).getTextureView();
        qj_.f.w(objectArray8);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] objectArray) {
        r3 r32;
        block11: {
            block12: {
                int n = (Integer)objectArray[0];
                long l = (Long)objectArray[1];
                ((Integer)objectArray[2]).intValue();
                double d = (Double)objectArray[3];
                double d9 = (Double)objectArray[4];
                double d10 = (Double)objectArray[5];
                double d11 = (Double)objectArray[6];
                double d12 = (Double)objectArray[7];
                double d13 = (Double)objectArray[8];
                long l10 = l;
                long l11 = l10 ^ 0x1E533E343B9FL;
                long l12 = l10 ^ 0x3E08CD16DC04L;
                long l13 = l10 ^ 0x25A415951BE2L;
                r32 = this.s.a(new Object[]{n});
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l13;
                double d14 = d + d10 - hS.a * 6.0 - dv_.DELETE.a(objectArray2);
                CallSite callSite = StringDecryptor.a("r", (long)-870454340253413077L, (long)l);
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l12;
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l13;
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l12;
                Object[] objectArray6 = new Object[7];
                objectArray6[6] = dv_.DELETE.b(objectArray5);
                objectArray6[5] = dv_.DELETE.a(objectArray4);
                objectArray6[4] = l11;
                objectArray6[3] = d9 + d11 * 0.5 - dv_.DELETE.b(objectArray3) * 0.5;
                objectArray6[2] = d14;
                objectArray6[1] = d13;
                objectArray6[0] = d12;
                boolean bl = iM.e(objectArray6);
                if (callSite == false) return bl;
                try {
                    if (!bl) break block11;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                boolean bl2 = r32.a().equals(this.r.b(new Object[0]));
                if (!bl2) break block12;
                this.r.d(new Object[]{""});
            }
            this.s.c(new Object[]{r32});
            return true;
        }
        r3 r33 = r32;
        iM iM2 = this;
        ub_.b(new Object[]{() -> {
            long l = t ^ 0x7362904CE3CCL;
            long l10 = l ^ 0x5C64B6F7D98EL;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (r33.b(objectArray)) {
                    this.r.d(new Object[]{r33.a()});
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }});
        return true;
    }

    @Override
    public void r(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x7A5A548F17FEL;
        long l12 = l10 ^ 0x4CB062D9EB4FL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l12;
        objectArray2[0] = new ix_(l11, this.r);
        wo.j.a(objectArray2);
    }

    public static void t(Object[] objectArray) {
        r3 r32 = (r3)objectArray[0];
        ro_ ro_2 = (ro_)objectArray[1];
        ro_ ro_3 = ro_2;
        r3 r33 = r32;
        ub_.b(new Object[]{() -> {
            block6: {
                long l;
                long l10;
                block5: {
                    long l11;
                    long l12 = l11 = t ^ 0x7DE3D6E89183L;
                    long l13 = l12 ^ 0x52E5F053ABC1L;
                    l10 = l12 ^ 0x2661A2162D7EL;
                    l = l12 ^ 0x289D0B60C617L;
                    boolean bl = iK.c();
                    try {
                        if (!bl) break block5;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException2) {
                            throw new RuntimeException(matchException2);
                        }
                    }
                    {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l13;
                        if (!r33.b(objectArray)) break block6;
                    }
                    Boze.a(new Object[0]).b(new Object[]{r33});
                    ro_3.d(new Object[]{r33.a()});
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = Boze.a(new Object[0]).a(objectArray);
                objectArray2[2] = "accounts";
                objectArray2[1] = Boze.c;
                objectArray2[0] = l10;
                sQ.e(objectArray2);
            }
        }});
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = t ^ 0x63283923D0C8L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -6530373149226364288L;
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

