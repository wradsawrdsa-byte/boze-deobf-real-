/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class he_
implements MinecraftAccess {
    public static double a;
    public String b;
    public double c;
    public double d;
    public double e;
    public double f;
    private static final long j;

    public he_(String string, double d, double d9, double d10, double d11) {
        this.b = string;
        this.c = d;
        this.d = d9;
        this.e = d10;
        this.f = d11;
    }

    public void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
        ((Integer)objectArray[2]).intValue();
        ((Integer)objectArray[3]).intValue();
        float f = ((Float)objectArray[4]).floatValue();
    }

    // removed duplicate method

    public boolean b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        double d = (Double)objectArray[1];
        double d9 = (Double)objectArray[2];
        ((Integer)objectArray[3]).intValue();
        double d10 = (Double)objectArray[4];
        double d11 = (Double)objectArray[5];
        return false;
    }

    public boolean c(Object[] objectArray) {
        Object[] objectArray2 = objectArray;
        ((Integer)objectArray[0]).intValue();
        ((Integer)objectArray2[1]).intValue();
        ((Long)objectArray2[2]).longValue();
        ((Integer)objectArray2[3]).intValue();
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean d(Object[] objectArray) {
        double d;
        block22: {
            double d9 = (Double)objectArray[0];
            double d10 = (Double)objectArray[1];
            double d11 = (Double)objectArray[2];
            double d12 = (Double)objectArray[3];
            long l = (Long)objectArray[4];
            double d13 = (Double)objectArray[5];
            double d14 = (Double)objectArray[6];
            l = j ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-7727802265184146566L, (long)l);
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
        j = 95856160600044L;
        a = 1.2;
    }
}

