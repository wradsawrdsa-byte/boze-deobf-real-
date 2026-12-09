/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.oG;
import dev.boze.client.oH;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class oI {
    public oG a;
    public float b;
    public int c;
    public final Timer d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final oH j;
    private static final long k = 69054937975813L;
    private static final Map n = new HashMap(13);
    private static final long o;

    public oI(oH oH2, oG oG2) {
        oH oH3 = oH2;
        Objects.requireNonNull(oH3);
        this.j = oH3;
        this.b = 0.0f;
        this.c = -1;
        this.d = new Timer();
        this.e = 0;
        this.f = false;
        this.g = false;
        this.h = false;
        this.i = false;
        this.a = oG2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public int a(Object[] objectArray) {
        int n;
        float f;
        block12: {
            float f5;
            Object object;
            CallSite callSite;
            block10: {
                long l;
                long l10;
                block11: {
                    l10 = (Long)objectArray[0];
                    l = (l10 = k ^ l10) ^ 0x4E4DE59F29DEL;
                    callSite = StringDecryptor.a("r", (long)-6327650303529618615L, (long)l10);
                    object = this.b;
                    f5 = 1.0f;
                    if (callSite == null) break block10;
                    if (!(object >= f5)) break block11;
                    return 0;
                }
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = true;
                objectArray2[1] = this;
                objectArray2[0] = l;
                object = StringDecryptor.a("\u00fd", (Object)this.j, (Object)objectArray2, (long)-6295594435153686156L, (long)l10);
                f5 = this.b;
            }
            f = object - f5;
            float f10 = f - 0.0f;
            n = f10 == 0.0f ? (byte)0 : (f10 < 0.0f ? (byte)-1 : 1);
            if (callSite == null) return n;
            if (n > 0) break block12;
            return (int)o;
        }
        n = (int)Math.ceil((1.0f - this.b) / f);
        return n;
    }

    // removed duplicate method

    private void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = k ^ l) ^ 0x61F55F12A460L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oI.b>" + this.a.a.toShortString() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oI.b>";
        objectArray2[0] = l10;
        StringDecryptor.a("r", (Object)objectArray2, (long)3630339163682160405L, (long)l);
    }

    private void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = k ^ l) ^ 0x4FC8740C0B1FL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oI.c>" + this.a.a.toShortString();
        objectArray2[0] = l10;
        StringDecryptor.a("r", (Object)objectArray2, (long)-7125081634257760150L, (long)l);
    }

    private void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = k ^ l) ^ 0x6D278F2A03EDL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oI.d>" + this.a.a.toShortString();
        objectArray2[0] = l10;
        StringDecryptor.a("r", (Object)objectArray2, (long)-7643590504658102120L, (long)l);
    }

    private void e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = k ^ l) ^ 0x7649A7BB9E4BL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oI.e>" + this.a.a.toShortString() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oI.e>";
        objectArray2[0] = l10;
        StringDecryptor.a("r", (Object)objectArray2, (long)597458679135962430L, (long)l);
    }

    private void f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = k ^ l) ^ 0x43041C1622EEL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oI.f>" + this.a.a.toShortString();
        objectArray2[0] = l10;
        StringDecryptor.a("r", (Object)objectArray2, (long)-5408914629194532453L, (long)l);
    }

    private void g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = k ^ l) ^ 0x47C9700B5ABL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oI.g>" + this.a.a.toShortString() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oI.g>";
        objectArray2[0] = l10;
        StringDecryptor.a("r", (Object)objectArray2, (long)2570125703771369182L, (long)l);
    }

    private void h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = k ^ l) ^ 0x61D512BE246EL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oI.h>" + this.a.a.toShortString() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oI.h>";
        objectArray2[0] = l10;
        StringDecryptor.a("r", (Object)objectArray2, (long)-5589092359941243109L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = k ^ 0x5BF3AD3C73DDL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 5240488607783796665L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                o = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

