/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.IntOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Timer;
import dev.boze.client.a__;
import dev.boze.client.gH;
import dev.boze.client.lc_;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.nL;
import dev.boze.client.r1;
import dev.boze.client.rv_;
import dev.boze.client.tm_;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;

public class lU
extends Module {
    public static final lU x;
    private final BooleanOption y;
    private final IntOption z;
    private final BooleanOption A;
    private final rv_ B;
    private final rv_ C;
    private final BooleanOption D;
    private final Timer E;
    private static final long F;
    private static final Map I;
    private static final long J;

    private lU() {
        long l;
        long l10 = l = F ^ 0x4EBE6480C756L;
        long l11 = l10 ^ 0x777DE6583398L;
        long l12 = l10 ^ 0x620C30D834B7L;
        long l13 = l10 ^ 0x493EE82635BAL;
        int n = (int)(l13 >>> 32);
        int n10 = (int)(l13 << 32 >>> 48);
        int n11 = (int)(l13 << 48 >>> 48);
        super("AutoBridge", "Automatically bridges for you", ModuleCategory.Legit, l12);
        this.y = new BooleanOption("AutoSneak", true, "Automatically sneaks at the edge of blocks");
        this.z = new IntOption(n, (short)n10, "Delay", 0, (char)n11, 0, (int)J, 1, "Auto Sneak delay", this.y);
        this.A = new BooleanOption("AutoPlace", true, "Automatically places blocks at the edge of blocks");
        this.B = new rv_("PlaceDelay", new double[]{1.5, 3.0}, 0.0, l11, 10.0, 0.1, "Delay to place in ticks", this.A);
        this.C = new rv_("PitchRange", new double[]{0.0, 90.0}, -90.0, 90.0, 1.0, "Only auto-bridges while your pitch is within this range");
        this.D = new BooleanOption("OnlyHolding", false, "Only auto-bridges while you are holding a block");
        this.E = new Timer();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        block8: {
            boolean bl;
            long l;
            block9: {
                int n;
                block7: {
                    long l10;
                    long l11 = l10 = F ^ 0x2FF4239333ADL;
                    l = l11 ^ 0x3E890286C520L;
                    long l12 = l11 ^ 0x28CC25FECD98L;
                    n = nL.l();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l12;
                        bl = r1.a(objectArray);
                        if (n != 0) break block7;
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
                        if (!bl) break block8;
                    }
                    bl = this.y.a();
                }
                try {
                    if (n != 0) break block9;
                    if (!bl) break block8;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = false;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = bl;
            objectArray[0] = l;
            tm_.a(objectArray);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gH var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v11 = null;
        Object[] v12 = new Object[0];
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object[] v16 = new Object[0];
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        boolean v27 = false;
        Object[] v28 = new Object[0];
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object[] v34 = new Object[0];
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object v42 = null;
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        Object v48 = null;
        Object v49 = null;
        Object[] v5 = new Object[0];
        Object v50 = null;
        Object v51 = null;
        Object v52 = null;
        Object v53 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        Object var16_9 = null;
        Object var17_10 = null;
        Object var18_11 = null;
        Object var19_12 = null;
        Object var20_13 = null;
        Object var21_14 = null;
        Object var22_15 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block105: {
            block104: {
                block103: {
                    block102: {
                        block101: {
                            block100: {
                                block99: {
                                    block98: {
                                        block97: {
                                            block94: {
                                                block95: {
                                                    block106: {
                                                        block96: {
                                                            block93: {
                                                                block91: {
                                                                    block92: {
                                                                        block90: {
                                                                            v0 = var2_2 = lU.F ^ 73855596703779L;
                                                                            var4_3 = v0 ^ 79071234442474L;
                                                                            var6_4 = v0 ^ 90533507548846L;
                                                                            var8_5 = v0 ^ 85654626676472L;
                                                                            var10_6 = v0 ^ 79832421335992L;
                                                                            var12_7 = v0 ^ 130710068197527L;
                                                                            var14_8 = v0 ^ 8307773756523L;
                                                                            var16_9 = nL.l();
                                                                            try {
                                                                                v1 = new Object[2];
                                                                                v1[1] = var8_5;
                                                                                v1[0] = false;
                                                                                v2 = lc_.a(v1);
                                                                                if (var16_9 != 0) break block90;
                                                                            }
                                                                            catch (MatchException v3) {
                                                                                try {
                                                                                    throw new RuntimeException(v3);
                                                                                }
                                                                                catch (MatchException v4) {
                                                                                    throw new RuntimeException(v4);
                                                                                }
                                                                            }
                                                                            {
                                                                                if (v2 != false) return;
                                                                            }
                                                                            v5 = new Object[2];
                                                                            v5[1] = var4_3;
                                                                            v5[0] = a__.Vanilla;
                                                                            v2 = var1_1.a(v5);
                                                                        }
                                                                        if (v2) {
                                                                            return;
                                                                        }
                                                                        var17_10 = lU.l.player.getXRot();
                                                                        try {
                                                                            v6 = this.D.a().booleanValue();
                                                                            if (var16_9 != 0) break block91;
                                                                        }
                                                                        catch (MatchException v7) {
                                                                            try {
                                                                                throw new RuntimeException(v7);
                                                                            }
                                                                            catch (MatchException v8) {
                                                                                try {
                                                                                    throw new RuntimeException(v8);
                                                                                }
                                                                                catch (MatchException v9) {
                                                                                    try {
                                                                                        throw new RuntimeException(v9);
                                                                                    }
                                                                                    catch (MatchException v10) {
                                                                                        throw new RuntimeException(v10);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        {
                                                                            if (v6 == 0) break block92;
                                                                            v11 = lU.l.player.getMainHandItem().getItem() instanceof BlockItem;
                                                                        }
                                                                        if (!v11) { /* pseudo: GOTO lbl_1000 */ }
                                                                    }
                                                                    v12 = new Object[1];
                                                                    v12[0] = var12_7;
                                                                    cfr_temp_0 = (double)var17_10 - this.C.b(v12);
                                                                    v6 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                }
                                                                try {
                                                                    if (var16_9 != 0) break block93;
                                                                }
                                                                catch (MatchException v13) {
                                                                    try {
                                                                        throw new RuntimeException(v13);
                                                                    }
                                                                    catch (MatchException v14) {
                                                                        try {
                                                                            throw new RuntimeException(v14);
                                                                        }
                                                                        catch (MatchException v15) {
                                                                            throw new RuntimeException(v15);
                                                                        }
                                                                    }
                                                                }
                                                                {
                                                                    if (v6 < 0) { /* pseudo: GOTO lbl_1000 */ }
                                                                    v16 = new Object[1];
                                                                    v16[0] = var10_6;
                                                                    cfr_temp_1 = (double)var17_10 - this.C.c(v16);
                                                                    // pseudo: if ((cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1)) <= 0) goto lbl_1000
                                                                }
lbl_1000:
                                                                // 3 sources

                                                                {
                                                                    v6 = 1;
                                                                    // pseudo: GOTO lbl100
                                                                }
lbl_1000:
                                                                // 1 sources

                                                                {
                                                                    v6 = 0;
                                                                }
                                                            }
                                                            var18_11 = v6;
                                                            try {
                                                                v17 = this.y.a().booleanValue();
                                                                if (var16_9 != 0) break block94;
                                                                if (v17 == 0) break block95;
                                                            }
                                                            catch (MatchException v18) {
                                                                throw new RuntimeException(v18);
                                                            }
                                                            var19_12 = lU.l.player.position();
                                                            var20_13 = new Vec3(lU.l.player.getX() - lU.l.player.xo, lU.l.player.getY() - lU.l.player.yo, lU.l.player.getZ() - lU.l.player.zo);
                                                            var19_12 = var19_12.add(var20_13.scale(this.z.a(new Object[0]).intValue()));
                                                            var21_14 = BlockPos.containing((Position)var19_12).below();
                                                            try {
                                                                v19 = var18_11;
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
                                                                if (v19 != 0) break block96;
                                                            }
                                                            v22 = lU.l.player.onGround();
                                                            try {
                                                                try {
                                                                    if (!v22) break block96;
                                                                }
                                                                catch (MatchException v23) {
                                                                    throw new RuntimeException(v23);
                                                                }
                                                                v24 = lU.l.level.getBlockState(var21_14).getCollisionShape(lU.l.level, var21_14).isEmpty();
                                                            }
                                                            catch (MatchException v25) {
                                                                throw new RuntimeException(v25);
                                                            }
                                                            try {
                                                                if (!v24) break block96;
                                                            }
                                                            catch (MatchException v26) {
                                                                throw new RuntimeException(v26);
                                                            }
                                                            v27 = true;
                                                            break block106;
                                                        }
                                                        v27 = false;
                                                    }
                                                    v28 = new Object[2];
                                                    v28[1] = v27;
                                                    v28[0] = var6_4;
                                                    tm_.a(v28);
                                                }
                                                v17 = var18_11;
                                            }
                                            try {
                                                if (var16_9 != 0) break block97;
                                                if (v17 != 0) {
                                                    return;
                                                }
                                            }
                                            catch (MatchException v29) {
                                                throw new RuntimeException(v29);
                                            }
                                            v17 = (int)this.A.a().booleanValue();
                                        }
                                        try {
                                            if (var16_9 != 0) break block98;
                                        }
                                        catch (MatchException v30) {
                                            try {
                                                throw new RuntimeException(v30);
                                            }
                                            catch (MatchException v31) {
                                                throw new RuntimeException(v31);
                                            }
                                        }
                                        {
                                            if (v17 == 0) return;
                                        }
                                        v17 = lU.l.player.getMainHandItem().getItem() instanceof BlockItem;
                                    }
                                    try {
                                        if (var16_9 != 0) break block99;
                                    }
                                    catch (MatchException v32) {
                                        try {
                                            throw new RuntimeException(v32);
                                        }
                                        catch (MatchException v33) {
                                            throw new RuntimeException(v33);
                                        }
                                    }
                                    {
                                        if (v17 == 0) return;
                                    }
                                    v34 = new Object[2];
                                    v34[1] = this.B.d(new Object[0]) * 50.0;
                                    v34[0] = var14_8;
                                    v17 = (int)this.E.a(v34);
                                }
                                try {
                                    if (v17 == 0) return;
                                }
                                catch (MatchException v35) {
                                    try {
                                        throw new RuntimeException(v35);
                                    }
                                    catch (MatchException v36) {
                                        try {
                                            throw new RuntimeException(v36);
                                        }
                                        catch (MatchException v37) {
                                            throw new RuntimeException(v37);
                                        }
                                    }
                                }
                                {
                                    v38 = lU.l.hitResult;
                                    if (var16_9 != 0) break block100;
                                    if (v38 == null) return;
                                }
                                v38 = lU.l.hitResult;
                            }
                            try {
                                if (var16_9 != 0) break block101;
                            }
                            catch (MatchException v39) {
                                try {
                                    throw new RuntimeException(v39);
                                }
                                catch (MatchException v40) {
                                    throw new RuntimeException(v40);
                                }
                            }
                            {
                                if (v38.getType() != HitResult.Type.BLOCK) return;
                            }
                            v38 = lU.l.hitResult;
                        }
                        var19_12 = (BlockHitResult)v38;
                        var20_13 = var19_12.getBlockPos().offset(0, 0, 0);
                        try {
                            v41 = var19_12.getDirection();
                            v42 = Direction.UP;
                            if (var16_9 != 0) break block102;
                        }
                        catch (MatchException v43) {
                            try {
                                throw new RuntimeException(v43);
                            }
                            catch (MatchException v44) {
                                throw new RuntimeException(v44);
                            }
                        }
                        {
                            if (v41 == v42) return;
                        }
                        v41 = var19_12.getDirection();
                        v42 = Direction.DOWN;
                    }
                    if (v41 == v42) {
                        return;
                    }
                    var21_14 = var20_13.relative(var19_12.getDirection());
                    try {
                        v45 = lU.l.level.isUnobstructed(lU.l.level.getBlockState(var21_14), var21_14, CollisionContext.empty());
                        if (var16_9 != 0) break block103;
                        if (v45 == 0) {
                            return;
                        }
                    }
                    catch (MatchException v46) {
                        throw new RuntimeException(v46);
                    }
                    cfr_temp_2 = (double)var20_13.getY() - (Math.floor(lU.l.player.getY()) - 1.0);
                    v45 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                }
                try {
                    if (var16_9 != 0) break block104;
                }
                catch (MatchException v47) {
                    try {
                        throw new RuntimeException(v47);
                    }
                    catch (MatchException v48) {
                        try {
                            throw new RuntimeException(v48);
                        }
                        catch (MatchException v49) {
                            throw new RuntimeException(v49);
                        }
                    }
                }
                {
                    if (v45 != 0) return;
                    cfr_temp_3 = lU.l.player.position().distanceTo(lU.l.hitResult.getLocation()) - 3.0;
                    v45 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                }
            }
            try {
                if (v45 >= 0) return;
                v50 = lU.l.player;
            }
            catch (MatchException v51) {
                throw new RuntimeException(v51);
            }
            var22_15 = v50.getItemInHand(InteractionHand.MAIN_HAND);
            try {
                if (var16_9 != 0) break block105;
            }
            catch (MatchException v52) {
                try {
                    throw new RuntimeException(v52);
                }
                catch (MatchException v53) {
                    throw new RuntimeException(v53);
                }
            }
            {
                if (var22_15.getItem() instanceof BlockItem == false) return;
            }
            ((KeyBindingAccessor)lU.l.options.keyUse).setClickCount(1);
            this.E.a(new Object[0]);
        }
        this.B.e(new Object[0]);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        F = 100558184854061L;
        I = new HashMap(13);
        long l = F ^ 0x66EF0A8FE985L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 1647647296805682066L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                J = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new lU();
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

