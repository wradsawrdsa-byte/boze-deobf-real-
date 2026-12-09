/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.o2;
import dev.boze.client.o8;
import dev.boze.client.o_;
import dev.boze.client.vA;
import dev.boze.client.vD;
import dev.boze.client.vt_;
import dev.boze.client.vu_;
import dev.boze.client.vv_;
import dev.boze.client.vw_;
import dev.boze.client.vx_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class o3 {
    private static final ExecutorService a;
    private Future b;
    private vt_ c;
    private static final long d;
    private static final Map g;

    public vt_ a(Object[] objectArray) {
        return this.c;
    }

    // removed duplicate method

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        block5: {
            o3 o32;
            block6: {
                long l = (Long)objectArray[0];
                l = d ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)-362521770283312692L, (long)l);
                try {
                    o32 = this;
                    if (callSite == false) break block5;
                }
                catch (IllegalStateException illegalStateException) {
                    try {
                        throw StringDecryptor.a("r", (Object)illegalStateException, (long)-311594771933695010L, (long)l);
                    }
                    catch (IllegalStateException illegalStateException2) {
                        throw StringDecryptor.a("r", (Object)illegalStateException2, (long)-311594771933695010L, (long)l);
                    }
                }
                {
                    if (o32.b == null) break block6;
                }
                this.b.cancel(true);
            }
            this.b = null;
            o32 = this;
        }
        o32.c = null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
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

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int c(Object[] var0) {
        Object[] v0 = new Object[0];
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object[] v8 = new Object[0];
        Object v9 = null;
        Object var10_2 = null;
        long var11_7 = 0L;
        Object var13_10 = null;
        Object var14_8 = null;
        Object var16_9 = null;
        double var1_3 = 0.0;
        double var3_4 = 0.0;
        long var5_5 = 0L;
        double var7_6 = 0.0;
        Object var9_1 = null;
        var9_1 = (vx_)var0[0];
        var10_2 = (vx_)var0[1];
        var1_3 = (Double)var0[2];
        var3_4 = (Double)var0[3];
        var5_5 = (Long)var0[4];
        var7_6 = (Double)var0[5];
        var11_7 = (var5_5 = o3.d ^ var5_5) ^ 66259049085731L;
        var14_8 = Math.max(0.5, 0.25 * var1_3 + 0.01);
        var16_9 = 0;
        var13_10 = StringDecryptor.a("r", (long)5983660938024874046L, (long)var5_5);
        block8: while (true) {
            block10: {
                block11: {
                    block12: {
                        v0 = new Object[2];
                        v0[1] = var7_6;
                        v0[0] = 0;
                        if (var16_9 > StringDecryptor.a("r", (Object)v0, (long)5790601718225246298L, (long)var5_5)) { /* pseudo: GOTO lbl61 */ }
                        v1 = var9_1;
                        if (var5_5 <= 0L) break block10;
                        v2 = var10_2;
                        if (var13_10 == false) break block11;
                        try {
                            cfr_temp_0 = StringDecryptor.a("\u00fd", (Object)v1, (Object)v2, (long)5884006081453977016L, (long)var5_5) - var14_8;
                            v3 = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 < 0 ? -1 : 1);
                        }
                        catch (IllegalStateException v4) {
                            throw StringDecryptor.a("r", (Object)v4, (long)5935416112315718188L, (long)var5_5);
                        }
                        if (v3 > 0) break block12;
                        return (int)Math.ceil((double)var16_9 * Math.max(1.0, Math.min(50.0, var7_6)) / 50.0);
                        {
                            if (true) { // pseudo catch (IllegalStateException v5)
                                try {
                                    throw StringDecryptor.a("r", (Object)v5, (long)5935416112315718188L, (long)var5_5);
                                }
                                catch (IllegalStateException v6) {
                                    throw StringDecryptor.a("r", (Object)v6, (long)5935416112315718188L, (long)var5_5);
                                }
                            }
                        }
                    }
                    v7 = var9_1;
                    v2 = var10_2;
                }
                v8 = new Object[6];
                v8[5] = var7_6;
                v8[4] = var11_7;
                v8[3] = var3_4;
                v8[2] = var1_3;
                v8[1] = v2;
                v8[0] = v7;
                v1 = StringDecryptor.a("r", (Object)v8, (long)5861899256780212872L, (long)var5_5);
            }
            var9_1 = v1;
            ++var16_9;
            v9 /* !! */  = (int)var13_10;
            do {
                if (v9 /* !! */  != 0) continue block8;
lbl61:
                // 2 sources

                v9 /* !! */  = 6732;
            } while (var5_5 < 0L);
            break;
        }
        return 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ boolean lambda$timing$0(vt_ vt_2, vx_ vx_3, o_ o_2, Map map, vD vD2, boolean bl, Map map2, boolean[] blArray, vx_ vx_4, vx_ vx_5, int n, int n10) {
        block76: {
            boolean bl2;
            block75: {
                o_ o_3;
                long l;
                long l10;
                long l11;
                block73: {
                    block74: {
                        int n11;
                        block72: {
                            long l12;
                            block70: {
                                block71: {
                                    o_ o_4;
                                    vt_ vt_3;
                                    boolean bl3;
                                    block69: {
                                        int n12;
                                        boolean bl4;
                                        int n13;
                                        block68: {
                                            long l13;
                                            vw_ vw_3;
                                            block66: {
                                                block77: {
                                                    block67: {
                                                        o_ o_5;
                                                        vx_ vx_6;
                                                        long l14;
                                                        long l15 = l14 = d ^ 0x6ECEDDE33A1CL;
                                                        l11 = l15 ^ 0x642D29396BFFL;
                                                        l10 = l15 ^ 0x66E533039AD3L;
                                                        boolean bl5 = vx_.b();
                                                        try {
                                                            vx_6 = vt_2.p() ? vx_4 : vx_3;
                                                        }
                                                        catch (IllegalStateException illegalStateException) {
                                                            throw o3.a((Exception)illegalStateException);
                                                        }
                                                        vx_ vx_7 = vx_6;
                                                        vw_3 = new vw_(vx_7, vx_5);
                                                        l13 = 0L;
                                                        try {
                                                            o_5 = o_2;
                                                        }
                                                        catch (IllegalStateException illegalStateException) {
                                                            try {
                                                                throw o3.a((Exception)illegalStateException);
                                                            }
                                                            catch (IllegalStateException illegalStateException2) {
                                                                try {
                                                                    throw o3.a((Exception)illegalStateException2);
                                                                }
                                                                catch (IllegalStateException illegalStateException3) {
                                                                    try {
                                                                        throw o3.a((Exception)illegalStateException3);
                                                                    }
                                                                    catch (IllegalStateException illegalStateException4) {
                                                                        throw o3.a((Exception)illegalStateException4);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        {
                                                            if (o_5 == null) break block66;
                                                            if (!map.containsKey(vw_3)) break block67;
                                                        }
                                                        ++o_2.D;
                                                        break block77;
                                                    }
                                                    ++o_2.C;
                                                }
                                                l13 = System.nanoTime();
                                            }
                                            vt_ vt_4 = vt_2;
                                            vD vD3 = vD2;
                                            n13 = map.computeIfAbsent(vw_3, vw_2 -> {
                                                long l = d ^ 0x2DF633948EA5L;
                                                long l10 = l ^ 0x22548EF2D9ACL;
                                                Object[] objectArray = new Object[6];
                                                objectArray[5] = vt_4.s();
                                                objectArray[4] = l10;
                                                objectArray[3] = vt_4.r();
                                                objectArray[2] = vD3.a7();
                                                objectArray[1] = vw_2.am();
                                                objectArray[0] = vw_2.al();
                                                return o3.c(objectArray);
                                            });
                                            try {
                                                if (o_2 == null) break block68;
                                            }
                                            catch (IllegalStateException illegalStateException) {
                                                throw o3.a((Exception)illegalStateException);
                                            }
                                            o_2.E += System.nanoTime() - l13;
                                        }
                                        try {
                                            bl4 = vt_2.p();
                                        }
                                        catch (IllegalStateException illegalStateException) {
                                            try {
                                                throw o3.a((Exception)illegalStateException);
                                            }
                                            catch (IllegalStateException illegalStateException5) {
                                                throw o3.a((Exception)illegalStateException5);
                                            }
                                        }
                                        {
                                            n12 = bl4 ? n13 : vt_2.t() + n13;
                                        }
                                        try {
                                            if (n12 <= n) break block69;
                                        }
                                        catch (IllegalStateException illegalStateException) {
                                            try {
                                                throw o3.a((Exception)illegalStateException);
                                            }
                                            catch (IllegalStateException illegalStateException6) {
                                                throw o3.a((Exception)illegalStateException6);
                                            }
                                        }
                                        {
                                            if (o_2 == null) return false;
                                        }
                                        ++o_2.F;
                                        return false;
                                    }
                                    try {
                                        bl3 = bl;
                                    }
                                    catch (IllegalStateException illegalStateException) {
                                        try {
                                            throw o3.a((Exception)illegalStateException);
                                        }
                                        catch (IllegalStateException illegalStateException7) {
                                            try {
                                                throw o3.a((Exception)illegalStateException7);
                                            }
                                            catch (IllegalStateException illegalStateException8) {
                                                try {
                                                    throw o3.a((Exception)illegalStateException8);
                                                }
                                                catch (IllegalStateException illegalStateException9) {
                                                    throw o3.a((Exception)illegalStateException9);
                                                }
                                            }
                                        }
                                    }
                                    {
                                        if (!bl3) return true;
                                        vt_3 = vt_2;
                                    }
                                    if (vt_3.v().isEmpty()) {
                                        try {
                                            if (vt_2.w() == null) {
                                                return true;
                                            }
                                        }
                                        catch (IllegalStateException illegalStateException) {
                                            throw o3.a((Exception)illegalStateException);
                                        }
                                    }
                                    l12 = 0L;
                                    try {
                                        o_4 = o_2;
                                    }
                                    catch (IllegalStateException illegalStateException) {
                                        try {
                                            throw o3.a((Exception)illegalStateException);
                                        }
                                        catch (IllegalStateException illegalStateException10) {
                                            try {
                                                throw o3.a((Exception)illegalStateException10);
                                            }
                                            catch (IllegalStateException illegalStateException11) {
                                                throw o3.a((Exception)illegalStateException11);
                                            }
                                        }
                                    }
                                    {
                                        if (o_4 == null) break block70;
                                        if (map2.containsKey(vx_4)) break block71;
                                    }
                                    ++o_2.G;
                                }
                                l12 = System.nanoTime();
                            }
                            n11 = map2.computeIfAbsent(vx_4, vx_2 -> {
                                long l = d ^ 0x6D3D7FDA5D22L;
                                long l10 = l ^ 0x5246B3D53B07L;
                                Object[] objectArray = new Object[3];
                                objectArray[2] = vx_2;
                                objectArray[1] = l10;
                                objectArray[0] = vt_2;
                                return o3.a(objectArray);
                            });
                            try {
                                if (o_2 == null) break block72;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw o3.a((Exception)illegalStateException);
                            }
                            o_2.H += System.nanoTime() - l12;
                        }
                        try {
                            if (n11 > n10) break block73;
                        }
                        catch (IllegalStateException illegalStateException) {
                            try {
                                throw o3.a((Exception)illegalStateException);
                            }
                            catch (IllegalStateException illegalStateException12) {
                                throw o3.a((Exception)illegalStateException12);
                            }
                        }
                        {
                            if (o_2 == null) break block74;
                        }
                        ++o_2.K;
                    }
                    blArray[0] = true;
                    return false;
                }
                Vec3 vec3 = vD2.aX().add(vD2.aY().scale(n));
                Object[] objectArray = new Object[3];
                objectArray[2] = vD2.aY();
                objectArray[1] = l10;
                objectArray[0] = vx_5;
                Vec3 vec32 = vec3.add(o2.b(objectArray).scale(n10 - vD2.aW() - n - 1));
                try {
                    l = o_2 != null ? System.nanoTime() : 0L;
                }
                catch (IllegalStateException illegalStateException) {
                    throw o3.a((Exception)illegalStateException);
                }
                long l16 = l;
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = l11;
                objectArray2[2] = vec32;
                objectArray2[1] = vec3;
                objectArray2[0] = vt_2;
                bl2 = o3.a(objectArray2);
                try {
                    o_3 = o_2;
                }
                catch (IllegalStateException illegalStateException) {
                    try {
                        throw o3.a((Exception)illegalStateException);
                    }
                    catch (IllegalStateException illegalStateException13) {
                        throw o3.a((Exception)illegalStateException13);
                    }
                }
                {
                    if (o_3 == null) break block75;
                }
                ++o_2.I;
                o_2.J += System.nanoTime() - l16;
            }
            try {
                if (!bl2) {
                    return true;
                }
            }
            catch (IllegalStateException illegalStateException) {
                throw o3.a((Exception)illegalStateException);
            }
            try {
                if (o_2 == null) break block76;
            }
            catch (IllegalStateException illegalStateException) {
                throw o3.a((Exception)illegalStateException);
            }
            ++o_2.K;
        }
        blArray[0] = true;
        return false;
    }

    static {
        d = 61372363920023L;
        g = new HashMap(13);
        a = Executors.newSingleThreadExecutor(Thread.ofPlatform().daemon().name("Boze-PearlCatch").factory());
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n10 = byArray.length;
        char[] cArray = new char[n10];
        for (int i = 0; i < n10; ++i) {
            char c;
            int n11 = 0xFF & byArray[i];
            if (n11 < 192) {
                cArray[n++] = (char)n11;
                continue;
            }
            if (n11 < 224) {
                c = (char)((char)(n11 & 0x1F) << 6);
                n11 = byArray[++i];
                c = (char)(c | (char)(n11 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n10 - 2) continue;
            c = (char)((char)(n11 & 0xF) << 12);
            n11 = byArray[++i];
            c = (char)(c | (char)(n11 & 0x3F) << 6);
            n11 = byArray[++i];
            c = (char)(c | (char)(n11 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

