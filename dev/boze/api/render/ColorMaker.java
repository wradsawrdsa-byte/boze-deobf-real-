/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.render;

import dev.boze.api.internal.Instances;
import dev.boze.api.render.ClientColor;
import java.util.HashMap;
import java.util.Map;

public final class ColorMaker {
    private static final long a = 134306447781798L;
    private static final Map d = new HashMap(13);

    private ColorMaker() {
    }

    public static ClientColor get(String string) {
        return Instances.getColors().getColor(string);
    }

    public static ClientColor staticColor(String string, int n, int n10, int n11) {
        return Instances.getColors().staticColor(string, n, n10, n11);
    }

    public static ClientColor staticColor(String string, int n) {
        return ColorMaker.staticColor(string, n >> 16 & 0xFF, n >> 8 & 0xFF, n & 0xFF);
    }

    public static ClientColor staticColor(int n, int n10, int n11) {
        return Instances.getColors().staticColor("_default", n, n10, n11);
    }

    public static ClientColor staticColor(int n) {
        return Instances.getColors().staticColor("_default", n >> 16 & 0xFF, n >> 8 & 0xFF, n & 0xFF);
    }

    public static ClientColor changingColor(String string, boolean bl, boolean bl2, float f, int[] nArray) {
        return Instances.getColors().changingColor(string, bl, bl2, f, ColorMaker.toPackedArray(nArray));
    }

    public static ClientColor changingColor(String string, boolean bl, float f, int[] nArray) {
        return ColorMaker.changingColor(string, bl, false, f, nArray);
    }

    public static ClientColor changingColor(String string, int[] nArray) {
        return ColorMaker.changingColor(string, false, false, 0.2f, nArray);
    }

    public static ClientColor changingColor(boolean bl, boolean bl2, float f, int[] nArray) {
        return Instances.getColors().changingColor("_default", bl, bl2, f, ColorMaker.toPackedArray(nArray));
    }

    public static ClientColor changingColor(boolean bl, float f, int[] nArray) {
        return ColorMaker.changingColor(bl, false, f, nArray);
    }

    public static ClientColor changingColor(int[] nArray) {
        return ColorMaker.changingColor(false, false, 0.2f, nArray);
    }

    public static ClientColor gradientColor(String string, boolean bl, boolean bl2, float f, float f5, float f10, int[] nArray) {
        return Instances.getColors().gradientColor(string, bl, bl2, f, f5, f10, ColorMaker.toPackedArray(nArray));
    }

    public static ClientColor gradientColor(String string, boolean bl, float f, float f5, float f10, int[] nArray) {
        return ColorMaker.gradientColor(string, bl, false, f, f5, f10, nArray);
    }

    public static ClientColor gradientColor(String string, int[] nArray) {
        return ColorMaker.gradientColor(string, false, false, 0.0f, 1.0f, 0.0f, nArray);
    }

    public static ClientColor register(String string, ClientColor clientColor) {
        return Instances.getColors().registerColor(string, clientColor);
    }

    public static int pack(int n, int n10, int n11) {
        return (n & 0xFF) << 16 | (n10 & 0xFF) << 8 | n11 & 0xFF;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int[] toPackedArray(int[] nArray) {
        block13: {
            block12: {
                int n;
                long l = a ^ 0x10666622AE3L;
                boolean bl = ClientColor.b();
                try {
                    if (nArray == null) throw new IllegalArgumentException("At least one color must be provided");
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ColorMaker.a((IllegalArgumentException)illegalArgumentException);
                }
                try {
                    n = nArray.length;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    try {
                        throw ColorMaker.a((IllegalArgumentException)illegalArgumentException);
                    }
                    catch (IllegalArgumentException illegalArgumentException2) {
                        throw ColorMaker.a((IllegalArgumentException)illegalArgumentException2);
                    }
                }
                if (n != 0) break block12;
                throw new IllegalArgumentException("At least one color must be provided");
            }
            try {
                if (nArray.length % 3 != 0) break block13;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw ColorMaker.a((IllegalArgumentException)illegalArgumentException);
            }
            int[] nArray2 = new int[nArray.length / 3];
            int n = 0;
            int n10 = 0;
            while (n < nArray.length) {
                try {
                    nArray2[n10] = ColorMaker.pack(nArray[n], nArray[n + 1], nArray[n + 2]);
                    n += 3;
                    ++n10;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ColorMaker.a((IllegalArgumentException)illegalArgumentException);
                }
            }
            return nArray2;
        }
        int[] nArray3 = new int[nArray.length];
        System.arraycopy(nArray, 0, nArray3, 0, nArray.length);
        return nArray3;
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

