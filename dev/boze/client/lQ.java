/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.be_;
import dev.boze.client.bf_;
import dev.boze.client.bg_;
import dev.boze.client.dJ;
import dev.boze.client.e__;
import dev.boze.client.f0;
import dev.boze.client.f1;
import dev.boze.client.f4;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.fY;
import dev.boze.client.g5;
import dev.boze.client.gE;
import dev.boze.client.gH;
import dev.boze.client.lc_;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.nL;
import dev.boze.client.r1;
import dev.boze.client.rE;
import dev.boze.client.rI;
import dev.boze.client.rv_;
import dev.boze.client.s_;
import dev.boze.client.tl_;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lQ
extends Module {
    public static final lQ x;
    private final ModeOption y;
    private final FloatOption z;
    private final BooleanOption A;
    private final ModeOption B;
    private final IntOption C;
    private final BooleanOption D;
    private final BooleanOption E;
    private final BooleanOption F;
    private final DoubleOption G;
    private final BooleanOption H;
    private final DoubleOption I;
    private final DoubleOption J;
    private final BooleanOption K;
    private final ModeOption L;
    private final rE M;
    private final BooleanOption N;
    private final FloatOption O;
    private final rE P;
    private final rv_ Q;
    private rI R;
    private final BooleanOption S;
    private final BooleanOption T;
    private float U;
    private final g5 V;
    private final Timer W;
    private final Timer X;
    private final Timer Y;
    private final Timer Z;
    private boolean aa;
    private Timer ab;
    private Timer ac;
    private long ad;
    private final ConcurrentHashMap ae;
    private boolean af;
    private bg_ ag;
    private BlockPos ah;
    private final Timer ai;
    private static final long bb;
    private static final Map fb;
    private static final long mb;

    public lQ() {
        long l;
        long l10 = l = bb ^ 0x448A8ED9FE00L;
        long l11 = l10 ^ 0x2FD4E42DA622L;
        long l12 = l10 ^ 0x67B9187C31DL;
        super("AnchorTrigger", "Automatically clicks anchors", ModuleCategory.Legit, l12);
        this.y = new ModeOption("Mode", bf_.Normal, "Trigger mode\n - Normal: Default behavior\n - Once: Disables after exploding an anchor\n - OnceAuto: Once + places anchor on enable");
        this.z = new FloatOption("Jitter", 0.0f, 0.0f, 2.0f, 0.01f, "Mouse jitter amount");
        this.A = new BooleanOption("AutoSwap", true, "Automatically swap");
        this.B = new ModeOption("DefaultItem", be_.Any, "Default item to swap back to");
        this.C = new IntOption("Slot", 0, 0, 8, 1, "Default slot to swap back to", () -> {
            boolean bl;
            long l = bb ^ 0x641568A53E4DL;
            try {
                bl = this.B.a() == be_.Slot;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.D = new BooleanOption("Break", true, "Break anchors (right click without glowstone)");
        this.E = new BooleanOption("Glowstone", true, "Glowstone (right click with glowstone)");
        this.F = new BooleanOption("SafeAnchor", false, "Place glowstone block between you and anchor before exploding\nCharges anchor -> sneaks to place protection glowstone -> explodes");
        this.G = new DoubleOption("SafeDelay", 2.0, 0.0, 10.0, 0.01, "Sneak delay before/after placing protection (in ticks)", this.F::a);
        this.H = new BooleanOption("OnlyOwn", false, "Only break/glowstone anchors that you placed");
        this.I = new DoubleOption("BreakDelay", 10.0, 0.0, 20.0, 0.01, "Delay after breaking to break again");
        this.J = new DoubleOption("GlowstoneDelay", 10.0, 0.0, 20.0, 0.01, "Delay after placing glowstone to place again");
        this.K = new BooleanOption("OnlyWhenHolding", false, "Only place when holding right click");
        this.L = new ModeOption("PlaceClicking", e__.Normal, "Place (right) click mode");
        this.M = new rE("CPS", new int[]{4, 8}, 1, 20, 1, "Right clicks per second");
        this.N = new BooleanOption("Limit", false, "Limit clicks, strictly\nMakes high CPS harder to detect\n");
        this.O = new FloatOption("CooldownOffset", 0.0f, -2.5f, 2.5f, 0.05f, "The offset for vanilla clicking", () -> {
            boolean bl;
            long l = bb ^ 0x5122B02A377FL;
            try {
                bl = this.L.a() == e__.Vanilla;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.P = new rE("SwapDelay", new int[]{2, 5}, 0, 20, 1, "Delay after swapping to place");
        this.Q = new rv_("ReactionTime", new double[]{1.0, 3.0}, 0.0, 10.0, 0.01, "Reaction time in ticks for target changes");
        this.R = new rI("Anchor", tl_.a(new Object[0]), "Place anchor");
        this.S = new BooleanOption("DisableOnDeath", true, "Disable when you die");
        this.T = new BooleanOption("DisableOnTP", true, "Disable when you get teleported");
        this.U = 0.0f;
        this.V = new g5(this.L, this.M, this.N, this.O, l11);
        this.W = new Timer();
        this.X = new Timer();
        this.Y = new Timer();
        this.Z = new Timer();
        this.aa = false;
        this.ab = new Timer();
        this.ac = new Timer();
        this.ad = 0L;
        this.ae = new ConcurrentHashMap();
        this.af = true;
        this.ag = bg_.None;
        this.ah = null;
        this.ai = new Timer();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x7E7D264BDB3AL;
        this.U = 0.0f;
        this.af = true;
        CallSite callSite = StringDecryptor.a("r", (long)-388376601373636468L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-291456224408277334L, (long)l);
        lQ lQ2 = this;
        if (callSite != false) {
            block7: {
                try {
                    if (lQ2.y.a() != bf_.OnceAuto) break block7;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.aa = true;
                this.ac.a(new Object[0]);
                return;
            }
            lQ2 = this;
        }
        lQ2.aa = false;
    }

    @Override
    public void l() {
        long l = bb ^ 0x41B76895FD51L;
        long l10 = l ^ 0x3B746D43256CL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        this.a(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        block14: {
            block15: {
                block13: {
                    long l = (Long)objectArray[0];
                    l = bb ^ l;
                    CallSite callSite = StringDecryptor.a("r", (long)-2488380895134535833L, (long)l);
                    bg_ bg_2 = this.ag;
                    bg_ bg_3 = bg_.Sneaking;
                    if (callSite != false) {
                        try {
                            if (bg_2 == bg_3) break block13;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (l < 0L) break block14;
                        lQ lQ2 = this;
                        bg_2 = lQ2.ag;
                        bg_3 = bg_.Unsneaking;
                    }
                    if (bg_2 != bg_3) break block15;
                }
                lQ.l.options.keyShift.setDown(false);
            }
            this.ag = bg_.None;
            this.ah = null;
        }
    }

    @EventHandler
    public void a(RotationEvent rotationEvent) {
        block5: {
            boolean bl;
            block6: {
                long l = bb ^ 0x24C84F5F9DF4L;
                int n = nL.l();
                try {
                    if (rotationEvent.a(new Object[0]) == RotationMode.Grim) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    bl = this.H.a();
                    if (n != 0) break block5;
                    if (bl) break block6;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                return;
            }
            bl = this.ae.entrySet().removeIf(entry -> {
                long l;
                block2: {
                    block3: {
                        long l10 = bb ^ 0xA0800E876B9L;
                        int n = nL.l();
                        try {
                            long l11 = System.currentTimeMillis() - (Long)entry.getValue() - mb;
                            l = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                            if (n != 0) break block2;
                            if (l <= 0) break block3;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        l = 1;
                        break block2;
                    }
                    l = 0;
                }
                return (boolean)l;
            });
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
        block14: {
            lQ lQ2;
            int n;
            block13: {
                long l = bb ^ 0x57A0BFFB0D49L;
                int n10 = nL.l();
                try {
                    if (f02.g != dJ.Press) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    n = this.R.a(new Object[0]).c(new Object[0]);
                    if (n10 != 0) break block13;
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
                    if (n == 0) break block14;
                    n = this.R.a(new Object[0]).a(new Object[0]);
                }
            }
            try {
                if (n != f02.d) break block14;
                this.aa = true;
                lQ2 = this;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            lQ2.ac.a(new Object[0]);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(f1 f12) {
        block14: {
            lQ lQ2;
            int n;
            block13: {
                long l = bb ^ 0x153C3137C73BL;
                int n10 = nL.l();
                try {
                    if (f12.f != dJ.Press) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    n = this.R.a(new Object[0]).c(new Object[0]);
                    if (n10 != 0) break block13;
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
                    if (n != 0) break block14;
                    n = this.R.a(new Object[0]).a(new Object[0]);
                }
            }
            try {
                if (n != f12.d) break block14;
                this.aa = true;
                lQ2 = this;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            lQ2.ac.a(new Object[0]);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=53)
    public void a(f4 f42) {
        block13: {
            float f;
            int n;
            block12: {
                long l = bb ^ 0xC07A0368869L;
                n = nL.m();
                try {
                    float f5 = this.U - 0.0f;
                    f = f5 == 0.0f ? 0 : (f5 > 0.0f ? 1 : -1);
                    if (n == 0) break block12;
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
                    if (f <= 0) break block13;
                }
                f = (float)f42.a(new Object[0]);
            }
            if (f == false) {
                double d;
                double d9;
                block16: {
                    double d10;
                    double d11;
                    double d12;
                    block14: {
                        block15: {
                            d9 = (double)(this.U * this.z.a(new Object[0]).floatValue()) * Math.random();
                            d = (double)(this.U * this.z.a(new Object[0]).floatValue()) * Math.random();
                            try {
                                double d13 = Math.random() - 0.5;
                                d12 = d13 == 0.0 ? 0 : (d13 > 0.0 ? 1 : -1);
                                if (n == 0) break block14;
                                if (d12 <= 0) break block15;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            d9 *= -1.0;
                        }
                        try {
                            double d14 = Math.random() - 0.5;
                            d12 = d14 == 0.0 ? 0 : (d14 > 0.0 ? 1 : -1);
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                    }
                    try {
                        if (d12 <= 0) break block16;
                        d11 = d;
                        d10 = -1.0;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    d = d11 * d10;
                }
                f42.d += d9;
                f42.e += d;
                f42.b(new Object[]{true});
                this.U = 0.0f;
            }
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
    public void a(gE var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        boolean v16 = false;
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
        Object v52 = null;
        Object v53 = null;
        Object v54 = null;
        Object v55 = null;
        Object v56 = null;
        Object v57 = null;
        Object v58 = null;
        Object v59 = null;
        Object v6 = null;
        Object v60 = null;
        Object v61 = null;
        Object v62 = null;
        Object v63 = null;
        Object v64 = null;
        Object v65 = null;
        Object v66 = null;
        Object v67 = null;
        Object v68 = null;
        Object v69 = null;
        Object v7 = null;
        Object v70 = null;
        Object v71 = null;
        Object v72 = null;
        Object v73 = null;
        Object v74 = null;
        Object v75 = null;
        Object v76 = null;
        Object v77 = null;
        Object v78 = null;
        Object v79 = null;
        Object v8 = null;
        Object v80 = null;
        Object v81 = null;
        Object v82 = null;
        Object v83 = null;
        Object v84 = null;
        Object v85 = null;
        Object v86 = null;
        Object v87 = null;
        Object v88 = null;
        Object v89 = null;
        Object v9 = null;
        Object v90 = null;
        Object v91 = null;
        Object v92 = null;
        Object v93 = null;
        Object v94 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        Object var5_4 = null;
        Object var5_5 = null;
        Object var6_6 = null;
        Object var6_7 = null;
        Object var7_10 = null;
        Object var8_8 = null;
        Object var8_9 = null;
        block206: {
            block205: {
                block203: {
                    block204: {
                        block202: {
                            block201: {
                                block200: {
                                    block199: {
                                        block198: {
                                            var2_2 = lQ.bb ^ 103928599996488L;
                                            var4_3 = nL.m();
                                            try {
                                                if (!this.A.a().booleanValue()) {
                                                    return;
                                                }
                                            }
                                            catch (MatchException v0) {
                                                throw new RuntimeException(v0);
                                            }
                                            try {
                                                if (!this.aa) break block198;
                                            }
                                            catch (MatchException v1) {
                                                throw new RuntimeException(v1);
                                            }
                                            var5_4 = Items.RESPAWN_ANCHOR;
                                            try {
                                                v2 = lQ.l.player.getMainHandItem().getItem();
                                                v3 = var5_4;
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
                                                if (v2 == v3) return;
                                            }
                                            if (lQ.l.player.getOffhandItem().getItem() == var5_4) {
                                                return;
                                            }
                                            var6_6 = 0;
                                            while (var6_6 < 9) {
                                                try {
                                                    v6 = lQ.l;
                                                }
                                                catch (MatchException v7) {
                                                    try {
                                                        throw new RuntimeException(v7);
                                                    }
                                                    catch (MatchException v8) {
                                                        throw new RuntimeException(v8);
                                                    }
                                                }
                                                {
                                                    if (v6.player.getInventory().getItem(var6_6).getItem() != var5_4) { /* pseudo: GOTO lbl58 */ }
                                                }
                                                try {
                                                    ((KeyBindingAccessor)lQ.l.options.keyHotbarSlots[var6_6]).setClickCount(1);
                                                    this.W.a(new Object[0]);
                                                    this.P.g(new Object[0]);
                                                    return;
lbl58:
                                                    // 1 sources

                                                    ++var6_6;
                                                }
                                                catch (MatchException v9) {
                                                    throw new RuntimeException(v9);
                                                }
                                            }
                                            return;
                                        }
                                        try {
                                            v10 = this.F.a();
                                        }
                                        catch (MatchException v11) {
                                            throw new RuntimeException(v11);
                                        }
                                        if (v10) {
                                            try {
                                                v12 = this.ag;
                                                v13 = bg_.None;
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
                                                if (v12 == v13) break block199;
                                            }
                                            try {
                                                if (this.ag == bg_.Protected) break block199;
                                                v16 = true;
                                                break block200;
                                            }
                                            catch (MatchException v17) {
                                                throw new RuntimeException(v17);
                                            }
                                        }
                                    }
                                    v16 = false;
                                }
                                var5_5 = v16;
                                try {
                                    v18 = this.K.a();
                                }
                                catch (MatchException v19) {
                                    try {
                                        throw new RuntimeException(v19);
                                    }
                                    catch (MatchException v20) {
                                        throw new RuntimeException(v20);
                                    }
                                }
                                {
                                    if (!v18) break block201;
                                }
                                try {
                                    if (lQ.l.options.keyUse.isDown()) break block201;
                                }
                                catch (MatchException v21) {
                                    throw new RuntimeException(v21);
                                }
                                if (!var5_5) {
                                    return;
                                }
                            }
                            var6_7 = null;
                            try {
                                v22 = lQ.l.hitResult;
                            }
                            catch (MatchException v23) {
                                try {
                                    throw new RuntimeException(v23);
                                }
                                catch (MatchException v24) {
                                    throw new RuntimeException(v24);
                                }
                            }
                            {
                                if (v22 == null) return;
                            }
                            var8_8 = lQ.l.hitResult;
                            try {
                                v25 = var8_8;
                            }
                            catch (MatchException v26) {
                                try {
                                    throw new RuntimeException(v26);
                                }
                                catch (MatchException v27) {
                                    throw new RuntimeException(v27);
                                }
                            }
                            {
                                if (v25 instanceof BlockHitResult == false) return;
                            }
                            var7_10 = (BlockHitResult)var8_8;
                            try {
                                if (lQ.l.level.getBlockState(var7_10.getBlockPos()).getBlock() != Blocks.RESPAWN_ANCHOR) return;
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
                                        try {
                                            throw new RuntimeException(v30);
                                        }
                                        catch (MatchException v31) {
                                            throw new RuntimeException(v31);
                                        }
                                    }
                                }
                            }
                            {
                                v32 = this.H.a();
                                if (!v32) break block202;
                            }
                            if (!this.ae.containsKey(var7_10.getBlockPos())) {
                                return;
                            }
                        }
                        var8_9 = lQ.l.level.getBlockState(var7_10.getBlockPos()).getValue(RespawnAnchorBlock.CHARGE);
                        try {
                            v33 = var8_9;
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
                                    throw new RuntimeException(v36);
                                }
                            }
                        }
                        {
                            if (v33 != 0) break block203;
                            if (this.E.a().booleanValue()) break block204;
                            return;
                        }
                    }
                    var6_7 = Items.GLOWSTONE;
                    break block205;
                }
                try {
                    try {
                        if (var8_9 <= 0) break block205;
                    }
                    catch (MatchException v37) {
                        throw new RuntimeException(v37);
                    }
                    v38 = this.F.a();
                }
                catch (MatchException v39) {
                    throw new RuntimeException(v39);
                }
                try {
                    try {
                        if (!v38) { /* pseudo: GOTO lbl_1000 */ }
                    }
                    catch (MatchException v40) {
                        throw new RuntimeException(v40);
                    }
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
                {
                    if (this.ag == bg_.Charged) { /* pseudo: GOTO lbl_1000 */ }
                }
                try {
                    try {
                        if (this.ag == bg_.Sneaking) { /* pseudo: GOTO lbl_1000 */ }
                    }
                    catch (MatchException v44) {
                        throw new RuntimeException(v44);
                    }
                }
                catch (MatchException v45) {
                    try {
                        throw new RuntimeException(v45);
                    }
                    catch (MatchException v46) {
                        throw new RuntimeException(v46);
                    }
                }
                {
                    v47 = this.ag;
                }
                if (v47 == bg_.Unsneaking) lbl_1000:
                // 3 sources

                {
                    var6_7 = Items.GLOWSTONE;
                } else if (!this.D.a().booleanValue()) {
                    return;
                }
            }
            try {
                v48 = var6_7;
            }
            catch (MatchException v49) {
                try {
                    throw new RuntimeException(v49);
                }
                catch (MatchException v50) {
                    try {
                        throw new RuntimeException(v50);
                    }
                    catch (MatchException v51) {
                        try {
                            throw new RuntimeException(v51);
                        }
                        catch (MatchException v52) {
                            try {
                                throw new RuntimeException(v52);
                            }
                            catch (MatchException v53) {
                                throw new RuntimeException(v53);
                            }
                        }
                    }
                }
            }
            {
                if (v48 == null) { /* pseudo: GOTO lbl326 */ }
                if (lQ.l.player.getInventory().getSelectedItem().getItem() == var6_7) { /* pseudo: GOTO lbl326 */ }
            }
            if (lQ.l.player.getOffhandItem().getItem() == var6_7) { /* pseudo: GOTO lbl326 */ }
            for (var8_9 = 0; var8_9 < 9; ++var8_9) {
                try {
                    try {
                        v54 = lQ.l;
                    }
                    catch (MatchException v55) {
                        throw new RuntimeException(v55);
                    }
                }
                catch (MatchException v56) {
                    try {
                        throw new RuntimeException(v56);
                    }
                    catch (MatchException v57) {
                        throw new RuntimeException(v57);
                    }
                }
                {
                    if (v54.player.getInventory().getItem(var8_9).getItem() != var6_7) continue;
                }
                try {
                    ((KeyBindingAccessor)lQ.l.options.keyHotbarSlots[var8_9]).setClickCount(1);
                    this.W.a(new Object[0]);
                    this.P.g(new Object[0]);
                    break;
                }
                catch (MatchException v58) {
                    throw new RuntimeException(v58);
                }
            }
            try {
                return;
lbl326:
                // 3 sources

                v59 = var6_7;
            }
            catch (MatchException v60) {
                throw new RuntimeException(v60);
            }
            try {
                try {
                    if (v59 != null) return;
                }
                catch (MatchException v61) {
                    throw new RuntimeException(v61);
                }
                v62 = lQ.l.player.getInventory().getSelectedItem().getItem();
            }
            catch (MatchException v63) {
                throw new RuntimeException(v63);
            }
            try {
                if (v62 != Items.GLOWSTONE) return;
            }
            catch (MatchException v64) {
                try {
                    throw new RuntimeException(v64);
                }
                catch (MatchException v65) {
                    try {
                        throw new RuntimeException(v65);
                    }
                    catch (MatchException v66) {
                        throw new RuntimeException(v66);
                    }
                }
            }
            {
                if (this.B.a() != be_.Slot) break block206;
            }
            ((KeyBindingAccessor)lQ.l.options.keyHotbarSlots[this.C.a(new Object[0])]).setClickCount(1);
            this.W.a(new Object[0]);
            this.P.g(new Object[0]);
            return;
        }
        var8_9 = 0;
        while (var8_9 < 9) {
            block208: {
                block212: {
                    block211: {
                        block210: {
                            block209: {
                                block207: {
                                    try {
                                        v67 = this.B.a();
                                        v68 = be_.Any;
                                    }
                                    catch (MatchException v69) {
                                        try {
                                            throw new RuntimeException(v69);
                                        }
                                        catch (MatchException v70) {
                                            try {
                                                throw new RuntimeException(v70);
                                            }
                                            catch (MatchException v71) {
                                                try {
                                                    throw new RuntimeException(v71);
                                                }
                                                catch (MatchException v72) {
                                                    throw new RuntimeException(v72);
                                                }
                                            }
                                        }
                                    }
                                    {
                                        if (v67 != v68) break block207;
                                        if (lQ.l.player.getInventory().getItem(var8_9).getItem() != Items.GLOWSTONE) break block208;
                                    }
                                }
                                try {
                                    try {
                                        if (this.B.a() != be_.Crystal) break block209;
                                    }
                                    catch (MatchException v73) {
                                        throw new RuntimeException(v73);
                                    }
                                }
                                catch (MatchException v74) {
                                    try {
                                        throw new RuntimeException(v74);
                                    }
                                    catch (MatchException v75) {
                                        try {
                                            throw new RuntimeException(v75);
                                        }
                                        catch (MatchException v76) {
                                            throw new RuntimeException(v76);
                                        }
                                    }
                                }
                                {
                                    if (lQ.l.player.getInventory().getItem(var8_9).getItem() == Items.END_CRYSTAL) break block208;
                                }
                            }
                            try {
                                try {
                                    if (this.B.a() != be_.Gapple) break block210;
                                }
                                catch (MatchException v77) {
                                    throw new RuntimeException(v77);
                                }
                            }
                            catch (MatchException v78) {
                                try {
                                    throw new RuntimeException(v78);
                                }
                                catch (MatchException v79) {
                                    try {
                                        throw new RuntimeException(v79);
                                    }
                                    catch (MatchException v80) {
                                        try {
                                            throw new RuntimeException(v80);
                                        }
                                        catch (MatchException v81) {
                                            try {
                                                throw new RuntimeException(v81);
                                            }
                                            catch (MatchException v82) {
                                                throw new RuntimeException(v82);
                                            }
                                        }
                                    }
                                }
                            }
                            {
                                if (lQ.l.player.getInventory().getItem(var8_9).getItem() == Items.GOLDEN_APPLE) break block208;
                            }
                            if (lQ.l.player.getInventory().getItem(var8_9).getItem() == Items.ENCHANTED_GOLDEN_APPLE) break block208;
                        }
                        try {
                            try {
                                if (this.B.a() != be_.Sword) break block211;
                            }
                            catch (MatchException v83) {
                                throw new RuntimeException(v83);
                            }
                        }
                        catch (MatchException v84) {
                            try {
                                throw new RuntimeException(v84);
                            }
                            catch (MatchException v85) {
                                try {
                                    throw new RuntimeException(v85);
                                }
                                catch (MatchException v86) {
                                    throw new RuntimeException(v86);
                                }
                            }
                        }
                        {
                            if (lQ.l.player.getInventory().getItem(var8_9).is(ItemTags.SWORDS)) break block208;
                        }
                    }
                    try {
                        try {
                            if (this.B.a() != be_.Totem) break block212;
                        }
                        catch (MatchException v87) {
                            throw new RuntimeException(v87);
                        }
                    }
                    catch (MatchException v88) {
                        try {
                            throw new RuntimeException(v88);
                        }
                        catch (MatchException v89) {
                            try {
                                throw new RuntimeException(v89);
                            }
                            catch (MatchException v90) {
                                throw new RuntimeException(v90);
                            }
                        }
                    }
                    {
                        if (lQ.l.player.getInventory().getItem(var8_9).getItem() == Items.TOTEM_OF_UNDYING) break block208;
                    }
                }
                try {
                    if (this.B.a() == be_.Anchor) {
                    }
                    // pseudo: GOTO lbl531
                }
                catch (MatchException v91) {
                    try {
                        throw new RuntimeException(v91);
                    }
                    catch (MatchException v92) {
                        try {
                            throw new RuntimeException(v92);
                        }
                        catch (MatchException v93) {
                            throw new RuntimeException(v93);
                        }
                    }
                }
                {
                    if (lQ.l.player.getInventory().getItem(var8_9).getItem() != Items.RESPAWN_ANCHOR) { /* pseudo: GOTO lbl531 */ }
                }
            }
            ((KeyBindingAccessor)lQ.l.options.keyHotbarSlots[var8_9]).setClickCount(1);
            this.W.a(new Object[0]);
            this.P.g(new Object[0]);
            try {
                return;
lbl531:
                // 2 sources

                ++var8_9;
            }
            catch (MatchException v94) {
                throw new RuntimeException(v94);
            }
        }
    }

    /*
     * Exception decompiling
     */
    @EventHandler(priority=53)
    public void a(gH var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [104[CATCHBLOCK]], but top level block is 5[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fW var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var2_2 = 0L;
        Object var4_4 = null;
        Object var5_5 = null;
        Object var6_3 = null;
        block28: {
            block29: {
                block30: {
                    block27: {
                        var2_2 = lQ.bb ^ 133027381771294L;
                        var6_3 = var1_1.c;
                        var4_4 = nL.l();
                        try {
                            v0 = var6_3;
                            if (var4_4 != 0) break block27;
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
                            if (!(v0 instanceof ServerboundUseItemOnPacket)) break block28;
                        }
                        v0 = var6_3;
                    }
                    var5_5 = (ServerboundUseItemOnPacket)v0;
                    try {
                        v3 = this.H.a();
                        if (var4_4 != 0) break block29;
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
                                    throw new RuntimeException(v7);
                                }
                            }
                        }
                    }
                    {
                        if (!v3) break block30;
                        // pseudo: if (lQ.l.player.getItemInHand((InteractionHand)var5_5.getHand()).getItem() != Items.RESPAWN_ANCHOR) goto lbl55
                    }
lbl_1000:
                    // 1 sources

                    {
                        this.ae.put(var5_5.getHitResult().getBlockPos().relative(var5_5.getHitResult().getDirection()), System.currentTimeMillis());
                    }
                }
                try {
                    v3 = this.F.a();
                }
                catch (MatchException v8) {
                    throw new RuntimeException(v8);
                }
            }
            if (v3) {
                block31: {
                    try {
                        if (this.ag != bg_.None) break block28;
                        if (lQ.l.player.getItemInHand(var5_5.getHand()).getItem() != Items.GLOWSTONE) break block28;
                    }
                    catch (MatchException v9) {
                        throw new RuntimeException(v9);
                    }
                    var6_3 = var5_5.getHitResult().getBlockPos();
                    try {
                        if (var4_4 != 0) break block31;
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
                        if (lQ.l.level.getBlockState((BlockPos)var6_3).getBlock() != Blocks.RESPAWN_ANCHOR) break block28;
                    }
                    this.ag = bg_.Charged;
                    this.ah = var6_3;
                }
                this.ai.a(new Object[0]);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fY fY2) {
        block10: {
            boolean bl;
            long l;
            block9: {
                long l10 = bb ^ 0x34E236FB0DC6L;
                l = l10 ^ 0x18D136E1F072L;
                int n = nL.l();
                try {
                    bl = fY2.d instanceof DeathScreen;
                    if (n != 0) break block9;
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
                    if (!bl) break block10;
                    bl = this.S.a();
                }
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                this.m(objectArray);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fV fV2) {
        int n;
        long l;
        block25: {
            ClientboundPlayerPositionPacket clientboundPlayerPositionPacket;
            int n10;
            block24: {
                block23: {
                    Packet packet;
                    long l10;
                    block22: {
                        long l11;
                        long l12 = l11 = bb ^ 0x35BD42CF3610L;
                        l = l12 ^ 0x198E42D5CBA4L;
                        l10 = l12 ^ 0x5CC60FA406D9L;
                        Packet packet2 = fV2.c;
                        n10 = nL.l();
                        try {
                            packet = packet2;
                            if (n10 != 0) break block22;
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
                            if (!(packet instanceof ClientboundPlayerPositionPacket)) return;
                        }
                        packet = packet2;
                    }
                    clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet;
                    try {
                        n = this.T.a().booleanValue();
                        if (n10 != 0) break block23;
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
                        if (n == 0) return;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    n = r1.a(objectArray) ? 1 : 0;
                }
                try {
                    if (n10 != 0) break block24;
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
                    if (n == 0) return;
                }
                n = clientboundPlayerPositionPacket.relatives().contains((Object)Relative.X) ? 1 : 0;
            }
            try {
                if (n10 != 0) break block25;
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
                if (n == 0) return;
            }
            double d = lQ.l.player.position().distanceTo(clientboundPlayerPositionPacket.change().position()) - lc_.x.I.a(new Object[0]);
            n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        try {
            if (n <= 0) return;
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            this.m(objectArray);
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        long l;
        block29: {
            HitResult hitResult;
            long l10;
            block28: {
                long l11 = (Long)objectArray[0];
                long l12 = l11 = bb ^ l11;
                l10 = l12 ^ 0x578DE8B15B7DL;
                l = l12 ^ 0x611160CCDDF6L;
                CallSite callSite = StringDecryptor.a("r", (long)-8153350683426915127L, (long)l11);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = (double)this.ad;
                objectArray2[0] = l;
                boolean bl = this.ab.a(objectArray2);
                if (callSite == false) return bl;
                if (!bl) {
                    return false;
                }
                try {
                    if (lQ.l.player.getMainHandItem().getItem() == Items.RESPAWN_ANCHOR) break block28;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Minecraft minecraft = lQ.l;
                if (minecraft.player.getOffhandItem().getItem() != Items.RESPAWN_ANCHOR) {
                    return false;
                }
            }
            if (!((hitResult = lQ.l.hitResult) instanceof BlockHitResult)) {
                this.X.a(new Object[0]);
                this.Q.e(new Object[0]);
                return false;
            }
            BlockHitResult blockHitResult = (BlockHitResult)hitResult;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = blockHitResult.getBlockPos();
            objectArray3[0] = l10;
            try {
                if (!s_.e(objectArray3)) break block29;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            boolean bl = lQ.l.player.isShiftKeyDown();
            if (!bl) {
                return false;
            }
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = this.Q.d(new Object[0]) * 50.0;
        objectArray4[0] = l;
        return this.X.a(objectArray4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        Object object;
        block57: {
            block58: {
                long l;
                g5 g52;
                block49: {
                    CallSite callSite;
                    int n;
                    block50: {
                        Object object2;
                        block53: {
                            block54: {
                                block56: {
                                    int n10;
                                    block52: {
                                        block55: {
                                            block51: {
                                                lQ lQ2;
                                                int n11;
                                                long l10;
                                                KeyMapping keyMapping = (KeyMapping)objectArray[0];
                                                n = (Integer)objectArray[1];
                                                g52 = (g5)objectArray[2];
                                                gH gH2 = (gH)objectArray[3];
                                                int n12 = (Integer)objectArray[4];
                                                n10 = (Integer)objectArray[5];
                                                boolean bl = (Boolean)objectArray[6];
                                                long l11 = l10 = ((long)n << 48 | (long)n12 << 32 >>> 16 | (long)n10 << 48 >>> 48) ^ bb;
                                                long l12 = l11 ^ 0x5CAF29591988L;
                                                l = l11 ^ 0x30C82D6A47EFL;
                                                callSite = StringDecryptor.a("r", (long)3447627519275751026L, (long)l10);
                                                int n13 = keyMapping.isDown();
                                                if (callSite == false) {
                                                    block48: {
                                                        try {
                                                            if (n13 != 0) break block48;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        boolean bl2 = bl;
                                                        if (bl2) break block49;
                                                    }
                                                    Object[] objectArray2 = new Object[1];
                                                    objectArray2[0] = l12;
                                                    n13 = g52.a(objectArray2);
                                                }
                                                int n14 = n11 = n13;
                                                CallSite callSite2 = callSite;
                                                if (n10 >= 0) {
                                                    if (callSite2 == false) {
                                                        try {
                                                            if (n14 <= 0) break block50;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        n14 = ((KeyBindingAccessor)((Object)keyMapping)).getClickCount();
                                                    }
                                                    callSite2 = callSite;
                                                }
                                                if (callSite2 == false) {
                                                    try {
                                                        if (n14 != 0) break block50;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    ((KeyBindingAccessor)((Object)keyMapping)).setClickCount(1);
                                                    gH2.a(new Object[0]);
                                                    lQ2 = this;
                                                    if (callSite != false) break block51;
                                                    float f = lQ2.z.a(new Object[0]).floatValue() - 0.0f;
                                                    n14 = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
                                                }
                                                if (n14 <= 0) break block55;
                                                lQ2 = this;
                                            }
                                            lQ2.U += 1.0f;
                                        }
                                        Item item = lQ.l.player.getMainHandItem().getItem();
                                        Item item2 = Items.GLOWSTONE;
                                        if (n10 > 0 && callSite == false) {
                                            try {
                                                if (item == item2) break block52;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            item = lQ.l.player.getOffhandItem().getItem();
                                            item2 = Items.GLOWSTONE;
                                        }
                                        if (item != item2) break block56;
                                    }
                                    try {
                                        this.Z.a(new Object[0]);
                                        object2 = callSite;
                                        if (n10 < 0) break block53;
                                        if (object2 == false) break block54;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                }
                                this.Y.a(new Object[0]);
                            }
                            object2 = true;
                        }
                        return (boolean)object2;
                    }
                    object = callSite;
                    if (n < 0) break block57;
                    if (object == false) break block58;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l;
                g52.a(objectArray3);
            }
            object = false;
        }
        return (boolean)object;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        bb = 58507351424209L;
        fb = new HashMap(13);
        long l = bb ^ 0x2077E4AFF90BL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -7726160312302061199L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                mb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new lQ();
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

