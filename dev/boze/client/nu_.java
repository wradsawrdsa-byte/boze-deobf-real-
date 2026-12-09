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
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.cU;
import dev.boze.client.ct_;
import dev.boze.client.fV;
import dev.boze.client.gO;
import dev.boze.client.gr_;
import dev.boze.client.lO;
import dev.boze.client.uZ;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.entity.ai.attributes.Attributes;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class nu_
extends Module {
    public static final nu_ x;
    private final LinkedHashMap y;
    private final LinkedHashMap z;
    private final ModeOption A;
    private final BooleanOption B;
    private final BooleanOption C;
    private final FloatOption D;
    private final IntOption E;
    private final BooleanOption F;
    private final BooleanOption G;
    private final BooleanOption H;
    private boolean I;
    private final Timer J;
    private final Timer K;
    private boolean L;
    private static final long M;
    private static final Map P;

    public nu_() {
        long l;
        long l10 = l = M ^ 0x4C4CE4AA4B89L;
        long l11 = l10 ^ 0x5DF92CCC8C0FL;
        int n = (int)(l11 >>> 32);
        int n10 = (int)(l11 << 32 >>> 48);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x4B443EFA67A1L;
        long l13 = l10 ^ 0x3D7627F78B54L;
        long l14 = l10 ^ 0x1644FF098A59L;
        int n12 = (int)(l14 >>> 32);
        int n13 = (int)(l14 << 32 >>> 48);
        int n14 = (int)(l14 << 48 >>> 48);
        super("Step", "Automatically steps up blocks", ModuleCategory.Movement, l13);
        this.y = new LinkedHashMap();
        this.z = new LinkedHashMap();
        this.A = new ModeOption("Mode", cU.Vanilla, "Mode for step");
        this.B = new BooleanOption("OnlyForward", false, "Only step while holding forward without backward\nStrafing is allowed\n");
        this.C = new BooleanOption("Upwards", true, "Step upwards");
        this.D = new FloatOption("Height", 1.0f, 1.0f, 3.0f, n, 0.5f, "Upwards step height", (short)n10, this.C, n11);
        this.E = new IntOption(n12, (short)n13, "Delay", 0, (char)n14, 0, 500, 50, "Delays each step", this.C);
        this.F = new BooleanOption("UseTimer", false, "Use timer to minimize flagging");
        this.G = new BooleanOption("SurroundDisable", false, "Disables step when surrounding");
        this.H = new BooleanOption("ReEnable", false, "Re-enable Step when Surround turns off\nOnly if SurroundDisable was the reason it got disabled", l12, this.G::a, this.G);
        this.I = false;
        this.J = new Timer();
        this.K = new Timer();
        this.L = false;
        this.y.put(1.0, new double[]{0.42, 0.753});
        this.y.put(1.5, new double[]{0.42, 0.75, 1.0, 1.16, 1.23, 1.2});
        this.y.put(2.0, new double[]{0.42, 0.78, 0.63, 0.51, 0.9, 1.21, 1.45, 1.43});
        this.y.put(2.5, new double[]{0.425, 0.821, 0.699, 0.599, 1.022, 1.372, 1.652, 1.869, 2.019, 1.907});
        this.z.put(1.0, new double[]{0.42, 0.753});
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = M ^ l) ^ 0x5D5EB3CD609L;
        CallSite callSite = StringDecryptor.a("r", (long)-3292824345572229699L, (long)l);
        CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-3261471575817651423L, (long)l);
        if (callSite == null) return;
        try {
            if (callSite2 == false) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        this.L = true;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = false;
        callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-3337961232532970551L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = M ^ l) ^ 0x1336BA992C94L;
        CallSite callSite = StringDecryptor.a("r", (long)2941025754828064544L, (long)l);
        Object object = this.L;
        if (callSite != null) {
            if (!object) {
                return;
            }
            this.L = false;
            object = this.G.a();
        }
        CallSite callSite2 = callSite;
        if (l >= 0L) {
            if (callSite2 != null) {
                try {
                    if (!object) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = this.H.a();
            }
            callSite2 = callSite;
        }
        if (callSite2 == null) return;
        try {
            if (!object) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = true;
        object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)3112052294992861524L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RotationEvent rotationEvent) {
        boolean bl;
        long l = M ^ 0x75BF99069316L;
        long l10 = l ^ 0x7C7B69304735L;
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
            if (nu_.l.player == null) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            bl = this.G.a();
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
            if (!bl) return;
        }
        try {
            if (!lO.x.m(new Object[0])) return;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            this.a(objectArray);
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gO gO2) {
        ClientPacketListener clientPacketListener;
        double[] dArray;
        block80: {
            int n;
            float f;
            float f5;
            int n10;
            nu_ nu_2;
            nu_ nu_3;
            LinkedHashMap linkedHashMap;
            long l;
            long l10;
            block82: {
                cU cU2;
                Enum enum_;
                block79: {
                    block78: {
                        double d;
                        double d9;
                        double d10;
                        double d11;
                        boolean bl;
                        nu_ nu_4;
                        long l11;
                        block77: {
                            boolean bl2;
                            boolean bl3;
                            long l12;
                            long l13 = l12 = M ^ 0xB0064F749CAL;
                            l11 = l13 ^ 0xF2B0EC46F68L;
                            long l14 = l13 ^ 0x2C494C19DE9L;
                            l10 = l13 ^ 0x2B4CB90E5BB5L;
                            l = l13 ^ 0x126E7ADEBCB1L;
                            String string = ct_.b();
                            try {
                                if (nu_.l.player == null) {
                                    return;
                                }
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            try {
                                bl3 = this.G.a();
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
                                        try {
                                            throw new RuntimeException(matchException3);
                                        }
                                        catch (MatchException matchException4) {
                                            throw new RuntimeException(matchException4);
                                        }
                                    }
                                }
                            }
                            {
                                if (!bl3) break block77;
                                bl2 = lO.x.m(new Object[0]);
                            }
                            if (bl2) {
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l14;
                                this.a(objectArray);
                                return;
                            }
                        }
                        try {
                            try {
                                if (this.C.a() == false) return;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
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
                            nu_4 = this;
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l11;
                        if (!nu_4.a(objectArray)) {
                            return;
                        }
                        try {
                            if (this.A.a() == cU.Vanilla) {
                                return;
                            }
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        try {
                            bl = nu_.l.player.isUnderWater();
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
                            if (bl) return;
                        }
                        try {
                            try {
                                if (!(nu_.l.player.fallDistance < 0.1)) return;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            double d12 = nu_.l.player.getDeltaMovement().y - 0.5;
                            d11 = d12 == 0.0 ? 0 : (d12 < 0.0 ? -1 : 1);
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        try {
                            try {
                                if (d11 >= 0) return;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            double d13 = gO2.a(new Object[0]) - (double)this.D.a(new Object[0]).floatValue();
                            d10 = d13 == 0.0 ? 0 : (d13 > 0.0 ? 1 : -1);
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        try {
                            try {
                                if (d10 > 0) return;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            double d14 = gO2.a(new Object[0]) - 0.0;
                            d9 = d14 == 0.0 ? 0 : (d14 < 0.0 ? -1 : 1);
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        try {
                            try {
                                if (d9 < 0) return;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            double d15 = gO2.a(new Object[0]) - 0.6;
                            d = d15 == 0.0 ? 0 : (d15 < 0.0 ? -1 : 1);
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        if (d < 0) {
                            return;
                        }
                        try {
                            if (this.A.a() != cU.NCPStrict) break block78;
                        }
                        catch (MatchException matchException) {
                            try {
                                throw new RuntimeException(matchException);
                            }
                            catch (MatchException matchException7) {
                                throw new RuntimeException(matchException7);
                            }
                        }
                        {
                            if (!(gO2.a(new Object[0]) > 1.0)) break block78;
                            return;
                        }
                    }
                    linkedHashMap = null;
                    try {
                        if (this.A.a() != cU.NCP) break block79;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    linkedHashMap = this.y;
                    break block82;
                }
                try {
                    enum_ = this.A.a();
                    cU2 = cU.NCPStrict;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                if (enum_ == cU2) {
                    linkedHashMap = this.z;
                }
            }
            try {
                if (linkedHashMap == null) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = gO2.a(new Object[0]);
            objectArray[1] = l10;
            objectArray[0] = linkedHashMap;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = this.a(objectArray);
            objectArray2[0] = linkedHashMap;
            dArray = this.a(objectArray2);
            try {
                nu_3 = this;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException8) {
                    try {
                        throw new RuntimeException(matchException8);
                    }
                    catch (MatchException matchException9) {
                        try {
                            throw new RuntimeException(matchException9);
                        }
                        catch (MatchException matchException10) {
                            throw new RuntimeException(matchException10);
                        }
                    }
                }
            }
            {
                if (!nu_3.F.a().booleanValue()) break block80;
                nu_2 = this;
                n10 = 15;
                f5 = 1.0f;
                f = 1.0f;
                n = dArray.length;
            }
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = l;
            objectArray3[2] = (double)(f5 / (f * (float)n + 1.0f + (float)(this.A.a() == cU.NCPStrict ? 1 : 0)));
            objectArray3[1] = n10;
            objectArray3[0] = nu_2;
            uZ.a(objectArray3);
        }
        this.I = true;
        for (double d : dArray) {
            double d16;
            double d17;
            double d18;
            ServerboundMovePlayerPacket.Pos pos;
            ServerboundMovePlayerPacket.Pos pos2;
            ClientPacketListener clientPacketListener2;
            block83: {
                block81: {
                    try {
                        ServerboundMovePlayerPacket.Pos pos3;
                        clientPacketListener2 = nu_.l.player.connection;
                        pos2 = pos3;
                        pos = pos3;
                        d18 = nu_.l.player.getX();
                        d17 = nu_.l.player.getY();
                        if (!(gO2.a(new Object[0]) <= 1.0)) break block81;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    d16 = d * gO2.a(new Object[0]);
                    break block83;
                }
                d16 = d;
            }
            pos2(d18, d17 + d16, nu_.l.player.getZ(), true, nu_.l.player.horizontalCollision);
            clientPacketListener2.send(pos);
        }
        try {
            if (this.A.a() != cU.NCPStrict) return;
            clientPacketListener = nu_.l.player.connection;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        clientPacketListener.send(new ServerboundMovePlayerPacket.Pos(nu_.l.player.getX(), nu_.l.player.getY() + gO2.a(new Object[0]), nu_.l.player.getZ(), true, nu_.l.player.horizontalCollision));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gr_ gr_2) {
        block85: {
            boolean bl;
            boolean bl2;
            long l;
            block84: {
                block83: {
                    boolean bl3;
                    boolean bl4;
                    boolean bl5;
                    boolean bl6;
                    float f;
                    long l10;
                    block87: {
                        block82: {
                            double d;
                            double d9;
                            boolean bl7;
                            boolean bl8;
                            long l11;
                            block86: {
                                block81: {
                                    block80: {
                                        int n;
                                        block79: {
                                            block78: {
                                                nu_ nu_2;
                                                long l12;
                                                long l13 = l12 = M ^ 0x55AF23DF200BL;
                                                l11 = l13 ^ 0x518449EC06A9L;
                                                l = l13 ^ 0x38F26045F91EL;
                                                long l14 = l13 ^ 0x5C6BD3E9F428L;
                                                l10 = l13 ^ 0x4C8221A6777FL;
                                                String string = ct_.b();
                                                try {
                                                    if (nu_.l.player == null) {
                                                        return;
                                                    }
                                                }
                                                catch (MatchException matchException) {
                                                    throw new RuntimeException(matchException);
                                                }
                                                try {
                                                    nu_2 = this;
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
                                                    if (!nu_2.G.a().booleanValue()) break block78;
                                                    if (!lO.x.m(new Object[0])) break block78;
                                                }
                                                Object[] objectArray = new Object[1];
                                                objectArray[0] = l14;
                                                this.a(objectArray);
                                                return;
                                            }
                                            f = this.D.a(new Object[0]).floatValue();
                                            try {
                                                if (this.A.a() != cU.NCPStrict) break block79;
                                            }
                                            catch (MatchException matchException) {
                                                throw new RuntimeException(matchException);
                                            }
                                            f = 1.0f;
                                        }
                                        try {
                                            n = this.E.a(new Object[0]);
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
                                            if (n == 0) break block80;
                                            Object[] objectArray = new Object[2];
                                            objectArray[1] = (double)this.E.a(new Object[0]).intValue();
                                            objectArray[0] = l10;
                                            if (!this.K.a(objectArray)) break block81;
                                        }
                                    }
                                    bl8 = true;
                                    break block86;
                                }
                                bl8 = false;
                            }
                            bl6 = bl8;
                            try {
                                bl7 = nu_.l.player.isUnderWater();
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
                                if (bl7) break block82;
                            }
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l11;
                            try {
                                try {
                                    if (!this.a(objectArray)) break block82;
                                }
                                catch (MatchException matchException) {
                                    throw new RuntimeException(matchException);
                                }
                                double d10 = nu_.l.player.fallDistance - 0.1;
                                d9 = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            try {
                                try {
                                    if (d9 >= 0) break block82;
                                }
                                catch (MatchException matchException) {
                                    throw new RuntimeException(matchException);
                                }
                                double d11 = nu_.l.player.getDeltaMovement().y - 0.5;
                                d = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            try {
                                if (d >= 0) break block82;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            bl5 = true;
                            break block87;
                        }
                        bl5 = false;
                    }
                    boolean bl9 = bl5;
                    try {
                        Object[] objectArray = new Object[2];
                        objectArray[1] = 80.0;
                        objectArray[0] = l10;
                        bl4 = this.J.a(objectArray);
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException7) {
                            try {
                                throw new RuntimeException(matchException7);
                            }
                            catch (MatchException matchException8) {
                                throw new RuntimeException(matchException8);
                            }
                        }
                    }
                    {
                        if (!bl4 && this.A.a() != cU.Vanilla) break block83;
                    }
                    try {
                        try {
                            if (!bl6) break block83;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        bl3 = this.C.a();
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        if (!bl3) break block83;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        if (!bl9) break block83;
                        nu_.l.player.getAttribute(Attributes.STEP_HEIGHT).setBaseValue(f);
                        break block84;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException9) {
                            throw new RuntimeException(matchException9);
                        }
                    }
                }
                nu_.l.player.getAttribute(Attributes.STEP_HEIGHT).setBaseValue(0.6f);
            }
            try {
                if (this.A.a() == cU.Vanilla) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                bl2 = nu_.l.player.onGround();
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException10) {
                    try {
                        throw new RuntimeException(matchException10);
                    }
                    catch (MatchException matchException11) {
                        try {
                            throw new RuntimeException(matchException11);
                        }
                        catch (MatchException matchException12) {
                            try {
                                throw new RuntimeException(matchException12);
                            }
                            catch (MatchException matchException13) {
                                try {
                                    throw new RuntimeException(matchException13);
                                }
                                catch (MatchException matchException14) {
                                    throw new RuntimeException(matchException14);
                                }
                            }
                        }
                    }
                }
            }
            {
                if (!bl2) break block85;
                bl = this.I;
            }
            if (bl) {
                this.I = false;
                this.K.a(new Object[0]);
                if (this.F.a().booleanValue()) {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = this;
                    objectArray[0] = l;
                    uZ.b(objectArray);
                }
            }
        }
        try {
            if (nu_.l.player.onGround()) return;
            this.J.a(new Object[0]);
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    @EventHandler
    public void a(fV fV2) {
        long l = M ^ 0x20666F43009L;
        try {
            if (fV2.c instanceof ClientboundPlayerPositionPacket) {
                this.J.a(new Object[0]);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.L = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        block5: {
            LocalPlayer localPlayer;
            long l = M ^ 0x727CB4960091L;
            long l10 = l ^ 0x1F21F70CD984L;
            String string = ct_.b();
            Object[] objectArray = new Object[2];
            objectArray[1] = this;
            objectArray[0] = l10;
            uZ.b(objectArray);
            this.J.a(new Object[0]);
            this.I = false;
            String string2 = string;
            try {
                localPlayer = nu_.l.player;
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
                if (localPlayer == null) break block5;
            }
            nu_.l.player.getAttribute(Attributes.STEP_HEIGHT).setBaseValue(0.6f);
        }
    }

    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        M = 7686144262417L;
        P = new HashMap(13);
        x = new nu_();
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

