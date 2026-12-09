/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.option.ColorOption;
import dev.boze.api.option.ColorOption$Value;
import dev.boze.api.render.ClientColor;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dv_;
import dev.boze.client.eg_;
import dev.boze.client.hS;
import dev.boze.client.hq_;
import dev.boze.client.hr_;
import dev.boze.client.hs_;
import dev.boze.client.i4;
import dev.boze.client.iK;
import dev.boze.client.iN;
import dev.boze.client.iU;
import dev.boze.client.i__;
import dev.boze.client.iz_;
import dev.boze.client.jg_;
import dev.boze.client.jh_;
import dev.boze.client.jj_;
import dev.boze.client.k5;
import dev.boze.client.qq_;
import dev.boze.client.qr_;
import dev.boze.client.qs_;
import dev.boze.client.qt_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class iL
extends iK {
    private final ColorOption r;
    private final hq_ s;
    private final hq_ t;
    private static final long u = 10471762838282L;
    private static final Map x = new HashMap(13);

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public iL(long l, ColorOption colorOption) {
        block5: {
            CallSite callSite;
            block4: {
                long l10 = (l = u ^ l) ^ 0x1879583A1295L;
                int n = (int)(l10 >>> 48);
                long l11 = l10 << 16 >>> 16;
                callSite = StringDecryptor.a("r", (long)2002838006774003979L, (long)l);
                int n10 = colorOption.isSingleOpacity() ? 1 : 2;
                double d = 0.4;
                double d9 = 0.125;
                i__ i__2 = i__.TextAddClose;
                String string = "Choose " + colorOption.name;
                super((char)n, string, i__2, d9, d, n10, l11);
                this.r = colorOption;
                this.s = new hr_(this, colorOption.isSingleOpacity() ? "Opacity" : "Fill Opacity", 0.0, 0.0, 0.0, 0.0, colorOption);
                if (callSite == false) break block4;
                if (colorOption.isSingleOpacity()) break block5;
                this.t = new hs_(this, "Outline Opacity", 0.0, 0.0, 0.0, 0.0, colorOption);
            }
            if (callSite != false) return;
        }
        this.t = null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private List a(Object[] objectArray) {
        HashMap hashMap = k5.x.y;
        synchronized (hashMap) {
            ArrayList arrayList = new ArrayList(k5.x.y.keySet());
            Collections.sort(arrayList, String::compareToIgnoreCase);
            return arrayList;
        }
    }

    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void p(Object[] objectArray) {
        boolean bl;
        boolean bl2;
        qq_ qq_2;
        CallSite callSite;
        String string;
        long l;
        long l10;
        long l11;
        long l12;
        double d;
        double d9;
        double d10;
        double d11;
        block25: {
            String string2;
            boolean bl3;
            block24: {
                ColorOption$Value colorOption$Value;
                block23: {
                    block20: {
                        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
                        bl3 = ((Integer)objectArray[1]).intValue();
                        d11 = (Double)objectArray[2];
                        d10 = (Double)objectArray[3];
                        long l13 = (Long)objectArray[4];
                        d9 = (Double)objectArray[5];
                        d = (Double)objectArray[6];
                        long l14 = l13;
                        long l15 = l14 ^ 0x6A01120872D0L;
                        long l16 = l15 >>> 8;
                        int n = (int)(l15 << 56 >>> 56);
                        long l17 = l14 ^ 0x44F4C6532DC8L;
                        l12 = l14 ^ 0x13A882999587L;
                        l11 = l14 ^ 0x1E43821EE14L;
                        l10 = l14 ^ 0x3E6046D45C80L;
                        l = l14 ^ 0x5A5F8A4B74C2L;
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = bl3 ? 1 : 0;
                        objectArray2[1] = (int)((byte)n);
                        objectArray2[0] = l16;
                        string = this.a(objectArray2);
                        callSite = StringDecryptor.a("r", (long)5726351978575994639L, (long)l13);
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = bl3 ? 1 : 0;
                        objectArray3[0] = l17;
                        qq_2 = this.a(objectArray3);
                        colorOption$Value = this.r.getValue();
                        if (callSite != false) break block23;
                        try {
                            if (colorOption$Value.name != null) break block20;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        string2 = "_default";
                        break block24;
                    }
                    colorOption$Value = this.r.getValue();
                }
                string2 = colorOption$Value.name;
            }
            String string3 = string2;
            boolean bl4 = bl3;
            if (callSite == false) {
                bl4 = !bl4;
            }
            bl = bl2 = bl4;
            if (callSite == false) {
                block21: {
                    try {
                        if (!bl) break block21;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = string3.startsWith("_default");
                    break block25;
                }
                bl = string.equals(string3);
            }
        }
        boolean bl5 = bl;
        Object[] objectArray4 = new Object[6];
        objectArray4[5] = bl5;
        objectArray4[4] = d;
        objectArray4[3] = l;
        objectArray4[2] = d9;
        objectArray4[1] = d10;
        objectArray4[0] = d11;
        jg_.c(objectArray4);
        if (callSite == false) {
            block22: {
                try {
                    if (qq_2 == null) break block22;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray5 = new Object[5];
                objectArray5[4] = l10;
                objectArray5[3] = qq_2;
                objectArray5[2] = d;
                objectArray5[1] = d10;
                objectArray5[0] = d11;
                jg_.a(objectArray5);
            }
            Object[] objectArray6 = new Object[5];
            objectArray6[4] = l12;
            objectArray6[3] = d;
            objectArray6[2] = d10;
            objectArray6[1] = d11;
            objectArray6[0] = string;
            jg_.b(objectArray6);
        }
        if (!bl2) {
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = d;
            objectArray7[0] = d10;
            double d12 = jj_.d(objectArray7);
            dv_[] dv_Array = new dv_[]{dv_.DELETE, dv_.DUPLICATE, dv_.EDIT};
            Object[] objectArray8 = new Object[5];
            objectArray8[4] = l11;
            objectArray8[3] = dv_Array;
            objectArray8[2] = d12;
            objectArray8[1] = d9;
            objectArray8[0] = d11;
            jh_.b(objectArray8);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    @Override
    public boolean g(Object[] objectArray) {
        block64: {
            ColorOption$Value colorOption$Value;
            block72: {
                float f;
                float f5;
                qq_ qq_2;
                String string;
                long l;
                block65: {
                    block70: {
                        ColorOption$Value colorOption$Value2;
                        block71: {
                            qq_ qq_3;
                            block63: {
                                boolean bl;
                                long l10;
                                block69: {
                                    float f10;
                                    block62: {
                                        long l11;
                                        double d;
                                        double d9;
                                        double d10;
                                        double d11;
                                        double d12;
                                        double d13;
                                        block67: {
                                            long l12;
                                            long l13;
                                            long l14;
                                            block68: {
                                                String string2;
                                                int n = (Integer)objectArray[0];
                                                long l15 = (Long)objectArray[1];
                                                ((Integer)objectArray[2]).intValue();
                                                d13 = (Double)objectArray[3];
                                                d12 = (Double)objectArray[4];
                                                d11 = (Double)objectArray[5];
                                                d10 = (Double)objectArray[6];
                                                d9 = (Double)objectArray[7];
                                                d = (Double)objectArray[8];
                                                long l16 = l15;
                                                l10 = l16 ^ 0x759984233B47L;
                                                l14 = l16 ^ 0x1EA249E0B7C5L;
                                                long l17 = l16 ^ 0x5004B968919FL;
                                                long l18 = l16 ^ 0x5A8F45B47FD3L;
                                                l = l16 ^ 0x5D2B7C9F2075L;
                                                long l19 = l16 ^ 0x5B5268562292L;
                                                l11 = l16 ^ 0x7510A70067FDL;
                                                long l20 = l16 ^ 0x4D5D576057BFL;
                                                long l21 = l16 ^ 0x4C66FC6336A7L;
                                                int n10 = (int)(l21 >>> 48);
                                                int n11 = (int)(l21 << 16 >>> 32);
                                                int n12 = (int)(l21 << 48 >>> 48);
                                                long l22 = l16 ^ 0x7EF16D33CE87L;
                                                long l23 = l22 >>> 8;
                                                int n13 = (int)(l22 << 56 >>> 56);
                                                long l24 = l16 ^ 0x303752F3F2D1L;
                                                l13 = l16 ^ 0x1B20C27CB5E2L;
                                                l12 = l16 ^ 0x314C6E5AA63FL;
                                                CallSite callSite = StringDecryptor.a("r", (long)-923516956716620968L, (long)l15);
                                                if (n == 0) {
                                                    string2 = "_default";
                                                } else {
                                                    Object[] objectArray2 = new Object[3];
                                                    objectArray2[2] = n;
                                                    objectArray2[1] = (int)((byte)n13);
                                                    objectArray2[0] = l23;
                                                    string2 = this.a(objectArray2);
                                                }
                                                string = string2;
                                                Object[] objectArray3 = new Object[2];
                                                objectArray3[1] = n;
                                                objectArray3[0] = l17;
                                                qq_2 = this.a(objectArray3);
                                                bl = n == 0;
                                                Object[] objectArray4 = new Object[2];
                                                objectArray4[1] = d10;
                                                objectArray4[0] = d12;
                                                double d14 = jj_.d(objectArray4);
                                                if (bl) break block67;
                                                Object[] objectArray5 = new Object[4];
                                                objectArray5[3] = 0;
                                                objectArray5[2] = d11;
                                                objectArray5[1] = d13;
                                                objectArray5[0] = l24;
                                                Object[] objectArray6 = new Object[5];
                                                objectArray6[4] = d14;
                                                objectArray6[3] = jj_.c(objectArray5);
                                                objectArray6[2] = d;
                                                objectArray6[1] = l20;
                                                objectArray6[0] = d9;
                                                if (jj_.b(objectArray6)) {
                                                    if (qq_2 != null) {
                                                        Object[] objectArray7 = new Object[1];
                                                        objectArray7[0] = l18;
                                                        qq_2.c(objectArray7);
                                                    }
                                                    HashMap hashMap = k5.x.y;
                                                    // MONITORENTER : hashMap
                                                    k5.x.y.remove(string);
                                                    // MONITOREXIT : hashMap
                                                    if (string.equals(this.r.getValue().name)) {
                                                        this.r.reset();
                                                    }
                                                    jj_.a(new Object[0]);
                                                    return true;
                                                }
                                                Object[] objectArray8 = new Object[4];
                                                objectArray8[3] = 1;
                                                objectArray8[2] = d11;
                                                objectArray8[1] = d13;
                                                objectArray8[0] = l24;
                                                Object[] objectArray9 = new Object[5];
                                                objectArray9[4] = d14;
                                                objectArray9[3] = jj_.c(objectArray8);
                                                objectArray9[2] = d;
                                                objectArray9[1] = l20;
                                                objectArray9[0] = d9;
                                                if (jj_.b(objectArray9)) {
                                                    HashMap hashMap;
                                                    Object object = this.p;
                                                    if (this.p.isEmpty()) {
                                                        object = "Copy_Of_" + string;
                                                        hashMap = k5.x.y;
                                                        // MONITORENTER : hashMap
                                                        while (k5.x.y.containsKey(object)) {
                                                            object = (String)object + "_";
                                                        }
                                                        // MONITOREXIT : hashMap
                                                    }
                                                    hashMap = k5.x.y;
                                                    // MONITORENTER : hashMap
                                                    if (!k5.x.y.containsKey(object)) {
                                                        Object[] objectArray10 = new Object[3];
                                                        objectArray10[2] = object;
                                                        objectArray10[1] = qq_2;
                                                        objectArray10[0] = l19;
                                                        qq_ qq_4 = this.c(objectArray10);
                                                        if (qq_4 != null) {
                                                            k5.x.y.put(object, qq_4);
                                                            jj_.a(new Object[0]);
                                                        }
                                                    }
                                                    // MONITOREXIT : hashMap
                                                    this.p = "";
                                                    return true;
                                                }
                                                Object[] objectArray11 = new Object[4];
                                                objectArray11[3] = 2;
                                                objectArray11[2] = d11;
                                                objectArray11[1] = d13;
                                                objectArray11[0] = l24;
                                                Object[] objectArray12 = new Object[5];
                                                objectArray12[4] = d14;
                                                objectArray12[3] = jj_.c(objectArray11);
                                                objectArray12[2] = d;
                                                objectArray12[1] = l20;
                                                objectArray12[0] = d9;
                                                if (!jj_.b(objectArray12)) break block67;
                                                boolean bl2 = qq_2 instanceof qt_;
                                                if (bl2) {
                                                    qt_ qt_2 = (qt_)qq_2;
                                                    Object[] objectArray13 = new Object[3];
                                                    objectArray13[2] = new i4((char)n10, string, n11, (short)n12, qt_2, this);
                                                    objectArray13[1] = this;
                                                    objectArray13[0] = l13;
                                                    wo.j.b(objectArray13);
                                                    return true;
                                                }
                                                break block68;
                                                if (true) { // pseudo catch (MatchException matchException)
                                                    throw matchException;
                                                }
                                            }
                                            if (qq_2 instanceof qr_) {
                                                qr_ qr_2 = (qr_)qq_2;
                                                Object[] objectArray14 = new Object[3];
                                                objectArray14[2] = new iN(l12, string, qr_2, this);
                                                objectArray14[1] = this;
                                                objectArray14[0] = l13;
                                                wo.j.b(objectArray14);
                                                return true;
                                            }
                                            if (!(qq_2 instanceof qs_)) return true;
                                            qs_ qs_2 = (qs_)qq_2;
                                            Object[] objectArray15 = new Object[3];
                                            objectArray15[2] = new iU(string, qs_2, l14, this);
                                            objectArray15[1] = this;
                                            objectArray15[0] = l13;
                                            wo.j.b(objectArray15);
                                            return true;
                                        }
                                        Object[] objectArray16 = new Object[7];
                                        objectArray16[6] = d10;
                                        objectArray16[5] = l11;
                                        objectArray16[4] = d11;
                                        objectArray16[3] = d12;
                                        objectArray16[2] = d13;
                                        objectArray16[1] = d;
                                        objectArray16[0] = d9;
                                        if (!jj_.a(objectArray16)) return false;
                                        f5 = this.r.getValue().fillOpacity;
                                        if (!this.r.isSingleOpacity()) break block62;
                                        f10 = f5;
                                        break block69;
                                        if (true) { // pseudo catch (MatchException matchException)
                                            throw matchException;
                                        }
                                    }
                                    f10 = f = this.r.getValue().outlineOpacity;
                                }
                                if (!bl) break block70;
                                Object[] objectArray17 = new Object[2];
                                objectArray17[1] = this.r.getDefaultValue().color;
                                objectArray17[0] = l10;
                                qq_3 = this.b(objectArray17);
                                if (qq_3 == null) break block64;
                                if (!this.r.isSingleOpacity()) break block63;
                                colorOption$Value2 = new ColorOption$Value("_default", new eg_("_default", qq_3, l), f5);
                                break block71;
                                if (true) { // pseudo catch (MatchException matchException)
                                    throw matchException;
                                }
                            }
                            colorOption$Value2 = new ColorOption$Value("_default", new eg_("_default", qq_3, l), f5, f);
                        }
                        ColorOption$Value colorOption$Value3 = colorOption$Value2;
                        this.r.setValue(colorOption$Value3);
                        break block64;
                    }
                    if (qq_2 != null) {
                    }
                    break block64;
                    if (!this.r.isSingleOpacity()) break block65;
                    colorOption$Value = new ColorOption$Value(string, new eg_(string, qq_2, l), f5);
                    break block72;
                    if (true) { // pseudo catch (MatchException matchException)
                        throw matchException;
                    }
                }
                colorOption$Value = new ColorOption$Value(string, new eg_(string, qq_2, l), f5, f);
            }
            ColorOption$Value colorOption$Value4 = colorOption$Value;
            this.r.setValue(colorOption$Value4);
        }
        jj_.a(new Object[0]);
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void s(Object[] objectArray) {
        block6: {
            GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
            double d = (Double)objectArray[1];
            double d9 = (Double)objectArray[2];
            long l = (Long)objectArray[3];
            long l10 = l ^ 0x204376C3A1A2L;
            this.s.c = this.b + hS.a * 12.0;
            CallSite callSite = StringDecryptor.a("r", (long)7362603921936594522L, (long)l);
            this.s.d = d;
            this.s.e = this.d - hS.a * 24.0;
            this.s.f = d9;
            Object[] objectArray2 = new Object[5];
            objectArray2[4] = Float.valueOf(0.0f);
            objectArray2[3] = 0;
            objectArray2[2] = 0;
            objectArray2[1] = guiGraphicsExtractor;
            objectArray2[0] = l10;
            this.s.a(objectArray2);
            hq_ hq_2 = this.t;
            if (callSite == false) {
                try {
                    if (hq_2 == null) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.t.c = this.b + hS.a * 12.0;
                this.t.d = d + d9 + hS.a * 2.0;
                this.t.e = this.d - hS.a * 24.0;
                this.t.f = d9;
                hq_2 = this.t;
            }
            Object[] objectArray3 = new Object[5];
            objectArray3[4] = Float.valueOf(0.0f);
            objectArray3[3] = 0;
            objectArray3[2] = 0;
            objectArray3[1] = guiGraphicsExtractor;
            objectArray3[0] = l10;
            hq_2.a(objectArray3);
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
        boolean bl;
        double d11 = (Double)objectArray[0];
        double d10 = (Double)objectArray[1];
        int n = (Integer)objectArray[2];
        double d9 = (Double)objectArray[3];
        long l11 = (Long)objectArray[4];
        double d = (Double)objectArray[5];
        long l = l11;
        long l10 = l ^ 0x3739B19293C8L;
        long l12 = l ^ 0L;
        CallSite callSite = StringDecryptor.a("r", (long)3932382478825575506L, (long)l11);
        hq_ hq_2 = this.s;
        if (callSite != false) {
            try {
                Object[] objectArray2 = new Object[6];
                objectArray2[5] = d;
                objectArray2[4] = d9;
                objectArray2[3] = n;
                objectArray2[2] = d10;
                objectArray2[1] = d11;
                objectArray2[0] = l10;
                if (hq_2.b(objectArray2)) {
                    return true;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            hq_2 = this.t;
        }
        if (hq_2 != null) {
            try {
                Object[] objectArray3 = new Object[6];
                objectArray3[5] = d;
                objectArray3[4] = d9;
                objectArray3[3] = n;
                objectArray3[2] = d10;
                objectArray3[1] = d11;
                objectArray3[0] = l10;
                bl = this.t.b(objectArray3);
                if (callSite == false) return bl;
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
        }
        Object[] objectArray4 = new Object[6];
        objectArray4[5] = d;
        objectArray4[4] = l12;
        objectArray4[3] = d9;
        objectArray4[2] = n;
        objectArray4[1] = d10;
        objectArray4[0] = d11;
        bl = super.b(objectArray4);
        return bl;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void r(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x7D7B490779B0L;
        long l12 = l10 ^ 0xE1440488D7DL;
        HashMap hashMap = k5.x.y;
        synchronized (hashMap) {
            CallSite callSite = StringDecryptor.a("r", (long)4591947826816376185L, (long)l);
            if (callSite == false) return;
            if (this.p.isEmpty()) return;
            if (k5.x.y.containsKey(this.p)) return;
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = new iz_(l12, this, this.p);
            objectArray2[1] = this;
            objectArray2[0] = l11;
            wo.j.b(objectArray2);
            this.p = "";
            return;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    // removed duplicate method

    private qq_ c(Object[] objectArray) {
        boolean bl;
        long l;
        String string;
        qq_ qq_2;
        block9: {
            block10: {
                CallSite callSite;
                long l10;
                block7: {
                    block8: {
                        long l11 = (Long)objectArray[0];
                        qq_2 = (qq_)objectArray[1];
                        string = (String)objectArray[2];
                        long l12 = l11 = u ^ l11;
                        l10 = l12 ^ 0x4F046071659L;
                        l = l12 ^ 0x621B106570E4L;
                        callSite = StringDecryptor.a("r", (long)-7893731835612630861L, (long)l11);
                        bl = qq_2 instanceof qt_;
                        if (callSite == false) break block7;
                        if (!bl) break block8;
                        qt_ qt_2 = (qt_)qq_2;
                        return qt_2.c(new Object[0]);
                    }
                    bl = qq_2 instanceof qr_;
                }
                if (callSite == false) break block9;
                if (!bl) break block10;
                qr_ qr_2 = (qr_)qq_2;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                return qr_2.b(objectArray2);
            }
            bl = qq_2 instanceof qs_;
        }
        if (bl) {
            qs_ qs_2 = (qs_)qq_2;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = string;
            objectArray3[0] = l;
            return qs_2.b(objectArray3);
        }
        return null;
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

