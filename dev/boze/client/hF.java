/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.he_;
import dev.boze.client.qj_;
import dev.boze.client.qt_;
import dev.boze.client.qv_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class hF
extends he_ {
    private static final Map k = new HashMap(13);

    public hF(String string, double d, double d9, double d10, double d11) {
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
        long l11 = l10 ^ 0x7DF943FC7E80L;
        long l12 = l10 ^ 0x79F615599283L;
        long l13 = l10 ^ 0x28934EE79C4L;
        long l14 = l10 ^ 0x7C324A965E9FL;
        float[] fArray = this.a(new Object[0]);
        qv_ qv_2 = new qv_(new qt_((int)(255.0f * fArray[0]), 0, 255), 1.0f, l13, 1.0f);
        (new Object[1])[0] = l11;
        qv_2.b.a((Object[])new Object[1]).g = true;
        qv_ qv_3 = new qv_(new qt_((int)(255.0f * fArray[0]), 255, 255), 1.0f, l13, 1.0f);
        (new Object[1])[0] = l11;
        qv_3.b.a((Object[])new Object[1]).g = true;
        qv_ qv_4 = new qv_(new qt_((int)(255.0f * fArray[0]), 255, 0), 1.0f, l13, 1.0f);
        (new Object[1])[0] = l11;
        qv_4.b.a((Object[])new Object[1]).g = true;
        qv_ qv_5 = new qv_(new qt_((int)(255.0f * fArray[0]), 0, 0), 1.0f, l13, 1.0f);
        (new Object[1])[0] = l11;
        qv_5.b.a((Object[])new Object[1]).g = true;
        Object[] objectArray2 = new Object[9];
        objectArray2[8] = qv_5;
        objectArray2[7] = qv_4;
        objectArray2[6] = qv_3;
        objectArray2[5] = qv_2;
        objectArray2[4] = this.f - a * 2.0;
        objectArray2[3] = this.e - a * 2.0;
        objectArray2[2] = l12;
        objectArray2[1] = this.d + a;
        objectArray2[0] = this.c + a;
        qj_.h(objectArray2);
        qv_ qv_6 = new qv_(new qt_(255 - (int)(255.0f * fArray[0]), 255 - (int)(255.0f * fArray[1]), 255 - (int)(255.0f * fArray[2])), 1.0f, l13, 1.0f);
        (new Object[1])[0] = l11;
        qv_6.b.a((Object[])new Object[1]).g = true;
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = qv_6;
        objectArray3[3] = a * 2.0;
        objectArray3[2] = this.d + (double)(1.0f - fArray[2]) * (this.f - a * 2.0);
        objectArray3[1] = this.c + (double)fArray[1] * (this.e - a * 2.0);
        objectArray3[0] = l14;
        qj_.p(objectArray3);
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
        long l12 = l10 ^ 0x3DAA456B434BL;
        CallSite callSite = StringDecryptor.a("r", (long)-6460391960932678047L, (long)l);
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = this.f - a * 2.0;
        objectArray2[5] = this.e - a * 2.0;
        objectArray2[4] = l11;
        objectArray2[3] = this.d + a;
        objectArray2[2] = this.c + a;
        objectArray2[1] = d9;
        objectArray2[0] = d;
        try {
            if (!hF.d(objectArray2)) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        int n10 = n;
        if (n10 == 0) {
            double d12 = d - (this.c + a);
            double d13 = d9 - (this.d + a);
            double d14 = d12 / (this.e - a * 2.0);
            double d15 = d13 / (this.f - a * 2.0);
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = Float.valueOf(1.0f - (float)d15);
            objectArray3[2] = Float.valueOf((float)d14);
            objectArray3[1] = l12;
            objectArray3[0] = Float.valueOf(this.a(new Object[0])[0]);
            this.b(objectArray3);
            return true;
        }
        if (n != 1) return true;
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = Float.valueOf(1.0f);
        objectArray4[2] = Float.valueOf(1.0f);
        objectArray4[1] = l12;
        objectArray4[0] = Float.valueOf(this.a(new Object[0])[0]);
        this.b(objectArray4);
        return true;
    }

    public abstract float[] a(Object[] var1);

    public abstract void b(Object[] var1);
}

