/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class hS {
    public static double a;
    public String b;
    public final hS c;
    public double d;
    public double e;
    public double f;
    public double g;
    private static int[] h;
    private static final long B;

    public hS(String string, hS hS2, double d, double d9, double d10, double d11) {
        this.b = string;
        this.c = hS2;
        this.d = d;
        this.e = d9;
        this.f = d10;
        this.g = d11;
    }

    public void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
        ((Integer)objectArray[2]).intValue();
        ((Integer)objectArray[3]).intValue();
        float f = ((Float)objectArray[4]).floatValue();
    }

    // removed duplicate method

    public void b(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        ((Long)objectArray[2]).longValue();
        ((Integer)objectArray[3]).intValue();
    }

    // removed duplicate method

    public boolean c(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        double d10 = (Double)objectArray[2];
        ((Long)objectArray[3]).longValue();
        return false;
    }

    public boolean d(Object[] objectArray) {
        Object[] objectArray2 = objectArray;
        ((Long)objectArray[0]).longValue();
        ((Integer)objectArray2[1]).intValue();
        ((Integer)objectArray2[2]).intValue();
        ((Integer)objectArray2[3]).intValue();
        return false;
    }

    public boolean e(Object[] objectArray) {
        Object[] objectArray2 = objectArray;
        ((Integer)objectArray[0]).intValue();
        ((Long)objectArray2[1]).longValue();
        ((Integer)objectArray2[2]).intValue();
        ((Integer)objectArray2[3]).intValue();
        return false;
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean f(Object[] objectArray) {
        double d;
        block22: {
            double d9 = (Double)objectArray[0];
            double d10 = (Double)objectArray[1];
            double d11 = (Double)objectArray[2];
            double d12 = (Double)objectArray[3];
            long l = (Long)objectArray[4];
            double d13 = (Double)objectArray[5];
            double d14 = (Double)objectArray[6];
            l = B ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)3988061934461372643L, (long)l);
            d = d9 == d11 ? 0 : (d9 > d11 ? 1 : -1);
            if (callSite != null) {
                try {
                    if (d < 0) break block22;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                double d15 = d9 - (d11 + d13);
                d = d15 == 0.0 ? 0 : (d15 < 0.0 ? -1 : 1);
            }
            CallSite callSite2 = callSite;
            if (l >= 0L) {
                if (callSite2 != null) {
                    try {
                        if (d > 0) break block22;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    d = d10 == d12 ? 0 : (d10 > d12 ? 1 : -1);
                }
                callSite2 = callSite;
            }
            if (l > 0L) {
                if (callSite2 != null) {
                    try {
                        if (d < 0) break block22;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    double d16 = d10 - (d12 + d14);
                    d = d16 == 0.0 ? 0 : (d16 < 0.0 ? -1 : 1);
                }
                callSite2 = callSite;
            }
            if (callSite2 == null) return (boolean)d;
            if (d <= 0) {
                d = 1.0;
                return (boolean)d;
            }
        }
        d = 0.0;
        return (boolean)d;
    }

    static {
        B = 22426047971325L;
        long l = B ^ 0x425F2E8C5415L;
        a = -1.0;
        hS.b(new int[4]);
    }

    public static void b(int[] nArray) {
        h = nArray;
    }

    public static int[] b() {
        return h;
    }
}

