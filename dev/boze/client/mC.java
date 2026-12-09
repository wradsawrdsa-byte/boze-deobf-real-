/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.platform.InputConstants;
import dev.boze.client.BooleanOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.PostPlayerTickEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.a__;
import dev.boze.client.b6;
import dev.boze.client.b7;
import dev.boze.client.b8;
import dev.boze.client.dJ;
import dev.boze.client.dN;
import dev.boze.client.dR;
import dev.boze.client.dv_;
import dev.boze.client.f1;
import dev.boze.client.gE;
import dev.boze.client.gH;
import dev.boze.client.lc_;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.r1;
import dev.boze.client.rE;
import dev.boze.client.tB;
import dev.boze.client.tJ;
import dev.boze.client.tr_;
import dev.boze.client.uf_;
import dev.boze.client.un_;
import dev.boze.client.uq_;
import dev.boze.client.va_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class mC
extends Module {
    public static final mC x;
    public static boolean y;
    private final ModeOption z;
    private IntOption A;
    public BooleanOption B;
    private ModeOption C;
    private ModeOption D;
    private ModeOption E;
    private ModeOption F;
    private ModeOption G;
    private final BooleanOption H;
    private final rE I;
    private final BooleanOption J;
    private final IntOption K;
    private final BooleanOption L;
    private Timer M;
    private final LinkedList N;
    private int O;
    private final Timer P;
    private boolean Q;
    private boolean R;
    private static final long S;
    private static final Map V;
    private static final long Z;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void a(Object[] objectArray) {
        String string;
        block5: {
            long l = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = S ^ l;
            if (!y) return;
            if (mC.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/mC.a>" + mC.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mC.a>" + string);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a() {
        boolean bl;
        long l = S ^ 0x668EED4D78B2L;
        long l10 = l ^ 0x4996D2927FA6L;
        String string = b8.b();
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
        {
            if (bl) return true;
            if (this.z.a() != b7.Ghost) return false;
        }
        return true;
    }

    private boolean b() {
        boolean bl;
        block3: {
            block2: {
                long l = S ^ 0x9C9497EC429L;
                String string = b8.b();
                try {
                    if (this.a()) break block2;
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
    }

    public mC() {
        long l = S ^ 0x3C57381885FBL;
        long l10 = l ^ 0x3E584A11A522L;
        super("MCA", "Middle Click Action\nGhost mode supports all actions via vanilla key binds (no packets)\n", ModuleCategory.Misc, l10);
        this.z = new ModeOption("Mode", b7.Anarchy, "Mode for middle click action", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = S ^ 0x5B4F97973360L;
                    long l10 = l ^ 0x7457A8483474L;
                    String string = b8.b();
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
        this.A = new IntOption("XpDelay", 0, 0, 5, 1, "Delay for throwing xp when middle clicking", this::b);
        this.B = new BooleanOption("NoMCPick", true, "Cancel vanilla block middle click pick", this::b);
        this.C = new ModeOption("Air", b6.XP, "What to do when facing the air");
        this.D = new ModeOption("Entity", b6.Friend, "What to do when facing an entity");
        this.E = new ModeOption("Block", b6.XP, "What to do when facing a block");
        this.F = new ModeOption("Flying", b6.Rocket, "What to do when elytra flying");
        this.G = new ModeOption("Swap", dN.Silent, "Swap mode for item actions", () -> {
            boolean bl;
            long l = S ^ 0x72425AE00090L;
            String string = b8.b();
            try {
                bl = this.b();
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
                if (!bl) return false;
            }
            try {
                try {
                    if (((b6)this.C.a()).a) return true;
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
                    try {
                        throw new RuntimeException(matchException3);
                    }
                    catch (MatchException matchException4) {
                        try {
                            throw new RuntimeException(matchException4);
                        }
                        catch (MatchException matchException5) {
                            try {
                                throw new RuntimeException(matchException5);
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
                    }
                }
            }
            {
                if (((b6)this.D.a()).a) return true;
            }
            if (((b6)this.E.a()).a) return true;
            if (!((b6)this.F.a()).a) return false;
            return true;
        });
        this.H = new BooleanOption("MultiTask", false, "Perform actions while already using items", () -> {
            boolean bl;
            long l = S ^ 0x2F174A6EEAC1L;
            String string = b8.b();
            try {
                bl = this.b();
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
                if (!bl) return false;
            }
            try {
                try {
                    if (((b6)this.C.a()).a) return true;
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
                    try {
                        throw new RuntimeException(matchException3);
                    }
                    catch (MatchException matchException4) {
                        try {
                            throw new RuntimeException(matchException4);
                        }
                        catch (MatchException matchException5) {
                            try {
                                throw new RuntimeException(matchException5);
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
                    }
                }
            }
            {
                if (((b6)this.D.a()).a) return true;
            }
            if (((b6)this.E.a()).a) return true;
            if (!((b6)this.F.a()).a) return false;
            return true;
        });
        this.I = new rE("SwapDelay", new int[]{1, 3}, 0, 20, 1, "Min delay in ticks between hotbar swaps in ghost mode\nGates both swap-to and swap-back; useful to slow down swap-back\neven if the user doesn't middle-click often\n", this::a);
        this.J = new BooleanOption("SwapBack", true, "Swap back to the previous hotbar slot after release\nWhen off, you stay on the swapped slot until you change it manually\n", this::a);
        this.K = new IntOption("FriendRange", 5, 1, 100, 1, "Custom reach distance for friend entities", () -> {
            boolean bl;
            long l = S ^ 0x514D72038192L;
            try {
                bl = this.D.a() == b6.Friend;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.L = new BooleanOption("FriendWalls", true, "Allow targeting friends through walls", () -> {
            boolean bl;
            long l = S ^ 0x6E00009D616L;
            try {
                bl = this.D.a() == b6.Friend;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.M = new Timer();
        this.N = new LinkedList();
        this.O = -1;
        this.P = new Timer();
        this.Q = false;
        this.R = false;
        this.p = true;
    }

    @Override
    public void l() {
        long l = S ^ 0x14905C2E095L;
        long l10 = l ^ 0x17724A5CD858L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        this.b(objectArray);
        this.O = -1;
        this.Q = false;
        this.N.clear();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void b(Object[] objectArray) {
        Minecraft minecraft;
        block12: {
            block13: {
                CallSite callSite;
                block10: {
                    mC mC2;
                    block11: {
                        long l = (Long)objectArray[0];
                        l = S ^ l;
                        callSite = StringDecryptor.a("r", (long)4610818104592465363L, (long)l);
                        mC2 = this;
                        if (callSite == null) break block10;
                        if (mC2.R) break block11;
                        return;
                    }
                    mC2 = this;
                }
                mC2.R = false;
                minecraft = l;
                if (callSite == null) break block12;
                if (minecraft.getWindow() != null) break block13;
                return;
            }
            minecraft = l;
        }
        InputConstants.Key key = ((KeyBindingAccessor)((Object)minecraft.options.keyUse)).getKey();
        KeyMapping.set(key, InputConstants.isKeyDown(l.getWindow(), key.getValue()));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    @EventHandler
    public void a(gH gH2) {
        long l = S ^ 0x60DC47BD84A8L;
        String string = b8.b();
        if (gH2.b == a__.Sequential) {
            for (Runnable runnable : this.N) {
                try {
                    runnable.run();
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            this.N.clear();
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
    public void a(f1 var1_1) {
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
        Object[] v19 = new Object[0];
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
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_7 = null;
        Object var11_9 = null;
        Object var12_8 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        Object var9_6 = null;
        block62: {
            block61: {
                block60: {
                    v0 = var2_2 = mC.S ^ 127857079509006L;
                    var4_3 = v0 ^ 103131492011267L;
                    var6_4 = v0 ^ 24750566116166L;
                    var8_5 = b8.b();
                    try {
                        v1 = new Object[1];
                        v1[0] = var4_3;
                        if (!r1.a(v1)) {
                            return;
                        }
                    }
                    catch (MatchException v2) {
                        throw new RuntimeException(v2);
                    }
                    try {
                        if (var1_1.f != dJ.Press) return;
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
                        v5 = mC.l.gui.screen() instanceof wo;
                    }
                    if (v5) {
                        return;
                    }
                    try {
                        try {
                            if (var1_1.d != 2) {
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
                    if (this.a()) {
                        return;
                    }
                    try {
                        v8 = mC.l.hitResult;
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
                        if (v8 == null) { /* pseudo: GOTO lbl92 */ }
                    }
                    try {
                        v11 = mC.l.hitResult.getType();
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
                                try {
                                    throw new RuntimeException(v14);
                                }
                                catch (MatchException v15) {
                                    throw new RuntimeException(v15);
                                }
                            }
                        }
                    }
                    {
                        if (v11 != HitResult.Type.ENTITY) { /* pseudo: GOTO lbl92 */ }
                        v16 = mC.l.crosshairPickEntity instanceof Player;
                    }
                    if (!v16) { /* pseudo: GOTO lbl92 */ }
                    // pseudo: this.N.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onMouse$0(), ()V)((mC)this));
                    try {
                        return;
lbl92:
                        // 3 sources

                        v17 = this.D.a();
                    }
                    catch (MatchException v18) {
                        throw new RuntimeException(v18);
                    }
                    var9_6 = (b6)v17;
                    if (var9_6 == b6.Friend) {
                        v19 = new Object[1];
                        v19[0] = var6_4;
                        var10_7 = StringDecryptor.a("\u00fd", (Object)this, (Object)v19, (long)-8663286158744766644L, (long)var2_2);
                        try {
                            try {
                                if (var10_7 == null) break block60;
                            }
                            catch (MatchException v20) {
                                throw new RuntimeException(v20);
                            }
                            var12_8 = var10_7;
                            var11_9 = this;
                            // pseudo: this.N.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onMouse$1(net.minecraft.world.entity.player.Player ), ()V)((mC)var11_9, (Player)var12_8));
                            return;
                        }
                        catch (MatchException v21) {
                            throw new RuntimeException(v21);
                        }
                    }
                }
                try {
                    v22 = mC.l;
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
                }
                {
                    if (v22.hitResult == null) break block61;
                    // pseudo: if (mC.l.hitResult.getType() != HitResult.Type.BLOCK) goto lbl154
                }
lbl_1000:
                // 1 sources

                {
                    // pseudo: this.N.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onMouse$2(), ()V)((mC)this));
                    return;
                }
            }
            try {
                v28 = mC.l.player.isFallFlying();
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
            {
                if (!v28) break block62;
            }
            // pseudo: this.N.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onMouse$3(), ()V)((mC)this));
            return;
        }
        // pseudo: this.N.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onMouse$4(), ()V)((mC)this));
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
        Object v2 = null;
        Object[] v20 = new Object[0];
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object[] v27 = new Object[0];
        Object v28 = null;
        Object[] v29 = new Object[0];
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object[] v32 = new Object[0];
        Object v4 = null;
        Object[] v5 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        block53: {
            block52: {
                v0 = var2_2 = mC.S ^ 101567937321691L;
                var4_3 = v0 ^ 96297443191834L;
                var6_4 = v0 ^ 129626423637974L;
                var8_5 = b8.b();
                try {
                    v1 = mC.l.gui.screen() instanceof wo;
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
                    if (v1 != false) return;
                }
                try {
                    try {
                        if (this.a() != false) return;
                    }
                    catch (MatchException v4) {
                        throw new RuntimeException(v4);
                    }
                    v5 = new Object[1];
                    v5[0] = var6_4;
                    v6 = r1.a(v5);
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
                    v9 = mC.l.options.keyPickItem.isDown();
                }
                catch (MatchException v10) {
                    throw new RuntimeException(v10);
                }
                if (v9 == false) return;
                try {
                    v11 = mC.l.hitResult;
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
                                        try {
                                            throw new RuntimeException(v17);
                                        }
                                        catch (MatchException v18) {
                                            throw new RuntimeException(v18);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                {
                    if (v11 == null) break block52;
                    // pseudo: if (mC.l.hitResult.getType() != HitResult.Type.ENTITY) goto lbl106
                }
lbl_1000:
                // 1 sources

                {
                    v19 = mC.l;
                    if (v19.crosshairPickEntity instanceof Player) {
                        v20 = new Object[2];
                        v20[1] = (b6)this.D.a();
                        v20[0] = var4_3;
                        this.c(v20);
                        return;
                    }
                }
            }
            try {
                v21 = mC.l.hitResult;
            }
            catch (MatchException v22) {
                throw new RuntimeException(v22);
            }
            try {
                if (v21 == null) break block53;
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
                        try {
                            throw new RuntimeException(v25);
                        }
                        catch (MatchException v26) {
                            throw new RuntimeException(v26);
                        }
                    }
                }
            }
            {
                if (mC.l.hitResult.getType() != HitResult.Type.BLOCK) break block53;
            }
            v27 = new Object[2];
            v27[1] = (b6)this.E.a();
            v27[0] = var4_3;
            this.c(v27);
            return;
        }
        v28 = mC.l;
        try {
            if (v28.player.isFallFlying()) {
                v29 = new Object[2];
                v29[1] = (b6)this.F.a();
                v29[0] = var4_3;
                this.c(v29);
                return;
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
        v32 = new Object[2];
        v32[1] = (b6)this.C.a();
        v32[0] = var4_3;
        this.c(v32);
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
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        boolean v11 = false;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object[] v19 = new Object[0];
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
        Object[] v29 = new Object[0];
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
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        boolean v41 = false;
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
        Object[] v51 = new Object[0];
        Object v52 = null;
        Object v53 = null;
        Object v54 = null;
        Object v55 = null;
        Object v56 = null;
        Object v57 = null;
        Object v58 = null;
        Object v59 = null;
        Object[] v6 = new Object[0];
        Object v60 = null;
        Object v61 = null;
        Object v7 = null;
        Object[] v8 = new Object[0];
        Object[] v9 = new Object[0];
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        Object var20_11 = null;
        Object var21_12 = null;
        long var22_13 = 0L;
        Object var24_14 = null;
        Object var25_15 = null;
        Object var26_16 = null;
        Object var27_17 = null;
        Object var28_18 = null;
        Object var29_19 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block103: {
            block105: {
                block104: {
                    block102: {
                        block101: {
                            block106: {
                                block100: {
                                    block99: {
                                        v0 = var2_2 = mC.S ^ 49916002149495L;
                                        var4_3 = v0 ^ 40947411633154L;
                                        var6_4 = v0 ^ 5363771345274L;
                                        var8_5 = v0 ^ 135835387343521L;
                                        var10_6 = v0 ^ 65277967310010L;
                                        var12_7 = v0 ^ 66735781122826L;
                                        var14_8 = v0 ^ 78603450454791L;
                                        var16_9 = v0 ^ 116358562588263L;
                                        var18_10 = v0 ^ 138169630948960L;
                                        var20_11 = b8.b();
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
                                        if (!this.a()) {
                                            return;
                                        }
                                        try {
                                            v3 = mC.l;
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
                                            if (v3.gui.screen() == null) break block99;
                                        }
                                        v6 = new Object[1];
                                        v6[0] = var10_6;
                                        this.b(v6);
                                        this.Q = false;
                                        return;
                                    }
                                    var21_12 = mC.l.options.keyPickItem.isDown();
                                    var22_13 = (long)this.I.f(new Object[0]) * mC.Z;
                                    var24_14 = false;
                                    try {
                                        if (var21_12) {
                                        }
                                        // pseudo: GOTO lbl252
                                    }
                                    catch (MatchException v7) {
                                        throw new RuntimeException(v7);
                                    }
                                    v8 = new Object[1];
                                    v8[0] = var12_7;
                                    var25_15 = StringDecryptor.a("\u00fd", (Object)this, (Object)v8, (long)4863433157589410218L, (long)var2_2);
                                    v9 = new Object[2];
                                    v9[1] = var25_15;
                                    v9[0] = var16_9;
                                    var26_16 = this.a(v9);
                                    try {
                                        if (this.Q) break block100;
                                    }
                                    catch (MatchException v10) {
                                        throw new RuntimeException(v10);
                                    }
                                    v11 = true;
                                    break block106;
                                }
                                v11 = false;
                            }
                            var27_17 = v11;
                            try {
                                this.Q = true;
                                v12 = var26_16;
                                v13 = b6.Friend;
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
                                            try {
                                                throw new RuntimeException(v17);
                                            }
                                            catch (MatchException v18) {
                                                throw new RuntimeException(v18);
                                            }
                                        }
                                    }
                                }
                            }
                            {
                                if (v12 != v13) break block101;
                            }
                            if (var27_17 && var25_15 != null) {
                                v19 = new Object[2];
                                v19[1] = var25_15;
                                v19[0] = var4_3;
                                this.d(v19);
                            }
                            break block102;
                        }
                        try {
                            try {
                                if (var26_16 != b6.Ping) { /* pseudo: GOTO lbl_1000 */ }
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
                                    try {
                                        throw new RuntimeException(v23);
                                    }
                                    catch (MatchException v24) {
                                        throw new RuntimeException(v24);
                                    }
                                }
                            }
                        }
                        {
                            // pseudo: if (!var27_17) goto lbl_1000
                        }
lbl_1000:
                        // 1 sources

                        {
                            v25 = new Object[1];
                            v25[0] = var8_5;
                            tJ.a.f(v25);
                        }
lbl_1000:
                        // 2 sources

                        {
                            break block102;
                        }
lbl_1000:
                        // 1 sources

                        {
                            if (var26_16 == b6.None) break block102;
                        }
                        try {
                            v26 = var26_16.a;
                        }
                        catch (MatchException v27) {
                            try {
                                throw new RuntimeException(v27);
                            }
                            catch (MatchException v28) {
                                throw new RuntimeException(v28);
                            }
                        }
                        {
                            if (!v26) break block102;
                        }
                        v29 = new Object[2];
                        v29[1] = var26_16;
                        v29[0] = var18_10;
                        var28_18 = this.a(v29);
                        try {
                            v30 = var28_18;
                        }
                        catch (MatchException v31) {
                            try {
                                throw new RuntimeException(v31);
                            }
                            catch (MatchException v32) {
                                throw new RuntimeException(v32);
                            }
                        }
                        {
                            if (v30 == -1) break block102;
                        }
                        var29_19 = mC.l.player.getInventory().getSelectedSlot();
                        try {
                            v33 = var29_19;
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
                                        throw new RuntimeException(v37);
                                    }
                                }
                            }
                        }
                        {
                            if (v33 == var28_18) { /* pseudo: GOTO lbl242 */ }
                            // pseudo: if (this.O != -1) goto lbl218
                        }
lbl_1000:
                        // 1 sources

                        {
                            this.O = var29_19;
                        }
lbl218:
                        // 2 sources

                        v38 = new Object[2];
                        v38[1] = (double)var22_13;
                        v38[0] = var14_8;
                        try {
                            try {
                                if (!this.P.a(v38)) break block102;
                            }
                            catch (MatchException v39) {
                                throw new RuntimeException(v39);
                            }
                            ((KeyBindingAccessor)mC.l.options.keyHotbarSlots[var28_18]).setClickCount(1);
                            this.P.a(new Object[0]);
                            this.I.g(new Object[0]);
                        }
                        catch (MatchException v40) {
                            throw new RuntimeException(v40);
                        }
                        try {
                            break block102;
lbl242:
                            // 1 sources

                            v41 = true;
                        }
                        catch (MatchException v42) {
                            throw new RuntimeException(v42);
                        }
                        var24_14 = v41;
                    }
                    try {
                        break block103;
lbl252:
                        // 1 sources

                        this.Q = false;
                        v43 = this.O;
                    }
                    catch (MatchException v44) {
                        throw new RuntimeException(v44);
                    }
                    try {
                        try {
                            if (v43 == -1) break block103;
                        }
                        catch (MatchException v45) {
                            throw new RuntimeException(v45);
                        }
                        v46 = this.J.a();
                    }
                    catch (MatchException v47) {
                        throw new RuntimeException(v47);
                    }
                    try {
                        try {
                            if (v46) break block104;
                        }
                        catch (MatchException v48) {
                            throw new RuntimeException(v48);
                        }
                        this.O = -1;
                        break block103;
                    }
                    catch (MatchException v49) {
                        try {
                            throw new RuntimeException(v49);
                        }
                        catch (MatchException v50) {
                            throw new RuntimeException(v50);
                        }
                    }
                }
                v51 = new Object[2];
                v51[1] = (double)var22_13;
                v51[0] = var14_8;
                try {
                    try {
                        if (!this.P.a(v51)) break block103;
                    }
                    catch (MatchException v52) {
                        throw new RuntimeException(v52);
                    }
                    v53 = mC.l.player.getInventory().getSelectedSlot();
                }
                catch (MatchException v54) {
                    throw new RuntimeException(v54);
                }
                try {
                    try {
                        if (v53 == this.O) break block105;
                    }
                    catch (MatchException v55) {
                        throw new RuntimeException(v55);
                    }
                    ((KeyBindingAccessor)mC.l.options.keyHotbarSlots[this.O]).setClickCount(1);
                    this.P.a(new Object[0]);
                    this.I.g(new Object[0]);
                }
                catch (MatchException v56) {
                    throw new RuntimeException(v56);
                }
            }
            this.O = -1;
        }
        var25_15 = ((KeyBindingAccessor)mC.l.options.keyUse).getKey();
        try {
            v57 = var24_14;
        }
        catch (MatchException v58) {
            try {
                throw new RuntimeException(v58);
            }
            catch (MatchException v59) {
                try {
                    throw new RuntimeException(v59);
                }
                catch (MatchException v60) {
                    try {
                        throw new RuntimeException(v60);
                    }
                    catch (MatchException v61) {
                        throw new RuntimeException(v61);
                    }
                }
            }
        }
        {
            if (!v57) { /* pseudo: GOTO lbl_1000 */ }
        }
        KeyMapping.set((InputConstants.Key)var25_15, true);
        this.R = true;
        this.P.a(new Object[0]);
        return;
lbl_1000:
        // 1 sources

        {
            if (this.R == false) return;
        }
        this.R = false;
        KeyMapping.set((InputConstants.Key)var25_15, InputConstants.isKeyDown(mC.l.getWindow(), var25_15.getValue()));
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
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        CallSite callSite;
        Object object;
        CallSite callSite2;
        long l;
        long l10;
        long l11;
        long l12;
        block15: {
            long l13 = (Long)objectArray[0];
            b6 b62 = (b6)((Object)objectArray[1]);
            long l14 = l13 = S ^ l13;
            long l15 = l14 ^ 0x5E4D05D75A37L;
            l12 = l14 ^ 0x5DE0C02CB4FDL;
            l11 = l14 ^ 0x53C4FAADDB0DL;
            l10 = l14 ^ 0x15DEB9920B11L;
            long l16 = l14 ^ 0x14244DA8A0A4L;
            l = l14 ^ 0x118D9276DDFFL;
            callSite2 = StringDecryptor.a("r", (long)-1013037870756809761L, (long)l13);
            if (b62 != b6.XP) return;
            try {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l15;
                objectArray2[0] = (boolean)this.H.a();
                object = StringDecryptor.a("r", (Object)objectArray2, (long)-1038432797934916590L, (long)l13);
                if (callSite2 == null) break block15;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (object != false) {
                return;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = (double)(50 * this.A.a(new Object[0]));
            objectArray3[0] = l16;
            object = this.M.a(objectArray3);
        }
        if (callSite2 != null) {
            if (object == false) {
                return;
            }
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = l11;
            objectArray4[1] = (dN)this.G.a();
            objectArray4[0] = itemStack -> {
                boolean bl;
                long l = S ^ 0x1168C9098C21L;
                try {
                    bl = itemStack.getItem() == Items.EXPERIENCE_BOTTLE;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                return bl;
            };
            object = tr_.b(objectArray4);
        }
        Object object2 = callSite = object;
        if (callSite2 != null) {
            try {
                if (object2 == -1) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray5 = new Object[5];
            objectArray5[4] = (int)callSite;
            objectArray5[3] = l10;
            objectArray5[2] = (dN)this.G.a();
            objectArray5[1] = 124;
            objectArray5[0] = this;
            object2 = tB.f(objectArray5);
        }
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l12;
        objectArray6[0] = InteractionHand.MAIN_HAND;
        uf_.a(objectArray6);
        mC.l.player.connection.send(new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
        this.M.a(new Object[0]);
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = l;
        objectArray7[0] = this;
        tB.i(objectArray7);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Player player = (Player)objectArray[1];
        long l10 = l = S ^ l;
        long l11 = l10 ^ 0x13BF3D794896L;
        long l12 = l10 ^ 0x70CC5C06611EL;
        long l13 = l10 ^ 0x3E43D7D14F87L;
        CallSite callSite = StringDecryptor.a("r", (long)7441341591568852331L, (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l11;
        objectArray2[0] = player;
        CallSite callSite2 = StringDecryptor.a("r", (Object)objectArray2, (long)7264459723419258997L, (long)l);
        if (callSite != null) {
            block7: {
                try {
                    if (callSite2 == false) break block7;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                StringDecryptor.a("r", (Object)new Object[]{StringDecryptor.a("\u00fd", (Object)player.getName(), (long)7266510859438219744L, (long)l)}, (long)7244333878537411142L, (long)l);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l12;
                objectArray3[0] = new un_((String)((Object)StringDecryptor.a("\u00fd", (Object)this, (long)7457430289728320798L, (long)l)), " Unfriended " + (String)((Object)StringDecryptor.a("\u00fd", (Object)player.getName(), (long)7266510859438219744L, (long)l)), dv_.PLAYERS_REMOVE, dR.Normal);
                uq_.a(objectArray3);
                return;
            }
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = StringDecryptor.a("\u00fd", (Object)player.getName(), (long)7266510859438219744L, (long)l);
            objectArray4[0] = l13;
            callSite2 = StringDecryptor.a("r", (Object)objectArray4, (long)7374291221407939162L, (long)l);
        }
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l12;
        objectArray5[0] = new un_((String)((Object)StringDecryptor.a("\u00fd", (Object)this, (long)7457430289728320798L, (long)l)), " Friended " + (String)((Object)StringDecryptor.a("\u00fd", (Object)player.getName(), (long)7266510859438219744L, (long)l)), dv_.PLAYERS_ADD, dR.Normal);
        uq_.a(objectArray5);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void e(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        long l16;
        long l17;
        long l18;
        b6 b62;
        long l19;
        block60: {
            l19 = (Long)objectArray[0];
            b62 = (b6)((Object)objectArray[1]);
            long l20 = l19 = S ^ l19;
            long l21 = l20 ^ 0x400B467EF5DL;
            l18 = l20 ^ 0x7AD719C0197L;
            l17 = l20 ^ 0x4A5E64816B48L;
            l16 = l20 ^ 0x9894B1D6E67L;
            l15 = l20 ^ 0x203E6BAEC719L;
            l14 = l20 ^ 0x729E12A4B468L;
            l13 = l20 ^ 0x4F930822BE7BL;
            l12 = l20 ^ 0x4E69FC1815CEL;
            l11 = l20 ^ 0x292D05FE42C0L;
            l10 = l20 ^ 0x4BC023C66895L;
            l = l20 ^ 0x67A28E296C59L;
            CallSite callSite = StringDecryptor.a("r", (long)4943453899046848181L, (long)l19);
            try {
                if (!b62.a) break block60;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l21;
            objectArray2[0] = (boolean)this.H.a();
            CallSite callSite2 = StringDecryptor.a("r", (Object)objectArray2, (long)4971099408491469176L, (long)l19);
            if (callSite2 != false) {
                return;
            }
        }
        switch (b62.ordinal()) {
            case 2: {
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l14;
                tJ.a.f(objectArray3);
                return;
            }
            case 4: {
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = l16;
                objectArray4[1] = (dN)this.G.a();
                objectArray4[0] = itemStack -> {
                    boolean bl;
                    long l = S ^ 0x33913365698BL;
                    try {
                        bl = itemStack.getItem() == Items.ENDER_PEARL;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    return bl;
                };
                int n = tr_.b(objectArray4);
                try {
                    if (n == -1) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray5 = new Object[5];
                objectArray5[4] = n;
                objectArray5[3] = l13;
                objectArray5[2] = (dN)this.G.a();
                objectArray5[1] = 124;
                objectArray5[0] = this;
                tB.f(objectArray5);
                Object[] objectArray6 = new Object[2];
                objectArray6[1] = l18;
                objectArray6[0] = InteractionHand.MAIN_HAND;
                uf_.a(objectArray6);
                mC.l.player.connection.send(new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
                Object[] objectArray7 = new Object[2];
                objectArray7[1] = l10;
                objectArray7[0] = this;
                tB.i(objectArray7);
                return;
            }
            case 3: {
                boolean bl;
                try {
                    Object[] objectArray8 = new Object[2];
                    objectArray8[1] = (double)(50 * this.A.a(new Object[0]));
                    objectArray8[0] = l12;
                    bl = this.M.a(objectArray8);
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (!bl) {
                    return;
                }
                Object[] objectArray9 = new Object[3];
                objectArray9[2] = l16;
                objectArray9[1] = (dN)this.G.a();
                objectArray9[0] = itemStack -> {
                    boolean bl;
                    long l = S ^ 0x7BEBEB8C281FL;
                    try {
                        bl = itemStack.getItem() == Items.EXPERIENCE_BOTTLE;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    return bl;
                };
                int n = tr_.b(objectArray9);
                try {
                    if (n == -1) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray10 = new Object[5];
                objectArray10[4] = n;
                objectArray10[3] = l13;
                objectArray10[2] = (dN)this.G.a();
                objectArray10[1] = 124;
                objectArray10[0] = this;
                tB.f(objectArray10);
                Object[] objectArray11 = new Object[2];
                objectArray11[1] = l18;
                objectArray11[0] = InteractionHand.MAIN_HAND;
                uf_.a(objectArray11);
                mC.l.player.connection.send(new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
                this.M.a(new Object[0]);
                Object[] objectArray12 = new Object[2];
                objectArray12[1] = l10;
                objectArray12[0] = this;
                tB.i(objectArray12);
                return;
            }
            case 1: {
                Entity entity;
                try {
                    entity = mC.l.crosshairPickEntity;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (entity == null) return;
                Entity entity2 = mC.l.crosshairPickEntity;
                try {
                    if (!(entity2 instanceof Player)) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray13 = new Object[2];
                objectArray13[1] = l17;
                objectArray13[0] = entity2;
                if (StringDecryptor.a("r", (Object)objectArray13, (long)5120261000472409003L, (long)l19) == false) {
                    Object[] objectArray14 = new Object[2];
                    objectArray14[1] = StringDecryptor.a("\u00fd", (Object)entity2.getName(), (long)5118777215742198334L, (long)l19);
                    objectArray14[0] = l;
                    StringDecryptor.a("r", (Object)objectArray14, (long)5010508756441962884L, (long)l19);
                    Object[] objectArray15 = new Object[2];
                    objectArray15[1] = l11;
                    objectArray15[0] = new un_((String)((Object)StringDecryptor.a("\u00fd", (Object)this, (long)4945027943715215040L, (long)l19)), " Friended " + (String)((Object)StringDecryptor.a("\u00fd", (Object)entity2.getName(), (long)5118777215742198334L, (long)l19)), dv_.PLAYERS_ADD, dR.Normal);
                    uq_.a(objectArray15);
                    return;
                }
                StringDecryptor.a("r", (Object)new Object[]{StringDecryptor.a("\u00fd", (Object)entity2.getName(), (long)5118777215742198334L, (long)l19)}, (long)5140668375025121688L, (long)l19);
                Object[] objectArray16 = new Object[2];
                objectArray16[1] = l11;
                objectArray16[0] = new un_((String)((Object)StringDecryptor.a("\u00fd", (Object)this, (long)4945027943715215040L, (long)l19)), " Unfriended " + (String)((Object)StringDecryptor.a("\u00fd", (Object)entity2.getName(), (long)5118777215742198334L, (long)l19)), dv_.PLAYERS_REMOVE, dR.Normal);
                uq_.a(objectArray16);
                return;
            }
            case 5: {
                Object[] objectArray17 = new Object[3];
                objectArray17[2] = l16;
                objectArray17[1] = (dN)this.G.a();
                objectArray17[0] = itemStack -> {
                    boolean bl;
                    long l = S ^ 0x31629224BD8FL;
                    try {
                        bl = itemStack.getItem() == Items.FIREWORK_ROCKET;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    return bl;
                };
                int n = tr_.b(objectArray17);
                try {
                    if (n == -1) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray18 = new Object[2];
                objectArray18[1] = "Using firework";
                objectArray18[0] = l15;
                StringDecryptor.a("r", (Object)objectArray18, (long)5000047549601625788L, (long)l19);
                Object[] objectArray19 = new Object[5];
                objectArray19[4] = n;
                objectArray19[3] = l13;
                objectArray19[2] = (dN)this.G.a();
                objectArray19[1] = 124;
                objectArray19[0] = this;
                tB.f(objectArray19);
                Object[] objectArray20 = new Object[2];
                objectArray20[1] = "Swapped";
                objectArray20[0] = l15;
                StringDecryptor.a("r", (Object)objectArray20, (long)5000047549601625788L, (long)l19);
                if (!mC.l.player.getCooldowns().isOnCooldown(mC.l.player.getMainHandItem())) {
                    Object[] objectArray21 = new Object[2];
                    objectArray21[1] = l18;
                    objectArray21[0] = InteractionHand.MAIN_HAND;
                    uf_.a(objectArray21);
                    Object[] objectArray22 = new Object[2];
                    objectArray22[1] = "Interacted";
                    objectArray22[0] = l15;
                    StringDecryptor.a("r", (Object)objectArray22, (long)5000047549601625788L, (long)l19);
                    mC.l.player.connection.send(new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
                    Object[] objectArray23 = new Object[2];
                    objectArray23[1] = "Swung";
                    objectArray23[0] = l15;
                    StringDecryptor.a("r", (Object)objectArray23, (long)5000047549601625788L, (long)l19);
                }
                Object[] objectArray24 = new Object[2];
                objectArray24[1] = l10;
                objectArray24[0] = this;
                tB.i(objectArray24);
                Object[] objectArray25 = new Object[2];
                objectArray25[1] = "Swapped back";
                objectArray25[0] = l15;
                StringDecryptor.a("r", (Object)objectArray25, (long)5000047549601625788L, (long)l19);
                return;
            }
        }
    }

    private /* synthetic */ void lambda$onMouse$4() {
        long l = S ^ 0x60C672DD46F6L;
        long l10 = l ^ 0x317F1D5A055DL;
        Object[] objectArray = new Object[2];
        objectArray[1] = (b6)this.C.a();
        objectArray[0] = l10;
        this.e(objectArray);
    }

    private /* synthetic */ void lambda$onMouse$3() {
        long l = S ^ 0x2775336CBC8CL;
        long l10 = l ^ 0x76CC5CEBFF27L;
        Object[] objectArray = new Object[2];
        objectArray[1] = (b6)this.F.a();
        objectArray[0] = l10;
        this.e(objectArray);
    }

    private /* synthetic */ void lambda$onMouse$2() {
        long l = S ^ 0x3B28870BD453L;
        long l10 = l ^ 0x6A91E88C97F8L;
        Object[] objectArray = new Object[2];
        objectArray[1] = (b6)this.E.a();
        objectArray[0] = l10;
        this.e(objectArray);
    }

    private /* synthetic */ void lambda$onMouse$1(Player player) {
        long l = S ^ 0x25FDAABA38ACL;
        long l10 = l ^ 0x2DA59CC558D9L;
        Object[] objectArray = new Object[2];
        objectArray[1] = player;
        objectArray[0] = l10;
        this.d(objectArray);
    }

    private /* synthetic */ void lambda$onMouse$0() {
        long l = S ^ 0x40D274BEB600L;
        long l10 = l ^ 0x116B1B39F5ABL;
        Object[] objectArray = new Object[2];
        objectArray[1] = (b6)this.D.a();
        objectArray[0] = l10;
        this.e(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        S = 129502402502933L;
        V = new HashMap(13);
        long l = S ^ 0x13A1ED295263L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -7762968323501620849L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                Z = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new mC();
                y = false;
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

