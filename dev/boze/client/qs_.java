/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.render.ClientColorBinding;
import dev.boze.client.StringDecryptor;
import dev.boze.client.qq_;
import dev.boze.client.qt_;
import dev.boze.client.qu_;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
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
public class qs_
extends qq_ {
    public static final HashMap c;
    private final qu_ d;
    public final ArrayList e;
    public final String f;
    public boolean g;
    public boolean h;
    public float i;
    public float j;
    public float k;
    public float l;
    private static final long n;
    private static final Map q;
    private static final long r;

    public qs_(String string) {
        this.e = new ArrayList();
        this.k = 1.0f;
        this.d = new qu_(this);
        this.f = string;
    }

    public qs_(long l, String string, CompoundTag compoundTag) {
        long l10 = (l = n ^ l) ^ 0x44DE77E82D58L;
        this.e = new ArrayList();
        this.k = 1.0f;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = compoundTag;
        this.a(objectArray);
        this.d = new qu_(this);
        this.f = string;
    }

    @Override
    public void a(Object[] objectArray) {
        ClientColorBinding clientColorBinding = (ClientColorBinding)objectArray[0];
        c.put(this.f, this);
        super.a(new Object[]{clientColorBinding});
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        ClientColorBinding clientColorBinding = (ClientColorBinding)objectArray[1];
        long l10 = l;
        long l11 = l10 ^ 0L;
        long l12 = l10 ^ 0x62A19EDAA0E5L;
        CallSite callSite = StringDecryptor.a("r", (long)4480798460755525888L, (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = clientColorBinding;
        objectArray2[0] = l11;
        super.b(objectArray2);
        CallSite callSite2 = callSite;
        qs_ qs_2 = this;
        if (callSite2 == null) return;
        try {
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l12;
            if (super.a(objectArray3)) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        qs_2 = c.remove(this.f);
    }

    @Override
    // removed duplicate method

    public String toString() {
        long l = n ^ 0x428260BE71F5L;
        long l10 = l ^ 0x46E89A9CDAD9L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        float f = this.l;
        float f5 = this.k;
        float f10 = this.j;
        float f11 = this.i;
        boolean bl = this.h;
        boolean bl2 = this.g;
        String string = this.a(objectArray);
        return "GradientColor{colors=Colors{" + string + ", hsb=" + bl2 + ", mirror=" + bl + ", angle=" + f11 + ", spin=" + f10 + ", scale=" + f5 + ", motion=" + f + "}";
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
        int n10;
        qs_ qs_2;
        block50: {
            boolean bl2;
            block49: {
                qs_ qs_3;
                block48: {
                    block47: {
                        qs_ qs_4;
                        long l = qs_.n ^ 0x2ADC98998D91L;
                        String string = qq_.b();
                        try {
                            qs_4 = this;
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
                            if (qs_4 != object) break block47;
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
                        if (this.getClass() == object.getClass()) break block48;
                        return false;
                    }
                }
                qs_2 = (qs_)object;
                try {
                    qs_3 = this;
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
                    if (qs_3 != qs_2) break block49;
                    return true;
                }
            }
            try {
                bl2 = this.g;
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
                if (bl2 != qs_2.g) return false;
            }
            try {
                try {
                    float f = this.i - qs_2.i;
                    if ((f == 0.0f ? 0 : (f > 0.0f ? 1 : -1)) == false) break block50;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException7) {
                    try {
                        throw new RuntimeException(matchException7);
                    }
                    catch (MatchException matchException8) {
                        throw new RuntimeException(matchException8);
                    }
                }
            }
            {
                float f = this.j - qs_2.j;
                if ((f == 0.0f ? 0 : (f > 0.0f ? 1 : -1)) != false) return false;
            }
        }
        try {
            try {
                if (this.h != qs_2.h) return false;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            n10 = Float.compare(this.k, qs_2.k);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            try {
                if (n10 != 0) return false;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            n = Float.compare(this.l, qs_2.l);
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
            bl = Objects.equals(this.e, qs_2.e);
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
        Object[] objectArray = new Object[(int)r];
        objectArray[0] = this.e;
        objectArray[1] = this.g;
        objectArray[2] = Float.valueOf(this.i);
        objectArray[3] = this.h;
        objectArray[4] = Float.valueOf(this.k);
        objectArray[5] = Float.valueOf(this.l);
        return Objects.hash(objectArray);
    }

    @Override
    public CompoundTag e(Object[] objectArray) {
        CompoundTag compoundTag;
        long l;
        block7: {
            l = (Long)objectArray[0];
            long l10 = l ^ 0L;
            compoundTag = new CompoundTag();
            CallSite callSite = StringDecryptor.a("r", (long)4447204535731110553L, (long)l);
            compoundTag.putInt("type", 2);
            CallSite callSite2 = callSite;
            ListTag listTag = new ListTag();
            for (qt_ qt_2 : this.e) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                listTag.add(qt_2.e(objectArray2));
                if (callSite2 != null) {
                    continue;
                }
                break block7;
            }
            compoundTag.put("colors", listTag);
            compoundTag.putBoolean("hsb", this.g);
            compoundTag.putBoolean("mirror", this.h);
            compoundTag.putFloat("angle", this.i);
            compoundTag.putFloat("spin", this.j);
            compoundTag.putFloat("scale", this.k);
            compoundTag.putFloat("motion", this.l);
        }
        CompoundTag compoundTag2 = compoundTag;
        if (StringDecryptor.a("r", (long)4587599404936061986L, (long)l) != false) {
            StringDecryptor.a("r", "lYr4Zb", (long)4591938949542427919L, (long)l);
        }
        return compoundTag2;
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    @Override
    public Object a(CompoundTag compoundTag) {
        long l = n ^ 0xA615781DA6DL;
        long l10 = l ^ 0x10A22D056F68L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = compoundTag;
        return this.a(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        n = 83981846715732L;
        q = new HashMap(13);
        long l = n ^ 0x10933BE2F65CL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -4567843658844895724L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                r = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                c = new HashMap();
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

