/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.gS;
import dev.boze.client.k5;
import dev.boze.client.q7;
import dev.boze.client.qU;
import dev.boze.client.qq_;
import dev.boze.client.qs_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

public class qT
implements MinecraftAccess {
    public static boolean a;
    private static final long b;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Could not resolve type clashes
     * Loose catch block
     */
    @EventHandler
    public static void a(gS gS2) {
        long l;
        long l10 = l = b ^ 0x521C05B1DC7FL;
        long l11 = l10 ^ 0x4C24B2289EDDL;
        long l12 = l10 ^ 0x1B30692C6F99L;
        long l13 = l10 ^ 0x38518D0EC21DL;
        long l14 = l10 ^ 0x6680BFC2F557L;
        long l15 = l10 ^ 0x44C0ABB084EAL;
        q7 q72 = q7.a;
        HashMap hashMap = qU.a(new Object[0]);
        String[] stringArray = qU.b();
        try {
            if (hashMap.isEmpty()) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        ArrayList arrayList = new ArrayList(hashMap.entrySet());
        arrayList.sort(Map.Entry.comparingByValue());
        double d = 5.0;
        double d9 = 5.0;
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        q72.l(objectArray);
        for (Map.Entry entry : arrayList) {
            Object object;
            Object object2;
            qs_ qs_2;
            float f;
            String string;
            block15: {
                block13: {
                    string = (String)entry.getKey();
                    f = ((Float)entry.getValue()).floatValue();
                    qs_2 = null;
                    try {
                        if (!qs_.c.containsKey(string)) break block13;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    qs_2 = (qs_)qs_.c.get(string);
                    break block15;
                }
                object2 = k5.x.y;
                synchronized (object2) {
                    block14: {
                        qq_ qq_2;
                        object = (qq_)k5.x.y.get(string);
                        qq_ qq_3 = object;
                        {
                            if (true) { // pseudo catch (MatchException matchException)
                                throw new RuntimeException(matchException);
                            }
                        }
                        try {
                            if (!(qq_3 instanceof qs_)) break block14;
                            qq_2 = object;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        qs_2 = (qs_)qq_2;
                    }
                }
            }
            object2 = String.format("%s: %.4f", string, Float.valueOf(f));
            object = qs_2 != null ? new qv_(qs_2, 1.0f, l14, 1.0f) : qx_.a;
            Object[] objectArray2 = new Object[6];
            objectArray2[5] = false;
            objectArray2[4] = object;
            objectArray2[3] = d9;
            objectArray2[2] = d;
            objectArray2[1] = object2;
            objectArray2[0] = l13;
            q72.i(objectArray2);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l15;
            objectArray3[0] = false;
            d9 += q72.g(objectArray3);
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l11;
        q72.n(objectArray4);
    }

    static {
        b = 128867448296007L;
        a = false;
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

