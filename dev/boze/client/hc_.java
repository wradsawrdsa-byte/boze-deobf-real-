/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.kd_;
import dev.boze.client.p9;
import java.lang.invoke.CallSite;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Function;
import java.util.stream.Collectors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class hc_
implements MinecraftAccess {
    private float a;
    private float b;
    private boolean c = true;
    private static final long e = 127386413781034L;

    public hc_(float f, float f5) {
        this.a = f;
        this.b = f5;
    }

    public hc_(Entity entity) {
        this.a = entity.getYRot();
        this.b = entity.getXRot();
    }

    public float a(Object[] objectArray) {
        return this.a;
    }

    public float b(Object[] objectArray) {
        return this.b;
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    public hc_ c(Object[] objectArray) {
        Function function = (Function)objectArray[0];
        int n = (Integer)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = ((long)n << 32 | l << 32 >>> 32) ^ e;
        long l11 = l10 ^ 0x24443D30D41CL;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = function;
        objectArray2[1] = null;
        objectArray2[0] = l11;
        return this.d(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public hc_ d(Object[] objectArray) {
        hc_ hc_4;
        long l = (Long)objectArray[0];
        hc_ hc_5 = (hc_)objectArray[1];
        Function function = (Function)objectArray[2];
        long l10 = (l = e ^ l) ^ 0x5B43BAF888EFL;
        hc_ hc_6 = kd_.x.O;
        hc_ hc_7 = new hc_(hc_.l.player);
        CallSite callSite = StringDecryptor.a("r", (long)-8609585252310231905L, (long)l);
        hc_ hc_8 = hc_5;
        if (callSite == null) {
            block19: {
                try {
                    if (hc_8 != null) break block19;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                hc_ hc_9 = hc_6;
                hc_5 = hc_9 != null ? hc_6 : hc_7;
            }
            hc_8 = this.h(new Object[]{hc_5});
        }
        hc_ hc_10 = hc_8;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = hc_10;
        objectArray2[0] = l10;
        Pair[] pairArray = hc_.a(objectArray2);
        hc_ hc_11 = hc_4 = hc_5;
        List list = Arrays.stream(pairArray).map(pair -> {
            long l = e ^ 0x3A7B0BAD3559L;
            long l10 = l ^ 0x28854B3F32E0L;
            Object[] objectArray = new Object[3];
            objectArray[2] = pair;
            objectArray[1] = hc_11;
            objectArray[0] = l10;
            return hc_.l(objectArray);
        }).collect(Collectors.toList());
        Function function2 = function;
        if (callSite == null) {
            if (function2 != null) {
                Optional<hc_> optional = list.stream().filter(function::apply).findFirst();
                try {
                    if (optional.isPresent()) {
                        return optional.get();
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
            }
            function2 = list.stream().min((hc_2, hc_3) -> Double.compare(this.c(new Object[]{hc_2}), this.c(new Object[]{hc_3}))).orElse(null);
        }
        hc_ hc_12 = (hc_)((Object)function2);
        if (StringDecryptor.a("r", (long)-8562672148772466013L, (long)l) == false) return hc_12;
        StringDecryptor.a("r", (Object)new String[5], (long)-8543778875722321396L, (long)l);
        return hc_12;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public hc_ e(Object[] objectArray) {
        double d;
        hc_ hc_2;
        block18: {
            double d9;
            double[] dArray;
            block17: {
                hc_2 = (hc_)objectArray[0];
                long l = (Long)objectArray[1];
                dArray = (double[])objectArray[2];
                l = e ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)-829344511235512218L, (long)l);
                dArray = dArray[0] > dArray[1] ? new double[]{dArray[1] * 0.1, dArray[0] * 0.1} : new double[]{dArray[0] * 0.1, dArray[1] * 0.1};
                if (dArray[0] == 1.0) {
                }
                break block17;
                double d10 = dArray[1] - 1.0;
                double d11 = d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
                if (d11 != false) break block17;
                d = 1.0;
                break block18;
                if (true) { // pseudo catch (MatchException matchException)
                    throw matchException;
                }
            }
            try {
                d9 = dArray[0];
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            double d12 = d9 == dArray[1] ? dArray[0] : ThreadLocalRandom.current().nextDouble(dArray[0], dArray[1]);
            d = Math.max(0.0, Math.min(1.0, d12 * p9.a * 0.05));
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = d;
        objectArray2[0] = hc_2;
        return this.f(objectArray2);
    }

    public hc_ f(Object[] objectArray) {
        hc_ hc_2 = (hc_)objectArray[0];
        double d = (Double)objectArray[1];
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = d;
        hc_ hc_3 = this.h(new Object[]{hc_2}).k(objectArray2);
        return this.j(new Object[]{hc_3});
    }

    public hc_ g(Object[] objectArray) {
        hc_ hc_2 = (hc_)objectArray[0];
        double d = (Double)objectArray[1];
        double d9 = (Double)objectArray[2];
        hc_ hc_3 = this.h(new Object[]{hc_2});
        return this.j(new Object[]{new hc_((float)((double)hc_3.a(new Object[0]) * d), (float)((double)hc_3.b(new Object[0]) * d9))});
    }

    // removed duplicate method

    public hc_ h(Object[] objectArray) {
        hc_ hc_2 = (hc_)objectArray[0];
        float f = hc_2.a(new Object[0]) - this.a(new Object[0]);
        float f5 = hc_2.b(new Object[0]) - this.b(new Object[0]);
        return new hc_(Mth.wrapDegrees(f), f5);
    }

    // removed duplicate method

    // removed duplicate method

    public hc_ i(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        return new hc_(this.a(new Object[0]), f);
    }

    // removed duplicate method

    public hc_ j(Object[] objectArray) {
        hc_ hc_2 = (hc_)objectArray[0];
        return new hc_(this.a(new Object[0]) + hc_2.a(new Object[0]), this.b(new Object[0]) + hc_2.b(new Object[0]));
    }

    public hc_ k(Object[] objectArray) {
        double d = (Double)objectArray[0];
        return new hc_((float)((double)this.a(new Object[0]) * d), (float)((double)this.b(new Object[0]) * d));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    public static hc_ l(Object[] objectArray) {
        long l = (Long)objectArray[0];
        hc_ hc_2 = (hc_)objectArray[1];
        Pair pair = (Pair)objectArray[2];
        long l10 = (l = e ^ l) ^ 0x1D87427D4ACL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        double d = hc_.b(objectArray2);
        hc_ hc_3 = new hc_((float)((Double)pair.getFirst() * d), (float)((Double)pair.getSecond() * d));
        hc_ hc_4 = hc_2.j(new Object[]{hc_3});
        hc_4 = hc_4.i(new Object[]{Float.valueOf(Math.max(-90.0f, Math.min(90.0f, hc_4.b)))});
        return hc_4;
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
    public boolean equals(Object object) {
        int n;
        String[] stringArray;
        block24: {
            Object object2;
            block22: {
                block23: {
                    Object object3;
                    block20: {
                        block21: {
                            long l = e ^ 0x43B87DAEF335L;
                            stringArray = hc_.b();
                            try {
                                object3 = this;
                                if (stringArray != null) break block20;
                            }
                            catch (MatchException matchException) {
                                try {
                                    throw new RuntimeException(matchException);
                                }
                                catch (MatchException matchException2) {
                                    throw new RuntimeException(matchException2);
                                }
                            }
                            {
                                if (object3 != object) break block21;
                                return true;
                            }
                        }
                        object3 = object;
                    }
                    try {
                        if (object3 == null) return false;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException3) {
                            try {
                                throw new RuntimeException(matchException3);
                            }
                            catch (MatchException matchException4) {
                                throw new RuntimeException(matchException4);
                            }
                        }
                    }
                    {
                        object2 = this.getClass();
                        if (stringArray != null) break block22;
                        if (object2 == object.getClass()) break block23;
                        return false;
                    }
                }
                object2 = object;
            }
            hc_ hc_2 = (hc_)object2;
            try {
                n = Float.compare(this.a, hc_2.a);
                if (stringArray != null) break block24;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException5) {
                    throw new RuntimeException(matchException5);
                }
            }
            {
                if (n != 0) return 0 != 0;
            }
            n = Float.compare(this.b, hc_2.b);
        }
        try {
            if (stringArray != null) return n != 0;
            if (n != 0) return 0 != 0;
            return 1 != 0;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    public int hashCode() {
        return Objects.hash(Float.valueOf(this.a), Float.valueOf(this.b));
    }

    static {
        long l = e ^ 0x4DE17AF813DFL;
        if (hc_.b() != null) {
            hc_.b((String[])new String[1]);
        }
    }
}

