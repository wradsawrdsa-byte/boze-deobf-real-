/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.dv_;
import dev.boze.client.hS;
import dev.boze.client.iK;
import dev.boze.client.i__;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.rC;
import dev.boze.client.th_;
import dev.boze.client.uT;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.function.IntConsumer;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;
import org.lwjgl.glfw.GLFW;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class iT
extends iK {
    private final rC r;
    private final ArrayList s;
    private static final long t = 118706467971183L;
    private static final Map w = new HashMap(13);

    public iT(long l, rC rC2) {
        long l10 = (l = t ^ l) ^ 0x54490DF04FC5L;
        super(l10, rC2.a, i__.TextAddClose, 0.1, 0.4);
        this.r = rC2;
        this.p = "";
        this.s = new ArrayList(rC2.a(new Object[0]));
    }

    @Override
    public int a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.s.size();
    }

    private int b(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        return this.s.size() - 1 - n;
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
        uT uT2 = (uT)this.s.get(this.b(new Object[]{n}));
        String string = uT2.a();
        double d12 = d;
        double d13 = d9;
        double d14 = d10;
        double d15 = d11;
        int n10 = 15;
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
        objectArray6[0] = string;
        q6.a(objectArray3).j(objectArray6);
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l17;
        double d17 = d + d10 - hS.a * 6.0 - dv_.PLAYERS_REMOVE.a(objectArray7);
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l16;
        Object[] objectArray9 = new Object[4];
        objectArray9[3] = StringDecryptor.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray9[2] = l13;
        objectArray9[1] = d9 + d11 * 0.5 - dv_.PLAYERS_REMOVE.b(objectArray8) * 0.5;
        objectArray9[0] = d17;
        dv_.PLAYERS_REMOVE.a(objectArray9);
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
        long l12 = l10 ^ 0x3E08CD16DC04L;
        long l13 = l10 ^ 0x25A415951BE2L;
        int n10 = this.b(new Object[]{n});
        CallSite callSite = StringDecryptor.a("r", (long)-923516956716620968L, (long)l);
        uT uT2 = (uT)this.s.get(n10);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l13;
        double d14 = d + d10 - hS.a * 6.0 - dv_.PLAYERS_REMOVE.a(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l12;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l13;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l12;
        Object[] objectArray6 = new Object[7];
        objectArray6[6] = dv_.PLAYERS_REMOVE.b(objectArray5);
        objectArray6[5] = dv_.PLAYERS_REMOVE.a(objectArray4);
        objectArray6[4] = l11;
        objectArray6[3] = d9 + d11 * 0.5 - dv_.PLAYERS_REMOVE.b(objectArray3) * 0.5;
        objectArray6[2] = d14;
        objectArray6[1] = d13;
        objectArray6[0] = d12;
        boolean bl = iT.e(objectArray6);
        if (callSite != false) return bl;
        try {
            if (!bl) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        this.s.remove(n10);
        this.r.a(new Object[0]).remove(n10);
        iT.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
        return true;
    }

    @Override
    public void r(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x3E29B8EEE3B5L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = this.p;
        this.t(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void t(Object[] objectArray) {
        block11: {
            CallSite callSite;
            String string;
            block14: {
                block13: {
                    String string2;
                    block12: {
                        string = (String)objectArray[0];
                        long l = (Long)objectArray[1];
                        l = t ^ l;
                        callSite = StringDecryptor.a("r", (long)-260164349233881437L, (long)l);
                        string2 = string;
                        if (callSite == false) break block12;
                        if (string2 == null) break block13;
                        string2 = string;
                    }
                    if (!string2.isEmpty()) break block14;
                }
                return;
            }
            uT uT2 = new uT(string);
            boolean bl = this.s.contains(uT2);
            if (callSite != false) {
                try {
                    if (bl) break block11;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.s.add(uT2);
                bl = this.r.a(new Object[0]).add(uT2);
            }
            this.p = "";
            l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean d(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object[] v3 = new Object[0];
        Object[] v4 = new Object[0];
        Object[] v5 = new Object[0];
        long var11_8 = 0L;
        Object var13_9 = null;
        Object var14_10 = null;
        Object var14_11 = null;
        Object var2_4 = null;
        Object var3_5 = null;
        Object var4_3 = null;
        long var5_2 = 0L;
        long var7_6 = 0L;
        long var9_7 = 0L;
        block18: {
            var5_2 = (Long)var1_1[0];
            var4_3 = (Integer)var1_1[1];
            var2_4 = (Integer)var1_1[2];
            var3_5 = (Integer)var1_1[3];
            v0 = var5_2;
            var7_6 = v0 ^ 103140485781379L;
            var9_7 = v0 ^ 0L;
            var11_8 = v0 ^ 90755071240342L;
            var13_9 = StringDecryptor.a("r", (long)-5449908877430201303L, (long)var5_2);
            if (var4_3 != 259 || this.p.length() <= 0) { /* pseudo: GOTO lbl_1000 */ }
            this.p = this.p.substring(0, this.p.length() - 1);
            break block18;
lbl_1000:
            // 1 sources

            {
                v1 = var4_3;
            }
            {
                if (v1 != 257) { /* pseudo: GOTO lbl_1000 */ }
            }
            try {
                if (this.p.length() <= 0) break block18;
                v2 = this;
            }
            catch (Exception var14_11) {
                // empty catch block
                break block18;
            }
            v3 = new Object[2];
            v3[1] = var11_8;
            v3[0] = this.p;
            v2.t(v3);
            break block18;
lbl_1000:
            // 1 sources

            {
                if (var4_3 != 86) break block18;
                v4 = new Object[2];
                v4[1] = var7_6;
                v4[0] = 341;
                if (!th_.a(v4) || (var14_10 = GLFW.glfwGetClipboardString((long)iT.l.getWindow().handle())) == null || var14_10.isEmpty()) break block18;
                // pseudo: var14_10.chars().forEach((IntConsumer)LambdaMetafactory.metafactory(null, null, null, (I)V, lambda$keyPressed$0(int ), (I)V)((iT)this));
            }
        }
        v5 = new Object[4];
        v5[3] = var3_5;
        v5[2] = var2_4;
        v5[1] = var4_3;
        v5[0] = var9_7;
        return super.d(v5);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$keyPressed$0(int var1_1) {
        v0 = var2_2 = iT.t ^ 118892095129400L;
        var4_3 = v0 ^ 102933102664274L;
        var6_4 = v0 ^ 8509106437819L;
        var9_5 = (char)var1_1;
        var8_6 = iK.c();
        try {
            v1 = var9_5;
        }
        catch (MatchException v2) {
            try {
                throw iT.a((Exception)v2);
            }
            catch (MatchException v3) {
                try {
                    throw iT.a((Exception)v3);
                }
                catch (MatchException v4) {
                    throw iT.a((Exception)v4);
                }
            }
        }
        {
            if (v1 != '\n') { /* pseudo: GOTO lbl35 */ }
            if (this.p.length() <= 0) return;
        }
        try {
            v5 = new Object[2];
            v5[1] = var6_4;
            v5[0] = this.p;
            this.t(v5);
            return;
lbl35:
            // 1 sources

            v6 = new Object[2];
            v6[1] = (int)var9_5;
            v6[0] = var4_3;
            this.d(v6);
            return;
        }
        catch (MatchException v7) {
            throw iT.a((Exception)v7);
        }
    }
}

