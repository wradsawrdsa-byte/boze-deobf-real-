/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.cV;
import dev.boze.client.ct_;
import dev.boze.client.fV;
import dev.boze.client.g1;
import dev.boze.client.gd_;
import dev.boze.client.ge_;
import dev.boze.client.gr_;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixin.EntityVelocityUpdateS2CPacketAccessor;
import dev.boze.client.r1;
import dev.boze.client.s_;
import dev.boze.client.uL;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class nx_
extends Module {
    public static final nx_ x;
    public final ModeOption y;
    private final ModeOption z;
    private final DoubleOption A;
    private final ModeOption B;
    public final ModeOption C;
    public final DoubleOption D;
    public final BooleanOption E;
    private final BooleanOption F;
    private final BooleanOption G;
    private final BooleanOption H;
    private final BooleanOption I;
    private Timer J;
    private int K;
    public boolean L;
    private int M;
    private int N;
    private static final long O;
    private static final Map R;
    private static final long S;

    public nx_() {
        long l;
        long l10 = l = O ^ 0x49EF388F06F3L;
        long l11 = l10 ^ 0x29D9B8514245L;
        long l12 = l10 ^ 0x6B16CE886DEAL;
        super("Velocity", "Cancels unwanted velocity", ModuleCategory.Movement, l12);
        this.y = new ModeOption("Mode", RotationMode.NCP, "Velocity mode\n - NCP: Normal velocity for NCP\n - Grim: Grim velocity bypass\nGrim only works InBlocks/InBlocksS on some servers\nSet Knockback/Explosions to that if needed\n");
        this.z = new ModeOption("Knockback", cV.Always, "Cancel velocity from hits\n - Off: Don't cancel\n - Always: Always cancel\n - InBlocks: Cancel when in blocks\n - InBlocksS: Cancel when in blocks and still\n - OnlyStill: Cancel when still\n");
        this.A = new DoubleOption("Percentage", 1.0, 0.01, 1.0, 0.01, "Percentage of knockback velocity to cancel", l11, this.z);
        this.B = new ModeOption("Entities", cV.Always, "Cancel velocity from entity collision\n - Off: Don't cancel\n - Always: Always cancel\n - InBlocks: Cancel when in blocks\n - InBlocksS: Cancel when in blocks and still\n - OnlyStill: Cancel when still\n");
        this.C = new ModeOption("Explosions", cV.Always, "Cancel velocity from explosions\n - Off: Don't cancel\n - Always: Always cancel\n - InBlocks: Cancel when in blocks\n - InBlocksS: Cancel when in blocks and still\n - OnlyStill: Cancel when still\n");
        this.D = new DoubleOption("Percentage", 1.0, 0.01, 1.0, 0.01, "Percentage of explosion velocity to cancel", l11, this.C);
        this.E = new BooleanOption("WallPacket", false, "Continues to send Grim velocity bypass packet in walls\nNot needed, if you take velocity in walls, try enable this\nIf this rubber-bands you, disable it\n", () -> {
            boolean bl;
            long l = O ^ 0x401B1DF25474L;
            try {
                bl = this.y.a() == RotationMode.Grim;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.F = new BooleanOption("ModulePrio", true, "Give other modules priority over velocity\nWill reduce velocity's consistency slightly\n", () -> {
            nx_ nx_2;
            long l = O ^ 0x730F2FBE79ECL;
            String string = ct_.b();
            try {
                nx_2 = this;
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
                if (nx_2.y.a() != RotationMode.Grim) return false;
            }
            try {
                if (this.E.a() == false) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.G = new BooleanOption("Blocks", true, "Cancel velocity from being pushed out of blocks");
        this.H = new BooleanOption("InWater", true, "Cancel velocity in water");
        this.I = new BooleanOption("InLava", true, "Cancel velocity in lava");
        this.J = new Timer();
        this.L = false;
        this.N = 0;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.K = this.N;
    }

    @Override
    public String b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return ((RotationMode)this.y.a()).toString();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gr_ gr_2) {
        float f;
        float f5;
        double d;
        double d9;
        double d10;
        ServerboundMovePlayerPacket.PosRot posRot;
        ServerboundMovePlayerPacket.PosRot posRot2;
        Connection connection;
        block23: {
            boolean bl;
            boolean bl2;
            nx_ nx_2;
            long l = O ^ 0x69711F7A9D83L;
            long l10 = l ^ 0x6002BB48FB4EL;
            String string = ct_.b();
            try {
                nx_2 = this;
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
                if (nx_2.y.a() != RotationMode.Grim) return;
            }
            try {
                bl2 = this.L;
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
                if (!bl2) return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            try {
                try {
                    if (!r1.a(objectArray)) return;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                this.L = false;
                bl = this.E.a();
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                try {
                    if (bl) break block23;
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
                    throw new RuntimeException(matchException4);
                }
            }
            {
                if (nx_.l.level.noCollision(nx_.l.player.getBoundingBox())) break block23;
            }
            return;
        }
        if (this.M > 0) return;
        AABB aABB = nx_.l.player.getBoundingBox();
        BlockPos blockPos = BlockPos.containing(aABB.getCenter().x(), aABB.minY, aABB.getCenter().z());
        try {
            ServerboundMovePlayerPacket.PosRot posRot3;
            connection = nx_.l.player.connection.getConnection();
            posRot2 = posRot3;
            posRot = posRot3;
            d10 = nx_.l.player.getX();
            d9 = nx_.l.player.getY();
            d = nx_.l.player.getZ();
            f5 = ((ClientPlayerEntityAccessor)((Object)nx_.l.player)).getLastYawClient();
            f = this.E.a() != false ? 89.0f : ((ClientPlayerEntityAccessor)((Object)nx_.l.player)).getLastPitchClient();
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        posRot2(d10, d9, d, f5, f, nx_.l.player.onGround(), nx_.l.player.horizontalCollision);
        connection.send(posRot, null);
        nx_.l.player.connection.send(new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.STOP_DESTROY_BLOCK, blockPos, Direction.DOWN, 0));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler(priority=10000)
    public void a(RotationEvent rotationEvent) {
        long l;
        block5: {
            nx_ nx_2;
            long l10 = O ^ 0x2719532D20A2L;
            l = l10 ^ 0x1EF0312A6985L;
            String string = ct_.b();
            try {
                nx_2 = this;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (!nx_2.F.a().booleanValue()) break block5;
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = rotationEvent;
        this.c(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=21)
    public void b(RotationEvent rotationEvent) {
        boolean bl;
        long l = O ^ 0x7EFA168266C8L;
        long l10 = l ^ 0x471374852FEFL;
        String string = ct_.b();
        try {
            bl = this.F.a();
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
            if (rotationEvent.a(new Object[0])) return;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = rotationEvent;
            this.c(objectArray);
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
    private void c(Object[] objectArray) {
        nx_ nx_2;
        CallSite callSite;
        long l;
        long l10;
        RotationEvent rotationEvent;
        block16: {
            rotationEvent = (RotationEvent)objectArray[0];
            l10 = (Long)objectArray[1];
            l = (l10 = O ^ l10) ^ 0x79C7D1978A27L;
            callSite = StringDecryptor.a("r", (long)5713301672237277369L, (long)l10);
            Enum enum_ = rotationEvent.a(new Object[0]);
            RotationMode rotationMode = RotationMode.Grim;
            if (callSite != null) {
                try {
                    if (enum_ != rotationMode) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                nx_2 = this;
                if (l10 <= 0L) break block16;
                enum_ = nx_2.y.a();
                rotationMode = RotationMode.Grim;
            }
            if (enum_ != rotationMode) return;
            nx_2 = this;
        }
        Object object = nx_2.E.a();
        if (l10 >= 0L && callSite != null) {
            try {
                if (!object) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)5598757026594648100L, (long)l10);
        }
        if (!object) return;
        rotationEvent.e = nx_.l.player.getYRot();
        rotationEvent.f = 89.0f;
        rotationEvent.a(new Object[0]);
    }

    @EventHandler
    public void a(g1 g12) {
        this.K = 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ge_ ge_2) {
        block24: {
            nx_ nx_2;
            long l;
            long l10 = l = O ^ 0x189278D6A468L;
            long l11 = l10 ^ 0x11E1DCE4C2A5L;
            long l12 = l10 ^ 0x70C4DF42622AL;
            String string = ct_.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l11;
                if (!r1.a(objectArray)) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                try {
                    if (nx_.l.player.tickCount < 5) {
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
                try {
                    if (this.G.a() == false) return;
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
                nx_2 = this;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            if (!nx_2.a(objectArray)) return;
            try {
                if (this.y.a() != RotationMode.Grim) break block24;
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
                if (!ge_2.d) break block24;
                return;
            }
        }
        ge_2.b(new Object[]{true});
    }

    @EventHandler
    public void a(gd_ gd_2) {
        long l;
        block10: {
            block9: {
                long l10;
                long l11 = l10 = O ^ 0x4D82C6A44FF1L;
                long l12 = l11 ^ 0x44F16296293CL;
                l = l11 ^ 0x1FFBE18CCBD4L;
                String string = ct_.b();
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l12;
                    if (r1.a(objectArray)) break block9;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                return;
            }
            try {
                try {
                    if (nx_.l.player.tickCount >= 5) break block10;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        try {
            if (((cV)this.B.a()).a(objectArray)) {
                gd_2.a(new Object[0]);
            }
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
    public boolean a(Object[] objectArray) {
        CallSite callSite;
        boolean bl;
        block24: {
            CallSite callSite2;
            block25: {
                block26: {
                    boolean bl2;
                    block23: {
                        long l = (Long)objectArray[0];
                        long l10 = (l = O ^ l) ^ 0x341BA71A0A5AL;
                        callSite2 = StringDecryptor.a("r", (long)-4599045867502391332L, (long)l);
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l10;
                        bl2 = r1.a(objectArray2);
                        if (callSite2 != null) {
                            try {
                                if (!bl2) {
                                    return false;
                                }
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            bl2 = nx_.l.player.isInWater();
                        }
                        if (callSite2 == null) return bl2;
                        try {
                            if (bl2) break block23;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        bl = nx_.l.player.isUnderWater();
                        callSite = callSite2;
                        if (l <= 0L) break block24;
                        if (callSite == null) break block25;
                        if (!bl) break block26;
                    }
                    bl2 = this.H.a();
                    return bl2;
                }
                bl = nx_.l.player.isInLava();
            }
            callSite = callSite2;
        }
        if (callSite == null) return bl;
        try {
            if (!bl) return true;
            return this.I.a();
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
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
    public void a(fV var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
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
        Object[] v25 = new Object[0];
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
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
        Object var12_7 = null;
        Object var13_8 = null;
        Object var14_9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block57: {
            block58: {
                block56: {
                    block55: {
                        block53: {
                            v0 = var2_2 = nx_.O ^ 118640466298116L;
                            var4_3 = v0 ^ 108390058288073L;
                            var6_4 = v0 ^ 41353669860988L;
                            var8_5 = v0 ^ 36322907158964L;
                            var10_6 = v0 ^ 63350867296545L;
                            var12_7 = ct_.b();
                            try {
                                v1 = var1_1.c instanceof ClientboundPlayerPositionPacket;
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
                                if (!v1) break block53;
                            }
                            this.N = ((ClientboundPlayerPositionPacket)var1_1.c).id();
                        }
                        v4 = new Object[1];
                        v4[0] = var4_3;
                        try {
                            if (!r1.a(v4)) {
                                return;
                            }
                        }
                        catch (MatchException v5) {
                            throw new RuntimeException(v5);
                        }
                        try {
                            try {
                                if (nx_.l.player.tickCount < 5) {
                                    return;
                                }
                            }
                            catch (MatchException v6) {
                                throw new RuntimeException(v6);
                            }
                        }
                        catch (MatchException v7) {
                            throw new RuntimeException(v7);
                        }
                        try {
                            try {
                                if (this.M <= 0) break block55;
                            }
                            catch (MatchException v8) {
                                throw new RuntimeException(v8);
                            }
                            --this.M;
                            return;
                        }
                        catch (MatchException v9) {
                            throw new RuntimeException(v9);
                        }
                    }
                    try {
                        try {
                            if (!(var1_1.c instanceof ClientboundSetEntityMotionPacket)) { /* pseudo: GOTO lbl131 */ }
                        }
                        catch (MatchException v10) {
                            throw new RuntimeException(v10);
                        }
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
                        if (((ClientboundSetEntityMotionPacket)var1_1.c).id() != nx_.l.player.getId()) { /* pseudo: GOTO lbl131 */ }
                    }
                    v15 = new Object[1];
                    v15[0] = var10_6;
                    v16 = ((cV)this.z.a()).a(v15);
                    if (!v16) { /* pseudo: GOTO lbl131 */ }
                    this.L = true;
                    var13_8 = (EntityVelocityUpdateS2CPacketAccessor)var1_1.c;
                    try {
                        v17 = this.A.a(new Object[0]);
                        v18 = 1.0;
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
                        if (v17 != v18) break block56;
                    }
                    var1_1.a(new Object[0]);
                    break block58;
                }
                var14_9 = 1.0 - this.A.a(new Object[0]);
                var13_8.setMovement(var13_8.getMovement().scale(var14_9));
            }
            try {
                return;
lbl131:
                // 3 sources

                v22 = var1_1.c instanceof ClientboundPlayerPositionPacket;
            }
            catch (MatchException v23) {
                throw new RuntimeException(v23);
            }
            try {
                try {
                    if (v22 == false) return;
                }
                catch (MatchException v24) {
                    throw new RuntimeException(v24);
                }
                v25 = new Object[1];
                v25[0] = var4_3;
                v26 = r1.a(v25);
            }
            catch (MatchException v27) {
                throw new RuntimeException(v27);
            }
            try {
                if (v26 == false) return;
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
            {
                if (this.y.a() != RotationMode.Grim) break block57;
            }
            this.M = (int)nx_.S;
        }
        try {
            v31 = new Object[2];
            v31[1] = 1500.0;
            v31[0] = var8_5;
            if (this.J.a(v31) != false) return;
            v32 = new Object[2];
            v32[1] = var6_4;
            v32[0] = (ClientboundPlayerPositionPacket)var1_1.c;
            uL.a(v32);
            return;
        }
        catch (MatchException v33) {
            throw new RuntimeException(v33);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    static {
        O = 93727540161237L;
        R = new HashMap(13);
        long l = O ^ 0x46A991AA7E2L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 2811381718214010332L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                S = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new nx_();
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

