/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.v4;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ru_
extends Option
implements MinecraftAccess {
    private List n = new ArrayList();
    private static final long o = 95344482474870L;
    private static final Map r = new HashMap(13);
    private static final long s;

    public ru_(String string, String string2) {
        super(string, string2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean h(Object[] objectArray) {
        Object v4 = null;
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        int n = (Integer)objectArray[2];
        l = o ^ l;
        int n10 = 0;
        CallSite callSite = StringDecryptor.a("r", (long)1678110006890975892L, (long)l);
        while (true) {
            block8: {
                if (n10 >= this.n.size()) {
                    this.n.add(new v4(string, n));
                    return true;
                }
                try {
                    if (!((v4)this.n.get(n10)).bB().equalsIgnoreCase(string)) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.n.set(n10, new v4(((v4)this.n.get(n10)).bB(), n));
                return false;
            }
            ++n10;
        }
    }

    public boolean i(Object[] objectArray) {
        Object v42 = null;
        String string = (String)objectArray[0];
        String string2 = string;
        return this.n.removeIf(v42 -> v42.bB().equalsIgnoreCase(string2));
    }

    @Override
    public List a(Object[] objectArray) {
        return this.n;
    }

    @Override
    public List b(Object[] objectArray) {
        this.n.clear();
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
    public List c(Object[] objectArray) {
        Object v4 = null;
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        l = o ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)70122583792171521L, (long)l);
        try {
            if (!compoundTag.getList("Entries").isPresent()) return this.n;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        ListTag listTag = compoundTag.getList("Entries").get();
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
            if (n >= (int)s) {
                return this.n;
            }
            if (!(tag instanceof CompoundTag)) continue;
            CompoundTag compoundTag2 = (CompoundTag)tag;
            String string = compoundTag2.getString("Item").orElse("");
            int n10 = compoundTag2.getIntOr("Count", 1);
            try {
                if (string.isEmpty()) continue;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            this.n.add(new v4(string, Math.max(1, n10)));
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
        long l = o ^ 0x2F6EF3057D1FL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 8993749807722534406L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                s = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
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

