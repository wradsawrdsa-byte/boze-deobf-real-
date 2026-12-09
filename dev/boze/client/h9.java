/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.hS;
import dev.boze.client.nL;
import dev.boze.client.qv_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class h9
extends hS {
    public final Option i;
    public qv_ j = null;
    public Timer k = new Timer();
    private static int[] l;

    public h9(Option option, hS hS2, double d, double d9, double d10, double d11) {
        super(option.a, hS2, d, d9, d10, d11);
        this.i = option;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        double d;
        double d9;
        String string;
        wo wo2;
        long l;
        block19: {
            block18: {
                double d10;
                double d11;
                long l10;
                block17: {
                    l = (Long)objectArray[0];
                    GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                    int n = (Integer)objectArray[2];
                    int n10 = (Integer)objectArray[3];
                    float f = ((Float)objectArray[4]).floatValue();
                    long l11 = l;
                    long l12 = l11 ^ 0x6BF0D72E5C25L;
                    l10 = l11 ^ 0x6DC29C46465CL;
                    CallSite callSite = StringDecryptor.a("r", (long)1645763996055601478L, (long)l);
                    Object[] objectArray2 = new Object[7];
                    objectArray2[6] = this.g;
                    objectArray2[5] = this.f;
                    objectArray2[4] = l12;
                    objectArray2[3] = this.e;
                    objectArray2[2] = this.d;
                    objectArray2[1] = (double)n10;
                    objectArray2[0] = (double)n;
                    try {
                        if (h9.f(objectArray2)) break block17;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    this.k.a(new Object[0]);
                    return;
                }
                if (nL.x.aF.a(new Object[0]) != 0) {
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = (double)nL.x.aF.a(new Object[0]).intValue() * 1000.0;
                    objectArray3[0] = l10;
                    if (!this.k.a(objectArray3)) return;
                }
                try {
                    wo2 = wo.j;
                    string = this.i.b;
                    d11 = this.d;
                    d10 = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)l) * a;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                d9 = d11 - d10;
                if (this.i.g != null) break block18;
                d = a * 3.0;
                break block19;
            }
            d = a * 3.0 * 2.0;
        }
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = this.d + this.f + (double)StringDecryptor.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)l) * a;
        objectArray4[1] = d9 - d;
        objectArray4[0] = string;
        wo2.g(objectArray4);
        this.i.c = true;
    }

    public static void a(int[] nArray) {
        l = nArray;
    }

    public static int[] a() {
        return l;
    }

    static {
        long l = 0x5ACC765DFA3BL ^ 0x3E6CF5CBCED5L;
        if (h9.a() == null) {
            h9.a(new int[2]);
        }
    }
}

