/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.aH;
import dev.boze.client.aJ;
import dev.boze.client.aK;
import dev.boze.client.d5;
import dev.boze.client.lK;
import dev.boze.client.lL;
import dev.boze.client.lN;
import dev.boze.client.mixininterfaces.IEndCrystalEntity;
import dev.boze.client.oh_;
import dev.boze.client.oz_;
import dev.boze.client.sL;
import dev.boze.client.t6;
import dev.boze.client.vj_;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.NetherPortalBlock;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class om_
implements MinecraftAccess {
    private final lK a;
    private final Direction[] b = new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST};
    private static final long c = 34739596247506L;
    private static final long d;

    public om_(lK lK2) {
        this.a = lK2;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Pair a(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object[] v11 = new Object[0];
        Object[] v12 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object[] v4 = new Object[0];
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object[] v8 = new Object[0];
        Object v9 = null;
        long var11_7 = 0L;
        Object var13_8 = null;
        Object var14_9 = null;
        Object var2_2 = null;
        long var3_3 = 0L;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block27: {
            block25: {
                block26: {
                    block23: {
                        block24: {
                            block22: {
                                var2_2 = (BlockPos)var1_1[0];
                                var3_3 = (Long)var1_1[1];
                                v0 = var3_3 = om_.c ^ var3_3;
                                var5_4 = v0 ^ 5450726926068L;
                                var7_5 = v0 ^ 105889540877717L;
                                var9_6 = v0 ^ 91525306475957L;
                                var11_7 = v0 ^ 17877752108600L;
                                var13_8 = StringDecryptor.a("r", (long)-6888347315807139026L, (long)var3_3);
                                v1 /* !! */  = StringDecryptor.a("\u00fd", (Object)lL.x, (Object)new Object[0], (long)-6861066880700872363L, (long)var3_3);
                                if (var13_8 != false) break block22;
                                try {
                                    if (v1 /* !! */  != false) {
                                    }
                                    // pseudo: GOTO lbl_1000
                                }
                                catch (MatchException v2) {
                                    throw v2;
                                }
                                catch (MatchException v3) {
                                    throw v3;
                                }
                                v4 = new Object[1];
                                v4[0] = var9_6;
                                v1 /* !! */  = StringDecryptor.a("\u00fd", (Object)lL.x.C, (Object)v4, (long)-6690169405177219112L, (long)var3_3);
                            }
                            v5 = var13_8;
                            if (var3_3 <= 0L) break block23;
                            if (v5 != false) break block24;
                            try {
                                if (v1 /* !! */  != false) {
                                }
                                // pseudo: GOTO lbl_1000
                            }
                            catch (MatchException v6) {
                                throw v6;
                            }
                            catch (MatchException v7) {
                                throw v7;
                            }
                            v8 = new Object[1];
                            v8[0] = var5_4;
                            v1 /* !! */  = StringDecryptor.a("\u00fd", (Object)lL.x.C, (Object)v8, (long)-6508149118689600234L, (long)var3_3);
                        }
                        v5 = var13_8;
                    }
                    if (var3_3 < 0L) break block25;
                    if (v5 != false) break block26;
                    try {
                        if (v1 /* !! */  != false) {
                        }
                        // pseudo: GOTO lbl_1000
                    }
                    catch (MatchException v9) {
                        throw v9;
                    }
                    catch (MatchException v10) {
                        throw v10;
                    }
                    v11 = new Object[1];
                    v11[0] = var7_5;
                    v1 /* !! */  = (CallSite)var2_2.equals(StringDecryptor.a("\u00fd", (Object)lL.x.C, (Object)v11, (long)-6693267343360285681L, (long)var3_3));
                }
                v5 = var13_8;
            }
            if (v5 == false) {
                // pseudo: if (v1 /* !! */  == false) goto lbl_1000
lbl_1000:
                // 1 sources

                {
                    v1 /* !! */  = (CallSite)true;
                    // pseudo: GOTO lbl67
                }
            }
            break block27;
lbl_1000:
            // 4 sources

            {
                v1 /* !! */  = (CallSite)false;
            }
        }
        var14_9 /* !! */  = v1 /* !! */ ;
        v12 = new Object[3];
        v12[2] = (boolean)var14_9 /* !! */ ;
        v12[1] = var2_2;
        v12[0] = var11_7;
        return StringDecryptor.a("\u00fd", (Object)this, (Object)v12, (long)-6745868406960913768L, (long)var3_3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Pair b(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v24 = null;
        Object[] v27 = new Object[0];
        Object[] v28 = new Object[0];
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object[] v31 = new Object[0];
        Object[] v32 = new Object[0];
        Object[] v33 = new Object[0];
        Object v34 = null;
        Object[] v35 = new Object[0];
        Object v36 = null;
        Object[] v37 = new Object[0];
        Object v38 = null;
        Object v39 = null;
        Object[] v4 = new Object[0];
        Object[] v40 = new Object[0];
        Object[] v41 = new Object[0];
        Object[] v42 = new Object[0];
        Object v43 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var10_7 = 0L;
        long var12_8 = 0L;
        long var14_9 = 0L;
        long var16_10 = 0L;
        long var18_11 = 0L;
        long var20_12 = 0L;
        long var22_13 = 0L;
        long var24_14 = 0L;
        Object var26_15 = null;
        Object var27_16 = null;
        Object var28_17 = null;
        Object var29_18 = null;
        Object var2_3 = null;
        Object var30_19 = null;
        Object var30_20 = null;
        Object var30_21 = null;
        Object var31_22 = null;
        Object var31_23 = null;
        Object var31_24 = null;
        Object var32_25 = null;
        Object var32_26 = null;
        Object var33_27 = null;
        Object var34_28 = null;
        Object var35_29 = null;
        long var3_2 = 0L;
        boolean var5_4 = false;
        long var6_5 = 0L;
        long var8_6 = 0L;
        block93: {
            block94: {
                block87: {
                    block92: {
                        block89: {
                            block90: {
                                block86: {
                                    block91: {
                                        var3_2 = (Long)var1_1[0];
                                        var2_3 = (BlockPos)var1_1[1];
                                        var5_4 = (Boolean)var1_1[2];
                                        v0 = var3_2 = om_.c ^ var3_2;
                                        var6_5 = v0 ^ 22706429784506L;
                                        var8_6 = v0 ^ 62806682437076L;
                                        var10_7 = v0 ^ 89320394160711L;
                                        var12_8 = v0 ^ 102401272378377L;
                                        var14_9 = v0 ^ 27338359010848L;
                                        var16_10 = v0 ^ 14827807954177L;
                                        var18_11 = v0 ^ 83338619641886L;
                                        var20_12 = v0 ^ 128284134865359L;
                                        var22_13 = v0 ^ 7062874198902L;
                                        var24_14 = v0 ^ 113440774399705L;
                                        var26_15 = StringDecryptor.a("r", (long)-5216651520483790388L, (long)var3_2);
                                        v1 = var2_3.getY();
                                        if (var26_15 != false) {
                                            block84: {
                                                try {
                                                    if (v1 != om_.l.level.getMaxY() - 1) break block84;
                                                }
                                                catch (MatchException v2) {
                                                    throw v2;
                                                }
                                                catch (MatchException v3) {
                                                    throw v3;
                                                }
                                                v1 = 1;
                                                break block91;
                                            }
                                            v1 = 0;
                                        }
                                    }
                                    var27_16 = v1;
                                    v4 = new Object[2];
                                    v4[1] = var8_6;
                                    v4[0] = var2_3;
                                    v5 /* !! */  = StringDecryptor.a("\u00fd", (Object)this, (Object)v4, (long)-5240060440369116689L, (long)var3_2);
                                    if (var26_15 != false) {
                                        try {
                                            if (v5 /* !! */  == false) {
                                                return null;
                                            }
                                        }
                                        catch (MatchException v6) {
                                            throw v6;
                                        }
                                        catch (MatchException v7) {
                                            throw v7;
                                        }
                                        v5 /* !! */  = (CallSite)var5_4;
                                    }
                                    if (v5 /* !! */  != false) break block92;
                                    var28_17 = var2_3.above();
                                    v8 /* !! */  = var27_16;
                                    if (var26_15 != false) {
                                        block85: {
                                            try {
                                                if (v8 /* !! */  != 0) break block85;
                                            }
                                            catch (MatchException v9) {
                                                throw v9;
                                            }
                                            catch (MatchException v10) {
                                                throw v10;
                                            }
                                            v8 /* !! */  = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{var28_17}, (long)-5274191244325659086L, (long)var3_2);
                                            if (var3_2 < 0L) break block86;
                                            if (v8 /* !! */  == 0) {
                                                return null;
                                            }
                                        }
                                        v8 /* !! */  = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{var28_17}, (long)-5363179689587471319L, (long)var3_2);
                                    }
                                }
                                if (v8 /* !! */  != 0) {
                                    return null;
                                }
                                var29_18 /* !! */  = this.b;
                                var30_19 = var29_18 /* !! */ .length;
                                var31_22 = 0;
                                while (var31_22 < var30_19) {
                                    var32_25 = var29_18 /* !! */ [var31_22];
                                    v13 = var26_15;
                                    if (var3_2 >= 0L) {
                                        if (v13 != false) {
                                            try {
                                                v14 = this;
                                                if (var26_15 == false) break block87;
                                            }
                                            catch (MatchException v15) {
                                                throw v15;
                                            }
                                            catch (MatchException v16) {
                                                throw v16;
                                            }
                                            if (StringDecryptor.a("\u00fd", (Object)v14, (Object)new Object[]{var28_17.relative(var32_25)}, (long)-5363179689587471319L, (long)var3_2) != false) {
                                                return null;
                                            }
                                            ++var31_22;
                                        }
                                        v13 = var26_15;
                                    }
                                    if (v13 != false) continue;
                                }
                                var29_18 /* !! */  = var2_3.above(2);
                                v18 /* !! */  = var27_16;
                                if (var26_15 != false) {
                                    block88: {
                                        try {
                                            if (v18 /* !! */  != 0) break block88;
                                        }
                                        catch (MatchException v19) {
                                            throw v19;
                                        }
                                        catch (MatchException v20) {
                                            throw v20;
                                        }
                                        v21 = this.a.P.a();
                                        if (!v21) break block88;
                                        v18 /* !! */  = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{var29_18 /* !! */ }, (long)-5274191244325659086L, (long)var3_2);
                                        v24 = var26_15;
                                        if (var3_2 <= 0L) break block89;
                                        if (v24 == false) break block90;
                                        if (v18 /* !! */  == 0) {
                                            return null;
                                        }
                                    }
                                    v27 = new Object[1];
                                    v27[0] = var10_7;
                                    v18 /* !! */  = (int)d5.b(v27);
                                }
                            }
                            if (var3_2 < 0L) { /* pseudo: GOTO lbl149 */ }
                            v24 = var26_15;
                        }
                        if (v24 == false) { /* pseudo: GOTO lbl149 */ }
                        if (v18 /* !! */  != 0) {
                            var30_20 = new AABB(var2_3.above());
                        } else {
                            v18 /* !! */  = (int)this.a.P.a().booleanValue();
lbl149:
                            // 3 sources

                            var31_23 = v18 /* !! */  != 0 ? 2.0 : 1.0;
                            var30_20 = new AABB(var2_3).expandTowards(0.0, var31_23, 0.0);
                        }
                        v14 = this;
                        if (var26_15 != false) {
                            try {
                                v28 = new Object[2];
                                v28[1] = var16_10;
                                v28[0] = var30_20;
                                if (StringDecryptor.a("\u00fd", (Object)v14, (Object)v28, (long)-5197742670595178215L, (long)var3_2) != false) {
                                    return null;
                                }
                            }
                            catch (MatchException v29) {
                                throw v29;
                            }
                            catch (MatchException v30) {
                                throw v30;
                            }
                        }
                        break block87;
                    }
                    v14 = this;
                }
                v31 = new Object[3];
                v31[2] = var12_8;
                v31[1] = aH.Place;
                v31[0] = om_.l.player;
                var28_17 = StringDecryptor.a("\u00fd", (Object)v14.a.af, (Object)v31, (long)-5252935695548045414L, (long)var3_2);
                var29_18 /* !! */  = var28_17.add(0.0, om_.l.player.getEyeHeight(om_.l.player.getPose()), 0.0);
                v32 = new Object[2];
                v32[1] = var2_3;
                v32[0] = var24_14;
                var30_21 = StringDecryptor.a("\u00fd", (Object)this, (Object)v32, (long)-5188612909176583517L, (long)var3_2);
                v33 = new Object[3];
                v33[2] = var20_12;
                v33[1] = var30_21;
                v33[0] = var29_18 /* !! */ ;
                var31_24 = t6.b(v33);
                var32_26 = true;
                var33_27 = new Vec3((double)var2_3.getX() + 0.5, (double)var2_3.getY() + 1.0, (double)var2_3.getZ() + 0.5);
                v34 = this.a.C;
                if (var26_15 == false) break block93;
                v35 = new Object[4];
                v35[3] = var31_24;
                v35[2] = var28_17;
                v35[1] = var33_27;
                v35[0] = var18_11;
                if (StringDecryptor.a("\u00fd", (Object)v34, (Object)v35, (long)-5259284950920918329L, (long)var3_2) != false) break block94;
                v36 /* !! */  = false;
                if (var3_2 <= 0L) { /* pseudo: GOTO lbl208 */ }
                var32_26 = v36 /* !! */ ;
                try {
                    v37 = new Object[3];
                    v37[2] = var28_17;
                    v37[1] = var22_13;
                    v37[0] = var33_27;
                    v36 /* !! */  = StringDecryptor.a("\u00fd", (Object)this.a.C, (Object)v37, (long)-5465655343980353099L, (long)var3_2);
lbl208:
                    // 2 sources

                    if (!v36 /* !! */ ) {
                        return null;
                    }
                }
                catch (MatchException v38) {
                    throw v38;
                }
                catch (MatchException v39) {
                    throw v39;
                }
            }
            v34 = this.a.C;
        }
        v40 = new Object[2];
        v40[1] = var14_9;
        v40[0] = var2_3;
        var34_28 = StringDecryptor.a("\u00fd", (Object)v34, (Object)v40, (long)-5237673641956096043L, (long)var3_2);
        if (var34_28 == null) {
            return null;
        }
        v41 = new Object[3];
        v41[2] = var12_8;
        v41[1] = aH.Full;
        v41[0] = om_.l.player;
        v42 = new Object[5];
        v42[4] = sL.a;
        v42[3] = var6_5;
        v42[2] = var33_27;
        v42[1] = StringDecryptor.a("\u00fd", (Object)this.a.af, (Object)v41, (long)-5252935695548045414L, (long)var3_2);
        v42[0] = om_.l.player;
        var35_29 = sL.a(v42);
        v43 = oz_.a;
        if (var3_2 > 0L && var26_15 != false) {
            if (v43 != 0) {
                var35_29 = 0.0;
            }
            v43 = (cfr_temp_0 = (double)(om_.l.player.getHealth() + om_.l.player.getAbsorptionAmount()) - (var35_29 + 2.0)) == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
        }
        if (v43 > 0) return Pair.of(new vj_(var2_3, (BlockHitResult)var34_28, var32_26, var5_4), var35_29);
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method
    // removed duplicate method

    public boolean c(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        return om_.l.level.getBlockState(blockPos).getBlock() instanceof NetherPortalBlock;
    }

    /*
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
    public boolean d(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object[] v11 = new Object[0];
        Object v12 = null;
        Object v13 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object[] v8 = new Object[0];
        Object v9 = null;
        Object var10_7 = null;
        Object var10_8 = null;
        Object var11_9 = null;
        Object var12_10 = null;
        Object var13_11 = null;
        Object var14_12 = null;
        long var2_3 = 0L;
        Object var4_2 = null;
        long var5_4 = 0L;
        long var7_5 = 0L;
        Object var9_6 = null;
        var4_2 = (AABB)var1_1[0];
        var2_3 = (Long)var1_1[1];
        v0 = var2_3 = om_.c ^ var2_3;
        var5_4 = v0 ^ 116448613686706L;
        var7_5 = v0 ^ 134526566187223L;
        var9_6 = StringDecryptor.a("r", (long)2548669751113369623L, (long)var2_3);
        try {
            var10_7 = om_.l.level.entitiesForRendering().iterator();
lbl11:
            // 2 sources

            block18: while (true) {
                v1 /* !! */  = var10_7.hasNext();
                while (true) {
                    if (v1 /* !! */  == false) return false;
                    var11_9 = var10_7.next();
                    v2 /* !! */  = var9_6;
                    if (var2_3 < 0L) return v2 /* !! */ ;
                    if (var2_3 < 0L) return v2 /* !! */ ;
                    if (v2 /* !! */  != false) return false;
                    v3 = var11_9;
                    if (var2_3 > 0L && var9_6 == false) {
                        if (v3 == null && var2_3 >= 0L) continue block18;
                        v3 = var11_9;
                    }
                    v4 = v3 instanceof EndCrystal;
                    v5 = var9_6;
                    if (var2_3 < 0L) { /* pseudo: GOTO lbl53 */ }
                    if (v5 != false) { /* pseudo: GOTO lbl52 */ }
                    if (v4 == 0) { /* pseudo: GOTO lbl51 */ }
                    var12_10 = (EndCrystal)var11_9;
                    v6 /* !! */  = var4_2.intersects(var11_9.getBoundingBox());
                    v7 = var9_6;
                    if (var2_3 >= 0L) {
                    }
                    // pseudo: GOTO lbl46
                    break;
                }
                break;
            }
        }
        catch (Exception var10_8) {
            // empty catch block
            return false;
        }
        if (v7 != false) { /* pseudo: GOTO lbl45 */ }
        {
            if (!v6 /* !! */ ) { /* pseudo: GOTO lbl87 */ }
            v8 = new Object[2];
            v8[1] = var7_5;
            v8[0] = var12_10;
            v6 /* !! */  = StringDecryptor.a("\u00fd", (Object)this, (Object)v8, (long)2542938088106352879L, (long)var2_3);
lbl45:
            // 2 sources

            v7 = var9_6;
lbl46:
            // 2 sources

            if (v7 != false) return v6 /* !! */ ;
            if (v6 /* !! */ ) {
                return true;
            }
            // pseudo: GOTO lbl87
lbl51:
            // 1 sources

            v4 = var11_9 instanceof Player;
lbl52:
            // 2 sources

            v5 = var9_6;
lbl53:
            // 2 sources

            if (v5 != false) { /* pseudo: GOTO lbl83 */ }
            if (v4 == 0) { /* pseudo: GOTO lbl82 */ }
            var13_11 = (Player)var11_9;
            cfr_temp_0 = var13_11.position().distanceTo(var4_2.getCenter()) - 4.0;
            v4 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
            v9 = var9_6;
            if (var2_3 < 0L) { /* pseudo: GOTO lbl84 */ }
        }
        if (v9 != false) { /* pseudo: GOTO lbl83 */ }
        if (v4 >= 0) { /* pseudo: GOTO lbl82 */ }
        v10 = this.a;
        if (var9_6 != false) { /* pseudo: GOTO lbl66 */ }
        {
            block35: {
                block36: {
                    if (v10.D.c.a() == aJ.Full) {
                        v10 = this.a;
lbl66:
                        // 2 sources

                        v11 = new Object[3];
                        v11[2] = aH.Place;
                        v11[1] = var5_4;
                        v11[0] = var13_11;
                        v12 = StringDecryptor.a("\u00fd", (Object)v10.af, (Object)v11, (long)2404634932833720248L, (long)var2_3);
                    } else {
                        v12 = var13_11.getBoundingBox();
                    }
                    var14_12 = v12;
                    v13 = var4_2.intersects(var14_12);
                    if (var9_6 != false) return v13;
                    if (v13) {
                        return true;
                    }
                    v1 /* !! */  = var9_6;
                    if (var2_3 <= 0L) break block35;
                    if (!v1 /* !! */ ) break block36;
lbl82:
                    // 3 sources

                    v4 = var4_2.intersects(var11_9.getBoundingBox());
lbl83:
                    // 3 sources

                    v9 = var9_6;
lbl84:
                    // 2 sources

                    if (v9 != false) return (boolean)v4;
                    if (v4 != 0) {
                        return (boolean)1;
                    }
                }
                v1 /* !! */  = var9_6;
            }
            if (var2_3 < 0L) { /* pseudo: continue */ }
            if (v1 /* !! */ ) return false;
            // pseudo: continue;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean e(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        l = c ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)6953532011510048297L, (long)l);
        boolean bl = oz_.a;
        if (callSite != false) {
            try {
                if (bl) {
                    return true;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = this.a.D.p.a();
        }
        if (callSite == false) return bl;
        try {
            if (bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (this.a.D.m.a() == aK.Balance) return true;
        double d9 = d - (double)this.a.D.n.a(new Object[0]).floatValue();
        double d10 = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
        if (d10 <= 0) return true;
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean f(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object[] v9 = new Object[0];
        long var2_3 = 0L;
        Object var4_2 = null;
        long var5_4 = 0L;
        Object var7_5 = null;
        Object var8_6 = null;
        block31: {
            block32: {
                var4_2 = (EndCrystal)var1_1[0];
                var2_3 = (Long)var1_1[1];
                var5_4 = (var2_3 = om_.c ^ var2_3) ^ 53507419027257L;
                var7_5 = StringDecryptor.a("r", (long)-6747566094923413230L, (long)var2_3);
                cfr_temp_0 = (float)var4_2.tickCount - this.a.S.a(new Object[0]).floatValue();
                v0 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                if (var7_5 == false) {
                    try {
                        if (v0 < 0) {
                            return false;
                        }
                    }
                    catch (MatchException v1) {
                        throw v1;
                    }
                    catch (MatchException v2) {
                        throw v2;
                    }
                    v0 = (float)((IEndCrystalEntity)var4_2).isAbandoned();
                }
                v3 = var7_5;
                if (var2_3 > 0L) {
                    if (v3 == false) {
                        try {
                            if (v0 != false) {
                                return true;
                            }
                        }
                        catch (MatchException v4) {
                            throw v4;
                        }
                        catch (MatchException v5) {
                            throw v5;
                        }
                        cfr_temp_1 = (double)(System.currentTimeMillis() - ((IEndCrystalEntity)var4_2).getLastAttackTime()) - StringDecryptor.a("r", (Object)new Object[0], (long)-6809922545182985192L, (long)var2_3).c.a;
                        v0 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                    }
                    v3 = var7_5;
                }
                if (v3 != false) return (boolean)v0;
                try {
                    if (v0 <= 0) break block31;
                }
                catch (MatchException v6) {
                    throw v6;
                }
                catch (MatchException v7) {
                    throw v7;
                }
                if (var4_2 == this.a.ah.f) break block31;
                v9 = new Object[1];
                v9[0] = var5_4;
                v10 = StringDecryptor.a("\u00fd", (Object)lN.x, (Object)v9, (long)-6883480104005298576L, (long)var2_3);
                if (var7_5 != false) break block32;
                v10 = v10 != 0 ? (int)om_.d : this.a.M.a(new Object[0]);
            }
            var8_6 = v10;
            v12 = var4_2.tickCount;
            v13 = var7_5;
            if (var2_3 < 0L) { /* pseudo: GOTO lbl64 */ }
            if (v13 != false) return v12;
            try {
                v13 = var8_6;
lbl64:
                // 2 sources

                if (v12 < v13) return false;
                return true;
            }
            catch (MatchException v14) {
                throw v14;
            }
            catch (MatchException v15) {
                throw v15;
            }
        }
        v0 = (float)false;
        return (boolean)v0;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = c ^ 0x435D673B0724L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -1773753519596003280L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                d = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

