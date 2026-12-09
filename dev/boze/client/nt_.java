/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.PostPlayerTickEvent;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationManager;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.TravelEvent;
import dev.boze.client.cS;
import dev.boze.client.cT;
import dev.boze.client.ct_;
import dev.boze.client.gF;
import dev.boze.client.gG;
import dev.boze.client.gc_;
import dev.boze.client.lc_;
import dev.boze.client.nA;
import dev.boze.client.rI;
import dev.boze.client.sH;
import dev.boze.client.s_;
import dev.boze.client.tl_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.phys.Vec3;

public class nt_
extends Module {
    public static final nt_ x;
    private final ModeOption y;
    private final IntOption z;
    private final BooleanOption A;
    private final ModeOption B;
    private final BooleanOption C;
    private final IntOption D;
    private final IntOption E;
    private final rI F;
    private float G;
    private float H;
    private float I;
    private int J;
    private int K;
    private int L;
    private boolean M;
    private int N;
    private float O;
    private static final long P;
    private static final Map S;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        Object object;
        block9: {
            block8: {
                long l = (Long)objectArray[0];
                long l10 = (l = P ^ l) ^ 0x2E81644178ACL;
                CallSite callSite = StringDecryptor.a("r", (long)-7438833734139054285L, (long)l);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                object = StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)objectArray2, (long)-7455028961175761525L, (long)l);
                if (callSite == null) return (boolean)object;
                try {
                    if (object != false) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (this.y.a() != cT.Ghost) break block9;
            }
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b() {
        nt_ nt_2;
        long l = P ^ 0x178ED7C6D3F6L;
        long l10 = l ^ 0x63DFACEA4D5BL;
        String string = ct_.b();
        try {
            nt_2 = this;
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
            if (nt_2.a(objectArray)) return false;
        }
        try {
            if (this.y.a() != cT.NCP) return false;
            return true;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean c(Object[] objectArray) {
        Object object;
        block14: {
            long l = (Long)objectArray[0];
            long l10 = (l = P ^ l) ^ 0x28986AD78CE5L;
            CallSite callSite = StringDecryptor.a("r", (long)-8165653886301576867L, (long)l);
            nt_ nt_2 = this;
            if (callSite != null) {
                try {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l10;
                    if (StringDecryptor.a("\u00fd", (Object)nt_2, (Object)objectArray2, (long)-8313710242358351115L, (long)l) != false) break block14;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                nt_2 = this;
            }
            if (l >= 0L && callSite != null) {
                try {
                    if (nt_2.y.a() != cT.Grim) break block14;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                nt_2 = this;
            }
            object = StringDecryptor.a("\u00fd", (Object)nt_2, (Object)new Object[0], (long)-8188493721104898111L, (long)l);
            if (callSite == null) return (boolean)object;
            if (object != false) {
                object = true;
                return (boolean)object;
            }
        }
        object = false;
        return (boolean)object;
    }

    public nt_() {
        long l;
        long l10 = l = P ^ 0x19A49E95F0E3L;
        long l11 = l10 ^ 0x2A029D341C47L;
        long l12 = l10 ^ 0x77D7CFBFABA4L;
        super("Sprint", "Makes you sprint automatically", ModuleCategory.Movement, l12);
        this.y = new ModeOption("Mode", cT.NCP, "Mode for sprinting", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = P ^ 0x4F428B8AA7B0L;
                    long l10 = l ^ 0xC269776DB3AL;
                    String string = ct_.b();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l10;
                        if (lc_.x.b(objectArray)) break block2;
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
        this.z = new IntOption("JumpDelay", 0, 0, 10, 1, "Ticks to wait after jumping before sprinting again\n0 to disable", this::b);
        this.A = new BooleanOption("Rage", true, "Sprint in every direction", () -> {
            long l = P ^ 0x61F9D0816E83L;
            return this.b();
        });
        this.B = new ModeOption("Instant", cS.Off, "Accelerate instantly\n - Off: Disabled\n - Strong: Directly sets movement velocity\n - Strict: Modifies movement speed calculation\n", () -> {
            int n;
            long l = P ^ 0x5CF6959C157AL;
            String string = ct_.b();
            try {
                n = this.z.a(new Object[0]);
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
                if (n != 0) return false;
            }
            try {
                if (!this.b()) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.C = new BooleanOption("Pulsate", false, "Pulsate instant sprint\nThis turns on instant for x (Duration) ticks, then turns it off for y (Interval) ticks, then repeats", () -> {
            boolean bl;
            nt_ nt_2;
            long l = P ^ 0x7E34EA9E8C77L;
            String string = ct_.b();
            try {
                nt_2 = this;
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
                if (nt_2.B.a() == cS.Off) return false;
            }
            try {
                bl = this.b();
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException3) {
                    throw new RuntimeException(matchException3);
                }
            }
            {
                if (!bl) return false;
            }
            try {
                if (this.z.a(new Object[0]) != 0) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.D = new IntOption("Duration", 10, 1, 80, 1, "Pulse duration\nTicks to instant sprint for", () -> {
            nt_ nt_2;
            long l = P ^ 0x6C0EF18D489L;
            String string = ct_.b();
            try {
                nt_2 = this;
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
                if (nt_2.B.a() == cS.Off) return false;
            }
            try {
                if (!this.b()) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, this.C, l11);
        this.E = new IntOption("Interval", 10, 1, 80, 1, "Pulse interval\nThe ticks to wait in-between pulses of instant sprint", () -> {
            nt_ nt_2;
            long l = P ^ 0x4FBD9FD34865L;
            String string = ct_.b();
            try {
                nt_2 = this;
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
                if (nt_2.B.a() == cS.Off) return false;
            }
            try {
                if (!this.b()) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, this.C, l11);
        this.F = new rI("NoSprint", tl_.a(new Object[0]), "Override sprint and walk normally when bind held");
        this.J = 0;
        this.K = 0;
        this.L = 0;
        this.M = false;
        this.N = -1;
        this.O = -420.0f;
        this.p = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean d(Object[] objectArray) {
        int n;
        long l;
        long l10;
        long l11;
        block66: {
            Object object;
            block65: {
                l11 = (Long)objectArray[0];
                long l12 = l11 = P ^ l11;
                l10 = l12 ^ 0x5D7D8AA38639L;
                l = l12 ^ 0x687275B0D364L;
                CallSite callSite = StringDecryptor.a("r", (long)-1085665718212714722L, (long)l11);
                object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-1144031276216428158L, (long)l11);
                if (callSite == null) return (boolean)object;
                try {
                    if (object == false) break block65;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                nt_ nt_2 = this;
                if (StringDecryptor.a("\u00fd", (Object)nt_2, (long)-1148509710516296718L, (long)l11) != false) break block66;
            }
            object = false;
            return (boolean)object;
        }
        if (this.B.a() != cS.Strict) return false;
        try {
            if (this.z.a(new Object[0]) != 0) {
                return false;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        if (this.F.a(new Object[0]).d(objectArray2)) {
            return false;
        }
        if (StringDecryptor.a("\u00fd", (Object)nA.x, (Object)new Object[0], (long)-1144031276216428158L, (long)l11) != false) {
            return false;
        }
        try {
            if (nt_.l.player == null) {
                return false;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        try {
            if (!nt_.l.player.onGround()) {
                return false;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (nt_.l.player.getFoodData().getFoodLevel() <= 6) {
            return false;
        }
        if (nt_.l.player.isFallFlying()) {
            return false;
        }
        if (nt_.l.player.getFluidHeight(FluidTags.LAVA) > 0.0) {
            return false;
        }
        if (nt_.l.player.getFluidHeight(FluidTags.WATER) > 0.0) {
            return false;
        }
        if (nt_.l.player.getPose() != Pose.STANDING) {
            return false;
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        try {
            if (sH.c(objectArray3)) {
                return false;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (this.C.a() == false) return true;
        try {
            n = this.J;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (n >= this.E.a(new Object[0])) return true;
        return false;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.J = this.E.a(new Object[0]);
        this.K = 0;
        this.L = 0;
        this.M = false;
        this.I = -420.0f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gG gG2) {
        long l = P ^ 0x2AA9C882707L;
        long l10 = l ^ 0x36DBC2F8CD35L;
        try {
            if (this.b()) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (gG2.a(new Object[0]) != nt_.l.options.keySprint) return;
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
            if (this.F.a(new Object[0]).d(objectArray)) return;
        }
        gG2.a(new Object[]{true});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=20)
    public void a(TravelEvent var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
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
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object v42 = null;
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
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        block100: {
            block99: {
                block98: {
                    block97: {
                        block96: {
                            block95: {
                                v0 = var2_2 = nt_.P ^ 90047810238669L;
                                var4_3 = v0 ^ 22647125012494L;
                                var6_4 = v0 ^ 111689513898751L;
                                var8_5 = ct_.b();
                                try {
                                    v1 = new Object[1];
                                    v1[0] = var4_3;
                                    v2 = this.c(v1);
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
                                    if (v2 == false) return;
                                }
                                try {
                                    try {
                                        if (nt_.l.player.isPassenger() != false) return;
                                    }
                                    catch (MatchException v5) {
                                        throw new RuntimeException(v5);
                                    }
                                    v6 = nt_.l.player.isShiftKeyDown();
                                }
                                catch (MatchException v7) {
                                    throw new RuntimeException(v7);
                                }
                                try {
                                    try {
                                        if (v6 != false) return;
                                    }
                                    catch (MatchException v8) {
                                        throw new RuntimeException(v8);
                                    }
                                    v9 = new Object[1];
                                    v9[0] = var6_4;
                                    v10 = this.F.a(new Object[0]).d(v9);
                                }
                                catch (MatchException v11) {
                                    throw new RuntimeException(v11);
                                }
                                try {
                                    try {
                                        if (v10 != false) return;
                                    }
                                    catch (MatchException v12) {
                                        throw new RuntimeException(v12);
                                    }
                                    cfr_temp_0 = this.G - 0.0f;
                                    v13 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                }
                                catch (MatchException v14) {
                                    throw new RuntimeException(v14);
                                }
                                try {
                                    try {
                                        if (v13 != false) break block95;
                                    }
                                    catch (MatchException v15) {
                                        throw new RuntimeException(v15);
                                    }
                                }
                                catch (MatchException v16) {
                                    try {
                                        throw new RuntimeException(v16);
                                    }
                                    catch (MatchException v17) {
                                        throw new RuntimeException(v17);
                                    }
                                }
                                {
                                    if (this.H != 0.0f) break block95;
                                }
                                return;
                            }
                            try {
                                try {
                                    if (!var1_1.a(new Object[0])) break block96;
                                }
                                catch (MatchException v18) {
                                    throw new RuntimeException(v18);
                                }
                                this.I = -420.0f;
                                return;
                            }
                            catch (MatchException v19) {
                                throw new RuntimeException(v19);
                            }
                        }
                        try {
                            try {
                                if (this.N != nt_.l.player.tickCount) break block97;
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
                                try {
                                    throw new RuntimeException(v22);
                                }
                                catch (MatchException v23) {
                                    throw new RuntimeException(v23);
                                }
                            }
                        }
                        {
                            if (this.O == -420.0f) break block97;
                        }
                        var1_1.d = this.O;
                        var1_1.a(new Object[0]);
                        return;
                    }
                    this.I = nt_.l.player.getYRot();
                    try {
                        try {
                            if (this.G != 0.0f) break block98;
                        }
                        catch (MatchException v24) {
                            throw new RuntimeException(v24);
                        }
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
                    {
                        if (this.H != 0.0f) break block98;
                    }
                    this.I = -420.0f;
                    return;
                }
                try {
                    try {
                        if (this.G == 0.0f) { /* pseudo: GOTO lbl_1000 */ }
                    }
                    catch (MatchException v28) {
                        throw new RuntimeException(v28);
                    }
                }
                catch (MatchException v29) {
                    try {
                        throw new RuntimeException(v29);
                    }
                    catch (MatchException v30) {
                        try {
                            throw new RuntimeException(v30);
                        }
                        catch (MatchException v31) {
                            try {
                                throw new RuntimeException(v31);
                            }
                            catch (MatchException v32) {
                                throw new RuntimeException(v32);
                            }
                        }
                    }
                }
                {
                    if (!(this.H > 0.0f)) { /* pseudo: GOTO lbl192 */ }
                }
                try {
                    this.I = this.I + (float)(this.G > 0.0f ? -45 : 45);
                    break block99;
lbl192:
                    // 1 sources

                    cfr_temp_1 = this.H - 0.0f;
                    v33 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 < 0.0f ? -1 : 1);
                }
                catch (MatchException v34) {
                    throw new RuntimeException(v34);
                }
                try {
                    try {
                        if (v33 >= 0) break block99;
                    }
                    catch (MatchException v35) {
                        throw new RuntimeException(v35);
                    }
                }
                catch (MatchException v36) {
                    try {
                        throw new RuntimeException(v36);
                    }
                    catch (MatchException v37) {
                        throw new RuntimeException(v37);
                    }
                }
                {
                    v38 = this;
                    v38.I = v38.I + (float)(this.G > 0.0f ? 45 : -45);
                }
            }
            try {
                cfr_temp_2 = this.G - 0.0f;
                v39 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
            }
            catch (MatchException v40) {
                throw new RuntimeException(v40);
            }
            try {
                if (v39 >= 0) { /* pseudo: GOTO lbl287 */ }
                this.I += 180.0f;
            }
            catch (MatchException v41) {
                try {
                    throw new RuntimeException(v41);
                }
                catch (MatchException v42) {
                    try {
                        throw new RuntimeException(v42);
                    }
                    catch (MatchException v43) {
                        throw new RuntimeException(v43);
                    }
                }
            }
lbl_1000:
            // 1 sources

            {
                cfr_temp_3 = this.H - 0.0f;
                v44 = cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 > 0.0f ? 1 : -1);
            }
            try {
                if (v44 == false) break block100;
            }
            catch (MatchException v45) {
                try {
                    throw new RuntimeException(v45);
                }
                catch (MatchException v46) {
                    try {
                        throw new RuntimeException(v46);
                    }
                    catch (MatchException v47) {
                        try {
                            throw new RuntimeException(v47);
                        }
                        catch (MatchException v48) {
                            try {
                                throw new RuntimeException(v48);
                            }
                            catch (MatchException v49) {
                                throw new RuntimeException(v49);
                            }
                        }
                    }
                }
            }
            {
                if (!(this.H > 0.0f)) { /* pseudo: GOTO lbl_1000 */ }
            }
            this.I -= 90.0f;
            break block100;
lbl_1000:
            // 1 sources

            {
                cfr_temp_4 = this.H - 0.0f;
                v50 = cfr_temp_4 == 0.0f ? 0 : (cfr_temp_4 < 0.0f ? -1 : 1);
            }
            try {
                if (v50 < 0) {
                    this.I += 90.0f;
                }
            }
            catch (MatchException v51) {
                throw new RuntimeException(v51);
            }
        }
        this.I %= 360.0f;
        var1_1.d = this.I;
        var1_1.b(new Object[]{true});
        this.N = nt_.l.player.tickCount;
        this.O = this.I;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=20)
    public void a(gF gF2) {
        block44: {
            gF gF3;
            float f;
            long l;
            block47: {
                block43: {
                    boolean bl;
                    float f5;
                    block46: {
                        block42: {
                            boolean bl2;
                            block45: {
                                block41: {
                                    nt_ nt_2;
                                    boolean bl3;
                                    boolean bl4;
                                    boolean bl5;
                                    long l10;
                                    long l11 = l10 = P ^ 0x7E02750F57D9L;
                                    long l12 = l11 ^ 0x3B7F6765DF1AL;
                                    long l13 = l11 ^ 0x4A732B7FBDEBL;
                                    l = l11 ^ 0x7BE68EDCEC45L;
                                    String string = ct_.b();
                                    try {
                                        Object[] objectArray = new Object[1];
                                        objectArray[0] = l12;
                                        bl5 = this.c(objectArray);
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
                                        if (!bl5) break block41;
                                    }
                                    try {
                                        try {
                                            if (nt_.l.player.isPassenger()) break block41;
                                        }
                                        catch (MatchException matchException) {
                                            throw new RuntimeException(matchException);
                                        }
                                        bl4 = RotationManager.a.a(new Object[0]);
                                    }
                                    catch (MatchException matchException) {
                                        throw new RuntimeException(matchException);
                                    }
                                    try {
                                        try {
                                            if (bl4) break block41;
                                        }
                                        catch (MatchException matchException) {
                                            throw new RuntimeException(matchException);
                                        }
                                        bl3 = nt_.l.player.isShiftKeyDown();
                                    }
                                    catch (MatchException matchException) {
                                        throw new RuntimeException(matchException);
                                    }
                                    try {
                                        try {
                                            if (bl3) break block41;
                                        }
                                        catch (MatchException matchException) {
                                            throw new RuntimeException(matchException);
                                        }
                                    }
                                    catch (MatchException matchException) {
                                        try {
                                            throw new RuntimeException(matchException);
                                        }
                                        catch (MatchException matchException3) {
                                            throw new RuntimeException(matchException3);
                                        }
                                    }
                                    {
                                        nt_2 = this;
                                    }
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l13;
                                    if (!nt_2.F.a(new Object[0]).d(objectArray)) break block45;
                                }
                                return;
                            }
                            try {
                                bl2 = gF2.b;
                            }
                            catch (MatchException matchException) {
                                try {
                                    throw new RuntimeException(matchException);
                                }
                                catch (MatchException matchException4) {
                                    throw new RuntimeException(matchException4);
                                }
                            }
                            {
                                if (!bl2) break block42;
                            }
                            f5 = 1.0f;
                            break block46;
                        }
                        try {
                            f5 = gF2.c ? -1.0f : 0.0f;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                    }
                    try {
                        this.G = f5;
                        nt_ nt_3 = this;
                        bl = gF2.d;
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
                        if (!bl) break block43;
                    }
                    f = 1.0f;
                    break block47;
                }
                try {
                    f = gF2.e ? -1.0f : 0.0f;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            try {
                nt_3.H = f;
                gF3 = gF2;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException6) {
                    throw new RuntimeException(matchException6);
                }
            }
            {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                if (!gF3.a(objectArray)) break block44;
            }
            gF2.a(new Object[0]);
            gF2.b = true;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=20)
    public void a(RotationEvent rotationEvent) {
        float f;
        long l;
        long l10 = l = P ^ 0x451D9254AD0EL;
        long l11 = l10 ^ 0x60803E25CDL;
        long l12 = l10 ^ 0x73B5F062B633L;
        String string = ct_.b();
        try {
            Object[] objectArray = new Object[3];
            objectArray[2] = true;
            objectArray[1] = l12;
            objectArray[0] = RotationMode.NCP;
            if (rotationEvent.b(objectArray)) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        try {
            try {
                if (!this.c(objectArray)) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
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
            float f5 = this.I - -420.0f;
            f = f5 == 0.0f ? 0 : (f5 > 0.0f ? 1 : -1);
        }
        try {
            if (f == false) return;
            rotationEvent.b(new Object[]{true});
            rotationEvent.e = this.I;
            rotationEvent.f = nt_.l.player.getXRot();
            nt_ nt_2 = this;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        nt_2.I = -420.0f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=35)
    public void a(gc_ gc_2) {
        int n;
        boolean bl;
        double d;
        long l;
        long l10;
        long l11;
        long l12;
        block60: {
            nt_ nt_2;
            boolean bl2;
            long l13;
            long l14 = l13 = P ^ 0x25B89C12EDFEL;
            l12 = l14 ^ 0x11C9C26207CCL;
            l11 = l14 ^ 0x5D9BDCFC0267L;
            l10 = l14 ^ 0x508EF96FB372L;
            l = l14 ^ 0x24C63D715291L;
            String string = ct_.b();
            try {
                bl2 = this.b();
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
                if (!bl2) return;
            }
            boolean bl3 = gc_2.f;
            if (bl3) {
                return;
            }
            try {
                nt_2 = this;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException3) {
                    throw new RuntimeException(matchException3);
                }
            }
            {
                if (nt_2.B.a() != cS.Strong) return;
            }
            try {
                if (this.z.a(new Object[0]) != 0) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                try {
                    if (!this.C.a().booleanValue()) break block60;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException4) {
                    try {
                        throw new RuntimeException(matchException4);
                    }
                    catch (MatchException matchException5) {
                        throw new RuntimeException(matchException5);
                    }
                }
            }
            {
                int n10 = this.J++;
                if (n10 >= this.E.a(new Object[0])) break block60;
            }
            this.K = 0;
            return;
        }
        try {
            if (nA.x.m(new Object[0])) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        try {
            if (this.F.a(new Object[0]).d(objectArray)) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            try {
                if (nt_.l.player.getFoodData().getFoodLevel() <= 6) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (nt_.l.player.isFallFlying()) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (nt_.l.player.getFluidHeight(FluidTags.LAVA) > 0.0) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            double d9 = nt_.l.player.getFluidHeight(FluidTags.WATER) - 0.0;
            d = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        if (d > 0) {
            return;
        }
        try {
            if (nt_.l.player.getPose() != Pose.STANDING) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            if (sH.c(objectArray2)) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l10;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l11;
        objectArray4[0] = s_.a(objectArray3);
        Vec3 vec3 = s_.a(objectArray4);
        try {
            gc_2.e = new Vec3(vec3.x, gc_2.e.y, vec3.z);
            gc_2.f = true;
            bl = this.C.a();
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException6) {
                try {
                    throw new RuntimeException(matchException6);
                }
                catch (MatchException matchException7) {
                    throw new RuntimeException(matchException7);
                }
            }
        }
        {
            if (!bl) return;
            ++this.K;
            n = this.K;
        }
        try {
            if (n < this.D.a(new Object[0])) return;
            this.K = 0;
            nt_ nt_3 = this;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        nt_3.J = 0;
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
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object[] v2 = new Object[0];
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
        boolean v36 = false;
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object v42 = null;
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        Object v48 = null;
        Object[] v49 = new Object[0];
        Object v5 = null;
        Object v50 = null;
        Object v51 = null;
        Object v52 = null;
        Object v53 = null;
        Object v54 = null;
        Object v55 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        block108: {
            block109: {
                block107: {
                    block105: {
                        block106: {
                            block104: {
                                block102: {
                                    block103: {
                                        block101: {
                                            v0 = var2_2 = nt_.P ^ 6095258588065L;
                                            var4_3 = v0 ^ 54951821310355L;
                                            var6_4 = v0 ^ 128866181702945L;
                                            var8_5 = ct_.b();
                                            try {
                                                if (!this.b()) {
                                                    return;
                                                }
                                            }
                                            catch (MatchException v1) {
                                                throw new RuntimeException(v1);
                                            }
                                            v2 = new Object[1];
                                            v2[0] = var4_3;
                                            try {
                                                try {
                                                    if (!this.F.a(new Object[0]).d(v2)) {
                                                    }
                                                    // pseudo: GOTO lbl44
                                                }
                                                catch (MatchException v3) {
                                                    throw new RuntimeException(v3);
                                                }
                                                v4 = nt_.l.player.horizontalCollision;
                                            }
                                            catch (MatchException v5) {
                                                throw new RuntimeException(v5);
                                            }
                                            try {
                                                try {
                                                    if (!v4) break block101;
                                                }
                                                catch (MatchException v6) {
                                                    throw new RuntimeException(v6);
                                                }
lbl44:
                                                // 2 sources

                                                var1_1.a.setSprinting(false);
                                                return;
                                            }
                                            catch (MatchException v7) {
                                                throw new RuntimeException(v7);
                                            }
                                        }
                                        try {
                                            try {
                                                if (this.z.a(new Object[0]) <= 0) break block102;
                                            }
                                            catch (MatchException v8) {
                                                throw new RuntimeException(v8);
                                            }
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
                                            v12 = nt_.l.player.onGround();
                                            if (!v12) break block103;
                                        }
                                        v13 = this.L--;
                                        try {
                                            try {
                                                if (v13 > 0) {
                                                    return;
                                                }
                                                break block102;
                                            }
                                            catch (MatchException v14) {
                                                throw new RuntimeException(v14);
                                            }
                                        }
                                        catch (MatchException v15) {
                                            throw new RuntimeException(v15);
                                        }
                                    }
                                    this.L = this.z.a(new Object[0]);
                                    return;
                                }
                                try {
                                    cfr_temp_0 = var1_1.a.zza - 0.0f;
                                    v16 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                }
                                catch (MatchException v17) {
                                    throw new RuntimeException(v17);
                                }
                                try {
                                    if (v16 > 0) break block104;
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
                                                throw new RuntimeException(v21);
                                            }
                                        }
                                    }
                                }
                                {
                                    if (nt_.l.gui.screen() == null) { /* pseudo: GOTO lbl_1000 */ }
                                    v22 = this.M;
                                }
                                if (!v22) { /* pseudo: GOTO lbl_1000 */ }
                            }
                            try {
                                var1_1.a.setSprinting(true);
                                this.M = false;
                            }
                            catch (MatchException v23) {
                                try {
                                    throw new RuntimeException(v23);
                                }
                                catch (MatchException v24) {
                                    throw new RuntimeException(v24);
                                }
                            }
lbl_1000:
                            // 2 sources

                            {
                                v25 = this.A.a();
                            }
                            try {
                                if (!v25) break block105;
                            }
                            catch (MatchException v26) {
                                try {
                                    throw new RuntimeException(v26);
                                }
                                catch (MatchException v27) {
                                    try {
                                        throw new RuntimeException(v27);
                                    }
                                    catch (MatchException v28) {
                                        try {
                                            throw new RuntimeException(v28);
                                        }
                                        catch (MatchException v29) {
                                            try {
                                                throw new RuntimeException(v29);
                                            }
                                            catch (MatchException v30) {
                                                throw new RuntimeException(v30);
                                            }
                                        }
                                    }
                                }
                            }
                            {
                                if (var1_1.a.zza != 0.0f) break block106;
                            }
                            if (var1_1.a.xxa == 0.0f) break block105;
                        }
                        var1_1.a.setSprinting(true);
                    }
                    try {
                        v31 = nt_.l;
                    }
                    catch (MatchException v32) {
                        try {
                            throw new RuntimeException(v32);
                        }
                        catch (MatchException v33) {
                            throw new RuntimeException(v33);
                        }
                    }
                    {
                        if (v31.gui.screen() != null) break block107;
                    }
                    v34 = nt_.l;
                    try {
                        if (!v34.player.isSprinting()) break block107;
                    }
                    catch (MatchException v35) {
                        throw new RuntimeException(v35);
                    }
                    v36 = true;
                    break block109;
                }
                v36 = false;
            }
            try {
                this.M = v36;
                v37 = this;
            }
            catch (MatchException v38) {
                try {
                    throw new RuntimeException(v38);
                }
                catch (MatchException v39) {
                    throw new RuntimeException(v39);
                }
            }
            {
                if (v37.B.a() != cS.Strict) return;
            }
            try {
                v40 = this.z.a(new Object[0]);
            }
            catch (MatchException v41) {
                try {
                    throw new RuntimeException(v41);
                }
                catch (MatchException v42) {
                    throw new RuntimeException(v42);
                }
            }
            {
                if (v40 != 0) return;
            }
            try {
                try {
                    if (this.C.a() == false) return;
                }
                catch (MatchException v43) {
                    throw new RuntimeException(v43);
                }
                v44 = this.J++;
            }
            catch (MatchException v45) {
                throw new RuntimeException(v45);
            }
            try {
                try {
                    if (v44 >= this.E.a(new Object[0])) break block108;
                }
                catch (MatchException v46) {
                    throw new RuntimeException(v46);
                }
                this.K = 0;
                return;
            }
            catch (MatchException v47) {
                try {
                    throw new RuntimeException(v47);
                }
                catch (MatchException v48) {
                    throw new RuntimeException(v48);
                }
            }
        }
        v49 = new Object[1];
        v49[0] = var6_4;
        try {
            try {
                if (this.d(v49) == false) return;
            }
            catch (MatchException v50) {
                throw new RuntimeException(v50);
            }
        }
        catch (MatchException v51) {
            try {
                throw new RuntimeException(v51);
            }
            catch (MatchException v52) {
                throw new RuntimeException(v52);
            }
        }
        {
            ++this.K;
            v53 = this.K;
        }
        try {
            if (v53 < this.D.a(new Object[0])) return;
            this.K = 0;
            v54 = this;
        }
        catch (MatchException v55) {
            throw new RuntimeException(v55);
        }
        v54.J = 0;
    }

    static {
        P = 28260944681611L;
        S = new HashMap(13);
        x = new nt_();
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

