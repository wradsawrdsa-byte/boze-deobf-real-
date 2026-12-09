/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.option.ColorOption;
import dev.boze.api.render.ClientColor;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.eg_;
import dev.boze.client.hS;
import dev.boze.client.hU;
import dev.boze.client.iL;
import dev.boze.client.k5;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.qq_;
import dev.boze.client.qt_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class hW
extends hU
implements MinecraftAccess {
    private final ColorOption m;
    private double n;
    private static final long o = 8101998019814L;
    private static final Map r = new HashMap(13);

    public hW(ColorOption colorOption, hS hS2, double d, double d9, double d10, double d11) {
        super(colorOption, hS2, d, d9, d10, d11);
        this.m = colorOption;
        this.n = d11;
    }

    @Override
    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
        int n = (Integer)objectArray[2];
        int n10 = (Integer)objectArray[3];
        float f = ((Float)objectArray[4]).floatValue();
        long l10 = l;
        long l11 = l10 ^ 0x78A65755D918L;
        long l12 = l10 ^ 0x42E2D734A059L;
        long l13 = l10 ^ 0x7AA03220802L;
        long l14 = l10 ^ 0x28D5457A569FL;
        long l15 = l10 ^ 0x67DB84E8A30EL;
        long l16 = l10 ^ 0x5DC22B6A05DDL;
        long l17 = l10 ^ 0L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)l);
        this.n = this.g = hW.a(objectArray2);
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = Float.valueOf(f);
        objectArray3[3] = n10;
        objectArray3[2] = n;
        objectArray3[1] = guiGraphicsExtractor;
        objectArray3[0] = l17;
        super.a(objectArray3);
        this.j = StringDecryptor.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)l);
        Object[] objectArray4 = new Object[6];
        objectArray4[5] = this.j;
        objectArray4[4] = this.g;
        objectArray4[3] = this.f;
        objectArray4[2] = this.e;
        objectArray4[1] = l13;
        objectArray4[0] = this.d;
        qj_.g(objectArray4);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l14;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l14;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l11;
        Object[] objectArray8 = new Object[5];
        objectArray8[4] = l15;
        objectArray8[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
        objectArray8[2] = this.e + this.n / 2.0 - q6.a(objectArray6).h(objectArray7) / 2.0;
        objectArray8[1] = this.d + 6.0 * a;
        objectArray8[0] = this.b;
        q6.a(objectArray5).j(objectArray8);
        double d = 0.0;
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = l12;
        objectArray9[0] = this.m.getValue().color;
        qq_ qq_2 = this.a(objectArray9);
        if (qq_2 != null) {
            Object[] objectArray10 = new Object[7];
            objectArray10[6] = Float.valueOf(1.0f);
            objectArray10[5] = qq_2;
            objectArray10[4] = a * 6.0;
            objectArray10[3] = l16;
            objectArray10[2] = a * 6.0;
            objectArray10[1] = this.e + this.n * 0.5 - a * 3.0;
            objectArray10[0] = this.d + this.f - a * 12.0 - d;
            qj_.j(objectArray10);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    // removed duplicate method
}

