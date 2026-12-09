/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.dx_;
import dev.boze.client.gT;
import dev.boze.client.nY;
import dev.boze.client.pL;
import dev.boze.client.qX;
import dev.boze.client.qk_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import dev.boze.client.s_;
import java.lang.invoke.CallSite;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class nU
extends Module {
    public static final nU x;
    private final BooleanOption y;
    private final BooleanOption z;
    private final rt_ A;
    private final rt_ B;
    private final rt_ C;
    private final FloatOption D;
    private final BooleanOption E;
    private final qk_ F;
    private qk_ G;
    private static final long H;
    private static final Map K;

    public nU() {
        long l;
        long l10 = l = H ^ 0x4F892E58CEA7L;
        long l11 = l10 ^ 0x1133B18184DFL;
        long l12 = l10 ^ 0x16990D5534BEL;
        super("PhaseDirections", "Shows which directions are safe for pearl phasing", ModuleCategory.Render, l12);
        this.y = new BooleanOption("OnlyInHoles", false, "Only in holes");
        this.z = new BooleanOption("Corners", true, "Show corners");
        this.A = new rt_("Safe", qx_.g, "Color for safe blocks");
        this.B = new rt_("Mineable", qx_.e, "Color for mineable blocks");
        this.C = new rt_("Unsafe", qx_.f, "Color for unsafe blocks");
        this.D = new FloatOption("Rectangle", 0.0f, 0.0f, 1.0f, 0.01f, "Height of the rectangles");
        this.E = new BooleanOption("Shader", false, "Apply line bloom effect\nThickness in Shader module controls bloom strength\n");
        this.F = new qk_(false, l11, false);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gT gT2) {
        long l;
        long l10;
        long l11;
        long l12;
        block41: {
            long l13;
            block43: {
                block40: {
                    long l14 = l12 = H ^ 0x5802999C132L;
                    l11 = l14 ^ 0x65DC07F79C6CL;
                    l10 = l14 ^ 0x7FAF6C4F226CL;
                    long l15 = l14 ^ 0x30FB5CDFBFA8L;
                    long l16 = l14 ^ 0x21BD1B3D04CCL;
                    l13 = l14 ^ 0x44ECC1F03ABCL;
                    l = l14 ^ 0x7FF84B15ECF4L;
                    int n = di_.b();
                    try {
                        if (!this.E.a().booleanValue()) break block40;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l16;
                    objectArray[0] = (int)nY.x.I.a(new Object[0]);
                    qX.e(objectArray);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l15;
                    this.G = qX.a(objectArray2);
                    break block43;
                }
                this.G = null;
            }
            try {
                if (!this.y.a().booleanValue()) break block41;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l13;
            objectArray[0] = true;
            if (!s_.a(objectArray)) {
                return;
            }
        }
        AABB aABB = nU.l.player.getBoundingBox().contract(1.0E-4, 0.0, 1.0E-4);
        CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{aABB}, (long)-97659493292184980L, (long)l12);
        Object object = callSite.iterator();
        while (object.hasNext()) {
            BlockPos blockPos2 = (BlockPos)object.next();
            for (Direction direction : Direction.values()) {
                BlockState blockState;
                BlockState blockState2;
                BlockPos blockPos3;
                block44: {
                    block42: {
                        Block block;
                        Block block2;
                        if (direction.getAxis() == Direction.Axis.Y) continue;
                        blockPos3 = blockPos2.relative(direction);
                        blockState2 = nU.l.level.getBlockState(blockPos3);
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l;
                        objectArray[0] = blockState2;
                        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-184820051141195322L, (long)l12) == false) continue;
                        BlockPos blockPos4 = blockPos3.below();
                        blockState = nU.l.level.getBlockState(blockPos4);
                        if (blockState.isAir()) break block42;
                        try {
                            block2 = blockState.getBlock();
                            block = Blocks.LAVA;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (block2 == block) break block42;
                        if (blockState.getBlock() != Blocks.WATER) break block44;
                    }
                    Object[] objectArray = new Object[5];
                    objectArray[4] = l11;
                    objectArray[3] = this.C.a(new Object[0]);
                    objectArray[2] = direction;
                    objectArray[1] = blockPos3;
                    objectArray[0] = this.F;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-254945094165957215L, (long)l12);
                    continue;
                }
                if (blockState.getBlock() == Blocks.BEDROCK) {
                    if (blockState2.getBlock() == Blocks.BEDROCK) {
                        Object[] objectArray = new Object[5];
                        objectArray[4] = l11;
                        objectArray[3] = this.A.a(new Object[0]);
                        objectArray[2] = direction;
                        objectArray[1] = blockPos3;
                        objectArray[0] = this.F;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-254945094165957215L, (long)l12);
                        continue;
                    }
                    Object[] objectArray = new Object[5];
                    objectArray[4] = l11;
                    objectArray[3] = this.B.a(new Object[0]);
                    objectArray[2] = direction;
                    objectArray[1] = blockPos3;
                    objectArray[0] = this.F;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-254945094165957215L, (long)l12);
                    continue;
                }
                Object[] objectArray = new Object[5];
                objectArray[4] = l11;
                objectArray[3] = this.B.a(new Object[0]);
                objectArray[2] = direction;
                objectArray[1] = blockPos3;
                objectArray[0] = this.F;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-254945094165957215L, (long)l12);
            }
        }
        if (this.z.a().booleanValue()) {
            object = Map.of(BlockPos.containing(aABB.minX - 1.0, aABB.minY, aABB.minZ - 1.0), new Vec3i(1, 0, 1), BlockPos.containing(aABB.minX - 1.0, aABB.minY, aABB.maxZ + 1.0), new Vec3i(1, 0, 0), BlockPos.containing(aABB.maxX + 1.0, aABB.minY, aABB.minZ - 1.0), new Vec3i(0, 0, 1), BlockPos.containing(aABB.maxX + 1.0, aABB.minY, aABB.maxZ + 1.0), new Vec3i(0, 0, 0));
            gT gT3 = gT2;
            nU nU2 = this;
            object.forEach((blockPos, vec3i) -> {
                BlockState blockState;
                BlockState blockState2;
                long l;
                long l10;
                block23: {
                    block22: {
                        Block block;
                        Block block2;
                        long l11 = l10 = H ^ 0x45CC83D92A8FL;
                        long l12 = l11 ^ 0x3FB4E1550749L;
                        l = l11 ^ 0x6EEAC9CCB2EBL;
                        blockState2 = nU.l.level.getBlockState((BlockPos)blockPos);
                        int n = di_.b();
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l12;
                        objectArray[0] = blockState2;
                        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)1644415744099541627L, (long)l10) == false) return;
                        BlockPos blockPos2 = blockPos.below();
                        blockState = nU.l.level.getBlockState(blockPos2);
                        if (blockState.isAir()) break block22;
                        try {
                            block2 = blockState.getBlock();
                            block = Blocks.LAVA;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (block2 == block) break block22;
                        if (blockState.getBlock() != Blocks.WATER) break block23;
                    }
                    Object[] objectArray = new Object[5];
                    objectArray[4] = l;
                    objectArray[3] = this.C.a(new Object[0]);
                    objectArray[2] = vec3i;
                    objectArray[1] = blockPos;
                    objectArray[0] = gT3;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)1639931795877825001L, (long)l10);
                    return;
                }
                if (blockState.getBlock() != Blocks.BEDROCK) {
                    Object[] objectArray = new Object[5];
                    objectArray[4] = l;
                    objectArray[3] = this.B.a(new Object[0]);
                    objectArray[2] = vec3i;
                    objectArray[1] = blockPos;
                    objectArray[0] = gT3;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)1639931795877825001L, (long)l10);
                    return;
                }
                if (blockState2.getBlock() == Blocks.BEDROCK) {
                    Object[] objectArray = new Object[5];
                    objectArray[4] = l;
                    objectArray[3] = this.A.a(new Object[0]);
                    objectArray[2] = vec3i;
                    objectArray[1] = blockPos;
                    objectArray[0] = gT3;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)1639931795877825001L, (long)l10);
                    return;
                }
                Object[] objectArray = new Object[5];
                objectArray[4] = l;
                objectArray[3] = this.B.a(new Object[0]);
                objectArray[2] = vec3i;
                objectArray[1] = blockPos;
                objectArray[0] = gT3;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)1639931795877825001L, (long)l10);
            });
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = gT2.b;
        this.F.c(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        gT gT2 = (gT)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        Vec3i vec3i = (Vec3i)objectArray[2];
        qv_ qv_2 = (qv_)objectArray[3];
        long l = (Long)objectArray[4];
        long l10 = l = H ^ l;
        long l11 = l10 ^ 0x73575AEE9905L;
        long l12 = l10 ^ 0x10EB82270C2FL;
        long l13 = l10 ^ 0x23F526D26FDDL;
        Vec3 vec3 = new Vec3(blockPos.getX() + vec3i.getX(), blockPos.getY(), blockPos.getZ() + vec3i.getZ());
        Vec3 vec32 = new Vec3(blockPos.getX() + vec3i.getX(), blockPos.getY() + 1, blockPos.getZ() + vec3i.getZ());
        CallSite callSite = StringDecryptor.a("r", (long)-7000732071512926909L, (long)l);
        if (this.D.a(new Object[0]).floatValue() > 0.0f) {
            AABB aABB = new AABB(vec3, vec32);
            aABB = aABB.inflate((double)this.D.a(new Object[0]).floatValue() * 0.5, 0.0, (double)this.D.a(new Object[0]).floatValue() * 0.5);
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = qv_2;
            objectArray2[1] = l13;
            objectArray2[0] = aABB;
            this.F.e(objectArray2);
            if (l > 0L) {
                return;
            }
        } else {
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = qv_2;
            objectArray3[2] = l11;
            objectArray3[1] = vec32;
            objectArray3[0] = vec3;
            this.F.o(objectArray3);
        }
        try {
            if (this.G == null) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray4 = new Object[10];
        objectArray4[9] = Float.valueOf(qv_2.c);
        objectArray4[8] = Float.valueOf(qv_2.c);
        objectArray4[7] = qv_2.b;
        objectArray4[6] = vec32.z;
        objectArray4[5] = l12;
        objectArray4[4] = vec32.y;
        objectArray4[3] = vec32.x;
        objectArray4[2] = vec3.z;
        objectArray4[1] = vec3.y;
        objectArray4[0] = vec3.x;
        this.G.p(objectArray4);
    }

    /*
     * Unable to fully structure code
     */
    private void b(Object[] var1_1) {
        var4_2 = (qk_)var1_1[0];
        var6_3 = (BlockPos)var1_1[1];
        var7_4 = (Direction)var1_1[2];
        var5_5 = (qv_)var1_1[3];
        var2_6 = (Long)var1_1[4];
        var8_7 = (var2_6 = nU.H ^ var2_6) ^ 134962004796524L;
        var10_8 = StringDecryptor.a("r", (long)6620903054934954105L, (long)var2_6);
        switch (pL.a[var7_4.getOpposite().ordinal()]) {
            case 1: {
                var11_9 = new Vec3(var6_3.getX(), var6_3.getY(), var6_3.getZ());
                var12_10 = new Vec3(var6_3.getX() + 1, var6_3.getY(), var6_3.getZ());
                v0 = new Object[5];
                v0[4] = var5_5;
                v0[3] = var12_10;
                v0[2] = var11_9;
                v0[1] = var4_2;
                v0[0] = var8_7;
                StringDecryptor.a("\u00fd", (Object)this, (Object)v0, (long)6496031000807875034L, (long)var2_6);
                v1 = var10_8;
                if (var2_6 > 0L) {
                    if (v1 != false) break;
                }
                // pseudo: GOTO lbl38
            }
            case 2: {
                var11_9 = new Vec3(var6_3.getX(), var6_3.getY(), var6_3.getZ() + 1);
                var12_10 = new Vec3(var6_3.getX() + 1, var6_3.getY(), var6_3.getZ() + 1);
                v2 = new Object[5];
                v2[4] = var5_5;
                v2[3] = var12_10;
                v2[2] = var11_9;
                v2[1] = var4_2;
                v2[0] = var8_7;
                StringDecryptor.a("\u00fd", (Object)this, (Object)v2, (long)6496031000807875034L, (long)var2_6);
                v1 = var10_8;
lbl38:
                // 2 sources

                if (var2_6 >= 0L) {
                    if (v1 != false) break;
                }
                // pseudo: GOTO lbl54
            }
            case 3: {
                var11_9 = new Vec3(var6_3.getX() + 1, var6_3.getY(), var6_3.getZ());
                var12_10 = new Vec3(var6_3.getX() + 1, var6_3.getY(), var6_3.getZ() + 1);
                v3 = new Object[5];
                v3[4] = var5_5;
                v3[3] = var12_10;
                v3[2] = var11_9;
                v3[1] = var4_2;
                v3[0] = var8_7;
                StringDecryptor.a("\u00fd", (Object)this, (Object)v3, (long)6496031000807875034L, (long)var2_6);
                if (var2_6 <= 0L) break;
                v1 = var10_8;
lbl54:
                // 2 sources

                if (v1 != false) break;
            }
            case 4: {
                var11_9 = new Vec3(var6_3.getX(), var6_3.getY(), var6_3.getZ());
                var12_10 = new Vec3(var6_3.getX(), var6_3.getY(), var6_3.getZ() + 1);
                v4 = new Object[5];
                v4[4] = var5_5;
                v4[3] = var12_10;
                v4[2] = var11_9;
                v4[1] = var4_2;
                v4[0] = var8_7;
                StringDecryptor.a("\u00fd", (Object)this, (Object)v4, (long)6496031000807875034L, (long)var2_6);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        long l;
        qv_ qv_2;
        Vec3 vec3;
        Vec3 vec32;
        qk_ qk_2;
        block12: {
            long l10 = (Long)objectArray[0];
            qk_2 = (qk_)objectArray[1];
            vec32 = (Vec3)objectArray[2];
            vec3 = (Vec3)objectArray[3];
            qv_2 = (qv_)objectArray[4];
            long l11 = l10 = H ^ l10;
            long l12 = l11 ^ 0x6C450579C386L;
            long l13 = l11 ^ 0xFF9DDB056ACL;
            l = l11 ^ 0x6E2B2FFCD06FL;
            CallSite callSite = StringDecryptor.a("r", (long)-4107640218607773022L, (long)l10);
            try {
                if (this.D.a(new Object[0]).floatValue() != 0.0f) break block12;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = qv_2;
            objectArray2[2] = l12;
            objectArray2[1] = vec3;
            objectArray2[0] = vec32;
            qk_2.o(objectArray2);
            qk_ qk_3 = this.G;
            if (l10 > 0L) {
                try {
                    if (qk_3 == null) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                qk_3 = this.G;
            }
            Object[] objectArray3 = new Object[10];
            objectArray3[9] = Float.valueOf(qv_2.c);
            objectArray3[8] = Float.valueOf(qv_2.c);
            objectArray3[7] = qv_2.b;
            objectArray3[6] = vec3.z;
            objectArray3[5] = l13;
            objectArray3[4] = vec3.y;
            objectArray3[3] = vec3.x;
            objectArray3[2] = vec32.z;
            objectArray3[1] = vec32.y;
            objectArray3[0] = vec32.x;
            qk_3.p(objectArray3);
            if (l10 <= 0L) return;
            return;
        }
        Object[] objectArray4 = new Object[15];
        objectArray4[14] = dx_.Full;
        objectArray4[13] = qv_2;
        objectArray4[12] = vec32.z;
        objectArray4[11] = vec32.y + (double)this.D.a(new Object[0]).floatValue();
        objectArray4[10] = l;
        objectArray4[9] = vec32.x;
        objectArray4[8] = vec3.z;
        objectArray4[7] = vec3.y + (double)this.D.a(new Object[0]).floatValue();
        objectArray4[6] = vec3.x;
        objectArray4[5] = vec3.z;
        objectArray4[4] = vec3.y;
        objectArray4[3] = vec3.x;
        objectArray4[2] = vec32.z;
        objectArray4[1] = vec32.y;
        objectArray4[0] = vec32.x;
        qk_2.y(objectArray4);
    }

    // removed duplicate method

    // removed duplicate method

    static {
        H = 51502860614613L;
        K = new HashMap(13);
        x = new nU();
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

