/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.o5;
import dev.boze.client.o7;
import dev.boze.client.vy_;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class o6 {
    private final Map a = new HashMap();
    private static final long b = 67049163997359L;
    private static final Map e = new HashMap(13);
    private static final long f;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        Object object;
        int n;
        o7 o72;
        long l10;
        long l11;
        block39: {
            block37: {
                CallSite callSite;
                List list;
                CallSite callSite2;
                vy_ vy_2;
                block31: {
                    block32: {
                        o7 o732;
                        l11 = (Long)objectArray[0];
                        vy_2 = (vy_)objectArray[1];
                        l10 = (l11 = b ^ l11) ^ 0x1471208194CFL;
                        long l12 = (long)StringDecryptor.a("\u00fd", (Object)vy_2, (long)5541333936728453670L, (long)l11) << 0 ^ (long)StringDecryptor.a("\u00fd", (Object)vy_2, (long)5482963496045180749L, (long)l11) & f;
                        o72 = this.a.computeIfAbsent(l12, l -> new o7());
                        callSite2 = StringDecryptor.a("r", (long)5520911125582213034L, (long)l11);
                        list = o72.a;
                        block24: for (o7 o732 : list) {
                            do {
                                CallSite callSite3;
                                block34: {
                                    block35: {
                                        CallSite callSite4;
                                        block33: {
                                            vy_ vy_3 = (vy_)((Object)o732);
                                            n = Objects.equals(StringDecryptor.a("\u00fd", (Object)vy_3, (long)5617805735477271322L, (long)l11), StringDecryptor.a("\u00fd", (Object)vy_2, (long)5617805735477271322L, (long)l11));
                                            callSite = callSite2;
                                            if (l11 <= 0L) break block31;
                                            if (callSite == false) break block32;
                                            try {
                                                if (callSite2 == false) break block33;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            if (l11 < 0L) break block34;
                                            if (n == 0) break block35;
                                            callSite4 = StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)vy_3, (long)5693355980002287128L, (long)l11), (Object)StringDecryptor.a("\u00fd", (Object)vy_2, (long)5693355980002287128L, (long)l11), (long)5644955324900363154L, (long)l11);
                                        }
                                        if (callSite4 != false) {
                                            return;
                                        }
                                    }
                                    callSite3 = callSite2;
                                }
                                if (callSite3 != false) continue block24;
                                o732 = o72;
                            } while (l11 <= 0L);
                        }
                        n = o732.b;
                    }
                    callSite = callSite2;
                }
                if (callSite != false) {
                    block38: {
                        block36: {
                            try {
                                if (n == false) break block36;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            n = o5.c.compare(vy_2, (vy_)list.get(5));
                            if (callSite2 == false) break block37;
                            if (l11 <= 0L) break block38;
                            if (n < 0) break block36;
                            n = o5.d.compare(vy_2, (vy_)list.get(0));
                            object = callSite2;
                            if (l11 <= 0L) break block39;
                            if (!object) break block37;
                            if (n >= 0) {
                                return;
                            }
                        }
                        list.add(vy_2);
                        n = callSite2;
                    }
                    if (l11 > 0L) {
                        if (n == 0) return;
                        n = list.size();
                    }
                }
            }
            object = false;
        }
        if (n <= object) {
            return;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = o72;
        objectArray2[0] = l10;
        StringDecryptor.a("r", (Object)objectArray2, (long)5631517719942695108L, (long)l11);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void b(Object[] var0) {
        Object v0 = null;
        Object v1 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object[] v5 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_8 = null;
        Object var10_9 = null;
        Object var11_11 = null;
        Object var12_12 = null;
        Object var1_2 = null;
        long var2_1 = 0L;
        long var4_3 = 0L;
        Object var6_5 = null;
        Object var7_4 = null;
        Object var8_6 = null;
        Object var9_7 = null;
        block31: {
            block30: {
                block27: {
                    var2_1 = (Long)var0[0];
                    var1_2 = (o7)var0[1];
                    var4_3 = (var2_1 = o6.b ^ var2_1) ^ 36273664288600L;
                    var7_4 = var1_2.a;
                    var6_5 = StringDecryptor.a("r", (long)-7422460085339702326L, (long)var2_1);
                    var8_6 = new ArrayList<E>(var7_4);
                    var8_6.sort(o5.c);
                    var9_7 = new ArrayList<vy_>(0);
                    var10_8 = 0;
                    block21: while (var10_8 < 0) {
                        v0 = var10_8;
                        if (var2_1 < 0L) { /* pseudo: GOTO lbl29 */ }
                        if (var6_5 == false) { /* pseudo: GOTO lbl27 */ }
                        try {
                            if (v0 < var8_6.size()) {
                            }
                            // pseudo: GOTO lbl30
                        }
                        catch (MatchException v1) {
                            throw v1;
                        }
                        catch (MatchException v2) {
                            throw v2;
                        }
                        v3 = var9_7;
                        do {
                            v3.add((vy_)var8_6.get(var10_8));
lbl27:
                            // 2 sources

                            ++var10_8;
                            v0 = (int)var6_5;
lbl29:
                            // 2 sources

                            if (v0 != 0) continue block21;
lbl30:
                            // 3 sources

                            v3 = new ArrayList<vy_>(var7_4.size());
                        } while (var2_1 < 0L);
                    }
                    var10_9 = v3;
                    block23: for (ArrayList<E> v4 : var7_4) {
                        do {
                            block29: {
                                block28: {
                                    var12_12 = (vy_)v4;
                                    v5 = new Object[3];
                                    v5[2] = var4_3;
                                    v5[1] = var12_12;
                                    v5[0] = var9_7;
                                    v6 /* !! */  = (int)StringDecryptor.a("r", (Object)v5, (long)-7206922972351144394L, (long)var2_1);
                                    v7 = var6_5;
                                    if (var2_1 <= 0L) { /* pseudo: GOTO lbl47 */ }
                                    if (v7 == false) break block27;
                                    try {
                                        v7 = var6_5;
lbl47:
                                        // 2 sources

                                        if (v7 == false) break block28;
                                    }
                                    catch (MatchException v8) {
                                        throw v8;
                                    }
                                    catch (MatchException v9) {
                                        throw v9;
                                    }
                                    if (var2_1 < 0L) break block29;
                                    if (v6 /* !! */  != 0) break block28;
                                    var10_9.add(var12_12);
                                }
                                v11 = var6_5;
                            }
                            if (v11 != false) continue block23;
                            v4 = var10_9;
                        } while (var2_1 <= 0L);
                    }
                    v4.sort(o5.d);
                    v6 /* !! */  = var11_11 = 0;
                }
                while (var11_11 < var10_9.size()) {
                    v12 = var9_7.size();
                    v13 = var6_5;
                    if (var2_1 <= 0L) { /* pseudo: GOTO lbl76 */ }
                    if (v13 == false) break block30;
                    try {
                        v13 = var6_5;
lbl76:
                        // 2 sources

                        if (v13 == false) break block30;
                    }
                    catch (MatchException v14) {
                        throw v14;
                    }
                    catch (MatchException v15) {
                        throw v15;
                    }
                    if (v12 >= 0) break;
                    var9_7.add((vy_)var10_9.get(var11_11));
                    ++var11_11;
                    if (var6_5 != false) continue;
                    if (var2_1 <= 0L) break block31;
                }
                var7_4.clear();
                v12 = (int)var7_4.addAll(var9_7);
            }
            var1_2.b = true;
        }
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = b ^ 0x44D98ED20CA4L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 3232942309344850742L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                f = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

