/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class rV
extends Option {
    private ArrayList n;
    private boolean o = true;
    private static final long p = 99700924667681L;
    private static final Map s = new HashMap(13);
    private static final long t;

    public rV(String string, ArrayList arrayList, String string2, BooleanSupplier booleanSupplier) {
        super(string, string2, booleanSupplier);
        this.n = arrayList;
    }

    @Override
    public ArrayList a(Object[] objectArray) {
        return this.n;
    }

    public boolean i(Object[] objectArray) {
        return this.o;
    }

    public void h(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        this.o = bl;
    }

    @Override
    public ArrayList b(Object[] objectArray) {
        this.n.clear();
        this.o = true;
        return this.n;
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public ArrayList c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        l = p ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-6242258680986168409L, (long)l);
        try {
            if (!compoundTag.getList("Files").isPresent()) return this.n;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        ListTag listTag = compoundTag.getList("Files").get();
        this.n.clear();
        Iterator iterator = listTag.iterator();
        while (iterator.hasNext()) {
            int n;
            Tag tag = (Tag)iterator.next();
            try {
                n = this.n.size();
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (n >= (int)t) {
                return this.n;
            }
            if (!(tag instanceof StringTag)) continue;
            tag.asString().ifPresent(string -> {
                this.o = true;
                this.n.add(string);
            });
        }
        return this.n;
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = p ^ 0x43B797357F29L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -141321841973614760L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                t = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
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

