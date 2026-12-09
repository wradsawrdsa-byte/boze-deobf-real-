/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.JsonObject;
import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import dev.boze.client.j8;
import dev.boze.client.ka_;
import dev.boze.client.va_;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class vb_
implements j8,
ka_ {
    public String a;
    public int b;
    public int c;
    public int d;
    public String e;
    public String f;
    private static final long g = 18790847915026L;
    private static final Map j = new HashMap(13);
    private static final long k;

    public vb_() {
    }

    public vb_(String string, int n, int n10, int n11, String string2, String string3) {
        this.a = string;
        this.b = n;
        this.c = n10;
        this.d = n11;
        this.e = string2;
        this.f = string3;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean equals(Object object) {
        boolean bl;
        Module[] moduleArray;
        block47: {
            vb_ vb_2;
            block46: {
                int n;
                int n10;
                block45: {
                    block44: {
                        Object object2;
                        block42: {
                            block43: {
                                Object object3;
                                block40: {
                                    block41: {
                                        long l = g ^ 0x29DA91B9FD67L;
                                        moduleArray = va_.b();
                                        try {
                                            object3 = this;
                                            if (moduleArray == null) break block40;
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
                                            if (object3 != object) break block41;
                                            return true;
                                        }
                                    }
                                    object3 = object;
                                }
                                try {
                                    if (object3 == null) return false;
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
                                    object2 = this.getClass();
                                    if (moduleArray == null) break block42;
                                    if (object2 == object.getClass()) break block43;
                                    return false;
                                }
                            }
                            object2 = object;
                        }
                        vb_2 = (vb_)object2;
                        try {
                            n10 = this.b;
                            n = vb_2.b;
                            if (moduleArray == null) break block44;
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
                            if (n10 != n) return false;
                        }
                        n10 = this.c;
                        n = vb_2.c;
                    }
                    try {
                        if (moduleArray == null) break block45;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException6) {
                            try {
                                throw new RuntimeException(matchException6);
                            }
                            catch (MatchException matchException7) {
                                throw new RuntimeException(matchException7);
                            }
                        }
                    }
                    {
                        if (n10 != n) return false;
                        n10 = this.d;
                    }
                    n = vb_2.d;
                }
                try {
                    if (n10 != n) return false;
                    bl = Objects.equals(this.a, vb_2.a);
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    if (moduleArray == null) break block46;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException8) {
                        throw new RuntimeException(matchException8);
                    }
                }
                {
                    if (!bl) return false;
                }
                bl = Objects.equals(this.e, vb_2.e);
            }
            try {
                if (moduleArray == null) break block47;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException9) {
                    throw new RuntimeException(matchException9);
                }
            }
            {
                if (!bl) return false;
            }
            bl = Objects.equals(this.f, vb_2.f);
        }
        try {
            if (moduleArray == null) return bl;
            if (!bl) return false;
            return true;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    public int hashCode() {
        Object[] objectArray = new Object[(int)k];
        objectArray[0] = this.a;
        objectArray[1] = this.b;
        objectArray[2] = this.c;
        objectArray[3] = this.d;
        objectArray[4] = this.e;
        objectArray[5] = this.f;
        return Objects.hash(objectArray);
    }

    @Override
    public JsonObject b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("name", this.a);
        jsonObject.addProperty("x", this.b);
        jsonObject.addProperty("y", this.c);
        jsonObject.addProperty("z", this.d);
        jsonObject.addProperty("dimension", this.e);
        jsonObject.addProperty("ip", this.f);
        return jsonObject;
    }

    public vb_ a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        JsonObject jsonObject = (JsonObject)objectArray[1];
        this.a = jsonObject.get("name").getAsString();
        this.b = jsonObject.get("x").getAsInt();
        this.c = jsonObject.get("y").getAsInt();
        this.d = jsonObject.get("z").getAsInt();
        this.e = jsonObject.get("dimension").getAsString();
        this.f = jsonObject.get("ip").getAsString();
        return this;
    }

    @Override
    public CompoundTag e(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    @Override
    public Object a(CompoundTag compoundTag) {
        long l = g ^ 0x5717CE75632BL;
        long l10 = l ^ 0x4B6C0281F035L;
        Object[] objectArray = new Object[2];
        objectArray[1] = compoundTag;
        objectArray[0] = l10;
        return this.b(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = g ^ 0xC3BA446A77EL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -1921106294809294598L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                k = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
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

