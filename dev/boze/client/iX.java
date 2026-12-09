/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.ChatUtility;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dv_;
import dev.boze.client.hS;
import dev.boze.client.i2;
import dev.boze.client.iB;
import dev.boze.client.iK;
import dev.boze.client.i__;
import dev.boze.client.q6;
import dev.boze.client.qc_;
import dev.boze.client.qj_;
import dev.boze.client.rM;
import dev.boze.client.tS;
import dev.boze.client.tT;
import dev.boze.client.tj_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

public class iX
extends iK {
    private final rM r;
    private final tT s;
    private final ArrayList t;
    private static final long u = 59617257297785L;
    private static final Map x = new HashMap(13);
    private static final long y;

    public iX(long l, rM rM2) {
        long l10 = (l = u ^ l) ^ 0xEC3B304D729L;
        super(l10, "Manage Macros", i__.AddClose, 0.15, 0.4);
        this.r = rM2;
        this.s = StringDecryptor.a("r", (Object)new Object[0], (long)-6588196696717142950L, (long)l);
        this.t = new ArrayList(this.s.a);
    }

    @Override
    public int a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.t.size();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void p(Object[] objectArray) {
        String string;
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        double d;
        double d9;
        long l16;
        double d10;
        double d11;
        int n;
        block9: {
            int n10;
            block8: {
                block7: {
                    GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
                    n = (Integer)objectArray[1];
                    d11 = (Double)objectArray[2];
                    d10 = (Double)objectArray[3];
                    l16 = (Long)objectArray[4];
                    d9 = (Double)objectArray[5];
                    d = (Double)objectArray[6];
                    long l17 = l16;
                    l15 = l17 ^ 0x465C03A5837DL;
                    long l18 = l17 ^ 0x7591F9F01034L;
                    l14 = l17 ^ 0x28D0D66FFF47L;
                    l13 = l17 ^ 0x59CD6645D7BDL;
                    l12 = l17 ^ 0x5B6E57618F9AL;
                    l11 = l17 ^ 0x162F118A0CFAL;
                    l10 = l17 ^ 0x5921D018F96BL;
                    l = l17 ^ 0x31546AAEA7B5L;
                    CallSite callSite = StringDecryptor.a("r", (long)5726351978575994639L, (long)l16);
                    n10 = ((tS)this.t.get((int)n)).b.c(new Object[0]);
                    if (callSite != false) break block8;
                    try {
                        if (n10 == 0) break block7;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = ((tS)this.t.get((int)n)).b.a(new Object[0]);
                    objectArray2[0] = l18;
                    string = tj_.a(objectArray2);
                    break block9;
                }
                n10 = ((tS)this.t.get((int)n)).b.a(new Object[0]);
            }
            string = tj_.b(new Object[]{n10});
        }
        String string2 = ((tS)this.t.get((int)n)).c ? "Active" : "Inactive";
        String string3 = ((tS)this.t.get((int)n)).a;
        String string4 = string;
        String string5 = "[" + string4 + "] " + string3 + " - " + string2;
        Object[] objectArray3 = new Object[8];
        objectArray3[7] = StringDecryptor.a("r", (Object)new Object[0], (long)5716134711965295032L, (long)l16);
        objectArray3[6] = l13;
        objectArray3[5] = StringDecryptor.a("r", (Object)new Object[0], (long)5582193954810802048L, (long)l16) != false ? hS.a * 2.0 : 0.0;
        objectArray3[4] = (int)y;
        objectArray3[3] = d;
        objectArray3[2] = d9;
        objectArray3[1] = d10;
        objectArray3[0] = d11;
        qj_.n(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l11;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l11;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l15;
        Object[] objectArray7 = new Object[5];
        objectArray7[4] = l10;
        objectArray7[3] = StringDecryptor.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l16);
        objectArray7[2] = d10 + d * 0.5 - q6.a(objectArray5).h(objectArray6) * 0.5;
        objectArray7[1] = d11 + hS.a * 6.0;
        objectArray7[0] = string5;
        q6.a(objectArray4).j(objectArray7);
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l;
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l14;
        Object[] objectArray10 = new Object[4];
        objectArray10[3] = StringDecryptor.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l16);
        objectArray10[2] = l12;
        objectArray10[1] = d10 + d * 0.5 - qc_.a(objectArray9) * 0.5;
        objectArray10[0] = d11 + d9 - dv_.DELETE.a(objectArray8) - hS.a * 6.0;
        dv_.DELETE.a(objectArray10);
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l;
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l;
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l14;
        Object[] objectArray14 = new Object[4];
        objectArray14[3] = StringDecryptor.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l16);
        objectArray14[2] = l12;
        objectArray14[1] = d10 + d * 0.5 - qc_.a(objectArray13) * 0.5;
        objectArray14[0] = d11 + d9 - dv_.DELETE.a(objectArray11) - dv_.EDIT.a(objectArray12) - hS.a * 12.0;
        dv_.EDIT.a(objectArray14);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] objectArray) {
        block16: {
            double d;
            double d9;
            long l;
            long l10;
            long l11;
            long l12;
            long l13;
            long l14;
            double d10;
            double d11;
            int n;
            block15: {
                n = (Integer)objectArray[0];
                long l15 = (Long)objectArray[1];
                ((Integer)objectArray[2]).intValue();
                double d12 = (Double)objectArray[3];
                double d13 = (Double)objectArray[4];
                double d14 = (Double)objectArray[5];
                double d15 = (Double)objectArray[6];
                d11 = (Double)objectArray[7];
                d10 = (Double)objectArray[8];
                long l16 = l15;
                l14 = l16 ^ 0x9CD98AD3005L;
                l13 = l16 ^ 0x69B1E500BE71L;
                l12 = l16 ^ 0x3C20A9544310L;
                l11 = l16 ^ 0x1E533E343B9FL;
                l10 = l16 ^ 0x25A415951BE2L;
                l = l16 ^ 0x2AEBE9A2271DL;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                double d16 = d12 + d14 - dv_.DELETE.a(objectArray2) - hS.a * 6.0;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l12;
                d9 = d13 + d15 * 0.5 - qc_.a(objectArray3) * 0.5;
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l10;
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l10;
                d = d12 + d14 - dv_.DELETE.a(objectArray4) - dv_.EDIT.a(objectArray5) - hS.a * 12.0;
                CallSite callSite = StringDecryptor.a("r", (long)-870454340253413077L, (long)l15);
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l10;
                Object[] objectArray7 = new Object[1];
                objectArray7[0] = l12;
                Object[] objectArray8 = new Object[7];
                objectArray8[6] = qc_.a(objectArray7);
                objectArray8[5] = dv_.DELETE.a(objectArray6);
                objectArray8[4] = l11;
                objectArray8[3] = d9;
                objectArray8[2] = d16;
                objectArray8[1] = d10;
                objectArray8[0] = d11;
                try {
                    if (!iX.e(objectArray8)) break block15;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.s.a.remove(this.t.get(n));
                this.t.remove(n);
                iX.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
                return true;
            }
            Object[] objectArray9 = new Object[1];
            objectArray9[0] = l10;
            Object[] objectArray10 = new Object[1];
            objectArray10[0] = l12;
            Object[] objectArray11 = new Object[7];
            objectArray11[6] = qc_.a(objectArray10);
            objectArray11[5] = dv_.EDIT.a(objectArray9);
            objectArray11[4] = l11;
            objectArray11[3] = d9;
            objectArray11[2] = d;
            objectArray11[1] = d10;
            objectArray11[0] = d11;
            if (iX.e(objectArray11)) {
                Object[] objectArray12 = new Object[2];
                objectArray12[1] = l;
                objectArray12[0] = new i2(l14, (tS)this.t.get(n), this.r);
                wo.j.a(objectArray12);
                iX.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
                return true;
            }
            try {
                if (iX.l.player == null) break block16;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            for (String string : ((tS)this.t.get((int)n)).d) {
                Object[] objectArray13 = new Object[2];
                objectArray13[1] = l13;
                objectArray13[0] = string;
                ChatUtility.b(objectArray13);
            }
            iX.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
        }
        return true;
    }

    @Override
    public void r(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x6EBD1E873275L;
        long l12 = l10 ^ 0x4CB062D9EB4FL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l12;
        objectArray2[0] = new iB(l11, this.r);
        wo.j.a(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = u ^ 0x1B229FD27307L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -3659623028426163673L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                y = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

