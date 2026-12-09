/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.uw_;
import dev.boze.client.wD;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class uv_
implements MinecraftAccess {
    private static final long a = 60722110309824L;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static uw_ a(Object[] objectArray) {
        uw_ uw_2;
        long l;
        long l10;
        double d;
        double d9;
        ArrayList arrayList;
        block18: {
            long l11 = (Long)objectArray[0];
            arrayList = (ArrayList)objectArray[1];
            d9 = (Double)objectArray[2];
            d = (Double)objectArray[3];
            long l12 = l11 = a ^ l11;
            l10 = l12 ^ 0x7EF73CC5E783L;
            l = l12 ^ 0x6C9653DB1458L;
            uw_2 = new uw_(uv_.a(new Object[]{(wD)arrayList.get(0)}));
            CallSite callSite = StringDecryptor.a("r", (long)-4568651466885660753L, (long)l11);
            Vec3 vec3 = uv_.a(new Object[]{(wD)arrayList.get(0)}).subtract(uv_.l.player.position());
            try {
                if (!(vec3.length() > 0.01)) break block18;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            uw_2.a(new Object[]{vec3});
        }
        if (arrayList.size() < 2) {
            return uw_2;
        }
        Vec3 vec3 = uv_.a(new Object[]{(wD)arrayList.get(1)}).subtract(uv_.a(new Object[]{(wD)arrayList.get(0)}));
        for (int i = 1; i < arrayList.size() - 1; ++i) {
            boolean bl;
            Vec3 vec32 = uv_.a(new Object[]{(wD)arrayList.get(i)});
            Vec3 vec33 = uv_.a(new Object[]{(wD)arrayList.get(i + 1)});
            Vec3 vec34 = vec33.subtract(vec32);
            try {
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l10;
                objectArray2[1] = vec34;
                objectArray2[0] = vec3;
                bl = uv_.a(objectArray2);
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (!bl) {
                uw_2.a(new Object[]{vec3});
                vec3 = vec34;
                continue;
            }
            vec3 = vec3.add(vec34);
        }
        if (vec3.length() > 0.0) {
            uw_2.a(new Object[]{vec3});
        }
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l;
        objectArray3[1] = d;
        objectArray3[0] = d9;
        uw_2.b(objectArray3);
        return uw_2;
    }

    // removed duplicate method

    // removed duplicate method
}

