/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client;

import dev.boze.client.ChatUtility;
import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dF;
import dev.boze.client.dv_;
import dev.boze.client.hS;
import dev.boze.client.iK;
import dev.boze.client.i__;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.sQ;
import dev.boze.client.sS;
import dev.boze.client.sV;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvents;
import org.lwjgl.glfw.GLFW;

public class iR
extends iK {
    private final Module r;
    private final ArrayList s;
    private static final long t = 35214086717452L;
    private static final Map w = new HashMap(13);
    private static final long x;

    public iR(long l, Module module) {
        long l10 = l = t ^ l;
        long l11 = l10 ^ 0x7981FBDEECE7L;
        long l12 = l10 ^ 0x426DCCA422D7L;
        super(l12, module.a(), i__.TextAddClose, 0.1, 0.4);
        this.r = module;
        Object[] objectArray = new Object[2];
        objectArray[1] = l11;
        objectArray[0] = dF.CONFIG;
        Module module2 = module;
        this.s = new ArrayList(Arrays.asList(sQ.a(objectArray)).stream().filter(string -> string.endsWith(module.c)).collect(Collectors.toList()));
        this.s.sort(String.CASE_INSENSITIVE_ORDER);
    }

    @Override
    public int a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.s.size();
    }

    @Override
    public void p(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        int n = (Integer)objectArray[1];
        double d = (Double)objectArray[2];
        double d9 = (Double)objectArray[3];
        long l = (Long)objectArray[4];
        double d10 = (Double)objectArray[5];
        double d11 = (Double)objectArray[6];
        long l10 = l;
        long l11 = l10 ^ 0x465C03A5837DL;
        long l12 = l10 ^ 0x59CD6645D7BDL;
        long l13 = l10 ^ 0x5B6E57618F9AL;
        long l14 = l10 ^ 0x162F118A0CFAL;
        long l15 = l10 ^ 0x5921D018F96BL;
        long l16 = l10 ^ 0x2AF8B22D6053L;
        long l17 = l10 ^ 0x31546AAEA7B5L;
        String string = (String)this.s.get(n);
        String string2 = string.substring(0, string.length() - this.r.c.length() - 1);
        double d12 = d;
        double d13 = d9;
        double d14 = d10;
        double d15 = d11;
        int n10 = (int)x;
        double d16 = StringDecryptor.a("r", (Object)new Object[0], (long)5582193954810802048L, (long)l) != false ? hS.a * 2.0 : 0.0;
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = StringDecryptor.a("r", (Object)new Object[0], (long)5716134711965295032L, (long)l);
        objectArray2[6] = l12;
        objectArray2[5] = d16;
        objectArray2[4] = n10;
        objectArray2[3] = d15;
        objectArray2[2] = d14;
        objectArray2[1] = d13;
        objectArray2[0] = d12;
        qj_.n(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l14;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l14;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l11;
        Object[] objectArray6 = new Object[5];
        objectArray6[4] = l15;
        objectArray6[3] = StringDecryptor.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray6[2] = d9 + d11 * 0.5 - q6.a(objectArray4).h(objectArray5) * 0.5;
        objectArray6[1] = d + hS.a * 6.0;
        objectArray6[0] = string2;
        q6.a(objectArray3).j(objectArray6);
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l17;
        double d17 = d + d10 - hS.a * 6.0 - dv_.DELETE.a(objectArray7);
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l16;
        Object[] objectArray9 = new Object[4];
        objectArray9[3] = StringDecryptor.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray9[2] = l13;
        objectArray9[1] = d9 + d11 * 0.5 - dv_.DELETE.b(objectArray8) * 0.5;
        objectArray9[0] = d17;
        dv_.DELETE.a(objectArray9);
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l17;
        double d18 = d17 - hS.a * 6.0 - dv_.SHARE.a(objectArray10);
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l16;
        Object[] objectArray12 = new Object[4];
        objectArray12[3] = StringDecryptor.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray12[2] = l13;
        objectArray12[1] = d9 + d11 * 0.5 - dv_.SHARE.b(objectArray11) * 0.5;
        objectArray12[0] = d18;
        dv_.SHARE.a(objectArray12);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] objectArray) {
        String string;
        long l;
        block12: {
            int n = (Integer)objectArray[0];
            long l10 = (Long)objectArray[1];
            ((Integer)objectArray[2]).intValue();
            double d = (Double)objectArray[3];
            double d9 = (Double)objectArray[4];
            double d10 = (Double)objectArray[5];
            double d11 = (Double)objectArray[6];
            double d12 = (Double)objectArray[7];
            double d13 = (Double)objectArray[8];
            long l11 = l10;
            l = l11 ^ 0x2B187003A202L;
            long l12 = l11 ^ 0x1E533E343B9FL;
            long l13 = l11 ^ 0x3E08CD16DC04L;
            long l14 = l11 ^ 0x25A415951BE2L;
            long l15 = l11 ^ 0x3BB17898E8DFL;
            long l16 = l11 ^ 0x10D04DCA7B2BL;
            string = (String)this.s.get(n);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l14;
            double d14 = d + d10 - hS.a * 6.0 - dv_.DELETE.a(objectArray2);
            CallSite callSite = StringDecryptor.a("r", (long)-870454340253413077L, (long)l10);
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l14;
            double d15 = d14 - hS.a * 6.0 - dv_.SHARE.a(objectArray3);
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l13;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l14;
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l13;
            Object[] objectArray7 = new Object[7];
            objectArray7[6] = dv_.DELETE.b(objectArray6);
            objectArray7[5] = dv_.DELETE.a(objectArray5);
            objectArray7[4] = l12;
            objectArray7[3] = d9 + d11 * 0.5 - dv_.DELETE.b(objectArray4) * 0.5;
            objectArray7[2] = d14;
            objectArray7[1] = d13;
            objectArray7[0] = d12;
            boolean bl = iR.e(objectArray7);
            if (callSite != false) {
                block11: {
                    try {
                        if (!bl) break block11;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray8 = new Object[2];
                    objectArray8[1] = string;
                    objectArray8[0] = l15;
                    this.t(objectArray8);
                    return true;
                }
                Object[] objectArray9 = new Object[1];
                objectArray9[0] = l13;
                Object[] objectArray10 = new Object[1];
                objectArray10[0] = l14;
                Object[] objectArray11 = new Object[1];
                objectArray11[0] = l13;
                Object[] objectArray12 = new Object[7];
                objectArray12[6] = dv_.SHARE.b(objectArray11);
                objectArray12[5] = dv_.SHARE.a(objectArray10);
                objectArray12[4] = l12;
                objectArray12[3] = d9 + d11 * 0.5 - dv_.SHARE.b(objectArray9) * 0.5;
                objectArray12[2] = d15;
                objectArray12[1] = d13;
                objectArray12[0] = d12;
                bl = iR.e(objectArray12);
            }
            if (callSite == false) return bl;
            try {
                if (!bl) break block12;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray13 = new Object[2];
            objectArray13[1] = string;
            objectArray13[0] = l16;
            this.u(objectArray13);
            return true;
        }
        Object[] objectArray14 = new Object[2];
        objectArray14[1] = l;
        objectArray14[0] = string;
        this.v(objectArray14);
        return true;
    }

    private void t(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l10 = (l = t ^ l) ^ 0x3546F9CBA03BL;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = dF.CONFIG;
        objectArray2[1] = string;
        objectArray2[0] = l10;
        sQ.g(objectArray2);
        this.s.remove(string);
        iR.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void u(Object[] objectArray) {
        block13: {
            long l;
            String string;
            block12: {
                long l10 = (Long)objectArray[0];
                string = (String)objectArray[1];
                long l11 = l10 = t ^ l10;
                long l12 = l11 ^ 0x3397484E02CBL;
                l = l11 ^ 0x1D8C3CEEDAEBL;
                long l13 = l11 ^ 0x6BE759052F78L;
                long l14 = l11 ^ 0x62438B2C67B9L;
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = dF.CONFIG;
                objectArray2[1] = string;
                objectArray2[0] = l14;
                CompoundTag compoundTag = sQ.a(objectArray2);
                compoundTag.putString("ConfigName", string);
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = "PS";
                objectArray3[2] = compoundTag;
                objectArray3[1] = string;
                objectArray3[0] = l12;
                String string2 = sQ.a(objectArray3);
                CallSite callSite = StringDecryptor.a("r", (long)-3977603482217305588L, (long)l10);
                try {
                    if (string2 == null) break block12;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                String string3 = string2;
                if (string3.isEmpty()) break block12;
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = l13;
                objectArray4[1] = new Object[0];
                objectArray4[0] = "Preset " + string + " has been shared with code " + string2;
                ChatUtility.c(objectArray4);
                Object[] objectArray5 = new Object[3];
                objectArray5[2] = l13;
                objectArray5[1] = new Object[0];
                objectArray5[0] = "Load it using the command " + (String)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)-3764017644748568588L, (long)l10)) + "load " + string2;
                ChatUtility.c(objectArray5);
                GLFW.glfwSetClipboardString((long)iR.l.getWindow().handle(), (CharSequence)string2);
                break block13;
            }
            Object[] objectArray6 = new Object[3];
            objectArray6[2] = new Object[0];
            objectArray6[1] = l;
            objectArray6[0] = "Error sharing preset: " + string;
            ChatUtility.h(objectArray6);
        }
        l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void v(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l = t ^ l;
        long l11 = l10 ^ 0x598BB6E5BE90L;
        long l12 = l10 ^ 0x7E2C5A6D0B5L;
        long l13 = l10 ^ 0x2159D138677BL;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = dF.CONFIG;
        objectArray2[1] = string;
        objectArray2[0] = l11;
        CompoundTag compoundTag = sQ.a(objectArray2);
        CallSite callSite = StringDecryptor.a("r", (long)1234277831991214422L, (long)l);
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = compoundTag;
        objectArray3[2] = string;
        objectArray3[1] = l12;
        objectArray3[0] = this.r;
        if (!sV.e(objectArray3)) {
            return;
        }
        if (compoundTag.getCompound("v2.data").isPresent()) {
            CompoundTag compoundTag2 = compoundTag.getCompound("v2.data").get();
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = l13;
            objectArray4[1] = compoundTag2;
            objectArray4[0] = this.r;
            sS.a(objectArray4);
        } else {
            StringDecryptor.a("\u00fd", (Object)this.r, (Object)compoundTag, (long)1292666192444172293L, (long)l);
        }
        iR.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
    }

    @Override
    public void r(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x34DDC65A8FE0L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = this.p;
        this.w(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void w(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = t ^ l) ^ 0x4F84B49CFC83L;
        CallSite callSite = StringDecryptor.a("r", (long)-1128726875623943531L, (long)l);
        Object object = string;
        if (callSite != false) {
            if (object == null) return;
            object = string;
        }
        if (callSite != false) {
            try {
                if (((String)object).isEmpty()) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            object = string + "." + this.r.c;
        }
        String string2 = object;
        boolean bl = this.s.contains(string2);
        if (callSite != false) {
            try {
                if (bl) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = this.s.add(string2);
        }
        this.s.sort(String.CASE_INSENSITIVE_ORDER);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = string;
        objectArray2[1] = l10;
        objectArray2[0] = this.r;
        sS.b(objectArray2);
        this.p = "";
        iR.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = t ^ 0x1D58D0831B45L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 8165318730085182991L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                x = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String b(byte[] byArray) {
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

