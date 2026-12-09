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
import dev.boze.client.b4;
import dev.boze.client.b5;
import dev.boze.client.b8;
import dev.boze.client.dJ;
import dev.boze.client.dN;
import dev.boze.client.dR;
import dev.boze.client.dv_;
import dev.boze.client.f0;
import dev.boze.client.f1;
import dev.boze.client.gE;
import dev.boze.client.gH;
import dev.boze.client.lc_;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.r1;
import dev.boze.client.rE;
import dev.boze.client.rI;
import dev.boze.client.tB;
import dev.boze.client.tJ;
import dev.boze.client.tl_;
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
public class mB
extends Module {
    public static final mB x;
    private rI y;
    private final ModeOption z;
    private IntOption A;
    private ModeOption B;
    private ModeOption C;
    private ModeOption D;
    private ModeOption E;
    private ModeOption F;
    private final BooleanOption G;
    private final rE H;
    private final BooleanOption I;
    private final IntOption J;
    private final BooleanOption K;
    private Timer L;
    private final LinkedList M;
    private int N;
    private final Timer O;
    private boolean P;
    private boolean Q;
    private static final long R;
    private static final Map U;
    private static final long Y;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a() {
        boolean bl;
        long l = R ^ 0x5C2F5F403D4AL;
        long l10 = l ^ 0x2E4003CF5F39L;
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
            if (this.z.a() != b5.Ghost) return false;
        }
        return true;
    }

    private boolean b() {
        boolean bl;
        block3: {
            block2: {
                long l = R ^ 0x273DDAC13D3BL;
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

    public mB() {
        long l = R ^ 0xF9BD251382AL;
        long l10 = l ^ 0x50E3C3087D94L;
        super("KCA", "Key Click Action\nGhost mode supports all actions via vanilla key binds (no packets)\n", ModuleCategory.Misc, l10);
        this.y = new rI("Key", tl_.b(new Object[]{345}), "Key to run actions");
        this.z = new ModeOption("Mode", b5.Anarchy, "Mode for KCA\n - Anarchy: Direct packet-based actions (blatant)\n - Ghost: Vanilla key-bind based actions (legit)\n", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = R ^ 0x6F101866DF7CL;
                    long l10 = l ^ 0x1D7F44E9BD0FL;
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
        this.B = new ModeOption("Air", b4.EP, "What to do when facing the air");
        this.C = new ModeOption("Entity", b4.Friend, "What to do when facing an entity");
        this.D = new ModeOption("Block", b4.XP, "What to do when facing a block");
        this.E = new ModeOption("Flying", b4.Rocket, "What to do when elytra flying");
        this.F = new ModeOption("Swap", dN.Silent, "Swap mode for item actions", () -> {
            boolean bl;
            long l = R ^ 0x3D2032970AA4L;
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
                    if (((b4)this.B.a()).a) return true;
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
                if (((b4)this.C.a()).a) return true;
            }
            if (((b4)this.D.a()).a) return true;
            if (!((b4)this.E.a()).a) return false;
            return true;
        });
        this.G = new BooleanOption("MultiTask", false, "Perform actions while already using items", () -> {
            boolean bl;
            long l = R ^ 0x586C97599C9FL;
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
                    if (((b4)this.B.a()).a) return true;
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
                if (((b4)this.C.a()).a) return true;
            }
            if (((b4)this.D.a()).a) return true;
            if (!((b4)this.E.a()).a) return false;
            return true;
        });
        this.H = new rE("SwapDelay", new int[]{1, 3}, 0, 20, 1, "Min delay in ticks between hotbar swaps in ghost mode\nGates both swap-to and swap-back; useful to slow down swap-back\neven if the user doesn't press often\n", this::a);
        this.I = new BooleanOption("SwapBack", true, "Swap back to the previous hotbar slot after release\nWhen off, you stay on the swapped slot until you change it manually\n", this::a);
        this.J = new IntOption("FriendRange", 5, 1, 100, 1, "Custom reach distance for friend entities", () -> {
            boolean bl;
            long l = R ^ 0x6219ACBD839EL;
            try {
                bl = this.C.a() == b4.Friend;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.K = new BooleanOption("FriendWalls", true, "Allow targeting friends through walls", () -> {
            boolean bl;
            long l = R ^ 0x272A11E4F6FDL;
            try {
                bl = this.C.a() == b4.Friend;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.L = new Timer();
        this.M = new LinkedList();
        this.N = -1;
        this.O = new Timer();
        this.P = false;
        this.Q = false;
        this.p = true;
    }

    @Override
    public void l() {
        long l = R ^ 0x5C3E669285F2L;
        long l10 = l ^ 0x5C34A1285FEDL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        this.a(objectArray);
        this.N = -1;
        this.P = false;
        this.M.clear();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void a(Object[] objectArray) {
        Minecraft minecraft;
        block12: {
            block13: {
                CallSite callSite;
                block10: {
                    mB mB2;
                    block11: {
                        long l = (Long)objectArray[0];
                        l = R ^ l;
                        callSite = StringDecryptor.a("r", (long)-2508790235852660991L, (long)l);
                        mB2 = this;
                        if (callSite == null) break block10;
                        if (mB2.Q) break block11;
                        return;
                    }
                    mB2 = this;
                }
                mB2.Q = false;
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
        long l = R ^ 0x73276CDD0C97L;
        String string = b8.b();
        if (gH2.b == a__.Sequential) {
            for (Runnable runnable : this.M) {
                try {
                    runnable.run();
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            this.M.clear();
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
    public void a(f0 var1_1) {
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
        Object[] v21 = new Object[0];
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
        Object v4 = null;
        Object v5 = null;
        Object[] v6 = new Object[0];
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_6 = null;
        Object var11_7 = null;
        Object var12_9 = null;
        Object var13_8 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block65: {
            block64: {
                block63: {
                    block62: {
                        v0 = var2_2 = mB.R ^ 118569785258398L;
                        var4_3 = v0 ^ 34243480795636L;
                        var6_4 = v0 ^ 5869016286128L;
                        var8_5 = v0 ^ 89197574828171L;
                        var10_6 = b8.b();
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
                            if (var1_1.g != dJ.Press) return;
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
                            if (mB.l.gui.screen() == null) break block62;
                            return;
                        }
                    }
                    try {
                        if (this.a()) {
                            return;
                        }
                    }
                    catch (MatchException v5) {
                        throw new RuntimeException(v5);
                    }
                    v6 = new Object[3];
                    v6[2] = var1_1.d;
                    v6[1] = true;
                    v6[0] = var6_4;
                    try {
                        if (this.y.a(new Object[0]).b(v6) == false) return;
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
                                throw new RuntimeException(v9);
                            }
                        }
                    }
                    {
                        if (mB.l.hitResult == null) { /* pseudo: GOTO lbl_1000 */ }
                    }
                    try {
                        v10 = mB.l.hitResult.getType();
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
                        if (v10 != HitResult.Type.ENTITY) { /* pseudo: GOTO lbl_1000 */ }
                        v15 = mB.l.crosshairPickEntity instanceof Player;
                    }
                    if (!v15) { /* pseudo: GOTO lbl_1000 */ }
                    // pseudo: this.M.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onKey$0(), ()V)((mB)this));
                    try {
                        return;
                    }
                    catch (MatchException v16) {
                        try {
                            throw new RuntimeException(v16);
                        }
                        catch (MatchException v17) {
                            throw new RuntimeException(v17);
                        }
                    }
lbl_1000:
                    // 3 sources

                    {
                        v18 = this.C.a();
                    }
                    try {
                        if (v18 != b4.Friend) break block63;
                        v19 = this;
                    }
                    catch (MatchException v20) {
                        throw new RuntimeException(v20);
                    }
                    v21 = new Object[1];
                    v21[0] = var8_5;
                    var11_7 = StringDecryptor.a("\u00fd", (Object)v19, (Object)v21, (long)-1132788703320193523L, (long)var2_2);
                    try {
                        try {
                            if (var11_7 == null) break block63;
                        }
                        catch (MatchException v22) {
                            throw new RuntimeException(v22);
                        }
                        var13_8 = var11_7;
                        var12_9 = this;
                        // pseudo: this.M.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onKey$1(net.minecraft.world.entity.player.Player ), ()V)((mB)var12_9, (Player)var13_8));
                        return;
                    }
                    catch (MatchException v23) {
                        throw new RuntimeException(v23);
                    }
                }
                try {
                    v24 = mB.l;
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
                            try {
                                throw new RuntimeException(v27);
                            }
                            catch (MatchException v28) {
                                try {
                                    throw new RuntimeException(v28);
                                }
                                catch (MatchException v29) {
                                    throw new RuntimeException(v29);
                                }
                            }
                        }
                    }
                }
                {
                    if (v24.hitResult == null) break block64;
                    // pseudo: if (mB.l.hitResult.getType() != HitResult.Type.BLOCK) goto lbl169
                }
lbl_1000:
                // 1 sources

                {
                    // pseudo: this.M.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onKey$2(), ()V)((mB)this));
                    return;
                }
            }
            try {
                v30 = mB.l.player.isFallFlying();
            }
            catch (MatchException v31) {
                try {
                    throw new RuntimeException(v31);
                }
                catch (MatchException v32) {
                    try {
                        throw new RuntimeException(v32);
                    }
                    catch (MatchException v33) {
                        throw new RuntimeException(v33);
                    }
                }
            }
            {
                if (!v30) break block65;
            }
            // pseudo: this.M.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onKey$3(), ()V)((mB)this));
            return;
        }
        // pseudo: this.M.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onKey$4(), ()V)((mB)this));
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
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object[] v21 = new Object[0];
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
        Object v4 = null;
        Object v5 = null;
        Object[] v6 = new Object[0];
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_6 = null;
        Object var11_7 = null;
        Object var12_9 = null;
        Object var13_8 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block65: {
            block64: {
                block63: {
                    block62: {
                        v0 = var2_2 = mB.R ^ 131321226291507L;
                        var4_3 = v0 ^ 3976475386201L;
                        var6_4 = v0 ^ 28515533888285L;
                        var8_5 = v0 ^ 85379036620838L;
                        var10_6 = b8.b();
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
                            if (mB.l.gui.screen() == null) break block62;
                            return;
                        }
                    }
                    try {
                        if (this.a()) {
                            return;
                        }
                    }
                    catch (MatchException v5) {
                        throw new RuntimeException(v5);
                    }
                    v6 = new Object[3];
                    v6[2] = var1_1.d;
                    v6[1] = false;
                    v6[0] = var6_4;
                    try {
                        if (this.y.a(new Object[0]).b(v6) == false) return;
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
                                throw new RuntimeException(v9);
                            }
                        }
                    }
                    {
                        if (mB.l.hitResult == null) { /* pseudo: GOTO lbl_1000 */ }
                    }
                    try {
                        v10 = mB.l.hitResult.getType();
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
                        if (v10 != HitResult.Type.ENTITY) { /* pseudo: GOTO lbl_1000 */ }
                        v15 = mB.l.crosshairPickEntity instanceof Player;
                    }
                    if (!v15) { /* pseudo: GOTO lbl_1000 */ }
                    // pseudo: this.M.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onMouse$0(), ()V)((mB)this));
                    try {
                        return;
                    }
                    catch (MatchException v16) {
                        try {
                            throw new RuntimeException(v16);
                        }
                        catch (MatchException v17) {
                            throw new RuntimeException(v17);
                        }
                    }
lbl_1000:
                    // 3 sources

                    {
                        v18 = this.C.a();
                    }
                    try {
                        if (v18 != b4.Friend) break block63;
                        v19 = this;
                    }
                    catch (MatchException v20) {
                        throw new RuntimeException(v20);
                    }
                    v21 = new Object[1];
                    v21[0] = var8_5;
                    var11_7 = StringDecryptor.a("\u00fd", (Object)v19, (Object)v21, (long)-1663347701067850080L, (long)var2_2);
                    try {
                        try {
                            if (var11_7 == null) break block63;
                        }
                        catch (MatchException v22) {
                            throw new RuntimeException(v22);
                        }
                        var13_8 = var11_7;
                        var12_9 = this;
                        // pseudo: this.M.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onMouse$1(net.minecraft.world.entity.player.Player ), ()V)((mB)var12_9, (Player)var13_8));
                        return;
                    }
                    catch (MatchException v23) {
                        throw new RuntimeException(v23);
                    }
                }
                try {
                    v24 = mB.l;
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
                            try {
                                throw new RuntimeException(v27);
                            }
                            catch (MatchException v28) {
                                try {
                                    throw new RuntimeException(v28);
                                }
                                catch (MatchException v29) {
                                    throw new RuntimeException(v29);
                                }
                            }
                        }
                    }
                }
                {
                    if (v24.hitResult == null) break block64;
                    // pseudo: if (mB.l.hitResult.getType() != HitResult.Type.BLOCK) goto lbl169
                }
lbl_1000:
                // 1 sources

                {
                    // pseudo: this.M.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onMouse$2(), ()V)((mB)this));
                    return;
                }
            }
            try {
                v30 = mB.l.player.isFallFlying();
            }
            catch (MatchException v31) {
                try {
                    throw new RuntimeException(v31);
                }
                catch (MatchException v32) {
                    try {
                        throw new RuntimeException(v32);
                    }
                    catch (MatchException v33) {
                        throw new RuntimeException(v33);
                    }
                }
            }
            {
                if (!v30) break block65;
            }
            // pseudo: this.M.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onMouse$3(), ()V)((mB)this));
            return;
        }
        // pseudo: this.M.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onMouse$4(), ()V)((mB)this));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PostPlayerTickEvent postPlayerTickEvent) {
        long l;
        block54: {
            HitResult hitResult;
            block53: {
                boolean bl;
                boolean bl2;
                long l10;
                long l11 = l10 = R ^ 0x7C4F9896F4FL;
                long l12 = l11 ^ 0x7336BAE52725L;
                l = l11 ^ 0x6C4C2AB54EB5L;
                long l13 = l11 ^ 0x2BEE78A9B84L;
                String string = b8.b();
                try {
                    bl2 = mB.l.gui.screen() instanceof wo;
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
                    if (bl2) return;
                }
                try {
                    try {
                        if (this.a()) return;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l12;
                    bl = r1.a(objectArray);
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    if (!bl) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l13;
                try {
                    if (!this.y.a(new Object[0]).d(objectArray)) return;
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
                            }
                        }
                    }
                }
                {
                    if (mB.l.hitResult == null) break block53;
                }
                if (mB.l.hitResult.getType() == HitResult.Type.ENTITY) {
                    Minecraft minecraft = mB.l;
                    if (minecraft.crosshairPickEntity instanceof Player) {
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = (b4)this.C.a();
                        objectArray2[0] = l;
                        this.b(objectArray2);
                        return;
                    }
                }
            }
            try {
                hitResult = mB.l.hitResult;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (hitResult == null) break block54;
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
                            throw new RuntimeException(matchException12);
                        }
                    }
                }
            }
            {
                if (mB.l.hitResult.getType() != HitResult.Type.BLOCK) break block54;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = (b4)this.D.a();
            objectArray[0] = l;
            this.b(objectArray);
            return;
        }
        Minecraft minecraft = mB.l;
        try {
            if (minecraft.player.isFallFlying()) {
                Object[] objectArray = new Object[2];
                objectArray[1] = (b4)this.E.a();
                objectArray[0] = l;
                this.b(objectArray);
                return;
            }
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException13) {
                throw new RuntimeException(matchException13);
            }
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = (b4)this.B.a();
        objectArray[0] = l;
        this.b(objectArray);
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
        boolean v10 = false;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object[] v18 = new Object[0];
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object[] v24 = new Object[0];
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object[] v28 = new Object[0];
        Object v29 = null;
        Object[] v3 = new Object[0];
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object[] v37 = new Object[0];
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        boolean v40 = false;
        Object v41 = null;
        Object v42 = null;
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        Object v48 = null;
        Object v49 = null;
        Object[] v5 = new Object[0];
        Object[] v50 = new Object[0];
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
        long var16_9 = 0L;
        long var18_10 = 0L;
        long var20_11 = 0L;
        Object var22_12 = null;
        Object var23_13 = null;
        long var24_14 = 0L;
        Object var26_15 = null;
        Object var27_16 = null;
        Object var28_17 = null;
        Object var29_18 = null;
        long var2_2 = 0L;
        Object var30_19 = null;
        Object var31_20 = null;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block100: {
            block102: {
                block101: {
                    block99: {
                        block98: {
                            block103: {
                                block97: {
                                    v0 = var2_2 = mB.R ^ 134715627061251L;
                                    var4_3 = v0 ^ 15907190769769L;
                                    var6_4 = v0 ^ 101694314003093L;
                                    var8_5 = v0 ^ 140737272034504L;
                                    var10_6 = v0 ^ 124372922250162L;
                                    var12_7 = v0 ^ 43312444184153L;
                                    var14_8 = v0 ^ 134755314178588L;
                                    var16_9 = v0 ^ 85668447719956L;
                                    var18_10 = v0 ^ 3138709269531L;
                                    var20_11 = v0 ^ 70565602898238L;
                                    var22_12 = b8.b();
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
                                    if (!this.a()) {
                                        return;
                                    }
                                    try {
                                        if (mB.l.gui.screen() != null) {
                                            v3 = new Object[1];
                                            v3[0] = var14_8;
                                            this.a(v3);
                                            this.P = false;
                                            return;
                                        }
                                    }
                                    catch (MatchException v4) {
                                        throw new RuntimeException(v4);
                                    }
                                    v5 = new Object[1];
                                    v5[0] = var8_5;
                                    var23_13 = this.y.a(new Object[0]).d(v5);
                                    var24_14 = (long)this.H.f(new Object[0]) * mB.Y;
                                    var26_15 = false;
                                    try {
                                        if (var23_13) {
                                        }
                                        // pseudo: GOTO lbl249
                                    }
                                    catch (MatchException v6) {
                                        throw new RuntimeException(v6);
                                    }
                                    v7 = new Object[1];
                                    v7[0] = var18_10;
                                    var27_16 = StringDecryptor.a("\u00fd", (Object)this, (Object)v7, (long)4845341640567542939L, (long)var2_2);
                                    v8 = new Object[2];
                                    v8[1] = var20_11;
                                    v8[0] = var27_16;
                                    var28_17 = this.a(v8);
                                    try {
                                        if (this.P) break block97;
                                    }
                                    catch (MatchException v9) {
                                        throw new RuntimeException(v9);
                                    }
                                    v10 = true;
                                    break block103;
                                }
                                v10 = false;
                            }
                            var29_18 = v10;
                            try {
                                this.P = true;
                                v11 = var28_17;
                                v12 = b4.Friend;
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
                                                throw new RuntimeException(v17);
                                            }
                                        }
                                    }
                                }
                            }
                            {
                                if (v11 != v12) break block98;
                            }
                            if (var29_18 && var27_16 != null) {
                                v18 = new Object[2];
                                v18[1] = var27_16;
                                v18[0] = var12_7;
                                this.c(v18);
                            }
                            break block99;
                        }
                        try {
                            try {
                                if (var28_17 != b4.Ping) { /* pseudo: GOTO lbl_1000 */ }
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
                                    try {
                                        throw new RuntimeException(v22);
                                    }
                                    catch (MatchException v23) {
                                        throw new RuntimeException(v23);
                                    }
                                }
                            }
                        }
                        {
                            // pseudo: if (!var29_18) goto lbl_1000
                        }
lbl_1000:
                        // 1 sources

                        {
                            v24 = new Object[1];
                            v24[0] = var10_6;
                            tJ.a.f(v24);
                        }
lbl_1000:
                        // 2 sources

                        {
                            break block99;
                        }
lbl_1000:
                        // 1 sources

                        {
                            if (var28_17 == b4.None) break block99;
                        }
                        try {
                            v25 = var28_17.a;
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
                            if (!v25) break block99;
                        }
                        v28 = new Object[2];
                        v28[1] = var6_4;
                        v28[0] = var28_17;
                        var30_19 = this.a(v28);
                        try {
                            v29 = var30_19;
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
                            if (v29 == -1) break block99;
                        }
                        var31_20 = mB.l.player.getInventory().getSelectedSlot();
                        try {
                            v32 = var31_20;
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
                                    try {
                                        throw new RuntimeException(v35);
                                    }
                                    catch (MatchException v36) {
                                        throw new RuntimeException(v36);
                                    }
                                }
                            }
                        }
                        {
                            if (v32 == var30_19) { /* pseudo: GOTO lbl239 */ }
                            // pseudo: if (this.N != -1) goto lbl215
                        }
