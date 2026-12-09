/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.StringDecryptor;
import dev.boze.client.kf_;
import dev.boze.client.nM;
import dev.boze.client.oe_;
import dev.boze.client.qb_;
import dev.boze.client.qe_;
import dev.boze.client.qj_;
import dev.boze.client.qx_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.ItemStack;

public class kQ
extends kf_
implements oe_ {
    public static final kQ K;
    private final BooleanOption L;
    private static final long M;
    private static final Map P;

    public kQ() {
        long l;
        long l10 = l = M ^ 0x7DD4DC328479L;
        long l11 = l10 ^ 0x734A9A5253F8L;
        int n = (int)(l11 >>> 48);
        int n10 = (int)(l11 << 16 >>> 32);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x1382491BB65BL;
        super((short)n, n10, n11, "Inventory", "Shows your inventory", 164.0, 56.0);
        this.L = new BooleanOption("Overlay", true, "Draw item count/durability");
        Object[] objectArray = new Object[2];
        objectArray[1] = l12;
        objectArray[0] = 1.333;
        this.x.c(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        boolean bl;
        long l;
        long l10;
        long l11;
        long l12;
        block30: {
            CallSite callSite;
            block28: {
                CallSite callSite2;
                block29: {
                    l12 = (Long)objectArray[0];
                    GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                    long l13 = l12;
                    long l14 = l13 ^ 0x180570883A4CL;
                    l11 = l13 ^ 0x5365FB689E5CL;
                    l10 = l13 ^ 0x3100047F9BE1L;
                    l = l13 ^ 0x14B04C0ED353L;
                    long l15 = l13 ^ 0xF9921FFBFBCL;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = 164.0 * StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9199048996356070158L, (long)l12);
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-9086459215521021660L, (long)l12);
                    CallSite callSite3 = StringDecryptor.a("r", (long)-8943191425606346266L, (long)l12);
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = 56.0 * StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9199048996356070158L, (long)l12);
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-8998889138698315926L, (long)l12);
                    callSite2 = callSite3;
                    bl = nM.x.ac.a();
                    if (callSite2 != null) {
                        block27: {
                            try {
                                if (!bl) break block27;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            boolean bl2 = this.y.a();
                            if (!bl2) break block27;
                            bl = nM.x.aa.a();
                            callSite = callSite2;
                            if (l12 < 0L) break block28;
                            if (callSite == null) break block29;
                            if (!bl) break block27;
                            Object[] objectArray4 = new Object[1];
                            objectArray4[0] = l;
                            Object[] objectArray5 = new Object[1];
                            objectArray5[0] = l10;
                            Object[] objectArray6 = new Object[1];
                            objectArray6[0] = l14;
                            Object[] objectArray7 = new Object[7];
                            objectArray7[6] = l15;
                            objectArray7[5] = Float.valueOf(1.0f);
                            objectArray7[4] = qx_.a.b.a(objectArray6);
                            objectArray7[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)l12);
                            objectArray7[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)l12);
                            objectArray7[1] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-9061550572622596681L, (long)l12);
                            objectArray7[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-9129062782000685416L, (long)l12);
                            qb_.a.r(objectArray7);
                        }
                        bl = this.y.a();
                    }
                }
                if (l12 < 0L) break block30;
                callSite = callSite2;
            }
            if (callSite != null) {
                try {
                    if (!bl) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = nM.x.aa.a();
            }
        }
        if (!bl) return;
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l;
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l10;
        Object[] objectArray10 = new Object[6];
        objectArray10[5] = nM.x.ab.a(new Object[0]);
        objectArray10[4] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)l12);
        objectArray10[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)l12);
        objectArray10[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray9, (long)-9061550572622596681L, (long)l12);
        objectArray10[1] = l11;
        objectArray10[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)-9129062782000685416L, (long)l12);
        qj_.g(objectArray10);
    }

    @Override
    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
        long l10 = l;
        long l11 = l10 ^ 0x47AF68606D8AL;
        long l12 = l10 ^ 0x1BF658014ACL;
        long l13 = l10 ^ 0x621F20112538L;
        int n = 0;
        CallSite callSite = StringDecryptor.a("r", (long)8469037135489789837L, (long)l);
        while (n < 3) {
            block8: {
                for (int i = 0; i < 9; ++i) {
                    ItemStack itemStack = kQ.l.player.getInventory().getItem(9 + n * 9 + i);
                    if (callSite == null) break block8;
                    if (itemStack == null) {
                        continue;
                    }
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l13;
                    int n10 = (int)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)8585122493168347379L, (long)l) + (double)(3 + i * 18) * StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)8520000164593111705L, (long)l));
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l11;
                    int n11 = (int)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)8382766177692697564L, (long)l) + (double)(3 + n * 18) * StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)8520000164593111705L, (long)l));
                    Object[] objectArray4 = new Object[7];
                    objectArray4[6] = (boolean)this.L.a();
                    objectArray4[5] = Float.valueOf((float)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)8520000164593111705L, (long)l));
                    objectArray4[4] = l12;
                    objectArray4[3] = n11;
                    objectArray4[2] = n10;
                    objectArray4[1] = itemStack;
                    objectArray4[0] = guiGraphicsExtractor;
                    qe_.b(objectArray4);
                }
                ++n;
            }
            if (callSite != null) continue;
        }
    }

    private double p(Object[] objectArray) {
        return this.x.a(new Object[0]) * nM.x.A.a(new Object[0]);
    }

    static {
        M = 74037323618620L;
        P = new HashMap(13);
        K = new kQ();
    }

    private static String c(byte[] byArray) {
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

