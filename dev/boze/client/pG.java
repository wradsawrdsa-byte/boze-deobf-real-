/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.TravelEvent;
import dev.boze.client.fV;
import dev.boze.client.gF;
import dev.boze.client.gc_;
import dev.boze.client.gf_;
import dev.boze.client.hb_;
import dev.boze.client.nA;
import dev.boze.client.pA;
import dev.boze.client.s_;
import dev.boze.client.uZ;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.core.SectionPos;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.WebBlock;
import net.minecraft.world.phys.Vec3;

public class pG
extends pA {
    private static final long b;

    public pG(nA nA2) {
        super(nA2);
    }

    @Override
    public void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
    }

    @Override
    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x3EF1CED5EA3BL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = this.a;
        objectArray2[0] = l10;
        uZ.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void c(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object[] v15 = new Object[0];
        Object v17 = null;
        Object[] v18 = new Object[0];
        Object[] v19 = new Object[0];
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
        Object v3 = null;
        Object v4 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object var11_7 = null;
        Object var12_8 = null;
        Object var13_9 = null;
        Object var15_10 = null;
        Object var17_11 = null;
        double var19_12 = 0.0;
        Object var19_13 = null;
        Object var19_14 = null;
        Object var20_15 = null;
        Object var21_16 = null;
        long var2_3 = 0L;
        Object var4_2 = null;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block86: {
            block90: {
                block91: {
                    block84: {
                        block92: {
                            block89: {
                                block83: {
                                    block82: {
                                        block88: {
                                            block87: {
                                                block79: {
                                                    block80: {
                                                        block81: {
                                                            block77: {
                                                                block78: {
                                                                    var4_2 = (gc_)var1_1[0];
                                                                    var2_3 = (Long)var1_1[1];
                                                                    v0 = var2_3;
                                                                    var5_4 = v0 ^ 91784324726851L;
                                                                    var7_5 = v0 ^ 115606407472233L;
                                                                    var9_6 = v0 ^ 4161622590878L;
                                                                    var11_7 = StringDecryptor.a("r", (long)3374861486858153167L, (long)var2_3);
                                                                    v1 /* !! */  = var4_2.f;
                                                                    if (var11_7 == null) {
                                                                        if (v1 /* !! */ ) {
                                                                            return;
                                                                        }
                                                                        v1 /* !! */  = this.a.D.a();
                                                                    }
                                                                    if (var11_7 == null) {
                                                                        block76: {
                                                                            try {
                                                                                if (v1 /* !! */ ) break block76;
                                                                            }
                                                                            catch (MatchException v2) {
                                                                                throw v2;
                                                                            }
                                                                            catch (MatchException v3) {
                                                                                throw v3;
                                                                            }
                                                                            v1 /* !! */  = pG.l.player.isShiftKeyDown();
                                                                            v4 = var11_7;
                                                                            if (var2_3 <= 0L) break block77;
                                                                            if (v4 != null) break block78;
                                                                            if (v1 /* !! */ ) {
                                                                                return;
                                                                            }
                                                                        }
                                                                        v1 /* !! */  = this.a.E.a();
                                                                    }
                                                                }
                                                                v4 = var11_7;
                                                            }
                                                            if (v4 != null) break block87;
                                                            try {
                                                                if (v1 /* !! */ ) break block79;
                                                            }
                                                            catch (MatchException v6) {
                                                                throw v6;
                                                            }
                                                            catch (MatchException v7) {
                                                                throw v7;
                                                            }
                                                            v1 /* !! */  = pG.l.player.isInWater();
                                                            v8 = var11_7;
                                                            if (var2_3 < 0L) break block80;
                                                            if (v8 != null) break block81;
                                                            if (v1 /* !! */  != false) return;
                                                            v1 /* !! */  = pG.l.player.isUnderWater();
                                                        }
                                                        v8 = var11_7;
                                                    }
                                                    if (var2_3 > 0L) {
                                                        if (v8 == null) {
                                                            try {
                                                                if (v1 /* !! */  != false) return;
                                                            }
                                                            catch (MatchException v11) {
                                                                throw v11;
                                                            }
                                                            catch (MatchException v12) {
                                                                throw v12;
                                                            }
                                                            v1 /* !! */  = pG.l.player.isInLava();
                                                        }
                                                        v8 = var11_7;
                                                    }
                                                    if (var2_3 < 0L) break block88;
                                                    if (v8 == null) {
                                                        if (v1 /* !! */ ) {
                                                            return;
                                                        } else {
                                                            // pseudo: GOTO lbl79
                                                        }
                                                    }
                                                    break block87;
                                                }
                                                v1 /* !! */  = this.a.F.a();
                                            }
                                            v8 = var11_7;
                                        }
                                        if (v8 != null) break block83;
                                        try {
                                            if (v1 /* !! */ ) break block82;
                                        }
                                        catch (MatchException v13) {
                                            throw v13;
                                        }
                                        catch (MatchException v14) {
                                            throw v14;
                                        }
                                        v15 = new Object[2];
                                        v15[1] = WebBlock.class;
                                        v15[0] = var7_5;
                                        v1 /* !! */  = s_.o(v15);
                                        if (var11_7 != null) break block83;
                                        if (v1 /* !! */ ) {
                                            return;
                                        }
                                    }
                                    v17 = this;
                                    if (var11_7 != null) break block89;
                                    v18 = new Object[1];
                                    v18[0] = var5_4;
                                    v1 /* !! */  = StringDecryptor.a("\u00fd", (Object)v17, (Object)v18, (long)3321371412876038092L, (long)var2_3);
                                }
                                if (v1 /* !! */ ) {
                                    return;
                                }
                                v17 = this;
                            }
                            v19 = new Object[2];
                            v19[1] = (double)(v17.a.A.a(new Object[0]).floatValue() * 10.0f);
                            v19[0] = var9_6;
                            var12_8 = s_.c(v19);
                            var13_9 = var12_8.x();
                            var15_10 = var4_2.e.y;
                            var17_11 = var12_8.z();
                            v20 = pG.l.player.hasEffect(MobEffects.SPEED);
                            v21 = var11_7;
                            if (var2_3 >= 0L) {
                                if (v21 == null) {
                                    if (v20 != 0) {
                                        var19_12 = (double)(pG.l.player.getEffect(MobEffects.SPEED).getAmplifier() + 1) * 0.205;
                                        var13_9 += var13_9 * var19_12;
                                        var17_11 += var17_11 * var19_12;
                                    }
                                    v20 = this.a.J.a().booleanValue();
                                }
                                v21 = var11_7;
                            }
                            if (v21 == null) {
                                try {
                                    if (v20 == 0) break block84;
                                }
                                catch (MatchException v22) {
                                    throw v22;
                                }
                                catch (MatchException v23) {
                                    throw v23;
                                }
                                v20 = SectionPos.posToSectionCoord(pG.l.player.getX() + var13_9 * (double)this.a.K.a(new Object[0]).intValue());
                            }
                            var19_13 = v20;
                            v24 = pG.l.player;
                            if (var2_3 <= 0L) break block90;
                            var20_15 = SectionPos.posToSectionCoord(v24.getZ() + var17_11 * (double)this.a.K.a(new Object[0]).intValue());
                            v25 = pG.l;
                            if (var11_7 != null) break block91;
                            var21_16 = v25.level.getChunkSource().hasChunk(var19_13, var20_15);
                            if (var2_3 <= 0L) break block92;
                            if (var21_16) break block84;
                            var13_9 = 0.0;
                        }
                        var17_11 = 0.0;
                    }
                    v25 = pG.l;
                }
                v24 = v25.player;
            }
            var19_14 = v24.getDeltaMovement();
            cfr_temp_0 = this.a.I.a(new Object[0]) - 1.0;
            v26 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
            if (var11_7 == null) {
                block85: {
                    try {
                        if (v26 >= 0) break block85;
                    }
                    catch (MatchException v27) {
                        throw v27;
                    }
                    catch (MatchException v28) {
                        throw v28;
                    }
                    cfr_temp_1 = var19_14.subtract(var13_9, var15_10, var17_11).length() - 0.5;
                    v26 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                    if (var2_3 < 0L) break block86;
                    if (v26 > 0) {
                        var13_9 = var19_14.x + (var13_9 - var19_14.x) * this.a.I.a(new Object[0]);
                        var17_11 = var19_14.z + (var17_11 - var19_14.z) * this.a.I.a(new Object[0]);
                    }
                }
                var4_2.e = new Vec3(var13_9, var15_10, var17_11);
                var4_2.f = true;
                cfr_temp_2 = this.a.I.a(new Object[0]) - 1.0;
                v26 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
            }
        }
        if (v26 >= 0) return;
        pG.l.player.setDeltaMovement(var4_2.e);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void d(Object[] objectArray) {
        nA nA2;
        long l;
        long l10;
        block13: {
            long l11 = (Long)objectArray[0];
            gf_ gf_2 = (gf_)objectArray[1];
            long l12 = l11;
            l10 = l12 ^ 0x27568F7BADE0L;
            long l13 = l12 ^ 0x372A6B0ABA70L;
            l = l12 ^ 0x5365D2C8818EL;
            CallSite callSite = StringDecryptor.a("r", (long)8323387219902984600L, (long)l11);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l13;
            try {
                if (s_.m(objectArray2)) break block13;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            pG.l.player.setDeltaMovement(0.0, pG.l.player.getDeltaMovement().y, 0.0);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = this.a;
            objectArray3[0] = l10;
            uZ.b(objectArray3);
            return;
        }
        try {
            nA2 = this.a;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (nA2.B.a().booleanValue()) {
            Object[] objectArray4 = new Object[4];
            objectArray4[3] = l;
            objectArray4[2] = this.a.C.a(new Object[0]) + 5.0E-4;
            objectArray4[1] = (int)b;
            objectArray4[0] = this.a;
            uZ.a(objectArray4);
            return;
        }
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = this.a;
        objectArray5[0] = l10;
        uZ.b(objectArray5);
    }

    @Override
    public void e(Object[] objectArray) {
        fV fV2 = (fV)objectArray[0];
    }

    @Override
    public void g(Object[] objectArray) {
        hb_ hb_2 = (hb_)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }

    @Override
    public void f(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        TravelEvent travelEvent = (TravelEvent)objectArray[1];
    }

    @Override
    public void h(Object[] objectArray) {
        gF gF2 = (gF)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = 0x384A14A46136L ^ 0x5655DEF63DABL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 1442178088032491116L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

