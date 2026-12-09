/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.IntOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.ct_;
import dev.boze.client.fV;
import dev.boze.client.gc_;
import dev.boze.client.gf_;
import dev.boze.client.r1;
import dev.boze.client.sH;
import dev.boze.client.s_;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public class nc_
extends Module {
    public static final nc_ x;
    private final IntOption y;
    private final DoubleOption z;
    private final DoubleOption A;
    private final DoubleOption B;
    private final DoubleOption C;
    private final DoubleOption D;
    private final DoubleOption E;
    private final DoubleOption F;
    private final DoubleOption G;
    private final BooleanOption H;
    private final IntOption I;
    private final IntOption J;
    private long K;
    private Vec3 L;
    private int M;
    private int N;
    private static final long O;
    private static final Map R;
    private static final long V;

    public nc_() {
        long l;
        long l10 = l = O ^ 0x65B0E6C96820L;
        long l11 = l10 ^ 0x4F11B286671AL;
        long l12 = l10 ^ 0x64236A786617L;
        int n = (int)(l12 >>> 32);
        int n10 = (int)(l12 << 32 >>> 48);
        int n11 = (int)(l12 << 48 >>> 48);
        super("FastSwim", "Swim Faster", ModuleCategory.Movement, l11);
        this.y = new IntOption("Acceleration", 1, 0, 20, 1, "Acceleration ticks");
        this.z = new DoubleOption("Speed", 1.0, 0.1, 20.0, 0.1, "Horizontal speed");
        this.A = new DoubleOption("UpSpeed", 0.1, 0.0, 10.0, 0.1, "Up speed");
        this.B = new DoubleOption("DownSpeed", 0.1, 0.0, 10.0, 0.1, "Down speed");
        this.C = new DoubleOption("FallSpeed", 1.0, 0.0, 10.0, 0.1, "Down speed");
        this.D = new DoubleOption("LavaSpeed", 1.0, 0.1, 20.0, 0.1, "Horizontal speed");
        this.E = new DoubleOption("LavaUp", 0.1, 0.0, 10.0, 0.1, "Up speed");
        this.F = new DoubleOption("LavaDown", 0.1, 0.0, 10.0, 0.1, "Down speed");
        this.G = new DoubleOption("LavaFall", 1.0, 0.0, 10.0, 0.1, "Down speed");
        this.H = new BooleanOption("AntiKick", true, "Anti Kick");
        this.I = new IntOption(n, (short)n10, "Interval", 2, (char)n11, 1, 20, 1, "Anti Kick Interval", this.H);
        this.J = new IntOption(n, (short)n10, "Ticks", 1, (char)n11, 1, 5, 1, "Anti Kick Ticks", this.H);
        this.K = V;
        this.L = null;
        this.M = 0;
        this.N = 0;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.L = null;
        this.K = System.currentTimeMillis();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=52)
    public void a(gc_ var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object[] v12 = new Object[0];
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object[] v25 = new Object[0];
        Object[] v26 = new Object[0];
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_6 = null;
        Object var11_7 = null;
        Object var13_8 = null;
        Object var15_9 = null;
        Object var17_10 = null;
        Object var19_11 = null;
        Object var21_12 = null;
        Object var22_13 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block48: {
            block47: {
                block46: {
                    block45: {
                        v0 = var2_2 = nc_.O ^ 57627591946833L;
                        var4_3 = v0 ^ 9449962867125L;
                        var6_4 = v0 ^ 6103555225760L;
                        var8_5 = v0 ^ 125094615800131L;
                        var10_6 = ct_.b();
                        try {
                            if (var1_1.f) {
                                return;
                            }
                        }
                        catch (MatchException v1) {
                            throw new RuntimeException(v1);
                        }
                        try {
                            try {
                                if (!this.H.a().booleanValue()) break block45;
                            }
                            catch (MatchException v2) {
                                throw new RuntimeException(v2);
                            }
                        }
                        catch (MatchException v3) {
                            try {
                                throw new RuntimeException(v3);
                            }
                            catch (MatchException v4) {
                                try {
                                    throw new RuntimeException(v4);
                                }
                                catch (MatchException v5) {
                                    try {
                                        throw new RuntimeException(v5);
                                    }
                                    catch (MatchException v6) {
                                        try {
                                            throw new RuntimeException(v6);
                                        }
                                        catch (MatchException v7) {
                                            throw new RuntimeException(v7);
                                        }
                                    }
                                }
                            }
                        }
                        {
                            v8 = this.M++;
                            if (v8 < this.I.a(new Object[0])) break block45;
                        }
                        {
                            ++this.N;
                            v9 = this.N;
                        }
                        try {
                            if (v9 < this.J.a(new Object[0])) return;
                            this.N = 0;
                            v10 = this;
                        }
                        catch (MatchException v11) {
                            throw new RuntimeException(v11);
                        }
                        v10.M = 0;
                        return;
                    }
                    v12 = new Object[1];
                    v12[0] = var8_5;
                    try {
                        try {
                            if (sH.c(v12) != false) return;
                        }
                        catch (MatchException v13) {
                            throw new RuntimeException(v13);
                        }
                        cfr_temp_0 = nc_.l.player.getFluidHeight(FluidTags.LAVA) - 0.0;
                        v14 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                    }
                    catch (MatchException v15) {
                        throw new RuntimeException(v15);
                    }
                    try {
                        if (v14 > 0) {
                        }
                        // pseudo: GOTO lbl_1000
                    }
                    catch (MatchException v16) {
                        throw new RuntimeException(v16);
                    }
                    var11_7 = this.D.a(new Object[0]);
                    var13_8 = this.E.a(new Object[0]);
                    var15_9 = this.F.a(new Object[0]);
                    var17_10 = this.G.a(new Object[0]);
                    try {
                        break block46;
                    }
                    catch (MatchException v17) {
                        try {
                            throw new RuntimeException(v17);
                        }
                        catch (MatchException v18) {
                            throw new RuntimeException(v18);
                        }
                    }
lbl_1000:
                    // 1 sources

                    {
                        cfr_temp_1 = nc_.l.player.getFluidHeight(FluidTags.WATER) - 0.0;
                        v19 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                    }
                    try {
                        if (v19 <= 0) return;
                        v20 = this.z.a(new Object[0]);
                    }
                    catch (MatchException v21) {
                        throw new RuntimeException(v21);
                    }
                    var11_7 = v20;
                    var13_8 = this.A.a(new Object[0]);
                    var15_9 = this.B.a(new Object[0]);
                    var17_10 = this.C.a(new Object[0]);
                    try {
                    }
                    catch (MatchException v22) {
                        throw new RuntimeException(v22);
                    }
                }
                try {
                    v23 = this.y.a(new Object[0]) == 0 ? 1.0 : Mth.clamp((double)(System.currentTimeMillis() - this.K) / (double)(this.y.a(new Object[0]) * 50), 0.0, 1.0);
                }
                catch (MatchException v24) {
                    throw new RuntimeException(v24);
                }
                var19_11 = v23;
                v25 = new Object[1];
                v25[0] = var6_4;
                v26 = new Object[2];
                v26[1] = var4_3;
                v26[0] = s_.a(v25) * var11_7 * var19_11;
                var21_12 = s_.a(v26);
                try {
                    v27 = nc_.l.options.keyJump.isDown();
                }
                catch (MatchException v28) {
                    try {
                        throw new RuntimeException(v28);
                    }
                    catch (MatchException v29) {
                        throw new RuntimeException(v29);
                    }
                }
                {
                    if (!v27) break block47;
                }
                v30 = 0.4 * var13_8;
                break block48;
            }
            try {
                v30 = nc_.l.options.keyShift.isDown() != false ? -0.4 * var15_9 : -var17_10 * 0.04;
            }
            catch (MatchException v31) {
                throw new RuntimeException(v31);
            }
        }
        var22_13 = v30;
        var1_1.e = new Vec3(var21_12.x, var22_13, var21_12.z);
        var1_1.f = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gf_ gf_2) {
        block8: {
            nc_ nc_2;
            long l = O ^ 0x6545EF627BC6L;
            String string = ct_.b();
            try {
                nc_2 = this;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    try {
                        throw new RuntimeException(matchException2);
                    }
                    catch (MatchException matchException3) {
                        throw new RuntimeException(matchException3);
                    }
                }
            }
            {
                if (nc_2.L != null && !(nc_.l.player.position().distanceTo(this.L) <= 9.0E-4)) break block8;
            }
            this.K = System.currentTimeMillis();
        }
        this.L = nc_.l.player.position();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fV fV2) {
        boolean bl;
        boolean bl2;
        long l = O ^ 0x72C9E393AA3L;
        long l10 = l ^ 0x6079843384DL;
        String string = ct_.b();
        try {
            bl2 = fV2.c instanceof ClientboundPlayerPositionPacket;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        {
            if (!bl2) return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        try {
            try {
                if (!r1.a(objectArray)) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            bl = nc_.l.gui.screen() instanceof LevelLoadingScreen;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (bl) return;
            this.K = System.currentTimeMillis();
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        O = 102692784754422L;
        R = new HashMap(13);
        long l = O ^ 0x125C9242791CL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -6650180245118475004L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                V = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new nc_();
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

