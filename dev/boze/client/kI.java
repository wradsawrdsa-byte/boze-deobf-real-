/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.kf_;
import dev.boze.client.nM;
import dev.boze.client.q6;
import dev.boze.client.qb_;
import dev.boze.client.qe_;
import dev.boze.client.qj_;
import dev.boze.client.qt_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class kI
extends kf_ {
    private final BooleanOption K;
    private final BooleanOption L;
    private final BooleanOption M;
    private final BooleanOption N;
    private final rt_ O;
    private final BooleanOption P;
    private final BooleanOption Q;
    public static final kI R;
    private static final EquipmentSlot[] S;
    private static final long T;
    private static final Map W;

    public kI() {
        long l;
        long l10 = l = T ^ 0x18FA79A65A10L;
        long l11 = l10 ^ 0x66A672A7FB59L;
        int n = (int)(l11 >>> 48);
        int n10 = (int)(l11 << 16 >>> 32);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x5E26DC3D6C1BL;
        long l13 = l10 ^ 0x1EEC6C10EF38L;
        super((short)n, n10, n11, "Armor", "Shows your current Armor", 100.0, 24.0);
        this.K = new BooleanOption("Bar", false, "Show durability as bar");
        this.L = new BooleanOption("Text", true, "Show durability as text");
        this.M = new BooleanOption("Percentage", true, l13, "Show armor durability as a percentage", (Option)this.L);
        this.N = new BooleanOption("Dynamic", true, l13, "Dynamic text color", (Option)this.L);
        this.O = new rt_(l12, "Text", qx_.Q, "Text color", (Option)this.L);
        this.P = new BooleanOption("Shadow", false, "Text shadow");
        this.Q = new BooleanOption("DrawBackground", false, "Draw background, like on other HUD modules", nM.x.aa::a);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        long l12;
        block43: {
            l12 = (Long)objectArray[0];
            GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
            long l13 = l12;
            long l14 = l13 ^ 0x7ACA768BE17EL;
            long l15 = l13 ^ 0x180570883A4CL;
            l11 = l13 ^ 0x5365FB689E5CL;
            long l16 = l13 ^ 0x4F8AE232CF39L;
            l10 = l13 ^ 0x3100047F9BE1L;
            long l17 = l13 ^ 0x7C1ABD30C0C1L;
            long l18 = l13 ^ 0x7710099FE2C7L;
            l = l13 ^ 0x14B04C0ED353L;
            long l19 = l13 ^ 0x28225A1F5402L;
            long l20 = l13 ^ 0x39A435560A42L;
            long l21 = l13 ^ 0xF9921FFBFBCL;
            CallSite callSite = StringDecryptor.a("r", (long)-8943191425606346266L, (long)l12);
            if (kI.l.player.isSpectator()) {
                return;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = this.K.a() != false ? 28.0 : 24.0;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-8998889138698315926L, (long)l12);
            int n = 3;
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l17;
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l17;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = q6.a(objectArray4).c(new Object[0]) * 0.6;
            q6.a(objectArray3).m(objectArray5);
            for (EquipmentSlot equipmentSlot : S) {
                boolean bl;
                ItemStack itemStack = kI.l.player.getItemBySlot(equipmentSlot);
                if (itemStack == null) continue;
                try {
                    bl = itemStack.isEmpty();
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (bl) continue;
                if (this.L.a().booleanValue()) {
                    Object[] objectArray6 = new Object[2];
                    objectArray6[1] = itemStack;
                    objectArray6[0] = l16;
                    String string = String.valueOf((int)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)-9030436645837503637L, (long)l12));
                    Object[] objectArray7 = new Object[1];
                    objectArray7[0] = l17;
                    Object[] objectArray8 = new Object[1];
                    objectArray8[0] = l;
                    Object[] objectArray9 = new Object[1];
                    objectArray9[0] = l17;
                    Object[] objectArray10 = new Object[2];
                    objectArray10[1] = string;
                    objectArray10[0] = l14;
                    Object[] objectArray11 = new Object[1];
                    objectArray11[0] = l10;
                    Object[] objectArray12 = new Object[2];
                    objectArray12[1] = l19;
                    objectArray12[0] = itemStack;
                    Object[] objectArray13 = new Object[6];
                    objectArray13[5] = (boolean)this.P.a();
                    objectArray13[4] = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray12, (long)-9071816483759919453L, (long)l12);
                    objectArray13[3] = (double)((int)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray11, (long)-9061550572622596681L, (long)l12));
                    objectArray13[2] = (double)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)-9129062782000685416L, (long)l12) + (double)n + 8.0 - q6.a(objectArray9).f(objectArray10) / 2.0);
                    objectArray13[1] = string;
                    objectArray13[0] = l20;
                    q6.a(objectArray7).i(objectArray13);
                }
                Object[] objectArray14 = new Object[1];
                objectArray14[0] = l;
                Object[] objectArray15 = new Object[1];
                objectArray15[0] = l10;
                Object[] objectArray16 = new Object[7];
                objectArray16[6] = (boolean)this.K.a();
                objectArray16[5] = Float.valueOf((float)(this.x.a(new Object[0]) * nM.x.A.a(new Object[0])));
                objectArray16[4] = l18;
                objectArray16[3] = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray15, (long)-9061550572622596681L, (long)l12) + 8;
                objectArray16[2] = (int)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray14, (long)-9129062782000685416L, (long)l12) + (double)n);
                objectArray16[1] = itemStack;
                objectArray16[0] = guiGraphicsExtractor;
                qe_.b(objectArray16);
                n += (int)(20.0 * (this.x.a(new Object[0]) * nM.x.A.a(new Object[0])));
            }
            Object[] objectArray17 = new Object[1];
            objectArray17[0] = (double)n;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray17, (long)-9086459215521021660L, (long)l12);
            try {
                if (!nM.x.ac.a().booleanValue()) break block43;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            boolean bl = this.y.a();
            if (!bl) break block43;
            boolean bl2 = this.Q.a();
            if (!bl2) break block43;
            boolean bl3 = nM.x.aa.a();
            if (!bl3) break block43;
            Object[] objectArray18 = new Object[1];
            objectArray18[0] = l;
            Object[] objectArray19 = new Object[1];
            objectArray19[0] = l10;
            Object[] objectArray20 = new Object[1];
            objectArray20[0] = l15;
            Object[] objectArray21 = new Object[7];
            objectArray21[6] = l21;
            objectArray21[5] = Float.valueOf(1.0f);
            objectArray21[4] = qx_.a.b.a(objectArray20);
            objectArray21[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)l12);
            objectArray21[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)l12);
            objectArray21[1] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray19, (long)-9061550572622596681L, (long)l12);
            objectArray21[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray18, (long)-9129062782000685416L, (long)l12);
            qb_.a.r(objectArray21);
        }
        if (this.y.a() == false) return;
        if (this.Q.a() == false) return;
        if (nM.x.aa.a() == false) return;
        Object[] objectArray22 = new Object[1];
        objectArray22[0] = l;
        Object[] objectArray23 = new Object[1];
        objectArray23[0] = l10;
        Object[] objectArray24 = new Object[6];
        objectArray24[5] = nM.x.ab.a(new Object[0]);
        objectArray24[4] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)l12);
        objectArray24[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)l12);
        objectArray24[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray23, (long)-9061550572622596681L, (long)l12);
        objectArray24[1] = l11;
        objectArray24[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray22, (long)-9129062782000685416L, (long)l12);
        qj_.g(objectArray24);
    }

    private qv_ a(Object[] objectArray) {
        kI kI2;
        block2: {
            block3: {
                ItemStack itemStack = (ItemStack)objectArray[0];
                long l = (Long)objectArray[1];
                long l10 = (l = T ^ l) ^ 0x7CC338BBC6FEL;
                CallSite callSite = StringDecryptor.a("r", (long)8652960240008684048L, (long)l);
                kI2 = this;
                if (callSite == null) break block2;
                if (!kI2.N.a().booleanValue()) break block3;
                int n = itemStack.getItem().getBarColor(itemStack);
                return new qv_(new qt_(n >> 16 & 0xFF, n >> 8 & 0xFF, n & 0xFF), 1.0f, l10, 1.0f);
            }
            kI2 = this;
        }
        return kI2.O.a(new Object[0]);
    }

    // removed duplicate method

    static {
        T = 56712446783476L;
        W = new HashMap(13);
        R = new kI();
        S = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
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

