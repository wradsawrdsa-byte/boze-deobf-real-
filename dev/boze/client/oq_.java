/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.mixininterfaces.IEndCrystalEntity;
import dev.boze.client.od_;
import java.lang.invoke.CallSite;
import java.util.Iterator;
import java.util.LinkedList;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.phys.Vec3;

public class oq_
implements MinecraftAccess {
    private LinkedList a = new LinkedList();
    private static final long b = 128087228547360L;

    /*
     * Unable to fully structure code
     */
    public void a(Object[] var1_1) {
        long var2_2 = 0L;
        Object var4_3 = null;
        var2_2 = (Long)var1_1[0];
        var2_2 = oq_.b ^ var2_2;
        var4_3 = StringDecryptor.a("r", (long)-9021086554942225256L, (long)var2_2);
        while (!this.a.isEmpty()) {
            ((Runnable)this.a.poll()).run();
lbl7:
            // 2 sources

            // pseudo: while (var4_3 == false)
lbl8:
            // 1 sources

lbl9:
        // 2 sources

        if (var2_2 < 0L) { /* pseudo: GOTO lbl7 */ }
    }

    }
    public void b(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        Vec3 vec32 = vec3;
        oq_ oq_2 = this;
        this.a.add(() -> {
            long l = b ^ 0x465FF26E42DBL;
            long l10 = l ^ 0x6BC32FCE004DL;
            Object[] objectArray = new Object[2];
            objectArray[1] = vec32;
            objectArray[0] = l10;
            this.c(objectArray);
        });
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        l = b ^ l;
        Iterator<Entity> iterator = oq_.l.level.entitiesForRendering().iterator();
        CallSite callSite = StringDecryptor.a("r", (long)4946918468766150639L, (long)l);
        while (iterator.hasNext()) {
            block21: {
                IEndCrystalEntity iEndCrystalEntity;
                block27: {
                    block24: {
                        CallSite callSite2;
                        block26: {
                            Entity entity;
                            block25: {
                                CallSite callSite3;
                                Entity entity2;
                                block22: {
                                    block23: {
                                        entity2 = iterator.next();
                                        int n = entity2 instanceof EndCrystal;
                                        if (callSite == false) {
                                            try {
                                                if (n == 0) break block21;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            entity = entity2;
                                            callSite3 = callSite;
                                            if (l <= 0L) break block22;
                                            if (callSite3 != false) break block23;
                                            double d = entity.position().distanceTo(vec3) - 6.0;
                                            n = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
                                        }
                                        if (n > 0) break block21;
                                        entity = entity2;
                                    }
                                    callSite3 = callSite;
                                }
                                if (callSite3 != false) break block25;
                                if (entity == null) break block21;
                                entity = entity2;
                            }
                            iEndCrystalEntity = (IEndCrystalEntity)((Object)entity);
                            callSite2 = callSite;
                            if (l < 0L) break block26;
                            if (callSite2 == false) {
                                try {
                                    if (!((double)(System.currentTimeMillis() - iEndCrystalEntity.getLastAttackTime()) > ((od_)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)5153072103788860133L, (long)l))).c.a)) break block24;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                iEndCrystalEntity.setHitsSinceLastAttack(1);
                            }
                            if (l < 0L) break block27;
                            callSite2 = callSite;
                        }
                        if (callSite2 == false) break block27;
                    }
                    iEndCrystalEntity.setHitsSinceLastAttack(iEndCrystalEntity.getHitsSinceLastAttack() + 1);
                }
                iEndCrystalEntity.setLastAttackTime(System.currentTimeMillis());
            }
            if (callSite == false) continue;
        }
    }
}

