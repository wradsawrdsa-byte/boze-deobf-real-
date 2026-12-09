/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Boze;
import dev.boze.client.ChatUtility;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.eU;
import dev.boze.client.le_;
import dev.boze.client.rR;
import dev.boze.client.sQ;
import dev.boze.client.sV;
import dev.boze.client.sY;
import dev.boze.client.v6;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class sT {
    public static final sT a;
    private final List b = new ArrayList();
    private CompoundTag c;
    private CompoundTag d;
    private CompoundTag e;
    private CompoundTag f;
    private static final long g;
    private static final Map j;

    public boolean a(Object[] objectArray) {
        boolean bl;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                l = g ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)-8058796370500970882L, (long)l);
                bl = this.b.isEmpty();
                if (callSite != false) break block2;
                if (bl) break block3;
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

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
    public void b(Object[] objectArray) {
        Object v6 = null;
        Object v62 = null;
        long l;
        long l10;
        block6: {
            long l11 = (Long)objectArray[0];
            long l12 = l11 = g ^ l11;
            l10 = l12 ^ 0x6BBDC641EBD1L;
            long l13 = l12 ^ 0x3ACF486ED9L;
            l = l12 ^ 0x412533C22A09L;
            long l14 = l12 ^ 0x7A455C4188A1L;
            CallSite callSite = StringDecryptor.a("r", (long)4397281789583801169L, (long)l11);
            if (callSite != false) return;
            try {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l13;
                if (this.a(objectArray2)) break block6;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = new Object[0];
            objectArray3[2] = "Nothing is being previewed";
            objectArray3[1] = "Preview";
            objectArray3[0] = l14;
            ChatUtility.i(objectArray3);
            return;
        }
        ArrayList arrayList = new ArrayList(this.b);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l;
        this.f(objectArray4);
        this.g(new Object[0]);
        this.b.clear();
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            v6 v62 = (v6)iterator.next();
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = v62.bG();
            objectArray5[1] = l10;
            objectArray5[0] = v62.bF();
            eU.h(objectArray5);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        block5: {
            long l12 = (Long)objectArray[0];
            long l13 = l12 = g ^ l12;
            long l14 = l13 ^ 0x6E0EC5E9AF86L;
            l11 = l13 ^ 0x395686F630E0L;
            l10 = l13 ^ 0x2F113963EB56L;
            l = l13 ^ 0x72F87F0E1E0FL;
            long l15 = l13 ^ 0x147156E049FEL;
            CallSite callSite = StringDecryptor.a("r", (long)-263137006374192626L, (long)l12);
            if (callSite != false) return;
            try {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l14;
                if (this.a(objectArray2)) break block5;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = new Object[0];
            objectArray3[2] = "Nothing is being previewed";
            objectArray3[1] = "Preview";
            objectArray3[0] = l15;
            ChatUtility.i(objectArray3);
            return;
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l11;
        String string = String.join((CharSequence)", ", this.a(objectArray4));
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l10;
        this.f(objectArray5);
        this.g(new Object[0]);
        this.b.clear();
        Object[] objectArray6 = new Object[4];
        objectArray6[3] = new Object[]{string};
        objectArray6[2] = "Reverted (highlight)%s(default), nothing was saved";
        objectArray6[1] = "Preview";
        objectArray6[0] = l;
        ChatUtility.d(objectArray6);
    }

    public void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l10 = l = g ^ l;
        long l11 = l10 ^ 0x7B4CEEAB617BL;
        long l12 = l10 ^ 0x2C14ADB4FE1DL;
        long l13 = l10 ^ 0x3A53122125ABL;
        long l14 = l10 ^ 0x5ABF305D7E88L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        if (!this.a(objectArray2)) {
            return;
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l12;
        String string2 = String.join((CharSequence)", ", this.a(objectArray3));
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l13;
        this.f(objectArray4);
        this.g(new Object[0]);
        this.b.clear();
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = new Object[]{string2, string};
        objectArray5[2] = "Reverted preview (highlight)%s(default): %s";
        objectArray5[1] = "Preview";
        objectArray5[0] = l14;
        ChatUtility.g(objectArray5);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    private void e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = g ^ l;
        long l11 = l10 ^ 0x24B7D8F3342AL;
        long l12 = l10 ^ 0x42114846414CL;
        long l13 = l10 ^ 0x35623719389L;
        long l14 = l10 ^ 0x57B608EC4EC5L;
        CallSite callSite = StringDecryptor.a("r", (Object)new Object[0], (long)-3829095231436890182L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        this.c = StringDecryptor.a("\u00fd", (Object)callSite, (Object)objectArray2, (long)-3800499223649237656L, (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l14;
        this.d = StringDecryptor.a("\u00fd", (Object)callSite, (Object)objectArray3, (long)-3907770678357725846L, (long)l);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l13;
        this.e = StringDecryptor.a("\u00fd", (Object)callSite, (Object)objectArray4, (long)-3888917563684587833L, (long)l);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l12;
        this.f = StringDecryptor.a("\u00fd", (Object)callSite, (Object)objectArray5, (long)-3952717795953895377L, (long)l);
    }

    private void f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = g ^ l;
        if (this.c == null) {
            return;
        }
        CallSite callSite = StringDecryptor.a("r", (Object)new Object[0], (long)-2920576454917766626L, (long)l);
        StringDecryptor.a("\u00fd", (Object)callSite, (Object)this.c, (long)-2948209829498730439L, (long)l);
        StringDecryptor.a("\u00fd", (Object)callSite, (Object)this.d, (long)-3009404718743726897L, (long)l);
        StringDecryptor.a("\u00fd", (Object)callSite, (Object)this.e, (long)-3014916687488375293L, (long)l);
        StringDecryptor.a("\u00fd", (Object)callSite, (Object)this.f, (long)-3120623675675954733L, (long)l);
    }

    private void g(Object[] objectArray) {
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }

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
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        g = 51824437674998L;
        j = new HashMap(13);
        a = new sT();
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

