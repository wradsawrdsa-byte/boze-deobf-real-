/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.option.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.hS;
import dev.boze.client.nL;
import dev.boze.client.qv_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class hU
extends hS {
    public final Option i;
    public qv_ j = null;
    public Timer k = new Timer();

    public hU(Option option, hS hS2, double d, double d9, double d10, double d11) {
        super(option.name, hS2, d, d9, d10, d11);
        this.i = option;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        long l;
        block10: {
            long l10 = (Long)objectArray[0];
            GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
            int n = (Integer)objectArray[2];
            int n10 = (Integer)objectArray[3];
            float f = ((Float)objectArray[4]).floatValue();
            long l11 = l10;
            long l12 = l11 ^ 0x6BF0D72E5C25L;
            l = l11 ^ 0x6DC29C46465CL;
            CallSite callSite = StringDecryptor.a("r", (long)1645763996055601478L, (long)l10);
            Object[] objectArray2 = new Object[7];
            objectArray2[6] = this.g;
            objectArray2[5] = this.f;
            objectArray2[4] = l12;
            objectArray2[3] = this.e;
            objectArray2[2] = this.d;
            objectArray2[1] = (double)n10;
            objectArray2[0] = (double)n;
            try {
                if (hU.f(objectArray2)) break block10;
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
            objectArray3[0] = l;
            if (!this.k.a(objectArray3)) return;
        }
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = this.d + this.f;
        objectArray4[1] = this.d;
        objectArray4[0] = this.i.description;
        wo.j.g(objectArray4);
    }
}

