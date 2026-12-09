/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.ChatUtility;
import dev.boze.client.DoubleOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.ct_;
import dev.boze.client.cv_;
import dev.boze.client.dJ;
import dev.boze.client.dx_;
import dev.boze.client.f0;
import dev.boze.client.f1;
import dev.boze.client.fV;
import dev.boze.client.gT;
import dev.boze.client.gc_;
import dev.boze.client.nJ;
import dev.boze.client.ph_;
import dev.boze.client.qk_;
import dev.boze.client.qx_;
import dev.boze.client.r1;
import dev.boze.client.rI;
import dev.boze.client.rt_;
import dev.boze.client.tl_;
import dev.boze.client.us_;
import dev.boze.client.uv_;
import dev.boze.client.uw_;
import dev.boze.client.we_;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class m8
extends Module {
    public static final m8 x;
    private final BooleanOption y;
    private final rt_ z;
    private final BooleanOption A;
    private final rt_ B;
    private final DoubleOption C;
    private final DoubleOption D;
    private final BooleanOption E;
    private final ModeOption F;
    private final rI G;
    private final we_ H;
    private us_ I;
    private boolean J;
    private BlockPos K;
    private uw_ L;
    private static final long M;
    private static final Map P;
    private static final long Q;

    private m8() {
        long l;
        long l10 = l = M ^ 0x523D6768B249L;
        long l11 = l10 ^ 0x6745DC94C384L;
        long l12 = l10 ^ 0x65CA4E8A9BB7L;
        super("ClickFly", "Automatically flies to the block you're looking at\nWon't work on most servers, apart from:\n - Servers with no anti-cheat\n - Servers where Trident GrimDisabler works\n", ModuleCategory.Movement, l12);
        this.y = new BooleanOption("Render", true, "Render the block you're looking at");
        this.z = new rt_(l11, "Color", qx_.i, "Color for blocks", (Option)this.y);
        this.A = new BooleanOption("RenderDest", true, "Render the block you're flying to");
        this.B = new rt_(l11, "DestColor", qx_.i, "Color for destination", (Option)this.A);
        this.C = new DoubleOption("MaxDist", 64.0, 4.5, 256.0, 0.5, "Max distance to teleport to");
        this.D = new DoubleOption("Speed", 5.0, 3.0, 10.0, 0.01, "Maximum speed to move at\nAround 5 works consistently on 2b2t\n");
        this.E = new BooleanOption("AlwaysTop", false, "Always fly to the top of the block");
        this.F = new ModeOption("Mode", cv_.RightClick, "Mode to use for ClickFly\n - Once: Teleports you to the block you're looking at on enable\n - RightClick: Teleports you to the block you're looking at when you right click\n - Bind: Teleports you to the block you're looking at when you press the bind key\n");
        this.G = new rI("Bind", tl_.b(new Object[]{(int)Q}), "Bind for ClickFly", () -> {
            boolean bl;
            long l = M ^ 0x15EE0A0FD648L;
            try {
                bl = this.F.a() == cv_.Bind;
            }
            catch (MatchException matchException) {
                throw m8.a((Exception)matchException);
            }
            return bl;
        });
        this.H = new we_(true, true, true, false);
        this.I = null;
        this.J = false;
        this.K = null;
        this.L = null;
        this.j(new Object[]{new Option[]{this.y}});
    }

    private void a(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = M ^ l) ^ 0x466E36B8A794L;
        long l11 = l10 >>> 8;
        int n = (int)(l10 << 56 >>> 56);
        this.I = new us_(blockPos, l11, this.H, (byte)n);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block8: {
            block9: {
                block7: {
                    m8 m82;
                    block6: {
                        long l = (Long)objectArray[0];
                        this.I = null;
                        CallSite callSite = StringDecryptor.a("r", (long)-452416080885410232L, (long)l);
                        m82 = this;
                        if (callSite == null) break block7;
                        try {
                            if (m82.F.a() != cv_.Once) break block6;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        this.J = true;
                        if (l <= 0L) break block8;
                        break block9;
                    }
                    m82 = this;
                }
                m82.J = false;
            }
            this.L = null;
            this.K = null;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gT gT2) {
        HitResult hitResult;
        m8 m82;
        long l;
        long l10;
        long l11;
        block25: {
            m8 m83;
            long l12;
            long l13 = l12 = M ^ 0x50557C3610FDL;
            l11 = l13 ^ 0x23FDD61D6A00L;
            l10 = l13 ^ 0x7FD843D4D508L;
            l = l13 ^ 0x6E1B56190852L;
            long l14 = l13 ^ 0x38AACD0F94C6L;
            String string = ct_.b();
            try {
                m83 = this;
            }
            catch (MatchException matchException) {
                try {
                    throw m8.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    try {
                        throw m8.a((Exception)matchException2);
                    }
                    catch (MatchException matchException3) {
                        try {
                            throw m8.a((Exception)matchException3);
                        }
                        catch (MatchException matchException4) {
                            throw m8.a((Exception)matchException4);
                        }
                    }
                }
            }
            {
                if (m83.L == null) break block25;
                if (this.A.a() == false) return;
            }
            try {
                if (this.K == null) return;
                Object[] objectArray = new Object[5];
                objectArray[4] = 0;
                objectArray[3] = dx_.Full;
                objectArray[2] = l14;
                objectArray[1] = this.B.a(new Object[0]);
                objectArray[0] = new AABB(this.K);
                gT2.d.f(objectArray);
                return;
            }
            catch (MatchException matchException) {
                try {
                    throw m8.a((Exception)matchException);
                }
                catch (MatchException matchException5) {
                    throw m8.a((Exception)matchException5);
                }
            }
        }
        try {
            try {
                if (this.y.a() == false) return;
            }
            catch (MatchException matchException) {
                throw m8.a((Exception)matchException);
            }
            m82 = this;
        }
        catch (MatchException matchException) {
            throw m8.a((Exception)matchException);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        HitResult hitResult2 = m82.a(objectArray);
        try {
            if (hitResult2 == null) return;
        }
        catch (MatchException matchException) {
            throw m8.a((Exception)matchException);
        }
        try {
            try {
                if (!(hitResult2 instanceof BlockHitResult)) return;
            }
            catch (MatchException matchException) {
                throw m8.a((Exception)matchException);
            }
            hitResult = hitResult2;
        }
        catch (MatchException matchException) {
            throw m8.a((Exception)matchException);
        }
        BlockHitResult blockHitResult = (BlockHitResult)hitResult;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = blockHitResult;
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = l10;
        objectArray3[2] = gT2.d;
        objectArray3[1] = this.a(objectArray2);
        objectArray3[0] = new AABB(blockHitResult.getBlockPos());
        this.b(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gc_ gc_2) {
        Object object;
        block64: {
            long l;
            long l10;
            block60: {
                boolean bl;
                long l11;
                long l12;
                block63: {
                    boolean bl2;
                    long l13;
                    long l14;
                    block62: {
                        us_ us_2;
                        block61: {
                            m8 m82;
                            uw_ uw_2;
                            long l15;
                            long l16 = l15 = M ^ 0xC2128914624L;
                            l10 = l16 ^ 0x400048C2AC3CL;
                            long l17 = l16 ^ 0x2BAA4621C047L;
                            long l18 = l16 ^ 0x7F8982BA3CD9L;
                            long l19 = l16 ^ 0x326F02BE5E8BL;
                            l12 = l16 ^ 0x2E698470E362L;
                            l = l16 ^ 0x85F3B67DBE9L;
                            l14 = l16 ^ 0x2A5EE0A12A5BL;
                            l13 = l16 ^ 0x113921D71D25L;
                            l11 = l16 ^ 0x2653198BCE27L;
                            String string = ct_.b();
                            try {
                                uw_2 = this.L;
                            }
                            catch (MatchException matchException) {
                                try {
                                    throw m8.a((Exception)matchException);
                                }
                                catch (MatchException matchException2) {
                                    try {
                                        throw m8.a((Exception)matchException2);
                                    }
                                    catch (MatchException matchException3) {
                                        try {
                                            throw m8.a((Exception)matchException3);
                                        }
                                        catch (MatchException matchException4) {
                                            throw m8.a((Exception)matchException4);
                                        }
                                    }
                                }
                            }
                            {
                                if (uw_2 != null) break block60;
                                m82 = this;
                            }
                            if (m82.J) {
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l18;
                                object = this.a(objectArray);
                                try {
                                    if (object == null) break block61;
                                }
                                catch (MatchException matchException) {
                                    try {
                                        throw m8.a((Exception)matchException);
                                    }
                                    catch (MatchException matchException5) {
                                        try {
                                            throw m8.a((Exception)matchException5);
                                        }
                                        catch (MatchException matchException6) {
                                            throw m8.a((Exception)matchException6);
                                        }
                                    }
                                }
                                {
                                    Object object2 = object;
                                    if (!(object2 instanceof BlockHitResult)) break block61;
                                }
                                BlockHitResult blockHitResult = (BlockHitResult)object;
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = l19;
                                objectArray2[0] = blockHitResult;
                                BlockPos blockPos = blockHitResult.getBlockPos().relative(this.a(objectArray2));
                                Object[] objectArray3 = new Object[2];
                                objectArray3[1] = l17;
                                objectArray3[0] = blockPos;
                                this.a(objectArray3);
                                this.K = blockPos;
                                this.J = false;
                            }
                        }
                        try {
                            us_2 = this.I;
                        }
                        catch (MatchException matchException) {
                            try {
                                throw m8.a((Exception)matchException);
                            }
                            catch (MatchException matchException7) {
                                try {
                                    throw m8.a((Exception)matchException7);
                                }
                                catch (MatchException matchException8) {
                                    try {
                                        throw m8.a((Exception)matchException8);
                                    }
                                    catch (MatchException matchException9) {
                                        throw m8.a((Exception)matchException9);
                                    }
                                }
                            }
                        }
                        {
                            if (us_2 != null) break block62;
                            if (this.F.a() != cv_.Once) return;
                        }
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l10;
                        objectArray[0] = false;
                        this.n(objectArray);
                        return;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l14;
                    this.I.a(objectArray);
                    try {
                        bl2 = this.I.r(new Object[0]);
                    }
                    catch (MatchException matchException) {
                        try {
                            throw m8.a((Exception)matchException);
                        }
                        catch (MatchException matchException10) {
                            try {
                                throw m8.a((Exception)matchException10);
                            }
                            catch (MatchException matchException11) {
                                try {
                                    throw m8.a((Exception)matchException11);
                                }
                                catch (MatchException matchException12) {
                                    throw m8.a((Exception)matchException12);
                                }
                            }
                        }
                    }
                    {
                        if (!bl2) break block63;
                        Object[] objectArray4 = new Object[4];
                        objectArray4[3] = new Object[0];
                        objectArray4[2] = "Unable to find path";
                        objectArray4[1] = this.a();
                        objectArray4[0] = l13;
                        ChatUtility.i(objectArray4);
                        this.I = null;
                        if (this.F.a() != cv_.Once) return;
                    }
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = l10;
                    objectArray5[0] = false;
                    this.n(objectArray5);
                    return;
                }
                try {
                    bl = this.I.q(new Object[0]);
                }
                catch (MatchException matchException) {
                    throw m8.a((Exception)matchException);
                }
                try {
                    if (bl) {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l12;
                        Object[] objectArray6 = new Object[4];
                        objectArray6[3] = (double)this.D.a(new Object[0]);
                        objectArray6[2] = 3.0;
                        objectArray6[1] = this.I.b(objectArray);
                        objectArray6[0] = l11;
                        this.L = uv_.a(objectArray6);
                        this.I = null;
                    }
                }
                catch (MatchException matchException) {
                    throw m8.a((Exception)matchException);
                }
            }
            try {
                if (this.L == null) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw m8.a((Exception)matchException);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            object = this.L.a(objectArray);
            try {
                try {
                    if (object != null) break block64;
                }
                catch (MatchException matchException) {
                    throw m8.a((Exception)matchException);
                }
            }
            catch (MatchException matchException) {
                try {
                    throw m8.a((Exception)matchException);
                }
                catch (MatchException matchException13) {
                    try {
                        throw m8.a((Exception)matchException13);
                    }
                    catch (MatchException matchException14) {
                        throw m8.a((Exception)matchException14);
                    }
                }
            }
            {
                this.L = null;
                if (this.F.a() != cv_.Once) return;
            }
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = l10;
            objectArray7[0] = false;
            this.n(objectArray7);
            return;
        }
        gc_2.e = object;
        m8.l.player.setDeltaMovement(Vec3.ZERO);
        gc_2.f = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fV fV2) {
        block12: {
            m8 m82;
            long l = M ^ 0x2B3C2B063903L;
            long l10 = l ^ 0x671D4B55D31BL;
            String string = ct_.b();
            try {
                if (!(fV2.c instanceof ClientboundPlayerPositionPacket)) break block12;
            }
            catch (MatchException matchException) {
                try {
                    throw m8.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    try {
                        throw m8.a((Exception)matchException2);
                    }
                    catch (MatchException matchException3) {
                        throw m8.a((Exception)matchException3);
                    }
                }
            }
            {
                if (this.L == null) break block12;
            }
            this.L = null;
            try {
                try {
                    if (this.F.a() != cv_.Once) break block12;
                }
                catch (MatchException matchException) {
                    throw m8.a((Exception)matchException);
                }
                m82 = this;
            }
            catch (MatchException matchException) {
                throw m8.a((Exception)matchException);
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = false;
            m82.n(objectArray);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(f0 f02) {
        m8 m82;
        long l;
        block17: {
            long l10;
            long l11 = l10 = M ^ 0x6DBBBA3CF09CL;
            long l12 = l11 ^ 0x71C6C1EBD4B6L;
            l = l11 ^ 0x6BB453C86EF2L;
            String string = ct_.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                if (!r1.a(objectArray)) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw m8.a((Exception)matchException);
            }
            try {
                if (f02.g != dJ.Press) return;
            }
            catch (MatchException matchException) {
                try {
                    throw m8.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    throw m8.a((Exception)matchException2);
                }
            }
            {
                if (m8.l.gui.screen() == null) break block17;
                return;
            }
        }
        try {
            m82 = this;
        }
        catch (MatchException matchException) {
            try {
                throw m8.a((Exception)matchException);
            }
            catch (MatchException matchException3) {
                throw m8.a((Exception)matchException3);
            }
        }
        {
            if (m82.F.a() != cv_.Bind) return;
        }
        try {
            try {
                Object[] objectArray = new Object[3];
                objectArray[2] = f02.d;
                objectArray[1] = true;
                objectArray[0] = l;
                if (!this.G.a(new Object[0]).b(objectArray)) return;
            }
            catch (MatchException matchException) {
                throw m8.a((Exception)matchException);
            }
            m8 m83 = this;
        }
        catch (MatchException matchException) {
            throw m8.a((Exception)matchException);
        }
        m83.J = true;
    }

    /*
     * Unable to fully structure code
     */
    @EventHandler
    public void a(f1 var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object[] v10 = new Object[0];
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
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        Object var9_6 = null;
        block37: {
            block36: {
                block35: {
                    block34: {
                        block33: {
                            v0 = var2_2 = m8.M ^ 21250046183157L;
                            var4_3 = v0 ^ 16693776835295L;
                            var6_4 = v0 ^ 23485963360411L;
                            var8_5 = ct_.b();
                            try {
                                v1 = new Object[1];
                                v1[0] = var4_3;
                                if (!r1.a(v1)) {
                                    return;
                                }
                            }
                            catch (Exception v2) {
                                throw m8.a((Exception)v2);
                            }
                            if (var1_1.f != dJ.Press) { /* pseudo: GOTO lbl28 */ }
                            {
                                if (true) { // pseudo catch (Exception v3)
                                    throw m8.a((Exception)v3);
                                }
                            }
                            try {
                                if (m8.l.gui.screen() == null) break block33;
lbl28:
                                // 2 sources

                                return;
                            }
                            catch (Exception v4) {
                                throw m8.a((Exception)v4);
                            }
                        }
                        v5 = this.F.a();
                        v6 = cv_.Bind;
                        {
                            if (true) { // pseudo catch (Exception v7)
                                throw m8.a((Exception)v7);
                            }
                        }
                        if (v5 == v6) {
                            break block34;
                        }
                        // pseudo: GOTO lbl75
                    }
                    v8 = this;
                    break block35;
                    if (true) { // pseudo catch (Exception v9)
                        throw m8.a((Exception)v9);
                    }
                }
                v10 = new Object[3];
                v10[2] = var1_1.d;
                v10[1] = true;
                v10[0] = var6_4;
                if (v8.G.a(new Object[0]).b(v10)) {
                    break block36;
                }
                // pseudo: GOTO lbl75
                if (true) { // pseudo catch (Exception v11)
                    throw m8.a((Exception)v11);
                }
            }
            try {
                this.J = true;
                break block37;
                if (true) { // pseudo catch (Exception v12)
                    throw m8.a((Exception)v12);
                }
lbl75:
                // 2 sources

                v13 = this;
            }
            catch (Exception v14) {
                throw m8.a((Exception)v14);
            }
            if (v13.F.a() != cv_.RightClick) break block37;
            {
                if (true) { // pseudo catch (Exception v15)
                    throw m8.a((Exception)v15);
                }
            }
            // pseudo: try [egrp 9[TRYBLOCK] [21 : 262->286)] {
            {
lbl89:
                // 1 sources

                if (var1_1.d != 1) break block37;
            }
lbl91:
            // 1 sources

            if (true) { // pseudo catch (Exception v16)
                throw m8.a((Exception)v16);
            }
            try {
                block39: {
                    block38: {
                        try {
                            if (!(m8.l.player.getMainHandItem().getItem() instanceof BlockItem)) break block38;
                        }
                        catch (Exception v17) {
                            throw m8.a((Exception)v17);
                        }
                        return;
                    }
                    try {
                        v18 = m8.l.player.getOffhandItem().getItem() instanceof BlockItem;
                    }
                    catch (Exception v19) {
                        throw m8.a((Exception)v19);
                    }
                    if (v18) {
                        return;
                    }
                    try {
                        if (m8.l.player.getMainHandItem().getUseAnimation() == ItemUseAnimation.NONE) break block39;
                    }
                    catch (Exception v20) {
                        throw m8.a((Exception)v20);
                    }
                    return;
                }
                if (m8.l.player.getOffhandItem().getUseAnimation() != ItemUseAnimation.NONE) {
                    return;
                }
                this.J = true;
            }
            catch (Exception var9_6) {
                // empty catch block
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] objectArray) {
        long l;
        qk_ qk_2;
        AABB aABB;
        block20: {
            aABB = (AABB)objectArray[0];
            Direction direction = (Direction)objectArray[1];
            qk_2 = (qk_)objectArray[2];
            long l10 = (Long)objectArray[3];
            l = (l10 = M ^ l10) ^ 0x742F582A9FCL;
            CallSite callSite = StringDecryptor.a("r", (long)-4351691109974627221L, (long)l10);
            if (callSite == null) return;
            try {
                if (direction == null) break block20;
            }
            catch (MatchException matchException) {
                try {
                    throw matchException;
                }
                catch (MatchException matchException2) {
                    throw StringDecryptor.a("r", (Object)matchException2, (long)-4174680154379951476L, (long)l10);
                }
            }
            if (l10 < 0L) return;
            switch (ph_.a[direction.ordinal()]) {
                case 1: {
                    aABB = new AABB(aABB.minX, aABB.minY, aABB.minZ, aABB.maxX, aABB.minY, aABB.maxZ);
                    if (l10 <= 0L) return;
                    break;
                }
                case 2: {
                    aABB = new AABB(aABB.minX, aABB.maxY, aABB.minZ, aABB.maxX, aABB.maxY, aABB.maxZ);
                    if (l10 <= 0L) return;
                    break;
                }
                case 3: {
                    aABB = new AABB(aABB.minX, aABB.minY, aABB.minZ, aABB.maxX, aABB.maxY, aABB.minZ);
                    if (l10 < 0L) return;
                    break;
                }
                case 4: {
                    aABB = new AABB(aABB.minX, aABB.minY, aABB.maxZ, aABB.maxX, aABB.maxY, aABB.maxZ);
                    if (l10 <= 0L) return;
                    break;
                }
                case 5: {
                    aABB = new AABB(aABB.maxX, aABB.minY, aABB.minZ, aABB.maxX, aABB.maxY, aABB.maxZ);
                    if (l10 <= 0L) return;
                    break;
                }
                case 6: {
                    aABB = new AABB(aABB.minX, aABB.minY, aABB.minZ, aABB.minX, aABB.maxY, aABB.maxZ);
                }
            }
        }
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = 0;
        objectArray2[3] = dx_.Full;
        objectArray2[2] = l;
        objectArray2[1] = this.z.a(new Object[0]);
        objectArray2[0] = aABB;
        qk_2.f(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        M = 70576972097586L;
        P = new HashMap(13);
        long l = M ^ 0xBD688D406C8L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -4068801429473235514L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                Q = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new m8();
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

