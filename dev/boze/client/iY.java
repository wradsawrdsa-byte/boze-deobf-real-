/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client;

import dev.boze.client.ChatUtility;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dF;
import dev.boze.client.dv_;
import dev.boze.client.ei_;
import dev.boze.client.hS;
import dev.boze.client.iK;
import dev.boze.client.i__;
import dev.boze.client.k4;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.rR;
import dev.boze.client.sK;
import dev.boze.client.sQ;
import dev.boze.client.sY;
import dev.boze.client.ub_;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvents;
import org.lwjgl.glfw.GLFW;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class iY
extends iK {
    private final rR r;
    private final ArrayList s;
    private static final long t = 27289335326445L;
    private static final Map w = new HashMap(13);

    public iY(rR rR2, long l) {
        long l10 = (l = t ^ l) ^ 0x734136326530L;
        super(l10, rR2.a, i__.TextAddClose, 0.1, 0.4);
        this.r = rR2;
        this.s = new ArrayList(rR2.n);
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
        String string2 = string.substring(string.lastIndexOf(46) + 1);
        boolean bl = string.equals(this.r.b(new Object[0]));
        double d12 = d;
        double d13 = d9;
        double d14 = d10;
        double d15 = d11;
        int n10 = 15;
        double d16 = StringDecryptor.a("r", (Object)new Object[0], (long)5582193954810802048L, (long)l) != false ? hS.a * 2.0 : 0.0;
        CallSite callSite = bl ? StringDecryptor.a("r", (Object)new Object[0], (long)5639310877211226353L, (long)l) : StringDecryptor.a("r", (Object)new Object[0], (long)5716134711965295032L, (long)l);
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = callSite;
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

    @Override
    public void q(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        ((Integer)objectArray[1]).intValue();
        double d = (Double)objectArray[2];
        double d9 = (Double)objectArray[3];
        double d10 = (Double)objectArray[4];
        ((Long)objectArray[5]).longValue();
        double d11 = (Double)objectArray[6];
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        ((Integer)objectArray[2]).intValue();
        double d = (Double)objectArray[3];
        double d9 = (Double)objectArray[4];
        double d10 = (Double)objectArray[5];
        double d11 = (Double)objectArray[6];
        double d12 = (Double)objectArray[7];
        double d13 = (Double)objectArray[8];
        long l10 = l;
        long l11 = l10 ^ 0x1E533E343B9FL;
        long l12 = l10 ^ 0x6B724D7CFD50L;
        long l13 = l10 ^ 0x6E5CFEFDD33FL;
        long l14 = l10 ^ 0x3E08CD16DC04L;
        long l15 = l10 ^ 0x28FC5E8FCD65L;
        long l16 = l10 ^ 0x25A415951BE2L;
        String string = (String)this.s.get(n);
        CallSite callSite = StringDecryptor.a("r", (long)-923516956716620968L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l16;
        double d14 = d + d10 - hS.a * 6.0 - dv_.DELETE.a(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l16;
        double d15 = d14 - hS.a * 6.0 - dv_.SHARE.a(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l14;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l16;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l14;
        Object[] objectArray7 = new Object[7];
        objectArray7[6] = dv_.DELETE.b(objectArray6);
        objectArray7[5] = dv_.DELETE.a(objectArray5);
        objectArray7[4] = l11;
        objectArray7[3] = d9 + d11 * 0.5 - dv_.DELETE.b(objectArray4) * 0.5;
        objectArray7[2] = d14;
        objectArray7[1] = d13;
        objectArray7[0] = d12;
        boolean bl = iY.e(objectArray7);
        if (callSite == false) {
            block17: {
                try {
                    if (!bl) break block17;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray8 = new Object[2];
                objectArray8[1] = string;
                objectArray8[0] = l13;
                return this.h(objectArray8);
            }
            Object[] objectArray9 = new Object[1];
            objectArray9[0] = l14;
            Object[] objectArray10 = new Object[1];
            objectArray10[0] = l16;
            Object[] objectArray11 = new Object[1];
            objectArray11[0] = l14;
            Object[] objectArray12 = new Object[7];
            objectArray12[6] = dv_.SHARE.b(objectArray11);
            objectArray12[5] = dv_.SHARE.a(objectArray10);
            objectArray12[4] = l11;
            objectArray12[3] = d9 + d11 * 0.5 - dv_.SHARE.b(objectArray9) * 0.5;
            objectArray12[2] = d15;
            objectArray12[1] = d13;
            objectArray12[0] = d12;
            bl = iY.e(objectArray12);
        }
        if (callSite == false) {
            block18: {
                try {
                    if (!bl) break block18;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray13 = new Object[2];
                objectArray13[1] = l12;
                objectArray13[0] = string;
                this.t(objectArray13);
                return true;
            }
            bl = string.equals(this.r.b(new Object[0]));
        }
        if (callSite != false) return bl;
        try {
            if (bl) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray14 = new Object[3];
        objectArray14[2] = string;
        objectArray14[1] = this.r;
        objectArray14[0] = l15;
        sY.b(objectArray14);
        this.r.d(new Object[]{string});
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean h(Object[] objectArray) {
        String string;
        block5: {
            long l = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = t ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)5115373075705468554L, (long)l);
            boolean bl = string.equals(this.r.b(new Object[0]));
            if (callSite != false) return bl;
            if (!bl) break block5;
            return false;
        }
        this.s.remove(string);
        this.r.n.remove(string);
        String string2 = string;
        ub_.b(new Object[]{() -> {
            long l = t ^ 0x483BB2A240CAL;
            long l10 = l ^ 0x260337E1D8C4L;
            Object[] objectArray = new Object[3];
            objectArray[2] = dF.PROFILE;
            objectArray[1] = string2;
            objectArray[0] = l10;
            sQ.g(objectArray);
        }});
        return true;
    }

    private void t(Object[] objectArray) {
        String string = (String)objectArray[0];
        ((Long)objectArray[1]).longValue();
        String string2 = string.substring(string.lastIndexOf(46) + 1);
        String string3 = string;
        String string4 = string2;
        iY iY2 = this;
        ub_.b(new Object[]{() -> iY2.lambda$shareProfile$0(string4, string3)});
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void u(Object[] objectArray) {
        block15: {
            boolean bl;
            CallSite callSite;
            long l;
            long l10;
            String string;
            block18: {
                long l11;
                block19: {
                    block17: {
                        String string2;
                        block16: {
                            string = (String)objectArray[0];
                            long l12 = (Long)objectArray[1];
                            long l13 = l12 = t ^ l12;
                            l10 = l13 ^ 0x6C5FC47B9033L;
                            l11 = l13 ^ 0x33C369658F99L;
                            l = l13 ^ 0x428E77B7E772L;
                            callSite = StringDecryptor.a("r", (long)-642599174511974558L, (long)l12);
                            string2 = string;
                            if (callSite != false) break block16;
                            if (string2 == null) break block17;
                            string2 = string;
                        }
                        bl = string2.isEmpty();
                        if (callSite != false) break block18;
                        if (!bl) break block19;
                    }
                    return;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l11;
                objectArray2[0] = string;
                bl = sY.a(objectArray2);
            }
            if (!bl) {
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l10;
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = "Invalid config name. " + sY.a(objectArray3);
                objectArray4[0] = l;
                this.w(objectArray4);
                return;
            }
            String string3 = this.r.o + string;
            boolean bl2 = this.s.contains(string3);
            if (callSite == false) {
                try {
                    if (bl2) break block15;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.s.add(string3);
                this.s.sort(String.CASE_INSENSITIVE_ORDER);
                bl2 = this.r.n.add(string3);
            }
            this.r.d(new Object[]{string3});
            this.p = "";
            String string4 = string3;
            iY iY2 = this;
            ub_.b(new Object[]{() -> {
                long l = t ^ 0x2C507771F294L;
                long l10 = l ^ 0x3B0087803167L;
                Object[] objectArray = new Object[4];
                objectArray[3] = string4;
                objectArray[2] = this.r;
                objectArray[1] = l10;
                objectArray[0] = true;
                sY.c(objectArray);
            }});
            iY.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
        }
    }

    @Override
    public void r(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x7BC65CC2AE85L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = this.p;
        this.u(objectArray2);
    }

    @Override
    public boolean d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        int n10 = (Integer)objectArray[2];
        int n11 = (Integer)objectArray[3];
        long l10 = l ^ 0L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = n11;
        objectArray2[2] = n10;
        objectArray2[1] = n;
        objectArray2[0] = l10;
        return super.d(objectArray2);
    }

    @Override
    // removed duplicate method

    private void v(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l10 = (l = t ^ l) ^ 0xCDF2E180B3CL;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = new Object[0];
        objectArray2[2] = string;
        objectArray2[1] = "Configs - " + this.a;
        objectArray2[0] = l10;
        ChatUtility.d(objectArray2);
    }

    private void w(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l10 = (l = t ^ l) ^ 0x5A23F603C09DL;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = new Object[0];
        objectArray2[2] = string;
        objectArray2[1] = "Configs - " + this.a;
        objectArray2[0] = l10;
        ChatUtility.i(objectArray2);
    }

    /*
     * Unable to fully structure code
     */
    private /* synthetic */ void lambda$shareProfile$0(String var1_1, String var2_2) {
        block14: {
            block13: {
                v0 = var3_3 = iY.t ^ 116052304248910L;
                var5_4 = v0 ^ 46198979979588L;
                var7_5 = v0 ^ 104397731737520L;
                var9_6 = v0 ^ 136134535941174L;
                var11_7 = v0 ^ 42640872158896L;
                var13_8 = v0 ^ 121526305338336L;
                var15_9 = iK.c();
                var16_10 = new CompoundTag();
                var16_10.putString("name", var1_1);
                var16_10.putString("prefix", this.r.o);
                var16_10.putString("version", ei_.a);
                var16_10.putLong("timestamp", System.currentTimeMillis());
                v1 = new Object[3];
                v1[2] = dF.PROFILE;
                v1[1] = var2_2;
                v1[0] = var9_6;
                var17_12 = sQ.a(v1);
                var18_13 = new CompoundTag();
                var18_13.put("v2.info", var16_10);
                var18_13.put("v2.profile", var17_12);
                v2 = new Object[4];
                v2[3] = "CF";
                v2[2] = var18_13;
                v2[1] = var2_2;
                v2[0] = var5_4;
                var19_14 = sQ.a(v2);
                if (!var15_9) { /* pseudo: GOTO lbl65 */ }
                {
                    if (true) { // pseudo catch (Exception v3)
                        throw iY.a((Exception)v3);
                    }
                }
                if (var19_14 != null) {
                    break block13;
                }
                // pseudo: GOTO lbl54
            }
            try {
                try {
                    block15: {
                        if (!var19_14.isEmpty()) { /* pseudo: GOTO lbl68 */ }
                        break block15;
                        if (true) { // pseudo catch (Exception v4)
                            throw iY.a((Exception)v4);
                        }
                    }
                    v5 = new Object[2];
                    v5[1] = "Error sharing config: " + var1_1;
                    v5[0] = var13_8;
                    this.w(v5);
                }
                catch (Exception v6) {
                    throw iY.a((Exception)v6);
                }
lbl65:
                // 2 sources

                try {
                    if (var15_9) break block14;
lbl68:
                    // 2 sources

                    v7 = new Object[2];
                    v7[1] = "Config shared: " + var1_1;
                    v7[0] = var7_5;
                    this.v(v7);
                    v8 = new Object[2];
                    v8[1] = "Use command to load: " + k4.c(new Object[0]) + "load " + var19_14;
                    v8[0] = var7_5;
                    this.v(v8);
                    GLFW.glfwSetClipboardString((long)iY.l.getWindow().handle(), (CharSequence)var19_14);
                }
                catch (Exception v9) {
                    throw iY.a((Exception)v9);
                }
            }
            catch (Exception var16_11) {
                v10 = new Object[2];
                v10[1] = "Error sharing config: " + var1_1;
                v10[0] = var13_8;
                this.w(v10);
                v11 = new Object[2];
                v11[1] = var11_7;
                v11[0] = var16_11;
                sK.a(v11);
            }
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

