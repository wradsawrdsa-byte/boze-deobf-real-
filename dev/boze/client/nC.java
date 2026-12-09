/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.PostPlayerTickEvent;
import dev.boze.client.Timer;
import dev.boze.client.c5;
import dev.boze.client.di_;
import dev.boze.client.g1;
import dev.boze.client.gT;
import dev.boze.client.nY;
import dev.boze.client.qX;
import dev.boze.client.qr_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.phys.Vec3;

public class nC
extends Module {
    public static final nC x;
    public ConcurrentHashMap y;
    public CopyOnWriteArrayList z;
    public final BooleanOption A;
    private final IntOption B;
    private final ModeOption C;
    private final IntOption D;
    private final FloatOption E;
    private final rt_ F;
    private final BooleanOption G;
    private final BooleanOption H;
    private int I;
    private final Timer J;
    private static final long K;
    private static final Map N;

    public nC() {
        long l;
        long l10 = l = K ^ 0x69255BEA29EAL;
        long l11 = l10 ^ 0x1127FC72EBC2L;
        long l12 = l10 ^ 0x27D6CA8E4071L;
        long l13 = l10 ^ 0x4CF2AEF95C21L;
        super("Breadcrumbs", "Draws a line where you've walked", ModuleCategory.Render, l13);
        this.y = new ConcurrentHashMap();
        this.z = new CopyOnWriteArrayList();
        this.A = new BooleanOption("OnlyRender", false, "Keep rendering but stop adding breadcrumbs");
        this.B = new IntOption("Delay", 0, 0, 20, 1, "Delay for adding breadcrumb vertices");
        this.C = new ModeOption("Limit", c5.Length, "Limit for breadcrumbs");
        this.D = new IntOption("MaxVertices", 20000, 1000, 100000, 1000, "Maximum amount of breadcrumb vertices", () -> {
            boolean bl;
            long l = K ^ 0x390F94735AC4L;
            try {
                bl = this.C.a() == c5.Length;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.C, l11);
        this.E = new FloatOption("FadeTime", 1.0f, 0.1f, 10.0f, 0.1f, "Fade time for breadcrumb vertices", () -> {
            boolean bl;
            long l = K ^ 0x6E0384D431F2L;
            try {
                bl = this.C.a() == c5.Fade;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, l12, this.C);
        this.F = new rt_("Color", qx_.j, "Color for breadcrumbs line");
        this.G = new BooleanOption("MapColors", false, "Map changing colors to line progress not time", () -> this.F.a((Object[])new Object[0]).b instanceof qr_);
        this.H = new BooleanOption("Shader", false, "Apply line bloom effect\nThickness in Shader module controls bloom strength\n");
        this.I = 0;
        this.J = new Timer();
        this.F.o = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PostPlayerTickEvent var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object[] v14 = new Object[0];
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object[] v7 = new Object[0];
        Object v8 = null;
        Object v9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        Object var9_6 = null;
        block55: {
            block54: {
                block53: {
                    block52: {
                        v0 = var2_2 = nC.K ^ 21502826141448L;
                        var4_3 = v0 ^ 103692060046698L;
                        var6_4 = v0 ^ 110408327292177L;
                        var8_5 = di_.b();
                        try {
                            if (this.A.a().booleanValue()) {
                                return;
                            }
                        }
                        catch (MatchException v1) {
                            throw new RuntimeException(v1);
                        }
                        try {
                            try {
                                if (this.z.isEmpty()) break block52;
                            }
                            catch (MatchException v2) {
                                throw new RuntimeException(v2);
                            }
                        }
                        catch (MatchException v3) {
                            try {
                                throw new RuntimeException(v3);
                            }
                            catch (MatchException v4) {
                                try {
                                    throw new RuntimeException(v4);
                                }
                                catch (MatchException v5) {
                                    try {
                                        throw new RuntimeException(v5);
                                    }
                                    catch (MatchException v6) {
                                        throw new RuntimeException(v6);
                                    }
                                }
                            }
                        }
                        {
                            if (var1_1.a.position().equals(this.z.get(this.z.size() - 1)) != false) return;
                        }
                    }
                    if (this.I <= this.B.a(new Object[0])) break block55;
                    var9_6 = var1_1.a.position();
                    try {
                        v7 = new Object[1];
                        v7[0] = var6_4;
                        if (!this.a(v7)) break block53;
                    }
                    catch (MatchException v8) {
                        throw new RuntimeException(v8);
                    }
                    var9_6 = var9_6.multiply(8.0, 1.0, 8.0);
                }
                try {
                    try {
                        if (this.z.isEmpty()) break block54;
                    }
                    catch (MatchException v9) {
                        throw new RuntimeException(v9);
                    }
                }
                catch (MatchException v10) {
                    try {
                        throw new RuntimeException(v10);
                    }
                    catch (MatchException v11) {
                        try {
                            throw new RuntimeException(v11);
                        }
                        catch (MatchException v12) {
                            try {
                                throw new RuntimeException(v12);
                            }
                            catch (MatchException v13) {
                                throw new RuntimeException(v13);
                            }
                        }
                    }
                }
                {
                    cfr_temp_0 = var9_6.distanceTo((Vec3)this.z.get(this.z.size() - 1)) - 64.0;
                    if ((cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1)) <= 0) break block54;
                }
                v14 = new Object[2];
                v14[1] = 1500.0;
                v14[0] = var4_3;
                if (!this.J.a(v14)) {
                    return;
                }
            }
            this.z.add(var9_6);
            try {
                this.J.a(new Object[0]);
                v15 = this.C.a();
                v16 = c5.Length;
            }
            catch (MatchException v17) {
                try {
                    throw new RuntimeException(v17);
                }
                catch (MatchException v18) {
                    try {
                        throw new RuntimeException(v18);
                    }
                    catch (MatchException v19) {
                        try {
                            throw new RuntimeException(v19);
                        }
                        catch (MatchException v20) {
                            try {
                                throw new RuntimeException(v20);
                            }
                            catch (MatchException v21) {
                                try {
                                    throw new RuntimeException(v21);
                                }
                                catch (MatchException v22) {
                                    throw new RuntimeException(v22);
                                }
                            }
                        }
                    }
                }
            }
            {
                if (v15 != v16) { /* pseudo: GOTO lbl_1000 */ }
                // pseudo: if (this.z.size() < this.D.a((Object[])new Object[0]).intValue()) goto lbl140
            }
lbl_1000:
            // 1 sources

            {
                this.z.remove(0);
                this.z.remove(1);
            }
lbl140:
            // 2 sources

            break block55;
lbl_1000:
            // 1 sources

            {
                v23 = this.C.a();
            }
            try {
                if (v23 == c5.Fade) {
                    this.y.put(var9_6, System.currentTimeMillis());
                }
            }
            catch (MatchException v24) {
                throw new RuntimeException(v24);
            }
        }
        ++this.I;
    }

    @EventHandler
    public void a(g1 g12) {
        this.z.clear();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gT var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object[] v20 = new Object[0];
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object[] v25 = new Object[0];
        Object[] v26 = new Object[0];
        Object[] v27 = new Object[0];
        Object[] v28 = new Object[0];
        Object[] v29 = new Object[0];
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object[] v33 = new Object[0];
        Object[] v34 = new Object[0];
        Object[] v35 = new Object[0];
        Object[] v36 = new Object[0];
        Object v37 = null;
        Object v38 = null;
        Object[] v39 = new Object[0];
        Object v4 = null;
        Object v40 = null;
        Object[] v5 = new Object[0];
        Object[] v6 = new Object[0];
        Object[] v7 = new Object[0];
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        long var20_11 = 0L;
        long var22_12 = 0L;
        Object var24_13 = null;
        Object var25_14 = null;
        Object var26_15 = null;
        Object var27_16 = null;
        Object var28_17 = null;
        Object var29_18 = null;
        long var2_2 = 0L;
        Object var30_19 = null;
        Object var30_20 = null;
        Object var31_21 = null;
        Object var32_22 = null;
        Object var32_23 = null;
        Object var33_24 = null;
        Object var34_25 = null;
        Object var35_26 = null;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block53: {
            v0 = var2_2 = nC.K ^ 45379485748070L;
            var4_3 = v0 ^ 71025131449130L;
            var6_4 = v0 ^ 27186240638305L;
            var8_5 = v0 ^ 130473339760671L;
            var10_6 = v0 ^ 14744872592699L;
            var12_7 = v0 ^ 52420879624170L;
            var14_8 = v0 ^ 106623091096110L;
            var16_9 = v0 ^ 125066639212874L;
            var18_10 = v0 ^ 18539737295043L;
            var20_11 = v0 ^ 49023934636643L;
            var22_12 = v0 ^ 104046812756351L;
            var24_13 = di_.c();
            try {
                if (this.z.isEmpty()) {
                    return;
                }
            }
            catch (MatchException v1) {
                throw new RuntimeException(v1);
            }
            var25_14 = var1_1.d;
            var26_15 = null;
            try {
                v2 = this.H.a();
            }
            catch (MatchException v3) {
                try {
                    throw new RuntimeException(v3);
                }
                catch (MatchException v4) {
                    throw new RuntimeException(v4);
                }
            }
            {
                if (!v2) break block53;
            }
            v5 = new Object[2];
            v5[1] = var16_9;
            v5[0] = (int)nY.x.I.a(new Object[0]);
            qX.e(v5);
            v6 = new Object[1];
            v6[0] = var14_8;
            var26_15 = qX.a(v6);
        }
        var27_16 = 0;
        while (true) {
            block56: {
                block57: {
                    block54: {
                        if (var27_16 >= this.z.size() - 1) {
                            v7 = new Object[2];
                            v7[1] = var12_7;
                            v7[0] = var1_1.b;
                            var25_14.c(v7);
                            return;
                        }
                        var28_17 = (Vec3)this.z.get(var27_16);
                        var29_18 = (Vec3)this.z.get(var27_16 + 1);
                        try {
                            try {
                                v8 = this;
                            }
                            catch (MatchException v9) {
                                throw new RuntimeException(v9);
                            }
                        }
                        catch (MatchException v10) {
                            try {
                                throw new RuntimeException(v10);
                            }
                            catch (MatchException v11) {
                                try {
                                    throw new RuntimeException(v11);
                                }
                                catch (MatchException v12) {
                                    try {
                                        throw new RuntimeException(v12);
                                    }
                                    catch (MatchException v13) {
                                        throw new RuntimeException(v13);
                                    }
                                }
                            }
                        }
                        {
                            if (v8.C.a() != c5.Fade) break block54;
                            v14 = this.y.containsKey(var28_17);
                        }
                        if (v14) {
                            block55: {
                                try {
                                    if (this.y.containsKey(var29_18)) break block55;
                                    break block56;
                                }
                                catch (MatchException v15) {
                                    throw new RuntimeException(v15);
                                }
                            }
                            var30_19 = System.currentTimeMillis() - (Long)this.y.get(var28_17);
                            try {
                                cfr_temp_0 = var30_19 - this.E.a(new Object[0]).floatValue() * 1000.0f;
                                v16 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                            }
                            catch (MatchException v17) {
                                try {
                                    throw new RuntimeException(v17);
                                }
                                catch (MatchException v18) {
                                    try {
                                        throw new RuntimeException(v18);
                                    }
                                    catch (MatchException v19) {
                                        throw new RuntimeException(v19);
                                    }
                                }
                            }
                            {
                                if (v16 < 0) break block54;
                            }
                            this.z.remove(var28_17);
                            this.y.remove(var28_17);
                        }
                        break block56;
                    }
                    try {
                        v20 = new Object[1];
                        v20[0] = var22_12;
                        v21 = this.a(v20);
                    }
                    catch (MatchException v22) {
                        throw new RuntimeException(v22);
                    }
                    if (v21) {
                        var28_17 = var28_17.multiply(0.125, 1.0, 0.125);
                        var29_18 = var29_18.multiply(0.125, 1.0, 0.125);
                    }
                    var30_20 = this.F.a(new Object[0]);
                    try {
                        if (this.G.a().booleanValue()) {
                        }
                        // pseudo: GOTO lbl247
                    }
                    catch (MatchException v23) {
                        throw new RuntimeException(v23);
                    }
                    var32_22 = var30_20.b;
                    try {
                        if (var32_22 instanceof qr_) {
                        }
                        // pseudo: GOTO lbl247
                    }
                    catch (MatchException v24) {
                        throw new RuntimeException(v24);
                    }
                    var31_21 = (qr_)var32_22;
                    var32_23 = (float)var27_16 * (var31_21.g * 2.5f) / (float)(this.z.size() - 1) % 1.0f;
                    var33_24 = (float)(var27_16 + 1) * (var31_21.g * 2.5f) / (float)(this.z.size() - 1) % 1.0f;
                    v25 = new Object[2];
                    v25[1] = var20_11;
                    v25[0] = Float.valueOf(var32_23);
                    var34_25 = var31_21.b(v25);
                    v26 = new Object[2];
                    v26[1] = var20_11;
                    v26[0] = Float.valueOf(var33_24);
                    var35_26 = var31_21.b(v26);
                    try {
                        v27 = new Object[1];
                        v27[0] = var6_4;
                        var25_14.a(v27);
                        v28 = new Object[1];
                        v28[0] = var10_6;
                        var25_14.b.h(v28);
                        v29 = new Object[12];
                        v29[11] = Float.valueOf(var30_20.c);
                        v29[10] = Float.valueOf(var30_20.c);
                        v29[9] = var35_26;
                        v29[8] = var34_25;
                        v29[7] = var29_18.z;
                        v29[6] = var29_18.y;
                        v29[5] = var29_18.x;
                        v29[4] = var18_10;
                        v29[3] = var28_17.z;
                        v29[2] = var28_17.y;
                        v29[1] = var28_17.x;
                        v29[0] = var25_14.b;
                        var25_14.w(v29);
                        v30 = var26_15;
                    }
                    catch (MatchException v31) {
                        try {
                            throw new RuntimeException(v31);
                        }
                        catch (MatchException v32) {
                            throw new RuntimeException(v32);
                        }
                    }
                    {
                        if (v30 == null) break block57;
                    }
                    v33 = new Object[1];
                    v33[0] = var6_4;
                    var26_15.a(v33);
                    v34 = new Object[1];
                    v34[0] = var10_6;
                    var26_15.b.h(v34);
                    v35 = new Object[12];
                    v35[11] = Float.valueOf(var30_20.c);
                    v35[10] = Float.valueOf(var30_20.c);
                    v35[9] = var35_26;
                    v35[8] = var34_25;
                    v35[7] = var29_18.z;
                    v35[6] = var29_18.y;
                    v35[5] = var29_18.x;
                    v35[4] = var18_10;
                    v35[3] = var28_17.z;
                    v35[2] = var28_17.y;
                    v35[1] = var28_17.x;
                    v35[0] = var26_15.b;
                    var26_15.w(v35);
                }
                try {
                    break block56;
lbl247:
                    // 2 sources

                    v36 = new Object[8];
                    v36[7] = var8_5;
                    v36[6] = var30_20;
                    v36[5] = var29_18.z;
                    v36[4] = var29_18.y;
                    v36[3] = var29_18.x;
                    v36[2] = var28_17.z;
                    v36[1] = var28_17.y;
                    v36[0] = var28_17.x;
                    var25_14.n(v36);
                }
                catch (MatchException v37) {
                    throw new RuntimeException(v37);
                }
                try {
                    try {
                        if (var26_15 == null) break block56;
                    }
                    catch (MatchException v38) {
                        throw new RuntimeException(v38);
                    }
                    v39 = new Object[10];
                    v39[9] = Float.valueOf(var30_20.c);
                    v39[8] = Float.valueOf(var30_20.c);
                    v39[7] = var30_20.b;
                    v39[6] = var29_18.z;
                    v39[5] = var4_3;
                    v39[4] = var29_18.y;
                    v39[3] = var29_18.x;
                    v39[2] = var28_17.z;
                    v39[1] = var28_17.y;
                    v39[0] = var28_17.x;
                    var26_15.p(v39);
                }
                catch (MatchException v40) {
                    throw new RuntimeException(v40);
                }
            }
            ++var27_16;
        }
    }

    private boolean a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return nC.l.level.dimension().identifier().getPath().equals("<UNRESOLVED_ZKM_STRING:dev/boze/client/nC.a>");
    }

    static {
        K = 90231485805575L;
        N = new HashMap(13);
        x = new nC();
    }

    private static String b(byte[] byArray) {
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

