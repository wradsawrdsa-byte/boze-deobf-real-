/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.dv_;
import dev.boze.client.hS;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.qq_;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class jg_ {
    private static final long a = 50202265049297L;
    private static final long b;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        block6: {
            boolean bl;
            long l;
            block7: {
                block5: {
                    double d = (Double)objectArray[0];
                    double d9 = (Double)objectArray[1];
                    double d10 = (Double)objectArray[2];
                    qq_ qq_2 = (qq_)objectArray[3];
                    l = (Long)objectArray[4];
                    long l10 = l = a ^ l;
                    long l11 = l10 ^ 0x70F09962DBE9L;
                    long l12 = l10 ^ 0x229C8C5623E4L;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l12;
                    double d11 = dv_.DELETE.a(objectArray2);
                    double d12 = d + hS.a * 4.0;
                    CallSite callSite = StringDecryptor.a("r", (long)-3802537340692318495L, (long)l);
                    double d13 = d9 + d10 * 0.5 - d11 * 0.5;
                    Object[] objectArray3 = new Object[7];
                    objectArray3[6] = Float.valueOf(1.0f);
                    objectArray3[5] = qq_2;
                    objectArray3[4] = d11;
                    objectArray3[3] = l11;
                    objectArray3[2] = d11;
                    objectArray3[1] = d13;
                    objectArray3[0] = d12;
                    qj_.j(objectArray3);
                    if (StringDecryptor.a("r", (long)-3805060242259887739L, (long)l) != false) break block6;
                    try {
                        if (callSite == false) break block5;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = false;
                    break block7;
                }
                bl = true;
            }
            StringDecryptor.a("r", (boolean)bl, (long)-4029540280482315118L, (long)l);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] objectArray) {
        block6: {
            boolean bl;
            long l;
            block7: {
                block5: {
                    String string = (String)objectArray[0];
                    double d = (Double)objectArray[1];
                    double d9 = (Double)objectArray[2];
                    double d10 = (Double)objectArray[3];
                    l = (Long)objectArray[4];
                    long l10 = l = a ^ l;
                    long l11 = l10 ^ 0x785C2110CE2BL;
                    long l12 = l10 ^ 0x282F333F41ACL;
                    long l13 = l10 ^ 0x6721F2ADB43DL;
                    long l14 = l10 ^ 0xF54481BEAE3L;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l14;
                    double d11 = dv_.DELETE.a(objectArray2);
                    double d12 = d + hS.a * 4.0 + d11 + hS.a * 4.0;
                    CallSite callSite = StringDecryptor.a("r", (long)161427718979583974L, (long)l);
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l12;
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l12;
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l11;
                    Object[] objectArray6 = new Object[5];
                    objectArray6[4] = l13;
                    objectArray6[3] = StringDecryptor.a("r", (Object)new Object[0], (long)282221440278492963L, (long)l);
                    objectArray6[2] = d9 + d10 * 0.5 - q6.a(objectArray4).h(objectArray5) * 0.5;
                    objectArray6[1] = d12;
                    objectArray6[0] = string;
                    q6.a(objectArray3).j(objectArray6);
                    if (callSite != false) break block6;
                    try {
                        if (StringDecryptor.a("r", (long)218776298677131393L, (long)l) == false) break block5;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = false;
                    break block7;
                }
                bl = true;
            }
            StringDecryptor.a("r", (boolean)bl, (long)276551756043059543L, (long)l);
        }
    }

    public static void c(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        double d10 = (Double)objectArray[2];
        long l = (Long)objectArray[3];
        double d11 = (Double)objectArray[4];
        boolean bl = (Boolean)objectArray[5];
        long l10 = (l = a ^ l) ^ 0x2E3A4C227BAEL;
        double d12 = d;
        double d13 = d9;
        double d14 = d10;
        double d15 = d11;
        int n = (int)b;
        double d16 = StringDecryptor.a("r", (Object)new Object[0], (long)-2205470635680660589L, (long)l) != false ? hS.a * 2.0 : 0.0;
        CallSite callSite = bl ? StringDecryptor.a("r", (Object)new Object[0], (long)-2138738500197131038L, (long)l) : StringDecryptor.a("r", (Object)new Object[0], (long)-2071447148601340501L, (long)l);
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = callSite;
        objectArray2[6] = l10;
        objectArray2[5] = d16;
        objectArray2[4] = n;
        objectArray2[3] = d15;
        objectArray2[2] = d14;
        objectArray2[1] = d13;
        objectArray2[0] = d12;
        qj_.n(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x6675BD22211L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -8438590209546403482L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

