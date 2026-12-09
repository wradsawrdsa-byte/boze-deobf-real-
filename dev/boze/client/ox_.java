/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.FloatOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.Option;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.a__;
import dev.boze.client.dx_;
import dev.boze.client.gH;
import dev.boze.client.gS;
import dev.boze.client.gT;
import dev.boze.client.j3;
import dev.boze.client.lK;
import dev.boze.client.oz_;
import dev.boze.client.p4;
import dev.boze.client.q6;
import dev.boze.client.qX;
import dev.boze.client.qx_;
import dev.boze.client.rY;
import dev.boze.client.rt_;
import dev.boze.client.t2;
import dev.boze.client.t6;
import dev.boze.client.tV;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ox_
implements MinecraftAccess,
j3 {
    private final lK a;
    public final BooleanOption b;
    public final rt_ c;
    public final qX d;
    private final BooleanOption e;
    private final p4 f;
    private final BooleanOption g;
    private final DoubleOption h;
    private final BooleanOption i;
    private final BooleanOption j;
    private final BooleanOption k;
    private final FloatOption m;
    private final FloatOption n;
    public final rY o;
    public AABB p;
    public double q;
    public AABB r;
    public AABB s;
    public final Timer t;
    public Vec3 u;
    private static final long v = 62834138347253L;
    private static final Map y = new HashMap(13);

    public ox_(lK lK2, long l) {
        long l10 = l = v ^ l;
        long l11 = l10 ^ 0x5FE830D73A0AL;
        long l12 = l10 ^ 0x2B6BF90E18B5L;
        long l13 = l10 ^ 0x2BE1ADE4EC0AL;
        this.b = new BooleanOption("Render", true, "Render placements");
        this.c = new rt_("Color", qx_.i, "Color for placements");
        this.d = new qX();
        this.e = new BooleanOption("DamageRender", false, "Render damage");
        this.f = new p4();
        this.g = new BooleanOption("Interpolate", true, "Interpolate renders");
        this.h = new DoubleOption("Speed", 1.0, 0.01, 1.0, 0.01, "Interpolation speed", l13, this.g);
        this.i = new BooleanOption("Proportional", false, l12, "Interpolate proportional to distance", (Option)this.g);
        this.j = new BooleanOption("Shrink", false, "Shrink render size");
        this.k = new BooleanOption("Fade", false, "Fade render opacity");
        this.m = new FloatOption("MinTicks", 10.0f, 0.0f, 20.0f, 0.5f, "Min ticks for shrinking/facing", () -> {
            boolean bl;
            long l = v ^ 0x33269EE1C761L;
            int n = oz_.c();
            try {
                bl = this.j.a();
                if (n == 0) return bl;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    try {
                        throw new RuntimeException(matchException2);
                    }
                    catch (MatchException matchException3) {
                        throw new RuntimeException(matchException3);
                    }
                }
            }
            {
                if (bl) return true;
                if (this.k.a() == false) return false;
            }
            return true;
        });
        this.n = new FloatOption("Duration", 10.0f, 1.0f, 20.0f, 0.5f, "Shrinking/fading duration in ticks", () -> {
            boolean bl;
            long l = v ^ 0x7E60BEDB9C17L;
            int n = oz_.b();
            try {
                bl = this.j.a();
                if (n != 0) return bl;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    try {
                        throw new RuntimeException(matchException2);
                    }
                    catch (MatchException matchException3) {
                        throw new RuntimeException(matchException3);
                    }
                }
            }
            {
                if (bl) return true;
                if (this.k.a() == false) return false;
            }
            return true;
        });
        this.o = new rY("Render", "Render settings", new Option[]{this.b, this.c, this.d.a, this.e, this.f.a, this.f.b, this.f.c, this.f.d, this.f.e, this.g, this.h, this.i, this.j, this.k, this.m, this.n}, l11);
        this.p = null;
        this.q = 0.0;
        this.r = null;
        this.s = null;
        this.t = new Timer();
        this.u = null;
        this.a = lK2;
        this.f.a.d(new Object[]{this.e::a});
    }

    public void a(Object[] objectArray) {
        this.r = null;
        this.p = null;
        this.s = null;
        this.u = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gH var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object[] v13 = new Object[0];
        Object v14 = null;
        Object v15 = null;
        Object[] v16 = new Object[0];
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_6 = null;
        Object var11_7 = null;
        Object var12_8 = null;
        Object var13_9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block44: {
            block45: {
                v0 = var2_2 = ox_.v ^ 23904415846325L;
                var4_3 = v0 ^ 80664249214568L;
                var6_4 = v0 ^ 56386676764453L;
                var8_5 = v0 ^ 47060553806130L;
                var10_6 = oz_.c();
                try {
                    v1 = new Object[3];
                    v1[2] = false;
                    v1[1] = a__.Sequential;
                    v1[0] = var4_3;
                    if (var1_1.b(v1)) {
                        return;
                    }
                }
                catch (MatchException v2) {
                    throw new RuntimeException(v2);
                }
                try {
                    v3 = this.b.a();
                }
                catch (MatchException v4) {
                    throw new RuntimeException(v4);
                }
                try {
                    if (v3) {
                    }
                    // pseudo: GOTO lbl134
                }
                catch (MatchException v5) {
                    try {
                        throw new RuntimeException(v5);
                    }
                    catch (MatchException v6) {
                        try {
                            throw new RuntimeException(v6);
                        }
                        catch (MatchException v7) {
                            try {
                                throw new RuntimeException(v7);
                            }
                            catch (MatchException v8) {
                                try {
                                    throw new RuntimeException(v8);
                                }
                                catch (MatchException v9) {
                                    try {
                                        throw new RuntimeException(v9);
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
                                                throw new RuntimeException(v12);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                {
                    if (this.p == null) { /* pseudo: GOTO lbl134 */ }
                }
                v13 = new Object[2];
                v13[1] = 1000.0;
                v13[0] = var6_4;
                if (this.t.a(v13)) { /* pseudo: GOTO lbl134 */ }
                this.s = this.r;
                if (this.r != null && this.g.a().booleanValue()) { /* pseudo: GOTO lbl_1000 */ }
                try {
                    this.r = this.p;
                }
                catch (MatchException v14) {
                    try {
                        throw new RuntimeException(v14);
                    }
                    catch (MatchException v15) {
                        throw new RuntimeException(v15);
                    }
                }
lbl_1000:
                // 1 sources

                {
                    if (this.r.getCenter().equals(this.p.getCenter())) break block44;
                }
                v16 = new Object[3];
                v16[2] = var8_5;
                v16[1] = this.p.getCenter();
                v16[0] = this.r.getCenter();
                var11_7 = t6.b(v16);
                var12_8 = Vec3.directionFromRotation(var11_7[1], var11_7[0]).scale(this.h.a(new Object[0]));
                var13_9 = this.r.getCenter().distanceTo(this.p.getCenter());
                try {
                    if (!this.i.a().booleanValue()) break block45;
                }
                catch (MatchException v17) {
                    throw new RuntimeException(v17);
                }
                var12_8 = var12_8.scale(var13_9);
            }
            try {
                this.r = var12_8.length() >= var13_9 ? this.p : this.r.move(var12_8);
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
        try {
            v20 = this.s;
        }
        catch (MatchException v21) {
            throw new RuntimeException(v21);
        }
        if (v20 != null) return;
        try {
            this.s = this.r;
            return;
lbl134:
            // 3 sources

            this.r = null;
            v22 = this;
        }
        catch (MatchException v23) {
            throw new RuntimeException(v23);
        }
        v22.s = null;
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
        Object[] v14 = new Object[0];
        Object[] v15 = new Object[0];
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
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object[] v30 = new Object[0];
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object[] v39 = new Object[0];
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object[] v42 = new Object[0];
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        Object v48 = null;
        Object v49 = null;
        Object v5 = null;
        Object v50 = null;
        Object v51 = null;
        Object v52 = null;
        Object[] v53 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        long var10_6 = 0L;
        Object var12_7 = null;
        Object var13_8 = null;
        Object var14_10 = null;
        Object var14_11 = null;
        Object var14_9 = null;
        Object var15_12 = null;
        Object var15_13 = null;
        Object var16_14 = null;
        Object var16_15 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block89: {
            block92: {
                block91: {
                    block90: {
                        block93: {
                            block88: {
                                v0 = var2_2 = ox_.v ^ 54630290217156L;
                                var4_3 = v0 ^ 6000202342735L;
                                var6_4 = v0 ^ 85320730398863L;
                                var8_5 = v0 ^ 110252657249992L;
                                var10_6 = v0 ^ 25678517598292L;
                                var12_7 = oz_.b();
                                try {
                                    v1 = lK.z;
                                }
                                catch (MatchException v2) {
                                    try {
                                        throw new RuntimeException(v2);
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
                                                    try {
                                                        throw new RuntimeException(v6);
                                                    }
                                                    catch (MatchException v7) {
                                                        try {
                                                            throw new RuntimeException(v7);
                                                        }
                                                        catch (MatchException v8) {
                                                            throw new RuntimeException(v8);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                {
                                    if (!v1) break block88;
                                    v9 = new Object[2];
                                    v9[1] = 500.0;
                                    v9[0] = var10_6;
                                    if (this.t.a(v9) || this.u == null || ox_.l.options.getCameraType().isFirstPerson()) break block88;
                                }
                                var13_8 = ox_.l.player.getEyePosition();
                                var14_9 = this.u.subtract((Vec3)var13_8).normalize();
                                try {
                                    v10 = var14_9;
                                    v11 = this.a;
                                }
                                catch (MatchException v12) {
                                    try {
                                        throw new RuntimeException(v12);
                                    }
                                    catch (MatchException v13) {
                                        throw new RuntimeException(v13);
                                    }
                                }
                                {
                                    var15_12 = v10.scale(v11.C.a(new Object[0]) == RotationMode.Grim ? 3.0 : (double)this.a.F.b.a(new Object[0]).floatValue());
                                }
                                var16_14 = var14_9.scale(this.a.G.b.a(new Object[0]).floatValue());
                                v14 = new Object[8];
                                v14[7] = var4_3;
                                v14[6] = qx_.h;
                                v14[5] = var13_8.z + var16_14.z;
                                v14[4] = var13_8.y + var16_14.y;
                                v14[3] = var13_8.x + var16_14.x;
                                v14[2] = var13_8.z;
                                v14[1] = var13_8.y;
                                v14[0] = var13_8.x;
                                var1_1.d.n(v14);
                                v15 = new Object[8];
                                v15[7] = var4_3;
                                v15[6] = qx_.f;
                                v15[5] = var13_8.z + var15_12.z;
                                v15[4] = var13_8.y + var15_12.y;
                                v15[3] = var13_8.x + var15_12.x;
                                v15[2] = var13_8.z;
                                v15[1] = var13_8.y;
                                v15[0] = var13_8.x;
                                var1_1.d.n(v15);
                            }
                            try {
                                v16 = this.b.a();
                            }
                            catch (MatchException v17) {
                                throw new RuntimeException(v17);
                            }
                            if (!v16) break block89;
                            try {
                                v18 = this.r;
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
                                        throw new RuntimeException(v21);
                                    }
                                }
                            }
                            {
                                if (v18 == null) break block89;
                                if (this.s == null) break block89;
                            }
                            try {
                                v22 = this.t;
                                v23 = this;
                            }
                            catch (MatchException v24) {
                                try {
                                    throw new RuntimeException(v24);
                                }
                                catch (MatchException v25) {
                                    try {
                                        throw new RuntimeException(v25);
                                    }
                                    catch (MatchException v26) {
                                        try {
                                            throw new RuntimeException(v26);
                                        }
                                        catch (MatchException v27) {
                                            throw new RuntimeException(v27);
                                        }
                                    }
                                }
                            }
                            {
                                if (v23.j.a().booleanValue()) { /* pseudo: GOTO lbl_1000 */ }
                                v28 = this;
                            }
                            if (v28.k.a().booleanValue()) lbl_1000:
                            // 2 sources

                            {
                                v29 = (this.m.a(new Object[0]).floatValue() + this.n.a(new Object[0]).floatValue()) * 50.0f;
                            } else {
                                v29 = 1000.0;
                            }
                            try {
                                v30 = new Object[2];
                                v30[1] = v29;
                                v30[0] = var10_6;
                                if (v22.a(v30)) break block89;
                            }
                            catch (MatchException v31) {
                                try {
                                    throw new RuntimeException(v31);
                                }
                                catch (MatchException v32) {
                                    try {
                                        throw new RuntimeException(v32);
                                    }
                                    catch (MatchException v33) {
                                        try {
                                            throw new RuntimeException(v33);
                                        }
                                        catch (MatchException v34) {
                                            try {
                                                throw new RuntimeException(v34);
                                            }
                                            catch (MatchException v35) {
                                                try {
                                                    throw new RuntimeException(v35);
                                                }
                                                catch (MatchException v36) {
                                                    try {
                                                        throw new RuntimeException(v36);
                                                    }
                                                    catch (MatchException v37) {
                                                        try {
                                                            throw new RuntimeException(v37);
                                                        }
                                                        catch (MatchException v38) {
                                                            throw new RuntimeException(v38);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            if (this.a.ah.k != null || this.j.a().booleanValue() || this.k.a().booleanValue()) break block93;
                            v39 = new Object[1];
                            v39[0] = var8_5;
                            if (!StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)3069159344923502180L, (long)var2_2).a(v39)) break block89;
                        }
                        try {
                            v40 = this.g.a();
                        }
                        catch (MatchException v41) {
                            throw new RuntimeException(v41);
                        }
                        if (!v40) { /* pseudo: GOTO lbl232 */ }
                        v42 = new Object[3];
                        v42[2] = (double)var1_1.e;
                        v42[1] = this.r;
                        v42[0] = this.s;
                        var13_8 = t2.a(v42);
                        try {
                            break block90;
lbl232:
                            // 1 sources

                            v43 = this;
                        }
                        catch (MatchException v44) {
                            throw new RuntimeException(v44);
                        }
                        var13_8 = v43.p;
                    }
                    try {
                        v45 = this;
                    }
                    catch (MatchException v46) {
                        try {
                            throw new RuntimeException(v46);
                        }
                        catch (MatchException v47) {
                            throw new RuntimeException(v47);
                        }
                    }
                    {
                        if (!v45.j.a().booleanValue()) break block91;
                    }
                    var14_10 = this.t.b(new Object[0]);
                    try {
                        if (!((float)var14_10 >= this.m.a(new Object[0]).floatValue() * 50.0f)) break block91;
                    }
                    catch (MatchException v48) {
                        throw new RuntimeException(v48);
                    }
                    var16_15 = ((float)var14_10 - this.m.a(new Object[0]).floatValue() * 50.0f) / (this.n.a(new Object[0]).floatValue() * 50.0f);
                    var13_8 = var13_8.inflate(var16_15 * -0.5);
                }
                var14_11 = 1.0f;
                try {
                    v49 = this;
                }
                catch (MatchException v50) {
                    try {
                        throw new RuntimeException(v50);
                    }
                    catch (MatchException v51) {
                        throw new RuntimeException(v51);
                    }
                }
                {
                    if (!v49.k.a().booleanValue()) break block92;
                }
                v52 = this;
                var15_13 = v52.t.b(new Object[0]);
                if ((float)var15_13 >= this.m.a(new Object[0]).floatValue() * 50.0f) {
                    var14_11 = 1.0f - ((float)var15_13 - this.m.a(new Object[0]).floatValue() * 50.0f) / (this.n.a(new Object[0]).floatValue() * 50.0f);
                }
            }
            v53 = new Object[10];
            v53[9] = Float.valueOf(var14_11);
            v53[8] = 0;
            v53[7] = Float.valueOf(0.0f);
            v53[6] = dx_.Full;
            v53[5] = Float.valueOf(this.c.a((Object[])new Object[0]).d);
            v53[4] = var6_4;
            v53[3] = Float.valueOf(this.c.a((Object[])new Object[0]).c);
            v53[2] = this.c.a((Object[])new Object[0]).b;
            v53[1] = var13_8;
            v53[0] = var1_1;
            this.d.n(v53);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gS var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object[] v17 = new Object[0];
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object[] v26 = new Object[0];
        Object v27 = null;
        Object v28 = null;
        Object[] v29 = new Object[0];
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object[] v32 = new Object[0];
        Object[] v33 = new Object[0];
        Object v34 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        Object var12_7 = null;
        Object var13_8 = null;
        Object var14_9 = null;
        Object var15_10 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block61: {
            block60: {
                v0 = var2_2 = ox_.v ^ 123197136775012L;
                var4_3 = v0 ^ 5990672325603L;
                var6_4 = v0 ^ 41668579520872L;
                var8_5 = v0 ^ 27023504273906L;
                var10_6 = v0 ^ 95628326766580L;
                var12_7 = oz_.c();
                try {
                    v1 = this.b.a();
                }
                catch (MatchException v2) {
                    try {
                        throw new RuntimeException(v2);
                    }
                    catch (MatchException v3) {
                        try {
                            throw new RuntimeException(v3);
                        }
                        catch (MatchException v4) {
                            throw new RuntimeException(v4);
                        }
                    }
                }
                {
                    if (v1 == false) return;
                    if (this.e.a() == false) return;
                }
                try {
                    v5 = this.r;
                }
                catch (MatchException v6) {
                    try {
                        throw new RuntimeException(v6);
                    }
                    catch (MatchException v7) {
                        try {
                            throw new RuntimeException(v7);
                        }
                        catch (MatchException v8) {
                            throw new RuntimeException(v8);
                        }
                    }
                }
                {
                    if (v5 == null) return;
                    if (this.s == null) return;
                }
                try {
                    v9 = this.t;
                    v10 = this;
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
                            try {
                                throw new RuntimeException(v13);
                            }
                            catch (MatchException v14) {
                                throw new RuntimeException(v14);
                            }
                        }
                    }
                }
                {
                    if (v10.j.a().booleanValue()) { /* pseudo: GOTO lbl_1000 */ }
                    v15 = this;
                }
                if (v15.k.a().booleanValue()) lbl_1000:
                // 2 sources

                {
                    v16 = (this.m.a(new Object[0]).floatValue() + this.n.a(new Object[0]).floatValue()) * 50.0f;
                } else {
                    v16 = 1000.0;
                }
                try {
                    v17 = new Object[2];
                    v17[1] = v16;
                    v17[0] = var10_6;
                    if (v9.a(v17) != false) return;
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
                                    try {
                                        throw new RuntimeException(v22);
                                    }
                                    catch (MatchException v23) {
                                        try {
                                            throw new RuntimeException(v23);
                                        }
                                        catch (MatchException v24) {
                                            try {
                                                throw new RuntimeException(v24);
                                            }
                                            catch (MatchException v25) {
                                                throw new RuntimeException(v25);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                {
                    if (this.a.ah.k != null) break block60;
                }
                if (!this.j.a().booleanValue()) {
                    if (!this.k.a().booleanValue()) {
                        v26 = new Object[1];
                        v26[0] = var6_4;
                        if (StringDecryptor.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-3082826600658134588L, (long)var2_2).a(v26) == false) return;
                    }
                }
            }
            try {
                v27 = this.g.a();
            }
            catch (MatchException v28) {
                throw new RuntimeException(v28);
            }
            if (!v27) { /* pseudo: GOTO lbl149 */ }
            v29 = new Object[3];
            v29[2] = (double)var1_1.e;
            v29[1] = this.r;
            v29[0] = this.s;
            var13_8 = t2.a(v29);
            try {
                break block61;
lbl149:
                // 1 sources

                v30 = this;
            }
            catch (MatchException v31) {
                throw new RuntimeException(v31);
            }
            var13_8 = v30.p;
        }
        var14_9 = new Vector3d(var13_8.getCenter().toVector3f());
        v32 = new Object[3];
        v32[2] = var4_3;
        v32[1] = this.f;
        v32[0] = var14_9;
        var15_10 = tV.a(v32);
        try {
            if (var15_10 == false) return;
            v33 = new Object[3];
            v33[2] = var8_5;
            v33[1] = this.q;
            v33[0] = var14_9;
            this.b(v33);
            return;
        }
        catch (MatchException v34) {
            throw new RuntimeException(v34);
        }
    }

    private void b(Object[] objectArray) {
        Vector3d vector3d = (Vector3d)objectArray[0];
        double d = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = l = v ^ l;
        long l11 = l10 ^ 0x622BAF409FB7L;
        long l12 = l10 ^ 0x348876D4318FL;
        long l13 = l10 ^ 0x3930A2F8673L;
        long l14 = l10 ^ 0x3258BD6F1030L;
        long l15 = l10 ^ 0x7D567CFDE5A1L;
        long l16 = l10 ^ 0xB981298C65BL;
        tV.b(new Object[]{vector3d});
        String string = String.format("%.1f", d);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l14;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l16;
        objectArray3[0] = 1.5;
        q6.a(objectArray2).k(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l14;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = string;
        objectArray5[0] = l12;
        double d9 = q6.a(objectArray4).f(objectArray5) / 2.0;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l14;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l14;
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l11;
        Object[] objectArray9 = new Object[5];
        objectArray9[4] = l15;
        objectArray9[3] = qx_.a;
        objectArray9[2] = -(q6.a(objectArray7).h(objectArray8) / 2.0);
        objectArray9[1] = -d9;
        objectArray9[0] = string;
        q6.a(objectArray6).j(objectArray9);
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l14;
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l13;
        q6.a(objectArray10).n(objectArray11);
        tV.e(new Object[0]);
    }

    @Override
    // removed duplicate method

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

