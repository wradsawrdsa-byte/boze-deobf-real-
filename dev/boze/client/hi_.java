/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.he_;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class hi_
extends he_ {
    private static final long m;

    public hi_(String string, double d, double d9, double d10, double d11) {
        super(string, d, d9, d10, d11);
    }

    @Override
    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
        ((Integer)objectArray[2]).intValue();
        ((Integer)objectArray[3]).intValue();
        float f = ((Float)objectArray[4]).floatValue();
        long l10 = l;
        long l11 = l10 ^ 0x49959C6B0B8AL;
        long l12 = l10 ^ 0x5604F98B5F4AL;
        long l13 = l10 ^ 0x1F3645FFA5B2L;
        long l14 = l10 ^ 0x19E68E44840DL;
        long l15 = l10 ^ 0x56E84FD6719CL;
        double d = this.c;
        double d9 = this.d;
        double d10 = this.e;
        double d11 = this.f;
        int n = (int)m;
        double d12 = StringDecryptor.a("r", (Object)new Object[0], (long)-4215122845185202313L, (long)l) != false ? a * 6.0 : 0.0;
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = StringDecryptor.a("r", (Object)new Object[0], (long)-4060903305017677489L, (long)l);
        objectArray2[6] = l12;
        objectArray2[5] = d12;
        objectArray2[4] = n;
        objectArray2[3] = d11;
        objectArray2[2] = d10;
        objectArray2[1] = d9;
        objectArray2[0] = d;
        qj_.n(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l14;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l14;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = this.b;
        objectArray5[0] = l13;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l14;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l11;
        Object[] objectArray8 = new Object[5];
        objectArray8[4] = l15;
        objectArray8[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
        objectArray8[2] = this.d + this.f * 0.5 - q6.a(objectArray6).h(objectArray7) * 0.5;
        objectArray8[1] = this.c + this.e * 0.5 - q6.a(objectArray4).f(objectArray5) * 0.5;
        objectArray8[0] = this.b;
        q6.a(objectArray3).j(objectArray8);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    // removed duplicate method

    public abstract void b(Object[] var1);

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = 0x311EF8E59CB6L ^ 0x3035D41E96C6L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -7289425227810269436L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                m = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

