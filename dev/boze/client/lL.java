/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.ChatUtility;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.aM;
import dev.boze.client.aO;
import dev.boze.client.aT;
import dev.boze.client.aV;
import dev.boze.client.aW;
import dev.boze.client.aY;
import dev.boze.client.a__;
import dev.boze.client.d8;
import dev.boze.client.dJ;
import dev.boze.client.dP;
import dev.boze.client.f0;
import dev.boze.client.f1;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.gH;
import dev.boze.client.gT;
import dev.boze.client.gq_;
import dev.boze.client.j_;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.oC;
import dev.boze.client.oD;
import dev.boze.client.oE;
import dev.boze.client.oF;
import dev.boze.client.oG;
import dev.boze.client.oH;
import dev.boze.client.oI;
import dev.boze.client.oJ;
import dev.boze.client.oK;
import dev.boze.client.oL;
import dev.boze.client.r1;
import dev.boze.client.rI;
import dev.boze.client.rP;
import dev.boze.client.rq_;
import dev.boze.client.t6;
import dev.boze.client.tB;
import dev.boze.client.tl_;
import dev.boze.client.tx_;
import dev.boze.client.u9;
import dev.boze.client.uf_;
import dev.boze.client.vn_;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiPredicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundRespawnPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lL
extends Module
implements j_ {
    public static lL x;
    public static boolean y;
    public static BiPredicate z;
    public final oK A;
    public final oE B;
    public final oF C;
    public final oH D;
    private final rP E;
    public final ModeOption F;
    public final BooleanOption G;
    private final BooleanOption H;
    private final rI I;
    private final BooleanOption J;
    private final BooleanOption K;
    public final ModeOption L;
    public final IntOption M;
    private final BooleanOption N;
    public final IntOption O;
    public final oJ P;
    private final oC Q;
    private final oD R;
    public final rq_ S;
    public final ModeOption T;
    public BlockPos U;
    public boolean V;
    public int W;
    private boolean X;
    private final Timer Y;
    private long Z;
    private boolean aa;
    private boolean ab;
    public boolean ac;
    private oG ad;
    private static final long bb;
    private static final Map fb;
    private static final long mb;

    public static boolean c(Object[] objectArray) {
        boolean bl;
        block6: {
            block5: {
                BiPredicate biPredicate;
                CallSite callSite;
                BlockState blockState;
                BlockPos blockPos;
                block4: {
                    blockPos = (BlockPos)objectArray[0];
                    long l = (Long)objectArray[1];
                    blockState = (BlockState)objectArray[2];
                    l = bb ^ l;
                    callSite = StringDecryptor.a("r", (long)6029134179799435469L, (long)l);
                    biPredicate = z;
                    if (callSite == null) break block4;
                    if (biPredicate == null) break block5;
                    biPredicate = z;
                }
                bl = biPredicate.test(blockPos, blockState);
                if (callSite == null) break block6;
                if (!bl) break block5;
                bl = true;
                break block6;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void a(Object[] objectArray) {
        LocalPlayer localPlayer;
        long l;
        String string;
        block6: {
            long l10 = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = (l10 = bb ^ l10) ^ 0x47B21A5C2BCCL;
            CallSite callSite = StringDecryptor.a("r", (long)-3736350999986497725L, (long)l10);
            if (!y) return;
            try {
                localPlayer = lL.l.player;
                if (callSite == null) break block6;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (localPlayer == null) {
                return;
            }
            localPlayer = lL.l.player;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l;
        objectArray2[1] = new Object[0];
        objectArray2[0] = "[AutoMine @" + localPlayer.tickCount + "] " + string;
        ChatUtility.c(objectArray2);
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
    @Override
    public boolean b(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            long l10 = l ^ 0x1E5B2339250EL;
            CallSite callSite = StringDecryptor.a("r", (long)1071826880902845881L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)1008126749063521376L, (long)l);
            if (callSite != null) {
                try {
                    if (object == false) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                object = StringDecryptor.a("\u00fd", (Object)this.A, (Object)objectArray2, (long)1143509139825621620L, (long)l);
            }
            if (callSite == null) return (boolean)object;
            if (object != false) {
                object = true;
                return (boolean)object;
            }
        }
        object = false;
        return (boolean)object;
    }

    private lL() {
        long l;
        long l10 = l = bb ^ 0x10FBBAB8152FL;
        long l11 = l10 ^ 0x6C52D1CC46C6L;
        long l12 = l10 ^ 0x1CA6DCC508F9L;
        long l13 = l10 ^ 0x6BBAFE81DC82L;
        long l14 = l10 ^ 0x62CB57AACEC0L;
        long l15 = l10 ^ 0x28D1E7FB3F1CL;
        long l16 = l10 ^ 0x5EE3FEF6D3E9L;
        long l17 = l10 ^ 0x75D12608D2E4L;
        int n = (int)(l17 >>> 32);
        int n10 = (int)(l17 << 32 >>> 48);
        int n11 = (int)(l17 << 48 >>> 48);
        super("AutoMine", "Automatically mines blocks using packets", ModuleCategory.Combat, l16);
        this.A = new oK();
        this.B = new oE();
        this.C = new oF();
        this.D = new oH(l13, this);
        this.E = new rP("ReMine", "Re-mine options");
        this.F = new ModeOption("Instant", aM.Off, "Instantly re-mine blocks\n - Off: Don't instant re-mine\n - Strict: Instant re-mine normally, awaiting server response\n - Strong: Instant re-mine without awaiting server response\n - Bypass: Strict for the first re-mine, then Strong after server confirms\nStrict will be more consistent, Strong will be faster\nStrong will ignore any delay/interval\nStrong may block you from eating on some servers\n", l11, (Option)this.E);
        this.G = new BooleanOption("Swap", true, "Swap to tool for instant re-mines", l15, () -> {
            long l = bb ^ 0x5A8B486E6E16L;
            boolean bl = this.F.a() != aM.Off;
            return bl;
        }, this.E);
        this.H = new BooleanOption("Auto", false, l12, "Automatically always re-mine blocks", (Option)this.E);
        this.I = new rI("Bind", tl_.a(new Object[0]), l14, "Re-mine keybind", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x36DBA942A087L;
                    String[] stringArray = oE.b();
                    bl = this.H.a();
                    if (stringArray == null) break block2;
                    if (bl) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.E);
        this.J = new BooleanOption("IgnoreSelf", false, "Don't re-mine self-placed blocks", l15, () -> {
            long l = bb ^ 0x222F96644D4AL;
            long l10 = l ^ 0x23EF8F9A1A35L;
            String[] stringArray = oE.b();
            boolean bl = this.H.a();
            if (stringArray == null) return bl;
            try {
                if (bl) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            boolean bl2 = this.I.a(new Object[0]).a(objectArray);
            if (bl2) return true;
            return false;
        }, this.E);
        this.K = new BooleanOption("ExceptEChest", false, "Exception for ender chests\nAllows re-mining self-placed ender chests\nUseful for regearing on obsidian\n", l15, this.J::a, this.E);
        this.L = new ModeOption("Swap", dP.Silent, "Mode for swapping to pickaxe/tool\nHot-bar only modes:\n - Normal: Vanilla swap, hot-bar only\n - Silent: Instantaneously swap to tool and back\nWhole inventory modes (you don't need to keep the tool in your hot-bar):\n - Alt: Alternative silent swap mode, may work where mode silent is patched\nNote: Whole inventory modes may not work on some servers\n");
        this.M = new IntOption(n, (short)n10, "Delay", 0, (char)n11, 0, 20, 1, "Swap tick delay", this.L);
        this.N = new BooleanOption("OnlyPickaxe", false, "Only Packet Mine when holding a pickaxe", () -> {
            long l = bb ^ 0x2119FD375394L;
            boolean bl = this.L.a() == dP.Off;
            return bl;
        });
        this.O = new IntOption("Interval", 0, 0, 20, 1, "Min mining interval in ticks\nTurn this up if you're getting kicked\n(for re-mining too frequently)\n");
        this.P = new oJ();
        this.Q = new oC();
        this.R = new oD();
        this.S = new rq_("Blocks", "Blocks to filter");
        this.T = new ModeOption("Filter", d8.Off, "Block filter\nOnly mine blocks in the list or mine all blocks except the ones in the list\nUse '.set automine blocks add <block>' to add blocks to the list\nUse '.set automine blocks remove <block>' to remove blocks from the list\nUse '.set automine blocks list to list all blocks in the list");
        this.U = null;
        this.V = false;
        this.W = 0;
        this.X = false;
        this.Y = new Timer();
        this.Z = 0L;
        this.aa = false;
        this.ab = false;
        this.ac = false;
        this.ad = null;
        this.j(new Object[]{new Option[]{this.A.o}});
    }

    public boolean d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = bb ^ l) ^ 0x26E5ADA5293L;
        int n = (int)(l10 >>> 48);
        long l11 = l10 << 16 >>> 16;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l11;
        objectArray2[0] = (int)((char)n);
        return (boolean)StringDecryptor.a("\u00fd", (Object)this.D, (Object)objectArray2, (long)972523299661454327L, (long)l);
    }

    public boolean e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = bb ^ l) ^ 0x23BF3DD72737L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return (boolean)StringDecryptor.a("\u00fd", (Object)this.D, (Object)objectArray2, (long)-5753305042045820967L, (long)l);
    }

    // removed duplicate method

    public boolean f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = bb ^ l) ^ 0x287CBAC421E0L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return (boolean)StringDecryptor.a("\u00fd", (Object)this.D, (Object)objectArray2, (long)-4003593603743720223L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean g(Object[] var1_1) {
        long v0 = 0L;
        long v1 = 0L;
        Object v10 = null;
        Object[] v11 = new Object[0];
        Object v12 = null;
        Object v13 = null;
        Object[] v14 = new Object[0];
        Object[] v15 = new Object[0];
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object[] v19 = new Object[0];
        Object[] v2 = new Object[0];
        Object[] v20 = new Object[0];
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object[] v7 = new Object[0];
        Object v8 = null;
        long var10_7 = 0L;
        long var12_8 = 0L;
        Object var14_9 = null;
        Object var15_10 = null;
        Object var16_11 = null;
        long var17_12 = 0L;
        long var19_13 = 0L;
        long var21_14 = 0L;
        Object var23_15 = null;
        Object var24_16 = null;
        Object var25_17 = null;
        Object var2_2 = null;
        Object var3_4 = null;
        long var4_3 = 0L;
        long var6_5 = 0L;
        long var8_6 = 0L;
        block35: {
            block34: {
                block36: {
                    block33: {
                        var2_2 = (BlockPos)var1_1[0];
                        var4_3 = (Long)var1_1[1];
                        var3_4 = (Direction)var1_1[2];
                        v0 = var4_3 = lL.bb ^ var4_3;
                        var6_5 = v0 ^ 16065781246765L;
                        var8_6 = v0 ^ 23675906002100L;
                        var10_7 = v0 ^ 6128559931579L;
                        var12_8 = v0 ^ 47333885301130L;
                        v1 = v0 ^ 14322160122725L;
                        var14_9 = (int)(v1 >>> 32);
                        var15_10 = (int)(v1 << 32 >>> 48);
                        var16_11 = (int)(v1 << 48 >>> 48);
                        var17_12 = v0 ^ 111448958050579L;
                        var19_13 = v0 ^ 96377100877702L;
                        var21_14 = v0 ^ 39941179738064L;
                        var23_15 = StringDecryptor.a("r", (long)-4392807600639960977L, (long)var4_3);
                        if (var3_4 == null) return false;
                        try {
                            v2 = new Object[2];
                            v2[1] = var2_2;
                            v2[0] = var12_8;
                            v3 /* !! */  = StringDecryptor.a("r", (Object)v2, (long)-4354575088286941879L, (long)var4_3);
                            if (var23_15 == null) return v3 /* !! */ ;
                        }
                        catch (MatchException v4) {
                            throw v4;
                        }
                        catch (MatchException v5) {
                            throw v5;
                        }
                        if (v3 /* !! */  == false) return false;
                        v7 = new Object[2];
                        v7[1] = var19_13;
                        v7[0] = var2_2;
                        v8 /* !! */  = StringDecryptor.a("\u00fd", (Object)this.D, (Object)v7, (long)-4551392735951494589L, (long)var4_3);
                        if (var4_3 <= 0L) break block33;
                        if (v8 /* !! */  != false) {
                            return false;
                        }
                        v10 = this.D;
                        if (var4_3 <= 0L) break block36;
                        v11 = new Object[1];
                        v11[0] = var6_5;
                        v8 /* !! */  = StringDecryptor.a("\u00fd", (Object)v10, (Object)v11, (long)-4414294868751329748L, (long)var4_3);
                    }
                    if (var4_3 < 0L) return (boolean)v8 /* !! */ ;
                    if (v8 /* !! */  == false) {
                        v8 /* !! */  = (CallSite)false;
                        return (boolean)v8 /* !! */ ;
                    }
                    v10 = this.D;
                }
                var24_16 = v10.c.a() == aV.Strict;
                try {
                    if (!var24_16) break block34;
                }
                catch (MatchException v12) {
                    throw v12;
                }
                catch (MatchException v13) {
                    throw v13;
                }
                if (((dP)this.L.a()).swapBack) break block35;
            }
lbl74:
            // 3 sources

            while (true) {
                v14 = new Object[2];
                v14[1] = new oG(var2_2, var3_4, var14_9, aT.Manual, var15_10, var16_11);
                v14[0] = var8_6;
                StringDecryptor.a("\u00fd", (Object)this.D, (Object)v14, (long)-4550501356606332530L, (long)var4_3);
                return true;
            }
        }
        v15 = new Object[3];
        v15[2] = var21_14;
        v15[1] = (dP)this.L.a();
        v15[0] = var2_2;
        var25_17 = tx_.a(v15);
        try {
            if (var25_17 == -1) { /* pseudo: GOTO lbl74 */ }
        }
        catch (MatchException v16) {
            throw v16;
        }
        catch (MatchException v17) {
            throw v17;
        }
        catch (MatchException v18) {
            throw v18;
        }
        v19 = new Object[1];
        v19[0] = var10_7;
        v20 = new Object[5];
        v20[4] = var17_12;
        v20[3] = var25_17;
        v20[2] = (dP)this.L.a();
        v20[1] = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)v19, (long)-4540498803773655397L, (long)var4_3);
        v20[0] = this;
        tB.e(v20);
        this.D.A = var25_17;
        // pseudo: while (true)
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean h(Object[] objectArray) {
        Object object;
        BlockPos blockPos = (BlockPos)objectArray[0];
        long l = (Long)objectArray[1];
        Direction direction = (Direction)objectArray[2];
        long l10 = l = bb ^ l;
        long l11 = l10 ^ 0x6A59491794C7L;
        long l12 = l10 ^ 0x4C532D38FE28L;
        int n = (int)(l12 >>> 32);
        int n10 = (int)(l12 << 32 >>> 48);
        int n11 = (int)(l12 << 48 >>> 48);
        long l13 = l10 ^ 0x226DF1B79B92L;
        long l14 = l10 ^ 0x16F204A07ACBL;
        CallSite callSite = StringDecryptor.a("r", (long)451729505053367586L, (long)l);
        if (direction == null) return false;
        try {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = blockPos;
            objectArray2[0] = l11;
            object = StringDecryptor.a("r", (Object)objectArray2, (long)494323191416158212L, (long)l);
            if (callSite == null) return object;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!object) return false;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l14;
        objectArray3[0] = blockPos;
        CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)this.D, (Object)objectArray3, (long)404045501972719374L, (long)l);
        if (callSite2 != false) return false;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = new oG(blockPos, direction, n, aT.Manual, n10, n11);
        objectArray4[0] = l13;
        return (boolean)StringDecryptor.a("\u00fd", (Object)this.P, (Object)objectArray4, (long)355243188644640182L, (long)l);
    }

    // removed duplicate method

    public boolean i(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = bb ^ l;
        boolean bl = this.D.c.a() == aV.Strict;
        return bl;
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fW fW2) {
        lL lL2;
        Object object;
        long l;
        long l10;
        block65: {
            long l11 = l10 = bb ^ 0x393DFEC74038L;
            l = l11 ^ 0x7DA63F6789A0L;
            long l12 = l11 ^ 0x2338CA60D00CL;
            long l13 = l11 ^ 0x64BE3CDA162EL;
            long l14 = l11 ^ 0x333E7E428B98L;
            object = fW2.c;
            String[] stringArray = oE.b();
            if (object instanceof ServerboundPlayerActionPacket) {
                block67: {
                    boolean bl;
                    ServerboundPlayerActionPacket serverboundPlayerActionPacket;
                    block66: {
                        block64: {
                            serverboundPlayerActionPacket = (ServerboundPlayerActionPacket)object;
                            try {
                                if (serverboundPlayerActionPacket.getAction() == ServerboundPlayerActionPacket.Action.START_DESTROY_BLOCK) break block64;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            ServerboundPlayerActionPacket serverboundPlayerActionPacket2 = serverboundPlayerActionPacket;
                            if (serverboundPlayerActionPacket2.getAction() == ServerboundPlayerActionPacket.Action.STOP_DESTROY_BLOCK) break block64;
                            ServerboundPlayerActionPacket serverboundPlayerActionPacket3 = serverboundPlayerActionPacket;
                            if (serverboundPlayerActionPacket3.getAction() != ServerboundPlayerActionPacket.Action.ABORT_DESTROY_BLOCK) break block65;
                        }
                        object = serverboundPlayerActionPacket.getPos();
                        if (object == null) {
                            return;
                        }
                        BlockState blockState = lL.l.level.getBlockState((BlockPos)object);
                        if (blockState.getBlock() == Blocks.BEDROCK) {
                            try {
                                Object[] objectArray = new Object[3];
                                objectArray[2] = blockState;
                                objectArray[1] = l13;
                                objectArray[0] = object;
                                if (StringDecryptor.a("r", (Object)objectArray, (long)4633476509531345131L, (long)l10) != false) break block66;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            fW2.a(new Object[0]);
                            return;
                        }
                    }
                    if (serverboundPlayerActionPacket.getAction() != ServerboundPlayerActionPacket.Action.START_DESTROY_BLOCK) return;
                    try {
                        bl = this.ac;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (!bl) break block67;
                    this.ac = false;
                    return;
                }
                if (((Vec3i)object).equals(this.U)) return;
                Object[] objectArray = new Object[2];
                objectArray[1] = object;
                objectArray[0] = l12;
                if (oL.a(objectArray)) {
                    this.U = object;
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = object;
                    objectArray2[0] = l14;
                    this.X = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)4642532242697292159L, (long)l10);
                } else {
                    this.U = null;
                    this.X = false;
                }
                this.V = false;
                this.W = 0;
                this.ab = false;
                this.D.n(new Object[0]);
                this.Y.a(new Object[0]);
                return;
            }
        }
        if (!((object = fW2.c) instanceof ServerboundUseItemOnPacket)) return;
        ServerboundUseItemOnPacket serverboundUseItemOnPacket = (ServerboundUseItemOnPacket)object;
        try {
            if (this.J.a() == false) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        try {
            if (this.U == null) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        object = serverboundUseItemOnPacket.getHitResult().getBlockPos();
        boolean bl = lL.l.level.getBlockState((BlockPos)object).isAir();
        if (!bl) {
            object = ((BlockPos)object).relative(serverboundUseItemOnPacket.getHitResult().getDirection());
        }
        if (!this.U.equals(object)) return;
        try {
            lL2 = this;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (lL2.K.a().booleanValue()) {
            InteractionHand interactionHand = serverboundUseItemOnPacket.getHand();
            if (lL.l.player.getItemInHand(interactionHand).getItem() == Blocks.ENDER_CHEST.asItem()) {
                Object[] objectArray = new Object[2];
                objectArray[1] = "Allowing re-mine at " + this.U.toShortString() + " (ender chest exception)";
                objectArray[0] = l;
                StringDecryptor.a("r", (Object)objectArray, (long)4789163174287239424L, (long)l10);
                return;
            }
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = "Ignoring re-mine at " + this.U.toShortString() + " as it's placed by yourself";
        objectArray[0] = l;
        StringDecryptor.a("r", (Object)objectArray, (long)4789163174287239424L, (long)l10);
        this.ab = true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fV fV2) {
        lL lL2;
        long l;
        long l10 = l = bb ^ 0x76DC922F629CL;
        long l11 = l10 ^ 0x3247538FAB04L;
        long l12 = l10 ^ 0x7E8BEAA29A40L;
        Packet packet = fV2.c;
        String[] stringArray = oE.b();
        if (!(packet instanceof ClientboundBlockUpdatePacket)) {
            if (!(fV2.c instanceof ClientboundRespawnPacket)) return;
            Object[] objectArray = new Object[2];
            objectArray[1] = "PlayerRespawn received, resetting state and arming respawn cooldown";
            objectArray[0] = l11;
            StringDecryptor.a("r", (Object)objectArray, (long)6976860225595624356L, (long)l);
            this.Z = System.currentTimeMillis();
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l12;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)6977168981540440312L, (long)l);
            return;
        }
        ClientboundBlockUpdatePacket clientboundBlockUpdatePacket = (ClientboundBlockUpdatePacket)packet;
        try {
            if (this.U == null) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        try {
            if (!this.U.equals(clientboundBlockUpdatePacket.getPos())) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!((BlockBehaviour.BlockStateBase)((Object)StringDecryptor.a("\u00fd", (Object)clientboundBlockUpdatePacket, (long)7163485383844934644L, (long)l))).isAir()) return;
        try {
            lL2 = this;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!lL2.V) {
            Object[] objectArray = new Object[2];
            objectArray[1] = "Mine at " + this.U.toShortString() + " confirmed by server";
            objectArray[0] = l11;
            StringDecryptor.a("r", (Object)objectArray, (long)6976860225595624356L, (long)l);
            this.V = true;
        }
        ++this.W;
        Object[] objectArray = new Object[2];
        objectArray[1] = "Air update at " + this.U.toShortString() + " (count=" + this.W + ")";
        objectArray[0] = l11;
        StringDecryptor.a("r", (Object)objectArray, (long)6976860225595624356L, (long)l);
    }

    private boolean j(Object[] objectArray) {
        long l;
        block2: {
            block3: {
                long l10 = (Long)objectArray[0];
                l10 = bb ^ l10;
                CallSite callSite = StringDecryptor.a("r", (long)-857498852076277889L, (long)l10);
                long l11 = System.currentTimeMillis() - this.Z - mb;
                l = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                if (callSite == null) break block2;
                if (l >= 0) break block3;
                l = 1;
                break block2;
            }
            l = 0;
        }
        return (boolean)l;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        block20: {
            block19: {
                block18: {
                    long l = bb ^ 0x4D5E3385068AL;
                    long l10 = l ^ 0x28CC25FECD98L;
                    String[] stringArray = oE.b();
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    try {
                        if (!r1.a(objectArray)) break block18;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    oH oH2 = this.D;
                    if (oH2.a.a() == RotationMode.Grim) break block19;
                }
                oH oH3 = this.D;
                if (!oH3.f.a().booleanValue()) break block20;
            }
            for (oI oI2 : this.D.t) {
                this.D.l(new Object[]{oI2});
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block13: {
            boolean bl;
            long l;
            block14: {
                block12: {
                    l = (Long)objectArray[0];
                    long l10 = l;
                    long l11 = l10 ^ 0x55F6141B773FL;
                    long l12 = l10 ^ 0x2BF12239D4E8L;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l11;
                    StringDecryptor.a("\u00fd", (Object)this.B, (Object)objectArray2, (long)-450478887528474851L, (long)l);
                    CallSite callSite = StringDecryptor.a("r", (long)-402045650432614131L, (long)l);
                    StringDecryptor.a("\u00fd", (Object)this.R, (Object)new Object[0], (long)-331553624405153568L, (long)l);
                    StringDecryptor.a("\u00fd", (Object)this.P, (Object)new Object[0], (long)-435928742697800429L, (long)l);
                    StringDecryptor.a("\u00fd", (Object)this.C, (Object)new Object[0], (long)-477192664979943899L, (long)l);
                    this.D.t.clear();
                    this.D.y.clear();
                    StringDecryptor.a("\u00fd", (Object)this.D, (Object)new Object[0], (long)-382099981461547465L, (long)l);
                    this.U = null;
                    this.V = false;
                    this.W = 0;
                    this.X = false;
                    CallSite callSite2 = callSite;
                    this.aa = false;
                    this.ab = false;
                    this.ac = false;
                    this.ad = null;
                    lL lL2 = this;
                    if (callSite2 != null) {
                        block11: {
                            try {
                                if (lL2.D.A == -1) break block11;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            this.D.A = -1;
                        }
                        lL2 = this;
                    }
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l12;
                    objectArray3[0] = lL2;
                    tB.i(objectArray3);
                    if (callSite2 != null) break block13;
                    try {
                        if (StringDecryptor.a("r", (long)-300196900348878755L, (long)l) == false) break block12;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = false;
                    break block14;
                }
                bl = true;
            }
            StringDecryptor.a("r", (boolean)bl, (long)-357260760015832693L, (long)l);
        }
    }

    /*
     * Exception decompiling
     */
    // removed duplicate method

    @EventHandler(priority=-100)
    public void a(gT gT2) {
        long l = bb ^ 0x82961526591L;
        long l10 = l ^ 0x24400C0CE45DL;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = gT2;
        this.A.a(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gq_ gq_2) {
        boolean bl;
        Direction direction;
        BlockPos blockPos;
        long l;
        long l10;
        int n;
        long l11;
        long l12;
        int n10;
        int n11;
        int n12;
        long l13;
        long l14;
        long l15;
        long l16;
        long l17;
        long l18;
        block124: {
            oH oH2;
            long l19;
            block123: {
                boolean bl2;
                long l20 = l18 = bb ^ 0x19E38715F93EL;
                long l21 = l20 ^ 0xA1D1A4089AL;
                l17 = l20 ^ 0x5D7846B530A6L;
                l16 = l20 ^ 0x2676EFF613ADL;
                l15 = l20 ^ 0x3D620D2EB434L;
                l14 = l20 ^ 0x2D789E7A783BL;
                l13 = l20 ^ 0x3E6B3B2690AL;
                long l22 = l20 ^ 0x25ECD79D03E5L;
                n12 = (int)(l22 >>> 32);
                n11 = (int)(l22 << 32 >>> 48);
                n10 = (int)(l22 << 48 >>> 48);
                l12 = l20 ^ 0x4DB6CF571993L;
                l11 = l20 ^ 0x4BD20B12665FL;
                l19 = l20 ^ 0x7F4DFE058706L;
                long l23 = l20 ^ 0x2449A9EEA509L;
                n = (int)(l23 >>> 48);
                l10 = l23 << 16 >>> 16;
                l = l20 ^ 0xCB9F30DBF50L;
                String[] stringArray = oE.b();
                if (gq_2.a(new Object[0]) == null) return;
                try {
                    bl2 = u9.b;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (bl2) {
                    return;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l21;
                if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-556501003450788854L, (long)l18) != false) {
                    return;
                }
                if (this.N.a().booleanValue() && this.L.a() == dP.Off) {
                    try {
                        if (!lL.l.player.getMainHandItem().is(ItemTags.PICKAXES)) {
                            return;
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                }
                blockPos = gq_2.a(new Object[0]);
                direction = gq_2.a(new Object[0]);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = "Detected click on " + blockPos.toShortString();
                objectArray2[0] = l17;
                StringDecryptor.a("r", (Object)objectArray2, (long)-328579884113244154L, (long)l18);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l19;
                objectArray3[0] = blockPos;
                try {
                    if (!this.D.e(objectArray3)) break block123;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = "Miner already contains " + blockPos.toShortString() + " ignoring click";
                objectArray4[0] = l17;
                StringDecryptor.a("r", (Object)objectArray4, (long)-328579884113244154L, (long)l18);
                gq_2.a(new Object[0]);
                return;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = blockPos;
            objectArray[0] = l13;
            if (!oL.a(objectArray)) return;
            try {
                oH2 = this.D;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l19;
            objectArray5[0] = blockPos;
            if (oH2.e(objectArray5)) return;
            bl = this.D.c.a() == aV.Strict;
            try {
                if (bl) break block124;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            gq_2.b(new Object[]{true});
        }
        if (!gq_2.j) {
            boolean bl3;
            try {
                bl3 = this.P.d.a();
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (!bl3) return;
            if (this.P.b.a(new Object[0]) <= 0) return;
        }
        if (this.P.b.a(new Object[0]) == 0) {
            block128: {
                oI oI2;
                block126: {
                    block125: {
                        boolean bl4;
                        try {
                            bl4 = this.D.y.isEmpty();
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (bl4) break block125;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = "Miner is awaiting break for completed tasks, ignoring " + blockPos.toShortString();
                        objectArray[0] = l17;
                        StringDecryptor.a("r", (Object)objectArray, (long)-328579884113244154L, (long)l18);
                        return;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l16;
                    if (this.D.c(objectArray)) {
                        boolean bl5;
                        try {
                            Object[] objectArray6 = new Object[2];
                            objectArray6[1] = "Adding task at " + blockPos.toShortString() + " to miner";
                            objectArray6[0] = l17;
                            StringDecryptor.a("r", (Object)objectArray6, (long)-328579884113244154L, (long)l18);
                            bl5 = bl;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (bl5 && ((dP)this.L.a()).swapBack) {
                            Object[] objectArray7 = new Object[3];
                            objectArray7[2] = l;
                            objectArray7[1] = (dP)this.L.a();
                            objectArray7[0] = blockPos;
                            int n13 = tx_.a(objectArray7);
                            if (n13 != -1) {
                                Object[] objectArray8 = new Object[1];
                                objectArray8[0] = l14;
                                Object[] objectArray9 = new Object[5];
                                objectArray9[4] = l12;
                                objectArray9[3] = n13;
                                objectArray9[2] = (dP)this.L.a();
                                objectArray9[1] = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)-541346132813083109L, (long)l18);
                                objectArray9[0] = this;
                                tB.e(objectArray9);
                                this.D.A = n13;
                            }
                        }
                        Object[] objectArray10 = new Object[2];
                        objectArray10[1] = new oG(blockPos, direction, n12, aT.Manual, n11, n10);
                        objectArray10[0] = l15;
                        this.D.b(objectArray10);
                        return;
                    }
                    Object[] objectArray11 = new Object[2];
                    objectArray11[1] = "Couldn't add task at " + blockPos.toShortString() + " to miner, as miner can't accept tasks right now";
                    objectArray11[0] = l17;
                    StringDecryptor.a("r", (Object)objectArray11, (long)-328579884113244154L, (long)l18);
                    if (this.D.a.a() == RotationMode.NCP && !this.D.f.a().booleanValue()) {
                        return;
                    }
                    oI2 = null;
                    Object[] objectArray12 = new Object[2];
                    objectArray12[1] = l10;
                    objectArray12[0] = (int)((char)n);
                    try {
                        if (!this.D.a(objectArray12)) break block126;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    List list = this.D.t;
                    if (!list.isEmpty()) {
                        for (oI oI3 : this.D.t) {
                            block127: {
                                try {
                                    if (oI2 == null) break block127;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                oI oI4 = oI3;
                                if (!(oI4.b > oI2.b)) continue;
                            }
                            oI2 = oI3;
                        }
                    }
                }
                for (oI oI3 : new ArrayList(this.D.t)) {
                    try {
                        if (oI3 == oI2) {
                            continue;
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (bl) continue;
                    this.D.l(new Object[]{oI3});
                }
                this.D.t.clear();
                if (oI2 != null) {
                    this.D.t.add(oI2);
                }
                try {
                    if (!bl) break block128;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                lL lL2 = this;
                if (((dP)lL2.L.a()).swapBack) {
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l;
                    objectArray[1] = (dP)this.L.a();
                    objectArray[0] = blockPos;
                    int n14 = tx_.a(objectArray);
                    if (n14 != -1) {
                        Object[] objectArray13 = new Object[1];
                        objectArray13[0] = l14;
                        Object[] objectArray14 = new Object[5];
                        objectArray14[4] = l12;
                        objectArray14[3] = n14;
                        objectArray14[2] = (dP)this.L.a();
                        objectArray14[1] = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray13, (long)-541346132813083109L, (long)l18);
                        objectArray14[0] = this;
                        tB.e(objectArray14);
                        this.D.A = n14;
                    }
                }
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = new oG(blockPos, direction, n12, aT.Manual, n11, n10);
            objectArray[0] = l15;
            this.D.b(objectArray);
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = new oG(blockPos, direction, n12, aT.Manual, n11, n10);
        objectArray[0] = l11;
        this.P.a(objectArray);
        int n15 = 0;
        while (n15 < this.P.e.a(new Object[0])) {
            BlockPos blockPos2 = blockPos.relative(direction.getOpposite(), n15 + 1);
            Object[] objectArray15 = new Object[2];
            objectArray15[1] = blockPos2;
            objectArray15[0] = l13;
            if (oL.a(objectArray15)) {
                Object[] objectArray16 = new Object[2];
                objectArray16[1] = new oG(blockPos2, direction, n12, aT.Manual, n11, n10);
                objectArray16[0] = l11;
                this.P.a(objectArray16);
            }
            ++n15;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=150)
    public void a(gH gH2) {
        block68: {
            lL lL2;
            long l;
            block69: {
                long l10;
                block62: {
                    long l11;
                    long l12;
                    long l13;
                    long l14;
                    block66: {
                        long l15;
                        long l16;
                        long l17;
                        block71: {
                            block65: {
                                lL lL3;
                                long l18;
                                block70: {
                                    block64: {
                                        block63: {
                                            String[] stringArray;
                                            block60: {
                                                block61: {
                                                    long l19 = l14 = bb ^ 0x348C46E8CF5FL;
                                                    l13 = l19 ^ 0x5DB236B9752EL;
                                                    l = l19 ^ 0x1F2973E7E918L;
                                                    long l20 = l19 ^ 0x2DCE10593EFBL;
                                                    l12 = l19 ^ 0x7017874806C7L;
                                                    l17 = l19 ^ 0x175F874E5AL;
                                                    l18 = l19 ^ 0x1E22E4A4A1DFL;
                                                    l16 = l19 ^ 0x60D90EAA2FF2L;
                                                    l10 = l19 ^ 0x1B511D3F35DCL;
                                                    l11 = l19 ^ 0x172A1C5CE36BL;
                                                    l15 = l19 ^ 0x21D632F08931L;
                                                    stringArray = oE.b();
                                                    if (gH2.b != a__.Sequential) break block68;
                                                    try {
                                                        lL2 = this;
                                                        if (stringArray == null) break block60;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    Object[] objectArray = new Object[1];
                                                    objectArray[0] = l20;
                                                    if (StringDecryptor.a("\u00fd", (Object)lL2, (Object)objectArray, (long)-3591686506326531477L, (long)l14) == false) break block61;
                                                    this.ad = null;
                                                    return;
                                                }
                                                lL2 = this;
                                            }
                                            if (stringArray == null) break block69;
                                            try {
                                                if (lL2.ad == null) break block62;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            boolean bl = this.D.b.a();
                                            if (!bl) break block63;
                                            if (this.D.d.a() == aW.Off) break block64;
                                        }
                                        if (lL.l.player.isUsingItem()) break block70;
                                    }
                                    if (!(lL.l.gui.screen() instanceof AbstractContainerScreen)) break block71;
                                }
                                try {
                                    lL3 = this;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (lL3.D.d.a() != aW.Post) break block65;
                                if (!lL.l.player.isUsingItem()) break block65;
                                Object[] objectArray = new Object[3];
                                objectArray[2] = l18;
                                objectArray[1] = this.ad.b;
                                objectArray[0] = this.ad.a;
                                this.D.o(objectArray);
                            }
                            this.ad = null;
                            return;
                        }
                        if (this.G.a().booleanValue()) {
                            int n;
                            block67: {
                                Object[] objectArray = new Object[3];
                                objectArray[2] = l15;
                                objectArray[1] = (dP)this.L.a();
                                objectArray[0] = this.ad.a;
                                n = tx_.a(objectArray);
                                try {
                                    if (n == -1) break block66;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                int n10 = n;
                                if (n10 != lL.l.player.getInventory().getSelectedSlot()) break block67;
                                int n11 = n;
                                if (n11 == ((ClientPlayerInteractionManagerAccessor)((Object)lL.l.gameMode)).getCarriedIndex()) break block66;
                            }
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l17;
                            Object[] objectArray2 = new Object[5];
                            objectArray2[4] = l16;
                            objectArray2[3] = n;
                            objectArray2[2] = (dP)this.L.a();
                            objectArray2[1] = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-3594455378209261446L, (long)l14);
                            objectArray2[0] = this;
                            tB.e(objectArray2);
                        }
                    }
                    Object[] objectArray = new Object[4];
                    objectArray[3] = this.ad.b;
                    objectArray[2] = l13;
                    objectArray[1] = this.ad.a;
                    objectArray[0] = ServerboundPlayerActionPacket.Action.STOP_DESTROY_BLOCK;
                    uf_.a(objectArray);
                    if (this.G.a().booleanValue()) {
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = l11;
                        objectArray3[0] = this;
                        tB.i(objectArray3);
                    }
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = "Strongly re-mining at " + this.ad.a.toShortString();
                    objectArray4[0] = l12;
                    StringDecryptor.a("r", (Object)objectArray4, (long)-3669999140795160985L, (long)l14);
                    this.ad = null;
                    return;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                this.D.e(objectArray);
                lL2 = this;
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = this.D.y;
            objectArray[0] = this.D.t;
            lL2.C.d(objectArray);
        }
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Loose catch block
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
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=150)
    public void a(RotationEvent rotationEvent) {
        block20: {
            Vec3 vec3;
            String[] stringArray;
            long l;
            block21: {
                Vec3 vec32;
                long l10;
                long l11 = l10 = bb ^ 0x39CB95789C40L;
                long l12 = l11 ^ 0x2089C3C96DE4L;
                long l13 = l11 ^ 0x2F08E22A1AFCL;
                l = l11 ^ 0x45EA9D4E3E45L;
                long l14 = l11 ^ 0x631616A4BB78L;
                long l15 = l11 ^ 0x625A9D1866F4L;
                stringArray = oE.b();
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-7117717791565172364L, (long)l10) != false) {
                    return;
                }
                RotationEvent rotationEvent2 = rotationEvent;
                if (stringArray != null) {
                    block19: {
                        try {
                            if (rotationEvent2.a(new Object[0]) != RotationMode.Grim) break block19;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l14;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-7115232038423347113L, (long)l10);
                    }
                    rotationEvent2 = rotationEvent;
                }
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = true;
                objectArray3[1] = l13;
                objectArray3[0] = (RotationMode)this.D.a.a();
                if (rotationEvent2.b(objectArray3)) {
                    return;
                }
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l15;
                vec3 = vec32 = this.D.a(objectArray4);
                if (stringArray == null) break block21;
                if (vec3 == null) break block20;
                vec3 = vec32;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = vec3;
            float[] fArray = t6.a(objectArray);
            if (stringArray != null) {
                try {
                    if (fArray == null) break block20;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                rotationEvent.b(new Object[]{true});
                rotationEvent.e = fArray[0];
            }
            rotationEvent.f = fArray[1];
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
    @Override
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(f1 f12) {
        lL lL2;
        long l;
        long l10;
        block50: {
            boolean bl;
            long l11;
            long l12 = l11 = bb ^ 0x18CC6BED4858L;
            l10 = l12 ^ 0x672CEFB5390EL;
            l = l12 ^ 0x2575C4B7FF15L;
            String[] stringArray = oE.b();
            if (f12.f != dJ.Press) return;
            try {
                Object[] objectArray = new Object[3];
                objectArray[2] = f12.d;
                objectArray[1] = false;
                objectArray[0] = l10;
                bl = this.B.f.a(new Object[0]).b(objectArray);
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (!bl) break block50;
            this.B.A = true;
            return;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = f12.d;
        objectArray[1] = false;
        objectArray[0] = l10;
        if (this.B.e.a(new Object[0]).b(objectArray)) {
            boolean bl;
            BooleanOption booleanOption;
            try {
                booleanOption = this.B.b;
                bl = this.B.b.a();
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = !bl;
            objectArray2[0] = l;
            booleanOption.a(objectArray2);
            return;
        }
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = f12.d;
        objectArray3[1] = false;
        objectArray3[0] = l10;
        if (this.B.m.a(new Object[0]).b(objectArray3)) {
            boolean bl;
            BooleanOption booleanOption;
            try {
                booleanOption = this.B.k;
                bl = this.B.k.a();
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = !bl;
            objectArray4[0] = l;
            booleanOption.a(objectArray4);
            return;
        }
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = f12.d;
        objectArray5[1] = false;
        objectArray5[0] = l10;
        if (this.R.b.a(new Object[0]).b(objectArray5)) {
            boolean bl;
            BooleanOption booleanOption;
            try {
                booleanOption = this.R.a;
                bl = this.R.a.a();
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = !bl;
            objectArray6[0] = l;
            booleanOption.a(objectArray6);
            try {
                if (this.R.a.a() == false) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            this.R.a(new Object[0]);
            return;
        }
        Object[] objectArray7 = new Object[3];
        objectArray7[2] = f12.d;
        objectArray7[1] = false;
        objectArray7[0] = l10;
        if (this.Q.b.a(new Object[0]).b(objectArray7)) {
            boolean bl;
            BooleanOption booleanOption;
            try {
                booleanOption = this.Q.a;
                bl = this.Q.a.a();
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray8 = new Object[2];
            objectArray8[1] = !bl;
            objectArray8[0] = l;
            booleanOption.a(objectArray8);
            return;
        }
        try {
            lL2 = this;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray9 = new Object[3];
        objectArray9[2] = f12.d;
        objectArray9[1] = false;
        objectArray9[0] = l10;
        if (!lL2.I.a(new Object[0]).b(objectArray9)) return;
        this.aa = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(f0 f02) {
        lL lL2;
        long l;
        long l10;
        block50: {
            boolean bl;
            long l11;
            long l12 = l11 = bb ^ 0x6FE1B104AD6FL;
            l10 = l12 ^ 0x1001355CDC39L;
            l = l12 ^ 0x52581E5E1A22L;
            String[] stringArray = oE.b();
            if (f02.g != dJ.Press) return;
            try {
                Object[] objectArray = new Object[3];
                objectArray[2] = f02.d;
                objectArray[1] = true;
                objectArray[0] = l10;
                bl = this.B.f.a(new Object[0]).b(objectArray);
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (!bl) break block50;
            this.B.A = true;
            return;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = f02.d;
        objectArray[1] = true;
        objectArray[0] = l10;
        if (this.B.e.a(new Object[0]).b(objectArray)) {
            boolean bl;
            BooleanOption booleanOption;
            try {
                booleanOption = this.B.b;
                bl = this.B.b.a();
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = !bl;
            objectArray2[0] = l;
            booleanOption.a(objectArray2);
            return;
        }
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = f02.d;
        objectArray3[1] = true;
        objectArray3[0] = l10;
        if (this.B.m.a(new Object[0]).b(objectArray3)) {
            boolean bl;
            BooleanOption booleanOption;
            try {
                booleanOption = this.B.k;
                bl = this.B.k.a();
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = !bl;
            objectArray4[0] = l;
            booleanOption.a(objectArray4);
            return;
        }
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = f02.d;
        objectArray5[1] = true;
        objectArray5[0] = l10;
        if (this.R.b.a(new Object[0]).b(objectArray5)) {
            boolean bl;
            BooleanOption booleanOption;
            try {
                booleanOption = this.R.a;
                bl = this.R.a.a();
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = !bl;
            objectArray6[0] = l;
            booleanOption.a(objectArray6);
            try {
                if (this.R.a.a() == false) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            this.R.a(new Object[0]);
            return;
        }
        Object[] objectArray7 = new Object[3];
        objectArray7[2] = f02.d;
        objectArray7[1] = true;
        objectArray7[0] = l10;
        if (this.Q.b.a(new Object[0]).b(objectArray7)) {
            boolean bl;
            BooleanOption booleanOption;
            try {
                booleanOption = this.Q.a;
                bl = this.Q.a.a();
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray8 = new Object[2];
            objectArray8[1] = !bl;
            objectArray8[0] = l;
            booleanOption.a(objectArray8);
            return;
        }
        try {
            lL2 = this;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray9 = new Object[3];
        objectArray9[2] = f02.d;
        objectArray9[1] = true;
        objectArray9[0] = l10;
        if (!lL2.I.a(new Object[0]).b(objectArray9)) return;
        this.aa = true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    static {
        bb = 63630325647114L;
        fb = new HashMap(13);
        long l = bb ^ 0x78B7EDE910A4L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -8404399900587453405L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                mb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new lL();
                y = false;
                z = null;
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

