/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.hS;
import dev.boze.client.iK;
import dev.boze.client.i__;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.rL;
import dev.boze.client.tS;
import dev.boze.client.tT;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

public class iO
extends iK {
    private final rL r;
    private final CopyOnWriteArrayList s;
    private static final long t = 134435318119237L;
    private static final Map w = new HashMap(13);

    public iO(rL rL2, long l) {
        long l10 = (l = t ^ l) ^ 0x15AD0DC3081FL;
        super(l10, rL2.a, i__.AddClose, 0.1, 0.4);
        this.s = new CopyOnWriteArrayList();
        this.r = rL2;
        Iterator iterator = ((tT)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)8909278313260911468L, (long)l))).a.iterator();
        CallSite callSite = StringDecryptor.a("r", (long)8871980227338508767L, (long)l);
        while (iterator.hasNext()) {
            tS tS2 = (tS)iterator.next();
            this.s.add(tS2.a);
            if (callSite != false) continue;
        }
    }

    @Override
    public int a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.s.size();
    }

    @Override
    public void p(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        int n = (Integer)objectArray[1];
        double d = (Double)objectArray[2];
        double d9 = (Double)objectArray[3];
        long l = (Long)objectArray[4];
        double d10 = (Double)objectArray[5];
        double d11 = (Double)objectArray[6];
        long l10 = l;
        long l11 = l10 ^ 0x465C03A5837DL;
        long l12 = l10 ^ 0x4363D637B83EL;
        long l13 = l10 ^ 0x59CD6645D7BDL;
        long l14 = l10 ^ 0x162F118A0CFAL;
        long l15 = l10 ^ 0x5921D018F96BL;
        String string = (String)this.s.get(n);
        double d12 = d;
        double d13 = d9;
        double d14 = d10;
        double d15 = d11;
        int n10 = 15;
        double d16 = StringDecryptor.a("r", (Object)new Object[0], (long)5582193954810802048L, (long)l) != false ? hS.a * 2.0 : 0.0;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        CallSite callSite = string.equals(this.r.b(objectArray2)) ? StringDecryptor.a("r", (Object)new Object[0], (long)5639310877211226353L, (long)l) : StringDecryptor.a("r", (Object)new Object[0], (long)5716134711965295032L, (long)l);
        Object[] objectArray3 = new Object[8];
        objectArray3[7] = callSite;
        objectArray3[6] = l13;
        objectArray3[5] = d16;
        objectArray3[4] = n10;
        objectArray3[3] = d15;
        objectArray3[2] = d14;
        objectArray3[1] = d13;
        objectArray3[0] = d12;
        qj_.n(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l14;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l14;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l11;
        Object[] objectArray7 = new Object[5];
        objectArray7[4] = l15;
        objectArray7[3] = StringDecryptor.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray7[2] = d9 + d11 * 0.5 - q6.a(objectArray5).h(objectArray6) * 0.5;
        objectArray7[1] = d + hS.a * 6.0;
        objectArray7[0] = string;
        q6.a(objectArray4).j(objectArray7);
    }

    @Override
    public boolean g(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        ((Integer)objectArray[2]).intValue();
        double d = (Double)objectArray[3];
        double d9 = (Double)objectArray[4];
        double d10 = (Double)objectArray[5];
        double d11 = (Double)objectArray[6];
        double d12 = (Double)objectArray[7];
        double d13 = (Double)objectArray[8];
        long l10 = l ^ 0x6F2F6012C680L;
        long l11 = l10 >>> 16;
        int n10 = (int)(l10 << 48 >>> 48);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = (String)this.s.get(n);
        objectArray2[1] = (int)((short)n10);
        objectArray2[0] = l11;
        this.r.d(objectArray2);
        return true;
    }

    @Override
    public void r(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
    }

    @Override
    public void j(Object[] objectArray) {
        block9: {
            double d;
            double d9;
            double d10;
            double d11;
            long l;
            long l10;
            long l11;
            long l12;
            long l13;
            long l14;
            block8: {
                l14 = (Long)objectArray[0];
                long l15 = l14;
                l13 = l15 ^ 0x1C6224A18E3CL;
                long l16 = l15 ^ 0x195DF133B57FL;
                l12 = l15 ^ 0x3F34141DAFCL;
                l11 = l15 ^ 0x4AC1FD352004L;
                l10 = l15 ^ 0x4C11368E01BBL;
                l = l15 ^ 0x31FF71CF42AL;
                CallSite callSite = StringDecryptor.a("r", (long)4827235025122500669L, (long)l14);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l16;
                if (!this.r.b(objectArray2).isEmpty()) break block8;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l10;
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = "Close";
                objectArray4[0] = l11;
                d11 = q6.a(objectArray3).f(objectArray4) + hS.a * 6.0;
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l10;
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l13;
                d10 = q6.a(objectArray5).h(objectArray6) + hS.a * 6.0;
                d9 = this.c + this.e - d10 - hS.a * 6.0;
                d = this.b + this.d * 0.5 - d11 * 0.5;
                double d12 = d;
                double d13 = d9;
                double d14 = d11;
                double d15 = d10;
                int n = 15;
                double d16 = StringDecryptor.a("r", (Object)new Object[0], (long)4627085698171708097L, (long)l14) != false ? hS.a * 6.0 : 0.0;
                Object[] objectArray7 = new Object[8];
                objectArray7[7] = StringDecryptor.a("r", (Object)new Object[0], (long)4761026094717250809L, (long)l14);
                objectArray7[6] = l12;
                objectArray7[5] = d16;
                objectArray7[4] = n;
                objectArray7[3] = d15;
                objectArray7[2] = d14;
                objectArray7[1] = d13;
                objectArray7[0] = d12;
                qj_.n(objectArray7);
                Object[] objectArray8 = new Object[1];
                objectArray8[0] = l10;
                Object[] objectArray9 = new Object[1];
                objectArray9[0] = l10;
                Object[] objectArray10 = new Object[2];
                objectArray10[1] = "Close";
                objectArray10[0] = l11;
                Object[] objectArray11 = new Object[1];
                objectArray11[0] = l10;
                Object[] objectArray12 = new Object[1];
                objectArray12[0] = l13;
                Object[] objectArray13 = new Object[5];
                objectArray13[4] = l;
                objectArray13[3] = StringDecryptor.a("r", (Object)new Object[0], (long)4899286209370339124L, (long)l14);
                objectArray13[2] = d9 + d10 * 0.5 - q6.a(objectArray11).h(objectArray12) * 0.5;
                objectArray13[1] = d + d11 * 0.5 - q6.a(objectArray9).f(objectArray10) * 0.5;
                objectArray13[0] = "Close";
                q6.a(objectArray8).j(objectArray13);
                if (callSite != false) break block9;
            }
            Object[] objectArray14 = new Object[1];
            objectArray14[0] = l10;
            Object[] objectArray15 = new Object[2];
            objectArray15[1] = "Unselect";
            objectArray15[0] = l11;
            Object[] objectArray16 = new Object[1];
            objectArray16[0] = l10;
            Object[] objectArray17 = new Object[2];
            objectArray17[1] = "Close";
            objectArray17[0] = l11;
            d11 = Math.max(q6.a(objectArray14).f(objectArray15), q6.a(objectArray16).f(objectArray17)) + hS.a * 6.0;
            Object[] objectArray18 = new Object[1];
            objectArray18[0] = l10;
            Object[] objectArray19 = new Object[1];
            objectArray19[0] = l13;
            d10 = q6.a(objectArray18).h(objectArray19) + hS.a * 6.0;
            d9 = this.c + this.e - d10 - hS.a * 6.0;
            d = this.b + this.d * 0.25 - d11 * 0.5;
            double d17 = d;
            double d18 = d9;
            double d19 = d11;
            double d20 = d10;
            int n = 15;
            double d21 = StringDecryptor.a("r", (Object)new Object[0], (long)4627085698171708097L, (long)l14) != false ? hS.a * 6.0 : 0.0;
            Object[] objectArray20 = new Object[8];
            objectArray20[7] = StringDecryptor.a("r", (Object)new Object[0], (long)4761026094717250809L, (long)l14);
            objectArray20[6] = l12;
            objectArray20[5] = d21;
            objectArray20[4] = n;
            objectArray20[3] = d20;
            objectArray20[2] = d19;
            objectArray20[1] = d18;
            objectArray20[0] = d17;
            qj_.n(objectArray20);
            Object[] objectArray21 = new Object[1];
            objectArray21[0] = l10;
            Object[] objectArray22 = new Object[1];
            objectArray22[0] = l10;
            Object[] objectArray23 = new Object[2];
            objectArray23[1] = "Unselect";
            objectArray23[0] = l11;
            Object[] objectArray24 = new Object[1];
            objectArray24[0] = l10;
            Object[] objectArray25 = new Object[1];
            objectArray25[0] = l13;
            Object[] objectArray26 = new Object[5];
            objectArray26[4] = l;
            objectArray26[3] = StringDecryptor.a("r", (Object)new Object[0], (long)4899286209370339124L, (long)l14);
            objectArray26[2] = d9 + d10 * 0.5 - q6.a(objectArray24).h(objectArray25) * 0.5;
            objectArray26[1] = d + d11 * 0.5 - q6.a(objectArray22).f(objectArray23) * 0.5;
            objectArray26[0] = "Unselect";
            q6.a(objectArray21).j(objectArray26);
            double d22 = this.b + this.d * 0.75 - d11 * 0.5;
            double d23 = d22;
            double d24 = d9;
            double d25 = d11;
            double d26 = d10;
            int n10 = 15;
            double d27 = StringDecryptor.a("r", (Object)new Object[0], (long)4627085698171708097L, (long)l14) != false ? hS.a * 6.0 : 0.0;
            Object[] objectArray27 = new Object[8];
            objectArray27[7] = StringDecryptor.a("r", (Object)new Object[0], (long)4761026094717250809L, (long)l14);
            objectArray27[6] = l12;
            objectArray27[5] = d27;
            objectArray27[4] = n10;
            objectArray27[3] = d26;
            objectArray27[2] = d25;
            objectArray27[1] = d24;
            objectArray27[0] = d23;
            qj_.n(objectArray27);
            Object[] objectArray28 = new Object[1];
            objectArray28[0] = l10;
            Object[] objectArray29 = new Object[1];
            objectArray29[0] = l10;
            Object[] objectArray30 = new Object[2];
            objectArray30[1] = "Close";
            objectArray30[0] = l11;
            Object[] objectArray31 = new Object[1];
            objectArray31[0] = l10;
            Object[] objectArray32 = new Object[1];
            objectArray32[0] = l13;
            Object[] objectArray33 = new Object[5];
            objectArray33[4] = l;
            objectArray33[3] = StringDecryptor.a("r", (Object)new Object[0], (long)4899286209370339124L, (long)l14);
            objectArray33[2] = d9 + d10 * 0.5 - q6.a(objectArray31).h(objectArray32) * 0.5;
            objectArray33[1] = d22 + d11 * 0.5 - q6.a(objectArray29).f(objectArray30) * 0.5;
            objectArray33[0] = "Close";
            q6.a(objectArray28).j(objectArray33);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = l;
        long l11 = l10 ^ 0x4DE65F0EF8D8L;
        long l12 = l10 ^ 0x1191DA4FC6DL;
        long l13 = l10 ^ 0x48D98A9CC39BL;
        long l14 = l10 ^ 0x1B45869A56E0L;
        long l15 = l10 ^ 0x1D954D21775FL;
        long l16 = l10 ^ 0x706543820172L;
        long l17 = l16 >>> 16;
        int n = (int)(l16 << 48 >>> 48);
        long l18 = l10 ^ 0x35A1CA32E0EFL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l15;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = "Unselect";
        objectArray3[0] = l14;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l15;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = "Close";
        objectArray5[0] = l14;
        double d10 = Math.max(q6.a(objectArray2).f(objectArray3), q6.a(objectArray4).f(objectArray5)) + hS.a * 6.0;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l15;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l11;
        double d11 = q6.a(objectArray6).h(objectArray7) + hS.a * 6.0;
        double d12 = this.c + this.e - d11 - hS.a * 6.0;
        CallSite callSite = StringDecryptor.a("r", (long)3809233238129108138L, (long)l);
        double d13 = this.b + this.d * 0.25 - d10 * 0.5;
        Object[] objectArray8 = new Object[7];
        objectArray8[6] = d11;
        objectArray8[5] = d10;
        objectArray8[4] = l12;
        objectArray8[3] = d12;
        objectArray8[2] = d13;
        objectArray8[1] = d9;
        objectArray8[0] = d;
        boolean bl = iO.e(objectArray8);
        if (callSite == false) {
            block19: {
                try {
                    if (!bl) break block19;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray9 = new Object[1];
                objectArray9[0] = l13;
                boolean bl2 = this.r.b(objectArray9).isEmpty();
                if (bl2) break block19;
                iO.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
                Object[] objectArray10 = new Object[3];
                objectArray10[2] = "";
                objectArray10[1] = (int)((short)n);
                objectArray10[0] = l17;
                this.r.d(objectArray10);
                return;
            }
            Object[] objectArray11 = new Object[1];
            objectArray11[0] = l13;
            bl = this.r.b(objectArray11).isEmpty();
        }
        double d14 = bl ? this.b + this.d * 0.5 - d10 * 0.5 : this.b + this.d * 0.75 - d10 * 0.5;
        if (callSite != false) return;
        try {
            Object[] objectArray12 = new Object[7];
            objectArray12[6] = d11;
            objectArray12[5] = d10;
            objectArray12[4] = l12;
            objectArray12[3] = d12;
            objectArray12[2] = d14;
            objectArray12[1] = d9;
            objectArray12[0] = d;
            if (!iO.e(objectArray12)) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        iO.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
        Object[] objectArray13 = new Object[2];
        objectArray13[1] = l18;
        objectArray13[0] = null;
        wo.j.a(objectArray13);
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

