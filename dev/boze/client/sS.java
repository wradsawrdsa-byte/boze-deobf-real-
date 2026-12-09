/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Module;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dF;
import dev.boze.client.dG;
import dev.boze.client.ei_;
import dev.boze.client.k5;
import dev.boze.client.od_;
import dev.boze.client.p__;
import dev.boze.client.qq_;
import dev.boze.client.qr_;
import dev.boze.client.qs_;
import dev.boze.client.qt_;
import dev.boze.client.rt_;
import dev.boze.client.sQ;
import dev.boze.client.sV;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class sS {
    public static boolean a;
    private static final long b;
    private static final Map e;
    private static final long f;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static CompoundTag a(Object[] objectArray) {
        Object object;
        Module module = (Module)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l = b ^ l;
        long l11 = l10 ^ 0x5539D8FEB12FL;
        long l12 = l10 ^ 0x263808E1CBC0L;
        long l13 = l10 ^ 0x3EA943830B8AL;
        long l14 = l10 ^ 0x409E9854BEA6L;
        CompoundTag compoundTag = new CompoundTag();
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        CallSite callSite = StringDecryptor.a("\u00fd", (Object)module, (Object)objectArray2, (long)4012353272952574652L, (long)l);
        CallSite callSite2 = StringDecryptor.a("r", (long)3942745245833474272L, (long)l);
        if (callSite != null) {
            compoundTag.put("main", (Tag)((Object)callSite));
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        CallSite callSite3 = StringDecryptor.a("\u00fd", (Object)module, (Object)objectArray3, (long)3800376545691971822L, (long)l);
        if (callSite3 != null) {
            compoundTag.put("visuals", (Tag)((Object)callSite3));
        }
        if (module.h == p__.Client) {
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l14;
            object = StringDecryptor.a("\u00fd", (Object)module, (Object)objectArray4, (long)3754269097696263707L, (long)l);
            if (object != null) {
                compoundTag.put("client", (Tag)object);
            }
        }
        object = null;
        Iterator iterator = StringDecryptor.a("\u00fd", (Object)module, (Object)new Object[0], (long)3914797675577945967L, (long)l).iterator();
        while (iterator.hasNext()) {
            Option option = (Option)iterator.next();
            if (!(option instanceof rt_)) continue;
            rt_ rt_2 = (rt_)option;
            if (object == null) {
                object = new CompoundTag();
            }
            String string = rt_2.a((Object[])new Object[0]).a;
            HashMap hashMap = k5.x.y;
            synchronized (hashMap) {
                qq_ qq_2 = (qq_)k5.x.y.get(string);
                if (qq_2 != null) {
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l13;
                    ((CompoundTag)object).put(string, qq_2.e(objectArray5));
                }
            }
        }
        try {
            if (object == null) return compoundTag;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        compoundTag.put("colors", (Tag)object);
        return compoundTag;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    public static void b(Object[] objectArray) {
        Module module = (Module)objectArray[0];
        long l = (Long)objectArray[1];
        String string = (String)objectArray[2];
        long l10 = l = b ^ l;
        long l11 = l10 ^ 0x7BE5247C3915L;
        long l12 = l10 ^ 0x3E3C1E38D897L;
        long l13 = l10 ^ 0x39D8BAEC1D3FL;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l12;
        objectArray2[1] = module;
        objectArray2[0] = string;
        CompoundTag compoundTag = sS.b(objectArray2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l11;
        objectArray3[0] = module;
        CompoundTag compoundTag2 = sS.a(objectArray3);
        CompoundTag compoundTag3 = new CompoundTag();
        compoundTag3.put("v2.info", compoundTag);
        compoundTag3.put("v2.data", compoundTag2);
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = dF.CONFIG;
        objectArray4[2] = compoundTag3;
        objectArray4[1] = l13;
        objectArray4[0] = string + "." + module.c;
        sQ.f(objectArray4);
    }

    public static void c(Object[] objectArray) {
        CompoundTag compoundTag;
        CompoundTag compoundTag2;
        CompoundTag compoundTag3;
        long l;
        String string;
        block4: {
            string = (String)objectArray[0];
            long l10 = (Long)objectArray[1];
            long l11 = l10 = b ^ l10;
            long l12 = l11 ^ 0x27DA0D3614C1L;
            long l13 = l11 ^ 0x4369B4CAB402L;
            l = l11 ^ 0x1542A5A9028L;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l12;
            objectArray2[0] = string;
            compoundTag3 = sS.c(objectArray2);
            compoundTag2 = new CompoundTag();
            CallSite callSite = StringDecryptor.a("r", (long)3539251300281564185L, (long)l10);
            for (Module module : ((od_)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)3606034992001132397L, (long)l10))).a) {
                compoundTag = compoundTag2;
                if (callSite != false) {
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l13;
                    objectArray3[0] = module;
                    compoundTag.put(module.c, sS.a(objectArray3));
                    continue;
                }
                break block4;
            }
            compoundTag = new CompoundTag();
        }
        CompoundTag compoundTag4 = compoundTag;
        compoundTag4.put("v2.info", compoundTag3);
        compoundTag4.put("v2.modules", compoundTag2);
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = dF.CONFIG;
        objectArray4[2] = compoundTag4;
        objectArray4[1] = l;
        objectArray4[0] = string + ".All";
        sQ.f(objectArray4);
    }

    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    static {
        b = 42275263263551L;
        e = new HashMap(13);
        long l = b ^ 0x51D994472E30L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 1282082082110906154L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                f = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = false;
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

