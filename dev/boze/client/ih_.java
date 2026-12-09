/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dv_;
import dev.boze.client.h9;
import dev.boze.client.hS;
import dev.boze.client.iT;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.rC;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ih_
extends h9
implements MinecraftAccess {
    private final rC m;
    private static final long o;

    public ih_(rC rC2, hS hS2, double d, double d9, double d10, double d11) {
        super(rC2, hS2, d, d9, d10, d11);
        this.m = rC2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
        int n = (Integer)objectArray[2];
        int n10 = (Integer)objectArray[3];
        float f = ((Float)objectArray[4]).floatValue();
        long l10 = l;
        long l11 = l10 ^ 0x78A65755D918L;
        long l12 = l10 ^ 0L;
        long l13 = l10 ^ 0x673732B58DD8L;
        long l14 = l10 ^ 0x7AA03220802L;
        long l15 = l10 ^ 0x65940391D5FFL;
        long l16 = l10 ^ 0x219F37E434ACL;
        long l17 = l10 ^ 0x392460875469L;
        long l18 = l10 ^ 0x28D5457A569FL;
        long l19 = l10 ^ 0x67DB84E8A30EL;
        long l20 = l10 ^ 0x1402E6DD3A36L;
        long l21 = l10 ^ 0x4D0181A88C0DL;
        long l22 = l10 ^ 0xFAE3E5EFDD0L;
        CallSite callSite = StringDecryptor.a("r", (long)1645763996055601478L, (long)l);
        ih_ ih_2 = this;
        if (callSite != null) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l17;
            if (ih_2.m.d(objectArray2)) {
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)l);
                this.g = ih_.a(objectArray3);
                Object[] objectArray4 = new Object[5];
                objectArray4[4] = Float.valueOf(f);
                objectArray4[3] = n10;
                objectArray4[2] = n;
                objectArray4[1] = guiGraphicsExtractor;
                objectArray4[0] = l12;
                super.a(objectArray4);
                this.j = StringDecryptor.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)l);
                Object[] objectArray5 = new Object[6];
                objectArray5[5] = this.j;
                objectArray5[4] = this.g;
                objectArray5[3] = this.f;
                objectArray5[2] = this.e;
                objectArray5[1] = l14;
                objectArray5[0] = this.d;
                qj_.g(objectArray5);
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l18;
                Object[] objectArray7 = new Object[1];
                objectArray7[0] = l18;
                Object[] objectArray8 = new Object[1];
                objectArray8[0] = l11;
                Object[] objectArray9 = new Object[5];
                objectArray9[4] = l19;
                objectArray9[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
                objectArray9[2] = this.e + this.g / 2.0 - q6.a(objectArray7).h(objectArray8) / 2.0;
                objectArray9[1] = this.d + 6.0 * a;
                objectArray9[0] = "Manage " + this.b;
                q6.a(objectArray6).j(objectArray9);
                double d = 0.0;
                Object[] objectArray10 = new Object[1];
                objectArray10[0] = l16;
                if (this.m.b(objectArray10)) {
                    double d9 = this.g / 9.0;
                    double d10 = this.d + this.f - a * 6.0 - d9;
                    if (this.m.c(new Object[0])) {
                        Object[] objectArray11 = new Object[8];
                        objectArray11[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
                        objectArray11[6] = l13;
                        objectArray11[5] = d9 / 2.0;
                        objectArray11[4] = (int)o;
                        objectArray11[3] = d9 * 5.0;
                        objectArray11[2] = d9;
                        objectArray11[1] = this.e + d9 * 2.0;
                        objectArray11[0] = d10;
                        qj_.n(objectArray11);
                    } else {
                        Object[] objectArray12 = new Object[5];
                        objectArray12[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
                        objectArray12[3] = d9;
                        objectArray12[2] = this.e + d9 * 2.0;
                        objectArray12[1] = d10;
                        objectArray12[0] = l21;
                        qj_.p(objectArray12);
                        Object[] objectArray13 = new Object[5];
                        objectArray13[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
                        objectArray13[3] = d9;
                        objectArray13[2] = this.e + d9 * 4.0;
                        objectArray13[1] = d10;
                        objectArray13[0] = l21;
                        qj_.p(objectArray13);
                        Object[] objectArray14 = new Object[5];
                        objectArray14[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
                        objectArray14[3] = d9;
                        objectArray14[2] = this.e + d9 * 6.0;
                        objectArray14[1] = d10;
                        objectArray14[0] = l21;
                        qj_.p(objectArray14);
                    }
                    d = a * 6.0 + d9 / 2.0;
                }
                Object[] objectArray15 = new Object[1];
                objectArray15[0] = l22;
                Object[] objectArray16 = new Object[1];
                objectArray16[0] = l20;
                Object[] objectArray17 = new Object[4];
                objectArray17[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
                objectArray17[2] = l15;
                objectArray17[1] = this.e + this.g * 0.5 - dv_.PLAYERS.b(objectArray16) * 0.5;
                objectArray17[0] = this.d + this.f - a * 6.0 - d - dv_.PLAYERS.a(objectArray15);
                dv_.PLAYERS.a(objectArray17);
                return;
            }
            ih_2 = this;
        }
        ih_2.g = 0.0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = 0x66A7678B994FL ^ 0x56B96D7A9352L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 2700514617523833786L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                o = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String a(byte[] byArray) {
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

