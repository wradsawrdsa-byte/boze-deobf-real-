/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.option.ParentOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.hS;
import dev.boze.client.hU;
import dev.boze.client.jS;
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
public class h0
extends hU
implements MinecraftAccess {
    public final ParentOption m;
    public boolean n = false;
    private static final long o;

    public h0(ParentOption parentOption, hS hS2, double d, double d9, double d10, double d11) {
        super(parentOption, hS2, d, d9, d10, d11);
        this.m = parentOption;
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
        long l12 = l10 ^ 0x673732B58DD8L;
        long l13 = l10 ^ 0x7AA03220802L;
        long l14 = l10 ^ 0x357FA65B455L;
        long l15 = l10 ^ 0x28D5457A569FL;
        long l16 = l10 ^ 0x67DB84E8A30EL;
        long l17 = l10 ^ 0L;
        long l18 = l10 ^ 0x4D0181A88C0DL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)l);
        this.g = h0.a(objectArray2);
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = Float.valueOf(f);
        objectArray3[3] = n10;
        objectArray3[2] = n;
        objectArray3[1] = guiGraphicsExtractor;
        objectArray3[0] = l17;
        super.a(objectArray3);
        CallSite callSite = StringDecryptor.a("r", (long)1645763996055601478L, (long)l);
        this.j = StringDecryptor.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)l);
        Object[] objectArray4 = new Object[6];
        objectArray4[5] = this.j;
        objectArray4[4] = this.g;
        objectArray4[3] = this.f;
        objectArray4[2] = this.e;
        objectArray4[1] = l13;
        objectArray4[0] = this.d;
        qj_.g(objectArray4);
        CallSite callSite2 = callSite;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l15;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l15;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l11;
        Object[] objectArray8 = new Object[5];
        objectArray8[4] = l16;
        objectArray8[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
        objectArray8[2] = this.e + this.g / 2.0 - q6.a(objectArray6).h(objectArray7) / 2.0;
        objectArray8[1] = this.d + a * 3.0;
        objectArray8[0] = this.i.name;
        q6.a(objectArray5).j(objectArray8);
        h0 h02 = this;
        if (callSite2 != null) {
            try {
                Object[] objectArray9 = new Object[2];
                objectArray9[1] = h02.m;
                objectArray9[0] = l14;
                if (!jS.a(objectArray9)) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            h02 = this;
        }
        double d = h02.g / 9.0;
        double d9 = this.d + this.f - a * 6.0 - d;
        if (callSite2 != null) {
            block13: {
                try {
                    if (!this.n) break block13;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray10 = new Object[8];
                objectArray10[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
                objectArray10[6] = l12;
                objectArray10[5] = d / 2.0;
                objectArray10[4] = (int)o;
                objectArray10[3] = d * 5.0;
                objectArray10[2] = d;
                objectArray10[1] = this.e + d * 2.0;
                objectArray10[0] = d9;
                qj_.n(objectArray10);
                return;
            }
            Object[] objectArray11 = new Object[5];
            objectArray11[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
            objectArray11[3] = d;
            objectArray11[2] = this.e + d * 2.0;
            objectArray11[1] = d9;
            objectArray11[0] = l18;
            qj_.p(objectArray11);
            Object[] objectArray12 = new Object[5];
            objectArray12[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
            objectArray12[3] = d;
            objectArray12[2] = this.e + d * 4.0;
            objectArray12[1] = d9;
            objectArray12[0] = l18;
            qj_.p(objectArray12);
        }
        Object[] objectArray13 = new Object[5];
        objectArray13[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
        objectArray13[3] = d;
        objectArray13[2] = this.e + d * 6.0;
        objectArray13[1] = d9;
        objectArray13[0] = l18;
        qj_.p(objectArray13);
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
        long l = 0x79B9D73D8EACL ^ 0x5AF35B38E981L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 6091129011030816285L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                o = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

