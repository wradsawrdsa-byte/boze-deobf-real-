/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.Boze;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.RotationEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.b8;
import dev.boze.client.d2;
import dev.boze.client.dZ;
import dev.boze.client.f4;
import dev.boze.client.gE;
import dev.boze.client.gH;
import dev.boze.client.hb_;
import dev.boze.client.hc_;
import dev.boze.client.hd_;
import dev.boze.client.jX;
import dev.boze.client.kd_;
import dev.boze.client.lD;
import dev.boze.client.lc_;
import dev.boze.client.md_;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.r1;
import dev.boze.client.s7;
import dev.boze.client.st_;
import dev.boze.client.tE;
import dev.boze.client.tr_;
import dev.boze.client.ty_;
import dev.boze.client.uA;
import dev.boze.client.uC;
import dev.boze.client.uE;
import dev.boze.client.uy_;
import dev.boze.client.va_;
import dev.boze.client.vd_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class mu_
extends Module {
    public static final mu_ x;
    public static boolean y;
    private final uA z;
    private final uC A;
    private final tE B;
    private HitResult[] C;
    private BlockHitResult D;
    private hc_ E;
    private final Timer F;
    private final Timer G;
    private int H;
    private Entity I;
    private static final long J;
    private static final Map M;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void a(Object[] objectArray) {
        String string;
        block5: {
            long l = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = J ^ l;
            if (!y) return;
            if (mu_.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/mu_.a>" + mu_.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mu_.a>" + string);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    private mu_() {
        long l = J ^ 0x3A7440971135L;
        long l10 = l ^ 0x772CB141C122L;
        super("Extinguish", "Automatically places water at feet when on fire", ModuleCategory.Misc, l10);
        this.z = new uA();
        this.A = new uC();
        this.B = new tE(this, 250);
        this.C = null;
        this.D = null;
        this.F = new Timer();
        this.G = new Timer();
        this.H = 0;
        this.I = null;
        Boze.d.subscribe(this.z);
        this.p = true;
        this.j(new Object[]{this.z.a(new Object[0])});
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        hc_ hc_2;
        long l;
        long l10;
        long l11;
        long l12;
        block40: {
            block39: {
                block38: {
                    l12 = (Long)objectArray[0];
                    long l13 = l12 = J ^ l12;
                    l11 = l13 ^ 0xEAA069D6ED3L;
                    l10 = l13 ^ 0x72F63091B941L;
                    long l14 = l13 ^ 0x38D504945D5AL;
                    l = l13 ^ 0x588B202DCE41L;
                    CallSite callSite = StringDecryptor.a("r", (long)-4028043579617211850L, (long)l12);
                    if (callSite != null) {
                        block35: {
                            try {
                                if (mu_.l.level.dimension() != Level.NETHER) break block35;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            this.E = null;
                            return false;
                        }
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = this.A.h;
                        objectArray2[1] = this.A.g;
                        objectArray2[0] = this.A.e;
                        st_.a.a(objectArray2);
                    }
                    mu_ mu_2 = this;
                    if (callSite != null) {
                        block36: {
                            try {
                                Object[] objectArray3 = new Object[1];
                                objectArray3[0] = l14;
                                if (StringDecryptor.a("\u00fd", (Object)mu_2, (Object)objectArray3, (long)-3831469521958004693L, (long)l12) != false) break block36;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            this.E = null;
                            return false;
                        }
                        mu_2 = this;
                    }
                    if (callSite != null) {
                        block37: {
                            try {
                                if (mu_2.C == null) break block37;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            int n = this.C.length;
                            if (n == 0) break block37;
                            mu_ mu_3 = this;
                            if (mu_3.C[0] instanceof BlockHitResult) break block38;
                        }
                        mu_2 = this;
                    }
                    mu_2.E = null;
                    return false;
                }
                this.D = (BlockHitResult)this.C[0];
                try {
                    if (kd_.x.O != null) break block39;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                hc_2 = new hc_(mu_.l.player);
                break block40;
            }
            hc_2 = kd_.x.O;
        }
        hc_ hc_3 = hc_2;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = this.D.getLocation();
        objectArray4[0] = mu_.l.player.getEyePosition();
        hc_ hc_4 = hd_.a(objectArray4);
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = this.A.f.a();
        objectArray5[1] = l11;
        objectArray5[0] = hc_4;
        this.E = hc_3.e(objectArray5);
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l;
        objectArray6[0] = this.D;
        String string = String.valueOf(mu_.l.level.getBlockState(mu_.l.player.blockPosition().below()).getBlock());
        String string2 = String.valueOf(mu_.l.level.getBlockState(mu_.l.player.blockPosition()).getBlock());
        String string3 = mu_.l.player.blockPosition().toShortString();
        String string4 = String.format("%.1f/%.1f", Float.valueOf(this.E.a(new Object[0])), Float.valueOf(this.E.b(new Object[0])));
        String string5 = String.format("%.1f/%.1f", Float.valueOf(hc_4.a(new Object[0])), Float.valueOf(hc_4.b(new Object[0])));
        CallSite callSite = StringDecryptor.a("r", (Object)objectArray6, (long)-4019788042755117563L, (long)l12);
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = "calc target=" + (String)((Object)callSite) + " targetRot=" + string5 + " rot=" + string4 + " feet=" + string3 + " feetBlock=" + string2 + " belowBlock=" + string;
        objectArray7[0] = l10;
        StringDecryptor.a("r", (Object)objectArray7, (long)-3883997487247346465L, (long)l12);
        return true;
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
    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x6DC56EF633CEL;
        long l12 = l10 ^ 0x3D997572FDFCL;
        long l13 = l10 ^ 0x670AA43A382FL;
        CallSite callSite = StringDecryptor.a("r", (long)-511214563244721464L, (long)l);
        if (callSite != null) {
            block6: {
                try {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l11;
                    if (r1.a(objectArray2)) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l12;
                objectArray3[0] = false;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-407551864203720644L, (long)l);
                return;
            }
            this.C = null;
            this.A.g.e(new Object[0]);
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l13;
            this.A.c(objectArray4);
            this.I = null;
        }
    }

    @Override
    public void l() {
        long l;
        long l10 = l = J ^ 0x4E1E861D105BL;
        long l11 = l10 ^ 0x2203EF32C679L;
        long l12 = l10 ^ 0x65DB81FF0AB3L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l12;
        objectArray[0] = this;
        ty_.a(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        this.A.c(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gE gE2) {
        boolean bl;
        long l;
        long l10 = l = J ^ 0x2C05567D8B68L;
        long l11 = l10 ^ 0x5D7CACC4A1DL;
        long l12 = l10 ^ 0x7C0519F9180L;
        long l13 = l10 ^ 0x94A668FCCD6L;
        long l14 = l10 ^ 0x1250C843D09L;
        String string = b8.b();
        try {
            if (this.A.a()) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (this.E == null) {
            Object[] objectArray = new Object[2];
            objectArray[1] = l12;
            objectArray[0] = this;
            ty_.a(objectArray);
            this.F.a(new Object[0]);
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l11;
        objectArray[0] = uy_.a;
        int n = tr_.i(objectArray);
        try {
            if (n == -1) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        int n10 = mu_.l.player.getInventory().getSelectedSlot();
        if (n10 == n) {
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = n;
            objectArray2[2] = l14;
            objectArray2[1] = 250;
            objectArray2[0] = this;
            ty_.a(objectArray2);
            return;
        }
        try {
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = this.A.i.d(new Object[0]) * 50.0;
            objectArray3[0] = l13;
            bl = this.F.a(objectArray3);
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!bl) return;
        mu_ mu_2 = this;
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = n;
        objectArray4[2] = l14;
        objectArray4[1] = 250;
        objectArray4[0] = mu_2;
        if (!ty_.a(objectArray4)) return;
        this.F.a(new Object[0]);
        this.A.i.e(new Object[0]);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=78)
    public void a(hb_ hb_2) {
        boolean bl;
        long l;
        long l10 = l = J ^ 0x347E621BE50EL;
        long l11 = l10 ^ 0x4B528CB62A26L;
        long l12 = l10 ^ 0x20A3DE7FADE1L;
        int n = (int)(l12 >>> 32);
        long l13 = l12 << 32 >>> 32;
        String string = b8.b();
        try {
            if (this.A.a()) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (this.A.d.a() == dZ.Mouse) return;
        try {
            bl = hb_2.a(new Object[0]);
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
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-1003717405091206681L, (long)l) == false) {
            return;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l13;
        objectArray2[1] = n;
        objectArray2[0] = hc_2 -> {
            BlockHitResult blockHitResult;
            block12: {
                block11: {
                    long l;
                    long l10 = l = J ^ 0x3555D9A0117DL;
                    long l11 = l10 ^ 0x6DE013FD11CDL;
                    long l12 = l10 ^ 0x3BDD034470F5L;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l11;
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = hc_2;
                    objectArray2[1] = l12;
                    objectArray2[0] = lD.b(objectArray);
                    blockHitResult = va_.a(objectArray2);
                    String string = b8.b();
                    BlockHitResult blockHitResult2 = blockHitResult;
                    if (blockHitResult2.getType() != HitResult.Type.MISS) break block11;
                    return false;
                }
                if (blockHitResult.getBlockPos().equals(this.D.getBlockPos())) break block12;
                return false;
            }
            boolean bl = blockHitResult.getDirection() == this.D.getDirection();
            return bl;
        };
        hb_2.a(new Object[]{this.E.c(objectArray2)});
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=78)
    public void a(f4 f42) {
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        block44: {
            block43: {
                mu_ mu_2;
                block39: {
                    block42: {
                        block38: {
                            long l16 = l15 = J ^ 0x182E4E764A7CL;
                            long l17 = l16 ^ 0x7EFCED9597BFL;
                            l14 = l16 ^ 0x6702A0DB8554L;
                            l13 = l16 ^ 0x365D03CECFCL;
                            l12 = l16 ^ 0x73F475DA5E60L;
                            l11 = l16 ^ 0x409B842B4ACCL;
                            l10 = l16 ^ 0x16A694922BF4L;
                            l = l16 ^ 0x4394D8780C34L;
                            String string = b8.b();
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l17;
                            try {
                                if (!r1.a(objectArray)) break block38;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (!f42.a(new Object[0])) break block42;
                        }
                        return;
                    }
                    try {
                        if (mu_.l.gui.screen() == null) break block39;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (!(mu_.l.gui.screen() instanceof wo)) {
                        return;
                    }
                }
                if (this.A.a()) break block43;
                try {
                    mu_2 = this;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (mu_2.A.d.a() != dZ.Normal) break block44;
            }
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l14;
        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)6728439444577502869L, (long)l15) == false) {
            return;
        }
        hc_ hc_2 = new hc_(mu_.l.player);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l13;
        hc_ hc_3 = this.E.b(objectArray2);
        hc_ hc_4 = hc_3.h(new Object[]{hc_2});
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = hc_4;
        objectArray3[0] = l12;
        Pair[] pairArray = hc_.a(objectArray3);
        Pair pair = pairArray[0];
        Pair[] pairArray2 = pairArray;
        int n = pairArray2.length;
        int n10 = 0;
        while (true) {
            block41: {
                BlockHitResult blockHitResult;
                Pair pair2;
                block40: {
                    if (n10 >= n) {
                        f42.e += ((Double)pair.getSecond()).doubleValue();
                        f42.b(new Object[]{true});
                        return;
                    }
                    pair2 = pairArray2[n10];
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l11;
                    Object[] objectArray5 = new Object[3];
                    objectArray5[2] = pair2;
                    objectArray5[1] = hc_2;
                    objectArray5[0] = l;
                    Object[] objectArray6 = new Object[3];
                    objectArray6[2] = hc_.l(objectArray5);
                    objectArray6[1] = l10;
                    objectArray6[0] = lD.b(objectArray4);
                    blockHitResult = va_.a(objectArray6);
                    try {
                        if (blockHitResult.getType() != HitResult.Type.MISS) break block40;
                        break block41;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                }
                if (blockHitResult.getBlockPos() == this.D.getBlockPos() && blockHitResult.getDirection() == this.D.getDirection()) {
                    pair = pair2;
                }
            }
            ++n10;
        }
    }

    @EventHandler(priority=78)
    public void a(RotationEvent rotationEvent) {
        long l;
        block19: {
            long l10;
            long l11;
            block18: {
                block17: {
                    long l12;
                    block16: {
                        long l13;
                        long l14;
                        block15: {
                            long l15 = l11 = J ^ 0x41C8316EE0EL;
                            l14 = l15 ^ 0x4879A6BE2C5L;
                            l12 = l15 ^ 0xAE4FA25E6CEL;
                            l13 = l15 ^ 0x119F41DC7E63L;
                            l10 = l15 ^ 0x797ACA426DA7L;
                            l = l15 ^ 0x771D552DF7FL;
                            String string = b8.b();
                            if (!this.A.b()) break block15;
                            return;
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l14;
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = this.A.d(new Object[0]);
                        objectArray2[1] = l13;
                        objectArray2[0] = this.A.a((Object[])objectArray).interactMode;
                        if (!rotationEvent.b(objectArray2)) break block16;
                        return;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l12;
                    if (StringDecryptor.a("r", (Object)objectArray, (long)-327925690093494240L, (long)l11) == false) break block17;
                    return;
                }
                if (this.H <= 0) break block18;
                --this.H;
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-419218036396709674L, (long)l11) != false) break block19;
            return;
        }
        boolean bl = this.A.d(new Object[0]);
        if (bl) {
            HitResult hitResult = this.C[0];
            Vec3 vec3 = hitResult.getLocation();
            Object[] objectArray = new Object[2];
            objectArray[1] = vec3;
            objectArray[0] = l;
            rotationEvent.c(objectArray);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=76)
    public void a(gH var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v100 = null;
        Object v101 = null;
        Object v102 = null;
        Object v103 = null;
        Object v104 = null;
        Object[] v105 = new Object[0];
        Object[] v107 = new Object[0];
        Object[] v108 = new Object[0];
        Object[] v109 = new Object[0];
        Object v11 = null;
        Object v12 = null;
        Object[] v13 = new Object[0];
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object[] v19 = new Object[0];
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object[] v22 = new Object[0];
        Object[] v23 = new Object[0];
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v29 = null;
        boolean v3 = false;
        Object[] v31 = new Object[0];
        Object[] v32 = new Object[0];
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object[] v36 = new Object[0];
        Object[] v37 = new Object[0];
        Object[] v38 = new Object[0];
        Object[] v39 = new Object[0];
        Object[] v4 = new Object[0];
        Object[] v40 = new Object[0];
        Object[] v41 = new Object[0];
        Object[] v42 = new Object[0];
        Object[] v43 = new Object[0];
        Object[] v44 = new Object[0];
        Object[] v45 = new Object[0];
        Object v46 = null;
        Object v47 = null;
        Object[] v48 = new Object[0];
        Object v49 = null;
        Object v5 = null;
        Object[] v52 = new Object[0];
        Object[] v53 = new Object[0];
        Object[] v54 = new Object[0];
        Object[] v55 = new Object[0];
        Object[] v56 = new Object[0];
        Object v57 = null;
        Object v58 = null;
        Object v59 = null;
        Object v6 = null;
        Object[] v60 = new Object[0];
        Object[] v61 = new Object[0];
        Object[] v62 = new Object[0];
        Object[] v63 = new Object[0];
        Object[] v64 = new Object[0];
        Object[] v65 = new Object[0];
        Object v66 = null;
        Object v67 = null;
        Object v68 = null;
        boolean v69 = false;
        Object[] v7 = new Object[0];
        Object[] v70 = new Object[0];
        Object v71 = null;
        Object v72 = null;
        Object[] v73 = new Object[0];
        Object v74 = null;
        Object v75 = null;
        Object v76 = null;
        Object[] v78 = new Object[0];
        Object v79 = null;
        Object[] v8 = new Object[0];
        Object v80 = null;
        Object v81 = null;
        Object v82 = null;
        boolean v84 = false;
        Object[] v85 = new Object[0];
        Object v86 = null;
        Object v87 = null;
        Object v88 = null;
        Object v89 = null;
        Object v9 = null;
        boolean v90 = false;
        Object v91 = null;
        Object v92 = null;
        Object v93 = null;
        Object v94 = null;
        Object[] v95 = new Object[0];
        Object[] v96 = new Object[0];
        Object v97 = null;
        Object v98 = null;
        Object v99 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        long var20_11 = 0L;
        long var22_12 = 0L;
        long var24_13 = 0L;
        long var26_14 = 0L;
        long var28_15 = 0L;
        long var2_2 = 0L;
        long var30_16 = 0L;
        long var32_17 = 0L;
        long var34_18 = 0L;
        long var36_19 = 0L;
        long var38_20 = 0L;
        long var40_21 = 0L;
        long var42_22 = 0L;
        long var44_23 = 0L;
        long var46_24 = 0L;
        long var48_25 = 0L;
        long var4_3 = 0L;
        long var50_26 = 0L;
        long var52_27 = 0L;
        Object var54_50 = null;
        Object var55_51 = null;
        Object var56_52 = null;
        Object var57_53 = null;
        Object var58_28 = null;
        Object var59_29 = null;
        Object var59_30 = null;
        Object var60_31 = null;
        Object var60_32 = null;
        Object var61_33 = null;
        Object var61_34 = null;
        Object var62_35 = null;
        Object var62_36 = null;
        Object var62_37 = null;
        Object var63_44 = null;
        Object var63_45 = null;
        Object var64_46 = null;
        Object var65_47 = null;
        Object var66_48 = null;
        Object var67_49 = null;
        Object var68_38 = null;
        Object var69_39 = null;
        long var6_4 = 0L;
        Object var70_40 = null;
        Object var71_41 = null;
        Object var72_42 = null;
        Object var73_43 = null;
        long var8_5 = 0L;
        block154: {
            block168: {
                block167: {
                    block160: {
                        block166: {
                            block159: {
                                block158: {
                                    block157: {
                                        block156: {
                                            block155: {
                                                v0 = var2_2 = mu_.J ^ 96030275183550L;
                                                var4_3 = v0 ^ 139106856297163L;
                                                var6_4 = v0 ^ 5963900297976L;
                                                var8_5 = v0 ^ 63651019185587L;
                                                var10_6 = v0 ^ 16699295207663L;
                                                var12_7 = v0 ^ 125455902630912L;
                                                var14_8 = v0 ^ 13945024009310L;
                                                var16_9 = v0 ^ 96541520801653L;
                                                var18_10 = v0 ^ 55312523790176L;
                                                var20_11 = v0 ^ 62056690425491L;
                                                var22_12 = v0 ^ 105637793088524L;
                                                var24_13 = v0 ^ 31441104482308L;
                                                var26_14 = v0 ^ 8849423592781L;
                                                var28_15 = v0 ^ 125135281747559L;
                                                var30_16 = v0 ^ 83641886849390L;
                                                var32_17 = v0 ^ 58700971529258L;
                                                var34_18 = v0 ^ 81839118988044L;
                                                var36_19 = v0 ^ 18711641741189L;
                                                var38_20 = v0 ^ 59854986388463L;
                                                var40_21 = v0 ^ 65196049528220L;
                                                var42_22 = v0 ^ 17467634983694L;
                                                var44_23 = v0 ^ 113734403934774L;
                                                var46_24 = v0 ^ 19830067636062L;
                                                var48_25 = v0 ^ 81821683653957L;
                                                var50_26 = v0 ^ 8956277876957L;
                                                var52_27 = v0 ^ 77908309622015L;
                                                var58_28 = b8.b();
                                                try {
                                                    if (this.A.c.a().booleanValue()) {
                                                    }
                                                    // pseudo: GOTO lbl_1000
                                                }
                                                catch (MatchException v1) {
                                                    throw v1;
                                                }
                                                catch (MatchException v2) {
                                                    throw v2;
                                                }
                                                if (this.A.a()) {
                                                    v3 = true;
                                                } else lbl_1000:
                                                // 2 sources

                                                {
                                                    v3 = false;
                                                }
                                                v4 = new Object[2];
                                                v4[1] = var20_11;
                                                v4[0] = v3;
                                                try {
                                                    if (lc_.a(v4) != false) return;
                                                }
                                                catch (MatchException v5) {
                                                    throw v5;
                                                }
                                                catch (MatchException v6) {
                                                    throw v6;
                                                }
                                                v7 = new Object[1];
                                                v7[0] = var16_9;
                                                v8 = new Object[3];
                                                v8[2] = this.A.d(new Object[0]);
                                                v8[1] = this.A.a((Object[])v7).type;
                                                v8[0] = var26_14;
                                                if (var1_1.b(v8)) {
                                                    return;
                                                }
                                                try {
                                                    if (this.C == null) {
                                                        return;
                                                    }
                                                }
                                                catch (MatchException v9) {
                                                    throw v9;
                                                }
                                                catch (MatchException v10) {
                                                    throw v10;
                                                }
                                                try {
                                                    if (!this.A.b()) break block154;
                                                }
                                                catch (MatchException v11) {
                                                    throw v11;
                                                }
                                                catch (MatchException v12) {
                                                    throw v12;
                                                }
                                                v13 = new Object[1];
                                                v13[0] = var46_24;
                                                this.A.a(v13);
                                                try {
                                                    if (this.D == null) break block155;
                                                }
                                                catch (MatchException v14) {
                                                    throw v14;
                                                }
                                                catch (MatchException v15) {
                                                    throw v15;
                                                }
                                                v16 = this;
                                                if (v16.E != null) break block156;
                                            }
                                            try {
                                                v19 = new Object[1];
                                                v19[0] = var8_5;
                                                if (this.A.e(v19) != false) return;
                                            }
                                            catch (MatchException v20) {
                                                throw v20;
                                            }
                                            catch (MatchException v21) {
                                                throw v21;
                                            }
                                            v22 = new Object[1];
                                            v22[0] = var40_21;
                                            this.A.c(v22);
                                            return;
                                        }
                                        v23 = new Object[2];
                                        v23[1] = var4_3;
                                        v23[0] = uy_.a;
                                        var59_29 = tr_.i(v23);
                                        try {
                                            if (var59_29 == -1) break block157;
                                        }
                                        catch (MatchException v24) {
                                            throw v24;
                                        }
                                        catch (MatchException v25) {
                                            throw v25;
                                        }
                                        v26 = mu_.l.player.getInventory().getSelectedSlot();
                                        if (v26 == var59_29) break block158;
                                    }
                                    v29 = this;
                                    v31 = new Object[1];
                                    v31[0] = var8_5;
                                    if (!v29.A.e(v31)) {
                                        v32 = new Object[1];
                                        v32[0] = var40_21;
                                        this.A.c(v32);
                                    }
                                    this.C = null;
                                    this.D = null;
                                    this.G.a(new Object[0]);
                                    return;
                                }
                                try {
                                    if (kd_.x.O != null) break block159;
                                }
                                catch (MatchException v33) {
                                    throw v33;
                                }
                                catch (MatchException v34) {
                                    throw v34;
                                }
                                v35 = new hc_(mu_.l.player);
                                break block166;
                            }
                            v35 = kd_.x.O;
                        }
                        var60_31 = v35;
                        v36 = new Object[1];
                        v36[0] = var42_22;
                        v37 = new Object[4];
                        v37[3] = true;
                        v37[2] = var60_31;
                        v37[1] = var32_17;
                        v37[0] = lD.b(v36);
                        var61_33 = va_.b(v37);
                        v38 = new Object[3];
                        v38[2] = var14_8;
                        v38[1] = var61_33;
                        v38[0] = this.D;
                        var62_35 = jX.a(v38);
                        v39 = new Object[2];
                        v39[1] = var34_18;
                        v39[0] = this.D;
                        v40 = new Object[2];
                        v40[1] = var34_18;
                        v40[0] = var61_33;
                        v41 = new Object[2];
                        v41[1] = var34_18;
                        v41[0] = mu_.l.hitResult;
                        v42 = new Object[1];
                        v43 = new Object[1];
                        v43[0] = var42_22;
                        v42[0] = lD.b(v43);
                        var68_38 = String.format("%.2f", v42);
                        var69_39 = String.format("%.1f/%.1f", new Object[]{Float.valueOf(var60_31.a(new Object[0])), Float.valueOf(var60_31.b(new Object[0]))});
                        var70_40 = StringDecryptor.a("r", (Object)v41, (long)-5369474967957695672L, (long)var2_2);
                        var71_41 = StringDecryptor.a("r", (Object)v40, (long)-5369474967957695672L, (long)var2_2);
                        var72_42 = StringDecryptor.a("r", (Object)v39, (long)-5369474967957695672L, (long)var2_2);
                        var73_43 = var62_35;
                        v44 = new Object[2];
                        v44[1] = "place gate: same=" + var73_43 + " | want=" + (String)var72_42 + " | ourRaycast(COLLIDER)=" + (String)var71_41 + " | vanillaTarget(mc.hitResult)=" + (String)var70_40 + " | rot=" + var69_39 + " | reach=" + var68_38;
                        v44[0] = var22_12;
                        StringDecryptor.a("r", (Object)v44, (long)-5236465665527985774L, (long)var2_2);
                        if (!var62_35) break block167;
                        v45 = new Object[2];
                        v45[1] = this.A.j.d(new Object[0]) * 50.0;
                        v45[0] = var12_7;
                        var63_44 = this.G.a(v45);
                        try {
                            if (!var63_44) break block160;
                        }
                        catch (MatchException v46) {
                            throw v46;
                        }
                        catch (MatchException v47) {
                            throw v47;
                        }
                        v48 = new Object[2];
                        v48[1] = var6_4;
                        v48[0] = this.D;
                        v49 = this.A.c(v48);
                        if (!v49) break block160;
                        ((KeyBindingAccessor)mu_.l.options.keyUse).setClickCount(1);
                        v52 = new Object[1];
                        v52[0] = var10_6;
                        this.A.b(v52);
                        this.G.a(new Object[0]);
                        this.A.j.e(new Object[0]);
                        v53 = new Object[2];
                        v53[1] = this.D;
                        v53[0] = var28_15;
                        this.z.a(v53);
                        v54 = new Object[2];
                        v54[1] = var34_18;
                        v54[0] = mu_.l.hitResult;
                        v55 = new Object[2];
                        v55[1] = "  PRESSED keyUse (vanilla will place vs mc.hitResult=" + (String)StringDecryptor.a("r", (Object)v54, (long)-5369474967957695672L, (long)var2_2) + ")";
                        v55[0] = var22_12;
                        StringDecryptor.a("r", (Object)v55, (long)-5236465665527985774L, (long)var2_2);
                        break block168;
                    }
                    v56 = new Object[2];
                    v56[1] = "  same but gated: timer=" + var63_44 + " (sneakReady evaluated only if timer)";
                    v56[0] = var22_12;
                    StringDecryptor.a("r", (Object)v56, (long)-5236465665527985774L, (long)var2_2);
                    break block168;
                }
                try {
                    v57 = this;
                }
                catch (MatchException v58) {
                    throw v58;
                }
                catch (MatchException v59) {
                    throw v59;
                }
                v60 = new Object[1];
                v60[0] = var8_5;
                if (!v57.A.e(v60)) {
                    v61 = new Object[1];
                    v61[0] = var40_21;
                    this.A.c(v61);
                }
                this.G.a(new Object[0]);
            }
            this.C = null;
            this.D = null;
            return;
        }
        v62 = new Object[2];
        v62[1] = true;
        v62[0] = var38_20;
        var59_30 = vd_.a.a(v62);
        for (var60_32 = 0; var60_32 < this.C.length; ++var60_32) {
            block165: {
                block169: {
                    block172: {
                        block173: {
                            block164: {
                                block170: {
                                    block171: {
                                        block163: {
                                            block162: {
                                                block161: {
                                                    var61_34 = this.C[var60_32];
                                                    if (var61_34.getType() != HitResult.Type.BLOCK) break block169;
                                                    v63 = new Object[1];
                                                    v63[0] = var18_10;
                                                    v64 = new Object[3];
                                                    v64[2] = this.A.a(v63);
                                                    v64[1] = uy_.a;
                                                    v64[0] = var52_27;
                                                    var62_36 = tr_.h(v64);
                                                    if (var62_36 == -1) {
                                                        this.C = null;
                                                        break;
                                                    }
                                                    var63_45 = (BlockHitResult)var61_34;
                                                    var64_46 = var63_45.getBlockPos();
                                                    var65_47 = mu_.l.level.getBlockState(var64_46).isAir();
                                                    if (!var65_47) {
                                                        var64_46.relative(var63_45.getDirection());
                                                    }
                                                    v65 = new Object[1];
                                                    v65[0] = var18_10;
                                                    v66 = this.A.a(v65);
                                                    try {
                                                        if (this.A.v.a().booleanValue()) {
                                                        }
                                                        // pseudo: GOTO lbl_1000
                                                    }
                                                    catch (MatchException v67) {
                                                        throw v67;
                                                    }
                                                    catch (MatchException v68) {
                                                        throw v68;
                                                    }
                                                    if (this.A.v.e(new Object[0])) {
                                                        v69 = true;
                                                    } else lbl_1000:
                                                    // 2 sources

                                                    {
                                                        v69 = false;
                                                    }
                                                    v70 = new Object[4];
                                                    v70[3] = v69;
                                                    v70[2] = var62_36;
                                                    v70[1] = var24_13;
                                                    v70[0] = v66;
                                                    try {
                                                        if (this.B.b(v70)) break block161;
                                                    }
                                                    catch (MatchException v71) {
                                                        throw v71;
                                                    }
                                                    catch (MatchException v72) {
                                                        throw v72;
                                                    }
                                                    this.C = null;
                                                    break;
                                                }
                                                var66_48 = var59_30.containsKey(var64_46) != false && var64_46.equals(((ClientPlayerInteractionManagerAccessor)mu_.l.gameMode).getDestroyBlockPos()) == false;
                                                var67_49 = new AABB(var64_46);
                                                // pseudo: if (!mu_.l.level.getEntitiesOfClass(EndCrystal.class, var67_49, (Predicate<EndCrystal>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onInteract$0(net.minecraft.world.entity.boss.enderdragon.EndCrystal ), (Lnet/minecraft/world/entity/boss/enderdragon/EndCrystal;)Z)()).isEmpty()) {
                                                    var66_48 = true;
                                                }
                                                if (var60_32 > 0) {
                                                    try {
                                                        v73 = new Object[2];
                                                        v73[1] = var61_34.getLocation();
                                                        v73[0] = var50_26;
                                                        v74 = this.A.b(v73);
                                                    }
                                                    catch (MatchException v75) {
                                                        throw v75;
                                                    }
                                                    catch (MatchException v76) {
                                                        throw v76;
                                                    }
                                                    if (v74) break block162;
                                                    v78 = new Object[1];
                                                    v78[0] = var36_19;
                                                    this.B.a(v78);
                                                    this.C = null;
                                                    return;
                                                }
                                            }
                                            if (!mu_.l.level.getBlockState(var63_45.getBlockPos()).isAir()) break block170;
                                            try {
                                                v79 = var63_45;
                                                v80 = var62_36;
                                            }
                                            catch (MatchException v81) {
                                                throw v81;
                                            }
                                            catch (MatchException v82) {
                                                throw v82;
                                            }
                                            if (v80 != -2) break block163;
                                            v84 = true;
                                            break block171;
                                        }
                                        v84 = false;
                                    }
                                    v85 = new Object[3];
                                    v85[2] = var44_23;
                                    v85[1] = v84;
                                    v85[0] = v79;
                                    md_.a(v85);
                                    uE.a.put(var64_46, System.currentTimeMillis());
                                    break block172;
                                }
                                try {
                                    v86 = var1_1;
                                    v87 = this;
                                    v88 = d2.Packet;
                                    v89 = this.A.w.a();
                                    v90 = false;
                                    v91 = var63_45;
                                    if (var62_36 != -2) break block164;
                                }
                                catch (MatchException v92) {
                                    throw v92;
                                }
                                catch (MatchException v93) {
                                    throw v93;
                                }
                                v94 = InteractionHand.OFF_HAND;
                                break block173;
                            }
                            v94 = InteractionHand.MAIN_HAND;
                        }
                        var54_50 = v94;
                        var55_51 = v91;
                        var56_52 = v90;
                        var57_53 = v89;
                        v95 = new Object[7];
                        v95[6] = var54_50;
                        v95[5] = var55_51;
                        v95[4] = var56_52;
                        v95[3] = var57_53;
                        v95[2] = var30_16;
                        v95[1] = v88;
                        v95[0] = v87;
                        v86.e(v95);
                    }
                    v96 = new Object[2];
                    v96[1] = var63_45;
                    v96[0] = var28_15;
                    this.z.a(v96);
                    try {
                        this.H = this.A.b(new Object[0]);
                        if (!var66_48) continue;
                    }
                    catch (MatchException v97) {
                        throw v97;
                    }
                    catch (MatchException v98) {
                        throw v98;
                    }
                    uE.a.remove(var64_46);
                    continue;
                }
                try {
                    v99 = var61_34;
                }
                catch (MatchException v100) {
                    throw v100;
                }
                catch (MatchException v101) {
                    throw v101;
                }
                if (v99.getType() != HitResult.Type.ENTITY) continue;
                var62_37 = ((EntityHitResult)var61_34).getEntity();
                if (var60_32 > 0) {
                    try {
                        v102 = this;
                    }
                    catch (MatchException v103) {
                        throw v103;
                    }
                    catch (MatchException v104) {
                        throw v104;
                    }
                    v105 = new Object[2];
                    v105[1] = var61_34.getLocation();
                    v105[0] = var50_26;
                    if (v102.A.b(v105)) break block165;
                    v107 = new Object[1];
                    v107[0] = var36_19;
                    this.B.a(v107);
                    this.C = null;
                    return;
                }
            }
            mu_.l.player.connection.send(new ServerboundAttackPacket(var62_37.getId()));
            mu_.l.player.swing(InteractionHand.MAIN_HAND);
            v108 = new Object[2];
            v108[1] = var62_37.position();
            v108[0] = var48_25;
            s7.b(v108);
        v109 = new Object[1];
        v109[0] = var36_19;
        this.B.a(v109);
        this.C = null;

    }
    private static /* synthetic */ boolean lambda$onInteract$0(EndCrystal endCrystal) {
        return true;
    }

    static {
        J = 64457316045275L;
        M = new HashMap(13);
        x = new mu_();
        y = false;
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

