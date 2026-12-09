/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.client.module.BaseModule;
import dev.boze.api.client.module.ClientModule;
import dev.boze.api.option.ColorOption;
import dev.boze.api.option.ColorOption$Value;
import dev.boze.api.render.ClientColor;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.ef_;
import dev.boze.client.eg_;
import dev.boze.client.jS;
import dev.boze.client.k5;
import dev.boze.client.qq_;
import dev.boze.client.qv_;
import dev.boze.client.rt_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ea_
extends ColorOption
implements jS {
    private final rt_ a;
    private static final long e = 92563817485408L;
    private static final Map l = new HashMap(13);

    public ea_(ClientModule clientModule, rt_ rt_2, long l) {
        long l10 = (l = e ^ l) ^ 0x285B9BE45931L;
        super((BaseModule)clientModule, rt_2.a, rt_2.b, (ClientColor)new eg_("_default", rt_2.q, l10), rt_2.r, rt_2.o ? rt_2.r : rt_2.s, rt_2.o);
        this.a = rt_2;
    }

    @Override
    public ColorOption$Value getValue() {
        long l = e ^ 0x6A4C1264D4EDL;
        long l10 = l ^ 0x5306246DE90EL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        return this.a(objectArray);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public ColorOption$Value setValue(ColorOption$Value colorOption$Value) {
        ColorOption$Value colorOption$Value2;
        qq_ qq_2;
        float f;
        ColorOption$Value colorOption$Value3;
        long l;
        long l10 = l = e ^ 0x664E1E79FB90L;
        long l11 = l10 ^ 0x7EEDA34B98E0L;
        long l12 = l10 ^ 0x3752F781F98EL;
        long l13 = l10 ^ 0x1F03258BF872L;
        long l14 = l10 ^ 0x5F042870C673L;
        String string = ef_.a();
        try {
            colorOption$Value3 = colorOption$Value;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        try {
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException3) {
                throw new RuntimeException(matchException3);
            }
        }
        String string2 = colorOption$Value3.name;
        float f5 = colorOption$Value.fillOpacity;
        try {
            float f10 = f = this.isSingleOpacity() ? f5 : colorOption$Value.outlineOpacity;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        if (string2.startsWith("_default")) {
            ColorOption$Value colorOption$Value4;
            Object[] objectArray = new Object[1];
            objectArray[0] = l13;
            qv_ qv_2 = this.a.b(objectArray);
            try {
                qv_2.c = f5;
                qv_2.d = f;
                colorOption$Value4 = this.isSingleOpacity() ? new ColorOption$Value("_default", new eg_("_default", this.a.q, l12), f5) : new ColorOption$Value("_default", new eg_("_default", this.a.q, l12), f5, f);
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            ColorOption$Value colorOption$Value5 = colorOption$Value4;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = colorOption$Value5;
            objectArray2[0] = this;
            return ea_.b(objectArray2);
        }
        Object object = k5.x.y;
        synchronized (object) {
            qq_2 = (qq_)k5.x.y.get(string2);
        }
        try {
            if (qq_2 == null) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l14;
                return this.a(objectArray);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        object = new qv_(string2, qq_2, f5, f);
        Object[] objectArray = new Object[2];
        objectArray[1] = object;
        objectArray[0] = l11;
        this.a.c(objectArray);
        eg_ eg_2 = new eg_(string2, qq_2, l12);
        try {
            colorOption$Value2 = this.isSingleOpacity() ? new ColorOption$Value(string2, eg_2, f5) : new ColorOption$Value(string2, eg_2, f5, f);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        ColorOption$Value colorOption$Value6 = colorOption$Value2;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = colorOption$Value6;
        objectArray3[0] = this;
        return ea_.c(objectArray3);
    }

    @Override
    public ColorOption$Value reset() {
        long l = e ^ 0x3B9195069CCEL;
        long l10 = l ^ 0x42DCAEF49F2CL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        this.a.b(objectArray);
        return ea_.d(new Object[]{this});
    }

    @Override
    public rt_ a(Object[] objectArray) {
        return this.a;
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
    private boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string3 = (String)objectArray[1];
        String string2 = (String)objectArray[2];
        l = e ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)5303783474828491324L, (long)l);
        String string = string3;
        if (callSite == null) {
            block9: {
                try {
                    if (string != null) break block9;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (string2 != null) return false;
                return true;
            }
            string = string3;
        }
        boolean bl = string.equals(string2);
        return bl;
    }

    private boolean c(Object[] objectArray) {
        float f;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                float f5 = ((Float)objectArray[1]).floatValue();
                float f10 = ((Float)objectArray[2]).floatValue();
                l = e ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)7265077825006016372L, (long)l);
                float f11 = Math.abs(f5 - f10) - 1.0E-4f;
                f = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
                if (callSite != null) break block2;
                if (f >= 0) break block3;
                f = 1.0f;
                break block2;
            }
            f = 0.0f;
        }
        return (boolean)f;
    }

    // removed duplicate method

    @Override
    public Object setValue(Object object) {
        return this.setValue((ColorOption$Value)object);
    }

    // removed duplicate method

    @Override
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    public static ColorOption$Value d(Object[] objectArray) {
        ea_ ea_2 = (ea_)objectArray[0];
        return super.reset();
    }

    public static ColorOption$Value e(Object[] objectArray) {
        ea_ ea_2 = (ea_)objectArray[0];
        ColorOption$Value colorOption$Value = (ColorOption$Value)objectArray[1];
        return super.setValue(colorOption$Value);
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

