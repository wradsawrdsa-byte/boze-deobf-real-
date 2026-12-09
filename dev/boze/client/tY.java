/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import net.minecraft.world.entity.LivingEntity;
import org.joml.Vector3d;

public class tY
implements MinecraftAccess {
    private static final long a = 33673318687286L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Vector3d a(Object[] objectArray) {
        CallSite callSite;
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        long l = (Long)objectArray[1];
        int n = (Integer)objectArray[2];
        Vector3d vector3d = (Vector3d)objectArray[3];
        l = a ^ l;
        CallSite callSite2 = StringDecryptor.a("r", (long)3626082539769424192L, (long)l);
        double d = livingEntity.getDeltaMovement().length();
        double d9 = 0.0;
        if (callSite2 != null) {
            try {
                if (d == d9) {
                    return vector3d.set(0.0, 0.0, 0.0);
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            d = livingEntity.getX();
            d9 = livingEntity.xo;
        }
        double d10 = d - d9;
        double d11 = livingEntity.getY() - livingEntity.yo;
        double d12 = livingEntity.getZ() - livingEntity.zo;
        double d13 = 0.0;
        double d14 = 0.0;
        double d15 = 0.0;
        int n10 = 0;
        do {
            block24: {
                block26: {
                    double d16;
                    double d17;
                    double d18;
                    block22: {
                        block27: {
                            boolean bl;
                            block23: {
                                block25: {
                                    if (n10 >= n) return vector3d.set(livingEntity.getX() + d13, livingEntity.getY() + d14, livingEntity.getZ() + d15);
                                    d18 = d13 + d10;
                                    d17 = d14 + d11;
                                    d16 = d15 + d12;
                                    callSite = callSite2;
                                    if (l < 0L) continue;
                                    if (callSite == null) break block24;
                                    try {
                                        if (tY.l.level.noCollision(livingEntity, livingEntity.getBoundingBox().move(d18, d17, d16))) break block22;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    bl = tY.l.level.noCollision(livingEntity, livingEntity.getBoundingBox().move(0.0, d17, 0.0));
                                    if (callSite2 == null) break block23;
                                    if (!bl) break block25;
                                    d18 = d13;
                                    d16 = d15;
                                    if (l <= 0L) break block26;
                                    break block22;
                                }
                                bl = tY.l.level.noCollision(livingEntity, livingEntity.getBoundingBox().move(d18, 0.0, d17));
                            }
                            if (!bl) break block27;
                            d17 = d14;
                            if (l < 0L) break block26;
                            if (callSite2 != null) break block22;
                        }
                        d18 = d13;
                        d17 = d14;
                        d16 = d15;
                    }
                    d13 = d18;
                    d14 = d17;
                    d15 = d16;
                    d11 -= 0.0784;
                }
                ++n10;
            }
            callSite = callSite2;
        } while (callSite != null);
        return vector3d.set(livingEntity.getX() + d13, livingEntity.getY() + d14, livingEntity.getZ() + d15);
    }
}

