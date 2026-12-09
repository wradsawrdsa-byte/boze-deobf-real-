/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.common.primitives.Shorts;
import com.google.common.primitives.SignedBytes;
import dev.boze.client.BooleanOption;
import dev.boze.client.ChatUtility;
import dev.boze.client.FloatOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.V;
import dev.boze.client.W;
import dev.boze.client.X;
import dev.boze.client.Y;
import dev.boze.client.Z;
import dev.boze.client.aa_;
import dev.boze.client.ab_;
import dev.boze.client.ac_;
import dev.boze.client.dJ;
import dev.boze.client.dR;
import dev.boze.client.dv_;
import dev.boze.client.f0;
import dev.boze.client.f1;
import dev.boze.client.f3;
import dev.boze.client.fV;
import dev.boze.client.gD;
import dev.boze.client.lK;
import dev.boze.client.lc_;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixin.EntityStatusS2CPacketAccessor;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.mixin.ScreenHandlerAccessor;
import dev.boze.client.nl_;
import dev.boze.client.no_;
import dev.boze.client.od_;
import dev.boze.client.oz_;
import dev.boze.client.r1;
import dev.boze.client.r2;
import dev.boze.client.rI;
import dev.boze.client.rP;
import dev.boze.client.rv_;
import dev.boze.client.sL;
import dev.boze.client.sO;
import dev.boze.client.sP;
import dev.boze.client.s_;
import dev.boze.client.tB;
import dev.boze.client.tl_;
import dev.boze.client.tr_;
import dev.boze.client.tw_;
import dev.boze.client.un_;
import dev.boze.client.uq_;
import dev.boze.client.v__;
import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.HashedStack;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lB
extends Module {
    public static lB x;
    public static boolean y;
    private final BooleanOption z;
    private final ModeOption A;
    private final ModeOption B;
    private final BooleanOption C;
    private final rv_ D;
    private final rv_ E;
    private final rv_ F;
    private final BooleanOption G;
    private final BooleanOption H;
    public final ModeOption I;
    private final rP J;
    private final BooleanOption K;
    private final BooleanOption L;
    private final BooleanOption M;
    private final FloatOption N;
    private final ModeOption O;
    private final BooleanOption P;
    private final BooleanOption Q;
    private final BooleanOption R;
    private final ModeOption S;
    private final BooleanOption T;
    private final BooleanOption U;
    private final BooleanOption V;
    private final BooleanOption W;
    private final ModeOption X;
    private final BooleanOption Y;
    private final rI Z;
    private final rI aa;
    private final rI ab;
    private final rI ac;
    private final rI ad;
    private final BooleanOption ae;
    private final ModeOption af;
    private final ModeOption ag;
    private final Timer ah;
    public Item ai;
    public int aj;
    private boolean ak;
    private boolean al;
    private Item am;
    private tl_ an;
    private int ao;
    private final Timer ap;
    private final Timer aq;
    private final Timer ar;
    private boolean as;
    private boolean at;
    private boolean au;
    private boolean av;
    private boolean aw;
    private boolean ax;
    private boolean ay;
    private ClientboundContainerSetSlotPacket az;
    private final Timer aA;
    private static final long bb;
    private static final Map fb;
    private static final long mb;

    /*
     * Unable to fully structure code
     */
    private static void a(Object[] var0) {
        Object v0 = null;
        Object v1 = null;
        Object[] v3 = new Object[0];
        String var1_2 = null;
        long var2_1 = 0L;
        long var4_3 = 0L;
        Object var6_4 = null;
        Object var7_5 = null;
        block7: {
            block6: {
                var2_1 = (Long)var0[0];
                var1_2 = (String)var0[1];
                var4_3 = (var2_1 = lB.bb ^ var2_1) ^ 16137352199875L;
                var6_4 = StringDecryptor.a("r", (long)-2739441068763647061L, (long)var2_1);
                if (lB.l.player == null) break block6;
                {
                    if (true) { // pseudo catch (Exception v0)
                        throw v0;
                    }
                }
                v1 = lB.y;
                if (var6_4 != null) { /* pseudo: GOTO lbl25 */ }
                if (v1 != 0) break block7;
            }
            return;
        }
        try {
            v1 = lB.l.player.tickCount;
lbl25:
            // 2 sources

            v3 = new Object[3];
            v3[2] = var4_3;
            v3[1] = new Object[0];
            v3[0] = "[" + v1 + "] " + var1_2;
            ChatUtility.c(v3);
        }
        catch (Exception var7_5) {
            // empty catch block
        }
    }

    public boolean a() {
        boolean bl;
        block5: {
            block4: {
                long l = bb ^ 0x23C03986A6A9L;
                long l10 = l ^ 0x48D9B86E679CL;
                int[] nArray = v__.b();
                try {
                    if (this.A.a() != aa_.Anarchy) break block4;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    bl = lc_.x.b(objectArray);
                    break block5;
                }
                catch (MatchException matchException) {
                    try {
                        throw lB.a((Exception)matchException);
                    }
                    catch (MatchException matchException2) {
                        throw lB.a((Exception)matchException2);
                    }
                }
            }
            bl = false;
        }
        return bl;
    }

    private boolean b() {
        boolean bl;
        block5: {
            block4: {
                long l = bb ^ 0x30E9A48D8281L;
                long l10 = l ^ 0x5BF0256543B4L;
                int[] nArray = v__.b();
                try {
                    if (this.A.a() == aa_.Ghost) break block4;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    bl = lc_.x.b(objectArray);
                    break block5;
                }
                catch (MatchException matchException) {
                    try {
                        throw lB.a((Exception)matchException);
                    }
                    catch (MatchException matchException2) {
                        throw lB.a((Exception)matchException2);
                    }
                }
            }
            bl = true;
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = bb ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-6669971603598177985L, (long)l);
        Enum enum_ = this.B.a();
        Y y = dev.boze.client.Y.Auto;
        if (callSite == null) {
            try {
                if (enum_ == y) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            enum_ = this.B.a();
            y = dev.boze.client.Y.Silent;
        }
        if (enum_ == y) return true;
        return false;
    }

    private lB() {
        long l;
        long l10 = l = bb ^ 0x17CA86C5F16DL;
        long l11 = l10 ^ 0x637565C182BAL;
        long l12 = l10 ^ 0x138168C8CC85L;
        long l13 = l10 ^ 0x27F653F6FB60L;
        long l14 = l10 ^ 0x51C44AFB1795L;
        super("Offhand", "Automatically places totems and other items in your offhand\nHaving a totem in your HotBar will make you less likely to fail", ModuleCategory.Combat, l14);
        this.z = new BooleanOption("Notify", true, "Notify you when you pop");
        this.A = new ModeOption("Mode", aa_.Anarchy, "Mode for Offhand\n - Anarchy: For anarchy servers\n - Ghost: For legit servers\n", () -> {
            boolean bl;
            long l = bb ^ 0x1551B5660CB0L;
            long l10 = l ^ 0x7E48348ECD85L;
            int[] nArray = v__.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = lc_.x.b(objectArray);
            }
            catch (MatchException matchException) {
                throw lB.a((Exception)matchException);
            }
            return bl;
        });
        this.B = new ModeOption("Inventory", dev.boze.client.Y.Await, "How to handle inventory\n - Await: Wait for inventory to be open\n - Auto: Automatically open and close inventory\n - Silent: Auto, but hides inventory screen\n", this::b);
        this.C = new BooleanOption("KeepMovement", false, "Keep movement after swapping\nSlightly increases chances of getting detected\n", () -> {
            boolean bl;
            int[] nArray = v__.b();
            try {
                bl = this.b();
            }
            catch (MatchException matchException) {
                try {
                    throw lB.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    throw lB.a((Exception)matchException2);
                }
            }
            try {
            }
            catch (MatchException matchException) {
                throw lB.a((Exception)matchException);
            }
            return bl;
        });
        this.D = new rv_("OpenDelay", new double[]{0.1, 0.3}, 0.0, 1.0, 0.01, "Delay in seconds before opening inventory", () -> {
            boolean bl;
            int[] nArray = v__.b();
            try {
                bl = this.b();
            }
            catch (MatchException matchException) {
                try {
                    throw lB.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    throw lB.a((Exception)matchException2);
                }
            }
            try {
            }
            catch (MatchException matchException) {
                throw lB.a((Exception)matchException);
            }
            return bl;
        });
        this.E = new rv_("SwapDelay", new double[]{0.2, 0.4}, 0.0, 1.0, 0.01, "Delay in seconds before swapping offhand item", () -> {
            long l = bb ^ 0x725803CF32ECL;
            return this.b();
        });
        this.F = new rv_("CloseDelay", new double[]{0.15, 0.3}, 0.0, 1.0, 0.01, "Delay in seconds before closing inventory", () -> {
            boolean bl;
            int[] nArray = v__.b();
            try {
                bl = this.b();
            }
            catch (MatchException matchException) {
                try {
                    throw lB.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    throw lB.a((Exception)matchException2);
                }
            }
            try {
            }
            catch (MatchException matchException) {
                throw lB.a((Exception)matchException);
            }
            return bl;
        });
        this.G = new BooleanOption("InInventory", true, "Swap while in inventory", this::a);
        this.H = new BooleanOption("Packet", false, "Don't swap client-side, only send a packet\nUse this if your offhand gets de-synced\nBreaks ViaFabricPlus compatibility\n", this::b);
        this.I = new ModeOption("React", ab_.Tick, "When to react to pops\n - Tick: React to pops on the next tick\n - Packet: Reacts to pops instantly, as soon as they're received from the server", this::a);
        this.J = new rP("Cancel", "What to cancel when swapping\nThis is not necessary on most servers", this::a);
        this.K = new BooleanOption("Movement", false, l12, "Cancel movement when swapping", (Option)this.J);
        this.L = new BooleanOption("Eating", false, l12, "Cancel eating when swapping", (Option)this.J);
        this.M = new BooleanOption("Attacks", false, l12, "Cancel attacks when swapping", (Option)this.J);
        this.N = new FloatOption("Health", 12.0f, 1.0f, 20.0f, 0.5f, "Health at which to put a totem into your offhand");
        this.O = new ModeOption("Safety", ac_.Lethal, "Additional safety check for nearby explosives\n - None: No additional safety check\n - Lethal: Only put a totem in your offhand if you would die\n - Health: Only put a totem in your offhand if you would go below the health specified", l11, (Option)this.N);
        this.P = new BooleanOption("Crystals", true, "Check nearby end crystals", l13, () -> {
            boolean bl;
            long l = bb ^ 0x7596CE97D555L;
            try {
                bl = this.O.a() != ac_.None;
            }
            catch (MatchException matchException) {
                throw lB.a((Exception)matchException);
            }
            return bl;
        }, this.O);
        this.Q = new BooleanOption("Beds", false, "Check nearby beds (non-overworld only)", l13, () -> {
            boolean bl;
            long l = bb ^ 0x7E4C9041A76EL;
            try {
                bl = this.O.a() != ac_.None;
            }
            catch (MatchException matchException) {
                throw lB.a((Exception)matchException);
            }
            return bl;
        }, this.O);
        this.R = new BooleanOption("Anchors", false, "Check nearby charged respawn anchors (non-nether only)", l13, () -> {
            boolean bl;
            long l = bb ^ 0x356F93740563L;
            try {
                bl = this.O.a() != ac_.None;
            }
            catch (MatchException matchException) {
                throw lB.a((Exception)matchException);
            }
            return bl;
        }, this.O);
        this.S = new ModeOption("Item", dev.boze.client.V.Totem, "Offhand Item");
        this.T = new BooleanOption("AutoCrystal", true, "Auto Crystal Integration", () -> {
            boolean bl;
            long l = bb ^ 0x2F886392BE95L;
            try {
                bl = this.S.a() == dev.boze.client.V.Integration;
            }
            catch (MatchException matchException) {
                throw lB.a((Exception)matchException);
            }
            return bl;
        });
        this.U = new BooleanOption("AntiWeakness", false, "AntiWeakness Integration", () -> {
            boolean bl;
            long l = bb ^ 0x4766D84F7C89L;
            try {
                bl = this.S.a() == dev.boze.client.V.Integration;
            }
            catch (MatchException matchException) {
                throw lB.a((Exception)matchException);
            }
            return bl;
        });
        this.V = new BooleanOption("SwordGap", true, "Put Golden Apple in Offhand while swording", () -> {
            boolean bl;
            long l = bb ^ 0x34978A301EE3L;
            try {
                bl = this.S.a() == dev.boze.client.V.Integration;
            }
            catch (MatchException matchException) {
                throw lB.a((Exception)matchException);
            }
            return bl;
        });
        this.W = new BooleanOption("TotemGap", false, "Put Golden Apple in Offhand when you right click while holding Totem\nUseful for dual-totem 2b2t meta\n", () -> {
            boolean bl;
            long l = bb ^ 0x7766F3F38632L;
            try {
                bl = this.S.a() == dev.boze.client.V.Integration;
            }
            catch (MatchException matchException) {
                throw lB.a((Exception)matchException);
            }
            return bl;
        });
        this.X = new ModeOption("GAppleMode", dev.boze.client.W.Enc, "Which type of golden apple to use", () -> {
            boolean bl;
            long l = bb ^ 0x5BE8289FB0D6L;
            int[] nArray = v__.b();
            try {
                bl = this.V.a();
            }
            catch (MatchException matchException) {
                try {
                    throw lB.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    try {
                        throw lB.a((Exception)matchException2);
                    }
                    catch (MatchException matchException3) {
                        throw lB.a((Exception)matchException3);
                    }
                }
            }
            return bl;
        });
        this.Y = new BooleanOption("AllowInteract", true, "Don't gap when looking at chests/etc", () -> {
            boolean bl;
            long l = bb ^ 0x2164FB1DFA67L;
            int[] nArray = v__.b();
            try {
                bl = this.V.a();
            }
            catch (MatchException matchException) {
                try {
                    throw lB.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    try {
                        throw lB.a((Exception)matchException2);
                    }
                    catch (MatchException matchException3) {
                        throw lB.a((Exception)matchException3);
                    }
                }
            }
            return bl;
        });
        this.Z = new rI("Totem", tl_.a(new Object[0]), "Bind to put totem into your Offhand", () -> {
            boolean bl;
            long l = bb ^ 0x7371B4C3FC37L;
            try {
                bl = this.S.a() == dev.boze.client.V.Binds;
            }
            catch (MatchException matchException) {
                throw lB.a((Exception)matchException);
            }
            return bl;
        });
        this.aa = new rI("GApple", tl_.a(new Object[0]), "Bind to put golden apple into your Offhand", () -> {
            boolean bl;
            long l = bb ^ 0x4228530CD3EEL;
            try {
                bl = this.S.a() == dev.boze.client.V.Binds;
            }
            catch (MatchException matchException) {
                throw lB.a((Exception)matchException);
            }
            return bl;
        });
        this.ab = new rI("EncGApple", tl_.a(new Object[0]), "Bind to put enchanted golden apple into your Offhand", () -> {
            boolean bl;
            long l = bb ^ 0x22B42F7FC31CL;
            try {
                bl = this.S.a() == dev.boze.client.V.Binds;
            }
            catch (MatchException matchException) {
                throw lB.a((Exception)matchException);
            }
            return bl;
        });
        this.ac = new rI("Crystal", tl_.a(new Object[0]), "Bind to put crystal into your Offhand", () -> {
            boolean bl;
            long l = bb ^ 0x2FEF28DB4B97L;
            try {
                bl = this.S.a() == dev.boze.client.V.Binds;
            }
            catch (MatchException matchException) {
                throw lB.a((Exception)matchException);
            }
            return bl;
        });
        this.ad = new rI("Potion", tl_.a(new Object[0]), "Bind to put potion into your Offhand");
        this.ae = new BooleanOption("Force", true, "Always put an item into your Offhand, even when not needed");
        this.af = new ModeOption("IgnoreHotbar", dev.boze.client.X.Semi, "Don't check hotbar for items\n - Off: Check hotbar for all items\n - Semi: Only check hotbar for totems\n - SemiLast: Only check hotbar for totems when none in inv\n - Full: Don't check hotbar for items at all");
        this.ag = new ModeOption("ListInfo", dev.boze.client.Z.Name, "What to show in ArrayList HUD\n - Name: Show desired item name\n - Count: Show desired item count\n - Both: Show both name and count\n - Held: Show current item in offhand\n");
        this.ah = new Timer();
        this.ai = null;
        this.aj = -1;
        this.ak = false;
        this.al = false;
        this.am = null;
        this.an = null;
        this.ao = -1;
        this.ap = new Timer();
        this.aq = new Timer();
        this.ar = new Timer();
        this.as = false;
        this.at = false;
        this.au = false;
        this.av = false;
        this.aw = false;
        this.ax = false;
        this.ay = false;
        this.az = null;
        this.aA = new Timer();
        this.p = true;
    }

    @Override
    public void k(Object[] objectArray) {
        block4: {
            long l = (Long)objectArray[0];
            this.as = false;
            this.ak = false;
            CallSite callSite = StringDecryptor.a("r", (long)-379796809992056598L, (long)l);
            this.an = null;
            this.ai = null;
            this.aj = -1;
            this.ao = -1;
            Object object = StringDecryptor.a("r", (long)-366239117869447074L, (long)l);
            if (l >= 0L) {
                if (object != false) break block4;
                object = 2;
            }
            StringDecryptor.a("r", (Object)new int[object], (long)-430035941359501980L, (long)l);
        }
    }

    private void b(Object[] objectArray) {
        this.at = lB.l.options.keyUp.isDown();
        this.au = lB.l.options.keyDown.isDown();
        this.av = lB.l.options.keyLeft.isDown();
        this.aw = lB.l.options.keyRight.isDown();
        this.ax = lB.l.options.keySprint.isDown();
        this.ay = lB.l.options.keyShift.isDown();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    // removed duplicate method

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
        Object[] v14 = new Object[0];
        Object[] v15 = new Object[0];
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
        Object[] v28 = new Object[0];
        Object[] v29 = new Object[0];
        Object[] v3 = new Object[0];
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object[] v33 = new Object[0];
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object[] v37 = new Object[0];
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        Object var12_7 = null;
        Object var13_10 = null;
        Object var14_11 = null;
        Object var15_8 = null;
        Object var15_9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block55: {
            block54: {
                v0 = var2_2 = lB.bb ^ 140373996898908L;
                var4_3 = v0 ^ 19996297355632L;
                var6_4 = v0 ^ 125549425022667L;
                var8_5 = v0 ^ 86751810239528L;
                var10_6 = v0 ^ 134251981409968L;
                var12_7 = v__.b();
                v1 = this.b();
                {
                    if (true) { // pseudo catch (Exception v2)
                        throw lB.a((Exception)v2);
                    }
                    // pseudo: try [egrp 1[TRYBLOCK] [3 : 59->96)] {
lbl20:
                    // 1 sources

                    if (v1 != false) return;
                    v3 = new Object[1];
                    v3[0] = var4_3;
                    v4 = r1.a(v3);
                }
lbl26:
                // 1 sources

                if (true) { // pseudo catch (Exception v5)
                    throw lB.a((Exception)v5);
                }
                try {
                    if (v4 == false) return;
                }
                catch (Exception v6) {
                    throw lB.a((Exception)v6);
                }
                if (oz_.a) {
                    return;
                }
                var15_8 = var1_1.c;
                try {
                    if (!(var15_8 instanceof ClientboundEntityEventPacket)) break block54;
                }
                catch (Exception v7) {
                    throw lB.a((Exception)v7);
                }
                var13_10 = (ClientboundEntityEventPacket)var15_8;
                if (this.I.a() != ab_.Packet) break block54;
                {
                    if (true) { // pseudo catch (Exception v8)
                        throw lB.a((Exception)v8);
                    }
                    // pseudo: try [egrp 5[TRYBLOCK] [11 : 189->221)] {
lbl56:
                    // 1 sources

                    if (var13_10.getEventId() != 35) return;
                }
lbl60:
                // 1 sources

                if (true) { // pseudo catch (Exception v9)
                    throw lB.a((Exception)v9);
                }
                try {
                    try {
                        v10 = ((EntityStatusS2CPacketAccessor)var13_10).getEntityId();
                        v11 = lB.l.player.getId();
                    }
                    catch (Exception v12) {
                        throw lB.a((Exception)v12);
                    }
                    if (v10 != v11) return;
                    {
                        if (true) { // pseudo catch (Exception v13)
                            throw lB.a((Exception)v13);
                        }
                        // pseudo: try [egrp 9[TRYBLOCK] [20 : 266->358)] {
lbl81:
                        // 1 sources

                        nl_.x.aa = true;
                        v14 = new Object[2];
                        v14[1] = "Received totem pop packet";
                        v14[0] = var6_4;
                        lB.a(v14);
                        v15 = new Object[2];
                        v15[1] = var10_6;
                        v15[0] = Items.TOTEM_OF_UNDYING;
                        this.c(v15);
                        v16 = this.al;
                    }
lbl98:
                    // 1 sources

                    if (true) { // pseudo catch (Exception v17)
                        throw lB.a((Exception)v17);
                    }
                    try {
                        if (v16) {
                            v18 = new Object[1];
                            v18[0] = var8_5;
                            this.f(v18);
                            this.al = false;
                        }
                    }
                    catch (Exception v19) {
                        throw lB.a((Exception)v19);
                    }
                    nl_.x.aa = false;
                    return;
                }
                catch (Exception var15_9) {
                    return;
                }
            }
            var15_8 = var1_1.c;
            try {
                v20 = var15_8 instanceof ClientboundContainerSetSlotPacket;
            }
            catch (Exception v21) {
                throw lB.a((Exception)v21);
            }
            if (v20 == false) return;
            var14_11 = (ClientboundContainerSetSlotPacket)var15_8;
            try {
                if (var14_11.getSlot() != 45) return;
            }
            catch (Exception v22) {
                try {
                    throw lB.a((Exception)v22);
                }
                catch (Exception v23) {
                    try {
                        throw lB.a((Exception)v23);
                    }
                    catch (Exception v24) {
                        try {
                            throw lB.a((Exception)v24);
                        }
                        catch (Exception v25) {
                            try {
                                throw lB.a((Exception)v25);
                            }
                            catch (Exception v26) {
                                throw lB.a((Exception)v26);
                            }
                        }
                    }
                }
            }
            {
                if (this.ai == null) break block55;
            }
            v27 = var14_11.getItem().getItem();
            if (v27.equals(this.ai)) {
                v28 = new Object[2];
                v28[1] = "Confirmed item swap for " + this.ai.getDefaultInstance().getHoverName().getString();
                v28[0] = var6_4;
                lB.a(v28);
                v29 = new Object[1];
                v29[0] = 0L;
                this.ah.b(v29);
                this.ai = null;
                this.aj = -1;
                this.ak = true;
                return;
            }
        }
        var15_8 = var14_11.getItem().getItem();
        try {
            v30 = var15_8;
        }
        catch (Exception v31) {
            try {
                throw lB.a((Exception)v31);
            }
            catch (Exception v32) {
                throw lB.a((Exception)v32);
            }
        }
        {
            if (!(v30 instanceof BlockItem)) { /* pseudo: GOTO lbl_1000 */ }
        }
        try {
            v33 = new Object[2];
            v33[1] = "Captured future packet for " + var15_8.getDefaultInstance().getHoverName().getString();
            v33[0] = var6_4;
            lB.a(v33);
            this.az = var14_11;
            this.aA.a(new Object[0]);
            var1_1.a(new Object[0]);
            ((ScreenHandlerAccessor)lB.l.player.inventoryMenu).setRevision(var14_11.getStateId());
            return;
        }
        catch (Exception v34) {
            try {
                throw lB.a((Exception)v34);
            }
            catch (Exception v35) {
                try {
                    throw lB.a((Exception)v35);
                }
                catch (Exception v36) {
                    throw lB.a((Exception)v36);
                }
            }
        }
lbl_1000:
        // 1 sources

        {
            if (this.az == null) return;
        }
        v37 = new Object[2];
        v37[1] = "Confirmed reset for future packet for " + this.az.getItem().getItem().getDefaultInstance().getHoverName().getString();
        v37[0] = var6_4;
        lB.a(v37);
        this.az = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gD var1_1) {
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
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_7 = null;
        Object var11_8 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        String var9_6 = null;
        block56: {
            block58: {
                block57: {
                    block55: {
                        v0 = var2_2 = lB.bb ^ 120508101515969L;
                        var4_3 = v0 ^ 126242173421L;
                        var6_4 = v0 ^ 40424473984158L;
                        var8_5 = v__.b();
                        try {
                            v1 = new Object[1];
                            v1[0] = var4_3;
                            if (!r1.a(v1)) {
                                return;
                            }
                        }
                        catch (MatchException v2) {
                            throw lB.a((Exception)v2);
                        }
                        try {
                            if (this.z.a() == false) return;
                        }
                        catch (MatchException v3) {
                            try {
                                throw lB.a((Exception)v3);
                            }
                            catch (MatchException v4) {
                                try {
                                    throw lB.a((Exception)v4);
                                }
                                catch (MatchException v5) {
                                    throw lB.a((Exception)v5);
                                }
                            }
                        }
                        {
                            if (var1_1.a != lB.l.player) return;
                        }
                        if (var1_1.b <= 0) return;
                        var9_6 = "th";
                        try {
                            try {
                                if (var1_1.b == 3) break block55;
                            }
                            catch (MatchException v6) {
                                throw lB.a((Exception)v6);
                            }
                        }
                        catch (MatchException v7) {
                            try {
                                throw lB.a((Exception)v7);
                            }
                            catch (MatchException v8) {
                                try {
                                    throw lB.a((Exception)v8);
                                }
                                catch (MatchException v9) {
                                    try {
                                        throw lB.a((Exception)v9);
                                    }
                                    catch (MatchException v10) {
                                        throw lB.a((Exception)v10);
                                    }
                                }
                            }
                        }
                        {
                            if (var1_1.b <= 22) { /* pseudo: GOTO lbl73 */ }
                        }
                        v11 = Integer.toString(var1_1.b).endsWith("3");
                        if (!v11) { /* pseudo: GOTO lbl73 */ }
                    }
                    var9_6 = "rd";
                    try {
                        break block56;
lbl73:
                        // 2 sources

                        v12 = var1_1.b;
                    }
                    catch (MatchException v13) {
                        throw lB.a((Exception)v13);
                    }
                    try {
                        try {
                            if (v12 == 2) break block57;
                        }
                        catch (MatchException v14) {
                            throw lB.a((Exception)v14);
                        }
                        v15 = var1_1.b;
                        v16 = 21;
                    }
                    catch (MatchException v17) {
                        throw lB.a((Exception)v17);
                    }
                    try {
                        try {
                            if (v15 <= v16) { /* pseudo: GOTO lbl117 */ }
                        }
                        catch (MatchException v18) {
                            throw lB.a((Exception)v18);
                        }
                    }
                    catch (MatchException v19) {
                        try {
                            throw lB.a((Exception)v19);
                        }
                        catch (MatchException v20) {
                            throw lB.a((Exception)v20);
                        }
                    }
                    {
                        v21 = Integer.toString(var1_1.b).endsWith("2");
                    }
                    if (!v21) { /* pseudo: GOTO lbl117 */ }
                }
                var9_6 = "nd";
                try {
                    break block56;
lbl117:
                    // 2 sources

                    v22 = var1_1.b;
                }
                catch (MatchException v23) {
                    throw lB.a((Exception)v23);
                }
                try {
                    try {
                        if (v22 == 1) break block58;
                    }
                    catch (MatchException v24) {
                        throw lB.a((Exception)v24);
                    }
                }
                catch (MatchException v25) {
                    try {
                        throw lB.a((Exception)v25);
                    }
                    catch (MatchException v26) {
                        throw lB.a((Exception)v26);
                    }
                }
                {
                    v27 = var1_1.b;
                }
                try {
                    if (v27 <= 20) break block56;
                }
                catch (MatchException v28) {
                    try {
                        throw lB.a((Exception)v28);
                    }
                    catch (MatchException v29) {
                        throw lB.a((Exception)v29);
                    }
                }
                {
                    v30 = Integer.toString(var1_1.b).endsWith("1");
                }
                if (!v30) break block56;
            }
            var9_6 = "st";
        }
        var10_7 = var9_6;
        var11_8 = var1_1.b;
        v31 = new Object[2];
        v31[1] = var6_4;
        v31[0] = new un_(this.a(), "Popped " + var11_8 + var10_7 + " totem", dv_.PRIORITY, dR.Red);
        uq_.a(v31);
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
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object[] v12 = new Object[0];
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
        Object v27 = null;
        Object v28 = null;
        Object[] v29 = new Object[0];
        Object v3 = null;
        Object[] v30 = new Object[0];
        Object[] v31 = new Object[0];
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object[] v37 = new Object[0];
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object v42 = null;
        Object[] v43 = new Object[0];
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        Object v48 = null;
        Object v49 = null;
        Object[] v5 = new Object[0];
        Object v50 = null;
        Object v51 = null;
        Object v52 = null;
        Object v53 = null;
        Object[] v54 = new Object[0];
        Object v55 = null;
        Object[] v56 = new Object[0];
        Object v57 = null;
        Object v58 = null;
        Object v59 = null;
        Object v6 = null;
        Object v60 = null;
        Object v61 = null;
        Object v62 = null;
        Object[] v63 = new Object[0];
        Object[] v64 = new Object[0];
        Object v65 = null;
        Object v66 = null;
        Object[] v67 = new Object[0];
        Object[] v68 = new Object[0];
        Object v69 = null;
        Object v7 = null;
        Object v70 = null;
        Object[] v71 = new Object[0];
        Object v72 = null;
        Object v73 = null;
        Object v74 = null;
        Object v75 = null;
        Object v76 = null;
        Object v77 = null;
        Object v78 = null;
        Object v79 = null;
        Object v8 = null;
        Object[] v80 = new Object[0];
        Object[] v81 = new Object[0];
        Object v82 = null;
        Object v83 = null;
        Object v84 = null;
        Object v85 = null;
        Object[] v86 = new Object[0];
        Object[] v87 = new Object[0];
        Object[] v88 = new Object[0];
        Object v89 = null;
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        Object var18_10 = null;
        Object var19_11 = null;
        Object var20_19 = null;
        Object var21_20 = null;
        Object var22_12 = null;
        Object var23_13 = null;
        Object var24_14 = null;
        Object var25_15 = null;
        Object var26_16 = null;
        Object var27_17 = null;
        Object var28_18 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block134: {
            block132: {
                block133: {
                    block130: {
                        block131: {
                            block135: {
                                block129: {
                                    v0 = var2_2 = lB.bb ^ 8936284037075L;
                                    var4_3 = v0 ^ 111756022314239L;
                                    var6_4 = v0 ^ 10251793316304L;
                                    var8_5 = v0 ^ 63947264920662L;
                                    var10_6 = v0 ^ 6202919535428L;
                                    var12_7 = v0 ^ 42029091614338L;
                                    var14_8 = v0 ^ 7289858058832L;
                                    var16_9 = v0 ^ 59894382837021L;
                                    var18_10 = v__.b();
                                    try {
                                        v1 = this.a();
                                    }
                                    catch (MatchException v2) {
                                        try {
                                            throw lB.a((Exception)v2);
                                        }
                                        catch (MatchException v3) {
                                            throw lB.a((Exception)v3);
                                        }
                                    }
                                    {
                                        if (v1 != false) return;
                                    }
                                    try {
                                        try {
                                            if (var1_1.a(new Object[0]) != false) return;
                                        }
                                        catch (MatchException v4) {
                                            throw lB.a((Exception)v4);
                                        }
                                        v5 = new Object[1];
                                        v5[0] = var4_3;
                                        v6 = r1.a(v5);
                                    }
                                    catch (MatchException v7) {
                                        throw lB.a((Exception)v7);
                                    }
                                    try {
                                        if (v6 == false) return;
                                    }
                                    catch (MatchException v8) {
                                        throw lB.a((Exception)v8);
                                    }
                                    try {
                                        if (oz_.a) {
                                            return;
                                        }
                                    }
                                    catch (MatchException v9) {
                                        throw lB.a((Exception)v9);
                                    }
                                    try {
                                        try {
                                            if (!lB.l.player.isDeadOrDying()) break block129;
                                        }
                                        catch (MatchException v10) {
                                            throw lB.a((Exception)v10);
                                        }
                                        this.as = false;
                                        return;
                                    }
                                    catch (MatchException v11) {
                                        throw lB.a((Exception)v11);
                                    }
                                }
                                v12 = new Object[1];
                                v12[0] = var14_8;
                                var19_11 = this.a(v12);
                                try {
                                    v13 = var19_11;
                                }
                                catch (MatchException v14) {
                                    try {
                                        throw lB.a((Exception)v14);
                                    }
                                    catch (MatchException v15) {
                                        try {
                                            throw lB.a((Exception)v15);
                                        }
                                        catch (MatchException v16) {
                                            try {
                                                throw lB.a((Exception)v16);
                                            }
                                            catch (MatchException v17) {
                                                try {
                                                    throw lB.a((Exception)v17);
                                                }
                                                catch (MatchException v18) {
                                                    throw lB.a((Exception)v18);
                                                }
                                            }
                                        }
                                    }
                                }
                                {
                                    if (v13 != -1) break block130;
                                    v19 = lB.l.gui.screen() instanceof InventoryScreen;
                                }
                                if (!v19) break block135;
                                v20 = new Object[1];
                                v20[0] = var6_4;
                                try {
                                    if (!this.c(v20)) break block131;
                                }
                                catch (MatchException v21) {
                                    try {
                                        throw lB.a((Exception)v21);
                                    }
                                    catch (MatchException v22) {
                                        try {
                                            throw lB.a((Exception)v22);
                                        }
                                        catch (MatchException v23) {
                                            try {
                                                throw lB.a((Exception)v23);
                                            }
                                            catch (MatchException v24) {
                                                try {
                                                    throw lB.a((Exception)v24);
                                                }
                                                catch (MatchException v25) {
                                                    try {
                                                        throw lB.a((Exception)v25);
                                                    }
                                                    catch (MatchException v26) {
                                                        try {
                                                            throw lB.a((Exception)v26);
                                                        }
                                                        catch (MatchException v27) {
                                                            try {
                                                                throw lB.a((Exception)v27);
                                                            }
                                                            catch (MatchException v28) {
                                                                throw lB.a((Exception)v28);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                {
                                    if (!this.as) break block131;
                                }
                                v29 = new Object[2];
                                v29[1] = this.F.d(new Object[0]) * 1000.0;
                                v29[0] = var12_7;
                                if (this.ar.a(v29)) {
                                    v30 = new Object[2];
                                    v30[1] = "Ghost: closing inventory";
                                    v30[0] = var10_6;
                                    lB.a(v30);
                                    lB.l.player.closeContainer();
                                    this.F.e(new Object[0]);
                                    this.ar.a(new Object[0]);
                                    this.as = false;
                                    if (this.C.a().booleanValue()) {
                                        lB.l.options.keyUp.setDown(this.at);
                                        lB.l.options.keyDown.setDown(this.au);
                                        lB.l.options.keyLeft.setDown(this.av);
                                        lB.l.options.keyRight.setDown(this.aw);
                                        lB.l.options.keySprint.setDown(this.ax);
                                        lB.l.options.keyShift.setDown(this.ay);
                                    }
                                }
                                break block131;
                            }
                            this.ap.a(new Object[0]);
                        }
                        try {
                            v31 = new Object[1];
                            v31[0] = var16_9;
                            v32 = String.valueOf(StringDecryptor.a("\u00fd", (Object)this, (Object)v31, (long)4519103878654674945L, (long)var2_2));
                            v33 = lB.l.player.getOffhandItem().getItem().getDefaultInstance().getHoverName().getString();
                            v34 = lB.l.gui.screen();
                        }
                        catch (MatchException v35) {
                            try {
                                throw lB.a((Exception)v35);
                            }
                            catch (MatchException v36) {
                                throw lB.a((Exception)v36);
                            }
                        }
                        {
                            var22_12 = v34 != null ? lB.l.gui.screen().getClass().getSimpleName() : "null";
                        }
                        var23_13 = v33;
                        var24_14 = v32;
                        v37 = new Object[2];
                        v37[1] = "Ghost: slot=-1, itemTarget=" + var24_14 + ", offhand=" + var23_13 + ", screen=" + var22_12;
                        v37[0] = var10_6;
                        lB.a(v37);
                        return;
                    }
                    try {
                        v38 = String.valueOf(this.B.a());
                        v39 = lB.l.gui.screen();
                    }
                    catch (MatchException v40) {
                        try {
                            throw lB.a((Exception)v40);
                        }
                        catch (MatchException v41) {
                            throw lB.a((Exception)v41);
                        }
                    }
                    {
                        v42 = v39 != null ? lB.l.gui.screen().getClass().getSimpleName() : "null";
                    }
                    var25_15 = this.as;
                    var26_16 = v42;
                    var27_17 = v38;
                    var28_18 = var19_11;
                    try {
                        v43 = new Object[2];
                        v43[1] = "Ghost: slot=" + var28_18 + ", invMode=" + var27_17 + ", screen=" + var26_16 + ", closeFlag=" + var25_15;
                        v43[0] = var10_6;
                        lB.a(v43);
                        v44 = lB.l.gui.screen() instanceof InventoryScreen;
                    }
                    catch (MatchException v45) {
                        try {
                            throw lB.a((Exception)v45);
                        }
                        catch (MatchException v46) {
                            try {
                                throw lB.a((Exception)v46);
                            }
                            catch (MatchException v47) {
                                try {
                                    throw lB.a((Exception)v47);
                                }
                                catch (MatchException v48) {
                                    try {
                                        throw lB.a((Exception)v48);
                                    }
                                    catch (MatchException v49) {
                                        try {
                                            throw lB.a((Exception)v49);
                                        }
                                        catch (MatchException v50) {
                                            try {
                                                throw lB.a((Exception)v50);
                                            }
                                            catch (MatchException v51) {
                                                try {
                                                    throw lB.a((Exception)v51);
                                                }
                                                catch (MatchException v52) {
                                                    try {
                                                        throw lB.a((Exception)v52);
                                                    }
                                                    catch (MatchException v53) {
                                                        throw lB.a((Exception)v53);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    {
                        if (v44) break block132;
                        this.aq.a(new Object[0]);
                        v54 = new Object[1];
                        v54[0] = var6_4;
                        v55 = this.c(v54);
                    }
                    if (!v55 || lB.l.gui.screen() != null) { /* pseudo: GOTO lbl351 */ }
                    v56 = new Object[2];
                    v56[1] = this.D.d(new Object[0]) * 1000.0;
                    v56[0] = var12_7;
                    if (!this.ap.a(v56)) { /* pseudo: GOTO lbl351 */ }
                    this.as = true;
                    this.D.e(new Object[0]);
                    if (this.C.a().booleanValue()) {
                        this.b(new Object[0]);
                    }
                    try {
                        v57 = this.B.a();
                        v58 = dev.boze.client.Y.Silent;
                    }
                    catch (MatchException v59) {
                        try {
                            throw lB.a((Exception)v59);
                        }
                        catch (MatchException v60) {
                            throw lB.a((Exception)v60);
                        }
                    }
                    {
                        if (v57 != v58) break block133;
                    }
                    r2.q = true;
                }
                try {
                    v61 = this.B.a() == dev.boze.client.Y.Silent;
                }
                catch (MatchException v62) {
                    throw lB.a((Exception)v62);
                }
                try {
                    v63 = new Object[2];
                    v63[1] = "Ghost: opening inventory (silent=" + v61 + ")";
                    v63[0] = var10_6;
                    lB.a(v63);
                    ((KeyBindingAccessor)lB.l.options.keyInventory).setClickCount(1);
                    return;
lbl351:
                    // 2 sources

                    v64 = new Object[2];
                    v64[1] = this.D.d(new Object[0]) * 1000.0;
                    v64[0] = var12_7;
                    v65 = this.ap.a(v64);
                }
                catch (MatchException v66) {
                    throw lB.a((Exception)v66);
                }
                v67 = new Object[1];
                v67[0] = var6_4;
                v68 = new Object[2];
                v68[1] = "Ghost: waiting for openDelay, passed=" + v65 + ", autoInv=" + this.c(v67);
                v68[0] = var10_6;
                lB.a(v68);
                return;
            }
            try {
                v69 = lB.l.gui.screen() instanceof InventoryScreen;
            }
            catch (MatchException v70) {
                throw lB.a((Exception)v70);
            }
            try {
                if (!v69) {
                    v71 = new Object[2];
                    v71[1] = "Ghost: blocked by inventory check (redundant)";
                    v71[0] = var10_6;
                    lB.a(v71);
                    return;
                }
            }
            catch (MatchException v72) {
                throw lB.a((Exception)v72);
            }
            try {
                v73 = lB.l.player;
            }
            catch (MatchException v74) {
                try {
                    throw lB.a((Exception)v74);
                }
                catch (MatchException v75) {
                    throw lB.a((Exception)v75);
                }
            }
            {
                var20_19 = v73 != null ? lB.l.player.inventoryMenu : null;
            }
            try {
                if (var20_19 == null) break block134;
            }
            catch (MatchException v76) {
                throw lB.a((Exception)v76);
            }
            try {
                v77 = var20_19.getCarried().isEmpty();
            }
            catch (MatchException v78) {
                try {
                    throw lB.a((Exception)v78);
                }
                catch (MatchException v79) {
                    throw lB.a((Exception)v79);
                }
            }
            {
                if (v77) break block134;
            }
            v80 = new Object[2];
            v80[1] = "Ghost: cursor stack not empty, waiting";
            v80[0] = var10_6;
            lB.a(v80);
            return;
        }
        v81 = new Object[2];
        v81[1] = this.E.d(new Object[0]) * 1000.0;
        v81[0] = var12_7;
        try {
            if (this.aq.a(v81)) {
            }
            // pseudo: GOTO lbl492
        }
        catch (MatchException v82) {
            throw lB.a((Exception)v82);
        }
        try {
            v83 = 9;
        }
        catch (MatchException v84) {
            try {
                throw lB.a((Exception)v84);
            }
            catch (MatchException v85) {
                throw lB.a((Exception)v85);
            }
        }
        {
            var21_20 = var19_11 < v83 ? var19_11 + 36 : var19_11;
        }
        try {
            v86 = new Object[2];
            v86[1] = "Ghost: swapping slot=" + var19_11 + " (screenSlot=" + var21_20 + ") to offhand";
            v86[0] = var10_6;
            lB.a(v86);
            v87 = new Object[5];
            v87[4] = ContainerInput.SWAP;
            v87[3] = var8_5;
            v87[2] = 40;
            v87[1] = var21_20;
            v87[0] = var20_19.containerId;
            sP.c(v87);
            this.E.e(new Object[0]);
            this.aq.a(new Object[0]);
            this.ar.a(new Object[0]);
            var1_1.a(new Object[0]);
            return;
lbl492:
            // 1 sources

            v88 = new Object[2];
            v88[1] = "Ghost: waiting for swapDelay";
            v88[0] = var10_6;
            lB.a(v88);
            return;
        }
        catch (MatchException v89) {
            throw lB.a((Exception)v89);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    @EventHandler
    public void a(f1 f12) {
        block10: {
            tl_ tl_2;
            long l = bb ^ 0x311C9ACDFECL;
            long l10 = l ^ 0x74E7C5848E84L;
            int[] nArray = v__.b();
            try {
                if (f12.f != dJ.Release) break block10;
                tl_2 = this.an;
            }
            catch (MatchException matchException) {
                try {
                    throw lB.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    try {
                        throw lB.a((Exception)matchException2);
                    }
                    catch (MatchException matchException3) {
                        try {
                            throw lB.a((Exception)matchException3);
                        }
                        catch (MatchException matchException4) {
                            throw lB.a((Exception)matchException4);
                        }
                    }
                }
            }
            try {
                Object[] objectArray = new Object[3];
                objectArray[2] = f12.d;
                objectArray[1] = false;
                objectArray[0] = l10;
                if (!tl_2.b(objectArray)) break block10;
                lB lB2 = this;
            }
            catch (MatchException matchException) {
                throw lB.a((Exception)matchException);
            }
            lB2.an = null;
        }
    }

    @EventHandler
    public void a(f0 f02) {
        block10: {
            tl_ tl_2;
            long l = bb ^ 0x32380D315D38L;
            long l10 = l ^ 0x45CE01190C50L;
            int[] nArray = v__.b();
            try {
                if (f02.g != dJ.Release) break block10;
                tl_2 = this.an;
            }
            catch (MatchException matchException) {
                try {
                    throw lB.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    try {
                        throw lB.a((Exception)matchException2);
                    }
                    catch (MatchException matchException3) {
                        try {
                            throw lB.a((Exception)matchException3);
                        }
                        catch (MatchException matchException4) {
                            throw lB.a((Exception)matchException4);
                        }
                    }
                }
            }
            try {
                Object[] objectArray = new Object[3];
                objectArray[2] = f02.d;
                objectArray[1] = true;
                objectArray[0] = l10;
                if (!tl_2.b(objectArray)) break block10;
                lB lB2 = this;
            }
            catch (MatchException matchException) {
                throw lB.a((Exception)matchException);
            }
            lB2.an = null;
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
    public void a(RotationEvent var1_1) {
        long v0 = 0L;
        Object v1 = null;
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
        Object[] v21 = new Object[0];
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object[] v25 = new Object[0];
        Object v26 = null;
        Object v27 = null;
        Object[] v28 = new Object[0];
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object[] v32 = new Object[0];
        Object v4 = null;
        Object[] v5 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        Object var16_9 = null;
        Object var17_10 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block55: {
            block54: {
                block53: {
                    block52: {
                        block56: {
                            block51: {
                                block50: {
                                    v0 = var2_2 = lB.bb ^ 11420070362166L;
                                    var4_3 = v0 ^ 114239406036762L;
                                    var6_4 = v0 ^ 8686301175969L;
                                    var8_5 = v0 ^ 65076636748354L;
                                    var10_6 = v0 ^ 40114929978727L;
                                    var12_7 = v0 ^ 17387481839834L;
                                    var14_8 = v0 ^ 57429792136952L;
                                    var16_9 = v__.b();
                                    try {
                                        if (var1_1.a(new Object[0]) == RotationMode.Grim) {
                                            return;
                                        }
                                    }
                                    catch (MatchException v1) {
                                        throw lB.a((Exception)v1);
                                    }
                                    try {
                                        v2 = this;
                                    }
                                    catch (MatchException v3) {
                                        try {
                                            throw lB.a((Exception)v3);
                                        }
                                        catch (MatchException v4) {
                                            throw lB.a((Exception)v4);
                                        }
                                    }
                                    {
                                        if (v2.az == null) break block50;
                                    }
                                    try {
                                        v5 = new Object[2];
                                        v5[1] = 500.0;
                                        v5[0] = var10_6;
                                        v6 = this.aA.a(v5);
                                    }
                                    catch (MatchException v7) {
                                        try {
                                            throw lB.a((Exception)v7);
                                        }
                                        catch (MatchException v8) {
                                            throw lB.a((Exception)v8);
                                        }
                                    }
                                    {
                                        if (!v6) break block50;
                                    }
                                    this.az.handle(lB.l.getConnection());
                                    this.az = null;
                                    v9 = new Object[2];
                                    v9[1] = "Applied future packet after timeout";
                                    v9[0] = var6_4;
                                    lB.a(v9);
                                }
                                v10 = new Object[1];
                                v10[0] = var4_3;
                                try {
                                    try {
                                        if (!r1.a(v10)) break block51;
                                    }
                                    catch (MatchException v11) {
                                        throw lB.a((Exception)v11);
                                    }
                                    v12 = this.b();
                                }
                                catch (MatchException v13) {
                                    throw lB.a((Exception)v13);
                                }
                                try {
                                    if (v12) break block51;
                                }
                                catch (MatchException v14) {
                                    throw lB.a((Exception)v14);
                                }
                                if (!oz_.a) break block56;
                            }
                            return;
                        }
                        try {
                            v15 = this;
                        }
                        catch (MatchException v16) {
                            try {
                                throw lB.a((Exception)v16);
                            }
                            catch (MatchException v17) {
                                try {
                                    throw lB.a((Exception)v17);
                                }
                                catch (MatchException v18) {
                                    try {
                                        throw lB.a((Exception)v18);
                                    }
                                    catch (MatchException v19) {
                                        throw lB.a((Exception)v19);
                                    }
                                }
                            }
                        }
                        {
                            if (v15.ai == null) break block52;
                            v20 = this;
                        }
                        v21 = new Object[2];
                        v21[1] = 1000.0;
                        v21[0] = var10_6;
                        if (!v20.ah.a(v21)) { /* pseudo: GOTO lbl123 */ }
                        try {
                            block57: {
                                break block57;
lbl123:
                                // 1 sources

                                return;
                            }
                            this.ai = null;
                        }
                        catch (MatchException v22) {
                            throw lB.a((Exception)v22);
                        }
                    }
                    try {
                        try {
                            if (!this.ak) break block53;
                        }
                        catch (MatchException v23) {
                            throw lB.a((Exception)v23);
                        }
                        this.ak = false;
                        return;
                    }
                    catch (MatchException v24) {
                        throw lB.a((Exception)v24);
                    }
                }
                v25 = new Object[1];
                v25[0] = var14_8;
                var17_10 = StringDecryptor.a("\u00fd", (Object)this, (Object)v25, (long)-7110595252461179932L, (long)var2_2);
                try {
                    if (var17_10 == null) break block54;
                }
                catch (MatchException v26) {
                    throw lB.a((Exception)v26);
                }
                try {
                    if (var17_10.equals(lB.l.player.getOffhandItem().getItem())) {
                        return;
                    }
                }
                catch (MatchException v27) {
                    throw lB.a((Exception)v27);
                }
                v28 = new Object[2];
                v28[1] = var12_7;
                v28[0] = var17_10;
                this.c(v28);
            }
            try {
                v29 = this;
            }
            catch (MatchException v30) {
                try {
                    throw lB.a((Exception)v30);
                }
                catch (MatchException v31) {
                    throw lB.a((Exception)v31);
                }
            }
            {
                if (!v29.al) break block55;
            }
            v32 = new Object[1];
            v32[0] = var8_5;
            this.f(v32);
            this.al = false;
        }
    }

    /*
     * Loose catch block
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
    private void d(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        Item item = (Item)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = l = bb ^ l;
        long l11 = l10 ^ 0x5B9EA9B92335L;
        long l12 = l10 ^ 0x50F27A7578D0L;
        long l13 = l10 ^ 0x501A79072E35L;
        long l14 = l10 ^ 0x6F96A1D56127L;
        CallSite callSite = StringDecryptor.a("r", (long)-6924052964677405256L, (long)l);
        if (n < 0) {
            return;
        }
        this.ao = -1;
        nl_.x.aa = true;
        this.ah.a(new Object[0]);
        this.ai = item;
        this.aj = n;
        if (n < 9) {
            int n10;
            block28: {
                n10 = ((od_)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)-6948740306872923401L, (long)l))).d.a;
                try {
                    if (n10 == n) break block28;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                lB.l.player.connection.send(new ServerboundSetCarriedItemPacket(n));
            }
            lB.l.player.connection.send(new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ZERO, Direction.DOWN));
            if (tw_.d) {
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l12;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "[Inv @" + lB.l.player.tickCount + "] Swapped with Offhand, slot: " + ((od_)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)-6948740306872923401L, (long)l))).d.a;
                ChatUtility.c(objectArray2);
            }
            this.ao = n;
            if (n10 != n) {
                lB.l.player.connection.send(new ServerboundSetCarriedItemPacket(n10));
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = "Swapped to slot " + n + " in hotbar" + (String)((Object)StringDecryptor.a("\u00fd", (Object)lB.l.player.getInventory().getItem(n).getHoverName(), (long)-7050791335558407407L, (long)l));
            objectArray3[0] = l14;
            StringDecryptor.a("r", (Object)objectArray3, (long)-6983858865335410585L, (long)l);
        } else {
            if (!this.al) {
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l11;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-6979618351145779664L, (long)l);
            }
            if (n >= 420) {
                n -= 420;
            } else {
                this.ao = n;
            }
            AbstractContainerMenu abstractContainerMenu = lB.l.player.containerMenu;
            if (this.H.a().booleanValue()) {
                Int2ObjectArrayMap<HashedStack> int2ObjectArrayMap = new Int2ObjectArrayMap<HashedStack>();
                int2ObjectArrayMap.put(n, (HashedStack)((Object)StringDecryptor.a("r", (Object)abstractContainerMenu.getSlot(n).getItem(), (Object)lB.l.player.connection.decoratedHashOpsGenenerator(), (long)-6983295916664056629L, (long)l)));
                CallSite callSite2 = StringDecryptor.a("r", (Object)lB.l.player.inventoryMenu.getCarried(), (Object)lB.l.player.connection.decoratedHashOpsGenenerator(), (long)-6983295916664056629L, (long)l);
                lB.l.player.connection.send(new ServerboundContainerClickPacket(abstractContainerMenu.containerId, abstractContainerMenu.getStateId(), Shorts.checkedCast(n), SignedBytes.checkedCast(mb), ContainerInput.SWAP, int2ObjectArrayMap, (HashedStack)((Object)callSite2)));
            } else {
                Object[] objectArray5 = new Object[5];
                objectArray5[4] = ContainerInput.SWAP;
                objectArray5[3] = l13;
                objectArray5[2] = 40;
                objectArray5[1] = n;
                objectArray5[0] = abstractContainerMenu.containerId;
                sP.c(objectArray5);
            }
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = "Swapped to slot " + n + " in inventory with item " + (String)((Object)StringDecryptor.a("\u00fd", (Object)abstractContainerMenu.getSlot(n).getItem().getItem().getDefaultInstance().getHoverName(), (long)-7050791335558407407L, (long)l));
            objectArray6[0] = l14;
            StringDecryptor.a("r", (Object)objectArray6, (long)-6983858865335410585L, (long)l);
        }
        nl_.x.aa = false;
    }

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
                                l = (l10 = bb ^ l10) ^ 0x5C196E96526L;
                                this.al = true;
                                callSite2 = StringDecryptor.a("r", (long)-7212030104408051271L, (long)l10);
                                n = ((ClientPlayerEntityAccessor)((Object)lB.l.player)).getLastSprinting();
                                if (callSite2 == null) {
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
                                        lB.l.player.connection.send(new ServerboundPlayerCommandPacket(lB.l.player, ServerboundPlayerCommandPacket.Action.STOP_SPRINTING));
                                        ((ClientPlayerEntityAccessor)((Object)lB.l.player)).setLastSprinting(false);
                                        Object[] objectArray2 = new Object[2];
                                        objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lB.e>";
                                        objectArray2[0] = l;
                                        StringDecryptor.a("r", (Object)objectArray2, (long)-7271849905192934298L, (long)l10);
                                    }
                                    n = this.L.a().booleanValue();
                                }
                                if (callSite2 == null) {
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
                                        n = lB.l.player.isUsingItem() ? 1 : 0;
                                        callSite = callSite2;
                                        if (l10 <= 0L) break block35;
                                        if (callSite != null) break block36;
                                        if (n == 0) break block34;
                                        lB.l.player.connection.send(new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.RELEASE_USE_ITEM, BlockPos.ZERO, Direction.DOWN));
                                        lB.l.player.releaseUsingItem();
                                        Object[] objectArray3 = new Object[2];
                                        objectArray3[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lB.e>";
                                        objectArray3[0] = l;
                                        StringDecryptor.a("r", (Object)objectArray3, (long)-7271849905192934298L, (long)l10);
                                    }
                                    n = this.K.a().booleanValue() ? 1 : 0;
                                }
                            }
                            if (l10 <= 0L) break block40;
                            callSite = callSite2;
                        }
                        if (callSite == null) {
                            try {
                                if (n == 0) break block37;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (l10 <= 0L) break block38;
                            localPlayer = lB.l.player;
                            if (callSite2 != null) break block39;
                            double d = localPlayer.getDeltaMovement().length() - 0.0;
                            n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                        }
                    }
                    if (n <= 0) break block37;
                    localPlayer = lB.l.player;
                }
                localPlayer.connection.send(new ServerboundMovePlayerPacket.Pos(lB.l.player.getX(), lB.l.player.getY(), lB.l.player.getZ(), lB.l.player.onGround(), lB.l.player.horizontalCollision));
            }
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lB.e>";
            objectArray4[0] = l;
            StringDecryptor.a("r", (Object)objectArray4, (long)-7271849905192934298L, (long)l10);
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
            long l10 = (l = bb ^ l) ^ 0xD0024B14DD7L;
            CallSite callSite = StringDecryptor.a("r", (long)-5541485736986044088L, (long)l);
            if (callSite == null) {
                try {
                    if (!this.M.a().booleanValue()) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                lB.l.player.resetAttackStrengthTicker();
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lB.f>";
            objectArray2[0] = l10;
            StringDecryptor.a("r", (Object)objectArray2, (long)-5484192700089742185L, (long)l);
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
     * Exception decompiling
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
    // removed duplicate method

    private static /* synthetic */ boolean lambda$getSlot$1(Item item, ItemStack itemStack) {
        boolean bl;
        long l = bb ^ 0x6EE0E8E3222EL;
        try {
            bl = itemStack.getItem() == item;
        }
        catch (MatchException matchException) {
            throw lB.a((Exception)matchException);
        }
        return bl;
    }

    private static /* synthetic */ boolean lambda$getSlot$0(Item item, ItemStack itemStack) {
        boolean bl;
        long l = bb ^ 0x167FBA8E40B4L;
        try {
            bl = itemStack.getItem() == item;
        }
        catch (MatchException matchException) {
            throw lB.a((Exception)matchException);
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        bb = 54742017713972L;
        fb = new HashMap(13);
        long l = bb ^ 0x75619FC2612L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -6201106850219544488L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                mb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new lB();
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

