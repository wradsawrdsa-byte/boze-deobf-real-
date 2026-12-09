/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.ChatUtility;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.m4;
import dev.boze.client.tp_;
import dev.boze.client.tr_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ux_
implements MinecraftAccess {
    public static float a;
    public static double b;
    public static double c;
    public static double d;
    public static double e;
    public static double f;
    public static double g;
    public static double h;
    public static boolean i;
    public static boolean j;
    private static int k;
    private static boolean m;
    public static double n;
    public static Vec3 o;
    public static double p;
    public static double q;
    public static boolean r;
    public static boolean s;
    public static boolean t;
    private static double u;
    private static double v;
    public static int w;
    public static int x;
    public static boolean y;
    public static boolean z;
    public static boolean A;
    public static boolean B;
    public static boolean C;
    public static double D;
    public static double E;
    private static final long G;
    private static final Map J;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        block6: {
            boolean bl;
            long l;
            block7: {
                block5: {
                    l = (Long)objectArray[0];
                    l = G ^ l;
                    i = false;
                    j = false;
                    k = 0;
                    m = false;
                    n = 1.0;
                    o = null;
                    p = 0.0;
                    q = 0.0;
                    r = false;
                    s = false;
                    t = false;
                    u = 0.0;
                    v = 0.0;
                    w = 0;
                    x = 0;
                    y = false;
                    z = false;
                    A = false;
                    B = false;
                    C = false;
                    CallSite callSite = StringDecryptor.a("r", (long)-457492012643372822L, (long)l);
                    D = 0.0;
                    E = 0.0;
                    C = false;
                    D = 0.0;
                    E = 0.0;
                    if (callSite != null) break block6;
                    try {
                        if (StringDecryptor.a("r", (long)-337745703199104808L, (long)l) == false) break block5;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = false;
                    break block7;
                }
                bl = true;
            }
            StringDecryptor.a("r", (boolean)bl, (long)-319848294446597874L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] var0) {
        long v0 = 0L;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object v11 = null;
        Object v12 = null;
        Object[] v13 = new Object[0];
        Object[] v14 = new Object[0];
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v19 = null;
        Object v2 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object[] v26 = new Object[0];
        Object[] v27 = new Object[0];
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        boolean v33 = false;
        Object[] v5 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        Object[] v8 = new Object[0];
        Object[] v9 = new Object[0];
        Object var10_6 = null;
        Object var11_7 = null;
        Object var12_8 = null;
        Object var13_9 = null;
        Object var14_10 = null;
        Object var16_11 = null;
        Object var18_12 = null;
        long var1_1 = 0L;
        long var3_2 = 0L;
        long var5_3 = 0L;
        long var7_4 = 0L;
        Object var9_5 = null;
        block65: {
            var1_1 = (Long)var0[0];
            v0 = var1_1 = ux_.G ^ var1_1;
            var3_2 = v0 ^ 1780083816716L;
            var5_3 = v0 ^ 42554649873922L;
            var7_4 = v0 ^ 50085601189567L;
            var9_5 = StringDecryptor.a("r", (long)-3246293504203154498L, (long)var1_1);
            if (!ux_.m) {
                block63: {
                    try {
                        v1 = ux_.l.player;
                    }
                    catch (MatchException v2) {
                        throw v2;
                    }
                    catch (MatchException v3) {
                        throw v3;
                    }
                    if (v1 == null) return;
                    var10_6 = tp_.a(new Object[]{ux_.l.player}).getItem();
                    if (var10_6 != Items.ELYTRA) {
                        v5 = new Object[4];
                        v5[3] = new Object[0];
                        v5[2] = "You need to equip an elytra to take off";
                        v5[1] = StringDecryptor.a("\u00fd", (Object)m4.x, (long)-3239145694164549268L, (long)var1_1);
                        v5[0] = var7_4;
                        ChatUtility.g(v5);
                        return;
                    }
                    try {
                        if (!tp_.a(new Object[]{ux_.l.player}).nextDamageWillBreak()) break block63;
                    }
                    catch (MatchException v6) {
                        throw v6;
                    }
                    catch (MatchException v7) {
                        throw v7;
                    }
                    v8 = new Object[4];
                    v8[3] = new Object[0];
                    v8[2] = "Your elytra is broken";
                    v8[1] = StringDecryptor.a("\u00fd", (Object)m4.x, (long)-3239145694164549268L, (long)var1_1);
                    v8[0] = var7_4;
                    ChatUtility.g(v8);
                    return;
                }
                v9 = new Object[1];
                v9[0] = var5_3;
                if (!ux_.a(v9)) {
                    v10 = new Object[4];
                    v10[3] = new Object[0];
                    v10[2] = "You need to hold fireworks in your main or off hand to take off";
                    v10[1] = StringDecryptor.a("\u00fd", (Object)m4.x, (long)-3239145694164549268L, (long)var1_1);
                    v10[0] = var7_4;
                    ChatUtility.g(v10);
                    return;
                }
                var11_7 = ux_.l.player.position();
                var12_8 = ux_.l.level.getMaxY();
                var13_9 = 2;
                var16_11 = var14_10 = var11_7.y();
                while (true) {
                    block64: {
                        if (!(var16_11 < (double)var12_8)) {
                            ux_.k = 5;
                            ux_.l.options.keyJump.setDown(true);
                            return;
                        }
                        var18_12 = BlockPos.containing(var11_7.x(), var11_7.y() + (double)var13_9, var11_7.z());
                        try {
                            if (ux_.l.level.getBlockState(var18_12).isAir()) break block64;
                        }
                        catch (MatchException v11) {
                            throw v11;
                        }
                        catch (MatchException v12) {
                            throw v12;
                        }
                        v13 = new Object[4];
                        v13[3] = new Object[0];
                        v13[2] = "You need to be in a clear area to take off";
                        v13[1] = StringDecryptor.a("\u00fd", (Object)m4.x, (long)-3239145694164549268L, (long)var1_1);
                        v13[0] = var7_4;
                        ChatUtility.g(v13);
                        return;
                    }
                    ++var13_9;
                    var16_11 += 1.0;
                }
            }
            if (ux_.l.player == null) return;
            try {
                v14 = new Object[1];
                v14[0] = var3_2;
                cfr_temp_0 = ux_.E - (double)m4.x.B.a(v14);
                v15 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
            }
            catch (MatchException v16) {
                throw v16;
            }
            catch (MatchException v17) {
                throw v17;
            }
            if (v15 <= 0) break block65;
            ux_.m = false;
            StringDecryptor.a("\u00fd", (Object)m4.x, (Object)new Object[]{false}, (long)-3291841938923546770L, (long)var1_1);
            ux_.l.options.keyJump.setDown(false);
            ux_.j = true;
            ux_.n = 3.0;
            v19 = ux_.y;
            if (v19 == false) return;
            ux_.y = false;
            ux_.j = true;
            ux_.z = true;
            ux_.n = 3.0;
            return;
        }
        if (!ux_.l.player.isFallFlying()) {
            try {
                v22 = ux_.l.options.keyJump;
                v23 = ux_.l.options.keyJump.isDown();
            }
            catch (MatchException v24) {
                throw v24;
            }
            catch (MatchException v25) {
                throw v25;
            }
            v22.setDown(v23 == false);
        }
        v26 = new Object[1];
        v26[0] = var5_3;
        if (!ux_.a(v26)) {
            StringDecryptor.a("\u00fd", (Object)m4.x, (Object)new Object[]{false}, (long)-3291841938923546770L, (long)var1_1);
            ux_.l.options.keyJump.setDown(false);
            ux_.m = false;
            v27 = new Object[4];
            v27[3] = new Object[0];
            v27[2] = "You need to have fireworks in your hotbar to take off";
            v27[1] = StringDecryptor.a("\u00fd", (Object)m4.x, (long)-3239145694164549268L, (long)var1_1);
            v27[0] = var7_4;
            ChatUtility.g(v27);
            ux_.C = true;
            return;
        }
        try {
            v28 = m4.x;
            cfr_temp_1 = ux_.p - 0.75;
            v29 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
        }
        catch (MatchException v30) {
            throw v30;
        }
        catch (MatchException v31) {
            throw v31;
        }
        if (v29 < 0) {
        }
        // pseudo: GOTO lbl_1000
        if (ux_.l.player.getXRot() == -90.0f) {
            v33 = true;
        } else lbl_1000:
        // 2 sources

        {
            v33 = false;
        }
        StringDecryptor.a("\u00fd", (Object)v28, (Object)new Object[]{v33}, (long)-3291841938923546770L, (long)var1_1);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void c(Object[] var0) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v13 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v19 = null;
        Object v2 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v25 = null;
        Object[] v28 = new Object[0];
        Object[] v29 = new Object[0];
        Object v3 = null;
        Object[] v30 = new Object[0];
        Object v31 = null;
        Object v32 = null;
        Object[] v33 = new Object[0];
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object v38 = null;
        Object v4 = null;
        Object v41 = null;
        Object v42 = null;
        Object[] v43 = new Object[0];
        boolean v44 = false;
        Object v45 = null;
        Object v46 = null;
        Object[] v47 = new Object[0];
        boolean v48 = false;
        Object v49 = null;
        Object v5 = null;
        Object v50 = null;
        Object v51 = null;
        Object v52 = null;
        Object v53 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var11_6 = null;
        Object var12_7 = null;
        Object var13_8 = null;
        Object var14_9 = null;
        Object var16_10 = null;
        Object var17_11 = null;
        double var18_12 = 0.0;
        long var1_1 = 0L;
        double var20_13 = 0.0;
        Object var22_14 = null;
        Object var23_15 = null;
        long var3_2 = 0L;
        long var5_3 = 0L;
        long var7_4 = 0L;
        long var9_5 = 0L;
        block153: {
            block143: {
                var1_1 = (Long)var0[0];
                v0 = var1_1 = ux_.G ^ var1_1;
                var3_2 = v0 ^ 118199484118663L;
                var5_3 = v0 ^ 114498268583716L;
                var7_4 = v0 ^ 122231704743553L;
                var9_5 = v0 ^ 97956895871046L;
                var11_6 = StringDecryptor.a("r", (long)-5588526376701560003L, (long)var1_1);
                try {
                    if (ux_.l.player == null) {
                        return;
                    }
                }
                catch (MatchException v1) {
                    throw v1;
                }
                catch (MatchException v2) {
                    throw v2;
                }
                var12_7 = ux_.l.getDeltaTracker().getGameTimeDeltaTicks();
                var13_8 = 20.0f / var12_7;
                var14_9 = 60.0f / var13_8;
                var16_10 = ux_.l.player.getXRot();
                try {
                    if (!ux_.C) break block143;
                }
                catch (MatchException v3) {
                    throw v3;
                }
                catch (MatchException v4) {
                    throw v4;
                }
                cfr_temp_0 = var16_10 - ux_.a;
                v5 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
            }
            if (ux_.m) {
                try {
                    cfr_temp_1 = var16_10 - -90.0f;
                    v6 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 > 0.0f ? 1 : -1);
                }
                catch (MatchException v7) {
                    throw v7;
                }
                catch (MatchException v8) {
                    throw v8;
                }
                if (v6 > 0) {
                    ux_.l.player.setXRot((float)((double)var16_10 - ux_.d * var14_9));
                    var16_10 = ux_.l.player.getXRot();
                }
                if (var16_10 <= -90.0f) {
                    ux_.l.player.setXRot(-90.0f);
                }
            }
lbl48:
            // 10 sources

            while (true) {
                block149: {
                    block150: {
                        block152: {
                            block148: {
                                block145: {
                                    block151: {
                                        block147: {
                                            block146: {
                                                block144: {
                                                    if (!ux_.j) {
                                                        ux_.u = 0.0;
                                                        ux_.v = 0.0;
                                                        ux_.B = false;
                                                        ux_.A = false;
                                                        ux_.z = false;
                                                        ux_.s = false;
                                                        ux_.n = 1.0;
                                                        ux_.t = false;
                                                        return;
                                                    }
                                                    try {
                                                        v9 = ux_.z;
                                                    }
                                                    catch (MatchException v10) {
                                                        throw v10;
                                                    }
                                                    catch (MatchException v11) {
                                                        throw v11;
                                                    }
                                                    if (v9) break block144;
                                                    v13 = ux_.A;
                                                    if (!v13) break block150;
                                                }
                                                if (!ux_.B) {
                                                    try {
                                                        v15 = ux_.A;
                                                    }
                                                    catch (MatchException v16) {
                                                        throw v16;
                                                    }
                                                    catch (MatchException v17) {
                                                        throw v17;
                                                    }
                                                    if (!v15) break block145;
                                                }
                                                ux_.r = true;
                                                v19 = ux_.E;
                                                if (!(v19 > 100.0)) break block151;
                                                try {
                                                    v21 = ux_.q;
                                                }
                                                catch (MatchException v22) {
                                                    throw v22;
                                                }
                                                catch (MatchException v23) {
                                                    throw v23;
                                                }
                                                if (v21 > 0.30000001192092896) break block146;
                                                v25 = ux_.p;
                                                if (!(v25 > 1.0)) break block147;
                                            }
                                            v28 = new Object[2];
                                            v28[1] = var3_2;
                                            v28[0] = var14_9;
                                            ux_.f(v28);
                                            break block150;
                                        }
                                        v29 = new Object[2];
                                        v29[1] = var5_3;
                                        v29[0] = var14_9;
                                        ux_.g(v29);
                                        break block150;
                                    }
                                    v30 = new Object[2];
                                    v30[1] = var3_2;
                                    v30[0] = var14_9;
                                    ux_.f(v30);
                                    break block150;
                                }
                                var17_11 = ux_.l.player.position();
                                var18_12 = (double)ux_.w - var17_11.x;
                                var20_13 = (double)ux_.x - var17_11.z;
                                var22_14 = Mth.wrapDegrees((float)(Mth.atan2(var20_13, var18_12) * 57.2957763671875) - 90.0f);
                                var23_15 = Mth.wrapDegrees(ux_.l.player.getYRot());
                                try {
                                    if (!((double)Math.abs(var23_15 - var22_14) < 6.0 * var14_9)) break block148;
                                }
                                catch (MatchException v31) {
                                    throw v31;
                                }
                                catch (MatchException v32) {
                                    throw v32;
                                }
                                ux_.l.player.setYRot(var22_14);
                                break block152;
                            }
                            if (var23_15 < var22_14) {
                                ux_.l.player.setYRot((float)((double)var23_15 + 3.0 * var14_9));
                            }
                            if (var23_15 > var22_14) {
                                ux_.l.player.setYRot((float)((double)var23_15 - 3.0 * var14_9));
                            }
                        }
                        ux_.D = Math.sqrt(var18_12 * var18_12 + var20_13 * var20_13);
                        if (ux_.D < 20.0) {
                            v33 = new Object[4];
                            v33[3] = new Object[0];
                            v33[2] = "Arrived at destination";
                            v33[1] = StringDecryptor.a("\u00fd", (Object)m4.x, (long)-5508052185280454161L, (long)var1_1);
                            v33[0] = var9_5;
                            ChatUtility.d(v33);
                            ux_.B = true;
                        }
                    }
                    if (!ux_.s) break block149;
                    try {
                        v34 = ux_.B;
                    }
                    catch (MatchException v35) {
                        throw v35;
                    }
                    catch (MatchException v36) {
                        throw v36;
                    }
                    if (v34) break block149;
                    v38 = ux_.A;
                    if (v38) break block149;
                    ux_.l.player.setXRot((float)((double)var16_10 - ux_.b * var14_9));
                    var16_10 = ux_.l.player.getXRot();
                    if ((double)var16_10 <= ux_.e) {
                        ux_.l.player.setXRot((float)ux_.e);
                    }
                    try {
                        if (!m4.x.z.a().booleanValue()) {
                        }
                        // pseudo: GOTO lbl_1000
                    }
                    catch (MatchException v41) {
                        throw v41;
                    }
                    catch (MatchException v42) {
                        throw v42;
                    }
                    if (!(ux_.p < 1.25)) { /* pseudo: GOTO lbl_1000 */ }
                    v43 = new Object[1];
                    v43[0] = var7_4;
                    if (ux_.a(v43)) {
                        v44 = true;
                    } else lbl_1000:
                    // 3 sources

                    {
                        v44 = false;
                    }
                    StringDecryptor.a("\u00fd", (Object)m4.x, (Object)new Object[]{v44}, (long)-5561296081655433235L, (long)var1_1);
                }
                if (ux_.t == false) return;
                if (ux_.B != false) return;
                if (ux_.A != false) return;
                ux_.l.player.setXRot((float)((double)var16_10 + ux_.c * ux_.n * var14_9));
                var16_10 = ux_.l.player.getXRot();
                if ((double)var16_10 >= ux_.f) {
                    ux_.l.player.setXRot((float)ux_.f);
                }
                try {
                    if (!m4.x.z.a().booleanValue()) {
                    }
                    // pseudo: GOTO lbl_1000
                }
                catch (MatchException v45) {
                    throw v45;
                }
                catch (MatchException v46) {
                    throw v46;
                }
                if (!(ux_.p < 1.25)) { /* pseudo: GOTO lbl_1000 */ }
                v47 = new Object[1];
                v47[0] = var7_4;
                if (ux_.a(v47)) {
                    v48 = true;
                } else lbl_1000:
                // 3 sources

                {
                    v48 = false;
                }
                StringDecryptor.a("\u00fd", (Object)m4.x, (Object)new Object[]{v48}, (long)-5561296081655433235L, (long)var1_1);
                return;
            }
            if (v5 >= 0) break block153;
            ux_.l.player.setXRot((float)((double)var16_10 + ux_.c * var14_9 * 3.0));
            var16_10 = ux_.l.player.getXRot();
            try {
                if (var16_10 >= ux_.a) {
                }
                // pseudo: GOTO lbl48
            }
            catch (MatchException v49) {
                throw v49;
            }
            catch (MatchException v50) {
                throw v50;
            }
            catch (MatchException v51) {
                throw v51;
            }
            ux_.l.player.setXRot(ux_.a);
            ux_.C = false;
            // pseudo: GOTO lbl48
        }
        if (!(var16_10 > ux_.a)) { /* pseudo: GOTO lbl48 */ }
        ux_.l.player.setXRot((float)((double)var16_10 - ux_.c * var14_9) * 3.0f);
        var16_10 = ux_.l.player.getXRot();
        try {
            if (!(var16_10 <= ux_.a)) { /* pseudo: GOTO lbl48 */ }
        }
        catch (MatchException v52) {
            throw v52;
        }
        catch (MatchException v53) {
            throw v53;
        }
        ux_.l.player.setXRot(ux_.a);
        ux_.C = false;
        // pseudo: while (true)
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void d(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        block91: {
            block90: {
                double d;
                long l12;
                block94: {
                    block95: {
                        double d9;
                        double d10;
                        block89: {
                            double d11;
                            block88: {
                                block87: {
                                    long l13;
                                    block93: {
                                        block86: {
                                            block85: {
                                                l11 = (Long)objectArray[0];
                                                long l14 = l11 = G ^ l11;
                                                l10 = l14 ^ 0x4C3CE0C7136L;
                                                l13 = l14 ^ 0x7E45225EAF18L;
                                                l = l14 ^ 0x3DDC6D53D09FL;
                                                l12 = l14 ^ 0x7827641FBCB1L;
                                                CallSite callSite = StringDecryptor.a("r", (long)-2065592529952626151L, (long)l11);
                                                try {
                                                    if (ux_.l.player != null) break block85;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                j = false;
                                                m = false;
                                                return;
                                            }
                                            try {
                                                if (!ux_.l.player.isFallFlying()) break block86;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            i = true;
                                            break block93;
                                        }
                                        i = false;
                                        j = false;
                                        E = -1.0;
                                    }
                                    d = ux_.l.player.position().y;
                                    if (!j) break block90;
                                    Item item = tp_.a(new Object[]{ux_.l.player}).getItem();
                                    if (item != Items.ELYTRA) {
                                        Object[] objectArray2 = new Object[4];
                                        objectArray2[3] = new Object[0];
                                        objectArray2[2] = "You need to equip an elytra to fly";
                                        objectArray2[1] = StringDecryptor.a("\u00fd", (Object)m4.x, (long)-2113474724846686005L, (long)l11);
                                        objectArray2[0] = l13;
                                        ChatUtility.g(objectArray2);
                                        i = false;
                                        j = false;
                                        return;
                                    }
                                    try {
                                        if (!tp_.a(new Object[]{ux_.l.player}).nextDamageWillBreak()) break block87;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    Object[] objectArray3 = new Object[4];
                                    objectArray3[3] = new Object[0];
                                    objectArray3[2] = "Disabling, your elytra is about to break";
                                    objectArray3[1] = StringDecryptor.a("\u00fd", (Object)m4.x, (long)-2113474724846686005L, (long)l11);
                                    objectArray3[0] = l13;
                                    ChatUtility.g(objectArray3);
                                    i = false;
                                    j = false;
                                    return;
                                }
                                if (!ux_.l.player.isInWater()) {
                                    boolean bl;
                                    try {
                                        bl = ux_.l.player.isInLava();
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    if (!bl) break block88;
                                }
                                z = false;
                                B = false;
                                j = false;
                                return;
                            }
                            if (!r) break block94;
                            try {
                                s = false;
                                t = true;
                                Object[] objectArray4 = new Object[1];
                                objectArray4[0] = l12;
                                double d12 = d - (double)m4.x.B.b(objectArray4);
                                d11 = d12 == 0.0 ? 0 : (d12 > 0.0 ? 1 : -1);
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (d11 <= 0) break block89;
                            u = 0.3f;
                            break block95;
                        }
                        try {
                            d10 = d;
                            Object[] objectArray5 = new Object[1];
                            objectArray5[0] = l12;
                            d9 = m4.x.B.b(objectArray5) - 10;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (d10 > d9) {
                            v = 0.28475f;
                        }
                    }
                    double d13 = Math.max(u, v);
                    try {
                        if (!(p >= h + d13)) break block90;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    r = false;
                    t = false;
                    s = true;
                    n = 1.0;
                    break block90;
                }
                u = 0.0;
                v = 0.0;
                s = true;
                t = false;
                if (!(p <= g)) {
                    double d14;
                    try {
                        Object[] objectArray6 = new Object[1];
                        objectArray6[0] = l12;
                        double d15 = d - (double)(m4.x.B.b(objectArray6) - 10);
                        d14 = d15 == 0.0 ? 0 : (d15 > 0.0 ? 1 : -1);
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (d14 <= 0) break block90;
                }
                r = true;
                t = true;
                s = false;
            }
            if (k > 0) {
                int n;
                try {
                    n = k = k - 1;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (n != 0) break block91;
                m = true;
            }
        }
        if (m) {
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l10;
            ux_.b(objectArray7);
        }
        if (i) {
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = l;
            ux_.e(objectArray8);
            int n = ux_.l.level.getMinY();
            Vec3 vec3 = ux_.l.player.position();
            for (double d = vec3.y(); d > (double)n; d -= 1.0) {
                BlockPos blockPos = BlockPos.containing(vec3.x(), d, vec3.z());
                if (!ux_.l.level.getBlockState(blockPos).isAir()) {
                    E = vec3.y() - d;
                    break;
                }
                E = vec3.y();
            }
        } else {
            o = null;
        }
        if (StringDecryptor.a("r", (long)-2261772250882764248L, (long)l11) != false) return;
        StringDecryptor.a("r", "K3Whg", (long)-2143854280245189314L, (long)l11);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void e(Object[] objectArray) {
        block12: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)8312484232883583511L, (long)l);
            LocalPlayer localPlayer = ux_.l.player;
            if (callSite != null) {
                try {
                    if (localPlayer == null) break block12;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                localPlayer = ux_.l.player;
            }
            Vec3 vec3 = localPlayer.position();
            Vec3 vec32 = o;
            if (callSite != null) {
                block13: {
                    try {
                        if (vec32 != null) break block13;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    o = vec3;
                }
                vec32 = new Vec3(vec3.x - ux_.o.x, vec3.y - ux_.o.y, vec3.z - ux_.o.z);
            }
            Vec3 vec33 = vec32;
            Vec3 vec34 = new Vec3(vec3.x - ux_.o.x, 0.0, vec3.z - ux_.o.z);
            o = vec3;
            p = vec33.length();
            q = vec34.length();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void f(Object[] objectArray) {
        float f;
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        l = G ^ l;
        float f5 = Mth.wrapDegrees(ux_.l.player.getYRot());
        float f10 = Mth.wrapDegrees(ux_.l.player.getXRot());
        float f11 = 50.0f;
        CallSite callSite = StringDecryptor.a("r", (long)-8905960255709819605L, (long)l);
        float f12 = 30.0f;
        if (E > 50.0) {
            f = f11;
        } else {
            double d9;
            double d10;
            try {
                d10 = E;
                d9 = 20.0;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            f = d10 < d9 ? f12 : (float)((E - 20.0) / 30.0) * 20.0f + f12;
        }
        n = 3.0;
        ux_.l.player.setYRot((float)((double)f5 + 3.0 * d));
        ux_.l.player.setXRot((float)((double)f10 + c * n * d));
        f10 = ux_.l.player.getXRot();
        if (f10 >= f) {
            ux_.l.player.setXRot(f);
        }
    }

    private static void g(Object[] objectArray) {
        block3: {
            double d = (Double)objectArray[0];
            long l = (Long)objectArray[1];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-6501878484270814072L, (long)l);
            float f = ux_.l.player.getXRot();
            ux_.l.player.setXRot((float)((double)f + ux_.d * d));
            CallSite callSite2 = callSite;
            LocalPlayer localPlayer = ux_.l.player;
            if (callSite2 != null) {
                f = localPlayer.getXRot();
                if (!(f > 90.0f)) break block3;
                localPlayer = ux_.l.player;
            }
            localPlayer.setXRot(90.0f);
        }
    }

    static {
        G = 95707342389393L;
        long l = G ^ 0x7C16FE5399EBL;
        J = new HashMap(13);
        a = 0.0f;
        b = 2.1605124;
        c = 0.20545267;
        d = 10.0;
        e = -46.633514;
        f = 37.19872;
        g = 1.9102669;
        h = 2.3250866;
        k = 0;
        n = 1.0;
        u = 0.0;
        v = 0.0;
        y = false;
        z = false;
        A = false;
        B = false;
        C = false;
        D = 0.0;
    }

    private static String a(byte[] byArray) {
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

