/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.iQ;
import dev.boze.client.p__;
import dev.boze.client.qq_;
import dev.boze.client.qr_;
import dev.boze.client.qs_;
import dev.boze.client.qt_;
import dev.boze.client.t__;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.nbt.CompoundTag;

public class k5
extends Module {
    public static final k5 x;
    public final HashMap y;
    private static final long z;
    private static final Map C;
    private static final long D;

    private k5() {
        long l = z ^ 0x4B5CBAE8A001L;
        long l10 = l ^ 0x386CD2085ADDL;
        super("Colors", "Manage client colors", ModuleCategory.Client, l10, p__.Visuals);
        this.y = new HashMap();
        this.i(new Object[]{() -> {
            long l = z ^ 0x194D6CEF8E3BL;
            long l10 = l ^ 0x7E1AD49310F5L;
            return new iQ("Manage Colors", this.y, l10);
        }});
    }

    @Override
    public boolean n(Object[] objectArray) {
        ((Boolean)objectArray[0]).booleanValue();
        ((Long)objectArray[1]).longValue();
        return false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean a(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = z ^ l) ^ 0x101C83AC6FE5L;
        HashMap hashMap = this.y;
        synchronized (hashMap) {
            block6: {
                CallSite callSite = StringDecryptor.a("r", (long)-2217352725189637730L, (long)l);
                qq_ qq_2 = (qq_)this.y.get(string);
                if (callSite != false) break;
                if (qq_2 == null) break block6;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                qq_2.c(objectArray2);
                this.y.remove(string);
                return true;
            }
            return false;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CompoundTag b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x6B909B7DBAA5L;
        long l12 = l10 ^ 0x6B909B7DBAA5L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        CompoundTag compoundTag = super.e(objectArray2);
        CompoundTag compoundTag2 = new CompoundTag();
        CallSite callSite = StringDecryptor.a("r", (long)-8787868422343643473L, (long)l);
        HashMap hashMap = this.y;
        synchronized (hashMap) {
            for (Map.Entry entry : this.y.entrySet()) {
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l12;
                compoundTag2.put((String)entry.getKey(), ((qq_)entry.getValue()).e(objectArray3));
                if (callSite == false) {
                    continue;
                }
                break;
            }
            compoundTag.put("colors", compoundTag2);
            return compoundTag;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    @Override
    public void b(CompoundTag var1_1) {
        long v0 = 0L;
        long v1 = 0L;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        long v2 = 0L;
        Object v20 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var11_8 = null;
        Object var12_9 = null;
        Object var13_10 = null;
        Object var14_11 = null;
        Object var16_13 = null;
        Object var17_14 = null;
        Object var18_15 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_4 = null;
        Object var7_5 = null;
        Object var8_6 = null;
        Object var9_7 = null;
        block31: {
            v0 = var2_2 = k5.z ^ 54907670293828L;
            var4_3 = v0 ^ 91815380454152L;
            v1 = v0 ^ 80911004138743L;
            var6_4 = (int)(v1 >>> 48);
            var7_5 = (int)(v1 << 16 >>> 48);
            var8_6 = (int)(v1 << 32 >>> 32);
            v2 = v0 ^ 273559683773L;
            var9_7 = v2 >>> 32;
            var11_8 = (int)(v2 << 32 >>> 32);
            var12_9 = t__.b();
            try {
                if (!var1_1.getCompound("colors").isPresent()) break block31;
            }
            catch (MatchException v3) {
                throw new RuntimeException(v3);
            }
            var13_10 = var1_1.getCompound("colors").get();
            var14_11 = this.y;
            synchronized (var14_11) {
                this.y.clear();
                for (String var16_13 : var13_10.keySet()) {
                    block35: {
                        block33: {
                            v4 = var13_10.getCompound(var16_13);
                            {
                                if (true) { // pseudo catch (MatchException v5)
                                    throw new RuntimeException(v5);
                                }
                            }
                            try {
                                if (!v4.isPresent()) {
                                    continue;
                                }
                            }
                            catch (MatchException v6) {
                                throw new RuntimeException(v6);
                            }
                            var17_14 = var13_10.getCompound(var16_13).get();
                            var18_15 = var17_14.getIntOr("type", 0);
                            v7 = this.y.size();
                            {
                                if (true) { // pseudo catch (MatchException v8)
                                    throw new RuntimeException(v8);
                                }
                            }
                            if (v7 < (int)k5.D) break block33;
                            try {
                                block36: {
                                    break block36;
                                    if (true) { // pseudo catch (MatchException v9)
                                        throw new RuntimeException(v9);
                                    }
                                }
                                if (!this.y.containsKey(var16_13)) {
                                    continue;
                                }
                            }
                            catch (MatchException v10) {
                                throw new RuntimeException(v10);
                            }
                        }
                        if (var18_15 != 0) { /* pseudo: GOTO lbl81 */ }
                        {
                            if (true) { // pseudo catch (MatchException v11)
                                throw new RuntimeException(v11);
                            }
                        }
                        try {
                            this.y.put(var16_13, new qt_(var17_14, (short)var6_4, (short)var7_5, var8_6));
                            continue;
lbl81:
                            // 1 sources

                            v12 = var18_15;
                        }
                        catch (MatchException v13) {
                            throw new RuntimeException(v13);
                        }
                        v14 = 1;
                        {
                            if (true) { // pseudo catch (MatchException v15)
                                throw new RuntimeException(v15);
                            }
                        }
                        if (v12 == v14) {
                            break block35;
                        }
                        // pseudo: GOTO lbl106
                    }
                    try {
                        this.y.put(var16_13, new qr_(var17_14, var9_7, var11_8));
                        continue;
                        if (true) { // pseudo catch (MatchException v16)
                            throw new RuntimeException(v16);
                        }
lbl106:
                        // 1 sources

                        v17 = var18_15;
                        v18 = 2;
                    }
                    catch (MatchException v19) {
                        throw new RuntimeException(v19);
                    }
                    try {
                        if (v17 != v18) continue;
                        this.y.put(var16_13, new qs_(var4_3, var16_13, var17_14));
                    }
                    catch (MatchException v20) {
                        throw new RuntimeException(v20);
                    }
                }
            }
        }
        super.a(var1_1);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        z = 66435936255505L;
        C = new HashMap(13);
        long l = z ^ 0x7C0BCACA3063L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -1121609435408411771L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                D = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new k5();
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

