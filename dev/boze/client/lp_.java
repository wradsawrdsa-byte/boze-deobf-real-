/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.BooleanOption;
import dev.boze.client.IntOption;
import dev.boze.client.L;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.a__;
import dev.boze.client.gH;
import dev.boze.client.lc_;
import dev.boze.client.lv_;
import dev.boze.client.mixin.CrossbowItemAccessor;
import dev.boze.client.rE;
import dev.boze.client.t4;
import dev.boze.client.t5;
import dev.boze.client.tr_;
import dev.boze.client.uX;
import dev.boze.client.v__;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lp_
extends Module {
    public static final lp_ x;
    private final ModeOption y;
    private final IntOption z;
    private final rE A;
    private final BooleanOption B;
    private final rE C;
    private final BooleanOption D;
    private final IntOption E;
    private final rE F;
    private final uX G;
    private boolean H;
    private boolean I;
    private int J;
    private int K;
    private Entity L;
    private final t5 M;
    private static final long N;
    private static final Map Q;

    private boolean a() {
        boolean bl;
        long l = N ^ 0x1C27891333AL;
        long l10 = l ^ 0x460F08C129E4L;
        int[] nArray = v__.b();
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            bl = lc_.x.b(objectArray);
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
        return bl;
    }

    private boolean b() {
        boolean bl;
        long l = N ^ 0x581BAFCAD7D6L;
        int[] nArray = v__.b();
        try {
            bl = this.a();
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    public lp_() {
        long l;
        long l10 = l = N ^ 0x3AB8564FE089L;
        long l11 = l10 ^ 0x5BEB15D5117FL;
        long l12 = l10 ^ 0x382C2E2343EBL;
        long l13 = l10 ^ 0x50626BC9DD9AL;
        long l14 = l10 ^ 0x7B50B337DC97L;
        int n = (int)(l14 >>> 32);
        int n10 = (int)(l14 << 32 >>> 48);
        int n11 = (int)(l14 << 48 >>> 48);
        super("BowSpam", "Spams your bow\nCan also be used as perfect bow release\nCan be used with tridents - requires Charge/Delay 11\n", ModuleCategory.Combat, l13);
        this.y = new ModeOption("Mode", dev.boze.client.L.Anarchy, "Mode for bow spamming", () -> {
            boolean bl;
            long l = N ^ 0x5F09DB8D1223L;
            long l10 = l ^ 0x18C4ABDD08FDL;
            int[] nArray = v__.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = lc_.x.b(objectArray);
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.z = new IntOption("Charge", 10, 4, 20, 1, "Bow charge, in ticks", this::b);
        this.A = new rE("Delay", new int[]{19, 21}, 4, 25, 1, "Delay to release bow in ticks", this::a);
        this.B = new BooleanOption("Pull", false, "Automatically pull bow", this::a);
        this.C = new rE("Delay", new int[]{2, 4}, 0, 10, 1, l11, "Delay to pull bow in ticks", this::a, (Option)this.B);
        this.D = new BooleanOption("SmartRelease", false, "Only release the bow when the arrow would hit a valid target\nSimulates the arrow trajectory from your current rotation\nTargets are filtered by the Targets parent\n");
        this.E = new IntOption(n, (short)n10, "Extrapolation", 0, (char)n11, 0, 20, 1, "Ticks of movement extrapolation for the target\nHelps account for target movement during arrow flight\n", this.D);
        this.F = new rE("CrossbowDelay", new int[]{1, 2}, 1, 10, 1, "Ticks to wait after a crossbow finishes charging before firing\nCrossbows fire by releasing right click then clicking again, so a delay helps\n");
        this.G = new uX(this.D::a, l12);
        this.H = false;
        this.I = false;
        this.J = 0;
        this.K = 0;
        this.L = null;
        this.M = new t5();
        this.p = true;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.H = false;
        this.I = false;
        this.J = this.C.g(new Object[0]);
        this.K = 0;
        this.L = null;
    }

    @Override
    public void l() {
        long l = N ^ 0x699C4A4DFD5FL;
        this.a(new Object[]{false});
        this.L = null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        CallSite callSite = StringDecryptor.a("r", (long)-5069386805042572299L, (long)l);
        Entity entity = this.L;
        if (callSite != null) return entity.getScoreboardName();
        try {
            if (entity == null) return "";
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        entity = this.L;
        return entity.getScoreboardName();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        block35: {
            long l;
            block34: {
                l = (Long)objectArray[0];
                long l10 = (l = N ^ l) ^ 0x765E9369562EL;
                CallSite callSite = StringDecryptor.a("r", (long)3545336237262510947L, (long)l);
                ItemStack itemStack = lp_.l.player.getMainHandItem();
                if (callSite == null) {
                    try {
                        if (itemStack.getItem() != Items.CROSSBOW) {
                            return false;
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    itemStack = lp_.l.player.getMainHandItem();
                }
                Object object = CrossbowItem.isCharged(itemStack);
                CallSite callSite2 = callSite;
                if (l >= 0L) {
                    if (callSite2 == null) {
                        block32: {
                            try {
                                if (object != 0) break block32;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{true}, (long)3633007495597296381L, (long)l);
                            this.K = 0;
                            return true;
                        }
                        object = this.K;
                    }
                    callSite2 = callSite;
                }
                if (l >= 0L) {
                    if (callSite2 == null) {
                        block33: {
                            try {
                                if (object >= this.F.f(new Object[0])) break block33;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{false}, (long)3633007495597296381L, (long)l);
                            ++this.K;
                            return true;
                        }
                        object = this.D.a();
                    }
                    callSite2 = callSite;
                }
                if (callSite2 != null) return (boolean)object;
                try {
                    if (object == 0) break block34;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)3643761583247367631L, (long)l);
                if (callSite != null) return (boolean)object;
                if (l < 0L) break block35;
                if (object != 0) break block34;
                StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{false}, (long)3633007495597296381L, (long)l);
                return true;
            }
            StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{true}, (long)3633007495597296381L, (long)l);
            this.F.g(new Object[0]);
        }
        this.K = 0;
        return (boolean)1;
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
        Object v12 = null;
        Object v13 = null;
        Object[] v14 = new Object[0];
        Object v15 = null;
        Object v16 = null;
        boolean v17 = false;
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
        Object v29 = null;
        Object[] v3 = new Object[0];
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_6 = null;
        Object var11_7 = null;
        Object var12_8 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block66: {
            block67: {
                block65: {
                    block64: {
                        block63: {
                            block62: {
                                v0 = var2_2 = lp_.N ^ 29782808105769L;
                                var4_3 = v0 ^ 11855804802934L;
                                var6_4 = v0 ^ 107252201295239L;
                                var8_5 = v0 ^ 103379508235773L;
                                var10_6 = v__.b();
                                try {
                                    if (this.b() != false) return;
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
                                    if (var1_1.b == a__.Vanilla) break block62;
                                    return;
                                }
                            }
                            try {
                                v3 = new Object[1];
                                v3[0] = var4_3;
                                if (this.c(v3)) {
                                    return;
                                }
                            }
                            catch (MatchException v4) {
                                throw new RuntimeException(v4);
                            }
                            try {
                                v5 = lp_.l.player.getMainHandItem().getItem() == Items.TRIDENT;
                            }
                            catch (MatchException v6) {
                                throw new RuntimeException(v6);
                            }
                            var11_7 = v5;
                            try {
                                v7 = var11_7;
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
                                        throw new RuntimeException(v10);
                                    }
                                }
                            }
                            {
                                if (v7) break block63;
                                v11 = lp_.l.player.getAbilities().instabuild;
                            }
                            try {
                                if (v11) break block63;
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
                                v14 = new Object[2];
                                v14[1] = var8_5;
                                // pseudo: v14[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onInteract$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
                                if (tr_.d(v14) != -1) break block63;
                                return;
                            }
                        }
                        try {
                            if (lp_.l.player.getMainHandItem().getItem() == Items.BOW) break block64;
                        }
                        catch (MatchException v15) {
                            try {
                                throw new RuntimeException(v15);
                            }
                            catch (MatchException v16) {
                                throw new RuntimeException(v16);
                            }
                        }
                        {
                            if (!var11_7) break block65;
                        }
                    }
                    v17 = true;
                    break block67;
                }
                v17 = false;
            }
            var12_8 = v17;
            try {
                if (!var12_8) {
                    return;
                }
            }
            catch (MatchException v18) {
                throw new RuntimeException(v18);
            }
            try {
                try {
                    if (!lp_.l.options.keyUse.isDown()) { /* pseudo: GOTO lbl165 */ }
                }
                catch (MatchException v19) {
                    throw new RuntimeException(v19);
                }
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
            {
                if (lp_.l.player.getTicksUsingItem() < this.A.f(new Object[0])) return;
            }
            try {
                try {
                    if (!this.D.a().booleanValue()) break block66;
                }
                catch (MatchException v23) {
                    throw new RuntimeException(v23);
                }
            }
            catch (MatchException v24) {
                try {
                    throw new RuntimeException(v24);
                }
                catch (MatchException v25) {
                    throw new RuntimeException(v25);
                }
            }
            {
                v26 = new Object[1];
                v26[0] = var6_4;
                if (this.d(v26)) break block66;
            }
            return;
        }
        this.a(new Object[]{false});
        this.A.g(new Object[0]);
        try {
            return;
lbl165:
            // 1 sources

            v27 = this.B.a();
        }
        catch (MatchException v28) {
            throw new RuntimeException(v28);
        }
        try {
            try {
                if (v27 == false) return;
            }
            catch (MatchException v29) {
                throw new RuntimeException(v29);
            }
        }
        catch (MatchException v30) {
            try {
                throw new RuntimeException(v30);
            }
            catch (MatchException v31) {
                throw new RuntimeException(v31);
            }
        }
        {
            v32 = this.J;
        }
        try {
            if (v32 > 0) {
                --this.J;
                return;
            }
        }
        catch (MatchException v33) {
            try {
                throw new RuntimeException(v33);
            }
            catch (MatchException v34) {
                throw new RuntimeException(v34);
            }
        }
        this.a(new Object[]{true});
        this.J = this.C.g(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RotationEvent var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object[] v13 = new Object[0];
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
        Object[] v3 = new Object[0];
        Object v30 = null;
        Object v31 = null;
        Object[] v32 = new Object[0];
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_6 = null;
        Object var11_7 = null;
        Object var12_8 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block77: {
            block76: {
                block75: {
                    v0 = var2_2 = lp_.N ^ 91919081824410L;
                    var4_3 = v0 ^ 72875537224901L;
                    var6_4 = v0 ^ 45098579983924L;
                    var8_5 = v0 ^ 24782621343310L;
                    var10_6 = v__.b();
                    try {
                        if (var1_1.a(new Object[0]) == RotationMode.Grim) {
                            return;
                        }
                    }
                    catch (MatchException v1) {
                        throw new RuntimeException(v1);
                    }
                    try {
                        if (this.a()) {
                            return;
                        }
                    }
                    catch (MatchException v2) {
                        throw new RuntimeException(v2);
                    }
                    v3 = new Object[1];
                    v3[0] = var4_3;
                    if (this.c(v3)) {
                        return;
                    }
                    try {
                        v4 = lp_.l.player.getMainHandItem().getItem() == Items.TRIDENT;
                    }
                    catch (MatchException v5) {
                        throw new RuntimeException(v5);
                    }
                    var11_7 = v4;
                    try {
                        v6 = var11_7;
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
                    {
                        if (v6) break block75;
                        // pseudo: if (lp_.l.player.getAbilities().instabuild) goto lbl81
                    }
lbl_1000:
                    // 1 sources

                    {
                        v13 = new Object[2];
                        v13[1] = var8_5;
                        // pseudo: v13[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onRotate$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
                        if (tr_.d(v13) == -1) {
                            return;
                        }
                    }
                }
                try {
                    try {
                        if (!lp_.l.options.keyUse.isDown()) { /* pseudo: GOTO lbl_1000 */ }
                    }
                    catch (MatchException v14) {
                        throw new RuntimeException(v14);
                    }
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
                {
                    var12_8 = lp_.l.player.getMainHandItem().getItem() == Items.BOW || var11_7 != false;
                }
                try {
                    v18 = var12_8;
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
                {
                    if (v18) break block76;
                    v23 = this.H;
                }
                if (v23) {
                    this.a(new Object[]{false});
                }
            }
            this.H = var12_8;
            try {
                if (!var12_8) {
                    return;
                }
            }
            catch (MatchException v24) {
                throw new RuntimeException(v24);
            }
            try {
                try {
                    if (lp_.l.player.getTicksUsingItem() < this.z.a(new Object[0])) break block77;
                }
                catch (MatchException v25) {
                    throw new RuntimeException(v25);
                }
                v26 = this.D.a();
            }
            catch (MatchException v27) {
                throw new RuntimeException(v27);
            }
            try {
                try {
                    if (!v26) { /* pseudo: GOTO lbl186 */ }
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
                    throw new RuntimeException(v30);
                }
            }
            {
                v31 = this;
            }
            v32 = new Object[1];
            v32[0] = var6_4;
            if (v31.d(v32)) { /* pseudo: GOTO lbl186 */ }
            try {
                this.a(new Object[]{true});
lbl186:
                // 2 sources

                lp_.l.player.releaseUsingItem();
                lp_.l.gameMode.releaseUsingItem(lp_.l.player);
            }
            catch (MatchException v33) {
                try {
                    throw new RuntimeException(v33);
                }
                catch (MatchException v34) {
                    throw new RuntimeException(v34);
                }
            }
        }
        this.a(new Object[]{true});
        try {
            this.I = lp_.l.options.keyUse.isDown();
            return;
        }
        catch (MatchException v35) {
            try {
                throw new RuntimeException(v35);
            }
            catch (MatchException v36) {
                throw new RuntimeException(v36);
            }
        }
lbl_1000:
        // 1 sources

        {
            v37 = this.I;
        }
        try {
            if (v37 == false) return;
            this.a(new Object[]{false});
            v38 = this;
        }
        catch (MatchException v39) {
            throw new RuntimeException(v39);
        }
        v38.I = false;
    }

    private void a(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        lp_.l.options.keyUse.setDown(bl);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object[] v21 = new Object[0];
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v27 = null;
        Object v28 = null;
        Object v3 = null;
        Object[] v30 = new Object[0];
        Object[] v31 = new Object[0];
        Object v32 = null;
        Object v33 = null;
        Object v4 = null;
        Object v6 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_6 = null;
        Object var11_7 = null;
        Object var12_8 = null;
        Object var13_9 = null;
        Object var14_10 = null;
        Object var16_11 = null;
        Object var17_12 = null;
        Object var18_13 = null;
        Object var19_14 = null;
        Object var20_15 = null;
        Object var21_16 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block80: {
            block85: {
                block84: {
                    block83: {
                        block81: {
                            block82: {
                                block78: {
                                    block79: {
                                        block72: {
                                            block73: {
                                                block74: {
                                                    block71: {
                                                        var2_2 = (Long)var1_1[0];
                                                        v0 = var2_2 = lp_.N ^ var2_2;
                                                        var4_3 = v0 ^ 5637957715760L;
                                                        var6_4 = v0 ^ 69799661241397L;
                                                        var8_5 = v0 ^ 81679031902267L;
                                                        this.L = null;
                                                        var10_6 = StringDecryptor.a("r", (long)-7222934024878116462L, (long)var2_2);
                                                        var11_7 = lp_.l.player.getMainHandItem().getItem() == Items.TRIDENT ? 1 : 0;
                                                        v1 = var12_8 = lp_.l.player.getMainHandItem().getItem() == Items.CROSSBOW ? 1 : 0;
                                                        if (lp_.l.player.getMainHandItem().getItem() == Items.BOW) { /* pseudo: GOTO lbl_1000 */ }
                                                        try {
                                                            v2 = var11_7;
                                                            if (var10_6 != null) break block71;
                                                        }
                                                        catch (MatchException v3) {
                                                            throw v3;
                                                        }
                                                        catch (MatchException v4) {
                                                            throw v4;
                                                        }
                                                        if (v2 == 0) {
                                                        }
                                                        // pseudo: GOTO lbl_1000
                                                        v6 = var12_8;
                                                        if (v6 != 0) lbl_1000:
                                                        // 3 sources

                                                        {
                                                            v2 = 1;
                                                        } else {
                                                            v2 = 0;
                                                        }
                                                    }
                                                    v8 = var13_9 = v2;
                                                    v9 = var10_6;
                                                    if (var2_2 > 0L) {
                                                        if (v9 == null) {
                                                            try {
                                                                if (v8 == 0) {
                                                                    return false;
                                                                }
                                                            }
                                                            catch (MatchException v10) {
                                                                throw v10;
                                                            }
                                                            catch (MatchException v11) {
                                                                throw v11;
                                                            }
                                                            v8 = var12_8;
                                                        }
                                                        v9 = var10_6;
                                                    }
                                                    if (var2_2 <= 0L) break block78;
                                                    if (v9 != null) break block79;
                                                    try {
                                                        if (v8 == 0) break block72;
                                                    }
                                                    catch (MatchException v12) {
                                                        throw v12;
                                                    }
                                                    catch (MatchException v13) {
                                                        throw v13;
                                                    }
                                                    v14 = lp_.l.player.getMainHandItem();
                                                    if (var10_6 != null) break block73;
                                                    if (var2_2 < 0L) break block74;
                                                    if (!CrossbowItem.isCharged((ItemStack)v14)) {
                                                        return false;
                                                    }
                                                    v17 = lp_.l.player.getMainHandItem();
                                                }
                                                v14 = v17.get(DataComponents.CHARGED_PROJECTILES);
                                            }
                                            var14_10 = CrossbowItemAccessor.getSpeed((ChargedProjectiles)v14);
                                            if (var10_6 == null) break block80;
                                        }
                                        v8 = var11_7;
                                    }
                                    v9 = var10_6;
                                }
                                if (v9 != null) break block81;
                                if (v8 == 0) break block82;
                                var14_10 = 2.5;
                                if (var10_6 == null) break block80;
                            }
                            v8 = lp_.l.player.getUseItem().getUseDuration(lp_.l.player) - lp_.l.player.getTicksUsingItem();
                        }
                        var16_11 = v8;
                        v18 /* !! */  = StringDecryptor.a("\u00fd", (Object)lv_.x, (Object)new Object[0], (long)-7480021891071954516L, (long)var2_2);
                        v19 = var10_6;
                        if (var2_2 <= 0L) break block83;
                        if (v19 == null) {
                            if (v18 /* !! */  != false) {
                                var16_11 = (float)((double)var16_11 + lv_.x.H.a(new Object[0]) * 10.0);
                            }
                            var16_11 /= 20.0f;
                            var16_11 = (var16_11 * var16_11 + var16_11 * 2.0f) / 3.0f;
                            cfr_temp_0 = var16_11 - 1.0f;
                            v18 /* !! */  = (CallSite)(cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1));
                        }
                        if (var2_2 < 0L) break block84;
                        v19 = var10_6;
                    }
                    if (v19 != null) break block84;
                    if (v18 /* !! */  >= 0) {
                        var16_11 = 1.0f;
                    }
                    v20 = var16_11;
                    if (var10_6 != null) break block85;
                    cfr_temp_1 = v20 - 0.0f;
                    v18 /* !! */  = (CallSite)(cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 < 0.0f ? -1 : 1));
                }
                if (var2_2 <= 0L) return (boolean)v18 /* !! */ ;
                if (v18 /* !! */  <= 0) {
                    v18 /* !! */  = (CallSite)false;
                    return (boolean)v18 /* !! */ ;
                }
                v20 = var16_11;
            }
            var14_10 = (double)v20 * 3.0;
        }
        var16_11 = lp_.l.player.getYRot();
        var17_12 = lp_.l.player.getXRot();
        v21 = new Object[1];
        v21[0] = var8_5;
        var18_13 = StringDecryptor.a("\u00fd", (Object)this, (Object)v21, (long)-7385548657385102293L, (long)var2_2).iterator();
        do {
            block77: {
                block75: {
                    block76: {
                        if (var18_13.hasNext() == false) return (boolean)0;
                        var19_14 = (LivingEntity)var18_13.next();
                        var20_15 = var19_14.position();
                        v22 = this.E.a(new Object[0]);
                        v23 = var10_6;
                        if (var2_2 < 0L) { /* pseudo: GOTO lbl137 */ }
                        if (v23 != null) return (boolean)v22;
                        try {
                            v23 = var10_6;
lbl137:
                            // 2 sources

                            if (v23 != null) break block75;
                        }
                        catch (MatchException v24) {
                            throw v24;
                        }
                        catch (MatchException v25) {
                            throw v25;
                        }
                        if (v22 <= 0) break block76;
                        v27 /* !! */  = var19_14 instanceof Player;
                        v28 = var10_6;
                        if (var2_2 <= 0L) break block77;
                        if (v28 != null) break block75;
                        if (v27 /* !! */ ) {
                            var21_16 = (Player)var19_14;
                            v30 = new Object[3];
                            v30[2] = (int)this.E.a(new Object[0]);
                            v30[1] = var4_3;
                            v30[0] = var21_16;
                            var20_15 = StringDecryptor.a("\u00fd", (Object)this, (Object)v30, (long)-7362466543157833772L, (long)var2_2);
                        }
                    }
                    v31 = new Object[6];
                    v31[5] = var20_15;
                    v31[4] = var14_10;
                    v31[3] = Float.valueOf(var17_12);
                    v31[2] = var6_4;
                    v31[1] = Float.valueOf(var16_11);
                    v31[0] = var19_14;
                    v27 /* !! */  = StringDecryptor.a("\u00fd", (Object)this, (Object)v31, (long)-7485998254078640691L, (long)var2_2);
                }
                v28 = var10_6;
            }
            if (v28 != null) return v27 /* !! */ ;
            try {
                if (!v27 /* !! */ ) continue;
            }
            catch (MatchException v32) {
                throw v32;
            }
            catch (MatchException v33) {
                throw v33;
            }
            this.L = var19_14;
            return true;
        } while (var10_6 == null);
        return (boolean)0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private static /* synthetic */ boolean lambda$onRotate$0(ItemStack itemStack) {
        return itemStack.getItem() instanceof ArrowItem;
    }

    private static /* synthetic */ boolean lambda$onInteract$0(ItemStack itemStack) {
        return itemStack.getItem() instanceof ArrowItem;
    }

    static {
        N = 32012257590495L;
        Q = new HashMap(13);
        x = new lp_();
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

