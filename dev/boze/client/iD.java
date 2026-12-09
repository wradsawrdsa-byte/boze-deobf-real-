/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.addon.AddonModule;
import dev.boze.client.StringDecryptor;
import dev.boze.client.hI;
import dev.boze.client.hJ;
import dev.boze.client.hK;
import dev.boze.client.hS;
import dev.boze.client.he_;
import dev.boze.client.hf_;
import dev.boze.client.hg_;
import dev.boze.client.iw_;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.qt_;
import dev.boze.client.qx_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class iD
extends iw_ {
    private final ArrayList g = new ArrayList();
    private final hf_ h;
    private static final Map m = new HashMap(13);

    public iD(AddonModule addonModule, long l) {
        super(addonModule.getTitle(), 150.0 * hS.a, 30.0 + 80.0 * hS.a, true);
        this.h = new hg_(this, "Bind", this.b + 6.0, this.c + 6.0, this.d - 12.0, 20.0 * hS.a, addonModule);
        this.g.add(this.h);
        this.g.add(new hI(this, "Hold Bind", this.b + 6.0, this.c + 12.0 + 20.0 * hS.a, this.d - 12.0, 20.0 * hS.a, addonModule));
        this.g.add(new hJ(this, "Show in ArrayList", this.b + 6.0, this.c + 18.0 + 40.0 * hS.a, this.d - 12.0, 20.0 * hS.a, addonModule));
        this.g.add(new hK(this, "Toggle Notifications", this.b + 6.0, this.c + 24.0 + 60.0 * hS.a, this.d - 12.0, 20.0 * hS.a, addonModule));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l10;
        long l11;
        long l12;
        float f;
        int n;
        int n10;
        GuiGraphicsExtractor guiGraphicsExtractor;
        block10: {
            double d;
            int n11;
            double d9;
            double d10;
            double d11;
            double d12;
            qj_ qj_2;
            long l13;
            long l14;
            block11: {
                block9: {
                    guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
                    n10 = (Integer)objectArray[1];
                    n = (Integer)objectArray[2];
                    long l15 = (Long)objectArray[3];
                    f = ((Float)objectArray[4]).floatValue();
                    long l16 = l15;
                    l14 = l16 ^ 0x3EC8A7D10952L;
                    l12 = l16 ^ 0x574CC2314908L;
                    long l17 = l16 ^ 0L;
                    long l18 = l16 ^ 0x50A30B00042AL;
                    l13 = l16 ^ 0x7B5EB17725E0L;
                    l11 = l16 ^ 0x2E8ACB8F492EL;
                    l10 = l16 ^ 0x1F417CCFDF6DL;
                    long l19 = l16 ^ 0x2681D3380906L;
                    l = l16 ^ 0x6A7F28B5B60L;
                    Object[] objectArray2 = new Object[5];
                    objectArray2[4] = Float.valueOf(f);
                    objectArray2[3] = l17;
                    objectArray2[2] = n;
                    objectArray2[1] = n10;
                    objectArray2[0] = guiGraphicsExtractor;
                    super.a(objectArray2);
                    CallSite callSite2 = StringDecryptor.a("r", (long)-7193484465685790997L, (long)l15);
                    qj_.c(new Object[0]);
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l10;
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = l19;
                    objectArray4[0] = hS.a * 0.5;
                    q6.a(objectArray3).k(objectArray4);
                    callSite = callSite2;
                    Object[] objectArray5 = new Object[8];
                    objectArray5[7] = StringDecryptor.a("r", (Object)new Object[0], (long)-7078939438845498248L, (long)l15);
                    objectArray5[6] = l18;
                    objectArray5[5] = StringDecryptor.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l15) != false ? hS.a * 6.0 : 0.0;
                    objectArray5[4] = 15;
                    objectArray5[3] = this.e;
                    objectArray5[2] = this.d;
                    objectArray5[1] = this.c;
                    objectArray5[0] = this.b;
                    qj_.n(objectArray5);
                    if (StringDecryptor.a("r", (Object)new Object[0], (long)-7117154109831452222L, (long)l15) == false) break block10;
                    try {
                        qj_2 = wo.j.b;
                        d12 = this.b;
                        d11 = this.c;
                        d10 = this.d;
                        d9 = this.e;
                        n11 = 15;
                        if (StringDecryptor.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l15) == false) break block9;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    d = hS.a * 6.0;
                    break block11;
                }
                d = 0.0;
            }
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l13;
            float f5 = 1.0f;
            qt_ qt_2 = qx_.a.b.a(objectArray6);
            double d13 = d;
            int n12 = n11;
            double d14 = d9;
            double d15 = d10;
            Object[] objectArray7 = new Object[9];
            objectArray7[8] = Float.valueOf(f5);
            objectArray7[7] = qt_2;
            objectArray7[6] = d13;
            objectArray7[5] = n12;
            objectArray7[4] = d14;
            objectArray7[3] = d15;
            objectArray7[2] = l14;
            objectArray7[1] = d11;
            objectArray7[0] = d12;
            qj_2.o(objectArray7);
        }
        for (he_ he_2 : this.g) {
            Object[] objectArray8 = new Object[5];
            objectArray8[4] = Float.valueOf(f);
            objectArray8[3] = n;
            objectArray8[2] = n10;
            objectArray8[1] = guiGraphicsExtractor;
            objectArray8[0] = l;
            he_2.a(objectArray8);
            if (callSite == false) return;
        }
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l12;
        qj_.d(objectArray9);
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l10;
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l11;
        q6.a(objectArray10).n(objectArray11);
    }

    // removed duplicate method

    @Override
    public boolean d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        int n10 = (Integer)objectArray[2];
        int n11 = (Integer)objectArray[3];
        long l10 = l;
        long l11 = l10 ^ 0x40EAAE1AA3D7L;
        long l12 = l10 ^ 0L;
        Iterator iterator = this.g.iterator();
        CallSite callSite = StringDecryptor.a("r", (long)-5432875402791823782L, (long)l);
        while (iterator.hasNext()) {
            he_ he_2 = (he_)iterator.next();
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = n11;
            objectArray2[2] = l11;
            objectArray2[1] = n10;
            objectArray2[0] = n;
            boolean bl = he_2.c(objectArray2);
            if (!bl) continue;
            return true;
        }
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = n11;
        objectArray3[2] = n10;
        objectArray3[1] = n;
        objectArray3[0] = l12;
        return super.d(objectArray3);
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

