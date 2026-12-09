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
import dev.boze.client.je_;
import dev.boze.client.q6;
import dev.boze.client.qc_;
import dev.boze.client.qj_;
import dev.boze.client.rA;
import dev.boze.client.sQ;
import dev.boze.client.sW;
import java.io.File;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

public class iS
extends iK {
    private final rA r;
    private final ArrayList s;
    private static final String[] t;
    private static final long u;
    private static final long y;

    public iS(rA rA2, int n, char c, char c10) {
        long l = ((long)n << 32 | (long)c << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ u;
        long l10 = l ^ 0x1AAEC7B8F371L;
        super(l10, rA2.a, i__.AddClose, 0.1, 0.4);
        this.s = new ArrayList();
        this.r = rA2;
        this.s.add(new je_("vanilla", null));
        File[] fileArray = sQ.a.listFiles();
        CallSite callSite = StringDecryptor.a("r", (long)-9191402632022400335L, (long)l);
        int n10 = fileArray.length;
        int n11 = 0;
        while (n11 < n10) {
            block3: {
                block4: {
                    File file = fileArray[n11];
                    if (callSite == false) break block3;
                    if (!Files.getFileExtension(file.getName()).equalsIgnoreCase("ttf")) break block4;
                    String string = Files.getNameWithoutExtension(file.getName());
                    this.s.add(new je_(string, file));
                }
                ++n11;
            }
            if (callSite != false) continue;
        }
    }

    @Override
    public int a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.s.size();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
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
        long l14 = l10 ^ 0x298022183F22L;
        long l15 = l10 ^ 0x5B6E57618F9AL;
        long l16 = l10 ^ 0x162F118A0CFAL;
        long l17 = l10 ^ 0x5921D018F96BL;
        long l18 = l10 ^ 0x31546AAEA7B5L;
        je_ je_2 = (je_)this.s.get(n);
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = je_2.a.equals(this.r.b(new Object[0])) ? StringDecryptor.a("r", (Object)new Object[0], (long)5639310877211226353L, (long)l) : StringDecryptor.a("r", (Object)new Object[0], (long)5716134711965295032L, (long)l);
        objectArray2[6] = l13;
        objectArray2[5] = StringDecryptor.a("r", (Object)new Object[0], (long)5582193954810802048L, (long)l) != false ? hS.a * 2.0 : 0.0;
        objectArray2[4] = (int)y;
        objectArray2[3] = d11;
        objectArray2[2] = d10;
        objectArray2[1] = d9;
        objectArray2[0] = d;
        qj_.n(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l16;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l16;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l11;
        Object[] objectArray6 = new Object[5];
        objectArray6[4] = l17;
        objectArray6[3] = StringDecryptor.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray6[2] = d9 + d11 * 0.5 - q6.a(objectArray4).h(objectArray5) * 0.5;
        objectArray6[1] = d + hS.a * 6.0;
        objectArray6[0] = je_2.a;
        q6.a(objectArray3).j(objectArray6);
        if (je_2.b == null) return;
        try {
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = l14;
            objectArray7[0] = je_2.a;
            if (this.h(objectArray7)) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l18;
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l12;
        Object[] objectArray10 = new Object[4];
        objectArray10[3] = StringDecryptor.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray10[2] = l15;
        objectArray10[1] = d9 + d11 * 0.5 - qc_.a(objectArray9) * 0.5;
        objectArray10[0] = d + d10 - dv_.DELETE.a(objectArray8) - hS.a * 6.0;
        dv_.DELETE.a(objectArray10);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] objectArray) {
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
        long l11 = l10 ^ 0x3C20A9544310L;
        long l12 = l10 ^ 0x1E533E343B9FL;
        long l13 = l10 ^ 0x3D705D238375L;
        long l14 = l10 ^ 0x25A415951BE2L;
        je_ je_2 = (je_)this.s.get(n);
        CallSite callSite = StringDecryptor.a("r", (long)-923516956716620968L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l14;
        double d14 = d + d10 - dv_.DELETE.a(objectArray2) - hS.a * 6.0;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        double d15 = d9 + d11 * 0.5 - qc_.a(objectArray3) * 0.5;
        if (callSite == false) {
            block24: {
                block25: {
                    try {
                        if (je_2.b == null) break block24;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = l13;
                    objectArray4[0] = je_2.a;
                    boolean bl = this.h(objectArray4);
                    if (bl) break block24;
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l14;
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = l11;
                    Object[] objectArray7 = new Object[7];
                    objectArray7[6] = qc_.a(objectArray6);
                    objectArray7[5] = dv_.DELETE.a(objectArray5);
                    objectArray7[4] = l12;
                    objectArray7[3] = d15;
                    objectArray7[2] = d14;
                    objectArray7[1] = d13;
                    objectArray7[0] = d12;
                    boolean bl2 = iS.e(objectArray7);
                    if (!bl2) break block24;
                    boolean bl3 = je_2.a.equals(this.r.b(new Object[0]));
                    if (!bl3) break block25;
                    this.r.a("vanilla");
                }
                je_2.b.delete();
                this.s.remove(n);
                iS.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
                return true;
            }
            this.r.a(je_2.a);
            iS.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
        }
        return true;
    }

    @Override
    public void r(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x4743406F7770L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = sQ.a;
        objectArray2[0] = l10;
        sW.a(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean h(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        l = u ^ l;
        String[] stringArray = t;
        CallSite callSite = StringDecryptor.a("r", (long)-2022798183644102355L, (long)l);
        int n = stringArray.length;
        int n10 = 0;
        do {
            boolean bl;
            if (n10 >= n) return false;
            String string2 = stringArray[n10];
            if (callSite == false) continue;
            try {
                bl = string.equalsIgnoreCase(string2);
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (bl) {
                return true;
            }
            ++n10;
        } while (callSite != false);
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        u = 44904307397491L;
        long l = u ^ 0x58865FE7B995L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 1658927529913825830L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                y = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                t = new String[]{"lexend", "vanilla"};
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

