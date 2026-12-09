/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.qq_;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class qt_
extends qq_ {
    public static final qt_ c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    private static final long i;
    private static final Map l;

    public qt_(int n, int n10, int n11) {
        this.g = false;
        this.d = n;
        this.e = n10;
        this.f = n11;
    }

    public qt_(long l, int n) {
        long l10 = l = i ^ l;
        long l11 = l10 ^ 0xDC100750E21L;
        long l12 = l10 ^ 0x40B3CE1ABA4EL;
        long l13 = l10 ^ 0x5F0FB25F7593L;
        this.g = false;
        Object[] objectArray = new Object[2];
        objectArray[1] = n;
        objectArray[0] = l12;
        this.d = qt_.b(objectArray);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l13;
        objectArray2[0] = n;
        this.e = qt_.c(objectArray2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l11;
        objectArray3[0] = n;
        this.f = qt_.d(objectArray3);
    }

    public static int b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        int n = (Integer)objectArray[1];
        return n >> 16 & 0xFF;
    }

    public static int c(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return n >> 8 & 0xFF;
    }

    public static int d(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return n & 0xFF;
    }

    public static int e(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n10 = (Integer)objectArray[1];
        int n11 = (Integer)objectArray[2];
        int n12 = (Integer)objectArray[3];
        ((Long)objectArray[4]).longValue();
        return (n << 16) + (n10 << 8) + n11 + (n12 << 24);
    }

    public qt_(CompoundTag compoundTag, short s, short s10, int n) {
        long l = ((long)s << 48 | (long)s10 << 48 >>> 16 | (long)n << 32 >>> 32) ^ i;
        long l10 = l ^ 0x3441A490269AL;
        this.g = false;
        Object[] objectArray = new Object[2];
        objectArray[1] = compoundTag;
        objectArray[0] = l10;
        this.b(objectArray);
    }

    public float a(Object[] objectArray) {
        return (float)this.d / 255.0f;
    }

    // removed duplicate method

    // removed duplicate method

    public int f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        long l10 = (l = i ^ l) ^ 0xCD05B874886L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = (int)(f * 255.0f);
        return this.g(objectArray2);
    }

    public int g(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = i ^ l) ^ 0x1F44713D8C41L;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = l10;
        objectArray2[3] = n;
        objectArray2[2] = this.f;
        objectArray2[1] = this.e;
        objectArray2[0] = this.d;
        return qt_.e(objectArray2);
    }

    @Override
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean equals(Object object) {
        int n;
        int n10;
        int n11;
        block26: {
            block25: {
                qt_ qt_2;
                long l = i ^ 0x6A9AE237BE7BL;
                String string = qq_.b();
                try {
                    qt_2 = this;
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
                    if (qt_2 != object) break block25;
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
                if (this.getClass() == object.getClass()) break block26;
                return false;
            }
        }
        qt_ qt_3 = (qt_)object;
        try {
            n11 = this.d;
            n10 = qt_3.d;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException5) {
                throw new RuntimeException(matchException5);
            }
        }
        {
            if (n11 != n10) return false;
        }
        try {
            try {
                if (this.e != qt_3.e) return false;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException6) {
                throw new RuntimeException(matchException6);
            }
        }
        {
            n = this.f;
        }
        if (n != qt_3.f) return false;
        return true;
    }

    public String toString() {
        int n = this.f;
        int n10 = this.e;
        int n11 = this.d;
        return "StaticColor{red=" + n11 + ", green=" + n10 + ", blue=" + n + "}";
    }

    public int hashCode() {
        return Objects.hash(this.d, this.e, this.f);
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    @Override
    public Object a(CompoundTag compoundTag) {
        long l = i ^ 0x58F8B52F04A5L;
        long l10 = l ^ 0x28B3FC584D9DL;
        Object[] objectArray = new Object[2];
        objectArray[1] = compoundTag;
        objectArray[0] = l10;
        return this.b(objectArray);
    }

    static {
        i = 34052355310492L;
        l = new HashMap(13);
        c = new qt_(0, 0, 0);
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

