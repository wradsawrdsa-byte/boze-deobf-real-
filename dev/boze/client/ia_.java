/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dv_;
import dev.boze.client.h9;
import dev.boze.client.hS;
import dev.boze.client.iO;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.rL;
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
public class ia_
extends h9
implements MinecraftAccess {
    private final rL m;
    private static final long n;

    public ia_(rL rL2, hS hS2, double d, double d9, double d10, double d11) {
        super(rL2, hS2, d, d9, d10, d11);
        this.m = rL2;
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
        long l13 = l10 ^ 0x392460875469L;
        long l14 = l10 ^ 0x4D0181A88C0DL;
        long l15 = l10 ^ 0x7D9982C7E25BL;
        long l16 = l10 ^ 0x673732B58DD8L;
        long l17 = l10 ^ 0x7AA03220802L;
        long l18 = l10 ^ 0x65940391D5FFL;
        long l19 = l10 ^ 0x2E058EC17720L;
        long l20 = l10 ^ 0x219F37E434ACL;
        long l21 = l10 ^ 0x28D5457A569FL;
        long l22 = l10 ^ 0x67DB84E8A30EL;
        long l23 = l10 ^ 0x1402E6DD3A36L;
        long l24 = l10 ^ 0xFAE3E5EFDD0L;
        CallSite callSite = StringDecryptor.a("r", (long)1645763996055601478L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l13;
        if (!this.m.d(objectArray2)) {
            this.g = 0.0;
            return;
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)l);
        this.g = ia_.a(objectArray3);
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
        objectArray5[1] = l17;
        objectArray5[0] = this.d;
        qj_.g(objectArray5);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l21;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l21;
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l11;
        Object[] objectArray9 = new Object[5];
        objectArray9[4] = l22;
        objectArray9[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
        objectArray9[2] = this.e + this.g / 2.0 - q6.a(objectArray7).h(objectArray8) / 2.0;
        objectArray9[1] = this.d + 6.0 * a;
        objectArray9[0] = this.b;
        q6.a(objectArray6).j(objectArray9);
        double d = 0.0;
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l20;
        if (this.m.b(objectArray10)) {
            double d9 = this.g / 9.0;
            double d10 = this.d + this.f - a * 6.0 - d9;
            if (this.m.c(new Object[0])) {
                Object[] objectArray11 = new Object[8];
                objectArray11[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
                objectArray11[6] = l16;
                objectArray11[5] = d9 / 2.0;
                objectArray11[4] = (int)ia_.n;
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
                objectArray12[0] = l14;
                qj_.p(objectArray12);
                Object[] objectArray13 = new Object[5];
                objectArray13[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
                objectArray13[3] = d9;
                objectArray13[2] = this.e + d9 * 4.0;
                objectArray13[1] = d10;
                objectArray13[0] = l14;
                qj_.p(objectArray13);
                Object[] objectArray14 = new Object[5];
                objectArray14[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
                objectArray14[3] = d9;
                objectArray14[2] = this.e + d9 * 6.0;
                objectArray14[1] = d10;
                objectArray14[0] = l14;
                qj_.p(objectArray14);
            }
            d = a * 6.0 + d9 / 2.0;
        }
        Object[] objectArray15 = new Object[1];
        objectArray15[0] = l24;
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l23;
        Object[] objectArray17 = new Object[4];
        objectArray17[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
        objectArray17[2] = l18;
        objectArray17[1] = this.e + this.g * 0.5 - dv_.VIEW_LIST.b(objectArray16) * 0.5;
        objectArray17[0] = this.d + this.f - a * 6.0 - d - dv_.VIEW_LIST.a(objectArray15);
        dv_.VIEW_LIST.a(objectArray17);
        Object[] objectArray18 = new Object[1];
        objectArray18[0] = l15;
        if (this.m.b(objectArray18).isEmpty()) return;
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l21;
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l15;
        Object[] objectArray21 = new Object[1];
        objectArray21[0] = l21;
        Object[] objectArray22 = new Object[1];
        objectArray22[0] = l15;
        Object[] objectArray23 = new Object[2];
        objectArray23[1] = this.m.b(objectArray22);
        objectArray23[0] = l19;
        Object[] objectArray24 = new Object[1];
        objectArray24[0] = l21;
        Object[] objectArray25 = new Object[1];
        objectArray25[0] = l11;
        Object[] objectArray26 = new Object[5];
        objectArray26[4] = l22;
        objectArray26[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
        objectArray26[2] = this.e + this.g * 0.5 - q6.a(objectArray24).h(objectArray25) * 0.5;
        objectArray26[1] = this.d + this.f - a * 21.0 - d - q6.a(objectArray21).f(objectArray23);
        objectArray26[0] = this.m.b(objectArray20);
        q6.a(objectArray19).j(objectArray26);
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
        long l = 0x6701F9AA1EF9L ^ 0x32698D822243L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 5549654412681892843L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                ia_.n = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