lbl_1000:
                        // 1 sources

                        {
                            this.N = var31_20;
                        }
lbl215:
                        // 2 sources

                        v37 = new Object[2];
                        v37[1] = (double)var24_14;
                        v37[0] = var16_9;
                        try {
                            try {
                                if (!this.O.a(v37)) break block99;
                            }
                            catch (MatchException v38) {
                                throw new RuntimeException(v38);
                            }
                            ((KeyBindingAccessor)mB.l.options.keyHotbarSlots[var30_19]).setClickCount(1);
                            this.O.a(new Object[0]);
                            this.H.g(new Object[0]);
                        }
                        catch (MatchException v39) {
                            throw new RuntimeException(v39);
                        }
                        try {
                            break block99;
lbl239:
                            // 1 sources

                            v40 = true;
                        }
                        catch (MatchException v41) {
                            throw new RuntimeException(v41);
                        }
                        var26_15 = v40;
                    }
                    try {
                        break block100;
lbl249:
                        // 1 sources

                        this.P = false;
                        v42 = this.N;
                    }
                    catch (MatchException v43) {
                        throw new RuntimeException(v43);
                    }
                    try {
                        try {
                            if (v42 == -1) break block100;
                        }
                        catch (MatchException v44) {
                            throw new RuntimeException(v44);
                        }
                        v45 = this.I.a();
                    }
                    catch (MatchException v46) {
                        throw new RuntimeException(v46);
                    }
                    try {
                        try {
                            if (v45) break block101;
                        }
                        catch (MatchException v47) {
                            throw new RuntimeException(v47);
                        }
                        this.N = -1;
                        break block100;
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
                v50 = new Object[2];
                v50[1] = (double)var24_14;
                v50[0] = var16_9;
                try {
                    try {
                        if (!this.O.a(v50)) break block100;
                    }
                    catch (MatchException v51) {
                        throw new RuntimeException(v51);
                    }
                    v52 = mB.l.player.getInventory().getSelectedSlot();
                }
                catch (MatchException v53) {
                    throw new RuntimeException(v53);
                }
                try {
                    try {
                        if (v52 == this.N) break block102;
                    }
                    catch (MatchException v54) {
                        throw new RuntimeException(v54);
                    }
                    ((KeyBindingAccessor)mB.l.options.keyHotbarSlots[this.N]).setClickCount(1);
                    this.O.a(new Object[0]);
                    this.H.g(new Object[0]);
                }
                catch (MatchException v55) {
                    throw new RuntimeException(v55);
                }
            }
            this.N = -1;
        }
        var27_16 = ((KeyBindingAccessor)mB.l.options.keyUse).getKey();
        try {
            v56 = var26_15;
        }
        catch (MatchException v57) {
            try {
                throw new RuntimeException(v57);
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
                        throw new RuntimeException(v60);
                    }
                }
            }
        }
        {
            if (!v56) { /* pseudo: GOTO lbl_1000 */ }
        }
        KeyMapping.set((InputConstants.Key)var27_16, true);
        this.Q = true;
        this.O.a(new Object[0]);
        return;
