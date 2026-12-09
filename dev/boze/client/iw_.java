/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.hS;
import java.lang.invoke.CallSite;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class iw_
implements MinecraftAccess {
    public String a;
    public double b;
    public double c;
    public double d;
    public double e;
    private static final long z = 139815216788694L;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public iw_(long l, String string, double d, double d9) {
        block6: {
            boolean bl;
            block7: {
                block5: {
                    l = z ^ l;
                    this.a = string;
                    this.d = Math.min(d * 1280.0 * hS.a, (double)iw_.l.getWindow().getGuiScaledWidth());
                    this.e = Math.min(d9 * 720.0 * hS.a, (double)iw_.l.getWindow().getGuiScaledHeight());
                    CallSite callSite = StringDecryptor.a("r", (long)4594298410599366777L, (long)l);
                    this.b = (double)iw_.l.getWindow().getGuiScaledWidth() * 0.5 - this.d * 0.5;
                    this.c = (double)iw_.l.getWindow().getGuiScaledHeight() * 0.5 - this.e * 0.5;
                    if (callSite != null) break block6;
                    try {
                        if (StringDecryptor.a("r", (long)4487745058537458931L, (long)l) == false) break block5;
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
            StringDecryptor.a("r", (boolean)bl, (long)4586834958474558758L, (long)l);
        }
    }

    public iw_(String string, double d, double d9, boolean bl) {
        this.a = string;
        this.d = d;
        this.e = d9;
        this.b = (double)l.getWindow().getGuiScaledWidth() * 0.5 - this.d * 0.5;
        this.c = (double)l.getWindow().getGuiScaledHeight() * 0.5 - this.e * 0.5;
    }

    public void a(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        ((Integer)objectArray[1]).intValue();
        ((Integer)objectArray[2]).intValue();
        ((Long)objectArray[3]).longValue();
        float f = ((Float)objectArray[4]).floatValue();
    }

    public void b(Object[] objectArray) {
        double d = (Double)objectArray[0];
        ((Long)objectArray[1]).longValue();
        double d9 = (Double)objectArray[2];
        this.b = d;
        this.c = d9;
    }

    // removed duplicate method

    public void c(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        ((Integer)objectArray[2]).intValue();
    }

    // removed duplicate method

    // removed duplicate method

    public boolean d(Object[] objectArray) {
        Object[] objectArray2 = objectArray;
        ((Long)objectArray[0]).longValue();
        ((Integer)objectArray2[1]).intValue();
        ((Integer)objectArray2[2]).intValue();
        ((Integer)objectArray2[3]).intValue();
        return false;
    }

    // removed duplicate method

    public void e(Object[] objectArray) {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        long l = z ^ 0x7262304111DDL;
        if (iw_.a() != null) {
            int[] cfr_ignored_0 = new int[2];
        }
    }
}

