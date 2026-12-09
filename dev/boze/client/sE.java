/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class sE
implements MinecraftAccess {
    private static final long a = 31978101309964L;

    public static Vec3 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        long l10 = (l = a ^ l) ^ 0x281D3CD641E8L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = 0;
        objectArray2[1] = l10;
        objectArray2[0] = vec3;
        return sE.b(objectArray2);
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Vec3 b(Object[] objectArray) {
        double d;
        double d9;
        Vec3 vec3;
        block84: {
            vec3 = (Vec3)objectArray[0];
            long l = (Long)objectArray[1];
            int n = (Integer)objectArray[2];
            long l10 = (l = a ^ l) ^ 0x62D972EB4DABL;
            d9 = vec3.x;
            d = vec3.z;
            CallSite callSite = StringDecryptor.a("r", (long)-3578475256763150159L, (long)l);
            try {
                if (!sE.l.player.onGround()) break block84;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (sE.l.player.noPhysics) break block84;
            double d10 = 0.05;
            while (d9 != 0.0) {
                block85: {
                    Object[] objectArray2 = new Object[4];
                    objectArray2[3] = n;
                    objectArray2[2] = 0.0;
                    objectArray2[1] = l10;
                    objectArray2[0] = d9;
                    if (!sE.c(objectArray2)) break;
                    double d11 = d9 == d10 ? 0 : (d9 < d10 ? -1 : 1);
                    if (d11 < 0) {
                    }
                    break block85;
                    double d12 = d9 - -d10;
                    double d13 = d12 == 0.0 ? 0 : (d12 > 0.0 ? 1 : -1);
                    if (d13 >= 0) {
                        d9 = 0.0;
                        continue;
                    }
                    break block85;
                    if (true) { // pseudo catch (MatchException matchException)
                        throw matchException;
                    }
                }
                if (d9 > 0.0) {
                    d9 -= d10;
                    continue;
                }
                d9 += d10;
            }
            while (d != 0.0) {
                block86: {
                    boolean bl;
                    try {
                        Object[] objectArray3 = new Object[4];
                        objectArray3[3] = n;
                        objectArray3[2] = d;
                        objectArray3[1] = l10;
                        objectArray3[0] = 0.0;
                        bl = sE.c(objectArray3);
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (!bl) break;
                    double d14 = d == d10 ? 0 : (d < d10 ? -1 : 1);
                    if (d14 < 0) {
                    }
                    break block86;
                    double d15 = d - -d10;
                    double d16 = d15 == 0.0 ? 0 : (d15 > 0.0 ? 1 : -1);
                    if (d16 >= 0) {
                        d = 0.0;
                        continue;
                    }
                    break block86;
                    if (true) { // pseudo catch (MatchException matchException)
                        throw matchException;
                    }
                }
                if (d > 0.0) {
                    d -= d10;
                    continue;
                }
                d += d10;
            }
            while (d9 != 0.0) {
                block87: {
                    block90: {
                        double d17;
                        double d18;
                        block89: {
                            block88: {
                                double d19 = d - 0.0;
                                double d20 = d19 == 0.0 ? 0 : (d19 > 0.0 ? 1 : -1);
                                if (d20 == false) break;
                                Object[] objectArray4 = new Object[4];
                                objectArray4[3] = n;
                                objectArray4[2] = d;
                                objectArray4[1] = l10;
                                objectArray4[0] = d9;
                                if (!sE.c(objectArray4)) break;
                                break block88;
                                if (true) { // pseudo catch (MatchException matchException)
                                    throw matchException;
                                }
                            }
                            if (!(d9 < d10)) break block89;
                            double d21 = d9 - -d10;
                            double d22 = d21 == 0.0 ? 0 : (d21 > 0.0 ? 1 : -1);
                            if (d22 < 0) break block89;
                            d9 = 0.0;
                            break block90;
                            if (true) { // pseudo catch (MatchException matchException)
                                throw matchException;
                            }
                        }
                        try {
                            d18 = d9;
                            d17 = 0.0;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        d9 = d18 > d17 ? (d9 -= d10) : (d9 += d10);
                    }
                    if (d < d10) {
                    }
                    break block87;
                    double d23 = d - -d10;
                    double d24 = d23 == 0.0 ? 0 : (d23 > 0.0 ? 1 : -1);
                    if (d24 >= 0) {
                        d = 0.0;
                        continue;
                    }
                    break block87;
                    if (true) { // pseudo catch (MatchException matchException)
                        throw matchException;
                    }
                }
                if (d > 0.0) {
                    d -= d10;
                    continue;
                }
                d += d10;
            }
        }
        return new Vec3(d9, vec3.y, d);
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean c(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        block7: {
            long l;
            int n;
            boolean bl2;
            double d;
            double d9;
            block8: {
                d9 = (Double)objectArray[0];
                long l10 = (Long)objectArray[1];
                d = (Double)objectArray[2];
                bl2 = ((Integer)objectArray[3]).intValue();
                long l11 = (l10 = a ^ l10) ^ 0x172A3BCD24L;
                n = (int)(l11 >>> 32);
                l = l11 << 32 >>> 32;
                callSite = StringDecryptor.a("r", (long)140117890512609046L, (long)l10);
                bl = bl2;
                if (callSite != false) break block7;
                if (bl > false) break block8;
                return sE.l.level.noCollision(sE.l.player, sE.l.player.getBoundingBox().inflate(-0.15, 0.0, -0.15).move(d9, -1.0, d));
            }
            Object[] objectArray2 = new Object[6];
            objectArray2[5] = (double)bl2;
            objectArray2[4] = sE.l.player.getY();
            objectArray2[3] = l;
            objectArray2[2] = sE.l.player.getZ() + d;
            objectArray2[1] = n;
            objectArray2[0] = sE.l.player.getX() + d9;
            bl = sE.d(objectArray2);
        }
        if (callSite != false) return bl;
        if (bl) return false;
        return true;
    }

    public static boolean d(Object[] objectArray) {
        boolean bl;
        block2: {
            block3: {
                double d = (Double)objectArray[0];
                int n = (Integer)objectArray[1];
                double d9 = (Double)objectArray[2];
                long l = (Long)objectArray[3];
                double d10 = (Double)objectArray[4];
                double d11 = (Double)objectArray[5];
                long l10 = ((long)n << 32 | l << 32 >>> 32) ^ a;
                AABB aABB = sE.l.player.getBoundingBox();
                CallSite callSite = StringDecryptor.a("r", (long)5629133572300627162L, (long)l10);
                double d12 = aABB.getXsize() / 2.0;
                double d13 = aABB.getZsize() / 2.0;
                AABB aABB2 = new AABB(d - d12, d10 - d11, d9 - d13, d + d12, d10 + 0.001, d9 + d13).inflate(-0.15, 0.0, -0.15);
                bl = sE.l.level.noCollision(sE.l.player, aABB2);
                if (callSite == false) break block2;
                if (bl) break block3;
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean e(Object[] objectArray) {
        double d;
        block21: {
            CallSite callSite;
            block19: {
                double d9;
                block20: {
                    int n;
                    block17: {
                        block18: {
                            long l = (Long)objectArray[0];
                            l = a ^ l;
                            callSite = StringDecryptor.a("r", (long)-5135021029600401829L, (long)l);
                            n = sE.l.player.onGround();
                            if (callSite != false) break block17;
                            if (n == 0) break block18;
                            return true;
                        }
                        double d10 = sE.l.player.getDeltaMovement().y - 0.0;
                        n = d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
                    }
                    if (n > 0) {
                        return false;
                    }
                    d9 = sE.l.player.maxUpStep();
                    double d11 = d9 - 0.0;
                    d = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
                    if (callSite != false) break block19;
                    if (d > 0) break block20;
                    return false;
                }
                d = (double)sE.l.level.noCollision(sE.l.player, sE.l.player.getBoundingBox().move(0.0, -d9, 0.0));
            }
            if (callSite != false) return (boolean)d;
            if (d != false) break block21;
            d = 1.0;
            return (boolean)d;
        }
        d = 0.0;
        return (boolean)d;
    }
}

