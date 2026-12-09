/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.hS;
import dev.boze.client.iA;
import dev.boze.client.iM;
import dev.boze.client.iw_;
import dev.boze.client.iy_;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.qt_;
import dev.boze.client.qx_;
import dev.boze.client.r5;
import dev.boze.client.r_;
import dev.boze.client.ro_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ix_
extends iw_ {
    private final ro_ g;
    private double h;
    private static final long i = 129216099928335L;
    private static final Map m = new HashMap(13);

    public ix_(long l, ro_ ro_2) {
        long l10 = (l = i ^ l) ^ 0x8115A5FEB05L;
        super(l10, "Add Account", 0.1, 0.2);
        this.g = ro_2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        long l16;
        block15: {
            block13: {
                double d;
                int n;
                double d9;
                double d10;
                double d11;
                double d12;
                qj_ qj_2;
                long l17;
                long l18;
                block16: {
                    block14: {
                        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
                        ((Integer)objectArray[1]).intValue();
                        ((Integer)objectArray[2]).intValue();
                        l16 = (Long)objectArray[3];
                        float f = ((Float)objectArray[4]).floatValue();
                        long l19 = l16;
                        l15 = l19 ^ 0x4F326EE050EAL;
                        l18 = l19 ^ 0x3EC8A7D10952L;
                        l14 = l19 ^ 0x574CC2314908L;
                        l13 = l19 ^ 0x50A30B00042AL;
                        l17 = l19 ^ 0x7B5EB17725E0L;
                        l12 = l19 ^ 0x1991B774FED2L;
                        l11 = l19 ^ 0x2E8ACB8F492EL;
                        l10 = l19 ^ 0x1F417CCFDF6DL;
                        l = l19 ^ 0x504FBD5D2AFCL;
                        long l20 = l19 ^ 0x2681D3380906L;
                        qj_.c(new Object[0]);
                        CallSite callSite = StringDecryptor.a("r", (long)-7193484465685790997L, (long)l16);
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l10;
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = l20;
                        objectArray3[0] = hS.a * 0.5;
                        q6.a(objectArray2).k(objectArray3);
                        Object[] objectArray4 = new Object[1];
                        objectArray4[0] = l10;
                        Object[] objectArray5 = new Object[1];
                        objectArray5[0] = l15;
                        this.h = (this.e - hS.a * 36.0 - q6.a(objectArray4).h(objectArray5)) / 4.0;
                        CallSite callSite2 = callSite;
                        Object[] objectArray6 = new Object[8];
                        objectArray6[7] = StringDecryptor.a("r", (Object)new Object[0], (long)-7078939438845498248L, (long)l16);
                        objectArray6[6] = l13;
                        objectArray6[5] = StringDecryptor.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l16) != false ? hS.a * 6.0 : 0.0;
                        objectArray6[4] = 15;
                        objectArray6[3] = this.e;
                        objectArray6[2] = this.d;
                        objectArray6[1] = this.c;
                        objectArray6[0] = this.b;
                        qj_.n(objectArray6);
                        if (callSite2 == false) break block15;
                        try {
                            if (StringDecryptor.a("r", (Object)new Object[0], (long)-7117154109831452222L, (long)l16) == false) break block13;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        qj_2 = wo.j.b;
                        d12 = this.b;
                        d11 = this.c;
                        d10 = this.d;
                        d9 = this.e;
                        n = 15;
                        if (StringDecryptor.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l16) == false) break block14;
                        d = hS.a * 6.0;
                        break block16;
                    }
                    d = 0.0;
                }
                Object[] objectArray7 = new Object[1];
                objectArray7[0] = l17;
                float f = 1.0f;
                qt_ qt_2 = qx_.a.b.a(objectArray7);
                double d13 = d;
                int n10 = n;
                double d14 = d9;
                double d15 = d10;
                Object[] objectArray8 = new Object[9];
                objectArray8[8] = Float.valueOf(f);
                objectArray8[7] = qt_2;
                objectArray8[6] = d13;
                objectArray8[5] = n10;
                objectArray8[4] = d14;
                objectArray8[3] = d15;
                objectArray8[2] = l18;
                objectArray8[1] = d11;
                objectArray8[0] = d12;
                qj_2.o(objectArray8);
            }
            Object[] objectArray9 = new Object[1];
            objectArray9[0] = l10;
            Object[] objectArray10 = new Object[1];
            objectArray10[0] = l10;
            Object[] objectArray11 = new Object[2];
            objectArray11[1] = this.a;
            objectArray11[0] = l12;
            Object[] objectArray12 = new Object[5];
            objectArray12[4] = l;
            objectArray12[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l16);
            objectArray12[2] = this.c + hS.a * 6.0;
            objectArray12[1] = this.b + this.d * 0.5 - q6.a(objectArray10).f(objectArray11) * 0.5;
            objectArray12[0] = this.a;
            q6.a(objectArray9).j(objectArray12);
        }
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l10;
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l15;
        Object[] objectArray15 = new Object[8];
        objectArray15[7] = StringDecryptor.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)l16);
        objectArray15[6] = l13;
        objectArray15[5] = StringDecryptor.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l16) != false ? hS.a * 6.0 : 0.0;
        objectArray15[4] = 15;
        objectArray15[3] = this.h;
        objectArray15[2] = this.d - hS.a * 12.0;
        objectArray15[1] = this.c + hS.a * 12.0 + q6.a(objectArray13).h(objectArray14);
        objectArray15[0] = this.b + hS.a * 6.0;
        qj_.n(objectArray15);
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l10;
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l10;
        Object[] objectArray18 = new Object[2];
        objectArray18[1] = "Microsoft";
        objectArray18[0] = l12;
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l10;
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l15;
        Object[] objectArray21 = new Object[1];
        objectArray21[0] = l10;
        Object[] objectArray22 = new Object[1];
        objectArray22[0] = l15;
        Object[] objectArray23 = new Object[5];
        objectArray23[4] = l;
        objectArray23[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l16);
        objectArray23[2] = this.c + hS.a * 12.0 + q6.a(objectArray19).h(objectArray20) + this.h * 0.5 - q6.a(objectArray21).h(objectArray22) * 0.5;
        objectArray23[1] = this.b + this.d * 0.5 - q6.a(objectArray17).f(objectArray18) * 0.5;
        objectArray23[0] = "Microsoft";
        q6.a(objectArray16).j(objectArray23);
        Object[] objectArray24 = new Object[1];
        objectArray24[0] = l10;
        Object[] objectArray25 = new Object[1];
        objectArray25[0] = l15;
        Object[] objectArray26 = new Object[8];
        objectArray26[7] = StringDecryptor.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)l16);
        objectArray26[6] = l13;
        objectArray26[5] = StringDecryptor.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l16) != false ? hS.a * 6.0 : 0.0;
        objectArray26[4] = 15;
        objectArray26[3] = this.h;
        objectArray26[2] = this.d - hS.a * 12.0;
        objectArray26[1] = this.c + this.h + hS.a * 18.0 + q6.a(objectArray24).h(objectArray25);
        objectArray26[0] = this.b + hS.a * 6.0;
        qj_.n(objectArray26);
        Object[] objectArray27 = new Object[1];
        objectArray27[0] = l10;
        Object[] objectArray28 = new Object[1];
        objectArray28[0] = l10;
        Object[] objectArray29 = new Object[2];
        objectArray29[1] = "Altening";
        objectArray29[0] = l12;
        Object[] objectArray30 = new Object[1];
        objectArray30[0] = l10;
        Object[] objectArray31 = new Object[1];
        objectArray31[0] = l15;
        Object[] objectArray32 = new Object[1];
        objectArray32[0] = l10;
        Object[] objectArray33 = new Object[1];
        objectArray33[0] = l15;
        Object[] objectArray34 = new Object[5];
        objectArray34[4] = l;
        objectArray34[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l16);
        objectArray34[2] = this.c + this.h + hS.a * 18.0 + q6.a(objectArray30).h(objectArray31) + this.h * 0.5 - q6.a(objectArray32).h(objectArray33) * 0.5;
        objectArray34[1] = this.b + this.d * 0.5 - q6.a(objectArray28).f(objectArray29) * 0.5;
        objectArray34[0] = "Altening";
        q6.a(objectArray27).j(objectArray34);
        Object[] objectArray35 = new Object[1];
        objectArray35[0] = l10;
        Object[] objectArray36 = new Object[1];
        objectArray36[0] = l15;
        Object[] objectArray37 = new Object[8];
        objectArray37[7] = StringDecryptor.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)l16);
        objectArray37[6] = l13;
        objectArray37[5] = StringDecryptor.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l16) != false ? hS.a * 6.0 : 0.0;
        objectArray37[4] = 15;
        objectArray37[3] = this.h;
        objectArray37[2] = this.d - hS.a * 12.0;
        objectArray37[1] = this.c + this.h * 2.0 + hS.a * 24.0 + q6.a(objectArray35).h(objectArray36);
        objectArray37[0] = this.b + hS.a * 6.0;
        qj_.n(objectArray37);
        Object[] objectArray38 = new Object[1];
        objectArray38[0] = l10;
        Object[] objectArray39 = new Object[1];
        objectArray39[0] = l10;
        Object[] objectArray40 = new Object[2];
        objectArray40[1] = "Cracked";
        objectArray40[0] = l12;
        Object[] objectArray41 = new Object[1];
        objectArray41[0] = l10;
        Object[] objectArray42 = new Object[1];
        objectArray42[0] = l15;
        Object[] objectArray43 = new Object[1];
        objectArray43[0] = l10;
        Object[] objectArray44 = new Object[1];
        objectArray44[0] = l15;
        Object[] objectArray45 = new Object[5];
        objectArray45[4] = l;
        objectArray45[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l16);
        objectArray45[2] = this.c + this.h * 2.0 + hS.a * 24.0 + q6.a(objectArray41).h(objectArray42) + this.h * 0.5 - q6.a(objectArray43).h(objectArray44) * 0.5;
        objectArray45[1] = this.b + this.d * 0.5 - q6.a(objectArray39).f(objectArray40) * 0.5;
        objectArray45[0] = "Cracked";
        q6.a(objectArray38).j(objectArray45);
        Object[] objectArray46 = new Object[1];
        objectArray46[0] = l10;
        Object[] objectArray47 = new Object[1];
        objectArray47[0] = l15;
        Object[] objectArray48 = new Object[8];
        objectArray48[7] = StringDecryptor.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)l16);
        objectArray48[6] = l13;
        objectArray48[5] = StringDecryptor.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l16) != false ? hS.a * 6.0 : 0.0;
        objectArray48[4] = 15;
        objectArray48[3] = this.h;
        objectArray48[2] = this.d - hS.a * 12.0;
        objectArray48[1] = this.c + this.h * 3.0 + hS.a * 30.0 + q6.a(objectArray46).h(objectArray47);
        objectArray48[0] = this.b + hS.a * 6.0;
        qj_.n(objectArray48);
        Object[] objectArray49 = new Object[1];
        objectArray49[0] = l10;
        Object[] objectArray50 = new Object[1];
        objectArray50[0] = l10;
        Object[] objectArray51 = new Object[2];
        objectArray51[1] = "Cancel";
        objectArray51[0] = l12;
        Object[] objectArray52 = new Object[1];
        objectArray52[0] = l10;
        Object[] objectArray53 = new Object[1];
        objectArray53[0] = l15;
        Object[] objectArray54 = new Object[1];
        objectArray54[0] = l10;
        Object[] objectArray55 = new Object[1];
        objectArray55[0] = l15;
        Object[] objectArray56 = new Object[5];
        objectArray56[4] = l;
        objectArray56[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l16);
        objectArray56[2] = this.c + this.h * 3.0 + hS.a * 30.0 + q6.a(objectArray52).h(objectArray53) + this.h * 0.5 - q6.a(objectArray54).h(objectArray55) * 0.5;
        objectArray56[1] = this.b + this.d * 0.5 - q6.a(objectArray50).f(objectArray51) * 0.5;
        objectArray56[0] = "Cancel";
        q6.a(objectArray49).j(objectArray56);
        Object[] objectArray57 = new Object[1];
        objectArray57[0] = l14;
        qj_.d(objectArray57);
        Object[] objectArray58 = new Object[1];
        objectArray58[0] = l10;
        Object[] objectArray59 = new Object[1];
        objectArray59[0] = l11;
        q6.a(objectArray58).n(objectArray59);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    // removed duplicate method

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

