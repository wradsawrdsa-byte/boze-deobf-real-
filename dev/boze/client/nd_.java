/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.PrePlayerTickEvent;
import dev.boze.client.Timer;
import dev.boze.client.cA;
import dev.boze.client.ct_;
import dev.boze.client.cz_;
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
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.SectionPos;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;

public class nd_
extends Module {
    public static final nd_ x;
    private final ModeOption y;
    private final DoubleOption z;
    private final DoubleOption A;
    private final DoubleOption B;
    private final DoubleOption C;
    private final ModeOption D;
    private final BooleanOption E;
    private final BooleanOption F;
    private final IntOption G;
    public final BooleanOption H;
    private Timer I;
    private Vec3 J;
    private boolean K;
    private static final long L;
    private static final Map O;
    private static final long P;

    public nd_() {
        long l = L ^ 0x67F7D3E451C8L;
        long l10 = l ^ 0x6D8634CE4CB2L;
        super("Flight", "Fly", ModuleCategory.Movement, l10);
        this.y = new ModeOption("Mode", cA.Normal, "Flight mode");
        this.z = new DoubleOption("Speed", 1.0, 0.1, 50.0, 0.1, "Horizontal speed", () -> {
            boolean bl;
            long l = L ^ 0x3203C76212F4L;
            try {
                bl = this.y.a() == cA.Normal;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.A = new DoubleOption("UpSpeed", 1.0, 0.1, 10.0, 0.1, "Up speed", () -> {
            boolean bl;
            long l = L ^ 0x25E71598E1FL;
            try {
                bl = this.y.a() == cA.Normal;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.B = new DoubleOption("DownSpeed", 1.0, 0.1, 10.0, 0.1, "Down speed", () -> {
            boolean bl;
            long l = L ^ 0x3FF754B36A8EL;
            try {
                bl = this.y.a() == cA.Normal;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.C = new DoubleOption("AccelSpeed", 0.5, 0.05, 1.0, 0.05, "Acceleration speed", () -> {
            boolean bl;
            long l = L ^ 0x570937E13E2BL;
            try {
                bl = this.y.a() == cA.Normal;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.D = new ModeOption("AntiKick", cz_.Strong, "Anti Kick Mode", () -> {
            boolean bl;
            long l = L ^ 0x33FF9EBF0C1BL;
            try {
                bl = this.y.a() == cA.Normal;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.E = new BooleanOption("InLiquid", true, "Fly in liquids", () -> {
            boolean bl;
            long l = L ^ 0x185A9B0AF86FL;
            try {
                bl = this.y.a() == cA.Normal;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.F = new BooleanOption("AvoidUnloaded", true, "Avoid flying into unloaded chunks", () -> {
            boolean bl;
            long l = L ^ 0x750C242D563EL;
            try {
                bl = this.y.a() == cA.Normal;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.G = new IntOption("Ticks", 5, 1, (int)P, 1, "Amount of ticks to simulate\nHigher value = less chance of rubber-banding", () -> {
            nd_ nd_2;
            long l = L ^ 0x7BED481D626L;
            String string = ct_.b();
            try {
                nd_2 = this;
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
                if (nd_2.y.a() != cA.Normal) return false;
            }
            try {
                if (this.F.a() == false) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.H = new BooleanOption("NoClip", false, "NoClip mode - lets you fly through blocks\nThis won't work on most servers\n", () -> {
            boolean bl;
            long l = L ^ 0x4990B8C096ADL;
            try {
                bl = this.y.a() == cA.Normal;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.I = new Timer();
        this.J = null;
        this.K = false;
    }

    public boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = L ^ l;
        boolean bl = this.y.a() == cA.Normal;
        return bl;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.J = null;
        this.K = false;
        this.I.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        long l = L ^ 0x93790E1DD36L;
        long l10 = l ^ 0x28CC25FECD98L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (!r1.a(objectArray)) return;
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
            if (this.y.a() != cA.Normal) return;
        }
        nd_.l.player.setDeltaMovement(Vec3.ZERO);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PrePlayerTickEvent prePlayerTickEvent) {
        block13: {
            LocalPlayer localPlayer;
            boolean bl;
            boolean bl2;
            long l = L ^ 0x446FFE6F4EF1L;
            String string = ct_.b();
            try {
                if (this.y.a() != cA.AirJump) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                bl2 = nd_.l.options.keyJump.isDown();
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
                if (!bl2) break block13;
                bl = nd_.l.player.onGround();
            }
            try {
                if (bl) break block13;
                localPlayer = nd_.l.player;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            localPlayer.setOnGround(true);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=50)
    public void a(gc_ var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object[] v18 = new Object[0];
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object v42 = null;
        Object v5 = null;
        Object[] v6 = new Object[0];
        Object[] v7 = new Object[0];
        Object[] v8 = new Object[0];
        Object[] v9 = new Object[0];
        long var10_6 = 0L;
        long var12_7 = 0L;
        Object var14_8 = null;
        Object var15_9 = null;
        Object var16_10 = null;
        Object var18_11 = null;
        Object var19_12 = null;
        Object var20_13 = null;
        Object var21_14 = null;
        Object var22_15 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block79: {
            block78: {
                block77: {
                    block76: {
                        block75: {
                            block80: {
                                block74: {
                                    block73: {
                                        v0 = var2_2 = nd_.L ^ 100163330248234L;
                                        var4_3 = v0 ^ 78309624293262L;
                                        var6_4 = v0 ^ 128963807747654L;
                                        var8_5 = v0 ^ 81560435234459L;
                                        var10_6 = v0 ^ 63218457675001L;
                                        var12_7 = v0 ^ 68603527034744L;
                                        var14_8 = ct_.b();
                                        try {
                                            if (this.y.a() != cA.Normal) {
                                                return;
                                            }
                                        }
                                        catch (MatchException v1) {
                                            throw new RuntimeException(v1);
                                        }
                                        try {
                                            if (var1_1.f) {
                                                return;
                                            }
                                        }
                                        catch (MatchException v2) {
                                            throw new RuntimeException(v2);
                                        }
                                        try {
                                            try {
                                                if (this.E.a().booleanValue()) break block73;
                                            }
                                            catch (MatchException v3) {
                                                throw new RuntimeException(v3);
                                            }
                                        }
                                        catch (MatchException v4) {
                                            try {
                                                throw new RuntimeException(v4);
                                            }
                                            catch (MatchException v5) {
                                                throw new RuntimeException(v5);
                                            }
                                        }
                                        {
                                            v6 = new Object[2];
                                            v6[1] = LiquidBlock.class;
                                            v6[0] = var6_4;
                                            if (!s_.o(v6)) break block73;
                                        }
                                        return;
                                    }
                                    v7 = new Object[1];
                                    v7[0] = var12_7;
                                    if (sH.c(v7) != false) return;
                                    v8 = new Object[1];
                                    v8[0] = var8_5;
                                    v9 = new Object[2];
                                    v9[1] = var4_3;
                                    v9[0] = s_.a(v8) * this.z.a(new Object[0]);
                                    var15_9 = s_.a(v9);
                                    try {
                                        v10 = nd_.l.options.keyJump.isDown();
                                    }
                                    catch (MatchException v11) {
                                        try {
                                            throw new RuntimeException(v11);
                                        }
                                        catch (MatchException v12) {
                                            throw new RuntimeException(v12);
                                        }
                                    }
                                    {
                                        if (!v10) break block74;
                                    }
                                    v13 = 0.4 * this.A.a(new Object[0]);
                                    break block80;
                                }
                                try {
                                    v13 = nd_.l.options.keyShift.isDown() != false ? -0.4 * this.B.a(new Object[0]) : 0.0;
                                }
                                catch (MatchException v14) {
                                    throw new RuntimeException(v14);
                                }
                            }
                            var16_10 = v13;
                            try {
                                v15 = this;
                            }
                            catch (MatchException v16) {
                                try {
                                    throw new RuntimeException(v16);
                                }
                                catch (MatchException v17) {
                                    throw new RuntimeException(v17);
                                }
                            }
                            {
                                if (v15.D.a() == cz_.Off) break block75;
                            }
                            try {
                                v18 = new Object[2];
                                v18[1] = 1000.0;
                                v18[0] = var10_6;
                                v19 = this.I.a(v18);
                            }
                            catch (MatchException v20) {
                                try {
                                    throw new RuntimeException(v20);
                                }
                                catch (MatchException v21) {
                                    throw new RuntimeException(v21);
                                }
                            }
                            {
                                if (!v19) break block75;
                            }
                            try {
                                if (nd_.l.level.getBlockCollisions(nd_.l.player, nd_.l.player.getBoundingBox().move(var15_9.x, -0.1, var15_9.z)).iterator().hasNext()) break block75;
                            }
                            catch (MatchException v22) {
                                try {
                                    throw new RuntimeException(v22);
                                }
                                catch (MatchException v23) {
                                    throw new RuntimeException(v23);
                                }
                            }
                            {
                                this.I.a(new Object[0]);
                                if (this.D.a() != cz_.Strict) { /* pseudo: GOTO lbl_1000 */ }
                            }
                            var16_10 -= 0.0313;
                            try {
                                break block75;
                            }
                            catch (MatchException v24) {
                                try {
                                    throw new RuntimeException(v24);
                                }
                                catch (MatchException v25) {
                                    throw new RuntimeException(v25);
                                }
                            }
lbl_1000:
                            // 1 sources

                            {
                                // pseudo: if (this.D.a() != cz_.Toggle) goto lbl147
                            }
lbl146:
                            // 1 sources

                            return;
lbl147:
                            // 1 sources

                            this.K = true;
                        }
                        var18_11 = new Vec3(nd_.l.player.getDeltaMovement().x, nd_.l.player.getY() - nd_.l.player.yo, nd_.l.player.getDeltaMovement().z);
                        var19_12 = new Vector3d(var15_9.x, var16_10, var15_9.z);
                        try {
                            if (!this.F.a().booleanValue()) break block76;
                        }
                        catch (MatchException v26) {
                            throw new RuntimeException(v26);
                        }
                        var20_13 = SectionPos.posToSectionCoord(nd_.l.player.getX() + var19_12.x * (double)this.G.a(new Object[0]).intValue());
                        var21_14 = SectionPos.posToSectionCoord(nd_.l.player.getZ() + var19_12.z * (double)this.G.a(new Object[0]).intValue());
                        var22_15 = nd_.l.level.getChunkSource().hasChunk(var20_13, var21_14);
                        try {
                            v27 = var22_15;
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
                            if (v27) break block76;
                        }
                        var19_12.x = 0.0;
                        var19_12.z = 0.0;
                    }
                    try {
                        try {
                            if (nd_.l.player.onGround()) break block77;
                        }
                        catch (MatchException v30) {
                            throw new RuntimeException(v30);
                        }
                    }
                    catch (MatchException v31) {
                        try {
                            throw new RuntimeException(v31);
                        }
                        catch (MatchException v32) {
                            try {
                                throw new RuntimeException(v32);
                            }
                            catch (MatchException v33) {
                                throw new RuntimeException(v33);
                            }
                        }
                    }
                    {
                        if (nd_.l.level.noCollision(nd_.l.player.getBoundingBox().setMaxY(nd_.l.player.getBoundingBox().minY).setMinY(nd_.l.player.getBoundingBox().minY - 0.3))) break block78;
                    }
                }
                try {
                    try {
                        if (!(this.C.a(new Object[0]) < 1.0)) break block79;
                    }
                    catch (MatchException v34) {
                        throw new RuntimeException(v34);
                    }
                    cfr_temp_0 = var18_11.subtract(var19_12.x, 0.0, var19_12.z).length() - 0.5;
                    v35 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                }
                catch (MatchException v36) {
                    throw new RuntimeException(v36);
                }
                try {
                    if (v35 <= 0) { /* pseudo: GOTO lbl255 */ }
                    var19_12.set(var18_11.x + (var19_12.x - var18_11.x) * this.C.a(new Object[0]), var19_12.y, var18_11.z + (var19_12.z - var18_11.z) * this.C.a(new Object[0]));
                }
                catch (MatchException v37) {
                    try {
                        throw new RuntimeException(v37);
                    }
                    catch (MatchException v38) {
                        throw new RuntimeException(v38);
                    }
                }
            }
            try {
                try {
                    if (!(this.C.a(new Object[0]) < 1.0)) break block79;
                }
                catch (MatchException v39) {
                    throw new RuntimeException(v39);
                }
                cfr_temp_1 = var18_11.subtract(var19_12.x, var19_12.y, var19_12.z).length() - 0.5;
                v40 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
            }
            catch (MatchException v41) {
                throw new RuntimeException(v41);
            }
            try {
                if (v40 > 0) {
                    var19_12.set(var18_11.x + (var19_12.x - var18_11.x) * this.C.a(new Object[0]), var18_11.y + (var19_12.y - var18_11.y) * this.C.a(new Object[0]), var18_11.z + (var19_12.z - var18_11.z) * this.C.a(new Object[0]));
                }
            }
            catch (MatchException v42) {
                throw new RuntimeException(v42);
            }
        }
        var1_1.e = new Vec3(var19_12.x, var19_12.y, var19_12.z);
        var1_1.f = true;
        nd_.l.player.setDeltaMovement(var1_1.e);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(gf_ gf_2) {
        block10: {
            block9: {
                nd_ nd_2;
                long l = L ^ 0xACAC48A1C59L;
                String string = ct_.b();
                try {
                    nd_2 = this;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        throw new RuntimeException(matchException2);
                    }
                }
                if (nd_2.y.a() == cA.Normal) break block9;
                return;
            }
            try {
                try {
                    if (!this.K) break block10;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                gf_2.e -= 0.0313;
                this.K = false;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        this.J = nd_.l.player.position();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        L = 138223683755190L;
        O = new HashMap(13);
        long l = L ^ 0x7BBC3FC84DC3L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 2100699521276437284L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                P = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new nd_();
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

