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
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class hH
extends he_ {
    private static final long i;

    public hH(String string, double d, double d9, double d10, double d11) {
        super(string, d, d9, d10, d11);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        double d;
        long l;
        long l10;
        block7: {
            hH hH2;
            block6: {
                block5: {
                    l10 = (Long)objectArray[0];
                    GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                    ((Integer)objectArray[2]).intValue();
                    ((Integer)objectArray[3]).intValue();
                    float f = ((Float)objectArray[4]).floatValue();
                    long l11 = l10;
                    long l12 = l11 ^ 0x49959C6B0B8AL;
                    long l13 = l11 ^ 0x24A4D9B4FF87L;
                    long l14 = l11 ^ 0x5604F98B5F4AL;
                    long l15 = l11 ^ 0x19E68E44840DL;
                    long l16 = l11 ^ 0x56E84FD6719CL;
                    l = l11 ^ 0x7C324A965E9FL;
                    CallSite callSite = StringDecryptor.a("r", (long)-4302880648032951184L, (long)l10);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l15;
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l15;
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l12;
                    Object[] objectArray5 = new Object[5];
                    objectArray5[4] = l16;
                    objectArray5[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l10);
                    objectArray5[2] = this.d + this.f / 2.0 - q6.a(objectArray3).h(objectArray4) / 2.0;
                    objectArray5[1] = this.c + 6.0 * a;
                    objectArray5[0] = this.b;
                    q6.a(objectArray2).j(objectArray5);
                    CallSite callSite2 = callSite;
                    Object[] objectArray6 = new Object[8];
                    objectArray6[7] = StringDecryptor.a("r", (Object)new Object[0], (long)-4515589264424305922L, (long)l10);
                    objectArray6[6] = l14;
                    objectArray6[5] = this.f * 0.8;
                    objectArray6[4] = (int)i;
                    objectArray6[3] = this.f * 0.6;
                    objectArray6[2] = this.f * 1.2;
                    objectArray6[1] = this.d + this.f * 0.2;
                    objectArray6[0] = this.c + this.e - 6.0 * a - this.f * 1.2;
                    qj_.n(objectArray6);
                    hH2 = this;
                    if (callSite2 == null) break block6;
                    try {
                        Object[] objectArray7 = new Object[1];
                        objectArray7[0] = l13;
                        if (!hH2.e(objectArray7)) break block5;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    d = this.f * 0.5;
                    break block7;
                }
                hH2 = this;
            }
            d = hH2.f * 1.1;
        }
        Object[] objectArray8 = new Object[5];
        objectArray8[4] = StringDecryptor.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l10);
        objectArray8[3] = this.f * 0.4;
        objectArray8[2] = this.d + this.f * 0.3;
        objectArray8[1] = this.c + this.e - 6.0 * a - d;
        objectArray8[0] = l;
        qj_.p(objectArray8);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    // removed duplicate method

    public abstract void b(Object[] var1);

    public abstract boolean e(Object[] var1);

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = 0x2D34E6196C3BL ^ 0x283ED5C54C8AL;
        if (hH.b() == null) {
            // empty if block
        }
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -2311882080706686701L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                i = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

