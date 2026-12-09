/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.PostPlayerTickEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.fV;
import dev.boze.client.r1;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.CameraType;
import net.minecraft.client.Options;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundRespawnPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.PortalProcessor;
import net.minecraft.world.entity.Relative;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class nQ
extends Module {
    public static final nQ x;
    private final BooleanOption y;
    private final BooleanOption z;
    private final DoubleOption A;
    private final DoubleOption B;
    private final DoubleOption C;
    private final BooleanOption D;
    private final BooleanOption E;
    private final DoubleOption F;
    private final DoubleOption G;
    private final DoubleOption H;
    private final BooleanOption I;
    private double J;
    private double K;
    private double L;
    private double M;
    private double N;
    private double O;
    private double P;
    private double Q;
    private double R;
    private boolean S;
    private boolean T;
    private CameraType U;
    private static final long V;
    private static final Map Y;
    private static final long Z;

    public nQ() {
        long l;
        long l10 = l = V ^ 0x32B8243FB4A7L;
        long l11 = l10 ^ 0x409CA4E65306L;
        long l12 = l10 ^ 0x7461CB32905CL;
        long l13 = l10 ^ 0x253D23F7CA9L;
        super("MotionCamera", "Smoothly animates camera position to follow player movement", ModuleCategory.Render, l13);
        this.y = new BooleanOption("OnlyTP", false, "Only animate after a teleport, stop when camera catches up");
        this.z = new BooleanOption("ThirdPerson", true, "Apply motion effect in third person");
        this.A = new DoubleOption("Speed", 0.3, 0.01, 1.0, 0.01, "Horizontal animation speed", l11, this.z);
        this.B = new DoubleOption("VSpeed", 0.3, 0.01, 1.0, 0.01, "Vertical animation speed", l11, this.z);
        this.C = new DoubleOption("Inertia", 0.0, 0.0, 0.99, 0.01, "Camera momentum, higher = more overshoot", l11, this.z);
        this.D = new BooleanOption("AutoF5", true, "Switch to third person on enable, revert on disable", l12, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = V ^ 0x2AB8137F3860L;
                    int n = di_.b();
                    try {
                        bl = this.y.a();
                        if (n != 0) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.z);
        this.E = new BooleanOption("FirstPerson", false, "Apply motion effect in first person");
        this.F = new DoubleOption("Speed", 0.6, 0.01, 1.0, 0.01, "Horizontal animation speed", l11, this.E);
        this.G = new DoubleOption("VSpeed", 0.6, 0.01, 1.0, 0.01, "Vertical animation speed", l11, this.E);
        this.H = new DoubleOption("Inertia", 0.0, 0.0, 0.99, 0.01, "Camera momentum, higher = more overshoot", l11, this.E);
        this.I = new BooleanOption("OnVehicles", false, "Apply motion camera when riding a vehicle");
        this.S = false;
        this.T = false;
        this.U = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        CallSite callSite;
        boolean bl;
        block72: {
            CallSite callSite2;
            block73: {
                CallSite callSite3;
                long l;
                block69: {
                    block70: {
                        CallSite callSite4;
                        block75: {
                            block76: {
                                block67: {
                                    block74: {
                                        Object object;
                                        block66: {
                                            l = (Long)objectArray[0];
                                            l = V ^ l;
                                            callSite2 = StringDecryptor.a("r", (long)-54486501898324827L, (long)l);
                                            object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-63677571526830464L, (long)l);
                                            if (callSite2 == false) return (boolean)object;
                                            try {
                                                if (object == false) break block66;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            boolean bl2 = this.T;
                                            if (bl2) break block74;
                                        }
                                        object = false;
                                        return (boolean)object;
                                    }
                                    LocalPlayer localPlayer = nQ.l.player;
                                    if (l > 0L) {
                                        try {
                                            if (localPlayer == null) {
                                                return false;
                                            }
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        localPlayer = nQ.l.player;
                                    }
                                    PortalProcessor portalProcessor = localPlayer.portalProcess;
                                    if (l > 0L) {
                                        try {
                                            if (portalProcessor == null) break block67;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        portalProcessor = nQ.l.player.portalProcess;
                                    }
                                    bl = portalProcessor.isInsidePortalThisTick();
                                    callSite4 = callSite2;
                                    if (l < 0L) break block75;
                                    if (callSite4 != false) {
                                        try {
                                            if (bl) {
                                                return false;
                                            }
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                    }
                                    break block76;
                                }
                                bl = this.I.a();
                            }
                            callSite4 = callSite2;
                        }
                        if (callSite4 != false) {
                            block68: {
                                try {
                                    if (bl) break block68;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                bl = nQ.l.player.isPassenger();
                                callSite3 = callSite2;
                                if (l <= 0L) break block69;
                                if (callSite3 == false) break block70;
                                if (bl) {
                                    return false;
                                }
                            }
                            bl = this.y.a();
                        }
                    }
                    callSite3 = callSite2;
                }
                if (callSite3 != false) {
                    block71: {
                        try {
                            if (!bl) break block71;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        bl = this.S;
                        callSite = callSite2;
                        if (l <= 0L) break block72;
                        if (callSite == false) break block73;
                        if (!bl) {
                            return false;
                        }
                    }
                    bl = nQ.l.options.getCameraType().isFirstPerson();
                }
            }
            callSite = callSite2;
        }
        if (callSite == false) return bl;
        try {
            if (bl) {
                return this.E.a();
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        bl = this.z.a();
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            long l10 = l;
            long l11 = l10 ^ 0x7C9F08BB37L;
            long l12 = l10 ^ 0x3C3D8A14F4D2L;
            this.T = false;
            this.U = null;
            this.S = false;
            this.P = 0.0;
            this.Q = 0.0;
            CallSite callSite = StringDecryptor.a("r", (long)-301812366344149101L, (long)l);
            this.R = 0.0;
            nQ nQ2 = this;
            if (callSite == false) {
                try {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l11;
                    if (StringDecryptor.a("\u00fd", (Object)nQ2, (Object)objectArray2, (long)-465323542040748448L, (long)l) == false) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                nQ2 = this;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l12;
            StringDecryptor.a("\u00fd", (Object)nQ2, (Object)objectArray3, (long)-290841317516657899L, (long)l);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean b(Object[] var1_1) {
        Object[] v0 = new Object[0];
        Object v1 = null;
        Object v6 = null;
        Object v7 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_4 = null;
        Object var7_5 = null;
        block22: {
            block23: {
                block20: {
                    block21: {
                        var2_2 = (Long)var1_1[0];
                        var4_3 = (var2_2 = nQ.V ^ var2_2) ^ 46820869112123L;
                        var6_4 = StringDecryptor.a("r", (long)5449138651694317572L, (long)var2_2);
                        v0 = new Object[1];
                        v0[0] = var4_3;
                        v1 = r1.a(v0);
                        if (var6_4 == false) break block20;
                        if (v1) break block21;
                        return false;
                    }
                    v1 = nQ.l.gui.screen() instanceof LevelLoadingScreen;
                }
                if (var2_2 < 0L) return v1;
                if (v1) {
                    return false;
                }
                var7_5 = nQ.l.player.chunkPosition();
                v6 = nQ.l.level.getChunkSource().hasChunk(var7_5.x, var7_5.z);
                v7 = var6_4;
                if (var2_2 <= 0L) { /* pseudo: GOTO lbl53 */ }
                if (v7 == false) break block22;
                if (v6 != 0) break block23;
                return false;
            }
            v6 = nQ.l.player.tickCount;
        }
        v7 = var6_4;
lbl53:
        // 2 sources

        if (var2_2 < 0L) { /* pseudo: GOTO lbl62 */ }
        if (v7 == false) return (boolean)v6;
        v7 = (int)nQ.Z;
lbl62:
        // 2 sources

        if (v6 >= v7) return (boolean)1;
        return false;
    }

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
    @Override
    public void l() {
        long l = V ^ 0x33AD81CB0842L;
        long l10 = l ^ 0x28CC25FECD98L;
        try {
            if (this.U == null) return;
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
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (!r1.a(objectArray)) return;
        }
        nQ.l.options.setCameraType(this.U);
        this.U = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(fV var1_1) {
        Object v0 = null;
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
        Object v20 = null;
        Object v21 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object[] v7 = new Object[0];
        Object v8 = null;
        Object v9 = null;
        Object var10_8 = null;
        Object var12_9 = null;
        Object var14_10 = null;
        Object var16_11 = null;
        Object var18_12 = null;
        Object var20_13 = null;
        Object var22_14 = null;
        Object var24_15 = null;
        Object var26_16 = null;
        Object var28_17 = null;
        long var2_2 = 0L;
        Object var30_18 = null;
        long var4_3 = 0L;
        Object var6_4 = null;
        Object var7_6 = null;
        Object var8_5 = null;
        Object var9_7 = null;
        block35: {
            block34: {
                block33: {
                    block32: {
                        var2_2 = nQ.V ^ 115516291583188L;
                        var4_3 = var2_2 ^ 125817303812366L;
                        var6_4 = di_.c();
                        try {
                            v0 = var1_1.c;
                        }
                        catch (MatchException v1) {
                            try {
                                throw new RuntimeException(v1);
                            }
                            catch (MatchException v2) {
                                throw new RuntimeException(v2);
                            }
                        }
                        {
                            if (!(v0 instanceof ClientboundRespawnPacket)) break block32;
                        }
                        this.T = false;
                        return;
                    }
                    var8_5 = var1_1.c;
                    try {
                        v3 = var8_5;
                    }
                    catch (MatchException v4) {
                        try {
                            throw new RuntimeException(v4);
                        }
                        catch (MatchException v5) {
                            throw new RuntimeException(v5);
                        }
                    }
                    {
                        if (!(v3 instanceof ClientboundPlayerPositionPacket)) { /* pseudo: GOTO lbl40 */ }
                    }
                    var7_6 = (ClientboundPlayerPositionPacket)var8_5;
                    try {
                        break block33;
lbl40:
                        // 1 sources

                        return;
                    }
                    catch (MatchException v6) {
                        throw new RuntimeException(v6);
                    }
                }
                try {
                    v7 = new Object[1];
                    v7[0] = var4_3;
                    v8 = r1.a(v7);
                }
                catch (MatchException v9) {
                    try {
                        throw new RuntimeException(v9);
                    }
                    catch (MatchException v10) {
                        throw new RuntimeException(v10);
                    }
                }
                {
                    if (v8) break block34;
                }
                this.T = false;
                return;
            }
            if (!this.T) {
                return;
            }
            var8_5 = var7_6.change().position();
            var9_7 = var7_6.relatives();
            var10_8 = nQ.l.player.getX();
            var12_9 = nQ.l.player.getY();
            var14_10 = nQ.l.player.getZ();
            try {
                v11 = var9_7.contains((Object)Relative.X) != false ? var10_8 + var8_5.x : var8_5.x;
            }
            catch (MatchException v12) {
                throw new RuntimeException(v12);
            }
            var16_11 = v11;
            try {
                v13 = var9_7.contains((Object)Relative.Y) != false ? var12_9 + var8_5.y : var8_5.y;
            }
            catch (MatchException v14) {
                throw new RuntimeException(v14);
            }
            var18_12 = v13;
            try {
                v15 = var9_7.contains((Object)Relative.Z) != false ? var14_10 + var8_5.z : var8_5.z;
            }
            catch (MatchException v16) {
                throw new RuntimeException(v16);
            }
            var20_13 = v15;
            var22_14 = var18_12 + (double)nQ.l.player.getEyeHeight(nQ.l.player.getPose());
            var24_15 = var16_11 - this.J;
            var26_16 = var22_14 - this.K;
            var28_17 = var20_13 - this.L;
            var30_18 = var24_15 * var24_15 + var26_16 * var26_16 + var28_17 * var28_17;
            try {
                cfr_temp_0 = var30_18 - 25600.0;
                v17 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
            }
            catch (MatchException v18) {
                try {
                    throw new RuntimeException(v18);
                }
                catch (MatchException v19) {
                    throw new RuntimeException(v19);
                }
            }
            {
                if (v17 <= 0) break block35;
            }
            this.T = false;
            this.S = false;
            return;
        }
        try {
            v20 = this.y.a();
        }
        catch (MatchException v21) {
            throw new RuntimeException(v21);
        }
        if (v20) {
            this.S = true;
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
    private void a(PostPlayerTickEvent var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        boolean v12 = false;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        boolean v17 = false;
        Object v18 = null;
        boolean v19 = false;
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
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object[] v36 = new Object[0];
        Object[] v37 = new Object[0];
        Object[] v38 = new Object[0];
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object v42 = null;
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object v5 = null;
        Object[] v6 = new Object[0];
        Object[] v7 = new Object[0];
        Object v8 = null;
        Object v9 = null;
        Object var10_6 = null;
        Object var11_7 = null;
        Object var13_8 = null;
        Object var15_9 = null;
        Object var17_10 = null;
        Object var18_11 = null;
        Object var19_12 = null;
        Object var21_13 = null;
        Object var23_14 = null;
        Object var25_15 = null;
        Object var26_16 = null;
        Object var27_17 = null;
        Object var29_18 = null;
        long var2_2 = 0L;
        Object var31_19 = null;
        Object var33_20 = null;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block68: {
            block64: {
                block63: {
                    block67: {
                        block62: {
                            block66: {
                                block61: {
                                    block65: {
                                        block60: {
                                            block59: {
                                                v0 = var2_2 = nQ.V ^ 32148208213683L;
                                                var4_3 = v0 ^ 118632420774800L;
                                                var6_4 = v0 ^ 96363334392949L;
                                                var8_5 = v0 ^ 80735372879187L;
                                                var10_6 = di_.b();
                                                try {
                                                    v1 = this.T;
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
                                                    if (v1) break block59;
                                                    v5 = this;
                                                }
                                                v6 = new Object[1];
                                                v6[0] = var4_3;
                                                if (v5.b(v6) == false) return;
                                                v7 = new Object[1];
                                                v7[0] = var6_4;
                                                this.a(v7);
                                                return;
                                            }
                                            var11_7 = nQ.l.player.getX();
                                            var13_8 = nQ.l.player.getY() + (double)nQ.l.player.getEyeHeight(nQ.l.player.getPose());
                                            var15_9 = nQ.l.player.getZ();
                                            try {
                                                v8 = nQ.l.player.portalProcess;
                                            }
                                            catch (MatchException v9) {
                                                try {
                                                    throw new RuntimeException(v9);
                                                }
                                                catch (MatchException v10) {
                                                    throw new RuntimeException(v10);
                                                }
                                            }
                                            {
                                                if (v8 == null) break block60;
                                            }
                                            try {
                                                if (!nQ.l.player.portalProcess.isInsidePortalThisTick()) break block60;
                                            }
                                            catch (MatchException v11) {
                                                throw new RuntimeException(v11);
                                            }
                                            v12 = true;
                                            break block65;
                                        }
                                        v12 = false;
                                    }
                                    var17_10 = v12;
                                    try {
                                        v13 = this.I.a();
                                    }
                                    catch (MatchException v14) {
                                        try {
                                            throw new RuntimeException(v14);
                                        }
                                        catch (MatchException v15) {
                                            throw new RuntimeException(v15);
                                        }
                                    }
                                    {
                                        if (v13) break block61;
                                    }
                                    try {
                                        if (!nQ.l.player.isPassenger()) break block61;
                                    }
                                    catch (MatchException v16) {
                                        throw new RuntimeException(v16);
                                    }
                                    v17 = true;
                                    break block66;
                                }
                                v17 = false;
                            }
                            var18_11 = v17;
                            var19_12 = var11_7 - this.J;
                            var21_13 = var13_8 - this.K;
                            var23_14 = var15_9 - this.L;
                            try {
                                if (!(var19_12 * var19_12 + var21_13 * var21_13 + var23_14 * var23_14 > 25600.0)) break block62;
                            }
                            catch (MatchException v18) {
                                throw new RuntimeException(v18);
                            }
                            v19 = true;
                            break block67;
                        }
                        v19 = false;
                    }
                    var25_15 = v19;
                    try {
                        try {
                            if (var17_10) { /* pseudo: GOTO lbl139 */ }
                        }
                        catch (MatchException v20) {
                            throw new RuntimeException(v20);
                        }
                    }
                    catch (MatchException v21) {
                        try {
                            throw new RuntimeException(v21);
                        }
                        catch (MatchException v22) {
                            throw new RuntimeException(v22);
                        }
                    }
                    {
                        if (var18_11) { /* pseudo: GOTO lbl139 */ }
                    }
                    try {
                        try {
                            if (!var25_15) break block63;
                        }
                        catch (MatchException v23) {
                            throw new RuntimeException(v23);
                        }
lbl139:
                        // 3 sources

                        this.J = var11_7;
                        this.K = var13_8;
                        this.L = var15_9;
                        this.M = this.J;
                        this.N = this.K;
                        this.O = this.L;
                        this.P = 0.0;
                        this.Q = 0.0;
                        this.R = 0.0;
                        return;
                    }
                    catch (MatchException v24) {
                        throw new RuntimeException(v24);
                    }
                }
                this.M = this.J;
                this.N = this.K;
                this.O = this.L;
                var26_16 = nQ.l.options.getCameraType().isFirstPerson();
                try {
                    v25 = var26_16 != false ? this.F.a(new Object[0]) : this.A.a(new Object[0]);
                }
                catch (MatchException v26) {
                    throw new RuntimeException(v26);
                }
                var27_17 = v25;
                try {
                    v27 = var26_16 != false ? this.G.a(new Object[0]) : this.B.a(new Object[0]);
                }
                catch (MatchException v28) {
                    throw new RuntimeException(v28);
                }
                var29_18 = v27;
                try {
                    v29 = var26_16 != false ? this.H.a(new Object[0]) : this.C.a(new Object[0]);
                }
                catch (MatchException v30) {
                    throw new RuntimeException(v30);
                }
                var31_19 = v29;
                try {
                    v31 = var31_19;
                    v32 = 0.001;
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
                            throw new RuntimeException(v35);
                        }
                    }
                }
                {
                    if (!(v31 <= v32)) break block64;
                }
                v36 = new Object[4];
                v36[3] = var27_17;
                v36[2] = var11_7;
                v36[1] = var8_5;
                v36[0] = this.J;
                this.J = nQ.a(v36);
                v37 = new Object[4];
                v37[3] = var29_18;
                v37[2] = var13_8;
                v37[1] = var8_5;
                v37[0] = this.K;
                this.K = nQ.a(v37);
                v38 = new Object[4];
                v38[3] = var27_17;
                v38[2] = var15_9;
                v38[1] = var8_5;
                v38[0] = this.L;
                this.L = nQ.a(v38);
                this.P = 0.0;
                this.Q = 0.0;
                this.R = 0.0;
                break block68;
            }
            var33_20 = 1.0 - var31_19;
            this.P = this.P * var31_19 + (var11_7 - this.J) * var27_17 * var33_20;
            this.Q = this.Q * var31_19 + (var13_8 - this.K) * var29_18 * var33_20;
            this.R = this.R * var31_19 + (var15_9 - this.L) * var27_17 * var33_20;
            this.J += this.P;
            this.K += this.Q;
            this.L += this.R;
        }
        try {
            v39 = this.y.a();
        }
        catch (MatchException v40) {
            try {
                throw new RuntimeException(v40);
            }
            catch (MatchException v41) {
                throw new RuntimeException(v41);
            }
        }
        {
            if (v39 == false) return;
        }
        try {
            if (this.S == false) return;
        }
        catch (MatchException v42) {
            throw new RuntimeException(v42);
        }
        var19_12 = this.J - var11_7;
        var21_13 = this.K - var13_8;
        var23_14 = this.L - var15_9;
        try {
            cfr_temp_0 = var19_12 * var19_12 + var21_13 * var21_13 + var23_14 * var23_14 - 0.01;
            v43 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
        }
        catch (MatchException v44) {
            throw new RuntimeException(v44);
        }
        try {
            if (v43 >= 0) return;
            this.S = false;
            this.J = var11_7;
            this.K = var13_8;
        }
        catch (MatchException v45) {
            throw new RuntimeException(v45);
        }
        this.L = var15_9;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method
    // removed duplicate method

    public double c(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        return Mth.lerp((double)f, this.N, this.K);
    }

    public double d(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        return Mth.lerp((double)f, this.O, this.L);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        V = 78257067854274L;
        Y = new HashMap(13);
        long l = V ^ 0x570C5749B80DL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 4831283324872418311L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                Z = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new nQ();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

