/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.ChatUtility;
import dev.boze.client.DoubleOption;
import dev.boze.client.ElytraFlyHandler;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.PostPlayerTickEvent;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.TravelEvent;
import dev.boze.client.ct_;
import dev.boze.client.hc_;
import dev.boze.client.na_;
import dev.boze.client.r1;
import dev.boze.client.t0;
import dev.boze.client.tb_;
import dev.boze.client.tm_;
import dev.boze.client.uZ;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Items;

public class ElytraFly
extends Module {
    public static final ElytraFly x;
    private final BooleanOption y;
    private final BooleanOption z;
    private final IntOption A;
    private final BooleanOption B;
    public final DoubleOption C;
    public final DoubleOption D;
    private final BooleanOption E;
    private final FloatOption F;
    private final FloatOption G;
    private final FloatOption H;
    public final ElytraFlyHandler I;
    private float J;
    private int K;
    private float L;
    private final Timer M;
    private int N;
    private final Timer O;
    private boolean P;
    private static final long Q;
    private static final Map T;

    public ElytraFly() {
        long l;
        long l10 = l = Q ^ 0x149EC0DC5509L;
        long l11 = l10 ^ 0x5C9A782E3C4BL;
        long l12 = l10 ^ 0x1EDF5A1DE75BL;
        long l13 = l10 ^ 0x35ED82E3E656L;
        int n = (int)(l13 >>> 32);
        int n10 = (int)(l13 << 32 >>> 48);
        int n11 = (int)(l13 << 48 >>> 48);
        super("ElytraBoost", "ElytraFly alternative for stricter servers", ModuleCategory.Movement, l12);
        this.y = new BooleanOption("AutoTakeoff", false, "Take off automatically");
        this.z = new BooleanOption("UseTimer", true, l11, "Use timer while taking off", (Option)this.y);
        this.A = new IntOption(n, (short)n10, "Delay", 5, (char)n11, 0, 20, 1, "Tick delay for taking off", this.y);
        this.B = new BooleanOption("AutoBoost", false, "Automatically boost even when not holding W");
        this.C = new DoubleOption("Factor", 1.0, 0.0, 10.0, 0.1, "Boost factor");
        this.D = new DoubleOption("MaxSpeed", 1.8, 0.1, 10.0, 0.1, "Max speed");
        this.E = new BooleanOption("YControl", false, "Control Y level with keys, not mouse\nUseful for AFK flight in Overworld/End\nAutoBoost is highly recommended for this\n");
        this.F = new FloatOption("UpSpeed", 1.0f, 0.1f, 3.0f, 0.1f, "Upwards speed", this.E::a);
        this.G = new FloatOption("DownSpeed", 1.0f, 0.1f, 3.0f, 0.1f, "Downwards speed", this.E::a);
        this.H = new FloatOption("Glide", 0.5f, 0.0f, 5.0f, 0.1f, "Glide speed\nAt higher values, makes you go down over time\nIn exchange for higher cruise speed\n", this.E::a);
        this.I = new ElytraFlyHandler(this);
        this.J = -420.0f;
        this.K = -1;
        this.L = -420.0f;
        this.M = new Timer();
        this.N = 0;
        this.O = new Timer();
        this.P = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block19: {
            long l = (Long)objectArray[0];
            long l10 = l;
            long l11 = l10 ^ 0x6DC56EF633CEL;
            long l12 = l10 ^ 0x381B8E4619D2L;
            CallSite callSite = StringDecryptor.a("r", (long)-452416080885410232L, (long)l);
            if (callSite != null) {
                block17: {
                    boolean bl;
                    block18: {
                        try {
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l11;
                            if (!r1.a(objectArray2)) break block17;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        bl = ElytraFly.l.player.onGround();
                        if (l <= 0L) break block18;
                        if (!bl) break block17;
                        if (l <= 0L) break block19;
                        ElytraFly elytraFly = this;
                        bl = elytraFly.y.a();
                    }
                    if (bl) {
                        ElytraFly.l.player.jumpFromGround();
                    }
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l12;
                StringDecryptor.a("\u00fd", (Object)this.I, (Object)objectArray3, (long)-289836012006219540L, (long)l);
            }
        }
    }

    @Override
    public void l() {
        long l = Q ^ 0x907ED0A721EL;
        long l10 = l ^ 0x1F21F70CD984L;
        Object[] objectArray = new Object[2];
        objectArray[1] = this;
        objectArray[0] = l10;
        uZ.b(objectArray);
        this.N = 0;
        this.I.b(new Object[0]);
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
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v11 = null;
        Object[] v12 = new Object[0];
        Object v13 = null;
        Object[] v14 = new Object[0];
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object[] v21 = new Object[0];
        Object v22 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object[] v7 = new Object[0];
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        Object var14_8 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block34: {
            block33: {
                block32: {
                    v0 = var2_2 = ElytraFly.Q ^ 10015027557838L;
                    var4_3 = v0 ^ 34350413274708L;
                    var6_4 = v0 ^ 44873933408840L;
                    var8_5 = v0 ^ 107257094140581L;
                    var10_6 = v0 ^ 137502948876372L;
                    var12_7 = v0 ^ 35499302484248L;
                    var14_8 = ct_.b();
                    try {
                        v1 = new Object[1];
                        v1[0] = var6_4;
                        if (!r1.a(v1)) {
                            return;
                        }
                    }
                    catch (MatchException v2) {
                        throw new RuntimeException(v2);
                    }
                    try {
                        v3 = this.I.b;
                    }
                    catch (MatchException v4) {
                        throw new RuntimeException(v4);
                    }
                    try {
                        if (v3) break block32;
                        v5 = this.I;
                    }
                    catch (MatchException v6) {
                        throw new RuntimeException(v6);
                    }
                    v7 = new Object[1];
                    v7[0] = var10_6;
                    v5.a(v7);
                }
                try {
                    v8 = ElytraFly.l.player;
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
                            throw new RuntimeException(v11);
                        }
                    }
                }
                {
                    if (v8.getItemBySlot(EquipmentSlot.CHEST).getItem() == Items.ELYTRA) break block33;
                    v12 = new Object[1];
                    v12[0] = var8_5;
                    // pseudo: if (na_.a((Object[])v12)) goto lbl51
                }
lbl50:
                // 1 sources

                return;
            }
            try {
                try {
                    if (ElytraFly.l.player.isFallFlying() == false) return;
                }
                catch (MatchException v13) {
                    throw new RuntimeException(v13);
                }
                v14 = new Object[2];
                v14[1] = this;
                v14[0] = var4_3;
                uZ.b(v14);
                v15 = this.B.a();
            }
            catch (MatchException v16) {
                throw new RuntimeException(v16);
            }
            try {
                try {
                    if (v15) break block34;
                }
                catch (MatchException v17) {
                    throw new RuntimeException(v17);
                }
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
                        throw new RuntimeException(v20);
                    }
                }
            }
            {
                if (ElytraFly.l.options.keyUp.isDown() == false) return;
            }
        }
        try {
            if (ElytraFly.l.player.isUsingItem() != false) return;
            v21 = new Object[1];
            v21[0] = var12_7;
            this.I.c(v21);
            return;
        }
        catch (MatchException v22) {
            throw new RuntimeException(v22);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RotationEvent rotationEvent) {
        block8: {
            ElytraFly elytraFly;
            long l = Q ^ 0x4B5BE294E7ACL;
            String string = ct_.b();
            try {
                if (rotationEvent.a(new Object[0]) == RotationMode.Grim) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                elytraFly = this;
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
                if (elytraFly.J == -420.0f) break block8;
            }
            rotationEvent.f = this.J;
            rotationEvent.a(new Object[0]);
            this.J = -420.0f;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=35)
    public void a(TravelEvent var1_1) {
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
        Object[] v29 = new Object[0];
        Object v3 = null;
        Object[] v30 = new Object[0];
        Object[] v31 = new Object[0];
        Object[] v32 = new Object[0];
        Object v33 = null;
        Object[] v4 = new Object[0];
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        Object var16_9 = null;
        Object var17_10 = null;
        Object var18_11 = null;
        Object var20_12 = null;
        Object var21_13 = null;
        Object var21_14 = null;
        Object var22_15 = null;
        Object var23_16 = null;
        Object var23_17 = null;
        Object var24_18 = null;
        Object var25_19 = null;
        Object var26_20 = null;
        Object var28_21 = null;
        Object var29_22 = null;
        long var2_2 = 0L;
        Object var30_23 = null;
        Object var31_24 = null;
        Object var32_25 = null;
        Object var33_26 = null;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block53: {
            block52: {
                v0 = var2_2 = ElytraFly.Q ^ 101795773336217L;
                var4_3 = v0 ^ 13192054843491L;
                var6_4 = v0 ^ 137846507468063L;
                var8_5 = v0 ^ 858351013468L;
                var10_6 = v0 ^ 51222972346371L;
                var12_7 = v0 ^ 123516755360960L;
                var14_8 = v0 ^ 70604194705044L;
                var16_9 = ct_.b();
                try {
                    v1 = this.E.a();
                }
                catch (MatchException v2) {
                    try {
                        throw new RuntimeException(v2);
                    }
                    catch (MatchException v3) {
                        throw new RuntimeException(v3);
                    }
                }
                {
                    if (v1 == false) return;
                }
                v4 = new Object[1];
                v4[0] = var6_4;
                try {
                    try {
                        if (r1.a(v4) == false) return;
                    }
                    catch (MatchException v5) {
                        throw new RuntimeException(v5);
                    }
                    v6 = ElytraFly.l.player.isFallFlying();
                }
                catch (MatchException v7) {
                    throw new RuntimeException(v7);
                }
                try {
                    if (!v6) {
                        return;
                    }
                }
                catch (MatchException v8) {
                    throw new RuntimeException(v8);
                }
                try {
                    try {
                        if (this.K != ElytraFly.l.player.tickCount) break block52;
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
                        throw new RuntimeException(v11);
                    }
                }
                {
                    cfr_temp_0 = this.L - -420.0f;
                    v12 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                }
                try {
                    if (v12 != false) {
                        var1_1.e = this.L;
                        var1_1.a(new Object[0]);
                        this.J = this.L;
                        return;
                    }
                }
                catch (MatchException v13) {
                    throw new RuntimeException(v13);
                }
            }
            var17_10 = 0.0f;
            var18_11 = 1.7976931348623157E308;
            v14 = new Object[1];
            v14[0] = var10_6;
            var20_12 = tb_.b(v14);
            for (var21_13 = -10.0f; var21_13 <= 10.0f; var21_13 += 0.1f) {
                var22_15 = ElytraFly.l.player.getDeltaMovement();
                for (var23_16 = 0; var23_16 < 40; ++var23_16) {
                    v15 = new Object[5];
                    v15[4] = var4_3;
                    v15[3] = var20_12;
                    v15[2] = Float.valueOf(var21_13);
                    v15[1] = Float.valueOf(ElytraFly.l.player.getYRot());
                    v15[0] = var22_15;
                    var22_15 = t0.a(v15);
                    try {
                        continue;
                    }
                    catch (MatchException v16) {
                        throw new RuntimeException(v16);
                    }
                }
                try {
                    if (!(Math.abs(var22_15.y) < var18_11)) continue;
                }
                catch (MatchException v17) {
                    throw new RuntimeException(v17);
                }
                var17_10 = var21_13;
                var18_11 = Math.abs(var22_15.y);
            }
            var17_10 += this.H.a(new Object[0]).floatValue();
            try {
                if (ElytraFly.l.options.keyShift.isDown()) {
                }
                // pseudo: GOTO lbl126
            }
            catch (MatchException v18) {
                throw new RuntimeException(v18);
            }
            var17_10 = 25.0f * this.G.a(new Object[0]).floatValue();
            try {
                break block53;
lbl126:
                // 1 sources

                v19 = ElytraFly.l.options.keyUp.isDown();
            }
            catch (MatchException v20) {
                throw new RuntimeException(v20);
            }
            try {
                try {
                    if (!v19) { /* pseudo: GOTO lbl153 */ }
                }
                catch (MatchException v21) {
                    throw new RuntimeException(v21);
                }
            }
            catch (MatchException v22) {
                try {
                    throw new RuntimeException(v22);
                }
                catch (MatchException v23) {
                    throw new RuntimeException(v23);
                }
            }
            {
                if (!this.B.a().booleanValue()) { /* pseudo: GOTO lbl153 */ }
            }
            var17_10 += 5.0f * this.G.a(new Object[0]).floatValue();
            try {
                break block53;
lbl153:
                // 2 sources

                v24 = ElytraFly.l.options.keyDown.isDown();
            }
            catch (MatchException v25) {
                throw new RuntimeException(v25);
            }
            try {
                if (v24) {
                }
                // pseudo: GOTO lbl170
            }
            catch (MatchException v26) {
                throw new RuntimeException(v26);
            }
            var17_10 -= 5.0f * this.F.a(new Object[0]).floatValue();
            try {
                break block53;
lbl170:
                // 1 sources

                v27 = ElytraFly.l.options.keyJump.isDown();
            }
            catch (MatchException v28) {
                throw new RuntimeException(v28);
            }
            if (v27) {
                var17_10 = -25.0f * this.F.a(new Object[0]).floatValue();
            }
        }
        var21_14 = new hc_(ElytraFly.l.player);
        var22_15 = new hc_(ElytraFly.l.player.getYRot(), var17_10);
        v29 = new Object[2];
        v29[1] = 1.0;
        v29[0] = var22_15;
        v30 = new Object[1];
        v30[0] = var8_5;
        var22_15 = var21_14.f(v29).b(v30);
        var23_17 = var22_15.h(new Object[]{var21_14});
        v31 = new Object[2];
        v31[1] = var23_17;
        v31[0] = var12_7;
        var24_18 = hc_.a(v31);
        var25_19 = var23_17;
        var26_20 = 3.4028234663852886E38;
        var28_21 = var24_18;
        var29_22 = var28_21.length;
        var30_23 = 0;
        while (true) {
            block54: {
                if (var30_23 >= var29_22) {
                    var1_1.e = var25_19.b(new Object[0]);
                    var1_1.a(new Object[0]);
                    this.J = var25_19.b(new Object[0]);
                    this.K = ElytraFly.l.player.tickCount;
                    this.L = var25_19.b(new Object[0]);
                    return;
                }
                var31_24 = var28_21[var30_23];
                v32 = new Object[3];
                v32[2] = var31_24;
                v32[1] = var21_14;
                v32[0] = var14_8;
                var32_25 = hc_.l(v32);
                var33_26 = var32_25.a(new Object[0]).distanceTo(var22_15.a(new Object[0]));
                try {
                    if (!(var33_26 < var26_20)) break block54;
                }
                catch (MatchException v33) {
                    throw new RuntimeException(v33);
                }
                var25_19 = var32_25;
                var26_20 = var33_26;
            }
            ++var30_23;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            long l10 = (l = Q ^ l) ^ 0x56588B2604FBL;
            CallSite callSite = StringDecryptor.a("r", (long)8128950496045702975L, (long)l);
            boolean bl = this.P;
            if (callSite != null) {
                try {
                    if (!bl) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.P = false;
                bl = true;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = bl;
            objectArray2[0] = l10;
            tm_.b(objectArray2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        int n;
        CallSite callSite;
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        block57: {
            l13 = (Long)objectArray[0];
            long l14 = l13 = Q ^ l13;
            long l15 = l14 ^ 0x11FCBD162B6AL;
            long l16 = l14 ^ 0x2EE3477C2BF9L;
            l12 = l14 ^ 0x522232571318L;
            l11 = l14 ^ 0x4EF1D16A9528L;
            l10 = l14 ^ 0x52612E07B117L;
            l = l14 ^ 0x7610E66903B0L;
            callSite = StringDecryptor.a("r", (long)-2225677885341528340L, (long)l13);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l15;
            Object object = r1.a(objectArray2);
            if (callSite != null) {
                if (!object) {
                    return;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l16;
                object = tm_.b(objectArray3);
            }
            if (callSite != null) {
                if (object) {
                    return;
                }
                object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-2166890487993808784L, (long)l13);
            }
            if (callSite != null) {
                try {
                    if (!object) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = this.y.a();
            }
            if (callSite != null) {
                try {
                    if (!object) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = ElytraFly.l.player.isFallFlying();
            }
            if (callSite != null) {
                try {
                    if (object) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = ElytraFly.l.player.onGround();
            }
            if (callSite != null) {
                try {
                    if (object) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Minecraft minecraft = ElytraFly.l;
                object = minecraft.level.noCollision(ElytraFly.l.player.getBoundingBox().move(0.0, -1.09, 0.0));
            }
            if (!object) return;
            if (ElytraFly.l.player.getItemBySlot(EquipmentSlot.CHEST).getItem() != Items.ELYTRA) return;
            try {
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = 2500.0;
                objectArray4[0] = l10;
                n = this.O.a(objectArray4);
                if (callSite == null) break block57;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (n == 0) {
                return;
            }
            n = this.z.a().booleanValue();
        }
        if (callSite != null) {
            block58: {
                try {
                    if (n == 0) break block58;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray5 = new Object[4];
                objectArray5[3] = l12;
                objectArray5[2] = 0.125;
                objectArray5[1] = 12;
                objectArray5[0] = this;
                uZ.a(objectArray5);
            }
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = (double)(this.A.a(new Object[0]) * 50);
            objectArray6[0] = l10;
            n = this.M.a(objectArray6) ? 1 : 0;
        }
        if (callSite != null) {
            try {
                if (n == 0) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            n = this.N;
        }
        if (callSite != null) {
            block59: {
                try {
                    if (n < 5) break block59;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray7 = new Object[4];
                objectArray7[3] = new Object[0];
                objectArray7[2] = "Failed to takeoff, waiting...";
                objectArray7[1] = StringDecryptor.a("\u00fd", (Object)this, (long)-2271686956052565479L, (long)l13);
                objectArray7[0] = l;
                ChatUtility.d(objectArray7);
                this.N = 0;
                this.O.a(new Object[0]);
                return;
            }
            n = 0;
        }
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = n != 0;
        objectArray8[0] = l11;
        tm_.b(objectArray8);
        this.P = true;
        ++this.N;
        this.M.a(new Object[0]);
    }

    static {
        Q = 138017842557854L;
        T = new HashMap(13);
        x = new ElytraFly();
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

