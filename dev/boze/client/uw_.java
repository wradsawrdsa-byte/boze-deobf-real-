/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class uw_ {
    public final Vec3 a;
    public final ArrayList b;
    public final ArrayList c;
    public int d = 0;
    private static final long e = 30925182557738L;

    public uw_(Vec3 vec3) {
        this.a = vec3;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public void a(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        this.b.add(vec3);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        l = e ^ l;
        Iterator iterator = this.b.iterator();
        CallSite callSite = StringDecryptor.a("r", (long)-8436769305145100835L, (long)l);
        block17: while (true) {
            Vec3 vec3;
            double d10;
            Vec3 vec32;
            block27: {
                if (!iterator.hasNext()) {
                    return;
                }
                vec32 = (Vec3)iterator.next();
                d10 = 0.0;
                try {
                    if (this.c.isEmpty()) break block27;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                vec3 = (Vec3)this.c.get(this.c.size() - 1);
                d10 -= vec3.length();
            }
            vec3 = vec32;
            Vec3 vec33 = vec32.normalize();
            boolean bl = false;
            while (true) {
                Vec3 vec34;
                if (!(vec3.length() > 0.0)) continue block17;
                if (!bl) {
                    double d11;
                    double d12;
                    try {
                        d12 = d10;
                        d11 = d9;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (d12 < d11) {
                        d10 += d;
                    }
                }
                if ((vec34 = vec33.scale(d10 = Mth.clamp(d10, 0.0, d9))).length() >= vec3.length()) {
                    vec34 = vec3;
                }
                if (d10 > d) {
                    double d13 = 0.0;
                    for (double d14 = d10; d14 > 0.0; d13 += d14, d14 -= d) {
                    }
                    boolean bl2 = bl = d13 > vec3.length();
                    if (bl) {
                        d10 -= d;
                        vec34 = vec33.scale(d10 = Math.max(d10, d));
                        if (vec34.length() >= vec3.length()) {
                            vec34 = vec3;
                        }
                    }
                }
                this.c.add(vec34);
                vec3 = vec3.subtract(vec34);
            }
            break;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method
}

