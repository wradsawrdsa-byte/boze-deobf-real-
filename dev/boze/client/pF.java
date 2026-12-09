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
import dev.boze.client.r1;
import dev.boze.client.s_;
import dev.boze.client.uZ;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.level.block.WebBlock;
import net.minecraft.world.phys.Vec3;

public class pF
extends pA {
    private int b = 0;
    private double c = 0.0;
    private static final Map g = new HashMap(13);

    public pF(long l, nA nA2) {
        super(nA2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            long l10 = l;
            long l11 = l10 ^ 0x7482B8F779DAL;
            long l12 = l10 ^ 0x444DDE9571C5L;
            CallSite callSite = StringDecryptor.a("r", (long)-5501999434920545858L, (long)l);
            pF pF2 = this;
            if (callSite == null) {
                try {
                    pF2.b = 2;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l11;
                    if (!r1.a(objectArray2)) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                pF2 = this;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l12;
            pF2.c = s_.a(objectArray3);
        }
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void c(Object[] objectArray) {
        float f;
        float f5;
        gc_ gc_2;
        block97: {
            long l;
            block96: {
                long l10;
                long l11;
                block94: {
                    double d;
                    double d9;
                    Vec3 vec3;
                    Vec3 vec32;
                    block98: {
                        block95: {
                            Vec3 vec33;
                            block93: {
                                gc_2 = (gc_)objectArray[0];
                                l11 = (Long)objectArray[1];
                                long l12 = l11;
                                long l13 = l12 ^ 0x537A34124043L;
                                l10 = l12 ^ 0x3B8C2E878B3CL;
                                long l14 = l12 ^ 0x6924B6D9E469L;
                                l = l12 ^ 0x5643CBEFECB4L;
                                CallSite callSite = StringDecryptor.a("r", (long)3374861486858153167L, (long)l11);
                                if (gc_2.f) {
                                    return;
                                }
                                if (!this.a.D.a().booleanValue()) {
                                    boolean bl;
                                    try {
                                        bl = pF.l.player.isShiftKeyDown();
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    if (bl) {
                                        return;
                                    }
                                }
                                if (!this.a.E.a().booleanValue()) {
                                    boolean bl;
                                    try {
                                        bl = pF.l.player.isInWater();
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    if (bl) return;
                                    if (pF.l.player.isUnderWater()) return;
                                    if (pF.l.player.isInLava()) {
                                        return;
                                    }
                                }
                                if (!this.a.F.a().booleanValue()) {
                                    boolean bl;
                                    try {
                                        Object[] objectArray2 = new Object[2];
                                        objectArray2[1] = WebBlock.class;
                                        objectArray2[0] = l14;
                                        bl = s_.o(objectArray2);
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    if (bl) {
                                        return;
                                    }
                                }
                                Object[] objectArray3 = new Object[1];
                                objectArray3[0] = l13;
                                if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)3321371412876038092L, (long)l11) != false) {
                                    return;
                                }
                                if (!pF.l.player.onGround()) {
                                    int n;
                                    try {
                                        n = this.b;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    if (n != 3) {
                                        return;
                                    }
                                }
                                if (!pF.l.player.horizontalCollision) {
                                    float f10;
                                    try {
                                        float f11 = pF.l.player.zza - 0.0f;
                                        f10 = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    if (f10 != false) break block93;
                                }
                                float f12 = pF.l.player.xxa;
                                if (f12 == 0.0f) break block96;
                            }
                            try {
                                if (this.b != 2) break block94;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            pF.l.player.setDeltaMovement(pF.l.player.getDeltaMovement().x, -0.5, pF.l.player.getDeltaMovement().z);
                            gc_ gc_3 = gc_2;
                            vec32 = vec33;
                            vec3 = vec33;
                            d9 = gc_2.e.x;
                            Object[] objectArray4 = new Object[1];
                            objectArray4[0] = l10;
                            if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)3345052123316162283L, (long)l11) == false) break block95;
                            d = 0.2;
                            break block98;
                        }
                        d = 0.4;
                    }
                    vec32(d9, d, gc_2.e.z);
                    gc_3.e = vec3;
                    this.c *= 2.149;
                    this.b = 3;
                    break block96;
                }
                if (this.b == 3) {
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l;
                    double d = 0.66 * (this.c - s_.a(objectArray5));
                    this.c -= d;
                    this.b = 2;
                } else {
                    pF pF2;
                    try {
                        pF2 = this;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = l10;
                    if (StringDecryptor.a("\u00fd", (Object)pF2, (Object)objectArray6, (long)3345052123316162283L, (long)l11) == false) {
                        LocalPlayer localPlayer;
                        try {
                            localPlayer = pF.l.player;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (!localPlayer.verticalCollision) break block96;
                    }
                    this.b = 1;
                }
            }
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l;
            this.c = Math.min(Math.max(this.c, s_.a(objectArray7)), (double)this.a.A.a(new Object[0]).floatValue());
            f5 = pF.l.player.zza;
            f = pF.l.player.xxa;
            try {
                if ((double)f5 == 0.0) break block97;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            double d = f;
            double d10 = 0.0;
            if (d != d10) {
                f5 = (float)((double)f5 * Math.sin(0.7853981633974483));
                f = (float)((double)f * Math.cos(0.7853981633974483));
            }
        }
        double d = (double)f5 * this.c * -Math.sin(Math.toRadians(pF.l.player.getYRot())) + (double)f * this.c * Math.cos(Math.toRadians(pF.l.player.getYRot()));
        double d11 = (double)f5 * this.c * Math.cos(Math.toRadians(pF.l.player.getYRot())) - (double)f * this.c * -Math.sin(Math.toRadians(pF.l.player.getYRot()));
        gc_2.e = new Vec3(d, gc_2.e.y, d11);
        gc_2.f = true;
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
            this.c = 0.0;
            pF.l.player.setDeltaMovement(0.0, pF.l.player.getDeltaMovement().y, 0.0);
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
            objectArray4[1] = 69;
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
}

