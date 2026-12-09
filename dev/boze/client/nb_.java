/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.PrePlayerTickEvent;
import dev.boze.client.ct_;
import dev.boze.client.cx_;
import dev.boze.client.cy_;
import dev.boze.client.gc_;
import dev.boze.client.gf_;
import dev.boze.client.mixininterfaces.IClientPlayerEntity;
import dev.boze.client.r2;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public class nb_
extends Module {
    public static final nb_ x;
    private final ModeOption y;
    private final FloatOption z;
    private final BooleanOption A;
    private final ModeOption B;
    private final FloatOption C;
    private final IntOption D;
    private final DoubleOption E;
    private final IntOption F;
    private final DoubleOption G;
    private boolean H;
    private boolean I;
    private static final long J;
    private static final Map M;

    public nb_() {
        long l = J ^ 0x2F1E944D6637L;
        long l10 = l ^ 0x49DA5B9BDEDCL;
        super("FastFall", "Makes you fall faster", ModuleCategory.Movement, l10);
        this.y = new ModeOption("Mode", cy_.Step, "Mode for FastFall\n- Normal: Normal acceleration/tick shift fast fall\n- Strict: Strict tick-shift-only fast fall\n- Step: Reverse Step\n");
        this.z = new FloatOption("Height", 2.0f, 1.0f, 5.0f, 0.5f, "Downwards step height", () -> {
            boolean bl;
            long l = J ^ 0x794F8AF7F323L;
            try {
                bl = this.y.a() == cy_.Step;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.A = new BooleanOption("Accelerate", true, "Accelerate downwards", () -> {
            boolean bl;
            long l = J ^ 0x4F19B6C7F43L;
            try {
                bl = this.y.a() == cy_.Normal;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.B = new ModeOption("Horizontal", cx_.Cancel, "How to handle horizontal movement", () -> {
            boolean bl;
            long l = J ^ 0x4DE4346DB176L;
            try {
                bl = this.y.a() == cy_.Normal;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.C = new FloatOption("Multiplier", 1.0f, 1.0f, 50.0f, 0.5f, "Base fall speed multiplier", () -> {
            boolean bl;
            long l = J ^ 0x72E279662992L;
            try {
                bl = this.y.a() == cy_.Normal;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.D = new IntOption("ShiftTicks", 0, 0, 10, 1, "Amount of ticks to shift per tick", () -> {
            boolean bl;
            long l = J ^ 0x470ED215C1CBL;
            try {
                bl = this.y.a() == cy_.Normal;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.E = new DoubleOption("ShiftHeight", 3.0, 0.5, 50.0, 0.5, "Max height to shift ticks at", () -> {
            nb_ nb_2;
            long l = J ^ 0x4BD8BA962572L;
            String string = ct_.b();
            try {
                nb_2 = this;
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
                if (nb_2.y.a() != cy_.Normal) return false;
            }
            try {
                if (this.D.a(new Object[0]) <= 0) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.F = new IntOption("Ticks", 1, 1, 10, 1, "Amount of ticks to shift per tick", () -> {
            boolean bl;
            long l = J ^ 0x19E366324E95L;
            try {
                bl = this.y.a() == cy_.Strict;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.G = new DoubleOption("MaxHeight", 3.0, 0.5, 50.0, 0.5, "Max height to shift ticks at", () -> {
            boolean bl;
            long l = J ^ 0x13A7ACA5C5B2L;
            try {
                bl = this.y.a() == cy_.Strict;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.I = false;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.H = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gf_ gf_2) {
        block39: {
            boolean bl;
            block38: {
                nb_ nb_2;
                long l = J ^ 0x7E14B8968F01L;
                String string = ct_.b();
                try {
                    if (nb_.l.player == null) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    nb_2 = this;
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
                    if (nb_2.y.a() == cy_.Step) break block38;
                    return;
                }
            }
            try {
                try {
                    if (!this.I) break block39;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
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
                if (nb_.l.player.onGround()) break block39;
            }
            try {
                try {
                    double d = nb_.l.player.getDeltaMovement().y - 0.0;
                    if ((d == 0.0 ? 0 : (d < 0.0 ? -1 : 1)) > 0) break block39;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = nb_.l.player.isUnderWater();
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            if (bl) break block39;
            double d = (double)this.z.a(new Object[0]).floatValue() + 0.01;
            double d9 = Double.NEGATIVE_INFINITY;
            for (VoxelShape voxelShape : nb_.l.level.getBlockCollisions(nb_.l.player, nb_.l.player.getBoundingBox().move(0.0, -d, 0.0))) {
                double d10;
                double d11 = voxelShape.max(Direction.Axis.Y);
                try {
                    d10 = d11;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException5) {
                        try {
                            throw new RuntimeException(matchException5);
                        }
                        catch (MatchException matchException6) {
                            throw new RuntimeException(matchException6);
                        }
                    }
                }
                {
                    double d12 = d9;
                    if (!(d10 > d12)) continue;
                }
                d9 = d11;
            }
            double d13 = nb_.l.player.getY() - d9;
            try {
                try {
                    if (!(d9 > Double.NEGATIVE_INFINITY)) break block39;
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
                    throw new RuntimeException(matchException7);
                }
            }
            {
                if (!(d13 > 0.6)) break block39;
            }
            nb_.l.player.setDeltaMovement(nb_.l.player.getDeltaMovement().x, -3.0, nb_.l.player.getDeltaMovement().z);
        }
        this.I = nb_.l.player.onGround();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PrePlayerTickEvent prePlayerTickEvent) {
        block16: {
            boolean bl;
            block15: {
                Minecraft minecraft;
                long l = J ^ 0xA1CC6AFB313L;
                String string = ct_.b();
                try {
                    if (this.y.a() != cy_.Normal) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    minecraft = nb_.l;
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
                    if (minecraft.level.getBlockState(BlockPos.containing(nb_.l.player.position())).getBlock() == Blocks.AIR) break block15;
                }
                this.H = false;
                return;
            }
            try {
                bl = nb_.l.player.onGround();
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException3) {
                    throw new RuntimeException(matchException3);
                }
            }
            {
                if (!bl) break block16;
            }
            nb_.l.player.setDeltaMovement(nb_.l.player.getDeltaMovement().x, -0.0784 * (double)this.C.a(new Object[0]).floatValue(), nb_.l.player.getDeltaMovement().z);
            this.H = true;
        }
        try {
            if (!(nb_.l.player.getDeltaMovement().y > 0.0)) return;
            this.H = false;
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gc_ gc_2) {
        block38: {
            double d;
            boolean bl;
            block37: {
                nb_ nb_2;
                long l = J ^ 0x4427E0B3FF7FL;
                String string = ct_.b();
                try {
                    if (r2.p) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    nb_2 = this;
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
                    if (nb_2.y.a() != cy_.Step) break block37;
                    return;
                }
            }
            try {
                bl = this.H;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException3) {
                    throw new RuntimeException(matchException3);
                }
            }
            {
                if (!bl) return;
            }
            try {
                if (nb_.l.player.onGround()) return;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException4) {
                    try {
                        throw new RuntimeException(matchException4);
                    }
                    catch (MatchException matchException5) {
                        throw new RuntimeException(matchException5);
                    }
                }
            }
            {
                d = this.y.a() == cy_.Normal ? this.E.a(new Object[0]) : this.G.a(new Object[0]);
            }
            try {
                if (nb_.l.level.noCollision(nb_.l.player.getBoundingBox().setMinY(Math.max((double)nb_.l.level.getMinY(), nb_.l.player.getY() - d)))) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (!(gc_2.e.y < 0.0)) return;
                if (this.y.a() != cy_.Normal) break block38;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            for (int i = 0; i < this.D.a(new Object[0]); ++i) {
                try {
                    r2.p = true;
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
                    Vec3 vec3;
                    vec3(this.B.a() == cx_.Boost ? gc_2.e.x : 0.0, gc_2.e.y, this.B.a() == cx_.Boost ? gc_2.e.z : 0.0);
                    nb_.l.player.move(gc_2.d, vec3);
                }
                r2.p = false;
                ((IClientPlayerEntity)((Object)nb_.l.player)).sendMovementPackets(nb_.l.player.onGround());
                try {
                    if (!this.A.a().booleanValue()) continue;
                    gc_2.e = gc_2.e.subtract(0.0, 0.08, 0.0);
                    nb_.l.player.setDeltaMovement(nb_.l.player.getDeltaMovement().x, nb_.l.player.getDeltaMovement().y - 0.08, nb_.l.player.getDeltaMovement().z);
                    continue;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            try {
                if (this.B.a() != cx_.Cancel) return;
                gc_2.e = gc_2.e.subtract(gc_2.e.x, 0.0, gc_2.e.z);
                return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        int n = 0;
        while (n < this.F.a(new Object[0])) {
            r2.p = true;
            nb_.l.player.aiStep();
            r2.p = false;
            ((IClientPlayerEntity)((Object)nb_.l.player)).sendMovementPackets(nb_.l.player.onGround());
            ++n;
        }
    }

    static {
        J = 18707223771431L;
        M = new HashMap(13);
        x = new nb_();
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

