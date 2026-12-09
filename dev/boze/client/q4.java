/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.q1;
import dev.boze.client.q5;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.qt_;
import dev.boze.client.qv_;
import dev.boze.client.v3;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.util.StringDecomposer;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class q4 {
    private static final long a = 51481286998929L;
    private static final Map d = new HashMap(13);

    public static List a(Object[] objectArray) {
        q5 q52;
        Component component = (Component)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = a ^ l) ^ 0x6D6957158A45L;
        q5 q53 = q52 = new q5();
        StringDecomposer.iterateFormatted(component, Style.EMPTY, (arg_0, arg_1, arg_2) -> q4.lambda$flattenLines$0(q53, arg_0, arg_1, arg_2));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return q52.a(objectArray2);
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static double b(Object[] objectArray) {
        Object v3 = null;
        Object v32 = null;
        q6 q62 = (q6)objectArray[0];
        Component component = (Component)objectArray[1];
        double d = (Double)objectArray[2];
        double d9 = (Double)objectArray[3];
        qv_ qv_2 = (qv_)objectArray[4];
        boolean bl = (Boolean)objectArray[5];
        long l = (Long)objectArray[6];
        long l10 = l = a ^ l;
        long l11 = l10 ^ 0x41159E2CEB61L;
        long l12 = l10 ^ 0x155E27E31309L;
        long l13 = l10 ^ 0x35CBDD8B2647L;
        long l14 = l10 ^ 0x5C8C895371B4L;
        long l15 = l10 ^ 0x7F9FE9DD8717L;
        long l16 = l10 ^ 0x30ECF63C1E0L;
        long l17 = l10 ^ 0x788E1F35F6D1L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l16;
        objectArray2[0] = bl;
        double d10 = q62.g(objectArray2);
        double d11 = 0.0;
        CallSite callSite = StringDecryptor.a("r", (long)1144358242931415273L, (long)l);
        double d12 = d9;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l14;
        objectArray3[0] = component;
        Iterator iterator = q4.a(objectArray3).iterator();
        while (iterator.hasNext()) {
            List list = (List)iterator.next();
            double d13 = d;
            for (v3 v32 : list) {
                qv_ qv_3;
                double d14;
                Style style;
                block16: {
                    String string;
                    style = v32.bA();
                    Object[] objectArray4 = new Object[3];
                    objectArray4[2] = false;
                    objectArray4[1] = v32.bz();
                    objectArray4[0] = l17;
                    d14 = q62.e(objectArray4);
                    Object[] objectArray5 = new Object[3];
                    objectArray5[2] = qv_2;
                    objectArray5[1] = style;
                    objectArray5[0] = l11;
                    qv_3 = q4.a(objectArray5);
                    if (StringDecryptor.a("\u00fd", (Object)style, (long)1015264271012673675L, (long)l) != false) {
                        Object[] objectArray6 = new Object[2];
                        objectArray6[1] = v32.bz();
                        objectArray6[0] = l13;
                        string = q4.a(objectArray6);
                    } else {
                        string = v32.bz();
                    }
                    String string2 = string;
                    Object[] objectArray7 = new Object[6];
                    objectArray7[5] = bl;
                    objectArray7[4] = qv_3;
                    objectArray7[3] = d12;
                    objectArray7[2] = d13;
                    objectArray7[1] = string2;
                    objectArray7[0] = l15;
                    q62.i(objectArray7);
                    try {
                        if (StringDecryptor.a("\u00fd", (Object)style, (long)965444618542004995L, (long)l) == false) break block16;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray8 = new Object[6];
                    objectArray8[5] = false;
                    objectArray8[4] = qv_3;
                    objectArray8[3] = d12;
                    objectArray8[2] = d13 + 0.6;
                    objectArray8[1] = string2;
                    objectArray8[0] = l15;
                    q62.i(objectArray8);
                }
                if (StringDecryptor.a("\u00fd", (Object)style, (long)1135585874635361369L, (long)l) != false) {
                    Object[] objectArray9 = new Object[6];
                    objectArray9[5] = qv_3;
                    objectArray9[4] = 1.0;
                    objectArray9[3] = d14;
                    objectArray9[2] = d12 + d10 - 1.0;
                    objectArray9[1] = l12;
                    objectArray9[0] = d13;
                    qj_.g(objectArray9);
                }
                if (StringDecryptor.a("\u00fd", (Object)style, (long)985531121346313469L, (long)l) != false) {
                    Object[] objectArray10 = new Object[6];
                    objectArray10[5] = qv_3;
                    objectArray10[4] = 1.0;
                    objectArray10[3] = d14;
                    objectArray10[2] = d12 + d10 * 0.5;
                    objectArray10[1] = l12;
                    objectArray10[0] = d13;
                    qj_.g(objectArray10);
                }
                d13 += d14;
            }
            d11 = Math.max(d11, d13 - d);
            d12 += d10;
        }
        return d11;
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Unable to fully structure code
     */
    private static /* synthetic */ boolean lambda$flattenLines$0(q5 var0, int var1_1, Style var2_2, int var3_3) {
        block7: {
            v0 = var4_4 = q4.a ^ 122705434853852L;
            var6_5 = v0 ^ 50893146982805L;
            var8_6 = v0 ^ 33968655624566L;
            var10_7 = q1.b();
            try {
                try {
                    if (var3_3 == 10) {
                    }
                    // pseudo: GOTO lbl22
                }
                catch (MatchException v1) {
                    throw new RuntimeException(v1);
                }
                v2 = new Object[1];
                v2[0] = var6_5;
                var0.c(v2);
            }
            catch (MatchException v3) {
                throw new RuntimeException(v3);
            }
            try {
                break block7;
lbl22:
                // 1 sources

                v4 = new Object[3];
                v4[2] = var8_6;
                v4[1] = var3_3;
                v4[0] = var2_2;
                var0.a(v4);
            }
            catch (MatchException v5) {
                throw new RuntimeException(v5);
            }
        }
        return true;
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

