/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.gg_;
import dev.boze.client.ny_;
import dev.boze.client.pl_;
import dev.boze.client.s_;
import dev.boze.client.uL;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundMoveVehiclePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundMoveVehiclePacket;
import net.minecraft.network.protocol.game.ServerboundPlayerInputPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.PositionMoveRotation;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class pn_
extends pl_ {
    private int b;
    private int c;
    private boolean d;
    private final AtomicBoolean e = new AtomicBoolean(false);
    private static final long f = 83675654527742L;
    private static final Map i = new HashMap(13);

    public pn_(ny_ ny_2) {
        super(ny_2);
    }

    @Override
    public void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.b = 0;
    }

    @Override
    public void b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void e(Object[] var1_1) {
        Object v0 = null;
        Object[] v1 = new Object[0];
        Object v2 = null;
        Object[] v3 = new Object[0];
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object var10_7 = null;
        long var2_3 = 0L;
        Object var4_2 = null;
        long var5_4 = 0L;
        long var7_5 = 0L;
        Object var9_6 = null;
        block16: {
            block15: {
                var4_2 = (gg_)var1_1[0];
                var2_3 = (Long)var1_1[1];
                v0 = var2_3;
                var5_4 = v0 ^ 4166295687516L;
                var7_5 = v0 ^ 82746369467385L;
                var9_6 = StringDecryptor.a("r", (long)7802810319495582751L, (long)var2_3);
                v1 = new Object[1];
                v1[0] = var7_5;
                v2 /* !! */  = StringDecryptor.a("\u00fd", (Object)this, (Object)v1, (long)7835556868834637321L, (long)var2_3);
                if (var9_6 == false) {
                    if (v2 /* !! */  == false) {
                        return;
                    }
                    v2 /* !! */  = (CallSite)(pn_.l.player.getVehicle() instanceof AbstractBoat);
                }
                if (var2_3 > 0L && var9_6 == false) {
                    if (v2 /* !! */  == false) {
                        return;
                    }
                    v2 /* !! */  = (CallSite)(pn_.l.player.tickCount % 0);
                }
                if (v2 /* !! */  == false) {
                    this.c = 0;
                }
                var10_7 = (AbstractBoat)pn_.l.player.getVehicle();
                v3 = new Object[2];
                v3[1] = var5_4;
                v3[0] = var10_7;
                StringDecryptor.a("\u00fd", (Object)this, (Object)v3, (long)7973681253459736660L, (long)var2_3);
                v4 /* !! */  = var9_6;
                if (var2_3 < 0L) { /* pseudo: GOTO lbl34 */ }
                if (v4 /* !! */  != false) break block16;
                try {
                    v4 /* !! */  = (CallSite)this.a.F.a();
lbl34:
                    // 2 sources

                    if (v4 /* !! */  != false) break block15;
                }
                catch (MatchException v5) {
                    throw v5;
                }
                catch (MatchException v6) {
                    throw v6;
                }
                StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)7978920404785943545L, (long)var2_3);
            }
            var4_2.a(new Object[0]);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        long l;
        long l10;
        block8: {
            l10 = (Long)objectArray[0];
            l = (l10 = f ^ l10) ^ 0x5FC32C3B8FB4L;
            CallSite callSite = StringDecryptor.a("r", (long)1535201903642029336L, (long)l10);
            if (callSite != false) return false;
            try {
                if (pn_.l.player == null) break block8;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (pn_.l.level != null) return true;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        StringDecryptor.a("\u00fd", (Object)this.a, (Object)objectArray2, (long)1681276565914237980L, (long)l10);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void h(Object[] objectArray) {
        CallSite callSite;
        AbstractBoat abstractBoat;
        block37: {
            pn_ pn_2;
            CallSite callSite2;
            long l;
            block38: {
                int n;
                block39: {
                    CallSite callSite3;
                    block35: {
                        block36: {
                            abstractBoat = (AbstractBoat)objectArray[0];
                            l = (Long)objectArray[1];
                            long l10 = (l = f ^ l) ^ 0x23C4000D8397L;
                            CallSite callSite4 = StringDecryptor.a("r", (long)7488194755397967805L, (long)l);
                            abstractBoat.setNoGravity(true);
                            callSite2 = callSite4;
                            abstractBoat.setYRot(pn_.l.player.getYRot());
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l10;
                            callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)7443691761686976039L, (long)l);
                            n = this.a.F.a().booleanValue();
                            if (callSite2 == false) {
                                try {
                                    if (n != 0) return;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                n = this.a.H.a().booleanValue();
                            }
                            if (callSite2 == false) {
                                block34: {
                                    try {
                                        if (n != 0) break block34;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    n = pn_.l.player.tickCount % 2;
                                    callSite3 = callSite2;
                                    if (l < 0L) break block35;
                                    if (callSite3 != false) break block36;
                                    if (n == 0) return;
                                }
                                n = this.e.get();
                            }
                        }
                        if (l <= 0L) break block39;
                        callSite3 = callSite2;
                    }
                    if (callSite3 == false) {
                        try {
                            if (n == 0) break block37;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        pn_2 = this;
                        if (l < 0L || callSite2 != false) break block38;
                        n = pn_2.a.I.a().booleanValue() ? 1 : 0;
                    }
                }
                if (n == 0) break block37;
                abstractBoat.setDeltaMovement(0.0, 0.0, 0.0);
                pn_2 = this;
            }
            pn_2.e.set(false);
            if (l <= 0L) return;
            if (callSite2 == false) return;
        }
        abstractBoat.setDeltaMovement((Vec3)((Object)callSite));
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private void i(Object[] objectArray) {
        ++this.b;
        pn_.l.player.connection.send(new ServerboundAcceptTeleportationPacket(this.b));
    }

    @Override
    public void c(Object[] objectArray) {
        block9: {
            Object object;
            long l;
            long l10;
            fV fV2;
            long l11;
            block7: {
                block8: {
                    l11 = (Long)objectArray[0];
                    fV2 = (fV)objectArray[1];
                    long l12 = l11;
                    l10 = l12 ^ 0x2ADD00E1B33AL;
                    long l13 = l12 ^ 0x122811AC8320L;
                    l = l12 ^ 0xC277EB62FBAL;
                    CallSite callSite = StringDecryptor.a("r", (long)-8279062390906979410L, (long)l11);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l13;
                    object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-8330493704391665968L, (long)l11);
                    if (callSite == false) break block7;
                    if (object != false) break block8;
                    return;
                }
                if (l11 < 0L) break block9;
                object = this.a.F.a();
            }
            if (object == false) {
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l;
                objectArray3[0] = fV2;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-8174306442148909664L, (long)l11);
            }
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = fV2;
            objectArray4[0] = l10;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-8071389761761995522L, (long)l11);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void j(Object[] objectArray) {
        fV fV2 = (fV)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = f ^ l) ^ 0x1FB2EDFCDE3L;
        CallSite callSite = StringDecryptor.a("r", (long)-5056346180765843070L, (long)l);
        boolean bl = fV2.c instanceof ClientboundPlayerPositionPacket;
        if (callSite == false) {
            try {
                if (!bl) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = pn_.l.player.isHandsBusy();
        }
        if (!bl) {
            return;
        }
        ClientboundPlayerPositionPacket clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)fV2.c;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = clientboundPlayerPositionPacket;
        uL.a(objectArray2);
        this.b = (int)StringDecryptor.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-5080343186170435150L, (long)l);
        if (this.a.D.a() != false) return;
        Vec3 vec3 = new Vec3(((PositionMoveRotation)((Object)StringDecryptor.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-4975214902231550119L, (long)l))).position().x, ((PositionMoveRotation)((Object)StringDecryptor.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-4975214902231550119L, (long)l))).position().y, ((PositionMoveRotation)((Object)StringDecryptor.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-4975214902231550119L, (long)l))).position().z);
        int n = this.c;
        if (l > 0L && callSite == false) {
            try {
                if (n >= this.a.J.a(new Object[0])) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            double d = vec3.distanceTo(pn_.l.player.position()) - 32.0;
            n = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
        }
        if (n >= 0) return;
        fV2.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void k(Object[] objectArray) {
        Object object;
        CallSite callSite;
        fV fV2;
        long l;
        block34: {
            pn_ pn_2;
            pn_ pn_3;
            block35: {
                boolean bl;
                block33: {
                    block31: {
                        CallSite callSite2;
                        block32: {
                            l = (Long)objectArray[0];
                            fV2 = (fV)objectArray[1];
                            l = f ^ l;
                            callSite = StringDecryptor.a("r", (long)2656765725602665066L, (long)l);
                            bl = fV2.c instanceof ClientboundMoveVehiclePacket;
                            if (callSite != false) {
                                try {
                                    if (!bl) return;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                bl = pn_.l.player.isHandsBusy();
                            }
                            callSite2 = callSite;
                            if (l <= 0L) break block32;
                            if (callSite2 != false) {
                                if (!bl) {
                                    return;
                                }
                                bl = this.a.F.a();
                            }
                            if (l < 0L) break block33;
                            callSite2 = callSite;
                        }
                        if (callSite2 == false) break block33;
                        try {
                            if (!bl) break block31;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (this.a.D.a() != false) return;
                        fV2.a(new Object[0]);
                        return;
                    }
                    pn_3 = this;
                    object = callSite;
                    if (l < 0L) break block34;
                    if (object == false) break block35;
                    bl = pn_3.a.I.a();
                }
                if (bl) {
                    this.e.set(true);
                    return;
                }
                pn_2 = this;
            }
            pn_3 = pn_2;
            object = pn_2.c + 1;
        }
        pn_3.c = (int)object;
        ClientboundMoveVehiclePacket clientboundMoveVehiclePacket = (ClientboundMoveVehiclePacket)fV2.c;
        CallSite callSite3 = StringDecryptor.a("\u00fd", (Object)clientboundMoveVehiclePacket, (long)2645399988686737855L, (long)l);
        int n = this.c;
        if (l >= 0L && callSite != false) {
            try {
                if (n >= this.a.J.a(new Object[0])) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            double d = ((Vec3)((Object)callSite3)).distanceTo(pn_.l.player.getVehicle().position()) - 32.0;
            n = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
        }
        if (n >= 0) return;
        fV2.a(new Object[0]);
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void l(Object[] objectArray) {
        Minecraft minecraft;
        block10: {
            long l = (Long)objectArray[0];
            l = f ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)8883539879561039356L, (long)l);
            try {
                if (!this.a.H.a().booleanValue()) break block10;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            this.d = true;
            pn_.l.player.connection.send((Packet<?>)((Object)StringDecryptor.a("r", (Object)pn_.l.player.getVehicle(), (long)8806513230935983384L, (long)l)));
            this.d = false;
            pn_.l.gameMode.interact(pn_.l.player, pn_.l.player.getVehicle(), new EntityHitResult(pn_.l.player.getVehicle()), InteractionHand.OFF_HAND);
            return;
        }
        try {
            minecraft = l;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (minecraft.player.tickCount % 2 != 0) return;
        pn_.l.gameMode.interact(pn_.l.player, pn_.l.player.getVehicle(), new EntityHitResult(pn_.l.player.getVehicle()), InteractionHand.OFF_HAND);
    }
}

