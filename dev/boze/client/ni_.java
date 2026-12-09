/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.common.collect.Streams;
import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.cD;
import dev.boze.client.cE;
import dev.boze.client.ct_;
import dev.boze.client.f9;
import dev.boze.client.fW;
import dev.boze.client.gI;
import dev.boze.client.gt_;
import dev.boze.client.mixin.LivingEntityAccessor;
import dev.boze.client.mixininterfaces.IVec3d;
import dev.boze.client.r1;
import dev.boze.client.sH;
import dev.boze.client.s_;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class ni_
extends Module {
    public static final ni_ x;
    private BooleanOption y;
    private ModeOption z;
    private BooleanOption A;
    private BooleanOption B;
    private ModeOption C;
    private ModeOption D;
    private IntOption E;
    private DoubleOption F;
    public BooleanOption G;
    private final BlockPos.MutableBlockPos H;
    private int I;
    private int J;
    private boolean K;
    private boolean L;
    private boolean M;
    private static final long N;
    private static final Map Q;

    public ni_() {
        long l;
        long l10 = l = N ^ 0x3D697D973503L;
        long l11 = l10 ^ 0x2FB6A3274274L;
        long l12 = l10 ^ 0x5F42AE2E0C4BL;
        long l13 = l10 ^ 0x1D078C1DD75BL;
        long l14 = l10 ^ 0x363554E3D656L;
        int n = (int)(l14 >>> 32);
        int n10 = (int)(l14 << 32 >>> 48);
        int n11 = (int)(l14 << 48 >>> 48);
        super("Jesus", "Allows you to walk on water and more", ModuleCategory.Movement, l13);
        this.y = new BooleanOption("Water", true, "Walk on water");
        this.z = new ModeOption("Mode", cD.Normal, "Water jesus mode", l11, (Option)this.y);
        this.A = new BooleanOption("Extinguish", true, l12, "Extinguish fire when walking on water", (Option)this.y);
        this.B = new BooleanOption("Lava", true, "Walk on lava");
        this.C = new ModeOption("Mode", cD.Normal, "Lava jesus mode", l11, (Option)this.B);
        this.D = new ModeOption("NoSetback", cE.Water, "Don't jesus when falling into liquid at high speeds");
        this.E = new IntOption(n, (short)n10, "Height", 10, (char)n11, 1, 50, 1, "Min height for NoSetback", this.D);
        this.F = new DoubleOption("Strength", 0.1, 0.01, 0.2, 0.01, "Upward motion applied each tick in Dolphin mode\n", () -> {
            cD cD2;
            Enum enum_;
            long l = N ^ 0x50093C850FC4L;
            String string = ct_.b();
            try {
                enum_ = this.z.a();
                cD2 = cD.Dolphin;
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
                if (enum_ == cD2) return true;
            }
            try {
                if (this.C.a() != cD.Dolphin) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.G = new BooleanOption("Snow", true, "Walk on powdered snow");
        this.H = new BlockPos.MutableBlockPos();
        this.I = 10;
        this.J = 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block9: {
            long l = (Long)objectArray[0];
            long l10 = l;
            long l11 = l10 ^ 0x6F0EA9EC19B3L;
            long l12 = l10 ^ 0x3A0DF4F21C33L;
            long l13 = l10 ^ 0x5C3B0B1052DEL;
            long l14 = l10 ^ 0x13F9C8F03446L;
            this.M = sH.a();
            CallSite callSite = StringDecryptor.a("r", (long)-452416080885410232L, (long)l);
            ni_ ni_2 = this;
            if (callSite != null) {
                try {
                    if (!ni_2.M) break block9;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l11;
                this.K = sH.h(objectArray2);
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l13;
                this.L = sH.i(objectArray3);
                ni_2 = this;
            }
            boolean bl = ni_2.z.a() == cD.Normal;
            if (l > 0L) {
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = l14;
                objectArray4[0] = bl;
                sH.i(objectArray4);
                bl = this.C.a() == cD.Normal;
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l12;
            objectArray5[0] = bl;
            sH.j(objectArray5);
        }
    }

    @Override
    public void l() {
        block6: {
            boolean bl;
            long l;
            long l10 = l = N ^ 0x232886412214L;
            long l11 = l10 ^ 0x7F04BFFAE265L;
            long l12 = l10 ^ 0x56F083F8CA10L;
            String string = ct_.b();
            try {
                if (!this.M) break block6;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                try {
                    if (!sH.a()) break block6;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l12;
                objectArray[0] = this.K;
                sH.i(objectArray);
                bl = this.L;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l11;
            objectArray[0] = bl;
            sH.j(objectArray);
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
    private void a(gt_ var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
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
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object[] v3 = new Object[0];
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object[] v37 = new Object[0];
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        Object[] v41 = new Object[0];
        Object v42 = null;
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        Object v48 = null;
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
        long var10_6 = 0L;
        Object var12_7 = null;
        Object var13_8 = null;
        Object var15_9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block109: {
            block108: {
                block107: {
                    block106: {
                        block105: {
                            block102: {
                                block104: {
                                    block103: {
                                        block101: {
                                            block100: {
                                                v0 = var2_2 = ni_.N ^ 10847336460041L;
                                                var4_3 = v0 ^ 891029809683L;
                                                var6_4 = v0 ^ 2444710707333L;
                                                var8_5 = v0 ^ 118523106747909L;
                                                var10_6 = v0 ^ 87355519112003L;
                                                var12_7 = ct_.b();
                                                try {
                                                    v1 = new Object[1];
                                                    v1[0] = var6_4;
                                                    if (!r1.a(v1)) {
                                                        return;
                                                    }
                                                }
                                                catch (MatchException v2) {
                                                    throw new RuntimeException(v2);
                                                }
                                                try {
                                                    v3 = new Object[1];
                                                    v3[0] = var4_3;
                                                    v4 = this.a(v3);
                                                }
                                                catch (MatchException v5) {
                                                    throw new RuntimeException(v5);
                                                }
                                                if (v4) {
                                                    return;
                                                }
                                                try {
                                                    v6 = this.z.a();
                                                    v7 = cD.Strict;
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
                                                            try {
                                                                throw new RuntimeException(v10);
                                                            }
                                                            catch (MatchException v11) {
                                                                throw new RuntimeException(v11);
                                                            }
                                                        }
                                                    }
                                                }
                                                {
                                                    if (v6 != v7) break block100;
                                                    if (ni_.l.player.isInWater()) break block101;
                                                }
                                            }
                                            try {
                                                if (this.C.a() != cD.Strict) break block102;
                                            }
                                            catch (MatchException v12) {
                                                try {
                                                    throw new RuntimeException(v12);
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
                                            }
                                            {
                                                v16 = ni_.l.player.isInLava();
                                                if (!v16) break block102;
                                            }
                                        }
                                        v17 = ni_.l.player.isInLava();
                                        if (!v17) { /* pseudo: GOTO lbl91 */ }
                                        var13_8 = ni_.l.player.getFluidHeight(FluidTags.LAVA);
                                        try {
                                            break block103;
lbl91:
                                            // 1 sources

                                            v18 = ni_.l.player;
                                        }
                                        catch (MatchException v19) {
                                            throw new RuntimeException(v19);
                                        }
                                        var13_8 = v18.getFluidHeight(FluidTags.WATER);
                                    }
                                    var15_9 = ni_.l.player.getFluidJumpThreshold();
                                    try {
                                        v20 = ni_.l.player.isInWater();
                                    }
                                    catch (MatchException v21) {
                                        try {
                                            throw new RuntimeException(v21);
                                        }
                                        catch (MatchException v22) {
                                            try {
                                                throw new RuntimeException(v22);
                                            }
                                            catch (MatchException v23) {
                                                try {
                                                    throw new RuntimeException(v23);
                                                }
                                                catch (MatchException v24) {
                                                    try {
                                                        throw new RuntimeException(v24);
                                                    }
                                                    catch (MatchException v25) {
                                                        try {
                                                            throw new RuntimeException(v25);
                                                        }
                                                        catch (MatchException v26) {
                                                            throw new RuntimeException(v26);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    {
                                        if (!v20) { /* pseudo: GOTO lbl_1000 */ }
                                        if ((var13_8 == var15_9 ? 0 : (var13_8 > var15_9 ? 1 : -1)) <= 0) { /* pseudo: GOTO lbl_1000 */ }
                                    }
                                    ((LivingEntityAccessor)ni_.l.player).swimUpwards(FluidTags.WATER);
                                    break block102;
                                    // 2 sources

                                    {
                                        v27 = ni_.l.player.onGround();
                                    }
                                    try {
                                        if (!v27) break block104;
                                    }
                                    catch (MatchException v28) {
                                        try {
                                            throw new RuntimeException(v28);
                                        }
                                        catch (MatchException v29) {
                                            try {
                                                throw new RuntimeException(v29);
                                            }
                                            catch (MatchException v30) {
                                                try {
                                                    throw new RuntimeException(v30);
                                                }
                                                catch (MatchException v31) {
                                                    throw new RuntimeException(v31);
                                                }
                                            }
                                        }
                                    }
                                    {
                                        if ((var13_8 == var15_9 ? 0 : (var13_8 < var15_9 ? -1 : 1)) > 0) break block104;
                                    }
                                    try {
                                        if (((LivingEntityAccessor)ni_.l.player).getJumpCooldown() != 0) break block104;
                                        ni_.l.player.jumpFromGround();
                                        ((LivingEntityAccessor)ni_.l.player).setJumpCooldown(10);
                                        break block102;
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
                                ((LivingEntityAccessor)ni_.l.player).swimUpwards(FluidTags.LAVA);
                            }
                            try {
                                try {
                                    if (!ni_.l.player.isInWater()) break block105;
                                }
                                catch (MatchException v34) {
                                    throw new RuntimeException(v34);
                                }
                            }
                            catch (MatchException v35) {
                                try {
                                    throw new RuntimeException(v35);
                                }
                                catch (MatchException v36) {
                                    throw new RuntimeException(v36);
                                }
                            }
                            {
                                v37 = new Object[1];
                                v37[0] = var10_6;
                                // pseudo: if (this.d((Object[])v37)) goto lbl201
                            }
lbl200:
                            // 1 sources

                            return;
                        }
                        try {
                            try {
                                if (!ni_.l.player.isInLava()) break block106;
                            }
                            catch (MatchException v38) {
                                throw new RuntimeException(v38);
                            }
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
                            v41 = new Object[1];
                            v41[0] = var8_5;
                            // pseudo: if (this.e((Object[])v41)) goto lbl226
                        }
lbl225:
                        // 1 sources

                        return;
                    }
                    try {
                        v42 = ni_.l.player.isInWater();
                    }
                    catch (MatchException v43) {
                        throw new RuntimeException(v43);
                    }
                    try {
                        if (v42) break block107;
                    }
                    catch (MatchException v44) {
                        try {
                            throw new RuntimeException(v44);
                        }
                        catch (MatchException v45) {
                            try {
                                throw new RuntimeException(v45);
                            }
                            catch (MatchException v46) {
                                throw new RuntimeException(v46);
                            }
                        }
                    }
                    {
                        v47 = ni_.l.player.isInLava();
                        if (!v47) break block108;
                    }
                }
                ((IVec3d)ni_.l.player.getDeltaMovement()).setY(0.11);
                this.I = 0;
                return;
            }
            try {
                try {
                    if (this.I == 0) {
                    }
                    // pseudo: GOTO lbl_1000
                }
                catch (MatchException v48) {
                    throw new RuntimeException(v48);
                }
                ((IVec3d)ni_.l.player.getDeltaMovement()).setY(0.3);
                break block109;
            }
            catch (MatchException v49) {
                try {
                    throw new RuntimeException(v49);
                }
                catch (MatchException v50) {
                    try {
                        throw new RuntimeException(v50);
                    }
                    catch (MatchException v51) {
                        throw new RuntimeException(v51);
                    }
                }
            }
            // 1 sources

            {
                v52 = this.I;
            }
            try {
                if (v52 == 1) {
                    ((IVec3d)ni_.l.player.getDeltaMovement()).setY(0.0);
                }
            }
            catch (MatchException v53) {
                throw new RuntimeException(v53);
            }
        }
        ++this.I;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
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
        Object[] v42 = new Object[0];
        Object v43 = null;
        Object v44 = null;
        Object[] v45 = new Object[0];
        Object v46 = null;
        Object v47 = null;
        Object[] v49 = new Object[0];
        Object v5 = null;
        Object[] v50 = new Object[0];
        Object[] v51 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        Object var12_7 = null;
        Object var13_8 = null;
        Object var14_9 = null;
        Object var15_10 = null;
        Object var16_11 = null;
        Object var17_12 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block123: {
            block124: {
                block121: {
                    block131: {
                        block130: {
                            block120: {
                                block129: {
                                    block119: {
                                        block117: {
                                            block118: {
                                                block128: {
                                                    block115: {
                                                        block116: {
                                                            block113: {
                                                                block127: {
                                                                    block112: {
                                                                        block126: {
                                                                            var2_2 = (Long)var1_1[0];
                                                                            v0 = var2_2 = ni_.N ^ var2_2;
                                                                            var4_3 = v0 ^ 32282811006800L;
                                                                            var6_4 = v0 ^ 114923147259912L;
                                                                            var8_5 = v0 ^ 126232648534670L;
                                                                            var10_6 = v0 ^ 111671377772829L;
                                                                            var12_7 = StringDecryptor.a("r", (long)248974934427004036L, (long)var2_2);
                                                                            v1 = this;
                                                                            if (var12_7 == null) break block126;
                                                                            try {
                                                                                if (v1.y.a().booleanValue()) {
                                                                                }
                                                                                // pseudo: GOTO lbl_1000
                                                                            }
                                                                            catch (MatchException v2) {
                                                                                throw v2;
                                                                            }
                                                                            catch (MatchException v3) {
                                                                                throw v3;
                                                                            }
                                                                            v1 = this;
                                                                        }
                                                                        if (v1.z.a() != cD.Dolphin) { /* pseudo: GOTO lbl_1000 */ }
                                                                        try {
                                                                            v4 = ni_.l.player.isInWater();
                                                                            if (var12_7 == null) break block112;
                                                                        }
                                                                        catch (MatchException v5) {
                                                                            throw v5;
                                                                        }
                                                                        catch (MatchException v6) {
                                                                            throw v6;
                                                                        }
                                                                        if (v4) {
                                                                            v4 = true;
                                                                        } else lbl_1000:
                                                                        // 3 sources

                                                                        {
                                                                            v4 = false;
                                                                        }
                                                                    }
                                                                    var13_8 = v4;
                                                                    v7 = this;
                                                                    if (var2_2 <= 0L || var12_7 == null) break block127;
                                                                    try {
                                                                        if (v7.B.a().booleanValue()) {
                                                                        }
                                                                        // pseudo: GOTO lbl_1000
                                                                    }
                                                                    catch (MatchException v8) {
                                                                        throw v8;
                                                                    }
                                                                    catch (MatchException v9) {
                                                                        throw v9;
                                                                    }
                                                                    v7 = this;
                                                                }
                                                                if (v7.C.a() != cD.Dolphin) { /* pseudo: GOTO lbl_1000 */ }
                                                                try {
                                                                    v10 = ni_.l.player.isInLava();
                                                                    if (var12_7 == null) break block113;
                                                                }
                                                                catch (MatchException v11) {
                                                                    throw v11;
                                                                }
                                                                catch (MatchException v12) {
                                                                    throw v12;
                                                                }
                                                                if (v10) {
                                                                    v10 = true;
                                                                } else lbl_1000:
                                                                // 3 sources

                                                                {
                                                                    v10 = false;
                                                                }
                                                            }
                                                            var14_9 = v10;
                                                            v13 = var13_8;
                                                            if (var12_7 != null) {
                                                                block114: {
                                                                    try {
                                                                        if (v13) break block114;
                                                                    }
                                                                    catch (MatchException v14) {
                                                                        throw v14;
                                                                    }
                                                                    catch (MatchException v15) {
                                                                        throw v15;
                                                                    }
                                                                    v13 = var14_9;
                                                                    v16 = var12_7;
                                                                    if (var2_2 <= 0L) break block115;
                                                                    if (v16 == null) break block116;
                                                                    if (!v13) {
                                                                        return false;
                                                                    }
                                                                }
                                                                v13 = ni_.l.options.keyShift.isDown();
                                                            }
                                                        }
                                                        if (var2_2 <= 0L) break block128;
                                                        v16 = var12_7;
                                                    }
                                                    if (v16 == null) break block128;
                                                    try {
                                                        if (v13) {
                                                            return false;
                                                        }
                                                    }
                                                    catch (MatchException v19) {
                                                        throw v19;
                                                    }
                                                    catch (MatchException v20) {
                                                        throw v20;
                                                    }
                                                    v21 = this;
                                                    if (var12_7 == null) break block129;
                                                    v13 = v21.A.a();
                                                }
                                                if (var2_2 <= 0L) { /* pseudo: GOTO lbl110 */ }
                                                if (!v13) break block119;
                                                try {
                                                    v13 = var13_8;
lbl110:
                                                    // 2 sources

                                                    v22 = var12_7;
                                                    if (var2_2 <= 0L) break block117;
                                                    if (v22 == null) break block118;
                                                }
                                                catch (MatchException v23) {
                                                    throw v23;
                                                }
                                                catch (MatchException v24) {
                                                    throw v24;
                                                }
                                                if (!v13) break block119;
                                                v13 = ni_.l.player.isOnFire();
                                            }
                                            v22 = var12_7;
                                        }
                                        if (v22 == null) return v13;
                                        if (v13) {
                                            return false;
                                        }
                                    }
                                    v21 = this;
                                }
                                var15_10 = (cE)v21.D.a();
                                if (var2_2 <= 0L || !var13_8) break block130;
                                try {
                                    v26 = var15_10;
                                    v27 = cE.Water;
                                    if (var2_2 < 0L || var12_7 == null) break block120;
                                }
                                catch (MatchException v28) {
                                    throw v28;
                                }
                                catch (MatchException v29) {
                                    throw v29;
                                }
                                if (v26 != v27) {
                                }
                                // pseudo: GOTO lbl_1000
                                v26 = var15_10;
                                v27 = cE.Both;
                            }
                            if (v26 == v27) lbl_1000:
                            // 2 sources

                            {
                                v31 = 1;
                                break block121;
                            } else {
                                v31 = 0;
                            }
                            break block121;
                        }
                        v32 = var15_10;
                        v33 = cE.Lava;
                        if (var2_2 <= 0L || var12_7 == null) break block131;
                        try {
                            if (v32 != v33) {
                            }
                            // pseudo: GOTO lbl_1000
                        }
                        catch (MatchException v34) {
                            throw v34;
                        }
                        catch (MatchException v35) {
                            throw v35;
                        }
                        v32 = var15_10;
                        v33 = cE.Both;
                    }
                    if (v32 == v33) lbl_1000:
                    // 2 sources

                    {
                        v31 = 1;
                    } else {
                        v31 = 0;
                    }
                }
                v36 /* !! */  = var16_11 = v31;
                if (var12_7 != null) {
                    block122: {
                        try {
                            if (v36 /* !! */  == 0) break block122;
                        }
                        catch (MatchException v37) {
                            throw v37;
                        }
                        catch (MatchException v38) {
                            throw v38;
                        }
                        cfr_temp_0 = ni_.l.player.fallDistance - (double)this.E.a(new Object[0]).intValue();
                        v36 /* !! */  = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                        v39 = var12_7;
                        if (var2_2 < 0L) break block123;
                        if (v39 == null) break block124;
                        if (v36 /* !! */  > 0) {
                            return false;
                        }
                    }
                    v42 = new Object[3];
                    v42[2] = var14_9;
                    v42[1] = 1.0E-4;
                    v42[0] = var4_3;
                    v36 /* !! */  = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)v42, (long)75607233110332836L, (long)var2_2);
                }
            }
            v39 = var12_7;
        }
        if (var2_2 > 0L) {
            if (v39 != null) {
                try {
                    if (v36 /* !! */  == 0) {
                        return true;
                    }
                }
                catch (MatchException v43) {
                    throw v43;
                }
                catch (MatchException v44) {
                    throw v44;
                }
                v45 = new Object[3];
                v45[2] = var14_9;
                v45[1] = 0.2;
                v45[0] = var4_3;
                v36 /* !! */  = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)v45, (long)75607233110332836L, (long)var2_2);
            }
            v39 = var12_7;
        }
        if (v39 != null) {
            block125: {
                try {
                    if (v36 /* !! */  == 0) break block125;
                }
                catch (MatchException v46) {
                    throw v46;
                }
                catch (MatchException v47) {
                    throw v47;
                }
                ((IVec3d)ni_.l.player.getDeltaMovement()).setY(0.18);
                if (var12_7 != null) return true;
            }
            v49 = new Object[1];
            v49[0] = var8_5;
            v36 /* !! */  = s_.m(v49);
        }
        if (v36 /* !! */  != 0) {
            v50 = new Object[1];
            v50[0] = var10_6;
            v51 = new Object[2];
            v51[1] = var6_4;
            v51[0] = s_.a(v50);
            var17_12 = s_.a(v51);
            ((IVec3d)ni_.l.player.getDeltaMovement()).set(var17_12.x, this.F.a(new Object[0]), var17_12.z);
            if (var2_2 <= 0L) return true;
            if (var12_7 != null) return true;
        }
        ((IVec3d)ni_.l.player.getDeltaMovement()).setY(this.F.a(new Object[0]));
        return true;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        CallSite callSite;
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        boolean bl = (Boolean)objectArray[2];
        l = N ^ l;
        AABB aABB = ni_.l.player.getBoundingBox();
        double d9 = aABB.minY + d;
        int n = 0;
        CallSite callSite2 = StringDecryptor.a("r", (long)6895226086875279424L, (long)l);
        block21: do {
            if (n >= 2) return 1 != 0;
            int n10 = 0;
            if (callSite2 == null) return n10 != 0;
            int n11 = n10;
            while (true) {
                block32: {
                    FlowingFluid flowingFluid;
                    Fluid fluid;
                    block35: {
                        BlockState blockState;
                        block34: {
                            FlowingFluid flowingFluid2;
                            Fluid fluid2;
                            block31: {
                                double d10;
                                BlockPos.MutableBlockPos mutableBlockPos;
                                block33: {
                                    block30: {
                                        if (n11 >= 2 && l >= 0L) {
                                            ++n;
                                            break;
                                        }
                                        callSite = callSite2;
                                        if (l <= 0L) continue block21;
                                        if (callSite == null) break;
                                        mutableBlockPos = this.H;
                                        if (n != 0) break block30;
                                        d10 = aABB.minX;
                                        break block33;
                                        if (true) { // pseudo catch (MatchException matchException)
                                            throw matchException;
                                        }
                                    }
                                    d10 = aABB.maxX;
                                }
                                mutableBlockPos.set(d10, d9, n11 == 0 ? aABB.minZ : aABB.maxZ);
                                blockState = ni_.l.level.getBlockState(this.H);
                                if (l <= 0L || !bl) break block34;
                                fluid2 = blockState.getFluidState().getType();
                                flowingFluid2 = Fluids.LAVA;
                                if (l >= 0L) {
                                }
                                break block31;
                                if (fluid2 != flowingFluid2) {
                                }
                                break block32;
                                fluid2 = blockState.getFluidState().getType();
                                flowingFluid2 = Fluids.FLOWING_LAVA;
                                break block31;
                                if (true) { // pseudo catch (MatchException matchException)
                                    throw matchException;
                                }
                            }
                            if (fluid2 != flowingFluid2) {
                                return false;
                            }
                            break block32;
                        }
                        fluid = blockState.getFluidState().getType();
                        flowingFluid = Fluids.WATER;
                        if (l >= 0L) {
                            if (fluid != flowingFluid) {
                            }
                            break block32;
                            fluid = blockState.getFluidState().getType();
                            flowingFluid = Fluids.FLOWING_WATER;
                            break block35;
                            if (true) { // pseudo catch (MatchException matchException)
                                throw matchException;
                            }
                        }
                    }
                    if (fluid != flowingFluid) {
                        return false;
                    }
                }
                ++n11;
            }
            callSite = callSite2;
        } while (callSite != null);
        return 1 != 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(f9 var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object[] v16 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        block24: {
            v0 = var2_2 = ni_.N ^ 38896312411488L;
            var4_3 = v0 ^ 71975480093804L;
            var6_4 = v0 ^ 111939161102634L;
            var8_5 = ct_.b();
            try {
                v1 = var1_1.d.getType();
                v2 = Fluids.WATER;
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
                if (v1 == v2) { /* pseudo: GOTO lbl_1000 */ }
            }
            try {
                try {
                    if (var1_1.d.getType() != Fluids.FLOWING_WATER) break block24;
                }
                catch (MatchException v5) {
                    throw new RuntimeException(v5);
                }
            }
            catch (MatchException v6) {
                try {
                    throw new RuntimeException(v6);
                }
                catch (MatchException v7) {
                    try {
                        throw new RuntimeException(v7);
                    }
                    catch (MatchException v8) {
                        throw new RuntimeException(v8);
                    }
                }
            }
            // 2 sources

            {
                v9 = new Object[1];
                v9[0] = var6_4;
                if (!this.d(v9)) break block24;
            }
            var1_1.b(new Object[]{true});
            return;
        }
        try {
            try {
                if (var1_1.d.getType() != Fluids.LAVA) {
                }
                // pseudo: GOTO lbl_1000
            }
            catch (MatchException v10) {
                throw new RuntimeException(v10);
            }
            v11 = var1_1.d.getType();
            v12 = Fluids.FLOWING_LAVA;
        }
        catch (MatchException v13) {
            throw new RuntimeException(v13);
        }
        try {
            if (v11 != v12) return;
        }
        catch (MatchException v14) {
            try {
                throw new RuntimeException(v14);
            }
            catch (MatchException v15) {
                throw new RuntimeException(v15);
            }
        }
        // 2 sources

        {
            v16 = new Object[1];
            v16[0] = var4_3;
            if (this.e(v16) == false) return;
        }
        var1_1.b(new Object[]{true});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gI var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object[] v13 = new Object[0];
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object[] v21 = new Object[0];
        Object v22 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_6 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        v0 = var2_2 = ni_.N ^ 67896779633397L;
        var4_3 = v0 ^ 59531750120825L;
        var6_4 = v0 ^ 105373455383545L;
        var8_5 = v0 ^ 135716376088255L;
        var10_6 = ct_.b();
        try {
            v1 = new Object[1];
            v1[0] = var4_3;
            if (!r1.a(v1)) {
                return;
            }
        }
        catch (MatchException v2) {
            throw new RuntimeException(v2);
        }
        try {
            v3 = var1_1.b.getFluidState().isEmpty();
        }
        catch (MatchException v4) {
            throw new RuntimeException(v4);
        }
        if (v3) {
            return;
        }
        try {
            v5 = var1_1.b.getBlock() == Blocks.WATER;
        }
        catch (MatchException v6) {
            throw new RuntimeException(v6);
        }
        try {
            v7 = var1_1.b.getFluidState().getType() == Fluids.WATER;
        }
        catch (MatchException v8) {
            throw new RuntimeException(v8);
        }
        try {
            v9 = v5 | v7;
        }
        catch (MatchException v10) {
            try {
                throw new RuntimeException(v10);
            }
            catch (MatchException v11) {
                throw new RuntimeException(v11);
            }
        }
        {
            if (!v9) { /* pseudo: GOTO lbl_1000 */ }
        }
        try {
            try {
                if (!ni_.l.player.isInWater()) {
                }
                // pseudo: GOTO lbl_1000
            }
            catch (MatchException v12) {
                throw new RuntimeException(v12);
            }
            v13 = new Object[1];
            v13[0] = var8_5;
            v14 = this.d(v13);
        }
        catch (MatchException v15) {
            throw new RuntimeException(v15);
        }
        try {
            if (v14) {
                var1_1.d = Shapes.block();
                return;
            }
        }
        catch (MatchException v16) {
            try {
                throw new RuntimeException(v16);
            }
            catch (MatchException v17) {
                try {
                    throw new RuntimeException(v17);
                }
                catch (MatchException v18) {
                    try {
                        throw new RuntimeException(v18);
                    }
                    catch (MatchException v19) {
                        try {
                            throw new RuntimeException(v19);
                        }
                        catch (MatchException v20) {
                            throw new RuntimeException(v20);
                        }
                    }
                }
            }
        }
        // 3 sources

        {
            if (var1_1.b.getBlock() != Blocks.LAVA) return;
            if (ni_.l.player.isInLava() != false) return;
        }
        v21 = new Object[1];
        v21[0] = var6_4;
        try {
            if (this.e(v21) == false) return;
            var1_1.d = Shapes.block();
            return;
        }
        catch (MatchException v22) {
            throw new RuntimeException(v22);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(fW fW2) {
        int n;
        ServerboundMovePlayerPacket serverboundMovePlayerPacket;
        block65: {
            boolean bl;
            double d;
            boolean bl2;
            long l;
            block64: {
                block63: {
                    long l10;
                    block62: {
                        boolean bl3;
                        Packet packet;
                        long l11;
                        long l12 = l11 = N ^ 0x3091198C7FB1L;
                        long l13 = l12 ^ 0x3B75BA33903DL;
                        l10 = l12 ^ 0x5287418276BDL;
                        l = l12 ^ 0x12924B0B5A09L;
                        long l14 = l12 ^ 0x763F848103FBL;
                        String string = ct_.b();
                        try {
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l13;
                            if (!r1.a(objectArray)) {
                                return;
                            }
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        Packet packet2 = fW2.c;
                        try {
                            packet = packet2;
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
                            if (!(packet instanceof ServerboundMovePlayerPacket)) return;
                        }
                        serverboundMovePlayerPacket = (ServerboundMovePlayerPacket)packet2;
                        try {
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        try {
                            bl3 = ni_.l.player.isInWater();
                        }
                        catch (MatchException matchException) {
                            try {
                                throw new RuntimeException(matchException);
                            }
                            catch (MatchException matchException3) {
                                try {
                                    throw new RuntimeException(matchException3);
                                }
                                catch (MatchException matchException4) {
                                    throw new RuntimeException(matchException4);
                                }
                            }
                        }
                        {
                            if (!bl3) break block62;
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l14;
                            if (this.d(objectArray)) break block62;
                        }
                        return;
                    }
                    try {
                        try {
                            if (!ni_.l.player.isInLava()) break block63;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException5) {
                            throw new RuntimeException(matchException5);
                        }
                    }
                    {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l10;
                        if (this.e(objectArray)) break block63;
                    }
                    return;
                }
                try {
                    try {
                        if (serverboundMovePlayerPacket instanceof ServerboundMovePlayerPacket.Pos) break block64;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException6) {
                        throw new RuntimeException(matchException6);
                    }
                }
                {
                    if (serverboundMovePlayerPacket instanceof ServerboundMovePlayerPacket.PosRot) break block64;
                }
                return;
            }
            try {
                try {
                    if (ni_.l.player.isInWater()) return;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl2 = ni_.l.player.isInLava();
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                try {
                    if (bl2) return;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                double d9 = ni_.l.player.fallDistance - 3.0;
                d = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                try {
                    if (d > 0) return;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                bl = this.c(objectArray);
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (!bl) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                try {
                    if (ni_.l.player.input.getMoveVector().y != 0.0f) break block65;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException7) {
                    try {
                        throw new RuntimeException(matchException7);
                    }
                    catch (MatchException matchException8) {
                        throw new RuntimeException(matchException8);
                    }
                }
            }
            {
                if (ni_.l.player.input.getMoveVector().x != 0.0f) break block65;
            }
            fW2.a(new Object[0]);
            return;
        }
        try {
            int n10 = this.J;
            n = n10;
            this.J = n10 + 1;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (n < 4) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        this.J = 0;
        fW2.a(new Object[0]);
        double d = serverboundMovePlayerPacket.getX(0.0);
        double d10 = serverboundMovePlayerPacket.getY(0.0) + 0.05;
        double d11 = serverboundMovePlayerPacket.getZ(0.0);
        ServerboundMovePlayerPacket serverboundMovePlayerPacket2 = serverboundMovePlayerPacket instanceof ServerboundMovePlayerPacket.Pos ? new ServerboundMovePlayerPacket.Pos(d, d10, d11, true, ni_.l.player.horizontalCollision) : new ServerboundMovePlayerPacket.PosRot(d, d10, d11, serverboundMovePlayerPacket.getYRot(0.0f), serverboundMovePlayerPacket.getXRot(0.0f), true, ni_.l.player.horizontalCollision);
        ni_.l.player.connection.send(serverboundMovePlayerPacket2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = N ^ l;
        boolean bl = false;
        CallSite callSite = StringDecryptor.a("r", (long)2582430053511547942L, (long)l);
        boolean bl2 = false;
        List list = Streams.stream(ni_.l.level.getBlockCollisions(ni_.l.player, ni_.l.player.getBoundingBox().move(0.0, -0.5, 0.0))).map(VoxelShape::bounds).collect(Collectors.toCollection(ArrayList::new));
        for (AABB aABB : list) {
            CallSite callSite2;
            block33: {
                block34: {
                    BlockState blockState;
                    block30: {
                        BlockState blockState2;
                        block31: {
                            block29: {
                                boolean bl3;
                                block32: {
                                    block28: {
                                        this.H.set(Mth.lerp(0.5, aABB.minX, aABB.maxX), Mth.lerp(0.5, aABB.minY, aABB.maxY), Mth.lerp(0.5, aABB.minZ, aABB.maxZ));
                                        blockState2 = ni_.l.level.getBlockState(this.H);
                                        if (callSite == null) return false;
                                        try {
                                            if (blockState2.getBlock() != Blocks.WATER) break block28;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        bl3 = true;
                                        break block32;
                                    }
                                    bl3 = false;
                                }
                                try {
                                    if (bl3 | blockState2.getFluidState().getType() == Fluids.WATER) break block29;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                blockState = blockState2;
                                if (l < 0L) break block30;
                                if (l <= 0L) break block30;
                                if (blockState.getBlock() != Blocks.LAVA) break block31;
                            }
                            bl = true;
                            callSite2 = callSite;
                            if (l <= 0L) break block33;
                            if (callSite2 != null) break block34;
                        }
                        blockState = blockState2;
                    }
                    if (!blockState.isAir()) {
                        bl2 = true;
                    }
                }
                callSite2 = callSite;
            }
            if (callSite2 != null) continue;
        }
        boolean bl4 = bl;
        if (l <= 0L) return bl4;
        CallSite callSite3 = callSite;
        if (l >= 0L) {
            if (callSite3 != null) {
                if (!bl4) return false;
                bl4 = bl2;
            }
            callSite3 = callSite;
        }
        if (callSite3 == null) return bl4;
        if (bl4) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        Enum enum_;
        block44: {
            block45: {
                double d;
                CallSite callSite;
                block43: {
                    CallSite callSite2;
                    boolean bl;
                    long l;
                    block41: {
                        block42: {
                            l = (Long)objectArray[0];
                            l = N ^ l;
                            callSite = StringDecryptor.a("r", (long)8801378229703349716L, (long)l);
                            bl = this.y.a();
                            if (callSite != null) {
                                try {
                                    if (!bl) {
                                        return false;
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                bl = this.A.a();
                            }
                            if (callSite != null) {
                                block40: {
                                    try {
                                        if (!bl) break block40;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    bl = ni_.l.player.isOnFire();
                                    callSite2 = callSite;
                                    if (l <= 0L) break block41;
                                    if (callSite2 == null) break block42;
                                    if (bl) {
                                        return false;
                                    }
                                }
                                bl = ni_.l.options.keyShift.isDown();
                            }
                        }
                        callSite2 = callSite;
                    }
                    if (callSite2 == null) return bl;
                    if (bl) {
                        return false;
                    }
                    enum_ = this.D.a();
                    cE cE2 = cE.Water;
                    if (l >= 0L && callSite != null) {
                        try {
                            if (enum_ == cE2) break block43;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        enum_ = this.D.a();
                        if (l <= 0L) break block44;
                        cE2 = cE.Both;
                    }
                    if (enum_ != cE2) break block45;
                }
                try {
                    double d9 = ni_.l.player.fallDistance - (double)this.E.a(new Object[0]).intValue();
                    d = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
                    if (callSite == null) return (boolean)d;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (d > 0) {
                    d = 0.0;
                    return (boolean)d;
                }
            }
            enum_ = this.z.a();
        }
        if (enum_ != cD.Normal) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean e(Object[] objectArray) {
        Enum enum_;
        block28: {
            block29: {
                double d;
                block27: {
                    long l = (Long)objectArray[0];
                    l = N ^ l;
                    CallSite callSite = StringDecryptor.a("r", (long)1108697388254519442L, (long)l);
                    boolean bl = this.B.a();
                    if (callSite != null) {
                        try {
                            if (!bl) {
                                return false;
                            }
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        bl = ni_.l.options.keyShift.isDown();
                    }
                    if (callSite == null) return bl;
                    if (bl) {
                        return false;
                    }
                    enum_ = this.D.a();
                    cE cE2 = cE.Lava;
                    if (l > 0L) {
                        try {
                            if (enum_ == cE2) break block27;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        enum_ = this.D.a();
                        if (l <= 0L) break block28;
                        cE2 = cE.Both;
                    }
                    if (enum_ != cE2) break block29;
                }
                try {
                    double d9 = ni_.l.player.fallDistance - (double)this.E.a(new Object[0]).intValue();
                    d = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (d > 0) {
                    return false;
                }
            }
            enum_ = this.C.a();
        }
        if (enum_ != cD.Normal) return false;
        return true;
    }

    static {
        N = 96386098996116L;
        Q = new HashMap(13);
        x = new ni_();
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

