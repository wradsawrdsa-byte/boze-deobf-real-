/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.dt_;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class dx_
extends Enum {
    public static final dx_ Lines;
    public static final dx_ Triangles;
    public static final dx_ Full;
    public final dt_[] drawModes;
    private static final /* synthetic */ dx_[] a;
    private static final long b;

    public static dx_[] values() {
        return (dx_[])a.clone();
    }

    public static dx_ valueOf(String string) {
        return Enum.valueOf(dx_.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private dx_() {
        Object var3_2 = null;
        // pseudo: void var3_2;
        // pseudo: void var2_-1;
        // pseudo: void var1_-1;
        this.drawModes = var3_2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)5548548763887120945L, (long)l);
        dx_ dx_2 = this;
        dx_ dx_3 = Lines;
        if (callSite == null) {
            try {
                if (dx_2 == dx_3) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            dx_2 = this;
            dx_3 = Full;
        }
        if (dx_2 == dx_3) return true;
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-5496250580865954680L, (long)l);
        dx_ dx_2 = this;
        dx_ dx_3 = Triangles;
        if (callSite == null) {
            try {
                if (dx_2 == dx_3) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            dx_2 = this;
            dx_3 = Full;
        }
        if (dx_2 == dx_3) return true;
        return false;
    }

    // removed duplicate method

    static {
        b = 120396756930921L;
        Lines = new dx_("Lines", 0, new dt_[]{dt_.Lines});
        Triangles = new dx_("Triangles", 1, new dt_[]{dt_.Triangles});
        Full = new dx_("Full", 2, new dt_[]{dt_.Triangles, dt_.Lines});
        a = dx_.a(new Object[0]);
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

