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
import dev.boze.client.Option;
import dev.boze.client.PrePlayerTickEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.cG;
import dev.boze.client.cH;
import dev.boze.client.cI;
import dev.boze.client.cJ;
import dev.boze.client.cX;
import dev.boze.client.ct_;
import dev.boze.client.fW;
import dev.boze.client.gP;
import dev.boze.client.gb_;
import dev.boze.client.gc_;
import dev.boze.client.gf_;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixin.EntityAccessor;
import dev.boze.client.mixin.MinecraftClientAccessor;
import dev.boze.client.mixininterfaces.IClientPlayerEntity;
import dev.boze.client.nI;
import dev.boze.client.nJ;
import dev.boze.client.nL;
import dev.boze.client.no_;
import dev.boze.client.nz_;
import dev.boze.client.r1;
import dev.boze.client.r2;
import dev.boze.client.s_;
import dev.boze.client.tP;
import dev.boze.client.uf_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.AnvilScreen;
import net.minecraft.client.gui.screens.inventory.BookEditScreen;
import net.minecraft.client.gui.screens.inventory.CommandBlockEditScreen;
import net.minecraft.client.gui.screens.inventory.SignEditScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class nl_
extends Module {
    public static final nl_ x;
    private ModeOption y;
    private BooleanOption z;
    private final BooleanOption A;
    public final ModeOption B;
    private final ModeOption C;
    private final IntOption D;
    private final BooleanOption E;
    private final BooleanOption F;
    private final BooleanOption G;
    public ModeOption H;
    private final BooleanOption I;
    private final BooleanOption J;
    private final BooleanOption K;
    private final BooleanOption L;
    public final BooleanOption M;
    public BooleanOption N;
    public BooleanOption O;
    private long P;
    private LinkedList Q;
    private boolean R;
    private boolean S;
    private int T;
    private int U;
    private boolean V;
    private boolean W;
    private boolean X;
    private boolean Y;
    private boolean Z;
    public boolean aa;
    private static final long ab;
    private static final Map db;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public cH a(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object[] v11 = new Object[0];
        Object[] v12 = new Object[0];
        Object v15 = null;
        Object[] v17 = new Object[0];
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v3 = null;
        Object[] v4 = new Object[0];
        boolean v5 = false;
        Object[] v6 = new Object[0];
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        Object var12_7 = null;
        Object var13_8 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block42: {
            block40: {
                block39: {
                    block41: {
                        var2_2 = (Long)var1_1[0];
                        v0 = var2_2 = nl_.ab ^ var2_2;
                        var4_3 = v0 ^ 119467474671698L;
                        var6_4 = v0 ^ 121450603784768L;
                        var8_5 = v0 ^ 112795614692569L;
                        var10_6 = v0 ^ 120808367388485L;
                        var12_7 = StringDecryptor.a("r", (long)-1212933232529080102L, (long)var2_2);
                        v1 = nz_.x;
                        if (var12_7 == null) break block41;
                        try {
                            if (StringDecryptor.a("\u00fd", (Object)v1, (Object)new Object[0], (long)-1163143718654130618L, (long)var2_2) != false) {
                            }
                            // pseudo: GOTO lbl_1000
                        }
                        catch (MatchException v2) {
                            throw v2;
                        }
                        catch (MatchException v3) {
                            throw v3;
                        }
                        v1 = nz_.x;
                    }
                    v4 = new Object[1];
                    v4[0] = var8_5;
                    if (StringDecryptor.a("\u00fd", (Object)v1, (Object)v4, (long)-1319973939258344475L, (long)var2_2) == cX.Recast) {
                        v5 = true;
                    } else lbl_1000:
                    // 2 sources

                    {
                        v5 = false;
                    }
                    var13_8 = v5;
                    v6 = new Object[1];
                    v6[0] = var10_6;
                    v7 /* !! */  = StringDecryptor.a("\u00fd", (Object)this, (Object)v6, (long)-1383004059589118289L, (long)var2_2);
                    v8 = var12_7;
                    if (var2_2 >= 0L) {
                        if (v8 != null) {
                            if (v7 /* !! */  != false) return cH.Off;
                            v7 /* !! */  = (CallSite)var13_8;
                        }
                        v8 = var12_7;
                    }
                    if (v8 != null) {
                        block38: {
                            try {
                                if (v7 /* !! */  == false) break block38;
                            }
                            catch (MatchException v9) {
                                throw v9;
                            }
                            catch (MatchException v10) {
                                throw v10;
                            }
                            v11 = new Object[1];
                            v11[0] = var6_4;
                            v12 = new Object[1];
                            v12[0] = var4_3;
                            v7 /* !! */  = StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)nz_.x, (Object)v11, (long)-1156392833689763699L, (long)var2_2), (Object)v12, (long)-1180222709140301801L, (long)var2_2);
                            if (var12_7 == null) break block39;
                            if (v7 /* !! */  != false) return cH.Off;
                        }
                        v15 = nz_.x;
                        if (var2_2 <= 0L || var12_7 == null) break block40;
                        v7 /* !! */  = StringDecryptor.a("\u00fd", (Object)v15, (Object)new Object[0], (long)-1163143718654130618L, (long)var2_2);
                    }
                }
                if (v7 /* !! */  == false) break block42;
                v15 = nz_.x;
            }
            v17 = new Object[1];
            v17[0] = var8_5;
            v18 = StringDecryptor.a("\u00fd", (Object)v15, (Object)v17, (long)-1319973939258344475L, (long)var2_2);
            if (var12_7 == null) return (cH)v18;
            try {
                if (v18 == cX.Packet) {
                    return cH.Off;
                }
            }
            catch (MatchException v19) {
                throw v19;
            }
            catch (MatchException v20) {
                throw v20;
            }
        }
        v18 = this.y.a();
        return (cH)v18;
    }

    public nl_() {
        long l;
        long l10 = l = ab ^ 0x14EFFEBFF48DL;
        long l11 = l10 ^ 0x2C0FE0300AEEL;
        long l12 = l10 ^ 0x1878DB0E3D0BL;
        long l13 = l10 ^ 0x6E4AC203D1FEL;
        long l14 = l10 ^ 0x45781AFDD0F3L;
        int n = (int)(l14 >>> 32);
        int n10 = (int)(l14 << 32 >>> 48);
        int n11 = (int)(l14 << 48 >>> 48);
        super("NoSlow", "Prevents items and blocks from slowing you down", ModuleCategory.Movement, l13);
        this.y = new ModeOption("Items", cH.On, "Mode to use for items\n - Off: Don't NoSlow items\n - On: Vanilla NoSlow\n - GrimV3: Grim V3 NoSlow\n - GrimV3Old: Old Grim V3 NoSlow\n - NCP: NCP NoSlow\n - NCPStrict: NCP Updated NoSlow\n - GrimV2: Grim V2 NoSlow\n - GrimV2Old: Grim V2 old version NoSlow\n - Blink: Blink NoSlow\nGrimV3 only works when you start eating standing still\nYou can move, but only once you start eating\nIf you start eating while moving, it won't NoSlow\n");
        this.z = new BooleanOption("OnlyOffhand", false, l11, "Only apply noslow to offhand items", (Option)this.y);
        this.A = new BooleanOption("GroundCheck", false, "Only start noslowing when on ground", l12, () -> {
            boolean bl;
            long l = ab ^ 0x8DE021EB865L;
            long l10 = l ^ 0x43081E965121L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == cH.Blink;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.y);
        this.B = new ModeOption("Webs", cI.Off, "Mode to use for webs\n - Off: Don't NoSlow in webs\n - Vanilla: Vanilla web NoSlow\n - Grim: Grim web NoSlow\n - GrimOld: Old Grim web NoSlow\n - WebTP: WebTP web NoSlow\n");
        this.C = new ModeOption("WebTPMode", cJ.Strict, "Mode for WebTP", () -> {
            boolean bl;
            long l = ab ^ 0x68F31438326AL;
            try {
                bl = this.B.a() == cI.WebTP;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.D = new IntOption(n, (short)n10, "ShiftTicks", 3, (char)n11, 0, 10, 1, "Amount of ticks to shift per tick while moving through webs", this.C);
        this.E = new BooleanOption("SoulSand", false, "Prevents Soul Sand from slowing you down");
        this.F = new BooleanOption("SlimeBlocks", false, "Prevents Slime Blocks from slowing you down");
        this.G = new BooleanOption("Ladders", false, "Prevents Ladders from slowing you down");
        this.H = new ModeOption("InvMove", cG.On, "Lets you move around while in inventories\n - Off: No inventory move\n - On: Normal inventory move\n - NCPStrict: NCP Updated inventory move\n");
        this.I = new BooleanOption("OnlyPickup", false, "Only apply strict to pickups, not swaps or quickmoves", l12, () -> {
            boolean bl;
            long l = ab ^ 0x1523C1871971L;
            try {
                bl = this.H.a() == cG.NCPStrict;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.H);
        this.J = new BooleanOption("Sneak", false, l11, "Allows you to sneak while in inventories", (Option)this.H);
        this.K = new BooleanOption("Look", true, l11, "Lets you use arrow keys to look around while in inventories", (Option)this.H);
        this.L = new BooleanOption("IgnoreClientGUI", false, l11, "Don't move in client GUI, only in inventories", (Option)this.H);
        this.M = new BooleanOption("Portals", true, "Lets you use GUIs in Nether Portals");
        this.N = new BooleanOption("Sneaking", false, "Prevents sneaking from slowing you down");
        this.O = new BooleanOption("Crawling", false, "Prevents crawling from slowing you down");
        this.P = 0L;
        this.Q = new LinkedList();
        this.R = false;
        this.S = false;
        this.aa = false;
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x69A85425BD8L;
        this.R = false;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-368598906658816399L, (long)l);
    }

    @Override
    public void l() {
        long l = ab ^ 0x79E34B77E53FL;
        long l10 = l ^ 0x4393CE4AA58EL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        this.f(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gf_ var1_1) {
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
        Object[] v18 = new Object[0];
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
        Object[] v32 = new Object[0];
        Object[] v33 = new Object[0];
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        block64: {
            block63: {
                block62: {
                    block65: {
                        v0 = var2_2 = nl_.ab ^ 38238024142657L;
                        var4_3 = v0 ^ 115521321199109L;
                        var6_4 = v0 ^ 133799166093762L;
                        var8_5 = ct_.b();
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
                                        try {
                                            throw new RuntimeException(v5);
                                        }
                                        catch (MatchException v6) {
                                            try {
                                                throw new RuntimeException(v6);
                                            }
                                            catch (MatchException v7) {
                                                try {
                                                    throw new RuntimeException(v7);
                                                }
                                                catch (MatchException v8) {
                                                    throw new RuntimeException(v8);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        {
                            v9 = new Object[1];
                            v9[0] = var4_3;
                            if (v1.a(v9) != cH.NCPStrict) break block62;
                            v10 = nl_.l.player.isUsingItem();
                        }
                        if (!v10) break block62;
                        if (nl_.l.player.getUsedItemHand() == InteractionHand.OFF_HAND) break block65;
                        if (this.z.a().booleanValue()) break block62;
                    }
                    var1_1.k = true;
                }
                try {
                    v11 = this.Q.isEmpty();
                }
                catch (MatchException v12) {
                    throw new RuntimeException(v12);
                }
                try {
                    if (v11) break block63;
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
                                throw new RuntimeException(v16);
                            }
                        }
                    }
                }
                {
                    if (nl_.l.player.isUsingItem()) break block63;
                }
                try {
                    if (this.R) break block63;
lbl90:
                    // 2 sources

                    while (true) {
                        if (this.Q.isEmpty() != false) return;
                        break;
                    }
                }
                catch (MatchException v17) {
                    throw new RuntimeException(v17);
                }
                nl_.l.player.connection.send((Packet)this.Q.poll());
                // pseudo: while (true)
            }
            try {
                v18 = new Object[1];
                v18[0] = var4_3;
                if (this.a(v18) != cH.GrimV2) return;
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
                if (nl_.l.player.isUsingItem() == false) return;
            }
            try {
                try {
                    if (nl_.l.player.isHandsBusy() != false) return;
                }
                catch (MatchException v22) {
                    throw new RuntimeException(v22);
                }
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
                v25 = nl_.l.player.isFallFlying();
            }
            try {
                if (v25 != false) return;
                v26 = nl_.l.player;
            }
            catch (MatchException v27) {
                throw new RuntimeException(v27);
            }
            try {
                v28 = v26.getUsedItemHand();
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
                if (v28 != InteractionHand.OFF_HAND) break block64;
            }
            v32 = new Object[2];
            v32[1] = var6_4;
            v32[0] = InteractionHand.MAIN_HAND;
            uf_.a(v32);
            return;
        }
        v33 = new Object[2];
        v33[1] = var6_4;
        v33[0] = InteractionHand.OFF_HAND;
        uf_.a(v33);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=100)
    public void a(gc_ gc_2) {
        int n;
        int n10;
        block95: {
            block94: {
                block93: {
                    long l;
                    block92: {
                        double d;
                        LocalPlayer localPlayer;
                        boolean bl;
                        block90: {
                            block89: {
                                long l10 = ab ^ 0x5060767008B0L;
                                l = l10 ^ 0x2EA86A6C43C0L;
                                String string = ct_.b();
                                try {
                                    if (r2.p) {
                                        return;
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw new RuntimeException(matchException);
                                }
                                try {
                                    try {
                                        if (!this.E.a().booleanValue()) break block89;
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
                                        try {
                                            throw new RuntimeException(matchException2);
                                        }
                                        catch (MatchException matchException3) {
                                            throw new RuntimeException(matchException3);
                                        }
                                    }
                                }
                                {
                                    if (nl_.l.level.getBlockState(nl_.l.player.blockPosition()).getBlock() != Blocks.SOUL_SAND) break block89;
                                }
                                nl_.l.player.setDeltaMovement(nl_.l.player.getDeltaMovement().multiply(2.5, 1.0, 2.5));
                            }
                            try {
                                try {
                                    if (!this.G.a().booleanValue()) break block90;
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
                            if (nl_.l.player.isSuppressingSlidingDownLadder() && nl_.l.player.getDeltaMovement().y > 0.0) {
                                Object[] objectArray = new Object[2];
                                objectArray[1] = Blocks.LADDER;
                                objectArray[0] = l;
                                if (s_.l(objectArray)) {
                                    nl_.l.player.setDeltaMovement(nl_.l.player.getDeltaMovement().x, 0.169, nl_.l.player.getDeltaMovement().z);
                                }
                            }
                        }
                        try {
                            bl = this.F.a();
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        try {
                            if (!bl) break block92;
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
                                    throw new RuntimeException(matchException11);
                                }
                            }
                        }
                        {
                            if (nl_.l.level.getBlockState(BlockPos.containing(nl_.l.player.position().add(0.0, -0.01, 0.0))).getBlock() != Blocks.SLIME_BLOCK) break block92;
                        }
                        try {
                            localPlayer = nl_.l.player;
                        }
                        catch (MatchException matchException) {
                            try {
                                throw new RuntimeException(matchException);
                            }
                            catch (MatchException matchException12) {
                                throw new RuntimeException(matchException12);
                            }
                        }
                        {
                            if (!localPlayer.onGround()) break block92;
                        }
                        double d9 = Math.abs(nl_.l.player.getDeltaMovement().y);
                        try {
                            double d10 = d9 - 0.1;
                            d = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
                        }
                        catch (MatchException matchException) {
                            try {
                                throw new RuntimeException(matchException);
                            }
                            catch (MatchException matchException13) {
                                throw new RuntimeException(matchException13);
                            }
                        }
                        if (d < 0 && !nl_.l.player.isSteppingCarefully()) {
                            double d11 = 1.0 / (0.4 + d9 * 0.2);
                            nl_.l.player.setDeltaMovement(nl_.l.player.getDeltaMovement().multiply(d11, 1.0, d11));
                        }
                    }
                    try {
                        if (this.B.a() != cI.WebTP) return;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException14) {
                            try {
                                throw new RuntimeException(matchException14);
                            }
                            catch (MatchException matchException15) {
                                throw new RuntimeException(matchException15);
                            }
                        }
                    }
                    {
                        Object[] objectArray = new Object[2];
                        objectArray[1] = Blocks.COBWEB;
                        objectArray[0] = l;
                        if (!s_.l(objectArray)) return;
                    }
                    try {
                        if (Math.floor(nl_.l.player.position().y) == nl_.l.player.position().y) return;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException16) {
                            try {
                                throw new RuntimeException(matchException16);
                            }
                            catch (MatchException matchException17) {
                                try {
                                    throw new RuntimeException(matchException17);
                                }
                                catch (MatchException matchException18) {
                                    throw new RuntimeException(matchException18);
                                }
                            }
                        }
                    }
                    {
                        if (this.C.a() != cJ.Strict) break block93;
                    }
                    gc_2.e = new Vec3(gc_2.e.x, Math.min(gc_2.e.y, 0.0), gc_2.e.z);
                    gc_2.f = true;
                    break block95;
                }
                try {
                    if (this.C.a() != cJ.Horizontal) break block94;
                    gc_2.e = gc_2.e.multiply(4.0, 1.0, 4.0);
                    gc_2.f = true;
                    break block95;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException19) {
                        throw new RuntimeException(matchException19);
                    }
                }
            }
            gc_2.e = gc_2.e.multiply(4.0, 20.0, 4.0);
            gc_2.f = true;
        }
        try {
            n10 = this.D.a(new Object[0]);
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException20) {
                throw new RuntimeException(matchException20);
            }
        }
        {
            if (n10 <= 0) return;
        }
        r2.p = true;
        int n11 = n = 1;
        while (true) {
            if (n >= this.D.a(new Object[0])) {
                r2.p = false;
                return;
            }
            try {
                nl_.l.player.move(gc_2.d, gc_2.e);
                ((IClientPlayerEntity)((Object)nl_.l.player)).sendMovementPackets(nl_.l.player.onGround());
                ++n;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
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
    private void a(PrePlayerTickEvent prePlayerTickEvent) {
        boolean bl;
        long l;
        long l10 = l = ab ^ 0x1C35EE98D858L;
        long l11 = l10 ^ 0x4D1A8011F0FFL;
        long l12 = l10 ^ 0x1175B1C581B9L;
        long l13 = l10 ^ 0x62FDF2849328L;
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
            if (this.B.a() != cI.Grim) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            Object[] objectArray = new Object[2];
            objectArray[1] = Blocks.COBWEB;
            objectArray[0] = l13;
            bl = s_.l(objectArray);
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
            if (!nl_.l.player.onGround()) return;
            Object[] objectArray = new Object[2];
            objectArray[1] = l12;
            objectArray[0] = (double)0.64f;
            this.a(objectArray);
            return;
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
    // removed duplicate method

    /*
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
    public void b(Object[] objectArray) {
        CallSite callSite;
        block15: {
            long l = (Long)objectArray[0];
            long l10 = l = ab ^ l;
            long l11 = l10 ^ 0x27844125B5FL;
            long l12 = l10 ^ 0x62C5C9C748A5L;
            CallSite callSite2 = StringDecryptor.a("r", (long)5821681783967792954L, (long)l);
            nl_ nl_2 = this;
            if (callSite2 != null) {
                try {
                    if (StringDecryptor.a("\u00fd", (Object)nl_2, (Object)new Object[0], (long)5781392570788706726L, (long)l) == false) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                nl_2 = this;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l11;
            if (StringDecryptor.a("\u00fd", (Object)nl_2, (Object)objectArray2, (long)5900212062739981653L, (long)l) != cH.Blink) return;
            try {
                callSite = StringDecryptor.a("\u00fd", (Object)no_.x, (Object)new Object[0], (long)5781392570788706726L, (long)l);
                if (l <= 0L || callSite2 == null) break block15;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (callSite != false) return;
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l12;
            callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)5993897721722947919L, (long)l);
        }
        if (callSite != false) return;
        nl_.l.player.releaseUsingItem();
        ((MinecraftClientAccessor)((Object)l)).setItemUseCooldown(4);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fW var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v100 = null;
        Object v101 = null;
        Object v102 = null;
        Object v103 = null;
        Object v104 = null;
        Object v105 = null;
        Object v106 = null;
        Object v107 = null;
        Object v108 = null;
        Object v109 = null;
        Object v11 = null;
        Object v110 = null;
        Object v111 = null;
        Object v112 = null;
        Object v113 = null;
        Object v114 = null;
        Object v115 = null;
        Object v116 = null;
        Object v117 = null;
        Object v118 = null;
        Object v119 = null;
        Object v12 = null;
        Object v120 = null;
        Object v121 = null;
        Object v122 = null;
        Object v123 = null;
        Object v124 = null;
        Object v125 = null;
        Object v126 = null;
        Object v127 = null;
        Object[] v128 = new Object[0];
        Object v129 = null;
        Object v13 = null;
        Object v130 = null;
        Object v131 = null;
        Object[] v132 = new Object[0];
        Object v133 = null;
        Object v134 = null;
        Object v135 = null;
        Object v136 = null;
        Object v137 = null;
        Object v138 = null;
        Object v139 = null;
        Object[] v14 = new Object[0];
        Object v140 = null;
        Object v141 = null;
        Object v142 = null;
        Object v143 = null;
        Object v144 = null;
        Object v145 = null;
        Object v146 = null;
        Object v147 = null;
        Object v148 = null;
        Object v149 = null;
        Object v15 = null;
        Object v150 = null;
        Object v151 = null;
        Object v152 = null;
        Object v153 = null;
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
        Object[] v31 = new Object[0];
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object[] v40 = new Object[0];
        Object[] v41 = new Object[0];
        Object v42 = null;
        Object[] v43 = new Object[0];
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object[] v47 = new Object[0];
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
        boolean v58 = false;
        Object v59 = null;
        Object[] v6 = new Object[0];
        Object v60 = null;
        Object v61 = null;
        Object v62 = null;
        Object[] v63 = new Object[0];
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
        Object[] v87 = new Object[0];
        Object v88 = null;
        Object v89 = null;
        Object v9 = null;
        Object v90 = null;
        Object[] v91 = new Object[0];
        Object v92 = null;
        Object v93 = null;
        Object v94 = null;
        Object v95 = null;
        Object[] v96 = new Object[0];
        Object v97 = null;
        Object v98 = null;
        Object v99 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        Object var20_11 = null;
        Object var21_14 = null;
        Object var22_15 = null;
        Object var23_12 = null;
        Object var23_13 = null;
        Object var24_17 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block263: {
            block262: {
                block259: {
                    block261: {
                        block260: {
                            block258: {
                                block255: {
                                    block257: {
                                        block256: {
                                            block254: {
                                                block253: {
                                                    block235: {
                                                        block248: {
                                                            block252: {
                                                                block250: {
                                                                    block239: {
                                                                        block247: {
                                                                            block246: {
                                                                                block245: {
                                                                                    block244: {
                                                                                        block243: {
                                                                                            block242: {
                                                                                                block241: {
                                                                                                    block238: {
                                                                                                        block237: {
                                                                                                            v0 = var2_2 = nl_.ab ^ 14021141875448L;
                                                                                                            var4_3 = v0 ^ 96185361446117L;
                                                                                                            var6_4 = v0 ^ 80843563554073L;
                                                                                                            var8_5 = v0 ^ 103284897964639L;
                                                                                                            var10_6 = v0 ^ 78162258469820L;
                                                                                                            var12_7 = v0 ^ 28446431351360L;
                                                                                                            var14_8 = v0 ^ 43615870234694L;
                                                                                                            var16_9 = v0 ^ 32453529550092L;
                                                                                                            var18_10 = v0 ^ 100418113596463L;
                                                                                                            var20_11 = ct_.b();
                                                                                                            v1 = new Object[1];
                                                                                                            v1[0] = var8_5;
                                                                                                            v2 = r1.a(v1);
                                                                                                            {
                                                                                                                if (true) { // pseudo catch (MatchException v3)
                                                                                                                    throw new RuntimeException(v3);
                                                                                                                }
                                                                                                            }
                                                                                                            if (!v2) break block235;
                                                                                                            v4 = this;
                                                                                                            break block237;
                                                                                                            if (true) { // pseudo catch (MatchException v5)
                                                                                                                throw new RuntimeException(v5);
                                                                                                            }
                                                                                                        }
                                                                                                        try {
                                                                                                            v6 = new Object[1];
                                                                                                            v6[0] = var10_6;
                                                                                                            if (v4.a(v6) != cH.GrimV3) break block235;
                                                                                                            v7 = this;
                                                                                                            break block238;
                                                                                                            if (true) { // pseudo catch (MatchException v8)
                                                                                                                throw new RuntimeException(v8);
                                                                                                            }
                                                                                                        }
                                                                                                        catch (MatchException v9) {
                                                                                                            throw new RuntimeException(v9);
                                                                                                        }
                                                                                                    }
                                                                                                    try {
                                                                                                        if (v7.Z) break block235;
                                                                                                    }
                                                                                                    catch (MatchException v10) {
                                                                                                        throw new RuntimeException(v10);
                                                                                                    }
                                                                                                    var23_12 = var1_1.c;
                                                                                                    try {
                                                                                                        if (!(var23_12 instanceof ServerboundUseItemPacket)) break block239;
                                                                                                    }
                                                                                                    catch (MatchException v11) {
                                                                                                        throw new RuntimeException(v11);
                                                                                                    }
                                                                                                    var21_14 = (ServerboundUseItemPacket)var23_12;
                                                                                                    v12 = var21_14;
                                                                                                    {
                                                                                                        if (true) { // pseudo catch (MatchException v13)
                                                                                                            throw new RuntimeException(v13);
                                                                                                        }
                                                                                                    }
                                                                                                    if (v12.getHand() != InteractionHand.MAIN_HAND) break block239;
                                                                                                    v14 = new Object[2];
                                                                                                    v14[1] = nl_.l.player.getMainHandItem();
                                                                                                    v14[0] = var16_9;
                                                                                                    v15 = this.d(v14);
                                                                                                    break block241;
                                                                                                    if (true) { // pseudo catch (MatchException v16)
                                                                                                        throw new RuntimeException(v16);
                                                                                                    }
                                                                                                }
                                                                                                if (!v15) break block239;
                                                                                                break block242;
                                                                                                if (true) { // pseudo catch (MatchException v17)
                                                                                                    throw new RuntimeException(v17);
                                                                                                }
                                                                                            }
                                                                                            this.e(new Object[0]);
                                                                                            cfr_temp_0 = nl_.l.player.xo - nl_.l.player.getX();
                                                                                            v18 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                                                            break block243;
                                                                                            if (true) { // pseudo catch (MatchException v19)
                                                                                                throw new RuntimeException(v19);
                                                                                            }
                                                                                        }
                                                                                        if (v18 != false) break block235;
                                                                                        break block244;
                                                                                        if (true) { // pseudo catch (MatchException v20)
                                                                                            throw new RuntimeException(v20);
                                                                                        }
                                                                                    }
                                                                                    cfr_temp_1 = nl_.l.player.yo - nl_.l.player.getY();
                                                                                    v21 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                                                                    break block245;
                                                                                    if (true) { // pseudo catch (MatchException v22)
                                                                                        throw new RuntimeException(v22);
                                                                                    }
                                                                                }
                                                                                if (v21 != false) break block235;
                                                                                break block246;
                                                                                if (true) { // pseudo catch (MatchException v23)
                                                                                    throw new RuntimeException(v23);
                                                                                }
                                                                            }
                                                                            cfr_temp_2 = nl_.l.player.zo - nl_.l.player.getZ();
                                                                            v24 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                                                            break block247;
                                                                            if (true) { // pseudo catch (MatchException v25)
                                                                                throw new RuntimeException(v25);
                                                                            }
                                                                        }
                                                                        try {
                                                                            if (v24 == false) {
                                                                                this.V = true;
                                                                                this.T = 1;
                                                                                this.U = 37;
                                                                                this.W = true;
                                                                                this.X = false;
                                                                            }
                                                                            break block235;
                                                                            if (true) { // pseudo catch (MatchException v26)
                                                                                throw new RuntimeException(v26);
                                                                            }
                                                                        }
                                                                        catch (MatchException v27) {
                                                                            throw new RuntimeException(v27);
                                                                        }
                                                                    }
                                                                    var23_12 = var1_1.c;
                                                                    try {
                                                                        if (!(var23_12 instanceof ServerboundMovePlayerPacket)) break block235;
                                                                    }
                                                                    catch (MatchException v28) {
                                                                        throw new RuntimeException(v28);
                                                                    }
                                                                    var22_15 = (ServerboundMovePlayerPacket)var23_12;
                                                                    var23_12 = var22_15;
                                                                    v29 = var22_15 instanceof ServerboundMovePlayerPacket.PosRot;
                                                                    {
                                                                        if (true) { // pseudo catch (MatchException v30)
                                                                            throw new RuntimeException(v30);
                                                                        }
                                                                    }
                                                                    if (v29) break block248;
                                                                    try {
                                                                        v31 = new Object[1];
                                                                        v31[0] = var6_4;
                                                                        v32 = this.a(v31);
                                                                        break block250;
                                                                        if (true) { // pseudo catch (MatchException v33)
                                                                            throw new RuntimeException(v33);
                                                                        }
                                                                    }
                                                                    catch (MatchException v34) {
                                                                        throw new RuntimeException(v34);
                                                                    }
                                                                }
                                                                if (!v32) break block248;
                                                                {
                                                                    if (true) { // pseudo catch (MatchException v35)
                                                                        throw new RuntimeException(v35);
                                                                    }
                                                                }
                                                                v36 = var22_15.hasPosition();
                                                                try {
                                                                    if (!v36) break block248;
                                                                    v37 = var22_15.isOnGround();
                                                                    break block252;
                                                                    if (true) { // pseudo catch (MatchException v38)
                                                                        throw new RuntimeException(v38);
                                                                    }
                                                                }
                                                                catch (MatchException v39) {
                                                                    throw new RuntimeException(v39);
                                                                }
                                                            }
                                                            if (v37) {
                                                                var23_12 = new ServerboundMovePlayerPacket.PosRot(var22_15.getX(nl_.l.player.getX()), var22_15.getY(nl_.l.player.getY()), var22_15.getZ(nl_.l.player.getZ()), var22_15.getYRot(nl_.l.player.getYRot()), var22_15.getXRot(nl_.l.player.getXRot()), var22_15.isOnGround(), nl_.l.player.horizontalCollision);
                                                                var1_1.a(new Object[0]);
                                                                v40 = new Object[2];
                                                                v40[1] = var23_12;
                                                                v40[0] = var18_10;
                                                                this.d(v40);
                                                                this.Z = true;
                                                                try {
                                                                    nl_.l.player.connection.send(var23_12);
                                                                    return;
                                                                }
                                                                finally {
                                                                    this.Z = false;
                                                                }
                                                            }
                                                        }
                                                        v41 = new Object[2];
                                                        v41[1] = var23_12;
                                                        v41[0] = var18_10;
                                                        this.d(v41);
                                                    }
                                                    try {
                                                        try {
                                                            if (var1_1.c instanceof ServerboundUseItemPacket) {
                                                            }
                                                            // pseudo: GOTO lbl402
                                                        }
                                                        catch (MatchException v42) {
                                                            throw new RuntimeException(v42);
                                                        }
                                                        v43 = new Object[1];
                                                        v43[0] = var8_5;
                                                        v44 = r1.a(v43);
                                                        // pseudo: GOTO lbl288
                                                    }
                                                    catch (MatchException v45) {
                                                        throw new RuntimeException(v45);
lbl288:
                                                        // 1 sources

                                                        try {
                                                            if (!v44) { /* pseudo: GOTO lbl402 */ }
                                                            // pseudo: GOTO lbl296
                                                        }
                                                        catch (MatchException v46) {
                                                            throw new RuntimeException(v46);
lbl296:
                                                            // 1 sources

                                                            try {
                                                                v47 = new Object[1];
                                                                v47[0] = var10_6;
                                                                if (this.a(v47) != cH.NCP) { /* pseudo: GOTO lbl402 */ }
                                                                // pseudo: GOTO lbl309
                                                            }
                                                            catch (MatchException v48) {
                                                                throw new RuntimeException(v48);
lbl309:
                                                                // 1 sources

                                                                try {
                                                                    v49 = nl_.l.player;
                                                                    // pseudo: GOTO lbl317
                                                                }
                                                                catch (MatchException v50) {
                                                                    throw new RuntimeException(v50);
lbl317:
                                                                    // 1 sources

                                                                    try {
                                                                        if (v49.getUsedItemHand() == InteractionHand.OFF_HAND) { /* pseudo: GOTO lbl341 */ }
                                                                        // pseudo: GOTO lbl325
                                                                    }
                                                                    catch (MatchException v51) {
                                                                        throw new RuntimeException(v51);
lbl325:
                                                                        // 1 sources

                                                                        try {
                                                                            v52 = this.z.a();
                                                                            // pseudo: GOTO lbl333
                                                                        }
                                                                        catch (MatchException v53) {
                                                                            throw new RuntimeException(v53);
lbl333:
                                                                            // 1 sources

                                                                            try {
                                                                                if (v52) { /* pseudo: GOTO lbl402 */ }
                                                                                // pseudo: GOTO lbl341
                                                                            }
                                                                            catch (MatchException v54) {
                                                                                try {
                                                                                    throw new RuntimeException(v54);
lbl341:
                                                                                    // 2 sources

                                                                                    v55 = nl_.l.player;
                                                                                }
                                                                                catch (MatchException v56) {
                                                                                    throw new RuntimeException(v56);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    var23_13 = v55.getInventory().getSelectedSlot();
                                                    try {
                                                        if (((ClientPlayerInteractionManagerAccessor)nl_.l.gameMode).getCarriedIndex() != var23_13) break block253;
                                                        // pseudo: GOTO lbl356
                                                    }
                                                    catch (MatchException v57) {
                                                        try {
                                                            throw new RuntimeException(v57);
lbl356:
                                                            // 1 sources

                                                            v58 = true;
                                                            break block254;
                                                        }
                                                        catch (MatchException v59) {
                                                            throw new RuntimeException(v59);
                                                        }
                                                    }
                                                }
                                                v58 = false;
                                            }
                                            var24_17 = v58;
                                            try {
                                                if (!var24_17) break block255;
                                                if (((ServerboundUseItemPacket)var1_1.c).getHand() != InteractionHand.MAIN_HAND) break block256;
                                                // pseudo: GOTO lbl377
                                            }
                                            catch (MatchException v60) {
                                                try {
                                                    throw new RuntimeException(v60);
lbl377:
                                                    // 1 sources

                                                    v61 = nl_.l.player.getMainHandItem().getItem();
                                                    break block257;
                                                }
                                                catch (MatchException v62) {
                                                    throw new RuntimeException(v62);
                                                }
                                            }
                                        }
                                        v61 = nl_.l.player.getOffhandItem().getItem();
                                    }
                                    try {
                                        v63 = new Object[2];
                                        v63[1] = v61;
                                        v63[0] = var4_3;
                                        if (tP.a(v63)) {
                                            nl_.l.player.connection.send(new ServerboundSetCarriedItemPacket(var23_13));
                                        }
                                    }
                                    catch (MatchException v64) {
                                        throw new RuntimeException(v64);
                                    }
                                }
                                try {
                                    return;
lbl402:
                                    // 4 sources

                                    v65 = var1_1.c;
                                    // pseudo: GOTO lbl409
                                }
                                catch (MatchException v66) {
                                    try {
                                        throw new RuntimeException(v66);
lbl409:
                                        // 1 sources

                                        v67 = v65 instanceof ServerboundContainerClickPacket;
                                    }
                                    catch (MatchException v68) {
                                        throw new RuntimeException(v68);
                                    }
                                }
                                try {
                                    if (!v67) { /* pseudo: GOTO lbl504 */ }
                                    v69 = nl_.l.gui.screen() instanceof AbstractContainerScreen;
                                    // pseudo: GOTO lbl424
                                }
                                catch (MatchException v70) {
                                    throw new RuntimeException(v70);
lbl424:
                                    // 1 sources

                                    try {
                                        if (!v69) { /* pseudo: GOTO lbl504 */ }
                                        // pseudo: GOTO lbl432
                                    }
                                    catch (MatchException v71) {
                                        throw new RuntimeException(v71);
lbl432:
                                        // 1 sources

                                        try {
                                            v72 = this;
                                            // pseudo: GOTO lbl440
                                        }
                                        catch (MatchException v73) {
                                            try {
                                                throw new RuntimeException(v73);
lbl440:
                                                // 1 sources

                                                v74 = v72.aa;
                                            }
                                            catch (MatchException v75) {
                                                throw new RuntimeException(v75);
                                            }
                                        }
                                    }
                                }
                                if (v74) { /* pseudo: GOTO lbl504 */ }
                                try {
                                    try {
                                        if (this.H.a() == cG.NCPStrict) {
                                        }
                                        // pseudo: GOTO lbl504
                                    }
                                    catch (MatchException v76) {
                                        throw new RuntimeException(v76);
                                    }
                                    v77 = this;
                                }
                                catch (MatchException v78) {
                                    throw new RuntimeException(v78);
                                }
                                try {
                                    try {
                                        if (!v77.I.a().booleanValue()) break block258;
                                    }
                                    catch (MatchException v79) {
                                        throw new RuntimeException(v79);
                                    }
                                    v80 = ((ServerboundContainerClickPacket)var1_1.c).containerInput();
                                    v81 = ContainerInput.PICKUP;
                                    // pseudo: GOTO lbl478
                                }
                                catch (MatchException v82) {
                                    throw new RuntimeException(v82);
lbl478:
                                    // 1 sources

                                    try {
                                        if (v80 == v81) break block258;
                                        // pseudo: GOTO lbl486
                                    }
                                    catch (MatchException v83) {
                                        try {
                                            throw new RuntimeException(v83);
lbl486:
                                            // 1 sources

                                            v84 = ((ServerboundContainerClickPacket)var1_1.c).containerInput();
                                            v85 = ContainerInput.PICKUP_ALL;
                                        }
                                        catch (MatchException v86) {
                                            throw new RuntimeException(v86);
                                        }
                                    }
                                }
                                if (v84 != v85) {
                                    return;
                                }
                            }
                            try {
                                v87 = new Object[1];
                                v87[0] = var12_7;
                                this.c(v87);
                                return;
lbl504:
                                // 4 sources

                                v88 = var1_1.c;
                            }
                            catch (MatchException v89) {
                                throw new RuntimeException(v89);
                            }
                            var23_12 = v88;
                            try {
                                if (!(var23_12 instanceof ServerboundMovePlayerPacket)) break block259;
                            }
                            catch (MatchException v90) {
                                throw new RuntimeException(v90);
                            }
                            var21_14 = (ServerboundMovePlayerPacket)var23_12;
                            try {
                                try {
                                    v91 = new Object[1];
                                    v91[0] = var10_6;
                                    if (this.a(v91) != cH.Blink) break block259;
                                }
                                catch (MatchException v92) {
                                    throw new RuntimeException(v92);
                                }
                                v93 = no_.x.m(new Object[0]);
                                // pseudo: GOTO lbl539
                            }
                            catch (MatchException v94) {
                                throw new RuntimeException(v94);
lbl539:
                                // 1 sources

                                try {
                                    if (v93) break block259;
                                    // pseudo: GOTO lbl547
                                }
                                catch (MatchException v95) {
                                    throw new RuntimeException(v95);
lbl547:
                                    // 1 sources

                                    try {
                                        v96 = new Object[1];
                                        v96[0] = var14_8;
                                        v97 = this.e(v96);
                                        // pseudo: GOTO lbl560
                                    }
                                    catch (MatchException v98) {
                                        throw new RuntimeException(v98);
lbl560:
                                        // 1 sources

                                        try {
                                            if (v97) break block259;
                                            // pseudo: GOTO lbl568
                                        }
                                        catch (MatchException v99) {
                                            throw new RuntimeException(v99);
lbl568:
                                            // 1 sources

                                            try {
                                                v100 = var21_14 instanceof ServerboundMovePlayerPacket.StatusOnly;
                                                // pseudo: GOTO lbl576
                                            }
                                            catch (MatchException v101) {
                                                throw new RuntimeException(v101);
lbl576:
                                                // 1 sources

                                                try {
                                                    if (v100 != false) return;
                                                    // pseudo: GOTO lbl584
                                                }
                                                catch (MatchException v102) {
                                                    try {
                                                        throw new RuntimeException(v102);
lbl584:
                                                        // 1 sources

                                                        v103 = var21_14 instanceof ServerboundMovePlayerPacket.Rot;
                                                    }
                                                    catch (MatchException v104) {
                                                        throw new RuntimeException(v104);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            try {
                                if (v103) {
                                    return;
                                }
                            }
                            catch (MatchException v105) {
                                throw new RuntimeException(v105);
                            }
                            try {
                                try {
                                    if (!this.A.a().booleanValue()) break block260;
                                }
                                catch (MatchException v106) {
                                    throw new RuntimeException(v106);
                                }
                                v107 = ((ServerboundMovePlayerPacket)var1_1.c).isOnGround();
                                // pseudo: GOTO lbl613
                            }
                            catch (MatchException v108) {
                                throw new RuntimeException(v108);
lbl613:
                                // 1 sources

                                try {
                                    if (!v107) { /* pseudo: GOTO lbl628 */ }
                                    // pseudo: GOTO lbl621
                                }
                                catch (MatchException v109) {
                                    try {
                                        throw new RuntimeException(v109);
lbl621:
                                        // 1 sources

                                        this.S = true;
                                        break block260;
                                    }
                                    catch (MatchException v110) {
                                        try {
                                            throw new RuntimeException(v110);
lbl628:
                                            // 1 sources

                                            v111 = this.Q.isEmpty();
                                        }
                                        catch (MatchException v112) {
                                            throw new RuntimeException(v112);
                                        }
                                    }
                                }
                            }
                            try {
                                try {
                                    if (!v111) break block260;
                                }
                                catch (MatchException v113) {
                                    throw new RuntimeException(v113);
                                }
                                this.S = false;
                                return;
                            }
                            catch (MatchException v114) {
                                throw new RuntimeException(v114);
                            }
                        }
                        try {
                            try {
                                if (nl_.l.player.isUsingItem()) {
                                }
                                // pseudo: GOTO lbl688
                            }
                            catch (MatchException v115) {
                                throw new RuntimeException(v115);
                            }
                            if (nl_.l.player.getUsedItemHand() == InteractionHand.OFF_HAND) { /* pseudo: GOTO lbl681 */ }
                            // pseudo: GOTO lbl665
                        }
                        catch (MatchException v116) {
                            throw new RuntimeException(v116);
lbl665:
                            // 1 sources

                            try {
                                v117 = this.z.a();
                                // pseudo: GOTO lbl673
                            }
                            catch (MatchException v118) {
                                throw new RuntimeException(v118);
lbl673:
                                // 1 sources

                                try {
                                    if (v117) { /* pseudo: GOTO lbl688 */ }
                                    // pseudo: GOTO lbl681
                                }
                                catch (MatchException v119) {
                                    try {
                                        throw new RuntimeException(v119);
lbl681:
                                        // 2 sources

                                        this.R = true;
                                        break block261;
                                    }
                                    catch (MatchException v120) {
                                        try {
                                            throw new RuntimeException(v120);
lbl688:
                                            // 2 sources

                                            v121 = this;
                                            // pseudo: GOTO lbl695
                                        }
                                        catch (MatchException v122) {
                                            try {
                                                throw new RuntimeException(v122);
lbl695:
                                                // 1 sources

                                                v123 = v121.R;
                                            }
                                            catch (MatchException v124) {
                                                throw new RuntimeException(v124);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (v123 == false) return;
                        try {
                            this.R = false;
                        }
                        catch (MatchException v125) {
                            throw new RuntimeException(v125);
                        }
                    }
                    var1_1.a(new Object[0]);
                    this.Q.add(var21_14);
                    return;
                }
                var23_12 = var1_1.c;
                try {
                    v126 = var23_12 instanceof ServerboundPlayerCommandPacket;
                }
                catch (MatchException v127) {
                    throw new RuntimeException(v127);
                }
                if (v126 == false) return;
                var22_15 = (ServerboundPlayerCommandPacket)var23_12;
                try {
                    v128 = new Object[1];
                    v128[0] = var10_6;
                    if (this.a(v128) != cH.Blink) return;
                    v129 = no_.x.m(new Object[0]);
                    // pseudo: GOTO lbl741
                }
                catch (MatchException v130) {
                    throw new RuntimeException(v130);
lbl741:
                    // 1 sources

                    try {
                        if (v129 != false) return;
                        // pseudo: GOTO lbl749
                    }
                    catch (MatchException v131) {
                        try {
                            throw new RuntimeException(v131);
lbl749:
                            // 1 sources

                            v132 = new Object[1];
                            v132[0] = var14_8;
                            v133 = this.e(v132);
                        }
                        catch (MatchException v134) {
                            throw new RuntimeException(v134);
                        }
                    }
                }
                try {
                    try {
                        if (v133 != false) return;
                    }
                    catch (MatchException v135) {
                        throw new RuntimeException(v135);
                    }
                    v136 = this.A.a();
                }
                catch (MatchException v137) {
                    throw new RuntimeException(v137);
                }
                try {
                    try {
                        if (!v136) break block262;
                    }
                    catch (MatchException v138) {
                        throw new RuntimeException(v138);
                    }
                    v139 = this.Q.isEmpty();
                    // pseudo: GOTO lbl789
                }
                catch (MatchException v140) {
                    throw new RuntimeException(v140);
lbl789:
                    // 1 sources

                    try {
                        if (!v139) break block262;
                        // pseudo: GOTO lbl797
                    }
                    catch (MatchException v141) {
                        throw new RuntimeException(v141);
lbl797:
                        // 1 sources

                        try {
                            v142 = this.S;
                            // pseudo: GOTO lbl805
                        }
                        catch (MatchException v143) {
                            try {
                                throw new RuntimeException(v143);
lbl805:
                                // 1 sources

                                if (!v142) {
                                    return;
                                }
                            }
                            catch (MatchException v144) {
                                throw new RuntimeException(v144);
                            }
                        }
                    }
                }
            }
            try {
                try {
                    if (nl_.l.player.isUsingItem()) {
                    }
                    // pseudo: GOTO lbl852
                }
                catch (MatchException v145) {
                    throw new RuntimeException(v145);
                }
                if (nl_.l.player.getUsedItemHand() == InteractionHand.OFF_HAND) { /* pseudo: GOTO lbl845 */ }
                // pseudo: GOTO lbl829
            }
            catch (MatchException v146) {
                throw new RuntimeException(v146);
lbl829:
                // 1 sources

                try {
                    v147 = this.z.a();
                    // pseudo: GOTO lbl837
                }
                catch (MatchException v148) {
                    throw new RuntimeException(v148);
lbl837:
                    // 1 sources

                    try {
                        if (v147) { /* pseudo: GOTO lbl852 */ }
                        // pseudo: GOTO lbl845
                    }
                    catch (MatchException v149) {
                        try {
                            throw new RuntimeException(v149);
lbl845:
                            // 2 sources

                            this.R = true;
                            break block263;
                        }
                        catch (MatchException v150) {
                            try {
                                throw new RuntimeException(v150);
lbl852:
                                // 2 sources

                                v151 = this.R;
                            }
                            catch (MatchException v152) {
                                throw new RuntimeException(v152);
                            }
                        }
                    }
                }
            }
            try {
                if (!v151) {
                    return;
                }
            }
            catch (MatchException v153) {
                throw new RuntimeException(v153);
            }
        }
        var1_1.a(new Object[0]);
        this.Q.add(var22_15);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = ab ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-2389558246686871258L, (long)l);
        int n = ((ClientPlayerEntityAccessor)((Object)nl_.l.player)).getLastSprinting();
        if (callSite != null) {
            block15: {
                try {
                    if (n == 0) break block15;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                nl_.l.player.connection.send(new ServerboundPlayerCommandPacket(nl_.l.player, ServerboundPlayerCommandPacket.Action.STOP_SPRINTING));
                ((ClientPlayerEntityAccessor)((Object)nl_.l.player)).setLastSprinting(false);
            }
            n = nl_.l.player.isUsingItem();
        }
        if (l >= 0L && callSite != null) {
            double d;
            block16: {
                try {
                    if (n == 0) break block16;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                nl_.l.player.connection.send(new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.RELEASE_USE_ITEM, BlockPos.ZERO, Direction.DOWN));
                nl_.l.player.releaseUsingItem();
            }
            n = (d = nl_.l.player.getDeltaMovement().length() - 0.0) == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        if (n > 0) {
            nl_.l.player.connection.send(new ServerboundMovePlayerPacket.Pos(nl_.l.player.getX(), nl_.l.player.getY(), nl_.l.player.getZ(), nl_.l.player.onGround(), nl_.l.player.horizontalCollision));
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gb_ gb_2) {
        cH cH2;
        cH cH3;
        long l;
        block73: {
            block72: {
                block71: {
                    long l10;
                    block70: {
                        Object[] objectArray;
                        block69: {
                            long l11;
                            long l12 = l11 = ab ^ 0x2F7DFEE3A251L;
                            l = l12 ^ 0x64ABE26B4B15L;
                            l10 = l12 ^ 0x4166FBE58EFL;
                            String string = ct_.b();
                            try {
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l;
                                if (this.a(objectArray2) == cH.Off) return;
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
                                            try {
                                                throw new RuntimeException(matchException4);
                                            }
                                            catch (MatchException matchException5) {
                                                throw new RuntimeException(matchException5);
                                            }
                                        }
                                    }
                                }
                            }
                            {
                                if (nl_.l.player.getUsedItemHand() == InteractionHand.OFF_HAND) break block69;
                                if (this.z.a() != false) return;
                            }
                        }
                        try {
                            if (!this.A.a().booleanValue()) break block70;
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
                        {
                            objectArray = new Object[1];
                            objectArray[0] = l;
                        }
                        if (this.a(objectArray) == cH.Blink && !this.S) {
                            return;
                        }
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l;
                    try {
                        try {
                            if (this.a(objectArray) != cH.Blink) break block71;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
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
                        if (no_.x.m(new Object[0])) return;
                    }
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l10;
                    if (this.e(objectArray3)) {
                        return;
                    }
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                try {
                    try {
                        if (this.a(objectArray) != cH.GrimV2Old) break block72;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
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
                {
                    if (nl_.l.player.getUseItem().getItem() != Items.BOW) break block72;
                    return;
                }
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            try {
                try {
                    if (this.a(objectArray) != cH.GrimV3Old) break block73;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException14) {
                    try {
                        throw new RuntimeException(matchException14);
                    }
                    catch (MatchException matchException15) {
                        throw new RuntimeException(matchException15);
                    }
                }
            }
            {
                if (nl_.l.player.tickCount % 2 == 0) break block73;
            }
            try {
                if (nl_.l.player.getTicksUsingItem() > 1) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            cH3 = this.a(objectArray);
            cH2 = cH.GrimV3;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        if (cH3 == cH2) {
            try {
                if (!this.V) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        gb_2.b(new Object[]{true});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void b(PrePlayerTickEvent var1_1) {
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
        Object[] v20 = new Object[0];
        Object v3 = null;
        Object v4 = null;
        Object[] v5 = new Object[0];
        Object[] v6 = new Object[0];
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        Object var14_8 = null;
        Object var15_9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block33: {
            block32: {
                block31: {
                    block30: {
                        v0 = var2_2 = nl_.ab ^ 64923961693356L;
                        var4_3 = v0 ^ 116699213184011L;
                        var6_4 = v0 ^ 124083033636328L;
                        var8_5 = v0 ^ 119179050040704L;
                        var10_6 = v0 ^ 63186666296214L;
                        var12_7 = v0 ^ 1635519681565L;
                        var14_8 = ct_.b();
                        try {
                            v1 = new Object[1];
                            v1[0] = var4_3;
                            v2 = r1.a(v1);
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
                            if (v2) break block30;
                        }
                        v5 = new Object[1];
                        v5[0] = var12_7;
                        this.f(v5);
                        return;
                    }
                    v6 = new Object[1];
                    v6[0] = var10_6;
                    var15_9 = this.b(v6);
                    try {
                        v7 = this;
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
                        v10 = new Object[1];
                        v10[0] = var6_4;
                        if (v7.a(v10) == cH.GrimV3) break block31;
                    }
                    this.e(new Object[0]);
                    this.Y = var15_9;
                    return;
                }
                try {
                    v11 = this.Y;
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
                    if (!v11) break block32;
                    // pseudo: if (var15_9) goto lbl64
                }
                // 1 sources

                {
                    this.e(new Object[0]);
                }
            }
            this.Y = var15_9;
            try {
                try {
                    if (var15_9) break block33;
                }
                catch (MatchException v16) {
                    throw new RuntimeException(v16);
                }
            }
            catch (MatchException v17) {
                try {
                    throw new RuntimeException(v17);
                }
                catch (MatchException v18) {
                    throw new RuntimeException(v18);
                }
            }
            {
                v19 = this;
            }
            v20 = new Object[1];
            v20[0] = var8_5;
            if (!v19.c(v20)) {
                this.e(new Object[0]);
            }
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object[] v18 = new Object[0];
        Object[] v2 = new Object[0];
        Object[] v3 = new Object[0];
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var11_7 = null;
        Object var12_8 = null;
        Object var2_3 = null;
        long var3_2 = 0L;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block83: {
            block84: {
                block97: {
                    block96: {
                        block95: {
                            block93: {
                                block94: {
                                    block92: {
                                        block90: {
                                            block91: {
                                                block85: {
                                                    block86: {
                                                        block87: {
                                                            block89: {
                                                                block88: {
                                                                    var3_2 = (Long)var1_1[0];
                                                                    var2_3 = (ServerboundMovePlayerPacket)var1_1[1];
                                                                    v0 = var3_2 = nl_.ab ^ var3_2;
                                                                    var5_4 = v0 ^ 34844467387785L;
                                                                    var7_5 = v0 ^ 18831659248428L;
                                                                    var9_6 = v0 ^ 97362776474962L;
                                                                    var11_7 = StringDecryptor.a("r", (long)2358153255140020041L, (long)var3_2);
                                                                    v1 = this;
                                                                    if (var11_7 != null) {
                                                                        v2 = new Object[1];
                                                                        v2[0] = var7_5;
                                                                        if (StringDecryptor.a("\u00fd", (Object)v1, (Object)v2, (long)2419225492522079526L, (long)var3_2) != cH.GrimV3) {
                                                                            return;
                                                                        }
                                                                        v1 = this;
                                                                    }
                                                                    v3 = new Object[1];
                                                                    v3[0] = var5_4;
                                                                    v4 /* !! */  = StringDecryptor.a("\u00fd", (Object)v1, (Object)v3, (long)2418278825044210085L, (long)var3_2);
                                                                    v5 = var11_7;
                                                                    if (var3_2 >= 0L) {
                                                                        if (v5 != null) {
                                                                            if (v4 /* !! */  == false) {
                                                                                return;
                                                                            }
                                                                            v4 /* !! */  = StringDecryptor.a("\u00fd", (Object)var2_3, (long)2523719964347001464L, (long)var3_2);
                                                                        }
                                                                        v5 = var11_7;
                                                                    }
                                                                    if (var3_2 > 0L) {
                                                                        if (v5 != null) {
                                                                            if (v4 /* !! */  == false) {
                                                                                return;
                                                                            }
                                                                            v4 /* !! */  = (CallSite)this.W;
                                                                        }
                                                                        v5 = var11_7;
                                                                    }
                                                                    if (var3_2 > 0L) {
                                                                        if (v5 != null) {
                                                                            if (v4 /* !! */  != false) {
                                                                                this.W = false;
                                                                                return;
                                                                            }
                                                                            v4 /* !! */  = (CallSite)this.T;
                                                                        }
                                                                        v5 = var11_7;
                                                                    }
                                                                    if (var3_2 < 0L) break block85;
                                                                    if (v5 == null) break block86;
                                                                    if (v4 /* !! */  <= 0) break block87;
                                                                    v6 = StringDecryptor.a("\u00fd", (Object)var2_3, (long)2330115001703342134L, (long)var3_2);
                                                                    if (var3_2 <= 0L || var11_7 == null) break block88;
                                                                    if (v6 == false) break block89;
                                                                    v6 = StringDecryptor.a("\u00fd", (Object)var2_3, (long)2505801243550949110L, (long)var3_2);
                                                                }
                                                                if (v6 != false) {
                                                                    --this.T;
                                                                }
                                                            }
                                                            return;
                                                        }
                                                        v4 /* !! */  = StringDecryptor.a("\u00fd", (Object)var2_3, (long)2505801243550949110L, (long)var3_2);
                                                    }
                                                    v5 = var11_7;
                                                }
                                                if (var3_2 >= 0L) {
                                                    if (v5 != null) {
                                                        if (v4 /* !! */  == false) {
                                                            return;
                                                        }
                                                        v4 /* !! */  = StringDecryptor.a("\u00fd", (Object)var2_3, (long)2330115001703342134L, (long)var3_2);
                                                    }
                                                    v5 = var11_7;
                                                }
                                                if (v5 != null) {
                                                    if (v4 /* !! */  == false) {
                                                        v4 /* !! */  = (CallSite)this.X;
                                                        if (var11_7 != null) {
                                                            if (v4 /* !! */  == false) {
                                                                return;
                                                            } else {
                                                                // pseudo: GOTO lbl_1000
                                                            }
                                                        }
                                                    } else lbl_1000:
                                                    // 3 sources

                                                    {
                                                        v4 /* !! */  = (CallSite)this.U;
                                                    }
                                                }
                                                if (v4 /* !! */  <= 0) {
                                                    return;
                                                }
                                                v7 = nl_.l.player;
                                                v8 = var11_7;
                                                if (var3_2 < 0L) break block90;
                                                if (v8 == null) break block91;
                                                if (v7 == null) break block92;
                                                v7 = nl_.l.player;
                                            }
                                            v8 = var11_7;
                                        }
                                        if (v8 == null) break block93;
                                        if (v7.connection != null) break block94;
                                    }
                                    return;
                                }
                                v7 = nl_.l.player;
                            }
                            v9 = var12_8 = v7.getInventory().getSelectedSlot();
                            if (var3_2 <= 0L || var11_7 == null) break block95;
                            if (v9 < 0) break block96;
                            v9 = var12_8;
                        }
                        if (v9 <= 0) break block97;
                    }
                    return;
                }
                this.Z = true;
                try {
                    nl_.l.player.connection.send(new ServerboundSetCarriedItemPacket(var12_8));
                }
                finally {
                    this.Z = false;
                }
                v10 /* !! */  = StringDecryptor.a("\u00fd", (Object)var2_3, (long)2330115001703342134L, (long)var3_2);
                v11 = var11_7;
                if (var3_2 >= 0L) {
                    if (v11 != null) {
                        block82: {
                            try {
                                if (v10 /* !! */  == false) break block82;
                            }
                            catch (MatchException v12) {
                                throw v12;
                            }
                            catch (MatchException v13) {
                                throw v13;
                            }
                            this.X = true;
                        }
                        --this.U;
                        v10 /* !! */  = (CallSite)this.U;
                    }
                    v11 = var11_7;
                }
                if (v11 != null) {
                    try {
                        if (v10 /* !! */  > 0) break block83;
                    }
                    catch (MatchException v14) {
                        throw v14;
                    }
                    catch (MatchException v15) {
                        throw v15;
                    }
                    v16 = this;
                    if (var11_7 == null) break block84;
                    v18 = new Object[1];
                    v18[0] = var9_6;
                    v10 /* !! */  = StringDecryptor.a("\u00fd", (Object)v16, (Object)v18, (long)2342852354833808134L, (long)var3_2);
                }
                if (v10 /* !! */  != false) break block83;
                v16 = this;
            }
            v16.V = false;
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

    private void e(Object[] objectArray) {
        this.T = 0;
        this.U = 0;
        this.V = false;
        this.W = false;
        this.X = false;
    }

    private void f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = ab ^ l;
        StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)5187086016832639290L, (long)l);
        this.Y = false;
        this.Z = false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = ab ^ l;
        long l11 = l10 ^ 0x6F08932A8B26L;
        long l12 = l10 ^ 0x5067E5EBEDDFL;
        int n = (int)(l12 >>> 32);
        int n10 = (int)(l12 << 32 >>> 48);
        int n11 = (int)(l12 << 48 >>> 48);
        CallSite callSite = StringDecryptor.a("r", (long)4706458652125048480L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        if (!r1.a(objectArray2)) {
            return;
        }
        try {
            if (this.H.a() == cG.Off) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = (int)((short)n11);
        objectArray3[2] = nl_.l.gui.screen();
        objectArray3[1] = n10;
        objectArray3[0] = n;
        try {
            if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)4889794070633851654L, (long)l) == false) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (StringDecryptor.a("\u00fd", (Object)nJ.x, (Object)new Object[0], (long)4729296795241834556L, (long)l) != false) {
            return;
        }
        KeyMapping[] keyMappingArray = new KeyMapping[]{nl_.l.options.keyUp, nl_.l.options.keyDown, nl_.l.options.keyLeft, nl_.l.options.keyRight, nl_.l.options.keyJump, nl_.l.options.keySprint};
        int n12 = keyMappingArray.length;
        int n13 = 0;
        while (true) {
            if (n13 >= n12) {
                if (this.J.a() == false) return;
                nl_.l.options.keyShift.setDown(InputConstants.isKeyDown(nl_.l.getWindow(), InputConstants.getKey(nl_.l.options.keyShift.saveString()).getValue()));
                return;
            }
            KeyMapping keyMapping = keyMappingArray[n13];
            keyMapping.setDown(InputConstants.isKeyDown(nl_.l.getWindow(), InputConstants.getKey(keyMapping.saveString()).getValue()));
            ++n13;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gP gP2) {
        long l;
        block43: {
            nl_ nl_2;
            nl_ nl_3;
            long l10;
            long l11 = l10 = ab ^ 0x47E6C36EF383L;
            l = l11 ^ 0x74A350CAB4BDL;
            long l12 = l11 ^ 0x16C9ADE7DB24L;
            long l13 = l11 ^ 0x29A6DB26BDDDL;
            int n = (int)(l13 >>> 32);
            int n10 = (int)(l13 << 32 >>> 48);
            int n11 = (int)(l13 << 48 >>> 48);
            long l14 = l11 ^ 0x3A5A4759A9DEL;
            String string = ct_.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                if (!r1.a(objectArray)) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            float f = (float)(System.currentTimeMillis() - this.P) / 5.0f;
            try {
                this.P = System.currentTimeMillis();
                nl_3 = this;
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
                                            throw new RuntimeException(matchException8);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            {
                if (nl_3.H.a() == cG.Off) break block43;
                nl_2 = this;
            }
            if (nl_2.K.a().booleanValue()) {
                nl_ nl_4 = this;
                Object[] objectArray = new Object[4];
                objectArray[3] = (int)((short)n11);
                objectArray[2] = nl_.l.gui.screen();
                objectArray[1] = n10;
                objectArray[0] = n;
                if (nl_4.f(objectArray)) {
                    if (!nJ.x.m(new Object[0])) {
                        boolean bl;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l14;
                        try {
                            try {
                                if (nz_.g(objectArray2)) break block43;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            bl = nI.x.m(new Object[0]);
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        if (!bl) {
                            boolean bl2;
                            float f5;
                            float f10;
                            block46: {
                                block45: {
                                    block44: {
                                        f10 = 0.0f;
                                        f5 = 0.0f;
                                        try {
                                            if (!InputConstants.isKeyDown(nl_.l.getWindow(), 263)) break block44;
                                        }
                                        catch (MatchException matchException) {
                                            throw new RuntimeException(matchException);
                                        }
                                        f10 -= f;
                                    }
                                    try {
                                        if (!InputConstants.isKeyDown(nl_.l.getWindow(), 262)) break block45;
                                    }
                                    catch (MatchException matchException) {
                                        throw new RuntimeException(matchException);
                                    }
                                    f10 += f;
                                }
                                try {
                                    if (!InputConstants.isKeyDown(nl_.l.getWindow(), 265)) break block46;
                                }
                                catch (MatchException matchException) {
                                    throw new RuntimeException(matchException);
                                }
                                f5 -= f;
                            }
                            try {
                                bl2 = InputConstants.isKeyDown(nl_.l.getWindow(), 264);
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            if (bl2) {
                                f5 += f;
                            }
                            nl_.l.player.setYRot(nl_.l.player.getYRot() + f10);
                            nl_.l.player.setXRot(Mth.clamp(nl_.l.player.getXRot() + f5, -90.0f, 90.0f));
                        }
                    }
                }
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        this.g(objectArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        ab = 14716403967167L;
        db = new HashMap(13);
        x = new nl_();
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

