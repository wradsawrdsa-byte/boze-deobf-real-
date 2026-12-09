/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.d1;
import dev.boze.client.lg_;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.sD;
import dev.boze.client.t6;
import dev.boze.client.uC;
import java.lang.invoke.CallSite;
import java.util.Random;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class uK
implements MinecraftAccess {
    private static final Random a;
    private static final long b;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean a(Object[] objectArray) {
        uC uC2;
        long l;
        long l10;
        Vec3 vec3;
        block7: {
            uC uC3;
            block8: {
                long l11;
                uC3 = (uC)objectArray[0];
                vec3 = (Vec3)objectArray[1];
                int n = (Integer)objectArray[2];
                int n10 = (Integer)objectArray[3];
                int n11 = (Integer)objectArray[4];
                long l12 = l11 = ((long)n << 32 | (long)n10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ b;
                l10 = l12 ^ 0x11A99E6137D1L;
                l = l12 ^ 0x15F5B706CC00L;
                long l13 = l12 ^ 0x62E1B8454932L;
                CallSite callSite = StringDecryptor.a("r", (long)3186073565303569966L, (long)l11);
                uC2 = uC3;
                if (callSite != false) break block7;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = uC2;
                objectArray2[0] = l13;
                if (uK.b(objectArray2)) break block8;
                return false;
            }
            uC2 = uC3;
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l10;
        boolean bl = uC2.a(objectArray3) == d1.Grim;
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = vec3;
        objectArray4[1] = l;
        objectArray4[0] = bl;
        uK.a(objectArray4);
        return true;
    }

    public static boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        uC uC2 = (uC)objectArray[1];
        long l10 = l = b ^ l;
        long l11 = l10 ^ 0x793ACA896BE5L;
        long l12 = l10 ^ 0x47F33FE2F812L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l12;
        objectArray3[1] = uC2.d(new Object[0]);
        objectArray3[0] = uC2.a((Object[])objectArray2).interactMode;
        return uK.c(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean c(Object[] objectArray) {
        RotationMode rotationMode = (RotationMode)((Object)objectArray[0]);
        boolean bl = (Boolean)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = l = b ^ l;
        long l11 = l10 ^ 0x282D8183CA4BL;
        long l12 = l10 ^ 0x6E098B9541F0L;
        long l13 = l10 ^ 0x2F697E41A9B8L;
        CallSite callSite = StringDecryptor.a("r", (long)-6925321943438255009L, (long)l);
        boolean bl2 = bl;
        if (callSite == false) return bl2;
        if (!bl2) {
            return true;
        }
        if (rotationMode == RotationMode.NCP) {
            boolean bl3;
            try {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l13;
                bl3 = uK.d(objectArray2);
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (!bl3) return false;
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l12;
            if (!sD.a(objectArray3)) return false;
            return true;
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l13;
        try {
            if (uK.d(objectArray4)) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l11;
        CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)lg_.x, (Object)objectArray5, (long)-6997058486673239538L, (long)l);
        if (callSite2 != false) return true;
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean d(Object[] objectArray) {
        double d;
        block35: {
            boolean bl;
            CallSite callSite;
            block33: {
                block34: {
                    block31: {
                        block32: {
                            block29: {
                                block30: {
                                    block27: {
                                        block28: {
                                            long l = (Long)objectArray[0];
                                            l = b ^ l;
                                            callSite = StringDecryptor.a("r", (long)2547477705889784033L, (long)l);
                                            bl = uK.l.options.keyJump.isDown();
                                            if (callSite == false) break block27;
                                            if (!bl) break block28;
                                            return false;
                                        }
                                        bl = uK.l.options.keyUp.isDown();
                                    }
                                    if (callSite == false) break block29;
                                    if (!bl) break block30;
                                    return false;
                                }
                                bl = uK.l.options.keyDown.isDown();
                            }
                            if (callSite == false) break block31;
                            if (!bl) break block32;
                            return false;
                        }
                        bl = uK.l.options.keyLeft.isDown();
                    }
                    if (callSite == false) break block33;
                    if (!bl) break block34;
                    return false;
                }
                bl = uK.l.options.keyRight.isDown();
            }
            if (bl) {
                return false;
            }
            Vec3 vec3 = uK.l.player.position();
            double d9 = vec3.distanceToSqr(uK.l.player.xo, uK.l.player.yo, uK.l.player.zo) - 0.0;
            d = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
            if (callSite == false) return (boolean)d;
            if (d > 0) break block35;
            d = 1.0;
            return (boolean)d;
        }
        d = 0.0;
        return (boolean)d;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean e(Object[] objectArray) {
        float f;
        float f5;
        block5: {
            f5 = ((Float)objectArray[0]).floatValue();
            long l = (Long)objectArray[1];
            f = ((Float)objectArray[2]).floatValue();
            long l10 = (l = b ^ l) ^ 0x18D4AACBFF28L;
            CallSite callSite = StringDecryptor.a("r", (long)2394831704834155143L, (long)l);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            boolean bl = sD.a(objectArray2);
            if (callSite == false) return bl;
            if (bl) break block5;
            return false;
        }
        sD.b(new Object[0]);
        f = Math.clamp(f, -90.0f, 90.0f);
        uK.l.player.connection.send(new ServerboundMovePlayerPacket.Rot(f5, f, uK.l.player.onGround(), uK.l.player.horizontalCollision));
        ((ClientPlayerEntityAccessor)((Object)uK.l.player)).setLastYawClient(f5);
        ((ClientPlayerEntityAccessor)((Object)uK.l.player)).setLastPitchClient(f);
        return true;
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    /*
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

    static {
        b = 11488713315590L;
        a = new Random();
    }
}

