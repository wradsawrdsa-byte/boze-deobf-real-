/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.aC;
import dev.boze.client.lK;
import dev.boze.client.mixininterfaces.IEndCrystalEntity;
import dev.boze.client.oz_;
import dev.boze.client.t7;
import dev.boze.client.uY;
import dev.boze.client.vj_;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class oA
implements MinecraftAccess {
    private final lK a;
    public float b = 1.0f;
    private final float[] c = new float[20];
    private int d = 0;
    private long e;
    public EndCrystal f = null;
    public Entity[] g = null;
    public boolean h = false;
    private final Timer i = new Timer();
    public BlockPos j = null;
    public vj_ k = null;
    public boolean m = false;
    public double n = 0.0;
    public double o = 0.0;
    public LivingEntity p = null;
    private HashMap q = new HashMap();
    private final int[] r = new int[10];
    private int s = 0;
    private HashMap t = new HashMap();
    private HashMap u = new HashMap();
    private final int[] v = new int[10];
    private int w = 0;
    public BlockPos x = null;
    private static final long y = 35750629501545L;
    private static final Map B = new HashMap(13);

    public oA(long l, int n, lK lK2) {
        this.a = lK2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        Object var9_6 = null;
        Object var9_7 = null;
        block20: {
            block19: {
                block17: {
                    block18: {
                        block16: {
                            var2_2 = (Long)var1_1[0];
                            v0 = var2_2 = oA.y ^ var2_2;
                            var4_3 = v0 ^ 84975482613375L;
                            var6_4 = v0 ^ 90796464190869L;
                            var8_5 = StringDecryptor.a("r", (long)-1891339240245981559L, (long)var2_2);
                            v1 = this;
                            if (var8_5 != false) break block16;
                            {
                                if (true) { // pseudo catch (ConcurrentModificationException v2)
                                    throw StringDecryptor.a("r", (Object)v2, (long)-1923077172923732032L, (long)var2_2);
                                }
                                // pseudo: try [egrp 1[TRYBLOCK] [3 : 51->79)] {
lbl15:
                                // 1 sources

                                if (v1.a.K.a().booleanValue()) {
                                }
                                // pseudo: GOTO lbl25
                            }
lbl_1000:
                            // 1 sources

                            {
                                if (true) { // pseudo catch (ConcurrentModificationException v3)
                                    throw StringDecryptor.a("r", (Object)v3, (long)-1923077172923732032L, (long)var2_2);
                                }
                                // pseudo: try [egrp 2[TRYBLOCK] [6 : 79->128)] {
lbl21:
                                // 1 sources

                                this.b = 20.0f / Mth.clamp(uY.d(new Object[0]), 10.0f, 20.0f);
                                v4 /* !! */  = var8_5;
                                if (var2_2 < 0L) break block17;
                                if (!v4 /* !! */ ) break block18;
lbl25:
                                // 2 sources

                                v1 = this;
                            }
lbl27:
                            // 1 sources

                            if (true) { // pseudo catch (ConcurrentModificationException v5)
                                throw StringDecryptor.a("r", (Object)v5, (long)-1923077172923732032L, (long)var2_2);
                            }
                        }
                        v1.b = 1.0f;
                    }
                    try {
                        // pseudo: v4 /* !! */  = this.q.entrySet().removeIf((Predicate<Map.Entry>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$update$0(java.util.Map$Entry ), (Ljava/util/Map$Entry;)Z)());
                    }
                    catch (ConcurrentModificationException var9_6) {
                        // empty catch block
                    }
                }
                try {
                    // pseudo: this.t.entrySet().removeIf((Predicate<Map.Entry>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$update$1(java.util.Map$Entry ), (Ljava/util/Map$Entry;)Z)((oA)this));
                }
                catch (ConcurrentModificationException var9_7) {
                    // empty catch block
                }
                try {
                    v6 = this;
                    if (var8_5 != false) break block19;
                }
                catch (ConcurrentModificationException v7) {
                    try {
                        throw StringDecryptor.a("r", (Object)v7, (long)-1923077172923732032L, (long)var2_2);
                    }
                    catch (ConcurrentModificationException v8) {
                        throw StringDecryptor.a("r", (Object)v8, (long)-1923077172923732032L, (long)var2_2);
                    }
                }
                {
                    v9 = new Object[1];
                    v9[0] = var4_3;
                    v10 = new Object[2];
                    v10[1] = (double)(StringDecryptor.a("\u00fd", (Object)this, (Object)v9, (long)-1765430146302573422L, (long)var2_2) * 3.0f);
                    v10[0] = var6_4;
                    if (!v6.i.a(v10)) break block20;
                }
                v6 = this;
            }
            v6.j = null;
        }
    }

    public void b(Object[] objectArray) {
        block4: {
            long l = (Long)objectArray[0];
            BlockPos blockPos = (BlockPos)objectArray[1];
            l = y ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)7310627560012385853L, (long)l);
            try {
                int n;
                block5: {
                    long l10 = (Long)this.t.remove(blockPos);
                    this.u.remove(blockPos);
                    n = (int)(System.currentTimeMillis() - l10);
                    if (callSite != false) break block4;
                    if (n <= 0) break block5;
                    return;
                }
                this.v[this.w % this.v.length] = n;
                ++this.w;
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    public void c(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        int n = (Integer)objectArray[1];
        try {
            this.t.putIfAbsent(blockPos, System.currentTimeMillis());
            this.u.putIfAbsent(blockPos, n);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] objectArray) {
        block18: {
            boolean bl;
            block17: {
                long l;
                block16: {
                    l = (Long)objectArray[0];
                    BlockPos blockPos = (BlockPos)objectArray[1];
                    l = y ^ l;
                    CallSite callSite = StringDecryptor.a("r", (long)7524047926963285564L, (long)l);
                    try {
                        long l10 = (Long)this.q.remove(blockPos);
                        int n = (int)(System.currentTimeMillis() - l10);
                        if (callSite != false) {
                            if (n > 0) {
                                return;
                            }
                            this.r[this.s % this.r.length] = n;
                            ++this.s;
                        }
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                    bl = blockPos.equals(this.j);
                    if (callSite == false) break block17;
                    try {
                        if (!bl) break block16;
                    }
                    catch (Exception exception) {
                        throw exception;
                    }
                    catch (Exception exception) {
                        throw exception;
                    }
                    this.j = null;
                }
                if (l <= 0L) break block18;
                long l11 = this.e - 0L;
                bl = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
            }
            if (bl) {
                float f;
                this.c[this.d % this.c.length] = f = (float)(System.currentTimeMillis() - this.e);
                ++this.d;
            }
            this.e = System.currentTimeMillis();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e(Object[] objectArray) {
        boolean bl;
        BlockPos blockPos;
        long l;
        block7: {
            l = (Long)objectArray[0];
            blockPos = (BlockPos)objectArray[1];
            l = y ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-4407343190386431588L, (long)l);
            this.a.ah.q.putIfAbsent(blockPos, System.currentTimeMillis());
            CallSite callSite2 = callSite;
            try {
                bl = this.a.L.a();
                if (callSite2 != false) break block7;
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                try {
                    throw StringDecryptor.a("r", (Object)concurrentModificationException, (long)-4442027236218779435L, (long)l);
                }
                catch (ConcurrentModificationException concurrentModificationException2) {
                    throw StringDecryptor.a("r", (Object)concurrentModificationException2, (long)-4442027236218779435L, (long)l);
                }
            }
            {
                if (!bl) return;
            }
            bl = blockPos.equals(this.j);
        }
        try {
            if (bl) return;
            this.j = blockPos;
            this.i.a(new Object[0]);
            return;
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw StringDecryptor.a("r", (Object)concurrentModificationException, (long)-4442027236218779435L, (long)l);
        }
    }
    // removed duplicate method

    public void f(Object[] objectArray) {
        vj_ vj_2 = (vj_)objectArray[0];
        double d = (Double)objectArray[1];
        double d9 = (Double)objectArray[2];
        LivingEntity livingEntity = (LivingEntity)objectArray[3];
        this.k = vj_2;
        this.n = d;
        this.o = d9;
        this.p = livingEntity;
    }

    public void g(Object[] objectArray) {
        this.f = null;
        this.g = null;
    }

    public void h(Object[] objectArray) {
        this.k = null;
        this.m = false;
        this.n = 0.0;
        this.o = 0.0;
        this.p = null;
    }

    public void i(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = y ^ l;
        StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)3428614302437501045L, (long)l);
        StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)3421594187980407650L, (long)l);
    }

    public void j(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n10 = (Integer)objectArray[1];
        int n11 = (Integer)objectArray[2];
        long l = ((long)n << 32 | (long)n10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ y;
        long l10 = l ^ 0x5260317EA63L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5986381196551225744L, (long)l);
        this.e = 0L;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method
    // removed duplicate method
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method
    // removed duplicate method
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
    private /* synthetic */ boolean lambda$update$1(Map.Entry entry) {
        long l;
        block22: {
            block23: {
                block24: {
                    boolean bl;
                    Entity entity;
                    long l10 = y ^ 0x369D08742F94L;
                    int n = oz_.b();
                    try {
                        long l11 = System.currentTimeMillis() - (Long)entry.getValue() - 1000L;
                        l = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                        if (n != 0) break block22;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        try {
                            throw oA.a((Exception)concurrentModificationException);
                        }
                        catch (ConcurrentModificationException concurrentModificationException2) {
                            try {
                                throw oA.a((Exception)concurrentModificationException2);
                            }
                            catch (ConcurrentModificationException concurrentModificationException3) {
                                throw oA.a((Exception)concurrentModificationException3);
                            }
                        }
                    }
                    {
                        if (l <= 0) break block23;
                        if (this.a.F.e.a() != aC.Strict) break block24;
                    }
                    Integer n10 = (Integer)this.u.remove(entry.getKey());
                    try {
                        if (n10 == null) break block24;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw oA.a((Exception)concurrentModificationException);
                    }
                    Entity entity2 = oA.l.level.getEntity(n10);
                    try {
                        entity = entity2;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        try {
                            throw oA.a((Exception)concurrentModificationException);
                        }
                        catch (ConcurrentModificationException concurrentModificationException4) {
                            try {
                                throw oA.a((Exception)concurrentModificationException4);
                            }
                            catch (ConcurrentModificationException concurrentModificationException5) {
                                try {
                                    throw oA.a((Exception)concurrentModificationException5);
                                }
                                catch (ConcurrentModificationException concurrentModificationException6) {
                                    throw oA.a((Exception)concurrentModificationException6);
                                }
                            }
                        }
                    }
                    {
                        if (entity == null) break block24;
                        bl = entity2 instanceof EndCrystal;
                    }
                    if (bl) {
                        ((IEndCrystalEntity)((Object)entity2)).setAbandoned();
                    }
                }
                this.u.remove(entry.getKey());
                return true;
            }
            l = 0;
        }
        return (boolean)l;
    }

    private static /* synthetic */ boolean lambda$update$0(Map.Entry entry) {
        long l;
        block2: {
            block3: {
                long l10 = y ^ 0x41EA4F40203EL;
                int n = oz_.c();
                try {
                    long l11 = System.currentTimeMillis() - (Long)entry.getValue() - 1000L;
                    l = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                    if (n == 0) break block2;
                    if (l <= 0) break block3;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw oA.a((Exception)concurrentModificationException);
                }
                l = 1;
                break block2;
            }
            l = 0;
        }
        return (boolean)l;
    }
}

