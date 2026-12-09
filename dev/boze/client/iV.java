/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.common.io.Files;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dv_;
import dev.boze.client.hS;
import dev.boze.client.iK;
import dev.boze.client.i__;
import dev.boze.client.q6;
import dev.boze.client.qc_;
import dev.boze.client.qj_;
import dev.boze.client.rD;
import dev.boze.client.sQ;
import dev.boze.client.sW;
import java.io.File;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

public class iV
extends iK {
    private final rD r;
    private final ArrayList s;
    private static final long t = 46626645202810L;
    private static final Map w = new HashMap(13);
    private static final long x;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public iV(int n, int n10, rD rD2, byte by) {
        long l = ((long)n << 32 | (long)n10 << 40 >>> 32 | (long)by << 56 >>> 56) ^ t;
        long l10 = l ^ 0x5B90B15F108BL;
        CallSite callSite = StringDecryptor.a("r", (long)7156027824086037304L, (long)l);
        super(l10, rD2.a, i__.AddClose, 0.1, 0.4);
        this.s = new ArrayList();
        this.r = rD2;
        File[] fileArray = sQ.b.listFiles();
        int n11 = fileArray.length;
        CallSite callSite2 = callSite;
        int n12 = 0;
        while (true) {
            block20: {
                File file;
                block19: {
                    if (n12 >= n11) {
                        return;
                    }
                    file = fileArray[n12];
                    try {
                        if (Files.getFileExtension(file.getName()).equalsIgnoreCase("png")) break block19;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    boolean bl = Files.getFileExtension(file.getName()).equalsIgnoreCase("jpg");
                    if (bl) break block19;
                    boolean bl2 = Files.getFileExtension(file.getName()).equalsIgnoreCase("jpeg");
                    if (!bl2) break block20;
                }
                this.s.add(file);
            }
            ++n12;
        }
    }

    @Override
    public int a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.s.size();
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
        long l12 = l10 ^ 0x28D0D66FFF47L;
        long l13 = l10 ^ 0x59CD6645D7BDL;
        long l14 = l10 ^ 0x5B6E57618F9AL;
        long l15 = l10 ^ 0x162F118A0CFAL;
        long l16 = l10 ^ 0x5921D018F96BL;
        long l17 = l10 ^ 0x31546AAEA7B5L;
        String string = Files.getNameWithoutExtension(((File)this.s.get(n)).getName());
        double d12 = d;
        double d13 = d9;
        double d14 = d10;
        double d15 = d11;
        int n10 = (int)x;
        double d16 = StringDecryptor.a("r", (Object)new Object[0], (long)5582193954810802048L, (long)l) != false ? hS.a * 2.0 : 0.0;
        CallSite callSite = string.equals(this.r.b(new Object[0])) ? StringDecryptor.a("r", (Object)new Object[0], (long)5639310877211226353L, (long)l) : StringDecryptor.a("r", (Object)new Object[0], (long)5716134711965295032L, (long)l);
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = callSite;
        objectArray2[6] = l13;
        objectArray2[5] = d16;
        objectArray2[4] = n10;
        objectArray2[3] = d15;
        objectArray2[2] = d14;
        objectArray2[1] = d13;
        objectArray2[0] = d12;
        qj_.n(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l15;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l15;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l11;
        Object[] objectArray6 = new Object[5];
        objectArray6[4] = l16;
        objectArray6[3] = StringDecryptor.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray6[2] = d9 + d11 * 0.5 - q6.a(objectArray4).h(objectArray5) * 0.5;
        objectArray6[1] = d + hS.a * 6.0;
        objectArray6[0] = string;
        q6.a(objectArray3).j(objectArray6);
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l17;
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l12;
        Object[] objectArray9 = new Object[4];
        objectArray9[3] = StringDecryptor.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray9[2] = l14;
        objectArray9[1] = d9 + d11 * 0.5 - qc_.a(objectArray8) * 0.5;
        objectArray9[0] = d + d10 - dv_.DELETE.a(objectArray7) - hS.a * 6.0;
        dv_.DELETE.a(objectArray9);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] objectArray) {
        String string;
        block11: {
            int n;
            block12: {
                n = (Integer)objectArray[0];
                long l = (Long)objectArray[1];
                ((Integer)objectArray[2]).intValue();
                double d = (Double)objectArray[3];
                double d9 = (Double)objectArray[4];
                double d10 = (Double)objectArray[5];
                double d11 = (Double)objectArray[6];
                double d12 = (Double)objectArray[7];
                double d13 = (Double)objectArray[8];
                long l10 = l;
                long l11 = l10 ^ 0x3C20A9544310L;
                long l12 = l10 ^ 0x1E533E343B9FL;
                long l13 = l10 ^ 0x25A415951BE2L;
                string = Files.getNameWithoutExtension(((File)this.s.get(n)).getName());
                CallSite callSite = StringDecryptor.a("r", (long)-923516956716620968L, (long)l);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l13;
                double d14 = d + d10 - dv_.DELETE.a(objectArray2) - hS.a * 6.0;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l11;
                double d15 = d9 + d11 * 0.5 - qc_.a(objectArray3) * 0.5;
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l13;
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l11;
                Object[] objectArray6 = new Object[7];
                objectArray6[6] = qc_.a(objectArray5);
                objectArray6[5] = dv_.DELETE.a(objectArray4);
                objectArray6[4] = l12;
                objectArray6[3] = d15;
                objectArray6[2] = d14;
                objectArray6[1] = d13;
                objectArray6[0] = d12;
                boolean bl = iV.e(objectArray6);
                if (callSite != false) return bl;
                try {
                    if (!bl) break block11;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                boolean bl2 = string.equals(this.r.b(new Object[0]));
                if (!bl2) break block12;
                this.r.d(new Object[]{""});
            }
            ((File)this.s.get(n)).delete();
            this.s.remove(n);
            l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
            return true;
        }
        this.r.d(new Object[]{string});
        l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
        return true;
    }

    @Override
    public void r(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x4743406F7770L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = sQ.b;
        objectArray2[0] = l10;
        sW.a(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = t ^ 0x7D7C9643FDC1L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -3925011271227692017L;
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

