/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.cX;
import dev.boze.client.gc_;
import dev.boze.client.nz_;
import dev.boze.client.pq_;
import dev.boze.client.s_;
import java.lang.invoke.CallSite;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Vector3d;

public class pr_
extends pq_ {
    public pr_(nz_ nz_2) {
        super(nz_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object[] v11 = new Object[0];
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v2 = null;
        Object v20 = null;
        Object v23 = null;
        Object v24 = null;
        Object v26 = null;
        Object v27 = null;
        Object[] v28 = new Object[0];
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        boolean v34 = false;
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object var10_7 = null;
        Object var11_8 = null;
        Object var12_9 = null;
        Object var14_10 = null;
        Object var16_11 = null;
        Object var17_12 = null;
        Object var17_13 = null;
        Object var17_14 = null;
        Object var18_15 = null;
        Object var20_17 = null;
        Object var2_2 = null;
        long var3_3 = 0L;
        long var5_4 = 0L;
        long var7_5 = 0L;
        Object var9_6 = null;
        block91: {
            block87: {
                block86: {
                    block83: {
                        block84: {
                            block90: {
                                block89: {
                                    block80: {
                                        block77: {
                                            block88: {
                                                var2_2 = (gc_)var1_1[0];
                                                var3_3 = (Long)var1_1[1];
                                                v0 = var3_3;
                                                var5_4 = v0 ^ 122227776016224L;
                                                var7_5 = v0 ^ 92351318363037L;
                                                var9_6 = StringDecryptor.a("r", (long)-567875657798756960L, (long)var3_3);
                                                v1 = this.a;
                                                if (var9_6 == false) {
                                                    try {
                                                        if (v1.y.a() == cX.Packet) {
                                                            return false;
                                                        }
                                                    }
                                                    catch (MatchException v2) {
                                                        throw v2;
                                                    }
                                                    catch (MatchException v3) {
                                                        throw v3;
                                                    }
                                                    v1 = this.a;
                                                }
                                                v4 = nz_.l.player.isFallFlying();
                                                if (var9_6 != false) return v4;
                                                try {
                                                    if (v4 == false) return false;
                                                }
                                                catch (MatchException v5) {
                                                    throw v5;
                                                }
                                                catch (MatchException v6) {
                                                    throw v6;
                                                }
                                                v7 = this.a.y.a();
                                                v8 = cX.ControlStrict;
                                                if (v7 == v8) return false;
                                                if (this.a.y.a() == cX.ControlRocket) return false;
                                                var10_7 = new Vector3d(pr_.l.player.getDeltaMovement().x, pr_.l.player.getDeltaMovement().y, pr_.l.player.getDeltaMovement().z);
                                                var11_8 = pr_.l.player.getLookAngle();
                                                var12_9 = Math.sqrt(var11_8.x * var11_8.x + var11_8.z * var11_8.z);
                                                var14_10 = pr_.l.player.getDeltaMovement().horizontalDistance();
                                                v11 = new Object[2];
                                                v11[1] = var7_5;
                                                v11[0] = (double)this.a.E.a(new Object[0]);
                                                var16_11 = s_.a(v11);
                                                v12 = var9_6;
                                                if (var3_3 < 0L) break block88;
                                                if (v12 == false) {
                                                    try {
                                                        if (!pr_.l.options.keyShift.isDown()) break block77;
                                                    }
                                                    catch (MatchException v13) {
                                                        throw v13;
                                                    }
                                                    catch (MatchException v14) {
                                                        throw v14;
                                                    }
                                                    var10_7.set(var16_11.x, -this.a.G.a(new Object[0]).doubleValue(), var16_11.z);
                                                }
                                                if (var3_3 < 0L) break block89;
                                                v12 = var9_6;
                                            }
                                            if (v12 == false) break block89;
                                        }
                                        try {
                                            v15 = this.a.y.a();
                                            v16 = cX.Control;
                                            if (var3_3 <= 0L) break block78;
                                        }
                                        catch (MatchException v17) {
                                            throw v17;
                                        }
                                        catch (MatchException v18) {
                                            throw v18;
                                        }
                                        if (var3_3 <= 0L) break block78;
                                        if (v15 != v16) { /* pseudo: break block79 */ }
                                        v20 = pr_.l.options.keyJump.isDown();
                                        if (var3_3 <= 0L) break block80;
                                        if (v20 == 0) { /* pseudo: break block79 */ }
                                        v23 = var14_10;
                                        if (var3_3 <= 0L) break block81;
                                        v24 = 1.0;
                                        cfr_temp_0 = v23 - v24;
                                        v20 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                    }
                                    if (v20 > 0) {
                                        block81: {
                                            v23 = var14_10 * 0.01325 * this.a.F.a(new Object[0]);
                                        }
                                        var17_12 = v23;
                                        var10_7.y += var17_12 * 3.2;
                                        var10_7.x -= var11_8.x * var17_12 / var12_9;
                                        var10_7.z -= var11_8.z * var17_12 / var12_9;
                                        if (var3_3 > 0L) {
                                            // empty if block
                                        }
                                    } else {
                                        block78: {
                                            v15 = this.a.y.a();
                                            v16 = cX.Creative;
                                        }
                                        if (v15 == v16) {
                                            try {
                                                if (!pr_.l.options.keyJump.isDown()) { /* pseudo: break block82 */ }
                                            }
                                            catch (MatchException v26) {
                                                throw v26;
                                            }
                                            catch (MatchException v27) {
                                                throw v27;
                                            }
                                            var10_7.set(var16_11.x, this.a.F.a(new Object[0]), var16_11.z);
                                            if (var3_3 > 0L) {
                                                // empty if block
                                            }
                                        } else {
                                            var10_7.set(var16_11.x, -3.0E-14, var16_11.z);
                                        }
                                    }
                                }
                                if (!this.a.B.a().booleanValue()) break block86;
                                var17_13 = pr_.l.player.getBoundingBox().move(var10_7.x * this.a.C.a(new Object[0]), var10_7.y * this.a.C.a(new Object[0]), var10_7.z * this.a.C.a(new Object[0]));
                                v28 = new Object[2];
                                v28[1] = var17_13;
                                v28[0] = var5_4;
                                v29 /* !! */  = var18_15 = StringDecryptor.a("\u00fd", (Object)this, (Object)v28, (long)-353332222296531390L, (long)var3_3);
                                v30 = var9_6;
                                if (var3_3 <= 0L) break block83;
                                if (v30 != false) break block84;
                                if (v29 /* !! */  != false) break block90;
                                for (VoxelShape var20_17 : pr_.l.level.getBlockCollisions(pr_.l.player, var17_13)) {
                                    block85: {
                                        v29 /* !! */  = (CallSite)var20_17.isEmpty();
                                        v30 = var9_6;
                                        if (var3_3 <= 0L) break block83;
                                        if (var3_3 < 0L) { /* pseudo: GOTO lbl154 */ }
                                        if (v30 != false) break block84;
                                        try {
                                            v31 = var9_6;
lbl154:
                                            // 2 sources

                                            if (v31 != false) break block85;
                                        }
                                        catch (MatchException v32) {
                                            throw v32;
                                        }
                                        catch (MatchException v33) {
                                            throw v33;
                                        }
                                        if (v29 /* !! */  != false && var3_3 >= 0L) continue;
                                        v34 = true;
                                    }
                                    var18_15 = v34;
                                    break;
                                }
                            }
                            v29 /* !! */  = var18_15;
                        }
                        v30 = var9_6;
                    }
                    if (v30 != false) return (boolean)v29 /* !! */ ;
                    try {
                        if (v29 /* !! */  == false) break block86;
                    }
                    catch (MatchException v35) {
                        throw v35;
                    }
                    catch (MatchException v36) {
                        throw v36;
                    }
                    var2_2.f = true;
                    var2_2.e = Vec3.ZERO;
                    v29 /* !! */  = (CallSite)true;
                    return (boolean)v29 /* !! */ ;
                }
                if (this.a.y.a() != cX.Control) break block87;
                var17_14 = pr_.l.player.getDeltaMovement();
                v37 /* !! */  = var9_6;
                if (var3_3 < 0L) { /* pseudo: GOTO lbl191 */ }
                if (v37 /* !! */  != false) break block91;
                try {
                    cfr_temp_1 = var17_14.subtract(var10_7.x, var10_7.y, var10_7.z).length() - 0.5;
                    v37 /* !! */  = (CallSite)(cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1));
lbl191:
                    // 2 sources

                    if (v37 /* !! */  <= 0) break block87;
                }
                catch (MatchException v38) {
                    throw v38;
                }
                catch (MatchException v39) {
                    throw v39;
                }
                var10_7.set(var17_14.x + (var10_7.x - var17_14.x) * this.a.K.a(new Object[0]), var17_14.y + (var10_7.y - var17_14.y) * this.a.K.a(new Object[0]), var17_14.z + (var10_7.z - var17_14.z) * this.a.K.a(new Object[0]));
            }
            pr_.l.player.setDeltaMovement(new Vec3(var10_7.x, var10_7.y, var10_7.z));
            var2_2.f = true;
        }
        var2_2.e = pr_.l.player.getDeltaMovement();
        return false;
    }
}

