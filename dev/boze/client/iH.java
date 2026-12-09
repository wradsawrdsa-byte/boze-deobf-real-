/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.ChatUtility;
import dev.boze.client.FloatOption;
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
public class iH
extends iw_ {
    private static final String[] g;
    private final FloatOption h;
    private String i;
    private static final long j;
    private static final Map n;

    public iH(long l, FloatOption floatOption) {
        long l10 = (l = j ^ l) ^ 0x736FC042F624L;
        super(l10, floatOption.a, 0.16, 0.1);
        this.h = floatOption;
        Object[] objectArray = new Object[1];
        objectArray[0] = (double)floatOption.a(new Object[0]).floatValue();
        this.i = ji_.a(objectArray);
    }

    private double a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x6C4C3094DAF7L;
        long l12 = l10 ^ 0x3C3F22BB5570L;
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
            long l11 = l10 ^ 0x5CAF52FDC9ABL;
            long l12 = l10 ^ 0x5A7F9946E814L;
            double d9 = 0.0;
            String[] stringArray = g;
            int n = stringArray.length;
            CallSite callSite = StringDecryptor.a("r", (long)-6101569614556640878L, (long)l);
            for (int i = 0; i < n; ++i) {
                String string = stringArray[i];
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
        long l10 = (l = j ^ l) ^ 0xB5EFCC8536L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return this.b + this.d * 0.5 - this.b(objectArray2) * 0.5;
    }

    private double d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x6CF6B75F5A70L;
        long l12 = l10 ^ 0x62AC14E6B405L;
        long l13 = l10 ^ 0x3C85A570D5F7L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l13;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        double d = q6.a(objectArray2).h(objectArray3);
        double d9 = d + hS.a * 6.0;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l12;
        return d + hS.a * 5.0 + d9 + hS.a * 5.0 + this.a(objectArray4);
    }

    private double e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = j ^ l) ^ 0x6C57E598F5C7L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return this.c + (this.e - this.d(objectArray2)) * 0.5;
    }

    private double f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x46E5A542401FL;
        long l12 = l10 ^ 0x4644F785EFA8L;
        long l13 = l10 ^ 0x1696B76DCF98L;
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
        block13: {
            float f;
            long l11 = (Long)objectArray[0];
            long l12 = l11 = j ^ l11;
            l10 = l12 ^ 0x127C23EAD75AL;
            long l13 = l12 ^ 0x5AFEFB15494FL;
            l = l12 ^ 0x5D4F88B28F9EL;
            CallSite callSite = StringDecryptor.a("r", (long)6605784070277008347L, (long)l11);
            if (this.i.isEmpty()) {
                return;
            }
            try {
                f = Float.parseFloat(this.i);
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
                if (f < this.h.p) break block13;
            }
            catch (Exception exception) {
                throw exception;
            }
            catch (Exception exception) {
                throw exception;
            }
            if (!(f > this.h.q)) {
                this.h();
                return;
            }
        }
        String[] stringArray = new String[3];
        stringArray[0] = "Value is outside the safe range.";
        stringArray[1] = "This may cause instability or crashes.";
        stringArray[2] = "Allowed: " + this.h.p + " - " + this.h.q;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = new iE("Warning", l10, stringArray, this::h);
        wo.j.a(objectArray3);
    }

    private void h() {
        long l;
        long l10 = l = j ^ 0x3E975C2B9523L;
        long l11 = l10 ^ 0x29C37111B666L;
        long l12 = l10 ^ 0x2E7202B670B7L;
        try {
            this.h.c(new Object[]{Float.valueOf(Float.parseFloat(this.i))});
            iH.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
        }
        catch (Exception exception) {
            Object[] objectArray = new Object[3];
            objectArray[2] = new Object[0];
            objectArray[1] = l11;
            objectArray[0] = "Error setting value";
            ChatUtility.h(objectArray);
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l12;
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
        long l = j ^ 0x5E2950845355L;
        long l10 = l ^ 0x6675016F9AD2L;
        Object[] objectArray = new Object[2];
        objectArray[1] = (int)((char)n);
        objectArray[0] = l10;
        this.d(objectArray);
    }

    static {
        j = 107849098015874L;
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

