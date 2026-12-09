/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.he_;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.th_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class hB
extends he_ {
    private static final Map k = new HashMap(13);

    public hB(String string, double d, double d9, double d10, double d11) {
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
        long l14 = l10 ^ 0x5F03573E3D24L;
        long l15 = l10 ^ 0x19E68E44840DL;
        long l16 = l10 ^ 0x56E84FD6719CL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l15;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l15;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l11;
        Object[] objectArray5 = new Object[5];
        objectArray5[4] = l16;
        objectArray5[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
        objectArray5[2] = this.d + this.f * 0.33 - q6.a(objectArray3).h(objectArray4) / 2.0;
        objectArray5[1] = this.c + 6.0 * a;
        objectArray5[0] = this.b;
        q6.a(objectArray2).j(objectArray5);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l15;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l15;
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = String.valueOf(this.a(new Object[0]));
        objectArray8[0] = l13;
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l15;
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l11;
        Object[] objectArray11 = new Object[5];
        objectArray11[4] = l16;
        objectArray11[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
        objectArray11[2] = this.d + this.f * 0.25 - q6.a(objectArray9).h(objectArray10) / 2.0;
        objectArray11[1] = this.c + this.e - 6.0 * a - q6.a(objectArray7).f(objectArray8);
        objectArray11[0] = String.valueOf(this.a(new Object[0]));
        q6.a(objectArray6).j(objectArray11);
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l15;
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l15;
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l11;
        Object[] objectArray15 = new Object[5];
        objectArray15[4] = l16;
        objectArray15[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
        objectArray15[2] = this.d + this.f * 0.7 - q6.a(objectArray13).h(objectArray14) / 2.0;
        objectArray15[1] = this.c + 6.0 * a;
        objectArray15[0] = "-";
        q6.a(objectArray12).j(objectArray15);
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l15;
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l15;
        Object[] objectArray18 = new Object[2];
        objectArray18[1] = "+";
        objectArray18[0] = l13;
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l15;
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l11;
        Object[] objectArray21 = new Object[5];
        objectArray21[4] = l16;
        objectArray21[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
        objectArray21[2] = this.d + this.f * 0.7 - q6.a(objectArray19).h(objectArray20) / 2.0;
        objectArray21[1] = this.c + this.e - 6.0 * a - q6.a(objectArray17).f(objectArray18);
        objectArray21[0] = "+";
        q6.a(objectArray16).j(objectArray21);
        Object[] objectArray22 = new Object[8];
        objectArray22[7] = StringDecryptor.a("r", (Object)new Object[0], (long)-4128159747773466618L, (long)l);
        objectArray22[6] = l12;
        objectArray22[5] = a;
        objectArray22[4] = 15;
        objectArray22[3] = a * 2.0;
        objectArray22[2] = this.e - 24.0 * a;
        objectArray22[1] = this.d + this.f * 0.75 - a;
        objectArray22[0] = this.c + 12.0 * a;
        qj_.n(objectArray22);
        Object[] objectArray23 = new Object[1];
        objectArray23[0] = l14;
        Object[] objectArray24 = new Object[8];
        objectArray24[7] = StringDecryptor.a("r", (Object)new Object[0], (long)-4514700818758332461L, (long)l);
        objectArray24[6] = l12;
        objectArray24[5] = a;
        objectArray24[4] = 15;
        objectArray24[3] = a * 2.0;
        objectArray24[2] = (this.e - 24.0 * a) * Mth.clamp((double)(this.a(new Object[0]) - this.b(new Object[0])) / (double)(this.c(objectArray23) - this.b(new Object[0])), 0.0, 1.0);
        objectArray24[1] = this.d + this.f * 0.75 - a;
        objectArray24[0] = this.c + 12.0 * a;
        qj_.n(objectArray24);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        double d9 = (Double)objectArray[2];
        int n = (Integer)objectArray[3];
        double d10 = (Double)objectArray[4];
        double d11 = (Double)objectArray[5];
        long l10 = l;
        long l11 = l10 ^ 0x3717C9C1DF2EL;
        long l12 = l10 ^ 0L;
        long l13 = l10 ^ 0x54670AF85F35L;
        CallSite callSite = StringDecryptor.a("r", (long)-6460391960932678047L, (long)l);
        int n10 = n;
        if (callSite != null) {
            block10: {
                try {
                    if (n10 != 0) break block10;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[7];
                objectArray2[6] = a * 8.0;
                objectArray2[5] = this.e - 24.0 * a;
                objectArray2[4] = l11;
                objectArray2[3] = this.d + this.f * 0.75 - a * 4.0;
                objectArray2[2] = this.c + 12.0 * a;
                objectArray2[1] = d9;
                objectArray2[0] = d;
                boolean bl = hB.d(objectArray2);
                if (bl) {
                    double d12 = d - (this.c + 12.0 * a);
                    double d13 = d12 / (this.e - 24.0 * a);
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l13;
                    d13 *= (double)(this.c(objectArray3) - this.b(new Object[0]));
                    this.b(new Object[]{(int)(d13 += (double)this.b(new Object[0]))});
                    return true;
                }
            }
            Object[] objectArray4 = new Object[6];
            objectArray4[5] = d11;
            objectArray4[4] = d10;
            objectArray4[3] = n;
            objectArray4[2] = d9;
            objectArray4[1] = d;
            objectArray4[0] = l12;
            n10 = super.b(objectArray4) ? 1 : 0;
        }
        return n10 != 0;
    }

    public abstract void b(Object[] var1);

    public abstract int a(Object[] var1);

    public abstract int b(Object[] var1);

    public abstract int c(Object[] var1);

    public abstract void c(Object[] var1);
}

