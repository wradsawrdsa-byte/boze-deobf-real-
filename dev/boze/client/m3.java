/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.a__;
import dev.boze.client.cp_;
import dev.boze.client.cq_;
import dev.boze.client.ct_;
import dev.boze.client.f4;
import dev.boze.client.fV;
import dev.boze.client.gE;
import dev.boze.client.gH;
import dev.boze.client.gc_;
import dev.boze.client.hc_;
import dev.boze.client.hd_;
import dev.boze.client.lc_;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.nd_;
import dev.boze.client.pg_;
import dev.boze.client.qV;
import dev.boze.client.r1;
import dev.boze.client.rv_;
import dev.boze.client.t5;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class m3
extends Module {
    public static final m3 x;
    private final ModeOption y;
    private final FloatOption z;
    private final rv_ A;
    private final ModeOption B;
    private final IntOption C;
    private final pg_ D;
    public final t5 E;
    public final qV F;
    private final Timer G;
    private final Timer H;
    private final Timer I;
    private BlockPos J;
    private boolean K;
    private static final long L;
    private static final Map O;

    private cp_ a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = L ^ l) ^ 0x3D8123EDE2B9L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        if (StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)objectArray2, (long)189003475146905502L, (long)l) != false) {
            return cp_.Ghost;
        }
        return (cp_)this.y.a();
    }

    public m3() {
        long l = L ^ 0x18D22804DC35L;
        long l10 = l ^ 0x48F6D81D119DL;
        super("AntiVoid", "Tries to prevent you from falling into the void", ModuleCategory.Movement, l10);
        this.y = new ModeOption("Mode", cp_.Ghost, "Anti void mode\n - Ghost: Use this on legit/pvp servers - be cautious, staff may notice you're using AntiVoid\n - Anarchy: Use this on anarchy servers (like 2b2t)\n", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = L ^ 0x329168634370L;
                    long l10 = l ^ 0x4FA2D5ACA915L;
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
        this.z = new FloatOption("FallDistance", 0.0f, 0.0f, 3.0f, 0.1f, "Fall distance to activate at\n0 is highly recommended in order to pearl before it's too late", () -> {
            boolean bl;
            long l = L ^ 0x4D2A518800F8L;
            long l10 = l ^ 0x2A7B6D080440L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cp_.Ghost;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.A = new rv_("AimSpeed", new double[]{2.5, 4.5}, 0.1, 10.0, 0.1, "Aim speed", () -> {
            boolean bl;
            long l = L ^ 0x2C7899A30745L;
            long l10 = l ^ 0x4B29A52303FDL;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cp_.Ghost;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.B = new ModeOption("Type", cq_.Packet, "Anti void type\n - Packet: Sends invalid position packets\n - PacketFloat: \"Floats\" above bedrock using packets\n - Hover: Stops all vertical movement\n - Motion: Adds upwards motion\n - Flight: Toggles flight module", () -> {
            boolean bl;
            long l = L ^ 0x7BDF42FCA7A8L;
            long l10 = l ^ 0x1C8E7E7CA310L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cp_.Anarchy;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.C = new IntOption("Offset", 0, 0, 20, 1, "Activates this amount of blocks under void", () -> {
            boolean bl;
            long l = L ^ 0x457DE30AAA41L;
            long l10 = l ^ 0x222CDF8AAEF9L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cp_.Anarchy;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.D = new pg_(this);
        this.E = new t5();
        this.F = new qV(Vector3d::new);
        this.G = new Timer();
        this.H = new Timer();
        this.I = new Timer();
        this.J = null;
        this.K = false;
        this.p = true;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.K = false;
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
        Object[] v0 = new Object[0];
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
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_4 = null;
        Object var7_5 = null;
        Object var8_6 = null;
        block51: {
            block50: {
                block49: {
                    var2_2 = m3.L ^ 40073761743244L;
                    var4_3 = var2_2 ^ 73819126850868L;
                    var6_4 = ct_.b();
                    try {
                        v0 = new Object[1];
                        v0[0] = var4_3;
                        if (this.a(v0) != cp_.Ghost) return;
                    }
                    catch (MatchException v1) {
                        try {
                            throw new RuntimeException(v1);
                        }
                        catch (MatchException v2) {
                            try {
                                throw new RuntimeException(v2);
                            }
                            catch (MatchException v3) {
                                throw new RuntimeException(v3);
                            }
                        }
                    }
                    {
                        cfr_temp_0 = m3.l.player.fallDistance - (double)this.z.a(new Object[0]).floatValue();
                        if ((cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1)) < 0) return;
                    }
                    try {
                        try {
                            if (this.K != false) return;
                        }
                        catch (MatchException v4) {
                            throw new RuntimeException(v4);
                        }
                        v5 = m3.l.level.noCollision(m3.l.player.getBoundingBox().setMinY(m3.l.level.getMinY()));
                    }
                    catch (MatchException v6) {
                        throw new RuntimeException(v6);
                    }
                    try {
                        try {
                            if (v5 == false) return;
                        }
                        catch (MatchException v7) {
                            throw new RuntimeException(v7);
                        }
                    }
                    catch (MatchException v8) {
                        try {
                            throw new RuntimeException(v8);
                        }
                        catch (MatchException v9) {
                            throw new RuntimeException(v9);
                        }
                    }
                    {
                        v10 = m3.l.player.isCreative();
                    }
                    try {
                        if (v10 != false) return;
                        v11 = m3.l.player;
                    }
                    catch (MatchException v12) {
                        throw new RuntimeException(v12);
                    }
                    var7_5 = v11.getMainHandItem();
                    try {
                        v13 = var7_5;
                    }
                    catch (MatchException v14) {
                        try {
                            throw new RuntimeException(v14);
                        }
                        catch (MatchException v15) {
                            try {
                                throw new RuntimeException(v15);
                            }
                            catch (MatchException v16) {
                                try {
                                    throw new RuntimeException(v16);
                                }
                                catch (MatchException v17) {
                                    throw new RuntimeException(v17);
                                }
                            }
                        }
                    }
                    {
                        if (v13.isEmpty()) break block49;
                        if (var7_5.getItem() == Items.ENDER_PEARL) break block50;
                    }
                }
                var7_5 = m3.l.player.getOffhandItem();
            }
            try {
                v18 = var7_5.isEmpty();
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
                if (v18) break block51;
                if (var7_5.getItem() == Items.ENDER_PEARL) return;
            }
        }
        var8_6 = 0;
        while (var8_6 < 9) {
            try {
                v22 = m3.l;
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
                if (v22.player.getInventory().getItem(var8_6).getItem() != Items.ENDER_PEARL) { /* pseudo: GOTO lbl137 */ }
            }
            try {
                ((KeyBindingAccessor)m3.l.options.keyHotbarSlots[var8_6]).setClickCount(1);
                return;
lbl137:
                // 1 sources

                ++var8_6;
            }
            catch (MatchException v25) {
                throw new RuntimeException(v25);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=200)
    public void a(f4 f42) {
        ItemStack itemStack;
        ItemStack itemStack2;
        long l;
        long l10;
        long l11;
        long l12;
        block60: {
            block59: {
                ItemStack itemStack3;
                boolean bl;
                boolean bl2;
                boolean bl3;
                long l13;
                long l14 = l13 = L ^ 0x30A9DA57A281L;
                long l15 = l14 ^ 0x4B07787B62FDL;
                l12 = l14 ^ 0x66CC90C50F1EL;
                l11 = l14 ^ 0x839CBC29D82L;
                l10 = l14 ^ 0x369E45D219BEL;
                l = l14 ^ 0x460FE034AB22L;
                long l16 = l14 ^ 0x57F8E6D7A639L;
                long l17 = l14 ^ 0x89AEB6AF880L;
                String string = ct_.b();
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l15;
                    bl3 = r1.a(objectArray);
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
                    if (!bl3) return;
                }
                try {
                    if (f42.a(new Object[0])) return;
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
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l16;
                    if (this.a(objectArray) != cp_.Ghost) return;
                }
                try {
                    bl2 = this.K;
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
                    if (bl2) return;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = 300.0;
                objectArray[0] = l17;
                try {
                    try {
                        if (!this.I.a(objectArray)) return;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = m3.l.player.isCreative();
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    if (bl) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    try {
                        if (!(m3.l.player.fallDistance >= (double)this.z.a(new Object[0]).floatValue())) return;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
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
                    if (!m3.l.level.noCollision(m3.l.player.getBoundingBox().setMinY(m3.l.level.getMinY()))) return;
                }
                itemStack2 = m3.l.player.getMainHandItem();
                try {
                    itemStack3 = itemStack2;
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
                            try {
                                throw new RuntimeException(matchException8);
                            }
                            catch (MatchException matchException9) {
                                throw new RuntimeException(matchException9);
                            }
                        }
                    }
                }
                {
                    if (itemStack3.isEmpty()) break block59;
                    if (itemStack2.getItem() == Items.ENDER_PEARL) break block60;
                }
            }
            itemStack2 = m3.l.player.getOffhandItem();
        }
        try {
            try {
                if (itemStack2.isEmpty()) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            itemStack = itemStack2;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (itemStack.getItem() != Items.ENDER_PEARL) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        hc_ hc_2 = new hc_(m3.l.player);
        try {
            if (hc_2 == null) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        Vec3 vec3 = this.a(objectArray);
        try {
            if (vec3 == null) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = m3.l.player.getEyePosition().add(vec3);
        objectArray2[0] = m3.l.player.getEyePosition();
        hc_ hc_3 = hd_.a(objectArray2);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = this.A.a();
        objectArray3[1] = l12;
        objectArray3[0] = hc_3;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l10;
        hc_ hc_4 = hc_2.e(objectArray3).b(objectArray4);
        hc_ hc_5 = hc_4.h(new Object[]{hc_2});
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = hc_5;
        objectArray5[0] = l;
        Pair[] pairArray = hc_.a(objectArray5);
        f42.d += ((Double)pairArray[0].getFirst()).doubleValue();
        f42.e += ((Double)pairArray[0].getSecond()).doubleValue();
        f42.b(new Object[]{true});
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
        Object v1 = null;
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
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object[] v38 = new Object[0];
        Object[] v39 = new Object[0];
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
        Object v56 = null;
        Object v57 = null;
        Object v58 = null;
        Object v59 = null;
        Object v6 = null;
        Object v60 = null;
        Object[] v7 = new Object[0];
        Object[] v8 = new Object[0];
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        Object var16_9 = null;
        Object var17_10 = null;
        Object var17_11 = null;
        Object var18_12 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block109: {
            block108: {
                block107: {
                    block106: {
                        block105: {
                            block104: {
                                block103: {
                                    block102: {
                                        v0 = var2_2 = m3.L ^ 37346608092107L;
                                        var4_3 = v0 ^ 98544388299083L;
                                        var6_4 = v0 ^ 12739242890436L;
                                        var8_5 = v0 ^ 77680184596339L;
                                        var10_6 = v0 ^ 32069297698032L;
                                        var12_7 = v0 ^ 28331188832714L;
                                        var14_8 = v0 ^ 123307045881936L;
                                        var16_9 = ct_.b();
                                        try {
                                            v1 = this;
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
                                                        throw new RuntimeException(v5);
                                                    }
                                                }
                                            }
                                        }
                                        {
                                            if (!v1.K) break block102;
                                            v6 = this;
                                        }
                                        v7 = new Object[2];
                                        v7[1] = 5000.0;
                                        v7[0] = var12_7;
                                        if (v6.H.a(v7)) {
                                            this.K = false;
                                        }
                                    }
                                    try {
                                        v8 = new Object[1];
                                        v8[0] = var8_5;
                                        if (this.a(v8) != cp_.Ghost) return;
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
                                        v12 = new Object[2];
                                        v12[1] = var4_3;
                                        v12[0] = a__.Vanilla;
                                        if (var1_1.a(v12) != false) return;
                                    }
                                    try {
                                        try {
                                            if (this.K != false) return;
                                        }
                                        catch (MatchException v13) {
                                            throw new RuntimeException(v13);
                                        }
                                        v14 = new Object[2];
                                        v14[1] = 300.0;
                                        v14[0] = var12_7;
                                        v15 = this.I.a(v14);
                                    }
                                    catch (MatchException v16) {
                                        throw new RuntimeException(v16);
                                    }
                                    try {
                                        try {
                                            if (v15 == false) return;
                                        }
                                        catch (MatchException v17) {
                                            throw new RuntimeException(v17);
                                        }
                                        v18 = m3.l.player.isCreative();
                                    }
                                    catch (MatchException v19) {
                                        throw new RuntimeException(v19);
                                    }
                                    try {
                                        if (v18) {
                                            return;
                                        }
                                    }
                                    catch (MatchException v20) {
                                        throw new RuntimeException(v20);
                                    }
                                    try {
                                        try {
                                            if (!(m3.l.player.fallDistance >= (double)this.z.a(new Object[0]).floatValue())) { /* pseudo: GOTO lbl_1000 */ }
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
                                        v24 = m3.l.level.noCollision(m3.l.player.getBoundingBox().setMinY(m3.l.level.getMinY()));
                                    }
                                    if (!v24) { /* pseudo: GOTO lbl_1000 */ }
                                    v25 = new Object[1];
                                    v25[0] = var6_4;
                                    this.D.a(v25);
                                    var17_10 = m3.l.player.getMainHandItem();
                                    try {
                                        v26 = var17_10;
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
                                    {
                                        if (v26.isEmpty()) break block103;
                                        if (var17_10.getItem() == Items.ENDER_PEARL) break block104;
                                    }
                                }
                                var17_10 = m3.l.player.getOffhandItem();
                            }
                            try {
                                try {
                                    if (var17_10.isEmpty() != false) return;
                                }
                                catch (MatchException v31) {
                                    throw new RuntimeException(v31);
                                }
                                v32 = var17_10;
                            }
                            catch (MatchException v33) {
                                throw new RuntimeException(v33);
                            }
                            try {
                                if (v32.getItem() != Items.ENDER_PEARL) {
                                    return;
                                }
                            }
                            catch (MatchException v34) {
                                throw new RuntimeException(v34);
                            }
                            try {
                                v35 = this;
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
                                v38 = new Object[5];
                                v38[4] = 0.0;
                                v38[3] = 0.0;
                                v38[2] = var17_10;
                                v38[1] = var10_6;
                                v38[0] = m3.l.player;
                                if (v35.E.a(v38)) break block105;
                                return;
                            }
                        }
                        v39 = new Object[1];
                        v39[0] = var14_8;
                        this.D.b(v39);
                        try {
                            v40 = this.D.d;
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
                                    try {
                                        throw new RuntimeException(v43);
                                    }
                                    catch (MatchException v44) {
                                        try {
                                            throw new RuntimeException(v44);
                                        }
                                        catch (MatchException v45) {
                                            throw new RuntimeException(v45);
                                        }
                                    }
                                }
                            }
                        }
                        {
                            if (v40 != null) break block106;
                            if (this.D.e == null) { /* pseudo: GOTO lbl294 */ }
                        }
                    }
                    try {
                        if (this.D.d == null) break block107;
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
                                throw new RuntimeException(v48);
                            }
                        }
                    }
                    {
                        if (this.D.d.getDirection() == Direction.UP) break block107;
                        return;
                    }
                }
                v49 = new Object[2];
                v49[1] = Math.random() * 100.0;
                v49[0] = var12_7;
                if (!this.G.a(v49)) break block109;
                var18_12 = m3.l.options.keyUse;
                try {
                    v50 = (KeyBindingAccessor)var18_12;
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
                    if (v50.getClickCount() != 0) break block108;
                }
                ((KeyBindingAccessor)var18_12).setClickCount(1);
                var1_1.a(new Object[0]);
                this.K = true;
                this.H.a(new Object[0]);
            }
            try {
                break block109;
lbl294:
                // 1 sources

                v53 = this;
            }
            catch (MatchException v54) {
                throw new RuntimeException(v54);
            }
            v53.G.a(new Object[0]);
        }
        try {
            return;
        }
        catch (MatchException v55) {
            try {
                throw new RuntimeException(v55);
            }
            catch (MatchException v56) {
                throw new RuntimeException(v56);
            }
        }
lbl_1000:
        // 2 sources

        {
            v57 = m3.l.player.onGround();
        }
        try {
            if (v57 == false) return;
            v58 = m3.l.player;
        }
        catch (MatchException v59) {
            throw new RuntimeException(v59);
        }
        var17_11 = BlockPos.containing(v58.position()).below();
        try {
            if (m3.l.level.getBlockState(var17_11).isAir() != false) return;
            this.J = var17_11;
            return;
        }
        catch (MatchException v60) {
            throw new RuntimeException(v60);
        }
    }

    @EventHandler
    public void a(fV fV2) {
        block4: {
            long l = L ^ 0x675CE2F4665AL;
            String string = ct_.b();
            try {
                try {
                    if (!(fV2.c instanceof ClientboundPlayerPositionPacket)) break block4;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                this.K = false;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            this.I.a(new Object[0]);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=200)
    public void a(gc_ gc_2) {
        block35: {
            block34: {
                long l;
                block33: {
                    block32: {
                        long l10;
                        long l11 = l10 = L ^ 0x169A5F37337AL;
                        l = l11 ^ 0x3D68E69F3D34L;
                        long l12 = l11 ^ 0x71CB63B737C2L;
                        String string = ct_.b();
                        try {
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l12;
                            if (this.a(objectArray) != cp_.Anarchy) {
                                return;
                            }
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        int n = m3.l.level.getMinY() - this.C.a(new Object[0]);
                        try {
                            if (!(m3.l.player.position().y + gc_2.e.y <= (double)n)) return;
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
                            if (this.B.a() != cq_.Packet) break block32;
                        }
                        m3.l.player.connection.send(new ServerboundMovePlayerPacket.Pos(m3.l.player.getX(), 999.0, m3.l.player.getZ(), true, m3.l.player.horizontalCollision));
                        m3.l.player.connection.send(new ServerboundMovePlayerPacket.Pos(m3.l.player.getX(), 999.0, m3.l.player.getZ(), false, m3.l.player.horizontalCollision));
                        m3.l.player.connection.send(new ServerboundMovePlayerPacket.Pos(Math.random() * 5.8E7 - 2.9E7, 999.0, Math.random() * 5.8E7 - 2.9E7, true, m3.l.player.horizontalCollision));
                        m3.l.player.connection.send(new ServerboundMovePlayerPacket.Pos(Math.random() * 5.8E7 - 2.9E7, 999.0, Math.random() * 5.8E7 - 2.9E7, false, m3.l.player.horizontalCollision));
                        return;
                    }
                    try {
                        try {
                            if (this.B.a() != cq_.Motion) break block33;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        gc_2.e = new Vec3(gc_2.e.x, 0.4, gc_2.e.z);
                        gc_2.f = true;
                        return;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException5) {
                            throw new RuntimeException(matchException5);
                        }
                    }
                }
                try {
                    try {
                        if (this.B.a() != cq_.Flight) break block34;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l;
                    objectArray[0] = true;
                    nd_.x.n(objectArray);
                    return;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException6) {
                        throw new RuntimeException(matchException6);
                    }
                }
            }
            try {
                try {
                    if (this.B.a() != cq_.Hover) break block35;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                gc_2.e = new Vec3(gc_2.e.x, 0.0, gc_2.e.z);
                gc_2.f = true;
                return;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException7) {
                    throw new RuntimeException(matchException7);
                }
            }
        }
        if (this.B.a() != cq_.PacketFloat) return;
        int n = 0;
        while (n < 20) {
            m3.l.player.connection.send(new ServerboundMovePlayerPacket.Pos(m3.l.player.getX(), m3.l.player.getY(), m3.l.player.getZ(), false, m3.l.player.horizontalCollision));
            ++n;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    // removed duplicate method

    private float b(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        double d10 = (Double)objectArray[2];
        double d11 = (Double)objectArray[3];
        double d12 = d9 * (d10 * d10);
        d11 = 2.0 * d11 * (d * d);
        d11 = d9 * (d12 + d11);
        d11 = Math.sqrt(d * d * d * d - d11);
        d = d * d - d11;
        d11 = Math.atan2(d * d + d11, d9 * d10);
        d = Math.atan2(d, d9 * d10);
        return (float)Math.min(d11, d);
    }

    // removed duplicate method

    static {
        L = 43858639588452L;
        O = new HashMap(13);
        x = new m3();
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