lbl_1000:
        // 1 sources

        {
            if (this.Q == false) return;
        }
        this.Q = false;
        KeyMapping.set((InputConstants.Key)var27_16, InputConstants.isKeyDown(mB.l.getWindow(), var27_16.getValue()));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Player b(Object[] objectArray) {
        long l;
        long l10;
        block18: {
            l10 = (Long)objectArray[0];
            l = (l10 = R ^ l10) ^ 0x6A292771A97FL;
            CallSite callSite = StringDecryptor.a("r", (long)7721849028401178886L, (long)l10);
            if (this.C.a() != b4.Friend) {
                return null;
            }
            HitResult hitResult = mB.l.hitResult;
            if (l10 >= 0L && callSite != null) {
                try {
                    if (hitResult == null) break block18;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Minecraft minecraft = mB.l;
                hitResult = minecraft.hitResult;
            }
            if (hitResult.getType() == HitResult.Type.ENTITY) {
                Entity entity;
                Entity entity2 = entity = mB.l.crosshairPickEntity;
                if (callSite == null) return (Player)entity2;
                try {
                    if (!(entity2 instanceof Player)) break block18;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                entity2 = entity;
                return (Player)entity2;
            }
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        return StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)7616639871984394233L, (long)l10);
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
        long l = (Long)objectArray[0];
        Player player = (Player)objectArray[1];
        long l10 = l = R ^ l;
        long l11 = l10 ^ 0x460690C77EB9L;
        long l12 = l10 ^ 0x2575F1B85731L;
        long l13 = l10 ^ 0x6BFA7A6F79A8L;
        CallSite callSite = StringDecryptor.a("r", (long)5866960483939193668L, (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l11;
        objectArray2[0] = player;
        CallSite callSite2 = StringDecryptor.a("r", (Object)objectArray2, (long)5980743027486336602L, (long)l);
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
                StringDecryptor.a("r", (Object)new Object[]{StringDecryptor.a("\u00fd", (Object)player.getName(), (long)5978669900639197135L, (long)l)}, (long)5955552003956599913L, (long)l);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l12;
                objectArray3[0] = new un_((String)((Object)StringDecryptor.a("\u00fd", (Object)this, (long)5859544785576035121L, (long)l)), " Unfriended " + (String)((Object)StringDecryptor.a("\u00fd", (Object)player.getName(), (long)5978669900639197135L, (long)l)), dv_.PLAYERS_REMOVE, dR.Normal);
                uq_.a(objectArray3);
                return;
            }
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = StringDecryptor.a("\u00fd", (Object)player.getName(), (long)5978669900639197135L, (long)l);
            objectArray4[0] = l13;
            callSite2 = StringDecryptor.a("r", (Object)objectArray4, (long)5798924871147916405L, (long)l);
        }
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l12;
        objectArray5[0] = new un_((String)((Object)StringDecryptor.a("\u00fd", (Object)this, (long)5859544785576035121L, (long)l)), " Friended " + (String)((Object)StringDecryptor.a("\u00fd", (Object)player.getName(), (long)5978669900639197135L, (long)l)), dv_.PLAYERS_ADD, dR.Normal);
        uq_.a(objectArray5);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        long l16;
        long l17;
        b4 b42;
        long l18;
        block65: {
            l18 = (Long)objectArray[0];
            b42 = (b4)((Object)objectArray[1]);
            long l19 = l18 = R ^ l18;
            long l20 = l19 ^ 0x7C51E06934F5L;
            l17 = l19 ^ 0x7FFC2592DA3FL;
            l16 = l19 ^ 0x320F308FB0E0L;
            l15 = l19 ^ 0x71D81F13B5CFL;
            l14 = l19 ^ 0xACF46AA6FC0L;
            l13 = l19 ^ 0x37C25C2C65D3L;
            l12 = l19 ^ 0x3638A816CE66L;
            l11 = l19 ^ 0x517C51F09968L;
            l10 = l19 ^ 0x339177C8B33DL;
            l = l19 ^ 0x1FF3DA27B7F1L;
            CallSite callSite = StringDecryptor.a("r", (long)-6975278194148778723L, (long)l18);
            try {
                if (!b42.a) break block65;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l20;
            objectArray2[0] = (boolean)this.G.a();
            CallSite callSite2 = StringDecryptor.a("r", (Object)objectArray2, (long)-6965770359513087280L, (long)l18);
            if (callSite2 != false) {
                return;
            }
        }
        switch (b42.ordinal()) {
            case 2: {
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l14;
                tJ.a.f(objectArray3);
                return;
            }
            case 4: {
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = l15;
                objectArray4[1] = (dN)this.F.a();
                objectArray4[0] = itemStack -> {
                    boolean bl;
                    long l = R ^ 0x40A0462646FAL;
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
                mB mB2 = this;
                Object[] objectArray5 = new Object[5];
                objectArray5[4] = n;
                objectArray5[3] = l13;
                objectArray5[2] = (dN)this.F.a();
                objectArray5[1] = 124;
                objectArray5[0] = mB2;
                tB.f(objectArray5);
                if (!mB.l.player.getCooldowns().isOnCooldown(mB.l.player.getMainHandItem())) {
                    Object[] objectArray6 = new Object[2];
                    objectArray6[1] = l17;
                    objectArray6[0] = InteractionHand.MAIN_HAND;
                    uf_.a(objectArray6);
                    mB.l.player.connection.send(new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
                }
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
                    bl = this.L.a(objectArray8);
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
                objectArray9[2] = l15;
                objectArray9[1] = (dN)this.F.a();
                objectArray9[0] = itemStack -> {
                    boolean bl;
                    long l = R ^ 0x3344F0A67883L;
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
                objectArray10[2] = (dN)this.F.a();
                objectArray10[1] = 124;
                objectArray10[0] = this;
                tB.f(objectArray10);
                Object[] objectArray11 = new Object[2];
                objectArray11[1] = l17;
                objectArray11[0] = InteractionHand.MAIN_HAND;
                uf_.a(objectArray11);
                mB.l.player.connection.send(new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
                this.L.a(new Object[0]);
                Object[] objectArray12 = new Object[2];
                objectArray12[1] = l10;
                objectArray12[0] = this;
                tB.i(objectArray12);
                return;
            }
            case 1: {
                Entity entity;
                try {
                    entity = mB.l.crosshairPickEntity;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (entity == null) return;
                Entity entity2 = mB.l.crosshairPickEntity;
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
                objectArray13[1] = l16;
                objectArray13[0] = entity2;
                if (StringDecryptor.a("r", (Object)objectArray13, (long)-7158847566619121661L, (long)l18) == false) {
                    Object[] objectArray14 = new Object[2];
                    objectArray14[1] = StringDecryptor.a("\u00fd", (Object)entity2.getName(), (long)-7160173030937486954L, (long)l18);
                    objectArray14[0] = l;
                    StringDecryptor.a("r", (Object)objectArray14, (long)-7052461663152520660L, (long)l18);
                    Object[] objectArray15 = new Object[2];
                    objectArray15[1] = l11;
                    objectArray15[0] = new un_((String)((Object)StringDecryptor.a("\u00fd", (Object)this, (long)-6987267861957292696L, (long)l18)), " Friended " + (String)((Object)StringDecryptor.a("\u00fd", (Object)entity2.getName(), (long)-7160173030937486954L, (long)l18)), dv_.PLAYERS_ADD, dR.Normal);
                    uq_.a(objectArray15);
                    return;
                }
                StringDecryptor.a("r", (Object)new Object[]{StringDecryptor.a("\u00fd", (Object)entity2.getName(), (long)-7160173030937486954L, (long)l18)}, (long)-7133936041073171920L, (long)l18);
                Object[] objectArray16 = new Object[2];
                objectArray16[1] = l11;
                objectArray16[0] = new un_((String)((Object)StringDecryptor.a("\u00fd", (Object)this, (long)-6987267861957292696L, (long)l18)), " Unfriended " + (String)((Object)StringDecryptor.a("\u00fd", (Object)entity2.getName(), (long)-7160173030937486954L, (long)l18)), dv_.PLAYERS_REMOVE, dR.Normal);
                uq_.a(objectArray16);
                return;
            }
            case 5: {
                Object[] objectArray17 = new Object[3];
                objectArray17[2] = l15;
                objectArray17[1] = (dN)this.F.a();
                objectArray17[0] = itemStack -> {
                    boolean bl;
                    long l = R ^ 0x69ECF7B2D67EL;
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
                mB mB3 = this;
                Object[] objectArray18 = new Object[5];
                objectArray18[4] = n;
                objectArray18[3] = l13;
                objectArray18[2] = (dN)this.F.a();
                objectArray18[1] = 124;
                objectArray18[0] = mB3;
                tB.f(objectArray18);
                if (!mB.l.player.getCooldowns().isOnCooldown(mB.l.player.getMainHandItem())) {
                    Object[] objectArray19 = new Object[2];
                    objectArray19[1] = l17;
                    objectArray19[0] = InteractionHand.MAIN_HAND;
                    uf_.a(objectArray19);
                    mB.l.player.connection.send(new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
                }
                Object[] objectArray20 = new Object[2];
                objectArray20[1] = l10;
                objectArray20[0] = this;
                tB.i(objectArray20);
                return;
            }
        }
    }

    private /* synthetic */ void lambda$onMouse$4() {
        long l = R ^ 0x6A2618A3C90CL;
        long l10 = l ^ 0x43CE232A510FL;
        Object[] objectArray = new Object[2];
        objectArray[1] = (b4)this.B.a();
        objectArray[0] = l10;
        this.d(objectArray);
    }

    private /* synthetic */ void lambda$onMouse$3() {
        long l = R ^ 0xA3B4302650CL;
        long l10 = l ^ 0x23D3788BFD0FL;
        Object[] objectArray = new Object[2];
        objectArray[1] = (b4)this.E.a();
        objectArray[0] = l10;
        this.d(objectArray);
    }

    private /* synthetic */ void lambda$onMouse$2() {
        long l = R ^ 0x54B48664A153L;
        long l10 = l ^ 0x7D5CBDED3950L;
        Object[] objectArray = new Object[2];
        objectArray[1] = (b4)this.D.a();
        objectArray[0] = l10;
        this.d(objectArray);
    }

    private /* synthetic */ void lambda$onMouse$1(Player player) {
        long l = R ^ 0x702C3CDCB76DL;
        long l10 = l ^ 0x2DCDA71DE137L;
        Object[] objectArray = new Object[2];
        objectArray[1] = player;
        objectArray[0] = l10;
        this.c(objectArray);
    }

    private /* synthetic */ void lambda$onMouse$0() {
        long l = R ^ 0x729A1AEA07F4L;
        long l10 = l ^ 0x5B7221639FF7L;
        Object[] objectArray = new Object[2];
        objectArray[1] = (b4)this.C.a();
        objectArray[0] = l10;
        this.d(objectArray);
    }

    private /* synthetic */ void lambda$onKey$4() {
        long l = R ^ 0x1DF923EE4AB6L;
        long l10 = l ^ 0x34111867D2B5L;
        Object[] objectArray = new Object[2];
        objectArray[1] = (b4)this.B.a();
        objectArray[0] = l10;
        this.d(objectArray);
    }

    private /* synthetic */ void lambda$onKey$3() {
        long l = R ^ 0x3FC4B4786984L;
        long l10 = l ^ 0x162C8FF1F187L;
        Object[] objectArray = new Object[2];
        objectArray[1] = (b4)this.E.a();
        objectArray[0] = l10;
        this.d(objectArray);
    }

    private /* synthetic */ void lambda$onKey$2() {
        long l = R ^ 0x1A6E63119AFCL;
        long l10 = l ^ 0x3386589802FFL;
        Object[] objectArray = new Object[2];
        objectArray[1] = (b4)this.D.a();
        objectArray[0] = l10;
        this.d(objectArray);
    }

    private /* synthetic */ void lambda$onKey$1(Player player) {
        long l = R ^ 0x6B4D2F74D17BL;
        long l10 = l ^ 0x36ACB4B58721L;
        Object[] objectArray = new Object[2];
        objectArray[1] = player;
        objectArray[0] = l10;
        this.c(objectArray);
    }

    private /* synthetic */ void lambda$onKey$0() {
        long l = R ^ 0x6B9E63EC95DEL;
        long l10 = l ^ 0x427658650DDDL;
        Object[] objectArray = new Object[2];
        objectArray[1] = (b4)this.C.a();
        objectArray[0] = l10;
        this.d(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        R = 44801942783090L;
        U = new HashMap(13);
        long l = R ^ 0x39D230D20F94L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -1907268526916605135L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                Y = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new mB();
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

