/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Module;
import dev.boze.client.vx_;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class vG
extends Record {
    private final int be;
    private final int bf;
    private final int bg;
    private final int bh;
    private final int bi;
    private final int bj;
    private final long[] a;
    private static final long b = 20271218382177L;
    private static final Map e = new HashMap(13);

    public vG(int n, int n10, int n11, int n12, int n13, int n14, long[] lArray) {
        this.be = n;
        this.bf = n10;
        this.bg = n11;
        this.bh = n12;
        this.bi = n13;
        this.bj = n14;
        this.a = lArray;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static vG a(Level level, AABB aABB) {
        int n;
        int n10;
        int n11;
        int n12;
        int n13;
        int n14;
        int n15;
        int n16;
        int n17;
        block31: {
            long l = b ^ 0x240801BEB704L;
            n17 = Mth.floor(aABB.minX);
            n16 = Mth.floor(aABB.minZ);
            boolean bl = vx_.b();
            n15 = Mth.floor(aABB.maxX);
            n14 = Mth.floor(aABB.maxZ);
            n13 = Math.max(level.getMinY(), Mth.floor(aABB.minY));
            n12 = Math.min(level.getMaxY(), Mth.floor(aABB.maxY));
            n11 = n15 - n17 + 1;
            n10 = n12 - n13 + 1;
            n = n14 - n16 + 1;
            try {
                if (n11 <= 0) return null;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (n10 <= 0) return null;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                try {
                    if (n > 0) break block31;
                    return null;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        long[] lArray = new long[(n11 * n10 * n + 63) / 64];
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        for (int i = n17 >> 4; i <= n15 >> 4; ++i) {
            for (int j = n16 >> 4; j <= n14 >> 4; ++j) {
                LevelChunk levelChunk = level.getChunk(i, j);
                int n18 = Math.max(n17, i << 4);
                int n19 = Math.min(n15, (i << 4) + 15);
                int n20 = Math.max(n16, j << 4);
                int n21 = Math.min(n14, (j << 4) + 15);
                for (int k = n13 >> 4; k <= n12 >> 4; ++k) {
                    int n22;
                    int n23 = levelChunk.getSectionIndex(k << 4);
                    try {
                        n22 = n23;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        if (n22 < 0) continue;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException2) {
                            throw new RuntimeException(matchException2);
                        }
                    }
                    if (n23 >= levelChunk.getSections().length) {
                        continue;
                    }
                    LevelChunkSection levelChunkSection = levelChunk.getSection(n23);
                    try {
                        if (levelChunkSection.hasOnlyAir()) {
                            continue;
                        }
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    int n24 = Math.max(n13, k << 4);
                    int n25 = Math.min(n12, (k << 4) + 15);
                    for (int i10 = n24; i10 <= n25; ++i10) {
                        for (int i11 = n20; i11 <= n21; ++i11) {
                            for (int i12 = n18; i12 <= n19; ++i12) {
                                BlockState blockState = levelChunkSection.getBlockState(i12 & 0xF, i10 & 0xF, i11 & 0xF);
                                try {
                                    if (blockState.isAir()) {
                                        continue;
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw new RuntimeException(matchException);
                                }
                                try {
                                    if (blockState.getCollisionShape(level, mutableBlockPos.set(i12, i10, i11)).isEmpty()) {
                                        continue;
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw new RuntimeException(matchException);
                                }
                                int n26 = ((i10 - n13) * n + (i11 - n16)) * n11 + (i12 - n17);
                                int n27 = n26 >>> 6;
                                lArray[n27] = lArray[n27] | 1L << (n26 & 0x3F);
                            }
                        }
                    }
                }
            }
        }
        return new vG(n17, n13, n16, n11, n10, n, lArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Vec3 var1_1, Vec3 var2_2) {
        Object v0 = null;
        Object v1 = null;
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
        Object v54 = null;
        Object v55 = null;
        Object v56 = null;
        Object v57 = null;
        Object v58 = null;
        boolean v59 = false;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_6 = null;
        Object var12_7 = null;
        Object var13_8 = null;
        Object var14_9 = null;
        Object var15_10 = null;
        Object var16_12 = null;
        Object var17_13 = null;
        Object var18_14 = null;
        Object var19_15 = null;
        Object var20_16 = null;
        Object var21_17 = null;
        Object var23_18 = null;
        Object var25_19 = null;
        Object var27_20 = null;
        Object var29_21 = null;
        Object var31_22 = null;
        Object var33_23 = null;
        Object var34_24 = null;
        long var3_3 = 0L;
        Object var5_11 = null;
        Object var6_4 = null;
        Object var8_5 = null;
        block136: {
            block129: {
                block125: {
                    block134: {
                        block135: {
                            block124: {
                                block123: {
                                    block121: {
                                        block122: {
                                            block132: {
                                                block133: {
                                                    block120: {
                                                        block119: {
                                                            block117: {
                                                                block118: {
                                                                    block130: {
                                                                        block131: {
                                                                            block116: {
                                                                                block115: {
                                                                                    block113: {
                                                                                        block114: {
                                                                                            block111: {
                                                                                                block112: {
                                                                                                    block109: {
                                                                                                        block110: {
                                                                                                            block107: {
                                                                                                                block108: {
                                                                                                                    block105: {
                                                                                                                        block106: {
                                                                                                                            block103: {
                                                                                                                                block104: {
                                                                                                                                    block101: {
                                                                                                                                        block102: {
                                                                                                                                            var3_3 = vG.b ^ 8354406837048L;
                                                                                                                                            var6_4 = var2_2.x - var1_1.x;
                                                                                                                                            var8_5 = var2_2.y - var1_1.y;
                                                                                                                                            var10_6 = var2_2.z - var1_1.z;
                                                                                                                                            var12_7 = Mth.floor(var1_1.x);
                                                                                                                                            var13_8 = Mth.floor(var1_1.y);
                                                                                                                                            var14_9 = Mth.floor(var1_1.z);
                                                                                                                                            var15_10 = Mth.floor(var2_2.x);
                                                                                                                                            var5_11 = vx_.c();
                                                                                                                                            var16_12 = Mth.floor(var2_2.y);
                                                                                                                                            var17_13 = Mth.floor(var2_2.z);
                                                                                                                                            try {
                                                                                                                                                cfr_temp_0 = var6_4 - 0.0;
                                                                                                                                                v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                                                                                                                if (var5_11) break block101;
                                                                                                                                            }
                                                                                                                                            catch (MatchException v1) {
                                                                                                                                                try {
                                                                                                                                                    throw new RuntimeException(v1);
                                                                                                                                                }
                                                                                                                                                catch (MatchException v2) {
                                                                                                                                                    throw new RuntimeException(v2);
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            {
                                                                                                                                                if (v0 <= 0) break block102;
                                                                                                                                            }
                                                                                                                                            v0 = (double)true;
                                                                                                                                            break block103;
                                                                                                                                        }
                                                                                                                                        cfr_temp_1 = var6_4 - 0.0;
                                                                                                                                        v0 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                                                                                                                                    }
                                                                                                                                    try {
                                                                                                                                        if (var5_11) break block103;
                                                                                                                                        if (v0 >= 0) break block104;
                                                                                                                                    }
                                                                                                                                    catch (MatchException v3) {
                                                                                                                                        throw new RuntimeException(v3);
                                                                                                                                    }
                                                                                                                                    v0 = -1;
                                                                                                                                    break block103;
                                                                                                                                }
                                                                                                                                v0 = (double)false;
                                                                                                                            }
                                                                                                                            var18_14 = v0;
                                                                                                                            try {
                                                                                                                                cfr_temp_2 = var8_5 - 0.0;
                                                                                                                                v4 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                                                                                                                if (var5_11) break block105;
                                                                                                                            }
                                                                                                                            catch (MatchException v5) {
                                                                                                                                try {
                                                                                                                                    throw new RuntimeException(v5);
                                                                                                                                }
                                                                                                                                catch (MatchException v6) {
                                                                                                                                    throw new RuntimeException(v6);
                                                                                                                                }
                                                                                                                            }
                                                                                                                            {
                                                                                                                                if (v4 <= 0) break block106;
                                                                                                                            }
                                                                                                                            v4 = (double)true;
                                                                                                                            break block107;
                                                                                                                        }
                                                                                                                        cfr_temp_3 = var8_5 - 0.0;
                                                                                                                        v4 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        if (var5_11) break block107;
                                                                                                                        if (v4 >= 0) break block108;
                                                                                                                    }
                                                                                                                    catch (MatchException v7) {
                                                                                                                        throw new RuntimeException(v7);
                                                                                                                    }
                                                                                                                    v4 = -1;
                                                                                                                    break block107;
                                                                                                                }
                                                                                                                v4 = (double)false;
                                                                                                            }
                                                                                                            var19_15 = v4;
                                                                                                            try {
                                                                                                                cfr_temp_4 = var10_6 - 0.0;
                                                                                                                v8 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                                                                                                                if (var5_11) break block109;
                                                                                                            }
                                                                                                            catch (MatchException v9) {
                                                                                                                try {
                                                                                                                    throw new RuntimeException(v9);
                                                                                                                }
                                                                                                                catch (MatchException v10) {
                                                                                                                    throw new RuntimeException(v10);
                                                                                                                }
                                                                                                            }
                                                                                                            {
                                                                                                                if (v8 <= 0) break block110;
                                                                                                            }
                                                                                                            v8 = (double)true;
                                                                                                            break block111;
                                                                                                        }
                                                                                                        cfr_temp_5 = var10_6 - 0.0;
                                                                                                        v8 = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
                                                                                                    }
                                                                                                    try {
                                                                                                        if (var5_11) break block111;
                                                                                                        if (v8 >= 0) break block112;
                                                                                                    }
                                                                                                    catch (MatchException v11) {
                                                                                                        throw new RuntimeException(v11);
                                                                                                    }
                                                                                                    v8 = -1;
                                                                                                    break block111;
                                                                                                }
                                                                                                v8 = (double)false;
                                                                                            }
                                                                                            var20_16 = v8;
                                                                                            try {
                                                                                                v12 = var18_14 == false ? Infinity : 1.0 / Math.abs(var6_4);
                                                                                            }
                                                                                            catch (MatchException v13) {
                                                                                                throw new RuntimeException(v13);
                                                                                            }
                                                                                            var21_17 = v12;
                                                                                            try {
                                                                                                v14 = var19_15 == false ? Infinity : 1.0 / Math.abs(var8_5);
                                                                                            }
                                                                                            catch (MatchException v15) {
                                                                                                throw new RuntimeException(v15);
                                                                                            }
                                                                                            var23_18 = v14;
                                                                                            try {
                                                                                                v16 = var20_16 == false ? Infinity : 1.0 / Math.abs(var10_6);
                                                                                            }
                                                                                            catch (MatchException v17) {
                                                                                                throw new RuntimeException(v17);
                                                                                            }
                                                                                            var25_19 = v16;
                                                                                            try {
                                                                                                v18 = var18_14;
                                                                                                if (var5_11) break block113;
                                                                                            }
                                                                                            catch (MatchException v19) {
                                                                                                try {
                                                                                                    throw new RuntimeException(v19);
                                                                                                }
                                                                                                catch (MatchException v20) {
                                                                                                    throw new RuntimeException(v20);
                                                                                                }
                                                                                            }
                                                                                            {
                                                                                                if (v18 != false) break block114;
                                                                                            }
                                                                                            v21 = Infinity;
                                                                                            break block130;
                                                                                        }
                                                                                        v18 = var18_14;
                                                                                    }
                                                                                    try {
                                                                                        if (var5_11) break block115;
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
                                                                                        if (v18 <= 0) break block116;
                                                                                    }
                                                                                    v18 = var12_7 + 1;
                                                                                }
                                                                                v24 = (double)v18 - var1_1.x;
                                                                                break block131;
                                                                            }
                                                                            v24 = var1_1.x - (double)var12_7;
                                                                        }
                                                                        v21 = v24 / Math.abs(var6_4);
                                                                    }
                                                                    var27_20 = v21;
                                                                    try {
                                                                        v25 = var19_15;
                                                                        if (var5_11) break block117;
                                                                    }
                                                                    catch (MatchException v26) {
                                                                        try {
                                                                            throw new RuntimeException(v26);
                                                                        }
                                                                        catch (MatchException v27) {
                                                                            throw new RuntimeException(v27);
                                                                        }
                                                                    }
                                                                    {
                                                                        if (v25 != false) break block118;
                                                                    }
                                                                    v28 = Infinity;
                                                                    break block132;
                                                                }
                                                                v25 = var19_15;
                                                            }
                                                            try {
                                                                if (var5_11) break block119;
                                                            }
                                                            catch (MatchException v29) {
                                                                try {
                                                                    throw new RuntimeException(v29);
                                                                }
                                                                catch (MatchException v30) {
                                                                    throw new RuntimeException(v30);
                                                                }
                                                            }
                                                            {
                                                                if (v25 <= 0) break block120;
                                                            }
                                                            v25 = var13_8 + 1;
                                                        }
                                                        v31 = (double)v25 - var1_1.y;
                                                        break block133;
                                                    }
                                                    v31 = var1_1.y - (double)var13_8;
                                                }
                                                v28 = v31 / Math.abs(var8_5);
                                            }
                                            var29_21 = v28;
                                            try {
                                                v32 = var20_16;
                                                if (var5_11) break block121;
                                            }
                                            catch (MatchException v33) {
                                                try {
                                                    throw new RuntimeException(v33);
                                                }
                                                catch (MatchException v34) {
                                                    throw new RuntimeException(v34);
                                                }
                                            }
                                            {
                                                if (v32 != false) break block122;
                                            }
                                            v35 = Infinity;
                                            break block134;
                                        }
                                        v32 = var20_16;
                                    }
                                    try {
                                        if (var5_11) break block123;
                                    }
                                    catch (MatchException v36) {
                                        try {
                                            throw new RuntimeException(v36);
                                        }
                                        catch (MatchException v37) {
                                            throw new RuntimeException(v37);
                                        }
                                    }
                                    {
                                        if (v32 <= 0) break block124;
                                    }
                                    v32 = var14_9 + 1;
                                }
                                v38 = (double)v32 - var1_1.z;
                                break block135;
                            }
                            v38 = var1_1.z - (double)var14_9;
                        }
                        v35 = v38 / Math.abs(var10_6);
                    }
                    var31_22 = v35;
                    var33_23 = Math.abs(var15_10 - var12_7) + Math.abs(var16_12 - var13_8) + Math.abs(var17_13 - var14_9);
                    for (var34_24 = 0; var34_24 <= var33_23; ++var34_24) {
                        block127: {
                            block126: {
                                try {
                                    try {
                                        v39 = this.a(var12_7, var13_8, var14_9);
                                        if (var5_11) break block125;
                                    }
                                    catch (MatchException v40) {
                                        throw new RuntimeException(v40);
                                    }
                                }
                                catch (MatchException v41) {
                                    try {
                                        throw new RuntimeException(v41);
                                    }
                                    catch (MatchException v42) {
                                        throw new RuntimeException(v42);
                                    }
                                }
                                {
                                    if (!v39) break block126;
                                    return true;
                                }
                            }
                            try {
                                try {
                                    if (var12_7 != var15_10) break block127;
                                }
                                catch (MatchException v43) {
                                    throw new RuntimeException(v43);
                                }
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
                                        try {
                                            throw new RuntimeException(v46);
                                        }
                                        catch (MatchException v47) {
                                            try {
                                                throw new RuntimeException(v47);
                                            }
                                            catch (MatchException v48) {
                                                throw new RuntimeException(v48);
                                            }
                                        }
                                    }
                                }
                            }
                            if (var13_8 == var16_12 && var14_9 == var17_13) {
                                return false;
                            }
                        }
                        try {
                            try {
                                if (!(var27_20 <= var29_21)) { /* pseudo: GOTO lbl349 */ }
                            }
                            catch (MatchException v49) {
                                throw new RuntimeException(v49);
                            }
                        }
                        catch (MatchException v50) {
                            try {
                                throw new RuntimeException(v50);
                            }
                            catch (MatchException v51) {
                                throw new RuntimeException(v51);
                            }
                        }
                        {
                            if (!(var27_20 <= var31_22)) { /* pseudo: GOTO lbl349 */ }
                        }
                        var12_7 += var18_14;
                        var27_20 += var21_17;
                        try {
                            continue;
lbl349:
                            // 2 sources

                            v52 = var29_21 == var31_22 ? 0 : (var29_21 < var31_22 ? -1 : 1);
                        }
                        catch (MatchException v53) {
                            throw new RuntimeException(v53);
                        }
                        try {
                            if (v52 <= 0) {
                            }
                            // pseudo: GOTO lbl367
                        }
                        catch (MatchException v54) {
                            throw new RuntimeException(v54);
                        }
                        var13_8 += var19_15;
                        var29_21 += var23_18;
                        try {
                            continue;
lbl367:
                            // 1 sources

                            v55 = var14_9 + var20_16;
                        }
                        catch (MatchException v56) {
                            throw new RuntimeException(v56);
                        }
                        var14_9 = v55;
                        var31_22 += var25_19;
                    }
                    v39 = this.a(var15_10, var16_12, var17_13);
                }
                try {
                    if (Module.u() != false) return v39;
                }
                catch (MatchException v57) {
                    try {
                        throw new RuntimeException(v57);
                    }
                    catch (MatchException v58) {
                        throw new RuntimeException(v58);
                    }
                }
                {
                    if (!var5_11) break block129;
                }
                v59 = false;
                break block136;
            }
            v59 = true;
        }
        vx_.b((boolean)v59);
        return v39;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(int n, int n10, int n11) {
        int n12;
        long l = b ^ 0x1004B7FFBA7EL;
        int n13 = n - this.be;
        boolean bl = vx_.c();
        int n14 = n10 - this.bf;
        int n15 = n11 - this.bg;
        try {
            n12 = n13;
            if (bl) return n12 != 0;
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
                    try {
                        throw new RuntimeException(matchException3);
                    }
                    catch (MatchException matchException4) {
                        try {
                            throw new RuntimeException(matchException4);
                        }
                        catch (MatchException matchException5) {
                            try {
                                throw new RuntimeException(matchException5);
                            }
                            catch (MatchException matchException6) {
                                try {
                                    throw new RuntimeException(matchException6);
                                }
                                catch (MatchException matchException7) {
                                    try {
                                        throw new RuntimeException(matchException7);
                                    }
                                    catch (MatchException matchException8) {
                                        try {
                                            throw new RuntimeException(matchException8);
                                        }
                                        catch (MatchException matchException9) {
                                            try {
                                                throw new RuntimeException(matchException9);
                                            }
                                            catch (MatchException matchException10) {
                                                try {
                                                    throw new RuntimeException(matchException10);
                                                }
                                                catch (MatchException matchException11) {
                                                    throw new RuntimeException(matchException11);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        {
            if (n12 < 0) return 0 != 0;
            if (n14 < 0) return 0 != 0;
        }
        if (n15 < 0) return 0 != 0;
        if (n13 >= this.bh) return 0 != 0;
        if (n14 >= this.bi) return 0 != 0;
        if (n15 >= this.bj) {
            return 0 != 0;
        }
        int n16 = (n14 * this.bj + n15) * this.bh + n13;
        try {
            if ((this.a[n16 >>> 6] & 1L << (n16 & 0x3F)) == 0L) return false;
            return true;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{vG.class, "be;bf;bg;bh;bi;bj;a", "be", "bf", "bg", "bh", "bi", "bj", "a"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{vG.class, "be;bf;bg;bh;bi;bj;a", "be", "bf", "bg", "bh", "bi", "bj", "a"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{vG.class, "be;bf;bg;bh;bi;bj;a", "be", "bf", "bg", "bh", "bi", "bj", "a"}, this, object);
    }

    public int be() {
        return this.be;
    }

    public int bf() {
        return this.bf;
    }

    public int bg() {
        return this.bg;
    }

    public int bh() {
        return this.bh;
    }

    public int bi() {
        return this.bi;
    }

    public int bj() {
        return this.bj;
    }
}

