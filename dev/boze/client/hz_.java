/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.he_;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.qt_;
import dev.boze.client.qv_;
import dev.boze.client.t7;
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
public abstract class hz_
extends he_ {
    private final qv_ g;
    private final qv_ h;
    private static final long k = 96560366935460L;
    private static final Map p = new HashMap(13);

    public hz_(long l, String string, double d, double d9, double d10, double d11) {
        long l10 = l = k ^ l;
        long l11 = l10 ^ 0x37F728283719L;
        long l12 = l10 ^ 0x48875F3A305DL;
        super(string, d, d9, d10, d11);
        this.g = new qv_(new qt_(0, 255, 255), 1.0f, l12, 1.0f);
        (new Object[1])[0] = l11;
        this.g.b.a((Object[])new Object[1]).g = true;
        this.h = new qv_(new qt_(255, 255, 255), 1.0f, l12, 1.0f);
        (new Object[1])[0] = l11;
        this.h.b.a((Object[])new Object[1]).g = true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        block6: {
            boolean bl;
            long l;
            block7: {
                block5: {
                    l = (Long)objectArray[0];
                    GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                    ((Integer)objectArray[2]).intValue();
                    ((Integer)objectArray[3]).intValue();
                    float f = ((Float)objectArray[4]).floatValue();
                    long l10 = l;
                    long l11 = l10 ^ 0x49959C6B0B8AL;
                    long l12 = l10 ^ 0x1F3645FFA5B2L;
                    long l13 = l10 ^ 0x7DF943FC7E80L;
                    long l14 = l10 ^ 0x19E68E44840DL;
                    long l15 = l10 ^ 0x56E84FD6719CL;
                    long l16 = l10 ^ 0x79F615599283L;
                    long l17 = l10 ^ 0x7C324A965E9FL;
                    long l18 = l10 ^ 0x28934EE79C4L;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l14;
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l14;
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l11;
                    Object[] objectArray5 = new Object[5];
                    objectArray5[4] = l15;
                    objectArray5[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
                    objectArray5[2] = this.d + this.f * 0.33 - q6.a(objectArray3).h(objectArray4) / 2.0;
                    objectArray5[1] = this.c + 6.0 * a;
                    objectArray5[0] = this.b;
                    q6.a(objectArray2).j(objectArray5);
                    String string = Integer.toString((int)(this.a(new Object[0]) * 360.0));
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = l14;
                    Object[] objectArray7 = new Object[1];
                    objectArray7[0] = l14;
                    Object[] objectArray8 = new Object[2];
                    objectArray8[1] = string;
                    objectArray8[0] = l12;
                    Object[] objectArray9 = new Object[1];
                    objectArray9[0] = l14;
                    Object[] objectArray10 = new Object[1];
                    objectArray10[0] = l11;
                    Object[] objectArray11 = new Object[5];
                    objectArray11[4] = l15;
                    objectArray11[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
                    objectArray11[2] = this.d + this.f * 0.25 - q6.a(objectArray9).h(objectArray10) / 2.0;
                    objectArray11[1] = this.c + this.e - 6.0 * a - q6.a(objectArray7).f(objectArray8);
                    objectArray11[0] = string;
                    q6.a(objectArray6).j(objectArray11);
                    Object[] objectArray12 = new Object[1];
                    objectArray12[0] = l14;
                    Object[] objectArray13 = new Object[1];
                    objectArray13[0] = l14;
                    Object[] objectArray14 = new Object[1];
                    objectArray14[0] = l11;
                    Object[] objectArray15 = new Object[5];
                    objectArray15[4] = l15;
                    objectArray15[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
                    objectArray15[2] = this.d + this.f * 0.7 - q6.a(objectArray13).h(objectArray14) / 2.0;
                    objectArray15[1] = this.c + 6.0 * a;
                    objectArray15[0] = "-";
                    q6.a(objectArray12).j(objectArray15);
                    Object[] objectArray16 = new Object[1];
                    objectArray16[0] = l14;
                    Object[] objectArray17 = new Object[1];
                    objectArray17[0] = l14;
                    Object[] objectArray18 = new Object[2];
                    objectArray18[1] = "+";
                    objectArray18[0] = l12;
                    Object[] objectArray19 = new Object[1];
                    objectArray19[0] = l14;
                    Object[] objectArray20 = new Object[1];
                    objectArray20[0] = l11;
                    Object[] objectArray21 = new Object[5];
                    objectArray21[4] = l15;
                    objectArray21[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
                    objectArray21[2] = this.d + this.f * 0.7 - q6.a(objectArray19).h(objectArray20) / 2.0;
                    objectArray21[1] = this.c + this.e - 6.0 * a - q6.a(objectArray17).f(objectArray18);
                    objectArray21[0] = "+";
                    q6.a(objectArray16).j(objectArray21);
                    Object[] objectArray22 = new Object[9];
                    objectArray22[8] = this.g;
                    objectArray22[7] = this.h;
                    objectArray22[6] = this.h;
                    objectArray22[5] = this.g;
                    objectArray22[4] = a * 2.0;
                    objectArray22[3] = this.e - 26.0 * a;
                    objectArray22[2] = l16;
                    objectArray22[1] = this.d + this.f * 0.75 - a;
                    objectArray22[0] = this.c + 13.0 * a;
                    qj_.h(objectArray22);
                    Object[] objectArray23 = new Object[5];
                    objectArray23[4] = this.g;
                    objectArray23[3] = a * 2.0;
                    objectArray23[2] = this.d + this.f * 0.75 - a;
                    objectArray23[1] = this.c + 12.0 * a;
                    objectArray23[0] = l17;
                    qj_.p(objectArray23);
                    CallSite callSite = StringDecryptor.a("r", (long)-4302880648032951184L, (long)l);
                    Object[] objectArray24 = new Object[5];
                    objectArray24[4] = this.h;
                    objectArray24[3] = a * 2.0;
                    objectArray24[2] = this.d + this.f * 0.75 - a;
                    objectArray24[1] = this.c + 12.0 * a + (this.e - 26.0 * a);
                    objectArray24[0] = l17;
                    qj_.p(objectArray24);
                    qv_ qv_2 = new qv_(new qt_((int)(255.0 * this.a(new Object[0])), 255, 255), 1.0f, l18, 1.0f);
                    CallSite callSite2 = callSite;
                    (new Object[1])[0] = l13;
                    qv_2.b.a((Object[])new Object[1]).g = true;
                    Object[] objectArray25 = new Object[5];
                    objectArray25[4] = qv_2;
                    objectArray25[3] = a * 4.0;
                    objectArray25[2] = this.d + this.f * 0.75 - a * 2.0;
                    objectArray25[1] = this.c + 10.0 * a + (this.e - 26.0 * a) * this.a(new Object[0]);
                    objectArray25[0] = l17;
                    qj_.p(objectArray25);
                    if (callSite2 != null) break block6;
                    try {
                        if (StringDecryptor.a("r", (long)-4064593359709850333L, (long)l) == false) break block5;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = false;
                    break block7;
                }
                bl = true;
            }
            StringDecryptor.a("r", (boolean)bl, (long)-4145647488540424970L, (long)l);
        }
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
        long l13 = l10 ^ 0xEA662C8957EL;
        long l14 = l10 ^ 0x5CAE3A5270B5L;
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
                boolean bl = hz_.d(objectArray2);
                if (bl) {
                    double d12 = d - (this.c + 12.0 * a);
                    double d13 = d12 / (this.e - 24.0 * a);
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = this.b(new Object[0]);
                    objectArray3[1] = d13;
                    objectArray3[0] = l14;
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = Mth.clamp(t7.a(objectArray3), 0.0, 1.0);
                    objectArray4[0] = l13;
                    this.b(objectArray4);
                    return true;
                }
            }
            Object[] objectArray5 = new Object[6];
            objectArray5[5] = d11;
            objectArray5[4] = d10;
            objectArray5[3] = n;
            objectArray5[2] = d9;
            objectArray5[1] = d;
            objectArray5[0] = l12;
            n10 = super.b(objectArray5) ? 1 : 0;
        }
        return n10 != 0;
    }

    public abstract void b(Object[] var1);

    public abstract double a(Object[] var1);

    public abstract double b(Object[] var1);

    public abstract void c(Object[] var1);
}

