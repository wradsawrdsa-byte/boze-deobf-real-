/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.ChatUtility;
import dev.boze.client.DoubleOption;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dI;
import dev.boze.client.hS;
import dev.boze.client.iE;
import dev.boze.client.iw_;
import dev.boze.client.ji_;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.qt_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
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
public class iG
extends iw_ {
    private static final String[] g;
    private final DoubleOption h;
    private String i;
    private static final long j;
    private static final Map n;

    public iG(long l, DoubleOption doubleOption) {
        long l10 = (l = j ^ l) ^ 0x329E2D35E2E8L;
        super(l10, doubleOption.a, 0.16, 0.1);
        this.h = doubleOption;
        Object[] objectArray = new Object[1];
        objectArray[0] = (double)doubleOption.a(new Object[0]);
        this.i = ji_.a(objectArray);
    }

    private double a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x790EFA40FCBCL;
        long l12 = l10 ^ 0x297DE86F733BL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        return q6.a(objectArray2).h(objectArray3) + hS.a * 6.0;
    }

    private double b(Object[] objectArray) {
        double d;
        block2: {
            long l = (Long)objectArray[0];
            long l10 = l = j ^ l;
            long l11 = l10 ^ 0x1E1ACB662932L;
            long l12 = l10 ^ 0x18CA00DD088DL;
            double d9 = 0.0;
            CallSite callSite = StringDecryptor.a("r", (long)5461631006984579339L, (long)l);
            for (String string : g) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l12;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = string;
                objectArray3[0] = l11;
                d = d9 + (q6.a(objectArray2).f(objectArray3) + hS.a * 6.0);
                if (callSite != false) {
                    d9 = d;
                    continue;
                }
                break block2;
            }
            d = d9 + hS.a * 4.0 * (double)(g.length - 1);
        }
        return d;
    }

    private double c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = j ^ l) ^ 0x52AEA879F6CFL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return this.b + this.d * 0.5 - this.b(objectArray2) * 0.5;
    }

    private double d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x73234E8F09D9L;
        long l12 = l10 ^ 0x23505CA0865EL;
        long l13 = l10 ^ 0x20FF3CE6956BL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        double d = q6.a(objectArray2).h(objectArray3);
        double d9 = d + hS.a * 6.0;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l13;
        return d + hS.a * 5.0 + d9 + hS.a * 5.0 + this.a(objectArray4);
    }

    private double e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = j ^ l) ^ 0x7B3BD32DEA99L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return this.c + (this.e - this.d(objectArray2)) * 0.5;
    }

    private double f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x3F727A814770L;
        long l12 = l10 ^ 0x376AE723A430L;
        long l13 = l10 ^ 0x6F0168AEC8F7L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l13;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        double d = q6.a(objectArray2).h(objectArray3);
        double d9 = d + hS.a * 6.0;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l12;
        return this.e(objectArray4) + d + hS.a * 5.0 + d9 + hS.a * 5.0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void g(Object[] objectArray) {
        long l;
        long l10;
        block11: {
            double d;
            long l11 = (Long)objectArray[0];
            long l12 = l11 = j ^ l11;
            l10 = l12 ^ 0x21B9D1355B56L;
            long l13 = l12 ^ 0x693B09CAC543L;
            l = l12 ^ 0x6E8A7A6D0392L;
            CallSite callSite = StringDecryptor.a("r", (long)-2909248010794563625L, (long)l11);
            if (this.i.isEmpty()) {
                return;
            }
            try {
                d = Double.parseDouble(this.i);
            }
            catch (Exception exception) {
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = new Object[0];
                objectArray2[1] = l13;
                objectArray2[0] = "Error setting value";
                ChatUtility.h(objectArray2);
                return;
            }
            try {
                if (d < this.h.p) break block11;
            }
            catch (Exception exception) {
                throw exception;
            }
            catch (Exception exception) {
                throw exception;
            }
            if (!(d > this.h.q)) {
                this.h();
                return;
            }
        }
        String[] stringArray = new String[3];
        stringArray[0] = "Value is outside the safe range.";
        stringArray[1] = "This may cause instability or crashes.";
        double d = this.h.q;
        double d9 = this.h.p;
        stringArray[2] = "Allowed: " + d9 + " - " + d;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = new iE("Warning", l10, stringArray, this::h);
        wo.j.a(objectArray3);
    }

    private void h() {
        long l;
        long l10 = l = j ^ 0x6F88D25305C6L;
        long l11 = l10 ^ 0x3018E46D720FL;
        long l12 = l10 ^ 0x685AE70C8ED6L;
        long l13 = l10 ^ 0x37A997CAB4DEL;
        try {
            Object[] objectArray = new Object[2];
            objectArray[1] = l12;
            objectArray[0] = Double.parseDouble(this.i);
            this.h.c(objectArray);
            iG.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
        }
        catch (Exception exception) {
            Object[] objectArray = new Object[3];
            objectArray[2] = new Object[0];
            objectArray[1] = l11;
            objectArray[0] = "Error setting value";
            ChatUtility.h(objectArray);
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l13;
        objectArray[0] = null;
        wo.j.a(objectArray);
    }

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    // removed duplicate method

    private /* synthetic */ void lambda$keyPressed$0(int n) {
        long l = j ^ 0x41BFE8096CEDL;
        long l10 = l ^ 0x3127A2E6F1E6L;
        Object[] objectArray = new Object[2];
        objectArray[1] = (int)((char)n);
        objectArray[0] = l10;
        this.d(objectArray);
    }

    static {
        j = 47083715911694L;
        n = new HashMap(13);
        g = new String[]{"Cancel", "Reset", "Set"};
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

