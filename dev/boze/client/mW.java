/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.b8;
import dev.boze.client.gC;
import dev.boze.client.lb_;
import dev.boze.client.rU;
import dev.boze.client.sQ;
import dev.boze.client.sR;
import java.io.File;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.FloatControl;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class mW
extends Module {
    public static final mW x;
    private final FloatOption y;
    private final rU z;
    private final BooleanOption A;
    private final rU B;
    public final rU C;
    public final rU D;
    public final rU E;
    public final rU F;
    private static final long G;
    private static final Map J;

    public mW() {
        long l;
        long l10 = l = G ^ 0x5B4C83259FD7L;
        long l11 = l10 ^ 0x1E042280F528L;
        long l12 = l10 ^ 0x68363B8D19DDL;
        super("SoundFX", "Plays custom sound effects\nSounds must be in .wav format\n", ModuleCategory.Misc, l12);
        this.y = new FloatOption("Volume", 2.5f, 0.1f, 5.0f, 0.1f, "Volume for sound effects");
        this.z = new rU("Kill", "", "Kill sound");
        this.A = new BooleanOption("PlayerOnly", false, "Only play the kill sound for players, not mobs", l11, () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = G ^ 0x2FF879AE51F9L;
                    String string = b8.b();
                    try {
                        if (this.z.b(new Object[0]).isEmpty()) break block2;
                    }
                    catch (MatchException matchException) {
                        throw mW.a((Exception)matchException);
                    }
                    bl = true;
                    break block3;
                }
                bl = false;
            }
            return bl;
        }, this.z);
        this.B = new rU("Shoot", "", "Bow shoot sound");
        this.C = new rU("Enable", "", "Module enable sound");
        this.D = new rU("Disable", "", "Module disable sound");
        this.E = new rU("VisualEnter", "", "Player entering visual range sound", () -> {
            boolean bl;
            long l = G ^ 0x5FDCB0BBACAEL;
            String string = b8.b();
            try {
                bl = lb_.x.m(new Object[0]);
            }
            catch (MatchException matchException) {
                try {
                    throw mW.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    throw mW.a((Exception)matchException2);
                }
            }
            {
                if (!bl) return false;
            }
            try {
                if (lb_.x.ag.a() == false) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw mW.a((Exception)matchException);
            }
        });
        this.F = new rU("VisualLeave", "", "Player leaving visual range sound", () -> {
            boolean bl;
            long l = G ^ 0xBBEC90830D2L;
            String string = b8.b();
            try {
                bl = lb_.x.m(new Object[0]);
            }
            catch (MatchException matchException) {
                try {
                    throw mW.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    throw mW.a((Exception)matchException2);
                }
            }
            {
                if (!bl) return false;
            }
            try {
                if (lb_.x.ah.a() == false) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw mW.a((Exception)matchException);
            }
        });
        this.p = true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void a(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        block11: {
            block12: {
                l11 = (Long)objectArray[0];
                boolean bl = (Boolean)objectArray[1];
                long l12 = l11 = G ^ l11;
                l10 = l12 ^ 0x2D9750754156L;
                l = l12 ^ 0x458261E504C0L;
                if (mW.l.player == null) {
                    return;
                }
                if (!bl) break block11;
                if (!this.C.b(new Object[0]).isEmpty()) break block12;
                return;
            }
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = l;
            objectArray2[2] = ".wav";
            objectArray2[1] = this.C.b(new Object[0]);
            objectArray2[0] = sQ.d;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l10;
            objectArray3[0] = sR.a(objectArray2);
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)122909852763825569L, (long)l11);
            return;
        }
        if (this.D.b(new Object[0]).isEmpty()) {
            return;
        }
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = l;
        objectArray4[2] = ".wav";
        objectArray4[1] = this.D.b(new Object[0]);
        objectArray4[0] = sQ.d;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l10;
        objectArray5[0] = sR.a(objectArray4);
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)122909852763825569L, (long)l11);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gC gC2) {
        long l;
        long l10;
        block19: {
            long l11;
            long l12 = l11 = G ^ 0x211E7EF9BF68L;
            l10 = l12 ^ 0x400BF613BD55L;
            l = l12 ^ 0x281EC783F8C3L;
            String string = b8.b();
            try {
                if (this.z.b(new Object[0]).isEmpty()) return;
            }
            catch (MatchException matchException) {
                try {
                    throw mW.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    try {
                        throw mW.a((Exception)matchException2);
                    }
                    catch (MatchException matchException3) {
                        try {
                            throw mW.a((Exception)matchException3);
                        }
                        catch (MatchException matchException4) {
                            try {
                                throw mW.a((Exception)matchException4);
                            }
                            catch (MatchException matchException5) {
                                throw mW.a((Exception)matchException5);
                            }
                        }
                    }
                }
            }
            {
                if (mW.l.level == null) return;
                if (!(gC2.a(new Object[0]) instanceof LivingEntity)) return;
            }
            boolean bl = this.A.a();
            try {
                if (!bl) break block19;
            }
            catch (MatchException matchException) {
                try {
                    throw mW.a((Exception)matchException);
                }
                catch (MatchException matchException6) {
                    throw mW.a((Exception)matchException6);
                }
            }
            {
                if (gC2.a(new Object[0]) instanceof Player) break block19;
                return;
            }
        }
        Object[] objectArray = new Object[4];
        objectArray[3] = l;
        objectArray[2] = ".wav";
        objectArray[1] = this.z.b(new Object[0]);
        objectArray[0] = sQ.d;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = sR.a(objectArray);
        this.c(objectArray2);
    }

    public void b(Object[] objectArray) {
        int n;
        long l;
        long l10;
        long l11;
        block3: {
            int n10;
            ItemStack itemStack;
            block4: {
                itemStack = (ItemStack)objectArray[0];
                l11 = (Long)objectArray[1];
                n10 = (Integer)objectArray[2];
                long l12 = l11 = G ^ l11;
                l10 = l12 ^ 0x26E06EC6C374L;
                l = l12 ^ 0x4EF55F5686E2L;
                CallSite callSite = StringDecryptor.a("r", (long)-9097552927021743215L, (long)l11);
                n = this.B.b(new Object[0]).isEmpty();
                if (callSite == null) break block3;
                if (n == 0) break block4;
                return;
            }
            double d = (double)BowItem.getPowerForTime(Items.BOW.getUseDuration(itemStack, mW.l.player) - n10) - 0.1;
            n = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
        }
        if (n < 0) {
            return;
        }
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = l;
        objectArray2[2] = ".wav";
        objectArray2[1] = this.B.b(new Object[0]);
        objectArray2[0] = sQ.d;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l10;
        objectArray3[0] = sR.a(objectArray2);
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-8964799152377452669L, (long)l11);
    }

    /*
     * Unable to fully structure code
     */
    public void c(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        long var2_3 = 0L;
        Object var4_2 = null;
        Object var5_4 = null;
        Object var5_5 = null;
        Object var6_6 = null;
        Object var7_7 = null;
        block6: {
            var4_2 = (File)var1_1[0];
            var2_3 = (Long)var1_1[1];
            var2_3 = mW.G ^ var2_3;
            if (var4_2 == null) { /* pseudo: GOTO lbl14 */ }
            {
                if (true) { // pseudo catch (Exception v0)
                    throw v0;
                }
            }
            v1 = var4_2;
            if (var2_3 <= 0L) { /* pseudo: GOTO lbl20 */ }
            if (v1.exists()) break block6;
lbl14:
            // 2 sources

            return;
        }
        try {
            v1 = var4_2;
lbl20:
            // 2 sources

            var5_4 = AudioSystem.getAudioInputStream(v1);
            var6_6 = AudioSystem.getClip();
            var6_6.open(var5_4);
            var7_7 = (FloatControl)var6_6.getControl(FloatControl.Type.MASTER_GAIN);
            var7_7.setValue(-50.0f + this.y.a(new Object[0]).floatValue() * 10.0f);
            var6_6.start();
        }
        catch (Exception var5_5) {
            // empty catch block
        }
    }

    static {
        G = 75582466639814L;
        J = new HashMap(13);
        x = new mW();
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

