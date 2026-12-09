/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package dev.boze.client;

import dev.boze.client.ChatUtility;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.gT;
import dev.boze.client.gr_;
import dev.boze.client.mixin.VehicleMoveC2SPacketAccessor;
import dev.boze.client.ny_;
import dev.boze.client.pl_;
import dev.boze.client.r1;
import dev.boze.client.rt_;
import dev.boze.client.s_;
import dev.boze.client.us_;
import dev.boze.client.uv_;
import dev.boze.client.uw_;
import dev.boze.client.we_;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundMoveVehiclePacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundMoveVehiclePacket;
import net.minecraft.network.protocol.game.ServerboundPaddleBoatPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.equine.Horse;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class pm_
extends pl_ {
    private static final double b;
    private Entity c;
    private boolean d;
    private int e;
    private int f;
    private int g;
    private int h;
    private Vec3 i;
    private Vec3 j;
    private int k;
    private final Timer m;
    private uw_ n;
    private Vec3 o;
    private Vec3 p;
    private Vec3 q;
    private Vec3 r;
    private static final long s;
    private static final Map v;
    private static final long w;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public pm_(ny_ ny_2, long l) {
        block6: {
            boolean bl;
            block7: {
                block5: {
                    l = s ^ l;
                    CallSite callSite = StringDecryptor.a("r", (long)8325478374551407580L, (long)l);
                    super(ny_2);
                    this.c = null;
                    CallSite callSite2 = callSite;
                    this.d = false;
                    this.e = 0;
                    this.f = -1;
                    this.g = 0;
                    this.h = 0;
                    this.i = null;
                    this.j = null;
                    this.k = 0;
                    this.m = new Timer();
                    this.n = null;
                    this.o = null;
                    this.p = null;
                    this.q = null;
                    this.r = null;
                    if (callSite2 == false) break block6;
                    try {
                        if (StringDecryptor.a("r", (long)8220021755899455899L, (long)l) == false) break block5;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    bl = false;
                    break block7;
                }
                bl = true;
            }
            StringDecryptor.a("r", (boolean)bl, (long)8272232379864019021L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        long l = (Long)objectArray[1];
        l = s ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)4297757696074370320L, (long)l);
        boolean bl = entity instanceof AbstractBoat;
        if (callSite == false) return bl;
        try {
            if (bl) return true;
        }
        catch (RuntimeException runtimeException) {
            throw runtimeException;
        }
        catch (RuntimeException runtimeException) {
            throw runtimeException;
        }
        boolean bl2 = entity instanceof Pig;
        if (bl2) return true;
        boolean bl3 = entity instanceof Horse;
        if (bl3) return true;
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void h(Object[] objectArray) {
        block29: {
            long l = (Long)objectArray[0];
            long l10 = (l = s ^ l) ^ 0x3251B1D6FE73L;
            Entity entity = pm_.l.player.getVehicle();
            CallSite callSite = StringDecryptor.a("r", (long)8084826221908412517L, (long)l);
            pm_ pm_2 = this;
            if (callSite == false) {
                block26: {
                    block27: {
                        block28: {
                            try {
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = l10;
                                objectArray2[0] = entity;
                                if (StringDecryptor.a("\u00fd", (Object)pm_2, (Object)objectArray2, (long)8073128163944101652L, (long)l) != false) break block26;
                            }
                            catch (RuntimeException runtimeException) {
                                throw runtimeException;
                            }
                            catch (RuntimeException runtimeException) {
                                throw runtimeException;
                            }
                            if (l <= 0L) break block27;
                            pm_ pm_3 = this;
                            if (pm_3.c == null) break block28;
                            this.c.setNoGravity(false);
                        }
                        this.c = null;
                    }
                    return;
                }
                pm_2 = this;
            }
            Entity entity2 = pm_2.c;
            Object object = callSite;
            if (l > 0L) {
                if (object == false) {
                    try {
                        if (entity2 == entity) break block29;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    entity2 = this.c;
                }
                object = callSite;
            }
            if (l > 0L) {
                if (object == false) {
                    block30: {
                        try {
                            if (entity2 == null) break block30;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        this.c.setNoGravity(false);
                    }
                    entity2 = entity;
                }
                object = true;
            }
            entity2.setNoGravity((boolean)object);
            this.c = entity;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x46CB17C2DF19L;
        long l12 = l10 ^ 0x1D105E76D2C6L;
        long l13 = l10 ^ 0x7EA7FE667170L;
        CallSite callSite = StringDecryptor.a("r", (long)1628965822396837581L, (long)l);
        if (callSite == false) {
            block6: {
                try {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l11;
                    if (!r1.a(objectArray2)) break block6;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l12;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)1532760581192887453L, (long)l);
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l13;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)1582073414533513079L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void i(Object[] var1_1) {
        Object[] v0 = new Object[0];
        Object v1 = null;
        Object v10 = null;
        boolean v11 = false;
        Object v2 = null;
        Object v3 = null;
        Object v6 = null;
        Object v8 = null;
        Object v9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_4 = null;
        Object var7_5 = null;
        block28: {
            block29: {
                block24: {
                    block26: {
                        block27: {
                            block25: {
                                block23: {
                                    block22: {
                                        var2_2 = (Long)var1_1[0];
                                        var4_3 = (var2_2 = pm_.s ^ var2_2) ^ 8973519952391L;
                                        this.k = 0;
                                        var6_4 = StringDecryptor.a("r", (long)-3310195783656266565L, (long)var2_2);
                                        this.n = null;
                                        this.o = null;
                                        this.p = null;
                                        if (var6_4 == false) break block25;
                                        try {
                                            v0 = new Object[1];
                                            v0[0] = var4_3;
                                            if (!r1.a(v0)) break block22;
                                        }
                                        catch (RuntimeException v1) {
                                            throw v1;
                                        }
                                        catch (RuntimeException v2) {
                                            throw v2;
                                        }
                                        v3 = this;
                                        if (var2_2 <= 0L) break block23;
                                        if (!v3.a.R.a().booleanValue()) break block22;
                                        v6 = this;
                                        if (!v6.a.Q.a().booleanValue()) break block22;
                                        this.q = pm_.l.player.position();
                                        var7_5 = pm_.l.player.getViewVector(1.0f);
                                        this.r = new Vec3(var7_5.x, 0.0, var7_5.z).normalize();
                                        v8 = var6_4;
                                        if (var2_2 < 0L) break block26;
                                        if (v8 != false) break block27;
                                    }
                                    v3 = this;
                                }
                                v3.q = null;
                            }
                            this.r = null;
                        }
                        v8 = StringDecryptor.a("r", (long)-3306740064657733228L, (long)var2_2);
                    }
                    if (var2_2 < 0L) { /* pseudo: GOTO lbl57 */ }
                    if (v8 == false) break block28;
                    try {
                        v8 = var6_4;
lbl57:
                        // 2 sources

                        if (v8 == false) break block24;
                    }
                    catch (RuntimeException v9) {
                        throw v9;
                    }
                    catch (RuntimeException v10) {
                        throw v10;
                    }
                    v11 = false;
                    break block29;
                }
                v11 = true;
            }
            StringDecryptor.a("r", (boolean)v11, (long)-3186258805887563275L, (long)var2_2);
        }
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        CallSite callSite = StringDecryptor.a("r", (long)-751715153465061945L, (long)l);
        if (l > 0L) {
            pm_ pm_2 = this;
            if (callSite == false) {
                block7: {
                    try {
                        if (pm_2.c == null) break block7;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    this.c.setNoGravity(false);
                }
                pm_2 = this;
            }
            pm_2.c = null;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void j(Object[] var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v11 = null;
        Object[] v12 = new Object[0];
        Object v13 = null;
        Object v14 = null;
        Object[] v16 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_7 = null;
        Object var12_8 = null;
        Object var14_9 = null;
        Object var2_2 = null;
        long var3_3 = 0L;
        long var5_4 = 0L;
        long var7_5 = 0L;
        Object var9_6 = null;
        block37: {
            block36: {
                block33: {
                    block34: {
                        var2_2 = (Vec3)var1_1[0];
                        var3_3 = (Long)var1_1[1];
                        v0 = var3_3 = pm_.s ^ var3_3;
                        var5_4 = v0 ^ 123133911335941L;
                        var7_5 = v0 ^ 86891484479408L;
                        var9_6 = StringDecryptor.a("r", (long)5586459145738810833L, (long)var3_3);
                        v1 = new Object[1];
                        v1[0] = var5_4;
                        if (r1.a(v1) == false) return;
                        try {
                            v2 = this;
                            v3 = var9_6;
                            if (var3_3 < 0L) break block33;
                            if (v3 != false) break block34;
                        }
                        catch (RuntimeException v4) {
                            throw v4;
                        }
                        catch (RuntimeException v5) {
                            throw v5;
                        }
                        if (v2.c == null) return;
                        v2 = this;
                    }
                    v3 = var9_6;
                }
                if (v3 == false) {
                    try {
                        if (v2.d) {
                            return;
                        }
                    }
                    catch (RuntimeException v7) {
                        throw v7;
                    }
                    catch (RuntimeException v8) {
                        throw v8;
                    }
                    this.c.setYRot(Mth.wrapDegrees(pm_.l.player.getYRot()));
                    v2 = this;
                }
                v2.c.setDeltaMovement(Vec3.ZERO);
                var10_7 = var2_2.x() - this.c.getX();
                var12_8 = var2_2.y() - this.c.getY();
                var14_9 = var2_2.z() - this.c.getZ();
                v9 = this.h;
                if (var3_3 > 0L && var9_6 == false) {
                    block35: {
                        try {
                            if (v9 <= (int)pm_.w) break block35;
                        }
                        catch (RuntimeException v10) {
                            throw v10;
                        }
                        catch (RuntimeException v11) {
                            throw v11;
                        }
                        this.c.absSnapTo(this.c.getX(), this.c.getY() - 0.04, this.c.getZ());
                        v12 = new Object[1];
                        v12[0] = var7_5;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)v12, (long)5591386275586295163L, (long)var3_3);
                    }
                    if (var3_3 > 0L) {
                        this.c.absSnapTo(var2_2.x(), var2_2.y(), var2_2.z());
                    }
                    v9 = (cfr_temp_0 = var10_7 - 0.0) == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                }
                if (var3_3 < 0L) { /* pseudo: GOTO lbl70 */ }
                if (v9 != 0) break block37;
                try {
                    cfr_temp_1 = var12_8 - 0.0;
                    v9 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
lbl70:
                    // 2 sources

                    if (var9_6 != false) break block36;
                }
                catch (RuntimeException v13) {
                    throw v13;
                }
                catch (RuntimeException v14) {
                    throw v14;
                }
                if (v9 != 0) break block37;
                cfr_temp_2 = var14_9 - 0.0;
                v9 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
            }
            if (v9 == 0) return;
        }
        v16 = new Object[1];
        v16[0] = var7_5;
        StringDecryptor.a("\u00fd", (Object)this, (Object)v16, (long)5591386275586295163L, (long)var3_3);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void k(Object[] objectArray) {
        Entity entity;
        long l;
        long l10;
        block6: {
            l10 = (Long)objectArray[0];
            long l11 = l10 = s ^ l10;
            long l12 = l11 ^ 0x10BFFFC7CFDBL;
            l = l11 ^ 0x79CA24D1C48L;
            CallSite callSite = StringDecryptor.a("r", (long)457513093383208463L, (long)l10);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l12;
            if (!r1.a(objectArray2)) return;
            try {
                entity = this.c;
                if (callSite != false) break block6;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            if (entity == null) {
                return;
            }
            entity = this.c;
        }
        CallSite callSite = StringDecryptor.a("r", (Object)entity, (long)l, (double)0.0, (long)361952319223371985L, (long)l10);
        pm_.l.player.connection.send((Packet<?>)((Object)callSite));
        pm_.l.player.connection.send((Packet<?>)((Object)StringDecryptor.a("r", (Object)this.c, (long)l, (double)1000.0, (long)361952319223371985L, (long)l10)));
        this.d = true;
        this.e = 0;
    }

    private static ServerboundMoveVehiclePacket a(@NotNull Entity entity, long l, double d) {
        l = s ^ l;
        CallSite callSite = StringDecryptor.a("r", (Object)entity, (long)-5869786404489965147L, (long)l);
        VehicleMoveC2SPacketAccessor vehicleMoveC2SPacketAccessor = (VehicleMoveC2SPacketAccessor)((Object)callSite);
        vehicleMoveC2SPacketAccessor.setPosition(((Vec3)((Object)StringDecryptor.a("\u00fd", (Object)callSite, (long)-5858370188880175539L, (long)l))).add(0.0, d, 0.0));
        return callSite;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean e(Object[] objectArray) {
        Object object;
        block27: {
            pm_ pm_2;
            CallSite callSite;
            long l;
            long l10;
            block26: {
                l10 = (Long)objectArray[0];
                l = (l10 = s ^ l10) ^ 0x2D39EB4AE970L;
                callSite = StringDecryptor.a("r", (long)7095577000500237516L, (long)l10);
                pm_ pm_3 = this;
                if (callSite != false) {
                    try {
                        if (pm_3.c == null) return false;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    pm_3 = this;
                }
                Vec3 vec3 = pm_3.i;
                if (l10 >= 0L && callSite != false) {
                    try {
                        if (vec3 == null) return false;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    pm_2 = this;
                    if (l10 <= 0L) break block26;
                    vec3 = pm_2.j;
                }
                if (vec3 == null) {
                    return false;
                }
                pm_2 = this;
            }
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = 1.5;
            objectArray2[2] = l;
            objectArray2[1] = this.i;
            objectArray2[0] = pm_2.c;
            object = StringDecryptor.a("r", (Object)objectArray2, (long)7017877344941803495L, (long)l10);
            CallSite callSite2 = callSite;
            if (l10 >= 0L) {
                if (callSite2 != false) {
                    try {
                        if (object == false) break block27;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    double d = this.i.y - this.j.y - -0.03125;
                    object = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                }
                callSite2 = callSite;
            }
            if (callSite2 == false) return (boolean)object;
            if (object > 0) {
                object = true;
                return (boolean)object;
            }
        }
        object = false;
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Unable to fully structure code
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
    public void f(Object[] objectArray) {
        block18: {
            pm_ pm_2;
            long l;
            long l10;
            block17: {
                Object object;
                int n;
                block15: {
                    block16: {
                        l10 = (Long)objectArray[0];
                        gr_ gr_2 = (gr_)objectArray[1];
                        l = l10 ^ 0x5F752242C893L;
                        ++this.g;
                        CallSite callSite = StringDecryptor.a("r", (long)8837195569449157362L, (long)l10);
                        n = this.g % this.a.O.a(new Object[0]);
                        if (callSite == false) {
                            block14: {
                                try {
                                    if (n != 0) break block14;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw runtimeException;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw runtimeException;
                                }
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)8843812116025766488L, (long)l10);
                            }
                            n = this.d ? 1 : 0;
                        }
                        object = callSite;
                        if (l10 <= 0L) break block15;
                        if (object != false) break block16;
                        if (n == 0) {
                            return;
                        }
                        ++this.e;
                        pm_2 = this;
                        if (callSite != false) break block17;
                        n = pm_2.e;
                    }
                    object = this.a.O.a(new Object[0]);
                }
                if (n <= object) break block18;
                pm_2 = this;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l;
            StringDecryptor.a("\u00fd", (Object)pm_2, (Object)objectArray3, (long)8843812116025766488L, (long)l10);
        }
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        fV fV2 = (fV)objectArray[1];
    }

    @Override
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void l(Object[] objectArray) {
        block18: {
            CallSite callSite;
            long l;
            long l10;
            long l11;
            ClientboundMoveVehiclePacket clientboundMoveVehiclePacket;
            block19: {
                block17: {
                    clientboundMoveVehiclePacket = (ClientboundMoveVehiclePacket)objectArray[0];
                    l11 = (Long)objectArray[1];
                    long l12 = l11 = s ^ l11;
                    long l13 = l12 ^ 0x3720C3C3F6D4L;
                    long l14 = l12 ^ 0x6CFB8A77FB0BL;
                    l10 = l12 ^ 0x4DF96AE2B5D4L;
                    l = l12 ^ 0x20039E492547L;
                    this.d = false;
                    this.e = 0;
                    callSite = StringDecryptor.a("r", (long)4563921185677903616L, (long)l11);
                    this.g = 0;
                    pm_ pm_2 = this;
                    if (callSite == false) {
                        try {
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l14;
                            StringDecryptor.a("\u00fd", (Object)pm_2, (Object)objectArray2, (long)4361740961353041232L, (long)l11);
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l13;
                            if (!r1.a(objectArray3)) break block17;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        pm_2 = this;
                    }
                    if (pm_2.c != null) break block19;
                }
                return;
            }
            CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)clientboundMoveVehiclePacket, (long)4518252197759404989L, (long)l11);
            Entity entity = this.c;
            double d = ((Vec3)((Object)callSite2)).x;
            double d9 = ((Vec3)((Object)callSite2)).y;
            double d10 = ((Vec3)((Object)callSite2)).z;
            if (l11 > 0L) {
                entity.absSnapTo(d, d9, d10);
                pm_.l.player.connection.send((Packet<?>)((Object)StringDecryptor.a("r", (Object)this.c, (long)l, (double)0.0, (long)4326497064460755422L, (long)l11)));
                this.j = this.i;
                this.i = this.c.position();
                entity = this.c;
                pm_ pm_3 = this;
                if (callSite == false) {
                    try {
                        Object[] objectArray4 = new Object[4];
                        objectArray4[3] = 1.5;
                        objectArray4[2] = l10;
                        objectArray4[1] = pm_3.i;
                        objectArray4[0] = entity;
                        if (StringDecryptor.a("r", (Object)objectArray4, (long)4449805487586466627L, (long)l11) == false) break block18;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    this.f *= -1;
                    entity = this.c;
                    pm_3 = this;
                }
                d = pm_3.c.getX();
                d9 = this.c.getY() + (double)this.f * 0.04;
                d10 = this.c.getZ();
            }
            entity.absSnapTo(d, d9, d10);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    @Override
    public void g(Object[] objectArray) {
        gT gT2 = (gT)objectArray[0];
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    // removed duplicate method

    /*
     * Loose catch block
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
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ boolean lambda$pathFind$0(Entity entity) {
        boolean bl;
        boolean bl2;
        block7: {
            long l = s ^ 0x2926AD33088EL;
            bl2 = rt_.j();
            try {
                bl = entity instanceof AbstractBoat;
                if (!bl2) break block7;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw new RuntimeException(runtimeException);
                }
                catch (RuntimeException runtimeException2) {
                    throw new RuntimeException(runtimeException2);
                }
            }
            {
                if (bl) return false;
            }
            bl = entity instanceof EndCrystal;
        }
        try {
            if (!bl2) return bl;
            if (bl) return false;
            return true;
        }
        catch (RuntimeException runtimeException) {
            throw new RuntimeException(runtimeException);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        s = 53075710358638L;
        v = new HashMap(13);
        long l = s ^ 0x3DD00AE98AC0L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 2610399860150021928L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                w = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                b = Math.sqrt(2.0);
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String a(byte[] byArray) {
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

