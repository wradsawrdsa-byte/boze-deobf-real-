/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.mixininterfaces.IEndCrystalEntity;
import dev.boze.client.od_;
import dev.boze.client.s_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class s7
implements MinecraftAccess {
    private static final ConcurrentHashMap a;
    private static final long b;
    private static final Map e;

    public static void a(Object[] objectArray) {
        long l;
        int n = (Integer)objectArray[0];
        long l10 = l = System.currentTimeMillis();
        a.entrySet().removeIf(entry -> {
            boolean bl;
            block3: {
                block2: {
                    long l10 = b ^ 0x784A43197736L;
                    String string = s_.b();
                    try {
                        if (l10 - (Long)entry.getValue() <= 10000L) break block2;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block3;
                }
                bl = false;
            }
            return bl;
        });
        a.put(n, l);
    }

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
    public static void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        l = b ^ l;
        Iterator<Entity> iterator = s7.l.level.entitiesForRendering().iterator();
        CallSite callSite = StringDecryptor.a("r", (long)5837569076291318948L, (long)l);
        while (iterator.hasNext()) {
            Entity entity = iterator.next();
            try {
                if (!(entity instanceof EndCrystal)) continue;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Entity entity2 = entity;
            if (!(entity2.position().distanceTo(vec3) <= 6.0) || entity == null) continue;
            IEndCrystalEntity iEndCrystalEntity = (IEndCrystalEntity)((Object)entity);
            if ((double)(System.currentTimeMillis() - iEndCrystalEntity.getLastAttackTime()) > ((od_)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)5804968446322492905L, (long)l))).c.a) {
                iEndCrystalEntity.setHitsSinceLastAttack(1);
            } else {
                iEndCrystalEntity.setHitsSinceLastAttack(iEndCrystalEntity.getHitsSinceLastAttack() + 1);
            }
            iEndCrystalEntity.setLastAttackTime(System.currentTimeMillis());
        }
        return;
    }

    static {
        b = 15333770820282L;
        e = new HashMap(13);
        a = new ConcurrentHashMap();
    }
}

