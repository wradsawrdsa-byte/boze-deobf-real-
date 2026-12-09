/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.qk_;
import dev.boze.client.qq_;
import dev.boze.client.qt_;
import dev.boze.client.t2;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class qr_
extends qq_ {
    private static final qt_ c;
    public final ArrayList d;
    public boolean e;
    public boolean f;
    public float g;
    private static final long h;

    public qr_() {
        this.d = new ArrayList();
        this.e = false;
        this.f = false;
        this.g = 0.2f;
    }

    public qr_(CompoundTag compoundTag, long l, int n) {
        long l10 = (l << 32 | (long)n << 32 >>> 32) ^ h;
        long l11 = l10 ^ 0x32CF8ACA543AL;
        this.d = new ArrayList();
        this.e = false;
        this.f = false;
        this.g = 0.2f;
        Object[] objectArray = new Object[2];
        objectArray[1] = compoundTag;
        objectArray[0] = l11;
        this.a(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public qt_ b(Object[] objectArray) {
        qt_[] qt_Array;
        long l;
        float f;
        block22: {
            int n;
            int n10;
            int n11;
            block23: {
                block21: {
                    f = ((Float)objectArray[0]).floatValue();
                    long l10 = (Long)objectArray[1];
                    l = (l10 = h ^ l10) ^ 0x7005C7968DCEL;
                    n11 = this.d.size();
                    CallSite callSite = StringDecryptor.a("r", (long)3275984842995028568L, (long)l10);
                    try {
                        if (n11 == 0) {
                            return c;
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    try {
                        if (!this.f) break block21;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    n10 = n11 - 1;
                    break block23;
                }
                n10 = 0;
            }
            qt_Array = new qt_[n11 + n10];
            for (n = 0; n < n11; ++n) {
                qt_Array[n] = (qt_)this.d.get(n);
            }
            try {
                if (!this.f) break block22;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            int n12 = n11 - 2;
            while (n < qt_Array.length) {
                qt_Array[n] = (qt_)this.d.get(n12--);
                ++n;
            }
        }
        float f5 = f * (float)(qt_Array.length - 1);
        int n = (int)Math.floor(f5);
        int n13 = (int)Math.ceil(f5);
        n = Math.min(n, qt_Array.length - 1);
        n13 = Math.min(n13, qt_Array.length - 1);
        float f10 = f5 - (float)n;
        if (this.e) {
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = (double)f10;
            objectArray2[2] = qt_Array[n13];
            objectArray2[1] = qt_Array[n];
            objectArray2[0] = l;
            return t2.b(objectArray2);
        }
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = (double)f10;
        objectArray3[1] = qt_Array[n13];
        objectArray3[0] = qt_Array[n];
        return t2.a(objectArray3);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public qt_ a(Object[] objectArray) {
        qt_[] qt_Array;
        float f;
        long l;
        block27: {
            block25: {
                int n;
                int n10;
                int n11;
                block26: {
                    block24: {
                        long l10 = (Long)objectArray[0];
                        l = l10 ^ 0x68A00A761A8DL;
                        long l11 = System.currentTimeMillis();
                        float f5 = (float)(l11 - qk_.e) / 1000.0f;
                        CallSite callSite = StringDecryptor.a("r", (long)-5028908357123521253L, (long)l10);
                        f = f5 * this.g % 1.0f;
                        if (f < 0.0f) {
                            f += 1.0f;
                        }
                        n11 = this.d.size();
                        try {
                            if (n11 == 0) {
                                return c;
                            }
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        try {
                            if (!this.f) break block24;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        n10 = n11 - 1;
                        break block26;
                    }
                    n10 = 1;
                }
                qt_Array = new qt_[n11 + n10];
                for (n = 0; n < n11; ++n) {
                    qt_Array[n] = (qt_)this.d.get(n);
                }
                try {
                    if (!this.f) break block25;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                int n12 = n11 - 2;
                while (n < qt_Array.length) {
                    qt_Array[n] = (qt_)this.d.get(n12--);
                    ++n;
                }
                break block27;
            }
            qt_Array[n11] = (qt_)this.d.get(0);
        }
        float f10 = f * (float)(qt_Array.length - 1);
        int n = (int)Math.floor(f10);
        int n13 = (int)Math.ceil(f10);
        n = Math.min(n, qt_Array.length - 1);
        n13 = Math.min(n13, qt_Array.length - 1);
        float f11 = f10 - (float)n;
        if (this.e) {
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = (double)f11;
            objectArray2[2] = qt_Array[n13];
            objectArray2[1] = qt_Array[n];
            objectArray2[0] = l;
            return t2.b(objectArray2);
        }
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = (double)f11;
        objectArray3[1] = qt_Array[n13];
        objectArray3[0] = qt_Array[n];
        return t2.a(objectArray3);
    }

    public String toString() {
        long l = h ^ 0x47245F371F46L;
        long l10 = l ^ 0x33F23515D64CL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        float f = this.g;
        boolean bl = this.f;
        boolean bl2 = this.e;
        String string = this.a(objectArray);
        return "ChangingColor{colors=Colors{" + string + ", hsb=" + bl2 + "}, mirror=" + bl + ", speed=" + f + "}";
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean equals(Object object) {
        boolean bl;
        int n;
        boolean bl2;
        boolean bl3;
        boolean bl4;
        block30: {
            block29: {
                qr_ qr_2;
                long l = h ^ 0x3F7E0D10D142L;
                String string = qq_.b();
                try {
                    qr_2 = this;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        throw new RuntimeException(matchException2);
                    }
                }
                {
                    if (qr_2 != object) break block29;
                    return true;
                }
            }
            try {
                if (object == null) return false;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException3) {
                    try {
                        throw new RuntimeException(matchException3);
                    }
                    catch (MatchException matchException4) {
                        throw new RuntimeException(matchException4);
                    }
                }
            }
            {
                if (this.getClass() == object.getClass()) break block30;
                return false;
            }
        }
        qr_ qr_3 = (qr_)object;
        try {
            bl4 = this.e;
            bl3 = qr_3.e;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException5) {
                try {
                    throw new RuntimeException(matchException5);
                }
                catch (MatchException matchException6) {
                    throw new RuntimeException(matchException6);
                }
            }
        }
        {
            if (bl4 != bl3) return false;
            bl2 = this.f;
        }
        try {
            if (bl2 != qr_3.f) return false;
            n = Float.compare(this.g, qr_3.g);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            try {
                if (n != 0) return false;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            bl = Objects.equals(this.d, qr_3.d);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (!bl) return false;
            return true;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    public int hashCode() {
        return Objects.hash(this.d, this.e, this.f, Float.valueOf(this.g));
    }

    @Override
    public CompoundTag e(Object[] objectArray) {
        CompoundTag compoundTag;
        block4: {
            long l = (Long)objectArray[0];
            long l10 = l ^ 0L;
            compoundTag = new CompoundTag();
            CallSite callSite = StringDecryptor.a("r", (long)4447204535731110553L, (long)l);
            compoundTag.putInt("type", 1);
            ListTag listTag = new ListTag();
            for (qt_ qt_2 : this.d) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                listTag.add(qt_2.e(objectArray2));
                if (callSite != null) {
                    continue;
                }
                break block4;
            }
            compoundTag.put("colors", listTag);
            compoundTag.putBoolean("hsb", this.e);
            compoundTag.putBoolean("mirror", this.f);
            compoundTag.putFloat("speed", this.g);
        }
        return compoundTag;
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    @Override
    public Object a(CompoundTag compoundTag) {
        long l = h ^ 0x37BECCE33153L;
        long l10 = l ^ 0x8D2950B7481L;
        Object[] objectArray = new Object[2];
        objectArray[1] = compoundTag;
        objectArray[0] = l10;
        return this.a(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        h = 125061248251498L;
        long l = h ^ 0x1D4F70C9EF17L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n = 0;
        String string = "f\u00a6\u0094\u00c5\u001d\u00e2\u00e82\u00cb |\u0096\u00b3C\u00c41";
        int n10 = "f\u00a6\u0094\u00c5\u001d\u00e2\u00e82\u00cb |\u0096\u00b3C\u00c41".length();
        int n11 = 0;
        do {
            byte[] byArray3 = string.substring(n11, n11 += 8).getBytes("ISO-8859-1");
            int n12 = n++;
            long l10 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
            lArray[n12] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n11 < n10);
        c = new qt_((int)lArray[1], (int)lArray[0], (int)lArray[0]);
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

