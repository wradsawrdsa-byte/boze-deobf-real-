/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.BooleanOption;
import dev.boze.client.ChatUtility;
import dev.boze.client.DoubleOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.PrePlayerTickEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.b8;
import dev.boze.client.cd_;
import dev.boze.client.ce_;
import dev.boze.client.f3;
import dev.boze.client.fV;
import dev.boze.client.lB;
import dev.boze.client.lc_;
import dev.boze.client.lg_;
import dev.boze.client.lt_;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixin.ItemStackAccessor;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.r1;
import dev.boze.client.r2;
import dev.boze.client.rP;
import dev.boze.client.rv_;
import dev.boze.client.tB;
import dev.boze.client.tO;
import dev.boze.client.ts_;
import dev.boze.client.tt_;
import dev.boze.client.tv_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.EndCrystalItem;
import net.minecraft.world.item.ExperienceBottleItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.item.SplashPotionItem;
import net.minecraft.world.item.component.Fireworks;
import net.minecraft.world.phys.Vec2;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class mR
extends Module {
    public static final mR x;
    public static boolean y;
    private final ModeOption z;
    private final rP A;
    private final BooleanOption B;
    private final BooleanOption C;
    private final BooleanOption D;
    private final IntOption E;
    private final ModeOption F;
    private final BooleanOption G;
    private final rv_ H;
    private final rv_ I;
    private final rv_ J;
    private final DoubleOption K;
    private final BooleanOption L;
    private final BooleanOption M;
    private final BooleanOption N;
    private final BooleanOption O;
    private final BooleanOption P;
    private final BooleanOption Q;
    private final BooleanOption R;
    private final BooleanOption S;
    private final BooleanOption T;
    private final BooleanOption U;
    private final BooleanOption V;
    private final ItemStack[] W;
    private boolean X;
    private boolean Y;
    private boolean Z;
    private volatile ClientboundContainerSetContentPacket aa;
    private final HashMap ab;
    private boolean ac;
    private int ad;
    private ItemStack ae;
    private final ItemStack[] af;
    private final Timer ag;
    private boolean ah;
    private Vec2 ai;
    private long aj;
    public boolean ak;
    private final Timer al;
    private final Timer am;
    private final Timer an;
    private boolean ao;
    private boolean ap;
    private boolean aq;
    private boolean ar;
    private boolean as;
    private boolean at;
    private boolean au;
    private boolean av;
    private static final long bb;
    private static final Map fb;
    private static final long mb;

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
            l = (l10 = bb ^ l10) ^ 0x5DCFD872523AL;
            CallSite callSite = StringDecryptor.a("r", (long)-5233285578384149136L, (long)l10);
            if (!y) return;
            try {
                localPlayer = mR.l.player;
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
            localPlayer = mR.l.player;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l;
        objectArray2[1] = new Object[0];
        objectArray2[0] = "[Replenish @" + localPlayer.tickCount + "] " + string;
        ChatUtility.c(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    public mR() {
        long l;
        long l10 = l = bb ^ 0x25EBE5E5F64CL;
        long l11 = l10 ^ 0x3F79CC493C70L;
        long l12 = l10 ^ 0x7D3CEE7AE760L;
        super("Replenish", "Automatically refills stacks in your hotbar", ModuleCategory.Misc, l12);
        this.z = new ModeOption("Mode", ce_.Anarchy, "Mode for replenish", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = bb ^ 0xEA8853166ACL;
                    long l10 = l ^ 0x7B68C378504DL;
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
        this.A = new rP("Cancel", "What to cancel when swapping\nThis is not necessary on most servers", () -> {
            boolean bl;
            long l = bb ^ 0x2360A818C4DFL;
            long l10 = l ^ 0x6F3ABDD07595L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == ce_.Anarchy;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.B = new BooleanOption("Movement", false, l11, "Cancel movement when swapping", (Option)this.A);
        this.C = new BooleanOption("Eating", false, l11, "Cancel eating when swapping", (Option)this.A);
        this.D = new BooleanOption("Attacks", false, l11, "Cancel attacks when swapping", (Option)this.A);
        this.E = new IntOption("Threshold", 16, 1, 63, 1, "Threshold for refilling items", () -> {
            boolean bl;
            long l = bb ^ 0x36537A613E81L;
            long l10 = l ^ 0x7A096FA98FCBL;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == ce_.Anarchy;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.F = new ModeOption("Inventory", cd_.Await, "How to handle inventory\n - Await: Wait for inventory to be open\n - Auto: Automatically open and close inventory\n - Silent: Auto, but hides inventory screen\n", () -> {
            boolean bl;
            long l = bb ^ 0x5B6BC3ABB09L;
            long l10 = l ^ 0x49ECA9F20A43L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == ce_.Ghost;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.G = new BooleanOption("KeepMovement", false, "Keep movement after swapping\nSlightly increases chances of getting detected\n", () -> {
            mR mR2;
            long l;
            long l10 = l = bb ^ 0x7FDDDA92DB41L;
            long l11 = l10 ^ 0x3387CF5A6A0BL;
            long l12 = l10 ^ 0x1C857FC5CC81L;
            String string = b8.b();
            try {
                mR2 = this;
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
                Object[] objectArray = new Object[1];
                objectArray[0] = l11;
                if (mR2.a(objectArray) != ce_.Ghost) return false;
            }
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                if (!this.a(objectArray)) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.H = new rv_("OpenDelay", new double[]{0.1, 0.3}, 0.0, 1.0, 0.01, "Delay in seconds before opening inventory", () -> {
            mR mR2;
            long l;
            long l10 = l = bb ^ 0x25D2D29B9024L;
            long l11 = l10 ^ 0x6988C753216EL;
            long l12 = l10 ^ 0x468A77CC87E4L;
            String string = b8.b();
            try {
                mR2 = this;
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
                Object[] objectArray = new Object[1];
                objectArray[0] = l11;
                if (mR2.a(objectArray) != ce_.Ghost) return false;
            }
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                if (!this.a(objectArray)) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.I = new rv_("SwapDelay", new double[]{0.2, 0.4}, 0.0, 1.0, 0.01, "Delay in seconds before swapping item", () -> {
            boolean bl;
            long l = bb ^ 0x4BE424EAE001L;
            long l10 = l ^ 0x7BE3122514BL;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == ce_.Ghost;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.J = new rv_("CloseDelay", new double[]{0.15, 0.3}, 0.0, 1.0, 0.01, "Delay in seconds before closing inventory", () -> {
            mR mR2;
            long l;
            long l10 = l = bb ^ 0x5DE849F4DB79L;
            long l11 = l10 ^ 0x11B25C3C6A33L;
            long l12 = l10 ^ 0x3EB0ECA3CCB9L;
            String string = b8.b();
            try {
                mR2 = this;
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
                Object[] objectArray = new Object[1];
                objectArray[0] = l11;
                if (mR2.a(objectArray) != ce_.Ghost) return false;
            }
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                if (!this.a(objectArray)) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.K = new DoubleOption("RandomDelay", 0.25, 0.0, 1.0, 0.01, "Extra random delay, scaled by mouse delta between two slots", () -> {
            boolean bl;
            long l = bb ^ 0x3B9F737F23B9L;
            long l10 = l ^ 0x77C566B792F3L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == ce_.Ghost;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.L = new BooleanOption("Mainhand", true, "Replenish mainhand");
        this.M = new BooleanOption("Offhand", false, "Replenish offhand", () -> {
            long l = bb ^ 0x20B6DABF8D8BL;
            long l10 = l ^ 0x6CECCF773CC1L;
            String string = b8.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (this.a(objectArray) != ce_.Anarchy) return false;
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
                if (lB.x.m(new Object[0])) return false;
            }
            return true;
        });
        this.N = new BooleanOption("Other", false, "Replenish other hotbar slots");
        this.O = new BooleanOption("Crystals", true, "Replenish crystal stacks");
        this.P = new BooleanOption("Food", true, "Replenish food stacks");
        this.Q = new BooleanOption("XP", true, "Replenish XP stacks");
        this.R = new BooleanOption("Totems", false, "Replenish totems");
        this.S = new BooleanOption("Splash", false, "Replenish splash potions");
        this.T = new BooleanOption("Stackable", true, "Replenish all other stackable stacks");
        this.U = new BooleanOption("UnStackable", false, "Replenish all other unstackable stacks");
        this.V = new BooleanOption("NotMaps", true, "Don't replenish filled maps");
        this.W = new ItemStack[10];
        this.X = false;
        this.Y = false;
        this.Z = false;
        this.aa = null;
        this.ab = new HashMap();
        this.ac = false;
        this.ad = -1;
        this.ae = ItemStack.EMPTY;
        this.af = new ItemStack[10];
        this.ag = new Timer();
        this.ah = true;
        this.ai = null;
        this.aj = 0L;
        this.ak = false;
        this.al = new Timer();
        this.am = new Timer();
        this.an = new Timer();
        this.ao = false;
        this.ap = false;
        this.aq = false;
        this.ar = false;
        this.as = false;
        this.at = false;
        this.au = false;
        this.av = false;
        this.p = true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void k(Object[] objectArray) {
        CallSite callSite;
        block12: {
            long l;
            long l10;
            long l11;
            long l12;
            block13: {
                l12 = (Long)objectArray[0];
                long l13 = l12;
                l11 = l13 ^ 0x52C222949E7CL;
                long l14 = l13 ^ 0x6DC56EF633CEL;
                l10 = l13 ^ 0x6019F4CEF97FL;
                l = l13 ^ 0x407E34D29F58L;
                callSite = StringDecryptor.a("r", (long)-511214563244721464L, (long)l12);
                if (callSite == null) break block12;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l14;
                if (r1.a(objectArray2)) break block13;
                return;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l11;
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = "Module enabled, mode: " + String.valueOf(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-342090226883031746L, (long)l12));
            objectArray4[0] = l;
            StringDecryptor.a("r", (Object)objectArray4, (long)-356731009137953507L, (long)l12);
            this.ak = true;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l10;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-484512210363582152L, (long)l12);
        }
        mR mR2 = this;
        boolean bl = mR.l.gui.screen() != null;
        mR2.Z = bl;
        this.ag.a(new Object[0]);
        this.ah = true;
        this.ai = null;
        this.aj = 0L;
        this.ao = false;
        this.ap = false;
        this.ac = false;
        this.ad = -1;
        this.ae = ItemStack.EMPTY;
        for (int i = 0; i < this.af.length; ++i) {
            this.af[i] = null;
            if (callSite == null) return;
            continue;
        }
        this.ak = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] objectArray) {
        block56: {
            Object object;
            int n;
            ItemStack itemStack;
            CallSite callSite;
            long l;
            long l10;
            block62: {
                CallSite callSite2;
                block59: {
                    block60: {
                        long l11;
                        block61: {
                            block54: {
                                ItemStack itemStack2;
                                block53: {
                                    boolean bl;
                                    block57: {
                                        block51: {
                                            int n10;
                                            block58: {
                                                block52: {
                                                    l10 = (Long)objectArray[0];
                                                    long l12 = l10 = bb ^ l10;
                                                    l = l12 ^ 0x4BE3E6171411L;
                                                    l11 = l12 ^ 0x55BC1A780D78L;
                                                    callSite = StringDecryptor.a("r", (long)8335818273011478913L, (long)l10);
                                                    LocalPlayer localPlayer = mR.l.player;
                                                    if (callSite != null) {
                                                        if (localPlayer == null) {
                                                            return;
                                                        }
                                                        localPlayer = mR.l.player;
                                                    }
                                                    bl = localPlayer.isUsingItem();
                                                    if (callSite == null) break block57;
                                                    try {
                                                        if (!bl) break block51;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    mR mR2 = this;
                                                    LocalPlayer localPlayer2 = mR.l.player;
                                                    if (localPlayer2.getUsedItemHand() != InteractionHand.OFF_HAND) break block52;
                                                    n10 = 0;
                                                    break block58;
                                                }
                                                n10 = mR.l.player.getInventory().getSelectedSlot();
                                            }
                                            mR2.ad = n10;
                                            this.ae = mR.l.player.getUseItem().copy();
                                            this.ac = true;
                                            return;
                                        }
                                        bl = this.ac;
                                    }
                                    if (!bl) {
                                        return;
                                    }
                                    this.ac = false;
                                    itemStack = this.ae;
                                    n = this.ad;
                                    this.ad = -1;
                                    this.ae = ItemStack.EMPTY;
                                    if (n < 0) break block54;
                                    try {
                                        itemStack2 = itemStack;
                                        if (l10 <= 0L || callSite == null) break block53;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    if (itemStack2 == null) break block54;
                                    itemStack2 = itemStack;
                                }
                                object = itemStack2.isEmpty();
                                callSite2 = callSite;
                                if (l10 > 0L) {
                                    if (callSite2 != null) {
                                        try {
                                            if (object != 0) break block54;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        object = itemStack.isStackable();
                                    }
                                    callSite2 = callSite;
                                }
                                if (l10 < 0L) break block59;
                                if (callSite2 == null) break block60;
                                if (object == 0) break block61;
                            }
                            return;
                        }
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = itemStack;
                        objectArray2[0] = l11;
                        object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)8279340158659859033L, (long)l10);
                    }
                    if (l10 <= 0L) break block62;
                    callSite2 = callSite;
                }
                if (callSite2 != null) {
                    if (object == 0) {
                        return;
                    }
                    object = n;
                }
            }
            ItemStack itemStack3 = object == 0 ? mR.l.player.getOffhandItem() : mR.l.player.getInventory().getItem(n);
            int n11 = itemStack3.isEmpty();
            CallSite callSite3 = callSite;
            if (l10 >= 0L) {
                if (callSite3 != null) {
                    block55: {
                        try {
                            if (n11 != 0) break block55;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (itemStack3.getItem() == itemStack.getItem()) break block56;
                    }
                    this.af[n] = itemStack.copy();
                    n11 = n;
                }
                callSite3 = StringDecryptor.a("\u00fd", (Object)itemStack.getItem().getDefaultInstance().getHoverName(), (long)8087874961426314506L, (long)l10);
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mR.b>" + n11 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mR.b>" + (String)((Object)callSite3) + ")";
            objectArray3[0] = l;
            StringDecryptor.a("r", (Object)objectArray3, (long)8090057660678979156L, (long)l10);
        }
    }

    private void c(Object[] objectArray) {
        this.aq = mR.l.options.keyUp.isDown();
        this.ar = mR.l.options.keyDown.isDown();
        this.as = mR.l.options.keyLeft.isDown();
        this.at = mR.l.options.keyRight.isDown();
        this.au = mR.l.options.keySprint.isDown();
        this.av = mR.l.options.keyShift.isDown();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(f3 var1_1) {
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
        Object[] v18 = new Object[0];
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
        Object v39 = null;
        Object[] v4 = new Object[0];
        Object v40 = null;
        Object v41 = null;
        Object v42 = null;
        Object v43 = null;
        Object[] v44 = new Object[0];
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
        Object[] v54 = new Object[0];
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
        Object[] v64 = new Object[0];
        Object[] v65 = new Object[0];
        Object v66 = null;
        Object v67 = null;
        Object v68 = null;
        Object[] v69 = new Object[0];
        Object v7 = null;
        Object[] v70 = new Object[0];
        Object v71 = null;
        Object v72 = null;
        Object v73 = null;
        Object v74 = null;
        Object v75 = null;
        Object v76 = null;
        Object[] v77 = new Object[0];
        Object v8 = null;
        Object[] v9 = new Object[0];
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        Object var18_10 = null;
        Object var19_11 = null;
        Object var20_12 = null;
        Object var21_13 = null;
        Object var22_14 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block124: {
            block123: {
                block121: {
                    block122: {
                        block119: {
                            block120: {
                                block118: {
                                    block117: {
                                        v0 = var2_2 = mR.bb ^ 15768860819997L;
                                        var4_3 = v0 ^ 72625423496023L;
                                        var6_4 = v0 ^ 137482455949029L;
                                        var8_5 = v0 ^ 119914883847645L;
                                        var10_6 = v0 ^ 112141788292326L;
                                        var12_7 = v0 ^ 88723200389747L;
                                        var14_8 = v0 ^ 29738280582384L;
                                        var16_9 = v0 ^ 68821278950552L;
                                        var18_10 = b8.b();
                                        try {
                                            v1 = new Object[1];
                                            v1[0] = var6_4;
                                            if (r1.a(v1) == false) return;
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
                                            v4 = new Object[1];
                                            v4[0] = var4_3;
                                            if (this.a(v4) != ce_.Anarchy) break block117;
                                            return;
                                        }
                                    }
                                    try {
                                        if (var1_1.a(new Object[0])) {
                                            return;
                                        }
                                    }
                                    catch (MatchException v5) {
                                        throw new RuntimeException(v5);
                                    }
                                    if (mR.l.gui.screen() instanceof LevelLoadingScreen) {
                                        return;
                                    }
                                    try {
                                        v6 = this;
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
                                        if (v6.ai != null) break block118;
                                    }
                                    this.ai = new Vec2((float)mR.l.getWindow().getGuiScaledWidth() / 2.0f, (float)mR.l.getWindow().getGuiScaledHeight() / 2.0f);
                                }
                                v9 = new Object[1];
                                v9[0] = var14_8;
                                var19_11 = this.a(v9);
                                try {
                                    if (var19_11 != null) break block119;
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
                                }
                                if (mR.l.gui.screen() instanceof InventoryScreen && this.F.a() == cd_.Await) {
                                    try {
                                        v15 = this.ap;
                                    }
                                    catch (MatchException v16) {
                                        try {
                                            throw new RuntimeException(v16);
                                        }
                                        catch (MatchException v17) {
                                            throw new RuntimeException(v17);
                                        }
                                    }
                                    {
                                        if (!v15) break block120;
                                    }
                                    v18 = new Object[2];
                                    v18[1] = "Await mode: all items replenished, transitioning to user inv";
                                    v18[0] = var12_7;
                                    mR.a(v18);
                                    this.ap = false;
                                }
                            }
                            try {
                                try {
                                    if (mR.l.gui.screen() instanceof InventoryScreen) {
                                    }
                                    // pseudo: GOTO lbl207
                                }
                                catch (MatchException v19) {
                                    throw new RuntimeException(v19);
                                }
                                v20 = new Object[1];
                                v20[0] = var8_5;
                                v21 = this.a(v20);
                            }
                            catch (MatchException v22) {
                                throw new RuntimeException(v22);
                            }
                            try {
                                try {
                                    if (v21 == false) return;
                                }
                                catch (MatchException v23) {
                                    throw new RuntimeException(v23);
                                }
                                v24 = this.ao;
                            }
                            catch (MatchException v25) {
                                throw new RuntimeException(v25);
                            }
                            try {
                                try {
                                    if (v24 == false) return;
                                }
                                catch (MatchException v26) {
                                    throw new RuntimeException(v26);
                                }
                                v27 = new Object[2];
                                v27[1] = this.J.d(new Object[0]) * 1000.0;
                                v27[0] = var16_9;
                                v28 = this.an.a(v27);
                            }
                            catch (MatchException v29) {
                                throw new RuntimeException(v29);
                            }
                            try {
                                try {
                                    if (v28 == false) return;
                                }
                                catch (MatchException v30) {
                                    throw new RuntimeException(v30);
                                }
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
                                mR.l.player.closeContainer();
                                this.J.e(new Object[0]);
                                this.an.a(new Object[0]);
                                this.ao = false;
                            }
                            try {
                                if (this.G.a() == false) return;
                                mR.l.options.keyUp.setDown(this.aq);
                                mR.l.options.keyDown.setDown(this.ar);
                                mR.l.options.keyLeft.setDown(this.as);
                                mR.l.options.keyRight.setDown(this.at);
                                mR.l.options.keySprint.setDown(this.au);
                                mR.l.options.keyShift.setDown(this.av);
                            }
                            catch (MatchException v33) {
                                throw new RuntimeException(v33);
                            }
                            try {
                                return;
lbl207:
                                // 1 sources

                                this.al.a(new Object[0]);
                                return;
                            }
                            catch (MatchException v34) {
                                throw new RuntimeException(v34);
                            }
                        }
                        try {
                            if (mR.l.gui.screen() instanceof InventoryScreen) break block121;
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
                        {
                            if (this.F.a() != cd_.Await) break block122;
                        }
                        this.ap = false;
                    }
                    this.am.a(new Object[0]);
                    try {
                        v38 = new Object[1];
                        v38[0] = var8_5;
                        if (this.a(v38) == false) return;
                    }
                    catch (MatchException v39) {
                        try {
                            throw new RuntimeException(v39);
                        }
                        catch (MatchException v40) {
                            try {
                                throw new RuntimeException(v40);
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
                        }
                    }
                    {
                        if (mR.l.gui.screen() != null) return;
                        v44 = new Object[2];
                        v44[1] = this.H.d(new Object[0]) * 1000.0;
                        v44[0] = var16_9;
                        if (this.al.a(v44) == false) return;
                    }
                    this.ao = true;
                    this.ap = true;
                    this.H.e(new Object[0]);
                    try {
                        if (this.G.a().booleanValue()) {
                            this.c(new Object[0]);
                        }
                    }
                    catch (MatchException v45) {
                        throw new RuntimeException(v45);
                    }
                    try {
                        if (this.F.a() == cd_.Silent) {
                            r2.q = true;
                        }
                    }
                    catch (MatchException v46) {
                        throw new RuntimeException(v46);
                    }
                    ((KeyBindingAccessor)mR.l.options.keyInventory).setClickCount(1);
                    v47 = new Object[2];
                    v47[1] = "Auto opening inv";
                    v47[0] = var12_7;
                    mR.a(v47);
                    return;
                }
                try {
                    v48 = this;
                }
                catch (MatchException v49) {
                    try {
                        throw new RuntimeException(v49);
                    }
                    catch (MatchException v50) {
                        throw new RuntimeException(v50);
                    }
                }
                {
                    if (v48.F.a() != cd_.Await) break block123;
                }
                try {
                    v51 = this.ap;
                }
                catch (MatchException v52) {
                    try {
                        throw new RuntimeException(v52);
                    }
                    catch (MatchException v53) {
                        throw new RuntimeException(v53);
                    }
                }
                {
                    if (v51) break block123;
                }
                this.ap = true;
                v54 = new Object[2];
                v54[1] = "Await mode: inv opened while items need replenishing, marking as replenish inv";
                v54[0] = var12_7;
                mR.a(v54);
            }
            try {
                v55 = mR.l.gui.screen() instanceof InventoryScreen;
            }
            catch (MatchException v56) {
                throw new RuntimeException(v56);
            }
            if (!v55) {
                return;
            }
            try {
                v57 = mR.l.player;
            }
            catch (MatchException v58) {
                try {
                    throw new RuntimeException(v58);
                }
                catch (MatchException v59) {
                    throw new RuntimeException(v59);
                }
            }
            {
                var20_12 = v57 != null ? mR.l.player.inventoryMenu : null;
            }
            try {
                if (var20_12 == null) break block124;
            }
            catch (MatchException v60) {
                throw new RuntimeException(v60);
            }
            try {
                v61 = var20_12.getCarried().isEmpty();
            }
            catch (MatchException v62) {
                try {
                    throw new RuntimeException(v62);
                }
                catch (MatchException v63) {
                    throw new RuntimeException(v63);
                }
            }
            {
                if (v61) break block124;
            }
            v64 = new Object[2];
            v64[1] = "Cursor stack not empty, skipping";
            v64[0] = var12_7;
            mR.a(v64);
            return;
        }
        v65 = new Object[2];
        v65[1] = this.I.d(new Object[0]) * 1000.0;
        v65[0] = var16_9;
        try {
            try {
                if (this.am.a(v65) == false) return;
            }
            catch (MatchException v66) {
                throw new RuntimeException(v66);
            }
            v67 = ((Slot)var19_11.getFirst()).index;
        }
        catch (MatchException v68) {
            throw new RuntimeException(v68);
        }
        try {
            v69 = new Object[2];
            v69[1] = "Found next slot pair: from=" + v67 + " to=" + ((Slot)var19_11.getSecond()).index;
            v69[0] = var12_7;
            mR.a(v69);
            v70 = new Object[3];
            v70[2] = (Slot)var19_11.getFirst();
            v70[1] = var10_6;
            v70[0] = null;
            v71 = tv_.a(v70);
            v72 = v73;
            v74 = v73;
            v75 = this.K.a(new Object[0]) == 0.0 ? 0.0f : (float)ThreadLocalRandom.current().nextDouble(-this.K.a(new Object[0]).doubleValue() * 30.0, this.K.a(new Object[0]) * 30.0);
        }
        catch (MatchException v76) {
            throw new RuntimeException(v76);
        }
        v72(v75, this.K.a(new Object[0]) == 0.0 ? 0.0f : (float)ThreadLocalRandom.current().nextDouble(-this.K.a(new Object[0]).doubleValue() * 30.0, this.K.a(new Object[0]) * 30.0));
        var21_13 = v71.add(v74);
        var22_14 = this.ai.distanceToSqr(var21_13);
        this.ai = var21_13;
        v77 = new Object[2];
        v77[1] = "Swapping slots";
        v77[0] = var12_7;
        mR.a(v77);
        mR.l.gameMode.handleContainerInput(mR.l.player.containerMenu.containerId, ((Slot)var19_11.getFirst()).index, ((Slot)var19_11.getSecond()).index, ContainerInput.SWAP, mR.l.player);
        this.I.e(new Object[0]);
        this.am.a(new Object[0]);
        this.an.a(new Object[0]);
        var1_1.b(new Object[]{true});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PrePlayerTickEvent var1_1) {
        long v0 = 0L;
        Object v1 = null;
        boolean v10 = false;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object[] v2 = new Object[0];
        Object v20 = null;
        Object v21 = null;
        Object[] v22 = new Object[0];
        Object v23 = null;
        Object[] v24 = new Object[0];
        Object[] v25 = new Object[0];
        Object[] v26 = new Object[0];
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object[] v30 = new Object[0];
        Object[] v31 = new Object[0];
        Object[] v32 = new Object[0];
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
        Object v43 = null;
        Object v44 = null;
        Object[] v45 = new Object[0];
        Object[] v46 = new Object[0];
        Object v47 = null;
        Object v48 = null;
        Object v49 = null;
        Object v5 = null;
        Object v50 = null;
        Object[] v51 = new Object[0];
        Object v52 = null;
        Object[] v53 = new Object[0];
        Object v54 = null;
        Object v55 = null;
        Object v56 = null;
        Object v57 = null;
        Object v58 = null;
        Object[] v59 = new Object[0];
        Object v6 = null;
        Object v60 = null;
        Object v61 = null;
        Object[] v62 = new Object[0];
        Object v63 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        Object var20_11 = null;
        Object var21_12 = null;
        Object var22_13 = null;
        Object var22_14 = null;
        Object var23_15 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block90: {
            block89: {
                block88: {
                    block87: {
                        block86: {
                            block85: {
                                block91: {
                                    block84: {
                                        v0 = var2_2 = mR.bb ^ 98486025597890L;
                                        var4_3 = v0 ^ 23950974943880L;
                                        var6_4 = v0 ^ 42963950429579L;
                                        var8_5 = v0 ^ 103007189106391L;
                                        var10_6 = v0 ^ 81739389042249L;
                                        var12_7 = v0 ^ 51272487949868L;
                                        var14_8 = v0 ^ 8197265720236L;
                                        var16_9 = v0 ^ 78790066145345L;
                                        var18_10 = v0 ^ 109432213030749L;
                                        v1 = b8.b();
                                        v2 = new Object[1];
                                        v2[0] = var18_10;
                                        this.b(v2);
                                        var20_11 = v1;
                                        try {
                                            v3 = mR.l.gui.screen();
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
                                            if (v3 == null) break block84;
                                        }
                                        try {
                                            v6 = mR.l.gui.screen() instanceof ChatScreen;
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
                                            if (v6) break block84;
                                        }
                                        try {
                                            if (mR.l.gui.screen() instanceof wo) break block84;
                                        }
                                        catch (MatchException v9) {
                                            throw new RuntimeException(v9);
                                        }
                                        v10 = true;
                                        break block91;
                                    }
                                    v10 = false;
                                }
                                var21_12 = v10;
                                try {
                                    v11 = var21_12;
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
                                {
                                    if (v11) { /* pseudo: GOTO lbl145 */ }
                                    v15 = this.Z;
                                }
                                try {
                                    if (v15) {
                                    }
                                    // pseudo: GOTO lbl145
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
                                            try {
                                                throw new RuntimeException(v18);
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
                                        }
                                    }
                                }
                                {
                                    v22 = new Object[1];
                                    v22[0] = var4_3;
                                    if (this.a(v22) != ce_.Ghost) break block85;
                                }
                                v23 = this;
                                if (!v23.ap) break block85;
                                v24 = new Object[2];
                                v24[1] = "Screen closed after replenish inv, skipping fillItems";
                                v24[0] = var14_8;
                                mR.a(v24);
                                this.ap = false;
                                break block86;
                            }
                            v25 = new Object[2];
                            v25[1] = "Screen closed, filling items";
                            v25[0] = var14_8;
                            mR.a(v25);
                            try {
                                v26 = new Object[1];
                                v26[0] = var6_4;
                                this.x(v26);
                                break block86;
lbl145:
                                // 2 sources

                                v27 = this;
                            }
                            catch (MatchException v28) {
                                throw new RuntimeException(v28);
                            }
                            try {
                                if (v27.aa == null) break block86;
                            }
                            catch (MatchException v29) {
                                throw new RuntimeException(v29);
                            }
                            v30 = new Object[2];
                            v30[1] = "Inventory packet received, filling items from packet";
                            v30[0] = var14_8;
                            mR.a(v30);
                            var22_13 = this.aa;
                            this.aa = null;
                            v31 = new Object[2];
                            v31[1] = var22_13;
                            v31[0] = var10_6;
                            this.y(v31);
                        }
                        this.Z = var21_12;
                        try {
                            v32 = new Object[1];
                            v32[0] = var4_3;
                            if (this.a(v32) == ce_.Ghost) {
                                return;
                            }
                        }
                        catch (MatchException v33) {
                            throw new RuntimeException(v33);
                        }
                        try {
                            v34 = mR.l.player.containerMenu.getItems().size();
                        }
                        catch (MatchException v35) {
                            try {
                                throw new RuntimeException(v35);
                            }
                            catch (MatchException v36) {
                                throw new RuntimeException(v36);
                            }
                        }
                        {
                            if (v34 != 46) return;
                        }
                        v37 = var21_12;
                        try {
                            if (v37) {
                                return;
                            }
                        }
                        catch (MatchException v38) {
                            throw new RuntimeException(v38);
                        }
                        this.X = false;
                        this.Y = false;
                        try {
                            if (!this.L.a().booleanValue()) break block87;
                        }
                        catch (MatchException v39) {
                            throw new RuntimeException(v39);
                        }
                        var22_13 = mR.l.player.getMainHandItem();
                        v40 = new Object[2];
                        v40[1] = "Checking mainhand slot " + mR.l.player.getInventory().getSelectedSlot();
                        v40[0] = var14_8;
                        mR.a(v40);
                        v41 = new Object[3];
                        v41[2] = var8_5;
                        v41[1] = var22_13;
                        v41[0] = mR.l.player.getInventory().getSelectedSlot();
                        this.d(v41);
                    }
                    try {
                        try {
                            if (!this.M.a().booleanValue()) break block88;
                        }
                        catch (MatchException v42) {
                            throw new RuntimeException(v42);
                        }
                    }
                    catch (MatchException v43) {
                        try {
                            throw new RuntimeException(v43);
                        }
                        catch (MatchException v44) {
                            throw new RuntimeException(v44);
                        }
                    }
                    {
                        // pseudo: if (lB.x.m((Object[])new Object[0])) goto lbl272
                    }
                    // 1 sources

                    {
                        var22_13 = mR.l.player.getOffhandItem();
                        v45 = new Object[2];
                        v45[1] = "Checking offhand slot";
                        v45[0] = var14_8;
                        mR.a(v45);
                        v46 = new Object[3];
                        v46[2] = var8_5;
                        v46[1] = var22_13;
                        v46[0] = 45;
                        this.d(v46);
                    }
                }
                try {
                    if (!this.N.a().booleanValue()) break block89;
                }
                catch (MatchException v47) {
                    throw new RuntimeException(v47);
                }
                for (var22_14 = 0; var22_14 < 9; ++var22_14) {
                    try {
                        v48 = var22_14;
                    }
                    catch (MatchException v49) {
                        try {
                            throw new RuntimeException(v49);
                        }
                        catch (MatchException v50) {
                            throw new RuntimeException(v50);
                        }
                    }
                    {
                        if (v48 == mR.l.player.getInventory().getSelectedSlot()) continue;
                    }
                    var23_15 = mR.l.player.getInventory().getItem(var22_14);
                    v51 = new Object[3];
                    v51[2] = var8_5;
                    v51[1] = var23_15;
                    v51[0] = var22_14;
                    this.d(v51);
                }
            }
            try {
                try {
                    if (!this.Y) break block90;
                }
                catch (MatchException v52) {
                    throw new RuntimeException(v52);
                }
                v53 = new Object[1];
                v53[0] = var16_9;
                this.f(v53);
                this.Y = false;
            }
            catch (MatchException v54) {
                throw new RuntimeException(v54);
            }
        }
        try {
            try {
                if (this.X == false) return;
            }
            catch (MatchException v55) {
                throw new RuntimeException(v55);
            }
            v56 = lg_.x.M.a();
        }
        catch (MatchException v57) {
            throw new RuntimeException(v57);
        }
        try {
            try {
                if (v56 == false) return;
            }
            catch (MatchException v58) {
                throw new RuntimeException(v58);
            }
            v59 = new Object[1];
            v59[0] = var12_7;
            v60 = ts_.a(v59);
        }
        catch (MatchException v61) {
            throw new RuntimeException(v61);
        }
        try {
            if (v60 != false) return;
            v62 = new Object[2];
            v62[1] = "Closing inventory screen";
            v62[0] = var14_8;
            mR.a(v62);
            mR.l.player.connection.send(new ServerboundContainerClosePacket(0));
            return;
        }
        catch (MatchException v63) {
            throw new RuntimeException(v63);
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
        Packet packet;
        long l = bb ^ 0x180B77DAD57DL;
        Packet packet2 = fV2.c;
        String string = b8.b();
        try {
            packet = packet2;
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
            if (!(packet instanceof ClientboundContainerSetContentPacket)) return;
        }
        ClientboundContainerSetContentPacket clientboundContainerSetContentPacket = (ClientboundContainerSetContentPacket)packet2;
        try {
            if (clientboundContainerSetContentPacket.containerId() != 0) return;
            this.aa = clientboundContainerSetContentPacket;
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * Exception decompiling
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
        Object[] v12 = new Object[0];
        Object[] v13 = new Object[0];
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object[] v23 = new Object[0];
        Object[] v24 = new Object[0];
        Object v25 = null;
        Object v26 = null;
        Object[] v27 = new Object[0];
        Object[] v28 = new Object[0];
        Object[] v29 = new Object[0];
        Object[] v3 = new Object[0];
        Object[] v30 = new Object[0];
        Object[] v31 = new Object[0];
        Object v32 = null;
        Object v33 = null;
        Object[] v34 = new Object[0];
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object v39 = null;
        Object[] v4 = new Object[0];
        boolean v42 = false;
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object[] v47 = new Object[0];
        Object[] v48 = new Object[0];
        Object[] v49 = new Object[0];
        Object[] v5 = new Object[0];
        Object[] v50 = new Object[0];
        Object[] v51 = new Object[0];
        Object[] v52 = new Object[0];
        Object[] v53 = new Object[0];
        Object[] v54 = new Object[0];
        Object[] v55 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        long var10_7 = 0L;
        long var12_8 = 0L;
        long var14_9 = 0L;
        long var16_10 = 0L;
        long var18_11 = 0L;
        long var20_12 = 0L;
        Object var22_13 = null;
        Object var23_14 = null;
        Object var24_15 = null;
        Object var25_16 = null;
        Object var26_17 = null;
        Object var26_18 = null;
        Object var27_19 = null;
        Object var2_3 = null;
        Object var3_2 = null;
        long var4_4 = 0L;
        long var6_5 = 0L;
        long var8_6 = 0L;
        block97: {
            block96: {
                block93: {
                    block99: {
                        block100: {
                            block95: {
                                block94: {
                                    block92: {
                                        block98: {
                                            block91: {
                                                block90: {
                                                    var3_2 = (Integer)var1_1[0];
                                                    var2_3 = (ItemStack)var1_1[1];
                                                    var4_4 = (Long)var1_1[2];
                                                    v0 = var4_4 = mR.bb ^ var4_4;
                                                    var6_5 = v0 ^ 72257855262973L;
                                                    var8_6 = v0 ^ 53471177918154L;
                                                    var10_7 = v0 ^ 129518779116955L;
                                                    var12_8 = v0 ^ 138001904329430L;
                                                    var14_9 = v0 ^ 44501197562539L;
                                                    var16_10 = v0 ^ 118283613058290L;
                                                    var18_11 = v0 ^ 77669411644854L;
                                                    var20_12 = v0 ^ 64370669844266L;
                                                    var22_13 = StringDecryptor.a("r", (long)5342668449645201419L, (long)var4_4);
                                                    try {
                                                        if (var3_2 != -1) break block90;
                                                    }
                                                    catch (MatchException v1) {
                                                        throw v1;
                                                    }
                                                    catch (MatchException v2) {
                                                        throw v2;
                                                    }
                                                    v3 = new Object[2];
                                                    v3[1] = "Slot is -1, skipping";
                                                    v3[0] = var10_7;
                                                    StringDecryptor.a("r", (Object)v3, (long)5318635420286158814L, (long)var4_4);
                                                    return;
                                                }
                                                v4 = new Object[2];
                                                v4[1] = var12_8;
                                                v4[0] = var3_2;
                                                if (tB.m(v4)) {
                                                    v5 = new Object[2];
                                                    v5[1] = "Slot " + var3_2 + " is locked, skipping";
                                                    v5[0] = var10_7;
                                                    StringDecryptor.a("r", (Object)v5, (long)5318635420286158814L, (long)var4_4);
                                                    return;
                                                }
                                                try {
                                                    if (var3_2 != 45) break block91;
                                                }
                                                catch (MatchException v6) {
                                                    throw v6;
                                                }
                                                catch (MatchException v7) {
                                                    throw v7;
                                                }
                                                v8 = 45;
                                                break block98;
                                            }
                                            v8 = 36 + var3_2;
                                        }
                                        var23_14 = v8;
                                        v9 = new Object[2];
                                        v9[1] = var6_5;
                                        v9[0] = var23_14;
                                        try {
                                            if (!tB.b(v9)) break block92;
                                        }
                                        catch (MatchException v10) {
                                            throw v10;
                                        }
                                        catch (MatchException v11) {
                                            throw v11;
                                        }
                                        v12 = new Object[2];
                                        v12[1] = "Slot " + var3_2 + " is expected (alt swap), skipping";
                                        v12[0] = var10_7;
                                        StringDecryptor.a("r", (Object)v12, (long)5318635420286158814L, (long)var4_4);
                                        return;
                                    }
                                    if (System.currentTimeMillis() - this.ab.getOrDefault(var3_2, 0L) < mR.mb) {
                                        v13 = new Object[2];
                                        v13[1] = "Slot " + var3_2 + " was replenished recently, skipping";
                                        v13[0] = var10_7;
                                        StringDecryptor.a("r", (Object)v13, (long)5318635420286158814L, (long)var4_4);
                                        return;
                                    }
                                    var24_15 = var3_2 == 45 ? 9 : var3_2;
                                    var25_16 = this.af[var24_15];
                                    try {
                                        if (var25_16 == null) break block93;
                                    }
                                    catch (MatchException v14) {
                                        throw v14;
                                    }
                                    catch (MatchException v15) {
                                        throw v15;
                                    }
                                    v16 = var2_3.isEmpty();
                                    if (v16) break block94;
                                    if (var2_3.getItem() != var25_16.getItem()) break block94;
                                    this.af[var24_15] = null;
                                    break block93;
                                }
                                try {
                                    v20 = this;
                                }
                                catch (MatchException v21) {
                                    throw v21;
                                }
                                catch (MatchException v22) {
                                    throw v22;
                                }
                                v23 = new Object[2];
                                v23[1] = var25_16;
                                v23[0] = var16_10;
                                if (StringDecryptor.a("\u00fd", (Object)v20, (Object)v23, (long)5434752017095011283L, (long)var4_4) == false) break block99;
                                v24 = new Object[5];
                                v24[4] = true;
                                v24[3] = 1;
                                v24[2] = var3_2;
                                v24[1] = var25_16;
                                v24[0] = var14_9;
                                var26_17 = StringDecryptor.a("\u00fd", (Object)this, (Object)v24, (long)5234700907835999890L, (long)var4_4);
                                try {
                                    if (var26_17 == -1) break block95;
                                }
                                catch (MatchException v25) {
                                    throw v25;
                                }
                                catch (MatchException v26) {
                                    throw v26;
                                }
                                v27 = new Object[2];
                                v27[1] = "Restoring consumed unstackable " + (String)StringDecryptor.a("\u00fd", (Object)var25_16.getItem().getDefaultInstance().getHoverName(), (long)5311953176307584128L, (long)var4_4) + " in slot " + var3_2;
                                v27[0] = var10_7;
                                StringDecryptor.a("r", (Object)v27, (long)5318635420286158814L, (long)var4_4);
                                v28 = new Object[4];
                                v28[3] = var18_11;
                                v28[2] = true;
                                v28[1] = (int)var26_17;
                                v28[0] = var3_2;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)v28, (long)5408600489125480496L, (long)var4_4);
                                break block100;
                            }
                            v29 = new Object[2];
                            v29[1] = "No replacement for consumed unstackable in slot " + var3_2 + ", clearing";
                            v29[0] = var10_7;
                            StringDecryptor.a("r", (Object)v29, (long)5318635420286158814L, (long)var4_4);
                        }
                        this.af[var24_15] = null;
                        return;
                    }
                    this.af[var24_15] = null;
                }
                v30 = new Object[2];
                v30[1] = var3_2;
                v30[0] = var8_6;
                var26_18 = StringDecryptor.a("\u00fd", (Object)this, (Object)v30, (long)5309536932376087324L, (long)var4_4);
                v31 = new Object[2];
                v31[1] = var26_18;
                v31[0] = var16_10;
                try {
                    if (StringDecryptor.a("\u00fd", (Object)this, (Object)v31, (long)5434752017095011283L, (long)var4_4) != false) break block96;
                }
                catch (MatchException v32) {
                    throw v32;
                }
                catch (MatchException v33) {
                    throw v33;
                }
                v34 = new Object[2];
                v34[1] = "Slot " + var3_2 + " should not be replenished (item: " + (String)StringDecryptor.a("\u00fd", (Object)var26_18.getItem().getDefaultInstance().getHoverName(), (long)5311953176307584128L, (long)var4_4) + ")";
                v34[0] = var10_7;
                StringDecryptor.a("r", (Object)v34, (long)5318635420286158814L, (long)var4_4);
                return;
            }
            if (!var2_3.isStackable()) break block97;
            try {
                v35 = var2_3.isEmpty();
            }
            catch (MatchException v36) {
                throw v36;
            }
            catch (MatchException v37) {
                throw v37;
            }
            if (v35) break block97;
            v39 = var26_18;
            if (!v39.isEmpty()) {
            }
            // pseudo: GOTO lbl_1000
            if (var2_3.getItem() == var26_18.getItem()) {
                v42 = true;
            } else lbl_1000:
            // 2 sources

            {
                v42 = false;
            }
            var27_19 = v42;
            try {
                if (var27_19 == false) return;
            }
            catch (MatchException v43) {
                throw v43;
            }
            catch (MatchException v44) {
                throw v44;
            }
            v45 = var2_3;
            if (v45.getCount() > Math.min(var2_3.getItem().getDefaultMaxStackSize() - 1, this.E.a(new Object[0]))) return;
            v47 = new Object[2];
            v47[1] = "Replenishing stackable item " + (String)StringDecryptor.a("\u00fd", (Object)var2_3.getItem().getDefaultInstance().getHoverName(), (long)5311953176307584128L, (long)var4_4) + " in slot " + var3_2;
            v47[0] = var10_7;
            StringDecryptor.a("r", (Object)v47, (long)5318635420286158814L, (long)var4_4);
            v48 = new Object[4];
            v48[3] = var20_12;
            v48[2] = Math.min(var2_3.getItem().getDefaultMaxStackSize() - 1, this.E.a(new Object[0])) - var2_3.getCount() + 1;
            v48[1] = var3_2;
            v48[0] = var2_3;
            v49 = new Object[4];
            v49[3] = var18_11;
            v49[2] = false;
            v49[1] = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)v48, (long)5247565848229023773L, (long)var4_4);
            v49[0] = var3_2;
            StringDecryptor.a("\u00fd", (Object)this, (Object)v49, (long)5408600489125480496L, (long)var4_4);
            return;
        }
        if (var2_3.isEmpty() == false) return;
        if (var26_18.isEmpty() != false) return;
        if (var26_18.isStackable()) {
            v50 = new Object[2];
            v50[1] = "Replenishing empty slot " + var3_2 + " with stackable item " + (String)StringDecryptor.a("\u00fd", (Object)var26_18.getItem().getDefaultInstance().getHoverName(), (long)5311953176307584128L, (long)var4_4);
            v50[0] = var10_7;
            StringDecryptor.a("r", (Object)v50, (long)5318635420286158814L, (long)var4_4);
            v51 = new Object[5];
            v51[4] = true;
            v51[3] = Math.min(var2_3.getItem().getDefaultMaxStackSize() - 1, this.E.a(new Object[0])) - var2_3.getCount() + 1;
            v51[2] = var3_2;
            v51[1] = var26_18;
            v51[0] = var14_9;
            v52 = new Object[4];
            v52[3] = var18_11;
            v52[2] = true;
            v52[1] = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)v51, (long)5234700907835999890L, (long)var4_4);
            v52[0] = var3_2;
            StringDecryptor.a("\u00fd", (Object)this, (Object)v52, (long)5408600489125480496L, (long)var4_4);
            return;
        }
        v53 = new Object[2];
        v53[1] = "Replenishing empty slot " + var3_2 + " with unstackable item " + (String)StringDecryptor.a("\u00fd", (Object)var26_18.getItem().getDefaultInstance().getHoverName(), (long)5311953176307584128L, (long)var4_4);
        v53[0] = var10_7;
        StringDecryptor.a("r", (Object)v53, (long)5318635420286158814L, (long)var4_4);
        v54 = new Object[5];
        v54[4] = true;
        v54[3] = 1;
        v54[2] = var3_2;
        v54[1] = var26_18;
        v54[0] = var14_9;
        v55 = new Object[4];
        v55[3] = var18_11;
        v55[2] = true;
        v55[1] = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)v54, (long)5234700907835999890L, (long)var4_4);
        v55[0] = var3_2;
        StringDecryptor.a("\u00fd", (Object)this, (Object)v55, (long)5408600489125480496L, (long)var4_4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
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
    private void e(Object[] objectArray) {
        block37: {
            long l;
            long l10;
            block38: {
                LocalPlayer localPlayer;
                block39: {
                    int n;
                    block40: {
                        CallSite callSite;
                        CallSite callSite2;
                        block35: {
                            block36: {
                                l10 = (Long)objectArray[0];
                                l = (l10 = bb ^ l10) ^ 0x51867AC517E9L;
                                this.Y = true;
                                callSite2 = StringDecryptor.a("r", (long)8094900271380771449L, (long)l10);
                                n = ((ClientPlayerEntityAccessor)((Object)mR.l.player)).getLastSprinting();
                                if (callSite2 != null) {
                                    block33: {
                                        try {
                                            if (n == 0) break block33;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        mR.l.player.connection.send(new ServerboundPlayerCommandPacket(mR.l.player, ServerboundPlayerCommandPacket.Action.STOP_SPRINTING));
                                        ((ClientPlayerEntityAccessor)((Object)mR.l.player)).setLastSprinting(false);
                                        Object[] objectArray2 = new Object[2];
                                        objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mR.e>";
                                        objectArray2[0] = l;
                                        StringDecryptor.a("r", (Object)objectArray2, (long)8340018836503838124L, (long)l10);
                                    }
                                    n = this.C.a().booleanValue();
                                }
                                if (callSite2 != null) {
                                    block34: {
                                        try {
                                            if (n == 0) break block34;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        n = mR.l.player.isUsingItem() ? 1 : 0;
                                        callSite = callSite2;
                                        if (l10 <= 0L) break block35;
                                        if (callSite == null) break block36;
                                        if (n == 0) break block34;
                                        mR.l.player.connection.send(new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.RELEASE_USE_ITEM, BlockPos.ZERO, Direction.DOWN));
                                        mR.l.player.releaseUsingItem();
                                        Object[] objectArray3 = new Object[2];
                                        objectArray3[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mR.e>";
                                        objectArray3[0] = l;
                                        StringDecryptor.a("r", (Object)objectArray3, (long)8340018836503838124L, (long)l10);
                                    }
                                    n = this.B.a().booleanValue() ? 1 : 0;
                                }
                            }
                            if (l10 < 0L) break block40;
                            callSite = callSite2;
                        }
                        if (callSite != null) {
                            try {
                                if (n == 0) break block37;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (l10 < 0L) break block38;
                            localPlayer = mR.l.player;
                            if (callSite2 == null) break block39;
                            double d = localPlayer.getDeltaMovement().length() - 0.0;
                            n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                        }
                    }
                    if (n <= 0) break block37;
                    localPlayer = mR.l.player;
                }
                localPlayer.connection.send(new ServerboundMovePlayerPacket.Pos(mR.l.player.getX(), mR.l.player.getY(), mR.l.player.getZ(), mR.l.player.onGround(), mR.l.player.horizontalCollision));
            }
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mR.e>";
            objectArray4[0] = l;
            StringDecryptor.a("r", (Object)objectArray4, (long)8340018836503838124L, (long)l10);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void f(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            long l10 = (l = bb ^ l) ^ 0x6FCC77DFDB0DL;
            CallSite callSite = StringDecryptor.a("r", (long)-4849564661386314083L, (long)l);
            if (callSite != null) {
                try {
                    if (!this.D.a().booleanValue()) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                mR.l.player.resetAttackStrengthTicker();
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mR.f>";
            objectArray2[0] = l10;
            StringDecryptor.a("r", (Object)objectArray2, (long)-4658537601446547128L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void g(Object[] objectArray) {
        int n;
        block34: {
            long l;
            long l10;
            long l11;
            long l12;
            int n10;
            block32: {
                int n11;
                int n12;
                block33: {
                    block31: {
                        int n13;
                        long l13;
                        boolean bl;
                        block30: {
                            long l14;
                            block29: {
                                block28: {
                                    n = (Integer)objectArray[0];
                                    n10 = (Integer)objectArray[1];
                                    bl = (Boolean)objectArray[2];
                                    l12 = (Long)objectArray[3];
                                    long l15 = l12 = bb ^ l12;
                                    l14 = l15 ^ 0x62EE5BA7DFC4L;
                                    l11 = l15 ^ 0x29D29B17540CL;
                                    l13 = l15 ^ 0x1B1AE7919F7AL;
                                    l10 = l15 ^ 0x1C78784618CDL;
                                    l = l15 ^ 0x720655CBB258L;
                                    CallSite callSite = StringDecryptor.a("r", (long)9183562115940498781L, (long)l12);
                                    try {
                                        if (n == -1) break block28;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    int n14 = n10;
                                    int n15 = -1;
                                    if (n14 != n15) break block29;
                                }
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = "Invalid slot pair: to=" + n + ", from=" + n10;
                                objectArray2[0] = l10;
                                StringDecryptor.a("r", (Object)objectArray2, (long)8978487775441695368L, (long)l12);
                                return;
                            }
                            if (mR.l.gameMode == null) {
                                Object[] objectArray3 = new Object[2];
                                objectArray3[1] = "InteractionManager is null";
                                objectArray3[0] = l10;
                                StringDecryptor.a("r", (Object)objectArray3, (long)8978487775441695368L, (long)l12);
                                return;
                            }
                            try {
                                if (this.Y) break block30;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray4 = new Object[1];
                            objectArray4[0] = l14;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)8946470788205896806L, (long)l12);
                        }
                        Object[] objectArray5 = new Object[1];
                        objectArray5[0] = l13;
                        StringDecryptor.a("\u00fd", (Object)lt_.x, (Object)objectArray5, (long)8948758967132032047L, (long)l12);
                        if (!bl) break block32;
                        try {
                            n13 = n;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (n13 != 45) break block31;
                        n12 = 40;
                        break block33;
                    }
                    n12 = n;
                }
                int n16 = n11 = n12;
                int n17 = n;
                int n18 = n10;
                Object[] objectArray6 = new Object[2];
                objectArray6[1] = "Swapping slot " + n18 + " to " + n17 + " (button " + n16 + ")";
                objectArray6[0] = l10;
                StringDecryptor.a("r", (Object)objectArray6, (long)8978487775441695368L, (long)l12);
                mR.l.gameMode.handleContainerInput(mR.l.player.containerMenu.containerId, n10, n11, ContainerInput.SWAP, mR.l.player);
                break block34;
            }
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = "Moving items from slot " + n10 + " to " + n;
            objectArray7[0] = l10;
            StringDecryptor.a("r", (Object)objectArray7, (long)8978487775441695368L, (long)l12);
            Object[] objectArray8 = new Object[2];
            objectArray8[1] = n10;
            objectArray8[0] = l;
            Object[] objectArray9 = new Object[2];
            objectArray9[1] = n;
            objectArray9[0] = l11;
            tt_.a(new Object[0]).b(objectArray8).b(objectArray9);
        }
        this.ab.put(n, System.currentTimeMillis());
        this.X = true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void x(Object[] objectArray) {
        block8: {
            long l = (Long)objectArray[0];
            long l10 = l = bb ^ l;
            long l11 = l10 ^ 0x6D820ABC0927L;
            long l12 = l10 ^ 0xF779938B6C7L;
            long l13 = l10 ^ 0x73F7B96F98AL;
            CallSite callSite = StringDecryptor.a("r", (long)-3352786876072160425L, (long)l);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = "Filling items array";
            objectArray2[0] = l12;
            StringDecryptor.a("r", (Object)objectArray2, (long)-3273013018717512574L, (long)l);
            CallSite callSite2 = callSite;
            for (int i = 0; i < 9; ++i) {
                boolean bl;
                if (callSite2 == null) break block8;
                try {
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l13;
                    objectArray3[0] = i;
                    bl = tB.m(objectArray3);
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (bl) {
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = "Slot " + i + " is locked, skipping fillItems";
                    objectArray4[0] = l12;
                    StringDecryptor.a("r", (Object)objectArray4, (long)-3273013018717512574L, (long)l);
                    continue;
                }
                Object[] objectArray5 = new Object[3];
                objectArray5[2] = l11;
                objectArray5[1] = mR.l.player.getInventory().getItem(i);
                objectArray5[0] = i;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-3215977704931266345L, (long)l);
            }
            Object[] objectArray6 = new Object[3];
            objectArray6[2] = l11;
            objectArray6[1] = mR.l.player.getOffhandItem();
            objectArray6[0] = 45;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)-3215977704931266345L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void y(Object[] objectArray) {
        long l = (Long)objectArray[0];
        ClientboundContainerSetContentPacket clientboundContainerSetContentPacket = (ClientboundContainerSetContentPacket)objectArray[1];
        long l10 = l = bb ^ l;
        long l11 = l10 ^ 0x564F821E9063L;
        long l12 = l10 ^ 0xC6368392E5L;
        long l13 = l10 ^ 0x6233A5072D05L;
        long l14 = l10 ^ 0x6A7B47A96248L;
        CallSite callSite = StringDecryptor.a("r", (long)5384879489872234645L, (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = "Filling items from packet (expected-slot filtering)";
        objectArray2[0] = l13;
        StringDecryptor.a("r", (Object)objectArray2, (long)5283145967311423296L, (long)l);
        CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)clientboundContainerSetContentPacket, (long)5384559287634047409L, (long)l);
        CallSite callSite3 = callSite;
        for (int i = 0; i < 9; ++i) {
            int n;
            block21: {
                block20: {
                    n = 36 + i;
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l11;
                    objectArray3[0] = n;
                    try {
                        if (tB.b(objectArray3)) break block20;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = l14;
                    objectArray4[0] = i;
                    boolean bl = tB.m(objectArray4);
                    if (!bl) break block21;
                }
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = "Slot " + i + " is expected/locked (alt swap), skipping packet fill";
                objectArray5[0] = l13;
                StringDecryptor.a("r", (Object)objectArray5, (long)5283145967311423296L, (long)l);
                continue;
            }
            if (n < callSite2.size()) {
                Object[] objectArray6 = new Object[3];
                objectArray6[2] = l12;
                objectArray6[1] = (ItemStack)callSite2.get(n);
                objectArray6[0] = i;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)5232303246952983317L, (long)l);
                continue;
            }
            Object[] objectArray7 = new Object[3];
            objectArray7[2] = l12;
            objectArray7[1] = mR.l.player.getInventory().getItem(i);
            objectArray7[0] = i;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)5232303246952983317L, (long)l);
        }
        if (45 < callSite2.size()) {
            Object[] objectArray8 = new Object[3];
            objectArray8[2] = l12;
            objectArray8[1] = (ItemStack)callSite2.get(45);
            objectArray8[0] = 45;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)5232303246952983317L, (long)l);
            return;
        }
        Object[] objectArray9 = new Object[3];
        objectArray9[2] = l12;
        objectArray9[1] = mR.l.player.getOffhandItem();
        objectArray9[0] = 45;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray9, (long)5232303246952983317L, (long)l);
    }

    private void z(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = bb ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)5187455876893574610L, (long)l);
        if (this.W[0] == null) {
            for (int i = 0; i < this.W.length; ++i) {
                this.W[i] = new ItemStack(Items.AIR);
                if (callSite != null) continue;
            }
        }
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void A(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        ItemStack itemStack = (ItemStack)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = l = bb ^ l;
        long l11 = l10 ^ 0x5F59DCE66E24L;
        long l12 = l10 ^ 0x643928DD9FA2L;
        CallSite callSite = StringDecryptor.a("r", (long)630434179573107344L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)661464105974796985L, (long)l);
        CallSite callSite2 = callSite;
        int n10 = n;
        int n11 = 0;
        if (callSite2 != null) {
            if (n10 == n11) {
                n = 0;
            }
            n10 = n;
            n11 = 0;
        }
        if (n10 > n11) {
            return;
        }
        mR mR2 = this;
        if (callSite2 != null) {
            block30: {
                try {
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l11;
                    if (StringDecryptor.a("\u00fd", (Object)mR2, (Object)objectArray3, (long)799577344274857318L, (long)l) != ce_.Ghost) break block30;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                ItemStack itemStack2 = itemStack;
                if (!itemStack2.isEmpty()) break block30;
                mR mR3 = this;
                if (!mR3.ak) {
                    return;
                }
            }
            mR2 = this;
        }
        ItemStack itemStack3 = mR2.W[n];
        ItemStackAccessor itemStackAccessor = (ItemStackAccessor)((Object)itemStack3);
        Holder<Item> holder = itemStack.typeHolder();
        if (l >= 0L) {
            itemStackAccessor.setItem(holder);
            itemStack3.setCount(itemStack.getCount());
            itemStack3.applyComponents(itemStack.getComponents());
            ItemStack itemStack4 = itemStack;
            if (callSite2 != null) {
                try {
                    if (!itemStack4.isEmpty()) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                itemStack4 = itemStack3;
            }
            itemStackAccessor = (ItemStackAccessor)((Object)itemStack4);
            holder = BuiltInRegistries.ITEM.wrapAsHolder(Items.AIR);
        }
        itemStackAccessor.setItem(holder);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        bb = 51747261567200L;
        fb = new HashMap(13);
        long l = bb ^ 0x775C85B3EF9EL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -5960546607074960938L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                mb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new mR();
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

